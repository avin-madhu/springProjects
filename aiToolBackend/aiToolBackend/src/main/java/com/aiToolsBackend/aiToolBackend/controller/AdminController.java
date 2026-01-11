package com.aiToolsBackend.aiToolBackend.controller;

import com.aiToolsBackend.aiToolBackend.entities.Review;
import com.aiToolsBackend.aiToolBackend.entities.Tool;
import com.aiToolsBackend.aiToolBackend.respositories.ReviewRespository;
import com.aiToolsBackend.aiToolBackend.respositories.ToolRespository;
import com.aiToolsBackend.aiToolBackend.services.ReviewService;
import com.aiToolsBackend.aiToolBackend.services.ToolService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowedHeaders = "*")
public class AdminController {

    private final ToolService toolService;
    private final ReviewService reviewService;

    public AdminController(ToolService toolService, ReviewService reviewService) {
        this.toolService = toolService;
        this.reviewService = reviewService;
    }

    // add a new tool
    @PostMapping("/tool")
    public Tool addNewTool(@RequestBody Tool tool){
        return toolService.addTool(tool);
    }

    //editing a tool
    @PutMapping("/edit/{id}")
    public Tool editTool(@RequestBody Tool tool, @PathVariable Long id){
        return toolService.editTool(tool, id);
    }


    //approve a review
    @PutMapping("/review/{id}/approve")
    public Review approveReview(@PathVariable Long id){
        return reviewService.approveReview(id);
    }
}
