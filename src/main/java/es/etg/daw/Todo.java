package es.etg.daw;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Todo {

    private static final String USER_ID = "userId";
    private static final String COMPLETED = "completed";

    @JsonProperty(USER_ID)
    private int userId;

    private int id;
    private String title;

    @JsonProperty(COMPLETED)
    private boolean completed;
}