# Lộ trình Java Backend Hà Nội • 24 tuần

[Trang chính](../README.md) · [Luật và cách chấm](RULES.md) · [Đề thi](ASSESSMENTS.md) · [Hợp đồng Wallet](ENTERPRISE_WORKPLACE_GUIDE.md#wallet) · [Hồ sơ ứng tuyển](HIRING.md)

**Mục tiêu hè 2027** — Tự nhận và bàn giao một thay đổi Java Backend, truy vấn đúng dữ liệu, sửa được lỗi trong code lạ và bảo vệ quyết định khi phỏng vấn. Học trên một ví mô phỏng, dùng dữ liệu giả. Mỗi hàng trong lịch là một sản phẩm phải kiểm chứng, không phải danh sách video cần xem.

## Quỹ giờ và nhịp làm việc

- **17/12/2026–02/06/2027** gồm 24 tuần thứ Năm đến thứ Tư, trong đó tuần 8 dành cho Tết. 23 tuần hoạt động × 6 buổi × 3,5 giờ = **483 giờ kế hoạch**. Tối đa thêm 1 giờ mỗi buổi khi còn sức. Phần bắt buộc không dựa vào 138 giờ tăng thêm. Ngày 03–05/06 để dự phòng.
- **Buổi 1–5** mỗi tuần đi từ chốt ticket và dự đoán ca lỗi, học mẫu, tự làm, gây lỗi có kiểm soát, đến review và bàn giao. **Buổi 6** thi theo [đúng phạm vi đã học](ASSESSMENTS.md), rà nợ và chọn việc cần cắt. Mọi tuần hoạt động đều có tiếng Anh, code lạ và đối chiếu tuyển dụng theo [luật](RULES.md).
- **Sau hai tuần đầu** đối chiếu số buổi thật, thời gian để hoàn thành ticket và số bài phải học lại. Nếu dưới 18 giờ/tuần trung bình hoặc còn nợ quá hạn, áp dụng chế độ thu gọn ở cuối bảng. Không tự ghi đạt khi hết tuần.

## Chặng 1 · Java và sửa lỗi · 4 tuần

| Tuần | Học trước khi làm | Bằng chứng để chốt tuần | Bài luyện chính |
|---|---|---|---|
| 01 · 17–23/12 | E0, mảng, chuỗi, ngoại lệ, tiền VND, đồng hồ cố định, Git | Day 7 chạy bằng JDK, bảng kỳ vọng độc lập, test đỏ/xanh, PR đầu tiên. Tái hiện T6, chưa cần sửa | #26 #14 |
| 02 · 24–30/12 | Day 8–9, enum, record, List, Map/Set, khóa bất biến, debugger, Maven Wrapper và JUnit | Dựng module wallet, test phí tham số hóa. Sửa U1–U6. Truy vết T6 và T10. Đọc PR đầu tiên của người khác | #217 #1 #242 |
| 03 · 31/12–06/01 | Stack, queue, Deque, generics, Stream, chính sách phí và lịch sử | Sửa T1–T9, T12–T14. Viết test tái hiện T10–T11. So kết quả đối soát bằng vòng lặp và Stream | #20 #155 #232 |
| 04 · 07–13/01 | Linked List, tách validation và cập nhật trạng thái, xử lý lỗi giữa luồng | **E1**. 20/20 ca cũ mở rộng và hai test tự viết. Module Wallet báo phí, chuyển trong RAM, chạy từ bản sạch. Chưa yêu cầu đa luồng | #876 #206 |

**Sáu buổi khởi động** — B1 thi E0. B2 chốt hợp đồng Day 7 và dữ liệu mẫu. B3 học xử lý lỗi rồi tự viết. B4 thử biên phí, thời gian và dữ liệu sai. B5 tái hiện T6, gửi hoặc tự review diff, ghi một nhận xét bằng tiếng Anh. B6 thi tuần trên mảng hoặc chuỗi đã ôn. Nếu E0 trượt, thay khối phụ thuộc bằng ôn và thi lại, giữ lịch tiếng Anh và đọc code.

## Chặng 2 · SQL và dữ liệu · 4 tuần gồm kỳ nghỉ

| Tuần | Học trước khi làm | Bằng chứng để chốt tuần | Bài luyện chính |
|---|---|---|---|
| 05 · 14–20/01 | PostgreSQL trong Compose, kiểu dữ liệu, khóa, ràng buộc, JOIN, GROUP BY, Flyway | ERD, migration từ DB trống, seed tái lập, test phát hiện cộng trùng. Mở PR để một người khác thử chạy | #21 #141 · S01–S03 |
| 06 · 21–27/01 | JDBC, PreparedStatement, connection pool, transaction, chỉ mục, tìm kiếm nhị phân | Truy vấn tham số hóa, chuyển tiền bằng một connection, chèn lỗi giữa hai lần ghi và xác nhận rollback bằng kết nối mới | #704 #34 · S04–S06 |
| 07 · 28/01–03/02 | CTE, window function, đối soát, hai phiên Read Committed, ôn cửa sổ trượt | **E2**. Tìm và giải thích một số dư lệch, đọc kế hoạch SELECT, chứng minh dữ liệu chưa commit không lọt sang phiên khác | #209 · S07–S08, S11, S12 |
| 08 · 04–10/02 | Đệm Tết | Không giao nội dung hay kỳ thi mới. Dự phòng thi lại E2 đến 10/02. Nếu đã đạt thì nghỉ | — |

Trong tuần 5–7, dùng hai buổi làm truy vấn ngay trên ticket dự án. S06 cần học cách chọn dòng mới nhất và xử lý trùng thời gian trước khi giải. Các bài S09, S10, S13–S15 đi theo tính năng ở các tuần sau.

## Chặng 3 · Spring Boot và REST · 6 tuần

| Tuần | Học trước khi làm | Bằng chứng để chốt tuần | Bài luyện chính |
|---|---|---|---|
| 09 · 11–17/02 | HTTP, JSON, Spring Boot, IoC, constructor injection, controller và DTO | Chạy một POST và GET qua lớp nghiệp vụ có sẵn. Giải thích mã HTTP. Viết CV một trang có liên kết chạy được | #49 #387 |
| 10 · 18–24/02 | JPA, quan hệ entity, service, transaction qua proxy, exception mapping | Kết nối PostgreSQL, chặn dữ liệu sai và kiểm thử rollback qua bean thật. So sánh với bản JDBC | #53 #238 · S10 |
| 11 · 25/02–03/03 | Spring Security, xác thực và quyền sở hữu. Học node cây, đệ quy, DFS trước bài cây | Test khách, chủ, người khác cho cả đọc và chuyển. Nhờ người khác chạy một luồng theo README | #104 #226 |
| 12 · 04–10/03 | Validation, lỗi nhất quán, API test, đóng gói bản đầu. Học BFS, BST | **Demo ứng tuyển chậm nhất ngày 10/03.** Từ DB sạch, chạy app, tạo và tra giao dịch, từ chối sai quyền, thiếu tiền và dữ liệu sai. Có năm lệnh mẫu và video hoặc demo trực tiếp 3 phút | #102 #98 |
| 13 · 11–17/03 | Phân trang ổn định, lazy loading, N+1, hợp đồng OpenAPI, chỉ mục | So query cho trang 1 và 20 dòng. Chứng minh không trùng khi cùng timestamp. Có review và sửa theo phản hồi | #110 #230 · S14–S15 |
| 14 · 18–24/03 | CI, integration test, config, Dockerfile, Compose. Học biểu diễn đồ thị và tập đã thăm | **E3**. Dựng app và DB bằng một lệnh, kiểm tra quyền kiểm toán, README tiếng Anh, CI đúng commit, xử lý một yêu cầu đổi API | #200 #133 |

**Phân biệt hai mốc** — Tuần 12 cần bản nhỏ để nhà tuyển dụng xem được. Tuần 14 phải giao được cho người khác vận hành. Bản demo chỉ chạy trong môi trường thử với dữ liệu giả. Nêu rõ chưa kiểm chứng gửi lặp và ghi đồng thời. Nộp theo hạn thật, không chờ kỳ thi.

## Chặng 4 · Độ tin cậy và triển khai · 5 tuần

| Tuần | Học trước khi làm | Bằng chứng để chốt tuần | Bài luyện chính |
|---|---|---|---|
| 15 · 25–31/03 | Khóa chống lặp theo chủ thể, ràng buộc duy nhất, mất phản hồi sau commit. Học topo và truy hồi cơ bản | Một khóa không tạo hai giao dịch, đổi nội dung bị từ chối, không đọc được kết quả của chủ khác | #207 #70 · S13 |
| 16 · 01–07/04 | Race condition, executor, barrier, khóa hàng, thứ tự khóa, giới hạn chờ, DP một chiều | Chạy 20 yêu cầu tranh số dư theo đặc tả, đối soát 10 vòng. Ghi lỗi từng luồng. Thử lại với cùng khóa | #198 · S09 |
| 17 · 08–14/04 | Linux, cấu hình, cổng mạng, health, log, triển khai và khôi phục. Học greedy và khoảng | Đưa bản đã đóng gói lên một máy Linux, VM hoặc môi trường Linux cô lập thứ hai. Dựng lại, kiểm tra rồi quay về bản tương thích mà dữ liệu vẫn còn | #55 #56 |
| 18 · 15–21/04 | Timeout, giám sát, đo tải, đọc PR lạ. Học Comparator và heap trước top-k | Tiêm một lỗi dịch vụ ngoài giả lập, đo p95, thông lượng, tỷ lệ lỗi và đối soát. Một người khác thử hướng dẫn chạy hoặc dùng quy trình tự kiểm | #435 #347 |
| 19 · 22–28/04 | Điều tra sự cố, bàn giao, phản biện quyết định | **E4**. Chẩn đoán từ triệu chứng, phục hồi, xác minh số dư, thêm regression test, ghi một báo cáo sự cố | #215 #703 |

Tối đa một phần mở rộng khi đã xong phần chính, có JD hoặc số liệu biện minh và còn thời gian. Chọn Redis cho đường đọc, một broker cho thông báo hoặc AI cho tác vụ phụ với dữ liệu giả. Không đòi hỏi hạ tầng trả phí. Khi dùng cloud cần biết cách tắt và gỡ tài nguyên. Không dùng hệ thống thật để thử tải.

## Chặng 5 · Vòng tuyển dụng · 5 tuần

| Tuần | Tình huống | Bằng chứng để chốt tuần |
|---|---|---|
| 20 · 29/04–05/05 | Vòng lọc CV, SQL, logic và nghe đọc tiếng Anh | Người đọc thử có 60 giây xác định dự án, đóng góp và bằng chứng. Thống kê lỗi vòng lọc |
| 21 · 06–12/05 | Phỏng vấn Java, DSA và debug | Trình bày dự án 2 phút bằng tiếng Anh, xử lý ba câu hỏi tiếp nối và biến thể từng trượt |
| 22 · 13–19/05 | Thay đổi trên mã không tự viết | PR nhỏ trên bản sao được phép, giải quyết xung đột và phản hồi review. Ghi rõ phần nào làm với người thật |
| 23 · 20–26/05 | **E5-A**. Vòng kỹ thuật | DSA mới, truy vấn sai, lỗi Java, biện minh một dòng CV bằng kết quả chạy |
| 24 · 27/05–02/06 | **E5-B**. Vòng làm việc | Hỏi lại yêu cầu, sửa code lạ, chạy test, bàn giao tiếng Anh. Hai vòng chấm riêng, không lấy trung bình |

## Khi thiếu thời gian

1. Giữ buổi thi, tiếng Anh, kiểm tra đúng sai và hạn ứng tuyển. Chuyển 15 bài DSA mở rộng, công nghệ phụ và tối ưu chưa có số đo ra khỏi tuần.
2. Chia ticket thành lát nhỏ chạy xuyên suốt. Ví dụ giao POST chuyển tiền và GET theo ID trước bộ lọc lịch sử. Ghi rõ phần chưa xong, không đánh dấu đã đạt cả giai đoạn.
3. Sau hai tuần dưới ngưỡng 18 giờ hoặc hai lần trượt cùng kỹ năng, dành hai khối dự án kế tiếp cho lỗi gây trượt. Chốt lịch bù theo giờ thực trong sổ. Nếu phải dời E3/E4, vẫn giao bản demo an toàn nhỏ nhất đúng tuần 12 và ghi rõ giới hạn. Không bù bằng thức trắng.

## Danh mục luyện tập

**60 mã DSA** gồm 9 bài lịch sử (#121 #283 #125 #167 #11 #3 #75 #42 #15), 36 bài chính trong lịch và 15 bài mở rộng dưới đây. Mã là số bài LeetCode. Với dạng mới, học khái niệm, truy vết bằng tay và làm một ví dụ có hướng dẫn trước lần thi độc lập. Nếu chưa học thì chuyển bài mới sang khung học và thi bằng dạng đã biết. Tuần 20–24 luyện đề lạ, không chạy số lượng.

| Chỉ sau khi nắm được | Bài mở rộng |
|---|---|
| Chuỗi, bảng băm và cửa sổ trượt | #151 #128 #560 #438 #567 #76 |
| Ngăn xếp, danh sách liên kết và tìm kiếm nhị phân | #739 #146 #33 #153 |
| Cây, quy hoạch động và greedy | #236 #322 #300 #134 #57 |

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
