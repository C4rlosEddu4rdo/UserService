package user_service.repository;

import org.assertj.core.api.Assertions;
import org.hibernate.sql.Update;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import user_service.commons.UserUtil;
import user_service.data.UserData;
import user_service.domain.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserRepositoryTest {
    @InjectMocks
    private UserRepository userRepository;
    @Mock
    private UserData userData;
    private List<User> userList = new ArrayList<>();
    private final UserUtil userUtil = new UserUtil();

    @BeforeEach
    void setUp() {
        userList = userUtil.getUsers();
    }

    @Test
    void listAllUsers_ReturnAllUsers_WhenSuccess() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var users = userRepository.listAllUsers();
        Assertions.assertThat(users).hasSize(userList.size()).hasSameElementsAs(userList);
    }
    @Test
    void listByFirstName_ReturnOneOrMoreUser_WhenUserFound() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var firstUser = userList.getFirst();
        var users = userRepository.listByFirstName(firstUser.getFirstName());
        Assertions.assertThat(users).isNotEmpty().hasSameElementsAs(userList.stream().filter(u -> u.getFirstName().equalsIgnoreCase(firstUser.getFirstName())).toList());
    }
    @Test
    void listByFirstName_ReturnEmptyList_WhenUserNotFound() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var users = userRepository.listByFirstName(null);
        Assertions.assertThat(users).isNotNull().isEmpty();
    }
    @Test
    void findById_ReturnUser_WhenSuccess() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var firstUser = userList.getFirst();
        var userId = userRepository.findById(firstUser.getId());
        Assertions.assertThat(userId).isPresent().get().isEqualTo(firstUser);
    }
    @Test
    void findById_ReturnEmptyList_WhenUserNotFound() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var userId = userRepository.findById(999L);
        Assertions.assertThat(userId).isEmpty();
    }
    @Test
    void  save_CreatedUser_WhenSuccessful() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        int initialListSize = userList.size();
        User userNewSave = userUtil.newSave();
        User save = userRepository.save(userNewSave);
        var userId = userRepository.findById(save.getId());
        Assertions.assertThat(userList).hasSize(initialListSize + 1);
        Assertions.assertThat(userId).isPresent().contains(save);
    }
    @Test
    void delete_RemoveUser_WhenSuccessful() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        int initialListSize = userList.size();
        User firstUser = userList.getFirst();
        userRepository.delete(firstUser);
        Assertions.assertThat(userList).hasSize(initialListSize - 1).isNotEmpty().doesNotContain(firstUser);
    }
    @Test
    void update_UpdatedUser_WhenSuccessful() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        int initialListSize = userList.size();
        User firstUser = userList.getFirst();

        User userUpdate = User.builder().id(firstUser.getId())
                .firstName("newName").lastName("newName").email("newEmail@gamil.com").build();
        userRepository.update(userUpdate);

        User firstUserUpdated = userList.getFirst();

        Assertions.assertThat(userList).hasSize(initialListSize);
        Assertions.assertThat(firstUserUpdated).usingRecursiveComparison().isEqualTo(userUpdate);


    }
}
