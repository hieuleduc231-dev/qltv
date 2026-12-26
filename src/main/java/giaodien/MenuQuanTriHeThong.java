package giaodien;

public class MenuQuanTriHeThong extends javax.swing.JPanel {
    public MenuQuanTriHeThong() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        nenMenu = new javax.swing.JPanel();
        nutNhom = new javax.swing.JButton();
        muiTen = new javax.swing.JLabel();
        nutDangNhap = new javax.swing.JButton();
        nutQuanLyTaiKhoan = new javax.swing.JButton();
        nutQuanLyNhanVien = new javax.swing.JButton();
        nutQuanLyPhanQuyen = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 250));

        nenMenu.setBackground(new java.awt.Color(25, 38, 68));

        nutNhom.setText("Quản trị hệ thống");
        nutNhom.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom.setBackground(new java.awt.Color(20, 85, 233));
        nutNhom.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/hethong_trang.png"))); // NOI18N
        nutNhom.setIconTextGap(11);

        muiTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        muiTen.setForeground(new java.awt.Color(255, 255, 255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png"))); // NOI18N
        muiTen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20, 85, 233));

        nutDangNhap.setBackground(new java.awt.Color(25, 38, 68));
        nutDangNhap.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutDangNhap.setForeground(new java.awt.Color(255, 255, 255));
        nutDangNhap.setText("Đăng nhập / đổi mật khẩu");
        nutDangNhap.setBorderPainted(false);
        nutDangNhap.setFocusPainted(false);
        nutDangNhap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutDangNhap.setOpaque(true);

        nutQuanLyTaiKhoan.setText("Quản lý tài khoản");
        nutQuanLyTaiKhoan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyTaiKhoan.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyTaiKhoan.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyTaiKhoan.setFocusPainted(false);
        nutQuanLyTaiKhoan.setBorderPainted(false);
        nutQuanLyTaiKhoan.setOpaque(true);
        nutQuanLyTaiKhoan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutQuanLyNhanVien.setText("Quản lý nhân viên");
        nutQuanLyNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyNhanVien.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyNhanVien.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyNhanVien.setFocusPainted(false);
        nutQuanLyNhanVien.setBorderPainted(false);
        nutQuanLyNhanVien.setOpaque(true);
        nutQuanLyNhanVien.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutQuanLyPhanQuyen.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyPhanQuyen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyPhanQuyen.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyPhanQuyen.setText("Vai trò và phân quyền");
        nutQuanLyPhanQuyen.setBorderPainted(false);
        nutQuanLyPhanQuyen.setFocusPainted(false);
        nutQuanLyPhanQuyen.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyPhanQuyen.setOpaque(true);

        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(
            nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup()
                .addGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(nutNhom, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(240, 240, 240)
                        .addComponent(muiTen, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyPhanQuyen, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8))
        );
        nenMenuLayout.setVerticalGroup(
            nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup()
                .addGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(nutNhom, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(muiTen, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(nutDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(nutQuanLyTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(nutQuanLyNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(187, 187, 187)
                        .addComponent(nutQuanLyPhanQuyen, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nenMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nenMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanTriHeThong");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanTriHeThong());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel muiTen;
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutDangNhap;
    private javax.swing.JButton nutNhom;
    private javax.swing.JButton nutQuanLyNhanVien;
    private javax.swing.JButton nutQuanLyPhanQuyen;
    private javax.swing.JButton nutQuanLyTaiKhoan;
    // End of variables declaration//GEN-END:variables
}
