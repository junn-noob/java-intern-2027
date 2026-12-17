# Sổ tay kỹ thuật • Java Backend Hà Nội

[Trang chính](../README.md) · [Lộ trình](ROADMAP.md) · [Bài thi](ASSESSMENTS.md) · [JD gốc](HIRING.md)

Dùng từng mục khi làm ticket. Với mỗi quyết định, hãy trả lời **điều gì phải luôn đúng, cơ chế nào bảo vệ nó, và test nào sẽ thất bại nếu bỏ cơ chế đó?**

## 1. Học từ mã đang có

| Mã | Điểm cần sửa trong cách hiểu | Bài thực hành |
|---|---|---|
| [StringInternalsDemo](../GiaiDoan1/day06/StringInternalsDemo.java) | `==` kiểm tra đồng nhất tham chiếu. `intern()` có thể trả đối tượng chuẩn đã có. Không giả định thời điểm JVM tính hash. Một lần đo thời gian không chứng minh hệ số tăng tốc chung | Viết dự đoán trước khi chạy. Thay đổi nguồn tạo chuỗi và giải thích kết quả |
| [NoRepeatSubstring](../GiaiDoan1/day06/NoRepeatSubstring.java) | Đơn vị UTF-16, Unicode code point và ký tự hiển thị có thể khác nhau. Ví dụ cũ với `á` vẫn nằm dưới 256 | Nêu miền đầu vào trước khi hứa độ phức tạp. Truy vết trường hợp dấu tổ hợp và emoji |
| [BaseAccount](../GiaiDoan1/challenge04/BaseAccount.java) | Giá trị mặc định có thể che giấu tài khoản sai. Sao chép mảng chỉ sao chép các tham chiếu chứa trong đó | Sửa phần tử ở mảng đầu vào và đầu ra rồi kiểm tra trạng thái thật. Phân biệt phần tử bất biến với đối tượng còn thay đổi được |
| [CheckingAccount](../GiaiDoan1/challenge04/CheckingAccount.java) và [CreditAccount](../GiaiDoan1/challenge04/CreditAccount.java) | Chữ ký giống nhau không bảo đảm mọi nơi cùng hiểu tham số là tiền gốc hay tổng nợ | Vẽ bảng giá trị qua từng lần gọi, nhất là đúng hạn mức, thiếu 1 ₫ và dư 1 ₫ |
| [TransferService](../GiaiDoan1/challenge04/TransferService.java) | Phép đánh giá ngắn mạch dừng bước tiếp theo khi kết quả sai. Nó không tự hoàn tác bước trước | Nêu trạng thái hai ví và lịch sử ở từng điểm lỗi. So sánh hỏng trong RAM với rollback khi dùng DB |
| [AmlDetector](../GiaiDoan1/challenge04/AmlDetector.java) | Thuật toán yêu cầu dữ liệu đã sắp xếp. So sánh chính xác tổng số thực cần xem lại miền giá trị | Viết hợp đồng và thử đầu vào đảo thứ tự, số âm, giá trị lặp và số thập phân |

## 2. Kiến thức bắt buộc phải dùng được

Học theo phạm vi tuần trong [lịch](ROADMAP.md). Một kỹ năng ở phần này chỉ thành điều kiện thi khi đã đến mốc. Chẳng hạn, E1 kiểm tra tính đúng trong một luồng. Tranh chấp giữa nhiều giao dịch thuộc tuần 16.

### Java, mô hình dữ liệu và kiểm thử

