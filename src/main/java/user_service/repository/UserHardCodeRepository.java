package user_service.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import user_service.data.UserData;
import user_service.domain.User;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserHardCodeRepository {
    private final UserData userData;

    public List<User> listAllUsers() {
        return userData.getUsers();
    }

    public List<User> listByFirstName(String firstName) {
        return userData.getUsers().stream().filter(user -> user.getFirstName().equalsIgnoreCase(firstName)).toList();
    }

    public Optional<User> findById(long id) {
        return userData.getUsers().stream().filter(user -> user.getId().equals(id)).findFirst();
    }
    public User save(User user) {
        var newId = userData.getUsers().stream().mapToLong(User::getId).max().orElse(0L) + 1;
        user.setId(newId);
        userData.getUsers().add(user);
        return user;
    }
    public void delete(User user) {
        userData.getUsers().remove(user);
    }
    public void update(User user) {
        var usersList = userData.getUsers();
        usersList.stream().filter(u -> u.getId().equals(user.getId())).findFirst().ifPresent(userIndex -> usersList.set(usersList.indexOf(userIndex), user));
    }

}
