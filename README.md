# Java Backend • Intern / Fresher Hà Nội • Hè 2027

**junn-noob · v5.0 · 17/12/2026 – 05/06/2027**

**Mốc bàn giao — E0 chưa thi, Day 7 đang khóa.** Mở [sổ tiến độ](docs/PROGRESS.md) để xem trạng thái mới nhất. Khi bắt đầu, làm [bài E0](docs/ASSESSMENTS.md). Không tự đổi điểm hoặc trạng thái sau khi đọc tài liệu.

> Mỗi tuần phải giao được một thay đổi có thể chạy lại. Khi thi, tự xử lý dữ liệu chưa thấy, bảo vệ quyết định và sửa một yêu cầu mới trong thời hạn.

## Kế hoạch 24 tuần

| Tuần | Hạn | Mốc bắt buộc |
|---|---|---|
| 1–4 | 13/01/2027 | **E1** · Java Core, Git, Maven, JUnit, 20/20 ca legacy và hai test mới |
| 5–8 | 03/02, đệm đến 10/02 | **E2** · PostgreSQL và JDBC, truy vấn đối soát, rollback qua hai kết nối. Tuần 8 dành cho Tết |
| 9–14 | 10/03 và 24/03 | **Demo tuần 12** để ứng tuyển. **E3 tuần 14** có API, phân quyền, kiểm thử tích hợp, CI và khởi động từ bản sạch |
| 15–19 | 28/04 | **E4** · Chống gửi trùng, tranh chấp ghi, triển khai Linux ở môi trường thứ hai và phục hồi sau lỗi |
| 20–24 | 26/05 và 02/06 | **E5-A và E5-B** · Hai vòng riêng về kỹ thuật và bàn giao trên mã lạ. Ngày 03–05/06 dự phòng |

**21 giờ/tuần hoạt động** gồm 6 buổi × 3,5 giờ. Trong 23 tuần học có 483 giờ dự kiến, đã gồm 30 phút tiếng Anh mỗi buổi, kiểm thử, review và thi. Sau hai tuần đối chiếu giờ thật. Theo dõi và nộp hồ sơ từ khi đủ điều kiện. Hạn trong bảng là mốc luyện tập.

| Việc cần làm | Tài liệu có thẩm quyền |
|---|---|
| Chọn ticket, bài chính và phần có thể cắt | [Lịch 24 tuần, 60 mã DSA và 15 bài SQL](docs/ROADMAP.md) |
| Phân biệt học, luyện, thi, tự kiểm và thi lại | [18 luật và thang điểm](docs/RULES.md) |
| Bắt đầu E0, Day 7 hoặc ra đề cuối chặng | [Đề thực hành và ca kiểm thử](docs/ASSESSMENTS.md) |
| Xác định số dư đúng, phạm vi API, review và triển khai | [Hợp đồng Wallet và sổ tay kỹ thuật](docs/ENTERPRISE_WORKPLACE_GUIDE.md) |
| Luyện tiếng Anh, lọc JD và ghi bằng chứng CV | [Đối chiếu tuyển dụng](docs/HIRING.md) |
| Dạy tiếp, ghi nợ và kiểm chứng kết quả | [Hướng dẫn mentor](AGENTS.md) · [Sổ tiến độ](docs/PROGRESS.md) |

## Kiểm tra từ thư mục gốc bằng JDK 21

### Mã của người học

