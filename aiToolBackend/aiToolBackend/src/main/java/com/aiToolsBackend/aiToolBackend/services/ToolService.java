package com.aiToolsBackend.aiToolBackend.services;

import com.aiToolsBackend.aiToolBackend.entities.Review;
import com.aiToolsBackend.aiToolBackend.entities.Tool;
import com.aiToolsBackend.aiToolBackend.respositories.ReviewRespository;
import com.aiToolsBackend.aiToolBackend.respositories.ToolRespository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ToolService {

    private final ToolRespository toolRespository;
    private final ReviewRespository reviewRepository;

    public  ToolService(ToolRespository toolRespository, ReviewRespository reviewRespository){
        this.toolRespository = toolRespository;
        this.reviewRepository = reviewRespository;
    }

    // add a new tool
    public Tool addTool(Tool tool){
        return toolRespository.save(tool);
    }

    // get filtered tools
    public List<Tool> getFilteredTools(String category, String priceType, Byte rating){
        return toolRespository.findAll()
                .stream()
                .filter(t -> category == null || t.getCategory().equalsIgnoreCase(category))
                .filter(t -> priceType == null || t.getPriceType().equals(priceType))
                .filter(t -> rating == null || t.getRating().equals(rating))
                .toList();
    }

    //update/edit a tool
    public Tool editTool(Tool tool, Long id){
        Tool existingTool = toolRespository.findById(id).orElseThrow(() -> new RuntimeException("no tools found!"));

        if(tool.getName() != null) existingTool.setName(tool.getName());
        if(tool.getUseCase() != null) existingTool.setUseCase(tool.getUseCase());
        if(tool.getCategory() != null) existingTool.setCategory(tool.getCategory());
        if(tool.getPriceType() != null) existingTool.setPriceType(tool.getPriceType());
        if(tool.getRating() != null) existingTool.setRating(tool.getRating());

        return toolRespository.save(existingTool);
    }

    //update rating
    public Tool updateRating(Long toolId){

        List<Review> reviews = reviewRepository.findAll()
                .stream()
                .filter(r -> r.getToolId() != null && r.getToolId().equals(toolId))
                .filter(r -> r.getStatus() != null && r.getStatus().equalsIgnoreCase("APPROVED"))
                .toList();

        Double average = reviews.stream().mapToDouble(Review::getUserRating).average().orElse(0.0);

        Tool tool = toolRespository.findById(toolId).orElseThrow(() -> new RuntimeException("no tool found!"));
        tool.setRating((byte) Math.round(average));
        return toolRespository.save(tool);
    }

}
