package ketnoi;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Cấu hình và mở kết nối JDBC tới MySQL. */
public final class KetNoiCSDL {
    private static final String URL_MAC_DINH =
            "jdbc:mysql://localhost:3306/qltv?connectionTimeZone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8";

    private KetNoiCSDL() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL_MAC_DINH, "root", "");
    }

    /** Chạy lớp này để kiểm tra cấu hình kết nối. */
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("Kết nối MySQL thành công: "
                    + connection.getMetaData().getURL());
        } catch (SQLException ex) {
            System.err.println("Không thể kết nối MySQL: " + ex.getMessage());
            System.err.println("Kiểm tra MySQL đang chạy, database qltv đã được tạo, "
                    + "và QLTV_DB_URL / QLTV_DB_USER / QLTV_DB_PASSWORD.");
        }
    }
}
