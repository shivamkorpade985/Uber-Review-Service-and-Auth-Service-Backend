package com.shivam.UberReviewService.Dtos;

import lombok.*;

@Getter
@Setter
@Builder

public class CreateReviewDto {

    private String content;
    private Double rating;

    private Long bookingId;
}
