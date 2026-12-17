# Đáp Án Chi Tiết — Kỳ 20121 (K56, Đề 1) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20121_K56.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20121 (`DSDC_CK_20121_K56.pdf`)

### Câu 1

#### 1. Đề bài
Cho tập hợp $X = \{1, 2, 3, 4, 5, 6, 7\}$.
a) Xây dựng một quan hệ $A$ nào đó trên $X$, biết $A$ có $12$ phần tử. Biểu diễn ma trận $D$ của quan hệ $A$.
b) Tìm một quan hệ tương đương có $8$ phần tử trên tập hợp $X$.

#### 2. Kiến thức sử dụng
- **Quan hệ hai ngôi và biểu diễn ma trận (Bài giảng `B3`):**
  - Quan hệ $A$ trên tập $X = \{1, 2, \dots, 7\}$ là một tập con $A \subseteq X \times X$.
  - Ma trận $D = (d_{ij})_{7 \times 7}$ của quan hệ $A$ xác định bởi $d_{ij} = 1$ nếu $(i, j) \in A$ và $d_{ij} = 0$ nếu $(i, j) \notin A$. Tổng số phần tử bằng $1$ trong $D$ chính bằng $|A|$.
- **Quan hệ tương đương và phân hoạch (Bài giảng `B3`):**
  - Quan hệ $R \subseteq X \times X$ là *quan hệ tương đương* nếu thỏa mãn $3$ tính chất: phản xạ ($\forall x \in X,\ (x, x) \in R$), đối xứng ($(x, y) \in R \implies (y, x) \in R$) và bắc cầu ($(x, y) \in R \text{ và } (y, z) \in R \implies (x, z) \in R$).
  - Mọi quan hệ tương đương trên $X$ tương ứng $1-1$ với một phân hoạch $X = X_1 \sqcup X_2 \sqcup \dots \sqcup X_m$ thành các lớp tương đương, và khi đó số cặp thuộc $R$ là $|R| = \sum_{k=1}^m |X_k|^2$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) xây dựng quan hệ kích thước $12$ và ma trận biểu diễn; ý (b) câu hỏi kiểm tra bản chất chẵn/lẻ của số phần tử trong quan hệ tương đương trên tập $7$ phần tử!
- **Hướng tư duy:**
  - Ý (a): chọn một quan hệ thật gọn và dễ kiểm đếm (ví dụ lấy $7$ cặp hàng $1$ là $(1, 1), \dots, (1, 7)$ và $5$ cặp hàng $2$ là $(2, 1), \dots, (2, 5)$) rồi viết tường minh ma trận $7 \times 7$ với tổng đúng $12$ số $1$.
  - Ý (b): **KHÔNG TỒN TẠI** quan hệ tương đương nào có $8$ phần tử trên tập $X$ gồm $7$ phần tử! Chứng minh bằng $2$ cách song song cho cực kỳ chắc chắn:
    - *Cách 1 (tính chẵn lẻ từ phản xạ và đối xứng):* Mọi quan hệ tương đương $R$ trên $X$ đều chứa $7$ cặp đường chéo $(1,1), \dots, (7,7)$ (do tính phản xạ). Các cặp ngoài đường chéo $(a, b)$ ($a \neq b$) luôn xuất hiện theo từng đôi phân biệt $\{(a, b), (b, a)\}$ (do tính đối xứng). Vậy $|R| = 7 + 2k$ ($k \in \mathbb{N}$) luôn là **số lẻ**, không thể bằng $8$!
    - *Cách 2 (qua tổng bình phương kích thước phân hoạch):* $8 = \sum |X_k|^2$ với $\sum |X_k| = 7$ vô nghiệm nguyên dương (tổng nhỏ nhất lớn hơn $7$ là $2^2 + 1^2 + 1^2 + 1^2 + 1^2 + 1^2 = 9$).
- **Lỗi dễ mất điểm:** Ở ý (b), cố gắng ghép đại $8$ cặp bất chấp làm mất tính phản xạ (chỉ lấy $6$ cặp đường chéo $+ 2$ cặp đối xứng) hoặc mất tính đối xứng (thêm đúng $1$ cặp $(1, 2)$ vào $7$ cặp đường chéo để được $8$ cặp)! Nếu làm thế là sai hoàn toàn.

#### 4. Lời giải chuẩn tự luận

**a) Xây dựng quan hệ $A$ có $12$ phần tử trên $X$ và biểu diễn ma trận $D$:**

Chọn quan hệ $A \subseteq X \times X$ gồm $12$ cặp có thứ tự sau (lấy $7$ cặp có thành phần đầu bằng $1$ và $5$ cặp đầu tiên có thành phần đầu bằng $2$):
$$A = \big\{(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (2, 1), (2, 2), (2, 3), (2, 4), (2, 5)\big\}.$$
Rõ ràng $A \subseteq X \times X$ và $|A| = 7 + 5 = 12$.

Ma trận $D = (d_{ij})_{7 \times 7}$ biểu diễn quan hệ $A$ (với $d_{ij} = 1$ nếu $(i, j) \in A$, và $d_{ij} = 0$ nếu $(i, j) \notin A$) là:
$$D = \begin{bmatrix}
1 & 1 & 1 & 1 & 1 & 1 & 1 \\
1 & 1 & 1 & 1 & 1 & 0 & 0 \\
0 & 0 & 0 & 0 & 0 & 0 & 0 \\
0 & 0 & 0 & 0 & 0 & 0 & 0 \\
0 & 0 & 0 & 0 & 0 & 0 & 0 \\
0 & 0 & 0 & 0 & 0 & 0 & 0 \\
0 & 0 & 0 & 0 & 0 & 0 & 0
\end{bmatrix}.$$

**b) Tìm một quan hệ tương đương có $8$ phần tử trên tập hợp $X$:**

