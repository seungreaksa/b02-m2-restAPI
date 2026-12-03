package kh.edu.istad.b02_m2_restAPI.mapper;

import kh.edu.istad.b02_m2_restAPI.dto.UserCreateRequest;
import kh.edu.istad.b02_m2_restAPI.dto.UserResponse;
import kh.edu.istad.b02_m2_restAPI.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse userToUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}