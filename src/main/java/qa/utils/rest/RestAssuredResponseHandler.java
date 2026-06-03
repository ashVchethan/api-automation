package qa.utils.rest;

import io.restassured.response.Response;
import lombok.extern.log4j.Log4j2;
import qa.enums.StatusCode;
import org.testng.Assert;

@Log4j2
public class RestAssuredResponseHandler implements APIResponseHandler<Response> {

    @Override
    public void printResponse(Response response) {
        if (response.toString().isEmpty()) {
            log.info("Response is empty");
        } else {
            log.info("Response from API is : \n{}", response.asPrettyString());
        }
    }

    @Override
    public void assertResponse(Response response, StatusCode expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode.getCode().intValue(), String.format("Status code mismatch, Api returned response as : %n %s", response.getBody().asPrettyString()));
    }
}