- **Kiểu dữ liệu.** Với tiền, chuyển từ chuỗi hợp lệ hoặc đơn vị nguyên sang `BigDecimal`. Chốt scale, thời điểm làm tròn và quy tắc làm tròn. So sánh `1.0` với `1.00` bằng `equals` và `compareTo`, rồi thử làm khóa Map. Trong Wallet, chọn `NUMERIC(19,0)` cho VND và từ chối phần lẻ trước khi ghi. Lưu thời điểm bằng `Instant`, truyền `Clock` để test qua nửa đêm.
- **API trong Java.** Bảo vệ bất biến ngay khi tạo object. Dùng enum cho trạng thái đóng, record cho dữ liệu giá trị, interface tại nơi cần thay thế hành vi. Record không làm một List lồng trong nó bất biến. Phân biệt `Optional` cho kết quả tìm kiếm với lỗi không thể đọc DB.
- **Collections.** Chọn List cho thứ tự, Set kiểm tra trùng, Map tra theo ID, Deque cho hàng đợi, heap cho top-k. Giải thích bằng mẫu đọc/ghi và bộ nhớ. Tái hiện lỗi thay đổi thuộc tính tham gia `hashCode` sau khi đưa khóa vào Map. Tránh dùng kích thước bucket hay hệ số cấp phát của một JDK như cam kết API.
- **Ngoại lệ.** Giữ nguyên nguyên nhân khi bọc lỗi. Phân biệt lỗi kiểm tra được lúc biên dịch với lỗi runtime. Người gọi cần biết có được thử lại không. Dùng `try-with-resources` khi sở hữu tài nguyên. Đóng connection của pool để trả lại pool.
- **Đồng thời.** Phân biệt visibility và atomicity. Thử hai luồng cùng đọc số dư trước khi ghi. Chỉ thay Map bằng ConcurrentHashMap hoặc đánh dấu volatile không biến chuỗi kiểm tra rồi trừ tiền thành một giao dịch. Dùng barrier/latch, giới hạn thời gian chờ và thu lỗi từ mọi tác vụ. Không dùng sleep làm bằng chứng.
- **Build và test.** Từ tuần 2, tạo module Maven Java 21 kèm Wrapper cho Windows và Linux, không đặt bài cũ vào module mới. Chốt phiên bản khi tạo. JUnit cho nghiệp vụ và test tham số. Mockito mô phỏng biên ngoài. Kiểm tra câu SQL, ràng buộc, rollback bằng PostgreSQL thật với DB test riêng. Ghi số test thực chạy, kiểm tra cả trường hợp báo thành công vì không tìm thấy test.

Tài liệu gốc — [String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) · [BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html).

### PostgreSQL và Spring

| Vấn đề hay bị hỏi | Cơ chế cần giải thích | Bằng chứng cần nộp |
|---|---|---|
| JOIN làm tăng tổng tiền | Một giao dịch có nhiều bút toán. Cộng tiền gốc sau JOIN sẽ lặp | Seed một giao dịch ba dòng, truy vấn sai và đúng cùng bảng kỳ vọng |
| Truy vấn lịch sử chậm | So điều kiện lọc và thứ tự sắp xếp với thứ tự cột index. Khi đọc phần lớn bảng, quét tuần tự có thể hợp lý | `EXPLAIN (ANALYZE, BUFFERS)` trên SELECT với cùng dữ liệu trước/sau. Đọc actual rows, loops, sort và buffers |
| Dirty read | PostgreSQL xử lý Read Uncommitted như Read Committed. Ở Repeatable Read, PostgreSQL cũng ngăn phantom read | Phiên A cập nhật chưa commit. Phiên B đọc trước và sau commit ở hai mức. Ghi thời điểm bắt đầu snapshot và kết quả. Không yêu cầu tạo dirty read trên PostgreSQL |
| Hai giao dịch cùng hợp lệ riêng lẻ | Chọn khóa dòng theo thứ tự ID cố định, cập nhật có điều kiện hoặc version. Chỉ ra cách phát hiện thất bại và phạm vi thử lại | Thử hai chiều A→B, B→A và cùng nguồn. Đọc lại bằng connection mới. Không chỉ kiểm tra số phản hồi HTTP |
| Có annotation nhưng không rollback | Ở chế độ proxy mặc định, gọi nội bộ không đi qua proxy để mở ranh giới mới. Nếu đã có transaction bên ngoài, nó vẫn có thể tồn tại. Mặc định RuntimeException và Error kích hoạt rollback, checked exception cần quy tắc phù hợp | So sánh gọi qua bean, gọi nội bộ và lỗi bị bắt mất. Kiểm tra DB sau khi phương thức đã kết thúc, tránh để transaction của test che lỗi |
| N+1 và phân trang | Truy cập lazy trong vòng lặp có thể phát sinh thêm query. Thử projection, fetch plan hoặc lấy ID một trang rồi truy vấn chi tiết. Tránh nhân dòng khi fetch collection | Ghi số query cho trang 1 và 20 dòng, so ID và thứ tự khi timestamp trùng |

