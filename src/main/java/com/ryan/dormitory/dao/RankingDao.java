package com.ryan.dormitory.dao;

import com.ryan.dormitory.model.DormRanking;
import com.ryan.dormitory.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RankingDao {

    /**
     * 查询综合评分排行榜
     */
    public List<DormRanking> getScoreRanking() {

        List<DormRanking> list = new ArrayList<>();

        String sql = """
                SELECT d.building, d.room_no, SUM(s.score) AS total_score
                FROM dorm d
                JOIN dorm_score s ON d.id = s.dorm_id
                GROUP BY d.id
                ORDER BY total_score DESC
                """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new DormRanking(
                        rs.getString("building"),
                        rs.getString("room_no"),
                        rs.getInt("total_score")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    /**
 * 查询卫生检查排行榜
 */
public List<DormRanking> getHygieneRanking() {

    List<DormRanking> list = new ArrayList<>();

    String sql = """
            SELECT d.building, d.room_no, SUM(h.score) AS total_score
            FROM dorm d
            JOIN hygiene_check h ON d.id = h.dorm_id
            GROUP BY d.id
            ORDER BY total_score DESC
            """;

    try (Connection conn = DBUtil.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new DormRanking(
                    rs.getString("building"),
                    rs.getString("room_no"),
                    rs.getInt("total_score")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}
