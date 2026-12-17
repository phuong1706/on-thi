# Đáp Án Chi Tiết — Kỳ 20211 (K64 — Đề 1 & Đề 2) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20211_K64.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20211 (K64 — `HDH_CK_20211_K64.pdf`)

### Câu 1 (4đ)

#### 1. Đề bài
1. Mô tả cơ chế chuyển đổi địa chỉ với chiến lược quản lý bộ nhớ kiểu phân đoạn. Phân đoạn bộ nhớ có thể xảy ra hay không?
2. Hệ thống có kích thước bộ nhớ $128\text{K}$. Các tiến trình yêu cầu bộ nhớ theo thứ tự sau:

| Tiến trình | Yêu cầu |
| :--- | :--- |
| $P_0$ | Yêu cầu $17\text{K}$ |
| $P_1$ | Yêu cầu $6\text{K}$ |
| $P_2$ | Yêu cầu $63\text{K}$ |
| $P_3$ | Yêu cầu $9\text{K}$ |

a) Vẽ sơ đồ mô tả hiện trạng bộ nhớ hệ thống với các yêu cầu cấp phát trên sử dụng chiến lược **Buddy Allocation**.  
b) Hệ thống có phân đoạn (*fragmentation*) không? Xác định kích thước bộ nhớ phân đoạn (nếu có).

#### 2. Kiến thức sử dụng
- **Chiến lược phân đoạn (*Segmentation*) và Cơ chế chuyển đổi địa chỉ $\langle s, d \rangle$ — Chương 3, Mục 2.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 56 (*Chiến lược 3: Phân đoạn (Segmentation) & Bảng quản lý đoạn*) & Mục 57 (*Quy trình kiểm tra & chuyển đổi địa chỉ phân đoạn `<s, d>`*):**
  - Chương trình được chia theo cấu trúc logic tự nhiên thành nhiều đoạn (*segments*: đoạn mã lệnh chính, thủ tục con, ngăn xếp, dữ liệu...). Mỗi địa chỉ logic có dạng cặp hai thành phần $\langle s, d \rangle$, trong đó $s$ là số hiệu đoạn (*Segment number*) và $d$ là độ lệch (*Offset*) tính từ đầu đoạn.
  - Mỗi tiến trình có một **Bảng quản lý đoạn** (*Segment Table / SCB*); mỗi mục thứ $s$ chứa cặp thông tin: Địa chỉ cơ sở (*Base / Address*) và Độ dài đoạn (*Limit / Length*).
  - Phần cứng dùng hai thanh ghi: `STBR` (*Segment-Table Base Register*, trỏ tới đầu bảng đoạn) và `STLR` (*Segment-Table Length Register*, lưu tổng số đoạn của tiến trình).
  - Trong chiến lược phân đoạn, kích thước mỗi đoạn vừa khít kích thước thực nên không có phân mảnh trong, nhưng có **phân mảnh ngoài** (*External fragmentation*).
- **Thuật toán cấp phát Buddy (*Buddy Allocation*) — Chương 3, Mục 2.2 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 55 (*Thuật toán cấp phát và hợp nhất Buddy System*):**
  - Bộ nhớ tổng và mọi khối cấp phát đều có kích thước là lũy thừa của $2$ ($2^k$).
  - Với yêu cầu kích thước $s$, chọn kích thước khối nhỏ nhất $2^k$ thỏa mãn $2^{k-1} < s \le 2^k$. Nếu chưa có khối trống kích thước $2^k$, lấy khối trống nhỏ nhất có kích thước lớn hơn $2^k$ rồi chia đôi liên tiếp thành các cặp anh em (*buddies*) cho đến khi thu được khối $2^k$ để cấp phát.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với Ý 1 (Phân đoạn):** Cần nêu đủ cấu trúc địa chỉ logic $\langle s, d \rangle$, cấu trúc bảng đoạn (`Address`/`Base`, `Length`/`Limit`), vai trò hai thanh ghi `STBR`, `STLR`, và đủ $4$ bước kiểm tra hợp lệ – tính địa chỉ vật lý (đặc biệt phải kiểm tra cả $0 \le s < \text{STLR}$ lẫn $0 \le d < \text{Length}$, nếu vi phạm phát sinh ngắt lỗi địa chỉ). Khi trả lời câu hỏi *"Phân đoạn bộ nhớ có thể xảy ra hay không?"* (thuật ngữ *fragmentation* được đề dịch là *"phân đoạn"*), phải tách rạch ròi hai loại: **phân mảnh trong** (không xảy ra) và **phân mảnh ngoài** (có xảy ra).
- **Với Ý 2 (Buddy Allocation):** Quy đổi từng yêu cầu sang lũy thừa của $2$ nhỏ nhất lớn hơn hoặc bằng nó ($17\text{K} \to 32\text{K}$, $6\text{K} \to 8\text{K}$, $63\text{K} \to 64\text{K}$, $9\text{K} \to 16\text{K}$). Vẽ rõ trạng thái phân tách bộ nhớ theo từng bước cấp phát từ $P_0$ đến $P_3$ để thấy vị trí từng khối đã cấp và khối còn trống.
- **Lỗi dễ mất điểm:** Quên kiểm tra điều kiện biên $s < \text{STLR}$ hoặc ghi nhầm $d \le \text{Length}$ (độ lệch hợp lệ phải là $0 \le d < \text{Length}$); nhầm lẫn khi chia đôi khối Buddy (khi cần $8\text{K}$ cho $P_1$ phải tách từ khối trống $32\text{K}$ chứ không tách từ khối $64\text{K}$); hoặc chỉ nêu phần trống còn lại mà quên tính tổng phân mảnh nội của từng tiến trình.

#### 4. Lời giải chuẩn tự luận

**1. Cơ chế chuyển đổi địa chỉ trong chiến lược phân đoạn và vấn đề phân đoạn (phân mảnh) bộ nhớ:**

- **Tổ chức địa chỉ và phần cứng hỗ trợ:**
  - Trong chiến lược quản lý bộ nhớ kiểu phân đoạn (*Segmentation*), không gian địa chỉ logic của tiến trình được chia thành các đoạn (*segments*) có kích thước thay đổi tùy theo ý nghĩa logic (đoạn chương trình chính, đoạn hàm/thủ tục, đoạn dữ liệu, đoạn ngăn xếp...).
  - Địa chỉ logic do CPU sinh ra là cặp hai chiều $\langle s, d \rangle$, trong đó:
    - $s$: số hiệu đoạn (*Segment number*).
    - $d$: địa chỉ tương đối / độ lệch (*Offset*) trong đoạn $s$.
  - Hệ điều hành duy trì cho mỗi tiến trình một **Bảng quản lý đoạn (*Segment Table* / *SCB*)**. Phần tử thứ $s$ trong bảng lưu $2$ thông số của đoạn $s$:
    - `Address` (hay `Base`): địa chỉ vật lý bắt đầu của đoạn trong RAM.
    - `Length` (hay `Limit`): chiều dài thực tế của đoạn.
  - Khối MMU sử dụng $2$ thanh ghi chuyên dụng: `STBR` (chứa địa chỉ bắt đầu của Bảng đoạn trong bộ nhớ) và `STLR` (lưu tổng số lượng đoạn mà tiến trình sử dụng).

- **Quy trình 4 bước chuyển đổi từ địa chỉ logic $\langle s, d \rangle$ sang địa chỉ vật lý:**
  1. **Kiểm tra số hiệu đoạn:** So sánh $s$ với `STLR`. Nếu $s < 0$ hoặc $s \ge \text{STLR}$, phần cứng phát sinh ngắt báo lỗi vượt quá số đoạn hợp lệ của tiến trình.
  2. **Tra cứu Bảng quản lý đoạn:** Dùng `STBR` cộng với chỉ số $s$ (nhân kích thước mỗi mục bảng) để đọc mục thứ $s$ trong bảng đoạn, thu được cặp giá trị $(\text{Address}_s, \text{Length}_s)$.
  3. **Kiểm tra phạm vi độ lệch:** So sánh độ lệch $d$ với chiều dài đoạn $\text{Length}_s$. Nếu $d < 0$ hoặc $d \ge \text{Length}_s$, phần cứng phát sinh ngắt báo lỗi truy nhập bộ nhớ ngoài phạm vi đoạn (*Trap: addressing error*).
  4. **Tính địa chỉ vật lý:** Khi $0 \le d < \text{Length}_s$, địa chỉ vật lý được xác định bởi:

$$\text{Địa chỉ vật lý} = \text{Address}_s + d$$

- **Phân đoạn bộ nhớ (*Fragmentation*) có xảy ra hay không?**
  - **Phân mảnh trong (*Internal fragmentation*): KHÔNG xảy ra.** Lý do là mỗi đoạn được cấp phát một vùng nhớ liên tiếp có kích thước đúng bằng chiều dài thực tế $\text{Length}_s$ của đoạn đó, không có phần dư bị lãng phí bên trong vùng cấp phát.
  - **Phân mảnh ngoài (*External fragmentation*): CÓ xảy ra.** Do các đoạn có kích thước rất khác nhau và được cấp phát/thu hồi động vào RAM theo thời gian, bộ nhớ vật lý dần bị chia nhỏ thành nhiều vùng trống rời rạc không liền kề. Hệ quả là dù tổng dung lượng các vùng trống đủ lớn cho một đoạn mới cần nạp, hệ thống vẫn không thể cấp phát nếu không có vùng trống liên tiếp đơn lẻ nào có kích thước $\ge \text{Length}$ (khắc phục bằng kỹ thuật dồn bộ nhớ — *Compaction*).

