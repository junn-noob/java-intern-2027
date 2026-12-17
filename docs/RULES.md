# Kỷ luật học và thi • v5.0

[Trang chính](../README.md) · [Lịch](ROADMAP.md) · [Đề thi](ASSESSMENTS.md) · [Sổ tiến độ](PROGRESS.md)

**Khi học, được hỏi đến khi hiểu. Khi thi, tự làm từ đầu và chịu trách nhiệm về kết quả.** Đây là ngưỡng rèn luyện nội bộ. Mỗi lần chấm phải chỉ ra file, ca thử, kết quả hoặc lời giải thích cụ thể.

## I. Quản lý một tuần

1. **Chốt phạm vi.** Trước khi mở IDE, ghi ai dùng, kết quả mong đợi, điều kiện từ chối, dữ liệu phải giữ nguyên và cách kiểm tra. Chỉ thay yêu cầu ở phần biến thể đã dành thời gian riêng. Hỏi làm rõ đề luôn được phép.
2. **Sáu buổi, một ngày nghỉ.** Năm buổi học, mỗi buổi 210 phút gồm 10 phút hỏi lại, 35 phút luyện bài, 110 phút làm ticket và test, 30 phút tiếng Anh, 25 phút review, ghi sổ hoặc đọc JD. Buổi thứ sáu dành tối đa 150 phút thi, 30 phút tiếng Anh, 30 phút kiểm toán. Thời gian thi còn dư dùng để sửa lỗi. Không tính buổi nghỉ thành buổi học.
3. **Kiểm tra đầu buổi.** Sau E0, mỗi buổi học hỏi ba câu gần nhất và hai câu cũ, tối đa 90 giây/câu. Từ 4/5 kèm lý do đúng thì tiếp tục. Dưới 4/5 dùng 20 phút đầu khối ticket vá lỗi, hỏi lại hai tình huống mới. Nếu chưa đúng cả hai, chỉ khóa phần phụ thuộc. Vẫn làm được SQL, tiếng Anh, đọc mã hoặc ticket khác không phụ thuộc.
4. **Theo dõi lỗi.** Ghi lỗi làm sai kết quả hoặc cần trợ giúp. Làm lại sau 24 giờ, đổi dữ kiện sau 7 ngày, trùng ngày nghỉ thì dùng buổi học kế tiếp. Gộp lỗi cùng nguyên nhân. Dùng khung luyện và phần dự phòng trước khi thêm bài mới. Nợ quá hạn chặn nghiệm thu đúng kỹ năng liên quan.
5. **Cắt tải có thứ tự.** Dưới 18 giờ/tuần tính trung bình hai tuần thì dùng [chế độ thu gọn](ROADMAP.md). Sau ba buổi vắng ngoài kế hoạch liên tiếp, làm một biến thể 30 phút về kỹ năng gần nhất trước khi mở phần phụ thuộc. Không thi lại cả chương trình vì một lần vắng.

## II. Ba chế độ làm bài

6. **HỌC — lần đầu gặp dạng mới.** Dự đoán một ví dụ, đọc tài liệu, vẽ trạng thái và thử cách đơn giản. Được xem bài mẫu khác và hỏi có hướng dẫn. Sau 45 phút chưa có tiến triển phải đổi cách tiếp cận hoặc báo vướng. Không kết luận trượt vì chưa giải được trong 35 phút. Đóng tài liệu, tự viết lại và ghi là có hỗ trợ.
7. **LUYỆN — đã biết nguyên lý.** Tự thử trước. Với dạng quen được một gợi ý định hướng, với ticket tích hợp nhiều lớp được hai gợi ý, lần hai là phản ví dụ. Cần thêm hỗ trợ thì chuyển về HỌC. Kẹt 30 phút phải báo mục tiêu, kết quả thực, điều đã thử và giả thuyết. Bài có gợi ý không tính là tự giải.
8. **THI — đề mới thuộc dạng đã học.** Tắt mọi tính năng AI sinh hoặc tự hoàn thiện mã. Cấm AI giải bài, tìm lời giải, gợi ý thuật toán, xem bài cũ và dùng lại dữ liệu đã thuộc. DSA hoặc SQL 35 phút, riêng E0 theo [đề riêng](ASSESSMENTS.md). Hết giờ lưu bản nộp ngay. Không kéo dài đồng hồ để sửa. Nếu yêu cầu lời giải khi đang thi thì kết thúc lượt, ghi FAIL và chuyển về HỌC.
9. **Bảo vệ bài nộp.** DSA phải nêu điều kiện đúng, độ phức tạp và ba ca biên. SQL phải có seed, bảng kỳ vọng và kết quả thực. Từ kiểm tra tuần trở đi, truy vết đoạn được chọn trong 90 giây, sau đó tự sửa biến thể 15 phút. Không làm được một trong hai thì trượt.

