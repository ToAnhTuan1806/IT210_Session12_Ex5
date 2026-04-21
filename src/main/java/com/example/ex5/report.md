1. Scenario Analysis (Kịch bản lỗi)


Scenario 1: Sai vị trí ảnh avatar
   Nếu ảnh không đặt trong: src/main/resources/static/images
   → Trình duyệt không load được ảnh
   → Hiển thị lỗi 404 hoặc ảnh bị vỡ

Scenario 2: Sai cấu hình Port
   Nếu vẫn dùng port 8080 trong khi đã bị ứng dụng khác chiếm
   → Ứng dụng không khởi động được (Port already in use)

Scenario 3: Thiếu dependency Spring Web
   Nếu không khai báo:
   implementation 'org.springframework.boot:spring-boot-starter-web'
   → Không chạy được Controller
   → Không truy cập được Web

Scenario 4: Sai context-path
Nếu cấu hình: server.servlet.context-path=/med-manager
Nhưng truy cập: http://localhost:8081/
→ Lỗi 404 (phải truy cập đúng path)