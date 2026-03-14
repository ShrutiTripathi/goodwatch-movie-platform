package com.shruti.goodWatch.controller;

import com.shruti.goodWatch.model.Movie;
import com.shruti.goodWatch.model.RatingComment;
import com.shruti.goodWatch.model.UserRatings;
import com.shruti.goodWatch.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/ratings")
public class RatingController {
    @Autowired
    private RatingService ratingService;

    @GetMapping("/allRatingComments")
    public List<RatingComment> getAllratingComments() {
        return ratingService.getAllRatingComments();
    }

    @GetMapping("/getRatingCommentById/{ratingCommentId}")
    public Optional<RatingComment> getRatingCommentById(@PathVariable("ratingCommentId") int ratingCommentId) {
        return ratingService.getRatingCommentById(ratingCommentId);
    }

    @PostMapping("/saveRatingComment")
    public String saveRatingComment(@RequestBody RatingComment ratingComment) {
        return ratingService.saveRatingComment(ratingComment);
    }

    @DeleteMapping("/deleteRatingCommentById/{ratingCommentId}")
    public String deleteRatingCommentById(@PathVariable int ratingCommentId) {
        return ratingService.deleteRatingCommentById(ratingCommentId);
    }

    @GetMapping("/{movieId}")
    public Optional<RatingComment> getRatingsByMovieId(@PathVariable("movieId") int movieId) {
        return ratingService.getRatingCommentByMovieId(movieId);
    }

    @GetMapping("user/{userId}")
    public UserRatings getUserRating(@PathVariable("userId") String userId) {
        UserRatings userRatings = new UserRatings();

        return userRatings;
    }
}
