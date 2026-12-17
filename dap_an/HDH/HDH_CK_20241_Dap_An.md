# Đáp Án Chi Tiết — Kỳ 20241 (Đề 2) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20241.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 2 — Kỳ 20241 (`HDH_CK_20241.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
a) Phân biệt điều phối trưng dụng và điều phối không trưng dụng. Nêu tên hai thuật toán điều phối CPU không trưng dụng.
b) Cơ chế chuyển đổi địa chỉ trong chiến lược quản lý bộ nhớ kiểu phân trang.

#### 2. Kiến thức sử dụng
- **Chu kỳ CPU – I/O và Điều phối Có trưng dụng vs Không trưng dụng — Chương 2, Mục 3.1 & 3.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 28 (*Chu kỳ CPU–I/O & Điều phối Có trưng dụng vs Không trưng dụng*), Mục 30 (*Điều phối FCFS*) & Mục 31 (*Điều phối Công việc ngắn nhất trước (SJF & SRTF)*):**
  - Bộ điều phối CPU (CPU Scheduler) ra quyết định chuyển đổi tiến trình chạy trên CPU trong $4$ trường hợp chuyển trạng thái:
    1. Tiến trình chuyển từ `Running` sang `Waiting` (ví dụ: yêu cầu vào/ra I/O hoặc chờ sự kiện).
    2. Tiến trình chuyển từ `Running` sang `Ready` (ví dụ: hết lượng tử thời gian hoặc xuất hiện ngắt).
    3. Tiến trình chuyển từ `Waiting` sang `Ready` (ví dụ: hoàn tất thao tác vào/ra I/O).
    4. Tiến trình kết thúc thực hiện (`Terminated`).
  - **Điều phối không trưng dụng / Độc quyền (*Non-preemptive Scheduling*):** Quyết định điều phối chỉ xảy ra ở trường hợp (1) và (4).
  - **Điều phối có trưng dụng / Không độc quyền (*Preemptive Scheduling*):** Quyết định điều phối xảy ra ở cả trường hợp (2) và (3) (bên cạnh (1) và (4)).
