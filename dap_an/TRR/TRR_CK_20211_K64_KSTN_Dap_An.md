# Đáp Án Chi Tiết — Kỳ 20211 (K64 KSTN) — Toán Rời Rạc (MI3010)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Toán rời rạc (MI3010)\Cuối kỳ\TRR_CK_20211_K64_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\TRR\` và `Toan_roi_rac_Tong_hop_knowledge_map.html`

> **Lưu ý về cấu trúc đề thi:** Đề thi gốc gồm phần định nghĩa chung (*Một số khái niệm*), **Câu 0** (xác định mã câu hỏi theo ngày tháng sinh $\overline{abcd}$) và **7 phần (Phần I đến Phần VII)**, mỗi phần có **7 câu hỏi** (tổng cộng 49 câu). Trong tệp PDF gốc (3 trang, kết thúc ở Phần VII Câu 7) không in nội dung Phần VIII được nhắc tới ở mục hướng dẫn. Tài liệu này giải **trọn vẹn Câu 0 và toàn bộ 49 câu từ Phần I đến Phần VII** để người học đối chiếu đầy đủ cho mọi mã đề.

---

## Phần Mở Đầu — Tóm Tắt Khái Niệm Đề Cho & Câu 0

Các khái niệm đề thi cung cấp ở trang 1 (dùng xuyên suốt cho Phần V, VI, VII):
- **Khoảng cách, bán kính, đường kính:** Trong đơn đồ thị $G$, khoảng cách $d(u, v)$ là độ dài (số cạnh) đường đi ngắn nhất nối $u$ và $v$; bán kính $\operatorname{rad}(G) = \min_{u \in V} \max_{v \in V} d(u, v)$; đường kính $\operatorname{diam}(G) = \max_{u, v \in V} d(u, v)$.
- **Đồ thị bù:** Với đơn đồ thị $G = \langle V, E \rangle$, đồ thị bù $\overline{G} = \langle V, E' \rangle$ thỏa mãn $\forall u, v \in V,\; (u, v) \in E' \iff u \neq v \text{ và } (u, v) \notin E$.
- **Tập độc lập và số độc lập:** Tập $I \subseteq V$ là *tập độc lập* nếu hai đỉnh bất kỳ trong $I$ không kề nhau; số độc lập $\alpha(G)$ là lực lượng lớn nhất của các tập độc lập trong $G$.
- **Cây đẹp, sâu bướm, số giao nhau, bề dày:** Các định nghĩa bổ trợ được phát biểu nguyên văn ở đầu đề thi.

### Câu 0

#### 1. Đề bài
Với $\overline{ab}$ là tháng sinh của bạn, $\overline{cd}$ là ngày sinh của bạn, cho biết hoán vị thứ $\overline{abcd}$ trong số các hoán vị của $7$ số tự nhiên đầu tiên (được sắp theo thứ tự từ điển).

*(Ví dụ trong đề: mã đề $2902$ ứng với hoán vị thứ $2902$ là $5127463$, từ đó Phần I làm câu 5, Phần II làm câu 1, Phần III làm câu 2, Phần IV làm câu 7, Phần V làm câu 4, Phần VI làm câu 6, Phần VII làm câu 3.)*

#### 2. Kiến thức sử dụng
- **Bài toán liệt kê hoán vị theo thứ tự từ điển (`04_Listing.pdf`, Mục 41–42):** Tập tất cả các hoán vị của $n$ phần tử $\{1, 2, \dots, n\}$ có $n!$ cấu hình. Với $n = 7$, có $7! = 5040$ hoán vị.
- **Biểu diễn theo hệ cơ số giai thừa (Lehmer code / Giải mã thứ tự từ điển):** Trong $7!$ hoán vị đánh số thứ tự $k \in \{1, 2, \dots, 5040\}$ (quy ước đánh số từ $1$, khớp với ví dụ $k = 2902 \to 5127463$ của đề bài), đặt $r = k - 1 \in \{0, 1, \dots, 5039\}$. Khi chọn phần tử tại vị trí thứ $i$ ($i = 1, 2, \dots, 7$), mỗi lựa chọn phần tử đứng trước ứng với đúng $(7 - i)!$ hoán vị ở phần đuôi.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm hoán vị thứ $k = \overline{abcd}$ ($101 \le k \le 1231$) theo thứ tự từ điển mà không cần liệt kê toàn bộ danh sách.
- **Hướng tư duy:**
  1. Đổi chỉ số 1-based sang 0-based: $r = k - 1$.
  2. Khởi tạo danh sách các phần tử còn lại $S = [1, 2, 3, 4, 5, 6, 7]$ (sắp tăng dần).
  3. Tại bước $i$ từ $1$ đến $7$: tính thương $q_i = \lfloor r / (7 - i)! \rfloor$ và số dư mới $r \leftarrow r \bmod (7 - i)!$. Chọn phần tử ở chỉ số $q_i$ (đánh số từ $0$) trong $S$ làm chữ số thứ $i$, rồi xóa phần tử đó khỏi $S$.
- **Lỗi dễ mất điểm:** Nhầm đánh số từ $0$ thay vì từ $1$ (không trừ $1$ khi chia giai thừa sẽ làm lệch đi 1 vị trí, không khớp ví dụ $2902 \to 5127463$); hoặc hiểu nhầm "7 số tự nhiên đầu tiên" là $\{0, 1, \dots, 6\}$ thay vì $\{1, 2, \dots, 7\}$ như ví dụ đề bài đã chỉ rõ.

#### 4. Lời giải chuẩn tự luận

Gọi $k = \overline{abcd}$ là số nguyên dương tạo bởi tháng sinh $\overline{ab} \in \{01, \dots, 12\}$ và ngày sinh $\overline{cd} \in \{01, \dots, 31\}$ (do đó $101 \le k \le 1231 \le 7! = 5040$).

Xét tập $7$ số tự nhiên đầu tiên theo quy ước của đề bài là $S_0 = \{1, 2, 3, 4, 5, 6, 7\}$. Tổng số hoán vị là $7! = 5040$, được đánh số thứ tự từ điển từ $1$ đến $5040$.

**Quy trình tổng quát tìm hoán vị thứ $k$ ($1 \le k \le 5040$):**
- Đặt $r_0 = k - 1$ và danh sách các chữ số chưa dùng (xếp tăng dần) là $L_0 = [1, 2, 3, 4, 5, 6, 7]$.
- Với $i = 1, 2, \dots, 7$:
  - Chia có dư $r_{i-1}$ cho $(7 - i)!$:

$$r_{i-1} = q_i \cdot (7 - i)! + r_i, \qquad 0 \le r_i < (7 - i)!.$$

  - Lấy phần tử đứng ở vị trí thứ $(q_i + 1)$ (tính từ $1$) trong danh sách $L_{i-1}$ làm chữ số thứ $i$ của hoán vị kết quả, rồi xóa chữ số đó khỏi $L_{i-1}$ để thu được $L_i$.

**Bảng chạy tay kiểm chứng ví dụ của đề bài ($k = 2902$, $r_0 = 2901$):**

| Bước $i$ | $(7 - i)!$ | $r_{i-1}$ | Thương $q_i = \lfloor r_{i-1} / (7-i)! \rfloor$ | Số dư $r_i$ | Danh sách $L_{i-1}$ | Phần tử chọn (vị trí $q_i + 1$) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $1$ | $6! = 720$ | $2901$ | $4$ | $21$ | $[1, 2, 3, 4, 5, 6, 7]$ | $5$ |
| $2$ | $5! = 120$ | $21$ | $0$ | $21$ | $[1, 2, 3, 4, 6, 7]$ | $1$ |
| $3$ | $4! = 24$ | $21$ | $0$ | $21$ | $[2, 3, 4, 6, 7]$ | $2$ |
| $4$ | $3! = 6$ | $21$ | $3$ | $3$ | $[3, 4, 6, 7]$ | $7$ |
| $5$ | $2! = 2$ | $3$ | $1$ | $1$ | $[3, 4, 6]$ | $4$ |
| $6$ | $1! = 1$ | $1$ | $1$ | $0$ | $[3, 6]$ | $6$ |
| $7$ | $0! = 1$ | $0$ | $0$ | $0$ | $[3]$ | $3$ |

Kết quả thu được đúng là **$5127463$**, hoàn toàn trùng khớp với ví dụ trong đề thi.

**Minh họa với ngày sinh mẫu $\overline{ab} = 01$, $\overline{cd} = 01$ ($k = 101$, $r_0 = 100$):**

| Bước $i$ | $(7 - i)!$ | $r_{i-1}$ | Thương $q_i$ | Số dư $r_i$ | Danh sách $L_{i-1}$ | Phần tử chọn (vị trí $q_i + 1$) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| $1$ | $720$ | $100$ | $0$ | $100$ | $[1, 2, 3, 4, 5, 6, 7]$ | $1$ |
| $2$ | $120$ | $100$ | $0$ | $100$ | $[2, 3, 4, 5, 6, 7]$ | $2$ |
| $3$ | $24$ | $100$ | $4$ | $4$ | $[3, 4, 5, 6, 7]$ | $7$ |
| $4$ | $6$ | $4$ | $0$ | $4$ | $[3, 4, 5, 6]$ | $3$ |
| $5$ | $2$ | $4$ | $2$ | $0$ | $[4, 5, 6]$ | $6$ |
| $6$ | $1$ | $0$ | $0$ | $0$ | $[4, 5]$ | $4$ |
| $7$ | $1$ | $0$ | $0$ | $0$ | $[5]$ | $5$ |

Với $k = 101$, hoán vị thu được là **$1273645$** (tương ứng làm Câu 1 Phần I, Câu 2 Phần II, Câu 7 Phần III, Câu 3 Phần IV, Câu 6 Phần V, Câu 4 Phần VI, Câu 5 Phần VII). Thí sinh thay trực tiếp $\overline{abcd}$ theo tháng ngày sinh của mình vào đúng bảng quy trình trên để xác định hoán vị tương ứng.

---

## Phần I — Lý Thuyết Độ Phức Tạp Tính Toán & Máy Turing

### Câu 1

#### 1. Đề bài
Mô tả khái niệm phân lớp **NP-Hard** và **NP-Easy**.

#### 2. Kiến thức sử dụng
- **Phân lớp độ phức tạp $\mathbf{NP}$, $\mathbf{NP}$-đầy đủ ($\mathbf{NP}$-Complete) và $\mathbf{NP}$-khó ($\mathbf{NP}$-Hard) (`05_Complexity.pdf`, trang 41–46, 50–52; Mục 60, 63).**
- **Phép dẫn thời gian đa thức ($\le_P$) và phép dẫn Turing thời gian đa thức ($\le_T^P$):** Quy dẫn nhiều-một thời gian đa thức (Karp reduction) cho bài toán quyết định và quy dẫn có oracle thời gian đa thức (Cook/Turing reduction) cho bài toán tổng quát.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết yêu cầu phân biệt hai phân lớp độ phức tạp cận trên/cận dưới đối với lớp $\mathbf{NP}$.
- **Hướng tư duy:** Trình bày rõ định nghĩa hình thức của $\mathbf{NP\text{-}Hard}$ (theo bài giảng `05_Complexity.pdf` và dạng tổng quát), nêu rõ điểm khác biệt cốt lõi là bài toán $\mathbf{NP\text{-}Hard}$ không nhất thiết thuộc $\mathbf{NP}$. Sau đó trình bày định nghĩa $\mathbf{NP\text{-}Easy}$ (quy dẫn Turing thời gian đa thức về một bài toán trong $\mathbf{NP}$) và mối quan hệ giữa chúng.
- **Lỗi dễ mất điểm:** Nhầm lẫn $\mathbf{NP\text{-}Hard}$ với $\mathbf{NP\text{-}Complete}$ (quên rằng $\mathbf{NP\text{-}Hard}$ không cần nằm trong $\mathbf{NP}$), hoặc nhầm $\mathbf{NP\text{-}Easy}$ là "nằm trong $\mathbf{P}$" (thực chất $\mathbf{NP\text{-}Easy}$ là "không khó hơn $\mathbf{NP}$", tức $\mathbf{FP}^{\mathbf{NP}}$).

#### 4. Lời giải chuẩn tự luận

1. **Phân lớp $\mathbf{NP\text{-}Hard}$ ($\mathbf{NP}$-khó):**
   - Theo bài giảng (`05_Complexity.pdf`), một bài toán (ngôn ngữ) $X$ được gọi là **$\mathbf{NP\text{-}Hard}$** nếu tồn tại một bài toán $\mathbf{NP}$-đầy đủ $Y$ sao cho $Y$ có thể đưa về $X$ trong thời gian đa thức ($Y \le_P X$, hoặc theo nghĩa tổng quát cho cả bài toán không phải quyết định là dùng phép dẫn Turing thời gian đa thức $Y \le_T^P X$).
   - Do tính bắc cầu của phép dẫn thời gian đa thức và mọi bài toán $A \in \mathbf{NP}$ đều dẫn được về $Y$, định nghĩa này tương đương với phát biểu chuẩn:

$$\forall A \in \mathbf{NP},\quad A \le_P X \quad (\text{hoặc } A \le_T^P X).$$

   - **Ý nghĩa & đặc trưng:** Lớp $\mathbf{NP\text{-}Hard}$ gồm các bài toán *có độ phức tạp không ít hơn bất kỳ bài toán nào trong $\mathbf{NP}$* ("ít nhất là khó ngang với các bài toán khó nhất trong $\mathbf{NP}$"). Đặc biệt, một bài toán $\mathbf{NP\text{-}Hard}$ **không bắt buộc phải thuộc lớp $\mathbf{NP}$**, thậm chí có thể là bài toán tối ưu hóa (ví dụ bài toán tìm hành trình TSP ngắn nhất) hoặc bài toán không giải được (như bài toán Dừng — Halting Problem). Nếu một bài toán $\mathbf{NP\text{-}Hard}$ giải được trong thời gian đa thức thì $\mathbf{P} = \mathbf{NP}$.

2. **Phân lớp $\mathbf{NP\text{-}Easy}$ ($\mathbf{NP}$-dễ):**
   - Một bài toán hàm/tìm kiếm/tối ưu hóa (hoặc bài toán quyết định) $X$ được gọi là **$\mathbf{NP\text{-}Easy}$** nếu tồn tại một bài toán $Y \in \mathbf{NP}$ sao cho $X$ có thể **quy dẫn Turing trong thời gian đa thức** về $Y$, ký hiệu $X \le_T^P Y$.
   - Nói cách khác, nếu giả sử có một thuật toán hộp đen (oracle) giải được bài toán quyết định $Y \in \mathbf{NP}$ trong thời gian hằng số $O(1)$ (hoặc trong thời gian đa thức), thì ta có thể thiết kế một thuật toán tất định giải bài toán $X$ trong thời gian đa thức (gồm đa thức lần gọi oracle cho $Y$ và xử lý bổ sung trong thời gian đa thức).
   - **Ý nghĩa & ví dụ:** Lớp $\mathbf{NP\text{-}Easy}$ mô tả các bài toán *"không khó hơn lớp $\mathbf{NP}$"* (tức nằm trong lớp hàm $\mathbf{FP}^{\mathbf{NP}}$). Nếu $\mathbf{P} = \mathbf{NP}$ thì mọi bài toán $\mathbf{NP\text{-}Easy}$ đều giải được trong thời gian đa thức.
     - *Ví dụ:* Bài toán tối ưu tìm độ dài hành trình ngắn nhất của Người bán hàng (TSP-Optimization) thuộc $\mathbf{NP\text{-}Easy}$, vì có thể tìm kiếm nhị phân trên giá trị chi phí kết hợp với đa thức lần gọi bài toán quyết định TSP-Decision $\in \mathbf{NP}$.
   - **Liên hệ:** Một bài toán vừa thuộc $\mathbf{NP\text{-}Hard}$ (theo quy dẫn Turing) vừa thuộc $\mathbf{NP\text{-}Easy}$ được gọi là **$\mathbf{NP\text{-}Equivalent}$**.

---

### Câu 2

#### 1. Đề bài
Mô tả khái niệm **phép dẫn với thời gian đa thức**, phân lớp **NP-Complete**, ý nghĩa của phân lớp **NP-Complete** đối với giả thuyết $P = NP$.

#### 2. Kiến thức sử dụng
- **Mục IV.3.6 — Polynomial Time Reducibility & NP-Completeness (`05_Complexity.pdf`, trang 50–53; Mục 63–66):**
  - Định nghĩa 4.3.6.1 (hàm tính toán thời gian đa thức), Định nghĩa 4.3.6.2 (dẫn xuất thời gian đa thức $A \le_P B$).
  - Định nghĩa 4.3.6.4 ($\mathbf{NP}$-đầy đủ), Định lý 4.3.6.3, 4.3.6.4, 4.3.6.5, và Định lý Cook–Levin.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Trình bày bộ ba khái niệm liên hoàn: phép dẫn $\le_P \to$ định nghĩa $\mathbf{NP\text{-}Complete} \to$ hệ quả đối với bài toán $\mathbf{P} \stackrel{?}{=} \mathbf{NP}$.
- **Hướng tư duy:** Viết đúng định nghĩa hình thức bằng ký hiệu ngôn ngữ $A, B \subseteq \Sigma^*$ và hàm chuyển $f: \Sigma^* \to \Sigma^*$ như bài giảng `05_Complexity.pdf`, nêu đủ 2 điều kiện của $\mathbf{NP\text{-}Complete}$ và dùng Định lý 4.3.6.3 – 4.3.6.4 để chứng minh vai trò trung tâm của $\mathbf{NP\text{-}Complete}$.
- **Lỗi dễ mất điểm:** Quên điều kiện tương đương hai chiều $w \in A \iff f(w) \in B$ trong định nghĩa phép dẫn; hoặc quên điều kiện $B \in \mathbf{NP}$ khi định nghĩa $\mathbf{NP\text{-}Complete}$.

#### 4. Lời giải chuẩn tự luận

1. **Khái niệm phép dẫn với thời gian đa thức (`05_Complexity.pdf`, trang 50):**
   - **Hàm tính toán thời gian đa thức:** Hàm $f: \Sigma^* \to \Sigma^*$ được gọi là một *hàm tính toán thời gian đa thức* nếu tồn tại một máy Turing tất định dừng trong thời gian đa thức theo độ dài đầu vào $|w|$ và cho kết quả đầu ra là $f(w)$ với mọi $w \in \Sigma^*$.
   - **Phép dẫn với thời gian đa thức:** Ngôn ngữ (bài toán quyết định) $A$ được gọi là *dẫn xuất thời gian đa thức* (hay *quy dẫn trong thời gian đa thức*) về ngôn ngữ $B$, ký hiệu $A \le_P B$, nếu tồn tại hàm tính toán thời gian đa thức $f: \Sigma^* \to \Sigma^*$ sao cho với mọi $w \in \Sigma^*$:

$$w \in A \iff f(w) \in B.$$

   - Hàm $f$ được gọi là *phép dẫn với thời gian đa thức từ $A$ đến $B$*. Tính chất bảo toàn cơ bản (Định lý 4.3.6.3): Nếu $A \le_P B$ và $B \in \mathbf{P}$ thì $A \in \mathbf{P}$ (vì để kiểm tra $w \in A$, ta tính $f(w)$ trong thời gian đa thức rồi chạy thuật toán đa thức của $B$ trên $f(w)$).

2. **Khái niệm phân lớp $\mathbf{NP\text{-}Complete}$ ($\mathbf{NP}$-đầy đủ — `05_Complexity.pdf`, trang 43, 52):**
   - Một ngôn ngữ (bài toán quyết định) $B$ thuộc phân lớp **$\mathbf{NP\text{-}Complete}$** nếu nó thỏa mãn đồng thời $2$ điều kiện:
     1. $B \in \mathbf{NP}$ (có thể kiểm chứng lời giải/chứng chỉ trong thời gian đa thức);
     2. $\forall A \in \mathbf{NP},\; A \le_P B$ (tức mọi bài toán trong $\mathbf{NP}$ đều dẫn xuất được về $B$ trong thời gian đa thức; nói cách khác $B \in \mathbf{NP\text{-}Hard}$).
   - Các bài toán $\mathbf{NP\text{-}Complete}$ tiêu biểu: $SAT$, $3SAT$ (theo Định lý Cook–Levin), bài toán quyết định Người bán hàng (TSP), bài toán Clique, bài toán Tổng tập con (Subset Sum).

3. **Ý nghĩa của phân lớp $\mathbf{NP\text{-}Complete}$ đối với giả thuyết $\mathbf{P} = \mathbf{NP}$:**
   - Lớp $\mathbf{NP\text{-}Complete}$ tập hợp những bài toán **khó nhất trong $\mathbf{NP}$** và đóng vai trò "chìa khóa" quyết định bài toán thiên niên kỷ $\mathbf{P} \stackrel{?}{=} \mathbf{NP}$:
   - **Nếu tìm được thuật toán thời gian đa thức cho dù chỉ MỘT bài toán $\mathbf{NP\text{-}Complete}$** (tức tồn tại $B \in \mathbf{NP\text{-}Complete}$ mà $B \in \mathbf{P}$): Theo Định lý 4.3.6.4, vì mọi bài toán $A \in \mathbf{NP}$ đều có $A \le_P B$, nên theo Định lý 4.3.6.3 suy ra $A \in \mathbf{P}$ với mọi $A \in \mathbf{NP}$, tức là **$\mathbf{P} = \mathbf{NP}$** (toàn bộ các bài toán trong $\mathbf{NP}$ đều giải được trong thời gian đa thức).
   - **Nếu $\mathbf{P} \neq \mathbf{NP}$:** Thì **không có bất kỳ** bài toán $\mathbf{NP\text{-}Complete}$ nào nằm trong $\mathbf{P}$. Do đó, khi chứng minh được một bài toán mới là $\mathbf{NP\text{-}Complete}$ (bằng Định lý 4.3.6.5: chỉ ra $C \in \mathbf{NP}$ và chọn $B \in \mathbf{NP\text{-}Complete}$ sao cho $B \le_P C$), ta có cơ sở lý thuyết vững chắc để chuyển sang hướng thuật toán xấp xỉ, heuristic, hoặc nhánh cận thay vì cố tìm thuật toán chính xác chạy trong thời gian đa thức.

---

### Câu 3

#### 1. Đề bài
Mô tả khái niệm **bài toán tính toán** và **các dạng của bài toán tính toán (4 dạng)**.

#### 2. Kiến thức sử dụng
- **Khái niệm bài toán tính toán trong Khoa học máy tính & Lý thuyết độ phức tạp (`05_Complexity.pdf`, trang 34–45; `06_Optimizing.pdf`).**
- **Phân loại 4 dạng bài toán tính toán chuẩn:** Quyết định (Decision), Tìm kiếm (Search), Đếm (Counting), Tối ưu hóa (Optimization).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đề hỏi khái niệm tổng quát của bài toán tính toán (không chỉ bài toán quyết định) và liệt kê đúng 4 dạng cơ bản.
- **Hướng tư duy:** Định nghĩa bài toán tính toán như một ánh xạ/quan hệ từ tập đầu vào hợp lệ sang tập đầu ra thỏa mãn điều kiện bài toán; sau đó phân tích rõ đặc trưng đầu ra, ký hiệu lớp độ phức tạp liên quan và ví dụ minh họa cụ thể cho từng dạng trong 4 dạng.
- **Lỗi dễ mất điểm:** Chỉ kể 2 dạng (Quyết định và Tối ưu) mà thiếu dạng Tìm kiếm và dạng Đếm.

#### 4. Lời giải chuẩn tự luận

1. **Khái niệm bài toán tính toán (Computational Problem):**
   - Trong lý thuyết tính toán, một **bài toán tính toán** là một nhiệm vụ xử lý thông tin có thể phát biểu chặt chẽ bằng toán học và giải quyết (hoặc mô tả) bằng thuật toán/máy tính. Một bài toán tính toán được xác định bởi hai thành phần:
     - **Tập các thể hiện đầu vào (Instances):** Tập hợp $I \subseteq \Sigma^*$ các chuỗi dữ liệu đầu vào hợp lệ được mã hóa trên một bảng chữ cái $\Sigma$.
     - **Quan hệ đầu vào – đầu ra (Ràng buộc lời giải):** Với mỗi đầu vào $x \in I$, bài toán xác định một tập các *lời giải hợp lệ* $S(x)$ (hoặc một giá trị đầu ra cần tính $f(x)$) thỏa mãn các điều kiện cho trước.

