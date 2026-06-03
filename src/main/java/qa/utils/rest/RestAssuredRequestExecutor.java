package qa.utils.rest;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import qa.enums.RequestType;

public class RestAssuredRequestExecutor implements APIRequestExecutor<Response> {
    private final RequestSpecification requestSpecification;
    private final APIRequestBuilder<Response, RequestSpecification> requestBuilder;
    private Response response;
    private final RequestType requestType;

    public RestAssuredRequestExecutor(RequestSpecification requestSpecification,
                                      APIRequestBuilder<Response, RequestSpecification> requestBuilder,
                                      RequestType requestType) {
        this.requestSpecification = requestSpecification;
        this.requestBuilder = requestBuilder;
        this.requestType = requestType;
    }

    @Override
    public void executeRequest() {
        response = requestBuilder.buildRequest(requestSpecification, requestType).then().extract().response();
    }

    @Override
    public Response getResponse() {
        return response;
    }
}
