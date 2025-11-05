package jsonPlaceholder.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}
