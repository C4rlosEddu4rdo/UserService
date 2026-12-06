package user_service.service;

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
        return firstName == null ? userRepository.listAllUsers() : userRepository.listByFirstName(firstName);
    }


}
