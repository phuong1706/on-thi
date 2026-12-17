# Đáp Án Chi Tiết — Kỳ 20201 (K64 — Đề 1) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20201_K64.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20201 (K64 — `HDH_CK_20201_K64.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
Các điều kiện xảy ra bế tắc (*deadlock*). Phân biệt bế tắc với đói tài nguyên (*starvation*).

#### 2. Kiến thức sử dụng
- **Khái niệm Bế tắc và 4 Điều kiện cần (Coffman et al.) — Chương 2, Mục 5.1 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 42 (*Bế tắc (Deadlock) & 4 Điều kiện cần (Coffman)*) & Mục 43 (*Đồ thị cung cấp tài nguyên (RAG) & Tiêu chuẩn chu trình*):**
  - Định nghĩa bế tắc: Một tập hợp các tiến trình rơi vào trạng thái bế tắc nếu mọi tiến trình trong tập hợp đều đang chờ đợi một sự kiện (thường là việc giải phóng tài nguyên) mà chỉ một tiến trình khác cũng nằm trong chính tập hợp chờ đợi đó mới có thể tạo ra.
  - Bốn điều kiện cần xảy ra **đồng thời** để xuất hiện bế tắc: (1) Có tài nguyên găng (*Mutual Exclusion*); (2) Giữ và chờ đợi (*Hold and Wait*); (3) Không trưng dụng tài nguyên (*No Preemption*); (4) Chờ đợi vòng tròn (*Circular Wait*).
- **Nạn đói tài nguyên (Starvation / Indefinite Blocking) — Chương 2, Mục 3.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 32 (*Điều phối theo Độ ưu tiên, Nạn đói (Starvation) & Aging*):**
  - Định nghĩa nạn đói (*Starvation*): Tiến trình ở trạng thái sẵn sàng thực thi hoặc yêu cầu tài nguyên hợp lệ nhưng liên tục bị trì hoãn vô thời hạn vì các tiến trình khác (có độ ưu tiên cao hơn hoặc đến thuận lợi hơn theo chính sách điều phối) liên tục chiếm giữ CPU hoặc tài nguyên trước nó.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Điều kiện xảy ra bế tắc):** Nêu định nghĩa ngắn gọn về bế tắc trước khi liệt kê đủ và giải thích chính xác $4$ điều kiện Coffman theo đúng thuật ngữ giáo trình HUST (`Có tài nguyên găng`, `Giữ và chờ đợi`, `Không trưng dụng tài nguyên`, `Chờ đợi vòng tròn`). Nhấn mạnh tính chất **đồng thời** (đây mới là điều kiện cần; khi mỗi loại tài nguyên có nhiều thực thể thì $4$ điều kiện này chưa đủ để khẳng định chắc chắn có bế tắc).
- **Ý 2 (Phân biệt bế tắc và đói tài nguyên):** Giải thích rõ sự khác biệt cốt lõi về bản chất (chờ lẫn nhau tạo vòng khép kín không thể tự thoát vs. bị bỏ qua kéo dài do chính sách ưu tiên/điều phối bất công), sau đó kẻ bảng so sánh đối chiếu theo các tiêu chí: bản chất, nguyên nhân, trạng thái tiến trình, khả năng tự phục hồi, phạm vi ảnh hưởng và giải pháp xử lý.
- **Lỗi dễ mất điểm:** Chỉ liệt kê tên tiếng Anh hoặc tên tiếng Việt mà không giải thích nội hàm từng điều kiện; quên nhấn mạnh cả $4$ điều kiện phải xảy ra **đồng thời**; hoặc nhầm lẫn cho rằng đói tài nguyên cũng là một dạng bế tắc có chu trình chờ đợi.

#### 4. Lời giải chuẩn tự luận

**1. Các điều kiện xảy ra bế tắc (*Deadlock*):**

**Khái niệm:** Một tập hợp các tiến trình rơi vào trạng thái **bế tắc (*deadlock*)** nếu mỗi tiến trình trong tập hợp đều đang chờ đợi một sự kiện (ví dụ việc giải phóng một tài nguyên đang bị chiếm giữ) mà sự kiện đó chỉ có thể được tạo ra bởi một tiến trình khác cũng nằm trong chính tập hợp chờ đợi đó.

Theo tiêu chuẩn Coffman, bế tắc chỉ có thể xảy ra khi và chỉ khi **đồng thời cả $4$ điều kiện cần** sau đây cùng tồn tại trong hệ thống:

1. **Có tài nguyên găng / Loại trừ lẫn nhau (*Mutual Exclusion*):**
   - Ít nhất một tài nguyên phải được sử dụng ở chế độ không thể chia sẻ đồng thời: tại một thời điểm, chỉ có tối đa một tiến trình được phép nắm giữ và sử dụng đơn vị tài nguyên đó. Nếu có tiến trình khác yêu cầu tài nguyên này, tiến trình yêu cầu bắt buộc phải chuyển sang trạng thái chờ đợi cho đến khi tài nguyên được giải phóng.
2. **Giữ và chờ đợi (*Hold and Wait*):**
   - Tồn tại ít nhất một tiến trình đang nắm giữ ít nhất một tài nguyên đã được cấp phát, và đồng thời đang nằm chờ để xin cấp thêm các tài nguyên khác hiện đang bị các tiến trình khác nắm giữ.
3. **Không trưng dụng tài nguyên (*No Preemption*):**
   - Tài nguyên đã cấp phát cho một tiến trình thì hệ điều hành hoặc các tiến trình khác không thể cưỡng bức thu hồi giữa chừng; tài nguyên đó chỉ có thể được giải phóng một cách tự nguyện bởi chính tiến trình đang nắm giữ sau khi nó hoàn thành phần công việc cần tài nguyên.
4. **Chờ đợi vòng tròn (*Circular Wait*):**
   - Tồn tại một tập các tiến trình đang chờ đợi $\{P_0, P_1, \dots, P_n\}$ ($n \ge 1$) sao cho $P_0$ đang chờ tài nguyên do $P_1$ nắm giữ, $P_1$ đang chờ tài nguyên do $P_2$ nắm giữ, $\dots$, và $P_n$ đang chờ tài nguyên do $P_0$ nắm giữ, tạo thành một chu trình khép kín.

*(Lưu ý lý thuyết: $4$ điều kiện trên là **điều kiện cần**. Nếu mỗi kiểu tài nguyên chỉ có đúng $1$ đơn vị thực thể thì $4$ điều kiện này đồng thời là điều kiện cần và đủ để chắc chắn xảy ra bế tắc; nếu có kiểu tài nguyên gồm nhiều đơn vị thực thể thì hệ thống có thể bế tắc hoặc không, cần kiểm tra thêm bằng thuật toán phát hiện bế tắc).*

---

**2. Phân biệt bế tắc (*Deadlock*) với đói tài nguyên (*Starvation*):**

**Nạn đói tài nguyên (*Starvation* / *Indefinite Blocking*)** là hiện tượng một tiến trình đã sẵn sàng thực thi hoặc đã gửi yêu cầu tài nguyên hợp lệ nhưng **bị trì hoãn vô thời hạn** không được cấp phát CPU/tài nguyên, trong khi các tiến trình khác vẫn tiếp tục được phục vụ bình thường.

Bảng phân biệt chi tiết giữa **Bế tắc (*Deadlock*)** và **Đói tài nguyên (*Starvation*)**:

| Tiêu chí so sánh | Bế tắc (*Deadlock*) | Đói tài nguyên (*Starvation*) |
| :--- | :--- | :--- |
| **Bản chất hiện tượng** | Một nhóm tiến trình **chờ đợi lẫn nhau theo vòng tròn**, không tiến trình nào trong nhóm có thể tiếp tục chạy. | Một (hoặc một vài) tiến trình bị **chính sách điều phối bỏ qua kéo dài** dù tài nguyên liên tục được cấp và trả cho các tiến trình khác. |
| **Nguyên nhân cốt lõi** | Do tranh chấp cấp phát tài nguyên thỏa mãn đồng thời cả $4$ điều kiện Coffman (đặc biệt là giữ-chờ và chờ đợi vòng tròn). | Do thuật toán điều phối CPU hoặc cấp phát tài nguyên thiên vị (ví dụ: điều phối theo độ ưu tiên tĩnh, `SJF`/`SRTF` khi liên tục có việc ngắn hơn đến, hoặc cấp phát khóa không công bằng). |
| **Trạng thái các tiến trình liên quan** | Tất cả các tiến trình trong tập bế tắc đều bị **chặn (*Blocked/Waiting*)**, không có tiến trình nào tiến triển được. | Các tiến trình ưu tiên cao vẫn chạy và hoàn thành bình thường; chỉ tiến trình ưu tiên thấp nằm chờ mãi ở hàng đợi (`Ready` hoặc hàng đợi tài nguyên). |
| **Khả năng tự thoát khỏi trạng thái** | **Không thể tự thoát:** nếu không có sự can thiệp từ bên ngoài (hủy tiến trình hoặc thu hồi tài nguyên cưỡng bức), tập tiến trình sẽ đứng yên vĩnh viễn. | **Có thể thoát về mặt lý thuyết:** nếu dòng tiến trình ưu tiên cao ngừng đổ vào hệ thống, tiến trình bị đói cuối cùng vẫn sẽ đến lượt được phục vụ. |
| **Ví dụ điển hình** | Hai tiến trình $P_1, P_2$ và $2$ tài nguyên $R_1, R_2$: $P_1$ giữ $R_1$ chờ $R_2$, đồng thời $P_2$ giữ $R_2$ chờ $R_1$. | Trong điều phối độ ưu tiên không có hóa già: tiến trình $P$ có độ ưu tiên rất thấp nằm mãi trong `Ready queue` vì liên tục xuất hiện các tiến trình mới có độ ưu tiên cao hơn. |
| **Biện pháp xử lý / khắc phục** | Phòng ngừa (phá vỡ ít nhất $1$ trong $4$ điều kiện Coffman), Phòng tránh (thuật toán Banker), hoặc Nhận biết và khắc phục (kết thúc tiến trình / thu hồi tài nguyên). | Dùng kỹ thuật **Hóa già (*Aging*)** (tăng dần độ ưu tiên theo thời gian chờ), hoặc áp dụng các chính sách công bằng theo thứ tự đến (`FIFO`, `Round Robin`). |

---

### Câu 2 (3đ)

#### 1. Đề bài
1. Cho $5$ tiến trình với thời gian xử lý và thời gian yêu cầu trong bảng sau:

| Tiến trình | Thời gian xử lý | Thời gian yêu cầu |
| :---: | :---: | :---: |
| $P_1$ | $3$ | $0$ |
| $P_2$ | $8$ | $1$ |
| $P_3$ | $6$ | $2$ |
| $P_4$ | $4$ | $4$ |
| $P_5$ | $2$ | $5$ |

Vẽ sơ đồ cấp phát tài nguyên CPU cho các tiến trình với thuật toán **SJF**. Xác định thời gian chờ đợi trung bình.

2. Trình bày cơ chế chuyển đổi địa chỉ với chiến lược phân trang. Một hệ thống có không gian địa chỉ logic gồm $8$ trang, mỗi trang kích thước $1\text{ KB}$, bộ nhớ vật lý có kích thước $4\text{ KB}$. Xác định địa chỉ truy cập tương ứng với địa chỉ logic $(2, 150)$ biết trang số $2$ được nạp vào frame số $1$ trên bộ nhớ vật lý.

#### 2. Kiến thức sử dụng
- **Điều phối CPU — Thuật toán Công việc ngắn nhất trước (SJF — Shortest-Job-First) (Chương 2, Mục 3.3; Bản đồ kiến thức Mục 31 *Điều phối Công việc ngắn nhất trước (SJF & SRTF)*):**
  - **Nguyên tắc SJF (không trưng dụng — Non-preemptive SJF):** Tại thời điểm CPU rỗi, bộ điều phối chọn trong số các tiến trình đã có mặt trong hàng đợi sẵn sàng (*Ready queue*, tức có $T_{\text{yêu cầu}} \le t_{\text{hiện tại}}$) tiến trình có **thời gian xử lý CPU (CPU burst) nhỏ nhất** để cấp phát CPU chạy liên tục cho đến khi hoàn thành.
  - **Các công thức tính thời gian cho tiến trình $P_i$:**
    - Thời gian lưu hệ thống (*Turnaround Time*): $T_{\text{ht}}(P_i) = t_{\text{hoàn thành}}(P_i) - t_{\text{yêu cầu}}(P_i)$.
    - Thời gian chờ đợi (*Waiting Time*): $T_{\text{chờ}}(P_i) = T_{\text{ht}}(P_i) - t_{\text{xử lý}}(P_i) = t_{\text{bắt đầu}}(P_i) - t_{\text{yêu cầu}}(P_i)$ (với thuật toán không trưng dụng).
    - Thời gian chờ đợi trung bình: $\overline{T}_{\text{chờ}} = \dfrac{1}{n}\sum_{i=1}^{n} T_{\text{chờ}}(P_i)$.
