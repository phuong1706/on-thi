# Đáp Án Chi Tiết — Kỳ 20181 (K62) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20181_K62.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

### Câu 1 (4 điểm)

#### 1. Đề bài
Một hệ thống có $5$ tiến trình ($P_0, P_1, P_2, P_3, P_4$) và $4$ kiểu tài nguyên ($R_0, R_1, R_2, R_3$) với số lượng hiện có tương ứng là $(3, 3, 2, 1)$.

Cấu trúc dữ liệu `Max`, `Allocation` tại một thời điểm có giá trị cho trong bảng sau:

| Tiến trình | $R_0$ | $R_1$ | $R_2$ | $R_3$ | $R_0$ | $R_1$ | $R_2$ | $R_3$ |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $P_0$ | $4$ | $2$ | $1$ | $2$ | $2$ | $0$ | $0$ | $1$ |
| $P_1$ | $5$ | $2$ | $5$ | $2$ | $3$ | $1$ | $2$ | $1$ |
| $P_2$ | $2$ | $3$ | $1$ | $6$ | $2$ | $1$ | $0$ | $3$ |
| $P_3$ | $1$ | $4$ | $2$ | $4$ | $1$ | $3$ | $1$ | $2$ |
| $P_4$ | $3$ | $6$ | $6$ | $5$ | $1$ | $4$ | $3$ | $2$ |
| **Cấu trúc** | **Max** | **Max** | **Max** | **Max** | **Allocation** | **Allocation** | **Allocation** | **Allocation** |

1. Xác định số lượng ban đầu của các tài nguyên.
2. Xác định giá trị của cấu trúc dữ liệu `Need`.
3. Hệ thống có an toàn? Chỉ rõ giá trị `Finish`, `Work` tại các bước chạy của thuật toán và chuỗi an toàn (nếu có).
4. Nếu $P_1$ yêu cầu tài nguyên $(1, 1, 0, 0)$, yêu cầu có được đáp ứng?

