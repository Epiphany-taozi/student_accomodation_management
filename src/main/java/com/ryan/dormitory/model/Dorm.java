package com.ryan.dormitory.model;

public class Dorm {
    private int id;
    private String building;
    private String roomNo;

    public Dorm() {}

    public Dorm(int id, String building, String roomNo) {
        this.id = id;
        this.building = building;
        this.roomNo = roomNo;
    }

    public int getId() { return id; }
    public String getBuilding() { return building; }
    public String getRoomNo() { return roomNo; }

    public void setId(int id) { this.id = id; }
    public void setBuilding(String building) { this.building = building; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    // ComboBox 显示用
    @Override
    public String toString() {
        return building + "-" + roomNo + " (id=" + id + ")";
    }
}
