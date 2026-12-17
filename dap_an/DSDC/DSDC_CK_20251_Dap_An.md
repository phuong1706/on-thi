# Đáp Án Chi Tiết — Kỳ 20251 (Đề 1 & Đề 2) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20251.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20251 (`DSDC_CK_20251.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
Cho tập hợp $X = \{F, A, M, I\}$.
a) Định nghĩa một quan hệ thứ tự trên tập hợp $X$.
b) Vẽ các biểu đồ Hasse tương ứng với các quan hệ thứ tự trên $X$ sao cho với quan hệ thứ tự đó có $2$ phần tử tối đại và $1$ phần tử tối tiểu.

#### 2. Kiến thức sử dụng
- **Định nghĩa quan hệ thứ tự (Bài giảng `B3`, `B16`):** Quan hệ hai ngôi $\preceq$ trên tập hợp $X$ (tức $\preceq \; \subseteq X \times X$) là một quan hệ thứ tự nếu thỏa mãn $3$ tính chất: phản xạ, phản đối xứng và bắc cầu.
- **Phần tử tối đại, phần tử tối tiểu (Bài giảng `B16`):** Trong tập sắp thứ tự $(X, \preceq)$:
  - Phần tử $a \in X$ là *phần tử tối đại* nếu không tồn tại $x \in X$ sao cho $a \preceq x$ và $x \neq a$.
  - Phần tử $b \in X$ là *phần tử tối tiểu* nếu không tồn tại $x \in X$ sao cho $x \preceq b$ và $x \neq b$.
- **Quan hệ phủ và biểu đồ Hasse (Bài giảng `B16`):** Phần tử $y$ phủ $x$ (ký hiệu $x \prec y$) nếu $x \preceq y$, $x \neq y$ và không tồn tại $z \in X$ sao cho $x \prec z \prec y$. Biểu đồ Hasse bỏ qua các khuyên phản xạ và các cạnh suy ra từ tính bắc cầu, đồng thời quy ước phần tử lớn hơn nằm phía trên.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) kiểm tra thuộc lòng định nghĩa chặt chẽ; ý (b) yêu cầu phân loại cấu trúc tập sắp thứ tự hữu hạn $4$ phần tử dựa vào số phần tử tối đại và tối tiểu.
- **Hướng tư duy:**
  - Ở ý (a), phải viết đầy đủ lượng từ $\forall x, y, z \in X$ cho cả $3$ tiên đề; nếu thiếu lượng từ hoặc nhầm phản đối xứng với đối xứng sẽ bị trừ điểm.
  - Ở ý (b), với $4$ phần tử mà có $2$ phần tử tối đại ($u, v$) và $1$ phần tử tối tiểu ($m$), phần tử còn lại $w$ không thể vừa tối tiểu vừa tối đại nên phải nằm giữa. Do $X$ hữu hạn và chỉ có một phần tử tối tiểu $m$, nên mọi phần tử đều lớn hơn hoặc bằng $m$ (tức $m$ là phần tử nhỏ nhất). Xét xem $w$ nằm dưới $1$ phần tử tối đại hay cả $2$ phần tử tối đại để tìm hết các dạng cấu trúc.
- **Lỗi dễ mất điểm:** Chỉ vẽ $1$ sơ đồ Hasse mà quên xét đủ các cấu trúc có thể; hoặc vẽ thêm cạnh bắc cầu $m - u$ khi đã có $m \prec w \prec u$.

#### 4. Lời giải chuẩn tự luận

**a) Định nghĩa một quan hệ thứ tự trên tập hợp $X$:**

Một quan hệ hai ngôi $R$ trên tập hợp $X = \{F, A, M, I\}$ (tức là một tập con $R \subseteq X \times X$, thường ký hiệu $x R y$ hoặc $x \preceq y$ khi $(x, y) \in R$) được gọi là một **quan hệ thứ tự** trên $X$ nếu $R$ đồng thời thỏa mãn $3$ tính chất sau:
1. **Tính phản xạ:** Với mọi $x \in X$, ta có $(x, x) \in R$ (tức là $x \preceq x$).
2. **Tính phản đối xứng:** Với mọi $x, y \in X$, nếu $(x, y) \in R$ và $(y, x) \in R$ thì $x = y$ (tức là nếu $x \preceq y$ và $y \preceq x$ thì $x = y$).
3. **Tính bắc cầu:** Với mọi $x, y, z \in X$, nếu $(x, y) \in R$ và $(y, z) \in R$ thì $(x, z) \in R$ (tức là nếu $x \preceq y$ và $y \preceq z$ thì $x \preceq z$).

**b) Các biểu đồ Hasse trên $X$ có $2$ phần tử tối đại và $1$ phần tử tối tiểu:**

Giả sử quan hệ thứ tự $\preceq$ trên $X$ ($|X| = 4$) có đúng $2$ phần tử tối đại là $u, v$ ($u \neq v$) và đúng $1$ phần tử tối tiểu là $m$.
- Vì một phần tử không thể đồng thời vừa là phần tử tối tiểu duy nhất (khi đó cả $3$ phần tử còn lại đều không tối tiểu, suy ra $u, v$ không thể không so sánh với $m$, và nếu $m$ đồng thời tối đại thì $m$ tách rời với phần còn lại, dẫn tới thành phần còn lại phải có thêm phần tử tối tiểu khác — vô lý). Do đó $m \notin \{u, v\}$.
- Đặt phần tử thứ tư là $w \in X \setminus \{m, u, v\}$. Vì $X$ hữu hạn và $m$ là phần tử tối tiểu duy nhất, mọi phần tử $x \in X$ đều có một phần tử tối tiểu nằm dưới hoặc bằng nó, nên $m \preceq x$ với mọi $x \in X$ ($m$ là phần tử nhỏ nhất).
- Vì $w$ không phải phần tử tối đại nên phải tồn tại ít nhất một phần tử lớn hơn hẳn $w$, phần tử đó chỉ có thể là $u$ hoặc $v$ (vì $m \prec w$). Không thể có $u \preceq v$ hay $v \preceq u$ vì cả $u$ và $v$ đều tối đại.

Xét số phần tử tối đại nằm phía trên $w$, ta thu được đúng **$2$ dạng biểu đồ Hasse** (sai khác nhau một đẳng cấu thứ tự):

- **Dạng 1 (chữ Y lệch):** $w$ chỉ đứng dưới đúng $1$ phần tử tối đại (chẳng hạn $w \prec u$), còn $v$ phủ trực tiếp $m$ ($m \prec v$ và $w, v$ không so sánh được với nhau). Các quan hệ phủ là: $m \prec w$, $w \prec u$, $m \prec v$.
  Ví dụ gắn nhãn $m = F$, $w = A$, $u = M$, $v = I$:

```text
      M
      |
      A     I
       \   /
        \ /
         F
```

  *(Số lượng quan hệ thứ tự có gắn nhãn thuộc Dạng 1: chọn $m$ có $4$ cách, chọn $w$ có $3$ cách, chọn $u$ có $2$ cách, phần tử cuối là $v$ có $1$ cách $\Rightarrow 4 \times 3 \times 2 \times 1 = 24$ quan hệ).*

- **Dạng 2 (chữ Y cân):** $w$ đứng dưới cả $2$ phần tử tối đại ($w \prec u$ và $w \prec v$), và $m \prec w$. Khi đó cạnh $m - u$ và $m - v$ là bắc cầu qua $w$ nên không vẽ trong biểu đồ Hasse.
  Ví dụ gắn nhãn $m = F$, $w = A$, $u = M$, $v = I$:

```text
      M     I
       \   /
        \ /
         A
         |
         F
```

  *(Số lượng quan hệ thứ tự có gắn nhãn thuộc Dạng 2: chọn $m$ có $4$ cách, chọn $w$ có $3$ cách, cặp $\{u, v\}$ không phân biệt thứ tự vai trò có $1$ cách $\Rightarrow 4 \times 3 = 12$ quan hệ).*

**Kết luận:** Có tất cả **$2$ dạng cấu trúc biểu đồ Hasse** thỏa mãn yêu cầu đề bài (tổng cộng $24 + 12 = 36$ quan hệ thứ tự có phân biệt nhãn trên $X = \{F, A, M, I\}$).

---

### Câu 2 (2đ)

#### 1. Đề bài
Các sinh viên Toán tin K69 tập trung học quân sự tại sân vận động Bách khoa. Khi giáo viên hô $5$ hàng tập hợp thì thấy dư $2$ sinh viên, giáo viên hô $7$ hàng tập hợp thì dư $1$ sinh viên, giáo viên hô $9$ hàng tập hợp thì dư $7$ sinh viên. Hỏi trên sân vận động lúc đó có bao nhiêu sinh viên Toán tin K69 biết rằng những khóa gần đây chương trình Toán tin tuyển khoảng $200$ đến $300$ sinh viên?