- **Chiến lược Phân trang (Paging) & Ánh xạ địa chỉ $\langle p, d \rangle$ — Chương 3, Mục 2.4 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 58 (*Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`*) & Mục 59 (*Bộ đệm TLB, Thời gian truy nhập hiệu dụng (EAT) và Phân trang 2 mức*):**
  - Không gian địa chỉ logic chia thành các **trang (*pages*)** kích thước $S_{\text{trang}} = 2^n$, bộ nhớ vật lý chia thành các **khung trang (*frames*)** cùng kích thước $2^n$.
  - Địa chỉ logic gồm cặp $\langle p, d \rangle$, trong đó $p$ là số hiệu trang dùng làm chỉ số tra **Bảng trang (*Page Table*)** để lấy số hiệu khung trang vật lý $f$, còn $d$ là độ lệch trong trang được giữ nguyên để tạo địa chỉ vật lý $f \times 2^n + d$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Xuất phát từ $4$ tình huống kích hoạt bộ điều phối CPU trong giáo trình HUST để định nghĩa rành mạch hai cơ chế (chỉ xảy ra ở (1), (4) vs. xảy ra ở cả (2), (3)), sau đó kẻ bảng đối chiếu các tiêu chí thực tế (cưỡng bức thu hồi CPU, chi phí chuyển ngữ cảnh, vấn đề đồng bộ dữ liệu chia sẻ, thời gian đáp ứng) và nêu đúng tên hai thuật toán không trưng dụng kinh điển (`FCFS`, `SJF` không trưng dụng).
- **Ý (b):** Trình bày đầy đủ khái niệm trang/khung trang, cấu trúc tách bit của địa chỉ logic $m$ bit với trang $2^n$ bytes, sơ đồ khối chuyển đổi phần cứng `MMU`, quy trình $4$ bước ánh xạ và công thức tính địa chỉ vật lý (kèm chú ý về bộ đệm nhanh `TLB`).
- **Lỗi dễ mất điểm:** Nhầm `SRTF` hoặc `Round Robin` là không trưng dụng; hoặc ở ý (b) chỉ viết công thức $f \times S_{\text{trang}} + d$ mà thiếu giải thích cấu trúc địa chỉ $\langle p, d \rangle$, cách tách bit và vai trò Bảng trang (`Page Table`).

#### 4. Lời giải chuẩn tự luận

**a) Phân biệt điều phối trưng dụng và điều phối không trưng dụng; nêu tên hai thuật toán điều phối CPU không trưng dụng:**

**1. Cơ sở phân loại theo $4$ thời điểm ra quyết định điều phối CPU:**

Trong quá trình thực hiện, một tiến trình luân phiên qua các chu kỳ CPU (*CPU burst*) và vào/ra (*I/O burst*). Bộ điều phối CPU được kích hoạt khi có một trong $4$ sự kiện chuyển trạng thái sau:
1. Tiến trình đang chạy chuyển từ trạng thái `Running` sang `Waiting` (chẳng hạn do yêu cầu đọc/ghi I/O hoặc gọi lời gọi chờ sự kiện).
2. Tiến trình đang chạy chuyển từ trạng thái `Running` sang `Ready` (chẳng hạn khi xuất hiện ngắt định thời hết lượng tử thời gian).
3. Tiến trình chuyển từ trạng thái `Waiting` sang `Ready` (khi thao tác vào/ra hoàn tất và tiến trình sẵn sàng chạy tiếp).
4. Tiến trình hoàn thành công việc và kết thúc (`Terminated`).

- **Điều phối không trưng dụng / Độc quyền (*Non-preemptive Scheduling*):** Việc điều phối chỉ xảy ra tại hai thời điểm **(1) và (4)**. Một khi CPU đã được cấp cho tiến trình nào thì tiến trình đó nắm giữ CPU liên tục cho tới khi tự nguyện giải phóng CPU (do chờ I/O hoặc kết thúc). Hệ điều hành không cưỡng bức thu hồi CPU giữa chừng.
- **Điều phối có trưng dụng / Không độc quyền (*Preemptive Scheduling*):** Việc điều phối xảy ra tại **cả bốn thời điểm (1), (2), (3) và (4)**. Khi một tiến trình đang chạy nhưng hết lượng tử thời gian cho phép, hoặc có một tiến trình khác có độ ưu tiên cao hơn / thời gian còn lại ngắn hơn vừa chuyển sang trạng thái `Ready`, hệ điều hành có quyền cưỡng bức thu hồi CPU khỏi tiến trình hiện tại để cấp cho tiến trình kia.

**2. Bảng phân biệt chi tiết:**

| Tiêu chí so sánh | Điều phối không trưng dụng (*Non-preemptive*) | Điều phối có trưng dụng (*Preemptive*) |
| :--- | :--- | :--- |
| **Thời điểm kích hoạt điều phối** | Chỉ ở trường hợp **(1)** (`Running` $\to$ `Waiting`) và **(4)** (`Terminated`). | Ở cả **(1)**, **(2)** (`Running` $\to$ `Ready`), **(3)** (`Waiting` $\to$ `Ready`) và **(4)**. |
| **Quyền thu hồi CPU** | Không cưỡng bức thu hồi; tiến trình tự nguyện nhường CPU. | Hệ điều hành chủ động ngắt và thu hồi CPU của tiến trình đang chạy. |
| **Chi phí chuyển ngữ cảnh (*Context Switch*)** | Thấp hơn do ít lần chuyển đổi tiến trình giữa chừng. | Cao hơn vì xảy ra chuyển ngữ cảnh thường xuyên hơn. |
| **Vấn đề tranh chấp dữ liệu dùng chung** | Ít phức tạp hơn vì tiến trình đang thao tác dữ liệu trong nhân khó bị cắt ngang bất ngờ (trừ khi tự chờ I/O). | Phức tạp hơn: đòi hỏi cơ chế đồng bộ chặt chẽ (Mutex, Semaphore, tắt ngắt trong đoạn găng) khi tiến trình bị trưng dụng lúc đang cập nhật dữ liệu chung. |
| **Thời gian đáp ứng (*Response Time*)** | Kém với hệ tương tác; dễ xảy ra hiện tượng tiến trình dài độc chiếm CPU làm các tiến trình ngắn phải chờ lâu (*Convoy effect*). | Tốt và linh hoạt, phù hợp với hệ điều hành chia sẻ thời gian (*Time-sharing*) và hệ thời gian thực (*Real-time*). |

**3. Hai thuật toán điều phối CPU không trưng dụng:**

1. **Thuật toán Đến trước – Phục vụ trước (`FCFS` — *First-Come, First-Served*):** Tiến trình nào gửi yêu cầu CPU trước (vào hàng đợi `Ready` trước) sẽ được cấp phát CPU trước và giữ CPU cho đến khi kết thúc chu kỳ CPU hiện tại.
2. **Thuật toán Công việc ngắn nhất trước (`SJF` không trưng dụng — *Non-preemptive Shortest-Job-First*):** Khi CPU rỗi, hệ điều hành chọn tiến trình đã có mặt trong hàng đợi `Ready` có thời gian xử lý CPU tiếp theo nhỏ nhất và cho chạy liên tục đến khi hoàn thành chu kỳ CPU (khác với biến thể có trưng dụng `SRTF`).

*(Ngoài ra, thuật toán Điều phối theo độ ưu tiên dạng không trưng dụng — Non-preemptive Priority Scheduling — cũng thuộc nhóm không trưng dụng).*

---

**b) Cơ chế chuyển đổi địa chỉ trong chiến lược quản lý bộ nhớ kiểu phân trang:**

**1. Nguyên lý tổ chức bộ nhớ phân trang (*Paging*):**
- Bộ nhớ vật lý được chia thành các khối cố định, kích thước bằng nhau gọi là **khung trang (*frames*)** (hay trang vật lý).
- Không gian địa chỉ logic của mỗi tiến trình cũng được chia thành các khối có kích thước đúng bằng kích thước khung trang, gọi là **trang (*pages*)** (hay trang logic).
- Kích thước mỗi trang luôn là lũy thừa của $2$: $S_{\text{trang}} = 2^n$ bytes (hoặc đơn vị địa chỉ).
- Hệ điều hành duy trì cho mỗi tiến trình một **Bảng trang (*Page Table*)** (được trỏ tới bởi thanh ghi cơ sở bảng trang `PTBR` trong `MMU`), trong đó mục thứ $p$ lưu số hiệu khung trang vật lý $f$ hiện đang chứa trang logic $p$ (kèm các bit điều khiển/bảo vệ như bit hợp lệ `valid-invalid`).

**2. Cấu trúc địa chỉ logic $\langle p, d \rangle$:**

Nếu không gian địa chỉ logic có độ dài $m$ bit (tức $2^m$ địa chỉ) và kích thước mỗi trang là $2^n$ đơn vị, thì mỗi địa chỉ logic gồm $m$ bit được tách thành $2$ thành phần:
- **$p$ (Số hiệu trang logic — *Page number*):** gồm $m - n$ bit cao nhất, xác định vị trí trang trong không gian logic (có tối đa $2^{m-n}$ trang). Về mặt số học: $p = \lfloor \text{Địa chỉ logic} / 2^n \rfloor$.
- **$d$ (Độ lệch trong trang — *Page offset*):** gồm $n$ bit thấp nhất, xác định vị trí tương đối của từ/byte nhớ bên trong trang đó ($0 \le d < 2^n$). Về mặt số học: $d = \text{Địa chỉ logic} \bmod 2^n$.

**3. Sơ đồ và quy trình $4$ bước chuyển đổi địa chỉ của `MMU`:**

```text
  CPU phát sinh              Bảng trang (Page Table)
  Địa chỉ logic              +-------+-------+
  +------+------+            | Trang | Khung |
  |  p   |  d   | ---(p)---> |  ...  |  ...  |
  +------+------+            |   p   |   f   | ---(f)---+
         |                   +-------+-------+          |
         |                                              v
         +--------------------(giữ nguyên d)------> +-------+------+
                                                    |   f   |  d   |  --> Bộ nhớ vật lý (RAM)
                                                    +-------+------+
                                                    Địa chỉ vật lý
```

- **Bước 1 (Tách địa chỉ logic):** Phần cứng quản lý bộ nhớ (`MMU`) tách địa chỉ logic do CPU phát sinh thành cặp $\langle p, d \rangle$ ($m - n$ bit cao là $p$, $n$ bit thấp là $d$).
- **Bước 2 (Tra bảng trang):** `MMU` dùng số hiệu trang $p$ làm chỉ số tra vào Bảng trang (*Page Table*) của tiến trình đang chạy (thường kết hợp tìm trước trong bộ đệm kết hợp tốc độ cao `TLB` — *Translation Look-aside Buffer* để tăng tốc độ; nếu *TLB miss* mới đọc bảng trang trong RAM) để lấy ra **số hiệu khung trang vật lý $f$** tương ứng (đồng thời kiểm tra tính hợp lệ của trang).
- **Bước 3 (Bảo toàn độ lệch):** Độ lệch $d$ trong trang logic đúng bằng độ lệch trong khung trang vật lý vì trang và khung trang có cùng kích thước $2^n$, nên $d$ được giữ nguyên không đổi.
- **Bước 4 (Tổng hợp địa chỉ vật lý):** Ghép chuỗi bit biểu diễn số hiệu khung trang vật lý $f$ vào phần bit cao và $n$ bit của độ lệch $d$ vào phần bit thấp để tạo thành địa chỉ vật lý hoàn chỉnh. Biểu thức giá trị tuyến tính là:

$$\text{Địa chỉ vật lý} = f \times S_{\text{trang}} + d = f \times 2^n + d$$

---

### Câu 2 (2đ)

#### 1. Đề bài
a) Giả sử địa chỉ có độ dài $12$ bit và bộ nhớ địa chỉ chia thành các trang có kích thước $256$ với bảng quản lý trang (PCB):

| Số hiệu trang logic | Số hiệu trang vật lý |
| :---: | :---: |
| $0$ | $13$ |
| $1$ | $3$ |
| $2$ | $12$ |
| $3$ | $0$ |

Sử dụng cơ chế chuyển đổi địa chỉ, xác định địa chỉ vật lý tương ứng với các địa chỉ logic sau: $(3, 2)$, $(2, 122)$.

b) Cho hệ thống có bộ nhớ $64\text{K}$. Các tiến trình yêu cầu bộ nhớ theo thứ tự: $P_1$ yêu cầu $6\text{K}$, $P_2$ yêu cầu $17\text{K}$, $P_3$ yêu cầu $2\text{K}$, $P_4$ yêu cầu $15\text{K}$. Vẽ sơ đồ mô tả hiện trạng bộ nhớ hệ thống với các yêu cầu cấp phát trên sử dụng chiến lược **Buddy Allocation**.

Hệ thống có phân đoạn không? Xác định kích thước bộ nhớ phân đoạn (nếu có).

#### 2. Kiến thức sử dụng
- **Phân trang & chuyển đổi địa chỉ $\langle p, d \rangle$ — Chương 3, Mục 2.4 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 58 (*Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`*):**
  - Kích thước trang $S_{\text{trang}} = 2^n \Rightarrow$ số bit offset là $n$, số bit số hiệu trang là $m - n$.
  - Địa chỉ vật lý $= f \times S_{\text{trang}} + d$ (hoặc ghép bit giữa $f$ và $n$ bit của $d$).
- **Chiến lược phân chương động & Thuật toán Buddy Allocation — Chương 3, Mục 2.2 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 54 (*Chiến lược 2: Phân chương động*) & Mục 55 (*Thuật toán cấp phát và hợp nhất Buddy System*):**
  - Mọi khối cấp phát trong Buddy System đều có kích thước là lũy thừa của $2$ ($2^k$). Với yêu cầu kích thước $s$, chọn $k$ nhỏ nhất sao cho $2^{k-1} < s \le 2^k$ để cấp một khối cỡ $2^k$.
  - Nếu đã có sẵn khối rỗi đúng kích thước $2^k$ thì cấp ngay (ưu tiên khối có địa chỉ thấp hơn nếu có nhiều khối cùng cỡ); nếu chưa có thì chia đôi liên tiếp khối rỗi lớn hơn nhỏ nhất hiện có thành $2$ khối anh em (*buddies*) bằng nhau cho đến khi thu được khối cỡ $2^k$.
  - **Thuật ngữ "phân đoạn" trong câu hỏi Buddy Allocation:** Theo cách dùng từ trong các đề thi Hệ điều hành HUST, *"phân đoạn trong"* và *"phân đoạn ngoài"* chính là **phân mảnh trong (*Internal Fragmentation*)** và **phân mảnh ngoài (*External Fragmentation*)** (không phải chiến lược Segmentation):
    - *Phân mảnh trong:* phần bộ nhớ dư nằm bên trong khối $2^k$ đã cấp cho tiến trình nhưng tiến trình không sử dụng hết, bằng $\sum (2^k - s_i)$.
    - *Phân mảnh ngoài:* tổng các vùng trống rời rạc không đủ cấp phát liên tục cho một tiến trình đang phải chờ (nếu mọi tiến trình đều được cấp phát hết thì không có tiến trình bị từ chối do phân mảnh ngoài; đồng thời cần chỉ rõ các khối trống còn lại nếu chưa hợp nhất được).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):**
  - Quy đổi kích thước trang $256 = 2^8 \Rightarrow n = 8$ bit cho $d$, và $12 - 8 = 4$ bit cao cho $p$.
  - Kiểm tra điều kiện hợp lệ: $p \in \{0, 1, 2, 3\}$ có trong bảng trang và $0 \le d < 256$.
  - Tính kết quả theo **cả hai cách** (công thức số học $f \times 256 + d$ và ghép chuỗi bit nhị phân $12$ bit) để đảm bảo chặt chẽ tuyệt đối.