Tài liệu gốc — [PostgreSQL isolation](https://www.postgresql.org/docs/current/transaction-iso.html) · [Spring proxy](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html) · [Spring rollback](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).

<a id="wallet"></a>
## 3. Wallet • Hợp đồng dự án thực hành

Dự án mô phỏng với dữ liệu giả. Đây là bài tập nội bộ, không xử lý tiền thật. Làm một ứng dụng có các phần tách rõ trách nhiệm. Không cần tách microservice. Mục tiêu là **một giao dịch đúng từ đầu vào tới sổ cái**, kể cả khi mất phản hồi.

### Bốn mốc giao cùng một sản phẩm

| Mốc | Dùng được đến đâu | Chưa tuyên bố |
|---|---|---|
| E1 → E2 | Tách chính sách phí và kiểm tra trong RAM. Sang JDBC, giữ nguyên kỳ vọng và dùng DB thật để kiểm tra rollback | API, tải đồng thời |
| Demo tuần 12 | Hai ví người dùng và một ví phí, chuyển và đọc theo ID, xác thực, từ chối sai chủ và dữ liệu sai. Dùng request đơn, mã hóa dữ liệu mẫu phù hợp, có lệnh tạo lại DB thử | Chống gửi lặp, triển khai thật |
| E3 tuần 14 | Thêm lịch sử phân trang, phân quyền kiểm toán, OpenAPI, Compose, CI và README để máy khác chạy được | Khả năng chịu tải hay khôi phục khi mất phản hồi |
| E4 tuần 19 | Chống ghi trùng, xử lý tranh chấp, triển khai lần hai, sự cố giả lập, đối soát và đo tải lặp được | Vận hành tiền thật hoặc đạt tiêu chuẩn ngân hàng |

### Phạm vi và quy ước

- Một chủ có thể có nhiều ví. Mỗi ví có ID duy nhất, chủ, loại, số dư mở và số dư hiện hành. ID dài 1–64 ký tự ASCII chữ, số hoặc dấu gạch ngang. Ví phí do hệ thống quản lý, không cho người dùng chỉ định làm nguồn hay đích.
- Chỉ chuyển giữa hai ví người dùng đang hoạt động có ID khác nhau. Tiền đầu vào là chuỗi 1–12 chữ số ASCII, không dấu, không số 0 đầu, giá trị từ 1 đến 999.999.999.999 ₫. Không tự ép số âm, số lẻ, ký pháp khoa học hay khoảng trắng. Chặn tràn khi tính và khi ghi cả hai phía.
- Phí 1.000 ₫ mỗi giao dịch thành công. Không thấu chi. Số dư vừa bằng tiền gốc cộng phí thì được chuyển. Nguồn bị trừ tổng, đích nhận gốc, ví phí nhận phí. Tổng ba thay đổi bằng 0. Bản dự án không có thẻ tín dụng.
- Mỗi giao dịch đã ghi sổ có đúng ba bút toán bất biến, một cho mỗi vai trò. Số dư hiện hành bằng số dư mở cộng tổng các bút toán có dấu. Giao dịch thất bại không để lại bút toán hay thay đổi số dư. Nhật ký lỗi vận hành tách khỏi sổ cái.
- Từ tuần 15, khóa chống lặp theo cặp **danh tính đã xác thực và Idempotency-Key**. So sánh payload nghiệp vụ gồm nguồn, đích và gốc sau kiểm tra. Cùng khóa, cùng payload đã thành công trả lại ID và kết quả gốc. Cùng khóa đã thành công, khác payload trả 409. Người khác không được đọc kết quả cũ. Quyền phải kiểm tra lại khi phát lại.
- Hai yêu cầu cùng khóa đang chạy chỉ được ghi sổ một lần. Yêu cầu đến sau có thể đợi có giới hạn hoặc nhận 409 kèm mã `IN_PROGRESS`. Gửi lại sau khi giao dịch đầu hoàn thành phải lấy được kết quả. Khóa đã thành công được lưu suốt bài tập, yêu cầu thất bại trước commit không chiếm khóa vĩnh viễn.
- Dữ liệu tối thiểu gồm ví, giao dịch, bút toán và bản ghi chống lặp. Đặt khóa, ràng buộc và chỉ mục có lý do. Có thể lưu ghi nhận chống lặp cùng giao dịch. Nếu thử S13, tạo bảng yêu cầu thô riêng, không tháo ràng buộc khỏi hệ thống chính.

### Dữ liệu chuẩn cho người review

Mỗi dòng dưới chạy từ trạng thái đầu **A = 101.000, B = 50.000, ví phí = 0**. Người gọi sở hữu A. Dòng gửi lại gồm cả lần gọi đầu thành công.

| Ca | Kết quả mong đợi | A | B | Phí | Số bút toán mới |
|---|---|---:|---:|---:|---:|
| Chuyển 100.000 | 201 | 0 | 150.000 | 1.000 | 3 |
| Chuyển 100.001 | 409 thiếu tiền | 101.000 | 50.000 | 0 | 0 |
| Chuyển 0 hoặc về A | 400 | 101.000 | 50.000 | 0 | 0 |
| Người khác dùng A làm nguồn | 403 | 101.000 | 50.000 | 0 | 0 |
| Lỗi giả lập ngay sau ghi nợ | 500, rollback | 101.000 | 50.000 | 0 | 0 |
| Gửi lại cùng khóa và 100.000 | 201 rồi 200, cùng ID | 0 | 150.000 | 1.000 | 3 |
| Cùng khóa, đổi 100.000 thành 1 | 201 rồi 409 | 0 | 150.000 | 1.000 | 3 |

**Từ tuần 16 · Kiểm thử cạnh tranh khác bộ trên.** Khởi tạo A = 505.000, B = 0, phí = 0. Cho 20 yêu cầu chuyển 100.000 cùng xuất phát với 20 khóa khác nhau, không lỗi hạ tầng. Cần đúng 5 thành công và 15 từ chối thiếu tiền. Sau cùng A = 0, B = 500.000, phí = 5.000, tổng 15 bút toán. Lặp lại trên dữ liệu mới. Đổi sang một khóa chung, chỉ một giao dịch được ghi.

### API, an toàn và vận hành

| Giao diện | Hợp đồng cần giữ |
|---|---|
| `POST /transfers` | DTO chỉ có nguồn, đích, tiền gốc. Máy chủ lấy chủ thể từ xác thực và tự tính phí. Bắt buộc header khóa chống lặp từ tuần 15 |
| `GET /transfers/{id}` | Chủ ví tham gia hoặc người có quyền kiểm toán mới được đọc. Người ngoài và ID không có đều nhận 404. Ẩn dữ liệu không cần thiết |
| `GET /wallets/{id}/entries` | Kiểm tra quyền từng ví, giới hạn kích thước trang, thứ tự ổn định theo thời điểm và ID. Cursor phải gắn đúng phạm vi |
| Hợp đồng lỗi | Khách chưa xác thực nhận 401. Lỗi trả mã ổn định và mã truy vết, không trả stack trace, SQL, dữ liệu nhạy cảm. Kiểm thử từng vai trò cả chiều cho phép và từ chối |

Dùng Spring Security, chọn một cơ chế xác thực được framework hỗ trợ. Giải thích cookie, CSRF, CORS theo cách client thực sự gửi thông tin đăng nhập. Nếu tự lưu mật khẩu phải dùng bộ mã hóa mật khẩu thích ứng được hỗ trợ. Không tự viết mật mã. SQL dùng tham số, tên cột sắp xếp phải thuộc danh sách cho phép. Kiểm tra đầu vào ở biên và bất biến ở tầng nghiệp vụ.

Log theo mã truy vết, mã thao tác, thời gian, kết quả và độ trễ. Không ghi token, mật khẩu, nội dung request thô hay định danh nhạy cảm. Dùng dữ liệu mẫu và kiểm tra log cả khi lỗi. Đọc thêm [OWASP Authorization](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html) và [OWASP Logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html).

Từ tuần 18, dùng một dịch vụ thông báo giả lập. Thông báo ra ngoài chỉ thực hiện sau khi chốt dữ liệu. Đặt timeout kết nối và đọc, ngân sách retry, mã chống lặp và cách xử lý khi dịch vụ ngừng. Thử tiến trình dừng ngay sau commit. Nếu cần giao thông báo bền vững, giải thích việc ghi đồng thời sự kiện chờ gửi và giao dịch trong DB. Không mặc định broker tự giải quyết ghi trùng.

## 4. Bàn giao ticket

1. **Đọc trong 30 phút.** Mở README, build, migration và test. Theo một luồng từ điểm vào đến thay đổi dữ liệu. Vẽ sequence khi có từ hai bên ghi hoặc có retry.
2. **Tái hiện.** Ghi input giả nhỏ nhất và khác biệt mong đợi/thực tế. Đọc chuỗi nguyên nhân và frame đầu tiên liên quan tới code của mình. Dùng breakpoint hoặc log có phạm vi. Chạy test đỏ trên bản gốc.
3. **Sửa và review.** Kiểm tra `git status --short`, `git diff`, `git diff --cached` và diff với nhánh gốc. Xử lý xung đột trên nhánh tập, chạy lại test. Không đưa bí mật vào Git, kể cả dữ liệu seed.
4. **Chạy lại.** Từ khi có Wrapper, tại thư mục dự án dùng `.\mvnw.cmd verify` trên Windows hoặc `./mvnw verify` trên Linux. Từ E3, chuẩn đầu ra là `docker compose up --build` dựng app và PostgreSQL. Phải có hướng dẫn biến môi trường, health, dữ liệu mẫu và smoke test. Đây là yêu cầu tương lai, repo hiện tại chưa có module này.
5. **Điều tra vận hành.** Kiểm tra bằng `docker compose ps`, `docker compose logs --tail 100` và `curl -i` trên môi trường thực hành. Phân biệt sai URL, cấu hình, cổng bận, DB chưa sẵn sàng và lỗi nghiệp vụ. Nêu cách quay lại phiên bản tương thích với schema mà không xóa dữ liệu.

### Bài tập làm việc nhóm và triển khai

| Tuần | Việc phải tự làm | Bằng chứng |
|---|---|---|
| 2, 5 | Tìm một PR có phần giải thích và test từ dự án được phép đọc. Dự đoán lỗi trước khi đọc diff. Đề nghị một bạn chạy bản của mình | Liên kết PR, nhận xét kỹ thuật, test kiểm chứng, kết quả người khác chạy hoặc ghi rõ tự chạy |
| 11–14 | Đưa README cho một người chưa biết dự án. Người nhận chỉ dùng hướng dẫn để chạy và tạo giao dịch. Đổi một yêu cầu theo phản hồi | Điểm bị kẹt, thay đổi tài liệu, kiểm tra lại từ DB trống. Nếu tự kiểm thì dùng bản sao sạch, không dùng biến môi trường ngầm của IDE |
| 17–19 | Triển khai một bản đã gắn mã phiên bản sang Linux tách biệt. Dùng DB thử, biến môi trường và cổng riêng. Kiểm tra health, chạy smoke test, mô phỏng sai cấu hình, đọc log và quay lại bản tương thích | Tên môi trường và phiên bản, lệnh dựng, mốc phát hiện và khôi phục, trước/sau đối soát. Không để lộ bí mật. Chứng minh dữ liệu còn nguyên sau khi thay app |
| 22 | Trên bản sao luyện tập, hai nhánh sửa cùng một quy tắc. Hợp nhất sao cho cả hai yêu cầu hợp lệ vẫn được bảo toàn. Đọc phản hồi và bảo vệ hoặc sửa phương án | Hai ca hồi quy và diff cuối. Ghi rõ người phản biện, hoặc ghi “mô phỏng” nếu tự đóng hai vai |

Ưu tiên ít nhất một lượt review thật trước E3 và một lượt trước E5. Khi chưa có cộng tác viên, lưu phần mô phỏng làm bài tập. Không ghi vào CV là đã làm việc nhóm hoặc triển khai cloud chỉ vì đã chạy container trên máy mình. Không gửi mã cho bên ngoài nếu chưa được phép.

### Mẫu PR bằng tiếng Anh

```text
Problem and acceptance criteria
Observed failure and smallest reproduction
Change, rejected alternative and trade-off
Tests, exact commands, expected and actual results
Data impact, monitoring and rollback
Remaining risk and reviewer question
```

**Ví dụ báo lỗi cho nhóm** — “Với A có 101.000 ₫, chuyển 100.000 ₫ bị từ chối. T1 qua, T6 trượt. Em đã xác nhận tiền đầu vào đúng ở service. Em sẽ kiểm tra giá trị truyền qua hai lần gọi kiểm tra hạn mức và bổ sung test thiếu 1 ₫.”
