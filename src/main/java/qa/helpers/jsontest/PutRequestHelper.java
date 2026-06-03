package qa.helpers.jsontest;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.testng.Assert;
import qa.api.BaseHelper;
import qa.api.JsonTestService;
import qa.enums.StatusCode;
import qa.helpers.ServiceHelper;
import qa.pojo.request.PostApiRequest;
import qa.pojo.response.PostApiResponse;

@Getter
@Setter
@SuperBuilder
public class PutRequestHelper extends BaseHelper implements ServiceHelper {

    private PostApiResponse response;

    @Override
    public ServiceHelper init() {
        return this;
    }

    @Override
    public ServiceHelper process() {
        PostApiRequest putApiRequest = new PostApiRequest()
                .setUserId(1)
                .setTitle("Updated Title")
                .setBody("Updated Body");
        response = parseResponse(JsonTestService.PutJsonRequest(putApiRequest, statusCode), PostApiResponse.class);
        return this;
    }

    @Override
    public ServiceHelper validate() {
        return this;
    }

    @Override
    public ServiceHelper transform() {
        return this;
    }

    @Override
    public ServiceHelper test() {
        Assert.assertEquals(response.getTitle(), "Updated Title", "Title should be Updated Title");
        Assert.assertEquals(response.getBody(), "Updated Body", "Body should be Updated Body");
        Assert.assertEquals(response.getId(), Integer.valueOf(1), "Id should be 1");
        return this;
    }
}