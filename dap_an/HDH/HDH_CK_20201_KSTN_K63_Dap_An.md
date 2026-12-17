# Đáp Án Chi Tiết — Kỳ 20201 (KSTN Toán tin K63 — Đề 2) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20201_KSTN_K63.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 2 — Kỳ 20201 (KSTN Toán tin K63 — `HDH_CK_20201_KSTN_K63.pdf`)

### Câu 1

#### 1. Đề bài
- Các trạng thái cơ bản của tiến trình, biến đổi trạng thái.
- Khái niệm ngắt và xử lý ngắt.
- Kiến trúc HĐH kiểu micro kernel, ưu nhược điểm.

#### 2. Kiến thức sử dụng
- **Tiến trình và 5 trạng thái cơ bản (Chương 2, Mục 1.1; Bản đồ kiến thức Mục 19):** Định nghĩa $5$ trạng thái cơ bản của tiến trình (`New`, `Ready`, `Running`, `Waiting/Blocked`, `Terminated`) và các cung chuyển đổi trạng thái trong vòng đời tiến trình.
- **Ngắt và quy trình xử lý ngắt (Chương 5, Mục 1.2; Bản đồ kiến thức Mục 89, 90, 91):** Khái niệm ngắt (*Interrupt*), phân biệt ngắt với lời gọi chương trình con, $4$ tiêu chí phân loại ngắt, Bảng vector ngắt (`IVT`), Trình phục vụ ngắt (`ISR`) và quy trình $5$ bước xử lý một yêu cầu ngắt của Hệ điều hành.
- **Các mô hình cấu trúc Hệ điều hành — Mô hình Khách–Chủ / Vi nhân (Chương 1, Mục 6.3; Bản đồ kiến thức Mục 17):** Kiến trúc *Microkernel* (tối giản hóa phần nhân chỉ giữ lại `IPC`, quản lý bộ nhớ tối thiểu và điều phối CPU cơ bản; đưa các dịch vụ lên tiến trình mức người dùng).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Trạng thái tiến trình & biến đổi trạng thái):** Nêu đủ định nghĩa của cả $5$ trạng thái theo giáo trình (`New`, `Ready`, `Running`, `Waiting/Blocked`, `Terminated`), chỉ rõ $3$ trạng thái hoạt động cốt lõi trong bộ nhớ chính (`Ready`, `Running`, `Waiting`), vẽ sơ đồ biến đổi trạng thái kèm tên/nguyên nhân trên từng cung chuyển đổi (phân biệt rõ `Running -> Ready` do ngắt hết lượng tử/bị chiếm CPU với `Running -> Waiting` do tiến trình đợi I/O hoặc tín hiệu đồng bộ).
- **Ý 2 (Ngắt & xử lý ngắt):** Định nghĩa đúng bản chất ngắt là sự kiện làm tạm dừng tiến trình đang chạy tại thời điểm bất kỳ để phục vụ sự kiện phần cứng/phần mềm, nêu phân loại ngắn gọn theo $4$ tiêu chí, rồi trình bày tuần tự và đầy đủ quy trình $5$ bước xử lý ngắt trong giáo trình Chương 5 (từ tạm dừng tiến trình $\to$ lưu `PC`/`PSW`/thanh ghi $\to$ tra `IVT` nhảy tới `ISR` $\to$ thực hiện `ISR` $\to$ khôi phục trạng thái và chạy tiếp).
- **Ý 3 (Kiến trúc Microkernel):** Nêu rõ nguyên lý tách biệt *nhân tối giản* ở *Kernel mode* với các *tiến trình dịch vụ* ở *User mode* giao tiếp qua truyền thông điệp (`IPC`), vẽ sơ đồ kiến trúc `Client–Server / Microkernel`, phân tích đầy đủ ưu điểm (dễ mở rộng, cô lập lỗi cao, dễ chuyển hệ) và nhược điểm (chi phí `IPC` và chuyển ngữ cảnh lớn hơn *Monolithic*).
- **Lỗi dễ mất điểm:** Quên nêu lý do chuyển đổi trên các cung trạng thái tiến trình; nhầm lẫn giữa thao tác lưu ngữ cảnh khi ngắt với bước tra `IVT`; hoặc nhầm kiến trúc *Microkernel* với kiến trúc phân lớp (*Layered*).

#### 4. Lời giải chuẩn tự luận

**a) Các trạng thái cơ bản của tiến trình và biến đổi trạng thái:**

1. **Các trạng thái cơ bản của tiến trình:**

   Trong quá trình tồn tại và thực hiện, một tiến trình chuyển đổi qua **$5$ trạng thái cơ bản** sau (trong đó $3$ trạng thái cốt lõi khi tiến trình đã nằm trong bộ nhớ chính là `Ready`, `Running` và `Waiting`):

   - **Mới tạo (`New`):** Tiến trình vừa mới được tạo lập (Hệ điều hành khởi tạo khối điều khiển tiến trình `PCB`) và đang chờ được nạp vào bộ nhớ chính.
   - **Sẵn sàng (`Ready`):** Tiến trình đã được nạp vào bộ nhớ chính, có đủ các tài nguyên cần thiết và đang nằm trong hàng đợi sẵn sàng (`Ready-queue`), chỉ chờ Bộ điều phối CPU cấp phát CPU để thực thi.
   - **Đang thực hiện (`Running`):** Các lệnh của tiến trình hiện đang được CPU trực tiếp thực thi (trên hệ thống đơn nhân tại một thời điểm có tối đa một tiến trình ở trạng thái này).
   - **Chờ đợi / Bị khóa (`Waiting` / `Blocked`):** Tiến trình tạm thời ngừng thực thi để chờ một sự kiện xảy ra (như chờ thao tác vào/ra I/O hoàn tất, chờ nhận tín hiệu đồng bộ `wait(S)`, hoặc chờ được cấp phát tài nguyên).
   - **Kết thúc (`Terminated`):** Tiến trình đã thực hiện xong lệnh cuối cùng (hoặc bị hủy bỏ cưỡng bức) và đang chờ Hệ điều hành thu hồi toàn bộ tài nguyên, giải phóng `PCB`.

2. **Sơ đồ biến đổi trạng thái của tiến trình:**

```text
                       Admitted (Nạp vào RAM)
   +-----+            ----------------------->            +-------+
   | New |                                                | Ready |<---+
   +-----+         +---- Interrupt (Hết lượng tử /        +-------+    |
                   |     bị tiến trình ưu tiên cao hơn        |        |
                   |     chiếm CPU)                           |        | I/O or Event
                   v                                          |        | Completion
               +-------+    Scheduler Dispatch (Cấp CPU)      |        | (Hoàn tất I/O /
               | Ready |<-------------------------------------+        |  có sự kiện)
               +-------+                                      |        |
                   |                                          v        |
                   |     Exit (Kết thúc)                  +---------+  |
                   |   +----------------------------------| Running |  |
                   |   |                                  +---------+  |
                   |   v                                      |        |
               +------------+                                 |        |
               | Terminated |        I/O or Event Wait        |        |
               +------------+        (Yêu cầu I/O / đợi       v        |
                                      tín hiệu đồng bộ)   +---------+  |
                                                          | Waiting |--+
                                                          +---------+
```

