package user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import user_service.domain.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByFirstNameIgnoreCase(String firstName);
}
