package user_service.mapper;

import org.mapstruct.Mapper;
import user_service.domain.User;
import user_service.dto.request.UserPostRequest;
import user_service.dto.request.UserPutRequest;
import user_service.dto.response.UserGetResponse;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserGetResponse userToUserGetResponse(User user);

    UserPutRequest toPutRequest(User user);
    User toUser (UserPutRequest userPutRequest);

    List<UserGetResponse> toUserGetResponseList(List<User> users);


    User userPostRequestToUser(UserPostRequest userPostRequest);
}