**Trả lời:** **Không tồn tại** quan hệ tương đương nào trên $X = \{1, 2, 3, 4, 5, 6, 7\}$ có đúng $8$ phần tử.

*Chứng minh:*
Giả sử $R \subseteq X \times X$ là một quan hệ tương đương bất kỳ trên $X$ ($|X| = 7$). Ta phân tích cấu trúc của tập $R$:
1. **Các cặp trên đường chéo:** Do tính phản xạ của quan hệ tương đương, với mọi $i \in \{1, 2, \dots, 7\}$ ta đều phải có $(i, i) \in R$. Có đúng $7$ cặp như vậy.
2. **Các cặp ngoài đường chéo:** Ký hiệu $R' = \{(a, b) \in R \mid a \neq b\}$. Khi đó $R = \{(i, i) \mid i \in X\} \sqcup R'$, nên $|R| = 7 + |R'|$.
   Do tính đối xứng của $R$, với mọi cặp $(a, b) \in R'$ ($a \neq b$), ta cũng có $(b, a) \in R'$ và $(b, a) \neq (a, b)$. Vì vậy tập $R'$ chia thành các cặp đôi rời nhau dạng $\{(a, b), (b, a)\}$ (với $a < b$), suy ra $|R'| = 2k$ là một **số chẵn** ($k \in \mathbb{N}$).
3. Từ đó, số phần tử của mọi quan hệ tương đương $R$ trên $X$ đều có dạng:
   $$|R| = 7 + 2k \quad (k \in \mathbb{N}),$$
   tức là $|R|$ luôn phải là một **số lẻ** (và $|R| \ge 7$). Do $8$ là số chẵn nên không thể có $|R| = 8$.

*(Kiểm chứng bổ sung qua phân hoạch lớp tương đương: Nếu các lớp tương đương của $R$ có kích thước $n_1, n_2, \dots, n_m \ge 1$ với $n_1 + \dots + n_m = 7$, thì $|R| = \sum_{j=1}^m n_j^2$. Nếu tất cả $n_j = 1$ thì $|R| = 7$; nếu có ít nhất một $n_j \ge 2$ thì $n_j^2 \ge n_j + 2$, suy ra $|R| \ge 7 + 2 = 9$).*

Vậy không tồn tại quan hệ tương đương nào có $8$ phần tử trên $X$.

---

### Câu 2

#### 1. Đề bài
a) Cho $G$ là $1$ nhóm giao hoán (với $e$ là phần tử đơn vị) có đúng $n$ phần tử khác nhau là $x_1, x_2, x_3, \dots, x_n$. Chứng minh $\left(\prod_{i=1}^n x_i\right)^2 = e$.
b) Trong nhóm các phép thế $S_9$, cho phép thế sau:
$$\sigma = \begin{pmatrix} 1 & 2 & 3 & 4 & 5 & 6 & 7 & 8 & 9 \\ 3 & 8 & 6 & 9 & 1 & 7 & 5 & 2 & 4 \end{pmatrix}.$$
Tìm số nghịch thế và dấu của $\sigma^3$.

#### 2. Kiến thức sử dụng
- **Tính chất phần tử nghịch đảo trong nhóm giao hoán (Bài giảng `B7`):** Phép tương ứng $x \mapsto x^{-1}$ là một song ánh từ $G$ lên chính nó (vì $(x^{-1})^{-1} = x$). Trong nhóm giao hoán, $(ab)^2 = a^2 b^2$ và có thể sắp xếp lại thứ tự các nhân tử tùy ý.
- **Nhóm đối xứng $S_n$, tích phép thế, nghịch thế và dấu (Bài giảng `B10`):**
  - Hợp thành (tích) phép thế $\sigma^3 = \sigma \circ \sigma \circ \sigma$ tác động từ phải sang trái: $\sigma^3(k) = \sigma(\sigma(\sigma(k)))$.
  - Số nghịch thế của phép thế $\tau \in S_n$ là số cặp chỉ số $(i, j)$ sao cho $1 \le i < j \le n$ và $\tau(i) > \tau(j)$.
  - Dấu của phép thế: $\operatorname{sgn}(\tau) = (-1)^{N(\tau)}$, trong đó $N(\tau)$ là số nghịch thế của $\tau$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) là bài tập kinh điển về tích mọi phần tử của nhóm Abel hữu hạn (một dạng tổng quát của Định lý Wilson); ý (b) tính lũy thừa phép thế trong $S_9$ rồi đếm số nghịch thế và xác định dấu.
- **Hướng tư duy:**
  - Ý (a): Đặt $P = \prod_{i=1}^n x_i$. Vì $G$ giao hoán, có thể bình phương thành $P^2 = P \cdot P$, mặt khác ánh xạ $x \mapsto x^{-1}$ là song ánh trên $G$ nên $\{x_1^{-1}, \dots, x_n^{-1}\} = \{x_1, \dots, x_n\}$, suy ra $\prod_{i=1}^n x_i^{-1} = P$ (hoặc ghép cặp các phần tử với nghịch đảo của chúng, chú ý các phần tử thỏa $x_i^2 = e$ khi bình phương cũng bằng $e$). Cách dùng song ánh $x \mapsto x^{-1}$ kết hợp tính giao hoán cực kỳ sạch và không sót trường hợp.
  - Ý (b): Phân tích $\sigma$ thành các xích (chu trình) rời nhau để tính $\sigma^3$ nhanh và tránh nhầm: $\sigma = (1\; 3\; 6\; 7\; 5)(2\; 8)(4\; 9)$. Vì các xích rời nhau giao hoán với nhau:
    - $(1\; 3\; 6\; 7\; 5)^3 = (1\; 7\; 6\; 5\; 3)$? Khoan, kiểm tra cẩn thận! $1 \to 3 \to 6 \to 7$, $7 \to 5 \to 1 \to 3$, $3 \to 6 \to 7 \to 5$, $5 \to 1 \to 3 \to 6$, $6 \to 7 \to 5 \to 1$ $\implies (1\; 7\; 3\; 5\; 6)$!
    - $(2\; 8)^3 = (2\; 8)$; $(4\; 9)^3 = (4\; 9)$.
    Viết ra dạng bảng $2$ hàng cho $\sigma^3$, rồi đếm số nghịch thế từng cột từ $i = 1$ đến $9$ (không nhảy bước!) để cộng tổng $N(\sigma^3) = 26$, suy ra $\operatorname{sgn}(\sigma^3) = +1$.
