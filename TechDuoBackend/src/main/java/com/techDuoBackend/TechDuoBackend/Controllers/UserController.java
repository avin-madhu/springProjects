package com.techDuoBackend.TechDuoBackend.Controllers;

import com.techDuoBackend.TechDuoBackend.Entites.Term;
import com.techDuoBackend.TechDuoBackend.Entites.User;
import com.techDuoBackend.TechDuoBackend.Repositories.TermRepo;
import com.techDuoBackend.TechDuoBackend.Repositories.UserRepo;
import com.techDuoBackend.TechDuoBackend.Services.GameService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    private final GameService gameService;
    private final TermRepo termRepo;
    private final UserRepo userRepo;

    public UserController(GameService gameService, TermRepo termRepo, UserRepo userRepo) {
        this.gameService = gameService;
        this.termRepo = termRepo;
        this.userRepo = userRepo;
    }

    // --- User APIs ---
    @GetMapping("/users/me")
    public User getMe(@RequestHeader("x-user-id") String userId) {
        return gameService.getOrCreateUser(userId);
    }

    @GetMapping("/users/me/stats")
    public Map<String, Object> getStats(@RequestHeader("x-user-id") String userId) {
        User u = gameService.getOrCreateUser(userId);
        double accuracy = u.getTotalQuestions() == 0 ? 0 : ((double)u.getCorrectAnswers() / u.getTotalQuestions()) * 100;
        return Map.of(
                "totalGames", u.getTotalGames(),
                "totalQuestions", u.getTotalQuestions(),
                "correctAnswers", u.getCorrectAnswers(),
                "accuracy", accuracy,
                "totalScore", u.getTotalScore()
        );
    }

    // get all users
    @GetMapping("users/all")
    public List<User> getUsers(){
        return userRepo.findAll();
    }

    // --- Leaderboard API ---
    @GetMapping("/leaderboard")
    public List<User> getLeaderboard() {
        return userRepo.findAll(Sort.by(Sort.Direction.DESC, "totalScore"));
    }
}