3. **Giải thích các bước biến đổi trạng thái:**
   - `New` $\longrightarrow$ `Ready` (*Admitted*): Bộ điều phối dài hạn chấp nhận tiến trình mới và nạp vào bộ nhớ chính, đưa `PCB` vào `Ready-queue`.
   - `Ready` $\longrightarrow$ `Running` (*Scheduler Dispatch*): Bộ điều phối CPU (ngắn hạn) chọn một tiến trình từ `Ready-queue` và cấp phát CPU cho nó chạy.
   - `Running` $\longrightarrow$ `Ready` (*Interrupt*): Tiến trình hết lượng tử thời gian $\tau$ (ngắt đồng hồ) hoặc bị một tiến trình có độ ưu tiên cao hơn trưng dụng CPU, phải quay lại `Ready-queue`.
   - `Running` $\longrightarrow$ `Waiting` (*I/O or Event Wait*): Tiến trình đang chạy tự nguyện nhường CPU vì cần chờ một thao tác vào/ra hoàn tất hoặc chờ một sự kiện/tín hiệu đồng bộ.
   - `Waiting` $\longrightarrow$ `Ready` (*I/O or Event Completion*): Thao tác vào/ra hoàn tất hoặc sự kiện đang chờ đã xảy ra, Hệ điều hành đánh thức tiến trình chuyển từ hàng đợi chờ sang `Ready-queue`.
   - `Running` $\longrightarrow$ `Terminated` (*Exit*): Tiến trình thực thi xong (gọi `exit()`) hoặc bị hủy bỏ do lỗi/lệnh từ tiến trình cha.

**b) Khái niệm ngắt và quy trình xử lý ngắt:**

1. **Khái niệm ngắt (*Interrupt*):**
   - **Ngắt** là cơ chế phần cứng hoặc phần mềm làm **tạm dừng** chương trình đang chạy tại một thời điểm bất kỳ (không báo trước như lời gọi hàm/chương trình con thông thường) để chuyển quyền điều khiển CPU sang thực hiện một **Trình phục vụ ngắt** (*ISR — Interrupt Service Routine*) tương ứng với địa chỉ được lưu trong **Bảng vector ngắt** (*IVT — Interrupt Vector Table*). Sau khi xử lý xong ngắt, CPU quay trở lại tiếp tục thực hiện chương trình bị ngắt.
   - **Phân loại ngắt theo $4$ tiêu chí:**
     - *Theo nguồn gốc:* Ngắt trong / Ngoại lệ (*Exceptions*, phát sinh bên trong CPU như chia cho $0$, tràn số, lỗi trang) và Ngắt ngoài (*External interrupts*, từ thiết bị ngoại vi, bộ định thời).
     - *Theo thiết bị phát sinh:* Ngắt cứng (*Hardware interrupt*, qua đường tín hiệu `IRQ`) và Ngắt mềm (*Software interrupt*, qua lệnh như `INT n` hoặc lời gọi hệ thống).
     - *Theo khả năng quản lý:* Ngắt che được (*Maskable interrupt*, tạm vô hiệu hóa bằng cờ ngắt `IF`) và Ngắt không che được (*NMI — Non-Maskable Interrupt*, cho sự cố nghiêm trọng như mất nguồn, lỗi bộ nhớ phần cứng).
     - *Theo thời điểm phục vụ:* Ngắt yêu cầu và Ngắt báo cáo hoàn tất.

2. **Quy trình $5$ bước xử lý một yêu cầu ngắt của Hệ điều hành:**
   - **Bước 1:** Tạm dừng tiến trình đang thực hiện (sau khi CPU hoàn tất nốt chỉ thị máy hiện tại).
   - **Bước 2:** Lưu lại trạng thái hiện tại của tiến trình bị ngắt — bao gồm bộ đếm chương trình (`PC`), thanh ghi trạng thái/cờ (`PSW`) và các thanh ghi CPU — vào Ngăn xếp (*Stack*) hoặc vào khối điều khiển tiến trình (`PCB`).
   - **Bước 3:** Xác định nguyên nhân (số hiệu) gây ngắt và tra cứu **Bảng vector ngắt (`IVT`)** để chuyển quyền điều khiển tới địa chỉ bắt đầu của **Trình phục vụ ngắt (`ISR`)** tương ứng.
   - **Bước 4:** Thực hiện chương trình phục vụ ngắt (`ISR`) để xử lý sự kiện vào/ra, cập nhật trạng thái thiết bị hoặc xử lý ngoại lệ hệ thống.
   - **Bước 5:** Khôi phục lại trạng thái các thanh ghi (`PC`, `PSW`, các thanh ghi đa dụng) của tiến trình bị ngắt từ Stack/`PCB` và tiếp tục thực hiện tiến trình tại lệnh kế tiếp.

**c) Kiến trúc Hệ điều hành kiểu Microkernel (Vi nhân), ưu và nhược điểm:**

1. **Nguyên lý tổ chức kiến trúc Microkernel (Mô hình Khách – Chủ / Vi nhân):**
   - Trong kiến trúc **Microkernel**, phần nhân Hệ điều hành chạy ở chế độ đặc quyền (`Kernel mode`) được **tối giản hóa** xuống mức tối thiểu, chỉ giữ lại các chức năng cốt lõi nhất:
     1. Truyền thông liên tiến trình (`IPC` — gửi/nhận thông điệp).
     2. Quản lý bộ nhớ tối thiểu (quản lý không gian địa chỉ mức thấp).
     3. Điều phối CPU cơ bản và xử lý ngắt mức thấp.
   - Toàn bộ các dịch vụ hệ điều hành truyền thống khác (hệ thống file — *File Server*, quản lý tiến trình mức cao — *Process Server*, trình điều khiển thiết bị — *Device Drivers*, quản lý mạng — *Network Server*...) được tách khỏi nhân và chạy như **các tiến trình máy chủ ở chế độ người dùng (`User mode`)**.
   - Các tiến trình ứng dụng (*Clients*) muốn sử dụng dịch vụ phải gửi yêu cầu thông qua **cơ chế truyền thông điệp của Microkernel** tới tiến trình dịch vụ (*Servers*) tương ứng và nhận kết quả trả về theo đúng giao thức đó.

2. **Sơ đồ minh họa kiến trúc Microkernel:**

```text
+-------------------------------------------------------------------------+
| User Mode (Chế độ người dùng)                                           |
|  +-------------+   +----------------+   +--------------+   +---------+  |
|  | Ứng dụng    |   | Process Server |   | File Server  |   | Drivers |  |
|  | (Client)    |   | (Service)      |   | (Service)    |   |(Service)|  |
|  +------+------+   +-------+--------+   +------+-------+   +----+----+  |
|         | thông điệp       | thông điệp        | thông điệp     |       |
+---------|------------------|-------------------|----------------|-------+
| Kernel Mode (Chế độ nhân)  v                   v                v       |
|  +-------------------------------------------------------------------+  |
|  |                          MICROKERNEL                              |  |
|  |    Truyền thông liên tiến trình (IPC)  |  Bộ nhớ tối thiểu        |  |
|  |    Điều phối CPU cơ bản                |  Xử lý ngắt mức thấp     |  |
|  +-------------------------------------------------------------------+  |
+------------------------------------|------------------------------------+
| Hardware (CPU, RAM, Đĩa từ, Thiết bị ngoại vi)                          |
+-------------------------------------------------------------------------+
```

3. **Ưu điểm và nhược điểm của kiến trúc Microkernel:**
   - **Ưu điểm:**
     - **Dễ mở rộng và bảo trì:** Việc bổ sung một dịch vụ mới (ví dụ hỗ trợ hệ thống file mới hoặc giao thức mạng mới) chỉ cần tạo thêm một tiến trình máy chủ ở *User mode* mà không cần chỉnh sửa hay biên dịch lại phần nhân.
     - **Độ tin cậy và an toàn cao (cô lập lỗi tốt):** Vì phần lớn dịch vụ chạy ở *User mode* với không gian địa chỉ tách biệt, nếu một trình điều khiển thiết bị hoặc dịch vụ bị lỗi treo (*crash*) thì không làm sập toàn bộ hệ thống; nhân vẫn hoạt động bình thường và có thể khởi động lại dịch vụ đó.
     - **Tính khả chuyển (*Portability*) tốt:** Phần nhân phụ thuộc phần cứng rất nhỏ gọn nên dễ dàng chuyển Hệ điều hành sang các kiến trúc phần cứng mới.
     - **Phù hợp tự nhiên cho hệ thống phân tán:** Mô hình giao tiếp bằng thông điệp (*message passing*) giúp tiến trình *Client* gọi dịch vụ cục bộ hay từ xa qua mạng theo cách thống nhất.
   - **Nhược điểm:**
     - **Hiệu năng thấp hơn kiến trúc Monolithic:** Do các thành phần dịch vụ không nằm chung một không gian địa chỉ để gọi hàm trực tiếp mà phải giao tiếp gián tiếp qua `IPC` của Microkernel, phát sinh nhiều lần sao chép thông điệp, nhiều lần chuyển chế độ (*User mode* $\leftrightarrow$ *Kernel mode*) và chuyển ngữ cảnh (*Context Switch*).
   - **Ví dụ tiêu biểu:** **Mach**, **QNX**, **MINIX 3**, nhân **L4**.

