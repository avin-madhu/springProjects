package com.aiToolsBackend.aiToolBackend.controller;

import com.aiToolsBackend.aiToolBackend.entities.Tool;
import com.aiToolsBackend.aiToolBackend.respositories.ToolRespository;
import com.aiToolsBackend.aiToolBackend.services.ToolService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tools")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowedHeaders = "*")
public class ToolController {

    private final ToolRespository toolRespository;
    private final ToolService toolService;

    public ToolController(ToolRespository toolRespository, ToolService toolService){
        this.toolRespository = toolRespository;
        this.toolService = toolService;
    }

    // get all the tools
    @GetMapping()
    public List<Tool> getAllTools(){
        return toolRespository.findAll();
    }
    
    @GetMapping("/filter")
    public List<Tool> getFilteredTools(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String priceType,
            @RequestParam(required = false) Byte rating
    ){
        return toolService.getFilteredTools(category, priceType, rating);
    }
}