#### 2. Kiến thức sử dụng
- **Định lý Trung Hoa về phần dư (Bài giảng `B14`):** Cho các số nguyên dương $m_1, m_2, \dots, m_k$ đôi một nguyên tố cùng nhau ($\gcd(m_i, m_j) = 1$ với $i \neq j$). Hệ phương trình đồng dư:
  $$n \equiv a_i \pmod{m_i}, \quad i = 1, 2, \dots, k$$
  có nghiệm duy nhất theo modulo $M = m_1 m_2 \cdots m_k$ cho bởi:
  $$n \equiv \sum_{i=1}^k a_i M_i y_i \pmod{M},$$
  trong đó $M_i = \dfrac{M}{m_i}$ và $y_i$ là nghịch đảo của $M_i$ modulo $m_i$ (tức $M_i y_i \equiv 1 \pmod{m_i}$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán đếm số lượng chia hết có dư theo nhiều mô-đun đôi một nguyên tố cùng nhau kèm khoảng chặn giá trị ($200 \le n \le 300$).
- **Hướng tư duy:** Mô hình hóa thành hệ $3$ phương trình đồng dư tuyến tính, kiểm tra điều kiện áp dụng Định lý Trung Hoa ($\gcd(5, 7) = \gcd(5, 9) = \gcd(7, 9) = 1$), tính $M_i$ và nghịch đảo $y_i = M_i^{-1} \bmod m_i$, ghép nghiệm tổng quát modulo $315$, rồi chọn nghiệm nằm trong đoạn $[200, 300]$.
- **Lỗi dễ mất điểm:** Quên kiểm tra điều kiện các mô-đun đôi một nguyên tố cùng nhau; tính nhầm nghịch đảo $y_i$; quên thử lại nghiệm vào cả $3$ điều kiện đề bài.

#### 4. Lời giải chuẩn tự luận

Gọi $n \in \mathbb{N}^*$ là số sinh viên Toán tin K69 có mặt trên sân vận động lúc đó ($200 \le n \le 300$).

Theo giả thiết của bài toán, khi xếp thành $5$ hàng, $7$ hàng, $9$ hàng lần lượt dư $2, 1, 7$ sinh viên, ta có hệ phương trình đồng dư:
$$\begin{cases}
n \equiv 2 \pmod{5} \\
n \equiv 1 \pmod{7} \\
n \equiv 7 \pmod{9}
\end{cases}$$

Ta thấy các mô-đun $m_1 = 5$, $m_2 = 7$, $m_3 = 9$ thỏa mãn $\gcd(5, 7) = 1$, $\gcd(5, 9) = 1$, $\gcd(7, 9) = 1$ (đôi một nguyên tố cùng nhau). Áp dụng **Định lý Trung Hoa về phần dư**:

1. Tính $M = m_1 \cdot m_2 \cdot m_3 = 5 \cdot 7 \cdot 9 = 315$.
2. Tính các giá trị $M_i = \dfrac{M}{m_i}$ và nghịch đảo $y_i \equiv M_i^{-1} \pmod{m_i}$:
   - Với $m_1 = 5$: $M_1 = \dfrac{315}{5} = 63$.
     Ta giải $63 y_1 \equiv 1 \pmod{5} \iff 3 y_1 \equiv 1 \pmod{5}$. Vì $3 \cdot 2 = 6 \equiv 1 \pmod{5}$, chọn $y_1 = 2$.
   - Với $m_2 = 7$: $M_2 = \dfrac{315}{7} = 45$.
     Ta giải $45 y_2 \equiv 1 \pmod{7} \iff 3 y_2 \equiv 1 \pmod{7}$. Vì $3 \cdot 5 = 15 \equiv 1 \pmod{7}$, chọn $y_2 = 5$.
   - Với $m_3 = 9$: $M_3 = \dfrac{315}{9} = 35$.
     Ta giải $35 y_3 \equiv 1 \pmod{9} \iff 8 y_3 \equiv 1 \pmod{9} \iff -y_3 \equiv 1 \pmod{9}$. Vì $8 \cdot 8 = 64 \equiv 1 \pmod{9}$, chọn $y_3 = 8$.
3. Nghiệm duy nhất theo modulo $315$ là:
   $$n \equiv a_1 M_1 y_1 + a_2 M_2 y_2 + a_3 M_3 y_3 \pmod{315}$$
   $$n \equiv 2 \cdot 63 \cdot 2 + 1 \cdot 45 \cdot 5 + 7 \cdot 35 \cdot 8 = 252 + 225 + 1960 = 2437 \pmod{315}.$$
   Thực hiện phép chia có dư $2437$ cho $315$:
   $$2437 = 7 \cdot 315 + 232 \implies n \equiv 232 \pmod{315}.$$
   Suy ra $n = 232 + 315k$ với $k \in \mathbb{Z}$.
4. Do điều kiện $200 \le n \le 300$, ta có:
   $$200 \le 232 + 315k \le 300 \iff -32 \le 315k \le 68 \iff k = 0 \implies n = 232.$$

**Kiểm chứng lại:**
- $232 = 5 \cdot 46 + 2 \equiv 2 \pmod{5}$ (đúng);
- $232 = 7 \cdot 33 + 1 \equiv 1 \pmod{7}$ (đúng);
- $232 = 9 \cdot 25 + 7 \equiv 7 \pmod{9}$ (đúng).

**Kết luận:** Trên sân vận động lúc đó có **$232$ sinh viên** Toán tin K69.

---

### Câu 3 (2đ)

#### 1. Đề bài
Cho $A = \mathbb{Z}_{10}$ là nhóm cộng modulo $10$.
a) Các nhóm con này có phải là nhóm con chuẩn tắc không? Vì sao?
b) Mô tả và đếm số tự đồng cấu nhóm của $A$. Trong số các tự đồng cấu trên, có bao nhiêu tự đẳng cấu nhóm?

*(Lưu ý đề thi: ở ý a, đề hỏi "Các nhóm con này..." tức toàn bộ các nhóm con của nhóm cộng $A = \mathbb{Z}_{10}$).*

#### 2. Kiến thức sử dụng
- **Nhóm con của nhóm cyclic hữu hạn (Bài giảng `B7`):** Mọi nhóm con của nhóm cyclic $(\mathbb{Z}_n, +)$ đều là nhóm cyclic có dạng $\langle \bar{d} \rangle$ với $d \mid n$, và có cấp $\dfrac{n}{d}$.
- **Nhóm con chuẩn tắc (Bài giảng `B8`):** Nhóm con $H$ của nhóm $(G, +)$ là nhóm con chuẩn tắc ($H \trianglelefteq G$) nếu $g + H = H + g$ với mọi $g \in G$ (tương đương $g + h - g \in H$ với mọi $g \in G, h \in H$). Đặc biệt, mọi nhóm con của một nhóm Abel đều chuẩn tắc.
- **Tự đồng cấu và tự đẳng cấu nhóm (Bài giảng `B9`):**
  - Tự đồng cấu nhóm của $(A, +)$ là một đồng cấu nhóm $f: A \to A$, tức $f(x + y) = f(x) + f(y)$ với mọi $x, y \in A$.
  - Tự đẳng cấu nhóm của $A$ là một tự đồng cấu song ánh $f: A \to A$. Với $A$ hữu hạn, $f: A \to A$ là song ánh khi và chỉ khi $f$ đơn ánh, tức $\ker(f) = \{\bar{0}\}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân tích cấu trúc của nhóm cộng cyclic hữu hạn $\mathbb{Z}_n$.
- **Hướng tư duy:**
  - Ở ý (a), ta liệt kê đầy đủ tất cả các nhóm con của $\mathbb{Z}_{10}$ theo các ước dương của $10$, rồi chứng minh tính chuẩn tắc dựa trên tính giao hoán (Abel) của phép cộng modulo $10$.
  - Ở ý (b), mọi đồng cấu từ nhóm cyclic $\mathbb{Z}_{10} = \langle \bar{1} \rangle$ vào chính nó đều hoàn toàn xác định bởi ảnh của phần tử sinh: $f(\bar{1}) = \bar{k}$ ($k \in \{0, 1, \dots, 9\}$). Cần chứng minh **hai chiều**: mỗi tự đồng cấu phải có dạng $f_k(\bar{x}) = \overline{kx}$, **và ngược lại** với mọi $k \in \{0, \dots, 9\}$, ánh xạ $f_k$ **xác định tốt** (không phụ thuộc đại diện $\bar{x}$) và bảo toàn phép cộng! Cuối cùng dùng điều kiện $\ker(f_k) = \{\bar{0}\}$ để tìm các tự đẳng cấu.
- **Lỗi dễ mất điểm:** Quên kiểm tra **tính xác định tốt** (well-defined) của $f_k(\bar{x}) = \overline{kx}$; quên chứng minh chiều đảo; hoặc đếm sai số tự đẳng cấu bằng $\varphi(10)$.

#### 4. Lời giải chuẩn tự luận

**a) Xác định các nhóm con của $A = \mathbb{Z}_{10}$ và xét tính chuẩn tắc:**

Vì $A = (\mathbb{Z}_{10}, +)$ là nhóm cyclic cấp $10$ sinh bởi $\bar{1}$, theo định lý cấu trúc nhóm con của nhóm cyclic hữu hạn, ứng với mỗi ước dương $d$ của $10$ ($d \in \{1, 2, 5, 10\}$) có duy nhất một nhóm con cấp $\dfrac{10}{d}$ sinh bởi $\bar{d}$ (tổng cộng $4$ nhóm con):
- $H_1 = \langle \overline{10} \rangle = \{\bar{0}\}$ (cấp $1$);
- $H_2 = \langle \bar{5} \rangle = \{\bar{0}, \bar{5}\}$ (cấp $2$);
- $H_3 = \langle \bar{2} \rangle = \{\bar{0}, \bar{2}, \bar{4}, \bar{6}, \bar{8}\}$ (cấp $5$);
- $H_4 = \langle \bar{1} \rangle = \mathbb{Z}_{10}$ (cấp $10$).

**Tất cả các nhóm con này đều là nhóm con chuẩn tắc của $A$.**

*Chứng minh:* Phép cộng modulo $10$ trên $\mathbb{Z}_{10}$ có tính giao hoán: với mọi $\bar{x}, \bar{y} \in \mathbb{Z}_{10}$, ta có $\bar{x} + \bar{y} = \overline{x + y} = \overline{y + x} = \bar{y} + \bar{x}$, nên $(\mathbb{Z}_{10}, +)$ là một **nhóm Abel**. Do đó, với mọi nhóm con $H \le \mathbb{Z}_{10}$, mọi $g \in \mathbb{Z}_{10}$ và mọi $h \in H$, ta luôn có:
$$g + h + (-g) = g + (-g) + h = \bar{0} + h = h \in H$$
(hay tương đương, lớp kề trái $g + H = \{g + h \mid h \in H\} = \{h + g \mid h \in H\} = H + g$). Vậy mọi nhóm con $H$ của $A = \mathbb{Z}_{10}$ đều là nhóm con chuẩn tắc.

