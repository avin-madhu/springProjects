package com.aiToolsBackend.aiToolBackend.controller;

import com.aiToolsBackend.aiToolBackend.entities.Review;
import com.aiToolsBackend.aiToolBackend.respositories.ReviewRespository;
import com.aiToolsBackend.aiToolBackend.services.ReviewService;
import com.aiToolsBackend.aiToolBackend.services.ToolService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowedHeaders = "*")
public class ReviewController {
    private final ReviewRespository reviewRespository;
    private final ReviewService reviewService;
    private final ToolService toolService;

    public ReviewController(ReviewRespository reviewRespository,
                            ReviewService reviewService,
                            ToolService toolService){
        this.reviewRespository = reviewRespository;
        this.reviewService = reviewService;
        this.toolService = toolService;
    }

    // post a review
    @PostMapping("/review")
    public Review postReview(@RequestBody Review review){
        toolService.updateRating(review.getToolId());
        return reviewService.postReview(review);
    }

    @GetMapping("/allReviews")
    public List<Review> getAllReviews(){
        return reviewService.getAllReview();
    }
}
