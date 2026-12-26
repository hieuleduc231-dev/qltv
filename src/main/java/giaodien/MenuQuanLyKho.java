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
        setBackground(new java.awt.Color(244,246,250));
        nenMenu.setBackground(new java.awt.Color(25,38,68));
        nutNhom.setText("Quản lý kho");
        nutNhom.setFont(new java.awt.Font("Segoe UI",1,15));
        nutNhom.setBackground(new java.awt.Color(20,85,233));
        nutNhom.setForeground(new java.awt.Color(255,255,255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(2);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/kho_trang.png")));
        nutNhom.setIconTextGap(11);
        muiTen.setText("");
        muiTen.setFont(new java.awt.Font("Segoe UI",0,14));
        muiTen.setForeground(new java.awt.Color(255,255,255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png")));
        muiTen.setHorizontalAlignment(0);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20,85,233));
        nutNhapSach.setText("Quản lý nhập sách");
        nutNhapSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutNhapSach.setBackground(new java.awt.Color(25,38,68));
        nutNhapSach.setForeground(new java.awt.Color(255,255,255));
        nutNhapSach.setFocusPainted(false);
        nutNhapSach.setBorderPainted(false);
        nutNhapSach.setOpaque(true);
        nutNhapSach.setHorizontalAlignment(2);
        nutKiemKeSach.setText("Quản lý kiểm kê sách");
        nutKiemKeSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutKiemKeSach.setBackground(new java.awt.Color(25,38,68));
        nutKiemKeSach.setForeground(new java.awt.Color(255,255,255));
        nutKiemKeSach.setFocusPainted(false);
        nutKiemKeSach.setBorderPainted(false);
        nutKiemKeSach.setOpaque(true);
        nutKiemKeSach.setHorizontalAlignment(2);
        nutThanhLySach.setText("Quản lý thanh lý sách");
        nutThanhLySach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutThanhLySach.setBackground(new java.awt.Color(25,38,68));
        nutThanhLySach.setForeground(new java.awt.Color(255,255,255));
        nutThanhLySach.setFocusPainted(false);
        nutThanhLySach.setBorderPainted(false);
        nutThanhLySach.setOpaque(true);
        nutThanhLySach.setHorizontalAlignment(2);
        nutThongKeBaoCao.setText("Thống kê và báo cáo");
        nutThongKeBaoCao.setFont(new java.awt.Font("Segoe UI",0,14));
        nutThongKeBaoCao.setBackground(new java.awt.Color(25,38,68));
        nutThongKeBaoCao.setForeground(new java.awt.Color(255,255,255));
        nutThongKeBaoCao.setFocusPainted(false);
        nutThongKeBaoCao.setBorderPainted(false);
        nutThongKeBaoCao.setOpaque(true);
        nutThongKeBaoCao.setHorizontalAlignment(2);
        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(8).addComponent(nutNhom,232,232,232).addGap(40))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(240).addComponent(muiTen,32,32,32).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutNhapSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutKiemKeSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutThanhLySach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutThongKeBaoCao,236,236,236).addGap(8)));
        nenMenuLayout.setVerticalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(nutNhom,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(muiTen,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(58).addComponent(nutNhapSach,39,39,39).addGap(141))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(101).addComponent(nutKiemKeSach,39,39,39).addGap(98))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(144).addComponent(nutThanhLySach,39,39,39).addGap(55))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(187).addComponent(nutThongKeBaoCao,39,39,39).addGap(12)));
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLyKho");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLyKho());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JLabel muiTen;
    private javax.swing.JButton nutNhapSach;
    private javax.swing.JButton nutKiemKeSach;
    private javax.swing.JButton nutThanhLySach;
    private javax.swing.JButton nutThongKeBaoCao;
    // End of variables declaration//GEN-END:variables
}
