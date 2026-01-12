package com.ryan.dormitory.model;

import java.time.LocalDate;

public class DormScore {
    private int id;
    private int dormId;
    private int score;
    private LocalDate scoreDate;

    public DormScore() {}

    public DormScore(int id, int dormId, int score, LocalDate scoreDate) {
        this.id = id;
        this.dormId = dormId;
        this.score = score;
        this.scoreDate = scoreDate;
    }

    public int getId() { return id; }
    public int getDormId() { return dormId; }
    public int getScore() { return score; }
    public LocalDate getScoreDate() { return scoreDate; }

    public void setId(int id) { this.id = id; }
    public void setDormId(int dormId) { this.dormId = dormId; }
    public void setScore(int score) { this.score = score; }
    public void setScoreDate(LocalDate scoreDate) { this.scoreDate = scoreDate; }
}