---

**2. Mô phỏng cấp phát bộ nhớ theo chiến lược Buddy Allocation ($128\text{K}$):**

**a) Xác định kích thước khối cần cấp và sơ đồ hiện trạng bộ nhớ qua từng bước:**

Quy tắc chọn kích thước khối theo chiến lược Buddy: với yêu cầu dung lượng $s$, cấp khối có kích thước $2^k$ nhỏ nhất thỏa mãn $2^{k-1} < s \le 2^k$.

- **Ban đầu:** Bộ nhớ là một khối trống duy nhất $[0\text{K} \dots 128\text{K})$ kích thước $128\text{K}$.
- **Bước 1 — $P_0$ yêu cầu $17\text{K}$:**
  - Vì $16 < 17 \le 32$ nên $P_0$ cần khối kích thước $2^5 = 32\text{K}$.
  - Chia đôi khối $128\text{K}$ thành hai khối $64\text{K}$: $[0\text{K} \dots 64\text{K})$ và $[64\text{K} \dots 128\text{K})$.
  - Tiếp tục chia đôi khối $64\text{K}$ đầu tiên thành hai khối $32\text{K}$: $[0\text{K} \dots 32\text{K})$ và $[32\text{K} \dots 64\text{K})$.
  - Cấp phát khối $[0\text{K} \dots 32\text{K})$ ($32\text{K}$) cho $P_0$.
- **Bước 2 — $P_1$ yêu cầu $6\text{K}$:**
  - Vì $4 < 6 \le 8$ nên $P_1$ cần khối kích thước $2^3 = 8\text{K}$.
  - Các khối trống hiện có gồm $32\text{K}$ và $64\text{K}$; chọn khối trống nhỏ nhất lớn hơn $8\text{K}$ là khối $32\text{K}$ ở $[32\text{K} \dots 64\text{K})$.
  - Chia đôi $[32\text{K} \dots 64\text{K})$ thành hai khối $16\text{K}$: $[32\text{K} \dots 48\text{K})$ và $[48\text{K} \dots 64\text{K})$.
  - Chia đôi $[32\text{K} \dots 48\text{K})$ thành hai khối $8\text{K}$: $[32\text{K} \dots 40\text{K})$ và $[40\text{K} \dots 48\text{K})$.
  - Cấp phát khối $[32\text{K} \dots 40\text{K})$ ($8\text{K}$) cho $P_1$.
- **Bước 3 — $P_2$ yêu cầu $63\text{K}$:**
  - Vì $32 < 63 \le 64$ nên $P_2$ cần khối kích thước $2^6 = 64\text{K}$.
  - Đã có sẵn khối trống kích thước đúng $64\text{K}$ là $[64\text{K} \dots 128\text{K})$, cấp trực tiếp khối này cho $P_2$.
- **Bước 4 — $P_3$ yêu cầu $9\text{K}$:**
  - Vì $8 < 9 \le 16$ nên $P_3$ cần khối kích thước $2^4 = 16\text{K}$.
  - Đã có sẵn khối trống kích thước đúng $16\text{K}$ là $[48\text{K} \dots 64\text{K})$, cấp trực tiếp khối này cho $P_3$.

**Sơ đồ tách khối và hiện trạng bộ nhớ hệ thống:**

```text
Ban đầu:     |                                    128K (Trống)                                    |

Sau P0(17K): |       P0 (17K/32K)       |      32K (Trống)      |          64K (Trống)          |
             0K                        32K                     64K                             128K

Sau P1(6K):  |  P0 (17K/32K)  | P1(6/8)| 8K(Trống)| 16K (Trống) |          64K (Trống)          |
             0K              32K      40K        48K           64K                             128K

Sau P2(63K): |  P0 (17K/32K)  | P1(6/8)| 8K(Trống)| 16K (Trống) |         P2 (63K/64K)          |
             0K              32K      40K        48K           64K                             128K

Sau P3(9K):  |  P0 (17K/32K)  | P1(6/8)| 8K(Trống)| P3 (9K/16K) |         P2 (63K/64K)          |
             0K              32K      40K        48K           64K                             128K
```

Bảng tổng kết hiện trạng bộ nhớ sau $4$ yêu cầu:

| Vùng địa chỉ | Kích thước khối | Trạng thái | Dung lượng sử dụng | Phần dư nội bộ |
| :--- | :--- | :--- | :--- | :--- |
| $[0\text{K} \dots 32\text{K})$ | $32\text{K}$ | Đã cấp cho $P_0$ | $17\text{K}$ | $32\text{K} - 17\text{K} = 15\text{K}$ |
| $[32\text{K} \dots 40\text{K})$ | $8\text{K}$ | Đã cấp cho $P_1$ | $6\text{K}$ | $8\text{K} - 6\text{K} = 2\text{K}$ |
| $[40\text{K} \dots 48\text{K})$ | $8\text{K}$ | Trống (*Free*) | $0\text{K}$ | $0\text{K}$ |
| $[48\text{K} \dots 64\text{K})$ | $16\text{K}$ | Đã cấp cho $P_3$ | $9\text{K}$ | $16\text{K} - 9\text{K} = 7\text{K}$ |
| $[64\text{K} \dots 128\text{K})$ | $64\text{K}$ | Đã cấp cho $P_2$ | $63\text{K}$ | $64\text{K} - 63\text{K} = 1\text{K}$ |

**b) Xác định hiện tượng phân đoạn (phân mảnh) và kích thước bộ nhớ phân đoạn:**

- **Hệ thống CÓ hiện tượng phân mảnh nội (*Internal fragmentation*):** Do mỗi tiến trình được cấp khối có kích thước $2^k$ nên phần không gian thừa bên trong các khối đã cấp bị lãng phí, không thể cấp cho tiến trình khác:
  - Phân mảnh nội tại khối của $P_0$: $32\text{K} - 17\text{K} = 15\text{K}$.
  - Phân mảnh nội tại khối của $P_1$: $8\text{K} - 6\text{K} = 2\text{K}$.
  - Phân mảnh nội tại khối của $P_2$: $64\text{K} - 63\text{K} = 1\text{K}$.
  - Phân mảnh nội tại khối của $P_3$: $16\text{K} - 9\text{K} = 7\text{K}$.
  - **Tổng kích thước phân mảnh nội:**

$$\text{Tổng phân mảnh nội} = 15\text{K} + 2\text{K} + 1\text{K} + 7\text{K} = 25\text{K}$$

  *(Kiểm tra chéo: tổng kích thước các khối đã cấp là $32 + 8 + 64 + 16 = 120\text{K}$; tổng dung lượng thực tế $4$ tiến trình yêu cầu là $17 + 6 + 63 + 9 = 95\text{K}$; hiệu số $120\text{K} - 95\text{K} = 25\text{K}$).*

- **Về phân mảnh ngoài (*External fragmentation*):** Tại thời điểm ngay sau $4$ yêu cầu cấp phát trên, hệ thống chỉ còn lại **duy nhất $1$ khối trống** là $[40\text{K} \dots 48\text{K})$ kích thước $8\text{K}$, không bị chia cắt thành nhiều vùng trống rời rạc, nên **phân mảnh ngoại hiện tại bằng $0\text{K}$** (tuy nhiên về mặt cơ chế, chiến lược Buddy vẫn có thể sinh phân mảnh ngoại nếu có các khối trống không phải anh em nằm tách rời nhau sau quá trình cấp phát và giải phóng).
- **Tổng kết:** Hệ thống **có phân đoạn (phân mảnh nội)** với tổng kích thước bị phân mảnh là **$25\text{K}$** (ngoài ra còn $8\text{K}$ bộ nhớ trống hoàn toàn có thể tiếp tục cấp phát; tổng bộ nhớ chưa sử dụng thực tế là $25\text{K} + 8\text{K} = 33\text{K} = 128\text{K} - 95\text{K}$).

---

### Câu 2 (4đ)

#### 1. Đề bài
Số lượng tài nguyên ban đầu của hệ thống $(R_0, R_1, R_2)$ là $(9, 5, 7)$. Trạng thái hệ thống biểu diễn bằng thuật toán người quản lý nhà băng như sau:

| Tiến trình | $\text{Allocation}$ $(R_0, R_1, R_2)$ | $\text{Max}$ $(R_0, R_1, R_2)$ |
| :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ |
| $P_3$ | $(0, 0, 2)$ | $(4, 3, 3)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ |

1. Kiểm tra trạng thái an toàn của hệ thống bằng thuật toán người quản lý nhà băng.
2. Nếu $P_3$ yêu cầu thêm tài nguyên $(0, 1, 1)$, yêu cầu có được cấp phát hay không?

