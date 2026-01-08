/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class getConnection {

    // Phương thức tĩnh để lấy kết nối
    public static Connection getConnection() {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3306/qlbenhviennoitru1"; // Thay bằng tên DB thật của bạn
        String user = "root";     // Mặc định trong XAMPP là root
        String password = "";     // Mặc định không có mật khẩu

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Driver mới cho MySQL 8.x
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Kết nối thành công!");
        } catch (ClassNotFoundException | SQLException ex) {
            System.err.println("Lỗi kết nối: " + ex.getMessage());
        }

        return conn;
    }
}