- **Lỗi dễ mất điểm:** Ở ý (a) viết $\left(\prod x_i\right)^2 = \prod x_i^2$ mà quên giải thích dựa vào tính **giao hoán**; ở ý (b) đếm thiếu/thừa nghịch thế (chú ý đề hỏi *số nghịch thế* và *dấu* của **$\sigma^3$**, không phải của $\sigma$!).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $\left(\prod_{i=1}^n x_i\right)^2 = e$:**

Đặt $P = \prod_{i=1}^n x_i = x_1 x_2 \cdots x_n$.
Xét ánh xạ $f: G \to G$ xác định bởi $f(x) = x^{-1}$.
- Ánh xạ $f$ là đơn ánh: nếu $f(x) = f(y) \implies x^{-1} = y^{-1} \implies (x^{-1})^{-1} = (y^{-1})^{-1} \implies x = y$.
- Ánh xạ $f$ là toàn ánh: với mọi $y \in G$, phần tử $y^{-1} \in G$ thỏa mãn $f(y^{-1}) = (y^{-1})^{-1} = y$.
Do đó $f$ là một song ánh trên $G$, nghĩa là dãy $(x_1^{-1}, x_2^{-1}, \dots, x_n^{-1})$ chỉ là một hoán vị của dãy $(x_1, x_2, \dots, x_n)$.

Vì $G$ là nhóm giao hoán, tích các phần tử không phụ thuộc vào thứ tự nhân các nhân tử. Do đó:
$$\prod_{i=1}^n x_i^{-1} = \prod_{i=1}^n x_i = P.$$
Mặt khác, trong nhóm giao hoán ta cũng có $(ab)^{-1} = b^{-1}a^{-1} = a^{-1}b^{-1}$, và quy nạp cho $n$ phần tử được:
$$P^{-1} = (x_1 x_2 \cdots x_n)^{-1} = x_n^{-1} \cdots x_2^{-1} x_1^{-1} = x_1^{-1} x_2^{-1} \cdots x_n^{-1} = \prod_{i=1}^n x_i^{-1} = P.$$
Nhân hai vế của đẳng thức $P = P^{-1}$ với $P$, ta thu được:
$$P^2 = P \cdot P = P \cdot P^{-1} = e.$$
Vậy $\left(\prod_{i=1}^n x_i\right)^2 = e$.

**b) Tìm số nghịch thế và dấu của $\sigma^3$ trong $S_9$:**

**Bước 1: Tính $\sigma^3$:**
Từ bảng biểu diễn của $\sigma$:
$$\sigma = \begin{pmatrix} 1 & 2 & 3 & 4 & 5 & 6 & 7 & 8 & 9 \\ 3 & 8 & 6 & 9 & 1 & 7 & 5 & 2 & 4 \end{pmatrix}.$$
Phân tích $\sigma$ thành tích các chu trình (xích) rời nhau:
- $1 \mapsto 3 \mapsto 6 \mapsto 7 \mapsto 5 \mapsto 1 \implies (1\; 3\; 6\; 7\; 5)$ (xích độ dài $5$);
- $2 \mapsto 8 \mapsto 2 \implies (2\; 8)$ (chuyển vị, độ dài $2$);
- $4 \mapsto 9 \mapsto 4 \implies (4\; 9)$ (chuyển vị, độ dài $2$).

Vậy $\sigma = (1\; 3\; 6\; 7\; 5)(2\; 8)(4\; 9)$. Vì các chu trình rời nhau giao hoán với nhau nên:
$$\sigma^3 = (1\; 3\; 6\; 7\; 5)^3 (2\; 8)^3 (4\; 9)^3.$$
Tính từng lũy thừa:
- $(1\; 3\; 6\; 7\; 5)^3$:
  $1 \mapsto 3 \mapsto 6 \mapsto 7$; $7 \mapsto 5 \mapsto 1 \mapsto 3$; $3 \mapsto 6 \mapsto 7 \mapsto 5$; $5 \mapsto 1 \mapsto 3 \mapsto 6$; $6 \mapsto 7 \mapsto 5 \mapsto 1$, tức $(1\; 7\; 3\; 5\; 6)$.
- $(2\; 8)^3 = (2\; 8)^2 (2\; 8) = \operatorname{id} \cdot (2\; 8) = (2\; 8)$.
- $(4\; 9)^3 = (4\; 9)^2 (4\; 9) = \operatorname{id} \cdot (4\; 9) = (4\; 9)$.

Viết $\sigma^3$ dưới dạng bảng $2$ dòng:
$$\sigma^3 = \begin{pmatrix} 1 & 2 & 3 & 4 & 5 & 6 & 7 & 8 & 9 \\ 7 & 8 & 5 & 9 & 6 & 1 & 3 & 2 & 4 \end{pmatrix}.$$

