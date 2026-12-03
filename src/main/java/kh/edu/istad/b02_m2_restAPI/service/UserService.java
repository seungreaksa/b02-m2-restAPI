package kh.edu.istad.b02_m2_restAPI.service;

import kh.edu.istad.b02_m2_restAPI.dto.UserCreateRequest;
import kh.edu.istad.b02_m2_restAPI.dto.UserResponse;
import kh.edu.istad.b02_m2_restAPI.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse create(UserCreateRequest userCreateRequest);

    UserResponse create(User user);

    void deleteById(UUID id);
}