## III. Điều kiện kỹ thuật không được bù điểm

10. **Hai ca bổ sung.** Người chấm giữ kín một ca biên và một ca đối kháng trong hợp đồng, ví dụ lặp yêu cầu hoặc hỏng giữa hai lần ghi. Nếu tự thi, dùng dữ liệu mới sau khi chốt bài, so với bảng kỳ vọng tính độc lập hoặc cách giải tham chiếu đơn giản. Ghi rõ tự kiểm. Biết trước bài mẫu không được gọi là qua test ẩn.
11. **Bắt được lỗi rồi mới sửa.** Có ca tái hiện đỏ trên bản gốc và xanh sau sửa. Với tính năng mới, xác minh test phát hiện được một thay đổi sai chủ động trên bản sao. Thêm một ca riêng ngoài bộ mẫu. Cấm bỏ test, nới điều kiện hoặc dùng chính hàm cần kiểm tra để tạo đáp án.
12. **Loại ngay** nếu sai tiền, ghi trùng trong phạm vi đã cam kết, mất lịch sử, thiếu rollback, truy cập sai quyền, lộ bí mật, ghép input vào SQL, nuốt lỗi hoặc làm giả bằng chứng. Dừng sử dụng dữ liệu thật, báo ngay khi có nguy cơ rò rỉ. Không cho điểm để bù lỗi nghiêm trọng.
13. **Đo và chạy lại.** Chỉ tuyên bố cải thiện khi có môi trường, dữ liệu, lệnh và kết quả trước/sau cùng điều kiện. Ghi cả số lỗi và đối soát sau tải. Mỗi lần nghiệm thu dùng đúng phiên bản nộp, DB thử riêng và bản build sạch. Test không thực chạy không được tính xanh.
14. **Dùng AI có trách nhiệm.** Ngoài giờ thi được dùng AI để học khái niệm hoặc phản biện sau khi đã ghi giả thuyết. Với mã có AI hỗ trợ, nộp lựa chọn giữ hay bỏ, cách kiểm chứng và tự làm biến thể không trợ giúp. Không gửi bí mật, dữ liệu khách hàng hoặc mã nội bộ cho dịch vụ ngoài.

## IV. Kỹ năng làm việc

15. **Git và review.** Từ Day 7 mỗi ticket một nhánh, diff nhỏ, tên và commit tiếng Anh, PR nêu cách kiểm tra và hoàn tác. Mỗi tuần đọc một đoạn mã không do mình vừa viết, lần từ điểm vào tới thay đổi trạng thái. Mỗi chặng chủ động tìm một lượt review từ người khác, giữ lại nhận xét và phản hồi. Thiếu người phối hợp thì làm trên mã nguồn mở được phép, ghi là mô phỏng.
16. **Tiếng Anh mỗi buổi.** Nghe 10 phút, đọc tài liệu hoặc log 10 phút, nói hoặc viết 10 phút. Buổi thứ sáu dùng ngữ liệu mới. Ghi 5 ý đối chiếu với transcript hoặc tài liệu, đúng ít nhất 4 ý và báo cáo lỗi trong 60 giây. Thiếu thì luyện lại buổi sau. Từ E3 bàn giao README dự án và ví dụ API bằng tiếng Anh.
17. **Sát kỳ tuyển.** Mỗi tuần hoạt động tìm và đọc ba JD phù hợp còn hạn nếu có, ghi điều kiện loại, kỹ năng và liên kết bằng chứng. Không kéo dài tìm kiếm để đủ số. Nộp ngay khi đủ điều kiện. Sau vòng thật, ghi kỹ năng yếu và lịch vá trong 24 giờ, không lưu đề mật.
18. **Nhật ký trung thực.** Ghi cả lần trượt. Chỉ nối thêm kết quả hoặc đính chính. Không suy đoán người học đã tắt AI, tự bấm giờ hay có reviewer thật. Không sửa điểm cũ. Người chấm chỉ công nhận điều đã quan sát hoặc kiểm tra độc lập được.

## Chấm kiểm tra tuần và E1–E5

Buổi học thường ghi `DONE` khi giao được phần đã hẹn, kiểm tra được và đã ghi nợ. Nếu thiếu thì `OPEN`. Tuần thi chặng dùng kết quả kỳ thi thay bài tuần. E0 có chuẩn riêng và tuần 8 không có bài tuần.

Mỗi ô đạt **5 điểm** hoặc **0**, không có điểm cảm tính. Ghi chuỗi 4 bit từ trái sang phải cho từng hàng, kèm file, test hoặc câu trả lời làm bằng chứng. Thiếu bằng chứng tính 0.

