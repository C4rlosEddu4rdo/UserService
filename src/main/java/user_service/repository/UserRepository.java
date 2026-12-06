package user_service.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import user_service.data.UserData;
import user_service.domain.User;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final UserData userData;

    public List<User> listAllUsers() {
        return userData.getUsers();
    }

    public List<User> listByFirstName(String firstName) {
        return userData.getUsers().stream().filter(user -> user.getFirstName().equalsIgnoreCase(firstName)).toList();
    }

}
