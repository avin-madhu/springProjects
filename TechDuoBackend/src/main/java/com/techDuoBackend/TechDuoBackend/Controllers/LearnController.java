package com.techDuoBackend.TechDuoBackend.Controllers;

import com.techDuoBackend.TechDuoBackend.Entites.Term;
import com.techDuoBackend.TechDuoBackend.Repositories.TermRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/learn")
public class LearnController {

    private final TermRepo termRepo;


    public LearnController(TermRepo termRepo) {
        this.termRepo = termRepo;
    }

    @GetMapping("/learn/getTerms")
    public List<Term> getTerms(){
        return termRepo.findAll();
    }
}
