package in.coadingage.blooms.service.impl;

import in.coadingage.blooms.dto.UserRequest;
import in.coadingage.blooms.dto.UserResponse;
import in.coadingage.blooms.models.Users;
import in.coadingage.blooms.repository.UsersRepository;
import in.coadingage.blooms.service.UserService;
import in.coadingage.blooms.utils.RandomIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserCategoryImpl implements UserService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public void registerUser(UserRequest userRequest) {
        Users user = new Users();
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setName(userRequest.getName());
        user.setProfileUrl(userRequest.getProfileUrl());
        user.setPassword(userRequest.getPassword());
        user.setRole("USER");
        user.setId(RandomIdUtils.generateRandomId(10));
        usersRepository.save(user);
    }

    @Override
    public UserResponse getUserById(String userId) {
        UserResponse response = new UserResponse();
        Users user = usersRepository.findById(userId).orElse(null);
        if (user != null) {
            response.setUsername(user.getUsername());
            response.setEmail(user.getEmail());
            response.setName(user.getName());
            response.setProfileUrl(user.getProfileUrl());
            return response;
        }
        return response;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<UserResponse> responses = usersRepository.findAll().stream().map(user -> {
            UserResponse response = new UserResponse();
            response.setUsername(user.getUsername());
            response.setEmail(user.getEmail());
            response.setName(user.getName());
            response.setProfileUrl(user.getProfileUrl());
            return response;
        }).toList();
        return responses;
    }

    @Override
    public boolean deleteUserById(String userId) {
        if (!usersRepository.findById(userId).isPresent()) {
            return false;
        }
        usersRepository.deleteById(userId);
        return true;
    }

    @Override
    public UserResponse updateUser(UserRequest userRequest) {
        UserResponse response = new UserResponse();

        Users user = usersRepository.findById(userRequest.getId()).orElse(null);

        if (user != null) {
            user.setUsername(userRequest.getUsername());
            user.setEmail(userRequest.getEmail());
            user.setName(userRequest.getName());
            user.setProfileUrl(userRequest.getProfileUrl());
            usersRepository.save(user);

            response.setUsername(user.getUsername());
            response.setEmail(user.getEmail());
            response.setName(user.getName());
            response.setProfileUrl(user.getProfileUrl());
            return response;
        }
        return response;
    }



}