**Bước 2: Đếm số nghịch thế $N(\sigma^3)$:**
Đếm với mỗi vị trí $i \in \{1, 2, \dots, 8\}$ số các chỉ số $j > i$ sao cho $\sigma^3(i) > \sigma^3(j)$ (tức đếm số phần tử đứng bên phải $\sigma^3(i)$ ở hàng dưới nhưng nhỏ hơn $\sigma^3(i)$):
- Với $i = 1$ ($\sigma^3(1) = 7$): các số đứng sau nhỏ hơn $7$ là $5, 6, 1, 3, 2, 4 \implies 6$ nghịch thế.
- Với $i = 2$ ($\sigma^3(2) = 8$): các số đứng sau nhỏ hơn $8$ là $5, 6, 1, 3, 2, 4 \implies 6$ nghịch thế.
- Với $i = 3$ ($\sigma^3(3) = 5$): các số đứng sau nhỏ hơn $5$ là $1, 3, 2, 4 \implies 4$ nghịch thế.
- Với $i = 4$ ($\sigma^3(4) = 9$): các số đứng sau nhỏ hơn $9$ là $6, 1, 3, 2, 4 \implies 5$ nghịch thế.
- Với $i = 5$ ($\sigma^3(5) = 6$): các số đứng sau nhỏ hơn $6$ là $1, 3, 2, 4 \implies 4$ nghịch thế.
- Với $i = 6$ ($\sigma^3(6) = 1$): không có số nào đứng sau nhỏ hơn $1 \implies 0$ nghịch thế.
- Với $i = 7$ ($\sigma^3(7) = 3$): số đứng sau nhỏ hơn $3$ là $2 \implies 1$ nghịch thế.
- Với $i = 8$ ($\sigma^3(8) = 2$): không có số nào đứng sau nhỏ hơn $2 \implies 0$ nghịch thế.

Tổng số nghịch thế của $\sigma^3$ là:
$$N(\sigma^3) = 6 + 6 + 4 + 5 + 4 + 0 + 1 + 0 = 26.$$

**Bước 3: Xác định dấu của $\sigma^3$:**
$$\operatorname{sgn}(\sigma^3) = (-1)^{N(\sigma^3)} = (-1)^{26} = +1.$$
*(Kiểm chứng độc lập qua phân tích xích: $\sigma = (1\; 3\; 6\; 7\; 5)(2\; 8)(4\; 9)$ là tích của $1$ xích độ dài $5$ (dấu $(-1)^{5-1} = +1$) và $2$ chuyển vị (mỗi chuyển vị dấu $-1$), nên $\operatorname{sgn}(\sigma) = (+1)(-1)(-1) = +1$, suy ra $\operatorname{sgn}(\sigma^3) = (\operatorname{sgn}(\sigma))^3 = (+1)^3 = +1$ — hoàn toàn khớp).*

**Kết luận:** Phép thế $\sigma^3$ có số nghịch thế là **$26$** và dấu là **$+1$** (phép thế chẵn).

---

### Câu 3

#### 1. Đề bài
a) Chứng minh rằng:
$$\mathbb{Q}(\sqrt[3]{2}, \sqrt[3]{4}) = \{a + b\sqrt[3]{2} + c\sqrt[3]{4} \mid a, b, c \in \mathbb{Q}\}$$
với $2$ phép toán cộng, nhân thông thường là một trường.
b) Trong trường $\mathbb{Z}_{997}$ giải phương trình sau:
$$\overline{213} \cdot \bar{x} + \overline{441} = \overline{159}.$$

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn trường con của $\mathbb{R}$ (Bài giảng `B12`):** Tập con $K \subseteq \mathbb{R}$ là một trường với phép cộng và nhân thông thường nếu chứa $0, 1$, đóng dưới phép cộng, phép lấy đối, phép nhân và mọi phần tử khác $0$ đều có nghịch đảo trong $K$.
- **Giải phương trình bậc nhất trong trường $\mathbb{Z}_p$ và thuật toán Euclid mở rộng (Bài giảng `B13`, `B14`):** Với $p = 997$ là số nguyên tố, phương trình $\bar{a} \cdot \bar{x} + \bar{b} = \bar{c}$ ($\bar{a} \neq \bar{0}$) có nghiệm duy nhất $\bar{x} = \bar{a}^{-1}(\bar{c} - \bar{b})$, trong đó $\bar{a}^{-1}$ tìm bằng thuật toán Euclid mở rộng.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) chứng minh mở rộng trường $\mathbb{Q}(\sqrt[3]{2})$ là một trường; ý (b) giải phương trình tuyến tính trên trường hữu hạn lớn $\mathbb{Z}_{997}$ (không thể thử tay, bắt buộc dùng thuật toán Euclid mở rộng).
- **Hướng tư duy:**
  - Ý (a): Đặt $\alpha = \sqrt[3]{2}$ ($\alpha^2 = \sqrt[3]{4}$, $\alpha^3 = 2$). Kiểm tra đủ $4$ điều kiện trường con; tìm nghịch đảo $u^{-1}$ bằng cách nhân với $w = (a^2 - 2bc) + (2c^2 - ab)\alpha + (b^2 - ac)\alpha^2$ được $u \cdot w = D = a^3 + 2b^3 + 4c^3 - 6abc$, rồi chứng minh $D \neq 0$ khi $(a, b, c) \neq (0, 0, 0)$ bằng phương pháp xuống thang chia hết cho $2$.
  - Ý (b): Chuyển vế $\overline{213} \cdot \bar{x} = \overline{159} - \overline{441} = \overline{-282} = \overline{715}$. Tìm $\overline{213}^{-1}$ trên $\mathbb{Z}_{997}$ bằng thuật toán Euclid mở rộng ($997 = 4 \cdot 213 + 145 \dots$), thu được $\overline{213}^{-1} = \overline{220}$. Cuối cùng nhân $\overline{220} \cdot \overline{715} \bmod 997 = \overline{771}$ và thử lại vào phương trình gốc.
- **Lỗi dễ mất điểm:** Ở ý (a) bỏ qua chứng minh mẫu số $D = a^3 + 2b^3 + 4c^3 - 6abc \neq 0$; ở ý (b) nhầm dấu khi tính $\overline{159} - \overline{441} \pmod{997}$, tính sai bước thế ngược Euclid, hoặc nhân sai $220 \cdot 715 \bmod 997$.

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $K = \mathbb{Q}(\sqrt[3]{2}, \sqrt[3]{4}) = \{a + b\sqrt[3]{2} + c\sqrt[3]{4} \mid a, b, c \in \mathbb{Q}\}$ là một trường:**

