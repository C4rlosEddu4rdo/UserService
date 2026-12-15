package user_service.data;

import org.springframework.stereotype.Component;
import user_service.domain.User;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserData {
    private final List<User> users = new ArrayList<User>();

    {
        User john = User.builder().id(1L).firstName("John").lastName("Doe").email("ReadDead@Gaming.com").build();
        User percy = User.builder().id(2L).firstName("Percy").lastName("Jackson").email("ReadDead@Gaming.com").build();
        users.addAll(List.of(john, percy));
    }

    public List<User> getUsers() {
        return users;
    }
}
