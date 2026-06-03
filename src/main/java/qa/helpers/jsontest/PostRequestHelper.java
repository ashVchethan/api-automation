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
public class PostRequestHelper extends BaseHelper implements ServiceHelper {
    private PostApiResponse response;

    @Override
    public ServiceHelper init() {
        return this;
    }

    @Override
    public ServiceHelper process() {
        PostApiRequest postApiRequest = new PostApiRequest().setUserId(1)
                .setTitle("Ashwi")
                .setBody("fit");
        response = parseResponse(JsonTestService.PostJsonRequest(postApiRequest, StatusCode.CREATED), PostApiResponse.class);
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
        Assert.assertEquals(response.getTitle(), "Ashwi", "Title should be Ashwi");
        Assert.assertEquals(response.getBody(), "fit", "Body should be fit");
        return this;
    }
}
