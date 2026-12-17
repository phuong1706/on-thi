# Đáp Án Chi Tiết — Kỳ 20171 (K61 — Đề 1) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20171_K61.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20171 (K61 — `HDH_CK_20171_K61.pdf`)

### Câu 1 (3 điểm)

#### 1. Đề bài
Một hệ thống có 5 tiến trình ($P_0, P_1, P_2, P_3, P_4$) và 4 kiểu tài nguyên ($R_0, R_1, R_2, R_3$) với số lượng ban đầu tương ứng là $(12, 13, 6, 8)$.

Cấu trúc dữ liệu **Max**, **Allocation** tại một thời điểm có giá trị cho trong bảng sau:

| Tiến trình | Max ($R_0$) | Max ($R_1$) | Max ($R_2$) | Max ($R_3$) | Allocation ($R_0$) | Allocation ($R_1$) | Allocation ($R_2$) | Allocation ($R_3$) |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $P_0$ | 5 | 1 | 1 | 7 | 3 | 0 | 1 | 4 |
| $P_1$ | 3 | 2 | 1 | 1 | 2 | 2 | 1 | 0 |
| $P_2$ | 3 | 3 | 2 | 1 | 3 | 1 | 2 | 1 |
| $P_3$ | 4 | 6 | 1 | 2 | 0 | 5 | 1 | 0 |
| $P_4$ | 6 | 3 | 2 | 5 | 4 | 2 | 1 | 2 |

1. Xác định giá trị của cấu trúc dữ liệu **Available**, **Need**.
2. Hệ thống có an toàn? Chỉ rõ giá trị **Finish**, **Work** tại các bước chạy của thuật toán và chuỗi an toàn (nếu có).

