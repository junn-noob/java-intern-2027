# Lộ trình 24 tuần • 17/12/2026 – 02/06/2027

[Trang chính](../README.md) · [Chuẩn thi](RULES.md) · [Đề nghiệm thu](ASSESSMENTS.md) · [Đặc tả Wallet](ENTERPRISE_WORKPLACE_GUIDE.md) · [Đối chiếu JD](HIRING.md)

**Đích đến** — Ứng tuyển Java Backend Intern/Fresher tại Hà Nội. Một dự án xuyên suốt, một nhánh cho từng ticket. Học đến đâu phải để lại thứ người khác chạy, đọc và chất vấn được đến đó.

**Quỹ thời gian** — 24 tuần lịch, mỗi tuần từ thứ Năm đến thứ Tư. Tuần 8 dành cho Tết và thi lại nếu cần. 23 tuần hoạt động × 6 buổi × 4,5 giờ = **621 giờ dự kiến**. Ba ngày 03–05/06 là đệm ngoài 24 tuần. Khi hụt giờ, ưu tiên tiêu chí nghiệm thu, kiểm tra lại lịch ứng tuyển và ghi phần hoãn vào sổ.

**Mỗi tuần** — Buổi 1 chốt ticket và viết ví dụ. Buổi 2–4 làm từng phần nhỏ với test. Buổi 5 đọc code lạ, review PR, bổ sung test. Buổi 6 thi, ghi sổ, lên lịch ôn. Lập hồ sơ từ tuần 1. Mỗi tuần đọc 3 JD còn hạn và đánh dấu điều kiện loại sớm. Nộp ngay khi phù hợp.

## 1. Java Core, sửa lỗi và test

| Tuần | Trọng tâm | Đầu ra bắt buộc | DSA |
|---|---|---|---|
| 01 · 17–23/12 | E0, Day 7–9. Ngoại lệ, tiền, thời gian, enum, record, Git, debugger | Hợp đồng tiền VND chạy bằng JDK, bảng chuyển trạng thái, tái hiện lỗi U4 và T6, PR đầu tiên | #206 #21 #20 |
| 02 · 24–30/12 | Day 10–12. Maven Wrapper, JUnit, List/Deque, Map/Set, equals/hashCode, Comparator | Module `wallet/` tự build. Test tham số hóa cho phí. Sửa U1–U6, đọc được stack trace. Đối chiếu khóa thay đổi sau khi đưa vào Map | #1 #242 #49 #347 |
| 03 · 31/12–06/01 | Day 13–14. Generics, Stream, tách chính sách phí, xử lý lỗi giữa luồng | T1–T14 xanh, lịch sử không mất khi giao dịch bị từ chối. Viết test mới bằng dữ liệu khác. Đối soát theo tài khoản bằng vòng lặp và Stream | #155 #232 #141 #876 |
| 04 · 07–13/01 | Race condition, vùng tới hạn, executor, log, dòng lệnh và HTTP | E1. Hai thao tác đồng thời không chi vượt số dư mô phỏng. Dùng đồng bộ khởi chạy và giới hạn chờ. Truy vết một request bằng log | #704 #33 #209 |

**Lịch tuần 1** — Buổi 1 thi E0. Buổi 2 làm Day 7. Buổi 3 kiểm thử lại với dữ liệu lạ. Buổi 4 làm Day 8. Buổi 5 điều tra Day 9. Buổi 6 thi tuần bằng một thay đổi nhỏ trên mã cũ. Không giả định đã qua E0. Khi trượt thì dùng buổi kế tiếp để vá và thi lại đúng hạn.

## 2. SQL và dữ liệu giao dịch

Mỗi tuần 5–7 có hai bài DSA và năm bài SQL. Dùng sáu khung luyện đầu buổi cho hai bài DSA và bốn bài SQL. Làm bài SQL thứ năm trong khối dự án trên dữ liệu Wallet, vẫn bấm giờ và tự giải. Bài lạnh của kỳ thi luôn là biến thể mới.

| Tuần | Trọng tâm | Đầu ra bắt buộc | Bài luyện |
|---|---|---|---|
| 05 · 14–20/01 | Docker Compose, PostgreSQL, khóa và ràng buộc, Flyway, JOIN, GROUP BY | Dựng DB trống bằng migration. Seed cố định, ERD, chỉ ra một truy vấn nhân đôi doanh thu và test bắt sai | #53 #238 · S01–05 |
| 06 · 21–27/01 | JDBC, PreparedStatement, HikariCP, transaction, CTE, window, index | Chạy giao dịch qua một connection, chèn lỗi sau ghi nợ, chứng minh rollback. Đọc kế hoạch trên ít nhất 10.000 dòng giả lập | #26 #438 · S06–10 |
| 07 · 28/01–03/02 | Hai phiên SQL, khóa, isolation, deadlock, đối soát | Thi E2 lần đầu. Đổi thứ tự hai giao dịch, giải thích kết quả và xác minh bất biến bằng truy vấn độc lập | #567 #128 · S11–15 |
| 08 · 04–10/02 | Đệm Tết, không mở bài mới | Hạn dự phòng E2 ngày 10/02. Nếu đã đạt thì nghỉ. Không cộng giờ dự phòng vào giờ đã học | Không giao bài mới |