#### 2. Kiến thức sử dụng
- **Phòng tránh bế tắc (Deadlock Avoidance) & Thuật toán Nhà băng (Banker's Algorithm — Dijkstra) (Chương 2, Mục 5.3; Bản đồ kiến thức `Ch.2 · Định lý 2.27` & `Thuật toán 2.28`):**
  - **Cấu trúc dữ liệu:** Với $n$ tiến trình và $m$ kiểu tài nguyên:
    - $\text{Total}[j]$: tổng số lượng ban đầu của kiểu tài nguyên $R_j$.
    - $\text{Available}[j]$: số lượng tài nguyên $R_j$ đang rỗi (hiện có) tại thời điểm xét. Quan hệ bảo toàn:

      $$\text{Total}[j] = \text{Available}[j] + \sum_{i=0}^{n-1} \text{Allocation}[i][j]$$

    - $\text{Max}[i][j]$: nhu cầu tối đa của tiến trình $P_i$ đối với tài nguyên $R_j$.
    - $\text{Allocation}[i][j]$: số lượng tài nguyên $R_j$ đã cấp phát cho tiến trình $P_i$.
    - $\text{Need}[i][j] = \text{Max}[i][j] - \text{Allocation}[i][j]$: số lượng tài nguyên $R_j$ mà $P_i$ còn có thể yêu cầu thêm.
  - **Thuật toán kiểm tra trạng thái an toàn `Safe()`:**
    1. Khởi tạo $\text{Work} = \text{Available}$ và $\text{Finish}[i] = \text{False}$ với mọi $i = 0, \dots, n-1$.
    2. Tìm chỉ số $i$ thỏa mãn $\text{Finish}[i] == \text{False}$ và $\text{Need}[i] \le \text{Work}$ (so sánh theo từng thành phần). Nếu không tìm được $i$ nào, chuyển sang bước 4.
    3. Cập nhật $\text{Work} = \text{Work} + \text{Allocation}[i]$, gán $\text{Finish}[i] = \text{True}$, ghi $P_i$ vào chuỗi an toàn rồi quay lại bước 2.
    4. Nếu $\text{Finish}[i] == \text{True}$ với mọi $i$ thì hệ thống ở **trạng thái an toàn**; ngược lại hệ thống **không an toàn**.
  - **Thuật toán xử lý yêu cầu cấp phát $\text{Request}_i$ của tiến trình $P_i$:**
    1. Kiểm tra $\text{Request}_i \le \text{Need}[i]$. Nếu sai, báo lỗi vượt quá mức khai báo tối đa.
    2. Kiểm tra $\text{Request}_i \le \text{Available}$. Nếu sai, $P_i$ phải chờ vì chưa đủ tài nguyên rỗi.
    3. Giả định cấp phát tạm thời:

       $$\text{Available}' = \text{Available} - \text{Request}_i, \quad \text{Allocation}'[i] = \text{Allocation}[i] + \text{Request}_i, \quad \text{Need}'[i] = \text{Need}[i] - \text{Request}_i$$

       Chạy thuật toán `Safe()` trên trạng thái mới: nếu an toàn thì cấp phát thật; nếu không an toàn thì hoàn trả trạng thái cũ và buộc $P_i$ phải chờ.

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định dữ liệu đầu vào:** Đề bài cho trực tiếp **số lượng hiện có** tức là vector $\text{Available} = (3, 3, 2, 1)$ (chú ý phân biệt với dạng đề cho tổng ban đầu $\text{Total}$ rồi mới trừ đi $\sum \text{Allocation}$ để ra $\text{Available}$).
- **Trình tự xử lý 4 ý:**
  - Ở ý (1), cộng tổng cột của bảng `Allocation` cho từng tài nguyên $R_0, R_1, R_2, R_3$ rồi cộng với `Available` để tìm `Total`.
  - Ở ý (2), tính từng phần tử của `Need = Max - Allocation` và kiểm tra không có giá trị âm.
  - Ở ý (3), lập bảng vết chạy thuật toán `Safe()`, ghi rõ ở mỗi bước tiến trình nào được chọn, vector `Work` trước và sau khi cộng `Allocation[i]`, cùng trạng thái mảng `Finish`.
  - Ở ý (4), kiểm tra đủ cả hai điều kiện tiên quyết ($\text{Request}_1 \le \text{Need}[1]$ và $\text{Request}_1 \le \text{Available}$), cập nhật trạng thái giả định, rồi chạy lại đầy đủ từng bước của `Safe()` trên trạng thái mới để kết luận.
- **Lỗi dễ mất điểm:** Nhầm $\text{Available} = (3, 3, 2, 1)$ thành $\text{Total}$; quên tính tổng $\sum \text{Allocation}$ ở ý (1); hoặc ở ý (4) chỉ trả lời "có" mà không chạy lại đầy đủ bảng vết `Work`/`Finish` của thuật toán `Safe()`.

#### 4. Lời giải chuẩn tự luận

**1. Xác định số lượng ban đầu (`Total`) của các tài nguyên:**

Đề bài cho biết số lượng tài nguyên hiện có (đang rỗi) là:

$$\text{Available} = (3, 3, 2, 1)$$

Tổng số lượng tài nguyên đã được cấp phát cho $5$ tiến trình $P_0, P_1, P_2, P_3, P_4$ đối với từng kiểu tài nguyên là:

- Với $R_0$: $\sum_{i=0}^{4} \text{Allocation}[i][0] = 2 + 3 + 2 + 1 + 1 = 9$.
- Với $R_1$: $\sum_{i=0}^{4} \text{Allocation}[i][1] = 0 + 1 + 1 + 3 + 4 = 9$.
- Với $R_2$: $\sum_{i=0}^{4} \text{Allocation}[i][2] = 0 + 2 + 0 + 1 + 3 = 6$.
- Với $R_3$: $\sum_{i=0}^{4} \text{Allocation}[i][3] = 1 + 1 + 3 + 2 + 2 = 9$.

Vậy $\sum \text{Allocation} = (9, 9, 6, 9)$. Số lượng ban đầu của các tài nguyên là:

$$\text{Total} = \text{Available} + \sum_{i=0}^{4} \text{Allocation}[i] = (3, 3, 2, 1) + (9, 9, 6, 9) = (12, 12, 8, 10)$$

Cụ thể: $R_0 = 12$, $R_1 = 12$, $R_2 = 8$, $R_3 = 10$.

---

**2. Xác định giá trị của cấu trúc dữ liệu `Need`:**

Áp dụng công thức $\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$ cho từng tiến trình:

- $\text{Need}[0] = (4, 2, 1, 2) - (2, 0, 0, 1) = (2, 2, 1, 1)$
- $\text{Need}[1] = (5, 2, 5, 2) - (3, 1, 2, 1) = (2, 1, 3, 1)$
- $\text{Need}[2] = (2, 3, 1, 6) - (2, 1, 0, 3) = (0, 2, 1, 3)$
- $\text{Need}[3] = (1, 4, 2, 4) - (1, 3, 1, 2) = (0, 1, 1, 2)$
- $\text{Need}[4] = (3, 6, 6, 5) - (1, 4, 3, 2) = (2, 2, 3, 3)$

Bảng giá trị `Need`:

| Tiến trình | $R_0$ | $R_1$ | $R_2$ | $R_3$ |
| :---: | :---: | :---: | :---: | :---: |
| $P_0$ | $2$ | $2$ | $1$ | $1$ |
| $P_1$ | $2$ | $1$ | $3$ | $1$ |
| $P_2$ | $0$ | $2$ | $1$ | $3$ |
| $P_3$ | $0$ | $1$ | $1$ | $2$ |
| $P_4$ | $2$ | $2$ | $3$ | $3$ |

---

**3. Kiểm tra trạng thái an toàn của hệ thống:**

Khởi tạo:

$$\text{Work} = \text{Available} = (3, 3, 2, 1), \quad \text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}, \text{False}]$$

Thực hiện từng bước của thuật toán `Safe()` (duyệt theo thứ tự chỉ số tăng dần $P_0 \to P_4$):

- **Bước 1:** Với $\text{Work} = (3, 3, 2, 1)$, kiểm tra $P_0$ có $\text{Finish}[0] = \text{False}$ và $\text{Need}[0] = (2, 2, 1, 1) \le (3, 3, 2, 1)$ (thỏa mãn). Chọn **$P_0$** thực thi và giải phóng tài nguyên:

  $$\text{Work} = (3, 3, 2, 1) + (2, 0, 0, 1) = (5, 3, 2, 2), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{False}, \text{False}]$$

- **Bước 2:** Với $\text{Work} = (5, 3, 2, 2)$:
  - $P_1$: $\text{Need}[1] = (2, 1, 3, 1) \not\le (5, 3, 2, 2)$ (không đủ $R_2$ vì $3 > 2$).
  - $P_2$: $\text{Need}[2] = (0, 2, 1, 3) \not\le (5, 3, 2, 2)$ (không đủ $R_3$ vì $3 > 2$).
  - $P_3$: $\text{Need}[3] = (0, 1, 1, 2) \le (5, 3, 2, 2)$ (thỏa mãn). Chọn **$P_3$** thực thi và giải phóng tài nguyên:

    $$\text{Work} = (5, 3, 2, 2) + (1, 3, 1, 2) = (6, 6, 3, 4), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{True}, \text{False}]$$

- **Bước 3:** Với $\text{Work} = (6, 6, 3, 4)$, kiểm tra $P_1$ có $\text{Finish}[1] = \text{False}$ và $\text{Need}[1] = (2, 1, 3, 1) \le (6, 6, 3, 4)$ (thỏa mãn). Chọn **$P_1$** thực thi và giải phóng tài nguyên:

  $$\text{Work} = (6, 6, 3, 4) + (3, 1, 2, 1) = (9, 7, 5, 5), \quad \text{Finish} = [\text{True}, \text{True}, \text{False}, \text{True}, \text{False}]$$

