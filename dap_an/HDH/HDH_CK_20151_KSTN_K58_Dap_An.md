# Đáp Án Chi Tiết — Kỳ 20151 (KSTN K58 — Đề 1) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20151_KSTN_K58.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20151 (KSTN K58 — `HDH_CK_20151_KSTN_K58.pdf`)

### Câu 1

#### 1. Đề bài
- Trình bày thao tác tạm dừng và kích hoạt.
- Khái niệm hạt nhân HĐH.

#### 2. Kiến thức sử dụng
- **Trạng thái tiến trình, PCB và các thao tác điều khiển tiến trình:** Chương 2 — Mục 1.1 (*Khái niệm, không gian địa chỉ, trạng thái và PCB*), Mục 1.2 (*Điều phối tiến trình và Chuyển ngữ cảnh (Context Switch)*), Mục 1.3 (*Các thao tác trên tiến trình*); Bản đồ kiến thức: Mục 19 (*Tiến trình, Không gian nhớ & 5 Trạng thái*), Mục 20 (*Khối điều khiển tiến trình (PCB)*), Mục 21 (*Hàng đợi điều phối, 3 Cấp điều phối & Chuyển ngữ cảnh*).
- **Hạt nhân (Kernel) và cấu trúc Hệ điều hành:** Chương 1 — Mục 1.2 (*Khái niệm, vị trí và mục tiêu của Hệ điều hành*), Mục 6.2 (*Các dịch vụ của Hệ điều hành và Lời gọi hệ thống*), Mục 6.3 (*Các mô hình cấu trúc Hệ điều hành*); Bản đồ kiến thức: Mục 2 (*Vị trí và Mục tiêu của Hệ điều hành*), Mục 16 (*Dịch vụ HĐH và Cơ chế chuyển chế độ User/Kernel*), Mục 17 (*4 Mô hình cấu trúc Hệ điều hành*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu lý thuyết tổng hợp về vòng đời điều khiển tiến trình (Chương 2) và kiến trúc cốt lõi của Hệ điều hành (Chương 1).
- **Hướng tư duy:**
  - Với ý **thao tác tạm dừng và kích hoạt**, cần trình bày rõ mục đích, điều kiện kích hoạt, chuyển đổi trạng thái trong `PCB`, vai trò của bộ điều phối trung hạn (hoán đổi *swap out / swap in* ra bộ nhớ phụ nếu thiếu RAM) và phân biệt rạch ròi với cặp thao tác chờ/đánh thức (`Block/Wakeup`) khi tiến trình tự chờ vào/ra.
  - Với ý **hạt nhân HĐH (Kernel)**, cần nêu đủ bản chất thường trú trong RAM, chế độ thực thi đặc quyền (*Kernel mode*), các chức năng trung tâm và các mô hình tổ chức hạt nhân (nguyên khối, vi nhân).
- **Lỗi dễ mất điểm:** Nhầm lẫn thao tác *tạm dừng (Suspend)* với *chờ đợi sự kiện I/O (Waiting/Blocked)*; hoặc định nghĩa hạt nhân quá chung chung mà thiếu yếu tố *thường trú trong bộ nhớ chính* và *chế độ đặc quyền*.

#### 4. Lời giải chuẩn tự luận

**a) Thao tác tạm dừng và kích hoạt đối với tiến trình**

Trong mô hình quản lý tiến trình (mở rộng từ mô hình $5$ trạng thái cơ bản `New`, `Ready`, `Running`, `Waiting/Blocked`, `Terminated` với nhóm trạng thái tạm dừng `Suspended`: `Ready-Suspended` và `Blocked-Suspended`), hệ điều hành cung cấp cặp thao tác điều khiển **tạm dừng** (`Suspend`) và **kích hoạt** (`Activate` / `Resume`):

1. **Thao tác tạm dừng (`Suspend`):**
   - **Khái niệm:** Là thao tác đình chỉ tạm thời hoạt động của một tiến trình đang tồn tại trong hệ thống, chuyển tiến trình từ trạng thái hoạt động/chờ trong bộ nhớ chính (`Running`, `Ready` hoặc `Waiting/Blocked`) sang trạng thái **tạm dừng (`Suspended`)**. Tiến trình bị tạm dừng sẽ không được bộ điều phối ngắn hạn cấp phát CPU cho tới khi được kích hoạt lại.
   - **Nguyên nhân / hoàn cảnh thực hiện:**
     - Hệ thống thiếu bộ nhớ chính (RAM): bộ điều phối trung hạn (*Medium-term scheduler*) tạm dừng một số tiến trình và chuyển không gian nhớ của chúng ra vùng hoán đổi trên đĩa (*swap out*) để giải phóng khung trang RAM cho các tiến trình khác.
     - Yêu cầu từ người dùng hoặc tiến trình cha (ví dụ nhấn tổ hợp phím `Ctrl+Z` trong UNIX/Linux, hoặc dùng công cụ gỡ lỗi *debug*, kiểm tra hoạt động của tiến trình).
     - Kiểm soát tải hệ thống (giảm mức độ đa chương khi CPU hoặc I/O quá tải) hoặc cô lập tiến trình nghi ngờ gây lỗi.
   - **Quy trình thực hiện của Hệ điều hành:**
     - Nếu tiến trình đang ở trạng thái `Running`, lưu toàn bộ ngữ cảnh CPU (bộ đếm chương trình `PC`, thanh ghi trạng thái `PSW`, các thanh ghi đa dụng) vào Khối điều khiển tiến trình (`PCB`).
     - Rút tiến trình ra khỏi hàng đợi điều phối CPU (`Ready queue`).
     - Cập nhật trường trạng thái trong `PCB`: từ `Ready`/`Running` sang `Ready-Suspended`, hoặc từ `Waiting/Blocked` sang `Blocked-Suspended`.
     - Nếu tạm dừng để giải phóng RAM, ghi ảnh bộ nhớ của tiến trình từ RAM ra bộ nhớ phụ (đĩa).

2. **Thao tác kích hoạt (`Activate` / `Resume`):**
   - **Khái niệm:** Là thao tác ngược lại với tạm dừng, khôi phục một tiến trình đang ở trạng thái `Suspended` trở lại hệ thống hàng đợi điều phối thông thường để tiếp tục vòng đời thực thi.
   - **Quy trình thực hiện của Hệ điều hành:**
     - Nếu không gian nhớ của tiến trình trước đó đã bị đẩy ra đĩa, bộ điều phối trung hạn thực hiện nạp lại không gian nhớ của tiến trình vào bộ nhớ chính (*swap in*).
     - Cập nhật trạng thái trong `PCB` và đưa tiến trình vào hàng đợi thích hợp:
       - Nếu tiến trình đang ở `Ready-Suspended`: chuyển thành `Ready` và đưa vào hàng đợi sẵn sàng (`Ready queue`) để chờ bộ điều phối ngắn hạn cấp CPU.
       - Nếu tiến trình đang ở `Blocked-Suspended`: nếu sự kiện vào/ra mà nó chờ vẫn chưa hoàn tất thì chuyển về `Waiting/Blocked`; nếu sự kiện đó đã hoàn tất trong khoảng thời gian bị tạm dừng thì chuyển sang `Ready`.
     - Khi được cấp CPU trở lại, tiến trình khôi phục ngữ cảnh từ `PCB` và tiếp tục thực thi đúng tại lệnh kế tiếp thời điểm bị tạm dừng.

3. **Phân biệt với thao tác chờ đợi / đánh thức (`Block / Wakeup`):**
   - `Block/Wakeup` phát sinh do nhu cầu nội tại của chính tiến trình (ví dụ tiến trình tự gọi lời gọi hệ thống đọc đĩa hoặc chờ semaphore), tiến trình thường vẫn nằm trong bộ nhớ chính.
   - `Suspend/Activate` thường do tác nhân bên ngoài (người dùng, tiến trình cha hoặc bộ điều phối trung hạn của HĐH) tác động lên tiến trình và có thể đi kèm hoán đổi bộ nhớ ra đĩa.

**b) Khái niệm hạt nhân Hệ điều hành (Kernel)**

