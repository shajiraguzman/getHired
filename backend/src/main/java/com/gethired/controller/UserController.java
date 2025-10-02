package com.gethired.controller;

import com.gethired.dto.NewUser;
import com.gethired.dto.UserDto;
import com.gethired.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/users")
public class UserController {
    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // add exceptions
    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/{userId}")
    public UserDto getUser(@PathVariable Long userId) {
        return userService.getUser(userId);
    }
    
    @PostMapping()
    public void addNewUser(@RequestBody NewUser newUser) {
        //TODO: process POST request
        // return some response number
        
        
        //check if user email exists in database
        userService.addNewUser(newUser);

        System.out.println(newUser);
        //return entity;
    }
    
    // create user
}
