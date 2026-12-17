# Đáp Án Chi Tiết — Kỳ 20161 (KSTN K59 — Đề 1) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20161_KSTN_K59.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20161 (KSTN K59 — `HDH_CK_20161_KSTN_K59.pdf`)

### Câu 1

#### 1. Đề bài
- Định nghĩa các trạng thái cơ bản của tiến trình, sơ đồ biến đổi trạng thái.
- Kiến trúc hệ điều hành kiểu monolithic.

#### 2. Kiến thức sử dụng
- **Tiến trình và 5 trạng thái cơ bản (Chương 2, Mục 1.1; Bản đồ kiến thức Mục 19):** Định nghĩa các trạng thái `New`, `Ready`, `Running`, `Waiting` (`Blocked`), `Terminated` và các cung chuyển đổi trạng thái trong vòng đời tiến trình.
- **Các mô hình cấu trúc Hệ điều hành & Kiến trúc nhân nguyên khối (Chương 1, Mục 6.3; Bản đồ kiến thức Mục 17):** Mô hình *Monolithic Kernel* (nhân nguyên khối — toàn bộ hệ điều hành chạy trong một không gian địa chỉ duy nhất ở chế độ nhân *Kernel mode*, đối chiếu kiến trúc UNIX truyền thống).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Trạng thái tiến trình):** Nêu đủ định nghĩa cả $5$ trạng thái cơ bản theo giáo trình HUST (`New`, `Ready`, `Running`, `Waiting/Blocked`, `Terminated`), đồng thời chỉ rõ $3$ trạng thái hoạt động cốt lõi khi tiến trình đã nằm trong bộ nhớ chính (`Ready`, `Running`, `Waiting`). Vẽ sơ đồ biến đổi trạng thái kèm đầy đủ tên/nguyên nhân của từng cung chuyển đổi (đặc biệt phân biệt `Running -> Ready` do ngắt hết lượng tử/trưng dụng với `Running -> Waiting` do đợi I/O hoặc sự kiện).
- **Ý 2 (Kiến trúc Monolithic):** Trình bày đúng bản chất của kiến trúc nguyên khối (tất cả thành phần dịch vụ HĐH chạy chung ở *Kernel mode* trong một khối nhị phân duy nhất), cấu trúc 3 tầng thủ tục điển hình (*Main*, *Service*, *Utility*), sơ đồ minh họa User Space / Kernel Space, phân tích rõ ưu điểm (hiệu năng gọi hàm trực tiếp), nhược điểm (khó bảo trì, lỗi ở một mô-đun có thể làm sập toàn nhân) và ví dụ thực tế (UNIX truyền thống, Linux).
- **Lỗi dễ mất điểm:** Quên nêu nguyên nhân chuyển trạng thái trên các mũi tên của sơ đồ tiến trình; hoặc nhầm lẫn *Monolithic* với *Layered* hay *Microkernel*.

#### 4. Lời giải chuẩn tự luận

**a) Định nghĩa các trạng thái cơ bản của tiến trình và sơ đồ biến đổi trạng thái:**

1. **Định nghĩa các trạng thái cơ bản của tiến trình:**

   Trong quá trình tồn tại và thực thi, một tiến trình chuyển đổi qua **$5$ trạng thái cơ bản** sau (trong đó $3$ trạng thái cốt lõi khi tiến trình đang lưu trú trong bộ nhớ chính là *Ready*, *Running*, *Waiting*):

   - **Mới tạo (`New`):** Tiến trình vừa mới được tạo lập (khởi tạo cấu trúc quản lý PCB) và đang chờ Hệ điều hành chấp nhận nạp vào bộ nhớ chính.
   - **Sẵn sàng (`Ready`):** Tiến trình đã được nạp vào bộ nhớ chính, có đầy đủ tài nguyên cần thiết để chạy và đang nằm trong hàng đợi sẵn sàng (`Ready-queue`), chỉ chờ Bộ điều phối CPU cấp phát CPU.
   - **Đang thực hiện (`Running`):** Các lệnh của tiến trình hiện đang được CPU trực tiếp thực thi (tại mỗi thời điểm trên hệ thống một lõi CPU, có tối đa một tiến trình ở trạng thái này).
   - **Chờ đợi / Bị khóa (`Waiting` / `Blocked`):** Tiến trình tạm thời ngừng thực thi để chờ một sự kiện nào đó xảy ra (ví dụ: chờ thao tác vào/ra I/O hoàn tất, chờ nhận tín hiệu đồng bộ `wait(S)`, hoặc chờ cấp phát tài nguyên).
   - **Kết thúc (`Terminated`):** Tiến trình đã thực thi xong lệnh cuối cùng (hoặc bị hủy bỏ cưỡng bức) và đang chờ Hệ điều hành thu hồi tài nguyên, giải phóng PCB.

2. **Sơ đồ biến đổi trạng thái của tiến trình:**

