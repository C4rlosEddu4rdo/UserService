package user_service.dto.request;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserPostRequest {
    private String firstName;
    private String lastName;
    private String email;
}