- **Chiến lược Phân trang (Paging) & Cơ chế chuyển đổi địa chỉ $\langle p, d\rangle$ (Chương 3, Mục 2.4; Bản đồ kiến thức Mục 58 *Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`*):**
  - Không gian địa chỉ logic chia thành các **trang (*pages*)** và bộ nhớ vật lý chia thành các **khung trang (*frames*)** có cùng kích thước $S_{\text{trang}} = 2^n$ bytes.
  - Địa chỉ logic gồm cặp $\langle p, d\rangle$: $p$ là số hiệu trang (*page number*), $d$ là độ lệch trong trang (*page offset*, $0 \le d < S_{\text{trang}}$).
  - Phần cứng `MMU` dùng $p$ làm chỉ số tra **Bảng trang (*Page Table*)** để lấy số hiệu khung trang vật lý $f$ tương ứng, giữ nguyên độ lệch $d$, rồi tạo địa chỉ vật lý theo công thức:

    $$\text{Địa chỉ vật lý} = f \times S_{\text{trang}} + d$$

    (hoặc biểu diễn bằng cách ghép bit của $f$ với $n$ bit của $d$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Điều phối SJF):**
  - Trong giáo trình Hệ điều hành, thuật toán mang tên **SJF** mặc định là phiên bản **không trưng dụng (Non-preemptive SJF)** (phiên bản có trưng dụng gọi riêng là `SRTF`).
  - Lỗi hay gặp nhất ở bài SJF có *thời gian yêu cầu khác $0$* là chọn nhầm tiến trình chưa kịp vào hệ thống (ví dụ ở $t = 3$, $P_4$ đến lúc $t = 4$ và $P_5$ đến lúc $t = 5$ **chưa xuất hiện**, nên tại $t = 3$ chỉ được xét giữa $P_2$ và $P_3$!). Do đó cần theo dõi đúng tập tiến trình đã có mặt tại từng mốc hoàn thành của tiến trình trước.
  - Vẽ sơ đồ Gantt ASCII ghi rõ mốc thời gian $0, 3, 9, 11, 15, 23$, kèm bảng tổng hợp đầy đủ các cột và tính trung bình.
- **Ý 2 (Phân trang):**
  - Trình bày đầy đủ $4$ bước của cơ chế chuyển đổi địa chỉ phân trang (tách $\langle p, d\rangle$ $\to$ kiểm tra hợp lệ và tra Bảng trang lấy $f$ $\to$ ghép bit / nhân cộng tạo địa chỉ vật lý, có thể vẽ sơ đồ khối MMU).
  - Trong bài toán số: xác định rõ kích thước trang $1\text{ KB} = 1024\text{ bytes} = 2^{10}\text{ bytes}$, số bit của $p$, $f$, $d$, kiểm tra điều kiện biên $0 \le p < 8$, $0 \le d < 1024$, $0 \le f < 4$, rồi tính địa chỉ vật lý cả ở dạng thập phân tuyến tính ($1174$) lẫn dạng nhị phân $12$ bit và cặp $\langle f, d\rangle = (1, 150)$.

#### 4. Lời giải chuẩn tự luận

**1. Điều phối CPU theo thuật toán SJF (*Shortest-Job-First*, không trưng dụng):**

*(Ghi chú thuật ngữ: Theo quy ước chuẩn trong giáo trình, thuật toán **SJF** không nêu kèm "có trưng dụng" là thuật toán **SJF không trưng dụng** — Non-preemptive SJF).*

**a) Diễn biến lập lịch theo từng mốc thời gian:**
- **Tại $t = 0$:** Chỉ có tiến trình $P_1$ (thời gian xử lý $3$) đã yêu cầu CPU. Hệ thống cấp phát CPU cho **$P_1$** thực hiện từ $t = 0$ đến $t = 3$.
- **Tại $t = 3$:** $P_1$ hoàn thành. Trong khoảng thời gian $(0, 3]$, có $P_2$ (đến lúc $1$, cần $8$) và $P_3$ (đến lúc $2$, cần $6$) đã vào hàng đợi sẵn sàng ($P_4$ đến lúc $4$ và $P_5$ đến lúc $5$ chưa đến). So sánh thời gian xử lý: $6 < 8$, nên chọn **$P_3$** chạy từ $t = 3$ đến $t = 3 + 6 = 9$.
- **Tại $t = 9$:** $P_3$ hoàn thành. Trong lúc $P_3$ chạy, $P_4$ (đến lúc $4$, cần $4$) và $P_5$ (đến lúc $5$, cần $2$) đã vào hàng đợi. Hàng đợi sẵn sàng hiện có $\{P_2(8), P_4(4), P_5(2)\}$. Tiến trình ngắn nhất là **$P_5$** ($2$), nên cấp CPU cho $P_5$ chạy từ $t = 9$ đến $t = 9 + 2 = 11$.
- **Tại $t = 11$:** $P_5$ hoàn thành. Hàng đợi sẵn sàng còn $\{P_2(8), P_4(4)\}$. Chọn **$P_4$** ($4 < 8$) chạy từ $t = 11$ đến $t = 11 + 4 = 15$.
- **Tại $t = 15$:** $P_4$ hoàn thành. Hàng đợi chỉ còn **$P_2$** ($8$), nên $P_2$ chạy từ $t = 15$ đến $t = 15 + 8 = 23$.

**b) Sơ đồ Gantt cấp phát tài nguyên CPU:**

```text
+------+------------+------+--------+----------------+
|  P1  |     P3     |  P5  |   P4   |       P2       |
+------+------------+------+--------+----------------+
0      3            9     11       15               23
```

**c) Bảng tính thời gian lưu hệ thống và thời gian chờ đợi của từng tiến trình:**

| Tiến trình | Thời điểm đến ($T_{\text{yc}}$) | Thời gian CPU ($T_{\text{xl}}$) | Thời điểm bắt đầu | Thời điểm hoàn thành | Thời gian lưu hệ thống ($T_{\text{ht}}$) | Thời gian chờ ($T_{\text{chờ}}$) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $P_1$ | $0$ | $3$ | $0$ | $3$ | $3 - 0 = 3$ | $0 - 0 = 0$ |
| $P_2$ | $1$ | $8$ | $15$ | $23$ | $23 - 1 = 22$ | $15 - 1 = 14$ |
| $P_3$ | $2$ | $6$ | $3$ | $9$ | $9 - 2 = 7$ | $3 - 2 = 1$ |
| $P_4$ | $4$ | $4$ | $11$ | $15$ | $15 - 4 = 11$ | $11 - 4 = 7$ |
| $P_5$ | $5$ | $2$ | $9$ | $11$ | $11 - 5 = 6$ | $9 - 5 = 4$ |

**d) Thời gian chờ đợi trung bình:**

$$\overline{T}_{\text{chờ}} = \frac{T_{\text{chờ}}(P_1) + T_{\text{chờ}}(P_2) + T_{\text{chờ}}(P_3) + T_{\text{chờ}}(P_4) + T_{\text{chờ}}(P_5)}{5} = \frac{0 + 14 + 1 + 7 + 4}{5} = \frac{26}{5} = 5{,}2 \text{ (đơn vị thời gian)}$$

*(Thời gian lưu hệ thống trung bình là $\overline{T}_{\text{ht}} = \dfrac{3 + 22 + 7 + 11 + 6}{5} = \dfrac{49}{5} = 9{,}8$ đơn vị thời gian).*

*(Ghi chú tham khảo nếu hiểu theo biến thể **SJF có trưng dụng — SRTF**)*:
Nếu áp dụng biến thể có trưng dụng (khi một tiến trình mới đến có thời gian CPU ngắn hơn thời gian còn lại của tiến trình đang chạy thì chiếm CPU ngay): tại $t = 4$, $P_3$ còn $5 > P_4(4)$ nên $P_4$ chiếm CPU; tại $t = 5$, $P_4$ còn $3 > P_5(2)$ nên $P_5$ chiếm CPU và chạy xong ở $t = 7$; tiếp đó $P_4$ chạy phần còn lại $(7\text{--}10)$, $P_3$ chạy $(10\text{--}15)$ và $P_2$ chạy $(15\text{--}23)$. Khi đó sơ đồ Gantt là `P1(0-3) | P3(3-4) | P4(4-5) | P5(5-7) | P4(7-10) | P3(10-15) | P2(15-23)`, thời gian chờ lần lượt là $P_1: 0$, $P_2: 14$, $P_3: 7$, $P_4: 2$, $P_5: 0$, và thời gian chờ trung bình là $\dfrac{23}{5} = 4{,}6$. Tuy nhiên, theo chuẩn đề thi HUST, tên gọi **SJF** không kèm "có trưng dụng" chỉ phương án không trưng dụng ($\overline{T}_{\text{chờ}} = 5{,}2$) trình bày chính ở trên.

---

**2. Cơ chế chuyển đổi địa chỉ với chiến lược phân trang và bài tập áp dụng:**

**a) Cơ chế chuyển đổi địa chỉ với chiến lược phân trang (*Paging*):**

Trong chiến lược phân trang, bộ nhớ vật lý được chia thành các khối cố định bằng nhau gọi là **khung trang (*frames*)**, không gian địa chỉ logic của tiến trình được chia thành các **trang (*pages*)** có cùng kích thước $S_{\text{trang}} = 2^n$ bytes. Mỗi tiến trình có một **Bảng trang (*Page Table*)** được lưu trong bộ nhớ chính (trỏ bởi thanh ghi `PTBR` — *Page Table Base Register* và kiểm tra giới hạn bởi `PTLR`), dùng để ánh xạ từ số hiệu trang logic $p$ sang số hiệu khung trang vật lý $f$.

Quy trình phần cứng `MMU` chuyển đổi một địa chỉ logic do CPU phát ra thành địa chỉ vật lý gồm các bước:

1. **Tách địa chỉ logic thành cặp $\langle p, d\rangle$:**
   - Nếu không gian địa chỉ logic có kích thước $2^m$ bytes và kích thước mỗi trang là $2^n$ bytes, thì địa chỉ logic $m$ bit được tách thành:
     - $m - n$ bit cao biểu diễn **số hiệu trang ($p$)** ($p = \lfloor \text{Địa chỉ logic} / S_{\text{trang}} \rfloor$).
     - $n$ bit thấp biểu diễn **độ lệch trong trang ($d$)** ($d = \text{Địa chỉ logic} \bmod S_{\text{trang}}$).
2. **Kiểm tra hợp lệ và tra Bảng trang (*Page Table*):**
   - Kiểm tra $0 \le p < \text{số trang của tiến trình}$ (và $0 \le d < S_{\text{trang}}$). Nếu $p$ vượt quá kích thước bảng trang thì phát sinh lỗi truy nhập bộ nhớ ngoài phạm vi.
   - Dùng $p$ làm chỉ số tra vào Bảng trang (hoặc tra trước trong bộ đệm nhanh **TLB** — *Translation Look-aside Buffer* để tăng tốc; nếu *TLB miss* mới tra Bảng trang trong RAM) để lấy ra **số hiệu khung trang vật lý $f$** tương ứng (cùng kiểm tra bit *valid/invalid* xem trang đã được nạp vào RAM hay chưa).
3. **Tạo địa chỉ vật lý:**
   - Độ lệch $d$ được giữ nguyên không đổi. Phần cứng ghép trực tiếp số hiệu khung trang $f$ (ở các bit cao) với độ lệch $d$ ($n$ bit thấp) để tạo thành địa chỉ vật lý:

     $$\text{Địa chỉ vật lý} = f \times S_{\text{trang}} + d$$

Sơ đồ phần cứng chuyển đổi địa chỉ phân trang:

```text
  CPU ---> [  p  |  d  ]  (Địa chỉ logic)
              |     |
              v     |
     +------------+ |
     | Page Table | |
     | ...        | |
     | p  -->  f  | |
     | ...        | |
     +------------+ |
              |     |
              v     v
           [  f  |  d  ]  (Địa chỉ vật lý) ---> RAM
```

**b) Xác định địa chỉ truy cập vật lý cho địa chỉ logic $(2, 150)$:**

- **Phân tích các thông số hệ thống:**
  - Số trang trong không gian địa chỉ logic: $8 = 2^3$ trang (đánh số từ $0$ đến $7$) $\Rightarrow$ số hiệu trang $p$ cần $3$ bit để biểu diễn.
  - Kích thước mỗi trang (và mỗi khung trang): $S_{\text{trang}} = 1\text{ KB} = 1024\text{ bytes} = 2^{10}\text{ bytes}$ $\Rightarrow$ độ lệch $d$ cần $10$ bit để biểu diễn ($0 \le d \le 1023$).
  - Tổng kích thước không gian địa chỉ logic: $8 \times 1\text{ KB} = 8\text{ KB} = 2^{13}\text{ bytes}$ $\Rightarrow$ địa chỉ logic dài $13$ bit.
  - Kích thước bộ nhớ vật lý: $4\text{ KB} = 4096\text{ bytes} = 2^{12}\text{ bytes}$ $\Rightarrow$ địa chỉ vật lý dài $12$ bit; tổng số khung trang vật lý là $\dfrac{4\text{ KB}}{1\text{ KB}} = 4 = 2^2$ khung trang (đánh số từ $0$ đến $3$, dùng $2$ bit để biểu diễn $f$).
- **Kiểm tra địa chỉ logic $(p, d) = (2, 150)$:**
  - Số hiệu trang $p = 2$ thỏa mãn $0 \le 2 < 8$ (hợp lệ).
  - Độ lệch $d = 150$ thỏa mãn $0 \le 150 < 1024$ (hợp lệ).
  - (Nếu biểu diễn tuyến tính dưới dạng số nguyên thập phân, địa chỉ logic là $2 \times 1024 + 150 = 2198$; dạng nhị phân $13$ bit là $\underbrace{010}_{p = 2}\,\underbrace{0010010110}_{d = 150}$).
- **Tra bảng trang và tính địa chỉ vật lý:**
  - Theo đề bài, trang $p = 2$ được nạp vào khung trang $f = 1$ (thỏa mãn $0 \le 1 < 4$).
  - **Theo công thức đại số:**

    $$\text{Địa chỉ vật lý} = f \times S_{\text{trang}} + d = 1 \times 1024 + 150 = 1174 \text{ (byte thứ } 1174 \text{ trong RAM)}$$

  - **Kiểm chứng bằng phép ghép bit nhị phân ($12$ bit):**
    - $f = 1 = (01)_2$ ($2$ bit cao).
    - $d = 150 = (0010010110)_2$ ($10$ bit thấp).
    - Ghép lại thu được địa chỉ vật lý:

      $$(01\,0010010110)_2 = 1 \times 2^{10} + 150 = 1024 + 150 = 1174 = (\text{496})_{16}$$

**Kết luận:** Địa chỉ truy cập vật lý tương ứng với địa chỉ logic $(2, 150)$ là **$1174$** (hay $1174_{10} = \text{0x496}$, nằm tại byte có độ lệch $150$ trong khung trang số $1$).

---

### Câu 3 (3đ)

#### 1. Đề bài
Trạng thái của hệ thống được biểu diễn bằng thuật toán người quản lý nhà băng như sau:

| Tiến trình | Allocation ($R_1$) | Allocation ($R_2$) | Allocation ($R_3$) | Max ($R_1$) | Max ($R_2$) | Max ($R_3$) | Available ($R_1, R_2, R_3$) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $P_0$ | $0$ | $1$ | $0$ | $7$ | $5$ | $3$ | $(3, 3, 2)$ |
| $P_1$ | $2$ | $0$ | $0$ | $3$ | $2$ | $2$ | |
| $P_2$ | $3$ | $0$ | $2$ | $9$ | $0$ | $2$ | |
| $P_3$ | $2$ | $1$ | $1$ | $2$ | $2$ | $2$ | |
| $P_4$ | $0$ | $0$ | $2$ | $4$ | $3$ | $3$ | |

1. Hệ thống có an toàn không ?
2. Nếu $P_1$ yêu cầu tài nguyên $(1, 0, 2)$ thì yêu cầu có được đáp ứng không ?

#### 2. Kiến thức sử dụng
- **Phòng tránh bế tắc (*Deadlock Avoidance*) & Thuật toán Người quản lý nhà băng (Banker's Algorithm — E. W. Dijkstra) (Chương 2, Mục 5.3; Bản đồ kiến thức Mục 45 *Trạng thái an toàn (Safe State) & Chuỗi an toàn* và Mục 46 *Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*):**
  - **Các cấu trúc dữ liệu:**
    - $\text{Available}[j]$: số lượng đơn vị tài nguyên kiểu $R_j$ đang rỗi (đề bài cho sẵn $\text{Available} = (3, 3, 2)$).
    - $\text{Allocation}[i][j]$: số lượng tài nguyên $R_j$ đã cấp phát cho tiến trình $P_i$.
    - $\text{Max}[i][j]$: nhu cầu tối đa của tiến trình $P_i$ đối với $R_j$.
    - $\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$: nhu cầu tài nguyên còn có thể xin thêm của $P_i$.
  - **Thuật toán kiểm tra an toàn `Safe()`:**
    1. Khởi tạo $\text{Work} = \text{Available}$, $\text{Finish}[i] = \text{FALSE}$ với mọi $i \in \{0, 1, 2, 3, 4\}$.
    2. Tìm $i$ thỏa mãn $\text{Finish}[i] == \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ (so sánh từng thành phần). Nếu không tìm được $i$ nào, sang bước 4.
    3. Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$, $\text{Finish}[i] = \text{TRUE}$, ghi $P_i$ vào chuỗi an toàn và lặp lại bước 2.
    4. Nếu $\text{Finish}[i] == \text{TRUE}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn**; ngược lại hệ thống ở **trạng thái không an toàn**.
  - **Thuật toán yêu cầu cấp phát tài nguyên `Resource-Request` cho tiến trình $P_i$ với $\text{Request}_i$:**
    1. Kiểm tra $\text{Request}_i \le \text{Need}[i]$. Nếu sai, báo lỗi vượt mức khai báo tối đa.
    2. Kiểm tra $\text{Request}_i \le \text{Available}$. Nếu sai, $P_i$ phải chờ do chưa đủ tài nguyên rỗi.
    3. Giả định cấp phát tạm thời:
       - $\text{Available}' = \text{Available} - \text{Request}_i$
       - $\text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}_i$
       - $\text{Need}'[i] = \text{Need}[i] - \text{Request}_i$

       Chạy lại thuật toán `Safe()` trên trạng thái giả định: nếu an toàn thì cấp phát chính thức; nếu không an toàn thì hoàn trả lại trạng thái cũ và bắt $P_i$ chờ.

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định dữ liệu đầu vào:** Bảng đề bài đã cung cấp sẵn cột `Available` $= (3, 3, 2)$ (không phải `Total`, nên không trừ đi $\sum \text{Allocation}$; nếu muốn kiểm chứng cuối thuật toán thì tổng tài nguyên hệ thống là $\text{Total} = \text{Available} + \sum \text{Allocation} = (3, 3, 2) + (7, 2, 5) = (10, 5, 7)$).
- **Ý 1:** Tính ma trận `Need = Max - Allocation` cho cả $5$ tiến trình, sau đó chạy từng bước thuật toán `Safe()` (duyệt theo thứ tự $P_0 \to P_4$), ghi rõ ở mỗi bước vì sao tiến trình trước bị loại và tiến trình được chọn thỏa mãn điều kiện nào, kèm bảng tóm tắt `Work` và `Finish`.
- **Ý 2:** Kiểm tra tuần tự đủ cả $2$ điều kiện $\text{Request}_1 \le \text{Need}[1]$ và $\text{Request}_1 \le \text{Available}$, lập trạng thái giả định mới (`Available'`, `Allocation'`, `Need'`), rồi chạy đầy đủ $5$ bước của `Safe()` trên trạng thái giả định trước khi kết luận.
- **Lỗi dễ mất điểm:** Nhầm `Available` thành `Total`; quên tính bảng `Need` trước khi chạy `Safe()`; hoặc ở ý 2 không kiểm tra điều kiện $\text{Request}_1 \le \text{Need}[1]$, hoặc chỉ kết luận "được" mà không chạy lại đầy đủ bảng vết của thuật toán `Safe()`.

#### 4. Lời giải chuẩn tự luận

**1. Kiểm tra trạng thái an toàn của hệ thống:**

Trước hết, ta tính ma trận $\text{Need} = \text{Max} - \text{Allocation}$ cho từng tiến trình:

- $\text{Need}[0] = (7, 5, 3) - (0, 1, 0) = (7, 4, 3)$
- $\text{Need}[1] = (3, 2, 2) - (2, 0, 0) = (1, 2, 2)$
- $\text{Need}[2] = (9, 0, 2) - (3, 0, 2) = (6, 0, 0)$
- $\text{Need}[3] = (2, 2, 2) - (2, 1, 1) = (0, 1, 1)$
- $\text{Need}[4] = (4, 3, 3) - (0, 0, 2) = (4, 3, 1)$

Bảng giá trị `Need` và `Available`:

| Tiến trình | $\text{Need}[R_1]$ | $\text{Need}[R_2]$ | $\text{Need}[R_3]$ | $\text{Available}$ ban đầu |
| :---: | :---: | :---: | :---: | :---: |
| $P_0$ | $7$ | $4$ | $3$ | $(3, 3, 2)$ |
| $P_1$ | $1$ | $2$ | $2$ | |
| $P_2$ | $6$ | $0$ | $0$ | |
| $P_3$ | $0$ | $1$ | $1$ | |
| $P_4$ | $4$ | $3$ | $1$ | |

Chạy thuật toán kiểm tra an toàn `Safe()` với khởi tạo $\text{Work} = \text{Available} = (3, 3, 2)$ và $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$ (duyệt theo thứ tự chỉ số tăng dần $P_0 \to P_4$):

- **Bước 1:** Với $\text{Work} = (3, 3, 2)$:
  - $P_0$: $\text{Need}[0] = (7, 4, 3) \not\le (3, 3, 2)$ (thiếu $R_1, R_2, R_3$).
  - $P_1$: $\text{Need}[1] = (1, 2, 2) \le (3, 3, 2)$ (**thỏa mãn** vì $1 \le 3,\; 2 \le 3,\; 2 \le 2$).
  - Chọn **$P_1$** thực thi và thu hồi tài nguyên:

    $$\text{Work} = (3, 3, 2) + (2, 0, 0) = (5, 3, 2), \quad \text{Finish} = [\text{FALSE}, \text{TRUE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$$

- **Bước 2:** Với $\text{Work} = (5, 3, 2)$:
  - $P_0$: $\text{Need}[0] = (7, 4, 3) \not\le (5, 3, 2)$ (thiếu $R_1, R_2, R_3$).
  - $P_2$: $\text{Need}[2] = (6, 0, 0) \not\le (5, 3, 2)$ (thiếu $R_1$: $6 > 5$).
  - $P_3$: $\text{Need}[3] = (0, 1, 1) \le (5, 3, 2)$ (**thỏa mãn** vì $0 \le 5,\; 1 \le 3,\; 1 \le 2$).
  - Chọn **$P_3$** thực thi và thu hồi tài nguyên:

    $$\text{Work} = (5, 3, 2) + (2, 1, 1) = (7, 4, 3), \quad \text{Finish} = [\text{FALSE}, \text{TRUE}, \text{FALSE}, \text{TRUE}, \text{FALSE}]$$

- **Bước 3:** Với $\text{Work} = (7, 4, 3)$:
  - $P_0$: $\text{Need}[0] = (7, 4, 3) \le (7, 4, 3)$ (**thỏa mãn** vì $7 \le 7,\; 4 \le 4,\; 3 \le 3$).
  - Chọn **$P_0$** thực thi và thu hồi tài nguyên:

    $$\text{Work} = (7, 4, 3) + (0, 1, 0) = (7, 5, 3), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{FALSE}, \text{TRUE}, \text{FALSE}]$$

- **Bước 4:** Với $\text{Work} = (7, 5, 3)$:
  - $P_2$: $\text{Need}[2] = (6, 0, 0) \le (7, 5, 3)$ (**thỏa mãn** vì $6 \le 7,\; 0 \le 5,\; 0 \le 3$).
  - Chọn **$P_2$** thực thi và thu hồi tài nguyên:

    $$\text{Work} = (7, 5, 3) + (3, 0, 2) = (10, 5, 5), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}, \text{FALSE}]$$

