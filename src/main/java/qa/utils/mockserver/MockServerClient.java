package qa.utils.mockserver;

import io.restassured.response.Response;
import qa.utils.properties.PropertiesReader;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Controls the payment mock server admin API (port 9090).
 * WireMock stubs are served on port 9091 — that is what the app under test calls.
 *
 * Base URL is read from app.properties → mockserver.admin.url
 */
public class MockServerClient {

    private final String adminBaseUrl;

    public MockServerClient() {
        this.adminBaseUrl = new PropertiesReader().getMockServerAdminUrl();
    }

    /**
     * Clears all active stubs and the full request history.
     * Call before each test to guarantee a clean slate.
     */
    public void resetMocks() {
        given()
            .baseUri(adminBaseUrl)
        .when()
            .delete("/admin/mocks/reset")
        .then()
            .statusCode(200);
    }

    /**
     * Activates a named payment scenario on WireMock.
     * Supported: success, failure, timeout, unauthorized, rate-limit
     *
     * @throws IllegalArgumentException when the mock server rejects the scenario name
     */
    public void loadPaymentScenario(String scenario) {
        Response response = given()
                .baseUri(adminBaseUrl)
            .when()
                .post("/admin/mocks/payment/" + scenario);

        if (response.statusCode() == 400) {
            throw new IllegalArgumentException(
                    "Unknown scenario '" + scenario + "'. Server says: "
                    + response.jsonPath().getString("error"));
        }

        response.then().statusCode(200);
    }

    /**
     * Returns the slug of the currently active scenario (e.g. "success"), or "none".
     */
    public String getActivePaymentScenario() {
        return given()
                .baseUri(adminBaseUrl)
            .when()
                .get("/admin/mocks/payment/active")
            .then()
                .statusCode(200)
                .extract().jsonPath().getString("active");
    }

    /**
     * Returns how many times POST /bank/payment was hit since the last reset.
     */
    public int getPaymentRequestCount() {
        return given()
                .baseUri(adminBaseUrl)
            .when()
                .get("/admin/mocks/payment/count")
            .then()
                .statusCode(200)
                .extract().jsonPath().getInt("count");
    }

    /**
     * Returns all captured requests to POST /bank/payment.
     * Each entry contains: method, url, body, headers.
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getPaymentRequests() {
        return given()
                .baseUri(adminBaseUrl)
            .when()
                .get("/admin/mocks/payment/requests")
            .then()
                .statusCode(200)
                .extract().jsonPath().getList("requests");
    }

    /**
     * Clears only the request history — active stub stays in place.
     * Use when you need to re-verify call counts within the same test.
     */
    public void clearRequests() {
        given()
            .baseUri(adminBaseUrl)
        .when()
            .delete("/admin/mocks/requests")
        .then()
            .statusCode(200);
    }
}
