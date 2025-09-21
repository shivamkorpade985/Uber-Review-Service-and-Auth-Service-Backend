# ALTER TABLE booking
#     DROP FOREIGN KEY FK_BOOKING_ON_REVIEW;
#
# ALTER TABLE bookingreview
#     ADD booking_id BIGINT NULL;

ALTER TABLE bookingreview
    MODIFY booking_id BIGINT NOT NULL;


# ALTER TABLE bookingreview
#     ADD CONSTRAINT FK_BOOKINGREVIEW_ON_BOOKING FOREIGN KEY (booking_id) REFERENCES booking (id);
