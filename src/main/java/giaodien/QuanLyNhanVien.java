package giaodien;

public class QuanLyNhanVien extends javax.swing.JPanel {
    public QuanLyNhanVien() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tieuDe = new javax.swing.JLabel();
        khungDuLieu = new javax.swing.JPanel();
        nhanTimKiem = new javax.swing.JLabel();
        nhanBoLoc = new javax.swing.JLabel();
        oTimKiem = new javax.swing.JTextField();
        nutTimKiem = new javax.swing.JButton();
        chonBoLoc = new javax.swing.JComboBox<>();
        nutThem = new javax.swing.JButton();
        nutSua = new javax.swing.JButton();
        nutXoa = new javax.swing.JButton();
        keBang = new javax.swing.JLabel();
        cuonbangDuLieu = new javax.swing.JScrollPane();
        bangDuLieu = new javax.swing.JTable();
        thongTinTrang = new javax.swing.JLabel();
        nutTrangTruoc = new javax.swing.JButton();
        nutTrangMot = new javax.swing.JButton();
        nutTrangSau = new javax.swing.JButton();
        setBackground(new java.awt.Color(244,246,250));
        tieuDe.setText("Quản lý nhân viên");
        tieuDe.setFont(new java.awt.Font("Segoe UI",1,28));
        tieuDe.setForeground(new java.awt.Color(24,35,60));
        khungDuLieu.setBackground(new java.awt.Color(255,255,255));
        nhanTimKiem.setText("Tìm kiếm");
        nhanTimKiem.setFont(new java.awt.Font("Segoe UI",1,13));
        nhanTimKiem.setForeground(new java.awt.Color(100,116,139));
        nhanBoLoc.setText("Bộ lọc");
        nhanBoLoc.setFont(new java.awt.Font("Segoe UI",1,13));
        nhanBoLoc.setForeground(new java.awt.Color(100,116,139));
        oTimKiem.setText("");
        oTimKiem.setFont(new java.awt.Font("Segoe UI",0,15));
        oTimKiem.setBackground(new java.awt.Color(255,255,255));
        oTimKiem.setForeground(new java.awt.Color(24,35,60));
        nutTimKiem.setText("");
        nutTimKiem.setFont(new java.awt.Font("Segoe UI",1,15));
        nutTimKiem.setBackground(new java.awt.Color(255,255,255));
        nutTimKiem.setForeground(new java.awt.Color(24,35,60));
        nutTimKiem.setFocusPainted(false);
        nutTimKiem.setBorderPainted(true);
        nutTimKiem.setOpaque(true);
        nutTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/timkiem_den.png")));
        nutTimKiem.setToolTipText("Tìm kiếm");
        chonBoLoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Tất cả"}));
        chonBoLoc.setFont(new java.awt.Font("Segoe UI",0,14));
        chonBoLoc.setBackground(new java.awt.Color(255,255,255));
        nutThem.setText("Thêm");
        nutThem.setFont(new java.awt.Font("Segoe UI",1,15));
        nutThem.setBackground(new java.awt.Color(20,85,233));
        nutThem.setForeground(new java.awt.Color(255,255,255));
        nutThem.setFocusPainted(false);
        nutThem.setBorderPainted(false);
        nutThem.setOpaque(true);
        nutThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/them_trang.png")));
        nutThem.setIconTextGap(7);
        nutSua.setText("Sửa");
        nutSua.setFont(new java.awt.Font("Segoe UI",1,15));
        nutSua.setBackground(new java.awt.Color(255,255,255));
        nutSua.setForeground(new java.awt.Color(24,35,60));
        nutSua.setFocusPainted(false);
        nutSua.setBorderPainted(true);
        nutSua.setOpaque(true);
        nutSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sua_den.png")));
        nutSua.setIconTextGap(5);
        nutXoa.setText("Xóa");
        nutXoa.setFont(new java.awt.Font("Segoe UI",1,15));
        nutXoa.setBackground(new java.awt.Color(255,255,255));
        nutXoa.setForeground(new java.awt.Color(185,28,28));
        nutXoa.setFocusPainted(false);
        nutXoa.setBorderPainted(true);
        nutXoa.setOpaque(true);
        nutXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xoa_do.png")));
        nutXoa.setIconTextGap(5);
        keBang.setText("");
        keBang.setFont(new java.awt.Font("Segoe UI",0,12));
        keBang.setForeground(new java.awt.Color(24,35,60));
        keBang.setOpaque(true);
        keBang.setBackground(new java.awt.Color(220,227,238));
        cuonbangDuLieu.setViewportView(bangDuLieu);
        bangDuLieu.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"Mã nhân viên","Họ và tên","Điện thoại","Email","Chức vụ","Trạng thái"}));
        bangDuLieu.setFont(new java.awt.Font("Segoe UI",0,14));
        bangDuLieu.setRowHeight(38);
        bangDuLieu.setFillsViewportHeight(true);
        bangDuLieu.setBackground(new java.awt.Color(255,255,255));
        bangDuLieu.setForeground(new java.awt.Color(24,35,60));
        bangDuLieu.setGridColor(new java.awt.Color(220,227,238));
        bangDuLieu.setShowGrid(true);
        bangDuLieu.setSelectionBackground(new java.awt.Color(220,233,255));
        bangDuLieu.setSelectionForeground(new java.awt.Color(24,35,60));
        thongTinTrang.setText("Chưa có dữ liệu");
        thongTinTrang.setFont(new java.awt.Font("Segoe UI",0,13));
        thongTinTrang.setForeground(new java.awt.Color(100,116,139));
        nutTrangTruoc.setText("");
        nutTrangTruoc.setFont(new java.awt.Font("Segoe UI",1,15));
        nutTrangTruoc.setBackground(new java.awt.Color(255,255,255));
        nutTrangTruoc.setForeground(new java.awt.Color(24,35,60));
        nutTrangTruoc.setFocusPainted(false);
        nutTrangTruoc.setBorderPainted(true);
        nutTrangTruoc.setOpaque(true);
        nutTrangTruoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/trai_den.png")));
        nutTrangTruoc.setToolTipText("Trang trước");
        nutTrangMot.setText("1");
        nutTrangMot.setFont(new java.awt.Font("Segoe UI",1,15));
        nutTrangMot.setBackground(new java.awt.Color(20,85,233));
        nutTrangMot.setForeground(new java.awt.Color(255,255,255));
        nutTrangMot.setFocusPainted(false);
        nutTrangMot.setBorderPainted(false);
        nutTrangMot.setOpaque(true);
        nutTrangSau.setText("");
        nutTrangSau.setFont(new java.awt.Font("Segoe UI",1,15));
        nutTrangSau.setBackground(new java.awt.Color(255,255,255));
        nutTrangSau.setForeground(new java.awt.Color(24,35,60));
        nutTrangSau.setFocusPainted(false);
        nutTrangSau.setBorderPainted(true);
        nutTrangSau.setOpaque(true);
        nutTrangSau.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_den.png")));
        nutTrangSau.setToolTipText("Trang sau");
        javax.swing.GroupLayout khungDuLieuLayout = new javax.swing.GroupLayout(khungDuLieu);
        khungDuLieu.setLayout(khungDuLieuLayout);
        khungDuLieuLayout.setHorizontalGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(19).addComponent(nhanTimKiem,270,270,270).addGap(717))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(355).addComponent(nhanBoLoc,215,215,215).addGap(436))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(19).addComponent(oTimKiem,280,280,280).addGap(707))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(305).addComponent(nutTimKiem,40,40,40).addGap(661))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(355).addComponent(chonBoLoc,235,235,235).addGap(416))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(644).addComponent(nutThem,145,145,145).addGap(217))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(799).addComponent(nutSua,92,92,92).addGap(115))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(901).addComponent(nutXoa,86,86,86).addGap(19))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(19).addComponent(keBang,968,968,968).addGap(19))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(19).addComponent(cuonbangDuLieu,968,968,968).addGap(19))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(19).addComponent(thongTinTrang,420,420,420).addGap(567))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(833).addComponent(nutTrangTruoc,45,45,45).addGap(128))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(884).addComponent(nutTrangMot,43,43,43).addGap(79))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(933).addComponent(nutTrangSau,45,45,45).addGap(28)));
        khungDuLieuLayout.setVerticalGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(12).addComponent(nhanTimKiem,23,23,23).addGap(565))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(12).addComponent(nhanBoLoc,23,23,23).addGap(565))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(oTimKiem,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutTimKiem,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(chonBoLoc,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutThem,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutSua,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutXoa,40,40,40).addGap(521))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(96).addComponent(keBang,1,1,1).addGap(503))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(108).addComponent(cuonbangDuLieu,418,418,418).addGap(74))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(533).addComponent(thongTinTrang,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(533).addComponent(nutTrangTruoc,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(533).addComponent(nutTrangMot,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(533).addComponent(nutTrangSau,30,30,30).addGap(37)));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(tieuDe,1006,1006,1006).addGap(34))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(khungDuLieu,1006,1006,1006).addGap(34)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(14).addComponent(tieuDe,47,47,47).addGap(659))
            .addGroup(layout.createSequentialGroup().addGap(80).addComponent(khungDuLieu,600,600,600).addGap(40)));
    }// </editor-fold>//GEN-END:initComponents

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - QuanLyNhanVien");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new QuanLyNhanVien());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel tieuDe;
    private javax.swing.JPanel khungDuLieu;
    private javax.swing.JLabel nhanTimKiem;
    private javax.swing.JLabel nhanBoLoc;
    private javax.swing.JTextField oTimKiem;
    private javax.swing.JButton nutTimKiem;
    private javax.swing.JComboBox<String> chonBoLoc;
    private javax.swing.JButton nutThem;
    private javax.swing.JButton nutSua;
    private javax.swing.JButton nutXoa;
    private javax.swing.JLabel keBang;
    private javax.swing.JScrollPane cuonbangDuLieu;
    private javax.swing.JTable bangDuLieu;
    private javax.swing.JLabel thongTinTrang;
    private javax.swing.JButton nutTrangTruoc;
    private javax.swing.JButton nutTrangMot;
    private javax.swing.JButton nutTrangSau;
    // End of variables declaration//GEN-END:variables
}
