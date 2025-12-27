package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service
public class FeedbackService {
    @Autowired
    FeedbackRepo fr;

    @PostMapping
    public Feedback createF(@RequestBody Feedback f){
        return fr.save(f);

    }
    @GetMapping
    public List<Feedback> getAllF(){
        return fr.findAll();
    }
    @GetMapping
    public Feedback getfbyid(Long feedbackId){
        return fr.findById(feedbackId).orElse(null);

    }



    
    
}
