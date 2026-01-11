package com.techDuoBackend.TechDuoBackend.Controllers;

import com.techDuoBackend.TechDuoBackend.Services.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/game/start")
    public Map<String, Object> startGame(@RequestHeader("x-user-id") String userId) {
        return gameService.startGame(userId);
    }

    @PostMapping("/game/answer")
    public Map<String, Object> answer(
            @RequestHeader("x-user-id") String userId,
            @RequestBody Map<String, String> payload) {

        return gameService.processAnswer(
                userId,
                payload.get("gameId"),
                payload.get("questionId"),
                payload.get("userAnswer")
        );
    }

    @PostMapping("/game/end")
    public Map<String, Object> endGame(@RequestBody Map<String, String> payload) {
        return gameService.endGame(payload.get("gameId"), payload.get("userId"));
    }
}
