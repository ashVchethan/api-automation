package qa.api;


import io.restassured.response.Response;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import qa.enums.RequestType;
import qa.enums.StatusCode;
import qa.utils.rest.RequestBuilder;
import qa.utils.rest.RestClient;

@Slf4j
@UtilityClass
public class BaseApiHelper {
    private static final boolean SKIP_LOGS = false; //log.isInfoEnabled();

    public Response sendRequest(final RequestBuilder requestBuilder,
                                final RequestType requestType,
                                final StatusCode statusCode) {
        return RestClient.builder()
                .requestSpecification(requestBuilder.build())
                .requestType(requestType)
                .expectedStatusCode(statusCode)
                .skipRequestLog(SKIP_LOGS)
                .skipResponseLog(SKIP_LOGS)
                .withRetry(true)
                .build()
                .sendRequest()
                .getResponse();
    }
}
