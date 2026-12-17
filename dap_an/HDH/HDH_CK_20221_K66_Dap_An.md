# Đáp Án Chi Tiết — Kỳ 20221 (Đề 2 — Toán tin K62) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20221_K66.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 2 — Kỳ 20221 (Nhóm ngành/Lớp/Khóa: Toán tin K62 — `HDH_CK_20221_K66.pdf`)

### Câu 1

#### 1. Đề bài
- Trình bày khái niệm hạt nhân HĐH.

#### 2. Kiến thức sử dụng
- **Khái niệm, vị trí và cấu trúc Hệ điều hành:** Chương 1 — Mục 1.2 (*Khái niệm, vị trí và mục tiêu của Hệ điều hành*), Mục 6.2 (*Các dịch vụ của Hệ điều hành và Lời gọi hệ thống*), Mục 6.3 (*Các mô hình cấu trúc Hệ điều hành*); Bản đồ kiến thức: Mục 2 (*Vị trí và Mục tiêu của Hệ điều hành*), Mục 16 (*Dịch vụ HĐH và Cơ chế chuyển chế độ User/Kernel*), Mục 17 (*4 Mô hình cấu trúc Hệ điều hành*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết nền tảng thuộc Chương 1 về thành phần cốt lõi nhất trong kiến trúc của một Hệ điều hành (*Kernel*).
- **Hướng tư duy:**
  - Nêu rõ bản chất của **hạt nhân (Kernel)**: phần mềm lõi được nạp khi khởi động và **luôn thường trú trong bộ nhớ chính (RAM)** suốt thời gian máy hoạt động.
  - Làm rõ cơ chế bảo vệ hai chế độ của CPU: **Chế độ nhân (*Kernel mode*)** và **Chế độ người dùng (*User mode*)**, cùng giao diện chuyển quyền qua **Lời gọi hệ thống (*System Calls*)** và ngắt/bẫy (*Trap*).
  - Liệt kê các nhóm chức năng trung tâm mà hạt nhân trực tiếp đảm nhiệm (quản lý tiến trình/luồng và CPU, quản lý bộ nhớ chính, quản lý thiết bị vào/ra và xử lý ngắt, quản lý hệ thống tệp và bảo vệ hệ thống).
  - Trình bày các mô hình tổ chức hạt nhân phổ biến (Hạt nhân nguyên khối *Monolithic Kernel*, Vi nhân *Microkernel*, Hạt nhân lai *Hybrid Kernel*) kèm sơ đồ minh họa vị trí của hạt nhân.
- **Lỗi dễ mất điểm:** Định nghĩa hạt nhân quá chung chung như "toàn bộ hệ điều hành", bỏ sót tính chất **luôn thường trú trong RAM**, bỏ sót cơ chế **chế độ đặc quyền (Kernel mode)** và giao tiếp thông qua **Lời gọi hệ thống**.

#### 4. Lời giải chuẩn tự luận

**1. Khái niệm và vị trí của Hạt nhân Hệ điều hành (Kernel):**
- **Định nghĩa:** **Hạt nhân (*Kernel*)** là thành phần phần mềm cốt lõi và trung tâm nhất của Hệ điều hành, đóng vai trò cầu nối trực tiếp giữa **phần cứng máy tính** và **các chương trình ứng dụng** (cùng giao diện người dùng như *Shell* hay *GUI*).
- **Đặc điểm thường trú:** Khi máy tính khởi động (*boot*), chương trình mồi sẽ nạp hạt nhân từ bộ nhớ phụ (đĩa) vào một vùng nhớ được bảo vệ riêng trong bộ nhớ chính (RAM). Hạt nhân **luôn thường trú trong RAM** trong suốt thời gian hệ thống hoạt động để sẵn sàng đáp ứng mọi yêu cầu dịch vụ và xử lý các ngắt phần cứng tức thì.
- **Cơ chế phân quyền thực thi (Bảo vệ phần cứng):** Hệ thống sử dụng tối thiểu $2$ chế độ thực thi được phân biệt bằng bit chế độ (*mode bit*) trên phần cứng CPU:
  - **Chế độ nhân (*Kernel mode / Supervisor mode*, `mode bit = 0`):** Mã lệnh của hạt nhân chạy ở chế độ đặc quyền cao nhất, có toàn quyền truy cập tập lệnh đặc quyền của CPU, bảng ngắt, thanh ghi quản lý bộ nhớ, bộ nhớ vật lý và các cổng thiết bị ngoại vi.
  - **Chế độ người dùng (*User mode*, `mode bit = 1`):** Các chương trình ứng dụng và tiến trình người dùng bị giới hạn quyền truy cập, không được phép tác động trực tiếp lên phần cứng hay vùng nhớ của tiến trình khác. Khi ứng dụng cần thực hiện thao tác đặc quyền (đọc/ghi tệp, cấp phát thêm bộ nhớ, tạo tiến trình, vào/ra thiết bị), nó phải gọi **Lời gọi hệ thống (*System Call*)** để phát sinh bẫy (*Trap*) chuyển CPU sang *Kernel mode*, trao quyền cho hạt nhân thực hiện hộ rồi trả kết quả về *User mode*.

**2. Sơ đồ vị trí hạt nhân trong kiến trúc Hệ điều hành:**

```text
  +---------------------------------------------------------------+
  |         Chương trình ứng dụng & Tiện ích (User Space)         |
  |             (Shell, Trình biên dịch, Ứng dụng...)             |
  +-------------------------------+-------------------------------+
                                  |  Lời gọi hệ thống (System Calls)
                                  v
  +===============================================================+
  |                HẠT NHÂN HỆ ĐIỀU HÀNH (KERNEL)                 |
  |                        (Kernel Mode)                          |
  |  +-------------------+  +---------------+  +---------------+  |
  |  | Quản lý tiến trình|  | Quản lý bộ nhớ|  | Hệ thống tệp  |  |
  |  | & Điều phối CPU   |  | chính & Ảo    |  | & Bảo vệ      |  |
  |  +-------------------+  +---------------+  +---------------+  |
  |  +---------------------------------------------------------+  |
  |  |       Xử lý ngắt (IVT/ISR) & Trình điều khiển (Drivers) |  |
  |  +---------------------------------------------------------+  |
  +===============================+===============================+
                                  |  Truy nhập trực tiếp
                                  v
  +---------------------------------------------------------------+
  |            Phần cứng máy tính (CPU, RAM, Đĩa, I/O)            |
  +---------------------------------------------------------------+
```

**3. Các chức năng cơ bản của Hạt nhân:**
1. **Quản lý tiến trình, luồng và điều phối CPU:** Tạo mới, kết thúc, tạm dừng/kích hoạt tiến trình; quản lý khối điều khiển tiến trình (`PCB`); thực hiện chuyển đổi ngữ cảnh (*Context Switch*); điều phối CPU theo các giải thuật (`FCFS`, `SJF`, `RR`, `MLFQ`...); cung cấp cơ chế đồng bộ hóa và truyền thông liên tiến trình (`IPC`).
2. **Quản lý bộ nhớ chính (RAM) và bộ nhớ ảo:** Theo dõi vùng nhớ trống/đã cấp phát; thiết lập bảng đoạn, bảng trang phối hợp với khối phần cứng `MMU`; xử lý ngắt lỗi trang (*Page Fault*) và bảo vệ cô lập không gian địa chỉ giữa các tiến trình.
3. **Quản lý vào/ra và xử lý ngắt:** Tiếp nhận mọi ngắt phần cứng/phần mềm, tra bảng vector ngắt (`IVT`), chạy trình phục vụ ngắt (`ISR`), quản lý vùng đệm và điều khiển thiết bị ngoại vi thông qua các trình điều khiển thiết bị (*Device Drivers*).
4. **Quản lý hệ thống tệp và bảo vệ an ninh hệ thống:** Kiểm soát truy nhập tài nguyên theo quyền hạn (đọc, ghi, thực thi), chuyển tiếp yêu cầu truy xuất đĩa tới lớp driver phần cứng và ngăn chặn mọi truy nhập bất hợp pháp gây treo hoặc phá hoại hệ thống.

**4. Các mô hình tổ chức Hạt nhân tiêu biểu:**
- **Hạt nhân nguyên khối (*Monolithic Kernel*):** Toàn bộ các mô-đun cốt lõi (quản lý tiến trình, bộ nhớ, hệ thống tệp, trình điều khiển thiết bị) được biên dịch chung và chạy trong cùng một không gian địa chỉ đặc quyền *Kernel mode*. Ưu điểm là tốc độ giao tiếp nội bộ rất nhanh; nhược điểm là nhân cồng kềnh và một lỗi ở driver có thể làm sập toàn hệ thống (tiêu biểu: UNIX truyền thống, Linux).
- **Vi nhân (*Microkernel* — Mô hình Khách–Chủ):** Tối giản hóa phần hạt nhân, chỉ giữ lại các chức năng tối thiểu nhất là truyền thông liên tiến trình (`IPC`), quản lý bộ nhớ cơ bản và điều phối CPU mức thấp. Các dịch vụ còn lại (quản lý tệp, mạng, driver...) được đưa lên chạy như các tiến trình máy chủ ở *User mode*. Ưu điểm là ổn định, bảo mật, dễ mở rộng; nhược điểm là tốn chi phí chuyển đổi ngữ cảnh và gửi thông điệp (tiêu biểu: Mach, QNX).
- **Hạt nhân lai (*Hybrid Kernel*):** Kết hợp ưu điểm của cả hai mô hình trên: giữ các thành phần quan trọng nhạy cảm hiệu năng trong không gian nhân nhưng tổ chức theo kiến trúc mô-đun tách bạch với giao diện truyền thông điệp rõ ràng (tiêu biểu: Windows NT/Windows, XNU của macOS).

---

### Câu 2

#### 1. Đề bài
- Các điều kiện có thể dẫn tới xuất hiện tắc nghẽn (*deadlock*).
- Nguyên tắc của thuật toán Banker. Tìm ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $2$ loại tài nguyên (loại $A$ có $10$, loại $B$ có $14$).

#### 2. Kiến thức sử dụng
- **Bế tắc (*Deadlock*) và 4 điều kiện cần:** Chương 2 — Mục 5.1 (*Khái niệm, 4 Điều kiện cần của bế tắc và Đồ thị RAG*); Bản đồ kiến thức: Mục 42 (*Bế tắc (Deadlock) & 4 Điều kiện cần (Coffman)*) và Mục 43 (*Đồ thị cung cấp tài nguyên (RAG) & Tiêu chuẩn chu trình*).
- **Phòng tránh bế tắc và Thuật toán Nhà băng (*Banker's Algorithm*):** Chương 2 — Mục 5.3 (*Phòng tránh bế tắc (Deadlock Avoidance) & Thuật toán Nhà băng (Banker's Algorithm)*); Bản đồ kiến thức: Mục 45 (*Trạng thái an toàn (Safe State) & Chuỗi an toàn*) và Mục 46 (*Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu 2 gồm 2 phần kinh điển của Chương 2: lý thuyết về điều kiện phát sinh tắc nghẽn và thuật toán Banker kèm bài toán tự thiết kế phản ví dụ trạng thái không ổn định (không an toàn) đa tài nguyên.
- **Hướng tư duy:**
  - Ở ý (a): định nghĩa ngắn gọn tắc nghẽn (*Deadlock*) rồi phát biểu chính xác $4$ điều kiện cần Coffman (*Tài nguyên găng / Loại trừ lẫn nhau*, *Giữ và chờ đợi*, *Không trưng dụng*, *Chờ đợi vòng tròn*), nhấn mạnh điều kiện **xảy ra đồng thời** và liên hệ với tiêu chuẩn chu trình trên đồ thị `RAG`.
  - Ở ý (b): nêu rõ nguyên tắc "cho vay an toàn" của thuật toán Banker, liệt kê đầy đủ cấu trúc dữ liệu (`Available`, `Max`, `Allocation`, `Need = Max - Allocation`) và 2 thuật toán thành phần (*Kiểm tra an toàn* và *Xử lý yêu cầu tài nguyên* kèm bước hoàn trả khi không an toàn).
  - Để thiết kế ví dụ trạng thái **không ổn định** cho $4$ tiến trình ($P_0, P_1, P_2, P_3$) và $2$ loại tài nguyên $\text{Total} = (10, 14)$:
    - Chọn ma trận `Allocation` sao cho $\sum \text{Allocation} \le (10, 14)$ và $\text{Available} = \text{Total} - \sum \text{Allocation} \ge (0, 0)$.
    - Chọn `Max` hợp lệ ($0 \le \text{Allocation}[i] \le \text{Max}[i] \le \text{Total}$) sao cho chạy thuật toán kiểm tra an toàn `Safety()` bị tắc nghẽn trước khi hoàn tất cả $4$ tiến trình (cụ thể, cho $P_0$ hoàn thành trước rồi các tiến trình $P_1, P_2, P_3$ còn lại đều có `Need > Work` nên không thể chọn bất kỳ tiến trình nào tiếp theo).
- **Lỗi dễ mất điểm:** Quên nhấn mạnh $4$ điều kiện tắc nghẽn phải **xảy ra đồng thời**; viết thiếu điều kiện hoàn trả trạng thái giả định trong nguyên tắc Banker; hoặc chọn ví dụ không hợp lệ ($\sum \text{Allocation} > \text{Total}$, hoặc `Max > Total`, hoặc thực chất vẫn tồn tại một chuỗi an toàn khác).

#### 4. Lời giải chuẩn tự luận

**a) Các điều kiện có thể dẫn tới xuất hiện tắc nghẽn (*Deadlock*)**

