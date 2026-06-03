package qa.utils.rest;

public interface APIRequestExecutor<P> {
    void executeRequest();
    P getResponse();
}