- **Bước 4:** Với $\text{Work} = (9, 7, 5, 5)$, kiểm tra $P_2$ có $\text{Finish}[2] = \text{False}$ và $\text{Need}[2] = (0, 2, 1, 3) \le (9, 7, 5, 5)$ (thỏa mãn). Chọn **$P_2$** thực thi và giải phóng tài nguyên:

  $$\text{Work} = (9, 7, 5, 5) + (2, 1, 0, 3) = (11, 8, 5, 8), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{False}]$$

- **Bước 5:** Với $\text{Work} = (11, 8, 5, 8)$, kiểm tra $P_4$ có $\text{Finish}[4] = \text{False}$ và $\text{Need}[4] = (2, 2, 3, 3) \le (11, 8, 5, 8)$ (thỏa mãn). Chọn **$P_4$** thực thi và giải phóng tài nguyên:

  $$\text{Work} = (11, 8, 5, 8) + (1, 4, 3, 2) = (12, 12, 8, 10), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{True}]$$

Bảng tổng hợp quá trình chạy thuật toán `Safe()`:

| Bước | Tiến trình chọn | `Work` trước | `Need[i]` | Điều kiện $\text{Need}[i] \le \text{Work}$ | `Allocation[i]` | `Work` sau | `Finish` sau bước (`[P0, P1, P2, P3, P4]`) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Khởi tạo | — | $(3, 3, 2, 1)$ | — | — | — | $(3, 3, 2, 1)$ | `[F, F, F, F, F]` |
| $1$ | $P_0$ | $(3, 3, 2, 1)$ | $(2, 2, 1, 1)$ | Thỏa mãn | $(2, 0, 0, 1)$ | $(5, 3, 2, 2)$ | `[T, F, F, F, F]` |
| $2$ | $P_3$ | $(5, 3, 2, 2)$ | $(0, 1, 1, 2)$ | Thỏa mãn | $(1, 3, 1, 2)$ | $(6, 6, 3, 4)$ | `[T, F, F, T, F]` |
| $3$ | $P_1$ | $(6, 6, 3, 4)$ | $(2, 1, 3, 1)$ | Thỏa mãn | $(3, 1, 2, 1)$ | $(9, 7, 5, 5)$ | `[T, T, F, T, F]` |
| $4$ | $P_2$ | $(9, 7, 5, 5)$ | $(0, 2, 1, 3)$ | Thỏa mãn | $(2, 1, 0, 3)$ | $(11, 8, 5, 8)$ | `[T, T, T, T, F]` |
| $5$ | $P_4$ | $(11, 8, 5, 8)$ | $(2, 2, 3, 3)$ | Thỏa mãn | $(1, 4, 3, 2)$ | $(12, 12, 8, 10)$ | `[T, T, T, T, T]` |

**Kết luận:** Tất cả các giá trị trong `Finish` đều bằng `True` (và $\text{Work}$ cuối cùng $(12, 12, 8, 10)$ khớp đúng $\text{Total}$), nên hệ thống đang ở **trạng thái an toàn** với một chuỗi an toàn là $\langle P_0, P_3, P_1, P_2, P_4 \rangle$ *(chú ý: mọi hoán vị của $\{P_1, P_2, P_4\}$ sau $P_0, P_3$ cũng đều là chuỗi an toàn hợp lệ)*.

---

**4. Xét yêu cầu cấp phát thêm của $P_1$: $\text{Request}_1 = (1, 1, 0, 0)$:**

- **Bước 1 (Kiểm tra tính hợp lệ so với nhu cầu tối đa còn lại):**

  $$\text{Request}_1 = (1, 1, 0, 0) \le \text{Need}[1] = (2, 1, 3, 1) \quad (\text{vì } 1 \le 2,\; 1 \le 1,\; 0 \le 3,\; 0 \le 1)$$

  Điều kiện 1 thỏa mãn.

- **Bước 2 (Kiểm tra khả năng đáp ứng từ tài nguyên đang rỗi):**

  $$\text{Request}_1 = (1, 1, 0, 0) \le \text{Available} = (3, 3, 2, 1) \quad (\text{vì } 1 \le 3,\; 1 \le 3,\; 0 \le 2,\; 0 \le 1)$$

  Điều kiện 2 thỏa mãn.

