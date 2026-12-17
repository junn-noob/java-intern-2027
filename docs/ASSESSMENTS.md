# Thi thực hành Java Backend

[Trang chính](../README.md) · [Luật chấm](RULES.md) · [Sổ kết quả](PROGRESS.md) · [Đặc tả dự án](ENTERPRISE_WORKPLACE_GUIDE.md)

**Đây là khung ra đề công khai.** Mentor thay dữ kiện, chọn lỗi và giữ riêng hai ca kiểm tra trong phạm vi hợp đồng. Không ra câu đánh đố ngoài phần đã học. Khi tự thi, chốt đề và đồng hồ trước khi xem code. Mọi yêu cầu về hai ca ẩn áp dụng quy trình tự kiểm ở luật 10 nếu không có người chấm. Không lấy lại ví dụ công khai làm đề lạnh.

## E0 · Mở khóa Day 7

**45 phút** gồm 15 phút vấn đáp và 30 phút live-code. Không tra cứu, không hint, không mở bài cũ. Mentor hỏi từng câu, chờ người học trả lời xong mới chuyển câu. Chưa công bố đáp án khi còn thi.

| Câu | Năng lực cần kiểm tra bằng dữ kiện mới |
|---|---|
| 1 | Vẽ trạng thái biến cục bộ và đối tượng khi hai biến cùng giữ một tham chiếu |
| 2 | Dự đoán kết quả khi hàm thay đổi thuộc tính rồi gán lại tham số |
| 3 | Phân biệt so sánh giá trị và đồng nhất đối tượng với hai chuỗi lấy từ hai nguồn |
| 4 | Chọn interface hay lớp trừu tượng khi thêm loại thanh toán mới |
| 5 | Nêu một phản ví dụ về thay thế lớp cha bằng lớp con từ Day 4 |
| 6 | Chỉ ra một phụ thuộc có thể thay bằng đối tượng giả để kiểm thử |
| 7 | Phân tích trường hợp sao chép mảng vẫn làm lộ trạng thái bên trong |
| 8 | Xác định điều kiện để hai con trỏ được bỏ qua một ứng viên an toàn |
| 9 | Truy vết biên trái của cửa sổ trượt khi ký tự lặp xuất hiện lần thứ ba |
| 10 | Chọn một lời khẳng định trong nhật ký Day 6, thiết kế thí nghiệm có thể bác bỏ nó |

**Live-code.** Mentor ra một biến thể mới của Two Pointers hoặc Sliding Window, ghi rõ miền đầu vào, kích thước, kết quả khi không có nghiệm, cách xử lý đồng hạng và độ phức tạp yêu cầu. Ví dụ luyện trước thi là tìm vị trí bắt đầu sớm nhất của đoạn không lặp dài nhất trong chuỗi ASCII. Khi thi phải đổi yêu cầu, không chỉ đổi chuỗi mẫu.

**E0 đạt khi** đúng ít nhất 8/10 câu có giải thích, biên dịch được trong 30 phút, đúng ca chính, ba ca biên tự viết và hai ca ẩn, nêu đúng bất biến và Big-O theo đề. Không dùng điểm vấn đáp bù code. Ghi số câu, thời gian, file và kết quả từng ca. Chỉ E0 dùng chuẩn này. Khi có người chấm, PASS mở Day 7. Khi tự học, cần SELF đủ chuẩn cùng một lượt kiểm tra chéo đạt để mở tạm Day 7 theo [quy trình PROVISIONAL](RULES.md). Lượt kiểm tra chéo E0 là một bài code mới, gồm cả thuyết minh trong 30 phút, không phải thi lại 10 câu. Trượt thì áp dụng quy trình thi lại ở [luật](RULES.md).

## Sau E0 · Ba ticket đầu tiên

Tuần 1 tập trung Day 7. Day 8–9 thuộc tuần 2. Mỗi Day là một ticket có thể kéo dài qua nhiều buổi.

### Day 7 · Phí chuyển tiền và dữ liệu sai

Tạo `GiaiDoan1/day07/` sau khi qua E0. Một yêu cầu chuyển tiền gồm mã người gửi, mã người nhận, số tiền VND dạng chuỗi và thời điểm do đồng hồ truyền vào cung cấp. Với tài khoản thường thu 1.000 ₫, tín dụng thu 4% làm tròn một lần đến đồng theo HALF_UP. Trả về tiền gốc, phí, tổng ghi nợ và thời điểm UTC. Chưa cần ghi DB.