#### 2. Kiến thức sử dụng
- **Chương 2, mục 5.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`) — Phòng tránh bế tắc (Deadlock Avoidance) & Thuật toán Nhà băng (Banker's Algorithm):**
  - Mục **45. Trạng thái an toàn (Safe State) & Chuỗi an toàn** và mục **46. Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)** trong `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`.
- **Các cấu trúc dữ liệu của thuật toán Banker** (với $n$ tiến trình, $m$ kiểu tài nguyên):
  - $\text{Total}[j]$: tổng số đơn vị tài nguyên ban đầu của kiểu $R_j$.
  - $\text{Allocation}[i][j]$: số đơn vị tài nguyên $R_j$ mà tiến trình $P_i$ đang nắm giữ.
  - $\text{Available}[j] = \text{Total}[j] - \sum_{i=0}^{n-1} \text{Allocation}[i][j]$: số đơn vị tài nguyên $R_j$ hiện đang rỗi trong hệ thống.
  - $\text{Max}[i][j]$: nhu cầu tối đa của $P_i$ đối với tài nguyên $R_j$.
  - $\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$: số đơn vị tài nguyên $R_j$ mà $P_i$ còn cần xin thêm để hoàn thành.
- **Thuật toán kiểm tra trạng thái an toàn `Safe()`:**
  - *Bước 1:* Khởi tạo $\text{Work}[0..m-1] = \text{Available}[0..m-1]$ và $\text{Finish}[i] = \text{FALSE}$ với mọi $i = 0, \dots, n - 1$.
  - *Bước 2:* Tìm chỉ số $i$ thỏa mãn đồng thời $\text{Finish}[i] == \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ (so sánh theo từng thành phần: $\text{Need}[i][j] \le \text{Work}[j]$ với mọi $j = 0, \dots, m - 1$). Nếu không tồn tại $i$ như vậy thì chuyển sang Bước 4.
  - *Bước 3:* Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$, gán $\text{Finish}[i] = \text{TRUE}$, rồi quay lại Bước 2.
  - *Bước 4:* Nếu $\text{Finish}[i] == \text{TRUE}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn (Safe State)**; ngược lại nếu còn ít nhất một $i$ có $\text{Finish}[i] == \text{FALSE}$ thì hệ thống ở **trạng thái không an toàn (Unsafe State)** và không có chuỗi an toàn.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phân biệt dữ liệu đầu vào:** Đề bài cho vector tài nguyên **ban đầu** $\text{Total} = (12, 13, 6, 8)$, không cho sẵn $\text{Available}$. Do đó bước đầu tiên bắt buộc phải cộng từng cột của ma trận `Allocation` rồi lấy `Total` trừ đi tổng đó để tìm `Available`.
- **Tính ma trận `Need`:** Thực hiện phép trừ $\text{Max}[i] - \text{Allocation}[i]$ theo từng hàng và từng cột, kiểm tra lại không có giá trị âm.
- **Chạy thuật toán kiểm tra an toàn:** Ở mỗi vòng lặp, phải đối chiếu điều kiện $\text{Need}[i] \le \text{Work}$ với **tất cả** các tiến trình còn $\text{Finish}[i] = \text{FALSE}$ (chỉ cần một thành phần $\text{Need}[i][j] > \text{Work}[j]$ là không chọn được). Ghi đầy đủ giá trị `Work`, `Finish` sau mỗi lần cấp phát giả lập; nếu thuật toán dừng mà vẫn còn tiến trình có $\text{Finish}[i] = \text{FALSE}$, phải chỉ rõ lý do tắc ở thành phần tài nguyên nào.
- **Lỗi dễ mất điểm:** Nhầm vector $(12, 13, 6, 8)$ là `Available`; hoặc kiểm tra thiếu một kiểu tài nguyên dẫn đến chọn nhầm tiến trình thỏa mãn điều kiện $\text{Need}[i] \le \text{Work}$.

#### 4. Lời giải chuẩn tự luận

**1. Xác định giá trị của cấu trúc dữ liệu `Available` và `Need`:**

- **Tính tổng tài nguyên đang được cấp phát ($\sum \text{Allocation}$):**
  - Với $R_0$: $3 + 2 + 3 + 0 + 4 = 12$.
  - Với $R_1$: $0 + 2 + 1 + 5 + 2 = 10$.
  - Với $R_2$: $1 + 1 + 2 + 1 + 1 = 6$.
  - Với $R_3$: $4 + 0 + 1 + 0 + 2 = 7$.

  Suy ra tổng tài nguyên đang bị các tiến trình nắm giữ là $\sum_{i=0}^{4} \text{Allocation}[i] = (12, 10, 6, 7)$.

- **Xác định `Available`:**

$$\text{Available} = \text{Total} - \sum_{i=0}^{4} \text{Allocation}[i] = (12 - 12,\; 13 - 10,\; 6 - 6,\; 8 - 7) = (0, 3, 0, 1)$$

- **Xác định ma trận `Need = Max - Allocation`:**
  - $\text{Need}[0] = (5, 1, 1, 7) - (3, 0, 1, 4) = (2, 1, 0, 3)$
  - $\text{Need}[1] = (3, 2, 1, 1) - (2, 2, 1, 0) = (1, 0, 0, 1)$
  - $\text{Need}[2] = (3, 3, 2, 1) - (3, 1, 2, 1) = (0, 2, 0, 0)$
  - $\text{Need}[3] = (4, 6, 1, 2) - (0, 5, 1, 0) = (4, 1, 0, 2)$
  - $\text{Need}[4] = (6, 3, 2, 5) - (4, 2, 1, 2) = (2, 1, 1, 3)$

Bảng tổng hợp giá trị `Need` và `Available`:

| Tiến trình | $\text{Need}[R_0]$ | $\text{Need}[R_1]$ | $\text{Need}[R_2]$ | $\text{Need}[R_3]$ | $\text{Available}$ ban đầu |
| :---: | :---: | :---: | :---: | :---: | :---: |
| $P_0$ | 2 | 1 | 0 | 3 | $(0, 3, 0, 1)$ |
| $P_1$ | 1 | 0 | 0 | 1 | |
| $P_2$ | 0 | 2 | 0 | 0 | |
| $P_3$ | 4 | 1 | 0 | 2 | |
| $P_4$ | 2 | 1 | 1 | 3 | |

**2. Kiểm tra tính an toàn của hệ thống:**

Thực hiện từng bước thuật toán kiểm tra trạng thái an toàn `Safe()`:

- **Khởi tạo (Bước 0):**
  - $\text{Work} = \text{Available} = (0, 3, 0, 1)$
  - $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$

- **Vòng lặp 1:** Duyệt các tiến trình có $\text{Finish}[i] == \text{FALSE}$:
  - $P_0$: $\text{Need}[0] = (2, 1, 0, 3) \not\le (0, 3, 0, 1)$ (thiếu $R_0$: $2 > 0$, thiếu $R_3$: $3 > 1$).
  - $P_1$: $\text{Need}[1] = (1, 0, 0, 1) \not\le (0, 3, 0, 1)$ (thiếu $R_0$: $1 > 0$).
  - $P_2$: $\text{Need}[2] = (0, 2, 0, 0) \le (0, 3, 0, 1)$ (**thỏa mãn** vì $0 \le 0, 2 \le 3, 0 \le 0, 0 \le 1$).
  - Chọn **$P_2$** thực hiện và giải phóng tài nguyên:

    $$\text{Work} = (0, 3, 0, 1) + (3, 1, 2, 1) = (3, 4, 2, 2)$$

    $$\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{TRUE}, \text{FALSE}, \text{FALSE}]$$

- **Vòng lặp 2:** Duyệt các tiến trình còn $\text{Finish}[i] == \text{FALSE}$ ($P_0, P_1, P_3, P_4$):
  - $P_0$: $\text{Need}[0] = (2, 1, 0, 3) \not\le (3, 4, 2, 2)$ (thiếu $R_3$: $3 > 2$).
  - $P_1$: $\text{Need}[1] = (1, 0, 0, 1) \le (3, 4, 2, 2)$ (**thỏa mãn** vì $1 \le 3, 0 \le 4, 0 \le 2, 1 \le 2$).
  - Chọn **$P_1$** thực hiện và giải phóng tài nguyên:

    $$\text{Work} = (3, 4, 2, 2) + (2, 2, 1, 0) = (5, 6, 3, 2)$$

    $$\text{Finish} = [\text{FALSE}, \text{TRUE}, \text{TRUE}, \text{FALSE}, \text{FALSE}]$$

- **Vòng lặp 3:** Duyệt các tiến trình còn $\text{Finish}[i] == \text{FALSE}$ ($P_0, P_3, P_4$):
  - $P_0$: $\text{Need}[0] = (2, 1, 0, 3) \not\le (5, 6, 3, 2)$ (thiếu $R_3$: $3 > 2$).
  - $P_3$: $\text{Need}[3] = (4, 1, 0, 2) \le (5, 6, 3, 2)$ (**thỏa mãn** vì $4 \le 5, 1 \le 6, 0 \le 3, 2 \le 2$).
  - Chọn **$P_3$** thực hiện và giải phóng tài nguyên:

    $$\text{Work} = (5, 6, 3, 2) + (0, 5, 1, 0) = (5, 11, 4, 2)$$

    $$\text{Finish} = [\text{FALSE}, \text{TRUE}, \text{TRUE}, \text{TRUE}, \text{FALSE}]$$

- **Vòng lặp 4:** Duyệt các tiến trình còn lại có $\text{Finish}[i] == \text{FALSE}$ ($P_0, P_4$):
  - $P_0$: $\text{Need}[0] = (2, 1, 0, 3) \not\le (5, 11, 4, 2)$ (không đủ $R_3$: $3 > 2$).
  - $P_4$: $\text{Need}[4] = (2, 1, 1, 3) \not\le (5, 11, 4, 2)$ (không đủ $R_3$: $3 > 2$).
  - Không còn tiến trình nào thỏa mãn điều kiện $\text{Need}[i] \le \text{Work}$.

Bảng tóm tắt vết chạy của thuật toán:

| Bước | Tiến trình xét / chọn | Điều kiện $\text{Need}[i] \le \text{Work}$ | $\text{Work}$ sau bước | $\text{Finish}$ ($P_0, P_1, P_2, P_3, P_4$) |
| :---: | :---: | :--- | :---: | :---: |
| 0 (Khởi tạo) | — | — | $(0, 3, 0, 1)$ | $[\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 1 | Chọn $P_2$ | $(0, 2, 0, 0) \le (0, 3, 0, 1)$ (Đúng) | $(3, 4, 2, 2)$ | $[\text{F}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 2 | Chọn $P_1$ | $(1, 0, 0, 1) \le (3, 4, 2, 2)$ (Đúng) | $(5, 6, 3, 2)$ | $[\text{F}, \text{T}, \text{T}, \text{F}, \text{F}]$ |
| 3 | Chọn $P_3$ | $(4, 1, 0, 2) \le (5, 6, 3, 2)$ (Đúng) | $(5, 11, 4, 2)$ | $[\text{F}, \text{T}, \text{T}, \text{T}, \text{F}]$ |
| 4 (Dừng) | Kiểm tra $P_0, P_4$ | $P_0: R_3\,(3 > 2)$; $P_4: R_3\,(3 > 2)$ (Đều sai) | $(5, 11, 4, 2)$ | $[\text{F}, \text{T}, \text{T}, \text{T}, \text{F}]$ |

*(Nhận xét thứ tự lựa chọn khác nếu có: Tại bước 1 chỉ có duy nhất $P_2$ thỏa mãn; tại bước 2 chỉ có duy nhất $P_1$ thỏa mãn; tại bước 3 chỉ có duy nhất $P_3$ thỏa mãn; nên mọi nhánh tìm kiếm đều dừng tại trạng thái $\text{Work} = (5, 11, 4, 2)$ với $P_0$ và $P_4$ chưa hoàn thành do cùng thiếu tài nguyên $R_3$).*

**Kết luận:** Do khi kết thúc thuật toán vẫn còn $\text{Finish}[0] = \text{FALSE}$ và $\text{Finish}[4] = \text{FALSE}$, nên **hệ thống KHÔNG ở trạng thái an toàn** và **không tồn tại chuỗi an toàn**.

---

### Câu 2 (4 điểm)

#### 1. Đề bài
1. Phân biệt 2 chiến lược quản lý bộ nhớ: phân đoạn và phân trang. Một hệ thống có bảng quản lý đoạn như sau:

| Segment | Base | Length |
| :---: | :---: | :---: |
| 0 | 1219 | 600 |
| 1 | 3300 | 14 |
| 2 | 90 | 100 |
| 3 | 2327 | 580 |
| 4 | 1952 | 96 |

Xác định địa chỉ vật lý tương ứng với các địa chỉ logic: $(3, 400)$, $(4, 112)$.

2. Một hệ thống có $16\text{ KB}$ bộ nhớ. Các tiến trình nạp và giải phóng khỏi bộ nhớ theo thứ tự sau:

| Thời điểm | Tiến trình | Kích thước | Yêu cầu |
| :---: | :---: | :---: | :--- |
| T0 | P1 | 7K | Nạp |
| T1 | P2 | 4K | Nạp |
| T2 | P1 | | Giải phóng |
| T3 | P3 | 3K | Nạp |
| T4 | P4 | 6K | Nạp |

Giả sử hệ thống sử dụng chiến lược phân chương động, lựa chọn vùng trống kiểu **First Fit**, **Buddy Allocation**. Mô tả trạng thái bộ nhớ tương ứng với 2 trường hợp trên khi kết thúc chuỗi yêu cầu trên, trong đó nêu rõ vị trí/lượng bộ nhớ được cấp phát cho các tiến trình, vị trí/lượng bộ nhớ tự do và các tiến trình phải chờ.

Xác định dung lượng bộ nhớ bị phân đoạn trong và phân đoạn ngoài (nếu có).

#### 2. Kiến thức sử dụng
- **Chương 3, mục 2.2 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`) — Chiến lược phân chương động (Dynamic Partitioning) & Thuật toán Buddy:**
  - Mục **54. Chiến lược 2: Phân chương động, First/Best/Worst Fit & Dồn bộ nhớ** và mục **55. Thuật toán cấp phát và hợp nhất Buddy System** trong `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`.
  - **First Fit:** Duyệt danh sách các vùng nhớ từ đầu bộ nhớ (địa chỉ thấp đến cao) và chọn **vùng trống đầu tiên** có kích thước lớn hơn hoặc bằng kích thước yêu cầu; phần dư (nếu có) tách thành một vùng trống nhỏ hơn. Khi giải phóng, vùng nhớ trả lại sẽ được hợp nhất với các vùng trống kề cận.
  - **Buddy Allocation:** Tổng bộ nhớ và mọi khối cấp phát đều có kích thước là lũy thừa của 2 ($2^k$). Với yêu cầu kích thước $s$ ($2^{k-1} < s \le 2^k$), hệ thống cấp một khối kích thước $2^k$: nếu đã có sẵn khối $2^k$ rỗi thì cấp ngay; nếu chưa có thì chia đôi liên tiếp khối lớn hơn nhỏ nhất hiện có thành 2 khối anh em (buddies) bằng nhau cho tới khi đạt kích thước $2^k$. Khi giải phóng, nếu khối buddy anh em của nó cũng đang rỗi thì lập tức hợp nhất (coalesce) thành khối gấp đôi.
  - **Phân mảnh trong (Internal Fragmentation) & Phân mảnh ngoài (External Fragmentation):**
    - *Phân mảnh trong:* Phần bộ nhớ nằm bên trong khối đã cấp phát cho tiến trình nhưng tiến trình không sử dụng hết.
    - *Phân mảnh ngoài:* Tổng dung lượng các vùng trống tự do đủ lớn để đáp ứng yêu cầu của tiến trình đang chờ, nhưng bị chia nhỏ thành các mảnh rời rạc không liên tục nên không cấp phát được (hoặc tổng các vùng trống rời rạc bị phân mảnh bên ngoài các vùng đã cấp phát).
