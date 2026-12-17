# 🏢 SỔ TAY THỰC CHIẾN MÔI TRƯỜNG DOANH NGHIỆP (ENTERPRISE WORKPLACE GUIDE)

> **Tài liệu bổ trợ cho:** [README.md](../README.md) (Hiến pháp v3.2 FINAL LOCKED)  
> **Mục tiêu:** Thu hẹp khoảng cách từ *“sinh viên biết viết code chạy được”* sang *“kỹ sư Intern/Fresher hòa nhập nhanh, làm việc kỷ luật và linh hoạt trong mọi đội nhóm kỹ thuật”*.

---

## 0. QUY TẮC KỸ THUẬT DOANH NGHIỆP HAY BỊ BỎ SÓT (BẮT BUỘC NẮM)

- **Tiền tệ & Thời gian:** Tiền tệ dùng `BigDecimal` + `RoundingMode` (CẤM `float`/`double` vì sai số IEEE-754). Thời gian lưu DB và truyền API dùng UTC (`Instant` / `OffsetDateTime`).
- **Fail-Fast Validation:** Khi dữ liệu đầu vào sai (null, âm, sai định dạng), ném exception rõ ràng ngay lập tức — CẤM gán ngầm giá trị mặc định (`0`, `"UNKNOWN"`) làm ẩn bug.
- **Gọi dịch vụ ngoài & Transaction Boundary:** Mọi `RestClient`/`WebClient` call PHẢI có Connect/Read Timeout. **CẤM gọi HTTP/tác vụ mạng chậm bên trong `@Transactional`** (sẽ giữ kết nối DB và làm sập HikariCP Pool khi có tải).
- **Linux/CLI tối thiểu:** Nắm chắc `curl -i`, `docker compose logs -f`, `grep`, `tail -n`, `ps`/`ss` (hoặc `netstat`) để tự kiểm tra log và cổng dịch vụ trên server test.

---

## 1. TƯ DUY ĐỂ LINH HOẠT TRONG MỌI DOANH NGHIỆP (TECH-AGNOSTIC CORE)

Doanh nghiệp không trả tiền để bạn thuộc lòng cú pháp Java. Họ trả tiền để bạn **giải quyết bài toán nghiệp vụ ổn định, an toàn và bảo trì được**. Khi nắm chắc các khái niệm gốc rễ bên dưới, việc chuyển đổi giữa Java, Go, .NET hay Node.js chỉ là học cú pháp mới:

| Khái niệm gốc rễ | Trong Java / Spring Boot | Tương đương ở Stack khác (Go / .NET / Node.js) |
|------------------|--------------------------|-------------------------------------------------|
| **Dependency Injection** | Constructor Injection, Spring IoC | .NET Built-in DI, NestJS Providers, Go interface wiring |
| **Truy cập DB & Chống N+1** | Spring Data JPA, `JOIN FETCH`, HikariCP | EF Core `Include`, Prisma/TypeORM, Go `sqlx`/`pgx` pool |
| **Transaction & Locking** | `@Transactional`, Isolation Level, `FOR UPDATE` | Bản chất nằm ở RDBMS (PostgreSQL/MySQL/Oracle) — giống hệt 100% |
| **HTTP Lifecycle & Auth** | Servlet Filter / Spring Security / JWT RBAC | ASP.NET Middleware, Express/NestJS Guard, Gin/Echo Middleware |
| **Async & Tách tải** | RabbitMQ / Kafka + Retry + DLQ | Dùng chung hạ tầng Broker — hoàn toàn độc lập ngôn ngữ |
| **Đóng gói & Triển khai** | Maven + Dockerfile + GitHub Actions | `dotnet build` / `go build` / `npm build` + cùng quy trình Docker/CI |

---

## 2. QUY TRÌNH GIT TEAMWORK CHUẨN DOANH NGHIỆP

Từ **Day 9** trở đi, không làm việc trực tiếp trên `main` cho các tính năng lớn. Rèn thói quen như đang ở trong team 10 người:

### Đặt tên nhánh (Branch Naming)
- Tính năng mới: `feat/day07-custom-exceptions` hoặc `feat/wallet-transfer-idempotency`
- Sửa lỗi: `fix/jpa-n-plus-one-order-query`
- Tái cấu trúc: `refactor/extract-payment-validator`
- Tài liệu / cấu hình: `docs/add-erd-and-architecture`, `chore/setup-docker-compose`

