package kh.edu.istad.m2restapi.service;

import kh.edu.istad.m2restapi.dto.CreateUserRequest;
import kh.edu.istad.m2restapi.dto.UserResponse;
import kh.edu.istad.m2restapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse create(CreateUserRequest createUserRequest);

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    void deleteById(UUID id);
}
