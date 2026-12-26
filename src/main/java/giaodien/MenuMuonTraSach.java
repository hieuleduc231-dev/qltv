package giaodien;

public class MenuMuonTraSach extends javax.swing.JPanel {
    public MenuMuonTraSach() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        nenMenu = new javax.swing.JPanel();
        nutNhom = new javax.swing.JButton();
        muiTen = new javax.swing.JLabel();
        nutMuonSach = new javax.swing.JButton();
        nutTraSach = new javax.swing.JButton();
        nutGiaHanMuonSach = new javax.swing.JButton();
        nutDatTruocSach = new javax.swing.JButton();
        setBackground(new java.awt.Color(244,246,250));
        nenMenu.setBackground(new java.awt.Color(25,38,68));
        nutNhom.setText("Mượn – trả sách");
        nutNhom.setFont(new java.awt.Font("Segoe UI",1,15));
        nutNhom.setBackground(new java.awt.Color(20,85,233));
        nutNhom.setForeground(new java.awt.Color(255,255,255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(2);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/muontra_trang.png")));
        nutNhom.setIconTextGap(11);
        muiTen.setText("");
        muiTen.setFont(new java.awt.Font("Segoe UI",0,14));
        muiTen.setForeground(new java.awt.Color(255,255,255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png")));
        muiTen.setHorizontalAlignment(0);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20,85,233));
        nutMuonSach.setText("Quản lý mượn sách");
        nutMuonSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutMuonSach.setBackground(new java.awt.Color(25,38,68));
        nutMuonSach.setForeground(new java.awt.Color(255,255,255));
        nutMuonSach.setFocusPainted(false);
        nutMuonSach.setBorderPainted(false);
        nutMuonSach.setOpaque(true);
        nutMuonSach.setHorizontalAlignment(2);
        nutTraSach.setText("Quản lý trả sách");
        nutTraSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutTraSach.setBackground(new java.awt.Color(25,38,68));
        nutTraSach.setForeground(new java.awt.Color(255,255,255));
        nutTraSach.setFocusPainted(false);
        nutTraSach.setBorderPainted(false);
        nutTraSach.setOpaque(true);
        nutTraSach.setHorizontalAlignment(2);
        nutGiaHanMuonSach.setText("Gia hạn mượn sách");
        nutGiaHanMuonSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutGiaHanMuonSach.setBackground(new java.awt.Color(25,38,68));
        nutGiaHanMuonSach.setForeground(new java.awt.Color(255,255,255));
        nutGiaHanMuonSach.setFocusPainted(false);
        nutGiaHanMuonSach.setBorderPainted(false);
        nutGiaHanMuonSach.setOpaque(true);
        nutGiaHanMuonSach.setHorizontalAlignment(2);
        nutDatTruocSach.setText("Đặt trước sách");
        nutDatTruocSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutDatTruocSach.setBackground(new java.awt.Color(25,38,68));
        nutDatTruocSach.setForeground(new java.awt.Color(255,255,255));
        nutDatTruocSach.setFocusPainted(false);
        nutDatTruocSach.setBorderPainted(false);
        nutDatTruocSach.setOpaque(true);
        nutDatTruocSach.setHorizontalAlignment(2);
        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(8).addComponent(nutNhom,232,232,232).addGap(40))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(240).addComponent(muiTen,32,32,32).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutMuonSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutTraSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutGiaHanMuonSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutDatTruocSach,236,236,236).addGap(8)));
        nenMenuLayout.setVerticalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(nutNhom,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(muiTen,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(58).addComponent(nutMuonSach,39,39,39).addGap(141))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(101).addComponent(nutTraSach,39,39,39).addGap(98))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(144).addComponent(nutGiaHanMuonSach,39,39,39).addGap(55))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(187).addComponent(nutDatTruocSach,39,39,39).addGap(12)));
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuMuonTraSach");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuMuonTraSach());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JLabel muiTen;
    private javax.swing.JButton nutMuonSach;
    private javax.swing.JButton nutTraSach;
    private javax.swing.JButton nutGiaHanMuonSach;
    private javax.swing.JButton nutDatTruocSach;
    // End of variables declaration//GEN-END:variables
}
