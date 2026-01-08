/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import com.mycompany.qlbenhnhannoitru.frDangNhap;
import javax.swing.*;

public class DangXuatHelper {

    // Phương thức tĩnh để gọi hộp thoại xác nhận đăng xuất
    public static void xacNhanDangXuat(JFrame frameCha) {
        int result = JOptionPane.showConfirmDialog(
            frameCha,
            "Bạn có chắc chắn muốn đăng xuất không?",
            "Xác nhận đăng xuất",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            frameCha.dispose(); // Đóng form hiện tại
            // Mở lại form đăng nhập (nếu có)
            new frDangNhap().setVisible(true);
        }
    }
}

