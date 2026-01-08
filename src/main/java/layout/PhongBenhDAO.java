package layout;

import connect.getConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PhongBenhDAO {

    // Thêm phòng mới
    public boolean themPhong(String tenPhong, String loaiPhong, String khoa) {
        String sql = "INSERT INTO phong (TenPhong, LoaiPhong, Khoa) VALUES (?, ?, ?)";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false); // Bắt đầu transaction
            pstmt.setString(1, tenPhong);
            pstmt.setString(2, loaiPhong);
            pstmt.setString(3, khoa);
            int rowsAffected = pstmt.executeUpdate();
            conn.commit(); // Commit transaction
            System.out.println("Thêm phòng: " + tenPhong + ", Loại: " + loaiPhong + ",Khoa: " + khoa + ", Rows affected: " + rowsAffected);
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.err.println("Lỗi thêm phòng: " + ex.getMessage());
            return false;
        }
    }

    // Sửa phòng
    public boolean suaPhong(String tenPhong, String loaiPhong, String khoa) {
    String sql = "UPDATE phong SET LoaiPhong = ?, Khoa = ? WHERE TenPhong = ?";
    try (Connection conn = getConnection.getConnection(); 
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, loaiPhong); // LoaiPhong
        pstmt.setString(2, khoa);      // Khoa
        pstmt.setString(3, tenPhong);  // WHERE TenPhong = ?
        int rowsAffected = pstmt.executeUpdate();
        return rowsAffected > 0;

    } catch (SQLException ex) {
        System.err.println("Lỗi sửa phòng: " + ex.getMessage());
        return false;
    }
}

    // Xóa phòng
    public boolean xoaPhong(String tenPhong) {
        String sqlCheck = "SELECT COUNT(*) FROM giuong WHERE TenPhong = ?";
        String sqlDelete = "DELETE FROM phong WHERE TenPhong = ?";

        try (Connection conn = getConnection.getConnection()) {
            // Kiểm tra xem phòng có giường nào không
            try (PreparedStatement pstmtCheck = conn.prepareStatement(sqlCheck)) {
                pstmtCheck.setString(1, tenPhong);
                ResultSet rs = pstmtCheck.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.err.println("Phòng có giường, không thể xóa!");
                    return false;
                }
            }

            // Xóa phòng
            try (PreparedStatement pstmtDelete = conn.prepareStatement(sqlDelete)) {
                pstmtDelete.setString(1, tenPhong);
                int rowsAffected = pstmtDelete.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi xóa phòng: " + ex.getMessage());
            return false;
        }
    }

    // Thêm giường mới
    public boolean themGiuong(String maGiuong, String tenPhong, double giaPhong) {
        String sql = "INSERT INTO giuong (MaGiuong, TenPhong, GiaPhong, TinhTrang) VALUES (?, ?, ?, 'Trong')";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maGiuong);
            pstmt.setString(2, tenPhong);
            pstmt.setDouble(3, giaPhong);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.err.println("Lỗi thêm giường: " + ex.getMessage());
            return false;
        }
    }

    // Sửa giường
    public boolean suaGiuong(String maGiuong, String tenPhong, double giaPhong) {
        String sql = "UPDATE giuong SET TenPhong = ?, GiaPhong = ? WHERE MaGiuong = ?";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tenPhong);
            pstmt.setDouble(2, giaPhong);
            pstmt.setString(3, maGiuong);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.err.println("Lỗi sửa giường: " + ex.getMessage());
            return false;
        }
    }

    // Xóa giường
    public boolean xoaGiuong(String maGiuong) {
        String sqlCheck = "SELECT TinhTrang FROM giuong WHERE MaGiuong = ?";
        String sqlDelete = "DELETE FROM giuong WHERE MaGiuong = ?";

        try (Connection conn = getConnection.getConnection()) {
            // Kiểm tra trạng thái giường
            try (PreparedStatement pstmtCheck = conn.prepareStatement(sqlCheck)) {
                pstmtCheck.setString(1, maGiuong);
                ResultSet rs = pstmtCheck.executeQuery();
                if (rs.next() && rs.getString("TinhTrang").equals("da su dung")) {
                    System.err.println("Giường đang được sử dụng, không thể xóa!");
                    return false;
                }
            }

            // Xóa giường
            try (PreparedStatement pstmtDelete = conn.prepareStatement(sqlDelete)) {
                pstmtDelete.setString(1, maGiuong);
                int rowsAffected = pstmtDelete.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi xóa giường: " + ex.getMessage());
            return false;
        }
    }

    // Lấy danh sách phòng
    public List<Object[]> getDanhSachPhong() {
        List<Object[]> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM phong";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                danhSach.add(new Object[]{
                    rs.getString("TenPhong"),
                    rs.getString("LoaiPhong"),
                    rs.getString("Khoa")
                });
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi lấy danh sách phòng: " + ex.getMessage());
        }
        return danhSach;
    }

    public boolean isTenPhongExists(String tenPhong) {
        String sql = "SELECT COUNT(*) FROM phong WHERE TenPhong = ?";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tenPhong);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi kiểm tra tên phòng: " + ex.getMessage());
        }
        return false;
    }

    public boolean isMaGiuongExists(String maGiuong) {
        String sql = "SELECT COUNT(*) FROM giuong WHERE MaGiuong = ?";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maGiuong);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi kiểm tra mã giường: " + ex.getMessage());
        }
        return false;
    }

    // Lấy danh sách giường
    public List<Object[]> getDanhSachGiuong() {
        List<Object[]> danhSach = new ArrayList<>();
        String sql = "SELECT MaGiuong, TenPhong, GiaPhong, TinhTrang FROM giuong";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                danhSach.add(new Object[]{
                    rs.getString("MaGiuong"),
                    rs.getString("TenPhong"),
                    rs.getDouble("GiaPhong"),
                    rs.getString("TinhTrang")
                });
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi lấy danh sách giường: " + ex.getMessage());
        }
        return danhSach;
    }

    // Tìm kiếm phòng
    public List<Object[]> timKiemPhong(String keyword) {
        List<Object[]> danhSach = new ArrayList<>();
        String sql = "SELECT TenPhong, LoaiPhong, Khoa FROM phong WHERE TenPhong LIKE ? OR LoaiPhong LIKE ? OR Khoa LIKE ? ";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            pstmt.setString(3, "%" + keyword + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    danhSach.add(new Object[]{
                        rs.getString("TenPhong"),
                        rs.getString("LoaiPhong"),
                        rs.getString("Khoa")
                    });
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi tìm kiếm phòng: " + ex.getMessage());
        }
        return danhSach;
    }

    // Tìm kiếm giường
    public List<Object[]> timKiemGiuong(String keyword) {
        List<Object[]> danhSach = new ArrayList<>();
        String sql = "SELECT MaGiuong, TenPhong, GiaPhong, TinhTrang FROM giuong WHERE MaGiuong LIKE ? OR TenPhong LIKE ?";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    danhSach.add(new Object[]{
                        rs.getString("MaGiuong"),
                        rs.getString("TenPhong"),
                        rs.getDouble("GiaPhong"),
                        rs.getString("TinhTrang")
                    });
                }
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi tìm kiếm giường: " + ex.getMessage());
        }
        return danhSach;
    }

    // Lấy danh sách tên phòng cho combo box
    public List<String> getDanhSachTenPhong() {
        List<String> danhSach = new ArrayList<>();
        String sql = "SELECT TenPhong FROM phong";
        try (Connection conn = getConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                danhSach.add(rs.getString("TenPhong"));
            }
        } catch (SQLException ex) {
            System.err.println("Lỗi lấy danh sách tên phòng: " + ex.getMessage());
        }
        return danhSach;
    }
}
