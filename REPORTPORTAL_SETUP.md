# ReportPortal Integration Setup

## Files Created

```
src/main/resources/
├── reportportal.properties    # ReportPortal configuration
└── logback.xml                # Logback config with RP appender

src/main/java/qa/utils/reportportal/
├── ReportPortalLogger.java    # Utility for logging/attachments
└── ReportPortalTestListener.java  # TestNG listener for RP events

src/test/resources/
└── testng.xml                 # Test suite with RP listeners
```

## Setup Steps

### 1. Get ReportPortal Credentials

1. Login to your ReportPortal instance (https://reportportal.io or self-hosted)
2. Go to your project settings
3. Copy your **UUID** (access token)

### 2. Configure reportportal.properties

Edit `src/main/resources/reportportal.properties`:

```properties
rp.endpoint = https://reportportal.io
rp.uuid = YOUR_UUID_HERE          # Paste your UUID from step 1
rp.project = YOUR_PROJECT_NAME    # Your RP project name
rp.launch = api-automation        # Launch name (can be dynamic)
```

### 3. Run Tests

```bash
# Run with testng.xml
mvn test -DsuiteXmlFile=testng.xml

# Or run directly
mvn test
```

## Usage in Tests

### Automatic Logging
The `ReportPortalTestListener` automatically logs:
- Test start
- Test pass/fail/skip
- Error messages and stack traces

### Manual Logging with ReportPortalLogger

```java
import qa.utils.reportportal.ReportPortalLogger;

@Test
public void myTest() {
    // Log custom messages
    ReportPortalLogger.logMessage("Starting API call");
    
    // Log request/response
    ReportPortalLogger.logRequest(requestBody);
    ReportPortalLogger.logResponse(response);
    
    // Send attachments
    ReportPortalLogger.sendAttachment("screenshot.png", imageBytes);
    
    // Log errors
    ReportPortalLogger.logError("API failed", exception);
}
```

### Integrate with API Framework

To automatically log API requests/responses, modify `RestClient.java`:

```java
public RestClient sendRequest() {
    // ... existing code ...
    
    // Add ReportPortal logging
    ReportPortalLogger.logRequest(requestSpecification.toString());
    ReportPortalLogger.logResponse(response);
    
    return this;
}
```

## Dynamic Launch Name

Use environment variables for dynamic launch names:

```bash
export RP_LAUNCH="api-automation-${BUILD_NUMBER}"
mvn test
```

Or in code, set via system property:
```java
System.setProperty("rp.launch", "my-custom-launch");
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| No logs in RP | Check UUID and endpoint in properties |
| Connection refused | Verify RP server is accessible |
| Empty attachments | Check file path and content |
| Duplicate logs | Ensure only one RP listener is active |
