package com.shivam.UberReviewService.Adapters;

import com.shivam.UberReviewService.Dtos.CreateReviewDto;
import com.shivam.UberReviewService.Entities.Booking;
import com.shivam.UberReviewService.Entities.Review;
import com.shivam.UberReviewService.Repositories.BookingRepository;

import java.util.Optional;

public class CreateReviewDtoToReviewAdapterImpl implements CreateReviewDtoToReviewAdapter{

    private BookingRepository bookingRepository;

    public CreateReviewDtoToReviewAdapterImpl(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;

    }
    @Override
    public Review convertDto(CreateReviewDto createReviewDto) {
        Optional<Booking> booking = bookingRepository.findById(createReviewDto.getBookingId());


        if (booking.isEmpty()){
            return null;
        }
        Review review = new Review();
        return  review.builder()
                .rating(createReviewDto.getRating())
                .booking(booking.get())
                .content(createReviewDto.getContent())
                .build();
    }
}