- **Bước 3 (Giả định cấp phát tạm thời và kiểm tra an toàn):**
  Cập nhật các cấu trúc dữ liệu cho trạng thái giả định mới:
  - $\text{Available}' = (3, 3, 2, 1) - (1, 1, 0, 0) = (2, 2, 2, 1)$
  - $\text{Allocation}'[1] = (3, 1, 2, 1) + (1, 1, 0, 0) = (4, 2, 2, 1)$
  - $\text{Need}'[1] = (2, 1, 3, 1) - (1, 1, 0, 0) = (1, 0, 3, 1)$
  - Các tiến trình $P_0, P_2, P_3, P_4$ giữ nguyên giá trị `Allocation` và `Need`.

  Bảng `Allocation'` và `Need'` ở trạng thái giả định:

  | Tiến trình | `Allocation'` | `Need'` |
  | :---: | :---: | :---: |
  | $P_0$ | $(2, 0, 0, 1)$ | $(2, 2, 1, 1)$ |
  | $P_1$ | $(4, 2, 2, 1)$ | $(1, 0, 3, 1)$ |
  | $P_2$ | $(2, 1, 0, 3)$ | $(0, 2, 1, 3)$ |
  | $P_3$ | $(1, 3, 1, 2)$ | $(0, 1, 1, 2)$ |
  | $P_4$ | $(1, 4, 3, 2)$ | $(2, 2, 3, 3)$ |

  Chạy thuật toán `Safe()` với $\text{Work} = \text{Available}' = (2, 2, 2, 1)$ và $\text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}, \text{False}]$:

  - **Bước 1:** Với $\text{Work} = (2, 2, 2, 1)$, kiểm tra $P_0$ có $\text{Need}'[0] = (2, 2, 1, 1) \le (2, 2, 2, 1)$ (thỏa mãn). Chọn **$P_0$**:

    $$\text{Work} = (2, 2, 2, 1) + (2, 0, 0, 1) = (4, 2, 2, 2), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{False}, \text{False}]$$

  - **Bước 2:** Với $\text{Work} = (4, 2, 2, 2)$:
    - $P_1$: $\text{Need}'[1] = (1, 0, 3, 1) \not\le (4, 2, 2, 2)$ (thiếu $R_2$ vì $3 > 2$).
    - $P_2$: $\text{Need}'[2] = (0, 2, 1, 3) \not\le (4, 2, 2, 2)$ (thiếu $R_3$ vì $3 > 2$).
    - $P_3$: $\text{Need}'[3] = (0, 1, 1, 2) \le (4, 2, 2, 2)$ (thỏa mãn). Chọn **$P_3$**:

      $$\text{Work} = (4, 2, 2, 2) + (1, 3, 1, 2) = (5, 5, 3, 4), \quad \text{Finish} = [\text{True}, \text{False}, \text{False}, \text{True}, \text{False}]$$

  - **Bước 3:** Với $\text{Work} = (5, 5, 3, 4)$, $P_1$ có $\text{Need}'[1] = (1, 0, 3, 1) \le (5, 5, 3, 4)$ (thỏa mãn). Chọn **$P_1$**:

    $$\text{Work} = (5, 5, 3, 4) + (4, 2, 2, 1) = (9, 7, 5, 5), \quad \text{Finish} = [\text{True}, \text{True}, \text{False}, \text{True}, \text{False}]$$

  - **Bước 4:** Với $\text{Work} = (9, 7, 5, 5)$, $P_2$ có $\text{Need}'[2] = (0, 2, 1, 3) \le (9, 7, 5, 5)$ (thỏa mãn). Chọn **$P_2$**:

    $$\text{Work} = (9, 7, 5, 5) + (2, 1, 0, 3) = (11, 8, 5, 8), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{False}]$$

  - **Bước 5:** Với $\text{Work} = (11, 8, 5, 8)$, $P_4$ có $\text{Need}'[4] = (2, 2, 3, 3) \le (11, 8, 5, 8)$ (thỏa mãn). Chọn **$P_4$**:

    $$\text{Work} = (11, 8, 5, 8) + (1, 4, 3, 2) = (12, 12, 8, 10), \quad \text{Finish} = [\text{True}, \text{True}, \text{True}, \text{True}, \text{True}]$$

  Bảng tóm tắt chạy kiểm tra an toàn cho trạng thái giả định:

  | Bước | Tiến trình chọn | `Work` trước | `Need'[i]` | `Allocation'[i]` | `Work` sau | `Finish` sau bước (`[P0, P1, P2, P3, P4]`) |
  | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
  | Khởi tạo | — | $(2, 2, 2, 1)$ | — | — | $(2, 2, 2, 1)$ | `[F, F, F, F, F]` |
  | $1$ | $P_0$ | $(2, 2, 2, 1)$ | $(2, 2, 1, 1)$ | $(2, 0, 0, 1)$ | $(4, 2, 2, 2)$ | `[T, F, F, F, F]` |
  | $2$ | $P_3$ | $(4, 2, 2, 2)$ | $(0, 1, 1, 2)$ | $(1, 3, 1, 2)$ | $(5, 5, 3, 4)$ | `[T, F, F, T, F]` |
  | $3$ | $P_1$ | $(5, 5, 3, 4)$ | $(1, 0, 3, 1)$ | $(4, 2, 2, 1)$ | $(9, 7, 5, 5)$ | `[T, T, F, T, F]` |
  | $4$ | $P_2$ | $(9, 7, 5, 5)$ | $(0, 2, 1, 3)$ | $(2, 1, 0, 3)$ | $(11, 8, 5, 8)$ | `[T, T, T, T, F]` |
  | $5$ | $P_4$ | $(11, 8, 5, 8)$ | $(2, 2, 3, 3)$ | $(1, 4, 3, 2)$ | $(12, 12, 8, 10)$ | `[T, T, T, T, T]` |

**Kết luận:** Hệ thống sau khi cấp phát thử vẫn ở **trạng thái an toàn** với chuỗi an toàn $\langle P_0, P_3, P_1, P_2, P_4 \rangle$. Vậy **yêu cầu tài nguyên $(1, 1, 0, 0)$ của $P_1$ được đáp ứng ngay lập tức**.

---

### Câu 2 (3 điểm)

#### 1. Đề bài
1. Phân biệt các chiến lược quản lý bộ nhớ: phân chương, phân đoạn và phân trang.
2. Một hệ thống có bảng quản lý đoạn như sau:

| Segment | Base | Length |
| :---: | :---: | :---: |
| $0$ | $1219$ | $600$ |
| $1$ | $3300$ | $14$ |
| $2$ | $90$ | $100$ |
| $3$ | $2327$ | $580$ |
| $4$ | $1952$ | $96$ |

Xác định địa chỉ vật lý tương ứng với các địa chỉ logic: $(3, 400)$, $(4, 112)$.

