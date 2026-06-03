package qa.helpers.jsontest;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.testng.Assert;
import qa.api.BaseHelper;
import qa.api.JsonTestService;
import qa.enums.StatusCode;
import qa.helpers.ServiceHelper;
import qa.pojo.response.GetApiResponse;

@Getter
@Setter
@SuperBuilder
public class GetRequestHelper extends BaseHelper implements ServiceHelper {

    private GetApiResponse response;

    @Override
    public ServiceHelper init() {
        return this;
    }

    @Override
    public ServiceHelper process() {
        if(StatusCode.OK.getCode() == 200) {
            response = parseResponse(JsonTestService.GetJsonRequest(statusCode), GetApiResponse.class);
        } else
            Assert.fail("Status code not handled");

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
        Assert.assertEquals((int) response.getId(), 1, "incorrect id");
        return this;
    }
}
