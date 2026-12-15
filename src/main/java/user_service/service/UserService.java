package user_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import user_service.domain.User;
import user_service.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> listAllOrFindByName(String firstName) {
        return firstName == null ? userRepository.listAllUsers() : userRepository.listByFirstName(firstName);
    }
    public User findByIdOrElseThrow(long id) {
        return userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
    public User save(User user) {
        return userRepository.save(user);
    }
    public void delete(long id) {
        User userRemove = findByIdOrElseThrow(id);
        userRepository.delete(userRemove);
    }
    public void update(User user) {
        findByIdOrElseThrow(user.getId());
        userRepository.update(user);
    }



}
