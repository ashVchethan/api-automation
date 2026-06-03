# API Automation Framework - Project Context

## Overview
A Java-based API automation framework for REST API testing using Rest Assured, TestNG, and Jackson for JSON serialization.

## Tech Stack
- **Java 17**
- **Rest Assured 5.4.0** - REST API testing library
- **TestNG 7.9.0** - Testing framework
- **Jackson 2.17.0** - JSON serialization/deserialization
- **Lombok 1.18.32** - Boilerplate code reduction
- **Awaitility 4.2.1** - Async testing/wait utilities
- **Log4j2/SLF4J** - Logging
- **ReportPortal** - Test reporting integration

## Project Structure

```
src/
├── main/java/qa/
│   ├── api/                    # Core API utilities
│   │   ├── BaseApiHelper       # Base helper for sending requests
│   │   ├── BaseHelper          # Base helper with response parsing
│   │   └── JsonTestService     # Service layer for JSON API tests
│   ├── enums/                  # Enumerations
│   │   ├── RequestType         # GET, POST, PUT, DELETE, PATCH
│   │   ├── StatusCode          # HTTP status codes (200, 201, 400, etc.)
│   │   └── ApiEndPoints        # API endpoint URIs
│   ├── helpers/                # Test helpers
│   │   ├── ServiceHelper       # Interface for test flow (init/process/validate/transform/test)
│   │   └── jsontest/           # JSON test specific helpers
│   │       ├── GetRequestHelper
│   │       └── PostRequestHelper
│   ├── pojo/                   # POJOs for request/response
│   │   ├── request/
│   │   │   └── PostApiRequest
│   │   └── response/
│   │       ├── GetApiResponse
│   │       └── PostApiResponse
│   └── utils/
│       ├── rest/               # REST client utilities
│       │   ├── RestClient              # Main client with builder pattern
│       │   ├── RequestBuilder          # Request specification builder
│       │   ├── APIRequestBuilder       # Interface for building requests
│       │   ├── APIRequestExecutor      # Interface for executing requests
│       │   ├── APIResponseHandler      # Interface for handling responses
│       │   ├── APIRetryHandler         # Retry logic with Awaitility
│       │   ├── RestAssuredRequestBuilder
│       │   ├── RestAssuredRequestExecutor
│       │   └── RestAssuredResponseHandler
│       ├── properties/
│       │   └── PropertiesReader        # Load app.properties
│       └── JsonUtils           # JSON parsing utilities
└── test/java/qa/test/
    └── json/
        └── JsonTests           # Example test class
```

## Key Components

### RestClient
Builder-pattern based HTTP client that:
- Supports all HTTP methods (GET, POST, PUT, DELETE, PATCH)
- Built-in retry mechanism with configurable poll time/interval
- Request/response logging
- Status code assertion
- Returns typed responses via POJOs

### Request Flow
1. `RequestBuilder` - Constructs request specification (URI, headers, body, params)
2. `RestClient` - Executes request with optional retry
3. `APIResponseHandler` - Logs and validates response
4. Response deserialized to POJO via `JsonUtils`

### Test Helper Pattern
Tests follow a fluent interface pattern:
```java
GetRequestHelper.builder()
    .statusCode(StatusCode.OK)
    .build()
    .process()    // Execute request, parse response
    .test();      // Validate assertions
```

Flow: `init()` → `process()` → `validate()` → `transform()` → `test()`

## Configuration

### app.properties
```properties
# Retry Utils
retry.defaultMaxRetries=3
retry.delayInSeconds=2
retry.maxRetriesUpperCap=5

# API Retry
api.retry.maxPollTimeInSeconds=20
api.retry.pollInterval=5
```

## External API Used
- **JSONPlaceholder** (https://jsonplaceholder.typicode.com)
  - GET `/posts/1` - Fetch single post
  - POST `/posts` - Create new post

## Build & Run
```bash
# Build
mvn clean install

# Run tests
mvn test
```

## Design Patterns
- **Builder Pattern** - RestClient, RequestBuilder, Test Helpers
- **Strategy Pattern** - APIRequestBuilder/Executor/ResponseHandler interfaces
- **Fluent Interface** - Test helper chaining
- **POJO Serialization** - Jackson for JSON mapping
