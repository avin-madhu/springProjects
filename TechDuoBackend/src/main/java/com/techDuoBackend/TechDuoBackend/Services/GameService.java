package com.techDuoBackend.TechDuoBackend.Services;

import com.techDuoBackend.TechDuoBackend.Entites.Game;
import com.techDuoBackend.TechDuoBackend.Entites.Term;
import com.techDuoBackend.TechDuoBackend.Entites.User;
import com.techDuoBackend.TechDuoBackend.Repositories.GameRepo;
import com.techDuoBackend.TechDuoBackend.Repositories.TermRepo;
import com.techDuoBackend.TechDuoBackend.Repositories.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GameService {

    private final Map<String, int[]> activeSessions = new HashMap<>();

    private final UserRepo userRepo;
    private final TermRepo termRepo;
    private final GameRepo gameRepo;

    public GameService(UserRepo userRepo,TermRepo termRepo, GameRepo gameRepo) {
        this.userRepo = userRepo;
        this.termRepo = termRepo;
        this.gameRepo = gameRepo;
    }

    public User getOrCreateUser(String userId){
        return userRepo.findById(userId).orElseGet(() -> {
            User newUser = new User();
            newUser.setUserId(userId);
            newUser.setName("Demo User");
            newUser.setEmail("demo@techlingo.dev");

            newUser.setTotalGames(0);
            newUser.setTotalQuestions(0);
            newUser.setCorrectAnswers(0);
            newUser.setTotalScore(0);
            return userRepo.save(newUser);
        });
    }

    public Map<String, Object> processAnswer(String userId, String gameId, String termId, String userAnswer) {
        Term term = termRepo.findById(termId).orElseThrow();
        boolean isCorrect = term.getTerm().equalsIgnoreCase(userAnswer);

        // Update persistent User stats (All-time)
        User user = getOrCreateUser(userId);
        user.setTotalQuestions(user.getTotalQuestions() + 1);
        if (isCorrect) {
            user.setCorrectAnswers(user.getCorrectAnswers() + 1);
            user.setTotalScore(user.getTotalScore() + 10);
        }
        userRepo.save(user);

        // Update TEMPORARY Session stats (This game only)
        int[] sessionData = activeSessions.getOrDefault(gameId, new int[]{0, 0});
        sessionData[1]++; // Increment total questions in this session
        if (isCorrect) sessionData[0]++; // Increment correct answers in this session

        Term nextTerm = getRandomTerm();
        return Map.of(
                "correct", isCorrect,
        "correctAnswer", term.getTerm(),
        "score", sessionData[0] * 10, // Score for THIS session [cite: 79]
                "nextQuestion", Map.of(
                "questionId", nextTerm.getId(),
                "definition", nextTerm.getDefinition(),
                "example", nextTerm.getExample()
        )
        );
    }

    public Term getRandomTerm() {
        List<Term> allTerms = termRepo.findAll();
        if (allTerms.isEmpty()) throw new RuntimeException("No terms in database");
        Collections.shuffle(allTerms);
        return allTerms.getFirst();
    }

    public Map<String, Object> startGame(String userId) {
        User u = getOrCreateUser(userId);
        u.setTotalGames(u.getTotalGames() + 1);
        userRepo.save(u);

        String gameId = "g" + System.currentTimeMillis();
        activeSessions.put(gameId, new int[]{0, 0}); // Index 0: Correct, Index 1: Total

        Term firstTerm = getRandomTerm();
        return Map.of(
                "gameId", gameId,
        "message", "Game started successfully",
        "score", 0,
        "question", Map.of(
                "questionId", firstTerm.getId(),
                "definition", firstTerm.getDefinition(),
                "example", firstTerm.getExample()
        )
        );
    }

    @GetMapping("/leaderboard")
    public List<Map<String, Object>> getLeaderboard() {
        return userRepo.findAll().stream()
                .sorted((u1, u2) -> Integer.compare(u2.getTotalScore(), u1.getTotalScore()))
                .map(user -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("userName", user.getName());
                    map.put("score", user.getTotalScore());
                    return map;
                })
                .toList();
    }

    public Map<String, Object> endGame(String gameId, String userId) {
        int[] sessionData = activeSessions.remove(gameId); // Get and clear session

        if (sessionData == null) {
            return Map.of("message", "Game session not found", "finalScore", 0, "accuracy", 0);
        }

        int correct = sessionData[0];
        int total = sessionData[1];
        int finalScore = correct * 10;
        int accuracy = (total == 0) ? 0 : (correct * 100) / total;

        Game game = new Game();

        game.setUserId(userId);
        game.setTotalCorrectAnswers(correct);
        game.setTotalQuestions(total);
        game.setScore(finalScore);
        game.setAccuracy(accuracy);

        gameRepo.save(game);

        return Map.of(
                "message", "Game ended",
        "finalScore", finalScore,
        "accuracy", accuracy
        );
    }
}
