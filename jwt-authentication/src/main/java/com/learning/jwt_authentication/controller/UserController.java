package com.learning.jwt_authentication.controller;

import com.learning.jwt_authentication.entity.User;
import com.learning.jwt_authentication.service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostConstruct
    public void initRolesAndUsers(){
        userService.initRolesAndUser();
    }
    @PostMapping("/registerNewUser")
    public User registerNewUser(User user){
        return userService.registerNewUser(user);
    }

    @GetMapping("/forAdmin")
    public String forAdmin(){
        return "This URL is only accessible for Admin";
    }

    @GetMapping("/forUser")
    public String forUser(){
        return "This URL is only accessible for User";
    }

    @GetMapping
    public Page<User> getAllUser(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        return userService.getAllUser(PageRequest.of(page, size));
    }

    // Fetch user by userName
    @GetMapping("/{userName}")
    public User getUserByUserName(@PathVariable String userName) {
        return userService.getUserByUserName(userName);
    }

    // Update user details
    @PutMapping("/{userName}")
    public User updateUser(@PathVariable String userName, @RequestBody User updatedUser) {
        return userService.updateUser(userName, updatedUser);
    }

    // Soft delete user
    @DeleteMapping("/{userName}")
    public String deleteUser(@PathVariable String userName) {
        userService.softDeleteUser(userName);
        return "User deleted successfully (soft delete)";
    }
}
