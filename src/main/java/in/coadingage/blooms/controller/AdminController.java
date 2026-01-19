package in.coadingage.blooms.controller;

import in.coadingage.blooms.Database;
import in.coadingage.blooms.dto.UserRequest;
import in.coadingage.blooms.dto.UserResponse;
import in.coadingage.blooms.models.Users;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @PostMapping
    public void createUser(UserRequest userRequest) {
        Users user = new Users();

        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setName(userRequest.getName());
        user.setProfileUrl(userRequest.getProfileUrl());
        user.setPassword(userRequest.getPassword());

        user.setId(String.valueOf(System.currentTimeMillis()));
        user.setRole("admin");

        Database database = Database.getInstance();
        database.getUserList().add(user);
        System.out.println(database.getUserList().size());
    }

    @GetMapping
    public UserResponse getUserByEmailPass(String email, String password) {
        List<Users> users = Database.getInstance().getUserList();

        UserResponse userResponse = new UserResponse();

        for (Users user : users) {
            if(user.getRole().equals("admin")){
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                userResponse.setUsername(user.getUsername());
                userResponse.setEmail(user.getEmail());
                userResponse.setName(user.getName());
                userResponse.setProfileUrl(user.getProfileUrl());

                return userResponse;
            }
            }
        }
        return userResponse;
    }

    @GetMapping("/all")
    public List<UserResponse> getAllUsers() {
        List<Users> users = Database.getInstance().getUserList();
        List<UserResponse> userResponses = new ArrayList<>();
        for (Users user : users) {
            if (user.getRole().equals("admin")) {
                UserResponse userResponse = new UserResponse();
                userResponse.setUsername(user.getUsername());
                userResponse.setEmail(user.getEmail());
                userResponse.setName(user.getName());
                userResponse.setProfileUrl(user.getProfileUrl());
                userResponses.add(userResponse);
            }
        }
        return userResponses;
    }

    @DeleteMapping
    public boolean deleteUserByEmail(String email) {
        List<Users> users = Database.getInstance().getUserList();
        for (Users user : users) {
            if(user.getRole().equals("admin")) {
                if (user.getEmail().equals(email)) {
                    users.remove(user);
                    return true;
                }
            }
        }
        return false;
    }

    @PutMapping
    public UserResponse updateUserProfile(UserRequest userRequest) {
        List<Users> users = Database.getInstance().getUserList();

        UserResponse userResponse = new UserResponse();

        for (Users user : users) {
            if(user.getRole().equals("admin")) {
                if (user.getEmail().equals(userRequest.getEmail())) {
                    user.setUsername(userRequest.getUsername());
                    user.setName(userRequest.getName());
                    user.setProfileUrl(userRequest.getProfileUrl());
                    user.setPassword(userRequest.getPassword());

                    userResponse.setUsername(user.getUsername());
                    userResponse.setEmail(user.getEmail());
                    userResponse.setName(user.getName());
                    userResponse.setProfileUrl(user.getProfileUrl());

                    return userResponse;
                }
            }
        }
        return userResponse;
    }
}





