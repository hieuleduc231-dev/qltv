package giaodien;

public class MenuQuanLySach extends javax.swing.JPanel {
    public MenuQuanLySach() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        nenMenu = new javax.swing.JPanel();
        nutNhom = new javax.swing.JButton();
        muiTen = new javax.swing.JLabel();
        nutQuanLyDauSach = new javax.swing.JButton();
        nutQuanLyTheLoai = new javax.swing.JButton();
        nutQuanLyTacGia = new javax.swing.JButton();
        nutQuanLyNhaXuatBan = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 250));

        nenMenu.setBackground(new java.awt.Color(25, 38, 68));

        nutNhom.setBackground(new java.awt.Color(20, 85, 233));
        nutNhom.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_trang.png"))); // NOI18N
        nutNhom.setText("Quản lý sách");
        nutNhom.setBorderPainted(false);
        nutNhom.setFocusPainted(false);
        nutNhom.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom.setIconTextGap(11);
        nutNhom.setOpaque(true);

        muiTen.setBackground(new java.awt.Color(20, 85, 233));
        muiTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        muiTen.setForeground(new java.awt.Color(255, 255, 255));
        muiTen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png"))); // NOI18N
        muiTen.setOpaque(true);

        nutQuanLyDauSach.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyDauSach.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyDauSach.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyDauSach.setText("Quản lý thông tin sách");
        nutQuanLyDauSach.setBorderPainted(false);
        nutQuanLyDauSach.setFocusPainted(false);
        nutQuanLyDauSach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyDauSach.setOpaque(true);
        nutQuanLyDauSach.addActionListener(this::nutQuanLyDauSachActionPerformed);

        nutQuanLyTheLoai.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyTheLoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyTheLoai.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyTheLoai.setText("Tra cứu sách nâng cao");
        nutQuanLyTheLoai.setBorderPainted(false);
        nutQuanLyTheLoai.setFocusPainted(false);
        nutQuanLyTheLoai.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyTheLoai.setOpaque(true);

        nutQuanLyTacGia.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyTacGia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyTacGia.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyTacGia.setText("Đề xuất bổ sung sách");
        nutQuanLyTacGia.setBorderPainted(false);
        nutQuanLyTacGia.setFocusPainted(false);
        nutQuanLyTacGia.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyTacGia.setOpaque(true);

        nutQuanLyNhaXuatBan.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyNhaXuatBan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyNhaXuatBan.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLyNhaXuatBan.setText("Thống kê sách phổ biến");
        nutQuanLyNhaXuatBan.setBorderPainted(false);
        nutQuanLyNhaXuatBan.setFocusPainted(false);
        nutQuanLyNhaXuatBan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyNhaXuatBan.setOpaque(true);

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
                        .addComponent(nutQuanLyDauSach, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyTacGia, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutQuanLyNhaXuatBan, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(nutQuanLyDauSach, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(nutQuanLyTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(nutQuanLyTacGia, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(187, 187, 187)
                        .addComponent(nutQuanLyNhaXuatBan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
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

    private void nutQuanLyDauSachActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nutQuanLyDauSachActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nutQuanLyDauSachActionPerformed

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLySach");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLySach());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel muiTen;
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JButton nutQuanLyDauSach;
    private javax.swing.JButton nutQuanLyNhaXuatBan;
    private javax.swing.JButton nutQuanLyTacGia;
    private javax.swing.JButton nutQuanLyTheLoai;
    // End of variables declaration//GEN-END:variables
}