#### 2. Kiến thức sử dụng
- **Các chiến lược quản lý bộ nhớ (Chương 3, Mục 2.1, 2.2, 2.3, 2.4; Bản đồ kiến thức `Ch.3 · Định nghĩa 3.5`–`3.9`):**
  - **Phân chương (Partitioning):** Chia thành **Phân chương cố định** (Fixed Partitioning — bộ nhớ chia trước thành các chương cố định, mỗi chương chứa tối đa $1$ tiến trình) và **Phân chương động** (Dynamic Partitioning — cấp phát vùng nhớ liên tục có kích thước vừa đúng yêu cầu của tiến trình khi nạp).
  - **Phân đoạn (Segmentation):** Chương trình được chia thành các đoạn (segment) có ý nghĩa logic tự nhiên (mã lệnh, dữ liệu, ngăn xếp, hàm con) với độ dài khác nhau; mỗi đoạn có thể nằm ở vùng nhớ vật lý rời rạc nhau nhưng bên trong từng đoạn vẫn cấp phát liên tục.
  - **Phân trang (Paging):** Không gian vật lý chia thành các **khung trang (frame)** kích thước cố định bằng nhau ($2^n$ bytes), không gian logic của tiến trình chia thành các **trang (page)** có cùng kích thước; các trang của một tiến trình được nạp vào các khung trang bất kỳ (không cần liên tục).
- **Quy trình kiểm tra và chuyển đổi địa chỉ phân đoạn $\langle s, d \rangle$ (Chương 3, Mục 2.3, Hộp T32; Bản đồ kiến thức `Ch.3 · Thuật toán 3.2`):**
  1. Kiểm tra tính hợp lệ của số hiệu đoạn $s$ ($0 \le s < \text{STLR}$, tức $s$ nằm trong bảng đoạn).
  2. Tra mục thứ $s$ trong bảng quản lý đoạn (Segment Table) để lấy cặp giá trị $(\text{Base}_s, \text{Length}_s)$.
  3. Kiểm tra độ lệch $d$: phải thỏa mãn $0 \le d < \text{Length}_s$. Nếu $d \ge \text{Length}_s$ hoặc $d < 0$ thì MMU phát sinh ngắt lỗi truy nhập bộ nhớ ngoài phạm vi đoạn (*trap / addressing error*).
  4. Nếu hợp lệ, tính địa chỉ vật lý theo công thức:

     $$\text{Physical Address} = \text{Base}_s + d$$

#### 3. Cách tiếp cận & xử lý bài toán
- Ở ý (1), cần làm rõ bản chất từng chiến lược (bao gồm cả hai nhánh cố định và động của phân chương) rồi so sánh đối chiếu theo các tiêu chí cốt lõi: cách chia bộ nhớ, yêu cầu cấp phát liên tục, cấu trúc địa chỉ logic & phần cứng ánh xạ, loại phân mảnh phát sinh, khả năng bảo vệ và chia sẻ mã.
- Ở ý (2), phải kiểm tra cả hai điều kiện: $s$ có tồn tại trong bảng đoạn không ($s \in \{0, 1, 2, 3, 4\}$) và $0 \le d < \text{Length}_s$ **trước khi** cộng $\text{Base}_s + d$.
- **Lỗi dễ mất điểm:** Quên kiểm tra điều kiện $d < \text{Length}_s$ ở địa chỉ $(4, 112)$ mà cộng thẳng $1952 + 112 = 2064$; hoặc nhầm lẫn giữa phân mảnh trong (Internal Fragmentation) và phân mảnh ngoài (External Fragmentation) ở 3 chiến lược.

#### 4. Lời giải chuẩn tự luận

**1. Phân biệt các chiến lược quản lý bộ nhớ: phân chương, phân đoạn và phân trang:**

**a) Khái quát cơ chế hoạt động:**
- **Phân chương (Partitioning):**
  - *Phân chương cố định:* Bộ nhớ chính được chia trước thành $N$ chương có kích thước cố định; mỗi tiến trình chiếm trọn một chương đủ lớn và phải nằm liên tục trong chương đó.
  - *Phân chương động:* Bộ nhớ cấp phát động một vùng trống liên tục có kích thước vừa đúng với kích thước toàn bộ tiến trình khi nạp vào RAM (theo các chiến lược First Fit, Best Fit, Worst Fit hoặc Buddy).
- **Phân đoạn (Segmentation):** Chương trình được chia thành nhiều đoạn độc lập phản ánh cấu trúc logic do người lập trình nhìn nhận (đoạn chương trình chính, thủ tục con, dữ liệu, stack...). Mỗi đoạn có kích thước thay đổi tùy ý và được cấp phát vào các vùng nhớ liên tục riêng rẽ (các đoạn khác nhau không cần nằm kề nhau trong RAM).
- **Phân trang (Paging):** Bộ nhớ vật lý chia thành các khung trang (frames) có kích thước cố định bằng nhau ($2^n$ bytes), còn không gian địa chỉ logic của tiến trình cũng chia thành các trang (pages) có kích thước đúng bằng kích thước khung trang. Các trang được nạp rời rạc vào bất kỳ khung trang trống nào trong RAM thông qua bảng trang (Page Table).

**b) Bảng so sánh chi tiết ba chiến lược:**