---

### Câu 2

#### 1. Đề bài
- Khái niệm loại trừ nhau, ví dụ lỗi có thể xảy ra khi không thực hiện loại trừ nhau.
- Nguyên tắc của thuật toán Banker. Tìm ví dụ trạng thái không ổn định cho hệ thống có 4 tiến trình và 24 tài nguyên. Ví dụ chuyển từ trạng thái ổn định sang trạng thái không ổn định.
- Ví dụ đồ thị và rút gọn đồ thị phân bố tài nguyên để phát hiện tắc nghẽn (2 tiến trình).

#### 2. Kiến thức sử dụng
- **Tài nguyên găng, điều kiện cạnh tranh và Loại trừ lẫn nhau (Chương 2, Mục 4.1; Bản đồ kiến thức Mục 35):** Định nghĩa *loại trừ lẫn nhau* (*Mutual Exclusion*) trong $3$ yêu cầu bắt buộc của chương trình điều độ qua đoạn găng, và minh họa *điều kiện cạnh tranh* (*Race Condition*) / lỗi bất nhất dữ liệu.
- **Thuật toán Nhà băng — Banker (Chương 2, Mục 5.3; Bản đồ kiến thức Mục 45, 46):** Nguyên tắc phòng tránh bế tắc của Dijkstra với các cấu trúc `Total`, `Available`, `Max`, `Allocation`, `Need = Max - Allocation`, thuật toán kiểm tra an toàn `Safe()` và thủ tục kiểm tra cấp phát `Request[i]`.
- **Đồ thị phân bố tài nguyên `RAG` và nhận biết bế tắc (Chương 2, Mục 5.1, Mục 5.4; Bản đồ kiến thức Mục 43, 47):** Cấu trúc đồ thị `RAG` (đỉnh tiến trình, đỉnh kiểu tài nguyên, cung yêu cầu $P_i \to R_j$, cung cấp phát $R_j \to P_i$), định lý chu trình và phương pháp rút gọn đồ thị `RAG` để phát hiện tắc nghẽn.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Loại trừ nhau & ví dụ lỗi):** Nêu rõ định nghĩa *loại trừ lẫn nhau* gắn với khái niệm *tài nguyên găng* và *đoạn găng*. Lấy ví dụ kinh điển trong giáo trình về hai tiến trình `Producer` và `Consumer` cùng thao tác `Counter++` và `Counter--` trên biến dùng chung `Counter = 5`; tách thành các lệnh máy ở mức thanh ghi và chỉ ra một kịch bản xen kẽ cụ thể làm sai kết quả (`Counter = 4` hoặc `Counter = 6` thay vì `5`).
- **Ý 2 (Thuật toán Banker & ví dụ trạng thái không ổn định, chuyển ổn định $\to$ không ổn định):**
  - Trình bày nguyên tắc cốt lõi của thuật toán Banker (khai báo trước `Max`, cấp phát thận trọng dựa trên giả định cấp phát thử và kiểm tra chuỗi an toàn trước khi cấp thật).
  - Xây dựng một hệ thống $4$ tiến trình ($P_0, P_1, P_2, P_3$) dùng chung $1$ loại tài nguyên có tổng số lượng `Total = 24`. Thiết kế trạng thái ban đầu $S_0$ là **trạng thái ổn định (an toàn)** (kiểm chứng bằng bảng `Need` và bảng vết `Work`/`Finish` cho ra chuỗi an toàn $\langle P_1, P_0, P_2, P_3 \rangle$), sau đó xét một yêu cầu hợp lệ của $P_3$ (`Request[3] = 2`) làm hệ thống chuyển sang trạng thái $S_1$ là **trạng thái không ổn định (không an toàn)** (chứng minh ở $S_1$, `Available = 1` nhỏ hơn mọi `Need[i]` nên không thể hoàn thành bất kỳ tiến trình nào). Nhờ vậy vừa có ví dụ tường minh cho trạng thái không ổn định ($S_1$), vừa minh họa trọn vẹn quá trình chuyển từ ổn định ($S_0$) sang không ổn định ($S_1$).
- **Ý 3 (Đồ thị & rút gọn đồ thị phân bố tài nguyên `RAG` với $2$ tiến trình):** Trình bày quy tắc rút gọn đồ thị `RAG` (xóa đỉnh tiến trình có mọi yêu cầu được thỏa mãn bởi tài nguyên rỗi hiện có và giải phóng tài nguyên nó đang giữ). Đưa ra ví dụ $2$ tiến trình $P_1, P_2$ bị **tắc nghẽn** (chu trình $P_1 \to R_2 \to P_2 \to R_1 \to P_1$ với mỗi loại tài nguyên có $1$ đơn vị, không thể rút gọn đỉnh nào), đồng thời minh họa thêm trường hợp $R_1$ có $2$ đơn vị ($1$ đơn vị rỗi) dù vẫn có chu trình nhưng rút gọn hết được toàn bộ đồ thị nên **không tắc nghẽn**, làm rõ giá trị của phương pháp rút gọn.
- **Lỗi dễ mất điểm:** Quên tính tổng $\sum \text{Allocation}$ để suy ra `Available = 24 - sum(Allocation)` trong Banker; chọn yêu cầu chuyển trạng thái vi phạm `Request <= Need` hoặc `Request <= Available`; hoặc trong đồ thị `RAG` vẽ nhầm chiều cung yêu cầu với cung cấp phát.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm loại trừ nhau và ví dụ lỗi khi không thực hiện loại trừ nhau:**

1. **Khái niệm loại trừ nhau (*Mutual Exclusion*):**
   - Trong hệ thống đa chương hoặc đa luồng, nhiều tiến trình thường phải dùng chung một số tài nguyên hạn chế về khả năng chia sẻ (như biến dùng chung, bảng dữ liệu, vùng đệm, tập tin, máy in...) gọi là **tài nguyên găng**. Đoạn mã lệnh trong mỗi tiến trình có truy nhập và thay đổi tài nguyên găng được gọi là **đoạn găng** (*Critical Section*).
   - **Loại trừ nhau (loại trừ lẫn nhau)** là nguyên tắc đồng bộ hóa bắt buộc quy định rằng: *tại mỗi thời điểm chỉ có tối đa một tiến trình được phép thực thi bên trong đoạn găng liên quan tới cùng một tài nguyên găng*. Khi một tiến trình đang ở trong đoạn găng, mọi tiến trình khác muốn truy nhập tài nguyên găng đó phải tạm dừng chờ cho đến khi tiến trình hiện tại thoát khỏi đoạn găng.

