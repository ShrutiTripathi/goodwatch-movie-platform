package com.shruti.goodWatch.dao;

import com.shruti.goodWatch.model.RatingComment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RatingDAO extends MongoRepository<RatingComment, Integer> {

   @Query(value = "{movieId:{$eq:?0}}")
   public Optional<RatingComment>  getRatingByMovieId(int movieId);

   }
