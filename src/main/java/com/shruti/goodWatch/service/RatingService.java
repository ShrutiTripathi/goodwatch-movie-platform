package com.shruti.goodWatch.service;

import com.shruti.goodWatch.dao.RatingDAO;
import com.shruti.goodWatch.model.RatingComment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RatingService {

    @Autowired
    private RatingDAO ratingDAO;

    public List<RatingComment> getAllRatingComments(){
        return ratingDAO.findAll();
    }
    public Optional<RatingComment> getRatingCommentById(int ratingCommentId){
        return ratingDAO.findById(ratingCommentId);
    }
    public String saveRatingComment(RatingComment rating){
        ratingDAO.save(rating);
        return "Added rating with id: "+rating.getRatingCommentId();
    }
    public String deleteRatingCommentById(int ratingCommentId){
        ratingDAO.deleteById(ratingCommentId);
        return "Deleted movie with id: "+ratingCommentId;
    }
    public Optional<RatingComment> getRatingCommentByMovieId(int movieId){
        return ratingDAO.getRatingByMovieId(movieId);
    }
}
