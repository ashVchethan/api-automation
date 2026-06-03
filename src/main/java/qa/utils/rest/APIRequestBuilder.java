package qa.utils.rest;

import qa.enums.RequestType;

public interface APIRequestBuilder<P, Q> {
    P buildRequest(Q requestSpecification, RequestType requestType);
}