2. **Ví dụ lỗi xảy ra khi không thực hiện loại trừ nhau (Điều kiện cạnh tranh / Bất nhất dữ liệu):**
   - Xét hai tiến trình `Producer` và `Consumer` cùng sử dụng và cập nhật một biến đếm chung `Counter` (giá trị khởi tạo ban đầu `Counter = 5`). `Producer` thực hiện tăng `Counter++`, còn `Consumer` thực hiện giảm `Counter--`. Theo logic tuần tự đúng, sau khi cả hai thực hiện xong một lần, giá trị cuối cùng phải là `Counter = 5`.
   - Tuy nhiên, ở mức ngôn ngữ máy (thanh ghi), hai lệnh trên không phải thao tác nguyên tử mà được dịch thành chuỗi $3$ lệnh nhỏ hơn:
     - Lệnh `Counter++` của `Producer`:
       - `P1`: `Reg1 = Counter`
       - `P2`: `Reg1 = Reg1 + 1`
       - `P3`: `Counter = Reg1`
     - Lệnh `Counter--` của `Consumer`:
       - `C1`: `Reg2 = Counter`
       - `C2`: `Reg2 = Reg2 - 1`
       - `C3`: `Counter = Reg2`
   - Nếu không có cơ chế loại trừ nhau, CPU có thể chuyển ngữ cảnh (*Context Switch*) giữa chừng tạo ra thứ tự thực hiện xen kẽ `P1 -> P2 -> C1 -> C2 -> P3 -> C3`:

| Bước | Tiến trình chạy | Lệnh thực thi | `Reg1` | `Reg2` | Giá trị `Counter` trong RAM |
| :---: | :---: | :--- | :---: | :---: | :---: |
| $0$ | — | Khởi tạo ban đầu | — | — | $5$ |
| $1$ | `Producer` | `P1: Reg1 = Counter` | $5$ | — | $5$ |
| $2$ | `Producer` | `P2: Reg1 = Reg1 + 1` (bị ngắt chuyển sang `Consumer`) | $6$ | — | $5$ |
| $3$ | `Consumer` | `C1: Reg2 = Counter` | $6$ | $5$ | $5$ |
| $4$ | `Consumer` | `C2: Reg2 = Reg2 - 1` | $6$ | $4$ | $5$ |
| $5$ | `Producer` | `P3: Counter = Reg1` | $6$ | $4$ | $6$ |
| $6$ | `Consumer` | `C3: Counter = Reg2` | $6$ | $4$ | **$4$ (Sai!)** |

   - **Hậu quả:** Kết quả cuối cùng thu được là `Counter = 4` (hoặc nếu đảo thứ tự ghi ở bước $5, 6$ thành `C3 -> P3` thì thu được `Counter = 6`), sai lệch hoàn toàn so với giá trị đúng `5`. Hiện tượng giá trị dữ liệu phụ thuộc vào thứ tự thực thi xen kẽ ngẫu nhiên này là **lỗi bất nhất dữ liệu** (*Data Inconsistency*) do **điều kiện cạnh tranh** (*Race Condition*) khi thiếu loại trừ lẫn nhau.

**b) Nguyên tắc của thuật toán Banker và các ví dụ minh họa ($4$ tiến trình, $24$ tài nguyên):**

1. **Nguyên tắc của thuật toán Banker:**
   - Thuật toán Banker (do E. W. Dijkstra đề xuất) thuộc chiến lược **phòng tránh bế tắc** (*Deadlock Avoidance*).
   - **Nguyên tắc hoạt động:**
     1. Trước khi tiến trình bắt đầu thực thi, tiến trình phải khai báo trước lượng tài nguyên tối đa mà nó có thể cần dùng (`Max`).
     2. Hệ thống luôn duy trì trạng thái tài nguyên hiện tại gồm: tổng số tài nguyên đã cấp phát cho từng tiến trình (`Allocation`), số tài nguyên còn rỗi (`Available`) và nhu cầu còn cần tối đa của từng tiến trình (`Need = Max - Allocation`).
     3. Khi tiến trình $P_i$ gửi yêu cầu xin cấp thêm tài nguyên `Request[i]`, Hệ điều hành thực hiện kiểm tra theo $3$ bước:
        - Kiểm tra `Request[i] <= Need[i]` (nếu sai $\implies$ báo lỗi vì vượt quá mức khai báo tối đa).
        - Kiểm tra `Request[i] <= Available` (nếu sai $\implies$ $P_i$ phải chờ vì hiện chưa đủ tài nguyên rỗi).
        - **Giả định cấp phát thử** cho $P_i$ (`Available -= Request[i]`, `Allocation[i] += Request[i]`, `Need[i] -= Request[i]`), rồi chạy thuật toán kiểm tra an toàn `Safe()` để xét xem trạng thái mới có còn **ổn định (an toàn)** — tức có tồn tại một thứ tự hoàn thành tất cả các tiến trình hay không.
     4. Nếu trạng thái mới là **ổn định (an toàn)** $\implies$ chấp nhận cấp phát thật sự cho $P_i$. Ngược lại, nếu trạng thái mới là **không ổn định (không an toàn)** $\implies$ **hủy bỏ cấp phát thử (hoàn trả lại trạng thái cũ)** và bắt $P_i$ phải chờ, nhờ đó hệ thống không bao giờ đi vào trạng thái có nguy cơ bế tắc.

2. **Ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống gồm $4$ tiến trình $P_0, P_1, P_2, P_3$ và $1$ loại tài nguyên $R$ có tổng số đơn vị là `Total = 24`.
   - Xét trạng thái $S_1$ với bảng phân phối `Allocation`, nhu cầu tối đa `Max` và nhu cầu còn lại `Need = Max - Allocation` như sau:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Tối đa) | `Need = Max - Allocation` (Còn cần) |
| :---: | :---: | :---: | :---: |
| $P_0$ | $6$ | $12$ | $12 - 6 = 6$ |
| $P_1$ | $5$ | $8$ | $8 - 5 = 3$ |
| $P_2$ | $6$ | $13$ | $13 - 6 = 7$ |
| $P_3$ | $6$ | $14$ | $14 - 6 = 8$ |

   - **Tính số tài nguyên rỗi `Available` tại $S_1$:**

     $$\sum_{i=0}^{3} \text{Allocation}[i] = 6 + 5 + 6 + 6 = 23.$$

     $$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = 24 - 23 = 1.$$

   - **Kiểm tra tính ổn định (an toàn) của $S_1$ bằng thuật toán Banker:**
     - Khởi tạo: `Work = Available = 1`, `Finish = [False, False, False, False]`.
     - Kiểm tra điều kiện `Finish[i] == False` và `Need[i] <= Work` cho tất cả các tiến trình:
       - $P_0$: `Need[0] = 6 > 1` (không thỏa mãn).
       - $P_1$: `Need[1] = 3 > 1` (không thỏa mãn).
       - $P_2$: `Need[2] = 7 > 1` (không thỏa mãn).
       - $P_3$: `Need[3] = 8 > 1` (không thỏa mãn).
     - Không tồn tại bất kỳ tiến trình $P_i$ nào có thể hoàn thành để trả lại tài nguyên (`Finish = [False, False, False, False]`). Do đó không tồn tại chuỗi an toàn nào.
   - **Kết luận:** Trạng thái $S_1$ ở trên là một **trạng thái không ổn định (không an toàn)** cho hệ thống $4$ tiến trình và $24$ tài nguyên (nếu cả $4$ tiến trình cùng yêu cầu thêm tài nguyên đến mức tối đa `Max`, hệ thống sẽ rơi vào bế tắc toàn cục).

3. **Ví dụ chuyển từ trạng thái ổn định sang trạng thái không ổn định:**
   - Xét cùng hệ thống $4$ tiến trình $P_0, P_1, P_2, P_3$ và `Total = 24` tài nguyên tại trạng thái ban đầu $S_0$ cho bởi bảng dưới đây:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Tối đa) | `Need = Max - Allocation` (Còn cần) |
| :---: | :---: | :---: | :---: |
| $P_0$ | $6$ | $12$ | $12 - 6 = 6$ |
| $P_1$ | $5$ | $8$ | $8 - 5 = 3$ |
| $P_2$ | $6$ | $13$ | $13 - 6 = 7$ |
| $P_3$ | $4$ | $14$ | $14 - 4 = 10$ |

   - **Bước 1 — Chứng minh $S_0$ là trạng thái ổn định (an toàn):**
     - Tổng tài nguyên đã cấp phát tại $S_0$: $\sum_{i=0}^{3} \text{Allocation}[i] = 6 + 5 + 6 + 4 = 21$.
     - Tài nguyên rỗi: $\text{Available} = 24 - 21 = 3$.
     - Khởi tạo `Work = 3`, `Finish = [False, False, False, False]`:

| Bước | `Work` đầu bước | Tiến trình chọn $P_i$ | Kiểm tra điều kiện (`Need[i] <= Work`) | `Work = Work + Allocation[i]` | `Finish` |
| :---: | :---: | :---: | :--- | :---: | :---: |
| $1$ | $3$ | $P_1$ | `Need[1] = 3 <= 3` (Thỏa mãn) | $3 + 5 = 8$ | `[F, T, F, F]` |
| $2$ | $8$ | $P_0$ | `Need[0] = 6 <= 8` (Thỏa mãn) | $8 + 6 = 14$ | `[T, T, F, F]` |
| $3$ | $14$ | $P_2$ | `Need[2] = 7 <= 14` (Thỏa mãn) | $14 + 6 = 20$ | `[T, T, T, F]` |
| $4$ | $20$ | $P_3$ | `Need[3] = 10 <= 20` (Thỏa mãn) | $20 + 4 = 24$ | `[T, T, T, T]` |

     - Vì `Finish[i] == True` với mọi $i \in \{0, 1, 2, 3\}$ và tồn tại chuỗi an toàn $\langle P_1, P_0, P_2, P_3 \rangle$, trạng thái $S_0$ là **trạng thái ổn định (an toàn)**.

   - **Bước 2 — Sự kiện chuyển từ trạng thái ổn định $S_0$ sang trạng thái không ổn định $S_1$:**
     - Từ $S_0$, giả sử tiến trình $P_3$ gửi yêu cầu xin cấp thêm `Request[3] = 2` đơn vị tài nguyên.
     - Kiểm tra điều kiện yêu cầu tại $S_0$:
       - `Request[3] = 2 <= Need[3] = 10` (thỏa mãn).
       - `Request[3] = 2 <= Available = 3` (thỏa mãn).
     - Nếu hệ thống cấp ngay $2$ đơn vị tài nguyên này cho $P_3$ (không kiểm tra an toàn trước khi cấp phát thật), trạng thái hệ thống cập nhật thành:
       - $\text{Available} = 3 - 2 = 1$,
       - $\text{Allocation}[3] = 4 + 2 = 6$,
       - $\text{Need}[3] = 10 - 2 = 8$,
       - Các tiến trình $P_0, P_1, P_2$ giữ nguyên giá trị.
     - Đây chính là **trạng thái $S_1$** đã phân tích ở mục trên, trong đó $\text{Available} = 1 < \text{Need}[i]$ với mọi $i \in \{0, 1, 2, 3\}$, không có tiến trình nào chạy tiếp được.
     - Như vậy, chỉ bằng một yêu cầu hợp lệ `Request[3] = 2`, hệ thống đã **chuyển từ trạng thái ổn định $S_0$ sang trạng thái không ổn định $S_1$**. *(Nếu áp dụng đúng thuật toán Banker, khi giả định cấp thử dẫn tới $S_1$ không ổn định, hệ thống sẽ hoàn trả lại trạng thái $S_0$ và buộc $P_3$ phải chờ).*

**c) Ví dụ đồ thị và rút gọn đồ thị phân bố tài nguyên (`RAG`) để phát hiện tắc nghẽn ($2$ tiến trình):**

1. **Nguyên tắc rút gọn đồ thị phân bố tài nguyên (`RAG`):**
   - Trong đồ thị phân bố tài nguyên `RAG`: đỉnh tròn biểu diễn tiến trình $P_i$; đỉnh chữ nhật biểu diễn kiểu tài nguyên $R_j$ chứa các dấu chấm `*` ứng với số đơn vị thực thể; cung có hướng $P_i \to R_j$ biểu thị $P_i$ đang yêu cầu $1$ đơn vị $R_j$; cung có hướng $R_j \to P_i$ biểu thị $1$ đơn vị $R_j$ đang được cấp cho $P_i$.
   - **Thuật toán rút gọn đồ thị `RAG`:**
     - Một tiến trình $P_i$ được gọi là **không bị chặn (rút gọn được)** nếu mọi cung yêu cầu xuất phát từ $P_i$ đều có thể đáp ứng bằng số đơn vị tài nguyên đang rỗi hiện có.
     - Khi rút gọn $P_i$, ta **xóa đỉnh $P_i$ cùng toàn bộ các cung yêu cầu và cung cấp phát gắn với $P_i$** (trả lại các đơn vị tài nguyên $P_i$ đang giữ về trạng thái rỗi).
     - Lặp lại bước rút gọn cho đến khi không thể rút gọn thêm đỉnh nào: nếu **xóa hết được mọi tiến trình** thì **không có tắc nghẽn**; nếu **còn lại đồ thị con không rỗng** (các tiến trình không rút gọn được) thì hệ thống **đang bị tắc nghẽn** tại các tiến trình còn lại đó.

2. **Ví dụ 1 — Hệ thống $2$ tiến trình có tắc nghẽn (không rút gọn được):**
   - Xét hệ thống gồm $2$ tiến trình $P_1, P_2$ và $2$ kiểu tài nguyên $R_1$ ($1$ đơn vị), $R_2$ ($1$ đơn vị):
     - $R_1$ đã cấp phát đơn vị duy nhất của nó cho $P_1$ ($R_1 \to P_1$), và $P_1$ đang yêu cầu $R_2$ ($P_1 \to R_2$).
     - $R_2$ đã cấp phát đơn vị duy nhất của nó cho $P_2$ ($R_2 \to P_2$), và $P_2$ đang yêu cầu $R_1$ ($P_2 \to R_1$).
   - **Biểu diễn đồ thị `RAG` ban đầu:**

```text
          +---------+               +---------+
          |  R1 [*] |-------------->|   (P1)  |
          +---------+  cấp phát     +---------+
               ^                         |
       yêu cầu |                         | yêu cầu
               |                         v
          +---------+               +---------+
          |   (P2)  |<--------------|  R2 [*] |
          +---------+  cấp phát     +---------+
```

   - **Thực hiện rút gọn đồ thị `RAG`:**
     - Số đơn vị tài nguyên rỗi ban đầu: $R_1$ rỗi $= 0$, $R_2$ rỗi $= 0$.
     - Xét $P_1$: cần $1$ đơn vị $R_2$, nhưng $R_2$ rỗi $= 0 \implies$ **không rút gọn được $P_1$**.
     - Xét $P_2$: cần $1$ đơn vị $R_1$, nhưng $R_1$ rỗi $= 0 \implies$ **không rút gọn được $P_2$**.
   - **Kết luận phát hiện tắc nghẽn:** Quá trình rút gọn dừng ngay mà không xóa được tiến trình nào; đồ thị còn lại vẫn giữ nguyên tập $\{P_1, P_2\}$ tạo thành chu trình kín $P_1 \to R_2 \to P_2 \to R_1 \to P_1$ (chuyển sang *Đồ thị chờ đợi* là $P_1 \to P_2 \to P_1$). Do đó **hệ thống bị tắc nghẽn** gồm cả $2$ tiến trình $P_1$ và $P_2$.

3. **Ví dụ 2 — Minh họa thêm trường hợp rút gọn thành công (có chu trình nhưng không tắc nghẽn):**
   - Xét cùng $2$ tiến trình $P_1, P_2$ và $2$ tài nguyên $R_1, R_2$, nhưng nay $R_1$ có **$2$ đơn vị** ($1$ đơn vị cấp cho $P_1$, $1$ đơn vị còn rỗi), $R_2$ có $1$ đơn vị (cấp cho $P_2$), đồng thời $P_1 \to R_2$ và $P_2 \to R_1$:

