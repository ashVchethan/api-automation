package qa.test.mockserver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import qa.utils.mockserver.MockServerClient;
import qa.utils.reportportal.ReportPortalTestListener;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

/**
 * Demonstrates mock-server control within the api-automation framework.
 *
 * Prerequisites:
 *   - Mock server running: docker compose up (ports 9090/9091)
 *   - App under test running on localhost:8080
 */
@Listeners(ReportPortalTestListener.class)
public class MockServerDemoTest {

    private static final String APP_URL = "http://localhost:9090";

    private final MockServerClient mockServer = new MockServerClient();

    @BeforeMethod
    public void resetBeforeEach() {
        mockServer.resetMocks();
    }

    @Test(priority = 1)
    public void successfulCheckout_shouldCallPaymentMockExactlyOnce() {

        // Load scenario — WireMock will now respond 200 for POST /bank/payment
        mockServer.loadPaymentScenario("success");
        assertEquals(mockServer.getActivePaymentScenario(), "success");

        // Trigger the app under test
        given()
            .baseUri(APP_URL)
            .contentType("application/json")
            .body("""
                    {
                      "orderId": "ORD-001",
                      "amount": 500,
                      "currency": "USD"
                    }
                    """)
        .when()
            .post("/checkout")
        .then()
            .statusCode(200);

        // Verify the downstream payment call happened exactly once
        assertEquals(mockServer.getPaymentRequestCount(), 1,
                "POST /bank/payment should have been called exactly once");
    }

    @Test(priority = 2)
    public void failedCheckout_shouldCallPaymentMockAndSurfaceError() {

        mockServer.loadPaymentScenario("failure");

        given()
            .baseUri(APP_URL)
            .contentType("application/json")
            .body("""
                    {
                      "orderId": "ORD-002",
                      "amount": 0,
                      "currency": "USD"
                    }
                    """)
        .when()
            .post("/checkout")
        .then()
            .statusCode(500);

        assertEquals(mockServer.getPaymentRequestCount(), 1,
                "POST /bank/payment should have been called exactly once");
    }

    @Test(priority = 3)
    public void unauthorizedCheckout_shouldNotReachPaymentMock() {

        mockServer.loadPaymentScenario("unauthorized");

        given()
            .baseUri(APP_URL)
            .contentType("application/json")
            // Intentionally omit Authorization header
            .body("""
                    { "orderId": "ORD-003", "amount": 100, "currency": "USD" }
                    """)
        .when()
            .post("/checkout")
        .then()
            .statusCode(401);

        // App should not have retried — mock hit exactly once
        assertEquals(mockServer.getPaymentRequestCount(), 1,
                "Mock should have received exactly one unauthorized request");
    }
}