- **Bước 5:** Với $\text{Work} = (10, 5, 5)$:
  - $P_4$: $\text{Need}[4] = (4, 3, 1) \le (10, 5, 5)$ (**thỏa mãn** vì $4 \le 10,\; 3 \le 5,\; 1 \le 5$).
  - Chọn **$P_4$** thực thi và thu hồi tài nguyên:

    $$\text{Work} = (10, 5, 5) + (0, 0, 2) = (10, 5, 7), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}]$$

Bảng tóm tắt vết chạy thuật toán `Safe()`:

| Bước | Tiến trình chọn | `Work` trước | `Need[i]` | Điều kiện $\text{Need}[i] \le \text{Work}$ | `Allocation[i]` | `Work` sau | `Finish` sau bước (`[P0, P1, P2, P3, P4]`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Khởi tạo | — | $(3, 3, 2)$ | — | — | — | $(3, 3, 2)$ | `[F, F, F, F, F]` |
| $1$ | $P_1$ | $(3, 3, 2)$ | $(1, 2, 2)$ | Thỏa mãn | $(2, 0, 0)$ | $(5, 3, 2)$ | `[F, T, F, F, F]` |
| $2$ | $P_3$ | $(5, 3, 2)$ | $(0, 1, 1)$ | Thỏa mãn | $(2, 1, 1)$ | $(7, 4, 3)$ | `[F, T, F, T, F]` |
| $3$ | $P_0$ | $(7, 4, 3)$ | $(7, 4, 3)$ | Thỏa mãn | $(0, 1, 0)$ | $(7, 5, 3)$ | `[T, T, F, T, F]` |
| $4$ | $P_2$ | $(7, 5, 3)$ | $(6, 0, 0)$ | Thỏa mãn | $(3, 0, 2)$ | $(10, 5, 5)$ | `[T, T, T, T, F]` |
| $5$ | $P_4$ | $(10, 5, 5)$ | $(4, 3, 1)$ | Thỏa mãn | $(0, 0, 2)$ | $(10, 5, 7)$ | `[T, T, T, T, T]` |

*(Kiểm chứng bảo toàn tài nguyên: $\sum \text{Allocation} + \text{Available} = (7, 2, 5) + (3, 3, 2) = (10, 5, 7)$, khớp đúng giá trị `Work` cuối cùng).*

**Kết luận ý 1:** Vì $\text{Finish}[i] = \text{TRUE}$ với mọi $i \in \{0, 1, 2, 3, 4\}$, **hệ thống đang ở trạng thái an toàn**. Một chuỗi an toàn tìm được là $\langle P_1, P_3, P_0, P_2, P_4 \rangle$ *(ngoài ra hệ thống còn các chuỗi an toàn hợp lệ khác như $\langle P_1, P_3, P_4, P_0, P_2 \rangle$, $\langle P_1, P_3, P_4, P_2, P_0 \rangle$, $\dots$)*.

---

**2. Xét yêu cầu cấp phát thêm của $P_1$: $\text{Request}_1 = (1, 0, 2)$:**

Thực hiện thuật toán xử lý yêu cầu `Resource-Request` cho $P_1$:

- **Bước 1 (Kiểm tra $\text{Request}_1 \le \text{Need}[1]$):**

  $$\text{Request}_1 = (1, 0, 2) \le \text{Need}[1] = (1, 2, 2) \quad (\text{vì } 1 \le 1,\; 0 \le 2,\; 2 \le 2)$$

  Điều kiện 1 **thỏa mãn** (không vượt quá nhu cầu tối đa đã khai báo).

- **Bước 2 (Kiểm tra $\text{Request}_1 \le \text{Available}$):**

  $$\text{Request}_1 = (1, 0, 2) \le \text{Available} = (3, 3, 2) \quad (\text{vì } 1 \le 3,\; 0 \le 3,\; 2 \le 2)$$

  Điều kiện 2 **thỏa mãn** (tài nguyên đang rỗi đủ cấp phát).

- **Bước 3 (Giả định cấp phát tạm thời và chạy lại `Safe()`):**
  Cập nhật trạng thái giả định mới:
  - $\text{Available}' = \text{Available} - \text{Request}_1 = (3, 3, 2) - (1, 0, 2) = (2, 3, 0)$
  - $\text{Allocation}'[1] = \text{Allocation}[1] + \text{Request}_1 = (2, 0, 0) + (1, 0, 2) = (3, 0, 2)$
  - $\text{Need}'[1] = \text{Need}[1] - \text{Request}_1 = (1, 2, 2) - (1, 0, 2) = (0, 2, 0)$
  - Các tiến trình $P_0, P_2, P_3, P_4$ giữ nguyên `Allocation` và `Need`.

  Bảng trạng thái giả định `Allocation'` và `Need'`:

  | Tiến trình | `Allocation'` | `Need'` | `Available'` |
  | :---: | :---: | :---: | :---: |
  | $P_0$ | $(0, 1, 0)$ | $(7, 4, 3)$ | $(2, 3, 0)$ |
  | $P_1$ | $(3, 0, 2)$ | $(0, 2, 0)$ | |
  | $P_2$ | $(3, 0, 2)$ | $(6, 0, 0)$ | |
  | $P_3$ | $(2, 1, 1)$ | $(0, 1, 1)$ | |
  | $P_4$ | $(0, 0, 2)$ | $(4, 3, 1)$ | |

  Chạy thuật toán `Safe()` trên trạng thái giả định với $\text{Work} = \text{Available}' = (2, 3, 0)$ và $\text{Finish} = [\text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$:

  - **Bước 1:** Với $\text{Work} = (2, 3, 0)$:
    - $P_0$: $\text{Need}'[0] = (7, 4, 3) \not\le (2, 3, 0)$ (thiếu $R_1, R_2, R_3$).
    - $P_1$: $\text{Need}'[1] = (0, 2, 0) \le (2, 3, 0)$ (**thỏa mãn** vì $0 \le 2,\; 2 \le 3,\; 0 \le 0$).
    - Chọn **$P_1$** thực thi và thu hồi tài nguyên:

      $$\text{Work} = (2, 3, 0) + (3, 0, 2) = (5, 3, 2), \quad \text{Finish} = [\text{FALSE}, \text{TRUE}, \text{FALSE}, \text{FALSE}, \text{FALSE}]$$

  - **Bước 2:** Với $\text{Work} = (5, 3, 2)$:
    - $P_0$: $\text{Need}'[0] = (7, 4, 3) \not\le (5, 3, 2)$ (thiếu $R_1, R_2, R_3$).
    - $P_2$: $\text{Need}'[2] = (6, 0, 0) \not\le (5, 3, 2)$ (thiếu $R_1$: $6 > 5$).
    - $P_3$: $\text{Need}'[3] = (0, 1, 1) \le (5, 3, 2)$ (**thỏa mãn** vì $0 \le 5,\; 1 \le 3,\; 1 \le 2$).
    - Chọn **$P_3$** thực thi và thu hồi tài nguyên:

      $$\text{Work} = (5, 3, 2) + (2, 1, 1) = (7, 4, 3), \quad \text{Finish} = [\text{FALSE}, \text{TRUE}, \text{FALSE}, \text{TRUE}, \text{FALSE}]$$

  - **Bước 3:** Với $\text{Work} = (7, 4, 3)$:
    - $P_0$: $\text{Need}'[0] = (7, 4, 3) \le (7, 4, 3)$ (**thỏa mãn**).
    - Chọn **$P_0$** thực thi và thu hồi tài nguyên:

      $$\text{Work} = (7, 4, 3) + (0, 1, 0) = (7, 5, 3), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{FALSE}, \text{TRUE}, \text{FALSE}]$$

  - **Bước 4:** Với $\text{Work} = (7, 5, 3)$:
    - $P_2$: $\text{Need}'[2] = (6, 0, 0) \le (7, 5, 3)$ (**thỏa mãn**).
    - Chọn **$P_2$** thực thi và thu hồi tài nguyên:

      $$\text{Work} = (7, 5, 3) + (3, 0, 2) = (10, 5, 5), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}, \text{FALSE}]$$

  - **Bước 5:** Với $\text{Work} = (10, 5, 5)$:
    - $P_4$: $\text{Need}'[4] = (4, 3, 1) \le (10, 5, 5)$ (**thỏa mãn**).
    - Chọn **$P_4$** thực thi và thu hồi tài nguyên:

      $$\text{Work} = (10, 5, 5) + (0, 0, 2) = (10, 5, 7), \quad \text{Finish} = [\text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}, \text{TRUE}]$$

  Bảng tóm tắt vết chạy kiểm tra an toàn cho trạng thái giả định:

  | Bước | Tiến trình chọn | `Work` trước | `Need'[i]` | `Allocation'[i]` | `Work` sau | `Finish` sau bước (`[P0, P1, P2, P3, P4]`) |
  | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
  | Khởi tạo | — | $(2, 3, 0)$ | — | — | $(2, 3, 0)$ | `[F, F, F, F, F]` |
  | $1$ | $P_1$ | $(2, 3, 0)$ | $(0, 2, 0)$ | $(3, 0, 2)$ | $(5, 3, 2)$ | `[F, T, F, F, F]` |
  | $2$ | $P_3$ | $(5, 3, 2)$ | $(0, 1, 1)$ | $(2, 1, 1)$ | $(7, 4, 3)$ | `[F, T, F, T, F]` |
  | $3$ | $P_0$ | $(7, 4, 3)$ | $(7, 4, 3)$ | $(0, 1, 0)$ | $(7, 5, 3)$ | `[T, T, F, T, F]` |
  | $4$ | $P_2$ | $(7, 5, 3)$ | $(6, 0, 0)$ | $(3, 0, 2)$ | $(10, 5, 5)$ | `[T, T, T, T, F]` |
  | $5$ | $P_4$ | $(10, 5, 5)$ | $(4, 3, 1)$ | $(0, 0, 2)$ | $(10, 5, 7)$ | `[T, T, T, T, T]` |

