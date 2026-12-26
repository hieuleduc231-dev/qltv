package giaodien;

public class ThongKeBaoCao extends javax.swing.JPanel {
    public ThongKeBaoCao() { initComponents(); }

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

        setBackground(new java.awt.Color(244, 246, 250));

        tieuDe.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        tieuDe.setForeground(new java.awt.Color(24, 35, 60));
        tieuDe.setText("Thống kê và báo cáo");

        theThongKe1.setBackground(new java.awt.Color(255, 255, 255));

        nenBieuTuong1.setBackground(new java.awt.Color(225, 235, 255));

        bieuTuong1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        bieuTuong1.setForeground(new java.awt.Color(24, 35, 60));
        bieuTuong1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bieuTuong1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_xanh.png"))); // NOI18N

        javax.swing.GroupLayout nenBieuTuong1Layout = new javax.swing.GroupLayout(nenBieuTuong1);
        nenBieuTuong1.setLayout(nenBieuTuong1Layout);
        nenBieuTuong1Layout.setHorizontalGroup(
            nenBieuTuong1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        nenBieuTuong1Layout.setVerticalGroup(
            nenBieuTuong1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        tenThongKe1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe1.setForeground(new java.awt.Color(100, 116, 139));
        tenThongKe1.setText("Tổng đầu sách");

        soThongKe1.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe1.setForeground(new java.awt.Color(24, 35, 60));
        soThongKe1.setText("—");

        javax.swing.GroupLayout theThongKe1Layout = new javax.swing.GroupLayout(theThongKe1);
        theThongKe1.setLayout(theThongKe1Layout);
        theThongKe1Layout.setHorizontalGroup(
            theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe1Layout.createSequentialGroup()
                .addGroup(theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nenBieuTuong1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(tenThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(soThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );
        theThongKe1Layout.setVerticalGroup(
            theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe1Layout.createSequentialGroup()
                .addGroup(theThongKe1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(nenBieuTuong1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(tenThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(soThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11))
        );

        theThongKe2.setBackground(new java.awt.Color(255, 255, 255));

        nenBieuTuong2.setBackground(new java.awt.Color(238, 232, 255));

        bieuTuong2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        bieuTuong2.setForeground(new java.awt.Color(24, 35, 60));
        bieuTuong2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bieuTuong2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/muontra_tim.png"))); // NOI18N

        javax.swing.GroupLayout nenBieuTuong2Layout = new javax.swing.GroupLayout(nenBieuTuong2);
        nenBieuTuong2.setLayout(nenBieuTuong2Layout);
        nenBieuTuong2Layout.setHorizontalGroup(
            nenBieuTuong2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        nenBieuTuong2Layout.setVerticalGroup(
            nenBieuTuong2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        tenThongKe2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe2.setForeground(new java.awt.Color(100, 116, 139));
        tenThongKe2.setText("Lượt mượn");

        soThongKe2.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe2.setForeground(new java.awt.Color(24, 35, 60));
        soThongKe2.setText("—");

        javax.swing.GroupLayout theThongKe2Layout = new javax.swing.GroupLayout(theThongKe2);
        theThongKe2.setLayout(theThongKe2Layout);
        theThongKe2Layout.setHorizontalGroup(
            theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe2Layout.createSequentialGroup()
                .addGroup(theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nenBieuTuong2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(tenThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(soThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );
        theThongKe2Layout.setVerticalGroup(
            theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe2Layout.createSequentialGroup()
                .addGroup(theThongKe2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(nenBieuTuong2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(tenThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(soThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11))
        );

        theThongKe3.setBackground(new java.awt.Color(255, 255, 255));

        nenBieuTuong3.setBackground(new java.awt.Color(221, 245, 233));

        bieuTuong3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        bieuTuong3.setForeground(new java.awt.Color(24, 35, 60));
        bieuTuong3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bieuTuong3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_luc.png"))); // NOI18N

        javax.swing.GroupLayout nenBieuTuong3Layout = new javax.swing.GroupLayout(nenBieuTuong3);
        nenBieuTuong3.setLayout(nenBieuTuong3Layout);
        nenBieuTuong3Layout.setHorizontalGroup(
            nenBieuTuong3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        nenBieuTuong3Layout.setVerticalGroup(
            nenBieuTuong3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        tenThongKe3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe3.setForeground(new java.awt.Color(100, 116, 139));
        tenThongKe3.setText("Độc giả");

        soThongKe3.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe3.setForeground(new java.awt.Color(24, 35, 60));
        soThongKe3.setText("—");

        javax.swing.GroupLayout theThongKe3Layout = new javax.swing.GroupLayout(theThongKe3);
        theThongKe3.setLayout(theThongKe3Layout);
        theThongKe3Layout.setHorizontalGroup(
            theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe3Layout.createSequentialGroup()
                .addGroup(theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nenBieuTuong3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(tenThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(soThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );
        theThongKe3Layout.setVerticalGroup(
            theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe3Layout.createSequentialGroup()
                .addGroup(theThongKe3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(nenBieuTuong3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(tenThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe3Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(soThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11))
        );

        theThongKe4.setBackground(new java.awt.Color(255, 255, 255));

        nenBieuTuong4.setBackground(new java.awt.Color(254, 229, 230));

        bieuTuong4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        bieuTuong4.setForeground(new java.awt.Color(24, 35, 60));
        bieuTuong4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bieuTuong4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/canhbao_do.png"))); // NOI18N

        javax.swing.GroupLayout nenBieuTuong4Layout = new javax.swing.GroupLayout(nenBieuTuong4);
        nenBieuTuong4.setLayout(nenBieuTuong4Layout);
        nenBieuTuong4Layout.setHorizontalGroup(
            nenBieuTuong4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        nenBieuTuong4Layout.setVerticalGroup(
            nenBieuTuong4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bieuTuong4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        tenThongKe4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe4.setForeground(new java.awt.Color(100, 116, 139));
        tenThongKe4.setText("Quá hạn");

        soThongKe4.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe4.setForeground(new java.awt.Color(24, 35, 60));
        soThongKe4.setText("—");

        javax.swing.GroupLayout theThongKe4Layout = new javax.swing.GroupLayout(theThongKe4);
        theThongKe4.setLayout(theThongKe4Layout);
        theThongKe4Layout.setHorizontalGroup(
            theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe4Layout.createSequentialGroup()
                .addGroup(theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nenBieuTuong4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(tenThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(soThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );
        theThongKe4Layout.setVerticalGroup(
            theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(theThongKe4Layout.createSequentialGroup()
                .addGroup(theThongKe4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(nenBieuTuong4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(tenThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(theThongKe4Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(soThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11))
        );

        khungDuLieu.setBackground(new java.awt.Color(255, 255, 255));

        nhanTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanTimKiem.setForeground(new java.awt.Color(100, 116, 139));
        nhanTimKiem.setText("Mã / loại báo cáo");

        nhanBoLoc.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanBoLoc.setForeground(new java.awt.Color(100, 116, 139));
        nhanBoLoc.setText("Loại báo cáo / thời gian");

        oTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        oTimKiem.setForeground(new java.awt.Color(24, 35, 60));

        nutTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTimKiem.setForeground(new java.awt.Color(24, 35, 60));
        nutTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/timkiem_den.png"))); // NOI18N
        nutTimKiem.setToolTipText("Tìm kiếm");
        nutTimKiem.setFocusPainted(false);
        nutTimKiem.setOpaque(true);

        chonBoLoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        chonBoLoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));

        nutThem.setBackground(new java.awt.Color(20, 85, 233));
        nutThem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutThem.setForeground(new java.awt.Color(255, 255, 255));
        nutThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/them_trang.png"))); // NOI18N
        nutThem.setText("Lập báo cáo");
        nutThem.setBorderPainted(false);
        nutThem.setFocusPainted(false);
        nutThem.setIconTextGap(7);
        nutThem.setOpaque(true);

        nutSua.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutSua.setForeground(new java.awt.Color(24, 35, 60));
        nutSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sua_den.png"))); // NOI18N
        nutSua.setText("Sửa");
        nutSua.setFocusPainted(false);
        nutSua.setIconTextGap(5);
        nutSua.setOpaque(true);

        nutXoa.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutXoa.setForeground(new java.awt.Color(185, 28, 28));
        nutXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xoa_do.png"))); // NOI18N
        nutXoa.setText("Xóa");
        nutXoa.setFocusPainted(false);
        nutXoa.setIconTextGap(5);
        nutXoa.setOpaque(true);
        nutXoa.addActionListener(this::nutXoaActionPerformed);

        keBang.setBackground(new java.awt.Color(220, 227, 238));
        keBang.setForeground(new java.awt.Color(24, 35, 60));
        keBang.setOpaque(true);

        bangDuLieu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã báo cáo", "Loại báo cáo", "Từ ngày", "Đến ngày", "Tổng số", "Ghi chú"
            }
        ));
        bangDuLieu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        bangDuLieu.setRowHeight(38);
        bangDuLieu.setFillsViewportHeight(true);
        bangDuLieu.setForeground(new java.awt.Color(24, 35, 60));
        bangDuLieu.setGridColor(new java.awt.Color(220, 227, 238));
        bangDuLieu.setShowGrid(true);
        bangDuLieu.setSelectionBackground(new java.awt.Color(220, 233, 255));
        bangDuLieu.setSelectionForeground(new java.awt.Color(24, 35, 60));
        cuonbangDuLieu.setViewportView(bangDuLieu);

        thongTinTrang.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        thongTinTrang.setForeground(new java.awt.Color(100, 116, 139));
        thongTinTrang.setText("Chưa có dữ liệu");

        nutTrangTruoc.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangTruoc.setForeground(new java.awt.Color(24, 35, 60));
        nutTrangTruoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/trai_den.png"))); // NOI18N
        nutTrangTruoc.setToolTipText("Trang trước");
        nutTrangTruoc.setFocusPainted(false);
        nutTrangTruoc.setOpaque(true);

        nutTrangMot.setBackground(new java.awt.Color(20, 85, 233));
        nutTrangMot.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangMot.setForeground(new java.awt.Color(255, 255, 255));
        nutTrangMot.setText("1");
        nutTrangMot.setBorderPainted(false);
        nutTrangMot.setFocusPainted(false);
        nutTrangMot.setOpaque(true);

        nutTrangSau.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangSau.setForeground(new java.awt.Color(24, 35, 60));
        nutTrangSau.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_den.png"))); // NOI18N
        nutTrangSau.setToolTipText("Trang sau");
        nutTrangSau.setFocusPainted(false);
        nutTrangSau.setOpaque(true);

        javax.swing.GroupLayout khungDuLieuLayout = new javax.swing.GroupLayout(khungDuLieu);
        khungDuLieu.setLayout(khungDuLieuLayout);
        khungDuLieuLayout.setHorizontalGroup(
            khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khungDuLieuLayout.createSequentialGroup()
                .addGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(nhanTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(nhanBoLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(oTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(305, 305, 305)
                        .addComponent(nutTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(chonBoLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(644, 644, 644)
                        .addComponent(nutThem, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(799, 799, 799)
                        .addComponent(nutSua, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(901, 901, 901)
                        .addComponent(nutXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(keBang, javax.swing.GroupLayout.PREFERRED_SIZE, 968, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(cuonbangDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, 968, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(thongTinTrang, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(833, 833, 833)
                        .addComponent(nutTrangTruoc, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(884, 884, 884)
                        .addComponent(nutTrangMot, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(933, 933, 933)
                        .addComponent(nutTrangSau, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(19, 19, 19))
        );
        khungDuLieuLayout.setVerticalGroup(
            khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khungDuLieuLayout.createSequentialGroup()
                .addGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nhanTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nhanBoLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(oTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(chonBoLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutThem, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutSua, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addComponent(keBang, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(cuonbangDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(423, 423, 423)
                        .addComponent(thongTinTrang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(423, 423, 423)
                        .addComponent(nutTrangTruoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(423, 423, 423)
                        .addComponent(nutTrangMot, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(423, 423, 423)
                        .addComponent(nutTrangSau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(37, 37, 37))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 1006, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(theThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(theThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(542, 542, 542)
                        .addComponent(theThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(801, 801, 801)
                        .addComponent(theThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void nutXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nutXoaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nutXoaActionPerformed

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - ThongKeBaoCao");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new ThongKeBaoCao());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bangDuLieu;
    private javax.swing.JLabel bieuTuong1;
    private javax.swing.JLabel bieuTuong2;
    private javax.swing.JLabel bieuTuong3;
    private javax.swing.JLabel bieuTuong4;
    private javax.swing.JComboBox<String> chonBoLoc;
    private javax.swing.JScrollPane cuonbangDuLieu;
    private javax.swing.JLabel keBang;
    private javax.swing.JPanel khungDuLieu;
    private javax.swing.JPanel nenBieuTuong1;
    private javax.swing.JPanel nenBieuTuong2;
    private javax.swing.JPanel nenBieuTuong3;
    private javax.swing.JPanel nenBieuTuong4;
    private javax.swing.JLabel nhanBoLoc;
    private javax.swing.JLabel nhanTimKiem;
    private javax.swing.JButton nutSua;
    private javax.swing.JButton nutThem;
    private javax.swing.JButton nutTimKiem;
    private javax.swing.JButton nutTrangMot;
    private javax.swing.JButton nutTrangSau;
    private javax.swing.JButton nutTrangTruoc;
    private javax.swing.JButton nutXoa;
    private javax.swing.JTextField oTimKiem;
    private javax.swing.JLabel soThongKe1;
    private javax.swing.JLabel soThongKe2;
    private javax.swing.JLabel soThongKe3;
    private javax.swing.JLabel soThongKe4;
    private javax.swing.JLabel tenThongKe1;
    private javax.swing.JLabel tenThongKe2;
    private javax.swing.JLabel tenThongKe3;
    private javax.swing.JLabel tenThongKe4;
    private javax.swing.JPanel theThongKe1;
    private javax.swing.JPanel theThongKe2;
    private javax.swing.JPanel theThongKe3;
    private javax.swing.JPanel theThongKe4;
    private javax.swing.JLabel thongTinTrang;
    private javax.swing.JLabel tieuDe;
    // End of variables declaration//GEN-END:variables
}
