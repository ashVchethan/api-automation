package qa.utils.rest;


import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import qa.enums.RequestType;

import static io.restassured.RestAssured.given;

public class RestAssuredRequestBuilder implements APIRequestBuilder<Response, RequestSpecification> {

    @Override
    public Response buildRequest(RequestSpecification requestSpecification, RequestType requestType) {
        return switch (requestType) {
            case GET -> given().spec(requestSpecification).contentType(ContentType.JSON).get();
            case POST -> given().spec(requestSpecification).contentType(ContentType.JSON).post();
            case PUT -> given().spec(requestSpecification).contentType(ContentType.JSON).put();
            case DELETE -> given().spec(requestSpecification).contentType(ContentType.JSON).delete();
            case PATCH -> given().spec(requestSpecification).contentType(ContentType.JSON).patch();
        };
    }
}