**Kết luận ý 2:** Trạng thái giả định sau khi cấp phát vẫn là **trạng thái an toàn** (với chuỗi an toàn $\langle P_1, P_3, P_0, P_2, P_4 \rangle$). Do đó, **yêu cầu tài nguyên $(1, 0, 2)$ của $P_1$ ĐƯỢC ĐÁP ỨNG ngay lập tức**.

---

### Câu 4 (2đ)

#### 1. Đề bài
Kết quả lệnh `ls` hiển thị nội dung của một thư mục trên Linux như sau:

```text
drwx---r-x alice student   48   2019-09-02 08:08 data1
-rwxr-x--- alice student   48   2019-09-02 18:08 data2
```

1. Cho biết `data1`, `data2` là đối tượng kiểu file hay thư mục ? Giải thích phân quyền của $2$ đối tượng trên.
2. Sử dụng tài khoản `root`, tạo các tài khoản người dùng `bob`, `carol` và phân quyền để:
   - `bob` được quyền đọc, ghi với `data1`
   - `carol` không có quyền đối với `data1`
   - Phân quyền của `alice` không thay đổi

#### 2. Kiến thức sử dụng
- **Hệ thống tệp và cơ chế phân quyền chuẩn POSIX trên Linux (ngoài giáo trình C1–C5, theo chuẩn thực hành Linux trong `hust-exam-solver`):**
  - **Cấu trúc chuỗi phân quyền $10$ ký tự của lệnh `ls -l`:**
    - Ký tự thứ $1$: kiểu đối tượng (`d` = thư mục *directory*; `-` = tệp thông thường *regular file*; `l` = liên kết mềm *symbolic link*...).
    - Ký tự $2\text{--}4$: quyền của **chủ sở hữu** (`owner` / `u`).
    - Ký tự $5\text{--}7$: quyền của **nhóm sở hữu** (`group` / `g`).
    - Ký tự $8\text{--}10$: quyền của **những người dùng còn lại** (`others` / `o`).
  - **Ý nghĩa từng bit quyền (`r` = $4$, `w` = $2$, `x` = $1$, `-` = $0$):**
    - *Đối với tệp thông thường (`-`):* `r` cho phép đọc nội dung tệp; `w` cho phép ghi/sửa nội dung tệp; `x` cho phép chạy tệp như chương trình/script.
    - *Đối với thư mục (`d`):* `r` cho phép liệt kê danh sách tên tệp/thư mục con bên trong (`ls`); `w` cho phép tạo mới, xóa hoặc đổi tên tệp/thư mục con bên trong (cần kết hợp với `x`); `x` cho phép đi vào thư mục (`cd`) và truy nhập thông tin inode/nội dung các mục bên trong.
  - **Các lệnh quản trị người dùng, nhóm và phân quyền trên Linux:** `useradd`, `passwd`, `groupadd`, `usermod`, `chown`, `chgrp`, `chmod` (cùng tùy chọn `setfacl` cho POSIX ACL).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1:** Quan sát đúng ký tự đầu tiên (`d` ở `data1`, `-` ở `data2`) để phân loại chính xác, đồng thời giải thích đầy đủ cả $3$ bộ quyền (`owner`, `group`, `others`), chủ sở hữu (`alice`), nhóm sở hữu (`student`), giá trị bát phân (`705` và `750`), và nhấn mạnh sự khác biệt ý nghĩa của `r`, `w`, `x` giữa thư mục `data1` với tệp `data2`.
