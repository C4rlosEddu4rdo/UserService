package user_service.controller;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import user_service.commons.FileUtils;
import user_service.commons.UserUtil;
import user_service.domain.User;
import user_service.mapper.UserMapperImpl;
import user_service.repository.UserRepository;
import user_service.service.UserService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@WebMvcTest(UserController.class)
@Import({UserService.class, UserMapperImpl.class, UserUtil.class})
public class UserControllerTest {
    private static final String URL = "/v1/user";
    private List<User> userList = new ArrayList<>();
    @Autowired
    private FileUtils fileUtils;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserUtil userUtil;
    @MockitoBean
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userList = userUtil.getUsers();
    }

    @Test
    void listAllUsers_ReturnListOfUsers_WhenArgumentIsNull() throws Exception {
        BDDMockito.when(userRepository.findAll()).thenReturn(userList);
        var file = fileUtils.fileRead("user/get-user-null-name-200.json");
        mockMvc.perform(MockMvcRequestBuilders.get(URL)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(file));

    }

    @Test
    void listAllUsers_ReturnOneOrMoreUser_WhenSuccessful() throws Exception {
        User firstUser = userList.getFirst();
        var expectedList = userList.stream().filter(u -> u.getFirstName().equalsIgnoreCase(firstUser.getFirstName())).toList();
        BDDMockito.when(userRepository.findByFirstNameIgnoreCase(expectedList.getFirst().getFirstName())).thenReturn(expectedList);
        var file = fileUtils.fileRead("user/get-user-by-name-200.json");
        mockMvc.perform(MockMvcRequestBuilders.get(URL).param("firstName", firstUser.getFirstName())).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(file));

    }

    @Test
    void listAllUsers_ReturnEmptyList_WhenUserNotFound() throws Exception {
        String nameNotExist = "x";
        BDDMockito.when(userRepository.findByFirstNameIgnoreCase(nameNotExist)).thenReturn(Collections.emptyList());

        var file = fileUtils.fileRead("user/get-user-x-name-200.json");
        mockMvc.perform(MockMvcRequestBuilders.get(URL).param("firstName", nameNotExist)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(file));

    }

    @Test
    void findById_ThrownResponseStatusException_WhenUserNotFound() throws Exception {
        long idNotExist = 99L;
        var expectedList = userList.stream().filter(u -> u.getId().equals(idNotExist)).findFirst();
        BDDMockito.when(userRepository.findById(idNotExist)).thenReturn(expectedList);
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}", idNotExist)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    void findById_ReturnUser_WhenSuccessful() throws Exception {
        User firstUser = userList.getFirst();
        BDDMockito.when(userRepository.findById(firstUser.getId())).thenReturn(userList.stream().findFirst());
        var file = fileUtils.fileRead("user/get-user-by-id-200.json");
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}", firstUser.getId())).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(file));

    }

    @Test
    void save_CreatedUser_WhenSuccessful() throws Exception {
        BDDMockito.when(userRepository.save(ArgumentMatchers.any())).thenReturn(userUtil.newSave());

        var request = fileUtils.fileRead("user/post-request-200.json");
        var response = fileUtils.fileRead("user/post-response-201.json");
        mockMvc.perform(MockMvcRequestBuilders.post(URL).content(request).contentType(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.content().json(response));
    }

    @Test
    void delete_RemoveUser_WhenSuccessful() throws Exception {
        Long id = userList.getFirst().getId();
        var expectedList = userList.stream().filter(u -> u.getId().equals(id)).findFirst();
        BDDMockito.when(userRepository.findById(id)).thenReturn(expectedList);
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", id)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    void delete_ThrownResponseStatusException_WhenUserNotFound() throws Exception {
        long idNotExist = 99L;
        BDDMockito.when(userRepository.findById(idNotExist)).thenReturn(Optional.empty());
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", idNotExist)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    void update_UpdatedUser_WhenSuccessful() throws Exception {
        Long id = userList.getFirst().getId();
        var expectedList = userList.stream().filter(u -> u.getId().equals(id)).findFirst();
        BDDMockito.when(userRepository.findById(id)).thenReturn(expectedList);
        var response = fileUtils.fileRead("user/put-request-200.json");
        mockMvc.perform(MockMvcRequestBuilders.put(URL).content(response).contentType(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    void update_ThrownResponseStatusException_WhenUserNotFound() throws Exception {
        var response = fileUtils.fileRead("user/put-request-404.json");
        mockMvc.perform(MockMvcRequestBuilders.put(URL).content(response).contentType(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @ParameterizedTest
    @MethodSource("postParameterizedTest")
    void save_ThrownBadRequest_WhenIsUserInvalid(String file, List<String> expectedError) throws Exception {
        var invalidResponse = fileUtils.fileRead(file);
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post(URL).content(invalidResponse).contentType(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isBadRequest()).andReturn();
        var error = mvcResult.getResolvedException();
        Assertions.assertThat(error.getMessage()).contains(expectedError);

    }

    @ParameterizedTest
    @MethodSource("putParameterizedTest")
    void update_ThrownBadRequest_WhenIsUserInvalid(String file, List<String> expectedError) throws Exception {
        var invalidResponse = fileUtils.fileRead(file);
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.put(URL).content(invalidResponse).contentType(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isBadRequest()).andReturn();
        var error = mvcResult.getResolvedException().getMessage();
        Assertions.assertThat(error).contains(expectedError);

    }

    private static Stream<Arguments> postParameterizedTest() {
        var allRequiredError = allRequiredError();
        var emailIsRequiredError = emailIsRequiredError();
        return Stream.of(
                Arguments.of("user/post-request-fields-blank-404.json", allRequiredError),
                Arguments.of("user/post-request-fields-null-404.json", allRequiredError),
                Arguments.of("user/post-request-email-invalid-404.json", emailIsRequiredError)
        );
    }

    private static Stream<Arguments> putParameterizedTest() {
        var allRequiredError = allRequiredError();
        allRequiredError.add("The field 'id' cannot be null");
        var emailIsRequiredError = emailIsRequiredError();
        return Stream.of(
                Arguments.of("user/put-request-fields-blank-404.json", allRequiredError),
                Arguments.of("user/put-request-fields-null-404.json", allRequiredError),
                Arguments.of("user/put-request-email-invalid-404.json", emailIsRequiredError)
        );
    }

    private static List<String> allRequiredError() {
        var firstNameError = "The field 'firstName' is required";
        var lastNameError = "The field 'lastName' is required";
        var emailIsRequiredError = "The field 'email' is required";
        return new ArrayList<>(List.of(firstNameError, lastNameError, emailIsRequiredError));
    }

    private static List<String> emailIsRequiredError() {
        var emailInvalidError = "The field 'email' is not valid";
        return Collections.singletonList(emailInvalidError);
    }

}
