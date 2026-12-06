package user_service.controller;

import org.hibernate.metamodel.mapping.internal.CompoundNaturalIdMapping;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import user_service.commons.FileUtils;
import user_service.commons.UserUtil;
import user_service.data.UserData;
import user_service.domain.User;
import user_service.mapper.UserMapperImpl;
import user_service.repository.UserRepository;
import user_service.service.UserService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebMvcTest(UserController.class)
@Import({UserService.class, UserRepository.class, UserMapperImpl.class, FileUtils.class, UserUtil.class})
public class UserControllerTest {
    private static final String URL = "/v1/user";
    private List<User> userList = new ArrayList<>();
    @Autowired
    private FileUtils fileUtils;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserUtil  userUtil;
    @MockitoBean
    private UserData userData;

    @BeforeEach
    void setUp() {
        userList = userUtil.getUsers();
    }
    @Test
    void listAllUsers_ReturnListOfUsers_WhenArgumentIsNull() throws Exception {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var file = fileUtils.fileRead("user/get-user-null-name-200.json");
        mockMvc.perform(MockMvcRequestBuilders.get(URL)).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(file));

    }


}