**b) Mô tả, đếm số tự đồng cấu nhóm và số tự đẳng cấu nhóm của $A$:**

- **Điều kiện cần (dạng của một tự đồng cấu):**
  Giả sử $f: \mathbb{Z}_{10} \to \mathbb{Z}_{10}$ là một tự đồng cấu nhóm. Đặt $f(\bar{1}) = \bar{k}$ với $k \in \{0, 1, 2, \dots, 9\}$.
  Với mọi phần tử $\bar{x} \in \mathbb{Z}_{10}$ (chọn đại diện $x \in \{0, 1, \dots, 9\}$), ta có $\bar{x} = \underbrace{\bar{1} + \bar{1} + \dots + \bar{1}}_{x \text{ lần}} = x \cdot \bar{1}$. Vì $f$ bảo toàn phép cộng nên:
  $$f(\bar{x}) = f(x \cdot \bar{1}) = x \cdot f(\bar{1}) = x \cdot \bar{k} = \overline{kx}.$$
  Lưu ý thêm điều kiện bậc của ảnh: $\bar{0} = f(\bar{0}) = f(10 \cdot \bar{1}) = 10 \cdot \bar{k} = \overline{10k}$, điều này luôn đúng với mọi $k \in \mathbb{Z}$ vì $10k \equiv 0 \pmod{10}$.

- **Điều kiện đủ (kiểm tra tính xác định tốt và tính đồng cấu):**
  Với mỗi $k \in \{0, 1, \dots, 9\}$, xét ánh xạ $f_k: \mathbb{Z}_{10} \to \mathbb{Z}_{10}$ xác định bởi $f_k(\bar{x}) = \overline{kx}$.
  1. *Kiểm tra tính xác định tốt:* Giả sử $\bar{x} = \bar{y}$ trong $\mathbb{Z}_{10}$. Khi đó $x \equiv y \pmod{10}$, tức tồn tại $q \in \mathbb{Z}$ sao cho $x - y = 10q$. Nhân hai vế với $k$ được $kx - ky = 10(kq)$, suy ra $kx \equiv ky \pmod{10}$, hay $\overline{kx} = \overline{ky}$. Vậy $f_k(\bar{x}) = f_k(\bar{y})$, ánh xạ $f_k$ xác định tốt.
  2. *Kiểm tra tính bảo toàn phép cộng:* Với mọi $\bar{x}, \bar{y} \in \mathbb{Z}_{10}$, ta có:
     $$f_k(\bar{x} + \bar{y}) = f_k(\overline{x + y}) = \overline{k(x + y)} = \overline{kx + ky} = \overline{kx} + \overline{ky} = f_k(\bar{x}) + f_k(\bar{y}).$$
     Vậy $f_k$ là một tự đồng cấu nhóm của $\mathbb{Z}_{10}$.
  3. *Tính phân biệt:* Nếu $f_k = f_m$ với $k, m \in \{0, 1, \dots, 9\}$ thì $f_k(\bar{1}) = f_m(\bar{1}) \implies \bar{k} = \bar{m} \implies k = m$.

  Do đó, tập các tự đồng cấu nhóm của $A = \mathbb{Z}_{10}$ gồm đúng **$10$ tự đồng cấu**:
  $$\operatorname{End}(\mathbb{Z}_{10}) = \{f_k \mid k \in \{0, 1, 2, 3, 4, 5, 6, 7, 8, 9\}\}, \quad \text{với } f_k(\bar{x}) = \overline{kx}.$$

- **Đếm số tự đẳng cấu nhóm:**
  Vì $\mathbb{Z}_{10}$ là tập hữu hạn có $10$ phần tử, tự đồng cấu $f_k: \mathbb{Z}_{10} \to \mathbb{Z}_{10}$ là một song ánh (tự đẳng cấu) khi và chỉ khi $f_k$ là đơn ánh, tức là $\ker(f_k) = \{\bar{0}\}$ (tương đương $\operatorname{Im}(f_k) = \mathbb{Z}_{10} \iff \bar{1} \in \operatorname{Im}(f_k)$).
  Ta có:
  $$f_k \text{ là toàn ánh} \iff \exists \bar{x} \in \mathbb{Z}_{10}: \overline{kx} = \bar{1} \iff \text{phương trình } kx \equiv 1 \pmod{10} \text{ có nghiệm} \iff \gcd(k, 10) = 1.$$
  Liệt kê các giá trị $k \in \{0, 1, \dots, 9\}$ nguyên tố cùng nhau với $10$:
  - $\gcd(0, 10) = 10 \neq 1$ (loại);
  - $\gcd(1, 10) = 1$ (nhận);
  - $\gcd(2, 10) = 2 \neq 1$ (loại);
  - $\gcd(3, 10) = 1$ (nhận);
  - $\gcd(4, 10) = 2 \neq 1$ (loại);
  - $\gcd(5, 10) = 5 \neq 1$ (loại);
  - $\gcd(6, 10) = 2 \neq 1$ (loại);
  - $\gcd(7, 10) = 1$ (nhận);
  - $\gcd(8, 10) = 2 \neq 1$ (loại);
  - $\gcd(9, 10) = 1$ (nhận).

  Vậy có đúng **$\varphi(10) = 4$ tự đẳng cấu nhóm** của $\mathbb{Z}_{10}$, đó là $f_1, f_3, f_7, f_9$.

---

### Câu 4 (2đ)

#### 1. Đề bài
a) Lấy một ví dụ về dàn mà không phải là đại số Boole, giải thích vì sao?
b) Chứng minh đẳng cấu giữa các dàn thì bảo toàn quan hệ thứ tự.

#### 2. Kiến thức sử dụng
- **Dàn và quan hệ thứ tự cảm sinh (Bài giảng `B17`):**
  - Tập sắp thứ tự $(L, \le)$ là một *dàn* nếu mọi cặp $a, b \in L$ đều có chặn dưới lớn nhất $a \wedge b = \inf\{a, b\}$ và chặn trên nhỏ nhất $a \vee b = \sup\{a, b\}$.
  - Mối liên hệ giữa thứ tự và phép toán dàn: với mọi $a, b \in L$, ta có:
    $$a \le b \iff a \wedge b = a \iff a \vee b = b.$$
- **Đại số Boole (Bài giảng `B18`):** Một đại số Boole tương đương với một *dàn phân phối, có chặn và có bổ sung* (mỗi phần tử $a$ đều có phần bù $a'$ sao cho $a \wedge a' = 0$ và $a \vee a' = 1$).
- **Đồng cấu và đẳng cấu dàn (Bài giảng `B17`):** Ánh xạ $f: (L_1, \wedge_1, \vee_1) \to (L_2, \wedge_2, \vee_2)$ là *đồng cấu dàn* nếu $f(a \wedge_1 b) = f(a) \wedge_2 f(b)$ và $f(a \vee_1 b) = f(a) \vee_2 f(b)$ với mọi $a, b \in L_1$. Nếu $f$ còn là một song ánh thì $f$ được gọi là *đẳng cấu dàn*.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu lý thuyết Chương 4 kết hợp giữa phản ví dụ cấu trúc (dàn $\not\Rightarrow$ đại số Boole) và chứng minh tính chất cơ bản của đẳng cấu dàn.
- **Hướng tư duy:**
  - Ý (a): Có nhiều ví dụ đơn giản nhất: lấy xích $3$ phần tử $L = \{0, a, 1\}$ với thứ tự $0 < a < 1$ (hoặc $D_4 = \{1, 2, 4\}$ với quan hệ chia hết). Chứng minh đầy đủ $L$ là dàn (mọi cặp đều so sánh được nên tồn tại $\inf$ và $\sup$), rồi chỉ rõ phần tử $a$ (hoặc $2$) không có phần tử bù nên không thể là đại số Boole.
  - Ý (b): Bảo toàn quan hệ thứ tự của một *đẳng cấu* giữa hai dàn được hiểu đầy đủ theo **cả hai chiều**: $a \le_1 b \iff f(a) \le_2 f(b)$ với mọi $a, b \in L_1$. Chiều thuận chỉ cần tính bảo toàn $\wedge$ (hoặc $\vee$); chiều đảo cần dùng thêm tính **đơn ánh** của $f$ (hoặc ánh xạ ngược $f^{-1}$ cũng là đẳng cấu dàn).
- **Lỗi dễ mất điểm:** Ở ý (a), chỉ nêu tên ví dụ mà không chứng minh nó là dàn và không kiểm tra hết mọi phần tử để chỉ ra thiếu phần tử bù; ở ý (b), chỉ chứng minh một chiều ($a \le_1 b \implies f(a) \le_2 f(b)$) mà quên chứng minh chiều đảo.

#### 4. Lời giải chuẩn tự luận

**a) Ví dụ về dàn mà không phải là đại số Boole:**

Xét tập hợp $L = \{1, 2, 4\}$ với quan hệ chia hết thông thường $a \mid b$ (tức $a \le b \iff a \mid b$).