- **Chương 3, mục 2.3 & 2.4 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`) — Chiến lược phân đoạn (Segmentation) & Chiến lược phân trang (Paging):**
  - Mục **56. Chiến lược 3: Phân đoạn (Segmentation) & Bảng quản lý đoạn**, mục **57. Quy trình kiểm tra & chuyển đổi địa chỉ phân đoạn `<s, d>`**, và mục **58. Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`** trong `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`.
  - Quy trình chuyển đổi địa chỉ phân đoạn $\langle s, d\rangle$: Kiểm tra $s < \text{STLR}$ (số lượng đoạn) $\rightarrow$ tra bảng đoạn lấy $(\text{Base}, \text{Length})$ tại mục $s$ $\rightarrow$ kiểm tra $0 \le d < \text{Length}$ (nếu $d \ge \text{Length}$ phát sinh ngắt lỗi truy nhập ngoài phạm vi đoạn — *Trap: addressing error*) $\rightarrow$ $\text{Địa chỉ vật lý} = \text{Base} + d$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Phân biệt Phân đoạn vs Phân trang & Tính địa chỉ vật lý):**
  - Kẻ bảng so sánh hệ thống theo các tiêu chí cốt lõi: quan điểm chia bộ nhớ, kích thước đơn vị chia, cấu trúc địa chỉ logic, bảng quản lý và phép chuyển đổi địa chỉ, phân mảnh trong/ngoài, khả năng chia sẻ và bảo vệ.
  - Với bài tập chuyển đổi địa chỉ: **bắt buộc kiểm tra điều kiện biên $0 \le d < \text{Length}$ trước khi cộng** $\text{Base} + d$; tuyệt đối không cộng mù dẫn tới sai ở địa chỉ $(4, 112)$.