- **Khái niệm tắc nghẽn (*Deadlock*):** Một tập hợp các tiến trình ở trong trạng thái tắc nghẽn khi mỗi tiến trình trong tập đều đang nắm giữ một số tài nguyên và đồng thời chờ đợi được cấp phát thêm tài nguyên mà tài nguyên đó lại đang bị một tiến trình khác trong chính tập đó chiếm giữ. Kết quả là không tiến trình nào có thể tiếp tục thực hiện hoặc giải phóng tài nguyên.
- **Bốn (04) điều kiện cần (Điều kiện Coffman) dẫn tới xuất hiện tắc nghẽn:** Tắc nghẽn chỉ có thể xảy ra khi cả $4$ điều kiện sau **đồng thời tồn tại** trong hệ thống:
  1. **Loại trừ tương hỗ / Tài nguyên găng (*Mutual Exclusion*):** Ít nhất một loại tài nguyên không thể dùng chung đồng thời; tại mỗi thời điểm chỉ có tối đa một tiến trình được quyền sử dụng một thực thể của tài nguyên đó (nếu tiến trình khác yêu cầu thì buộc phải chờ cho đến khi tài nguyên được giải phóng).
  2. **Giữ và chờ đợi (*Hold and Wait*):** Có ít nhất một tiến trình đang chiếm giữ một hoặc nhiều tài nguyên nhưng vẫn tiếp tục yêu cầu và chờ được cấp phát thêm các tài nguyên khác đang bị tiến trình khác nắm giữ.
  3. **Không trưng dụng (*No Preemption*):** Tài nguyên đã cấp phát cho một tiến trình không thể bị hệ điều hành cưỡng bức thu hồi giữa chừng; tài nguyên chỉ được giải phóng một cách tự nguyện sau khi tiến trình sở hữu sử dụng xong.
  4. **Chờ đợi vòng tròn (*Circular Wait*):** Tồn tại một chu trình khép kín gồm $k$ tiến trình $\{P_{i_0}, P_{i_1}, \dots, P_{i_{k-1}}\}$ ($k \ge 2$) sao cho $P_{i_0}$ chờ tài nguyên do $P_{i_1}$ giữ, $P_{i_1}$ chờ tài nguyên do $P_{i_2}$ giữ, ..., và $P_{i_{k-1}}$ chờ tài nguyên do $P_{i_0}$ giữ.
- **Liên hệ với Đồ thị cung cấp tài nguyên (`RAG`):**
  - Nếu đồ thị `RAG` **không có chu trình** thì hệ thống chắc chắn **không có tắc nghẽn**.
  - Nếu đồ thị `RAG` **có chu trình**: trong trường hợp mỗi loại tài nguyên chỉ có $1$ thực thể, tồn tại chu trình là điều kiện **cần và đủ** gây tắc nghẽn; trong trường hợp có loại tài nguyên gồm nhiều thực thể, tồn tại chu trình chỉ là điều kiện **cần** (có khả năng dẫn tới tắc nghẽn chứ chưa chắc chắn tắc nghẽn).

---

**b) Nguyên tắc của thuật toán Banker và ví dụ trạng thái không ổn định**

**1. Nguyên tắc của thuật toán Banker (*Banker's Algorithm* — E. Dijkstra):**
- **Ý tưởng cốt lõi:** Thuật toán thuộc nhóm **phòng tránh tắc nghẽn (*Deadlock Avoidance*)**, hoạt động tương tự nguyên tắc của một chủ ngân hàng cho vay vốn: trước khi đồng ý cấp phát thêm tài nguyên cho một tiến trình, hệ điều hành phải kiểm tra trước xem sau khi cấp phát, hệ thống có vẫn giữ được ở **trạng thái ổn định (an toàn — *Safe State*)** hay không (tức là còn đủ khả năng lần lượt đáp ứng hết nhu cầu tối đa của mọi tiến trình theo một thứ tự nào đó). Nếu an toàn mới cấp phát thật; nếu không an toàn thì từ chối tạm thời và bắt tiến trình chờ.
- **Các cấu trúc dữ liệu quản lý** (với $n$ tiến trình và $m$ loại tài nguyên):
  - Vector $\text{Available}[1..m]$: số đơn vị tài nguyên mỗi loại hiện còn rỗi trong hệ thống ($\text{Available} = \text{Total} - \sum \text{Allocation}$).
  - Ma trận $\text{Max}[n \times m]$: nhu cầu tài nguyên tối đa mà mỗi tiến trình đã khai báo trước.
  - Ma trận $\text{Allocation}[n \times m]$: số tài nguyên mỗi loại đã cấp phát cho từng tiến trình tại thời điểm hiện tại.
  - Ma trận $\text{Need}[n \times m]$: số tài nguyên mỗi loại mà từng tiến trình còn cần yêu cầu thêm tối đa để hoàn thành công việc, được tính bởi:

    $$\text{Need}[i, j] = \text{Max}[i, j] - \text{Allocation}[i, j].$$

- **Quy trình thực thi gồm $2$ thuật toán con:**
  1. **Thuật toán kiểm tra an toàn (`Safety`):**
     - Khởi tạo $\text{Work} = \text{Available}$ và $\text{Finish}[i] = \text{False}$ với mọi $i = 0, \dots, n - 1$.
     - Lặp lại việc tìm một tiến trình $P_i$ thỏa mãn đồng thời $\text{Finish}[i] == \text{False}$ và $\text{Need}[i] \le \text{Work}$ (so sánh từng thành phần). Nếu tìm thấy, giả định $P_i$ chạy xong và trả lại tài nguyên: cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$ và đặt $\text{Finish}[i] = \text{True}$.
     - Nếu mọi $\text{Finish}[i] == \text{True}$ thì hệ thống ở **trạng thái ổn định (an toàn)** và dãy thứ tự chọn các $P_i$ là một **chuỗi an toàn**. Ngược lại, nếu không còn tiến trình nào thỏa mãn mà vẫn còn $\text{Finish}[i] == \text{False}$ thì hệ thống ở **trạng thái không ổn định (không an toàn)**.
  2. **Thuật toán xử lý yêu cầu cấp phát (`Resource-Request`):** Khi tiến trình $P_i$ gửi yêu cầu $\text{Request}_i$:
     - Bước 1: Kiểm tra $\text{Request}_i \le \text{Need}[i]$ (nếu sai, báo lỗi vượt quá nhu cầu khai báo tối đa).
     - Bước 2: Kiểm tra $\text{Request}_i \le \text{Available}$ (nếu sai, $P_i$ phải chờ vì hiện chưa đủ tài nguyên rỗi).
     - Bước 3: **Giả định cấp phát** tạm thời:
       - $\text{Available}' = \text{Available} - \text{Request}_i$
       - $\text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}_i$
       - $\text{Need}'[i] = \text{Need}[i] - \text{Request}_i$
     - Bước 4: Gọi thuật toán `Safety()` trên trạng thái giả định mới. Nếu kết quả là **an toàn**, xác nhận cấp phát chính thức cho $P_i$. Ngược lại, nếu **không an toàn**, hệ điều hành phải **hoàn trả lại trạng thái cũ** (hủy bỏ cấp phát giả định) và bắt $P_i$ phải chờ.

