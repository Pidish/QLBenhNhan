/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.qlbenhnhannoitru;

import connect.DangXuatHelper;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import layout.PhongBenhDAO;

/**
 *
 * @author angoc
 */
public class frPhongBenh extends javax.swing.JFrame {

    private PhongBenhDAO phongBenhDAO;
    private DefaultTableModel tableModelPhong;
    private DefaultTableModel tableModelGiuong;

    /**
     * Creates new form frPhongBenh
     */
    public frPhongBenh() {
        phongBenhDAO = new PhongBenhDAO();

        // Khởi tạo table model
        tableModelPhong = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Tên phòng", "Loại phòng", "Khoa"}
        );
        tableModelGiuong = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Mã giường", "Tên phòng", "Giá giường", "Tình trạng"}
        );

        initComponents();

        // Thiết lập frame full màn
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Gán table model
        tblPhong.setModel(tableModelPhong);
        jTable1.setModel(tableModelGiuong);

        // Xử lý khi chọn hàng trong bảng phòng
        tblPhong.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblPhong.getSelectedRow() != -1) {
                int row = tblPhong.getSelectedRow();
                txtTenPhong.setText(tableModelPhong.getValueAt(row, 0).toString());
                cbLoaiPhong.setSelectedItem(tableModelPhong.getValueAt(row, 1).toString());
                cbKhoa.setSelectedItem(tableModelPhong.getValueAt(row, 2).toString());
            }
        });

        // Xử lý khi chọn hàng trong bảng giường
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
                int row = jTable1.getSelectedRow();
                txtMaGiuong.setText(tableModelGiuong.getValueAt(row, 0).toString());
                cbTenPhong.setSelectedItem(tableModelGiuong.getValueAt(row, 1).toString());
                txtGiaGiuong.setText(tableModelGiuong.getValueAt(row, 2).toString());
            }
        });

        // Tải dữ liệu
        loadComboBoxData();
        loadTableData();

        // Thêm sự kiện cho nút nhập/xuất Excel
        btnXuatExcelPhong.addActionListener(evt -> btnXuatExcelPhongActionPerformed(evt));
        btnNhapExcelPhong.addActionListener(evt -> btnNhapExcelPhongActionPerformed(evt));
    }

    private void loadComboBoxData() {
        // Tải loại phòng
        cbLoaiPhong.removeAllItems();
        cbLoaiPhong.addItem("thuong");
        cbLoaiPhong.addItem("vip");
        cbLoaiPhong.addItem("cach ly");

        // Tải tên phòng
        cbTenPhong.removeAllItems();
        List<String> danhSachTenPhong = phongBenhDAO.getDanhSachTenPhong();
        for (String tenPhong : danhSachTenPhong) {
            cbTenPhong.addItem(tenPhong);
        }
        System.out.println("Loaded " + danhSachTenPhong.size() + " phòng vào cbTenPhong");
    }

    private void loadTableData() {
        // Tải danh sách phòng
        tableModelPhong.setRowCount(0);
        List<Object[]> danhSachPhong = phongBenhDAO.getDanhSachPhong();
        for (Object[] row : danhSachPhong) {
            tableModelPhong.addRow(row);
        }

        // Tải danh sách giường
        tableModelGiuong.setRowCount(0);
        List<Object[]> danhSachGiuong = phongBenhDAO.getDanhSachGiuong();
        for (Object[] row : danhSachGiuong) {
            tableModelGiuong.addRow(row);
        }
        System.out.println("Loaded " + danhSachPhong.size() + " phòng và " + danhSachGiuong.size() + " giường vào bảng");
    }

    private void timKiem() {
        String keyword = txtTiemKiemBn.getText().trim();
        if (keyword.isEmpty()) {
            loadTableData();
            return;
        }

        // Tìm kiếm phòng
        tableModelPhong.setRowCount(0);
        List<Object[]> danhSachPhong = phongBenhDAO.timKiemPhong(keyword);
        for (Object[] row : danhSachPhong) {
            tableModelPhong.addRow(row);
        }

        // Tìm kiếm giường
        tableModelGiuong.setRowCount(0);
        List<Object[]> danhSachGiuong = phongBenhDAO.timKiemGiuong(keyword);
        for (Object[] row : danhSachGiuong) {
            tableModelGiuong.addRow(row);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        btnXuatExcelPhong = new javax.swing.JButton();
        btnNhapExcelPhong = new javax.swing.JButton();
        txtTiemKiemBn = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnBenhnhan = new javax.swing.JButton();
        btnBacsi = new javax.swing.JButton();
        btnPhongbenh = new javax.swing.JButton();
        btnThuoc = new javax.swing.JButton();
        btnDichvu = new javax.swing.JButton();
        btnDangxuat = new javax.swing.JButton();
        btnDieutri = new javax.swing.JButton();
        btnTaikhoan = new javax.swing.JButton();
        btnVienPhi = new javax.swing.JButton();
        btnThongke = new javax.swing.JButton();
        btnPhanGiuong = new javax.swing.JButton();
        btnPhatThuoc = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPhong = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        txtTenPhong = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cbLoaiPhong = new javax.swing.JComboBox<>();
        btnThemPhong = new javax.swing.JButton();
        btnSuaPhong = new javax.swing.JButton();
        btnXoaPhong = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        cbKhoa = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtMaGiuong = new javax.swing.JTextField();
        cbTenPhong = new javax.swing.JComboBox<>();
        jlabel = new javax.swing.JLabel();
        txtGiaGiuong = new javax.swing.JTextField();
        btnThemGiuong = new javax.swing.JButton();
        btnSuaGiuong = new javax.swing.JButton();
        btnXoaGiuong = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnXuatExcelPhong.setText("Xuất dữ liệu ra excel");
        btnXuatExcelPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelPhongActionPerformed(evt);
            }
        });
        jPanel4.add(btnXuatExcelPhong);

        btnNhapExcelPhong.setText("Nhập dữ liệu từ excel");
        btnNhapExcelPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhapExcelPhongActionPerformed(evt);
            }
        });
        jPanel4.add(btnNhapExcelPhong);

        txtTiemKiemBn.setMinimumSize(new java.awt.Dimension(150, 22));
        txtTiemKiemBn.setPreferredSize(new java.awt.Dimension(300, 22));
        txtTiemKiemBn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTiemKiemBnActionPerformed(evt);
            }
        });
        jPanel4.add(txtTiemKiemBn);

        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });
        jPanel4.add(btnTimKiem);

        jPanel1.setBackground(new java.awt.Color(102, 204, 255));

        jPanel2.setBackground(new java.awt.Color(153, 204, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Quản lý bệnh viện ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel1)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        btnBenhnhan.setText("Bệnh nhân");
        btnBenhnhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBenhnhanActionPerformed(evt);
            }
        });

        btnBacsi.setText("Bác sĩ");
        btnBacsi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBacsiActionPerformed(evt);
            }
        });

        btnPhongbenh.setText("Phòng bệnh");
        btnPhongbenh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhongbenhActionPerformed(evt);
            }
        });

        btnThuoc.setText("Thuốc");
        btnThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThuocActionPerformed(evt);
            }
        });

        btnDichvu.setText("Dịch vụ");
        btnDichvu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDichvuActionPerformed(evt);
            }
        });

        btnDangxuat.setForeground(new java.awt.Color(255, 51, 51));
        btnDangxuat.setText("Đăng xuất");
        btnDangxuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangxuatActionPerformed(evt);
            }
        });

        btnDieutri.setText("Điều trị");
        btnDieutri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDieutriActionPerformed(evt);
            }
        });

        btnTaikhoan.setText("Tài khoản");
        btnTaikhoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTaikhoanActionPerformed(evt);
            }
        });

        btnVienPhi.setText("Viện Phí");
        btnVienPhi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVienPhiActionPerformed(evt);
            }
        });

        btnThongke.setText("Thống kê");
        btnThongke.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongkeActionPerformed(evt);
            }
        });

        btnPhanGiuong.setText("Nhập viện");
        btnPhanGiuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhanGiuongActionPerformed(evt);
            }
        });

        btnPhatThuoc.setText("Phát thuốc");
        btnPhatThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhatThuocActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBacsi, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBenhnhan, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPhongbenh, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnThuoc, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDichvu, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDieutri, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTaikhoan, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnVienPhi, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnThongke, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDangxuat, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addComponent(btnPhanGiuong, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPhatThuoc, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBenhnhan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBacsi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPhongbenh, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPhanGiuong, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPhatThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDichvu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDieutri, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTaikhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVienPhi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnThongke, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDangxuat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        tblPhong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Tên phòng", "Loại phòng", "Khoa"
            }
        ));
        jScrollPane1.setViewportView(tblPhong);

        jLabel2.setText("Tên phòng:");

        jLabel3.setText("Loại phòng:");

        cbLoaiPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Thường", "Cao cấp" }));

        btnThemPhong.setText("Thêm");
        btnThemPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemPhongActionPerformed(evt);
            }
        });

        btnSuaPhong.setText("Sửa");
        btnSuaPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaPhongActionPerformed(evt);
            }
        });

        btnXoaPhong.setText("Xóa");
        btnXoaPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaPhongActionPerformed(evt);
            }
        });

        jLabel6.setText("Khoa:");

        cbKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Khoa Nội tổng hợp", "Khoa Ngoại tổng hợp", "Khoa Nhi", "Khoa Sản", "Khoa Cấp cứu", "Khoa Hồi sức tích cực (ICU)", "Khoa Truyền nhiễm", "Khoa Ung bướu", "Khoa Tai – Mũi – Họng", "Khoa Mắt (Nhãn khoa)", "Khoa Răng – Hàm – Mặt", "Khoa Da liễu", "Khoa Thận – Tiết niệu", "Khoa Tim mạch", "Khoa Chấn thương chỉnh hình", "Khoa Phục hồi chức năng – Vật lý trị liệu", "Khoa Y học cổ truyền", "Khoa Dinh dược", "Khoa Kiểm soát nhiễm khuẩn", "Khoa Thần kinh" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 367, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnThemPhong)
                        .addGap(35, 35, 35)
                        .addComponent(btnSuaPhong)
                        .addGap(28, 28, 28)
                        .addComponent(btnXoaPhong))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTenPhong)
                            .addComponent(cbLoaiPhong, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbKhoa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTenPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbLoaiPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cbKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemPhong)
                    .addComponent(btnSuaPhong)
                    .addComponent(btnXoaPhong))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã giường", "Tên phòng", "Giá giường", "Tình trạng"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        jLabel4.setText("Mã giường:");

        jLabel5.setText("Tên phòng");

        cbTenPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTenPhongActionPerformed(evt);
            }
        });

        jlabel.setText("Giá giường:");

        btnThemGiuong.setText("Thêm");
        btnThemGiuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemGiuongActionPerformed(evt);
            }
        });

        btnSuaGiuong.setText("Sửa");
        btnSuaGiuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaGiuongActionPerformed(evt);
            }
        });

        btnXoaGiuong.setText("Xóa");
        btnXoaGiuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaGiuongActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jlabel)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbTenPhong, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtMaGiuong)
                            .addComponent(txtGiaGiuong, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(btnThemGiuong)
                .addGap(18, 18, 18)
                .addComponent(btnSuaGiuong)
                .addGap(28, 28, 28)
                .addComponent(btnXoaGiuong)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtMaGiuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addComponent(cbTenPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jlabel)
                    .addComponent(txtGiaGiuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemGiuong)
                    .addComponent(btnSuaGiuong)
                    .addComponent(btnXoaGiuong))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(102, 204, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("QUẢN LÝ PHÒNG GIƯỜNG");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(467, 467, 467)
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(140, 140, 140))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTiemKiemBnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTiemKiemBnActionPerformed
        timKiem();
    }//GEN-LAST:event_txtTiemKiemBnActionPerformed

    private void btnBenhnhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBenhnhanActionPerformed
        new frBenhNhan().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBenhnhanActionPerformed

    private void btnBacsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBacsiActionPerformed
        new frBacSi().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBacsiActionPerformed

    private void btnPhongbenhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhongbenhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPhongbenhActionPerformed

    private void btnThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThuocActionPerformed
        new frThuoc().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnThuocActionPerformed

    private void btnDichvuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDichvuActionPerformed
        new frDichVu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDichvuActionPerformed

    private void btnDangxuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangxuatActionPerformed
        DangXuatHelper.xacNhanDangXuat(this);
    }//GEN-LAST:event_btnDangxuatActionPerformed

    private void btnDieutriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDieutriActionPerformed
        new frDieuTri().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDieutriActionPerformed

    private void btnTaikhoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTaikhoanActionPerformed
        new frTaiKhoan().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTaikhoanActionPerformed

    private void btnVienPhiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVienPhiActionPerformed
        new frVienPhi().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnVienPhiActionPerformed

    private void btnThongkeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongkeActionPerformed
        new frThongKe().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnThongkeActionPerformed

    private void btnPhanGiuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhanGiuongActionPerformed
        new frNhapVien().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPhanGiuongActionPerformed

    private void btnPhatThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhatThuocActionPerformed
        new frPhatThuoc().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPhatThuocActionPerformed

    private void btnThemGiuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemGiuongActionPerformed
        String maGiuong = txtMaGiuong.getText().trim();
        String tenPhong = (String) cbTenPhong.getSelectedItem();
        String giaPhongStr = txtGiaGiuong.getText().trim();

        // Kiểm tra dữ liệu đầu vào cho giường
        if (maGiuong.isEmpty() || tenPhong == null || giaPhongStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin giường!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double giaPhong = Double.parseDouble(giaPhongStr);
            if (giaPhong <= 0) {
                JOptionPane.showMessageDialog(this, "Giá giường phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Kiểm tra mã giường có trùng không
            if (phongBenhDAO.isMaGiuongExists(maGiuong)) {
                JOptionPane.showMessageDialog(this, "Mã giường đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = phongBenhDAO.themGiuong(maGiuong, tenPhong, giaPhong);
            if (success) {
                JOptionPane.showMessageDialog(this, "Thêm giường thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTableData(); // Cập nhật bảng giường
                txtMaGiuong.setText("");
                txtGiaGiuong.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi khi thêm giường!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá giường phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnThemGiuongActionPerformed

    private void btnThemPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemPhongActionPerformed
        String tenPhong = txtTenPhong.getText().trim();
        String loaiPhong = (String) cbLoaiPhong.getSelectedItem();
        String khoa = (String) cbKhoa.getSelectedItem();

        if (tenPhong.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phòng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Kiểm tra trùng tên phòng
        if (phongBenhDAO.isTenPhongExists(tenPhong)) {
            JOptionPane.showMessageDialog(this, "Tên phòng đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = phongBenhDAO.themPhong(tenPhong, loaiPhong, khoa);
        if (success) {
            JOptionPane.showMessageDialog(this, "Thêm phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            loadComboBoxData(); // Cập nhật cbTenPhong
            loadTableData();    // Cập nhật bảng
            txtTenPhong.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm phòng! Vui lòng kiểm tra dữ liệu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnThemPhongActionPerformed

    private void btnSuaPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaPhongActionPerformed
        int row = tblPhong.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phòng để sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tenPhong = txtTenPhong.getText().trim();
        String loaiPhong = (String) cbLoaiPhong.getSelectedItem();
        String khoa = (String) cbKhoa.getSelectedItem();

        if (tenPhong.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phòng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = phongBenhDAO.suaPhong(tenPhong, loaiPhong, khoa);
        if (success) {
            JOptionPane.showMessageDialog(this, "Sửa phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            loadComboBoxData();
            loadTableData();
            txtTenPhong.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi sửa phòng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnSuaPhongActionPerformed

    private void btnXoaPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaPhongActionPerformed
        int row = tblPhong.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phòng để xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tenPhong = (String) tableModelPhong.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa phòng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = phongBenhDAO.xoaPhong(tenPhong);
            if (success) {
                JOptionPane.showMessageDialog(this, "Xóa phòng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadComboBoxData();
                loadTableData();
                txtTenPhong.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa phòng! Phòng có thể đang chứa giường.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnXoaPhongActionPerformed

    private void btnSuaGiuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaGiuongActionPerformed
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một giường để sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String maGiuong = txtMaGiuong.getText().trim();
        String tenPhong = (String) cbTenPhong.getSelectedItem();
        String giaPhongStr = txtGiaGiuong.getText().trim();

        if (maGiuong.isEmpty() || tenPhong == null || giaPhongStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin giường!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double giaPhong = Double.parseDouble(giaPhongStr);
            boolean success = phongBenhDAO.suaGiuong(maGiuong, tenPhong, giaPhong);
            if (success) {
                JOptionPane.showMessageDialog(this, "Sửa giường thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                txtMaGiuong.setText("");
                txtGiaGiuong.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi khi sửa giường!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá giường phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnSuaGiuongActionPerformed

    private void btnXoaGiuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaGiuongActionPerformed
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một giường để xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String maGiuong = (String) tableModelGiuong.getValueAt(row, 0);
        String tinhTrang = (String) tableModelGiuong.getValueAt(row, 3); // Cột thứ 4 là Tình trạng
        if ("da su dung".equalsIgnoreCase(tinhTrang.trim())) {
            JOptionPane.showMessageDialog(this, "Không thể xóa giường đang được sử dụng!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa giường này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = phongBenhDAO.xoaGiuong(maGiuong);
            if (success) {
                JOptionPane.showMessageDialog(this, "Xóa giường thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                txtMaGiuong.setText("");
                txtGiaGiuong.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa giường!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnXoaGiuongActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        timKiem();
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void cbTenPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTenPhongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTenPhongActionPerformed

    private void btnNhapExcelPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNhapExcelPhongActionPerformed
        String[] options = {"Phòng", "Giường", "Cả hai"};
        int choice = JOptionPane.showOptionDialog(this, 
            "Bạn muốn nhập dữ liệu nào?", 
            "Chọn loại dữ liệu", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, options, options[2]);
        
        if (choice == JOptionPane.CLOSED_OPTION) {
            return; // Người dùng đóng dialog
        }
        
        boolean importPhong = (choice == 0 || choice == 2);
        boolean importGiuong = (choice == 1 || choice == 2);
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn file Excel để nhập");
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (FileInputStream fileIn = new FileInputStream(fileChooser.getSelectedFile());
                 Workbook workbook = new XSSFWorkbook(fileIn)) {
                int importedPhong = 0;
                int importedGiuong = 0;
                
                // Nhập sheet Phòng
                if (importPhong) {
                    Sheet sheetPhong = workbook.getSheet("Phong");
                    if (sheetPhong != null) {
                        for (int i = 1; i <= sheetPhong.getLastRowNum(); i++) {
                            Row row = sheetPhong.getRow(i);
                            if (row == null) continue;
                            
                            String tenPhong = row.getCell(0) != null ? row.getCell(0).toString().trim() : "";
                            String loaiPhong = row.getCell(1) != null ? row.getCell(1).toString().trim() : "";
                            String khoa = row.getCell(2) != null ? row.getCell(2).toString().trim() : "";
                            
                            if (!tenPhong.isEmpty() && !loaiPhong.isEmpty()) {
                                // Kiểm tra loaiPhong hợp lệ
                                if (!loaiPhong.equals("thuong") && !loaiPhong.equals("vip") && !loaiPhong.equals("cach ly")) {
                                    System.err.println("Loại phòng không hợp lệ: " + loaiPhong);
                                    continue;
                                }
                                if (!phongBenhDAO.isTenPhongExists(tenPhong)) {
                                    boolean success = phongBenhDAO.themPhong(tenPhong, loaiPhong, khoa);
                                    if (success) {
                                        importedPhong++;
                                    } else {
                                        System.err.println("Lỗi khi thêm phòng từ Excel: " + tenPhong);
                                    }
                                }
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Không tìm thấy sheet 'Phong' trong file Excel!", "Lỗi", JOptionPane.WARNING_MESSAGE);
                    }
                }
                
                // Nhập sheet Giường
                if (importGiuong) {
                    Sheet sheetGiuong = workbook.getSheet("Giuong");
                    if (sheetGiuong != null) {
                        for (int i = 1; i <= sheetGiuong.getLastRowNum(); i++) {
                            Row row = sheetGiuong.getRow(i);
                            if (row == null) continue;
                            
                            String maGiuong = row.getCell(0) != null ? row.getCell(0).toString().trim() : "";
                            String tenPhong = row.getCell(1) != null ? row.getCell(1).toString().trim() : "";
                            String giaPhongStr = row.getCell(2) != null ? row.getCell(2).toString().trim() : "";
                            String tinhTrang = row.getCell(3) != null ? row.getCell(3).toString().trim() : "Trong";
                            
                            if (!maGiuong.isEmpty() && !tenPhong.isEmpty() && !giaPhongStr.isEmpty()) {
                                try {
                                    double giaPhong = Double.parseDouble(giaPhongStr);
                                    if (giaPhong <= 0) {
                                        System.err.println("Giá giường không hợp lệ: " + giaPhongStr);
                                        continue;
                                    }
                                    // Kiểm tra tenPhong tồn tại
                                    if (!phongBenhDAO.isTenPhongExists(tenPhong)) {
                                        System.err.println("Tên phòng không tồn tại: " + tenPhong);
                                        continue;
                                    }
                                    // Kiểm tra tinhTrang hợp lệ
                                    if (!tinhTrang.equals("Trong") && !tinhTrang.equals("da su dung")) {
                                        System.err.println("Tình trạng không hợp lệ: " + tinhTrang);
                                        continue;
                                    }
                                    if (!phongBenhDAO.isMaGiuongExists(maGiuong)) {
                                        boolean success = phongBenhDAO.themGiuong(maGiuong, tenPhong, giaPhong);
                                        if (success) {
                                            importedGiuong++;
                                        } else {
                                            System.err.println("Lỗi khi thêm giường từ Excel: " + maGiuong);
                                        }
                                    }
                                } catch (NumberFormatException ex) {
                                    System.err.println("Lỗi định dạng giá giường từ Excel: " + maGiuong);
                                }
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Không tìm thấy sheet 'Giuong' trong file Excel!", "Lỗi", JOptionPane.WARNING_MESSAGE);
                    }
                }
                
                loadComboBoxData();
                loadTableData();
                String message = String.format("Nhập dữ liệu từ Excel thành công! (%d phòng, %d giường)", importedPhong, importedGiuong);
                JOptionPane.showMessageDialog(this, message, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi nhập file Excel: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnNhapExcelPhongActionPerformed

    private void btnXuatExcelPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelPhongActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file Excel");
        fileChooser.setSelectedFile(new java.io.File("PhongBenh.xlsx"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (Workbook workbook = new XSSFWorkbook()) {
                // Sheet Phòng
                Sheet sheetPhong = workbook.createSheet("Phong");
                Row headerPhong = sheetPhong.createRow(0);
                String[] headersPhong = {"Tên phòng", "Loại phòng"};
                for (int i = 0; i < headersPhong.length; i++) {
                    headerPhong.createCell(i).setCellValue(headersPhong[i]);
                }
                
                List<Object[]> danhSachPhong = phongBenhDAO.getDanhSachPhong();
                int rowNumPhong = 1;
                for (Object[] rowData : danhSachPhong) {
                    Row row = sheetPhong.createRow(rowNumPhong++);
                    for (int i = 0; i < rowData.length; i++) {
                        Cell cell = row.createCell(i);
                        if (rowData[i] != null) {
                            cell.setCellValue(rowData[i].toString());
                        }
                    }
                }
                System.out.println("Exported " + danhSachPhong.size() + " phòng");
                
                // Sheet Giường
                Sheet sheetGiuong = workbook.createSheet("Giuong");
                Row headerGiuong = sheetGiuong.createRow(0);
                String[] headersGiuong = {"Mã giường", "Tên phòng", "Giá giường", "Tình trạng"};
                for (int i = 0; i < headersGiuong.length; i++) {
                    headerGiuong.createCell(i).setCellValue(headersGiuong[i]);
                }
                
                List<Object[]> danhSachGiuong = phongBenhDAO.getDanhSachGiuong();
                int rowNumGiuong = 1;
                for (Object[] rowData : danhSachGiuong) {
                    Row row = sheetGiuong.createRow(rowNumGiuong++);
                    for (int i = 0; i < rowData.length; i++) {
                        Cell cell = row.createCell(i);
                        if (rowData[i] != null) {
                            cell.setCellValue(rowData[i].toString());
                        }
                    }
                }
                System.out.println("Exported " + danhSachGiuong.size() + " giường");
                
                // Ghi file
                try (FileOutputStream fileOut = new FileOutputStream(fileChooser.getSelectedFile())) {
                    workbook.write(fileOut);
                    JOptionPane.showMessageDialog(this, "Xuất file Excel thành công! (" + danhSachPhong.size() + " phòng, " + danhSachGiuong.size() + " giường)", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xuất file Excel: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnXuatExcelPhongActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frPhongBenh.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frPhongBenh.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frPhongBenh.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frPhongBenh.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frPhongBenh().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBacsi;
    private javax.swing.JButton btnBenhnhan;
    private javax.swing.JButton btnDangxuat;
    private javax.swing.JButton btnDichvu;
    private javax.swing.JButton btnDieutri;
    private javax.swing.JButton btnNhapExcelPhong;
    private javax.swing.JButton btnPhanGiuong;
    private javax.swing.JButton btnPhatThuoc;
    private javax.swing.JButton btnPhongbenh;
    private javax.swing.JButton btnSuaGiuong;
    private javax.swing.JButton btnSuaPhong;
    private javax.swing.JButton btnTaikhoan;
    private javax.swing.JButton btnThemGiuong;
    private javax.swing.JButton btnThemPhong;
    private javax.swing.JButton btnThongke;
    private javax.swing.JButton btnThuoc;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnVienPhi;
    private javax.swing.JButton btnXoaGiuong;
    private javax.swing.JButton btnXoaPhong;
    private javax.swing.JButton btnXuatExcelPhong;
    private javax.swing.JComboBox<String> cbKhoa;
    private javax.swing.JComboBox<String> cbLoaiPhong;
    private javax.swing.JComboBox<String> cbTenPhong;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel jlabel;
    private javax.swing.JTable tblPhong;
    private javax.swing.JTextField txtGiaGiuong;
    private javax.swing.JTextField txtMaGiuong;
    private javax.swing.JTextField txtTenPhong;
    private javax.swing.JTextField txtTiemKiemBn;
    // End of variables declaration//GEN-END:variables
}
