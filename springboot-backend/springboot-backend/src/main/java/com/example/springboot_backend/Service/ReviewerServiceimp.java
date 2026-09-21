package com.example.springboot_backend.Service;

import com.example.springboot_backend.Entity.Reviewer;
import com.example.springboot_backend.Repositary.ReviewerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReviewerServiceimp implements ReviewerService {
    @Autowired
    private ReviewerRepository rr;

    public ReviewerServiceimp(ReviewerRepository rr){
        super();
        this.rr = rr;
    }
    @Override
    public String addReviewer(Reviewer r) {
        rr.save(r);
        return "created";
    }

    @Override
    public List<Reviewer> getReviewer() {
        List<Reviewer> r1=rr.findAll();
        return r1;
    }

    @Override
    public String updateReviewer(Reviewer r) {
        rr.save(r);
        return "update";
    }

    @Override
    public String deleteReviewer(Long rid) {
       rr.deleteById(rid);
        return "delete";
    }
}