| Tiêu chí so sánh | Phân chương (Cố định & Động) | Phân đoạn (Segmentation) | Phân trang (Paging) |
| :--- | :--- | :--- | :--- |
| **Cách chia không gian** | Chia theo kích thước khối nhớ vật lý chứa toàn bộ tiến trình (chia trước cố định hoặc cắt động lúc nạp). | Chia theo ý nghĩa **logic** của chương trình (code, data, stack, module...), kích thước các đoạn khác nhau. | Chia thuần túy về mặt **vật lý/kỹ thuật** thành các khối bằng nhau (trang = khung trang $= 2^n$). |
| **Yêu cầu cấp phát liên tục** | Toàn bộ tiến trình phải nằm **liên tục** trong một vùng nhớ duy nhất. | Từng đoạn nằm liên tục bên trong nó, nhưng các đoạn khác nhau của cùng tiến trình **không cần liên tục**. | **Không cần liên tục**: các trang có thể nằm rải rác ở các khung trang bất kỳ trong RAM. |
| **Cấu trúc địa chỉ logic** | Địa chỉ tuyến tính 1 chiều (offset từ đầu vùng nhớ của tiến trình). | Địa chỉ 2 chiều $\langle s, d \rangle$ ($s$: số hiệu đoạn, $d$: độ lệch trong đoạn). | Địa chỉ 2 chiều $\langle p, d \rangle$ ($p$: số hiệu trang, $d$: độ lệch trong trang). |
| **Cấu trúc quản lý & phần cứng ánh xạ** | Thanh ghi nền/giới hạn (Base/Limit hoặc Relocation register) hoặc khóa bảo vệ chương. | Bảng quản lý đoạn (`Base`, `Length`), thanh ghi `STBR`, `STLR` trong MMU. Kiểm tra $0 \le d < \text{Length}$. | Bảng trang (Page Table ánh xạ $p \to f$), thanh ghi `PTBR`, bộ đệm nhanh `TLB`. Ghép bit $f$ và $d$ (hoặc $f \times \text{PageSize} + d$). |
| **Hiện tượng phân mảnh** | - *Cố định:* có **phân mảnh trong** (phần dư trong chương) và **phân mảnh ngoài**.<br>- *Động:* không có phân mảnh trong, nhưng bị **phân mảnh ngoài** nặng (cần dồn bộ nhớ). | Không có phân mảnh trong, nhưng vẫn bị **phân mảnh ngoài** do các đoạn có kích thước khác nhau tùy ý. | **Không có phân mảnh ngoài**; chỉ có **phân mảnh trong** ở trang cuối cùng của tiến trình (trung bình $\frac{1}{2}$ trang). |
| **Bảo vệ & Chia sẻ giữa tiến trình** | Khó chia sẻ từng phần chương trình hoặc bảo vệ chi tiết theo từng vùng chức năng. | **Rất thuận tiện**: dễ gán quyền đọc/ghi/thực thi và chia sẻ trực tiếp từng đoạn logic (ví dụ đoạn mã `editor`). | Hỗ trợ bảo vệ/chia sẻ theo trang qua bit phân quyền trong bảng trang, nhưng một trang có thể chứa lẫn lộn ranh giới logic. |

---

**2. Xác định địa chỉ vật lý tương ứng với các địa chỉ logic:**

Từ bảng quản lý đoạn, hệ thống có $5$ đoạn được đánh số từ $0$ đến $4$ ($\text{STLR} = 5$).

- **Trường hợp 1: Địa chỉ logic $(3, 400)$**
  - Số hiệu đoạn $s = 3$ (thỏa mãn $0 \le 3 < 5$), độ lệch $d = 400$.
  - Tra hàng $s = 3$ trong bảng quản lý đoạn ta có: $\text{Base}_3 = 2327$, $\text{Length}_3 = 580$.
  - Kiểm tra điều kiện hợp lệ của độ lệch:

    $$0 \le d = 400 < \text{Length}_3 = 580 \quad (\text{hợp lệ})$$

  - Địa chỉ vật lý tương ứng là:

    $$\text{Physical Address} = \text{Base}_3 + d = 2327 + 400 = 2727$$

- **Trường hợp 2: Địa chỉ logic $(4, 112)$**
  - Số hiệu đoạn $s = 4$ (thỏa mãn $0 \le 4 < 5$), độ lệch $d = 112$.
  - Tra hàng $s = 4$ trong bảng quản lý đoạn ta có: $\text{Base}_4 = 1952$, $\text{Length}_4 = 96$.
  - Kiểm tra điều kiện hợp lệ của độ lệch:

    $$d = 112 \ge \text{Length}_4 = 96 \quad (\text{vượt quá giới hạn chiều dài đoạn})$$

  - Kết luận: Địa chỉ logic $(4, 112)$ **bất hợp lệ**, **không tồn tại địa chỉ vật lý tương ứng**; MMU sẽ phát sinh ngắt lỗi truy nhập bộ nhớ ngoài phạm vi đoạn (*trap / addressing error*).

---

### Câu 3 (3 điểm)

#### 1. Đề bài
1. Nêu các đặc điểm chính của phần mềm tự do/nguồn mở.
2. Trên $1$ hệ thống Linux, giả sử có thư mục với kết quả của lệnh `ls` như sau:

```text
drwxrwx--- 2 giangvien1 giangvien 4096 Jul 5 21:03 baitaplon
```

Sử dụng người dùng `root`, đưa ra các câu lệnh để thực hiện các yêu cầu sau:
- Tạo ra người dùng `giangvien2`, phân quyền để có quyền đọc, ghi dữ liệu trong `baitaplon`
- Tạo ra người dùng `sinhvien1`, `sinhvien2`, phân quyền để có quyền đọc dữ liệu trong `baitaplon`
- Tạo $2$ thư mục `sinhvien1`, `sinhvien2`, phân quyền để người dùng có tên tương ứng có quyền đọc, ghi dữ liệu, người dùng `giangvien1`, `giangvien2` có quyền đọc.

#### 2. Kiến thức sử dụng
- **Phần mềm tự do / Nguồn mở (Free Software / Open Source — Chuẩn FSF/GNU GPL & OSI):**
  - **Bốn quyền tự do cơ bản (4 Essential Freedoms):** Tự do chạy vì mọi mục đích (Freedom 0); tự do nghiên cứu và sửa đổi mã nguồn (Freedom 1); tự do phân phối lại bản sao (Freedom 2); tự do cải tiến và phát hành bản sửa đổi cho cộng đồng (Freedom 3).
  - **Nguyên lý công khai mã nguồn, thương mại hóa và Copyleft (GPL):** Mã nguồn phải được cung cấp kèm hoặc có sẵn để tải về; không cấm bán thương mại (thu phí hỗ trợ, đóng gói, triển khai), nhưng không được tước bỏ quyền tự do của người nhận; đối với giấy phép Copyleft (như GNU GPL), mọi sản phẩm phái sinh khi phân phối lại phải giữ nguyên giấy phép gốc và công bố mã nguồn.