```text
                       Admitted (Nạp vào RAM)
   +-----+            ----------------------->            +-------+
   | New |                                                | Ready |<---+
   +-----+         +---- Interrupt (Hết lượng tử /        +-------+    |
                   |     bị tiến trình ưu tiên cao hơn        |        |
                   |     chiếm CPU)                           |        |
                   v                                          |        | I/O or Event
               +-------+    Scheduler Dispatch (Cấp CPU)      |        | Completion
               | Ready |<-------------------------------------+        | (Hoàn tất I/O /
               +-------+                                      |        |  có sự kiện)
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

   *(Ghi chú thu gọn các cung chính giữa $5$ trạng thái)*:
   - `New` $\longrightarrow$ `Ready` (*Admitted*): Bộ điều phối dài hạn chấp nhận tiến trình và nạp vào bộ nhớ chính.
   - `Ready` $\longrightarrow$ `Running` (*Scheduler dispatch*): Bộ điều phối CPU chọn tiến trình từ `Ready-queue` để cấp CPU.
   - `Running` $\longrightarrow$ `Ready` (*Interrupt*): Hết lượng tử thời gian $\tau$ (timer interrupt) hoặc bị tiến trình có độ ưu tiên cao hơn trưng dụng CPU.
   - `Running` $\longrightarrow$ `Waiting` (*I/O or event wait*): Tiến trình tự nguyện nhường CPU để chờ thao tác vào/ra hoặc chờ một tín hiệu đồng bộ.
   - `Waiting` $\longrightarrow$ `Ready` (*I/O or event completion*): Thao tác vào/ra hoàn thành hoặc sự kiện/tín hiệu đã xảy ra, tiến trình được chuyển về `Ready-queue`.
   - `Running` $\longrightarrow$ `Terminated` (*Exit*): Tiến trình hoàn thành công việc (gọi `exit()`) hoặc bị hủy bỏ.

**b) Kiến trúc hệ điều hành kiểu Monolithic (Nguyên khối):**

1. **Khái niệm và nguyên lý tổ chức:**
   - **Kiến trúc Monolithic (nguyên khối / đơn nhân)** là mô hình cấu trúc Hệ điều hành trong đó **toàn bộ nhân và các dịch vụ cốt lõi của Hệ điều hành** (quản lý tiến trình, điều phối CPU, quản lý bộ nhớ, hệ thống file, quản lý thiết bị vào/ra, trình điều khiển thiết bị — *device drivers*, giao thức mạng...) được biên dịch, liên kết thành **một chương trình thực thi duy nhất** và chạy trong **một không gian địa chỉ chung ở chế độ nhân (`Kernel mode`)**.
   - Trong kiến trúc này không có sự cách ly bảo vệ bộ nhớ giữa các mô-đun bên trong nhân; mọi thành phần giao tiếp trực tiếp với nhau thông qua các lời gọi hàm/thủ tục nội bộ.
   - Về mặt tổ chức cấu trúc nội bộ (như mô hình *UNIX truyền thống*), nhân Monolithic thường được chia thành $3$ lớp thủ tục chính:
     1. *Chương trình chính (Main procedure):* Tiếp nhận và gọi thủ tục dịch vụ tương ứng với lời gọi hệ thống được yêu cầu.
     2. *Các thủ tục dịch vụ (Service procedures):* Thực thi các lời gọi hệ thống (*System calls*) như `read()`, `write()`, `open()`, `fork()`...
     3. *Các thủ tục tiện ích (Utility procedures):* Thực hiện các tác vụ cấp thấp hỗ trợ cho các thủ tục dịch vụ (ví dụ: lấy dữ liệu từ không gian người dùng, thao tác bộ đệm...).

2. **Sơ đồ minh họa kiến trúc Monolithic:**

```text
+-----------------------------------------------------------------------+
|  User Mode (Chế độ người dùng)                                        |
|  +------------------+   +------------------+   +-------------------+  |
|  |   Ứng dụng 1     |   |   Ứng dụng 2     |   |   Shell / Tiện ích|  |
|  +--------+---------+   +--------+---------+   +---------+---------+  |
|           |                      |                       |            |
|           +----------------------+-----------------------+            |
|                                  | System Call Interface              |
+----------------------------------|------------------------------------+
|  Kernel Mode (Chế độ nhân — Một không gian địa chỉ duy nhất)          |
|  +-----------------------------------------------------------------+  |
|  |                       MONOLITHIC KERNEL                         |  |
|  |  +---------------+  +---------------+  +---------------------+  |  |
|  |  | Quản lý tiến  |  | Quản lý bộ nhớ|  | Hệ thống File & IPC |  |  |
|  |  | trình & CPU   |  |               |  |                     |  |  |
|  |  +---------------+  +---------------+  +---------------------+  |  |
|  |  +-----------------------------------------------------------+  |  |
|  |  | Quản lý Vào/Ra, Mạng & Các Trình điều khiển (Drivers)     |  |  |
|  |  +-----------------------------------------------------------+  |  |
|  +-----------------------------------------------------------------+  |
+----------------------------------|------------------------------------+
|  Hardware (CPU, RAM, Đĩa từ, Thiết bị ngoại vi)                       |
+-----------------------------------------------------------------------+
```

3. **Ưu điểm, nhược điểm và ví dụ:**
   - **Ưu điểm:** Hiệu năng xử lý rất cao và chi phí truyền thông thấp do các thành phần nằm chung một không gian địa chỉ nhân, trao đổi trực tiếp qua lời gọi hàm mà không cần chuyển ngữ cảnh hay truyền thông điệp như mô hình Vi nhân (*Microkernel*).
   - **Nhược điểm:**
     - Mã nguồn nhân lớn, phức tạp, khó phát triển, khó kiểm thử và bảo trì khi hệ thống mở rộng.
     - Độ cô lập lỗi kém: một lỗi nghiêm trọng (ví dụ lỗi con trỏ, tràn bộ đệm) trong một trình điều khiển thiết bị bất kỳ chạy ở chế độ nhân có thể làm sập toàn bộ hệ thống (*kernel panic*).
   - **Ví dụ tiêu biểu:** Hệ điều hành **UNIX truyền thống**, **Linux** (Linux hiện đại cho phép nạp/gỡ mô-đun nhân động LKM để tăng tính linh hoạt, nhưng khi đã nạp vào nhân thì mọi mô-đun vẫn chạy chung không gian địa chỉ nhân nên vẫn thuộc kiến trúc Monolithic).

---

### Câu 2

#### 1. Đề bài
- Khái niệm semaphore và ứng dụng trong giải quyết loại trừ.
- Thế nào là trạng thái ổn định, không ổn định trong thuật toán Banker. Tìm ví dụ trạng thái ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại.

#### 2. Kiến thức sử dụng
- **Kỹ thuật Đèn báo — Semaphore của Dijkstra (Chương 2, Mục 4.4; Bản đồ kiến thức Mục 38):** Cấu trúc `Semaphore` gồm biến nguyên `value` và hàng đợi `Ptr`, hai thao tác nguyên tử `wait(S)` / `signal(S)` (kết hợp `block()` và `wakeup()`), và mẫu đồng bộ loại trừ lẫn nhau bằng `mutex = 1`.
- **Trạng thái an toàn (ổn định), không an toàn (không ổn định) & Thuật toán Banker (Chương 2, Mục 5.3; Bản đồ kiến thức Mục 45, 46):** Định nghĩa trạng thái an toàn/không an toàn, chuỗi an toàn $\langle P_{i_1}, P_{i_2}, \dots, P_{i_n} \rangle$, ma trận `Allocation`, `Max`, `Need = Max - Allocation`, `Available` và thủ tục kiểm tra an toàn `Safe()`.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Semaphore & loại trừ lẫn nhau):** Trình bày chuẩn xác định nghĩa Semaphore (biến nguyên + hàng đợi các tiến trình chờ) và hai thao tác nguyên tử `wait(S)`, `signal(S)` (theo cài đặt chuẩn không chờ đợi tích cực bằng `block()`/`wakeup()` trong giáo trình). Sau đó nêu mã giả giải quyết bài toán loại trừ lẫn nhau cho $n$ tiến trình bằng `Semaphore mutex = 1` và phân tích rõ lý do đảm bảo các yêu cầu đoạn găng.
- **Ý 2 (Banker — trạng thái ổn định/không ổn định & ví dụ):**
  - Lưu ý thuật ngữ: trong đề thi, *trạng thái ổn định* tương ứng với **Trạng thái an toàn (`Safe state`)**, và *trạng thái không ổn định* tương ứng với **Trạng thái không an toàn (`Unsafe state`)**.
  - Khi xây dựng ví dụ $4$ tiến trình ($P_0, P_1, P_2, P_3$) và $24$ tài nguyên cùng loại (`Total = 24`), cần chọn bộ số liệu sao cho các tiến trình đều có `Allocation > 0`, `Need > 0` và `Available` nhỏ hơn hầu hết `Need` (không tầm thường), sau đó chạy thuật toán kiểm tra an toàn từng bước `Work`/`Finish` để chứng minh sự tồn tại của chuỗi an toàn.
- **Lỗi dễ mất điểm:** Viết `wait`/`signal` không nêu tính nguyên tử; quên kiểm tra tổng $\sum \text{Allocation} \le 24$ hoặc thiếu bảng tính `Need`, thiếu vết `Work`/`Finish` từng bước khi chứng minh ví dụ là trạng thái ổn định.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm Semaphore và ứng dụng trong giải quyết loại trừ lẫn nhau:**

1. **Khái niệm Semaphore (Đèn báo):**
   - **Semaphore** (ký hiệu $S$, do E. W. Dijkstra đề xuất) là một công cụ đồng bộ tiến trình, bao gồm một biến nguyên không âm được khởi tạo ban đầu và sau đó chỉ có thể được truy nhập thông qua **hai thao tác nguyên tử (atomic operations)** là `wait(S)` (còn gọi là $P(S)$) và `signal(S)` (còn gọi là $V(S)$).
   - Tính **nguyên tử** nghĩa là mỗi thao tác `wait(S)` hoặc `signal(S)` phải được thực hiện trọn vẹn, không bị tiến trình khác xen ngang làm gián đoạn trong quá trình cập nhật biến $S$.
   - Để khắc phục nhược điểm chờ đợi tích cực (*busy waiting* gây lãng phí CPU), theo cài đặt chuẩn trong giáo trình, mỗi `Semaphore` gồm một biến nguyên `value` và một danh sách hàng đợi `Ptr` chứa các tiến trình đang bị khóa trên đèn báo đó:

```c
typedef struct {
    int value;
    struct process *Ptr;   // Hàng đợi các tiến trình chờ trên đèn báo S
} Semaphore;

