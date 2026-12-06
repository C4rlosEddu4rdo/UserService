package user_service.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import user_service.data.UserData;
import user_service.domain.User;

import java.util.List;
import java.util.Optional;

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

    public Optional<User> findById(long id) {
        return userData.getUsers().stream().filter(user -> user.getId() == id).findFirst();
    }

}