- **Quản trị người dùng và phân quyền trên Linux (chuẩn POSIX permissions):**
  - **Phân tích chuỗi quyền 10 ký tự `drwxrwx---`:**
    - Ký tự 1 (`d`): loại đối tượng là thư mục (directory).
    - Ký tự 2–4 (`rwx`): quyền của chủ sở hữu (`owner` = `giangvien1`) gồm đọc (`r` = $4$), ghi (`w` = $2$), thực thi/vào thư mục (`x` = $1$).
    - Ký tự 5–7 (`rwx`): quyền của nhóm sở hữu (`group` = `giangvien`).
    - Ký tự 8–10 (`---`): quyền của người dùng khác (`others`).
  - **Ý nghĩa của bit quyền đối với thư mục trong Linux:**
    - `r` (read): liệt kê tên tệp/thư mục bên trong thư mục.
    - `w` (write): tạo, xóa, đổi tên tệp/thư mục con bên trong thư mục (cần đi kèm `x`).
    - `x` (execute/search): cho phép đi vào thư mục (`cd`) và truy nhập nội dung/inode của các tệp bên trong.
  - **Các lệnh quản trị chuẩn:** `useradd`, `groupadd`, `usermod`, `passwd`, `mkdir`, `chown`, `chgrp`, `chmod`.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1:** Trình bày có hệ thống từ định nghĩa 4 quyền tự do cốt lõi của phần mềm tự do (FSF) đến các đặc trưng về mã nguồn mở, mô hình phát triển cộng đồng, quyền thương mại và tính kế thừa bản quyền (Copyleft / GNU GPL và các giấy phép nguồn mở).
- **Ý 2:** Đọc kỹ thông tin trong dòng `ls -l`:
  - Thư mục `baitaplon` hiện thuộc chủ sở hữu `giangvien1`, nhóm `giangvien`, quyền `drwxrwx---` (`770`).
  - Nhờ nhóm `giangvien` đã có sẵn quyền `rwx` trên `baitaplon`, nên để `giangvien2` có quyền đọc, ghi trong `baitaplon`, chỉ cần đưa `giangvien2` vào nhóm `giangvien`.
  - Để `sinhvien1`, `sinhvien2` đọc được dữ liệu trong `baitaplon`, mở quyền `r-x` cho `others` bằng `chmod o+rx baitaplon` (lưu ý phải có cả `x` mới truy nhập được vào thư mục và đọc tệp bên trong; đồng thời nêu thêm phương án dùng `setfacl` nếu hệ thống yêu cầu chỉ cấp cho riêng 2 sinh viên mà không mở cho mọi user khác).
  - Với 2 thư mục `sinhvien1`, `sinhvien2`: đặt chủ sở hữu tương ứng là `sinhvien1` và `sinhvien2` (quyền `rwx`), đặt nhóm sở hữu là `giangvien` — nhóm chứa cả `giangvien1` và `giangvien2` (quyền `r-x`), và thu hồi toàn bộ quyền của `others` (`---`), tức `chmod 750` (`drwxr-x---`).
- **Lỗi dễ mất điểm:** Quên bit `x` khi cấp quyền đọc hoặc đọc/ghi trên thư mục (chỉ viết `chmod o+r` hoặc `chmod 640` thay vì `o+rx` / `750`, khiến người dùng không `cd` hay mở được tệp bên trong); hoặc cấp quyền `755` cho thư mục `sinhvien1` làm `sinhvien2` đọc được bài của `sinhvien1`.

#### 4. Lời giải chuẩn tự luận

**1. Các đặc điểm chính của phần mềm tự do / nguồn mở (Free / Open Source Software — FOSS):**

1. **Đảm bảo $4$ quyền tự do cơ bản của người dùng (theo Free Software Foundation):**
   - *Quyền tự do 0:* Tự do chạy chương trình với bất kỳ mục đích nào (học tập, cá nhân, nghiên cứu, thương mại).
   - *Quyền tự do 1:* Tự do nghiên cứu cách thức hoạt động của chương trình và chỉnh sửa lại chương trình cho phù hợp với nhu cầu riêng (đòi hỏi phải được tiếp cận mã nguồn).
   - *Quyền tự do 2:* Tự do phân phối lại các bản sao của phần mềm để giúp đỡ, chia sẻ với người khác.
   - *Quyền tự do 3:* Tự do cải tiến chương trình và phát hành các phiên bản đã sửa đổi ra công chúng để cả cộng đồng cùng hưởng lợi (cũng đòi hỏi quyền tiếp cận mã nguồn).

2. **Công khai mã nguồn (Open Source) và tính minh bạch:**
   - Mã nguồn của phần mềm được công bố công khai, cho phép lập trình viên và người dùng kiểm tra chất lượng mã, phát hiện lỗ hổng bảo mật, sửa lỗi và tùy biến linh hoạt mà không bị khóa chặt vào một nhà cung cấp duy nhất (*no vendor lock-in*).

3. **Tự do không đồng nghĩa với "chỉ miễn phí" (Free speech vs. Free beer):**
   - Phần mềm tự do/nguồn mở **cho phép bán thương mại** hoặc thu phí dịch vụ đi kèm (như đóng gói, triển khai, bảo trì, hỗ trợ kỹ thuật, đào tạo). Tuy nhiên, khi phân phối phần mềm (có thu phí hay không), bên nhận vẫn phải được hưởng trọn vẹn các quyền tự do nêu trên và được cung cấp mã nguồn.

4. **Cơ chế giấy phép bản quyền đặc thù (Copyleft và Permissive):**
   - Phần mềm tự do thường sử dụng giấy phép **Copyleft** (tiêu biểu là **GNU GPL**): bắt buộc mọi bản sao hoặc phần mềm phái sinh từ mã nguồn gốc khi phân phối lại phải giữ nguyên giấy phép tự do ban đầu và công bố mã nguồn tương ứng.
   - Một số giấy phép nguồn mở nới lỏng hơn (**Permissive**, như **MIT**, **BSD**, **Apache**) cho phép tích hợp mã nguồn vào cả sản phẩm đóng mã nguồn nhưng vẫn bắt buộc giữ thông báo bản quyền gốc của tác giả.

