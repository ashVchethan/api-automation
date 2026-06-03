package qa.utils.rest;

import qa.enums.StatusCode;

public interface APIResponseHandler <P>{
    void printResponse(P response);
    void assertResponse(P response, StatusCode expectedStatusCode);
}
