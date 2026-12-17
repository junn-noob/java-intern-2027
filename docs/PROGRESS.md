# Sổ tiến độ • junn-noob

[Trang chính](../README.md) · [Quy tắc](RULES.md) · [Đề thi](ASSESSMENTS.md)

## Mốc bàn giao 17/12/2026

**Tiếp theo — E0, chưa thi. Day 7 đang khóa.** Vị trí hiện tại lấy từ bản ghi hợp lệ mới nhất bên dưới. Khi đủ điều kiện, nối thêm dòng mở khóa và việc tiếp theo. Không sửa lại mốc bàn giao.

| Nhóm | Bằng chứng đã có | Chưa được xác nhận |
|---|---|---|
| Tiến độ | Day 1–6, Review 01, Challenge 01–04. Lần code gần nhất 03/11, cách mốc này 44 ngày | Khả năng làm lại sau gián đoạn |
| Java và OOP | Các bài về kế thừa, interface, SOLID, defensive copy, String | Giải thích bằng ví dụ mới. Không suy điểm mới từ điểm lịch sử |
| DSA và SQL | 9 mã DSA theo nhật ký trước v4.0, 0/15 bài SQL | 51 mã mới, truy vấn dữ liệu và biến thể độc lập |
| Tính đúng | JDK 21 biên dịch được 79 file Java cũ. Kiểm tra độc lập dưới đây là mốc kỹ thuật của mã, không phải điểm thi của người học | Chưa có bài sửa được chấm từ khi tái khởi động |
| Công cụ, hệ thống | Repo có Git và các lớp chạy bằng main | Chưa thấy bằng chứng Maven, JUnit, SQL, Spring, CI, vận hành, teamwork thực tế hoặc phỏng vấn tiếng Anh trong bài nộp |

### Kiểm tra mở rộng trên mã gốc `079f837`

| Nhóm | Qua | Còn trượt | Điều tra trước |
|---|---:|---|---|
| Chuỗi | 3/6 | U4, U5, U6 | Bộ đếm 256 ô với chữ Đ, ký tự ngoài BMP và dấu tổ hợp |
| Chuyển tiền | 8/14 | T6, T7, T8, T9, T10, T11 | Biên phí, tín dụng 0 ₫, hai object cùng ID, lịch sử khi đích từ chối hoặc ném lỗi |
| Tổng | **11/20** | **9 ca** | Chạy lại theo [README](../README.md) sau khi biên dịch |

Một số ca là yêu cầu mở rộng. Không hồi tố điểm Day 6 hoặc Challenge 04. Tuyên bố cũ về tính nguyên tử chưa vượt T10–T11. Các dòng giải thích viết sẵn trong `EdgeCaseTest` có thể trái với giá trị thực vừa chạy. Không lấy chúng làm kết quả.

## Nhật ký v5.0 • chỉ nối thêm

Bản nâng cấp lộ trình không tạo kết quả học. E0 chưa thi ở mốc bàn giao. Chép mẫu cho mỗi lần học, thi hoặc đính chính. Đọc từ cuối lên để xác định trạng thái hiện tại.

```text
Ngày giờ Hà Nội / tuần / buổi / loại HỌC, LUYỆN hoặc THI / lượt
Ticket / yêu cầu đã chốt / dạng bài đã học
Phút thực / hỏi lại / DSA hoặc SQL / số gợi ý / AI đã hỗ trợ gì
Nhánh, commit hoặc bản nộp / lệnh / kỳ vọng / kết quả / test chống tái phát
Tiếng Anh: nguồn, số ý đúng nếu có kiểm tra, phần trình bày
Người review hoặc mô phỏng / ý kiến nhận được / thay đổi sau review
E0: đúng bao nhiêu câu, phút code, ca chính, biên, bổ sung, bất biến và Big-O
Tuần hoặc E1–E5: A____ B____ C____ D____ E____ / điểm / điều kiện loại
Xác minh: người chấm hoặc tự kiểm / liên kết lượt gốc và lượt kiểm tra chéo
Kết luận: OPEN, DONE (buổi học) hoặc FAIL, SELF, PROVISIONAL, PASS (thi)
Lỗi cần vá / hạn 24 giờ / hạn 7 ngày / bằng chứng trả nợ
Phần bị khóa / phần được học tiếp / trạng thái mới nhất
```

**Cuối tuần** — Ghi số giờ thực, số bài chính tự giải lần đầu, bài còn trợ giúp, kết quả 5 ý tiếng Anh và một bằng chứng review. Đính kèm mã hoặc đường dẫn riêng cho JD đã đọc, không lưu dữ liệu ứng viên nhạy cảm.

**Cuối mỗi cặp tuần hoạt động** — Tổng giờ hai tuần chia hai, thời gian hoàn tất ticket, lỗi tái diễn, hạng mục đã cắt, hạn bù và lý do. Dưới 18 giờ/tuần hoặc có nợ quá hạn thì áp dụng [chế độ thu gọn](ROADMAP.md). Với E5 ghi riêng A và B. Không đổi PROVISIONAL thành PASS chỉ vì đã qua thời gian.
