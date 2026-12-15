package user_service.commons;

import org.springframework.stereotype.Component;
import user_service.domain.User;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserUtil {

    public List<User> getUsers() {
        User john = User.builder().id(1L).firstName("John").lastName("Doe").email("test@Gaming.com").build();
        User percy = User.builder().id(2L).firstName("Percy").lastName("Jackson").email("test@Gaming.com").build();
        return new ArrayList<>(List.of(john,percy));
    }
    public User newSave() {
        return User.builder().id(3L).firstName("Carlos").lastName("Edu").email("NovoEmail@gmail.com").build();
    }
}
