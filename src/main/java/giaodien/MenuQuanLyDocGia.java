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

        setBackground(new java.awt.Color(244, 246, 250));

        nenMenu.setBackground(new java.awt.Color(25, 38, 68));

        nutNhom.setText("Quản lý độc giả");
        nutNhom.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom.setBackground(new java.awt.Color(20, 85, 233));
        nutNhom.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_trang.png"))); // NOI18N
        nutNhom.setIconTextGap(11);

        muiTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        muiTen.setForeground(new java.awt.Color(255, 255, 255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png"))); // NOI18N
        muiTen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20, 85, 233));

        nutHoSoDocGia.setText("Hồ sơ độc giả");
        nutHoSoDocGia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutHoSoDocGia.setBackground(new java.awt.Color(25, 38, 68));
        nutHoSoDocGia.setForeground(new java.awt.Color(255, 255, 255));
        nutHoSoDocGia.setFocusPainted(false);
        nutHoSoDocGia.setBorderPainted(false);
        nutHoSoDocGia.setOpaque(true);
        nutHoSoDocGia.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutTheThuVien.setBackground(new java.awt.Color(25, 38, 68));
        nutTheThuVien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutTheThuVien.setForeground(new java.awt.Color(255, 255, 255));
        nutTheThuVien.setText("Cấp, gia hạn, khóa thẻ");
        nutTheThuVien.setBorderPainted(false);
        nutTheThuVien.setFocusPainted(false);
        nutTheThuVien.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutTheThuVien.setOpaque(true);

        nutQuanLyViPham.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyViPham.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyViPham.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyViPham.setText("Vi phạm và tiền phạt");
        nutQuanLyViPham.setBorderPainted(false);
        nutQuanLyViPham.setFocusPainted(false);
        nutQuanLyViPham.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyViPham.setOpaque(true);

        nutDeXuatSach.setBackground(new java.awt.Color(25, 38, 68));
        nutDeXuatSach.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutDeXuatSach.setForeground(new java.awt.Color(255, 255, 255));
        nutDeXuatSach.setText("Lịch sử mượn trả");
        nutDeXuatSach.setBorderPainted(false);
        nutDeXuatSach.setFocusPainted(false);
        nutDeXuatSach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutDeXuatSach.setOpaque(true);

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
                        .addComponent(nutHoSoDocGia, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutTheThuVien, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyViPham, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutDeXuatSach, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(nutHoSoDocGia, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(nutTheThuVien, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(nutQuanLyViPham, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(187, 187, 187)
                        .addComponent(nutDeXuatSach, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLyDocGia");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLyDocGia());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel muiTen;
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutDeXuatSach;
    private javax.swing.JButton nutHoSoDocGia;
    private javax.swing.JButton nutNhom;
    private javax.swing.JButton nutQuanLyViPham;
    private javax.swing.JButton nutTheThuVien;
    // End of variables declaration//GEN-END:variables
}
