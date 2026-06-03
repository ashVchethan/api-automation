package qa.helpers.jsontest;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.testng.Assert;
import qa.api.BaseHelper;
import qa.api.JsonTestService;
import qa.helpers.ServiceHelper;

@Getter
@Setter
@SuperBuilder
public class DeleteRequestHelper extends BaseHelper implements ServiceHelper {

    private String response;

    @Override
    public ServiceHelper init() {
        return this;
    }

    @Override
    public ServiceHelper process() {
        response = JsonTestService.DeleteJsonRequest(statusCode);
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
        Assert.assertNotNull(response, "Response should not be null");
        return this;
    }
}