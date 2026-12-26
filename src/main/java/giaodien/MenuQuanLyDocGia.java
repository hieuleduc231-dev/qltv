package giaodien;

public class MenuQuanLyDocGia extends javax.swing.JPanel {
    public MenuQuanLyDocGia() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        nenMenu = new javax.swing.JPanel();
        nutNhom = new javax.swing.JButton();
        muiTen = new javax.swing.JLabel();
        nutHoSoDocGia = new javax.swing.JButton();
        nutTheThuVien = new javax.swing.JButton();
        nutQuanLyViPham = new javax.swing.JButton();
        nutDeXuatSach = new javax.swing.JButton();
        setBackground(new java.awt.Color(244,246,250));
        nenMenu.setBackground(new java.awt.Color(25,38,68));
        nutNhom.setText("Quản lý độc giả");
        nutNhom.setFont(new java.awt.Font("Segoe UI",1,15));
        nutNhom.setBackground(new java.awt.Color(20,85,233));
        nutNhom.setForeground(new java.awt.Color(255,255,255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(2);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_trang.png")));
        nutNhom.setIconTextGap(11);
        muiTen.setText("");
        muiTen.setFont(new java.awt.Font("Segoe UI",0,14));
        muiTen.setForeground(new java.awt.Color(255,255,255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png")));
        muiTen.setHorizontalAlignment(0);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20,85,233));
        nutHoSoDocGia.setText("Hồ sơ độc giả");
        nutHoSoDocGia.setFont(new java.awt.Font("Segoe UI",0,14));
        nutHoSoDocGia.setBackground(new java.awt.Color(25,38,68));
        nutHoSoDocGia.setForeground(new java.awt.Color(255,255,255));
        nutHoSoDocGia.setFocusPainted(false);
        nutHoSoDocGia.setBorderPainted(false);
        nutHoSoDocGia.setOpaque(true);
        nutHoSoDocGia.setHorizontalAlignment(2);
        nutTheThuVien.setText("Quản lý thẻ thư viện");
        nutTheThuVien.setFont(new java.awt.Font("Segoe UI",0,14));
        nutTheThuVien.setBackground(new java.awt.Color(25,38,68));
        nutTheThuVien.setForeground(new java.awt.Color(255,255,255));
        nutTheThuVien.setFocusPainted(false);
        nutTheThuVien.setBorderPainted(false);
        nutTheThuVien.setOpaque(true);
        nutTheThuVien.setHorizontalAlignment(2);
        nutQuanLyViPham.setText("Quản lý vi phạm");
        nutQuanLyViPham.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyViPham.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyViPham.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyViPham.setFocusPainted(false);
        nutQuanLyViPham.setBorderPainted(false);
        nutQuanLyViPham.setOpaque(true);
        nutQuanLyViPham.setHorizontalAlignment(2);
        nutDeXuatSach.setText("Quản lý đề xuất sách");
        nutDeXuatSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutDeXuatSach.setBackground(new java.awt.Color(25,38,68));
        nutDeXuatSach.setForeground(new java.awt.Color(255,255,255));
        nutDeXuatSach.setFocusPainted(false);
        nutDeXuatSach.setBorderPainted(false);
        nutDeXuatSach.setOpaque(true);
        nutDeXuatSach.setHorizontalAlignment(2);
        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(8).addComponent(nutNhom,232,232,232).addGap(40))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(240).addComponent(muiTen,32,32,32).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutHoSoDocGia,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutTheThuVien,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyViPham,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutDeXuatSach,236,236,236).addGap(8)));
        nenMenuLayout.setVerticalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(nutNhom,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(muiTen,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(58).addComponent(nutHoSoDocGia,39,39,39).addGap(141))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(101).addComponent(nutTheThuVien,39,39,39).addGap(98))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(144).addComponent(nutQuanLyViPham,39,39,39).addGap(55))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(187).addComponent(nutDeXuatSach,39,39,39).addGap(12)));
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLyDocGia");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLyDocGia());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JLabel muiTen;
    private javax.swing.JButton nutHoSoDocGia;
    private javax.swing.JButton nutTheThuVien;
    private javax.swing.JButton nutQuanLyViPham;
    private javax.swing.JButton nutDeXuatSach;
    // End of variables declaration//GEN-END:variables
}
