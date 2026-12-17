# Đáp Án Chi Tiết — Kỳ 20191 (HTTTQL K64 — Đề 1 & Đề 2) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20191_K64_HTTTQL.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20191 (HTTTQL K64)

### Câu 1

#### 1. Đề bài
- Trình bày thao tác tạm dừng và kích hoạt.
- Khái niệm hạt nhân HĐH.

#### 2. Kiến thức sử dụng
- **Trạng thái tiến trình mở rộng, thao tác tạm dừng và kích hoạt (Điều phối trung hạn — Swapping):** Chương 2 — Mục 1.1 (*Khái niệm, không gian địa chỉ, trạng thái và PCB*), Mục 1.2 (*Điều phối tiến trình và Chuyển ngữ cảnh*); Bản đồ kiến thức: Mục 19 (*Tiến trình, Không gian nhớ & 5 Trạng thái*), Mục 21 (*Hàng đợi điều phối, 3 Cấp điều phối & Chuyển ngữ cảnh*).
- **Hạt nhân Hệ điều hành (Kernel) và mô hình cấu trúc:** Chương 1 — Mục 1.2 (*Khái niệm, vị trí và mục tiêu của Hệ điều hành*), Mục 6.2 (*Các dịch vụ của Hệ điều hành và Lời gọi hệ thống*), Mục 6.3 (*Các mô hình cấu trúc Hệ điều hành*); Bản đồ kiến thức: Mục 2 (*Vị trí và Mục tiêu của Hệ điều hành*), Mục 16 (*Dịch vụ HĐH và Cơ chế chuyển chế độ User/Kernel*), Mục 17 (*4 Mô hình cấu trúc Hệ điều hành*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết nền tảng Chương 1 và Chương 2 về điều khiển vòng đời tiến trình (mở rộng sang trạng thái *Suspended* khi tráo đổi ra đĩa hoặc đình chỉ theo yêu cầu) và kiến trúc cốt lõi của hạt nhân hệ điều hành.
- **Hướng tư duy:**
  - Với ý đầu (**thao tác tạm dừng và kích hoạt**): nêu rõ khái niệm, các nguyên nhân dẫn tới thao tác tạm dừng (`Suspend`) — gồm thiếu bộ nhớ chính do bộ điều phối trung hạn thực hiện tráo đổi (*Swapping*), yêu cầu gỡ lỗi, hoặc tạm đình chỉ từ tiến trình cha/người dùng — cùng sự chuyển dịch trạng thái tương ứng (`Ready -> Ready-Suspended`, `Blocked -> Blocked-Suspended`, `Running -> Ready-Suspended`) và quy trình thực hiện trên `PCB` + bộ nhớ; sau đó trình bày cơ chế ngược lại là thao tác kích hoạt (`Activate` / `Resume`) đưa tiến trình quay về bộ nhớ chính (`Ready-Suspended -> Ready`, `Blocked-Suspended -> Blocked`).
  - Với ý sau (**khái niệm hạt nhân HĐH**): làm rõ bản chất là phần mềm lõi thường trú liên tục trong RAM, chạy ở chế độ đặc quyền (*Kernel mode*), liệt kê đầy đủ các chức năng trọng tâm và phân biệt ngắn gọn các mô hình tổ chức hạt nhân phổ biến.
- **Lỗi dễ mất điểm:** Nhầm lẫn giữa trạng thái *chờ đợi (`Waiting / Blocked`)* trong RAM với *tạm dừng (`Suspended`)*; hoặc mô tả hạt nhân chung chung mà không nhắc tới chế độ đặc quyền (*Kernel mode*) và giao diện lời gọi hệ thống (*System Call*).

#### 4. Lời giải chuẩn tự luận

**a) Thao tác tạm dừng và kích hoạt đối với tiến trình**

Trong mô hình quản lý tiến trình mở rộng ($7$ trạng thái: `New`, `Ready`, `Running`, `Blocked`, `Ready-Suspended`, `Blocked-Suspended`, `Terminated`), ngoài các trạng thái chính nằm trong bộ nhớ trong (RAM), hệ điều hành còn cung cấp hai thao tác điều khiển quan trọng là **tạm dừng (`Suspend`)** và **kích hoạt (`Activate` / `Resume`)**.

```text
  Running ────(Tạm dừng trực tiếp)────┐
     │                                v
     ▼                             Ready-Suspended ───(Kích hoạt)───> Ready
   Ready  ────(Tạm dừng / Swap out)───^                                 ^
                                                                        │ (Sự kiện xảy ra)
  Blocked ────(Tạm dừng / Swap out)──> Blocked-Suspended ──(Kích hoạt)──┴─> Blocked
```

1. **Thao tác tạm dừng (`Suspend`):**
   - **Khái niệm:** Là thao tác đình chỉ tạm thời quá trình thực thi của một tiến trình và (trong trường hợp thiếu RAM) chuyển ảnh bộ nhớ của tiến trình đó từ bộ nhớ chính (RAM) ra vùng tráo đổi (*Swap space*) trên bộ nhớ ngoài (đĩa). Khi bị tạm dừng, tiến trình không được bộ điều phối CPU cấp phát CPU cho tới khi được kích hoạt lại.
   - **Nguyên nhân thực hiện:**
     - *Do thiếu bộ nhớ chính (Swapping):* Bộ điều phối trung hạn (*Medium-term scheduler*) chọn các tiến trình đang chờ lâu hoặc có độ ưu tiên thấp đưa ra đĩa để nhường khung trang RAM cho tiến trình khác (giảm mức độ đa chương trình).
     - *Theo yêu cầu của người dùng hoặc quản trị viên:* Ví dụ tạm dừng chương trình đang chạy để kiểm tra, gỡ lỗi (*debug*), hoặc tạm dừng tiến trình nền bằng tín hiệu (`SIGSTOP` trên Linux).
     - *Theo yêu cầu của tiến trình cha hoặc bản thân tiến trình:* Tiến trình cha tạm dừng tiến trình con để kiểm soát đồng bộ, hoặc hệ điều hành tạm dừng các tiến trình nghi ngờ gây quá tải/bế tắc.
   - **Quy trình thực hiện:**
     - Nếu tiến trình đang ở trạng thái `Running`, hệ điều hành lưu ngữ cảnh CPU (thanh ghi, bộ đếm chương trình `PC`) vào khối điều khiển tiến trình `PCB` và thu hồi CPU.
     - Nếu cần giải phóng RAM, chuyển không gian nhớ của tiến trình (vùng mã, dữ liệu, ngăn xếp) từ RAM ra đĩa.
     - Cập nhật trường trạng thái trong `PCB`:
       - Tiến trình từ `Ready` hoặc `Running` chuyển sang `Ready-Suspended` (đã sẵn sàng về logic nhưng đang bị tạm dừng / nằm trên đĩa).
       - Tiến trình từ `Blocked` chuyển sang `Blocked-Suspended` (vừa chờ sự kiện, vừa bị tạm dừng).

2. **Thao tác kích hoạt (`Activate` / `Resume`):**
   - **Khái niệm:** Là thao tác khôi phục một tiến trình đang ở trạng thái tạm dừng trở lại trạng thái hoạt động bình thường để nó có thể tiếp tục tham gia vào chu trình điều phối của hệ điều hành.
   - **Nguyên nhân thực hiện:** Khi bộ nhớ chính có đủ vùng trống, bộ điều phối trung hạn nạp lại tiến trình từ đĩa vào RAM; hoặc khi người dùng/tiến trình cha phát lệnh tiếp tục (`SIGCONT` trên Linux, `ResumeThread` trên Windows).
   - **Quy trình thực hiện:**
     - Nếu ảnh tiến trình đang bị tráo đổi trên đĩa, hệ điều hành cấp phát lại khung nhớ RAM và nạp không gian địa chỉ của tiến trình từ vùng tráo đổi vào RAM.
     - Cập nhật lại thông tin quản lý bộ nhớ và trạng thái trong `PCB`:
       - Nếu đang ở `Ready-Suspended` $\to$ chuyển sang `Ready` và đưa `PCB` vào hàng đợi sẵn sàng (`Ready-queue`) để chờ bộ điều phối ngắn hạn cấp CPU.
       - Nếu đang ở `Blocked-Suspended`: nếu sự kiện vào/ra vẫn chưa xảy ra $\to$ chuyển sang `Blocked` trong RAM; nếu sự kiện đã hoàn tất trong lúc đang bị tạm dừng thì tiến trình chuyển từ `Blocked-Suspended` sang `Ready-Suspended` trước rồi khi kích hoạt sẽ vào thẳng `Ready`.
     - Khi được cấp phát CPU, tiến trình khôi phục ngữ cảnh từ `PCB` và tiếp tục chạy đúng tại lệnh kế tiếp (`PC`) trước lúc bị tạm dừng.

**b) Khái niệm hạt nhân Hệ điều hành (Kernel)**

- **Định nghĩa:** **Hạt nhân (Kernel)** là thành phần cốt lõi, trung tâm của hệ điều hành, đóng vai trò cầu nối trực tiếp giữa phần cứng máy tính và các chương trình ứng dụng. Sau khi máy tính khởi động xong, hạt nhân luôn **thường trú trong bộ nhớ chính (RAM)** suốt thời gian hệ thống hoạt động.
- **Đặc quyền thực thi:** Mã lệnh của hạt nhân thực thi ở **chế độ đặc quyền (Kernel mode / Supervisor mode, bit mode $= 0$)**, được toàn quyền truy nhập trực tiếp phần cứng, các thanh ghi điều khiển và toàn bộ không gian nhớ; trong khi các tiến trình ứng dụng chỉ chạy ở **chế độ người dùng (User mode, bit mode $= 1$)** và chỉ tiếp cận dịch vụ phần cứng thông qua giao diện **Lời gọi hệ thống (System Calls)** hoặc ngắt.
- **Các chức năng cốt lõi của hạt nhân:**
  1. *Quản lý tiến trình và luồng:* Tạo, hủy, tạm dừng, kích hoạt tiến trình; chuyển ngữ cảnh (*Context Switch*); điều phối CPU; đồng bộ hóa và truyền thông liên tiến trình (*IPC*).
  2. *Quản lý bộ nhớ:* Cấp phát, thu hồi RAM, ánh xạ địa chỉ ảo – vật lý qua `MMU`, quản lý bảng trang và bộ nhớ ảo.
  3. *Quản lý vào/ra và thiết bị:* Tiếp nhận và xử lý ngắt (*Interrupt*), giao tiếp với trình điều khiển thiết bị (*Device Driver*) và điều phối truy nhập đĩa.
  4. *Quản lý hệ thống tệp và bảo vệ:* Cung cấp thao tác đọc/ghi file, kiểm soát quyền truy cập tài nguyên và cô lập lỗi giữa các tiến trình.
- **Các mô hình tổ chức hạt nhân tiêu biểu:**
  - *Hạt nhân nguyên khối (Monolithic Kernel):* Toàn bộ dịch vụ cốt lõi (tiến trình, bộ nhớ, file, driver) chạy chung trong không gian nhân (ví dụ: Linux, UNIX truyền thống).
  - *Vi nhân (Microkernel):* Tối giản nhân chỉ giữ quản lý bộ nhớ tối thiểu, điều phối cơ bản và `IPC`; các dịch vụ khác chạy ở User mode (ví dụ: Mach, QNX).
  - *Hạt nhân lai (Hybrid Kernel):* Kết hợp ưu điểm hiệu năng của nhân nguyên khối và tính mô-đun của vi nhân (ví dụ: Windows NT, macOS XNU).

---

### Câu 2

#### 1. Đề bài
- Khái niệm semaphore và ứng dụng trong giải quyết loại trừ.
- Thế nào là trạng thái ổn định, không ổn định trong thuật toán Banker. Tìm ví dụ trạng thái ổn định cho hệ thống có $3$ tiến trình và $24$ tài nguyên cùng loại.

#### 2. Kiến thức sử dụng
- **Kỹ thuật Đèn báo (Semaphore — Dijkstra):** Chương 2 — Mục 4.4 (*Kỹ thuật Đèn báo (Semaphore — Dijkstra)*), Mục 4.1 (*Lỗi bất nhất dữ liệu, Đoạn găng và 3 yêu cầu của chương trình điều độ*); Bản đồ kiến thức: Mục 35 (*Điều kiện cạnh tranh, Đoạn găng & 3 Yêu cầu bắt buộc*), Mục 38 (*Kỹ thuật Đèn báo (Semaphore — Dijkstra) & Chống chờ tích cực*).
- **Trạng thái an toàn và Thuật toán Nhà băng (Banker's Algorithm):** Chương 2 — Mục 5.3 (*Phòng tránh bế tắc (Deadlock Avoidance) & Thuật toán Nhà băng (Banker's Algorithm)*); Bản đồ kiến thức: Mục 45 (*Trạng thái an toàn & Chuỗi an toàn*), Mục 46 (*Thuật toán Nhà băng — Dijkstra*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) hỏi định nghĩa và cách dùng `Semaphore` giải quyết bài toán đoạn găng; ý (b) yêu cầu định nghĩa trạng thái ổn định/không ổn định trong `Banker` và tự thiết kế ví dụ với tham số cố định là $3$ tiến trình và $24$ tài nguyên cùng loại.
- **Hướng tư duy:**
  - Ở ý (a): nêu rõ bản chất `Semaphore` $S$ là biến nguyên chỉ truy nhập qua hai thao tác nguyên tử `wait(S)` ($P(S)$) và `signal(S)` ($V(S)$); trình bày cả cơ chế chống chờ tích cực (`block()` / `wakeup()` với hàng đợi `S.Ptr`), sau đó viết đoạn mã giải quyết loại trừ nhau cho $n$ tiến trình dùng đèn báo nhị phân `mutex = 1` và kiểm chứng đủ $3$ yêu cầu (loại trừ tương hỗ, tiến triển, chờ đợi hữu hạn).
  - Ở ý (b): định nghĩa chuẩn thuật toán `Safe()` và phân biệt trạng thái ổn định (*Safe*), không ổn định (*Unsafe*) và bế tắc (*Deadlock*). Thiết kế ví dụ $3$ tiến trình $P_0, P_1, P_2$ với tổng tài nguyên $\text{Total} = 24$ sao cho $\sum \text{Allocation}[i] = 18$, suy ra $\text{Available} = 24 - 18 = 6$, lập bảng `Need = Max - Allocation` và bảng vết `Work`/`Finish` từng bước rõ ràng.
- **Lỗi dễ mất điểm:** Quên tính chất **nguyên tử (atomic)** của `wait()`/`signal()`; khởi tạo sai giá trị `mutex` (nhầm sang $0$ thay vì $1$); hoặc thiết kế ví dụ `Banker` có `Max > Total` hay quên bước chạy bảng kiểm chứng chuỗi an toàn.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm Semaphore và ứng dụng trong giải quyết loại trừ lẫn nhau**

1. **Khái niệm Semaphore:**
   - **Semaphore (Đèn báo)** do E. Dijkstra đề xuất là một công cụ đồng bộ hóa tiến trình gồm một biến nguyên không âm $S$ và một danh sách hàng đợi các tiến trình chờ (`Ptr`), sau khi khởi tạo chỉ được truy nhập thông qua hai thao tác **nguyên tử** (không bị ngắt giữa chừng) là `wait(S)` (hay `P(S)`) và `signal(S)` (hay `V(S)`).
   - **Định nghĩa nguyên thủy (chờ tích cực):**
     - `wait(S)`: chờ cho tới khi $S > 0$, sau đó giảm $S$ đi $1$ (`while (S <= 0); S--;`).
     - `signal(S)`: tăng $S$ lên $1$ (`S++;`).
   - **Cài đặt khắc phục chờ đợi tích cực (*Busy Waiting*) bằng `block()` và `wakeup()`:**

