package com.ryan.dormitory.dao;

import com.ryan.dormitory.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ScoreDao {

    /**
     * 插入一条综合评分记录（带管理人员）
     */
    public boolean insert(int dormId, int staffId, int score, LocalDate date) {
        String sql = "INSERT INTO dorm_score(dorm_id, staff_id, score, score_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dormId);
            ps.setInt(2, staffId);
            ps.setInt(3, score);
            ps.setDate(4, Date.valueOf(date));

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 查询综合评分记录列表（带管理人员姓名）
     * 用于 ScoreController 的 TableView 展示
     */
    public List<DormScoreRow> findAllWithStaff() {
        List<DormScoreRow> list = new ArrayList<>();

        String sql = """
                SELECT s.id,
                       s.dorm_id,
                       s.staff_id,
                       st.name AS staff_name,
                       s.score,
                       s.score_date
                FROM dorm_score s
                LEFT JOIN staff st ON s.staff_id = st.id
                ORDER BY s.id DESC
                """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new DormScoreRow(
                        rs.getInt("id"),
                        rs.getInt("dorm_id"),
                        rs.getInt("staff_id"),
                        rs.getString("staff_name"), // 可能为 null（旧数据 staff_id 为 NULL）
                        rs.getInt("score"),
                        rs.getDate("score_date").toLocalDate()
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * TableView 展示用行对象（避免破坏你原有 DormScore 实体）
     */
    public static class DormScoreRow {
        private final int id;
        private final int dormId;
        private final int staffId;
        private final String staffName;
        private final int score;
        private final LocalDate scoreDate;

        public DormScoreRow(int id, int dormId, int staffId, String staffName, int score, LocalDate scoreDate) {
            this.id = id;
            this.dormId = dormId;
            this.staffId = staffId;
            this.staffName = staffName;
            this.score = score;
            this.scoreDate = scoreDate;
        }

        public int getId() { return id; }
        public int getDormId() { return dormId; }
        public int getStaffId() { return staffId; }
        public String getStaffName() { return staffName; }
        public int getScore() { return score; }
        public LocalDate getScoreDate() { return scoreDate; }
    }
}