Đặt $\alpha = \sqrt[3]{2}$, suy ra $\alpha^2 = \sqrt[3]{4}$ và $\alpha^3 = 2$. Khi đó $K = \{a + b\alpha + c\alpha^2 \mid a, b, c \in \mathbb{Q}\} \subseteq \mathbb{R}$.
Vì $K$ là tập con của trường $(\mathbb{R}, +, \cdot)$, phép cộng và nhân trên $K$ tự động có tính kết hợp, giao hoán và phân phối. Ta kiểm tra $4$ điều kiện của trường con:

1. **Chứa $0$ và $1$ ($1 \neq 0$):**
   - $0 = 0 + 0\alpha + 0\alpha^2 \in K$; $1 = 1 + 0\alpha + 0\alpha^2 \in K$; và $1 \neq 0$.

2. **Tính đóng dưới phép cộng và phép lấy phần tử đối:**
   Với $u = a + b\alpha + c\alpha^2 \in K$ và $v = a' + b'\alpha + c'\alpha^2 \in K$ ($a, b, c, a', b', c' \in \mathbb{Q}$):
   - $u + v = (a + a') + (b + b')\alpha + (c + c')\alpha^2 \in K$ (do $a + a', b + b', c + c' \in \mathbb{Q}$);
   - $-u = (-a) + (-b)\alpha + (-c)\alpha^2 \in K$ (do $-a, -b, -c \in \mathbb{Q}$).

3. **Tính đóng dưới phép nhân:**
   Thay $\alpha^3 = 2$ và $\alpha^4 = 2\alpha$, ta tính:
   $$\begin{aligned}
   u \cdot v &= (a + b\alpha + c\alpha^2)(a' + b'\alpha + c'\alpha^2) \\
             &= aa' + (ab' + ba')\alpha + (ac' + bb' + ca')\alpha^2 + (bc' + cb')\alpha^3 + cc'\alpha^4 \\
             &= (aa' + 2bc' + 2cb') + (ab' + ba' + 2cc')\alpha + (ac' + bb' + ca')\alpha^2 \in K,
   \end{aligned}$$
   vì cả $3$ hệ số mới đều thuộc $\mathbb{Q}$.

4. **Tồn tại phần tử nghịch đảo trong $K$ cho mọi $u \in K \setminus \{0\}$:**
   Cho $u = a + b\alpha + c\alpha^2 \neq 0$ ($a, b, c \in \mathbb{Q}$ không đồng thời bằng $0$). Xét phần tử:
   $$w = (a^2 - 2bc) + (2c^2 - ab)\alpha + (b^2 - ac)\alpha^2 \in K.$$
   Tính trực tiếp tích $u \cdot w$ (với $\alpha^3 = 2$, $\alpha^4 = 2\alpha$):
   $$\begin{aligned}
   u \cdot w &= \big[a(a^2 - 2bc) + 2b(b^2 - ac) + 2c(2c^2 - ab)\big] \\
             &\quad + \big[a(2c^2 - ab) + b(a^2 - 2bc) + 2c(b^2 - ac)\big]\alpha \\
             &\quad + \big[a(b^2 - ac) + b(2c^2 - ab) + c(a^2 - 2bc)\big]\alpha^2 \\
             &= (a^3 + 2b^3 + 4c^3 - 6abc) + (2ac^2 - a^2b + a^2b - 2b^2c + 2b^2c - 2ac^2)\alpha \\
             &\quad + (ab^2 - a^2c + 2bc^2 - ab^2 + a^2c - 2bc^2)\alpha^2 \\
             &= a^3 + 2b^3 + 4c^3 - 6abc.
   \end{aligned}$$
   Đặt $D = a^3 + 2b^3 + 4c^3 - 6abc \in \mathbb{Q}$.

   *Chứng minh $D \neq 0$:* Giả sử phản chứng $D = 0$. Quy đồng mẫu số chung dương $M$ của $a, b, c$ và chia cho ước chung lớn nhất, ta thu được bộ ba số nguyên $(p, q, r) \neq (0, 0, 0)$ với $\gcd(p, q, r) = 1$ thỏa mãn:
   $$p^3 + 2q^3 + 4r^3 = 6pqr.$$
   - Từ $p^3 = 2(3pqr - q^3 - 2r^3)$, suy ra $2 \mid p^3 \implies 2 \mid p$. Đặt $p = 2p_1$ ($p_1 \in \mathbb{Z}$).
   - Thay vào phương trình và chia hai vế cho $2$: $4p_1^3 + q^3 + 2r^3 = 6p_1 q r \implies q^3 = 2(3p_1 q r - 2p_1^3 - r^3)$, suy ra $2 \mid q$. Đặt $q = 2q_1$ ($q_1 \in \mathbb{Z}$).
   - Thay vào phương trình trên và chia hai vế cho $2$: $2p_1^3 + 4q_1^3 + r^3 = 6p_1 q_1 r \implies r^3 = 2(3p_1 q_1 r - p_1^3 - 2q_1^3)$, suy ra $2 \mid r$.
   Như vậy $2$ là ước chung của $p, q, r$, mâu thuẫn với $\gcd(p, q, r) = 1$. Do đó $D \neq 0$.

   Chia hai vế của $u \cdot w = D$ cho $D \in \mathbb{Q} \setminus \{0\}$, ta được:
   $$u^{-1} = \frac{a^2 - 2bc}{D} + \frac{2c^2 - ab}{D}\sqrt[3]{2} + \frac{b^2 - ac}{D}\sqrt[3]{4} \in K.$$
   Hiển nhiên $u \cdot u^{-1} = u^{-1} \cdot u = 1$.

Vậy $(K, +, \cdot)$ là một trường.

**b) Giải phương trình $\overline{213} \cdot \bar{x} + \overline{441} = \overline{159}$ trong trường $\mathbb{Z}_{997}$:**