| Nhóm | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| A · Nghiệp vụ | Hỏi rõ điều kiện thiếu hoặc xác nhận phạm vi nếu đề đã đủ | Nêu được bất biến | Đúng luồng chính | Đúng hai ca bổ sung theo luật 10 |
| B · Code | Dễ đọc, tên rõ | Ranh giới trách nhiệm hợp lý | Xử lý lỗi đúng hợp đồng | Giải thích được chi phí và đánh đổi |
| C · Kiểm thử | Có test tự chạy | Test âm và biên | Test bắt đúng lỗi trên bản cũ hoặc bản cố ý gây lỗi | Chạy lại sạch, không phụ thuộc thứ tự |
| D · Độc lập | Giải đề mới đúng giờ | Nêu giả thuyết và kiểm chứng | Truy vết code trong 90 giây | Qua biến thể 15 phút |
| E · Bàn giao | Diff và PR gọn | Lệnh chạy, dữ liệu mẫu đủ | Báo cáo tiếng Anh đúng ý | Nêu giới hạn và cách hoàn tác |

**Phải qua cả ba lớp kiểm tra**

1. **Điểm.** Tuần thường, E1 và E2 cần ít nhất **85/100**. E3, E4, E5-A, E5-B cần ít nhất **90/100** cho từng lượt. Mỗi nhóm phải đạt ít nhất 15/20. Hai vòng E5 không bù cho nhau.
2. **Tiêu chí bắt buộc.** A3, A4, B3, C1, C4, D1, D3 và D4 phải đạt. Thiếu dù chỉ một tiêu chí là FAIL.
3. **Điều kiện bên ngoài.** Ghi `blocked` nếu thiếu đầu ra đã chốt, quá giờ, vi phạm phòng thi, trượt test bắt buộc, còn nợ quá hạn liên quan hoặc mắc lỗi loại theo luật 10–13. Báo cáo đủ điểm vẫn trượt trong trường hợp này.

## Khi không có người chấm

| Trạng thái nhập | Kết quả nếu đủ điểm và điều kiện | Quyền đi tiếp |
|---|---|---|
| `clear` | PASS | Người khác đã quan sát hoặc kiểm chứng độc lập bằng đề mới. Mở phần phụ thuộc |
| `self` | SELF | Tự chấm lần đầu. Đặt lịch kiểm tra chéo sau ít nhất 24 giờ. Trong lúc chờ học phần độc lập |
| `recheck` | PROVISIONAL | Sau SELF đủ chuẩn, làm đúng lượt kiểm tra chéo bên dưới. Được học tiếp, giữ nhãn tự kiểm |
| `blocked` | FAIL bất kể điểm | Sửa đúng lỗi rồi thi đề khác |

**Lượt kiểm tra chéo khi tự học** — Trong buổi học đầu tiên sau ít nhất 24 giờ, dùng 30 phút trong khung luyện, không trợ giúp. Từ bản sạch, tự giải một biến thể cùng kỹ năng với yêu cầu đổi, chạy hai ca dữ liệu mới và giải thích nguyên nhân trong 90 giây cuối. Ghi cả hai phiên bản, thời gian và kết quả. Chỉ nhập `recheck` với điểm gốc khi có bản ghi SELF đủ chuẩn và đã đạt toàn bộ lượt này. Nếu sai thì ghi FAIL. Khi có người kiểm chứng phải dùng đề mới để ghi PASS. Quy trình này cũng áp dụng cho E0 với chuẩn riêng. PROVISIONAL không được giới thiệu là chứng nhận độc lập.

**Thi lại sau FAIL** — Giữ bản sai, dựng test, vá nguyên nhân rồi thi đề khác sau ít nhất 24 giờ. Trượt cùng kỹ năng hai lần thì dùng hai khối dự án kế tiếp để truy nguyên, sửa và chống tái phát. Nếu nghi đề lệch, thử lại với một đề tương đương trong phạm vi đã học, ghi lý do trước khi thi, không hạ điểm sàn sau khi thấy kết quả.

### Chạy công cụ chấm bằng JDK 21

Từ thư mục gốc, nhập loại bài `week`, `E1`, `E2`, `E3`, `E4`, `E5A` hoặc `E5B`, tiếp theo là A–E và trạng thái xác minh. Tên cũ `exam` vẫn dùng ngưỡng 90. E0 ghi theo đề riêng. Công cụ tính điểm và kiểm tra các ô bắt buộc. Người chấm chịu trách nhiệm kiểm tra giờ, chứng cứ và trạng thái đã khai.

```powershell
java training/Grade.java E2 1111 1110 1101 1111 1110 clear
java training/Grade.java E3 1111 1110 1101 1111 1110 clear
java training/Grade.java E3 1111 1111 0111 1111 1111 clear
```

Lần lượt là PASS 85, FAIL 85 và FAIL 95 do thiếu C1. Mã thoát 0 chỉ cho PASS, 1 cho FAIL, 2 cho cú pháp sai và 3 cho SELF hoặc PROVISIONAL. Không dùng kết quả tự kiểm làm tín hiệu CI đã duyệt.
