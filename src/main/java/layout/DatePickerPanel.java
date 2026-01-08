package layout;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DatePickerPanel extends JPanel {
    public JComboBox<Integer> cbDay;
    public JComboBox<Integer> cbMonth;
    public JComboBox<Integer> cbYear;

    public DatePickerPanel() {
        cbDay = new JComboBox<>();
        cbMonth = new JComboBox<>();
        cbYear = new JComboBox<>();

        // Thêm tháng và năm trước
        for (int i = 1; i <= 12; i++) cbMonth.addItem(i);
        for (int i = 2025; i <= 2050; i++) cbYear.addItem(i);

        // Thêm các component vào panel
        add(cbDay);
        add(cbMonth);
        add(cbYear);

        // Cài đặt listener để cập nhật ngày khi chọn tháng hoặc năm thay đổi
        cbMonth.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDays();
            }
        });

        cbYear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDays();
            }
        });

        // Khởi tạo cbDay theo tháng và năm mặc định (tháng 1, năm 1900)
        cbMonth.setSelectedItem(1);
        cbYear.setSelectedItem(1900);
        updateDays();
    }

    // Hàm cập nhật số ngày theo tháng và năm được chọn
    private void updateDays() {
        int month = (int) cbMonth.getSelectedItem();
        int year = (int) cbYear.getSelectedItem();

        int daysInMonth;

        switch (month) {
            case 2:
                // Năm nhuận
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;
            default:
                daysInMonth = 31;
        }

        int currentDayCount = cbDay.getItemCount();

        // Nếu số ngày hiện tại không đúng thì cập nhật lại
        if (currentDayCount != daysInMonth) {
            cbDay.removeAllItems();
            for (int i = 1; i <= daysInMonth; i++) {
                cbDay.addItem(i);
            }
        }

        // Đảm bảo giá trị ngày được giữ nếu có thể
        // Nếu ngày hiện tại lớn hơn số ngày mới, chọn ngày lớn nhất
        if (cbDay.getSelectedItem() == null || (int) cbDay.getSelectedItem() > daysInMonth) {
            cbDay.setSelectedItem(daysInMonth);
        }
    }

    // Trả về ngày sinh dạng yyyy-MM-dd
    public String getSelectedDate() {
        int day = (int) cbDay.getSelectedItem();
        int month = (int) cbMonth.getSelectedItem();
        int year = (int) cbYear.getSelectedItem();

        return String.format("%04d-%02d-%02d", year, month, day);
    }
}
