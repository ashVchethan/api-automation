package qa.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApiEndPoints {
    GET_JSON_REQUEST("https://jsonplaceholder.typicode.com/posts/1"),
    POST_JSON_REQUEST("https://jsonplaceholder.typicode.com/posts"),
    PUT_JSON_REQUEST("https://jsonplaceholder.typicode.com/posts/1"),
    DELETE_JSON_REQUEST("https://jsonplaceholder.typicode.com/posts/1");

    private final String uri;
}