#### 2. Kiến thức sử dụng
- **Phòng tránh bế tắc và Thuật toán Người quản lý nhà băng (*Banker's Algorithm* — Dijkstra) — Chương 2, Mục 5.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 45 (*Trạng thái an toàn (Safe State) & Chuỗi an toàn*) & Mục 46 (*Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*):**
  - Xác định tài nguyên khả dụng hiện tại khi biết tổng tài nguyên hệ thống $\text{Total}$:

    $$\text{Available} = \text{Total} - \sum_{i=0}^{n-1} \text{Allocation}[i]$$

  - Xác định ma trận nhu cầu còn lại:

    $$\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$$

  - **Thuật toán kiểm tra an toàn `Safe()`:**
    - Khởi tạo $\text{Work} = \text{Available}$, $\text{Finish}[i] = \text{FALSE}$ với mọi $i$.
    - Lặp: tìm tiến trình $P_i$ có $\text{Finish}[i] = \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$ (so sánh từng thành phần); nếu tìm thấy thì cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$ và $\text{Finish}[i] = \text{TRUE}$.
    - Khi kết thúc vòng lặp, nếu $\text{Finish}[i] = \text{TRUE}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn**; ngược lại là **không an toàn**.
  - **Thuật toán xử lý yêu cầu $\text{Request}[i]$ của tiến trình $P_i$:**
    - Kiểm tra điều kiện hợp lệ: $\text{Request}[i] \le \text{Need}[i]$.
    - Kiểm tra điều kiện sẵn sàng: $\text{Request}[i] \le \text{Available}$.
    - Giả định cấp phát thử ($\text{Available}' = \text{Available} - \text{Request}[i]$, $\text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}[i]$, $\text{Need}'[i] = \text{Need}[i] - \text{Request}[i]$) rồi chạy lại `Safe()`. Chỉ cấp phát thật nếu trạng thái mới an toàn; nếu không an toàn thì khôi phục trạng thái cũ và bắt $P_i$ chờ.

#### 3. Cách tiếp cận & xử lý bài toán
- **Điểm cần chú ý ngay đầu bài:** Đề bài cho *"Số lượng tài nguyên ban đầu của hệ thống $(R_0, R_1, R_2)$ là $(9, 5, 7)$"* — tức là cho vector **Total** (tổng tài nguyên hệ thống), **không phải** `Available`. Do đó bước bắt buộc đầu tiên là cộng cột `Allocation` để tính $\sum \text{Allocation}$, rồi mới trừ khỏi `(9, 5, 7)` để ra `Available`.
- **Trình bày thuật toán:** Phải lập đầy đủ bảng `Need`, bảng mô phỏng vết `Work` và `Finish` qua từng bước để chứng minh chuỗi an toàn; ở ý 2 phải kiểm tra tường minh cả hai bất đẳng thức vector `Request[3] <= Need[3]` và `Request[3] <= Available`, cập nhật trạng thái giả định, rồi lập bảng vết `Work`/`Finish` lần hai.
- **Lỗi dễ mất điểm:** Lấy nhầm `(9, 5, 7)` làm `Available`; cộng sai `Allocation`; hoặc ở ý 2 chỉ kiểm tra `Request <= Available` mà quên chạy lại `Safe()` trên trạng thái giả định (lưu ý sau khi cấp thử cho $P_3$, `Available'` còn `(2, 2, 1)` nên $P_0$ với `Need = (1, 2, 2)` chưa chạy được ở bước 1 mà phải chạy $P_2$ trước).

#### 4. Lời giải chuẩn tự luận

**Bước chuẩn bị — Tính `Available` và `Need` tại trạng thái hiện tại:**

- Tổng tài nguyên của hệ thống là: $\text{Total} = (9, 5, 7)$.
- Tổng tài nguyên đang được cấp phát cho $5$ tiến trình:
  - Loại $R_0$: $2 + 0 + 2 + 0 + 3 = 7$.
  - Loại $R_1$: $0 + 1 + 1 + 0 + 0 = 2$.
  - Loại $R_2$: $0 + 0 + 1 + 2 + 2 = 5$.
  - Vậy $\sum_{i=0}^{4} \text{Allocation}[i] = (7, 2, 5)$.
- Lượng tài nguyên rỗi hiện có của hệ thống:

$$\text{Available} = \text{Total} - \sum_{i=0}^{4} \text{Allocation}[i] = (9, 5, 7) - (7, 2, 5) = (2, 3, 2)$$

- Ma trận nhu cầu còn lại $\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$:
  - $\text{Need}[0] = (3, 2, 2) - (2, 0, 0) = (1, 2, 2)$
  - $\text{Need}[1] = (7, 5, 3) - (0, 1, 0) = (7, 4, 3)$
  - $\text{Need}[2] = (2, 2, 2) - (2, 1, 1) = (0, 1, 1)$
  - $\text{Need}[3] = (4, 3, 3) - (0, 0, 2) = (4, 3, 1)$
  - $\text{Need}[4] = (9, 0, 2) - (3, 0, 2) = (6, 0, 0)$

Ta có bảng trạng thái tổng hợp tại thời điểm hiện tại ($\text{Available} = (2, 3, 2)$):

| Tiến trình | $\text{Allocation}$ | $\text{Max}$ | $\text{Need} = \text{Max} - \text{Allocation}$ |
| :--- | :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ | $(1, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ | $(7, 4, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ | $(0, 1, 1)$ |
| $P_3$ | $(0, 0, 2)$ | $(4, 3, 3)$ | $(4, 3, 1)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ | $(6, 0, 0)$ |

---

**1. Kiểm tra trạng thái an toàn của hệ thống:**

Khởi tạo: $\text{Work} = \text{Available} = (2, 3, 2)$ và $\text{Finish} = [\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$.

Thực hiện duyệt tìm các tiến trình có $\text{Finish}[i] = \text{F}$ và $\text{Need}[i] \le \text{Work}$ qua từng bước:

| Bước | $\text{Work}$ trước bước | Tiến trình chọn | Kiểm tra $\text{Need}[i] \le \text{Work}$ | $\text{Work} = \text{Work} + \text{Allocation}[i]$ | Trạng thái $\text{Finish}$ $(P_0..P_4)$ |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Khởi tạo | $(2, 3, 2)$ | — | — | $(2, 3, 2)$ | $[\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 1 | $(2, 3, 2)$ | $P_0$ | $(1, 2, 2) \le (2, 3, 2)$ (Đúng) | $(2, 3, 2) + (2, 0, 0) = (4, 3, 2)$ | $[\text{T}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 2 | $(4, 3, 2)$ | $P_2$ | $(0, 1, 1) \le (4, 3, 2)$ (Đúng) | $(4, 3, 2) + (2, 1, 1) = (6, 4, 3)$ | $[\text{T}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 3 | $(6, 4, 3)$ | $P_3$ | $(4, 3, 1) \le (6, 4, 3)$ (Đúng) | $(6, 4, 3) + (0, 0, 2) = (6, 4, 5)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{F}]$ |
| 4 | $(6, 4, 5)$ | $P_4$ | $(6, 0, 0) \le (6, 4, 5)$ (Đúng) | $(6, 4, 5) + (3, 0, 2) = (9, 4, 7)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{T}]$ |
| 5 | $(9, 4, 7)$ | $P_1$ | $(7, 4, 3) \le (9, 4, 7)$ (Đúng) | $(9, 4, 7) + (0, 1, 0) = (9, 5, 7)$ | $[\text{T}, \text{T}, \text{T}, \text{T}, \text{T}]$ |

- Sau $5$ bước, $\text{Finish}[i] = \text{TRUE}$ với mọi $i \in \{0, 1, 2, 3, 4\}$ và $\text{Work}$ thu hồi đúng bằng $\text{Total} = (9, 5, 7)$.
- **Kết luận ý 1:** Hệ thống đang ở **trạng thái an toàn**, với một chuỗi an toàn là $\langle P_0, P_2, P_3, P_4, P_1 \rangle$ (ngoài ra còn tồn tại chuỗi an toàn khác như $\langle P_2, P_0, P_3, P_4, P_1 \rangle$).

---

**2. Xét yêu cầu xin thêm tài nguyên $\text{Request}_3 = (0, 1, 1)$ của tiến trình $P_3$:**

- **Bước 1 — Kiểm tra điều kiện $\text{Request}_3 \le \text{Need}[3]$:**

  $$\text{Request}_3 = (0, 1, 1) \le \text{Need}[3] = (4, 3, 1) \quad \text{(Thỏa mãn vì } 0 \le 4,\; 1 \le 3,\; 1 \le 1\text{)}$$

- **Bước 2 — Kiểm tra điều kiện $\text{Request}_3 \le \text{Available}$:**

  $$\text{Request}_3 = (0, 1, 1) \le \text{Available} = (2, 3, 2) \quad \text{(Thỏa mãn vì } 0 \le 2,\; 1 \le 3,\; 1 \le 2\text{)}$$

- **Bước 3 — Giả định cấp phát thử cho $P_3$:**
  - $\text{Available}' = \text{Available} - \text{Request}_3 = (2, 3, 2) - (0, 1, 1) = (2, 2, 1)$.
  - $\text{Allocation}'[3] = \text{Allocation}[3] + \text{Request}_3 = (0, 0, 2) + (0, 1, 1) = (0, 1, 3)$.
  - $\text{Need}'[3] = \text{Need}[3] - \text{Request}_3 = (4, 3, 1) - (0, 1, 1) = (4, 2, 0)$.

  Bảng trạng thái giả định mới ($\text{Available}' = (2, 2, 1)$):

| Tiến trình | $\text{Allocation}'$ | $\text{Max}$ | $\text{Need}'$ |
| :--- | :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ | $(1, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ | $(7, 4, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ | $(0, 1, 1)$ |
| $P_3$ | $(0, 1, 3)$ | $(4, 3, 3)$ | $(4, 2, 0)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ | $(6, 0, 0)$ |

- **Bước 4 — Chạy lại thuật toán kiểm tra an toàn trên trạng thái giả định:**
  Khởi tạo $\text{Work} = \text{Available}' = (2, 2, 1)$ và $\text{Finish} = [\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$.
  *(Lưu ý: Tại thời điểm này $\text{Need}[0] = (1, 2, 2) \not\le (2, 2, 1)$ do $R_2$: $2 > 1$, nên chọn $P_2$ đầu tiên).*

| Bước | $\text{Work}$ trước bước | Tiến trình chọn | Kiểm tra $\text{Need}'[i] \le \text{Work}$ | $\text{Work} = \text{Work} + \text{Allocation}'[i]$ | Trạng thái $\text{Finish}$ $(P_0..P_4)$ |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Khởi tạo | $(2, 2, 1)$ | — | — | $(2, 2, 1)$ | $[\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 1 | $(2, 2, 1)$ | $P_2$ | $(0, 1, 1) \le (2, 2, 1)$ (Đúng) | $(2, 2, 1) + (2, 1, 1) = (4, 3, 2)$ | $[\text{F}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 2 | $(4, 3, 2)$ | $P_0$ | $(1, 2, 2) \le (4, 3, 2)$ (Đúng) | $(4, 3, 2) + (2, 0, 0) = (6, 3, 2)$ | $[\text{T}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 3 | $(6, 3, 2)$ | $P_3$ | $(4, 2, 0) \le (6, 3, 2)$ (Đúng) | $(6, 3, 2) + (0, 1, 3) = (6, 4, 5)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{F}]$ |
| 4 | $(6, 4, 5)$ | $P_4$ | $(6, 0, 0) \le (6, 4, 5)$ (Đúng) | $(6, 4, 5) + (3, 0, 2) = (9, 4, 7)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{T}]$ |
| 5 | $(9, 4, 7)$ | $P_1$ | $(7, 4, 3) \le (9, 4, 7)$ (Đúng) | $(9, 4, 7) + (0, 1, 0) = (9, 5, 7)$ | $[\text{T}, \text{T}, \text{T}, \text{T}, \text{T}]$ |

- **Kết luận ý 2:** Vì tìm được chuỗi an toàn $\langle P_2, P_0, P_3, P_4, P_1 \rangle$ trong trạng thái giả định, nên trạng thái mới là **AN TOÀN**. Do đó **yêu cầu $(0, 1, 1)$ của $P_3$ ĐƯỢC CHẤP NHẬN cấp phát ngay**.

---

### Câu 3 (2đ)

#### 1. Đề bài
Sử dụng tài khoản `root` trên Linux, cung cấp các lệnh thực hiện các yêu cầu sau:
- Tạo 2 người dùng `gv1`, `gv2` thuộc nhóm `gv`
- Tạo người dùng `sv1` thuộc nhóm `sv`
- Tạo thư mục `/baigiang`
- Phân quyền để `gv1` là chủ thư mục `/baigiang` (*đề ghi `baigiang`*), `gv2` có quyền đọc/truy cập thư mục `/baigiang`
- Phân quyền để `sv1` có quyền đọc/truy cập thư mục `/baigiang`

#### 2. Kiến thức sử dụng
- **Quản trị người dùng, nhóm và phân quyền tập tin/thư mục trên Linux (Kiến thức thực hành hệ điều hành Linux ngoài giáo trình C1–C5):**
  - Tạo nhóm và tài khoản người dùng: `groupadd`, `useradd` (tùy chọn `-g` gán nhóm chính *primary group*, `-m` tạo thư mục nhà `/home/<user>`).
  - Tạo thư mục: `mkdir`.
  - Thay đổi chủ sở hữu (*owner*) và nhóm sở hữu (*group*): `chown <user>:<group> <path>` (hoặc tách thành `chown` và `chgrp`).
  - Phân quyền truy cập theo mô hình UGO (`u` — *user/owner*, `g` — *group*, `o` — *others*): `chmod`.
  - Ý nghĩa của từng bit quyền đối với **thư mục**:
    - `r` (giá trị bát phân `4`): quyền đọc — cho phép liệt kê tên các tệp/thư mục con bên trong (ví dụ bằng lệnh `ls`).
    - `w` (giá trị bát phân `2`): quyền ghi — cho phép tạo mới, xóa hoặc đổi tên tệp/thư mục con bên trong (khi có kèm quyền `x`).
    - `x` (giá trị bát phân `1`): quyền thực thi/truy cập — cho phép đi vào thư mục (`cd`) và truy nhập nội dung/siêu dữ liệu của tệp con bên trong.
  - Mở rộng kiểm soát truy cập chi tiết (tùy chọn): danh sách điều khiển truy cập POSIX ACL (`setfacl`).

#### 3. Cách tiếp cận & xử lý bài toán
- **Trình tự thực thi:** Phải tạo nhóm (`gv`, `sv`) **trước** khi tạo người dùng (`gv1`, `gv2`, `sv1`) bằng `useradd -g`, vì tham số `-g` đòi hỏi nhóm đó đã tồn tại trong `/etc/group`.
- **Thiết kế quyền trên `/baigiang`:**
  - Để `gv1` là chủ sở hữu và `gv2` (thuộc nhóm `gv`) được đọc/truy cập, gán chủ sở hữu của `/baigiang` là `gv1` và nhóm sở hữu là `gv` (`chown gv1:gv /baigiang`).
  - Phân quyền UGO:
    - Lớp `u` (`gv1`): đủ quyền `rwx` (`7`) để quản lý thư mục bài giảng.
    - Lớp `g` (`gv`, bao gồm `gv2`): quyền đọc và truy cập thư mục là `r-x` (`5`).
    - Lớp `o` (*others*, bao gồm `sv1` vì `sv1` thuộc nhóm `sv`, không phải `gv1` và không thuộc nhóm `gv`): quyền đọc và truy cập thư mục là `r-x` (`5`).
  - Ngoài phương án UGO chuẩn (`chmod 755 /baigiang`), cần bổ sung chú thích phương án POSIX ACL (`chmod 750` + `setfacl -m u:sv1:rx`) cho trường hợp quản trị viên muốn *chỉ* cấp quyền cho riêng `sv1` chứ không mở cho toàn bộ các tài khoản khác (`others`).
- **Lỗi dễ mất điểm:** Quên tạo nhóm `gv`, `sv` trước khi dùng `useradd -g`; cấp thiếu quyền `x` khi phân quyền đọc/truy cập thư mục (chỉ đặt `r--` là `4` sẽ khiến `gv2` và `sv1` không `cd` vào được thư mục `/baigiang`); hoặc viết sai cú pháp `chown`/`chmod`.

#### 4. Lời giải chuẩn tự luận

Thực hiện tuần tự các lệnh dưới quyền `root` như sau:

**Bước 1: Tạo nhóm `gv` và 2 người dùng `gv1`, `gv2` thuộc nhóm `gv`**

```bash
groupadd gv
useradd -m -g gv gv1
useradd -m -g gv gv2
```

- `groupadd gv`: Tạo nhóm người dùng tên `gv`.
- `useradd -m -g gv gv1` và `useradd -m -g gv gv2`: Tạo 2 tài khoản `gv1`, `gv2`, trong đó `-g gv` chỉ định nhóm chính (*primary group*) là `gv`, và `-m` tự động tạo thư mục cá nhân (`/home/gv1`, `/home/gv2`). *(Nếu cần đặt mật khẩu đăng nhập cho hai tài khoản thì chạy thêm `passwd gv1` và `passwd gv2`)*.

**Bước 2: Tạo nhóm `sv` và người dùng `sv1` thuộc nhóm `sv`**

```bash
groupadd sv
useradd -m -g sv sv1
```

- `groupadd sv`: Tạo nhóm người dùng tên `sv`.
- `useradd -m -g sv sv1`: Tạo tài khoản `sv1` với nhóm chính là `sv` và tạo thư mục cá nhân `/home/sv1`.

**Bước 3: Tạo thư mục `/baigiang`**

```bash
mkdir -p /baigiang
```

- `mkdir -p /baigiang`: Tạo thư mục `/baigiang` ở thư mục gốc `/` (tham số `-p` giúp không báo lỗi nếu thư mục đã tồn tại).

**Bước 4: Thiết lập chủ sở hữu và nhóm sở hữu cho `/baigiang`**

```bash
chown gv1:gv /baigiang
```

*(Hoặc tách làm hai lệnh tương đương: `chown gv1 /baigiang` và `chgrp gv /baigiang`)*.

- Lệnh trên đặt người dùng `gv1` làm chủ sở hữu (*owner*) và nhóm `gv` (chứa `gv2`) làm nhóm sở hữu (*group*) của thư mục `/baigiang`.

**Bước 5: Phân quyền cho `gv1`, `gv2` và `sv1` trên thư mục `/baigiang`**

- **Theo chuẩn UGO cơ bản (`chmod`):**

```bash
chmod 755 /baigiang
```

*(Tương đương cú pháp ký tự: `chmod u=rwx,g=rx,o=rx /baigiang`)*.

Giải thích từng nhóm bit quyền (kết quả chuỗi quyền khi kiểm tra bằng `ls -ld /baigiang` sẽ là `drwxr-xr-x`):
- **`u` (`gv1` — chủ sở hữu): `rwx` ($4 + 2 + 1 = 7$):** `gv1` có đầy đủ quyền đọc danh sách tệp (`r`), tạo/xóa/sửa tên tệp trong thư mục (`w`) và đi vào/truy cập thư mục (`x`).
- **`g` (nhóm `gv`, gồm `gv2`): `r-x` ($4 + 0 + 1 = 5$):** `gv2` có quyền đọc nội dung thư mục (`r`) và quyền truy cập đi vào thư mục (`x`), không có quyền ghi/xóa (`-`).
- **`o` (*others*, gồm `sv1` thuộc nhóm `sv`): `r-x` ($4 + 0 + 1 = 5$):** `sv1` có quyền đọc (`r`) và quyền truy cập vào thư mục (`x`), không có quyền thay đổi nội dung thư mục (`-`).

- **Ghi chú mở rộng (nếu muốn giới hạn *chỉ* riêng `sv1` mà không cấp cho mọi tài khoản khác trong hệ thống):** Có thể đóng quyền `others` bằng `chmod 750 /baigiang` rồi cấp ACL riêng cho `sv1`:

```bash
chmod 750 /baigiang
setfacl -m u:sv1:rx /baigiang
```

---

## Đề 2 — Kỳ 20211 (K64 — `HDH_CK_20211_K64.pdf`)

### Câu 1 (4đ)

#### 1. Đề bài
1. Mô tả cơ chế chuyển đổi địa chỉ với chiến lược quản lý bộ nhớ kiểu phân trang. Phân đoạn bộ nhớ có thể xảy ra hay không?
2. Hệ thống có kích thước bộ nhớ $128\text{K}$. Các tiến trình yêu cầu và giải phóng bộ nhớ theo thứ tự sau:

| Tiến trình | Yêu cầu |
| :--- | :--- |
| $P_0$ | Yêu cầu $16\text{K}$ |
| $P_1$ | Yêu cầu $7\text{K}$ |
| $P_2$ | Yêu cầu $62\text{K}$ |
| $P_3$ | Yêu cầu $10\text{K}$ |

a) Vẽ sơ đồ mô tả hiện trạng bộ nhớ hệ thống với các yêu cầu cấp phát trên sử dụng chiến lược **Buddy Allocation**.  
b) Hệ thống có phân đoạn (*fragmentation*) không? Xác định kích thước bộ nhớ phân đoạn (nếu có).

#### 2. Kiến thức sử dụng
- **Chiến lược phân trang (*Paging*) và Cơ chế ánh xạ $\langle p, d \rangle$ — Chương 3, Mục 2.4 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 58 (*Chiến lược 4: Phân trang (Paging) và ánh xạ `<p, d>`*) & Mục 59 (*Bộ đệm TLB, Thời gian truy nhập hiệu dụng (EAT) và Phân trang 2 mức*):**
  - Bộ nhớ vật lý được chia thành các **Khung trang (*Frames*)** có kích thước cố định bằng nhau (thường là lũy thừa của $2$: $2^n$ bytes). Không gian địa chỉ logic của tiến trình cũng được chia thành các **Trang logic (*Pages*)** có đúng kích thước $2^n$ bytes bằng kích thước khung trang.
  - Địa chỉ logic gồm $2$ phần $\langle p, d \rangle$: số hiệu trang $p$ (*Page number*) và độ lệch trong trang $d$ (*Page offset*).
  - Bảng trang (*Page Table*) của mỗi tiến trình lưu ánh xạ từ số hiệu trang $p$ sang số hiệu khung trang vật lý $f$. Địa chỉ vật lý được tính theo công thức:

    $$\text{Địa chỉ vật lý} = f \times \text{Kích thước trang} + d$$

    (tương đương phép ghép bit giữa $f$ làm phần bit cao và $d$ làm $n$ bit thấp).
- **Thuật toán cấp phát Buddy (*Buddy Allocation*) — Chương 3, Mục 2.2 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 55 (*Thuật toán cấp phát và hợp nhất Buddy System*):**
  - Mỗi yêu cầu kích thước $s$ được cấp khối $2^k$ nhỏ nhất thỏa mãn $2^{k-1} < s \le 2^k$; nếu chưa có khối trống cỡ $2^k$ thì chia đôi liên tiếp khối trống nhỏ nhất có kích thước lớn hơn $2^k$ cho tới khi đạt cỡ $2^k$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với Ý 1 (Phân trang):** Cần mô tả rõ cách chia không gian địa chỉ logic/vật lý thành các trang và khung trang cùng kích thước $2^n$, cách tách địa chỉ logic thành $\langle p, d \rangle$, vai trò Bảng trang (kèm thanh ghi `PTBR`/`PTLR` và bộ đệm nhanh TLB nếu có), cách ghép $f$ với $d$ tạo địa chỉ vật lý, và phân tích đầy đủ hai loại phân mảnh: **không có phân mảnh ngoài**, **có phân mảnh trong** (ở trang cuối cùng).
- **Với Ý 2 (Buddy Allocation):** Mặc dù câu dẫn đề ghi *"yêu cầu và giải phóng bộ nhớ"*, bảng dữ liệu thực tế chỉ gồm $4$ yêu cầu cấp phát liên tiếp ($P_0 = 16\text{K}$, $P_1 = 7\text{K}$, $P_2 = 62\text{K}$, $P_3 = 10\text{K}$). Quy đổi sang lũy thừa của $2$: $16\text{K} \to 16\text{K}$, $7\text{K} \to 8\text{K}$, $62\text{K} \to 64\text{K}$, $10\text{K} \to 16\text{K}$. Vẽ sơ đồ phân tách từng bước và kiểm tra kỹ phần trống còn lại — ở đề này hai khối trống còn lại ($8\text{K}$ và $16\text{K}$) **nằm tách rời nhau** do $P_3$ xen ở giữa!
- **Lỗi dễ mất điểm:** Quên nêu công thức tách $p, d$ bằng phép chia nguyên–dư hoặc tách bit nhị phân; kết luận nhầm phân trang không có phân mảnh trong; hoặc khi chia Buddy cho $P_3$ ($10\text{K} \to 16\text{K}$) lại lấy nhầm vị trí khối trống hoặc bỏ sót việc hai khối trống $8\text{K}$ và $16\text{K}$ bị tách rời.

#### 4. Lời giải chuẩn tự luận

**1. Cơ chế chuyển đổi địa chỉ trong chiến lược phân trang và vấn đề phân đoạn (phân mảnh) bộ nhớ:**

- **Nguyên lý tổ chức:**
  - Bộ nhớ vật lý (RAM) được chia thành các khối cố định có kích thước bằng nhau gọi là **Khung trang (*Frames*)**.
  - Không gian địa chỉ logic của tiến trình cũng được chia thành các khối có đúng kích thước bằng kích thước khung trang, gọi là **Trang logic (*Pages*)**. Kích thước trang luôn là một lũy thừa của $2$, ký hiệu $2^n$ bytes.
  - Hệ điều hành duy trì cho mỗi tiến trình một **Bảng trang (*Page Table*)** (được trỏ tới bởi thanh ghi `PTBR` và giới hạn bởi `PTLR`) để lưu ánh xạ: ứng với mỗi trang logic $p$, bảng trang cho biết số hiệu khung trang vật lý $f$ đang chứa trang đó trong RAM.

- **Quy trình chuyển đổi địa chỉ logic sang địa chỉ vật lý:**
  1. **Tách địa chỉ logic thành cặp $\langle p, d \rangle$:**
     - Nếu không gian địa chỉ logic có $2^m$ bytes ($m$ bit địa chỉ) và kích thước trang là $2^n$ bytes, thì:
       - $m - n$ bit cao biểu diễn **số hiệu trang $p$** (*Page number*): $p = \left\lfloor \dfrac{\text{Địa chỉ logic}}{2^n} \right\rfloor$.
       - $n$ bit thấp biểu diễn **độ lệch trong trang $d$** (*Page offset*): $d = \text{Địa chỉ logic} \bmod 2^n$.
  2. **Kiểm tra hợp lệ và tra Bảng trang:**
     - Kiểm tra $0 \le p < \text{PTLR}$ (nếu vượt quá phạm vi số trang của tiến trình thì báo lỗi truy nhập bộ nhớ).
     - Dùng $p$ làm chỉ số tra vào bộ đệm nhanh `TLB` (nếu có và trúng *TLB Hit* thì lấy ngay $f$; nếu trượt *TLB Miss* thì tra vào Bảng trang trong RAM tại vị trí $\text{PTBR} + p$) để thu được số hiệu khung trang vật lý $f$ (đồng thời kiểm tra bit *Valid/Invalid* nếu hệ thống sử dụng bộ nhớ ảo).
  3. **Tạo địa chỉ vật lý:**
     - Độ lệch $d$ được giữ nguyên không đổi; phần số hiệu trang $p$ được thay bằng số hiệu khung trang $f$ rồi ghép với $d$ (về mặt nhị phân chỉ cần ghép các bit của $f$ làm phần cao và $n$ bit của $d$ làm phần thấp):

$$\text{Địa chỉ vật lý} = f \times 2^n + d$$

- **Phân đoạn bộ nhớ (*Fragmentation*) có xảy ra hay không?**
  - **Phân mảnh ngoài (*External fragmentation*): KHÔNG xảy ra.** Vì mọi trang logic và mọi khung trang vật lý đều có kích thước cố định bằng nhau, bất kỳ khung trang trống nào cũng có thể cấp phát cho bất kỳ trang nào của bất kỳ tiến trình nào mà các khung trang không cần nằm liên tiếp nhau trong RAM.
  - **Phân mảnh trong (*Internal fragmentation*): CÓ xảy ra.** Nếu tổng kích thước của tiến trình không phải là bội số nguyên của kích thước trang, trang cuối cùng của tiến trình sẽ không được dùng hết hoàn toàn, gây lãng phí phần không gian dư nằm trong khung trang cuối đó (trung bình mỗi tiến trình bị phân mảnh trong bằng $\dfrac{1}{2}$ kích thước một trang).

---

**2. Mô phỏng cấp phát bộ nhớ theo chiến lược Buddy Allocation ($128\text{K}$):**

**a) Xác định kích thước khối cần cấp và sơ đồ hiện trạng bộ nhớ qua từng bước:**

- **Ban đầu:** Bộ nhớ là một khối trống duy nhất $[0\text{K} \dots 128\text{K})$ kích thước $128\text{K}$.
- **Bước 1 — $P_0$ yêu cầu $16\text{K}$:**
  - Vì $8 < 16 \le 16$ nên $P_0$ cần khối kích thước $2^4 = 16\text{K}$.
  - Chia đôi khối $128\text{K}$ thành $[0\text{K} \dots 64\text{K})$ và $[64\text{K} \dots 128\text{K})$ (hai khối $64\text{K}$).
  - Chia đôi $[0\text{K} \dots 64\text{K})$ thành $[0\text{K} \dots 32\text{K})$ và $[32\text{K} \dots 64\text{K})$ (hai khối $32\text{K}$).
  - Chia đôi $[0\text{K} \dots 32\text{K})$ thành $[0\text{K} \dots 16\text{K})$ và $[16\text{K} \dots 32\text{K})$ (hai khối $16\text{K}$).
  - Cấp phát khối $[0\text{K} \dots 16\text{K})$ ($16\text{K}$) cho $P_0$.
- **Bước 2 — $P_1$ yêu cầu $7\text{K}$:**
  - Vì $4 < 7 \le 8$ nên $P_1$ cần khối kích thước $2^3 = 8\text{K}$.
  - Các khối trống hiện có là $16\text{K}$, $32\text{K}$, $64\text{K}$; chọn khối trống nhỏ nhất lớn hơn $8\text{K}$ là khối $16\text{K}$ tại $[16\text{K} \dots 32\text{K})$.
  - Chia đôi $[16\text{K} \dots 32\text{K})$ thành hai khối $8\text{K}$: $[16\text{K} \dots 24\text{K})$ và $[24\text{K} \dots 32\text{K})$.
  - Cấp phát khối $[16\text{K} \dots 24\text{K})$ ($8\text{K}$) cho $P_1$.
- **Bước 3 — $P_2$ yêu cầu $62\text{K}$:**
  - Vì $32 < 62 \le 64$ nên $P_2$ cần khối kích thước $2^6 = 64\text{K}$.
  - Đã có sẵn khối trống kích thước đúng $64\text{K}$ là $[64\text{K} \dots 128\text{K})$, cấp trực tiếp khối này cho $P_2$.
- **Bước 4 — $P_3$ yêu cầu $10\text{K}$:**
  - Vì $8 < 10 \le 16$ nên $P_3$ cần khối kích thước $2^4 = 16\text{K}$.
  - Các khối trống hiện có là $[24\text{K} \dots 32\text{K})$ ($8\text{K}$, không đủ chứa $16\text{K}$) và $[32\text{K} \dots 64\text{K})$ ($32\text{K}$). Chọn khối trống $32\text{K}$ tại $[32\text{K} \dots 64\text{K})$.
  - Chia đôi $[32\text{K} \dots 64\text{K})$ thành hai khối $16\text{K}$: $[32\text{K} \dots 48\text{K})$ và $[48\text{K} \dots 64\text{K})$.
  - Cấp phát khối $[32\text{K} \dots 48\text{K})$ ($16\text{K}$) cho $P_3$.

**Sơ đồ tách khối và hiện trạng bộ nhớ hệ thống:**

```text
Ban đầu:     |                                    128K (Trống)                                    |

Sau P0(16K): | P0(16/16) | 16K(Trống) |     32K (Trống)     |            64K (Trống)            |
             0K         16K          32K                   64K                                  128K

Sau P1(7K):  | P0(16/16) |P1(7/8)|8K T|     32K (Trống)     |            64K (Trống)            |
             0K         16K     24K  32K                   64K                                  128K

Sau P2(62K): | P0(16/16) |P1(7/8)|8K T|     32K (Trống)     |           P2 (62K/64K)            |
             0K         16K     24K  32K                   64K                                  128K

Sau P3(10K): | P0(16/16) |P1(7/8)|8K T|P3(10/16)| 16K(Trống)|           P2 (62K/64K)            |
             0K         16K     24K  32K       48K         64K                                  128K
```

*(Chú thích trên sơ đồ: `8K T` là khối trống $[24\text{K} \dots 32\text{K})$ kích thước $8\text{K}$).*

Bảng tổng kết hiện trạng bộ nhớ sau $4$ yêu cầu:

| Vùng địa chỉ | Kích thước khối | Trạng thái | Dung lượng sử dụng | Phần dư nội bộ |
| :--- | :--- | :--- | :--- | :--- |
| $[0\text{K} \dots 16\text{K})$ | $16\text{K}$ | Đã cấp cho $P_0$ | $16\text{K}$ | $16\text{K} - 16\text{K} = 0\text{K}$ |
| $[16\text{K} \dots 24\text{K})$ | $8\text{K}$ | Đã cấp cho $P_1$ | $7\text{K}$ | $8\text{K} - 7\text{K} = 1\text{K}$ |
| $[24\text{K} \dots 32\text{K})$ | $8\text{K}$ | Trống (*Free*) | $0\text{K}$ | $0\text{K}$ |
| $[32\text{K} \dots 48\text{K})$ | $16\text{K}$ | Đã cấp cho $P_3$ | $10\text{K}$ | $16\text{K} - 10\text{K} = 6\text{K}$ |
| $[48\text{K} \dots 64\text{K})$ | $16\text{K}$ | Trống (*Free*) | $0\text{K}$ | $0\text{K}$ |
| $[64\text{K} \dots 128\text{K})$ | $64\text{K}$ | Đã cấp cho $P_2$ | $62\text{K}$ | $64\text{K} - 62\text{K} = 2\text{K}$ |

**b) Xác định hiện tượng phân đoạn (phân mảnh) và kích thước bộ nhớ phân đoạn:**

- **Phân mảnh nội (*Internal fragmentation*): CÓ.** Các khối được làm tròn lên lũy thừa của $2$ nên phần dư bị lãng phí bên trong các khối đã cấp là:
  - Phân mảnh nội tại khối của $P_0$: $16\text{K} - 16\text{K} = 0\text{K}$ (vừa khít khối $16\text{K}$).
  - Phân mảnh nội tại khối của $P_1$: $8\text{K} - 7\text{K} = 1\text{K}$.
  - Phân mảnh nội tại khối của $P_2$: $64\text{K} - 62\text{K} = 2\text{K}$.
  - Phân mảnh nội tại khối của $P_3$: $16\text{K} - 10\text{K} = 6\text{K}$.
  - **Tổng kích thước phân mảnh nội:**

$$\text{Tổng phân mảnh nội} = 0\text{K} + 1\text{K} + 2\text{K} + 6\text{K} = 9\text{K}$$

  *(Kiểm tra chéo: tổng các khối đã cấp là $16 + 8 + 64 + 16 = 104\text{K}$; tổng yêu cầu của $4$ tiến trình là $16 + 7 + 62 + 10 = 95\text{K}$; hiệu số $104\text{K} - 95\text{K} = 9\text{K}$).*

- **Phân mảnh ngoại (*External fragmentation*): CÓ.** Trên bộ nhớ còn $2$ khối trống không liền kề nhau do bị khối của $P_3$ ngăn ở giữa, gồm $[24\text{K} \dots 32\text{K})$ ($8\text{K}$) và $[48\text{K} \dots 64\text{K})$ ($16\text{K}$). Tổng dung lượng vùng trống rời rạc là $8\text{K} + 16\text{K} = 24\text{K}$, nhưng vì không liền kề và không phải cặp buddy anh em nên không thể gộp thành một khối trống lớn hơn $16\text{K}$ (ví dụ nếu có yêu cầu mới kích thước $17\text{K}$–$24\text{K}$ hoặc cần khối $32\text{K}$ sẽ không thể cấp phát dù tổng trống là $24\text{K}$).
- **Tổng kết:**
  - Tổng kích thước phân mảnh nội: **$9\text{K}$**.
  - Tổng kích thước vùng trống rời rạc (phân mảnh ngoại): **$24\text{K}$** (gồm hai khối rời $8\text{K}$ và $16\text{K}$).
  - Tổng dung lượng bộ nhớ chưa sử dụng thực tế: $9\text{K} + 24\text{K} = 33\text{K} = 128\text{K} - 95\text{K}$.

---

### Câu 2 (4đ)

#### 1. Đề bài
Số lượng tài nguyên ban đầu của hệ thống $(R_0, R_1, R_2)$ là $(9, 5, 7)$. Trạng thái hệ thống biểu diễn bằng thuật toán người quản lý nhà băng như sau:

| Tiến trình (`Process`) | $\text{Allocation}$ $(R_0, R_1, R_2)$ | $\text{Max}$ $(R_0, R_1, R_2)$ |
| :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ |
| $P_3$ | $(0, 0, 2)$ | $(4, 3, 3)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ |

1. Kiểm tra trạng thái an toàn của hệ thống bằng thuật toán người quản lý nhà băng.
2. Nếu $P_3$ yêu cầu thêm tài nguyên $(0, 1, 1)$, yêu cầu có được cấp phát hay không?

#### 2. Kiến thức sử dụng
- **Phòng tránh bế tắc và Thuật toán Người quản lý nhà băng (*Banker's Algorithm* — Dijkstra) — Chương 2, Mục 5.3 (`Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx`); Bản đồ kiến thức Mục 45 (*Trạng thái an toàn (Safe State) & Chuỗi an toàn*) & Mục 46 (*Thuật toán Nhà băng (Banker's Algorithm — Dijkstra)*):**
  - Tài nguyên khả dụng: $\text{Available} = \text{Total} - \sum_{i=0}^{n-1} \text{Allocation}[i]$.
  - Nhu cầu còn lại của từng tiến trình: $\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$.
  - **Thuật toán `Safe()`:** Khởi tạo $\text{Work} = \text{Available}$ và $\text{Finish}[i] = \text{FALSE}$ với mọi $i$. Lặp tìm chỉ số $i$ thỏa $\text{Finish}[i] = \text{FALSE}$ và $\text{Need}[i] \le \text{Work}$, sau đó gán $\text{Work} = \text{Work} + \text{Allocation}[i]$ và $\text{Finish}[i] = \text{TRUE}$. Nếu kết thúc mọi $\text{Finish}[i]$ đều bằng $\text{TRUE}$ thì hệ thống an toàn.
  - **Thuật toán xử lý yêu cầu $\text{Request}[i]$:** Kiểm tra $\text{Request}[i] \le \text{Need}[i]$ và $\text{Request}[i] \le \text{Available}$. Nếu thỏa mãn cả hai, thực hiện cấp phát thử và gọi `Safe()` trên trạng thái mới; chỉ chấp nhận cấp phát thật nếu trạng thái mới an toàn.

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định đúng `Available`:** Số liệu $(9, 5, 7)$ là tổng tài nguyên ban đầu của toàn hệ thống (`Total`), cần tính $\sum \text{Allocation}$ trước khi suy ra `Available = Total - sum(Allocation)`.
- **Trình bày tường minh hai giai đoạn:** Giai đoạn $1$ lập đủ bảng `Need` và bảng vết `Work`/`Finish` để kết luận chuỗi an toàn ban đầu; giai đoạn $2$ kiểm tra đầy đủ hai điều kiện cho yêu cầu của $P_3$, cập nhật bảng trạng thái giả định rồi chạy lại bảng vết `Work`/`Finish` đầy đủ từng bước.
- **Lỗi dễ mất điểm:** Nhầm `Total` thành `Available`; quên chứng minh bước kiểm tra `Request <= Need` và `Request <= Available`; hoặc không kẻ bảng vết lại sau khi giả định cấp phát cho $P_3$.

#### 4. Lời giải chuẩn tự luận

**Bước chuẩn bị — Tính `Available` và `Need` tại thời điểm xét:**

- Tổng số lượng tài nguyên ban đầu của hệ thống: $\text{Total} = (9, 5, 7)$.
- Tổng lượng tài nguyên hiện đang cấp phát cho các tiến trình $P_0 \dots P_4$:
  - Tài nguyên $R_0$: $2 + 0 + 2 + 0 + 3 = 7$.
  - Tài nguyên $R_1$: $0 + 1 + 1 + 0 + 0 = 2$.
  - Tài nguyên $R_2$: $0 + 0 + 1 + 2 + 2 = 5$.
  - Do đó $\sum_{i=0}^{4} \text{Allocation}[i] = (7, 2, 5)$.
- Tài nguyên khả dụng (đang rỗi) của hệ thống:

$$\text{Available} = \text{Total} - \sum_{i=0}^{4} \text{Allocation}[i] = (9, 5, 7) - (7, 2, 5) = (2, 3, 2)$$

- Nhu cầu tài nguyên còn lại của mỗi tiến trình $\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$:
  - $\text{Need}[0] = (3, 2, 2) - (2, 0, 0) = (1, 2, 2)$
  - $\text{Need}[1] = (7, 5, 3) - (0, 1, 0) = (7, 4, 3)$
  - $\text{Need}[2] = (2, 2, 2) - (2, 1, 1) = (0, 1, 1)$
  - $\text{Need}[3] = (4, 3, 3) - (0, 0, 2) = (4, 3, 1)$
  - $\text{Need}[4] = (9, 0, 2) - (3, 0, 2) = (6, 0, 0)$

Bảng trạng thái ban đầu ($\text{Available} = (2, 3, 2)$):

| Tiến trình | $\text{Allocation}$ | $\text{Max}$ | $\text{Need} = \text{Max} - \text{Allocation}$ |
| :--- | :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ | $(1, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ | $(7, 4, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ | $(0, 1, 1)$ |
| $P_3$ | $(0, 0, 2)$ | $(4, 3, 3)$ | $(4, 3, 1)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ | $(6, 0, 0)$ |

---

**1. Kiểm tra trạng thái an toàn của hệ thống:**

Khởi tạo: $\text{Work} = \text{Available} = (2, 3, 2)$, $\text{Finish} = [\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$.

Chạy vòng lặp tìm tiến trình chưa kết thúc thỏa mãn $\text{Need}[i] \le \text{Work}$:

| Bước | $\text{Work}$ trước bước | Tiến trình chọn | Kiểm tra $\text{Need}[i] \le \text{Work}$ | $\text{Work} = \text{Work} + \text{Allocation}[i]$ | Trạng thái $\text{Finish}$ $(P_0..P_4)$ |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Khởi tạo | $(2, 3, 2)$ | — | — | $(2, 3, 2)$ | $[\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 1 | $(2, 3, 2)$ | $P_0$ | $(1, 2, 2) \le (2, 3, 2)$ (Đúng) | $(2, 3, 2) + (2, 0, 0) = (4, 3, 2)$ | $[\text{T}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 2 | $(4, 3, 2)$ | $P_2$ | $(0, 1, 1) \le (4, 3, 2)$ (Đúng) | $(4, 3, 2) + (2, 1, 1) = (6, 4, 3)$ | $[\text{T}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 3 | $(6, 4, 3)$ | $P_3$ | $(4, 3, 1) \le (6, 4, 3)$ (Đúng) | $(6, 4, 3) + (0, 0, 2) = (6, 4, 5)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{F}]$ |
| 4 | $(6, 4, 5)$ | $P_4$ | $(6, 0, 0) \le (6, 4, 5)$ (Đúng) | $(6, 4, 5) + (3, 0, 2) = (9, 4, 7)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{T}]$ |
| 5 | $(9, 4, 7)$ | $P_1$ | $(7, 4, 3) \le (9, 4, 7)$ (Đúng) | $(9, 4, 7) + (0, 1, 0) = (9, 5, 7)$ | $[\text{T}, \text{T}, \text{T}, \text{T}, \text{T}]$ |

- Cả $5$ tiến trình đều đạt $\text{Finish}[i] = \text{TRUE}$ và $\text{Work}$ sau bước cuối bằng đúng $\text{Total} = (9, 5, 7)$.
- **Kết luận ý 1:** Hệ thống hiện ở **trạng thái an toàn**, ví dụ chuỗi an toàn là $\langle P_0, P_2, P_3, P_4, P_1 \rangle$ (hoặc $\langle P_2, P_0, P_3, P_4, P_1 \rangle$).

---

**2. Xét yêu cầu xin thêm tài nguyên $\text{Request}_3 = (0, 1, 1)$ của tiến trình $P_3$:**

- **Bước 1 — Kiểm tra điều kiện $\text{Request}_3 \le \text{Need}[3]$:**

  $$\text{Request}_3 = (0, 1, 1) \le \text{Need}[3] = (4, 3, 1) \quad \text{(Đúng, vì } 0 \le 4,\; 1 \le 3,\; 1 \le 1\text{)}$$

- **Bước 2 — Kiểm tra điều kiện $\text{Request}_3 \le \text{Available}$:**

  $$\text{Request}_3 = (0, 1, 1) \le \text{Available} = (2, 3, 2) \quad \text{(Đúng, vì } 0 \le 2,\; 1 \le 3,\; 1 \le 2\text{)}$$

- **Bước 3 — Giả định cấp phát thử cho $P_3$:**
  - $\text{Available}' = (2, 3, 2) - (0, 1, 1) = (2, 2, 1)$.
  - $\text{Allocation}'[3] = (0, 0, 2) + (0, 1, 1) = (0, 1, 3)$.
  - $\text{Need}'[3] = (4, 3, 1) - (0, 1, 1) = (4, 2, 0)$.

  Bảng trạng thái giả định ($\text{Available}' = (2, 2, 1)$):

| Tiến trình | $\text{Allocation}'$ | $\text{Max}$ | $\text{Need}'$ |
| :--- | :--- | :--- | :--- |
| $P_0$ | $(2, 0, 0)$ | $(3, 2, 2)$ | $(1, 2, 2)$ |
| $P_1$ | $(0, 1, 0)$ | $(7, 5, 3)$ | $(7, 4, 3)$ |
| $P_2$ | $(2, 1, 1)$ | $(2, 2, 2)$ | $(0, 1, 1)$ |
| $P_3$ | $(0, 1, 3)$ | $(4, 3, 3)$ | $(4, 2, 0)$ |
| $P_4$ | $(3, 0, 2)$ | $(9, 0, 2)$ | $(6, 0, 0)$ |

- **Bước 4 — Chạy lại thuật toán kiểm tra an toàn trên trạng thái giả định:**
  Khởi tạo $\text{Work} = \text{Available}' = (2, 2, 1)$ và $\text{Finish} = [\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$.
  *(Ở bước 1 chỉ có $P_2$ thỏa mãn vì $\text{Need}[0] = (1, 2, 2)$ có $R_2 = 2 > 1$).*

| Bước | $\text{Work}$ trước bước | Tiến trình chọn | Kiểm tra $\text{Need}'[i] \le \text{Work}$ | $\text{Work} = \text{Work} + \text{Allocation}'[i]$ | Trạng thái $\text{Finish}$ $(P_0..P_4)$ |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Khởi tạo | $(2, 2, 1)$ | — | — | $(2, 2, 1)$ | $[\text{F}, \text{F}, \text{F}, \text{F}, \text{F}]$ |
| 1 | $(2, 2, 1)$ | $P_2$ | $(0, 1, 1) \le (2, 2, 1)$ (Đúng) | $(2, 2, 1) + (2, 1, 1) = (4, 3, 2)$ | $[\text{F}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 2 | $(4, 3, 2)$ | $P_0$ | $(1, 2, 2) \le (4, 3, 2)$ (Đúng) | $(4, 3, 2) + (2, 0, 0) = (6, 3, 2)$ | $[\text{T}, \text{F}, \text{T}, \text{F}, \text{F}]$ |
| 3 | $(6, 3, 2)$ | $P_3$ | $(4, 2, 0) \le (6, 3, 2)$ (Đúng) | $(6, 3, 2) + (0, 1, 3) = (6, 4, 5)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{F}]$ |
| 4 | $(6, 4, 5)$ | $P_4$ | $(6, 0, 0) \le (6, 4, 5)$ (Đúng) | $(6, 4, 5) + (3, 0, 2) = (9, 4, 7)$ | $[\text{T}, \text{F}, \text{T}, \text{T}, \text{T}]$ |
| 5 | $(9, 4, 7)$ | $P_1$ | $(7, 4, 3) \le (9, 4, 7)$ (Đúng) | $(9, 4, 7) + (0, 1, 0) = (9, 5, 7)$ | $[\text{T}, \text{T}, \text{T}, \text{T}, \text{T}]$ |

- **Kết luận ý 2:** Trạng thái sau cấp phát thử là **AN TOÀN** với chuỗi an toàn $\langle P_2, P_0, P_3, P_4, P_1 \rangle$. Vì vậy **yêu cầu $(0, 1, 1)$ của tiến trình $P_3$ ĐƯỢC CẤP PHÁT ngay**.

---

### Câu 3 (2đ)

#### 1. Đề bài
Sử dụng tài khoản `root` trên Linux, cung cấp các lệnh thực hiện các yêu cầu sau:
- Tạo 2 người dùng `sv1`, `sv2` thuộc nhóm `sv`
- Tạo người dùng `gv1` thuộc nhóm `gv`
- Tạo thư mục `/sv1`
- Phân quyền để `sv1` là chủ sở hữu thư mục `/baitap`, `sv1` có đủ quyền, `sv2` có quyền đọc/truy cập
- Phân quyền để `gv1` có quyền đọc/truy cập thư mục `/sv1`

#### 2. Kiến thức sử dụng
- **Quản trị tài khoản, nhóm và phân quyền hệ thống tệp trên Linux (Kiến thức thực hành hệ điều hành Linux ngoài giáo trình C1–C5):**
  - Tạo nhóm: `groupadd <group>`.
  - Tạo người dùng thuộc nhóm: `useradd -m -g <group> <user>`.
  - Tạo thư mục: `mkdir -p <dir>`.
  - Đổi chủ sở hữu và nhóm sở hữu: `chown <owner>:<group> <dir>`.
  - Phân quyền UGO (`u`: *owner*, `g`: *group*, `o`: *others*) qua `chmod`:
    - `r` (`4`): quyền đọc danh sách tệp/thư mục con (`ls`).
    - `w` (`2`): quyền tạo mới/xóa/đổi tên mục con bên trong thư mục.
    - `x` (`1`): quyền đi vào (`cd`) và truy cập các mục bên trong thư mục.
  - Phân quyền chi tiết cho người dùng riêng lẻ ngoài nhóm sở hữu (nếu cần): `setfacl` (POSIX ACL).

#### 3. Cách tiếp cận & xử lý bài toán
- **Lưu ý đặc biệt về đường dẫn trong đề thi gốc:** Gạch đầu dòng $3$ và $5$ nhắc đến thư mục `/sv1`, trong khi gạch đầu dòng $4$ ghi tên thư mục `/baitap`. Đây rất có thể là lỗi đánh máy khi biên tập đề (viết nhầm `/sv1` thành `/baitap`), hoặc `/baitap` là một thư mục riêng khác. Để đảm bảo chính xác tuyệt đối theo mọi hướng chấm bài, lời giải dưới đây sẽ:
  1. Tạo đủ nhóm (`sv`, `gv`), người dùng (`sv1`, `sv2`, `gv1`) và thư mục `/sv1`.
  2. Thực hiện phân quyền trực tiếp cho cả hai tình huống: nếu thư mục là `/sv1` (đồng bộ 3 gạch đầu dòng cuối) **và** bổ sung lệnh tạo/phân quyền cho thư mục `/baitap` (theo đúng nguyên văn gạch đầu dòng thứ $4$).
- **Quy tắc gán quyền:**
  - `sv1` làm chủ sở hữu (`u`) với đủ quyền `rwx` (`7`).
  - `sv2` thuộc cùng nhóm `sv` (`g`) nên nhóm sở hữu đặt là `sv` với quyền đọc/truy cập `r-x` (`5`).
  - `gv1` thuộc nhóm `gv` nên nằm trong lớp `others` (`o`), cấp quyền đọc/truy cập `r-x` (`5`) (hoặc dùng `setfacl` nếu muốn khóa mọi `others` khác ngoài `gv1`).

#### 4. Lời giải chuẩn tự luận

Thực hiện tuần tự các lệnh dưới quyền quản trị `root` như sau:

**Bước 1: Tạo nhóm `sv` và 2 người dùng `sv1`, `sv2` thuộc nhóm `sv`**

```bash
groupadd sv
useradd -m -g sv sv1
useradd -m -g sv sv2
```

- `groupadd sv`: Tạo nhóm `sv`.
- `useradd -m -g sv sv1` và `useradd -m -g sv sv2`: Tạo tài khoản `sv1`, `sv2` với nhóm chính (`-g`) là `sv` và tạo thư mục cá nhân (`/home/sv1`, `/home/sv2`) nhờ `-m`.

**Bước 2: Tạo nhóm `gv` và người dùng `gv1` thuộc nhóm `gv`**

```bash
groupadd gv
useradd -m -g gv gv1
```

- `groupadd gv`: Tạo nhóm `gv`.
- `useradd -m -g gv gv1`: Tạo tài khoản `gv1` với nhóm chính là `gv` và thư mục cá nhân `/home/gv1`.

**Bước 3: Tạo thư mục `/sv1`**

```bash
mkdir -p /sv1
```

**Bước 4 & Bước 5: Phân quyền trên thư mục (xét đầy đủ cả 2 trường hợp theo nguyên văn đề bài)**

- **Trường hợp 1 — Thực hiện trên `/sv1` (coi `/baitap` ở gạch đầu dòng 4 là nhầm tên của `/sv1`):**

```bash
chown sv1:sv /sv1
chmod 755 /sv1
```

*(Tương đương: `chown sv1 /sv1`, `chgrp sv /sv1`, và `chmod u=rwx,g=rx,o=rx /sv1`)*.

Giải thích từng bit quyền trên `/sv1` (hiển thị với `ls -ld /sv1` là `drwxr-xr-x`):
- **`u` (`sv1` — chủ sở hữu): `rwx` ($4 + 2 + 1 = 7$):** `sv1` có đủ mọi quyền đọc (`r`), ghi/tạo/xóa tệp (`w`) và truy cập thư mục (`x`).
- **`g` (nhóm `sv`, gồm `sv2`): `r-x` ($4 + 0 + 1 = 5$):** `sv2` có quyền đọc nội dung (`r`) và truy cập vào thư mục (`x`).
- **`o` (*others*, gồm `gv1` thuộc nhóm `gv`): `r-x` ($4 + 0 + 1 = 5$):** `gv1` có quyền đọc (`r`) và truy cập vào thư mục (`/sv1`) (`x`).

- **Trường hợp 2 — Theo đúng từng chữ đề bài (xem `/baitap` và `/sv1` là $2$ thư mục riêng biệt):**

```bash
mkdir -p /baitap
chown sv1:sv /baitap
chmod 750 /baitap

chown sv1:sv /sv1
chmod 755 /sv1
```

Giải thích thêm:
- Trên `/baitap`: `chown sv1:sv /baitap` đặt `sv1` làm chủ sở hữu và `sv` (chứa `sv2`) làm nhóm sở hữu; `chmod 750 /baitap` (`u=rwx,g=rx,o=`) cấp đủ quyền cho `sv1` (`7`: `rwx`), quyền đọc/truy cập cho `sv2` (`5`: `r-x`), và không mở quyền cho các tài khoản ngoài nhóm (`0`: `---`).
- Trên `/sv1`: `chmod 755 /sv1` (hoặc nếu chỉ muốn cấp riêng cho `gv1` trong nhóm `others` thì dùng `chmod 750 /sv1` kết hợp `setfacl -m u:gv1:rx /sv1`) đảm bảo `gv1` có quyền đọc (`r`) và truy cập (`x`) thư mục `/sv1`.