Bản gốc đạt **11/20** ca kiểm tra mở rộng. Kiểm tra cả chuỗi Unicode, phí sát hạn mức và đích từ chối nhận tiền. Đây là mốc mã nguồn cần cải thiện, không quy đổi sang điểm cá nhân. Xem [hợp đồng 20 ca](docs/ASSESSMENTS.md#legacy).

```powershell
javac --release 21 -encoding UTF-8 -d out/assessment training/ReadinessCheck.java GiaiDoan1/day06/NoRepeatSubstring.java GiaiDoan1/challenge04/*.java
java -cp out/assessment training.ReadinessCheck
```

Chỉ chạy sau khi biên dịch thành công. Thêm `text` hoặc `transfer` ở cuối lệnh thứ hai để khoanh vùng. Mã thoát 1 báo còn ca sai, 0 báo qua các ca đã chạy. Sửa mã xong phải biên dịch lại.

### Công cụ chấm

```powershell
javac --release 21 -encoding UTF-8 -d out/assessment training/Grade.java training/GradeTest.java
java -cp out/assessment training.GradeTest
```

Bộ này kiểm tra logic chấm điểm, không thay kỳ thi. Xem [cách nhập kết quả](docs/RULES.md). Tự kiểm đủ điều kiện có thể mở tạm bài tiếp theo. Chỉ xác minh độc lập mới được ghi PASS.

## Hồ sơ trước v4.0

**Bản ghi lịch sử giữ nguyên.** Điểm, liên kết máy cá nhân và nhận xét bên dưới thuộc thời điểm ghi. Dùng tài liệu v5.0 phía trên để điều hành buổi mới. Đọc trực tiếp [Day 6](GiaiDoan1/day06), [Review 01](GiaiDoan1/review01) và [Challenge 04](GiaiDoan1/challenge04).

## 📝 NHẬT KÝ HỌC TẬP

> **Lưu ý:** Day 1 → Day 4 được ghi theo hệ thống chấm điểm cũ (v1) — thang điểm lỏng hơn, có khen xã giao. Từ Day 5 trở đi áp dụng hệ thống v2 (IRON EDITION) với thang điểm thực tế và nhận xét thẳng thắn.

### 📅 BUỔI 1 (DAY 1 - 23/10/2026): Khởi động, JVM Internals, Tính Đóng Gói & Giải Thuật Mảng

#### 1. Kiến thức cốt lõi đã làm chủ:
* **Hạ tầng & Luồng thực thi:** Cấu hình thành công JDK 21 LTS (`jdk-21.0.12.1`), hiểu sâu luồng biên dịch `.java` ➔ `javac` ➔ Bytecode (`.class`) ➔ JVM (Interpreter & JIT Compiler) ➔ CPU.
* **Bản chất 2 vùng nhớ tối thượng:** 
  * **Stack:** Lưu trữ Stack Frames, biến cục bộ nguyên thủy, biến tham chiếu; cơ chế LIFO, giải phóng tức thì; nhận diện lỗi `StackOverflowError`.
  * **Heap:** Lưu trữ Object thật sự, mảng, String Pool; cơ chế cấp phát động khi `new`, giải phóng bởi Garbage Collector (GC); nhận diện lỗi `OutOfMemoryError: Java heap space`.
* **Quy tắc Definite Assignment trong Java Compiler:**
  * Giải thích cặn kẽ vì sao biến cục bộ trong hàm nếu chưa khởi tạo mà dùng thì bị `javac` chặn lỗi ngay lập tức (phân tích luồng để triệt tiêu lỗi ngầm - Silent Bug).
  * Hiểu vì sao thuộc tính trên Heap tự động nhận giá trị mặc định (`0`, `null`, `false`) để đảm bảo an toàn bộ nhớ (Zeroing memory tránh đọc rác cũ).
* **Cơ chế Pass-by-Value tuyệt đối:** Hiểu thấu đáo Java 100% truyền bản sao giá trị (kể cả Object là truyền bản sao của địa chỉ ô nhớ).
* **Tính bất biến (Immutability):** Phân tích cơ chế ô nhớ của `String` và các Wrapper Class (`Integer`, `Double`...), cơ chế Autoboxing/Unboxing và bẫy Integer Cache (-128 đến 127).
* **Hệ thống tiền tố (Modifiers) trong Java:** Phân biệt và ứng dụng thực tế `public`, `private`, `protected`, `static`, `final`, `abstract`, và lý do vì sao Java không cần từ khóa `virtual`.

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[BankAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day01/BankAccount.java):** Hiện thực tính đóng gói (Encapsulation), bảo vệ trạng thái số dư, chống rút tiền âm, xử lý an toàn dữ liệu đầu vào chống `NullPointerException`.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day01/Main.java):** Kịch bản kiểm thử toàn diện các tình huống hợp lệ và các cuộc tấn công dữ liệu biên.
* [x] **[StockProfit.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day01/StockProfit.java) (LeetCode #121):** Giải thuật tối ưu One-Pass — $O(N)$ Time, $O(1)$ Space. Có Defensive Programming chặn mảng rỗng/null.

#### 3. Đánh giá (hệ thống v1 — thang cũ):
* Điểm tư duy kiến trúc & bộ nhớ: `8.5 / 10`
* Điểm giải thuật & tối ưu Big-O: `10 / 10`

---

### 📅 BUỔI 2 (DAY 2 - 24/10/2026): Tính Kế Thừa (Inheritance), Template Method Pattern & Kỹ Thuật Hai Con Trỏ

#### 1. Kiến thức cốt lõi đã làm chủ:
* **Bản chất vùng nhớ Heap trong Kế thừa:** Object con chứa trọn vẹn toàn bộ các trường của cha (kể cả trường `private`) trên Heap; từ khóa `private` chỉ là hàng rào kiểm soát ở tầng compiler.
* **Cơ chế Constructor Chaining & Quy tắc ngầm:**
  * Thứ tự thực thi: Lớp Cha luôn phải khởi tạo xong xuôi (`super()`) trước khi lớp Con bắt đầu thực thi.
  * Trong một constructor, dòng đầu tiên chỉ được chọn **HOẶC `super(...)` HOẶC `this(...)`**, không bao giờ được cả hai.
* **Phân tích chiều sâu Kiến trúc `protected` vs `private`:**
  * Chỉ ra lỗ hổng lớn của `protected field`: Bất kỳ class nào trong cùng package đều có thể can thiệp và làm vỡ tính đóng gói của Cha.
  * Hiểu rõ nguyên tắc Joshua Bloch: *"Fields are private, protected is only for methods"*.
* **Làm chủ Template Method Pattern:** Tách biệt quyền hạn: Cha độc quyền giữ biến `balance` và thực hiện trừ tiền trong `withdraw()`, Con chỉ việc override hàm điều kiện `canWithdraw()`.
* **Dynamic Method Dispatch & Runtime Polymorphism:** Cơ chế JVM dựa vào bảng ảo `vtable` để chạy đúng phương thức của đối tượng thực tế trên Heap lúc Runtime.
* **Quy tắc bất biến khi Method Overriding:** Widening OK (`protected` ➔ `public`), Narrowing CẤM (`protected` ➔ `private`) — Liskov Substitution Principle.

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[ServerLog.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day02/ServerLog.java):** Defensive Copying mảng 2 chiều (Cửa Vào & Cửa Ra).
* [x] **[SavingsAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day02/SavingsAccount.java):** Kế thừa `BankAccount`, nạp lãi suất và chặn rút dưới số dư tối thiểu 50k.
* [x] **[CheckingAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day02/CheckingAccount.java):** Template Method Pattern, hỗ trợ thấu chi 2 triệu VNĐ, tự động trừ phí 5k.
* [x] **[MoveZeroes.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day02/MoveZeroes.java) (LeetCode #283):** Two Pointers In-place — $O(N)$ Time, $O(1)$ Space.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day02/Main.java):** Bộ test 4 kịch bản, pass 100%.

#### 3. Đánh giá (hệ thống v1 — thang cũ):
* Điểm tư duy kiến trúc & phản biện: `10 / 10`
* Điểm giải thuật & In-place Big-O: `10 / 10`

---

### 📅 BUỔI 3 (DAY 3 - 25/10/2026): Tính Trừu Tượng (Abstraction), Đa Hình (Polymorphism) & Master Review Tuần 1

#### 1. Kiến thức cốt lõi đã làm chủ:
* **Abstract Class vs Interface:** `Abstract Class` = IS-A + chia sẻ State; `Interface` = CAN-DO (hợp đồng năng lực).
* **Tính Đa Hình & vtable:** Compile-time kiểm tra chữ ký → Runtime dispatch qua vtable của đối tượng thực sự trên Heap.
* **Ôn tập tổng kết Tuần 1 (Master Quiz):** 4 tình huống thực chiến, điểm `39 / 40`.

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[PaymentMethod.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/PaymentMethod.java):** Interface hợp đồng thanh toán.
* [x] **[BasePayment.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/BasePayment.java):** Abstract class quản lý mã giao dịch và số tiền.
* [x] **[CreditCardPayment.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/CreditCardPayment.java):** Thanh toán thẻ tín dụng, phí 2%.
* [x] **[MoMoPayment.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/MoMoPayment.java):** Thanh toán ví MoMo, 0% phí.
* [x] **[PaymentProcessor.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/PaymentProcessor.java):** Xử lý thanh toán đa hình duyệt `PaymentMethod[]`.
* [x] **[ValidPalindrome.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/ValidPalindrome.java) (LeetCode #125):** Two Pointers Left & Right — $O(N)$ Time, $O(1)$ Space.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day03/Main.java):** Test đa hình + 6 test cases thuật toán, pass 100%.

#### 3. Đánh giá (hệ thống v1 — thang cũ):
* Điểm tư duy kiến trúc & OOP: `10 / 10`
* Điểm giải thuật & tối ưu Big-O: `10 / 10`
* Điểm kiểm tra tuần: `9.75 / 10` (39/40)

---

### 🏆 CAPSTONE PROJECT TUẦN 1: HỆ THỐNG GIAO VẬN E-COMMERCE

Tích hợp 4 trụ cột OOP, Template Method Pattern, 2-Way Defensive Copying và Hai Con Trỏ In-Place:
* [x] **[Shippable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/Shippable.java):** Interface năng lực tính phí & giao vận.
* [x] **[BaseOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/BaseOrder.java):** Abstract class + Template Method `processOrder()` + Defensive Copying 2 chiều.
* [x] **[StandardOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/StandardOrder.java), [ExpressOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/ExpressOrder.java), [VIPOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/VIPOrder.java):** Đa hình quy tắc nghiệp vụ.
* [x] **[OrderProcessor.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/OrderProcessor.java):** Xử lý hàng loạt qua đa hình thuần.
* [x] **[OrderUtils.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/OrderUtils.java):** Two Pointers lọc In-place.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/review01/Main.java):** 3 kịch bản test, pass 100%.

---

### 📅 BUỔI 4 (DAY 4 - 28/10/2026): 5 Nguyên Lý Thiết Kế SOLID (Phần 1: S - O - L) & Giải Thuật Hai Con Trỏ Nâng Cao

#### 1. Kiến thức cốt lõi đã làm chủ:
* **S (Single Responsibility):** Mỗi class chỉ có duy nhất một lý do để thay đổi. Tách Data Model/Entity khỏi Processing Service.
* **O (Open-Closed):** Mở rộng bằng Interface & Đa hình, đóng cửa code cũ đã chạy ổn.
* **L (Liskov Substitution):** Lớp con thay thế hoàn toàn lớp cha mà không làm hỏng tính đúng đắn.
* **Nghịch lý Rectangle & Square:** Tái hiện bug `Square extends Rectangle`, refactor sang Interface `Shape` độc lập.
* **Field Shadowing vs Method Overriding:** Field = Compile-time theo kiểu khai báo; Method = Runtime theo đối tượng thực trên Heap.

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[Shape.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day04/Shape.java):** Interface hình học với `getArea()`.
* [x] **[Rectangle.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day04/Rectangle.java):** Hình chữ nhật `implements Shape`.
* [x] **[Square.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day04/Square.java):** Hình vuông `implements Shape`, 1 cạnh `side`.
* [x] **[TwoSumSorted.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day04/TwoSumSorted.java) (LeetCode #167):** Two Pointers hội tụ — $O(N)$ Time, $O(1)$ Space.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day04/Main.java):** Test LSP + 3 test cases thuật toán, pass 100%.

#### 3. Đánh giá (hệ thống v1 — thang cũ):
* Điểm tư duy kiến trúc & SOLID: `10 / 10`
* Điểm giải thuật & tối ưu Big-O: `10 / 10`

---

### 📅 BUỔI 5 (DAY 5 - 30/10/2026): Hoàn Thiện Bộ Nguyên Lý SOLID (I & D) & Thuật Toán Tối Ưu Diện Tích

#### 1. Kiến thức cốt lõi đã làm chủ:
* **I (Interface Segregation Principle - ISP):**
  * Tác hại của Fat Interface: Ép client implement những method vô nghĩa dẫn đến vi phạm cả LSP (ném `UnsupportedOperationException`).
  * Giải pháp Role Interfaces: Tách thành các Interface độc lập đại diện cho năng lực (`Switchable`, `Dimmable`, `Thermostat`).
  * Tránh Over-engineering / Interface Explosion: Chỉ tách khi có từ 2 nhóm Client với nhu cầu khác nhau.
* **D (Dependency Inversion Principle - DIP):**
  * Bản chất: High-level module không phụ thuộc Low-level module; cả 2 phụ thuộc Abstraction.
  * Phân biệt Tightly-Coupled (`new` cứng trong class) vs Loosely-Coupled (qua Interface).
  * Thực hành **Constructor Injection** làm tiền đề cho Spring Framework IoC/DI ở Giai đoạn 3.
* **Khai sáng cơ chế Access Modifier trong Java:**
  * Đập tan hiểu lầm: Java khi không ghi gì là `package-private`, **hoàn toàn không phải `private`**.
  * Khắc sâu nguyên tắc: Luôn tường minh `private` cho mọi instance field để bảo vệ tính đóng gói.

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[Switchable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/Switchable.java):** Interface công tắc bật/tắt.
* [x] **[Dimmable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/Dimmable.java):** Interface điều chỉnh độ sáng 0 - 100%.
* [x] **[Thermostat.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/Thermostat.java):** Interface điều chỉnh nhiệt độ 16 - 30°C.
* [x] **[SmartLight.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/SmartLight.java), [AirConditioner.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/AirConditioner.java), [SmartPlug.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/SmartPlug.java):** Các thiết bị IoT tuân thủ ISP.
* [x] **[SmartHomeController.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/SmartHomeController.java):** Bộ điều khiển trung tâm áp dụng DIP qua Constructor Injection và Defensive Copying mảng an toàn.
* [x] **[ContainerWithMostWater.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/ContainerWithMostWater.java) (LeetCode #11):**
  * Two Pointers dịch chuyển cột thấp hơn — $O(N)$ Time, $O(1)$ Space.
  * Tự chứng minh toán học: Dịch cột cao hơn chỉ làm giảm diện tích.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day05/Main.java):** Kịch bản kiểm thử toàn diện ISP, DIP, Null Safety và LeetCode #11 (Pass 100%).

#### 3. Đánh giá (Hệ thống v2 - IRON EDITION):
* **Warm-up Quiz:** `6.2 / 10` (Đạt ngưỡng mở cửa; cần sâu sắc hơn khi giải thích lý do hệ thống crash ở LSP)
* **Hiểu bản chất (Root-First):** `6.5 / 10` (Hiểu cốt lõi ISP và DIP; đã xóa bỏ hiểu lầm về access modifier mặc định của Java)
* **ELI5:** `4.0 / 10` (Ví dụ ban đầu bị nhầm sang Inheritance và Adapter; cần rèn luyện cách ví von đời thường chuẩn xác hơn)
* **Code OOP / System Design:** `7.0 / 10` (Kiến trúc phân tách Interface và Constructor Injection đúng; cần chú ý tính cẩn trọng khi gán giá trị trong constructor)
* **Thuật toán:** `9.0 / 10` (Chứng minh toán học chính xác, code Two Pointers tối ưu và có defensive check)
* **Git Commits:** `7.0 / 10` (Tuân thủ Conventional Commits)
* **Tổng điểm Day 5:** `39.7 / 60` — **XẾP LOẠI: PASS (Đang đi đúng tiến độ)**

---

### 📅 BUỔI 6 (DAY 6 - 03/11/2026): Chuyên Sâu Về String (String Pool, Immutability) & Kỹ Thuật Cửa Sổ Trượt (Sliding Window)

#### 1. Kiến thức cốt lõi đã làm chủ:
* **String Constant Pool (SCP) Internals:**
  * Vị trí ô nhớ: Từ Java 7+ chuyển từ PermGen sang Java Heap, được GC dọn dẹp bình thường.
  * Phân biệt cấp phát ô nhớ: String Literal (tìm/nạp SCP) vs `new String()` (bắt buộc tạo Object mới trên Heap) vs `intern()` (ép trả về tham chiếu trong SCP).
  * Bản chất `==` (so sánh địa chỉ ô nhớ) vs `.equals()` (so sánh nội dung ký tự).
* **Bản chất 4 lý do String Bất Biến (Immutable) & `final`:**
  1. *String Constant Pool:* Cho phép nhiều biến chia sẻ chung một chuỗi mà không lo bị biến đổi lén lút.
  2. *HashCode Caching:* Thuộc tính `hash` chỉ tính một lần lúc khởi tạo, tối ưu $O(1)$ cho `HashMap`/`HashSet`.
  3. *An ninh hệ thống (Security):* Ngăn chặn tấn công Check-then-Act đối với chuỗi kết nối DB, socket port, file path, mật khẩu.
  4. *An toàn đa luồng (Thread-Safety):* Read-only tuyệt đối, nhiều luồng đọc đồng thời không bao giờ cần Lock.
* **Tối ưu hóa Compact Strings (Java 9+):**
  * Chuyển đổi từ `char[]` (2 bytes/ký tự) sang `byte[]` kèm cờ `coder` (`LATIN1` tốn 1 byte, `UTF16` tốn 2 bytes), giảm trung bình 10–15% áp lực bộ nhớ Heap.
* **Ghép chuỗi & Cấu trúc bộ đệm:**
  * Nhận diện thảm họa `String (+)` trong vòng lặp sinh rác $O(N^2)$ Heap.
  * Phân biệt sâu sắc `StringBuilder` (non-thread-safe, nhanh nhất) vs `StringBuffer` (`synchronized`, an toàn đa luồng nhưng sinh chi phí khóa).

#### 2. Sản phẩm & Thuật toán đã nghiệm thu:
* [x] **[StringInternalsDemo.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day06/StringInternalsDemo.java):** Đối chiếu chuẩn xác 4 trạng thái ô nhớ SCP, Benchmark 50.000 phép ghép: `String (+)` mất 183 ms vs `StringBuilder` mất 1 ms (nhanh hơn 180 lần).
* [x] **[NoRepeatSubstring.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day06/NoRepeatSubstring.java) (LeetCode #3):**
  * Thuật toán Cửa sổ trượt (Sliding Window) $O(N)$ Time, $O(M)$ Space tối ưu.
  * Bảng đếm tần suất 256 phần tử xử lý an toàn toàn bộ dải ký tự Extended ASCII.
  * Lập trình phòng vệ (Defensive Guard Clause) chặn `null` và chuỗi rỗng.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/day06/Main.java):** Kịch bản kiểm thử toàn diện 10 test cases: chuỗi mẫu, lặp lại, rỗng, khoảng trắng, các ca góc khuất (`dvdf`, `abba`), chuỗi `null`, và ký tự Unicode (Pass 100%).

#### 3. Đánh giá (Hệ thống v2 - IRON EDITION):
* **Kiến trúc ô nhớ String & Benchmark:** `9.5 / 10`
* **Tư duy thuật toán Sliding Window:** `9.0 / 10`
* **Lập trình phòng vệ (Defensive):** `8.5 / 10` (Đã vá lỗi null-check và nới rộng mảng 256)
* **Hạn mức gợi ý đã dùng:** `-1.0` (Đã dùng 1 / 3 gợi ý)
* **Tổng điểm Day 6:** `8.5 / 10` — **XẾP LOẠI: PASS**

---

### 🏆 CAPSTONE CHALLENGE: HỆ THỐNG ĐỐI SOÁT TÀI CHÍNH (`GiaiDoan1.challenge01`)

Tích hợp toàn diện 100% kiến thức Day 1 -> Day 5: 4 trụ cột OOP, trọn bộ 5 nguyên lý SOLID, Template Method, 2-Way Defensive Copying và Two Pointers Closest Pair ($O(N)$ Time, $O(1)$ Space):
* [x] **[Payable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/Payable.java), [Refundable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/Refundable.java):** Chuẩn Interface Segregation Principle (ISP) - tách năng lực thanh toán và hoàn tiền riêng biệt.
* [x] **[BaseAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/BaseAccount.java):** Khung xương Template Method Pattern, trừ đúng phí giao dịch và tự động cập nhật lịch sử bằng `System.arraycopy`.
* [x] **[BankAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/BankAccount.java):** Kế thừa `BaseAccount`, implements `Refundable`, phí cố định 5.000 VNĐ.
* [x] **[CryptoWallet.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/CryptoWallet.java):** Tuân thủ ISP (không có hoàn tiền), phí 2%, chặn rút dưới số dư tối thiểu 100.000 VNĐ.
* [x] **[SettlementEngine.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/SettlementEngine.java):** Đảo ngược phụ thuộc (DIP) qua Constructor Injection `Payable[]`, đối soát hàng loạt chính xác chỉ đếm giao dịch thành công.
* [x] **[TransactionAuditor.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/TransactionAuditor.java):** Thuật toán Two Pointers tìm cặp giao dịch gần `target` nhất ($O(N)$ Time, $O(1)$ Space), xử lý triệt để bẫy 2 đầu và chênh lệch tối thiểu bằng `Math.abs`.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge01/Main.java):** Kịch bản kiểm thử khắc nghiệt 6 đòn kiểm tra: Refund, Trừ phí, Crypto limit, Đối soát batch, Thuật toán Two Pointers (3 test cases), Hack bộ nhớ mảng (Pass 100%).

---

### 🏆 CAPSTONE CHALLENGE 02: HỆ THỐNG THU PHÍ TỰ ĐỘNG KHÔNG DỪNG ETC (`GiaiDoan1.challenge02`)

Mô phỏng thực tế kiến trúc trạm thu phí VETC / ePass tích hợp ISP, Ép kiểu Interface (Interface Pattern Matching), Đa hình động và Thuật toán 3 con trỏ Dutch National Flag (LeetCode #75 - $O(N)$ Time, $O(1)$ Space):
* [x] **[TollPayable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/TollPayable.java), [RFIDReadable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/RFIDReadable.java), [EmergencyVehicle.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/EmergencyVehicle.java):** Chuẩn Interface Segregation Principle (ISP) - tách biệt rạch ròi giữa định danh phần cứng (thẻ RFID), tài khoản thanh toán và quyền ưu tiên công vụ.
* [x] **[BaseVehicle.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/BaseVehicle.java):** Lớp cha trừu tượng quản lý biển số, tải trọng đăng kiểm và hàm tính phí trừu tượng `calculateBaseToll()`.
* [x] **[StandardCar.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/StandardCar.java):** Xe con phí cố định 35.000 VNĐ, quản lý riêng biệt mã thẻ RFID và mã tài khoản thanh toán.
* [x] **[HeavyTruck.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/HeavyTruck.java):** Xe tải tính phí lũy tiến tải trọng thực tế, tự động phạt thêm 100% phí gốc nếu phát hiện chở quá tải (`actualWeight > registeredWeight`).
* [x] **[Ambulance.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/Ambulance.java):** Xe cứu thương ưu tiên, phí 0 VNĐ, không tài khoản, không RFID.
* [x] **[TollBoothController.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/TollBoothController.java):** Module điều khiển thanh chắn Barie qua Constructor Injection `BaseVehicle[]`, sử dụng Interface Downcasting kiểm tra hợp lệ và điều khiển mở/đóng Barie chính xác.
* [x] **[TrafficController.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/TrafficController.java) (LeetCode #75):**
  * Thuật toán 3 con trỏ Dutch National Flag (`low`, `mid`, `high`) phân luồng làn xe $O(N)$ One-Pass, $O(1)$ Space In-place hoán đổi trực tiếp không dùng Counting Sort.
  * Có Defensive Check phòng thủ mảng `null` và độ dài $\le 1$.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge02/Main.java):** Kịch bản kiểm thử toàn diện Barie, xử phạt quá tải, chặn xe thẻ hỏng/hết tiền, và 4 kịch bản thuật toán phân luồng (Pass 100%).

---

### 🏆 CAPSTONE CHALLENGE 03: HỆ THỐNG PHÂN PHỐI ĐƠN HÀNG FLASH-SALE & TỐI ƯU KHO BÃI (`GiaiDoan1.challenge03`)

Thử thách cấp độ cao tích hợp Sao chép tận gốc (Deep Defensive Copying mảng Object), Bảo vệ bất biến (Invariants), Template Method và Đỉnh cao Two Pointers LeetCode #42 Trapping Rain Water ($O(N)$ Time, $O(1)$ Space):
* [x] **[OrderItem.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/OrderItem.java):** Đối tượng mặt hàng độc lập, hiện thực Copy Constructor `OrderItem(OrderItem other)` hỗ trợ nhân bản trên Heap.
* [x] **[BaseOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/BaseOrder.java):** Lớp cha trừu tượng bảo vệ bộ nhớ bằng Deep Copy 2 chiều (Constructor & Getter), triển khai Template Method `calculateFinalPayment()` điều phối luồng tính tiền chuẩn mực.
* [x] **[VoucherAppliable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/VoucherAppliable.java), [FreeShippingEligible.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/FreeShippingEligible.java):** Tách Interface theo chuẩn ISP.
* [x] **[StandardOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/StandardOrder.java):** Đơn tiêu chuẩn, xử lý an toàn voucher null bằng `"SALE10".equals(voucherCode)`, phí ship 30.000 VNĐ.
* [x] **[FlashSaleOrder.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/FlashSaleOrder.java):** Đơn giờ vàng giảm 30%, freeship, bảo vệ bất biến nghiêm ngặt chặn gian lận (từ chối đơn nếu có món mua số lượng > 2).
* [x] **[OrderDispatchService.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/OrderDispatchService.java):** Module cấp cao phụ thuộc Abstraction qua Constructor Injection `BaseOrder[]`, tính tổng doanh thu và phòng thủ mảng null an toàn.
* [x] **[WarehouseBufferOptimizer.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/WarehouseBufferOptimizer.java) (LeetCode #42):**
  * Thuật toán Two Pointers đối xứng tính lượng nước mưa đọng lại giữa các kệ hàng: $O(N)$ Time, $O(1)$ Space in-place trên Stack, không tốn mảng phụ `leftMax[]`/`rightMax[]`.
  * Phòng thủ mảng `null` và độ dài $< 3$.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge03/Main.java):** Bộ test toàn diện 5 nhóm bài kiểm tra: Chống hack bộ nhớ Heap, Voucher null-safe, Bất biến FlashSale, Doanh thu phân phối, và 4 test case LeetCode #42 (Pass 100%).

---

### 🏆 CAPSTONE CHALLENGE 04: CORE BANKING & AML DETECTION ENGINE (`GiaiDoan1.challenge04`)

Hệ thống Ngân hàng số tự thiết kế 100% không gợi ý: Phân tách quyền hạn ISP (`Depositable`, `Withdrawable`, `Transferable`), Deep Copy bảo vệ mảng đối tượng `Transaction[]`, và Thuật toán điều tra rửa tiền LeetCode #15 3-Sum ($O(N^2)$ Time, $O(1)$ Space):
* [x] **[Transaction.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/Transaction.java):** Bất biến (Immutable), trang bị Copy Constructor `Transaction(Transaction other)` nhân bản ô nhớ Heap.
* [x] **[BaseAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/BaseAccount.java):** Lớp cha bảo vệ lịch sử giao dịch bằng Deep Copy 2 chiều, tự động sinh mã `TX-...` và nạp vào lịch sử mảng bằng `System.arraycopy`.
* [x] **[Depositable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/Depositable.java), [Withdrawable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/Withdrawable.java), [Transferable.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/Transferable.java):** Bộ 3 Interface phân tách chuẩn ISP.
* [x] **[CheckingAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/CheckingAccount.java):** Tài khoản thanh toán thường, phí chuyển 1.000 VNĐ, số dư không âm.
* [x] **[SavingsAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/SavingsAccount.java):** Tài khoản tiết kiệm, duy trì số dư tối thiểu 1.000.000 VNĐ, cấm tuyệt đối chuyển tiền ra ngoài (không implements `Transferable`).
* [x] **[CreditAccount.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/CreditAccount.java):** Thẻ tín dụng chi tiêu âm trong hạn mức thấu chi (`overdraftLimit`), nạp đúng phí 4% (0.04).
* [x] **[TransferService.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/TransferService.java):** Dịch vụ chuyển tiền an toàn, đảm bảo tính nguyên tử (Atomicity), phòng thủ null an toàn.
* [x] **[AmlDetector.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/AmlDetector.java) (LeetCode #15 - 3Sum):**
  * Thuật toán Two Pointers lồng vòng lặp tìm bộ 3 giao dịch rửa tiền có tổng bằng `target`: $O(N^2)$ Time, $O(1)$ Space in-place trên Stack.
  * Phòng thủ mảng `null` và độ dài $< 3$.
* [x] **[Main.java](file:///c:/Users/hungn/OneDrive/Documents/Java/GiaiDoan1/challenge04/Main.java):** Kịch bản kiểm thử toàn diện 5 nhóm bài test: Chống hack mảng Transaction, Chặn chuyển tiền sổ tiết kiệm, Chuyển tiền Checking, Quẹt thẻ tín dụng khi số dư = 0, và 4 test cases thuật toán 3-Sum (Pass 100%).

---

### 🔄 MỐC TÁI KHỞI ĐỘNG (17/12/2026 — CHUYỂN SANG v3.1 IRON DISCIPLINE EDITION)
* **Hiện trạng trung thực:** Đã hoàn thành Day 1 → Day 6, Capstone Tuần 1 (`review01`) và 4 Capstone Challenges (`challenge01` → `challenge04`). Gián đoạn học tập **44 ngày** (03/11/2026 → 17/12/2026).
* **Quyết định điều chỉnh:** Giữ nguyên toàn bộ lịch sử đã ghi (Điều 15). Áp dụng **15 Điều Luật Thép Bất Di Bất Dịch (v3.1)** và lộ trình **24 tuần thực chiến (17/12/2026 → 05/06/2027)** tập trung vào cốt lõi doanh nghiệp cần tại Hà Nội Hè 2027.
* **Điều kiện mở khóa Day 7:** Phải vượt qua **Buổi Warm-up Tái Khởi Động** (10 câu bản chất Day 1–6: JVM/Heap/Stack, OOP/SOLID, String Pool + 1 bài live-code Two Pointers/Sliding Window bấm giờ 30 phút không AI) theo Điều 1 & Handover Protocol.

---
