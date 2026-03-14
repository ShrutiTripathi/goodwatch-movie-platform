package com.shruti.goodWatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Movie {
    @Id
    private String movieId;
    private String name;
    private String desc;
    private long averageRating;

}
