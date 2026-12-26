package giaodien;

public class QuanLyDauSach extends javax.swing.JPanel {
    public QuanLyDauSach() { initComponents(); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tieuDe = new javax.swing.JLabel();
        theThongKe1 = new javax.swing.JPanel();
        nenBieuTuong1 = new javax.swing.JPanel();
        bieuTuong1 = new javax.swing.JLabel();
        tenThongKe1 = new javax.swing.JLabel();
        soThongKe1 = new javax.swing.JLabel();
        theThongKe2 = new javax.swing.JPanel();
        nenBieuTuong2 = new javax.swing.JPanel();
        bieuTuong2 = new javax.swing.JLabel();
        tenThongKe2 = new javax.swing.JLabel();
        soThongKe2 = new javax.swing.JLabel();
        theThongKe3 = new javax.swing.JPanel();
        nenBieuTuong3 = new javax.swing.JPanel();
        bieuTuong3 = new javax.swing.JLabel();
        tenThongKe3 = new javax.swing.JLabel();
        soThongKe3 = new javax.swing.JLabel();
        theThongKe4 = new javax.swing.JPanel();
        nenBieuTuong4 = new javax.swing.JPanel();
        bieuTuong4 = new javax.swing.JLabel();
        tenThongKe4 = new javax.swing.JLabel();
        soThongKe4 = new javax.swing.JLabel();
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
        tieuDe.setText("Quản lý đầu sách");
        tieuDe.setFont(new java.awt.Font("Segoe UI",1,28));
        tieuDe.setForeground(new java.awt.Color(24,35,60));
        theThongKe1.setBackground(new java.awt.Color(255,255,255));
        nenBieuTuong1.setBackground(new java.awt.Color(225,235,255));
        bieuTuong1.setText("");
        bieuTuong1.setFont(new java.awt.Font("Segoe UI",0,16));
        bieuTuong1.setForeground(new java.awt.Color(24,35,60));
        bieuTuong1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_xanh.png")));
        bieuTuong1.setHorizontalAlignment(0);
        tenThongKe1.setText("Tổng đầu sách");
        tenThongKe1.setFont(new java.awt.Font("Segoe UI",0,14));
        tenThongKe1.setForeground(new java.awt.Color(100,116,139));
        soThongKe1.setText("—");
        soThongKe1.setFont(new java.awt.Font("Segoe UI",1,28));
        soThongKe1.setForeground(new java.awt.Color(24,35,60));
        theThongKe2.setBackground(new java.awt.Color(255,255,255));
        nenBieuTuong2.setBackground(new java.awt.Color(238,232,255));
        bieuTuong2.setText("");
        bieuTuong2.setFont(new java.awt.Font("Segoe UI",0,16));
        bieuTuong2.setForeground(new java.awt.Color(24,35,60));
        bieuTuong2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/muontra_tim.png")));
        bieuTuong2.setHorizontalAlignment(0);
        tenThongKe2.setText("Đang cho mượn");
        tenThongKe2.setFont(new java.awt.Font("Segoe UI",0,14));
        tenThongKe2.setForeground(new java.awt.Color(100,116,139));
        soThongKe2.setText("—");
        soThongKe2.setFont(new java.awt.Font("Segoe UI",1,28));
        soThongKe2.setForeground(new java.awt.Color(24,35,60));
        theThongKe3.setBackground(new java.awt.Color(255,255,255));
        nenBieuTuong3.setBackground(new java.awt.Color(221,245,233));
        bieuTuong3.setText("");
        bieuTuong3.setFont(new java.awt.Font("Segoe UI",0,16));
        bieuTuong3.setForeground(new java.awt.Color(24,35,60));
        bieuTuong3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/kiem_luc.png")));
        bieuTuong3.setHorizontalAlignment(0);
        tenThongKe3.setText("Có sẵn");
        tenThongKe3.setFont(new java.awt.Font("Segoe UI",0,14));
        tenThongKe3.setForeground(new java.awt.Color(100,116,139));
        soThongKe3.setText("—");
        soThongKe3.setFont(new java.awt.Font("Segoe UI",1,28));
        soThongKe3.setForeground(new java.awt.Color(24,35,60));
        theThongKe4.setBackground(new java.awt.Color(255,255,255));
        nenBieuTuong4.setBackground(new java.awt.Color(254,229,230));
        bieuTuong4.setText("");
        bieuTuong4.setFont(new java.awt.Font("Segoe UI",0,16));
        bieuTuong4.setForeground(new java.awt.Color(24,35,60));
        bieuTuong4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/canhbao_do.png")));
        bieuTuong4.setHorizontalAlignment(0);
        tenThongKe4.setText("Quá hạn");
        tenThongKe4.setFont(new java.awt.Font("Segoe UI",0,14));
        tenThongKe4.setForeground(new java.awt.Color(100,116,139));
        soThongKe4.setText("—");
        soThongKe4.setFont(new java.awt.Font("Segoe UI",1,28));
        soThongKe4.setForeground(new java.awt.Color(24,35,60));
        khungDuLieu.setBackground(new java.awt.Color(255,255,255));
        nhanTimKiem.setText("Tìm kiếm");
        nhanTimKiem.setFont(new java.awt.Font("Segoe UI",1,13));
        nhanTimKiem.setForeground(new java.awt.Color(100,116,139));
        nhanBoLoc.setText("Thể loại");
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
        chonBoLoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Tất cả thể loại"}));
        chonBoLoc.setFont(new java.awt.Font("Segoe UI",0,14));
        chonBoLoc.setBackground(new java.awt.Color(255,255,255));
        nutThem.setText("Thêm sách");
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
        bangDuLieu.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},new String[]{"Mã sách","Tên sách","Tác giả","Thể loại","Số lượng","Có sẵn","Trạng thái"}));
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
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(12).addComponent(nhanTimKiem,23,23,23).addGap(455))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(12).addComponent(nhanBoLoc,23,23,23).addGap(455))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(oTimKiem,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutTimKiem,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(chonBoLoc,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutThem,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutSua,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(39).addComponent(nutXoa,40,40,40).addGap(411))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(96).addComponent(keBang,1,1,1).addGap(393))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(108).addComponent(cuonbangDuLieu,308,308,308).addGap(74))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(423).addComponent(thongTinTrang,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(423).addComponent(nutTrangTruoc,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(423).addComponent(nutTrangMot,30,30,30).addGap(37))
            .addGroup(khungDuLieuLayout.createSequentialGroup().addGap(423).addComponent(nutTrangSau,30,30,30).addGap(37)));
        javax.swing.GroupLayout nenBieuTuong4Layout = new javax.swing.GroupLayout(nenBieuTuong4);
        nenBieuTuong4.setLayout(nenBieuTuong4Layout);
        nenBieuTuong4Layout.setHorizontalGroup(nenBieuTuong4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong4Layout.createSequentialGroup().addComponent(bieuTuong4,50,50,50)));
        nenBieuTuong4Layout.setVerticalGroup(nenBieuTuong4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong4Layout.createSequentialGroup().addComponent(bieuTuong4,53,53,53)));
        javax.swing.GroupLayout theThongKe4Layout = new javax.swing.GroupLayout(theThongKe4);
        theThongKe4.setLayout(theThongKe4Layout);
        theThongKe4Layout.setHorizontalGroup(theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(12).addComponent(nenBieuTuong4,50,50,50).addGap(183))
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(73).addComponent(tenThongKe4,160,160,160).addGap(12))
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(73).addComponent(soThongKe4,160,160,160).addGap(12)));
        theThongKe4Layout.setVerticalGroup(theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(18).addComponent(nenBieuTuong4,53,53,53).addGap(18))
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(10).addComponent(tenThongKe4,30,30,30).addGap(49))
            .addGroup(theThongKe4Layout.createSequentialGroup().addGap(40).addComponent(soThongKe4,38,38,38).addGap(11)));
        javax.swing.GroupLayout nenBieuTuong3Layout = new javax.swing.GroupLayout(nenBieuTuong3);
        nenBieuTuong3.setLayout(nenBieuTuong3Layout);
        nenBieuTuong3Layout.setHorizontalGroup(nenBieuTuong3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong3Layout.createSequentialGroup().addComponent(bieuTuong3,50,50,50)));
        nenBieuTuong3Layout.setVerticalGroup(nenBieuTuong3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong3Layout.createSequentialGroup().addComponent(bieuTuong3,53,53,53)));
        javax.swing.GroupLayout theThongKe3Layout = new javax.swing.GroupLayout(theThongKe3);
        theThongKe3.setLayout(theThongKe3Layout);
        theThongKe3Layout.setHorizontalGroup(theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(12).addComponent(nenBieuTuong3,50,50,50).addGap(183))
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(73).addComponent(tenThongKe3,160,160,160).addGap(12))
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(73).addComponent(soThongKe3,160,160,160).addGap(12)));
        theThongKe3Layout.setVerticalGroup(theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(18).addComponent(nenBieuTuong3,53,53,53).addGap(18))
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(10).addComponent(tenThongKe3,30,30,30).addGap(49))
            .addGroup(theThongKe3Layout.createSequentialGroup().addGap(40).addComponent(soThongKe3,38,38,38).addGap(11)));
        javax.swing.GroupLayout nenBieuTuong2Layout = new javax.swing.GroupLayout(nenBieuTuong2);
        nenBieuTuong2.setLayout(nenBieuTuong2Layout);
        nenBieuTuong2Layout.setHorizontalGroup(nenBieuTuong2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong2Layout.createSequentialGroup().addComponent(bieuTuong2,50,50,50)));
        nenBieuTuong2Layout.setVerticalGroup(nenBieuTuong2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong2Layout.createSequentialGroup().addComponent(bieuTuong2,53,53,53)));
        javax.swing.GroupLayout theThongKe2Layout = new javax.swing.GroupLayout(theThongKe2);
        theThongKe2.setLayout(theThongKe2Layout);
        theThongKe2Layout.setHorizontalGroup(theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(12).addComponent(nenBieuTuong2,50,50,50).addGap(183))
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(73).addComponent(tenThongKe2,160,160,160).addGap(12))
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(73).addComponent(soThongKe2,160,160,160).addGap(12)));
        theThongKe2Layout.setVerticalGroup(theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(18).addComponent(nenBieuTuong2,53,53,53).addGap(18))
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(10).addComponent(tenThongKe2,30,30,30).addGap(49))
            .addGroup(theThongKe2Layout.createSequentialGroup().addGap(40).addComponent(soThongKe2,38,38,38).addGap(11)));
        javax.swing.GroupLayout nenBieuTuong1Layout = new javax.swing.GroupLayout(nenBieuTuong1);
        nenBieuTuong1.setLayout(nenBieuTuong1Layout);
        nenBieuTuong1Layout.setHorizontalGroup(nenBieuTuong1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong1Layout.createSequentialGroup().addComponent(bieuTuong1,50,50,50)));
        nenBieuTuong1Layout.setVerticalGroup(nenBieuTuong1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nenBieuTuong1Layout.createSequentialGroup().addComponent(bieuTuong1,53,53,53)));
        javax.swing.GroupLayout theThongKe1Layout = new javax.swing.GroupLayout(theThongKe1);
        theThongKe1.setLayout(theThongKe1Layout);
        theThongKe1Layout.setHorizontalGroup(theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(12).addComponent(nenBieuTuong1,50,50,50).addGap(183))
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(73).addComponent(tenThongKe1,160,160,160).addGap(12))
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(73).addComponent(soThongKe1,160,160,160).addGap(12)));
        theThongKe1Layout.setVerticalGroup(theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(18).addComponent(nenBieuTuong1,53,53,53).addGap(18))
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(10).addComponent(tenThongKe1,30,30,30).addGap(49))
            .addGroup(theThongKe1Layout.createSequentialGroup().addGap(40).addComponent(soThongKe1,38,38,38).addGap(11)));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(tieuDe,1006,1006,1006).addGap(34))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(theThongKe1,245,245,245).addGap(795))
            .addGroup(layout.createSequentialGroup().addGap(283).addComponent(theThongKe2,245,245,245).addGap(536))
            .addGroup(layout.createSequentialGroup().addGap(542).addComponent(theThongKe3,245,245,245).addGap(277))
            .addGroup(layout.createSequentialGroup().addGap(801).addComponent(theThongKe4,245,245,245).addGap(18))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(khungDuLieu,1006,1006,1006).addGap(34)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(14).addComponent(tieuDe,47,47,47).addGap(659))
            .addGroup(layout.createSequentialGroup().addGap(83).addComponent(theThongKe1,89,89,89).addGap(548))
            .addGroup(layout.createSequentialGroup().addGap(83).addComponent(theThongKe2,89,89,89).addGap(548))
            .addGroup(layout.createSequentialGroup().addGap(83).addComponent(theThongKe3,89,89,89).addGap(548))
            .addGroup(layout.createSequentialGroup().addGap(83).addComponent(theThongKe4,89,89,89).addGap(548))
            .addGroup(layout.createSequentialGroup().addGap(190).addComponent(khungDuLieu,490,490,490).addGap(40)));
    }// </editor-fold>//GEN-END:initComponents

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - QuanLyDauSach");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new QuanLyDauSach());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel tieuDe;
    private javax.swing.JPanel theThongKe1;
    private javax.swing.JPanel nenBieuTuong1;
    private javax.swing.JLabel bieuTuong1;
    private javax.swing.JLabel tenThongKe1;
    private javax.swing.JLabel soThongKe1;
    private javax.swing.JPanel theThongKe2;
    private javax.swing.JPanel nenBieuTuong2;
    private javax.swing.JLabel bieuTuong2;
    private javax.swing.JLabel tenThongKe2;
    private javax.swing.JLabel soThongKe2;
    private javax.swing.JPanel theThongKe3;
    private javax.swing.JPanel nenBieuTuong3;
    private javax.swing.JLabel bieuTuong3;
    private javax.swing.JLabel tenThongKe3;
    private javax.swing.JLabel soThongKe3;
    private javax.swing.JPanel theThongKe4;
    private javax.swing.JPanel nenBieuTuong4;
    private javax.swing.JLabel bieuTuong4;
    private javax.swing.JLabel tenThongKe4;
    private javax.swing.JLabel soThongKe4;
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
