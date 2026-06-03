package qa.api;

import lombok.experimental.UtilityClass;
import qa.enums.ApiEndPoints;
import qa.enums.RequestType;
import qa.enums.StatusCode;
import qa.pojo.request.PostApiRequest;
import qa.utils.rest.RequestBuilder;

@UtilityClass
public class JsonTestService {

    public String GetJsonRequest(StatusCode statusCode) {
        final RequestBuilder requestBuilder = new RequestBuilder()
                .setBaseUri(ApiEndPoints.GET_JSON_REQUEST.getUri());

        return BaseApiHelper.sendRequest(requestBuilder, RequestType.GET, statusCode).asString();
    }

    public String PostJsonRequest(PostApiRequest body, StatusCode statusCode) {
        final RequestBuilder requestBuilder = new RequestBuilder()
                .setBaseUri(ApiEndPoints.POST_JSON_REQUEST.getUri())
                .setBody(body);

        return BaseApiHelper.sendRequest(requestBuilder, RequestType.POST, statusCode).asString();
    }

    public String PutJsonRequest(PostApiRequest body, StatusCode statusCode) {
        final RequestBuilder requestBuilder = new RequestBuilder()
                .setBaseUri(ApiEndPoints.PUT_JSON_REQUEST.getUri())
                .setBody(body);

        return BaseApiHelper.sendRequest(requestBuilder, RequestType.PUT, statusCode).asString();
    }

    public String DeleteJsonRequest(StatusCode statusCode) {
        final RequestBuilder requestBuilder = new RequestBuilder()
                .setBaseUri(ApiEndPoints.DELETE_JSON_REQUEST.getUri());

        return BaseApiHelper.sendRequest(requestBuilder, RequestType.DELETE, statusCode).asString();
    }
}
