package in.coadingage.blooms.controller;

import in.coadingage.blooms.Database;
import in.coadingage.blooms.dto.UserRequest;
import in.coadingage.blooms.dto.UserResponse;
import in.coadingage.blooms.models.Users;
import in.coadingage.blooms.repository.UsersRepository;
import in.coadingage.blooms.service.UserService;
import in.coadingage.blooms.service.impl.UserCategoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserCategoryImpl userService;

    @PostMapping
    public void registrUser(@RequestBody UserRequest userRequest){
        userService.registerUser(userRequest);
    }

    @GetMapping
    public UserResponse getUserById(@RequestParam String userId) {
        return userService.getUserById(userId);
    }

    @GetMapping("/all")
    public List<UserResponse> getAllUsers(){
        return userService.getAllUsers();
    }

    @DeleteMapping
    public  boolean deleteUserById(@RequestParam String userId){
        return userService.deleteUserById(userId);
    }

    @PutMapping
    public UserResponse updateUserProfile(@RequestBody UserRequest userRequest){
        return userService.updateUser(userRequest);
    }












    // signup - create user
    // sign in - fetch user

    // update user details

    // crud...

    //    List<Users> userList = new ArrayList<>();
//    @Autowired
//    private UsersRepository userRepository;
//
//    public static void main(String[] args) {
//        UserController userController = new UserController();
//
//        UserRequest userRequest = new UserRequest("sunidhi@123", "https://profile.url/sunidhi", "Sunidhi Raj", "sunidhihisua@gmail.com", "sunidhi_raj");
//        userController.createUser(userRequest);
//
//        List<UserResponse> users =userController.getAllUsers();
//        for (UserResponse users1 : users) {
//            System.out.println(users1.getEmail());
//        }
//        userController.getUserByEmailPass("sunidhihisua@gmail.com", "sunidhi@123");
//
//    }
//
//    @PostMapping
//    public void createUser(UserRequest userRequest) {
//        Users user = new Users();
//
//        user.setUsername(userRequest.getUsername());
//        user.setEmail(userRequest.getEmail());
//        user.setName(userRequest.getName());
//        user.setProfileUrl(userRequest.getProfileUrl());
//        user.setPassword(userRequest.getPassword());
//        user.setRole("USER");
//        user.setId(String.valueOf(System.currentTimeMillis()));
//
////        Database database = Database.getInstance();
////        database.getUserList().add(user);
////        System.out.println(database.getUserList().size());
//
//        userRepository.save(user);
//    }
//
//    @GetMapping
//    public UserResponse getUserByEmailPass(String email, String password) {
////        List<Users> users = Database.getInstance().getUserList();
//
//        Optional<Users> users = userRepository.findByEmailAndPassword(email, password);
//        UserResponse userResponse = new UserResponse();
//
//        if(users.isPresent()) {
//            Users user = users.get();
//            if(user.getRole().equals("USER")) {
//
//                userResponse.setUsername(user.getUsername());
//                userResponse.setEmail(user.getEmail());
//                userResponse.setName(user.getName());
//                userResponse.setProfileUrl(user.getProfileUrl());
//
//                return userResponse;
//            }
//        }
//
////        for (Users user : users) {
////            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
////                if(user.getRole().equals("USER")) {
////
////                    userResponse.setUsername(user.getUsername());
////                    userResponse.setEmail(user.getEmail());
////                    userResponse.setName(user.getName());
////                    userResponse.setProfileUrl(user.getProfileUrl());
////
////                    return userResponse;
////                }
////            }
////        }
//        return userResponse;
//    }
//
//    @GetMapping("/all")
//    public List<UserResponse> getAllUsers() {
////        List<Users> users = Database.getInstance().getUserList();
////        List<UserResponse> userResponses = new ArrayList<>();
////        for (Users user : users) {
////            if(user.getRole().equals("USER")) {
////                UserResponse userResponse = new UserResponse();
////                userResponse.setUsername(user.getUsername());
////                userResponse.setEmail(user.getEmail());
////                userResponse.setName(user.getName());
////                userResponse.setProfileUrl(user.getProfileUrl());
////                userResponses.add(userResponse);
////            }
////        }
//
//        List<Users> users = userRepository.findAll();
//        List<UserResponse> userResponses = new ArrayList<>();
//        for (Users user : users) {
//            if(user.getRole().equals("USER")) {
//                UserResponse userResponse = new UserResponse();
//                userResponse.setUsername(user.getUsername());
//                userResponse.setEmail(user.getEmail());
//                userResponse.setName(user.getName());
//                userResponse.setProfileUrl(user.getProfileUrl());
//                userResponses.add(userResponse);
//            }
//        }
//        return userResponses;
//    }
//
//    @DeleteMapping
//    public boolean deleteUserByEmail(String email, String password) {
////        List<Users> users = Database.getInstance().getUserList();
////        for (Users user : users) {
////            if(user.getRole().equals("USER")) {
////                if (user.getEmail().equals(email)) {
////                    users.remove(user);
////                    return true;
////                }
////            }
////        }
//
//        Optional<Users> users = userRepository.findByEmailAndPassword(email, password);
//        if(users.isPresent()) {
//            Users user = users.get();
//            if(user.getRole().equals("USER")) {
//                userRepository.delete(user);
//                return true;
//            }
//        }
//        return false;
//    }
//
//    @PutMapping
//    public UserResponse updateUserProfile(UserRequest userRequest) {
////        List<Users> users = Database.getInstance().getUserList();
//
//        List<Users> users = userRepository.findAll();
//        UserResponse userResponse = new UserResponse();
//
//        for (Users user : users) {
//            if(user.getRole().equals("USER")) {
//                if (user.getEmail().equals(userRequest.getEmail())) {
//
//                    user.setUsername(userRequest.getUsername());
//                    user.setName(userRequest.getName());
//                    user.setProfileUrl(userRequest.getProfileUrl());
//                    user.setPassword(userRequest.getPassword());
//
//                    userResponse.setUsername(user.getUsername());
//                    userResponse.setEmail(user.getEmail());
//                    userResponse.setName(user.getName());
//                    userResponse.setProfileUrl(user.getProfileUrl());
//
//                    return userResponse;
//                }
//            }
//        }
//        return userResponse;
//    }
}