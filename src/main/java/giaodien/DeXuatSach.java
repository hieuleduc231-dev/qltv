package giaodien;

public class DeXuatSach extends javax.swing.JPanel {
    public DeXuatSach() { initComponents(); }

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

        setBackground(new java.awt.Color(244, 246, 250));

        tieuDe.setText("Quản lý đề xuất sách");
        tieuDe.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        tieuDe.setForeground(new java.awt.Color(24, 35, 60));

        khungDuLieu.setBackground(new java.awt.Color(255, 255, 255));

        nhanTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanTimKiem.setForeground(new java.awt.Color(100, 116, 139));
        nhanTimKiem.setText("Tên sách / độc giả");

        nhanBoLoc.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanBoLoc.setForeground(new java.awt.Color(100, 116, 139));
        nhanBoLoc.setText("Trạng thái đề xuất");

        oTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        oTimKiem.setForeground(new java.awt.Color(24, 35, 60));

        nutTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTimKiem.setForeground(new java.awt.Color(24, 35, 60));
        nutTimKiem.setFocusPainted(false);
        nutTimKiem.setOpaque(true);
        nutTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/timkiem_den.png"))); // NOI18N
        nutTimKiem.setToolTipText("Tìm kiếm");

        chonBoLoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));
        chonBoLoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        nutThem.setBackground(new java.awt.Color(20, 85, 233));
        nutThem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutThem.setForeground(new java.awt.Color(255, 255, 255));
        nutThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/them_trang.png"))); // NOI18N
        nutThem.setText("Gửi đề xuất");
        nutThem.setBorderPainted(false);
        nutThem.setFocusPainted(false);
        nutThem.setIconTextGap(7);
        nutThem.setOpaque(true);

        nutSua.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutSua.setForeground(new java.awt.Color(24, 35, 60));
        nutSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sua_den.png"))); // NOI18N
        nutSua.setText("Duyệt");
        nutSua.setFocusPainted(false);
        nutSua.setIconTextGap(5);
        nutSua.setOpaque(true);

        nutXoa.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutXoa.setForeground(new java.awt.Color(185, 28, 28));
        nutXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xoa_do.png"))); // NOI18N
        nutXoa.setText("Bác bỏ");
        nutXoa.setFocusPainted(false);
        nutXoa.setIconTextGap(5);
        nutXoa.setOpaque(true);

        keBang.setForeground(new java.awt.Color(24, 35, 60));
        keBang.setOpaque(true);
        keBang.setBackground(new java.awt.Color(220, 227, 238));

        bangDuLieu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã đề xuất", "Độc giả", "Tên sách", "Tác giả", "Ngày đề xuất", "Trạng thái"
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

        thongTinTrang.setText("Chưa có dữ liệu");
        thongTinTrang.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        thongTinTrang.setForeground(new java.awt.Color(100, 116, 139));

        nutTrangTruoc.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangTruoc.setForeground(new java.awt.Color(24, 35, 60));
        nutTrangTruoc.setFocusPainted(false);
        nutTrangTruoc.setOpaque(true);
        nutTrangTruoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/trai_den.png"))); // NOI18N
        nutTrangTruoc.setToolTipText("Trang trước");

        nutTrangMot.setText("1");
        nutTrangMot.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangMot.setBackground(new java.awt.Color(20, 85, 233));
        nutTrangMot.setForeground(new java.awt.Color(255, 255, 255));
        nutTrangMot.setFocusPainted(false);
        nutTrangMot.setBorderPainted(false);
        nutTrangMot.setOpaque(true);

        nutTrangSau.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTrangSau.setForeground(new java.awt.Color(24, 35, 60));
        nutTrangSau.setFocusPainted(false);
        nutTrangSau.setOpaque(true);
        nutTrangSau.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_den.png"))); // NOI18N
        nutTrangSau.setToolTipText("Trang sau");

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
                        .addComponent(nutTrangSau, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                                .addComponent(nutThem, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                        .addComponent(nutSua, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nutXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                        .addGroup(khungDuLieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nutXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nutSua, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addComponent(keBang, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(cuonbangDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(533, 533, 533)
                        .addComponent(thongTinTrang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(533, 533, 533)
                        .addComponent(nutTrangTruoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(533, 533, 533)
                        .addComponent(nutTrangMot, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khungDuLieuLayout.createSequentialGroup()
                        .addGap(533, 533, 533)
                        .addComponent(nutTrangSau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(37, 37, 37))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 1006, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Chỉ mở Form để xem giao diện, không xử lý nghiệp vụ.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame cuaSo = new javax.swing.JFrame("Xem giao diện - DeXuatSach");
            cuaSo.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            cuaSo.setContentPane(new DeXuatSach());
            cuaSo.pack();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bangDuLieu;
    private javax.swing.JComboBox<String> chonBoLoc;
    private javax.swing.JScrollPane cuonbangDuLieu;
    private javax.swing.JLabel keBang;
    private javax.swing.JPanel khungDuLieu;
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
    private javax.swing.JLabel thongTinTrang;
    private javax.swing.JLabel tieuDe;
    // End of variables declaration//GEN-END:variables
}
