package com.ryan.dormitory.dao;

import com.ryan.dormitory.model.Dorm;
import com.ryan.dormitory.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DormDao {

    public List<Dorm> findAll() {
        List<Dorm> list = new ArrayList<>();
        String sql = "SELECT id, building, room_no FROM dorm ORDER BY id ASC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Dorm(
                        rs.getInt("id"),
                        rs.getString("building"),
                        rs.getString("room_no")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(String building, String roomNo) {
        String sql = "INSERT INTO dorm(building, room_no) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, building);
            ps.setString(2, roomNo);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
