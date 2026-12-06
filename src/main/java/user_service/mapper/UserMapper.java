package user_service.mapper;

import org.mapstruct.Mapper;
import user_service.domain.User;
import user_service.dto.response.UserGetResponse;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserGetResponse userToUserGetResponse(User user);

    List<UserGetResponse> toUserGetResponseList(List<User> users);
}