**2. Ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $2$ loại tài nguyên ($A = 10$, $B = 14$):**

Xét hệ thống gồm $4$ tiến trình $P_0, P_1, P_2, P_3$ và $2$ loại tài nguyên $A, B$ có tổng tài nguyên là $\text{Total} = (10, 14)$. Xét trạng thái phân phối tài nguyên hiện thời như sau:

| Tiến trình | `Allocation` $(A, B)$ | `Max` $(A, B)$ | `Need = Max - Allocation` $(A, B)$ |
| :---: | :---: | :---: | :---: |
| $P_0$ | $(2, 1)$ | $(3, 3)$ | $(1, 2)$ |
| $P_1$ | $(3, 4)$ | $(8, 9)$ | $(5, 5)$ |
| $P_2$ | $(2, 4)$ | $(6, 10)$ | $(4, 6)$ |
| $P_3$ | $(2, 3)$ | $(7, 8)$ | $(5, 5)$ |
| **Tổng `Allocation`** | **$(9, 12)$** | — | — |

- **Kiểm tra tính hợp lệ của dữ liệu:** Với mọi tiến trình $i \in \{0, 1, 2, 3\}$, ta đều có $(0, 0) \le \text{Allocation}[i] \le \text{Max}[i] \le \text{Total} = (10, 14)$ và $\sum \text{Allocation} = (9, 12) \le (10, 14)$.
- **Tính vector tài nguyên rỗi `Available`:**

$$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = (10, 14) - (9, 12) = (1, 2).$$

- **Chạy thuật toán kiểm tra an toàn `Safety()` từng bước:**
  - Khởi tạo $\text{Work} = \text{Available} = (1, 2)$ và $\text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}]$.

| Bước | `Work` đầu bước | Tiến trình xét | Kiểm tra $\text{Finish}[i] = \text{False}$ và $\text{Need}[i] \le \text{Work}$ | Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$ | Cập nhật `Finish` |
| :---: | :---: | :---: | :--- | :---: | :---: |
| $1$ | $(1, 2)$ | $P_0, P_1, P_2, P_3$ | - $P_0$: $(1, 2) \le (1, 2)$ (**Thỏa mãn**)<br>- $P_1$: $(5, 5) \not\le (1, 2)$<br>- $P_2$: $(4, 6) \not\le (1, 2)$<br>- $P_3$: $(5, 5) \not\le (1, 2)$<br>$\implies$ Chọn duy nhất **$P_0$** | $(1, 2) + (2, 1) = (3, 3)$ | `[T, F, F, F]` |
| $2$ | $(3, 3)$ | $P_1, P_2, P_3$ | - $P_1$: $(5, 5) \not\le (3, 3)$ (thiếu $A$ và $B$)<br>- $P_2$: $(4, 6) \not\le (3, 3)$ (thiếu $A$ và $B$)<br>- $P_3$: $(5, 5) \not\le (3, 3)$ (thiếu $A$ và $B$)<br>$\implies$ **Không còn tiến trình nào thỏa mãn $\implies$ Dừng** | — | `[T, F, F, F]` |

- **Kết luận chứng minh chặt chẽ:**
  - Tại thời điểm ban đầu với $\text{Work} = (1, 2)$, **chỉ có duy nhất $P_0$** thỏa mãn điều kiện $\text{Need}[0] \le \text{Work}$ để chạy trước.
  - Sau khi $P_0$ hoàn thành và hoàn trả tài nguyên, lượng tài nguyên rỗi lớn nhất có thể thu hồi được là $\text{Work} = (3, 3)$.
  - Tuy nhiên, cả $3$ tiến trình còn lại $P_1, P_2, P_3$ đều cần tối thiểu $4$ đơn vị tài nguyên $A$ và $5$ đơn vị tài nguyên $B$ ($\text{Need}[1] = (5, 5)$, $\text{Need}[2] = (4, 6)$, $\text{Need}[3] = (5, 5)$) — đều lớn hơn $(3, 3)$.
  - Do đó, **không tồn tại bất kỳ chuỗi an toàn nào** để tất cả $4$ tiến trình cùng hoàn thành. Hệ thống trong ví dụ trên đang ở **trạng thái không ổn định (không an toàn)** (nếu $P_1, P_2, P_3$ đồng thời yêu cầu tiếp tài nguyên tới mức `Max` của mình thì hệ thống chắc chắn rơi vào tắc nghẽn).

---

### Câu 3

#### 1. Đề bài
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo kết hợp trang, đoạn bằng phương án ánh xạ trực tiếp. Tính thời gian truy cập hiệu dụng trong trường hợp này nếu xác suất tìm thấy là $90\%$, thời gian truy cập bộ nhớ là $10\text{ns}$.
- Trình bày chiến lược loại bỏ trang theo cơ chế LFU.
- Tìm ví dụ truy cập để $2$ chiến lược loại bỏ trang FIFO và LFU loại bỏ $2$ trang khác nhau (được cấp $4$ page frame).

#### 2. Kiến thức sử dụng
- **Chiến lược phân trang, kết hợp Phân đoạn – Phân trang và Bộ nhớ ảo:** Chương 3 — Mục 2.4 (*Chiến lược phân trang (Paging), Phân trang nhiều mức và Bộ đệm TLB*), Mục 2.5 (*Chiến lược kết hợp Phân đoạn – Phân trang (Segmented Paging)*), Mục 3.1 (*Nguyên lý Bộ nhớ ảo và Quy trình xử lý lỗi trang (Page Fault)*); Bản đồ kiến thức: Mục 58, Mục 59, Mục 60, Mục 61, Mục 62.
- **Chiến lược thay thế trang (`FIFO` và `LFU`):** Chương 3 — Mục 3.2 (*Bốn (04) chiến lược thay thế trang (Page Replacement Algorithms)* — Mục con *(1) FIFO* và *(4) Các thuật toán dựa trên bộ đếm tần suất sử dụng (LFU & MFU)*); Bản đồ kiến thức: Mục 64 (*Chiến lược thay thế trang FIFO và Nghịch lý Bélády*) và Mục 67 (*Các thuật toán đếm tần suất (LFU, MFU) & Tổng hợp so sánh*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Biến đổi địa chỉ ảo kết hợp trang–đoạn & Thời gian truy cập hiệu dụng `EAT`):**
  - Trong tổ chức bộ nhớ ảo kết hợp trang, đoạn (*Segmented Paging*), không gian địa chỉ của tiến trình được chia thành các **đoạn (Segments)** mang ý nghĩa logic, và mỗi đoạn tiếp tục được chia nhỏ thành các **trang (Pages)** có kích thước cố định bằng kích thước **khung trang (Frames)** trong RAM. Địa chỉ ảo do CPU phát ra có dạng bộ $3$: $\langle s, p, d \rangle$.
  - Theo **phương án ánh xạ trực tiếp** (tra cứu trực tiếp cấu trúc bảng trong RAM qua thanh ghi cơ sở `STBR`, không qua bộ nhớ kết hợp tìm kiếm song song): MMU dùng $s$ tra vào **Bảng đoạn** (lấy địa chỉ cơ sở và độ dài của bảng trang tương ứng với đoạn $s$), kiểm tra giới hạn $p$, rồi dùng $p$ tra vào **Bảng trang** của đoạn $s$ (kiểm tra bit hiện diện `Valid–Invalid` và lấy số hiệu khung $f$), cuối cùng ghép $\langle f, d \rangle$ thành địa chỉ vật lý truy cập RAM (nếu `bit = Invalid` thì phát sinh ngắt **Lỗi trang — *Page Fault***). Tổng cộng mất $3$ lần truy cập RAM cho một thao tác đọc/ghi dữ liệu hợp lệ.
  - Về bài toán **tính thời gian truy cập hiệu dụng (`EAT`)** với dữ kiện *"xác suất tìm thấy là $90\%$, thời gian truy cập bộ nhớ là $10\text{ ns}$"*: đề bài không cho tường minh thời gian tra bộ đệm ánh xạ nhanh ($t_{\text{cache}}/t_{\text{TLB}}$) cũng như thời gian phục vụ lỗi trang từ đĩa ($T_{\text{pf}}$). Vì vậy, cần trình bày rõ cách tính chuẩn theo ngữ cảnh bộ nhớ đệm ánh xạ địa chỉ (khi tìm thấy trong bộ đệm nhanh với $t_{\text{đệm}} \approx 0$ thì chỉ mất $1 \times 10\text{ ns}$, còn khi không tìm thấy phải đi đủ $3$ lần truy cập bộ nhớ chính mất $3 \times 10\text{ ns} = 30\text{ ns}$), đồng thời ghi chú đầy đủ công thức tổng quát theo $t_{\text{đệm}}$ hoặc theo thời gian lỗi trang $T_{\text{pf}}$ để đảm bảo chặt chẽ tuyệt đối.
- **Ý 2 (Chiến lược `LFU`):** Mô tả đầy đủ bộ đếm tần suất sử dụng, quy tắc nạp mới/trúng trang/thay thế, cách xử lý khi có nhiều trang đồng hạng tần suất nhỏ nhất, cơ chế suy giảm theo thời gian (*aging*), ưu và nhược điểm.
- **Ý 3 (Ví dụ `FIFO` và `LFU` loại bỏ $2$ trang khác nhau với $4$ khung trang):** Thiết kế chuỗi $1, 2, 3, 4, 1, 3, 4, 5$ trên $4$ khung trang (`F1..F4`) sao cho tại bước $8$ (truy cập `5`), `FIFO` loại trang `1` (vào sớm nhất) còn `LFU` loại trang `2` (có tần suất nhỏ nhất **duy nhất** bằng $1$, không xảy ra đồng hạng).
- **Lỗi dễ mất điểm:** Nhầm sang địa chỉ $2$ chiều $\langle p, d \rangle$ thay vì bộ $3$ $\langle s, p, d \rangle$; quên bước kiểm tra giới hạn đoạn/số trang và bước xử lý Lỗi trang (`Page Fault`); hoặc chọn ví dụ `LFU` bị trùng tần suất ở nhiều trang dẫn tới phụ thuộc vào quy tắc phá hòa.

