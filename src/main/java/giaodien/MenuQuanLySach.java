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
        setBackground(new java.awt.Color(244,246,250));
        nenMenu.setBackground(new java.awt.Color(25,38,68));
        nutNhom.setText("Quản lý sách");
        nutNhom.setFont(new java.awt.Font("Segoe UI",1,15));
        nutNhom.setBackground(new java.awt.Color(20,85,233));
        nutNhom.setForeground(new java.awt.Color(255,255,255));
        nutNhom.setFocusPainted(false);
        nutNhom.setBorderPainted(false);
        nutNhom.setOpaque(true);
        nutNhom.setHorizontalAlignment(2);
        nutNhom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_trang.png")));
        nutNhom.setIconTextGap(11);
        muiTen.setText("");
        muiTen.setFont(new java.awt.Font("Segoe UI",0,14));
        muiTen.setForeground(new java.awt.Color(255,255,255));
        muiTen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png")));
        muiTen.setHorizontalAlignment(0);
        muiTen.setOpaque(true);
        muiTen.setBackground(new java.awt.Color(20,85,233));
        nutQuanLyDauSach.setText("Quản lý đầu sách");
        nutQuanLyDauSach.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyDauSach.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyDauSach.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyDauSach.setFocusPainted(false);
        nutQuanLyDauSach.setBorderPainted(false);
        nutQuanLyDauSach.setOpaque(true);
        nutQuanLyDauSach.setHorizontalAlignment(2);
        nutQuanLyTheLoai.setText("Quản lý thể loại");
        nutQuanLyTheLoai.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyTheLoai.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyTheLoai.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyTheLoai.setFocusPainted(false);
        nutQuanLyTheLoai.setBorderPainted(false);
        nutQuanLyTheLoai.setOpaque(true);
        nutQuanLyTheLoai.setHorizontalAlignment(2);
        nutQuanLyTacGia.setText("Quản lý tác giả");
        nutQuanLyTacGia.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyTacGia.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyTacGia.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyTacGia.setFocusPainted(false);
        nutQuanLyTacGia.setBorderPainted(false);
        nutQuanLyTacGia.setOpaque(true);
        nutQuanLyTacGia.setHorizontalAlignment(2);
        nutQuanLyNhaXuatBan.setText("Quản lý nhà xuất bản");
        nutQuanLyNhaXuatBan.setFont(new java.awt.Font("Segoe UI",0,14));
        nutQuanLyNhaXuatBan.setBackground(new java.awt.Color(25,38,68));
        nutQuanLyNhaXuatBan.setForeground(new java.awt.Color(255,255,255));
        nutQuanLyNhaXuatBan.setFocusPainted(false);
        nutQuanLyNhaXuatBan.setBorderPainted(false);
        nutQuanLyNhaXuatBan.setOpaque(true);
        nutQuanLyNhaXuatBan.setHorizontalAlignment(2);
        javax.swing.GroupLayout nenMenuLayout = new javax.swing.GroupLayout(nenMenu);
        nenMenu.setLayout(nenMenuLayout);
        nenMenuLayout.setHorizontalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(8).addComponent(nutNhom,232,232,232).addGap(40))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(240).addComponent(muiTen,32,32,32).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyDauSach,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyTheLoai,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyTacGia,236,236,236).addGap(8))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(36).addComponent(nutQuanLyNhaXuatBan,236,236,236).addGap(8)));
        nenMenuLayout.setVerticalGroup(nenMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(nutNhom,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(6).addComponent(muiTen,48,48,48).addGap(184))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(58).addComponent(nutQuanLyDauSach,39,39,39).addGap(141))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(101).addComponent(nutQuanLyTheLoai,39,39,39).addGap(98))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(144).addComponent(nutQuanLyTacGia,39,39,39).addGap(55))
            .addGroup(nenMenuLayout.createSequentialGroup().addGap(187).addComponent(nutQuanLyNhaXuatBan,39,39,39).addGap(12)));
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
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - MenuQuanLySach");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new MenuQuanLySach());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel nenMenu;
    private javax.swing.JButton nutNhom;
    private javax.swing.JLabel muiTen;
    private javax.swing.JButton nutQuanLyDauSach;
    private javax.swing.JButton nutQuanLyTheLoai;
    private javax.swing.JButton nutQuanLyTacGia;
    private javax.swing.JButton nutQuanLyNhaXuatBan;
    // End of variables declaration//GEN-END:variables
}