- **Ý (b):**
  - Quy đổi từng yêu cầu sang kích thước khối $2^k$: $P_1(6\text{K} \to 8\text{K})$, $P_2(17\text{K} \to 32\text{K})$, $P_3(2\text{K} \to 2\text{K})$, $P_4(15\text{K} \to 16\text{K})$.
  - Theo dõi chính xác vị trí nửa khoảng $[a, b)$ của từng khối qua từng bước: chú ý khi $P_2$ cần $32\text{K}$ thì cấp luôn khối $[32\text{K}, 64\text{K})$ có sẵn; khi $P_3$ cần $2\text{K}$ thì chẻ khối rỗi nhỏ hơn nhỏ nhất là $[8\text{K}, 16\text{K})$ (không chẻ khối $16\text{K}$ $[16\text{K}, 32\text{K})$); nhờ đó khi $P_4$ cần $15\text{K}$ ($16\text{K}$), khối $[16\text{K}, 32\text{K})$ vẫn nguyên vẹn để cấp ngay cho $P_4$.
  - Khi kết luận phần "phân đoạn", giải thích rõ sự tương ứng thuật ngữ ("phân đoạn" = phân mảnh), tính chính xác phân mảnh trong $= 18\text{K}$, và phân tích rõ ràng hai góc nhìn của phân mảnh ngoài (không có tiến trình nào phải chờ $\Rightarrow 0\text{K}$; đồng thời chỉ rõ còn $6\text{K}$ bộ nhớ trống gồm $2\text{K} + 4\text{K}$ bị chia tách do khác kích thước buddy).

#### 4. Lời giải chuẩn tự luận

**a) Xác định địa chỉ vật lý tương ứng với các địa chỉ logic $(3, 2)$ và $(2, 122)$:**

- Độ dài địa chỉ logic là $m = 12$ bit.
- Kích thước mỗi trang là $S_{\text{trang}} = 256 = 2^8$ đơn vị địa chỉ, nên phần độ lệch trong trang $d$ chiếm $n = 8$ bit thấp (giá trị hợp lệ $0 \le d \le 255$), còn phần số hiệu trang $p$ chiếm $m - n = 12 - 8 = 4$ bit cao.
- Công thức chuyển đổi địa chỉ:

$$\text{Địa chỉ vật lý} = f \times S_{\text{trang}} + d = f \times 256 + d$$

trong đó $f$ là số hiệu trang vật lý (khung trang) tra được từ bảng quản lý trang ứng với $p$.

**1. Với địa chỉ logic $(3, 2)$:**
- Số hiệu trang logic $p = 3$ (có trong bảng trang), độ lệch $d = 2$ (thỏa mãn $0 \le 2 < 256$, hợp lệ).
- Tra bảng quản lý trang tại $p = 3$, ta được số hiệu trang vật lý $f = 0$.
- Tính địa chỉ vật lý theo giá trị thập phân:

$$\text{Địa chỉ vật lý} = 0 \times 256 + 2 = 2$$

- Kiểm chứng bằng ghép bit nhị phân $12$ bit:
  - $f = 0 = 0000_2$ ($4$ bit cao)
  - $d = 2 = 00000010_2$ ($8$ bit thấp)
  - Ghép lại: $0000\,00000010_2 = 2_{10}$ (tức cặp $\langle f, d \rangle = (0, 2)$).

**2. Với địa chỉ logic $(2, 122)$:**
- Số hiệu trang logic $p = 2$ (có trong bảng trang), độ lệch $d = 122$ (thỏa mãn $0 \le 122 < 256$, hợp lệ).
- Tra bảng quản lý trang tại $p = 2$, ta được số hiệu trang vật lý $f = 12$.
- Tính địa chỉ vật lý theo giá trị thập phân:

$$\text{Địa chỉ vật lý} = 12 \times 256 + 122 = 3072 + 122 = 3194$$

- Kiểm chứng bằng ghép bit nhị phân $12$ bit:
  - $f = 12 = 1100_2$ ($4$ bit cao)
  - $d = 122 = 01111010_2$ ($8$ bit thấp)
  - Ghép lại: $1100\,01111010_2 = 3194_{10}$ (tức cặp $\langle f, d \rangle = (12, 122)$).

---

**b) Mô phỏng cấp phát bộ nhớ $64\text{K}$ theo chiến lược Buddy Allocation và xác định phân đoạn (phân mảnh):**

Quy ước không gian bộ nhớ $64\text{K}$ trải dài trên đoạn địa chỉ $[0\text{K}, 64\text{K})$. Diễn biến chia khối và cấp phát qua từng yêu cầu như sau:

1. **Ban đầu:** Hệ thống có $1$ khối trống duy nhất $[0\text{K}, 64\text{K})$ kích thước $64\text{K}$.

```text
[                            Trống 64K [0, 64)                             ]
```

2. **Yêu cầu $P_1 = 6\text{K}$:**
   - Lũy thừa của $2$ nhỏ nhất $\ge 6\text{K}$ là $2^3 = 8\text{K}$ (vì $4\text{K} < 6\text{K} \le 8\text{K}$).
   - Chưa có khối $8\text{K}$ rỗi nên hệ thống tách đôi liên tiếp khối $[0\text{K}, 64\text{K})$:
     - Tách $64\text{K} \to [0\text{K}, 32\text{K})$ ($32\text{K}$) và $[32\text{K}, 64\text{K})$ ($32\text{K}$).
     - Tách $[0\text{K}, 32\text{K}) \to [0\text{K}, 16\text{K})$ ($16\text{K}$) và $[16\text{K}, 32\text{K})$ ($16\text{K}$).
     - Tách $[0\text{K}, 16\text{K}) \to [0\text{K}, 8\text{K})$ ($8\text{K}$) và $[8\text{K}, 16\text{K})$ ($8\text{K}$).
   - Cấp khối $[0\text{K}, 8\text{K})$ ($8\text{K}$) cho **$P_1$** (thực dùng $6\text{K}$, dư nội bộ $2\text{K}$).
   - Các khối rỗi còn lại: $[8\text{K}, 16\text{K})$ ($8\text{K}$), $[16\text{K}, 32\text{K})$ ($16\text{K}$), $[32\text{K}, 64\text{K})$ ($32\text{K}$).

```text
0K      8K        16K             32K                             64K
+-------+---------+---------------+-------------------------------+
| P1(6K)|Trống(8K)|  Trống (16K)  |          Trống (32K)          |
| / 8K  |         |               |                               |
+-------+---------+---------------+-------------------------------+
```

3. **Yêu cầu $P_2 = 17\text{K}$:**
   - Lũy thừa của $2$ nhỏ nhất $\ge 17\text{K}$ là $2^5 = 32\text{K}$ (vì $16\text{K} < 17\text{K} \le 32\text{K}$).
   - Trong danh sách khối rỗi đã có sẵn khối cỡ $32\text{K}$ là $[32\text{K}, 64\text{K})$, do đó cấp ngay khối $[32\text{K}, 64\text{K})$ ($32\text{K}$) cho **$P_2$** (thực dùng $17\text{K}$, dư nội bộ $15\text{K}$).
   - Các khối rỗi còn lại: $[8\text{K}, 16\text{K})$ ($8\text{K}$) và $[16\text{K}, 32\text{K})$ ($16\text{K}$).

```text
0K      8K        16K             32K                             64K
+-------+---------+---------------+-------------------------------+
| P1(6K)|Trống(8K)|  Trống (16K)  |           P2 (17K)            |
| / 8K  |         |               |            / 32K              |
+-------+---------+---------------+-------------------------------+
```