- **Chứng minh $(L, \mid)$ là một dàn:**
  Vì $1 \mid 2$ và $2 \mid 4$ nên $(L, \mid)$ là một xích (tập được sắp thứ tự toàn phần): $1 < 2 < 4$.
  Với mọi cặp phần tử $x, y \in L$, do $x$ và $y$ luôn so sánh được với nhau (giả sử $x \le y$), nên:
  - $\inf\{x, y\} = x \wedge y = \gcd(x, y) = x \in L$;
  - $\sup\{x, y\} = x \vee y = \operatorname{lcm}(x, y) = y \in L$.
  Kiểm tra trực tiếp mọi cặp:
  - $(1, 1)$: $\inf = 1, \sup = 1$; $(2, 2)$: $\inf = 2, \sup = 2$; $(4, 4)$: $\inf = 4, \sup = 4$;
  - $(1, 2)$: $\inf = 1, \sup = 2$; $(1, 4)$: $\inf = 1, \sup = 4$; $(2, 4)$: $\inf = 2, \sup = 4$.
  Vậy $(L, \mid)$ là một dàn (hơn nữa là dàn có chặn với phần tử nhỏ nhất $0_L = 1$ và phần tử lớn nhất $1_L = 4$).

- **Giải thích vì sao $(L, \mid)$ không phải là đại số Boole:**
  Theo định lý đặc trưng đại số Boole, mọi đại số Boole phải là dàn có bổ sung, tức là mọi phần tử $x \in L$ đều phải tồn tại phần tử bù $x' \in L$ thỏa mãn $x \wedge x' = 0_L = 1$ và $x \vee x' = 1_L = 4$.
  Xét phần tử $x = 2 \in L$, ta thử với toàn bộ $3$ phần tử của $L$:
  - Với $y = 1$: $2 \vee 1 = 2 \neq 4$;
  - Với $y = 2$: $2 \wedge 2 = 2 \neq 1$ và $2 \vee 2 = 2 \neq 4$;
  - Với $y = 4$: $2 \wedge 4 = 2 \neq 1$.
  Như vậy, phần tử $2$ không có phần tử bù trong $L$. (Ngoài ra, một đại số Boole hữu hạn phải có số phần tử là $2^n$, trong khi $|L| = 3 \neq 2^n$). Do đó $(L, \mid)$ là một dàn nhưng **không phải là đại số Boole**.

**b) Chứng minh đẳng cấu giữa các dàn thì bảo toàn quan hệ thứ tự:**

Cho hai dàn $(L_1, \wedge_1, \vee_1)$ và $(L_2, \wedge_2, \vee_2)$ với các quan hệ thứ tự cảm sinh tương ứng ký hiệu là $\le_1$ và $\le_2$. Giả sử $f: L_1 \to L_2$ là một **đẳng cấu dàn**, nghĩa là $f$ là một song ánh thỏa mãn với mọi $a, b \in L_1$:
$$f(a \wedge_1 b) = f(a) \wedge_2 f(b) \quad \text{và} \quad f(a \vee_1 b) = f(a) \vee_2 f(b).$$
Ta cần chứng minh $f$ bảo toàn quan hệ thứ tự theo cả hai chiều, tức là với mọi $a, b \in L_1$:
$$a \le_1 b \iff f(a) \le_2 f(b).$$

*Chứng minh:*
- **Chiều thuận ($\Rightarrow$):** Giả sử $a \le_1 b$. Theo tính chất liên hệ giữa thứ tự và phép toán dàn trên $L_1$, ta có $a \wedge_1 b = a$.
  Áp dụng tính đồng cấu của $f$:
  $$f(a) \wedge_2 f(b) = f(a \wedge_1 b) = f(a).$$
  Theo tính chất liên hệ giữa thứ tự và phép toán dàn trên $L_2$, đẳng thức $f(a) \wedge_2 f(b) = f(a)$ tương đương với $f(a) \le_2 f(b)$.

- **Chiều đảo ($\Leftarrow$):** Giả sử $f(a) \le_2 f(b)$. Theo tính chất trên $L_2$, ta có $f(a) \wedge_2 f(b) = f(a)$.
  Sử dụng tính đồng cấu của $f$:
  $$f(a \wedge_1 b) = f(a) \wedge_2 f(b) = f(a).$$
  Vì $f$ là đẳng cấu nên $f$ là song ánh, do đó $f$ là **đơn ánh**. Từ $f(a \wedge_1 b) = f(a)$ suy ra:
  $$a \wedge_1 b = a.$$
  Theo tính chất trên $L_1$, đẳng thức $a \wedge_1 b = a$ tương đương với $a \le_1 b$.

Vậy với mọi $a, b \in L_1$, ta có $a \le_1 b \iff f(a) \le_2 f(b)$, tức là đẳng cấu giữa các dàn bảo toàn hoàn toàn quan hệ thứ tự.

---

### Câu 5 (2đ)

#### 1. Đề bài
Cho hàm Boole $F(x, y, z)$ xác định bởi bảng dưới đây. Xác định công thức và vẽ mạch (chỉ sử dụng cổng `NOT`, `OR` và `AND`) thực hiện hàm Boole này.

| $x$ | $y$ | $z$ | $F$ |
| :---: | :---: | :---: | :---: |
| $0$ | $0$ | $0$ | $1$ |
| $0$ | $0$ | $1$ | $0$ |
| $0$ | $1$ | $0$ | $0$ |
| $0$ | $1$ | $1$ | $1$ |
| $1$ | $0$ | $0$ | $1$ |
| $1$ | $0$ | $1$ | $0$ |
| $1$ | $1$ | $0$ | $1$ |
| $1$ | $1$ | $1$ | $0$ |

#### 2. Kiến thức sử dụng
- **Dạng chuẩn 1 (tổng các tích cực tiểu — Bài giảng `B19`):** Mỗi dòng có $F(x, y, z) = 1$ ứng với một tích cực tiểu (minterm) gồm đủ $3$ biến, trong đó biến bằng $1$ viết là $u$ và biến bằng $0$ viết là $\bar{u}$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Hàng đánh nhãn $x \in \{0, 1\}$; cột đánh nhãn theo mã Gray $yz \in \{00, 01, 11, 10\}$ để hai ô kề nhau (kể cả biên trái `00` và biên phải `10` cuộn tròn) chỉ khác nhau đúng $1$ bit. Gom các ô $1$ thành nhóm hình chữ nhật có kích thước $2^k$ lớn nhất có thể.
- **Các cổng logic cơ bản (Bài giảng `B19`):** Cổng `NOT` thực hiện $\bar{u}$; cổng `AND` thực hiện phép nhân $u \cdot v$; cổng `OR` thực hiện phép cộng $u + v$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho bảng chân trị $3$ biến, yêu cầu viết công thức (nên viết dạng chuẩn 1 trước, sau đó rút gọn bằng biểu đồ Karnaugh để mạch đơn giản) và vẽ mạch chỉ dùng `NOT`, `OR`, `AND`.
- **Hướng tư duy:** Đọc $4$ dòng có $F = 1$ là $(0,0,0), (0,1,1), (1,0,0), (1,1,0)$; điền biểu đồ Karnaugh; nhận ra hai cặp kề nhau (trong đó có cặp cuộn biên `100` và `110`) và một ô đứng riêng `011`; rồi vẽ sơ đồ mạch rõ ràng từng cổng.
- **Lỗi dễ mất điểm:** Xếp sai thứ tự mã Gray trên cột Karnaugh (`00, 01, 10, 11` thay vì `00, 01, 11, 10`); quên ghép cặp cuộn biên giữa cột `00` và cột `10`; hoặc dùng nhầm cổng `XOR`/`NAND` trong khi đề chỉ cho phép `NOT`, `OR`, `AND`.

#### 4. Lời giải chuẩn tự luận

**Bước 1: Lập công thức ở dạng chuẩn 1 (tổng các tích cực tiểu):**

Từ bảng giá trị, $F(x, y, z) = 1$ tại đúng $4$ bộ giá trị:
- $(0, 0, 0) \to \bar{x}\bar{y}\bar{z}$ ($m_0$)
- $(0, 1, 1) \to \bar{x}yz$ ($m_3$)
- $(1, 0, 0) \to x\bar{y}\bar{z}$ ($m_4$)
- $(1, 1, 0) \to xy\bar{z}$ ($m_6$)

Do đó công thức dạng chuẩn 1 của $F$ là:
$$F(x, y, z) = \bar{x}\bar{y}\bar{z} + \bar{x}yz + x\bar{y}\bar{z} + xy\bar{z}.$$

**Bước 2: Rút gọn công thức bằng biểu đồ Karnaugh:**

Lập biểu đồ Karnaugh $3$ biến với hàng là $x \in \{0, 1\}$ và cột theo thứ tự mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | **$1$** | $0$ | **$1$** | $0$ |
| **$1$ ($x$)** | **$1$** | $0$ | $0$ | **$1$** |

Ta khoanh các nhóm ô $1$ lớn nhất có thể (chỉ chứa $2^k$ ô):
1. **Nhóm 1** gồm $2$ ô $(x=0, yz=00)$ và $(x=1, yz=00)$: giữ nguyên $y=0, z=0$, khử biến $x$ $\implies$ tích $\bar{y}\bar{z}$.
2. **Nhóm 2** gồm $2$ ô cuộn biên $(x=1, yz=00)$ và $(x=1, yz=10)$: giữ nguyên $x=1, z=0$, khử biến $y$ $\implies$ tích $x\bar{z}$.
3. **Nhóm 3** gồm $1$ ô đơn $(x=0, yz=11)$ (không kề với ô $1$ nào khác trên biểu đồ) $\implies$ tích $\bar{x}yz$.

Công thức rút gọn của hàm Boole là:
$$F(x, y, z) = \bar{y}\bar{z} + x\bar{z} + \bar{x}yz.$$
*(Kiểm chứng trực tiếp tại các dòng: với $z = 1$, $\bar{y}\bar{z} = 0$ và $x\bar{z} = 0$, nên $F = \bar{x}y$ — tức bằng $1$ duy nhất tại $(0,1,1)$, khớp bảng; với $z = 0$, $F = \bar{y} + x$ — tức bằng $0$ duy nhất tại $(0,1,0)$ và bằng $1$ tại $(0,0,0), (1,0,0), (1,1,0)$, khớp hoàn toàn bảng giá trị).*

