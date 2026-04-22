# Bài tập 1 - Module cấu hình "trái tim" HibernateConfig

## 1) Phân tích lỗi

### Vì sao thiếu `hibernate.dialect` làm Hibernate không khởi động?
- `hibernate.dialect` cho Hibernate biết phải sinh SQL theo hệ quản trị nào (MySQL, PostgreSQL, ...).
- Nếu không có `dialect`, Hibernate không biết cú pháp SQL đặc thù của CSDL đích (kiểu dữ liệu, từ khóa, auto increment/identity...).
- Kết quả: quá trình tạo `SessionFactory` có thể thất bại với lỗi kiểu: **"Hibernate Dialect must be explicitly set"**.

### Thuộc tính nào giúp tự động sinh bảng từ Java class?
- Thuộc tính chính là `hibernate.hbm2ddl.auto`.
- Giá trị hay dùng:
  - `create`: xóa và tạo lại bảng mỗi lần chạy.
  - `update`: tự cập nhật bảng theo Entity (phù hợp bài học).
  - `validate`: chỉ kiểm tra schema, không tạo/sửa.
  - `create-drop`: tạo lúc start, xóa lúc stop.

## 2) Cách đổi nhanh MySQL/PostgreSQL

- MySQL:
  - `app.database=mysql`
  - Dùng URL `jdbc:mysql://...`
- PostgreSQL:
  - `app.database=postgresql`
  - Đổi sang URL `jdbc:postgresql://...`
  - Có thể set thêm `app.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect` nếu muốn chỉ định rõ.