#### 4. Lời giải chuẩn tự luận

**a) Quá trình biến đổi địa chỉ ảo trong tổ chức bộ nhớ ảo kết hợp trang, đoạn bằng phương án ánh xạ trực tiếp và tính thời gian truy cập hiệu dụng**

**1. Tổ chức bộ nhớ ảo kết hợp trang, đoạn (*Segmented Paging*):**
- Chương trình được chia thành các **đoạn (Segments)** theo cấu trúc logic (mã lệnh, dữ liệu, ngăn xếp...); mỗi đoạn lại được chia tiếp thành các **trang (Pages)** có kích thước cố định bằng kích thước khung trang vật lý ($2^n$ bytes).
- Địa chỉ ảo do CPU sinh ra gồm $3$ thành phần $\langle s, p, d \rangle$:
  - **$s$**: số hiệu đoạn (*Segment number*).
  - **$p$**: số hiệu trang bên trong đoạn $s$ (*Page number*).
  - **$d$**: độ lệch bên trong trang (*Page offset*, gồm $n$ bit thấp).
- Mỗi tiến trình có một **Bảng đoạn (*Segment Table*)** đặt trong RAM, định vị bởi thanh ghi cơ sở **`STBR`** (*Segment-Table Base Register*) và thanh ghi giới hạn **`STLR`** (*Segment-Table Length Register*). Mỗi phần tử thứ $s$ của Bảng đoạn lưu: **địa chỉ cơ sở của Bảng trang** thuộc đoạn $s$ (`PT_Base_s`), **độ dài/giới hạn số trang** của đoạn $s$ (`Limit_s`), và các bit bảo vệ.
- Mỗi đoạn $s$ có một **Bảng trang (*Page Table*)** riêng đặt trong RAM. Mỗi phần tử thứ $p$ trong Bảng trang lưu: **số hiệu khung trang vật lý $f$**, **bit hiện diện `Valid – Invalid` (`v/i`)** (cho biết trang đã nằm trong RAM hay đang nằm trên đĩa), cùng các bit `Reference`, `Dirty`, quyền truy cập.

**2. Sơ đồ khối và các bước biến đổi địa chỉ ảo $\langle s, p, d \rangle$ bằng phương án ánh xạ trực tiếp:**

```text
    Địa chỉ ảo <s, p, d> (từ CPU)
       |       |       |
       |       |       +-----------------------------------------------+
       |       +-----------------------------------+                   |
       v                                           |                   |
  [Kiểm tra 0 <= s < STLR]                         |                   |
       | (Hợp lệ)                                  |                   |
       v                                           |                   |
  +--------+   (1) Tra trực tiếp (STBR + s)        |                   |
  |  STBR  | -----------------------------> Bảng đoạn (RAM)            |
  +--------+                                +---------------------+    |
                                            | Mục s:              |    |
                                            | [PT_Base_s | Limit] |    |
                                            +----+-----------+----+    |
                                                 |           |         |
                                                 |   [Kiểm tra p < Limit]
                                                 |           | (Hợp lệ)|
                                                 v           v         |
                                            (2) Tra trực tiếp          |
                                                (PT_Base_s + p)        |
                                                 |                     |
                                                 v                     |
                                            Bảng trang của đoạn s (RAM)|
                                            +---------------------+    |
                                            | Mục p: [v/i |  f  ] |    |
                                            +----------+----+-----+    |
                                                       |    |          |
                                          bit = i      |    | bit = v  |
                                       (Page Fault)    |    | (Valid)  |
                                          |            |    |          |
                                          v            |    v          |
                             [Ngắt Lỗi trang]          |  +---+--------+---+
                             -> HĐH nạp trang p        |  |   f   |    d   |
                                từ đĩa vào RAM         |  +-------+--------+
                             -> Cập nhật Bảng trang    |   Địa chỉ vật lý
                             -> Chạy lại lệnh          |          |
                                                       |          v
                                                       |  (3) Truy cập RAM
```

Quy trình thực hiện chi tiết qua $5$ bước:
- **Bước 1 (Kiểm tra chỉ số đoạn $s$):** Khối phần cứng `MMU` kiểm tra $0 \le s < \text{STLR}$. Nếu $s \ge \text{STLR}$, CPU phát sinh ngắt lỗi vi phạm phạm vi đoạn.
- **Bước 2 (Tra trực tiếp Bảng đoạn trong RAM — truy cập bộ nhớ lần 1):** `MMU` cộng địa chỉ cơ sở trong `STBR` với độ dời của mục thứ $s$ để đọc trực tiếp phần tử $s$ trong Bảng đoạn đặt tại RAM, thu được địa chỉ bắt đầu của Bảng trang đoạn $s$ (`PT_Base_s`) và giới hạn số trang của đoạn (`Limit_s`).
- **Bước 3 (Kiểm tra chỉ số trang $p$ và tra trực tiếp Bảng trang trong RAM — truy cập bộ nhớ lần 2):** `MMU` kiểm tra $0 \le p < \text{Limit}_s$ (nếu sai, báo lỗi truy cập ngoài giới hạn đoạn). Nếu hợp lệ, `MMU` cộng `PT_Base_s` với độ dời của mục $p$ để đọc trực tiếp phần tử $p$ trong Bảng trang ở RAM và kiểm tra bit `Valid – Invalid`:
  - **Nếu `bit = v` (*Valid* — trang đang nằm trong RAM):** `MMU` đọc số hiệu khung trang vật lý $f$ từ Bảng trang rồi chuyển sang Bước 4.
  - **Nếu `bit = i` (*Invalid* — trang chưa nằm trong RAM):** Nếu trang không thuộc vùng nhớ hợp lệ của tiến trình thì hủy tiến trình; ngược lại, phần cứng phát sinh ngắt **Lỗi trang (*Page Fault*)**, chuyển quyền cho Hệ điều hành thực hiện $6$ bước: (i) lưu ngữ cảnh vào `PCB`; (ii) xác định vị trí trang trên đĩa; (iii) tìm khung trống $f$ trong RAM (hoặc chạy thuật toán thay thế trang nếu RAM đầy, ghi trang nạn nhân ra đĩa nếu `Dirty = 1`); (iv) nạp trang $p$ từ đĩa vào khung $f$; (v) cập nhật mục $p$ trong Bảng trang thành số khung $f$ và đặt `bit = v`; (vi) khôi phục trạng thái và khởi động lại lệnh gây lỗi.
- **Bước 4 (Tạo địa chỉ vật lý):** `MMU` ghép số hiệu khung $f$ với độ lệch $d$ (giữ nguyên $n$ bit thấp) để tạo thành địa chỉ vật lý hoàn chỉnh:

$$\text{Địa chỉ vật lý} = f \times 2^n + d.$$

- **Bước 5 (Truy cập dữ liệu — truy cập bộ nhớ lần 3):** Phần cứng đưa địa chỉ vật lý ra bus địa chỉ để đọc/ghi dữ liệu thực tế tại bộ nhớ chính (RAM). Như vậy, với phương án ánh xạ trực tiếp hoàn toàn qua bảng trong RAM (không qua bộ đệm nhanh), một lần truy nhập dữ liệu hợp lệ tốn **$3$ lần truy cập bộ nhớ chính** ($3 \times t_{\text{mem}}$).

*(Ghi chú về trường hợp dùng bảng ánh xạ nhanh / bộ đệm địa chỉ ánh xạ trực tiếp: Nếu hệ thống có thêm bộ đệm dịch địa chỉ nhanh đặt trước RAM sử dụng ánh xạ trực tiếp theo chỉ mục, `MMU` sẽ kiểm tra bộ đệm trước; nếu trúng thì lấy ngay $f$ và chỉ tốn $1$ lần truy cập RAM để đọc dữ liệu, nếu trượt mới phải tra đủ Bảng đoạn và Bảng trang trong RAM rồi mới đọc dữ liệu — tốn $3$ lần truy cập RAM).*

**3. Tính thời gian truy cập hiệu dụng (`EAT`):**

Đề bài cho: xác suất tìm thấy là $h = 90\% = 0{,}9$, thời gian truy cập bộ nhớ chính là $t_{\text{mem}} = 10\text{ ns}$ (và không cho thời gian tra bộ đệm nhanh $t_{\text{đệm}}$ hay thời gian phục vụ lỗi trang từ đĩa $T_{\text{pf}}$). Để chặt chẽ theo đúng giả thiết chuẩn trong bài giảng:

- **Trường hợp chuẩn (xác suất tìm thấy $90\%$ là tỷ lệ tìm thấy ánh xạ trang trong bộ đệm dịch địa chỉ nhanh / thanh ghi ánh xạ trực tiếp, thời gian tra bộ đệm không đáng kể $t_{\text{đệm}} \approx 0$):**
  - **Khi tìm thấy** (xác suất $h = 0{,}9$): hệ thống có ngay số hiệu khung trang vật lý $f$, chỉ cần thực hiện **$1$ lần** truy cập bộ nhớ chính để đọc/ghi dữ liệu:

    $$T_{\text{hit}} = 1 \times t_{\text{mem}} = 10\text{ ns}.$$

  - **Khi không tìm thấy** (xác suất $1 - h = 0{,}1$): hệ thống phải thực hiện tuần tự **$3$ lần** truy cập bộ nhớ chính (lần 1 đọc Bảng đoạn, lần 2 đọc Bảng trang, lần 3 đọc/ghi dữ liệu tại địa chỉ vật lý):

    $$T_{\text{miss}} = 3 \times t_{\text{mem}} = 3 \times 10 = 30\text{ ns}.$$

  - Thời gian truy cập hiệu dụng (`EAT`) là:

    $$\text{EAT} = 0{,}9 \times 10 + 0{,}1 \times 30 = 9 + 3 = 12\text{ ns}.$$

  *(Nếu bộ đệm dịch địa chỉ có thời gian tra là $t_{\text{đệm}} > 0$ thì công thức tổng quát là $\text{EAT} = 0{,}9\,(t_{\text{đệm}} + 10) + 0{,}1\,(t_{\text{đệm}} + 30) = t_{\text{đệm}} + 12\text{ ns}$).*