4. **Yêu cầu $P_3 = 2\text{K}$:**
   - Lũy thừa của $2$ nhỏ nhất $\ge 2\text{K}$ là $2^1 = 2\text{K}$.
   - Chưa có khối $2\text{K}$ rỗi; khối rỗi nhỏ nhất đủ lớn là $[8\text{K}, 16\text{K})$ ($8\text{K}$). Hệ thống tách đôi liên tiếp khối này:
     - Tách $[8\text{K}, 16\text{K}) \to [8\text{K}, 12\text{K})$ ($4\text{K}$) và $[12\text{K}, 16\text{K})$ ($4\text{K}$).
     - Tách $[8\text{K}, 12\text{K}) \to [8\text{K}, 10\text{K})$ ($2\text{K}$) và $[10\text{K}, 12\text{K})$ ($2\text{K}$).
   - Cấp khối $[8\text{K}, 10\text{K})$ ($2\text{K}$) cho **$P_3$** (thực dùng $2\text{K}$, dư nội bộ $0\text{K}$).
   - Các khối rỗi còn lại: $[10\text{K}, 12\text{K})$ ($2\text{K}$), $[12\text{K}, 16\text{K})$ ($4\text{K}$), $[16\text{K}, 32\text{K})$ ($16\text{K}$).

```text
0K      8K   10K  12K    16K             32K                             64K
+-------+----+----+------+---------------+-------------------------------+
| P1(6K)| P3 |Tr. | Tr.  |  Trống (16K)  |           P2 (17K)            |
| / 8K  |2/2K|(2K)| (4K) |               |            / 32K              |
+-------+----+----+------+---------------+-------------------------------+
```

5. **Yêu cầu $P_4 = 15\text{K}$:**
   - Lũy thừa của $2$ nhỏ nhất $\ge 15\text{K}$ là $2^4 = 16\text{K}$ (vì $8\text{K} < 15\text{K} \le 16\text{K}$).
   - Trong danh sách khối rỗi đã có sẵn khối cỡ $16\text{K}$ là $[16\text{K}, 32\text{K})$, do đó cấp ngay khối $[16\text{K}, 32\text{K})$ ($16\text{K}$) cho **$P_4$** (thực dùng $15\text{K}$, dư nội bộ $1\text{K}$).
   - Các khối rỗi còn lại: $[10\text{K}, 12\text{K})$ ($2\text{K}$) và $[12\text{K}, 16\text{K})$ ($4\text{K}$).

**Sơ đồ mô tả hiện trạng cuối cùng của bộ nhớ ($64\text{K}$):**

```text
0K      8K   10K  12K    16K             32K                             64K
+-------+----+----+------+---------------+-------------------------------+
| P1(6K)| P3 |Tr. | Tr.  |   P4 (15K)    |           P2 (17K)            |
| / 8K  |2/2K|(2K)| (4K) |    / 16K      |            / 32K              |
+-------+----+----+------+---------------+-------------------------------+
```

Bảng tổng hợp hiện trạng các khối bộ nhớ:

| Vùng địa chỉ | Kích thước khối | Trạng thái | Tiến trình thực dùng | Phần dư nội bộ |
| :---: | :---: | :--- | :---: | :---: |
| $[0\text{K}, 8\text{K})$ | $8\text{K}$ | Đã cấp cho $P_1$ | $6\text{K}$ | $8 - 6 = 2\text{K}$ |
| $[8\text{K}, 10\text{K})$ | $2\text{K}$ | Đã cấp cho $P_3$ | $2\text{K}$ | $2 - 2 = 0\text{K}$ |
| $[10\text{K}, 12\text{K})$ | $2\text{K}$ | Tự do (Trống) | — | — |
| $[12\text{K}, 16\text{K})$ | $4\text{K}$ | Tự do (Trống) | — | — |
| $[16\text{K}, 32\text{K})$ | $16\text{K}$ | Đã cấp cho $P_4$ | $15\text{K}$ | $16 - 15 = 1\text{K}$ |
| $[32\text{K}, 64\text{K})$ | $32\text{K}$ | Đã cấp cho $P_2$ | $17\text{K}$ | $32 - 17 = 15\text{K}$ |

**Xác định hiện tượng và kích thước bộ nhớ phân đoạn (phân mảnh):**

*(Lưu ý thuật ngữ: "phân đoạn" trong câu hỏi về Buddy Allocation tương ứng với **phân mảnh** — Internal/External Fragmentation).*

- **Hệ thống CÓ xảy ra phân đoạn trong (phân mảnh trong):** Vì chiến lược Buddy Allocation làm tròn kích thước yêu cầu lên lũy thừa của $2$ ($2^k$), các tiến trình không sử dụng hết toàn bộ khối đã cấp. Tổng kích thước bộ nhớ phân mảnh trong là:

$$\text{Phân mảnh trong} = (8 - 6) + (32 - 17) + (2 - 2) + (16 - 15) = 2 + 15 + 0 + 1 = 18\text{K}$$

- **Về phân đoạn ngoài (phân mảnh ngoài):**
  - Cả $4$ yêu cầu $P_1, P_2, P_3, P_4$ đều đã được cấp phát thành công, **không có tiến trình nào phải chờ** bị từ chối cấp phát, nên theo định nghĩa tiến trình chờ thì lượng **phân mảnh ngoài bằng $0\text{K}$**.
  - Tuy nhiên, phần bộ nhớ tự do còn lại là $2\text{K} + 4\text{K} = 6\text{K}$ (gồm hai khối $[10\text{K}, 12\text{K})$ và $[12\text{K}, 16\text{K})$) nằm ở hai danh sách kích thước khác nhau và **không thể hợp nhất** thành một khối buddy $8\text{K}$ (do khối anh em $[8\text{K}, 10\text{K})$ đang bị $P_3$ chiếm giữ). Vì vậy, nếu ngay sau đây có một tiến trình $P_5$ yêu cầu $5\text{K}$ hoặc $6\text{K}$ (cần khối buddy $8\text{K}$) thì dù tổng bộ nhớ trống là $6\text{K}$, hệ thống vẫn không thể cấp phát được (khi đó $6\text{K}$ này trở thành phân mảnh ngoài).

---

### Câu 3 (4đ)

#### 1. Đề bài
Cho hệ thống với $5$ tiến trình $P_0, P_1, P_2, P_3$ *(bảng dữ liệu gồm $5$ tiến trình $P_0, P_1, P_2, P_3, P_4$)* và $4$ tài nguyên $R_0, R_1, R_2, R_3$ với số tài nguyên lần lượt là $(3, 16, 15, 12)$. Trạng thái hệ thống được biểu diễn bằng thuật toán nhà băng như sau:

| Tiến trình | Allocation ($R_0, R_1, R_2, R_3$) | Max ($R_0, R_1, R_2, R_3$) |
| :---: | :---: | :---: |
| $P_0$ | $(0, 1, 1, 0)$ | $(0, 2, 1, 0)$ |
| $P_1$ | $(1, 2, 3, 1)$ | $(1, 6, 5, 2)$ |
| $P_2$ | $(1, 3, 6, 5)$ | $(2, 3, 6, 6)$ |
| $P_3$ | $(0, 6, 3, 2)$ | $(0, 6, 5, 2)$ |
| $P_4$ | $(0, 0, 1, 4)$ | $(0, 6, 5, 6)$ |

a) Hệ thống có an toàn không? Chỉ rõ chuỗi an toàn (nếu có).
b) Tại thời điểm tiếp theo, nếu $P_1$ yêu cầu thêm tài nguyên $(0, 2, 1, 0)$ thì yêu cầu có được cấp phát không?

