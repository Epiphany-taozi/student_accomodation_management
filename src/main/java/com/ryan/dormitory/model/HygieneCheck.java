package com.ryan.dormitory.model;

import java.time.LocalDate;

public class HygieneCheck {
    private int id;
    private int dormId;
    private int score;
    private LocalDate checkDate;

    public HygieneCheck() {}

    public HygieneCheck(int id, int dormId, int score, LocalDate checkDate) {
        this.id = id;
        this.dormId = dormId;
        this.score = score;
        this.checkDate = checkDate;
    }

    public int getId() { return id; }
    public int getDormId() { return dormId; }
    public int getScore() { return score; }
    public LocalDate getCheckDate() { return checkDate; }

    public void setId(int id) { this.id = id; }
    public void setDormId(int dormId) { this.dormId = dormId; }
    public void setScore(int score) { this.score = score; }
    public void setCheckDate(LocalDate checkDate) { this.checkDate = checkDate; }
}