- **Ghi chú bổ sung (trường hợp không có bộ đệm nhanh, xác suất tìm thấy $90\%$ được hiểu là xác suất trang có mặt sẵn trong RAM — không xảy ra lỗi trang):**
  - Khi trang có trong RAM (xác suất $0{,}9$): mất $3 \times 10 = 30\text{ ns}$.
  - Khi không có trong RAM (xác suất lỗi trang $p = 0{,}1$): tốn thời gian phục vụ lỗi trang từ đĩa $T_{\text{pf}}$ (chưa cho số liệu cụ thể), nên thời gian truy cập hiệu dụng biểu diễn theo $T_{\text{pf}}$ là:

    $$\text{EAT} = 0{,}9 \times 30 + 0{,}1 \times T_{\text{pf}} = 27 + 0{,}1\,T_{\text{pf}}\text{ (ns)}$$

    (hoặc $0{,}9 \times 30 + 0{,}1 \times (30 + T_{\text{pf}}) = 30 + 0{,}1\,T_{\text{pf}}\text{ ns}$ nếu $T_{\text{pf}}$ chưa tính $3$ lần chạm RAM khi chạy lại lệnh).

---

**b) Chiến lược loại bỏ trang theo cơ chế `LFU` (*Least Frequently Used*)**

1. **Nguyên lý cơ bản:**
   - Dựa trên giả thuyết rằng những trang có tần suất được sử dụng tích cực nhiều lần là những trang quan trọng của chương trình và nhiều khả năng tiếp tục được dùng lại; ngược lại, trang nào có số lần sử dụng ít nhất thì ít giá trị giữ lại nhất.
2. **Cơ chế hoạt động:**
   - Hệ điều hành duy trì một **bộ đếm tần suất sử dụng (`count`)** gắn với mỗi trang đang nằm trong bộ nhớ chính (RAM).
   - **Khi nạp trang mới vào khung trang:** bộ đếm của trang đó được khởi tạo bằng $1$ (`count = 1`).
   - **Khi truy cập trúng trang đã có trong RAM (*Hit*):** bộ đếm của trang đó được tăng thêm $1$ (`count = count + 1`).
   - **Khi xảy ra lỗi trang (*Page Fault*) và tất cả các khung trang đều đã đầy:** chiến lược `LFU` duyệt toàn bộ các trang hiện có trong RAM và **chọn loại bỏ trang có giá trị bộ đếm `count` nhỏ nhất**. Nếu có nhiều trang cùng đạt giá trị `count` nhỏ nhất (đồng hạng), hệ điều hành dùng quy tắc phụ để phá hòa (thường là theo `FIFO` — loại trang vào lâu nhất, hoặc theo `LRU` — loại trang lâu chưa dùng nhất).
   - **Cải tiến chống lỗi trang cũ tích lũy (*Aging*):** Để tránh tình trạng một trang được truy cập rất nhiều ở giai đoạn đầu (nên `count` rất lớn) nhưng sau đó không bao giờ dùng nữa vẫn chiếm giữ khung trang mãi mãi, các hệ thống thực tế thường định kỳ dịch phải $1$ bit bộ đếm của mọi trang (chia đôi giá trị `count` theo chu kỳ đồng hồ) để giảm dần trọng số của các lần truy cập quá khứ.
3. **Ưu điểm và nhược điểm:**
   - **Ưu điểm:** Phản ánh chính xác mức độ "nóng" (tầm quan trọng lâu dài) của trang; tận dụng tốt cho các chương trình có một tập trang lõi được truy cập lặp đi lặp lại thường xuyên.
   - **Nhược điểm:** Chi phí phần cứng/quản lý cao hơn `FIFO` (phải cập nhật bộ đếm ở mọi lần truy cập bộ nhớ); phản ứng chậm với sự thay đổi pha làm việc của chương trình nếu không có cơ chế giảm dần (*aging*); và bản thân `LFU` không đảm bảo tính chất thuật toán ngăn xếp như `LRU`.

---

**c) Ví dụ truy cập để `FIFO` và `LFU` loại bỏ $2$ trang khác nhau (được cấp $4$ page frame)**

- **Quy ước thuật toán và chuỗi truy cập:**
  - Hệ thống cấp cho tiến trình **$4$ khung trang vật lý** (`F1`, `F2`, `F3`, `F4`), ban đầu đều trống.
  - **Chiến lược `FIFO`:** Khi bộ nhớ đầy và có lỗi trang, chọn loại bỏ trang được nạp vào bộ nhớ **lâu nhất** (đứng đầu hàng đợi `FIFO`; các lần trúng trang *Hit* không làm thay đổi thứ tự hàng đợi).
  - **Chiến lược `LFU`:** Khi nạp mới đặt bộ đếm bằng $1$, mỗi lần trúng trang tăng bộ đếm lên $1$; khi bộ nhớ đầy và có lỗi trang, chọn loại bỏ trang có **bộ đếm nhỏ nhất**.
  - **Chọn chuỗi gồm $8$ lượt truy cập trang sau:**

    $$1,\; 2,\; 3,\; 4,\; 1,\; 3,\; 4,\; 5$$

**1. Mô phỏng chạy tay thuật toán `FIFO` trên $4$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | Hàng đợi `FIFO` (cũ $\to$ mới) | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | **$1$** | `1` | — | — | — | `[1]` | **Lỗi trang** (nạp `1`) |
| $2$ | **$2$** | `1` | `2` | — | — | `[1, 2]` | **Lỗi trang** (nạp `2`) |
| $3$ | **$3$** | `1` | `2` | `3` | — | `[1, 2, 3]` | **Lỗi trang** (nạp `3`) |
| $4$ | **$4$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | **Lỗi trang** (nạp `4`) |
| $5$ | **$1$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $6$ | **$3$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $7$ | **$4$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $8$ | **$5$** | **`5`** | `2` | `3` | `4` | `[2, 3, 4, 5]` | **Lỗi trang** — **Loại trang `1`** (vào sớm nhất), nạp `5` |

- **Kết quả `FIFO`:** Tổng số lỗi trang là $5$. Tại bước $8$ khi nạp trang `5`, chiến lược `FIFO` loại bỏ **trang `1`**.

**2. Mô phỏng chạy tay thuật toán `LFU` trên $4$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | Tần suất các trang trong RAM | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | **$1$** | `1`(1) | — | — | — | `1:1` | **Lỗi trang** (nạp `1`) |
| $2$ | **$2$** | `1`(1) | `2`(1) | — | — | `1:1, 2:1` | **Lỗi trang** (nạp `2`) |
| $3$ | **$3$** | `1`(1) | `2`(1) | `3`(1) | — | `1:1, 2:1, 3:1` | **Lỗi trang** (nạp `3`) |
| $4$ | **$4$** | `1`(1) | `2`(1) | `3`(1) | `4`(1) | `1:1, 2:1, 3:1, 4:1` | **Lỗi trang** (nạp `4`) |
| $5$ | **$1$** | `1`(2) | `2`(1) | `3`(1) | `4`(1) | `1:2, 2:1, 3:1, 4:1` | Trúng trang (*Hit*) |
| $6$ | **$3$** | `1`(2) | `2`(1) | `3`(2) | `4`(1) | `1:2, 2:1, 3:2, 4:1` | Trúng trang (*Hit*) |
| $7$ | **$4$** | `1`(2) | `2`(1) | `3`(2) | `4`(2) | `1:2, 2:1, 3:2, 4:2` | Trúng trang (*Hit*) |
| $8$ | **$5$** | `1`(2) | **`5`**(1) | `3`(2) | `4`(2) | `1:2, 3:2, 4:2, 5:1` | **Lỗi trang** — **Loại trang `2`** ($\min = 1$), nạp `5` |

*(Số trong ngoặc đơn là bộ đếm tần suất sử dụng hiện tại của trang tương ứng trong khung trang).*

- **Kết quả `LFU`:** Ngay trước bước $8$, tần suất của $4$ trang đang nằm trong RAM là: $\text{count}(1) = 2$, $\text{count}(2) = 1$, $\text{count}(3) = 2$, $\text{count}(4) = 2$. Trang `2` có tần suất nhỏ nhất **duy nhất** bằng $1$ (không xảy ra đồng hạng nên không phụ thuộc vào quy tắc phá hòa), do đó `LFU` chọn loại bỏ **trang `2`**. Tổng số lỗi trang là $5$.

**3. Kết luận:** Với chuỗi truy cập $1, 2, 3, 4, 1, 3, 4, 5$ trên $4$ page frame, tại bước thay thế trang (bước $8$), chiến lược **`FIFO` loại bỏ trang `1`** trong khi chiến lược **`LFU` loại bỏ trang `2`** — là $2$ trang khác nhau.

---

### Câu 4