### Quy trình chuẩn 1 task
1. Kéo code mới nhất về `main`: `git checkout main` → `git pull origin main`
2. Tạo nhánh riêng: `git checkout -b feat/<ten-task>`
3. Chia nhỏ commit theo logic (**Conventional Commits**): `feat(...)`, `fix(...)`, `test(...)`, `refactor(...)`, `docs(...)`
4. Trước khi tạo Pull Request (PR), tự chạy toàn bộ test & kiểm tra `git diff` để xóa code thừa, log rác, biến chưa dùng
5. Viết mô tả PR theo mẫu 3 dòng:
   - **What:** Thay đổi gì?
   - **Why:** Giải quyết bài toán / bug nào?
   - **How tested:** Đã chạy test gì (Unit Test / Postman / Load Test)?

---

## 3. KỸ NĂNG ĐỌC CODE CŨ & DEBUG BÀI BẢN

Trong doanh nghiệp, **70–80% thời gian là đọc, hiểu và sửa code người khác viết**, không phải viết mới từ trang giấy trắng.

### Quy trình 5 bước khi gặp lỗi (CẤM đoán mò)
1. **Đọc kỹ Stack Trace từ dòng `Caused by:` cuối cùng lên trên:** Tìm đúng file code *của mình* đầu tiên xuất hiện trong stack trace và số dòng chính xác.
2. **Tái hiện lỗi ổn định (Reproduce):** Biết chính xác đầu vào nào gây ra lỗi. Nếu không tái hiện được = chưa thể chứng minh đã sửa xong.
3. **Dùng Debugger của IntelliJ IDEA:** Đặt Breakpoint trước dòng lỗi, chạy Debug mode, soi giá trị từng biến (Evaluate Expression) thay vì rải `System.out.println`.
4. **Kiểm tra giả thuyết gốc rễ:** Lỗi do dữ liệu `null`/biên? Do cấu hình? Do SQL/Transaction chưa commit? Do Race Condition giữa 2 luồng?
5. **Viết 1 Test Case tái hiện lỗi đó trước khi sửa:** Test đỏ → Sửa code → Test xanh → Đảm bảo lỗi không bao giờ quay lại (Regression Test).

### Cách đọc một codebase lạ trong 30 phút
- Bắt đầu từ **điểm vào (Entry Point):** `Controller` / `Main` / `pom.xml` / `application.yml` / `docker-compose.yml`.
- Đọc **DB Schema / Migration (`Flyway`)** trước để nắm bức tranh dữ liệu (Entity & quan hệ).
- Bám theo **1 luồng nghiệp vụ duy nhất** từ Request → Controller → Service → Repository → Response, tự vẽ nhanh sơ đồ luồng ra giấy.

---

## 4. QUY TẮC 30 PHÚT & CÁCH ĐẶT CÂU HỎI CHUẨN KỸ SƯ

Vào doanh nghiệp, **tự loay hoay cả ngày không báo** và **vừa gặp lỗi đã hỏi ngay không tự tìm** đều là điểm trừ nặng. Áp dụng **Quy tắc 30 phút**:
- Tự đọc lỗi, đặt breakpoint, tra tài liệu gốc trong tối đa **30–45 phút**.
- Nếu vẫn kẹt, hỏi Senior/Mentor theo đúng mẫu 4 ý (để người nghe hỗ trợ xong trong 3 phút):
  1. **Mục tiêu:** Em đang làm chức năng X (link file/branch).
  2. **Hiện tượng & Lỗi:** Kỳ vọng trả về A, nhưng thực tế trả về B (kèm đoạn stack trace/log ngắn nhất).
  3. **Đã thử:** Em đã kiểm tra 1, 2, 3 (nêu rõ kết quả).
  4. **Giả thuyết:** Em nghi nguyên nhân nằm ở Y — nhờ anh/chị gợi ý hướng kiểm tra tiếp theo.

### Mẫu báo cáo Daily Standup (tối đa 60 giây)
- **Hôm qua đã xong:** Hoàn thành API chuyển khoản + pass 6 Unit Test.
- **Hôm nay sẽ làm:** Thêm `Idempotency-Key` bằng Redis và test 2 request gửi trùng.
- **Đang vướng (Blocker):** Chưa chốt thời gian TTL lưu key trên Redis (cần confirm 24h hay 7 ngày).

---

## 5. CHECKLIST BẢO MẬT & TUÂN THỦ DỮ LIỆU (BỐI CẢNH VIỆT NAM 2026–2027)