- **Ý 2:**
  - Phân tích trạng thái ban đầu của `data1`: `drwx---r-x alice student` (`705`). Điểm mấu chốt là `others` đang có quyền `r-x` (nên nếu tạo `carol` mà không bỏ quyền `o`, `carol` vẫn đọc và vào được `data1`!), còn nhóm `student` đang có `---` (và hơn nữa `student` đang là nhóm của `data2` có quyền `r-x`).
  - Do đó, giải pháp chuẩn POSIX UGO sạch nhất là: tạo `bob` và `carol` (khi tạo `bob` bằng `useradd -m bob`, Linux tạo nhóm chính riêng cùng tên `bob` không chứa `carol`; hoặc dùng `groupadd` tạo nhóm riêng cho `bob`), đổi nhóm sở hữu của `data1` sang nhóm `bob` bằng `chgrp bob data1`, rồi đặt quyền `chmod 770 data1` (`drwxrwx---`): `alice` giữ nguyên `rwx`, `bob` có `rwx` (đọc, ghi và truy nhập thư mục `data1`), `carol` (thuộc `others`) nhận `---` (không có quyền gì với `data1`), đồng thời không làm ảnh hưởng tới nhóm `student` trên `data2`.
  - Trình bày thêm phương án dùng ACL (`setfacl`) trong trường hợp đề bài muốn giữ nguyên nhóm `student` của `data1`.
