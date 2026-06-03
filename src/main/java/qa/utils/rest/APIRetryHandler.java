package qa.utils.rest;

import io.restassured.response.Response;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;
import org.awaitility.core.ConditionTimeoutException;
import org.testng.Assert;
import qa.enums.StatusCode;
import qa.utils.properties.PropertiesReader;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.awaitility.Awaitility.await;

@Builder
@Getter
@Setter
@Log4j2
public class APIRetryHandler {
    private Integer maxPollTimeInSeconds;
    private Integer pollInterval;
    private StatusCode expectedStatusCode;
    private PropertiesReader properties;

    public void retryRequest(APIRequestExecutor<Response> executor) {
        properties = new PropertiesReader();
        maxPollTimeInSeconds = (maxPollTimeInSeconds != null && maxPollTimeInSeconds > 0) ? maxPollTimeInSeconds : properties.getAPIRetryMaxPollTimeInSeconds();
        pollInterval = (pollInterval != null && pollInterval > 0) ? pollInterval : properties.getAPIRetryPollInterval();

        final AtomicReference<Response> responseHolder = new AtomicReference<>();
        try {
            await().atMost(maxPollTimeInSeconds, TimeUnit.SECONDS)
                    .pollDelay(0, TimeUnit.SECONDS)
                    .pollInterval(pollInterval, TimeUnit.SECONDS)
                    .untilAsserted(() -> {
                        executor.executeRequest();
                        responseHolder.set(executor.getResponse());
                        Assert.assertEquals(responseHolder.get().getStatusCode(), expectedStatusCode.getCode().intValue(), "Status code mismatch");
                    });
        } catch (ConditionTimeoutException e) {
            Response response = responseHolder.get();
            if (response != null) {
                log.error("Api returned response as : {}", response.getBody().asPrettyString());
                Assert.fail(String.format("Api failure due to status code mismatch, expected : %s, but found : %s", expectedStatusCode.getCode(), response.getStatusCode()));
            } else {
                Assert.fail("Api request failed - no response received. Check logs for details.");
            }
        }
    }

}