Với **Luật Bảo vệ dữ liệu cá nhân (01/01/2026)**, **Nghị định 330/2026** và **Luật An ninh dữ liệu (01/07/2027)**, ứng viên Backend biết làm bảo mật cơ bản ngay từ cấp Intern có lợi thế rõ rệt ở khối Ngân hàng, Fintech và TMĐT:

- [ ] **Không hardcode bí mật:** API key, DB password, JWT secret bắt buộc nạp từ biến môi trường (`.env` nằm trong `.gitignore`), không bao giờ commit lên Git.
- [ ] **Chống SQL Injection:** 100% dùng `PreparedStatement` hoặc parameterized query trong JPA; không nối chuỗi SQL từ input người dùng.
- [ ] **Xác thực & Phân quyền chặt (Broken Access Control):** Không chỉ kiểm tra *đã đăng nhập chưa* (Authentication), mà phải kiểm tra *user A có quyền xem/sửa tài nguyên của user B không* (Authorization / IDOR check).
- [ ] **Bảo vệ dữ liệu cá nhân (PII Masking):** Không in mật khẩu, token, số CCCD, số tài khoản, số điện thoại thô ra file log (`SLF4J`). Viết hàm mask (ví dụ: `098***1234`).
- [ ] **Truy vết hành động nhạy cảm (Audit Log):** Mọi thao tác đổi mật khẩu, chuyển tiền, thay đổi quyền hạn phải lưu lại `actorId`, `action`, `timestamp`, `ip`, `status`.
- [ ] **Validate đầu vào & Rate Limiting:** Chặn dữ liệu âm/rỗng/quá dài bằng Bean Validation ngay tại tầng DTO; giới hạn tần suất gọi các endpoint nhạy cảm (`/login`, `/otp`, `/transfer`).

---

## 6. QUY TẮC DÙNG AI THỰC CHIẾN TRONG DOANH NGHIỆP

| Nên dùng AI để tăng tốc | Tuyệt đối CẤM |
|------------------------|---------------|
| Giải thích mã lỗi / khái niệm lạ sau khi đã tự đọc tài liệu gốc | Paste mật khẩu, JWT secret, dữ liệu khách hàng thật, source code nội bộ công ty lên AI công cộng |
| Gợi ý thêm test case biên (null, overflow, concurrency, timezone) | Chấp nhận code AI sinh ra khi chưa đọc hiểu từng dòng và chưa chạy kiểm thử |
| Nhờ AI đóng vai Senior Review Pull Request (tìm bug logic, N+1, lỗ hổng bảo mật) | Dùng AI giải hộ bài luyện DSA/SQL (làm mất năng lực pass vòng Live-coding / Online Assessment) |
| Chuẩn hóa tài liệu OpenAPI / README tiếng Anh rõ nghĩa | Phụ thuộc AI đến mức không tự cấu trúc được class, câu query SQL hay luồng debug |

---

## 7. NHỊP KỶ LUẬT ĐƯỜNG DÀI — VƯỢT NẮNG THẮNG MƯA (NO-ZERO-DAY)

> **Nguyên tắc:** Giữ chuỗi đều quan trọng hơn bùng nổ ngắn hạn rồi nghỉ 1 tháng.

### Hai chế độ vận hành hằng ngày
1. **Chế độ Tiêu Chuẩn (4–5 giờ/ngày — áp dụng ≥ 5–6 ngày/tuần):**
   - `45p` DSA / SQL (code tay, không AI)
   - `2h15p` Học kiến thức lõi & xây trực tiếp vào Project
   - `1h` Viết Unit Test, Debug, Review diff & Git Commit
   - `30p` Ghi chú câu hỏi *"Tại sao?"* + Đọc tài liệu tiếng Anh chính chủ
2. **Chế độ Sàn Tối Thiểu — Minimum Viable Day (45 phút — chỉ dùng ngày ốm/thi/bận đột xuất theo Điều 1):**
   - Giải 1 bài SQL/DSA Easy **HOẶC** đọc hiểu & sửa 1 bug nhỏ trong project
   - Đẩy tối thiểu 1 commit ghi chú tiến độ để **không đứt chuỗi quá 48 giờ**

### Tự rà soát cuối mỗi Chủ Nhật (15 phút)
1. Tuần này đã giữ được chuỗi học bao nhiêu ngày? Nếu hụt, nguyên nhân gốc là gì (ngủ muộn, sa đà lý thuyết, bị kẹt bug không áp dụng quy tắc 30 phút)?
2. Code tuần này có chạy kèm test và giải thích được không cần nhìn tài liệu không?
3. Đã tiến gần hơn tới Checkpoint giai đoạn hiện tại bao nhiêu phần trăm?
