package user_service.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import user_service.commons.UserUtil;
import user_service.domain.User;
import user_service.repository.UserHardCodeRepository;
import user_service.repository.UserRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @InjectMocks
    private UserService userService;
    @Mock
    private UserRepository userRepository;
    private final UserUtil userUtil = new UserUtil();
    private List<User> userList = new ArrayList<>();

    @BeforeEach
    void setUp() {
        userList = userUtil.getUsers();
    }

    @Test
    void listAllOrFindByName_ReturnListOfUsers_WhenArgumentIsNull() {
        BDDMockito.when(userRepository.findAll()).thenReturn(userList);
        var usersNull = userService.listAllOrFindByName(null);
        Assertions.assertThat(usersNull).isNotEmpty().hasSameElementsAs(userList);
    }
    @Test
    void listAllOrFindByName_ReturnEmptyList_WhenUserNotFound() {
        var name = "not found";
        BDDMockito.when(userRepository.findByFirstNameIgnoreCase(name)).thenReturn(Collections.emptyList());
        var usersNotFound = userService.listAllOrFindByName(name);
        Assertions.assertThat(usersNotFound).isNotNull().isEmpty();
    }
    @Test
    void listAllOrFindByName_ReturnOnrOrMore_WhenUserNotFound() {
        var firstUser = userList.getFirst();
        BDDMockito.when(userRepository.findByFirstNameIgnoreCase(firstUser.getFirstName())).thenReturn(List.of(firstUser));
        var users = userRepository.findByFirstNameIgnoreCase(firstUser.getFirstName());
        Assertions.assertThat(users).isNotEmpty().containsExactly(firstUser);
    }
    @Test
    void findByIdOrElseThrown_ReturnUser_WhenSuccess() {
        var firstUser = userList.getFirst();
        BDDMockito.when(userRepository.findById(firstUser.getId())).thenReturn(Optional.of(firstUser));
        var userId = userService.findByIdOrElseThrow(firstUser.getId());
        Assertions.assertThat(userId).isEqualTo(firstUser);
    }
    @Test
    void findByIdOrElseThrown_ThrownResponseStatusException_WhenUserNotFound() {
        long idNotExist = 99L;
        BDDMockito.when(userRepository.findById(idNotExist)).thenReturn(Optional.empty());
        Assertions.assertThatException().isThrownBy(() -> userService.findByIdOrElseThrow(idNotExist))
                .isInstanceOf(ResponseStatusException.class).withMessageContaining("User not found");
    }
    @Test
    void save_CreatedUser_WhenSuccessful() {
        User userNewSave = userUtil.newSave();
        BDDMockito.when(userRepository.save(userNewSave)).thenReturn(userNewSave);
        User save = userService.save(userNewSave);
        Assertions.assertThat(save).isEqualTo(userNewSave).hasNoNullFieldsOrProperties();
    }
    @Test
    void delete_RemoveUser_WhenSuccessful() {
        User firstUser = userList.getFirst();
        BDDMockito.when(userRepository.findById(firstUser.getId())).thenReturn(Optional.of(firstUser));
        Assertions.assertThatNoException().isThrownBy(() -> userService.delete(firstUser.getId()));
        BDDMockito.then(userRepository).should().delete(firstUser);
    }
    @Test
    void delete_ThrownResponseStatusException_WhenUserNotFound() {
        long idNotExist = 99L;
        BDDMockito.when(userRepository.findById(idNotExist)).thenReturn(Optional.empty());
        Assertions.assertThatException().isThrownBy(() -> userService.delete(idNotExist))
                .isInstanceOf(ResponseStatusException.class)
                .withMessageContaining("User not found");
        BDDMockito.then(userRepository).shouldHaveNoMoreInteractions();
    }
    @Test
    void update_UpdatedUser_WhenSuccessful() {
        User firstUser = userList.getFirst();
        User userUpdate = User.builder().id(firstUser.getId())
                .firstName("newName").lastName("newName").email("newEmail@gamil.com").build();
        BDDMockito.when(userRepository.findById(firstUser.getId())).thenReturn(Optional.of(firstUser));
        Assertions.assertThatNoException().isThrownBy(() -> userService.update(userUpdate));
        BDDMockito.then(userRepository).should().save(firstUser);
    }
    @Test
    void update_ThrownResponseStatusException_WhenUserNotFound() {
        User firstUser = userList.getFirst();
        BDDMockito.when(userRepository.findById(firstUser.getId())).thenReturn(Optional.empty());
        Assertions.assertThatException().isThrownBy(() -> userService.update(firstUser))
                .isInstanceOf(ResponseStatusException.class).withMessageContaining("User not found");
        BDDMockito.then(userRepository).shouldHaveNoMoreInteractions();
    }
}