#### 1. Đề bài
- Lập lịch theo cơ chế SRT (*Shortest-remaining-time-first*), cho ví dụ và tính thời gian chờ trung bình.
- Thay đổi hệ thống file dùng ánh xạ block (kích thước block $8\text{ kbytes}$) khi:
  - Truy cập block cuối của file `Doc0.txt`.
  - Tạo file `doc1.txt` kích thước $10\text{ KByte}$.
  - Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa.
  - Ghi thêm vào file `doc1.txt` $2\text{ KByte}$ nữa.

  Cho trạng thái $8$ block đĩa ban đầu:

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` | `(2)` `Doc0.txt (1)` | `(3)` |
| `(4)` `Doc0.txt (2)` | `(5)` | `(6)` | `(7)` |

#### 2. Kiến thức sử dụng
- **Điều phối CPU có trưng dụng — Thời gian còn lại ngắn nhất (`SRT` / `SRTF`):** Chương 2 — Mục 3.1 (*Chu kỳ CPU – I/O và Điều phối có trưng dụng vs Không trưng dụng*), Mục 3.2 (*Năm (05) tiêu chuẩn đánh giá giải thuật điều phối CPU*), Mục 3.3 (*Sáu (06) thuật toán điều phối CPU kinh điển — (2) Công việc ngắn nhất trước (SJF & SRTF)*); Bản đồ kiến thức: Mục 28, Mục 29, Mục 31.
- **Cài đặt hệ thống File và Ánh xạ khối (*Block Allocation*):** Chương 4 — Mục 2.1 (*Cài đặt thư mục và Ba (03) phương pháp phân phối vùng lưu trữ*) và Mục 2.2 (*Quản lý vùng lưu trữ tự do*); Bản đồ kiến thức: Mục 72 (*Ba phương pháp phân phối vùng lưu trữ*) và Mục 74 (*Quản lý vùng lưu trữ tự do*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Lập lịch `SRT`):**
  - Trình bày chính xác định nghĩa, nguyên tắc hoạt động **có trưng dụng (*Preemptive*)** của thuật toán `SRT` (luôn so sánh thời gian xử lý còn lại của tiến trình đang chạy với tiến trình mới vừa vào `Ready-queue`), nêu ưu – nhược điểm (tối ưu thời gian chờ trung bình nhưng có nguy cơ gây nạn đói *Starvation* cho tiến trình dài và khó biết trước chính xác thời gian CPU burst).
  - Thiết kế ví dụ $4$ tiến trình có thời điểm đến lệch nhau sao cho **xảy ra trưng dụng CPU thực sự** giữa chừng; vẽ sơ đồ Gantt ASCII rõ mọi mốc thời gian, lập bảng tính đủ Thời điểm đến ($T_{\text{đến}}$), Thời gian CPU ($T_{\text{CPU}}$), Thời điểm hoàn thành ($T_{\text{xong}}$), Thời gian lưu hệ thống ($T_{\text{ht}} = T_{\text{xong}} - T_{\text{đến}}$), Thời gian chờ ($T_{\text{chờ}} = T_{\text{ht}} - T_{\text{CPU}}$) và tính chính xác thời gian chờ trung bình.
- **Ý 2 (Thay đổi hệ thống file dùng ánh xạ block, kích thước $1\text{ block} = 8\text{ KB}$):**
  - Đọc kỹ trạng thái $8$ block ban đầu `(0)..(7)`: `Doc0.txt` đang chiếm $3$ block `(0), (2), (4)` với ánh xạ `0 -> (0)`, `1 -> (2)`, `2 -> (4)`. Các block trống ban đầu gồm `(1), (3), (5), (6), (7)`.
  - Xử lý cẩn thận từng thao tác theo thứ tự:
    1. *Truy cập block cuối của `Doc0.txt`*: thao tác đọc không làm thay đổi trạng thái cấp phát trên đĩa (vẫn truy cập block `(4)` qua bảng ánh xạ của `Doc0.txt`).
    2. *Tạo `doc1.txt` ($10\text{ KB}$)*: cần $\lceil 10/8 \rceil = 2$ block $\to$ cấp `(1)` và `(3)`; block `(3)` chứa $2\text{ KB}$, còn dư $6\text{ KB}$ trống.
    3. *Ghi thêm $14\text{ KB}$ vào `doc1.txt`*: tổng kích thước là $10 + 14 = 24\text{ KB} \implies \lceil 24/8 \rceil = 3$ block. Vì $6\text{ KB}$ đầu lấp vừa phần dư của block `(3)` và $8\text{ KB}$ còn lại chiếm trọn $1$ block mới là `(5)`, lúc này cả $3$ block `(1), (3), (5)` của `doc1.txt` đều đầy $100\%$ ($0\text{ KB}$ dư).
    4. *Ghi thêm $2\text{ KB}$ vào `doc1.txt`*: tổng kích thước là $24 + 2 = 26\text{ KB} \implies \lceil 26/8 \rceil = 4$ block. Do block `(5)` đã đầy hoàn toàn nên phải cấp thêm $1$ block mới là `(6)` để chứa $2\text{ KB}$ mới (dư $6\text{ KB}$ phân mảnh nội).
- **Lỗi dễ mất điểm:** Lấy ví dụ `SRT` mà các tiến trình cùng đến tại $t = 0$ (lúc đó bị suy biến thành `SJF` không trưng dụng); hoặc ở bài file lại quên thao tác đọc đầu tiên không làm thay đổi đĩa, hoặc quên tận dụng $6\text{ KB}$ trống ở block `(3)` khi ghi thêm $14\text{ KB}$.

#### 4. Lời giải chuẩn tự luận

**a) Lập lịch theo cơ chế `SRT` (*Shortest-Remaining-Time-First*) và ví dụ tính thời gian chờ trung bình**

**1. Nguyên lý của thuật toán `SRT`:**
- **Định nghĩa:** **SRT (*Shortest-Remaining-Time-First* — Thời gian còn lại ngắn nhất trước)** là phiên bản **có trưng dụng (*Preemptive*)** của thuật toán điều phối công việc ngắn nhất trước (`SJF`).
- **Cơ chế hoạt động:**
  - Tại mỗi thời điểm lập lịch, bộ điều phối chọn tiến trình trong hàng đợi sẵn sàng (`Ready-queue`) có **thời gian thực thi CPU còn lại nhỏ nhất** để cấp CPU. Nếu có nhiều tiến trình có thời gian còn lại bằng nhau thì ưu tiên theo `FCFS` (tiến trình đến trước chạy trước).
  - Khi một tiến trình mới đi vào hàng đợi `Ready`, hệ điều hành so sánh thời gian CPU burst của tiến trình mới với **thời gian CPU còn lại** của tiến trình đang thực thi (`Running`). Nếu thời gian burst của tiến trình mới **nhỏ hơn hẳn** thời gian còn lại của tiến trình đang chạy, hệ điều hành **trưng dụng ngay CPU**: tạm dừng tiến trình đang chạy, đưa phần còn lại của nó về hàng đợi `Ready` và cấp CPU cho tiến trình mới.
- **Ưu điểm và nhược điểm:**
  - *Ưu điểm:* Đạt được **thời gian chờ trung bình nhỏ nhất (tối ưu)** trong tất cả các thuật toán điều phối cho cùng một tập tiến trình đã biết trước thời gian CPU burst.
  - *Nhược điểm:* Các tiến trình có thời gian xử lý dài có thể bị trì hoãn vô hạn nếu liên tục xuất hiện các tiến trình ngắn hơn (**nạn đói — *Starvation***); phát sinh thêm chi phí chuyển đổi ngữ cảnh khi trưng dụng; và trong thực tế rất khó biết chính xác độ dài chu kỳ CPU tiếp theo của tiến trình (thường phải ước lượng bằng trung bình hàm mũ từ lịch sử chạy).

**2. Ví dụ minh họa và tính thời gian chờ trung bình:**

Xét $4$ tiến trình $P_1, P_2, P_3, P_4$ vào hệ thống với thông số sau (đơn vị: $\text{ms}$):

| Tiến trình | Thời điểm đến ($T_{\text{đến}}$) | Thời gian sử dụng CPU ($T_{\text{CPU}}$) |
| :---: | :---: | :---: |
| $P_1$ | $0$ | $8$ |
| $P_2$ | $1$ | $4$ |
| $P_3$ | $2$ | $9$ |
| $P_4$ | $3$ | $5$ |

**Diễn biến lập lịch `SRT` từng mốc thời gian:**
- **$t = 0$:** Chỉ có $P_1$ (cần $8$) trong hệ thống $\implies$ cấp CPU cho **$P_1$**.
- **$t = 1$:** $P_1$ đã chạy $1\text{ ms}$, còn lại $8 - 1 = 7\text{ ms}$. Lúc này $P_2$ đến với $T_{\text{CPU}} = 4 < 7$ $\implies$ **trưng dụng $P_1$**, cấp CPU cho **$P_2$**.
- **$t = 2$:** $P_2$ đã chạy $1\text{ ms}$, còn lại $4 - 1 = 3\text{ ms}$. $P_3$ đến với $T_{\text{CPU}} = 9 > 3$ $\implies$ **$P_2$** tiếp tục chạy.
- **$t = 3$:** $P_2$ còn lại $2\text{ ms}$. $P_4$ đến với $T_{\text{CPU}} = 5 > 2$ $\implies$ **$P_2$** tiếp tục chạy cho đến khi hoàn thành tại $t = 5$.
- **$t = 5$:** $P_2$ kết thúc. Các tiến trình đang chờ trong `Ready-queue` gồm: $P_1$ (còn $7$), $P_3$ (còn $9$), $P_4$ (còn $5$). Chọn tiến trình có thời gian còn lại nhỏ nhất là **$P_4$** ($5$) chạy từ $t = 5$ đến $t = 10$.
- **$t = 10$:** $P_4$ kết thúc. Còn $P_1$ (còn $7$) và $P_3$ (còn $9$). Chọn **$P_1$** ($7$) chạy từ $t = 10$ đến $t = 17$.
- **$t = 17$:** $P_1$ kết thúc. Chỉ còn **$P_3$** ($9$) chạy từ $t = 17$ đến $t = 26$.

**Sơ đồ Gantt:**

```text
+-----+--------+---------+-----------+-------------+
| P1  |   P2   |   P4    |    P1     |     P3      |
+-----+--------+---------+-----------+-------------+
0     1        5         10          17            26
```

**Bảng tính thời gian hoàn thành, lưu hệ thống và thời gian chờ:**

| Tiến trình | $T_{\text{đến}}$ | $T_{\text{CPU}}$ | $T_{\text{xong}}$ | Thời gian lưu hệ thống ($T_{\text{ht}} = T_{\text{xong}} - T_{\text{đến}}$) | Thời gian chờ ($T_{\text{chờ}} = T_{\text{ht}} - T_{\text{CPU}}$) |
| :---: | :---: | :---: | :---: | :---: | :---: |
| $P_1$ | $0$ | $8$ | $17$ | $17 - 0 = 17$ | $17 - 8 = 9$ (chờ từ $1 \to 10$) |
| $P_2$ | $1$ | $4$ | $5$ | $5 - 1 = 4$ | $4 - 4 = 0$ |
| $P_3$ | $2$ | $9$ | $26$ | $26 - 2 = 24$ | $24 - 9 = 15$ (chờ từ $2 \to 17$) |
| $P_4$ | $3$ | $5$ | $10$ | $10 - 3 = 7$ | $7 - 5 = 2$ (chờ từ $3 \to 5$) |

- **Thời gian lưu hệ thống trung bình:**

$$\overline{T}_{\text{ht}} = \frac{17 + 4 + 24 + 7}{4} = \frac{52}{4} = 13\text{ ms}.$$

- **Thời gian chờ trung bình:**

$$\overline{T}_{\text{chờ}} = \frac{9 + 0 + 15 + 2}{4} = \frac{26}{4} = 6{,}5\text{ ms}.$$

---

**b) Mô phỏng thay đổi hệ thống file dùng ánh xạ block (kích thước $1\text{ block} = 8\text{ KB}$)**

**Phân tích trạng thái đĩa ban đầu:**
- Đĩa có $8$ block vật lý đánh số từ `(0)` đến `(7)`, kích thước mỗi block là $8\text{ KB}$.
- File `Doc0.txt` gồm $3$ block logic đánh số $0, 1, 2$ đang được ánh xạ không liên tiếp tới các block vật lý: `0 -> (0)`, `1 -> (2)`, `2 -> (4)`.
- Các block trống ban đầu ($5$ block): `(1), (3), (5), (6), (7)`.
- **Quy ước cấp phát:** Khi cần cấp block mới cho file, hệ thống lấy các block trống có chỉ số nhỏ nhất hiện có (tăng dần từ `(0)` đến `(7)`).

**1. Bước 1: Truy cập block cuối của file `Doc0.txt`**
- Block cuối của `Doc0.txt` là block logic thứ $2$, tức `Doc0.txt (2)`.
- Hệ thống tra bảng ánh xạ block của `Doc0.txt` thấy mục chỉ số $2$ trỏ tới block vật lý `(4)`, từ đó truy nhập trực tiếp đến block `(4)` để đọc dữ liệu.
- Vì đây chỉ là thao tác **đọc / truy cập** dữ liệu có sẵn, không cấp phát thêm hay giải phóng block nào nên **trạng thái $8$ block trên đĩa không thay đổi**.

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` | `(2)` `Doc0.txt (1)` | `(3)` |
| `(4)` `Doc0.txt (2)` | `(5)` | `(6)` | `(7)` |

