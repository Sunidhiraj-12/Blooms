package in.coadingage.blooms.service;

import in.coadingage.blooms.dto.UserRequest;
import in.coadingage.blooms.dto.UserResponse;

import java.util.List;

public interface UserService {

    void registerUser(UserRequest userRequest);
    UserResponse getUserById(String userId);
    List<UserResponse> getAllUsers();
    boolean deleteUserById(String userId);
    UserResponse updateUser(UserRequest userRequest);
}
