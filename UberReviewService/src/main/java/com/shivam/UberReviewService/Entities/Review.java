package com.shivam.UberReviewService.Entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bookingreview")
@Inheritance(strategy = InheritanceType.JOINED)
public class Review extends BaseModel{


    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private Double rating;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = false)
    private Booking booking;

    public String toString(){
        return "Review"+this.content+" "+this.rating+" "+this.createdAt;
    }

    public String getContent() {
        return content;
    }

    public Double getRating() {
        return rating;
    }
}
