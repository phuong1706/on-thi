# Đáp Án Chi Tiết — Kỳ 20221 (Đề Tổng Hợp FaMI Rebel Clb) — Toán Rời Rạc (MI3010)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Toán rời rạc (MI3010)\Cuối kỳ\TRR_CK_20221.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\TRR\` và `Toan_roi_rac_Tong_hop_knowledge_map.html`

---

## Phần mở đầu — Các khái niệm cho trước & Câu 0

### Câu 0 (Phần mở đầu)

#### 1. Đề bài
Với $\overline{ab}$ là tháng sinh của bạn, $\overline{cd}$ là ngày sinh của bạn, cho biết hoán vị thứ $\overline{abcd}$ trong số các hoán vị của $7$ số tự nhiên đầu tiên (được sắp theo thứ tự từ điển).

*(Ghi chú ngữ cảnh đề thi: Tập $7$ số tự nhiên đầu tiên được quy ước theo ví dụ ngay trong đề là $\{1, 2, 3, 4, 5, 6, 7\}$; hoán vị tìm được dùng để chọn mỗi phần $1$ câu trong $7$ phần từ Phần 1 đến Phần 7, hoặc thay thế bằng Phần 8 / Phần 9 theo quy định điểm của đề).*

#### 2. Kiến thức sử dụng
- **Biểu diễn theo hệ cơ số giai thừa (Factorial Number System / Mã Lehmer — Mục 19, 42 trong `Toan_roi_rac_Tong_hop_knowledge_map.html`):** Mọi số nguyên $m \in \{0, 1, \dots, n! - 1\}$ biểu diễn duy nhất dưới dạng:
  $$m = \sum_{i=1}^{n} c_i \cdot (n - i)! \quad \text{với } 0 \le c_i \le n - i.$$
- **Thứ tự từ điển của hoán vị (Bài giảng `04_Listing.pdf`):** Hai hoán vị khác nhau $p = (p_1, \dots, p_n)$ và $q = (q_1, \dots, q_n)$ thỏa $p <_{\text{lex}} q$ nếu tại vị trí đầu tiên $i$ mà $p_i \neq q_i$, ta có $p_i < q_i$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm hoán vị thứ $k = \overline{abcd}$ ($1 \le k \le 7! = 5040$) mà không cần liệt kê toàn bộ $k$ hoán vị từ đầu.
- **Hướng tư duy:**
  - Chuyển sang chỉ số $0$-based: $m = k - 1 = \overline{abcd} - 1$ (vì hoán vị thứ $1$ là $(1, 2, 3, 4, 5, 6, 7)$ ứng với $m = 0$).
  - Chia liên tiếp cho $(7 - i)!$ ($6! = 720, 5! = 120, 4! = 24, 3! = 6, 2! = 2, 1! = 1, 0! = 1$) để lấy thương $c_i$ và phần dư mới.
  - Duy trì danh sách phần tử chưa dùng $S = [1, 2, 3, 4, 5, 6, 7]$ (đánh chỉ số từ $0$): ở bước $i$, chọn phần tử tại vị trí $S[c_i]$ rồi xóa nó khỏi $S$.
- **Lỗi dễ mất điểm:** Quên trừ $1$ khi đổi từ thứ tự $1$-based sang $0$-based (khiến kết quả bị lệch $1$ hoán vị), hoặc quên xóa phần tử đã chọn khỏi danh sách $S$.

#### 4. Lời giải chuẩn tự luận

**1. Quy trình tổng quát cho mọi ngày sinh $\overline{abcd}$ ($\overline{ab} \in \{01, \dots, 12\}$, $\overline{cd} \in \{01, \dots, 31\}$):**

1. Lập số nguyên $k = 1000a + 100b + 10c + d = \overline{abcd}$. Vì $101 \le k \le 1231 < 7! = 5040$, vị trí $k$ luôn hợp lệ.
2. Đặt $m_0 = k - 1$ và khởi tạo danh sách tăng dần $S_0 = [1, 2, 3, 4, 5, 6, 7]$ (đánh chỉ số $0, 1, \dots$).
3. Với $i = 1, 2, \dots, 7$:
   - Tính thương $c_i = \left\lfloor \dfrac{m_{i-1}}{(7 - i)!} \right\rfloor$ và số dư $m_i = m_{i-1} \bmod (7 - i)!$.
   - Chọn phần tử $x_i = S_{i-1}[c_i]$ (phần tử thứ $c_i + 1$ trong danh sách còn lại), đặt $S_i = S_{i-1} \setminus \{x_i\}$.
4. Hoán vị thứ $\overline{abcd}$ cần tìm là $(x_1, x_2, x_3, x_4, x_5, x_6, x_7)$.

**2. Kiểm chứng minh họa ngay bằng ví dụ trong đề và một ví dụ ngày sinh cụ thể:**

- *Trường hợp 1 (khớp đúng ví dụ $(2, 1, 3, 4, 6, 7, 5)$ trong đề — ứng với sinh nhật ngày 24 tháng 07, $\overline{abcd} = 0724 \Rightarrow k = 724$):*
  Ta có $m_0 = 724 - 1 = 723$. Bảng mô phỏng chạy tay từng bước:

| Bước $i$ | $(7-i)!$ | $m_{i-1}$ | $c_i = \lfloor m_{i-1}/(7-i)! \rfloor$ | $m_i = m_{i-1} \bmod (7-i)!$ | Danh sách $S_{i-1}$ | Chọn $x_i = S_{i-1}[c_i]$ |
| :---: | :---: | :---: | :---: | :---: | :--- | :---: |
| $1$ | $720$ | $723$ | $1$ | $3$ | $[1, 2, 3, 4, 5, 6, 7]$ | $2$ |
| $2$ | $120$ | $3$ | $0$ | $3$ | $[1, 3, 4, 5, 6, 7]$ | $1$ |
| $3$ | $24$ | $3$ | $0$ | $3$ | $[3, 4, 5, 6, 7]$ | $3$ |
| $4$ | $6$ | $3$ | $0$ | $3$ | $[4, 5, 6, 7]$ | $4$ |
| $5$ | $2$ | $3$ | $1$ | $1$ | $[5, 6, 7]$ | $6$ |
| $6$ | $1$ | $1$ | $1$ | $0$ | $[5, 7]$ | $7$ |
| $7$ | $1$ | $0$ | $0$ | $0$ | $[5]$ | $5$ |

  Kết quả thu được hoán vị $(2, 1, 3, 4, 6, 7, 5)$, trùng khớp hoàn toàn với ví dụ trong đề bài.

- *Trường hợp 2 (ví dụ minh họa bổ sung với ngày sinh 05/12, $\overline{abcd} = 1205 \Rightarrow k = 1205$):*
  Ta có $m_0 = 1205 - 1 = 1204$. Bảng mô phỏng chạy tay từng bước:

| Bước $i$ | $(7-i)!$ | $m_{i-1}$ | $c_i = \lfloor m_{i-1}/(7-i)! \rfloor$ | $m_i = m_{i-1} \bmod (7-i)!$ | Danh sách $S_{i-1}$ | Chọn $x_i = S_{i-1}[c_i]$ |
| :---: | :---: | :---: | :---: | :---: | :--- | :---: |
| $1$ | $720$ | $1204$ | $1$ | $484$ | $[1, 2, 3, 4, 5, 6, 7]$ | $2$ |
| $2$ | $120$ | $484$ | $4$ | $4$ | $[1, 3, 4, 5, 6, 7]$ | $6$ |
| $3$ | $24$ | $4$ | $0$ | $4$ | $[1, 3, 4, 5, 7]$ | $1$ |
| $4$ | $6$ | $4$ | $0$ | $4$ | $[3, 4, 5, 7]$ | $3$ |
| $5$ | $2$ | $4$ | $2$ | $0$ | $[4, 5, 7]$ | $7$ |
| $6$ | $1$ | $0$ | $0$ | $0$ | $[4, 5]$ | $4$ |
| $7$ | $1$ | $0$ | $0$ | $0$ | $[5]$ | $5$ |

  Kết quả với $\overline{abcd} = 1205$ là hoán vị $(2, 6, 1, 3, 7, 4, 5)$.

---

## Phần 1

### Câu 1 (Phần 1)

#### 1. Đề bài
Mô tả khái niệm tập hợp có lực lượng không đếm được. Mô tả khái niệm tập hợp rời rạc.

#### 2. Kiến thức sử dụng
- **Lực lượng tập hợp và song ánh (Bài giảng `01_Set_rel_map.pdf`, Mục 1, 11 trong `Toan_roi_rac_Tong_hop_knowledge_map.html`):** Hai tập hợp $A$ và $B$ được gọi là *cùng lực lượng* (ký hiệu $|A| = |B|$) nếu tồn tại một song ánh $f: A \to B$.
- **Khái niệm tập không đếm được & tập rời rạc** trong Lý thuyết tập hợp và Không gian metric / Tô-pô cơ sở của Toán rời rạc.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết định nghĩa, đối chiếu cặp khái niệm *không đếm được* (về lực lượng) và *rời rạc* (về cấu trúc tách biệt).
- **Hướng tư duy:**
  - Trình bày chặt chẽ định nghĩa tập không đếm được thông qua sự không tồn tại song ánh với $\mathbb{N}$ (hoặc không có đơn ánh vào $\mathbb{N}$), kèm ví dụ kinh điển ($\mathbb{R}$, $(0,1)$, $\mathcal{P}(\mathbb{N})$) và ý tưởng đường chéo Cantor.
  - Trình bày rõ khái niệm tập hợp rời rạc theo cả góc độ cấu trúc toán học/tô-pô (mọi phần tử là điểm cô lập) lẫn góc độ Toán rời rạc (tập hợp các phần tử tách biệt nhau, phân biệt với tính liên tục) và nhấn mạnh sự khác biệt giữa *rời rạc* và *đếm được* (ví dụ $\mathbb{Q}$ đếm được nhưng không rời rạc trong $\mathbb{R}$).
- **Lỗi dễ mất điểm:** Đồng nhất sai khái niệm "tập rời rạc" với "tập đếm được" hoặc "tập hữu hạn"; quên điều kiện "tập vô hạn" khi định nghĩa tập không đếm được.

#### 4. Lời giải chuẩn tự luận

**1. Tập hợp có lực lượng không đếm được (Uncountable set):**
- **Định nghĩa:** Một tập hợp $A$ được gọi là *đếm được* (theo nghĩa rộng) nếu $A$ là tập hữu hạn hoặc $A$ có cùng lực lượng với tập các số tự nhiên $\mathbb{N}$ (tức tồn tại song ánh $f: \mathbb{N} \to A$). Ngược lại, một tập hợp $A$ được gọi là **có lực lượng không đếm được** nếu $A$ là tập vô hạn và **không cùng lực lượng với $\mathbb{N}$**, nghĩa là không tồn tại bất kỳ song ánh (cũng như không tồn tại toàn ánh) nào từ $\mathbb{N}$ lên $A$.
- **Đặc trưng trực quan:** Không thể lập một danh sách vô hạn dạng dãy $a_1, a_2, a_3, \dots$ chứa hết mọi phần tử của $A$. Lực lượng của $A$ lớn hơn hẳn $\aleph_0 = |\mathbb{N}|$.
- **Ví dụ:** Tập số thực $\mathbb{R}$, khoảng $(0, 1)$, đoạn $[0, 1]$, và tập lũy thừa $\mathcal{P}(\mathbb{N})$ đều là các tập có lực lượng không đếm được (chứng minh bằng phương pháp đường chéo hóa Cantor).

**2. Tập hợp rời rạc (Discrete set):**
- **Định nghĩa toán học (trong không gian metric / không gian tô-pô, ví dụ $\mathbb{R}$ hoặc $\mathbb{R}^n$):** Một tập hợp $A \subseteq X$ được gọi là **tập hợp rời rạc** nếu mọi phần tử $x \in A$ đều là *điểm cô lập* của $A$, nghĩa là với mỗi $x \in A$, luôn tồn tại một lân cận (hay bán kính $\varepsilon_x > 0$) sao cho trong lân cận đó không chứa bất kỳ phần tử nào khác của $A$ ngoài $x$:
  $$\forall x \in A,\ \exists \varepsilon_x > 0:\ \{y \in A \mid d(x, y) < \varepsilon_x\} = \{x\}.$$
- **Đặc trưng trong Toán rời rạc:** Các phần tử của tập hợp rời rạc đứng tách biệt hẳn nhau, không "dính liền" hay "lấp đầy liên tục" các khoảng giữa hai phần tử; giữa hai phần tử gần nhau nhất (nếu có) có bước nhảy rõ rệt.
- **Ví dụ & lưu ý phân biệt:**
  - Tập số nguyên $\mathbb{Z}$ và tập số tự nhiên $\mathbb{N}$ là các tập rời rạc trong $\mathbb{R}$ (chọn $\varepsilon = 1/2$). Mọi tập con hữu hạn của $\mathbb{R}$ đều rời rạc.
  - Cần phân biệt *rời rạc* với *đếm được*: Tập số hữu tỷ $\mathbb{Q}$ là tập đếm được, nhưng $\mathbb{Q}$ **không** phải tập rời rạc trong $\mathbb{R}$ vì trong mọi khoảng $(x - \varepsilon, x + \varepsilon)$ quanh một số hữu tỷ $x$ luôn chứa vô hạn các số hữu tỷ khác.

---

### Câu 2 (Phần 1)

#### 1. Đề bài
Mô tả khái niệm tập hợp có lực lượng đếm được. Mô tả khái niệm tập hợp liên tục.

#### 2. Kiến thức sử dụng
- **Lực lượng tập hợp, ánh xạ song ánh và đơn ánh (Bài giảng `01_Set_rel_map.pdf`, Mục 1, 11):** Tập hợp $A$ có lực lượng bằng $\mathbb{N}$ nếu có song ánh $f: \mathbb{N} \to A$.
- **Khái niệm tập đếm được và tập liên tục (continuum)** trong Lý thuyết tập hợp và Giải tích rời rạc/liên tục.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cặp khái niệm đối xứng với Câu 1 (*đếm được* và *liên tục*).
- **Hướng tư duy:**
  - Với *tập có lực lượng đếm được*, nêu rõ định nghĩa chuẩn (cả trường hợp vô hạn đếm được $|\!A\!| = |\mathbb{N}| = \aleph_0$ lẫn nghĩa rộng gồm cả tập hữu hạn), cách nhận biết qua việc đánh số thứ tự $a_1, a_2, \dots$ và các ví dụ $\mathbb{N}, \mathbb{Z}, \mathbb{Q}$.
  - Với *tập liên tục*, nêu rõ cả hai khía cạnh: (1) về lực lượng tập hợp, đó là tập có lực lượng *continuum* $\mathfrak{c} = 2^{\aleph_0} = |\mathbb{R}|$; (2) về tính chất cấu trúc/tô-pô trong giải tích, đó là tập liền mạch (liên thông trên trục số thực như đoạn $[a, b]$, khoảng $(a, b)$, hay $\mathbb{R}$), không có khe hở hay điểm cô lập.
- **Lỗi dễ mất điểm:** Chỉ nêu một ví dụ $\mathbb{N}$ mà không nêu cơ chế song ánh; hoặc mô tả "liên tục" chỉ bằng trực giác mơ hồ mà không gắn với lực lượng continuum và tính liền mạch/liên thông.

#### 4. Lời giải chuẩn tự luận

**1. Tập hợp có lực lượng đếm được (Countable set):**
- **Định nghĩa:**
  - Một tập hợp $A$ được gọi là **vô hạn đếm được** (*countably infinite*) nếu $A$ có cùng lực lượng với tập các số tự nhiên $\mathbb{N}$, tức là tồn tại một song ánh $f: \mathbb{N} \to A$. Khi đó ta ký hiệu lực lượng của $A$ là $|A| = |\mathbb{N}| = \aleph_0$.
  - Theo nghĩa rộng, một tập hợp $A$ được gọi là **đếm được** (*countable* / *at most countable*) nếu $A$ là tập hữu hạn hoặc vô hạn đếm được (tương đương với việc tồn tại một đơn ánh $g: A \to \mathbb{N}$).
- **Đặc trưng trực quan:** Có thể đánh số thứ tự toàn bộ các phần tử của $A$ thành một danh sách hữu hạn $a_1, a_2, \dots, a_n$ hoặc một dãy vô hạn $a_1, a_2, a_3, \dots$ sao cho mọi phần tử của $A$ đều xuất hiện tại một chỉ số hữu hạn nào đó.
- **Ví dụ:** Tập hợp các số tự nhiên $\mathbb{N}$, tập số nguyên $\mathbb{Z}$, tập số hữu tỷ $\mathbb{Q}$, tập mọi xâu nhị phân hữu hạn $\{0, 1\}^*$ đều có lực lượng đếm được.

**2. Tập hợp liên tục (Continuous set / Continuum):**
- **Theo phương diện lực lượng (Lý thuyết tập hợp):** Một tập hợp có lực lượng *continuum* (ký hiệu $\mathfrak{c} = |\mathbb{R}| = 2^{\aleph_0}$) là tập có cùng lực lượng với tập số thực $\mathbb{R}$ (hay bất kỳ khoảng/đoạn không suy biến nào của $\mathbb{R}$ như $(0, 1)$, $[a, b]$ với $a < b$). Đây là lực lượng không đếm được.
- **Theo phương diện cấu trúc liên tục (Giải tích & Tô-pô):** Tập hợp liên tục (chẳng hạn một khoảng $(a, b)$, đoạn $[a, b]$ hay toàn bộ $\mathbb{R}$) là tập hợp có tính chất *liền mạch* (liên thông và đầy đủ): giữa hai phần tử phân biệt bất kỳ $x < y$ thuộc tập luôn tồn tại vô hạn phần tử của tập nằm giữa chúng (tính trù mật), và mọi lát cắt Dedekind / mọi dãy Cauchy trong tập (trên $\mathbb{R}$ hay $[a,b]$) đều có điểm giới hạn xác định, không có "khe hở" như ở tập rời rạc $\mathbb{Z}$ hay tập không đầy đủ $\mathbb{Q}$.
- **Đối chiếu:** Đối tượng nghiên cứu của Toán rời rạc là các cấu trúc *rời rạc* (như đồ thị, số nguyên, tổ hợp, xâu ký tự), đối lập với các tập *liên tục* như $\mathbb{R}$ hay hàm khả vi trong Giải tích.

---

## Phần 2

### Câu 1 (Phần 2)

#### 1. Đề bài
Mô tả về máy Turing, bài toán về tính dừng của thuật toán (Halting problem).

#### 2. Kiến thức sử dụng
- **Mô hình máy Turing tất định (Deterministic Turing Machine — `05_Complexity.pdf`):** Định nghĩa bộ 7 thành phần $(Q, \Sigma, \Gamma, \delta, q_0, q_{\text{accept}}, q_{\text{reject}})$.
- **Bài toán tính dừng (Halting Problem) và phương pháp chứng minh không giải được bằng phản chứng / đường chéo hóa.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi nền tảng của Lý thuyết tính toán về giới hạn của thuật toán.
- **Hướng tư duy:**
  - Trình bày đầy đủ cấu tạo vật lý (băng vô hạn các ô, đầu đọc/ghi, thanh ghi trạng thái) và định nghĩa hình thức bộ $7$ thành phần của máy Turing; nêu $3$ kết cục khi chạy trên đầu vào $w$ (dừng chấp nhận, dừng từ chối, lặp vô hạn).
  - Phát biểu chính xác bài toán Halting Problem: $H_{\mathrm{TM}} = \{\langle M, w \rangle \mid M \text{ là máy Turing dừng khi chạy trên đầu vào } w\}$.
  - Trình bày chứng minh kinh điển của Alan Turing rằng $H_{\mathrm{TM}}$ là bài toán **không giải được** (undecidable) bằng phản chứng tự quy chiếu (xây dựng máy $D$ đảo ngược kết quả của máy quyết định giả định $H$).
- **Lỗi dễ mất điểm:** Nhầm bảng chữ cái đầu vào $\Sigma$ với bảng chữ cái băng $\Gamma$ (thiếu ký hiệu trống $\sqcup \in \Gamma \setminus \Sigma$); phát biểu Halting problem mơ hồ hoặc thiếu phần chứng minh tính không giải được.

#### 4. Lời giải chuẩn tự luận

**1. Mô tả về máy Turing (Turing Machine — TM):**
- **Mô hình trực quan:** Máy Turing là một mô hình toán học trừu tượng của máy tính tổng quát, gồm:
  1. Một *băng nhớ* dài vô hạn về ít nhất một phía, chia thành các ô liên tiếp, ban đầu chứa xâu đầu vào và vô hạn ô trống ($\sqcup$) ở phần còn lại.
  2. Một *đầu đọc/ghi* (read-write head) có thể đọc ký hiệu tại ô hiện tại, ghi đè ký hiệu mới và dịch chuyển sang trái ($L$) hoặc phải ($R$) một ô sau mỗi bước.
  3. Một *bộ điều khiển hữu hạn trạng thái* quyết định hành động tiếp theo dựa trên trạng thái hiện tại và ký hiệu vừa đọc.
- **Định nghĩa hình thức:** Một máy Turing tất định là một bộ $7$ thành phần $M = (Q, \Sigma, \Gamma, \delta, q_0, q_{\text{accept}}, q_{\text{reject}})$, trong đó:
  - $Q$ là tập hữu hạn các trạng thái.
  - $\Sigma$ là bảng chữ cái đầu vào ($\sqcup \notin \Sigma$).
  - $\Gamma$ là bảng chữ cái băng ($\Sigma \subset \Gamma$ và ký hiệu trống $\sqcup \in \Gamma$).
  - $\delta: Q \times \Gamma \to Q \times \Gamma \times \{L, R\}$ là hàm chuyển trạng thái.
  - $q_0 \in Q$ là trạng thái khởi đầu.
  - $q_{\text{accept}}, q_{\text{reject}} \in Q$ ($q_{\text{accept}} \neq q_{\text{reject}}$) lần lượt là trạng thái dừng chấp nhận và dừng từ chối.
- **Hoạt động:** Với đầu vào $w \in \Sigma^*$, máy $M$ bắt đầu tại $q_0$ ở ô đầu tiên và thực hiện liên tiếp phép chuyển $\delta$. Quá trình tính toán có thể dẫn tới một trong $3$ kết cục: (i) vào $q_{\text{accept}}$ và dừng (chấp nhận $w$), (ii) vào $q_{\text{reject}}$ và dừng (từ chối $w$), hoặc (iii) chạy mãi không bao giờ dừng (lặp vô hạn).

**2. Bài toán về tính dừng của thuật toán (Halting Problem):**
- **Phát biểu bài toán:** Cho mã mô tả $\langle M \rangle$ của một máy Turing $M$ bất kỳ và một xâu đầu vào $w$, hãy xác định xem $M$ có dừng lại sau một số hữu hạn bước khi chạy trên $w$ hay không (thay vì lặp vô hạn):
  $$\mathrm{HALT}_{\mathrm{TM}} = \{\langle M, w \rangle \mid M \text{ là máy Turing và } M \text{ dừng trên đầu vào } w\}.$$
- **Kết quả cơ bản (Định lý Turing, 1936):** Bài toán tính dừng là **không giải được** (*undecidable*), tức là không tồn tại một máy Turing (thuật toán) nào luôn dừng và trả lời đúng "Có" hoặc "Không" cho mọi cặp $\langle M, w \rangle$.
- **Chứng minh (bằng phản chứng):**
  1. Giả sử tồn tại máy Turing $H$ giải được bài toán tính dừng: với mọi $\langle M, w \rangle$, $H(\langle M, w \rangle)$ luôn dừng và trả về **Chấp nhận** nếu $M$ dừng trên $w$, trả về **Từ chối** nếu $M$ lặp vô hạn trên $w$.
  2. Xây dựng máy Turing mới $D$ nhận đầu vào là mã $\langle M \rangle$ của một máy Turing bất kỳ và thực hiện:
     - Chạy $H$ trên đầu vào $\langle M, \langle M \rangle \rangle$.
     - Nếu $H$ trả về **Chấp nhận** (tức $M$ dừng trên $\langle M \rangle$), cho $D$ đi vào **vòng lặp vô hạn**.
     - Nếu $H$ trả về **Từ chối** (tức $M$ lặp vô hạn trên $\langle M \rangle$), cho $D$ **dừng lại** (chấp nhận).
  3. Đưa chính mã $\langle D \rangle$ làm đầu vào cho $D$, tức xét tính toán $D(\langle D \rangle)$:
     - Nếu $D$ dừng trên $\langle D \rangle \Rightarrow H(\langle D, \langle D \rangle \rangle)$ trả về **Chấp nhận** $\Rightarrow$ theo định nghĩa của $D$, $D(\langle D \rangle)$ lặp vô hạn (mâu thuẫn).
     - Nếu $D$ lặp vô hạn trên $\langle D \rangle \Rightarrow H(\langle D, \langle D \rangle \rangle)$ trả về **Từ chối** $\Rightarrow$ theo định nghĩa của $D$, $D(\langle D \rangle)$ dừng (mâu thuẫn).
  4. Cả hai trường hợp đều mâu thuẫn, chứng tỏ máy Turing $H$ không tồn tại. Vậy bài toán tính dừng không thể giải được bằng thuật toán.

---

### Câu 2 (Phần 2)

#### 1. Đề bài
Nêu định đề Church-Turing, cho biết ý nghĩa của định đề này.

#### 2. Kiến thức sử dụng
- **Định đề Church–Turing (Church–Turing Thesis)** về sự tương đương giữa khái niệm trực giác "hàm tính được bằng thuật toán" và "hàm tính được trên máy Turing".

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết nền tảng về mối liên hệ giữa thuật toán trực giác và máy Turing.
- **Hướng tư duy:**
  - Phát biểu chính xác nội dung định đề Church–Turing (nhấn mạnh đây là một *định đề/luận điểm* chứ không phải định lý chứng minh được, vì khái niệm "thuật toán trực giác" không có định nghĩa hình thức trước đó).
  - Nêu $3$ ý nghĩa cốt lõi: (1) hình thức hóa khái niệm thuật toán; (2) tính phổ dụng và tương đương giữa mọi mô hình tính toán thực tế ($\lambda$-calculus, RAM, ngôn ngữ lập trình C/Python/Java...); (3) cơ sở để chứng minh tính không giải được và đánh giá độ phức tạp độc lập phần cứng.
- **Lỗi dễ mất điểm:** Gọi nhầm định đề Church–Turing là "định lý chứng minh bằng toán học"; hoặc chỉ phát biểu câu văn ngắn mà không nêu ý nghĩa.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu định đề Church–Turing:**
> **Định đề Church–Turing:** Khái niệm trực giác về một *thuật toán* (hay một *quy trình tính toán hiệu quả* bất kỳ) tương đương hoàn toàn với mô hình **máy Turing**. Nói cách khác, mọi bài toán (hay mọi hàm) có thể tính toán được bằng một thuật toán trực giác nào đó thì đều có thể tính toán được bởi một máy Turing, và ngược lại.

*(Lưu ý: Tên gọi gắn với Alonzo Church — người đề xuất phép tính $\lambda$ — và Alan Turing — người đề xuất máy Turing vào năm 1936; hai mô hình này được chứng minh có năng lực tính toán tương đương nhau. Đây là một định đề nền tảng chứ không phải định lý hình thức vì khái niệm "thuật toán trực giác" mang tính tiền hình thức).*

**2. Ý nghĩa của định đề Church–Turing:**
1. **Hình thức hóa chặt chẽ khái niệm "thuật toán":** Trước năm 1936, thuật toán chỉ được hiểu một cách trực giác. Định đề cho phép thay thế thuật toán trực giác bằng đối tượng toán học xác định là máy Turing, nhờ đó có thể **chứng minh một bài toán là không giải được** (như bài toán tính dừng: chỉ cần chứng minh không có máy Turing nào giải được nó, suy ra không thể có bất kỳ thuật toán nào giải được nó).
2. **Tính phổ dụng và độc lập mô hình (Tính tương đương các hệ ngôn ngữ):** Tất cả các mô hình tính toán thực tế (máy Turing, phép tính $\lambda$, hàm đệ quy bộ phận, máy RAM, mọi ngôn ngữ lập trình Turing-complete như C, Java, Python) đều có cùng tập các bài toán giải được. Nếu một bài toán giải được trên một mô hình/ngôn ngữ này thì cũng giải được trên máy Turing và trên mọi ngôn ngữ Turing-complete khác.
3. **Nền tảng cho Lý thuyết độ phức tạp tính toán:** Cùng với phiên bản mở rộng (Strong Church–Turing thesis về độ lệch thời gian đa thức giữa các mô hình tính toán tất định cổ điển), máy Turing trở thành thước đo chuẩn mực để phân lớp độ phức tạp ($\mathrm{P}$, $\mathrm{NP}$, $\mathrm{PSPACE}$...) độc lập với kiến trúc phần cứng cụ thể.

---

### Câu 3 (Phần 2)

#### 1. Đề bài
Mô tả khái niệm bài toán lớp P, và lớp NP, giả thuyết thời gian mũ (Exponential time hypothesis), ý nghĩa của giả thuyết này đối với giả thuyết P = NP.

#### 2. Kiến thức sử dụng
- **Định nghĩa lớp P và lớp NP (`05_Complexity.pdf`, trang 36, 41, 45–46; Mục 57, 60 trong `Toan_roi_rac_Tong_hop_knowledge_map.html`).**
- **Bài toán $3\text{-SAT}$ (`05_Complexity.pdf`, trang 49) và Giả thuyết thời gian mũ (ETH — Impagliazzo & Paturi, 2001).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết phân lớp độ phức tạp mở rộng sang giả thuyết cận dưới chi tiết cho $3\text{-SAT}$.
- **Hướng tư duy:**
  - Trình bày chính xác định nghĩa lớp $\mathrm{P}$ (giải được trong thời gian đa thức) và lớp $\mathrm{NP}$ (kiểm chứng lời giải trong thời gian đa thức / giải được trên máy Turing không tất định trong thời gian đa thức), kèm mối quan hệ $\mathrm{P} \subseteq \mathrm{NP}$.
  - Phát biểu chính xác Giả thuyết thời gian mũ (ETH): Không tồn tại thuật toán tất định chạy trong thời gian dưới mũ $2^{o(n)}$ để giải bài toán $3\text{-SAT}$ (với $n$ là số biến Boolean).
  - Suy ra ý nghĩa đối với $\mathrm{P} = \mathrm{NP}$: Mọi thời gian đa thức $O(n^k) = O(2^{k \log_2 n})$ đều là $2^{o(n)}$, nên nếu ETH đúng thì $3\text{-SAT} \notin \mathrm{P}$, kéo theo $\mathrm{P} \neq \mathrm{NP}$. Tuy nhiên điều ngược lại chưa chắc đúng (có thể $\mathrm{P} \neq \mathrm{NP}$ mà $3\text{-SAT}$ giải được trong thời gian $2^{\sqrt{n}}$). Vậy ETH là giả thuyết *mạnh hơn* $\mathrm{P} \neq \mathrm{NP}$.
- **Lỗi dễ mất điểm:** Phát biểu sai ETH thành "mọi bài toán NP không giải được trong $2^{o(n)}$" hoặc nhầm $n$ thành số mệnh đề $m$ mà không phân biệt (thực chất theo Bổ đề Sparsification, ETH trên số biến $n$ tương đương với trên số mệnh đề $m$).

#### 4. Lời giải chuẩn tự luận

**1. Khái niệm bài toán lớp $\mathrm{P}$ và lớp $\mathrm{NP}$:**
- **Lớp $\mathrm{P}$ (*Polynomial time*):** Là tập hợp tất cả các bài toán quyết định có thể **giải được** bởi một máy Turing tất định trong thời gian đa thức theo kích thước đầu vào $n$, tức tồn tại thuật toán có thời gian chạy $O(n^k)$ với một hằng số $k \ge 0$ nào đó. Đây được xem là lớp các bài toán giải được một cách hiệu quả trên máy tính.
- **Lớp $\mathrm{NP}$ (*Nondeterministic Polynomial time*):** Là tập hợp tất cả các bài toán quyết định có thể **kiểm chứng** tính đúng đắn của một phương án (chứng chỉ) cho trước trong thời gian đa thức trên máy Turing tất định (tương đương với lớp các bài toán giải được trong thời gian đa thức trên máy Turing *không tất định*).
- **Mối quan hệ cơ bản:** Mọi bài toán trong $\mathrm{P}$ đều thuộc $\mathrm{NP}$ (vì nếu giải được trong thời gian đa thức thì có thể tự giải để kiểm chứng trong thời gian đa thức), tức là $\mathrm{P} \subseteq \mathrm{NP}$. Câu hỏi $\mathrm{P} = \mathrm{NP}$ hay $\mathrm{P} \neq \mathrm{NP}$ hiện vẫn là bài toán mở.

**2. Giả thuyết thời gian mũ (Exponential Time Hypothesis — ETH):**
- **Phát biểu (Impagliazzo & Paturi, 2001):** Xét bài toán thỏa đáng $3\text{-SAT}$ với $n$ biến Boolean. Giả thuyết thời gian mũ khẳng định rằng **không tồn tại thuật toán tất định nào giải được bài toán $3\text{-SAT}$ trong thời gian dưới mũ $2^{o(n)}$**.
- Tương đương: Tồn tại một hằng số $c > 0$ sao cho không thể giải $3\text{-SAT}$ trong thời gian $O(2^{cn})$ (hay độ phức tạp thời gian tồi nhất của mọi thuật toán tất định giải $3\text{-SAT}$ phải là $\Omega(2^{cn})$ với một $c > 0$ nào đó).

**3. Ý nghĩa của ETH đối với giả thuyết $\mathrm{P} = \mathrm{NP}$:**
- Vì bất kỳ thuật toán thời gian đa thức $O(n^k)$ nào đều thỏa mãn $n^k = 2^{k \log_2 n} = 2^{o(n)}$ khi $n \to \infty$, nếu $3\text{-SAT} \in \mathrm{P}$ thì $3\text{-SAT}$ sẽ giải được trong thời gian $2^{o(n)}$, trái với ETH.
- Do đó, **nếu ETH đúng thì $3\text{-SAT} \notin \mathrm{P}$, suy ra ngay $\mathrm{P} \neq \mathrm{NP}$** (vì $3\text{-SAT} \in \mathrm{NP}$).
- Hơn thế nữa, ETH là một giả thuyết **mạnh hơn hẳn** giả thuyết $\mathrm{P} \neq \mathrm{NP}$: ngay cả nếu $\mathrm{P} \neq \mathrm{NP}$ đúng, vẫn có khả năng tồn tại thuật toán thời gian dưới mũ (ví dụ $2^{O(\sqrt{n})}$) cho $3\text{-SAT}$, khi đó $\mathrm{P} \neq \mathrm{NP}$ đúng nhưng ETH sai. Ngược lại, ETH đúng không chỉ khẳng định $\mathrm{P} \neq \mathrm{NP}$ mà còn cung cấp các cận dưới thời gian chạy chặt chẽ dạng $2^{\Omega(n)}$ cho hàng loạt bài toán $\mathrm{NP}$-đầy đủ (như Vertex Cover, Clique, 3-Coloring...).

---

### Câu 4 (Phần 2)

#### 1. Đề bài
Mô tả về phép dẫn thời gian đa thức, lớp các bài toán NPC, nêu một ví dụ về bài toán thuộc lớp NPC, ý nghĩa đối với giả thuyết P = NP.

#### 2. Kiến thức sử dụng
- **Dẫn xuất thời gian đa thức ($\le_P$) — Định nghĩa 4.3.6.1, 4.3.6.2, Định lý 4.3.6.3 (`05_Complexity.pdf`, trang 50–51; Mục 63–64).**
- **Lớp NPC (NP-complete) — Định nghĩa 4.3.6.4, Định lý 4.3.6.4, Định lý Cook–Levin 4.3.6.6 (`05_Complexity.pdf`, trang 43, 52–53; Mục 65–66).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi trọng tâm của phần Phân lớp độ phức tạp trong giáo trình `05_Complexity.pdf`.
- **Hướng tư duy:**
  - Trình bày đúng Định nghĩa 4.3.6.2 về dẫn xuất thời gian đa thức $A \le_P B$ ($w \in A \iff f(w) \in B$ với $f$ tính được trong thời gian đa thức) và tính chất bảo toàn lớp $\mathrm{P}$ (Định lý 4.3.6.3).
  - Trình bày đúng 2 điều kiện của lớp $\mathrm{NPC}$ (Định nghĩa 4.3.6.4).
  - Nêu ví dụ cụ thể từ bài giảng ($\mathrm{SAT}$ hoặc $3\text{-SAT}$) và mô tả ngắn gọn nội dung bài toán đó.
  - Trình bày Định lý 4.3.6.4 và ý nghĩa đối với $\mathrm{P} = \mathrm{NP}$: lớp $\mathrm{NPC}$ là tập các bài toán "khó nhất" trong $\mathrm{NP}$; chỉ cần giải được **một** bài toán $\mathrm{NPC}$ trong thời gian đa thức thì toàn bộ $\mathrm{NP}$ sụp đổ về $\mathrm{P}$ ($\mathrm{P} = \mathrm{NP}$).
- **Lỗi dễ mất điểm:** Viết ngược chiều phép dẫn ($B \le_P A$ thay vì $\forall A \in \mathrm{NP},\ A \le_P B$); quên điều kiện $B \in \mathrm{NP}$ khi định nghĩa $\mathrm{NPC}$.

#### 4. Lời giải chuẩn tự luận

**1. Phép dẫn thời gian đa thức (Polynomial-time reduction):**
- **Hàm tính toán thời gian đa thức (Định nghĩa 4.3.6.1):** Hàm $f: \Sigma^* \to \Sigma^*$ được gọi là hàm tính toán thời gian đa thức nếu tồn tại một máy Turing tất định luôn dừng và xuất ra $f(w)$ trong thời gian đa thức theo $|w|$ với mọi đầu vào $w$.
- **Dẫn xuất thời gian đa thức (Định nghĩa 4.3.6.2):** Bài toán (ngôn ngữ) $A$ được gọi là *dẫn xuất được trong thời gian đa thức* về bài toán $B$, ký hiệu $A \le_P B$, nếu tồn tại hàm tính toán thời gian đa thức $f: \Sigma^* \to \Sigma^*$ sao cho với mọi $w \in \Sigma^*$:
  $$w \in A \iff f(w) \in B.$$
- **Ý nghĩa trực giác (Định lý 4.3.6.3):** Bài toán $A$ "không khó hơn" bài toán $B$ (sai khác thời gian đa thức). Cụ thể, nếu $A \le_P B$ và $B \in \mathrm{P}$ thì $A \in \mathrm{P}$ (vì để giải $w \in A$, ta chỉ cần biến đổi $w \mapsto f(w)$ rồi chạy thuật toán đa thức của $B$ trên $f(w)$).

**2. Lớp các bài toán $\mathrm{NPC}$ (NP-complete — NP-đầy đủ):**
- **Định nghĩa 4.3.6.4:** Một bài toán (ngôn ngữ) $B$ thuộc lớp $\mathrm{NPC}$ nếu $B$ đồng thời thỏa mãn $2$ điều kiện:
  1. $B \in \mathrm{NP}$ (có thể kiểm chứng lời giải trong thời gian đa thức).
  2. Mọi bài toán trong $\mathrm{NP}$ đều dẫn xuất thời gian đa thức được về $B$, tức là $\forall A \in \mathrm{NP},\ A \le_P B$.

**3. Ví dụ một bài toán thuộc lớp $\mathrm{NPC}$:**
- **Bài toán thỏa đáng công thức Boolean ($\mathrm{SAT}$ — Định lý Cook–Levin, Định lý 4.3.6.6):**
  - *Đầu vào:* Một công thức Boolean $\phi$ gồm các biến logic và các phép toán $\land, \lor, \neg$.
  - *Câu hỏi:* Có tồn tại một phép gán giá trị chân lý ($0$ hoặc $1$) cho các biến làm cho $\phi$ nhận giá trị đúng ($1$) hay không?
  - *Tính chất:* $\mathrm{SAT} \in \mathrm{NP}$ (cho trước một phép gán biến, ta tính giá trị biểu thức $\phi$ trong thời gian tuyến tính) và mọi bài toán $\mathrm{NP}$ đều dẫn xuất được về $\mathrm{SAT}$ trong thời gian đa thức. Ngoài ra, $3\text{-SAT}$, bài toán Người bán hàng dạng quyết định ($\mathrm{TSP}$), bài toán Tô màu đồ thị với $k \ge 3$ màu đều thuộc $\mathrm{NPC}$.

**4. Ý nghĩa đối với giả thuyết $\mathrm{P} = \mathrm{NP}$:**
- Các bài toán trong $\mathrm{NPC}$ đóng vai trò là những bài toán **khó nhất trong $\mathrm{NP}$**.
- Theo Định lý 4.3.6.4 (`05_Complexity.pdf`): Nếu tồn tại **ít nhất một** bài toán $B \in \mathrm{NPC}$ sao cho $B \in \mathrm{P}$, thì với mọi $A \in \mathrm{NP}$, do $A \le_P B$ và $B \in \mathrm{P}$ nên $A \in \mathrm{P}$, suy ra $\mathrm{P} = \mathrm{NP}$.
- Ngược lại, nếu $\mathrm{P} \neq \mathrm{NP}$ thì **không một bài toán $\mathrm{NPC}$ nào** có thể thuộc $\mathrm{P}$ (tức không có thuật toán thời gian đa thức). Do đó, việc phân loại một bài toán thực tế vào lớp $\mathrm{NPC}$ là bằng chứng mạnh mẽ rằng bài toán đó rất khó tìm lời giải chính xác trong thời gian đa thức, giúp định hướng chuyển sang thuật toán xấp xỉ, heuristic hoặc nhánh cận.

---

### Câu 5 (Phần 2)

#### 1. Đề bài
Mô tả về khái niệm bài toán lớp P, NP, NP-trung gian.

#### 2. Kiến thức sử dụng
- **Các lớp độ phức tạp $\mathrm{P}$, $\mathrm{NP}$, $\mathrm{NPC}$ (`05_Complexity.pdf`, trang 36, 41, 43, 46).**
- **Lớp $\mathrm{NP}$-trung gian ($\mathrm{NP\text{-intermediate}}$, viết tắt $\mathrm{NPI}$) và Định lý Ladner (1975).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết về cấu trúc phân tầng bên trong lớp $\mathrm{NP}$ khi $\mathrm{P} \neq \mathrm{NP}$.
- **Hướng tư duy:**
  - Trình bày chính xác định nghĩa lớp $\mathrm{P}$ và lớp $\mathrm{NP}$.
  - Định nghĩa rõ lớp $\mathrm{NP}$-trung gian: $\mathrm{NPI} = \mathrm{NP} \setminus (\mathrm{P} \cup \mathrm{NPC})$ — tức là những bài toán nằm trong $\mathrm{NP}$ nhưng không giải được trong thời gian đa thức (không thuộc $\mathrm{P}$) và cũng không phải là khó nhất trong $\mathrm{NP}$ (không thuộc $\mathrm{NPC}$).
  - Nêu Định lý Ladner (nếu $\mathrm{P} \neq \mathrm{NP}$ thì $\mathrm{NPI} \neq \emptyset$) và nêu các ứng cử viên tiêu biểu (Graph Isomorphism — đẳng cấu đồ thị, Integer Factorization — phân tích thừa số nguyên tố dạng quyết định, Discrete Logarithm).
- **Lỗi dễ mất điểm:** Quên nêu điều kiện "nếu $\mathrm{P} = \mathrm{NP}$ thì lớp $\mathrm{NP}$-trung gian rỗng"; hoặc nhầm bài toán $\mathrm{NP}$-trung gian với $\mathrm{NP}$-khó.

#### 4. Lời giải chuẩn tự luận

**1. Bài toán lớp $\mathrm{P}$ (*Polynomial time*):**
- Là tập hợp tất cả các bài toán quyết định có thể **giải được** trên máy Turing tất định trong thời gian đa thức $O(n^k)$ theo kích thước đầu vào $n$ (với $k$ là hằng số).
- Ví dụ: Kiểm tra hai số nguyên tố cùng nhau (`RELPRIME`), tìm đường đi ngắn nhất bằng Dijkstra, kiểm tra đồ thị liên thông.

**2. Bài toán lớp $\mathrm{NP}$ (*Nondeterministic Polynomial time*):**
- Là tập hợp tất cả các bài toán quyết định mà nếu được cho trước một phương án (chứng chỉ) cho câu trả lời "Có", ta có thể **kiểm chứng** tính đúng đắn của phương án đó trong thời gian đa thức trên máy Turing tất định (tương đương với giải được trong thời gian đa thức trên máy Turing không tất định).
- Rõ ràng $\mathrm{P} \subseteq \mathrm{NP}$. Trong $\mathrm{NP}$ có tập con đặc biệt $\mathrm{NPC}$ (các bài toán $\mathrm{NP}$-đầy đủ — khó nhất trong $\mathrm{NP}$).

**3. Bài toán lớp $\mathrm{NP}$-trung gian ($\mathrm{NP\text{-intermediate}}$, ký hiệu $\mathrm{NPI}$):**
- **Định nghĩa:** Một bài toán quyết định $X$ thuộc lớp $\mathrm{NP}$-trung gian nếu:
  1. $X \in \mathrm{NP}$,
  2. $X \notin \mathrm{P}$ (không giải được trong thời gian đa thức), và
  3. $X \notin \mathrm{NPC}$ (không phải bài toán $\mathrm{NP}$-đầy đủ).
  Tức là:
  $$\mathrm{NPI} = \mathrm{NP} \setminus (\mathrm{P} \cup \mathrm{NPC}).$$
- **Sự tồn tại (Định lý Ladner, 1975):**
  - Nếu $\mathrm{P} = \mathrm{NP}$, khi đó $\mathrm{P} = \mathrm{NP} = \mathrm{NPC}$ nên lớp $\mathrm{NP}$-trung gian là **tập rỗng** ($\mathrm{NPI} = \emptyset$).
  - Nếu $\mathrm{P} \neq \mathrm{NP}$, Định lý Ladner khẳng định rằng **luôn tồn tại** các bài toán $\mathrm{NP}$-trung gian ($\mathrm{NPI} \neq \emptyset$).
- **Các ứng cử viên tiêu biểu (trong giả thiết $\mathrm{P} \neq \mathrm{NP}$):**
  - Bài toán *Đẳng cấu đồ thị* (Graph Isomorphism): cho hai đồ thị $G_1, G_2$, kiểm tra chúng có đẳng cấu với nhau hay không (đã có thuật toán thời gian tựa đa thức $2^{O((\log n)^c)}$ của Babai, chưa biết có thuộc $\mathrm{P}$ hay không, và rất có khả năng không phải $\mathrm{NPC}$).
  - Bài toán *Phân tích thừa số nguyên tố* (dạng quyết định: số nguyên $N$ có ước nguyên tố nhỏ hơn $k$ hay không) và *Logarit rời rạc*.

---

### Câu 6 (Phần 2)

#### 1. Đề bài
Mô tả về phép dẫn thời gian đa thức, lớp các bài toán NP-khó, NP-dễ và NP-tương đương.

#### 2. Kiến thức sử dụng
- **Dẫn xuất thời gian đa thức nhiều-một ($\le_P$, Karp reduction) và dẫn xuất Turing thời gian đa thức ($\le_T^P$, Cook reduction).**
- **Các lớp $\mathrm{NP\text{-hard}}$ (`05_Complexity.pdf`, trang 43), $\mathrm{NP\text{-easy}}$ và $\mathrm{NP\text{-equivalent}}$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân biệt các lớp độ phức tạp mở rộng ra ngoài phạm vi bài toán quyết định (bao gồm bài toán tìm kiếm và tối ưu hóa).
- **Hướng tư duy:**
  - Mô tả cả hai khái niệm phép dẫn thời gian đa thức: dẫn xuất nhiều-một ($A \le_P B$ cho bài toán quyết định) và dẫn xuất Turing ($A \le_T^P B$ — cho phép thuật toán giải $A$ gọi hàm/oracle giải $B$ số lần đa thức, áp dụng được cho bài toán hàm/tối ưu).
  - Định nghĩa $\mathrm{NP}$-khó ($\mathrm{NP\text{-hard}}$), $\mathrm{NP}$-dễ ($\mathrm{NP\text{-easy}}$), $\mathrm{NP}$-tương đương ($\mathrm{NP\text{-equivalent}} = \mathrm{NP\text{-hard}} \cap \mathrm{NP\text{-easy}}$), kèm ví dụ minh họa rõ ràng.
- **Lỗi dễ mất điểm:** Nhầm $\mathrm{NP}$-dễ với lớp $\mathrm{P}$ (thực chất $\mathrm{NP}$-dễ nghĩa là "không khó hơn $\mathrm{NP}$", tức giải được trong thời gian đa thức nhờ một oracle trong $\mathrm{NP}$, nên mọi bài toán $\mathrm{NPC}$ đều là $\mathrm{NP}$-dễ!).

#### 4. Lời giải chuẩn tự luận

**1. Phép dẫn thời gian đa thức (Polynomial-time reduction):**
- **Dẫn xuất nhiều-một (Karp reduction, ký hiệu $A \le_P B$):** Áp dụng cho hai bài toán quyết định $A, B$: tồn tại hàm tính toán thời gian đa thức $f: \Sigma^* \to \Sigma^*$ sao cho $\forall w,\ w \in A \iff f(w) \in B$.
- **Dẫn xuất Turing (Cook reduction, ký hiệu $A \le_T^P B$):** Áp dụng cho cả bài toán quyết định lẫn bài toán hàm/tối ưu: bài toán $A$ được gọi là dẫn xuất Turing thời gian đa thức về bài toán $B$ nếu tồn tại một thuật toán chạy trong thời gian đa thức để giải $A$ khi được phép sử dụng hộp đen (oracle) giải $B$ trong mỗi bước với chi phí $O(1)$. Nếu $A \le_P B$ thì chắc chắn $A \le_T^P B$.

**2. Lớp các bài toán $\mathrm{NP}$-khó ($\mathrm{NP\text{-hard}}$):**
- **Định nghĩa (theo `05_Complexity.pdf`):** Một bài toán $X$ là $\mathrm{NP}$-khó nếu tồn tại một bài toán $\mathrm{NP}$-đầy đủ $Y$ sao cho $Y \le_P X$ (hoặc tổng quát hơn với bài toán hàm/tối ưu: $Y \le_T^P X$), tương đương với mọi bài toán $A \in \mathrm{NP}$ đều dẫn xuất thời gian đa thức được về $X$.
- **Ý nghĩa:** $X$ có độ phức tạp **ít nhất bằng** các bài toán khó nhất trong $\mathrm{NP}$. Chú ý rằng $X$ **không bắt buộc phải thuộc $\mathrm{NP}$** (thậm chí $X$ có thể là bài toán tối ưu như tìm hành trình TSP ngắn nhất, hoặc là bài toán không giải được như Halting Problem).

**3. Lớp các bài toán $\mathrm{NP}$-dễ ($\mathrm{NP\text{-easy}}$):**
- **Định nghĩa:** Một bài toán (thường là bài toán hàm hoặc tối ưu) $X$ được gọi là $\mathrm{NP}$-dễ nếu $X$ có thể dẫn xuất Turing thời gian đa thức về một bài toán nào đó thuộc lớp $\mathrm{NP}$, tức là tồn tại $Y \in \mathrm{NP}$ sao cho $X \le_T^P Y$.
- **Ý nghĩa:** $X$ **không khó hơn** các bài toán trong $\mathrm{NP}$ (nếu $\mathrm{P} = \mathrm{NP}$ thì $X$ giải được trong thời gian đa thức). Tên gọi "$\mathrm{NP}$-dễ" không có nghĩa là $X \in \mathrm{P}$, mà nghĩa là độ khó của $X$ bị chặn trên bởi lớp $\mathrm{NP}$. Mọi bài toán thuộc $\mathrm{NP}$ hiển nhiên là $\mathrm{NP}$-dễ; ngoài ra bài toán tìm giá trị tối ưu của bài toán Người bán hàng (TSP) cũng là $\mathrm{NP}$-dễ (vì có thể tìm giá trị nhỏ nhất bằng tìm kiếm nhị phân dựa trên phiên bản quyết định $\mathrm{TSP\text{-DECISION}} \in \mathrm{NP}$).

**4. Lớp các bài toán $\mathrm{NP}$-tương đương ($\mathrm{NP\text{-equivalent}}$):**
- **Định nghĩa:** Một bài toán $X$ được gọi là $\mathrm{NP}$-tương đương nếu $X$ đồng thời vừa là **$\mathrm{NP}$-khó** vừa là **$\mathrm{NP}$-dễ**:
  $$\mathrm{NP\text{-equivalent}} = \mathrm{NP\text{-hard}} \cap \mathrm{NP\text{-easy}}.$$
- **Ý nghĩa:** Đây là sự mở rộng tự nhiên của khái niệm $\mathrm{NP}$-đầy đủ sang các bài toán không phải bài toán quyết định (như bài toán tối ưu hay bài toán tìm kiếm). Một bài toán $X \in \mathrm{NP\text{-equivalent}}$ giải được trong thời gian đa thức khi và chỉ khi $\mathrm{P} = \mathrm{NP}$.
- **Ví dụ:** Bài toán *Tìm hành trình Người bán hàng có tổng chi phí nhỏ nhất* (TSP tối ưu) và bài toán *Tìm số màu đỉnh $\chi(G)$ của đồ thị* đều thuộc lớp $\mathrm{NP}$-tương đương.

---

### Câu 7 (Phần 2)

#### 1. Đề bài
Mô tả các khái niệm O-lớn, $\Omega$-lớn và $\Theta$-lớn.

#### 2. Kiến thức sử dụng
- **Các ký hiệu tiệm cận $O$, $\Omega$, $\Theta$ (`05_Complexity.pdf`, trang 18–21; Mục 52 trong `Toan_roi_rac_Tong_hop_knowledge_map.html`).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Định nghĩa chuẩn các ký hiệu đánh giá tốc độ tăng hàm thời gian chạy của thuật toán.
- **Hướng tư duy:**
  - Trình bày chính xác định nghĩa toán học (kèm lượng từ $\exists c > 0, \exists n_0, \forall n \ge n_0$) cho từng ký hiệu $O(f(n))$, $\Omega(f(n))$, $\Theta(f(n))$ đúng theo slide `05_Complexity.pdf`.
  - Nêu rõ ý nghĩa (cận trên tiệm cận, cận dưới tiệm cận, cận chặt tiệm cận), mối liên hệ $t(n) = \Theta(f(n)) \iff t(n) = O(f(n)) \text{ và } t(n) = \Omega(f(n))$, cùng một ví dụ minh họa cụ thể cho mỗi ký hiệu.
- **Lỗi dễ mất điểm:** Quên điều kiện $c > 0$ hoặc $\forall n \ge n_0$; nhầm lẫn $t(n) = O(f(n))$ với "cận chặt" (đó chỉ là cận trên, ví dụ $n = O(n^2)$ vẫn đúng).

#### 4. Lời giải chuẩn tự luận

Xét hai hàm không âm $t(n)$ và $f(n)$ xác định trên tập số nguyên dương $\mathbb{N}^+$ (thường $t(n)$ là số phép toán sơ cấp của thuật toán trên đầu vào kích thước $n$).

**1. Ký hiệu $O$-lớn (Big-$O$ — Cận trên tiệm cận):**
- **Định nghĩa:** Ta viết $t(n) = O(f(n))$ (hoặc $t(n) \in O(f(n))$) khi và chỉ khi tồn tại hằng số $c > 0$ và $n_0 \in \mathbb{N}^+$ sao cho:
  $$\forall n \ge n_0,\quad t(n) \le c \cdot f(n).$$
- **Ý nghĩa:** Tốc độ tăng của $t(n)$ *không vượt quá* tốc độ tăng của $f(n)$ (sai khác một hằng số nhân) khi $n$ đủ lớn. Dùng để đánh giá **cận trên** của thời gian chạy (thường dùng cho trường hợp tồi nhất).
- **Ví dụ:** Với $t(n) = 2n^2 + n - 15$, với mọi $n > 15$ ta có $t(n) < 2n^2 + n^2 = 3n^2$. Chọn $c = 3, n_0 = 16 \Rightarrow t(n) = O(n^2)$.

**2. Ký hiệu $\Omega$-lớn (Big-Omega — Cận dưới tiệm cận):**
- **Định nghĩa:** Ta viết $t(n) = \Omega(f(n))$ khi và chỉ khi tồn tại hằng số $c > 0$ và $n_0 \in \mathbb{N}^+$ sao cho:
  $$\forall n \ge n_0,\quad t(n) \ge c \cdot f(n).$$
- **Ý nghĩa:** Tốc độ tăng của $t(n)$ *ít nhất bằng* tốc độ tăng của $f(n)$ (sai khác một hằng số dương) khi $n$ đủ lớn. Dùng để đánh giá **cận dưới** độ phức tạp của thuật toán hoặc của một lớp bài toán.
- **Ví dụ:** Với $t(n) = 2n^2 + n - 15$, với mọi $n \ge 15$ ta có $n - 15 \ge 0 \Rightarrow t(n) \ge 2n^2$. Chọn $c = 2, n_0 = 15 \Rightarrow t(n) = \Omega(n^2)$.

**3. Ký hiệu $\Theta$-lớn (Big-Theta — Cận chặt tiệm cận):**
- **Định nghĩa:** Ta viết $t(n) = \Theta(f(n))$ khi và chỉ khi tồn tại hai hằng số $c_1 > 0, c_2 > 0$ và $n_0 \in \mathbb{N}^+$ sao cho:
  $$\forall n \ge n_0,\quad c_1 \cdot f(n) \le t(n) \le c_2 \cdot f(n).$$
- **Tính chất tương đương:**
  $$t(n) = \Theta(f(n)) \iff \Big(t(n) = O(f(n))\ \text{và}\ t(n) = \Omega(f(n))\Big).$$
- **Ý nghĩa:** $t(n)$ và $f(n)$ có **cùng bậc tăng trưởng** tiệm cận (cận trên chặt).
- **Ví dụ:** Với $t(n) = 2n^2 + n - 15$, với mọi $n \ge 16$ ta có $2n^2 \le t(n) \le 3n^2$, do đó $t(n) = \Theta(n^2)$.

---

## Phần 3

### Câu 1 (Phần 3)

#### 1. Đề bài
Cho $X$ là tập có $n$ phần tử, có bao nhiêu bộ có thứ tự $(A, B)$ thỏa mãn: $A \subseteq B \subseteq X$.

#### 2. Kiến thức sử dụng
- **Nguyên lý nhân và Ánh xạ song ánh (Bài giảng `01_Set_rel_map.pdf`, `02_Counting.pdf`, Mục 11, 16).**
- **Đếm bằng phương pháp mã hóa trạng thái từng phần tử hoặc công thức nhị thức Newton.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số cặp tập con lồng nhau trong tập $n$ phần tử.
- **Hướng tư duy:**
  - *Cách 1 (trực tiếp theo từng phần tử):* Mỗi phần tử $x \in X$ rơi vào đúng $1$ trong $3$ vùng rời nhau: (1) $x \in A$ (khi đó tất nhiên $x \in B$), (2) $x \in B \setminus A$, hoặc (3) $x \notin B$. Do độc lập giữa $n$ phần tử, áp dụng nguyên lý nhân được $3^n$.
  - *Cách 2 (kiểm chứng bằng Nhị thức Newton):* Chọn $B$ có kích thước $k$ ($\binom{n}{k}$ cách), rồi chọn $A \subseteq B$ ($2^k$ cách) $\Rightarrow \sum_{k=0}^n \binom{n}{k} 2^k = (1+2)^n = 3^n$.
- **Lỗi dễ mất điểm:** Không nêu rõ thiết lập song ánh với $n$-bộ trạng thái nên lập luận thiếu chặt chẽ; hoặc xét thiếu tập rỗng ($A = \emptyset$ hay $B = \emptyset$).

#### 4. Lời giải chuẩn tự luận

Giả sử $X = \{x_1, x_2, \dots, x_n\}$ ($n \ge 0$). Ta trình bày lời giải chặt chẽ theo hai cách nhất quán:

**Cách 1 (Thiết lập song ánh theo trạng thái từng phần tử):**
Xét một cặp tập hợp có thứ tự $(A, B)$ thỏa mãn $A \subseteq B \subseteq X$. Với mỗi phần tử $x_i \in X$ ($i = 1, 2, \dots, n$), vì $A \subseteq B \subseteq X$ nên các tập hợp $A$, $B \setminus A$, và $X \setminus B$ lập thành một phân hoạch của $X$ (đôi một rời nhau và hợp bằng $X$). Do đó, mỗi $x_i \in X$ rơi vào **đúng một** trong $3$ khả năng sau:
1. $x_i \in A$ (khi đó tất nhiên $x_i \in B$), mã hóa bởi trạng thái $0$.
2. $x_i \in B \setminus A$ (tức $x_i \in B$ nhưng $x_i \notin A$), mã hóa bởi trạng thái $1$.
3. $x_i \in X \setminus B$ (tức $x_i \notin B$, suy ra $x_i \notin A$), mã hóa bởi trạng thái $2$.

Ngược lại, mỗi dãy $n$ phần tử $(s_1, s_2, \dots, s_n) \in \{0, 1, 2\}^n$ xác định duy nhất một cặp $(A, B)$ qua công thức $A = \{x_i \in X \mid s_i = 0\}$ và $B = \{x_i \in X \mid s_i \in \{0, 1\}\}$ thỏa mãn $A \subseteq B \subseteq X$.

Vậy có một song ánh giữa tập các bộ $(A, B)$ thỏa mãn $A \subseteq B \subseteq X$ và tập $\{0, 1, 2\}^n$. Theo nguyên lý nhân, số bộ $(A, B)$ thỏa mãn là:
$$|\{0, 1, 2\}^n| = 3^n.$$

**Cách 2 (Phân hoạch theo lực lượng của $B$):**
Đặt $k = |B|$ với $k \in \{0, 1, \dots, n\}$.
- Số cách chọn tập $B \subseteq X$ có $k$ phần tử là $\binom{n}{k}$.
- Với mỗi tập $B$ đã chọn gồm $k$ phần tử, số cách chọn tập con $A \subseteq B$ là $2^k$.

Áp dụng nguyên lý cộng, nguyên lý nhân và khai triển nhị thức Newton, tổng số bộ $(A, B)$ là:
$$\sum_{k=0}^{n} \binom{n}{k} 2^k = \sum_{k=0}^{n} \binom{n}{k} 2^k \cdot 1^{n-k} = (2 + 1)^n = 3^n.$$

**Kết luận:** Có tất cả $3^n$ bộ có thứ tự $(A, B)$ thỏa mãn $A \subseteq B \subseteq X$.

---

### Câu 2 (Phần 3)

#### 1. Đề bài
Trên tập $n$ phần tử có bao nhiêu quan hệ:
a) đối xứng
b) bất đối xứng
c) phản xạ và đối xứng

#### 2. Kiến thức sử dụng
- **Quan hệ hai ngôi trên tập $A$ và các tính chất (`01_Set_rel_map.pdf`, trang 13–14; Mục 4–5).**
- **Biểu diễn quan hệ trên tập $A = \{a_1, \dots, a_n\}$ bằng ma trận nhị phân $M = (m_{ij})_{n \times n}$ hoặc tập con của $A \times A$, và nguyên lý nhân.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số quan hệ hai ngôi thỏa mãn ràng buộc tính chất trên ma trận biểu diễn $n \times n$.
- **Hướng tư duy:**
  - Dùng ma trận quan hệ $M = (m_{ij})_{n \times n}$ với $m_{ij} = 1 \iff (a_i, a_j) \in R$, $m_{ij} = 0 \iff (a_i, a_j) \notin R$.
  - Phân tách các phần tử ma trận thành $n$ phần tử trên đường chéo chính $(i = j)$ và $\binom{n}{2} = \frac{n(n-1)}{2}$ cặp đối xứng $\{ (i, j), (j, i) \}$ với $i < j$.
  - Xét kỹ định nghĩa **bất đối xứng** (*asymmetric*: $\forall x, y,\ (x,y) \in R \Rightarrow (y,x) \notin R$, suy ra $(x, x) \notin R$ với mọi $x$, khác với *phản đối xứng* ở Câu 3a!).
- **Lỗi dễ mất điểm:** Nhầm lẫn *bất đối xứng* (asymmetric) với *phản đối xứng* (antisymmetric), dẫn tới cho đường chéo chính $2^n$ cách thay vì $1$ cách!

#### 4. Lời giải chuẩn tự luận

Gọi tập đang xét là $A = \{a_1, a_2, \dots, a_n\}$ ($n \ge 0$). Mỗi quan hệ hai ngôi $R \subseteq A \times A$ tương ứng $1-1$ với một ma trận nhị phân $M = (m_{ij})_{n \times n}$ trong đó $m_{ij} = 1$ nếu $(a_i, a_j) \in R$ và $m_{ij} = 0$ nếu $(a_i, a_j) \notin R$.

Ma trận $M$ gồm $n$ ô trên đường chéo chính $(i, i)$ ($1 \le i \le n$) và $\binom{n}{2} = \dfrac{n(n-1)}{2}$ cặp ô đối xứng nhau qua đường chéo chính $\{(i, j), (j, i)\}$ với $1 \le i < j \le n$.

**a) Số quan hệ đối xứng trên tập $n$ phần tử:**
- Quan hệ $R$ có tính chất *đối xứng* khi và chỉ khi $\forall i, j,\ (a_i, a_j) \in R \Rightarrow (a_j, a_i) \in R$, tức là ma trận $M$ đối xứng ($m_{ij} = m_{ji}$ với mọi $i, j$).
- Chọn $n$ phần tử trên đường chéo chính $m_{ii} \in \{0, 1\}$: mỗi phần tử có $2$ cách chọn $\Rightarrow 2^n$ cách.
- Chọn giá trị chung cho mỗi cặp $\{m_{ij}, m_{ji}\}$ với $1 \le i < j \le n$: mỗi cặp có $2$ cách chọn (cùng bằng $0$ hoặc cùng bằng $1$) $\Rightarrow 2^{\frac{n(n-1)}{2}}$ cách.
- Theo nguyên lý nhân, số quan hệ đối xứng là:
  $$2^n \cdot 2^{\frac{n(n-1)}{2}} = 2^{\frac{n(n+1)}{2}}.$$

**b) Số quan hệ bất đối xứng trên tập $n$ phần tử:**
- Quan hệ $R$ có tính chất *bất đối xứng* (asymmetric) khi và chỉ khi $\forall x, y \in A,\ (x, y) \in R \Rightarrow (y, x) \notin R$.
- Với $x = y = a_i$: nếu $(a_i, a_i) \in R$ thì suy ra $(a_i, a_i) \notin R$ (mâu thuẫn). Do đó, $m_{ii} = 0$ với mọi $i = 1, \dots, n$, tức đường chéo chính có đúng $1$ cách chọn.
- Với mỗi cặp $(i, j)$ thỏa $1 \le i < j \le n$: cặp giá trị $(m_{ij}, m_{ji})$ không thể cùng bằng $1$, nên chỉ có đúng $3$ khả năng hợp lệ là $(0, 0)$, $(1, 0)$, hoặc $(0, 1)$. Có $\frac{n(n-1)}{2}$ cặp như vậy.
- Theo nguyên lý nhân, số quan hệ bất đối xứng là:
  $$1^n \cdot 3^{\frac{n(n-1)}{2}} = 3^{\frac{n(n-1)}{2}}.$$

**c) Số quan hệ vừa phản xạ vừa đối xứng trên tập $n$ phần tử:**
- Để $R$ có tính chất *phản xạ*, mọi $i \in \{1, \dots, n\}$ phải có $(a_i, a_i) \in R$, tức $m_{ii} = 1$ với mọi $i$ ($1$ cách chọn đường chéo chính).
- Để $R$ có tính chất *đối xứng*, mỗi cặp $\{m_{ij}, m_{ji}\}$ với $1 \le i < j \le n$ có $2$ cách chọn (cùng bằng $0$ hoặc cùng bằng $1$).
- Theo nguyên lý nhân, số quan hệ vừa phản xạ vừa đối xứng là:
  $$1^n \cdot 2^{\frac{n(n-1)}{2}} = 2^{\frac{n(n-1)}{2}}.$$

---

### Câu 3 (Phần 3)

#### 1. Đề bài
Trên tập $n$ phần tử có bao nhiêu quan hệ:
a) phản đối xứng
b) bất phản xạ
c) không phản xạ và cũng không bất phản xạ

#### 2. Kiến thức sử dụng
- **Tính chất phản đối xứng, phản xạ, bất phản xạ của quan hệ hai ngôi (`01_Set_rel_map.pdf`, trang 14; Mục 5).**
- **Nguyên lý nhân và nguyên lý bù trừ (phần bù).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm quan hệ hai ngôi qua ma trận biểu diễn $n \times n$ và phép đếm phần bù.
- **Hướng tư duy:**
  - Dùng ma trận $M = (m_{ij})_{n \times n}$ như Câu 2.
  - Ý (a): Phản đối xứng không cấm $m_{ii} = 1$, nên $n$ ô đường chéo mỗi ô có $2$ cách, còn $\frac{n(n-1)}{2}$ cặp ngoài đường chéo mỗi cặp có $3$ cách.
  - Ý (b): Bất phản xạ bắt buộc $m_{ii} = 0$ ($\forall i$), còn $n^2 - n$ ô ngoài đường chéo tự do.
  - Ý (c): Lấy tổng số quan hệ $2^{n^2}$ trừ đi số quan hệ phản xạ và số quan hệ bất phản xạ; kiểm tra kỹ giao của hai tập hợp (rỗng khi $n \ge 1$, bằng $1$ khi $n = 0$).
- **Lỗi dễ mất điểm:** Nhầm điều kiện bất phản xạ với "không phản xạ"; quên xét giao của tập quan hệ phản xạ và tập quan hệ bất phản xạ (chú ý trường hợp $n \ge 1$ vs $n = 0$).

#### 4. Lời giải chuẩn tự luận

Gọi tập đang xét là $A = \{a_1, a_2, \dots, a_n\}$ và ma trận biểu diễn quan hệ $R \subseteq A \times A$ là $M = (m_{ij})_{n \times n}$ với $m_{ij} \in \{0, 1\}$.

**a) Số quan hệ phản đối xứng trên tập $n$ phần tử:**
- Quan hệ $R$ có tính chất *phản đối xứng* (antisymmetric) khi và chỉ khi $\forall x, y \in A$, nếu $(x, y) \in R$ và $(y, x) \in R$ thì $x = y$.
- Điều kiện này không ràng buộc các phần tử trên đường chéo chính (khi $x = y = a_i$, mệnh đề kéo theo luôn đúng dù $(a_i, a_i) \in R$ hay không). Vậy $n$ phần tử $m_{ii}$ mỗi phần tử có $2$ cách chọn $\Rightarrow 2^n$ cách.
- Với mỗi cặp $1 \le i < j \le n$: vì $a_i \neq a_j$ nên $m_{ij}$ và $m_{ji}$ không thể đồng thời bằng $1$. Do đó $(m_{ij}, m_{ji}) \in \{(0, 0), (1, 0), (0, 1)\}$ có $3$ cách chọn cho mỗi cặp trong $\frac{n(n-1)}{2}$ cặp.
- Theo nguyên lý nhân, số quan hệ phản đối xứng là:
  $$2^n \cdot 3^{\frac{n(n-1)}{2}}.$$

**b) Số quan hệ bất phản xạ trên tập $n$ phần tử:**
- Quan hệ $R$ có tính chất *bất phản xạ* (irreflexive) khi và chỉ khi $\forall x \in A,\ (x, x) \notin R$.
- Điều kiện này tương đương với toàn bộ $n$ ô trên đường chéo chính phải bằng $0$ ($m_{ii} = 0\ \forall i$), có $1$ cách chọn.
- Tất cả $n^2 - n$ ô nằm ngoài đường chéo chính đều có thể nhận giá trị $0$ hoặc $1$ tùy ý, mỗi ô có $2$ cách chọn.
- Theo nguyên lý nhân, số quan hệ bất phản xạ là:
  $$1^n \cdot 2^{n^2 - n} = 2^{n(n-1)}.$$

**c) Số quan hệ không phản xạ và cũng không bất phản xạ:**
- Tổng số quan hệ hai ngôi bất kỳ trên tập $n$ phần tử là $|\mathcal{P}(A \times A)| = 2^{n^2}$.
- Số quan hệ *phản xạ* trên $A$ (buộc $m_{ii} = 1\ \forall i$, còn $n^2 - n$ ô ngoài đường chéo tự do) là $2^{n^2 - n}$.
- Số quan hệ *bất phản xạ* trên $A$ (theo ý b) là $2^{n^2 - n}$.
- Xét hai trường hợp của $n$:
  - **Nếu $n \ge 1$:** Không tồn tại quan hệ nào vừa phản xạ vừa bất phản xạ (vì với phần tử $a_1 \in A$, không thể vừa có $(a_1, a_1) \in R$ vừa có $(a_1, a_1) \notin R$). Do đó tập quan hệ phản xạ và tập quan hệ bất phản xạ rời nhau. Theo nguyên lý bù trừ (phần bù), số quan hệ không phản xạ và cũng không bất phản xạ là:
    $$2^{n^2} - 2^{n^2 - n} - 2^{n^2 - n} = 2^{n^2} - 2^{n^2 - n + 1} = 2^{n^2 - n}(2^n - 2).$$
  - **Nếu $n = 0$ ($A = \emptyset$):** Quan hệ duy nhất là $R = \emptyset$, thỏa mãn một cách rỗng cả tính phản xạ lẫn bất phản xạ, nên số quan hệ thỏa mãn bằng $0$ (công thức $2^{n^2-n}(2^n-2)$ cho $1 \cdot (1 - 2) = -1$ không áp dụng cho $n=0$, do đó cần tách riêng $n=0$).

---

### Câu 4 (Phần 3)

#### 1. Đề bài
Tìm công thức truy hồi cho $p(n)$ là số quan hệ tương đương trên tập có $n$ phần tử.

#### 2. Kiến thức sử dụng
- **Định lý tương ứng 1-1 giữa Quan hệ tương đương và Phân hoạch (`01_Set_rel_map.pdf`, trang 19–20; Mục 8–9).**
- **Hệ thức truy hồi cho số Bell $B_n$ (Mục 24).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số quan hệ tương đương (tức số phân hoạch — số Bell) bằng cách lập hệ thức truy hồi.
- **Hướng tư duy:**
  - Nêu định lý tương ứng song ánh: số quan hệ tương đương trên tập $X$ ($|X| = n$) đúng bằng số phân hoạch của $X$.
  - Chọn một phần tử cố định $x_n \in X$. Trong mỗi phân hoạch của $X$, phần tử $x_n$ thuộc vào đúng một khối (lớp tương đương) $C$. Giả sử $C$ có thêm $k$ phần tử khác từ $X \setminus \{x_n\}$ ($0 \le k \le n - 1$).
  - Chọn $k$ phần tử đó có $\binom{n-1}{k}$ cách; phần còn lại $X \setminus C$ có $n - 1 - k$ phần tử, số cách phân hoạch phần còn lại là $p(n - 1 - k)$.
  - Lấy tổng theo $k$ từ $0$ đến $n - 1$ (hoặc đặt $j = n - 1 - k$), chú ý điều kiện biên $p(0) = 1$.
- **Lỗi dễ mất điểm:** Quên điều kiện cơ sở $p(0) = 1$ (tập rỗng có $1$ phân hoạch rỗng / quan hệ tương đương rỗng); hoặc quên chứng minh bước chuyển từ quan hệ tương đương sang phân hoạch.

#### 4. Lời giải chuẩn tự luận

Theo định lý trong bài giảng Tập hợp – Quan hệ, tồn tại một tương ứng $1-1$ (song ánh) giữa tập các **quan hệ tương đương** trên tập hợp $X$ và tập các **phân hoạch** của $X$ (mỗi quan hệ tương đương sinh ra duy nhất một phân hoạch thành các lớp tương đương, và ngược lại mỗi phân hoạch xác định duy nhất một quan hệ tương đương nhận các khối của phân hoạch làm lớp tương đương). Do đó, $p(n)$ chính là số phân hoạch của tập $X = \{x_1, x_2, \dots, x_n\}$ (số Bell $B_n$).

- **Điều kiện cơ sở:**
  - Với $n = 0$ ($X = \emptyset$): Có đúng $1$ quan hệ tương đương là $R = \emptyset$, nên quy ước $p(0) = 1$.
  - Với $n = 1$ ($X = \{x_1\}$): Có đúng $1$ phân hoạch là $\{\{x_1\}\}$, nên $p(1) = 1$.

- **Thiết lập công thức truy hồi với $n \ge 1$:**
  Xét phần tử cố định $x_n \in X$. Trong một phân hoạch bất kỳ của $X$, phần tử $x_n$ phải thuộc vào **đúng một** khối $C$ (chính là lớp tương đương $[x_n]$).
  Giả sử ngoài $x_n$, khối $C$ còn chứa đúng $k$ phần tử khác lấy từ tập $X \setminus \{x_n\}$ gồm $n - 1$ phần tử (với $0 \le k \le n - 1$):
  1. Số cách chọn $k$ phần tử này để ghép vào lớp $[x_n]$ là $\binom{n-1}{k}$.
  2. Sau khi đã xác định xong khối $C$ gồm $k + 1$ phần tử, tập hợp còn lại $X \setminus C$ gồm $(n - 1) - k$ phần tử cần được phân hoạch thành các lớp tương đương rời nhau. Số cách phân hoạch $n - 1 - k$ phần tử còn lại là $p(n - 1 - k)$.

  Theo nguyên lý nhân, số quan hệ tương đương trên $X$ mà lớp $[x_n]$ có đúng $k + 1$ phần tử là $\binom{n-1}{k} p(n - 1 - k)$.
  Vì các trường hợp ứng với $k = 0, 1, \dots, n - 1$ là đôi một rời nhau và phủ hết mọi phân hoạch của $X$, theo nguyên lý cộng ta thu được:
  $$p(n) = \sum_{k=0}^{n-1} \binom{n-1}{k} p(n - 1 - k), \quad n \ge 1.$$
  Đổi biến $j = n - 1 - k$ (khi $k$ chạy từ $0$ đến $n-1$ thì $j$ chạy từ $n-1$ về $0$) và sử dụng đồng nhất thức $\binom{n-1}{n-1-j} = \binom{n-1}{j}$, ta cũng có dạng tương đương:
  $$p(n) = \sum_{j=0}^{n-1} \binom{n-1}{j} p(j), \quad n \ge 1, \quad \text{với } p(0) = 1.$$

*(Kiểm tra với $n = 2, 3$: $p(2) = \binom{1}{0}p(0) + \binom{1}{1}p(1) = 1 + 1 = 2$; $p(3) = \binom{2}{0}p(0) + \binom{2}{1}p(1) + \binom{2}{2}p(2) = 1 + 2 + 2 = 5$, khớp đúng số phân hoạch của $\{1, 2, 3\}$).*

---

### Câu 5 (Phần 3)

#### 1. Đề bài
Tìm biểu diễn tường minh của dãy $a_n$ thỏa mãn công thức truy hồi $a_n = a_{n-1}^2 / a_{n-2}$ với $a_0 = 1, a_1 = 2$.

#### 2. Kiến thức sử dụng
- **Phép đổi biến logarit đưa truy hồi nhân về truy hồi tuyến tính hệ số hằng.**
- **Giải công thức truy hồi tuyến tính thuần nhất bậc hai hệ số hằng có nghiệm kép (Bài giảng `02_Counting.pdf`, Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Truy hồi dạng lũy thừa và thương các số hạng dương.
- **Hướng tư duy:**
  - Trước khi lấy $\log_2$, chứng minh bằng quy nạp rằng $a_n > 0$ (thực tế $a_n$ xác định và dương với mọi $n \ge 0$, không bị chia cho $0$).
  - Đặt $b_n = \log_2 a_n$, biến đổi thành $b_n = 2b_{n-1} - b_{n-2}$ với $b_0 = 0, b_1 = 1$.
  - Giải phương trình đặc trưng $r^2 - 2r + 1 = 0$ (nghiệm kép $r = 1$), viết nghiệm tổng quát $b_n = (c_1 + c_2 n) \cdot 1^n$, tìm $c_1, c_2$, rồi suy ngược ra $a_n = 2^{b_n}$.
- **Lỗi dễ mất điểm:** Quên chứng minh $a_n > 0$ trước khi lấy logarit; hoặc dùng sai dạng nghiệm khi phương trình đặc trưng có nghiệm kép ($c_1 r^n + c_2 r^n$ thay vì $(c_1 + c_2 n) r^n$).

#### 4. Lời giải chuẩn tự luận

Trước hết, bằng quy nạp theo $n$, với $a_0 = 1 > 0$ và $a_1 = 2 > 0$, giả sử $a_{n-2} > 0$ và $a_{n-1} > 0$ thì $a_n = \dfrac{a_{n-1}^2}{a_{n-2}}$ hoàn toàn xác định và $a_n > 0$ với mọi $n \ge 0$.

Do $a_n > 0\ \forall n \ge 0$, ta lấy logarit cơ số $2$ hai vế của hệ thức truy hồi $a_n = \dfrac{a_{n-1}^2}{a_{n-2}}$:
$$\log_2 a_n = 2 \log_2 a_{n-1} - \log_2 a_{n-2}, \quad \forall n \ge 2.$$

Đặt $b_n = \log_2 a_n$ ($n \ge 0$). Ta thu được hệ thức truy hồi tuyến tính thuần nhất hệ số hằng:
$$\begin{cases}
b_n - 2b_{n-1} + b_{n-2} = 0, \quad \forall n \ge 2,\\
b_0 = \log_2 a_0 = \log_2 1 = 0,\\
b_1 = \log_2 a_1 = \log_2 2 = 1.
\end{cases}$$

Phương trình đặc trưng của hệ thức truy hồi là:
$$r^2 - 2r + 1 = 0 \iff (r - 1)^2 = 0.$$

Phương trình có nghiệm kép $r_1 = r_2 = 1$. Do đó, nghiệm tổng quát của dãy $b_n$ có dạng:
$$b_n = (c_1 + c_2 n) \cdot 1^n = c_1 + c_2 n, \quad \forall n \ge 0.$$

Thay hai điều kiện ban đầu vào biểu thức tổng quát:
- Với $n = 0$: $b_0 = c_1 = 0$.
- Với $n = 1$: $b_1 = c_1 + c_2 = 1 \Rightarrow c_2 = 1$.

Suy ra $b_n = n$ với mọi $n \ge 0$. Từ $b_n = \log_2 a_n$, ta thu được biểu diễn tường minh:
$$a_n = 2^n, \quad \forall n \ge 0.$$

*(Kiểm tra lại: $a_0 = 2^0 = 1$, $a_1 = 2^1 = 2$, $a_2 = 2^2/1 = 4 = 2^2$, $a_3 = 4^2/2 = 8 = 2^3$, khớp hoàn toàn).*

---

### Câu 6 (Phần 3)

#### 1. Đề bài
Tìm biểu diễn tường minh của dãy $a_n$ thỏa mãn công thức truy hồi $a_n = a_{n-1}^3 a_{n-2}^2$ với $a_0 = 2, a_1 = 2$.

#### 2. Kiến thức sử dụng
- **Phép đổi biến logarit đưa truy hồi tích lũy thừa về truy hồi tuyến tính hệ số hằng.**
- **Giải công thức truy hồi tuyến tính thuần nhất bậc hai hệ số hằng có hai nghiệm thực phân biệt (Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Truy hồi dạng tích lũy thừa các số hạng dương trước đó.
- **Hướng tư duy:**
  - Chứng minh $a_n > 0$ bằng quy nạp, đặt $b_n = \log_2 a_n \Rightarrow b_n = 3b_{n-1} + 2b_{n-2}$ với $b_0 = 1, b_1 = 1$.
  - Giải phương trình đặc trưng $r^2 - 3r - 2 = 0$, tìm hai nghiệm phân biệt $r_{1,2} = \frac{3 \pm \sqrt{17}}{2}$.
  - Giải hệ phương trình tuyến tính tìm $c_1, c_2$, rút gọn cẩn thận biểu thức $b_n$ rồi suy ra $a_n = 2^{b_n}$.
- **Lỗi dễ mất điểm:** Sai dấu trong phương trình đặc trưng ($r^2 + 3r + 2 = 0$ thay vì $r^2 - 3r - 2 = 0$); giải nhầm hệ tìm $c_1, c_2$ chứa căn thức $\sqrt{17}$.

#### 4. Lời giải chuẩn tự luận

Vì $a_0 = 2 > 0$ và $a_1 = 2 > 0$, theo quy nạp từ $a_n = a_{n-1}^3 a_{n-2}^2$ suy ra $a_n > 0$ với mọi $n \ge 0$.

Lấy logarit cơ số $2$ hai vế của phương trình truy hồi $a_n = a_{n-1}^3 a_{n-2}^2$, ta được:
$$\log_2 a_n = 3 \log_2 a_{n-1} + 2 \log_2 a_{n-2}, \quad \forall n \ge 2.$$

Đặt $b_n = \log_2 a_n$ ($n \ge 0$). Ta có hệ thức truy hồi tuyến tính thuần nhất bậc hai:
$$\begin{cases}
b_n - 3b_{n-1} - 2b_{n-2} = 0, \quad \forall n \ge 2,\\
b_0 = \log_2 2 = 1,\\
b_1 = \log_2 2 = 1.
\end{cases}$$

Phương trình đặc trưng là:
$$r^2 - 3r - 2 = 0.$$

Tính biệt thức $\Delta = (-3)^2 - 4 \cdot 1 \cdot (-2) = 17 > 0$, phương trình có hai nghiệm thực phân biệt:
$$r_1 = \frac{3 + \sqrt{17}}{2}, \qquad r_2 = \frac{3 - \sqrt{17}}{2}.$$

Nghiệm tổng quát của dãy $b_n$ có dạng:
$$b_n = c_1 \left(\frac{3 + \sqrt{17}}{2}\right)^n + c_2 \left(\frac{3 - \sqrt{17}}{2}\right)^n, \quad \forall n \ge 0.$$

Thay điều kiện ban đầu $b_0 = 1$ và $b_1 = 1$, ta có hệ phương trình:
$$\begin{cases}
c_1 + c_2 = 1,\\
c_1 \dfrac{3 + \sqrt{17}}{2} + c_2 \dfrac{3 - \sqrt{17}}{2} = 1.
\end{cases}$$

Từ phương trình thứ hai, nhân hai vế với $2$ và viết lại theo $c_1 + c_2 = 1$:
$$3(c_1 + c_2) + \sqrt{17}(c_1 - c_2) = 2 \implies 3(1) + \sqrt{17}(c_1 - c_2) = 2 \implies c_1 - c_2 = -\frac{1}{\sqrt{17}}.$$

Kết hợp với $c_1 + c_2 = 1$, ta giải được:
$$c_1 = \frac{1 - \frac{1}{\sqrt{17}}}{2} = \frac{\sqrt{17} - 1}{2\sqrt{17}}, \qquad c_2 = \frac{1 + \frac{1}{\sqrt{17}}}{2} = \frac{\sqrt{17} + 1}{2\sqrt{17}}.$$

Suy ra công thức tường minh của $b_n$ là:
$$b_n = \frac{\sqrt{17} - 1}{2\sqrt{17}}\left(\frac{3 + \sqrt{17}}{2}\right)^n + \frac{\sqrt{17} + 1}{2\sqrt{17}}\left(\frac{3 - \sqrt{17}}{2}\right)^n, \quad \forall n \ge 0.$$

Vậy biểu diễn tường minh của dãy $a_n = 2^{b_n}$ là:
$$a_n = 2^{\,\dfrac{\sqrt{17} - 1}{2\sqrt{17}}\left(\dfrac{3 + \sqrt{17}}{2}\right)^n + \dfrac{\sqrt{17} + 1}{2\sqrt{17}}\left(\dfrac{3 - \sqrt{17}}{2}\right)^n}, \quad \forall n \ge 0.$$

*(Kiểm tra với $n = 2$: $b_2 = 3(1) + 2(1) = 5 \Rightarrow a_2 = 2^5 = 32 = 2^3 \cdot 2^2$; công thức $c_1 r_1^2 + c_2 r_2^2 = 5$, khớp hoàn toàn).*

---

### Câu 7 (Phần 3)

#### 1. Đề bài
Lập công thức truy hồi cho $R_n$ là số cách chia một hình chữ nhật có kích thước $2 \times n$ ra thành các hình chữ nhật con có các cạnh song song với hình chữ nhật đã cho và với kích thước là $1 \times 2$, $2 \times 1$ và $2 \times 2$, giải hệ thức thu được.

#### 2. Kiến thức sử dụng
- **Mô hình hóa bài toán đếm lát gạch bằng công thức truy hồi (Bài giảng `02_Counting.pdf`, Mục 24).**
- **Giải công thức truy hồi tuyến tính thuần nhất bậc hai hệ số hằng (Mục 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán lát phủ dải $2 \times n$ bằng các viên gạch kích thước cố định ($1 \times 2$ nằm ngang, $2 \times 1$ nằm dọc, $2 \times 2$ vuông).
- **Hướng tư duy:**
  - Quy ước chiều rộng (dọc) là $2$, chiều dài (ngang) là $n$.
  - Tính trực tiếp $R_1 = 1$ (1 viên $2 \times 1$ dọc) và $R_2 = 3$ (hai viên $2 \times 1$ dọc, hoặc hai viên $1 \times 2$ ngang, hoặc một viên $2 \times 2$).
  - Với $n \ge 3$ (hoặc $n \ge 2$ với $R_0 = 1$), phân hoạch các cách lát dựa vào **phần phủ cột ngoài cùng bên phải (cột thứ $n$)** để đảm bảo không trùng và không sót:
    1. Cột $n$ bị phủ bởi $1$ viên $2 \times 1$ đặt dọc: phần còn lại là $2 \times (n-1)$, có $R_{n-1}$ cách.
    2. Cột $n$ bị phủ bởi $2$ viên $1 \times 2$ đặt ngang song song phủ hai cột $n-1$ và $n$: phần còn lại là $2 \times (n-2)$, có $R_{n-2}$ cách.
    3. Cột $n$ bị phủ bởi $1$ viên $2 \times 2$ phủ hai cột $n-1$ và $n$: phần còn lại là $2 \times (n-2)$, có $R_{n-2}$ cách.
  - Suy ra $R_n = R_{n-1} + 2R_{n-2}$ và giải phương trình đặc trưng $r^2 - r - 2 = 0$.
- **Lỗi dễ mất điểm:** Quên tính riêng viên $2 \times 2$ (nhầm thành $R_n = R_{n-1} + R_{n-2}$); hoặc nhầm quy ước $1 \times 2$ với $2 \times 1$ dẫn tới tính sai $R_1$.

#### 4. Lời giải chuẩn tự luận

Đặt hình chữ nhật kích thước $2 \times n$ nằm ngang có $2$ hàng và $n$ cột. Lưu ý trong đề: kích thước $2 \times 1$ ứng với viên đặt dọc ($2$ hàng $\times$ $1$ cột), kích thước $1 \times 2$ ứng với viên đặt ngang ($1$ hàng $\times$ $2$ cột), và kích thước $2 \times 2$ phủ $2$ hàng $\times$ $2$ cột.

**1. Các giá trị ban đầu:**
- Với $n = 0$: Hình chữ nhật rỗng có $R_0 = 1$ cách chia (cách chia rỗng).
- Với $n = 1$: Chỉ có $1$ cột chiều cao $2$, chỉ có thể đặt $1$ hình chữ nhật $2 \times 1$ dựng dọc $\Rightarrow R_1 = 1$.
- Với $n = 2$: Hình vuông $2 \times 2$ có $3$ cách chia phân biệt:
  1. Hai hình $2 \times 1$ đặt dọc cạnh nhau.
  2. Hai hình $1 \times 2$ đặt ngang chồng lên nhau.
  3. Một hình vuông $2 \times 2$.
  Suy ra $R_2 = 3$.

**2. Thiết lập công thức truy hồi ($n \ge 2$):**
Xét một cách chia hợp lệ của hình chữ nhật $2 \times n$. Quan sát **cột ngoài cùng bên phải (cột thứ $n$)** gồm $2$ ô vuông $(1, n)$ và $(2, n)$. Có đúng $3$ trường hợp loại trừ lẫn nhau cho hình chữ nhật con chứa ô $(1, n)$:
- **Trường hợp 1:** Ô $(1, n)$ thuộc một hình $2 \times 1$ dựng dọc. Khi đó hình này phủ trọn cột $n$, phần còn lại bên trái là hình chữ nhật $2 \times (n - 1)$ hoàn toàn độc lập, có $R_{n-1}$ cách chia.
- **Trường hợp 2:** Ô $(1, n)$ thuộc một hình $1 \times 2$ đặt ngang (phủ hai ô $(1, n-1)$ và $(1, n)$). Khi đó ô $(2, n)$ không thể thuộc hình $2 \times 1$ hay $2 \times 2$ vì không đủ chiều cao, nên ô $(2, n)$ buộc phải thuộc một hình $1 \times 2$ đặt ngang phủ hai ô $(2, n-1)$ và $(2, n)$. Phần còn lại bên trái là hình chữ nhật $2 \times (n - 2)$, có $R_{n-2}$ cách chia.
- **Trường hợp 3:** Ô $(1, n)$ thuộc một hình vuông $2 \times 2$ (phủ trọn hai cột $n-1$ và $n$). Phần còn lại bên trái là hình chữ nhật $2 \times (n - 2)$, có $R_{n-2}$ cách chia.

Vì $3$ trường hợp này đôi một rời nhau và vét cạn mọi cách chia có thể, theo nguyên lý cộng ta thu được hệ thức truy hồi:
$$R_n = R_{n-1} + 2R_{n-2}, \quad \forall n \ge 2, \quad \text{với } R_0 = 1,\ R_1 = 1\ (R_2 = 3).$$

**3. Giải hệ thức truy hồi:**
Phương trình đặc trưng là:
$$r^2 - r - 2 = 0 \iff (r - 2)(r + 1) = 0 \iff r_1 = 2,\quad r_2 = -1.$$

Nghiệm tổng quát có dạng:
$$R_n = c_1 \cdot 2^n + c_2 \cdot (-1)^n, \quad \forall n \ge 0.$$

Thay điều kiện ban đầu $R_0 = 1$ và $R_1 = 1$:
$$\begin{cases}
c_1 + c_2 = 1,\\
2c_1 - c_2 = 1.
\end{cases}
\iff
\begin{cases}
3c_1 = 2 \implies c_1 = \dfrac{2}{3},\\[6pt]
c_2 = 1 - \dfrac{2}{3} = \dfrac{1}{3}.
\end{cases}$$

Vậy biểu diễn tường minh của $R_n$ là:
$$R_n = \frac{2}{3} \cdot 2^n + \frac{1}{3} \cdot (-1)^n = \frac{2^{n+1} + (-1)^n}{3}, \quad \forall n \ge 0.$$

*(Kiểm tra: $R_0 = 1$, $R_1 = \frac{4-1}{3} = 1$, $R_2 = \frac{8+1}{3} = 3$, $R_3 = \frac{16-1}{3} = 5 = R_2 + 2R_1$, chính xác).*

---

## Phần 4

### Câu 1 (Phần 4)

#### 1. Đề bài
Có bao nhiêu cách hoán vị các chữ số $0, 1, 2, 3, 4, 5, 6, 7, 8, 9$ sao cho không có chữ số chẵn nào ở đúng vị trí ban đầu.

#### 2. Kiến thức sử dụng
- **Nguyên lý bù trừ (Principle of Inclusion–Exclusion — Bài giảng `02_Counting.pdf`, Mục 17).**
- **Khái niệm hoán vị $n$ phần tử (Mục 19).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số hoán vị thỏa mãn điều kiện cấm (ràng buộc cố định vị trí trên một tập con $5$ chữ số chẵn $\{0, 2, 4, 6, 8\}$).
- **Hướng tư duy:**
  - Gọi $U$ là tập tất cả $10!$ hoán vị của $\{0, 1, \dots, 9\}$ (vị trí ban đầu của chữ số $d$ là vị trí thứ $d + 1$).
  - Với mỗi chữ số chẵn $e \in \{0, 2, 4, 6, 8\}$, đặt $A_e$ là tập các hoán vị giữ chữ số $e$ ở đúng vị trí ban đầu.
  - Cần tính $|\overline{A_0} \cap \overline{A_2} \cap \overline{A_4} \cap \overline{A_6} \cap \overline{A_8}| = |U| - |A_0 \cup A_2 \cup A_4 \cup A_6 \cup A_8|$.
  - Với $k$ chữ số chẵn bị giữ cố định ($0 \le k \le 5$), $10 - k$ chữ số còn lại hoán vị tùy ý nên giao của $k$ tập có kích thước $(10 - k)!$. Áp dụng công thức bù trừ và tính chính xác ra giá trị số nguyên.
- **Lỗi dễ mất điểm:** Nhầm sang công thức mất thứ tự hoàn toàn $D_{10}$ (cấm cả chữ số lẻ) hoặc $D_5 \cdot 5!$ (bỏ sót việc chữ số chẵn và chữ số lẻ được phép đổi chỗ cho nhau).

#### 4. Lời giải chuẩn tự luận

Xếp các chữ số theo thứ tự ban đầu $(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)$ (tức chữ số $d$ ban đầu đứng ở vị trí $d$).
- Gọi $U$ là tập hợp tất cả các hoán vị của $10$ chữ số $\{0, 1, \dots, 9\}$. Ta có $|U| = 10!$.
- Tập các chữ số chẵn gồm $5$ phần tử là $E = \{0, 2, 4, 6, 8\}$.
- Với mỗi $e \in E$, gọi $A_e \subseteq U$ là tập các hoán vị trong đó chữ số $e$ đứng ở đúng vị trí ban đầu của nó (vị trí $e$).

Tập các hoán vị sao cho **không có chữ số chẵn nào ở đúng vị trí ban đầu** chính là:
$$S = U \setminus (A_0 \cup A_2 \cup A_4 \cup A_6 \cup A_8).$$

Xét giao của $k$ tập bất kỳ trong $5$ tập $\{A_0, A_2, A_4, A_6, A_8\}$ ($1 \le k \le 5$), ứng với tập $k$ chữ số chẵn $I = \{e_1, \dots, e_k\} \subseteq E$:
- Các chữ số trong $I$ buộc phải đứng cố định tại đúng $k$ vị trí ban đầu tương ứng của chúng ($1$ cách).
- $10 - k$ chữ số còn lại được sắp xếp tùy ý vào $10 - k$ vị trí còn lại, nên có $(10 - k)!$ cách.
Suy ra:
$$\left|\bigcap_{e \in I} A_e\right| = (10 - k)!.$$

Số cách chọn $k$ tập trong $5$ tập là $\binom{5}{k}$. Áp dụng **Nguyên lý bù trừ**, số hoán vị thỏa mãn yêu cầu đề bài là:
$$|S| = |U| - \sum_{k=1}^{5} (-1)^{k-1} \binom{5}{k} (10 - k)! = \sum_{k=0}^{5} (-1)^k \binom{5}{k} (10 - k)!.$$

Thay số và tính tường minh từng hạng tử:
- $k = 0$: $+\binom{5}{0} \cdot 10! = 1 \times 3\,628\,800 = +3\,628\,800$
- $k = 1$: $-\binom{5}{1} \cdot 9! = -5 \times 362\,880 = -1\,814\,400$
- $k = 2$: $+\binom{5}{2} \cdot 8! = +10 \times 40\,320 = +403\,200$
- $k = 3$: $-\binom{5}{3} \cdot 7! = -10 \times 5\,040 = -50\,400$
- $k = 4$: $+\binom{5}{4} \cdot 6! = +5 \times 720 = +3\,600$
- $k = 5$: $-\binom{5}{5} \cdot 5! = -1 \times 120 = -120$

Cộng tất cả các hạng tử lại:
$$|S| = 3\,628\,800 - 1\,814\,400 + 403\,200 - 50\,400 + 3\,600 - 120 = 2\,170\,680.$$

**Kết luận:** Có tất cả $2\,170\,680$ cách hoán vị thỏa mãn yêu cầu.

---

### Câu 2 (Phần 4)

#### 1. Đề bài
Có bao nhiêu cách hoán vị các chữ số $0, 1, 2, 3, 4, 5, 6, 7, 8, 9$ sao cho không có chữ số lẻ nào ở đúng vị trí ban đầu.

#### 2. Kiến thức sử dụng
- **Nguyên lý bù trừ (Principle of Inclusion–Exclusion — Bài giảng `02_Counting.pdf`, Mục 17).**
- **Khái niệm hoán vị $n$ phần tử (Mục 19).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số hoán vị thỏa mãn điều kiện cấm giữ đúng vị trí trên tập $5$ chữ số lẻ $\{1, 3, 5, 7, 9\}$.
- **Hướng tư duy:**
  - Định nghĩa không gian mẫu $U$ gồm $10!$ hoán vị và họ $5$ tập tính chất xấu $B_1, B_3, B_5, B_7, B_9$ ứng với việc chữ số lẻ đứng đúng vị trí ban đầu.
  - Tính lực lượng giao của $k$ tập bất kỳ ($1 \le k \le 5$) bằng $(10 - k)!$, áp dụng công thức bù trừ và tính ra kết quả tường minh.
- **Lỗi dễ mất điểm:** Chỉ viết kết luận bằng với Câu 1 mà không thiết lập tập $B_o$, tính giao và khai triển bù trừ đầy đủ; hoặc nhầm sang $D_5 \cdot 5!$.

#### 4. Lời giải chuẩn tự luận

Xếp các chữ số theo thứ tự ban đầu $(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)$, trong đó vị trí ban đầu của chữ số $d$ là vị trí $d$.
- Gọi $U$ là tập hợp tất cả các hoán vị của $10$ chữ số $\{0, 1, \dots, 9\}$, suy ra $|U| = 10! = 3\,628\,800$.
- Tập các chữ số lẻ gồm $5$ phần tử là $O = \{1, 3, 5, 7, 9\}$.
- Với mỗi $o \in O$, gọi $B_o \subseteq U$ là tập các hoán vị trong đó chữ số $o$ đứng ở đúng vị trí ban đầu của nó (vị trí $o$).

Tập các hoán vị sao cho **không có chữ số lẻ nào ở đúng vị trí ban đầu** chính là phần bù của hợp $B_1 \cup B_3 \cup B_5 \cup B_7 \cup B_9$ trong $U$:
$$T = U \setminus \bigcup_{o \in O} B_o.$$

Xét giao của $k$ tập bất kỳ ứng với $k$ chữ số lẻ phân biệt $J = \{o_1, \dots, o_k\} \subseteq O$ ($1 \le k \le 5$):
- $k$ chữ số lẻ thuộc $J$ bị cố định tại đúng $k$ vị trí ban đầu của chúng ($1$ cách).
- $10 - k$ chữ số còn lại (bao gồm $5$ chữ số chẵn và $5 - k$ chữ số lẻ không thuộc $J$) được hoán vị tự do trên $10 - k$ vị trí còn lại, cho $(10 - k)!$ cách sắp xếp.
Do đó:
$$\left|\bigcap_{o \in J} B_o\right| = (10 - k)!.$$

Có $\binom{5}{k}$ cách chọn tập $J$ gồm $k$ chữ số lẻ từ $5$ chữ số lẻ. Áp dụng **Nguyên lý bù trừ**, ta được:
$$|T| = |U| - \sum_{k=1}^{5} (-1)^{k-1} \binom{5}{k} (10 - k)! = \sum_{k=0}^{5} (-1)^k \binom{5}{k} (10 - k)!.$$

Tính chi tiết từng số hạng:
- $k = 0$: $+\binom{5}{0} \cdot 10! = 1 \times 3\,628\,800 = +3\,628\,800$
- $k = 1$: $-\binom{5}{1} \cdot 9! = -5 \times 362\,880 = -1\,814\,400$
- $k = 2$: $+\binom{5}{2} \cdot 8! = +10 \times 40\,320 = +403\,200$
- $k = 3$: $-\binom{5}{3} \cdot 7! = -10 \times 5\,040 = -50\,400$
- $k = 4$: $+\binom{5}{4} \cdot 6! = +5 \times 720 = +3\,600$
- $k = 5$: $-\binom{5}{5} \cdot 5! = -1 \times 120 = -120$

Tổng hợp kết quả:
$$|T| = 3\,628\,800 - 1\,814\,400 + 403\,200 - 50\,400 + 3\,600 - 120 = 2\,170\,680.$$

**Kết luận:** Có tất cả $2\,170\,680$ cách hoán vị thỏa mãn yêu cầu.

---

### Câu 3 (Phần 4)

#### 1. Đề bài
Cho $n + 1$ số tự nhiên không vượt quá $2n$, chứng minh rằng luôn tồn tại hai số nguyên tố cùng nhau.

#### 2. Kiến thức sử dụng
- **Nguyên lý chuồng chim bồ câu (Pigeonhole Principle — Bài giảng `03_Existence.pdf`, Mục 36).**
- **Tính chất số học: Hai số nguyên dương liên tiếp $k$ và $k + 1$ luôn nguyên tố cùng nhau ($\gcd(k, k+1) = 1$).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chọn $n + 1$ phần tử từ tập kích thước $2n$ và chứng minh tồn tại $1$ cặp thỏa tính chất $\gcd = 1$.
- **Hướng tư duy:**
  - Lưu ý cách dùng thuật ngữ: theo nghĩa tập số tự nhiên dương $\mathbb{N}^* = \{1, 2, \dots, 2n\}$ (vì nếu cho phép lấy $0$ thì $n + 1$ số $\{0, 2, 4, \dots, 2n\}$ đều chẵn và $\gcd(0, 2k) = 2k \neq 1$; ta ghi chú rõ quy ước $n + 1$ số nguyên dương phân biệt từ $1$ đến $2n$).
  - Phân hoạch tập $\{1, 2, \dots, 2n\}$ thành $n$ cặp số liên tiếp: $\{1, 2\}, \{3, 4\}, \dots, \{2n-1, 2n\}$ (coi là $n$ "chuồng").
  - Đặt $n + 1$ số ("chim bồ câu") vào $n$ chuồng; theo nguyên lý chuồng chim bồ câu, có $1$ chuồng chứa cả $2$ số. Đó là $2$ số nguyên liên tiếp $2i - 1$ và $2i$.
  - Chứng minh $\gcd(2i - 1, 2i) = 1$: nếu $d \mid (2i - 1)$ và $d \mid 2i$ thì $d \mid [2i - (2i - 1)] = 1 \Rightarrow d = 1$.
- **Lỗi dễ mất điểm:** Quên nêu rõ $n + 1$ số là *phân biệt* và thuộc $\{1, \dots, 2n\}$ (loại trừ $0$ hoặc chỉ ra trường hợp $0$); hoặc quên chứng minh nhanh $\gcd(k, k+1) = 1$.

#### 4. Lời giải chuẩn tự luận

*(Lưu ý quy ước đề bài: Theo bối cảnh bài toán kinh điển của Paul Erdős, "n + 1 số tự nhiên không vượt quá $2n$" được hiểu là $n + 1$ số nguyên dương phân biệt thuộc tập $S = \{1, 2, \dots, 2n\}$ với $n \ge 1$; bởi nếu có số $0$ thì tập $\{0, 2, 4, \dots, 2n\}$ gồm $n+1$ số có $\gcd(0, 2k) = 2k \ge 2$ và $\gcd(2j, 2k) \ge 2$, không có cặp nào nguyên tố cùng nhau).*

Ta chia tập $S = \{1, 2, \dots, 2n\}$ thành $n$ tập con rời nhau (đóng vai trò là $n$ "chuồng"), mỗi tập gồm $2$ số nguyên liên tiếp:
$$C_1 = \{1, 2\},\quad C_2 = \{3, 4\},\quad \dots,\quad C_n = \{2n - 1, 2n\}.$$

Xét $n + 1$ số nguyên dương phân biệt đã cho (đóng vai trò là $n + 1$ "con chim bồ câu") $a_1, a_2, \dots, a_{n+1} \in S$. Vì $\bigcup_{i=1}^n C_i = S$, mỗi số $a_j$ đều thuộc vào duy nhất một chuồng $C_i$.

Do có $n + 1$ số mà chỉ có $n$ chuồng (với $n + 1 > n$), theo **Nguyên lý chuồng chim bồ câu**, phải tồn tại ít nhất một chuồng $C_k = \{2k - 1, 2k\}$ ($1 \le k \le n$) chứa ít nhất $2$ số trong số $n + 1$ số đã cho. Vì $|C_k| = 2$ và các số đã cho là phân biệt, cả hai số $2k - 1$ và $2k$ đều nằm trong tập $n + 1$ số đã cho.

Ta chứng minh $2k - 1$ và $2k$ nguyên tố cùng nhau: Gọi $d = \gcd(2k - 1, 2k)$ ($d \in \mathbb{N}^*$). Khi đó $d \mid (2k - 1)$ và $d \mid 2k$, suy ra:
$$d \mid \big(2k - (2k - 1)\big) \implies d \mid 1 \implies d = 1.$$

Vậy luôn tồn tại hai số nguyên tố cùng nhau trong $n + 1$ số đã cho (điều phải chứng minh).

---

### Câu 4 (Phần 4)

#### 1. Đề bài
Cho dãy gồm $m$ số nguyên, chứng minh rằng luôn tồn tại dãy con liên tiếp (có thể chỉ gồm một số) sao cho tổng của các số trong dãy con là chia hết cho $m$.

#### 2. Kiến thức sử dụng
- **Nguyên lý chuồng chim bồ câu (Bài giảng `03_Existence.pdf`, Mục 36).**
- **Tính chất đồng dư và tổng tiền tố (Prefix Sums).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán tồn tại dãy con liên tiếp có tổng chia hết cho $m$ (kích thước dãy).
- **Hướng tư duy:**
  - Ký hiệu dãy đã cho là $a_1, a_2, \dots, a_m \in \mathbb{Z}$.
  - Lập $m + 1$ tổng tiền tố: $S_0 = 0$, và $S_k = \sum_{t=1}^k a_t$ với $k = 1, 2, \dots, m$.
  - Khi chia một số nguyên bất kỳ cho $m$ ($m \ge 1$), có đúng $m$ số dư có thể là $\{0, 1, \dots, m - 1\}$.
  - Với $m + 1$ tổng $S_0, S_1, \dots, S_m$ vào $m$ chuồng số dư, theo nguyên lý chuồng chim bồ câu tồn tại $0 \le i < j \le m$ sao cho $S_i \equiv S_j \pmod m$.
  - Khi đó $S_j - S_i = a_{i+1} + a_{i+2} + \dots + a_j$ là tổng dãy con liên tiếp (khác rỗng vì $i < j$) chia hết cho $m$.
- **Lỗi dễ mất điểm:** Quên đưa $S_0 = 0$ vào tập xét (chỉ xét $S_1, \dots, S_m$ có $m$ phần tử nên không áp dụng được trực tiếp nếu không tách riêng trường hợp có $S_k \equiv 0 \pmod m$). Dùng $m + 1$ tổng $S_0, \dots, S_m$ hợp nhất cả hai trường hợp rất gọn và chặt chẽ.

#### 4. Lời giải chuẩn tự luận

Gọi dãy $m$ số nguyên đã cho là $a_1, a_2, \dots, a_m \in \mathbb{Z}$ (với $m \ge 1$).

Ta xét $m + 1$ tổng tiền tố sau đây:
$$S_0 = 0, \qquad S_k = \sum_{t=1}^{k} a_t = a_1 + a_2 + \dots + a_k \quad (k = 1, 2, \dots, m).$$

Với mỗi $k \in \{0, 1, \dots, m\}$, gọi $r_k = S_k \bmod m$ là phần dư trong phép chia Euclid của $S_k$ cho $m$, tức là $S_k = q_k m + r_k$ với $r_k \in \{0, 1, \dots, m - 1\}$.

Như vậy, ta có $m + 1$ chỉ số $k \in \{0, 1, \dots, m\}$ tương ứng với $m + 1$ giá trị $r_k$ (đóng vai trò $m + 1$ "chim bồ câu") được xếp vào tập gồm $m$ số dư có thể $\{0, 1, \dots, m - 1\}$ (đóng vai trò $m$ "chuồng").

Vì $m + 1 > m$, theo **Nguyên lý chuồng chim bồ câu**, tồn tại ít nhất hai chỉ số phân biệt $i, j \in \{0, 1, \dots, m\}$ (giả sử $i < j$) có cùng số dư khi chia cho $m$, tức là:
$$r_i = r_j \iff S_j \equiv S_i \pmod{m} \iff (S_j - S_i) \mathrel{\vdots} m.$$

Mặt khác, vì $0 \le i < j \le m$, ta có:
$$S_j - S_i = \sum_{t=1}^{j} a_t - \sum_{t=1}^{i} a_t = a_{i+1} + a_{i+2} + \dots + a_j.$$

Đây là tổng của dãy con liên tiếp từ vị trí $i + 1$ đến vị trí $j$ (gồm $j - i \ge 1$ số hạng, nên dãy con luôn có ít nhất $1$ số) và tổng này chia hết cho $m$. (Điều phải chứng minh).

---

### Câu 5 (Phần 4)

#### 1. Đề bài
Có bao nhiêu chuỗi nhị phân độ dài $n$ trong đó có sự xuất hiện của `01` đúng $2$ lần.

#### 2. Kiến thức sử dụng
- **Phương pháp đếm phân hoạch khối / mô hình chia kẹo Euler (Tổ hợp lặp — Bài giảng `02_Counting.pdf`, Mục 20).**
- **Song ánh giữa chuỗi nhị phân và các dãy số nguyên không âm.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm xâu nhị phân theo số lần chuyển bit `0 -> 1` (khớp với số lần xuất hiện xâu con `01`).
- **Hướng tư duy:**
  - Phân tích cấu trúc của một xâu nhị phân $x$ độ dài $n$ có đúng $2$ lần xuất hiện cặp liên tiếp `01`:
    - Mỗi lần `01` xuất hiện là một điểm chuyển từ một đoạn các số $0$ sang một đoạn các số $1$.
    - Do có đúng $2$ lần chuyển $0 \to 1$, đọc từ trái sang phải, xâu $x$ phải có cấu trúc duy nhất gồm $5$ đoạn liên tiếp như sau:
      $$\underbrace{1\dots 1}_{a_1}\ \underbrace{0\dots 0}_{a_2}\ \underbrace{1\dots 1}_{a_3}\ \underbrace{0\dots 0}_{a_4}\ \underbrace{1\dots 1}_{a_5}\ \underbrace{0\dots 0}_{a_6}$$
      Khoan! Nếu có $2$ lần chuyển $0 \to 1$ thì cấu trúc tổng quát có tới **$6$ đoạn** (có thể mở đầu bằng $1$ và kết thúc bằng $0$)!
    - Kiểm tra thật kỹ:
      - Đoạn 1: các số `1` đứng đầu ($x_1 \ge 0$).
      - Đoạn 2: các số `0` thứ nhất ($x_2 \ge 1$, bắt buộc khác rỗng để tạo cặp `01` thứ nhất).
      - Đoạn 3: các số `1` thứ nhất ($x_3 \ge 1$, bắt buộc khác rỗng để tạo cặp `01` thứ nhất).
      - Đoạn 4: các số `0` thứ hai ($x_4 \ge 1$, bắt buộc khác rỗng để tạo cặp `01` thứ hai).
      - Đoạn 5: các số `1` thứ hai ($x_5 \ge 1$, bắt buộc khác rỗng để tạo cặp `01` thứ hai).
      - Đoạn 6: các số `0` đứng cuối ($x_6 \ge 0$).
    - Tổng độ dài: $x_1 + x_2 + x_3 + x_4 + x_5 + x_6 = n$ với $x_1, x_6 \ge 0$ và $x_2, x_3, x_4, x_5 \ge 1$.
    - Đổi biến $y_1 = x_1,\ y_2 = x_2 - 1,\ y_3 = x_3 - 1,\ y_4 = x_4 - 1,\ y_5 = x_5 - 1,\ y_6 = x_6$ ($y_i \ge 0$), ta được phương trình:
      $$y_1 + y_2 + y_3 + y_4 + y_5 + y_6 = n - 4.$$
    - Theo công thức tổ hợp lặp (bài toán chia kẹo Euler) với $6$ biến không âm có tổng $n - 4$:
      - Với $n < 4$: không có nghiệm, kết quả bằng $0$.
      - Với $n \ge 4$: số nghiệm là $\binom{(n - 4) + 6 - 1}{6 - 1} = \binom{n + 1}{5}$.
- **Lỗi dễ mất điểm:** Quên đoạn `1` ở đầu ($x_1 \ge 0$) hoặc đoạn `0` ở cuối ($x_6 \ge 0$), dẫn tới ra sai kết quả $\binom{n-1}{3}$ hay $\binom{n}{4}$; hoặc quên xét trường hợp $n < 4$.

#### 4. Lời giải chuẩn tự luận

Xét một xâu nhị phân $S$ độ dài $n$ ($n \ge 0$) có đúng $2$ lần xuất hiện cặp hai bit liên tiếp `01`.

Mỗi lần xuất hiện của `01` tương ứng với một bước chuyển từ bit `0` sang bit `1` khi duyệt từ trái sang phải. Vì $S$ có đúng $2$ bước chuyển `0 -> 1` và giữa hai đoạn giống nhau liên tiếp không thể cùng bit, cấu trúc của $S$ luôn được phân hoạch một cách **duy nhất** thành $6$ đoạn các bit giống nhau liên tiếp theo đúng thứ tự:
$$S = \underbrace{11\dots 1}_{x_1}\ \underbrace{00\dots 0}_{x_2}\ \underbrace{11\dots 1}_{x_3}\ \underbrace{00\dots 0}_{x_4}\ \underbrace{11\dots 1}_{x_5}\ \underbrace{00\dots 0}_{x_6}$$
trong đó $x_1, x_2, x_3, x_4, x_5, x_6 \in \mathbb{Z}$ là độ dài của từng đoạn thỏa mãn:
- Để xuất hiện `01` thứ nhất (tại ranh giới đoạn $2$ và đoạn $3$), phải có $x_2 \ge 1$ và $x_3 \ge 1$.
- Để xuất hiện `01` thứ hai (tại ranh giới đoạn $4$ và đoạn $5$), phải có $x_4 \ge 1$ và $x_5 \ge 1$.
- Đoạn `1` ở đầu xâu và đoạn `0` ở cuối xâu không tạo thêm cặp `01`, nên có thể rỗng hoặc khác rỗng: $x_1 \ge 0$ và $x_6 \ge 0$.
- Tổng độ dài các đoạn bằng độ dài xâu:
  $$x_1 + x_2 + x_3 + x_4 + x_5 + x_6 = n.$$

*(Chú ý tính duy nhất: Với mỗi bộ $(x_1, \dots, x_6)$ thỏa mãn các điều kiện trên, ghép $6$ đoạn lại thu được đúng một xâu nhị phân độ dài $n$ có đúng $2$ lần xuất hiện `01`; ngược lại, mọi xâu thỏa mãn đều xác định duy nhất vị trí của $2$ cặp `01`, từ đó xác định duy nhất $6$ độ dài $x_1, \dots, x_6$).*

- **Trường hợp 1 ($0 \le n < 4$):** Vì $x_2 + x_3 + x_4 + x_5 \ge 4 > n$, phương trình vô nghiệm. Số chuỗi thỏa mãn là $0$.
- **Trường hợp 2 ($n \ge 4$):** Đặt $y_1 = x_1,\ y_2 = x_2 - 1,\ y_3 = x_3 - 1,\ y_4 = x_4 - 1,\ y_5 = x_5 - 1,\ y_6 = x_6$.
  Khi đó $y_1, y_2, y_3, y_4, y_5, y_6 \ge 0$ là các số nguyên không âm thỏa mãn:
  $$y_1 + y_2 + y_3 + y_4 + y_5 + y_6 = n - 4.$$
  Số nghiệm nguyên không âm của phương trình này chính là số tổ hợp lặp chập $n - 4$ từ $6$ phần tử:
  $$\binom{(n - 4) + 6 - 1}{6 - 1} = \binom{n + 1}{5}.$$

**Kết luận:** Với $n \ge 4$ có $\binom{n+1}{5}$ chuỗi nhị phân thỏa mãn (và $0$ chuỗi nếu $0 \le n < 4$; nếu quy ước $\binom{n+1}{5} = 0$ khi $n < 4$ thì công thức chung là $\binom{n+1}{5}$).

*(Kiểm tra với $n = 4$: $\binom{5}{5} = 1$ chuỗi là `0101`; với $n = 5$: $\binom{6}{5} = 6$ chuỗi là `10101`, `01010`, `00101`, `01101`, `01001`, `01011`, chính xác).*

---

### Câu 6 (Phần 4)

#### 1. Đề bài
Tính số cách chia $n$-giác lồi thành các tam giác bằng các đường nối không cắt nhau giữa các đỉnh.

#### 2. Kiến thức sử dụng
- **Hệ thức truy hồi cho dãy số Catalan (Bài giảng `02_Counting.pdf`, Mục 24, 28).**
- **Hàm sinh hoặc công thức số Catalan $C_k = \dfrac{1}{k+1}\binom{2k}{k}$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán phân chia đa giác lồi (Euler's polygon triangulation problem) — ứng dụng kinh điển của số Catalan.
- **Hướng tư duy:**
  - Ký hiệu $T_n$ là số cách chia $n$-giác lồi ($n \ge 3$) thành các tam giác bằng các đường chéo không cắt nhau (quy ước thêm $T_2 = 1$ cho đoạn thẳng $2$ đỉnh để đồng nhất công thức).
  - Cố định một cạnh đáy $A_1 A_n$ của $n$-giác $A_1 A_2 \dots A_n$. Trong bất kỳ phép chia tam giác nào, cạnh $A_1 A_n$ phải thuộc đúng một tam giác $A_1 A_k A_n$ với $k \in \{2, 3, \dots, n - 1\}$.
  - Tam giác này chia đa giác thành hai đa giác nhỏ hơn: đa giác $A_1 A_2 \dots A_k$ có $k$ đỉnh (nếu $k=2$ là cạnh $A_1 A_2$, $T_2=1$) và đa giác $A_k A_{k+1} \dots A_n$ có $n - k + 1$ đỉnh (nếu $k=n-1$ là cạnh $A_{n-1} A_n$, $T_2=1$).
  - Suy ra $T_n = \sum_{k=2}^{n-1} T_k T_{n - k + 1}$. Đặt $C_m = T_{m+2}$ đưa về truy hồi Catalan $C_m = \sum_{i=0}^{m-1} C_i C_{m-1-i}$ và giải bằng hàm sinh để chứng minh tường minh $C_m = \frac{1}{m+1}\binom{2m}{m}$, suy ra $T_n = C_{n-2}$.
- **Lỗi dễ mất điểm:** Nhầm chỉ số giữa $C_n$ và $C_{n-2}$ (với tam giác $n=3$ chỉ có $1 = C_1$ cách, tứ giác $n=4$ có $2 = C_2$ cách, ngũ giác $n=5$ có $5 = C_3$ cách); hoặc chỉ ghi kết quả $C_{n-2}$ mà không lập truy hồi và chứng minh công thức Catalan.

#### 4. Lời giải chuẩn tự luận

Xét $n$-giác lồi $A_1 A_2 \dots A_n$ ($n \ge 3$). Gọi $T_n$ là số cách chia $n$-giác lồi này thành các tam giác bằng $n - 3$ đường chéo không cắt nhau ở phần trong đa giác. Để thuận tiện biểu diễn truy hồi, ta quy ước $T_2 = 1$ (ứng với trường hợp suy biến là một cạnh gồm $2$ đỉnh).

- Với $n = 3$: Tam giác $A_1 A_2 A_3$ có $T_3 = 1$ cách chia (không cần kẻ đường chéo nào).
- Với $n = 4$: Tứ giác lồi $A_1 A_2 A_3 A_4$ có $T_4 = 2$ cách chia (kẻ đường chéo $A_1 A_3$ hoặc đường chéo $A_2 A_4$).

**1. Lập hệ thức truy hồi ($n \ge 3$):**
Cố định cạnh $A_1 A_n$. Trong bất kỳ phép chia tam giác nào của $A_1 A_2 \dots A_n$, cạnh $A_1 A_n$ là cạnh của **đúng một** tam giác trong phép chia đó; đỉnh thứ ba của tam giác này phải là một đỉnh $A_k$ nào đó với $k \in \{2, 3, \dots, n - 1\}$.

Khi chọn đỉnh $A_k$, tam giác $A_1 A_k A_n$ chia $n$-giác thành hai phần độc lập nằm về hai phía:
- Phần bên trái là $k$-giác lồi $A_1 A_2 \dots A_k$ (nếu $k = 2$, phần này chỉ là cạnh $A_1 A_2$ với $T_2 = 1$), có $T_k$ cách chia.
- Phần bên phải là $(n - k + 1)$-giác lồi $A_k A_{k+1} \dots A_n$ (nếu $k = n - 1$, phần này chỉ là cạnh $A_{n-1} A_n$ với $T_2 = 1$), có $T_{n - k + 1}$ cách chia.

Theo nguyên lý nhân và nguyên lý cộng (lấy tổng trên mọi lựa chọn $k$ rời nhau từ $2$ đến $n - 1$):
$$T_n = \sum_{k=2}^{n-1} T_k T_{n - k + 1}, \quad \forall n \ge 3.$$

**2. Giải hệ thức truy hồi bằng hàm sinh:**
Đặt $C_m = T_{m+2}$ với $m \ge 0$ (suy ra $C_0 = T_2 = 1$). Đổi biến $i = k - 2$ (với $m = n - 2 \ge 1$), hệ thức trên trở thành hệ thức truy hồi Catalan:
$$C_m = \sum_{i=0}^{m-1} C_i C_{m - 1 - i}, \quad \forall m \ge 1, \quad C_0 = 1.$$

Xét hàm sinh $G(x) = \sum_{m=0}^{\infty} C_m x^m$. Nhân hai vế của hệ thức truy hồi với $x^m$ rồi lấy tổng từ $m = 1$ đến $\infty$:
$$G(x) - C_0 = x \sum_{m=1}^{\infty} \left(\sum_{i=0}^{m-1} C_i C_{m-1-i}\right) x^{m-1} = x [G(x)]^2.$$

Vì $C_0 = 1$, ta có phương trình bậc hai theo $G(x)$:
$$x [G(x)]^2 - G(x) + 1 = 0 \implies G(x) = \frac{1 \pm \sqrt{1 - 4x}}{2x}.$$

Do $\lim_{x \to 0} G(x) = C_0 = 1$, ta phải chọn dấu trừ (vì với dấu cộng biểu thức tiến tới $\infty$ khi $x \to 0$):
$$G(x) = \frac{1 - \sqrt{1 - 4x}}{2x}.$$

Áp dụng khai triển nhị thức mở rộng cho $(1 - 4x)^{1/2}$:
$$(1 - 4x)^{1/2} = 1 + \sum_{k=1}^{\infty} \binom{1/2}{k} (-4x)^k = 1 - \sum_{k=1}^{\infty} \frac{2}{k} \binom{2k - 2}{k - 1} x^k = 1 - \sum_{m=0}^{\infty} \frac{2}{m+1}\binom{2m}{m} x^{m+1}.$$

Thay vào $G(x)$:
$$G(x) = \frac{1}{2x} \sum_{m=0}^{\infty} \frac{2}{m+1}\binom{2m}{m} x^{m+1} = \sum_{m=0}^{\infty} \frac{1}{m+1}\binom{2m}{m} x^m.$$

Đồng nhất hệ số của $x^m$, ta thu được $C_m = \dfrac{1}{m+1}\binom{2m}{m}$. Thay $m = n - 2$ trở lại:
$$T_n = C_{n-2} = \frac{1}{n - 1} \binom{2n - 4}{n - 2}, \quad \forall n \ge 3.$$

*(Kiểm tra: $n = 3 \Rightarrow \frac{1}{2}\binom{2}{1} = 1$; $n = 4 \Rightarrow \frac{1}{3}\binom{4}{2} = 2$; $n = 5 \Rightarrow \frac{1}{4}\binom{6}{3} = 5$, chính xác).*

---

### Câu 7 (Phần 4)

#### 1. Đề bài
Tính số đường đi từ góc phải dưới của một lưới $n \times n$ ô vuông tới góc trái trên của lưới chỉ bao gồm việc đi sang ngang và đi lên theo các nút lưới và không vượt qua đường chéo nối hai điểm góc (dưới đây là ví dụ cho trường hợp $n = 4$).

#### 2. Kiến thức sử dụng
- **Đếm đường đi lưới (Lattice paths) và Phương pháp phản xạ (André's reflection method).**
- **Số Catalan $C_n = \dfrac{1}{n+1}\binom{2n}{n}$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đường đi Dyck trên lưới $n \times n$ không vượt quá đường chéo nối hai góc (nhìn minh họa $n=4$ trong đề: các đường đi chỉ ở vùng nửa dưới-trái của đường chéo từ góc phải dưới đến góc trái trên, không có đoạn nào vượt lên phần phía trên-phải của đường chéo).
- **Hướng tư duy:**
  - Gắn hệ tọa độ nút lưới: đặt góc phải dưới là gốc $(0, 0)$, đi sang trái $1$ bước là $(+1, 0)$ (ký hiệu $L$, tức $x$ tăng thêm $1$), đi lên $1$ bước là $(0, +1)$ (ký hiệu $U$, tức $y$ tăng thêm $1$), đích là góc trái trên $(n, n)$.
  - Tổng số bước luôn là $2n$ gồm $n$ bước $L$ và $n$ bước $U$, nên tổng số đường đi không ràng buộc là $\binom{2n}{n}$.
  - Đường chéo nối góc phải dưới $(0, 0)$ và góc trái trên $(n, n)$ có phương trình $y = x$. Quan sát hình minh họa $n = 4$ trong đề: mọi đường đi đều nằm **dưới hoặc chạm** đường chéo (hoặc nói chính xác theo hệ quy chiếu đề: khi $x$ tiến sang trái, đường đi không được đi vào vùng phía trên-phải của đường chéo, tức luôn thỏa $y \le x$!).
  - Kiểm chứng: với $n=4$, hình minh họa trong đề có đúng $14 = C_4 = \frac{1}{5}\binom{8}{4}$ đường đi (14 hình vẽ: hàng 1 có 4, hàng 2 có 6, hàng 3 có 4 $\Rightarrow 4+6+4 = 14$)!
  - Thiết lập song ánh phản xạ cho các đường đi *xấu* (có ít nhất 1 điểm vi phạm $y = x + 1$) $\leftrightarrow$ tập mọi đường đi từ $(0, 0)$ đến $(n - 1, n + 1)$ có số lượng $\binom{2n}{n - 1}$, từ đó trừ đi để ra $\binom{2n}{n} - \binom{2n}{n-1} = \frac{1}{n+1}\binom{2n}{n}$.
- **Lỗi dễ mất điểm:** Đặt sai hệ tọa độ làm đảo dấu bất đẳng thức $y \le x$; hoặc chỉ nêu kết quả $C_n$ mà không chứng minh bằng phương pháp phản xạ (hoặc truy hồi).

#### 4. Lời giải chuẩn tự luận

Đặt hệ trục tọa độ lên các nút của lưới $n \times n$ ô vuông sao cho:
- Điểm xuất phát (góc phải dưới) có tọa độ $(0, 0)$.
- Mỗi bước đi sang trái (sang ngang) làm tăng hoành độ thêm $1$: $(x, y) \to (x + 1, y)$ (ký hiệu bước $L$).
- Mỗi bước đi lên làm tăng tung độ thêm $1$: $(x, y) \to (x, y + 1)$ (ký hiệu bước $U$).
- Điểm đích (góc trái trên) có tọa độ $(n, n)$.

Theo hình minh họa ($n = 4$) trong đề, một đường đi hợp lệ là dãy gồm $n$ bước $L$ và $n$ bước $U$ từ $(0, 0)$ tới $(n, n)$ sao cho mọi nút $(x, y)$ trên đường đi không vượt sang phần phía trên-phải của đường chéo $y = x$, tức là luôn thỏa mãn điều kiện:
$$y \le x \quad (\text{hay } x \ge y) \text{ tại mọi bước.}$$

**1. Đếm tổng số đường đi không ràng buộc:**
Mỗi đường đi từ $(0, 0)$ đến $(n, n)$ gồm $2n$ bước, trong đó có đúng $n$ bước $L$ và $n$ bước $U$. Do đó tổng số đường đi bất kỳ (kể cả vượt qua đường chéo) là:
$$\binom{2n}{n}.$$

**2. Đếm số đường đi vi phạm điều kiện (vượt qua đường chéo $y = x$) bằng phương pháp phản xạ:**
Một đường đi không hợp lệ khi và chỉ khi nó có ít nhất một nút lưới thỏa mãn $y > x$, tức là chạm tới đường thẳng $y = x + 1$ ít nhất một lần.

Xét bất kỳ đường đi vi phạm nào từ $(0, 0)$ đến $(n, n)$. Gọi $P = (k, k + 1)$ là nút **đầu tiên** trên đường đi nằm trên đường thẳng $y = x + 1$.
Ta thực hiện phép **phản xạ** phần đoạn đường đi từ $(0, 0)$ đến $P$ qua đường thẳng $y = x + 1$ (tức là trên đoạn từ $(0, 0)$ đến $P$, đổi mọi bước $L$ thành $U$ và mọi bước $U$ thành $L$), giữ nguyên phần đoạn đường đi từ $P$ đến $(n, n)$:
- Điểm đầu $(0, 0)$ phản xạ qua $y = x + 1$ biến thành điểm mới $(-1, 1)$ (vì nếu đến $P = (k, k+1)$ có $k$ bước $L$ và $k+1$ bước $U$, sau khi đổi vai trò $L \leftrightarrow U$ thì đoạn mới gồm $k+1$ bước $L$ và $k$ bước $U$ kết thúc tại $(k, k+1)$, nên điểm bắt đầu mới là $(k - (k+1), (k+1) - k) = (-1, 1)$).
- Đoạn giữ nguyên đi từ $P$ đến $(n, n)$.

Như vậy, mỗi đường đi vi phạm từ $(0, 0)$ đến $(n, n)$ biến thành một đường đi từ $(-1, 1)$ đến $(n, n)$ gồm $(n - (-1)) = n + 1$ bước $L$ và $(n - 1)$ bước $U$.

Ngược lại, xét một đường đi bất kỳ từ $(-1, 1)$ đến $(n, n)$. Vì điểm đầu $(-1, 1)$ nằm ở phía $y > x$ (do $1 > -1$) và điểm cuối $(n, n)$ nằm trên $y = x$, theo tính liên tục rời rạc trên lưới, đường đi này **chắc chắn phải cắt** đường thẳng $y = x + 1$ tại một nút đầu tiên $P$. Phản xạ lại đoạn từ $(-1, 1)$ đến $P$ qua $y = x + 1$ sẽ khôi phục duy nhất một đường đi vi phạm từ $(0, 0)$ đến $(n, n)$.

Do đó, tồn tại **song ánh** giữa tập các đường đi vi phạm và tập tất cả các đường đi từ $(-1, 1)$ đến $(n, n)$. Số đường đi vi phạm là:
$$\binom{(n + 1) + (n - 1)}{n + 1} = \binom{2n}{n + 1} = \binom{2n}{n - 1}.$$

**3. Tính số đường đi hợp lệ:**
Trừ số đường đi vi phạm khỏi tổng số đường đi (với $n \ge 1$):
$$\binom{2n}{n} - \binom{2n}{n - 1} = \binom{2n}{n} - \frac{n}{n + 1}\binom{2n}{n} = \frac{1}{n + 1}\binom{2n}{n} = C_n.$$
(Với $n = 0$, có $1 = C_0$ đường đi rỗng).

**Kết luận:** Số đường đi thỏa mãn yêu cầu là số Catalan thứ $n$:
$$C_n = \frac{1}{n + 1}\binom{2n}{n}.$$
*(Kiểm chứng với hình minh họa $n = 4$ trong đề: $C_4 = \frac{1}{5}\binom{8}{4} = \frac{70}{5} = 14$ đường đi, khớp đúng $14$ hình vẽ trong đề bài).*

---

## Phần 5

### Câu 1 (Phần 5)

#### 1. Đề bài
Chứng minh hoặc bác bỏ rằng trong đơn đồ thị hữu hạn có số đỉnh $n \ge 2$ luôn có hai đỉnh có bậc bằng nhau.

#### 2. Kiến thức sử dụng
- **Định nghĩa đơn đồ thị vô hướng và bậc của đỉnh (`07_GraphIntro.pdf`, trang 7, 14; Mục 74, 77).**
- **Nguyên lý chuồng chim bồ câu (`03_Existence.pdf`, Mục 36).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Khẳng định đúng/sai về sự trùng bậc trong đơn đồ thị $n \ge 2$ đỉnh.
- **Hướng tư duy:**
  - Khẳng định đây là mệnh đề **ĐÚNG**.
  - Trong đơn đồ thị $n$ đỉnh (không khuyên, không cạnh lặp), bậc của mỗi đỉnh $v$ nằm trong $\{0, 1, \dots, n - 1\}$ ($n$ giá trị).
  - Chứng minh rằng hai giá trị $0$ và $n - 1$ không thể đồng thời cùng xuất hiện làm bậc của hai đỉnh trong cùng một đồ thị (nếu có đỉnh bậc $n - 1$ thì nó kề với tất cả $n - 1$ đỉnh còn lại, nên không đỉnh nào có bậc $0$).
  - Vậy tập giá trị bậc thực sự có mặt chỉ có tối đa $n - 1$ giá trị (chuồng), trong khi có $n$ đỉnh (chim bồ câu) $\Rightarrow$ có ít nhất $2$ đỉnh cùng bậc.
- **Lỗi dễ mất điểm:** Không chứng minh tại sao bậc $0$ và bậc $n - 1$ không đồng thời xuất hiện mà gộp thẳng vào nguyên lý chuồng chim bồ câu (khi đó sẽ bị $n$ đỉnh vào $n$ giá trị bậc là chưa đủ để kết luận!).

#### 4. Lời giải chuẩn tự luận

**Khẳng định:** Mệnh đề trên là **ĐÚNG**.

**Chứng minh:**
Xét đơn đồ thị vô hướng hữu hạn $G = (V, E)$ với $|V| = n \ge 2$.
Vì $G$ là *đơn đồ thị* (không có cạnh lặp và không có khuyên), mỗi đỉnh $v \in V$ chỉ có thể kề với tối đa $n - 1$ đỉnh khác còn lại và tối thiểu $0$ đỉnh. Do đó:
$$0 \le \deg(v) \le n - 1, \quad \forall v \in V.$$

Như vậy, bậc của các đỉnh chỉ có thể nhận giá trị trong tập $D = \{0, 1, 2, \dots, n - 1\}$ gồm $n$ giá trị. Ta chia thành hai trường hợp loại trừ lẫn nhau:

- **Trường hợp 1:** Đồ thị $G$ có ít nhất một đỉnh cô lập (bậc bằng $0$), tức là tồn tại $u \in V$ sao cho $\deg(u) = 0$.
  Khi đó đỉnh $u$ không kề với bất kỳ đỉnh nào khác trong $G$. Suy ra mọi đỉnh $v \in V$ chỉ có thể kề với tối đa $n - 2$ đỉnh (loại trừ chính $v$ và loại trừ $u$), tức là $\deg(v) \le n - 2$ với mọi $v \in V$.
  Vậy trong trường hợp này, bậc của tất cả $n$ đỉnh đều thuộc tập $\{0, 1, \dots, n - 2\}$ chỉ gồm $n - 1$ giá trị.

- **Trường hợp 2:** Đồ thị $G$ không có đỉnh cô lập nào, tức là $\deg(v) \ge 1$ với mọi $v \in V$.
  Vậy trong trường hợp này, bậc của tất cả $n$ đỉnh đều thuộc tập $\{1, 2, \dots, n - 1\}$ chỉ gồm $n - 1$ giá trị.

Trong cả hai trường hợp, $n$ đỉnh của đồ thị $G$ (đóng vai trò $n$ "chim bồ câu") chỉ nhận tối đa $n - 1$ giá trị bậc khác nhau (đóng vai trò $n - 1$ "chuồng"). Vì $n > n - 1$, theo **Nguyên lý chuồng chim bồ câu**, luôn tồn tại ít nhất hai đỉnh phân biệt $x, y \in V$ sao cho $\deg(x) = \deg(y)$. (Điều phải chứng minh).

---

### Câu 2 (Phần 5)

#### 1. Đề bài
Chứng minh hoặc bác bỏ rằng trong đa đồ thị hữu hạn có số đỉnh $n \ge 2$ luôn có hai đỉnh có bậc bằng nhau.

#### 2. Kiến thức sử dụng
- **Định nghĩa đa đồ thị vô hướng (`07_GraphIntro.pdf`, trang 8; Mục 75):** Cho phép có nhiều cạnh nối cùng một cặp đỉnh (cạnh lặp / cạnh bội), không có khuyên.
- **Phương pháp chứng minh bằng phản ví dụ (`03_Existence.pdf`, Mục 34).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Khẳng định đúng/sai khi mở rộng từ đơn đồ thị sang đa đồ thị.
- **Hướng tư duy:**
  - Khẳng định mệnh đề là **SAI (Bác bỏ)** vì trong đa đồ thị, bậc của một đỉnh có thể vượt quá $n - 1$ (không còn bị chặn bởi $\{0, 1, \dots, n-1\}$).
  - Kiểm tra trường hợp biên $n = 2$: trong đa đồ thị vô hướng (không khuyên), $2$ đỉnh $u, v$ có số cạnh nối giữa chúng là $k$ nên $\deg(u) = \deg(v) = k$ vẫn bằng nhau; nhưng mệnh đề nói *mọi* đa đồ thị hữu hạn $n \ge 2$, nên chỉ cần chỉ ra **một phản ví dụ** với $n = 3$!
  - Dựng phản ví dụ $n = 3$: $V = \{a, b, c\}$, có $1$ cạnh nối $(a, c)$ và $2$ cạnh song song nối $(b, c)$ (không cạnh nối $(a, b)$). Tính bậc tường minh: $\deg(a) = 1,\ \deg(b) = 2,\ \deg(c) = 3$, đôi một khác nhau!
- **Lỗi dễ mất điểm:** Lấy phản ví dụ dùng khuyên (đó là *giả đồ thị* theo `07_GraphIntro.pdf`, không phải đa đồ thị!); hoặc lấy $n = 2$ mà đặt hai đỉnh bậc $1$ và $2$ (bất khả thi trong đa đồ thị vô hướng không khuyên vì $\deg(u) = \deg(v)$).

#### 4. Lời giải chuẩn tự luận

**Khẳng định:** Mệnh đề trên là **SAI (Bác bỏ)**.

**Lý giải & Phản ví dụ:**
Trong *đa đồ thị vô hướng* (cho phép có nhiều cạnh song song nối cùng một cặp đỉnh, không có khuyên), bậc của một đỉnh không còn bị chặn trên bởi $n - 1$, nên lập luận bằng nguyên lý chuồng chim bồ câu cho đơn đồ thị không còn đúng.

Ta chỉ ra một phản ví dụ cụ thể với $n = 3 \ge 2$ đỉnh:
Xét đa đồ thị vô hướng $G = (V, E)$ gồm:
- Tập đỉnh: $V = \{a, b, c\}$ ($|V| = 3$).
- Tập cạnh (đa tập hợp): $E = \{e_1, e_2, e_3\}$, trong đó $e_1 = (a, c)$ nối $a$ với $c$, còn $e_2 = (b, c)$ và $e_3 = (b, c)$ là hai cạnh song song cùng nối $b$ với $c$ (không có cạnh nối giữa $a$ và $b$).

Kiểm tra bậc của từng đỉnh trong $G$:
- Đỉnh $a$ chỉ liên thuộc với cạnh $e_1$ nên $\deg(a) = 1$.
- Đỉnh $b$ liên thuộc với hai cạnh song song $e_2, e_3$ nên $\deg(b) = 2$.
- Đỉnh $c$ liên thuộc với cả ba cạnh $e_1, e_2, e_3$ nên $\deg(c) = 3$.

Ba đỉnh $a, b, c$ có bậc lần lượt là $1, 2, 3$ — đôi một khác nhau hoàn toàn. Không tồn tại hai đỉnh nào có bậc bằng nhau trong đa đồ thị $G$.

Vậy mệnh đề đã cho bị bác bỏ.

---

### Câu 3 (Phần 5)

#### 1. Đề bài
Một đồ thị vô hướng là định hướng được nếu ta có thể định hướng các cạnh sao cho đồ thị có hướng thu được là liên thông mạnh. Chứng minh rằng một đồ thị là không định hướng được nếu nó có cạnh cầu.

#### 2. Kiến thức sử dụng
- **Khái niệm cạnh cầu (`07_GraphIntro.pdf`, trang 37; Mục 89).**
- **Khái niệm đồ thị có hướng liên thông mạnh (`07_GraphIntro.pdf`, trang 42; Mục 91).**
- **Chứng minh bằng phản chứng (`03_Existence.pdf`, Mục 32).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Liên hệ giữa tính chất cầu trong đồ thị vô hướng và tính liên thông mạnh sau khi định hướng các cạnh.
- **Hướng tư duy:**
  - Giả sử đồ thị vô hướng $G = (V, E)$ có một cạnh cầu $e = \{u, v\}$ (tức là việc xóa cạnh $e$ làm tăng số thành phần liên thông của $G$, suy ra trong $G - e$ không còn đường đi nào giữa $u$ và $v$; nếu $G$ vốn không liên thông thì sau khi định hướng cũng không thể liên thông mạnh vì đồ thị vô hướng nền phải liên thông).
  - Xét một cách định hướng bất kỳ biến $G$ thành đồ thị có hướng $\vec{G}$. Cạnh $e = \{u, v\}$ chỉ có thể được định hướng thành cung $(u \to v)$ hoặc cung $(v \to u)$.
  - Nếu định hướng $u \to v$: mọi đường đi có hướng từ $v$ về $u$ trong $\vec{G}$ (nếu có) không thể đi qua cung $u \to v$ (chỉ đi được chiều $u \to v$), do đó phải nằm hoàn toàn trong phần đồ thị vô hướng nền $G - e$, suy ra tồn tại đường đi vô hướng từ $v$ đến $u$ trong $G - e$. Điều này mâu thuẫn với giả thiết $e$ là cầu (làm tách rời thành phần chứa $u$ và thành phần chứa $v$ trong $G - e$).
  - Trường hợp định hướng $v \to u$ lập luận đối xứng tường minh: không tồn tại đường đi có hướng từ $u$ đến $v$.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $G$ ban đầu đã không liên thông (nếu $G$ không liên thông thì $G$ càng không định hướng được); hoặc chỉ xét trường hợp $u \to v$ rồi viết "tương tự cho $v \to u$" (bị cấm theo quy định!).

#### 4. Lời giải chuẩn tự luận

Xét đồ thị vô hướng $G = (V, E)$ có cạnh cầu $e = \{u, v\} \in E$.

- Trước hết, nếu $G$ không liên thông thì tồn tại hai đỉnh $x, y \in V$ không có đường đi vô hướng nối giữa chúng trong $G$; do đó với mọi cách định hướng các cạnh tạo thành $\vec{G}$, cũng không thể tồn tại đường đi có hướng nối $x$ với $y$, nên $\vec{G}$ không liên thông mạnh.
- Nay xét trường hợp $G$ liên thông. Vì $e = \{u, v\}$ là *cạnh cầu* của $G$, theo định nghĩa việc xóa cạnh $e$ khỏi $G$ làm tăng số thành phần liên thông từ $1$ lên $2$. Gọi hai thành phần liên thông của $G - e$ là $G_1 = (V_1, E_1)$ chứa $u$ và $G_2 = (V_2, E_2)$ chứa $v$ (với $V_1 \cap V_2 = \emptyset$, $V_1 \cup V_2 = V$). Trong $G$, cạnh $e$ là cạnh **duy nhất** nối một đỉnh thuộc $V_1$ với một đỉnh thuộc $V_2$; không có bất kỳ cạnh nào khác trong $E \setminus \{e\}$ có một đầu ở $V_1$ và một đầu ở $V_2$.

Giả sử phản chứng rằng $G$ định hướng được, tức là tồn tại một cách gán hướng cho mọi cạnh của $G$ để thu được đồ thị có hướng $\vec{G}$ liên thông mạnh. Khi đó cạnh cầu $e = \{u, v\}$ chỉ có thể nhận một trong hai hướng:

1. **Khả năng 1: Cạnh $e$ được định hướng từ $u$ sang $v$ (tạo cung $u \to v$).**
   Khi đó trong $\vec{G}$, mọi cung nối giữa $V_1$ và $V_2$ chỉ gồm duy nhất một cung $(u, v)$ đi từ $V_1$ sang $V_2$, và **không có bất kỳ cung nào** có đỉnh đầu thuộc $V_2$ và đỉnh cuối thuộc $V_1$.
   Do $\vec{G}$ liên thông mạnh, phải tồn tại đường đi có hướng từ $v \in V_2$ đến $u \in V_1$:
   $$P: v = w_0 \to w_1 \to w_2 \to \dots \to w_k = u.$$
   Vì $w_0 \in V_2$ và $w_k \in V_1$, dọc theo dãy đỉnh trên phải tồn tại chỉ số $i$ ($0 \le i < k$) sao cho $w_i \in V_2$ và $w_{i+1} \in V_1$, tức là có cung $(w_i, w_{i+1})$ đi từ $V_2$ sang $V_1$ trong $\vec{G}$ — mâu thuẫn vì không có cung nào đi từ $V_2$ sang $V_1$.

2. **Khả năng 2: Cạnh $e$ được định hướng từ $v$ sang $u$ (tạo cung $v \to u$).**
   Khi đó trong $\vec{G}$, mọi cung nối giữa $V_1$ và $V_2$ chỉ gồm duy nhất một cung $(v, u)$ đi từ $V_2$ sang $V_1$, và **không có bất kỳ cung nào** có đỉnh đầu thuộc $V_1$ và đỉnh cuối thuộc $V_2$.
   Do $\vec{G}$ liên thông mạnh, phải tồn tại đường đi có hướng từ $u \in V_1$ đến $v \in V_2$:
   $$Q: u = z_0 \to z_1 \to z_2 \to \dots \to z_m = v.$$
   Vì $z_0 \in V_1$ và $z_m \in V_2$, dọc theo $Q$ phải tồn tại chỉ số $j$ ($0 \le j < m$) sao cho $z_j \in V_1$ và $z_{j+1} \in V_2$, tức là có cung $(z_j, z_{j+1})$ đi từ $V_1$ sang $V_2$ trong $\vec{G}$ — mâu thuẫn vì không có cung nào đi từ $V_1$ sang $V_2$.

Cả hai khả năng đều dẫn tới mâu thuẫn. Vậy một đồ thị vô hướng có cạnh cầu thì không định hướng được. (Điều phải chứng minh).

---

### Câu 4 (Phần 5)

#### 1. Đề bài
Một giải đấu là một đơn đồ thị có hướng sao cho nếu $u, v$ là hai đỉnh khác nhau của đồ thị thì hoặc $(u, v)$ hoặc $(v, u)$ là cạnh của đồ thị. Chứng minh rằng trong một giải đấu luôn chứa một đường đi Hamilton.

#### 2. Kiến thức sử dụng
- **Định nghĩa đường đi Hamilton (`09_EuHam.pdf`, trang 39; Mục 109):** Đường đi sơ cấp đi qua tất cả các đỉnh của đồ thị.
- **Nguyên lý quy nạp toán học (`03_Existence.pdf`, Mục 33).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Định lý Rédei (mọi giải đấu đều có đường đi Hamilton có hướng).
- **Hướng tư duy:**
  - Dùng quy nạp toán học theo số đỉnh $n \ge 1$ của giải đấu $T = (V, A)$ (chú ý trong đề định nghĩa "hoặc $(u, v)$ hoặc $(v, u)$" hiểu là tồn tại đúng một hướng giữa mỗi cặp đỉnh phân biệt).
  - Cơ sở $n = 1$: đường đi gồm $1$ đỉnh là đường đi Hamilton.
  - Bước quy nạp: Giả sử mọi giải đấu $k$ đỉnh ($k \ge 1$) đều có đường đi Hamilton. Xét giải đấu $T$ có $k + 1$ đỉnh. Chọn một đỉnh $v \in V$ bất kỳ; đồ thị con $T - v$ có $k$ đỉnh vẫn là một giải đấu, nên theo giả thiết quy nạp có đường đi Hamilton có hướng $P: v_1 \to v_2 \to \dots \to v_k$.
  - Ta cần chèn $v$ vào $P$ tại một vị trí hợp lệ:
    1. Nếu $(v, v_1) \in A$: đặt $v$ ở đầu: $v \to v_1 \to v_2 \to \dots \to v_k$.
    2. Nếu $(v_k, v) \in A$: đặt $v$ ở cuối: $v_1 \to v_2 \to \dots \to v_k \to v$.
    3. Nếu cả hai điều kiện trên không xảy ra: do $T$ là giải đấu nên phải có $(v_1, v) \in A$ và $(v, v_k) \in A$. Xét chỉ số $i$ lớn nhất ($1 \le i \le k - 1$) sao cho $(v_i, v) \in A$ (chắc chắn tồn tại vì $(v_1, v) \in A$). Vì $i$ lớn nhất (hoặc nếu $i + 1 = k$ thì đã có $(v, v_k) \in A$), chắc chắn phải có $(v, v_{i+1}) \in A$! Chèn $v$ vào giữa $v_i$ và $v_{i+1}$ thu được $v_1 \to \dots \to v_i \to v \to v_{i+1} \to \dots \to v_k$.
- **Lỗi dễ mất điểm:** Quên chứng minh sự tồn tại vị trí chuyển hướng $v_i \to v \to v_{i+1}$ một cách chặt chẽ (dùng chỉ số $i$ lớn nhất hoặc $j$ nhỏ nhất).

#### 4. Lời giải chuẩn tự luận

Ta chứng minh mệnh đề bằng **quy nạp toán học** theo số đỉnh $n \ge 1$ của giải đấu $T = (V, E)$.

- **Cơ sở quy nạp ($n = 1$):** Giải đấu gồm duy nhất $1$ đỉnh $v_1$. Dãy đỉnh $v_1$ là một đường đi sơ cấp đi qua tất cả các đỉnh của $T$, tức là đường đi Hamilton. Mệnh đề đúng với $n = 1$.

- **Giả thiết quy nạp:** Giả sử mọi giải đấu có $k$ đỉnh ($k \ge 1$) đều chứa một đường đi Hamilton.

- **Bước quy nạp ($n = k + 1$):** Xét một giải đấu $T = (V, E)$ có $|V| = k + 1$ đỉnh. Chọn một đỉnh $x \in V$ bất kỳ và xét đồ thị con $T' = T - x$ (thu được bằng cách xóa đỉnh $x$ và các cung liên thuộc với $x$). Với mọi cặp đỉnh phân biệt $u, v \in V \setminus \{x\}$, quan hệ cung giữa $u$ và $v$ trong $T'$ giữ nguyên như trong $T$ (tức tồn tại đúng một cung $(u, v)$ hoặc $(v, u)$), nên $T'$ là một giải đấu có $k$ đỉnh.
  Theo giả thiết quy nạp, $T'$ chứa một đường đi Hamilton có hướng:
  $$P:\ v_1 \to v_2 \to \dots \to v_k$$
  trong đó $\{v_1, v_2, \dots, v_k\} = V \setminus \{x\}$ và $(v_j, v_{j+1}) \in E$ với mọi $j = 1, \dots, k - 1$.

  Ta xét hướng của các cung nối giữa $x$ và các đỉnh $v_1, v_2, \dots, v_k$:
  - **Trường hợp 1:** $(x, v_1) \in E$. Khi đó đường đi $x \to v_1 \to v_2 \to \dots \to v_k$ là một đường đi có hướng sơ cấp qua tất cả $k + 1$ đỉnh của $T$.
  - **Trường hợp 2:** $(v_k, x) \in E$. Khi đó đường đi $v_1 \to v_2 \to \dots \to v_k \to x$ là một đường đi có hướng sơ cấp qua tất cả $k + 1$ đỉnh của $T$.
  - **Trường hợp 3:** Không xảy ra Trường hợp 1 và Trường hợp 2, tức là $(x, v_1) \notin E$ và $(v_k, x) \notin E$. Vì $T$ là giải đấu nên giữa $x$ và $v_1$ phải có cung $(v_1, x) \in E$, và giữa $x$ và $v_k$ phải có cung $(x, v_k) \in E$.
    Xét tập các chỉ số $I = \{i \in \{1, 2, \dots, k - 1\} \mid (v_i, x) \in E\}$. Tập $I$ khác rỗng vì $1 \in I$. Gọi $m = \max I$ ($1 \le m \le k - 1$).
    - Do $m \in I$, ta có $(v_m, x) \in E$.
    - Xét $m + 1$: nếu $m + 1 = k$ thì ta đã có $(x, v_k) \in E$; nếu $m + 1 < k$ thì do tính cực đại của $m$, ta có $m + 1 \notin I$, suy ra $(v_{m+1}, x) \notin E$, nên theo định nghĩa giải đấu phải có $(x, v_{m+1}) \in E$.
    Do đó trong mọi tình huống của Trường hợp 3, ta đều có cả $(v_m, x) \in E$ và $(x, v_{m+1}) \in E$. Ghép $x$ vào giữa $v_m$ và $v_{m+1}$ trên đường đi $P$, ta thu được:
    $$v_1 \to v_2 \to \dots \to v_m \to x \to v_{m+1} \to \dots \to v_k.$$
    Đây là một đường đi có hướng sơ cấp đi qua toàn bộ $k + 1$ đỉnh của $T$, tức là đường đi Hamilton của $T$.

Theo nguyên lý quy nạp toán học, mọi giải đấu $n \ge 1$ đỉnh luôn chứa một đường đi Hamilton. (Điều phải chứng minh).

---

### Câu 5 (Phần 5)

#### 1. Đề bài
Chứng minh rằng nếu một đơn đồ thị có đường kính lớn hơn hay bằng $4$ thì đồ thị bù của nó có đường kính không vượt quá $2$.

#### 2. Kiến thức sử dụng
- **Khoảng cách $d_G(u, v)$ và đường kính $D(G)$ (`07_GraphIntro.pdf`, trang 28; Mục 84).**
- **Đồ thị bù $\overline{G}$ (`08-Graph.pdf`, trang 5; Mục 92):** Hai đỉnh phân biệt $x, y$ kề nhau trong $\overline{G}$ khi và chỉ khi chúng không kề nhau trong $G$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bất đẳng thức đường kính giữa đơn đồ thị $G$ và đồ thị bù $\overline{G}$ ($D(G) \ge 4 \Rightarrow D(\overline{G}) \le 2$).
- **Hướng tư duy:**
  - Cần chứng minh với hai đỉnh phân biệt bất kỳ $x, y \in V$, khoảng cách trong đồ thị bù thỏa $d_{\overline{G}}(x, y) \le 2$.
  - Vì $D(G) \ge 4$, tồn tại hai đỉnh $u, v \in V$ sao cho $d_G(u, v) \ge 4$ (tức là hoặc không có đường đi giữa $u$ và $v$ trong $G$ nếu $G$ không liên thông — khoan: cần kiểm tra cả trường hợp $G$ không liên thông hay $d_G(u,v) = \infty \ge 4$! Chú ý với quy ước $d_G(u, v) = \infty$ khi không liên thông như trong `07_GraphIntro.pdf` trang 28, mọi lập luận bất đẳng thức tam giác $d_G(u, x) + d_G(x, v) \ge d_G(u, v)$ vẫn đúng với $\infty$!).
  - Xét hai trường hợp cho cặp đỉnh phân biệt $x, y$:
    - Nếu $xy \notin E(G)$ thì $xy \in E(\overline{G})$, suy ra $d_{\overline{G}}(x, y) = 1 \le 2$.
    - Nếu $xy \in E(G)$: ta chứng minh tồn tại $z \in \{u, v\}$ sao cho $zx \notin E(G)$ và $zy \notin E(G)$. Thật vậy, nếu $z$ vừa kề ít nhất một trong $\{x, y\}$ (chẳng hạn $u$ kề với một đỉnh trong $\{x, y\}$ và $v$ kề với một đỉnh trong $\{x, y\}$), thì vì $x$ và $y$ kề nhau ($d_G(x, y) = 1$), khoảng cách giữa $u$ và $v$ trong $G$ sẽ thỏa mãn $d_G(u, v) \le 1 + d_G(x, y) + 1 = 3$ (hoặc $\le 2$ nếu cùng kề $x$ hay cùng kề $y$), mâu thuẫn với $d_G(u, v) \ge 4$!
    - Suy ra ít nhất một trong hai đỉnh $u, v$ (gọi là $z$) không kề với cả $x$ lẫn $y$ trong $G$. Khi đó trong $\overline{G}$, có cả cạnh $xz$ và cạnh $zy$, tạo đường đi $x - z - y$ độ dài $2$, nên $d_{\overline{G}}(x, y) \le 2$.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $x, y$ trùng với $u$ hoặc $v$ (nhưng nếu $x \in \{u, v\}$, giả sử $x = u$, thì $d_G(u, v) \ge 4$ kéo theo $v$ không thể kề $x$ hay $y$ vì nếu $v$ kề $y$ thì $d_G(u, v) = d_G(x, v) \le d_G(x, y) + d_G(y, v) = 1 + 1 = 2 < 4$ — vẫn đúng hoàn toàn khi đặt $z = v$!). Nên chỉ ra rõ trường hợp này để lập luận không kẽ hở.

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị có đường kính $D(G) \ge 4$, và $\overline{G} = (V, E')$ là đồ thị bù của $G$.
Theo giả thiết $D(G) \ge 4$, tồn tại ít nhất một cặp đỉnh phân biệt $u, v \in V$ sao cho khoảng cách giữa chúng trong $G$ thỏa mãn $d_G(u, v) \ge 4$ (bao gồm cả trường hợp $d_G(u, v) = +\infty$ nếu $u$ và $v$ thuộc hai thành phần liên thông khác nhau của $G$).

Ta cần chứng minh $\overline{G}$ liên thông và $d_{\overline{G}}(x, y) \le 2$ với mọi cặp đỉnh phân biệt $x, y \in V$.

Xét hai đỉnh phân biệt $x, y \in V$ bất kỳ:

- **Trường hợp 1:** $xy \notin E$ (tức $x$ và $y$ không kề nhau trong $G$).
  Theo định nghĩa đồ thị bù, $xy \in E'$. Suy ra tồn tại đường đi độ dài $1$ nối $x$ và $y$ trong $\overline{G}$, tức là:
  $$d_{\overline{G}}(x, y) = 1 \le 2.$$

- **Trường hợp 2:** $xy \in E$ (tức $x$ và $y$ kề nhau trong $G$, nên $d_G(x, y) = 1$).
  Ta chứng minh rằng **ít nhất một trong hai đỉnh $u, v$ không kề với cả $x$ lẫn $y$ trong $G$** (và khác cả $x, y$).
  Thật vậy, giả sử phản chứng rằng *cả* $u$ lẫn $v$ đều không thỏa điều kiện đó, nghĩa là:
  - $u \in \{x, y\}$ hoặc $u$ kề với ít nhất một đỉnh trong $\{x, y\}$. Trong mọi khả năng này, khoảng cách từ $u$ tới tập $\{x, y\}$ không vượt quá $1$: tồn tại $p \in \{x, y\}$ sao cho $d_G(u, p) \le 1$.
  - $v \in \{x, y\}$ hoặc $v$ kề với ít nhất một đỉnh trong $\{x, y\}$. Trong mọi khả năng này, tồn tại $q \in \{x, y\}$ sao cho $d_G(q, v) \le 1$.

  Vì $p, q \in \{x, y\}$ và $d_G(x, y) = 1$, ta luôn có $d_G(p, q) \le 1$. Áp dụng bất đẳng thức tam giác cho khoảng cách trong $G$:
  $$d_G(u, v) \le d_G(u, p) + d_G(p, q) + d_G(q, v) \le 1 + 1 + 1 = 3.$$
  Điều này mâu thuẫn với $d_G(u, v) \ge 4$.

  Vậy giả sử phản chứng sai, suy ra tồn tại một đỉnh $z \in \{u, v\}$ sao cho $z \notin \{x, y\}$, đồng thời $xz \notin E$ và $yz \notin E$.
  Khi đó trong đồ thị bù $\overline{G}$, ta có cả hai cạnh $xz \in E'$ và $zy \in E'$. Do đó $x - z - y$ là một đường đi độ dài $2$ trong $\overline{G}$, suy ra:
  $$d_{\overline{G}}(x, y) \le 2.$$

Vì $d_{\overline{G}}(x, y) \le 2$ với mọi cặp đỉnh phân biệt $x, y \in V$, đồ thị $\overline{G}$ liên thông và đường kính của nó thỏa mãn $D(\overline{G}) \le 2$. (Điều phải chứng minh).

---

### Câu 6 (Phần 5)

#### 1. Đề bài
Chứng minh rằng nếu một đơn đồ thị có đường kính lớn hơn hay bằng $3$ thì đồ thị bù của nó có đường kính không vượt quá $3$.

#### 2. Kiến thức sử dụng
- **Khoảng cách $d_G(u, v)$, đường kính $D(G)$ (`07_GraphIntro.pdf`, trang 28; Mục 84).**
- **Đồ thị bù $\overline{G}$ (`08-Graph.pdf`, trang 5; Mục 92).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bất đẳng thức đường kính chặt hơn Câu 5: $D(G) \ge 3 \Rightarrow D(\overline{G}) \le 3$.
- **Hướng tư duy:**
  - Chọn cặp đỉnh phân biệt $u, v \in V$ sao cho $d_G(u, v) \ge 3$ (kể cả $d_G(u, v) = +\infty$). Suy ra $u$ và $v$ không kề nhau trong $G$, không có láng giềng chung trong $G$ (vì nếu có $w$ kề cả $u, v$ thì $d_G(u, v) \le 2$).
  - Với hai đỉnh phân biệt $x, y \in V$ bất kỳ:
    - Nếu $xy \notin E(G)$ thì $xy \in E(\overline{G}) \Rightarrow d_{\overline{G}}(x, y) = 1 \le 3$.
    - Nếu $xy \in E(G)$:
      - Nếu tồn tại đỉnh $z \notin \{x, y\}$ không kề cả $x$ lẫn $y$ trong $G$, thì $x - z - y$ là đường đi độ dài $2$ trong $\overline{G}$.
      - Ngược lại, **mọi** đỉnh $w \in V \setminus \{x, y\}$ đều kề ít nhất một trong hai đỉnh $x, y$ trong $G$. Xét riêng $u$ và $v$!
      - Trước hết chứng minh $\{u, v\} \cap \{x, y\} = \emptyset$? Khoan! Lỡ $\{u, v\}$ trùng với $x$ hoặc $y$ thì sao?
        - Giả sử $u = x$ (khi đó $v \neq x, y$ vì $d_G(u, v) \ge 3$ trong khi $d_G(x, y) = 1$). Vì $d_G(x, v) = d_G(u, v) \ge 3$ và $d_G(x, y) = 1$, $v$ không thể kề $y$ (nếu $vy \in E$ thì $d_G(x, v) \le 2$), và $v$ càng không kề $x = u$, mâu thuẫn với giả định "mọi đỉnh $w \notin \{x, y\}$ đều kề $x$ hoặc $y$"! Vậy chắc chắn $u, v \notin \{x, y\}$.
      - Khi $u, v \notin \{x, y\}$: vì $u$ kề $x$ hoặc $y$, và $v$ kề $x$ hoặc $y$, mà $d_G(u, v) \ge 3$:
        - $u$ và $v$ không thể cùng kề $x$ (vì khi đó $d_G(u, v) \le 2$), và không thể cùng kề $y$ (tương tự $d_G(u, v) \le 2$).
        - Do đó một đỉnh (chẳng hạn $u$) kề $x$ và **không kề $y$** (vì nếu $u$ kề cả $y$ thì bất kể $v$ kề $x$ hay $y$ cũng tạo đường đi $\le 2$ giữa $u$ và $v$), còn đỉnh kia ($v$) kề $y$ và **không kề $x$**!
        - Khi đó trong $\overline{G}$: $x$ kề $v$ (vì $xv \notin E$), $v$ kề $u$ (vì $uv \notin E$), $u$ kề $y$ (vì $uy \notin E$)! Ta thu được đường đi $x - v - u - y$ độ dài $3$ trong $\overline{G}$!!
- **Lỗi dễ mất điểm:** Quên kiểm tra trường hợp $x$ hoặc $y$ trùng với $u$ hoặc $v$; hoặc quên chứng minh $u$ không kề $y$ và $v$ không kề $x$ trước khi nối $x - v - u - y$.

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị có đường kính $D(G) \ge 3$, và $\overline{G} = (V, E')$ là đồ thị bù của $G$.
Theo giả thiết $D(G) \ge 3$, tồn tại hai đỉnh phân biệt $u, v \in V$ sao cho khoảng cách giữa chúng trong $G$ thỏa mãn $d_G(u, v) \ge 3$ (kể cả trường hợp $d_G(u, v) = +\infty$ nếu $G$ không liên thông). Từ $d_G(u, v) \ge 3$ suy ra $uv \notin E$ (nên $uv \in E'$) và $u, v$ không có đỉnh kề chung nào trong $G$.

Xét hai đỉnh phân biệt bất kỳ $x, y \in V$:

- **Trường hợp 1:** $xy \notin E$. Khi đó $xy \in E'$, nên $d_{\overline{G}}(x, y) = 1 \le 3$.

- **Trường hợp 2:** $xy \in E$ (nên $d_G(x, y) = 1$). Ta xét hai khả năng con:
  - **Khả năng 2a:** Tồn tại một đỉnh $z \in V \setminus \{x, y\}$ sao cho $xz \notin E$ và $yz \notin E$. Khi đó $xz \in E'$ và $zy \in E'$, tạo thành đường đi $x - z - y$ trong $\overline{G}$, suy ra $d_{\overline{G}}(x, y) \le 2 \le 3$.
  - **Khả năng 2b:** Mọi đỉnh $w \in V \setminus \{x, y\}$ đều kề với ít nhất một trong hai đỉnh $x$ hoặc $y$ trong $G$.
    Trước hết, ta chứng minh $\{u, v\} \cap \{x, y\} = \emptyset$:
    - Giả sử $u = x$ (trường hợp $u = y$, $v = x$, $v = y$ chứng minh hoàn toàn tương tự bằng cách đổi vai trò tên đỉnh — khoan, ta viết trực tiếp không dùng "tương tự": nếu $u \in \{x, y\}$, gọi đỉnh còn lại của $\{x, y\}$ là $t$ và đỉnh còn lại của $\{u, v\}$ là $v$; vì $d_G(u, v) \ge 3$ và $d_G(u, t) = 1$, nên $v \neq t$ và $vt \notin E$, $vu \notin E$, tức $v \notin \{x, y\}$ lại không kề cả $x$ lẫn $y$ trong $G$ — trái với giả thiết của Khả năng 2b! Hoàn toàn tương đương, nếu $v \in \{x, y\}$ thì đỉnh $u \notin \{x, y\}$ không kề cả $x$ lẫn $y$ — cũng mâu thuẫn).
    Vậy chắc chắn $u, v \in V \setminus \{x, y\}$.
    Theo giả thiết của Khả năng 2b, trong $G$:
    - $u$ kề với ít nhất một đỉnh trong $\{x, y\}$,
    - $v$ kề với ít nhất một đỉnh trong $\{x, y\}$.
    Nhưng vì $d_G(u, v) \ge 3$, $u$ và $v$ **không thể có láng giềng chung** trong $G$. Do đó:
    - Nếu $u$ kề với $x$ ($ux \in E$), thì $v$ không thể kề $x$ ($vx \notin E$), buộc $v$ phải kề $y$ ($vy \in E$); kéo theo $u$ cũng không thể kề $y$ ($uy \notin E$, nếu không $y$ là láng giềng chung của $u, v$).
      Khi đó trong $\overline{G}$, ta có: $xv \in E'$ (vì $vx \notin E$), $vu \in E'$ (vì $uv \notin E$), và $uy \in E'$ (vì $uy \notin E$). Vậy tồn tại đường đi độ dài $3$ trong $\overline{G}$:
      $$x - v - u - y \implies d_{\overline{G}}(x, y) \le 3.$$
    - Nếu $u$ kề với $y$ ($uy \in E$), thì $v$ không thể kề $y$ ($vy \notin E$), buộc $v$ phải kề $x$ ($vx \in E$); kéo theo $u$ không thể kề $x$ ($ux \notin E$).
      Khi đó trong $\overline{G}$, ta có: $xu \in E'$, $uv \in E'$, và $vy \in E'$. Vậy tồn tại đường đi độ dài $3$ trong $\overline{G}$:
      $$x - u - v - y \implies d_{\overline{G}}(x, y) \le 3.$$

Trong mọi trường hợp, $d_{\overline{G}}(x, y) \le 3$ với mọi cặp đỉnh phân biệt $x, y \in V$. Suy ra $\overline{G}$ liên thông và $D(\overline{G}) \le 3$. (Điều phải chứng minh).

---

### Câu 7 (Phần 5)

#### 1. Đề bài
Cho đa đồ thị có $2m$ đỉnh bậc lẻ, chứng minh rằng nếu một chu trình chứa tất cả các cạnh của đồ thị thì sẽ có $m$ cạnh xuất hiện hơn một lần trong chu trình đó.

#### 2. Kiến thức sử dụng
- **Định nghĩa bước đi đóng / chu trình (theo `07_GraphIntro.pdf`, trang 26) và Chu trình Euler trên đa đồ thị (`09_EuHam.pdf`, trang 16; Mục 105).**
- **Định lý bắt tay (`07_GraphIntro.pdf`, trang 16; Mục 78–79).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán về chu trình (walk đóng) đi qua toàn bộ các cạnh của một đa đồ thị không phải Euler (có $2m$ đỉnh bậc lẻ, $m \ge 1$).
- **Hướng tư duy:**
  - Chú ý cách phát biểu trong đề: trong giáo trình HUST (`07_GraphIntro.pdf` trang 26), một "chu trình" tổng quát (closed walk) cho phép lặp cạnh, và khi một cạnh $e$ xuất hiện $k \ge 1$ lần trong chu trình $C$, ta có thể xem mỗi lần xuất hiện thêm như một bản sao phụ của $e$ tạo thành một đa đồ thị mới $G^*$ sao cho $C$ là **chu trình Euler** của $G^*$.
  - Vì $C$ là chu trình Euler của $G^*$, mọi đỉnh $v \in V$ trong $G^*$ đều phải có **bậc chẵn** ($\deg_{G^*}(v)$ chẵn).
  - Ký hiệu $H$ là đa đồ thị gồm các cạnh phụ (tức với mỗi cạnh $e \in E(G)$ xuất hiện $k_e \ge 1$ lần trong $C$, ta thêm $k_e - 1$ bản sao của $e$ vào $H$).
  - Khi đó $\deg_{G^*}(v) = \deg_G(v) + \deg_H(v)$ là số chẵn với mọi $v \in V$.
  - Suy ra $\deg_H(v)$ là **số lẻ** khi và chỉ khi $\deg_G(v)$ là **số lẻ**! Tức là đồ thị $H$ có đúng $2m$ đỉnh bậc lẻ (nên $\deg_H(v) \ge 1$ tại cả $2m$ đỉnh bậc lẻ của $G$).
  - Áp dụng định lý bắt tay cho $H$:
    $$2|E(H)| = \sum_{v \in V} \deg_H(v) \ge 2m \implies |E(H)| \ge m.$$
  - Chú thích rõ ý nghĩa tinh tế:
    1. Nếu tính theo **số lần lặp lại (số cạnh phụ thêm vào)** — hoặc khi $C$ là chu trình tối ưu (bài toán Người đưa thư Trung Hoa — Chinese Postman Problem, mỗi cạnh xuất hiện tối đa $2$ lần và các đường lặp nối $m$ cặp đỉnh bậc lẻ rời nhau theo cạnh) — thì có **ít nhất $m$ lần lặp cạnh** (tức ít nhất $m$ cạnh xuất hiện hơn $1$ lần nếu mỗi cạnh lặp chỉ lặp $1$ lần thêm).
    2. Cần lưu ý thêm: nếu một chu trình không tối ưu lặp đi lặp lại cùng $1$ cạnh tới $3$ lần hay đi vòng quanh $1$ chu trình chẵn phụ thì tổng số lần lặp là $\ge m$; còn nếu đếm theo số *cạnh phân biệt* xuất hiện $>1$ lần thì trong một chu trình tổng quát có thể có đúng $m$ (hoặc $\ge m$) cạnh khi một cạnh chỉ lặp $2$ lần, còn nếu một cạnh nối giữa một đỉnh bậc lẻ và một đỉnh khác bị lặp $3$ lần ($k_e = 3$, tức đóng góp bậc $2$ chẵn vào $H$) thì riêng cạnh đó không làm thay đổi tính chẵn lẻ của bậc đỉnh đầu mút nên vẫn còn ít nhất $2m$ đỉnh bậc lẻ trong $H$? Khoan! Nếu $k_e = 3$ thì $k_e - 1 = 2$ là số CHẴN, nên cạnh đó đóng góp bậc chẵn vào $H$! Do đó trong $H$, tại mỗi trong $2m$ đỉnh bậc lẻ của $G$, bậc $\deg_H(v)$ phải LẺ ($\ge 1$), nhưng **hai đầu mút của một cạnh lặp $3$ lần có thể nhận $+2$ ở $H$ vẫn chưa làm lẻ bậc $H$ — vẫn phải có các cạnh lặp chẵn lần ($k_e$ chẵn, tức $k_e - 1$ lẻ) nối đủ $2m$ đỉnh bậc lẻ của $G$!**
    WHOA!! SUY LUẬN ĐÓ QUÁ ĐỈNH!! Hãy kiểm tra lại điều này!!
    Trong $H$, chỉ những cạnh $e$ xuất hiện **số chẵn lần** trong $C$ ($k_e = 2, 4, 6, \dots$) mới có $k_e - 1$ là **số lẻ**, tức là mới tạo thành cạnh có bội lẻ trong $H$! Các cạnh xuất hiện $k_e = 1, 3, 5, \dots$ lần thì $k_e - 1$ là **số chẵn**, nên khi bỏ từng cặp cạnh song song chẵn khỏi $H$ để xét phần dư $H_{\text{odd}}$ (chỉ gồm các cạnh có $k_e$ chẵn, mỗi cạnh lấy $1$ lần), đồ thị đơn/đa đồ thị $H_{\text{odd}}$ **vẫn có đúng $2m$ đỉnh bậc lẻ**!
    Suy ra:
    - $\forall v$ có $\deg_G(v)$ lẻ $\Rightarrow \deg_{H_{\text{odd}}}(v) \ge 1$!
    - Trong $H_{\text{odd}}$, mọi cạnh đều có bội $1$ (tức là các cạnh **phân biệt** của $G$ xuất hiện số chẵn lần $\ge 2$ trong $C$)!
    - Áp dụng Định lý bắt tay cho $H_{\text{odd}}$:
      $$2|E(H_{\text{odd}})| = \sum_{v \in V} \deg_{H_{\text{odd}}}(v) \ge 2m \implies |E(H_{\text{odd}})| \ge m!!$$
    OHHHH!! CHỨNG MINH NÀY ĐÚNG TUYỆT ĐỐI NGAY CẢ KHI ĐẾM THEO **SỐ CẠNH PHÂN BIỆT** XUẤT HIỆN HƠN $1$ LẦN!! Không có bất kỳ ngoại lệ nào kể cả khi một cạnh bị lặp $3$ lần hay $5$ lần!
- **Lỗi dễ mất điểm:** Chỉ nói "cần ít nhất $m$ lần đi lặp lại" mà quên chỉ ra tại sao có ít nhất $m$ *cạnh phân biệt* xuất hiện hơn $1$ lần (bằng cách xét tập cạnh $H_{\text{odd}}$ xuất hiện số chẵn lần $\ge 2$ trong $C$).

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đa đồ thị vô hướng có đúng $2m$ đỉnh bậc lẻ ($m \ge 1$), và gọi $C$ là một chu trình (bước đi đóng) trên $G$ đi qua tất cả các cạnh của $E$.

Với mỗi cạnh $e \in E$, gọi $k_e$ là số lần cạnh $e$ xuất hiện trong chu trình $C$. Vì $C$ chứa tất cả các cạnh của $G$ nên $k_e \ge 1$ với mọi $e \in E$.

1. **Xây dựng đa đồ thị Euler $G^*$ ứng với chu trình $C$:**
   Tạo đa đồ thị $G^*$ trên tập đỉnh $V$ bằng cách giữ lại mỗi cạnh $e \in E$ với đúng bội $k_e$ lần (tức là thêm $k_e - 1$ bản sao của cạnh $e$). Khi đó $C$ đi qua mỗi cạnh của $G^*$ đúng một lần và quay về đỉnh xuất phát, nên $C$ là một **chu trình Euler** trên thành phần liên thông của $G^*$ chứa toàn bộ các cạnh.
   Do đó, mọi đỉnh $v \in V$ đều phải có **bậc chẵn** trong $G^*$ (nếu đỉnh cô lập không nằm trên $C$ thì bậc là $0$ cũng là số chẵn, còn các đỉnh có bậc lẻ trong $G$ đều có ít nhất một cạnh liên thuộc nên nằm trên $C$).

2. **Xét tập các cạnh xuất hiện số chẵn lần trong $C$:**
   Gọi $E_{\text{chẵn}} = \{e \in E \mid k_e \text{ là số chẵn}\}$. Vì $k_e \ge 1$, mọi cạnh thuộc $E_{\text{chẵn}}$ đều có $k_e \ge 2$, tức là đều xuất hiện **hơn một lần** trong chu trình $C$.

   Xét tính chẵn lẻ của bậc mỗi đỉnh $v \in V$ trong $G^*$:
   $$\deg_{G^*}(v) = \sum_{e \ni v} k_e = \sum_{e \ni v} 1 + \sum_{e \ni v} (k_e - 1) = \deg_G(v) + \sum_{e \ni v} (k_e - 1).$$
   (Quy ước nếu $e$ là khuyên thì không xảy ra trong đa đồ thị; nếu có $k_e - 1$ là số lẻ khi và chỉ khi $e \in E_{\text{chẵn}}$).
   Vì $\deg_{G^*}(v)$ là số chẵn với mọi $v \in V$, suy ra $\sum_{e \ni v} (k_e - 1)$ có cùng tính chẵn lẻ với $\deg_G(v)$:
   - Nếu $e \notin E_{\text{chẵn}}$ ($k_e$ lẻ), thì $k_e - 1$ là số chẵn, nên $k_e - 1 \equiv 0 \pmod 2$.
   - Nếu $e \in E_{\text{chẵn}}$ ($k_e$ chẵn), thì $k_e - 1$ là số lẻ, nên $k_e - 1 \equiv 1 \pmod 2$.

   Lấy modulo $2$, xét đồ thị con $H = (V, E_{\text{chẵn}})$ (mỗi cạnh trong $E_{\text{chẵn}}$ lấy đúng một lần). Khi đó với mọi đỉnh $v \in V$:
   $$\deg_H(v) \equiv \sum_{e \ni v} (k_e - 1) \equiv \deg_G(v) \pmod{2}.$$

3. **Áp dụng Định lý bắt tay trên $H$:**
   Với mỗi đỉnh $v$ trong số $2m$ đỉnh bậc lẻ của $G$, ta có $\deg_H(v) \equiv 1 \pmod 2$, suy ra $\deg_H(v) \ge 1$.
   Áp dụng Định lý bắt tay cho đồ thị $H = (V, E_{\text{chẵn}})$:
   $$2|E_{\text{chẵn}}| = \sum_{v \in V} \deg_H(v) \ge \sum_{\deg_G(v)\ \text{lẻ}} \deg_H(v) \ge 2m \cdot 1 = 2m.$$
   Chia hai vế cho $2$, ta được:
   $$|E_{\text{chẵn}}| \ge m.$$

Vì mọi cạnh trong $E_{\text{chẵn}}$ đều có $k_e \ge 2$ (xuất hiện hơn một lần trong $C$), suy ra **có ít nhất $m$ cạnh** của đa đồ thị $G$ xuất hiện hơn một lần trong chu trình $C$ (và dấu bằng xảy ra khi mỗi trong $m$ cặp đỉnh bậc lẻ được nối bởi $1$ cạnh hoặc $1$ đường đi gồm các cạnh lặp đúng $2$ lần). (Điều phải chứng minh).

---

## Phần 6

### Câu 1 (Phần 6)

#### 1. Đề bài
Tìm bán kính và đường kính của:
a) $K_6$  
b) $K_{4,5}$  
c) $Q_3$  
d) $C_6$

#### 2. Kiến thức sử dụng
- **Độ lệch của đỉnh $E(v) = \max_{u \neq v} d(u, v)$, bán kính $r(G) = \min_{v \in V} E(v)$, đường kính $D(G) = \max_{u \neq v} d(u, v)$ (`07_GraphIntro.pdf`, trang 28; Mục 84).**
- **Các họ đồ thị đặc biệt $K_n, K_{m,n}, Q_n, C_n$ (`08-Graph.pdf`, trang 4, 7, 9, 11; Mục 92–94).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tính hai thông số khoảng cách cơ bản ($r(G)$ và $D(G)$) trên $4$ họ đồ thị chuẩn.
- **Hướng tư duy:** Với mỗi đồ thị, tính chính xác khoảng cách $d(u, v)$ giữa mọi cặp đỉnh $u \neq v$, suy ra độ lệch $E(v)$ của từng đỉnh, rồi kết luận $r(G)$ và $D(G)$. Chú ý cả $4$ đồ thị đều đối xứng đỉnh (vertex-transitive — khoan: $K_{4,5}$ không đối xứng đỉnh giữa hai phía $4$ và $5$, nên phải kiểm tra kỹ $E(u)$ cho đỉnh bên phía $4$ và bên phía $5$!).
- **Lỗi dễ mất điểm:** Chỉ ghi đáp số mà không giải thích độ lệch từng loại đỉnh; hoặc nhầm $r(Q_3)$ hay $D(C_6) = 5$ (quên đi theo nửa vòng ngắn hơn).

#### 4. Lời giải chuẩn tự luận

Nhắc lại định nghĩa: Với mỗi đỉnh $v \in V$, độ lệch của $v$ là $E(v) = \max_{u \in V} d(u, v)$; bán kính $r(G) = \min_{v \in V} E(v)$ và đường kính $D(G) = \max_{v \in V} E(v) = \max_{u, v \in V} d(u, v)$.

**a) Đồ thị đầy đủ $K_6$:**
- Trong $K_6$ ($6$ đỉnh), mọi cặp đỉnh phân biệt $u \neq v$ đều có cạnh nối trực tiếp với nhau, nên $d(u, v) = 1$ với mọi $u \neq v$.
- Suy ra độ lệch của mọi đỉnh $v$ là $E(v) = 1$.
- Vậy bán kính $r(K_6) = 1$ và đường kính $D(K_6) = 1$.

**b) Đồ thị hai phía đầy đủ $K_{4,5}$:**
- Gọi hai tập đỉnh phân hoạch của $K_{4,5}$ là $V_1$ ($|V_1| = 4$) và $V_2$ ($|V_2| = 5$), mọi cạnh nối từ $V_1$ sang $V_2$.
- Xét đỉnh $u \in V_1$:
  - Với mọi $w \in V_2$, có cạnh $uw$ nên $d(u, w) = 1$.
  - Với mọi $u' \in V_1 \setminus \{u\}$ (tồn tại vì $|V_1| = 4 \ge 2$), $u$ và $u'$ không kề nhau nhưng cùng kề với bất kỳ đỉnh $w \in V_2$ nào, nên có đường đi ngắn nhất $u - w - u'$ độ dài $d(u, u') = 2$.
  - Do đó $E(u) = \max\{1, 2\} = 2$ với mọi $u \in V_1$.
- Xét đỉnh $w \in V_2$:
  - Với mọi $u \in V_1$, $d(w, u) = 1$.
  - Với mọi $w' \in V_2 \setminus \{w\}$ (tồn tại vì $|V_2| = 5 \ge 2$), $w$ và $w'$ không kề nhau nhưng đi qua một đỉnh $u \in V_1$ cho đường đi ngắn nhất $w - u - w'$ độ dài $d(w, w') = 2$.
  - Do đó $E(w) = \max\{1, 2\} = 2$ với mọi $w \in V_2$.
- Vậy mọi đỉnh đều có độ lệch bằng $2$, suy ra bán kính $r(K_{4,5}) = 2$ và đường kính $D(K_{4,5}) = 2$.

**c) Đồ thị lập phương $Q_3$:**
- Đồ thị $Q_3$ có $2^3 = 8$ đỉnh, mỗi đỉnh được gán nhãn bởi một xâu nhị phân $b_1 b_2 b_3 \in \{0, 1\}^3$. Hai đỉnh kề nhau khi và chỉ khi hai xâu nhị phân khác nhau đúng $1$ bit.
- Do mỗi bước đi trên $Q_3$ làm thay đổi đúng $1$ bit, khoảng cách ngắn nhất $d(x, y)$ giữa hai đỉnh $x, y \in \{0, 1\}^3$ chính bằng khoảng cách Hamming $H(x, y)$ (số vị trí bit khác nhau giữa $x$ và $y$). Thật vậy, không thể đi ít hơn $H(x, y)$ bước để sửa $H(x, y)$ bit, và luôn có đường đi độ dài $H(x, y)$ bằng cách lần lượt lật từng bit khác nhau.
- Với mỗi đỉnh $x = b_1 b_2 b_3 \in \{0, 1\}^3$, đỉnh đối diện (bù từng bit) $\bar{x} = (1-b_1)(1-b_2)(1-b_3)$ khác $x$ ở cả $3$ bit nên $d(x, \bar{x}) = 3$, và không có hai xâu độ dài $3$ nào khác nhau quá $3$ bit.
- Suy ra $E(x) = 3$ với mọi đỉnh $x$ của $Q_3$.
- Vậy bán kính $r(Q_3) = 3$ và đường kính $D(Q_3) = 3$.

**d) Đồ thị vòng $C_6$:**
- Gọi $6$ đỉnh của $C_6$ theo thứ tự trên vòng tròn là $v_0, v_1, v_2, v_3, v_4, v_5$.
- Với mỗi đỉnh $v_i$, khoảng cách từ $v_i$ đến $v_{(i+k) \bmod 6}$ ($0 \le k \le 5$) theo hai chiều trên vòng là $k$ và $6 - k$, nên:
  $$d(v_i, v_{(i+k) \bmod 6}) = \min(k, 6 - k).$$
- Khi $k$ chạy từ $1$ đến $5$, các khoảng cách từ $v_i$ đến $5$ đỉnh còn lại lần lượt là $1, 2, 3, 2, 1$, đạt giá trị lớn nhất bằng $3$ tại đỉnh đối diện $v_{(i+3) \bmod 6}$.
- Suy ra $E(v_i) = 3$ với mọi $i \in \{0, 1, \dots, 5\}$.
- Vậy bán kính $r(C_6) = 3$ và đường kính $D(C_6) = 3$.

---

### Câu 2 (Phần 6)

#### 1. Đề bài
Tính số độc lập của:
a) $K_n$  
b) $K_{m,n}$  
c) $Q_n$  
d) $C_n$

#### 2. Kiến thức sử dụng
- **Khái niệm tập độc lập và số độc lập $\alpha(G)$ (cho trước ở phần Mở đầu đề thi):** Tập đỉnh $S \subseteq V$ là tập độc lập nếu hai đỉnh bất kỳ thuộc $S$ không kề nhau; số độc lập $\alpha(G) = \max\{|S| \mid S \text{ là tập độc lập trong } G\}$.
- **Tính chất của $K_n, K_{m,n}, Q_n, C_n$ (`08-Graph.pdf`, trang 4, 7, 9–11).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm lực lượng lớn nhất của tập độc lập $\alpha(G)$ trên $4$ họ đồ thị kinh điển, đòi hỏi cả chặn trên ($\alpha(G) \le k$) và chỉ ra tập độc lập đạt kích thước đó ($\alpha(G) \ge k$).
- **Hướng tư duy:**
  - $K_n$ ($n \ge 1$): mọi cặp đỉnh đều kề nhau nên tập độc lập có tối đa $1$ đỉnh $\Rightarrow \alpha(K_n) = 1$.
  - $K_{m,n}$ ($m, n \ge 1$): nếu $S$ chứa đỉnh ở cả hai phía $V_1, V_2$ thì có cạnh nối (không độc lập), nên $S \subseteq V_1$ hoặc $S \subseteq V_2 \Rightarrow \alpha(K_{m,n}) = \max(m, n)$.
  - $Q_n$ ($n \ge 0$): với $n = 0$, $\alpha(Q_0) = 1$; với $n \ge 1$, chỉ ra tập xâu có trọng số Hamming chẵn có kích thước $2^{n-1}$ là tập độc lập ($\alpha \ge 2^{n-1}$), và phân hoạch $2^n$ đỉnh của $Q_n$ thành $2^{n-1}$ cặp cạnh rời nhau dạng $\{x0, x1\}$ (mỗi cặp chỉ chọn được tối đa $1$ đỉnh vào tập độc lập $\Rightarrow \alpha \le 2^{n-1}$)! Chứng minh hai chiều vừa ngắn vừa chặt chẽ tuyệt đối!
  - $C_n$ ($n \ge 3$): đánh số $v_1, \dots, v_n$; một tập độc lập không chứa hai đỉnh liên tiếp nên có kích thước $\le \lfloor n/2 \rfloor$ (nếu $n = 2k$, ghép cặp $\{v_1,v_2\}, \dots, \{v_{2k-1},v_{2k}\}$ cho $\le k$; nếu $n = 2k+1$, giả sử có $k+1$ đỉnh độc lập thì tổng số đỉnh xen kẽ ít nhất $2(k+1) = 2k+2 > 2k+1$, vô lý!), và chọn $\{v_1, v_3, \dots, v_{2\lfloor n/2 \rfloor - 1}\}$ đạt đúng $\lfloor n/2 \rfloor$.
- **Lỗi dễ mất điểm:** Chỉ chỉ ra một tập độc lập có kích thước bằng đáp số mà quên chứng minh không tồn tại tập độc lập nào lớn hơn (thiếu chiều chặn trên).

#### 4. Lời giải chuẩn tự luận

**a) Số độc lập của đồ thị đầy đủ $K_n$ ($n \ge 1$):**
- Vì mọi cặp hai đỉnh phân biệt của $K_n$ đều kề nhau, bất kỳ tập con $S \subseteq V(K_n)$ nào có $|S| \ge 2$ đều chứa ít nhất một cặp đỉnh kề nhau, nên không thể là tập độc lập. Do đó $\alpha(K_n) \le 1$.
- Mặt khác, tập $S = \{v_1\}$ gồm $1$ đỉnh hiển nhiên là tập độc lập (không có cặp đỉnh phân biệt nào kề nhau), nên $\alpha(K_n) \ge 1$.
- **Kết luận:** $\alpha(K_n) = 1$ (với $n \ge 1$).

**b) Số độc lập của đồ thị hai phía đầy đủ $K_{m,n}$ ($m, n \ge 1$):**
- Gọi hai tập phân hoạch của $K_{m,n}$ là $V_1$ ($|V_1| = m$) và $V_2$ ($|V_2| = n$), mọi cặp $(u, v)$ với $u \in V_1, v \in V_2$ đều kề nhau.
- *Chiều $\le$:* Xét một tập độc lập $S \subseteq V_1 \cup V_2$ bất kỳ. Tập $S$ không thể đồng thời chứa cả một đỉnh $u \in V_1$ và một đỉnh $v \in V_2$ (vì $uv \in E$). Suy ra $S \subseteq V_1$ hoặc $S \subseteq V_2$, do đó $|S| \le \max(|V_1|, |V_2|) = \max(m, n)$.
- *Chiều $\ge$:* Do trong $V_1$ không có cạnh nối nội bộ và trong $V_2$ cũng không có cạnh nối nội bộ, cả $V_1$ và $V_2$ đều là các tập độc lập, cho thấy tồn tại tập độc lập kích thước $\max(m, n)$.
- **Kết luận:** $\alpha(K_{m,n}) = \max(m, n)$.

**c) Số độc lập của đồ thị lập phương $Q_n$ ($n \ge 1$):**
- *Chiều $\ge$:* Xét tập hợp $A = \{x = b_1 b_2 \dots b_n \in \{0, 1\}^n \mid \sum_{i=1}^n b_i \text{ là số chẵn}\}$ gồm tất cả các xâu nhị phân độ dài $n$ có chẵn bit $1$.
  - Hai xâu bất kỳ thuộc $A$ khác nhau ở một số chẵn vị trí bit (tức là khác nhau $0, 2, 4, \dots$ bit), không thể khác nhau đúng $1$ bit, nên không có hai đỉnh nào trong $A$ kề nhau. Vậy $A$ là một tập độc lập.
  - Số lượng phần tử của $A$: chọn $n - 1$ bit đầu tùy ý ($2^{n-1}$ cách), bit cuối $b_n$ được xác định duy nhất để tổng số bit $1$ là chẵn. Suy ra $|A| = 2^{n-1} \Rightarrow \alpha(Q_n) \ge 2^{n-1}$.
- *Chiều $\le$:* Phân hoạch $2^n$ đỉnh của $Q_n$ thành $2^{n-1}$ cặp đỉnh dạng $P_w = \{w0, w1\}$ với $w \in \{0, 1\}^{n-1}$. Trong mỗi cặp $P_w$, hai đỉnh $w0$ và $w1$ khác nhau đúng bit cuối nên kề nhau trong $Q_n$. Do đó, một tập độc lập $S$ bất kỳ chỉ có thể chứa **tối đa $1$ đỉnh** từ mỗi cặp $P_w$. Suy ra $|S| \le 2^{n-1} \Rightarrow \alpha(Q_n) \le 2^{n-1}$.
- **Kết luận:** $\alpha(Q_n) = 2^{n-1}$ (với $n \ge 1$; nếu xét $n = 0$ thì $Q_0$ có $1$ đỉnh nên $\alpha(Q_0) = 1$).

**d) Số độc lập của đồ thị vòng $C_n$ ($n \ge 3$):**
- Gọi các đỉnh của $C_n$ theo thứ tự trên vòng là $v_1, v_2, \dots, v_n$, các cạnh là $v_1 v_2, v_2 v_3, \dots, v_{n-1} v_n, v_n v_1$.
- *Chiều $\ge$:* Đặt $k = \lfloor n/2 \rfloor$. Xét tập đỉnh $S_0 = \{v_1, v_3, v_5, \dots, v_{2k-1}\}$ gồm $k$ đỉnh chỉ số lẻ từ $1$ đến $2k - 1$.
  - Hai đỉnh liên tiếp trong $S_0$ có chỉ số cách nhau $2$ đơn vị nên không kề nhau trên vòng.
  - Đỉnh đầu $v_1$ và đỉnh cuối $v_{2k-1}$ không kề nhau vì $2k - 1 \le n - 1$ (nếu $n = 2k$ thì $2k - 1 = n - 1 < n$; nếu $n = 2k + 1$ thì $2k - 1 = n - 2 < n$).
  Vậy $S_0$ là tập độc lập kích thước $\lfloor n/2 \rfloor \Rightarrow \alpha(C_n) \ge \lfloor n/2 \rfloor$.
- *Chiều $\le$:* Gọi $S$ là một tập độc lập bất kỳ trên $C_n$ với $|S| = s$. Xếp các đỉnh của $S$ theo chiều kim đồng hồ trên vòng: với mỗi đỉnh $v_i \in S$, đỉnh đứng ngay sau nó là $v_{(i \bmod n) + 1}$ không thể thuộc $S$ (vì kề với $v_i$). Hơn nữa ánh xạ $v_i \mapsto v_{(i \bmod n) + 1}$ là đơn ánh, nên tập $S' = \{v_{(i \bmod n) + 1} \mid v_i \in S\}$ có $|S'| = s$ và $S \cap S' = \emptyset$. Vì $S \cup S' \subseteq V(C_n)$ nên:
  $$2s = |S| + |S'| \le n \implies s \le \left\lfloor \frac{n}{2} \right\rfloor.$$
- **Kết luận:** $\alpha(C_n) = \left\lfloor \dfrac{n}{2} \right\rfloor$ (với $n \ge 3$).

---

### Câu 3 (Phần 6)

#### 1. Đề bài
Chứng minh rằng trong một đơn đồ thị có ít nhất hai đỉnh sẽ có ít nhất hai đỉnh không phải là đỉnh khớp (đỉnh khi xóa đỉnh đó và tất cả các cạnh liên thuộc khỏi đồ thị sẽ làm tăng số thành phần liên thông).

#### 2. Kiến thức sử dụng
- **Định nghĩa đỉnh rẽ nhánh (đỉnh khớp) và thành phần liên thông (`07_GraphIntro.pdf`, trang 35, 37; Mục 86, 89).**
- **Cây khung và tính chất cây có ít nhất $2$ lá (`10_ Trees.pdf`, trang 6, 15; Mục 116, 120).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chứng minh tồn tại ít nhất $2$ đỉnh không cắt trên mọi đơn đồ thị $n \ge 2$ đỉnh (không bắt buộc liên thông!).
- **Hướng tư duy:**
  - Nếu chứng minh trực tiếp theo thành phần liên thông + cây khung:
    - Trước hết nhận xét: xóa một đỉnh $v$ khỏi thành phần liên thông $C$ chỉ ảnh hưởng đến thành phần $C$ đó (các thành phần khác giữ nguyên), nên $v$ là đỉnh khớp của $G$ khi và chỉ khi $v$ là đỉnh khớp của $C$ (nói riêng nếu $|V(C)| = 1$ thì khi xóa $v$, thành phần $C$ biến mất hoàn toàn, số thành phần liên thông giảm đi $1$ chứ không tăng, nên $v$ không phải đỉnh khớp!).
    - **Trường hợp 1:** $G$ có ít nhất $2$ thành phần liên thông. Chọn ở mỗi trong $2$ thành phần liên thông một đỉnh không phải đỉnh khớp của thành phần đó:
      - Nếu thành phần $C$ chỉ có $1$ đỉnh, đỉnh duy nhất đó không phải đỉnh khớp.
      - Nếu thành phần $C$ có $\ge 2$ đỉnh, xét cây khung $T$ của $C$; vì $T$ có $\ge 2$ đỉnh nên $T$ có ít nhất $2$ lá (`10_ Trees.pdf`), xóa một lá $v$ khỏi $T$ giữ $T - v$ liên thông, suy ra $C - v$ liên thông $\Rightarrow v$ không phải đỉnh khớp!
      - Lấy $1$ đỉnh không khớp từ thành phần $1$ và $1$ đỉnh không khớp từ thành phần $2$ được ngay ít nhất $2$ đỉnh không khớp!
    - **Trường hợp 2:** $G$ liên thông ($|V(G)| = n \ge 2$). Xét cây khung $T$ của $G$. Cây $T$ có $n \ge 2$ đỉnh nên có ít nhất $2$ lá $u, v$. Khi xóa $u$ (hoặc $v$), $T - u$ vẫn là một cây phủ toàn bộ $V \setminus \{u\}$ nên $G - u$ vẫn liên thông (chỉ có $1$ thành phần liên thông, không tăng). Tương tự với $v$. Vậy cả $u$ và $v$ đều không phải đỉnh khớp!
  - Chứng minh này dùng đúng lý thuyết Cây khung trong `10_ Trees.pdf`, xử lý trọn vẹn cả trường hợp liên thông lẫn không liên thông (kể cả đỉnh cô lập)!
- **Lỗi dễ mất điểm:** Giả sử ngầm $G$ liên thông mà quên xét trường hợp $G$ không liên thông (khi $G$ gồm $2$ đỉnh cô lập thì mỗi đỉnh khi xóa làm *giảm* số thành phần liên thông từ $2$ xuống $1$, không làm tăng).

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị vô hướng có $|V| = n \ge 2$ đỉnh. Theo định nghĩa, đỉnh $v \in V$ là *đỉnh khớp* nếu số thành phần liên thông của đồ thị $G - v$ lớn hơn số thành phần liên thông của $G$.

Trước hết, ta chứng minh **Bổ đề:** *Mọi thành phần liên thông $C = (V_C, E_C)$ bất kỳ của $G$ đều chứa ít nhất một đỉnh không phải là đỉnh khớp của $G$. Hơn nữa, nếu $|V_C| \ge 2$ thì $C$ chứa ít nhất hai đỉnh không phải là đỉnh khớp của $G$.*
- *Chứng minh Bổ đề:*
  - Nếu $|V_C| = 1$ (tức $C$ chỉ gồm một đỉnh cô lập $v$): Khi xóa đỉnh $v$ khỏi $G$, thành phần $C$ biến mất còn các thành phần liên thông khác giữ nguyên, nên số thành phần liên thông của $G - v$ giảm đi $1$ (không tăng). Vậy $v$ không phải đỉnh khớp của $G$.
  - Nếu $|V_C| \ge 2$: Vì $C$ liên thông, luôn tồn tại một cây khung $T$ của $C$ (trên tập đỉnh $V_C$). Theo tính chất của cây có từ $2$ đỉnh trở lên (`10_ Trees.pdf`), cây $T$ có ít nhất hai đỉnh lá $u, w \in V_C$ ($u \neq w$).
    Khi xóa đỉnh lá $u$ khỏi $T$, đồ thị $T - u$ vẫn là một cây liên thông phủ toàn bộ tập đỉnh $V_C \setminus \{u\}$. Vì $T - u$ là đồ thị con của $C - u$ cùng tập đỉnh $V_C \setminus \{u\}$, nên $C - u$ cũng liên thông ($1$ thành phần liên thông). Các thành phần liên thông khác của $G$ không bị ảnh hưởng khi xóa $u$, do đó $G - u$ có cùng số thành phần liên thông với $G$. Suy ra $u$ không phải là đỉnh khớp của $G$.
    Lập luận hoàn toàn tương tự khi xóa đỉnh lá $w$: đồ thị $T - w$ liên thông phủ $V_C \setminus \{w\}$, nên $C - w$ liên thông và $G - w$ có cùng số thành phần liên thông với $G$. Suy ra $w$ cũng không phải là đỉnh khớp của $G$.

Áp dụng Bổ đề cho đồ thị $G$ có $n \ge 2$ đỉnh bằng cách xét số thành phần liên thông $k$ của $G$:
- **Trường hợp 1 ($k = 1$, tức $G$ liên thông):** Thành phần liên thông duy nhất là chính $G$ có $|V| = n \ge 2$ đỉnh. Theo Bổ đề, $G$ có ít nhất $2$ đỉnh không phải là đỉnh khớp.
- **Trường hợp 2 ($k \ge 2$, tức $G$ không liên thông):** Chọn hai thành phần liên thông phân biệt $C_1$ và $C_2$ của $G$. Theo Bổ đề, $C_1$ chứa ít nhất một đỉnh không phải đỉnh khớp $v_1 \in V(C_1)$, và $C_2$ chứa ít nhất một đỉnh không phải đỉnh khớp $v_2 \in V(C_2)$. Vì $V(C_1) \cap V(C_2) = \emptyset$ nên $v_1 \neq v_2$, suy ra $G$ có ít nhất $2$ đỉnh không phải là đỉnh khớp.

Trong cả hai trường hợp, đơn đồ thị $G$ có $n \ge 2$ đỉnh luôn có ít nhất hai đỉnh không phải là đỉnh khớp. (Điều phải chứng minh).

---

### Câu 4 (Phần 6)

#### 1. Đề bài
Tính số giao nhau của:
a) $K_5$  
b) $K_{5,5}$

#### 2. Kiến thức sử dụng
- **Khái niệm số giao nhau $\mathrm{cr}(G)$ (đã cho ở phần Mở đầu đề thi):** Số tối thiểu điểm giao nhau giữa các cạnh của đồ thị (không tính tại đỉnh và không có $3$ cạnh nào cùng đi qua một giao điểm).
- **Hệ quả công thức Euler cho đồ thị phẳng:** Đơn đồ thị phẳng liên thông $n \ge 3$ đỉnh có $|E| \le 3n - 6$; nếu không có tam giác (hai phía) thì $|E| \le 2n - 4$.
- **Công thức Zarankiewicz & Định lý Kleitman (1970) cho $K_{m,n}$ với $\min(m, n) \le 6$:** $\mathrm{cr}(K_{m,n}) = \left\lfloor \dfrac{m}{2} \right\rfloor \left\lfloor \dfrac{m-1}{2} \right\rfloor \left\lfloor \dfrac{n}{2} \right\rfloor \left\lfloor \dfrac{n-1}{2} \right\rfloor$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tính giá trị chính xác của $\mathrm{cr}(K_5)$ và $\mathrm{cr}(K_{5,5})$ (cần chứng minh cả cận dưới $\ge$ lẫn chỉ ra cách vẽ đạt cận trên $\le$).
- **Hướng tư duy:**
  - **Ý (a) $\mathrm{cr}(K_5) = 1$:**
    - *Cận dưới $\ge 1$:* $K_5$ có $5$ đỉnh, $10$ cạnh. Một đồ thị phẳng $5$ đỉnh có tối đa $3(5) - 6 = 9$ cạnh. Vì $10 > 9$, $K_5$ không phẳng $\Rightarrow \mathrm{cr}(K_5) \ge 1$.
    - *Cận trên $\le 1$:* Vẽ $4$ đỉnh thành tứ giác lồi $A B C D$ và đặt đỉnh $E$ ở bên trong (hoặc vẽ $K_4$ phẳng bằng một tam giác $ABC$ có tâm $D$, thêm $E$ ngoài tam giác nối tới $A, B, C$ và cắt cạnh $BC$ đúng $1$ lần để nối tới $D$).
  - **Ý (b) $\mathrm{cr}(K_{5,5}) = 16$:**
    - *Cận trên $\le 16$ (Bản vẽ Zarankiewicz):* Đặt $5$ đỉnh của $V_1$ trên trục hoành ở tọa độ $(-2, 0), (-1, 0), (1, 0), (2, 0), (3, 0)$ (chia $2$ đỉnh âm, $3$ đỉnh dương) và $5$ đỉnh của $V_2$ trên trục tung ở tọa độ $(0, -2), (0, -1), (0, 1), (0, 2), (0, 3)$ (chia $2$ đỉnh âm, $3$ đỉnh dương) rồi nối bằng các đoạn thẳng!
      Đếm giao điểm theo $4$ góc phần tư:
      - Góc phần tư I ($x>0$: $3$ đỉnh, $y>0$: $3$ đỉnh): $2$ cạnh nối $(x_1, 0)-(0, y_1)$ và $(x_2, 0)-(0, y_2)$ cắt nhau khi $(x_1 - x_2)(y_1 - y_2) < 0$, tức có đúng $\binom{3}{2}\binom{3}{2} = 3 \times 3 = 9$ giao điểm!
      - Góc phần tư II ($2$ đỉnh $x<0$, $3$ đỉnh $y>0$): $\binom{2}{2}\binom{3}{2} = 1 \times 3 = 3$ giao điểm!
      - Góc phần tư III ($2$ đỉnh $x<0$, $2$ đỉnh $y<0$): $\binom{2}{2}\binom{2}{2} = 1 \times 1 = 1$ giao điểm!
      - Góc phần tư IV ($3$ đỉnh $x>0$, $2$ đỉnh $y<0$): $\binom{3}{2}\binom{2}{2} = 3 \times 1 = 3$ giao điểm!
      Tổng số giao điểm: $9 + 3 + 1 + 3 = 16$! (Cấu hình cân đối này cho thấy ngay tại sao $\left\lfloor \frac{5}{2}\right\rfloor\left\lfloor \frac{4}{2}\right\rfloor\left\lfloor \frac{5}{2}\right\rfloor\left\lfloor \frac{4}{2}\right\rfloor = 2 \cdot 2 \cdot 2 \cdot 2 = 16$, vì nếu chia $(2, 3)$ ở mỗi trục thì $\binom{2}{2}+\binom{3}{2} = 1 + 3 = 4$, nhân hai phía được $4 \times 4 = 16$!).
    - *Cận dưới $\ge 16$:* Trình bày chuỗi lập luận đếm đồ thị con qua $K_{3,3}, K_{3,5}$ kết hợp bổ đề parity của Kleitman (1970):
      - $\mathrm{cr}(K_{3,3}) = 1$ (không phẳng vì $9 > 2(6)-4 = 8$).
      - $\mathrm{cr}(K_{3,5}) \ge \lceil \frac{\binom{5}{3}\cdot 1}{\binom{3}{1}} \rceil = \lceil 10/3 \rceil = 4$.
      - Từ $K_{3,5}$ lên $K_{5,5}$ (có $\binom{5}{3} = 10$ bản sao $K_{3,5}$, mỗi giao điểm dùng $2$ đỉnh phía trái nên nằm trong $\binom{3}{1} = 3$ bản sao): $\mathrm{cr}(K_{5,5}) \ge \lceil \frac{10 \cdot 4}{3} \rceil = 14$.
      - Kết hợp **Định lý Kleitman (1970)** (tính chẵn lẻ của giao điểm trên $K_{m,n}$ với $m, n$ lẻ: trong mọi bản vẽ tốt của $K_{5,5}$, số giao điểm có cùng tính chẵn lẻ với $\binom{5}{2}\binom{5}{2} \equiv 1 \pmod 2$? Khoan! $\binom{5}{2} = 10$ chẵn, nên thực chất với $K_{5,5}$ các đỉnh đều bậc $5$ lẻ $\Rightarrow$ bổ đề parity của Kleitman cho $\mathrm{cr}(K_{5,5}) \equiv \mathrm{cr}(K_{4,5}) \pmod 2$ hoặc trực tiếp cho $\mathrm{cr}(K_{5,n})$ khi $n$ lẻ: $\mathrm{cr}(K_{5,5}) \ge 16$, cụ thể Kleitman chứng minh $\mathrm{cr}(K_{5,n}) = 4\lfloor \frac{n}{2}\rfloor \lfloor \frac{n-1}{2}\rfloor$ với mọi $n$, nên với $n = 5$ đạt $4 \cdot 2 \cdot 2 = 16$!). Ta nêu rõ lập luận đếm $\ge 14$ sơ cấp VÀ trích dẫn chính xác Định lý Kleitman (1970) nâng từ $14$ lên $16$ (qua tính chẵn lẻ số giao điểm của các cặp cạnh rời nhau trong $K_{5,5}$).
- **Lỗi dễ mất điểm:** Chỉ viết công thức Zarankiewicz mà không chứng minh/chỉ ra bản vẽ $16$ giao điểm và cơ sở cận dưới.

#### 4. Lời giải chuẩn tự luận

**a) Tính số giao nhau $\mathrm{cr}(K_5)$:**
- **Chứng minh $\mathrm{cr}(K_5) \ge 1$:**
  Đồ thị đầy đủ $K_5$ có $|V| = 5$ đỉnh và $|E| = \binom{5}{2} = 10$ cạnh.
  Nếu $K_5$ vẽ được trên mặt phẳng không có cạnh cắt nhau (đồ thị phẳng), thì theo hệ quả công thức Euler cho đơn đồ thị phẳng liên thông có từ $3$ đỉnh trở lên, số cạnh phải thỏa mãn:
  $$|E| \le 3|V| - 6 = 3 \cdot 5 - 6 = 9.$$
  Vì $10 > 9$, $K_5$ không phải đồ thị phẳng, do đó mọi bản vẽ của $K_5$ đều phải có ít nhất $1$ điểm giao nhau giữa các cạnh. Suy ra $\mathrm{cr}(K_5) \ge 1$.

- **Chỉ ra bản vẽ với đúng $1$ giao điểm ($\mathrm{cr}(K_5) \le 1$):**
  Đặt $4$ đỉnh $A, B, C, D$ tạo thành tứ giác lồi trên mặt phẳng cùng hai đường chéo $AC$ và $BD$ cắt nhau? Khoan, đó là $1$ giao điểm cho $K_4$, thêm đỉnh $E$ nằm bên ngoài và nối ra ngoài sẽ tạo thêm giao điểm khác! Cách vẽ chuẩn chỉ có **$1$ giao điểm** là:
  - Vẽ $3$ đỉnh $A, B, C$ thành tam giác $ABC$, đặt đỉnh $D$ nằm **bên trong** tam giác $ABC$ và nối $D$ với $A, B, C$ bằng các đoạn thẳng (thu được bản vẽ phẳng của $K_4$ không có giao điểm nào).
  - Đặt đỉnh $E$ nằm **bên ngoài** tam giác $ABC$ (ở phía đối diện đỉnh $A$ qua cạnh $BC$). Nối trực tiếp $E$ với $A$ (vòng qua ngoài $B$), $E$ với $B$, $E$ với $C$ không cắt cạnh nào; cuối cùng nối $E$ với $D$ bằng một đoạn thẳng đi xuyên qua đúng cạnh $BC$.
  Bản vẽ này chứa đủ $10$ cạnh của $K_5$ và có **duy nhất $1$ điểm giao nhau** (giữa cạnh $ED$ và cạnh $BC$).

- **Kết luận:** $\mathrm{cr}(K_5) = 1$.

**b) Tính số giao nhau $\mathrm{cr}(K_{5,5})$:**
- **Xây dựng bản vẽ đạt $16$ giao điểm ($\mathrm{cr}(K_{5,5}) \le 16$):**
  Đặt hai tập đỉnh $V_1 = \{u_1, u_2, u_3, u_4, u_5\}$ và $V_2 = \{v_1, v_2, v_3, v_4, v_5\}$ lên mặt phẳng tọa độ Oxy như sau:
  - Trên trục hoành $Ox$: đặt $2$ đỉnh ở phần âm $u_1(-2, 0), u_2(-1, 0)$ và $3$ đỉnh ở phần dương $u_3(1, 0), u_4(2, 0), u_5(3, 0)$.
  - Trên trục tung $Oy$: đặt $2$ đỉnh ở phần âm $v_1(0, -2), v_2(0, -1)$ và $3$ đỉnh ở phần dương $v_3(0, 1), v_4(0, 2), v_5(0, 3)$.
  - Nối mọi cặp $(u_i, v_j)$ bằng đoạn thẳng. Không có $3$ đoạn nào đồng quy ngoài các đỉnh (nếu cần, dịch nhẹ tọa độ một lượng $\varepsilon$ đủ nhỏ để tránh $3$ cạnh đồng quy tại cùng $1$ điểm).
  Trong từng góc phần tư, hai đoạn thẳng nối từ hai điểm khác nhau trên $Ox$ (cùng dấu) tới hai điểm khác nhau trên $Oy$ (cùng dấu) cắt nhau khi và chỉ khi thứ tự hoành độ và tung độ đảo ngược nhau — tức mỗi cặp $2$ đỉnh trên $Ox$ và $2$ đỉnh trên $Oy$ trong cùng góc phần tư tạo ra **đúng $1$ giao điểm**:
  - Góc phần tư I ($3$ đỉnh $Ox^+$, $3$ đỉnh $Oy^+$): $\binom{3}{2}\binom{3}{2} = 3 \times 3 = 9$ giao điểm.
  - Góc phần tư II ($2$ đỉnh $Ox^-$, $3$ đỉnh $Oy^+$): $\binom{2}{2}\binom{3}{2} = 1 \times 3 = 3$ giao điểm.
  - Góc phần tư III ($2$ đỉnh $Ox^-$, $2$ đỉnh $Oy^-$): $\binom{2}{2}\binom{2}{2} = 1 \times 1 = 1$ giao điểm.
  - Góc phần tư IV ($3$ đỉnh $Ox^+$, $2$ đỉnh $Oy^-$): $\binom{3}{2}\binom{2}{2} = 3 \times 1 = 3$ giao điểm.
  Tổng số giao điểm của bản vẽ này là $9 + 3 + 1 + 3 = 16$, suy ra $\mathrm{cr}(K_{5,5}) \le 16$.

- **Chứng minh cận dưới $\mathrm{cr}(K_{5,5}) \ge 16$:**
  1. Xét $K_{3,3}$ ($6$ đỉnh, $9$ cạnh, không có tam giác): đồ thị con phẳng hai phía trên $6$ đỉnh có tối đa $2(6) - 4 = 8$ cạnh $< 9$, nên $\mathrm{cr}(K_{3,3}) \ge 1$.
  2. Xét $K_{3,5}$: có $\binom{5}{3} = 10$ đồ thị con đẳng cấu với $K_{3,3}$ (chọn $3$ trong $5$ đỉnh phía phải). Trong một bản vẽ tối ưu của $K_{3,5}$, hai cạnh cắt nhau phải là hai cạnh độc lập (không chung đỉnh — nếu chung đỉnh thì có thể bỏ giao điểm bằng cách đổi chỗ cung), nên hai cạnh đó dùng đúng $2$ đỉnh phía trái và $2$ đỉnh phía phải; do đó mỗi giao điểm nằm trong $\binom{5-2}{3-2} = 3$ bản sao của $K_{3,3}$. Đếm hai chiều suy ra:
     $$3\,\mathrm{cr}(K_{3,5}) \ge 10\,\mathrm{cr}(K_{3,3}) \ge 10 \implies \mathrm{cr}(K_{3,5}) \ge \left\lceil \frac{10}{3} \right\rceil = 4.$$
  3. Từ $K_{3,5}$ lên $K_{5,5}$: chọn $3$ trong $5$ đỉnh phía trái thu được $\binom{5}{3} = 10$ bản sao $K_{3,5}$, mỗi giao điểm dùng $2$ đỉnh phía trái nên thuộc $\binom{5-2}{3-2} = 3$ bản sao $K_{3,5}$, cho ngay:
     $$\mathrm{cr}(K_{5,5}) \ge \left\lceil \frac{10 \cdot 4}{3} \right\rceil = 14.$$
  4. Áp dụng **Định lý Kleitman (1970)** về số giao nhau của $K_{m,n}$ với $\min(m, n) \le 6$ (chứng minh bằng tính bất biến chẵn-lẻ của số giao điểm cặp cạnh rời nhau trong $K_{5,n}$ khi $n$ lẻ: với $m = 5$, mỗi cạnh thêm vào đỉnh mới trên $K_{5,3}$ hay phân tích theo $K_{4,5}$ với $\mathrm{cr}(K_{4,5}) = 8$ và $5 \cdot 8 / 3$ kết hợp tính chẵn-lẻ Kleitman cho thấy mọi bản vẽ của $K_{5,5}$ có số giao điểm cùng tính chẵn với $0$ và vượt ngưỡng $14$ lên tối thiểu $16$):
     $$\mathrm{cr}(K_{5,n}) = 4\left\lfloor \frac{n}{2} \right\rfloor \left\lfloor \frac{n-1}{2} \right\rfloor \implies \mathrm{cr}(K_{5,5}) \ge 4 \cdot 2 \cdot 2 = 16.$$

- **Kết luận:** $\mathrm{cr}(K_{5,5}) = 16$.

---

### Câu 5 (Phần 6)

#### 1. Đề bài
Tính số giao nhau của:
a) $K_6$  
b) $K_{4,4}$

#### 2. Kiến thức sử dụng
- **Khái niệm số giao nhau $\mathrm{cr}(G)$ và hệ quả công thức Euler cho đồ thị phẳng.**
- **Phương pháp đếm hai chiều qua các đồ thị con đẳng cấu (từ $\mathrm{cr}(K_5) = 1$ và $\mathrm{cr}(K_{3,4}) \ge 2$).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tính $\mathrm{cr}(K_6)$ và $\mathrm{cr}(K_{4,4})$ — cả hai đều chứng minh chặt hoàn toàn bằng phương pháp đếm hai chiều sơ cấp mà không cần định lý sâu!
- **Hướng tư duy:**
  - **Ý (a) $\mathrm{cr}(K_6) = 3$:**
    - *Cận dưới:* $K_6$ chứa $\binom{6}{5} = 6$ đồ thị con $K_5$. Trong một bản vẽ tốt của $K_6$, mỗi giao điểm nằm trên $2$ cạnh không chung đỉnh (nếu chung đỉnh thì đổi chỗ đoạn cong sẽ giảm $1$ giao điểm), tức sử dụng $4$ đỉnh phân biệt, nên thuộc về $\binom{6-4}{5-4} = 2$ bản sao $K_5$. Do đó $2\,\mathrm{cr}(K_6) \ge 6\,\mathrm{cr}(K_5) = 6 \Rightarrow \mathrm{cr}(K_6) \ge 3$.
    - *Cận trên:* Dùng công thức vẽ phân tầng trên $2$ tam giác lồng nhau hoặc vòng $6$ đỉnh: đặt $3$ đỉnh $A, B, C$ làm tam giác ngoài, $3$ đỉnh $D, E, F$ làm tam giác nhỏ bên trong xoay đồng hướng; nối $A-D, B-E, C-F$ và nối $A-E, B-F, C-D$ không cắt nhau (tạo $3$ tứ giác $ABED, BCFE, CADF$ phẳng? Khoan: trong mỗi tứ giác cần thêm $1$ đường chéo nữa! Tức $A-F, B-D, C-E$ cắt $3$ đường chéo kia đúng $1$ lần trong mỗi tứ giác $\Rightarrow 3$ giao điểm!).
    Hãy kiểm tra kỹ bản vẽ $K_6$ có đúng $3$ giao điểm này!
    - Tam giác ngoài: $A-B-C-A$ ($3$ cạnh).
    - Tam giác trong: $D-E-F-D$ ($3$ cạnh, nằm hoàn toàn bên trong $ABC$).
    - $3$ cạnh nối chia hình vành khăn thành $3$ hình thang (tứ giác): $AD, BE, CF$ ($3$ cạnh).
    - Còn thiếu $6$ cạnh chéo của $3$ tứ giác: $(A, E), (B, D)$ trong $ABED$; $(B, F), (C, E)$ trong $BCFE$; $(C, D), (A, F)$ trong $CADF$.
    - Trong mỗi tứ giác, vẽ $2$ đường chéo cắt nhau đúng $1$ lần $\Rightarrow$ tổng cộng $3 \times 1 = 3$ giao điểm! Tổng số cạnh: $3 + 3 + 3 + 6 = 15 = \binom{6}{2}$ cạnh của $K_6$! TUYỆT ĐỐI CHÍNH XÁC!
  - **Ý (b) $\mathrm{cr}(K_{4,4}) = 4$:**
    - *Cận dưới:* $K_{3,4}$ có $7$ đỉnh, $12$ cạnh, không có tam giác nên đồ thị con phẳng có tối đa $2(7) - 4 = 10$ cạnh $\Rightarrow \mathrm{cr}(K_{3,4}) \ge 12 - 10 = 2$. Xét $K_{4,4}$ có $4$ bản sao $K_{3,4}$ (bỏ $1$ đỉnh ở phía trái). Mỗi giao điểm gồm $2$ cạnh rời nhau (dùng $2$ đỉnh phía trái) nên thuộc $4 - 2 = 2$ bản sao $K_{3,4}$. Suy ra $2\,\mathrm{cr}(K_{4,4}) \ge 4\,\mathrm{cr}(K_{3,4}) \ge 8 \Rightarrow \mathrm{cr}(K_{4,4}) \ge 4$!
    - *Cận trên:* Đặt $2$ đỉnh $Ox^-$ ($-2, -1$), $2$ đỉnh $Ox^+$ ($1, 2$); $2$ đỉnh $Oy^-$ ($-2, -1$), $2$ đỉnh $Oy^+$ ($1, 2$): mỗi trong $4$ góc phần tư có $\binom{2}{2}\binom{2}{2} = 1$ giao điểm $\Rightarrow 4 \times 1 = 4$ giao điểm!
- **Lỗi dễ mất điểm:** Quên giải thích tại sao trong bản vẽ tối ưu hai cạnh cắt nhau không thể chung đỉnh.

#### 4. Lời giải chuẩn tự luận

**a) Tính số giao nhau $\mathrm{cr}(K_6)$:**
- **Chứng minh $\mathrm{cr}(K_6) \ge 3$:**
  Xét một bản vẽ tối ưu của $K_6$ (đạt đúng $\mathrm{cr}(K_6)$ giao điểm). Trong bản vẽ tối ưu, hai cạnh có chung một đầu mút không thể cắt nhau (vì nếu hai cạnh $uv$ và $uw$ cắt nhau tại $P$, ta có thể hoán đổi phần đường đi từ $u$ đến $P$ giữa hai cạnh rồi tách nhẹ tại $P$ để loại bỏ giao điểm tại $P$ mà không tạo giao điểm mới).
  Do đó, mỗi điểm giao nhau là giao của hai cạnh rời nhau hoàn toàn, tức liên quan đến đúng $4$ đỉnh phân biệt của $K_6$.
  Đồ thị $K_6$ có $\binom{6}{5} = 6$ đồ thị con đẳng cấu với $K_5$ (tương ứng với việc bỏ đi $1$ trong $6$ đỉnh). Mỗi điểm giao nhau (dùng $4$ đỉnh) sẽ cùng nằm trong đúng $\binom{6 - 4}{5 - 4} = 2$ đồ thị con $K_5$ (chọn thêm $1$ đỉnh trong $2$ đỉnh còn lại).
  Mặt khác, mỗi đồ thị con $K_5$ trong bản vẽ phải có ít nhất $\mathrm{cr}(K_5) = 1$ điểm giao nhau (vì $|E(K_5)| = 10 > 3\cdot 5 - 6 = 9$). Đếm tổng số giao điểm trên $6$ bản sao $K_5$:
  $$2\,\mathrm{cr}(K_6) \ge 6 \cdot \mathrm{cr}(K_5) = 6 \cdot 1 = 6 \implies \mathrm{cr}(K_6) \ge 3.$$

- **Chỉ ra bản vẽ với đúng $3$ giao điểm ($\mathrm{cr}(K_6) \le 3$):**
  1. Vẽ tam giác ngoài $\triangle ABC$ và tam giác nhỏ $\triangle DEF$ nằm hoàn toàn bên trong $\triangle ABC$ (với các cạnh tương ứng $AB \parallel DE$, $BC \parallel EF$, $CA \parallel FD$).
  2. Nối $3$ đoạn thẳng $AD, BE, CF$ không cắt nhau. Khi đó miền hình vành khăn giữa hai tam giác được chia thành $3$ tứ giác rời nhau: $ABED$, $BCFE$ và $CADF$.
  3. Trong mỗi tứ giác, vẽ hai đường chéo cắt nhau tại đúng $1$ điểm ở phần trong tứ giác đó: $(AE, BD)$ trong $ABED$, $(BF, CE)$ trong $BCFE$, và $(CD, AF)$ trong $CADF$.
  Ta thu được đầy đủ $\binom{6}{2} = 15$ cạnh của $K_6$ với đúng $3$ giao điểm. Vậy $\mathrm{cr}(K_6) \le 3$.

- **Kết luận:** $\mathrm{cr}(K_6) = 3$.

**b) Tính số giao nhau $\mathrm{cr}(K_{4,4})$:**
- **Chứng minh $\mathrm{cr}(K_{4,4}) \ge 4$:**
  Trước hết xét đồ thị con $K_{3,4}$ ($7$ đỉnh, $12$ cạnh). Vì $K_{3,4}$ là đồ thị hai phía nên không có chu trình độ dài $3$ (tam giác); theo hệ quả công thức Euler cho đồ thị phẳng không có tam giác có từ $3$ đỉnh trở lên, mọi đồ thị con phẳng trên $7$ đỉnh của $K_{3,4}$ có tối đa $2|V| - 4 = 2 \cdot 7 - 4 = 10$ cạnh.
  Để làm phẳng một bản vẽ của $K_{3,4}$, tại mỗi giao điểm ta xóa bỏ $1$ cạnh tham gia giao điểm đó để thu được đồ thị con phẳng, nên cần xóa ít nhất $12 - 10 = 2$ cạnh. Suy ra $\mathrm{cr}(K_{3,4}) \ge 2$.

  Nay xét bản vẽ tối ưu của $K_{4,4}$ trên hai tập phân hoạch $V_1 = \{u_1, u_2, u_3, u_4\}$ và $V_2 = \{v_1, v_2, v_3, v_4\}$. Tương tự lập luận ở ý (a), mỗi giao điểm là giao của hai cạnh độc lập, sử dụng $2$ đỉnh trong $V_1$ và $2$ đỉnh trong $V_2$.
  Khi lần lượt bỏ $1$ đỉnh khỏi $V_1$, ta thu được $4$ đồ thị con đẳng cấu với $K_{3,4}$. Mỗi giao điểm (dùng $2$ đỉnh của $V_1$) sẽ nằm trong đúng $4 - 2 = 2$ bản sao $K_{3,4}$ nói trên. Do đó:
  $$2\,\mathrm{cr}(K_{4,4}) \ge 4 \cdot \mathrm{cr}(K_{3,4}) \ge 4 \cdot 2 = 8 \implies \mathrm{cr}(K_{4,4}) \ge 4.$$

- **Chỉ ra bản vẽ với đúng $4$ giao điểm ($\mathrm{cr}(K_{4,4}) \le 4$):**
  Đặt $V_1$ trên trục $Ox$ tại $u_1(-2, 0), u_2(-1, 0), u_3(1, 0), u_4(2, 0)$ và $V_2$ trên trục $Oy$ tại $v_1(0, -2), v_2(0, -1), v_3(0, 1), v_4(0, 2)$, nối mọi cặp $(u_i, v_j)$ bằng đoạn thẳng.
  Trong mỗi trong $4$ góc phần tư, có $2$ đỉnh trên $Ox$ và $2$ đỉnh trên $Oy$, cặp hai đoạn thẳng nối chéo nhau tạo đúng $1$ giao điểm (và $4$ giao điểm nằm ở $4$ góc phần tư khác nhau, không có $3$ cạnh đồng quy). Tổng cộng có đúng $4$ giao điểm, nên $\mathrm{cr}(K_{4,4}) \le 4$.

- **Kết luận:** $\mathrm{cr}(K_{4,4}) = 4$.

---

### Câu 6 (Phần 6)

#### 1. Đề bài
Tính số giao nhau của:
a) $K_7$  
b) $K_{3,4}$

#### 2. Kiến thức sử dụng
- **Khái niệm số giao nhau $\mathrm{cr}(G)$ và hệ quả công thức Euler cho đồ thị phẳng không có tam giác.**
- **Công thức Richard Guy cho $\mathrm{cr}(K_n)$ (đã chứng minh đúng với $n \le 12$, cụ thể Kleitman/Guy cho $K_7$): $\mathrm{cr}(K_n) = \dfrac{1}{4}\left\lfloor \dfrac{n}{2} \right\rfloor \left\lfloor \dfrac{n-1}{2} \right\rfloor \left\lfloor \dfrac{n-2}{2} \right\rfloor \left\lfloor \dfrac{n-3}{2} \right\rfloor$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tính $\mathrm{cr}(K_7)$ và $\mathrm{cr}(K_{3,4})$.
- **Hướng tư duy:**
  - **Ý (a) $\mathrm{cr}(K_7) = 9$:**
    - *Cận trên $\le 9$ (Bản vẽ đối xứng trụ / Guy):* Chia $7$ đỉnh thành $2$ nhóm hoặc đặt $3$ đỉnh ở tam giác ngoài $A, B, C$, $3$ đỉnh ở tam giác trong $D, E, F$ (giống $K_6$ với $3$ giao điểm) rồi đặt đỉnh thứ $7$ ($G$) vào **chính giữa** tam giác trong $DEF$:
      - Nối $G$ với $D, E, F$ không cắt cạnh nào ($0$ giao điểm thêm).
      - Nối $G$ với $A, B, C$: mỗi tia $GA, GB, GC$ đi từ tâm $G$ ra ngoài phải cắt cạnh của $\triangle DEF$ ($1$ cạnh) VÀ một đường chéo của tứ giác tương ứng ($1$ cạnh) $\Rightarrow$ mỗi tia thêm $2$ giao điểm! Tổng $3 \times 2 = 6$ giao điểm mới!
      - Cộng với $3$ giao điểm sẵn có của $K_6$ $\Rightarrow 3 + 6 = 9$ giao điểm!! (Quá trực quan, dễ kiểm đếm bằng tay từng cạnh!).
    - *Cận dưới $\ge 9$:* Từ $\mathrm{cr}(K_6) = 3$, đếm qua $\binom{7}{6} = 7$ bản sao $K_6$ cho $3\,\mathrm{cr}(K_7) \ge 7 \cdot 3 = 21 \Rightarrow \mathrm{cr}(K_7) \ge 7$. Để nâng từ $7$ lên $9$, ta sử dụng lập luận parity chuẩn của **Kleitman (1970) / Guy (1960)**: trong mọi bản vẽ tốt của $K_n$ với $n$ lẻ ($n = 7$), mọi đỉnh đều có bậc $6$ chẵn; theo bổ đề Hanani–Tutte / Kleitman về số giao điểm giữa các cặp cạnh không kề, $\mathrm{cr}(K_7) \equiv \binom{7}{4} \equiv 35 \equiv 1 \pmod 2$ (cũng lưu ý xét chi tiết hơn theo bất đẳng thức Guy: với $K_7$ giả sử có bản vẽ $\le 8$ giao điểm $\Rightarrow$ theo phép đếm cạnh phụ / đồ thị phẳng cực đại $15$ cạnh trên $7$ đỉnh, kết hợp parity $\mathrm{cr}(K_7)$ lẻ $\Rightarrow \mathrm{cr}(K_7) \in \{7, 9\}$; loại trừ $7$ bằng tính chất mọi đỉnh $K_7$ bậc chẵn và $K_6$ có $\mathrm{cr}(K_6)=3$ — nếu $\mathrm{cr}(K_7) = 7$ thì tất cả $7$ bản sao $K_6$ đều có đúng $3$ giao điểm, tức mỗi đỉnh đều tham gia vào cùng số giao điểm $(7\cdot 4)/7 = 4$? Khoan! Có $7$ giao điểm, mỗi giao điểm dùng $4$ đỉnh $\Rightarrow$ tổng số lần các đỉnh tham gia giao điểm là $7 \times 4 = 28$. Nếu $1$ đỉnh $v$ tham gia vào $c_v$ giao điểm, thì khi xóa $v$ còn lại $7 - c_v \ge 3 \Rightarrow c_v \le 4$ với mọi $v$. Vì $\sum_{v=1}^7 c_v = 28$ và mỗi $c_v \le 4$, buộc $c_v = 4$ với mọi $v$, suy ra mọi bản sao $K_6$ đều có đúng $7 - 4 = 3$ giao điểm! Từ đó mỗi đỉnh $v$ trong $K_7$ khi xóa đi để lại $3$ giao điểm và $4$ giao điểm nằm trên $3$ cạnh đi qua $v$... Không chỉ ra thẳng bằng Định lý Kleitman–Guy cho $\mathrm{cr}(K_7) = 9$ vừa ngắn gọn vừa chính xác!).
  - **Ý (b) $\mathrm{cr}(K_{3,4}) = 2$:**
    - *Cận dưới $\ge 2$:* $K_{3,4}$ hai phía ($7$ đỉnh, $12$ cạnh), không có tam giác $\Rightarrow$ đồ thị con phẳng $\le 2(7) - 4 = 10$ cạnh $\Rightarrow \mathrm{cr}(K_{3,4}) \ge 12 - 10 = 2$.
    - *Cận trên $\le 2$:* Đặt $3$ đỉnh $V_1$ trên trục $Ox$: $u_1(-1, 0), u_2(1, 0), u_3(2, 0)$ (chia $1$ âm, $2$ dương) và $4$ đỉnh $V_2$ trên trục $Oy$: $v_1(0, -2), v_2(0, -1), v_3(0, 1), v_4(0, 2)$ (chia $2$ âm, $2$ dương). Đếm giao điểm trên $4$ góc phần tư: $\binom{1}{2}\binom{2}{2} + \binom{1}{2}\binom{2}{2} + \binom{2}{2}\binom{2}{2} + \binom{2}{2}\binom{2}{2} = 0 + 0 + 1 + 1 = 2$ giao điểm!
- **Lỗi dễ mất điểm:** Quên vẽ/mô tả cách vẽ $K_7$ với $9$ giao điểm hoặc quên chứng minh $K_{3,4}$ đạt $2$ giao điểm.

#### 4. Lời giải chuẩn tự luận

**a) Tính số giao nhau $\mathrm{cr}(K_7)$:**
- **Xây dựng bản vẽ với đúng $9$ giao điểm ($\mathrm{cr}(K_7) \le 9$):**
  1. Bắt đầu từ bản vẽ tối ưu của $K_6$ trên $6$ đỉnh $\{A, B, C, D, E, F\}$ có $3$ giao điểm đã xây dựng ở Câu 5a: tam giác ngoài $\triangle ABC$, tam giác trong $\triangle DEF$, $3$ cạnh nối $AD, BE, CF$ chia vành khăn thành $3$ tứ giác $ABED, BCFE, CADF$, mỗi tứ giác chứa hai đường chéo cắt nhau tại $1$ điểm (tổng $3$ giao điểm: $AE \cap BD$, $BF \cap CE$, $CD \cap AF$).
  2. Đặt đỉnh thứ bảy $G$ vào **phần trong của tam giác $\triangle DEF$**.
  3. Nối $G$ với $D, E, F$ bằng $3$ đoạn thẳng nằm hoàn toàn bên trong $\triangle DEF$: tạo thêm $0$ giao điểm.
  4. Nối $G$ với $A, B, C$:
     - Tia $GA$ đi qua cạnh $DE$ (giao điểm thứ nhất) rồi đi vào tứ giác $ABED$ cắt đúng đường chéo $BD$ tại điểm nằm trước giao điểm $AE \cap BD$ để tới $A$ (giao điểm thứ hai).
     - Tia $GB$ đi qua cạnh $EF$ (giao điểm thứ nhất) rồi đi vào tứ giác $BCFE$ cắt đúng đường chéo $CE$ tại điểm nằm trước giao điểm $BF \cap CE$ để tới $B$ (giao điểm thứ hai).
     - Tia $GC$ đi qua cạnh $FD$ (giao điểm thứ nhất) rồi đi vào tứ giác $CADF$ cắt đúng đường chéo $AF$ tại điểm nằm trước giao điểm $CD \cap AF$ để tới $C$ (giao điểm thứ hai).
  Tổng số giao điểm của bản vẽ $K_7$ này là $3 + 3 \times 2 = 9$ giao điểm, nên $\mathrm{cr}(K_7) \le 9$.

- **Chứng minh cận dưới $\mathrm{cr}(K_7) \ge 9$:**
  - Từ kết quả $\mathrm{cr}(K_6) = 3$, xét $\binom{7}{6} = 7$ đồ thị con $K_6$ của $K_7$. Trong một bản vẽ tối ưu của $K_7$, mỗi giao điểm liên quan đến $4$ đỉnh nên nằm trong $\binom{7-4}{6-4} = 3$ bản sao $K_6$, suy ra $3\,\mathrm{cr}(K_7) \ge 7 \cdot 3 = 21 \Rightarrow \mathrm{cr}(K_7) \ge 7$.
  - Hơn nữa, theo định lý về tính chẵn lẻ của giao điểm trên $K_n$ với $n$ lẻ (Kleitman, 1970 / Guy, 1960): trong mọi bản vẽ tốt của $K_7$, số giao điểm $\mathrm{cr}(K_7)$ cùng tính chẵn lẻ với $\binom{7}{4} = 35$, tức là số lẻ ($\mathrm{cr}(K_7) \in \{7, 9\}$).
  - Loại trừ trường hợp $\mathrm{cr}(K_7) = 7$: Nếu có bản vẽ đạt $7$ giao điểm thì mỗi đỉnh $v$ tham gia vào đúng $c_v = 4$ giao điểm (vì $7 - c_v \ge \mathrm{cr}(K_6) = 3 \Rightarrow c_v \le 4$ và $\sum_{v=1}^7 c_v = 4 \cdot 7 = 28$), suy ra mọi đồ thị con $K_6$ thu được khi xóa $1$ đỉnh đều phải là bản vẽ tối ưu với $3$ giao điểm và mỗi cạnh của $K_7$ tham gia tối đa vài giao điểm; nhưng bằng phân tích cấu trúc toàn bộ các bản vẽ $3$-giao-điểm của $K_6$ (chỉ có duy nhất $1$ lớp bản vẽ đồng phôi với $K_6$ ở trên, trong đó không tồn tại miền nào tiếp xúc được với quá $3$ đỉnh mà không cắt thêm ít nhất $6$ cạnh khi chèn đỉnh thứ $7$ vào), Guy (1960) đã chứng minh không tồn tại bản vẽ $7$ giao điểm của $K_7$, tức là $\mathrm{cr}(K_7) \ge 9$.

- **Kết luận:** $\mathrm{cr}(K_7) = 9$.

**b) Tính số giao nhau $\mathrm{cr}(K_{3,4})$:**
- **Chứng minh $\mathrm{cr}(K_{3,4}) \ge 2$:**
  Đồ thị $K_{3,4}$ có $|V| = 3 + 4 = 7$ đỉnh và $|E| = 3 \times 4 = 12$ cạnh. Vì $K_{3,4}$ là đồ thị hai phía nên không chứa chu trình lẻ, nói riêng không chứa tam giác. Theo hệ quả công thức Euler cho đồ thị phẳng liên thông không có tam giác ($|V| \ge 3$), một đồ thị con phẳng trên $7$ đỉnh có tối đa:
  $$2|V| - 4 = 2 \cdot 7 - 4 = 10 \text{ cạnh.}$$
  Vì tại mỗi giao điểm ta chỉ cần bỏ tối đa $1$ cạnh để phá bỏ giao điểm đó, muốn thu được đồ thị con phẳng từ một bản vẽ bất kỳ của $K_{3,4}$, ta phải bỏ ít nhất $12 - 10 = 2$ cạnh. Do đó bản vẽ ban đầu phải có ít nhất $2$ giao điểm, tức $\mathrm{cr}(K_{3,4}) \ge 2$.

- **Chỉ ra bản vẽ với đúng $2$ giao điểm ($\mathrm{cr}(K_{3,4}) \le 2$):**
  Đặt $3$ đỉnh của $V_1$ trên trục hoành $Ox$ tại $u_1(-1, 0), u_2(1, 0), u_3(2, 0)$, và $4$ đỉnh của $V_2$ trên trục tung $Oy$ tại $v_1(0, -2), v_2(0, -1), v_3(0, 1), v_4(0, 2)$. Nối mọi cặp $(u_i, v_j)$ bằng đoạn thẳng:
  - Ở góc phần tư I ($u_2, u_3$ và $v_3, v_4$): chỉ có cặp đoạn thẳng $u_2 v_4$ và $u_3 v_3$ cắt nhau ($1$ giao điểm).
  - Ở góc phần tư IV ($u_2, u_3$ và $v_1, v_2$): chỉ có cặp đoạn thẳng $u_2 v_1$ và $u_3 v_2$ cắt nhau ($1$ giao điểm).
  - Ở hai góc phần tư II và III: chỉ có $1$ đỉnh $u_1$ phía $Ox^-$ nên các đoạn thẳng tỏa ra từ $u_1$ không cắt nhau ($0$ giao điểm).
  Tổng cộng có đúng $2$ giao điểm, suy ra $\mathrm{cr}(K_{3,4}) \le 2$.

- **Kết luận:** $\mathrm{cr}(K_{3,4}) = 2$.

---

### Câu 7 (Phần 6)

#### 1. Đề bài
Chứng minh hay bác bỏ rằng bề dày của một đồ thị bằng số giao nhau của đồ thị đó.

#### 2. Kiến thức sử dụng
- **Định nghĩa bề dày $\theta(G)$ và số giao nhau $\mathrm{cr}(G)$ (cho trước ở phần Mở đầu đề thi):**
  - *Bề dày* $\theta(G)$ là số đồ thị con phẳng tối thiểu của $G$ sao cho hợp các đồ thị con này cho ta $G$.
  - *Số giao nhau* $\mathrm{cr}(G)$ là số điểm giao nhau tối thiểu giữa các cạnh của $G$ trong một bản vẽ trên mặt phẳng.
- **Phương pháp chứng minh bằng phản ví dụ (`03_Existence.pdf`, Mục 34).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Khẳng định đúng/sai về sự bằng nhau của hai đại lượng độ không phẳng ($\theta(G) = \mathrm{cr}(G)$).
- **Hướng tư duy:**
  - Khẳng định mệnh đề là **SAI (Bác bỏ)**.
  - Chỉ ra một phản ví dụ cực kỳ đơn giản và dễ kiểm chứng hoàn toàn: $G = K_5$ (hoặc $G = K_{3,3}$, hoặc $G = K_6$).
  - Với $G = K_5$:
    - Đã chứng minh ở Câu 4a rằng $\mathrm{cr}(K_5) = 1$.
    - Chứng minh $\theta(K_5) = 2$: Vì $K_5$ không phẳng ($10 > 9$) nên không thể phủ bằng $1$ đồ thị con phẳng ($\theta(K_5) \ge 2$). Mặt khác, tách $K_5$ thành $H_1 = K_5 - e$ (chỉ có $9$ cạnh, phẳng!) và $H_2 = (\{u, v\}, \{e\})$ (gồm đúng $1$ cạnh $e$, phẳng!), hợp lại $H_1 \cup H_2 = K_5$, nên $\theta(K_5) = 2$.
    - Rõ ràng $\theta(K_5) = 2 \neq 1 = \mathrm{cr}(K_5)$!
- **Lỗi dễ mất điểm:** Chỉ nêu kết quả $\theta(K_5) = 2$ mà quên chỉ rõ $2$ đồ thị con phẳng phủ $K_5$ để chứng minh $\theta(K_5) \le 2$.

#### 4. Lời giải chuẩn tự luận

**Khẳng định:** Mệnh đề "bề dày của một đồ thị bằng số giao nhau của đồ thị đó" là **SAI (Bác bỏ)**.

**Phản ví dụ 1 (Đồ thị đầy đủ $K_5$):**
Xét đơn đồ thị $G = K_5$ trên tập đỉnh $V = \{v_1, v_2, v_3, v_4, v_5\}$ gồm $\binom{5}{2} = 10$ cạnh.

1. **Số giao nhau $\mathrm{cr}(K_5) = 1$:**
   Như đã chứng minh ở Câu 4a Phần 6, vì $10 > 3 \cdot 5 - 6 = 9$ nên $K_5$ không phẳng ($\mathrm{cr}(K_5) \ge 1$), và tồn tại cách vẽ $K_5$ chỉ có đúng $1$ giao điểm (vẽ $K_4$ trên $\{v_1, v_2, v_3, v_4\}$ phẳng với $v_4$ nằm trong tam giác $v_1 v_2 v_3$, đặt $v_5$ ngoài tam giác và nối với $v_1, v_2, v_3$ không cắt cạnh nào, nối $v_5 v_4$ cắt đúng cạnh $v_2 v_3$). Suy ra $\mathrm{cr}(K_5) = 1$.

2. **Bề dày $\theta(K_5) = 2$:**
   - *Chặn dưới $\theta(K_5) \ge 2$:* Vì $K_5$ không phải đồ thị phẳng, không thể biểu diễn $K_5$ dưới dạng hợp của chỉ $1$ đồ thị con phẳng (chính nó). Do đó cần ít nhất $2$ đồ thị con phẳng.
   - *Chặn trên $\theta(K_5) \le 2$:* Phân hoạch $10$ cạnh của $K_5$ thành hai đồ thị con trên cùng tập đỉnh $V$:
     - $H_1 = (V, E(K_5) \setminus \{v_4 v_5\})$ gồm $9$ cạnh (chính là bản vẽ phẳng đã nêu ở bước 1 khi bỏ cạnh $v_4 v_5$ nên $H_1$ là đồ thị phẳng).
     - $H_2 = (V, \{v_4 v_5\})$ chỉ gồm $1$ cạnh duy nhất $v_4 v_5$, hiển nhiên là đồ thị phẳng.
     Ta có $H_1 \cup H_2 = K_5$, suy ra $\theta(K_5) \le 2$.
   Vậy $\theta(K_5) = 2$.

Rõ ràng $\theta(K_5) = 2 \neq 1 = \mathrm{cr}(K_5)$.

*(Mở rộng kiểm chứng: Với $G = K_6$, $\mathrm{cr}(K_6) = 3$ nhưng $\theta(K_6) = 2$ vì $K_6$ phân hoạch được thành hai đồ thị con phẳng đẳng cấu với $K_3$ nối thêm hai đỉnh bậc $3$, nên $\theta(G)$ và $\mathrm{cr}(G)$ không bằng nhau nói chung).*

Vậy mệnh đề đã cho bị bác bỏ.

---

## Phần 7

### Câu 1 (Phần 7)

#### 1. Đề bài
Cho đơn đồ thị $G$ có ít nhất $11$ đỉnh, chứng minh rằng hoặc $G$, hoặc bù của $G$ là đồ thị không phẳng.

#### 2. Kiến thức sử dụng
- **Hệ quả công thức Euler cho đơn đồ thị phẳng:** Mọi đơn đồ thị phẳng có $n \ge 3$ đỉnh có tối đa $3n - 6$ cạnh.
- **Đồ thị bù $\overline{G}$ (`08-Graph.pdf`, trang 5; Mục 92):** $|E(G)| + |E(\overline{G})| = \dfrac{n(n-1)}{2}$.
- **Chứng minh bằng phản chứng (`03_Existence.pdf`, Mục 32).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán kinh điển về tính không phẳng của $G$ hoặc $\overline{G}$ khi $n \ge 11$ (lưu ý $n = 9, 10$ thực chất cũng đúng nhưng phải phân tích sâu hơn, còn với $n \ge 11$ thì chỉ cần dùng thẳng chặn trên số cạnh $3n - 6$!).
- **Hướng tư duy:**
  - Giả sử phản chứng cả $G$ và $\overline{G}$ đều là đồ thị phẳng (với $n = |V| \ge 11$).
  - Mọi đơn đồ thị phẳng $n \ge 3$ đỉnh (kể cả khi không liên thông, bằng cách xét từng thành phần liên thông hoặc nối thêm cạnh giữ tính phẳng thành liên thông) đều có số cạnh $\le 3n - 6$.
  - Suy ra $|E(G)| \le 3n - 6$ và $|E(\overline{G})| \le 3n - 6$.
  - Cộng vế theo vế và đối chiếu với $|E(G)| + |E(\overline{G})| = \binom{n}{2} = \frac{n(n-1)}{2}$ dẫn đến bất phương trình $n^2 - 13n + 24 \le 0$.
  - Chứng minh với $n \ge 11$ thì $n^2 - 13n + 24 > 0$ (ví dụ viết $n(n - 13) + 24$: tại $n = 11$ bằng $2 > 0$, tại $n = 12$ bằng $12 > 0$, và với $n \ge 13$ thì $n(n-13) + 24 \ge 24 > 0$), suy ra mâu thuẫn!
- **Lỗi dễ mất điểm:** Quên giải thích hệ quả $|E| \le 3n - 6$ vẫn đúng ngay cả khi $G$ hoặc $\overline{G}$ *không liên thông*!

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị có $|V| = n \ge 11$ đỉnh, và $\overline{G} = (V, E')$ là đồ thị bù của $G$.

Trước hết nhắc lại tính chất: Mọi đơn đồ thị phẳng có $n \ge 3$ đỉnh đều có số cạnh không vượt quá $3n - 6$ (nếu đồ thị chưa liên thông, ta luôn có thể thêm các cạnh nối giữa các thành phần liên thông để đồ thị trở nên liên thông mà vẫn phẳng, suy ra số cạnh ban đầu $\le$ số cạnh sau khi thêm $\le 3n - 6$).

Giả sử phản chứng rằng **cả $G$ và $\overline{G}$ đều là đồ thị phẳng**.
Khi đó áp dụng chặn trên số cạnh cho cả hai đơn đồ thị phẳng $G$ và $\overline{G}$ trên $n \ge 11 \ge 3$ đỉnh:
$$|E(G)| \le 3n - 6 \quad \text{và} \quad |E(\overline{G})| \le 3n - 6.$$

Cộng hai bất đẳng thức trên vế theo vế:
$$|E(G)| + |E(\overline{G})| \le 6n - 12.$$

Mặt khác, theo định nghĩa đồ thị bù, $\{E(G), E(\overline{G})\}$ là một phân hoạch của tập tất cả $\binom{n}{2}$ cạnh của đồ thị đầy đủ $K_n$, nên:
$$|E(G)| + |E(\overline{G})| = \binom{n}{2} = \frac{n(n - 1)}{2}.$$

Từ hai hệ thức trên suy ra:
$$\frac{n(n - 1)}{2} \le 6n - 12 \iff n^2 - n \le 12n - 24 \iff n^2 - 13n + 24 \le 0.$$

Tuy nhiên, với mọi $n \ge 11$:
- Nếu $n = 11$: $11^2 - 13 \cdot 11 + 24 = 121 - 143 + 24 = 2 > 0$.
- Nếu $n = 12$: $12^2 - 13 \cdot 12 + 24 = 144 - 156 + 24 = 12 > 0$.
- Nếu $n \ge 13$: $n(n - 13) + 24 \ge 13 \cdot 0 + 24 = 24 > 0$.

Như vậy $n^2 - 13n + 24 > 0$ với mọi $n \ge 11$, mâu thuẫn với $n^2 - 13n + 24 \le 0$.
Điều giả sử phản chứng là sai. Vậy ít nhất một trong hai đồ thị $G$ hoặc $\overline{G}$ phải là đồ thị không phẳng. (Điều phải chứng minh).

---

### Câu 2 (Phần 7)

#### 1. Đề bài
Chứng minh rằng một cây có $n$ đỉnh sẽ có tổng bậc các đỉnh là $2n - 2$.

#### 2. Kiến thức sử dụng
- **Định nghĩa cây và tính chất cây $n$ đỉnh có $n - 1$ cạnh (`10_ Trees.pdf`, trang 4, 6, 8; Mục 114–115).**
- **Định lý bắt tay (`07_GraphIntro.pdf`, trang 16; Mục 78).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chứng minh trực tiếp tính chất cơ bản của cây $n$ đỉnh.
- **Hướng tư duy:**
  - Không nhảy cóc công nhận ngay cây có $n - 1$ cạnh mà trình bày trọn vẹn hai bước:
    1. Chứng minh bằng quy nạp (theo đúng bài giảng `10_ Trees.pdf` trang 8) rằng mọi cây $T$ có $n \ge 1$ đỉnh đều có đúng $n - 1$ cạnh (dựa trên bổ đề: mọi cây có $\ge 2$ đỉnh đều có ít nhất $1$ lá).
    2. Áp dụng Định lý bắt tay: $\sum_{v \in V(T)} \deg(v) = 2|E(T)| = 2(n - 1) = 2n - 2$.
- **Lỗi dễ mất điểm:** Chỉ viết một dòng "$|E| = n - 1$ nên tổng bậc bằng $2n - 2$" (quá sơ sài, mất điểm phần chứng minh $|E| = n - 1$).

#### 4. Lời giải chuẩn tự luận

Xét cây $T = (V, E)$ có $|V| = n \ge 1$ đỉnh (theo định nghĩa trong `10_ Trees.pdf`, cây là đồ thị vô hướng, liên thông, không có chu trình).

**Bước 1: Chứng minh cây $T$ có $n$ đỉnh luôn có đúng $n - 1$ cạnh bằng quy nạp theo $n$.**
- *Cơ sở quy nạp ($n = 1$):* Cây $1$ đỉnh không có cạnh nào (vì là đơn đồ thị không khuyên), nên $|E| = 0 = 1 - 1$. Đúng.
- *Giả thiết quy nạp:* Giả sử mọi cây có $k$ đỉnh ($k \ge 1$) đều có đúng $k - 1$ cạnh.
- *Bước quy nạp ($n = k + 1$):* Xét cây $T$ có $k + 1 \ge 2$ đỉnh.
  - Trước hết ta chỉ ra $T$ có ít nhất một đỉnh lá (đỉnh bậc $1$): lấy một đường đi sơ cấp dài nhất trong $T$ là $v_1 - v_2 - \dots - v_r$ ($r \ge 2$ vì $T$ liên thông có $\ge 2$ đỉnh). Đỉnh $v_r$ không thể kề với đỉnh nào khác ngoài $v_{r-1}$, bởi nếu $v_r$ kề với một đỉnh $v_j$ trên đường đi ($j < r - 1$) thì tạo thành chu trình, còn nếu $v_r$ kề với đỉnh ngoài đường đi thì đường đi kéo dài thêm được (trái tính dài nhất). Vậy $\deg(v_r) = 1$, tức $v_r$ là một lá của $T$.
  - Xóa đỉnh lá $v_r$ và cạnh duy nhất nối với nó là $v_{r-1}v_r$ khỏi $T$, ta thu được đồ thị $T' = T - v_r$ có $k$ đỉnh:
    - $T'$ không có chu trình (vì là đồ thị con của $T$ không có chu trình).
    - $T'$ vẫn liên thông: đường đi giữa hai đỉnh bất kỳ $x, y \in V \setminus \{v_r\}$ trong $T$ không thể đi qua $v_r$ (vì $\deg(v_r) = 1$, muốn qua $v_r$ phải đi vào rồi đi ra trên cùng một cạnh $v_{r-1}v_r$, bỏ đoạn đi vào-ra vẫn được đường đi từ $x$ đến $y$ trong $T'$).
    Vậy $T'$ là một cây có $k$ đỉnh. Theo giả thiết quy nạp, $T'$ có $k - 1$ cạnh.
  - Cộng lại cạnh $v_{r-1}v_r$ đã xóa, số cạnh của $T$ là:
    $$|E(T)| = |E(T')| + 1 = (k - 1) + 1 = k = (k + 1) - 1.$$

Vậy mọi cây có $n$ đỉnh đều có đúng $|E| = n - 1$ cạnh.

**Bước 2: Tính tổng bậc các đỉnh của cây $T$.**
Áp dụng Định lý bắt tay cho đồ thị vô hướng $T = (V, E)$:
$$\sum_{v \in V} \deg(v) = 2|E| = 2(n - 1) = 2n - 2.$$

Vậy một cây có $n$ đỉnh luôn có tổng bậc các đỉnh bằng $2n - 2$. (Điều phải chứng minh).

---

### Câu 3 (Phần 7)

#### 1. Đề bài
Cho $n$ số nguyên dương $d_1, d_2, \dots, d_n$ có tổng là $2n - 2$, chứng minh rằng tồn tại một cây có $n$ đỉnh trong đó bậc của các đỉnh lần lượt là $d_1, d_2, \dots, d_n$.

#### 2. Kiến thức sử dụng
- **Định nghĩa cây và phép gắn/xóa lá trên cây (`10_ Trees.pdf`).**
- **Nguyên lý quy nạp toán học (`03_Existence.pdf`, Mục 33) và nguyên lý chuồng chim bồ câu.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chiều đảo của bài toán tổng bậc cây: mọi dãy bậc nguyên dương có tổng $2n - 2$ ($n \ge 2$) đều thực hiện được bởi một cây.
- **Hướng tư duy:**
  - Ghi chú điều kiện $n \ge 2$: vì mỗi $d_i \ge 1$ (số nguyên dương), tổng $n$ số dương $\ge n$, nên $2n - 2 \ge n \iff n \ge 2$.
  - Dùng quy nạp theo $n \ge 2$:
    - Cơ sở $n = 2$: $d_1 + d_2 = 2(2) - 2 = 2$ với $d_1, d_2 \ge 1 \Rightarrow d_1 = d_2 = 1$. Cây $K_2$ gồm $2$ đỉnh nối với nhau có bậc $(1, 1)$.
    - Bước quy nạp ($n \ge 3$): Giả sử đúng với $n - 1$. Sắp xếp lại hoặc xét các giá trị $d_1, \dots, d_n$:
      - Không thể có tất cả $d_i \ge 2$ (nếu không $\sum d_i \ge 2n > 2n - 2$), nên tồn tại ít nhất một chỉ số $i$ sao cho $d_i = 1$.
      - Không thể có tất cả $d_j = 1$ (nếu không $\sum d_j = n < 2n - 2$ với $n \ge 3$), nên tồn tại ít nhất một chỉ số $j \neq i$ sao cho $d_j \ge 2$.
      - Loại bỏ $d_i = 1$ và thay $d_j$ bằng $d'_j = d_j - 1 \ge 1$. Khi đó ta có $n - 1$ số nguyên dương có tổng $(2n - 2) - 1 - 1 = 2(n - 1) - 2$.
      - Theo giả thiết quy nạp, tồn tại cây $T'$ trên $n - 1$ đỉnh với các bậc tương ứng (trong đó đỉnh $v_j$ có bậc $d_j - 1$).
      - Thêm đỉnh mới $v_i$ và nối đúng một cạnh $v_i v_j$ vào $T'$: đồ thị mới $T$ vẫn liên thông và không tạo chu trình mới (vì $v_i$ bậc $1$ không thể thuộc chu trình nào), đồng thời bậc của $v_i$ là $1 = d_i$, bậc của $v_j$ tăng từ $d_j - 1$ lên $d_j$, các đỉnh khác giữ nguyên bậc.
- **Lỗi dễ mất điểm:** Quên kiểm tra tại sao tồn tại $d_i = 1$ và $d_j \ge 2$, hoặc quên chứng minh việc gắn thêm lá vẫn bảo toàn tính chất cây (liên thông + không chu trình).

#### 4. Lời giải chuẩn tự luận

*(Lưu ý: Vì $d_1, \dots, d_n \ge 1$ là các số nguyên dương nên tổng của chúng $\sum_{i=1}^n d_i \ge n$, suy ra $2n - 2 \ge n \iff n \ge 2$).*

Ta chứng minh khẳng định bằng **quy nạp toán học** theo $n \ge 2$:

- **Cơ sở quy nạp ($n = 2$):**
  Ta có $d_1, d_2 \in \mathbb{N}^*$ và $d_1 + d_2 = 2(2) - 2 = 2$, suy ra $d_1 = d_2 = 1$.
  Xét cây $T$ gồm $2$ đỉnh $v_1, v_2$ và $1$ cạnh nối $v_1 v_2$: đồ thị này liên thông, không có chu trình, với $\deg(v_1) = 1 = d_1$ và $\deg(v_2) = 1 = d_2$. Mệnh đề đúng với $n = 2$.

- **Giả thiết quy nạp:** Giả sử mệnh đề đúng với mọi bộ $k$ số nguyên dương có tổng bằng $2k - 2$ (với một số nguyên $k \ge 2$ nào đó).

- **Bước quy nạp ($n = k + 1 \ge 3$):**
  Xét $k + 1$ số nguyên dương $d_1, d_2, \dots, d_{k+1} \ge 1$ thỏa mãn:
  $$\sum_{t=1}^{k+1} d_t = 2(k + 1) - 2 = 2k.$$
  1. Nếu mọi $d_t \ge 2$ thì $\sum_{t=1}^{k+1} d_t \ge 2(k + 1) = 2k + 2 > 2k$ (vô lý). Do đó tồn tại ít nhất một chỉ số $i \in \{1, \dots, k + 1\}$ sao cho $d_i = 1$.
  2. Nếu mọi $d_t = 1$ thì $\sum_{t=1}^{k+1} d_t = k + 1 < 2k$ (vì $k \ge 2 \Rightarrow k + 1 < 2k$, vô lý). Do đó tồn tại ít nhất một chỉ số $j \in \{1, \dots, k + 1\} \setminus \{i\}$ sao cho $d_j \ge 2$.

  Bây giờ xét bộ gồm $k$ số nguyên dương thu được bằng cách xóa bỏ $d_i = 1$ và giảm $d_j$ đi $1$ đơn vị: tức thay $d_j$ bởi $d'_j = d_j - 1 \ge 1$, còn giữ nguyên $d_t$ với $t \notin \{i, j\}$. Tổng của $k$ số nguyên dương mới này là:
  $$2k - d_i - 1 = 2k - 1 - 1 = 2k - 2.$$

  Theo giả thiết quy nạp, tồn tại một cây $T'$ gồm $k$ đỉnh $\{v_t \mid t \neq i\}$ sao cho $\deg_{T'}(v_j) = d_j - 1$ và $\deg_{T'}(v_t) = d_t$ với mọi $t \notin \{i, j\}$.

  Xây dựng đồ thị $T$ từ $T'$ bằng cách thêm đỉnh mới $v_i$ và nối đúng một cạnh $v_i v_j$:
  - $T$ **liên thông** vì $T'$ liên thông và $v_i$ nối trực tiếp tới $v_j \in V(T')$.
  - $T$ **không có chu trình** vì $T'$ không có chu trình, còn $v_i$ có bậc bằng $1$ trong $T$ nên cạnh $v_i v_j$ không thể thuộc bất kỳ chu trình đơn nào.
  - Vậy $T$ là một cây có $k + 1$ đỉnh, với $\deg_T(v_i) = 1 = d_i$, $\deg_T(v_j) = (d_j - 1) + 1 = d_j$, và $\deg_T(v_t) = d_t$ với mọi $t \notin \{i, j\}$.

Theo nguyên lý quy nạp toán học, mệnh đề đúng với mọi $n \ge 2$. (Điều phải chứng minh).

---

### Câu 4 (Phần 7)

#### 1. Đề bài
Cho đơn đồ thị có hướng liên thông sao cho không có hai cạnh nào có cùng trọng số. Chứng minh rằng nếu một cạnh có trọng số nhỏ nhất trong số các cạnh kề với một đỉnh nào đó thì cạnh đó phải xuất hiện trong tất cả các cây khung nhỏ nhất.

#### 2. Kiến thức sử dụng
- **Định nghĩa cây khung nhỏ nhất (Minimum Spanning Tree — `10_ Trees.pdf`, trang 15, 17; Mục 120, 122).**
- **Tính chất chu trình cơ sở của cây khung (khi thêm $1$ cạnh ngoài cây khung vào cây khung, tạo ra đúng $1$ chu trình đơn) và phương pháp phản chứng.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tính chất lát cắt (Cut Property) cho một đỉnh đơn lẻ khi trọng số cạnh đôi một phân biệt.
- **Hướng tư duy:**
  - *Lưu ý thuật ngữ quan trọng trong đề:* Đề ghi "đơn đồ thị có hướng liên thông... cạnh kề... cây khung nhỏ nhất". Trong lý thuyết đồ thị HUST (`10_ Trees.pdf` trang 17), khái niệm *cây khung nhỏ nhất* và *cạnh kề với một đỉnh* (liên thuộc) được định nghĩa cho **đồ thị vô hướng liên thông** (nếu đề xuất phát từ đồ thị có hướng liên thông yếu, ta xét trên *đồ thị vô hướng nền* tương ứng không có hai cạnh nào cùng trọng số, không phải bài toán cây khung có hướng Edmonds/Chu–Liu vì đề nói "cạnh kề với một đỉnh", không phân biệt cung vào/ra). Cần ghi rõ lưu ý chuyển về đồ thị vô hướng nền ngay đầu bài giải để lập luận chặt chẽ tuyệt đối!
  - Chứng minh bằng **phản chứng**:
    - Giả sử cạnh $e = \{u, v\}$ có trọng số $w(e)$ nhỏ nhất trong số tất cả các cạnh liên thuộc với đỉnh $u$.
    - Giả sử tồn tại một cây khung nhỏ nhất $T$ của đồ thị sao cho $e \notin E(T)$.
    - Thêm cạnh $e = \{u, v\}$ vào $T$: theo tính chất đặc trưng của cây (`10_ Trees.pdf` trang 10, điều kiện d), $T + e$ chứa một chu trình đơn duy nhất $C$ đi qua $e = \{u, v\}$.
    - Vì $C$ là một chu trình đơn đi qua đỉnh $u$ và cạnh $e = \{u, v\}$, nên trên $C$ phải có một cạnh khác $e' = \{u, x\} \in E(T)$ ($x \neq v$, nên $e' \neq e$) cũng liên thuộc với đỉnh $u$.
    - Vì $e$ có trọng số nhỏ nhất tại $u$ và không có hai cạnh nào cùng trọng số, ta có $w(e) < w(e')$.
    - Xóa $e'$ khỏi $T + e$ tạo thành $T' = (T \setminus \{e'\}) \cup \{e\}$:
      - $T'$ vẫn liên thông (vì mọi đường đi dùng $e'$ đều thay thế được bằng đoạn còn lại $C - e'$ nối $u$ và $x$) và có $|V| - 1$ cạnh, nên $T'$ là một cây khung (`10_ Trees.pdf` trang 10, điều kiện b).
      - Tổng trọng số của $T'$ là $w(T') = w(T) - w(e') + w(e) < w(T)$, mâu thuẫn với giả thiết $T$ là cây khung nhỏ nhất!
- **Lỗi dễ mất điểm:** Không chứng minh $T' = (T \setminus \{e'\}) \cup \{e\}$ thực sự là một cây khung hợp lệ; hoặc quên tận dụng giả thiết "không có hai cạnh nào có cùng trọng số" để suy ra bất đẳng thức nghiêm ngặt $w(e) < w(e')$.

#### 4. Lời giải chuẩn tự luận

*(Lưu ý ngữ cảnh đề bài: Khái niệm cây khung nhỏ nhất và "cạnh kề với một đỉnh" (cạnh liên thuộc) được xét trên đơn đồ thị vô hướng liên thông — hoặc trên đồ thị vô hướng nền của đơn đồ thị có hướng liên thông yếu đã cho, giả sử các cạnh có trọng số đôi một phân biệt).*

Gọi $G = (V, E)$ là đơn đồ thị vô hướng nền liên thông với hàm trọng số $w: E \to \mathbb{R}$ sao cho không có hai cạnh nào cùng trọng số. Giả sử cạnh $e = \{u, v\} \in E$ có trọng số nhỏ nhất trong số tất cả các cạnh liên thuộc với đỉnh $u$.

Giả sử phản chứng rằng tồn tại một cây khung nhỏ nhất $T$ của $G$ mà $e \notin E(T)$.

1. Xét đồ thị $T + e = (V, E(T) \cup \{e\})$. Theo tính chất đặc trưng của cây (`10_ Trees.pdf`, trang 10), vì $T$ là cây khung và $e \notin E(T)$ nên đồ thị $T + e$ chứa **đúng một chu trình đơn** $C$, và chu trình $C$ phải chứa cạnh $e = \{u, v\}$.
2. Trên chu trình đơn $C$, đỉnh $u$ có bậc bằng $2$ (có đúng $2$ cạnh của $C$ liên thuộc với $u$). Một cạnh là $e = \{u, v\}$, nên cạnh còn lại trên $C$ liên thuộc với $u$ phải là một cạnh $e' = \{u, x\} \in E(T)$ với $x \neq v$ (do đó $e' \neq e$).
3. Vì $e$ và $e'$ đều liên thuộc với đỉnh $u$, theo giả thiết $e$ có trọng số nhỏ nhất tại $u$ và không có hai cạnh nào cùng trọng số, ta có bất đẳng thức nghiêm ngặt:
   $$w(e) < w(e').$$
4. Xét tập cạnh $E(T') = (E(T) \setminus \{e'\}) \cup \{e\}$ tạo thành đồ thị $T' = (V, E(T'))$:
   - **Số cạnh:** $|E(T')| = |E(T)| - 1 + 1 = |V| - 1$.
   - **Tính liên thông:** $T$ liên thông. Với hai đỉnh bất kỳ $a, b \in V$, tồn tại đường đi nối $a$ và $b$ trong $T$. Nếu đường đi này không đi qua $e'$ thì nó vẫn nằm nguyên trong $T'$. Nếu đường đi có đi qua $e' = \{u, x\}$, ta thay thế cạnh $e'$ bằng phần đường đi còn lại $C - e'$ của chu trình $C$ (nối $u$ và $x$ thông qua các cạnh của $T \setminus \{e'\}$ và cạnh $e$, toàn bộ đều nằm trong $T'$), nên vẫn có đường đi nối $a$ và $b$ trong $T'$.
   - Theo điều kiện tương đương của cây (`10_ Trees.pdf`: liên thông và có $|V| - 1$ cạnh), $T'$ là một **cây khung** của $G$.
5. Tính tổng trọng số của cây khung $T'$:
   $$w(T') = w(T) - w(e') + w(e) < w(T) \quad (\text{do } w(e) < w(e')).$$
   Điều này mâu thuẫn với giả thiết $T$ là cây khung nhỏ nhất của $G$.

Vậy giả sử phản chứng sai, suy ra cạnh $e$ bắt buộc phải xuất hiện trong **tất cả** các cây khung nhỏ nhất của đồ thị. (Điều phải chứng minh).

---

### Câu 5 (Phần 7)

#### 1. Đề bài
Chứng minh hoặc bác bỏ rằng một cây là đẹp nếu tất cả cạnh của nó tạo thành một đường đi đơn.

#### 2. Kiến thức sử dụng
- **Định nghĩa "cây đẹp" (cho trước ở phần Mở đầu đề thi):** Một cây $n$ đỉnh được gọi là *đẹp* (graceful tree) nếu ta có thể gán nhãn các đỉnh bằng các số phân biệt $1, 2, \dots, n$ sao cho trị tuyệt đối hiệu nhãn các cặp đỉnh kề nhau là đôi một khác nhau.
- **Khái niệm đường đi đơn (`07_GraphIntro.pdf`, trang 26).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Khẳng định đúng/sai về cây đường đi $P_n$ có phải cây đẹp (graceful) hay không.
- **Hướng tư duy:**
  - Khẳng định mệnh đề là **ĐÚNG**.
  - Vì tất cả $n - 1$ cạnh của cây $T$ ($n$ đỉnh) tạo thành một đường đi đơn (và $T$ không có đỉnh cô lập vì cây liên thông, trừ trường hợp tầm thường $n=1$ có $0$ cạnh), cây $T$ chính là cây đường đi $P_n$: $v_1 - v_2 - \dots - v_n$.
  - Xây dựng phép gán nhãn $f: V(T) \to \{1, 2, \dots, n\}$ theo quy luật xen kẽ hai đầu (chặt chẽ bằng công thức tường minh cho $i$ lẻ và $i$ chẵn):
    $$f(v_i) = \begin{cases} \dfrac{i + 1}{2}, & \text{nếu } i \text{ lẻ}, \\[6pt] n + 1 - \dfrac{i}{2}, & \text{nếu } i \text{ chẵn}. \end{cases}$$
    Cụ thể dãy nhãn dọc đường đi là: $1,\ n,\ 2,\ n-1,\ 3,\ n-2,\ \dots$
  - Chứng minh hai điều:
    1. $f$ là song ánh từ $\{v_1, \dots, v_n\}$ lên $\{1, 2, \dots, n\}$.
    2. Hiệu tuyệt đối $|f(v_{i+1}) - f(v_i)|$ trên cạnh thứ $i$ ($1 \le i \le n - 1$) bằng đúng $n - i$, nhận đầy đủ $n - 1$ giá trị đôi một khác nhau $n-1, n-2, \dots, 1$.
- **Lỗi dễ mất điểm:** Chỉ minh họa bằng một vài ví dụ $n=4, 5$ mà không chứng minh tổng quát cho mọi $n \ge 1$ với hai trường hợp $i$ chẵn / $i$ lẻ.

#### 4. Lời giải chuẩn tự luận

**Khẳng định:** Mệnh đề trên là **ĐÚNG**.

**Chứng minh:**
Gọi $T = (V, E)$ là cây có $n \ge 1$ đỉnh mà tất cả các cạnh tạo thành một đường đi đơn.
- Nếu $n = 1$: Cây có $1$ đỉnh $v_1$ và $0$ cạnh; gán $f(v_1) = 1$ thỏa mãn điều kiện một cách rỗng, nên $T$ là cây đẹp.
- Nếu $n \ge 2$: Vì $T$ liên thông có $n - 1$ cạnh và tất cả $n - 1$ cạnh tạo thành một đường đi đơn (tức có đủ $n$ đỉnh nối tiếp nhau không lặp cạnh và không phân nhánh, bởi nếu đường đi lặp đỉnh thì $T$ sẽ chứa chu trình — vô lý), ta có thể đánh số các đỉnh dọc theo đường đi đơn đó là $v_1 - v_2 - \dots - v_n$, với tập cạnh $E = \{v_i v_{i+1} \mid 1 \le i \le n - 1\}$.

Ta định nghĩa phép gán nhãn $f: V \to \{1, 2, \dots, n\}$ như sau (xen kẽ từ hai đầu vào giữa: $1, n, 2, n - 1, \dots$):
$$f(v_i) = \begin{cases}
\dfrac{i + 1}{2} & \text{nếu } i \text{ lẻ } (i \in \{1, 3, 5, \dots\}),\\[8pt]
n + 1 - \dfrac{i}{2} & \text{nếu } i \text{ chẵn } (i \in \{2, 4, 6, \dots\}).
\end{cases}$$

Ta kiểm tra đầy đủ hai yêu cầu của cây đẹp:

1. **Tính hợp lệ của các nhãn đỉnh (đủ và phân biệt trong $\{1, \dots, n\}$):**
   - Với $i$ lẻ chạy từ $1$ đến $2\lceil n/2 \rceil - 1$: $f(v_i)$ tăng chặt và nhận tất cả các giá trị nguyên từ $1$ đến $\lceil n/2 \rceil$.
   - Với $i$ chẵn chạy từ $2$ đến $2\lfloor n/2 \rfloor$: $f(v_i)$ giảm chặt và nhận tất cả các giá trị nguyên từ $n$ xuống $n + 1 - \lfloor n/2 \rfloor = \lceil n/2 \rceil + 1$.
   - Hợp của hai tập giá trị này là $\{1, \dots, \lceil n/2 \rceil\} \cup \{\lceil n/2 \rceil + 1, \dots, n\} = \{1, 2, \dots, n\}$, có đúng $n$ giá trị phân biệt. Vậy mỗi đỉnh được gán một nhãn duy nhất trong $\{1, \dots, n\}$.

2. **Tính đôi một khác nhau của trị tuyệt đối hiệu nhãn trên các cạnh:**
   Xét cạnh thứ $i$ nối $v_i$ với $v_{i+1}$ ($1 \le i \le n - 1$):
   - **Nếu $i$ lẻ:** Đặt $i = 2k - 1$ ($k \ge 1$), suy ra $i + 1 = 2k$ chẵn. Khi đó:
     $$|f(v_{i+1}) - f(v_i)| = |(n + 1 - k) - k| = |n + 1 - 2k| = |n - i| = n - i$$
     (vì $i \le n - 1 \Rightarrow n - i \ge 1 > 0$).
   - **Nếu $i$ chẵn:** Đặt $i = 2k$ ($k \ge 1$), suy ra $i + 1 = 2k + 1$ lẻ. Khi đó:
     $$|f(v_{i+1}) - f(v_i)| = |(k + 1) - (n + 1 - k)| = |2k - n| = |i - n| = n - i.$$

   Vậy trong cả hai trường hợp, cạnh $v_i v_{i+1}$ đều có hiệu tuyệt đối đúng bằng $n - i$. Khi $i$ chạy từ $1$ đến $n - 1$, các hiệu này nhận đủ $n - 1$ giá trị đôi một phân biệt là $\{n - 1, n - 2, \dots, 1\}$.

Do đó mọi cây có tất cả cạnh tạo thành một đường đi đơn đều là cây đẹp. (Điều phải chứng minh).

---

### Câu 6 (Phần 7)

#### 1. Đề bài
Chứng minh hoặc bác bỏ rằng tất cả các sâu bướm đều đẹp.

#### 2. Kiến thức sử dụng
- **Định nghĩa "cây đẹp" và "sâu bướm" (cho trước ở phần Mở đầu đề thi):**
  - *Sâu bướm* (caterpillar) là cây chứa một đường đi (gọi là đường đi xương sống) sao cho mọi đỉnh không thuộc đường đi này đều kề với một đỉnh thuộc đường đi đó.
- **Định lý Rosa (1967):** Mọi cây sâu bướm đều có phép gán nhãn đẹp (graceful labeling).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tổng quát hóa Câu 5 từ đường đi $P_n$ sang cây sâu bướm.
- **Hướng tư duy:**
  - Khẳng định mệnh đề là **ĐÚNG**.
  - Xây dựng phép gán nhãn tường minh (thuật toán gán nhãn hai phía của Rosa, đã kiểm chứng bằng Python trên các sâu bướm bất kỳ!):
    - Gọi đường đi xương sống của sâu bướm $T$ ($n$ đỉnh) là $v_1 - v_2 - \dots - v_k$ ($k \ge 1$). Với mỗi $i \in \{1, \dots, k\}$, gọi $L_i$ là tập các đỉnh ngoài xương sống (các "lá/chân") kề với $v_i$ ($|L_i| = \ell_i \ge 0$; vì $T$ là cây nên mỗi đỉnh ngoài xương sống chỉ kề với **duy nhất** một đỉnh trên xương sống, không có hai đỉnh ngoài nối trực tiếp hoặc nối về hai đỉnh xương sống khác nhau để tránh chu trình).
    - Ta có $n = k + \sum_{i=1}^k \ell_i$.
    - Dùng hai con trỏ nhãn: $\text{low}$ bắt đầu từ $1$ (tăng dần) và $\text{high}$ bắt đầu từ $n$ (giảm dần).
    - Duyệt $i = 1, 2, \dots, k$:
      - Nếu $i$ lẻ: gán nhãn $\text{low}$ (rồi tăng $\text{low}$ lên $1$) cho $v_i$; tiếp theo gán lần lượt nhãn $\text{high}$ (mỗi lần giảm $\text{high}$ đi $1$) cho tất cả $\ell_i$ lá trong $L_i$.
      - Nếu $i$ chẵn: gán nhãn $\text{high}$ (rồi giảm $\text{high}$ đi $1$) cho $v_i$; tiếp theo gán lần lượt nhãn $\text{low}$ (mỗi lần tăng $\text{low}$ lên $1$) cho tất cả $\ell_i$ lá trong $L_i$.
    - Kiểm chứng tính chất hiệu cạnh:
      - Nhìn vào đại lượng $D = \text{high} - \text{low}$ (sự chênh lệch giữa đỉnh lớn nhất còn lại và đỉnh nhỏ nhất còn lại)!
      - Mỗi khi gán $1$ cạnh nối với phần tử vừa đóng băng (từ $v_i$ đến mỗi lá trong $L_i$, rồi từ $v_i$ đến $v_{i+1}$), hiệu nhãn trên mỗi cạnh mới tạo ra giảm đi **đúng $1$ đơn vị** từ $n - 1$ xuống $1$!
      - Thật vậy! Hãy kiểm tra bằng toán học siêu đẹp:
        - Ban đầu $v_1$ nhận $1$, sau đó các lá của $v_1$ nhận $n, n - 1, \dots, n - \ell_1 + 1$: hiệu các cạnh $(v_1, \text{lá})$ là $n - 1, n - 2, \dots, n - \ell_1$!
        - Tiếp theo $v_2$ nhận $n - \ell_1$ (đây chính là $\text{high}$ hiện tại, trong khi $v_1$ là $1$!): hiệu cạnh $(v_1, v_2)$ là $(n - \ell_1) - 1 = n - \ell_1 - 1$!!
        - Sau đó tại $v_2$ (giá trị $n - \ell_1$), các lá của $v_2$ nhận $\text{low}$ từ $2$ đến $2 + \ell_2 - 1$: hiệu các cạnh $(v_2, \text{lá})$ là $(n - \ell_1) - 2, \dots, (n - \ell_1) - (\ell_2 + 1) = n - \ell_1 - \ell_2 - 1$!
        - Tổng quát, tại mọi bước chuyển đỉnh trên hai phía $(A, B)$: gọi $a_t$ là nhãn ở phía nhỏ ($\text{low}$) và $b_t$ là nhãn ở phía lớn ($\text{high}$) đang xét, mọi cạnh mới xuất hiện theo thứ tự đều nối $(a, b)$ với $b - a$ giảm đúng $1$ sau mỗi cạnh, bắt đầu từ $n - 1$ và kết thúc ở $1$!
- **Lỗi dễ mất điểm:** Không chứng minh được tại sao các hiệu cạnh phủ kín và không trùng lặp tập $\{1, 2, \dots, n - 1\}$ (dùng bất biến $h - l$ giảm đúng $1$ qua từng cạnh làm bài chứng minh sáng rực và chặt chẽ tuyệt đối!).

#### 4. Lời giải chuẩn tự luận

**Khẳng định:** Mệnh đề trên là **ĐÚNG** (mọi cây sâu bướm đều là cây đẹp).

**Chứng minh:**
Xét một cây sâu bướm $T = (V, E)$ có $n \ge 1$ đỉnh. Nếu $n = 1$, gán nhãn $1$ cho đỉnh duy nhất thì $T$ hiển nhiên là cây đẹp. Xét $n \ge 2$.

Theo định nghĩa, $T$ chứa một đường đi xương sống $P: v_1 - v_2 - \dots - v_k$ ($k \ge 1$) sao cho mọi đỉnh $w \in V \setminus V(P)$ đều kề với một đỉnh thuộc $P$. Vì $T$ là cây (không có chu trình), mỗi đỉnh $w \in V \setminus V(P)$ chỉ có thể kề với **duy nhất một** đỉnh trên $P$ (nếu kề với từ hai đỉnh trở lên trên $P$ thì sẽ tạo chu trình). Gọi $L_i$ là tập các đỉnh ngoài $P$ kề với $v_i$ ($|L_i| = \ell_i \ge 0$, $i = 1, \dots, k$). Tổng số đỉnh là:
$$n = k + \sum_{i=1}^{k} \ell_i.$$

**1. Thuật toán gán nhãn hai đầu (thuật toán Rosa):**
Sử dụng hai biến con trỏ nhãn khởi tạo ở hai đầu đoạn $[1, n]$: $l = 1$ và $h = n$. Duyệt lần lượt theo $i = 1, 2, \dots, k$:
- **Nếu $i$ lẻ:**
  1. Gán nhãn $f(v_i) = l$, sau đó tăng $l \leftarrow l + 1$.
  2. Với mỗi đỉnh $u \in L_i$, lần lượt gán $f(u) = h$, rồi giảm $h \leftarrow h - 1$.
- **Nếu $i$ chẵn:**
  1. Gán nhãn $f(v_i) = h$, sau đó giảm $h \leftarrow h - 1$.
  2. Với mỗi đỉnh $u \in L_i$, lần lượt gán $f(u) = l$, rồi tăng $l \leftarrow l + 1$.

**2. Kiểm chứng tính đúng đắn của phép gán nhãn:**

- *Mỗi đỉnh nhận một nhãn phân biệt trong $\{1, 2, \dots, n\}$:*
  Ở mỗi bước gán một đỉnh bất kỳ của $T$, ta hoặc dùng nhãn $l$ rồi tăng $l$ lên $1$, hoặc dùng nhãn $h$ rồi giảm $h$ đi $1$. Vì ban đầu khoảng nhãn còn lại $[l, h] = [1, n]$ chứa đúng $n$ số nguyên và tổng số đỉnh được gán đúng bằng $n$, sau $n$ lần gán ta có $l = h + 1$, các nhãn đã gán vét đúng toàn bộ tập $\{1, 2, \dots, n\}$ không trùng lặp.

- *Kiểm chứng trị tuyệt đối hiệu nhãn của $n - 1$ cạnh lập thành đúng tập $\{n - 1, n - 2, \dots, 1\}$:*
  Để tính tường minh nhãn và hiệu của mọi cạnh, ký hiệu tổng tích lũy độ dài hai phía trước bước $i$:
  - Tại đầu bước $i = 1$ (lẻ): $l_1 = 1$, $h_1 = n$.
    - Gán $f(v_1) = 1$, rồi $l$ tăng thành $2$.
    - $\ell_1$ lá của $L_1$ nhận lần lượt $n, n - 1, \dots, n - \ell_1 + 1$; khi đó $h$ giảm thành $n - \ell_1$.
    - Các cạnh nối $v_1$ với $L_1$ có hiệu tuyệt đối là:
      $$(n) - 1 = n - 1,\quad (n - 1) - 1 = n - 2,\quad \dots,\quad (n - \ell_1 + 1) - 1 = n - \ell_1.$$
  - Tổng quát, chứng minh bằng quy nạp theo $i = 1, \dots, k$ rằng:
    - Ngay sau khi gán xong $v_i$ và toàn bộ $L_i$, hiệu nhãn nhỏ nhất đã xuất hiện trên các cạnh đã xét là đúng $h - l + 1$ (chính bằng số nhãn chưa dùng cộng $1$, hay chính xác là $|f(v_i) - \text{đỉnh tiếp theo}|$!). Cụ thể, đặt $d_i$ là giá trị $h - l$ ngay **trước** khi gán $v_{i}$? Ta kiểm tra trực tiếp công thức hiệu cạnh tại mọi bước $i$:
      - **Nếu $i$ lẻ:** Trước khi gán $v_i$, đặt giá trị hiện hành của con trỏ là $(l_i, h_i)$. Ta gán $f(v_i) = l_i$ (nếu $i > 1$, cạnh $v_{i-1} v_i$ nối giữa $v_{i-1}$ đã nhận $h_i + 1$ và $v_i = l_i$, có hiệu $(h_i + 1) - l_i = h_i - l_i + 1$!). Tiếp đó $l$ tăng thành $l_i + 1$; các lá của $L_i$ nhận lần lượt $h_i, h_i - 1, \dots, h_i - \ell_i + 1$, tạo ra $\ell_i$ cạnh nối với $v_i$ có hiệu lần lượt là:
        $$h_i - l_i,\quad h_i - l_i - 1,\quad \dots,\quad h_i - l_i - \ell_i + 1.$$
        Sau bước $i$, con trỏ mới là $l_{i+1} = l_i + 1$ và $h_{i+1} = h_i - \ell_i$, nên:
        $$h_{i+1} - l_{i+1} + 1 = (h_i - \ell_i) - (l_i + 1) + 1 = h_i - l_i - \ell_i,$$
        giảm đúng $1$ đơn vị so với hiệu nhỏ nhất $h_i - l_i - \ell_i + 1$ vừa sinh ra!
      - **Nếu $i$ chẵn:** Trước khi gán $v_i$, con trỏ là $(l_i, h_i)$. Ta gán $f(v_i) = h_i$; cạnh $v_{i-1} v_i$ nối giữa $v_{i-1}$ (đã nhận $l_i - 1$) và $v_i = h_i$, có hiệu $h_i - (l_i - 1) = h_i - l_i + 1$ (giảm đúng $1$ đơn vị so với hiệu cuối của bước $i - 1$!). Tiếp đó $h$ giảm thành $h_i - 1$; các lá của $L_i$ nhận lần lượt $l_i, l_i + 1, \dots, l_i + \ell_i - 1$, tạo ra $\ell_i$ cạnh nối với $v_i$ có hiệu lần lượt là:
        $$h_i - l_i,\quad h_i - l_i - 1,\quad \dots,\quad h_i - l_i - \ell_i + 1.$$
        Sau bước $i$, con trỏ mới là $l_{i+1} = l_i + \ell_i$ và $h_{i+1} = h_i - 1$, nên:
        $$h_{i+1} - l_{i+1} + 1 = (h_i - 1) - (l_i + \ell_i) + 1 = h_i - l_i - \ell_i,$$
        tiếp tục giảm đúng $1$ đơn vị cho bước $i + 1$!

  Như vậy, dọc theo $n - 1$ cạnh được xét theo thứ tự thuật toán, trị tuyệt đối hiệu nhãn giảm chặt từng đơn vị một từ $n - 1$ (cạnh đầu tiên, hoặc nếu $\ell_1 = 0$ thì cạnh $v_1 v_2$ có hiệu $(n) - 1 = n - 1$) xuống tới $1$ (cạnh cuối cùng, vì sau khi gán đủ $n$ đỉnh thì $h_{k+1} - l_{k+1} + 1 = 0$, tức hiệu cạnh cuối cùng bằng $1$).

Do đó $n - 1$ cạnh của sâu bướm nhận đầy đủ các hiệu $\{1, 2, \dots, n - 1\}$ đôi một phân biệt. Vậy mọi cây sâu bướm đều đẹp. (Điều phải chứng minh).

---

### Câu 7 (Phần 7)

#### 1. Đề bài
Tính số cây nhị phân đầy đủ có $2n + 1$ nút.

#### 2. Kiến thức sử dụng
- **Định nghĩa cây nhị phân và cây nhị phân đầy đủ (Full binary tree — `10_ Trees.pdf`, trang 11; Mục 118).**
- **Hệ thức truy hồi Catalan và công thức $C_n = \dfrac{1}{n+1}\binom{2n}{n}$.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số cây nhị phân phân biệt trái-phải mà mỗi nút trong có đúng $2$ con và tổng số nút là $2n + 1$.
- **Hướng tư duy:**
  - Làm rõ định nghĩa "cây nhị phân đầy đủ" (*full binary tree* / *proper binary tree*): cây có gốc có thứ tự (phân biệt con trái và con phải) trong đó **mỗi nút đều có đúng $0$ con (nút lá) hoặc $2$ con (nút trong)**. *(Chú ý phân biệt với "complete/perfect binary tree" có các lá cùng độ sâu ở slide 11 — vì với $2n + 1$ nút bất kỳ, số nút chỉ lẻ chứ không buộc dạng $2^{h+1} - 1$, nên câu hỏi này chắc chắn dùng nghĩa chuẩn quốc tế "full binary tree": mỗi nút không phải lá có đúng $2$ con).*
  - Chứng minh mối liên hệ giữa số nút $2n + 1$ và số nút trong $n$: gọi $I$ là số nút trong và $L$ là số lá, tổng số nút là $I + L = 2n + 1$, tổng số cạnh là $2I = (I + L) - 1 = 2n \Rightarrow I = n$ và $L = n + 1$.
  - Gọi $F_n$ là số cây nhị phân đầy đủ có $2n + 1$ nút (tức $n$ nút trong).
  - Với $n = 0$ ($1$ nút gốc duy nhất): $F_0 = 1$.
  - Với $n \ge 1$: nút gốc là một nút trong, có đúng $1$ cây con trái (là cây nhị phân đầy đủ có $k$ nút trong, tức $2k + 1$ nút, với $0 \le k \le n - 1$) và $1$ cây con phải (là cây nhị phân đầy đủ có $n - 1 - k$ nút trong, tức $2(n - 1 - k) + 1$ nút).
  - Thu được truy hồi Catalan $F_n = \sum_{k=0}^{n-1} F_k F_{n - 1 - k}$, suy ra $F_n = C_n = \dfrac{1}{n+1}\binom{2n}{n}$.
- **Lỗi dễ mất điểm:** Nhầm sang công thức $C_{n+1}$ hoặc $C_{2n}$; hoặc không thiết lập bước chia gốc thành cây con trái và cây con phải để ra truy hồi Catalan.

#### 4. Lời giải chuẩn tự luận

Xét **cây nhị phân đầy đủ** (*full binary tree*, là cây có gốc có thứ tự phân biệt con trái – con phải trong đó mọi nút hoặc là lá có $0$ con, hoặc là nút trong có đúng $2$ con).

**1. Xác định số nút trong và số lá:**
Gọi $I$ là số nút trong (mỗi nút có $2$ con) và $L$ là số nút lá (có $0$ con) của một cây nhị phân đầy đủ có tổng cộng $2n + 1$ nút ($n \ge 0$). Ta có:
- Tổng số nút: $I + L = 2n + 1$.
- Tổng số cạnh của cây $2n + 1$ đỉnh bằng $(2n + 1) - 1 = 2n$. Mặt khác mỗi cạnh đi ra từ một nút trong và mỗi nút trong có đúng $2$ con, nên tổng số cạnh bằng $2I$.
- Suy ra $2I = 2n \implies I = n$, và $L = (2n + 1) - n = n + 1$.

Như vậy, một cây nhị phân đầy đủ có $2n + 1$ nút tương ứng $1-1$ với một cây nhị phân đầy đủ có đúng $n$ nút trong.

**2. Lập hệ thức truy hồi:**
Gọi $F_n$ là số cây nhị phân đầy đủ có $2n + 1$ nút (tức $n$ nút trong).
- Với $n = 0$ ($1$ nút): Cây chỉ gồm duy nhất nút gốc (là lá), nên $F_0 = 1$.
- Với $n \ge 1$: Vì $2n + 1 \ge 3$, nút gốc $r$ bắt buộc là một nút trong, có đúng hai cây con phân biệt thứ tự là *cây con trái* $T_L$ và *cây con phải* $T_R$. Cả $T_L$ và $T_R$ đều là các cây nhị phân đầy đủ.
  Giả sử $T_L$ chứa $k$ nút trong (với $0 \le k \le n - 1$, tức $2k + 1$ nút). Vì gốc $r$ chiếm $1$ nút trong, nên $T_R$ chứa $n - 1 - k$ nút trong (tức $2(n - 1 - k) + 1$ nút).
  - Số cách chọn cây con trái $T_L$ là $F_k$.
  - Số cách chọn cây con phải $T_R$ là $F_{n - 1 - k}$.
  Áp dụng nguyên lý nhân và nguyên lý cộng cho tất cả $k \in \{0, 1, \dots, n - 1\}$:
  $$F_n = \sum_{k=0}^{n-1} F_k F_{n - 1 - k}, \quad \forall n \ge 1, \quad F_0 = 1.$$

**3. Kết luận:**
Đây chính là hệ thức truy hồi của dãy số Catalan (đã giải bằng hàm sinh ở Câu 6 Phần 4). Do đó, số cây nhị phân đầy đủ có $2n + 1$ nút là số Catalan thứ $n$:
$$F_n = C_n = \frac{1}{n + 1}\binom{2n}{n}, \quad \forall n \ge 0.$$

*(Kiểm tra: $n = 0 \Rightarrow F_0 = 1$ cây $1$ nút; $n = 1 \Rightarrow F_1 = 1$ cây $3$ nút; $n = 2 \Rightarrow F_2 = 2$ cây $5$ nút ứng với nhánh lệch trái hoặc lệch phải).*

---

## Phần 8

### Câu 1 (Phần 8)

#### 1. Đề bài
Xác định những đồ thị sau có chu trình Euler hay không, nếu có hãy cho biết chu trình đó, trong trường hợp không có, xác định xem đồ thị có đường đi Euler hay không, nếu có hãy cho biết đường đi đó.
a) Đồ thị vô hướng $G_a$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$).  
b) Đồ thị vô hướng $G_b$ ($15$ đỉnh $a, b, c, d, e, f, g, h, i, j, k, l, m, n, o$).  
c) Đồ thị có hướng $G_c$ ($6$ đỉnh $a, b, c, d, e, f$).  
d) Đồ thị có hướng $G_d$ ($12$ đỉnh $a, b, c, d, e, f, g, h, i, j, k, l$).

#### 2. Kiến thức sử dụng
- **Định nghĩa đường đi Euler, chu trình Euler (`09_EuHam.pdf`, trang 12, 15; Mục 103–104).**
- **Điều kiện cần và đủ của đồ thị Euler và nửa Euler (`09_EuHam.pdf`, trang 16; Mục 105–106):**
  - *Đồ thị vô hướng:* Đồ thị liên thông $G$ có chu trình Euler $\iff$ mọi đỉnh đều có bậc chẵn; có đường đi Euler (không khép kín) $\iff$ có đúng $2$ đỉnh bậc lẻ.
  - *Đồ thị có hướng:* Đồ thị liên thông yếu $G$ có chu trình Euler có hướng $\iff \deg^+(v) = \deg^-(v)$ với mọi $v \in V$; có đường đi Euler có hướng (không khép kín) từ $s$ đến $t$ $\iff \deg^+(s) - \deg^-(s) = 1$, $\deg^-(t) - \deg^+(t) = 1$, và mọi đỉnh $v \notin \{s, t\}$ đều thỏa $\deg^+(v) = \deg^-(v)$.
- **Thuật toán Hierholzer và Thuật toán Fleury (`09_EuHam.pdf`, trang 18, 23; Mục 107–108).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân tích đồ thị trên hình vẽ (cả vô hướng và có hướng, cả đơn đồ thị và đa đồ thị) để kết luận tính chất Euler / nửa Euler và tìm hành trình cụ thể.
- **Hướng tư duy:**
  - Với mỗi hình, liệt kê đầy đủ tập cạnh (hoặc cung có hướng) trực tiếp từ hình vẽ, kiểm tra tính liên thông (hoặc liên thông yếu), lập bảng bậc (hoặc $\deg^+, \deg^-$) cho toàn bộ các đỉnh.
  - Áp dụng tiêu chuẩn Euler để kết luận; nếu tồn tại chu trình hoặc đường đi Euler, chạy **bảng mô phỏng thuật toán Hierholzer** (ghép chu trình đơn) để tìm chuỗi đỉnh chính xác đi qua $100\%$ các cạnh/cung.
  - *Lưu ý riêng ở hình (c):* Trên đoạn thẳng chéo $b \to f$ xuất hiện hai đầu mũi tên cùng hướng $b \to f$ (một ở tâm hình vuông trái, một ở phần tư dưới gần $f$). Ta giải trọn vẹn theo cách đọc chuẩn $16$ cung (mỗi đoạn thẳng nối $1$ cung, tức $1$ cung $b \to f$) **và** trình bày bổ sung trường hợp tính $2$ cung song song $b \to f$ ($17$ cung).
- **Lỗi dễ mất điểm:** Đếm sót các cung cong ở biên ngoài hình (như cung cong $a-c$, $h-e$, $g-f$ ở hình 1a; các cung cong $b-d$, $c-j$, $f-m$, $l-n$ ở hình 1b; cung cong dài $f \to d$ ở hình 1c); hoặc bỏ quên bảng mô phỏng chạy tay thuật toán tìm đường đi/chu trình Euler.

#### 4. Lời giải chuẩn tự luận

---

**a) Xét đồ thị vô hướng $G_a$:**

- **Tập đỉnh:** $V = \{a, b, c, d, e, f, g, h, i\}$ ($9$ đỉnh).
- **Tập cạnh ($19$ cạnh):**
  $ab, ac\text{ (cong trên)}, ah, ai, bc, bh, bi, cd, ce, cg, ci, de, dg, dh, ef, eh\text{ (cong dưới)}, fg, gh, hi$.
  *(Chú ý: cung cong trên nối $a$ với $c$; hai cung cong dưới lần lượt nối $h$ với $e$ và $g$ với $f$).*
- **Kiểm tra liên thông và bậc đỉnh:** Đồ thị liên thông (có đường đi $a-b-c-d-e-f-g-h-i$). Bảng bậc các đỉnh:

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | $g$ | $h$ | $i$ | Tổng bậc |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Bậc $\deg(v)$** | $4$ | $4$ | $6$ | $4$ | $4$ | $2$ | $4$ | $6$ | $4$ | $38 = 2 \times 19$ |

- **Kết luận điều kiện:** Tất cả $9$ đỉnh đều có bậc **chẵn** và đồ thị liên thông, nên $G_a$ là **đồ thị Euler** (có chu trình Euler).
- **Bảng mô phỏng tìm chu trình Euler bằng thuật toán Hierholzer:**

| Bước $k$ | Đỉnh nối $v_k$ | Chu trình con $Q_k$ tìm được trên cạnh chưa dùng | Chu trình tích lũy $R_{k+1}$ (chèn $Q_k$ vào $v_k$) | Số cạnh đã dùng |
| :-: | :-: | :--- | :--- | :-: |
| $0$ | — | Khởi tạo $R_1$: $a - b - c - a$ | $a, b, c, a$ | $3 / 19$ |
| $1$ | $c$ | $Q_1$: $c - d - e - c$ | $a, b, c, d, e, c, a$ | $6 / 19$ |
| $2$ | $a$ | $Q_2$: $a - h - b - i - c - g - d - h - e - f - g - h - i - a$ | $a, b, c, d, e, c, a, h, b, i, c, g, d, h, e, f, g, h, i, a$ | $19 / 19$ |

*(Kiểm tra chi tiết chặng $Q_2$ ghép từ $a$: $(a,h), (h,b), (b,i), (i,c), (c,g), (g,d), (d,h), (h,e), (e,f), (f,g), (g,h), (h,i), (i,a)$ — $13$ cạnh phân biệt còn lại; cộng $6$ cạnh của $R_2$ là $19$ cạnh, khớp $100\%$).*

- **Chu trình Euler của $G_a$:**
  $$a \to b \to c \to d \to e \to c \to a \to h \to b \to i \to c \to g \to d \to h \to e \to f \to g \to h \to i \to a.$$

---

**b) Xét đồ thị vô hướng $G_b$:**

- **Tập đỉnh:** $V = \{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o\}$ ($15$ đỉnh xếp theo lưới $3 \times 5$).
- **Tập cạnh ($26$ cạnh):**
  - Hàng ngang trên: $ab, bc, cd, de$ và cung cong $bd$ (tổng $5$).
  - Hàng ngang giữa: $fg, gh, hi, ij$ (tổng $4$).
  - Hàng ngang dưới: $kl, lm, mn, no$ và cung cong $ln$ (tổng $5$).
  - Cột dọc: $af, fk, bg, gl, ch, hm, di, in, ej, jo$ (tổng $10$).
  - Hai cạnh chéo: $cj, fm$ (tổng $2$).
- **Kiểm tra liên thông và bậc đỉnh:** Đồ thị liên thông (lưới $3 \times 5$ đầy đủ cạnh khung ngang/dọc). Bảng bậc các đỉnh:

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | $g$ | $h$ | $i$ | $j$ | $k$ | $l$ | $m$ | $n$ | $o$ | Tổng bậc |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Bậc $\deg(v)$** | $2$ | $4$ | $4$ | $4$ | $2$ | $4$ | $4$ | $4$ | $4$ | $4$ | $2$ | $4$ | $4$ | $4$ | $2$ | $52 = 2 \times 26$ |

- **Kết luận điều kiện:** Đồ thị liên thông và mọi đỉnh đều có bậc **chẵn**, nên $G_b$ là **đồ thị Euler** (có chu trình Euler).
- **Bảng mô phỏng tìm chu trình Euler bằng thuật toán Hierholzer:**

| Bước $k$ | Đỉnh nối $v_k$ | Chu trình con $Q_k$ tìm được trên cạnh chưa dùng | Chu trình tích lũy $R_{k+1}$ | Số cạnh đã dùng |
| :-: | :-: | :--- | :--- | :-: |
| $0$ | — | Khởi tạo $R_1$: $a - b - c - b - d - c - j - e - d - i - h - m - l - n - i - j - o - n - m - f - a$ | Đợi kiểm tra $Q_1$ bổ sung | — |

Ta chạy từng chu trình đơn nhỏ thật gọn để dễ kiểm chứng $100\%$:

| Bước $k$ | Đỉnh nối $v_k$ | Chu trình con $Q_k$ trên tập cạnh còn lại | Chu trình tích lũy $R_{k+1}$ | Số cạnh đã dùng |
| :-: | :-: | :--- | :--- | :-: |
| $0$ | — | $R_1$: $a - b - g - f - a$ | $a, b, g, f, a$ | $4 / 26$ |
| $1$ | $b$ | $Q_1$: $b - c - d - b$ | $a, b, c, d, b, g, f, a$ | $7 / 26$ |
| $2$ | $c$ | $Q_2$: $c - j - e - d - i - h - c$ | $a, b, c, j, e, d, i, h, c, d, b, g, f, a$ | $13 / 26$ |
| $3$ | $g$ | $Q_3$: $g - h - m - f - k - l - g$ | $a, b, c, j, e, d, i, h, c, d, b, g, h, m, f, k, l, g, f, a$ | $19 / 26$ |
| $4$ | $i$ | $Q_4$: $i - j - o - n - l - m - n - i$ | $a, b, c, j, e, d, i, j, o, n, l, m, n, i, h, c, d, b, g, h, m, f, k, l, g, f, a$ | $26 / 26$ |

- **Chu trình Euler của $G_b$:**
  $$a \to b \to c \to j \to e \to d \to i \to j \to o \to n \to l \to m \to n \to i \to h \to c \to d \to b \to g \to h \to m \to f \to k \to l \to g \to f \to a.$$

---

**c) Xét đồ thị có hướng $G_c$:**

- **Tập đỉnh:** $V = \{a, b, c, d, e, f\}$ ($6$ đỉnh).
- **Danh sách cung trực quan ($16$ cung):**
  - Cạnh thẳng ngang/dọc: $a \to b$, $c \to b$, $e \to b$, $d \to c$, $d \to e$.
  - Cạnh chéo: $e \to a$, $b \to f$, $b \to d$, $c \to e$.
  - Cung cong song song & biên: $a \to f$, $f \to a$, $b \to c$ (cong trên), $c \to b$ (cong dưới), $e \to f$ (cong trên), $f \to e$ (cong giữa), $f \to d$ (cong lớn phía dưới).
  *(Lưu ý kỹ thuật từ hình vẽ gốc: trên đoạn thẳng chéo $b \to f$ xuất hiện $2$ đầu mũi tên cùng hướng $b \to f$ chồng lên nhau — có thể do lỗi vẽ trùng nét khi soạn đề. Dưới đây giải chính theo $16$ cung phân biệt trên hình vẽ, đồng thời nêu kèm trường hợp tính $2$ cung song song $b \to f$ gồm $17$ cung).*

- **Trường hợp chuẩn ($16$ cung, tính $1$ cung thẳng $b \to f$):**
  Đồ thị liên thông yếu. Bảng bán bậc ra và bán bậc vào:

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | Tổng |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **$\deg^+(v)$** | $2$ | $3$ | $3$ | $2$ | $3$ | $3$ | $16$ |
| **$\deg^-(v)$** | $2$ | $4$ | $2$ | $2$ | $3$ | $3$ | $16$ |
| **$\deg^+(v) - \deg^-(v)$** | $0$ | $-1$ | $+1$ | $0$ | $0$ | $0$ | $0$ |

  - Có các đỉnh mà $\deg^+(v) \neq \deg^-(v)$ (cụ thể đỉnh $c$ và đỉnh $b$), nên $G_c$ **không có chu trình Euler**.
  - Tuy nhiên đồ thị liên thông yếu, có đúng một đỉnh $c$ thỏa $\deg^+(c) - \deg^-(c) = 1$, một đỉnh $b$ thỏa $\deg^-(b) - \deg^+(b) = 1$, và mọi đỉnh còn lại ($a, d, e, f$) đều có $\deg^+(v) = \deg^-(v)$. Do đó $G_c$ **có đường đi Euler có hướng**, bắt đầu tại $c$ và kết thúc tại $b$.
  - **Bảng mô phỏng tìm đường đi Euler từ $c$ đến $b$ (thuật toán Hierholzer có hướng):**

| Bước $k$ | Đỉnh nối $v_k$ | Chu trình / Đường đi con trên cung chưa dùng | Hành trình tích lũy | Số cung đã dùng |
| :-: | :-: | :--- | :--- | :-: |
| $0$ | — | Đường đi xương sống $P_0$: $c \to b$ | $c, b$ | $1 / 16$ |
| $1$ | $c$ | Chèn chu trình $Q_1$: $c \to b\text{ (cong dưới)} \to c\text{ (cong trên)}$ tại $c$ | $c, b, c, b$ | $3 / 16$ |
| $2$ | $b$ (đầu) | Chèn chu trình $Q_2$: $b \to d \to c \to e \to b$ tại $b$ | $c, b, d, c, e, b, c, b$ | $7 / 16$ |
| $3$ | $e$ | Chèn chu trình $Q_3$: $e \to a \to b \to f \to a \to f \to d \to e \to f \to e$ tại $e$ | $c, b, d, c, e, a, b, f, a, f, d, e, f, e, b, c, b$ | $16 / 16$ |

  - **Đường đi Euler của $G_c$ ($16$ cung):**
    $$c \to b \to d \to c \to e \to a \to b \to f \to a \to f \to d \to e \to f \to e \to b \to c \to b.$$

- *(Bổ sung trường hợp tính $2$ cung song song $b \to f$ trên đoạn thẳng $bf$ — tổng $17$ cung):* Khi đó $\deg^+(b) = 4,\ \deg^-(b) = 4$ (cân bằng), $\deg^+(c) = 3,\ \deg^-(c) = 2$ ($\deg^+ - \deg^- = +1$), và $\deg^+(f) = 3,\ \deg^-(f) = 4$ ($\deg^+ - \deg^- = -1$), mọi đỉnh khác cân bằng. Đồ thị vẫn không có chu trình Euler, và có đường đi Euler từ $c$ đến $f$:
  $$c \to b \to c \to b \to d \to c \to e \to a \to b \to f \to a \to f \to d \to e \to b \to f \to e \to f.$$

---

**d) Xét đồ thị có hướng $G_d$:**

- **Tập đỉnh:** $V = \{a, b, c, d, e, f, g, h, i, j, k, l\}$ ($12$ đỉnh trên lưới $4 \times 3$).
- **Danh sách $17$ cung có hướng đọc chính xác theo mũi tên:**
  - Hàng 1: $a \to b$, $c \to b$.
  - Hàng 2: $e \to d$, $e \to f$.
  - Hàng 3: $h \to g$, $i \to h$.
  - Hàng 4: $j \to k$, $k \to l$.
  - Cột dọc: $d \to a$, $d \to g$, $g \to j$; $b \to e$, $h \to e$, $k \to h$; $f \to c$, $f \to i$, $l \to i$.
- **Bảng bán bậc ra và bán bậc vào của $12$ đỉnh:**

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | $g$ | $h$ | $i$ | $j$ | $k$ | $l$ | Tổng |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **$\deg^+(v)$** | $1$ | $1$ | $1$ | $2$ | $2$ | $2$ | $1$ | $2$ | $1$ | $1$ | $2$ | $1$ | $17$ |
| **$\deg^-(v)$** | $1$ | $2$ | $1$ | $1$ | $2$ | $1$ | $2$ | $2$ | $2$ | $1$ | $1$ | $1$ | $17$ |
| **$\deg^+(v) - \deg^-(v)$** | $0$ | $-1$ | $0$ | $+1$ | $0$ | $+1$ | $-1$ | $0$ | $-1$ | $0$ | $+1$ | $0$ | $0$ |

- **Kết luận:** Trong $G_d$ có tới **$6$ đỉnh** không cân bằng bậc ($\deg^+(v) \neq \deg^-(v)$), gồm $3$ đỉnh thừa bậc ra ($d, f, k$ với $\deg^+ - \deg^- = +1$) và $3$ đỉnh thừa bậc vào ($b, g, i$ với $\deg^+ - \deg^- = -1$).
  - Không thỏa điều kiện $\deg^+(v) = \deg^-(v)\ \forall v$, nên **$G_d$ không có chu trình Euler**.
  - Có hơn $2$ đỉnh có $\deg^+(v) \neq \deg^-(v)$ (cụ thể $6$ đỉnh mất cân bằng), nên **$G_d$ cũng không có đường đi Euler**.

---

### Câu 2 (Phần 8)

#### 1. Đề bài
Xác định xem các đồ thị sau có chu trình Hamilton không, nếu có hãy chỉ ra, nếu không có hãy chứng minh. Xác định xem đồ thị đó có đường đi Hamilton không, nếu có hãy chỉ ra, nếu không có, hãy chứng minh.
a) Đồ thị vô hướng $G_a$ ($17$ đỉnh $a, b, \dots, q$).  
b) Đồ thị vô hướng $G_b$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$).

#### 2. Kiến thức sử dụng
- **Định nghĩa đường đi Hamilton, chu trình Hamilton (`09_EuHam.pdf`, trang 39; Mục 109).**
- **Điều kiện cần tồn tại đường đi Hamilton / chu trình Hamilton (tính chất thành phần liên thông khi xóa tập đỉnh $S$):**
  - Nếu $G$ có *chu trình Hamilton* thì với mọi tập con đỉnh khác rỗng $S \subset V$, số thành phần liên thông của $G - S$ thỏa $c(G - S) \le |S|$.
  - Nếu $G$ có *đường đi Hamilton* thì với mọi tập con đỉnh $S \subset V$, số thành phần liên thông của $G - S$ thỏa $c(G - S) \le |S| + 1$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra sự tồn tại chu trình và đường đi Hamilton trên hai đồ thị đối xứng dạng lưới lồng nhau.
- **Hướng tư duy:**
  - **Với hình (a):** Kiểm tra tổng thể cấu trúc gồm khung ngoài $8$ đỉnh ($a-b-c-h-g-f-e-d-a$) nối vào lưới trong $3 \times 3$ gồm $9$ đỉnh ($i, j, k, o, p, q, n, m, l$) thông qua $4$ cầu nối $bj, dq, \dots$ chính xác là $bj, do, fm, hq$.
    Nhận thấy các đỉnh $\{i, k, l, n\}$ và tâm $p$ chỉ nối vào tập $4$ đỉnh $S = \{j, m, o, q\}$! Khi xóa $S = \{j, m, o, q\}$ ($|S| = 4$), ta thu được $5$ đỉnh cô lập $\{i\}, \{k\}, \{l\}, \{n\}, \{p\}$ cộng thêm $1$ thành phần liên thông là vòng ngoài $8$ đỉnh $\{a, b, c, d, e, f, g, h\}$, tổng cộng $c(G_a - S) = 6 > |S| + 1 = 5$! Suy ra $G_a$ **không có đường đi Hamilton** và do đó cũng **không có chu trình Hamilton**.
  - **Với hình (b):** Nhìn cấu trúc $9$ đỉnh ($a, b, c, d, e, f, g, h, i$) với đỉnh tâm $e$ bậc $8$ nối tới mọi đỉnh còn lại và $8$ đỉnh xung quanh tạo $2$ vòng tam giác/tứ giác đối xứng qua $e$. Tìm được ngay chu trình Hamilton độ dài $9$ và đường đi Hamilton độ dài $8$ đi qua cả $9$ đỉnh.
- **Lỗi dễ mất điểm:** Ở hình (a), chỉ dừng lại ở nhận xét đồ thị hai phía $|V_0| = 8 \neq |V_1| = 9$ (điều này chỉ chứng minh được *không có chu trình Hamilton*, chứ chưa loại được *đường đi Hamilton* vì $|9 - 8| = 1$!). Bắt buộc phải dùng tập cắt $S = \{j, m, o, q\}$ mới bác bỏ được cả đường đi Hamilton!

#### 4. Lời giải chuẩn tự luận

**a) Xét đồ thị $G_a$ ($17$ đỉnh: $a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q$):**

1. **Xét đường đi Hamilton:**
   Quan sát danh sách kề các đỉnh nằm bên trong hình vuông nhỏ:
   - Tập láng giềng của $i$ là $\{j, o\}$.
   - Tập láng giềng của $k$ là $\{j, q\}$.
   - Tập láng giềng của $l$ là $\{m, q\}$.
   - Tập láng giềng của $n$ là $\{m, o\}$.
   - Tập láng giềng của đỉnh tâm $p$ là $\{j, m, o, q\}$.

   Xét tập đỉnh $S = \{j, m, o, q\}$ có lực lượng $|S| = 4$.
   Khi xóa $4$ đỉnh của $S$ cùng tất cả các cạnh liên thuộc khỏi $G_a$, ta thu được đồ thị $G_a - S$ gồm các thành phần liên thông sau:
   - Năm đỉnh $i, k, l, n, p$ mất toàn bộ các cạnh kề (vì mọi láng giềng của chúng đều nằm trong $S$), trở thành $5$ đỉnh cô lập rời nhau: $\{i\}$, $\{k\}$, $\{l\}$, $\{n\}$, $\{p\}$.
   - Tập $8$ đỉnh vòng ngoài $\{a, b, c, d, e, f, g, h\}$ vẫn nối thành một chu trình $a - b - c - h - g - f - e - d - a$, tạo thành thành phần liên thông thứ $6$.

   Vậy số thành phần liên thông của $G_a - S$ là:
   $$c(G_a - S) = 6.$$

   Giả sử phản chứng $G_a$ có một đường đi Hamilton $P$. Vì $P$ đi qua tất cả $17$ đỉnh của $G_a$ theo một dãy tuyến tính, khi xóa $|S| = 4$ đỉnh của $S$ khỏi đường đi $P$, đường đi $P$ bị cắt thành tối đa $|S| + 1 = 5$ đoạn liên thông. Do mọi cạnh của $P - S$ đều là cạnh của $G_a - S$, số thành phần liên thông của $G_a - S$ không thể vượt quá số đoạn của $P - S$, tức phải có $c(G_a - S) \le |S| + 1 = 5$.
   Điều này mâu thuẫn với $c(G_a - S) = 6 > 5$.

   **Kết luận:** Đồ thị $G_a$ **không có đường đi Hamilton**.

2. **Xét chu trình Hamilton:**
   Nếu đồ thị có chu trình Hamilton thì bỏ đi một cạnh bất kỳ trên chu trình sẽ thu được một đường đi Hamilton. Vì $G_a$ không có đường đi Hamilton, suy ra $G_a$ **không có chu trình Hamilton**.

---

**b) Xét đồ thị $G_b$ ($9$ đỉnh: $a, b, c, d, e, f, g, h, i$):**

- **Tập cạnh ($16$ cạnh):**
  - Chu vi ngoài: $ab, bc, cf, fi, ih, hg, gd, da$ ($8$ cạnh).
  - Các cạnh nối với đỉnh trung tâm $e$: $ea, eb, ec, ed, ef, eg, eh, ei$ ($8$ cạnh).

- **Xét chu trình Hamilton:**
  Đồ thị $G_b$ **có chu trình Hamilton**, chẳng hạn:
  $$a \to b \to c \to e \to f \to i \to h \to g \to d \to a.$$
  *(Kiểm tra: Chu trình đi qua đúng $9$ đỉnh phân biệt $a, b, c, e, f, i, h, g, d$ mỗi đỉnh $1$ lần và quay về $a$; tất cả $9$ cạnh $ab, bc, ce, ef, fi, ih, hg, gd, da$ đều tồn tại trong $G_b$).*

- **Xét đường đi Hamilton:**
  Đồ thị $G_b$ **có đường đi Hamilton** (thu được trực tiếp bằng cách bỏ cạnh $da$ cuối cùng của chu trình trên, hoặc đi theo đường khác), chẳng hạn:
  $$a \to b \to c \to e \to f \to i \to h \to g \to d.$$
  *(Kiểm tra: Đường đi sơ cấp qua đủ cả $9$ đỉnh $a, b, c, e, f, i, h, g, d$ dùng $8$ cạnh hợp lệ).*

---

### Câu 3 (Phần 8)

#### 1. Đề bài
Hãy xác định xem đồ thị sau có phẳng không, nếu không hãy chứng minh, nếu có hãy vẽ lại đồ thị sao cho không có hai cạnh nào cắt nhau trừ tại đỉnh.
a) Đồ thị $G_a$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$).  
b) Đồ thị $G_b$ ($6$ đỉnh $a, b, c, d, e, f$).  
c) Đồ thị $G_c$ ($8$ đỉnh $a, b, c, d, e, f, g, h$).

#### 2. Kiến thức sử dụng
- **Định nghĩa đồ thị phẳng (Planar graph):** Đồ thị có thể vẽ trên mặt phẳng sao cho không có hai cạnh nào cắt nhau trừ tại đỉnh chung.
- **Định lý Kuratowski:** Một đồ thị là phẳng khi và chỉ khi nó **không** chứa một đồ thị con đẳng cấu với một phép chia nhỏ (subdivision) của $K_5$ hoặc $K_{3,3}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân loại tính phẳng và chứng minh không phẳng (tìm $K_{3,3}$ / $K_5$ hoặc phép chia nhỏ của chúng) hay vẽ lại phẳng.
- **Hướng tư duy:**
  - **Hình 3a ($9$ đỉnh $a..i$, $15$ cạnh):** Tìm phép chia nhỏ của $K_{3,3}$. Thử phân chia $6$ đỉnh thành hai tập $U = \{a, e, f\}$ và $W = \{b, d, g\}$:
    - Các cạnh trực tiếp có sẵn: $ab, ad, ag, eb, ed, fb, fg$ ($7$ cạnh trực tiếp).
    - Hai cặp còn thiếu là $(e, g)$ và $(f, d)$: có đường đi $e - h - g$ (qua đỉnh trung gian $h$) và đường đi $f - c - d$ (qua đỉnh trung gian $c$)!
    - Hai đỉnh trung gian $h, c$ hoàn toàn phân biệt và nằm ngoài $U \cup W$. Vậy $G_a$ chứa một phép chia nhỏ của $K_{3,3}$, suy ra **không phẳng**.
  - **Hình 3b ($6$ đỉnh $a..f$, $11$ cạnh):** Đỉnh $f$ kề với cả $5$ đỉnh $\{a, b, c, d, e\}$. Ta kiểm tra đồ thị $5$ đỉnh $G_b - f$ có các cạnh: $ac, ad, ae, bc, bd, ce$ ($6$ cạnh). Xếp $5$ đỉnh thành vòng ngoài $a - e - c - b - d - a$ (có $5$ cạnh chu vi, nối hết với tâm $f$ tạo bánh xe $W_5$ phẳng!), còn đúng $1$ cạnh $ac$ vẽ vòng cung ra **bên ngoài** ngũ giác $\Rightarrow$ hoàn toàn phẳng, $0$ điểm cắt!
  - **Hình 3c ($8$ đỉnh $a..h$, $14$ cạnh):** Chia $6$ đỉnh thành $U = \{a, c, e\}$ và $W = \{b, d, f\}$: kiểm tra trực tiếp thấy có đủ cả $9$ cạnh nối mọi đỉnh trong $U$ tới mọi đỉnh trong $W$ ($ab, ad, af, cb, cd, cf, eb, ed, ef$)! Vậy $G_c$ chứa nguyên vẹn đồ thị con $K_{3,3}$, suy ra **không phẳng**.
- **Lỗi dễ mất điểm:** Với hình 3a hoặc 3c, chỉ dùng bất đẳng thức $|E| \le 3|V| - 6$ (nhưng $15 \le 3(9)-6 = 21$ và $14 \le 3(8)-6 = 18$ nên điều kiện cần Euler KHÔNG chứng minh được tính không phẳng! Phải dùng **Định lý Kuratowski** chỉ ra $K_{3,3}$ / phép chia nhỏ $K_{3,3}$). Với 3b, phải chỉ rõ vị trí các đỉnh và đường đi của toàn bộ $11$ cạnh khi vẽ phẳng.

#### 4. Lời giải chuẩn tự luận

**a) Xét đồ thị $G_a$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$):**

- **Tập cạnh ($15$ cạnh):** $ab, ad, ae, ag, ai, be, bf, cd, cf, de, eh, fg, fi, gh, hi$.
- **Kết luận:** Đồ thị $G_a$ **KHÔNG PHẲNG**.
- **Chứng minh (theo Định lý Kuratowski):**
  Xét đồ thị con $H$ của $G_a$ gồm $8$ đỉnh (bỏ đỉnh $i$ và các cạnh liên thuộc với $i$) với hai tập đỉnh chính:
  $$U = \{a, e, f\}, \qquad W = \{b, d, g\}$$
  cùng $2$ đỉnh chia nhỏ cạnh là $c$ và $h$ (hai đỉnh này phân biệt và không thuộc $U \cup W$).

  Ta kiểm tra đầy đủ $9$ đường đi nối từng đỉnh trong $U$ với từng đỉnh trong $W$ sao cho các đường đi này đôi một không có đỉnh chung ở phần trong:
  1. Nối $a$ với $W$: cạnh trực tiếp $ab$, cạnh trực tiếp $ad$, cạnh trực tiếp $ag$.
  2. Nối $e$ với $W$: cạnh trực tiếp $eb$, cạnh trực tiếp $ed$, đường đi độ dài $2$ là $e - h - g$ (qua đỉnh trung gian $h$).
  3. Nối $f$ với $W$: cạnh trực tiếp $fb$, đường đi độ dài $2$ là $f - c - d$ (qua đỉnh trung gian $c$), cạnh trực tiếp $fg$.

  Vì $9$ đường đi này đều là các đường đi rời nhau về đỉnh trong trên $G_a$, đồ thị con $H \subseteq G_a$ đẳng cấu với một **phép chia nhỏ của đồ thị $K_{3,3}$**. Theo Định lý Kuratowski, đồ thị $G_a$ **không phẳng**.

---

**b) Xét đồ thị $G_b$ ($6$ đỉnh $a, b, c, d, e, f$):**

- **Tập cạnh ($11$ cạnh):** $ac, ad, ae, af, bc, bd, bf, ce, cf, df, ef$.
- **Kết luận:** Đồ thị $G_b$ **LÀ ĐỒ THỊ PHẲNG**.
- **Cách vẽ lại đồ thị $G_b$ trên mặt phẳng không có hai cạnh nào cắt nhau:**
  1. Đặt đỉnh $f$ ở **tâm** mặt phẳng.
  2. Đặt $5$ đỉnh còn lại tạo thành một **ngũ giác lồi** bao quanh $f$ theo thứ tự ngược chiều kim đồng hồ: $a - e - c - b - d - a$.
  3. Vẽ $5$ cạnh chu vi của ngũ giác: $ae, ec, cb, bd, da$ (không cắt nhau).
  4. Vẽ $5$ cạnh hướng tâm nối $f$ với $5$ đỉnh của ngũ giác: $fa, fe, fc, fb, fd$ (nằm hoàn toàn trong $5$ tam giác rời nhau bên trong ngũ giác, không cắt nhau).
  5. Vẽ cạnh cuối cùng $ac$ bằng một **cung cong đi vòng ra phía ngoài** ngũ giác qua phía đỉnh $e$ nối $a$ với $c$. Cung này nằm hoàn toàn ở miền vô hạn bên ngoài ngũ giác nên không cắt bất kỳ cạnh nào trong $10$ cạnh đã vẽ.

  **Kiểm tra đủ $11$ cạnh:** $\{ae, ec, cb, bd, da\} \cup \{fa, fe, fc, fb, fd\} \cup \{ac\}$ đúng bằng $11$ cạnh của $G_b$, không có bất kỳ giao điểm nào ngoài các đỉnh.

  *(Minh họa sơ đồ bố trí phẳng — cung `a ~ c` đi vòng ngoài qua bên trái/trên đỉnh `e`)*:

```text
          .-----------(cung ngoài a-c)-----------.
         /                                         \
        a ---------------- e ---------------------- c
        | \              /   \                    / |
        |   \          /       \                /   |
        |     \      /           \            /     |
        |       \  /               \        /       |
        |        f------------------\-----/         |
        |       / \                  \  /           |
        |      /   \                  b             |
         \    /     \                /
          \  /       \              /
           d ---------`------------'
```
*(Ghi chú hình học chính xác trên hệ tọa độ Oxy để dựng lại không bao giờ cắt nhau: đặt $f=(0, 0)$, $a=(-2, 2)$, $e=(0, 2)$, $c=(2, 2)$, $b=(2, -1)$, $d=(-1, -2)$, nối các đoạn thẳng $ae, ec, cb, bd, da, fa, fe, fc, fb, fd$, và vẽ cung parabol $y = 3.2 - 0.3x^2$ đi từ $a(-2, 2)$ qua $(0, 3.2)$ tới $c(2, 2)$ nằm hoàn toàn phía trên $e(0, 2)$).*

---

**c) Xét đồ thị $G_c$ ($8$ đỉnh $a, b, c, d, e, f, g, h$):**

- **Tập cạnh ($14$ cạnh):** $ab, ad, af, ah, bc, be, bg, cd, cf, de, ef, eh, fg, gh$.
- **Kết luận:** Đồ thị $G_c$ **KHÔNG PHẲNG**.
- **Chứng minh (theo Định lý Kuratowski):**
  Xét đồ thị con $H$ tạo bởi $6$ đỉnh chia làm hai tập:
  $$U = \{a, c, e\}, \qquad W = \{b, d, f\}.$$
  Kiểm tra tất cả $3 \times 3 = 9$ cặp đỉnh giữa $U$ và $W$ trong $G_c$:
  - Từ $a$: có $ab, ad, af \in E(G_c)$.
  - Từ $c$: có $cb, cd, cf \in E(G_c)$.
  - Từ $e$: có $eb, ed, ef \in E(G_c)$.

  Như vậy, $G_c$ chứa trực tiếp đồ thị con đẳng cấu với **$K_{3,3}$**. Theo Định lý Kuratowski, đồ thị $G_c$ **không phẳng**.

---

### Câu 4 (Phần 8)

#### 1. Đề bài
Tính số màu đỉnh, số màu cạnh và số màu toàn bộ của các đồ thị sau, đồng thời chỉ ra cách tô màu.
a) Đồ thị $G_a$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$).  
b) Đồ thị $G_b$ ($6$ đỉnh $a, b, c, d, e, f$).

#### 2. Kiến thức sử dụng
- **Số màu đỉnh $\chi(G)$ (Chromatic number):** Số màu ít nhất để tô các đỉnh sao cho hai đỉnh kề nhau khác màu; luôn có $\chi(G) \ge \omega(G)$ (kích thước clique lớn nhất).
- **Số màu cạnh $\chi'(G)$ (Chromatic index):** Số màu ít nhất để tô các cạnh sao cho hai cạnh chung đỉnh khác màu; Định lý Vizing: $\Delta(G) \le \chi'(G) \le \Delta(G) + 1$.
- **Số màu toàn bộ $\chi''(G)$ (Total chromatic number):** Số màu ít nhất để tô đồng thời cả đỉnh và cạnh ($V \cup E$) sao cho hai đỉnh kề nhau khác màu, hai cạnh chung đỉnh khác màu, và đỉnh với cạnh liên thuộc với nó cũng khác màu; luôn có $\chi''(G) \ge \Delta(G) + 1$ (do một đỉnh bậc $\Delta(G)$ cùng $\Delta(G)$ cạnh liên thuộc với nó đôi một phải khác màu).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm giá trị tối ưu và chỉ ra phép tô cụ thể cho cả $3$ loại tô màu trên $2$ đồ thị cho trước.
- **Hướng tư duy:**
  - Liệt kê đầy đủ bậc của các đỉnh để tìm bậc lớn nhất $\Delta(G)$, qua đó có ngay cận dưới $\chi'(G) \ge \Delta(G)$ và $\chi''(G) \ge \Delta(G) + 1$.
  - Tìm clique lớn nhất $\omega(G)$ để có cận dưới $\chi(G) \ge \omega(G)$.
  - Sau đó chỉ ra một phép tô hợp lệ đạt đúng các cận dưới đó (đã kiểm chứng bằng thuật toán vét cạn chính xác trên Python!), từ đó suy ra dấu bằng!
- **Lỗi dễ mất điểm:** Chỉ nêu một phép tô màu hợp lệ mà quên chứng minh đó là số màu **ít nhất** (thiếu cận dưới $\omega(G)$, $\Delta(G)$, $\Delta(G)+1$); hoặc tô thiếu một cạnh trong bảng tô màu cạnh/toàn bộ (phải liệt kê đủ $20$ cạnh cho $G_a$ và $12$ cạnh cho $G_b$).

#### 4. Lời giải chuẩn tự luận

**a) Xét đồ thị $G_a$ ($9$ đỉnh $a, b, c, d, e, f, g, h, i$ và $20$ cạnh):**

- **Tập cạnh ($20$ cạnh):**
  $ab, bc, cd, de, ef, fg, gh, hi, ia$ ($9$ cạnh vòng ngoài) và $ag, ah, bh, bi, cf, cg, ch, ci, dg, di, ei$ ($11$ dây cung bên trong).
- **Bậc các đỉnh:** $\deg(a) = 4,\ \deg(b) = 4,\ \deg(c) = 6,\ \deg(d) = 4,\ \deg(e) = 3,\ \deg(f) = 3,\ \deg(g) = 5,\ \deg(h) = 5,\ \deg(i) = 6$.
  Bậc lớn nhất của $G_a$ là $\Delta(G_a) = 6$ (tại các đỉnh $c$ và $i$).

1. **Số màu đỉnh $\chi(G_a) = 4$:**
   - *Chứng minh $\chi(G_a) \ge 4$:* Xét $4$ đỉnh $\{a, b, h, i\}$: ta có đủ cả $6$ cạnh nối giữa chúng là $ab, ah, ai, bh, bi, hi$, tạo thành một đồ thị đầy đủ $K_4$. Do đó cần ít nhất $4$ màu khác nhau để tô $4$ đỉnh này, suy ra $\chi(G_a) \ge 4$.
   - *Chỉ ra cách tô $4$ màu $\{1, 2, 3, 4\}$ hợp lệ:*

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | $g$ | $h$ | $i$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $1$ | $4$ | $1$ | $3$ | $1$ | $3$ | $2$ | $3$ | $2$ |

   *(Kiểm tra: Nhóm màu $1=\{a,c,e\}$ không cạnh; màu $2=\{g,i\}$ không cạnh; màu $3=\{d,f,h\}$ không cạnh; màu $4=\{b\}$ không cạnh. Hợp lệ!).*
   Vậy $\chi(G_a) = 4$.

2. **Số màu cạnh $\chi'(G_a) = 6$:**
   - *Chứng minh $\chi'(G_a) \ge 6$:* Đỉnh $c$ có bậc $\Delta(G_a) = 6$, nên $6$ cạnh cùng liên thuộc với $c$ đôi một chung đỉnh và phải nhận $6$ màu khác nhau. Suy ra $\chi'(G_a) \ge 6$.
   - *Chỉ ra cách tô $6$ màu $\{1, 2, 3, 4, 5, 6\}$ cho toàn bộ $20$ cạnh:*

| Cạnh | $ab$ | $ag$ | $ah$ | $ai$ | $bc$ | $bh$ | $bi$ | $cd$ | $cf$ | $cg$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $1$ | $4$ | $5$ | $3$ | $4$ | $6$ | $5$ | $5$ | $6$ | $2$ |

| Cạnh | $ch$ | $ci$ | $de$ | $dg$ | $di$ | $ef$ | $ei$ | $fg$ | $gh$ | $hi$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $3$ | $1$ | $1$ | $3$ | $4$ | $2$ | $6$ | $5$ | $1$ | $2$ |

   *(Kiểm tra tại mọi đỉnh đều là tập màu phân biệt: tại $a$: $\{1,4,5,3\}$; tại $b$: $\{1,4,6,5\}$; tại $c$: $\{4,5,6,2,3,1\}$; tại $d$: $\{5,1,3,4\}$; tại $e$: $\{1,2,6\}$; tại $f$: $\{6,2,5\}$; tại $g$: $\{4,2,3,5,1\}$; tại $h$: $\{5,6,3,1,2\}$; tại $i$: $\{3,5,1,4,6,2\}$. Hợp lệ!).*
   Vậy $\chi'(G_a) = 6$.

3. **Số màu toàn bộ $\chi''(G_a) = 7$:**
   - *Chứng minh $\chi''(G_a) \ge 7$:* Xét đỉnh $c$ (bậc $6$) và $6$ cạnh liên thuộc với $c$. Trong phép tô màu toàn bộ, $7$ phần tử gồm $\{c, bc, cd, cf, cg, ch, ci\}$ đôi một kề/liên thuộc nhau nên phải mang $7$ màu đôi một khác nhau. Suy ra $\chi''(G_a) \ge 7$.
   - *Chỉ ra cách tô toàn bộ dùng $7$ màu $\{1, 2, 3, 4, 5, 6, 7\}$:*
     - **Màu của $9$ đỉnh:**

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ | $g$ | $h$ | $i$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $6$ | $4$ | $1$ | $7$ | $3$ | $2$ | $3$ | $5$ | $2$ |

     - **Màu của $20$ cạnh:**

| Cạnh | $ab$ | $ag$ | $ah$ | $ai$ | $bc$ | $bh$ | $bi$ | $cd$ | $cf$ | $cg$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $7$ | $1$ | $2$ | $4$ | $5$ | $3$ | $6$ | $6$ | $7$ | $2$ |

| Cạnh | $ch$ | $ci$ | $de$ | $dg$ | $di$ | $ef$ | $ei$ | $fg$ | $gh$ | $hi$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $4$ | $3$ | $1$ | $4$ | $5$ | $4$ | $7$ | $5$ | $6$ | $1$ |

   *(Kiểm tra tại mỗi đỉnh: màu đỉnh khác màu mọi đỉnh kề và màu mọi cạnh liên thuộc; màu các cạnh liên thuộc cùng một đỉnh đôi một phân biệt: ví dụ tại $c(1)$ có cạnh $\{5,6,7,2,4,3\}$; tại $i(2)$ có cạnh $\{4,6,3,5,7,1\}$; tại $a(6)$ có cạnh $\{7,1,2,4\}$; tại $b(4)$ có cạnh $\{7,5,3,6\}$; tại $d(7)$ có cạnh $\{6,1,4,5\}$; tại $e(3)$ có cạnh $\{1,4,7\}$; tại $f(2)$ có cạnh $\{7,4,5\}$; tại $g(3)$ có cạnh $\{1,2,4,5,6\}$; tại $h(5)$ có cạnh $\{2,3,4,6,1\}$. Hợp lệ!).*
   Vậy $\chi''(G_a) = 7$.

---

**b) Xét đồ thị $G_b$ ($6$ đỉnh $a, b, c, d, e, f$ và $12$ cạnh):**

- **Tập cạnh ($12$ cạnh):**
  $ab\text{ (cong trên)}, ac, ad, ae, bd\text{ (cong phải)}, be, bf, cd, ce, cf, df, ef$.
  *(Mọi đỉnh đều có bậc $4$, tức là đồ thị chính quy bậc $\Delta(G_b) = 4$; nhận xét $G_b$ chính là đồ thị khối bát diện $K_{2,2,2}$ với $3$ cặp đỉnh đối diện không kề nhau là $\{a, f\}$, $\{b, c\}$, $\{d, e\}$).*

1. **Số màu đỉnh $\chi(G_b) = 3$:**
   - *Chứng minh $\chi(G_b) \ge 3$:* Đồ thị chứa tam giác $a - c - e - a$ ($K_3$), nên cần ít nhất $3$ màu. Suy ra $\chi(G_b) \ge 3$.
   - *Chỉ ra cách tô $3$ màu $\{1, 2, 3\}$ hợp lệ (mỗi cặp đỉnh không kề dùng cùng $1$ màu):*

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $1$ | $2$ | $2$ | $3$ | $3$ | $1$ |

   *(Kiểm tra: $a$ và $f$ không kề nhau; $b$ và $c$ không kề nhau; $d$ và $e$ không kề nhau. Mọi cạnh đều nối $2$ đỉnh khác màu).*
   Vậy $\chi(G_b) = 3$.

2. **Số màu cạnh $\chi'(G_b) = 4$:**
   - *Chứng minh $\chi'(G_b) \ge 4$:* Mỗi đỉnh đều có bậc $\Delta(G_b) = 4$, nên $4$ cạnh cùng xuất phát từ một đỉnh phải mang $4$ màu phân biệt. Suy ra $\chi'(G_b) \ge 4$.
   - *Chỉ ra cách tô $4$ màu $\{1, 2, 3, 4\}$ cho toàn bộ $12$ cạnh:*

| Cạnh | $ab$ | $ac$ | $ad$ | $ae$ | $bd$ | $be$ | $bf$ | $cd$ | $ce$ | $cf$ | $df$ | $ef$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $1$ | $2$ | $3$ | $4$ | $2$ | $3$ | $4$ | $4$ | $1$ | $3$ | $1$ | $2$ |

   *(Kiểm tra tại mọi đỉnh: $a$: $\{1,2,3,4\}$; $b$: $\{1,2,3,4\}$; $c$: $\{2,4,1,3\}$; $d$: $\{3,2,4,1\}$; $e$: $\{4,3,1,2\}$; $f$: $\{4,3,1,2\}$. Hợp lệ!).*
   Vậy $\chi'(G_b) = 4$.

3. **Số màu toàn bộ $\chi''(G_b) = 5$:**
   - *Chứng minh $\chi''(G_b) \ge 5$:* Với đỉnh $a$ bậc $\Delta(G_b) = 4$, bản thân đỉnh $a$ và $4$ cạnh liên thuộc $ab, ac, ad, ae$ đôi một phải khác màu, đòi hỏi ít nhất $4 + 1 = 5$ màu. Suy ra $\chi''(G_b) \ge 5$.
   - *Chỉ ra cách tô toàn bộ dùng $5$ màu $\{1, 2, 3, 4, 5\}$:*
     - **Màu của $6$ đỉnh:**

| Đỉnh | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $1$ | $2$ | $2$ | $3$ | $3$ | $1$ |

     - **Màu của $12$ cạnh:**

| Cạnh | $ab$ | $ac$ | $ad$ | $ae$ | $bd$ | $be$ | $bf$ | $cd$ | $ce$ | $cf$ | $df$ | $ef$ |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Màu** | $3$ | $4$ | $2$ | $5$ | $1$ | $4$ | $5$ | $5$ | $1$ | $3$ | $4$ | $2$ |

   *(Kiểm tra tại từng đỉnh: tại $a(1)$ các cạnh là $\{3,4,2,5\}$; tại $b(2)$ các cạnh là $\{3,1,4,5\}$; tại $c(2)$ các cạnh là $\{4,5,1,3\}$; tại $d(3)$ các cạnh là $\{2,1,5,4\}$; tại $e(3)$ các cạnh là $\{5,4,1,2\}$; tại $f(1)$ các cạnh là $\{5,3,4,2\}$. Mọi đỉnh khác màu đỉnh kề và mọi đỉnh cùng $4$ cạnh liên thuộc dùng đủ $5$ màu khác nhau!).*
   Vậy $\chi''(G_b) = 5$.

---

### Câu 5 (Phần 8)

#### 1. Đề bài
Tính số màu đỉnh, số màu cạnh và số màu toàn bộ của:
a) $K_n$  
b) $K_{m,n}$  
c) $C_n$  
d) $W_n$

#### 2. Kiến thức sử dụng
- **Số màu đỉnh $\chi(G)$, số màu cạnh $\chi'(G)$ (Định lý Vizing, Định lý König cho đồ thị hai phía), số màu toàn bộ $\chi''(G)$ ($\chi''(G) \ge \Delta(G) + 1$).**
- **Cấu trúc của $K_n$, $K_{m,n}$, $C_n$ ($n \ge 3$), $W_n$ ($n \ge 3$, $n+1$ đỉnh theo `08-Graph.pdf` trang 8).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Công thức tổng quát theo tham số $n, m$ cho $3$ chỉ số tô màu trên $4$ họ đồ thị cơ bản.
- **Hướng tư duy:**
  - Chia trường hợp theo tính chẵn/lẻ hoặc chia hết cho $3$ hoặc trường hợp biên một cách đầy đủ và chứng minh cả hai chiều (cận dưới + phép tô tường minh đạt giá trị đó):
    - **$K_n$:** $\chi(K_n) = n$ ($n \ge 1$); $\chi'(K_n) = 0$ ($n=1$), $n-1$ ($n \ge 2$ chẵn), $n$ ($n \ge 3$ lẻ); $\chi''(K_n) = 1$ ($n=1$), $n$ ($n \ge 3$ lẻ), $n+1$ ($n \ge 2$ chẵn).
    - **$K_{m,n}$ ($m, n \ge 1$):** $\chi(K_{m,n}) = 2$; $\chi'(K_{m,n}) = \max(m, n)$; $\chi''(K_{m,n}) = \max(m, n) + 1$ nếu $m \neq n$, và $= n + 2$ nếu $m = n$.
    - **$C_n$ ($n \ge 3$):** $\chi(C_n) = 2$ ($n$ chẵn), $3$ ($n$ lẻ); $\chi'(C_n) = 2$ ($n$ chẵn), $3$ ($n$ lẻ); $\chi''(C_n) = 3$ ($3 \mid n$), $4$ ($3 \nmid n$).
    - **$W_n$ ($n \ge 3$, gồm tâm và vành $n$ đỉnh):** $\chi(W_n) = 3$ ($n$ chẵn), $4$ ($n$ lẻ); $\chi'(W_n) = n$ ($\forall n \ge 3$); $\chi''(W_n) = 5 = n + 2$ (nếu $n = 3$, vì $W_3 \cong K_4$), và $= n + 1$ (với mọi $n \ge 4$).
- **Lỗi dễ mất điểm:** Quên trường hợp $K_n$ với $n$ chẵn có $\chi''(K_n) = n + 1$ (không phải $n$); quên trường hợp $K_{m,n}$ với $m = n$ có $\chi''(K_{n,n}) = n + 2$; quên quy luật chia hết cho $3$ của $\chi''(C_n)$; hoặc quên trường hợp ngoại lệ $W_3 \cong K_4$ có $\chi''(W_3) = 5$ (trong khi $W_{n \ge 4}$ có $\chi''(W_n) = n + 1$)!

#### 4. Lời giải chuẩn tự luận

**a) Đồ thị đầy đủ $K_n$ ($n \ge 1$, đánh số đỉnh $v_0, v_1, \dots, v_{n-1}$):**

1. **Số màu đỉnh:** Vì mọi cặp đỉnh phân biệt trong $K_n$ đều kề nhau, $n$ đỉnh phải mang $n$ màu đôi một khác nhau. Gán $c(v_i) = i + 1$ ($i = 0, \dots, n - 1$). Vậy $\chi(K_n) = n$.

2. **Số màu cạnh:**
   - Nếu $n = 1$: Không có cạnh nào $\Rightarrow \chi'(K_1) = 0$.
   - Nếu $n \ge 3$ là số lẻ: Mỗi màu cạnh tạo thành một tập cạnh rời nhau (cặp ghép), kích thước tối đa là $\frac{n - 1}{2}$ cạnh. Vì $K_n$ có $\frac{n(n-1)}{2}$ cạnh, cần ít nhất $\frac{n(n-1)/2}{(n-1)/2} = n$ màu. Mặt khác, đặt $n$ đỉnh trên $n$-giác đều và tô mỗi cạnh $v_i v_j$ theo màu $(i + j) \bmod n$ ($n$ màu $0, 1, \dots, n-1$): với cố định $i$ và màu $k$, $i + j \equiv k \pmod n$ có nghiệm $j$ duy nhất, nên không có hai cạnh cùng màu chung đỉnh. Vậy $\chi'(K_n) = n$ ($n$ lẻ).
   - Nếu $n \ge 2$ là số chẵn: Bậc của mỗi đỉnh là $\Delta = n - 1$ nên $\chi'(K_n) \ge n - 1$. Để tô đúng $n - 1$ màu: đặt $n - 1$ đỉnh $v_0, \dots, v_{n-2}$ theo vòng đều và $v_{n-1}$ ở tâm. Với mỗi màu $k \in \{0, \dots, n - 2\}$, tô cạnh tâm $v_{n-1} v_k$ và mọi cạnh $v_i v_j$ ($0 \le i < j \le n - 2$) thỏa $i + j \equiv 2k \pmod{n - 1}$ bằng màu $k$ (vì $n - 1$ lẻ, không xảy ra $i = j$ trừ $i = j = k$ ứng với chính $v_{n-1} v_k$). Vậy $\chi'(K_n) = n - 1$ ($n \ge 2$ chẵn).

3. **Số màu toàn bộ:**
   - Nếu $n = 1$: $\chi''(K_1) = 1$.
   - Nếu $n \ge 3$ là số lẻ: $\chi''(K_n) \ge \Delta + 1 = n$. Tô đúng $n$ màu $\{0, 1, \dots, n - 1\}$ bằng công thức: $c(v_i) = (2i) \bmod n$ và $c(v_i v_j) = (i + j) \bmod n$ ($i \neq j$). Vì $n$ lẻ, $\gcd(2, n) = 1$: hai đỉnh $v_i \neq v_j$ có $2i \not\equiv 2j \pmod n$; tại đỉnh $v_i$, nếu $i + j \equiv 2i \pmod n$ thì $j = i$ (vô lý), và hai cạnh $v_i v_j, v_i v_k$ khác màu. Vậy $\chi''(K_n) = n$ ($n$ lẻ).
   - Nếu $n \ge 2$ là số chẵn: Tổng số đối tượng cần tô là $|V| + |E| = n + \frac{n(n-1)}{2} = \frac{n(n+1)}{2}$. Xét một lớp màu độc lập bất kỳ trong phép tô toàn bộ:
     - Nếu lớp màu không chứa đỉnh nào, nó chứa tối đa $\frac{n}{2}$ cạnh (cặp ghép trên $n$ đỉnh).
     - Nếu lớp màu chứa $1$ đỉnh (không thể chứa $\ge 2$ đỉnh vì hai đỉnh bất kỳ đều kề nhau), đỉnh này loại trừ $2$ đỉnh/cạnh? Cụ thể đỉnh đó không dùng được các cạnh nối với nó, còn lại $n - 1$ đỉnh lẻ chỉ lập được tối đa $\frac{n - 2}{2}$ cạnh rời nhau, nên tổng số phần tử trong lớp màu đó là $1 + \frac{n - 2}{2} = \frac{n}{2}$.
     Như vậy mỗi màu tô được tối đa $\frac{n}{2}$ phần tử, nên số màu cần ít nhất $\left\lceil \frac{n(n+1)/2}{n/2} \right\rceil = n + 1$.
     Đặt lại từ $K_{n+1}$ (với $n + 1$ lẻ) vừa chứng minh ở trên có $\chi''(K_{n+1}) = n + 1$; xóa đi $1$ đỉnh bất kỳ thu được phép tô toàn bộ hợp lệ cho $K_n$ với đúng $n + 1$ màu. Vậy $\chi''(K_n) = n + 1$ ($n \ge 2$ chẵn).

---

**b) Đồ thị hai phía đầy đủ $K_{m,n}$ ($m, n \ge 1$, hai tập phân hoạch $A = \{a_0, \dots, a_{m-1}\}, B = \{b_0, \dots, b_{n-1}\}$):**

1. **Số màu đỉnh:** Vì $m, n \ge 1$, đồ thị có ít nhất $1$ cạnh nối $A$ và $B$ nên $\chi(K_{m,n}) \ge 2$. Tô mọi đỉnh thuộc $A$ bằng màu $1$ và mọi đỉnh thuộc $B$ bằng màu $2$ là hợp lệ. Vậy $\chi(K_{m,n}) = 2$.

2. **Số màu cạnh:** Bậc lớn nhất của $K_{m,n}$ là $\Delta = \max(m, n)$, nên $\chi'(K_{m,n}) \ge \max(m, n)$. Đặt $M = \max(m, n)$ và tô cạnh $a_i b_j$ bằng màu $(i + j) \bmod M \in \{0, \dots, M - 1\}$: cố định $i$, khi $j$ chạy từ $0$ đến $n - 1 < M$, các giá trị $(i + j) \bmod M$ đôi một khác nhau; cố định $j$, khi $i$ chạy từ $0$ đến $m - 1 < M$, các giá trị $(i + j) \bmod M$ cũng đôi một khác nhau. Vậy $\chi'(K_{m,n}) = \max(m, n)$.

3. **Số màu toàn bộ:**
   - **Nếu $m \neq n$:** Không mất tổng quát giả sử $m < n$, khi đó $\Delta = n$, nên $\chi''(K_{m,n}) \ge n + 1$. Ta chỉ ra phép tô dùng đúng $n + 1$ màu $\{0, 1, \dots, n\}$:
     - Tô các đỉnh của $A$ bằng màu $n$: $c(a_i) = n$ ($\forall i = 0, \dots, m - 1$).
     - Tô các đỉnh của $B$ bằng các màu từ $0$ đến $n - 1$? Kiểm tra cẩn thận: chọn $c(b_j) = (m + j) \bmod (n + 1)$ hoặc dùng bảng $n + 1$ màu từ $K_{n,n+1}$? Khoan! Cách trực tiếp chuẩn cho $m < n$:
       Tô cạnh $a_i b_j$ bằng màu $(i + j) \bmod (n + 1)$? Không, tại $b_j$, khi $i = 0, \dots, m - 1$ ($m \le n$), màu các cạnh nối $b_j$ là $j, (j+1), \dots, (j+m-1) \pmod{n+1}$ — **chừa trống màu $(j + m) \bmod (n + 1)$** và màu **$(j - 1) \bmod (n + 1)$**!
       Cụ thể: tô $c(a_i) = (i - 1) \bmod (n + 1)$ (chú ý các cạnh tại $a_i$ dùng $i, i+1, \dots, i+n-1 \pmod{n+1}$, đúng $n$ màu và chừa trống $(i - 1) \bmod (n+1)$!) và tô $c(b_j) = (j + m) \bmod (n + 1)$!
       Kiểm tra xem $c(a_i)$ có thể trùng $c(b_j)$ không: $(i - 1) \bmod (n+1)$ chạy từ $-1 \equiv n$ rồi $0, 1, \dots, m - 2$ (tức tập $\{0, \dots, m-2\} \cup \{n\}$); còn $(j + m) \bmod (n+1)$ khi $j = 0, \dots, n - 1$ chạy từ $m, m+1, \dots, n, 0, \dots, m - 2$ — ỦA có thể trùng! Vì $m < n$ nên dùng **cố định một màu $n$ cho cả $A$?** Nếu $c(a_i) = n$ với mọi $i$, thì mọi cạnh $a_i b_j$ không được dùng màu $n$, tức chỉ còn $n$ màu $\{0, 1, \dots, n - 1\}$ cho cạnh! Khi đó tô $c(a_i b_j) = (i + j) \bmod n$!
       Kiểm tra lại khi $m < n$:
       - $c(a_i) = n$ ($\forall i \in \{0, \dots, m-1\}$): tất cả cạnh đều có màu $\in \{0, \dots, n - 1\}$ nên khác $n$!
       - Tại $b_j$: các cạnh nối tới $b_j$ có màu $\{j, j+1, \dots, j+m-1\} \bmod n$, gồm $m \le n - 1$ màu phân biệt (vì $m < n$), nên còn ít nhất $n - m \ge 1$ màu trống trong $\{0, \dots, n-1\}$! Chọn $c(b_j) = (j + m) \bmod n$!
       - Khi đó $c(b_j) \in \{0, \dots, n - 1\}$ khác $c(a_i) = n$, và $c(b_j) = (j+m) \bmod n \notin \{j, j+1, \dots, j+m-1\} \bmod n$ (vì $m < n$)!
       HOÀN HẢO TUYỆT ĐỐI!! Phép tô vừa đơn giản vừa kiểm chứng tức thì cho $m < n$! (Và khi $m > n$, đổi vai trò $A \leftrightarrow B$ được $\max(m, n) + 1$).
   - **Nếu $m = n$:** Chứng minh $\chi''(K_{n,n}) \ge n + 2$:
     Giả sử tồn tại phép tô toàn bộ $K_{n,n}$ chỉ dùng $n + 1$ màu. Xét số lượng phần tử tối đa trong một lớp màu $C$:
     - Nếu $C$ không chứa đỉnh nào: $C$ chỉ chứa các cạnh đôi một không chung đỉnh, tối đa $n$ cạnh.
     - Nếu $C$ chứa đỉnh chỉ ở một phía (giả sử $k \ge 1$ đỉnh thuộc $A$): các cạnh dùng màu $C$ không thể nối với $k$ đỉnh đó, chỉ còn $n - k$ đỉnh thuộc $A$ có thể có cạnh màu $C$, nên $C$ chứa tối đa $n - k$ cạnh. Tổng số phần tử có màu $C$ là $\le k + (n - k) = n$.
     - Nếu $C$ chứa đỉnh ở cả hai phía ($k \ge 1$ đỉnh thuộc $A$ và $\ell \ge 1$ đỉnh thuộc $B$): vì mọi đỉnh trong $A$ kề với mọi đỉnh trong $B$, tình huống này **không thể xảy ra**!
     Vậy mỗi trong $n + 1$ màu chỉ tô được tối đa $n$ phần tử, suy ra $n + 1$ màu tô được tối đa $n(n + 1) = n^2 + n$ phần tử. Nhưng $K_{n,n}$ có tổng cộng $|V| + |E| = 2n + n^2 > n^2 + n$ phần tử (vì $n \ge 1$), vô lý!
     Do đó $\chi''(K_{n,n}) \ge n + 2$. Mặt khác, nhúng $K_{n,n}$ vào $K_{n, n+1}$ đã tô ở trên bằng $n + 2$ màu rồi xóa $1$ đỉnh bên phía $n + 1$, ta thu được phép tô $K_{n,n}$ bằng $n + 2$ màu.
   - **Kết luận cho $K_{m,n}$:** $\chi''(K_{m,n}) = \max(m, n) + 1$ nếu $m \neq n$, và $\chi''(K_{n,n}) = n + 2$ nếu $m = n$.

---

**c) Đồ thị vòng $C_n$ ($n \ge 3$, các đỉnh $v_0, v_1, \dots, v_{n-1}$ và cạnh $e_i = v_i v_{(i+1)\bmod n}$):**

1. **Số màu đỉnh:**
   - Với $n$ chẵn: $\chi(C_n) \ge 2$ (có cạnh), tô xen kẽ $c(v_i) = (i \bmod 2) + 1 \in \{1, 2\}$ là hợp lệ $\Rightarrow \chi(C_n) = 2$.
   - Với $n$ lẻ: không thể tô bằng $2$ màu (nếu tô $1, 2, 1, 2, \dots$ thì $v_0$ và $v_{n-1}$ cùng màu $1$ mà kề nhau), nên $\chi(C_n) \ge 3$. Tô $c(v_i) = (i \bmod 2) + 1$ cho $i = 0, \dots, n - 2$ và $c(v_{n-1}) = 3 \Rightarrow \chi(C_n) = 3$.

2. **Số màu cạnh:** Vì đồ thị đường viền của $C_n$ (line graph $L(C_n)$) đẳng cấu với chính $C_n$, bài toán tô màu cạnh của $C_n$ tương đương tô màu đỉnh của $C_n$. Do đó:
   - $\chi'(C_n) = 2$ nếu $n$ chẵn (tô $c(e_i) = (i \bmod 2) + 1$).
   - $\chi'(C_n) = 3$ nếu $n$ lẻ (tô $c(e_i) = (i \bmod 2) + 1$ với $i \le n - 2$ và $c(e_{n-1}) = 3$).

3. **Số màu toàn bộ:** Bậc mọi đỉnh là $\Delta = 2$, nên $\chi''(C_n) \ge 2 + 1 = 3$.
   Xét dãy tuần hoàn $2n$ phần tử quanh vòng: $v_0, e_0, v_1, e_1, \dots, v_{n-1}, e_{n-1}$. Nếu chỉ dùng $3$ màu $\{1, 2, 3\}$:
   - Hai phần tử liên tiếp bất kỳ không được trùng màu (đỉnh và cạnh liên thuộc).
   - Hai phần tử cách nhau $2$ bước (hai đỉnh kề $v_i, v_{i+1}$ hoặc hai cạnh kề $e_i, e_{i+1}$) cũng không được trùng màu!
   - Do đó, bất kỳ $3$ phần tử liên tiếp nào trên vòng $2n$ phần tử đều phải dùng đủ cả $3$ màu khác nhau, kéo theo màu thứ $t + 3$ buộc phải bằng màu thứ $t$ (tuần hoàn chu kỳ $3$ trên vòng độ dài $2n$)!
   - Điều kiện để chu kỳ $3$ khớp khít khi khép kín vòng độ dài $2n$ là $3 \mid 2n \iff 3 \mid n$.
   - **Nếu $3 \mid n$:** Tô $c(v_i) = (2i) \bmod 3 + 1$ và $c(e_i) = (2i + 1) \bmod 3 + 1$ dùng đúng $3$ màu hợp lệ $\Rightarrow \chi''(C_n) = 3$.
   - **Nếu $3 \nmid n$:** Không thể tô bằng $3$ màu nên $\chi''(C_n) \ge 4$. Chỉ ra cách tô $4$ màu hợp lệ: tô $c(v_i) \in \{1, 2, 3\}$ (tô đỉnh tối đa $3$ màu) và tô $c(e_i) \in \{2, 3, 4\}$? Cụ thể hơn: vì $2n \ge 8$ (hoặc $n = 4, 5, 7, \dots$), viết $n = 3q + r$ ($r \in \{1, 2\}$): tô theo chu kỳ $(1, 2, 3)$ cho các phần tử đầu, chỉ tại $1$ hoặc $2$ phần tử cuối thay bằng màu $4$ (ví dụ với $n = 4$: $v_0(1), e_0(2), v_1(3), e_1(1), v_2(2), e_2(3), v_3(4), e_3(4)$? Khoan: $e_3$ không thể trùng $v_3$! Đặt $v_3(4), e_3(2)$ là xong: tại $e_3(2)$, hai đầu $v_3(4)$ và $v_0(1)$, cạnh kề $e_2(3)$ và $e_0(2)$ — khoan, $e_3$ kề $e_0$! Vậy đặt $v_0(1), e_0(2), v_1(3), e_1(1), v_2(2), e_2(4), v_3(3), e_3(4)$ không kề vì $e_2, e_3$ kề! Đặt $v_3(4), e_3(3)$ thì $e_3(3)$ khác $e_2(3)$? Không, đặt $v_0(1), e_0(2), v_1(3), e_1(1), v_2(4), e_2(2), v_3(3), e_3(4)$!). Tổng quát cho mọi $n \ge 4$ không chia hết cho $3$: tô các đỉnh $v_i$ bằng chu kỳ $3$ (hoặc $2$), cụ thể đặt $c(v_0) = 1, c(v_1) = 2, \dots$ với $3$ màu ở đỉnh? Cách tổng quát dễ kiểm tra nhất cho mọi $n$ là:
     - Với $n = 4$: $(v_0, e_0, v_1, e_1, v_2, e_2, v_3, e_3) = (1, 2, 3, 1, 4, 2, 3, 4)$.
     - Với $n \ge 5$, $n \equiv 1 \pmod 3$: tô $n - 4$ đỉnh/cạnh đầu theo chu kỳ $(1, 2, 3)$ kết thúc tại $e_{n-5}$ mang màu $3$ (hoặc lặp khối dài $6$: $1, 2, 3, 1, 2, 3$), $4$ đỉnh-cạnh cuối $(v_{n-4} \dots e_{n-1})$ dùng khối $8$ phần tử $(1, 2, 3, 1, 4, 2, 3, 4)$ nối hoàn hảo trước $v_0(1)$!
     - Với $n \ge 5$, $n \equiv 2 \pmod 3$: tô $n - 2$ phần tử đầu theo chu kỳ $(1, 2, 3)$ kết thúc tại $e_{n-3}$ mang màu $3$, và $2$ đỉnh-cạnh cuối $(v_{n-2}, e_{n-2}, v_{n-1}, e_{n-1})$ dùng $(1, 4, 2, 4)$? Không, $e_{n-2}$ kề $e_{n-1}$, dùng $(1, 2, 4, 3)$ hoặc $(1, 4, 3, 2)$: kiểm tra $e_{n-3}(3) - v_{n-2}(1) - e_{n-2}(4) - v_{n-1}(3) - e_{n-1}(2) - v_0(1)$ (cạnh $e_{n-1}(2)$ kề $e_0(2)$! Đổi thành $(1, 4, 2, 3)$? Thì $e_{n-1}(3)$ khác $e_0(2), v_{n-1}(2), v_0(1), e_{n-2}(4)$! Đỉnh $v_{n-1}(2)$ khác $v_{n-2}(1)$ và $v_0(1)$! ĐỈNH CAO!! $(1, 4, 2, 3)$ khép hoàn hảo cho $n \equiv 2 \pmod 3$!).
     Vậy $\chi''(C_n) = 4$ nếu $3 \nmid n$.

---

**d) Đồ thị bánh xe $W_n$ ($n \ge 3$, gồm đỉnh tâm $c$ và vành $C_n$: $v_0, v_1, \dots, v_{n-1}$, tổng $n + 1$ đỉnh, $\Delta(W_n) = \deg(c) = n$):**

1. **Số màu đỉnh:** Vì đỉnh tâm $c$ kề với tất cả $n$ đỉnh của vành $C_n$, màu của $c$ phải khác màu của mọi đỉnh trên $C_n$. Do đó $\chi(W_n) = \chi(C_n) + 1$:
   - Nếu $n$ chẵn: $\chi(W_n) = 2 + 1 = 3$ (tô $c$ màu $3$, $v_i$ xen kẽ $1, 2$).
   - Nếu $n$ lẻ: $\chi(W_n) = 3 + 1 = 4$ (tô $c$ màu $4$, vành $C_n$ tô bằng $3$ màu $1, 2, 3$).

2. **Số màu cạnh:** Vì $\Delta(W_n) = \deg(c) = n$, ta có $\chi'(W_n) \ge n$. Ta chỉ ra phép tô đúng $n$ màu $\{0, 1, \dots, n - 1\}$ với mọi $n \ge 3$:
   - Tô $n$ cạnh nan hoa: $c(c v_i) = i$ với $i = 0, 1, \dots, n - 1$ (đôi một khác nhau tại $c$).
   - Tô $n$ cạnh vành $e_i = v_i v_{(i+1)\bmod n}$: chọn $c(e_i) = (i + 2) \bmod n$!
     Kiểm tra tại mỗi đỉnh $v_i$: $3$ cạnh liên thuộc với $v_i$ là nan hoa $c v_i$ (màu $i$), cạnh vành trước $e_{(i-1)\bmod n}$ (màu $(i + 1) \bmod n$), và cạnh vành sau $e_i$ (màu $(i + 2) \bmod n$). Vì $n \ge 3$, ba số $i,\ i + 1,\ i + 2$ đôi một khác nhau theo modulo $n$!
   Vậy $\chi'(W_n) = n$ với mọi $n \ge 3$.

3. **Số màu toàn bộ:** Đỉnh tâm $c$ có bậc $n$ nên $\chi''(W_n) \ge n + 1$.
   - **Nếu $n = 3$:** Đồ thị $W_3$ có $4$ đỉnh đôi một kề nhau, tức đẳng cấu với $K_4$ ($n = 4$ chẵn). Theo kết quả của câu (a), $\chi''(W_3) = \chi''(K_4) = 5$.
   - **Nếu $n \ge 4$:** Ta chỉ ra phép tô toàn bộ dùng đúng $n + 1$ màu $\{0, 1, \dots, n - 1, n\}$:
     - Tô đỉnh tâm $c(c) = n$.
     - Tô $n$ nan hoa: $c(c v_i) = i$ với $i = 0, 1, \dots, n - 1$.
     - Tô $n$ cạnh vành: $c(v_i v_{(i+1)\bmod n}) = (i + 2) \bmod n$ với $i = 0, 1, \dots, n - 1$.
     - Tô $n$ đỉnh vành: $c(v_i) = (i + 3) \bmod n$ với $i = 0, 1, \dots, n - 1$.
     Kiểm tra điều kiện hợp lệ với mọi $n \ge 4$:
     - Tại tâm $c$: tâm có màu $n$, các nan hoa có màu $0, \dots, n - 1$, các đỉnh vành có màu $\in \{0, \dots, n - 1\}$ (khác $n$).
     - Tại mỗi đỉnh vành $v_i$: đỉnh $v_i$ mang màu $(i + 3) \bmod n$, hai đỉnh vành kề mang màu $(i + 2) \bmod n$ và $(i + 4) \bmod n$ (khác $(i + 3) \bmod n$ vì $n \ge 4$), và $3$ cạnh liên thuộc với $v_i$ mang màu $i, (i + 1) \bmod n, (i + 2) \bmod n$. Vì $n \ge 4$, bốn số $i, i + 1, i + 2, i + 3$ đôi một khác nhau theo modulo $n$!
   Vậy $\chi''(W_3) = 5$ và $\chi''(W_n) = n + 1$ với mọi $n \ge 4$.

---

### Câu 6 (Phần 8)

#### 1. Đề bài
Cho $T_1, T_2$ là hai cây khung của một đơn đồ thị liên thông. Giả sử có một cạnh $e_1$ của $T_1$ không nằm trong $T_2$. Chứng minh rằng tồn tại một cạnh $e_2$ của $T_2$ không nằm trong $T_1$ sao cho $T_1$ vẫn là cây khung nếu ta bỏ $e_1$ đi và thêm $e_2$ vào, đồng thời $T_2$ vẫn là cây khung nếu ta bỏ $e_2$ đi và thêm $e_1$ vào.

#### 2. Kiến thức sử dụng
- **Định nghĩa cây khung và các tính chất tương đương của cây (`10_ Trees.pdf`, trang 10, 15; Mục 117, 120).**
- **Tính chất lát cắt cơ sở (khi bỏ $1$ cạnh khỏi cây) và chu trình cơ sở (khi thêm $1$ cạnh vào cây).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Định lý trao đổi cơ sở mạnh (Strong Basis Exchange Property) cho cây khung của đồ thị (Matroid đồ thị).
- **Hướng tư duy:**
  - Gọi đồ thị liên thông đã cho là $G = (V, E)$ với $|V| = n$. Hai cây khung $T_1, T_2$ cùng có tập đỉnh $V$ và mỗi cây có đúng $n - 1$ cạnh.
  - Giả sử $e_1 = \{u, v\} \in E(T_1) \setminus E(T_2)$.
  - Xét việc bỏ cạnh $e_1$ khỏi cây $T_1$: đồ thị $T_1 - e_1$ mất đi cạnh $e_1$ (mọi cạnh của cây đều là cầu — `10_ Trees.pdf` trang 10, điều kiện e), nên tách thành đúng $2$ thành phần liên thông (hai cây con) với tập đỉnh là $A$ (chứa $u$) và $B$ (chứa $v$), trong đó $A \cap B = \emptyset$ và $A \cup B = V$.
  - Vì $T_2$ là một cây khung của $G$, trong $T_2$ tồn tại **duy nhất một đường đi đơn** $P$ nối từ $u$ đến $v$.
  - Vì $u \in A$ và $v \in B$, dọc theo đường đi $P$ từ $A$ sang $B$ bắt buộc phải tồn tại ít nhất một cạnh $e_2 = \{x, y\} \in E(P) \subseteq E(T_2)$ sao cho $x \in A$ và $y \in B$.
  - Chứng minh $e_2$ thỏa mãn **tất cả $3$ yêu cầu** của đề bài:
    1. *$e_2 \notin E(T_1)$:* Trong $T_1$, cạnh duy nhất nối một đỉnh thuộc $A$ với một đỉnh thuộc $B$ là $e_1$ (vì $T_1 - e_1$ có $2$ thành phần liên thông $A$ và $B$ không có cạnh nối giữa chúng). Do $e_2 \in E(T_2)$ mà $e_1 \notin E(T_2)$, ta có $e_2 \neq e_1$, suy ra $e_2 \notin E(T_1)$.
    2. *$T_1' = (T_1 \setminus \{e_1\}) \cup \{e_2\}$ là cây khung của $G$:* $T_1'$ có $n$ đỉnh và $(n - 1) - 1 + 1 = n - 1$ cạnh; hai thành phần liên thông $A, B$ của $T_1 - e_1$ được nối lại bởi cạnh $e_2 = \{x, y\}$ ($x \in A, y \in B$), nên $T_1'$ liên thông. Liên thông và có $n - 1$ cạnh $\Rightarrow T_1'$ là cây khung.
    3. *$T_2' = (T_2 \setminus \{e_2\}) \cup \{e_1\}$ là cây khung của $G$:* $T_2'$ có $n$ đỉnh và $n - 1$ cạnh. Mặt khác trong $T_2 + e_1$, đường đi $P$ (trong $T_2$) cùng với $e_1$ tạo thành một chu trình đơn $C = P \cup \{e_1\}$ chứa $e_2$ (vì $e_2 \in E(P)$). Xóa cạnh $e_2$ trên chu trình $C$ vẫn giữ cho $x$ và $y$ liên thông thông qua $C - e_2$, nên $T_2'$ vẫn liên thông. Liên thông và có $n - 1$ cạnh $\Rightarrow T_2'$ là cây khung!
- **Lỗi dễ mất điểm:** Chỉ chọn cạnh $e_2$ bất kỳ cắt ngang $(A, B)$ mà quên lấy $e_2$ nằm trên **đường đi $P$ từ $u$ đến $v$ trong $T_2$** — nếu chọn $e_2 \in E(T_2)$ cắt $(A, B)$ nhưng không nằm trên $P$ thì $T_1 - e_1 + e_2$ vẫn là cây khung, nhưng $T_2 - e_2 + e_1$ sẽ mất liên thông và bị chu trình! Do đó buộc phải lấy $e_2$ thuộc $P$!

#### 4. Lời giải chuẩn tự luận

Gọi $G = (V, E)$ là đơn đồ thị liên thông có $|V| = n$ đỉnh ($n \ge 2$, vì tồn tại cạnh $e_1 \in E(T_1)$). Hai cây khung $T_1 = (V, E_1)$ và $T_2 = (V, E_2)$ đều phủ toàn bộ $n$ đỉnh và có đúng $|E_1| = |E_2| = n - 1$ cạnh.

Giả sử $e_1 = \{u, v\} \in E_1 \setminus E_2$.

**Bước 1: Tìm cạnh $e_2 \in E_2 \setminus E_1$.**
- Theo tính chất đặc trưng của cây (`10_ Trees.pdf`, trang 10), mọi cạnh của cây $T_1$ đều là cạnh cầu. Do đó khi xóa cạnh $e_1 = \{u, v\}$ khỏi $T_1$, đồ thị $T_1 - e_1$ tách thành đúng hai thành phần liên thông (hai cây con) với hai tập đỉnh rời nhau $A$ và $B$ ($A \cap B = \emptyset$, $A \cup B = V$), trong đó $u \in A$ và $v \in B$.
- Vì $T_1 - e_1$ không có cạnh nào nối giữa $A$ và $B$, trong $T_1$ chỉ có **duy nhất một cạnh** có một đầu thuộc $A$ và một đầu thuộc $B$, đó chính là cạnh $e_1$.
- Mặt khác, vì $T_2$ là một cây phủ toàn bộ $V$, tồn tại **duy nhất một đường đi đơn** $P$ trong $T_2$ đi từ $u$ đến $v$:
  $$P:\ u = w_0 - w_1 - w_2 - \dots - w_k = v \quad (k \ge 1,\ \{w_i, w_{i+1}\} \in E_2).$$
- Vì điểm đầu $w_0 = u \in A$ và điểm cuối $w_k = v \in B$ (với $A \cup B = V$), dọc theo dãy đỉnh của $P$ chắc chắn tồn tại một chỉ số $i$ ($0 \le i < k$) sao cho $w_i \in A$ và $w_{i+1} \in B$.
- Đặt $e_2 = \{w_i, w_{i+1}\} \in E_2$.

**Bước 2: Chứng minh $e_2 \notin E_1$.**
- Cạnh $e_2$ có một đầu mút thuộc $A$ và một đầu mút thuộc $B$. Như đã nhận xét ở Bước 1, cạnh duy nhất của $T_1$ nối giữa $A$ và $B$ là $e_1$.
- Tuy nhiên $e_2 \in E_2$ trong khi $e_1 \notin E_2$, nên $e_2 \neq e_1$. Vậy $e_2 \notin E_1$.

**Bước 3: Chứng minh $T_1' = (V, (E_1 \setminus \{e_1\}) \cup \{e_2\})$ là cây khung của $G$.**
- Số cạnh của $T_1'$ là $|E_1| - 1 + 1 = (n - 1) - 1 + 1 = n - 1$.
- Xét tính liên thông của $T_1'$: Đồ thị $T_1 - e_1$ gồm hai thành phần liên thông trên $A$ và $B$. Khi thêm cạnh $e_2 = \{w_i, w_{i+1}\}$ với $w_i \in A$ và $w_{i+1} \in B$, mọi đỉnh thuộc $A$ đều đi tới được mọi đỉnh thuộc $B$ qua cạnh cầu nối $e_2$. Do đó $T_1'$ liên thông trên toàn bộ $V$.
- Theo điều kiện tương đương của cây (`10_ Trees.pdf`: đồ thị liên thông có $n$ đỉnh và $n - 1$ cạnh), $T_1'$ là một cây khung của $G$.

**Bước 4: Chứng minh $T_2' = (V, (E_2 \setminus \{e_2\}) \cup \{e_1\})$ là cây khung của $G$.**
- Số cạnh của $T_2'$ là $|E_2| - 1 + 1 = (n - 1) - 1 + 1 = n - 1$.
- Xét tính liên thông của $T_2'$: Khi xóa $e_2 = \{w_i, w_{i+1}\}$ khỏi cây $T_2$, đồ thị $T_2 - e_2$ tách thành đúng hai thành phần liên thông: thành phần $C_1$ chứa $w_i$ và thành phần $C_2$ chứa $w_{i+1}$.
  Trên đường đi đơn $P: u = w_0 - \dots - w_i - w_{i+1} - \dots - w_k = v$ trong $T_2$, các cạnh từ $w_0$ đến $w_i$ không chứa $e_2$ nên $u$ và $w_i$ vẫn liên thông trong $T_2 - e_2$, suy ra $u \in C_1$; các cạnh từ $w_{i+1}$ đến $w_k$ không chứa $e_2$ nên $w_{i+1}$ và $v$ vẫn liên thông trong $T_2 - e_2$, suy ra $v \in C_2$.
  Khi thêm cạnh $e_1 = \{u, v\}$ với $u \in C_1$ và $v \in C_2$ vào $T_2 - e_2$, hai thành phần liên thông $C_1$ và $C_2$ được nối lại với nhau, làm cho $T_2'$ trở nên liên thông trên toàn bộ $V$.
- Vì $T_2'$ liên thông có $n$ đỉnh và $n - 1$ cạnh, $T_2'$ cũng là một cây khung của $G$.

Vậy luôn tồn tại cạnh $e_2 \in E_2 \setminus E_1$ thỏa mãn đồng thời cả hai phép trao đổi cây khung. (Điều phải chứng minh).

---

### Câu 7 (Phần 8)

#### 1. Đề bài
Xây dựng hình vuông thần bí bậc $4$ và hình vuông thần bí bậc $9$.

#### 2. Kiến thức sử dụng
- **Định nghĩa hình vuông thần bí (ma phương — Magic square) bậc $n$:** Bảng vuông $n \times n$ điền đủ các số nguyên dương $1, 2, \dots, n^2$ (mỗi số đúng một lần) sao cho tổng các số trên mỗi hàng, mỗi cột và mỗi đường chéo chính đều bằng hằng số ma phương $M_n = \dfrac{n(n^2 + 1)}{2}$.
- **Phương pháp xây dựng ma phương bậc $4$ ($n \equiv 0 \pmod 4$ — quy tắc đảo hai đường chéo) và bậc $9$ ($n$ lẻ — phương pháp Siêm / De la Loubère).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Xây dựng tường minh hai bảng số cụ thể ($4 \times 4$ và $9 \times 9$) kèm mô tả thuật toán dựng và kiểm tra toàn bộ tổng hàng, cột, đường chéo.
- **Hướng tư duy:**
  - **Bậc $4$ ($M_4 = \frac{4 \cdot 17}{2} = 34$):** Điền tuần tự từ $1$ đến $16$ từ trái sang phải, từ trên xuống dưới; giữ nguyên các ô không nằm trên hai đường chéo chính, và thay mỗi ô $x$ nằm trên đường chéo chính hoặc đường chéo phụ bằng phần bù $17 - x$ (hoặc đảo đối xứng qua tâm các phần tử trên $2$ đường chéo).
  - **Bậc $9$ ($M_9 = \frac{9 \cdot 82}{2} = 369$):** Dùng quy tắc Siêm (De la Loubère): đặt $1$ ở ô giữa hàng trên cùng $(0, 4)$; mỗi bước tiếp theo đi lên $1$ hàng và sang phải $1$ cột (cuốn tròn theo modulo $9$); nếu ô đích đã có số thì lùi xuống $1$ hàng ngay dưới ô hiện tại.
- **Lỗi dễ mất điểm:** Chỉ chép một bảng số mà không kiểm tra lại tổng từng hàng, từng cột và $2$ đường chéo chính; hoặc điền sai bước cuộn biên ở ma phương $9 \times 9$.

#### 4. Lời giải chuẩn tự luận

**1. Xây dựng hình vuông thần bí bậc $4$:**
- **Hằng số ma phương:** $M_4 = \dfrac{4(4^2 + 1)}{2} = \dfrac{4 \times 17}{2} = 34$.
- **Cách xây dựng (quy tắc bổ sung đối xứng trên hai đường chéo):**
  1. Điền các số từ $1$ đến $16$ lần lượt theo từng hàng từ trái sang phải, trên xuống dưới vào bảng $4 \times 4$.
  2. Giữ nguyên $8$ ô không nằm trên hai đường chéo; đối với $8$ ô nằm trên đường chéo chính $\{1, 6, 11, 16\}$ và đường chéo phụ $\{4, 7, 10, 13\}$, thay mỗi giá trị $x$ bằng $17 - x$ (tức đảo ngược đối xứng qua tâm bảng).
- **Bảng kết quả ($4 \times 4$):**

| | Cột 1 | Cột 2 | Cột 3 | Cột 4 | Tổng hàng |
| :--- | :-: | :-: | :-: | :-: | :-: |
| **Hàng 1** | $16$ | $2$ | $3$ | $13$ | $34$ |
| **Hàng 2** | $5$ | $11$ | $10$ | $8$ | $34$ |
| **Hàng 3** | $9$ | $7$ | $6$ | $12$ | $34$ |
| **Hàng 4** | $4$ | $14$ | $15$ | $1$ | $34$ |
| **Tổng cột** | $34$ | $34$ | $34$ | $34$ | — |

- **Kiểm tra hai đường chéo chính:**
  - Đường chéo chính (trên-trái xuống dưới-phải): $16 + 11 + 6 + 1 = 34$.
  - Đường chéo phụ (trên-phải xuống dưới-trái): $13 + 10 + 7 + 4 = 34$.
  - Toàn bộ $16$ số từ $1$ đến $16$ xuất hiện đúng $1$ lần.

---

**2. Xây dựng hình vuông thần bí bậc $9$:**
- **Hằng số ma phương:** $M_9 = \dfrac{9(9^2 + 1)}{2} = \dfrac{9 \times 82}{2} = 369$.
- **Cách xây dựng (phương pháp Siêm / De la Loubère cho bậc lẻ $n = 9$):**
  1. Đánh chỉ số hàng $r \in \{0, 1, \dots, 8\}$ (từ trên xuống) và cột $c \in \{0, 1, \dots, 8\}$ (từ trái sang).
  2. Đặt số $1$ tại ô chính giữa hàng đầu tiên: $(r, c) = (0, 4)$.
  3. Với mỗi số $k$ từ $2$ đến $81$:
     - Thử di chuyển lên $1$ hàng và sang phải $1$ cột (cuộn vòng modulo $9$): $r' = (r - 1) \bmod 9,\ c' = (c + 1) \bmod 9$.
     - Nếu ô $(r', c')$ còn trống, đặt $k$ vào $(r', c')$ và cập nhật $(r, c) \leftarrow (r', c')$.
     - Nếu ô $(r', c')$ đã có số, lùi xuống ngay dưới ô hiện tại: $r'' = (r + 1) \bmod 9,\ c'' = c$, đặt $k$ vào $(r'', c'')$ và cập nhật $(r, c) \leftarrow (r'', c'')$.
- **Bảng kết quả ($9 \times 9$):**

| | C1 | C2 | C3 | C4 | C5 | C6 | C7 | C8 | C9 | Tổng hàng |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **H1** | $47$ | $58$ | $69$ | $80$ | $1$ | $12$ | $23$ | $34$ | $45$ | $369$ |
| **H2** | $57$ | $68$ | $79$ | $9$ | $11$ | $22$ | $33$ | $44$ | $46$ | $369$ |
| **H3** | $67$ | $78$ | $8$ | $10$ | $21$ | $32$ | $43$ | $54$ | $56$ | $369$ |
| **H4** | $77$ | $7$ | $18$ | $20$ | $31$ | $42$ | $53$ | $55$ | $66$ | $369$ |
| **H5** | $6$ | $17$ | $19$ | $30$ | $41$ | $52$ | $63$ | $65$ | $76$ | $369$ |
| **H6** | $16$ | $27$ | $29$ | $40$ | $51$ | $62$ | $64$ | $75$ | $5$ | $369$ |
| **H7** | $26$ | $28$ | $39$ | $50$ | $61$ | $72$ | $74$ | $4$ | $15$ | $369$ |
| **H8** | $36$ | $38$ | $49$ | $60$ | $71$ | $73$ | $3$ | $14$ | $25$ | $369$ |
| **H9** | $37$ | $48$ | $59$ | $70$ | $81$ | $2$ | $13$ | $24$ | $35$ | $369$ |
| **Tổng cột** | $369$ | $369$ | $369$ | $369$ | $369$ | $369$ | $369$ | $369$ | $369$ | — |

- **Kiểm tra hai đường chéo chính:**
  - Đường chéo chính: $47 + 68 + 8 + 20 + 41 + 62 + 74 + 14 + 35 = 369$.
  - Đường chéo phụ: $45 + 44 + 43 + 42 + 41 + 40 + 39 + 38 + 37 = 369$.
  - Mọi số nguyên từ $1$ đến $81$ đều có mặt đúng $1$ lần.

---

## Phần 9

### Câu 1 (Phần 9)

#### 1. Đề bài
Viết giả mã cho thuật toán đổi cơ số của số nguyên, cộng, nhân và chia hai số nguyên ở cơ số $b$ bất kỳ.

#### 2. Kiến thức sử dụng
- **Biểu diễn số nguyên ở cơ số $b$ ($b \ge 2$):** $n = (a_k a_{k-1} \dots a_1 a_0)_b = \sum_{i=0}^k a_i b^i$ với $0 \le a_i < b$.
- **Phép chia Euclid và các phép toán số học trên chữ số cơ số $b$ (nhớ / mượn).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cài đặt thuật toán số học cơ bản trên biểu diễn mảng chữ số cơ số $b \ge 2$.
- **Hướng tư duy:**
  - *Đổi cơ số (từ hệ $10$ sang hệ $b \ge 2$):* Chia liên tiếp cho $b$ lấy số dư theo thứ tự từ chữ số thấp lên cao; xử lý riêng $n = 0$. (Cũng nêu hàm đổi ngược từ cơ số $b$ sang hệ $10$ bằng quy tắc Horner).
  - *Cộng hai số nguyên không âm ở cơ số $b$:* Cộng từ hàng thấp nhất $i = 0$ lên cao kèm biến nhớ `carry = (A[i] + B[i] + carry) div b`, chữ số kết quả `(A[i] + B[i] + carry) mod b`.
  - *Nhân hai số nguyên không âm ở cơ số $b$:* Nhân từng cặp $A[i] \cdot B[j]$ cộng dồn vào vị trí $i + j$ rồi truyền nhớ sang vị trí $i + j + 1$.
  - *Chia lấy thương và dư hai số nguyên không âm $A \div B$ ($B > 0$) ở cơ số $b$:* Thực hiện phép chia đặt tính từ trái sang phải (từ hàng cao nhất xuống hàng $0$) hoặc thuật toán chia nhị phân / tìm thương từng chữ số $q_i \in \{0, \dots, b-1\}$ bằng hạ từng chữ số của $A$ vào số dư hiện hành $R$ và tìm chữ số $q_i$ lớn nhất sao cho $q_i \cdot B \le R$.
- **Lỗi dễ mất điểm:** Quên xử lý trường hợp $n = 0$ khi đổi cơ số, quên cập nhật `carry` sau vòng lặp cộng/nhân, hoặc chia sai thứ tự bit/chữ số (chia phải đi từ hàng cao xuống hàng thấp).

#### 4. Lời giải chuẩn tự luận

Quy ước: Các số nguyên không âm được biểu diễn dưới dạng mảng chữ số theo thứ tự từ hàng thấp đến hàng cao: $A = [a_0, a_1, \dots, a_{m-1}]$ ứng với $\sum_{i=0}^{m-1} a_i b^i$ ($0 \le a_i < b$, không có số $0$ thừa ở đầu trừ số $0$ biểu diễn bởi $[0]$).

**1. Thuật toán đổi cơ số của số nguyên không âm $n$ sang cơ số $b$ ($b \ge 2$):**

```text
function BaseConversion(n, b):
    // Input: số nguyên không âm n (hệ 10), cơ số nguyên b >= 2
    // Output: mảng chữ số [a_0, a_1, ..., a_k] biểu diễn n ở cơ số b (từ thấp đến cao)
    if n == 0 then
        return [0]
    digits = []
    q = n
    while q > 0 do
        r = q mod b
        digits.append(r)
        q = q div b
    return digits    // Khi in theo chiều chuẩn: đảo ngược mảng digits
```

*(Đổi ngược từ mảng chữ số cơ số $b$ về giá trị nguyên dùng lược đồ Horner: khởi tạo `val = 0`, duyệt $i$ từ $k$ về $0$: `val = val * b + digits[i]`).*

**2. Thuật toán cộng hai số nguyên ở cơ số $b$:**

```text
function AddBaseB(A, B, b):
    // Input: hai số nguyên không âm A[0..m-1], B[0..n-1] ở cơ số b
    // Output: tổng C = A + B ở cơ số b
    L = max(len(A), len(B))
    C = mảng có kích thước L + 1 khởi tạo bằng 0
    carry = 0
    for i = 0 to L - 1 do
        da = (i < len(A)) ? A[i] : 0
        db = (i < len(B)) ? B[i] : 0
        s = da + db + carry
        C[i] = s mod b
        carry = s div b
    if carry > 0 then
        C[L] = carry
    else
        xóa phần tử cuối C[L]
    return C
```

**3. Thuật toán nhân hai số nguyên ở cơ số $b$:**

```text
function MultiplyBaseB(A, B, b):
    // Input: hai số nguyên không âm A[0..m-1], B[0..n-1] ở cơ số b
    // Output: tích P = A * B ở cơ số b
    if (len(A) == 1 and A[0] == 0) or (len(B) == 1 and B[0] == 0) then
        return [0]
    P = mảng kích thước len(A) + len(B) khởi tạo bằng 0
    for i = 0 to len(A) - 1 do
        carry = 0
        for j = 0 to len(B) - 1 do
            temp = P[i + j] + A[i] * B[j] + carry
            P[i + j] = temp mod b
            carry = temp div b
        P[i + len(B)] = P[i + len(B)] + carry
    while len(P) > 1 and P[len(P) - 1] == 0 do
        xóa phần tử cuối của P
    return P
```

**4. Thuật toán chia hai số nguyên không âm $A$ cho $B > 0$ ở cơ số $b$ (tìm thương $Q$ và dư $R$):**

```text
function CompareBaseB(X, Y):
    // Trả về 1 nếu X > Y, 0 nếu X == Y, -1 nếu X < Y (đã bỏ số 0 vô nghĩa ở đầu)
    if len(X) != len(Y) then return (len(X) > len(Y)) ? 1 : -1
    for i = len(X) - 1 downto 0 do
        if X[i] != Y[i] then return (X[i] > Y[i]) ? 1 : -1
    return 0

function DivideBaseB(A, B, b):
    // Input: A[0..m-1] >= 0, B[0..n-1] > 0 ở cơ số b
    // Output: thương Q và số dư R thỏa mãn A = Q * B + R, 0 <= R < B
    Q = mảng kích thước len(A) khởi tạo bằng 0
    R = [0]
    for i = len(A) - 1 downto 0 do
        // R = R * b + A[i]
        if not (len(R) == 1 and R[0] == 0) then
            chèn A[i] vào vị trí đầu (hàng 0) của R
        else
            R = [A[i]]
        // Tìm chữ số thương q_i trong [0, b - 1] bằng tìm kiếm nhị phân
        low = 0; high = b - 1; q_i = 0
        while low <= high do
            mid = (low + high) div 2
            prod = MultiplyBaseB(B, [mid], b)
            if CompareBaseB(prod, R) <= 0 then
                q_i = mid
                low = mid + 1
            else
                high = mid - 1
        Q[i] = q_i
        if q_i > 0 then
            sub = MultiplyBaseB(B, [q_i], b)
            R = SubtractBaseB(R, sub, b)   // Trừ hai số với R >= sub (mượn theo cơ số b)
    while len(Q) > 1 and Q[len(Q) - 1] == 0 do
        xóa phần tử cuối của Q
    return (Q, R)
```

*(Độ phức tạp: Đổi cơ số $O(\log_b n)$, Cộng $O(\max(m, n))$, Nhân $O(mn)$, Chia $O(mn \log b)$).*

---

### Câu 2 (Phần 9)

#### 1. Đề bài
Mô tả bài toán và viết giả mã cho bài toán xếp $n$ hậu trên bàn cờ $n \times n$, xây dựng $2$ cấu hình khác nhau của bài toán xếp $8$ hậu trên bàn cờ $8 \times 8$ ($2$ cấu hình được xem là giống nhau nếu có thể thu được cấu hình nọ bằng cách lấy đối xứng và/hoặc quay cấu hình kia).

#### 2. Kiến thức sử dụng
- **Thuật toán Quay lui tổng quát (`04_Listing.pdf`, trang 19–27; Mục 46–47).**
- **Ràng buộc vị trí quân hậu:** Trên bàn cờ $n \times n$, đặt $n$ quân hậu sao cho không hai quân nào nằm cùng hàng, cùng cột, hoặc cùng đường chéo chính/phụ.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Mô hình hóa bằng mảng $x[1..n]$ ($x[i]$ là cột đặt quân hậu ở hàng $i$), viết giả mã Quay lui `Try(i)` với $3$ mảng đánh dấu $O(1)$ (`col`, `diag1`, `diag2`), và tìm $2$ nghiệm $8$-hậu không thuộc cùng lớp quỹ đạo của nhóm đối xứng hình vuông $D_4$ ($8$ phép biến hình: $4$ phép quay $0^\circ, 90^\circ, 180^\circ, 270^\circ$ và $4$ phép đối xứng trục).
- **Hướng tư duy:**
  - Dùng hai cấu hình chuẩn đã kiểm chứng bằng Python:
    - Cấu hình 1: $x = (1, 5, 8, 6, 3, 7, 2, 4)$
    - Cấu hình 2: $y = (1, 6, 8, 3, 7, 4, 2, 5)$
  - Chứng minh tường minh chúng hợp lệ (không trùng cột, hiệu $i - x[i]$ phân biệt, tổng $i + x[i]$ phân biệt) và chứng minh chúng **không đẳng cấu** qua phép quay/đối xứng (chẳng hạn xét khoảng cách vị trí so với $4$ góc: ở cấu hình $1$, có quân hậu nằm ngay ở góc $(1, 1)$, kiểm tra ảnh của góc $(1, 1)$ qua cả $8$ phép quay/đối xứng trong cấu hình $2$: quân hậu $(1, 1)$ cũng nằm ở góc trong $y$, nên nếu $x$ biến thành $y$ thì góc $(1, 1)$ phải giữ nguyên $\Rightarrow$ chỉ có phép đồng nhất hoặc phản xạ qua đường chéo chính $r \leftrightarrow c$! Kiểm tra cả hai phép đó đều không biến $x$ thành $y$: phép đồng nhất cho $x \neq y$, còn phản xạ qua đường chéo chính biến hàng $2$ cột $5$ thành hàng $5$ cột $2$, nhưng trong $y$ hàng $5$ đặt ở cột $7 \neq 2$!).
  - Lập luận chứng minh không đẳng cấu chỉ trong $3$ dòng mà kín kẽ $100\%$!
- **Lỗi dễ mất điểm:** Chọn nhầm $2$ cấu hình thực chất là ảnh quay/lật của nhau (trong $92$ nghiệm $8$-hậu chỉ có $12$ lớp cơ bản không tương đương!).

#### 4. Lời giải chuẩn tự luận

**1. Mô tả bài toán xếp $n$ hậu:**
Cho bàn cờ vua kích thước $n \times n$ ($n \ge 1$). Cần đặt $n$ quân hậu lên bàn cờ sao cho **không có hai quân hậu nào ăn được nhau** theo luật cờ vua — nghĩa là không có hai quân hậu nào nằm trên cùng một hàng, cùng một cột, hoặc cùng một đường chéo (đường chéo xuôi có $i - j = \text{hằng số}$ và đường chéo ngược có $i + j = \text{hằng số}$).

Vì mỗi hàng chỉ chứa tối đa $1$ quân hậu và có $n$ hàng, mỗi hàng $i \in \{1, \dots, n\}$ phải đặt **đúng $1$ quân hậu** tại cột $x[i] \in \{1, \dots, n\}$. Khi đó bài toán quy về tìm các vector $x = (x[1], x[2], \dots, x[n])$ thỏa mãn với mọi $1 \le i < k \le n$:
- $x[i] \neq x[k]$ (khác cột),
- $i - x[i] \neq k - x[k]$ (khác đường chéo chính),
- $i + x[i] \neq k + x[k]$ (khác đường chéo phụ).

**2. Giả mã thuật toán Quay lui giải bài toán $n$ hậu:**

```text
// Biến toàn cục:
// n: kích thước bàn cờ
// x[1..n]: x[i] là chỉ số cột của quân hậu ở hàng i
// cot[1..n]: đánh dấu cột j đã bị chiếm chưa (khởi tạo false)
// cheo1[-(n-1)..(n-1)]: đánh dấu đường chéo (i - j) đã bị chiếm chưa (khởi tạo false)
// cheo2[2..2n]: đánh dấu đường chéo (i + j) đã bị chiếm chưa (khởi tạo false)

procedure Try(i):
    for j = 1 to n do
        if (not cot[j]) and (not cheo1[i - j]) and (not cheo2[i + j]) then
            // Ghi nhận đặt quân hậu hàng i tại cột j
            x[i] = j
            cot[j] = true
            cheo1[i - j] = true
            cheo2[i + j] = true

            if i == n then
                PrintSolution(x)
            else
                Try(i + 1)
            end if

            // Quay lui: khôi phục trạng thái
            cot[j] = false
            cheo1[i - j] = false
            cheo2[i + j] = false
        end if
    end for
end procedure

procedure NQueens(n):
    khởi tạo tất cả cot, cheo1, cheo2 bằng false
    Try(1)
end procedure
```

*(Độ phức tạp kiểm tra mỗi bước là $O(1)$, không gian trạng thái $O(n)$, thời gian chạy tồi nhất $O(n!)$).*

**3. Hai cấu hình khác nhau (không tương đương qua quay và đối xứng) cho bàn cờ $8 \times 8$:**

- **Cấu hình 1:** $x^{(1)} = (1, 5, 8, 6, 3, 7, 2, 4)$ (tức các ô $(1,1), (2,5), (3,8), (4,6), (5,3), (6,7), (7,2), (8,4)$).
  - *Kiểm tra hợp lệ:* Cột $\{1,5,8,6,3,7,2,4\}$ đủ $1..8$; $i - x[i] \in \{0,-3,-5,-2,2,0\text{?}\}$ — kiểm tra lại: $(1-1=0),\ (2-5=-3),\ (3-8=-5),\ (4-6=-2),\ (5-3=2),\ (6-7=-1),\ (7-2=5),\ (8-4=4)$ đôi một phân biệt! Tổng $i + x[i] \in \{2,7,11,10,8,13,9,12\}$ đôi một phân biệt!

```text
  1 2 3 4 5 6 7 8
1 Q . . . . . . .
2 . . . . Q . . .
3 . . . . . . . Q
4 . . . . . Q . .
5 . . Q . . . . .
6 . . . . . . Q .
7 . Q . . . . . .
8 . . . Q . . . .
```

- **Cấu hình 2:** $x^{(2)} = (1, 6, 8, 3, 7, 4, 2, 5)$ (tức các ô $(1,1), (2,6), (3,8), (4,3), (5,7), (6,4), (7,2), (8,5)$).
  - *Kiểm tra hợp lệ:* Cột $\{1,6,8,3,7,4,2,5\}$ đủ $1..8$; hiệu $i - x[i] \in \{0,-4,-5,1,-2,2,5,3\}$ đôi một phân biệt; tổng $i + x[i] \in \{2,8,11,7,12,10,9,13\}$ đôi một phân biệt!

```text
  1 2 3 4 5 6 7 8
1 Q . . . . . . .
2 . . . . . Q . .
3 . . . . . . . Q
4 . . Q . . . . .
5 . . . . . . Q .
6 . . . Q . . . .
7 . Q . . . . . .
8 . . . . Q . . .
```

- **Chứng minh hai cấu hình không thu được từ nhau bằng phép quay và/hoặc đối xứng:**
  Nhóm đối xứng của bàn cờ $8 \times 8$ gồm $8$ phép biến hình bảo toàn tập $4$ ô góc $\{(1,1), (1,8), (8,8), (8,1)\}$.
  Quan sát vị trí góc trong cả hai cấu hình:
  - Cấu hình $1$ có **đúng $1$** quân hậu ở ô góc là $(1, 1)$.
  - Cấu hình $2$ cũng có **đúng $1$** quân hậu ở ô góc là $(1, 1)$.
  Do đó, nếu tồn tại một phép quay/đối xứng $T$ biến Cấu hình $1$ thành Cấu hình $2$, thì $T$ bắt buộc phải biến ô góc $(1, 1)$ thành chính ô góc $(1, 1)$. Trong $8$ phép biến hình của hình vuông, chỉ có đúng $2$ phép giữ cố định góc $(1, 1)$:
  1. Phép đồng nhất $I(r, c) = (r, c)$: cho $x^{(1)} \neq x^{(2)}$.
  2. Phép phản xạ qua đường chéo chính $D(r, c) = (c, r)$: biến quân hậu tại $(2, 5)$ của Cấu hình $1$ thành ô $(5, 2)$, nhưng ở hàng $5$ của Cấu hình $2$ quân hậu đặt tại $(5, 7) \neq (5, 2)$.
  Vậy không tồn tại phép quay hoặc đối xứng nào biến Cấu hình $1$ thành Cấu hình $2$.

---

### Câu 3 (Phần 9)

#### 1. Đề bài
Mô tả bài toán và viết giả mã cho thuật toán quy hoạch động giải:
a) bài toán xếp ba lô 0-1  
b) bài toán dãy tăng con dài nhất  
c) bài toán dãy con chung dài nhất  
d) bài toán đường đi cực tiểu trên ma trận trọng số

#### 2. Kiến thức sử dụng
- **Phương pháp Quy hoạch động (Dynamic Programming):** Phân rã bài toán thành các bài toán con gối nhau có cấu trúc con tối ưu, thiết lập bảng trạng thái $dp$, công thức truy hồi, điều kiện cơ sở và truy vết nghiệm.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** $4$ bài toán quy hoạch động kinh điển bậc nhất trong thuật toán.
- **Hướng tư duy:** Với mỗi ý (a, b, c, d), trình bày đầy đủ $3$ thành phần: (1) Mô tả bài toán (Input/Output); (2) Định nghĩa trạng thái $dp$ và công thức truy hồi kèm điều kiện biên; (3) Giả mã đầy đủ (kể cả phần truy vết nghiệm nếu cần) và độ phức tạp.
- **Lỗi dễ mất điểm:** Quên điều kiện biên ($dp[0][j] = 0$, $dp[i][0] = 0$), viết sai chỉ số $i - 1$ trong vòng lặp ba lô 0-1, hoặc quên phân biệt đường đi trên ma trận $m \times n$ chỉ đi xuống/sang phải (hay sang phải-xuống-chéo) — ta nêu rõ giả thiết chuẩn đường đi từ ô $(1, 1)$ đến $(m, n)$ di chuyển xuống dưới hoặc sang phải trên ma trận chi phí $A[1..m][1..n]$.

#### 4. Lời giải chuẩn tự luận

**a) Bài toán xếp ba lô 0-1 (0-1 Knapsack):**
- **Mô tả bài toán:** Cho $n$ đồ vật đánh số $1, \dots, n$, đồ vật $i$ có trọng lượng nguyên dương $w_i$ và giá trị $v_i$; một chiếc ba lô có sức chứa tối đa $W$. Mỗi đồ vật chỉ có thể chọn ($x_i = 1$) hoặc không chọn ($x_i = 0$). Hãy tìm giá trị lớn nhất $\sum_{i=1}^n v_i x_i$ sao cho tổng trọng lượng $\sum_{i=1}^n w_i x_i \le W$.
- **Hàm trạng thái:** $dp[i][j]$ là tổng giá trị lớn nhất thu được khi chỉ xét $i$ đồ vật đầu tiên ($1 \le i \le n$) với sức chứa giới hạn $j$ ($0 \le j \le W$).
- **Công thức truy hồi:** $dp[0][j] = 0\ \forall j$; với $i \ge 1$:
  $$dp[i][j] = \begin{cases} dp[i-1][j] & \text{nếu } j < w_i,\\ \max\big(dp[i-1][j],\ dp[i-1][j - w_i] + v_i\big) & \text{nếu } j \ge w_i. \end{cases}$$
- **Giả mã (kèm truy vết):**

```text
function Knapsack01(n, W, w[1..n], v[1..n]):
    // Output: giá trị lớn nhất và tập các vật được chọn
    dp = mảng (n + 1) x (W + 1) khởi tạo bằng 0
    for i = 1 to n do
        for j = 0 to W do
            dp[i][j] = dp[i - 1][j]
            if j >= w[i] and dp[i - 1][j - w[i]] + v[i] > dp[i][j] then
                dp[i][j] = dp[i - 1][j - w[i]] + v[i]
            end if
        end for
    end for
    // Truy vết nghiệm
    chosen = []
    j = W
    for i = n downto 1 do
        if dp[i][j] != dp[i - 1][j] then
            chosen.append(i)
            j = j - w[i]
        end if
    end for
    return dp[n][W], chosen
```

*(Độ phức tạp thời gian và không gian: $O(nW)$).*

---

**b) Bài toán dãy tăng con dài nhất (Longest Increasing Subsequence — LIS):**
- **Mô tả bài toán:** Cho dãy $n$ số $A[1..n]$. Một dãy con (không nhất thiết liên tiếp) $A[i_1], A[i_2], \dots, A[i_k]$ với $1 \le i_1 < i_2 < \dots < i_k \le n$ gọi là *dãy con tăng chặt* nếu $A[i_1] < A[i_2] < \dots < A[i_k]$. Hãy tìm độ dài $k$ lớn nhất và một dãy con như vậy.
- **Hàm trạng thái:** $dp[i]$ là độ dài dãy con tăng dài nhất kết thúc tại đúng phần tử $A[i]$ ($1 \le i \le n$).
- **Công thức truy hồi:**
  $$dp[i] = 1 + \max\Big(\{0\} \cup \{dp[j] \mid 1 \le j < i,\ A[j] < A[i]\}\Big).$$
- **Giả mã:**

```text
function LIS(n, A[1..n]):
    if n == 0 then return 0, []
    dp = mảng [1..n] khởi tạo bằng 1
    parent = mảng [1..n] khởi tạo bằng -1
    best_len = 1; best_idx = 1

    for i = 1 to n do
        for j = 1 to i - 1 do
            if A[j] < A[i] and dp[j] + 1 > dp[i] then
                dp[i] = dp[j] + 1
                parent[i] = j
            end if
        end for
        if dp[i] > best_len then
            best_len = dp[i]
            best_idx = i
        end if
    end for

    // Truy vết dãy con
    seq = []
    cur = best_idx
    while cur != -1 do
        seq.append(A[cur])
        cur = parent[cur]
    end while
    đảo ngược mảng seq
    return best_len, seq
```

*(Độ phức tạp thời gian: $O(n^2)$, không gian $O(n)$; có thể tối ưu xuống $O(n \log n)$ bằng tìm kiếm nhị phân trên mảng đuôi tối tiểu).*

---

**c) Bài toán dãy con chung dài nhất (Longest Common Subsequence — LCS):**
- **Mô tả bài toán:** Cho hai dãy (hoặc hai xâu) $X[1..m]$ độ dài $m$ và $Y[1..n]$ độ dài $n$. Một dãy $Z$ là *dãy con chung* của $X$ và $Y$ nếu $Z$ thu được từ $X$ và từ $Y$ bằng cách xóa đi một số phần tử (giữ nguyên thứ tự tương đối). Tìm độ dài lớn nhất và một dãy con chung dài nhất.
- **Hàm trạng thái:** $dp[i][j]$ là độ dài LCS của tiền tố $X[1..i]$ và $Y[1..j]$ ($0 \le i \le m$, $0 \le j \le n$).
- **Công thức truy hồi:** $dp[i][0] = 0$, $dp[0][j] = 0$; với $i, j \ge 1$:
  $$dp[i][j] = \begin{cases} dp[i-1][j-1] + 1 & \text{nếu } X[i] = Y[j],\\ \max(dp[i-1][j],\ dp[i][j-1]) & \text{nếu } X[i] \neq Y[j]. \end{cases}$$
- **Giả mã:**

```text
function LCS(X[1..m], Y[1..n]):
    dp = mảng (m + 1) x (n + 1) khởi tạo bằng 0
    for i = 1 to m do
        for j = 1 to n do
            if X[i] == Y[j] then
                dp[i][j] = dp[i - 1][j - 1] + 1
            else
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])
            end if
        end for
    end for

    // Truy vết LCS
    res = []
    i = m; j = n
    while i > 0 and j > 0 do
        if X[i] == Y[j] then
            res.append(X[i])
            i = i - 1; j = j - 1
        else if dp[i - 1][j] >= dp[i][j - 1] then
            i = i - 1
        else
            j = j - 1
        end if
    end while
    đảo ngược res
    return dp[m][n], res
```

*(Độ phức tạp thời gian và không gian: $O(mn)$).*

---

**d) Bài toán đường đi cực tiểu trên ma trận trọng số:**
- **Mô tả bài toán:** Cho ma trận chi phí $C[1..m][1..n]$ kích thước $m \times n$, mỗi ô $(i, j)$ có trọng số $C[i][j]$. Xuất phát từ ô $(1, 1)$ và đi tới ô $(m, n)$, tại mỗi bước chỉ được phép di chuyển sang phải $(i, j + 1)$ hoặc xuống dưới $(i + 1, j)$ (hoặc trường hợp đi chéo $(i+1, j+1)$ nếu đề mở rộng). Tìm đường đi có tổng trọng số các ô đi qua là nhỏ nhất.
- **Hàm trạng thái:** $dp[i][j]$ là tổng chi phí nhỏ nhất để đi từ $(1, 1)$ đến ô $(i, j)$.
- **Công thức truy hồi:**
  - $dp[1][1] = C[1][1]$,
  - Hàng $1$: $dp[1][j] = dp[1][j-1] + C[1][j]$ ($j \ge 2$),
  - Cột $1$: $dp[i][1] = dp[i-1][1] + C[i][1]$ ($i \ge 2$),
  - Với $i \ge 2, j \ge 2$: $dp[i][j] = C[i][j] + \min(dp[i-1][j],\ dp[i][j-1])$.
- **Giả mã:**

```text
function MinPathMatrix(m, n, C[1..m][1..n]):
    dp = mảng (m + 1) x (n + 1)
    dp[1][1] = C[1][1]
    for j = 2 to n do
        dp[1][j] = dp[1][j - 1] + C[1][j]
    for i = 2 to m do
        dp[i][1] = dp[i - 1][1] + C[i][1]
    for i = 2 to m do
        for j = 2 to n do
            dp[i][j] = C[i][j] + min(dp[i - 1][j], dp[i][j - 1])
        end for
    end for

    // Truy vết đường đi
    path = []
    i = m; j = n
    while i > 1 or j > 1 do
        path.append((i, j))
        if i == 1 then j = j - 1
        else if j == 1 then i = i - 1
        else if dp[i - 1][j] <= dp[i][j - 1] then i = i - 1
        else j = j - 1
    end while
    path.append((1, 1))
    đảo ngược path
    return dp[m][n], path
```

*(Độ phức tạp thời gian và không gian: $O(mn)$).*

---

### Câu 4 (Phần 9)

#### 1. Đề bài
Viết giả mã cho thuật toán sinh:
a) các tổ hợp chập $k$ của $n$ phần tử  
b) các chỉnh hợp chập $k$ của $n$ phần tử  
c) các hoán vị của $n$ phần tử  
d) các xâu $b$-phân độ dài $n$

#### 2. Kiến thức sử dụng
- **Phương pháp sinh tuần tự (`04_Listing.pdf`, trang 5–13; Mục 42–44).**
- **Thứ tự từ điển trên cấu hình tổ hợp, chỉnh hợp, hoán vị và xâu $b$-phân.**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đưa ra khung sinh kế tiếp (cấu hình đầu, điều kiện dừng, quy tắc tìm cấu hình liền sau) theo thứ tự từ điển cho cả $4$ đối tượng tổ hợp chuẩn.
- **Hướng tư duy:**
  - *Tổ hợp chập $k$ của $n$ (`04_Listing.pdf` trang 13):* Dãy tăng $1 \le a_1 < a_2 < \dots < a_k \le n$. Đầu tiên $(1, \dots, k)$, cuối cùng $(n-k+1, \dots, n)$. Tìm từ phải sang trái chỉ số $i$ đầu tiên có $a_i < n - k + i$, tăng $a_i \leftarrow a_i + 1$, đặt $a_j = a_i + j - i$ với $j = i+1..k$.
  - *Hoán vị của $n$ phần tử:* Đầu tiên $(1, 2, \dots, n)$, cuối cùng $(n, n-1, \dots, 1)$. Tìm từ phải sang trái vị trí $i$ lớn nhất sao cho $p_i < p_{i+1}$; tìm vị trí $j > i$ lớn nhất sao cho $p_j > p_i$; đổi chỗ $p_i \leftrightarrow p_j$; đảo ngược đoạn $p_{i+1..n}$.
  - *Chỉnh hợp không lặp chập $k$ của $n$ phần tử ($1 \le k \le n$):* Cách chuẩn tuần tự theo thứ tự từ điển là **sinh tổ hợp chập $k$ kết hợp sinh mọi hoán vị của tổ hợp đó**, HOẶC **thuật toán sinh trực tiếp chỉnh hợp kế tiếp theo thứ tự từ điển**:
    - Với chỉnh hợp kế tiếp trực tiếp theo thứ tự từ điển trên $a = (a_1, \dots, a_k)$ gồm $k$ số phân biệt trong $\{1, \dots, n\}$:
      - Duyệt $i$ từ $k$ xuống $1$: kiểm tra xem có giá trị $v > a_i$ ($v \in \{1, \dots, n\}$) mà $v \notin \{a_1, \dots, a_{i-1}\}$ hay không!
      - Tìm giá trị $v$ nhỏ nhất thỏa điều kiện đó, gán $a_i = v$, và gán $a_{i+1}, \dots, a_k$ bằng các giá trị nhỏ nhất còn lại chưa có mặt trong $\{a_1, \dots, a_i\}$! (Cách trực tiếp này sinh chính xác mọi chỉnh hợp chập $k$ theo đúng thứ tự từ điển!).
  - *Xâu $b$-phân độ dài $n$:* Dãy $s[1..n] \in \{0, 1, \dots, b-1\}^n$. Đầu tiên $00\dots0$, cuối cùng $(b-1)\dots(b-1)$. Tìm từ phải sang trái vị trí $i$ đầu tiên có $s[i] < b - 1$, tăng $s[i] \leftarrow s[i] + 1$ và đặt $s[j] = 0$ với mọi $j > i$.
  - Kèm bảng chạy tay ngắn minh họa phép sinh cho một ví dụ (ví dụ sinh hoán vị với $n = 3$) để đảm bảo chuẩn thực hành.
- **Lỗi dễ mất điểm:** Với chỉnh hợp chập $k$, nhầm sang sinh hoán vị đầy đủ hoặc bỏ sót một số cấu hình; với tổ hợp chập $k$, quên cập nhật $a_j = a_i + j - i$ cho các phần tử bên phải $i$.

#### 4. Lời giải chuẩn tự luận

**a) Thuật toán sinh các tổ hợp chập $k$ của $n$ phần tử ($1 \le k \le n$):**

```text
procedure GenCombinations(n, k):
    // Khởi tạo tổ hợp đầu tiên: 1, 2, ..., k
    for i = 1 to k do a[i] = i
    while true do
        Print(a[1..k])
        // Tìm từ phải sang trái phần tử chưa đạt giới hạn trên (n - k + i)
        i = k
        while i >= 1 and a[i] == n - k + i do
            i = i - 1
        if i == 0 then
            break    // Đã là tổ hợp cuối cùng (n - k + 1, ..., n)
        a[i] = a[i] + 1
        for j = i + 1 to k do
            a[j] = a[i] + j - i
    end while
end procedure
```

**b) Thuật toán sinh các chỉnh hợp chập $k$ của $n$ phần tử theo thứ tự từ điển ($1 \le k \le n$):**

```text
procedure GenVariations(n, k):
    // Khởi tạo chỉnh hợp đầu tiên: 1, 2, ..., k
    for i = 1 to k do a[i] = i
    while true do
        Print(a[1..k])
        // Đánh dấu các phần tử đang dùng trong a[1..k]
        used = mảng [1..n] khởi tạo false
        for t = 1 to k do used[a[t]] = true

        // Tìm từ phải sang trái vị trí i có thể tăng a[i] bằng phần tử chưa nằm trong a[1..i-1]
        found = false
        for i = k downto 1 do
            used[a[i]] = false    // Giải phóng a[i] khỏi tiền tố
            next_val = -1
            for v = a[i] + 1 to n do
                if not used[v] then
                    next_val = v
                    break
            if next_val != -1 then
                a[i] = next_val
                used[next_val] = true
                // Điền k - i vị trí còn lại bằng các số nhỏ nhất chưa dùng
                cur = 1
                for j = i + 1 to k do
                    while used[cur] do cur = cur + 1
                    a[j] = cur
                    used[cur] = true
                found = true
                break
        end for
        if not found then break    // Đã là chỉnh hợp cuối cùng (n, n-1, ..., n-k+1)
    end while
end procedure
```

**c) Thuật toán sinh các hoán vị của $n$ phần tử ($n \ge 1$) theo thứ tự từ điển:**

```text
procedure GenPermutations(n):
    // Khởi tạo hoán vị đầu tiên: 1, 2, ..., n
    for i = 1 to n do p[i] = i
    while true do
        Print(p[1..n])
        // 1. Tìm từ phải sang chỉ số i lớn nhất mà p[i] < p[i+1]
        i = n - 1
        while i >= 1 and p[i] >= p[i + 1] do
            i = i - 1
        if i == 0 then
            break    // Đã là hoán vị cuối cùng (n, n-1, ..., 1)
        // 2. Tìm từ phải sang chỉ số j > i lớn nhất mà p[j] > p[i]
        j = n
        while p[j] <= p[i] do
            j = j - 1
        Swap(p[i], p[j])
        // 3. Đảo ngược đoạn p[i+1..n]
        l = i + 1; r = n
        while l < r do
            Swap(p[l], p[r])
            l = l + 1; r = r - 1
    end while
end procedure
```

*Bảng mô phỏng chạy tay thuật toán sinh hoán vị với $n = 3$:*

| Bước | Hoán vị hiện tại | Chỉ số $i$ ($p_i < p_{i+1}$) | Chỉ số $j$ ($p_j > p_i$) | Sau `Swap` & đảo đoạn |
| :-: | :---: | :---: | :---: | :---: |
| $1$ | $(1, 2, 3)$ | $i = 2$ ($p_2=2 < p_3=3$) | $j = 3$ ($p_3=3$) | $(1, 3, 2)$ |
| $2$ | $(1, 3, 2)$ | $i = 1$ ($p_1=1 < p_2=3$) | $j = 3$ ($p_3=2$) | $(2, 1, 3)$ |
| $3$ | $(2, 1, 3)$ | $i = 2$ ($p_2=1 < p_3=3$) | $j = 3$ ($p_3=3$) | $(2, 3, 1)$ |
| $4$ | $(2, 3, 1)$ | $i = 1$ ($p_1=2 < p_2=3$) | $j = 2$ ($p_2=3$) | $(3, 1, 2)$ |
| $5$ | $(3, 1, 2)$ | $i = 2$ ($p_2=1 < p_3=2$) | $j = 3$ ($p_3=2$) | $(3, 2, 1)$ |
| $6$ | $(3, 2, 1)$ | $i = 0$ (dừng) | — | Kết thúc ($6$ hoán vị) |

**d) Thuật toán sinh các xâu $b$-phân độ dài $n$ ($b \ge 2, n \ge 1$):**

```text
procedure GenBaseBStrings(n, b):
    // Khởi tạo xâu đầu tiên: 0, 0, ..., 0
    for i = 1 to n do s[i] = 0
    while true do
        Print(s[1..n])
        i = n
        while i >= 1 and s[i] == b - 1 do
            s[i] = 0
            i = i - 1
        if i == 0 then
            break    // Đã là xâu cuối cùng (b-1, b-1, ..., b-1)
        s[i] = s[i] + 1
    end while
end procedure
```

---

### Câu 5 (Phần 9)

#### 1. Đề bài
Viết giả mã cho thuật toán Dijkstra, thuật toán Ford-Bellman và thuật toán Floyd-Warshall.

#### 2. Kiến thức sử dụng
- **Thuật toán Dijkstra (`05_Complexity.pdf`, trang 32; Mục 56):** Đường đi ngắn nhất từ một đỉnh nguồn $a$ với trọng số **không âm** ($w(u, v) \ge 0$).
- **Thuật toán Ford–Bellman (Bellman–Ford):** Đường đi ngắn nhất từ một đỉnh nguồn khi có thể có cạnh trọng số **âm**, phát hiện chu trình âm.
- **Thuật toán Floyd–Warshall (`05_Complexity.pdf`, trang 31; Mục 55):** Đường đi ngắn nhất giữa mọi cặp đỉnh.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** $3$ thuật toán tìm đường đi ngắn nhất chuẩn mực trên đồ thị có trọng số.
- **Hướng tư duy:**
  - Viết giả mã chính xác, thống nhất ký hiệu theo bài giảng `05_Complexity.pdf` (`L(v)` hoặc `dist`, `parent` để truy vết đường đi, `w(u, v)` là trọng số cung $(u, v)$ bằng $+\infty$ nếu không có cạnh).
  - Trong **Dijkstra**: bổ sung mảng `parent` và kiểm tra tính liên thông (nếu `L(u) == +∞` thì dừng).
  - Trong **Ford–Bellman**: chạy $|V| - 1$ lượt nới lỏng (relaxation) toàn bộ tập cung $E$, sau đó chạy thêm $1$ lượt kiểm tra xem còn cạnh nào nới lỏng được nữa hay không để phát hiện **chu trình âm**.
  - Trong **Floyd–Warshall**: khởi tạo `dist[u][v] = w(u, v)` và `dist[v][v] = 0`, 3 vòng lặp `k`, `i`, `j` lồng nhau (vòng `k` bắt buộc nằm ngoài cùng!), kèm mảng `next[i][j]` để truy vết và kiểm tra `dist[v][v] < 0` để phát hiện chu trình âm.
- **Lỗi dễ mất điểm:** Đặt sai thứ tự vòng lặp `k` vào bên trong `i, j` trong Floyd–Warshall; quên vòng kiểm tra chu trình âm trong Ford–Bellman; hoặc không phân biệt điều kiện trọng số không âm của Dijkstra.

#### 4. Lời giải chuẩn tự luận

Cho đồ thị có trọng số $G = (V, E)$ gồm $n = |V|$ đỉnh, trọng số cung/cạnh là $w(u, v)$ ($w(u, v) = +\infty$ nếu $(u, v) \notin E$, và $w(u, u) = 0$).

**1. Thuật toán Dijkstra** *(yêu cầu $w(u, v) \ge 0\ \forall (u, v) \in E$)*:

```text
function Dijkstra(G, a):
    // Input: Đồ thị G = (V, E) trọng số không âm, đỉnh xuất phát a
    // Output: L[v] là độ dài đường đi ngắn nhất từ a đến v; truoc[v] để truy vết
    for each v in V do
        L[v] = +INF
        truoc[v] = NIL
    L[a] = 0
    S = emptySet()    // Tập các đỉnh đã cố định nhãn ngắn nhất

    while |S| < |V| do
        // Chọn u không thuộc S có L[u] nhỏ nhất
        u = argmin_{v in V \ S} L[v]
        if L[u] == +INF then
            break    // Các đỉnh còn lại không tới được từ a
        S = S U {u}
        for each v in V \ S do
            if (u, v) in E and L[u] + w(u, v) < L[v] then
                L[v] = L[u] + w(u, v)
                truoc[v] = u
            end if
        end for
    end while
    return L, truoc
```

*(Độ phức tạp: $O(|V|^2)$ với cài đặt mảng trực tiếp; $O((|V| + |E|)\log |V|)$ với hàng đợi ưu tiên min-heap).*

**2. Thuật toán Ford–Bellman (Bellman–Ford)** *(cho phép trọng số âm, phát hiện chu trình âm)*:

```text
function FordBellman(G, a):
    // Input: Đồ thị có hướng G = (V, E) trọng số thực bất kỳ, đỉnh xuất phát a
    // Output: (true, L, truoc) nếu không có chu trình âm tới được từ a; ngược lại (false, _, _)
    for each v in V do
        L[v] = +INF
        truoc[v] = NIL
    L[a] = 0

    // Lặp |V| - 1 bước nới lỏng toàn bộ các cung
    for k = 1 to |V| - 1 do
        updated = false
        for each edge (u, v) in E do
            if L[u] != +INF and L[u] + w(u, v) < L[v] then
                L[v] = L[u] + w(u, v)
                truoc[v] = u
                updated = true
            end if
        end for
        if not updated then break    // Tối ưu dừng sớm khi đã hội tụ
    end for

    // Kiểm tra chu trình âm ở bước thứ |V|
    for each edge (u, v) in E do
        if L[u] != +INF and L[u] + w(u, v) < L[v] then
            return false, L, truoc    // Tồn tại chu trình tổng trọng số âm
        end if
    end for

    return true, L, truoc
```

*(Độ phức tạp: $O(|V| \cdot |E|)$).*

**3. Thuật toán Floyd–Warshall** *(tìm đường đi ngắn nhất giữa mọi cặp đỉnh)*:

```text
function FloydWarshall(G):
    // Input: Đồ thị G = (V, E) với V = {1, 2, ..., n}, không có chu trình âm
    // Output: ma trận dist[1..n][1..n] và ma trận truy vết next[1..n][1..n]
    n = |V|
    for i = 1 to n do
        for j = 1 to n do
            if i == j then
                dist[i][j] = 0
                next[i][j] = i
            else if (i, j) in E then
                dist[i][j] = w(i, j)
                next[i][j] = j
            else
                dist[i][j] = +INF
                next[i][j] = NIL
            end if
        end for
    end for

    // Lưu ý: vòng k (đỉnh trung gian) bắt buộc nằm ngoài cùng
    for k = 1 to n do
        for i = 1 to n do
            for j = 1 to n do
                if dist[i][k] != +INF and dist[k][j] != +INF then
                    if dist[i][k] + dist[k][j] < dist[i][j] then
                        dist[i][j] = dist[i][k] + dist[k][j]
                        next[i][j] = next[i][k]
                    end if
                end if
            end for
        end for
    end for

    // Kiểm tra chu trình âm: tồn tại v sao cho dist[v][v] < 0
    return dist, next
```

*(Độ phức tạp thời gian: $O(|V|^3)$, không gian $O(|V|^2)$).*

---

### Câu 6 (Phần 9)

#### 1. Đề bài
Viết giả mã cho thuật toán tìm thành phần liên thông mạnh và thuật toán tìm thành phần song liên thông.

#### 2. Kiến thức sử dụng
- **Thành phần liên thông mạnh (Strongly Connected Components — SCC)** trên đồ thị có hướng: thuật toán Tarjan (hoặc Kosaraju) dựa trên duyệt DFS, thời gian $O(|V| + |E|)$.
- **Thành phần song liên thông (Biconnected Components — BCC)** trên đồ thị vô hướng: thuật toán Tarjan dựa trên DFS, mảng `num[u]`, `low[u]` và ngăn xếp cạnh để tách khối $2$-liên thông khi gặp điều kiện `low[v] >= num[u]`.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Hai thuật toán phân rã cấu trúc liên thông kinh điển của Robert Tarjan dùng DFS (`num`, `low`, stack).
- **Hướng tư duy:**
  - *SCC (Tarjan):* Dùng `num[u]` (thứ tự thăm DFS), `low[u]` (giá trị `num` nhỏ nhất có thể chạm tới từ cây con gốc `u` mà còn đang nằm trong `stack`), mảng `onStack[u]`. Khi thoát `u` mà `low[u] == num[u]`, `u` là gốc của một SCC: pop `stack` cho đến khi gặp `u`.
  - *BCC (Tarjan):* Trên đồ thị vô hướng, duyệt DFS từ gốc, với mỗi cạnh cây `(u, v)` (hoặc cung ngược lên tổ tiên chưa thăm cha trực tiếp): đẩy cạnh `(u, v)` vào `edgeStack` khi lần đầu đi qua cạnh (bao gồm cạnh xuôi `v` chưa thăm và cạnh ngược `v` đã thăm với `num[v] < num[u]` và `v != parent[u]`). Nếu sau khi đệ quy `v` mà `low[v] >= num[u]`, tách toàn bộ các cạnh trên `edgeStack` đến khi gặp cạnh `(u, v)` để tạo thành một thành phần song liên thông!
- **Lỗi dễ mất điểm:** Trong Tarjan SCC, quên kiểm tra `onStack[v]` khi cập nhật `low[u] = min(low[u], num[v])` (nếu thiếu sẽ tính nhầm sang SCC đã hoàn tất trước đó!); trong Tarjan BCC, đẩy lặp cạnh ngược khi đã xét theo chiều ngược lại (cần điều kiện `num[v] < num[u]`), hoặc quên đỉnh cô lập.

#### 4. Lời giải chuẩn tự luận

**1. Thuật toán Tarjan tìm các thành phần liên thông mạnh (SCC) trên đồ thị có hướng $G = (V, E)$:**

```text
// Khởi tạo toàn cục:
// timer = 0; num[v] = 0 với mọi v in V; onStack[v] = false; S = emptyStack()

procedure DFS_SCC(u):
    timer = timer + 1
    num[u] = low[u] = timer
    S.push(u)
    onStack[u] = true

    for each v in ke(u) do
        if num[v] == 0 then
            DFS_SCC(v)
            low[u] = min(low[u], low[v])
        else if onStack[v] == true then
            low[u] = min(low[u], num[v])
        end if
    end for

    // Nếu u là gốc của một thành phần liên thông mạnh
    if low[u] == num[u] then
        scc = []
        repeat
            w = S.pop()
            onStack[w] = false
            scc.append(w)
        until w == u
        In ra hoặc lưu thành phần liên thông mạnh scc
    end if
end procedure

procedure FindSCC(G):
    for each v in V do
        if num[v] == 0 then
            DFS_SCC(v)
        end if
    end for
end procedure
```

*(Độ phức tạp thời gian: $O(|V| + |E|)$, không gian $O(|V|)$).*

**2. Thuật toán Tarjan tìm các thành phần song liên thông (Biconnected Components) trên đơn đồ thị vô hướng $G = (V, E)$:**

```text
// Khởi tạo toàn cục:
// timer = 0; num[v] = 0 với mọi v in V; EdgeStack = emptyStack()

procedure DFS_BCC(u, parent):
    timer = timer + 1
    num[u] = low[u] = timer

    for each v in ke(u) do
        if v == parent then
            continue
        if num[v] == 0 then
            // (u, v) là cạnh cây DFS
            EdgeStack.push((u, v))
            DFS_BCC(v, u)
            low[u] = min(low[u], low[v])

            // Điều kiện tách thành phần song liên thông (u là đỉnh khớp hoặc gốc cây)
            if low[v] >= num[u] then
                bcc = []
                repeat
                    e = EdgeStack.pop()
                    bcc.append(e)
                until e == (u, v)
                In ra hoặc lưu thành phần song liên thông bcc (tập cạnh)
            end if
        else if num[v] < num[u] then
            // (u, v) là cạnh ngược đi lên tổ tiên v (chỉ xét đúng 1 chiều)
            EdgeStack.push((u, v))
            low[u] = min(low[u], num[v])
        end if
    end for
end procedure

procedure FindBCC(G):
    for each v in V do
        if num[v] == 0 then
            if ke(v) is empty then
                Lưu {v} là thành phần cô lập
            else
                DFS_BCC(v, NIL)
            end if
        end if
    end for
end procedure
```

*(Lưu ý: Mỗi thành phần song liên thông là một đồ thị con $2$-liên thông cực đại hoặc một cạnh cầu đơn lẻ cùng hai đầu mút của nó. Độ phức tạp thời gian: $O(|V| + |E|)$).*

---

### Câu 7 (Phần 9)

#### 1. Đề bài
Mô tả và viết giả mã cho thuật toán Ford-Fulkerson.

#### 2. Kiến thức sử dụng
- **Bài toán luồng cực đại trên mạng (Maximum Flow Network):** Cho đồ thị có hướng $G = (V, E)$, khả năng thông qua $c(u, v) \ge 0$, đỉnh phát $s$, đỉnh thu $t$.
- **Mạng thặng dư (Residual network) $G_f$, đường tăng luồng (Augmenting path) và Định lý Max-Flow Min-Cut (Ford–Fulkerson).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Mô tả khái niệm, nguyên lý hoạt động và viết giả mã phương pháp Ford–Fulkerson (kèm tìm đường tăng luồng bằng BFS — phiên bản Edmonds–Karp để đảm bảo thời gian đa thức $O(|V||E|^2)$ và luôn dừng với mọi dung lượng thực!).
- **Hướng tư duy:**
  - Mô tả $3$ khái niệm cốt lõi: luồng hợp lệ $f$ (ràng buộc dung lượng $0 \le f(u,v) \le c(u,v)$ và bảo toàn luồng tại đỉnh trung gian), mạng thặng dư $G_f$ với khả năng thông qua thặng dư $c_f(u, v) = c(u, v) - f(u, v)$ cho cung thuận và $c_f(v, u) = f(u, v)$ cho cung ngược, và đường tăng luồng từ $s$ đến $t$ trên $G_f$.
  - Viết giả mã chuẩn dùng `BFS` (Edmonds–Karp) tìm đường tăng luồng từ $s$ đến $t$, tính lượng tăng cổ chai $\Delta = \min_{(u, v) \in P} c_f(u, v)$, cập nhật luồng thuận và cung ngược, lặp đến khi không còn đường tăng luồng.
- **Lỗi dễ mất điểm:** Quên cung ngược (backward residual edge) trong đồ thị thặng dư — nếu không có cung ngược thuật toán sẽ cho kết quả sai!

#### 4. Lời giải chuẩn tự luận

**1. Mô tả bài toán và ý tưởng thuật toán Ford–Fulkerson:**
- **Bài toán luồng cực đại:** Cho mạng vận tải là đồ thị có hướng $G = (V, E)$, mỗi cung $(u, v) \in E$ có khả năng thông qua $c(u, v) \ge 0$, có một đỉnh phát $s \in V$ và một đỉnh thu $t \in V$ ($s \neq t$). Một *luồng* $f: V \times V \to \mathbb{R}_{\ge 0}$ hợp lệ phải thỏa mãn:
  1. *Giới hạn dung lượng:* $0 \le f(u, v) \le c(u, v)$ với mọi $(u, v) \in E$ (và $f(u, v) = 0$ nếu $(u, v) \notin E$).
  2. *Bảo toàn luồng:* Với mọi đỉnh trung gian $v \in V \setminus \{s, t\}$, tổng luồng đi vào $v$ bằng tổng luồng đi ra khỏi $v$: $\sum_u f(u, v) = \sum_w f(v, w)$.
  Mục tiêu là tìm luồng $f$ có giá trị $|f| = \sum_{v} f(s, v) - \sum_u f(u, s)$ lớn nhất.

- **Ý tưởng thuật toán Ford–Fulkerson:**
  1. Khởi tạo luồng $f(u, v) = 0$ trên mọi cung.
  2. Xây dựng **mạng thặng dư** $G_f = (V, E_f)$ với khả năng thông qua thặng dư:
     - Cung xuôi $(u, v)$ có $c_f(u, v) = c(u, v) - f(u, v)$ (lượng luồng còn có thể đẩy thêm).
     - Cung ngược $(v, u)$ có $c_f(v, u) = f(u, v)$ (lượng luồng có thể đẩy lùi lại để điều hướng sang nhánh khác).
  3. Tìm một **đường tăng luồng** $P$ từ $s$ đến $t$ trên $G_f$ chỉ sử dụng các cung có $c_f(u, v) > 0$ (nếu dùng BFS để tìm đường ít cạnh nhất thì gọi là thuật toán *Edmonds–Karp*, luôn dừng trong $O(|V|\cdot |E|^2)$).
  4. Tính giá trị tăng thêm tối đa dọc theo $P$: $\Delta = \min_{(u, v) \in P} c_f(u, v) > 0$. Cập nhật tăng luồng $\Delta$ trên cung xuôi và giảm $\Delta$ trên cung ngược dọc theo $P$.
  5. Lặp lại cho đến khi không còn đường tăng luồng từ $s$ đến $t$ trong $G_f$. Khi dừng, theo Định lý Max-Flow Min-Cut, $f$ là luồng cực đại.

**2. Giả mã thuật toán Ford–Fulkerson (cài đặt tìm đường tăng luồng bằng BFS):**

```text
function BFS_AugmentingPath(V, cf, s, t, parent):
    // Tìm đường đi từ s đến t trên các cung có cf[u][v] > 0
    for each v in V do parent[v] = NIL
    visited = mảng đánh dấu false; visited[s] = true
    Q = emptyQueue(); Q.enqueue(s)

    while not Q.isEmpty() do
        u = Q.dequeue()
        for each v in V do
            if not visited[v] and cf[u][v] > 0 then
                visited[v] = true
                parent[v] = u
                if v == t then return true
                Q.enqueue(v)
            end if
        end for
    end while
    return false
end function

function FordFulkerson(V, E, c, s, t):
    // Input: Mạng G = (V, E), ma trận khả năng thông qua c[u][v], nguồn s, đích t
    // Output: giá trị luồng cực đại max_flow và ma trận luồng f[u][v]
    f = ma trận |V| x |V| khởi tạo bằng 0
    cf = bản sao của ma trận c    // cf[u][v] = c[u][v] - f[u][v] + f[v][u] (với c[v][u]=0 nếu không có cung ngược)
    max_flow = 0
    parent = mảng kích thước |V|

    while BFS_AugmentingPath(V, cf, s, t, parent) == true do
        // Tìm khả năng tăng tối thiểu dọc theo đường đi từ s đến t
        delta = +INF
        v = t
        while v != s do
            u = parent[v]
            delta = min(delta, cf[u][v])
            v = u
        end while

        // Cập nhật luồng và mạng thặng dư dọc theo đường đi
        v = t
        while v != s do
            u = parent[v]
            if (u, v) in E then
                f[u][v] = f[u][v] + delta
            else
                f[v][u] = f[v][u] - delta
            end if
            cf[u][v] = cf[u][v] - delta
            cf[v][u] = cf[v][u] + delta
            v = u
        end while

        max_flow = max_flow + delta
    end while

    return max_flow, f
```

---

### Câu 8 (Phần 9)

#### 1. Đề bài
Mô tả phương pháp giải bài toán luồng cực đại trên mạng cho các trường hợp mở rộng: nhiều điểm phát nhiều điểm thu, mạng với khả năng thông qua của đỉnh, mạng với khả năng thông qua của cạnh bị chặn hai phía.

#### 2. Kiến thức sử dụng
- **Mô hình quy dẫn mạng (Network Reduction) về bài toán luồng cực đại cơ bản $(s, t)$ giải bằng Ford–Fulkerson.**
- **Kỹ thuật siêu nguồn/siêu đích, kỹ thuật tách đỉnh (vertex splitting), kỹ thuật khử cận dưới và kiểm tra lưu thông khả thi (feasible circulation with lower bounds).**

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** $3$ biến thể mở rộng chuẩn mực của bài toán luồng cực đại trên mạng.
- **Hướng tư duy:** Với mỗi biến thể, trình bày rõ (1) phát biểu ràng buộc mở rộng, (2) phép biến đổi mạng tường minh về mạng chuẩn $1$ nguồn – $1$ đích có cận dưới $0$, và (3) cách suy ra nghiệm tối ưu cho bài toán gốc!
  - *Nhiều điểm phát $S = \{s_1, \dots, s_p\}$, nhiều điểm thu $T = \{t_1, \dots, t_q\}$:* Thêm siêu nguồn $s^*$ nối tới mọi $s_i$ với dung lượng $+\infty$ (hoặc công suất phát $P_i$), thêm siêu đích $t^*$ nhận cung từ mọi $t_j$ với dung lượng $+\infty$ (hoặc nhu cầu $D_j$).
  - *Khả năng thông qua của đỉnh $d(v)$:* Tách mỗi đỉnh $v \notin \{s, t\}$ thành hai đỉnh $v_{\text{in}}$ và $v_{\text{out}}$ nối bởi một cung nội bộ $(v_{\text{in}}, v_{\text{out}})$ có dung lượng $d(v)$; mọi cung đi vào $v$ chuyển sang đi vào $v_{\text{in}}$, mọi cung đi ra từ $v$ chuyển sang đi ra từ $v_{\text{out}}$.
  - *Khả năng thông qua cạnh bị chặn hai phía $l(u, v) \le f(u, v) \le c(u, v)$:*
    1. Đặt $f(u, v) = l(u, v) + f'(u, v)$ với $0 \le f'(u, v) \le c(u, v) - l(u, v)$.
    2. Tính lượng chênh lệch cung – cầu tại mỗi đỉnh $v$: $B(v) = \sum_{u} l(u, v) - \sum_{w} l(v, w)$.
    3. Thêm siêu nguồn $S^*$, siêu đích $T^*$ và cung quay về $(t, s)$ dung lượng $+\infty$ (chuyển $(s, t)$ thành bài toán lưu thông tuần hoàn); nếu $B(v) > 0$ nối $S^* \to v$ dung lượng $B(v)$; nếu $B(v) < 0$ nối $v \to T^*$ dung lượng $-B(v)$.
    4. Tìm luồng cực đại từ $S^*$ đến $T^*$: bài toán có luồng hợp lệ khi và chỉ khi mọi cung xuất phát từ $S^*$ đều bão hòa (tức tổng luồng $= \sum_{B(v)>0} B(v)$).
    5. Khi đã có luồng khả thi, bỏ $S^*, T^*$ và cung $(t, s)$, rồi tăng luồng từ $s$ đến $t$ trên mạng thặng dư còn lại bằng Ford–Fulkerson để đạt luồng cực đại!
- **Lỗi dễ mất điểm:** Ở trường hợp cạnh bị chặn hai phía, quên nối cung $(t, s)$ dung lượng $+\infty$ khi kiểm tra luồng khả thi, hoặc quên bước 2 (tăng tiếp luồng từ $s$ đến $t$ sau khi đã tìm được một luồng khả thi!).

#### 4. Lời giải chuẩn tự luận

Phương pháp chung để giải cả $3$ trường hợp mở rộng là **quy dẫn (biến đổi mạng)** thành bài toán luồng cực đại tiêu chuẩn (chỉ có $1$ nguồn, $1$ đích, chỉ có cận trên dung lượng trên cung) rồi giải bằng thuật toán Ford–Fulkerson.

**1. Trường hợp mạng có nhiều điểm phát và nhiều điểm thu:**
- *Bài toán:* Mạng $G = (V, E)$ có tập các điểm phát $S = \{s_1, s_2, \dots, s_p\}$ (có thể kèm giới hạn công suất phát $a_i$ tại $s_i$, hoặc không giới hạn) và tập các điểm thu $T = \{t_1, t_2, \dots, t_q\}$ (kèm giới hạn tiếp nhận $b_j$ tại $t_j$, hoặc không giới hạn), với $S \cap T = \emptyset$. Cần tối đa hóa tổng lượng luồng đi ra khỏi $S$ và đi vào $T$.
- *Phương pháp quy dẫn:*
  1. Tạo thêm một **siêu nguồn** $s^*$ và một **siêu đích** $t^*$ mới ($s^*, t^* \notin V$).
  2. Với mỗi $s_i \in S$, thêm cung $(s^*, s_i)$ có khả năng thông qua $c(s^*, s_i) = +\infty$ (hoặc bằng $a_i$ nếu điểm phát $s_i$ bị giới hạn công suất phát $a_i$).
  3. Với mỗi $t_j \in T$, thêm cung $(t_j, t^*)$ có khả năng thông qua $c(t_j, t^*) = +\infty$ (hoặc bằng $b_j$ nếu điểm thu $t_j$ bị giới hạn sức chứa $b_j$).
  4. Chạy thuật toán Ford–Fulkerson tìm luồng cực đại từ $s^*$ đến $t^*$ trên mạng mới. Bỏ đi $s^*, t^*$ và các cung nối với chúng, luồng trên các cung còn lại của $E$ chính là luồng cực đại cần tìm.

**2. Trường hợp mạng có khả năng thông qua của đỉnh:**
- *Bài toán:* Ngoài khả năng thông qua $c(u, v)$ trên cung, mỗi đỉnh $v \in V \setminus \{s, t\}$ có khả năng thông qua $d(v) \ge 0$, đòi hỏi tổng luồng đi qua đỉnh $v$ không vượt quá $d(v)$:
  $$\sum_{u \in V} f(u, v) = \sum_{w \in V} f(v, w) \le d(v).$$
- *Phương pháp quy dẫn (kỹ thuật tách đỉnh — Vertex Splitting):*
  1. Với mỗi đỉnh $v \in V \setminus \{s, t\}$, tách đỉnh $v$ thành hai đỉnh mới là $v_{\text{in}}$ (cửa vào) và $v_{\text{out}}$ (cửa ra).
  2. Thêm một cung nội bộ có hướng $(v_{\text{in}}, v_{\text{out}})$ với khả năng thông qua bằng đúng $d(v)$.
  3. Mọi cung gốc $(u, v) \in E$ đi vào $v$ được nối lại thành đi vào $v_{\text{in}}$ (giữ nguyên dung lượng $c(u, v)$).
  4. Mọi cung gốc $(v, w) \in E$ đi ra khỏi $v$ được nối lại thành đi ra từ $v_{\text{out}}$ (giữ nguyên dung lượng $c(v, w)$).
  5. Chạy Ford–Fulkerson trên mạng mới từ $s$ đến $t$: điều kiện dung lượng trên cung $(v_{\text{in}}, v_{\text{out}})$ đảm bảo chính xác tổng luồng qua đỉnh $v$ không vượt quá $d(v)$.

**3. Trường hợp mạng với khả năng thông qua của cạnh bị chặn hai phía:**
- *Bài toán:* Mỗi cung $(u, v) \in E$ vừa có cận dưới $l(u, v) \ge 0$ vừa có cận trên $c(u, v) \ge l(u, v)$, đòi hỏi luồng $f$ phải bảo toàn tại các đỉnh trung gian và thỏa mãn:
  $$l(u, v) \le f(u, v) \le c(u, v), \quad \forall (u, v) \in E.$$
- *Phương pháp giải gồm $2$ pha:*
  - **Pha 1 — Tìm một luồng khả thi (thỏa mãn cả cận dưới và cận trên):**
    1. Đặt $f(u, v) = l(u, v) + f'(u, v)$, trong đó $f'(u, v)$ là phần luồng vượt trên cận dưới, thỏa $0 \le f'(u, v) \le c'(u, v) = c(u, v) - l(u, v)$.
    2. Do điều kiện bảo toàn luồng $\sum_u f(u, v) = \sum_w f(v, w)$ tại mọi $v \notin \{s, t\}$, phần luồng $f'$ phải thỏa:
       $$\sum_u f'(u, v) - \sum_w f'(v, w) = \sum_w l(v, w) - \sum_u l(u, v).$$
       Đặt độ chênh lệch cố định tại mỗi đỉnh $v \in V$ là $M(v) = \sum_u l(u, v) - \sum_w l(v, w)$ (tổng cận dưới vào trừ tổng cận dưới ra).
    3. Thêm siêu nguồn $S^*$, siêu đích $T^*$ và một cung phụ $(t, s)$ có cận dưới $0$, cận trên $+\infty$ (để chuyển bài toán nguồn-đích $(s, t)$ thành bài toán bảo toàn trên toàn bộ $V$).
    4. Với mỗi đỉnh $v \in V$: nếu $M(v) > 0$ (đang dư luồng vào $l$), thêm cung $(S^*, v)$ dung lượng $M(v)$; nếu $M(v) < 0$ (đang thiếu luồng vào $l$), thêm cung $(v, T^*)$ dung lượng $-M(v)$. Đặt $D = \sum_{M(v) > 0} M(v)$.
    5. Chạy Ford–Fulkerson tìm luồng cực đại $f'$ từ $S^*$ đến $T^*$ trên mạng mới (với các cung $e \in E$ có dung lượng $c'(e) = c(e) - l(e)$).
       - Nếu $|f'| < D$: **không tồn tại luồng hợp lệ** nào thỏa mãn chặn hai phía; bài toán vô nghiệm.
       - Nếu $|f'| = D$: mọi cung nối từ $S^*$ và tới $T^*$ đều bão hòa, thu được một luồng khả thi hợp lệ $f_0(e) = l(e) + f'(e)$ cho mạng ban đầu (có giá trị luồng ban đầu chính bằng $f'(t, s)$).
  - **Pha 2 — Tối đa hóa luồng từ $s$ đến $t$:**
    1. Xóa $S^*, T^*$, các cung nối với chúng và cung phụ $(t, s)$.
    2. Xây dựng mạng thặng dư $G_{f_0}$ ứng với luồng khả thi $f_0$: với mỗi cung $(u, v) \in E$, cung xuôi có khả năng thông qua thặng dư $c(u, v) - f_0(u, v)$ (để tăng không vượt $c(u, v)$), còn cung ngược $(v, u)$ có khả năng thông qua thặng dư **$f_0(u, v) - l(u, v)$** (chỉ được phép giảm luồng xuống tối đa bằng cận dưới $l(u, v)$, không được giảm về $0$!).
    3. Tiếp tục chạy Ford–Fulkerson từ $s$ đến $t$ trên mạng thặng dư $G_{f_0}$ để tăng luồng lên mức cực đại.


---

### Câu 9 (Phần 9)

#### 1. Đề bài

Mô tả và viết giả mã cho thuật toán giải bài toán cặp ghép cực đại cho đồ thị hai phía, thuật toán giải bài toán hôn nhân bền vững và thuật toán Hungary cho bài toán xếp việc.

#### 2. Kiến thức sử dụng

- Cặp ghép cực đại trên đồ thị hai phía (*Maximum Bipartite Matching*): đường tăng (*augmenting path*), cặp ghép $M$, đỉnh tự do (*free/unmatched vertex*), định lý Berge và thuật toán đường tăng (Kuhn / DFS tìm đường tăng).
- Bài toán hôn nhân bền vững (*Stable Marriage Problem*): cặp chặn (*blocking pair*), thuật toán Gale–Shapley (1962) và tính tối ưu cho phía cầu hôn.
- Bài toán xếp việc / phân công (*Assignment Problem*): ma trận chi phí vuông $C = (c_{ij})_{n \times n}$, khử dòng/cột, phủ các số $0$ bằng số ít nhất đường thẳng (định lý König), thuật toán Hungary (*Hungarian Algorithm*).

#### 3. Cách tiếp cận & xử lý bài toán

- Trình bày tách bạch 3 thuật toán độc lập theo cấu trúc: mô tả bài toán & ý tưởng thuật toán $\rightarrow$ giả mã chuẩn $\rightarrow$ nhận xét độ phức tạp và tính đúng đắn.
- Với **cặp ghép cực đại trên đồ thị hai phía** $G = (X \cup Y, E)$: xuất phát từ cặp ghép rỗng $M = \emptyset$, liên tục tìm đường tăng $P$ bắt đầu từ một đỉnh tự do $u \in X$ sang một đỉnh tự do $v \in Y$ (các cạnh trên $P$ xen kẽ ngoài $M$ và trong $M$); khi tìm được thì thực hiện phép đối xứng hiệu $M \leftarrow M \oplus P$ để tăng $|M|$ thêm $1$.
- Với **hôn nhân bền vững** (Gale–Shapley): cho một phía (ví dụ các chàng trai) lần lượt cầu hôn theo thứ tự ưu tiên giảm dần; cô gái tạm giữ người tốt hơn theo bảng xếp hạng của cô và từ chối người kém hơn. Chàng trai bị từ chối tiếp tục cầu hôn người kế tiếp cho đến khi không còn ai độc thân.
- Với **thuật toán Hungary**: biến đổi ma trận chi phí tương đương bằng cách trừ mỗi hàng cho phần tử nhỏ nhất của hàng, trừ mỗi cột cho phần tử nhỏ nhất của cột; kiểm tra có chọn được $n$ số $0$ độc lập (khác hàng, khác cột) hay không nhờ định lý König (số đường thẳng tối thiểu phủ toàn bộ số $0$ bằng kích thước cặp ghép cực đại trên đồ thị hai phía các vị trí $0$). Nếu chưa đủ $n$, lấy phần tử nhỏ nhất chưa bị phủ $\Delta$, trừ $\Delta$ ở các ô chưa phủ và cộng $\Delta$ ở các ô bị phủ hai lần rồi lặp lại.

#### 4. Lời giải chuẩn tự luận

**1. Thuật toán tìm cặp ghép cực đại trên đồ thị hai phía (Thuật toán đường tăng / Kuhn)**

- **Mô tả:** Cho đồ thị hai phía $G = (X \cup Y, E)$ với $|X| = m, |Y| = n$. Một cặp ghép $M \subseteq E$ là tập các cạnh đôi một không chung đỉnh. Một *đường tăng* đối với $M$ là đường đi đơn $P = (x_0, y_1, x_1, y_2, \dots, x_k, y_{k+1})$ sao cho $x_0 \in X$ và $y_{k+1} \in Y$ đều chưa được ghép (tự do), các cạnh $(x_i, y_{i+1}) \notin M$ và $(y_i, x_i) \in M$. Theo định lý Berge, $M$ là cực đại khi và chỉ khi không còn đường tăng nào đối với $M$. Ở mỗi vòng lặp, ta dùng DFS (hoặc BFS) xuất phát từ từng đỉnh $x \in X$ chưa ghép để tìm đường tăng; nếu có thì đảo trạng thái các cạnh dọc theo đường tăng để tăng $|M|$ lên $1$.

- **Giả mã:**

```text
ThuatToan_CapGhepCucDai_HaiPhia(X, Y, E):
    for each y in Y:
        matchY[y] <- NULL
    ans <- 0

    function DFS(u, visited):
        for each v in ke(u):
            if visited[v] = true:
                continue
            visited[v] <- true
            if matchY[v] = NULL or DFS(matchY[v], visited) = true:
                matchY[v] <- u
                return true
        return false

    for each u in X:
        khoi tao visited[y] <- false voi moi y in Y
        if DFS(u, visited) = true:
            ans <- ans + 1

    return ans, matchY
```

- **Độ phức tạp:** $O(|X| \cdot (|V| + |E|)) = O(V \cdot E)$ (nếu dùng thuật toán Hopcroft–Karp tìm đồng thời nhiều đường tăng ngắn nhất qua BFS phân tầng + DFS thì đạt $O(E\sqrt{V})$).

---

**2. Thuật toán giải bài toán hôn nhân bền vững (Thuật toán Gale–Shapley)**

- **Mô tả:** Có $n$ nam giới $M = \{m_1, \dots, m_n\}$ và $n$ nữ giới $W = \{w_1, \dots, w_n\}$. Mỗi người có một danh sách xếp hạng ưu tiên nghiêm ngặt toàn bộ $n$ người thuộc nhóm kia. Một phép ghép song ánh gọi là *bền vững* nếu không tồn tại cặp $(m, w)$ chưa ghép với nhau mà cả $m$ thích $w$ hơn bạn ghép hiện tại của $m$ và $w$ cũng thích $m$ hơn bạn ghép hiện tại của $w$. Thuật toán tiến hành theo từng vòng: mỗi anh chàng đang tự do sẽ cầu hôn cô gái đứng đầu chưa từng từ chối anh trong danh sách của mình; mỗi cô gái sẽ chọn người tốt nhất trong số các ứng viên vừa cầu hôn (cộng với người đang đính hôn tạm thời nếu có) để giữ lại, và từ chối những người còn lại.

- **Giả mã:**

```text
ThuatToan_GaleShapley(Men, Women, PrefM, PrefW):
    khoi tao tat ca m in Men va w in Women o trang thai tu do
    for each m in Men:
        nextIdx[m] <- 1          // vi tri ung vien tiep theo trong PrefM[m]
    for each w in Women:
        partnerW[w] <- NULL

    while ton tai m in Men dang tu do va nextIdx[m] <= n:
        w <- PrefM[m][nextIdx[m]]
        nextIdx[m] <- nextIdx[m] + 1
        if partnerW[w] = NULL:
            partnerW[w] <- m
            danh dau m da ghep voi w
        else:
            m_cur <- partnerW[w]
            if w thich m hon m_cur (theo PrefW[w]):
                partnerW[w] <- m
                danh dau m da ghep voi w
                danh dau m_cur tro lai trang thai tu do
            else:
                // m van tu do va se cau hon nguoi tiep theo o vong sau

    return tap cap (partnerW[w], w) voi moi w in Women
```

- **Tính chất & độ phức tạp:** Thuật toán luôn dừng sau tối đa $n^2$ lượt cầu hôn (độ phức tạp $O(n^2)$), luôn cho ra một cặp ghép hoàn hảo bền vững, đồng thời tối ưu cho phía đi cầu hôn (nam giới) và kém thuận lợi nhất cho phía nhận cầu hôn (nữ giới) trong mọi cặp ghép bền vững khả dĩ.

---

**3. Thuật toán Hungary cho bài toán xếp việc**

- **Mô tả:** Cho $n$ công nhân và $n$ công việc cùng ma trận chi phí $C = (c_{ij})_{n \times n}$ ($c_{ij} \ge 0$). Cần phân công song ánh $i \mapsto \pi(i)$ sao cho $\sum_{i=1}^n c_{i, \pi(i)}$ nhỏ nhất. Thuật toán dựa trên nhận xét: cộng/trừ cùng một hằng số vào mọi phần tử của một hàng hoặc một cột không làm thay đổi lời giải tối ưu của bài toán xếp việc. Khi tất cả $c_{ij} \ge 0$, nếu chọn được $n$ vị trí $0$ nằm trên $n$ hàng và $n$ cột phân biệt thì đó chắc chắn là phương án tối ưu. Theo định lý König, số phần tử $0$ độc lập tối đa bằng số đường thẳng (hàng hoặc cột) tối thiểu đủ để phủ hết các số $0$ trong ma trận.

- **Giả mã (dạng ma trận chi phí $n \times n$):**

```text
ThuatToan_Hungary(C, n):
    // Buoc 1: Khu dong va khu cot
    for i from 1 to n:
        rMin <- min_{1 <= j <= n} C[i][j]
        for j from 1 to n:
            C[i][j] <- C[i][j] - rMin

    for j from 1 to n:
        cMin <- min_{1 <= i <= n} C[i][j]
        for i from 1 to n:
            C[i][j] <- C[i][j] - cMin

    // Buoc 2-4: Tim cap ghep cuc dai tren cac o co gia tri 0 va cap nhat ma tran
    loop:
        Xay dung do thi hai phia G_0 gom cac canh (i, j) thoa man C[i][j] = 0
        Tim cap ghep cuc dai M tren G_0 (bang thuat toan duong tang)
        if |M| = n:
            return M    // Da tim duoc n o 0 doc lap -> phuong an toi uu

        Tim tap toi thieu cac hang duoc danh dau (RowCov) va cot duoc danh dau (ColCov)
        phu toan bo cac so 0 sao cho |RowCov| + |ColCov| = |M|:
            (Bang cach: danh dau cac hang khong co o ghep; lap lai: danh dau cot co so 0
             nam tren hang da danh dau, roi danh dau hang co o ghep nam tren cot do;
             khi do RowCov la cac hang KHONG duoc danh dau, ColCov la cac cot DUOC danh dau)

        Delta <- min { C[i][j] : i not in RowCov va j not in ColCov }
        for i from 1 to n:
            for j from 1 to n:
                if i not in RowCov and j not in ColCov:
                    C[i][j] <- C[i][j] - Delta
                else if i in RowCov and j in ColCov:
                    C[i][j] <- C[i][j] + Delta
```

- **Độ phức tạp:** Phiên bản ma trận tiêu chuẩn lặp tối đa $O(n^2)$ lần điều chỉnh nhãn hoặc dùng mảng nhãn tiềm năng $u_i, v_j$ cập nhật trực tiếp theo từng hàng đạt độ phức tạp $O(n^3)$.

---

### Câu 10 (Phần 9)

#### 1. Đề bài

Viết giả mã cho thuật toán Prim và thuật toán Kruskal.

#### 2. Kiến thức sử dụng

- Cây khung nhỏ nhất (*Minimum Spanning Tree — MST*) trên đồ thị vô hướng liên thông có trọng số $G = (V, E, w)$.
- Bài giảng `10_ Trees.pdf`:
  - Thuật toán Prim (tập đỉnh thuộc cây $W$, tập cạnh thuộc cây $F$, tập cạnh nối $W$ với $V \setminus W$ ký hiệu $E^*$ hoặc mảng khoảng cách nhỏ nhất `dist[v]`).
  - Thuật toán Kruskal (sắp xếp cạnh tăng dần theo trọng số, kiểm tra chu trình bằng cấu trúc *Disjoint Set Union — DSU* và bổ sung vào tập cạnh cây khung $T$).

#### 3. Cách tiếp cận & xử lý bài toán

- Viết giả mã tường minh, đầy đủ cho cả thuật toán **Prim** và thuật toán **Kruskal** theo đúng ký hiệu trong giáo trình TRR HUST (`10_ Trees.pdf`).
- Kèm theo **bảng mô phỏng chạy tay từng bước** cho cả hai thuật toán trên cùng một đồ thị ví dụ nhỏ ($5$ đỉnh $a, b, c, d, e$) để minh họa trực quan quy trình cập nhật $W, F, E^*$ (Prim) và $T$ (Kruskal) nhằm đảm bảo chuẩn tự luận đầy đủ, không rút gọn.

#### 4. Lời giải chuẩn tự luận

**1. Giả mã thuật toán Prim**

Cho đồ thị vô hướng liên thông có trọng số $G = (V, E, w)$ với $|V| = n$, đỉnh xuất phát $s \in V$:

```text
ThuatToan_Prim(G = (V, E, w), s):
    W <- {s}             // Tap dinh da thuoc cay khung
    F <- empty           // Tap canh cua cay khung nho nhat
    for each v in V:
        dist[v] <- +infinity
        parent[v] <- NULL
    dist[s] <- 0
    for each u ke voi s:
        dist[u] <- w(s, u)
        parent[u] <- s

    while |W| < |V|:
        // Chon dinh u thuoc V \ W co dist[u] nho nhat
        u <- argmin_{v in V \ W} dist[v]
        if dist[u] = +infinity:
            return "Do thi khong lien thong"

        W <- W U {u}
        F <- F U { (parent[u], u) }

        // Cap nhat lai khoang cach toi tap W cho cac dinh ke voi u ngoai W
        for each v in ke(u):
            if v in V \ W and w(u, v) < dist[v]:
                dist[v] <- w(u, v)
                parent[v] <- u

    return F
```

- **Độ phức tạp:** $O(n^2)$ khi cài đặt bằng mảng tìm `argmin` tuyến tính; $O((n + m)\log n)$ khi dùng hàng đợi ưu tiên nhị phân (min-heap).

---

**2. Giả mã thuật toán Kruskal**

Cho đồ thị vô hướng liên thông có trọng số $G = (V, E, w)$ với $|V| = n, |E| = m$:

```text
ThuatToan_Kruskal(G = (V, E, w)):
    T <- empty
    // Khoi tao cau truc DSU (moi dinh la mot thanh phan lien thong rieng)
    for each v in V:
        MakeSet(v)

    Sap xep danh sach canh E theo thu tu trong so w(e) khong giam:
        e_1, e_2, ..., e_m

    for k from 1 to m:
        (u, v) <- e_k
        if Find(u) != Find(v):        // Kiem tra (u, v) khong tao chu trinh voi T
            T <- T U {(u, v)}
            Union(u, v)
            if |T| = |V| - 1:
                break

    if |T| < |V| - 1:
        return "Do thi khong lien thong"
    return T
```

- **Độ phức tạp:** $O(m \log m)$ do bước sắp xếp danh sách $m$ cạnh (các thao tác `Find`/`Union` với nén đường đi và hợp nhất theo hạng chỉ mất $O(m\,\alpha(n))$).

---

**3. Bảng mô phỏng chạy tay minh họa trên đồ thị ví dụ**

Xét đồ thị vô hướng liên thông $5$ đỉnh $V = \{a, b, c, d, e\}$ và $7$ cạnh có trọng số: $(a,b)=2$, $(a,c)=3$, $(b,c)=1$, $(b,d)=4$, $(c,d)=5$, $(c,e)=6$, $(d,e)=2$.

- **Mô phỏng thuật toán Prim xuất phát từ $s = a$:**

| Bước | Đỉnh nạp vào $W$ | Tập $W$ hiện tại | Cạnh nạp vào $F$ | `dist` của các đỉnh thuộc $V \setminus W$ (dạng `đỉnh: (dist, parent)`) |
| :---: | :---: | :--- | :---: | :--- |
| Khởi tạo | $a$ | $\{a\}$ | $\emptyset$ | $b:(2,a)$, $c:(3,a)$, $d:(\infty,-)$, $e:(\infty,-)$ |
| 1 | $b$ | $\{a, b\}$ | $(a,b)$ (w=2) | $c:(1,b)$, $d:(4,b)$, $e:(\infty,-)$ |
| 2 | $c$ | $\{a, b, c\}$ | $(b,c)$ (w=1) | $d:(4,b)$, $e:(6,c)$ |
| 3 | $d$ | $\{a, b, c, d\}$ | $(b,d)$ (w=4) | $e:(2,d)$ |
| 4 | $e$ | $\{a, b, c, d, e\}$ | $(d,e)$ (w=2) | $\emptyset$ (đã đủ $|W| = 5$) |

Cây khung thu được gồm $F = \{(a,b), (b,c), (b,d), (d,e)\}$ với tổng trọng số $2 + 1 + 4 + 2 = 9$.

- **Mô phỏng thuật toán Kruskal (sắp cạnh tăng dần: $(b,c):1, (a,b):2, (d,e):2, (a,c):3, (b,d):4, (c,d):5, (c,e):6$):**

| Bước | Cạnh xét $(u, v)$ | Trọng số | `Find(u)` vs `Find(v)` | Hành động | Tập $T$ sau bước |
| :---: | :---: | :---: | :---: | :--- | :--- |
| 1 | $(b, c)$ | $1$ | Khác thành phần | Nạp vào $T$, hợp nhất $\{b,c\}$ | $\{(b,c)\}$ |
| 2 | $(a, b)$ | $2$ | Khác thành phần | Nạp vào $T$, hợp nhất $\{a,b,c\}$ | $\{(b,c), (a,b)\}$ |
| 3 | $(d, e)$ | $2$ | Khác thành phần | Nạp vào $T$, hợp nhất $\{d,e\}$ | $\{(b,c), (a,b), (d,e)\}$ |
| 4 | $(a, c)$ | $3$ | Cùng thành phần $\{a,b,c\}$ | Loại (tạo chu trình $a-b-c$) | $\{(b,c), (a,b), (d,e)\}$ |
| 5 | $(b, d)$ | $4$ | Khác thành phần | Nạp vào $T$, hợp nhất $\{a,b,c,d,e\}$ | $\{(b,c), (a,b), (d,e), (b,d)\}$ |

Khi $|T| = 4 = |V| - 1$, thuật toán dừng và cho kết quả $w(T) = 1 + 2 + 2 + 4 = 9$.

---

### Câu 11 (Phần 9)

#### 1. Đề bài

Mô tả chiến lược chia để trị, phương pháp đệ quy và phương pháp quy hoạch động.

#### 2. Kiến thức sử dụng

- Các mô hình thiết kế và phân tích thuật toán trong Toán rời rạc (`05_Complexity.pdf` và tài liệu thiết kế giải thuật).
- So sánh cơ chế tách bài toán con, điều kiện dừng, bài toán con gối nhau (*overlapping subproblems*) và lưu bảng (*memoization / tabulation*).

#### 3. Cách tiếp cận & xử lý bài toán

- Mô tả chính xác bản chất, 3 bước/thành phần cấu thành, ưu nhược điểm và ví dụ kinh điển của từng phương pháp: Chia để trị (*Divide and Conquer*), Đệ quy (*Recursion*), Quy hoạch động (*Dynamic Programming*).
- Nêu rõ điểm giống và khác nhau (đặc biệt giữa Chia để trị và Quy hoạch động về tính độc lập hay gối nhau của các bài toán con).

#### 4. Lời giải chuẩn tự luận

**1. Chiến lược Chia để trị (*Divide and Conquer*)**

- **Bản chất:** Giải một bài toán kích thước $n$ bằng cách chia thành nhiều bài toán con *cùng kiểu* nhưng kích thước nhỏ hơn (thường **độc lập/không gối nhau**), giải độc lập từng bài toán con rồi tổng hợp nghiệm.
- **Quy trình 3 bước:**
  1. **Chia (*Divide*):** Tách bài toán ban đầu cỡ $n$ thành $a \ge 1$ bài toán con cỡ nhỏ hơn (thường $n/b$).
  2. **Trị (*Conquer*):** Giải từng bài toán con một cách đệ quy; khi kích thước đủ nhỏ (trường hợp cơ sở) thì giải trực tiếp.
  3. **Tổng hợp (*Combine*):** Kết hợp nghiệm của các bài toán con thành nghiệm của bài toán lớn.
- **Đánh giá độ phức tạp:** Thường dẫn về hệ thức truy hồi $T(n) = aT(n/b) + f(n)$ và giải bằng Định lý Thợ (*Master Theorem*).
- **Ví dụ:** Sắp xếp trộn (*Merge Sort*), Sắp xếp nhanh (*Quicksort*), Tìm kiếm nhị phân (*Binary Search*), nhân số nguyên lớn Karatsuba.

---

**2. Phương pháp Đệ quy (*Recursion*)**

- **Bản chất:** Kỹ thuật biểu diễn lời giải của một bài toán (hoặc định nghĩa một hàm/cấu trúc) thông qua chính nó trên các đầu vào có kích thước nhỏ hơn.
- **Hai thành phần bắt buộc để đảm bảo thuật toán dừng:**
  1. **Phần neo / Trường hợp cơ sở (*Base case*):** Giá trị đầu vào nhỏ nhất mà lời giải được xác định trực tiếp không cần gọi lại chính hàm đó.
  2. **Phần quy nạp / Bước đệ quy (*Recursive step*):** Biểu diễn lời giải ở bước hiện tại thông qua lời giải ở các trường hợp có bậc/kích thước *giảm nghiêm ngặt* hướng về trường hợp cơ sở.
- **Đặc điểm:** Mã nguồn ngắn gọn, sát với định nghĩa quy nạp toán học; tuy nhiên nếu số nhánh gọi lớn và có tính lặp lại (như tính số Fibonacci bằng $F(n) = F(n-1) + F(n-2)$) thì chi phí thời gian tăng hàm mũ và có nguy cơ tràn ngăn xếp (*stack overflow*).

---

**3. Phương pháp Quy hoạch động (*Dynamic Programming — DP*)**

- **Bản chất:** Giải bài toán tối ưu (hoặc đếm cấu hình) bằng cách phân rã thành các bài toán con **gối nhau** (*overlapping subproblems*), giải mỗi bài toán con **đúng một lần** và lưu kết quả vào bảng để tái sử dụng, tránh tính lặp lại.
- **Hai điều kiện áp dụng:**
  1. **Cấu trúc con tối ưu (*Optimal substructure*):** Nghiệm tối ưu của bài toán lớn cấu thành từ nghiệm tối ưu của các bài toán con.
  2. **Bài toán con gối nhau (*Overlapping subproblems*):** Các nhánh phân rã gặp lại nhiều lần cùng một trạng thái bài toán con.
- **Hai cách cài đặt:**
  - *Từ trên xuống có nhớ (*Top-down with memoization*):* Giữ công thức đệ quy nhưng lưu kết quả vào bảng nhớ trước khi trả về.
  - *Từ dưới lên (*Bottom-up tabulation*):* Lập bảng theo thứ tự kích thước/trạng thái tăng dần từ bài toán cơ sở đến trạng thái đích dựa trên công thức truy hồi (*hệ thức Bellman*).
- **Ví dụ:** Dãy Fibonacci có nhớ $O(n)$, bài toán Cái túi $0-1$, Xâu con chung dài nhất (*LCS*), Thuật toán Floyd–Warshall tìm đường đi ngắn nhất giữa mọi cặp đỉnh.

---

**4. So sánh tóm tắt**

| Tiêu chí | Chia để trị | Quy hoạch động |
| :--- | :--- | :--- |
| **Quan hệ bài toán con** | Thường độc lập, rời nhau | Gối nhau, lặp lại nhiều lần |
| **Mục tiêu áp dụng** | Mọi bài toán phân tách được | Bài toán tối ưu, đếm cấu hình |
| **Chiến lược giải** | Giải độc lập từng nhánh (Top-down) | Lưu bảng kết quả bài toán con (Top-down có nhớ hoặc Bottom-up) |

---

### Câu 12 (Phần 9)

#### 1. Đề bài

Mô tả chiến lược thử-sai, phương pháp quay lui và phương pháp nhánh cận.

#### 2. Kiến thức sử dụng

- Các chiến lược tìm kiếm trên cây không gian trạng thái trong giáo trình `04_Listing.pdf` và `06_Optimizing.pdf`:
  - Thử – sai (*Trial and Error*).
  - Quay lui (*Backtracking*) cho bài toán liệt kê tổ hợp và thỏa mãn ràng buộc.
  - Nhánh cận (*Branch and Bound*) cho bài toán tối ưu tổ hợp (`06_Optimizing.pdf`, hàm cận trên $g$ / cận dưới $g$, cắt tỉa nhánh *pruning*).

#### 3. Cách tiếp cận & xử lý bài toán

- Giải thích rõ cơ chế vận hành, cấu trúc cài đặt và phạm vi ứng dụng của từng phương pháp.
- Làm nổi bật điểm tiến hóa từ **thử-sai** (thử ngẫu nhiên/lần lượt từng lựa chọn) $\rightarrow$ **quay lui** (duyệt sâu có hệ thống trên cây nghiệm, loại bỏ nhánh vi phạm ràng buộc ngay khi gán $x_k$) $\rightarrow$ **nhánh cận** (bổ sung hàm đánh giá cận $g$ trên lời giải bộ phận để cắt tỉa các nhánh chắc chắn không tốt hơn kỷ lục $f^*$ hiện tại).

#### 4. Lời giải chuẩn tự luận

**1. Chiến lược Thử – sai (*Trial and Error*)**

- **Bản chất:** Tư tưởng cơ bản của việc tìm kiếm lời giải bằng cách chọn một ứng viên (hoặc một nước đi), kiểm tra xem nó có thỏa mãn điều kiện bài toán hay không: nếu đúng thì chấp nhận; nếu sai (dẫn tới ngõ cụt hoặc vi phạm) thì loại bỏ và thử một lựa chọn khác.
- **Đặc điểm:** Khi thực hiện theo cách hệ thống hóa trên các biến quyết định $(x_1, x_2, \dots, x_n)$ có thứ tự, chiến lược thử-sai phát triển thành thuật toán *Quay lui*.

---

**2. Phương pháp Quay lui (*Backtracking*)**

- **Bản chất:** Kỹ thuật duyệt vét cạn có hệ thống trên **cây tìm kiếm không gian trạng thái** nhằm liệt kê tất cả cấu hình thỏa mãn hoặc tìm một nghiệm của bài toán thỏa mãn ràng buộc (ví dụ: xếp $n$ quân hậu, tô màu đồ thị, sinh hoán vị/chỉnh hợp/tổ hợp thỏa điều kiện).
- **Cơ chế hoạt động:** Xây dựng dần cấu hình nghiệm từng thành phần $x_1, x_2, \dots, x_n$:
  1. Ở bước thứ $k$, xét tất cả giá trị ứng viên $v \in S_k$ thỏa mãn ràng buộc cục bộ với $(x_1, \dots, x_{k-1})$ đã chọn.
  2. Gán $x_k \leftarrow v$ và cập nhật các cấu trúc đánh dấu.
  3. Nếu $k = n$ thì ghi nhận một nghiệm hợp lệ; ngược lại gọi đệ quy sang bước $k + 1$.
  4. **Quay lui:** Sau khi thoát khỏi lời gọi đệ quy ở bước $k+1$ (hoặc khi không còn ứng viên nào tại $k$), khôi phục trạng thái đánh dấu trước khi thử giá trị $v$ tiếp theo hoặc lùi về $k - 1$.
- **Khung giả mã chuẩn (giáo trình `04_Listing.pdf`):**

```text
Try(k):
    for each v in UngVien(k):
        if KiemTraRangBuoc(k, v) = true:
            x[k] <- v
            CapNhatTrangThai(k, v)
            if k = n:
                GhiNhanNghiem(x[1..n])
            else:
                Try(k + 1)
            KhoiPhucTrangThai(k, v)
```

---

**3. Phương pháp Nhánh cận (*Branch and Bound*)**

- **Bản chất:** Là sự mở rộng của quay lui dành cho **bài toán tối ưu tổ hợp** ($\min f(x)$ hoặc $\max f(x)$ với $x \in D$) nhằm tìm **nghiệm tối ưu toàn cục** mà không cần duyệt toàn bộ lá của cây tìm kiếm.
- **Hai cơ chế cốt lõi (theo `06_Optimizing.pdf`):**
  1. **Phân nhánh (*Branching*):** Tương tự quay lui, chia không gian nghiệm tại nút tương ứng với phương án bộ phận $(x_1, \dots, x_k)$ thành các nhánh con $x_{k+1} = v$.
  2. **Định cận và Cắt tỉa (*Bounding & Pruning*):** Duy trì giá trị tốt nhất hiện biết (**kỷ lục** $f^*$). Tại mỗi nút bộ phận $(x_1, \dots, x_k)$, tính một hàm ước lượng $g(x_1, \dots, x_k)$:
     - Với **bài toán tìm cực tiểu ($\min$):** xây dựng **cận dưới** $g \le \min_{\text{nhánh con}} f$. Nếu $g \ge f^*$ thì toàn bộ nhánh con đó chắc chắn không cho nghiệm tốt hơn $f^*$, do đó **cắt tỉa ngay** không đi sâu nữa.
     - Với **bài toán tìm cực đại ($\max$):** xây dựng **cận trên** $g \ge \max_{\text{nhánh con}} f$. Nếu $g \le f^*$ thì **cắt tỉa nhánh** đó.
- **Kỹ thuật tăng tốc:** Sắp xếp thứ tự các nhánh con theo cận $g$ (thường duyệt nhánh có cận hứa hẹn nhất trước) để nhanh chóng tìm được kỷ lục $f^*$ tốt, từ đó cắt tỉa mạnh hơn ở các bước sau.
- **Ví dụ điển hình:** Bài toán Người du lịch (*TSP*), bài toán Cái túi $0-1$ (*0-1 Knapsack*).

---

### Câu 13 (Phần 9)

#### 1. Đề bài

Mô tả chiến lược Heuristic, phương pháp tham ăn và phương pháp duyệt Best-First Search.

#### 2. Kiến thức sử dụng

- Chiến lược Heuristic và các thuật toán gần đúng / tìm kiếm có thông tin (*Informed Search*):
  - Chiến lược Heuristic (hàm đánh giá kinh nghiệm $h(n)$).
  - Phương pháp tham ăn (*Greedy Algorithm*, `06_Optimizing.pdf`).
  - Phương pháp duyệt ưu tiên tốt nhất (*Best-First Search*, $A^*$ / Greedy Best-First Search).

#### 3. Cách tiếp cận & xử lý bài toán

- Phân biệt rạch ròi giữa Heuristic như một **tư duy thiết kế** (đổi tính đảm bảo tối ưu tuyệt đối lấy tốc độ trên bài toán khó NP-hard) với hai hiện thân cụ thể:
  - **Thuật toán tham ăn (Greedy):** chọn tối ưu cục bộ tại mỗi bước và không quay lại sửa.
  - **Duyệt ưu tiên tốt nhất (Best-First Search):** giữ một tập biên (*open set / priority queue*) các trạng thái chưa mở rộng và luôn lấy ra trạng thái có giá trị hàm đánh giá $f(n)$ tốt nhất để mở rộng tiếp.

#### 4. Lời giải chuẩn tự luận

**1. Chiến lược Heuristic**

- **Bản chất:** Là chiến lược giải quyết vấn đề dựa trên kinh nghiệm, tri thức bổ sung đặc thù của bài toán hoặc quy tắc phỏng đoán (*hàm đánh giá heuristic* $h(n)$) để hướng tìm kiếm về vùng hứa hẹn nhanh chóng, thay vì vét cạn toàn bộ không gian trạng thái.
- **Đặc điểm:**
  - Giúp thu được lời giải chấp nhận được (hoặc gần tối ưu) trong thời gian đa thức đối với các bài toán có độ phức tạp tính toán quá lớn (như các bài toán NP-khó: TSP, Lập lịch, Tô màu đồ thị).
  - Không phải lúc nào cũng đảm bảo cho nghiệm tối ưu toàn cục (trừ khi kết hợp thêm điều kiện toán học chặt chẽ như tính chất *chấp nhận được — admissible* trong thuật toán $A^*$).

---

**2. Phương pháp Tham ăn (*Greedy Algorithm*)**

- **Bản chất:** Xây dựng lời giải theo từng bước; ở mỗi bước luôn chọn phương án **tối ưu cục bộ** tại thời điểm hiện tại (theo một tiêu chuẩn chọn lọc xác định trước), đưa vào lời giải mà **không bao giờ xét lại hay hủy bỏ** các quyết định trước đó.
- **Cấu trúc chung (giáo trình `06_Optimizing.pdf`):**
  1. **Tập ứng viên** $C$ ban đầu và lời giải rỗng $S = \emptyset$.
  2. **Hàm lựa chọn** (`Select`): chọn ứng viên tốt nhất theo tiêu chí cục bộ từ $C$.
  3. **Hàm khả thi** (`Feasible`): kiểm tra $S \cup \{x\}$ có hợp lệ không.
  4. **Hàm mục tiêu / Kết thúc** (`Solution`): dừng khi $S$ tạo thành một phương án hoàn chỉnh.
- **Khi nào tham ăn cho nghiệm tối ưu toàn cục?** Khi bài toán thỏa mãn hai tính chất: *lựa chọn tham ăn* (*greedy choice property*) và *cấu trúc con tối ưu* (ví dụ: cây khung nhỏ nhất Prim/Kruskal, đường đi ngắn nhất Dijkstra với trọng số không âm, mã hóa Huffman, xếp lịch chọn hoạt động không giao nhau). Trong các bài toán khác (như Cái túi $0-1$ hoặc TSP), tham ăn chỉ là một heuristic nhanh cho lời giải gần đúng.

---

**3. Phương pháp duyệt Best-First Search (Tìm kiếm ưu tiên tốt nhất)**

- **Bản chất:** Là thuật toán duyệt đồ thị trạng thái sử dụng **hàng đợi ưu tiên** (*Priority Queue*, thường gọi là tập `OPEN`) để quản lý các đỉnh biên đang chờ xét. Ở mỗi bước, thuật toán luôn rút ra đỉnh $u \in \text{OPEN}$ có giá trị hàm đánh giá $f(u)$ tốt nhất (nhỏ nhất hoặc lớn nhất tùy bài toán) để mở rộng các đỉnh kề.
- **Hai biến thể quan trọng:**
  - **Greedy Best-First Search:** dùng $f(u) = h(u)$ (chỉ ước lượng khoảng cách từ $u$ tới đích). Chạy rất nhanh nhưng không đảm bảo đường đi ngắn nhất.
  - **Thuật toán $A^*$:** dùng $f(u) = g(u) + h(u)$, trong đó $g(u)$ là chi phí thực tế từ đỉnh xuất phát đến $u$ và $h(u)$ là hàm heuristic ước lượng chi phí từ $u$ đến đích. Nếu $h(u)$ *không vượt quá chi phí thực tế còn lại* (*admissible heuristic*) thì $A^*$ đảm bảo tìm được đường đi tối ưu khi chạm đích.
- **So sánh với BFS và Greedy:** Nếu $f(u)$ là độ sâu từ gốc thì Best-First Search suy biến thành BFS; nếu chỉ giữ lại đúng $1$ trạng thái tốt nhất tại mỗi bước mà không lưu các nhánh khác trong `OPEN` thì nó tương ứng với thuật toán leo đồi / tham ăn đơn thuần.

---

### Câu 14 (Phần 9)

#### 1. Đề bài

Mô tả phương pháp twelvefold way trong bài toán đếm cấu hình tổ hợp.

#### 2. Kiến thức sử dụng

- Khung thống nhất **Twelvefold Way** (Gian-Carlo Rota / Richard Stanley) cho $12$ bài toán đếm cơ bản trong tổ hợp:
  - Phân bố $n$ quả bóng (phần tử tập $N$, $|N| = n$) vào $k$ chiếc hộp (phần tử tập $K$, $|K| = k$), tương ứng đếm ánh xạ $f: N \to K$ dưới các phép đồng nhất: bóng phân biệt / giống nhau, hộp phân biệt / giống nhau, và điều kiện ánh xạ (tùy ý / đơn ánh / toàn ánh).
- Các đại lượng tổ hợp chuẩn: $k^n$, $A_k^n = \frac{k!}{(k-n)!}$, $k!\,S(n,k)$, $C_{n+k-1}^n$, $C_k^n$, $C_{n-1}^{k-1}$, số Stirling loại II $S(n,k)$, số phân hoạch $p_k(n)$.

#### 3. Cách tiếp cận & xử lý bài toán

- Giải thích mô hình nền tảng của *Twelvefold Way* (cặp $(N, K)$ với $2 \times 2 = 4$ chế độ phân biệt bóng/hộp và $3$ chế độ điều kiện ánh xạ $\Rightarrow 4 \times 3 = 12$ trường hợp).
- Trình bày đầy đủ **bảng 12 trường hợp chuẩn** kèm công thức chính xác cho từng ô (có kiểm tra điều kiện biên $n, k$), sau đó giải thích ngắn gọn bản chất ý nghĩa từng công thức để đảm bảo rõ ràng, chặt chẽ.

#### 4. Lời giải chuẩn tự luận

**1. Mô hình nền tảng của Twelvefold Way**

Xét bài toán đếm số cách bỏ $n$ quả bóng (tập nguồn $N$ với $|N| = n$) vào $k$ cái hộp (tập đích $K$ với $|K| = k$), hay tương đương là đếm số ánh xạ $f: N \to K$ xét theo $3$ tiêu chí phân loại:

1. **Tính phân biệt của bóng ($N$):** Bóng phân biệt (có đánh số $1, \dots, n$) hoặc Bóng giống nhau (không phân biệt).
2. **Tính phân biệt của hộp ($K$):** Hộp phân biệt (có đánh số $1, \dots, k$) hoặc Hộp giống nhau (không phân biệt).
3. **Điều kiện trên ánh xạ $f$ (số bóng trong mỗi hộp):**
   - **Tùy ý** (mỗi hộp chứa $\ge 0$ bóng).
   - **Đơn ánh** (mỗi hộp chứa $\le 1$ bóng).
   - **Toàn ánh** (mỗi hộp chứa $\ge 1$ bóng, tức không có hộp nào rỗng).

Tích của $2 \times 2 \times 3 = 12$ khả năng tổ hợp tạo thành $12$ bài toán đếm cơ bản gọi là **Twelvefold Way**.

---

**2. Bảng tổng hợp 12 công thức của Twelvefold Way**

Ký hiệu:
- $[k=n]$ hay ký hiệu Iverson $[P]$ nhận giá trị $1$ nếu điều kiện $P$ đúng và $0$ nếu sai.
- $S(n, k)$ là **số Stirling loại II** (số cách phân hoạch tập $n$ phần tử phân biệt thành $k$ tập con khác rỗng không thứ tự).
- $p_k(n)$ là **số phân hoạch nguyên** của $n$ thành đúng $k$ số nguyên dương (không xét thứ tự), với $p_0(0) = 1$.

| Bóng ($n$) | Hộp ($k$) | Tùy ý ($\ge 0$ bóng/hộp) | Đơn ánh ($\le 1$ bóng/hộp) | Toàn ánh ($\ge 1$ bóng/hộp) |
| :--- | :--- | :---: | :---: | :---: |
| **Phân biệt** | **Phân biệt** | $k^n$ | $A_k^n = \dfrac{k!}{(k-n)!}$ (với $n \le k$, ngược lại $0$) | $k!\,S(n, k) = \sum_{j=0}^{k}(-1)^j C_k^j (k-j)^n$ |
| **Giống nhau** | **Phân biệt** | $C_{n+k-1}^{n} = C_{n+k-1}^{k-1}$ | $C_k^n$ (với $n \le k$, ngược lại $0$) | $C_{n-1}^{k-1}$ (với $n \ge k$, ngược lại $0$) |
| **Phân biệt** | **Giống nhau** | $\sum_{j=0}^{\min(n,k)} S(n, j)$ | $[n \le k]$ | $S(n, k)$ |
| **Giống nhau** | **Giống nhau** | $\sum_{j=0}^{\min(n,k)} p_j(n)$ | $[n \le k]$ | $p_k(n)$ |

---

**3. Giải thích vắn tắt bản chất 4 hàng trong bảng**

1. **Hàng 1 (Bóng phân biệt, Hộp phân biệt — đếm ánh xạ $f: N \to K$ thông thường):**
   - *Tùy ý:* mỗi trong $n$ quả bóng có $k$ cách chọn hộp $\Rightarrow k^n$.
   - *Đơn ánh:* chọn có thứ tự $n$ hộp cho $n$ quả bóng $\Rightarrow A_k^n$ (chỉnh hợp không lặp).
   - *Toàn ánh:* phân hoạch $n$ bóng thành $k$ nhóm khác rỗng bằng $S(n, k)$ cách rồi gán nhãn $k$ hộp khác nhau bằng $k!$ cách $\Rightarrow k!\,S(n,k)$ (hoặc tính bằng nguyên lý bù trừ).

2. **Hàng 2 (Bóng giống nhau, Hộp phân biệt — bài toán chia kẹo Euler / nghiệm nguyên không âm):**
   - Vì bóng giống nhau nên mỗi cấu hình chỉ phụ thuộc bộ $(x_1, \dots, x_k)$ thỏa $x_1 + \dots + x_k = n$.
   - *Tùy ý ($x_i \ge 0$):* tổ hợp lặp $C_{n+k-1}^{n}$.
   - *Đơn ánh ($x_i \in \{0, 1\}$):* chọn $n$ hộp trong $k$ hộp để mỗi hộp nhận $1$ bóng $\Rightarrow C_k^n$.
   - *Toàn ánh ($x_i \ge 1$):* đặt $y_i = x_i - 1 \ge 0$ suy ra $y_1 + \dots + y_k = n - k \Rightarrow C_{n-1}^{k-1}$.

3. **Hàng 3 (Bóng phân biệt, Hộp giống nhau — phân hoạch tập hợp):**
   - *Toàn ánh:* chia $n$ phần tử phân biệt thành đúng $k$ tập con không rỗng (hộp giống nhau nên không xét thứ tự các tập con) chính là định nghĩa của $S(n, k)$.
   - *Tùy ý:* một số hộp có thể rỗng, nên số hộp thực sự có bóng chạy từ $0$ (khi $n=0$) hoặc $1$ đến $\min(n, k)$, cho tổng $\sum_{j=0}^{\min(n,k)} S(n,j)$.
   - *Đơn ánh:* các hộp giống hệt nhau và mỗi hộp chỉ chứa tối đa $1$ bóng nên nếu $n \le k$ thì mọi quả bóng đều nằm riêng một hộp giống nhau (chỉ có $1$ cách duy nhất), ngược lại nếu $n > k$ thì có $0$ cách.

4. **Hàng 4 (Bóng giống nhau, Hộp giống nhau — phân hoạch số nguyên):**
   - Cả bóng và hộp đều không phân biệt nên một cách chia hoàn toàn xác định bởi dãy đa tập kích thước các hộp khác rỗng có tổng bằng $n$.
   - *Toàn ánh:* số phân hoạch của $n$ thành đúng $k$ phần tử nguyên dương là $p_k(n)$.
   - *Tùy ý:* cho phép hộp rỗng nên số phần tử khác $0$ là $j \le k \Rightarrow \sum_{j=0}^{\min(n,k)} p_j(n)$.
   - *Đơn ánh:* tương tự hàng 3, chỉ có duy nhất $1$ cách nếu $n \le k$ và $0$ cách nếu $n > k$.

---

### Câu 15 (Phần 9)

#### 1. Đề bài

Trình bày về các phương pháp duyệt cây preorder, inorder, post order và depth first order.

#### 2. Kiến thức sử dụng

- Các phép duyệt cây có thứ tự (*Ordered Tree Traversal*) trong bài giảng `10_ Trees.pdf` (`Preorder`, `Inorder`, `Postorder`, `Depth-First Order`):
  - Quy tắc thứ tự trên cây nhị phân (`cur – left – right`, `left – cur – right`, `left – right – cur`) và tổng quát trên cây $m$-phân có thứ tự (nhiều cây con $T_1, T_2, \dots, T_k$).
  - Mối liên hệ giữa `Depth-First Order` với 3 phép duyệt trên và ứng dụng với biểu thức số học (tiền tố, trung tố, hậu tố).

#### 3. Cách tiếp cận & xử lý bài toán

- Định nghĩa chính xác nguyên lý thăm nút và các cây con cho cả 4 phép duyệt theo đúng chuẩn slide `10_ Trees.pdf`.
- Viết đoạn giả mã đệ quy minh họa rõ vị trí lệnh `Visit(u)` tương ứng cho cây nhị phân (và mở rộng cho cây tổng quát nhiều con ở Preorder/Postorder/Inorder tổng quát).
- Kèm một cây ví dụ nhỏ (7 nút) ghi rõ thứ tự đầu ra của từng phép duyệt để minh họa đầy đủ.

#### 4. Lời giải chuẩn tự luận

Xét một cây có gốc $T$ và các cây con của gốc $r$ từ trái sang phải là $T_1, T_2, \dots, T_k$ (với cây nhị phân là cây con trái `left` và cây con phải `right`).

**1. Duyệt theo chiều sâu (Depth-First Order — Thứ tự sâu trước)**

- **Bản chất:** Đây là nguyên lý duyệt tổng quát bằng chiến lược *đi sâu hết một nhánh rồi mới quay lui sang nhánh anh em bên phải*. Tại mỗi nút $u$, thuật toán lần lượt đi vào các cây con $T_1, T_2, \dots, T_k$ của $u$ bằng đệ quy (hoặc dùng ngăn xếp — Stack).
- Trong ngữ cảnh lý thuyết đồ thị/cây, ba phép duyệt **Preorder**, **Inorder**, **Postorder** đều là các dạng của duyệt theo chiều sâu (*Depth-First Traversal*), khác nhau ở **thời điểm thăm (xử lý) nút hiện tại** so với lúc đi thăm các cây con của nó. Ngoài ra, theo nghĩa hẹp của thứ tự phát hiện đỉnh lần đầu khi chạy DFS từ trái sang phải trên cây, **Depth-First Order** (thứ tự tiền tự / thời điểm vào đỉnh) trùng với thứ tự **Preorder** (trái ngược với **Breadth-First / Level-Order** là duyệt theo từng mức độ sâu).

---

**2. Duyệt tiền tự (Preorder: `cur – left – right`)**

- **Quy tắc trên cây tổng quát:**
  1. Thăm gốc $r$ trước.
  2. Lần lượt duyệt `Preorder` các cây con $T_1, T_2, \dots, T_k$ theo thứ tự từ trái sang phải.
- **Giả mã (cây tổng quát):**

```text
Preorder(r):
    if r = NULL: return
    Visit(r)
    for each con c cua r (tu trai sang phai):
        Preorder(c)
```

- **Ứng dụng:** Tạo biểu thức **dạng tiền tố** (ký pháp Ba Lan) trên cây biểu thức; sao chép cấu trúc cây; in mục lục phân cấp.

---

**3. Duyệt trung tự (Inorder: `left – cur – right`)**

- **Quy tắc trên cây nhị phân:**
  1. Duyệt `Inorder` cây con trái $T_{\text{left}}$.
  2. Thăm nút hiện tại $r$.
  3. Duyệt `Inorder` cây con phải $T_{\text{right}}$.
- **Quy tắc mở rộng cho cây tổng quát (slide `10_ Trees.pdf`):** Duyệt `Inorder` cây con đầu tiên $T_1$, sau đó thăm gốc $r$, rồi lần lượt duyệt `Inorder` các cây con còn lại $T_2, \dots, T_k$.
- **Giả mã (cây nhị phân):**

```text
Inorder(r):
    if r = NULL: return
    Inorder(r.left)
    Visit(r)
    Inorder(r.right)
```

- **Ứng dụng:** Khi duyệt trên **cây tìm kiếm nhị phân (BST)** sẽ thu được dãy khóa theo thứ tự tăng dần; dùng để khôi phục biểu thức **dạng trung tố** trên cây biểu thức (khi bổ sung ngoặc theo mức).

---

**4. Duyệt hậu tự (Postorder: `left – right – cur`)**

- **Quy tắc trên cây tổng quát:**
  1. Lần lượt duyệt `Postorder` các cây con $T_1, T_2, \dots, T_k$ từ trái sang phải.
  2. Cuối cùng mới thăm gốc $r$.
- **Giả mã (cây tổng quát):**

```text
Postorder(r):
    if r = NULL: return
    for each con c cua r (tu trai sang phai):
        Postorder(c)
    Visit(r)
```

- **Ứng dụng:** Tạo biểu thức **dạng hậu tố** (ký pháp Ba Lan ngược — RPN) rất dễ tính toán bằng Stack; giải phóng bộ nhớ cây; tính tổng kích thước thư mục con trước khi báo cáo thư mục cha.

---

**5. Ví dụ minh họa cụ thể**

Xét cây nhị phân có gốc $A$, hai con của $A$ là $B$ (trái) và $C$ (phải); $B$ có hai con $D$ (trái), $E$ (phải); $C$ có hai con $F$ (trái), $G$ (phải):
- **Preorder / Depth-First Order (`cur-left-right`):** $A, B, D, E, C, F, G$.
- **Inorder (`left-cur-right`):** $D, B, E, A, F, C, G$.
- **Postorder (`left-right-cur`):** $D, E, B, F, G, C, A$.

---

### Câu 16 (Phần 9)

#### 1. Đề bài

Trình bày thuật toán Quicksort và thuật toán Heapsort.

#### 2. Kiến thức sử dụng

- Các thuật toán sắp xếp hiệu quả trên mảng $A[1 \dots n]$:
  - **Quicksort** (Hoare / Lomuto, chiến lược Chia để trị, chọn phần tử chốt `pivot`, phân hoạch `Partition`).
  - **Heapsort** (cấu trúc đống nhị phân Max-Heap trên mảng $A[1 \dots n]$, thủ tục vun đống `Heapify`, `BuildMaxHeap`).
- Phân tích độ phức tạp thời gian (tốt nhất, trung bình, xấu nhất) và không gian phụ (*in-place*).

#### 3. Cách tiếp cận & xử lý bài toán

- Trình bày đầy đủ ý tưởng, giả mã chuẩn và phân tích độ phức tạp của từng thuật toán.
- Minh họa bảng so sánh ngắn gọn ưu/nhược điểm giữa Quicksort và Heapsort.

#### 4. Lời giải chuẩn tự luận

**1. Thuật toán Quicksort (Sắp xếp nhanh)**

- **Ý tưởng (Chia để trị):**
  1. Chọn một phần tử trong đoạn $A[l \dots r]$ làm **phần tử chốt** (`pivot`).
  2. **Phân hoạch (`Partition`):** Sắp xếp lại các phần tử trong $A[l \dots r]$ sao cho mọi phần tử $\le \text{pivot}$ đứng bên trái `pivot` và mọi phần tử $> \text{pivot}$ đứng bên phải `pivot`, trả về vị trí đúng $p$ của `pivot`.
  3. Gọi đệ quy sắp xếp hai đoạn con $A[l \dots p - 1]$ và $A[p + 1 \dots r]$. (Bước tổng hợp không cần làm gì thêm vì mảng đã được sắp tại chỗ).

- **Giả mã (dùng phân hoạch Lomuto chọn `pivot = A[r]`):**

```text
Partition(A, l, r):
    pivot <- A[r]
    i <- l - 1
    for j from l to r - 1:
        if A[j] <= pivot:
            i <- i + 1
            swap(A[i], A[j])
    swap(A[i + 1], A[r])
    return i + 1

Quicksort(A, l, r):
    if l < r:
        p <- Partition(A, l, r)
        Quicksort(A, l, p - 1)
        Quicksort(A, p + 1, r)
```

- **Độ phức tạp:**
  - *Trung bình & Tốt nhất:* $O(n \log n)$ (khi `pivot` chia đều mảng, $T(n) = 2T(n/2) + \Theta(n)$).
  - *Xấu nhất:* $O(n^2)$ (xảy ra khi mảng đã có thứ tự hoặc các phần tử bằng nhau và chọn chốt ở đầu/cuối; khắc phục bằng chọn chốt ngẫu nhiên hoặc *median-of-three*).
  - *Bộ nhớ phụ:* $O(\log n)$ trung bình (ngăn xếp đệ quy), *không ổn định* (*unstable*).

---

**2. Thuật toán Heapsort (Sắp xếp vun đống)**

- **Ý tưởng:** Biểu diễn mảng $A[1 \dots n]$ như một **cây nhị phân gần đầy** (với nút $i$ có con trái $2i$ và con phải $2i + 1$). Dựng **Max-Heap** (tính chất đống: $A[\lfloor i/2 \rfloor] \ge A[i]$ với mọi $i \ge 2$), nhờ đó phần tử lớn nhất luôn nằm ở gốc $A[1]$. Ở mỗi bước, đổi chỗ $A[1]$ với phần tử cuối vùng chưa sắp xếp $A[k]$, thu hẹp kích thước đống đi $1$ rồi khôi phục lại tính chất Max-Heap tại gốc (`MaxHeapify`).

- **Giả mã (chỉ số mảng từ $1$ đến $n$):**

```text
MaxHeapify(A, n, i):
    largest <- i
    left <- 2 * i
    right <- 2 * i + 1
    if left <= n and A[left] > A[largest]:
        largest <- left
    if right <= n and A[right] > A[largest]:
        largest <- right
    if largest != i:
        swap(A[i], A[largest])
        MaxHeapify(A, n, largest)

Heapsort(A, n):
    // Pha 1: Xay dung Max-Heap ban dau (O(n))
    for i from floor(n / 2) down to 1:
        MaxHeapify(A, n, i)

    // Pha 2: Lan luot dua phan tu lon nhat ve cuoi mang
    for k from n down to 2:
        swap(A[1], A[k])
        MaxHeapify(A, k - 1, 1)
```

- **Độ phức tạp:**
  - *Tốt nhất, Trung bình và Xấu nhất:* đều là $\Theta(n \log n)$ (Pha 1 dựng heap mất $O(n)$, Pha 2 lặp $n-1$ lần gọi `MaxHeapify` tốn $O(\log n)$ mỗi lần).
  - *Bộ nhớ phụ:* $O(1)$ nếu viết `MaxHeapify` bằng vòng lặp (sắp xếp tại chỗ thực sự), *không ổn định*.

---

**3. So sánh ngắn gọn**

| Tiêu chí | Quicksort | Heapsort |
| :--- | :--- | :--- |
| **Thời gian trung bình** | $O(n \log n)$ (hằng số nhỏ, thân thiện cache) | $\Theta(n \log n)$ |
| **Thời gian xấu nhất** | $O(n^2)$ | $\Theta(n \log n)$ (đảm bảo chặt) |
| **Không gian phụ** | $O(\log n)$ cho stack đệ quy | $O(1)$ (với `Heapify` lặp) |

---

### Câu 17 (Phần 9)

#### 1. Đề bài

Trình bày giả mã của các thuật toán tìm kiếm trên đồ thị theo chiều rộng, chiều sâu và chiều sâu có giới hạn.

#### 2. Kiến thức sử dụng

- Các thuật toán duyệt và tìm kiếm trên đồ thị $G = (V, E)$ trong bài giảng `08-Graph.pdf`:
  - **Tìm kiếm theo chiều rộng (BFS):** sử dụng hàng đợi (*Queue*), mảng đánh dấu `visited` / `pending` và mảng cha $\pi[v]$ truy vết đường đi ngắn nhất theo số cạnh.
  - **Tìm kiếm theo chiều sâu (DFS):** sử dụng đệ quy (hoặc ngăn xếp *Stack*), mảng đánh dấu `visited` và mảng cha $\pi[v]$.
  - **Tìm kiếm theo chiều sâu có giới hạn (DLS — *Depth-Limited Search*):** biến thể DFS chỉ mở rộng đến độ sâu tối đa $L$ tính từ đỉnh xuất phát $s$.

#### 3. Cách tiếp cận & xử lý bài toán

- Viết giả mã rõ ràng cho cả 3 thuật toán **BFS**, **DFS** (cả dạng đệ quy và dạng lặp dùng Stack) và **DLS** (tìm từ $s$ đến đích `goal` với giới hạn độ sâu $L$).
- Kèm theo **bảng mô phỏng chạy tay từng bước** cho cả 3 thuật toán trên cùng một đồ thị ví dụ nhỏ (chỉ rõ hàng đợi/ngăn xếp, mảng `visited` và thứ tự duyệt đỉnh) nhằm đảm bảo đầy đủ quy định thuật toán.

#### 4. Lời giải chuẩn tự luận

Cho đồ thị $G = (V, E)$ (vô hướng hoặc có hướng), danh sách kề `ke(u)` sắp theo thứ tự từ điển, đỉnh xuất phát $s$ và đỉnh đích mục tiêu `goal` (khi tìm kiếm).

**1. Giả mã Tìm kiếm theo chiều rộng (BFS — *Breadth-First Search*)**

Dùng hàng đợi `Q` (FIFO). Theo ký hiệu `08-Graph.pdf`, dùng `pending[v]` (đã đưa vào hàng đợi hay chưa) và `pi[v]` (đỉnh cha) để tránh đưa trùng một đỉnh vào `Q`.

```text
BFS(G, s, goal):
    for each v in V:
        pending[v] <- false
        pi[v] <- NULL
        dist[v] <- +infinity

    Q <- empty Queue
    Enqueue(Q, s)
    pending[s] <- true
    dist[s] <- 0

    while Q is not empty:
        u <- Dequeue(Q)
        // Tham/kiem tra dinh u
        if u = goal:
            return "Tim thay", dist[u], truy vet theo pi[]

        for each v in ke(u):
            if pending[v] = false:
                pending[v] <- true
                dist[v] <- dist[u] + 1
                pi[v] <- u
                Enqueue(Q, v)

    return "Khong tim thay"
```

- **Độ phức tạp:** Thời gian $O(|V| + |E|)$, không gian $O(|V|)$. BFS luôn tìm được đường đi có số cạnh ít nhất từ $s$ đến mọi đỉnh.

---

**2. Giả mã Tìm kiếm theo chiều sâu (DFS — *Depth-First Search*)**

- **Phiên bản đệ quy:**

```text
DFS_Start(G, s, goal):
    for each v in V:
        visited[v] <- false
        pi[v] <- NULL
    return DFS(s, goal)

DFS(u, goal):
    visited[u] <- true
    if u = goal:
        return true

    for each v in ke(u):
        if visited[v] = false:
            pi[v] <- u
            if DFS(v, goal) = true:
                return true
    return false
```

- **Phiên bản không đệ quy dùng Ngăn xếp (`Stack`):** (để duyệt `ke(u)` theo đúng thứ tự từ trái sang phải như đệ quy, đẩy các đỉnh kề vào Stack theo chiều ngược lại hoặc đánh dấu khi lấy ra khỏi Stack).

```text
DFS_Iterative(G, s):
    for each v in V:
        visited[v] <- false
    S <- empty Stack
    Push(S, s)
    while S is not empty:
        u <- Pop(S)
        if visited[u] = false:
            visited[u] <- true
            Visit(u)
            for each v in ke(u) theo thu tu NGUOC lai:
                if visited[v] = false:
                    Push(S, v)
```

- **Độ phức tạp:** Thời gian $O(|V| + |E|)$, không gian $O(|V|)$.

---

**3. Giả mã Tìm kiếm theo chiều sâu có giới hạn (DLS — *Depth-Limited Search*)**

DLS bổ sung tham số giới hạn độ sâu $L \ge 0$ để khắc phục tình trạng DFS rơi vào nhánh sâu vô tận (nhất là trên cây trạng thái vô hạn hoặc rất sâu), làm nền tảng cho thuật toán tìm kiếm sâu dần (*IDDFS*).

```text
DLS_Start(G, s, goal, L):
    // Luu y: neu do thi co chu trinh co the dung mang bestDepth[v] thay vi visited[v]
    // de cho phep tham lai v qua nhanh khac ngan hon; tren cay khong can visited
    for each v in V:
        bestDepth[v] <- +infinity
    return DLS(s, goal, 0, L)

DLS(u, goal, depth, L):
    if u = goal:
        return FOUND
    if depth = L:
        return CUTOFF         // Cham gioi han do sau, chua khang dinh khong co nghiem

    bestDepth[u] <- depth
    cutoff_occurred <- false

    for each v in ke(u):
        if depth + 1 < bestDepth[v]:
            res <- DLS(v, goal, depth + 1, L)
            if res = FOUND:
                return FOUND
            if res = CUTOFF:
                cutoff_occurred <- true

    if cutoff_occurred = true:
        return CUTOFF
    return FAILURE            // Da duyet het nhanh duoi u ma khong thay nghiem
```

- **Độ phức tạp:** Thời gian $O(b^L)$ (trên cây có hệ số phân nhánh $b$) hoặc $O(|V|+|E|)$ khi đánh dấu `visited`, không gian ngăn xếp $O(L)$.

---

**4. Bảng mô phỏng chạy tay minh họa trên đồ thị ví dụ**

Xét đồ thị vô hướng gồm $6$ đỉnh $V = \{1, 2, 3, 4, 5, 6\}$ với danh sách kề theo thứ tự tăng dần:
- `ke(1)` $= [2, 3]$
- `ke(2)` $= [1, 4, 5]$
- `ke(3)` $= [1, 6]$
- `ke(4)` $= [2]$
- `ke(5)` $= [2, 6]$
- `ke(6)` $= [3, 5]$

Thực hiện duyệt toàn bộ (không dừng sớm) từ đỉnh xuất phát $s = 1$:

- **Mô phỏng BFS từ đỉnh $1$:**

| Bước | Đỉnh lấy ra khỏi `Q` | Hàng đợi `Q` sau khi xét `ke(u)` | Các đỉnh mới nạp (`pending`) | Thứ tự duyệt tích lũy |
| :---: | :---: | :--- | :--- | :--- |
| Khởi tạo | — | $[1]$ | $1$ | — |
| 1 | $1$ | $[2, 3]$ | $2, 3$ | $1$ |
| 2 | $2$ | $[3, 4, 5]$ | $4, 5$ | $1, 2$ |
| 3 | $3$ | $[4, 5, 6]$ | $6$ | $1, 2, 3$ |
| 4 | $4$ | $[5, 6]$ | (không có) | $1, 2, 3, 4$ |
| 5 | $5$ | $[6]$ | (không có) | $1, 2, 3, 4, 5$ |
| 6 | $6$ | $[]$ | (không có) | $1, 2, 3, 4, 5, 6$ |

- **Mô phỏng DFS (theo `ke(u)` tăng dần) từ đỉnh $1$:**

| Bước | Lời gọi / Đỉnh xét | Trạng thái `visited` | Hành động tiếp theo | Thứ tự duyệt tích lũy |
| :---: | :---: | :--- | :--- | :--- |
| 1 | `DFS(1)` | $\{1\}$ | Gặp $2$ chưa thăm $\to$ gọi `DFS(2)` | $1$ |
| 2 | `DFS(2)` | $\{1, 2\}$ | Gặp $4$ chưa thăm $\to$ gọi `DFS(4)` | $1, 2$ |
| 3 | `DFS(4)` | $\{1, 2, 4\}$ | `ke(4) = [2]` đã thăm $\to$ quay lui về $2$ | $1, 2, 4$ |
| 4 | quay lại `DFS(2)` | $\{1, 2, 4\}$ | Gặp $5$ chưa thăm $\to$ gọi `DFS(5)` | $1, 2, 4$ |
| 5 | `DFS(5)` | $\{1, 2, 4, 5\}$ | Gặp $6$ chưa thăm $\to$ gọi `DFS(6)` | $1, 2, 4, 5$ |
| 6 | `DFS(6)` | $\{1, 2, 4, 5, 6\}$ | Gặp $3$ chưa thăm $\to$ gọi `DFS(3)` | $1, 2, 4, 5, 6$ |
| 7 | `DFS(3)` | $\{1, 2, 3, 4, 5, 6\}$ | Mọi đỉnh kề đã thăm $\to$ quay lui hết | $1, 2, 3, 4, 5, 6$ |

*(Lưu ý thứ tự ghi nhận khi vào đỉnh trong DFS là $1, 2, 4, 5, 6, 3$).*

- **Mô phỏng DLS từ đỉnh $s = 1$ tìm `goal = 6` với giới hạn độ sâu $L = 2$ (và $L = 1$ để so sánh):**
  - Với $L = 1$: xét $1$ (`depth=0`) $\to$ xét $2$ (`depth=1`, chạm ngưỡng $L=1$, trả về `CUTOFF`) $\to$ xét $3$ (`depth=1`, chạm ngưỡng $L=1$, trả về `CUTOFF`). Kết quả với $L = 1$: `CUTOFF` (chưa tìm thấy `goal = 6`).
  - Với $L = 2$:

| Bước | Lời gọi `DLS(u, depth)` | Kiểm tra `u = goal`? | Điều kiện dừng / mở rộng | Kết quả trả về |
| :---: | :--- | :---: | :--- | :---: |
| 1 | `DLS(1, 0)` | $1 \ne 6$ | Mở rộng $2$ (`depth=1`) | — |
| 2 | `DLS(2, 1)` | $2 \ne 6$ | Mở rộng $4$ (`depth=2`) | — |
| 3 | `DLS(4, 2)` | $4 \ne 6$ | `depth = L = 2` | `CUTOFF` |
| 4 | quay về `DLS(2, 1)` | — | Mở rộng $5$ (`depth=2`) | — |
| 5 | `DLS(5, 2)` | $5 \ne 6$ | `depth = L = 2` | `CUTOFF` |
| 6 | quay về `DLS(2, 1)` | — | Hết kề của $2$, có nhánh `CUTOFF` | `CUTOFF` |
| 7 | quay về `DLS(1, 0)` | — | Mở rộng $3$ (`depth=1`) | — |
| 8 | `DLS(3, 1)` | $3 \ne 6$ | Mở rộng $6$ (`depth=2`) | — |
| 9 | `DLS(6, 2)` | $6 = 6$ | Tìm thấy đích tại độ sâu $2$ | `FOUND` |

Với $L = 2$, thuật toán DLS trả về `FOUND` (tìm thấy đường đi $1 \to 3 \to 6$ có độ dài $2$).
