package qa.pojo.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostApiResponse {
    private String title;
    private String body;
    private Integer userId;
    private Integer id;
}
