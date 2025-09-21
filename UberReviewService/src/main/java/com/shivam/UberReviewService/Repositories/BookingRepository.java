package com.shivam.UberReviewService.Repositories;

import com.shivam.UberReviewService.Entities.Booking;
import com.shivam.UberReviewService.Entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    @Query("select r from Booking b inner join Review r where b.id = :bookingId")
    Review findReviewByBookingId(long bookingId);
}
