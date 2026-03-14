package com.shruti.goodWatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class RatingComment {
    @Id
    int ratingCommentId;
    int movieId;
    String ratingComment;
    int userId;
}