**Bước 3: Vẽ mạch logic chỉ sử dụng các cổng `NOT`, `OR` và `AND`:**

Từ công thức $F(x, y, z) = \bar{y}\bar{z} + x\bar{z} + \bar{x}yz$, mạch sử dụng:
- $3$ cổng `NOT` để tạo $\bar{x}$, $\bar{y}$, $\bar{z}$;
- $2$ cổng `AND` $2$ đầu vào cho $\bar{y}\bar{z}$ và $x\bar{z}$; $1$ cổng `AND` $3$ đầu vào cho $\bar{x}yz$ (nếu chỉ dùng cổng `AND` $2$ đầu vào thì tách thành $(\bar{x} \cdot y) \cdot z$);
- $1$ cổng `OR` $3$ đầu vào tổng hợp ra $F(x, y, z)$ (hoặc ghép nối tiếp $2$ cổng `OR` $2$ đầu vào).

```text
x ----+---------> [NOT] ----+
      |                     |
      |                     +---[AND]---+
      |                     |           |
y ----+----+----> [NOT] ----+---[AND]---+---[AND]---+
      |    |                |           |           |
      |    +----------------+-----------+           |
      |    |                |                       +---> [OR] ---> F(x,y,z)
z ----+----+----> [NOT] ----+---[AND]---------------+
      |    |                |   (x, z')             |
      |    +----------------+-----------------------+ (qua đường dẫn z vào cổng AND3: x', y, z)
```

Cụ thể kết nối từng cổng như sau:
- Cổng `NOT_1`: đầu vào $x \to$ đầu ra $\bar{x}$.
- Cổng `NOT_2`: đầu vào $y \to$ đầu ra $\bar{y}$.
- Cổng `NOT_3`: đầu vào $z \to$ đầu ra $\bar{z}$.
- Cổng `AND_1` ($2$ đầu vào): nhận $\bar{y}, \bar{z} \to$ đầu ra $\bar{y}\bar{z}$.
- Cổng `AND_2` ($2$ đầu vào): nhận $x, \bar{z} \to$ đầu ra $x\bar{z}$.
- Cổng `AND_3` ($3$ đầu vào): nhận $\bar{x}, y, z \to$ đầu ra $\bar{x}yz$.
- Cổng `OR_1` ($3$ đầu vào): nhận $3$ đầu ra từ `AND_1`, `AND_2`, `AND_3` $\to$ đầu ra $F(x, y, z)$.

```text
x --+--[NOT]--------------------------------+
    |                                       |
    +---------------------[AND_2]--+        |
    |                       ^      |        |
y --+--[NOT]----[AND_1]--+  |      |        |
    |             ^      |  |      +--> [OR_1] --> F(x,y,z)
    |             |      |  |      |        ^
    +-------------+------+--+------+--------+
    |             |      |  |               |
z --+--[NOT]------+------+--+      +--[AND_3]
    |             |         |      |   ^  ^
    +-------------+---------+------+---+--+
       (AND_1 nhận y', z'; AND_2 nhận x, z'; AND_3 nhận x', y, z)
```

---

## Đề 2 — Kỳ 20251 (`DSDC_CK_20251.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
Cho tập hợp $X = \{H, U, S, T\}$.
a) Định nghĩa một quan hệ thứ tự trên tập hợp $X$.
b) Vẽ các biểu đồ Hasse tương ứng với các quan hệ thứ tự trên $X$ sao cho với quan hệ thứ tự đó có $2$ phần tử tối tiểu và $1$ phần tử tối đại.

#### 2. Kiến thức sử dụng
- **Định nghĩa quan hệ thứ tự (Bài giảng `B3`, `B16`):** Quan hệ hai ngôi $\preceq$ trên tập hợp $X$ ($\preceq \; \subseteq X \times X$) là quan hệ thứ tự nếu thỏa mãn đầy đủ $3$ tính chất: phản xạ, phản đối xứng và bắc cầu.
- **Phần tử tối đại, phần tử tối tiểu (Bài giảng `B16`):** Trong tập sắp thứ tự $(X, \preceq)$:
  - Phần tử $a \in X$ là *phần tử tối đại* nếu không tồn tại $x \in X$ sao cho $a \preceq x$ và $x \neq a$.
  - Phần tử $b \in X$ là *phần tử tối tiểu* nếu không tồn tại $x \in X$ sao cho $x \preceq b$ và $x \neq b$.
- **Quan hệ phủ và biểu đồ Hasse (Bài giảng `B16`):** Phần tử $y$ phủ $x$ (ký hiệu $x \prec y$) nếu $x \prec y$ và không có $z \in X$ chen giữa ($x \prec z \prec y$). Biểu đồ Hasse chỉ vẽ các cạnh ứng với quan hệ phủ, bỏ qua khuyên phản xạ và cạnh bắc cầu.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân loại các cấu trúc thứ tự trên tập $4$ phần tử khi biết trước số phần tử tối tiểu ($2$) và số phần tử tối đại ($1$).
- **Hướng tư duy:** Vì $X$ hữu hạn và chỉ có duy nhất $1$ phần tử tối đại $M$, nên mọi phần tử của $X$ đều phải nhỏ hơn hoặc bằng $M$ ($M$ là phần tử lớn nhất). Gọi $2$ phần tử tối tiểu là $u, v$ và phần tử trung gian còn lại là $w$; xét xem $w$ nằm trên $1$ phần tử tối tiểu hay nằm trên cả $2$ phần tử tối tiểu.
- **Lỗi dễ mất điểm:** Nhầm điều kiện "$2$ phần tử tối tiểu, $1$ phần tử tối đại" thành "$2$ phần tử tối đại, $1$ phần tử tối tiểu"; thiếu lượng từ trong định nghĩa; hoặc vẽ dư cạnh bắc cầu lên $M$.

#### 4. Lời giải chuẩn tự luận

**a) Định nghĩa một quan hệ thứ tự trên tập hợp $X$:**

Một quan hệ hai ngôi $R$ trên tập hợp $X = \{H, U, S, T\}$ (tức là một tập con $R \subseteq X \times X$, ký hiệu $x \preceq y$ khi $(x, y) \in R$) được gọi là một **quan hệ thứ tự** trên $X$ nếu thỏa mãn cả $3$ tiên đề sau:
1. **Tính phản xạ:** $\forall x \in X,\ (x, x) \in R$ (hay $x \preceq x$).
2. **Tính phản đối xứng:** $\forall x, y \in X,\ \big((x, y) \in R \text{ và } (y, x) \in R\big) \implies x = y$.
3. **Tính bắc cầu:** $\forall x, y, z \in X,\ \big((x, y) \in R \text{ và } (y, z) \in R\big) \implies (x, z) \in R$.

**b) Các biểu đồ Hasse trên $X$ có $2$ phần tử tối tiểu và $1$ phần tử tối đại:**

Giả sử quan hệ thứ tự $\preceq$ trên $X$ ($|X| = 4$) có đúng $2$ phần tử tối tiểu là $u, v$ ($u \neq v$) và đúng $1$ phần tử tối đại là $M$.
- Nếu $M \in \{u, v\}$ (chẳng hạn $M = u$), thì $u$ vừa tối tiểu vừa tối đại nên $u$ cô lập với $3$ phần tử còn lại; khi đó tập $3$ phần tử $X \setminus \{u\}$ hữu hạn buộc phải có ít nhất $1$ phần tử tối đại riêng, mâu thuẫn với giả thiết $M$ là phần tử tối đại duy nhất. Vậy $M \notin \{u, v\}$.
- Đặt phần tử thứ tư là $w \in X \setminus \{u, v, M\}$. Vì $X$ hữu hạn và $M$ là phần tử tối đại duy nhất, mọi $x \in X$ đều thỏa mãn $x \preceq M$ ($M$ là phần tử lớn nhất).
- Vì $w$ không phải phần tử tối tiểu nên phải tồn tại ít nhất một phần tử nhỏ hơn hẳn $w$; phần tử đó chỉ có thể là $u$ hoặc $v$ (vì $w \prec M$). Đồng thời $u, v$ không so sánh được với nhau vì cả hai đều là phần tử tối tiểu.

Xét số phần tử tối tiểu đứng phía dưới $w$, ta có đúng **$2$ dạng biểu đồ Hasse** (sai khác nhau một đẳng cấu thứ tự):

- **Dạng 1 (chữ Y ngược lệch):** $w$ chỉ đứng trên đúng $1$ phần tử tối tiểu (chẳng hạn $u \prec w$), còn $v$ nằm trực tiếp dưới $M$ ($v \prec M$, trong khi $v$ và $w$ không so sánh được). Các quan hệ phủ là: $u \prec w$, $w \prec M$, $v \prec M$.
  Ví dụ gắn nhãn $u = H$, $v = U$, $w = S$, $M = T$:

```text
         T
        / \
       S   \
       |    \
       H     U
```

  *(Số lượng quan hệ thứ tự có gắn nhãn thuộc Dạng 1: chọn $M$ có $4$ cách, chọn $w$ có $3$ cách, chọn $u$ có $2$ cách, còn lại $v$ có $1$ cách $\Rightarrow 4 \times 3 \times 2 \times 1 = 24$ quan hệ).*

- **Dạng 2 (chữ Y ngược cân):** $w$ đứng trên cả $2$ phần tử tối tiểu ($u \prec w$ và $v \prec w$), và $w \prec M$. Khi đó $u \preceq M$ và $v \preceq M$ là hệ quả bắc cầu nên không vẽ cạnh nối trực tiếp lên $M$.
  Ví dụ gắn nhãn $u = H$, $v = U$, $w = S$, $M = T$:

```text
         T
         |
         S
        / \
       /   \
      H     U
```

  *(Số lượng quan hệ thứ tự có gắn nhãn thuộc Dạng 2: chọn $M$ có $4$ cách, chọn $w$ có $3$ cách, cặp $\{u, v\}$ có $1$ cách $\Rightarrow 4 \times 3 = 12$ quan hệ).*

