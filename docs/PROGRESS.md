# Sổ tiến độ • junn-noob

[Trang chính](../README.md) · [Quy tắc](RULES.md) · [Đề thi](ASSESSMENTS.md)

## Mốc bàn giao 17/12/2026

**Tiếp theo — E0, chưa thi. Day 7 đang khóa.** Vị trí hiện tại lấy từ bản ghi hợp lệ mới nhất bên dưới. Khi đủ điều kiện, nối thêm dòng mở khóa và việc tiếp theo. Không sửa lại mốc bàn giao.

| Nhóm | Bằng chứng đã có | Chưa được xác nhận |
|---|---|---|
| Tiến độ | Day 1–6, Review 01, Challenge 01–04. Lần code gần nhất 03/11, cách mốc này 44 ngày | Khả năng làm lại sau gián đoạn |
| Java và OOP | Các bài về kế thừa, interface, SOLID, defensive copy, String | Giải thích bằng ví dụ mới. Không suy điểm mới từ điểm lịch sử |
| DSA và SQL | 9 mã DSA theo nhật ký trước v4.0, 0/15 bài SQL | 51 mã mới, truy vấn dữ liệu và biến thể độc lập |
| Tính đúng | JDK 21 biên dịch được 79 file Java cũ. Kiểm tra độc lập dưới đây là mốc kỹ thuật của mã, không phải điểm thi của người học | Chưa có bài sửa được chấm theo v4.0 |
| Công cụ, hệ thống | Repo có Git và các lớp chạy bằng main | Chưa thấy bằng chứng Maven, JUnit, SQL, Spring, CI, vận hành, teamwork thực tế hoặc phỏng vấn tiếng Anh trong bài nộp |

### Kiểm tra mở rộng trên mã gốc `079f837`

| Nhóm | Qua | Còn trượt | Điều tra trước |
|---|---:|---|---|
| Chuỗi | 3/6 | U4, U5, U6 | Bộ đếm 256 ô với chữ Đ, ký tự ngoài BMP và dấu tổ hợp |
| Chuyển tiền | 8/14 | T6, T7, T8, T9, T10, T11 | Biên phí, tín dụng 0 ₫, hai object cùng ID, lịch sử khi đích từ chối hoặc ném lỗi |
| Tổng | **11/20** | **9 ca** | Chạy lại theo [README](../README.md) sau khi biên dịch |

Một số ca là yêu cầu mở rộng. Không hồi tố điểm Day 6 hoặc Challenge 04. Tuyên bố cũ về tính nguyên tử chưa vượt T10–T11. Các dòng giải thích viết sẵn trong `EdgeCaseTest` có thể trái với giá trị thực vừa chạy. Không lấy chúng làm kết quả.

## Nhật ký v4.0 • chỉ nối thêm

Chưa có buổi được chấm. Chép mẫu sau cho mỗi buổi, mỗi lần thi và mỗi lần đính chính. Không tạo dữ liệu mẫu như thể đã học.

```text
Ngày, giờ Hà Nội / tuần / buổi / lượt thi / người chấm hoặc SELF
Mục tiêu và điều kiện nghiệm thu đã chốt
Phút thực / hỏi lạnh / bài DSA hoặc SQL / số hint / AI dùng ở đâu
Nhánh hoặc phiên bản / file / lệnh chạy / kết quả thực tế
Ca sai nhỏ nhất / kỳ vọng / thực tế / nguyên nhân / test chống tái phát
E0: số câu đúng, phút code, ca chính + biên + ẩn, bất biến và Big-O
Tuần hoặc E1–E5: A____ B____ C____ D____ E____ / tổng / điều kiện loại / bằng chứng
Kết luận: OPEN hoặc DONE cho buổi học, SELF hoặc FAIL hoặc PASS cho bài thi
Việc phải vá / hẹn 24 giờ / hẹn 7 ngày / đã trả nợ bằng chứng nào
Trạng thái sau buổi / được phép học gì tiếp
```

Cuối tuần ghi thêm số giờ thực, bài tự giải duy nhất, nợ quá hạn, ba câu phản biện, PR đã review, JD đã đọc và phần phải cắt nếu trễ. Nếu rời khóa rồi quay lại, mentor đọc kết quả gần nhất, kiểm tra nợ và áp dụng luật 4.