5. **Mô hình phát triển cộng đồng phân tán:**
   - Phần mềm được xây dựng, rà soát mã (peer review) và bảo trì bởi cộng đồng lập trình viên đông đảo trên toàn cầu, giúp tăng độ ổn định, bảo mật và tuổi thọ của phần mềm.

---

**2. Các câu lệnh Linux thực hiện bằng quyền `root`:**

Phân tích trạng thái ban đầu của thư mục `baitaplon`:

```text
drwxrwx--- 2 giangvien1 giangvien 4096 Jul 5 21:03 baitaplon
```

- `d`: đây là thư mục.
- `rwx` (owner = `giangvien1`): chủ sở hữu `giangvien1` có đủ quyền đọc, ghi và truy nhập vào thư mục.
- `rwx` (group = `giangvien`): mọi người dùng thuộc nhóm `giangvien` đều có đủ quyền đọc, ghi và truy nhập vào thư mục.
- `---` (others): các người dùng còn lại không có quyền truy nhập.

Các câu lệnh thực hiện lần lượt từng yêu cầu (với tài khoản `root`):

**Yêu cầu 1: Tạo người dùng `giangvien2` và phân quyền đọc, ghi dữ liệu trong `baitaplon`:**

Do nhóm `giangvien` đã có sẵn quyền `rwx` trên `baitaplon`, ta tạo `giangvien2` và đưa vào nhóm `giangvien` (có thể tạo nhóm chính mặc định rồi thêm nhóm phụ `giangvien` bằng `usermod -aG`, hoặc gán trực tiếp nhóm chính là `giangvien`):

```bash
useradd -m -g giangvien giangvien2
passwd giangvien2
```

*(Hoặc: `useradd -m giangvien2` sau đó `usermod -aG giangvien giangvien2`. Nếu trong `baitaplon` đã có sẵn các tệp/thư mục con từ trước mà nhóm chưa có quyền ghi, chạy thêm `chmod -R g+rwX baitaplon` để đồng bộ quyền cho các dữ liệu sẵn có).*

**Yêu cầu 2: Tạo người dùng `sinhvien1`, `sinhvien2` và phân quyền đọc dữ liệu trong `baitaplon`:**

- Tạo hai tài khoản `sinhvien1` và `sinhvien2` (kèm thư mục cá nhân `-m` và thiết lập mật khẩu):

```bash
useradd -m sinhvien1
passwd sinhvien1
useradd -m sinhvien2
passwd sinhvien2
```

- Cấp quyền đọc và quyền đi vào thư mục (`r-x`) cho `others` trên `baitaplon` để `sinhvien1`, `sinhvien2` đọc được dữ liệu bên trong:

```bash
chmod o+rx baitaplon
```

*(Giải thích: Đối với thư mục trên Linux, phải có đủ cả quyền `r` và `x` (`r-x`, mã số chuyển từ `770` thành `775`) thì người dùng mới có thể liệt kê tên tệp, đi vào thư mục và đọc nội dung các tệp bên trong; nếu đã có tệp sẵn bên trong chưa mở quyền đọc cho `others`, dùng thêm `chmod -R o+rX baitaplon`. Trường hợp hệ thống chỉ muốn mở quyền đọc riêng cho nhóm sinh viên mà không mở cho mọi người dùng khác, có thể gom `sinhvien1`, `sinhvien2` vào nhóm `sinhvien` bằng `groupadd sinhvien; usermod -aG sinhvien sinhvien1; usermod -aG sinhvien sinhvien2` rồi cấp ACL: `setfacl -m g:sinhvien:rx baitaplon`).*

**Yêu cầu 3: Tạo $2$ thư mục `sinhvien1`, `sinhvien2`; phân quyền để người dùng có tên tương ứng có quyền đọc, ghi dữ liệu, người dùng `giangvien1`, `giangvien2` có quyền đọc:**

Vì cả `giangvien1` và `giangvien2` hiện đều thuộc nhóm `giangvien`, ta tạo $2$ thư mục `sinhvien1`, `sinhvien2`, gán chủ sở hữu tương ứng là `sinhvien1` và `sinhvien2`, gán nhóm sở hữu là `giangvien`, và đặt quyền `750` (`drwxr-x---` — chủ sở hữu có `rwx`, nhóm `giangvien` có `r-x`, những người dùng khác không có quyền gì `---`):

```bash
mkdir sinhvien1 sinhvien2
chown sinhvien1:giangvien sinhvien1
chown sinhvien2:giangvien sinhvien2
chmod 750 sinhvien1 sinhvien2
```

*(Ghi chú: Nếu hai thư mục này được tạo bên trong `baitaplon`, thay đường dẫn thành `baitaplon/sinhvien1` và `baitaplon/sinhvien2`. Khi kiểm tra lại bằng `ls -ld sinhvien1 sinhvien2`, kết quả nhận được là:)*

```text
drwxr-x--- 2 sinhvien1 giangvien 4096 ... sinhvien1
drwxr-x--- 2 sinhvien2 giangvien 4096 ... sinhvien2
```

- Với thư mục `sinhvien1`: `sinhvien1` có quyền `rwx` (đọc, ghi, truy nhập); `giangvien1` và `giangvien2` (thuộc nhóm `giangvien`) có quyền `r-x` (đọc và truy nhập); `sinhvien2` và các người dùng khác có quyền `---` (không được truy nhập).
- Với thư mục `sinhvien2`: `sinhvien2` có quyền `rwx` (đọc, ghi, truy nhập); `giangvien1` và `giangvien2` (thuộc nhóm `giangvien`) có quyền `r-x` (đọc và truy nhập); `sinhvien1` và các người dùng khác có quyền `---` (không được truy nhập).