#### 2. Kiến thức sử dụng
- **Phòng tránh bế tắc (*Deadlock Avoidance*) & Thuật toán Nhà băng (*Banker's Algorithm* — Dijkstra) — Chương 2, Mục 5.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 45 (*Trạng thái an toàn & Chuỗi an toàn*) & Mục 46 (*Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*):**
  - **Quan hệ bảo toàn tài nguyên:** Với vector tổng tài nguyên hệ thống $\text{Total} = (\text{Total}_0, \dots, \text{Total}_{m-1})$:

    $$\text{Available}[j] = \text{Total}[j] - \sum_{i=0}^{n-1} \text{Allocation}[i][j]$$

  - **Ma trận nhu cầu còn lại `Need`:**

    $$\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$$

  - **Thuật toán kiểm tra trạng thái an toàn `Safe()`:**
    1. Khởi tạo $\text{Work} = \text{Available}$ và $\text{Finish}[i] = \text{False}$ với mọi $i = 0, \dots, n-1$.
    2. Tìm chỉ số $i$ thỏa mãn $\text{Finish}[i] == \text{False}$ và $\text{Need}[i] \le \text{Work}$ (so sánh theo từng thành phần $j$). Nếu không tìm thấy $i$ nào, chuyển sang Bước 4.
    3. Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$, gán $\text{Finish}[i] = \text{True}$, ghi $P_i$ vào chuỗi an toàn rồi quay lại Bước 2.
    4. Nếu $\text{Finish}[i] == \text{True}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn**; ngược lại hệ thống **không an toàn**.
  - **Thuật toán xử lý yêu cầu cấp phát $\text{Request}_i$ của tiến trình $P_i$:**
    1. Kiểm tra $\text{Request}_i \le \text{Need}[i]$. Nếu sai, báo lỗi vượt quá mức khai báo tối đa.
    2. Kiểm tra $\text{Request}_i \le \text{Available}$. Nếu sai, $P_i$ phải chờ vì chưa đủ tài nguyên rỗi.
    3. Giả định cấp phát tạm thời:

       $$\text{Available}' = \text{Available} - \text{Request}_i, \quad \text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}_i, \quad \text{Need}'[i] = \text{Need}[i] - \text{Request}_i$$

       Chạy `Safe()` trên trạng thái giả định: nếu an toàn thì cấp phát chính thức; nếu không an toàn thì **hoàn trả (rollback)** trạng thái cũ và bắt buộc $P_i$ phải chờ.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận diện dữ liệu đề bài:** Đề cho tổng số tài nguyên hệ thống $\text{Total} = (3, 16, 15, 12)$ chứ **không** cho sẵn `Available`. Phải cộng tổng từng cột của `Allocation` (gồm đủ $5$ tiến trình $P_0, P_1, P_2, P_3, P_4$ — đề ghi thiếu tên $P_4$ ở dòng mô tả đầu nhưng bảng có đầy đủ $P_0 \dots P_4$) rồi lấy $\text{Total} - \sum \text{Allocation}$ để tìm `Available`.
- **Ý (a):** Tính bảng `Need = Max - Allocation`, sau đó chạy từng bước thuật toán `Safe()` theo vết `Work` và `Finish`, lập bảng tóm tắt các bước và nêu rõ chuỗi an toàn (đồng thời kiểm chứng $\text{Work}$ cuối bằng $\text{Total}$).
- **Ý (b):** Kiểm tra đủ hai điều kiện $\text{Request}_1 \le \text{Need}[1]$ và $\text{Request}_1 \le \text{Available}$, cập nhật trạng thái giả định `Available'`, `Allocation'[1]`, `Need'[1]`, rồi chạy lại thuật toán `Safe()` cho đến khi dừng. Vì trạng thái giả định **không an toàn** (chỉ $P_0$ chạy được, sau đó cả $P_1, P_2, P_3, P_4$ đều tắc), bắt buộc phải ghi rõ thao tác **hoàn trả trạng thái cũ** và kết luận $P_1$ phải chờ.
- **Lỗi dễ mất điểm:** Nhầm vector $(3, 16, 15, 12)$ thành `Available`; quên tính bước hoàn trả ở ý (b) khi trạng thái giả định không an toàn.

#### 4. Lời giải chuẩn tự luận

**a) Kiểm tra tính an toàn của hệ thống và tìm chuỗi an toàn:**

**Bước 1: Tính vector tài nguyên hiện có (`Available`)**

Tổng số tài nguyên ban đầu của hệ thống là:

$$\text{Total} = (3, 16, 15, 12)$$

Tổng số tài nguyên đã cấp phát cho $5$ tiến trình $P_0, P_1, P_2, P_3, P_4$ theo từng loại:
- Với $R_0$: $\sum_{i=0}^{4} \text{Allocation}[i][0] = 0 + 1 + 1 + 0 + 0 = 2$.
- Với $R_1$: $\sum_{i=0}^{4} \text{Allocation}[i][1] = 1 + 2 + 3 + 6 + 0 = 12$.
- Với $R_2$: $\sum_{i=0}^{4} \text{Allocation}[i][2] = 1 + 3 + 6 + 3 + 1 = 14$.
- Với $R_3$: $\sum_{i=0}^{4} \text{Allocation}[i][3] = 0 + 1 + 5 + 2 + 4 = 12$.

Suy ra $\sum \text{Allocation} = (2, 12, 14, 12)$. Do đó, số lượng tài nguyên hiện đang rỗi (`Available`) là:

$$\text{Available} = \text{Total} - \sum_{i=0}^{4} \text{Allocation}[i] = (3, 16, 15, 12) - (2, 12, 14, 12) = (1, 4, 1, 0)$$

**Bước 2: Tính ma trận nhu cầu còn lại (`Need = Max - Allocation`)**

- $\text{Need}[0] = (0, 2, 1, 0) - (0, 1, 1, 0) = (0, 1, 0, 0)$
- $\text{Need}[1] = (1, 6, 5, 2) - (1, 2, 3, 1) = (0, 4, 2, 1)$
- $\text{Need}[2] = (2, 3, 6, 6) - (1, 3, 6, 5) = (1, 0, 0, 1)$
- $\text{Need}[3] = (0, 6, 5, 2) - (0, 6, 3, 2) = (0, 0, 2, 0)$
- $\text{Need}[4] = (0, 6, 5, 6) - (0, 0, 1, 4) = (0, 6, 4, 2)$

Bảng giá trị `Need`:

| Tiến trình | $R_0$ | $R_1$ | $R_2$ | $R_3$ |
| :---: | :---: | :---: | :---: | :---: |
| $P_0$ | $0$ | $1$ | $0$ | $0$ |
| $P_1$ | $0$ | $4$ | $2$ | $1$ |
| $P_2$ | $1$ | $0$ | $0$ | $1$ |
| $P_3$ | $0$ | $0$ | $2$ | $0$ |
| $P_4$ | $0$ | $6$ | $4$ | $2$ |

**Bước 3: Chạy thuật toán `Safe()` kiểm tra trạng thái an toàn**

Khởi tạo:

$$\text{Work} = \text{Available} = (1, 4, 1, 0), \quad \text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}, \text{False}]$$

Diễn biến từng vòng lặp (duyệt theo thứ tự chỉ số $P_0 \to P_4$):

- **Vòng 1:** Với $\text{Work} = (1, 4, 1, 0)$:
  - $P_0$: $\text{Need}[0] = (0, 1, 0, 0) \le (1, 4, 1, 0)$ (**thỏa mãn** vì $0 \le 1, 1 \le 4, 0 \le 1, 0 \le 0$).
  - Chọn **$P_0$** hoàn thành và giải phóng tài nguyên:

    $$\text{Work} = (1, 4, 1, 0) + (0, 1, 1, 0) = (1, 5, 2, 0), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{False}, \text{False}]$$

- **Vòng 2:** Với $\text{Work} = (1, 5, 2, 0)$:
  - $P_1$: $\text{Need}[1] = (0, 4, 2, 1) \not\le (1, 5, 2, 0)$ (thiếu $R_3$: $1 > 0$).
  - $P_2$: $\text{Need}[2] = (1, 0, 0, 1) \not\le (1, 5, 2, 0)$ (thiếu $R_3$: $1 > 0$).
  - $P_3$: $\text{Need}[3] = (0, 0, 2, 0) \le (1, 5, 2, 0)$ (**thỏa mãn**).
  - Chọn **$P_3$** hoàn thành và giải phóng tài nguyên:

    $$\text{Work} = (1, 5, 2, 0) + (0, 6, 3, 2) = (1, 11, 5, 2), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{True}, \text{False}]$$

- **Vòng 3:** Với $\text{Work} = (1, 11, 5, 2)$:
  - $P_1$: $\text{Need}[1] = (0, 4, 2, 1) \le (1, 11, 5, 2)$ (**thỏa mãn**).
  - Chọn **$P_1$** hoàn thành và giải phóng tài nguyên:

    $$\text{Work} = (1, 11, 5, 2) + (1, 2, 3, 1) = (2, 13, 8, 3), \quad \text{Finish} = [\text{True}, \text{True}, \text{False}, \text{True}, \text{False}]$$

- **Vòng 4:** Với $\text{Work} = (2, 13, 8, 3)$:
  - $P_2$: $\text{Need}[2] = (1, 0, 0, 1) \le (2, 13, 8, 3)$ (**thỏa mãn**).
  - Chọn **$P_2$** hoàn thành và giải phóng tài nguyên:

    $$\text{Work} = (2, 13, 8, 3) + (1, 3, 6, 5) = (3, 16, 14, 8), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{False}]$$