**2. Bước 2: Tạo file `doc1.txt` kích thước $10\text{ KByte}$**
- Số block cần cấp cho `doc1.txt`:

$$\left\lceil \frac{10\text{ KB}}{8\text{ KB}} \right\rceil = 2\text{ blocks}.$$

- Trong đó: block logic `doc1.txt (0)` chứa trọn $8\text{ KB}$ đầu tiên; block logic `doc1.txt (1)` chứa $10 - 8 = 2\text{ KB}$ dữ liệu còn lại (và còn dư $8 - 2 = 6\text{ KB}$ chưa sử dụng ở cuối block).
- Chọn $2$ block trống có chỉ số nhỏ nhất hiện có là `(1)` và `(3)`:
  - Gán `(1)` $\leftarrow$ `doc1.txt (0)`.
  - Gán `(3)` $\leftarrow$ `doc1.txt (1)`.
- Bảng ánh xạ block của `doc1.txt`: `0 -> (1)`, `1 -> (3)`.
- Các block trống còn lại ($3$ block): `(5), (6), (7)`.

**Trạng thái $8$ block đĩa sau Bước 2:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (2)` | `(5)` | `(6)` | `(7)` |

**3. Bước 3: Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa**
- Trước khi ghi thêm, `doc1.txt` có kích thước $10\text{ KB}$, đang chiếm $2$ block `(1)` và `(3)`, trong đó block cuối `(3)` mới chứa $2\text{ KB}$ và còn trống $6\text{ KB}$.
- Tổng kích thước mới của `doc1.txt` là:

$$10\text{ KB} + 14\text{ KB} = 24\text{ KB}.$$

- Tổng số block `doc1.txt` cần dùng:

$$\left\lceil \frac{24\text{ KB}}{8\text{ KB}} \right\rceil = 3\text{ blocks}.$$

- Cụ thể: $6\text{ KB}$ đầu của phần ghi thêm lấp đầy phần trống còn lại trong block `doc1.txt (1)` tại `(3)` (đủ $8\text{ KB}$); phần dữ liệu còn lại $14 - 6 = 8\text{ KB}$ vừa đủ lấp đầy **$1$ block mới** là `doc1.txt (2)`.
- Chọn block trống chỉ số nhỏ nhất hiện có là `(5)` để gán cho `doc1.txt (2)`.
- Bảng ánh xạ block của `doc1.txt`: `0 -> (1)`, `1 -> (3)`, `2 -> (5)` (cả $3$ block đều đầy hoàn toàn, phần dư $= 0\text{ KB}$).
- Các block trống còn lại ($2$ block): `(6), (7)`.

**Trạng thái $8$ block đĩa sau Bước 3:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (2)` | `(5)` `doc1.txt (2)` | `(6)` | `(7)` |

**4. Bước 4: Ghi thêm vào file `doc1.txt` $2\text{ KByte}$ nữa**
- Do block cuối cùng `doc1.txt (2)` tại `(5)` đã được ghi đầy $8\text{ KB}$ ở Bước 3, việc ghi thêm $2\text{ KB}$ làm tổng kích thước của `doc1.txt` tăng lên:

$$24\text{ KB} + 2\text{ KB} = 26\text{ KB}.$$

- Tổng số block `doc1.txt` cần dùng:

$$\left\lceil \frac{26\text{ KB}}{8\text{ KB}} \right\rceil = 4\text{ blocks}.$$

- Hệ thống phải cấp thêm đúng $4 - 3 = 1$ block mới là `doc1.txt (3)` để chứa $2\text{ KB}$ dữ liệu mới (phân mảnh nội ở block cuối cùng là $8 - 2 = 6\text{ KB}$).
- Chọn block trống chỉ số nhỏ nhất hiện có là `(6)` để gán cho `doc1.txt (3)`.
- Bảng ánh xạ block cuối cùng của `doc1.txt`: `0 -> (1)`, `1 -> (3)`, `2 -> (5)`, `3 -> (6)`.
- Block trống còn lại cuối cùng ($1$ block): `(7)`.

