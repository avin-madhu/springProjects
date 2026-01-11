package com.aiToolsBackend.aiToolBackend.services;


import com.aiToolsBackend.aiToolBackend.entities.Review;
import com.aiToolsBackend.aiToolBackend.respositories.ReviewRespository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRespository reviewRespository;
    private final ToolService toolService;

    public ReviewService(ReviewRespository reviewRespository, ToolService toolService){
        this.reviewRespository = reviewRespository;
        this.toolService = toolService;
    }

    // post a review
    public Review postReview(Review review){
        Review r = reviewRespository.save(review);
        reviewRespository.flush();
        toolService.updateRating(review.getToolId());
        return r;
    }

    //get all reviews
    public List<Review> getAllReview(){
        return reviewRespository.findAll();
    }

    // approve a review
    public Review approveReview(Long id){
        Review reviewToBeUpdated  = reviewRespository.findById(id).orElseThrow(() -> new RuntimeException("no reviews found!"));

        reviewToBeUpdated.setStatus("APPROVED");
        return reviewRespository.save(reviewToBeUpdated);
    }
}