- Làm rõ trước khi viết code cách xử lý ID trống, hai ID trùng, định dạng và giới hạn tiền. Dùng quy ước ở [hợp đồng Wallet](ENTERPRISE_WORKPLACE_GUIDE.md#wallet). Chỉ bài Day 7 và mã cũ có phí tín dụng.
- Lập bảng kỳ vọng cho 100.000 ₫ ở cả hai loại, 12 ₫ và 13 ₫ tín dụng, 0, số âm, phần lẻ, chuỗi rỗng, `null`, số vượt trần và mã trùng. Với 4%, hai giá trị 12 và 13 nằm hai phía của ngưỡng làm tròn.
- Viết bộ test chạy bằng JDK, có lỗi thì tiến trình trả mã khác 0. Không lấy chính hàm cần thử để tính kỳ vọng. Cố định đồng hồ. Không gán 0 hoặc `UNKNOWN` thay dữ liệu lỗi.
- Nộp test, lệnh chạy và phần giải thích 90 giây. Phân biệt lỗi định dạng, từ chối nghiệp vụ và lỗi đọc file, cách bảo toàn nguyên nhân. Khi còn thời gian, luyện `try-with-resources` trên file giả có một dòng lỗi.

### Day 8 · Trạng thái và tính bất biến

Dùng enum và record cho kết quả báo phí. Viết bảng chuyển trạng thái cho lệnh `NEW → ACCEPTED → POSTED` hoặc `NEW → REJECTED`. Lệnh kết thúc không được ghi sổ lần hai. Thử mọi cặp trạng thái, xử lý giá trị thiếu và theo dõi đối tượng lồng nhau có thể bị sửa. Đây là mô hình luyện Java, chưa phải trạng thái lưu trong DB.

### Day 9 · Điều tra mã cũ

Chạy [bộ kiểm tra](../README.md) sau khi đã dự đoán kết quả. Với U4, T6 và T10, ghi breakpoint, giá trị trước/sau, phương thức thật được gọi và sai khác đầu tiên. Tự tạo một ca mới trước khi sửa. Đọc cả [EdgeCaseTest](../GiaiDoan1/challenge04/EdgeCaseTest.java) và đối chiếu lời in ra với số dư thực. Chưa cần tất cả xanh trong Day 9.

<a id="legacy"></a>
## Hợp đồng của 20 ca công khai

Dùng [ReadinessCheck.java](../training/ReadinessCheck.java) làm bài nghiệm thu riêng. Giữ chữ ký công khai để chạy trên [bài chuỗi](../GiaiDoan1/day06/NoRepeatSubstring.java) và [dịch vụ cũ](../GiaiDoan1/challenge04/TransferService.java). Sửa bài trên nhánh học, không sửa checker để lấy điểm. Đối chiếu bản gốc qua Git tại `079f837`.

| Mã | Hợp đồng kiểm tra |
|---|---|
| U1–U3 | Null và rỗng trả 0. Ký tự lặp không đẩy ngược biên trái |
| U4–U6 | **Yêu cầu mở rộng** sang Unicode code point, không chuẩn hóa, không đếm theo cụm hiển thị. Đầu vào Unicode hợp lệ, không giới hạn 256 giá trị |
| T1–T5 | Chuyển thường, thiếu 1 ₫, 0 ₫, cùng đối tượng, tài khoản tiết kiệm chuyển đi |
| T6–T7 | Chuyển 100.000 ₫ từ nguồn có đúng 101.000 ₫, hoặc tín dụng có hạn mức đúng 104.000 ₫ và số dư 0. Phí chỉ tính một lần |
| T8–T9 | Từ chối 0 ₫ kể cả tín dụng. Hai object khác nhau có cùng mã ví vẫn là cùng tài khoản |
| T10–T11 | Đích từ chối trước khi ghi có thì trả false. Đích ném lỗi trước khi ghi có thì truyền tiếp đúng lỗi đó. Số dư và lịch sử hai bên phải như cũ |
| T12–T14 | Tín dụng đủ dư, tiết kiệm làm đích và số âm. Đích nhận đúng gốc, ghi nợ đúng tổng có phí |

**Giới hạn:** Đây là kiểm tra hành vi đơn luồng trong RAM, với số tiền mẫu biểu diễn được chính xác. Chưa chứng minh an toàn khi tiến trình chết, ghi đồng thời hay dùng số thập phân tùy ý. Hợp đồng legacy khác hợp đồng Wallet mới. E2 và E4 phải kiểm tra độc lập với DB thật.

## Kiểm tra tuần và E1–E5

### Chuẩn bị đề

- Trước khi tính giờ, chọn kỹ năng đã học, khóa phiên bản xuất phát, ghi điều kiện đầu vào, đầu ra quan sát được, cách chạy, điều kiện loại và hai ca bổ sung. Chỉ dùng dữ liệu giả. Kiểm tra sẵn JDK, dependency, image và kết nối DB. Lỗi môi trường ngoài phạm vi đề phải ghi nhận và hẹn lượt thay thế, không cấp điểm từ một lần chạy dở.
- Mỗi lượt gồm **35 phút bài mới** DSA hoặc SQL, **khối thực hành** theo bảng, **10 phút bảo vệ** và **15 phút thay đổi yêu cầu**. Trong phần bảo vệ, truy vết trong 90 giây, báo cáo bằng tiếng Anh 60 giây rồi trả lời phản biện. Không thêm đề thứ hai ngoài các khối đã chốt. Biến thể chỉ thay một điều kiện, phải kiểm thử lại.
- Phần đầu chỉ có đề, IDE và môi trường chạy. Khối thực hành dùng mã nền đã chốt và tài liệu API cục bộ cho phép trong đề. Không dùng trợ giúp AI. Việc dựng từ đầu các chức năng của cả chặng được làm trong tuần. Đến giờ thi chỉ xác minh chúng và giải quyết một thay đổi mới.
- Tách kết quả có sẵn khỏi bài thi. Ví dụ CI được kiểm tra trên commit bàn giao, còn thay đổi trực tiếp trong giờ phải có test chạy tại máy. Không chờ hàng đợi CI để tính thời gian làm bài. Ghi lại commit tương ứng và yêu cầu CI xanh trước khi chốt E3.

| Kỳ | Khối thực hành | Tổng | Phạm vi bắt buộc và yêu cầu thay đổi |
|---|---:|---:|---|
| Tuần thường | 45 phút | 105 phút | Một lỗi hoặc thay đổi nhỏ thuộc tuần. Trình diễn test bắt lỗi, sửa và viết mô tả PR. Chỉ kiểm tra các ca đã đến hạn |
| E1 · Java | 75 phút | 135 phút | 20/20 ca legacy, hai test riêng, Maven Wrapper chạy sạch. Thay một quy tắc phí trong module Wallet, chứng minh biên và lịch sử đúng trong RAM. Không thi khóa luồng ở E1 |
| E2 · PostgreSQL | 90 phút | 150 phút | Tìm một bản ghi lệch trên dữ liệu lạ bằng SQL. Dùng hai phiên kiểm tra mức cô lập đã học. Chèn lỗi giữa ghi nợ và ghi có, dùng kết nối mới xác minh rollback |
| E3 · API | 90 phút | 150 phút | Dựng app và DB sạch theo hướng dẫn, trình diễn năm tình huống của tuần 12, đổi một ràng buộc REST, cập nhật test và tài liệu. Kiểm tra khách chưa xác thực, chéo quyền, quyền kiểm toán, phân trang và CI. Chưa thi chống lặp |
| E4 · Sự cố | 90 phút | 150 phút | Kiểm tra bản triển khai thứ hai và kết quả tranh chấp ghi. Mentor chọn mất phản hồi, dịch vụ phụ bị treo hoặc lỗi cấu hình. Khoanh vùng bằng log, khôi phục, chạy lại và đối soát sổ cái |
| E5-A · Phỏng vấn | 60 phút | 120 phút | 35 phút đầu là DSA. Trong khối thực hành, sửa truy vấn và lỗi Java trên ví dụ lạ, đưa ra test, giải thích một quyết định và chứng minh một dòng CV |
| E5-B · Bàn giao | 90 phút | 150 phút | 35 phút đầu là SQL. Làm rõ một ticket thiếu dữ kiện trên mã lạ, viết test, sửa code, tiếp nhận một phản biện, bàn giao bằng tiếng Anh. Đề độc lập với E5-A |

### Hiệu chỉnh độ khó mà không sửa điểm

Khóa phạm vi trước kỳ thi. Đề E1 phải giải được bằng Java đã học, E2 bằng SQL và JDBC. Nếu đề cần công nghệ thuộc tuần sau, ghi cụ thể điều kiện sai phạm vi và thay bằng đề tương đương chưa xem. Không dùng lại đáp án đã lộ. Mọi lượt hợp lệ giữ nguyên [thang điểm](RULES.md).

**Chốt kết quả** — Ghi năm nhóm điểm, ca sai, phiên bản, thời gian thực và loại xác minh theo [sổ tiến độ](PROGRESS.md). E5 chỉ được ghi PASS khi cả E5-A và E5-B đều PASS. Một vòng còn PROVISIONAL thì giữ nhãn đó cho cả chặng nếu vòng còn lại đã đạt. Một vòng trượt phải thi lại đúng vòng trượt.
