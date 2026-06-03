package qa.test.json;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import qa.enums.StatusCode;
import qa.helpers.jsontest.DeleteRequestHelper;
import qa.helpers.jsontest.GetRequestHelper;
import qa.helpers.jsontest.PostRequestHelper;
import qa.helpers.jsontest.PutRequestHelper;
import qa.utils.reportportal.ReportPortalTestListener;

/**
 * JSON API Tests with ReportPortal integration.
 * Results are automatically sent to ReportPortal via the listener.
 */
@Listeners(ReportPortalTestListener.class)
public class JsonTests {

    @Test(priority = 1)
    public void testGetJson() {
        GetRequestHelper.builder()
                .statusCode(StatusCode.OK)
                .build()
                .process()
                .test();
    }

    @Test(priority = 2)
    public void testPostJson() {
        PostRequestHelper.builder()
                .statusCode(StatusCode.CREATED)
                .build()
                .process()
                .test();
    }

    @Test(priority = 3)
    public void testPutJson() {
        PutRequestHelper.builder()
                .statusCode(StatusCode.OK)
                .build()
                .process()
                .test();
    }

    @Test(priority = 4)
    public void testDeleteJson() {
        DeleteRequestHelper.builder()
                .statusCode(StatusCode.OK)
                .build()
                .process()
                .test();
    }
}