## 3. Spring Boot và bản ứng tuyển đầu tiên

| Tuần | Trọng tâm | Đầu ra bắt buộc | DSA |
|---|---|---|---|
| 09 · 11–17/02 | HTTP, JSON, REST, IoC, constructor injection, DTO, validation, OpenAPI | Một luồng POST và GET chạy xuyên suốt. Test hợp đồng thành công, body sai, tài nguyên thiếu. CV một trang có liên kết chạy được | #560 #739 #215 |
| 10 · 18–24/02 | JPA, vòng đời entity, proxy, transaction, N+1, phân trang | So sánh số câu SQL cho 1 và 20 giao dịch, kiểm thử rollback qua Spring. Chứng minh trang không lặp khi trùng thời gian | #703 #34 #153 |
| 11 · 25/02–03/03 | Spring Security, danh tính, quyền sở hữu, log và lỗi API | Ma trận hai người dùng, một quản trị viên, một khách. Test phủ GET và POST chéo quyền. Chạy kiểm thử API và PostgreSQL trong CI | #104 #226 #102 |
| 12 · 04–10/03 | Đóng gói, cấu hình, CI, tài liệu và demo | E3. Một lệnh khởi động ứng dụng và DB sạch. README tiếng Anh, 5 lệnh gọi mẫu, bản demo 3 phút, PR và CV khớp bằng chứng | #98 #110 |

**Chiến dịch sớm** — Mục tiêu nội bộ là có bản demo trước 10/03. Không dùng ngày này để suy ra hạn của bất kỳ doanh nghiệp nào. Nếu chưa qua E3, gửi bản đang chạy và ghi rõ phạm vi thật.

## 4. Độ tin cậy và vận hành

| Tuần | Trọng tâm | Đầu ra bắt buộc | DSA |
|---|---|---|---|
| 13 · 11–17/03 | Idempotency, unique constraint, gửi lại khi mất phản hồi | Một khóa cùng nội dung trả cùng giao dịch. Đổi nội dung bị từ chối. Test cả hai request cùng đến | #236 #200 #133 |
| 14 · 18–24/03 | Cạnh tranh ghi, thứ tự khóa, timeout, retry có giới hạn | 20 lệnh tranh một số dư, đối soát sau mỗi vòng. Ghi kết quả của 10 vòng và thời gian chờ tối đa | #207 #70 #198 |
| 15 · 25–31/03 | Tích hợp dịch vụ ngoài, lỗi mạng, retry, trạng thái gửi | Mô phỏng dịch vụ thông báo chậm hoặc mất kết nối. Không giữ giao dịch DB chờ HTTP, không ghi nợ lại khi gửi lại | #322 #300 #55 |
| 16 · 01–07/04 | Linux, container, health, log, cấu hình, triển khai thử | Dựng bản thử cô lập, đổi cấu hình sai, tìm lỗi qua log, phục hồi bản trước. Ghi lại lệnh và mốc thời gian | #134 #14 #151 |
| 17 · 08–14/04 | Đo tải và tối ưu dựa trên dữ liệu | Kịch bản k6 hoặc JMeter lặp lại được, p95, lỗi, thông lượng, truy vấn chậm trước/sau, kết quả đối soát | #217 #387 #56 |
| 18 · 15–21/04 | Đọc PR lạ, kiểm tra mã có AI hỗ trợ, đổi yêu cầu | Tìm một lỗi ngầm bằng test. Nếu lõi đã xanh, chọn tối đa một phần mở rộng bên dưới. Nếu chưa, vá ca sai có rủi ro cao nhất | #57 #435 |
| 19 · 22–28/04 | Diễn tập sự cố và bàn giao | E4. Người khác khởi động được, tái hiện sự cố, đối soát và phục hồi theo hướng dẫn. Có báo cáo nguyên nhân và test ngăn tái phát | #76 #146 #230 |

**Phần mở rộng phải tự chứng minh giá trị.** Chỉ chọn một nếu có JD đích hoặc vấn đề đo được. RabbitMQ hoặc Kafka cho hàng đợi thông báo với xử lý trùng và thư lỗi. Redis cho luồng đọc có số đo và chính sách dữ liệu cũ. Cloud thử nghiệm nếu có tài khoản được phép, giới hạn chi phí và cách gỡ tài nguyên. AI cho tác vụ phụ có dữ liệu giả, đánh giá đầu ra và phương án dự phòng. Không gắn mô hình vào quyết định số dư. Không yêu cầu mua dịch vụ.

