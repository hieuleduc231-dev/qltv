package giaodien;

public class ManHinhChinh extends javax.swing.JFrame {
    public ManHinhChinh() {
        initComponents();

        // Đây là màn hình được ứng dụng mở trực tiếp, nên nối nút tại đây.
        // Lớp SachFormXuLy dùng chung form nhập và câu SQL với màn hình sách riêng.
        nutThem.addActionListener(evt ->
                SachFormXuLy.moHopThoaiThemSach(this, bangDuLieu, thongTinTrang));
        SachFormXuLy.taiDanhSachSach(bangDuLieu, thongTinTrang);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        thanhTieuDe = new javax.swing.JPanel();
        logoThuVien = new javax.swing.JLabel();
        tenPhanMem = new javax.swing.JLabel();
        thanhMenu = new javax.swing.JPanel();
        khoiTaiKhoan = new javax.swing.JPanel();
        anhTaiKhoan = new javax.swing.JLabel();
        nhanTaiKhoan = new javax.swing.JLabel();
        nhanVaiTro = new javax.swing.JLabel();
        duongKe = new javax.swing.JLabel();
        nutTongQuan = new javax.swing.JButton();
        nutQuanLySach = new javax.swing.JButton();
        moMenuSach = new javax.swing.JLabel();
        nutQuanLyDauSach = new javax.swing.JButton();
        nutQuanLyTheLoai = new javax.swing.JButton();
        nutQuanLyTacGia = new javax.swing.JButton();
        nutQuanLyNhaXuatBan = new javax.swing.JButton();
        nutNhom2 = new javax.swing.JButton();
        moNhom2 = new javax.swing.JLabel();
        nutNhom3 = new javax.swing.JButton();
        moNhom3 = new javax.swing.JLabel();
        nutNhom4 = new javax.swing.JButton();
        moNhom4 = new javax.swing.JLabel();
        nutNhom5 = new javax.swing.JButton();
        moNhom5 = new javax.swing.JLabel();
        duongKeDuoi = new javax.swing.JLabel();
        nutDangXuat = new javax.swing.JButton();
        vungNoiDung = new javax.swing.JPanel();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("QUẢN LÝ THƯ VIỆN");

        thanhTieuDe.setBackground(new java.awt.Color(25, 38, 68));

        logoThuVien.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        logoThuVien.setForeground(new java.awt.Color(255, 255, 255));
        logoThuVien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_trang.png"))); // NOI18N
        logoThuVien.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        tenPhanMem.setText("QUẢN LÝ THƯ VIỆN");
        tenPhanMem.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        tenPhanMem.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout thanhTieuDeLayout = new javax.swing.GroupLayout(thanhTieuDe);
        thanhTieuDe.setLayout(thanhTieuDeLayout);
        thanhTieuDeLayout.setHorizontalGroup(
            thanhTieuDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(thanhTieuDeLayout.createSequentialGroup()
                .addGroup(thanhTieuDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(thanhTieuDeLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(logoThuVien, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhTieuDeLayout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(tenPhanMem, javax.swing.GroupLayout.PREFERRED_SIZE, 900, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(383, 383, 383))
        );
        thanhTieuDeLayout.setVerticalGroup(
            thanhTieuDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(logoThuVien, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(tenPhanMem, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        thanhMenu.setBackground(new java.awt.Color(25, 38, 68));

        khoiTaiKhoan.setBackground(new java.awt.Color(36, 52, 82));

        anhTaiKhoan.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        anhTaiKhoan.setForeground(new java.awt.Color(255, 255, 255));
        anhTaiKhoan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_trang.png"))); // NOI18N
        anhTaiKhoan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        nhanTaiKhoan.setText("Tài khoản");
        nhanTaiKhoan.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nhanTaiKhoan.setForeground(new java.awt.Color(255, 255, 255));

        nhanVaiTro.setForeground(new java.awt.Color(194, 208, 232));

        javax.swing.GroupLayout khoiTaiKhoanLayout = new javax.swing.GroupLayout(khoiTaiKhoan);
        khoiTaiKhoan.setLayout(khoiTaiKhoanLayout);
        khoiTaiKhoanLayout.setHorizontalGroup(
            khoiTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                .addGroup(khoiTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(anhTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(nhanTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(nhanVaiTro, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );
        khoiTaiKhoanLayout.setVerticalGroup(
            khoiTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                .addGroup(khoiTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(anhTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(nhanTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(khoiTaiKhoanLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(nhanVaiTro, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );

        duongKe.setForeground(new java.awt.Color(255, 255, 255));
        duongKe.setOpaque(true);
        duongKe.setBackground(new java.awt.Color(60, 75, 105));

        nutTongQuan.setText("Tổng quan");
        nutTongQuan.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTongQuan.setBackground(new java.awt.Color(25, 38, 68));
        nutTongQuan.setForeground(new java.awt.Color(255, 255, 255));
        nutTongQuan.setFocusPainted(false);
        nutTongQuan.setBorderPainted(false);
        nutTongQuan.setOpaque(true);
        nutTongQuan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutTongQuan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/tongquan_trang.png"))); // NOI18N
        nutTongQuan.setIconTextGap(11);

        nutQuanLySach.setText("Quản lý sách");
        nutQuanLySach.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutQuanLySach.setBackground(new java.awt.Color(20, 85, 233));
        nutQuanLySach.setForeground(new java.awt.Color(255, 255, 255));
        nutQuanLySach.setFocusPainted(false);
        nutQuanLySach.setBorderPainted(false);
        nutQuanLySach.setOpaque(true);
        nutQuanLySach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLySach.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_trang.png"))); // NOI18N
        nutQuanLySach.setIconTextGap(11);

        moMenuSach.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        moMenuSach.setForeground(new java.awt.Color(255, 255, 255));
        moMenuSach.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xuong_trang.png"))); // NOI18N
        moMenuSach.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        moMenuSach.setOpaque(true);
        moMenuSach.setBackground(new java.awt.Color(20, 85, 233));

        nutQuanLyDauSach.setBackground(new java.awt.Color(228, 238, 255));
        nutQuanLyDauSach.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        nutQuanLyDauSach.setForeground(new java.awt.Color(20, 85, 233));
        nutQuanLyDauSach.setText("Quản lý thông tin sách");
        nutQuanLyDauSach.setBorderPainted(false);
        nutQuanLyDauSach.setFocusPainted(false);
        nutQuanLyDauSach.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyDauSach.setOpaque(true);

        nutQuanLyTheLoai.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyTheLoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyTheLoai.setForeground(new java.awt.Color(220, 230, 246));
        nutQuanLyTheLoai.setText("Tra cứu sách nâng cao");
        nutQuanLyTheLoai.setBorderPainted(false);
        nutQuanLyTheLoai.setFocusPainted(false);
        nutQuanLyTheLoai.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyTheLoai.setOpaque(true);

        nutQuanLyTacGia.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyTacGia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyTacGia.setForeground(new java.awt.Color(220, 230, 246));
        nutQuanLyTacGia.setText("Đề xuất bổ sung sách");
        nutQuanLyTacGia.setBorderPainted(false);
        nutQuanLyTacGia.setFocusPainted(false);
        nutQuanLyTacGia.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyTacGia.setOpaque(true);

        nutQuanLyNhaXuatBan.setBackground(new java.awt.Color(25, 38, 68));
        nutQuanLyNhaXuatBan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nutQuanLyNhaXuatBan.setForeground(new java.awt.Color(220, 230, 246));
        nutQuanLyNhaXuatBan.setText("Thống kê sách phổ biến");
        nutQuanLyNhaXuatBan.setBorderPainted(false);
        nutQuanLyNhaXuatBan.setFocusPainted(false);
        nutQuanLyNhaXuatBan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutQuanLyNhaXuatBan.setOpaque(true);

        nutNhom2.setText("Quản lý độc giả");
        nutNhom2.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom2.setBackground(new java.awt.Color(25, 38, 68));
        nutNhom2.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom2.setFocusPainted(false);
        nutNhom2.setBorderPainted(false);
        nutNhom2.setOpaque(true);
        nutNhom2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/docgia_trang.png"))); // NOI18N
        nutNhom2.setIconTextGap(11);

        moNhom2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        moNhom2.setForeground(new java.awt.Color(255, 255, 255));
        moNhom2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_trang.png"))); // NOI18N
        moNhom2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        nutNhom3.setText("Mượn – trả sách");
        nutNhom3.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom3.setBackground(new java.awt.Color(25, 38, 68));
        nutNhom3.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom3.setFocusPainted(false);
        nutNhom3.setBorderPainted(false);
        nutNhom3.setOpaque(true);
        nutNhom3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/muontra_trang.png"))); // NOI18N
        nutNhom3.setIconTextGap(11);

        moNhom3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        moNhom3.setForeground(new java.awt.Color(255, 255, 255));
        moNhom3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_trang.png"))); // NOI18N
        moNhom3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        nutNhom4.setText("Quản lý kho");
        nutNhom4.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom4.setBackground(new java.awt.Color(25, 38, 68));
        nutNhom4.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom4.setFocusPainted(false);
        nutNhom4.setBorderPainted(false);
        nutNhom4.setOpaque(true);
        nutNhom4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/kho_trang.png"))); // NOI18N
        nutNhom4.setIconTextGap(11);

        moNhom4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        moNhom4.setForeground(new java.awt.Color(255, 255, 255));
        moNhom4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_trang.png"))); // NOI18N
        moNhom4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        nutNhom5.setText("Quản trị hệ thống");
        nutNhom5.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutNhom5.setBackground(new java.awt.Color(25, 38, 68));
        nutNhom5.setForeground(new java.awt.Color(255, 255, 255));
        nutNhom5.setFocusPainted(false);
        nutNhom5.setBorderPainted(false);
        nutNhom5.setOpaque(true);
        nutNhom5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutNhom5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/hethong_trang.png"))); // NOI18N
        nutNhom5.setIconTextGap(11);

        moNhom5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        moNhom5.setForeground(new java.awt.Color(255, 255, 255));
        moNhom5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/phai_trang.png"))); // NOI18N
        moNhom5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        duongKeDuoi.setForeground(new java.awt.Color(255, 255, 255));
        duongKeDuoi.setOpaque(true);
        duongKeDuoi.setBackground(new java.awt.Color(60, 75, 105));

        nutDangXuat.setText("Đăng xuất");
        nutDangXuat.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutDangXuat.setBackground(new java.awt.Color(25, 38, 68));
        nutDangXuat.setForeground(new java.awt.Color(255, 255, 255));
        nutDangXuat.setFocusPainted(false);
        nutDangXuat.setBorderPainted(false);
        nutDangXuat.setOpaque(true);
        nutDangXuat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        nutDangXuat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/dangxuat_trang.png"))); // NOI18N
        nutDangXuat.setIconTextGap(11);

        javax.swing.GroupLayout thanhMenuLayout = new javax.swing.GroupLayout(thanhMenu);
        thanhMenu.setLayout(thanhMenuLayout);
        thanhMenuLayout.setHorizontalGroup(
            thanhMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(thanhMenuLayout.createSequentialGroup()
                .addGroup(thanhMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(khoiTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(duongKe, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutTongQuan, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutQuanLySach, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(moMenuSach, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutQuanLyDauSach, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutQuanLyTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutQuanLyTacGia, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(nutQuanLyNhaXuatBan, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutNhom2, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(moNhom2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutNhom3, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(moNhom3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutNhom4, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(moNhom4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutNhom5, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(moNhom5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(duongKeDuoi, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(nutDangXuat, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );
        thanhMenuLayout.setVerticalGroup(
            thanhMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(thanhMenuLayout.createSequentialGroup()
                .addGroup(thanhMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(khoiTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addComponent(duongKe, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(nutTongQuan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(nutQuanLySach, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(moMenuSach, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(210, 210, 210)
                        .addComponent(nutQuanLyDauSach, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(250, 250, 250)
                        .addComponent(nutQuanLyTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(290, 290, 290)
                        .addComponent(nutQuanLyTacGia, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(330, 330, 330)
                        .addComponent(nutQuanLyNhaXuatBan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(380, 380, 380)
                        .addComponent(nutNhom2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(380, 380, 380)
                        .addComponent(moNhom2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(428, 428, 428)
                        .addComponent(nutNhom3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(428, 428, 428)
                        .addComponent(moNhom3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(476, 476, 476)
                        .addComponent(nutNhom4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(476, 476, 476)
                        .addComponent(moNhom4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(524, 524, 524)
                        .addComponent(nutNhom5, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(524, 524, 524)
                        .addComponent(moNhom5, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(597, 597, 597)
                        .addComponent(duongKeDuoi, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(thanhMenuLayout.createSequentialGroup()
                        .addGap(610, 610, 610)
                        .addComponent(nutDangXuat, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(64, 64, 64))
        );

        vungNoiDung.setBackground(new java.awt.Color(244, 246, 250));

        tieuDe.setText("Quản lý sách");
        tieuDe.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        tieuDe.setForeground(new java.awt.Color(24, 35, 60));

        theThongKe1.setBackground(new java.awt.Color(255, 255, 255));

        nenBieuTuong1.setBackground(new java.awt.Color(225, 235, 255));

        bieuTuong1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        bieuTuong1.setForeground(new java.awt.Color(24, 35, 60));
        bieuTuong1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sach_xanh.png"))); // NOI18N
        bieuTuong1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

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

        tenThongKe1.setText("Tổng số sách");
        tenThongKe1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe1.setForeground(new java.awt.Color(100, 116, 139));

        soThongKe1.setText("—");
        soThongKe1.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe1.setForeground(new java.awt.Color(24, 35, 60));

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
        bieuTuong2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/muontra_tim.png"))); // NOI18N
        bieuTuong2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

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

        tenThongKe2.setText("Đang cho mượn");
        tenThongKe2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe2.setForeground(new java.awt.Color(100, 116, 139));

        soThongKe2.setText("—");
        soThongKe2.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe2.setForeground(new java.awt.Color(24, 35, 60));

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
        bieuTuong3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/kiem_luc.png"))); // NOI18N
        bieuTuong3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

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

        tenThongKe3.setText("Có sẵn");
        tenThongKe3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe3.setForeground(new java.awt.Color(100, 116, 139));

        soThongKe3.setText("—");
        soThongKe3.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe3.setForeground(new java.awt.Color(24, 35, 60));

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
        bieuTuong4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/canhbao_do.png"))); // NOI18N
        bieuTuong4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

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

        tenThongKe4.setText("Quá hạn");
        tenThongKe4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tenThongKe4.setForeground(new java.awt.Color(100, 116, 139));

        soThongKe4.setText("—");
        soThongKe4.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        soThongKe4.setForeground(new java.awt.Color(24, 35, 60));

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

        nhanTimKiem.setText("Tìm kiếm");
        nhanTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanTimKiem.setForeground(new java.awt.Color(100, 116, 139));

        nhanBoLoc.setText("Thể loại");
        nhanBoLoc.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        nhanBoLoc.setForeground(new java.awt.Color(100, 116, 139));

        oTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        oTimKiem.setForeground(new java.awt.Color(24, 35, 60));

        nutTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutTimKiem.setForeground(new java.awt.Color(24, 35, 60));
        nutTimKiem.setFocusPainted(false);
        nutTimKiem.setOpaque(true);
        nutTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/timkiem_den.png"))); // NOI18N
        nutTimKiem.setToolTipText("Tìm kiếm");

        chonBoLoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả thể loại" }));
        chonBoLoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        nutThem.setText("Thêm sách");
        nutThem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutThem.setBackground(new java.awt.Color(20, 85, 233));
        nutThem.setForeground(new java.awt.Color(255, 255, 255));
        nutThem.setFocusPainted(false);
        nutThem.setBorderPainted(false);
        nutThem.setOpaque(true);
        nutThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/them_trang.png"))); // NOI18N
        nutThem.setIconTextGap(7);

        nutSua.setText("Sửa");
        nutSua.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutSua.setForeground(new java.awt.Color(24, 35, 60));
        nutSua.setFocusPainted(false);
        nutSua.setOpaque(true);
        nutSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/sua_den.png"))); // NOI18N
        nutSua.setIconTextGap(5);

        nutXoa.setText("Xóa");
        nutXoa.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        nutXoa.setForeground(new java.awt.Color(185, 28, 28));
        nutXoa.setFocusPainted(false);
        nutXoa.setOpaque(true);
        nutXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/giaodien/bieutuong/xoa_do.png"))); // NOI18N
        nutXoa.setIconTextGap(5);

        keBang.setForeground(new java.awt.Color(24, 35, 60));
        keBang.setOpaque(true);
        keBang.setBackground(new java.awt.Color(220, 227, 238));

        bangDuLieu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã sách", "Tên sách", "Tác giả", "Thể loại", "Số lượng", "Có sẵn", "Trạng thái"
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

        javax.swing.GroupLayout vungNoiDungLayout = new javax.swing.GroupLayout(vungNoiDung);
        vungNoiDung.setLayout(vungNoiDungLayout);
        vungNoiDungLayout.setHorizontalGroup(
            vungNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vungNoiDungLayout.createSequentialGroup()
                .addGroup(vungNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 1006, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(theThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(theThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(542, 542, 542)
                        .addComponent(theThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(801, 801, 801)
                        .addComponent(theThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        vungNoiDungLayout.setVerticalGroup(
            vungNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vungNoiDungLayout.createSequentialGroup()
                .addGroup(vungNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(theThongKe4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vungNoiDungLayout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(khungDuLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(thanhTieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(thanhMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(layout.createSequentialGroup()
                .addGap(280, 280, 280)
                .addComponent(vungNoiDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(thanhTieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(thanhMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(vungNoiDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            ManHinhChinh cuaSo = new ManHinhChinh();
            cuaSo.setLocationRelativeTo(null);
            cuaSo.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel anhTaiKhoan;
    private javax.swing.JTable bangDuLieu;
    private javax.swing.JLabel bieuTuong1;
    private javax.swing.JLabel bieuTuong2;
    private javax.swing.JLabel bieuTuong3;
    private javax.swing.JLabel bieuTuong4;
    private javax.swing.JComboBox<String> chonBoLoc;
    private javax.swing.JScrollPane cuonbangDuLieu;
    private javax.swing.JLabel duongKe;
    private javax.swing.JLabel duongKeDuoi;
    private javax.swing.JLabel keBang;
    private javax.swing.JPanel khoiTaiKhoan;
    private javax.swing.JPanel khungDuLieu;
    private javax.swing.JLabel logoThuVien;
    private javax.swing.JLabel moMenuSach;
    private javax.swing.JLabel moNhom2;
    private javax.swing.JLabel moNhom3;
    private javax.swing.JLabel moNhom4;
    private javax.swing.JLabel moNhom5;
    private javax.swing.JPanel nenBieuTuong1;
    private javax.swing.JPanel nenBieuTuong2;
    private javax.swing.JPanel nenBieuTuong3;
    private javax.swing.JPanel nenBieuTuong4;
    private javax.swing.JLabel nhanBoLoc;
    private javax.swing.JLabel nhanTaiKhoan;
    private javax.swing.JLabel nhanTimKiem;
    private javax.swing.JLabel nhanVaiTro;
    private javax.swing.JButton nutDangXuat;
    private javax.swing.JButton nutNhom2;
    private javax.swing.JButton nutNhom3;
    private javax.swing.JButton nutNhom4;
    private javax.swing.JButton nutNhom5;
    private javax.swing.JButton nutQuanLyDauSach;
    private javax.swing.JButton nutQuanLyNhaXuatBan;
    private javax.swing.JButton nutQuanLySach;
    private javax.swing.JButton nutQuanLyTacGia;
    private javax.swing.JButton nutQuanLyTheLoai;
    private javax.swing.JButton nutSua;
    private javax.swing.JButton nutThem;
    private javax.swing.JButton nutTimKiem;
    private javax.swing.JButton nutTongQuan;
    private javax.swing.JButton nutTrangMot;
    private javax.swing.JButton nutTrangSau;
    private javax.swing.JButton nutTrangTruoc;
    private javax.swing.JButton nutXoa;
    private javax.swing.JTextField oTimKiem;
    private javax.swing.JLabel soThongKe1;
    private javax.swing.JLabel soThongKe2;
    private javax.swing.JLabel soThongKe3;
    private javax.swing.JLabel soThongKe4;
    private javax.swing.JLabel tenPhanMem;
    private javax.swing.JLabel tenThongKe1;
    private javax.swing.JLabel tenThongKe2;
    private javax.swing.JLabel tenThongKe3;
    private javax.swing.JLabel tenThongKe4;
    private javax.swing.JPanel thanhMenu;
    private javax.swing.JPanel thanhTieuDe;
    private javax.swing.JPanel theThongKe1;
    private javax.swing.JPanel theThongKe2;
    private javax.swing.JPanel theThongKe3;
    private javax.swing.JPanel theThongKe4;
    private javax.swing.JLabel thongTinTrang;
    private javax.swing.JLabel tieuDe;
    private javax.swing.JPanel vungNoiDung;
    // End of variables declaration//GEN-END:variables
}