**Bước 1: Chuyển vế rút gọn phương trình:**
$$\overline{213} \cdot \bar{x} = \overline{159} - \overline{441} = \overline{159 - 441} = \overline{-282}.$$
Vì $-282 + 997 = 715$, phương trình trở thành:
$$\overline{213} \cdot \bar{x} = \overline{715}.$$

**Bước 2: Tìm phần tử nghịch đảo $\overline{213}^{-1}$ trong $\mathbb{Z}_{997}$ bằng thuật toán Euclid mở rộng:**
Thực hiện các phép chia có dư liên tiếp:
$$\begin{aligned}
997 &= 4 \cdot 213 + 145 \\
213 &= 1 \cdot 145 + 68 \\
145 &= 2 \cdot 68 + 9 \\
68 &= 7 \cdot 9 + 5 \\
9 &= 1 \cdot 5 + 4 \\
5 &= 1 \cdot 4 + 1 \\
4 &= 4 \cdot 1 + 0.
\end{aligned}$$
Suy ra $\gcd(213, 997) = 1$. Thế ngược từ dưới lên để biểu diễn $1$ theo $213$ và $997$:
$$\begin{aligned}
1 &= 5 - 1 \cdot 4 \\
  &= 5 - (9 - 1 \cdot 5) = 2 \cdot 5 - 9 \\
  &= 2 \cdot (68 - 7 \cdot 9) - 9 = 2 \cdot 68 - 15 \cdot 9 \\
  &= 2 \cdot 68 - 15 \cdot (145 - 2 \cdot 68) = 32 \cdot 68 - 15 \cdot 145 \\
  &= 32 \cdot (213 - 1 \cdot 145) - 15 \cdot 145 = 32 \cdot 213 - 47 \cdot 145 \\
  &= 32 \cdot 213 - 47 \cdot (997 - 4 \cdot 213) \\
  &= 220 \cdot 213 - 47 \cdot 997.
\end{aligned}$$
Lấy modulo $997$, ta được $220 \cdot 213 \equiv 1 \pmod{997}$, suy ra $\overline{213}^{-1} = \overline{220}$.
*(Kiểm chứng: $220 \cdot 213 = 46860 = 47 \cdot 997 + 1$).*

**Bước 3: Nhân hai vế phương trình với $\overline{220}$:**
$$\bar{x} = \overline{220} \cdot \overline{715} = \overline{157300}.$$
Thực hiện phép chia có dư $157300$ cho $997$:
- $157300 = 157 \cdot 997 + 771$ (vì $157 \cdot 997 = 157 \cdot (1000 - 3) = 157000 - 471 = 156529$, và $157300 - 156529 = 771$).

Do đó $\bar{x} = \overline{771}$.

**Kiểm chứng lại nghiệm:**
$$213 \cdot 771 + 441 = 164223 + 441 = 164664 = 165 \cdot 997 + 159 \equiv 159 \pmod{997}.$$

**Kết luận:** Nghiệm duy nhất của phương trình trong $\mathbb{Z}_{997}$ là **$\bar{x} = \overline{771}$**.

---

### Câu 4

#### 1. Đề bài
a) Vẽ biểu đồ Hasse cho đại số Boole $B$ trên tập có $3$ phần tử $X = \{1, 2, 3\}$.
b) Tìm tất cả các đại số Boole con của $B$.

#### 2. Kiến thức sử dụng
- **Đại số Boole các tập con $\mathcal{P}(X)$ (Bài giảng `B18`):** Với $X = \{1, 2, 3\}$, tập các tập con $B = \mathcal{P}(X)$ cùng các phép toán hợp $\cup$, giao $\cap$, lấy phần bù $A' = X \setminus A$, phần tử nhỏ nhất $\emptyset$, phần tử lớn nhất $X$, và thứ tự bao hàm $\subseteq$ là một đại số Boole có $2^3 = 8$ phần tử.
- **Đại số Boole con (Bài giảng `B18`):** Tập con $S \subseteq B$ là một *đại số Boole con* của $B$ nếu:
  1. $\emptyset \in S$ và $X \in S$ (chứa $0_B$ và $1_B$);
  2. $\forall A, C \in S,\ A \cup C \in S$ và $A \cap C \in S$;
  3. $\forall A \in S,\ A' = X \setminus A \in S$.
- **Định lý biểu diễn Stone hữu hạn và phân loại đại số Boole con:** Mọi đại số Boole con $S$ của $B = \mathcal{P}(X)$ đều phải có số phần tử là $2^k$ ($k \le |X| = 3$), và các nguyên tử của $S$ tạo thành một phân hoạch của $X$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Vẽ biểu đồ Hasse hình lập phương $3$ chiều của $\mathcal{P}(\{1, 2, 3\})$ và liệt kê toàn bộ các đại số Boole con.
- **Hướng tư duy:**
  - Ý (a): Xếp $8$ tập con theo $4$ tầng lực lượng ($0, 1, 2, 3$ phần tử): tầng $0$: $\emptyset$; tầng $1$: $\{1\}, \{2\}, \{3\}$; tầng $2$: $\{1,2\}, \{1,3\}, \{2,3\}$; tầng $3$: $\{1, 2, 3\}$. Nối các cạnh phủ $A \subset A \cup \{i\}$.
  - Ý (b): Để không bỏ sót hoặc kể thừa dàn con không phải đại số Boole con, dùng đúng **phân hoạch của $X = \{1, 2, 3\}$** (hoặc xét theo số phần tử $2^k$ với $k \in \{1, 2, 3\}$, lưu ý $k=0$ không xảy ra vì $0_B = \emptyset \neq X = 1_B$ nên $S$ phải chứa ít nhất $2$ phần tử $\emptyset$ và $X$):
    - $k = 1$ ($|S| = 2$): chỉ có $S_1 = \{\emptyset, X\}$.
    - $k = 2$ ($|S| = 4$): $S$ có dạng $\{\emptyset, A, A', X\}$ với $\emptyset \neq A \subsetneq X$. Vì có $6$ tập con thực sự khác rỗng và chia thành $3$ cặp bù nhau ($\{1\}-\{2,3\}$, $\{2\}-\{1,3\}$, $\{3\}-\{1,2\}$), có đúng $3$ đại số Boole con $4$ phần tử.
    - $k = 3$ ($|S| = 8$): chỉ có $S_5 = B = \mathcal{P}(X)$.
    Tổng cộng có đúng **$5$ đại số Boole con** (bằng số Bell $B_3 = 5$!).
- **Lỗi dễ mất điểm:** Quên kiểm chứng $S$ phải chứa cả $\emptyset$ và $X$, hoặc nhầm lẫn đưa thêm các dàn con không có $0_B, 1_B$ (như $\{\{1\}, \{1, 2\}\}$) hoặc không đóng phép lấy phần bù (như $\{\emptyset, \{1\}, X\}$); hoặc đếm trùng hai cặp bù nhau thành $6$ đại số Boole con cấp $4$ thay vì $3$.

#### 4. Lời giải chuẩn tự luận

**a) Biểu đồ Hasse của đại số Boole $B = \mathcal{P}(\{1, 2, 3\})$:**