**Kết luận:** Có tất cả **$2$ dạng cấu trúc biểu đồ Hasse** thỏa mãn yêu cầu (tổng cộng $24 + 12 = 36$ quan hệ thứ tự có phân biệt nhãn trên $X = \{H, U, S, T\}$).

---

### Câu 2 (2đ)

#### 1. Đề bài
Các sinh viên Toán Tin K69 tập trung học quân sự tại sân vận động Bách khoa. Khi giáo viên hô $5$ hàng tập hợp thì thấy dư $1$ sinh viên, giáo viên hô $7$ hàng tập hợp thì dư $5$ sinh viên, giáo viên hô $9$ hàng tập hợp thì dư $1$ sinh viên. Hỏi trên sân vận động lúc đó có bao nhiêu sinh viên Toán tin K69 biết rằng những khóa gần đây chương trình Toán tin tuyển khoảng $200$ đến $300$ sinh viên?

#### 2. Kiến thức sử dụng
- **Định lý Trung Hoa về phần dư (Bài giảng `B14`):** Nếu $m_1, m_2, \dots, m_k$ là các số nguyên dương đôi một nguyên tố cùng nhau thì hệ đồng dư:
  $$n \equiv a_i \pmod{m_i} \quad (i = 1, \dots, k)$$
  có nghiệm duy nhất modulo $M = m_1 m_2 \cdots m_k$ cho bởi:
  $$n \equiv \sum_{i=1}^k a_i M_i y_i \pmod{M},$$
  với $M_i = \dfrac{M}{m_i}$ và $M_i y_i \equiv 1 \pmod{m_i}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Hệ $3$ phương trình đồng dư bậc nhất ẩn $n \in [200, 300]$ với các mô-đun $5, 7, 9$ đôi một nguyên tố cùng nhau.
- **Hướng tư duy:** Lập hệ đồng dư, giải theo Định lý Trung Hoa về phần dư modulo $315$, sau đó chọn nghiệm duy nhất trong $[200, 300]$ (có thể đối chiếu thêm bằng nhận xét $n \equiv 1 \pmod{45}$ vì $n \equiv 1 \pmod 5$ và $n \equiv 1 \pmod 9$).
- **Lỗi dễ mất điểm:** Sai khi tìm nghịch đảo $y_i$; nhầm dấu phép chia dư; quên thử lại cả $3$ phép chia.

#### 4. Lời giải chuẩn tự luận

Gọi $n \in \mathbb{N}^*$ là số sinh viên Toán Tin K69 trên sân vận động ($200 \le n \le 300$).

Theo giả thiết, $n$ thỏa mãn hệ phương trình đồng dư:
$$\begin{cases}
n \equiv 1 \pmod{5} \\
n \equiv 5 \pmod{7} \\
n \equiv 1 \pmod{9}
\end{cases}$$

Các mô-đun $m_1 = 5$, $m_2 = 7$, $m_3 = 9$ thỏa mãn $\gcd(5, 7) = \gcd(5, 9) = \gcd(7, 9) = 1$ (đôi một nguyên tố cùng nhau). Áp dụng **Định lý Trung Hoa về phần dư**:

1. Tính $M = 5 \cdot 7 \cdot 9 = 315$.
2. Tính các thừa số $M_i = \dfrac{M}{m_i}$ và nghịch đảo $y_i \equiv M_i^{-1} \pmod{m_i}$:
   - Với $m_1 = 5$: $M_1 = \dfrac{315}{5} = 63$.
     Giải $63 y_1 \equiv 1 \pmod{5} \iff 3 y_1 \equiv 1 \pmod{5}$. Vì $3 \cdot 2 = 6 \equiv 1 \pmod{5}$, chọn $y_1 = 2$.
   - Với $m_2 = 7$: $M_2 = \dfrac{315}{7} = 45$.
     Giải $45 y_2 \equiv 1 \pmod{7} \iff 3 y_2 \equiv 1 \pmod{7}$. Vì $3 \cdot 5 = 15 \equiv 1 \pmod{7}$, chọn $y_2 = 5$.
   - Với $m_3 = 9$: $M_3 = \dfrac{315}{9} = 35$.
     Giải $35 y_3 \equiv 1 \pmod{9} \iff 8 y_3 \equiv 1 \pmod{9}$. Vì $8 \cdot 8 = 64 \equiv 1 \pmod{9}$, chọn $y_3 = 8$.
3. Nghiệm duy nhất theo modulo $315$ là:
   $$n \equiv a_1 M_1 y_1 + a_2 M_2 y_2 + a_3 M_3 y_3 \pmod{315}$$
   $$n \equiv 1 \cdot 63 \cdot 2 + 5 \cdot 45 \cdot 5 + 1 \cdot 35 \cdot 8 = 126 + 1125 + 280 = 1531 \pmod{315}.$$
   Chia $1531$ cho $315$:
   $$1531 = 4 \cdot 315 + 271 \implies n \equiv 271 \pmod{315}.$$
   Do đó $n = 271 + 315k$ với $k \in \mathbb{Z}$.
4. Kết hợp điều kiện $200 \le n \le 300$:
   $$200 \le 271 + 315k \le 300 \iff -71 \le 315k \le 29 \iff k = 0 \implies n = 271.$$

**Kiểm chứng lại:**
- $271 = 5 \cdot 54 + 1 \equiv 1 \pmod{5}$ (đúng);
- $271 = 7 \cdot 38 + 5 \equiv 5 \pmod{7}$ (đúng);
- $271 = 9 \cdot 30 + 1 \equiv 1 \pmod{9}$ (đúng).

**Kết luận:** Trên sân vận động lúc đó có **$271$ sinh viên** Toán Tin K69.

---

### Câu 3 (2đ)

#### 1. Đề bài
Cho $A = \mathbb{Z}_{12}$ là nhóm cộng modulo $12$.
a) Các nhóm con này có phải là nhóm con chuẩn tắc không? Vì sao?
b) Mô tả và đếm số tự đồng cấu nhóm của $A$. Trong số các tự đồng cấu trên, có bao nhiêu tự đẳng cấu nhóm?

#### 2. Kiến thức sử dụng
- **Nhóm con của nhóm cyclic hữu hạn (Bài giảng `B7`):** Mọi nhóm con của $(\mathbb{Z}_{n}, +)$ đều có dạng $\langle \bar{d} \rangle$ với $d \mid n$, cấp của $\langle \bar{d} \rangle$ là $\dfrac{n}{d}$.
- **Nhóm con chuẩn tắc (Bài giảng `B8`):** Nhóm con $H$ của nhóm $(G, +)$ là nhóm con chuẩn tắc nếu $\forall g \in G,\ g + H = H + g$ (tương đương $\forall g \in G, \forall h \in H,\ g + h - g \in H$). Mọi nhóm con của nhóm Abel đều là nhóm con chuẩn tắc.
- **Tự đồng cấu và tự đẳng cấu nhóm (Bài giảng `B9`):** Ánh xạ $f: A \to A$ là tự đồng cấu nhóm nếu $f(x + y) = f(x) + f(y)$ với mọi $x, y \in A$; $f$ là tự đẳng cấu nếu $f$ là tự đồng cấu song ánh.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Khảo sát cấu trúc nhóm con và vành tự đồng cấu của nhóm cyclic $\mathbb{Z}_{12}$.
- **Hướng tư duy:** Ở ý (a), liệt kê tất cả $6$ nhóm con của $\mathbb{Z}_{12}$ ứng với $6$ ước dương của $12$ ($1, 2, 3, 4, 6, 12$), sau đó chứng minh tính chuẩn tắc nhờ tính chất giao hoán của phép cộng modulo $12$. Ở ý (b), chứng minh ánh xạ $f$ là tự đồng cấu của $\mathbb{Z}_{12}$ khi và chỉ khi $f = f_k$ với $f_k(\bar{x}) = \overline{kx}$ ($k \in \{0, 1, \dots, 11\}$), kiểm tra chặt chẽ tính xác định tốt và tính đồng cấu, rồi lọc các giá trị $k$ nguyên tố cùng nhau với $12$ để đếm tự đẳng cấu.
- **Lỗi dễ mất điểm:** Quên chứng minh ánh xạ $f_k(\bar{x}) = \overline{kx}$ xác định tốt (không phụ thuộc chọn đại diện); thiếu một vài nhóm con khi liệt kê; hoặc nhầm số tự đẳng cấu là $6$ thay vì $\varphi(12) = 4$.

#### 4. Lời giải chuẩn tự luận

**a) Các nhóm con của $A = \mathbb{Z}_{12}$ và tính chuẩn tắc:**

Nhóm $A = (\mathbb{Z}_{12}, +)$ là nhóm cyclic cấp $12$ sinh bởi $\bar{1}$. Các ước dương của $12$ là $1, 2, 3, 4, 6, 12$, tương ứng với đúng **$6$ nhóm con** sau đây:
- $H_1 = \langle \overline{12} \rangle = \{\bar{0}\}$ (cấp $1$);
- $H_2 = \langle \bar{6} \rangle = \{\bar{0}, \bar{6}\}$ (cấp $2$);
- $H_3 = \langle \bar{4} \rangle = \{\bar{0}, \bar{4}, \bar{8}\}$ (cấp $3$);
- $H_4 = \langle \bar{3} \rangle = \{\bar{0}, \bar{3}, \bar{6}, \bar{9}\}$ (cấp $4$);
- $H_5 = \langle \bar{2} \rangle = \{\bar{0}, \bar{2}, \bar{4}, \bar{6}, \bar{8}, \overline{10}\}$ (cấp $6$);
- $H_6 = \langle \bar{1} \rangle = \mathbb{Z}_{12}$ (cấp $12$).

