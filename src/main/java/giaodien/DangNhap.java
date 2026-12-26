package giaodien;

public class DangNhap extends javax.swing.JFrame {
    public DangNhap() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        khoiThuVien = new javax.swing.JPanel();
        bieuTuongThuVien = new javax.swing.JLabel();
        tenThuVien = new javax.swing.JLabel();
        moTa = new javax.swing.JLabel();
        khoiDangNhap = new javax.swing.JPanel();
        tieuDeDangNhap = new javax.swing.JLabel();
        huongDan = new javax.swing.JLabel();
        nhanTenDangNhap = new javax.swing.JLabel();
        oTenDangNhap = new javax.swing.JTextField();
        nhanMatKhau = new javax.swing.JLabel();
        oMatKhau = new javax.swing.JPasswordField();
        ghiNhoDangNhap = new javax.swing.JCheckBox();
        nutDangNhap = new javax.swing.JButton();
        thongBao = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Đăng nhập - Quản lý thư viện");
        khoiThuVien.setBackground(new java.awt.Color(25,38,68));
        bieuTuongThuVien.setText("");
        bieuTuongThuVien.setFont(new java.awt.Font("Segoe UI",1,20));
        bieuTuongThuVien.setForeground(new java.awt.Color(255,255,255));
        bieuTuongThuVien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/thu_vien_lon.png")));
        bieuTuongThuVien.setHorizontalAlignment(0);
        tenThuVien.setText("QUẢN LÝ THƯ VIỆN");
        tenThuVien.setFont(new java.awt.Font("Segoe UI",1,27));
        tenThuVien.setForeground(new java.awt.Color(255,255,255));
        tenThuVien.setHorizontalAlignment(0);
        moTa.setText("Hệ thống quản lý thư viện");
        moTa.setFont(new java.awt.Font("Segoe UI",0,16));
        moTa.setForeground(new java.awt.Color(203,217,244));
        moTa.setHorizontalAlignment(0);
        khoiDangNhap.setBackground(new java.awt.Color(255,255,255));
        tieuDeDangNhap.setText("Đăng nhập");
        tieuDeDangNhap.setFont(new java.awt.Font("Segoe UI",1,34));
        tieuDeDangNhap.setForeground(new java.awt.Color(24,35,60));
        huongDan.setText("Vui lòng nhập tài khoản của bạn");
        huongDan.setFont(new java.awt.Font("Segoe UI",0,15));
        huongDan.setForeground(new java.awt.Color(100,116,139));
        nhanTenDangNhap.setText("Tên đăng nhập");
        nhanTenDangNhap.setFont(new java.awt.Font("Segoe UI",1,15));
        nhanTenDangNhap.setForeground(new java.awt.Color(24,35,60));
        nhanTenDangNhap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_den.png")));
        nhanTenDangNhap.setIconTextGap(8);
        oTenDangNhap.setText("");
        oTenDangNhap.setFont(new java.awt.Font("Segoe UI",0,15));
        oTenDangNhap.setBackground(new java.awt.Color(255,255,255));
        oTenDangNhap.setForeground(new java.awt.Color(24,35,60));
        nhanMatKhau.setText("Mật khẩu");
        nhanMatKhau.setFont(new java.awt.Font("Segoe UI",1,15));
        nhanMatKhau.setForeground(new java.awt.Color(24,35,60));
        nhanMatKhau.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/khoa_den.png")));
        nhanMatKhau.setIconTextGap(8);
        oMatKhau.setFont(new java.awt.Font("Segoe UI",0,16));
        oMatKhau.setBackground(new java.awt.Color(255,255,255));
        ghiNhoDangNhap.setText("Ghi nhớ đăng nhập");
        ghiNhoDangNhap.setFont(new java.awt.Font("Segoe UI",0,14));
        ghiNhoDangNhap.setForeground(new java.awt.Color(24,35,60));
        ghiNhoDangNhap.setBackground(new java.awt.Color(255,255,255));
        nutDangNhap.setText("Đăng nhập");
        nutDangNhap.setFont(new java.awt.Font("Segoe UI",1,15));
        nutDangNhap.setBackground(new java.awt.Color(20,85,233));
        nutDangNhap.setForeground(new java.awt.Color(255,255,255));
        nutDangNhap.setFocusPainted(false);
        nutDangNhap.setBorderPainted(false);
        nutDangNhap.setOpaque(true);
        nutDangNhap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/dangnhap_trang.png")));
        nutDangNhap.setIconTextGap(10);
        thongBao.setText("");
        thongBao.setFont(new java.awt.Font("Segoe UI",0,14));
        thongBao.setForeground(new java.awt.Color(185,28,28));
        javax.swing.GroupLayout khoiDangNhapLayout = new javax.swing.GroupLayout(khoiDangNhap);
        khoiDangNhap.setLayout(khoiDangNhapLayout);
        khoiDangNhapLayout.setHorizontalGroup(khoiDangNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(tieuDeDangNhap,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(huongDan,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(nhanTenDangNhap,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(oTenDangNhap,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(nhanMatKhau,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(oMatKhau,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(ghiNhoDangNhap,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(nutDangNhap,360,360,360).addGap(55))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(55).addComponent(thongBao,360,360,360).addGap(55)));
        khoiDangNhapLayout.setVerticalGroup(khoiDangNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(65).addComponent(tieuDeDangNhap,54,54,54).addGap(441))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(120).addComponent(huongDan,28,28,28).addGap(412))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(181).addComponent(nhanTenDangNhap,28,28,28).addGap(351))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(214).addComponent(oTenDangNhap,44,44,44).addGap(302))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(274).addComponent(nhanMatKhau,28,28,28).addGap(258))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(307).addComponent(oMatKhau,44,44,44).addGap(209))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(365).addComponent(ghiNhoDangNhap,34,34,34).addGap(161))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(414).addComponent(nutDangNhap,49,49,49).addGap(97))
            .addGroup(khoiDangNhapLayout.createSequentialGroup().addGap(477).addComponent(thongBao,32,32,32).addGap(51)));
        javax.swing.GroupLayout khoiThuVienLayout = new javax.swing.GroupLayout(khoiThuVien);
        khoiThuVien.setLayout(khoiThuVienLayout);
        khoiThuVienLayout.setHorizontalGroup(khoiThuVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(45).addComponent(bieuTuongThuVien,340,340,340).addGap(45))
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(20).addComponent(tenThuVien,390,390,390).addGap(20))
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(30).addComponent(moTa,370,370,370).addGap(30)));
        khoiThuVienLayout.setVerticalGroup(khoiThuVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(100).addComponent(bieuTuongThuVien,160,160,160).addGap(300))
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(275).addComponent(tenThuVien,45,45,45).addGap(240))
            .addGroup(khoiThuVienLayout.createSequentialGroup().addGap(325).addComponent(moTa,28,28,28).addGap(207)));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addComponent(khoiThuVien,430,430,430).addGap(470))
            .addGroup(layout.createSequentialGroup().addGap(430).addComponent(khoiDangNhap,470,470,470)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addComponent(khoiThuVien,560,560,560))
            .addGroup(layout.createSequentialGroup().addComponent(khoiDangNhap,560,560,560)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            // Tạm bỏ qua đăng nhập trong giai đoạn phát triển vì chưa tạo tài khoản.
            // Khi hoàn thiện xác thực, đổi lại thành new DangNhap().
            ManHinhChinh cuaSo = new ManHinhChinh();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel khoiThuVien;
    private javax.swing.JLabel bieuTuongThuVien;
    private javax.swing.JLabel tenThuVien;
    private javax.swing.JLabel moTa;
    private javax.swing.JPanel khoiDangNhap;
    private javax.swing.JLabel tieuDeDangNhap;
    private javax.swing.JLabel huongDan;
    private javax.swing.JLabel nhanTenDangNhap;
    private javax.swing.JTextField oTenDangNhap;
    private javax.swing.JLabel nhanMatKhau;
    private javax.swing.JPasswordField oMatKhau;
    private javax.swing.JCheckBox ghiNhoDangNhap;
    private javax.swing.JButton nutDangNhap;
    private javax.swing.JLabel thongBao;
    // End of variables declaration//GEN-END:variables
}