Đại số Boole $B = (\mathcal{P}(X), \cup, \cap, ', \emptyset, X)$ gồm $2^3 = 8$ tập con của $X = \{1, 2, 3\}$ với quan hệ thứ tự bao hàm $\subseteq$. Biểu đồ Hasse của $B$ (dạng hình lập phương $4$ tầng theo số phần tử) như sau:

```text
               {1, 2, 3}
              /    |    \
             /     |     \
        {1, 2}  {1, 3}  {2, 3}
         |  \   /   \   /  |
         |   \ /     \ /   |
         |    X       X    |
         |   / \     / \   |
         |  /   \   /   \  |
         {1}     {2}     {3}
           \      |      /
            \     |     /
                  ∅
```
*(Các cạnh phủ cụ thể: $\emptyset \prec \{1\}, \{2\}, \{3\}$; $\{1\} \prec \{1, 2\}, \{1, 3\}$; $\{2\} \prec \{1, 2\}, \{2, 3\}$; $\{3\} \prec \{1, 3\}, \{2, 3\}$; và $\{1, 2\}, \{1, 3\}, \{2, 3\} \prec \{1, 2, 3\}$).*

**b) Tìm tất cả các đại số Boole con của $B$:**

Một tập con $S \subseteq B$ là một đại số Boole con của $B$ khi và chỉ khi:
1. $\emptyset \in S$ và $X \in S$;
2. $S$ đóng dưới các phép toán $\cup$, $\cap$ và phép lấy phần bù $A' = X \setminus A$.