- **Vòng 5:** Với $\text{Work} = (3, 16, 14, 8)$:
  - $P_4$: $\text{Need}[4] = (0, 6, 4, 2) \le (3, 16, 14, 8)$ (**thỏa mãn**).
  - Chọn **$P_4$** hoàn thành và giải phóng tài nguyên:

    $$\text{Work} = (3, 16, 14, 8) + (0, 0, 1, 4) = (3, 16, 15, 12), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{True}]$$

Bảng vết chạy thuật toán `Safe()`:

| Bước | Tiến trình chọn | `Work` trước | `Need[i]` | Điều kiện $\text{Need}[i] \le \text{Work}$ | `Allocation[i]` | `Work` sau | `Finish` (`[P0, P1, P2, P3, P4]`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Khởi tạo | — | $(1, 4, 1, 0)$ | — | — | — | $(1, 4, 1, 0)$ | `[F, F, F, F, F]` |
| $1$ | $P_0$ | $(1, 4, 1, 0)$ | $(0, 1, 0, 0)$ | Thỏa mãn | $(0, 1, 1, 0)$ | $(1, 5, 2, 0)$ | `[T, F, F, F, F]` |
| $2$ | $P_3$ | $(1, 5, 2, 0)$ | $(0, 0, 2, 0)$ | Thỏa mãn | $(0, 6, 3, 2)$ | $(1, 11, 5, 2)$ | `[T, F, F, T, F]` |
| $3$ | $P_1$ | $(1, 11, 5, 2)$ | $(0, 4, 2, 1)$ | Thỏa mãn | $(1, 2, 3, 1)$ | $(2, 13, 8, 3)$ | `[T, T, F, T, F]` |
| $4$ | $P_2$ | $(2, 13, 8, 3)$ | $(1, 0, 0, 1)$ | Thỏa mãn | $(1, 3, 6, 5)$ | $(3, 16, 14, 8)$ | `[T, T, T, T, F]` |
| $5$ | $P_4$ | $(3, 16, 14, 8)$ | $(0, 6, 4, 2)$ | Thỏa mãn | $(0, 0, 1, 4)$ | $(3, 16, 15, 12)$ | `[T, T, T, T, T]` |

**Kết luận ý (a):** Tất cả các phần tử của `Finish` đều bằng `True` (và $\text{Work}$ cuối cùng $(3, 16, 15, 12)$ bằng đúng $\text{Total}$), nên **hệ thống ĐANG Ở TRẠNG THÁI AN TOÀN**. Một chuỗi an toàn của hệ thống là:

$$\langle P_0, P_3, P_1, P_2, P_4 \rangle$$

*(Ghi chú: sau $P_0$ và $P_3$, mọi hoán vị của $\{P_1, P_2, P_4\}$ gồm tổng cộng $3! = 6$ chuỗi đều là chuỗi an toàn hợp lệ).*

---

**b) Xét yêu cầu cấp phát thêm của $P_1$: $\text{Request}_1 = (0, 2, 1, 0)$:**

- **Bước 1 (Kiểm tra $\text{Request}_1 \le \text{Need}[1]$):**

$$\text{Request}_1 = (0, 2, 1, 0) \le \text{Need}[1] = (0, 4, 2, 1) \quad (\text{vì } 0 \le 0,\; 2 \le 4,\; 1 \le 2,\; 0 \le 1)$$

Điều kiện 1 thỏa mãn (yêu cầu không vượt quá khai báo tối đa còn lại).

- **Bước 2 (Kiểm tra $\text{Request}_1 \le \text{Available}$):**

$$\text{Request}_1 = (0, 2, 1, 0) \le \text{Available} = (1, 4, 1, 0) \quad (\text{vì } 0 \le 1,\; 2 \le 4,\; 1 \le 1,\; 0 \le 0)$$

Điều kiện 2 thỏa mãn (hệ thống hiện đủ tài nguyên rỗi để thử cấp phát).

- **Bước 3 (Giả định cấp phát tạm thời và chạy kiểm tra an toàn `Safe()`):**

Cập nhật tạm thời trạng thái mới:
- $\text{Available}' = (1, 4, 1, 0) - (0, 2, 1, 0) = (1, 2, 0, 0)$
- $\text{Allocation}'[1] = (1, 2, 3, 1) + (0, 2, 1, 0) = (1, 4, 4, 1)$
- $\text{Need}'[1] = (0, 4, 2, 1) - (0, 2, 1, 0) = (0, 2, 1, 1)$
- Các tiến trình $P_0, P_2, P_3, P_4$ giữ nguyên `Allocation` và `Need`.

Bảng trạng thái giả định:

| Tiến trình | `Allocation'` | `Need'` | `Available'` |
| :---: | :---: | :---: | :---: |
| $P_0$ | $(0, 1, 1, 0)$ | $(0, 1, 0, 0)$ | $(1, 2, 0, 0)$ |
| $P_1$ | $(1, 4, 4, 1)$ | $(0, 2, 1, 1)$ | |
| $P_2$ | $(1, 3, 6, 5)$ | $(1, 0, 0, 1)$ | |
| $P_3$ | $(0, 6, 3, 2)$ | $(0, 0, 2, 0)$ | |
| $P_4$ | $(0, 0, 1, 4)$ | $(0, 6, 4, 2)$ | |

Chạy thuật toán `Safe()` trên trạng thái giả định với $\text{Work} = \text{Available}' = (1, 2, 0, 0)$ và $\text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}, \text{False}]$:

- **Vòng 1:** Với $\text{Work} = (1, 2, 0, 0)$:
  - $P_0$: $\text{Need}'[0] = (0, 1, 0, 0) \le (1, 2, 0, 0)$ (**thỏa mãn**).
  - Các tiến trình khác ($P_1, P_2, P_3, P_4$) đều không thỏa mãn ngay tại thời điểm này ($P_1, P_2, P_4$ cần $R_3 > 0$, $P_3$ cần $R_2 = 2 > 0$).
  - Chọn **$P_0$** thực hiện và giải phóng tài nguyên:

    $$\text{Work} = (1, 2, 0, 0) + (0, 1, 1, 0) = (1, 3, 1, 0), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{False}, \text{False}]$$

- **Vòng 2:** Với $\text{Work} = (1, 3, 1, 0)$, kiểm tra lần lượt các tiến trình còn lại có $\text{Finish}[i] == \text{False}$:
  - $P_1$: $\text{Need}'[1] = (0, 2, 1, 1) \not\le (1, 3, 1, 0)$ (thiếu $R_3$: $1 > 0$).
  - $P_2$: $\text{Need}'[2] = (1, 0, 0, 1) \not\le (1, 3, 1, 0)$ (thiếu $R_3$: $1 > 0$).
  - $P_3$: $\text{Need}'[3] = (0, 0, 2, 0) \not\le (1, 3, 1, 0)$ (thiếu $R_2$: $2 > 1$).
  - $P_4$: $\text{Need}'[4] = (0, 6, 4, 2) \not\le (1, 3, 1, 0)$ (thiếu $R_1, R_2, R_3$: $6 > 3,\; 4 > 1,\; 2 > 0$).
  - Không còn tiến trình nào thỏa mãn $\text{Need}'[i] \le \text{Work}$, thuật toán dừng lại.

Bảng tóm tắt vết chạy kiểm tra an toàn cho trạng thái giả định:

| Bước | Tiến trình xét / chọn | `Work` trước | Điều kiện $\text{Need}'[i] \le \text{Work}$ | `Work` sau | `Finish` (`[P0, P1, P2, P3, P4]`) |
| :---: | :---: | :---: | :--- | :---: | :---: |
| Khởi tạo | — | $(1, 2, 0, 0)$ | — | $(1, 2, 0, 0)$ | `[F, F, F, F, F]` |
| $1$ | Chọn $P_0$ | $(1, 2, 0, 0)$ | $(0, 1, 0, 0) \le (1, 2, 0, 0)$ (Thỏa mãn) | $(1, 3, 1, 0)$ | `[T, F, F, F, F]` |
| $2$ (Dừng) | Kiểm tra $P_1, P_2, P_3, P_4$ | $(1, 3, 1, 0)$ | $P_1, P_2$ thiếu $R_3$; $P_3$ thiếu $R_2$; $P_4$ thiếu $R_1, R_2, R_3$ | $(1, 3, 1, 0)$ | `[T, F, F, F, F]` |