- **Lỗi dễ mất điểm:** Nhầm `w` trên thư mục mà quên bit `x` (cấp `chmod 760` thay vì `770`, khiến `bob` không thể `cd` vào hoặc tạo/đọc tệp trong `data1`); quên thu hồi quyền `r-x` của `others` (`o-rx`) khiến `carol` vẫn đọc được `data1`; hoặc giải thích thiếu cột chủ sở hữu `alice` và nhóm `student`.

#### 4. Lời giải chuẩn tự luận

**1. Xác định loại đối tượng và giải thích phân quyền của `data1`, `data2`:**

- **Loại đối tượng:**
  - **`data1` là thư mục (*directory*)**: vì ký tự đầu tiên trong chuỗi quyền `drwx---r-x` là **`d`**.
  - **`data2` là tệp tin thông thường (*regular file*)**: vì ký tự đầu tiên trong chuỗi quyền `-rwxr-x---` là **`-`**.

- **Giải thích chi tiết phân quyền của từng đối tượng:**
  - **Đối với thư mục `data1` (`drwx---r-x alice student` — mã bát phân `705`):**
    - Chủ sở hữu (`owner`) là **`alice`**, nhóm sở hữu (`group`) là **`student`**.
    - **`rwx` (vị trí 2–4, `owner` = `alice`, giá trị $7$):** `alice` có toàn quyền trên thư mục `data1`: được liệt kê danh sách các mục bên trong (`r`), được tạo mới/xóa/đổi tên tệp và thư mục con bên trong (`w`), và được đi vào (`cd`) để truy nhập các đối tượng bên trong (`x`).
    - **`---` (vị trí 5–7, `group` = `student`, giá trị $0$):** các thành viên thuộc nhóm `student` (ngoài chủ sở hữu `alice`) không có bất kỳ quyền nào trên `data1` (không liệt kê được, không ghi được, không đi vào được).
    - **`r-x` (vị trí 8–10, `others`, giá trị $5$):** những người dùng khác (không phải `alice` và không thuộc nhóm `student`) có quyền liệt kê nội dung thư mục (`r`) và quyền đi vào thư mục (`x`), nhưng không có quyền tạo/xóa/đổi tên tệp hoặc thư mục con bên trong (`-` ở vị trí `w`).

  - **Đối với tệp `data2` (`-rwxr-x--- alice student` — mã bát phân `750`):**
    - Chủ sở hữu (`owner`) là **`alice`**, nhóm sở hữu (`group`) là **`student`**.
    - **`rwx` (vị trí 2–4, `owner` = `alice`, giá trị $7$):** `alice` có toàn quyền đọc nội dung (`r`), chỉnh sửa/ghi đè nội dung (`w`) và thực thi tệp như chương trình (`x`).
    - **`r-x` (vị trí 5–7, `group` = `student`, giá trị $5$):** các thành viên thuộc nhóm `student` (ngoài `alice`) có quyền đọc (`r`) và thực thi tệp (`x`), nhưng không có quyền sửa/ghi vào tệp (`-` ở vị trí `w`).
    - **`---` (vị trí 8–10, `others`, giá trị $0$):** tất cả người dùng khác không có bất kỳ quyền nào đối với tệp `data2`.