Vì bản thân $(S, \cup, \cap, ', \emptyset, X)$ là một đại số Boole hữu hạn (với $\emptyset \neq X$), theo định lý biểu diễn đại số Boole hữu hạn, số phần tử $|S|$ bắt buộc phải có dạng $2^k$ với $1 \le k \le 3$, tức là $|S| \in \{2, 4, 8\}$. Ta xét hết tất cả các trường hợp:

1. **Trường hợp $|S| = 2$ ($k = 1$):**
   Vì $\emptyset \in S$ và $X \in S$, nên bắt buộc $S$ chỉ gồm hai phần tử này:
   $$S_1 = \{\emptyset,\; \{1, 2, 3\}\}.$$
   *Kiểm tra:* Đóng dưới $\cup, \cap$ và $\emptyset' = X,\ X' = \emptyset \in S_1$. Vậy $S_1$ là đại số Boole con.

2. **Trường hợp $|S| = 4$ ($k = 2$):**
   Ngoài $\emptyset$ và $X$, $S$ phải chứa một tập con thực sự khác rỗng $A \in B \setminus \{\emptyset, X\}$. Khi đó phần bù $A' = X \setminus A$ cũng phải thuộc $S$ (và $A' \notin \{\emptyset, A, X\}$ vì $X \neq \emptyset$ và $A \neq X \setminus A$).
   Do $S$ đã đủ $4$ phần tử $\{\emptyset, A, A', X\}$, ta kiểm tra tập này luôn đóng dưới $\cup, \cap$ và $'$:
   - $A \cup A' = X \in S$, $A \cap A' = \emptyset \in S$;
   - $(A')' = A \in S$.
   Mỗi cặp $\{A, A'\}$ tạo ra một đại số Boole con duy nhất (không phụ thuộc chọn $A$ hay $A'$). Có $6$ tập con thực sự khác rỗng chia thành đúng **$3$ cặp bù nhau**, tương ứng với $3$ đại số Boole con:
   - $S_2 = \big\{\emptyset,\; \{1\},\; \{2, 3\},\; \{1, 2, 3\}\big\}$;
   - $S_3 = \big\{\emptyset,\; \{2\},\; \{1, 3\},\; \{1, 2, 3\}\big\}$;
   - $S_4 = \big\{\emptyset,\; \{3\},\; \{1, 2\},\; \{1, 2, 3\}\big\}$.

3. **Trường hợp $|S| = 8$ ($k = 3$):**
   Vì $|B| = 8$, đại số Boole con có $8$ phần tử duy nhất là chính toàn bộ $B$:
   $$S_5 = B = \big\{\emptyset,\; \{1\},\; \{2\},\; \{3\},\; \{1, 2\},\; \{1, 3\},\; \{2, 3\},\; \{1, 2, 3\}\big\}.$$
   *(Chứng minh không còn trường hợp nào khác: giả sử $S$ chứa ít nhất $2$ tập con khác nhau không bù nhau $A, C \notin \{\emptyset, X\}$ sao cho $|S| > 4$, khi đó giao của các phần tử khác rỗng tối tiểu trong $S$ sinh ra phân hoạch gồm $3$ nguyên tử đơn phần tử $\{1\}, \{2\}, \{3\}$, suy ra $S$ chứa cả $\{1\}, \{2\}, \{3\}$, từ đó đóng dưới phép hợp sinh ra toàn bộ $8$ phần tử của $B$).*

**Kết luận:** Đại số Boole $B = \mathcal{P}(\{1, 2, 3\})$ có tất cả **$5$ đại số Boole con** là $S_1, S_2, S_3, S_4, S_5$ như đã liệt kê ở trên.

---

### Câu 5

#### 1. Đề bài
Phát biểu $2$ ứng dụng của lý thuyết vành và trường trong khoa học và thực tiễn.

#### 2. Kiến thức sử dụng
- **Ứng dụng của vành, trường hữu hạn, vành đa thức và Định lý Trung Hoa (Bài giảng `B12`, `B13`, `B14`, `B15`):** Mã hóa sửa lỗi dữ liệu số, mật mã khóa công khai và mật mã khối.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết gắn kết môn Đại số đại cương với ứng dụng thực tiễn (đặc biệt trong Công nghệ thông tin và Toán tin).
- **Hướng tư duy:** Chọn $2$ ứng dụng tiêu biểu, trình bày rõ ràng **cơ sở đại số** (dùng vành/trường gì, phép toán gì) và **vai trò thực tiễn** (giải quyết bài toán gì):
  1. **Mã kiểm tra và sửa lỗi trong truyền thông và lưu trữ dữ liệu (Mã vòng CRC, mã Reed–Solomon, mã BCH):** Dùng cấu trúc vành thương đa thức $\mathbb{Z}_2[x]/(g(x))$ và trường hữu hạn $\mathbb{F}_{2^m}$.
  2. **Mật mã học và an toàn thông tin (hệ mã khối AES và hệ mật mã khóa công khai RSA):** Dùng trường hữu hạn $\mathbb{F}_{2^8} \cong \mathbb{Z}_2[x]/(x^8 + x^4 + x^3 + x + 1)$ trong thuật toán mã hóa chuẩn `AES` (tính nghịch đảo trong hộp thế `S-box` và nhân đa thức trong bước `MixColumns`), hoặc dùng vành $\mathbb{Z}_n$ cùng Định lý Trung Hoa về phần dư trong `RSA` (tăng tốc giải mã `CRT-RSA`).
- **Lỗi dễ mất điểm:** Chỉ nêu tên chung chung ("dùng trong mật mã", "dùng trong truyền tin") mà không nêu rõ cụ thể cấu trúc vành/trường nào được sử dụng.

#### 4. Lời giải chuẩn tự luận

Dưới đây là $2$ ứng dụng tiêu biểu của lý thuyết vành và trường trong khoa học máy tính, viễn thông và an toàn thông tin:

**Ứng dụng 1: Mã phát hiện và sửa lỗi trong truyền tin và lưu trữ dữ liệu (Mã vòng `CRC`, `Reed–Solomon`, `BCH`)**
- **Cơ sở toán học:** Dữ liệu nhị phân độ dài $n$ bit được biểu diễn thành đa thức $m(x)$ trong vành đa thức $\mathbb{Z}_2[x]$ (hoặc $\mathbb{F}_{q}[x]$). Các từ mã của một mã vòng (cyclic code) là các phần tử thuộc một **ideal** sinh bởi đa thức sinh $g(x)$ trong vành thương $\mathbb{Z}_2[x]/(x^n - 1)$; còn mã `Reed–Solomon` sử dụng phép nội suy và chia đa thức trên **trường hữu hạn** $\mathbb{F}_{2^m}$ (đặc số $2$).
- **Ứng dụng thực tiễn:** Cho phép phát hiện sai bit truyền dẫn trong các giao thức mạng (Ethernet, Wi-Fi, USB dùng `CRC-32`) và tự động khôi phục dữ liệu bị xước/nhiễu trên mã `QR`, đĩa `CD/DVD/Blu-ray`, hệ thống lưu trữ phân tán `RAID` và truyền thông vệ tinh/không gian sâu (dùng mã `Reed–Solomon`).

**Ứng dụng 2: Mật mã học hiện đại (Chuẩn mã hóa `AES` và hệ mật mã `RSA`)**
- **Cơ sở toán học:**
  - Trong chuẩn mã hóa đối xứng `AES` (Advanced Encryption Standard), mỗi byte dữ liệu ($8$ bit) được xem là một phần tử của **trường hữu hạn** $\mathbb{F}_{2^8} = \mathbb{Z}_2[x]/(x^8 + x^4 + x^3 + x + 1)$ (trong đó đa thức $x^8 + x^4 + x^3 + x + 1$ bất khả quy trên $\mathbb{Z}_2$). Các bước biến đổi phi tuyến (`SubBytes`) thực chất là phép tìm **phần tử nghịch đảo** trên trường $\mathbb{F}_{2^8}$, còn bước trộn cột (`MixColumns`) là phép nhân ma trận trong vành đa thức trên $\mathbb{F}_{2^8}$.
  - Trong hệ mật mã khóa công khai `RSA`, phép mã hóa và giải mã thực hiện phép lũy thừa trên vành $\mathbb{Z}_n$ ($n = pq$); việc giải mã tối ưu sử dụng đẳng cấu vành $\mathbb{Z}_{pq} \cong \mathbb{Z}_p \times \mathbb{Z}_q$ theo **Định lý Trung Hoa về phần dư** (`CRT-RSA`) giúp tăng tốc độ tính toán lên khoảng $4$ lần.
- **Ứng dụng thực tiễn:** Bảo mật giao dịch ngân hàng, chữ ký số, giao thức kết nối web an toàn (`HTTPS/TLS`), bảo vệ dữ liệu đĩa cứng và truyền thông quân sự – dân dụng.
