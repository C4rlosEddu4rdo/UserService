package user_service.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@JsonPropertyOrder({"id","firstName","lastName","email"})
public class UserGetResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