```c
typedef struct {
    int value;
    struct process *Ptr; // Hàng đợi các tiến trình đang chờ trên S
} Semaphore;

void wait(Semaphore *S) {
    S->value--;
    if (S->value < 0) {
        // Đưa tiến trình hiện tại vào hàng đợi S->Ptr
        block(); // Chuyển tiến trình sang trạng thái Waiting
    }
}

void signal(Semaphore *S) {
    S->value++;
    if (S->value <= 0) {
        // Lấy một tiến trình P ra khỏi hàng đợi S->Ptr
        wakeup(P); // Chuyển P sang Ready-queue
    }
}
```

   - Khi `S->value < 0`, trị tuyệt đối $|S\to\text{value}|$ chính là số lượng tiến trình đang xếp hàng chờ trên đèn báo $S$.

2. **Ứng dụng Semaphore trong giải quyết bài toán loại trừ lẫn nhau (*Mutual Exclusion*):**
   - Để đảm bảo tại một thời điểm chỉ có tối đa một tiến trình được đi vào **đoạn găng (*Critical Section*)** dùng chung cho $n$ tiến trình $P_0, P_1, \dots, P_{n-1}$, ta khai báo một **Semaphore nhị phân** (còn gọi là *mutex*) và khởi tạo `mutex.value = 1`:

```c
Semaphore mutex = {1, NULL}; // Khởi tạo bằng 1: cho phép tối đa 1 tiến trình vào đoạn găng

// Cấu trúc của mỗi tiến trình P_i (i = 0, 1, ..., n-1):
do {
    wait(&mutex);          // Xin quyền vào đoạn găng
    /* --- ĐOẠN GĂNG (Critical Section) --- */
    signal(&mutex);        // Trả quyền khi rời đoạn găng
    /* --- Phần còn lại (Remainder Section) --- */
} while (TRUE);
```

   - **Kiểm chứng $3$ yêu cầu của chương trình điều độ:**
     - *Loại trừ tương hỗ (Mutual Exclusion):* Ban đầu `mutex = 1`. Tiến trình đầu tiên gọi `wait(&mutex)` làm `mutex` giảm từ $1$ xuống $0$ nên không thỏa `mutex < 0` và đi thẳng vào đoạn găng. Mọi tiến trình khác đến sau gọi `wait(&mutex)` sẽ làm `mutex` giảm xuống âm ($-1, -2, \dots$) và bị `block()` đưa vào hàng đợi `mutex.Ptr`. Chỉ khi tiến trình đang ở trong đoạn găng chạy xong và gọi `signal(&mutex)`, giá trị `mutex` tăng lên $1$ và đánh thức đúng một tiến trình trong hàng đợi vào đoạn găng.
     - *Tiến triển (Progress):* Khi không có tiến trình nào ở trong đoạn găng thì `mutex = 1`, bất kỳ tiến trình nào yêu cầu vào sẽ vượt qua `wait(&mutex)` ngay lập tức, không bị cản trở bởi các tiến trình ở phần còn lại.
     - *Chờ đợi hữu hạn (Bounded Waiting):* Nếu hàng đợi `mutex.Ptr` tổ chức theo cơ chế `FIFO`, mỗi tiến trình bị chặn chỉ phải chờ tối đa một số hữu hạn lần nhường quyền của các tiến trình đến trước nó.

**b) Trạng thái ổn định, không ổn định trong thuật toán Banker và ví dụ**

1. **Khái niệm trạng thái ổn định và không ổn định:**
   - **Trạng thái ổn định / an toàn (*Safe State*):** Một trạng thái phân phối tài nguyên hiện thời của hệ thống gồm $n$ tiến trình được gọi là *ổn định (an toàn)* nếu tồn tại ít nhất một thứ tự thực hiện đầy đủ các tiến trình $\langle P_{i_1}, P_{i_2}, \dots, P_{i_n} \rangle$ (gọi là **chuỗi ổn định / chuỗi an toàn**) sao cho với mỗi tiến trình $P_{i_k}$ ($1 \le k \le n$), nhu cầu còn lại tối đa của nó ($\text{Need}[i_k] = \text{Max}[i_k] - \text{Allocation}[i_k]$) đều nhỏ hơn hoặc bằng tổng lượng tài nguyên rỗi ban đầu ($\text{Available}$) cộng với toàn bộ tài nguyên do các tiến trình đứng trước nó ($P_{i_1}, \dots, P_{i_{k-1}}$) hoàn trả sau khi kết thúc:

     $$\text{Need}[i_k] \le \text{Available} + \sum_{j=1}^{k-1} \text{Allocation}[i_j], \quad \forall k = 1, 2, \dots, n.$$

     Khi ở trạng thái ổn định, hệ thống **đảm bảo không bao giờ xảy ra bế tắc** vì luôn có trình tự cấp phát giúp mọi tiến trình hoàn thành.
   - **Trạng thái không ổn định / không an toàn (*Unsafe State*):** Là trạng thái **không tồn tại bất kỳ chuỗi ổn định/an toàn nào** (tức là sau khi thử cấp phát và thu hồi tài nguyên từ một số tiến trình khả dĩ, lượng tài nguyên rỗi `Work` vẫn không đủ đáp ứng `Need` của bất kỳ tiến trình nào còn lại).
   - **Quan hệ với bế tắc:** Mọi trạng thái bế tắc đều là trạng thái không ổn định; tuy nhiên trạng thái không ổn định chưa chắc đã bế tắc ngay mà tiềm ẩn nguy cơ bế tắc nếu các tiến trình còn lại đồng loạt yêu cầu tối đa phần tài nguyên còn thiếu của mình.

2. **Ví dụ trạng thái ổn định cho hệ thống có $3$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống gồm $3$ tiến trình $P_0, P_1, P_2$ chia sẻ $1$ loại tài nguyên $R$ có tổng số đơn vị ban đầu $\text{Total} = 24$.
   - Giả sử bảng phân phối tài nguyên đang giữ (`Allocation`) và nhu cầu tối đa (`Max`) tại thời điểm xét cho như sau:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Nhu cầu tối đa) | `Need = Max - Allocation` (Còn cần thêm) |
| :--- | :---: | :---: | :---: |
| $P_0$ | $6$ | $11$ | $11 - 6 = 5$ |
| $P_1$ | $5$ | $14$ | $14 - 5 = 9$ |
| $P_2$ | $7$ | $21$ | $21 - 7 = 14$ |
| **Tổng cộng** | $\sum \text{Allocation} = 18$ | — | — |

   - **Tính lượng tài nguyên rỗi (`Available`):**

     $$\text{Available} = \text{Total} - \sum_{i=0}^{2} \text{Allocation}[i] = 24 - (6 + 5 + 7) = 24 - 18 = 6.$$

   - **Kiểm tra trạng thái ổn định bằng thuật toán `Safe()`:**
     - Khởi tạo $\text{Work} = \text{Available} = 6$ và $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}]$.

| Bước | Tiến trình xét | Điều kiện $\text{Finish}[i] = \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ | Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$ | Cập nhật $\text{Finish}$ |
| :---: | :---: | :--- | :---: | :--- |
| $1$ | $P_0$ | $\text{Need}[0] = 5 \le 6$ (thỏa mãn) | $\text{Work} = 6 + 6 = 12$ | $[\text{TRUE}, \text{FALSE}, \text{FALSE}]$ |
| $2$ | $P_1$ | $\text{Need}[1] = 9 \le 12$ (thỏa mãn) | $\text{Work} = 12 + 5 = 17$ | $[\text{TRUE}, \text{TRUE}, \text{FALSE}]$ |
| $3$ | $P_2$ | $\text{Need}[2] = 14 \le 17$ (thỏa mãn) | $\text{Work} = 17 + 7 = 24$ | $[\text{TRUE}, \text{TRUE}, \text{TRUE}]$ |

   - **Kết luận:** Vì $\text{Finish}[i] = \text{TRUE}$ với mọi $i \in \{0, 1, 2\}$ và tài nguyên thu hồi đúng bằng $\text{Total} = 24$, hệ thống tồn tại chuỗi ổn định (chuỗi an toàn) $\langle P_0, P_1, P_2 \rangle$. Vậy trạng thái trên là **trạng thái ổn định (an toàn)**.

---

### Câu 3

#### 1. Đề bài
- Tại sao cần ánh xạ địa chỉ ảo theo khối (*block*), sơ đồ biến đổi địa chỉ ảo.
- Cơ chế loại bỏ trang `NUR`.
- Xây dựng ví dụ truy xuất trang để $2$ chiến lược loại bỏ trang `FIFO` và `LFU` loại bỏ cùng $1$ trang bộ nhớ (được cấp $4$ *page frame*).

#### 2. Kiến thức sử dụng
- **Phân trang, Phân đoạn và ánh xạ địa chỉ ảo – vật lý qua `MMU`:** Chương 3 — Mục 1.3 (*Liên kết địa chỉ và Khối MMU*), Mục 2.3 (*Chiến lược phân đoạn*), Mục 2.4 (*Chiến lược phân trang và ánh xạ `<p, d>`*), Mục 3.1 (*Nguyên lý Bộ nhớ ảo và Quy trình xử lý lỗi trang*); Bản đồ kiến thức: Mục 51 (*Địa chỉ Logic, Địa chỉ Vật lý và Khối phần cứng MMU*), Mục 58 (*Chiến lược 4: Phân trang và ánh xạ `<p, d>`*), Mục 61 (*Nguyên lý Bộ nhớ ảo, Demand Paging và Bit Valid–Invalid*).
- **Các chiến lược thay thế trang (`NUR`, `FIFO`, `LFU`):** Chương 3 — Mục 3.2 (*Bốn (04) chiến lược thay thế trang*); Bản đồ kiến thức: Mục 63 (*Nguyên tắc thay thế trang, Dirty Bit và Chuỗi tham chiếu chuẩn*), Mục 64 (*Chiến lược thay thế trang FIFO*), Mục 67 (*Các thuật toán đếm tần suất (LFU, MFU)*), cùng thuật toán **NUR (Not Used Recently)** dùng $2$ bit trạng thái $(R, M)$ trong tài liệu giảng dạy mở rộng về bộ nhớ ảo.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ kiểm tra tư duy thiết kế cơ chế quản lý bộ nhớ ảo (vì sao chia thành *block/trang* chứ không ánh xạ từng *byte* hay cấp phát liên tục nguyên khối); ý $2$ kiểm tra cơ chế `NUR` (xấp xỉ `LRU` chi phí thấp nhờ $2$ bit `R` và `M`); ý $3$ yêu cầu dựng một chuỗi tham chiếu chuẩn cho $4$ khung trang sao cho `FIFO` và `LFU` cùng chọn một trang nạn nhân.
- **Hướng tư duy:**
  - Ở ý $1$: nêu $4$ lý do cốt lõi (giảm kích thước bảng ánh xạ, giữ nguyên offset $d$ không cần lưu trong bảng, loại bỏ yêu cầu cấp phát vùng nhớ vật lý liên tục kích thước lớn/triệt tiêu phân mảnh ngoài, hỗ trợ nạp từng phần và bảo vệ/chia sẻ theo khối), sau đó vẽ sơ đồ biến đổi địa chỉ ảo $\langle b, d \rangle$ (hay $\langle p, d \rangle$) qua thanh ghi cơ sở bảng ánh xạ, kiểm tra bit hiện diện `v/i` và ghép địa chỉ vật lý.
  - Ở ý $2$: trình bày cấu trúc $2$ bit `(R, M)`, cơ chế xóa định kỳ bit `R = 0` theo ngắt đồng hồ, bảng phân loại $4$ lớp $(0,0), (0,1), (1,0), (1,1)$ và nguyên tắc chọn lớp nhỏ nhất khác rỗng.
  - Ở ý $3$: với $4$ khung trang, ta chọn chuỗi $8$ bước `1, 2, 3, 4, 2, 3, 4, 5`: sau $7$ bước đầu, RAM chứa `{1, 2, 3, 4}`, trong đó trang `1` vào sớm nhất (lâu nhất theo `FIFO`) và có tần suất sử dụng là $1$ (nhỏ nhất duy nhất so với tần suất $2$ của `2, 3, 4`). Đến bước $8$ truy cập trang `5`, cả `FIFO` và `LFU` đều loại bỏ trang `1` mà không phụ thuộc vào quy ước phá hòa.
- **Lỗi dễ mất điểm:** Ở ý $1$ chỉ vẽ sơ đồ mà quên giải thích *tại sao* phải ánh xạ theo khối; ở ý $2$ ghi nhầm thứ tự $4$ lớp (đặt `(1, 0)` trước `(0, 1)`); ở ý $3$ chọn chuỗi có nhiều trang cùng tần suất nhỏ nhất dẫn tới `LFU` bị mơ hồ.

#### 4. Lời giải chuẩn tự luận

**a) Lý do cần ánh xạ địa chỉ ảo theo khối (*block*) và sơ đồ biến đổi địa chỉ ảo**

1. **Tại sao cần ánh xạ địa chỉ ảo theo khối (*block* — trang hoặc đoạn)?**
   - *Thu gọn kích thước bảng ánh xạ và tăng tốc độ tra cứu:* Nếu ánh xạ từng *byte* hoặc từng từ nhớ riêng lẻ, bảng ánh xạ sẽ có kích thước lớn ngang bằng toàn bộ không gian nhớ ảo, không thể chứa nổi trong RAM. Khi chia không gian địa chỉ ảo thành các khối (*block*, phổ biến là các trang có kích thước cố định $2^n$ byte), bảng ánh xạ chỉ cần lưu **một mục duy nhất cho mỗi khối**, còn vị trí tương đối bên trong khối (độ lệch $d$) được giữ nguyên hoàn toàn từ địa chỉ ảo sang địa chỉ vật lý.
   - *Không đòi hỏi vùng nhớ vật lý liên tục kích thước lớn:* Cho phép một chương trình được phân tán vào nhiều khối rời rạc nhau trong RAM, từ đó hạn chế hoặc triệt tiêu hiện tượng **phân mảnh ngoài** (*External fragmentation*) khi kích thước khối cố định (phân trang).
   - *Hỗ trợ cơ chế Bộ nhớ ảo (*Virtual Memory*):* Chia theo khối cho phép hệ điều hành chỉ nạp một số khối đang cần dùng (*Demand Paging*) vào RAM, các khối chưa dùng để tạm trên đĩa, giúp thực thi được chương trình có kích thước lớn hơn dung lượng RAM vật lý.
   - *Thuận tiện bảo vệ và chia sẻ bộ nhớ:* Mỗi mục khối trong bảng ánh xạ dễ dàng gắn thêm các bit quyền truy cập (`Read`, `Write`, `Execute`), bit hiện diện (`Valid/Invalid`), giúp bảo vệ độc lập giữa các khối và chia sẻ chung mã lệnh/dữ liệu giữa nhiều tiến trình.

2. **Sơ đồ biến đổi địa chỉ ảo theo khối (minh họa với tổ chức phân trang $\langle p, d \rangle$ kích thước khối $2^n$ byte):**

