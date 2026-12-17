# 18 luật học và thi • v4.0

[Trang chính](../README.md) · [Đề thi](ASSESSMENTS.md) · [Ghi kết quả](PROGRESS.md)

**Không có bằng chứng thì chưa đạt.** Đây là chuẩn luyện tập tự đặt cho mục tiêu Java Backend. Điểm phản ánh đúng bài đã thi, không quy đổi sang số năm kinh nghiệm hay thứ hạng ứng viên.

## I. Kỷ luật thực hiện

1. **Chốt đầu ra trước khi mở IDE.** Viết một ticket có người dùng, kết quả quan sát được, trường hợp bị từ chối, dữ liệu phải giữ nguyên và thời hạn. Hỏi lại nếu đề thiếu điều kiện. Mentor khóa tiêu chí trước khi bấm giờ.
2. **Sáu buổi mỗi tuần hoạt động.** Mỗi buổi chuẩn 270 phút. Dành 15 phút hỏi lạnh, 35 phút DSA/SQL, 110 phút làm ticket, 55 phút kiểm thử và debug, 30 phút review và tiếng Anh, 25 phút ghi sổ hoặc lọc JD. Buổi thi thay phần thực hành tương ứng. Một ngày nghỉ mỗi tuần. Tuần 8 dự phòng riêng.
3. **Mở bài bằng 5 câu lạnh.** Sau E0, mỗi buổi học hỏi ba câu gần nhất và hai câu cũ, tối đa 90 giây/câu. Chỉ tính câu có giải thích và ví dụ đúng. Dưới 4/5 thì ôn 30 phút, đổi cả năm câu, thi lại một lần. Trượt lần hai thì chỉ vá lỗ hổng trong buổi đó.
4. **Đứt nhịp phải kiểm tra lại.** Nghỉ đột xuất từ 3 buổi đã lên lịch liên tiếp thì thi lại E0 bằng nội dung gần nhất. Ghi đúng ngày nghỉ, không lùi ngày ghi sổ hay bù bằng thức trắng. Khi trễ lịch, cắt phần tùy chọn trước, giữ kỳ thi và lịch ứng tuyển.
5. **Ôn cách quãng.** Với mỗi lỗi hoặc bài cần gợi ý, hẹn lần làm lại sau 24 giờ và lần biến thể sau 7 ngày. Đến hạn nghỉ thì thực hiện ở buổi kế tiếp. Nợ quá hạn chặn chốt tuần. Một bài làm ba lần vẫn tính một bài.

## II. Tự lực dưới áp lực

6. **Phòng thi đóng.** E0–E5, kiểm tra tuần và lượt DSA/SQL tính điểm đều không AI, tìm kiếm, đề giải hay gợi ý từ người khác. Tắt sinh code và tự hoàn thành bằng AI. Chỉ dùng IDE, trình biên dịch, debugger, DB và tài liệu được ghi rõ trong đề. Hỏi làm rõ nghiệp vụ không tính gợi ý.
7. **Bấm giờ thật.** DSA/SQL tối đa 35 phút mỗi bài, trừ thời hạn riêng của kỳ thi. Hết giờ lưu trạng thái và dừng tính điểm. DSA phải giải thích bất biến, thời gian, bộ nhớ và ba ca biên. SQL phải có dữ liệu kiểm chứng và kết quả mong đợi. Sai do nhân bản dòng vẫn trượt dù query chạy.
8. **Giới hạn hỗ trợ.** Trong lúc học được tối đa hai gợi ý cho một ticket. Gợi ý thứ nhất là câu hỏi định hướng, thứ hai là phản ví dụ. Cần lời giải mẫu thì chuyển thành bài có hướng dẫn, không tính tự giải. Mọi lần nhận gợi ý đều ghi sổ và áp dụng luật 5.
9. **Bảo vệ code.** Mentor chọn ngẫu nhiên một đoạn vừa thay đổi. Trong 90 giây, chỉ ra đầu vào, đường chạy, trạng thái thay đổi và điều kiện làm sai. Sau đó tự sửa một biến thể trong 15 phút. Thiếu một phần thì trượt lượt thi dù test xanh.
10. **AI có biên giới.** Khi luyện dự án được dùng AI để phản biện sau khi đã tự viết giả thuyết và test. Ghi đề xuất đã nhận, cách kiểm chứng và quyết định giữ/bỏ. Không đưa dữ liệu cá nhân, khóa hoặc mã nội bộ lên dịch vụ ngoài. Khi làm bài tuyển dụng phải theo quy định của đơn vị tổ chức.