- **Ý 2 (Mô phỏng First Fit & Buddy Allocation):**
  - Quy ước hệ trục địa chỉ của $16\text{ KB}$ bộ nhớ từ $0\text{K}$ đến $16\text{K}$ (dưới dạng nửa khoảng $[a, b)$ tính bằng KB).
  - Mô phỏng tuần tự từng mốc $T_0 \to T_1 \to T_2 \to T_3 \to T_4$ cho cả hai chiến lược, vẽ sơ đồ phân bố địa chỉ sau từng bước.
  - **Điểm bẫy quan trọng ở Buddy Allocation tại $T_3$:** Sau $T_2$, bộ nhớ có khối rỗi $[0, 8\text{K})$ (cỡ $8\text{K}$) và khối rỗi $[12\text{K}, 16\text{K})$ (cỡ $4\text{K}$). Tại $T_3$, $P_3$ yêu cầu $3\text{K}$ (cần khối cỡ $2^2 = 4\text{K}$). Vì hệ thống **đã có sẵn khối rỗi đúng cỡ $4\text{K}$** là $[12\text{K}, 16\text{K})$, thuật toán Buddy cấp thẳng khối này cho $P_3$ thay vì chẻ đôi khối $8\text{K}$ $[0, 8\text{K})$. Nhờ vậy tới $T_4$, $P_4$ yêu cầu $6\text{K}$ (cần khối $8\text{K}$) sẽ được nạp vào $[0, 8\text{K})$.
  - Lưu ý cách dùng thuật ngữ trong đề bài: đề viết *"phân đoạn trong và phân đoạn ngoài"* là cách dịch cũ của *phân mảnh trong (Internal fragmentation)* và *phân mảnh ngoài (External fragmentation)*. Khi trả lời cần giải thích rõ giá trị cho từng trường hợp.

#### 4. Lời giải chuẩn tự luận

**1. Phân biệt chiến lược Phân đoạn và chiến lược Phân trang; xác định địa chỉ vật lý:**

*a) Bảng phân biệt 2 chiến lược quản lý bộ nhớ Phân đoạn (Segmentation) và Phân trang (Paging):*

| Tiêu chí so sánh | Phân đoạn (Segmentation) | Phân trang (Paging) |
| :--- | :--- | :--- |
| **Góc nhìn & nguyên tắc chia** | Chia theo **cấu trúc logic tự nhiên** của chương trình theo quan điểm người dùng (đoạn mã chính, hàm/thủ tục, dữ liệu, ngăn xếp...). | Chia hoàn toàn theo **kích thước vật lý**, trong suốt với người dùng: bộ nhớ logic chia thành các **Trang (Pages)**, bộ nhớ vật lý chia thành các **Khung trang (Frames)**. |
| **Kích thước đơn vị chia** | **Không cố định**, thay đổi tùy theo độ dài từng đoạn logic của chương trình. | **Cố định và bằng nhau**, luôn là lũy thừa của $2$ (thường từ $512\text{ B}$ đến $16\text{ MB}$, phổ biến là $4\text{ KB}$). |
| **Địa chỉ logic** | Cặp 2 chiều $\langle s, d\rangle$: người dùng/trình biên dịch nhận thức rõ số hiệu đoạn $s$ và độ lệch $d$ trong đoạn. | Địa chỉ tuyến tính một chiều được phần cứng tự động tách thành $\langle p, d\rangle$: $m - n$ bit cao là số hiệu trang $p$, $n$ bit thấp là độ lệch $d$ (với kích thước trang $2^n$). |
| **Bảng ánh xạ & phép tính địa chỉ** | Dùng **Bảng quản lý đoạn (Segment Table)** lưu cặp $(\text{Base}, \text{Length})$. Phải kiểm tra $0 \le d < \text{Length}$, sau đó tính bằng phép cộng: $\text{ĐCVL} = \text{Base} + d$. | Dùng **Bảng trang (Page Table)** lưu số hiệu khung trang $f$. Không cần kiểm tra giới hạn theo từng trang vì mọi trang đều cố định; chuyển đổi bằng phép ghép bit: $\text{ĐCVL} = f \times \text{Kích thước trang} + d$. |
| **Hiện tượng phân mảnh** | Không bị phân mảnh trong, nhưng **bị phân mảnh ngoài** (do các đoạn kích thước khác nhau được nạp/giải phóng liên tục). | **Không bị phân mảnh ngoài**, nhưng **bị phân mảnh trong** ở trang cuối cùng của mỗi tiến trình (trung bình $\frac{1}{2}$ kích thước trang). |
| **Bảo vệ & chia sẻ** | Rất thuận tiện và tự nhiên vì mỗi đoạn tương ứng với một đơn vị logic có quyền truy cập riêng (chỉ đọc mã lệnh, đọc/ghi dữ liệu). | Có thể chia sẻ các trang mã thuần (`Reentrant code`), nhưng kém tự nhiên hơn do ranh giới trang cắt ngang không gian logic. |

