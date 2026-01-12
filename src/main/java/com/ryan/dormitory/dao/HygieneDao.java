package com.ryan.dormitory.dao;

import com.ryan.dormitory.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HygieneDao {

    /**
     * 插入一条卫生检查记录（带管理人员）
     */
    public boolean insert(int dormId, int staffId, int score, LocalDate date) {
        String sql = "INSERT INTO hygiene_check(dorm_id, staff_id, score, check_date) VALUES (?, ?, ?, ?)";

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
     * 查询卫生检查记录列表（带管理人员姓名）
     * 用于 HygieneController 的 TableView 展示
     */
    public List<HygieneRow> findAllWithStaff() {
        List<HygieneRow> list = new ArrayList<>();

        String sql = """
                SELECT h.id,
                       h.dorm_id,
                       h.staff_id,
                       st.name AS staff_name,
                       h.score,
                       h.check_date
                FROM hygiene_check h
                LEFT JOIN staff st ON h.staff_id = st.id
                ORDER BY h.id DESC
                """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new HygieneRow(
                        rs.getInt("id"),
                        rs.getInt("dorm_id"),
                        rs.getInt("staff_id"),
                        rs.getString("staff_name"), // 可能为 null（如果旧数据 staff_id 是 NULL）
                        rs.getInt("score"),
                        rs.getDate("check_date").toLocalDate()
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * TableView 展示用行对象（不破坏你原有 HygieneCheck 实体）
     */
    public static class HygieneRow {
        private final int id;
        private final int dormId;
        private final int staffId;
        private final String staffName;
        private final int score;
        private final LocalDate checkDate;

        public HygieneRow(int id, int dormId, int staffId, String staffName, int score, LocalDate checkDate) {
            this.id = id;
            this.dormId = dormId;
            this.staffId = staffId;
            this.staffName = staffName;
            this.score = score;
            this.checkDate = checkDate;
        }

        public int getId() { return id; }
        public int getDormId() { return dormId; }
        public int getStaffId() { return staffId; }
        public String getStaffName() { return staffName; }
        public int getScore() { return score; }
        public LocalDate getCheckDate() { return checkDate; }
    }
}
