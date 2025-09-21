-- 1. Drop the old foreign key constraint on booking.review_id
ALTER TABLE booking DROP FOREIGN KEY FK_BOOKING_ON_REVIEW;

-- 2. Drop the old review_id column from booking
ALTER TABLE booking DROP COLUMN review_id;

-- 3. Add booking_id column in bookingreview
ALTER TABLE bookingreview ADD booking_id BIGINT;

-- 4. Add new FK from bookingreview → booking
ALTER TABLE bookingreview
    ADD CONSTRAINT FK_BOOKINGREVIEW_ON_BOOKING
        FOREIGN KEY (booking_id) REFERENCES booking(id);