*b) Xác định địa chỉ vật lý tương ứng với các địa chỉ logic:*

Hệ thống có bảng quản lý gồm 5 đoạn ($0, 1, 2, 3, 4$, tức $\text{STLR} = 5$).

- **Với địa chỉ logic $(3, 400)$:**
  - Số hiệu đoạn $s = 3 < 5$ (hợp lệ). Tra bảng quản lý đoạn tại $s = 3$ thu được: $\text{Base}_3 = 2327$, $\text{Length}_3 = 580$.
  - Kiểm tra độ lệch: $0 \le d = 400 < \text{Length}_3 = 580$ (**hợp lệ**).
  - Địa chỉ vật lý tương ứng là:

    $$\text{Địa chỉ vật lý} = \text{Base}_3 + d = 2327 + 400 = 2727$$

- **Với địa chỉ logic $(4, 112)$:**
  - Số hiệu đoạn $s = 4 < 5$ (hợp lệ). Tra bảng quản lý đoạn tại $s = 4$ thu được: $\text{Base}_4 = 1952$, $\text{Length}_4 = 96$.
  - Kiểm tra độ lệch: $d = 112 \ge \text{Length}_4 = 96$ (**vượt quá giới hạn đoạn 4**).
  - Kết luận: **Địa chỉ logic không hợp lệ**, hệ thống phát sinh lỗi truy nhập bộ nhớ ngoài phạm vi đoạn (*Trap: addressing error*) và **không tồn tại địa chỉ vật lý hợp lệ**.

---

**2. Mô phỏng cấp phát bộ nhớ $16\text{ KB}$ theo First Fit và Buddy Allocation:**

Quy ước địa chỉ bộ nhớ $16\text{ KB}$ trải dài liên tục từ vị trí $0\text{K}$ đến $16\text{K}$ (kí hiệu nửa khoảng $[a, b)$ tương ứng vùng từ $a\text{ KB}$ đến $b\text{ KB}$).

**Trường hợp A: Chiến lược phân chương động — lựa chọn vùng trống kiểu First Fit**

Diễn biến trạng thái bộ nhớ qua từng thời điểm:

- **Ban đầu:** 1 vùng trống duy nhất $[0\text{K}, 16\text{K})$ (kích thước $16\text{ KB}$).
- **Tại $T_0$ ($P_1$ yêu cầu nạp $7\text{K}$):** Vùng trống đầu tiên $[0\text{K}, 16\text{K})$ đủ lớn ($16\text{K} \ge 7\text{K}$). Cấp phát $7\text{K}$ đầu cho $P_1$.
  - Đã cấp: $P_1: [0\text{K}, 7\text{K})$ ($7\text{K}$).
  - Tự do: $[7\text{K}, 16\text{K})$ ($9\text{K}$).
- **Tại $T_1$ ($P_2$ yêu cầu nạp $4\text{K}$):** Vùng trống đầu tiên đủ lớn là $[7\text{K}, 16\text{K})$ ($9\text{K} \ge 4\text{K}$). Cấp phát $4\text{K}$ cho $P_2$.
  - Đã cấp: $P_1: [0\text{K}, 7\text{K})$ ($7\text{K}$); $P_2: [7\text{K}, 11\text{K})$ ($4\text{K}$).
  - Tự do: $[11\text{K}, 16\text{K})$ ($5\text{K}$).
- **Tại $T_2$ (Giải phóng $P_1$):** Vùng $[0\text{K}, 7\text{K})$ được thu hồi thành vùng trống (không kề với vùng trống $[11\text{K}, 16\text{K})$ vì bị $P_2$ ngăn cách).
  - Đã cấp: $P_2: [7\text{K}, 11\text{K})$ ($4\text{K}$).
  - Tự do: $[0\text{K}, 7\text{K})$ ($7\text{K}$) và $[11\text{K}, 16\text{K})$ ($5\text{K}$).
- **Tại $T_3$ ($P_3$ yêu cầu nạp $3\text{K}$):** Duyệt từ địa chỉ thấp lên cao, vùng trống **đầu tiên** đủ lớn là $[0\text{K}, 7\text{K})$ ($7\text{K} \ge 3\text{K}$). Cấp phát $3\text{K}$ đầu của vùng này cho $P_3$.
  - Đã cấp: $P_3: [0\text{K}, 3\text{K})$ ($3\text{K}$); $P_2: [7\text{K}, 11\text{K})$ ($4\text{K}$).
  - Tự do: $[3\text{K}, 7\text{K})$ ($4\text{K}$) và $[11\text{K}, 16\text{K})$ ($5\text{K}$).
- **Tại $T_4$ ($P_4$ yêu cầu nạp $6\text{K}$):** Các vùng trống hiện có là $[3\text{K}, 7\text{K})$ ($4\text{K} < 6\text{K}$) và $[11\text{K}, 16\text{K})$ ($5\text{K} < 6\text{K}$). Không có vùng trống liên tục nào $\ge 6\text{K}$ nên **$P_4$ phải chờ**.