## 5. Thi tuyển và bàn giao

| Tuần | Bài thi thực tế | Bằng chứng |
|---|---|---|
| 20 · 29/04–05/05 | Thi thử vòng lọc hồ sơ, logic và SQL | Một người đọc CV trong 60 giây, ghi ba chỗ thiếu bằng chứng. Sửa và liên kết lại đúng PR |
| 21 · 06–12/05 | Phỏng vấn Java, DSA, đọc tài liệu tiếng Anh | Thu âm phần trình bày 2 phút, sửa câu yếu và làm lại bài thuật toán sau 24 giờ |
| 22 · 13–19/05 | Sửa lỗi trong repo lạ và trả lời review | PR nhỏ có test tái hiện, làm rõ một yêu cầu mơ hồ, cập nhật sau phản biện |
| 23 · 20–26/05 | E5-A. Phỏng vấn kỹ thuật độc lập | Điểm riêng, câu sai, mã thi và lịch kiểm tra lại. Cập nhật tình trạng hồ sơ thật |
| 24 · 27/05–02/06 | E5-B. Thực hành thay đổi sản phẩm và bàn giao | Đề mới, người chấm xác nhận, CV cuối, tài liệu chạy và kế hoạch vá lỗi còn lại |

Từ tuần 20 trở đi dùng các khung DSA/SQL cho biến thể chưa gặp, ưu tiên bài từng trượt. Sau phỏng vấn thật ghi lỗ hổng trong 24 giờ, không lưu đề mật. Ngày 03–05/06 dùng cho phỏng vấn hay thi lại. Không có offer vẫn có thể đạt E5 và ngược lại.

## Danh mục bài và cách tính

**60 bài DSA** gồm 9 bài lịch sử (#121 #283 #125 #167 #11 #3 #75 #42 #15) và 51 mã LeetCode mới ở bảng trên. Chín bài cũ giữ nguyên ghi nhận lịch sử. Khi chọn lại để thi phải theo luật hiện hành. Đếm riêng số bài đã tự giải, bài có trợ giúp và bài qua kiểm tra lại. Chỉ ghi “sẵn sàng” cho một dạng khi giải được biến thể chưa xem. Tổng bài là mục tiêu luyện, không thay điểm thi.

**15 bài SQL** dùng dữ liệu [Wallet](ENTERPRISE_WORKPLACE_GUIDE.md#wallet). Nộp file SQL, seed, bảng kỳ vọng và kết quả thật. Chủ động thêm tài khoản chưa có giao dịch, ngày không phát sinh, hai dòng cùng thời điểm, hai chủ khác nhau, một lần gửi lặp và một bút toán lệch trên bản dữ liệu thử riêng. Để tránh học thuộc kết quả, mentor thay một chi tiết dữ liệu và yêu cầu dự đoán thay đổi trước khi chạy lại.

| Mã | Câu hỏi cần trả lời | Bẫy cần bắt |
|---|---|---|
| S01 | Tài khoản nào chưa phát sinh bút toán? | NULL và outer join |
| S02 | Mỗi chủ có bao nhiêu ví và tổng số dư bao nhiêu? | Nhân bản số dư khi nối lịch sử |
| S03 | Tổng tiền chuyển thành công từng ngày theo giờ Hà Nội? | Nửa đêm, tính hai phía, lẫn phí |
| S04 | Ai chuyển ít nhất ba lần trong khoảng [từ, đến)? | Hai mốc biên, chỉ tính nguồn |
| S05 | Ví nào không nhận tiền nhưng đã gửi? | Tài khoản phí và ví không hoạt động |
| S06 | Giao dịch gần nhất của từng ví? | Đồng hạng theo thời điểm |
| S07 | Ba người nhận nhiều tiền nhất theo tháng, giữ đồng hạng? | Chọn đúng cách xếp hạng |
| S08 | Số dư chạy sau từng bút toán? | Số dư mở và thứ tự ổn định |
| S09 | Giá trị chuyển từng ngày và chênh lệch với hôm trước? | Ngày trống cần giá trị 0 |
| S10 | Chủ nào gửi đến ít nhất ba ví khác nhau? | Nhiều lần gửi cùng ví |
| S11 | Giao dịch nào thiếu dòng hoặc tổng bút toán khác 0? | Bản ghi không có bút toán |
| S12 | Ví nào lệch số dư so với lịch sử? | So cả ví chưa hoạt động |
| S13 | Khóa nào bị dùng lại với payload khác trong bảng yêu cầu thử? | Khóa chỉ duy nhất theo người gửi và phạm vi đã quy định |
| S14 | Lấy trang lịch sử kế tiếp khi có thêm bản ghi mới? | Đồng thời điểm, trùng hoặc mất dòng |
| S15 | Index nào giúp truy vấn S14 trên dữ liệu lệch? | So sánh kế hoạch và thời gian cùng đầu vào, giải thích chi phí ghi |
