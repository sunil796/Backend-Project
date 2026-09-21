package com.example.springboot_backend.Controller;

import com.example.springboot_backend.Entity.Reviewer;
import com.example.springboot_backend.Service.ReviewerServiceimp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Reviewerdetails")
public class ReviewerController {
    @Autowired
    private ReviewerServiceimp rs;

    public ReviewerController(ReviewerServiceimp rs)
    {
        super();
        this.rs = rs;
    }
    @PostMapping("/addReviewer")
    public String addEmployee(@RequestBody Reviewer r)
    {
       rs.addReviewer(r);
       return "Reviewer created";
    }
@GetMapping("/allReviewer")
    public List<Reviewer> getReviewer(){
    List<Reviewer> r1=rs.getReviewer();
    return r1;
    }
    @PutMapping("/updateReviewer")
    public String updateReviewer(@RequestBody Reviewer r)
    {
        rs.updateReviewer(r);
        return "Reviewer updated";
    }
    @DeleteMapping("/deleteReviewer/{eid}")
    public String deleteReviewer(@PathVariable("rid") Long rid)
    {
        rs.deleteReviewer(rid);
        return "Reviewer deleted";
    }
}