- **Định nghĩa:** **Hạt nhân (Kernel)** là thành phần cốt lõi và trung tâm nhất của Hệ điều hành, đóng vai trò lớp phần mềm trung gian trực tiếp làm việc với phần cứng máy tính. Hạt nhân được nạp vào bộ nhớ chính (RAM) ngay khi khởi động máy và **luôn thường trú trong RAM** trong suốt thời gian hệ thống hoạt động.
- **Đặc quyền thực thi:** Mã lệnh của hạt nhân chạy ở **chế độ đặc quyền (Kernel mode / Supervisor mode)**, có toàn quyền truy nhập tập lệnh phần cứng, thanh ghi điều khiển, bộ nhớ vật lý và các thiết bị ngoại vi; trong khi các chương trình ứng dụng chạy ở **chế độ người dùng (User mode)** và chỉ có thể yêu cầu dịch vụ của hạt nhân thông qua **lời gọi hệ thống (System Calls)** hoặc cơ chế ngắt/bẫy (*trap*).
- **Các chức năng cơ bản của hạt nhân:**
  1. **Quản lý và điều phối tiến trình/luồng:** Tạo, hủy, tạm dừng, kích hoạt tiến trình; chuyển ngữ cảnh (`Context Switch`); điều phối CPU và cung cấp cơ chế đồng bộ hóa, truyền thông liên tiến trình (`IPC`).
  2. **Quản lý bộ nhớ chính:** Theo dõi trạng thái vùng nhớ vật lý, cấp phát/thu hồi RAM, quản lý bảng trang và cơ chế bộ nhớ ảo cùng khối `MMU`.
  3. **Quản lý thiết bị vào/ra và xử lý ngắt:** Tiếp nhận ngắt phần cứng/phần mềm, tra bảng vector ngắt (`IVT`), chạy trình phục vụ ngắt (`ISR`) và điều khiển thiết bị thông qua các trình điều khiển thiết bị (*Device Drivers*).
  4. **Bảo vệ hệ thống và cung cấp giao diện lời gọi hệ thống:** Kiểm soát quyền truy cập tài nguyên, cô lập không gian nhớ giữa các tiến trình và bảo vệ hạt nhân khỏi lỗi của ứng dụng người dùng.
- **Các mô hình tổ chức hạt nhân tiêu biểu:**
  - **Hạt nhân nguyên khối (Monolithic Kernel):** Toàn bộ các dịch vụ cốt lõi (quản lý tiến trình, bộ nhớ, hệ thống file, trình điều khiển thiết bị) nằm chung trong một không gian địa chỉ đặc quyền (ví dụ: UNIX truyền thống, Linux).
  - **Vi nhân (Microkernel / Mô hình Khách–Chủ):** Tối giản hạt nhân, chỉ giữ lại các chức năng tối thiểu nhất (IPC, quản lý bộ nhớ cơ bản, điều phối CPU mức thấp); các dịch vụ như hệ thống file hay quản lý thiết bị chạy như các tiến trình mức người dùng và trao đổi qua thông điệp.
  - **Hạt nhân lai (Hybrid Kernel):** Kết hợp đặc điểm của cả hai mô hình trên nhằm cân bằng giữa hiệu năng và tính mô-đun (ví dụ: nhân Windows NT).

---

### Câu 2

#### 1. Đề bài
- Khái niệm semaphore và ứng dụng trong giải quyết loại trừ.
- Thế nào là trạng thái ổn định, không ổn định trong thuật toán Banker. Tìm ví dụ trạng thái ổn định cho hệ thống có 4 tiến trình và 24 tài nguyên cùng loại.

