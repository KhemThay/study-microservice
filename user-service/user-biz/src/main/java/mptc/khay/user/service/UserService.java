package mptc.khay.user.service;

import mptc.khay.commoncore.core.PageResponse;
import mptc.khay.user.dto.UserCreateRequest;
import mptc.khay.user.dto.UserResponse;
import mptc.khay.user.dto.UserUpdateRequest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponse create(UserCreateRequest userCreateRequest);

    UserResponse update(String id, UserUpdateRequest userUpdateRequest);

    UserResponse getById(String id);

    void deleteById(String id);

    UserResponse getByUsername(String username);

    PageResponse<UserResponse> getUsersByRoleName(String roleName, Pageable pageable);

    PageResponse<UserResponse> getUsers(PageRequest of);

}
