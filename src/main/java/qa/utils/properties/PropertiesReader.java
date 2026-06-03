package qa.utils.properties;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {
    private static final Properties properties = new Properties();

    public PropertiesReader() {
        getAppProperties();
    }

    private void getAppProperties() {
        try (InputStream inputStream = PropertiesReader.class.getClassLoader().getResourceAsStream("app.properties")) {
            properties.load(inputStream);
        } catch (final IOException e) {
            e.printStackTrace();
        }
    }

    public int getMaxRetriesFromPropertiesFile() {
        return Integer.parseInt(properties.getProperty("retry.defaultMaxRetries"));
    }

    public int getMaxRetriesUpperCapFromPropertiesFile() {
        return Integer.parseInt(properties.getProperty("retry.maxRetriesUpperCap"));
    }

    public int getRetryDelayFromPropertiesFile() {
        return Integer.parseInt(properties.getProperty("retry.delayInSeconds"));
    }

    public int getAPIRetryMaxPollTimeInSeconds() {
        return Integer.parseInt(properties.getProperty("api.retry.maxPollTimeInSeconds"));
    }

    public int getAPIRetryPollInterval() {
        return Integer.parseInt(properties.getProperty("api.retry.pollInterval"));
    }

    public String getMockServerAdminUrl() {
        return properties.getProperty("mockserver.admin.url");
    }
}