Sơ đồ trạng thái bộ nhớ First Fit khi kết thúc ($T_4$):

```text
0K       3K         7K         11K         16K
+--------+----------+----------+-----------+
| P3 (3K)| Trống(4K)|  P2 (4K) | Trống(5K) |
+--------+----------+----------+-----------+
                                      Hàng đợi: P4 (6K)
```

Tổng kết trạng thái bộ nhớ (First Fit):
- **Vị trí / lượng bộ nhớ đã cấp phát:**
  - $P_3$: từ $0\text{K}$ đến $3\text{K}$ (lượng bộ nhớ $3\text{ KB}$).
  - $P_2$: từ $7\text{K}$ đến $11\text{K}$ (lượng bộ nhớ $4\text{ KB}$).
- **Vị trí / lượng bộ nhớ tự do:**
  - Vùng trống 1: từ $3\text{K}$ đến $7\text{K}$ (lượng bộ nhớ $4\text{ KB}$).
  - Vùng trống 2: từ $11\text{K}$ đến $16\text{K}$ (lượng bộ nhớ $5\text{ KB}$).
  - Tổng bộ nhớ tự do: $4 + 5 = 9\text{ KB}$.
- **Tiến trình phải chờ:** $P_4$ ($6\text{ KB}$).
- **Phân đoạn trong (phân mảnh trong):** **$0\text{ KB}$** (do phân chương động cấp phát đúng bằng kích thước tiến trình yêu cầu).
- **Phân đoạn ngoài (phân mảnh ngoài):** **$9\text{ KB}$** (gồm hai mảnh trống rời rạc $4\text{ KB}$ và $5\text{ KB}$; tổng dung lượng trống $9\text{ KB} > 6\text{ KB}$ nhưng không liên tục nên không nạp được $P_4$).

---

**Trường hợp B: Chiến lược phân chương động — Buddy Allocation**

Diễn biến trạng thái bộ nhớ qua từng thời điểm:

- **Ban đầu:** 1 khối trống kích thước $16\text{K}$ tại $[0\text{K}, 16\text{K})$.
- **Tại $T_0$ ($P_1$ yêu cầu nạp $7\text{K}$):** Lũy thừa của $2$ nhỏ nhất $\ge 7\text{K}$ là $2^3 = 8\text{K}$ (vì $4 < 7 \le 8$). Chưa có khối $8\text{K}$ rỗi nên tách đôi khối $[0\text{K}, 16\text{K})$ thành hai buddy $8\text{K}$: $[0\text{K}, 8\text{K})$ và $[8\text{K}, 16\text{K})$. Cấp khối $[0\text{K}, 8\text{K})$ cho $P_1$ (dùng $7\text{K}$, dư nội bộ $1\text{K}$).
  - Đã cấp: $P_1 \to [0\text{K}, 8\text{K})$ ($8\text{K}$ cấp, thực dùng $7\text{K}$).
  - Tự do: $[8\text{K}, 16\text{K})$ ($8\text{K}$).
- **Tại $T_1$ ($P_2$ yêu cầu nạp $4\text{K}$):** Lũy thừa của $2$ nhỏ nhất $\ge 4\text{K}$ là $2^2 = 4\text{K}$. Chưa có khối $4\text{K}$ rỗi nên tách đôi khối $[8\text{K}, 16\text{K})$ thành hai buddy $4\text{K}$: $[8\text{K}, 12\text{K})$ và $[12\text{K}, 16\text{K})$. Cấp khối $[8\text{K}, 12\text{K})$ cho $P_2$ (dùng $4\text{K}$, dư nội bộ $0\text{K}$).
  - Đã cấp: $P_1 \to [0\text{K}, 8\text{K})$ ($8\text{K}$); $P_2 \to [8\text{K}, 12\text{K})$ ($4\text{K}$).
  - Tự do: $[12\text{K}, 16\text{K})$ ($4\text{K}$).
- **Tại $T_2$ (Giải phóng $P_1$):** Khối $[0\text{K}, 8\text{K})$ được giải phóng. Khối buddy anh em của nó là $[8\text{K}, 16\text{K})$ hiện không rỗi toàn phần (vì $[8\text{K}, 12\text{K})$ đang cấp cho $P_2$) nên **không hợp nhất được**.
  - Đã cấp: $P_2 \to [8\text{K}, 12\text{K})$ ($4\text{K}$).
  - Tự do: $[0\text{K}, 8\text{K})$ ($8\text{K}$) và $[12\text{K}, 16\text{K})$ ($4\text{K}$).
- **Tại $T_3$ ($P_3$ yêu cầu nạp $3\text{K}$):** Lũy thừa của $2$ nhỏ nhất $\ge 3\text{K}$ là $2^2 = 4\text{K}$ (vì $2 < 3 \le 4$). Trong danh sách khối rỗi **đã có sẵn khối cỡ $4\text{K}$** là $[12\text{K}, 16\text{K})$, do đó theo đúng thuật toán Buddy Allocation hệ thống cấp ngay khối $[12\text{K}, 16\text{K})$ cho $P_3$ (không tách khối $8\text{K}$ $[0\text{K}, 8\text{K})$). Khối $[12\text{K}, 16\text{K})$ thực dùng $3\text{K}$, dư nội bộ $1\text{K}$.
  - Đã cấp: $P_2 \to [8\text{K}, 12\text{K})$ ($4\text{K}$); $P_3 \to [12\text{K}, 16\text{K})$ ($4\text{K}$, thực dùng $3\text{K}$).
  - Tự do: $[0\text{K}, 8\text{K})$ ($8\text{K}$).
