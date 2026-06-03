package qa.pojo.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetApiResponse {
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}