void wait(Semaphore *S) {
    S->value--;
    if (S->value < 0) {
        /* Đưa tiến trình hiện tại vào hàng đợi S->Ptr */
        block();           // Chuyển tiến trình sang trạng thái Waiting
    }
}

void signal(Semaphore *S) {
    S->value++;
    if (S->value <= 0) {
        /* Lấy một tiến trình P ra khỏi hàng đợi S->Ptr */
        wakeup(P);         // Chuyển P sang hàng đợi Ready-queue
    }
}
```

   *(Khi `S->value < 0`, trị tuyệt đối $|S.\text{value}|$ chính là số tiến trình đang xếp hàng chờ trên đèn báo $S$).*

2. **Ứng dụng Semaphore trong giải quyết loại trừ lẫn nhau (Mutual Exclusion):**
   - Xét $n$ tiến trình $P_1, P_2, \dots, P_n$ cùng chia sẻ một tài nguyên găng và cần truy nhập đoạn găng (*Critical Section*) một cách loại trừ lẫn nhau.
   - Ta sử dụng một Semaphore nhị phân tên là `mutex`, **khởi tạo giá trị ban đầu bằng $1$** (`mutex.value = 1`, hàng đợi `mutex.Ptr = rỗng`).
   - Cấu trúc của mỗi tiến trình $P_i$ ($i = 1, \dots, n$) như sau:

```c
// Khởi tạo chung: Semaphore mutex = { .value = 1, .Ptr = NULL };

