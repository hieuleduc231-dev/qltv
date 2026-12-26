# Cấu hình kết nối MySQL

Ứng dụng dùng MySQL Connector/J qua Maven. Mặc định lớp `ketnoi.KetNoiCSDL`
kết nối tới `localhost:3306/qltv` bằng user `root` và mật khẩu rỗng.

## Tạo database

Chạy `src/main/resources/db/create_database.sql` trong MySQL Workbench hoặc
mysql client. Script chỉ tạo database `qltv`; các bảng nghiệp vụ chưa được
khai báo trong dự án.

## Cấu hình thông tin kết nối

Sao chép `database.properties.example` thành `database.properties` ở thư mục
gốc dự án rồi điền `url`, `user`, `password`. File `database.properties` đã
được bỏ qua bởi Git để mật khẩu local không bị commit. Có thể ghi đè cấu hình
file bằng các biến môi trường:

- `QLTV_DB_URL` — ví dụ `jdbc:mysql://localhost:3306/qltv?connectionTimeZone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8`
- `QLTV_DB_USER` — ví dụ `root`
- `QLTV_DB_PASSWORD` — mật khẩu MySQL

Không đưa mật khẩu thật vào Git hoặc mã nguồn.

## Kiểm tra kết nối

Trong NetBeans, chạy file `src/main/java/ketnoi/KetNoiCSDL.java` (Run File).
Hoặc chạy bằng Maven:

```text
mvn -q -DskipTests compile
java -cp target/classes ketnoi.KetNoiCSDL
```

Maven cần tải dependency Connector/J lần đầu. Lớp kết nối trả về một JDBC
`Connection`; các DAO có thể gọi `KetNoiCSDL.getConnection()` và đóng kết nối
bằng try-with-resources.
