package qa.api;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import qa.enums.StatusCode;
import qa.utils.JsonUtils;

import java.util.Map;

@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
public class BaseHelper {
    public StatusCode statusCode;
    protected Map<String, String> headers;

    protected <T> T parseResponse(String response, Class<T> valueType) {
        if(response==null){
            return null;
        }

        return JsonUtils.parseJsonString(response, valueType);
    }
}