- **Bước 4 (Hoàn trả trạng thái cũ):**
  Vì còn $\text{Finish}[1] = \text{Finish}[2] = \text{Finish}[3] = \text{Finish}[4] = \text{False}$, trạng thái giả định là **KHÔNG AN TOÀN**. Hệ thống phải **thu hồi/hoàn trả lại trạng thái ban đầu trước khi cấp phát thử**:
  - Khôi phục $\text{Available} = (1, 2, 0, 0) + (0, 2, 1, 0) = (1, 4, 1, 0)$
  - Khôi phục $\text{Allocation}[1] = (1, 4, 4, 1) - (0, 2, 1, 0) = (1, 2, 3, 1)$
  - Khôi phục $\text{Need}[1] = (0, 2, 1, 1) + (0, 2, 1, 0) = (0, 4, 2, 1)$

**Kết luận ý (b):** **Yêu cầu $(0, 2, 1, 0)$ của $P_1$ KHÔNG được cấp phát** tại thời điểm này vì sẽ đẩy hệ thống vào trạng thái không an toàn (có nguy cơ dẫn tới bế tắc); hệ thống hoàn trả trạng thái cũ và tiến trình $P_1$ phải **chờ**.

---

### Câu 4 (2đ)

#### 1. Đề bài
a) Bình tìm thấy một phần mềm tự do trên Internet và muốn chỉnh sửa để tạo một phần mềm bán cho khách hàng. Bình làm như vậy có vi phạm quy định và Bình sẽ phải làm gì để tuân thủ quy định của phần mềm tự do?
b) Cho file `/baitap.sh` với thông tin như sau:

```text
-rwxrw-r-x 2 root fami 6 Jan 22 11:01 /baitap.sh
```

Tạo mới các tài khoản `sv1`, `gv1`, `gv2` sao cho chỉ `sv1` có quyền đọc, ghi, thực thi và `gv1`, `gv2` có quyền đọc, thực thi đối với file trên.

#### 2. Kiến thức sử dụng
- **Phần mềm tự do / Giấy phép GNU GPL (ngoài giáo trình C1–C5, theo chuẩn Free Software Foundation / `hust-exam-solver`):**
  - **Bốn quyền tự do cơ bản (*4 Essential Freedoms*):**
    - *Freedom 0:* Tự do chạy chương trình với bất kỳ mục đích nào (bao gồm mục đích thương mại).
    - *Freedom 1:* Tự do nghiên cứu cách chương trình hoạt động và sửa đổi mã nguồn theo nhu cầu.
    - *Freedom 2:* Tự do phân phối lại bản sao (miễn phí hoặc có thu phí).
    - *Freedom 3:* Tự do cải tiến chương trình và phát hành phiên bản đã chỉnh sửa cho cộng đồng.
  - **Điều khoản thương mại hóa & nguyên tắc *Copyleft* (GNU GPL):** Phần mềm tự do **không cấm bán lấy tiền**, nhưng khi phân phối sản phẩm (kể cả sản phẩm đã chỉnh sửa và có thu phí), người phân phối bắt buộc phải cung cấp mã nguồn đầy đủ, giữ nguyên giấy phép tự do (đối với GPL — *Copyleft*), giữ nguyên thông báo bản quyền gốc và không được tước bỏ các quyền tự do của khách hàng.
- **Quản trị người dùng và phân quyền tệp tin trên Linux (ngoài giáo trình C1–C5, chuẩn POSIX):**
  - **Cấu trúc chuỗi quyền 10 ký tự `-rwxrw-r-x`:**
    - Ký tự 1 (`-`): loại đối tượng là **tệp tin thông thường** (*regular file*).
    - Ký tự 2–4 (`rwx`): quyền của chủ sở hữu (`owner` / `u` = `root`).
    - Ký tự 5–7 (`rw-`): quyền của nhóm sở hữu (`group` / `g` = `fami`).
    - Ký tự 8–10 (`r-x`): quyền của các người dùng khác (`others` / `o`).
  - **Giá trị từng bit quyền đối với tệp tin:** `r` (đọc = $4$), `w` (ghi/sửa = $2$), `x` (thực thi = $1$), `-` (không có quyền = $0$).
  - **Các lệnh quản trị:** `groupadd`, `useradd`, `passwd`, `usermod`, `chown`, `chgrp`, `chmod`.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Khẳng định dứt khoát Bình **không vi phạm** quy định khi chỉnh sửa và bán phần mềm tự do (*"free as in free speech, not free beer"*), giải thích căn cứ theo $4$ quyền tự do, rồi liệt kê rõ ràng $4$ nghĩa vụ bắt buộc Bình phải thực hiện (đặc biệt theo giấy phép *Copyleft* như GNU GPL: công bố mã nguồn bản sửa đổi, giữ nguyên giấy phép tự do gốc, giữ thông báo bản quyền + ghi chú thay đổi, không áp đặt hạn chế tước quyền khách hàng; kèm lưu ý ngắn trường hợp giấy phép *Permissive* như MIT/BSD).
- **Ý (b):**
  - Phân tích chuỗi thông tin `-rwxrw-r-x 2 root fami 6 Jan 22 11:01 /baitap.sh`: chú ý `others` đang có sẵn quyền `r-x` (`5`), `group` (`fami`) đang có `rw-` (`6`), còn `owner` là `root`.
  - Vì đề yêu cầu **"chỉ `sv1`** có quyền đọc, ghi, thực thi và **`gv1`, `gv2`** có quyền đọc, thực thi", nên ngoài việc cấp `rwx` cho `sv1` và `r-x` cho `gv1`, `gv2`, ta **bắt buộc phải thu hồi quyền `r-x` của `others`** (về `---`) và **loại bỏ quyền `w` của `group`**.
  - Giải pháp chuẩn sạch nhất (chạy bằng quyền `root`): tạo nhóm mới `gv` (`groupadd gv`), tạo `sv1` (`useradd -m sv1`), tạo `gv1` và `gv2` thuộc nhóm `gv` (`useradd -m -g gv gv1`, `useradd -m -g gv gv2`), chuyển chủ sở hữu của `/baitap.sh` sang `sv1` và nhóm sở hữu sang `gv` (`chown sv1:gv /baitap.sh`), rồi đặt quyền `chmod 750 /baitap.sh` (`-rwxr-x---`). Trình bày giải thích từng câu lệnh và từng bit quyền bát phân `7`, `5`, `0`.

#### 4. Lời giải chuẩn tự luận

**a) Đánh giá hành vi của Bình và các việc Bình phải làm để tuân thủ quy định của phần mềm tự do:**

**1. Bình làm như vậy có vi phạm quy định không?**
- **Không vi phạm.** Theo định nghĩa của Quỹ Phần mềm Tự do (*Free Software Foundation — FSF*), "tự do" trong phần mềm tự do là **tự do về quyền kiểm soát và sử dụng** (*"free as in free speech, not free beer"*), không có nghĩa là "miễn phí bằng 0 đồng".
- Phần mềm tự do bảo đảm $4$ quyền tự do cơ bản cho người dùng:
  1. *Quyền tự do 0:* Tự do chạy phần mềm cho bất kỳ mục đích gì (kể cả mục đích kinh doanh, thương mại).
  2. *Quyền tự do 1:* Tự do nghiên cứu cách phần mềm hoạt động và **chỉnh sửa** mã nguồn theo nhu cầu của mình.
  3. *Quyền tự do 2:* Tự do sao chép và phân phối lại các bản sao của phần mềm (có thể miễn phí hoặc **thu phí**).
  4. *Quyền tự do 3:* Tự do cải tiến phần mềm và **phát hành phiên bản đã chỉnh sửa** cho người khác.
- Do đó, Bình hoàn toàn có quyền lấy phần mềm tự do trên Internet, chỉnh sửa lại và bán bản phần mềm đó (hoặc bán dịch vụ đóng gói, cài đặt, hỗ trợ kỹ thuật) cho khách hàng, miễn là tuân thủ đầy đủ các điều khoản của giấy phép đi kèm phần mềm.

**2. Những việc Bình phải làm để tuân thủ quy định của phần mềm tự do:**

Đặc biệt với các phần mềm tự do dùng giấy phép mang tính **Copyleft** phổ biến nhất là **GNU GPL** (*General Public License*), khi bán phần mềm đã chỉnh sửa cho khách hàng, Bình bắt buộc phải thực hiện các yêu cầu sau:

1. **Cung cấp mã nguồn (*Source Code*) cho khách hàng:**
   - Khi giao bản thực thi/nhị phân cho khách hàng, Bình bắt buộc phải cung cấp kèm theo **toàn bộ mã nguồn** (bao gồm cả mã nguồn gốc lẫn phần mã Bình đã chỉnh sửa, kèm hướng dẫn biên dịch/cài đặt), hoặc cung cấp văn bản cam kết giao mã nguồn theo yêu cầu với mức phí không vượt quá chi phí sao chép/truyền tải vật lý.