```text
     Ban đầu: R1 có 2 đơn vị (1 cấp cho P1, 1 rỗi); R2 có 1 đơn vị (cấp cho P2)

          +------------+               +---------+
          | R1 [* | *] |-------------->|   (P1)  |
          +------------+   cấp phát    +---------+
                 ^                          |
         yêu cầu |                          | yêu cầu
                 |                          v
          +---------+                  +---------+
          |   (P2)  |<-----------------|  R2 [*] |
          +---------+    cấp phát      +---------+
```

   - **Các bước rút gọn đồ thị:**
     - **Bước 1:** Kiểm tra các tiến trình với lượng rỗi ban đầu ($R_1$ rỗi $= 1$, $R_2$ rỗi $= 0$). Tiến trình $P_2$ chỉ yêu cầu $1$ đơn vị $R_1$ và hiện $R_1$ còn $1$ đơn vị rỗi $\implies$ $P_2$ không bị chặn. **Rút gọn $P_2$**: xóa đỉnh $P_2$ cùng cung $P_2 \to R_1$ và cung $R_2 \to P_2$, giải phóng $1$ đơn vị $R_2$ về trạng thái rỗi ($R_1$ rỗi $= 1$, $R_2$ rỗi $= 1$).
     - **Bước 2:** Sau bước $1$, đồ thị chỉ còn $P_1 \to R_2$ và $R_1 \to P_1$. Vì $R_2$ nay có $1$ đơn vị rỗi, yêu cầu $P_1 \to R_2$ được đáp ứng $\implies$ **Rút gọn $P_1$**: xóa đỉnh $P_1$ cùng cung $P_1 \to R_2$ và cung $R_1 \to P_1$.
   - **Kết luận:** Toàn bộ các tiến trình trong đồ thị `RAG` đã được **rút gọn hoàn toàn** (đồ thị cuối rỗng), do đó dù ban đầu có chu trình nhưng **hệ thống không bị tắc nghẽn**.

---

### Câu 3

#### 1. Đề bài
- Khái niệm bộ nhớ ảo, ưu điểm của bộ nhớ ảo.
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo trang bằng phương án kết hợp, ưu điểm của phương án kết hợp.
- Tìm ví dụ truy cập để 2 chiến lược loại bỏ trang LRU và LFU loại bỏ 2 trang bộ nhớ khác nhau (được cấp 4 page frame).

#### 2. Kiến thức sử dụng
- **Nguyên lý Bộ nhớ ảo (Chương 3, Mục 3.1; Bản đồ kiến thức Mục 61):** Khái niệm bộ nhớ ảo (*Virtual Memory*), kỹ thuật phân trang theo yêu cầu (*Demand Paging*) và các lợi ích về không gian địa chỉ, mức độ đa chương, chi phí I/O.
- **Tổ chức bảng trang kết hợp TLB – RAM và xử lý Lỗi trang (Chương 3, Mục 2.4 và Mục 3.1; Bản đồ kiến thức Mục 58, 59, 61, 62):** Cấu trúc địa chỉ ảo $\langle p, d \rangle$, phương án kết hợp giữa Bộ đệm chuyển hóa địa chỉ (`TLB` — bộ nhớ kết hợp tốc độ cao) với Bảng trang trong RAM kèm bit `Valid–Invalid` ($v/i$), công thức thời gian truy nhập hiệu dụng (`EAT`) và quy trình $6$ bước xử lý ngắt *Page Fault*.
- **Chiến lược thay thế trang `LRU` và `LFU` (Chương 3, Mục 3.2; Bản đồ kiến thức Mục 66, 67):**
  - `LRU` (*Least Recently Used*): thay thế trang có lần truy cập cuối cùng cách xa thời điểm hiện tại nhất.
  - `LFU` (*Least Frequently Used*): thay thế trang có số lần truy cập (tần suất) ít nhất.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Bộ nhớ ảo & ưu điểm):** Định nghĩa bộ nhớ ảo theo đúng bản chất tách biệt không gian địa chỉ logic (ảo) khỏi bộ nhớ vật lý (RAM), kết hợp RAM với đĩa để nạp từng phần chương trình khi chạy. Liệt kê rõ $4$ ưu điểm chính (chạy chương trình lớn hơn RAM, tăng mức độ đa chương trình, giảm thời gian nạp/I/O, hỗ trợ chia sẻ và bảo vệ bộ nhớ).
- **Ý 2 (Biến đổi địa chỉ ảo theo trang bằng phương án kết hợp & ưu điểm):**
  - *Phương án kết hợp* trong tổ chức bộ nhớ ảo theo trang là phương án kết hợp **Bộ nhớ kết hợp tốc độ cao `TLB`** (lưu một phần các ánh xạ $\langle p, f \rangle$ hay dùng) với **Bảng trang đầy đủ đặt trong RAM** (lưu toàn bộ các trang kèm bit `Valid–Invalid`).
  - Vẽ sơ đồ khối ASCII đầy đủ $3$ nhánh xử lý: (1) *TLB Hit* $\to$ ghép ngay $\langle f, d \rangle$; (2) *TLB Miss* và bit bảng trang $= v$ $\to$ đọc $f$ từ RAM, cập nhật `TLB` và ghép $\langle f, d \rangle$; (3) *TLB Miss* và bit bảng trang $= i$ $\to$ ngắt *Page Fault*, thực hiện $6$ bước nạp trang từ đĩa vào RAM, cập nhật bảng trang và `TLB`, khởi động lại lệnh.
  - Trình bày rõ ưu điểm của phương án kết hợp về mặt tốc độ (`EAT` tiến gần $t_{\text{TLB}} + t_{\text{mem}}$ khi tỉ lệ trúng $\alpha$ cao) và chi phí/dung lượng (không phải mua bộ nhớ kết hợp dung lượng lớn quá đắt đỏ).
- **Ý 3 (Ví dụ `LRU` và `LFU` loại bỏ $2$ trang khác nhau với $4$ page frame):**
  - Cần tạo chuỗi truy cập với $4$ khung trang sao cho tại bước xảy ra thay thế trang đầu tiên (nạp trang thứ $5$ là `5`), trang ít được dùng gần đây nhất (nạn nhân của `LRU`) **khác hoàn toàn** trang có tần suất thấp nhất duy nhất (nạn nhân của `LFU`), không gây nhập nhằng do đồng hạng.
  - Chọn chuỗi $12$ truy cập (không lặp liền kề): `1, 2, 1, 3, 4, 1, 2, 3, 4, 3, 4, 5`.
    - $11$ bước đầu chỉ truy cập $4$ trang `{1, 2, 3, 4}` nên cả `LRU` và `LFU` đều giữ nguyên `{1, 2, 3, 4}` trong $4$ khung trang.
    - Trước bước $12$ (truy cập `5`): thời điểm dùng cuối của `1, 2, 3, 4` lần lượt là bước $6, 7, 10, 11$ $\implies$ `LRU` loại duy nhất **trang `1`**; trong khi tần suất truy cập của `1, 2, 3, 4` lần lượt là $3, 2, 3, 3$ $\implies$ `LFU` loại duy nhất **trang `2`**.
- **Lỗi dễ mất điểm:** Quên nhánh xử lý *Page Fault* (khi bit `Valid–Invalid = i`) trong sơ đồ bộ nhớ ảo; không phân tích ưu điểm của phương án kết hợp về tốc độ (`EAT`) và chi phí; hoặc chọn ví dụ `LRU`/`LFU` bị đồng hạng tần suất khiến kết quả phụ thuộc quy ước phá hòa mà không chỉ rõ.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm bộ nhớ ảo và ưu điểm của bộ nhớ ảo:**

