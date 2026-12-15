package user_service.domain;

import lombok.*;

@Builder
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Setter
@ToString
public class User {
    @EqualsAndHashCode.Include
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
