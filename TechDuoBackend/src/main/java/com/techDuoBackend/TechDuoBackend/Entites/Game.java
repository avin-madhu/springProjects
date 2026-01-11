package com.techDuoBackend.TechDuoBackend.Entites;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "game")
public class Game {
    @Id
    private String id;
    private String userId;
    private int totalQuestions;
    private int totalCorrectAnswers;
    private int score;
    private double accuracy;

    public Game() {}

    public Game(String id, String userId, int totalQuestions, int totalCorrectAnswers, int score, double accuracy) {
        this.id = id;
        this.userId = userId;
        this.totalQuestions = totalQuestions;
        this.totalCorrectAnswers = totalCorrectAnswers;
        this.score = score;
        this.accuracy = accuracy;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTotalCorrectAnswers() {
        return totalCorrectAnswers;
    }

    public void setTotalCorrectAnswers(int totalCorrectAnswers) {
        this.totalCorrectAnswers = totalCorrectAnswers;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
