package com.techDuoBackend.TechDuoBackend.Controllers;

import com.techDuoBackend.TechDuoBackend.Entites.Term;
import com.techDuoBackend.TechDuoBackend.Repositories.TermRepo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final TermRepo termRepo;

    public AdminController(TermRepo termRepo) {
        this.termRepo = termRepo;
    }

    @PostMapping("terms")
    public Map<String, String> createTerm(@RequestHeader(value = "x-admin", defaultValue = "false") boolean isAdmin, @RequestBody Term term) {
        if (!isAdmin) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        Term saved = termRepo.save(term);
        return Map.of("message", "Term created successfully", "termId", saved.getId());
    }
}