while (TRUE) {
    wait(&mutex);          // Giao thức vào (Entry section)
    /* --- ĐOẠN GĂNG CỦA P_i (Critical Section) --- */
    signal(&mutex);        // Giao thức ra (Exit section)
    /* --- Phần còn lại của P_i (Remainder section) --- */
}
```

   - **Giải thích hoạt động:**
     - Ban đầu `mutex.value = 1`. Khi tiến trình đầu tiên (ví dụ $P_1$) gọi `wait(&mutex)`, `mutex.value` giảm còn $0 \ge 0$ nên $P_1$ không bị `block()` và được phép đi vào đoạn găng.
     - Trong lúc $P_1$ đang ở trong đoạn găng, nếu có $k$ tiến trình khác lần lượt gọi `wait(&mutex)`, các lệnh này làm `mutex.value` giảm xuống $-1, -2, \dots, -k < 0$; cả $k$ tiến trình đều bị `block()` đưa vào hàng đợi `mutex.Ptr`. Do đó **tại mọi thời điểm có tối đa $1$ tiến trình ở trong đoạn găng** (thỏa mãn *Loại trừ lẫn nhau*).
     - Khi $P_1$ hoàn tất đoạn găng và gọi `signal(&mutex)`, `mutex.value` tăng lên $1$. Nếu vẫn còn tiến trình đợi (`mutex.value <= 0`), hệ thống đánh thức một tiến trình từ `mutex.Ptr` đưa vào `Ready-queue` để tiến trình đó vào đoạn găng kế tiếp (thỏa mãn *Tiến triển*; nếu hàng đợi `mutex.Ptr` quản lý theo FIFO thì đảm bảo cả *Chờ đợi hữu hạn*).

**b) Trạng thái ổn định, không ổn định trong thuật toán Banker và ví dụ minh họa:**

1. **Định nghĩa trạng thái ổn định (an toàn) và không ổn định (không an toàn):**
   - **Trạng thái ổn định / trạng thái an toàn (`Safe state`):** Một trạng thái phân phối tài nguyên của hệ thống được gọi là *trạng thái ổn định (an toàn)* nếu tồn tại ít nhất một thứ tự thực hiện đầy đủ tất cả các tiến trình $\langle P_{i_1}, P_{i_2}, \dots, P_{i_n} \rangle$ (gọi là **chuỗi an toàn — `Safe sequence`**) sao cho tại mỗi bước $k$ ($k = 1, \dots, n$), lượng tài nguyên mà tiến trình $P_{i_k}$ còn có thể yêu cầu thêm (`Need`[$i_k$]) đều nhỏ hơn hoặc bằng tổng lượng tài nguyên hiện đang rỗi (`Available`) cộng với toàn bộ lượng tài nguyên mà các tiến trình đứng trước nó ($P_{i_1}, \dots, P_{i_{k-1}}$) đang nắm giữ và sẽ hoàn trả sau khi kết thúc:

     $$\text{Need}[i_k] \le \text{Available} + \sum_{j=1}^{k-1} \text{Allocation}[i_j].$$

     Khi ở trạng thái ổn định (an toàn), hệ thống **chắc chắn không xảy ra bế tắc (`Deadlock`)**.
   - **Trạng thái không ổn định / trạng thái không an toàn (`Unsafe state`):** Là trạng thái mà **không tồn tại** bất kỳ chuỗi an toàn nào (mọi cách sắp xếp các tiến trình đều bị kẹt lại ở một tập các tiến trình có `Need` vượt quá lượng tài nguyên có thể thu hồi). Trạng thái không ổn định **không nhất thiết đã bế tắc ngay**, nhưng hệ thống mất khả năng đảm bảo an toàn và **có nguy cơ dẫn tới bế tắc** nếu các tiến trình đồng loạt yêu cầu đến mức tối đa `Max`.

2. **Ví dụ trạng thái ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống có $4$ tiến trình $P_0, P_1, P_2, P_3$ và $1$ loại tài nguyên $R$ với tổng số lượng `Total = 24`.
   - Giả sử tại thời điểm $t_0$, bảng phân phối tài nguyên `Allocation`, nhu cầu tối đa `Max` và nhu cầu còn lại `Need = Max - Allocation` như sau:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Tối đa) | `Need = Max - Allocation` (Còn cần) |
| :---: | :---: | :---: | :---: |
| $P_0$ | $4$ | $10$ | $10 - 4 = 6$ |
| $P_1$ | $6$ | $8$ | $8 - 6 = 2$ |
| $P_2$ | $5$ | $14$ | $14 - 5 = 9$ |
| $P_3$ | $6$ | $15$ | $15 - 6 = 9$ |

   - **Tính số tài nguyên đang rỗi `Available`:**

     $$\sum_{i=0}^{3} \text{Allocation}[i] = 4 + 6 + 5 + 6 = 21.$$

     $$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = 24 - 21 = 3.$$

   - **Kiểm chứng tính ổn định (an toàn) bằng thuật toán Banker:**
     - Khởi tạo: `Work = Available = 3`, `Finish = [False, False, False, False]`.

| Bước | Giá trị `Work` đầu bước | Tiến trình xét $P_i$ | Kiểm tra điều kiện (`Finish[i] == False` và `Need[i] <= Work`) | Cập nhật `Work = Work + Allocation[i]` | Cập nhật `Finish` |
| :---: | :---: | :---: | :--- | :---: | :---: |
| $1$ | $3$ | $P_1$ | `Finish[1] = False`, `Need[1] = 2 <= 3` (Thỏa mãn) | $3 + 6 = 9$ | `[F, T, F, F]` |
| $2$ | $9$ | $P_0$ | `Finish[0] = False`, `Need[0] = 6 <= 9` (Thỏa mãn) | $9 + 4 = 13$ | `[T, T, F, F]` |
| $3$ | $13$ | $P_2$ | `Finish[2] = False`, `Need[2] = 9 <= 13` (Thỏa mãn) | $13 + 5 = 18$ | `[T, T, T, F]` |
| $4$ | $18$ | $P_3$ | `Finish[3] = False`, `Need[3] = 9 <= 18` (Thỏa mãn) | $18 + 6 = 24$ | `[T, T, T, T]` |

   - **Kết luận:** Vì `Finish[i] == True` với mọi $i \in \{0, 1, 2, 3\}$ và tồn tại chuỗi an toàn $\langle P_1, P_0, P_2, P_3 \rangle$, trạng thái phân phối tài nguyên trên là một **trạng thái ổn định (an toàn)** cho hệ thống $4$ tiến trình và $24$ tài nguyên cùng loại.

---

### Câu 3

#### 1. Đề bài
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo trang bằng phương án kết hợp.
- Tìm ví dụ truy xuất trang để $2$ chiến lược loại bỏ trang FIFO và LFU loại bỏ cùng $1$ trang bộ nhớ (được cấp $5$ page frame).

#### 2. Kiến thức sử dụng
- **Chiến lược phân trang, Bộ đệm chuyển hóa địa chỉ TLB và Bộ nhớ ảo (Chương 3, Mục 2.4 và Mục 3.1; Bản đồ kiến thức Mục 58, 59, 61, 62):** Cấu trúc địa chỉ ảo $\langle p, d \rangle$, phương án kết hợp tra cứu song song trên bộ nhớ kết hợp (TLB) và bảng trang (Page Table) trong bộ nhớ chính, bit hợp lệ `Valid-Invalid` ($v/i$) và quy trình $6$ bước xử lý ngắt Lỗi trang (*Page Fault*).
- **Các chiến lược thay thế trang (Chương 3, Mục 3.2; Bản đồ kiến thức Mục 64, 67):** Thuật toán thay thế trang **FIFO** (*First-In, First-Out* — loại trang vào bộ nhớ sớm nhất) và **LFU** (*Least Frequently Used* — loại trang có tần suất tham chiếu ít nhất).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Biến đổi địa chỉ ảo theo phương án kết hợp):**
  - Trong tổ chức bộ nhớ ảo theo trang, *phương án kết hợp* là phương án **kết hợp Bộ đệm kết hợp TLB (*Translation Look-aside Buffer*) với Bảng trang (*Page Table*) đặt trong bộ nhớ chính**, kèm bit trạng thái `Valid-Invalid` của bộ nhớ ảo để xử lý *Page Fault* khi trang chưa có trong RAM.
  - Trình bày rõ luồng xử lý qua $3$ nhánh: (1) *TLB Hit* $\to$ ghép ngay $\langle f, d \rangle$; (2) *TLB Miss* nhưng bit trong bảng trang là `v` (*Valid*) $\to$ lấy $f$ từ bảng trang, cập nhật TLB và ghép $\langle f, d \rangle$; (3) *TLB Miss* và bit trong bảng trang là `i` (*Invalid*) $\to$ phát sinh *Page Fault*, thực hiện $6$ bước nạp trang từ đĩa vào RAM, cập nhật bảng trang/TLB rồi chạy lại lệnh.
- **Ý 2 (Ví dụ FIFO và LFU loại bỏ cùng $1$ trang với $5$ khung trang):**
  - Với $5$ khung trang (*page frame*), $5$ trang phân biệt đầu tiên (ví dụ `1, 2, 3, 4, 5`) chỉ lấp đầy $5$ khung mà chưa gây loại trang. Trang `1` nằm đầu hàng đợi FIFO.
  - Để đến lần nạp trang thứ $6$ (trang `6`), cả FIFO và LFU đều loại bỏ đúng trang `1`, ta cho truy xuất lại các trang `2, 3, 4, 5` một lần nữa trước khi truy xuất `6`: chuỗi `1, 2, 3, 4, 5, 2, 3, 4, 5, 6`.
  - Khi gặp `6`, trong $5$ khung đang có `{1, 2, 3, 4, 5}`: trang `1` vừa là trang vào sớm nhất (FIFO chọn loại `1`), vừa là trang có tần suất nhỏ nhất duy nhất bằng $1$ so với tần suất $2$ của các trang `2, 3, 4, 5` (LFU cũng chọn loại `1` mà không phụ thuộc quy tắc phá hòa).
- **Lỗi dễ mất điểm:** Quên bước xử lý *Page Fault* khi trang ở ngoài đĩa trong mô hình bộ nhớ ảo; hoặc chọn ví dụ LFU bị đồng hạng tần suất mà không giải thích quy tắc phá hòa; hoặc quên lập bảng khung trang qua từng bước truy xuất.

#### 4. Lời giải chuẩn tự luận

**a) Quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo trang bằng phương án kết hợp:**

1. **Nguyên lý tổ chức của phương án kết hợp:**
   - Địa chỉ ảo (địa chỉ logic) do CPU sinh ra gồm hai phần $\langle p, d \rangle$: **số hiệu trang ảo $p$** (*Page number*, gồm $m - n$ bit cao với không gian ảo $2^m$ bytes) và **độ lệch trong trang $d$** (*Page offset*, gồm $n$ bit thấp với kích thước trang $2^n$ bytes).
   - **Phương án kết hợp** kết hợp hai cấu trúc tra cứu:
     - **Bộ nhớ kết hợp tốc độ cao TLB (*Translation Look-aside Buffer*):** Lưu trữ một tập nhỏ các cặp $(p, f)$ được truy nhập gần đây/thường xuyên, cho phép tìm kiếm **song song** tất cả các phần tử trong một chu kỳ phần cứng.
     - **Bảng trang đầy đủ (*Page Table*) đặt trong bộ nhớ chính (RAM):** Lưu ánh xạ toàn bộ các trang của tiến trình, trong đó mỗi phần tử chứa số hiệu khung trang vật lý $f$ và **bit trạng thái `Valid – Invalid` ($v/i$)** cho biết trang đang có mặt trong RAM (`v`) hay đang nằm trên bộ nhớ ngoài (`i`).

2. **Sơ đồ khối quá trình biến đổi địa chỉ:**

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

3. **Các bước biến đổi địa chỉ ảo chi tiết:**
   - **Bước 1 (Tách địa chỉ và tra cứu TLB):** Khi CPU phát ra địa chỉ ảo $\langle p, d \rangle$, phần cứng MMU đưa số hiệu trang $p$ vào tìm kiếm đồng thời trên tất cả các dòng của TLB.
   - **Bước 2 (Trường hợp TLB Hit — tìm thấy $p$ trong TLB):** Phần cứng lấy ngay số hiệu khung trang vật lý $f$ tương ứng từ TLB, ghép với độ lệch $d$ thành địa chỉ vật lý $\langle f, d \rangle$ (tức $f \times 2^n + d$) để truy nhập trực tiếp RAM (chỉ tốn $1$ lần truy nhập bộ nhớ chính).
   - **Bước 3 (Trường hợp TLB Miss — không tìm thấy $p$ trong TLB):** MMU sử dụng thanh ghi cơ sở bảng trang (`PTBR`) cộng với chỉ số $p$ để đọc phần tử thứ $p$ trong Bảng trang ở RAM và kiểm tra bit `Valid – Invalid`:
     - **Nếu bit trạng thái là `v` (*Valid* — trang đang nằm trong RAM):**
       1. Đọc số hiệu khung trang $f$ từ phần tử thứ $p$ của Bảng trang.
       2. Nạp cặp ánh xạ $(p, f)$ vào TLB để phục vụ các lần truy nhập kế tiếp (nếu TLB đã đầy thì thay thế một mục cũ trong TLB).
       3. Ghép $f$ với $d$ tạo thành địa chỉ vật lý $\langle f, d \rangle$ và truy nhập RAM.
     - **Nếu bit trạng thái là `i` (*Invalid* — trang chưa có trong RAM):**
       1. Phần cứng phát sinh ngắt **Lỗi trang (*Page Fault*)**, chuyển quyền điều khiển cho Hệ điều hành.
       2. HĐH kiểm tra tính hợp lệ của địa chỉ ảo trong PCB (nếu truy nhập bất hợp pháp thì hủy tiến trình).
       3. Nếu hợp lệ, HĐH tìm một khung trang trống $f$ trong RAM (nếu RAM đầy thì chạy thuật toán thay thế trang để chọn trang hy sinh, ghi ra đĩa nếu bit `Dirty = 1`).
       4. HĐH phát lệnh đọc trang $p$ từ đĩa từ/vùng swap nạp vào khung trang $f$.
       5. HĐH cập nhật Bảng trang (ghi số khung $f$, đặt bit thành `v`) và cập nhật TLB.
       6. HĐH khởi động lại (*restart*) lệnh vừa bị ngắt; khi lệnh thực hiện lại, tra cứu sẽ tìm thấy khung $f$ hợp lệ và ghép $\langle f, d \rangle$ truy nhập dữ liệu thành công.

**b) Ví dụ chuỗi truy xuất trang để FIFO và LFU loại bỏ cùng $1$ trang bộ nhớ (với $5$ page frame):**

1. **Chọn chuỗi truy xuất trang:**
   Xét hệ thống được cấp $5$ khung trang vật lý (ban đầu đều trống) và chuỗi gồm $10$ lượt truy xuất trang sau:

   $$1,\; 2,\; 3,\; 4,\; 5,\; 2,\; 3,\; 4,\; 5,\; 6$$

2. **Bảng mô phỏng thuật toán FIFO (Vào trước – Ra trước):**
   - Nguyên tắc: Khi đầy $5$ khung mà xảy ra lỗi trang, chọn thay thế trang đã được nạp vào bộ nhớ **lâu nhất** (đứng đầu hàng đợi FIFO).

| Bước | $1$ | $2$ | $3$ | $4$ | $5$ | $6$ | $7$ | $8$ | $9$ | $10$ |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Trang truy xuất** | **$1$** | **$2$** | **$3$** | **$4$** | **$5$** | **$2$** | **$3$** | **$4$** | **$5$** | **$6$** |
| **Khung 1** | `1` | `1` | `1` | `1` | `1` | `1` | `1` | `1` | `1` | `6` |
| **Khung 2** | — | `2` | `2` | `2` | `2` | `2` | `2` | `2` | `2` | `2` |
| **Khung 3** | — | — | `3` | `3` | `3` | `3` | `3` | `3` | `3` | `3` |
| **Khung 4** | — | — | — | `4` | `4` | `4` | `4` | `4` | `4` | `4` |
| **Khung 5** | — | — | — | — | `5` | `5` | `5` | `5` | `5` | `5` |
| **Trạng thái** | Lỗi | Lỗi | Lỗi | Lỗi | Lỗi | Trúng | Trúng | Trúng | Trúng | **Lỗi (Loại `1`)** |

   - **Nhận xét FIFO:** Tại bước $10$ khi truy xuất trang `6`, thứ tự nạp vào bộ nhớ từ sớm nhất đến muộn nhất là `1, 2, 3, 4, 5`, do đó FIFO **loại bỏ trang `1`** để nạp trang `6`. Tổng số lỗi trang là $6$.

3. **Bảng mô phỏng thuật toán LFU (Ít sử dụng nhất):**
   - Nguyên tắc: Duy trì bộ đếm số lần truy xuất (*tần suất*) của từng trang; khi xảy ra lỗi trang và bộ nhớ đầy, chọn thay thế trang đang nằm trong khung trang có **số lần sử dụng ít nhất**.

| Bước | $1$ | $2$ | $3$ | $4$ | $5$ | $6$ | $7$ | $8$ | $9$ | $10$ |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Trang truy xuất** | **$1$** | **$2$** | **$3$** | **$4$** | **$5$** | **$2$** | **$3$** | **$4$** | **$5$** | **$6$** |
| **Khung 1** | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `1`(1) | `6`(1) |
| **Khung 2** | — | `2`(1) | `2`(1) | `2`(1) | `2`(1) | `2`(2) | `2`(2) | `2`(2) | `2`(2) | `2`(2) |
| **Khung 3** | — | — | `3`(1) | `3`(1) | `3`(1) | `3`(1) | `3`(2) | `3`(2) | `3`(2) | `3`(2) |
| **Khung 4** | — | — | — | `4`(1) | `4`(1) | `4`(1) | `4`(1) | `4`(2) | `4`(2) | `4`(2) |
| **Khung 5** | — | — | — | — | `5`(1) | `5`(1) | `5`(1) | `5`(1) | `5`(2) | `5`(2) |
| **Trạng thái** | Lỗi | Lỗi | Lỗi | Lỗi | Lỗi | Trúng | Trúng | Trúng | Trúng | **Lỗi (Loại `1`)** |

   *(Số trong ngoặc đơn là bộ đếm tần suất sử dụng hiện tại của trang tương ứng trong bảng).*

   - **Nhận xét LFU:** Ngay trước bước $10$, tần suất sử dụng của $5$ trang đang nằm trong bộ nhớ lần lượt là: $\text{freq}(1) = 1$, $\text{freq}(2) = \text{freq}(3) = \text{freq}(4) = \text{freq}(5) = 2$. Khi truy xuất trang `6`, trang có tần suất nhỏ nhất duy nhất là trang `1`, do đó LFU **loại bỏ trang `1`** để nạp trang `6`. Tổng số lỗi trang là $6$.

4. **Kết luận:** Với chuỗi truy xuất $1, 2, 3, 4, 5, 2, 3, 4, 5, 6$ trên $5$ page frame, tại thời điểm cần thay thế trang (bước $10$, nạp trang `6`), cả **FIFO** và **LFU** đều loại bỏ cùng một trang bộ nhớ là **trang `1`**.

---

### Câu 4

#### 1. Đề bài
- Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch.
- Ví dụ hệ thống file dùng ánh xạ block (kích thước block $8\text{ kbyte}$) khi:
  - Tạo file `doc1.txt` kích thước $10\text{k byte}$.
  - Xóa file `abc.exe`.
  - Ghi thêm vào file `doc1.txt` $8\text{ kbyte}$ nữa.

| $(0)$ | $(1)\quad \text{Abc.exe (1)}$ | $(2)\quad \text{Abc.exe (0)}$ | $(3)$ |
| :---: | :---: | :---: | :---: |
| $(4)$ | $(5)$ | $(6)$ | $(7)\ \dots$ |

#### 2. Kiến thức sử dụng
- **Điều phối CPU — Thuật toán Quay vòng (Round Robin), Điều phối theo Độ ưu tiên (Priority Scheduling) và Hàng đợi đa mức có phản hồi (MLFQ) (Chương 2, Mục 3.3; Bản đồ kiến thức Mục 32, 33, 34):** Vai trò của lượng tử thời gian $\tau$, quy tắc chọn $\tau$ thực nghiệm, độ ưu tiên tĩnh/động, hai chế độ trưng dụng/không trưng dụng, nạn đói (*Starvation*) và giải pháp Hóa già (*Aging*).
- **Cài đặt Hệ thống File — Phân phối vùng lưu trữ & Ánh xạ block (Chương 4, Mục 2.1; Bản đồ kiến thức Mục 72):** Cách đánh số block vật lý trên đĩa, tính số block cần cấp theo kích thước block ($8\text{ KB}$), phân mảnh trong ở block cuối, cấp phát và giải phóng block qua từng thao tác tạo/xóa/ghi nối tiếp file.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Thời gian lượng tử và mức ưu tiên trong lập lịch):** Phân tích tách bạch hai yếu tố: (1) *Thời gian lượng tử* ($\tau$) trong Round Robin (cơ chế ngắt timer, ảnh hưởng khi $\tau$ quá lớn hoặc quá nhỏ, quy tắc $80\%$); (2) *Mức ưu tiên* trong Priority Scheduling (tiêu chí xác định tĩnh/động, chế độ trưng dụng vs không trưng dụng, hiện tượng nạn đói và kỹ thuật *Aging*); sau đó nêu sự phối hợp của hai yếu tố này trong *MLFQ*.
- **Ý 2 (Ánh xạ block hệ thống file):**
  - Quan sát kỹ bảng trạng thái đĩa ban đầu: các ô `(0)`, `(1)`, `(2)`, `(3)`, `(4)`, `(5)`, `(6)`, `(7)...` là số hiệu **block vật lý** trên đĩa (mỗi block $8\text{ KB}$). Ô `(1)` chứa `Abc.exe (1)` và ô `(2)` chứa `Abc.exe (0)` biểu thị file `Abc.exe` đang chiếm $2$ block vật lý là `(2)` (block logic số $0$) và `(1)` (block logic số $1$); các ô trống `(0), (3), (4), (5), (6), (7), ...` là các block tự do.
  - Thực hiện tuần tự $3$ thao tác và **vẽ lại bảng trạng thái đĩa + bảng ánh xạ block sau mỗi bước**:
    1. Tạo `doc1.txt` ($10\text{ KB}$): cần $\lceil 10/8 \rceil = 2$ block $\to$ cấp $2$ block trống đầu tiên là `(0)` và `(3)`.
    2. Xóa `abc.exe`: giải phóng các block `(2)` và `(1)` về trạng thái trống.
    3. Ghi thêm $8\text{ KB}$ vào `doc1.txt`: tổng kích thước thành $10 + 8 = 18\text{ KB}$, cần $\lceil 18/8 \rceil = 3$ block; phần $6\text{ KB}$ còn dư ở cuối block `(3)` được lấp đầy và cần cấp thêm $1$ block mới là block trống nhỏ nhất `(1)` cho `doc1.txt (2)`.
- **Lỗi dễ mất điểm:** Nhầm `Abc.exe (1)` và `Abc.exe (0)` là kích thước thay vì chỉ số block logic của file; hoặc cấp phát nhầm thêm $2$ block khi ghi thêm $8\text{ KB}$ vào `doc1.txt` mà quên tận dụng $6\text{ KB}$ trống còn lại của block cuối `doc1.txt (1)`, hoặc không vẽ lại bảng đĩa qua từng thao tác.

#### 4. Lời giải chuẩn tự luận

**a) Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch:**

1. **Yếu tố thời gian lượng tử (`Time quantum` / `Time slice`, ký hiệu $\tau$):**
   - **Khái niệm:** Là khoảng thời gian CPU liên tiếp tối đa được cấp cho một tiến trình trong mỗi lượt thực thi ở thuật toán điều phối **Quay vòng (*Round Robin — RR*)** (thường nằm trong khoảng $10\text{ ms}$ đến $100\text{ ms}$).
   - **Cơ chế hoạt động:** Khi hết $\tau$ mà tiến trình vẫn chưa kết thúc (hoặc chưa tự nguyện nhường CPU để làm I/O), bộ định thời (*timer*) phát sinh ngắt đồng hồ; Hệ điều hành trưng dụng CPU, thực hiện chuyển ngữ cảnh (*Context Switch*) và đưa tiến trình đó về cuối hàng đợi `Ready-queue` để nhường lượt cho tiến trình kế tiếp.
   - **Ảnh hưởng của việc lựa chọn giá trị $\tau$:**
     - Nếu $\tau$ **quá lớn**: Hầu hết các tiến trình chạy xong chu kỳ CPU trước khi hết $\tau$, làm thuật toán RR suy biến thành **FCFS**, đánh mất tính phản hồi nhanh của hệ thống phân chia thời gian (*time-sharing*).
     - Nếu $\tau$ **quá nhỏ**: Số lần ngắt và chuyển ngữ cảnh (*Context Switch*) tăng rất cao; vì chuyển ngữ cảnh là chi phí phụ (*overhead*) thuần túy nên hiệu suất sử dụng CPU hữu ích giảm mạnh.
     - **Nguyên tắc chọn $\tau$ trong thực tế:** Chọn $\tau$ lớn hơn nhiều so với thời gian chuyển ngữ cảnh (thường gấp $10$–$100$ lần) và theo quy tắc thực nghiệm sao cho **khoảng $80\%$ các chu kỳ CPU (*CPU bursts*) ngắn hơn $\tau$**.

2. **Yếu tố mức ưu tiên (`Priority`) của tiến trình:**
   - **Khái niệm:** Mỗi tiến trình được gán một giá trị số nguyên biểu thị mức độ ưu tiên (lưu trong PCB). Bộ điều phối luôn chọn cấp CPU cho tiến trình trong `Ready-queue` có độ ưu tiên cao nhất (quy ước số nhỏ là ưu tiên cao hoặc số lớn là ưu tiên cao tùy hệ điều hành).
   - **Cách xác định độ ưu tiên:**
     - *Ưu tiên tĩnh:* Xác định cố định khi tạo tiến trình dựa trên thuộc tính nội tại (giới hạn thời gian, nhu cầu bộ nhớ, tỉ lệ I/O so với CPU) hoặc tiêu chí ngoại tại (tiến trình hệ thống hay người dùng, quyền hạn tài khoản...).
     - *Ưu tiên động:* Tự động điều chỉnh trong quá trình chạy dựa theo hành vi tiến trình (ví dụ tăng ưu tiên cho tiến trình tương tác/I/O, giảm ưu tiên khi tiến trình dùng hết $\tau$).
   - **Hai chế độ điều phối:**
     - *Không trưng dụng (Non-preemptive):* Tiến trình có độ ưu tiên cao mới đến được xếp lên đầu hàng đợi nhưng phải chờ tiến trình đang chạy tự giải phóng CPU.
     - *Có trưng dụng (Preemptive):* Nếu có tiến trình mới đến `Ready-queue` có độ ưu tiên cao hơn tiến trình đang chạy, Hệ điều hành lập tức trưng dụng CPU để cấp cho tiến trình mới.
   - **Nhược điểm Nạn đói (`Starvation`) và giải pháp Hóa già (`Aging`):** Các tiến trình có mức ưu tiên thấp có thể bị bỏ đói vô hạn nếu luôn có tiến trình ưu tiên cao hơn xuất hiện. Để khắc phục, Hệ điều hành áp dụng kỹ thuật **Hóa già (*Aging*)**: tăng dần độ ưu tiên của những tiến trình đã phải chờ lâu trong `Ready-queue` để đảm bảo mọi tiến trình đều được thực thi sau một thời gian hữu hạn.

3. **Phối hợp cả hai yếu tố trong lập lịch hiện đại:**
   Trong các bộ lập lịch thực tế như **Hàng đợi đa mức có phản hồi (*MLFQ*)**, mức ưu tiên dùng để phân tầng hàng đợi và quyết định quyền được chạy trước, còn thời gian lượng tử $\tau$ dùng để giới hạn thời gian chiếm dụng CPU ở mỗi mức (ví dụ hàng đợi ưu tiên cao $Q_0$ dùng $\tau = 8\text{ ms}$, nếu chạy hết $\tau$ mà chưa xong thì hạ xuống hàng đợi ưu tiên thấp hơn $Q_1$ với $\tau = 16\text{ ms}$, rồi xuống $Q_2$ dùng `FCFS`).

**b) Mô phỏng hệ thống file dùng ánh xạ block (kích thước block $= 8\text{ KB}$):**

- **Quy ước ban đầu từ bảng đề bài:**
  - Mỗi ô $(i)$ biểu diễn block vật lý thứ $i$ trên đĩa có kích thước $8\text{ KB}$ ($8192\text{ bytes}$).
  - Ký hiệu `TenFile (k)` trong ô $(i)$ cho biết block vật lý $(i)$ đang lưu **block logic thứ $k$** (đánh số từ $0$) của tệp `TenFile`; các ô để trống `(0), (3), (4), (5), (6), (7), ...` là các block tự do, khi cấp phát mới hệ thống chọn các block trống có chỉ số nhỏ nhất trước.
  - Trạng thái ban đầu: `Abc.exe` chiếm $2$ block vật lý là `(2)` (chứa `Abc.exe (0)`) và `(1)` (chứa `Abc.exe (1)`). Bảng ánh xạ của `Abc.exe` là `[2, 1]`.

1. **Bước 1 — Tạo file `doc1.txt` kích thước $10\text{ KB}$:**
   - Số block cần cấp cho `doc1.txt`:

     $$\left\lceil \frac{10\text{ KB}}{8\text{ KB}} \right\rceil = 2\text{ blocks}$$

     *(trong đó `doc1.txt (0)` chứa $8\text{ KB}$ đầu và `doc1.txt (1)` chứa $2\text{ KB}$ tiếp theo, còn dư $8 - 2 = 6\text{ KB}$ trống ở cuối block thứ hai)*.
   - Hai block trống đầu tiên trên đĩa là `(0)` và `(3)` (vì `(1)` và `(2)` đang thuộc về `Abc.exe`).
   - Hệ thống cấp phát: `(0)` $\leftarrow$ `doc1.txt (0)`, `(3)` $\leftarrow$ `doc1.txt (1)`.
   - Bảng ánh xạ block của `doc1.txt`: `0 -> (0)`, `1 -> (3)` (danh sách block: `[0, 3]`).

   Trạng thái đĩa sau Bước 1:

| $(0)\quad \text{doc1.txt (0)}$ | $(1)\quad \text{Abc.exe (1)}$ | $(2)\quad \text{Abc.exe (0)}$ | $(3)\quad \text{doc1.txt (1)}$ |
| :---: | :---: | :---: | :---: |
| $(4)$ | $(5)$ | $(6)$ | $(7)\ \dots$ |

2. **Bước 2 — Xóa file `abc.exe` (`Abc.exe`):**
   - Hệ thống xóa mục quản lý của `Abc.exe` và giải phóng các block vật lý đang được cấp phát cho tệp này là `(2)` và `(1)` về trạng thái tự do (trống).
   - Các block của `doc1.txt` là `(0)` và `(3)` vẫn giữ nguyên.

   Trạng thái đĩa sau Bước 2:

| $(0)\quad \text{doc1.txt (0)}$ | $(1)$ | $(2)$ | $(3)\quad \text{doc1.txt (1)}$ |
| :---: | :---: | :---: | :---: |
| $(4)$ | $(5)$ | $(6)$ | $(7)\ \dots$ |

3. **Bước 3 — Ghi thêm vào file `doc1.txt` $8\text{ KB}$ nữa:**
   - Sau khi ghi nối tiếp $8\text{ KB}$, tổng kích thước của `doc1.txt` trở thành:

     $$10\text{ KB} + 8\text{ KB} = 18\text{ KB}.$$

   - Tổng số block cần thiết cho `doc1.txt` lúc này là:

     $$\left\lceil \frac{18\text{ KB}}{8\text{ KB}} \right\rceil = 3\text{ blocks}.$$

   - Cụ thể: $6\text{ KB}$ đầu của phần dữ liệu mới được ghi vào $6\text{ KB}$ còn trống trong block `(3)` (lấp đầy `doc1.txt (1)` thành $8\text{ KB}$); phần còn lại $8 - 6 = 2\text{ KB}$ được lưu vào **$1$ block mới** là block trống có chỉ số nhỏ nhất hiện tại trên đĩa: block `(1)` $\leftarrow$ `doc1.txt (2)` (còn dư $6\text{ KB}$ phân mảnh trong ở block cuối).
   - Bảng ánh xạ block cuối cùng của `doc1.txt`: `0 -> (0)`, `1 -> (3)`, `2 -> (1)` (danh sách block: `[0, 3, 1]`).

   Trạng thái đĩa sau Bước 3:

| $(0)\quad \text{doc1.txt (0)}$ | $(1)\quad \text{doc1.txt (2)}$ | $(2)$ | $(3)\quad \text{doc1.txt (1)}$ |
| :---: | :---: | :---: | :---: |
| $(4)$ | $(5)$ | $(6)$ | $(7)\ \dots$ |

---

### Câu 5

#### 1. Đề bài
- Một số nhược điểm của Linux.
- Cú pháp lệnh trong Linux/UNIX, cho ví dụ.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng về Hệ điều hành Linux/UNIX (ngoài giáo trình C1–C5, theo quy định `hust-exam-solver`):** Đặc điểm thực tế của hệ sinh thái Linux (giao diện quản trị, trình điều khiển phần cứng, phần mềm thương mại/game, sự phân mảnh bản phân phối, mô hình hỗ trợ và kiến trúc nhân monolithic) cùng cú pháp chuẩn dòng lệnh POSIX/Shell trong Linux/UNIX.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Nhược điểm của Linux):** Trình bày rõ ràng $5$–$6$ nhược điểm thực tế, mang tính kỹ thuật và hệ sinh thái của Linux (tránh nêu cảm tính chung chung): độ dốc học tập với giao diện dòng lệnh, hỗ trợ phần cứng/driver từ hãng sản xuất, thiếu phần mềm thương mại và game gốc, sự phân mảnh giữa nhiều bản phân phối (*distro*), và đặc thù hỗ trợ kỹ thuật / rủi ro từ nhân nguyên khối (*monolithic*).
- **Ý 2 (Cú pháp lệnh trong Linux/UNIX & ví dụ):** Nêu chuẩn mẫu `tên_lệnh [tùy_chọn] [đối_số]`, giải thích vai trò từng thành phần (tính phân biệt chữ hoa/thường, tùy chọn ngắn `-x` vs tùy chọn dài `--xxx`, cách gộp tùy chọn ngắn, đối số đầu vào/đích, các ký tự nối/chuyển hướng cơ bản như `;`, `|`, `>`, `<`), rồi đưa ra các ví dụ cụ thể kèm phân tích từng thành phần.
- **Lỗi dễ mất điểm:** Chỉ liệt kê tên nhược điểm quá vắn tắt mà không giải thích nguyên nhân; viết sai cú pháp lệnh (ví dụ quên phân biệt tùy chọn và đối số, hoặc viết ví dụ nhưng không chỉ rõ đâu là lệnh, đâu là tùy chọn, đâu là đối số).

#### 4. Lời giải chuẩn tự luận

**a) Một số nhược điểm của hệ điều hành Linux:**

1. **Khó tiếp cận với người dùng phổ thông (độ dốc học tập cao):** Nhiều thao tác cấu hình hệ thống, quản trị mạng, phân quyền và khắc phục sự cố trong Linux đòi hỏi làm việc qua giao diện dòng lệnh (*Command Line Interface — Shell*) và chỉnh sửa trực tiếp các tệp cấu hình văn bản (trong `/etc/`), kém trực quan hơn so với các tác vụ đồ họa mặc định trên Windows hoặc macOS.
2. **Hệ sinh thái phần mềm thương mại và trò chơi (Games) còn hạn chế:** Nhiều bộ phần mềm chuyên ngành phổ biến (như Adobe Creative Cloud, Microsoft Office bản cài đặt đầy đủ, phần mềm CAD/kế toán chuyên dụng) và nhiều trò chơi AAA không hỗ trợ chạy trực tiếp (*native*) trên Linux, buộc người dùng phải chạy qua lớp tương thích (Wine, Proton) hoặc máy ảo với hiệu năng và độ ổn định không đồng đều.
3. **Hỗ trợ phần cứng và trình điều khiển (*Drivers*) từ nhà sản xuất chậm hoặc thiếu:** Một số hãng phần cứng (card đồ họa rời, card Wi-Fi mới, máy in, bảng vẽ, thiết bị ngoại vi chuyên dụng) ưu tiên phát triển driver cho Windows/macOS và không cung cấp driver chính thức hoặc thông số mở cho Linux, gây khó khăn khi cài đặt trên phần cứng đời mới.
4. **Sự phân mảnh giữa nhiều bản phân phối (*Distributions*):** Linux có hàng trăm bản phân phối khác nhau (Ubuntu, Debian, Fedora, Arch Linux, RHEL...) sử dụng các trình quản lý gói khác nhau (`apt`, `dnf`/`yum`, `pacman`...), thư viện và vị trí tệp cấu hình có thể sai khác, làm tăng chi phí đóng gói/kiểm thử phần mềm và gây bỡ ngỡ cho người dùng khi chuyển đổi giữa các bản phân phối.
5. **Khó khăn về hỗ trợ kỹ thuật chính thức và trách nhiệm bảo hành:** Phần lớn các bản phân phối Linux miễn phí dựa vào cộng đồng; khi gặp sự cố nghiêm trọng, người dùng thường phải tự tra cứu hoặc nhờ diễn đàn cộng đồng hỗ trợ (trừ khi sử dụng các gói hỗ trợ thương mại trả phí như Red Hat Enterprise Linux hoặc SUSE Linux Enterprise).
6. **Đặc thù của nhân nguyên khối (*Monolithic*) và rủi ro cấu hình sai quyền:** Dù hỗ trợ nạp động mô-đun nhân (*LKM*), nhân Linux vẫn mang kiến trúc nguyên khối nên lỗi ở một driver/mô-đun bên thứ ba trong không gian nhân có thể gây treo toàn hệ thống (*kernel panic*); ngoài ra nếu người quản trị lạm dụng quyền `root`/`sudo` hoặc cấp quyền rộng quá mức (như `chmod 777`) sẽ dễ làm suy giảm tính bảo mật vốn có của hệ thống.

**b) Cú pháp lệnh trong Linux/UNIX và ví dụ:**

1. **Cú pháp tổng quát của một dòng lệnh trong Shell (Linux/UNIX):**

```text
tên_lệnh  [tùy_chọn]  [đối_số]
```

   *(Trong tài liệu tiếng Anh: `command [options] [arguments]`, trong đó cặp dấu ngoặc vuông `[...]` biểu thị thành phần không bắt buộc).*

   - **`tên_lệnh` (`command`):** Tên tệp chương trình thực thi hoặc lệnh nội trú của Shell (*built-in*). Đây là thành phần **bắt buộc**; Linux/UNIX **phân biệt chữ hoa và chữ thường** (*case-sensitive*, ví dụ `ls` hợp lệ còn `LS` là lệnh khác hoặc báo lỗi).
   - **`[tùy_chọn]` (`options` / `flags`):** Dùng để điều chỉnh hành vi hoặc định dạng đầu ra của lệnh:
     - *Tùy chọn ngắn (short options):* Bắt đầu bằng một dấu gạch ngang `-` kèm một ký tự (ví dụ `-l`, `-a`). Nhiều tùy chọn ngắn có thể viết gộp sau một dấu `-` (ví dụ `-la` tương đương `-l -a`).
     - *Tùy chọn dài (long options):* Bắt đầu bằng hai dấu gạch ngang `--` kèm tên đầy đủ dễ đọc (ví dụ `--all`, `--human-readable`).
   - **`[đối_số]` (`arguments`):** Đối tượng mà lệnh tác động tới (tên tệp, đường dẫn thư mục, tên người dùng, chuỗi mẫu tìm kiếm, giá trị tham số cho tùy chọn...). Các thành phần trên dòng lệnh được phân tách nhau bằng một hoặc nhiều khoảng trắng (*space* / *tab*).
   - **Mở rộng ghép lệnh trên Shell:** Có thể kết hợp nhiều lệnh trên một dòng bằng toán tử `;` (chạy tuần tự), `&&` (chạy lệnh sau nếu lệnh trước thành công), `||` (chạy lệnh sau nếu lệnh trước thất bại), toán tử chuyển hướng (`>`, `>>`, `<`) và đường ống (`|` — truyền đầu ra chuẩn của lệnh trước sang đầu vào chuẩn của lệnh sau).

2. **Ví dụ minh họa cụ thể:**

   - **Ví dụ 1: Liệt kê chi tiết toàn bộ tệp và thư mục trong `/home/user`**
     ```bash
     ls -la /home/user
     ```
     - `ls`: **tên lệnh** (liệt kê nội dung thư mục).
     - `-la`: **tùy chọn** gộp từ `-l` (hiển thị dạng danh sách chi tiết gồm quyền truy nhập, số liên kết, chủ sở hữu, kích thước, thời gian sửa đổi) và `-a` (hiển thị cả các tệp ẩn có tên bắt đầu bằng dấu `.`).
     - `/home/user`: **đối số** (đường dẫn thư mục cần liệt kê).

   - **Ví dụ 2: Sao chép đệ quy cả thư mục nguồn sang thư mục đích**
     ```bash
     cp -r /home/user/docs /home/user/backup
     ```
     - `cp`: **tên lệnh** (sao chép tệp/thư mục).
     - `-r`: **tùy chọn** (sao chép đệ quy toàn bộ thư mục con và các tệp bên trong).
     - `/home/user/docs` và `/home/user/backup`: hai **đối số** (đường dẫn nguồn và đường dẫn đích).

   - **Ví dụ 3: Thay đổi quyền truy nhập tệp bằng `chmod`**
     ```bash
     chmod 755 run.sh
     ```
     - `chmod`: **tên lệnh** (thay đổi quyền truy nhập).
     - `755` và `run.sh`: hai **đối số** (không có tùy chọn `-...`), trong đó `755` quy định quyền ở hệ bát phân (`rwxr-xr-x`: chủ sở hữu có toàn quyền đọc/ghi/thực thi, nhóm và người dùng khác có quyền đọc và thực thi) áp dụng cho tệp `run.sh`.

   - **Ví dụ 4: Lệnh kết hợp đường ống (`|`) và tìm kiếm văn bản**
     ```bash
     grep -i "error" /var/log/syslog | head -n 5
     ```
     - Lệnh 1: `grep` là **tên lệnh**, `-i` là **tùy chọn** (tìm kiếm không phân biệt hoa/thường), `"error"` và `/var/log/syslog` là các **đối số** (từ khóa cần tìm và tệp nhật ký nguồn).
     - Toán tử `|` chuyển toàn bộ kết quả tìm thấy sang lệnh 2 (`head` với tùy chọn `-n` và đối số `5`) để chỉ lấy $5$ dòng đầu tiên.
