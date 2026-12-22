package user_service.domain;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Setter
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false,  unique = true)
    private String email;
}