## III. Nghiệm thu kỹ thuật

11. **Sửa lỗi phải có test đỏ trước.** Nộp đầu vào nhỏ nhất, kỳ vọng, kết quả sai trên bản gốc, bản sửa và lệnh chứng minh test xanh. Thêm ít nhất một ca độc lập ngoài bộ công khai. Không sửa đề, nới assertion, bỏ qua test hay bắt lỗi để giả xanh.
12. **Tấn công giả định của chính mình.** Mentor dùng hai ca chưa công bố trong phạm vi hợp đồng, gồm một ca biên và một lỗi giữa luồng hoặc yêu cầu bị lặp. Với bài thuần thuật toán, thay lỗi giữa luồng bằng dữ liệu đối kháng. Trượt một ca bắt buộc là trượt lượt thi.
13. **Bất biến quan trọng hơn tổng điểm.** Dừng nghiệm thu khi sai số tiền, ghi nợ hai lần, mất lịch sử, dữ liệu dở dang sau lỗi, truy cập chéo, lộ thông tin nhạy cảm, ghép input vào SQL hoặc nuốt lỗi. Với dữ liệu thật bị lộ, dừng chia sẻ, báo ngay cho người phụ trách và xử lý bí mật bị lộ.
14. **Không tự phong hiệu năng.** Phải có tập dữ liệu, môi trường, cùng kịch bản trước/sau và số đo tái lập. Với DB dùng kế hoạch truy vấn, số dòng và bộ đệm. Với HTTP dùng thông lượng, p95, tỷ lệ lỗi và kiểm tra dữ liệu sau tải. Đạt tốc độ mà sai dữ liệu vẫn trượt.
15. **Đọc code lạ mỗi tuần.** Lần theo một luồng không do mình vừa viết. Trong 30 phút xác định điểm vào, nơi thay đổi trạng thái và một giả thuyết kiểm chứng được. Khi học, nếu kẹt 30 phút thì báo mục tiêu, hiện tượng, đã thử, giả thuyết. Rủi ro dữ liệu báo ngay.

## IV. Bàn giao như trong nhóm

16. **Mỗi ticket một thay đổi có thể review.** Nhánh riêng từ Day 7. Tự đọc diff, tách thay đổi theo mục đích, mô tả cách chạy và hoàn tác. Không chia nhỏ commit để đủ số. Bản chưa thể chạy lại không được gắn nhãn hoàn thành.
17. **Nói và viết được.** Tên code và thông điệp commit bằng tiếng Anh. Mỗi tuần viết một mô tả PR tiếng Anh, báo cáo miệng 60 giây, trả lời ba câu phản biện trong 90 giây/câu. Từ E3, README dự án và hướng dẫn gọi API có bản tiếng Anh. Mô tả đúng đánh đổi và giới hạn.
18. **Ghi cả lần trượt.** Cuối buổi ghi phút thực, bài, bằng chứng, gợi ý, lỗi, hạn kiểm tra lại. Chỉ nối thêm bản ghi, sửa sai bằng dòng đính chính. Không có người chứng kiến thì ghi `SELF`. Chưa kiểm tra độc lập thì không tự ghi `PASS` kỳ thi.

## Chấm điểm duy nhất cho kiểm tra tuần và E1–E5

Buổi học thường ghi `DONE` nếu qua hỏi lạnh, nộp đầu ra đã hẹn, chạy được kiểm tra của phần đó và đã ghi nợ. Thiếu thì ghi `OPEN`. E0 có tiêu chuẩn riêng trong [đề thi](ASSESSMENTS.md). Tuần có kỳ thi dùng kết quả kỳ thi thay bài kiểm tra tuần. Tuần 8 là tuần dự phòng.