```text
    Địa chỉ ảo (m bit)
   +---------+---------+
   |    p    |    d    |     (p: chỉ số khối/trang ảo; d: độ lệch n bit trong khối)
   +----+----+----+----+
        |         |
        |         +-----------------------------------------+
        v                                                   |
   +---------+      Tra bảng ánh xạ khối (Page Table):      |
   |  PTBR   | ---> +----------------------------------+    |
   +---------+      | Mục p: [ bit v/i | số khung f ]  |    |
                    +---------+-------------+----------+    |
                              |             |               |
                 Nếu bit = i  |             | Nếu bit = v   |
                 (Lỗi trang)  v             v               |
                   Bẫy vào nhân HĐH   +-----+-----+---------+
                   nạp khối từ đĩa    |     f     |    d    |
                   và cập nhật bảng   +-----------+---------+
                                         Địa chỉ vật lý
```

   - **Các bước biến đổi địa chỉ:**
     1. Khối phần cứng `MMU` tách địa chỉ ảo $m$-bit thành cặp $\langle p, d \rangle$ ($p$ là số hiệu khối/trang ảo gồm $m - n$ bit cao, $d$ là độ lệch trong khối gồm $n$ bit thấp).
     2. Dựa vào thanh ghi cơ sở bảng trang `PTBR` (*Page-Table Base Register*), `MMU` tra vào mục thứ $p$ của bảng ánh xạ (hoặc tra trước qua bộ nhớ đệm kết hợp `TLB` nếu có).
     3. Kiểm tra bit hiện diện `v/i` (*Valid/Invalid*): nếu `i`, phát sinh ngắt **Lỗi trang (*Page Fault*)** để hệ điều hành nạp khối tương ứng từ đĩa vào một khung vật lý trống $f'$ trong RAM rồi cập nhật lại bảng và thực hiện lại lệnh; nếu `v`, lấy số hiệu khung vật lý $f$.
     4. Ghép $f$ với độ lệch $d$ (giữ nguyên $n$ bit thấp) thu được địa chỉ vật lý:

        $$\text{Địa chỉ vật lý} = f \times 2^n + d.$$

**b) Cơ chế loại bỏ trang `NUR` (*Not Used Recently* — Chưa được sử dụng gần đây)**

- **Ý tưởng:** Vì thuật toán `LRU` chính xác đòi hỏi phần cứng tốn kém (cập nhật bộ đếm thời gian hoặc ngăn xếp ở mọi lần truy nhập ô nhớ), `NUR` sử dụng $2$ bit trạng thái phần cứng trong mỗi mục bảng trang để xấp xỉ `LRU` với chi phí thấp, đồng thời ưu tiên giữ lại trang vừa dùng và tránh phải ghi lại đĩa những trang đã bị sửa đổi:
  - **Bit `R` (*Referenced*):** Phần cứng tự động đặt `R = 1` mỗi khi trang được truy nhập (đọc hoặc ghi).
  - **Bit `M` (*Modified / Dirty*):** Phần cứng tự động đặt `M = 1` khi trang bị ghi (sửa đổi nội dung).
- **Cập nhật định kỳ theo đồng hồ hệ thống:** Sau mỗi chu kỳ ngắt đồng hồ nhất định (ví dụ mỗi tick hoặc vài chục mili-giây), hệ điều hành **xóa toàn bộ bit `R` về `0`** trên tất cả các trang đang ở trong RAM (bit `M` không bị xóa vì vẫn phản ánh trang đã khác với bản sao trên đĩa hay chưa). Nhờ vậy, bit `R` phản ánh trang có được dùng trong khoảng thời gian gần nhất vừa qua hay không.
- **Phân loại $4$ lớp trang khi xảy ra lỗi trang cần thay thế:** Hệ điều hành kiểm tra cặp $(R, M)$ và xếp các trang đang nằm trong RAM vào $4$ nhóm theo thứ tự ưu tiên **loại bỏ giảm dần** (ưu tiên giữ lại tăng dần):

| Lớp | Giá trị $(R, M)$ | Ý nghĩa trạng thái trang | Thứ tự ưu tiên loại bỏ |
| :---: | :---: | :--- | :--- |
| **Lớp $0$** | $(R = 0, M = 0)$ | Chưa được truy cập gần đây và chưa bị sửa đổi | **Ưu tiên loại bỏ cao nhất** (thay ngay không cần ghi lại đĩa) |
| **Lớp $1$** | $(R = 0, M = 1)$ | Chưa được truy cập gần đây nhưng đã bị sửa đổi | Ưu tiên thứ hai (phải ghi lại ra đĩa trước khi thay) |
| **Lớp $2$** | $(R = 1, M = 0)$ | Mới được truy cập gần đây, chưa bị sửa đổi | Ưu tiên thứ ba |
| **Lớp $3$** | $(R = 1, M = 1)$ | Mới được truy cập gần đây và đã bị sửa đổi | **Ưu tiên giữ lại cao nhất** (loại bỏ sau cùng) |

- **Quy tắc chọn trang nạn nhân:** Duyệt từ Lớp $0$ đến Lớp $3$, chọn loại bỏ một trang bất kỳ (hoặc trang đầu tiên gặp phải) thuộc **lớp có chỉ số nhỏ nhất đang khác rỗng**.
- **Đánh giá:** `NUR` đơn giản, chi phí phần cứng cực thấp (chỉ cần $2$ bit/mục bảng trang) và giảm đáng kể số lần ghi đĩa thừa so với `FIFO`, dù độ chính xác phân biệt thứ tự thời gian trong cùng một lớp kém hơn `LRU`.

**c) Ví dụ truy xuất trang để `FIFO` và `LFU` loại bỏ cùng $1$ trang bộ nhớ ($4$ *page frame*)**

- **Xét chuỗi truy xuất $8$ trang với $4$ khung trang vật lý (`F1, F2, F3, F4`) ban đầu rỗng:**

  $$\text{Chuỗi truy xuất: } \quad 1,\; 2,\; 3,\; 4,\; 2,\; 3,\; 4,\; 5$$

- **Quy ước theo dõi:**
  - `FIFO` loại bỏ trang được nạp vào RAM sớm nhất.
  - `LFU` duy trì bộ đếm tần suất sử dụng của mỗi trang đang có mặt trong RAM kể từ khi nạp vào, và loại bỏ trang có **tần suất nhỏ nhất**.

- **Bảng mô phỏng chiến lược `FIFO`:**

