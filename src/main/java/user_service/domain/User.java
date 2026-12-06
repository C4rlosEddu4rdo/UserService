package user_service.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class User {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
