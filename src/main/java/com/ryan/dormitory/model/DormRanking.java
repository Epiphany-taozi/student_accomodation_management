package com.ryan.dormitory.model;

public class DormRanking {

    private String building;
    private String roomNo;
    private int totalScore;

    public DormRanking(String building, String roomNo, int totalScore) {
        this.building = building;
        this.roomNo = roomNo;
        this.totalScore = totalScore;
    }

    public String getBuilding() {
        return building;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public int getTotalScore() {
        return totalScore;
    }
}
