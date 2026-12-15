package user_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import user_service.domain.User;
import user_service.dto.request.UserPostRequest;
import user_service.dto.request.UserPutRequest;
import user_service.dto.response.UserGetResponse;
import user_service.mapper.UserMapper;
import user_service.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<UserGetResponse>> listAllUsers( @RequestParam(required = false) String firstName) {
        var users = userService.listAllOrFindByName(firstName);
        var userGetResponseList = userMapper.toUserGetResponseList(users);
        return ResponseEntity.ok(userGetResponseList);

    }
    @GetMapping("/{id}")
    public ResponseEntity<UserGetResponse> findById(@PathVariable long id) {
        var user = userService.findByIdOrElseThrow(id);
        var userGetResponse = userMapper.userToUserGetResponse(user);
        return ResponseEntity.ok(userGetResponse);
    }

    @PostMapping
    public ResponseEntity<UserGetResponse> save(@RequestBody @Valid UserPostRequest userPostRequest) {
        User user = userMapper.userPostRequestToUser(userPostRequest);
        User userSave = userService.save(user);
        var userGetResponse = userMapper.userToUserGetResponse(userSave);
        return ResponseEntity.status(HttpStatus.CREATED).body(userGetResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping
    public ResponseEntity<Void> update(@RequestBody @Valid UserPutRequest userPutRequest) {
        User user = userMapper.toUser(userPutRequest);
        userService.update(user);
        return ResponseEntity.noContent().build();
    }

}