**Tất cả các nhóm con này đều là nhóm con chuẩn tắc của $A$.**

*Chứng minh:* Với mọi $\bar{x}, \bar{y} \in \mathbb{Z}_{12}$, ta có $\bar{x} + \bar{y} = \overline{x + y} = \overline{y + x} = \bar{y} + \bar{x}$, suy ra $A = (\mathbb{Z}_{12}, +)$ là một **nhóm Abel** (nhóm giao hoán). Do đó, với mọi nhóm con $H \le A$, mọi $g \in A$ và mọi $h \in H$, ta có:
$$g + h + (-g) = g + (-g) + h = \bar{0} + h = h \in H$$
(tức là lớp kề trái $g + H$ luôn trùng với lớp kề phải $H + g$ với mọi $g \in A$). Vì vậy mọi nhóm con của $A = \mathbb{Z}_{12}$ đều là nhóm con chuẩn tắc.

**b) Mô tả, đếm số tự đồng cấu nhóm và số tự đẳng cấu nhóm của $A$:**

- **Chiều thuận (mọi tự đồng cấu đều có dạng $f_k$):**
  Giả sử $f: \mathbb{Z}_{12} \to \mathbb{Z}_{12}$ là một tự đồng cấu nhóm. Đặt $f(\bar{1}) = \bar{k}$ với $k \in \{0, 1, \dots, 11\}$.
  Với mọi $\bar{x} \in \mathbb{Z}_{12}$ (chọn đại diện $x \in \{0, 1, \dots, 11\}$), do $\bar{x} = \underbrace{\bar{1} + \dots + \bar{1}}_{x \text{ lần}} = x \cdot \bar{1}$ và $f$ là đồng cấu cộng nên:
  $$f(\bar{x}) = f(x \cdot \bar{1}) = x \cdot f(\bar{1}) = x \cdot \bar{k} = \overline{kx}.$$
  Kiểm tra điều kiện cần theo bậc phần tử: $f(\bar{0}) = f(12 \cdot \bar{1}) = 12 \cdot \bar{k} = \overline{12k} = \bar{0}$, luôn thỏa mãn với mọi $k \in \{0, 1, \dots, 11\}$.

- **Chiều đảo (kiểm tra tính xác định tốt và tính đồng cấu của $f_k$):**
  Với mỗi $k \in \{0, 1, \dots, 11\}$, xét ánh xạ $f_k: \mathbb{Z}_{12} \to \mathbb{Z}_{12}$ định nghĩa bởi $f_k(\bar{x}) = \overline{kx}$.
  1. *Tính xác định tốt:* Nếu $\bar{x} = \bar{y}$ trong $\mathbb{Z}_{12}$ thì $x - y = 12q$ ($q \in \mathbb{Z}$). Suy ra $kx - ky = 12(kq)$, tức $kx \equiv ky \pmod{12}$, hay $\overline{kx} = \overline{ky}$. Do đó $f_k(\bar{x}) = f_k(\bar{y})$, ánh xạ không phụ thuộc cách chọn đại diện.
  2. *Tính bảo toàn phép cộng:* Với mọi $\bar{x}, \bar{y} \in \mathbb{Z}_{12}$:
     $$f_k(\bar{x} + \bar{y}) = f_k(\overline{x + y}) = \overline{k(x + y)} = \overline{kx + ky} = \overline{kx} + \overline{ky} = f_k(\bar{x}) + f_k(\bar{y}).$$
     Suy ra $f_k$ là một tự đồng cấu nhóm của $\mathbb{Z}_{12}$.
  3. *Tính phân biệt:* Nếu $f_k = f_m$ với $k, m \in \{0, 1, \dots, 11\}$ thì $f_k(\bar{1}) = f_m(\bar{1}) \implies \bar{k} = \bar{m} \implies k = m$.

  Vậy tập hợp tất cả các tự đồng cấu nhóm của $A = \mathbb{Z}_{12}$ gồm đúng **$12$ tự đồng cấu**:
  $$\operatorname{End}(\mathbb{Z}_{12}) = \{f_k \mid k \in \{0, 1, 2, \dots, 11\}\}, \quad f_k(\bar{x}) = \overline{kx}.$$

- **Đếm số tự đẳng cấu nhóm:**
  Vì $\mathbb{Z}_{12}$ là tập hữu hạn có $12$ phần tử, tự đồng cấu $f_k: \mathbb{Z}_{12} \to \mathbb{Z}_{12}$ là song ánh khi và chỉ khi $f_k$ là toàn ánh (tương đương đơn ánh), tức là tồn tại $\bar{x} \in \mathbb{Z}_{12}$ sao cho:
  $$f_k(\bar{x}) = \bar{1} \iff kx \equiv 1 \pmod{12}.$$
  Phương trình đồng dư $kx \equiv 1 \pmod{12}$ có nghiệm khi và chỉ khi $\gcd(k, 12) = 1$.
  Kiểm tra từng $k \in \{0, 1, \dots, 11\}$:
  - $\gcd(0, 12) = 12$; $\gcd(2, 12) = 2$; $\gcd(3, 12) = 3$; $\gcd(4, 12) = 4$; $\gcd(6, 12) = 6$; $\gcd(8, 12) = 4$; $\gcd(9, 12) = 3$; $\gcd(10, 12) = 2$ (đều khác $1$, loại).
  - $\gcd(1, 12) = 1$; $\gcd(5, 12) = 1$; $\gcd(7, 12) = 1$; $\gcd(11, 12) = 1$ (nhận).

  Vậy có đúng **$\varphi(12) = 4$ tự đẳng cấu nhóm** của $\mathbb{Z}_{12}$, ứng với $f_1, f_5, f_7, f_{11}$.

---

### Câu 4 (2đ)

#### 1. Đề bài
a) Lấy một ví dụ về dàn mà không phải là đại số Boole, giải thích vì sao?
b) Chứng minh đẳng cấu giữa các dàn thì bảo toàn quan hệ thứ tự.

#### 2. Kiến thức sử dụng
- **Dàn và tính chất tương đương thứ tự (Bài giảng `B17`):** Tập sắp thứ tự $(L, \le)$ là *dàn* nếu mọi cặp $a, b \in L$ đều có $\inf\{a, b\} = a \wedge b$ và $\sup\{a, b\} = a \vee b$. Khi đó $a \le b \iff a \wedge b = a \iff a \vee b = b$.
- **Đại số Boole (Bài giảng `B18`):** Đại số Boole tương đương với dàn phân phối, có chặn ($0, 1$) và có bổ sung (mọi $a \in L$ đều có $a' \in L$ thỏa $a \wedge a' = 0$ và $a \vee a' = 1$).
- **Đẳng cấu dàn (Bài giảng `B17`):** Ánh xạ $f: (L_1, \wedge_1, \vee_1) \to (L_2, \wedge_2, \vee_2)$ là đẳng cấu dàn nếu $f$ là song ánh thỏa $f(a \wedge_1 b) = f(a) \wedge_2 f(b)$ và $f(a \vee_1 b) = f(a) \vee_2 f(b)$ với mọi $a, b \in L_1$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đưa phản ví dụ phân biệt dàn và đại số Boole; chứng minh tính bảo toàn thứ tự hai chiều của đẳng cấu dàn.
- **Hướng tư duy:** Với ý (a), chọn dàn hữu hạn $L = \{0, a, 1\}$ với thứ tự toàn phần $0 < a < 1$ (hoặc $D_9 = \{1, 3, 9\}$), kiểm tra đủ mọi cặp để chứng minh là dàn và chứng minh $a$ không có phần tử bù. Với ý (b), quy đổi quan hệ thứ tự về phép toán $\wedge$ (hoặc $\vee$) và dùng tính đơn ánh của song ánh $f$ để chứng minh chiều đảo.
- **Lỗi dễ mất điểm:** Chỉ chứng minh chiều thuận $a \le_1 b \implies f(a) \le_2 f(b)$ mà bỏ sót chiều đảo $f(a) \le_2 f(b) \implies a \le_1 b$.

#### 4. Lời giải chuẩn tự luận

**a) Ví dụ về dàn mà không phải là đại số Boole:**

Xét tập hợp $L = \{0, a, 1\}$ trang bị quan hệ thứ tự thông thường với $0 < a < 1$ (tức là $\le \; = \{(0,0), (a,a), (1,1), (0,a), (0,1), (a,1)\}$).

- **Chứng minh $(L, \le)$ là một dàn:**
  Vì $0 < a < 1$ nên mọi cặp phần tử $x, y \in L$ đều so sánh được với nhau. Với mọi cặp $(x, y) \in L \times L$:
  - $(0, 0)$: $\inf\{0, 0\} = 0$, $\sup\{0, 0\} = 0$;
  - $(a, a)$: $\inf\{a, a\} = a$, $\sup\{a, a\} = a$;
  - $(1, 1)$: $\inf\{1, 1\} = 1$, $\sup\{1, 1\} = 1$;
  - $(0, a)$ và $(a, 0)$: $\inf\{0, a\} = 0$, $\sup\{0, a\} = a$;
  - $(0, 1)$ và $(1, 0)$: $\inf\{0, 1\} = 0$, $\sup\{0, 1\} = 1$;
  - $(a, 1)$ và $(1, a)$: $\inf\{a, 1\} = a$, $\sup\{a, 1\} = 1$.
  Mọi cặp phần tử của $L$ đều có cận dưới lớn nhất và cận trên nhỏ nhất trong $L$, nên $(L, \le)$ là một **dàn** (có phần tử nhỏ nhất là $0$ và phần tử lớn nhất là $1$).

