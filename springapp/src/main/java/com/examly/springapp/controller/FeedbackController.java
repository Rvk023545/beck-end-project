package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;
import com.examly.springapp.service.FeedbackService;

@Controller
@ResponseBody
@RequestMapping(path="/api/feedbacks")
public class FeedbackController {
    @Autowired

    FeedbackService fs;

      @PostMapping
  public ResponseEntity<?> createC( @RequestBody Feedback f){
    Feedback savedF=fs.createF(f);
    if(savedF!=null){
      return new ResponseEntity<>(savedF,HttpStatus.CREATED);
    }
    return new ResponseEntity<>(savedF,HttpStatus.BAD_REQUEST);


  } 
  @GetMapping
  public ResponseEntity<List<Feedback>> getAllF(){
    List<Feedback> getedAllC=fs.getAllF();
    if(getedAllC!=null){
      return new ResponseEntity<List<Feedback>>(getedAllC,HttpStatus.OK);
    }
    return new ResponseEntity<List<Feedback>>(getedAllC,HttpStatus.NOT_FOUND);

  }
  @GetMapping(path="/{id}")
  public ResponseEntity<?> getfbyid(long feedbackId){
    Feedback getedfbyid=fs.getfbyid(feedbackId);
    if(getedfbyid!=null){
      return new ResponseEntity<>(getedfbyid,HttpStatus.OK);
    }
    return new ResponseEntity<>(getedfbyid,HttpStatus.NOT_FOUND);
  }



    
    
}
