package com.shivam.UberReviewService.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder

public class Driver extends BaseModel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phoneNumber;

    @Column(nullable = false,unique = true)
    private String licenseNumber;


    //1:N ,1 Driver -> Many Bookings
    @OneToMany(mappedBy = "driver")
    private List<Booking> bookings;


}
