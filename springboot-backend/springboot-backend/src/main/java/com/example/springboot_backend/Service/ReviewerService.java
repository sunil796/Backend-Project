package com.example.springboot_backend.Service;

import com.example.springboot_backend.Entity.Reviewer;

import java.util.List;

public interface ReviewerService {
   public  String addReviewer(Reviewer r);
   public List<Reviewer> getReviewer();
   public String updateReviewer(Reviewer r);
   public String deleteReviewer(Long rid);
}