- **Tại $T_4$ ($P_4$ yêu cầu nạp $6\text{K}$):** Lũy thừa của $2$ nhỏ nhất $\ge 6\text{K}$ là $2^3 = 8\text{K}$ (vì $4 < 6 \le 8$). Hiện có sẵn khối rỗi cỡ $8\text{K}$ là $[0\text{K}, 8\text{K})$, do đó cấp phát khối $[0\text{K}, 8\text{K})$ cho $P_4$ (thực dùng $6\text{K}$, dư nội bộ $2\text{K}$).

Sơ đồ trạng thái bộ nhớ Buddy Allocation khi kết thúc ($T_4$):

```text
0K                    8K          12K         16K
+---------------------+-----------+-----------+
| P4 (cấp 8K, dùng 6K)|  P2 (4K)  |P3(4K,d.3K)|
+---------------------+-----------+-----------+
                                      Hàng đợi: Rỗng
```

Tổng kết trạng thái bộ nhớ (Buddy Allocation):
- **Vị trí / lượng bộ nhớ đã cấp phát:**
  - $P_4$: từ $0\text{K}$ đến $8\text{K}$ (được cấp khối $8\text{ KB}$, tiến trình thực dùng $6\text{ KB}$).
  - $P_2$: từ $8\text{K}$ đến $12\text{K}$ (được cấp khối $4\text{ KB}$, tiến trình thực dùng $4\text{ KB}$).
  - $P_3$: từ $12\text{K}$ đến $16\text{K}$ (được cấp khối $4\text{ KB}$, tiến trình thực dùng $3\text{ KB}$).
- **Vị trí / lượng bộ nhớ tự do:** **$0\text{ KB}$** (toàn bộ $16\text{ KB}$ đã được phân bổ thành các khối cấp phát).
- **Tiến trình phải chờ:** **Không có** (cả $P_2, P_3, P_4$ đều đã được nạp vào bộ nhớ).
- **Phân đoạn trong (phân mảnh trong):**

  $$(8 - 6) + (4 - 4) + (4 - 3) = 2 + 0 + 1 = 3\text{ KB}$$

  *(gồm $2\text{ KB}$ dư trong khối của $P_4$ và $1\text{ KB}$ dư trong khối của $P_3$).*
- **Phân đoạn ngoài (phân mảnh ngoài):** **$0\text{ KB}$** (không còn vùng trống tự do nào bên ngoài các khối đã cấp và không có tiến trình nào phải chờ).

---

### Câu 3 (3 điểm)

#### 1. Đề bài
Trên hệ thống Linux, sử dụng người dùng `root`, đưa ra các câu lệnh để thực hiện các yêu cầu sau:
- Tạo ra người dùng `toantin1`, `toantin2` thuộc nhóm `toantin`.
- Tạo ra người dùng `toancoban1` thuộc nhóm `toancoban`.
- Tạo thư mục `toantin`, phân quyền để `toantin1` có thể đọc, ghi dữ liệu, `toantin2` chỉ đọc.
- Tạo thư mục `toancoban`, phân quyền để `toancoban1` có thể đọc, ghi dữ liệu.
- Giả thiết các người dùng, nhóm và thư mục trên đều chưa tồn tại trên hệ thống.

#### 2. Kiến thức sử dụng
- **Quản trị người dùng & nhóm trên Linux (ngoài giáo trình C1–C5, theo chuẩn thực hành Linux):**
  - `groupadd <ten_nhom>`: tạo một nhóm người dùng mới trên hệ thống.
  - `useradd -g <nhom_chinh> <ten_nguoi_dung>` (hoặc `useradd -m -g <nhom_chinh> <ten_nguoi_dung>` để tạo kèm thư mục cá nhân `/home/<ten_nguoi_dung>`): tạo tài khoản người dùng mới và gán nhóm chính cho người dùng đó.
- **Tạo thư mục & gán chủ sở hữu:**
  - `mkdir <ten_thu_muc>`: tạo thư mục mới.
  - `chown <nguoi_so_huu>:<nhom_so_huu> <doi_tuong>` (hoặc tách riêng `chown <nguoi_so_huu> <doi_tuong>` và `chgrp <nhom_so_huu> <doi_tuong>`): đổi chủ sở hữu (owner) và nhóm sở hữu (group) cho tệp hoặc thư mục.
- **Cơ chế phân quyền Linux (`chmod`):**
  - Quyền đối với một đối tượng chia làm 3 lớp: **User/Owner (`u`)**, **Group (`g`)**, **Others (`o`)**.
  - Ba bit quyền cơ bản và giá trị bát phân tương ứng:
    - `r` (read, giá trị $4$): với thư mục là quyền liệt kê danh sách tệp bên trong (`ls`).
    - `w` (write, giá trị $2$): với thư mục là quyền tạo mới, xóa hoặc đổi tên tệp/thư mục con bên trong.
    - `x` (execute/search, giá trị $1$): với **thư mục**, bit `x` là quyền đi vào thư mục (`cd`) và truy xuất inode các tệp bên trong (bắt buộc phải có bit `x` kèm theo `r`/`w` thì người dùng mới mở hoặc ghi được dữ liệu bên trong thư mục).

#### 3. Cách tiếp cận & xử lý bài toán
- **Thứ tự thực hiện bắt buộc:** Vì đề bài giả thiết người dùng, nhóm và thư mục đều chưa tồn tại, ta phải **tạo nhóm trước (`groupadd`) rồi mới tạo người dùng thuộc nhóm (`useradd -g`)**, sau đó tạo thư mục (`mkdir`), đổi chủ sở hữu/nhóm cho thư mục (`chown`), cuối cùng mới phân quyền (`chmod`).
- **Xử lý quan hệ giữa `toantin1` và `toantin2` trên thư mục `toantin`:**
  - Cả `toantin1` và `toantin2` đều nằm trong nhóm `toantin`. Để phân biệt quyền của `toantin1` (đọc, ghi) với `toantin2` (chỉ đọc), ta gán `toantin1` làm **chủ sở hữu (`u`)** của thư mục `toantin` và gán `toantin` làm **nhóm sở hữu (`g`)** của thư mục `toantin`.
  - Khi đó: lớp `u` áp dụng cho `toantin1` (cấp `rwx` = $7$), lớp `g` áp dụng cho các thành viên còn lại của nhóm `toantin` là `toantin2` (cấp `r-x` = $5$), và lớp `o` áp dụng cho người ngoài nhóm như `toancoban1` (cấp `---` = $0$ để bảo mật).
