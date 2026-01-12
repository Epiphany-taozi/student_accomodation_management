package com.ryan.dormitory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    // 数据库配置（根据你自己的 MySQL 改）
    private static final String URL =
            "jdbc:mysql://localhost:3306/dormitory_db"
            + "?useSSL=false"
            + "&serverTimezone=Asia/Shanghai"
            + "&characterEncoding=utf8";

    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    static {
        try {
            // 注册 MySQL 驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