| Bước | Trang truy xuất | Khung 1 | Khung 2 | Khung 3 | Khung 4 | Lỗi trang? | Ghi chú / Trang bị loại (`FIFO`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| $1$ | `1` | **`1`** | — | — | — | Có | Nạp `1` (vào thứ $1$) |
| $2$ | `2` | `1` | **`2`** | — | — | Có | Nạp `2` (vào thứ $2$) |
| $3$ | `3` | `1` | `2` | **`3`** | — | Có | Nạp `3` (vào thứ $3$) |
| $4$ | `4` | `1` | `2` | `3` | **`4`** | Có | Nạp `4` (vào thứ $4$) |
| $5$ | `2` | `1` | `2` | `3` | `4` | Không | Trúng trang `2` |
| $6$ | `3` | `1` | `2` | `3` | `4` | Không | Trúng trang `3` |
| $7$ | `4` | `1` | `2` | `3` | `4` | Không | Trúng trang `4` |
| $8$ | `5` | **`5`** | `2` | `3` | `4` | Có | **Loại trang `1`** (vào RAM sớm nhất), nạp `5` |

- **Bảng mô phỏng chiến lược `LFU`:**

| Bước | Trang truy xuất | Khung 1 | Khung 2 | Khung 3 | Khung 4 | Tần suất các trang trong RAM | Lỗi trang? | Ghi chú / Trang bị loại (`LFU`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :---: | :--- |
| $1$ | `1` | **`1`** | — | — | — | `1:1` | Có | Nạp `1` |
| $2$ | `2` | `1` | **`2`** | — | — | `1:1, 2:1` | Có | Nạp `2` |
| $3$ | `3` | `1` | `2` | **`3`** | — | `1:1, 2:1, 3:1` | Có | Nạp `3` |
| $4$ | `4` | `1` | `2` | `3` | **`4`** | `1:1, 2:1, 3:1, 4:1` | Có | Nạp `4` |
| $5$ | `2` | `1` | `2` | `3` | `4` | `1:1, 2:2, 3:1, 4:1` | Không | Tăng tần suất `2` lên $2$ |
| $6$ | `3` | `1` | `2` | `3` | `4` | `1:1, 2:2, 3:2, 4:1` | Không | Tăng tần suất `3` lên $2$ |
| $7$ | `4` | `1` | `2` | `3` | `4` | `1:1, 2:2, 3:2, 4:2` | Không | Tăng tần suất `4` lên $2$ |
| $8$ | `5` | **`5`** | `2` | `3` | `4` | `5:1, 2:2, 3:2, 4:2` | Có | **Loại trang `1`** (tần suất $= 1$ nhỏ nhất duy nhất), nạp `5` |

- **Kết luận:** Với chuỗi truy xuất `1, 2, 3, 4, 2, 3, 4, 5` trên $4$ khung trang, tại thời điểm truy xuất trang `5` (bước $8$), cả hai chiến lược `FIFO` và `LFU` đều cùng chọn loại bỏ **trang `1`** (tổng số lỗi trang của cả hai chiến lược đều là $5$).

---

### Câu 4

#### 1. Đề bài
- Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch.
- Ví dụ hệ thống file dùng ánh xạ *block* (kích thước *block* $4\text{ kbyte}$) khi:
  - Tạo file `doc1.txt` kích thước $9\text{ KByte}$
  - Xóa file `abc.exe`
  - Ghi thêm vào file `doc1.txt` $4\text{ KByte}$ nữa

  Cho trạng thái $12$ *block* đĩa ban đầu:

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` | `(1)` | `(2)` `Abc.exe (0)` | `(3)` |
| `(4)` `Abc.exe (1)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

#### 2. Kiến thức sử dụng
- **Điều phối CPU — Thời gian lượng tử và Mức ưu tiên:** Chương 2 — Mục 3.1 (*Chu kỳ CPU – I/O và Điều phối có trưng dụng vs Không trưng dụng*), Mục 3.3 (*Sáu (06) thuật toán điều phối CPU kinh điển*: Priority Scheduling, Round Robin, MLQ/MLFQ); Bản đồ kiến thức: Mục 28 (*Chu kỳ CPU–I/O & Điều phối Có trưng dụng vs Không trưng dụng*), Mục 32 (*Điều phối theo Độ ưu tiên, Nạn đói (Starvation) & Aging*), Mục 33 (*Điều phối Quay vòng (Round Robin — RR)*).
- **Cài đặt Hệ thống File và Ánh xạ khối (*Block Allocation*):** Chương 4 — Mục 2.1 (*Cài đặt thư mục và Ba (03) phương pháp phân phối vùng lưu trữ*: Phân phối liên kết, Bảng FAT, Phân phối chỉ mục), Mục 2.2 (*Quản lý vùng lưu trữ tự do*); Bản đồ kiến thức: Mục 72 (*Ba phương pháp phân phối vùng lưu trữ*), Mục 74 (*Quản lý vùng lưu trữ tự do*), Mục 82 (*Bảng FAT*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ kiểm tra vai trò hai tham số cốt lõi trong lập lịch CPU (`quantum` và `priority`); ý $2$ yêu cầu mô phỏng cấp phát/thu hồi khối đĩa ($4\text{ KByte/block}$) theo phương pháp ánh xạ block không liên tục.
- **Hướng tư duy:**
  - Ở ý $1$: trình bày định nghĩa, cơ chế hoạt động, ảnh hưởng khi $\tau$ quá lớn hoặc quá nhỏ cùng quy tắc kinh nghiệm ($80\%$ CPU burst ngắn hơn $\tau$); sau đó phân tích mức ưu tiên (nội tại/ngoại tại, tĩnh/động, có/không trưng dụng, nạn đói *Starvation* và giải pháp lão hóa *Aging*).
  - Ở ý $2$: quan sát bảng ban đầu thấy `Abc.exe (0)` ở `(2)` và `Abc.exe (1)` ở `(4)` $\to$ hệ thống cấp phát rời rạc qua bảng ánh xạ block. Quy ước chọn các block trống có chỉ số nhỏ nhất hiện có (`First-free` từ `(0)` đến `(11)`). Chú ý kích thước `1 block = 4 KByte`:
    - Tạo `doc1.txt` ($9\text{ KByte}$): $\lceil 9 / 4 \rceil = 3$ block (dư $3\text{ KByte}$ trống ở cuối block thứ $3$).
    - Xóa `abc.exe`: giải phóng block `(2)` và `(4)`.
    - Ghi thêm $4\text{ KByte}$ vào `doc1.txt`: tổng dung lượng mới là $9 + 4 = 13\text{ KByte} \Rightarrow \lceil 13 / 4 \rceil = 4$ block! Như vậy $3\text{ KByte}$ đầu tiên lấp đầy phần dư của block thứ $3$ hiện có, và $1\text{ KByte}$ còn lại chỉ cần cấp thêm đúng $1$ block mới là `(2)`.
- **Lỗi dễ mất điểm:** Quên phân tích trường hợp $\tau$ quá lớn/quá nhỏ hoặc nạn đói ở ý $1$; ở ý $2$ cấp nhầm thêm $1$ block riêng lẻ cho `4 KByte` ghi thêm mà không tận dụng $3\text{ KByte}$ trống ở cuối block cũ của `doc1.txt` (nếu làm vậy sẽ thành $3 + 1 = 4$ block vẫn đúng về số lượng nhưng sai bản chất cộng dồn $9 + 4 = 13\text{ KByte}$ nếu kích thước dư khác đi — cần ghi rõ phép tính $\lceil (9 + 4)/4 \rceil = 4$ block!).

#### 4. Lời giải chuẩn tự luận

**a) Yếu tố thời gian lượng tử và mức ưu tiên của tiến trình trong lập lịch CPU**

1. **Yếu tố thời gian lượng tử (*Time Quantum / Time Slice*, ký hiệu $\tau$ hoặc $q$):**
   - **Khái niệm:** Là khoảng thời gian tối đa liên tục mà một tiến trình được cấp quyền sử dụng CPU trong một lượt điều phối, là tham số trung tâm của thuật toán **Quay vòng (*Round Robin — RR*)** và **Hàng đợi đa mức có phản hồi (*MLFQ*)**.
   - **Cơ chế hoạt động:** Khi tiến trình bắt đầu được cấp CPU, bộ định thời (*Timer*) được thiết lập bằng $\tau$. Nếu tiến trình hoàn tất chu kỳ CPU (*CPU burst*) hoặc tự nhường CPU (ví dụ yêu cầu vào/ra I/O) trước khi hết $\tau$, bộ điều phối lập tức thu hồi và cấp CPU cho tiến trình kế tiếp. Ngược lại, nếu hết lượng tử $\tau$ mà tiến trình chưa chạy xong, bộ định thời phát ngắt buộc tiến trình hiện tại dừng lại, chuyển từ trạng thái `Running` về cuối hàng đợi `Ready` và thực hiện **chuyển ngữ cảnh (*Context Switch*)** sang tiến trình tiếp theo.
   - **Ảnh hưởng của việc chọn giá trị $\tau$:**
     - *Nếu $\tau$ quá lớn:* Phần lớn tiến trình hoàn thành chu kỳ CPU trước khi hết lượng tử, thuật toán `RR` suy biến thành `FCFS` (đến trước phục vụ trước), làm giảm tính đáp ứng tương tác và kéo dài thời gian chờ của tiến trình ngắn.
     - *Nếu $\tau$ quá nhỏ:* Số lần ngắt định thời và chuyển ngữ cảnh tăng vọt; chi phí chuyển ngữ cảnh (*overhead*) chiếm tỉ trọng lớn trong tổng thời gian CPU, làm sụt giảm hiệu suất sử dụng CPU (*CPU utilization*).
     - *Nguyên tắc lựa chọn thực tế:* $\tau$ thường chọn trong khoảng $10\text{ ms}$ – $100\text{ ms}$, lớn hơn rất nhiều so với thời gian chuyển ngữ cảnh và sao cho khoảng $80\%$ các chu kỳ CPU của tiến trình ngắn hơn một lượng tử $\tau$.

2. **Yếu tố mức ưu tiên của tiến trình (*Process Priority*):**
   - **Khái niệm:** Là một giá trị số nguyên lưu trong khối `PCB` thể hiện mức độ quan trọng hoặc khẩn cấp của tiến trình. Trong thuật toán **điều phối theo độ ưu tiên (*Priority Scheduling*)**, CPU luôn được cấp cho tiến trình ở trạng thái `Ready` có mức ưu tiên cao nhất (các tiến trình cùng mức ưu tiên được xử lý theo `FCFS` hoặc `RR`). Quy ước giá trị số phụ thuộc từng hệ điều hành (ví dụ: số nhỏ là ưu tiên cao như trong UNIX/Linux, hoặc số lớn là ưu tiên cao như một số hệ thống khác).
   - **Phân loại cách xác định mức ưu tiên:**
     - *Ưu tiên nội tại:* Tính dựa trên các đại lượng đo được trong hệ thống như giới hạn thời gian, nhu cầu bộ nhớ, số file đang mở, tỉ lệ thời gian I/O trên CPU.
     - *Ưu tiên ngoại tại:* Thiết lập từ bên ngoài bởi người dùng hoặc quản trị hệ thống (tầm quan trọng nghiệp vụ, loại tiến trình hệ thống/tương tác/nền).
     - *Ưu tiên tĩnh vs. Ưu tiên động:* Ưu tiên tĩnh cố định suốt vòng đời tiến trình nên dễ gây hiện tượng **nạn đói (*Starvation*)** đối với các tiến trình ưu tiên thấp. Ưu tiên động cho phép hệ điều hành tự điều chỉnh trong lúc chạy — điển hình là kỹ thuật **lão hóa (*Aging*)** tăng dần độ ưu tiên của tiến trình phải chờ quá lâu trong hàng đợi `Ready` để triệt tiêu nạn đói.
   - **Chế độ thực thi:** Điều phối theo mức ưu tiên có thể hoạt động ở chế độ **không trưng dụng** (tiến trình mới có ưu tiên cao hơn vẫn phải đợi tiến trình hiện tại xong chu kỳ CPU) hoặc **có trưng dụng** (ngắt ngay tiến trình đang chạy để nhường CPU cho tiến trình vừa vào `Ready` có ưu tiên cao hơn).

**b) Mô phỏng hệ thống file dùng ánh xạ *block* ($1\text{ block} = 4\text{ KByte}$)**

1. **Phân tích trạng thái ban đầu ($t_0$):**
   - Đĩa gồm $12$ *block* đánh số từ `(0)` đến `(11)`, kích thước mỗi *block* là $4\text{ KByte}$.
   - File `Abc.exe` đang chiếm $2$ *block* không liên tiếp: block logic `Abc.exe (0)` $\to$ block vật lý `(2)` và `Abc.exe (1)` $\to$ block vật lý `(4)`.
   - Các *block* trống ban đầu ($10$ block): `(0), (1), (3), (5), (6), (7), (8), (9), (10), (11)`.
   - **Quy ước cấp phát:** Khi cần cấp *block* mới, hệ thống chọn các *block* trống có **chỉ số nhỏ nhất hiện có** theo thứ tự tăng dần từ `(0)` đến `(11)`.

2. **Bước 1: Tạo file `doc1.txt` kích thước $9\text{ KByte}$**
   - Số lượng *block* cần cấp cho `doc1.txt` là:

     $$\left\lceil \frac{9}{4} \right\rceil = 3\text{ block}$$

     (cụ thể: `doc1.txt (0)` chứa $4\text{ KByte}$, `doc1.txt (1)` chứa $4\text{ KByte}$, `doc1.txt (2)` chứa $1\text{ KByte}$ và còn dư $3\text{ KByte}$ trống ở cuối block).
   - Chọn $3$ *block* trống đầu tiên có chỉ số nhỏ nhất là `(0)`, `(1)` và `(3)` (bỏ qua `(2)` vì đang chứa `Abc.exe (0)`):
     - `doc1.txt (0)` $\to$ `(0)`
     - `doc1.txt (1)` $\to$ `(1)`
     - `doc1.txt (2)` $\to$ `(3)`
   - Các *block* trống còn lại ($7$ block): `(5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 1:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` `doc1.txt (1)` | `(2)` `Abc.exe (0)` | `(3)` `doc1.txt (2)` |
| `(4)` `Abc.exe (1)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

3. **Bước 2: Xóa file `abc.exe`**
   - Hệ điều hành tra bảng ánh xạ của `abc.exe`, giải phóng $2$ *block* vật lý `(2)` và `(4)` về trạng thái trống và xóa mục quản lý của `abc.exe`.
   - Lúc này trên đĩa chỉ còn `doc1.txt` chiếm các *block* `(0)`, `(1)`, `(3)`.
   - Các *block* trống hiện có ($9$ block): `(2), (4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 2:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` `doc1.txt (1)` | `(2)` | `(3)` `doc1.txt (2)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

4. **Bước 3: Ghi thêm vào file `doc1.txt` $4\text{ KByte}$ nữa**
   - Trước khi ghi thêm, `doc1.txt` đang có kích thước $9\text{ KByte}$ (chiếm $3$ *block* `(0), (1), (3)`, trong đó *block* cuối `(3)` mới dùng $1\text{ KByte}$, còn dư $3\text{ KByte}$ trống).
   - Sau khi ghi thêm $4\text{ KByte}$, tổng kích thước mới của `doc1.txt` là $9 + 4 = 13\text{ KByte}$.
   - Tổng số *block* cần dùng cho toàn bộ file `doc1.txt` lúc này là:

     $$\left\lceil \frac{13}{4} \right\rceil = 4\text{ block}$$

     (cụ thể: $3\text{ KByte}$ đầu tiên của phần ghi thêm sẽ điền kín phần còn trống của *block* `doc1.txt (2)` tại `(3)`, và $4 - 3 = 1\text{ KByte}$ cuối cùng cần được cấp thêm đúng $4 - 3 = 1\text{ block}$ mới là `doc1.txt (3)`).
   - Chọn *block* trống có chỉ số nhỏ nhất hiện tại là `(2)` để cấp cho `doc1.txt (3)`.
   - Các *block* trống còn lại ($8$ block): `(4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 3:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (0)` | `(1)` `doc1.txt (1)` | `(2)` `doc1.txt (3)` | `(3)` `doc1.txt (2)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

   - **Bảng ánh xạ *block* cuối cùng của `doc1.txt`:** `0 -> (0)`, `1 -> (1)`, `2 -> (3)`, `3 -> (2)` (tổng dung lượng thực tế $13\text{ KByte}$ nằm trên $4 \times 4 = 16\text{ KByte}$ cấp phát, phân mảnh nội ở block cuối là $16 - 13 = 3\text{ KByte}$).

---

### Câu 5

#### 1. Đề bài
- Khái niệm phần mềm tự do. Ưu điểm của phần mềm tự do.
- Cú pháp lệnh trong Linux, cho ví dụ.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng ngoài giáo trình C1–C5 (theo chuẩn thực hành phần mềm tự do FSF/GNU GPL và Hệ điều hành Linux):**
  - Định nghĩa **Phần mềm tự do (*Free Software*)** theo Tổ chức Phần mềm Tự do (*Free Software Foundation — FSF*), $4$ quyền tự do cốt lõi (`Freedom 0` đến `Freedom 3`), cơ chế bản quyền *Copyleft* (`GNU GPL`) và điều kiện phân phối thương mại.
  - Cấu trúc cú pháp dòng lệnh tổng quát trong *Shell* của Linux (`command [options] [arguments]`), phân biệt các loại tùy chọn, đối số, ký tự chuyển hướng và đường ống (*pipe*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu lý thuyết và thực hành Linux cuối đề thi MI3370.
- **Hướng tư duy:**
  - Ở ý (a): nhấn mạnh chữ **"tự do (*free as in freedom*)"** không đồng nghĩa với "miễn phí (*free of charge*)" — phần mềm tự do vẫn có thể bán thương mại nhưng bắt buộc đi kèm $4$ quyền tự do và mã nguồn; sau đó liệt kê đầy đủ các ưu điểm về tính minh bạch, bảo mật, chi phí, khả năng tùy biến và tính bền vững.
  - Ở ý (b): nêu rõ công thức cú pháp chuẩn của một câu lệnh trong Shell Linux, giải thích vai trò từng thành phần (`tên lệnh`, `tùy chọn ngắn/dài`, `đối số`, phân biệt chữ hoa/chữ thường *case-sensitive*), mở rộng thêm kết hợp lệnh (`|`, `>`, `>>`) và minh họa bằng các ví dụ cụ thể, chính xác.
- **Lỗi dễ mất điểm:** Định nghĩa phần mềm tự do là "phần mềm không mất tiền" hoặc bỏ sót bất kỳ quyền nào trong $4$ quyền tự do của FSF; hoặc đưa ví dụ lệnh Linux sai cú pháp / không giải thích rõ từng thành phần trong ví dụ.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm và ưu điểm của Phần mềm tự do (*Free Software*)**

1. **Khái niệm Phần mềm tự do:**
   - **Phần mềm tự do (*Free Software*)** là phần mềm tôn trọng quyền tự do của người sử dụng trong việc chạy, sao chép, phân phối, nghiên cứu, thay đổi và cải tiến phần mềm. Thuật ngữ *"Free"* mang nghĩa **tự do** (*free speech*), không phải *"miễn phí"* (*free beer*): phần mềm tự do hoàn toàn có thể được phân phối hoặc bán thương mại, nhưng người sở hữu bản sao phải luôn được hưởng trọn vẹn $4$ quyền tự do cơ bản theo định nghĩa của Tổ chức Phần mềm Tự do (*FSF — Free Software Foundation*):
     - **Quyền tự do 0:** Tự do **chạy** chương trình cho bất kỳ mục đích gì.
     - **Quyền tự do 1:** Tự do **nghiên cứu** cách hoạt động của chương trình và **chỉnh sửa** nó theo nhu cầu của mình (điều kiện tiên quyết là phải được tiếp cận **mã nguồn**).
     - **Quyền tự do 2:** Tự do **phân phối lại các bản sao** để chia sẻ cho cộng đồng.
     - **Quyền tự do 3:** Tự do **cải tiến** chương trình và **phát hành các bản sửa đổi** đó ra công chúng để cộng đồng cùng hưởng lợi (cũng đòi hỏi quyền tiếp cận mã nguồn).
   - **Cơ chế bản quyền tiêu biểu (`GNU GPL` và *Copyleft*):** Nhiều phần mềm tự do sử dụng giấy phép `GNU GPL` áp dụng nguyên tắc *Copyleft* — cho phép bán thương mại hoặc thu phí dịch vụ, nhưng **bắt buộc phải cung cấp kèm mã nguồn** và mọi phiên bản phái sinh khi phát hành ra ngoài đều phải giữ nguyên giấy phép tự do tương ứng.

2. **Ưu điểm của phần mềm tự do:**
   - *Tiết kiệm chi phí bản quyền và tự chủ công nghệ:* Người dùng, doanh nghiệp và cơ quan nhà nước không bị phụ thuộc độc quyền vào một nhà cung cấp (*vendor lock-in*) và giảm đáng kể chi phí mua giấy phép phần mềm.
   - *An toàn và bảo mật cao:* Nhờ mã nguồn mở công khai, hàng nghìn lập trình viên và chuyên gia bảo mật trên thế giới cùng kiểm tra, phát hiện và vá lỗ hổng nhanh chóng, hạn chế mã độc hoặc cửa hậu (*backdoor*) ẩn giấu.
   - *Khả năng tùy biến và mở rộng linh hoạt:* Tổ chức hoặc cá nhân có thể sửa đổi trực tiếp mã nguồn để tối ưu hiệu năng hoặc tích hợp tính năng chuyên biệt phù hợp bài toán thực tế.
   - *Ổn định, bền vững và tuân thủ chuẩn mở:* Hỗ trợ tốt các chuẩn dữ liệu mở, cộng đồng hỗ trợ kỹ thuật rộng lớn, phần mềm không bị "khai tử" đột ngột khi một công ty đóng cửa.

**b) Cú pháp lệnh trong Linux và ví dụ minh họa**

1. **Cú pháp tổng quát của câu lệnh trong Shell Linux:**

```bash
tên_lệnh  [tùy_chọn]  [đối_số]
```

   (Tiếng Anh: `command [options] [arguments]`)

   - **`tên_lệnh` (*Command*):** Tên chương trình thực thi hoặc lệnh nội trú của Shell (ví dụ `ls`, `cp`, `chmod`, `grep`). Linux **phân biệt chữ hoa và chữ thường** (*case-sensitive*), phần lớn các lệnh chuẩn viết bằng chữ thường.
   - **`[tùy_chọn]` (*Options / Flags*):** Là thành phần tùy chọn (đặt trong ngoặc vuông) dùng để điều chỉnh hành vi mặc định của lệnh:
     - *Tùy chọn ngắn (Short option):* Bắt đầu bằng một dấu gạch ngang `-` theo sau là một ký tự, có thể viết gộp nhiều tùy chọn lại với nhau (ví dụ `-l -a` viết gọn thành `-la`).
     - *Tùy chọn dài (Long option):* Bắt đầu bằng hai dấu gạch ngang `--` theo sau là từ khóa đầy đủ (ví dụ `--all`, `--human-readable`).
   - **`[đối_số]` (*Arguments*):** Là đối tượng chịu tác động của lệnh (thường là tên tệp, đường dẫn thư mục, tên người dùng, chuỗi tìm kiếm...), có thể gồm một hoặc nhiều đối số cách nhau bởi dấu cách.
   - *Mở rộng kết hợp lệnh:* Có thể dùng ký tự chuyển hướng luồng (`>` ghi đè ra file, `>>` ghi nối vào cuối file, `<` đọc từ file) hoặc đường ống **pipe** (`|`) để truyền đầu ra chuẩn của lệnh trước làm đầu vào chuẩn cho lệnh sau.

2. **Ví dụ minh họa cụ thể:**

   - **Ví dụ 1: Liệt kê chi tiết nội dung thư mục**

     ```bash
     ls -la /home/user
     ```

     - `ls`: tên lệnh (*list*).
     - `-la`: gộp $2$ tùy chọn ngắn `-l` (hiển thị dạng danh sách chi tiết gồm quyền, chủ sở hữu, kích thước, ngày sửa) và `-a` (hiển thị cả tệp ẩn bắt đầu bằng dấu `.`).
     - `/home/user`: đối số chỉ đường dẫn thư mục cần liệt kê.

   - **Ví dụ 2: Sao chép thư mục đệ quy**

     ```bash
     cp -r ./du_an ./sao_luu
     ```

     - `cp`: tên lệnh sao chép (*copy*).
     - `-r`: tùy chọn sao chép đệ quy toàn bộ thư mục con và tệp bên trong.
     - `./du_an` và `./sao_luu`: hai đối số lần lượt là thư mục nguồn và thư mục đích.

   - **Ví dụ 3: Thay đổi quyền truy cập tệp và kết hợp đường ống tìm kiếm**

     ```bash
     chmod 755 run.sh
     ps -ef | grep nginx
     ```

     - Lệnh `chmod 755 run.sh`: cấp quyền `rwxr-xr-x` (`755`) cho đối số tệp `run.sh`.
     - Lệnh `ps -ef | grep nginx`: lệnh `ps -ef` liệt kê toàn bộ tiến trình đang chạy rồi truyền kết quả qua đường ống `|` cho lệnh `grep` lọc các dòng chứa đối số chuỗi `nginx`.

---

## Đề 2 — Kỳ 20191 (HTTTQL K64)

### Câu 1

#### 1. Đề bài
- Trạng thái cơ bản của tiến trình và biến đổi trạng thái của tiến trình.
- Kiến trúc hệ điều hành kiểu *micro kernel*.

#### 2. Kiến thức sử dụng
- **Tiến trình và $5$ trạng thái cơ bản của tiến trình:** Chương 2 — Mục 1.1 (*Khái niệm, không gian địa chỉ, trạng thái và PCB*, Hình 2.1); Bản đồ kiến thức: Mục 19 (*Tiến trình, Không gian nhớ & 5 Trạng thái*).
- **Mô hình Khách – Chủ / Vi nhân (*Client-Server / Microkernel*):** Chương 1 — Mục 6.3 (*Các mô hình cấu trúc Hệ điều hành*, mục $4$); Bản đồ kiến thức: Mục 17 (*4 Mô hình cấu trúc Hệ điều hành*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ kiểm tra mô hình vòng đời $5$ trạng thái chuẩn của tiến trình và các chuyển trạng thái; ý $2$ kiểm tra kiến trúc hệ điều hành kiểu vi nhân (*Microkernel*).
- **Hướng tư duy:**
  - Ở ý $1$: liệt kê đầy đủ $5$ trạng thái cơ bản (`New`, `Ready`, `Running`, `Waiting/Blocked`, `Terminated`), vẽ sơ đồ chuyển đổi trạng thái có mũi tên gắn nhãn rõ ràng và giải thích chi tiết điều kiện/sự kiện kích hoạt từng mũi tên chuyển đổi.
  - Ở ý $2$: trình bày nguyên lý tối giản nhân của mô hình *Microkernel* (chỉ giữ lại `IPC`, quản lý bộ nhớ tối thiểu và điều phối CPU cơ bản), vẽ sơ đồ kiến trúc phân tách rõ chế độ người dùng (*User mode* — chứa các máy chủ dịch vụ và ứng dụng) với chế độ nhân (*Kernel mode* — chỉ chứa vi nhân), phân tích ưu điểm, nhược điểm và nêu ví dụ thực tế.
- **Lỗi dễ mất điểm:** Chỉ liệt kê $5$ trạng thái mà không vẽ sơ đồ và giải thích nguyên nhân trên từng cung chuyển trạng thái (đặc biệt hay sót cung `Running -> Ready` khi hết lượng tử thời gian hoặc bị trưng dụng); hoặc nhầm cơ chế giao tiếp giữa các dịch vụ trong Microkernel thành gọi hàm trực tiếp thay vì truyền thông điệp qua vi nhân.

#### 4. Lời giải chuẩn tự luận

**a) Trạng thái cơ bản của tiến trình và biến đổi trạng thái của tiến trình**

1. **Năm ($5$) trạng thái cơ bản của tiến trình:**
   Trong quá trình tồn tại từ khi khởi tạo đến khi kết thúc, một tiến trình thay đổi trạng thái tùy theo hoạt động hiện thời và nằm trong một trong $5$ trạng thái cơ bản sau:
   - **`New` (Mới tạo):** Tiến trình vừa mới được tạo ra, đang chờ hệ điều hành cấp phát tài nguyên ban đầu và nạp vào bộ nhớ chính.
   - **`Ready` (Sẵn sàng):** Tiến trình đã có đủ mọi tài nguyên cần thiết và nằm trong bộ nhớ chính (trong hàng đợi `Ready-queue`), chỉ còn chờ bộ điều phối cấp CPU để thực thi.
   - **`Running` (Đang chạy):** Các lệnh của tiến trình đang được CPU trực tiếp thực thi (trên hệ thống $1$ lõi CPU, tại mỗi thời điểm chỉ có tối đa $1$ tiến trình ở trạng thái `Running`).
   - **`Waiting` / `Blocked` (Chờ đợi / Bị chặn):** Tiến trình chưa thể tiếp tục chạy ngay cả khi có CPU vì đang phải chờ một sự kiện nào đó xảy ra (ví dụ: chờ thao tác vào/ra I/O hoàn tất, chờ nhận tín hiệu đồng bộ hoặc tài nguyên đang bị tiến trình khác giữ).
   - **`Terminated` (Kết thúc):** Tiến trình đã thực thi xong toàn bộ công việc hoặc bị hủy bỏ cưỡng bức, chờ hệ điều hành thu hồi toàn bộ tài nguyên và xóa `PCB`.

2. **Sơ đồ biến đổi trạng thái của tiến trình:**

```text
  +-------+   (1) Admitted    +---------+   (2) Dispatch / Scheduler   +---------+
  |  New  | ----------------> |  Ready  | ---------------------------> | Running |
  +-------+                   +---------+ <--------------------------- +---------+
                                   ^       (3) Interrupt / Quantum hết    |   |
                                   |                                      |   | (6) Exit
                        (5) I/O    |              (4) I/O or Event Wait   |   v
                        hoặc Event |          +--------------------+      | +------------+
                        hoàn tất   +--------- | Waiting / Blocked  | <----+ | Terminated |
                                              +--------------------+        +------------+
```

3. **Giải thích chi tiết $6$ phép biến đổi trạng thái:**
   - **(1) `New` $\to$ `Ready` (*Admitted*):** Bộ điều phối công việc (*Long-term scheduler*) chấp nhận đưa tiến trình mới tạo vào bộ nhớ chính và xếp vào hàng đợi sẵn sàng `Ready-queue`.
   - **(2) `Ready` $\to$ `Running` (*Dispatch*):** Bộ điều phối CPU (*Short-term scheduler*) lựa chọn tiến trình từ `Ready-queue` theo giải thuật điều phối và cấp phát CPU cho tiến trình đó thực thi.
   - **(3) `Running` $\to$ `Ready` (*Interrupt / Preemption*):** Tiến trình đang chạy bị thu hồi CPU khi hết lượng tử thời gian (*Time quantum* trong Round Robin) hoặc bị ngắt nhường quyền cho tiến trình có độ ưu tiên cao hơn vừa sẵn sàng.
   - **(4) `Running` $\to$ `Waiting / Blocked` (*I/O or Event Wait*):** Tiến trình đang chạy tự nguyện nhường CPU vì phát sinh yêu cầu vào/ra dữ liệu (`read`, `write`), yêu cầu cấp phát tài nguyên chưa sẵn có, hoặc gọi `wait()` chờ tín hiệu đồng bộ từ tiến trình khác.
   - **(5) `Waiting / Blocked` $\to$ `Ready` (*I/O or Event Completion*):** Khi thiết bị ngoại vi hoàn tất thao tác vào/ra (phát ngắt báo xong) hoặc sự kiện đồng bộ mà tiến trình chờ đợi đã xảy ra, hệ điều hành chuyển tiến trình từ hàng đợi thiết bị về lại `Ready-queue`.
   - **(6) `Running` $\to$ `Terminated` (*Exit / Abort*):** Tiến trình thực hiện xong lệnh cuối cùng (gọi `exit()`) hoặc gặp lỗi nghiêm trọng / bị tiến trình cha hủy bỏ (gọi `abort()`).

**b) Kiến trúc hệ điều hành kiểu Vi nhân (*Microkernel*)**

1. **Nguyên lý tổ chức:**
   - Kiến trúc **Vi nhân (*Microkernel*, hay mô hình Khách – Chủ *Client–Server*)** ra đời nhằm khắc phục sự phình to và phức tạp của nhân nguyên khối (*Monolithic kernel*).
   - Ý tưởng cốt lõi là **tối giản hóa tối đa phần nhân chạy ở chế độ đặc quyền (`Kernel mode`)**: chỉ giữ lại những thành phần tối cần thiết không thể đưa ra ngoài, gồm:
     1. Truyền thông liên tiến trình (*IPC — Inter-Process Communication* bằng truyền thông điệp).
     2. Quản lý bộ nhớ ở mức tối thiểu (ánh xạ địa chỉ cơ bản).
     3. Điều phối CPU và xử lý ngắt mức thấp.
   - Toàn bộ các dịch vụ hệ điều hành còn lại — như quản lý hệ thống tệp (*File Server*), quản lý tiến trình (*Process Server*), trình điều khiển thiết bị (*Device Driver Server*), ngăn xếp mạng (*Network Server*) — được tách ra chạy như các **tiến trình máy chủ độc lập ở chế độ người dùng (`User mode`)**.

```text
  +----------------+   +--------------+   +--------------+   +---------------+
  | Chương trình   |   | File Server  |   | Device/Driver|   | Process/Mem   |  User Mode
  | ứng dụng(Client|   | (User mode)  |   | Server       |   | Server        |  (Bit = 1)
  +-------+--------+   +------+-------+   +------+-------+   +-------+-------+
          |                   ^                  ^                   ^
          |  Yêu cầu dịch vụ  |                  |                   |
  ========v===================v==================v===================v========
                     Truyền thông điệp (IPC) qua Microkernel                     Kernel Mode
   +--------------------------------------------------------------------------+  (Bit = 0)
   |   MICROKERNEL: Truyền thông (IPC) | Quản lý bộ nhớ cơ bản | Điều phối CPU |
   +--------------------------------------------------------------------------+
   |                            PHẦN CỨNG MÁY TÍNH                            |
   +--------------------------------------------------------------------------+
```

2. **Cơ chế giao tiếp Khách – Chủ (*Client–Server*):**
   - Khi một tiến trình ứng dụng (*Client*) cần đọc tệp hoặc truy cập thiết bị, nó không gọi trực tiếp hàm trong nhân mà gửi một thông điệp yêu cầu qua cơ chế `IPC` của *Microkernel*. *Microkernel* chuyển tiếp thông điệp đó tới tiến trình máy chủ dịch vụ tương ứng (*File Server* ở User mode) xử lý, sau đó gửi thông điệp phản hồi trả lại cho *Client*.

3. **Ưu điểm, nhược điểm và ví dụ:**
   - **Ưu điểm:**
     - *Tính ổn định và an toàn cao:* Vì các driver và dịch vụ chạy ở `User mode`, nếu một dịch vụ (như trình điều khiển thiết bị hay hệ thống tệp) gặp sự cố sẽ không làm treo toàn bộ nhân hệ điều hành.
     - *Dễ mở rộng và bảo trì:* Thêm hoặc sửa một dịch vụ mới chỉ cần chỉnh sửa tiến trình ở `User mode` mà không cần biên dịch lại toàn bộ nhân.
     - *Dễ mang sang kiến trúc phần cứng khác (*Portability*):* Phần phụ thuộc phần cứng thu gọn trong nhân rất nhỏ, phù hợp cho hệ thống nhúng và hệ phân tán.
   - **Nhược điểm:**
     - *Chi phí truyền thông và chuyển ngữ cảnh lớn:* Giao tiếp giữa *Client* và *Server* phải đi qua *Microkernel* kèm nhiều lần chuyển đổi chế độ (`User` $\leftrightarrow$ `Kernel`) và sao chép thông điệp, làm giảm hiệu năng so với nhân nguyên khối.
   - **Ví dụ tiêu biểu:** Mach, QNX (hệ điều hành thời gian thực), MINIX 3, L4.

---

### Câu 2

#### 1. Đề bài
- Khái niệm loại trừ nhau, ví dụ khi không kiểm soát loại trừ nhau.
- Nguyên tắc hoạt động của thuật toán Banker. Tìm ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại.

#### 2. Kiến thức sử dụng
- **Tài nguyên găng, Đoạn găng và Loại trừ nhau (*Mutual Exclusion*):** Chương 2 — Mục 4.1 (*Lỗi bất nhất dữ liệu, Đoạn găng và 3 yêu cầu của chương trình điều độ*); Bản đồ kiến thức: Mục 35 (*Điều kiện cạnh tranh (Race Condition), Đoạn găng & 3 Yêu cầu bắt buộc*).
- **Thuật toán Nhà băng (*Banker's Algorithm*) và Trạng thái không ổn định (*Unsafe State*):** Chương 2 — Mục 5.3 (*Phòng tránh bế tắc & Thuật toán Nhà băng*); Bản đồ kiến thức: Mục 45 (*Trạng thái an toàn & Chuỗi an toàn*), Mục 46 (*Thuật toán Nhà băng — Dijkstra*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ kiểm tra khái niệm điều độ tiến trình đồng thời (*Race Condition* và *Mutual Exclusion*); ý $2$ yêu cầu mô tả đầy đủ quy trình hoạt động của thuật toán Banker (cấu trúc dữ liệu, hàm `Safe()`, hàm xử lý `Request`) và tự dựng ví dụ $4$ tiến trình, $24$ tài nguyên cùng loại đang ở **trạng thái không ổn định (*Unsafe State*)**.
- **Hướng tư duy:**
  - Ở ý $1$: nêu khái niệm tài nguyên găng, đoạn găng và yêu cầu loại trừ nhau; lấy ví dụ kinh điển trong giáo trình HUST (hai tiến trình `Producer` và `Consumer` cùng thực hiện `Counter++` và `Counter--` trên biến chung `Counter = 5`), bóc tách từng lệnh hợp ngữ thanh ghi khi xen kẽ thực thi để chứng minh biến `Counter` bị sai lệch thành $4$ hoặc $6$ thay vì $5$.
  - Ở ý $2$: trình bày đầy đủ cấu trúc dữ liệu và hai giai đoạn của thuật toán `Banker`. Khi thiết kế ví dụ trạng thái không ổn định cho $4$ tiến trình ($P_0, P_1, P_2, P_3$) và $\text{Total} = 24$, chọn bộ số liệu $\text{Allocation} = [5, 6, 5, 5]$ ($\sum = 21 \Rightarrow \text{Available} = 3$) và $\text{Max} = [7, 15, 16, 15]$ ($\text{Need} = [2, 9, 11, 10]$). Khi chạy `Safe()`: bước $1$ giải phóng được $P_0$ ($\text{Need}[0] = 2 \le 3$), thu hồi tài nguyên thành $\text{Work} = 3 + 5 = 8$; nhưng sau đó cả $3$ tiến trình còn lại $P_1, P_2, P_3$ đều có $\text{Need} \in \{9, 11, 10\} > 8$ nên thuật toán dừng lại với $\text{Finish} = [\text{TRUE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$ — chứng minh rõ nét trạng thái không ổn định (chưa bế tắc ngay nhưng không còn chuỗi an toàn!).
- **Lỗi dễ mất điểm:** Ở ý $1$ chỉ nói chung chung "dữ liệu bị sai" mà không chỉ ra trình tự xen kẽ lệnh cụ thể; ở ý $2$ lấy ví dụ bế tắc ngay ($\text{Available} = 0$) thay vì trạng thái không ổn định điển hình hoặc quên nêu bước xử lý yêu cầu `Request` trong nguyên tắc hoạt động của `Banker`.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm loại trừ nhau và ví dụ khi không kiểm soát loại trừ nhau**

1. **Khái niệm loại trừ nhau (*Mutual Exclusion*):**
   - Trong môi trường đa chương trình, nhiều tiến trình thực hiện đồng thời có thể cùng truy nhập và cập nhật lên một **tài nguyên găng** (biến dùng chung, vùng nhớ chia sẻ, bảng dữ liệu, tệp hoặc thiết bị ngoại vi không thể chia sẻ đồng thời). Đoạn chương trình chứa thao tác truy cập tài nguyên găng gọi là **đoạn găng (*Critical Section*)**.
   - **Loại trừ nhau (*Mutual Exclusion*)** là nguyên tắc điều độ quy định rằng: *tại bất kỳ thời điểm nào, nếu có một tiến trình $P_i$ đang thực hiện bên trong đoạn găng của nó thì không một tiến trình nào khác được phép đồng thời đi vào đoạn găng dùng chung tài nguyên đó*. Đây là yêu cầu quan trọng nhất trong $3$ điều kiện của giải pháp điều độ tiến trình nhằm ngăn chặn **điều kiện cạnh tranh (*Race Condition*)** và lỗi bất nhất dữ liệu.

2. **Ví dụ minh họa lỗi khi không kiểm soát loại trừ nhau:**
   - Xét bài toán *Producer – Consumer* dùng chung một biến nguyên `Counter` lưu số phần tử hiện có trong bộ đệm (giả sử ban đầu `Counter = 5`).
   - Tiến trình `Producer` thực hiện tăng biến (`Counter++`), tiến trình `Consumer` thực hiện giảm biến (`Counter--`). Nếu cả hai thực hiện tuần tự đúng đắn thì giá trị cuối cùng phải là `Counter = 5`.
   - Tuy nhiên, ở mức ngôn ngữ máy, mỗi câu lệnh cấp cao lại được biên dịch thành $3$ chỉ thị thao tác qua thanh ghi CPU:

     - Lệnh `Counter++` (của `Producer`):
       - `P1`: `Reg1 = Counter`
       - `P2`: `Reg1 = Reg1 + 1`
       - `P3`: `Counter = Reg1`
     - Lệnh `Counter--` (của `Consumer`):
       - `C1`: `Reg2 = Counter`
       - `C2`: `Reg2 = Reg2 - 1`
       - `C3`: `Counter = Reg2`

   - Nếu không kiểm soát loại trừ nhau và bộ điều phối CPU chuyển ngữ cảnh xen kẽ các chỉ thị theo trình tự sau:

| Thời điểm | Tiến trình chạy | Lệnh thực hiện | `Reg1` | `Reg2` | Giá trị `Counter` trong RAM |
| :---: | :---: | :--- | :---: | :---: | :---: |
| $t_1$ | `Producer` | `P1: Reg1 = Counter` | $5$ | — | $5$ |
| $t_2$ | `Producer` | `P2: Reg1 = Reg1 + 1` | $6$ | — | $5$ |
| $t_3$ | `Consumer` *(ngắt chuyển ngữ cảnh)* | `C1: Reg2 = Counter` | $6$ | $5$ | $5$ |
| $t_4$ | `Consumer` | `C2: Reg2 = Reg2 - 1` | $6$ | $4$ | $5$ |
| $t_5$ | `Producer` *(quay lại)* | `P3: Counter = Reg1` | $6$ | $4$ | $6$ |
| $t_6$ | `Consumer` | `C3: Counter = Reg2` | $6$ | $4$ | **$4$** *(Sai lệch!)* |

   - **Nhận xét:** Kết quả `Counter` bị ghi đè thành **$4$** (hoặc thành **$6$** nếu `C3` chạy trước `P3`), sai lệch hoàn toàn so với giá trị đúng là $5$. Đây chính là hậu quả điển hình của việc không đảm bảo loại trừ nhau.

**b) Nguyên tắc hoạt động của thuật toán Banker và ví dụ trạng thái không ổn định**

1. **Nguyên tắc hoạt động của thuật toán Nhà băng (*Banker's Algorithm*):**
   - Thuật toán `Banker` được sử dụng để **phòng tránh bế tắc (*Deadlock Avoidance*)**: mỗi tiến trình khi tham gia hệ thống phải khai báo trước nhu cầu tài nguyên tối đa (`Max`). Khi có yêu cầu cấp phát mới, hệ điều hành chỉ chấp nhận cấp phát nếu trạng thái sau khi cấp vẫn là **trạng thái an toàn (ổn định)**; ngược lại sẽ tạm từ chối và bắt tiến trình chờ.
   - **Cấu trúc dữ liệu quản lý ($n$ tiến trình, $m$ loại tài nguyên):**
     - `Available[m]`: vector số lượng tài nguyên từng loại hiện đang rỗi ($\text{Available}[j] = \text{Total}[j] - \sum_{i=0}^{n-1} \text{Allocation}[i][j]$).
     - `Max[n][m]`: ma trận nhu cầu tối đa của mỗi tiến trình.
     - `Allocation[n][m]`: ma trận số lượng tài nguyên đang cấp cho mỗi tiến trình.
     - `Need[n][m]`: ma trận tài nguyên mỗi tiến trình còn cần tối đa ($\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$).
   - **Giai đoạn 1 — Thuật toán kiểm tra an toàn `Safe()`:**
     1. Khởi tạo vector làm việc `Work = Available` và mảng đánh dấu `Finish[i] = FALSE` với mọi $i = 0, \dots, n - 1$.
     2. Tìm một chỉ số $i$ thỏa mãn đồng thời $\text{Finish}[i] == \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$. Nếu không tìm thấy $i$ nào, chuyển sang Bước $4$.
     3. Giả sử $P_i$ chạy xong và trả lại tài nguyên: cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$, đặt $\text{Finish}[i] = \text{TRUE}$ và quay lại Bước $2$.
     4. Nếu $\text{Finish}[i] == \text{TRUE}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn (ổn định)**; nếu còn bất kỳ $i$ nào có $\text{Finish}[i] == \text{FALSE}$ thì hệ thống ở **trạng thái không an toàn (không ổn định)**.
   - **Giai đoạn 2 — Thuật toán xử lý yêu cầu cấp phát `Request[i]` từ tiến trình $P_i$:**
     1. Kiểm tra $\text{Request}[i] \le \text{Need}[i]$; nếu sai thì báo lỗi vì vượt quá mức tối đa đã khai báo.
     2. Kiểm tra $\text{Request}[i] \le \text{Available}$; nếu sai thì $P_i$ phải chờ vì tài nguyên rỗi chưa đủ.
     3. **Giả định cấp phát thử:** cập nhật $\text{Available}' = \text{Available} - \text{Request}[i]$, $\text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}[i]$, $\text{Need}'[i] = \text{Need}[i] - \text{Request}[i]$. Chạy thuật toán `Safe()` trên trạng thái giả định này: nếu **An toàn** thì cấp phát thật; nếu **Không an toàn** thì **hoàn trả lại trạng thái cũ** và buộc $P_i$ chờ đợi.

2. **Ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống gồm $4$ tiến trình $P_0, P_1, P_2, P_3$ dùng chung $1$ loại tài nguyên $R$ có tổng số ban đầu $\text{Total} = 24$.
   - Bảng phân phối tài nguyên tại thời điểm xét:

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Nhu cầu tối đa) | `Need = Max - Allocation` (Còn cần thêm) |
| :--- | :---: | :---: | :---: |
| $P_0$ | $5$ | $7$ | $7 - 5 = 2$ |
| $P_1$ | $6$ | $15$ | $15 - 6 = 9$ |
| $P_2$ | $5$ | $16$ | $16 - 5 = 11$ |
| $P_3$ | $5$ | $15$ | $15 - 5 = 10$ |
| **Tổng cộng** | $\sum \text{Allocation} = 21$ | — | — |

   - **Tính lượng tài nguyên rỗi (`Available`):**

     $$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = 24 - (5 + 6 + 5 + 5) = 24 - 21 = 3.$$

   - **Chạy thuật toán kiểm tra an toàn `Safe()`:**
     - Khởi tạo $\text{Work} = \text{Available} = 3$ và $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$.

| Bước | Tiến trình xét | Kiểm tra $\text{Finish}[i] = \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ | Cập nhật $\text{Work}$ | Cập nhật $\text{Finish}$ |
| :---: | :---: | :--- | :---: | :--- |
| $1$ | $P_0$ | $\text{Need}[0] = 2 \le 3$ (thỏa mãn) | $\text{Work} = 3 + 5 = 8$ | $[\text{TRUE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$ |
| $2$ | $P_1, P_2, P_3$ | $\text{Need}[1] = 9 > 8$, $\text{Need}[2] = 11 > 8$, $\text{Need}[3] = 10 > 8$ (**đều không thỏa mãn**) | Thuật toán dừng | $[\text{TRUE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$ |

   - **Kết luận:** Sau khi cấp phát và thu hồi xong cho $P_0$, lượng tài nguyên rỗi tối đa thu được chỉ là $\text{Work} = 8$, nhỏ hơn nhu cầu còn lại của tất cả các tiến trình $P_1, P_2, P_3$. Không tồn tại chuỗi an toàn nào đưa được cả $4$ tiến trình về trạng thái kết thúc, do đó đây là **trạng thái không ổn định (không an toàn)** (nếu $P_1, P_2, P_3$ cùng đồng thời yêu cầu hết lượng `Need` của chúng thì hệ thống chắc chắn rơi vào bế tắc).

---

### Câu 3

#### 1. Đề bài
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo kết hợp trang, đoạn bằng phương án kết hợp.
- Chiến lược nạp trang dự đoán trước.
- Tìm ví dụ truy cập để $2$ chiến lược loại bỏ trang `LRU` và `LFU` loại bỏ cùng $2$ trang khác nhau (được cấp $4$ *page frame*).

#### 2. Kiến thức sử dụng
- **Kết hợp Phân đoạn – Phân trang (*Segmented Paging*), Bộ nhớ kết hợp `TLB` và Xử lý lỗi trang:** Chương 3 — Mục 2.4 (*Chiến lược phân trang, Phân trang nhiều mức và Bộ đệm TLB*), Mục 2.5 (*Chiến lược kết hợp Phân đoạn – Phân trang*), Mục 3.1 (*Nguyên lý Bộ nhớ ảo và Quy trình xử lý lỗi trang*); Bản đồ kiến thức: Mục 59 (*Bộ đệm TLB*), Mục 60 (*Chiến lược 5: Kết hợp Phân đoạn – Phân trang*), Mục 61 (*Nguyên lý Bộ nhớ ảo, Demand Paging và Bit Valid–Invalid*), Mục 62 (*Quy trình 6 bước xử lý Lỗi trang*).
- **Chiến lược nạp trang dự đoán trước (*Prepaging*) và thay thế trang (`LRU`, `LFU`):** Chương 3 — Mục 3.1, Mục 3.2; Bản đồ kiến thức: Mục 66 (*Chiến lược LRU*), Mục 67 (*Các thuật toán đếm tần suất LFU, MFU*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ yêu cầu kết hợp cả mô hình địa chỉ $3$ thành phần $\langle s, p, d \rangle$ (phân đoạn kết hợp phân trang) lẫn **phương án kết hợp** (sử dụng bộ nhớ kết hợp nhanh `TLB / Associative Memory` kết hợp tra bảng đoạn $\to$ bảng trang trong RAM kèm kiểm tra lỗi trang bộ nhớ ảo); ý $2$ hỏi cơ chế nạp trang dự đoán trước (*Prepaging*); ý $3$ yêu cầu dựng chuỗi truy cập cho $4$ khung trang sao cho `LRU` và `LFU` loại bỏ $2$ trang khác nhau.
- **Hướng tư duy:**
  - Ở ý $1$: trình bày cấu trúc địa chỉ ảo $\langle s, p, d \rangle$, vẽ sơ đồ kết hợp `TLB` + `Bảng đoạn` + `Bảng trang của đoạn` + kiểm tra `Valid/Invalid`, tách bạch hai nhánh: `TLB Hit` (trả ngay số hiệu khung $f$) và `TLB Miss` (tra bảng đoạn qua `STBR`/`STLR` $\to$ kiểm tra giới hạn đoạn $\to$ tra bảng trang của đoạn $\to$ kiểm tra bit `v/i` để nạp trang nếu lỗi trang $\to$ cập nhật `TLB` và ghép $\langle f, d \rangle$).
  - Ở ý $2$: giải thích nguyên lý *Prepaging* (nạp trước các trang lân cận/có khả năng cao sắp dùng thay vì chờ tới lúc lỗi trang như *Demand Paging*), chỉ rõ ưu điểm (giảm số lỗi trang khởi đầu và chi phí I/O tuần tự) và nhược điểm (lãng phí khung trang và băng thông đĩa nếu các trang nạp trước không được dùng tới).
  - Ở ý $3$: để `LRU` và `LFU` loại bỏ $2$ trang hoàn toàn khác nhau, ta phải khiến **trang ít dùng gần đây nhất (`LRU`)** là trang có **tần suất dùng cao** ở đầu chuỗi, còn **trang mới dùng gần đây** chỉ có **tần suất dùng bằng $1$ (`LFU`)**. Thiết kế chuỗi $9$ bước: `1, 1, 1, 2, 2, 3, 3, 4, 5` trên $4$ khung trang: trước bước $9$, RAM chứa `{1, 2, 3, 4}` với `1` có tần suất $3$ nhưng lần cuối dùng ở bước $3$ (xa nhất $\Rightarrow$ `LRU` loại `1`), còn `4` vừa dùng ở bước $8$ nhưng chỉ có tần suất $1$ (nhỏ nhất duy nhất $\Rightarrow$ `LFU` loại `4`).
- **Lỗi dễ mất điểm:** Ở ý $1$ quên nhánh `TLB` (bộ nhớ kết hợp) hoặc quên kiểm tra `Valid/Invalid` của bộ nhớ ảo; ở ý $3$ chọn chuỗi truy xuất làm hai thuật toán lại trùng nạn nhân hoặc bị hòa tần suất dẫn tới phụ thuộc tie-breaker.

#### 4. Lời giải chuẩn tự luận

**a) Quá trình biến đổi địa chỉ ảo trong tổ chức bộ nhớ ảo kết hợp trang – đoạn bằng phương án kết hợp**

1. **Cấu trúc tổ chức và địa chỉ ảo:**
   - Trong chiến lược kết hợp **Phân đoạn – Phân trang (*Segmented Paging*)**, chương trình được chia thành các **đoạn (*Segments*)** mang ý nghĩa logic (mã lệnh, dữ liệu, ngăn xếp...); mỗi đoạn tiếp tục được chia thành các **trang (*Pages*)** có kích thước cố định bằng $2^n$ byte (bằng kích thước khung trang vật lý).
   - Một địa chỉ ảo gồm $3$ thành phần $\langle s, p, d \rangle$:
     - **$s$:** Số hiệu đoạn (*Segment number*).
     - **$p$:** Số hiệu trang bên trong đoạn $s$ (*Page number*).
     - **$d$:** Độ lệch bên trong trang ($n$ bit thấp — *Offset*).
   - **Phương án kết hợp** sử dụng đồng thời **Bộ nhớ kết hợp tốc độ cao (`TLB` — *Associative Registers*)** lưu các cặp ánh xạ $(s, p) \to f$ vừa dùng gần đây, kết hợp với **Bảng đoạn (*Segment Table*)** và **các Bảng trang của đoạn (*Page Tables*)** đặt trong RAM (trong đó mỗi phần tử bảng trang chứa bit hợp lệ `v/i` phục vụ bộ nhớ ảo).

2. **Sơ đồ biến đổi địa chỉ ảo theo phương án kết hợp:**

```text
   Địa chỉ ảo: < s | p | d >
                 |   |   |
    +------------+---+   +------------------------------------------------+
    |            |                                                        |
    |            v     (1) Tìm song song cặp (s, p) trong TLB             |
    |     +-------------+   TLB Hit (Tìm thấy)                            |
    |     |  Bộ nhớ kết | ------------------------> Số khung f -----+     |
    |     |  hợp (TLB)  |                                           |     |
    |     +------+------+                                           |     |
    |            | TLB Miss (Không thấy)                            |     |
    |            v                                                  |     |
    |   +--------+      (2) Tra Bảng đoạn trong RAM                 |     |
    +-> | STBR   | ---> +-------------------------------+           |     |
        +--------+      | Mục s: [ Limit_s | Base_PT_s ]|           |     |
                        +-------+---------------+-------+           |     |
                   Nếu p >= Limit_s             | (Hợp lệ)          |     |
                   -> Lỗi vi phạm bộ nhớ        v                   |     |
                                      (3) Tra Bảng trang của đoạn s |     |
                                      +-------------------------+   |     |
                                      | Mục p: [ bit v/i | f ]  |   |     |
                                      +-------+-----------+-----+   |     |
                                 Nếu bit = i  |           | bit = v |     |
                                 (Lỗi trang)  v           v         v     |
                                   Bẫy HĐH nạp trang     +---+------+-----+
                                   từ đĩa vào RAM        |   f   |    d   |
                                   & cập nhật TLB        +-------+--------+
                                                          Địa chỉ vật lý
```

3. **Các bước thực hiện cụ thể:**
   - **Bước 1 (Tra nhanh trên bộ nhớ kết hợp `TLB`):** Khối `MMU` đưa cặp $(s, p)$ vào so khớp song song trên tất cả các thanh ghi của `TLB`:
     - *Nếu `TLB Hit` (tìm thấy):* Lấy ngay số hiệu khung vật lý $f$ lưu tương ứng và bỏ qua bước tra bảng trong RAM, chuyển sang Bước $4$.
     - *Nếu `TLB Miss` (không tìm thấy):* Chuyển sang Bước $2$ để tra trong bộ nhớ chính.
   - **Bước 2 (Tra Bảng đoạn trong RAM):** Dựa vào thanh ghi cơ sở bảng đoạn `STBR`, `MMU` truy nhập mục thứ $s$ trong Bảng đoạn để lấy kích thước giới hạn đoạn (`Limit_s`, tính theo số trang) và địa chỉ nền bảng trang của đoạn $s$ (`Base_PT_s`). Kiểm tra điều kiện bảo vệ: nếu $p \ge \text{Limit}_s$ (hoặc sai quyền truy cập đoạn), phát sinh ngắt báo lỗi truy cập bộ nhớ bất hợp pháp.
   - **Bước 3 (Tra Bảng trang của đoạn và xử lý Bộ nhớ ảo):** Từ `Base_PT_s`, `MMU` tra mục thứ $p$ trong Bảng trang của đoạn $s$ và kiểm tra bit `Valid/Invalid` (`v/i`):
     - *Nếu `bit = i` (trang đang nằm trên đĩa — Page Fault):* Bẫy vào nhân hệ điều hành để thực hiện quy trình $6$ bước xử lý lỗi trang (tìm khung trống hoặc chọn trang hy sinh thay thế, đọc trang từ đĩa vào khung $f$, cập nhật lại bảng trang thành `v`), sau đó khởi động lại lệnh.
     - *Nếu `bit = v` (trang đã ở trong RAM):* Lấy số hiệu khung trang $f$ và nạp cặp ánh xạ mới $((s, p) \to f)$ vào `TLB` để tăng tốc các lần truy nhập kế tiếp.
   - **Bước 4 (Tạo địa chỉ vật lý):** Ghép số hiệu khung vật lý $f$ với độ lệch $d$ (giữ nguyên $n$ bit thấp):

     $$\text{Địa chỉ vật lý} = f \times 2^n + d.$$

**b) Chiến lược nạp trang dự đoán trước (*Prepaging*)**

- **Khái niệm:** Khác với chiến lược nạp trang theo yêu cầu (*Demand Paging* — chỉ nạp đúng trang gây ra lỗi trang khi CPU truy cập tới), **nạp trang dự đoán trước (*Prepaging*)** là chiến lược hệ điều hành chủ động nạp vào RAM một tập hợp nhiều trang (các trang lân cận trong không gian địa chỉ, các trang thuộc *working set* trước đó của tiến trình khi khôi phục từ trạng thái tạm dừng) **trước khi** tiến trình thực sự phát sinh tham chiếu tới các trang đó.
- **Mục đích và cơ chế:** Tận dụng nguyên lý **tính cục bộ tham chiếu (*Locality of Reference*)** — nếu tiến trình đang truy cập trang $p$ thì xác suất rất cao ngay sau đó sẽ dùng tiếp các trang $p+1, p+2, \dots$. Khi xảy ra $1$ lần đọc đĩa, hệ điều hành đọc liên tiếp nhiều trang lân cận cùng lúc để giảm số lượt tìm rãnh (*seek time*) và độ trễ quay đĩa.
- **Ưu điểm:** Giảm mạnh số lần xảy ra lỗi trang (*Page Fault*) ở giai đoạn khởi động tiến trình hoặc khi khôi phục tiến trình sau *Swap-in*, cải thiện tốc độ nạp khối dữ liệu tuần tự.
- **Nhược điểm:** Nếu dự đoán sai (tỷ lệ $\alpha$ các trang nạp trước thực sự được sử dụng quá thấp), hệ thống sẽ bị lãng phí băng thông vào/ra đĩa và chiếm dụng vô ích các khung trang RAM quý giá (thậm chí đẩy các trang đang hữu ích khác ra ngoài). Do đó, hiệu quả của *Prepaging* phụ thuộc vào việc chi phí nạp dư có nhỏ hơn chi phí xử lý các lỗi trang riêng lẻ hay không.

**c) Ví dụ truy cập để `LRU` và `LFU` loại bỏ $2$ trang khác nhau ($4$ *page frame*)**

- **Xét chuỗi truy xuất $9$ trang với $4$ khung trang vật lý (`F1, F2, F3, F4`) ban đầu rỗng:**

  $$\text{Chuỗi truy cập: } \quad 1,\; 1,\; 1,\; 2,\; 2,\; 3,\; 3,\; 4,\; 5$$

- **Quy ước theo dõi:**
  - `LRU` chọn loại bỏ trang đang nằm trong RAM có **thời điểm truy cập cuối cùng xa hiện tại nhất**.
  - `LFU` duy trì bộ đếm tần suất truy cập của từng trang đang nằm trong RAM và chọn loại bỏ trang có **tần suất sử dụng nhỏ nhất**.

- **Bảng mô phỏng chiến lược `LRU`:**

| Bước ($t$) | Trang truy cập | Khung 1 | Khung 2 | Khung 3 | Khung 4 | Lần dùng cuối trong RAM | Lỗi trang? | Ghi chú / Trang bị loại (`LRU`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :---: | :--- |
| $1$ | `1` | **`1`** | — | — | — | `1: t=1` | Có | Nạp `1` |
| $2$ | `1` | `1` | — | — | — | `1: t=2` | Không | Cập nhật lần dùng cuối `1` |
| $3$ | `1` | `1` | — | — | — | `1: t=3` | Không | Cập nhật lần dùng cuối `1` |
| $4$ | `2` | `1` | **`2`** | — | — | `1: t=3, 2: t=4` | Có | Nạp `2` |
| $5$ | `2` | `1` | `2` | — | — | `1: t=3, 2: t=5` | Không | Cập nhật lần dùng cuối `2` |
| $6$ | `3` | `1` | `2` | **`3`** | — | `1: t=3, 2: t=5, 3: t=6` | Có | Nạp `3` |
| $7$ | `3` | `1` | `2` | `3` | — | `1: t=3, 2: t=5, 3: t=7` | Không | Cập nhật lần dùng cuối `3` |
| $8$ | `4` | `1` | `2` | `3` | **`4`** | `1: t=3, 2: t=5, 3: t=7, 4: t=8` | Có | Nạp `4` |
| $9$ | `5` | **`5`** | `2` | `3` | `4` | `5: t=9, 2: t=5, 3: t=7, 4: t=8` | Có | **Loại trang `1`** (lần dùng cuối $t=3$ xa nhất), nạp `5` |

- **Bảng mô phỏng chiến lược `LFU`:**

| Bước ($t$) | Trang truy cập | Khung 1 | Khung 2 | Khung 3 | Khung 4 | Tần suất các trang trong RAM | Lỗi trang? | Ghi chú / Trang bị loại (`LFU`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :---: | :--- |
| $1$ | `1` | **`1`** | — | — | — | `1: 1` | Có | Nạp `1` |
| $2$ | `1` | `1` | — | — | — | `1: 2` | Không | Tăng tần suất `1` lên $2$ |
| $3$ | `1` | `1` | — | — | — | `1: 3` | Không | Tăng tần suất `1` lên $3$ |
| $4$ | `2` | `1` | **`2`** | — | — | `1: 3, 2: 1` | Có | Nạp `2` |
| $5$ | `2` | `1` | `2` | — | — | `1: 3, 2: 2` | Không | Tăng tần suất `2` lên $2$ |
| $6$ | `3` | `1` | `2` | **`3`** | — | `1: 3, 2: 2, 3: 1` | Có | Nạp `3` |
| $7$ | `3` | `1` | `2` | `3` | — | `1: 3, 2: 2, 3: 2` | Không | Tăng tần suất `3` lên $2$ |
| $8$ | `4` | `1` | `2` | `3` | **`4`** | `1: 3, 2: 2, 3: 2, 4: 1` | Có | Nạp `4` |
| $9$ | `5` | `1` | `2` | `3` | **`5`** | `1: 3, 2: 2, 3: 2, 5: 1` | Có | **Loại trang `4`** (tần suất $= 1$ nhỏ nhất duy nhất), nạp `5` |

- **Kết luận:** Trên cùng chuỗi truy cập `1, 1, 1, 2, 2, 3, 3, 4, 5` với $4$ khung trang, tại bước $9$ khi truy cập trang `5`, hai chiến lược loại bỏ $2$ trang hoàn toàn khác nhau: `LRU` loại bỏ **trang `1`** (dùng lâu nhất tại $t=3$), trong khi `LFU` loại bỏ **trang `4`** (tần suất sử dụng ít nhất là $1$).

---

### Câu 4

#### 1. Đề bài
- Trình bày cơ chế lập lịch cho bộ xử lý theo cơ chế *round robin*.
- Ví dụ hệ thống file dùng bảng ánh xạ *block* (kích thước *block* $8\text{ kbytes}$) khi:
  - Tạo file `doc1.txt` kích thước $9\text{ KByte}$
  - Xóa file `doc0.txt`
  - Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa

  Cho trạng thái $12$ *block* đĩa ban đầu:

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (2)` | `(1)` | `(2)` `Doc0.txt (1)` | `(3)` |
| `(4)` `Doc0.txt (0)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

#### 2. Kiến thức sử dụng
- **Điều phối Quay vòng (*Round Robin — RR*):** Chương 2 — Mục 3.3 (*Sáu (06) thuật toán điều phối CPU kinh điển*, mục (4)); Bản đồ kiến thức: Mục 33 (*Điều phối Quay vòng (Round Robin — RR)*).
- **Cài đặt Hệ thống File và Ánh xạ khối (*Block Allocation*):** Chương 4 — Mục 2.1 (*Cài đặt thư mục và Ba (03) phương pháp phân phối vùng lưu trữ*), Mục 2.2 (*Quản lý vùng lưu trữ tự do*); Bản đồ kiến thức: Mục 72 (*Ba phương pháp phân phối vùng lưu trữ*), Mục 74 (*Quản lý vùng lưu trữ tự do*), Mục 82 (*Bảng FAT*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý $1$ kiểm tra nguyên lý, cơ chế chuyển đổi và phân tích ưu/nhược điểm của thuật toán điều phối `Round Robin`; ý $2$ yêu cầu mô phỏng ánh xạ *block* đĩa ($8\text{ KByte/block}$) qua $3$ thao tác tuần tự.
- **Hướng tư duy:**
  - Ở ý $1$: trình bày bản chất *có trưng dụng* theo lát cắt thời gian $\tau$, cách tổ chức hàng đợi `Ready-queue` dạng vòng (`FIFO`), $2$ trường hợp kết thúc lượt chạy (xong/I/O trước $\tau$ vs hết $\tau$ bị ngắt đẩy về cuối hàng đợi), ảnh hưởng của kích thước lượng tử $\tau$ và ưu–nhược điểm trong hệ phân chia thời gian (*Time-sharing*).
  - Ở ý $2$: từ bảng ban đầu, `Doc0.txt` đang chiếm $3$ block không liên tiếp `(4) -> (2) -> (0)`. Quy ước lấy *block* trống theo chỉ số nhỏ nhất hiện có (`First-free` từ `(0)` đến `(11)`). Chú ý kích thước `1 block = 8 KByte`:
    - Tạo `doc1.txt` ($9\text{ KByte}$): $\lceil 9 / 8 \rceil = 2$ block (`(1)` và `(3)`), trong đó block `(3)` chứa $1\text{ KByte}$ và còn dư $7\text{ KByte}$ trống.
    - Xóa `doc0.txt`: giải phóng các block `(0), (2), (4)`.
    - Ghi thêm $14\text{ KByte}$ vào `doc1.txt`: tổng dung lượng mới là $9 + 14 = 23\text{ KByte} \Rightarrow \lceil 23 / 8 \rceil = 3$ block! (cụ thể $7\text{ KByte}$ đầu lấp đầy block `(3)`, còn $7\text{ KByte}$ nữa được ghi vào đúng $1$ block mới là `(0)`).
- **Lỗi dễ mất điểm:** Ở ý $1$ quên nêu ảnh hưởng của giá trị lượng tử $\tau$ quá lớn/quá nhỏ; ở ý $2$ cấp nhầm thêm $2$ block cho $14\text{ KByte}$ ghi thêm (vì quên tận dụng $7\text{ KByte}$ còn dư trong block cuối `(3)` của `doc1.txt`!).

#### 4. Lời giải chuẩn tự luận

**a) Cơ chế lập lịch bộ xử lý theo cơ chế Quay vòng (*Round Robin — RR*)**

1. **Nguyên lý chung:**
   - **Round Robin (`RR`)** là thuật toán điều phối CPU **có trưng dụng (*Preemptive*)** được thiết kế chuyên biệt cho các hệ thống phân chia thời gian (*Time-sharing*) và tương tác.
   - Hệ điều hành quy định một khoảng thời gian cố định gọi là **lượng tử thời gian (*Time quantum / Time slice*, ký hiệu $\tau$ hoặc $q$)**, thường từ $10\text{ ms}$ đến $100\text{ ms}$.
   - Hàng đợi sẵn sàng (`Ready-queue`) được tổ chức như một **hàng đợi vòng (`FIFO`)**: mọi tiến trình mới đến hoặc bị trưng dụng đều được xếp vào cuối hàng đợi.

2. **Quy trình hoạt động từng bước:**
   - **Bước 1:** Bộ điều phối CPU lấy tiến trình đứng đầu `Ready-queue`, cấp CPU cho nó và thiết lập bộ định thời (*Timer*) đếm ngược đúng bằng $1$ lượng tử thời gian $\tau$.
   - **Bước 2:** Trong quá trình chạy, có $2$ khả năng xảy ra:
     - *Trường hợp A (Chu kỳ CPU $\le \tau$):* Tiến trình hoàn thành công việc (kết thúc) hoặc tự nhường CPU (yêu cầu vào/ra I/O) **trước khi hết $\tau$**. Hệ điều hành thu hồi CPU và chuyển ngay sang lấy tiến trình kế tiếp ở đầu `Ready-queue`.
     - *Trường hợp B (Chu kỳ CPU $> \tau$):* Khi hết thời gian $\tau$ mà tiến trình vẫn chưa hoàn tất, bộ định thời phát sinh **ngắt đồng hồ (*Timer interrupt*)**. Hệ điều hành lưu ngữ cảnh tiến trình hiện tại vào `PCB`, đưa tiến trình đó xuống **cuối hàng đợi `Ready-queue`**, rồi cấp CPU cho tiến trình đầu hàng đợi tiếp theo.
   - Tiến trình tiếp tục luân phiên nhận từng lát cắt thời gian $\tau$ cho tới khi chạy xong hoàn toàn.

3. **Ảnh hưởng của lượng tử $\tau$ và đánh giá ưu – nhược điểm:**
   - *Ảnh hưởng của $\tau$:* Nếu $\tau$ quá lớn, mọi tiến trình đều xong trong $1$ lượt $\Rightarrow$ `RR` suy biến thành `FCFS`. Nếu $\tau$ quá nhỏ, số lần **chuyển ngữ cảnh (*Context Switch*)** tăng vọt làm hao phí lớn thời gian CPU. Thực nghiệm thường chọn $\tau$ sao cho khoảng $80\%$ các chu kỳ CPU ngắn hơn $\tau$.
   - *Ưu điểm:* Công bằng cho mọi tiến trình, **không xảy ra nạn đói (*Starvation*)**, thời gian đáp ứng (*Response time*) rất tốt cho người dùng tương tác (với $n$ tiến trình trên `Ready-queue`, không tiến trình nào phải chờ quá $(n - 1)\tau$ đơn vị thời gian để được chạy lượt tiếp theo).
   - *Nhược điểm:* Thời gian hoàn thành trung bình thường cao hơn `SJF`; phát sinh chi phí chuyển ngữ cảnh định kỳ; không phân biệt mức độ ưu tiên nếu dùng `RR` thuần túy.

**b) Mô phỏng hệ thống file dùng bảng ánh xạ *block* ($1\text{ block} = 8\text{ KByte}$)**

1. **Phân tích trạng thái ban đầu ($t_0$):**
   - Đĩa có $12$ *block* đánh số từ `(0)` đến `(11)`, mỗi *block* có kích thước $8\text{ KByte}$.
   - File `Doc0.txt` đang được phân phối không liên tiếp trên $3$ *block*: `Doc0.txt (0)` $\to$ `(4)`, `Doc0.txt (1)` $\to$ `(2)`, `Doc0.txt (2)` $\to$ `(0)`.
   - Các *block* trống ban đầu ($9$ block): `(1), (3), (5), (6), (7), (8), (9), (10), (11)`.
   - **Quy ước cấp phát:** Khi cần cấp *block* mới, hệ thống chọn các *block* trống có **chỉ số nhỏ nhất hiện có** từ `(0)` đến `(11)`.

2. **Bước 1: Tạo file `doc1.txt` kích thước $9\text{ KByte}$**
   - Số lượng *block* cần cấp cho `doc1.txt` là:

     $$\left\lceil \frac{9}{8} \right\rceil = 2\text{ block}$$

     (trong đó `doc1.txt (0)` chứa $8\text{ KByte}$, `doc1.txt (1)` chứa $1\text{ KByte}$ và còn dư $8 - 1 = 7\text{ KByte}$ trống ở cuối *block*).
   - Chọn $2$ *block* trống có chỉ số nhỏ nhất hiện tại là `(1)` và `(3)`:
     - `doc1.txt (0)` $\to$ `(1)`
     - `doc1.txt (1)` $\to$ `(3)`
   - Các *block* trống còn lại ($7$ block): `(5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 1:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (2)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (0)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

3. **Bước 2: Xóa file `doc0.txt`**
   - Hệ điều hành tra bảng ánh xạ của `Doc0.txt`, thu hồi $3$ *block* `(0)`, `(2)` và `(4)` về trạng thái trống, đồng thời xóa mục thư mục của `Doc0.txt`.
   - Lúc này trên đĩa chỉ còn `doc1.txt` chiếm $2$ *block* `(1)` và `(3)`.
   - Các *block* trống hiện có ($10$ block): `(0), (2), (4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 2:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` | `(1)` `doc1.txt (0)` | `(2)` | `(3)` `doc1.txt (1)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

4. **Bước 3: Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa**
   - Trước khi ghi thêm, `doc1.txt` đang có kích thước $9\text{ KByte}$ (chiếm $2$ *block* `(1)` và `(3)`, trong đó *block* cuối `(3)` mới dùng $1\text{ KByte}$, còn dư $7\text{ KByte}$).
   - Sau khi ghi thêm $14\text{ KByte}$, tổng dung lượng mới của `doc1.txt` là $9 + 14 = 23\text{ KByte}$.
   - Tổng số *block* cần dùng cho toàn bộ file `doc1.txt` lúc này là:

     $$\left\lceil \frac{23}{8} \right\rceil = 3\text{ block}$$

     (cụ thể: $7\text{ KByte}$ đầu tiên của phần ghi thêm lấp kín phần trống còn lại trong *block* `doc1.txt (1)` tại `(3)`, và $14 - 7 = 7\text{ KByte}$ còn lại cần cấp thêm đúng $3 - 2 = 1\text{ block}$ mới là `doc1.txt (2)`).
   - Chọn *block* trống có chỉ số nhỏ nhất hiện tại là `(0)` để gán cho `doc1.txt (2)`.
   - Các *block* trống còn lại ($9$ block): `(2), (4), (5), (6), (7), (8), (9), (10), (11)`.
   - **Bảng trạng thái $12$ *block* sau Bước 3:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `doc1.txt (2)` | `(1)` `doc1.txt (0)` | `(2)` | `(3)` `doc1.txt (1)` |
| `(4)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

   - **Bảng ánh xạ *block* cuối cùng của `doc1.txt`:** `0 -> (1)`, `1 -> (3)`, `2 -> (0)` (tổng dung lượng thực tế $23\text{ KByte}$ trên $3 \times 8 = 24\text{ KByte}$ cấp phát, phân mảnh nội ở block cuối là $24 - 23 = 1\text{ KByte}$).

---

### Câu 5

#### 1. Đề bài
- Khái niệm bản quyền, phần mềm mã mở, bản quyền của phần mềm mã mở.
- Môi trường giao diện đồ họa trong Linux.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng ngoài giáo trình C1–C5 (theo chuẩn thực hành bản quyền phần mềm mã mở OSI/GPL và kiến trúc đồ họa trên Hệ điều hành Linux):**
  - Khái niệm **Bản quyền phần mềm (*Copyright / Software License*)**, **Phần mềm mã nguồn mở (*Open Source Software — OSS*)**, phân loại các giấy phép mã mở (**Copyleft** như `GNU GPL`, `LGPL`, `AGPL` và **Permissive** như `MIT`, `BSD`, `Apache 2.0`).
  - Kiến trúc nhiều lớp của **Môi trường giao diện đồ họa (*GUI*) trong Linux**: Máy chủ hiển thị (`X Window System / X.Org`, `Wayland`), Trình quản lý cửa sổ (`Window Manager`), Trình quản lý đăng nhập (`Display Manager`), Thư viện đồ họa (`GTK`, `Qt`) và các Môi trường làm việc (`Desktop Environment`: `GNOME`, `KDE Plasma`, `XFCE`, `LXDE/LXQt`, `Cinnamon`, `MATE`).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu kiến thức thực hành về bản quyền phần mềm nguồn mở và cấu trúc giao diện đồ họa của Linux.
- **Hướng tư duy:**
  - Ở ý (a): tách thành $3$ tiểu mục rõ ràng tương ứng với $3$ vế của đề bài (*Khái niệm bản quyền*, *Khái niệm phần mềm mã mở*, *Bản quyền của phần mềm mã mở* gồm cả nhóm *Copyleft* lẫn nhóm *Permissive* và đối chiếu ngắn với bản quyền phần mềm đóng).
  - Ở ý (b): nhấn mạnh Linux không gắn cứng giao diện đồ họa vào nhân (*Kernel*) mà tổ chức giao diện đồ họa ở tầng người dùng theo mô hình kiến trúc tách lớp (Display Server $\to$ Window Manager $\to$ Desktop Environment) và nêu rõ vai trò, ví dụ của từng lớp.
- **Lỗi dễ mất điểm:** Đồng nhất phần mềm mã mở với phần mềm không có bản quyền (vô chủ); hoặc ở ý (b) chỉ kể tên `GNOME`/`KDE` mà quên nêu tầng nền tảng là **X Window System (`X11` / `X.Org`) / `Wayland`** và **Window Manager**.

#### 4. Lời giải chuẩn tự luận

**a) Khái niệm bản quyền, phần mềm mã mở và bản quyền của phần mềm mã mở**

1. **Khái niệm bản quyền (*Copyright / Software License*):**
   - **Bản quyền phần mềm** là quyền pháp lý bảo hộ quyền sở hữu trí tuệ của tác giả hoặc tổ chức phát triển đối với sản phẩm phần mềm (mã nguồn, mã thực thi, giao diện, tài liệu đi kèm).
   - Quyền sử dụng, sao chép, sửa đổi và phân phối phần mềm được cụ thể hóa thông qua **Giấy phép phần mềm (*Software License*)** — bản thỏa thuận ràng buộc về mặt pháp lý giữa người nắm giữ bản quyền và người sử dụng.

2. **Khái niệm phần mềm mã mở (*Open Source Software — OSS*):**
   - **Phần mềm mã mở** là phần mềm được phát hành kèm theo **mã nguồn công khai**, cho phép mọi người dùng tự do xem xét, sử dụng, sửa đổi và phân phối lại theo các điều khoản được Tổ chức Sáng kiến Nguồn mở (*OSI — Open Source Initiative*) công nhận (gồm $10$ tiêu chí nguồn mở: phân phối lại tự do, đi kèm mã nguồn, cho phép sản phẩm phái sinh, không phân biệt đối xử với cá nhân/nhóm hay lĩnh vực sử dụng...).
   - Lưu ý: Phần mềm mã mở **vẫn có bản quyền** của tác giả gốc; tác giả dùng chính bản quyền đó để cấp phép mở rộng quyền cho cộng đồng thay vì đóng kín mã nguồn như phần mềm độc quyền (*Proprietary software*).

3. **Bản quyền của phần mềm mã mở:**
   Giấy phép bản quyền phần mềm mã mở được chia làm hai nhóm chính:
   - **Nhóm giấy phép *Copyleft* (Bản quyền chia sẻ ngang — điển hình: `GNU GPL`, `LGPL`, `AGPL`):**
     - Cho phép sử dụng, sửa đổi, thậm chí bán thương mại, nhưng **bắt buộc mọi bản sửa đổi hoặc sản phẩm phái sinh khi phân phối ra ngoài đều phải công bố mã nguồn và áp dụng đúng giấy phép mở tương ứng** (không được phép "đóng kín" mã nguồn).
   - **Nhóm giấy phép *Permissive* (Khoan dung / Không *Copyleft* — điển hình: `MIT`, `BSD`, `Apache 2.0`):**
     - Cho phép tự do sử dụng, sửa đổi, phân phối và thậm chí **tích hợp vào các phần mềm thương mại mã đóng**, miễn là giữ nguyên thông báo bản quyền (*copyright notice*) và lời từ chối bảo đảm của tác giả gốc trong mã nguồn/tài liệu.

**b) Môi trường giao diện đồ họa trong Linux (*GUI — Graphical User Interface*)**

Khác với Windows tích hợp chặt chẽ giao diện đồ họa vào hệ thống, trong Linux **giao diện đồ họa tách rời hoàn toàn khỏi nhân (*Kernel*)** và chạy ở không gian người dùng theo cấu trúc phân tầng linh hoạt gồm các thành phần chính sau:

1. **Máy chủ hiển thị (*Display Server / Windowing System*):**
   - Là tầng nền tảng chịu trách nhiệm giao tiếp với phần cứng đồ họa (màn hình, card đồ họa, chuột, bàn phím), vẽ các khung cơ bản và quản lý sự kiện nhập/xuất.
   - Hệ thống truyền thống và phổ biến lâu đời là **X Window System (`X11` / `X.Org`)**, hoạt động theo mô hình **Client – Server** (ứng dụng đồ họa là *X Client*, máy chủ quản lý màn hình là *X Server*, cho phép chạy ứng dụng đồ họa từ xa qua mạng). Hiện nay, nhiều bản phân phối Linux hiện đại còn sử dụng giao thức **`Wayland`** để thay thế `X11` với kiến trúc tinh gọn, bảo mật và hiệu năng cao hơn.

2. **Trình quản lý cửa sổ (*Window Manager — WM*):**
   - Chạy phía trên *Display Server*, đảm nhiệm việc quản lý vị trí, kích thước, đường viền, thanh tiêu đề, thu nhỏ/phóng to và sắp xếp các cửa sổ ứng dụng trên màn hình.
   - Ví dụ: *Mutter* (của GNOME), *KWin* (của KDE), *Xfwm4* (của XFCE), *Openbox*, *i3* (dạng lát gạch *tiling*).

3. **Trình quản lý hiển thị (*Display Manager — DM*):**
   - Cung cấp màn hình đăng nhập đồ họa khi khởi động hệ thống, xác thực tài khoản người dùng và khởi chạy phiên làm việc đồ họa (ví dụ: `GDM`, `LightDM`, `SDDM`).

4. **Môi trường máy tính để bàn (*Desktop Environment — DE*) và Thư viện đồ họa:**
   - **Desktop Environment (`DE`)** là gói hoàn chỉnh tích hợp đồng bộ *Window Manager*, thanh tác vụ, menu ứng dụng, trình quản lý tệp, cài đặt hệ thống và bộ phần mềm tiện ích, xây dựng trên các bộ thư viện đồ họa chuẩn như **`GTK`** hoặc **`Qt`**.
   - **Các môi trường đồ họa tiêu biểu trong Linux:**
     - **GNOME:** Giao diện hiện đại, trực quan, phổ biến trên Ubuntu, Fedora, Debian (nền tảng `GTK`).
     - **KDE Plasma:** Giao diện đẹp, phong phú tính năng và khả năng tùy biến rất cao (nền tảng `Qt`).
     - **XFCE, LXDE / LXQt:** Gọn nhẹ, tiêu tốn ít RAM/CPU, phù hợp cho máy cấu hình thấp hoặc máy chủ.
     - **Cinnamon, MATE:** Giữ bố cục truyền thống gần gũi với người dùng phổ thông (phổ biến trên Linux Mint).
