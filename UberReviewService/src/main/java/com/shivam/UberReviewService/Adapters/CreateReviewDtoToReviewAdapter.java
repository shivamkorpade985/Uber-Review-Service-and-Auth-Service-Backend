package com.shivam.UberReviewService.Adapters;

import com.shivam.UberReviewService.Dtos.CreateReviewDto;
import com.shivam.UberReviewService.Entities.Review;

public interface CreateReviewDtoToReviewAdapter {

    public Review convertDto(CreateReviewDto createReviewDto);
}