1. **Khái niệm bộ nhớ ảo (*Virtual Memory*):**
   - **Bộ nhớ ảo** là kỹ thuật quản lý bộ nhớ tách biệt hoàn toàn **không gian bộ nhớ logic** (không gian địa chỉ ảo theo quan điểm của lập trình viên/tiến trình) khỏi **bộ nhớ vật lý thực tế** (dung lượng RAM hiện có).
   - Dựa trên nguyên lý *tính cục bộ tham chiếu* (tại mỗi thời điểm, tiến trình chỉ cần thực thi trên một tập con nhỏ các trang mã lệnh và dữ liệu), Hệ điều hành kết hợp bộ nhớ chính (RAM) với bộ nhớ ngoài (đĩa từ / vùng hoán đổi *swap*) để **chỉ nạp từng phần chương trình khi thực sự cần đến** (*Demand Paging*), qua đó tạo ra cho người dùng cảm giác có một không gian bộ nhớ liên tục lớn hơn rất nhiều so với dung lượng RAM vật lý.

2. **Ưu điểm của bộ nhớ ảo:**
   - **Thực thi được các chương trình lớn hơn RAM vật lý:** Lập trình viên không còn bị giới hạn bởi dung lượng bộ nhớ chính và không cần tự chia chương trình bằng kỹ thuật phủ lắp (*Overlays*) phức tạp.
   - **Tăng mức độ đa chương trình và hiệu suất sử dụng CPU:** Vì mỗi tiến trình chỉ cần một số khung trang nhất định đang hoạt động trong RAM thay vì toàn bộ chương trình, RAM có thể chứa đồng thời nhiều tiến trình hơn, giúp CPU ít bị rỗi hơn.
   - **Giảm thời gian và chi phí vào/ra (I/O) khi nạp hoặc tráo đổi tiến trình:** Không tốn thời gian đọc toàn bộ các phần ít dùng (như đoạn mã xử lý lỗi) từ đĩa vào RAM ngay lúc khởi chạy.
   - **Hỗ trợ chia sẻ bộ nhớ và bảo vệ không gian địa chỉ:** Dễ dàng ánh xạ các trang dùng chung (thư viện liên kết động, mã chương trình) vào không gian ảo của nhiều tiến trình và cô lập bảo vệ bộ nhớ giữa các tiến trình thông qua bảng trang.

**b) Quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo trang bằng phương án kết hợp và ưu điểm:**

1. **Cấu trúc của phương án kết hợp:**
   - Địa chỉ ảo do CPU phát ra gồm $2$ phần $\langle p, d \rangle$: **số hiệu trang ảo $p$** (*Page number*, gồm $m - n$ bit cao với không gian ảo $2^m$ bytes) và **độ lệch trong trang $d$** (*Page offset*, gồm $n$ bit thấp với kích thước trang $2^n$ bytes).
   - **Phương án kết hợp** phối hợp hai thành phần phần cứng – bộ nhớ để lưu và tra cứu ánh xạ trang:
     - **Bộ nhớ kết hợp tốc độ cao `TLB` (*Translation Look-aside Buffer*):** Bộ nhớ đệm có kích thước nhỏ (chứa một tập con các cặp $\langle p, f \rangle$ hay dùng gần đây), hỗ trợ tìm kiếm **song song** tất cả các phần tử trong cùng một chu kỳ.
     - **Bảng trang (*Page Table*) đặt trong bộ nhớ chính (RAM):** Lưu trữ ánh xạ đầy đủ mọi trang của tiến trình; mỗi phần tử (mục trang) chứa số hiệu khung trang vật lý $f$ và **bit trạng thái `Valid – Invalid` ($v/i$)** cho biết trang hiện đang nằm trong RAM (`v`) hay đang nằm trên đĩa/không hợp lệ (`i`).

2. **Sơ đồ biến đổi địa chỉ ảo theo trang bằng phương án kết hợp:**

```text
   Địa chỉ ảo <p, d> (từ CPU)
         |
         +------------------------------+
         | (1) Tra song song TLB        | (2) Nếu TLB Miss: tra Bảng trang (RAM)
         v                              v
   +-----------+  TLB Hit         +-------------+   bit = v (Valid)
   |    TLB    |----------> f     | Page Table  |--------------------> f
   |  (p -> f) |            |     | (p -> f,v/i)|  & cập nhật TLB      |
   +-----------+            |     +-------------+                      |
         |                  |           |                              |
         +--(TLB Miss)------+           | bit = i (Invalid)            |
                            |           v                              |
                            |     [Ngắt Lỗi trang - Page Fault]        |
                            |     -> HĐH nạp trang p từ Đĩa vào khung f|
                            |     -> Cập nhật Page Table (v) & TLB     |
                            |     -> Khởi động lại lệnh                |
                            v                                          v
                      +--------------------------------------------------+
                      | Ghép số hiệu khung f với độ lệch d -> <f, d>     |
                      | (Địa chỉ vật lý = f * Kích_thước_trang + d)      |
                      +--------------------------------------------------+
                                               |
                                               v
                                       Bộ nhớ chính (RAM)
```

3. **Các bước quá trình biến đổi địa chỉ ảo:**
   - **Bước 1 (Tách địa chỉ và tìm kiếm trên `TLB`):** CPU phát sinh địa chỉ ảo $\langle p, d \rangle$. Phần cứng `MMU` đưa số hiệu trang $p$ vào tìm kiếm đồng thời trên toàn bộ các mục của bộ nhớ kết hợp `TLB`.
   - **Bước 2 (Trường hợp `TLB Hit` — tìm thấy $p$ trong `TLB`):** `MMU` lấy ngay số hiệu khung trang vật lý $f$ tương ứng từ `TLB`, ghép với độ lệch $d$ thành địa chỉ vật lý $\langle f, d \rangle$ (tức $f \times 2^n + d$) để truy nhập trực tiếp RAM (chỉ tốn $1$ lần đọc/ghi RAM).
   - **Bước 3 (Trường hợp `TLB Miss` — không tìm thấy $p$ trong `TLB`):** `MMU` dùng thanh ghi cơ sở bảng trang (`PTBR`) cộng chỉ số $p$ để truy nhập mục thứ $p$ của Bảng trang trong RAM và kiểm tra bit `Valid – Invalid`:
     - **Nếu bit trạng thái là `v` (*Valid* — trang đang có trong RAM):**
       1. Đọc số hiệu khung trang $f$ từ Bảng trang.
       2. Nạp cặp ánh xạ $(p, f)$ vào `TLB` để tăng tốc các lần truy nhập sau (nếu `TLB` đầy thì thay thế một mục cũ).
       3. Ghép $f$ với $d$ tạo địa chỉ vật lý $\langle f, d \rangle$ và truy nhập dữ liệu trong RAM (trường hợp này tốn $2$ lần truy nhập RAM).
     - **Nếu bit trạng thái là `i` (*Invalid* — trang chưa được nạp vào RAM):**
       1. Phần cứng phát sinh ngắt **Lỗi trang (*Page Fault*)**, chuyển quyền điều khiển cho Hệ điều hành.
       2. Hệ điều hành kiểm tra bảng nội bộ trong `PCB`: nếu địa chỉ bất hợp pháp thì kết thúc tiến trình; nếu hợp lệ nhưng trang đang nằm trên đĩa thì tiến hành nạp trang.
       3. Tìm một khung trang trống $f$ trong RAM (nếu không còn khung trống, chạy thuật toán thay thế trang để chọn khung trang hy sinh, ghi nội dung ra đĩa nếu bit sửa đổi `Dirty = 1`).
       4. Đọc nội dung trang $p$ từ đĩa vào khung trang $f$.
       5. Cập nhật mục thứ $p$ trong Bảng trang với số khung $f$, đặt bit thành `v` (*Valid*) và cập nhật cặp $(p, f)$ vào `TLB`.
       6. Khởi động lại (*restart*) lệnh vừa bị ngắt; khi lệnh chạy lại, địa chỉ $\langle p, d \rangle$ được biến đổi thành $\langle f, d \rangle$ và truy nhập RAM thành công.

