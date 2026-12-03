package kh.edu.istad.b02_m2_restAPI.mapper;

import kh.edu.istad.b02_m2_restAPI.dto.UserResponse;
import kh.edu.istad.b02_m2_restAPI.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse userToUserResponse(User user);
}