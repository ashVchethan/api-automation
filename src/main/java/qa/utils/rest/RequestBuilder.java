package qa.utils.rest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class RequestBuilder {
    private final RequestSpecBuilder requestSpecBuilder;

    public RequestBuilder() {
        this.requestSpecBuilder = new RequestSpecBuilder();
    }

    public RequestSpecification build() {
        return requestSpecBuilder.build();
    }

    public RequestBuilder setBaseUri(String baseUri) {
        this.requestSpecBuilder.setBaseUri(baseUri);
        return this;
    }

    public RequestBuilder setBasePath(String basePath) {
        this.requestSpecBuilder.setBasePath(basePath);
        return this;
    }

    public RequestBuilder setContentType(String contentType) {
        this.requestSpecBuilder.setContentType(contentType);
        return this;
    }

    public RequestBuilder addHeader(String name, String value) {
        this.requestSpecBuilder.addHeader(name, value);
        return this;
    }

    public RequestBuilder addHeaders(Map<String, String> headers) {
        this.requestSpecBuilder.addHeaders(headers);
        return this;
    }

    public RequestBuilder addQueryParam(String name, String value) {
        this.requestSpecBuilder.addQueryParam(name, value);
        return this;
    }

    public RequestBuilder addQueryParams(Map<String, String> queryParams) {
        this.requestSpecBuilder.addQueryParams(queryParams);
        return this;
    }

    public RequestBuilder addPathParam(String name, Object value) {
        this.requestSpecBuilder.addPathParam(name, value);
        return this;
    }

    public RequestBuilder addFormParam(String name, Object value) {
        this.requestSpecBuilder.addFormParam(name, value);
        return this;
    }

    public RequestBuilder setBody(String body) {
        this.requestSpecBuilder.setBody(body);
        return this;
    }

    public RequestBuilder setBody(Object body) {
        this.requestSpecBuilder.setBody(body);
        return this;
    }
}