**Trạng thái $8$ block đĩa sau Bước 4 (trạng thái cuối cùng):**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (2)` | `(5)` `doc1.txt (2)` | `(6)` `doc1.txt (3)` | `(7)` |

---

### Câu 5

#### 1. Đề bài
- Mô hình kinh tế của phần mềm tự do. Bản quyền phần mềm mã mở.
- Cú pháp lệnh trong Linux/UNIX, ví dụ.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng về Phần mềm tự do (`GNU GPL` / `FSF`), Bản quyền phần mềm mã mở (`OSI`) và Hệ điều hành Linux/UNIX** (theo quy chuẩn bổ trợ ngoài giáo trình C1–C5 của môn Hệ điều hành `MI3370`):
  - Định nghĩa **Phần mềm tự do** theo *Free Software Foundation (FSF)* với **$4$ quyền tự do cơ bản** (chạy, nghiên cứu/sửa mã nguồn, phân phối bản sao, cải tiến và phát hành bản sửa đổi), nguyên tắc **Copyleft** (`GNU GPL`) và điều kiện bán thương mại / nghĩa vụ công bố mã nguồn.
  - Phân biệt $2$ nhóm giấy phép phần mềm mã mở chính (*Copyleft* như `GPL`, `LGPL`, `AGPL` và *Permissive* như `MIT`, `BSD`, `Apache 2.0`).
  - **Cú pháp dòng lệnh chuẩn trong Shell Linux/UNIX:** kết hợp với Chương 1 — Mục 3.3 (*Bộ xử lý lệnh (Command Interpreter / Shell)*) và thực hành quản trị/thao tác trên Linux.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu kiến thức thực hành/mở rộng quen thuộc (chiếm $2$ điểm) trong đề thi cuối kỳ Hệ điều hành HUST về kinh tế – pháp lý phần mềm tự do/mã mở và cú pháp dòng lệnh Shell trên Linux/UNIX.
- **Hướng tư duy:**
  - Ở ý (a): làm rõ ngay luận điểm cốt lõi **"tự do" (*free as in free speech*) không đồng nghĩa với "miễn phí" (*free as in free beer*)**, trình bày $4$ quyền tự do cơ bản của FSF làm nền tảng cho hoạt động kinh doanh và liệt kê $5$–$6$ mô hình kinh tế thực tế của phần mềm tự do. Sau đó phân tích bản quyền phần mềm mã mở theo $2$ dòng giấy phép chính (*Copyleft* vs *Permissive*), nhấn mạnh rõ quyền bán thương mại và nghĩa vụ công bố mã nguồn đi kèm.
  - Ở ý (b): nêu khuôn mẫu cú pháp chung của dòng lệnh Linux/UNIX (`tên_lệnh [tùy_chọn] [đối_số]`), giải thích quy tắc dấu ngoặc vuông `[...]`, tùy chọn ngắn `-` / dài `--`, đối số và tính phân biệt chữ hoa/thường; sau đó đưa ra các ví dụ tiêu biểu (kể cả lệnh quản lý tệp và lệnh phân quyền như `chmod`) phân tích rành mạch từng thành phần.
- **Lỗi dễ mất điểm:** Nhầm lẫn phần mềm tự do là phần mềm bắt buộc miễn phí không được bán; không nêu được nghĩa vụ công bố mã nguồn và quy tắc kế thừa giấy phép (*Copyleft*) của `GPL`; hoặc nêu ví dụ lệnh Linux nhưng không giải thích đâu là `tên_lệnh`, `tùy_chọn` và `đối_số`.

#### 4. Lời giải chuẩn tự luận

**a) Mô hình kinh tế của phần mềm tự do và Bản quyền phần mềm mã mở**

**1. Nền tảng $4$ quyền tự do và Mô hình kinh tế của phần mềm tự do:**
- Theo Tổ chức Phần mềm Tự do (*Free Software Foundation — FSF*), khái niệm "tự do" (*free as in free speech*) chỉ **quyền làm chủ phần mềm**, hoàn toàn **không đồng nghĩa với "miễn phí"** (*free as in free beer*). Một phần mềm là phần mềm tự do nếu người dùng được bảo đảm đầy đủ **$4$ quyền tự do cơ bản**:
  - **Tự do 0:** Quyền tự do **chạy** chương trình vì bất kỳ mục đích gì.
  - **Tự do 1:** Quyền tự do **nghiên cứu** cách chương trình hoạt động và **sửa đổi** nó theo nhu cầu riêng (bắt buộc phải được **tiếp cận mã nguồn**).
  - **Tự do 2:** Quyền tự do **phân phối lại bản sao** (miễn phí hoặc thu phí) để giúp đỡ người khác.
  - **Tự do 3:** Quyền tự do **cải tiến chương trình và phát hành các bản sửa đổi** ra cộng đồng (bắt buộc phải tiếp cận mã nguồn).
- **Các mô hình kinh tế của phần mềm tự do:** Thay vì thu tiền bằng cách khóa kín mã nguồn và bán giấy phép độc quyền theo từng bản cài đặt, doanh nghiệp xây dựng doanh thu bền vững từ **dịch vụ và giá trị gia tăng** xung quanh mã nguồn mở:
  1. **Bán dịch vụ hỗ trợ kỹ thuật, bảo trì và thuê bao (*Support & Subscription*):** Phát hành phần mềm mã mở miễn phí cho cộng đồng, nhưng thu phí từ hợp đồng hỗ trợ kỹ thuật chuyên sâu 24/7, kiểm thử ổn định, cung cấp bản vá bảo mật dài hạn, cam kết mức dịch vụ (`SLA`) và đào tạo vận hành cho doanh nghiệp (ví dụ: **Red Hat** với RHEL, SUSE, Canonical với Ubuntu Pro).
  2. **Phát triển tùy biến và tích hợp hệ thống (*Custom Development & Integration*):** Nhận hợp đồng thiết kế tính năng riêng, tối ưu hiệu năng cho phần cứng đặc thù hoặc tích hợp phần mềm tự do vào hạ tầng của khách hàng.
  3. **Mô hình Lõi mở (*Open Core*):** Cung cấp phiên bản lõi cơ bản theo giấy phép mã mở (*Community Edition*) để thu hút cộng đồng sử dụng rộng rãi, đồng thời bán các mô-đun nâng cao phục vụ doanh nghiệp lớn như quản trị phân quyền tập trung, kiểm toán, sao lưu phân tán (*Enterprise Edition*, ví dụ: GitLab, Elastic).
  4. **Cấp phép kép (*Dual Licensing*):** Chủ sở hữu mã nguồn vừa phát hành bản miễn phí dưới giấy phép Copyleft chặt (như `GNU GPL`), vừa bán giấy phép thương mại riêng cho những đối tác muốn nhúng phần mềm đó vào sản phẩm mã đóng mà không phải mở mã nguồn của họ (ví dụ: MySQL, Qt).
  5. **Cung cấp dịch vụ đám mây quản trị sẵn (*SaaS / Managed Hosting*):** Vận hành phần mềm mã mở trên hạ tầng máy chủ đám mây để bán dịch vụ sử dụng trực tuyến theo thuê bao (ví dụ: WordPress.com, các dịch vụ cơ sở dữ liệu đám mây).
  6. **Kinh doanh phần cứng đi kèm và tài trợ hệ sinh thái (*Hardware Bundling*):** Các hãng phần cứng tài trợ phát triển nhân Linux và trình điều khiển tự do để giảm chi phí phần mềm hệ thống và thúc đẩy bán máy chủ, thiết bị mạng, điện thoại, thiết bị IoT.

**2. Bản quyền phần mềm mã mở (*Open Source Licensing*):**
- Phần mềm mã mở **không phải là phần mềm vô chủ (*Public Domain*)** mà vẫn được bảo hộ bởi luật bản quyền sở hữu trí tuệ. Tác giả sử dụng **giấy phép phần mềm mã mở** (thỏa mãn $4$ quyền tự do của FSF và $10$ tiêu chí mã nguồn mở của OSI) để trao quyền sử dụng, sửa đổi và tái phân phối cho người dùng, kèm các nghĩa vụ pháp lý tương ứng.
- Bản quyền phần mềm mã mở được chia thành **$2$ nhóm giấy phép chính**:
  - **Nhóm giấy phép Copyleft (tính lây lan — tiêu biểu là `GNU GPL`, `LGPL`, `AGPL`):**
    - **Quyền thương mại:** Cho phép bất kỳ cá nhân hay tổ chức nào sử dụng, sao chép, sửa đổi và **bán thương mại** phần mềm (thu phí phân phối, đĩa cài đặt hoặc dịch vụ).
    - **Nghĩa vụ bắt buộc:** Khi phân phối bản thực thi hoặc sản phẩm sửa đổi (kể cả khi bán thương mại), người phân phối **bắt buộc phải cung cấp đầy đủ mã nguồn tương ứng**, giữ nguyên thông báo bản quyền gốc và **bắt buộc sản phẩm phái sinh phải tiếp tục phát hành dưới đúng giấy phép GPL** (không được đóng kín mã nguồn thành sản phẩm độc quyền).
    - *Biến thể:* `LGPL` cho phép ứng dụng mã đóng liên kết động với thư viện mã mở mà không bị bắt mở mã ứng dụng; `AGPL` yêu cầu công bố mã nguồn cả khi triển khai phần mềm dưới dạng dịch vụ qua mạng (*SaaS*).
  - **Nhóm giấy phép Dễ dãi / Phi Copyleft (*Permissive Licenses* — tiêu biểu là `MIT`, `BSD`, `Apache License 2.0`):**
    - **Quyền thương mại và đóng gói:** Cho phép sử dụng, sửa đổi, phân phối lại và **được phép nhúng vào phần mềm thương mại mã nguồn đóng** mà **không bắt buộc** phải công bố mã nguồn của phần mềm phái sinh.
    - **Nghĩa vụ bắt buộc:** Phải giữ nguyên thông báo bản quyền gốc (*Copyright notice*), nội dung giấy phép và tuyên bố miễn trừ trách nhiệm bảo hành của tác giả; riêng `Apache 2.0` có thêm điều khoản cấp quyền bằng sáng chế liên quan và yêu cầu ghi chú rõ các tệp đã chỉnh sửa.

---

**b) Cú pháp lệnh trong Linux/UNIX và ví dụ minh họa**

**1. Cú pháp tổng quát của lệnh trong Shell Linux/UNIX:**

```text
tên_lệnh [tùy_chọn] [đối_số]
```

Trong đó, các thành phần cách nhau bởi một hoặc nhiều khoảng trắng, cặp ngoặc vuông `[...]` biểu thị thành phần không bắt buộc (tùy lệnh cụ thể), và hệ thống Linux/UNIX **phân biệt chặt chẽ chữ hoa – chữ thường** (`ls` khác `LS`):
- **`tên_lệnh` (*Command*):** Là thành phần bắt buộc đứng đầu dòng lệnh, chỉ định chương trình thực thi nằm trong các thư mục hệ thống (như `/bin`, `/usr/bin`) hoặc lệnh nội trú (*built-in*) của Shell (như `cd`, `pwd`, `echo`).
- **`[tùy_chọn]` (*Options / Flags*):** Dùng để điều chỉnh hành vi hoặc định dạng đầu ra của lệnh, gồm $2$ dạng:
  - *Tùy chọn ngắn:* bắt đầu bằng một dấu gạch ngang `-` theo sau là một ký tự đơn (ví dụ `-l`, `-a`, `-r`). Nhiều tùy chọn ngắn không cần tham số riêng có thể viết gộp (ví dụ `-la` tương đương `-l -a`).
  - *Tùy chọn dài:* bắt đầu bằng hai dấu gạch ngang `--` theo sau là tên đầy đủ dễ đọc (ví dụ `--all`, `--recursive`, `--help`).
- **`[đối_số]` (*Arguments*):** Là đối tượng hoặc dữ liệu đầu vào chịu tác động của lệnh (tên tệp, đường dẫn thư mục, tên người dùng/nhóm, chuỗi cần tìm, mã quyền truy cập...). Một lệnh có thể có $0$, $1$ hoặc nhiều đối số.

*(Mở rộng: Có thể kết hợp nhiều lệnh trên một dòng qua toán tử đường ống `|` để nối đầu ra lệnh trước sang đầu vào lệnh sau, hoặc chuyển hướng vào/ra qua `>`, `>>`, `<`).*

**2. Các ví dụ minh họa cụ thể:**

- **Ví dụ 1 (Liệt kê tệp và thư mục):**

  ```bash
  ls -la /home/sinhvien
  ```

  - `ls`: `tên_lệnh` liệt kê nội dung thư mục.
  - `-la` (gộp của `-l` và `-a`): `tùy_chọn` ngắn yêu cầu hiển thị chi tiết dạng danh sách dài (`-l`: gồm loại tệp, chuỗi quyền truy cập dạng `-rwxrw-r-x`, chủ sở hữu, nhóm, kích thước, thời gian) và hiển thị cả các tệp ẩn có tên bắt đầu bằng dấu `.` (`-a`).
  - `/home/sinhvien`: `đối_số` chỉ đường dẫn tuyệt đối tới thư mục cần xem.

- **Ví dụ 2 (Sao chép thư mục đệ quy):**

  ```bash
  cp -r /home/sv/baitap /home/sv/backup
  ```

  - `cp`: `tên_lệnh` sao chép tệp/thư mục.
  - `-r` (tương đương `--recursive`): `tùy_chọn` sao chép đệ quy toàn bộ thư mục con và tệp bên trong.
  - `/home/sv/baitap` và `/home/sv/backup`: hai `đối_số` lần lượt là đường dẫn nguồn và đường dẫn đích.

- **Ví dụ 3 (Phân quyền tệp bằng hệ bát phân):**

  ```bash
  chmod 765 script.sh
  ```

  - `chmod`: `tên_lệnh` thay đổi quyền truy cập tệp/thư mục.
  - `765`: `đối_số` mã quyền bát phân tương ứng chuỗi quyền `-rwxrw-r-x` (`7 = 111₂ = rwx` cho chủ sở hữu *User*, `6 = 110₂ = rw-` cho nhóm *Group*, `5 = 101₂ = r-x` cho người dùng khác *Others*).
  - `script.sh`: `đối_số` tên tệp được gán quyền.

- **Ví dụ 4 (Tìm kiếm chuỗi trong tệp):**

  ```bash
  grep -i "error" /var/log/syslog
  ```

  - `grep`: `tên_lệnh` lọc và tìm kiếm các dòng khớp mẫu ký tự.
  - `-i`: `tùy_chọn` tìm kiếm không phân biệt chữ hoa – chữ thường.
  - `"error"` và `/var/log/syslog`: hai `đối_số` tương ứng với mẫu chuỗi cần tìm và đường dẫn tệp cần tìm.