4. **Ưu điểm của phương án kết hợp:**
   - **Tăng tốc độ truy nhập bộ nhớ hiệu dụng (`EAT`):** Với $t_{\text{TLB}}$ là thời gian tra `TLB`, $t_{\text{mem}}$ là thời gian truy nhập RAM và $\alpha$ là tỉ lệ trúng `TLB` (*Hit ratio*), thời gian truy nhập hiệu dụng (khi trang hợp lệ trong RAM) là:

     $$\text{EAT} = \alpha\,(t_{\text{TLB}} + t_{\text{mem}}) + (1 - \alpha)\,(t_{\text{TLB}} + 2\,t_{\text{mem}}).$$

     Nhờ tính cục bộ tham chiếu, $\alpha$ thường rất cao ($95\% - 99\%$), nên phần lớn truy nhập chỉ mất gần $1$ lần chạm RAM thay vì $2$ lần như phương án chỉ đặt bảng trang trong RAM.
   - **Tiết kiệm chi phí phần cứng nhưng vẫn hỗ trợ không gian địa chỉ lớn:** Bộ nhớ kết hợp rất đắt tiền nên không thể dùng để chứa toàn bộ bảng trang hàng triệu phần tử; phương án kết hợp chỉ dùng `TLB` dung lượng nhỏ cho các trang hay dùng, còn bảng trang đầy đủ đặt trong RAM giá rẻ.
   - **Cân bằng tối ưu giữa hiệu năng và chi phí:** Khắc phục được cả nhược điểm tốc độ chậm của phương án chỉ dùng bảng trang trong RAM lẫn nhược điểm giới hạn kích thước/chi phí quá cao của phương án chỉ dùng bộ nhớ kết hợp.

**c) Ví dụ chuỗi truy cập để `LRU` và `LFU` loại bỏ $2$ trang bộ nhớ khác nhau (được cấp $4$ page frame):**

1. **Xây dựng ví dụ chuỗi truy cập:**
   - Giả sử tiến trình được cấp **$4$ khung trang vật lý** (*page frames*, ban đầu đều trống) và thực hiện chuỗi gồm $12$ lượt truy cập trang sau:

     $$1,\; 2,\; 1,\; 3,\; 4,\; 1,\; 2,\; 3,\; 4,\; 3,\; 4,\; 5$$

   - Trong $11$ bước đầu, tiến trình chỉ truy cập $4$ trang phân biệt $\{1, 2, 3, 4\}$ nên cả hai thuật toán đều nạp đầy $4$ khung trang bằng $\{1, 2, 3, 4\}$ mà chưa phải thay thế trang nào. Đến bước $12$ khi truy cập trang `5`, cả hai chiến lược đều gặp lỗi trang và phải chọn một trang trong $\{1, 2, 3, 4\}$ để loại bỏ.

2. **Mô phỏng chiến lược `LRU` (*Least Recently Used* — Ít được sử dụng gần đây nhất):**
   - **Nguyên tắc:** Khi cần thay thế, `LRU` chọn loại trang có **thời điểm sử dụng gần nhất xa thời điểm hiện tại nhất** (chỉ số bước truy cập cuối cùng nhỏ nhất).
   - Trong bảng dưới đây, mỗi ô ghi `trang(t)` với $t$ là **bước sử dụng gần nhất** của trang đó:

| Bước | $1$ | $2$ | $3$ | $4$ | $5$ | $6$ | $7$ | $8$ | $9$ | $10$ | $11$ | $12$ |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Trang truy cập** | **$1$** | **$2$** | **$1$** | **$3$** | **$4$** | **$1$** | **$2$** | **$3$** | **$4$** | **$3$** | **$4$** | **$5$** |
| **Khung 1** | `1`(1) | `1`(1) | `1`(3) | `1`(3) | `1`(3) | `1`(6) | `1`(6) | `1`(6) | `1`(6) | `1`(6) | `1`(6) | `5`(12) |
| **Khung 2** | — | `2`(2) | `2`(2) | `2`(2) | `2`(2) | `2`(2) | `2`(7) | `2`(7) | `2`(7) | `2`(7) | `2`(7) | `2`(7) |
| **Khung 3** | — | — | — | `3`(4) | `3`(4) | `3`(4) | `3`(4) | `3`(8) | `3`(8) | `3`(10) | `3`(10) | `3`(10) |
| **Khung 4** | — | — | — | — | `4`(5) | `4`(5) | `4`(5) | `4`(5) | `4`(9) | `4`(9) | `4`(11) | `4`(11) |
| **Trạng thái** | Lỗi | Lỗi | Trúng | Lỗi | Lỗi | Trúng | Trúng | Trúng | Trúng | Trúng | Trúng | **Lỗi (Loại `1`)** |

   - **Phân tích `LRU` tại bước $12$:** Ngay trước khi truy cập trang `5`, thời điểm sử dụng gần nhất của $4$ trang đang nằm trong RAM là: trang `1` (bước $6$), trang `2` (bước $7$), trang `3` (bước $10$), trang `4` (bước $11$). Trang ít được sử dụng gần đây nhất là **trang `1`** ($6 < 7 < 10 < 11$). Do đó **`LRU` loại bỏ trang `1`** (tổng số lỗi trang: $5$).

3. **Mô phỏng chiến lược `LFU` (*Least Frequently Used* — Ít được sử dụng nhất):**
   - **Nguyên tắc:** Duy trì bộ đếm tần suất (số lần truy cập) cho mỗi trang; khi cần thay thế, `LFU` chọn loại trang đang nằm trong bộ nhớ có **tần suất truy cập nhỏ nhất**.
   - Trong bảng dưới đây, mỗi ô ghi `trang(f)` với $f$ là **tổng số lần truy cập tích lũy** của trang đó:

| Bước | $1$ | $2$ | $3$ | $4$ | $5$ | $6$ | $7$ | $8$ | $9$ | $10$ | $11$ | $12$ |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Trang truy cập** | **$1$** | **$2$** | **$1$** | **$3$** | **$4$** | **$1$** | **$2$** | **$3$** | **$4$** | **$3$** | **$4$** | **$5$** |
| **Khung 1** | `1`(1) | `1`(1) | `1`(2) | `1`(2) | `1`(2) | `1`(3) | `1`(3) | `1`(3) | `1`(3) | `1`(3) | `1`(3) | `1`(3) |
| **Khung 2** | — | `2`(1) | `2`(1) | `2`(1) | `2`(1) | `2`(1) | `2`(2) | `2`(2) | `2`(2) | `2`(2) | `2`(2) | `5`(1) |
| **Khung 3** | — | — | — | `3`(1) | `3`(1) | `3`(1) | `3`(1) | `3`(2) | `3`(2) | `3`(3) | `3`(3) | `3`(3) |
| **Khung 4** | — | — | — | — | `4`(1) | `4`(1) | `4`(1) | `4`(1) | `4`(2) | `4`(2) | `4`(3) | `4`(3) |
| **Trạng thái** | Lỗi | Lỗi | Trúng | Lỗi | Lỗi | Trúng | Trúng | Trúng | Trúng | Trúng | Trúng | **Lỗi (Loại `2`)** |

   - **Phân tích `LFU` tại bước $12$:** Ngay trước khi truy cập trang `5`, số lần truy cập của $4$ trang đang nằm trong RAM là: $\text{freq}(1) = 3$, $\text{freq}(2) = 2$, $\text{freq}(3) = 3$, $\text{freq}(4) = 3$. Trang có tần suất sử dụng nhỏ nhất duy nhất là **trang `2`** ($2 < 3$). Do đó **`LFU` loại bỏ trang `2`** (tổng số lỗi trang: $5$).

4. **Kết luận:** Với ví dụ chuỗi truy cập $1, 2, 1, 3, 4, 1, 2, 3, 4, 3, 4, 5$ trên $4$ page frame, tại bước $12$ khi nạp trang `5`, chiến lược **`LRU` loại bỏ trang `1`** còn chiến lược **`LFU` loại bỏ trang `2`** (hai trang bộ nhớ khác nhau, hoàn toàn không có trường hợp đồng hạng).
