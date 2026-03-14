package com.shruti.goodWatch.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class UserRatings {

    private List<RatingComment> userRatings;

}