- **Giải thích vì sao $(L, \le)$ không phải là đại số Boole:**
  Mọi đại số Boole đều là dàn có bổ sung, tức là với mỗi phần tử $x \in L$ phải tồn tại ít nhất một phần tử bù $x' \in L$ sao cho $x \wedge x' = 0$ và $x \vee x' = 1$.
  Xét phần tử $a \in L$, ta thử tất cả $3$ phần tử của $L$:
  - Với $x = 0$: $a \vee 0 = a \neq 1$;
  - Với $x = a$: $a \wedge a = a \neq 0$ và $a \vee a = a \neq 1$;
  - Với $x = 1$: $a \wedge 1 = a \neq 0$.
  Vậy phần tử $a$ không có phần tử bù trong $L$. Do đó $(L, \le)$ là một dàn nhưng **không phải là đại số Boole**.

**b) Chứng minh đẳng cấu giữa các dàn thì bảo toàn quan hệ thứ tự:**

Cho hai dàn $(L_1, \wedge_1, \vee_1)$ và $(L_2, \wedge_2, \vee_2)$ với các quan hệ thứ tự cảm sinh tương ứng là $\le_1$ và $\le_2$. Giả sử $f: L_1 \to L_2$ là một **đẳng cấu dàn**, nghĩa là $f$ là một song ánh thỏa mãn với mọi $a, b \in L_1$:
$$f(a \wedge_1 b) = f(a) \wedge_2 f(b) \quad \text{và} \quad f(a \vee_1 b) = f(a) \vee_2 f(b).$$
Ta chứng minh với mọi $a, b \in L_1$:
$$a \le_1 b \iff f(a) \le_2 f(b).$$

- **Chiều thuận ($\Rightarrow$):** Giả sử $a \le_1 b$. Theo mối liên hệ giữa thứ tự và phép toán trong dàn $L_1$, ta có $a \vee_1 b = b$.
  Vì $f$ là đồng cấu dàn nên:
  $$f(a) \vee_2 f(b) = f(a \vee_1 b) = f(b).$$
  Theo mối liên hệ giữa thứ tự và phép toán trong dàn $L_2$, đẳng thức $f(a) \vee_2 f(b) = f(b)$ kéo theo $f(a) \le_2 f(b)$.

- **Chiều đảo ($\Leftarrow$):** Giả sử $f(a) \le_2 f(b)$. Trong dàn $L_2$, điều này tương đương với $f(a) \vee_2 f(b) = f(b)$.
  Do $f$ bảo toàn phép hợp nên:
  $$f(a \vee_1 b) = f(a) \vee_2 f(b) = f(b).$$
  Vì $f$ là đẳng cấu nên $f$ là song ánh, suy ra $f$ là **đơn ánh**. Từ $f(a \vee_1 b) = f(b)$ ta suy ra:
  $$a \vee_1 b = b.$$
  Trong dàn $L_1$, đẳng thức $a \vee_1 b = b$ tương đương với $a \le_1 b$.

Từ hai chiều trên, ta kết luận đẳng cấu giữa các dàn bảo toàn quan hệ thứ tự theo cả hai chiều: $a \le_1 b \iff f(a) \le_2 f(b)$ với mọi $a, b \in L_1$.

---

### Câu 5 (2đ)

#### 1. Đề bài
Cho hàm Boole $F(x, y, z)$ xác định bởi bảng dưới đây. Xác định công thức và vẽ mạch (chỉ sử dụng cổng `NOT`, `OR` và `AND`) thực hiện hàm Boole này.

| $x$ | $y$ | $z$ | $F$ |
| :---: | :---: | :---: | :---: |
| $0$ | $0$ | $0$ | $1$ |
| $0$ | $0$ | $1$ | $1$ |
| $0$ | $1$ | $0$ | $0$ |
| $0$ | $1$ | $1$ | $0$ |
| $1$ | $0$ | $0$ | $0$ |
| $1$ | $0$ | $1$ | $1$ |
| $1$ | $1$ | $0$ | $1$ |
| $1$ | $1$ | $1$ | $0$ |

#### 2. Kiến thức sử dụng
- **Dạng chuẩn 1 của hàm Boole (Bài giảng `B19`):** Tổng các tích cực tiểu tại các bộ $(x, y, z)$ làm cho $F(x, y, z) = 1$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Bảng $2 \times 4$ với hàng $x \in \{0, 1\}$, cột theo mã Gray $yz \in \{00, 01, 11, 10\}$; gom các ô $1$ liền kề thành nhóm $2^k$ ô để rút gọn biểu thức.
- **Mạch logic cơ bản (Bài giảng `B19`):** Dùng cổng `NOT` ($\bar{u}$), `AND` ($u \cdot v$) và `OR` ($u + v$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho bảng chân trị $3$ biến, yêu cầu tìm công thức và vẽ mạch chỉ dùng `NOT`, `OR`, `AND`.
- **Hướng tư duy:** Đọc $4$ dòng có $F = 1$ là $(0,0,0), (0,0,1), (1,0,1), (1,1,0)$; điền biểu đồ Karnaugh; gom $2$ cặp ô liền kề $\{m_0, m_1\}$ và $\{m_1, m_5\}$ cùng ô đơn $\{m_6\}$ (lưu ý nếu thay vào đó chỉ gom $\{m_0, m_1\}$ và giữ $m_5$ riêng thì không tối tiểu, còn nếu lấy thêm thừa số thì không cần thiết). Vẽ sơ đồ mạch đúng số cổng tương ứng.
- **Lỗi dễ mất điểm:** Không ghi thứ tự mã Gray đúng (`00, 01, 11, 10`); nhầm ô $(1, 1, 0)$ với $(1, 1, 1)$ khi điền cột `11` và `10`.

#### 4. Lời giải chuẩn tự luận

**Bước 1: Xác định công thức ở dạng chuẩn 1:**

Từ bảng chân trị, $F(x, y, z) = 1$ tại $4$ tổ hợp đầu vào:
- $(0, 0, 0) \to \bar{x}\bar{y}\bar{z}$ ($m_0$)
- $(0, 0, 1) \to \bar{x}\bar{y}z$ ($m_1$)
- $(1, 0, 1) \to x\bar{y}z$ ($m_5$)
- $(1, 1, 0) \to xy\bar{z}$ ($m_6$)

Công thức dạng chuẩn 1 của hàm là:
$$F(x, y, z) = \bar{x}\bar{y}\bar{z} + \bar{x}\bar{y}z + x\bar{y}z + xy\bar{z}.$$

**Bước 2: Rút gọn bằng biểu đồ Karnaugh:**

Lập biểu đồ Karnaugh với hàng $x \in \{0, 1\}$ và cột $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | **$1$** | **$1$** | $0$ | $0$ |
| **$1$ ($x$)** | $0$ | **$1$** | $0$ | **$1$** |

Khoanh các tế bào lớn nhất phủ hết mọi ô $1$:
1. **Nhóm 1** gồm $2$ ô kề nhau theo hàng $(x=0, yz=00)$ và $(x=0, yz=01)$: giữ nguyên $x=0, y=0$, khử biến $z$ $\implies \bar{x}\bar{y}$.
2. **Nhóm 2** gồm $2$ ô kề nhau theo cột $(x=0, yz=01)$ và $(x=1, yz=01)$: giữ nguyên $y=0, z=1$, khử biến $x$ $\implies \bar{y}z$.
3. **Nhóm 3** gồm $1$ ô đơn $(x=1, yz=10)$ (cả $3$ ô kề với nó là $(0,10)$, $(1,11)$, $(1,00)$ đều bằng $0$) $\implies xy\bar{z}$.

Công thức rút gọn tối tiểu của hàm Boole là:
$$F(x, y, z) = \bar{x}\bar{y} + \bar{y}z + xy\bar{z}.$$
*(Kiểm chứng lại bảng chân trị: với $(0,0,0) \to \bar{x}\bar{y}=1$; $(0,0,1) \to \bar{x}\bar{y}=1$; $(0,1,0) \to 0$; $(0,1,1) \to 0$; $(1,0,0) \to 0$; $(1,0,1) \to \bar{y}z=1$; $(1,1,0) \to xy\bar{z}=1$; $(1,1,1) \to 0$. Khớp $8/8$ dòng).*

**Bước 3: Vẽ mạch thực hiện chỉ sử dụng cổng `NOT`, `OR` và `AND`:**

Mạch gồm:
- $3$ cổng `NOT` tạo $\bar{x}$, $\bar{y}$, $\bar{z}$;
- $2$ cổng `AND` $2$ đầu vào cho $\bar{x}\bar{y}$ và $\bar{y}z$; $1$ cổng `AND` $3$ đầu vào cho $xy\bar{z}$;
- $1$ cổng `OR` $3$ đầu vào tổng hợp thành $F(x, y, z)$.

```text
x --+--[NOT]----[AND_1]--+
    |             ^      |
    +-------------+------+------+
    |             |      |      |
y --+--[NOT]------+      |      +--> [OR_1] --> F(x,y,z)
    |      |             |      |      ^
    |      +----[AND_2]--+------+      |
    |      |      ^             |      |
    +------+------+-------------+--[AND_3]
           |      |             |    ^
z ---------+------+--[NOT]------+----+
           |      |
           +------+  (dây z nối vào đầu vào thứ 2 của AND_2)
```

Mô tả tường minh từng cổng để đảm bảo không nhầm lẫn đường nối:
- `NOT_1`$(x) = \bar{x}$; `NOT_2`$(y) = \bar{y}$; `NOT_3`$(z) = \bar{z}$.
- `AND_1` nhận $(\bar{x}, \bar{y}) \to \bar{x}\bar{y}$.
- `AND_2` nhận $(\bar{y}, z) \to \bar{y}z$.
- `AND_3` nhận $(x, y, \bar{z}) \to xy\bar{z}$.
- `OR_1` nhận đầu ra của `AND_1`, `AND_2`, `AND_3` $\to \bar{x}\bar{y} + \bar{y}z + xy\bar{z} = F(x, y, z)$.
