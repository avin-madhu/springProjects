package com.RESTAPI.restAPI;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class UserController {

    private UserDAO userDAO;

    public UserController(UserDAO userDAO){
        this.userDAO = userDAO;
    }

    // get all users
    @GetMapping(path = "/users")
    public ArrayList<User> getUsers(){
        return UserDAO.getAllUsers();
    }

    @GetMapping(path = "/users/{id}")
    public User getUserById(@PathVariable Long id){
        return UserDAO.getUserById(id);
    }

    @PostMapping(path = "/user")
    public void setUser(@RequestBody User user){
        userDAO.setUser(user);
    }
}