- **Lỗi dễ mất điểm:**
  - Quên tạo nhóm trước khi chạy `useradd -g` (sẽ báo lỗi nhóm không tồn tại).
  - Không đổi chủ sở hữu thư mục từ `root` sang `toantin1` và `toancoban1` (vì lệnh chạy dưới quyền `root` nên thư mục mới tạo mặc định thuộc về `root:root`, dẫn tới `toantin1` và `toancoban1` rơi vào nhóm `other` và không ghi được dữ liệu).
  - Thiếu giải thích vai trò bit `x` đối với thư mục khi đặt quyền `750` và `700`.

#### 4. Lời giải chuẩn tự luận

Dưới quyền quản trị `root`, thực hiện lần lượt các câu lệnh sau:

**Bước 1: Tạo các nhóm người dùng `toantin` và `toancoban`**

```bash
groupadd toantin
groupadd toancoban
```

*(Tạo hai nhóm mới trước khi gán người dùng vào nhóm.)*

**Bước 2: Tạo các người dùng thuộc nhóm tương ứng**

```bash
useradd -m -g toantin toantin1
useradd -m -g toantin toantin2
useradd -m -g toancoban toancoban1
```

- Giải thích:
  - `-g toantin`: chỉ định nhóm chính (*primary group*) của `toantin1` và `toantin2` là `toantin`.
  - `-g toancoban`: chỉ định nhóm chính của `toancoban1` là `toancoban`.
  - `-m`: tự động tạo thư mục cá nhân (`/home/toantin1`, `/home/toantin2`, `/home/toancoban1`); nếu đề không yêu cầu thư mục home có thể bỏ cờ `-m` thành `useradd -g ...`.

**Bước 3: Tạo thư mục `toantin` và phân quyền cho `toantin1`, `toantin2`**

```bash
mkdir toantin
chown toantin1:toantin toantin
chmod 750 toantin
```

- Giải thích chi tiết từng lệnh và từng bit quyền:
  1. `mkdir toantin`: tạo thư mục `toantin` (trong thư mục làm việc hiện tại; nếu muốn đặt tại thư mục gốc hệ thống thì dùng đường dẫn `/toantin`).
  2. `chown toantin1:toantin toantin` (tương đương chạy hai lệnh `chown toantin1 toantin` và `chgrp toantin toantin`): chuyển quyền sở hữu (`owner`) sang `toantin1` và nhóm sở hữu (`group`) sang `toantin`.
  3. `chmod 750 toantin` (hoặc viết theo dạng ký tự `chmod u=rwx,g=rx,o= toantin`), cho chuỗi quyền `drwxr-x---`:
     - **Lớp Owner (`u` = `toantin1`) = `7` (`rwx` = $4 + 2 + 1$):** Cho phép `toantin1` đọc danh sách nội dung (`r`), tạo/xóa/ghi dữ liệu (`w`) và đi vào thao tác bên trong thư mục (`x`).
     - **Lớp Group (`g` = `toantin`, áp dụng cho `toantin2`) = `5` (`r-x` = $4 + 0 + 1$):** Cho phép `toantin2` đi vào thư mục (`x`) và chỉ đọc/liệt kê dữ liệu (`r`), tuyệt đối không có quyền ghi/xóa/sửa (`w = 0`).
     - **Lớp Others (`o` = người dùng ngoài nhóm, như `toancoban1`) = `0` (`---`):** Không có quyền đọc, ghi hay truy cập thư mục `toantin`.
  - *(Lưu ý kỹ thuật về bit `x` trên thư mục: Với thư mục trong Linux, nếu không cấp bit `x` thì người dùng không thể `cd` vào hoặc mở tệp bên trong; do đó dù chỉ đọc cũng cần `r-x` (`5`) và đọc-ghi cần `rwx` (`7`).)*

**Bước 4: Tạo thư mục `toancoban` và phân quyền cho `toancoban1`**

```bash
mkdir toancoban
chown toancoban1:toancoban toancoban
chmod 700 toancoban
```

- Giải thích chi tiết từng lệnh và từng bit quyền:
  1. `mkdir toancoban`: tạo thư mục `toancoban`.
  2. `chown toancoban1:toancoban toancoban`: đặt `toancoban1` làm chủ sở hữu (`owner`) và `toancoban` làm nhóm sở hữu (`group`).
  3. `chmod 700 toancoban` (hoặc viết theo dạng ký tự `chmod u=rwx,g=,o= toancoban`), cho chuỗi quyền `drwx------`:
     - **Lớp Owner (`u` = `toancoban1`) = `7` (`rwx` = $4 + 2 + 1$):** Cho phép `toancoban1` đọc, ghi dữ liệu và truy cập bên trong thư mục `toancoban`.
     - **Lớp Group (`g`) = `0` (`---`) và Others (`o`) = `0` (`---`):** Ngăn các người dùng khác (như `toantin1`, `toantin2`) đọc, ghi hoặc truy cập vào thư mục `toancoban` theo nguyên tắc đặc quyền tối thiểu.

**Tổng hợp toàn bộ chuỗi lệnh hoàn chỉnh (chạy dưới quyền `root`):**

```bash
groupadd toantin
groupadd toancoban
useradd -m -g toantin toantin1
useradd -m -g toantin toantin2
useradd -m -g toancoban toancoban1
mkdir toantin
chown toantin1:toantin toantin
chmod 750 toantin
mkdir toancoban
chown toancoban1:toancoban toancoban
chmod 700 toancoban
```