#### 2. Kiến thức sử dụng
- **Đoạn găng và Kỹ thuật Đèn báo (Semaphore):** Chương 2 — Mục 4.1 (*Lỗi bất nhất dữ liệu, Đoạn găng và 3 yêu cầu của chương trình điều độ*), Mục 4.4 (*Kỹ thuật Đèn báo (Semaphore — Dijkstra)*); Bản đồ kiến thức: Mục 35 (*Điều kiện cạnh tranh (Race Condition), Đoạn găng & 3 Yêu cầu bắt buộc*), Mục 38 (*Kỹ thuật Đèn báo (Semaphore — Dijkstra) & Chống chờ tích cực*).
- **Trạng thái an toàn (ổn định) và Thuật toán Nhà băng (Banker):** Chương 2 — Mục 5.3 (*Phòng tránh bế tắc (Deadlock Avoidance) & Thuật toán Nhà băng (Banker's Algorithm)*); Bản đồ kiến thức: Mục 45 (*Trạng thái an toàn (Safe State) & Chuỗi an toàn*), Mục 46 (*Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu 2 gồm 2 phần trọng tâm của Chương 2: đồng bộ hóa tiến trình bằng Semaphore và phòng tránh bế tắc bằng thuật toán Banker.
- **Hướng tư duy:**
  - Ở ý (a): định nghĩa chính xác cấu trúc `Semaphore` cùng tính nguyên tử (*atomic*) của `wait(S)` và `signal(S)`, giải thích cơ chế chống chờ tích cực bằng hàng đợi `S.list`, sau đó cài đặt giải pháp loại trừ tương hỗ với `mutex = 1` và kiểm chứng 3 yêu cầu đoạn găng.
  - Ở ý (b): nêu rõ thuật ngữ *trạng thái ổn định* tương ứng với *trạng thái an toàn (Safe State)* và *trạng thái không ổn định* tương ứng với *trạng thái không an toàn (Unsafe State)*. Khi xây dựng ví dụ cho $4$ tiến trình ($P_0, P_1, P_2, P_3$) và `Total = 24` tài nguyên cùng loại, chọn bảng `Allocation` và `Max` sao cho $\text{Available} = 24 - \sum \text{Allocation}$ nhỏ hơn `Max` tối đa nhưng vẫn đủ khởi động một tiến trình rồi lan truyền giải phóng dần để tạo ra chuỗi ổn định/an toàn rõ nét qua đầy đủ $4$ bước thuật toán Banker.
- **Lỗi dễ mất điểm:** Quên tính chất **nguyên tử (không bị ngắt giữa chừng)** của `wait` và `signal`; nhầm lẫn *trạng thái không ổn định (unsafe)* là chắc chắn đang bị *bế tắc (deadlock)*; hoặc chọn ví dụ Banker mà tổng `Allocation` vượt quá $24$.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm Semaphore và ứng dụng trong giải quyết loại trừ tương hỗ**

1. **Khái niệm Semaphore (Đèn báo — E. Dijkstra):**
   - **Định nghĩa:** `Semaphore` $S$ là một biến/đối tượng đồng bộ hóa gồm một giá trị nguyên `S.value` (và hàng đợi tiến trình `S.list` trong cài đặt chống chờ tích cực). Sau khi được khởi tạo giá trị ban đầu một lần, mọi tiến trình chỉ được phép truy cập $S$ thông qua **hai phép toán nguyên tử (atomic operations)** — tức không thể bị ngắt giữa chừng bởi bộ điều phối khi đang thực thi:
     - **`wait(S)`** (còn ký hiệu là $P(S)$ hoặc `down(S)`):
       - Dạng dùng hàng đợi (chống chờ tích cực — *No busy waiting*):
         ```c
         wait(semaphore *S) {
             S->value--;
             if (S->value < 0) {
                 // Đưa tiến trình hiện tại vào hàng đợi S->list
                 block();
             }
         }
         ```
       - (Nếu cài đặt dạng cơ bản có chờ tích cực: `while (S <= 0); S--;`).
     - **`signal(S)`** (còn ký hiệu là $V(S)$ hoặc `up(S)`):
       - Dạng dùng hàng đợi:
         ```c
         signal(semaphore *S) {
             S->value++;
             if (S->value <= 0) {
                 // Lấy một tiến trình P ra khỏi hàng đợi S->list
                 wakeup(P);
             }
         }
         ```
       - (Nếu cài đặt dạng cơ bản: `S++;`).
   - **Phân loại:**
     - **Semaphore đếm (Counting Semaphore):** `S.value` nhận giá trị nguyên bất kỳ, dùng để quản lý tài nguyên có nhiều đơn vị giống nhau hoặc đồng bộ thứ tự thực hiện.
     - **Semaphore nhị phân (Binary Semaphore / Mutex):** Giá trị khởi tạo bằng $1$ (chỉ nhận các trạng thái logic khóa/mở tương ứng cho tối đa $1$ tiến trình đi qua tại một thời điểm).

2. **Ứng dụng Semaphore trong giải quyết bài toán loại trừ tương hỗ (Mutual Exclusion):**
   - **Mục tiêu:** Đảm bảo tại mỗi thời điểm, có tối đa **một** tiến trình được phép thực thi bên trong đoạn găng (*Critical Section* — vùng mã truy cập tài nguyên dùng chung) để tránh điều kiện cạnh tranh (*Race Condition*).
   - **Giải pháp chuẩn:** Khởi tạo một semaphore nhị phân dùng chung `mutex = 1`. Cấu trúc mọi tiến trình $P_i$ ($i = 1, 2, \dots, n$) muốn vào đoạn găng như sau:

     ```c
     Semaphore mutex = 1; // Khởi tạo ban đầu bằng 1

     // Trong mỗi tiến trình P_i:
     do {
         wait(mutex);          // Giao thức vào đoạn găng (Entry section)
         /* ... Đoạn găng (Critical Section) ... */
         signal(mutex);        // Giao thức ra đoạn găng (Exit section)
         /* ... Phần còn lại (Remainder Section) ... */
     } while (TRUE);
     ```

   - **Giải thích hoạt động và kiểm tra $3$ yêu cầu đoạn găng:**
     - *Loại trừ tương hỗ (Mutual Exclusion):* Ban đầu `mutex = 1`. Tiến trình đầu tiên (giả sử $P_1$) gọi `wait(mutex)` làm `mutex` giảm xuống $0$ và được đi vào đoạn găng. Mọi tiến trình khác ($P_2, P_3, \dots$) gọi `wait(mutex)` sau đó làm `mutex` trở thành âm ($-1, -2, \dots$) và bị chuyển sang trạng thái chờ (`block`) đưa vào hàng đợi `mutex.list`. Chỉ khi $P_1$ rời đoạn găng và gọi `signal(mutex)` (tăng `mutex` lên $1$ hoặc đánh thức một tiến trình trong hàng đợi) thì đúng một tiến trình tiếp theo mới được phép vào đoạn găng.
     - *Tiến triển (Progress):* Nếu không có tiến trình nào đang ở trong đoạn găng thì `mutex = 1`, tiến trình đầu tiên muốn vào sẽ qua `wait(mutex)` ngay lập tức mà không bị cản trở bởi các tiến trình ở phần còn lại.
     - *Chờ đợi hữu hạn (Bounded Waiting):* Khi hàng đợi `mutex.list` được tổ chức theo thứ tự `FIFO`, mỗi tiến trình bị chặn chỉ phải chờ tối đa một số hữu hạn lượt rời đoạn găng của các tiến trình đến trước nó.

**b) Trạng thái ổn định, không ổn định trong thuật toán Banker và ví dụ**

1. **Khái niệm trạng thái ổn định và trạng thái không ổn định:**
   - Trong lý thuyết phòng tránh bế tắc (*Deadlock Avoidance*) của thuật toán Nhà băng (Banker's Algorithm — E. Dijkstra), **trạng thái ổn định** (còn gọi là **trạng thái an toàn — Safe State**) và **trạng thái không ổn định** (còn gọi là **trạng thái không an toàn — Unsafe State**) được định nghĩa như sau:
   - **Trạng thái ổn định / an toàn (Safe State):** Một trạng thái phân phối tài nguyên hiện thời của hệ thống được gọi là *ổn định (an toàn)* nếu tồn tại ít nhất một thứ tự thực hiện đầy đủ các tiến trình $\langle P_{i_1}, P_{i_2}, \dots, P_{i_n} \rangle$ (gọi là **chuỗi ổn định / chuỗi an toàn — Safe sequence**) sao cho với mọi tiến trình $P_{i_k}$ ($1 \le k \le n$), lượng tài nguyên mà $P_{i_k}$ còn có thể yêu cầu thêm tối đa ($\text{Need}[i_k] = \text{Max}[i_k] - \text{Allocation}[i_k]$) đều nhỏ hơn hoặc bằng tổng lượng tài nguyên hiện đang rỗi ($\text{Available}$) cộng với toàn bộ tài nguyên đang được các tiến trình đứng trước nó ($P_{i_1}, \dots, P_{i_{k-1}}$) nắm giữ:
     
     $$\text{Need}[i_k] \le \text{Available} + \sum_{j=1}^{k-1} \text{Allocation}[i_j], \quad \forall k = 1, 2, \dots, n.$$
     
     Khi ở trạng thái ổn định, hệ thống **đảm bảo không xảy ra bế tắc** vì luôn có kịch bản cấp phát để mọi tiến trình lần lượt hoàn thành và trả lại tài nguyên.
   - **Trạng thái không ổn định / không an toàn (Unsafe State):** Là trạng thái **không tồn tại bất kỳ chuỗi ổn định/an toàn nào** (tức là sau khi thử cấp phát cho một số tiến trình khả dĩ, phần tài nguyên thu hồi được vẫn không đủ đáp ứng nhu cầu tối đa `Need` của bất kỳ tiến trình nào còn lại).
   - **Mối liên hệ với bế tắc:** Mọi trạng thái bế tắc đều là trạng thái không ổn định, nhưng một trạng thái không ổn định **chưa chắc đã là bế tắc ngay lập tức**. Tuy nhiên, tại trạng thái không ổn định, hệ thống không còn khả năng kiểm soát và có thể rơi vào bế tắc nếu các tiến trình đồng loạt yêu cầu tới mức tối đa `Max` của chúng.

2. **Ví dụ trạng thái ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống gồm $4$ tiến trình $P_0, P_1, P_2, P_3$ chia sẻ $1$ loại tài nguyên $R$ có tổng số lượng $\text{Total} = 24$ đơn vị.
   - Bảng phân phối tài nguyên hiện thời (`Allocation`), nhu cầu tối đa (`Max`) và nhu cầu còn thiếu (`Need = Max - Allocation`) tại thời điểm xét như sau:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Nhu cầu tối đa) | `Need = Max - Allocation` (Còn cần thêm) |
| :--- | :---: | :---: | :---: |
| $P_0$ | $4$ | $10$ | $10 - 4 = 6$ |
| $P_1$ | $5$ | $8$ | $8 - 5 = 3$ |
| $P_2$ | $7$ | $16$ | $16 - 7 = 9$ |
| $P_3$ | $4$ | $20$ | $20 - 4 = 16$ |
| **Tổng cộng** | $\sum \text{Allocation} = 20$ | — | — |

   - **Tính tài nguyên rỗi (`Available`):**
     
     $$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = 24 - (4 + 5 + 7 + 4) = 24 - 20 = 4.$$
     
   - **Kiểm tra trạng thái ổn định bằng thuật toán an toàn (`Safe()`):**
     - Khởi tạo $\text{Work} = \text{Available} = 4$ và $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$.

| Bước | Tiến trình xét | Điều kiện $\text{Finish}[i] = \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ | Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$ | Cập nhật $\text{Finish}$ |
| :---: | :---: | :--- | :---: | :--- |
| $1$ | $P_1$ | $\text{Need}[1] = 3 \le 4$ (thỏa mãn) | $\text{Work} = 4 + 5 = 9$ | $[F, T, F, F]$ |
| $2$ | $P_0$ | $\text{Need}[0] = 6 \le 9$ (thỏa mãn) | $\text{Work} = 9 + 4 = 13$ | $[T, T, F, F]$ |
| $3$ | $P_2$ | $\text{Need}[2] = 9 \le 13$ (thỏa mãn) | $\text{Work} = 13 + 7 = 20$ | $[T, T, T, F]$ |
| $4$ | $P_3$ | $\text{Need}[3] = 16 \le 20$ (thỏa mãn) | $\text{Work} = 20 + 4 = 24$ | $[T, T, T, T]$ |

   - Vì tất cả các tiến trình đều có $\text{Finish}[i] = \text{TRUE}$ (và tổng tài nguyên thu hồi về đúng bằng $\text{Total} = 24$), tồn tại chuỗi ổn định (chuỗi an toàn) là $\langle P_1, P_0, P_2, P_3 \rangle$. Do đó, trạng thái trong ví dụ trên là **trạng thái ổn định (an toàn)**.

---

### Câu 3

#### 1. Đề bài
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo trang bằng phương án biến đổi trực tiếp.
- Tìm ví dụ truy xuất trang để 2 chiến lược loại bỏ trang FIFO và LFU loại bỏ cùng 1 trang bộ nhớ (được cấp 5 page frame).

#### 2. Kiến thức sử dụng
- **Phân trang, ánh xạ `<p, d>` và xử lý lỗi trang trong Bộ nhớ ảo:** Chương 3 — Mục 2.4 (*Chiến lược phân trang (Paging), Phân trang nhiều mức và Bộ đệm TLB*), Mục 3.1 (*Nguyên lý Bộ nhớ ảo và Quy trình xử lý lỗi trang (Page Fault)*); Bản đồ kiến thức: Mục 58 (*Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`*), Mục 61 (*Nguyên lý Bộ nhớ ảo, Demand Paging và Bit Valid–Invalid*), Mục 62 (*Quy trình 6 bước xử lý Lỗi trang (Page Fault) và công thức EAT*).
- **Các chiến lược thay thế trang (`FIFO` và `LFU`):** Chương 3 — Mục 3.2 (*Bốn (04) chiến lược thay thế trang (Page Replacement Algorithms)*); Bản đồ kiến thức: Mục 63 (*Nguyên tắc thay thế trang, Dirty Bit và Chuỗi tham chiếu chuẩn*), Mục 64 (*Chiến lược thay thế trang FIFO và Nghịch lý Bélády*), Mục 67 (*Các thuật toán đếm tần suất (LFU, MFU) & Tổng hợp so sánh*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý đầu kiểm tra cơ chế phần cứng + HĐH chuyển đổi địa chỉ ảo sang địa chỉ vật lý trong tổ chức phân trang bộ nhớ ảo theo phương án biến đổi trực tiếp (tra trực tiếp Bảng trang một mức qua thanh ghi cơ sở `PTBR`, không đi qua bộ đệm kết hợp `TLB` hoặc bảng trang nhiều mức). Ý sau yêu cầu tự thiết kế một test-case ($5$ khung trang) sao cho `FIFO` và `LFU` chọn cùng một trang nạn nhân.
- **Hướng tư duy:**
  - Ở ý (a): mô tả cấu trúc địa chỉ ảo $\langle p, d \rangle$, cấu trúc phần tử bảng trang (chứa số hiệu khung $f$, bit `Valid/Invalid`, bit bảo vệ, bit `Dirty/Reference`), các bước biến đổi của khối `MMU` khi `Valid = v` (trúng trang trong RAM) và quy trình $6$ bước xử lý **Lỗi trang (`Page Fault`)** khi `Valid = i` (trang đang nằm trên đĩa).
  - Ở ý (b): để kết quả chọn trang loại bỏ của `FIFO` và `LFU` hoàn toàn trùng khớp và **không phụ thuộc vào quy tắc phá hòa tần suất** (tie-breaker của `LFU`), ta thiết kế chuỗi truy cập $5$ trang ban đầu $(1, 2, 3, 4, 5)$, sau đó truy cập lại $4$ trang $(2, 3, 4, 5)$ để nâng tần suất của $2, 3, 4, 5$ lên $2$ lần trong khi trang đầu tiên là trang $1$ chỉ có tần suất $1$ lần; cuối cùng truy cập trang mới $6$. Lúc này `FIFO` loại trang vào sớm nhất là $1$, còn `LFU` loại trang có tần suất nhỏ nhất duy nhất là $1$.
- **Lỗi dễ mất điểm:** Quên xử lý nhánh `Invalid` (lỗi trang — Page Fault) khi nói về *bộ nhớ ảo theo trang*; hoặc chọn ví dụ `LFU` bị trùng tần suất ở nhiều trang dẫn tới phụ thuộc vào cách chọn ưu tiên phá hòa không nêu rõ.

#### 4. Lời giải chuẩn tự luận

**a) Quá trình biến đổi địa chỉ ảo trong tổ chức bộ nhớ ảo theo trang bằng phương án biến đổi trực tiếp**

1. **Tổ chức địa chỉ và Bảng trang:**
   - Không gian địa chỉ ảo (logic) của tiến trình có kích thước $2^m$ byte được chia thành các **trang ảo (Pages)** có kích thước bằng nhau là $2^n$ byte; bộ nhớ vật lý (RAM) được chia thành các **khung trang (Frames)** có cùng kích thước $2^n$ byte.
   - Địa chỉ ảo $m$-bit do CPU phát ra được tách thành hai phần $\langle p, d \rangle$:
     - **$p$** ($m - n$ bit cao): số hiệu trang ảo (*Page number*).
     - **$d$** ($n$ bit thấp): độ lệch địa chỉ bên trong trang (*Page offset*).
   - Mỗi tiến trình có một **Bảng trang (Page Table)** lưu trong RAM, địa chỉ bắt đầu của bảng trang được giữ trong thanh ghi **PTBR** (*Page-Table Base Register*) và độ dài bảng được giữ trong **PTLR** (*Page-Table Length Register*). Mỗi mục (*Page Table Entry — PTE*) thứ $p$ trong bảng trang lưu: số hiệu khung trang vật lý $f$, bit hợp lệ **Valid–Invalid (`v/i`)** (hay *Present/Absent bit*), cùng các bit trạng thái khác (`Dirty/Modify bit`, `Reference bit`, bit quyền truy cập `R/W/X`).

2. **Sơ đồ và quy trình biến đổi địa chỉ trực tiếp:**

```text
   Địa chỉ ảo (m bit)
  +---------+---------+
  |    p    |    d    |
  +----+----+----+----+
       |         |
       |         +-----------------------------------------+
       v                                                   |
  +---------+      Tra trực tiếp mục p:                    |
  |  PTBR   | ---> Bảng trang (Page Table) trong RAM       |
  +---------+      +----------------------------------+    |
                   | Mục p: [ bit v/i | số khung f ]  |    |
                   +---------+-------------+----------+    |
                             |             |               |
                Nếu bit = i  |             | Nếu bit = v   |
                (Page Fault) |             v               |
                             v       +-----+-----+---------+
                   Bẫy vào nhân HĐH  |     f     |    d    |
                   nạp trang từ đĩa  +-----------+---------+
                   (Quy trình 6 bước)   Địa chỉ vật lý
```

   Các bước thực hiện cụ thể khi CPU phát sinh địa chỉ ảo $\langle p, d \rangle$:
   - **Bước 1 (Kiểm tra giới hạn và tra trực tiếp Bảng trang):** Khối phần cứng quản lý bộ nhớ **MMU** kiểm tra $p < \text{PTLR}$ (nếu vượt quá giới hạn thì phát sinh lỗi truy cập bộ nhớ bất hợp pháp). Tiếp đó, MMU cộng trực tiếp địa chỉ cơ sở trong thanh ghi `PTBR` với độ dời của mục thứ $p$ ($p \times \text{kích\_thước\_PTE}$) để đọc phần tử thứ $p$ trong Bảng trang ở RAM.
   - **Bước 2 (Kiểm tra bit Valid–Invalid `v/i`):**
     - **Trường hợp 1 (`v` — Valid, trang đã nằm trong RAM):**
       - MMU lấy số hiệu khung trang vật lý $f$ lưu tại mục $p$ của Bảng trang.
       - Ghép $f$ làm phần bit cao với độ lệch $d$ (giữ nguyên $n$ bit thấp) để tạo thành địa chỉ vật lý:
         
         $$\text{Địa chỉ vật lý} = f \times 2^n + d.$$
         
       - Phần cứng truy nhập ô nhớ RAM tại địa chỉ vật lý vừa tính được (đồng thời cập nhật `Reference bit = 1`, và đặt `Dirty bit = 1` nếu đây là thao tác ghi).
     - **Trường hợp 2 (`i` — Invalid, trang chưa nạp vào RAM):**
       - Nếu $p$ không thuộc không gian địa chỉ hợp lệ của tiến trình, HĐH hủy tiến trình (lỗi truy cập bộ nhớ).
       - Nếu $p$ hợp lệ nhưng trang đang nằm trên bộ nhớ phụ (đĩa), phần cứng phát sinh ngắt **Lỗi trang (Page Fault)** và HĐH thực hiện quy trình $6$ bước xử lý:
         1. Bẫy vào nhân Hệ điều hành, lưu trạng thái CPU và các thanh ghi của tiến trình vào `PCB`.
         2. Kiểm tra tính hợp lệ của tham chiếu trang và xác định vị trí trang $p$ trên đĩa (vùng hoán đổi *swap*).
         3. Tìm một khung trang vật lý trống $f$ trong RAM; nếu không còn khung trống, chạy thuật toán thay thế trang (FIFO, LRU, LFU...) để chọn một khung trang hy sinh (*victim frame*) và ghi nội dung khung đó ra đĩa nếu `Dirty bit = 1`.
         4. Khởi phát lệnh đọc đĩa để nạp trang $p$ từ đĩa vào khung trang $f$ (trong khi chờ I/O, tiến trình tạm chuyển sang trạng thái chờ).
         5. Sau khi nạp xong, cập nhật Bảng trang tại mục $p$: ghi số khung $f$, đặt bit `Valid = v` (và xóa `Valid = i` ở mục của trang vừa bị đẩy ra nếu có thay thế).
         6. Khôi phục trạng thái tiến trình và thực hiện lại chỉ thị vừa gây lỗi trang; lúc này MMU tra lại mục $p$ thấy bit `v` và chuyển đổi trực tiếp sang địa chỉ vật lý $\langle f, d \rangle$ như Trường hợp 1.

**b) Ví dụ chuỗi truy xuất trang để `FIFO` và `LFU` loại bỏ cùng một trang ($5$ khung trang)**

- **Quy ước thuật toán:** Hệ thống cấp cho tiến trình $5$ khung trang vật lý (`F1` đến `F5`), ban đầu đều trống.
  - **FIFO:** Khi cần thay thế, chọn trang đã được nạp vào bộ nhớ lâu nhất (đứng đầu hàng đợi vào trước–ra trước).
  - **LFU:** Duy trì bộ đếm tần suất truy cập cho mỗi trang đang nằm trong bộ nhớ (mỗi lần truy cập thành công hoặc nạp mới thì bộ đếm của trang đó tăng thêm $1$); khi cần thay thế, chọn trang có tần suất truy cập nhỏ nhất.
- **Chọn chuỗi truy xuất trang gồm $10$ lần tham chiếu:**

  $$1,\ 2,\ 3,\ 4,\ 5,\ 2,\ 3,\ 4,\ 5,\ 6$$

1. **Mô phỏng thuật toán `FIFO` trên $5$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | `F5` | Hàng đợi `FIFO` (cũ $\to$ mới) | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | $1$ | $1$ | — | — | — | — | $[1]$ | **Lỗi trang** (nạp $1$) |
| $2$ | $2$ | $1$ | $2$ | — | — | — | $[1, 2]$ | **Lỗi trang** (nạp $2$) |
| $3$ | $3$ | $1$ | $2$ | $3$ | — | — | $[1, 2, 3]$ | **Lỗi trang** (nạp $3$) |
| $4$ | $4$ | $1$ | $2$ | $3$ | $4$ | — | $[1, 2, 3, 4]$ | **Lỗi trang** (nạp $4$) |
| $5$ | $5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $[1, 2, 3, 4, 5]$ | **Lỗi trang** (nạp $5$) |
| $6$ | $2$ | $1$ | $2$ | $3$ | $4$ | $5$ | $[1, 2, 3, 4, 5]$ | Trúng trang (*Hit*) |
| $7$ | $3$ | $1$ | $2$ | $3$ | $4$ | $5$ | $[1, 2, 3, 4, 5]$ | Trúng trang (*Hit*) |
| $8$ | $4$ | $1$ | $2$ | $3$ | $4$ | $5$ | $[1, 2, 3, 4, 5]$ | Trúng trang (*Hit*) |
| $9$ | $5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $[1, 2, 3, 4, 5]$ | Trúng trang (*Hit*) |
| $10$ | $6$ | **$6$** | $2$ | $3$ | $4$ | $5$ | $[2, 3, 4, 5, 6]$ | **Lỗi trang** — **Loại trang $1$** (vào lâu nhất), nạp $6$ |

   - Kết quả `FIFO`: Xảy ra $6$ lỗi trang; tại lần thay thế ở bước $10$, trang bị loại bỏ là **trang $1$**.

2. **Mô phỏng thuật toán `LFU` trên $5$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | `F5` | Tần suất các trang trong RAM | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | $1$ | $1$ | — | — | — | — | $1:1$ | **Lỗi trang** (nạp $1$) |
| $2$ | $2$ | $1$ | $2$ | — | — | — | $1:1,\ 2:1$ | **Lỗi trang** (nạp $2$) |
| $3$ | $3$ | $1$ | $2$ | $3$ | — | — | $1:1,\ 2:1,\ 3:1$ | **Lỗi trang** (nạp $3$) |
| $4$ | $4$ | $1$ | $2$ | $3$ | $4$ | — | $1:1,\ 2:1,\ 3:1,\ 4:1$ | **Lỗi trang** (nạp $4$) |
| $5$ | $5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $1:1,\ 2:1,\ 3:1,\ 4:1,\ 5:1$ | **Lỗi trang** (nạp $5$) |
| $6$ | $2$ | $1$ | $2$ | $3$ | $4$ | $5$ | $1:1,\ 2:2,\ 3:1,\ 4:1,\ 5:1$ | Trúng trang (*Hit*) |
| $7$ | $3$ | $1$ | $2$ | $3$ | $4$ | $5$ | $1:1,\ 2:2,\ 3:2,\ 4:1,\ 5:1$ | Trúng trang (*Hit*) |
| $8$ | $4$ | $1$ | $2$ | $3$ | $4$ | $5$ | $1:1,\ 2:2,\ 3:2,\ 4:2,\ 5:1$ | Trúng trang (*Hit*) |
| $9$ | $5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $1:1,\ 2:2,\ 3:2,\ 4:2,\ 5:2$ | Trúng trang (*Hit*) |
| $10$ | $6$ | **$6$** | $2$ | $3$ | $4$ | $5$ | $2:2,\ 3:2,\ 4:2,\ 5:2,\ 6:1$ | **Lỗi trang** — **Loại trang $1$** ($\min = 1$), nạp $6$ |

   - Tại bước $10$, các trang trong bộ nhớ có tần suất lần lượt là: trang $1$ ($1$ lần), các trang $2, 3, 4, 5$ (đều $2$ lần). Trang $1$ là trang **duy nhất** có tần suất nhỏ nhất nên `LFU` chắc chắn chọn loại bỏ **trang $1$** (không phụ thuộc vào quy tắc xử lý hòa tần suất).

- **Kết luận:** Với chuỗi truy xuất $1, 2, 3, 4, 5, 2, 3, 4, 5, 6$ trên $5$ khung trang, cả hai chiến lược `FIFO` và `LFU` đều loại bỏ cùng một trang bộ nhớ là **trang $1$** (cùng chịu $6$ lỗi trang).

---

### Câu 4

#### 1. Đề bài
- Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch.
- Ví dụ hệ thống file dùng ánh xạ block (kích thước block $8\text{ kbyte}$) khi:
  - Tạo file `doc1.txt` kích thước `15k byte`.
  - Xóa file `abc.exe`.
  - Ghi thêm vào file `doc1.txt` `8 kbyte` nữa.

  Cho trạng thái $12$ block đĩa ban đầu:

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` | `(1)` `Abc.exe (2)` | `(2)` `Abc.exe (0)` | `(3)` |
| `(4)` `Abc.exe (1)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

#### 2. Kiến thức sử dụng
- **Điều phối CPU (Thời gian lượng tử và Mức ưu tiên):** Chương 2 — Mục 3.1 (*Chu kỳ CPU – I/O và Điều phối có trưng dụng vs Không trưng dụng*), Mục 3.3 (*Sáu (06) thuật toán điều phối CPU kinh điển*); Bản đồ kiến thức: Mục 28 (*Chu kỳ CPU–I/O & Điều phối Có trưng dụng vs Không trưng dụng*), Mục 32 (*Điều phối theo Độ ưu tiên, Nạn đói (Starvation) & Aging*), Mục 33 (*Điều phối Quay vòng (Round Robin — RR)*), Mục 34 (*Hàng đợi đa mức (MLQ) & Hàng đợi đa mức có phản hồi (MLFQ)*).
- **Cài đặt hệ thống File và Ánh xạ khối (Block Allocation):** Chương 4 — Mục 2.1 (*Cài đặt thư mục và Ba (03) phương pháp phân phối vùng lưu trữ*: Phân phối liên kết, Bảng FAT, Phân phối chỉ mục), Mục 2.2 (*Quản lý vùng lưu trữ tự do*), Mục 4.2 (*Bảng FAT*); Bản đồ kiến thức: Mục 72 (*Ba phương pháp phân phối vùng lưu trữ (Bảng T35)*), Mục 74 (*Quản lý vùng lưu trữ tự do (4 phương pháp)*), Mục 82 (*Bảng FAT, Đánh số Cluster từ #2 & Mã trạng thái Cluster*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) hỏi về hai tham số then chốt trong điều phối CPU (Round Robin, Priority Scheduling, MLQ/MLFQ); ý (b) cho trạng thái cấp phát rời rạc trên $12$ block đĩa (`Abc.exe` đang chiếm không liên tục các block `(2) -> (4) -> (1)`) và yêu cầu mô phỏng từng thao tác file qua các trạng thái.
- **Hướng tư duy:**
  - Ở ý (a): phân tích định nghĩa, cơ chế hoạt động, ưu–nhược điểm và tác động của việc chọn kích thước *thời gian lượng tử* ($\tau$ quá lớn hoặc quá nhỏ) cũng như phân loại *mức ưu tiên* (tĩnh/động, nội tại/ngoại tại, hiện tượng nạn đói và cách khắc phục bằng lão hóa *Aging*).
  - Ở ý (b): quan sát thấy `Abc.exe (0)` ở block `(2)`, `Abc.exe (1)` ở block `(4)`, `Abc.exe (2)` ở block `(1)` — chứng tỏ hệ thống cấp phát không liên tục bằng bảng ánh xạ block (tương ứng mỗi file lưu danh sách ánh xạ block logic $\to$ block vật lý). Quy ước rõ chiến lược chọn block trống: lấy các block trống có chỉ số nhỏ nhất còn lại (`First-free` theo thứ tự tăng dần từ `(0)` đến `(11)`). Tính chính xác số block cho `15 kbyte` ($\lceil 15/8 \rceil = 2$ block, còn dư $1\text{ kbyte}$ ở block thứ hai), thu hồi đúng $3$ block của `abc.exe`, rồi tính tổng dung lượng sau khi ghi thêm $8\text{ kbyte}$ ($15 + 8 = 23\text{ kbyte} \Rightarrow \lceil 23/8 \rceil = 3$ block, tức cần cấp thêm đúng $1$ block mới).
- **Lỗi dễ mất điểm:** Quên phân tích trường hợp $\tau$ quá lớn/quá nhỏ và vấn đề *nạn đói (Starvation)* ở ý (a); hoặc khi ghi thêm `8 kbyte` vào `doc1.txt` lại cấp nhầm thành $2$ block mới hoặc xóa nhầm block đang chứa `doc1.txt`.

#### 4. Lời giải chuẩn tự luận

**a) Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch CPU**

1. **Yếu tố thời gian lượng tử (Time Quantum / Time Slice, ký hiệu $\tau$ hoặc $q$):**
   - **Khái niệm:** Là khoảng thời gian tối đa liên tục mà một tiến trình được cấp quyền sử dụng CPU trong mỗi lượt điều phối, đặc trưng cho các thuật toán điều phối **có trưng dụng theo lát cắt thời gian** như **Quay vòng (Round Robin — RR)** và **Hàng đợi đa mức có phản hồi (MLFQ)**.
   - **Cơ chế hoạt động:** Khi tiến trình bắt đầu nhận CPU, bộ định thời (*Timer*) được đặt giá trị $\tau$. Nếu tiến trình kết thúc chu kỳ CPU (*CPU burst*) hoặc tự nhường CPU (ví dụ yêu cầu I/O) trước khi hết $\tau$, bộ điều phối lập tức cấp CPU cho tiến trình kế tiếp. Ngược lại, nếu hết $\tau$ mà tiến trình vẫn chưa xong, bộ định thời phát ngắt, hệ điều hành tạm dừng tiến trình đó (chuyển từ `Running` về cuối hàng đợi `Ready`) và chuyển ngữ cảnh cho tiến trình khác.
   - **Ảnh hưởng của giá trị $\tau$ tới hiệu năng lập lịch:**
     - **Nếu $\tau$ quá lớn:** Hầu hết tiến trình hoàn tất chu kỳ CPU trước khi hết lượng tử, thuật toán `RR` suy biến thành `FCFS` (đến trước phục vụ trước), làm giảm tính đáp ứng tương tác và tăng thời gian chờ của các tiến trình ngắn.
     - **Nếu $\tau$ quá nhỏ:** Số lần ngắt định thời và **chuyển ngữ cảnh (Context Switch)** tăng vọt; chi phí chuyển ngữ cảnh chiếm tỉ lệ lớn trong tổng thời gian CPU, làm giảm hiệu suất sử dụng CPU (*CPU utilization*) và kéo dài thời gian hoàn thành chung.
     - **Nguyên tắc lựa chọn thực tế:** $\tau$ thường chọn trong khoảng $10\text{ ms}$ – $100\text{ ms}$, đảm bảo $\tau$ lớn hơn nhiều so với thời gian chuyển ngữ cảnh và khoảng $80\%$ các chu kỳ CPU của tiến trình hoàn thành trọn vẹn trong một lượng tử $\tau$.

2. **Yếu tố mức ưu tiên của tiến trình (Process Priority):**
   - **Khái niệm:** Là một giá trị số nguyên lưu trong `PCB` biểu thị mức độ khẩn cấp hoặc tầm quan trọng của tiến trình. Trong **điều phối theo độ ưu tiên (Priority Scheduling)**, CPU luôn được cấp cho tiến trình đang ở trạng thái `Ready` có mức ưu tiên cao nhất (nếu cùng mức ưu tiên thì xét theo `FCFS` hoặc `RR`). Quy ước số ưu tiên tùy thuộc hệ điều hành (ví dụ: số nhỏ là ưu tiên cao như giá trị *nice* trên UNIX/Linux, hoặc số lớn là ưu tiên cao như Windows).
   - **Các hình thức xác định và cập nhật mức ưu tiên:**
     - **Theo nguồn gốc:**
       - *Ưu tiên nội tại:* Tính từ các đại lượng đo được bên trong hệ thống (giới hạn thời gian, dung lượng bộ nhớ yêu cầu, số tệp đang mở, tỉ lệ thời gian I/O trên CPU — tiến trình thiên về I/O thường được ưu tiên cao để giữ thiết bị ngoại vi bận).
       - *Ưu tiên ngoại tại:* Do người dùng hoặc quản trị hệ thống thiết lập dựa trên tính chất nghiệp vụ, mức phí tài nguyên hoặc chính sách tổ chức.
     - **Theo tính biến thiên:**
       - *Ưu tiên tĩnh:* Không thay đổi trong suốt vòng đời tiến trình (dễ cài đặt nhưng có nhược điểm nghiêm trọng là gây ra **nạn đói — Starvation**, khi các tiến trình ưu tiên thấp bị hàng loạt tiến trình ưu tiên cao chen ngang vô thời hạn).
       - *Ưu tiên động:* Hệ điều hành tự động điều chỉnh trong lúc chạy; điển hình là cơ chế **lão hóa (Aging)** — tăng dần mức ưu tiên của những tiến trình phải chờ lâu trong hàng đợi `Ready` để đảm bảo mọi tiến trình đều có cơ hội chạy, triệt tiêu nạn đói; hoặc hạ dần mức ưu tiên khi tiến trình tiêu thụ hết lượng tử CPU (trong `MLFQ`).
   - **Chế độ thực thi:** Điều phối theo mức ưu tiên có thể là **không trưng dụng** (tiến trình ưu tiên cao mới đến phải chờ tiến trình hiện tại xong CPU burst) hoặc **có trưng dụng** (trưng dụng ngay CPU nếu tiến trình mới vào `Ready` có độ ưu tiên cao hơn tiến trình đang `Running`).

**b) Ví dụ hệ thống file dùng ánh xạ block (kích thước $1\text{ block} = 8\text{ kbyte}$)**

1. **Phân tích trạng thái ban đầu ($t_0$):**
   - Đĩa gồm $12$ block đánh số từ `(0)` đến `(11)`, kích thước mỗi block là $8\text{ kbyte}$.
   - File `abc.exe` có $3$ block logic (đánh số từ $0$ đến $2$) đang được ánh xạ không liên tiếp lên các block vật lý: `0 -> (2)`, `1 -> (4)`, `2 -> (1)`.
   - Các block còn trống ban đầu ($9$ block): `(0), (3), (5), (6), (7), (8), (9), (10), (11)`.
   - **Quy ước cấp phát block trống:** Khi cần cấp phát thêm block cho một file, hệ thống lấy các block trống theo thứ tự chỉ số nhỏ nhất hiện có (từ `(0)` đến `(11)`).

2. **Bước 1: Tạo file `doc1.txt` kích thước $15\text{ kbyte}$**
   - Số block cần cấp phát cho `doc1.txt` là:
     
     $$\left\lceil \frac{15}{8} \right\rceil = 2\text{ block}$$
     
     (trong đó block logic `doc1.txt (0)` chứa trọn $8\text{ kbyte}$ đầu, block logic `doc1.txt (1)` chứa $7\text{ kbyte}$ tiếp theo và còn dư $1\text{ kbyte}$ trống ở cuối block).
   - Chọn $2$ block trống đầu tiên có chỉ số nhỏ nhất là `(0)` và `(3)`:
     - Ánh xạ `doc1.txt (0)` $\to$ block vật lý `(0)`.
     - Ánh xạ `doc1.txt (1)` $\to$ block vật lý `(3)`.
   - Các block trống còn lại: `(5), (6), (7), (8), (9), (10), (11)`.
   - **Trạng thái $12$ block đĩa sau Bước 1:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` `Abc.exe (2)` | `(2)` `Abc.exe (0)` | `(3)` `doc1.txt (1)` |
| `(4)` `Abc.exe (1)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

3. **Bước 2: Xóa file `abc.exe`**
   - Hệ điều hành tra bảng ánh xạ (hoặc bảng thư mục/FAT) của `abc.exe`, giải phóng $3$ block `(2)`, `(4)`, `(1)` về trạng thái trống và xóa mục quản lý của `abc.exe`.
   - Lúc này chỉ còn `doc1.txt` chiếm các block `(0)` và `(3)`.
   - Các block trống hiện tại ($10$ block): `(1), (2), (4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Trạng thái $12$ block đĩa sau Bước 2:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` | `(2)` | `(3)` `doc1.txt (1)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

4. **Bước 3: Ghi thêm vào file `doc1.txt` $8\text{ kbyte}$ nữa**
   - Trước khi ghi thêm, `doc1.txt` đang có kích thước $15\text{ kbyte}$ (chiếm $2$ block `(0)` và `(3)`, trong đó block cuối `(3)` mới dùng $7\text{ kbyte}$, còn dư $1\text{ kbyte}$).
   - Sau khi ghi thêm $8\text{ kbyte}$, tổng kích thước mới của `doc1.txt` là $15 + 8 = 23\text{ kbyte}$.
   - Tổng số block `doc1.txt` cần dùng là:
     
     $$\left\lceil \frac{23}{8} \right\rceil = 3\text{ block}$$
     
     (cụ thể: $1\text{ kbyte}$ đầu của phần ghi thêm lấp đầy phần dư còn lại của block `doc1.txt (1)` tại `(3)`, và $7\text{ kbyte}$ còn lại cần cấp thêm đúng $3 - 2 = 1\text{ block}$ mới là `doc1.txt (2)`).
   - Chọn block trống có chỉ số nhỏ nhất hiện tại là block `(1)` để gán cho `doc1.txt (2)`.
   - Các block trống còn lại ($9$ block): `(2), (4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Trạng thái $12$ block đĩa sau Bước 3:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` `doc1.txt (2)` | `(2)` | `(3)` `doc1.txt (1)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

   - **Bảng ánh xạ block cuối cùng của `doc1.txt`:** `0 -> (0)`, `1 -> (3)`, `2 -> (1)` (tổng dung lượng $23\text{ kbyte}$, phân mảnh nội ở block cuối là $24 - 23 = 1\text{ kbyte}$).

---

### Câu 5

#### 1. Đề bài
- Khái niệm phần mềm tự do. Ưu điểm của phần mềm tự do.
- Cú pháp lệnh trong Linux/UNIX, cho ví dụ.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng về Phần mềm tự do (Free Software / GNU GPL) và Hệ điều hành Linux/UNIX** (theo quy chuẩn bổ trợ ngoài giáo trình C1–C5 của môn Hệ điều hành `MI3370`):
  - Định nghĩa **Phần mềm tự do** theo Tổ chức Phần mềm Tự do (*Free Software Foundation — FSF*) với $4$ quyền tự do cốt lõi và nguyên tắc **Copyleft** của giấy phép **GNU GPL**.
  - **Cú pháp dòng lệnh chuẩn trong Shell Linux/UNIX:** cấu trúc `tên_lệnh [tùy_chọn] [đối_số]` và vai trò của từng thành phần khi trình thông dịch lệnh (*Command Interpreter / Shell*, xem thêm Chương 1 — Mục 3.3) phân tích và thực thi lệnh.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu kiến thức thực hành/mở rộng quen thuộc trong các đề thi Hệ điều hành HUST về triết lý phần mềm tự do và thao tác dòng lệnh trên Linux/UNIX.
- **Hướng tư duy:**
  - Ở ý (a): nhấn mạnh đúng bản chất **"tự do" (*free as in free speech*) không đồng nghĩa với "miễn phí" (*free beer*)**, liệt kê đầy đủ **$4$ quyền tự do cơ bản (từ Tự do 0 đến Tự do 3)** cùng điều kiện tiếp cận mã nguồn và cơ chế Copyleft (vẫn cho phép bán thương mại miễn đảm bảo $4$ quyền tự do và cung cấp mã nguồn đi kèm); sau đó nêu rõ các ưu điểm thực tiễn về bảo mật, tùy biến, chi phí, tính bền vững và chia sẻ tri thức.
  - Ở ý (b): viết chính xác khuôn mẫu cú pháp chung của lệnh Shell trong Linux/UNIX, giải thích rõ quy ước ký hiệu ngoặc vuông `[...]`, phân biệt tùy chọn ngắn (`-`) và tùy chọn dài (`--`), phân biệt chữ hoa/thường, và đưa ra $3$–$4$ ví dụ thực tế kèm giải thích từng thành phần (tên lệnh, tùy chọn, đối số).
- **Lỗi dễ mất điểm:** Nhầm lẫn "phần mềm tự do" chỉ đơn thuần là "phần mềm miễn phí (freeware)" hoặc cấm bán thương mại; hoặc nêu ví dụ lệnh Linux nhưng không chỉ ra đâu là tên lệnh, đâu là tùy chọn, đâu là đối số.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm và ưu điểm của Phần mềm tự do**

1. **Khái niệm Phần mềm tự do (Free Software):**
   - **Phần mềm tự do** là phần mềm tôn trọng quyền tự do của người sử dụng và cộng đồng. Ở đây khái niệm "tự do" (*free as in free speech*) chỉ **quyền được kiểm soát chương trình**, chứ không đồng nghĩa với "miễn phí giá bán" (*free as in free beer* — phần mềm tự do vẫn có thể được phân phối hoặc bán thương mại).
   - Theo định nghĩa của Tổ chức Phần mềm Tự do (*Free Software Foundation — FSF*), một phần mềm được gọi là phần mềm tự do khi người dùng được đảm bảo đầy đủ **4 quyền tự do cơ bản (The Four Essential Freedoms)**:
     - **Tự do 0:** Quyền tự do **chạy** chương trình theo ý muốn, phục vụ bất kỳ mục đích nào.
     - **Tự do 1:** Quyền tự do **nghiên cứu** cách chương trình hoạt động và **sửa đổi** nó cho phù hợp với nhu cầu của bản thân (điều kiện tiên quyết là người dùng phải được **tiếp cận mã nguồn**).
     - **Tự do 2:** Quyền tự do **phân phối lại các bản sao** (miễn phí hoặc có thu phí) để giúp đỡ người khác.
     - **Tự do 3:** Quyền tự do **cải tiến chương trình và phát hành các bản sửa đổi** ra cộng đồng để toàn xã hội cùng hưởng lợi (điều kiện tiên quyết là được tiếp cận mã nguồn).
   - **Giấy phép tiêu biểu (GNU GPL và nguyên tắc Copyleft):** Phần lớn phần mềm tự do (như nhân Linux, trình biên dịch GCC) được phát hành dưới giấy phép **GNU GPL** áp dụng nguyên tắc **Copyleft**: người dùng có quyền sử dụng, sửa đổi và bán thương mại bản sao hoặc dịch vụ đi kèm, nhưng bắt buộc phải cung cấp đầy đủ mã nguồn và giữ nguyên các quyền tự do theo đúng giấy phép GPL cho mọi người nhận sản phẩm phái sinh.

2. **Ưu điểm của Phần mềm tự do:**
   - **Tính minh bạch và độ bảo mật cao:** Vì mã nguồn được công khai, hàng nghìn lập trình viên và chuyên gia bảo mật trên thế giới có thể cùng kiểm tra, phát hiện sớm lỗ hổng, vá lỗi nhanh và ngăn chặn việc cài cắm mã độc hoặc cửa hậu (*backdoor*) giấu kín.
   - **Khả năng tùy biến linh hoạt và không phụ thuộc nhà cung cấp (*No vendor lock-in*):** Người dùng và doanh nghiệp có thể trực tiếp chỉnh sửa mã nguồn để tối ưu hiệu năng cho phần cứng đặc thù hoặc tích hợp vào quy trình nghiệp vụ riêng mà không phải chờ đợi nhà sản xuất.
   - **Tiết kiệm chi phí bản quyền và bền vững lâu dài:** Giảm đáng kể chi phí mua giấy phép phần mềm độc quyền khi triển khai ở quy mô lớn (trường học, cơ quan nhà nước, trung tâm dữ liệu). Ngay cả khi tác giả ban đầu ngừng phát triển, cộng đồng vẫn có thể tiếp tục duy trì và nâng cấp phần mềm.
   - **Thúc đẩy học tập, nghiên cứu và sáng tạo cộng đồng:** Sinh viên, nhà nghiên cứu có thể đọc trực tiếp mã nguồn của các hệ thống lớn (như nhân Linux) để học hỏi kỹ thuật lập trình hệ thống, kế thừa và phát triển công nghệ mới nhanh hơn thay vì phải xây dựng lại từ đầu.
   - **Tuân thủ chuẩn mở và khả năng tương thích tốt:** Phần mềm tự do thường sử dụng các định dạng tệp và giao thức chuẩn mở, giúp dễ dàng trao đổi dữ liệu và liên kết giữa nhiều nền tảng khác nhau.

**b) Cú pháp lệnh trong Linux/UNIX và ví dụ minh họa**

1. **Cú pháp tổng quát của lệnh trong Shell Linux/UNIX:**

```text
tên_lệnh [tùy_chọn] [đối_số]
```

   Trong đó (các thành phần đặt trong `[...]` là không bắt buộc tùy theo từng lệnh, các thành phần cách nhau bởi ít nhất một khoảng trắng, và Shell Linux/UNIX **phân biệt chữ hoa – chữ thường**):
   - **`tên_lệnh` (`command`):** Tên tệp chương trình thực thi (như `ls`, `cp`, `chmod`, `grep`) hoặc lệnh nội trú (*built-in*) của Shell (như `cd`, `pwd`, `echo`). Đây là thành phần bắt buộc đứng đầu dòng lệnh.
   - **`[tùy_chọn]` (`options` / `flags`):** Dùng để bật/tắt hoặc điều chỉnh hành vi thực thi mặc định của lệnh.
     - *Tùy chọn ngắn:* bắt đầu bằng một dấu gạch ngang `-` theo sau bởi một ký tự (ví dụ `-l`, `-a`, `-r`), có thể viết gộp nhiều tùy chọn ngắn không có tham số đi kèm (ví dụ `-la` tương đương `-l -a`).
     - *Tùy chọn dài:* bắt đầu bằng hai dấu gạch ngang `--` theo sau bởi từ khóa đầy đủ dễ đọc (ví dụ `--all`, `--recursive`, `--help`).
   - **`[đối_số]` (`arguments`):** Là dữ liệu hoặc đối tượng đầu vào để lệnh tác động lên (tên tệp, đường dẫn thư mục, chuỗi cần tìm, mã quyền, tên tài khoản người dùng...). Một lệnh có thể nhận $0$, $1$ hoặc nhiều đối số.

   *(Lưu ý mở rộng: nhiều lệnh có thể kết hợp với nhau trên một dòng bằng toán tử ống dẫn `|` để truyền đầu ra của lệnh trước làm đầu vào cho lệnh sau, hoặc dùng toán tử chuyển hướng `>`, `>>`, `<`).*

2. **Ví dụ minh họa cụ thể:**
   - **Ví dụ 1:** `ls -la /etc`
     - `ls`: tên lệnh liệt kê nội dung thư mục.
     - `-la` (gộp từ `-l` và `-a`): tùy chọn ngắn yêu cầu hiển thị chi tiết dạng danh sách dài (`-l`: gồm loại tệp, chuỗi quyền truy cập như `-rwxrw-r-x`, chủ sở hữu, kích thước, thời gian sửa) và hiển thị cả các tệp ẩn bắt đầu bằng dấu chấm (`.`).
     - `/etc`: đối số là đường dẫn thư mục cần liệt kê.
   - **Ví dụ 2:** `cp -r /home/sv/baitap /home/sv/backup`
     - `cp`: tên lệnh sao chép tệp hoặc thư mục.
     - `-r` (hoặc `--recursive`): tùy chọn sao chép đệ quy toàn bộ thư mục con và các tệp bên trong.
     - `/home/sv/baitap` và `/home/sv/backup`: hai đối số tương ứng với đường dẫn nguồn và đường dẫn đích.
   - **Ví dụ 3:** `chmod 755 run.sh`
     - `chmod`: tên lệnh thay đổi quyền truy cập tệp/thư mục.
     - `755`: đối số chỉ định chế độ quyền theo hệ bát phân (`7 = 111₂ = rwx` cho chủ sở hữu, `5 = 101₂ = r-x` cho nhóm và người dùng khác).
     - `run.sh`: đối số tên tệp được phân quyền.
   - **Ví dụ 4:** `grep -i "error" /var/log/syslog`
     - `grep`: tên lệnh tìm kiếm chuỗi ký tự theo mẫu trong nội dung tệp.
     - `-i`: tùy chọn bỏ qua sự khác biệt giữa chữ hoa và chữ thường khi tìm kiếm.
     - `"error"` và `/var/log/syslog`: hai đối số tương ứng với chuỗi mẫu cần tìm và đường dẫn tệp cần tìm.
