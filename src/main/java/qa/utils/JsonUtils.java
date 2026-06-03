package qa.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.experimental.UtilityClass;
import org.testng.Assert;

@UtilityClass
public class JsonUtils {
    public <T> T parseJsonString(String json, Class<T> clazz) {
        if (json == null) {
            return null;
        } else {
            try {
                ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(json, clazz);
            } catch (JsonProcessingException e) {
                Assert.fail(String.format("Failed to parse JSON string to object: %s", e.getMessage()));
                return null;
            }
        }
    }
}