Mỗi ô đạt **5 điểm** hoặc **0**, không có điểm cảm tính. Ghi chuỗi 4 bit từ trái sang phải cho từng hàng, kèm file, test hoặc câu trả lời làm bằng chứng. Thiếu bằng chứng tính 0.

| Nhóm | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| A · Nghiệp vụ | Hỏi rõ điều kiện thiếu hoặc xác nhận phạm vi nếu đề đã đủ | Nêu được bất biến | Đúng luồng chính | Đúng cả hai ca ẩn |
| B · Code | Dễ đọc, tên rõ | Ranh giới trách nhiệm hợp lý | Xử lý lỗi đúng hợp đồng | Giải thích được chi phí và đánh đổi |
| C · Kiểm thử | Có test tự chạy | Test âm và biên | Test bắt đúng lỗi trên bản cũ hoặc bản cố ý gây lỗi | Chạy lại sạch, không phụ thuộc thứ tự |
| D · Độc lập | Giải bài lạnh đúng giờ | Nêu giả thuyết và kiểm chứng | Truy vết code trong 90 giây | Qua biến thể 15 phút |
| E · Bàn giao | Diff và PR gọn | Lệnh chạy, dữ liệu mẫu đủ | Báo cáo tiếng Anh đúng ý | Nêu giới hạn và cách hoàn tác |

**PASS đồng thời thỏa cả bốn điều kiện**

- Tuần thường ≥ **85/100**. Mỗi lượt E1–E5 ≥ **90/100**. Mọi nhóm ≥ **15/20**.
- A3, A4, B3, C1, C4, D1, D3, D4 đều đạt. Đủ toàn bộ đầu ra bắt buộc của đề và không có nợ đến hạn.
- Không quá giờ, vi phạm phòng thi, gian lận bằng chứng hay mắc lỗi loại trực tiếp ở luật 11–13. Mọi test bắt buộc trong phạm vi đã giao đều xanh.
- Có người chấm khác người làm, được quan sát bài làm hoặc kiểm tra độc lập bằng đề mới. Kết quả thiếu kiểm chứng giữ ở `SELF`. Không suy diễn thời gian hay việc tắt AI từ một file nộp cuối giờ.

Ví dụ chấm tự động phần số học tại thư mục gốc, dùng JDK 21. Đối số cuối là `clear` khi người chấm đã xác minh các điều kiện trên, `blocked` nếu còn lỗi loại, `self` nếu tự chấm. Công cụ không tự xác thực buổi thi.

```powershell
java training/Grade.java exam 1111 1110 1111 1111 1110 clear
```

Kết quả ví dụ là 90/100, đủ điểm. Đổi `exam` thành `week` khi chấm tuần. Lệnh dưới đạt 95/100 nhưng vẫn bị loại vì thiếu test tự chạy (C1).

```powershell
java training/Grade.java exam 1111 1111 0111 1111 1111 clear
```

Mã thoát `0` khi PASS, `1` khi FAIL hoặc SELF, `2` khi sai cú pháp. Mỗi lượt chấm phải lưu cả năm nhóm điểm, bằng chứng và lý do loại vào sổ.

## Thi lại

- **Lần trượt đầu** — Ghi lỗi, dựng test tái hiện, tự giải lại sau ít nhất 24 giờ bằng dữ liệu và đề khác. Không cộng điểm hai lượt. Chưa qua thì khóa nội dung phụ thuộc, vẫn được nộp hồ sơ và ôn phần khác.
- **Hai lần trượt cùng kỹ năng** — Dừng mở rộng dự án. Làm ba bài ngắn lần lượt về nguyên nhân, sửa lỗi, phòng ngừa. Mentor kiểm tra lại bằng tình huống mới. Chỉ mở khóa khi đủ điểm.
- **Bảy ngày sau** — Kiểm tra lại một biến thể không báo trước. Nếu sai, mở lại đúng kỹ năng đó trong sổ, giữ nguyên mọi kết quả cũ. Không xóa code hay điểm lịch sử.
