package qa.pojo.request;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class PostApiRequest {
    private String title;
    private String body;
    private Integer userId;
}
