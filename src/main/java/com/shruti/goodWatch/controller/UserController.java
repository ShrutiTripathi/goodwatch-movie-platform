package com.shruti.goodWatch.controller;

import com.shruti.goodWatch.dao.MovieDAO;
import com.shruti.goodWatch.model.Movie;
import com.shruti.goodWatch.model.User;
import com.shruti.goodWatch.service.MovieService;
import com.shruti.goodWatch.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/user/{userId}")
    public Optional<User> getMovieInfoById(@PathVariable("userId") int userId) {
        return userService.getUserById(userId);
    }

    @PostMapping("/user")
    public String saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @DeleteMapping("/user/{userId}")
    public String deleteUserById(@PathVariable int userId) {
        return userService.deleteUserById(userId);
    }
}

