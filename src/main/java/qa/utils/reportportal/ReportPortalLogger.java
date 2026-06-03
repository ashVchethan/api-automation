package qa.utils.reportportal;

import io.restassured.response.Response;
import lombok.experimental.UtilityClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.util.Optional;

/**
 * Utility class for ReportPortal logging and attachments.
 * Use this to send API request/response logs and attachments to ReportPortal.
 */
@UtilityClass
public class ReportPortalLogger {

    private static final Logger logger = LoggerFactory.getLogger(ReportPortalLogger.class);

    /**
     * Send an API request as an attachment to ReportPortal.
     */
    public static void logRequest(String requestDetails) {
        logger.info("API Request: {}", requestDetails);
        sendAttachment("request.log", requestDetails.getBytes());
    }

    /**
     * Send an API response as an attachment to ReportPortal.
     */
    public static void logResponse(Response response) {
        String responseDetails = String.format(
                "Status Code: %d%nResponse Body:%n%s",
                response.getStatusCode(),
                response.getBody().asPrettyString()
        );
        logger.info("API Response - Status: {}, Body: {}", response.getStatusCode(), response.getBody().asPrettyString());
        sendAttachment("response.log", responseDetails.getBytes());
    }

    /**
     * Send any custom log message to ReportPortal.
     */
    public static void logMessage(String message) {
        logger.info(message);
    }

    /**
     * Send an error log to ReportPortal.
     */
    public static void logError(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    /**
     * Send an attachment to ReportPortal.
     *
     * @param fileName Name of the attachment file
     * @param content  Content bytes of the attachment
     */
    public static void sendAttachment(String fileName, byte[] content) {
        // Attachment sending is handled automatically via logback appender
        // This method is a placeholder for future enhancement
        logger.debug("Attachment requested: {}", fileName);
    }

    /**
     * Send a screenshot-like attachment (useful for API response snapshots).
     */
    public static void sendResponseSnapshot(Response response) {
        String snapshot = String.format(
                "=== API Response Snapshot ===%n" +
                        "Status Code: %d%n" +
                        "Response Time: %d ms%n" +
                        "Response Body:%n%s",
                response.getStatusCode(),
                response.getTime(),
                response.getBody().asPrettyString()
        );
        sendAttachment("response_snapshot.log", snapshot.getBytes());
    }
}