2. **Giữ nguyên giấy phép tự do ban đầu (*Nguyên tắc Copyleft*):**
   - Phần mềm sau khi Bình chỉnh sửa là sản phẩm phái sinh nên vẫn phải được phát hành dưới **chính giấy phép tự do ban đầu** (ví dụ GNU GPL). Bình không được phép chuyển phần mềm thành mã nguồn đóng độc quyền để cấm khách hàng xem mã, sửa đổi hoặc phân phối lại. Khách hàng sau khi mua vẫn được hưởng nguyên vẹn $4$ quyền tự do trên bản phần mềm họ nhận được.
3. **Giữ nguyên thông báo bản quyền gốc và ghi chú các thay đổi:**
   - Phải bảo toàn đầy đủ tên tác giả gốc, thông báo bản quyền (*Copyright notice*), toàn văn giấy phép gốc và điều khoản miễn trừ bảo hành (*No Warranty*) đi kèm phần mềm.
   - Phải ghi chú rõ ràng trong mã nguồn và tài liệu về những phần Bình đã chỉnh sửa cùng thời gian thực hiện chỉnh sửa, nhằm phân định trách nhiệm giữa tác giả gốc và phiên bản của Bình.
4. **Không áp đặt thêm điều khoản hoặc biện pháp kỹ thuật tước quyền tự do:**
   - Không được thêm điều khoản hợp đồng hạn chế quyền chỉnh sửa/chia sẻ lại của khách hàng, và không được cài đặt cơ chế khóa phần cứng/chữ ký số ngăn khách hàng tự biên dịch và chạy phiên bản sửa đổi (chẳng hạn điều khoản chống *Tivoization* trong GPLv3).

*(Ghi chú mở rộng: Nếu phần mềm tự do/nguồn mở Bình tìm được sử dụng giấy phép nới lỏng — **Permissive** như MIT, BSD hoặc Apache — thì Bình vẫn phải giữ nguyên thông báo bản quyền gốc, văn bản giấy phép gốc và ghi chú chỉnh sửa theo yêu cầu từng giấy phép, nhưng không bị ràng buộc Copyleft phải mở mã nguồn phần chỉnh sửa của mình; tuy nhiên theo chuẩn "phần mềm tự do" / GPL trong môn Hệ điều hành, Bình bắt buộc phải thực hiện đủ $4$ nghĩa vụ trên).*

---

**b) Phân tích thông tin tệp `/baitap.sh` và chuỗi lệnh thực hiện trên Linux:**

**1. Phân tích thông tin hiện trạng của `/baitap.sh`:**

```text
-rwxrw-r-x 2 root fami 6 Jan 22 11:01 /baitap.sh
```

- Ký tự 1 (`-`): `/baitap.sh` là tệp tin thông thường (*regular file*).
- Ký tự 2–4 (`rwx`): chủ sở hữu (`owner` = `root`) có quyền đọc (`r` = $4$), ghi (`w` = $2$), thực thi (`x` = $1$), tổng giá trị bát phân = $7$.
- Ký tự 5–7 (`rw-`): nhóm sở hữu (`group` = `fami`) có quyền đọc (`r` = $4$), ghi (`w` = $2$), không có quyền thực thi (`-` = $0$), tổng giá trị bát phân = $6$.
- Ký tự 8–10 (`r-x`): những người dùng khác (`others`) có quyền đọc (`r` = $4$), không có quyền ghi (`-` = $0$), có quyền thực thi (`x` = $1$), tổng giá trị bát phân = $5$.
- Các trường còn lại: `2` là số liên kết cứng (*hard links*); `root` là chủ sở hữu; `fami` là nhóm sở hữu; `6` là kích thước tệp ($6$ bytes); `Jan 22 11:01` là thời điểm sửa đổi gần nhất; `/baitap.sh` là đường dẫn tệp.

**2. Chuỗi câu lệnh thực hiện bằng tài khoản `root`:**

Để đảm bảo **chỉ `sv1`** có quyền đọc, ghi, thực thi (`rwx` = $7$), **`gv1`, `gv2`** có quyền đọc, thực thi (`r-x` = $5$), và **các người dùng khác không có quyền gì** (`---` = $0$), ta tạo nhóm riêng `gv` cho hai giảng viên, gán chủ sở hữu của `/baitap.sh` là `sv1`, nhóm sở hữu là `gv`, rồi thiết lập mã quyền `750` (`-rwxr-x---`):

```bash
groupadd gv
useradd -m sv1
passwd sv1
useradd -m -g gv gv1
passwd gv1
useradd -m -g gv gv2
passwd gv2
chown sv1:gv /baitap.sh
chmod 750 /baitap.sh
```

**3. Giải thích chi tiết từng câu lệnh và từng bit quyền:**

- `groupadd gv`: Tạo nhóm người dùng mới tên `gv` để quản lý chung quyền của `gv1` và `gv2`.
- `useradd -m sv1` và `passwd sv1`: Tạo tài khoản người dùng mới `sv1` (tùy chọn `-m` tự động tạo thư mục cá nhân `/home/sv1`) và đặt mật khẩu đăng nhập cho `sv1`.
- `useradd -m -g gv gv1` và `useradd -m -g gv gv2` (cùng lệnh `passwd`): Tạo hai tài khoản `gv1`, `gv2` và chỉ định nhóm chính (*primary group*) của cả hai là nhóm `gv`. *(Nếu chạy `useradd` tối giản không cần tạo thư mục home hay mật khẩu, có thể viết `useradd sv1`, `useradd -g gv gv1`, `useradd -g gv gv2`).*
- `chown sv1:gv /baitap.sh` *(tương đương chạy hai lệnh `chown sv1 /baitap.sh` và `chgrp gv /baitap.sh`)*: Đổi chủ sở hữu (`owner`) của `/baitap.sh` từ `root` sang `sv1`, và đổi nhóm sở hữu (`group`) từ `fami` sang `gv`.
- `chmod 750 /baitap.sh` *(tương đương dạng ký tự `chmod u=rwx,g=rx,o= /baitap.sh`)*: Thiết lập chuỗi quyền mới `-rwxr-x---` cho tệp `/baitap.sh`, với ý nghĩa từng bit quyền như sau:
  - **Chữ số thứ nhất `7` (`u` = `sv1` $\to$ `rwx` = $4 + 2 + 1$):** Chủ sở hữu `sv1` có đủ $3$ quyền: `r` (đọc nội dung tệp), `w` (sửa/ghi nội dung tệp) và `x` (chạy trực tiếp tệp script `/baitap.sh`).
  - **Chữ số thứ hai `5` (`g` = `gv`, gồm `gv1`, `gv2` $\to$ `r-x` = $4 + 0 + 1$):** Các thành viên thuộc nhóm `gv` (`gv1`, `gv2`) có quyền `r` (đọc nội dung tệp) và quyền `x` (thực thi tệp), đồng thời bị tắt bit `w` (`0`) nên không thể sửa hay ghi đè tệp.
  - **Chữ số thứ ba `0` (`o` = `others` $\to$ `---` = $0 + 0 + 0$):** Thu hồi toàn bộ quyền `r-x` trước đó của những người dùng khác ngoài `sv1`, `gv1`, `gv2` để bảo đảm đúng yêu cầu **"chỉ `sv1`** và **`gv1`, `gv2`"** được thao tác trên tệp (lưu ý `root` là siêu người dùng hệ thống nên mặc định luôn có quyền quản trị trên mọi tệp tin Linux).

*(Phương án thay thế dùng nhóm `fami` sẵn có: Nếu muốn giữ nhóm `fami` của `/baitap.sh` và giả sử `fami` chưa chứa tài khoản khác, có thể tạo `gv1`, `gv2` thuộc nhóm `fami` bằng `useradd -m -g fami gv1; useradd -m -g fami gv2`, đổi chủ sở hữu `chown sv1 /baitap.sh`, và đặt `chmod 750 /baitap.sh`. Cách tạo nhóm riêng `gv` ở trên an toàn hơn vì cô lập hoàn toàn `gv1`, `gv2` khỏi các thành viên khác có thể đã tồn tại trong `fami`).*

Kiểm tra kết quả bằng `ls -l /baitap.sh`:

```text
-rwxr-x--- 2 sv1 gv 6 Jan 22 11:01 /baitap.sh
```