---

**2. Các câu lệnh thực hiện bằng tài khoản `root`:**

Phân tích yêu cầu: ban đầu `data1` có trạng thái `drwx---r-x alice student`. Để `alice` giữ nguyên `rwx`, `bob` đọc/ghi được trong thư mục `data1` (cần đủ `rwx` trên thư mục vì thao tác ghi vào thư mục đòi hỏi cả `w` và `x`), và `carol` không có quyền gì trên `data1` (`---`), ta phải vừa cấp quyền cho `bob`, vừa **loại bỏ quyền `r-x` đang mở sẵn cho `others`**.

**Cách 1 — Dùng cơ chế phân quyền POSIX chuẩn (`useradd`, `chgrp`, `chmod`):**

1. **Tạo tài khoản người dùng `bob` và `carol`:**

   ```bash
   useradd -m bob
   passwd bob
   useradd -m carol
   passwd carol
   ```

   *(Theo mặc định trên đa số bản phân phối Linux, `useradd -m bob` sẽ tạo tài khoản `bob` kèm nhóm chính riêng tên `bob` không chứa `carol`. Nếu hệ thống không tự tạo nhóm riêng theo tên người dùng, chạy thêm `groupadd grp_bob` và `usermod -aG grp_bob bob`, rồi thay `bob` ở lệnh `chgrp` dưới đây bằng `grp_bob`).*

2. **Đổi nhóm sở hữu của `data1` sang nhóm `bob` và thiết lập quyền `770` (`drwxrwx---`):**

   ```bash
   chgrp bob data1
   chmod 770 data1
   ```

   *(Hoặc dùng cú pháp ký tự tương đương cho bước `chmod`: `chmod g=rwx,o= data1`. Lưu ý dùng riêng nhóm `bob` thay vì đưa `bob` vào nhóm `student` giúp `bob` không vô tình nhận thêm quyền `r-x` trên tệp `data2` và không mở quyền `data1` cho các thành viên khác của nhóm `student`. Nếu bên trong thư mục `data1` đã tồn tại sẵn các tệp/thư mục con mà muốn `bob` cũng đọc/ghi được toàn bộ dữ liệu bên trong, chạy thêm: `chgrp -R bob data1` và `chmod -R g+rwX,o-rwx data1`).*

3. **Kiểm tra kết quả sau khi thực hiện (`ls -ld data1`):**

   ```text
   drwxrwx--- 2 alice bob 48 ... data1
   ```

   - **`alice` (`owner`):** vẫn giữ quyền `rwx` (không thay đổi).
   - **`bob` (thành viên nhóm `bob`):** có quyền `rwx` (đọc, ghi và truy nhập thư mục `data1`).
   - **`carol` (thuộc `others`, không phải `alice` và không thuộc nhóm `bob`):** có quyền `---` (không có bất kỳ quyền nào đối với `data1`).

**Cách 2 — Phương án bổ sung bằng POSIX ACL (nếu muốn giữ nguyên nhóm sở hữu `student` của `data1`):**

```bash
useradd -m bob
passwd bob
useradd -m carol
passwd carol
chmod o-rx data1
setfacl -m u:bob:rwx data1
setfacl -m u:carol:--- data1
```

*(Với lệnh `chmod o-rx data1`, mọi `others` bị thu hồi quyền thành `---`; `alice` vẫn giữ `rwx`; ACL cấp riêng `rwx` cho `bob` và khóa `---` đối với `carol`, trong khi `data1` vẫn giữ nguyên `alice student`).*
