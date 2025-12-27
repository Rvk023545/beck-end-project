package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Rating {
    @Id
    @Column(unique=true)
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long ratingId;
    private int rating;
    public Rating(){

    }
    public long getRatingId() {
        return ratingId;
    }
    public void setRatingId(long ratingId) {
        this.ratingId = ratingId;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    }
    public Rating(int rating) {
        this.rating = rating;
    }
    
    
   
    

}
