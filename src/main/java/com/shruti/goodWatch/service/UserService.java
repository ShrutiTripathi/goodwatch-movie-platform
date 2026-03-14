package com.shruti.goodWatch.service;

import com.shruti.goodWatch.dao.MovieDAO;
import com.shruti.goodWatch.dao.UserDAO;
import com.shruti.goodWatch.model.Movie;
import com.shruti.goodWatch.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserDAO userDAO;

    public List<User> getAllUsers(){
        return userDAO.findAll();

    }
    public Optional<User> getUserById(int userId){
        return userDAO.findById(userId);

    }
    public String saveUser(User user){
        userDAO.save(user);
        return "Added user with id: "+user.getUserId();
    }
    public String deleteUserById(int userId){
        userDAO.deleteById(userId);
        return "Deleted user with id: "+userId;
    }

}
