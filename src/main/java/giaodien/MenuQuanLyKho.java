package giaodien;

public class MenuQuanLyKho extends javax.swing.JPanel {
    public MenuQuanLyKho() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        nenMenu = new javax.swing.JPanel();
        nutNhom = new javax.swing.JButton();
        muiTen = new javax.swing.JLabel();
        nutNhapSach = new javax.swing.JButton();
        nutKiemKeSach = new javax.swing.JButton();
        nutThanhLySach = new javax.swing.JButton();
        nutThongKeBaoCao = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 250));

        nenMenu.setBackground(new java.awt.Color(25, 38, 68));

        nutNhom.setText("Quản lý kho");
        nutNhom.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom.setBackground(new java.awt.Color(20, 85, 233));
        nutNhom.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/kho_trang.png"))); // NOI18N
        nutNhom.setIconTextGap(11);

        muiTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        muiTen.setForeground(new java.awt.Color(255, 255, 255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png"))); // NOI18N
        muiTen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20, 85, 233));

        nutNhapSach.setText("Quản lý nhập sách");
        nutNhapSach.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutNhapSach.setBackground(new java.awt.Color(25, 38, 68));
        nutNhapSach.setForeground(new java.awt.Color(255, 255, 255));
        nutNhapSach.setFocusPainted(false);
        nutNhapSach.setBorderPainted(false);
        nutNhapSach.setOpaque(true);
        nutNhapSach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutKiemKeSach.setText("Quản lý kiểm kê sách");
        nutKiemKeSach.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutKiemKeSach.setBackground(new java.awt.Color(25, 38, 68));
        nutKiemKeSach.setForeground(new java.awt.Color(255, 255, 255));
        nutKiemKeSach.setFocusPainted(false);
        nutKiemKeSach.setBorderPainted(false);
        nutKiemKeSach.setOpaque(true);
        nutKiemKeSach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutThanhLySach.setText("Quản lý thanh lý sách");
        nutThanhLySach.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutThanhLySach.setBackground(new java.awt.Color(25, 38, 68));
        nutThanhLySach.setForeground(new java.awt.Color(255, 255, 255));
        nutThanhLySach.setFocusPainted(false);
        nutThanhLySach.setBorderPainted(false);
        nutThanhLySach.setOpaque(true);
        nutThanhLySach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        nutThongKeBaoCao.setBackground(new java.awt.Color(25, 38, 68));
        nutThongKeBaoCao.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutThongKeBaoCao.setForeground(new java.awt.Color(255, 255, 255));
        nutThongKeBaoCao.setText("Báo cáo biến động kho");
        nutThongKeBaoCao.setBorderPainted(false);
        nutThongKeBaoCao.setFocusPainted(false);
        nutThongKeBaoCao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutThongKeBaoCao.setOpaque(true);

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
                        .addComponent(nutNhapSach, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutKiemKeSach, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutThanhLySach, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(nutThongKeBaoCao, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(nutNhapSach, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(nutKiemKeSach, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(nutThanhLySach, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(nenMenuLayout.createSequentialGroup()
                        .addGap(187, 187, 187)
                        .addComponent(nutThongKeBaoCao, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLyKho");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLyKho());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel muiTen;
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutKiemKeSach;
    private javax.swing.JButton nutNhapSach;
    private javax.swing.JButton nutNhom;
    private javax.swing.JButton nutThanhLySach;
    private javax.swing.JButton nutThongKeBaoCao;
    // End of variables declaration//GEN-END:variables
}
