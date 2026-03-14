package com.shruti.goodWatch.dao;

import com.shruti.goodWatch.model.Movie;
import com.shruti.goodWatch.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDAO extends MongoRepository<User, Integer> {

   }
