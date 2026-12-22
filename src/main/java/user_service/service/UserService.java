package user_service.service;

import academy.devdojo.commos.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import user_service.domain.User;
import user_service.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;

    public List<User> listAllOrFindByName(String firstName) {
        return firstName == null ? userRepository.findAll() : userRepository.findByFirstNameIgnoreCase(firstName);
    }

    public User findByIdOrElseThrow(long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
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
        userRepository.save(user);
    }


}
