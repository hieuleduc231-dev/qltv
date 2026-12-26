package giaodien;

import ketnoi.KetNoiCSDL;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Types;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/** Các thao tác database và form nhập dùng chung cho màn hình quản lý sách. */
public final class SachFormXuLy {
    private SachFormXuLy() {
        // Đây là lớp tiện ích; không tạo đối tượng SachFormXuLy.
    }

    /** Mở form nhập sách, kiểm tra dữ liệu, rồi lưu một dòng vào bảng sach. */
    public static void moHopThoaiThemSach(Component cuaSoCha, JTable bang,
            JLabel nhanTrangThai) {
        String[] tenTruong = {
            "Mã sách *", "Tên sách *", "Tác giả *", "Thể loại *",
            "Nhà xuất bản", "ISBN", "Năm xuất bản", "Số lượng *", "Vị trí kệ"
        };

        // Tạo các ô nhập riêng biệt để người dùng nhập đủ các cột của một đầu sách.
        JTextField[] oNhap = new JTextField[tenTruong.length];
        for (int i = 0; i < oNhap.length; i++) {
            oNhap[i] = new JTextField(24);
        }
        oNhap[7].setText("0"); // Số lượng mặc định là 0, có thể sửa trước khi lưu.

        // Mỗi hàng trong GridBagLayout gồm nhãn bên trái và ô nhập bên phải.
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints viTri = new GridBagConstraints();
        viTri.insets = new Insets(5, 8, 5, 8);
        viTri.anchor = GridBagConstraints.WEST;
        for (int i = 0; i < tenTruong.length; i++) {
            viTri.gridy = i;
            viTri.gridx = 0;
            viTri.weightx = 0;
            viTri.fill = GridBagConstraints.NONE;
            form.add(new JLabel(tenTruong[i] + ":"), viTri);

            viTri.gridx = 1;
            viTri.weightx = 1;
            viTri.fill = GridBagConstraints.HORIZONTAL;
            form.add(oNhap[i], viTri);
        }

        int luaChon = JOptionPane.showConfirmDialog(cuaSoCha, form,
                "Thêm sách", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (luaChon != JOptionPane.OK_OPTION) {
            return; // Hủy form thì database không bị thay đổi.
        }

        // trim() loại bỏ khoảng trắng thừa trước khi kiểm tra và ghi database.
        String maSach = oNhap[0].getText().trim();
        String tenSach = oNhap[1].getText().trim();
        String tacGia = oNhap[2].getText().trim();
        String theLoai = oNhap[3].getText().trim();
        String nhaXuatBan = oNhap[4].getText().trim();
        String isbn = oNhap[5].getText().trim();
        String chuoiNam = oNhap[6].getText().trim();
        String chuoiSoLuong = oNhap[7].getText().trim();
        String viTriKe = oNhap[8].getText().trim();

        // Những cột bắt buộc của bảng sach không được để trống.
        if (maSach.isEmpty() || tenSach.isEmpty() || tacGia.isEmpty()
                || theLoai.isEmpty() || chuoiSoLuong.isEmpty()) {
            baoLoi(cuaSoCha, "Vui lòng nhập đủ các trường có dấu *.");
            return;
        }

        // Giới hạn độ dài khớp với định nghĩa VARCHAR trong schema qltv hiện tại.
        if (maSach.length() > 20 || tenSach.length() > 255 || tacGia.length() > 255
                || theLoai.length() > 100 || nhaXuatBan.length() > 200
                || isbn.length() > 13 || viTriKe.length() > 100) {
            baoLoi(cuaSoCha, "Một trường vượt quá độ dài cho phép trong database.");
            return;
        }

        // Chuyển số lượng thành int để không gửi dữ liệu chữ hoặc số âm vào MySQL.
        final int soLuong;
        try {
            soLuong = Integer.parseInt(chuoiSoLuong);
            if (soLuong < 0) {
                baoLoi(cuaSoCha, "Số lượng không được là số âm.");
                return;
            }
        } catch (NumberFormatException ex) {
            baoLoi(cuaSoCha, "Số lượng phải là số nguyên, ví dụ 5.");
            return;
        }

        // Năm xuất bản là tùy chọn: ô trống sẽ được lưu thành SQL NULL.
        Integer namXuatBan = null;
        if (!chuoiNam.isEmpty()) {
            try {
                namXuatBan = Integer.valueOf(chuoiNam);
                if (namXuatBan < 1 || namXuatBan > 9999) {
                    baoLoi(cuaSoCha, "Năm xuất bản phải nằm trong khoảng 1 đến 9999.");
                    return;
                }
            } catch (NumberFormatException ex) {
                baoLoi(cuaSoCha, "Năm xuất bản phải là số nguyên, ví dụ 2024.");
                return;
            }
        }

        // Dùng dấu ? và PreparedStatement để dữ liệu nhập được truyền an toàn,
        // không ghép trực tiếp chuỗi của người dùng vào câu lệnh SQL.
        String sql = "INSERT INTO sach "
                + "(ma_sach, ten_sach, tac_gia, the_loai, nha_xuat_ban, isbn, "
                + "nam_xuat_ban, so_luong, vi_tri) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection ketNoi = KetNoiCSDL.getConnection();
             PreparedStatement lenh = ketNoi.prepareStatement(sql)) {
            lenh.setString(1, maSach);
            lenh.setString(2, tenSach);
            lenh.setString(3, tacGia);
            lenh.setString(4, theLoai);
            ganChuoiHoacNull(lenh, 5, nhaXuatBan);
            ganChuoiHoacNull(lenh, 6, isbn);
            if (namXuatBan == null) {
                lenh.setNull(7, Types.SMALLINT);
            } else {
                lenh.setInt(7, namXuatBan);
            }
            lenh.setInt(8, soLuong);
            ganChuoiHoacNull(lenh, 9, viTriKe);

            if (lenh.executeUpdate() == 1) {
                JOptionPane.showMessageDialog(cuaSoCha,
                        "Đã thêm sách “" + tenSach + "” vào database.",
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                taiDanhSachSach(bang, nhanTrangThai);
            }
        } catch (SQLIntegrityConstraintViolationException ex) {
            // ma_sach là mã duy nhất; nếu đã tồn tại thì hướng dẫn chọn mã khác.
            baoLoi(cuaSoCha, "Mã sách “" + maSach + "” đã tồn tại. Hãy nhập mã khác.");
        } catch (SQLException ex) {
            baoLoi(cuaSoCha, "Không thể lưu sách vào MySQL. Chi tiết: " + ex.getMessage());
        }
    }

    /** Chuỗi tùy chọn để trống được gửi xuống SQL dưới dạng NULL. */
    private static void ganChuoiHoacNull(PreparedStatement lenh, int viTri, String giaTri)
            throws SQLException {
        if (giaTri.isEmpty()) {
            lenh.setNull(viTri, Types.VARCHAR);
        } else {
            lenh.setString(viTri, giaTri);
        }
    }

    /** Đọc bảng sach và hiển thị các dòng mới nhất trong JTable. */
    public static void taiDanhSachSach(JTable bang, JLabel nhanTrangThai) {
        String sql = "SELECT ma_sach, ten_sach, tac_gia, the_loai, "
                + "so_luong, so_luong_hong, trang_thai FROM sach "
                + "ORDER BY ten_sach, ma_sach";

        // Model không cho sửa trực tiếp trên bảng vì thao tác đó chưa được lưu DB.
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Mã sách", "Tên sách", "Tác giả", "Thể loại",
                    "Số lượng", "Có sẵn", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try (Connection ketNoi = KetNoiCSDL.getConnection();
             PreparedStatement lenh = ketNoi.prepareStatement(sql);
             ResultSet ketQua = lenh.executeQuery()) {
            while (ketQua.next()) {
                int soLuong = ketQua.getInt("so_luong");
                int soLuongHong = ketQua.getInt("so_luong_hong");
                String trangThai = "HOAT_DONG".equals(ketQua.getString("trang_thai"))
                        ? "Đang lưu hành" : "Ngừng lưu hành";
                model.addRow(new Object[]{
                    ketQua.getString("ma_sach"), ketQua.getString("ten_sach"),
                    ketQua.getString("tac_gia"), ketQua.getString("the_loai"),
                    soLuong, Math.max(0, soLuong - soLuongHong), trangThai
                });
            }
            bang.setModel(model);
            nhanTrangThai.setText(model.getRowCount() + " sách");
        } catch (SQLException ex) {
            nhanTrangThai.setText("Không thể tải dữ liệu sách");
            ex.printStackTrace(); // Giữ chi tiết lỗi trong console cho người phát triển.
        }
    }

    private static void baoLoi(Component cuaSoCha, String noiDung) {
        JOptionPane.showMessageDialog(cuaSoCha, noiDung,
                "Không thể thêm sách", JOptionPane.ERROR_MESSAGE);
    }
}