2. **Bốn dạng của bài toán tính toán:**

   1. **Bài toán quyết định (Decision Problem):**
      - *Đặc điểm:* Với mỗi đầu vào $x \in I$, kết quả trả về chỉ mang giá trị logic **Có (`YES` / $1$)** hoặc **Không (`NO` / $0$)**. Về mặt hình thức, bài toán quyết định tương đương với việc nhận dạng một ngôn ngữ $L = \{x \in I \mid \text{đáp án của } x \text{ là YES}\} \subseteq \Sigma^*$.
      - *Ví dụ:* Bài toán $RELPRIME$ (kiểm tra $\gcd(x, y) = 1$ hay không); bài toán $SAT$ (kiểm tra biểu thức Boolean có thỏa đáng hay không); kiểm tra đồ thị $G$ có chu trình Hamilton hay không.

   2. **Bài toán tìm kiếm (Search Problem):**
      - *Đặc điểm:* Với mỗi đầu vào $x \in I$, thay vì chỉ trả lời Có/Không, thuật toán phải **tìm và chỉ ra một lời giải cụ thể** $y \in S(x)$ thỏa mãn điều kiện bài toán (hoặc thông báo vô nghiệm nếu $S(x) = \emptyset$).
      - *Ví dụ:* Cho công thức Boolean $\phi$, tìm một phép gán giá trị $0/1$ cụ thể cho các biến làm $\phi = 1$; cho đồ thị $G$, tìm một chu trình Hamilton cụ thể.

   3. **Bài toán đếm (Counting Problem):**
      - *Đặc điểm:* Với mỗi đầu vào $x \in I$, thuật toán phải **tính chính xác số lượng các lời giải hợp lệ**, tức tính giá trị $|S(x)|$. (Lớp tiêu biểu gắn với dạng này là $\#\mathbf{P}$).
      - *Ví dụ:* Bài toán $\#SAT$ (đếm có bao nhiêu phép gán biến làm công thức Boolean thỏa mãn); đếm số chu trình Hamilton hoặc số cây khung của một đồ thị $G$.

   4. **Bài toán tối ưu hóa (Optimization Problem):**
      - *Đặc điểm:* Với mỗi đầu vào $x \in I$, ngoài tập các phương án chấp nhận được $S(x)$ còn có một **hàm mục tiêu** $g: S(x) \to \mathbb{R}$. Thuật toán cần **tìm phương án $y^* \in S(x)$ đạt cực tiểu (hoặc cực đại)** của $g(y)$ (hoặc tìm giá trị tối ưu $g(y^*)$).
      - *Ví dụ:* Bài toán Người bán hàng (TSP — tìm chu trình qua $n$ điểm có tổng chi phí nhỏ nhất); bài toán Xếp ba lô (Knapsack — tìm tập đồ vật không vượt trọng lượng $W$ có tổng giá trị lớn nhất).

---

### Câu 4

#### 1. Đề bài
Mô tả khái niệm **máy Turing**, **định đề Church-Turing** và **ý nghĩa của định đề này**.

#### 2. Kiến thức sử dụng
- **Mô hình toán học của tính toán (Máy Turing tất định 7 thành phần).**
- **Định đề Church–Turing (Church–Turing Thesis) trong Lý thuyết tính toán & Độ phức tạp (`05_Complexity.pdf`, phần Máy Turing).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Trình bày chuẩn xác cấu trúc hình thức của máy Turing, phát biểu đúng bản chất của định đề Church–Turing (là một *định đề/giả thuyết nền tảng*, không phải định lý chứng minh được thuần túy toán học) và nêu rõ các ý nghĩa lý thuyết lẫn thực tiễn.
- **Hướng tư duy:**
  1. Mô tả cấu tạo vật lý trừu tượng (băng vô hạn, đầu đọc/ghi, bộ điều khiển hữu hạn trạng thái) + định nghĩa bộ $7$-tuple $M = (Q, \Sigma, \Gamma, \delta, q_0, q_{\text{accept}}, q_{\text{reject}})$ và cơ chế chuyển bước.
  2. Phát biểu định đề Church–Turing.
  3. Phân tích 3 ý nghĩa chính: chuẩn hóa khái niệm "thuật toán", chứng minh tính bất khả giải, và tính tương đương giữa các mô hình máy tính.
- **Lỗi dễ mất điểm:** Quên ký tự trống $\sqcup \in \Gamma \setminus \Sigma$ hoặc nhầm lẫn định đề Church–Turing là một "định lý đã được chứng minh".

#### 4. Lời giải chuẩn tự luận

1. **Khái niệm máy Turing (Turing Machine — tất định):**
   - Máy Turing (do Alan Turing đề xuất năm 1936) là mô hình toán học trừu tượng cơ bản nhất của một thiết bị tính toán tổng quát. Về mặt trực quan, máy gồm một **băng ghi vô hạn** chia thành các ô nhớ, một **đầu đọc/ghi** có thể đọc ký tự tại ô hiện tại, ghi đè ký tự mới và dịch chuyển sang trái ($L$) hoặc sang phải ($R$) từng ô một, cùng một **bộ điều khiển hữu hạn trạng thái**.
   - Về mặt hình thức, một máy Turing tất định được định nghĩa là một bộ $7$ thành phần:

$$M = (Q, \Sigma, \Gamma, \delta, q_0, q_{\text{accept}}, q_{\text{reject}})$$

   trong đó:
   - $Q$: tập hữu hạn, khác rỗng các trạng thái của bộ điều khiển;
   - $\Sigma$: bảng chữ cái đầu vào hữu hạn (không chứa ký tự trống $\sqcup$);
   - $\Gamma$: bảng chữ cái của băng ghi hữu hạn, thỏa mãn $\Sigma \subset \Gamma$ và $\sqcup \in \Gamma$ (ký tự trống);
   - $\delta: Q \times \Gamma \to Q \times \Gamma \times \{L, R\}$: hàm chuyển trạng thái (ánh xạ từ cặp *(trạng thái hiện tại, ký tự đang đọc)* sang bộ ba *(trạng thái kế tiếp, ký tự ghi đè, hướng dịch đầu đọc)*);
   - $q_0 \in Q$: trạng thái khởi đầu;
   - $q_{\text{accept}} \in Q$: trạng thái dừng chấp nhận;
   - $q_{\text{reject}} \in Q$ ($q_{\text{reject}} \neq q_{\text{accept}}$): trạng thái dừng từ chối.
   - *Hoạt động:* Ban đầu chuỗi đầu vào $w \in \Sigma^*$ nằm từ ô đầu bên trái của băng (các ô còn lại chứa $\sqcup$), đầu đọc ở ô đầu tiên, máy ở trạng thái $q_0$. Máy lặp lại các bước chuyển theo $\delta$ cho đến khi rơi vào $q_{\text{accept}}$ (chấp nhận $w$) hoặc $q_{\text{reject}}$ (từ chối $w$), hoặc chạy vô hạn không dừng.

2. **Định đề Church–Turing (Church–Turing Thesis):**
   - **Phát biểu:** *Mọi bài toán hoặc hàm số có thể giải quyết được bằng một quy trình thuật toán trực giác (hữu hiệu) bất kỳ đều có thể giải quyết được bởi một máy Turing.*
   - Nói cách khác, khái niệm trực giác về "thuật toán" tương đương với khái niệm hình thức "máy Turing luôn dừng trên mọi đầu vào". (Đây là một định đề nền tảng kết nối giữa trực giác và hình thức toán học, không phải một định lý có thể chứng minh thuần túy bên trong hệ tiên đề).

3. **Ý nghĩa của định đề Church–Turing:**
   - **Cung cấp định nghĩa toán học chặt chẽ cho khái niệm "thuật toán":** Trước năm 1936, "thuật toán" chỉ là khái niệm mô tả bằng ngôn ngữ tự nhiên; định đề này chuyển hóa thuật toán thành đối tượng toán học chính xác (máy Turing) để có thể phân tích khả năng giải được và độ phức tạp.
   - **Cơ sở để chứng minh tính bất khả giải (Undecidability):** Khi chứng minh được rằng *không tồn tại máy Turing nào* giải được một bài toán (ví dụ Bài toán Dừng — Halting Problem), theo định đề Church–Turing, ta kết luận chắc chắn rằng *không có bất kỳ thuật toán hay ngôn ngữ lập trình nào* có thể giải được bài toán đó.
   - **Tính phổ quát và độc lập mô hình:** Mọi mô hình tính toán hợp lý khác ($\lambda$-calculus của Church, hàm đệ quy bộ phận, máy RAM, các ngôn ngữ lập trình hiện đại như C, Java, Python) đều có năng lực tính toán tương đương với máy Turing (và theo phiên bản mở rộng, các mô hình tất định cổ điển mô phỏng lẫn nhau chỉ sai khác thời gian ở mức đa thức).

---

### Câu 5

#### 1. Đề bài
Mô tả khái niệm phân lớp **P**, phân lớp **NP**, và phân lớp **NP-Median**.

#### 2. Kiến thức sử dụng
- **Lớp bài toán $\mathbf{P}$ và lớp bài toán $\mathbf{NP}$ (`05_Complexity.pdf`, trang 35–46; Mục 57, 60).**
- **Cấu trúc các phân lớp bên trong $\mathbf{NP}$ và Định lý Ladner (phân lớp $\mathbf{NP\text{-}Median}$ / $\mathbf{NP\text{-}Intermediate}$).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Trình bày ba phân lớp $\mathbf{P}$, $\mathbf{NP}$ và lớp trung gian $\mathbf{NP\text{-}Median}$ (còn gọi là $\mathbf{NP\text{-}Intermediate}$ hoặc $\mathbf{NPI}$).
- **Hướng tư duy:** Nêu rõ định nghĩa $\mathbf{P}$ (giải quyết trong thời gian đa thức bởi máy Turing tất định), $\mathbf{NP}$ (kiểm chứng trong thời gian đa thức bởi máy tất định, hay giải quyết trong thời gian đa thức bởi máy Turing bất định), và $\mathbf{NP\text{-}Median} = \mathbf{NP} \setminus (\mathbf{P} \cup \mathbf{NP\text{-}Complete})$ gắn với Định lý Ladner.
- **Lỗi dễ mất điểm:** Nhầm $\mathbf{NP}$ là "Non-Polynomial" (không đa thức) — thực chất $\mathbf{NP}$ là viết tắt của **Nondeterministic Polynomial time** (thời gian đa thức bất định); hoặc mô tả thiếu điều kiện $\mathbf{P} \neq \mathbf{NP}$ khi nói về sự tồn tại của $\mathbf{NP\text{-}Median}$.

#### 4. Lời giải chuẩn tự luận

1. **Phân lớp $\mathbf{P}$ (Polynomial time):**
   - **Định nghĩa (`05_Complexity.pdf`, trang 36):** $\mathbf{P}$ là tập hợp các bài toán quyết định có thể **tìm ra lời giải trong thời gian đa thức** bởi một máy Turing tất định. Tức là tồn tại máy Turing tất định $M$ và đa thức $p(n)$ sao cho với mọi đầu vào $w$ độ dài $n = |w|$, máy $M$ dừng sau tối đa $O(p(n))$ bước và quyết định đúng $w \in L$.
   - **Vai trò:** $\mathbf{P}$ là lớp các bài toán được xem là có khả năng giải quyết hiệu quả trên máy tính. Ví dụ: $RELPRIME$ (kiểm tra $\gcd(x, y) = 1$ bằng thuật toán Euclid), tìm kiếm, sắp xếp, tìm đường đi ngắn nhất bằng Dijkstra/Floyd–Warshall.

2. **Phân lớp $\mathbf{NP}$ (Nondeterministic Polynomial time):**
   - **Định nghĩa (`05_Complexity.pdf`, trang 41):** $\mathbf{NP}$ là lớp các bài toán quyết định **có thời gian kiểm chứng đa thức**. Cụ thể, ngôn ngữ $L \in \mathbf{NP}$ nếu tồn tại một máy kiểm chứng tất định $V$ chạy trong thời gian đa thức theo $|w|$ và một đa thức $p(n)$ sao cho:

$$w \in L \iff \exists c \in \Sigma^* \text{ với } |c| \le p(|w|) \text{ sao cho } V(w, c) \text{ chấp nhận}.$$

   (Tức là nếu có sẵn một phương án/chứng chỉ $c$, ta có thể kiểm tra tính đúng đắn của $c$ trong thời gian đa thức).
   - **Định nghĩa tương đương:** $\mathbf{NP}$ là lớp các bài toán quyết định giải được trong thời gian đa thức bởi một **máy Turing đa định (bất định)**.
   - **Quan hệ:** $\mathbf{P} \subseteq \mathbf{NP}$ (vì mọi bài toán tự giải được trong thời gian đa thức thì đương nhiên kiểm chứng được trong thời gian đa thức bằng cách tự giải lại).

3. **Phân lớp $\mathbf{NP\text{-}Median}$ (còn gọi là $\mathbf{NP\text{-}Intermediate}$, ký hiệu $\mathbf{NPI}$):**
   - **Định nghĩa:** $\mathbf{NP\text{-}Median}$ là lớp các bài toán quyết định nằm trong $\mathbf{NP}$ nhưng **không thuộc $\mathbf{P}$** và đồng thời **không phải $\mathbf{NP\text{-}Complete}$**:

$$\mathbf{NP\text{-}Median} = \mathbf{NP} \setminus (\mathbf{P} \cup \mathbf{NP\text{-}Complete}).$$

   - **Tính tồn tại (Định lý Ladner, 1975):**
     - Nếu $\mathbf{P} \neq \mathbf{NP}$, thì phân lớp $\mathbf{NP\text{-}Median}$ là **khác rỗng** (thực tế chứa vô hạn bài toán có độ khó nằm thực sự ở khoảng giữa $\mathbf{P}$ và $\mathbf{NP\text{-}Complete}$).
     - Ngược lại, nếu $\mathbf{P} = \mathbf{NP}$ thì $\mathbf{NP\text{-}Median} = \emptyset$.
   - **Ứng viên tiêu biểu:** Dưới giả thuyết $\mathbf{P} \neq \mathbf{NP}$, một số bài toán được cho là thuộc $\mathbf{NP\text{-}Median}$ gồm: bài toán *Đẳng cấu đồ thị (Graph Isomorphism)*, bài toán *Phân tích thừa số nguyên tố (Integer Factorization — dạng quyết định)*, và bài toán *Logarit rời rạc (Discrete Logarithm)*.

---

### Câu 6

#### 1. Đề bài
Mô tả và nêu ý nghĩa của **giả thuyết độ phức tạp mũ**.

#### 2. Kiến thức sử dụng
- **Giả thuyết độ phức tạp mũ (Exponential Time Hypothesis — ETH) do Impagliazzo và Paturi đề xuất (2001).**
- **Bài toán $3SAT$ (`05_Complexity.pdf`, trang 49, 53) và khái niệm độ phức tạp dưới hàm mũ (sub-exponential time).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi về một giả thuyết độ phức tạp tinh tế hơn $\mathbf{P} \neq \mathbf{NP}$, tập trung vào cận dưới thời gian hàm mũ cho $3SAT$.
- **Hướng tư duy:**
  1. Phát biểu chính xác giả thuyết ETH theo số biến $n$ của công thức $3\text{-CNF}$ ($3SAT$ không giải được trong thời gian $2^{o(n)}$).
  2. Nêu mối liên hệ so sánh với giả thuyết $\mathbf{P} \neq \mathbf{NP}$ (ETH mạnh hơn $\mathbf{P} \neq \mathbf{NP}$).
  3. Trình bày các ý nghĩa thực chất trong lý thuyết thuật toán (cận dưới cho thuật toán chính xác, cận dưới cho thuật toán tham số hóa FPT, và fine-grained complexity).
- **Lỗi dễ mất điểm:** Phát biểu nhầm ETH là "$3SAT$ không có thuật toán thời gian đa thức" (đó chỉ là $\mathbf{P} \neq \mathbf{NP}$, yếu hơn nhiều so với ETH).

#### 4. Lời giải chuẩn tự luận

1. **Mô tả Giả thuyết độ phức tạp mũ (Exponential Time Hypothesis — ETH):**
   - Xét bài toán quyết định $3SAT$ (`05_Complexity.pdf`, trang 49): cho một công thức Boolean dạng hội chuẩn $3\text{-CNF}$ gồm $n$ biến và $m$ mệnh đề (mỗi mệnh đề là tuyển của tối đa $3$ literal), kiểm tra xem công thức có thỏa đáng hay không.
   - **Phát biểu ETH (Impagliazzo & Paturi, 2001):** *Không tồn tại thuật toán tất định nào giải được bài toán $3SAT$ trong thời gian dưới hàm mũ theo số biến $n$ (sub-exponential time)*, nghĩa là không có thuật toán nào chạy trong thời gian $2^{o(n)}$.
   - Phát biểu tương đương: Tồn tại hằng số $c > 0$ sao cho mọi thuật toán tất định giải $3SAT$ đều phải tốn thời gian $\Omega(2^{cn})$ trong trường hợp xấu nhất (không tồn tại thuật toán $O(2^{cn})$ với mọi $c > 0$ nhỏ tùy ý).
   - *(Mở rộng liên quan: Giả thuyết độ phức tạp mũ mạnh — SETH — khẳng định với mọi $\delta < 1$, tồn tại $k$ đủ lớn sao cho $k\text{-SAT}$ không giải được trong thời gian $O(2^{\delta n})$).*

2. **Ý nghĩa của giả thuyết độ phức tạp mũ:**
   - **Mạnh hơn giả thuyết $\mathbf{P} \neq \mathbf{NP}$:** Giả thuyết $\mathbf{P} \neq \mathbf{NP}$ chỉ khẳng định $3SAT$ không có thuật toán đa thức $n^{O(1)}$, nhưng không loại trừ các thuật toán thời gian dưới hàm mũ như $2^{O(\sqrt{n})}$ hay $n^{O(\log n)}$. ETH bác bỏ cả các thuật toán dưới hàm mũ $2^{o(n)}$ đối với $3SAT$, do đó ETH suy ra $\mathbf{P} \neq \mathbf{NP}$ (chiều ngược lại chưa biết).
   - **Thiết lập cận dưới chặt cho các thuật toán chính xác (Exact Exponential Algorithms):** Nhờ Bổ đề thưa hóa (Sparsification Lemma) và các phép quy dẫn bảo toàn kích thước (linear-size reductions), ETH cho phép chứng minh hàng loạt bài toán $\mathbf{NP}$-đầy đủ trên đồ thị (như *Vertex Cover*, *Independent Set*, *3-Coloring*, *Hamiltonian Cycle*) cũng không thể giải trong thời gian $2^{o(n)}$ hoặc $2^{o(n+m)}$.
   - **Cơ sở cho độ phức tạp tham số hóa (Parameterized Complexity) và Fine-Grained Complexity:** ETH giúp loại trừ khả năng tồn tại các thuật toán tham số hóa hiệu quả cho nhiều bài toán khó (chẳng hạn chứng minh bài toán $k\text{-Clique}$ không giải được trong thời gian $f(k) \cdot n^{o(k)}$ với mọi hàm khả tính $f$, hay nhiều bài toán đồ thị không có thuật toán FPT thời gian $2^{o(k)} n^{O(1)}$). Qua đó giúp định hướng thiết kế thuật toán biết rõ ranh giới tối ưu có thể đạt được.

---

### Câu 7

#### 1. Đề bài
Mô tả khái niệm **máy Turing đa định**.

#### 2. Kiến thức sử dụng
- **Mô hình máy Turing đa định / bất định (Nondeterministic Turing Machine — NTM) và cây tính toán.**
- **Liên hệ với định nghĩa lớp $\mathbf{NP}$ (`05_Complexity.pdf`, trang 40–41; Mục 60).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Hỏi khái niệm "máy Turing đa định" (thuật ngữ dịch từ *Nondeterministic Turing Machine* — còn gọi là *máy Turing bất định*).
- **Hướng tư duy:** So sánh trực tiếp với máy Turing tất định (Câu 4): chỉ rõ điểm khác biệt nằm ở hàm chuyển trạng thái $\delta$ trả về một *tập hợp* các bước chuyển hợp lệ, dẫn đến khái niệm cây tính toán, quy tắc chấp nhận/từ chối và thước đo thời gian chạy của NTM.
- **Lỗi dễ mất điểm:** Diễn giải sai điều kiện chấp nhận của máy đa định (chấp nhận nếu *tồn tại ít nhất một nhánh* tới $q_{\text{accept}}$, chứ không phải tất cả các nhánh).

#### 4. Lời giải chuẩn tự luận

1. **Định nghĩa hình thức:**
   - **Máy Turing đa định** (còn gọi là *máy Turing bất định* — Nondeterministic Turing Machine, viết tắt NTM) là một mô hình tính toán tổng quát hóa từ máy Turing tất định, cho phép tại mỗi bước tính toán có thể rẽ ra **nhiều hướng chuyển tiếp khác nhau**.
   - Về hình thức, máy Turing đa định là một bộ $7$ thành phần:

$$N = (Q, \Sigma, \Gamma, \delta, q_0, q_{\text{accept}}, q_{\text{reject}})$$

   trong đó các thành phần $Q, \Sigma, \Gamma, q_0, q_{\text{accept}}, q_{\text{reject}}$ có ý nghĩa giống như ở máy Turing tất định, riêng **hàm chuyển trạng thái $\delta$** được định nghĩa là:

$$\delta: Q \times \Gamma \to \mathcal{P}(Q \times \Gamma \times \{L, R\}),$$

   với $\mathcal{P}(S)$ là tập tất cả các tập con của $S$. Nghĩa là ứng với mỗi cặp $(q, a) \in Q \times \Gamma$, giá trị $\delta(q, a)$ là một **tập hợp** (có thể rỗng, $1$ phần tử, hoặc nhiều phần tử) các bộ ba $(q', b, D)$ chỉ trạng thái mới, ký tự ghi ra băng và hướng dịch chuyển đầu đọc ($L$ hoặc $R$).

2. **Cơ chế tính toán và điều kiện chấp nhận:**
   - Với mỗi chuỗi đầu vào $w \in \Sigma^*$, quá trình chạy của máy $N$ tạo thành một **cây tính toán (computation tree)**: mỗi nút là một cấu hình của máy (trạng thái, nội dung băng, vị trí đầu đọc) và mỗi nút có thể phân nhánh sang nhiều cấu hình kế tiếp theo tập $\delta(q, a)$.
   - **Điều kiện chấp nhận:** Máy $N$ **chấp nhận** $w$ nếu và chỉ nếu **tồn tại ít nhất một nhánh** trong cây tính toán dẫn từ cấu hình khởi đầu tới trạng thái $q_{\text{accept}}$.
   - **Điều kiện từ chối:** Máy $N$ **từ chối** $w$ nếu không có nhánh nào đi đến $q_{\text{accept}}$ (mọi nhánh đều dừng ở $q_{\text{reject}}$ hoặc không phân nhánh tiếp được ở trạng thái không chấp nhận).

3. **Thời gian chạy và vai trò lý thuyết:**
   - Một máy Turing đa định $N$ được gọi là *máy quyết định thời gian $t(n)$* nếu với mọi đầu vào $w$ độ dài $n$, mọi nhánh trên cây tính toán của $N(w)$ đều dừng sau tối đa $t(n)$ bước (chiều cao cây tính toán bị chặn bởi $t(n)$).
   - **Sức mạnh tính toán:** Về mặt *khả năng giải được (decidability)*, máy Turing đa định và máy Turing tất định có sức mạnh tương đương nhau (mọi NTM đều mô phỏng được bằng một DTM thông qua duyệt cây tính toán theo chiều rộng).
   - **Vai trò trong lý thuyết độ phức tạp:** Máy Turing đa định định nghĩa trực tiếp lớp $\mathbf{NP}$: $\mathbf{NP}$ chính là tập hợp các ngôn ngữ được quyết định bởi một máy Turing đa định trong thời gian đa thức.

---

## Phần II — Bài Toán Đếm

### Câu 1

#### 1. Đề bài
Sắp xếp ngẫu nhiên bộ bài tú lơ khơ $52$ lá, tìm xác suất để các quân cùng chất được xếp kề nhau.

#### 2. Kiến thức sử dụng
- **Xác suất cổ điển:** $P(A) = \dfrac{|A|}{|\Omega|}$ khi các kết quả đồng khả năng.
- **Hoán vị và Nguyên lý nhân (`02_Counting.pdf`, trang 10, 18; Mục 16, 19):** Số hoán vị của $n$ phần tử là $n!$; kỹ thuật gom nhóm ("buộc khối") các phần tử phải đứng kề nhau.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số hoán vị của $52$ phần tử phân biệt sao cho $4$ nhóm $13$ phần tử cùng chất tạo thành $4$ đoạn liên tiếp, rồi chia cho tổng số hoán vị $52!$.
- **Hướng tư duy:**
  1. Không gian mẫu $\Omega$ là tất cả các cách xếp hàng ngang $52$ lá bài: $|\Omega| = 52!$.
  2. Để các quân cùng chất kề nhau, $52$ lá bài phải chia thành $4$ khối liên tiếp ứng với $4$ chất (Cơ, Rô, Chuồn, Bích).
  3. Đếm theo $2$ giai đoạn: xếp thứ tự $4$ khối ($4!$ cách), sau đó xếp thứ tự $13$ lá bài bên trong mỗi khối ($(13!)^4$ cách).
- **Lỗi dễ mất điểm:** Quên nhân thêm $4!$ (thứ tự giữa $4$ chất với nhau) hoặc chỉ nhân $13!$ một lần thay vì $(13!)^4$.

#### 4. Lời giải chuẩn tự luận

- Bộ bài tú lơ khơ chuẩn gồm $52$ lá bài phân biệt, chia đều thành $4$ chất (Cơ, Rô, Chuồn, Bích), mỗi chất có $13$ lá.
- **Số phần tử của không gian mẫu $\Omega$:** Mỗi cách sắp xếp ngẫu nhiên $52$ lá bài theo một hàng ngang là một hoán vị của $52$ lá bài, nên:

$$|\Omega| = 52!.$$

- **Gọi $A$ là biến cố "các quân cùng chất được xếp kề nhau":**
  Để $A$ xảy ra, $13$ lá bài của mỗi chất phải đứng liên tiếp nhau thành $1$ khối. Ta thực hiện sắp xếp qua $2$ bước:
  1. Xếp thứ tự $4$ khối chất (Cơ, Rô, Chuồn, Bích) trên hàng ngang: có $4!$ cách.
  2. Với mỗi khối chất, xếp thứ tự $13$ lá bài bên trong khối đó: mỗi khối có $13!$ cách, áp dụng nguyên lý nhân cho $4$ khối độc lập thu được $(13!)^4$ cách.

  Theo nguyên lý nhân, số kết quả thuận lợi cho $A$ là:

$$|A| = 4! \cdot (13!)^4.$$

- **Xác suất cần tìm:**

$$P(A) = \frac{|A|}{|\Omega|} = \frac{4! \cdot (13!)^4}{52!} \approx 4{,}4739 \times 10^{-28}.$$

---

### Câu 2

#### 1. Đề bài
Có bao nhiêu cách sắp xếp $10$ người đàn ông, và $5$ người phụ nữ trên một bàn tròn sao cho xen kẽ cứ hai người đàn ông lại có một người phụ nữ?

#### 2. Kiến thức sử dụng
- **Hoán vị vòng quanh (`02_Counting.pdf`, trang 4, 15, 18; Mục 18–19):** Số hoán vị vòng quanh của $n$ phần tử phân biệt trên bàn tròn là $(n - 1)!$ (hai cách xếp thu được từ phép xoay tròn được coi là giống nhau).
- **Nguyên lý nhân (`02_Counting.pdf`, trang 10; Mục 16).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Xếp $10$ nam và $5$ nữ quanh bàn tròn theo chu kỳ lặp `Nam - Nam - Nữ` (vì $10 : 5 = 2$).
- **Hướng tư duy:**
  - Xếp $5$ người phụ nữ lên bàn tròn trước: có $(5 - 1)! = 4!$ cách (tạo thành một vòng tròn với $5$ khoảng trống giữa hai người phụ nữ kề nhau).
  - Sau khi đã cố định vòng tròn $5$ người phụ nữ, $5$ khoảng trống này (và $2$ chỗ trong mỗi khoảng) là hoàn toàn phân biệt theo chiều vòng tròn.
  - Xếp $10$ người đàn ông vào $10$ vị trí đó (mỗi khoảng đúng $2$ người đàn ông) có $10!$ cách.
- **Lỗi dễ mất điểm:** Xếp $5$ phụ nữ bằng $5!$ rồi xếp $10$ đàn ông bằng $10!$ mà quên chia cho số phép xoay bàn tròn, hoặc nhầm chia tiếp cho $5$ dù đã dùng $(5-1)!$.

#### 4. Lời giải chuẩn tự luận

Tổng cộng có $10 + 5 = 15$ người. Để trên bàn tròn cứ xen kẽ hai người đàn ông lại có một người phụ nữ, cấu hình vòng tròn bắt buộc có dạng $5$ nhóm lặp liên tiếp, mỗi nhóm gồm $1$ người phụ nữ và $2$ người đàn ông đứng liền nhau (vì $10 / 5 = 2$).

Ta tiến hành xếp chỗ qua $2$ bước:
1. **Xếp $5$ người phụ nữ lên bàn tròn:** Số hoán vị vòng quanh của $5$ người phụ nữ (không tính các phép quay vòng trùng nhau) là:

$$(5 - 1)! = 4! = 24 \text{ (cách)}.$$

2. **Xếp $10$ người đàn ông vào $5$ khoảng trống giữa $5$ người phụ nữ:**
   Sau khi $5$ người phụ nữ đã ngồi cố định trên bàn tròn, giữa họ hình thành $5$ khoảng trống phân biệt (xác định duy nhất bởi cặp hai phụ nữ kề nhau theo chiều kim đồng hồ). Để cứ hai người đàn ông lại có một người phụ nữ, mỗi khoảng trống phải xếp đúng $2$ người đàn ông, tạo thành $5 \times 2 = 10$ vị trí phân biệt trên vòng tròn.
   Số cách xếp $10$ người đàn ông vào $10$ vị trí phân biệt này là:

$$10! \text{ (cách)}.$$

Áp dụng nguyên lý nhân, tổng số cách sắp xếp thỏa mãn yêu cầu là:

$$4! \cdot 10! = 24 \times 3\,628\,800 = 87\,091\,200 \text{ (cách)}.$$

*(Kiểm chứng chéo: Nếu xếp $10$ người đàn ông trước lên bàn tròn có $9!$ cách, chọn $1$ trong $2$ cách lấy $5$ khe cách đều trong $10$ khe giữa các người đàn ông rồi xếp $5$ phụ nữ vào có $2 \cdot 5!$ cách; tổng số cách là $9! \cdot 2 \cdot 5! = 9! \cdot 240 = 24 \cdot 10! = 87\,091\,200$, trùng khớp hoàn toàn.)*

---

### Câu 3

#### 1. Đề bài
Huấn luyện viên có một danh sách gồm $15$ cầu thủ có thể chơi phòng ngự hoặc tấn công, trong đó có $5$ cầu thủ chỉ có thể chơi tấn công, và $8$ cầu thủ chỉ có thể chơi phòng thủ. Hỏi huấn luyện viên có bao nhiêu cách để chọn ra $10$ cầu thủ trong đó có $7$ cầu thủ có thể chơi phòng ngự?

#### 2. Kiến thức sử dụng
- **Phân hoạch tập hợp và Tổ hợp không lặp (`02_Counting.pdf`, trang 20, 30; Mục 20).**
- **Nguyên lý nhân (`02_Counting.pdf`, trang 10; Mục 16).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tổng $15$ cầu thủ gồm hai nhóm "chỉ tấn công" ($5$) và "chỉ phòng thủ" ($8$), phần còn lại $15 - 5 - 8 = 2$ cầu thủ có thể chơi *cả hai vai trò*.
- **Hướng tư duy:**
  - Phân tách tập $15$ cầu thủ thành hai tập rời nhau theo khả năng phòng ngự:
    - Tập những cầu thủ **có thể chơi phòng ngự** (gồm $8$ cầu thủ chỉ phòng thủ và $2$ cầu thủ chơi được cả hai vị trí): $8 + 2 = 10$ người.
    - Tập những cầu thủ **không thể chơi phòng ngự** (chỉ chơi tấn công): $5$ người.
  - Chọn $10$ cầu thủ sao cho có đúng $7$ cầu thủ có thể chơi phòng ngự (và $10 - 7 = 3$ cầu thủ không thể chơi phòng ngự).
- **Lỗi dễ mất điểm:** Quên cộng $2$ cầu thủ đa năng (chơi được cả phòng ngự và tấn công) vào nhóm "có thể chơi phòng ngự", dẫn đến tính nhầm là $\binom{8}{7}\binom{5}{3}$ (thiếu cầu thủ đa năng và tổng chỉ có 13 người!).

#### 4. Lời giải chuẩn tự luận

Trong danh sách $15$ cầu thủ, mỗi cầu thủ đều có thể chơi phòng ngự hoặc tấn công, trong đó:
- Có $5$ cầu thủ **chỉ** chơi tấn công (không chơi phòng ngự được).
- Có $8$ cầu thủ **chỉ** chơi phòng ngự (không chơi tấn công được).
- Số cầu thủ còn lại là $15 - 5 - 8 = 2$ cầu thủ có thể chơi **cả phòng ngự và tấn công**.

Do đó, xét theo khả năng chơi phòng ngự, tập $15$ cầu thủ được phân hoạch thành $2$ nhóm rời nhau:
- Nhóm $P$ (các cầu thủ **có thể chơi phòng ngự**, gồm $8$ người chỉ phòng ngự và $2$ người đa năng): $|P| = 8 + 2 = 10$ cầu thủ.
- Nhóm $T$ (các cầu thủ **không thể chơi phòng ngự**, chỉ chơi tấn công): $|T| = 5$ cầu thủ.

Để chọn ra $10$ cầu thủ trong đó có đúng $7$ cầu thủ có thể chơi phòng ngự (và $10 - 7 = 3$ cầu thủ còn lại thuộc nhóm chỉ tấn công $T$), ta thực hiện:
1. Chọn $7$ cầu thủ từ $10$ cầu thủ trong nhóm $P$: có $\binom{10}{7}$ cách.
2. Chọn $3$ cầu thủ từ $5$ cầu thủ trong nhóm $T$: có $\binom{5}{3}$ cách.

Áp dụng nguyên lý nhân, số cách chọn thỏa mãn là:

$$\binom{10}{7} \cdot \binom{5}{3} = \frac{10 \times 9 \times 8}{3 \times 2 \times 1} \times \frac{5 \times 4}{2 \times 1} = 120 \times 10 = 1200 \text{ (cách)}.$$

---

### Câu 4

#### 1. Đề bài
Phương trình nghiệm nguyên $x_1 + x_2 + x_3 + x_4 = 30$ có bao nhiêu nghiệm thoả mãn $x_1 \ge 2,\; x_2 > 0,\; x_3 \ge -5,\; x_4 \ge 8$?

#### 2. Kiến thức sử dụng
- **Tổ hợp lặp / Số nghiệm nguyên không âm của phương trình tuyến tính (`02_Counting.pdf`, trang 20, 23; Mục 20):** Số nghiệm nguyên không âm của phương trình $y_1 + y_2 + \dots + y_k = m$ là $\binom{m + k - 1}{k - 1} = \binom{m + k - 1}{m}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm nghiệm nguyên có chặn dưới không đồng nhất (bao gồm cả chặn âm $x_3 \ge -5$ và dấu bất đẳng thức ngặt $x_2 > 0$).
- **Hướng tư duy:** Vì các ẩn là số nguyên, đổi $x_2 > 0$ thành $x_2 \ge 1$; sau đó đặt ẩn phụ $y_i = x_i - c_i \ge 0$ để đưa về bài toán đếm nghiệm nguyên không âm chuẩn mực.
- **Lỗi dễ mất điểm:** Nhầm $x_2 > 0$ thành $x_2 \ge 0$, hoặc đổi nhầm dấu khi thế $x_3 = y_3 - 5$.

#### 4. Lời giải chuẩn tự luận

Vì $x_1, x_2, x_3, x_4 \in \mathbb{Z}$, điều kiện $x_2 > 0$ tương đương với $x_2 \ge 1$.

Đặt các ẩn phụ nguyên không âm:

$$\begin{cases}
y_1 = x_1 - 2 \ge 0 \\
y_2 = x_2 - 1 \ge 0 \\
y_3 = x_3 + 5 \ge 0 \\
y_4 = x_4 - 8 \ge 0
\end{cases}
\iff
\begin{cases}
x_1 = y_1 + 2 \\
x_2 = y_2 + 1 \\
x_3 = y_3 - 5 \\
x_4 = y_4 + 8
\end{cases}$$

Thay vào phương trình ban đầu:

$$(y_1 + 2) + (y_2 + 1) + (y_3 - 5) + (y_4 + 8) = 30 \iff y_1 + y_2 + y_3 + y_4 = 24,$$

với $y_1, y_2, y_3, y_4 \in \mathbb{Z}_{\ge 0}$.

Mỗi bộ nghiệm $(x_1, x_2, x_3, x_4)$ thỏa mãn điều kiện đề bài tương ứng $1$-$1$ (song ánh) với một bộ nghiệm nguyên không âm $(y_1, y_2, y_3, y_4)$ của phương trình trên. Áp dụng công thức tổ hợp lặp cho $k = 4$ ẩn và tổng $m = 24$, số nghiệm là:

$$\binom{24 + 4 - 1}{4 - 1} = \binom{27}{3} = \frac{27 \times 26 \times 25}{3 \times 2 \times 1} = 9 \times 13 \times 25 = 2925 \text{ (nghiệm)}.$$

---

### Câu 5

#### 1. Đề bài
Có bao nhiêu số tự nhiên lẻ có $7$ chữ số khác nhau sao cho chữ số $5$ và chữ số $6$ không đứng cạnh nhau?

#### 2. Kiến thức sử dụng
- **Nguyên lý phần bù, Nguyên lý cộng, Nguyên lý nhân và Chỉnh hợp không lặp (`02_Counting.pdf`, trang 8–14, 19; Mục 15–17, 19).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Số tự nhiên có $7$ chữ số khác nhau thỏa mãn đồng thời $3$ ràng buộc: chữ số đầu $a_1 \neq 0$, chữ số cuối $a_7 \in \{1, 3, 5, 7, 9\}$ (số lẻ), và $5, 6$ không đứng cạnh nhau.
- **Hướng tư duy:** Dùng phép đếm gián tiếp (phần bù):
  1. Đếm tổng số $N$ các số tự nhiên lẻ có $7$ chữ số khác nhau.
  2. Đếm số $M$ các số tự nhiên lẻ có $7$ chữ số khác nhau mà $5$ và $6$ **đứng cạnh nhau**. Khi đếm $M$, phải tách riêng trường hợp $a_7 = 5$ (khi đó $a_6$ bắt buộc là $6$ và chỉ có $1$ thứ tự) và $a_7 \in \{1, 3, 7, 9\}$ (khi đó cặp $\{5, 6\}$ nằm trong $6$ vị trí đầu và cần phân biệt trường hợp cặp này đứng ở hai vị trí đầu $(a_1, a_2)$ để tránh $a_1 = 0$).
  3. Kết quả là $N - M$.
- **Lỗi dễ mất điểm:** Quên trường hợp $a_7 = 5$ có ràng buộc riêng ($a_6 = 6$), hoặc tính sai số cách chọn $a_1 \neq 0$ khi cặp $(5, 6)$ đứng ở các vị trí giữa $(a_2, a_3), \dots, (a_5, a_6)$.

#### 4. Lời giải chuẩn tự luận

Gọi số tự nhiên cần lập có dạng $\overline{a_1 a_2 a_3 a_4 a_5 a_6 a_7}$, với $a_i \in \{0, 1, \dots, 9\}$ đôi một khác nhau, $a_1 \neq 0$ và $a_7 \in \{1, 3, 5, 7, 9\}$.

**Bước 1: Đếm tổng số $N$ các số tự nhiên lẻ có $7$ chữ số khác nhau:**
- Chọn $a_7 \in \{1, 3, 5, 7, 9\}$: có $5$ cách.
- Chọn $a_1 \in \{1, 2, \dots, 9\} \setminus \{a_7\}$: có $8$ cách.
- Chọn và sắp xếp $5$ chữ số còn lại $(a_2, a_3, a_4, a_5, a_6)$ từ $8$ chữ số còn lại: có $P(8, 5) = 8 \times 7 \times 6 \times 5 \times 4 = 6720$ cách.

Theo nguyên lý nhân:

$$N = 5 \times 8 \times 6720 = 268\,800 \text{ (số)}.$$

**Bước 2: Đếm số $M$ các số tự nhiên lẻ có $7$ chữ số khác nhau mà $5$ và $6$ đứng cạnh nhau:**
Ta phân hoạch thành $2$ trường hợp rời nhau theo giá trị của chữ số tận cùng $a_7$:

- **Trường hợp 1 ($a_7 = 5$):**
  Để $5$ và $6$ đứng cạnh nhau thì bắt buộc $a_6 = 6$.
  - Chọn $a_1 \in \{1, 2, \dots, 9\} \setminus \{5, 6\}$: có $7$ cách.
  - Chọn và xếp $4$ chữ số $(a_2, a_3, a_4, a_5)$ từ $7$ chữ số còn lại: có $P(7, 4) = 7 \times 6 \times 5 \times 4 = 840$ cách.
  - Số các số trong Trường hợp 1 là: $M_1 = 7 \times 840 = 5880$.

- **Trường hợp 2 ($a_7 \in \{1, 3, 7, 9\}$, có $4$ cách chọn $a_7$):**
  Khi đó cả $5$ và $6$ đều thuộc nhóm $6$ vị trí đầu $(a_1, a_2, a_3, a_4, a_5, a_6)$ và đứng liền kề nhau. Ta chia nhỏ theo vị trí của cặp $\{5, 6\}$:
  - *Nhánh 2a:* Cặp $\{5, 6\}$ chiếm hai vị trí đầu $(a_1, a_2)$:
    - Chọn $a_7 \in \{1, 3, 7, 9\}$: $4$ cách.
    - Sắp xếp $5$ và $6$ vào $(a_1, a_2)$: $2! = 2$ cách (khi đó $a_1 \in \{5, 6\} \neq 0$ luôn thỏa mãn).
    - Chọn và xếp $(a_3, a_4, a_5, a_6)$ từ $7$ chữ số còn lại: $P(7, 4) = 840$ cách.
    - Số lượng: $4 \times 2 \times 840 = 6720$.
  - *Nhánh 2b:* Cặp $\{5, 6\}$ chiếm một trong $4$ cặp vị trí $(a_2, a_3), (a_3, a_4), (a_4, a_5), (a_5, a_6)$:
    - Chọn $a_7 \in \{1, 3, 7, 9\}$: $4$ cách.
    - Chọn vị trí cặp kề nhau ($4$ cách) và xếp thứ tự $5, 6$ ($2!$ cách): $4 \times 2 = 8$ cách.
    - Chọn $a_1 \in \{1, \dots, 9\} \setminus \{a_7, 5, 6\}$ (tránh $0, a_7, 5, 6$): $6$ cách.
    - Chọn và xếp $3$ chữ số cho $3$ vị trí còn lại từ $10 - 4 = 6$ chữ số còn lại: $P(6, 3) = 6 \times 5 \times 4 = 120$ cách.
    - Số lượng: $4 \times 8 \times 6 \times 120 = 23\,040$.
  - Tổng số lượng trong Trường hợp 2 là: $M_2 = 6720 + 23\,040 = 29\,760$.

Vậy tổng số các số xấu là:

$$M = M_1 + M_2 = 5880 + 29\,760 = 35\,640 \text{ (số)}.$$

**Bước 3: Kết luận:**
Số tự nhiên lẻ có $7$ chữ số khác nhau sao cho $5$ và $6$ không đứng cạnh nhau là:

$$N - M = 268\,800 - 35\,640 = 233\,160 \text{ (số)}.$$

---

### Câu 6

#### 1. Đề bài
Có bao nhiêu cách chọn ra $3$ số tự nhiên từ các số $1$ đến $20$ sao cho không có hai số tự nhiên liên tiếp nhau được chọn?

#### 2. Kiến thức sử dụng
- **Phương pháp song ánh (biến đổi khoảng cách) và Tổ hợp không lặp (`02_Counting.pdf`, trang 20; Mục 20).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chọn $k = 3$ phần tử từ tập $\{1, 2, \dots, 20\}$ sao cho hiệu giữa hai phần tử bất kỳ $\ge 2$.
- **Hướng tư duy:** Sắp xếp $3$ số được chọn theo thứ tự tăng dần $1 \le x_1 < x_2 < x_3 \le 20$ với điều kiện $x_2 - x_1 \ge 2$ và $x_3 - x_2 \ge 2$. Dịch chuyển chỉ số $y_1 = x_1,\; y_2 = x_2 - 1,\; y_3 = x_3 - 2$ để đưa về bài toán chọn $3$ số phân biệt bất kỳ $1 \le y_1 < y_2 < y_3 \le 18$.
- **Lỗi dễ mất điểm:** Quên rằng phép chọn $3$ số *không kể thứ tự*, nên phải giả sử $x_1 < x_2 < x_3$ để thiết lập song ánh với tập con (không dùng chỉnh hợp).

#### 4. Lời giải chuẩn tự luận

Mỗi cách chọn ra $3$ số tự nhiên từ tập $\{1, 2, \dots, 20\}$ tương ứng duy nhất với một bộ ba sắp thứ tự tăng dần $(x_1, x_2, x_3)$ thỏa mãn $1 \le x_1 < x_2 < x_3 \le 20$.

Điều kiện "không có hai số tự nhiên liên tiếp nhau được chọn" tương đương với:

$$x_2 - x_1 \ge 2 \quad \text{và} \quad x_3 - x_2 \ge 2.$$

Xét phép biến đổi:

$$y_1 = x_1, \qquad y_2 = x_2 - 1, \qquad y_3 = x_3 - 2.$$

Ta kiểm tra tính song ánh:
- Nếu $1 \le x_1 < x_2 - 1$ và $x_2 < x_3 - 1$ với $x_3 \le 20$, thì:

$$1 \le y_1 < y_2 < y_3 \le 18.$$

- Ngược lại, với mọi bộ $1 \le y_1 < y_2 < y_3 \le 18$ (tức $y_2 - y_1 \ge 1$ và $y_3 - y_2 \ge 1$), đặt $x_1 = y_1,\; x_2 = y_2 + 1,\; x_3 = y_3 + 2$ thì $x_2 - x_1 = y_2 - y_1 + 1 \ge 2$, $x_3 - x_2 = y_3 - y_2 + 1 \ge 2$ và $1 \le x_1 < x_2 < x_3 \le 20$.

Do đó, số cách chọn thỏa mãn đề bài đúng bằng số tập con gồm $3$ phần tử của tập $\{1, 2, \dots, 18\}$:

$$\binom{18}{3} = \frac{18 \times 17 \times 16}{3 \times 2 \times 1} = 3 \times 17 \times 16 = 816 \text{ (cách)}.$$

---

### Câu 7

#### 1. Đề bài
Có bao nhiêu cách để xếp $20$ sinh viên vào $5$ hàng ghế, mỗi hàng $4$ ghế sao cho có hai sinh viên định trước không ngồi cùng hàng ghế?

#### 2. Kiến thức sử dụng
- **Nguyên lý nhân, Hoán vị, Chỉnh hợp và Nguyên lý phần bù (`02_Counting.pdf`, trang 10, 14, 18–19; Mục 16, 19).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** $20$ sinh viên ngồi vào $5 \times 4 = 20$ ghế phân biệt (vì các hàng ghế và vị trí ghế trên từng hàng là xác định), có ràng buộc cặp sinh viên $A, B$ định trước không ngồi cùng hàng.
- **Hướng tư duy:**
  - Cách 1 (Trực tiếp): Xếp $A$ trước vào $20$ ghế tùy ý ($20$ cách); $B$ không được ngồi vào $4$ ghế của hàng chứa $A$ nên còn $20 - 4 = 16$ ghế ($16$ cách); $18$ sinh viên còn lại xếp vào $18$ ghế còn lại ($18!$ cách).
  - Cách 2 (Phần bù): Tổng số cách xếp tùy ý là $20!$, trừ đi số cách xếp $A$ và $B$ ngồi cùng hàng ($5$ cách chọn hàng $\times P(4, 2)$ cách chọn $2$ ghế cho $A, B \times 18!$ cách xếp $18$ người còn lại).
- **Lỗi dễ mất điểm:** Quên nhân $2!$ thứ tự giữa $A$ và $B$ khi tính phần bù, hoặc trừ nhầm số ghế bị cấm của $B$.

#### 4. Lời giải chuẩn tự luận

Gọi hai sinh viên định trước là $A$ và $B$. Có tổng cộng $5 \times 4 = 20$ ghế ngồi phân biệt (phân biệt theo số hàng và số thứ tự ghế trong hàng).

**Cách 1 (Đếm trực tiếp theo nguyên lý nhân):**
1. Xếp chỗ cho sinh viên $A$: có thể chọn bất kỳ ghế nào trong $20$ ghế $\Rightarrow$ có $20$ cách.
2. Xếp chỗ cho sinh viên $B$: vì $B$ không được ngồi cùng hàng với $A$, phải loại bỏ toàn bộ $4$ ghế của hàng mà $A$ đã ngồi; do đó $B$ còn $20 - 4 = 16$ ghế để chọn $\Rightarrow$ có $16$ cách.
3. Xếp chỗ cho $18$ sinh viên còn lại vào $18$ ghế trống còn lại: có $18!$ cách.

Theo nguyên lý nhân, tổng số cách sắp xếp thỏa mãn là:

$$20 \times 16 \times 18! = 320 \cdot 18! \text{ (cách)}.$$

**Cách 2 (Kiểm chứng bằng nguyên lý phần bù):**
- Tổng số cách xếp $20$ sinh viên vào $20$ ghế tùy ý là $20!$.
- Số cách xếp mà $A$ và $B$ ngồi **cùng một hàng ghế**: chọn $1$ trong $5$ hàng ($5$ cách), chọn $2$ ghế có thứ tự trong $4$ ghế của hàng đó cho $A$ và $B$ ($P(4, 2) = 4 \times 3 = 12$ cách), và xếp $18$ sinh viên còn lại ($18!$ cách) $\Rightarrow 5 \times 12 \times 18! = 60 \cdot 18!$ cách.
- Vậy số cách thỏa mãn là $20! - 60 \cdot 18! = (20 \times 19 - 60) \cdot 18! = 320 \cdot 18!$ (cách).

---

## Phần III — Bài Toán Tồn Tại

### Câu 1

#### 1. Đề bài
Một kỳ thủ có $11$ tuần để chuẩn bị thi đấu cho giải cờ nên anh quyết định chơi ít nhất $1$ ván một ngày. Để tránh mệt mỏi, anh ta quyết định không chơi $12$ ván trong $7$ ngày liên tiếp. Chứng minh rằng tồn tại một dãy ngày kế tiếp nhau anh ta chơi đúng $21$ ván cờ.

#### 2. Kiến thức sử dụng
- **Nguyên lý chuồng chim bồ câu (Nguyên lý Dirichlet — `03_Existence.pdf`, Mục 36):** Nếu đặt $N$ đối tượng vào $M$ ngăn với $N > M$ thì tồn tại ít nhất một ngăn chứa ít nhất $2$ đối tượng.
- **Kỹ thuật dãy tổng cộng dồn (Prefix sums) tịnh tiến:** Xây dựng hai dãy số nguyên tăng ngặt $a_i$ và $a_i + k$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán chứng minh tồn tại một đoạn ngày liên tiếp có tổng số ván bằng hằng số $k = 21$.
- **Hướng tư duy:**
  1. Quy ước diễn giải chuẩn xác: "không chơi $12$ ván trong $7$ ngày liên tiếp" nghĩa là tổng số ván chơi trong $7$ ngày liên tiếp bất kỳ không đạt tới $12$, tức là $\le 11$ ván/tuần.
  2. Gọi $a_i$ là tổng số ván đã chơi từ ngày $1$ đến hết ngày $i$ ($1 \le i \le 77$). Do mỗi ngày chơi $\ge 1$ ván nên dãy $(a_i)$ tăng ngặt; do $11$ tuần không quá $11 \times 11 = 121$ ván nên $a_{77} \le 121$.
  3. Xét $154$ số gồm $a_1, \dots, a_{77}$ và $a_1 + 21, \dots, a_{77} + 21$, tất cả đều thuộc $\{1, 2, \dots, 142\}$. Áp dụng Dirichlet vì $154 > 142$.
- **Lỗi dễ mất điểm:** Không chứng minh hai phần tử bằng nhau bắt buộc phải gồm một số ở dãy $(a_i)$ và một số ở dãy $(a_j + 21)$ (dựa vào tính tăng ngặt của mỗi dãy).

#### 4. Lời giải chuẩn tự luận

Tổng thời gian chuẩn bị là $11 \text{ tuần} = 77 \text{ ngày}$. (Cụm từ *"không chơi $12$ ván trong $7$ ngày liên tiếp"* nghĩa là trong bất kỳ $7$ ngày liên tiếp nào, tổng số ván cờ đã chơi không vượt quá $11$ ván).

Gọi $a_i$ ($i = 1, 2, \dots, 77$) là tổng số ván cờ kỳ thủ đã chơi từ ngày thứ $1$ đến hết ngày thứ $i$.

- Vì mỗi ngày kỳ thủ chơi ít nhất $1$ ván nên dãy $(a_i)$ tăng ngặt:

$$1 \le a_1 < a_2 < \dots < a_{77}.$$

- Vì trong $7$ ngày liên tiếp bất kỳ (nói riêng trong mỗi tuần của $11$ tuần) anh ta chơi tối đa $11$ ván, tổng số ván trong $11$ tuần thỏa mãn:

$$a_{77} \le 11 \times 11 = 121.$$

Xét hai dãy số nguyên dương sau:

- Dãy thứ nhất: $a_1, a_2, \dots, a_{77}$;
- Dãy thứ hai: $a_1 + 21, a_2 + 21, \dots, a_{77} + 21$.

Tổng cộng ta có $77 + 77 = 154$ số nguyên dương. Giá trị lớn nhất trong $154$ số này là:

$$a_{77} + 21 \le 121 + 21 = 142.$$

Như vậy, $154$ số nguyên dương trên đều nằm trong tập $\{1, 2, \dots, 142\}$ gồm $142$ giá trị. Theo **Nguyên lý Dirichlet**, tồn tại ít nhất hai số trong $154$ số này bằng nhau.

- Vì $a_1 < a_2 < \dots < a_{77}$, hai số ở dãy thứ nhất không thể bằng nhau.
- Vì $a_1 + 21 < a_2 + 21 < \dots < a_{77} + 21$, hai số ở dãy thứ hai không thể bằng nhau.

Do đó, một số phải thuộc dãy thứ nhất và một số thuộc dãy thứ hai: tồn tại các chỉ số $i, j \in \{1, 2, \dots, 77\}$ sao cho:

$$a_i = a_j + 21 \implies a_i - a_j = 21.$$

Vì $a_i > a_j$ và dãy $(a_k)$ tăng ngặt, ta có $i > j$. Khi đó tổng số ván cờ kỳ thủ chơi trong dãy ngày liên tiếp từ ngày $(j + 1)$ đến ngày $i$ đúng bằng $a_i - a_j = 21$ ván. (Điều phải chứng minh).

---

### Câu 2

#### 1. Đề bài
Chứng minh rằng trong $101$ số tự nhiên bất kỳ chọn ra từ tập $\{1, 2, \dots, 200\}$ luôn tìm được hai số là bội của nhau.

#### 2. Kiến thức sử dụng
- **Nguyên lý chuồng chim bồ câu (Nguyên lý Dirichlet — `03_Existence.pdf`, Mục 36).**
- **Phân tích duy nhất dạng $x = 2^k \cdot m$ (với $m$ lẻ) của số nguyên dương.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chọn $n + 1 = 101$ số từ $\{1, 2, \dots, 2n\}$ ($2n = 200$), chứng minh tồn tại một số chia hết số kia.
- **Hướng tư duy:** Viết mỗi số $x$ dưới dạng $x = 2^k \cdot m$ với $k \ge 0$ và $m$ là ước lẻ lớn nhất của $x$. Vì $m \in \{1, 3, 5, \dots, 199\}$ chỉ có $100$ giá trị, mà ta có $101$ số được chọn, theo Dirichlet phải có $2$ số có cùng phần lẻ $m$, từ đó suy ra số lớn chia hết cho số bé.
- **Lỗi dễ mất điểm:** Quên chứng minh (hoặc nêu rõ) có đúng $100$ số lẻ trong $\{1, 2, \dots, 200\}$; hoặc quên biện luận trường hợp $k_1 \neq k_2$ do hai số được chọn phân biệt.

#### 4. Lời giải chuẩn tự luận

Mỗi số nguyên dương $x \in \{1, 2, \dots, 200\}$ đều biểu diễn được một cách duy nhất dưới dạng:

$$x = 2^k \cdot m,$$

trong đó $k \in \mathbb{Z}_{\ge 0}$ và $m$ là một số tự nhiên **lẻ** ($1 \le m \le 199$).

Trong tập $\{1, 2, \dots, 200\}$, tập các số tự nhiên lẻ là $L = \{1, 3, 5, \dots, 199\}$, có lực lượng:

$$|L| = \frac{199 - 1}{2} + 1 = 100.$$

Xem $101$ số tự nhiên phân biệt đã chọn (gọi tập này là $S$) là $101$ "thỏ", và $100$ giá trị phần lẻ $m \in L$ là $100$ "chuồng". Áp dụng **Nguyên lý Dirichlet** cho ánh xạ $f: S \to L$ gán mỗi số $x = 2^k m \in S$ với phần lẻ $m$ của nó: vì $|S| = 101 > 100 = |L|$, tồn tại ít nhất hai số phân biệt $x, y \in S$ có cùng phần lẻ $m$:

$$x = 2^{k_1} m, \qquad y = 2^{k_2} m \qquad (k_1, k_2 \ge 0).$$

Vì $x \neq y$ nên $k_1 \neq k_2$:
- Nếu $k_1 < k_2$ thì $y = 2^{k_2 - k_1} \cdot x$, với $2^{k_2 - k_1} \in \mathbb{Z}^+$, suy ra $y$ là bội của $x$.
- Nếu $k_2 < k_1$ thì $x = 2^{k_1 - k_2} \cdot y$, với $2^{k_1 - k_2} \in \mathbb{Z}^+$, suy ra $x$ là bội của $y$.

Vậy trong $101$ số đã chọn luôn tìm được hai số là bội của nhau. (Điều phải chứng minh).

---

### Câu 3

#### 1. Đề bài
Chứng minh rằng trong một dãy gồm $n^2 + 1$ số thực luôn có thể trích ra được một dãy con (không nhất thiết gồm các số liên tiếp nhau) gồm $n + 1$ số không giảm hoặc một dãy con $n + 1$ số không tăng.

#### 2. Kiến thức sử dụng
- **Định lý Erdős–Szekeres và Nguyên lý chuồng chim bồ câu (`03_Existence.pdf`, Mục 36–37).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đúng mẫu kinh điển $n^2 + 1$ phần tử trích ra dãy đơn điệu dài $n + 1$ (lưu ý ở đây là *không giảm / không tăng*, chấp nhận dấu bằng).
- **Hướng tư duy:** Gắn cho mỗi phần tử $a_i$ cặp $(u_i, v_i)$ gồm độ dài dãy con không giảm dài nhất bắt đầu tại $a_i$ và độ dài dãy con không tăng dài nhất bắt đầu tại $a_i$. Phản chứng: nếu mọi $u_i \le n$ và $v_i \le n$, chỉ có tối đa $n^2$ cặp khác nhau, nên tồn tại $i < j$ sao cho $(u_i, v_i) = (u_j, v_j)$. So sánh $a_i$ và $a_j$ để kéo dài một trong hai dãy từ $a_j$ lên thêm $1$, dẫn tới mâu thuẫn.
- **Lỗi dễ mất điểm:** Xử lý thiếu trường hợp $a_i = a_j$ (khi $a_i = a_j$ thì cả $a_i \le a_j$ và $a_i \ge a_j$ đều đúng, nên đều ghép được vào dãy không giảm hoặc dãy không tăng).

#### 4. Lời giải chuẩn tự luận

Gọi dãy số thực đã cho là $a_1, a_2, \dots, a_{n^2+1}$ (với $n \ge 1$; nếu $n = 0$ dãy có $1$ phần tử thỏa mãn hiển nhiên).

Với mỗi chỉ số $i \in \{1, 2, \dots, n^2 + 1\}$, ta xác định hai số nguyên dương:
- $u_i$: độ dài lớn nhất của một dãy con **không giảm** bắt đầu tại $a_i$ (tức $a_i \le a_{i_2} \le \dots \le a_{i_u}$ với $i < i_2 < \dots < i_u$);
- $v_i$: độ dài lớn nhất của một dãy con **không tăng** bắt đầu tại $a_i$ (tức $a_i \ge a_{j_2} \ge \dots \ge a_{j_v}$ với $i < j_2 < \dots < j_v$).

Giả sử phản chứng rằng không tồn tại dãy con không giảm nào có độ dài $n + 1$ và cũng không tồn tại dãy con không tăng nào có độ dài $n + 1$. Khi đó với mọi $i \in \{1, 2, \dots, n^2 + 1\}$, ta có:

$$1 \le u_i \le n \quad \text{và} \quad 1 \le v_i \le n.$$

Do đó, số cặp có thứ tự $(u_i, v_i)$ khác nhau có thể có tối đa là $n \times n = n^2$ cặp.

Vì có $n^2 + 1$ chỉ số $i$ nhưng chỉ có tối đa $n^2$ cặp $(u_i, v_i)$, theo **Nguyên lý Dirichlet**, tồn tại hai chỉ số $i < j$ sao cho:

$$(u_i, v_i) = (u_j, v_j), \quad \text{tức } u_i = u_j \text{ và } v_i = v_j.$$

Xét quan hệ thứ tự giữa $a_i$ và $a_j$:
- **Trường hợp 1 ($a_i \le a_j$):** Lấy một dãy con không giảm dài nhất bắt đầu tại $a_j$, giả sử là $(a_j, a_{p_2}, \dots, a_{p_{u_j}})$ có độ dài $u_j$. Vì $i < j$ và $a_i \le a_j$, ghép thêm $a_i$ vào đầu dãy này ta thu được dãy con không giảm $(a_i, a_j, a_{p_2}, \dots, a_{p_{u_j}})$ bắt đầu tại $a_i$ và có độ dài $u_j + 1$. Suy ra $u_i \ge u_j + 1 > u_j$, mâu thuẫn với $u_i = u_j$.
- **Trường hợp 2 ($a_i > a_j$):** Lấy một dãy con không tăng dài nhất bắt đầu tại $a_j$, giả sử là $(a_j, a_{q_2}, \dots, a_{q_{v_j}})$ có độ dài $v_j$. Vì $i < j$ và $a_i > a_j$ (nên $a_i \ge a_j$), ghép thêm $a_i$ vào đầu dãy này ta thu được dãy con không tăng $(a_i, a_j, a_{q_2}, \dots, a_{q_{v_j}})$ bắt đầu tại $a_i$ và có độ dài $v_j + 1$. Suy ra $v_i \ge v_j + 1 > v_j$, mâu thuẫn với $v_i = v_j$.

Cả hai trường hợp đều dẫn đến mâu thuẫn. Vậy điều giả sử phản chứng sai, suy ra luôn trích ra được một dãy con độ dài $n + 1$ không giảm hoặc không tăng. (Điều phải chứng minh).

---

### Câu 4

#### 1. Đề bài
Cho $10$ người có độ tuổi từ $1$ đến $60$, chứng minh rằng ta luôn có thể tìm được trong số này hai nhóm người (không giao nhau) sao cho tổng tuổi của mọi người trong hai nhóm là bằng nhau.

#### 2. Kiến thức sử dụng
- **Nguyên lý chuồng chim bồ câu (Nguyên lý Dirichlet — `03_Existence.pdf`, Mục 36).**
- **Số tập con của tập hữu hạn và phép loại bỏ phần giao chung.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm hai tập con rời nhau có cùng tổng phần tử trong tập $10$ số nguyên dương thuộc $[1, 60]$.
- **Hướng tư duy:**
  1. Đếm số tập con khác rỗng của tập $10$ người: $2^{10} - 1 = 1023$.
  2. Chặn trên tổng tuổi của một nhóm bất kỳ: tối đa $10 \times 60 = 600$ (với tổng tuổi $\in \{1, 2, \dots, 600\}$).
  3. Vì $1023 > 600$, theo Dirichlet có hai tập con phân biệt $A \neq B$ cùng tổng tuổi.
  4. Nếu $A \cap B \neq \emptyset$, bỏ phần giao $A \cap B$ ở cả hai tập để được $A' = A \setminus (A \cap B)$ và $B' = B \setminus (A \cap B)$ rời nhau, chứng minh cả $A', B'$ đều khác rỗng và có tổng tuổi bằng nhau.
- **Lỗi dễ mất điểm:** Quên bước bỏ phần giao $A \cap B$ (Dirichlet ban đầu chỉ cho hai tập $A \neq B$, có thể giao nhau!), hoặc quên kiểm tra $A' \neq \emptyset$ và $B' \neq \emptyset$ (dựa vào mọi tuổi $\ge 1$).

#### 4. Lời giải chuẩn tự luận

Gọi $X$ là tập hợp gồm $10$ người đã cho ($|X| = 10$). Với mỗi tập con $A \subseteq X$, ký hiệu $S(A)$ là tổng số tuổi của tất cả các người thuộc nhóm $A$.

- **Số lượng nhóm người (tập con khác rỗng):** Số tập con khác rỗng của $X$ là:

$$2^{10} - 1 = 1024 - 1 = 1023 \text{ (nhóm)}.$$

- **Miền giá trị của tổng tuổi $S(A)$:** Vì độ tuổi của mỗi người là số nguyên thuộc $[1, 60]$ và mỗi nhóm $A \neq \emptyset$ có từ $1$ đến $10$ người, nên:

$$1 \le S(A) \le 10 \times 60 = 600.$$

Như vậy chỉ có tối đa $600$ giá trị khả dĩ (từ $1$ đến $600$) cho tổng tuổi $S(A)$, trong khi có tới $1023$ nhóm người khác rỗng ($1023 > 600$).

Theo **Nguyên lý Dirichlet**, tồn tại ít nhất hai tập con khác rỗng và phân biệt $A \neq B$ ($A, B \subseteq X$) sao cho:

$$S(A) = S(B).$$

Đặt $C = A \cap B$, xét hai nhóm người mới:

$$A' = A \setminus C, \qquad B' = B \setminus C.$$

Ta kiểm tra các điều kiện cho $A'$ và $B'$:
1. **Không giao nhau:** Rõ ràng $A' \cap B' = (A \setminus C) \cap (B \setminus C) = \emptyset$.
2. **Đều khác rỗng:** Giả sử phản chứng $A' = \emptyset$, tức là $A \subseteq B$. Vì $A \neq B$ nên $B \setminus A \neq \emptyset$. Do tuổi của mọi người đều dương ($\ge 1$), ta có $S(B) = S(A) + S(B \setminus A) > S(A)$, mâu thuẫn với $S(A) = S(B)$. Do đó $A' \neq \emptyset$; hoàn toàn với $B' = \emptyset$ thì $B \subsetneq A \implies S(A) > S(B)$ (vô lý), nên $B' \neq \emptyset$.
3. **Tổng tuổi bằng nhau:**

$$S(A') = S(A) - S(C) = S(B) - S(C) = S(B').$$

Vậy $A'$ và $B'$ là hai nhóm người không giao nhau (đều khác rỗng) có tổng tuổi bằng nhau. (Điều phải chứng minh).

---

### Câu 5

#### 1. Đề bài
Cho $n$ điểm trên mặt phẳng được tô bởi hai màu xanh và đỏ sao cho trên đoạn thẳng nối $2$ điểm cùng màu bất kỳ luôn có một điểm khác màu. Chứng minh rằng $n$ điểm này thẳng hàng.

#### 2. Kiến thức sử dụng
- **Chứng minh bằng phản chứng và Nguyên lý cực hạn (Extremal Principle — `03_Existence.pdf`, Mục 32).**
- **Nguyên lý Dirichlet (`03_Existence.pdf`, Mục 36).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán hình học tổ hợp trên tập điểm hữu hạn với tính chất bất biến trên đoạn thẳng nối hai điểm cùng màu.
- **Hướng tư duy:**
  1. Nếu $n \le 2$ thì $n$ điểm hiển nhiên thẳng hàng. Xét $n \ge 3$.
  2. Giả sử phản chứng $n$ điểm không thẳng hàng $\Rightarrow$ tồn tại các tam giác không suy biến (3 đỉnh không thẳng hàng) lập từ $n$ điểm.
  3. Vì số tam giác hữu hạn, chọn $\triangle ABC$ có **diện tích dương nhỏ nhất**.
  4. Trong $3$ đỉnh $A, B, C$ tô bằng $2$ màu, theo Dirichlet có ít nhất $2$ đỉnh cùng màu (giả sử $A$ và $B$). Theo giả thiết, trên đoạn thẳng $AB$ có một điểm $D$ khác màu (nằm giữa $A$ và $B$, khác $A$ và $B$). Khi đó $\triangle ADC$ là tam giác không suy biến có $0 < S_{\triangle ADC} < S_{\triangle ABC}$, mâu thuẫn với tính nhỏ nhất!
- **Lỗi dễ mất điểm:** Quên xét trường hợp $n \le 2$, hoặc không giải thích vì sao $D$ nằm hẳn bên trong đoạn $AB$ ($D \neq A, D \neq B$) để đảm bảo $0 < S_{\triangle ADC} < S_{\triangle ABC}$.

#### 4. Lời giải chuẩn tự luận

- Nếu $n \le 2$ thì $n$ điểm luôn thẳng hàng. Xét $n \ge 3$ (các điểm phân biệt).
- Giả sử phản chứng rằng $n$ điểm đã cho không cùng nằm trên một đường thẳng. Khi đó tồn tại ít nhất một bộ ba điểm trong $n$ điểm tạo thành một tam giác không suy biến (có diện tích dương).
- Vì chỉ có hữu hạn ($\le \binom{n}{3}$) tam giác lập từ $n$ điểm, tồn tại một tam giác $\triangle ABC$ có **diện tích dương $S_{\triangle ABC}$ nhỏ nhất** trong tất cả các tam giác không suy biến tạo thành từ $n$ điểm đã cho.
- Xét $3$ đỉnh $A, B, C$ được tô bởi $2$ màu (xanh và đỏ). Theo **Nguyên lý Dirichlet**, tồn tại ít nhất $2$ đỉnh trong $3$ đỉnh $A, B, C$ được tô cùng một màu. Không mất tính tổng quát, giả sử $A$ và $B$ cùng màu.
- Theo giả thiết bài toán, trên đoạn thẳng nối $A$ và $B$ luôn tồn tại một điểm $D$ (thuộc tập $n$ điểm đã cho) được tô màu khác màu của $A$ và $B$. Vì $D$ khác màu với $A$ và $B$ nên $D \neq A$ và $D \neq B$, tức là $D$ nằm hẳn bên trong đoạn thẳng $AB$ ($0 < AD < AB$).
- Do $C$ không nằm trên đường thẳng $AB$ (vì $\triangle ABC$ có diện tích dương) và $D$ nằm trên đoạn $AB$, ba điểm $A, D, C$ không thẳng hàng, tạo thành tam giác $\triangle ADC$ không suy biến với cùng đường cao hạ từ $C$ xuống $AB$ nhưng cạnh đáy $AD < AB$:

$$0 < S_{\triangle ADC} = \frac{AD}{AB} \cdot S_{\triangle ABC} < S_{\triangle ABC}.$$

Điều này mâu thuẫn với giả thiết $\triangle ABC$ có diện tích dương nhỏ nhất!

Vậy giả sử phản chứng sai, suy ra cả $n$ điểm đã cho phải thẳng hàng. (Điều phải chứng minh).

---

### Câu 6

#### 1. Đề bài
Cho $n$ điểm trên mặt phẳng không đồng thời thẳng hàng. Chứng minh rằng luôn tồn tại $1$ đường đi qua đúng $2$ điểm.

#### 2. Kiến thức sử dụng
- **Định lý Sylvester–Gallai (Chứng minh của L. M. Kelly bằng Nguyên lý cực hạn & Chứng minh phản chứng — `03_Existence.pdf`, Mục 32).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phát biểu nguyên bản của Định lý Sylvester–Gallai.
- **Hướng tư duy:**
  1. Xét tập $\mathcal{F}$ gồm tất cả các cặp $(P, \ell)$ với $P$ thuộc tập $n$ điểm đã cho, $\ell$ là đường thẳng đi qua ít nhất $2$ điểm trong $n$ điểm, và $P \notin \ell$. Do $n$ điểm không thẳng hàng nên $\mathcal{F} \neq \emptyset$ và hữu hạn.
  2. Chọn cặp $(P_0, \ell_0) \in \mathcal{F}$ có khoảng cách $d(P_0, \ell_0)$ nhỏ nhất.
  3. Phản chứng $\ell_0$ chứa ít nhất $3$ điểm trong tập điểm. Hạ $P_0 H \perp \ell_0$: trên hai tia gốc $H$ của $\ell_0$, có một tia chứa ít nhất $2$ điểm $A, B$ với $0 \le HA < HB$.
  4. Xét đường thẳng $\ell' = P_0 B$ và điểm $A \notin \ell'$, chỉ ra $d(A, P_0 B) < d(P_0, \ell_0)$, mâu thuẫn!
- **Lỗi dễ mất điểm:** Xử lý thiếu trường hợp một điểm trùng với chân đường vuông góc $H$ (tức $HA = 0$), cần chỉ rõ khi $A \equiv H$ thì $d(A, P_0 B) < P_0 A = d(P_0, \ell_0)$ vẫn đúng.

#### 4. Lời giải chuẩn tự luận

Gọi $S$ là tập hợp $n$ điểm đã cho ($n \ge 3$ vì $n$ điểm không đồng thời thẳng hàng).

Xét tập hợp $\mathcal{F}$ gồm tất cả các cặp $(P, \ell)$ thỏa mãn:
- $P \in S$;
- $\ell$ là đường thẳng đi qua ít nhất $2$ điểm thuộc $S$;
- $P \notin \ell$.

Vì $S$ không đồng thời thẳng hàng, mọi đường thẳng qua $2$ điểm của $S$ đều bỏ sót ít nhất $1$ điểm của $S$, nên $\mathcal{F} \neq \emptyset$. Mặt khác, vì $S$ hữu hạn nên số cặp $(P, \ell) \in \mathcal{F}$ là hữu hạn. Do đó tồn tại một cặp $(P_0, \ell_0) \in \mathcal{F}$ sao cho **khoảng cách $d(P_0, \ell_0)$ từ $P_0$ đến $\ell_0$ là nhỏ nhất** (và $d(P_0, \ell_0) > 0$).

Gọi $H$ là hình chiếu vuông góc của $P_0$ lên đường thẳng $\ell_0$, khi đó $d(P_0, \ell_0) = P_0 H > 0$.

Ta chứng minh đường thẳng $\ell_0$ đi qua **đúng $2$ điểm** của $S$:

- Giả sử phản chứng $\ell_0$ đi qua ít nhất $3$ điểm của $S$.
- Điểm $H$ chia đường thẳng $\ell_0$ thành $2$ tia chung gốc $H$ (nếu có điểm thuộc $S$ trùng với $H$, ta xem điểm đó thuộc cả hai tia hoặc xét vị trí dọc theo $\ell_0$). Vì có ít nhất $3$ điểm của $S$ nằm trên $\ell_0$, tồn tại ít nhất $2$ điểm phân biệt $A, B \in S \cap \ell_0$ nằm cùng một phía đối với $H$ (tức nằm trên cùng một tia gốc $H$, cho phép một điểm trùng $H$). Không mất tính tổng quát, giả sử:

$$0 \le HA < HB.$$

- Xét đường thẳng $\ell' = P_0 B$ (đi qua $2$ điểm $P_0, B \in S$) và điểm $A \in S$. Vì $A \neq B$ và $P_0 \notin \ell_0$, điểm $A$ không nằm trên $\ell'$, nên $(A, \ell') \in \mathcal{F}$.
- Hạ $AK \perp P_0 B$ ($K \in P_0 B$), khi đó $d(A, \ell') = AK$. Xét tam giác vuông $\triangle P_0 H B$ (vuông tại $H$) và tam giác vuông $\triangle AKB$ (vuông tại $K$), hai tam giác có chung góc nhọn $\widehat{KBA} = \widehat{HBP_0}$, suy ra $\triangle AKB \sim \triangle P_0 H B$. Do đó:

$$\frac{AK}{P_0 H} = \frac{AB}{P_0 B}.$$

- Ta đánh giá tỉ số $\dfrac{AB}{P_0 B}$:
  - Vì $A$ nằm trên đoạn $HB$ (với $0 \le HA < HB$), ta có $AB = HB - HA \le HB$.
  - Trong tam giác vuông $\triangle P_0 H B$ vuông tại $H$ có $P_0 H > 0$, cạnh huyền lớn hơn cạnh góc vuông: $HB < P_0 B$.
  - Suy ra $AB \le HB < P_0 B$, hay $\dfrac{AB}{P_0 B} < 1$.

Từ đó ta thu được:

$$d(A, \ell') = AK = P_0 H \cdot \frac{AB}{P_0 B} < P_0 H = d(P_0, \ell_0).$$

Điều này mâu thuẫn với cách chọn $(P_0, \ell_0)$ có khoảng cách nhỏ nhất trong $\mathcal{F}$!

Vậy $\ell_0$ không thể chứa từ $3$ điểm trở lên của $S$, tức $\ell_0$ là đường thẳng đi qua **đúng $2$ điểm** của $S$. (Điều phải chứng minh).

---

### Câu 7

#### 1. Đề bài
Cho $n$ điểm xanh và $n$ điểm đỏ trên mặt phẳng sao cho không có $3$ điểm nào thẳng hàng. Chứng minh rằng ta có thể kẻ $n$ đoạn thẳng nối $n$ điểm xanh với $n$ điểm đỏ sao cho hai đầu mút của một đoạn thẳng bất kỳ là khác màu, mỗi điểm là một đầu mút của đúng một đoạn thẳng và hai đoạn thẳng bất kỳ không cắt nhau.

#### 2. Kiến thức sử dụng
- **Nguyên lý cực hạn (chọn cấu hình có tổng độ dài nhỏ nhất) và Chứng minh bằng phản chứng (`03_Existence.pdf`, Mục 32).**
- **Bất đẳng thức tam giác và tính chất hai đường chéo cắt nhau của tứ giác lồi.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ghép cặp $n$ điểm xanh – $n$ điểm đỏ bằng các đoạn thẳng không giao nhau.
- **Hướng tư duy:**
  1. Xét tất cả các phép ghép cặp $1$-$1$ giữa $n$ điểm xanh và $n$ điểm đỏ (có $n!$ cách ghép, hữu hạn).
  2. Chọn cách ghép $\mathcal{M}$ có **tổng độ dài $n$ đoạn thẳng là nhỏ nhất**.
  3. Phản chứng nếu có hai đoạn $X_i D_i$ và $X_j D_j$ cắt nhau tại $O$: vì không có $3$ điểm nào thẳng hàng, $O$ là điểm trong của cả hai đoạn, áp dụng bất đẳng thức tam giác cho thấy việc đổi sang cặp $X_i D_j$ và $X_j D_i$ làm tổng độ dài giảm ngặt, mâu thuẫn!
- **Lỗi dễ mất điểm:** Không sử dụng giả thiết "không có $3$ điểm nào thẳng hàng" (giả thiết này bảo đảm giao điểm $O$ nằm thực sự bên trong cả hai đoạn và $O, X_i, D_j$ không thẳng hàng nên dấu bất đẳng thức tam giác là dấu ngặt $<$).

#### 4. Lời giải chuẩn tự luận

Gọi tập $n$ điểm xanh là $\{X_1, X_2, \dots, X_n\}$ và tập $n$ điểm đỏ là $\{D_1, D_2, \dots, D_n\}$.

Mỗi cách nối $n$ điểm xanh với $n$ điểm đỏ sao cho hai đầu mút mỗi đoạn thẳng khác màu và mỗi điểm là đầu mút của đúng một đoạn thẳng tương ứng với một song ánh (cách ghép cặp hoàn hảo) từ tập điểm xanh sang tập điểm đỏ. Có tất cả $n!$ cách ghép cặp như vậy.

Vì $n!$ là hữu hạn, tồn tại ít nhất một cách ghép cặp $\mathcal{M} = \{X_1 D_{\pi(1)}, X_2 D_{\pi(2)}, \dots, X_n D_{\pi(n)}\}$ sao cho **tổng độ dài các đoạn thẳng**

$$L(\mathcal{M}) = \sum_{i=1}^{n} X_i D_{\pi(i)}$$

đạt giá trị **nhỏ nhất**.

Ta chứng minh rằng trong cách ghép cặp $\mathcal{M}$ này, hai đoạn thẳng bất kỳ không cắt nhau:

- Giả sử phản chứng tồn tại hai đoạn thẳng trong $\mathcal{M}$, giả sử là $X_i D_a$ và $X_j D_b$ ($i \neq j$, $a \neq b$), cắt nhau tại một điểm $O$.
- Vì trong $2n$ điểm không có $3$ điểm nào thẳng hàng, hai đoạn thẳng $X_i D_a$ và $X_j D_b$ không thể chung đầu mút và không thể nằm trên cùng một đường thẳng, nên $O$ nằm thực sự bên trong cả hai đoạn $X_i D_a$ và $X_j D_b$. Cụ thể:

$$X_i D_a = X_i O + O D_a \quad \text{và} \quad X_j D_b = X_j O + O D_b,$$

và hai bộ ba điểm $(X_i, O, D_b)$, $(X_j, O, D_a)$ đều không thẳng hàng.

- Ta xây dựng cách ghép cặp mới $\mathcal{M}'$ bằng cách thay thế hai đoạn $X_i D_a, X_j D_b$ bằng hai đoạn $X_i D_b, X_j D_a$ (vẫn nối điểm xanh với điểm đỏ và mỗi điểm vẫn là đầu mút của đúng một đoạn), giữ nguyên $n - 2$ đoạn thẳng còn lại.
- Áp dụng bất đẳng thức tam giác nghiêm ngặt cho $\triangle O X_i D_b$ và $\triangle O X_j D_a$:

$$X_i D_b < X_i O + O D_b, \qquad X_j D_a < X_j O + O D_a.$$

- Cộng vế với vế hai bất đẳng thức trên:

$$X_i D_b + X_j D_a < (X_i O + O D_a) + (X_j O + O D_b) = X_i D_a + X_j D_b.$$

- Do đó:

$$L(\mathcal{M}') = L(\mathcal{M}) - (X_i D_a + X_j D_b) + (X_i D_b + X_j D_a) < L(\mathcal{M}).$$

Điều này mâu thuẫn với giả thiết $\mathcal{M}$ có tổng độ dài nhỏ nhất!

Vậy trong $\mathcal{M}$ không có hai đoạn thẳng nào cắt nhau. Ta đã chỉ ra được cách kẻ $n$ đoạn thẳng thỏa mãn mọi yêu cầu của đề bài. (Điều phải chứng minh).

---

## Phần IV — Công Thức Truy Hồi & Hàm Sinh

### Câu 1

#### 1. Đề bài
Sơn bàn cờ $1 \times n$ bằng ba màu xanh, đỏ và trắng sao cho không có hai ô đỏ nào kề nhau. Tìm công thức truy hồi cho $h_n$ là số cách tô màu. Giải công thức truy hồi đó.

#### 2. Kiến thức sử dụng
- **Thiết lập công thức truy hồi bằng phân hoạch trạng thái cuối (`02_Counting.pdf`, trang 38–39; Mục 24).**
- **Giải công thức truy hồi tuyến tính thuần nhất hệ số hằng bậc $2$ (`02_Counting.pdf`, trang 48–49; Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tô dãy $n$ ô bằng $3$ màu tránh mẫu cấm `ĐĐ` $\to$ bài toán truy hồi bậc $2$.
- **Hướng tư duy:**
  1. Tính điều kiện đầu $h_1 = 3$, $h_2 = 8$ (và quy ước $h_0 = 1$ để tiện giải hệ phương trình hằng số).
  2. Xét ô thứ $n$ của bàn cờ $1 \times n$ ($n \ge 3$): nếu tô Xanh hoặc Trắng ($2$ cách) thì $n-1$ ô đầu tùy ý ($2 h_{n-1}$); nếu tô Đỏ ($1$ cách) thì ô thứ $n-1$ bắt buộc là Xanh hoặc Trắng ($2$ cách) và $n-2$ ô đầu tùy ý ($2 h_{n-2}$).
  3. Giải phương trình đặc trưng $r^2 - 2r - 2 = 0$, tìm $\alpha_1, \alpha_2$ từ $h_0 = 1, h_1 = 3$ (hoặc $h_1 = 3, h_2 = 8$).
- **Lỗi dễ mất điểm:** Quên nhân $2$ trước $h_{n-2}$ khi ô thứ $n$ là Đỏ (vì ô thứ $n-1$ có $2$ lựa chọn màu là Xanh hoặc Trắng, không phải $1$!).

#### 4. Lời giải chuẩn tự luận

**1. Tìm công thức truy hồi cho $h_n$:**
- Với $n = 1$: Có $3$ màu để tô ô duy nhất (Xanh, Đỏ, Trắng) $\Rightarrow h_1 = 3$.
- Với $n = 2$: Có $3^2 = 9$ cách tô tùy ý, trừ đi $1$ cách tô hai ô đỏ kề nhau (`ĐĐ`) $\Rightarrow h_2 = 8$.
- Với $n \ge 3$, xét ô cuối cùng (ô thứ $n$) của bàn cờ $1 \times n$ hợp lệ:
  - *Trường hợp 1:* Ô thứ $n$ được tô màu **Xanh** hoặc **Trắng** ($2$ cách chọn màu). Khi đó ô thứ $n - 1$ không bị ràng buộc gì bởi ô thứ $n$, nên $n - 1$ ô đầu có thể tô hợp lệ bằng bất kỳ cách nào trong $h_{n-1}$ cách. Số cách trong trường hợp này là $2h_{n-1}$.
  - *Trường hợp 2:* Ô thứ $n$ được tô màu **Đỏ** ($1$ cách chọn màu). Vì không có hai ô đỏ nào kề nhau, ô thứ $n - 1$ bắt buộc phải tô màu **Xanh** hoặc **Trắng** ($2$ cách chọn màu), và $n - 2$ ô đầu tiên có thể tô hợp lệ bất kỳ trong $h_{n-2}$ cách. Số cách trong trường hợp này là $2h_{n-2}$.

Áp dụng nguyên lý cộng, ta có công thức truy hồi:

$$h_n = 2h_{n-1} + 2h_{n-2} \quad (n \ge 3), \qquad h_1 = 3,\; h_2 = 8.$$

*(Nếu quy ước $h_0 = 1$ cho bàn cờ rỗng, ta thấy $h_2 = 2h_1 + 2h_0 = 2 \cdot 3 + 2 \cdot 1 = 8$ nên hệ thức đúng cho cả $n \ge 2$).*

**2. Giải công thức truy hồi:**
Phương trình đặc trưng của công thức truy hồi là:

$$r^2 - 2r - 2 = 0.$$

Giải phương trình bậc hai ($\Delta' = 1 + 2 = 3 > 0$), ta được hai nghiệm phân biệt:

$$r_1 = 1 + \sqrt{3}, \qquad r_2 = 1 - \sqrt{3}.$$

Do đó nghiệm tổng quát có dạng:

$$h_n = \alpha_1 (1 + \sqrt{3})^n + \alpha_2 (1 - \sqrt{3})^n \quad (n \ge 0).$$

Thay điều kiện đầu $h_0 = 1$ và $h_1 = 3$:

$$\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
\alpha_1 (1 + \sqrt{3}) + \alpha_2 (1 - \sqrt{3}) = 3
\end{cases}
\iff
\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
(\alpha_1 + \alpha_2) + \sqrt{3}(\alpha_1 - \alpha_2) = 3
\end{cases}
\iff
\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
\alpha_1 - \alpha_2 = \dfrac{2}{\sqrt{3}}
\end{cases}$$

Giải hệ trên thu được:

$$\alpha_1 = \frac{1}{2} + \frac{1}{\sqrt{3}} = \frac{3 + 2\sqrt{3}}{6}, \qquad \alpha_2 = \frac{1}{2} - \frac{1}{\sqrt{3}} = \frac{3 - 2\sqrt{3}}{6}.$$

Vậy công thức tường minh của $h_n$ là:

$$h_n = \frac{3 + 2\sqrt{3}}{6}(1 + \sqrt{3})^n + \frac{3 - 2\sqrt{3}}{6}(1 - \sqrt{3})^n \quad (n \ge 1).$$

*(Kiểm tra: $h_1 = 3$, $h_2 = 8$, $h_3 = 2(8) + 2(3) = 22$, khớp với công thức nghiệm trên).*

---

### Câu 2

#### 1. Đề bài
Gọi $h_n$ là số cách lấy ra $n$ quả gồm táo, cam, chuối và lê sao cho số táo là số chẵn, có không quá $2$ quả cam, không quá $1$ quả lê và số chuối là bội của $3$. Tìm hàm sinh cho dãy $h_n$ và tìm công thức tường minh cho $h_n$.

#### 2. Kiến thức sử dụng
- **Hàm sinh thường (Ordinary Generating Function — `02_Counting.pdf`, trang 54–74; Mục 27–28):** $G(x) = \sum_{n=0}^\infty h_n x^n$.
- **Khai triển chuỗi hình thức thường dùng (`02_Counting.pdf`, trang 65, 72):** $\dfrac{1}{1 - x^k} = \sum_{m=0}^\infty x^{km}$ và $\dfrac{1}{(1 - x)^2} = \sum_{n=0}^\infty (n + 1) x^n$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Lấy $n$ đồ vật không phân biệt thứ tự từ $4$ loại quả với các ràng buộc chẵn/lẻ/bội/chặn trên $\to$ dùng hàm sinh thường (OGF).
- **Hướng tư duy:**
  1. Viết nhân tử hàm sinh cho từng loại quả: Táo $\dfrac{1}{1 - x^2}$, Cam $1 + x + x^2 = \dfrac{1 - x^3}{1 - x}$, Lê $1 + x$, Chuối $\dfrac{1}{1 - x^3}$.
  2. Nhân $4$ nhân tử lại và rút gọn đại số tối đa.
  3. Khai triển chuỗi lũy thừa biểu thức rút gọn để đọc trực tiếp hệ số $h_n = [x^n] G(x)$.
- **Lỗi dễ mất điểm:** Dùng nhầm hàm sinh mũ (EGF) cho bài toán chọn tổ hợp lặp (không xếp thứ tự); hoặc quên rút gọn $(1 - x^3)$ và $(1 + x)$ dẫn tới khai triển phức tạp.

#### 4. Lời giải chuẩn tự luận

Vì chỉ quan tâm đến số lượng từng loại quả (không kể thứ tự lấy), $h_n$ là số nghiệm nguyên không âm của phương trình $a + c + l + b = n$ thỏa mãn: $a$ chẵn, $0 \le c \le 2$, $0 \le l \le 1$, và $b \equiv 0 \pmod{3}$. Do đó ta sử dụng **hàm sinh thường** $G(x) = \sum_{n=0}^{\infty} h_n x^n$.

Xây dựng hàm sinh thành phần cho từng loại quả:
- **Táo** (số lượng chẵn: $0, 2, 4, \dots$):

$$f_{\text{táo}}(x) = 1 + x^2 + x^4 + \dots = \frac{1}{1 - x^2}.$$

- **Cam** (không quá $2$ quả: $0, 1, 2$):

$$f_{\text{cam}}(x) = 1 + x + x^2 = \frac{1 - x^3}{1 - x}.$$

- **Lê** (không quá $1$ quả: $0, 1$):

$$f_{\text{lê}}(x) = 1 + x.$$

- **Chuối** (số lượng là bội của $3$: $0, 3, 6, \dots$):

$$f_{\text{chuối}}(x) = 1 + x^3 + x^6 + \dots = \frac{1}{1 - x^3}.$$

Hàm sinh của dãy $\{h_n\}_{n \ge 0}$ là tích của bốn hàm sinh thành phần trên:

$$G(x) = \frac{1}{1 - x^2} \cdot \frac{1 - x^3}{1 - x} \cdot (1 + x) \cdot \frac{1}{1 - x^3}.$$

Phân tích $1 - x^2 = (1 - x)(1 + x)$ rồi rút gọn các thừa số $(1 - x^3)$ và $(1 + x)$:

$$G(x) = \frac{1}{(1 - x)(1 + x)} \cdot \frac{1 - x^3}{1 - x} \cdot (1 + x) \cdot \frac{1}{1 - x^3} = \frac{1}{(1 - x)^2}.$$

Áp dụng khai triển chuỗi lũy thừa chuẩn (`02_Counting.pdf`, trang 65, 72):

$$G(x) = \frac{1}{(1 - x)^2} = \sum_{n=0}^{\infty} \binom{n + 2 - 1}{n} x^n = \sum_{n=0}^{\infty} (n + 1) x^n.$$

Đồng nhất hệ số của $x^n$ hai vế, ta thu được công thức tường minh:

$$h_n = n + 1 \quad \forall n \ge 0.$$

---

### Câu 3

#### 1. Đề bài
Gọi $h_n$ là chuỗi tam phân (chuỗi chỉ gồm các kí tự `"0"`, `"1"`, `"2"`) độ dài $n$ không chứa các chuỗi con `"00"`, `"11"`, `"01"`, `"10"`. Tìm công thức truy hồi cho $h_n$, giải công thức truy hồi đó.

#### 2. Kiến thức sử dụng
- **Thiết lập công thức truy hồi dựa trên phần tử cuối (`02_Counting.pdf`, trang 38–39; Mục 24).**
- **Giải công thức truy hồi tuyến tính thuần nhất hệ số hằng bậc $2$ (`02_Counting.pdf`, trang 48–49; Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chuỗi độ dài $n$ trên $\{0, 1, 2\}$ cấm cả $4$ cặp `00, 11, 01, 10` — nghĩa là mọi ký tự thuộc $\{0, 1\}$ không được phép đứng cạnh một ký tự thuộc $\{0, 1\}$.
- **Hướng tư duy:**
  1. Xác định giá trị đầu: $h_1 = 3$ (`0, 1, 2`), $h_2 = 5$ (`02, 12, 20, 21, 22`), và quy ước $h_0 = 1$.
  2. Xét ký tự cuối của chuỗi hợp lệ độ dài $n \ge 2$:
     - Nếu ký tự cuối là `2` ($1$ cách): $n-1$ ký tự đầu tùy ý $\Rightarrow h_{n-1}$.
     - Nếu ký tự cuối là `0` hoặc `1` ($2$ cách): ký tự ngay trước nó (thứ $n-1$) bắt buộc phải là `2`, và $n-2$ ký tự đầu tùy ý $\Rightarrow 2 h_{n-2}$.
  3. Giải phương trình đặc trưng $r^2 - r - 2 = 0$.
- **Lỗi dễ mất điểm:** Chỉ xét $1$ cách khi kết thúc bằng $\{0, 1\}$ mà quên nhân $2$ cho $2$ lựa chọn `0` hoặc `1`.

#### 4. Lời giải chuẩn tự luận

**1. Tìm công thức truy hồi cho $h_n$:**
- Với $n = 1$: Cả $3$ chuỗi `"0"`, `"1"`, `"2"` đều hợp lệ $\Rightarrow h_1 = 3$.
- Với $n = 2$: Có $3^2 = 9$ chuỗi tam phân độ dài $2$, loại bỏ $4$ chuỗi bị cấm `"00"`, `"11"`, `"01"`, `"10"` còn $5$ chuỗi (`"02"`, `"12"`, `"20"`, `"21"`, `"22"`) $\Rightarrow h_2 = 5$.
- Với $n \ge 3$, xét ký tự cuối cùng (vị trí thứ $n$) của một chuỗi hợp lệ độ dài $n$:
  - *Trường hợp 1:* Ký tự thứ $n$ là `"2"` ($1$ cách). Vì `"2"` không tạo cặp cấm nào với ký tự đứng trước, $n - 1$ ký tự đầu là một chuỗi hợp lệ độ dài $n - 1$ bất kỳ $\Rightarrow$ có $h_{n-1}$ chuỗi.
  - *Trường hợp 2:* Ký tự thứ $n$ là `"0"` hoặc `"1"` ($2$ cách). Vì các chuỗi `"00"`, `"11"`, `"01"`, `"10"` đều bị cấm, ký tự thứ $n - 1$ **bắt buộc** phải là `"2"` ($1$ cách), còn $n - 2$ ký tự đầu là một chuỗi hợp lệ độ dài $n - 2$ bất kỳ $\Rightarrow$ có $2h_{n-2}$ chuỗi.

Theo nguyên lý cộng, công thức truy hồi là:

$$h_n = h_{n-1} + 2h_{n-2} \quad (n \ge 3), \qquad h_1 = 3,\; h_2 = 5.$$

*(Quy ước $h_0 = 1$ cho chuỗi rỗng thì $h_2 = h_1 + 2h_0 = 3 + 2 = 5$, nên công thức đúng từ $n \ge 2$).*

**2. Giải công thức truy hồi:**
Phương trình đặc trưng:

$$r^2 - r - 2 = 0 \iff (r - 2)(r + 1) = 0 \iff r_1 = 2,\quad r_2 = -1.$$

Nghiệm tổng quát của công thức truy hồi có dạng:

$$h_n = \alpha_1 \cdot 2^n + \alpha_2 \cdot (-1)^n \quad (n \ge 0).$$

Thay điều kiện đầu $h_0 = 1$ và $h_1 = 3$:

$$\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
2\alpha_1 - \alpha_2 = 3
\end{cases}
\iff
\begin{cases}
3\alpha_1 = 4 \\
\alpha_2 = 1 - \alpha_1
\end{cases}
\iff
\begin{cases}
\alpha_1 = \dfrac{4}{3} \\
\alpha_2 = -\dfrac{1}{3}
\end{cases}$$

Vậy công thức tường minh cho $h_n$ là:

$$h_n = \frac{4 \cdot 2^n - (-1)^n}{3} = \frac{2^{n+2} - (-1)^n}{3} \quad (n \ge 1).$$

*(Kiểm tra: $n = 1 \Rightarrow \frac{8+1}{3} = 3$; $n = 2 \Rightarrow \frac{16-1}{3} = 5$; $n = 3 \Rightarrow \frac{32+1}{3} = 11 = h_2 + 2h_1$).*

---

### Câu 4

#### 1. Đề bài
Gọi $h_n$ là số cách phủ một bàn cờ $1 \times n$ bằng các kích thước $1 \times 1$ và $1 \times 2$ sao cho không có hình $1 \times 2$ nào đặt cạnh nhau. Tìm công thức truy hồi cho $h_n$.

#### 2. Kiến thức sử dụng
- **Mô hình hóa bài toán đếm bằng công thức truy hồi (`02_Counting.pdf`, trang 32–39; Mục 24).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Lát gạch bàn cờ $1 \times n$ bằng viên $1 \times 1$ và $1 \times 2$ nhưng không cho phép hai viên $1 \times 2$ đứng kề nhau.
- **Hướng tư duy:**
  1. Liệt kê các giá trị cơ sở: $h_0 = 1$, $h_1 = 1$, $h_2 = 2$, $h_3 = 3$.
  2. Xét phần phủ ở cuối bàn cờ $1 \times n$ ($n \ge 3$):
     - Nếu ô thứ $n$ phủ bởi $1$ viên $1 \times 1$: $n - 1$ ô đầu phủ hợp lệ tùy ý $\Rightarrow h_{n-1}$ cách.
     - Nếu hai ô cuối $(n - 1, n)$ phủ bởi $1$ viên $1 \times 2$: vì không được đặt hai viên $1 \times 2$ cạnh nhau, ngay trước nó (ô thứ $n - 2$) bắt buộc phải là $1$ viên $1 \times 1$, còn $n - 3$ ô đầu phủ hợp lệ tùy ý $\Rightarrow h_{n-3}$ cách.
- **Lỗi dễ mất điểm:** Lập nhầm thành $h_n = h_{n-1} + h_{n-2}$ (đó là khi cho phép hai viên $1 \times 2$ cạnh nhau) hoặc quên điều kiện đầu đủ $3$ giá trị cho truy hồi bậc $3$.

#### 4. Lời giải chuẩn tự luận

Ta xét các giá trị nhỏ của $n$:
- Với $n = 0$ (bàn cờ rỗng): quy ước $h_0 = 1$ (có $1$ cách phủ rỗng).
- Với $n = 1$: chỉ có $1$ cách phủ bằng một hình $1 \times 1$ $\Rightarrow h_1 = 1$.
- Với $n = 2$: có $2$ cách phủ là $[1 \times 1,\; 1 \times 1]$ và $[1 \times 2]$ $\Rightarrow h_2 = 2$.
- Với $n = 3$: có $3$ cách phủ là $[1, 1, 1]$, $[1, 2]$ và $[2, 1]$ $\Rightarrow h_3 = 3$.

Với $n \ge 3$, xét phần cuối cùng bên phải của bàn cờ $1 \times n$ trong một cách phủ hợp lệ:
- **Trường hợp 1:** Ô thứ $n$ được phủ bởi một hình kích thước $1 \times 1$. Khi đó điều kiện không có hai hình $1 \times 2$ cạnh nhau không bị ảnh hưởng tại vị trí cuối, nên $n - 1$ ô đầu tiên có thể phủ hợp lệ bằng bất kỳ cách nào trong $h_{n-1}$ cách.
- **Trường hợp 2:** Hai ô cuối cùng (ô $n - 1$ và ô $n$) được phủ bởi một hình kích thước $1 \times 2$. Vì không có hai hình $1 \times 2$ nào được đặt cạnh nhau, nên ô thứ $n - 2$ **bắt buộc** phải được phủ bởi một hình $1 \times 1$. Phần còn lại gồm $n - 3$ ô đầu tiên được phủ hợp lệ tùy ý, có $h_{n-3}$ cách.

Hai trường hợp này rời nhau và vét hết mọi cách phủ hợp lệ. Theo nguyên lý cộng, ta thu được công thức truy hồi bậc $3$:

$$h_n = h_{n-1} + h_{n-3} \quad (n \ge 3),$$

với các điều kiện đầu:

$$h_0 = 1,\qquad h_1 = 1,\qquad h_2 = 2$$

*(hoặc viết cho $n \ge 4$ với $h_1 = 1,\; h_2 = 2,\; h_3 = 3$).*

*(Kiểm tra thêm: $n = 4 \Rightarrow h_4 = h_3 + h_1 = 3 + 1 = 4$, tương ứng với $4$ cách $[1,1,1,1], [2,1,1], [1,2,1], [1,1,2]$, loại bỏ $[2,2]$; $n = 5 \Rightarrow h_5 = h_4 + h_2 = 4 + 2 = 6$).*

---

### Câu 5

#### 1. Đề bài
Gọi $h_n$ là chuỗi tam phân (chuỗi chỉ gồm các kí tự `"0"`, `"1"`, `"2"`) độ dài $n$ không chứa các chuỗi con `"00"`, `"11"`. Tìm công thức truy hồi cho $h_n$, giải công thức truy hồi đó.

#### 2. Kiến thức sử dụng
- **Thiết lập công thức truy hồi qua biến phụ trạng thái cuối (`02_Counting.pdf`, trang 38–39; Mục 24).**
- **Giải công thức truy hồi tuyến tính thuần nhất hệ số hằng bậc $2$ (`02_Counting.pdf`, trang 48–49; Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chuỗi tam phân chỉ cấm `"00"` và `"11"` (cho phép `"01"`, `"10"`, `"22"`).
- **Hướng tư duy:**
  1. Gọi $a_n, b_n, c_n$ lần lượt là số chuỗi hợp lệ độ dài $n$ kết thúc bằng `"0"`, `"1"`, `"2"` ($h_n = a_n + b_n + c_n$).
  2. Biểu diễn theo bước $n - 1$: $c_n = h_{n-1}$; $a_n = b_{n-1} + c_{n-1} = h_{n-1} - a_{n-1}$; $b_n = a_{n-1} + c_{n-1} = h_{n-1} - b_{n-1}$.
  3. Cộng vế với vế và dùng $a_{n-1} + b_{n-1} = h_{n-1} - c_{n-1} = h_{n-1} - h_{n-2}$ để khử biến phụ, thu được $h_n = 2h_{n-1} + h_{n-2}$.
  4. Giải phương trình đặc trưng $r^2 - 2r - 1 = 0$.
- **Lỗi dễ mất điểm:** Bỏ qua `"22"` là hợp lệ (cho rằng cũng cấm `"22"`), hoặc viết nhầm $h_n = 2h_{n-1} + 2h_{n-2}$ như bài Câu 1.

#### 4. Lời giải chuẩn tự luận

**1. Tìm công thức truy hồi cho $h_n$:**
- Với $n = 0$ (chuỗi rỗng): $h_0 = 1$.
- Với $n = 1$: $3$ chuỗi `"0"`, `"1"`, `"2"` đều hợp lệ $\Rightarrow h_1 = 3$.
- Với $n = 2$: trong $3^2 = 9$ chuỗi độ dài $2$, loại bỏ `"00"` và `"11"` $\Rightarrow h_2 = 7$.

Với $n \ge 1$, ký hiệu $a_n, b_n, c_n$ lần lượt là số chuỗi tam phân hợp lệ độ dài $n$ kết thúc bằng `"0"`, `"1"`, `"2"`. Khi đó:

$$h_n = a_n + b_n + c_n.$$

Xét với $n \ge 2$:
- Một chuỗi hợp lệ độ dài $n$ kết thúc bằng `"2"` có thể tạo thành bằng cách ghép `"2"` vào sau bất kỳ chuỗi hợp lệ độ dài $n - 1$ nào:

$$c_n = h_{n-1}.$$

- Một chuỗi hợp lệ độ dài $n$ kết thúc bằng `"0"` phải có ký tự thứ $n - 1$ là `"1"` hoặc `"2"` (không được là `"0"`):

$$a_n = b_{n-1} + c_{n-1} = h_{n-1} - a_{n-1}.$$

- Một chuỗi hợp lệ độ dài $n$ kết thúc bằng `"1"` phải có ký tự thứ $n - 1$ là `"0"` hoặc `"2"` (không được là `"1"`):

$$b_n = a_{n-1} + c_{n-1} = h_{n-1} - b_{n-1}.$$

Cộng ba phương trình trên theo vế:

$$h_n = a_n + b_n + c_n = (h_{n-1} - a_{n-1}) + (h_{n-1} - b_{n-1}) + h_{n-1} = 3h_{n-1} - (a_{n-1} + b_{n-1}).$$

Với $n \ge 3$ (và cả $n = 2$ vì $c_1 = 1 = h_0$), ta có $a_{n-1} + b_{n-1} = h_{n-1} - c_{n-1} = h_{n-1} - h_{n-2}$. Thay vào biểu thức trên:

$$h_n = 3h_{n-1} - (h_{n-1} - h_{n-2}) = 2h_{n-1} + h_{n-2} \quad (n \ge 2), \qquad h_0 = 1,\; h_1 = 3.$$

*(Kiểm chứng: $h_2 = 2 \cdot 3 + 1 = 7$; $h_3 = 2 \cdot 7 + 3 = 17$).*

**2. Giải công thức truy hồi:**
Phương trình đặc trưng là:

$$r^2 - 2r - 1 = 0.$$

Giải phương trình thu được hai nghiệm thực phân biệt:

$$r_1 = 1 + \sqrt{2}, \qquad r_2 = 1 - \sqrt{2}.$$

Nghiệm tổng quát có dạng:

$$h_n = \alpha_1 (1 + \sqrt{2})^n + \alpha_2 (1 - \sqrt{2})^n \quad (n \ge 0).$$

Thay điều kiện đầu $h_0 = 1$ và $h_1 = 3$:

$$\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
\alpha_1 (1 + \sqrt{2}) + \alpha_2 (1 - \sqrt{2}) = 3
\end{cases}
\iff
\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
(\alpha_1 + \alpha_2) + \sqrt{2}(\alpha_1 - \alpha_2) = 3
\end{cases}
\iff
\begin{cases}
\alpha_1 + \alpha_2 = 1 \\
\alpha_1 - \alpha_2 = \sqrt{2}
\end{cases}$$

Giải hệ trên được:

$$\alpha_1 = \frac{1 + \sqrt{2}}{2}, \qquad \alpha_2 = \frac{1 - \sqrt{2}}{2}.$$

Vậy công thức tường minh cho $h_n$ là:

$$h_n = \frac{1 + \sqrt{2}}{2}(1 + \sqrt{2})^n + \frac{1 - \sqrt{2}}{2}(1 - \sqrt{2})^n = \frac{(1 + \sqrt{2})^{n+1} + (1 - \sqrt{2})^{n+1}}{2} \quad (n \ge 0).$$

---

### Câu 6

#### 1. Đề bài
Gọi $h_n$ là số cách sơn bàn cờ $1 \times n$ bằng bốn màu xanh, đỏ, trắng và vàng sao cho số ô đỏ là số chẵn, số ô trắng là số lẻ. Xác định hàm sinh mũ cho dãy $h_n$ và tìm công thức tường minh cho $h_n$.

#### 2. Kiến thức sử dụng
- **Hàm sinh mũ (Exponential Generating Function — EGF):** $E(x) = \sum_{n=0}^{\infty} h_n \dfrac{x^n}{n!}$ dùng cho bài toán đếm hoán vị lặp (các vị trí $1, 2, \dots, n$ phân biệt) với điều kiện số lần xuất hiện của mỗi loại phần tử.
- **Các khai triển chuẩn của hàm mũ:**

  $$e^x = \sum_{k=0}^\infty \frac{x^k}{k!}, \qquad \frac{e^x + e^{-x}}{2} = \sum_{k=0}^\infty \frac{x^{2k}}{(2k)!}, \qquad \frac{e^x - e^{-x}}{2} = \sum_{k=0}^\infty \frac{x^{2k+1}}{(2k+1)!}.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đề bài hỏi trực tiếp "hàm sinh mũ" vì $n$ ô của bàn cờ $1 \times n$ có thứ tự phân biệt (tương đương xếp từ độ dài $n$ từ $4$ chữ cái).
- **Hướng tư duy:**
  1. Lập hàm sinh mũ thành phần cho $4$ màu: Xanh ($e^x$), Vàng ($e^x$), Đỏ ($\frac{e^x + e^{-x}}{2}$), Trắng ($\frac{e^x - e^{-x}}{2}$).
  2. Nhân $4$ hàm lại và rút gọn bằng hằng đẳng thức $(e^x + e^{-x})(e^x - e^{-x}) = e^{2x} - e^{-2x}$.
  3. Khai triển thành chuỗi $\sum a_n \frac{x^n}{n!}$ để đọc ra $h_0$ và $h_n$ ($n \ge 1$).
- **Lỗi dễ mất điểm:** Quên tách riêng trường hợp $n = 0$ ($h_0 = 0$ vì số ô trắng phải lẻ nên với $0$ ô không thể có số ô trắng lẻ, trong khi công thức $4^{n-1}$ chỉ đúng cho $n \ge 1$).

#### 4. Lời giải chuẩn tự luận

Do $n$ ô của bàn cờ $1 \times n$ được đánh số thứ tự phân biệt từ $1$ đến $n$, mỗi cách sơn bàn cờ tương ứng với một hoán vị lặp độ dài $n$ trên $4$ màu $\{\text{Xanh, Đỏ, Trắng, Vàng}\}$. Nếu gọi $n_X, n_Đ, n_T, n_V$ là số ô được sơn tương ứng với $n_X + n_Đ + n_T + n_V = n$, số cách xếp là hệ số đa thức $\dfrac{n!}{n_X!\, n_Đ!\, n_T!\, n_V!}$. Do đó ta sử dụng **hàm sinh mũ**:

$$E(x) = \sum_{n=0}^{\infty} h_n \frac{x^n}{n!}.$$

Hàm sinh mũ thành phần ứng với điều kiện của từng màu là:
- **Màu Xanh** (số ô tùy ý $\ge 0$): $E_{\text{Xanh}}(x) = \sum_{k=0}^{\infty} \dfrac{x^k}{k!} = e^x$.
- **Màu Vàng** (số ô tùy ý $\ge 0$): $E_{\text{Vàng}}(x) = \sum_{k=0}^{\infty} \dfrac{x^k}{k!} = e^x$.
- **Màu Đỏ** (số ô là số chẵn: $0, 2, 4, \dots$):

$$E_{\text{Đỏ}}(x) = 1 + \frac{x^2}{2!} + \frac{x^4}{4!} + \dots = \frac{e^x + e^{-x}}{2}.$$

- **Màu Trắng** (số ô là số lẻ: $1, 3, 5, \dots$):

$$E_{\text{Trắng}}(x) = x + \frac{x^3}{3!} + \frac{x^5}{5!} + \dots = \frac{e^x - e^{-x}}{2}.$$

Theo tính chất tích của hàm sinh mũ, ta có:

$$E(x) = e^x \cdot e^x \cdot \frac{e^x + e^{-x}}{2} \cdot \frac{e^x - e^{-x}}{2} = e^{2x} \cdot \frac{e^{2x} - e^{-2x}}{4} = \frac{e^{4x} - 1}{4}.$$

Vậy hàm sinh mũ của dãy $h_n$ là:

$$E(x) = \frac{e^{4x} - 1}{4}.$$

Khai triển $E(x)$ thành chuỗi lũy thừa theo $\dfrac{x^n}{n!}$:

$$E(x) = \frac{1}{4}\left( \sum_{n=0}^{\infty} \frac{(4x)^n}{n!} - 1 \right) = \frac{1}{4} \sum_{n=1}^{\infty} 4^n \frac{x^n}{n!} = \sum_{n=1}^{\infty} 4^{n-1} \frac{x^n}{n!}.$$

Đồng nhất hệ số của $\dfrac{x^n}{n!}$ ở hai vế, ta thu được công thức tường minh:

$$h_n = \begin{cases} 0 & \text{nếu } n = 0, \\ 4^{n-1} & \text{nếu } n \ge 1. \end{cases}$$

*(Kiểm tra: $n = 1 \Rightarrow h_1 = 4^0 = 1$ [chỉ có cách tô Trắng]; $n = 2 \Rightarrow h_2 = 4^1 = 4$ [gồm TX, XT, TV, VT]).*

---

### Câu 7

#### 1. Đề bài
Gọi $h_n$ là số cách sơn bàn cờ $1 \times n$ bằng bốn màu xanh, đỏ, trắng và vàng sao cho số ô đỏ và số ô trắng đều là số chẵn. Xác định hàm sinh mũ cho dãy $h_n$ và tìm công thức tường minh cho $h_n$.

#### 2. Kiến thức sử dụng
- **Hàm sinh mũ (EGF):** $E(x) = \sum_{n=0}^{\infty} h_n \dfrac{x^n}{n!}$.
- **Khai triển hàm mũ chẵn:** $\dfrac{e^x + e^{-x}}{2} = \sum_{k=0}^\infty \dfrac{x^{2k}}{(2k)!}$ và $e^{ax} = \sum_{n=0}^\infty a^n \dfrac{x^n}{n!}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tương ứng bài Câu 6 nhưng đổi ràng buộc của màu Trắng thành số chẵn.
- **Hướng tư duy:**
  1. Nhân $4$ hàm sinh mũ thành phần: $e^x \cdot e^x \cdot \left(\frac{e^x + e^{-x}}{2}\right)^2$.
  2. Khai triển bình phương $(e^x + e^{-x})^2 = e^{2x} + 2 + e^{-2x}$ rồi nhân vào $e^{2x}$ được $\dfrac{e^{4x} + 2e^{2x} + 1}{4}$.
  3. Đọc hệ số của $\dfrac{x^n}{n!}$ riêng cho $n = 0$ (có đóng góp của hằng số $1$) và $n \ge 1$.
- **Lỗi dễ mất điểm:** Quên hằng số $1$ trong $\dfrac{e^{4x} + 2e^{2x} + 1}{4}$ dẫn tới sai $h_0$ (tính ra $3/4$ thay vì $1$), hoặc viết $4^{n-1} + 2^{n-1}$ cho cả $n = 0$.

#### 4. Lời giải chuẩn tự luận

Gọi $E(x) = \sum_{n=0}^{\infty} h_n \dfrac{x^n}{n!}$ là hàm sinh mũ của dãy $\{h_n\}_{n \ge 0}$.

Hàm sinh mũ thành phần cho bốn màu với các ràng buộc đề cho là:
- **Màu Xanh** (tùy ý $\ge 0$): $E_{\text{Xanh}}(x) = e^x$.
- **Màu Vàng** (tùy ý $\ge 0$): $E_{\text{Vàng}}(x) = e^x$.
- **Màu Đỏ** (số chẵn): $E_{\text{Đỏ}}(x) = \dfrac{e^x + e^{-x}}{2}$.
- **Màu Trắng** (số chẵn): $E_{\text{Trắng}}(x) = \dfrac{e^x + e^{-x}}{2}$.

Nhân các hàm sinh mũ thành phần lại, ta thu được:

$$E(x) = e^x \cdot e^x \cdot \left(\frac{e^x + e^{-x}}{2}\right)^2 = e^{2x} \cdot \frac{e^{2x} + 2 + e^{-2x}}{4} = \frac{e^{4x} + 2e^{2x} + 1}{4}.$$

Vậy hàm sinh mũ của dãy $h_n$ là:

$$E(x) = \frac{e^{4x} + 2e^{2x} + 1}{4}.$$

Khai triển $E(x)$ thành chuỗi lũy thừa theo $\dfrac{x^n}{n!}$:

$$E(x) = \frac{1}{4}\left( \sum_{n=0}^{\infty} 4^n \frac{x^n}{n!} + 2\sum_{n=0}^{\infty} 2^n \frac{x^n}{n!} + 1 \right) = \frac{1 + 2 + 1}{4} + \sum_{n=1}^{\infty} \frac{4^n + 2 \cdot 2^n}{4} \frac{x^n}{n!}.$$

Rút gọn hệ số $\dfrac{4^n + 2 \cdot 2^n}{4} = 4^{n-1} + 2^{n-1}$ với $n \ge 1$, ta thu được công thức tường minh:

$$h_n = \begin{cases} 1 & \text{nếu } n = 0, \\ 4^{n-1} + 2^{n-1} & \text{nếu } n \ge 1. \end{cases}$$

*(Kiểm tra: $n = 1 \Rightarrow h_1 = 4^0 + 2^0 = 2$ [chỉ tô Xanh hoặc Vàng]; $n = 2 \Rightarrow h_2 = 4^1 + 2^1 = 6$ [gồm XX, XV, VX, VV, ĐĐ, TT]).*

---

## Phần V — Lý Thuyết Đồ Thị: Liên Thông, Đồ Thị Con Cảm Sinh, Hai Phía & Cạnh Cầu

### Câu 1

#### 1. Đề bài
Chứng minh rằng một đồ thị là liên thông khi và chỉ khi với mọi phân hoạch tập đỉnh của nó thành hai tập khác rỗng, luôn tồn tại một cạnh sao cho hai đầu mút thuộc về hai phần của phân hoạch.

#### 2. Kiến thức sử dụng
- **Định nghĩa đồ thị liên thông và thành phần liên thông (`07_GraphIntro.pdf`; Mục 86–87).**
- **Phân hoạch tập hợp (`01_Set_rel_map.pdf`; Mục 8) và chứng minh hai chiều (trực tiếp + phản đề).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Điều kiện cần và đủ của tính liên thông thông qua lát cắt (cut) của tập đỉnh.
- **Hướng tư duy:**
  - Nếu $|V| \le 1$, không tồn tại phân hoạch thành hai tập khác rỗng nên cả hai vế đều đúng. Xét $|V| \ge 2$:
  - *Chiều thuận ($\Rightarrow$):* Lấy $u \in A, v \in B$; do liên thông có đường đi từ $u$ đến $v$; xét đỉnh đầu tiên trên đường đi thuộc $B$ thì cạnh ngay trước nó nối một đỉnh thuộc $A$ với một đỉnh thuộc $B$.
  - *Chiều đảo ($\Leftarrow$):* Dùng phản đề: giả sử $G$ không liên thông $\Rightarrow$ lấy một thành phần liên thông $A \subsetneq V$ ($A \neq \emptyset$) và $B = V \setminus A \neq \emptyset$, khi đó không có cạnh nào nối $A$ và $B$.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $|V| = 1$ (đồ thị $1$ đỉnh liên thông theo định nghĩa, và mệnh đề với mọi phân hoạch thành 2 tập khác rỗng đúng một cách rỗng).

#### 4. Lời giải chuẩn tự luận

Gọi đồ thị đã cho là $G = (V, E)$. (Nếu $|V| = 1$, $G$ là đồ thị liên thông và không tồn tại phân hoạch nào của $V$ thành hai tập khác rỗng nên mệnh đề đúng hiển nhiên. Sau đây xét $|V| \ge 2$.)

- **Chiều thuận ($\Rightarrow$):** Giả sử $G$ là đồ thị liên thông và $V = A \sqcup B$ là một phân hoạch bất kỳ của $V$ thành hai tập khác rỗng ($A \neq \emptyset$, $B \neq \emptyset$, $A \cap B = \emptyset$, $A \cup B = V$).
  - Chọn một đỉnh $u \in A$ và một đỉnh $v \in B$.
  - Vì $G$ liên thông, tồn tại ít nhất một đường đi $P = (v_0, v_1, \dots, v_k)$ với $v_0 = u \in A$ và $v_k = v \in B$.
  - Do $v_k \in B$ và $v_0 \in A$ (nên $v_0 \notin B$), tập các chỉ số $\{i \in \{1, \dots, k\} \mid v_i \in B\}$ là khác rỗng. Gọi $m$ là chỉ số nhỏ nhất trong tập đó.
  - Khi đó $v_m \in B$ và $v_{m-1} \notin B$, suy ra $v_{m-1} \in A$.
  - Vậy cạnh $e = (v_{m-1}, v_m) \in E$ có hai đầu mút thuộc về hai phần $A$ và $B$ của phân hoạch.

- **Chiều đảo ($\Leftarrow$):** Chứng minh bằng phương pháp phản đề. Giả sử $G$ **không liên thông**.
  - Khi đó $G$ có ít nhất $2$ thành phần liên thông. Chọn $A$ là tập đỉnh của một thành phần liên thông của $G$, và đặt $B = V \setminus A$.
  - Vì mỗi thành phần liên thông khác rỗng và $G$ có từ $2$ thành phần liên thông trở lên, ta có $A \neq \emptyset$ và $B \neq \emptyset$; đồng thời $A \cap B = \emptyset$, $A \cup B = V$, nên $\{A, B\}$ là một phân hoạch của $V$ thành hai tập khác rỗng.
  - Theo định nghĩa thành phần liên thông, không thể tồn tại cạnh nào trong $G$ nối một đỉnh thuộc $A$ với một đỉnh thuộc $B$ (vì nếu có cạnh nối hai đỉnh đó thì chúng phải thuộc cùng một thành phần liên thông).
  - Do đó điều kiện *"với mọi phân hoạch thành hai tập khác rỗng đều có cạnh nối hai phần"* bị vi phạm.

Vậy nếu mọi phân hoạch của $V$ thành hai tập khác rỗng đều có cạnh nối hai phần thì $G$ phải liên thông. (Điều phải chứng minh).

---

### Câu 2

#### 1. Đề bài
Cho $G$ là đơn đồ thị không chứa đỉnh cô lập. Chứng minh rằng $G$ là đầy đủ khi và chỉ khi $G$ không chứa đồ thị con cảm sinh có đúng hai cạnh.

#### 2. Kiến thức sử dụng
- **Đồ thị đầy đủ $K_n$, đỉnh cô lập ($\deg(v) = 0$), và đồ thị con cảm sinh $G[S]$ (`07_GraphIntro.pdf`; Mục 81, 92).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đặc trưng của đồ thị đầy đủ $K_n$ thông qua việc cấm đồ thị con cảm sinh có đúng $2$ cạnh (cụ thể là đường đi $P_3$ và hai cạnh rời nhau $2K_2$).
- **Hướng tư duy:**
  - *Chiều thuận ($\Rightarrow$):* Nếu $G = K_n$ thì mọi đồ thị con cảm sinh $G[S]$ trên $k = |S|$ đỉnh là $K_k$, có số cạnh bằng $\binom{k}{2} = \frac{k(k-1)}{2} \in \{0, 1, 3, 6, 10, \dots\}$, không bao giờ bằng $2$.
  - *Chiều đảo ($\Leftarrow$):*
    1. Nếu có $3$ đỉnh phân biệt $x, y, z$ mà $xy, yz \in E$ thì bắt buộc $xz \in E$ (nếu không, $G[\{x, y, z\}]$ có đúng $2$ cạnh). Từ đó suy ra quan hệ "bằng nhau hoặc kề nhau" có tính bắc cầu, nên mỗi thành phần liên thông của $G$ là một đồ thị đầy đủ.
    2. Nếu $G$ có từ $2$ thành phần liên thông trở lên, vì $G$ không chứa đỉnh cô lập nên mỗi thành phần đều có ít nhất $1$ cạnh. Lấy $1$ cạnh từ thành phần thứ nhất và $1$ cạnh từ thành phần thứ hai, $4$ đầu mút của chúng tạo thành đồ thị con cảm sinh có đúng $2$ cạnh — mâu thuẫn! Vậy $G$ chỉ có $1$ thành phần liên thông và là đồ thị đầy đủ.
- **Lỗi dễ mất điểm:** Quên xét trường hợp đồ thị gồm nhiều thành phần liên thông rời nhau là các đồ thị đầy đủ (ví dụ $K_2 \sqcup K_2$ không chứa $P_3$ cảm sinh, nhưng chứa $2K_2$ cảm sinh có đúng $2$ cạnh — và giả thiết "không chứa đỉnh cô lập" dùng đúng tại bước này!).

#### 4. Lời giải chuẩn tự luận

- **Chiều thuận ($\Rightarrow$):** Giả sử $G = K_n$ là đơn đồ thị đầy đủ (vì không có đỉnh cô lập nên $n = 0$ hoặc $n \ge 2$).
  Xét một tập đỉnh con $S \subseteq V(G)$ bất kỳ với $k = |S|$. Do mọi cặp đỉnh phân biệt trong $K_n$ đều kề nhau, đồ thị con cảm sinh $G[S]$ chính là đồ thị đầy đủ $K_k$, nên số cạnh của $G[S]$ là:

$$|E(G[S])| = \binom{k}{2} = \frac{k(k - 1)}{2}.$$

  Phương trình $\dfrac{k(k - 1)}{2} = 2 \iff k(k - 1) = 4$ không có nghiệm nguyên $k \ge 0$ (với $k = 0, 1, 2, 3, 4, \dots$, giá trị $\binom{k}{2}$ lần lượt là $0, 0, 1, 3, 6, \dots$). Vậy $G$ không chứa đồ thị con cảm sinh nào có đúng hai cạnh.

- **Chiều đảo ($\Leftarrow$):** Giả sử $G$ không chứa đỉnh cô lập và không chứa đồ thị con cảm sinh nào có đúng hai cạnh. (Nếu $V = \emptyset$ thì $G = K_0$ hiển nhiên đúng; xét $|V| \ge 2$ vì không có đỉnh cô lập).
  1. **Bước 1 (Mỗi thành phần liên thông của $G$ là một đồ thị đầy đủ):**
     Xét bất kỳ hai đỉnh phân biệt $u, v$ nằm trong cùng một thành phần liên thông của $G$. Gọi $P = (w_0, w_1, \dots, w_t)$ là đường đi ngắn nhất nối $w_0 = u$ với $w_t = v$ ($t \ge 1$).
     Nếu $t \ge 2$, xét $3$ đỉnh đầu tiên $S = \{w_0, w_1, w_2\}$. Ta có $w_0 w_1 \in E$ và $w_1 w_2 \in E$; hơn nữa $w_0 w_2 \notin E$ (vì nếu có cạnh $w_0 w_2$ thì tồn tại đường đi từ $u$ đến $v$ ngắn hơn $P$). Khi đó đồ thị con cảm sinh $G[S]$ có đúng $2$ cạnh là $w_0 w_1$ và $w_1 w_2$, mâu thuẫn với giả thiết!
     Do đó $t = 1$, tức mọi cặp đỉnh phân biệt trong cùng thành phần liên thông đều kề nhau. Suy ra mỗi thành phần liên thông của $G$ là một đồ thị đầy đủ.
  2. **Bước 2 ($G$ chỉ có đúng một thành phần liên thông):**
     Giả sử phản chứng $G$ có từ $2$ thành phần liên thông trở lên, gọi hai thành phần khác nhau là $C_1$ và $C_2$.
     Vì $G$ không chứa đỉnh cô lập, mọi đỉnh đều có bậc $\ge 1$, nên cả $C_1$ và $C_2$ đều có ít nhất $2$ đỉnh (và ít nhất $1$ cạnh). Chọn một cạnh $u_1 v_1 \in E(C_1)$ và một cạnh $u_2 v_2 \in E(C_2)$.
     Xét tập $4$ đỉnh $S' = \{u_1, v_1, u_2, v_2\}$. Vì không có cạnh nào của $G$ nối giữa hai thành phần liên thông $C_1$ và $C_2$, đồ thị con cảm sinh $G[S']$ chỉ gồm đúng $2$ cạnh là $u_1 v_1$ và $u_2 v_2$, mâu thuẫn với giả thiết!

  Vậy $G$ chỉ có đúng một thành phần liên thông, và thành phần đó là đồ thị đầy đủ, nên $G$ là đồ thị đầy đủ. (Điều phải chứng minh).

---

### Câu 3

#### 1. Đề bài
Trong một lớp học có $9$ sinh viên, mỗi sinh viên gửi thư cho $3$ người bạn của mình. Hỏi có thể mỗi sinh viên đều nhận được thư từ $3$ người bạn mà mình đã gửi thư hay không?

#### 2. Kiến thức sử dụng
- **Mô hình hóa bài toán bằng đơn đồ thị vô hướng (`07_GraphIntro.pdf`; Mục 74).**
- **Định lý bắt tay (Handshaking Theorem) và Hệ quả số đỉnh bậc lẻ luôn là số chẵn (`07_GraphIntro.pdf`; Mục 78–79).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** $9$ đối tượng, mỗi đối tượng có bậc $3$ trong quan hệ đối xứng $\to$ kiểm tra tính chẵn lẻ của tổng bậc theo Định lý bắt tay ($9 \times 3 = 27$ là số lẻ).
- **Hướng tư duy:** Lập luận chặt chẽ tại sao quan hệ "nhận được thư từ đúng $3$ người mình đã gửi" biến đồ thị có hướng thành đồ thị vô hướng: mỗi sinh viên gửi cho đúng $3$ bạn và nhận từ chính $3$ bạn đó, nên nếu $A$ gửi cho $B$ thì $B$ cũng gửi cho $A$. Khi đó dựng đơn đồ thị vô hướng $9$ đỉnh đều bậc $3$ và suy ra mâu thuẫn bằng Định lý bắt tay.
- **Lỗi dễ mất điểm:** Chỉ ghi $9 \times 3 = 27$ mà không giải thích vì sao quan hệ gửi thư là đối xứng để lập được đồ thị vô hướng.

#### 4. Lời giải chuẩn tự luận

Giả sử điều đó **có thể** xảy ra.

Xét mỗi sinh viên là một đỉnh trong tập $V$ gồm $|V| = 9$ đỉnh. Với mỗi sinh viên $u \in V$:
- $u$ gửi thư cho đúng $3$ người bạn khác (không tự gửi cho chính mình);
- Theo giả sử, $u$ nhận được thư từ đúng $3$ người bạn mà $u$ đã gửi thư.

Do đó, nếu sinh viên $u$ gửi thư cho sinh viên $v$, thì $v$ phải nằm trong nhóm $3$ người mà $u$ nhận được thư từ đó, suy ra $v$ cũng gửi thư cho $u$. Vậy quan hệ *"gửi thư cho nhau"* là đối xứng trên $V$.

Ta biểu diễn quan hệ này bằng một đơn đồ thị vô hướng $G = (V, E)$, trong đó $(u, v) \in E$ khi và chỉ khi $u$ và $v$ gửi thư cho nhau.
Khi đó đồ thị $G$ có $|V| = 9$ đỉnh và mỗi đỉnh đều có bậc bằng $3$ ($\deg(v) = 3,\; \forall v \in V$).

Áp dụng **Định lý bắt tay** cho đồ thị vô hướng $G$:

$$\sum_{v \in V} \deg(v) = 2|E|.$$

Vế trái bằng $9 \times 3 = 27$ (là một số **lẻ**), trong khi vế phải $2|E|$ luôn là một số **chẵn** (mâu thuẫn!). (Hay nói theo hệ quả của Định lý bắt tay: số đỉnh bậc lẻ trong mọi đồ thị vô hướng phải là số chẵn, trong khi ở đây có $9$ đỉnh bậc lẻ).

**Kết luận:** **Không thể** xảy ra trường hợp mỗi sinh viên đều nhận được thư từ $3$ người bạn mà mình đã gửi thư.

---

### Câu 4

#### 1. Đề bài
Chứng minh rằng đồ thị $G$ là hai phía khi và chỉ khi mọi đồ thị con $H$ của $G$ đều chứa một tập độc lập chứa ít nhất một nửa số đỉnh của $V(H)$.

#### 2. Kiến thức sử dụng
- **Đồ thị hai phía và Đặc trưng đồ thị hai phía bằng chu trình độ dài lẻ (`07_GraphIntro.pdf` / `08-Graph.pdf`; Mục 94–95):** Đồ thị không khuyên $G$ là hai phía khi và chỉ khi $G$ không chứa chu trình độ dài lẻ.
- **Tập độc lập** (đã nêu ở đầu đề thi).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đặc trưng mới của đồ thị hai phía qua số độc lập di truyền $\alpha(H) \ge |V(H)|/2$ trên mọi đồ thị con $H$.
- **Hướng tư duy:**
  - *Chiều thuận ($\Rightarrow$):* Nếu $G = (X \sqcup Y, E)$ hai phía, thì với mọi đồ thị con $H$, giao $X \cap V(H)$ và $Y \cap V(H)$ đều là tập độc lập của $H$ và có tổng lực lượng bằng $|V(H)|$, nên tập lớn hơn có ít nhất $|V(H)|/2$ đỉnh.
  - *Chiều đảo ($\Leftarrow$):* Chứng minh $G$ không có khuyên và không chứa chu trình độ dài lẻ $C_{2k+1}$ ($k \ge 1$). Nếu $G$ có khuyên tại $v$, xét $H = (\{v\}, \{vv\})$ không có tập độc lập $1$ đỉnh (vì $v$ kề chính nó), vô lý; nếu $G$ có chu trình lẻ $H = C_{2k+1}$, mọi tập độc lập trên $C_{2k+1}$ có tối đa $k$ đỉnh, trong khi giả thiết đòi hỏi $\ge \lceil (2k+1)/2 \rceil = k + 1$ đỉnh $\to$ mâu thuẫn!
- **Lỗi dễ mất điểm:** Không chứng minh được tại sao trên chu trình $C_{2k+1}$ không có tập độc lập nào chứa từ $k + 1$ đỉnh trở lên (cần chứng minh chặt bằng nguyên lý Dirichlet hoặc ghép cặp $k$ cạnh rời + $1$ đỉnh, hoặc đếm khoảng cách trên vòng tròn).

#### 4. Lời giải chuẩn tự luận

- **Chiều thuận ($\Rightarrow$):** Giả sử $G = (V, E)$ là đồ thị hai phía với hai tập phân hoạch đỉnh $V = X \sqcup Y$ (mọi cạnh của $G$ chỉ nối một đỉnh thuộc $X$ với một đỉnh thuộc $Y$; không có cạnh nào nối hai đỉnh cùng thuộc $X$ hoặc cùng thuộc $Y$).
  Xét một đồ thị con bất kỳ $H = (V(H), E(H))$ của $G$. Đặt:

$$X_H = V(H) \cap X, \qquad Y_H = V(H) \cap Y.$$

  Ta có $V(H) = X_H \sqcup Y_H$, nên $|X_H| + |Y_H| = |V(H)|$.
  Vì $E(H) \subseteq E(G)$, không có cạnh nào trong $H$ nối hai đỉnh cùng thuộc $X_H$ hay cùng thuộc $Y_H$, nên cả $X_H$ và $Y_H$ đều là tập độc lập của $H$.
  Mặt khác:

$$\max(|X_H|, |Y_H|) \ge \frac{|X_H| + |Y_H|}{2} = \frac{|V(H)|}{2}.$$

  Vậy tập có lực lượng lớn hơn trong hai tập $X_H, Y_H$ là một tập độc lập của $H$ chứa ít nhất $\dfrac{|V(H)|}{2}$ đỉnh.

- **Chiều đảo ($\Leftarrow$):** Giả sử mọi đồ thị con $H$ của $G$ đều chứa một tập độc lập có ít nhất $\dfrac{|V(H)|}{2}$ đỉnh. Theo định lý đặc trưng của đồ thị hai phía, $G$ là hai phía khi và chỉ khi $G$ không có khuyên và không chứa chu trình độ dài lẻ.
  - Trước hết, $G$ không thể có khuyên tại đỉnh $v$ nào (vì nếu có khuyên $(v, v)$, xét đồ thị con $H = (\{v\}, \{(v, v)\})$ có $|V(H)| = 1$, thì tập $\{v\}$ không độc lập do $v$ kề chính nó, nên $H$ không có tập độc lập cỡ $\ge 1/2$).
  - Tiếp theo, giả sử phản chứng $G$ chứa một chu trình độ dài lẻ $C = (v_1, v_2, \dots, v_{2k+1}, v_1)$ với $k \ge 1$.
    Xét đồ thị con $H$ chính là chu trình $C$ này: $|V(H)| = 2k + 1$ và $E(H) = \{v_1 v_2, v_2 v_3, \dots, v_{2k} v_{2k+1}, v_{2k+1} v_1\}$.
    Theo giả thiết, $H$ phải chứa một tập độc lập $I \subseteq V(H)$ với:

$$|I| \ge \frac{2k + 1}{2} = k + \frac{1}{2} \implies |I| \ge k + 1 \quad (\text{do } |I| \in \mathbb{Z}).$$

    Tuy nhiên, trên vòng tròn $2k + 1$ đỉnh của chu trình $C$, xét $k + 1$ đỉnh được chọn vào $I$: nếu ta đánh số các vị trí trên chu trình theo thứ tự $1, 2, \dots, 2k + 1$, khi chọn bất kỳ $k + 1$ đỉnh nào trong $2k + 1$ đỉnh trên vòng tròn:
    - Nếu $v_1 \notin I$: $2k$ đỉnh còn lại $\{v_2, \dots, v_{2k+1}\}$ chia thành $k$ cặp đỉnh kề nhau rời nhau $\{v_2, v_3\}, \{v_4, v_5\}, \dots, \{v_{2k}, v_{2k+1}\}$. Chọn $k + 1$ đỉnh vào $I$ thì theo Nguyên lý Dirichlet có ít nhất $1$ cặp bị chọn cả $2$ đỉnh $\Rightarrow$ $I$ chứa hai đỉnh kề nhau (vô lý).
    - Nếu $v_1 \in I$: vì $I$ độc lập nên $v_2 \notin I$ và $v_{2k+1} \notin I$. Khi đó $k$ đỉnh còn lại của $I$ phải nằm trong $2k - 2$ đỉnh $\{v_3, v_4, \dots, v_{2k}\}$. Chia $2k - 2$ đỉnh này thành $k - 1$ cặp kề nhau rời nhau $\{v_3, v_4\}, \dots, \{v_{2k-1}, v_{2k}\}$; vì chọn $k > k - 1$ đỉnh nên theo Nguyên lý Dirichlet luôn có ít nhất $1$ cặp kề nhau bị chọn cả $2$ đỉnh $\Rightarrow$ mâu thuẫn!

  Vậy $G$ không chứa chu trình độ dài lẻ nào, suy ra $G$ là đồ thị hai phía. (Điều phải chứng minh).

---

### Câu 5

#### 1. Đề bài
Chứng minh rằng đơn đồ thị liên thông $G$ là đồ thị hai phía đầy đủ khi và chỉ khi $G$ không chứa $P_4$ và $C_3$ như là đồ thị con cảm sinh.

#### 2. Kiến thức sử dụng
- **Đồ thị hai phía đầy đủ $K_{m, n}$ và Đặc trưng đồ thị hai phía (`07_GraphIntro.pdf` / `08-Graph.pdf`; Mục 94–95).**
- **Đồ thị con cảm sinh, đường đi $P_4$ ($4$ đỉnh, $3$ cạnh) và chu trình tam giác $C_3$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đặc trưng bằng đồ thị con cảm sinh cấm (forbidden induced subgraphs) cho đồ thị hai phía đầy đủ.
- **Hướng tư duy:**
  - *Chiều thuận ($\Rightarrow$):* Đồ thị hai phía đầy đủ $K_{m, n}$ không chứa chu trình lẻ nên không chứa $C_3$; nếu chứa $P_4$ ($v_1 - v_2 - v_3 - v_4$) cảm sinh thì các đỉnh luân phiên nằm ở hai phía $X$ và $Y$ ($v_1, v_3 \in X$; $v_2, v_4 \in Y$), khi đó tính đầy đủ bắt buộc có cạnh $v_1 v_4$, mâu thuẫn!
  - *Chiều đảo ($\Leftarrow$):*
    1. Chứng minh $G$ là đồ thị hai phía: xét chu trình độ dài lẻ ngắn nhất $C_{2k+1}$; nếu $2k + 1 = 3$ thì có $C_3$ cảm sinh (vô lý); nếu $2k + 1 \ge 5$ thì $C_{2k+1}$ không có dây cung (vì dây cung tách thành một chu trình lẻ nhỏ hơn), nên $4$ đỉnh liên tiếp trên $C_{2k+1}$ cảm sinh $P_4$ (vô lý).
    2. Chứng minh $G = (X \sqcup Y, E)$ là hai phía **đầy đủ**: nếu có $x \in X, y \in Y$ không kề nhau, xét đường đi ngắn nhất từ $x$ đến $y$ trong đồ thị liên thông $G$; do khác phía nên độ dài lẻ $\ge 3$, $4$ đỉnh đầu trên đường đi ngắn nhất đó cảm sinh đúng $P_4$, mâu thuẫn!
- **Lỗi dễ mất điểm:** Không giải thích được tại sao đường đi ngắn nhất (hoặc chu trình lẻ ngắn nhất) cho ra đồ thị con **cảm sinh** (tức không có dây cung nối tắt!).

#### 4. Lời giải chuẩn tự luận

- **Chiều thuận ($\Rightarrow$):** Giả sử $G$ là đơn đồ thị hai phía đầy đủ $K_{m, n}$ liên thông (với hai tập đỉnh phân hoạch $X, Y$ sao cho $|X| = m$, $|Y| = n$; nếu $G = K_1$ thì có $1$ đỉnh nên hiển nhiên không chứa $P_4$ hay $C_3$; xét $m, n \ge 1$).
  - Vì $G$ là đồ thị hai phía, $G$ không chứa bất kỳ chu trình độ dài lẻ nào, nói riêng không chứa $C_3$ làm đồ thị con cảm sinh.
  - Giả sử phản chứng $G$ chứa một đồ thị con cảm sinh đẳng cấu với $P_4$, gồm $4$ đỉnh tạo thành đường đi $v_1 - v_2 - v_3 - v_4$ (tức $v_1 v_2, v_2 v_3, v_3 v_4 \in E$, còn $v_1 v_3, v_2 v_4, v_1 v_4 \notin E$).
    Vì $G$ hai phía, không mất tính tổng quát giả sử $v_1 \in X$. Do $v_1 v_2 \in E$ nên $v_2 \in Y$; do $v_2 v_3 \in E$ nên $v_3 \in X$; do $v_3 v_4 \in E$ nên $v_4 \in Y$.
    Nhưng $G = K_{m, n}$ là đồ thị hai phía **đầy đủ**, nên mọi đỉnh trong $X$ đều kề mọi đỉnh trong $Y$, suy ra $v_1 v_4 \in E$, mâu thuẫn với việc $\{v_1, v_2, v_3, v_4\}$ cảm sinh $P_4$!
  Vậy $G$ không chứa $P_4$ và $C_3$ làm đồ thị con cảm sinh.

- **Chiều đảo ($\Leftarrow$):** Giả sử đơn đồ thị liên thông $G = (V, E)$ không chứa $P_4$ và $C_3$ làm đồ thị con cảm sinh.
  1. **Bước 1 (Chứng minh $G$ là đồ thị hai phía):**
     Giả sử phản chứng $G$ chứa chu trình độ dài lẻ. Chọn $C = (v_1, v_2, \dots, v_{2k+1}, v_1)$ ($k \ge 1$) là một chu trình lẻ có **độ dài nhỏ nhất** trong $G$.
     - Nếu $2k + 1 = 3$: thì $C$ tạo thành $C_3$. Vì $G$ là đơn đồ thị, đồ thị con cảm sinh $G[\{v_1, v_2, v_3\}]$ chính là $C_3$, mâu thuẫn với giả thiết.
     - Nếu $2k + 1 \ge 5$: chu trình $C$ không thể có bất kỳ dây cung $(v_i, v_j)$ nào (cạnh nối hai đỉnh không liên tiếp trên $C$), vì một dây cung bất kỳ sẽ chia $C$ thành hai chu trình nhỏ hơn có tổng độ dài bằng $(2k + 1) + 2 = 2k + 3$ (là số lẻ), nên một trong hai chu trình nhỏ hơn đó phải có độ dài lẻ $< 2k + 1$, mâu thuẫn với tính nhỏ nhất của $C$.
       Do $C$ không có dây cung và có $2k + 1 \ge 5$ đỉnh, xét $4$ đỉnh liên tiếp $S = \{v_1, v_2, v_3, v_4\}$: ta có $v_1 v_2, v_2 v_3, v_3 v_4 \in E$, còn $v_1 v_3, v_2 v_4, v_1 v_4 \notin E$. Suy ra $G[S] \cong P_4$, mâu thuẫn với giả thiết!
     Vậy $G$ không chứa chu trình lẻ nào, nên $G$ là đồ thị hai phía với hai tập đỉnh $V = X \sqcup Y$.

  2. **Bước 2 (Chứng minh $G$ là đồ thị hai phía đầy đủ):**
     Nếu $X = \emptyset$ hoặc $Y = \emptyset$ thì do $G$ liên thông nên $|V| \le 1$, suy ra $G = K_{1,0}$ (hoặc $K_0$). Xét $X \neq \emptyset$ và $Y \neq \emptyset$.
     Giả sử phản chứng tồn tại $x \in X$ và $y \in Y$ sao cho $xy \notin E$.
     Vì $G$ liên thông, tồn tại đường đi ngắn nhất từ $x$ đến $y$, gọi là $P = (u_0, u_1, \dots, u_t)$ với $u_0 = x$ và $u_t = y$.
     Do $u_0 \in X$, $u_t \in Y$ và các đỉnh trên đường đi luân phiên giữa $X$ và $Y$, độ dài $t$ phải là số lẻ; hơn nữa $xy \notin E$ nên $t \neq 1$, suy ra $t \ge 3$.
     Xét tập $4$ đỉnh đầu tiên $S' = \{u_0, u_1, u_2, u_3\}$ trên $P$. Vì $P$ là đường đi **ngắn nhất** từ $x$ đến $y$, không thể tồn tại cạnh nối tắt nào giữa hai đỉnh không liên tiếp trong $S'$ (nếu có cạnh $u_0 u_2$, $u_0 u_3$ hoặc $u_1 u_3$ thì có thể rút ngắn độ dài $P$ ít nhất $1$ cạnh).
     Do đó đồ thị con cảm sinh $G[S']$ chỉ gồm đúng $3$ cạnh $u_0 u_1, u_1 u_2, u_2 u_3$, tức là $G[S'] \cong P_4$, mâu thuẫn với giả thiết!

  Vậy mọi $x \in X$ đều kề mọi $y \in Y$, tức $G$ là đồ thị hai phía đầy đủ. (Điều phải chứng minh).

---

### Câu 6

#### 1. Đề bài
Cho $G$ là đơn đồ thị liên thông không chứa $P_4$ hay $C_4$ như là đồ thị con cảm sinh. Chứng minh rằng $G$ có một đỉnh kề với tất cả các đỉnh còn lại.

#### 2. Kiến thức sử dụng
- **Đồ thị liên thông, bậc đỉnh $\deg(v)$, tập hàng xóm $N(v)$ (`07_GraphIntro.pdf`; Mục 77, 86).**
- **Đồ thị con cảm sinh $P_4$ và $C_4$, phương pháp chứng minh phản chứng từ đỉnh có bậc lớn nhất.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Định lý kinh điển về đồ thị không chứa $P_4, C_4$ cảm sinh (trivially perfect graphs): mọi thành phần liên thông đều có đỉnh toàn phần (universal vertex).
- **Hướng tư duy:**
  1. Nếu $|V| = 1$ thì đúng hiển nhiên. Xét $|V| \ge 2$.
  2. Chọn đỉnh $v$ có **bậc lớn nhất** trong $G$. Giả sử phản chứng $v$ không kề tất cả các đỉnh còn lại, tức $V \setminus (N(v) \cup \{v\}) \neq \emptyset$.
  3. Vì $G$ liên thông, tồn tại một đỉnh $w \notin N(v) \cup \{v\}$ kề với ít nhất một đỉnh $u \in N(v)$ (tức $vw \notin E$, $vu \in E$, $uw \in E$).
  4. Dùng giả thiết $\deg(v) \ge \deg(u)$: vì $N(u)$ chứa $v$ và $w$ (mà $w \notin N(v)$), nên trong $N(v) \setminus \{u\}$ bắt buộc phải tồn tại ít nhất một đỉnh $x$ không kề với $u$ ($ux \notin E$).
  5. Xét $4$ đỉnh $\{x, v, u, w\}$: ta có $xv, vu, uw \in E$ và $vw, ux \notin E$. Dù $xw \notin E$ (cho ra $P_4$) hay $xw \in E$ (cho ra $C_4$), cả hai đều mâu thuẫn!
- **Lỗi dễ mất điểm:** Chỉ xét $x \in N(v)$ không kề $w$ thay vì không kề $u$ — nếu $ux \in E$ và $xw \notin E$ thì $\{x, v, u, w\}$ tạo thành đồ thị có tam giác $xvu$ chứ không phải $P_4$ hay $C_4$! Điểm mấu chốt là sử dụng $\deg(v) \ge \deg(u)$ để tìm $x \in N(v) \setminus \{u\}$ với $ux \notin E$.

#### 4. Lời giải chuẩn tự luận

Nếu $|V(G)| = 1$ thì đỉnh duy nhất kề với $0$ đỉnh còn lại nên khẳng định đúng hiển nhiên. Xét $|V(G)| \ge 2$.

Ký hiệu $N(z) = \{y \in V(G) \mid zy \in E(G)\}$ là tập các đỉnh kề với đỉnh $z$, và $N[z] = N(z) \cup \{z\}$.

Chọn $v \in V(G)$ là một đỉnh có **bậc lớn nhất** trong $G$ (tức $\deg(v) \ge \deg(z)$ với mọi $z \in V(G)$). Ta chứng minh $v$ kề với tất cả các đỉnh còn lại của $G$ (tức $N[v] = V(G)$).

Giả sử phản chứng $V(G) \setminus N[v] \neq \emptyset$.
- Vì $G$ là đồ thị liên thông, theo Câu 1 Phần V đối với phân hoạch $V(G) = N[v] \sqcup (V(G) \setminus N[v])$, phải tồn tại ít nhất một cạnh nối một đỉnh trong $N[v]$ với một đỉnh trong $V(G) \setminus N[v]$.
- Đỉnh thuộc $N[v]$ trong cạnh đó không thể là $v$ (vì mọi đỉnh kề $v$ đều nằm trong $N(v) \subset N[v]$), nên đỉnh đó phải là một đỉnh $u \in N(v)$, và đầu mút kia là một đỉnh $w \in V(G) \setminus N[v]$ sao cho $uw \in E(G)$.
- Như vậy ta có $vu \in E(G)$, $uw \in E(G)$ và $vw \notin E(G)$.

Tiếp theo, xét tập hàng xóm $N(u)$ của đỉnh $u$:
- Ta có $v \in N(u)$ (do $vu \in E$) và $w \in N(u)$ (do $uw \in E$, với $w \notin N[v]$ nên $w \neq v$ và $w \notin N(v)$).
- Giả sử mọi đỉnh trong $N(v) \setminus \{u\}$ đều kề với $u$, tức là $N(v) \setminus \{u\} \subseteq N(u)$. Khi đó $N(u)$ chứa tập hợp rời nhau $(N(v) \setminus \{u\}) \cup \{v, w\}$, suy ra:

$$\deg(u) = |N(u)| \ge (\deg(v) - 1) + 2 = \deg(v) + 1 > \deg(v),$$

  mâu thuẫn với cách chọn $v$ là đỉnh có bậc lớn nhất!
- Do đó, tồn tại ít nhất một đỉnh $x \in N(v) \setminus \{u\}$ sao cho $ux \notin E(G)$.

Bây giờ xét đồ thị con cảm sinh trên $4$ đỉnh phân biệt $S = \{x, v, u, w\}$:
- Các cạnh chắc chắn có mặt trong $G[S]$: $xv \in E$ (vì $x \in N(v)$), $vu \in E$ (vì $u \in N(v)$), $uw \in E$.
- Các cạnh chắc chắn không có mặt trong $G[S]$: $vw \notin E$ (vì $w \notin N[v]$) và $ux \notin E$ (theo cách chọn $x$).
- Xét khả năng tồn tại của cạnh $xw$:
  - **Nếu $xw \notin E(G)$:** thì $G[S]$ chỉ có đúng $3$ cạnh $xv, vu, uw$, tức là $G[S] \cong P_4$, mâu thuẫn với giả thiết!
  - **Nếu $xw \in E(G)$:** thì $G[S]$ chỉ có đúng $4$ cạnh $xv, vu, uw, wx$, tức là $G[S] \cong C_4$, mâu thuẫn với giả thiết!

Cả hai trường hợp đều dẫn tới mâu thuẫn. Vậy điều giả sử phản chứng sai, suy ra $N[v] = V(G)$, tức là đỉnh $v$ kề với tất cả các đỉnh còn lại của $G$. (Điều phải chứng minh).

---

### Câu 7

#### 1. Đề bài
Cho $G$ là đồ thị có tất cả các đỉnh đều là đỉnh bậc chẵn. Chứng minh rằng $G$ không có cạnh cầu.

#### 2. Kiến thức sử dụng
- **Định nghĩa cạnh cầu (cạnh cắt) (`07_GraphIntro.pdf`; Mục 89–90).**
- **Hệ quả Định lý bắt tay: Trong mọi đồ thị vô hướng, số đỉnh bậc lẻ luôn là số chẵn (`07_GraphIntro.pdf`; Mục 78–79).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đề cho tính chất bậc chẵn tại mọi đỉnh và yêu cầu chứng minh không có cạnh cầu.
- **Hướng tư duy:** Phản chứng giả sử có cạnh cầu $e = uv$:
  1. Trước hết $e$ không thể là khuyên ($u = v$) vì xóa khuyên không làm tăng số thành phần liên thông.
  2. Xóa $e$ khỏi thành phần liên thông chứa nó sẽ tách thành phần này thành hai thành phần liên thông rời nhau $H_1$ (chứa $u$) và $H_2$ (chứa $v$).
  3. Trong $H_1$, mọi đỉnh khác $u$ giữ nguyên bậc chẵn như trong $G$, riêng đỉnh $u$ mất đi $1$ cạnh $e$ nên có bậc lẻ $\Rightarrow$ đồ thị $H_1$ có đúng $1$ đỉnh bậc lẻ, mâu thuẫn với Định lý bắt tay!
- **Lỗi dễ mất điểm:** Chỉ viết "tạo ra đỉnh bậc lẻ nên vô lý" mà không xét riêng một thành phần liên thông $H_1$ của $G - e$ để chỉ ra $H_1$ có *đúng $1$* đỉnh bậc lẻ (nếu xét cả $G - e$ thì $G - e$ có $2$ đỉnh bậc lẻ là $u$ và $v$, không mâu thuẫn với Định lý bắt tay!).

#### 4. Lời giải chuẩn tự luận

Giả sử phản chứng rằng đồ thị $G$ có một cạnh cầu $e = (u, v) \in E(G)$.

- Trước hết, $e$ không thể là một khuyên ($u \neq v$), vì việc xóa một khuyên không làm thay đổi tính liên thông giữa bất kỳ cặp đỉnh nào nên không làm tăng số thành phần liên thông của $G$.
- Gọi $C$ là thành phần liên thông của $G$ chứa cạnh $e$. Vì $e$ là cạnh cầu, khi xóa cạnh $e$ khỏi $C$, đồ thị $C - e$ bị tách thành hai thành phần liên thông rời nhau là $H_1$ (chứa đỉnh $u$) và $H_2$ (chứa đỉnh $v$), với $V(H_1) \cap V(H_2) = \emptyset$.

Xét bậc của các đỉnh trong đồ thị con $H_1$:
- Với mọi đỉnh $x \in V(H_1) \setminus \{u\}$: mọi cạnh của $G$ liên thuộc với $x$ đều nằm trong $C$ và không phải là $e = (u, v)$, do đó không có đầu mút nào nằm trong $V(H_2)$, suy ra tất cả các cạnh đó đều nằm trọn trong $H_1$. Vì vậy:

$$\deg_{H_1}(x) = \deg_G(x),$$

  là một **số chẵn** theo giả thiết đề bài.
- Với đỉnh $u \in V(H_1)$: mọi cạnh của $G$ liên thuộc với $u$ trừ cạnh $e = (u, v)$ đều có đầu mút kia thuộc $V(H_1)$ và vẫn giữ nguyên trong $H_1$. Vì $u$ mất đi đúng $1$ cạnh $e$ (nối sang $v \in V(H_2)$), ta có:

$$\deg_{H_1}(u) = \deg_G(u) - 1,$$

  là một **số lẻ** (vì $\deg_G(u)$ chẵn).

Như vậy, đồ thị $H_1$ có **đúng $1$ đỉnh bậc lẻ** (là đỉnh $u$), trong khi tất cả các đỉnh còn lại đều bậc chẵn. Điều này mâu thuẫn với hệ quả của **Định lý bắt tay** (trong mọi đồ thị, số đỉnh bậc lẻ luôn là một số chẵn, vì $\sum_{x \in V(H_1)} \deg_{H_1}(x) = 2|E(H_1)|$ phải là số chẵn).

Vậy giả sử phản chứng sai, đồ thị $G$ không có cạnh cầu nào. (Điều phải chứng minh).

---

## Phần VI — Cây, Chu Trình & Tập Độc Lập

### Câu 1

#### 1. Đề bài
Chứng minh rằng một đồ thị gồm $n$ đỉnh và $m$ cạnh sẽ chứa ít nhất $m - n + 1$ chu trình.

#### 2. Kiến thức sử dụng
- **Cây khung và Rừng khung của đồ thị (`10_ Trees.pdf`; Mục 115, 120):** Một cây $p$ đỉnh có đúng $p - 1$ cạnh; một rừng $n$ đỉnh gồm $k$ thành phần liên thông có đúng $n - k$ cạnh.
- **Chu trình cơ bản (fundamental cycle) khi thêm một cạnh ngoài cây khung vào cây khung.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Số lượng chu trình tối thiểu $m - n + 1$ (chính là số chu trình độc lập cơ bản khi $k = 1$).
- **Hướng tư duy:**
  1. Giả sử $G$ có $k$ thành phần liên thông ($k \ge 1$). Trong mỗi thành phần liên thông $G_i$ ($n_i$ đỉnh), chọn một cây khung $T_i$ (có $n_i - 1$ cạnh).
  2. Hợp các $T_i$ thành rừng khung $F$ có $\sum_{i=1}^k (n_i - 1) = n - k$ cạnh.
  3. Số cạnh của $G$ không nằm trong rừng khung $F$ là $r = m - (n - k) = m - n + k \ge m - n + 1$.
  4. Với mỗi cạnh $e \in E(G) \setminus E(F)$, thêm $e$ vào rừng khung $F$ tạo ra đúng $1$ chu trình $C_e$ (nếu $e$ là khuyên thì $C_e = (e)$; nếu $e = uv$ có $u \neq v$ cùng thuộc thành phần $G_i$ thì kết hợp $e$ với đường đi duy nhất nối $u, v$ trong $T_i$).
  5. Chứng minh $r$ chu trình $C_e$ đôi một khác nhau vì $C_e$ chứa cạnh $e$ mà không chứa bất kỳ cạnh nào khác trong $E(G) \setminus E(F)$.
- **Lỗi dễ mất điểm:** Quên trường hợp đồ thị $G$ có thể không liên thông ($k > 1$ thành phần liên thông) hoặc quên chứng minh các chu trình tạo ra là phân biệt đôi một.

#### 4. Lời giải chuẩn tự luận

Giả sử đồ thị $G = (V, E)$ có $n$ đỉnh, $m$ cạnh và gồm $k$ thành phần liên thông ($k \ge 1$) là $G_1, G_2, \dots, G_k$, trong đó thành phần $G_i$ có $n_i$ đỉnh ($\sum_{i=1}^k n_i = n$).

- Trong mỗi thành phần liên thông $G_i$, tồn tại ít nhất một cây khung $T_i$. Vì $T_i$ là cây có $n_i$ đỉnh nên số cạnh của $T_i$ là $n_i - 1$.
- Hợp của các cây khung $F = \bigcup_{i=1}^k T_i$ là một rừng khung của $G$, có tổng số cạnh là:

$$|E(F)| = \sum_{i=1}^k (n_i - 1) = \sum_{i=1}^k n_i - k = n - k.$$

- Gọi $E' = E(G) \setminus E(F)$ là tập hợp các cạnh của $G$ nằm ngoài rừng khung $F$. Số lượng cạnh trong $E'$ là:

$$|E'| = m - |E(F)| = m - (n - k) = m - n + k \ge m - n + 1 \quad (\text{vì } k \ge 1).$$

(Nếu $m - n + 1 \le 0$ thì khẳng định hiển nhiên đúng vì số chu trình $\ge 0$. Xét khi $|E'| \ge 1$):

- Với mỗi cạnh $e = (u, v) \in E'$, vì hai đầu mút $u$ và $v$ kề nhau trong $G$, chúng cùng thuộc một thành phần liên thông $G_i$ nào đó:
  - Nếu $u = v$ ($e$ là khuyên), thì $e$ tự tạo thành một chu trình độ dài $1$ ký hiệu là $C_e$.
  - Nếu $u \neq v$, vì $T_i$ là cây khung của $G_i$, trong $T_i$ tồn tại duy nhất một đường đi sơ cấp $P_e$ nối $u$ và $v$. Khi ghép thêm cạnh $e$ vào $P_e$, ta thu được một chu trình $C_e = P_e + e$ trong $G$ (ngay cả khi $e$ song song với một cạnh trong $T_i$ thì $P_e$ là cạnh đó và $C_e$ là chu trình độ dài $2$).
- Các chu trình $\{C_e \mid e \in E'\}$ là **đôi một phân biệt**: thật vậy, với mỗi $e \in E'$, chu trình $C_e$ chỉ sử dụng cạnh $e$ từ $E'$ và toàn bộ các cạnh còn lại của $C_e$ đều thuộc rừng khung $F$, tức là $E(C_e) \cap E' = \{e\}$. Do đó nếu $e_1 \neq e_2$ ($e_1, e_2 \in E'$) thì $E(C_{e_1}) \cap E' = \{e_1\} \neq \{e_2\} = E(C_{e_2}) \cap E'$, suy ra $C_{e_1} \neq C_{e_2}$.

Vậy đồ thị $G$ chứa ít nhất $|E'| = m - n + k \ge m - n + 1$ chu trình phân biệt. (Điều phải chứng minh).

---

### Câu 2

#### 1. Đề bài
Cho $G$ là đồ thị có $\operatorname{diam}(G) = d$. Chứng minh rằng $G$ chứa một tập độc lập có lực lượng $\lceil (d + 1)/2 \rceil$.

#### 2. Kiến thức sử dụng
- **Khoảng cách và Đường kính của đồ thị (`07_GraphIntro.pdf`; Mục 84 và phần *Một số khái niệm* đầu đề thi).**
- **Tập độc lập** (đã định nghĩa ở đầu đề thi).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho $\operatorname{diam}(G) = d$, chỉ ra tập độc lập kích thước $\lceil (d + 1)/2 \rceil$.
- **Hướng tư duy:**
  1. Theo định nghĩa đường kính, tồn tại cặp đỉnh $u, v$ có khoảng cách $d(u, v) = d$.
  2. Lấy một đường đi ngắn nhất $P = (v_0, v_1, \dots, v_d)$ nối $v_0 = u$ tới $v_d = v$ (gồm $d + 1$ đỉnh).
  3. Chọn tập các đỉnh ở vị trí chỉ số chẵn: $I = \{v_0, v_2, v_4, \dots, v_{2\lfloor d/2 \rfloor}\}$.
  4. Kiểm tra lực lượng $|I| = \lfloor d/2 \rfloor + 1 = \lceil (d + 1)/2 \rceil$ cho cả $d$ chẵn và $d$ lẻ; và chứng minh $I$ là tập độc lập bằng phản chứng (nếu có cạnh nối $v_{2i}$ và $v_{2j}$ với $i < j$ thì đi tắt được đường đi ngắn hơn $d$, mâu thuẫn với $d(u, v) = d$).
- **Lỗi dễ mất điểm:** Không chứng minh $\lfloor d/2 \rfloor + 1 = \lceil (d + 1)/2 \rceil$ cho hai trường hợp chẵn/lẻ hoặc nhầm lẫn không chứng minh tại sao hai đỉnh trong $I$ không kề nhau.

#### 4. Lời giải chuẩn tự luận

Vì $\operatorname{diam}(G) = d$ (hữu hạn), theo định nghĩa đường kính, tồn tại hai đỉnh $u, v \in V(G)$ sao cho khoảng cách giữa chúng đúng bằng $d$: $d(u, v) = d$.

Gọi $P = (v_0, v_1, v_2, \dots, v_d)$ là một đường đi ngắn nhất nối $v_0 = u$ với $v_d = v$ (độ dài $d$ cạnh, đi qua $d + 1$ đỉnh phân biệt).

Xét tập hợp các đỉnh có chỉ số chẵn trên đường đi $P$:

$$I = \{v_0, v_2, v_4, \dots, v_{2k}\}, \qquad \text{với } k = \left\lfloor \frac{d}{2} \right\rfloor.$$

1. **Tính lực lượng của tập $I$:**
   - Các đỉnh $v_0, v_1, \dots, v_d$ trên đường đi ngắn nhất $P$ đều đôi một phân biệt, nên $|I| = k + 1 = \lfloor d/2 \rfloor + 1$.
   - Nếu $d = 2m$ (chẵn): $|I| = m + 1$, còn $\left\lceil \dfrac{2m + 1}{2} \right\rceil = \left\lceil m + \dfrac{1}{2} \right\rceil = m + 1$.
   - Nếu $d = 2m + 1$ (lẻ): $|I| = m + 1$, còn $\left\lceil \dfrac{2m + 2}{2} \right\rceil = m + 1$.
   Vậy trong mọi trường hợp, $|I| = \left\lceil \dfrac{d + 1}{2} \right\rceil$.

2. **Chứng minh $I$ là tập độc lập của $G$:**
   Lấy hai đỉnh phân biệt bất kỳ $v_{2i}, v_{2j} \in I$ với $0 \le i < j \le k$. Khi đó $2j - 2i \ge 2$.
   Giả sử phản chứng $v_{2i}$ và $v_{2j}$ kề nhau trong $G$, tức là tồn tại cạnh $(v_{2i}, v_{2j}) \in E(G)$.
   Khi đó ta có thể nối liền đoạn đầu của $P$ từ $v_0$ đến $v_{2i}$, đi qua cạnh tắt $(v_{2i}, v_{2j})$, rồi đi theo đoạn cuối của $P$ từ $v_{2j}$ đến $v_d$, tạo thành đường đi:

$$P' = (v_0, v_1, \dots, v_{2i}, v_{2j}, v_{2j+1}, \dots, v_d).$$

   Độ dài (số cạnh) của đường đi $P'$ là:

$$d - (2j - 2i) + 1 \le d - 2 + 1 = d - 1 < d,$$

   mâu thuẫn với $P$ là đường đi ngắn nhất có độ dài $d(u, v) = d$!

Do đó không có hai đỉnh nào trong $I$ kề nhau, tức là $I$ là một tập độc lập của $G$ có lực lượng $\lceil (d + 1)/2 \rceil$. (Điều phải chứng minh).

---

### Câu 3

#### 1. Đề bài
Trong các cây chứa $n$ đỉnh, tìm cây chứa tập độc lập có lực lượng lớn nhất.

#### 2. Kiến thức sử dụng
- **Cây, lá và tính liên thông (`10_ Trees.pdf`; Mục 114–115, 117):** Cây $n$ đỉnh liên thông và có đúng $n - 1$ cạnh.
- **Tập độc lập và số độc lập $\alpha(G)$** (định nghĩa đầu đề thi).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán cực trị trên lớp cây $n$ đỉnh tìm $\max_{T} \alpha(T)$ và chỉ rõ cấu trúc cây đạt cực đại.
- **Hướng tư duy:**
  1. Xét $n = 1$ ($K_1$ có $\alpha = 1$) và $n = 2$ ($K_2$ có $\alpha = 1$).
  2. Với $n \ge 3$: cây $T$ có $n - 1 \ge 2$ cạnh nên không thể có tập độc lập gồm cả $n$ đỉnh $\Rightarrow \alpha(T) \le n - 1$.
  3. Chỉ ra **cây hình sao $S_n = K_{1, n-1}$** (1 đỉnh tâm nối với $n - 1$ lá) có tập độc lập gồm $n - 1$ lá $\Rightarrow \alpha(K_{1, n-1}) = n - 1$.
  4. Chứng minh tính duy nhất (sai khác đẳng cấu): nếu cây $T$ có tập độc lập $I$ gồm $n - 1$ đỉnh, gọi $v$ là đỉnh duy nhất ngoài $I$, mọi cạnh của $T$ đều phải có $1$ đầu mút là $v$ và đầu mút kia trong $I$; để đủ $n - 1$ cạnh liên thông thì $v$ phải nối với cả $n - 1$ đỉnh của $I \Rightarrow T \cong K_{1, n-1}$.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $n = 1, n = 2$, hoặc chỉ đưa ra cây hình sao mà không chứng minh được rằng $n - 1$ là giá trị lớn nhất có thể và đó là cây duy nhất đạt được giá trị ấy (với $n \ge 3$).

#### 4. Lời giải chuẩn tự luận

Gọi $T = (V, E)$ là một cây bất kỳ có $|V| = n$ đỉnh ($n \ge 1$), và ký hiệu $\alpha(T)$ là lực lượng lớn nhất của tập độc lập trong $T$.

- **Với $n = 1$:** Cây duy nhất là $K_1$ (gồm $1$ đỉnh, $0$ cạnh), tập độc lập lớn nhất là $V$ có lực lượng $\alpha(K_1) = 1$.
- **Với $n = 2$:** Cây duy nhất là $K_2$ (gồm $2$ đỉnh kề nhau bởi $1$ cạnh), một tập độc lập chỉ chứa tối đa $1$ đỉnh nên $\alpha(K_2) = 1$.
- **Với $n \ge 3$:**
  1. **Tìm cận trên của $\alpha(T)$:**
     Vì $T$ là cây có $n \ge 3$ đỉnh, $T$ có đúng $n - 1 \ge 2$ cạnh. Tập toàn bộ $n$ đỉnh $V$ không thể là tập độc lập (do trong $V$ có ít nhất một cặp đỉnh kề nhau tạo nên cạnh của cây). Do đó, mọi tập độc lập $I \subseteq V$ đều phải thỏa mãn:

$$|I| \le n - 1 \implies \alpha(T) \le n - 1.$$

  2. **Chỉ ra cây đạt dấu bằng $\alpha(T) = n - 1$ và chứng minh tính duy nhất:**
     Xét **cây hình sao $K_{1, n-1}$** (gồm $1$ đỉnh tâm $v_0$ nối với $n - 1$ đỉnh lá $v_1, v_2, \dots, v_{n-1}$, không có cạnh nào khác): tập $n - 1$ lá $I = \{v_1, v_2, \dots, v_{n-1}\}$ không chứa cạnh nối giữa hai đỉnh nào trong $I$, nên $I$ là tập độc lập có lực lượng $n - 1$. Vậy $\alpha(K_{1, n-1}) = n - 1$.

     Hơn nữa, $K_{1, n-1}$ là cây **duy nhất** (sai khác một đẳng cấu) đạt được $\alpha(T) = n - 1$ khi $n \ge 3$. Thật vậy: giả sử cây $T$ có $n$ đỉnh và chứa một tập độc lập $I$ với $|I| = n - 1$.
     - Gọi $v$ là đỉnh duy nhất thuộc $V \setminus I$.
     - Vì $I$ là tập độc lập, không có cạnh nào của $T$ nối hai đỉnh cùng thuộc $I$. Do đó mọi cạnh của $T$ đều bắt buộc phải có một đầu mút là $v$ và đầu mút còn lại thuộc $I$.
     - Vì $T$ là đơn đồ thị liên thông gồm $n$ đỉnh và có đúng $n - 1$ cạnh, $v$ phải kề với toàn bộ $n - 1$ đỉnh trong $I$.
     - Suy ra $T$ chính là cây hình sao $K_{1, n-1}$.

**Kết luận:** Với $n = 1$ là cây $K_1$ ($\alpha = 1$); với $n = 2$ là cây $K_2$ ($\alpha = 1$); với $n \ge 3$, cây chứa tập độc lập có lực lượng lớn nhất là **cây hình sao $K_{1, n-1}$** (có tập độc lập lớn nhất gồm $n - 1$ đỉnh lá).

---

### Câu 4

#### 1. Đề bài
Chứng minh rằng đơn đồ thị liên thông là đường đi khi và chỉ khi nó chứa đúng hai đỉnh không là đỉnh khớp.

#### 2. Kiến thức sử dụng
- **Định nghĩa đường đi $P_n$, đỉnh khớp (đỉnh cắt — `07_GraphIntro.pdf`; Mục 89).**
- **Cây khung của đồ thị liên thông, lá của cây (`10_ Trees.pdf`; Mục 114–116, 120):** Mọi cây có $n \ge 2$ đỉnh đều có ít nhất $2$ lá; một cây có đúng $2$ lá khi và chỉ khi nó là đường đi.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đặc trưng của đồ thị đường đi $P_n$ ($n \ge 2$) qua số lượng đỉnh không phải đỉnh khớp.
- **Hướng tư duy:**
  - Lưu ý với $n = 1$ ($P_1$) chỉ có $1$ đỉnh nên đề bài xét cho $n \ge 2$.
  - *Chiều thuận ($\Rightarrow$):* Trên $P_n = (v_1, \dots, v_n)$ ($n \ge 2$), xóa $v_1$ hoặc $v_n$ thì phần còn lại vẫn là đường đi liên thông; xóa $v_i$ ($1 < i < n$) thì tách thành $2$ thành phần liên thông. Vậy có đúng $2$ đỉnh không là đỉnh khớp ($v_1, v_n$).
  - *Chiều đảo ($\Leftarrow$):* Lấy một cây khung $T$ của $G$. Chứng minh mọi lá của $T$ đều không phải đỉnh khớp của $G$. Vì $T$ có $\ge 2$ lá và $G$ chỉ có đúng $2$ đỉnh không phải đỉnh khớp, nên $T$ có đúng $2$ lá ($u$ và $v$) $\Rightarrow T$ là một đường đi từ $u$ đến $v$: $T = (v_1, \dots, v_n)$. Sau đó chứng minh $G$ không thể có thêm cạnh $v_i v_j$ ($j - i \ge 2$) nào ngoài $T$, vì nếu có thì mọi đỉnh $v_k$ ($i < k < j$) cũng không phải đỉnh khớp $\Rightarrow$ có $\ge 3$ đỉnh không là đỉnh khớp, mâu thuẫn!
- **Lỗi dễ mất điểm:** Chứng minh được cây khung $T$ là đường đi rồi lại dừng vội mà quên chứng minh $G$ không có thêm cạnh dây cung nào nằm ngoài $T$!

#### 4. Lời giải chuẩn tự luận

*(Xét đơn đồ thị liên thông $G = (V, E)$ có $n = |V| \ge 2$ đỉnh; vì với $n = 1$ đồ thị chỉ có $1$ đỉnh nên không thể chứa $2$ đỉnh).*

- **Chiều thuận ($\Rightarrow$):** Giả sử $G$ là một đường đi $P_n = (v_1, v_2, \dots, v_n)$ với $n \ge 2$.
  - Khi xóa $v_1$ khỏi $G$, đồ thị còn lại là đường đi $(v_2, \dots, v_n)$ vẫn liên thông. Khi xóa $v_n$, đồ thị còn lại là đường đi $(v_1, \dots, v_{n-1})$ vẫn liên thông. Do đó $v_1$ và $v_n$ không phải đỉnh khớp.
  - Nếu $n = 2$: $G$ chỉ có đúng $2$ đỉnh $v_1, v_2$ và cả hai đều không phải đỉnh khớp.
  - Nếu $n \ge 3$: xét bất kỳ đỉnh $v_i$ với $1 < i < n$. Khi xóa $v_i$ khỏi $G$, không có cạnh nào nối tập $\{v_1, \dots, v_{i-1}\}$ với tập $\{v_{i+1}, \dots, v_n\}$, nên $G - v_i$ tách thành $2$ thành phần liên thông. Vậy $v_i$ là đỉnh khớp.
  Do đó $G$ chứa đúng $2$ đỉnh không là đỉnh khớp (là hai đầu mút $v_1, v_n$).

- **Chiều đảo ($\Leftarrow$):** Giả sử đơn đồ thị liên thông $G$ ($n \ge 2$) chứa đúng $2$ đỉnh không là đỉnh khớp, gọi là $u$ và $v$.
  1. **Chọn cây khung $T$ của $G$:** Vì $G$ liên thông nên $G$ có ít nhất một cây khung $T$.
     - Nhận xét: Nếu $x$ là một **lá** (đỉnh bậc $1$) trong cây khung $T$, thì $T - x$ vẫn là một cây (liên thông trên tập $V \setminus \{x\}$). Do $E(T - x) \subseteq E(G - x)$ và $V(T - x) = V(G - x)$, đồ thị $G - x$ có cây khung $T - x$ nên $G - x$ liên thông. Vậy **mọi lá của $T$ đều không phải đỉnh khớp của $G$**.
  2. **Chứng minh $T$ là một đường đi:**
     - Vì $T$ là cây có $n \ge 2$ đỉnh, $T$ có ít nhất $2$ lá. Nhưng $G$ chỉ có đúng $2$ đỉnh không là đỉnh khớp ($u$ và $v$), suy ra $T$ có **đúng $2$ lá** (chính là $u$ và $v$), và mọi đỉnh còn lại $z \in V \setminus \{u, v\}$ đều có $\deg_T(z) \ge 2$.
     - Mặt khác, theo Định lý bắt tay trên cây $T$ ($n - 1$ cạnh):

$$2(n - 1) = \deg_T(u) + \deg_T(v) + \sum_{z \neq u, v} \deg_T(z) \ge 1 + 1 + 2(n - 2) = 2n - 2.$$

       Dấu bằng buộc phải xảy ra, nên mọi đỉnh $z \in V \setminus \{u, v\}$ đều có $\deg_T(z) = 2$. Cây liên thông có $2$ đỉnh bậc $1$ và $n - 2$ đỉnh bậc $2$ chính là một đường đi từ $u$ đến $v$: viết $T = (v_1, v_2, \dots, v_n)$ với $v_1 = u$ và $v_n = v$.
  3. **Chứng minh $G = T$ (không có thêm cạnh nào ngoài $T$):**
     - Giả sử phản chứng $E(G) \neq E(T)$, tức tồn tại một cạnh $e = (v_i, v_j) \in E(G) \setminus E(T)$ với $1 \le i < j \le n$.
     - Vì $G$ là đơn đồ thị và các cạnh $(v_t, v_{t+1})$ đã nằm trong $E(T)$, ta phải có $j - i \ge 2$. Do đó tồn tại ít nhất một chỉ số nguyên $k$ thỏa mãn $i < k < j$ (hiển nhiên $1 < k < n$, nên $v_k \notin \{u, v\}$).
     - Xét đồ thị $G - v_k$:
       - Các đỉnh $\{v_1, \dots, v_{k-1}\}$ liên thông với nhau (trên đoạn đường đi của $T$);
       - Các đỉnh $\{v_{k+1}, \dots, v_n\}$ liên thông với nhau (trên đoạn đường đi của $T$);
       - Cạnh $e = (v_i, v_j)$ (với $i \le k - 1$ và $j \ge k + 1$) nối hai đoạn này lại với nhau!
       Do đó $G - v_k$ vẫn liên thông, tức $v_k$ **không phải đỉnh khớp** của $G$.
     - Khi đó $G$ có ít nhất $3$ đỉnh không là đỉnh khớp là $u, v, v_k$, mâu thuẫn với giả thiết!

  Vậy $E(G) = E(T)$, nghĩa là $G = T$ là một đường đi. (Điều phải chứng minh).

---

### Câu 5

#### 1. Đề bài
Chứng minh rằng một cạnh của đồ thị liên thông $G$ là cạnh cầu khi và chỉ khi cạnh đó thuộc tất cả các cây khung của $G$.

#### 2. Kiến thức sử dụng
- **Định nghĩa cạnh cầu (`07_GraphIntro.pdf`; Mục 89).**
- **Định nghĩa và sự tồn tại cây khung của đồ thị liên thông (`10_ Trees.pdf`; Mục 120).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đặc trưng của cạnh cầu thông qua tập các cây khung.
- **Hướng tư duy:**
  - *Chiều thuận ($\Rightarrow$):* Nếu $e$ là cầu thì $G - e$ không liên thông. Nếu có cây khung $T$ của $G$ không chứa $e$ thì $T$ là cây khung nằm trong $G - e$, kéo theo $G - e$ liên thông — mâu thuẫn!
  - *Chiều đảo ($\Leftarrow$):* Dùng phản đề: giả sử $e$ không phải là cạnh cầu $\Rightarrow$ $G - e$ vẫn liên thông trên cùng tập đỉnh $V(G)$ $\Rightarrow$ $G - e$ có một cây khung $T$ $\Rightarrow$ $T$ cũng là cây khung của $G$ mà không chứa $e$.
- **Lỗi dễ mất điểm:** Lập luận mơ hồ ở chiều đảo mà quên chỉ rõ $V(G - e) = V(G)$ nên cây khung của $G - e$ chính là cây khung của $G$.

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là một đồ thị liên thông và $e \in E$ là một cạnh bất kỳ của $G$.

- **Chiều thuận ($\Rightarrow$):** Giả sử $e$ là một cạnh cầu của $G$.
  - Theo định nghĩa, khi xóa cạnh $e$ khỏi $G$, đồ thị $G - e$ không còn liên thông.
  - Giả sử phản chứng tồn tại một cây khung $T$ của $G$ không chứa cạnh $e$. Khi đó $V(T) = V(G) = V(G - e)$ và $E(T) \subseteq E(G) \setminus \{e\} = E(G - e)$, tức là $T$ là một đồ thị con liên thông trải qua tất cả các đỉnh của $G - e$.
  - Suy ra $G - e$ liên thông, mâu thuẫn với giả thiết $e$ là cạnh cầu!
  - Vậy cạnh $e$ phải thuộc tất cả các cây khung của $G$.

- **Chiều đảo ($\Leftarrow$):** Chứng minh bằng phương pháp phản đề. Giả sử $e$ **không phải** là cạnh cầu của $G$.
  - Vì $G$ liên thông và $e$ không phải là cạnh cầu, đồ thị $G - e$ vẫn là một đồ thị liên thông trên cùng tập đỉnh $V(G - e) = V(G)$.
  - Do mọi đồ thị liên thông hữu hạn đều có ít nhất một cây khung, đồ thị $G - e$ chứa một cây khung $T$.
  - Khi đó $T$ là cây có $V(T) = V(G - e) = V(G)$ và $E(T) \subseteq E(G - e) \subset E(G)$, nên $T$ chính là một cây khung của $G$ **không chứa cạnh $e$**.

  Theo phép phản đề, nếu cạnh $e$ thuộc tất cả các cây khung của $G$ thì $e$ bắt buộc phải là cạnh cầu của $G$. (Điều phải chứng minh).

---

### Câu 6

#### 1. Đề bài
Chứng minh rằng đồ thị liên thông $n$ đỉnh $G$ có đúng một chu trình khi và chỉ khi nó có đúng $n$ cạnh.

#### 2. Kiến thức sử dụng
- **Sáu điều kiện tương đương đặc trưng của cây (`10_ Trees.pdf`; Mục 115, 117):** Đồ thị liên thông $n$ đỉnh không có chu trình khi và chỉ khi nó là cây, khi và chỉ khi nó có $n - 1$ cạnh.
- **Tính duy nhất của đường đi sơ cấp nối hai đỉnh trong một cây.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đồ thị một chu trình (unicyclic graph): liên thông, $n$ đỉnh $\iff$ có đúng $1$ chu trình $\iff$ có đúng $n$ cạnh.
- **Hướng tư duy:**
  - *Chiều thuận ($\Rightarrow$):* Lấy $1$ cạnh $e$ thuộc chu trình duy nhất $C$. Xét $G' = G - e$: chứng minh $G'$ vẫn liên thông (vì $e$ nằm trên chu trình $C$) và không có chu trình (vì phá mất $C$ và $G$ chỉ có một chu trình), do đó $G'$ là cây $n$ đỉnh $\Rightarrow |E(G')| = n - 1 \Rightarrow |E(G)| = n$.
  - *Chiều đảo ($\Leftarrow$):* Vì $G$ liên thông có $n$ đỉnh, chọn một cây khung $T$ có $n - 1$ cạnh. Do $|E(G)| = n$, chỉ có đúng $1$ cạnh $e = (u, v)$ nằm ngoài $T$. Mọi chu trình của $G$ không thể nằm trọn trong $T$ nên phải đi qua $e$, phần còn lại phải là đường đi sơ cấp nối $u$ và $v$ trong $T$ — mà đường đi sơ cấp giữa $u, v$ trong cây $T$ là **duy nhất**, nên $G$ có đúng $1$ chu trình.
- **Lỗi dễ mất điểm:** Ở chiều đảo, chỉ chứng minh được "tồn tại ít nhất $1$ chu trình" (thêm $e$ vào $T$) mà quên chứng minh **tính duy nhất** (không thể có chu trình thứ hai!).

#### 4. Lời giải chuẩn tự luận

- **Chiều thuận ($\Rightarrow$):** Giả sử đồ thị liên thông $n$ đỉnh $G = (V, E)$ có **đúng một** chu trình $C$.
  - Chọn một cạnh $e = (u, v)$ bất kỳ nằm trên chu trình $C$, và xét đồ thị $G' = G - e$.
  - **Tính liên thông của $G'$:** Nếu $u = v$ ($e$ là khuyên) thì xóa $e$ không ảnh hưởng đến đường đi giữa các đỉnh khác nhau nên $G'$ liên thông. Nếu $u \neq v$, khi xóa $e$, phần còn lại $C - e$ tạo thành một đường đi nối $u$ và $v$ trong $G'$; do đó mọi đường đi trong $G$ từng đi qua cạnh $e$ đều có thể thay thế bằng đường đi $C - e$, suy ra $G'$ vẫn liên thông.
  - **Tính không chu trình của $G'$:** Mọi chu trình trong $G'$ đều là chu trình trong $G$. Nhưng $G$ chỉ có duy nhất chu trình $C$, và $C$ chứa cạnh $e \notin E(G')$ nên $C$ không nằm trong $G'$. Vậy $G'$ không chứa chu trình nào.
  - Vì $G'$ liên thông, không chứa chu trình và có $n$ đỉnh, $G'$ là một cây $n$ đỉnh, suy ra $|E(G')| = n - 1$.
  - Do đó $|E(G)| = |E(G')| + 1 = (n - 1) + 1 = n$.

- **Chiều đảo ($\Leftarrow$):** Giả sử đồ thị liên thông $n$ đỉnh $G = (V, E)$ có **đúng $n$ cạnh** ($|E| = n$).
  - Vì $G$ liên thông, $G$ có một cây khung $T$. Cây khung $T$ có $n$ đỉnh và đúng $n - 1$ cạnh.
  - Vì $|E(G)| = n = |E(T)| + 1$, có đúng một cạnh $e = (u, v) \in E(G) \setminus E(T)$.
  - **Sự tồn tại của chu trình:**
    - Nếu $u = v$ ($e$ là khuyên), $e$ tạo thành chu trình độ dài $1$.
    - Nếu $u \neq v$, trong cây $T$ tồn tại duy nhất một đường đi sơ cấp $P$ nối $u$ và $v$; ghép cạnh $e$ vào $P$ tạo thành một chu trình $C = P + e$.
  - **Tính duy nhất của chu trình:**
    Giả sử $C'$ là một chu trình sơ cấp bất kỳ của $G$.
    - Vì cây $T$ không chứa chu trình nào, $C'$ không thể nằm hoàn toàn trong $T$, nên $C'$ bắt buộc phải chứa ít nhất một cạnh ngoài $T$. Mà ngoài $T$ chỉ có duy nhất cạnh $e$, nên $C'$ phải đi qua cạnh $e$.
    - Nếu $e$ là khuyên ($u = v$), bất kỳ chu trình sơ cấp nào đi qua khuyên $e$ chỉ có thể là chính $(e)$.
    - Nếu $u \neq v$, phần còn lại $C' - e$ là một đường đi sơ cấp nối $u$ và $v$ nằm hoàn toàn trong cây $T$. Nhưng trong một cây, đường đi sơ cấp nối hai đỉnh $u, v$ là **duy nhất** (chính là $P$). Suy ra $C' - e = P$, tức là $C' = P + e = C$.

  Vậy $G$ có đúng một chu trình. (Điều phải chứng minh).

---

### Câu 7

#### 1. Đề bài
Chứng minh rằng một đồ thị có số cạnh ít hơn số đỉnh sẽ chứa ít nhất là một thành phần liên thông là một cây.

#### 2. Kiến thức sử dụng
- **Số cạnh tối thiểu của đồ thị liên thông và Đặc trưng của cây (`10_ Trees.pdf`; Mục 115, 117):** Mọi đồ thị liên thông $p$ đỉnh có ít nhất $p - 1$ cạnh, và có đúng $p - 1$ cạnh khi và chỉ khi nó là một cây.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đồ thị $G$ có $m < n$, chứng minh tồn tại thành phần liên thông là cây.
- **Hướng tư duy:**
  1. Gọi các thành phần liên thông của $G$ là $G_1, \dots, G_k$ ($k \ge 1$) với số đỉnh $n_i$ và số cạnh $m_i$.
  2. Mỗi $G_i$ liên thông nên $m_i \ge n_i - 1$, và $G_i$ là cây $\iff m_i = n_i - 1$.
  3. Phản chứng: nếu không có thành phần nào là cây, thì mọi $i$ đều có $m_i \ge n_i$. Cộng vế với vế cho tất cả $k$ thành phần được $m \ge n$, mâu thuẫn với $m < n$!
- **Lỗi dễ mất điểm:** Quên nêu điều kiện dấu bằng $m_i = n_i - 1 \iff G_i$ là cây (bởi nếu $m_i \ge n_i - 1$ không kèm lý do "không phải cây thì $m_i \ge n_i$" thì không chứng minh được phản chứng!).

#### 4. Lời giải chuẩn tự luận

Giả sử đồ thị $G = (V, E)$ có $n$ đỉnh, $m$ cạnh thỏa mãn $m < n$ (tức $m \le n - 1$; suy ra $n \ge 1$).

Gọi $G_1, G_2, \dots, G_k$ ($k \ge 1$) là tất cả các thành phần liên thông của $G$, trong đó thành phần $G_i$ có $n_i \ge 1$ đỉnh và $m_i$ cạnh. Ta có:

$$\sum_{i=1}^{k} n_i = n \qquad \text{và} \qquad \sum_{i=1}^{k} m_i = m.$$

Vì mỗi $G_i$ là một đồ thị liên thông gồm $n_i$ đỉnh:
- $G_i$ chứa ít nhất một cây khung gồm $n_i - 1$ cạnh, nên $m_i \ge n_i - 1$.
- Hơn nữa, theo định lý đặc trưng của cây, đồ thị liên thông $n_i$ đỉnh $G_i$ là một cây **khi và chỉ khi** $m_i = n_i - 1$. Do đó, nếu $G_i$ **không phải** là một cây thì bắt buộc $m_i \ge n_i$.

Giả sử phản chứng rằng trong $G$ **không có** thành phần liên thông nào là một cây. Khi đó với mọi $i = 1, 2, \dots, k$, ta đều có:

$$m_i \ge n_i.$$

Cộng các bất đẳng thức trên theo $i$ từ $1$ đến $k$:

$$m = \sum_{i=1}^{k} m_i \ge \sum_{i=1}^{k} n_i = n,$$

mâu thuẫn với giả thiết $m < n$ của đề bài!

Vậy điều giả sử phản chứng sai, suy ra đồ thị $G$ phải chứa ít nhất một thành phần liên thông là một cây. (Điều phải chứng minh).

---

## Phần VII — Đồ Thị Euler, Hamilton & Đồ Thị Phẳng

### Câu 1

#### 1. Đề bài
Chứng minh rằng nếu đồ thị hai phía liên thông $G$ là đồ thị Euler thì nó sẽ có số chẵn cạnh.

#### 2. Kiến thức sử dụng
- **Định nghĩa Đồ thị Euler và Chu trình Euler (`09_EuHam.pdf`; Mục 103–104).**
- **Định nghĩa Đồ thị hai phía (`07_GraphIntro.pdf`; Mục 94).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kết hợp hai tính chất: hai phía ($V = X \sqcup Y$) và Euler (có chu trình đóng đi qua mọi cạnh đúng $1$ lần).
- **Hướng tư duy:**
  1. Nếu $|E| = 0$ thì $0$ là số chẵn. Xét $|E| = m \ge 1$.
  2. Gọi chu trình Euler của $G$ là $C = (v_0, v_1, v_2, \dots, v_m)$ với $v_m = v_0$ (độ dài đúng bằng $m = |E|$ cạnh).
  3. Giả sử $v_0 \in X$. Do mỗi cạnh của đồ thị hai phía nối một đỉnh thuộc $X$ với một đỉnh thuộc $Y$, theo quy nạp $v_i \in X$ nếu $i$ chẵn và $v_i \in Y$ nếu $i$ lẻ.
  4. Vì $v_m = v_0 \in X$ và $X \cap Y = \emptyset$, chỉ số $m$ bắt buộc phải là số chẵn!
- **Lỗi dễ mất điểm:** Chỉ viết "đồ thị hai phía không có chu trình lẻ nên chu trình Euler là chẵn" mà bỏ qua giải thích kỹ tại sao điều này vẫn đúng với một chu trình Euler (vốn có thể lặp lại đỉnh, chỉ không lặp lại cạnh!). Chứng minh bằng chỉ số chẵn/lẻ dọc theo chu trình hoàn toàn miễn nhiễm với việc lặp đỉnh.

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đồ thị hai phía liên thông và là đồ thị Euler, với $m = |E|$ cạnh và hai tập đỉnh phân hoạch $V = X \sqcup Y$ (mọi cạnh đều nối một đỉnh thuộc $X$ với một đỉnh thuộc $Y$).

- Nếu $m = 0$ ($G = K_1$) thì số cạnh bằng $0$ là số chẵn.
- Xét $m \ge 1$. Vì $G$ là đồ thị Euler, $G$ tồn tại một chu trình Euler (hành trình đóng đi qua mỗi cạnh của $G$ đúng $1$ lần), ký hiệu là:

$$C = (v_0, v_1, v_2, \dots, v_m), \qquad \text{với } v_m = v_0.$$

  Số bước chuyển cạnh của $C$ chính bằng tổng số cạnh $m$ của đồ thị $G$.

Không mất tính tổng quát, giả sử đỉnh xuất phát $v_0 \in X$ (nếu $v_0 \in Y$ thì đổi vai trò $X$ và $Y$). Ta chứng minh bằng quy nạp theo $i \in \{0, 1, \dots, m\}$ rằng:
- $v_i \in X$ nếu $i$ chẵn;
- $v_i \in Y$ nếu $i$ lẻ.

Thật vậy:
- Với $i = 0$: $v_0 \in X$ đúng theo giả sử.
- Giả sử mệnh đề đúng với $i \ge 0$. Xét bước chuyển theo cạnh $(v_i, v_{i+1}) \in E$:
  - Nếu $i$ chẵn thì $v_i \in X$. Vì mọi cạnh của đồ thị hai phía đều nối $X$ với $Y$, bắt buộc $v_{i+1} \in Y$ (ứng với $i + 1$ lẻ).
  - Nếu $i$ lẻ thì $v_i \in Y$. Tương ứng đầu mút kia là $v_{i+1} \in X$ (ứng với $i + 1$ chẵn).

Theo nguyên lý quy nạp, khẳng định đúng với mọi $i = 0, 1, \dots, m$.

Vì $C$ là chu trình đóng nên $v_m = v_0 \in X$. Do $X \cap Y = \emptyset$, đỉnh $v_m$ không thể thuộc $Y$, suy ra chỉ số $m$ bắt buộc phải là **số chẵn**.

Vậy $G$ có số chẵn cạnh. (Điều phải chứng minh).

---

### Câu 2

#### 1. Đề bài
Chứng minh mọi đơn đồ thị phẳng đều chứa một đỉnh có bậc không quá $5$.

#### 2. Kiến thức sử dụng
- **Công thức Euler cho đồ thị phẳng liên thông:** $n - m + f = 2$, và hệ quả cho đơn đồ thị phẳng $n \ge 3$: $m \le 3n - 6$.
- **Định lý bắt tay (`07_GraphIntro.pdf`; Mục 78):** $\sum_{v \in V} \deg(v) = 2m$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Định lý nền tảng trong lý thuyết đồ thị phẳng (cơ sở của định lý tô $6$ màu / $5$ màu bản đồ phẳng).
- **Hướng tư duy:**
  1. Nếu $n \le 2$, bậc mọi đỉnh $\le n - 1 \le 1 \le 5$.
  2. Nếu $n \ge 3$: trước hết chứng minh bất đẳng thức $m \le 3n - 6$ cho đơn đồ thị phẳng liên thông $n \ge 3$ (xét trường hợp $f = 1$ là cây $m = n - 1 \le 3n - 6$, và $f \ge 2$ mỗi mặt có biên $\ge 3$ cạnh nên $3f \le 2m \Rightarrow 2 = n - m + f \le n - \frac{m}{3}$).
  3. Nếu $G$ không liên thông: xét từng thành phần liên thông (nếu có thành phần $\le 2$ đỉnh thì có đỉnh bậc $\le 1$; nếu mọi thành phần $\ge 3$ đỉnh thì áp dụng cho một thành phần liên thông bất kỳ).
  4. Phản chứng nếu mọi đỉnh bậc $\ge 6$ thì $2m \ge 6n \Rightarrow m \ge 3n$, mâu thuẫn với $m \le 3n - 6$.
- **Lỗi dễ mất điểm:** Áp dụng thẳng $3f \le 2m$ mà quên trường hợp đồ thị phẳng là cây hoặc có $1$ mặt ($f = 1$, $m < 3$) hoặc quên xử lý trường hợp đồ thị không liên thông (công thức Euler $n - m + f = 2$ chỉ đúng cho đồ thị liên thông!).

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị phẳng gồm $n$ đỉnh và $m$ cạnh.

- **Trường hợp 1 ($n \le 2$):** Trong đơn đồ thị có $n \le 2$ đỉnh, bậc của mỗi đỉnh không vượt quá $n - 1 \le 1 \le 5$. Khẳng định đúng.
- **Trường hợp 2 ($n \ge 3$):**
  Nếu $G$ không liên thông, ta xét một thành phần liên thông $H$ bất kỳ của $G$: nếu $|V(H)| \le 2$ thì mọi đỉnh trong $H$ có bậc $\le 1 \le 5$; nếu $|V(H)| \ge 3$ thì ta chỉ cần chứng minh khẳng định cho đơn đồ thị phẳng liên thông $H$ (vì bậc mỗi đỉnh trong $H$ bằng bậc của nó trong $G$). Do đó không mất tính tổng quát, giả sử $G$ **liên thông** với $n \ge 3$.

  Ta chứng minh bất đẳng thức $m \le 3n - 6$:
  - Nếu $G$ có ít hơn $3$ cạnh (tức $m \le 2$), vì $n \ge 3$ nên $3n - 6 \ge 3 > 2 \ge m$, bất đẳng thức $m \le 3n - 6$ luôn đúng.
  - Nếu $m \ge 3$ và $G$ là cây thì $m = n - 1 \le 3n - 6$ (vì $2n \ge 5$ với $n \ge 3$).
  - Nếu $G$ có ít nhất $1$ chu trình và $m \ge 3$: xét một biểu diễn phẳng của $G$ chia mặt phẳng thành $f \ge 2$ miền (mặt). Vì $G$ là đơn đồ thị (không có khuyên, không có cạnh song song) và có ít nhất $3$ cạnh, biên của mỗi mặt (kể cả mặt ngoài) chứa ít nhất $3$ cạnh. Do mỗi cạnh nằm trên biên của tối đa $2$ mặt (nếu là cạnh cầu thì đóng góp $2$ lần vào biên cùng một mặt), tổng số cạnh đếm theo các mặt thỏa mãn:

$$3f \le 2m \implies f \le \frac{2m}{3}.$$

    Thay vào công thức Euler cho đồ thị phẳng liên thông $n - m + f = 2$:

$$2 = n - m + f \le n - m + \frac{2m}{3} = n - \frac{m}{3} \implies \frac{m}{3} \le n - 2 \implies m \le 3n - 6.$$

  Bây giờ giả sử phản chứng rằng mọi đỉnh của $G$ đều có bậc $\ge 6$. Áp dụng Định lý bắt tay:

$$2m = \sum_{v \in V} \deg(v) \ge 6n \implies m \ge 3n.$$

  Điều này mâu thuẫn với bất đẳng thức $m \le 3n - 6$ vừa chứng minh!

Vậy mọi đơn đồ thị phẳng đều chứa ít nhất một đỉnh có bậc không quá $5$. (Điều phải chứng minh).

---

### Câu 3

#### 1. Đề bài
Chứng minh đồ thị phẳng không quá $11$ đỉnh sẽ chứa một đỉnh có bậc không quá $4$.

#### 2. Kiến thức sử dụng
- **Bất đẳng thức số cạnh đơn đồ thị phẳng ($n \ge 3$):** $m \le 3n - 6$.
- **Định lý bắt tay (`07_GraphIntro.pdf`; Mục 78).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chặn số đỉnh $n \le 11$ vừa khít với ngưỡng $5n/2 \le 3n - 6 \iff n \ge 12$! (Lưu ý xét cho đơn đồ thị phẳng).
- **Hướng tư duy:**
  1. Nếu $n \le 5$, trong đơn đồ thị mọi đỉnh có bậc $\le n - 1 \le 4$.
  2. Nếu $6 \le n \le 11$, giả sử phản chứng mọi đỉnh của $G$ đều có bậc $\ge 5$.
  3. Từ Định lý bắt tay suy ra $2m \ge 5n \implies m \ge \dfrac{5n}{2}$.
  4. Mặt khác, chứng minh với đơn đồ thị phẳng $n \ge 3$ (kể cả không liên thông) luôn có $m \le 3n - 6$ (hoặc xét $1$ thành phần liên thông có $\ge 6$ đỉnh vì nếu có thành phần $\le 5$ đỉnh thì trong thành phần đó mọi đỉnh đều bậc $\le 4$!).
  5. Kết hợp $\dfrac{5n}{2} \le m \le 3n - 6 \implies n \ge 12$, mâu thuẫn với $n \le 11$!
- **Lỗi dễ mất điểm:** Quên nêu giả thiết đơn đồ thị (nếu cho phép cạnh song song thì $K_2$ nối $5$ cạnh song song chỉ có $2$ đỉnh mà bậc $5$!), hoặc quên xử lý trường hợp đồ thị không liên thông.

#### 4. Lời giải chuẩn tự luận

*(Theo ngữ cảnh chuẩn cùng Câu 2 và Câu 4, ở đây xét đơn đồ thị phẳng $G = (V, E)$ có $n \le 11$ đỉnh và $m$ cạnh).*

- **Trường hợp 1 ($n \le 5$):** Vì $G$ là đơn đồ thị, bậc của mỗi đỉnh không vượt quá $n - 1 \le 4$. Khẳng định đúng.
- **Trường hợp 2 ($6 \le n \le 11$):**
  Giả sử phản chứng rằng mọi đỉnh của $G$ đều có bậc $\ge 5$.
  - Khi đó mọi thành phần liên thông của $G$ đều phải có ít nhất $6$ đỉnh (vì một thành phần có $p \le 5$ đỉnh thì mọi đỉnh trong đó có bậc $\le p - 1 \le 4$).
  - Chọn một thành phần liên thông $H$ bất kỳ của $G$, gọi số đỉnh và số cạnh của $H$ là $n_H$ và $m_H$. Ta có $6 \le n_H \le n \le 11$, và bậc mỗi đỉnh trong $H$ chính là bậc của nó trong $G$ nên $\deg_H(v) \ge 5$ với mọi $v \in V(H)$.
  - Áp dụng Định lý bắt tay cho đồ thị $H$:

$$2m_H = \sum_{v \in V(H)} \deg_H(v) \ge 5 n_H \implies m_H \ge \frac{5 n_H}{2}.$$

  - Mặt khác, vì $H$ là đơn đồ thị phẳng liên thông với $n_H \ge 6 \ge 3$, theo kết quả chứng minh ở Câu 2 Phần VII, ta có:

$$m_H \le 3 n_H - 6.$$

  - Kết hợp hai bất đẳng thức trên:

$$\frac{5 n_H}{2} \le m_H \le 3 n_H - 6 \implies 5 n_H \le 6 n_H - 12 \implies n_H \ge 12.$$

  Điều này mâu thuẫn với $n_H \le n \le 11$!

Vậy giả sử phản chứng sai, suy ra đồ thị phẳng có không quá $11$ đỉnh luôn chứa ít nhất một đỉnh có bậc không quá $4$. (Điều phải chứng minh).

---

### Câu 4

#### 1. Đề bài
Chứng minh đồ thị phẳng hai phía sẽ chứa một đỉnh có bậc không quá $3$.

#### 2. Kiến thức sử dụng
- **Đồ thị hai phía không chứa chu trình độ dài lẻ (đặc biệt không có $C_3$, nên chu trình ngắn nhất có độ dài $\ge 4$).**
- **Công thức Euler cho đồ thị phẳng liên thông ($n - m + f = 2$) và bất đẳng thức $m \le 2n - 4$ cho đơn đồ thị phẳng hai phía ($n \ge 3$).**
- **Định lý bắt tay (`07_GraphIntro.pdf`; Mục 78).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bất đẳng thức mạnh hơn của đồ thị phẳng khi không có tam giác ($C_3$-free / hai phía): $m \le 2n - 4$.
- **Hướng tư duy:**
  1. Xét đơn đồ thị phẳng hai phía $G$ ($n$ đỉnh). Nếu $n \le 4$ thì bậc mọi đỉnh $\le n - 1 \le 3$.
  2. Nếu $n \ge 5$: phản chứng mọi đỉnh đều có bậc $\ge 4$. Lấy một thành phần liên thông $H$ bất kỳ ($n_H \ge 5 \ge 3$).
  3. Chứng minh $m_H \le 2 n_H - 4$: nếu $H$ là cây thì $m_H = n_H - 1 \le 2n_H - 4$ (đúng với $n_H \ge 3$); nếu $H$ có chu trình ($f \ge 2$) thì vì $H$ là đơn đồ thị hai phía (không khuyên, không cạnh song song, không có $C_3$), mọi mặt đều có biên $\ge 4$ cạnh $\Rightarrow 4f \le 2m_H \Rightarrow f \le m_H / 2$. Thay vào $n_H - m_H + f = 2$ được $m_H \le 2n_H - 4$.
  4. Mặt khác $\deg_H(v) \ge 4 \implies 2m_H \ge 4n_H \implies m_H \ge 2n_H$, mâu thuẫn với $m_H \le 2n_H - 4$!
- **Lỗi dễ mất điểm:** Quên chứng minh $m \le 2n - 4$ từ công thức Euler (hoặc viết nhầm $m \le 3n - 6$ thì chỉ suy ra được $\delta \le 5$, không suy ra được $\delta \le 3$!).

#### 4. Lời giải chuẩn tự luận

*(Xét đơn đồ thị phẳng hai phía $G = (V, E)$ gồm $n$ đỉnh và $m$ cạnh).*

- **Trường hợp 1 ($n \le 4$):** Trong đơn đồ thị có tối đa $4$ đỉnh, bậc của mỗi đỉnh không vượt quá $n - 1 \le 3$. Khẳng định đúng.
- **Trường hợp 2 ($n \ge 5$):**
  Giả sử phản chứng rằng mọi đỉnh của $G$ đều có bậc $\ge 4$.
  - Chọn một thành phần liên thông $H$ bất kỳ của $G$, có $n_H$ đỉnh và $m_H$ cạnh. Do mọi đỉnh đều có bậc $\ge 4$, thành phần $H$ có $n_H \ge 5 \ge 3$ đỉnh (thực tế một đồ thị hai phía có bậc tối thiểu $\ge 4$ phải có ít nhất $4 + 4 = 8$ đỉnh).
  - Ta chứng minh bất đẳng thức $m_H \le 2 n_H - 4$:
    - Nếu $H$ là cây (không có chu trình): $m_H = n_H - 1$. Với $n_H \ge 3$, ta có $n_H - 1 \le 2n_H - 4 \iff n_H \ge 3$ (đúng).
    - Nếu $H$ có chu trình: xét biểu diễn phẳng của $H$ chia mặt phẳng thành $f \ge 2$ mặt. Vì $H$ là đơn đồ thị hai phía nên $H$ không có khuyên (độ dài $1$), không có cạnh song song (độ dài $2$) và không chứa chu trình độ dài $3$ (chu trình lẻ). Do đó, chu trình ngắn nhất trong $H$ có độ dài $\ge 4$, kéo theo biên của **mỗi mặt** trong biểu diễn phẳng của $H$ phải gồm ít nhất $4$ cạnh.
      Đếm tổng số cạnh trên biên của tất cả $f$ mặt (mỗi cạnh thuộc biên của tối đa $2$ mặt):

$$4f \le 2m_H \implies f \le \frac{m_H}{2}.$$

      Thay vào công thức Euler $n_H - m_H + f = 2$:

$$2 = n_H - m_H + f \le n_H - m_H + \frac{m_H}{2} = n_H - \frac{m_H}{2} \implies m_H \le 2n_H - 4.$$

  - Mặt khác, vì mọi đỉnh trong $H$ đều có bậc $\ge 4$, áp dụng Định lý bắt tay cho $H$:

$$2m_H = \sum_{v \in V(H)} \deg_H(v) \ge 4 n_H \implies m_H \ge 2 n_H.$$

  - Hai bất đẳng thức $m_H \ge 2 n_H$ và $m_H \le 2 n_H - 4$ mâu thuẫn nhau!

Vậy giả sử phản chứng sai, suy ra mọi đơn đồ thị phẳng hai phía đều chứa ít nhất một đỉnh có bậc không quá $3$. (Điều phải chứng minh).

---

### Câu 5

#### 1. Đề bài
Tìm điều kiện cần và đủ của $n$ để $K_{n,n}$ là đồ thị Hamilton.

#### 2. Kiến thức sử dụng
- **Đồ thị Hamilton và Chu trình Hamilton (`09_EuHam.pdf`; Mục 109).**
- **Đồ thị hai phía đầy đủ $K_{n,n}$ (`07_GraphIntro.pdf`; Mục 94) và Định lý Dirac (`09_EuHam.pdf`; Mục 111).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra $K_{n,n}$ với $n = 1$ (bị loại vì chỉ có $2$ đỉnh, không tạo được chu trình sơ cấp) và $n \ge 2$ (luôn có chu trình Hamilton tường minh).
- **Hướng tư duy:**
  1. Phát biểu điều kiện cần và đủ: $n \ge 2$ ($n \in \mathbb{N}$).
  2. *Điều kiện cần:* Nếu $n = 1$ thì $K_{1,1} \cong K_2$ chỉ có $2$ đỉnh và $1$ cạnh, không tồn tại chu trình nào (chu trình sơ cấp trong đơn đồ thị phải có $\ge 3$ đỉnh); nên bắt buộc $n \ge 2$.
  3. *Điều kiện đủ:* Với $n \ge 2$, chỉ ra trực tiếp một chu trình Hamilton $(x_1, y_1, x_2, y_2, \dots, x_n, y_n, x_1)$ đi qua toàn bộ $2n$ đỉnh đúng $1$ lần; đồng thời có thể đối chiếu nhanh qua Định lý Dirac ($|V| = 2n \ge 4 \ge 3$ và mọi đỉnh có bậc $n = |V|/2$).
- **Lỗi dễ mất điểm:** Quên loại $n = 1$ (cho rằng mọi $n \ge 1$ đều thỏa mãn vì áp dụng nhầm Định lý Dirac mà quên kiểm tra giả thiết $|V| \ge 3$ của Định lý Dirac!).

#### 4. Lời giải chuẩn tự luận

Điều kiện cần và đủ của $n$ ($n \in \mathbb{Z}^+$) để đồ thị hai phía đầy đủ $K_{n,n}$ là đồ thị Hamilton là:

$$n \ge 2.$$

*(Chứng minh chi tiết:)*

Gọi hai tập đỉnh phân hoạch của $K_{n,n}$ là $X = \{x_1, x_2, \dots, x_n\}$ và $Y = \{y_1, y_2, \dots, y_n\}$, tổng cộng có $2n$ đỉnh và mọi cặp $(x_i, y_j) \in X \times Y$ đều được nối bởi một cạnh.

1. **Điều kiện cần ($K_{n,n}$ là đồ thị Hamilton $\implies n \ge 2$):**
   - Trong đơn đồ thị vô hướng, một chu trình sơ cấp phải đi qua ít nhất $3$ đỉnh phân biệt và $3$ cạnh.
   - Nếu $n = 1$: đồ thị $K_{1,1}$ chỉ gồm $2$ đỉnh $x_1, y_1$ và $1$ cạnh duy nhất $(x_1, y_1)$, nên không tồn tại bất kỳ chu trình nào. Do đó $K_{1,1}$ không phải là đồ thị Hamilton.
   - (Nếu $n = 0$: đồ thị rỗng không có đỉnh).
   Vậy điều kiện cần là $n \ge 2$.

2. **Điều kiện đủ ($n \ge 2 \implies K_{n,n}$ là đồ thị Hamilton):**
   Với mọi $n \ge 2$, ta chỉ ra trực tiếp một chu trình Hamilton của $K_{n,n}$ như sau:

$$C = (x_1, y_1, x_2, y_2, \dots, x_n, y_n, x_1).$$

   Kiểm tra tính hợp lệ của $C$:
   - Độ dài của $C$ là $2n \ge 4 \ge 3$.
   - Tất cả các cạnh $(x_i, y_i)$ ($1 \le i \le n$), $(y_i, x_{i+1})$ ($1 \le i \le n - 1$) và $(y_n, x_1)$ đều tồn tại trong $K_{n,n}$ (vì mỗi cạnh nối một đỉnh trong $X$ với một đỉnh trong $Y$) và đôi một phân biệt.
   - Chu trình $C$ đi qua đủ toàn bộ $2n$ đỉnh $\{x_1, \dots, x_n, y_1, \dots, y_n\}$, mỗi đỉnh đúng $1$ lần trước khi quay về đỉnh xuất phát $x_1$.

   *(Ngoài ra, cũng có thể áp dụng Định lý Dirac: $K_{n,n}$ là đơn đồ thị có $N = 2n \ge 4 \ge 3$ đỉnh và mọi đỉnh đều có bậc $n = \dfrac{N}{2} \ge \dfrac{N}{2}$, nên $K_{n,n}$ là đồ thị Hamilton).*

Vậy $K_{n,n}$ là đồ thị Hamilton khi và chỉ khi $n \ge 2$.

---

### Câu 6

#### 1. Đề bài
Cho đồ thị $G$ có $2m$ đỉnh bậc lẻ. Chứng minh rằng một chu trình chứa tất cả các cạnh của đồ thị sẽ chứa $m$ cạnh lặp lại hơn một lần.

#### 2. Kiến thức sử dụng
- **Định lý bắt tay (`07_GraphIntro.pdf`; Mục 78–79) và điều kiện cần của đồ thị Euler (`09_EuHam.pdf`; Mục 105):** Trong đồ thị có chu trình Euler (hành trình đóng đi qua mỗi cạnh đúng $1$ lần), mọi đỉnh đều có bậc chẵn.
- **Kỹ thuật nhân bản cạnh tạo đa đồ thị Euler (cơ sở của bài toán Người đưa thư Trung Hoa — Chinese Postman Problem).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Một hành trình đóng (chu trình theo nghĩa rộng, được phép đi qua một cạnh nhiều lần) phủ toàn bộ cạnh của $G$ có $2m$ đỉnh bậc lẻ $\to$ chứng minh có ít nhất $m$ cạnh của $G$ bị đi qua $> 1$ lần.
- **Hướng tư duy:**
  1. Nếu $W$ là một hành trình đóng chứa mọi cạnh của $G$, gọi $k_e \ge 1$ là số lần $W$ đi qua cạnh $e \in E(G)$.
  2. Dựng đa đồ thị $G^*$ từ $G$ bằng cách thay mỗi cạnh $e$ bởi $k_e$ cạnh song song. Khi đó $W$ là một chu trình Euler của $G^*$, suy ra **mọi đỉnh trong $G^*$ đều có bậc chẵn**!
  3. Tại mỗi đỉnh $v \in V(G)$, ta có $\deg_{G^*}(v) = \deg_G(v) + \sum_{e \ni v} (k_e - 1)$ (với khuyên đóng góp $2$). Để tổng này chẵn tại mỗi đỉnh bậc lẻ trong $2m$ đỉnh bậc lẻ của $G$, tổng $\sum_{e \ni v} (k_e - 1)$ phải là số lẻ!
  4. Xét tập $F = \{e \in E(G) \mid k_e \text{ chẵn}\}$ (tức $k_e - 1$ lẻ, do $k_e \ge 1$ chẵn nên chắc chắn $k_e \ge 2$, tức là những cạnh **lặp lại hơn một lần**!). Chứng minh đồ thị con $H = (V, F)$ có bậc lẻ tại đúng $2m$ đỉnh bậc lẻ của $G$, từ đó dùng Định lý bắt tay trên $H$ suy ra $|F| \ge m$.
- **Lỗi dễ mất điểm:** Chỉ cộng tổng số lần dư $\sum (k_e - 1) \ge m$ mà không chứng minh được có ít nhất $m$ *cạnh phân biệt* được lặp lại hơn $1$ lần (vì một cạnh đi qua $3$ lần đóng góp $k_e - 1 = 2$ vào tổng dư nhưng chỉ là $1$ cạnh phân biệt!). Cách xét tập $F = \{e \in E(G) \mid k_e \text{ chẵn}\}$ giải quyết triệt để vấn đề này!

#### 4. Lời giải chuẩn tự luận

*(Ở đây "chu trình chứa tất cả các cạnh" được hiểu là một hành trình đóng $W$ đi qua mỗi cạnh $e \in E(G)$ ít nhất $1$ lần, và ta chứng minh $W$ chứa ít nhất $m$ cạnh phân biệt của $G$ được lặp lại hơn một lần).*

Gọi $k_e \ge 1$ là số lần hành trình đóng $W$ đi qua cạnh $e \in E(G)$.

Xây dựng đa đồ thị $G^*$ trên cùng tập đỉnh $V(G)$ bằng cách mỗi cạnh $e \in E(G)$ được lấy đúng $k_e$ bản sao (song song nhau). Khi đó hành trình đóng $W$ đi qua mỗi cạnh của $G^*$ đúng $1$ lần, tức là $W$ trở thành một chu trình Euler của $G^*$.

Theo điều kiện cần của đồ thị có chu trình Euler (mỗi lần hành trình đóng đi vào một đỉnh bằng $1$ cạnh thì phải đi ra khỏi đỉnh đó bằng $1$ cạnh khác, kể cả điểm xuất phát/kết thúc), **mọi đỉnh trong $G^*$ đều phải có bậc chẵn**:

$$\deg_{G^*}(v) \equiv 0 \pmod{2} \qquad \forall v \in V(G).$$

Mặt khác, xét tập hợp các cạnh của $G$ có số lần đi qua là **số chẵn**:

$$F = \{e \in E(G) \mid k_e \text{ là số chẵn}\}.$$

Lưu ý rằng vì $k_e \ge 1$ và $k_e$ chẵn, nên mọi cạnh $e \in F$ đều thỏa mãn $k_e \ge 2$, tức là $e$ là cạnh **bị lặp lại hơn một lần** trong $W$.

Xét đồ thị con $H = (V(G), F)$ của $G$ (mỗi cạnh trong $F$ chỉ tính $1$ lần). Với mỗi đỉnh $v \in V(G)$, gọi $I(v, e) \in \{0, 1, 2\}$ là số lần đầu mút của $e$ chạm vào $v$ ($1$ nếu $e$ là cạnh thường nối tới $v$, $2$ nếu $e$ là khuyên tại $v$). Khi đó:

$$\deg_{G^*}(v) = \sum_{e \in E(G)} k_e \cdot I(v, e) = \sum_{e \in E(G) \setminus F} k_e \cdot I(v, e) + \sum_{e \in F} k_e \cdot I(v, e).$$

Xét đồng dư theo modulo $2$:
- Với $e \in F$: $k_e$ chẵn $\implies k_e \equiv 0 \pmod{2}$; đồng thời $I(v, e) \equiv 1 \pmod{2}$ (nếu là cạnh thường tại $v$) hoặc $0 \pmod{2}$ (nếu là khuyên).
- Với $e \notin F$: $k_e$ lẻ $\implies k_e \equiv 1 \pmod{2}$.
- Tổng $\deg_G(v) = \sum_{e \in E(G)} I(v, e) = \sum_{e \notin F} I(v, e) + \sum_{e \in F} I(v, e)$, còn $\deg_H(v) = \sum_{e \in F} I(v, e)$.

Do đó:

$$\deg_{G^*}(v) \equiv \sum_{e \notin F} I(v, e) \equiv \deg_G(v) - \deg_H(v) \pmod{2}.$$

Vì $\deg_{G^*}(v) \equiv 0 \pmod{2}$ với mọi $v \in V(G)$, ta suy ra:

$$\deg_H(v) \equiv \deg_G(v) \pmod{2} \qquad \forall v \in V(G).$$

Nói cách khác, cả $2m$ đỉnh bậc lẻ của $G$ đều là **đỉnh bậc lẻ** trong đồ thị $H$, suy ra bậc của mỗi đỉnh trong số $2m$ đỉnh đó ở đồ thị $H$ đều phải $\ge 1$. (Đồng thời mọi khuyên trong $H$ chỉ đóng góp bậc chẵn là $2$, nên thực tế mỗi đỉnh bậc lẻ của $G$ phải kề với ít nhất $1$ cạnh không phải khuyên trong $F$).

Áp dụng Định lý bắt tay cho đồ thị $H = (V(G), F)$:

$$2|F| = \sum_{v \in V(G)} \deg_H(v) \ge \sum_{v:\; \deg_G(v)\text{ lẻ}} \deg_H(v) \ge 2m \cdot 1 = 2m \implies |F| \ge m.$$

Vậy hành trình đóng $W$ phải chứa ít nhất $m$ cạnh phân biệt của $G$ được lặp lại hơn một lần. (Điều phải chứng minh).

---

### Câu 7

#### 1. Đề bài
Cho đơn đồ thị $G$ có ít nhất $11$ đỉnh, chứng minh rằng $G$ hoặc đồ thị bù của nó không phải là đồ thị phẳng.

#### 2. Kiến thức sử dụng
- **Định nghĩa đồ thị bù $\overline{G}$** (đã nêu ở đầu đề thi và `07_GraphIntro.pdf`, Mục 92): $|E(G)| + |E(\overline{G})| = \binom{n}{2}$.
- **Bất đẳng thức số cạnh của đơn đồ thị phẳng $n \ge 3$ đỉnh:** $m \le 3n - 6$ (hệ quả công thức Euler).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Số cạnh tổng cộng của $G$ và $\overline{G}$ là $\frac{n(n-1)}{2}$ (bậc $2$ theo $n$), trong khi tổng số cạnh tối đa của hai đồ thị phẳng $n$ đỉnh chỉ là $2(3n - 6) = 6n - 12$ (bậc $1$ theo $n$). Tại $n = 11$: $\binom{11}{2} = 55 > 54 = 2(3 \cdot 11 - 6)$!
- **Hướng tư duy:**
  1. Trước hết chứng minh rằng bất đẳng thức $m \le 3n - 6$ đúng cho mọi đơn đồ thị phẳng $n \ge 3$ đỉnh kể cả khi đồ thị không liên thông (nếu có $k \ge 1$ thành phần liên thông, có thể nối thêm $k - 1$ cạnh giữa các thành phần liên thông để được đơn đồ thị phẳng liên thông $n$ đỉnh có $m + k - 1 \le 3n - 6$, nên $m \le 3n - 6$).
  2. Giả sử phản chứng cả $G$ và $\overline{G}$ đều là đơn đồ thị phẳng với $n \ge 11$.
  3. Cộng hai bất đẳng thức $|E(G)| \le 3n - 6$ và $|E(\overline{G})| \le 3n - 6$, so sánh với $\frac{n(n - 1)}{2}$: thu được $n^2 - 13n + 24 \le 0$, vô lý với $n \ge 11$ vì $n^2 - 13n + 24 = (n - 11)(n - 2) + 2 \ge 2 > 0$.
- **Lỗi dễ mất điểm:** Áp dụng công thức $m \le 3n - 6$ cho $G$ và $\overline{G}$ mà không giải thích tại sao bất đẳng thức đó vẫn đúng khi $G$ hoặc $\overline{G}$ *không liên thông*.

#### 4. Lời giải chuẩn tự luận

Gọi $n = |V(G)| \ge 11$ là số đỉnh của đơn đồ thị $G$, và $\overline{G}$ là đồ thị bù của $G$.

1. **Nhắc lại và mở rộng bất đẳng thức số cạnh cho đơn đồ thị phẳng bất kỳ ($n \ge 3$):**
   Mọi đơn đồ thị phẳng $H$ gồm $n \ge 3$ đỉnh (kể cả khi $H$ không liên thông) đều có số cạnh thỏa mãn:

$$|E(H)| \le 3n - 6.$$

   *Giải thích:* Nếu $H$ có $k \ge 2$ thành phần liên thông, ta luôn có thể chọn lần lượt $1$ đỉnh ở thành phần này nối với $1$ đỉnh ở thành phần khác trong biểu diễn phẳng của $H$ (vì luôn chọn được các đỉnh nằm trên biên mặt ngoài của mỗi thành phần để nối mà không làm các cạnh cắt nhau) bằng $k - 1$ cạnh để thu được một đơn đồ thị phẳng liên thông $H'$ gồm $n$ đỉnh và $|E(H)| + (k - 1)$ cạnh. Áp dụng kết quả Câu 2 Phần VII cho $H'$:

$$|E(H)| \le |E(H)| + k - 1 = |E(H')| \le 3n - 6.$$

2. **Chứng minh bằng phản chứng:**
   Giả sử cả $G$ và $\overline{G}$ đều là đồ thị phẳng. Vì $n \ge 11 \ge 3$, áp dụng bất đẳng thức trên cho cả hai đơn đồ thị phẳng $G$ và $\overline{G}$ ta có:

$$|E(G)| \le 3n - 6 \qquad \text{và} \qquad |E(\overline{G})| \le 3n - 6.$$

   Cộng vế với vế hai bất đẳng thức này:

$$|E(G)| + |E(\overline{G})| \le 2(3n - 6) = 6n - 12.$$

   Mặt khác, theo định nghĩa đồ thị bù, hai tập cạnh $E(G)$ và $E(\overline{G})$ tạo thành một phân hoạch của tập tất cả $\binom{n}{2}$ cặp đỉnh phân biệt trong $V(G)$, nên:

$$|E(G)| + |E(\overline{G})| = \binom{n}{2} = \frac{n(n - 1)}{2}.$$

   Từ đó suy ra:

$$\frac{n(n - 1)}{2} \le 6n - 12 \iff n^2 - n \le 12n - 24 \iff n^2 - 13n + 24 \le 0.$$

   Tuy nhiên, ta phân tích vế trái thành:

$$n^2 - 13n + 24 = (n - 11)(n - 2) + 2.$$

   Với mọi $n \ge 11$, ta có $n - 11 \ge 0$ và $n - 2 \ge 9 > 0$, suy ra:

$$n^2 - 13n + 24 \ge 0 \cdot 9 + 2 = 2 > 0,$$

   mâu thuẫn với $n^2 - 13n + 24 \le 0$! (Ví dụ ngay tại $n = 11$: $\binom{11}{2} = 55 > 54 = 2(3 \cdot 11 - 6)$).

Vậy điều giả sử phản chứng sai, chứng tỏ $G$ hoặc $\overline{G}$ không phải là đồ thị phẳng. (Điều phải chứng minh).
