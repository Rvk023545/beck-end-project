package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity

public class Feedback {
    @Id
    @Column(unique=true)
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long feedbackId;
    private String content;
    
    public Feedback(){ 
    }

    public long getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(long feedbackId) {
        this.feedbackId = feedbackId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Feedback(String content) {
        this.content = content;
    }

    

    


    
}
