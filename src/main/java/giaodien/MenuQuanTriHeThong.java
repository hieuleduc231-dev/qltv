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
        setBackground(new java.awt.Color(244,246,250));
        nenMenu.setBackground(new java.awt.Color(25,38,68));
        nutNhom.setText("Quản trị hệ thống");
        nutNhom.setFont(new java.awt.Font("Segoe UI",1,15));
        nutNhom.setBackground(new java.awt.Color(20,85,233));
        nutNhom.setForeground(new java.awt.Color(255,255,255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(2);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/hethong_trang.png")));
        nutNhom.setIconTextGap(11);
        muiTen.setText("");
        muiTen.setFont(new java.awt.Font("Segoe UI",0,14));
        muiTen.setForeground(new java.awt.Color(255,255,255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png")));
        muiTen.setHorizontalAlignment(0);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20,85,233));
        nutDangNhap.setText("Xác thực người dùng");
        nutDangNhap.setFont(new java.awt.Font("Segoe UI",0,14));
        nutDangNhap.setBackground(new java.awt.Color(25,38,68));
        nutDangNhap.setForeground(new java.awt.Color(255,255,255));
        nutDangNhap.setFocusPainted(false);
        nutDangNhap.setBorderPainted(false);
        nutDangNhap.setOpaque(true);
        nutDangNhap.setHorizontalAlignment(2);
        nutQuanLyTaiKhoan.setText("Quản lý tài khoản");
        nutQuanLyTaiKhoan.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyTaiKhoan.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyTaiKhoan.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyTaiKhoan.setFocusPainted(false);
        nutQuanLyTaiKhoan.setBorderPainted(false);
        nutQuanLyTaiKhoan.setOpaque(true);
        nutQuanLyTaiKhoan.setHorizontalAlignment(2);
        nutQuanLyNhanVien.setText("Quản lý nhân viên");
        nutQuanLyNhanVien.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyNhanVien.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyNhanVien.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyNhanVien.setFocusPainted(false);
        nutQuanLyNhanVien.setBorderPainted(false);
        nutQuanLyNhanVien.setOpaque(true);
        nutQuanLyNhanVien.setHorizontalAlignment(2);
        nutQuanLyPhanQuyen.setText("Quản lý phân quyền");
        nutQuanLyPhanQuyen.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyPhanQuyen.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyPhanQuyen.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyPhanQuyen.setFocusPainted(false);
        nutQuanLyPhanQuyen.setBorderPainted(false);
        nutQuanLyPhanQuyen.setOpaque(true);
        nutQuanLyPhanQuyen.setHorizontalAlignment(2);
        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(8).addComponent(nutNhom,232,232,232).addGap(40))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(240).addComponent(muiTen,32,32,32).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutDangNhap,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyTaiKhoan,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyNhanVien,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyPhanQuyen,236,236,236).addGap(8)));
        nenMenuLayout.setVerticalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(nutNhom,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(muiTen,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(58).addComponent(nutDangNhap,39,39,39).addGap(141))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(101).addComponent(nutQuanLyTaiKhoan,39,39,39).addGap(98))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(144).addComponent(nutQuanLyNhanVien,39,39,39).addGap(55))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(187).addComponent(nutQuanLyPhanQuyen,39,39,39).addGap(12)));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addComponent(nenMenu,280,280,280)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addComponent(nenMenu,238,238,238)));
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
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JLabel muiTen;
    private javax.swing.JButton nutDangNhap;
    private javax.swing.JButton nutQuanLyTaiKhoan;
    private javax.swing.JButton nutQuanLyNhanVien;
    private javax.swing.JButton nutQuanLyPhanQuyen;
    // End of variables declaration//GEN-END:variables
}
