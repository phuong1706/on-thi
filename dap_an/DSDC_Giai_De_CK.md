# Đáp Án Chi Tiết Đề Thi Cuối Kỳ — Đại Số Đại Cương (MI2150)

> **Nguồn đối chiếu chuẩn hóa:** Bộ bài giảng `B1`–`B19` môn Đại số đại cương (`TS. Lê Đình Nam`, ĐHBK Hà Nội) và ngân hàng đề thi cuối kỳ lưu trữ tại `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\`.
>
> **Quy ước ký hiệu theo bài giảng HUST:**
> - Phép cộng và nhân trong hàm Boole khi dùng ký hiệu đại số Boole: phép hợp (OR) ký hiệu $+$, phép giao (AND) ký hiệu $\cdot$ (hoặc viết liền), phép bù (NOT) ký hiệu $\bar{x}$ (hoặc $x'$); khi đề bài dùng ký hiệu logic ($\lor, \land, \neg$), lời giải giữ đồng nhất theo đề bài.
> - Lớp đồng dư trong vành thương / nhóm thương $\mathbb{Z}_n$: ký hiệu $\bar{a}$ hoặc $a \pmod n$; ideal sinh bởi đa thức $p$ ký hiệu $\langle p \rangle$ hoặc $(p)$ đúng theo nguyên văn từng đề.

## Mục lục 10 đề thi cuối kỳ

1. [Đề 1 — Kỳ 20251 (`DSDC_CK_20251.pdf`, trang 1)](#đề-1--kỳ-20251-dsdc_ck_20251pdf)
2. [Đề 2 — Kỳ 20251 (`DSDC_CK_20251.pdf`, trang 2)](#đề-2--kỳ-20251-dsdc_ck_20251pdf)
3. [Đề 1 — Kỳ 20241 (`DSDC_CK_20241.pdf`, trang 1)](#đề-1--kỳ-20241-dsdc_ck_20241pdf)
4. [Đề 2 — Kỳ 20241 (`DSDC_CK_20241.pdf`, trang 2)](#đề-2--kỳ-20241-dsdc_ck_20241pdf)
5. [Đề 1 — Kỳ 20231 (`DSDC_CK_20231_K67.pdf`)](#đề-1--kỳ-20231-dsdc_ck_20231_k67pdf)
6. [Đề 1 — Kỳ 20221 (`DSDC_CK_20221_K66.pdf`)](#đề-1--kỳ-20221-dsdc_ck_20221_k66pdf)
7. [Đề Kỳ 20201 (`DSDC_CK_20201_K64.pdf`)](#đề-kỳ-20201-dsdc_ck_20201_k64pdf)
8. [Đề 2 — Kỳ 20191 (`DSDC_CK_20191_K63.pdf`)](#đề-2--kỳ-20191-dsdc_ck_20191_k63pdf)
9. [Đề Kỳ 20182 (`DSDC_CK_20182_K62.pdf`)](#đề-kỳ-20182-dsdc_ck_20182_k62pdf)
10. [Đề 1 — Kỳ 20121 (`DSDC_CK_20121_K56.pdf`)](#đề-1--kỳ-20121-dsdc_ck_20121_k56pdf)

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

---

## Đề 1 — Kỳ 20241 (`DSDC_CK_20241.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
Nhóm $G$ có bảng phép toán như hình bên:

| $+$ | $e$ | $a$ | $b$ | $c$ |
| :---: | :---: | :---: | :---: | :---: |
| **$e$** | $e$ | $a$ | $b$ | $c$ |
| **$a$** | $a$ | $e$ | $c$ | $b$ |
| **$b$** | $b$ | $c$ | $e$ | $a$ |
| **$c$** | $c$ | $b$ | $a$ | $e$ |

a) Tìm tất cả các phần tử bậc $3$ của $G$.
b) Chỉ ra mọi nhóm con của $G$.

#### 2. Kiến thức sử dụng
- **Bậc của phần tử trong nhóm cộng (Bài giảng `B7`, `B11`):** Cho $(G, +)$ với phần tử đơn vị (trung hòa) là $e$. Bậc của phần tử $x \in G$, ký hiệu $\operatorname{ord}(x)$ hoặc $|x|$, là số nguyên dương $k$ nhỏ nhất sao cho $\underbrace{x + x + \dots + x}_{k \text{ lần}} = kx = e$.
- **Tiêu chuẩn kiểm tra nhóm con và Định lý Lagrange (Bài giảng `B7`, `B11`):**
  - Tập con khác rỗng $H \subseteq G$ là nhóm con của $(G, +)$ nếu đóng dưới phép cộng và phép lấy phần tử đối ($\forall x, y \in H,\ x - y \in H$). Với $H$ hữu hạn, chỉ cần kiểm tra $H \neq \emptyset$ và $H$ đóng dưới phép cộng ($\forall x, y \in H,\ x + y \in H$).
  - Theo Định lý Lagrange, cấp $|H|$ của mọi nhóm con $H \le G$ và bậc $\operatorname{ord}(x)$ của mọi phần tử $x \in G$ đều phải là ước của $|G|$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho bảng Cayley của nhóm cấp $4$ (cụ thể là nhóm Klein $V_4 \cong \mathbb{Z}_2 \times \mathbb{Z}_2$), yêu cầu tính bậc phần tử và liệt kê tất cả nhóm con.
- **Hướng tư duy:**
  - Ở ý (a), đọc trực tiếp từ bảng phép toán: $e$ là phần tử đơn vị; đường chéo chính toàn là $e$ nên mọi phần tử khác $e$ đều có bậc $2$. Tính cụ thể $kx$ cho từng phần tử và đối chiếu thêm với Định lý Lagrange ($|G| = 4$, mà $3 \nmid 4$).
  - Ở ý (b), theo Định lý Lagrange, mọi nhóm con $H$ của $G$ chỉ có thể có cấp là ước của $4$, tức $|H| \in \{1, 2, 4\}$. Liệt kê và kiểm tra từng trường hợp cấp để bảo đảm không sót nhóm con nào.
- **Lỗi dễ mất điểm:** Chỉ nói "$3 \nmid 4$ nên không có" mà không chỉ rõ bậc của từng phần tử trong $G$; quên kể nhóm con tầm thường $\{e\}$ hoặc chính $G$; không kiểm chứng tính đóng phép cộng của các nhóm con cấp $2$.

#### 4. Lời giải chuẩn tự luận

**a) Tìm tất cả các phần tử bậc $3$ của $G$:**

Từ hàng và cột ứng với $e$ trong bảng phép toán, ta có $e + x = x + e = x$ với mọi $x \in G = \{e, a, b, c\}$, nên $e$ là phần tử trung hòa (đơn vị cộng) của nhóm $(G, +)$.

Ta tính bậc của từng phần tử trong $G$ trực tiếp từ bảng phép toán:
- Với $x = e$: $1 \cdot e = e \implies \operatorname{ord}(e) = 1$.
- Với $x = a$: $1 \cdot a = a \neq e$; $2 \cdot a = a + a = e \implies \operatorname{ord}(a) = 2$.
- Với $x = b$: $1 \cdot b = b \neq e$; $2 \cdot b = b + b = e \implies \operatorname{ord}(b) = 2$.
- Với $x = c$: $1 \cdot c = c \neq e$; $2 \cdot c = c + c = e \implies \operatorname{ord}(c) = 2$.

*(Kiểm chứng thêm bằng Định lý Lagrange: $|G| = 4$, bậc của mọi phần tử phải chia hết $4$, mà $3 \nmid 4$ nên không thể có phần tử bậc $3$).*

**Kết luận:** Tập hợp các phần tử bậc $3$ của $G$ là tập rỗng $\emptyset$ (tức **không có phần tử nào** của $G$ có bậc $3$).

**b) Chỉ ra mọi nhóm con của $G$:**

Theo Định lý Lagrange, cấp $|H|$ của mọi nhóm con $H \le G$ phải là ước dương của $|G| = 4$, do đó $|H| \in \{1, 2, 4\}$. Mọi nhóm con đều phải chứa phần tử đơn vị $e$. Ta xét đầy đủ từng trường hợp:

1. **Trường hợp $|H| = 1$:** Chỉ có duy nhất nhóm con tầm thường $H_1 = \{e\}$.
   *Kiểm tra:* $e + e = e \in H_1$ và $-e = e \in H_1$. Vậy $H_1 = \{e\}$ là nhóm con của $G$.
2. **Trường hợp $|H| = 2$:** Nhóm con có dạng $H = \{e, x\}$ với $x \in \{a, b, c\}$. Vì $x + x = e$ với mọi $x \in \{a, b, c\}$ nên:
   - $H_2 = \{e, a\}$: $e+e=e, e+a=a, a+e=a, a+a=e \in H_2$ (đóng phép cộng và phép lấy đối). Vậy $H_2 = \{e, a\}$ là nhóm con cấp $2$.
   - $H_3 = \{e, b\}$: $e+e=e, e+b=b, b+e=b, b+b=e \in H_3$. Vậy $H_3 = \{e, b\}$ là nhóm con cấp $2$.
   - $H_4 = \{e, c\}$: $e+e=e, e+c=c, c+e=c, c+c=e \in H_4$. Vậy $H_4 = \{e, c\}$ là nhóm con cấp $2$.
3. **Trường hợp $|H| = 4$:** Chỉ có duy nhất $H_5 = G = \{e, a, b, c\}$ (chính nhóm $G$).

**Kết luận:** Nhóm $G$ có tất cả **$5$ nhóm con**:
$$\{e\},\quad \{e, a\},\quad \{e, b\},\quad \{e, c\},\quad G = \{e, a, b, c\}.$$

---

### Câu 2 (2đ)

#### 1. Đề bài
Cho vành đa thức $V = \mathbb{Z}_2[x]$, đa thức $p = x^2 + x + 1$ và ideal $I = \langle p \rangle$.
a) Chứng minh rằng $(x^3 + x) + I = I + (x + 1)$.
b) Xác định các phần tử phân biệt của vành thương $V/I$.
c) Tìm phần tử đối, phần tử nghịch đảo của $(x^3 + x) + I$ trên $V/I$.

#### 2. Kiến thức sử dụng
- **Ideal chính và vành thương $R/I$ (Bài giảng `B12`, `B14`):** Với vành giao hoán $V = \mathbb{Z}_2[x]$ và ideal $I = \langle p \rangle = \{p(x)q(x) \mid q(x) \in \mathbb{Z}_2[x]\}$:
  - Hai lớp ghép bằng nhau: $f + I = g + I \iff f - g \in I \iff p \mid (f - g)$ trong $\mathbb{Z}_2[x]$.
  - Vì $(V, +)$ giao hoán nên $I + g = g + I$.
  - Phép toán trên $V/I$: $(f + I) + (g + I) = (f + g) + I$ và $(f + I)(g + I) = (fg) + I$.
- **Phép chia có dư trong $F[x]$ (Bài giảng `B13`):** Với trường $F = \mathbb{Z}_2$ và $p \in \mathbb{Z}_2[x]$ có $\deg(p) = 2$, mọi $f \in \mathbb{Z}_2[x]$ đều viết duy nhất dưới dạng $f = q p + r$ với $r = 0$ hoặc $\deg(r) < 2$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Vành thương của vành đa thức trên trường hữu hạn $\mathbb{Z}_2$ theo ideal sinh bởi đa thức bậc $2$.
- **Hướng tư duy:**
  - Ở ý (a), thực hiện phép trừ $(x^3 + x) - (x + 1)$ trên $\mathbb{Z}_2[x]$ (chú ý trong $\mathbb{Z}_2$, $-1 = 1$ và $x + x = 0$), phân tích thành nhân tử chứa $p = x^2 + x + 1$.
  - Ở ý (b), dùng phép chia đa thức có dư cho $p$ bậc $2$ để chứng minh mọi phần tử của $V/I$ đều có dạng $(ax + b) + I$ ($a, b \in \mathbb{Z}_2$), rồi chứng minh $4$ lớp này đôi một phân biệt bằng so sánh bậc của hiệu.
  - Ở ý (c), thay lớp $(x^3 + x) + I$ bằng đại diện rút gọn $(x + 1) + I$ từ ý (a) để tính nhanh phần tử đối và thử tìm phần tử nghịch đảo (ở đây $x^2 + x + 1$ bất khả quy trên $\mathbb{Z}_2$ nên $V/I$ là trường $4$ phần tử $\mathbb{F}_4$, mọi phần tử khác $0$ đều khả nghịch).
- **Lỗi dễ mất điểm:** Quên hệ số lấy modulo $2$ ($1 + 1 = 0$, $-1 = 1$); không chứng minh $4$ phần tử ở ý (b) là *phân biệt*; hoặc nhầm lẫn giữa phần tử đối (cộng bằng $0+I$) và phần tử nghịch đảo (nhân bằng $1+I$).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh rằng $(x^3 + x) + I = I + (x + 1)$:**

Vì $V = \mathbb{Z}_2[x]$ là vành giao hoán nên phép cộng trên $V$ giao hoán, suy ra $I + (x + 1) = (x + 1) + I$.
Xét hiệu của hai đại diện trên $\mathbb{Z}_2[x]$ (lưu ý trong $\mathbb{Z}_2$, $-1 = 1$ và $1 + 1 = 0$):
$$(x^3 + x) - (x + 1) = x^3 + x + x + 1 = x^3 + 1 = x^3 - 1.$$
Phân tích $x^3 + 1$ trên $\mathbb{Z}_2[x]$:
$$(x + 1)(x^2 + x + 1) = x^3 + x^2 + x + x^2 + x + 1 = x^3 + (1+1)x^2 + (1+1)x + 1 = x^3 + 1.$$
Suy ra:
$$(x^3 + x) - (x + 1) = (x + 1) \cdot (x^2 + x + 1) = (x + 1) p \in \langle p \rangle = I.$$
Theo tính chất của lớp ghép theo ideal, ta có:
$$(x^3 + x) + I = (x + 1) + I = I + (x + 1).$$

**b) Xác định các phần tử phân biệt của vành thương $V/I$:**

Xét một phần tử bất kỳ $f(x) + I \in V/I$ với $f(x) \in \mathbb{Z}_2[x]$.
Vì $\mathbb{Z}_2$ là một trường và đa thức $p(x) = x^2 + x + 1 \neq 0$ có bậc $\deg(p) = 2$, theo định lý phép chia có dư trong $\mathbb{Z}_2[x]$, tồn tại duy nhất hai đa thức $q(x), r(x) \in \mathbb{Z}_2[x]$ sao cho:
$$f(x) = q(x) p(x) + r(x), \quad \text{với } r(x) = 0 \text{ hoặc } \deg(r) < 2.$$
Do $f(x) - r(x) = q(x) p(x) \in I$, ta có $f(x) + I = r(x) + I$.
Mọi đa thức $r(x) \in \mathbb{Z}_2[x]$ thỏa mãn $r = 0$ hoặc $\deg(r) \le 1$ đều viết dưới dạng $r(x) = ax + b$ với $a, b \in \mathbb{Z}_2 = \{0, 1\}$. Có đúng $2 \times 2 = 4$ đa thức như vậy là: $0$, $1$, $x$, $x + 1$.

Ta chứng minh $4$ lớp tương ứng $0 + I$, $1 + I$, $x + I$, $(x + 1) + I$ là **đôi một phân biệt**:
Giả sử $r_1 + I = r_2 + I$ với $r_1, r_2 \in \{0, 1, x, x + 1\}$. Khi đó $r_1 - r_2 \in I = \langle p \rangle$, tức tồn tại $h(x) \in \mathbb{Z}_2[x]$ sao cho $r_1 - r_2 = h(x) p(x)$.
Nếu $r_1 \neq r_2$ thì $r_1 - r_2 \neq 0$ và $h(x) \neq 0$, suy ra:
$$1 \ge \deg(r_1 - r_2) = \deg(h) + \deg(p) \ge 0 + 2 = 2 \quad (\text{vô lý}).$$
Do đó bắt buộc $r_1 = r_2$.

Vậy vành thương $V/I$ có đúng **$4$ phần tử phân biệt** là:
$$V/I = \big\{0 + I,\; 1 + I,\; x + I,\; (x + 1) + I\big\}.$$

**c) Tìm phần tử đối, phần tử nghịch đảo của $(x^3 + x) + I$ trên $V/I$:**

Theo câu (a), trên $V/I$ ta có $(x^3 + x) + I = (x + 1) + I$.

- **Tìm phần tử đối:**
  Phần tử trung hòa cộng của $V/I$ là $0 + I$. Ta tính trong $\mathbb{Z}_2[x]$:
  $$\big((x + 1) + I\big) + \big((x + 1) + I\big) = (2x + 2) + I = 0 + I.$$
  Vậy phần tử đối của $(x^3 + x) + I$ trên $V/I$ là chính nó: **$(x + 1) + I$** (cũng bằng $(x^3 + x) + I$).

- **Tìm phần tử nghịch đảo:**
  Phần tử đơn vị nhân của $V/I$ là $1 + I$. Ta tính tích của $(x + 1) + I$ với từng phần tử trong $V/I$:
  - $\big((x + 1) + I\big)(0 + I) = 0 + I \neq 1 + I$;
  - $\big((x + 1) + I\big)(1 + I) = (x + 1) + I \neq 1 + I$;
  - $\big((x + 1) + I\big)(x + I) = (x^2 + x) + I = \big((x^2 + x + 1) + 1\big) + I = (p + 1) + I = 1 + I$ (vì $p \in I$);
  - $\big((x + 1) + I\big)\big((x + 1) + I\big) = (x^2 + 1) + I = (p + x) + I = x + I \neq 1 + I$.

  Vậy phần tử nghịch đảo của $(x^3 + x) + I$ trên $V/I$ là **$x + I$**.

---

### Câu 3 (2đ)

#### 1. Đề bài
Biểu đồ nào trong $2$ biểu đồ Hasse cho bởi Hình $1$ dưới đây biểu diễn một dàn? Dàn đó có là dàn bù, dàn phân phối không?

*(Mô tả Hình 1 theo đề thi gốc: Hình a gồm $5$ đỉnh sắp dạng chữ X; Hình b gồm $7$ đỉnh tạo thành hai hình thoi ghép chung một đỉnh ở chính giữa theo chiều dọc).*

#### 2. Kiến thức sử dụng
- **Định nghĩa dàn (Bài giảng `B17`):** Tập sắp thứ tự $(L, \le)$ là một dàn nếu mọi cặp $x, y \in L$ đều tồn tại $\inf\{x, y\} = x \wedge y$ và $\sup\{x, y\} = x \vee y$ trong $L$.
- **Dàn bù (dàn có bổ sung — Bài giảng `B17`):** Dàn có chặn $(L, \wedge, \vee, 0, 1)$ là dàn bù nếu mỗi phần tử $x \in L$ đều có ít nhất một phần tử bù $x' \in L$ thỏa mãn $x \wedge x' = 0$ và $x \vee x' = 1$.
- **Dàn phân phối (Bài giảng `B17`):** Dàn $(L, \wedge, \vee)$ là dàn phân phối nếu với mọi $x, y, z \in L$:
  $$x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$$
  (tương đương với $x \vee (y \wedge z) = (x \vee y) \wedge (x \vee z)$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Nhận dạng dàn trực tiếp từ biểu đồ Hasse và kiểm tra hai tính chất đặc biệt (bù, phân phối).
- **Hướng tư duy:** Gắn nhãn rõ ràng từng đỉnh trên cả Hình a và Hình b để lập luận chặt chẽ:
  - Hình a: cặp $2$ phần tử tối tiểu không có chặn dưới chung (và cặp $2$ phần tử tối đại không có chặn trên chung) $\implies$ không phải dàn.
  - Hình b: đặt tên $7$ đỉnh từ dưới lên $0$, $\{a, b\}$, $c$, $\{d, e\}$, $1$. Mọi cặp đều có $\inf, \sup$ duy nhất $\implies$ là dàn. Kiểm tra đỉnh thắt cổ chai $c$ ($0 < c < 1$, mọi phần tử đều so sánh được với $c$) để kết luận ngay $c$ không có phần tử bù $\implies$ không phải dàn bù. Cuối cùng kiểm tra tính phân phối bằng định lý con cấm ($M_3, N_5$) hoặc chứng minh trực tiếp cho mọi bộ ba $(x, y, z)$ trên Hình b (vì chỉ cần một phần tử vừa là xích vừa là $2$ hình thoi nối tiếp, kiểm tra trực tiếp rất an toàn và chuẩn tự luận).
- **Lỗi dễ mất điểm:** Không đặt tên đỉnh cho biểu đồ Hasse khi giải thích; khẳng định Hình b phân phối mà không chứng minh (hoặc chỉ nói "không chứa $M_3, N_5$" trong khi cần chứng minh trực tiếp theo định nghĩa hoặc trích dẫn đầy đủ tiêu chuẩn); nhầm Hình b là dàn bù vì thấy có $2$ hình thoi.

#### 4. Lời giải chuẩn tự luận

Ta gắn nhãn các đỉnh của hai biểu đồ Hasse trong Hình $1$ như sau:

```text
Hình a:                  Hình b:
    d     e                  1
     \   /                  / \
      \ /                  d   e
       c                    \ /
      / \                    c
     /   \                  / \
    a     b                a   b
                            \ /
                             0
```

**1. Xét Hình a:**
Trên tập $5$ đỉnh $\{a, b, c, d, e\}$ với các quan hệ phủ $a \prec c$, $b \prec c$, $c \prec d$, $c \prec e$:
- Xét cặp phần tử $\{a, b\}$: tập các chặn dưới của $\{a, b\}$ là $\emptyset$, nên **không tồn tại $\inf\{a, b\}$** trong Hình a (tương tự, cặp $\{d, e\}$ không có chặn trên chung nên không tồn tại $\sup\{d, e\}$).
- **Kết luận:** Biểu đồ **Hình a không biểu diễn một dàn**.

**2. Xét Hình b:**
Trên tập $L = \{0, a, b, c, d, e, 1\}$ với các quan hệ phủ $0 \prec a, b$; $a, b \prec c$; $c \prec d, e$; $d, e \prec 1$.

- **Kiểm tra tính chất dàn:**
  - Nếu hai phần tử $x, y \in L$ so sánh được với nhau (chẳng hạn $x \le y$), thì luôn tồn tại $\inf\{x, y\} = x$ và $\sup\{x, y\} = y$.
  - Trong $L$ chỉ có đúng $2$ cặp phần tử không so sánh được với nhau:
    - Cặp $\{a, b\}$: tập chặn dưới là $\{0\}$ nên $\inf\{a, b\} = 0$; tập chặn trên là $\{c, d, e, 1\}$ có phần tử nhỏ nhất là $c$ nên $\sup\{a, b\} = c$.
    - Cặp $\{d, e\}$: tập chặn dưới là $\{0, a, b, c\}$ có phần tử lớn nhất là $c$ nên $\inf\{d, e\} = c$; tập chặn trên là $\{1\}$ nên $\sup\{d, e\} = 1$.
  - Vậy mọi cặp phần tử trong $L$ đều có $\inf$ và $\sup$ duy nhất, suy ra **Hình b biểu diễn một dàn** (dàn bị chặn với phần tử nhỏ nhất $0$ và phần tử lớn nhất $1$).

- **Xét tính chất dàn bù:**
  Xét phần tử $c \in L$. Để $L$ là dàn bù, phải tồn tại phần tử bù $c' \in L$ thỏa mãn $c \wedge c' = 0$ và $c \vee c' = 1$.
  Tuy nhiên, mọi phần tử $x \in L$ đều so sánh được với $c$:
  - Nếu $x \in \{0, a, b, c\}$ thì $x \le c \implies c \vee x = c \neq 1$.
  - Nếu $x \in \{d, e, 1\}$ thì $c \le x \implies c \wedge x = c \neq 0$.
  Do đó $c$ không có phần tử bù trong $L$. Vậy **dàn ở Hình b không phải là dàn bù**.

- **Xét tính chất dàn phân phối:**
  Ta chứng minh đẳng thức phân phối $x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$ đúng với mọi $x, y, z \in L$.
  Đặt $L_1 = \{0, a, b, c\}$ và $L_2 = \{c, d, e, 1\}$. Nhận xét rằng mọi phần tử thuộc $L_1$ đều nhỏ hơn hoặc bằng mọi phần tử thuộc $L_2$.
  - **Trường hợp 1:** $x = 0$ hoặc $x = 1$.
    - Nếu $x = 0$: $0 \wedge (y \vee z) = 0 = 0 \vee 0 = (0 \wedge y) \vee (0 \wedge z)$.
    - Nếu $x = 1$: $1 \wedge (y \vee z) = y \vee z = (1 \wedge y) \vee (1 \wedge z)$.
  - **Trường hợp 2:** $x = c$.
    Vì mọi phần tử $u \in L$ đều so sánh được với $c$:
    - Nếu $y, z \in L_1$ (tức $y \le c$ và $z \le c$), thì $y \vee z \le c$, nên $c \wedge (y \vee z) = y \vee z = (c \wedge y) \vee (c \wedge z)$.
    - Nếu ít nhất một trong hai phần tử $y, z$ thuộc $L_2$ (chẳng hạn $y \ge c$), thì $y \vee z \ge c$ và $c \wedge y = c \ge c \wedge z$, suy ra $c \wedge (y \vee z) = c = c \vee (c \wedge z) = (c \wedge y) \vee (c \wedge z)$.
  - **Trường hợp 3:** $x \in \{a, b\}$. Không mất tổng quát xét $x = a$ (trường hợp $x = b$ đổi vai trò $a, b$ hoàn toàn tương tự).
    - Nếu trong $y, z$ có ít nhất một phần tử thuộc $L_2$ (tức $\ge c > a$): giả sử $y \ge c$, khi đó $y \vee z \ge c > a \implies a \wedge (y \vee z) = a$, đồng thời $a \wedge y = a \implies (a \wedge y) \vee (a \wedge z) = a \vee (a \wedge z) = a$. Hai vế bằng nhau.
    - Nếu cả $y, z \in L_1 = \{0, a, b, c\}$: khi đó kiểm tra riêng trên hình thoi $L_1$:
      - Nếu một trong $y, z$ bằng $0$ (chẳng hạn $z = 0$): $a \wedge (y \vee 0) = a \wedge y = (a \wedge y) \vee 0 = (a \wedge y) \vee (a \wedge 0)$.
      - Nếu một trong $y, z$ bằng $c$ (chẳng hạn $y = c$): $a \wedge (c \vee z) = a \wedge c = a$ và $(a \wedge c) \vee (a \wedge z) = a \vee (a \wedge z) = a$.
      - Nếu $y, z \in \{a, b\}$: khi $y = z = a$ hai vế đều bằng $a$; khi $y = z = b$ hai vế đều bằng $0$; khi $\{y, z\} = \{a, b\}$ thì $a \wedge (a \vee b) = a \wedge c = a$ và $(a \wedge a) \vee (a \wedge b) = a \vee 0 = a$.
  - **Trường hợp 4:** $x \in \{d, e\}$. Không mất tổng quát xét $x = d$ (với $x = e$ đổi vai trò $d, e$ tương tự).
    - Nếu $y = 1$ hoặc $z = 1$ (chẳng hạn $y = 1$): $d \wedge (1 \vee z) = d \wedge 1 = d$, và $(d \wedge 1) \vee (d \wedge z) = d \vee (d \wedge z) = d$.
    - Nếu $y, z \in L_1$ (tức $y \le c < d$ và $z \le c < d$): thì $y \vee z \le c < d$, nên $d \wedge (y \vee z) = y \vee z = (d \wedge y) \vee (d \wedge z)$.
    - Nếu có một phần tử $\in \{d, e\}$ và một phần tử $\in L_1$ (chẳng hạn $y \in \{d, e\}, z \in L_1$): khi đó $y \vee z = y$ (vì $z \le c \le y$), nên $d \wedge (y \vee z) = d \wedge y$. Mặt khác $d \wedge z = z \le c \le d \wedge y$, nên $(d \wedge y) \vee (d \wedge z) = (d \wedge y) \vee z = d \wedge y$. Hai vế bằng nhau.
    - Nếu $y, z \in \{d, e\}$: khi $y = z = d$ hai vế đều bằng $d$; khi $y = z = e$ hai vế đều bằng $c$; khi $\{y, z\} = \{d, e\}$ thì $d \wedge (d \vee e) = d \wedge 1 = d$ và $(d \wedge d) \vee (d \wedge e) = d \vee c = d$.

  Vì đẳng thức phân phối thỏa mãn trong mọi trường hợp, **dàn ở Hình b là một dàn phân phối**.

**Kết luận:** Chỉ có **Hình b** biểu diễn một dàn; dàn này là **dàn phân phối** nhưng **không phải dàn bù**.

---

### Câu 4 (3đ)

#### 1. Đề bài
Một mạch logic cho bởi Hình $2$ bên dưới:
- Đầu vào $x, y, z$.
- Cổng `AND` trên cùng (2 đầu vào) nhận $\bar{x}$ (qua cổng `NOT`) và $\bar{y}$ (qua cổng `NOT`).
- Cổng `AND` ở giữa (2 đầu vào) nhận $y$ và $z$.
- Cổng `AND` dưới cùng (3 đầu vào) nhận $\bar{y}$ (từ sau cổng `NOT` của $y$), $\bar{z}$ (qua cổng `NOT` của $z$) và $x$.
- Đầu ra của cả $3$ cổng `AND` đưa vào cổng đầu ra có nhãn `OR` cho ra $f(x, y, z)$. *(Lưu ý: theo nhãn chữ ghi rõ "OR" trên cổng cuối của đề thi gốc Hình 2, phép toán đầu ra là cổng `OR`).*

a) Viết biểu thức của hàm $f(x, y, z)$, sau đó đưa $f(x, y, z)$ về dạng chuẩn $1$.
b) Lập biểu đồ Karnaugh của $f(x, y, z)$, từ đó rút gọn biểu thức của hàm.
c) Vẽ mạch logic thực hiện $f(x, y, z)$ tương ứng với kết quả ở câu b.

#### 2. Kiến thức sử dụng
- **Đọc sơ đồ mạch logic và đại số Boole (Bài giảng `B19`):** Đọc theo luồng tín hiệu từ trái sang phải qua các cổng `NOT`, `AND`, `OR`.
- **Dạng chuẩn 1 (tổng các tích cực tiểu — Bài giảng `B19`):** Dùng luật phân phối và luật phần bù $u + \bar{u} = 1$ để khai triển mọi tích thiếu biến thành tổng các tích cực tiểu $3$ biến.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Bảng $2 \times 4$ hàng $x \in \{0, 1\}$, cột $yz \in \{00, 01, 11, 10\}$ theo mã Gray.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đọc mạch logic $\to$ đưa về dạng chuẩn $1$ $\to$ lập bảng Karnaugh rút gọn $\to$ vẽ lại mạch tối giản.
- **Hướng tư duy:** Kiểm tra cẩn thận các chấm nối dây trên Hình $2$:
  - Dây $x$ tách nhánh đi qua `NOT` vào chân $1$ của `AND` trên, và đi thẳng xuống chân $3$ của `AND` dưới.
  - Dây $y$ tách nhánh vào chân $1$ của `AND` giữa, và đi qua `NOT`; sau `NOT` của $y$ tách nhánh vào chân $2$ của `AND` trên và chân $1$ của `AND` dưới.
  - Dây $z$ tách nhánh vào chân $2$ của `AND` giữa, và đi qua `NOT` vào chân $2$ của `AND` dưới.
  Từ đó đọc đúng hàm $f(x, y, z) = \bar{x}\bar{y} + yz + x\bar{y}\bar{z}$. Khai triển ra $5$ tích cực tiểu, gom trên Karnaugh thấy có $2$ cách phủ tối tiểu tương đương nhau (cùng $3$ tích cực đại gồm $2$ biến).
- **Lỗi dễ mất điểm:** Nhìn nhầm dây nối ở các điểm giao nhau không có chấm đen; quên loại bỏ các tích cực tiểu trùng lặp khi đưa về dạng chuẩn $1$; hoặc bỏ sót một trong hai nhóm tối tiểu hợp lệ khi giải thích.

#### 4. Lời giải chuẩn tự luận

**a) Viết biểu thức của $f(x, y, z)$ và đưa về dạng chuẩn $1$:**

Theo sơ đồ Hình $2$:
- Cổng `AND` trên cùng nhận $\bar{x}$ và $\bar{y}$, cho đầu ra là $\bar{x}\bar{y}$.
- Cổng `AND` ở giữa nhận $y$ và $z$, cho đầu ra là $yz$.
- Cổng `AND` dưới cùng nhận $\bar{y}$, $\bar{z}$ và $x$, cho đầu ra là $x\bar{y}\bar{z}$.
- Cổng `OR` cuối hợp $3$ nhánh trên, do đó biểu thức của hàm là:
  $$f(x, y, z) = \bar{x}\bar{y} + yz + x\bar{y}\bar{z}.$$

Đưa $f(x, y, z)$ về **dạng chuẩn $1$** (tổng các tích cực tiểu $3$ biến) bằng phép nhân với $1 = u + \bar{u}$ cho các biến còn thiếu trong từng hạng tử:
- $\bar{x}\bar{y} = \bar{x}\bar{y}(z + \bar{z}) = \bar{x}\bar{y}z + \bar{x}\bar{y}\bar{z}$;
- $yz = (x + \bar{x})yz = xyz + \bar{x}yz$;
- $x\bar{y}\bar{z}$ đã đủ $3$ biến.

Cộng lại và loại bỏ nếu có số hạng trùng (ở đây $5$ tích đều phân biệt):
$$f(x, y, z) = \bar{x}\bar{y}\bar{z} + \bar{x}\bar{y}z + \bar{x}yz + x\bar{y}\bar{z} + xyz.$$

**b) Lập biểu đồ Karnaugh và rút gọn biểu thức:**

Các tích cực tiểu của $f$ tương ứng với $5$ bộ $(x, y, z)$: $(0,0,0), (0,0,1), (0,1,1), (1,0,0), (1,1,1)$. Ta điền biểu đồ Karnaugh với hàng $x \in \{0, 1\}$ và cột theo mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | **$1$** | **$1$** | **$1$** | $0$ |
| **$1$ ($x$)** | **$1$** | $0$ | **$1$** | $0$ |

Nhận xét trên biểu đồ Karnaugh (không có nhóm $4$ ô $1$ nào):
- Ô $(1, 00)$ chỉ có thể ghép với ô $(0, 00)$ $\implies$ nhóm cốt yếu $1$: $\{(0,00), (1,00)\}$, khử $x$, thu được $\bar{y}\bar{z}$.
- Ô $(1, 11)$ chỉ có thể ghép với ô $(0, 11)$ $\implies$ nhóm cốt yếu $2$: $\{(0,11), (1,11)\}$, khử $x$, thu được $yz$.
- Ô $(0, 01)$ còn lại có đúng $2$ cách ghép thành cặp $2$ ô:
  - *Cách 1:* Ghép với ô $(0, 00)$ $\implies$ nhóm $\{(0,00), (0,01)\}$, khử $z$, thu được $\bar{x}\bar{y}$.
  - *Cách 2:* Ghép với ô $(0, 11)$ $\implies$ nhóm $\{(0,01), (0,11)\}$, khử $y$, thu được $\bar{x}z$.

Vậy biểu thức rút gọn tối tiểu của $f(x, y, z)$ có **$2$ dạng tương đương**:
$$f(x, y, z) = \bar{y}\bar{z} + yz + \bar{x}\bar{y} \qquad \text{hoặc} \qquad f(x, y, z) = \bar{y}\bar{z} + yz + \bar{x}z.$$
*(So với mạch ban đầu có $1$ cổng `AND` $3$ đầu vào, kết quả rút gọn chỉ còn toàn bộ cổng `AND` $2$ đầu vào với ít biến hơn: từ $7$ ký tự biến giảm xuống $6$ ký tự biến).*

**c) Vẽ mạch logic thực hiện $f(x, y, z)$ theo kết quả câu b:**

Chọn biểu thức rút gọn $f(x, y, z) = \bar{y}\bar{z} + yz + \bar{x}\bar{y}$. Mạch gồm $3$ cổng `NOT` ($\bar{x}, \bar{y}, \bar{z}$), $3$ cổng `AND` $2$ đầu vào ($\bar{x}\bar{y}$, $yz$, $\bar{y}\bar{z}$) và $1$ cổng `OR` $3$ đầu vào:

```text
x ----[NOT]---------[AND_1]--+
                      ^      |
y --+-[NOT]-----------+      |
    |   |                    +--> [OR] ---> f(x,y,z)
    |   +-----------[AND_3]--+     ^
    |                 ^      |     |
    +----[AND_2]------+------+-----+
           ^          |
z --+------+          |
    +----[NOT]--------+
```

Chi tiết đấu nối các cổng:
- `NOT_1`$(x) = \bar{x}$; `NOT_2`$(y) = \bar{y}$; `NOT_3`$(z) = \bar{z}$.
- `AND_1` nhận $(\bar{x}, \bar{y}) \to \bar{x}\bar{y}$.
- `AND_2` nhận $(y, z) \to yz$.
- `AND_3` nhận $(\bar{y}, \bar{z}) \to \bar{y}\bar{z}$.
- `OR` nhận $3$ đầu ra trên $\to \bar{x}\bar{y} + yz + \bar{y}\bar{z} = f(x, y, z)$.

*(Nếu chọn biểu thức $f = \bar{y}\bar{z} + yz + \bar{x}z$, chỉ cần thay cổng `AND_1` nhận $(\bar{x}, z)$ thay vì $(\bar{x}, \bar{y})$, mạch vẫn giữ nguyên số lượng cổng là $3$ `NOT`, $3$ `AND` $2$ đầu vào và $1$ `OR` $3$ đầu vào).*

---

### Câu 5 (1đ)

#### 1. Đề bài
Vành $\mathbb{Z}_4 \times \mathbb{Z}_5$ với hai phép toán được định nghĩa như sau:
- $(u_1, u_2) + (v_1, v_2) = \big((u_1 + v_1) \bmod 4,\; (u_2 + v_2) \bmod 5\big)$
- $(u_1, u_2)(v_1, v_2) = \big((u_1 v_1) \bmod 4,\; (u_2 v_2) \bmod 5\big)$

Vành này có đẳng cấu với vành $\mathbb{Z}_{20}$ không?

#### 2. Kiến thức sử dụng
- **Định nghĩa đẳng cấu vành (Bài giảng `B12`):** Ánh xạ $\varphi: R \to S$ là một *đẳng cấu vành* nếu $\varphi$ là song ánh và bảo toàn cả hai phép toán vành (cộng, nhân) cùng phần tử đơn vị:
  $$\varphi(a + b) = \varphi(a) + \varphi(b), \quad \varphi(ab) = \varphi(a)\varphi(b), \quad \varphi(1_R) = 1_S.$$
- **Định lý Trung Hoa về phần dư dạng vành (Bài giảng `B14`):** Nếu $\gcd(m, n) = 1$ thì $\mathbb{Z}_{mn} \cong \mathbb{Z}_m \times \mathbb{Z}_n$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đẳng cấu giữa tích trực tiếp hai vành $\mathbb{Z}_m \times \mathbb{Z}_n$ và vành $\mathbb{Z}_{mn}$.
- **Hướng tư duy:** Vì $\gcd(4, 5) = 1$ nên câu trả lời là **CÓ**. Để đạt điểm tối đa trong bài tự luận (không chỉ trích dẫn tên định lý), cần tự xây dựng tường minh ánh xạ $\varphi: \mathbb{Z}_{20} \to \mathbb{Z}_4 \times \mathbb{Z}_5$ bởi $\varphi(\bar{x}_{20}) = (\bar{x}_4, \bar{x}_5)$ và chứng minh đủ $4$ ý:
  1. Tính **xác định tốt** của $\varphi$;
  2. $\varphi$ là **đồng cấu vành** (bảo toàn cộng, nhân, đơn vị);
  3. $\varphi$ là **đơn ánh** (thông qua $\ker(\varphi) = \{\bar{0}_{20}\}$);
  4. $\varphi$ là **toàn ánh** (vì $|\mathbb{Z}_{20}| = |\mathbb{Z}_4 \times \mathbb{Z}_5| = 20$ hữu hạn).
- **Lỗi dễ mất điểm:** Chỉ ghi "theo Định lý Trung Hoa vì $\gcd(4, 5) = 1$ nên đẳng cấu" (quá ngắn, mất điểm chứng minh); quên kiểm tra tính xác định tốt của $\varphi(\bar{x}_{20}) = (\bar{x}_4, \bar{x}_5)$; hoặc viết ánh xạ ngược từ $\mathbb{Z}_4 \times \mathbb{Z}_5 \to \mathbb{Z}_{20}$ rồi gặp khó khi viết công thức tường minh.

#### 4. Lời giải chuẩn tự luận

**Trả lời:** **Có.** Vành $\mathbb{Z}_4 \times \mathbb{Z}_5$ **đẳng cấu** với vành $\mathbb{Z}_{20}$.

*Chứng minh:*

Để tránh nhầm lẫn lớp đồng dư theo các mô-đun khác nhau, ký hiệu $[x]_{n}$ là lớp đồng dư của số nguyên $x$ trong $\mathbb{Z}_n$.
Xét ánh xạ $\varphi: \mathbb{Z}_{20} \to \mathbb{Z}_4 \times \mathbb{Z}_5$ xác định bởi:
$$\varphi([x]_{20}) = \big([x]_4,\; [x]_5\big), \quad \forall [x]_{20} \in \mathbb{Z}_{20}.$$

Ta kiểm tra lần lượt các điều kiện để $\varphi$ là một đẳng cấu vành:

1. **Tính xác định tốt (không phụ thuộc chọn đại diện):**
   Giả sử $[x]_{20} = [y]_{20}$ trong $\mathbb{Z}_{20}$. Khi đó $20 \mid (x - y)$.
   Vì $4 \mid 20$ và $5 \mid 20$, theo tính bắc cầu của quan hệ chia hết, ta suy ra $4 \mid (x - y)$ và $5 \mid (x - y)$.
   Do đó $[x]_4 = [y]_4$ trong $\mathbb{Z}_4$ và $[x]_5 = [y]_5$ trong $\mathbb{Z}_5$, tức là:
   $$\varphi([x]_{20}) = \big([x]_4, [x]_5\big) = \big([y]_4, [y]_5\big) = \varphi([y]_{20}).$$
   Vậy $\varphi$ xác định tốt.

2. **Tính đồng cấu vành:** Với mọi $[x]_{20}, [y]_{20} \in \mathbb{Z}_{20}$:
   - *Bảo toàn phép cộng:*
     $$\varphi\big([x]_{20} + [y]_{20}\big) = \varphi\big([x + y]_{20}\big) = \big([x + y]_4,\; [x + y]_5\big)$$
     $$= \big(([x]_4 + [y]_4),\; ([x]_5 + [y]_5)\big) = \big([x]_4, [x]_5\big) + \big([y]_4, [y]_5\big) = \varphi([x]_{20}) + \varphi([y]_{20}).$$
   - *Bảo toàn phép nhân:*
     $$\varphi\big([x]_{20} \cdot [y]_{20}\big) = \varphi\big([xy]_{20}\big) = \big([xy]_4,\; [xy]_5\big)$$
     $$= \big([x]_4 [y]_4,\; [x]_5 [y]_5\big) = \big([x]_4, [x]_5\big)\big([y]_4, [y]_5\big) = \varphi([x]_{20}) \varphi([y]_{20}).$$
   - *Bảo toàn phần tử đơn vị:*
     $$\varphi([1]_{20}) = ([1]_4, [1]_5) = 1_{\mathbb{Z}_4 \times \mathbb{Z}_5}.$$
   Vậy $\varphi$ là một đồng cấu vành.

3. **Tính đơn ánh:**
   Xét hạt nhân $\ker(\varphi) = \big\{[x]_{20} \in \mathbb{Z}_{20} \mid \varphi([x]_{20}) = ([0]_4, [0]_5)\big\}$.
   Ta có:
   $$[x]_{20} \in \ker(\varphi) \iff \begin{cases} [x]_4 = [0]_4 \\ [x]_5 = [0]_5 \end{cases} \iff \begin{cases} 4 \mid x \\ 5 \mid x \end{cases}.$$
   Vì $\gcd(4, 5) = 1$, từ $4 \mid x$ và $5 \mid x$ suy ra $\operatorname{BCNN}(4, 5) = 20 \mid x$, tức là $[x]_{20} = [0]_{20}$.
   Do đó $\ker(\varphi) = \{[0]_{20}\}$, suy ra $\varphi$ là **đơn ánh**.

4. **Tính toàn ánh (và kết luận đẳng cấu):**
   Hai tập hợp $\mathbb{Z}_{20}$ và $\mathbb{Z}_4 \times \mathbb{Z}_5$ đều hữu hạn và có cùng số phần tử:
   $$|\mathbb{Z}_{20}| = 20 = 4 \times 5 = |\mathbb{Z}_4 \times \mathbb{Z}_5|.$$
   Một đơn ánh giữa hai tập hữu hạn có cùng lực lượng là một **song ánh**.
   Vậy $\varphi$ là một đẳng cấu vành, hay $\mathbb{Z}_4 \times \mathbb{Z}_5 \cong \mathbb{Z}_{20}$.

---

## Đề 2 — Kỳ 20241 (`DSDC_CK_20241.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
Nhóm $G$ có bảng phép toán như hình bên:

| $+$ | $e$ | $a$ | $b$ | $c$ |
| :---: | :---: | :---: | :---: | :---: |
| **$e$** | $e$ | $c$ | $b$ | $a$ |
| **$a$** | $a$ | $e$ | $c$ | $b$ |
| **$b$** | $b$ | $a$ | $e$ | $c$ |
| **$c$** | $c$ | $b$ | $a$ | $e$ |

a) Tìm tất cả các phần tử bậc $3$ của $G$.
b) Chỉ ra mọi nhóm con của $G$.

#### 2. Kiến thức sử dụng
- **Định nghĩa nhóm và bảng Cayley (Bài giảng `B7`):** $(G, +)$ là một nhóm nếu phép toán $+$ thỏa mãn tính kết hợp, tồn tại phần tử đơn vị (trung hòa) hai phía $e$ sao cho $e + x = x + e = x\ (\forall x \in G)$, và mỗi phần tử có phần tử đối.
- **Bậc của phần tử và Định lý Lagrange (Bài giảng `B7`, `B11`):**
  - Bậc của $x \in G$ là số nguyên dương $k$ nhỏ nhất sao cho $kx = e$.
  - Cấp của mọi nhóm con $H \le G$ và bậc của mọi phần tử $x \in G$ đều là ước của $|G|$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phát hiện lỗi in ấn trong PDF đề thi gốc:**
  Kiểm tra trực tiếp bảng phép toán in trong tệp `DSDC_CK_20241.pdf` (trang $2$): với phép gán $(e, a, b, c) \leftrightarrow (0, 1, 2, 3)$, bảng đã in thực chất cho kết quả $i + j \equiv (i - j) \pmod 4$. Bảng này **vi phạm tiên đề nhóm** (không có phần tử đơn vị hai phía vì $e + a = c \neq a$, và không kết hợp vì $(e + e) + a = c \neq a = e + (e + a)$).
  Tuy nhiên, kết luận của đề thi về mặt lý thuyết nhóm cấp $4$ vẫn không thay đổi ở câu (a) và ý đồ đề thi là nhóm cyclic cấp $4$ ($G \cong \mathbb{Z}_4$).
- **Hướng tư duy:**
  1. Chỉ rõ lỗi in ấn của bảng trong đề gốc một cách minh bạch (không bỏ qua);
  2. Áp dụng Định lý Lagrange cho mọi nhóm cấp $4$ để trả lời câu (a) một cách bất biến;
  3. Khôi phục bảng phép toán đúng của nhóm cyclic cấp $4$ ($\mathbb{Z}_4$: $(i + j) \bmod 4$, tương phản với nhóm Klein $V_4$ ở Đề $1$) rồi giải trọn vẹn cả câu (a) và câu (b).
- **Lỗi dễ mất điểm:** Bỏ qua không kiểm tra tiên đề đơn vị/kết hợp trên bảng in sai; hoặc nhầm $G \cong \mathbb{Z}_4$ với $V_4$ (nhóm $\mathbb{Z}_4$ chỉ có $3$ nhóm con, không phải $5$ nhóm con như Đề $1$).

#### 4. Lời giải chuẩn tự luận

**Lưu ý quan trọng về bảng phép toán trong đề gốc:**
Kiểm tra bảng in trong đề thi, ta thấy cột $e$ cho $x + e = x$ nhưng hàng $e$ lại cho $e + a = c \neq a$, $e + c = a \neq c$ (ứng với phép trừ $(i - j) \bmod 4$ khi gán $e=0, a=1, b=2, c=3$). Phép toán như bảng in không có phần tử đơn vị hai phía và không có tính kết hợp (chẳng hạn $(e + e) + a = e + a = c$, trong khi $e + (e + a) = e + c = a \neq c$), nên không lập thành một nhóm.
Đây là lỗi chế bản khi đảo thứ tự các phần tử trong bảng phép cộng của nhóm cyclic cấp $4$ ($G \cong \mathbb{Z}_4$, tức $x + y \leftrightarrow (i + j) \bmod 4$):

| $+$ | $e$ | $a$ | $b$ | $c$ |
| :---: | :---: | :---: | :---: | :---: |
| **$e$** | $e$ | $a$ | $b$ | $c$ |
| **$a$** | $a$ | $b$ | $c$ | $e$ |
| **$b$** | $b$ | $c$ | $e$ | $a$ |
| **$c$** | $c$ | $e$ | $a$ | $b$ |

Dưới đây trình bày lời giải đầy đủ trên nhóm $G$ cấp $4$ theo đúng bảng phép toán chuẩn của $\mathbb{Z}_4$ ở trên (đồng thời lưu ý kết quả câu a đúng cho **mọi** nhóm cấp $4$).

**a) Tìm tất cả các phần tử bậc $3$ của $G$:**

- **Cách 1 (dùng Định lý Lagrange — đúng với mọi nhóm cấp $4$):**
  Vì $|G| = 4$, theo Định lý Lagrange, bậc $\operatorname{ord}(x)$ của bất kỳ phần tử $x \in G$ nào cũng phải là ước của $|G| = 4$, tức là $\operatorname{ord}(x) \in \{1, 2, 4\}$. Do $3 \nmid 4$ nên không thể có phần tử nào bậc $3$.
- **Cách 2 (tính trực tiếp theo bảng chuẩn của nhóm cyclic cấp $4$):**
  Từ bảng phép toán, $e$ là phần tử đơn vị cộng ($e + x = x + e = x$). Tính bậc từng phần tử:
  - $1 \cdot e = e \implies \operatorname{ord}(e) = 1$;
  - $1 \cdot a = a \neq e$, $2a = b \neq e$, $3a = b + a = c \neq e$, $4a = c + a = e \implies \operatorname{ord}(a) = 4$;
  - $1 \cdot b = b \neq e$, $2b = b + b = e \implies \operatorname{ord}(b) = 2$;
  - $1 \cdot c = c \neq e$, $2c = b \neq e$, $3c = b + c = a \neq e$, $4c = a + c = e \implies \operatorname{ord}(c) = 4$.

**Kết luận:** Tập hợp các phần tử bậc $3$ của $G$ là tập rỗng $\emptyset$ (**không có phần tử nào** có bậc $3$).

**b) Chỉ ra mọi nhóm con của $G$:**

Theo Định lý Lagrange, cấp $|H|$ của mọi nhóm con $H \le G$ phải là ước dương của $|G| = 4$, nên $|H| \in \{1, 2, 4\}$. Mọi nhóm con đều phải chứa phần tử đơn vị $e$. Ta xét hết các trường hợp:

1. **Trường hợp $|H| = 1$:** Nhóm con tầm thường $H_1 = \{e\}$.
   *Kiểm tra:* $e + e = e \in H_1$ và $-e = e \in H_1$. Vậy $H_1 = \{e\}$ là nhóm con của $G$.
2. **Trường hợp $|H| = 2$:** Nhóm con có dạng $\{e, x\}$ với $x \neq e$ thỏa mãn $x + x = e$ (tức $\operatorname{ord}(x) = 2$).
   - Nếu chọn $x = a$: $a + a = b \notin \{e, a\}$ (loại);
   - Nếu chọn $x = c$: $c + c = b \notin \{e, c\}$ (loại);
   - Nếu chọn $x = b$: $H_2 = \{e, b\}$ có $e + e = e$, $e + b = b + e = b$, $b + b = e \in H_2$ (đóng phép cộng và phép lấy đối). Vậy $H_2 = \{e, b\}$ là nhóm con cấp $2$ duy nhất của $G$.
3. **Trường hợp $|H| = 4$:** Chính là toàn bộ nhóm $H_3 = G = \{e, a, b, c\}$.

**Kết luận:** Nhóm $G$ (theo bảng chuẩn cyclic cấp $4$) có đúng **$3$ nhóm con**:
$$\{e\},\quad \{e, b\},\quad G = \{e, a, b, c\}.$$

---

### Câu 2 (2đ)

#### 1. Đề bài
Cho vành đa thức $V = \mathbb{Z}_2[x]$, $p = x^2 + 1$ và ideal $I = \langle p \rangle$.
a) Chứng minh rằng $I + (x^3 + x^2) = (x + 1) + I$.
b) Xác định các phần tử phân biệt của vành thương $V/I$.
c) Tìm phần tử đối, phần tử nghịch đảo của $I + (x^3 + x^2)$ trên $V/I$.

#### 2. Kiến thức sử dụng
- **Ideal và vành thương $R/I$ (Bài giảng `B12`, `B14`):** Với vành giao hoán $V = \mathbb{Z}_2[x]$ và ideal $I = \langle p \rangle$:
  - $f + I = g + I \iff f - g \in I \iff p \mid (f - g)$ trên $\mathbb{Z}_2[x]$, và $I + f = f + I$.
  - Phần tử đối của $f + I$ là $(-f) + I$. Phần tử $f + I$ có nghịch đảo trên $V/I$ nếu tồn tại $g + I \in V/I$ sao cho $(f + I)(g + I) = 1 + I$.
- **Phép chia có dư trên $\mathbb{Z}_2[x]$ (Bài giảng `B13`):** Mọi $f \in \mathbb{Z}_2[x]$ đều biểu diễn duy nhất dưới dạng $f = qp + r$ với $r = 0$ hoặc $\deg(r) < \deg(p) = 2$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Vành thương $\mathbb{Z}_2[x]/\langle x^2 + 1 \rangle$. Chú ý sự khác biệt then chốt so với Đề $1$: đa thức $p = x^2 + 1 = (x + 1)^2$ trên $\mathbb{Z}_2[x]$ **khả quy**, nên vành thương này **không phải là trường** và **có ước của $0$**!
- **Hướng tư duy:**
  - Ý (a): tính $(x^3 + x^2) - (x + 1)$ trên $\mathbb{Z}_2[x]$, phân tích thành $(x + 1)(x^2 + 1) \in I$.
  - Ý (b): dùng phép chia có dư cho $p$ bậc $2$ và so sánh bậc để chỉ ra đủ $4$ lớp phân biệt.
  - Ý (c): thay $I + (x^3 + x^2)$ bởi $(x + 1) + I$. Phần tử đối là chính nó; phần tử nghịch đảo **không tồn tại** vì $((x + 1) + I)^2 = (x^2 + 1) + I = 0 + I$ (là ước của $0$), hoặc kiểm chứng nhân trực tiếp với toàn bộ $4$ phần tử của $V/I$.
- **Lỗi dễ mất điểm:** Quên chứng minh $4$ phần tử ở ý (b) phân biệt; hoặc đoán nhầm $V/I$ là trường như Đề $1$ rồi đi tìm nghịch đảo một cách sai lầm.

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh rằng $I + (x^3 + x^2) = (x + 1) + I$:**

Vì $V = \mathbb{Z}_2[x]$ là vành giao hoán theo phép cộng nên $I + (x^3 + x^2) = (x^3 + x^2) + I$.
Xét hiệu trên $\mathbb{Z}_2[x]$ (với $-1 = 1$ trong $\mathbb{Z}_2$):
$$(x^3 + x^2) - (x + 1) = x^3 + x^2 + x + 1.$$
Phân tích nhân tử đa thức này:
$$x^3 + x^2 + x + 1 = x^2(x + 1) + (x + 1) = (x + 1)(x^2 + 1) = (x + 1) p \in \langle p \rangle = I.$$
Vì $(x^3 + x^2) - (x + 1) \in I$ nên hai lớp ghép trùng nhau:
$$I + (x^3 + x^2) = (x^3 + x^2) + I = (x + 1) + I.$$

**b) Xác định các phần tử phân biệt của vành thương $V/I$:**

Xét một phần tử bất kỳ $f(x) + I \in V/I$ với $f(x) \in \mathbb{Z}_2[x]$.
Vì $\mathbb{Z}_2$ là một trường và $p(x) = x^2 + 1$ có bậc $\deg(p) = 2$, theo định lý phép chia có dư trong $\mathbb{Z}_2[x]$, tồn tại duy nhất $q(x), r(x) \in \mathbb{Z}_2[x]$ sao cho:
$$f(x) = q(x)p(x) + r(x), \quad \text{với } r(x) = 0 \text{ hoặc } \deg(r) < 2.$$
Khi đó $f(x) - r(x) = q(x)p(x) \in I$, nên $f(x) + I = r(x) + I$.
Mọi đa thức $r(x) \in \mathbb{Z}_2[x]$ có $r = 0$ hoặc $\deg(r) \le 1$ đều viết dưới dạng $r(x) = ax + b$ với $a, b \in \mathbb{Z}_2 = \{0, 1\}$, tạo thành đúng $4$ đa thức: $0$, $1$, $x$, $x + 1$.

Ta chứng minh $4$ lớp $0 + I$, $1 + I$, $x + I$, $(x + 1) + I$ là **đôi một phân biệt**:
Giả sử $r_1 + I = r_2 + I$ với $r_1, r_2 \in \{0, 1, x, x + 1\}$. Khi đó $r_1 - r_2 \in I = \langle p \rangle$, tức tồn tại $h(x) \in \mathbb{Z}_2[x]$ sao cho $r_1 - r_2 = h(x) p(x)$.
Nếu $r_1 \neq r_2$ thì $r_1 - r_2 \neq 0$ và $h(x) \neq 0$, suy ra:
$$1 \ge \deg(r_1 - r_2) = \deg(h) + \deg(p) \ge 0 + 2 = 2 \quad (\text{mâu thuẫn}).$$
Do đó $r_1 = r_2$.

Vậy vành thương $V/I$ gồm đúng **$4$ phần tử phân biệt** là:
$$V/I = \big\{0 + I,\; 1 + I,\; x + I,\; (x + 1) + I\big\}.$$

**c) Tìm phần tử đối, phần tử nghịch đảo của $I + (x^3 + x^2)$ trên $V/I$:**

Theo câu (a), $I + (x^3 + x^2) = (x + 1) + I$.

- **Tìm phần tử đối:**
  Phần tử không (trung hòa cộng) của $V/I$ là $0 + I$. Trong $\mathbb{Z}_2[x]$ ta có:
  $$\big((x + 1) + I\big) + \big((x + 1) + I\big) = (2x + 2) + I = 0 + I.$$
  Vậy phần tử đối của $I + (x^3 + x^2)$ trên $V/I$ là **$(x + 1) + I$** (cũng chính là $I + (x^3 + x^2)$).

- **Tìm phần tử nghịch đảo:**
  Phần tử đơn vị nhân của $V/I$ là $1 + I$.
  Ta kiểm tra tích của $(x + 1) + I$ với tất cả $4$ phần tử của $V/I$:
  - $\big((x + 1) + I\big)(0 + I) = 0 + I \neq 1 + I$;
  - $\big((x + 1) + I\big)(1 + I) = (x + 1) + I \neq 1 + I$;
  - $\big((x + 1) + I\big)(x + I) = (x^2 + x) + I = \big((x^2 + 1) + (x + 1)\big) + I = (x + 1) + I \neq 1 + I$;
  - $\big((x + 1) + I\big)\big((x + 1) + I\big) = (x^2 + 2x + 1) + I = (x^2 + 1) + I = p + I = 0 + I \neq 1 + I$.

  *(Cách giải thích bản chất: vì $((x + 1) + I)^2 = 0 + I$ trong khi $(x + 1) + I \neq 0 + I$, nên $(x + 1) + I$ là một ước của $0$ khác $0$, do đó không thể khả nghịch trong vành $V/I$).*

  **Kết luận:** Phần tử $I + (x^3 + x^2)$ **không có phần tử nghịch đảo** trên $V/I$.

---

### Câu 3 (2đ)

#### 1. Đề bài
Biểu đồ nào trong $2$ biểu đồ Hasse cho bởi Hình $1$ dưới đây biểu diễn một dàn? Dàn đó có là dàn bù, dàn phân phối không?

*(Mô tả Hình 1 theo đề thi gốc: Hình a là một hình thoi $4$ đỉnh; Hình b là một hình thoi $4$ đỉnh ở dưới và từ đỉnh trên cùng của hình thoi đó mọc thêm $2$ nhánh rẽ lên $2$ đỉnh tối đại tách rời).*

#### 2. Kiến thức sử dụng
- **Định nghĩa dàn (Bài giảng `B17`):** Tập sắp thứ tự $(L, \le)$ là một dàn nếu với mọi $x, y \in L$, tồn tại $\inf\{x, y\} = x \wedge y$ và $\sup\{x, y\} = x \vee y$ trong $L$.
- **Dàn bù (Bài giảng `B17`):** Dàn có chặn $(L, \wedge, \vee, 0, 1)$ là dàn bù nếu mọi $x \in L$ đều có ít nhất một phần tử bù $x' \in L$ thỏa mãn $x \wedge x' = 0$ và $x \vee x' = 1$.
- **Dàn phân phối (Bài giảng `B17`):** Dàn $(L, \wedge, \vee)$ là dàn phân phối nếu với mọi $x, y, z \in L$, $x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Nhận dạng dàn từ biểu đồ Hasse $4$ đỉnh (hình thoi $M_2$) và $6$ đỉnh.
- **Hướng tư duy:** Đặt tên các đỉnh cho cả hai hình:
  - Hình a là hình thoi $0 \prec a, b \prec 1$: mọi cặp đều có $\inf$ và $\sup$ $\implies$ là dàn. Kiểm tra từng phần tử ($0, 1, a, b$) đều có phần tử bù $\implies$ là dàn bù. Kiểm tra đẳng thức phân phối theo các trường hợp của $x$ $\implies$ là dàn phân phối (thực chất là đại số Boole $\mathbb{B}_2 \cong \mathcal{P}(\{1, 2\})$).
  - Hình b có $2$ phần tử tối đại tách rời $d, e$ ở trên đỉnh $c$: cặp $\{d, e\}$ không có chặn trên chung nên không tồn tại $\sup\{d, e\}$ $\implies$ không phải dàn.
- **Lỗi dễ mất điểm:** Không đặt tên đỉnh cho biểu đồ Hasse; khẳng định Hình a là dàn phân phối mà không chứng minh theo định nghĩa; hoặc chỉ giải thích Hình b sai bằng "có $2$ phần tử tối đại" (lưu ý: $2$ phần tử tối đại thì chắc chắn không có phần tử lớn nhất, từ đó trực tiếp suy ra cặp $2$ phần tử tối đại không có $\sup$, nhưng cần nêu rõ cặp $\{d, e\}$ nào không có chặn trên chung).

#### 4. Lời giải chuẩn tự luận

Ta gắn nhãn các đỉnh của hai biểu đồ Hasse trong Hình $1$ như sau:

```text
Hình a:                   Hình b:
      1                     d     e
     / \                     \   /
    a   b                     \ /
     \ /                       c
      0                       / \
                             a   b
                              \ /
                               0
```

**1. Xét Hình a:**
Tập hợp $L = \{0, a, b, 1\}$ với các quan hệ phủ $0 \prec a$, $0 \prec b$, $a \prec 1$, $b \prec 1$.

- **Kiểm tra tính chất dàn:**
  - Nếu $x, y \in L$ so sánh được (chẳng hạn $x \le y$), thì $\inf\{x, y\} = x \in L$ và $\sup\{x, y\} = y \in L$.
  - Trong $L$ chỉ có duy nhất $1$ cặp không so sánh được là $\{a, b\}$: tập chặn dưới là $\{0\}$ nên $\inf\{a, b\} = 0$; tập chặn trên là $\{1\}$ nên $\sup\{a, b\} = 1$.
  - Do đó mọi cặp phần tử đều có $\inf$ và $\sup$ trong $L$, nên **Hình a biểu diễn một dàn** (có phần tử nhỏ nhất $0$ và phần tử lớn nhất $1$).

- **Kiểm tra tính chất dàn bù:**
  Ta tìm phần tử bù cho từng phần tử của $L$:
  - Phần tử $0$ có phần tử bù là $1$ vì $0 \wedge 1 = 0$ và $0 \vee 1 = 1$.
  - Phần tử $1$ có phần tử bù là $0$ vì $1 \wedge 0 = 0$ và $1 \vee 0 = 1$.
  - Phần tử $a$ có phần tử bù là $b$ vì $a \wedge b = 0$ và $a \vee b = 1$.
  - Phần tử $b$ có phần tử bù là $a$ vì $b \wedge a = 0$ và $b \vee a = 1$.
  Mọi phần tử đều có phần tử bù, suy ra **dàn ở Hình a là dàn bù**.

- **Kiểm tra tính chất dàn phân phối:**
  Ta chứng minh $x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$ với mọi $x, y, z \in L$:
  - *Nếu $x = 0$:* $0 \wedge (y \vee z) = 0 = 0 \vee 0 = (0 \wedge y) \vee (0 \wedge z)$.
  - *Nếu $x = 1$:* $1 \wedge (y \vee z) = y \vee z = (1 \wedge y) \vee (1 \wedge z)$.
  - *Nếu $x = a$:* Xét tất cả các khả năng của $\{y, z\}$:
    - Nếu ít nhất một trong $y, z$ bằng $0$ (giả sử $z = 0$): $a \wedge (y \vee 0) = a \wedge y = (a \wedge y) \vee 0 = (a \wedge y) \vee (a \wedge 0)$.
    - Nếu ít nhất một trong $y, z$ bằng $1$ (giả sử $y = 1$): $a \wedge (1 \vee z) = a \wedge 1 = a$ và $(a \wedge 1) \vee (a \wedge z) = a \vee (a \wedge z) = a$.
    - Nếu $y, z \in \{a, b\}$:
      - $y = z = a$: $a \wedge (a \vee a) = a$ và $(a \wedge a) \vee (a \wedge a) = a$.
      - $y = z = b$: $a \wedge (b \vee b) = a \wedge b = 0$ và $(a \wedge b) \vee (a \wedge b) = 0 \vee 0 = 0$.
      - $\{y, z\} = \{a, b\}$: $a \wedge (a \vee b) = a \wedge 1 = a$ và $(a \wedge a) \vee (a \wedge b) = a \vee 0 = a$.
  - *Nếu $x = b$:* Hoàn toàn tương tự trường hợp $x = a$ khi thay vai trò của $a$ bởi $b$:
    - Nếu $z = 0$: $b \wedge (y \vee 0) = b \wedge y = (b \wedge y) \vee (b \wedge 0)$.
    - Nếu $y = 1$: $b \wedge (1 \vee z) = b = b \vee (b \wedge z) = (b \wedge 1) \vee (b \wedge z)$.
    - Nếu $y = z = b$: cả hai vế đều bằng $b$; nếu $y = z = a$: cả hai vế đều bằng $0$; nếu $\{y, z\} = \{a, b\}$: $b \wedge (a \vee b) = b \wedge 1 = b = 0 \vee b = (b \wedge a) \vee (b \wedge b)$.

  Do đó **dàn ở Hình a là dàn phân phối**.

**2. Xét Hình b:**
Trên tập $6$ đỉnh $\{0, a, b, c, d, e\}$ với các quan hệ phủ $0 \prec a, b$; $a, b \prec c$; $c \prec d, e$:
- Xét cặp phần tử $\{d, e\}$: vì cả $d$ và $e$ đều là phần tử tối đại phân biệt ($d \not\le e$ và $e \not\le d$) và không có phần tử nào nằm phía trên cả $d$ và $e$, nên tập các chặn trên của $\{d, e\}$ là $\emptyset$.
- Suy ra **không tồn tại $\sup\{d, e\}$** trong Hình b.
- Vậy **Hình b không biểu diễn một dàn**.

**Kết luận:** Chỉ có **Hình a** biểu diễn một dàn; dàn này vừa là **dàn bù**, vừa là **dàn phân phối**.

---

### Câu 4 (3đ)

#### 1. Đề bài
Một mạch logic cho bởi Hình $2$ bên dưới:
- Đầu vào $x, y, z$.
- Cổng `AND` trên cùng (3 đầu vào) nhận $\bar{x}$ (qua cổng `NOT`), $y$ và $z$.
- Cổng `AND` ở giữa (2 đầu vào) nhận $\bar{y}$ (qua cổng `NOT`) và $z$.
- Cổng `AND` dưới cùng (2 đầu vào) nhận $y$ và $\bar{z}$ (qua cổng `NOT`).
- Đầu ra của cả $3$ cổng `AND` đưa vào cổng đầu ra có nhãn `OR` cho ra $f(x, y, z)$.

*(Lưu ý khi đọc Hình 2 trên bản vẽ PDF: dây đứng nối vào cổng `NOT` dưới cùng và đầu vào thứ $3$ của cổng `AND` trên cùng xuất phát từ nhánh $z$ — tại vị trí nó cắt ngang đường $y$ bị vẽ chấm đen đè giao điểm trong file PDF gốc; đường $y$ đã nối trực tiếp vào đầu vào thứ $2$ của `AND` trên và đầu vào thứ $1$ của `AND` dưới, nên dây đứng thứ hai phải là $z$ mới đúng cấu trúc mạch $3$ biến không suy biến).*

a) Viết biểu thức của hàm $f(x, y, z)$, sau đó đưa $f(x, y, z)$ về dạng chuẩn $1$.
b) Lập biểu đồ Karnaugh của $f(x, y, z)$, từ đó rút gọn biểu thức của hàm.
c) Vẽ mạch logic thực hiện $f(x, y, z)$ tương ứng với kết quả ở câu b.

#### 2. Kiến thức sử dụng
- **Biểu thức Boole từ mạch logic (Bài giảng `B19`):** Đọc hàm Boole theo cổng `NOT`, `AND`, `OR`.
- **Dạng chuẩn 1 (tổng các tích cực tiểu — Bài giảng `B19`):** Dùng $u + \bar{u} = 1$ để bổ sung biến thiếu vào từng tích và gộp các tích trùng nhau theo luật lũy đẳng $A + A = A$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Bảng $2 \times 4$ hàng $x \in \{0, 1\}$, cột $yz \in \{00, 01, 11, 10\}$ theo mã Gray.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đọc mạch logic $\to$ khai triển dạng chuẩn $1$ $\to$ lập Karnaugh rút gọn $\to$ vẽ mạch tối giản.
- **Hướng tư duy:** Đọc $3$ nhánh vào cổng `OR`: nhánh $1$ là $\bar{x}yz$, nhánh $2$ là $\bar{y}z$, nhánh $3$ là $y\bar{z}$. Khai triển thành $5$ tích cực tiểu ($m_1, m_2, m_3, m_5, m_6$). Trên biểu đồ Karnaugh có đúng $2$ nhóm cốt yếu $2$ ô ($\bar{y}z$ và $y\bar{z}$) cùng ô $(0, 11)$ có $2$ cách ghép tương đương.
- **Lỗi dễ mất điểm:** Quên loại bỏ tích cực tiểu $\bar{x}yz$ bị xuất hiện lặp $2$ lần khi khai triển; xếp sai mã Gray trên bảng Karnaugh; hoặc vẽ thiếu cổng `NOT` cho biến dùng ở dạng phủ định.

#### 4. Lời giải chuẩn tự luận

**a) Viết biểu thức của $f(x, y, z)$ và đưa về dạng chuẩn $1$:**

Theo sơ đồ Hình $2$:
- Cổng `AND` trên cùng nhận $\bar{x}, y, z$, cho đầu ra là $\bar{x}yz$.
- Cổng `AND` ở giữa nhận $\bar{y}, z$, cho đầu ra là $\bar{y}z$.
- Cổng `AND` dưới cùng nhận $y, \bar{z}$, cho đầu ra là $y\bar{z}$.
- Cổng `OR` đầu ra hợp cả $3$ tích trên:
  $$f(x, y, z) = \bar{x}yz + \bar{y}z + y\bar{z}.$$

Đưa $f(x, y, z)$ về **dạng chuẩn $1$** (tổng các tích cực tiểu):
- $\bar{x}yz$ đã có đủ $3$ biến;
- $\bar{y}z = (x + \bar{x})\bar{y}z = x\bar{y}z + \bar{x}\bar{y}z$;
- $y\bar{z} = (x + \bar{x})y\bar{z} = xy\bar{z} + \bar{x}y\bar{z}$.

Thay vào biểu thức của $f$:
$$f(x, y, z) = \bar{x}\bar{y}z + \bar{x}y\bar{z} + \bar{x}yz + x\bar{y}z + xy\bar{z}.$$

**b) Lập biểu đồ Karnaugh và rút gọn biểu thức:**

Hàm $f$ nhận giá trị $1$ tại $5$ tổ hợp $(x, y, z)$: $(0,0,1), (0,1,0), (0,1,1), (1,0,1), (1,1,0)$. Lập biểu đồ Karnaugh với hàng $x \in \{0, 1\}$ và cột theo mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | $0$ | **$1$** | **$1$** | **$1$** |
| **$1$ ($x$)** | $0$ | **$1$** | $0$ | **$1$** |

Khoanh các tế bào lớn nhất phủ các ô $1$ (không có ô $4$ nào chứa toàn $1$):
1. Ô $(1, 01)$ chỉ ghép được với $(0, 01)$ $\implies$ nhóm cốt yếu $1$: $\{(0,01), (1,01)\}$, khử $x$, thu được $\bar{y}z$.
2. Ô $(1, 10)$ chỉ ghép được với $(0, 10)$ $\implies$ nhóm cốt yếu $2$: $\{(0,10), (1,10)\}$, khử $x$, thu được $y\bar{z}$.
3. Ô $(0, 11)$ còn lại ghép thành cặp $2$ ô theo đúng $2$ cách tương đương:
   - *Cách 1:* Ghép với $(0, 01)$ $\implies$ nhóm $\{(0,01), (0,11)\}$, khử $y$, thu được $\bar{x}z$.
   - *Cách 2:* Ghép với $(0, 10)$ $\implies$ nhóm $\{(0,11), (0,10)\}$, khử $z$, thu được $\bar{x}y$.

Vậy biểu thức rút gọn tối tiểu của $f(x, y, z)$ có **$2$ dạng tương đương**:
$$f(x, y, z) = \bar{y}z + y\bar{z} + \bar{x}z \qquad \text{hoặc} \qquad f(x, y, z) = \bar{y}z + y\bar{z} + \bar{x}y.$$
*(Kết quả rút gọn đã khử bỏ hoàn toàn cổng `AND` $3$ đầu vào $\bar{x}yz$ ban đầu, giảm xuống còn toàn bộ cổng `AND` $2$ đầu vào).*

**c) Vẽ mạch logic thực hiện $f(x, y, z)$ theo kết quả câu b:**

Chọn dạng rút gọn $f(x, y, z) = \bar{x}z + \bar{y}z + y\bar{z}$. Mạch sử dụng $3$ cổng `NOT` ($\bar{x}, \bar{y}, \bar{z}$), $3$ cổng `AND` $2$ đầu vào ($\bar{x}z$, $\bar{y}z$, $y\bar{z}$) và $1$ cổng `OR` $3$ đầu vào:

```text
x ----[NOT]---------[AND_1]--+
                      ^      |
y --+-[NOT]---[AND_2]-+------+--> [OR] ---> f(x,y,z)
    |           ^     |      |     ^
    |           |     |      |     |
    +-----------+-----+------+--[AND_3]
                |     |            ^
z --+-----------+-----+            |
    |                 |            |
    +---[NOT]---------+------------+
      (AND_1 nhận x', z; AND_2 nhận y', z; AND_3 nhận y, z')
```

Cụ thể kết nối từng cổng:
- `NOT_1`$(x) = \bar{x}$; `NOT_2`$(y) = \bar{y}$; `NOT_3`$(z) = \bar{z}$.
- `AND_1` nhận $(\bar{x}, z) \to \bar{x}z$.
- `AND_2` nhận $(\bar{y}, z) \to \bar{y}z$.
- `AND_3` nhận $(y, \bar{z}) \to y\bar{z}$.
- `OR` nhận đầu ra của `AND_1`, `AND_2`, `AND_3` $\to \bar{x}z + \bar{y}z + y\bar{z} = f(x, y, z)$.

---

### Bài 5 (1đ)

#### 1. Đề bài
Vành $\mathbb{Z}_5 \times \mathbb{Z}_3$ với hai phép toán được định nghĩa như sau:
- $(u_1, u_2) + (v_1, v_2) = \big((u_1 + v_1) \bmod 5,\; (u_2 + v_2) \bmod 3\big)$
- $(u_1, u_2)(v_1, v_2) = \big((u_1 v_1) \bmod 5,\; (u_2 v_2) \bmod 3\big)$

Vành này có đẳng cấu với vành $\mathbb{Z}_{15}$ không?

#### 2. Kiến thức sử dụng
- **Định nghĩa đẳng cấu vành (Bài giảng `B12`):** Ánh xạ $\psi: R \to S$ là đẳng cấu vành nếu $\psi$ là song ánh và bảo toàn phép cộng, phép nhân và phần tử đơn vị.
- **Định lý Trung Hoa về phần dư (Bài giảng `B14`):** Do $\gcd(5, 3) = 1$, ta có $\mathbb{Z}_{15} \cong \mathbb{Z}_5 \times \mathbb{Z}_3$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra đẳng cấu giữa $\mathbb{Z}_5 \times \mathbb{Z}_3$ và $\mathbb{Z}_{15}$.
- **Hướng tư duy:** Xây dựng tường minh ánh xạ $\psi: \mathbb{Z}_{15} \to \mathbb{Z}_5 \times \mathbb{Z}_3$ theo quy tắc $\psi([x]_{15}) = ([x]_5, [x]_3)$, rồi chứng minh trọn vẹn từng bước: xác định tốt, đồng cấu vành (cộng, nhân, đơn vị), đơn ánh qua $\ker(\psi) = \{[0]_{15}\}$ và toàn ánh nhờ đếm lực lượng $15 = 5 \times 3$.
- **Lỗi dễ mất điểm:** Quên kiểm tra tính xác định tốt của ánh xạ $\psi$ trên lớp đồng dư; thiếu kiểm tra bảo toàn đơn vị $\psi([1]_{15}) = ([1]_5, [1]_3)$; hoặc bỏ chứng minh chỉ ghi tên định lý.

#### 4. Lời giải chuẩn tự luận

**Trả lời:** **Có.** Vành $\mathbb{Z}_5 \times \mathbb{Z}_3$ **đẳng cấu** với vành $\mathbb{Z}_{15}$.

*Chứng minh:*

Ký hiệu $[x]_n$ là lớp đồng dư của số nguyên $x$ trong vành $\mathbb{Z}_n$.
Xét ánh xạ $\psi: \mathbb{Z}_{15} \to \mathbb{Z}_5 \times \mathbb{Z}_3$ được định nghĩa bởi:
$$\psi([x]_{15}) = \big([x]_5,\; [x]_3\big), \quad \forall [x]_{15} \in \mathbb{Z}_{15}.$$

Ta kiểm tra đầy đủ các điều kiện của một đẳng cấu vành:

1. **Tính xác định tốt:**
   Giả sử $[x]_{15} = [y]_{15}$ trong $\mathbb{Z}_{15}$, nghĩa là $15 \mid (x - y)$.
   Vì $5 \mid 15$ và $3 \mid 15$, ta suy ra $5 \mid (x - y)$ và $3 \mid (x - y)$, tức là $[x]_5 = [y]_5$ trong $\mathbb{Z}_5$ và $[x]_3 = [y]_3$ trong $\mathbb{Z}_3$.
   Do đó $\psi([x]_{15}) = ([x]_5, [x]_3) = ([y]_5, [y]_3) = \psi([y]_{15})$. Ánh xạ $\psi$ xác định tốt.

2. **Tính đồng cấu vành:** Với mọi $[x]_{15}, [y]_{15} \in \mathbb{Z}_{15}$:
   - *Bảo toàn phép cộng:*
     $$\psi\big([x]_{15} + [y]_{15}\big) = \psi\big([x + y]_{15}\big) = \big([x + y]_5,\; [x + y]_3\big)$$
     $$= \big([x]_5 + [y]_5,\; [x]_3 + [y]_3\big) = \big([x]_5, [x]_3\big) + \big([y]_5, [y]_3\big) = \psi([x]_{15}) + \psi([y]_{15}).$$
   - *Bảo toàn phép nhân:*
     $$\psi\big([x]_{15} \cdot [y]_{15}\big) = \psi\big([xy]_{15}\big) = \big([xy]_5,\; [xy]_3\big)$$
     $$= \big([x]_5 [y]_5,\; [x]_3 [y]_3\big) = \big([x]_5, [x]_3\big)\big([y]_5, [y]_3\big) = \psi([x]_{15}) \psi([y]_{15}).$$
   - *Bảo toàn phần tử đơn vị:*
     $$\psi([1]_{15}) = ([1]_5, [1]_3) = 1_{\mathbb{Z}_5 \times \mathbb{Z}_3}.$$
   Vậy $\psi$ là một đồng cấu vành.

3. **Tính đơn ánh:**
   Xét hạt nhân $\ker(\psi) = \big\{[x]_{15} \in \mathbb{Z}_{15} \mid \psi([x]_{15}) = ([0]_5, [0]_3)\big\}$.
   Ta có:
   $$[x]_{15} \in \ker(\psi) \iff \begin{cases} [x]_5 = [0]_5 \\ [x]_3 = [0]_3 \end{cases} \iff \begin{cases} 5 \mid x \\ 3 \mid x \end{cases}.$$
   Vì $\gcd(5, 3) = 1$, từ $5 \mid x$ và $3 \mid x$ suy ra $15 \mid x$, nghĩa là $[x]_{15} = [0]_{15}$.
   Vậy $\ker(\psi) = \{[0]_{15}\}$, suy ra $\psi$ là **đơn ánh**.

4. **Tính toàn ánh (và kết luận đẳng cấu):**
   Cả hai vành $\mathbb{Z}_{15}$ và $\mathbb{Z}_5 \times \mathbb{Z}_3$ đều hữu hạn và có cùng lực lượng:
   $$|\mathbb{Z}_{15}| = 15 = 5 \times 3 = |\mathbb{Z}_5 \times \mathbb{Z}_3|.$$
   Một đơn ánh giữa hai tập hợp hữu hạn cùng lực lượng tất yếu là một **song ánh**.
   Vậy $\psi$ là một đẳng cấu vành, nên $\mathbb{Z}_5 \times \mathbb{Z}_3 \cong \mathbb{Z}_{15}$.

---

## Đề 1 — Kỳ 20231 (`DSDC_CK_20231_K67.pdf`)

### Câu 1 (1đ)

#### 1. Đề bài
Cho phần tử $a$ thuộc nhóm $(G, +)$. Biết $-a$ có bậc là $4$, xác định bậc của $a + a$ và bậc của $a + a + a$.

#### 2. Kiến thức sử dụng
- **Bậc của phần tử và tính chất bậc của bội (Bài giảng `B7`, `B11`):** Trong nhóm cộng $(G, +)$ với phần tử trung hòa $0_G$ (ký hiệu $0$):
  - Bậc của $x \in G$, ký hiệu $\operatorname{ord}(x)$, là số nguyên dương $m$ nhỏ nhất sao cho $mx = 0$ (nếu không tồn tại thì $x$ có bậc vô hạn).
  - Bậc của phần tử đối: $\operatorname{ord}(-x) = \operatorname{ord}(x)$.
  - Công thức bậc của $kx$ khi $\operatorname{ord}(x) = n$:
    $$\operatorname{ord}(kx) = \frac{n}{\gcd(k, n)}.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm bậc của $2a$ và $3a$ khi biết bậc của $-a$ bằng $4$.
- **Hướng tư duy:** Không được nhảy cóc từ $\operatorname{ord}(-a) = 4$ ra ngay công thức nếu chưa giải thích $\operatorname{ord}(a) = 4$. Ta chứng minh ngắn gọn $\operatorname{ord}(a) = \operatorname{ord}(-a) = 4$ từ $n(-a) = -(na)$, sau đó tính trực tiếp từng bội $k(2a)$ và $k(3a)$ cho đến khi bằng $0_G$ (hoặc dùng công thức $\frac{n}{\gcd(k, n)}$ kèm kiểm chứng từng bước nhỏ nhất).
- **Lỗi dễ mất điểm:** Chỉ viết công thức $\operatorname{ord}(ka) = \frac{4}{\gcd(k, 4)}$ mà không chứng minh tại sao $\operatorname{ord}(a) = \operatorname{ord}(-a) = 4$; hoặc không kiểm tra tính *nhỏ nhất* của số nguyên dương $m$.

#### 4. Lời giải chuẩn tự luận

Ký hiệu phần tử trung hòa (đơn vị cộng) của nhóm $(G, +)$ là $0_G$. Với mọi số nguyên dương $n$, ta có $n(-a) = \underbrace{(-a) + \dots + (-a)}_{n \text{ lần}} = -(\underbrace{a + \dots + a}_{n \text{ lần}}) = -(na)$.

**Bước 1: Xác định bậc của $a$:**
Vì $-a$ có bậc là $4$, ta có $4(-a) = 0_G$ và $m(-a) \neq 0_G$ với mọi $m \in \{1, 2, 3\}$.
Suy ra:
- $4a = -\big(4(-a)\big) = -0_G = 0_G$.
- Với mọi $m \in \{1, 2, 3\}$, nếu $ma = 0_G$ thì $m(-a) = -(ma) = 0_G$ (vô lý), nên $ma \neq 0_G$.
Vậy $a$ có bậc $\operatorname{ord}(a) = 4$.

**Bước 2: Xác định bậc của $a + a = 2a$:**
Ta thử các bội nguyên dương lần lượt của $2a$:
- $1 \cdot (2a) = 2a \neq 0_G$ (vì $\operatorname{ord}(a) = 4 > 2$);
- $2 \cdot (2a) = 4a = 0_G$.
Vì $2$ là số nguyên dương nhỏ nhất làm cho $m(2a) = 0_G$, nên bậc của $a + a$ là **$2$**.

**Bước 3: Xác định bậc của $a + a + a = 3a$:**
Ta thử các bội nguyên dương lần lượt của $3a$:
- $1 \cdot (3a) = 3a \neq 0_G$ (vì $\operatorname{ord}(a) = 4$);
- $2 \cdot (3a) = 6a = 4a + 2a = 0_G + 2a = 2a \neq 0_G$;
- $3 \cdot (3a) = 9a = 2 \cdot (4a) + a = 0_G + a = a \neq 0_G$;
- $4 \cdot (3a) = 12a = 3 \cdot (4a) = 3 \cdot 0_G = 0_G$.
Vì $4$ là số nguyên dương nhỏ nhất làm cho $m(3a) = 0_G$, nên bậc của $a + a + a$ là **$4$**.

*(Kiểm chứng lại bằng công thức: $\operatorname{ord}(2a) = \dfrac{4}{\gcd(2, 4)} = \dfrac{4}{2} = 2$ và $\operatorname{ord}(3a) = \dfrac{4}{\gcd(3, 4)} = \dfrac{4}{1} = 4$).*

**Kết luận:** Bậc của $a + a$ là **$2$**, bậc của $a + a + a$ là **$4$**.

---

### Câu 2 (3đ)

#### 1. Đề bài
Cho vành $\mathbb{Z}_3 = \{0, 1, 2\}$ với phép cộng modulo $3$ và nhân modulo $3$. Trên vành $\mathbb{Z}_3[x]$ cho đa thức $p = 2x^2 + 1$.
a) Vành thương $\mathbb{Z}_3[x]/\langle p \rangle$ có bao nhiêu phần tử? Chỉ ra phần tử trung hòa và phần tử đơn vị của vành.
b) Tính tích $(2x + 2 + \langle p \rangle)(2x + \langle p \rangle)$.
c) $\mathbb{Z}_3[x]$ có phải là miền nguyên không, vì sao?
d) Xác định phần tử nghịch đảo của $2x + 1 + \langle p \rangle$ trên $\mathbb{Z}_3[x]/\langle p \rangle$ (nếu có).

#### 2. Kiến thức sử dụng
- **Vành thương đa thức $F[x]/\langle p \rangle$ (Bài giảng `B12`, `B13`, `B14`):** Với $F$ là trường (như $\mathbb{Z}_3$) và $p \in F[x]$ có bậc $n \ge 1$, mỗi lớp ghép trong $F[x]/\langle p \rangle$ đều có duy nhất một đại diện là đa thức dư bậc $< n$ (hoặc đa thức $0$).
- **Định nghĩa miền nguyên và tính chất vành đa thức (Bài giảng `B12`, `B13`):** Vành $R$ là miền nguyên nếu $R$ giao hoán, có đơn vị $1 \neq 0$ và không có ước của $0$ ($ab = 0 \implies a = 0$ hoặc $b = 0$). Nếu $D$ là miền nguyên thì vành đa thức $D[x]$ cũng là miền nguyên.
- **Phần tử khả nghịch trong $F[x]/\langle p \rangle$ (Bài giảng `B13`):** Lớp $f + \langle p \rangle$ khả nghịch trên $F[x]/\langle p \rangle$ khi và chỉ khi $\gcd(f, p) = 1$ trong $F[x]$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Làm việc với vành thương $\mathbb{Z}_3[x]/\langle 2x^2 + 1 \rangle$. Lưu ý quan trọng: trên $\mathbb{Z}_3$, $p(1) = 2(1)^2 + 1 = 3 \equiv 0 \pmod 3$, nên $p$ **khả quy** ($2x^2 + 1 = (2x + 1)(x + 1)$).
- **Hướng tư duy:**
  - Ý (a): dùng phép chia có dư cho $p$ bậc $2$ để đưa mọi phần tử về dạng $ax + b + \langle p \rangle$ ($a, b \in \mathbb{Z}_3$), chứng minh $3^2 = 9$ lớp đó phân biệt; chỉ rõ $0 + \langle p \rangle$ và $1 + \langle p \rangle$.
  - Ý (b): nhân trực tiếp hai đa thức rồi chia có dư cho $2x^2 + 1$ trên $\mathbb{Z}_3[x]$ để rút về dạng đại diện bậc $\le 1$.
  - Ý (c): chứng minh đầy đủ $\mathbb{Z}_3[x]$ là miền nguyên (giao hoán, có đơn vị $1 \neq 0$, và tích hai đa thức khác $0$ luôn khác $0$ do xét hệ số bậc cao nhất trong $\mathbb{Z}_3$).
  - Ý (d): phân tích $2x^2 + 1 = (2x + 1)(x + 1)$ trong $\mathbb{Z}_3[x]$ để thấy $2x + 1 + \langle p \rangle$ là một **ước của $0$** nên **không có nghịch đảo** (hoặc kiểm chứng thêm bằng cách đặt nghịch đảo $ax + b + \langle p \rangle$ và giải hệ phương trình trên $\mathbb{Z}_3$ thấy vô nghiệm).
- **Lỗi dễ mất điểm:** Nhầm phép toán hệ số (quên lấy modulo $3$, ví dụ $4 = 1$, $-1 = 2$); không chứng minh $9$ lớp ở ý (a) phân biệt; ở ý (c) chỉ nói "vì $\mathbb{Z}_3$ là trường" mà không giải thích ngắn gọn tính chất không có ước của $0$ trên đa thức; ở ý (d) giải nhầm hệ phương trình trên $\mathbb{R}$ thay vì trên $\mathbb{Z}_3$.

#### 4. Lời giải chuẩn tự luận

**a) Số phần tử, phần tử trung hòa và phần tử đơn vị của $\mathbb{Z}_3[x]/\langle p \rangle$:**

Xét một lớp ghép bất kỳ $f(x) + \langle p \rangle \in \mathbb{Z}_3[x]/\langle p \rangle$.
Vì $\mathbb{Z}_3$ là một trường (do $3$ là số nguyên tố) và $p(x) = 2x^2 + 1$ có bậc $\deg(p) = 2$, theo định lý phép chia có dư trên $\mathbb{Z}_3[x]$, tồn tại duy nhất $q(x), r(x) \in \mathbb{Z}_3[x]$ sao cho:
$$f(x) = q(x)p(x) + r(x), \quad \text{với } r(x) = 0 \text{ hoặc } \deg(r) < 2.$$
Khi đó $f(x) - r(x) = q(x)p(x) \in \langle p \rangle$, suy ra $f(x) + \langle p \rangle = r(x) + \langle p \rangle$.
Mỗi đa thức $r(x) \in \mathbb{Z}_3[x]$ có $r = 0$ hoặc $\deg(r) \le 1$ viết được duy nhất dưới dạng $r(x) = ax + b$ với $a, b \in \mathbb{Z}_3 = \{0, 1, 2\}$. Có $3 \times 3 = 9$ cặp $(a, b)$ như vậy.

Ta chứng minh $9$ lớp $(ax + b) + \langle p \rangle$ đôi một phân biệt:
Giả sử $(a_1 x + b_1) + \langle p \rangle = (a_2 x + b_2) + \langle p \rangle$. Khi đó $(a_1 - a_2)x + (b_1 - b_2) \in \langle p \rangle$, nên tồn tại $h(x) \in \mathbb{Z}_3[x]$ sao cho $(a_1 - a_2)x + (b_1 - b_2) = h(x)p(x)$. Nếu $h(x) \neq 0$ thì vế phải có bậc $\deg(h) + \deg(p) \ge 2$, trong khi vế trái bằng $0$ hoặc có bậc $\le 1$ (mâu thuẫn). Vậy $h(x) = 0$, suy ra $a_1 = a_2$ và $b_1 = b_2$.

- **Số phần tử:** Vành thương $\mathbb{Z}_3[x]/\langle p \rangle$ có đúng **$9$ phần tử**.
- **Phần tử trung hòa (phần tử không của phép cộng):** **$0 + \langle p \rangle$** (vì $(f + \langle p \rangle) + (0 + \langle p \rangle) = (f + 0) + \langle p \rangle = f + \langle p \rangle$).
- **Phần tử đơn vị (của phép nhân):** **$1 + \langle p \rangle$** (vì $(f + \langle p \rangle)(1 + \langle p \rangle) = (f \cdot 1) + \langle p \rangle = f + \langle p \rangle$, và $1 + \langle p \rangle \neq 0 + \langle p \rangle$).

**b) Tính tích $(2x + 2 + \langle p \rangle)(2x + \langle p \rangle)$:**

Thực hiện phép nhân trong vành thương $\mathbb{Z}_3[x]/\langle p \rangle$ với các hệ số tính modulo $3$:
$$(2x + 2 + \langle p \rangle)(2x + \langle p \rangle) = (2x + 2)(2x) + \langle p \rangle = (4x^2 + 4x) + \langle p \rangle = (x^2 + x) + \langle p \rangle.$$
Thực hiện phép chia có dư đa thức $x^2 + x$ cho $p(x) = 2x^2 + 1$ trên $\mathbb{Z}_3[x]$:
Vì $2^{-1} = 2$ trong $\mathbb{Z}_3$, ta có:
$$x^2 + x = 2(2x^2 + 1) + (x^2 + x - 4x^2 - 2) = 2(2x^2 + 1) + (-3x^2 + x - 2) = 2(2x^2 + 1) + (x + 1).$$
*(Kiểm tra lại: $2(2x^2 + 1) + (x + 1) = 4x^2 + x + 3 \equiv x^2 + x \pmod 3$)*.
Do $2(2x^2 + 1) \in \langle p \rangle$, ta thu được:
$$(2x + 2 + \langle p \rangle)(2x + \langle p \rangle) = (x + 1) + \langle p \rangle.$$

**c) $\mathbb{Z}_3[x]$ có phải là miền nguyên không, vì sao?**

**Trả lời:** **Có**, $\mathbb{Z}_3[x]$ là một miền nguyên.

*Chứng minh:*
1. Trước hết $\mathbb{Z}_3$ là một trường (vì $3$ là số nguyên tố) nên $\mathbb{Z}_3$ là miền nguyên: $\mathbb{Z}_3$ giao hoán, có đơn vị $1 \neq 0$ và không có ước của $0$ (với mọi $a, b \in \mathbb{Z}_3$, $ab = 0 \implies a = 0$ hoặc $b = 0$).
2. Do đó vành đa thức $\mathbb{Z}_3[x]$ kế thừa tính chất là vành giao hoán (tích hai đa thức giao hoán theo hệ số trong $\mathbb{Z}_3$) và có đơn vị là đa thức hằng $1 \neq 0$.
3. Kiểm tra không có ước của $0$: Giả sử $f(x), g(x) \in \mathbb{Z}_3[x]$ là hai đa thức khác $0$, lần lượt có bậc $m \ge 0$ và $n \ge 0$:
   $$f(x) = a_m x^m + \dots + a_0 \quad (a_m \neq 0), \qquad g(x) = b_n x^n + \dots + b_0 \quad (b_n \neq 0).$$
   Khi đó hệ số của $x^{m+n}$ trong tích $f(x)g(x)$ là $a_m b_n$. Vì $a_m, b_n \in \mathbb{Z}_3 \setminus \{0\}$ và $\mathbb{Z}_3$ không có ước của $0$ nên $a_m b_n \neq 0$, suy ra $f(x)g(x) \neq 0$.
   Vậy $\mathbb{Z}_3[x]$ không có ước của $0$, do đó $\mathbb{Z}_3[x]$ là một miền nguyên.

**d) Xác định phần tử nghịch đảo của $2x + 1 + \langle p \rangle$ trên $\mathbb{Z}_3[x]/\langle p \rangle$:**

Xét tích của $(2x + 1)$ và $(x + 1)$ trên $\mathbb{Z}_3[x]$:
$$(2x + 1)(x + 1) = 2x^2 + 3x + 1 = 2x^2 + 1 = p(x) \in \langle p \rangle.$$
Suy ra trong vành thương $\mathbb{Z}_3[x]/\langle p \rangle$:
$$(2x + 1 + \langle p \rangle)(x + 1 + \langle p \rangle) = p(x) + \langle p \rangle = 0 + \langle p \rangle.$$
Trong khi đó, cả $2x + 1 + \langle p \rangle$ và $x + 1 + \langle p \rangle$ đều khác $0 + \langle p \rangle$ (theo câu a, hai đa thức $2x + 1$ và $x + 1$ đều có bậc $1 < 2$).
Như vậy, $2x + 1 + \langle p \rangle$ là một **ước của $0$** khác $0$ trong $\mathbb{Z}_3[x]/\langle p \rangle$.

*Kiểm chứng phản chứng:* Nếu giả sử tồn tại $g + \langle p \rangle$ sao cho $(2x + 1 + \langle p \rangle)(g + \langle p \rangle) = 1 + \langle p \rangle$, thì nhân hai vế với $x + 1 + \langle p \rangle$ ta được:
$$x + 1 + \langle p \rangle = (x + 1 + \langle p \rangle)(1 + \langle p \rangle) = \big[(x + 1 + \langle p \rangle)(2x + 1 + \langle p \rangle)\big](g + \langle p \rangle) = (0 + \langle p \rangle)(g + \langle p \rangle) = 0 + \langle p \rangle,$$
mâu thuẫn vì $x + 1 + \langle p \rangle \neq 0 + \langle p \rangle$.

**Kết luận:** Phần tử $2x + 1 + \langle p \rangle$ **không có phần tử nghịch đảo** trên $\mathbb{Z}_3[x]/\langle p \rangle$.

---

### Câu 3 (3đ)

#### 1. Đề bài
Cho tập được sắp $X = \{a, b, c, d, e, f, g\}$ với quan hệ thứ tự $\le$.
Biết rằng $a \prec b, c$; $b \prec e$; $c \prec e$; $d \prec g$; $e \prec g$; $f \prec a, d$.
a) Vẽ biểu đồ Hasse của $X$.
b) Cho tập $A = \{b, c, d\}$. Xác định các phần tử cực đại, cực tiểu của $A$ và $\min(A)$, $\max(A)$, $\inf(A)$, $\sup(A)$.
c) $X$ có là dàn không?
d) Hãy vẽ thêm các cạnh cần thiết vào biểu đồ để thu được biểu đồ Hasse của $1$ tập được sắp toàn phần. Nếu không thực hiện được thì hãy giải thích tại sao.

#### 2. Kiến thức sử dụng
- **Biểu đồ Hasse và quan hệ phủ (Bài giảng `B16`):** Ký hiệu $x \prec y$ nghĩa là $y$ phủ $x$ (vẽ một cạnh hướng từ $x$ lên $y$, không vẽ các cạnh bắc cầu).
- **Các phần tử đặc biệt của tập con $A \subseteq X$ (Bài giảng `B16`):**
  - *Cực đại / cực tiểu của $A$:* xét quan hệ thứ tự cảm sinh trên nội bộ $A$.
  - *$\max(A)$ / $\min(A)$:* phải thuộc $A$ và so sánh được với mọi phần tử của $A$.
  - *$\sup(A)$ / $\inf(A)$:* chặn trên nhỏ nhất / chặn dưới lớn nhất của $A$ xét trên toàn tập $X$ (có thể không thuộc $A$).
- **Dàn (Bài giảng `B17`):** Mọi cặp phần tử của $X$ đều có $\inf$ và $\sup$ trong $X$.
- **Biểu đồ Hasse của tập sắp toàn phần (xích — Bài giảng `B16`):** Tập sắp toàn phần $n$ phần tử là một xích $x_1 \prec x_2 \prec \dots \prec x_n$, nên biểu đồ Hasse của nó là một đường thẳng có đúng $n - 1$ cạnh.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán tổng hợp về tập sắp thứ tự hữu hạn $7$ phần tử từ danh sách quan hệ phủ.
- **Hướng tư duy:**
  - Ý (a): xếp các đỉnh theo tầng chiều cao từ dưới lên: $f$ ở đáy, kế tiếp $a, d$, rồi $b, c$, rồi $e$, đỉnh trên cùng là $g$.
  - Ý (b): vì $b, c, d$ đôi một không so sánh được với nhau (chú ý $b \not\le d$, $c \not\le d$, $b \not\le c$), nên cả $3$ phần tử đều vừa là cực đại vừa là cực tiểu của $A$; không có $\min(A)$ và $\max(A)$; kiểm tra tập chặn dưới chung ($f$) và tập chặn trên chung ($g$) để tìm $\inf(A)$ và $\sup(A)$.
  - Ý (c): liệt kê hết mọi cặp không so sánh được ($\{b, c\}$, $\{d, a\}$, $\{d, b\}$, $\{d, c\}$, $\{d, e\}$) và chỉ rõ $\inf, \sup$ cho từng cặp để khẳng định $X$ là dàn.
  - Ý (d): **bẫy kinh điển!** Đề hỏi *"vẽ thêm các cạnh cần thiết"* — không thể làm được vì: (1) một xích $7$ đỉnh chỉ có đúng $6$ cạnh trong khi biểu đồ hiện tại đã có $8$ cạnh (không thể "vẽ thêm" mà ra $6$ cạnh); (2) mặt khác, muốn thành tập sắp toàn phần thì $b$ và $c$ (cùng $d$ và $a, b, c, e$) phải so sánh được, chẳng hạn nếu thêm quan hệ $b < c$ thì cạnh $a \prec c$ trở thành quan hệ bắc cầu qua $b$ ($a < b < c$) và $b \prec e$ trở thành bắc cầu qua $c$ ($b < c < e$), vi phạm quy tắc biểu đồ Hasse không được chứa cạnh bắc cầu!
- **Lỗi dễ mất điểm:** Quên kiểm tra hết các cặp không so sánh được ở ý (c); hoặc ở ý (d) cố gắng vẽ thêm cạnh nối $b-c, c-d$ mà không nhận ra biểu đồ đó không còn là biểu đồ Hasse (chứa cạnh bắc cầu dư thừa).

#### 4. Lời giải chuẩn tự luận

**a) Vẽ biểu đồ Hasse của $X$:**

Từ các quan hệ phủ đã cho:
- $f \prec a$ và $f \prec d$;
- $a \prec b$ và $a \prec c$;
- $b \prec e$ và $c \prec e$;
- $e \prec g$ và $d \prec g$.

Biểu đồ Hasse của $(X, \le)$ gồm $5$ tầng từ dưới lên như sau:

```text
          g
         / \
        e   \
       / \   \
      b   c   d
       \ /   /
        a   /
         \ /
          f
```

**b) Xác định các phần tử đặc biệt của $A = \{b, c, d\}$:**

Từ biểu đồ Hasse, quan hệ giữa các phần tử trong $A = \{b, c, d\}$: không có đường đi đơn điệu đi lên hoặc đi xuống nào nối bất kỳ hai phần tử nào trong $\{b, c, d\}$. Do đó $b, c, d$ **đôi một không so sánh được với nhau**.

- **Phần tử cực đại của $A$:** $b, c, d$ (vì không có phần tử nào trong $A$ lớn hơn hẳn bất kỳ phần tử nào trong chúng).
- **Phần tử cực tiểu của $A$:** $b, c, d$ (vì không có phần tử nào trong $A$ nhỏ hơn hẳn bất kỳ phần tử nào trong chúng).
- **Phần tử nhỏ nhất $\min(A)$:** Không tồn tại (vì $A$ có nhiều hơn $1$ phần tử cực tiểu, hoặc vì không có phần tử nào của $A$ nhỏ hơn hoặc bằng cả $b, c, d$).
- **Phần tử lớn nhất $\max(A)$:** Không tồn tại (vì $A$ có nhiều hơn $1$ phần tử cực đại).
- **Chặn dưới lớn nhất $\inf(A)$:**
  Tập các chặn dưới của $A$ trong $X$ là $\{x \in X \mid x \le b,\ x \le c,\ x \le d\} = \{f\}$.
  Do đó $\inf(A) = f$.
- **Chặn trên nhỏ nhất $\sup(A)$:**
  Tập các chặn trên của $A$ trong $X$ là $\{x \in X \mid b \le x,\ c \le x,\ d \le x\} = \{g\}$.
  Do đó $\sup(A) = g$.

**c) $X$ có là dàn không?**

**Trả lời:** **Có**, $(X, \le)$ là một dàn.

*Chứng minh:* Nếu $x, y \in X$ so sánh được (chẳng hạn $x \le y$), thì $\inf\{x, y\} = x \in X$ và $\sup\{x, y\} = y \in X$.
Ta kiểm tra tất cả các cặp phần tử không so sánh được trong $X$:
1. Cặp $\{b, c\}$: tập chặn dưới là $\{a, f\}$ có phần tử lớn nhất là $a \implies \inf\{b, c\} = a$; tập chặn trên là $\{e, g\}$ có phần tử nhỏ nhất là $e \implies \sup\{b, c\} = e$.
2. Cặp $\{d, a\}$: tập chặn dưới là $\{f\} \implies \inf\{d, a\} = f$; tập chặn trên là $\{g\} \implies \sup\{d, a\} = g$.
3. Cặp $\{d, b\}$: tập chặn dưới là $\{f\} \implies \inf\{d, b\} = f$; tập chặn trên là $\{g\} \implies \sup\{d, b\} = g$.
4. Cặp $\{d, c\}$: tập chặn dưới là $\{f\} \implies \inf\{d, c\} = f$; tập chặn trên là $\{g\} \implies \sup\{d, c\} = g$.
5. Cặp $\{d, e\}$: tập chặn dưới là $\{f\} \implies \inf\{d, e\} = f$; tập chặn trên là $\{g\} \implies \sup\{d, e\} = g$.

Vì mọi cặp phần tử của $X$ đều tồn tại $\inf$ và $\sup$ trong $X$, nên $(X, \le)$ là một **dàn**.

**d) Có thể vẽ thêm các cạnh cần thiết để thu được biểu đồ Hasse của một tập sắp toàn phần không?**

**Trả lời:** **Không thực hiện được.**

*Giải thích:*
1. **Lý do về số cạnh của biểu đồ Hasse:** Một tập sắp thứ tự toàn phần (một xích) có $|X| = 7$ phần tử có thứ tự duy nhất $x_1 \prec x_2 \prec x_3 \prec x_4 \prec x_5 \prec x_6 \prec x_7$, nên biểu đồ Hasse của nó có đúng $7 - 1 = 6$ cạnh (chỉ nối các cặp phần tử liên tiếp). Trong khi đó, biểu đồ Hasse hiện tại của $X$ đã có $8$ cạnh ($f-a, f-d, a-b, a-c, b-e, c-e, e-g, d-g$). Vì $8 > 6$, ta không thể chỉ *vẽ thêm cạnh* (mà không xóa cạnh cũ) để biến một đồ thị $8$ cạnh thành biểu đồ Hasse $6$ cạnh.
2. **Lý do về quy tắc quan hệ phủ:** Theo định nghĩa biểu đồ Hasse, giữa $x$ và $y$ chỉ được vẽ cạnh khi $y$ *phủ* $x$ (không tồn tại $z$ sao cho $x < z < y$). Nếu ta mở rộng thứ tự $\le$ thành một thứ tự toàn phần bất kỳ trên $X$, thì hai phần tử $b$ và $c$ phải so sánh được với nhau:
   - Nếu $b < c$: khi đó $a < b < c$, nên cạnh $a - c$ đã vẽ sẵn trở thành cạnh bắc cầu dư thừa (không còn là quan hệ phủ), và $b < c < e$ làm cạnh $b - e$ trở thành cạnh bắc cầu dư thừa.
   - Nếu $c < b$: tương tự $a < c < b$ và $c < b < e$ làm các cạnh $a - b$ và $c - e$ trở thành cạnh bắc cầu dư thừa.
   Do đó, bất kỳ đồ thị nào thu được bằng cách chỉ vẽ thêm cạnh vào biểu đồ ban đầu đều vi phạm quy tắc biểu đồ Hasse (bắt buộc phải *xóa* các cạnh cũ mới thu được biểu đồ Hasse của thứ tự toàn phần).

---

### Câu 4 (3đ)

#### 1. Đề bài
Cho bảng giá trị của hàm Boolean $f(x, y, z)$:

| $x$ | $y$ | $z$ | $f(x, y, z)$ |
| :---: | :---: | :---: | :---: |
| $0$ | $0$ | $0$ | $0$ |
| $0$ | $0$ | $1$ | $0$ |
| $0$ | $1$ | $0$ | $0$ |
| $0$ | $1$ | $1$ | $0$ |
| $1$ | $0$ | $0$ | $1$ |
| $1$ | $0$ | $1$ | $1$ |
| $1$ | $1$ | $0$ | $0$ |
| $1$ | $1$ | $1$ | $1$ |

a) Viết biểu thức của $f(x, y, z)$ dưới dạng chuẩn $1$.
b) Lập biểu đồ Karnaugh của $f(x, y, z)$.
c) Vẽ mạch logic thực hiện $f(x, y, z)$ sao cho số cổng logic cần sử dụng là ít nhất.

#### 2. Kiến thức sử dụng
- **Dạng chuẩn 1 (Bài giảng `B19`):** Tổng các tích cực tiểu tương ứng với các hàng có $f(x, y, z) = 1$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Hàng $x \in \{0, 1\}$, cột theo mã Gray $yz \in \{00, 01, 11, 10\}$.
- **Tối thiểu hóa số cổng logic (Bài giảng `B19`):** Sau khi rút gọn tổng các tích (SOP) bằng Karnaugh, áp dụng tiếp luật phân phối $xy + xz = x(y + z)$ để gộp nhân tử chung, giảm tổng số cổng `NOT`, `AND`, `OR`.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Rút gọn hàm Boole và tối ưu **số lượng cổng logic ít nhất** (câu c).
- **Hướng tư duy:**
  - Ý (a): đọc $3$ dòng có $f = 1$ là $(1,0,0), (1,0,1), (1,1,1)$ để viết dạng chuẩn $1$.
  - Ý (b): điền Karnaugh và gom $2$ cặp $\{m_4, m_5\} = x\bar{y}$ và $\{m_5, m_7\} = xz \implies f = x\bar{y} + xz$.
  - Ý (c): chú ý yêu cầu *"số cổng logic cần sử dụng là ít nhất"*! Nếu vẽ trực tiếp $x\bar{y} + xz$ thì cần $4$ cổng ($1$ `NOT`, $2$ `AND`, $1$ `OR`). Nếu đặt nhân tử chung $f(x, y, z) = x(\bar{y} + z)$ thì chỉ cần đúng **$3$ cổng** ($1$ `NOT`, $1$ `OR`, $1$ `AND`) — đây là điểm phân biệt học sinh làm đạt điểm tối đa ở câu c.
- **Lỗi dễ mất điểm:** Dừng ở mạch $4$ cổng $x\bar{y} + xz$ mà không đặt nhân tử chung để giảm xuống $3$ cổng; hoặc xếp nhầm vị trí $m_7(111)$ và $m_6(110)$ trong biểu đồ Karnaugh.

#### 4. Lời giải chuẩn tự luận

**a) Viết biểu thức của $f(x, y, z)$ dưới dạng chuẩn $1$:**

Quan sát bảng giá trị, $f(x, y, z) = 1$ tại đúng $3$ bộ $(x, y, z)$:
- $(1, 0, 0) \to x\bar{y}\bar{z}$ ($m_4$)
- $(1, 0, 1) \to x\bar{y}z$ ($m_5$)
- $(1, 1, 1) \to xyz$ ($m_7$)

Vậy biểu thức của $f(x, y, z)$ dưới dạng chuẩn $1$ là:
$$f(x, y, z) = x\bar{y}\bar{z} + x\bar{y}z + xyz.$$

**b) Lập biểu đồ Karnaugh của $f(x, y, z)$:**

Biểu đồ Karnaugh $3$ biến với hàng $x \in \{0, 1\}$ và cột theo mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | $0$ | $0$ | $0$ | $0$ |
| **$1$ ($x$)** | **$1$** | **$1$** | **$1$** | $0$ |

Từ biểu đồ Karnaugh, gom $3$ ô $1$ ở hàng $x = 1$ thành $2$ nhóm $2$ ô phủ hết các ô $1$:
- Nhóm 1: $\{(1, 00), (1, 01)\}$, giữ nguyên $x = 1, y = 0$, khử $z \implies x\bar{y}$.
- Nhóm 2: $\{(1, 01), (1, 11)\}$, giữ nguyên $x = 1, z = 1$, khử $y \implies xz$.

Biểu thức rút gọn dạng tổng các tích là:
$$f(x, y, z) = x\bar{y} + xz.$$

**c) Vẽ mạch logic thực hiện $f(x, y, z)$ sao cho số cổng logic cần sử dụng là ít nhất:**

Áp dụng tính chất phân phối của đại số Boole lên biểu thức rút gọn ở câu (b):
$$f(x, y, z) = x\bar{y} + xz = x(\bar{y} + z).$$
*(Kiểm tra xem có thể ít hơn $3$ cổng `NOT`/`AND`/`OR` không: vì $f$ phụ thuộc thực sự vào cả $3$ biến $x, y, z$ và âm theo $y$, nên nếu dùng các cổng cơ bản `NOT`, `AND`, `OR` thì bắt buộc phải có ít nhất $1$ cổng `NOT` cho $y$, và ít nhất $2$ cổng $2$-ngôi khác loại để kết hợp $3$ biến $x, \bar{y}, z$, tức tối thiểu $3$ cổng).*

Với biểu thức $f(x, y, z) = x(\bar{y} + z)$, mạch chỉ sử dụng đúng **$3$ cổng logic** ($1$ `NOT`, $1$ `OR`, $1$ `AND`):
1. Cổng `NOT`: nhận $y \to$ đầu ra $\bar{y}$.
2. Cổng `OR`: nhận $\bar{y}$ và $z \to$ đầu ra $\bar{y} + z$.
3. Cổng `AND`: nhận $x$ và $(\bar{y} + z) \to$ đầu ra $x(\bar{y} + z) = f(x, y, z)$.

```text
x ----------------------------+
                              |
y ----[NOT]----+              +---[AND] ---> f(x,y,z)
               +---[OR]-------+
z -------------+
```

---

## Đề 1 — Kỳ 20221 (`DSDC_CK_20221_K66.pdf`)

### Câu 1 (3đ)

#### 1. Đề bài
a) Tìm phần tử nghịch đảo của $35$ trên $\mathbb{Z}_{48}$. Trình bày rõ các bước thực hiện.
b) Giải hệ phương trình:
$$\begin{cases}
x \equiv 5 \pmod{19} \\
x \equiv 36 \pmod{43}
\end{cases}$$

#### 2. Kiến thức sử dụng
- **Phần tử khả nghịch trong $\mathbb{Z}_n$ và thuật toán Euclid mở rộng (Bài giảng `B13`, `B14`):**
  - Lớp $\bar{a} \in \mathbb{Z}_n$ khả nghịch khi và chỉ khi $\gcd(a, n) = 1$.
  - Sử dụng thuật toán chia Euclid để tìm $\gcd(a, n) = 1$, rồi thế ngược từ dưới lên (thuật toán Euclid mở rộng) tìm hai số nguyên $u, v$ thỏa mãn đẳng thức Bézout $ua + vn = 1$. Khi đó $ua \equiv 1 \pmod n$, nên phần tử nghịch đảo của $\bar{a}$ là $\bar{u} \in \mathbb{Z}_n$ (đưa $u$ về đại diện chính tắc trong $\{0, 1, \dots, n - 1\}$).
- **Định lý Trung Hoa về phần dư (Bài giảng `B14`):** Hệ $x \equiv a_1 \pmod{m_1}$, $x \equiv a_2 \pmod{m_2}$ với $\gcd(m_1, m_2) = 1$ có nghiệm duy nhất modulo $M = m_1 m_2$ cho bởi $x \equiv a_1 M_1 y_1 + a_2 M_2 y_2 \pmod M$ (hoặc giải trực tiếp bằng phép thế $x = a_2 + 43t$ thay vào phương trình còn lại).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Số học modulo cơ bản (nghịch đảo trên $\mathbb{Z}_n$ và hệ đồng dư $2$ ẩn).
- **Hướng tư duy:**
  - Ý (a): Đề yêu cầu *"Trình bày rõ các bước thực hiện"*, nên bắt buộc trình bày tường minh chuỗi phép chia có dư của thuật toán Euclid $(48, 35) \to (35, 13) \to (13, 9) \to (9, 4) \to (4, 1)$ và bước thế ngược tìm $1 = 11 \cdot 35 - 8 \cdot 48$.
  - Ý (b): Kiểm tra $\gcd(19, 43) = 1$, thực hiện Euclid mở rộng tìm $43^{-1} \bmod 19$ và $19^{-1} \bmod 43$ (hoặc dùng phép thế $x = 36 + 43t$ rồi giải phương trình đồng dư bậc nhất theo modulo $19$), sau đó thử lại nghiệm $x \equiv 423 \pmod{817}$.
- **Lỗi dễ mất điểm:** Chỉ ghi đáp số $11$ ở ý (a) mà không trình bày thuật toán Euclid mở rộng; ở ý (b) quên kiểm tra $\gcd(19, 43) = 1$ hoặc viết thiếu dạng nghiệm tổng quát modulo $817$ ($x = 423 + 817k,\ k \in \mathbb{Z}$).

#### 4. Lời giải chuẩn tự luận

**a) Tìm phần tử nghịch đảo của $35$ trên $\mathbb{Z}_{48}$:**

**Bước 1: Áp dụng thuật toán Euclid để kiểm tra điều kiện tồn tại nghịch đảo $\gcd(35, 48) = 1$:**
$$\begin{aligned}
48 &= 1 \cdot 35 + 13 \\
35 &= 2 \cdot 13 + 9 \\
13 &= 1 \cdot 9 + 4 \\
9 &= 2 \cdot 4 + 1 \\
4 &= 4 \cdot 1 + 0.
\end{aligned}$$
Vì số dư khác $0$ cuối cùng là $1$ nên $\gcd(35, 48) = 1$, suy ra $\overline{35}$ có phần tử nghịch đảo duy nhất trong $\mathbb{Z}_{48}$.

**Bước 2: Thế ngược (thuật toán Euclid mở rộng) để biểu diễn $1 = 35u + 48v$:**
$$\begin{aligned}
1 &= 9 - 2 \cdot 4 \\
  &= 9 - 2 \cdot (13 - 1 \cdot 9) = 3 \cdot 9 - 2 \cdot 13 \\
  &= 3 \cdot (35 - 2 \cdot 13) - 2 \cdot 13 = 3 \cdot 35 - 8 \cdot 13 \\
  &= 3 \cdot 35 - 8 \cdot (48 - 1 \cdot 35) = 11 \cdot 35 - 8 \cdot 48.
\end{aligned}$$

Lấy đồng dư hai vế theo modulo $48$, ta được:
$$11 \cdot 35 \equiv 1 \pmod{48}.$$
*(Kiểm chứng: $11 \cdot 35 = 385 = 8 \cdot 48 + 1 \equiv 1 \pmod{48}$).*

**Kết luận:** Phần tử nghịch đảo của $\overline{35}$ trên $\mathbb{Z}_{48}$ là **$\overline{11}$** (hay $11$).

**b) Giải hệ phương trình đồng dư:**
$$\begin{cases}
x \equiv 5 \pmod{19} \quad (1) \\
x \equiv 36 \pmod{43} \quad (2)
\end{cases}$$

Vì $19$ và $43$ là hai số nguyên tố phân biệt nên $\gcd(19, 43) = 1$. Theo Định lý Trung Hoa về phần dư, hệ có nghiệm duy nhất theo modulo $M = 19 \cdot 43 = 817$.

**Bước 1: Tính $M_1, M_2$ và nghịch đảo tương ứng:**
- $M_1 = 43$. Tìm $y_1 \equiv 43^{-1} \pmod{19}$:
  Ta có $43 = 2 \cdot 19 + 5 \equiv 5 \pmod{19}$, nên cần giải $5 y_1 \equiv 1 \pmod{19}$.
  Áp dụng thuật toán Euclid cho $(19, 5)$:
  $$19 = 3 \cdot 5 + 4, \quad 5 = 1 \cdot 4 + 1 \implies 1 = 5 - (19 - 3 \cdot 5) = 4 \cdot 5 - 19.$$
  Suy ra $4 \cdot 43 \equiv 4 \cdot 5 = 20 \equiv 1 \pmod{19}$, chọn $y_1 = 4$.
- $M_2 = 19$. Tìm $y_2 \equiv 19^{-1} \pmod{43}$:
  Từ $4 \cdot 43 - 19 \cdot 9$? Ta tính trực tiếp bằng thuật toán Euclid cho $(43, 19)$:
  $$\begin{aligned}
  43 &= 2 \cdot 19 + 5 \\
  19 &= 3 \cdot 5 + 4 \\
  5 &= 1 \cdot 4 + 1.
  \end{aligned}$$
  Thế ngược:
  $$1 = 5 - 4 = 5 - (19 - 3 \cdot 5) = 4 \cdot 5 - 19 = 4 \cdot (43 - 2 \cdot 19) - 19 = 4 \cdot 43 - 9 \cdot 19.$$
  Lấy modulo $43$ được $(-9) \cdot 19 \equiv 1 \pmod{43}$, hay $34 \cdot 19 \equiv 1 \pmod{43}$ (vì $-9 + 43 = 34$). Chọn $y_2 = 34$.

**Bước 2: Ghép nghiệm theo công thức Định lý Trung Hoa:**
$$x \equiv a_1 M_1 y_1 + a_2 M_2 y_2 \pmod{817}$$
$$x \equiv 5 \cdot 43 \cdot 4 + 36 \cdot 19 \cdot 34 \pmod{817}.$$
Tính giá trị:
- $5 \cdot 43 \cdot 4 = 860 = 1 \cdot 817 + 43 \equiv 43 \pmod{817}$;
- $36 \cdot 19 \cdot 34 = 684 \cdot 34 = 23256$. Chia $23256$ cho $817$:
  $23256 = 28 \cdot 817 + 380$ (vì $28 \cdot 817 = 22876$ và $23256 - 22876 = 380$).
Suy ra:
$$x \equiv 43 + 380 = 423 \pmod{817}.$$

**Kiểm chứng lại nghiệm $x = 423$:**
- $423 = 19 \cdot 22 + 5 \equiv 5 \pmod{19}$ (đúng);
- $423 = 43 \cdot 9 + 36 \equiv 36 \pmod{43}$ (đúng).

**Kết luận:** Nghiệm của hệ phương trình là $x \equiv 423 \pmod{817}$, tức là:
$$x = 423 + 817k \quad (k \in \mathbb{Z}).$$

---

### Câu 2 (1đ)

#### 1. Đề bài
Cho $L$ là dàn bị chặn. Phần tử $a \in L$ có $2$ phần tử bù khác nhau là $b, c \in L$. Chứng minh $L$ không phải là dàn phân phối.

#### 2. Kiến thức sử dụng
- **Dàn bị chặn và phần tử bù (Bài giảng `B17`, `B18`):** Dàn $(L, \wedge, \vee)$ có phần tử nhỏ nhất $0$ và phần tử lớn nhất $1$ thỏa mãn $\forall x \in L,\ x \wedge 0 = 0,\ x \vee 0 = x,\ x \wedge 1 = x,\ x \vee 1 = 1$. Phần tử $b$ là phần tử bù của $a$ nếu $a \wedge b = 0$ và $a \vee b = 1$.
- **Dàn phân phối (Bài giảng `B17`):** Dàn $L$ là dàn phân phối nếu $\forall x, y, z \in L$, $x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chứng minh tính duy nhất của phần tử bù trong dàn phân phối (phát biểu dưới dạng phản đảo: có $2$ phần tử bù khác nhau $\implies$ không phân phối).
- **Hướng tư duy:** Dùng phép chứng minh phản chứng. Giả sử $L$ là dàn phân phối, tính $b = b \wedge 1 = b \wedge (a \vee c)$ và khai triển theo luật phân phối để thu được $b = b \wedge c$; tương tự tính $c = c \wedge (a \vee b) = b \wedge c$. Suy ra $b = c$, mâu thuẫn với giả thiết $b \neq c$.
- **Lỗi dễ mất điểm:** Chỉ biến đổi một phía $b = b \wedge c$ rồi viết *"tương tự $c = b \wedge c$"* (vi phạm quy tắc cấm rút gọn — phải viết tường minh cả hai chuỗi biến đổi cho $b$ và cho $c$).

#### 4. Lời giải chuẩn tự luận

Ký hiệu $0$ và $1$ lần lượt là phần tử nhỏ nhất và phần tử lớn nhất của dàn bị chặn $(L, \wedge, \vee)$.
Theo giả thiết, $b$ và $c$ đều là phần tử bù của $a$ trong $L$ và $b \neq c$, nghĩa là:
$$a \wedge b = 0, \quad a \vee b = 1 \qquad \text{và} \qquad a \wedge c = 0, \quad a \vee c = 1.$$

Giả sử phản chứng rằng $L$ là một **dàn phân phối**. Khi đó với mọi $x, y, z \in L$, ta có $x \wedge (y \vee z) = (x \wedge y) \vee (x \wedge z)$.

1. Biến đổi phần tử $b$ nhờ tính chất phần tử lớn nhất $1$, giả thiết $a \vee c = 1$, tính giao hoán của $\wedge$ và luật phân phối:
   $$\begin{aligned}
   b &= b \wedge 1 \\
     &= b \wedge (a \vee c) \\
     &= (b \wedge a) \vee (b \wedge c) \quad (\text{áp dụng tính phân phối}) \\
     &= (a \wedge b) \vee (b \wedge c) \\
     &= 0 \vee (b \wedge c) \\
     &= b \wedge c.
   \end{aligned}$$

2. Biến đổi phần tử $c$ nhờ tính chất phần tử lớn nhất $1$, giả thiết $a \vee b = 1$, luật phân phối và tính giao hoán của $\wedge$:
   $$\begin{aligned}
   c &= c \wedge 1 \\
     &= c \wedge (a \vee b) \\
     &= (c \wedge a) \vee (c \wedge b) \quad (\text{áp dụng tính phân phối}) \\
     &= (a \wedge c) \vee (b \wedge c) \\
     &= 0 \vee (b \wedge c) \\
     &= b \wedge c.
   \end{aligned}$$

Từ hai đẳng thức trên, ta suy ra $b = b \wedge c = c$, điều này mâu thuẫn với giả thiết $b \neq c$.

Vậy điều giả sử là sai, tức là **$L$ không phải là dàn phân phối**.

---

### Câu 3 (2đ)

#### 1. Đề bài
Cho biểu đồ Hasse của quan hệ thứ tự $\le$ trên tập $X$:
- Đỉnh dưới cùng là $b$, các cạnh phủ từ $b$ đi lên $a$, $c$, $d$.
- Từ $a$ có cạnh đi lên $f$; từ $c$ và $d$ có cạnh đi lên $e$.
- Từ $f$ và $e$ có cạnh đi lên đỉnh trên cùng $g$.

a) Cho $A = \{a, c, e\}$. Tìm các phần tử cực đại, cực tiểu của $A$ và $\min(A)$, $\max(A)$, $\inf(A)$, $\sup(A)$.
b) $(X, \le)$ có là $1$ dàn không? Nếu có thì dàn này có những tính chất gì?

#### 2. Kiến thức sử dụng
- **Các phần tử đặc biệt của tập con (Bài giảng `B16`):** Cực đại, cực tiểu (xét trong $A$); $\max(A)$, $\min(A)$ (thuộc $A$); $\sup(A)$, $\inf(A)$ (xét trong toàn tập $X$).
- **Dàn và phân loại dàn (Bài giảng `B17`, `B18`):**
  - *Dàn:* mọi cặp phần tử đều có $\inf$ và $\sup$.
  - *Dàn bị chặn:* có $0$ và $1$.
  - *Dàn bù:* mọi phần tử đều có phần tử bù.
  - *Dàn phân phối* và *dàn modular:* $x \le z \implies x \vee (y \wedge z) = (x \vee y) \wedge z$.
  - *Đại số Boole:* dàn phân phối, có chặn và có bổ sung.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đọc biểu đồ Hasse $7$ đỉnh (thực chất là mở rộng của ngũ giác $N_5$ tại nhánh $c, d$), xác định phần tử đặc biệt và phân loại đầy đủ tính chất dàn.
- **Hướng tư duy:**
  - Ý (a): trong $A = \{a, c, e\}$, ta có $c < e$, còn $a$ không so sánh được với $c$ và $e$. Từ đó suy ra ngay cực đại là $\{a, e\}$, cực tiểu là $\{a, c\}$, không có $\min(A)$ hay $\max(A)$; trên $X$, tập chặn dưới của $A$ là $\{b\}$ nên $\inf(A) = b$, tập chặn trên của $A$ là $\{g\}$ nên $\sup(A) = g$.
  - Ý (b): kiểm tra đủ mọi cặp không so sánh được để khẳng định $(X, \le)$ là dàn. Sau đó xét lần lượt $4$ tính chất chuẩn trong Bài giảng `B17`–`B18`: (1) Dàn bị chặn ($0 = b, 1 = g$); (2) Dàn bù (chỉ rõ phần tử bù của từng phần tử); (3) Không phân phối (chứng minh từ Câu 2 vì $a$ có $2$ phần tử bù là $c \neq d$, đồng thời chỉ ra bộ ba cụ thể vi phạm luật phân phối); (4) Không modular (chỉ ra $N_5$ con $\{b, a, f, e, g\}$ với $a \le f$ mà $a \vee (e \wedge f) \neq (a \vee e) \wedge f$); suy ra không phải đại số Boole.
- **Lỗi dễ mất điểm:** Chỉ ghi "có tính chất bị chặn, không phân phối" mà bỏ sót tính chất **dàn bù** và **không modular**; hoặc chỉ ra phần tử bù thiếu cho một số đỉnh.

#### 4. Lời giải chuẩn tự luận

Từ biểu đồ Hasse đã cho trên $X = \{a, b, c, d, e, f, g\}$, các quan hệ phủ là:
$$b \prec a, \quad b \prec c, \quad b \prec d, \quad a \prec f, \quad c \prec e, \quad d \prec e, \quad f \prec g, \quad e \prec g.$$

**a) Xét tập con $A = \{a, c, e\}$:**

Trong nội bộ tập $A$, ta có quan hệ $c < e$ (do $c \prec e$), còn $a$ không so sánh được với cả $c$ và $e$ (không có đường đi đơn điệu giữa $a$ với $c$ hoặc $e$). Do đó:
- **Các phần tử cực đại của $A$:** $a$ và $e$ (vì không có phần tử nào trong $A$ lớn hơn hẳn $a$ hoặc $e$).
- **Các phần tử cực tiểu của $A$:** $a$ và $c$ (vì không có phần tử nào trong $A$ nhỏ hơn hẳn $a$ hoặc $c$).
- **Phần tử nhỏ nhất $\min(A)$:** Không tồn tại (vì $A$ có $2$ phần tử cực tiểu khác nhau là $a$ và $c$).
- **Phần tử lớn nhất $\max(A)$:** Không tồn tại (vì $A$ có $2$ phần tử cực đại khác nhau là $a$ và $e$).
- **Chặn dưới lớn nhất $\inf(A)$:** Tập các chặn dưới của $A$ trong $X$ là $\{x \in X \mid x \le a,\ x \le c,\ x \le e\} = \{b\}$. Vậy $\inf(A) = b$.
- **Chặn trên nhỏ nhất $\sup(A)$:** Tập các chặn trên của $A$ trong $X$ là $\{x \in X \mid a \le x,\ c \le x,\ e \le x\} = \{g\}$. Vậy $\sup(A) = g$.

**b) $(X, \le)$ có là $1$ dàn không? Nếu có thì dàn này có những tính chất gì?**

**1. Kiểm tra $(X, \le)$ là một dàn:**
Nếu hai phần tử $x, y \in X$ so sánh được (chẳng hạn $x \le y$), thì $\inf\{x, y\} = x$ và $\sup\{x, y\} = y$.
Ta kiểm tra tất cả các cặp phần tử không so sánh được trong $X$:
- Cặp $\{c, d\}$: tập chặn dưới là $\{b\} \implies \inf\{c, d\} = b$; tập chặn trên là $\{e, g\}$ có phần tử nhỏ nhất $e \implies \sup\{c, d\} = e$.
- Cặp $\{a, c\}$: tập chặn dưới là $\{b\} \implies \inf\{a, c\} = b$; tập chặn trên là $\{g\} \implies \sup\{a, c\} = g$.
- Cặp $\{a, d\}$: tập chặn dưới là $\{b\} \implies \inf\{a, d\} = b$; tập chặn trên là $\{g\} \implies \sup\{a, d\} = g$.
- Cặp $\{a, e\}$: tập chặn dưới là $\{b\} \implies \inf\{a, e\} = b$; tập chặn trên là $\{g\} \implies \sup\{a, e\} = g$.
- Cặp $\{f, c\}$: tập chặn dưới là $\{b\} \implies \inf\{f, c\} = b$; tập chặn trên là $\{g\} \implies \sup\{f, c\} = g$.
- Cặp $\{f, d\}$: tập chặn dưới là $\{b\} \implies \inf\{f, d\} = b$; tập chặn trên là $\{g\} \implies \sup\{f, d\} = g$.
- Cặp $\{f, e\}$: tập chặn dưới là $\{b\} \implies \inf\{f, e\} = b$; tập chặn trên là $\{g\} \implies \sup\{f, e\} = g$.

Vì mọi cặp phần tử của $X$ đều tồn tại $\inf$ và $\sup$ trong $X$, nên **$(X, \le)$ là một dàn**.

**2. Các tính chất của dàn $(X, \le)$:**
- **Là dàn bị chặn (có chặn):** Có phần tử nhỏ nhất $0_X = b$ và phần tử lớn nhất $1_X = g$ (với mọi $x \in X$, $b \le x \le g$).
- **Là dàn bù (dàn có bổ sung):** Mọi phần tử của $X$ đều có ít nhất một phần tử bù (thỏa mãn $x \wedge x' = b$ và $x \vee x' = g$):
  - $b$ có phần tử bù là $g$ ($b \wedge g = b,\ b \vee g = g$);
  - $g$ có phần tử bù là $b$ ($g \wedge b = b,\ g \vee b = g$);
  - $a$ có $3$ phần tử bù là $c, d, e$ (vì $a \wedge c = a \wedge d = a \wedge e = b$ và $a \vee c = a \vee d = a \vee e = g$);
  - $f$ có $3$ phần tử bù là $c, d, e$ (vì $f \wedge c = f \wedge d = f \wedge e = b$ và $f \vee c = f \vee d = f \vee e = g$);
  - $c, d, e$ mỗi phần tử đều có $2$ phần tử bù là $a$ và $f$.
- **Không phải là dàn phân phối:** Theo kết quả Câu $2$, vì phần tử $a$ có nhiều hơn $1$ phần tử bù (cụ thể là $c \neq d$) nên $X$ không thể là dàn phân phối. Có thể kiểm chứng trực tiếp bằng bộ $(f, a, e)$:
  $$f \wedge (a \vee e) = f \wedge g = f, \qquad \text{trong khi } (f \wedge a) \vee (f \wedge e) = a \vee b = a \neq f.$$
- **Không phải là dàn modular:** Xét bộ $3$ phần tử $(a, e, f)$ thỏa mãn $a \le f$:
  $$a \vee (e \wedge f) = a \vee b = a, \qquad \text{trong khi } (a \vee e) \wedge f = g \wedge f = f \neq a.$$
- **Không phải là đại số Boole:** Vì dàn không phân phối (đồng thời $|X| = 7$ không có dạng $2^n$).

---

### Câu 4 (2đ)

#### 1. Đề bài
Lập biểu đồ Karnaugh của hàm Boole sau đây. Từ đó rút gọn biểu thức của hàm Boole:
$$f(x, y, z) = \bar{x}y + xy\bar{z} + \bar{y}\bar{z}$$

#### 2. Kiến thức sử dụng
- **Biểu diễn hàm Boole về dạng chuẩn 1 (Bài giảng `B19`):** Khai triển mỗi tích thiếu biến bằng $u + \bar{u} = 1$, gộp các tích cực tiểu giống nhau theo $A + A = A$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Hàng $x \in \{0, 1\}$, cột theo mã Gray $yz \in \{00, 01, 11, 10\}$; tìm các nhóm chữ nhật $2^k$ ô (kể cả ghép cuộn biên cột `00` với `10`) để thu được biểu thức rút gọn tối tiểu.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho biểu thức Boole $3$ biến, yêu cầu lập biểu đồ Karnaugh để rút gọn.
- **Hướng tư duy:** Đưa $f$ về dạng chuẩn $1$ gồm $5$ tích cực tiểu ($m_0, m_2, m_3, m_4, m_6$), hoặc đánh dấu trực tiếp các vùng $1$ lên biểu đồ Karnaugh: $\bar{x}y$ là hai ô $(0, 11)$ và $(0, 10)$; $xy\bar{z}$ là ô $(1, 10)$; $\bar{y}\bar{z}$ là cột `00` gồm $(0, 00)$ và $(1, 00)$. Sau đó nhìn thấy ngay $4$ ô cột `00` và cột `10` cuộn biên ghép thành một khối $4$ ô (chính là $\bar{z}$!), còn ô $(0, 11)$ ghép với $(0, 10)$ cho $\bar{x}y$.
- **Lỗi dễ mất điểm:** Quên cuộn biên ghép cột `00` và cột `10` thành nhóm $4$ ô $\bar{z}$ (nếu chỉ ghép từng cặp $2$ ô sẽ ra $\bar{y}\bar{z} + y\bar{z} + \bar{x}y$ — chưa tối giản!); hoặc viết sai thứ tự cột $yz$ trên bảng Karnaugh.

#### 4. Lời giải chuẩn tự luận

**Bước 1: Đưa hàm về dạng tổng các tích cực tiểu (xác định các ô giá trị $1$):**
Ta khai triển từng hạng tử của $f(x, y, z) = \bar{x}y + xy\bar{z} + \bar{y}\bar{z}$:
- $\bar{x}y = \bar{x}y(z + \bar{z}) = \bar{x}yz + \bar{x}y\bar{z}$ (ứng với các bộ $(0, 1, 1)$ và $(0, 1, 0)$);
- $xy\bar{z}$ (ứng với bộ $(1, 1, 0)$);
- $\bar{y}\bar{z} = (x + \bar{x})\bar{y}\bar{z} = x\bar{y}\bar{z} + \bar{x}\bar{y}\bar{z}$ (ứng với các bộ $(1, 0, 0)$ và $(0, 0, 0)$).

Vậy dạng chuẩn $1$ của hàm là:
$$f(x, y, z) = \bar{x}\bar{y}\bar{z} + \bar{x}y\bar{z} + \bar{x}yz + x\bar{y}\bar{z} + xy\bar{z}.$$

**Bước 2: Lập biểu đồ Karnaugh của $f(x, y, z)$:**

Lập bảng $2 \times 4$ với hàng là $x \in \{0, 1\}$ và cột theo mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\bar{y}\bar{z}$) | $01$ ($\bar{y}z$) | $11$ ($yz$) | $10$ ($y\bar{z}$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\bar{x}$)** | **$1$** | $0$ | **$1$** | **$1$** |
| **$1$ ($x$)** | **$1$** | $0$ | $0$ | **$1$** |

**Bước 3: Gom nhóm và rút gọn biểu thức:**

Trên biểu đồ Karnaugh, hai cột biên $yz = 00$ và $yz = 10$ kề nhau theo quy tắc cuộn vòng của mã Gray (chỉ khác nhau ở bit $y$, đều có $z = 0$). Ta khoanh được $2$ nhóm tối đại phủ toàn bộ các ô $1$:
1. **Nhóm 1 (khối $4$ ô cuộn biên):** $\{(0, 00), (0, 10), (1, 00), (1, 10)\}$. Trong $4$ ô này cả $x$ và $y$ đều nhận đủ hai giá trị $0, 1$ nên bị khử, chỉ còn $z = 0$ chung $\implies \bar{z}$.
2. **Nhóm 2 (khối $2$ ô):** $\{(0, 11), (0, 10)\}$ (để phủ ô còn lại $(0, 11)$). Giữ nguyên $x = 0, y = 1$, khử $z \implies \bar{x}y$.

*(Kiểm chứng bằng biến đổi đại số: $\bar{x}y + xy\bar{z} + \bar{y}\bar{z} = \bar{x}y + (xy + \bar{y})\bar{z} = \bar{x}y + (x + \bar{y})\bar{z} = \bar{x}y + x\bar{z} + \bar{y}\bar{z}$; mặt khác $\bar{x}y + \bar{z} = \bar{x}y + (x\bar{y} + \bar{x}\bar{y} + xy + \bar{x}y)\bar{z}$? Chính xác hơn: dùng bảng chân trị thấy $f = 1$ đúng tại $z = 0$ ($4$ bộ) và thêm $(0, 1, 1)$, hợp của $\{z = 0\}$ và $\{x = 0, y = 1\}$ chính là $\bar{z} + \bar{x}y$).*

**Kết luận:** Biểu thức rút gọn của hàm Boole là:
$$f(x, y, z) = \bar{z} + \bar{x}y.$$

---

### Câu 5 (2đ)

#### 1. Đề bài
Cho mạch logic sau. Hãy thiết kế và vẽ một mạch thực hiện tương tự và đơn giản hơn.

*(Mô tả sơ đồ mạch trong đề gốc `DSDC_CK_20221_K66.pdf`:)*
- Ba đầu vào $x, y, z$ ở bên trái, đầu ra $t$ ở bên phải.
- Cổng `AND` phía trên ($2$ đầu vào) nhận $x$ và $y$.
- Nhánh phía dưới:
  - Dây $y$ đi qua cổng `NOT` cho ra $\bar{y}$;
  - Cổng `NOR` ($2$ đầu vào) nhận $\bar{y}$ và $x$;
  - Cổng `XNOR` ($2$ đầu vào: biểu tượng cổng `XOR` có vòng tròn phủ định ở đầu ra) nhận đầu ra của cổng `NOR` nói trên và $z$.
- Cổng `AND` cuối cùng bên phải ($2$ đầu vào) nhận đầu ra của cổng `AND` phía trên và đầu ra của cổng `XNOR`, cho ra đầu ra $t$.

#### 2. Kiến thức sử dụng
- **Các cổng logic mở rộng (Bài giảng `B19`):**
  - Cổng `NOR`: $A \downarrow B = \overline{A + B} = \bar{A}\bar{B}$ (theo định luật De Morgan).
  - Cổng `XNOR`: $A \odot B = \overline{A \oplus B} = AB + \bar{A}\bar{B}$.
- **Các định luật đại số Boole (Bài giảng `B18`, `B19`):** Phủ định kép $\overline{\bar{y}} = y$, De Morgan, luật phân phối, luật phần bù $x\bar{x} = 0$, $y\bar{y} = 0$, luật hấp thụ $x \cdot x = x$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Cho mạch phức tạp gồm nhiều loại cổng (`AND`, `NOT`, `NOR`, `XNOR`), yêu cầu rút gọn biểu thức hàm $t(x, y, z)$ rồi thiết kế mạch tương đương đơn giản hơn.
- **Hướng tư duy:**
  1. Đọc từng cổng từ trái sang phải để viết biểu thức đại số chính xác của $t(x, y, z)$;
  2. Dùng định luật De Morgan rút gọn đầu ra cổng `NOR` ($\overline{\bar{y} + x} = \bar{x}y$);
  3. Khai triển `XNOR`($\bar{x}y, z$) thành $(\bar{x}y)z + (\overline{\bar{x}y})\bar{z} = \bar{x}yz + (x + \bar{y})\bar{z}$;
  4. Nhân phân phối với $xy$ ở cổng `AND` cuối để triệt tiêu các hạng tử chứa $x\bar{x} = 0$ và $y\bar{y} = 0$, thu về biểu thức cực kỳ gọn $t = xy\bar{z}$;
  5. Vẽ lại mạch mới chỉ dùng $1$ cổng `NOT` và $1$ cổng `AND` $3$ đầu vào (hoặc $2$ cổng `AND` $2$ đầu vào).
- **Lỗi dễ mất điểm:** Nhầm cổng `NOR` thành `OR` hoặc nhầm `XNOR` thành `XOR`/`OR` (chú ý hình vẽ có vòng tròn đảo ở đầu ra và hai vạch cong ở đầu vào cổng cuối nhánh dưới); quên chứng minh tương đương đại số trước khi vẽ mạch mới.

#### 4. Lời giải chuẩn tự luận

**Bước 1: Đọc biểu thức của đầu ra $t(x, y, z)$ theo các cổng logic trong hình:**
- Cổng `AND` phía trên nhận hai đầu vào $x, y$ cho đầu ra là:
  $$u_1 = xy.$$
- Ở nhánh dưới:
  - Cổng `NOT` nhận đầu vào $y$ cho đầu ra $\bar{y}$.
  - Cổng `NOR` nhận hai đầu vào $\bar{y}$ và $x$ cho đầu ra:
    $$u_2 = \overline{\bar{y} + x}.$$
  - Cổng `XNOR` nhận hai đầu vào $u_2$ và $z$ cho đầu ra:
    $$u_3 = \overline{u_2 \oplus z} = u_2 z + \bar{u}_2 \bar{z}.$$
- Cổng `AND` ngoài cùng bên phải nhận hai đầu vào $u_1$ và $u_3$, cho đầu ra $t$:
  $$t = u_1 \cdot u_3.$$

**Bước 2: Rút gọn biểu thức đại số Boole của $t(x, y, z)$:**

Áp dụng định luật De Morgan và phủ định kép cho $u_2$:
$$u_2 = \overline{\bar{y} + x} = \overline{\bar{y}} \cdot \bar{x} = \bar{x}y.$$
Suy ra phủ định của $u_2$ là:
$$\bar{u}_2 = \bar{y} + x.$$
Thay $u_2$ và $\bar{u}_2$ vào $u_3$:
$$u_3 = \bar{x}yz + (\bar{y} + x)\bar{z} = \bar{x}yz + x\bar{z} + \bar{y}\bar{z}.$$
Thay $u_1$ và $u_3$ vào biểu thức của $t$:
$$\begin{aligned}
t &= xy \cdot \big(\bar{x}yz + x\bar{z} + \bar{y}\bar{z}\big) \\
  &= xy\bar{x}yz + xyx\bar{z} + xy\bar{y}\bar{z} \\
  &= (x\bar{x})yz + (xx)y\bar{z} + x(y\bar{y})\bar{z} \\
  &= 0 \cdot yz + xy\bar{z} + x \cdot 0 \cdot \bar{z} \\
  &= xy\bar{z}.
\end{aligned}$$
*(Kiểm tra bằng trực giác mạch: để $t = 1$ thì nhánh trên phải bằng $1 \implies x = 1, y = 1$; khi $x = 1, y = 1$ thì cổng `NOR` nhận $(\bar{1}, 1) = (0, 1)$ cho ra $0$, nên cổng `XNOR` cho $1$ khi và chỉ khi $z = 0$. Vậy $t = 1 \iff x = 1, y = 1, z = 0$, tức $t = xy\bar{z}$ — khớp hoàn toàn!).*

**Bước 3: Thiết kế và vẽ mạch logic tương đương đơn giản hơn:**

Thay vì dùng $5$ cổng phức tạp (`AND`, `NOT`, `NOR`, `XNOR`, `AND`), ta chỉ cần $1$ cổng `NOT` (để tạo $\bar{z}$) và $1$ cổng `AND` $3$ đầu vào nhận $(x, y, \bar{z})$ (hoặc $2$ cổng `AND` $2$ đầu vào ghép nối tiếp nếu giới hạn cổng $2$ đầu vào):

- **Phương án 1 (dùng cổng `AND` $3$ đầu vào — tổng cộng $2$ cổng):**

```text
x -------------------+
                     |
y -------------------+---[AND] ---> t = x y z'
                     |
z ----[NOT]----------+
```

- **Phương án 2 (chỉ dùng cổng $2$ đầu vào — tổng cộng $3$ cổng):**

```text
x -------+
         +---[AND_1]---+
y -------+             +---[AND_2] ---> t = x y z'
                       |
z ----[NOT]------------+
```

---

## Đề Kỳ 20201 (`DSDC_CK_20201_K64.pdf`)

### Câu 1 (2đ)

#### 1. Đề bài
a) Chứng minh tập hợp $G = \left\{\begin{bmatrix} x & x \\ x & x \end{bmatrix} \;\middle|\; x \in \mathbb{R},\ x \neq 0\right\}$ là một nhóm với phép nhân ma trận.
b) Cho $G$ là một nhóm với phép nhân modulo $56$. Biết $|G| = 12$ và $5; 15 \in G$. Xác định tất cả các phần tử của $G$.

#### 2. Kiến thức sử dụng
- **Định nghĩa nhóm (Bài giảng `B7`):** Tập hợp $G$ cùng phép toán hai ngôi $*$ là một nhóm nếu thỏa mãn $4$ điều kiện:
  1. Tính đóng ($\forall A, B \in G,\ A * B \in G$);
  2. Tính kết hợp ($\forall A, B, C \in G,\ (A * B) * C = A * (B * C)$);
  3. Tồn tại phần tử đơn vị $E \in G$ sao cho $\forall A \in G,\ E * A = A * E = A$;
  4. Tồn tại phần tử nghịch đảo ($\forall A \in G,\ \exists A^{-1} \in G:\ A * A^{-1} = A^{-1} * A = E$).
- **Nhóm con sinh bởi phần tử và Định lý Lagrange (Bài giảng `B7`, `B11`):**
  - Mọi nhóm con của một nhóm đều phải chứa phần tử đơn vị $e$, và đóng dưới phép toán của nhóm.
  - Nếu $H$ là nhóm con của $G$ và $g \in G \setminus H$, thì lớp kề $gH = \{gh \mid h \in H\}$ có đúng $|H|$ phần tử và hoàn toàn rời với $H$ ($gH \cap H = \emptyset$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ý (a) chứng minh tập ma trận suy biến ($\det = 0$) vẫn tạo thành nhóm nhân (với phần tử đơn vị *không phải* ma trận đơn vị $I_2$!); ý (b) xác định một nhóm con cấp $12$ của $\mathbb{Z}_{56}^{\times}$ từ hai phần tử $5, 15$.
- **Hướng tư duy:**
  - Ý (a): ký hiệu $A(x) = \begin{bmatrix} x & x \\ x & x \end{bmatrix}$. Tính $A(x)A(y) = A(2xy)$. Vì $x, y \neq 0 \implies 2xy \neq 0$ nên có tính đóng; phép nhân ma trận vuông cấp $2$ tự động có tính kết hợp; giải $A(x)A(e) = A(x) \iff 2xe = x \implies e = \frac{1}{2}$ (lưu ý $E = A(1/2) \neq I_2$); giải $A(x)A(y) = A(1/2) \iff 2xy = \frac{1}{2} \implies y = \frac{1}{4x} \neq 0$.
  - Ý (b): trước hết xác định phần tử đơn vị $e$ của nhóm $G$ (vì $5 \in G$ và $\gcd(5, 56) = 1$, từ $5e \equiv 5 \pmod{56}$ suy ra $e = 1$). Sau đó tính các lũy thừa của $5$ modulo $56$ để thu được nhóm con cyclic $\langle 5 \rangle$ gồm $6$ phần tử. Vì $15 \notin \langle 5 \rangle$ và $|G| = 12 = 2 \cdot 6$, lớp kề $15 \cdot \langle 5 \rangle$ (modulo $56$) cho thêm đúng $6$ phần tử mới nữa, đủ $12$ phần tử của $G$!
- **Lỗi dễ mất điểm:** Ở ý (a), nhầm phần tử đơn vị là $I_2$ rồi kết luận sai không có đơn vị, hoặc quên chỉ ra $2xy \neq 0$ và $\frac{1}{4x} \neq 0$; ở ý (b), quên giải thích tại sao phần tử đơn vị của $G$ phải là $1$ (trên lý thuyết một tập con vẫn có thể có đơn vị khác $1$ nếu phần tử trong $G$ không nguyên tố cùng nhau với $56$, nên phải dùng $\gcd(5, 56) = 1$).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $G$ là một nhóm với phép nhân ma trận:**

Đặt ký hiệu $A(x) = \begin{bmatrix} x & x \\ x & x \end{bmatrix}$ với $x \in \mathbb{R} \setminus \{0\}$. Khi đó $G = \{A(x) \mid x \in \mathbb{R},\ x \neq 0\}$.

Kiểm tra đầy đủ $4$ điều kiện của nhóm:
1. **Tính đóng:** Với mọi $A(x), A(y) \in G$ ($x \neq 0,\ y \neq 0$), ta có:
   $$A(x) A(y) = \begin{bmatrix} x & x \\ x & x \end{bmatrix} \begin{bmatrix} y & y \\ y & y \end{bmatrix} = \begin{bmatrix} 2xy & 2xy \\ 2xy & 2xy \end{bmatrix} = A(2xy).$$
   Vì $x \neq 0$ và $y \neq 0$ nên $2xy \neq 0$ và $2xy \in \mathbb{R}$, suy ra $A(2xy) \in G$. Vậy phép nhân ma trận là phép toán hai ngôi đóng trên $G$.
2. **Tính kết hợp:** Phép nhân các ma trận vuông cấp $2$ trên $\mathbb{R}$ có tính kết hợp, nên với mọi $A(x), A(y), A(z) \in G$:
   $$\big(A(x) A(y)\big) A(z) = A(x) \big(A(y) A(z)\big).$$
3. **Phần tử đơn vị:** Chọn $E = A\!\left(\dfrac{1}{2}\right) = \begin{bmatrix} \frac{1}{2} & \frac{1}{2} \\ \frac{1}{2} & \frac{1}{2} \end{bmatrix}$. Vì $\dfrac{1}{2} \in \mathbb{R} \setminus \{0\}$ nên $E \in G$.
   Với mọi $A(x) \in G$, ta có:
   $$A(x) E = A\!\left(2 \cdot x \cdot \frac{1}{2}\right) = A(x), \qquad E A(x) = A\!\left(2 \cdot \frac{1}{2} \cdot x\right) = A(x).$$
   Vậy $E = A\!\left(\dfrac{1}{2}\right)$ là phần tử đơn vị của $G$.
4. **Phần tử nghịch đảo:** Với mỗi $A(x) \in G$ ($x \neq 0$), đặt $B = A\!\left(\dfrac{1}{4x}\right) = \begin{bmatrix} \frac{1}{4x} & \frac{1}{4x} \\ \frac{1}{4x} & \frac{1}{4x} \end{bmatrix}$. Vì $x \neq 0$ nên $\dfrac{1}{4x} \in \mathbb{R} \setminus \{0\}$, do đó $B \in G$. Ta kiểm tra:
   $$A(x) B = A\!\left(2 \cdot x \cdot \frac{1}{4x}\right) = A\!\left(\frac{1}{2}\right) = E, \qquad B A(x) = A\!\left(2 \cdot \frac{1}{4x} \cdot x\right) = A\!\left(\frac{1}{2}\right) = E.$$
   Vậy mọi phần tử $A(x) \in G$ đều có nghịch đảo $A(x)^{-1} = A\!\left(\dfrac{1}{4x}\right) \in G$.

Từ $4$ điều kiện trên, suy ra $(G, \cdot)$ là một nhóm (hơn nữa là nhóm Abel).

**b) Xác định tất cả các phần tử của nhóm $G$:**

*(Ký hiệu các phần tử của $\mathbb{Z}_{56}$ bằng đại diện nguyên trong $\{0, 1, \dots, 55\}$ với phép nhân theo modulo $56$).*

1. **Xác định phần tử đơn vị $e$ của $G$:**
   Vì $5 \in G$ và $e \in G$ là phần tử đơn vị của $G$, ta có $5 \cdot e \equiv 5 \pmod{56} \iff 5(e - 1) \equiv 0 \pmod{56}$.
   Vì $\gcd(5, 56) = 1$, suy ra $56 \mid (e - 1)$, và do $e \in \{0, 1, \dots, 55\}$ nên $e = 1$.

2. **Tìm nhóm con cyclic $H = \langle 5 \rangle$ sinh bởi $5$ trong $G$:**
   Tính lần lượt các lũy thừa của $5$ modulo $56$:
   - $5^1 \equiv 5 \pmod{56}$;
   - $5^2 = 25 \equiv 25 \pmod{56}$;
   - $5^3 \equiv 25 \cdot 5 = 125 = 2 \cdot 56 + 13 \equiv 13 \pmod{56}$;
   - $5^4 \equiv 13 \cdot 5 = 65 = 56 + 9 \equiv 9 \pmod{56}$;
   - $5^5 \equiv 9 \cdot 5 = 45 \equiv 45 \pmod{56}$;
   - $5^6 \equiv 45 \cdot 5 = 225 = 4 \cdot 56 + 1 \equiv 1 \pmod{56}$.
   Do đó nhóm con $H = \langle 5 \rangle$ có $6$ phần tử:
   $$H = \{1,\; 5,\; 25,\; 13,\; 9,\; 45\} \subseteq G.$$

3. **Tìm $6$ phần tử còn lại của $G$ qua phần tử $15 \in G$:**
   Ta thấy $15 \in G$ và $15 \notin H$, suy ra lớp kề $15 \cdot H = \{15h \bmod 56 \mid h \in H\} \subseteq G$ hoàn toàn rời với $H$ ($15 \cdot H \cap H = \emptyset$) và có đúng $|15 \cdot H| = |H| = 6$ phần tử:
   - $15 \cdot 1 \equiv 15 \pmod{56}$;
   - $15 \cdot 5 = 75 = 56 + 19 \equiv 19 \pmod{56}$;
   - $15 \cdot 25 = 375 = 6 \cdot 56 + 39 \equiv 39 \pmod{56}$;
   - $15 \cdot 13 = 195 = 3 \cdot 56 + 27 \equiv 27 \pmod{56}$;
   - $15 \cdot 9 = 135 = 2 \cdot 56 + 23 \equiv 23 \pmod{56}$;
   - $15 \cdot 45 = 675 = 12 \cdot 56 + 3 \equiv 3 \pmod{56}$.

   Do đó $15 \cdot H = \{15,\; 19,\; 39,\; 27,\; 23,\; 3\} \subseteq G$.
   Vì $H \cup (15 \cdot H) \subseteq G$ và $|H \cup (15 \cdot H)| = 6 + 6 = 12 = |G|$, nên hợp hai tập này chính là toàn bộ nhóm $G$.

*(Kiểm chứng tính đóng: vì $15^2 = 225 \equiv 1 \pmod{56} \in H$, nên $H \cup 15H$ đóng kín dưới phép nhân modulo $56$).*

**Kết luận:** Tập hợp các phần tử của $G$ là:
$$G = \{1,\; 3,\; 5,\; 9,\; 13,\; 15,\; 19,\; 23,\; 25,\; 27,\; 39,\; 45\} \pmod{56}.$$

---

### Câu 2 (3đ)

#### 1. Đề bài
Cho tập hợp $P = \{1, 2, \dots, 12\}$ và quan hệ $R$ trên $P$ xác định bởi: $aRb$ khi và chỉ khi $a$ là ước của $b$.
a) Vẽ biểu đồ Hasse của $P$. $P$ có phải tập được sắp thứ tự toàn phần không?
b) Xác định chặn trên nhỏ nhất ($\sup$), chặn dưới lớn nhất ($\inf$), phần tử tối đại, phần tử tối tiểu, phần tử lớn nhất ($\max$), phần tử nhỏ nhất ($\min$) của $S = \{6, 10\}$.
c) $P$ có phải một dàn không? Vì sao? Nếu không, hãy xác định tập con $S$ lớn nhất của $P$ sao cho $S$ là một dàn.

#### 2. Kiến thức sử dụng
- **Biểu đồ Hasse của quan hệ chia hết (Bài giảng `B16`):** Phần tử $b$ phủ $a$ trên $P$ ($a \prec b$) khi và chỉ khi $b = p \cdot a$ với $p$ là số nguyên tố và $b \in P$.
- **Thứ tự toàn phần và các phần tử đặc biệt (Bài giảng `B16`):**
  - $(P, R)$ được sắp toàn phần nếu với mọi $a, b \in P$, ta có $aRb$ hoặc $bRa$.
  - Phần tử tối đại, tối tiểu, $\max, \min$ của $S$ xét trên nội bộ $S$; $\inf(S), \sup(S)$ xét trên $P$.
- **Dàn (Bài giảng `B17`):** Mọi cặp phần tử của tập sắp thứ tự đều có $\inf$ và $\sup$. Đặc biệt, mọi dàn hữu hạn đều có phần tử lớn nhất $1_S$ và phần tử nhỏ nhất $0_S$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Quan hệ chia hết trên $\{1, 2, \dots, 12\}$ kết hợp bài toán tìm tập con lớn nhất là một dàn.
- **Hướng tư duy:**
  - Ý (a): phân tầng theo số ước nguyên tố (kể cả bội): tầng $0$: $\{1\}$; tầng $1$ (số nguyên tố): $\{2, 3, 5, 7, 11\}$; tầng $2$ (tích $2$ số nguyên tố): $\{4, 6, 9, 10\}$; tầng $3$ (tích $3$ số nguyên tố): $\{8, 12\}$. Nối đúng các cạnh $a \prec p \cdot a$ và kiểm tra còn các cặp không so sánh được (như $2$ và $3$).
  - Ý (b): $6$ và $10$ không chia hết nhau; tập chặn dưới là $\{1, 2\} \implies \inf = 2$; tập chặn trên trong $P$ là $\emptyset$ (vì $\operatorname{BCNN}(6, 10) = 30 > 12$) $\implies$ không tồn tại $\sup$.
  - Ý (c): $P$ không phải dàn vì $\{6, 10\}$ không có $\sup$. Để tìm tập con $S \subseteq P$ lớn nhất là một dàn (xét với thứ tự cảm sinh từ $R$): dùng tính chất **mọi dàn hữu hạn $S$ đều có phần tử lớn nhất $M = \sup(S) \in S$**! Do đó mọi phần tử $x \in S$ đều phải thỏa mãn $x \mid M$, suy ra $S \subseteq D_M = \{d \in P : d \mid M\}$. Kiểm tra số ước $\tau(M)$ của các số $M \in \{1, \dots, 12\}$, thấy $\tau(12) = 6$ là lớn nhất duy nhất (các số khác có $\le 4$ ước). Sau đó kiểm tra trực tiếp $D_{12} = \{1, 2, 3, 4, 6, 12\}$ quả thực là một dàn!
- **Lỗi dễ mất điểm:** Vẽ thiếu cạnh $5 \prec 10$ hoặc $3 \prec 9$ hoặc vẽ dư cạnh bắc cầu $1 \prec 4$; ở ý (c) chỉ đoán $S = \{1, 2, 3, 4, 6, 12\}$ hoặc hiểu nhầm thành $\{1, 2, 4, 8\}$ mà không chứng minh tính lớn nhất bằng phần tử $\max(S) = M$.

#### 4. Lời giải chuẩn tự luận

**a) Vẽ biểu đồ Hasse của $P$ và xét tính sắp toàn phần:**

Trên $P = \{1, 2, \dots, 12\}$, $b$ phủ $a$ ($a \prec b$) khi $b = p \cdot a$ với $p$ nguyên tố:
- $1 \prec 2, 3, 5, 7, 11$;
- $2 \prec 4, 6, 10$;
- $3 \prec 6, 9$;
- $5 \prec 10$;
- $4 \prec 8, 12$;
- $6 \prec 12$.

Biểu đồ Hasse của $P$:

```text
         8     12
          \   /  \
           \ /    \
            4      6     9     10
             \    / \   /     /  \
              \  /   \ /     /    \
               2      3     5      7     11
                \     |    /      /     /
                 \    |   /      /     /
                  +---+---+-----+-----+
                          1
```

**$P$ không phải là tập được sắp thứ tự toàn phần**, vì chẳng hạn với hai phần tử $2, 3 \in P$, ta có $2 \nmid 3$ và $3 \nmid 2$ (tức là $2$ và $3$ không so sánh được với nhau theo quan hệ $R$).

**b) Xác định các phần tử đặc biệt của $S = \{6, 10\}$:**

Trong $S = \{6, 10\}$, vì $6 \nmid 10$ và $10 \nmid 6$ nên $6$ và $10$ không so sánh được với nhau:
- **Chặn trên nhỏ nhất ($\sup(S)$):** Tập các chặn trên của $S$ trong $P$ là $\{x \in P \mid 6 \mid x \text{ và } 10 \mid x\} = \{x \in P \mid 30 \mid x\} = \emptyset$. Vì tập chặn trên rỗng nên **không tồn tại $\sup(S)$**.
- **Chặn dưới lớn nhất ($\inf(S)$):** Tập các chặn dưới của $S$ trong $P$ là $\{x \in P \mid x \mid 6 \text{ và } x \mid 10\} = \{1, 2\}$. Trong tập $\{1, 2\}$, $2$ là phần tử lớn nhất ($1 \mid 2$), nên **$\inf(S) = 2$**.
- **Phần tử tối đại của $S$:** $6$ và $10$ (vì $6 \nmid 10$ và $10 \nmid 6$).
- **Phần tử tối tiểu của $S$:** $6$ và $10$.
- **Phần tử lớn nhất ($\max(S)$):** Không tồn tại (vì $S$ có $2$ phần tử tối đại khác nhau).
- **Phần tử nhỏ nhất ($\min(S)$):** Không tồn tại (vì $S$ có $2$ phần tử tối tiểu khác nhau).

**c) $P$ có là dàn không? Tìm tập con $S$ lớn nhất của $P$ là một dàn:**

- **$P$ không phải là một dàn:** Theo câu (b), cặp phần tử $\{6, 10\}$ thuộc $P$ không có chặn trên nhỏ nhất $\sup\{6, 10\}$ trong $P$, vi phạm định nghĩa dàn.

- **Tìm tập con $S \subseteq P$ lớn nhất sao cho $(S, R)$ là một dàn:**
  Giả sử $S \subseteq P$ là một tập con khác rỗng sao cho $(S, R)$ là một dàn. Vì $S$ hữu hạn, giả sử $S = \{s_1, s_2, \dots, s_k\}$. Khi đó phần tử:
  $$M = \sup_S(S) = s_1 \vee s_2 \vee \dots \vee s_k \in S$$
  phải tồn tại và là phần tử lớn nhất của $S$. Điều đó có nghĩa là với mọi $x \in S$, ta đều có $x \mid M$, hay nói cách khác $S$ phải là tập con của tập hợp các ước dương của $M$:
  $$S \subseteq D_M = \{d \in \mathbb{N}^* : d \mid M\} \subseteq P \implies |S| \le |D_M| = \tau(M).$$
  Ta tính số ước dương $\tau(M)$ cho từng $M \in \{1, 2, \dots, 12\}$:
  - $\tau(1) = 1$;
  - $\tau(2) = \tau(3) = \tau(5) = \tau(7) = \tau(11) = 2$;
  - $\tau(4) = \tau(9) = 3$;
  - $\tau(6) = \tau(8) = \tau(10) = 4$;
  - $\tau(12) = |\{1, 2, 3, 4, 6, 12\}| = 6$.

  Như vậy $|S| \le \max_{1 \le M \le 12} \tau(M) = 6$, và dấu bằng chỉ có thể xảy ra khi $M = 12$ và $S = D_{12} = \{1, 2, 3, 4, 6, 12\}$.

  **Kiểm tra $S = \{1, 2, 3, 4, 6, 12\}$ thực sự là một dàn:**
  Với mọi $a, b \in D_{12}$:
  - Vì $a \mid 12$ và $b \mid 12$ nên $\gcd(a, b) \mid 12$ và $\operatorname{lcm}(a, b) \mid 12$, suy ra cả $\gcd(a, b)$ và $\operatorname{lcm}(a, b)$ đều thuộc $D_{12}$.
  - Mọi chặn dưới chung của $a, b$ trong $D_{12}$ đều chia hết $\gcd(a, b)$, nên $\inf_{D_{12}}\{a, b\} = \gcd(a, b) \in D_{12}$; mọi chặn trên chung của $a, b$ trong $D_{12}$ đều chia hết cho $\operatorname{lcm}(a, b)$, nên $\sup_{D_{12}}\{a, b\} = \operatorname{lcm}(a, b) \in D_{12}$.
  Vậy $D_{12}$ là một dàn có $6$ phần tử.

**Kết luận:** Tập con $S$ lớn nhất của $P$ để $S$ là một dàn là duy nhất:
$$S = \{1, 2, 3, 4, 6, 12\}.$$

---

### Câu 3 (2đ)

#### 1. Đề bài
Cho hàm Boole $f(x, y, z)$ xác định bởi bảng bên:

| $x$ | $y$ | $z$ | $f(x, y, z)$ |
| :---: | :---: | :---: | :---: |
| $0$ | $0$ | $0$ | $0$ |
| $0$ | $0$ | $1$ | $1$ |
| $0$ | $1$ | $0$ | $0$ |
| $0$ | $1$ | $1$ | $1$ |
| $1$ | $0$ | $0$ | $0$ |
| $1$ | $0$ | $1$ | $0$ |
| $1$ | $1$ | $0$ | $1$ |
| $1$ | $1$ | $1$ | $1$ |

a) Hàm $f(x, y, z)$ có thể xác định bởi biểu thức logic $P$ nào biết rằng có một cách biểu diễn có dạng $(x \wedge y) \vee Q$?
b) Hãy vẽ mạch thực hiện hàm này sử dụng các cổng logic `AND`, `OR`, `NOT` với số đầu vào cho các cổng `AND`, `OR` tùy ý.

#### 2. Kiến thức sử dụng
- **Dạng chuẩn 1 (dùng ký hiệu logic $\land, \lor, \neg$ theo đề bài — Bài giảng `B19`):** Biểu diễn hàm Boole dưới dạng tuyển của các hội sơ cấp cực tiểu tại các dòng có $f = 1$.
- **Biểu đồ Karnaugh $3$ biến (Bài giảng `B19`):** Hàng $x \in \{0, 1\}$, cột theo mã Gray $yz \in \{00, 01, 11, 10\}$; gom các ô $1$ thành nhóm tối đại.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đề dùng ký hiệu logic $(\land, \lor, \neg)$ thay cho $(\cdot, +, \bar{\cdot})$ và gợi ý sẵn một hạng tử $(x \land y)$ trong dạng rút gọn.
- **Hướng tư duy:** Đọc $4$ dòng có $f = 1$: $(0,0,1), (0,1,1), (1,1,0), (1,1,1)$. Lập biểu đồ Karnaugh, khoanh hai nhóm $2$ ô là $(x \land y)$ và $(\neg x \land z)$ (lưu ý nếu bỏ qua $(1, 1, 1)$ chỉ ghép với $(0, 1, 1)$ thì không ra được dạng $(x \land y) \vee Q$). Sau đó vẽ mạch dùng $1$ cổng `NOT`, $2$ cổng `AND`, $1$ cổng `OR`.
- **Lỗi dễ mất điểm:** Viết sai ký hiệu logic (đề hỏi biểu thức logic dạng $(x \land y) \lor Q$ nên cần giữ nhất quán ký hiệu $\land, \lor, \neg$); hoặc chọn $Q$ chưa tối giản như $(\neg x \land \neg y \land z) \lor (\neg x \land y \land z)$.

#### 4. Lời giải chuẩn tự luận

**a) Xác định biểu thức logic $P = (x \land y) \lor Q$:**

Từ bảng chân trị, $f(x, y, z) = 1$ tại $4$ tổ hợp: $(0,0,1), (0,1,1), (1,1,0), (1,1,1)$.
Viết $f(x, y, z)$ ở dạng chuẩn tuyển các hội cực tiểu (dạng chuẩn $1$):
$$f(x, y, z) = (\neg x \land \neg y \land z) \lor (\neg x \land y \land z) \lor (x \land y \land \neg z) \lor (x \land y \land z).$$

Lập biểu đồ Karnaugh $3$ biến với hàng $x \in \{0, 1\}$ và cột theo mã Gray $yz \in \{00, 01, 11, 10\}$:

| $x \backslash yz$ | $00$ ($\neg y \land \neg z$) | $01$ ($\neg y \land z$) | $11$ ($y \land z$) | $10$ ($y \land \neg z$) |
| :---: | :---: | :---: | :---: | :---: |
| **$0$ ($\neg x$)** | $0$ | **$1$** | **$1$** | $0$ |
| **$1$ ($x$)** | $0$ | $0$ | **$1$** | **$1$** |

Trên biểu đồ Karnaugh, để phủ toàn bộ $4$ ô $1$ ta khoanh $2$ nhóm $2$ ô rời nhau:
1. Nhóm $\{(1, 11), (1, 10)\}$: giữ nguyên $x = 1, y = 1$, khử $z \implies x \land y$.
2. Nhóm $\{(0, 01), (0, 11)\}$: giữ nguyên $x = 0, z = 1$, khử $y \implies \neg x \land z$.

*(Kiểm chứng bằng biến đổi đại số trực tiếp từ dạng chuẩn $1$:
$$(\neg x \land \neg y \land z) \lor (\neg x \land y \land z) = (\neg x \land z) \land (\neg y \lor y) = \neg x \land z,$$
$$(x \land y \land \neg z) \lor (x \land y \land z) = (x \land y) \land (\neg z \lor z) = x \land y.)$$*

Do đó hàm $f(x, y, z)$ được xác định bởi biểu thức logic tối tiểu:
$$P = (x \land y) \lor (\neg x \land z), \qquad \text{với } Q = \neg x \land z.$$

**b) Vẽ mạch thực hiện hàm này bằng các cổng `AND`, `OR`, `NOT`:**

Từ biểu thức $P = (x \land y) \lor (\neg x \land z)$, mạch sử dụng $1$ cổng `NOT`, $2$ cổng `AND` và $1$ cổng `OR`:
- Cổng `NOT`: nhận $x \to$ đầu ra $\neg x$.
- Cổng `AND_1`: nhận $x$ và $y \to$ đầu ra $x \land y$.
- Cổng `AND_2`: nhận $\neg x$ và $z \to$ đầu ra $\neg x \land z$.
- Cổng `OR`: nhận đầu ra của `AND_1` và `AND_2` $\to$ đầu ra $f(x, y, z)$.

```text
x --+-----------[AND_1]--+
    |             ^      |
    +---[NOT]--+  |      +---[OR] ---> f(x,y,z)
               |  |      |    ^
y -------------+--+      |    |
               |         |    |
               +---[AND_2]----+
                     ^
z -------------------+
```

---

### Câu 4 (2đ)

#### 1. Đề bài
Cho vành các đa thức hệ số thực $\mathbb{R}[x]$ và ideal $I = \{(x^2 + 1)p(x) \mid p(x) \in \mathbb{R}[x]\}$. Hãy mô tả vành thương $\mathbb{R}[x]/I$.

#### 2. Kiến thức sử dụng
- **Vành thương $R/I$ (Bài giảng `B12`, `B14`):** Tập các lớp ghép $R/I = \{f + I \mid f \in R\}$ cùng hai phép toán:
  $$(f + I) + (g + I) = (f + g) + I, \qquad (f + I)(g + I) = (fg) + I.$$
- **Phép chia có dư trên $\mathbb{R}[x]$ và Định lý đồng cấu vành (Bài giảng `B12`, `B13`):**
  - Mọi đa thức $f(x) \in \mathbb{R}[x]$ chia cho $x^2 + 1$ được thương và dư có bậc $< 2$, tức dạng $a + bx$ ($a, b \in \mathbb{R}$).
  - Nếu $\varphi: R \to S$ là toàn cấu vành thì $R/\ker(\varphi) \cong S$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** "Mô tả vành thương $\mathbb{R}[x]/\langle x^2 + 1 \rangle$" — cần mô tả trọn vẹn cả **tập phần tử phân biệt**, **hai phép toán cộng và nhân** trên dạng chuẩn tắc $(a + bx) + I$, và **cấu trúc đại số đẳng cấu với trường số phức $\mathbb{C}$**.
- **Hướng tư duy:**
  1. Dùng phép chia có dư trên $\mathbb{R}[x]$ chứng minh mọi phần tử của $\mathbb{R}[x]/I$ đều viết duy nhất dưới dạng $(a + bx) + I$ với $a, b \in \mathbb{R}$ (tương ứng $1-1$ với cặp $(a, b) \in \mathbb{R}^2$);
  2. Viết rõ công thức cộng và nhân hai phần tử $((a + bx) + I)$ và $((c + dx) + I)$ rồi rút gọn $x^2 + I = -1 + I$;
  3. Dùng Định lý đồng cấu vành chứng minh $\mathbb{R}[x]/I \cong \mathbb{C}$, từ đó kết luận vành thương này là một **trường** đẳng cấu với trường số phức $\mathbb{C}$.
- **Lỗi dễ mất điểm:** Chỉ ghi $\mathbb{R}[x]/I \cong \mathbb{C}$ mà không mô tả rõ các phần tử $(a + bx) + I$ (chứng minh tính duy nhất của $a, b$) và quy tắc hai phép toán trên vành thương; hoặc khi chứng minh đẳng cấu với $\mathbb{C}$ quên chứng minh $\ker(\varphi) = I$.

#### 4. Lời giải chuẩn tự luận

**1. Mô tả tập hợp các phần tử phân biệt của vành thương $\mathbb{R}[x]/I$:**

Theo định nghĩa, $\mathbb{R}[x]/I = \{f(x) + I \mid f(x) \in \mathbb{R}[x]\}$, trong đó $I = \langle x^2 + 1 \rangle$.
Xét phần tử bất kỳ $f(x) + I \in \mathbb{R}[x]/I$. Thực hiện phép chia có dư đa thức $f(x)$ cho $x^2 + 1$ trên $\mathbb{R}[x]$, tồn tại duy nhất hai đa thức $q(x), r(x) \in \mathbb{R}[x]$ sao cho:
$$f(x) = q(x)(x^2 + 1) + r(x), \quad \text{với } r(x) = 0 \text{ hoặc } \deg(r) < 2.$$
Vì $\deg(r) < 2$ (hoặc $r = 0$), ta viết được $r(x) = a + bx$ với $a, b \in \mathbb{R}$. Do $f(x) - (a + bx) = q(x)(x^2 + 1) \in I$, ta có:
$$f(x) + I = (a + bx) + I.$$

*Tính duy nhất của biểu diễn:* Giả sử $(a_1 + b_1 x) + I = (a_2 + b_2 x) + I$ với $a_1, b_1, a_2, b_2 \in \mathbb{R}$. Khi đó $(a_1 - a_2) + (b_1 - b_2)x \in I$, nên tồn tại $h(x) \in \mathbb{R}[x]$ sao cho $(a_1 - a_2) + (b_1 - b_2)x = h(x)(x^2 + 1)$. Nếu $h(x) \neq 0$ thì vế phải có bậc $\ge 2$, trong khi vế trái bằng $0$ hoặc có bậc $\le 1$ (mâu thuẫn). Do đó $h(x) = 0$, suy ra $a_1 = a_2$ và $b_1 = b_2$.

Vậy vành thương $\mathbb{R}[x]/I$ được mô tả chính xác dưới dạng tập các lớp phân biệt:
$$\mathbb{R}[x]/I = \big\{(a + bx) + I \;\big|\; a, b \in \mathbb{R}\big\}.$$

**2. Mô tả hai phép toán trên $\mathbb{R}[x]/I$:**

Xét hai phần tử bất kỳ $u = (a + bx) + I$ và $v = (c + dx) + I$ ($a, b, c, d \in \mathbb{R}$). Lưu ý rằng vì $x^2 + 1 \in I$ nên trong vành thương ta có $x^2 + I = -1 + I$:
- **Phép cộng:**
  $$u + v = \big((a + c) + (b + d)x\big) + I.$$
- **Phép nhân:**
  $$\begin{aligned}
  u \cdot v &= (a + bx)(c + dx) + I \\
            &= \big(ac + (ad + bc)x + bd x^2\big) + I \\
            &= \big((ac - bd) + (ad + bc)x + bd(x^2 + 1)\big) + I \\
            &= \big((ac - bd) + (ad + bc)x\big) + I.
  \end{aligned}$$
- **Phần tử không:** $0 + I$; **phần tử đơn vị:** $1 + I$.

**3. Cấu trúc đẳng cấu với trường số phức $\mathbb{C}$:**

Xét ánh xạ $\varphi: \mathbb{R}[x] \to \mathbb{C}$ định nghĩa bởi $\varphi(f(x)) = f(i)$ (với $i^2 = -1$).
- Với mọi $f, g \in \mathbb{R}[x]$, $\varphi(f + g) = (f + g)(i) = f(i) + g(i) = \varphi(f) + \varphi(g)$, $\varphi(fg) = (fg)(i) = f(i)g(i) = \varphi(f)\varphi(g)$ và $\varphi(1) = 1$, nên $\varphi$ là đồng cấu vành.
- Với mọi số phức $a + bi \in \mathbb{C}$ ($a, b \in \mathbb{R}$), chọn $f(x) = a + bx \in \mathbb{R}[x]$ ta có $\varphi(a + bx) = a + bi$, nên $\varphi$ là toàn ánh ($\operatorname{Im}(\varphi) = \mathbb{C}$).
- Tìm hạt nhân $\ker(\varphi)$: nếu $f \in \ker(\varphi)$, chia $f(x) = q(x)(x^2 + 1) + (a + bx)$ và thay $x = i$ được $0 = f(i) = a + bi$. Vì $a, b \in \mathbb{R}$ nên $a = b = 0$, tức $f(x) = q(x)(x^2 + 1) \in I$. Ngược lại mọi $f \in I$ đều có $f(i) = 0$. Do đó $\ker(\varphi) = I$.

Áp dụng **Định lý đồng cấu vành**, ta thu được:
$$\mathbb{R}[x]/I \cong \mathbb{C}.$$
Như vậy $\mathbb{R}[x]/I$ là một **trường**, đẳng cấu với trường số phức $\mathbb{C}$ thông qua tương ứng $(a + bx) + I \leftrightarrow a + bi$ (trong đó lớp $x + I$ đóng vai trò đơn vị ảo $i$).

---

### Câu 5 (1đ)

#### 1. Đề bài
Chứng minh mọi đồng cấu dàn đều là ánh xạ tăng.

#### 2. Kiến thức sử dụng
- **Định nghĩa đồng cấu dàn (Bài giảng `B17`):** Ánh xạ $f: (L_1, \wedge_1, \vee_1) \to (L_2, \wedge_2, \vee_2)$ giữa hai dàn là đồng cấu dàn nếu với mọi $a, b \in L_1$:
  $$f(a \wedge_1 b) = f(a) \wedge_2 f(b) \qquad \text{và} \qquad f(a \vee_1 b) = f(a) \vee_2 f(b).$$
- **Ánh xạ tăng (bảo toàn thứ tự) và mối liên hệ thứ tự – phép toán dàn (Bài giảng `B16`, `B17`):**
  - Ánh xạ $f: (L_1, \le_1) \to (L_2, \le_2)$ là *ánh xạ tăng* (đơn điệu tăng) nếu với mọi $a, b \in L_1$, $a \le_1 b \implies f(a) \le_2 f(b)$.
  - Trong mọi dàn $(L, \wedge, \vee)$ với thứ tự cảm sinh $\le$: $a \le b \iff a \wedge b = a \iff a \vee b = b$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu chứng minh tính chất cơ bản $1$ điểm của đồng cấu dàn.
- **Hướng tư duy:** Không được nhầm với đẳng cấu dàn (ở đây chỉ có đồng cấu nên chỉ suy ra một chiều $a \le_1 b \implies f(a) \le_2 f(b)$, đó chính xác là định nghĩa *ánh xạ tăng*). Dùng trực tiếp tương đương $a \le_1 b \iff a \wedge_1 b = a$ (cũng nên nhắc lại chứng minh ngắn tương đương này để lời giải thật chặt chẽ), sau đó tác động $f$ lên hai vế.
- **Lỗi dễ mất điểm:** Không nêu rõ định nghĩa ánh xạ tăng; hoặc viết nhầm thành tương đương hai chiều (đồng cấu không nhất thiết đơn ánh nên chiều đảo sai).

#### 4. Lời giải chuẩn tự luận

Cho hai dàn $(L_1, \wedge_1, \vee_1)$ và $(L_2, \wedge_2, \vee_2)$ với các quan hệ thứ tự cảm sinh lần lượt là $\le_1$ và $\le_2$.
Giả sử $f: L_1 \to L_2$ là một đồng cấu dàn, tức là với mọi $x, y \in L_1$:
$$f(x \wedge_1 y) = f(x) \wedge_2 f(y) \qquad \text{và} \qquad f(x \vee_1 y) = f(x) \vee_2 f(y).$$

Ta cần chứng minh $f$ là ánh xạ tăng, tức là với mọi $a, b \in L_1$, nếu $a \le_1 b$ thì $f(a) \le_2 f(b)$.

*Chứng minh:*
Giả sử $a, b \in L_1$ thỏa mãn $a \le_1 b$.
- Khi đó $a$ là chặn dưới chung của $\{a, b\}$ (vì $a \le_1 a$ và $a \le_1 b$), và mọi chặn dưới chung $c$ của $\{a, b\}$ đều thỏa $c \le_1 a$, nên chặn dưới lớn nhất là:
  $$a \wedge_1 b = \inf\{a, b\} = a.$$
- Tác động ánh xạ $f$ lên hai vế của đẳng thức $a \wedge_1 b = a$ và sử dụng tính chất đồng cấu dàn của $f$:
  $$f(a) = f(a \wedge_1 b) = f(a) \wedge_2 f(b).$$
- Mặt khác, trong dàn $L_2$, theo định nghĩa $f(a) \wedge_2 f(b) = \inf\{f(a), f(b)\}$ là chặn dưới của $f(b)$, nên $f(a) \wedge_2 f(b) \le_2 f(b)$.
- Thay $f(a) \wedge_2 f(b) = f(a)$ vào bất đẳng thức trên, ta thu được:
  $$f(a) \le_2 f(b).$$

Vậy với mọi $a, b \in L_1$, $a \le_1 b \implies f(a) \le_2 f(b)$, chứng tỏ mọi đồng cấu dàn đều là ánh xạ tăng.

---

## Đề 2 — Kỳ 20191 (`DSDC_CK_20191_K63.pdf`)

### Câu 1

#### 1. Đề bài
Chứng minh tập hợp $X$ dưới đây cùng hai phép toán cộng và nhân thông thường là một trường:
$$X = \{a + b\sqrt[3]{7} + c\sqrt[3]{49} \mid a, b, c \in \mathbb{Q}\}.$$

#### 2. Kiến thức sử dụng
- **Định nghĩa trường và tiêu chuẩn trường con (Bài giảng `B12`):** Cho $(F, +, \cdot)$ là một trường (ở đây $F = \mathbb{R}$). Tập con $X \subseteq \mathbb{R}$ là một trường con (và do đó bản thân $(X, +, \cdot)$ là một trường) nếu:
  1. $X$ chứa $0$ và $1$ ($1 \neq 0$);
  2. $X$ đóng dưới phép cộng và phép lấy phần tử đối ($\forall u, v \in X,\ u + v \in X,\ -u \in X$);
  3. $X$ đóng dưới phép nhân ($\forall u, v \in X,\ u \cdot v \in X$);
  4. Mọi phần tử khác $0$ của $X$ đều có phần tử nghịch đảo nằm trong $X$ ($\forall u \in X \setminus \{0\},\ u^{-1} \in X$).
- **Tính độc lập tuyến tính của $\{1, \sqrt[3]{7}, \sqrt[3]{49}\}$ trên $\mathbb{Q}$ (và phương pháp xuống thang chia hết cho $7$):** Dùng để chứng minh mẫu số hữu tỉ của nghịch đảo luôn khác $0$ khi $a, b, c$ không đồng thời bằng $0$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chứng minh tập hợp mở rộng trường bậc $3$ $\mathbb{Q}(\sqrt[3]{7})$ với các phép toán thông thường của $\mathbb{R}$ là một trường.
- **Hướng tư duy:**
  1. Vì $X \subseteq \mathbb{R}$ kế thừa sẵn các tính chất giao hoán, kết hợp, phân phối của phép cộng và nhân số thực, ta chỉ cần kiểm tra tiêu chuẩn trường con: chứa $0, 1$, đóng cộng, đóng phần tử đối, đóng nhân (sử dụng $(\sqrt[3]{7})^3 = 7$, $\sqrt[3]{7}\cdot\sqrt[3]{49} = 7$, $(\sqrt[3]{49})^2 = 7\sqrt[3]{7}$), và đóng nghịch đảo cho $u = a + b\sqrt[3]{7} + c\sqrt[3]{49} \neq 0$.
  2. Để tìm nghịch đảo $u^{-1} \in X$: đặt $\alpha = \sqrt[3]{7}$ ($\alpha^3 = 7$), nhân cả tử và mẫu (hoặc giải hệ phương trình $(a + b\alpha + c\alpha^2)(x + y\alpha + z\alpha^2) = 1$) để ra công thức Cramer:
     $$x = \frac{a^2 - 7bc}{D}, \quad y = \frac{7c^2 - ab}{D}, \quad z = \frac{b^2 - ac}{D}, \quad \text{với } D = a^3 + 7b^3 + 49c^3 - 21abc.$$
  3. **Bắt buộc chứng minh $D \neq 0$** khi $(a, b, c) \neq (0, 0, 0)$ (sử dụng $D = (a + b\alpha + c\alpha^2)\big((a^2 - 7bc) + (7c^2 - ab)\alpha + (b^2 - ac)\alpha^2\big)$ và phép xuống thang chia hết cho $7$ trên $\mathbb{Z}$, vì $D = 0 \implies a^3 + 7b^3 + 49c^3 = 21abc$ quy đồng về số nguyên $\implies 7 \mid a \implies 7 \mid b \implies 7 \mid c$).
- **Lỗi dễ mất điểm:** Quên chứng minh $D = a^3 + 7b^3 + 49c^3 - 21abc \neq 0$ khi $(a, b, c) \neq (0, 0, 0)$; hoặc viết công thức nghịch đảo xong không kiểm tra ngược lại tích $u \cdot u^{-1} = 1$.

#### 4. Lời giải chuẩn tự luận

Đặt $\alpha = \sqrt[3]{7}$, khi đó $\alpha^2 = \sqrt[3]{49}$ và $\alpha^3 = 7$. Tập hợp $X$ viết lại thành:
$$X = \{a + b\alpha + c\alpha^2 \mid a, b, c \in \mathbb{Q}\} \subseteq \mathbb{R}.$$
Vì $X$ là tập con của trường số thực $(\mathbb{R}, +, \cdot)$, nên hai phép toán cộng và nhân thông thường trên $X$ tự động kế thừa tính kết hợp, tính giao hoán và tính phân phối của phép nhân đối với phép cộng. Do đó để chứng minh $(X, +, \cdot)$ là một trường, ta kiểm tra các điều kiện của một trường con của $\mathbb{R}$:

**1. Chứa phần tử không và phần tử đơn vị ($1 \neq 0$):**
- $0 = 0 + 0\alpha + 0\alpha^2 \in X$ (vì $0 \in \mathbb{Q}$).
- $1 = 1 + 0\alpha + 0\alpha^2 \in X$ (vì $1 \in \mathbb{Q}$), và $1 \neq 0$.

**2. Tính đóng dưới phép cộng và phép lấy phần tử đối:**
Xét hai phần tử bất kỳ $u = a + b\alpha + c\alpha^2 \in X$ và $v = a' + b'\alpha + c'\alpha^2 \in X$ ($a, b, c, a', b', c' \in \mathbb{Q}$):
- $u + v = (a + a') + (b + b')\alpha + (c + c')\alpha^2 \in X$ (vì $a + a', b + b', c + c' \in \mathbb{Q}$).
- $-u = (-a) + (-b)\alpha + (-c)\alpha^2 \in X$ (vì $-a, -b, -c \in \mathbb{Q}$).

**3. Tính đóng dưới phép nhân:**
Thực hiện phép nhân $u \cdot v$ và thay $\alpha^3 = 7$, $\alpha^4 = 7\alpha$:
$$\begin{aligned}
u \cdot v &= (a + b\alpha + c\alpha^2)(a' + b'\alpha + c'\alpha^2) \\
          &= aa' + (ab' + ba')\alpha + (ac' + bb' + ca')\alpha^2 + (bc' + cb')\alpha^3 + cc'\alpha^4 \\
          &= (aa' + 7bc' + 7cb') + (ab' + ba' + 7cc')\alpha + (ac' + bb' + ca')\alpha^2.
\end{aligned}$$
Vì $a, b, c, a', b', c' \in \mathbb{Q}$ nên cả $3$ hệ số $(aa' + 7bc' + 7cb')$, $(ab' + ba' + 7cc')$, $(ac' + bb' + ca')$ đều thuộc $\mathbb{Q}$. Suy ra $u \cdot v \in X$.

**4. Sự tồn tại nghịch đảo của mọi phần tử khác $0$:**
Giả sử $u = a + b\alpha + c\alpha^2 \in X \setminus \{0\}$. Khi đó $a, b, c \in \mathbb{Q}$ không đồng thời bằng $0$.
Ta tìm $v = x + y\alpha + z\alpha^2 \in X$ sao cho $u \cdot v = 1$. Từ công thức tích ở bước $3$ (với $(a', b', c') = (x, y, z)$), xét biểu thức liên hợp bậc $2$:
$$w = (a^2 - 7bc) + (7c^2 - ab)\alpha + (b^2 - ac)\alpha^2.$$
Vì $a, b, c \in \mathbb{Q}$ nên $w \in X$. Ta tính trực tiếp tích $u \cdot w$:
$$\begin{aligned}
u \cdot w &= \big[a(a^2 - 7bc) + 7b(b^2 - ac) + 7c(7c^2 - ab)\big] \\
          &\quad + \big[a(7c^2 - ab) + b(a^2 - 7bc) + 7c(b^2 - ac)\big]\alpha \\
          &\quad + \big[a(b^2 - ac) + b(7c^2 - ab) + c(a^2 - 7bc)\big]\alpha^2.
\end{aligned}$$
Rút gọn các hệ số của $\alpha$ và $\alpha^2$:
- Hệ số của $\alpha$: $7ac^2 - a^2b + a^2b - 7b^2c + 7b^2c - 7ac^2 = 0$.
- Hệ số của $\alpha^2$: $ab^2 - a^2c + 7bc^2 - ab^2 + a^2c - 7bc^2 = 0$.
- Hệ số tự do: $D = a^3 + 7b^3 + 49c^3 - 21abc$.

Vậy $u \cdot w = D$.

*Chứng minh $D \neq 0$:*
Giả sử phản chứng rằng $D = a^3 + 7b^3 + 49c^3 - 21abc = 0$.
Vì $a, b, c \in \mathbb{Q}$ không đồng thời bằng $0$, gọi $M > 0$ là mẫu số chung dương của $a, b, c$. Nhân hai vế phương trình $D = 0$ với $M^3$ và đặt $p = Ma, q = Mb, r = Mc \in \mathbb{Z}$, ta được bộ ba số nguyên $(p, q, r) \neq (0, 0, 0)$ thỏa mãn:
$$p^3 + 7q^3 + 49r^3 = 21pqr.$$
Chia cả hai vế cho ước chung lớn nhất $\gcd(p, q, r)^3$ nếu cần, ta có thể giả sử thêm $\gcd(p, q, r) = 1$.
- Từ $p^3 = 21pqr - 7q^3 - 49r^3 = 7(3pqr - q^3 - 7r^3)$, suy ra $7 \mid p^3$. Vì $7$ là số nguyên tố nên $7 \mid p$. Đặt $p = 7p_1$ với $p_1 \in \mathbb{Z}$.
- Thay $p = 7p_1$ vào phương trình: $343p_1^3 + 7q^3 + 49r^3 = 147p_1 q r$. Chia hai vế cho $7$ được:
  $$49p_1^3 + q^3 + 7r^3 = 21 p_1 q r \implies q^3 = 7(3 p_1 q r - 7p_1^3 - r^3).$$
  Suy ra $7 \mid q^3 \implies 7 \mid q$. Đặt $q = 7q_1$ với $q_1 \in \mathbb{Z}$.
- Thay $q = 7q_1$ vào phương trình trên: $49p_1^3 + 343q_1^3 + 7r^3 = 147 p_1 q_1 r$. Chia hai vế cho $7$ được:
  $$7p_1^3 + 49q_1^3 + r^3 = 21 p_1 q_1 r \implies r^3 = 7(3 p_1 q_1 r - p_1^3 - 7q_1^3).$$
  Suy ra $7 \mid r^3 \implies 7 \mid r$.
Như vậy $7$ là ước chung của cả $p, q, r$, mâu thuẫn với $\gcd(p, q, r) = 1$. Vậy $D \neq 0$.

Do $D \in \mathbb{Q} \setminus \{0\}$, chia hai vế của $u \cdot w = D$ cho $D$ ta được:
$$u^{-1} = \frac{1}{D} w = \frac{a^2 - 7bc}{D} + \frac{7c^2 - ab}{D}\alpha + \frac{b^2 - ac}{D}\alpha^2.$$
Vì $a, b, c, D \in \mathbb{Q}$ ($D \neq 0$) nên cả ba hệ số đều thuộc $\mathbb{Q}$, tức là $u^{-1} \in X$ và $u \cdot u^{-1} = u^{-1} \cdot u = 1$.

**Kết luận:** $(X, +, \cdot)$ thỏa mãn đầy đủ các tiên đề của một trường.

---

### Câu 2

#### 1. Đề bài
Chứng minh trong nửa nhóm hữu hạn luôn tồn tại phần tử lũy đẳng.

#### 2. Kiến thức sử dụng
- **Nửa nhóm (Bài giảng `B6`):** Tập hợp khác rỗng $S$ trang bị phép toán hai ngôi kết hợp ($a(bc) = (ab)c$ với mọi $a, b, c \in S$). Nhờ tính kết hợp, lũy thừa nguyên dương $a^n$ ($n \in \mathbb{N}^*$) được xác định duy nhất và thỏa $a^m a^n = a^{m+n}$, $(a^m)^n = a^{mn}$.
- **Phần tử lũy đẳng (Bài giảng `B5`, `B6`):** Phần tử $e \in S$ được gọi là *phần tử lũy đẳng* nếu $e^2 = e$ (tức $e \cdot e = e$).
- **Nguyên lý Dirichlet (Bài giảng `B2`):** Một dãy vô hạn các phần tử lấy giá trị trong một tập hữu hạn $S$ phải có ít nhất hai chỉ số phân biệt nhận cùng một giá trị.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài chứng minh định lý kinh điển trong nửa nhóm hữu hạn.
- **Hướng tư duy:**
  1. Lấy một phần tử $a \in S$ bất kỳ ($S \neq \emptyset$) và xét dãy vô hạn các lũy thừa $a^1, a^2, a^3, \dots \in S$.
  2. Vì $S$ hữu hạn (giả sử $|S| = n$), theo nguyên lý Dirichlet, tồn tại hai số nguyên dương $i < j$ sao cho $a^i = a^j$.
  3. Đặt $d = j - i \ge 1$, suy ra $a^i = a^{i+d}$. Bằng quy nạp (hoặc nhân thêm $a^d$ nhiều lần), ta chứng minh được $a^i = a^{i + kd}$ với mọi $k \in \mathbb{N}$, và tổng quát $a^m = a^{m + kd}$ với mọi $m \ge i, k \ge 0$.
  4. Chọn bội số $m = id$ (hiển nhiên $m \ge i$ vì $d \ge 1$) hoặc chọn $e = a^{id}$: khi đó $e^2 = a^{2id} = a^{id + id} = a^{id} = e$!
- **Lỗi dễ mất điểm:** Không chứng minh bước trung gian $a^m = a^{m + kd}$ (viết nhảy cóc từ $a^i = a^{i+d}$ suy thẳng ra $e = a^{id}$ là lũy đẳng); hoặc giả sử $S$ có phần tử đơn vị hay nghịch đảo (nửa nhóm không bắt buộc có đơn vị hay nghịch đảo!).

#### 4. Lời giải chuẩn tự luận

Cho $(S, \cdot)$ là một nửa nhóm hữu hạn (nên $S \neq \emptyset$ và phép toán trên $S$ có tính kết hợp).

**Bước 1: Tìm hai lũy thừa bằng nhau của một phần tử:**
Lấy một phần tử bất kỳ $a \in S$. Xét dãy vô hạn các lũy thừa nguyên dương của $a$:
$$a^1,\; a^2,\; a^3,\; \dots,\; a^{n+1}, \quad \text{với } n = |S| \ge 1.$$
Vì có $n + 1$ phần tử $a^1, \dots, a^{n+1}$ đều thuộc tập $S$ chỉ gồm $n$ phần tử, theo nguyên lý Dirichlet tồn tại ít nhất hai chỉ số $i, j \in \{1, 2, \dots, n + 1\}$ với $i < j$ sao cho:
$$a^i = a^j.$$

**Bước 2: Thiết lập tính tuần hoàn của dãy lũy thừa kể từ chỉ số $i$:**
Đặt $d = j - i \ge 1$, ta có $a^i = a^{i+d}$.
Ta chứng minh bằng quy nạp theo $k \in \mathbb{N}$ rằng:
$$a^{i + kd} = a^i \quad \forall k \ge 0.$$
- Với $k = 0$: $a^{i + 0} = a^i$ (hiển nhiên đúng).
- Giả sử đúng với $k$, tức $a^{i+kd} = a^i$. Khi đó với $k + 1$, nhờ tính kết hợp của phép toán trong nửa nhóm:
  $$a^{i + (k+1)d} = a^{(i + kd) + d} = a^{i + kd} \cdot a^d = a^i \cdot a^d = a^{i + d} = a^i.$$
Vậy $a^{i + kd} = a^i$ đúng với mọi $k \in \mathbb{N}$.

Từ đó, với mọi số nguyên $m \ge i$ (viết $m = i + r$ với $r \ge 0$) và mọi $k \in \mathbb{N}$, ta có:
$$a^{m + kd} = a^{(i + kd) + r} = a^{i + kd} \cdot a^r = a^i \cdot a^r = a^{i + r} = a^m.$$

**Bước 3: Chỉ ra phần tử lũy đẳng:**
Chọn số nguyên dương $m = id$. Vì $d \ge 1$ nên $m = id \ge i$. Đặt:
$$e = a^{id} \in S.$$
Khi đó, bình phương của $e$ là:
$$e^2 = e \cdot e = a^{id} \cdot a^{id} = a^{id + id}.$$
Áp dụng đẳng thức $a^{m + kd} = a^m$ với $m = id \ge i$ và $k = i \in \mathbb{N}$, ta thu được:
$$e^2 = a^{id + id} = a^{id} = e.$$

Vậy $e = a^{id}$ là một phần tử lũy đẳng trong nửa nhóm $S$. (Điều phải chứng minh).

---

### Câu 3

#### 1. Đề bài
Cho hai đa thức $p = x^3 + 2x^2 + 4x + 3$, $q = 2x + 1$.
a) Xác định thương và phần dư trong phép chia $p$ cho $q$ trên $\mathbb{Z}_5[x]$.
b) Tìm tất cả các phần tử nghịch đảo của $q$ trên vành $\mathbb{Z}_4[x]$.
c) Mô tả vành thương $\mathbb{Z}_3[x]/(q)$ (phần tử của vành, phép toán trên vành).

#### 2. Kiến thức sử dụng
- **Phép chia có dư đa thức trên trường $\mathbb{Z}_5$ (Bài giảng `B13`):** Chia đa thức theo hệ số trong $\mathbb{Z}_5$; lưu ý trong $\mathbb{Z}_5$, nghịch đảo của hệ số cao nhất $2$ là $2^{-1} = 3$ (vì $2 \cdot 3 = 6 \equiv 1 \pmod 5$).
- **Phần tử khả nghịch và tính duy nhất của nghịch đảo trong vành có đơn vị (Bài giảng `B12`, `B13`):** Trong mọi vành có đơn vị $R$, nếu một phần tử $q \in R$ có phần tử nghịch đảo thì phần tử nghịch đảo đó là **duy nhất** (nếu $qb = 1$ và $cq = 1$ thì $c = c(qb) = (cq)b = b$). Trên vành có ước của $0$ như $\mathbb{Z}_4$, một đa thức bậc $\ge 1$ vẫn có thể khả nghịch nếu hệ số bậc cao nhất là phần tử lũy linh (ở đây $2^2 \equiv 0 \pmod 4$!).
- **Vành thương $F[x]/(q)$ (Bài giảng `B12`, `B14`):** Với $q \in \mathbb{Z}_3[x]$ bậc $1$, mọi lớp ghép đều có đại diện duy nhất bậc $< 1$ (tức là các hằng số $0, 1, 2 \in \mathbb{Z}_3$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Ba câu hỏi khảo sát cùng cặp đa thức $(p, q)$ trên ba vành hệ số khác nhau: $\mathbb{Z}_5$, $\mathbb{Z}_4$ (vành không nguyên!) và $\mathbb{Z}_3$.
- **Hướng tư duy:**
  - Ý (a): Đặt phép chia đa thức $x^3 + 2x^2 + 4x + 3$ cho $2x + 1$ trên $\mathbb{Z}_5[x]$ rõ từng bước rút gọn hệ số (mỗi bước nhân $2x + 1$ với $c = \text{hệ số đầu} \cdot 3 \bmod 5$). Kiểm tra lại $p = (2x + 1)(3x^2 + 2x + 1) + 2$ trên $\mathbb{Z}_5[x]$.
  - Ý (b): Đây là câu bẫy hay gặp! Trên trường thì đa thức bậc $\ge 1$ không thể khả nghịch, nhưng $\mathbb{Z}_4$ có phần tử lũy linh $2$ ($2^2 = 0 \pmod 4$). Tính trực tiếp $(2x + 1)(2x + 1) = 4x^2 + 4x + 1 \equiv 1 \pmod 4$! Do đó $2x + 1$ chính là một phần tử nghịch đảo của $q$ trên $\mathbb{Z}_4[x]$; đồng thời vì $\mathbb{Z}_4[x]$ là vành có đơn vị $1$, nghịch đảo nếu có phải **duy nhất**, nên tập tất cả nghịch đảo chỉ gồm đúng $1$ phần tử là $2x + 1$.
  - Ý (c): Trên $\mathbb{Z}_3[x]$, $\deg(q) = 1$, nên mọi đa thức chia cho $q = 2x + 1$ cho dư có bậc $< 1$ (tức thuộc $\{0, 1, 2\}$). Chứng minh $3$ lớp $\overline{0} = 0+(q)$, $\overline{1} = 1+(q)$, $\overline{2} = 2+(q)$ phân biệt, rồi lập cả **bảng cộng** và **bảng nhân** của vành thương $\mathbb{Z}_3[x]/(q)$ (thể hiện đẳng cấu với trường $\mathbb{Z}_3$).
- **Lỗi dễ mất điểm:** Ở ý (a) tính nhầm phép trừ modulo $5$; ở ý (b) kết luận vội vàng "không có nghịch đảo vì $\deg(q) = 1$" hoặc không chứng minh tính *duy nhất* để trả lời chữ *"tất cả"*; ở ý (c) quên lập bảng hoặc viết công thức cộng/nhân thiếu chi tiết.

#### 4. Lời giải chuẩn tự luận

**a) Xác định thương và phần dư trong phép chia $p$ cho $q$ trên $\mathbb{Z}_5[x]$:**

Trong trường $\mathbb{Z}_5 = \{0, 1, 2, 3, 4\}$, phần tử nghịch đảo của $2$ là $2^{-1} = 3$ (vì $2 \cdot 3 = 6 \equiv 1 \pmod 5$).
Thực hiện phép chia có dư đa thức $p(x) = x^3 + 2x^2 + 4x + 3$ cho $q(x) = 2x + 1$ trên $\mathbb{Z}_5[x]$:

- **Bước 1 (khử $x^3$):** Hệ số của $x^2$ trong thương là $1 \cdot 2^{-1} = 3 \in \mathbb{Z}_5$.
  Lấy $p(x) - 3x^2(2x + 1) = (x^3 + 2x^2 + 4x + 3) - (6x^3 + 3x^2) = (x^3 + 2x^2 + 4x + 3) - (x^3 + 3x^2) = -x^2 + 4x + 3 = 4x^2 + 4x + 3$ (vì $-1 \equiv 4 \pmod 5$).
- **Bước 2 (khử $4x^2$):** Hệ số của $x$ trong thương là $4 \cdot 2^{-1} = 4 \cdot 3 = 12 \equiv 2 \pmod 5$.
  Lấy $(4x^2 + 4x + 3) - 2x(2x + 1) = (4x^2 + 4x + 3) - (4x^2 + 2x) = 2x + 3$.
- **Bước 3 (khử $2x$):** Hệ số tự do trong thương là $2 \cdot 2^{-1} = 1 \in \mathbb{Z}_5$.
  Lấy $(2x + 3) - 1(2x + 1) = 2$.

Vì đa thức dư $r(x) = 2$ có bậc $0 < \deg(q) = 1$, phép chia dừng lại.
*(Kiểm chứng lại trên $\mathbb{Z}_5[x]$: $(2x + 1)(3x^2 + 2x + 1) + 2 = 6x^3 + (4+3)x^2 + (2+2)x + 1 + 2 = x^3 + 2x^2 + 4x + 3 = p(x)$).*

**Kết luận:** Trên $\mathbb{Z}_5[x]$, thương là **$3x^2 + 2x + 1$** và phần dư là **$2$**.

**b) Tìm tất cả các phần tử nghịch đảo của $q = 2x + 1$ trên vành $\mathbb{Z}_4[x]$:**

Trong vành $\mathbb{Z}_4 = \{0, 1, 2, 3\}$, ta có $4 \equiv 0 \pmod 4$. Thử bình phương đa thức $q = 2x + 1$ trên vành đa thức $\mathbb{Z}_4[x]$:
$$(2x + 1)(2x + 1) = 4x^2 + 4x + 1 = 0 \cdot x^2 + 0 \cdot x + 1 = 1.$$
Như vậy $h(x) = 2x + 1$ là một phần tử nghịch đảo của $q$ trên $\mathbb{Z}_4[x]$.

**Chứng minh tính duy nhất của phần tử nghịch đảo:**
Vì $\mathbb{Z}_4[x]$ là một vành giao hoán có đơn vị $1$, giả sử $h_1, h_2 \in \mathbb{Z}_4[x]$ đều là phần tử nghịch đảo của $q$, nghĩa là $q h_1 = 1$ và $h_2 q = 1$. Khi đó:
$$h_1 = 1 \cdot h_1 = (h_2 q) h_1 = h_2 (q h_1) = h_2 \cdot 1 = h_2.$$
Do đó phần tử nghịch đảo trong $\mathbb{Z}_4[x]$ là duy nhất.

**Kết luận:** Phần tử nghịch đảo duy nhất của $q = 2x + 1$ trên vành $\mathbb{Z}_4[x]$ là **$2x + 1$**.

**c) Mô tả vành thương $\mathbb{Z}_3[x]/(q)$ với $q = 2x + 1$:**

**1. Các phần tử của vành thương $\mathbb{Z}_3[x]/(q)$:**
Vì $\mathbb{Z}_3 = \{0, 1, 2\}$ là một trường và $q(x) = 2x + 1 \in \mathbb{Z}_3[x]$ có bậc $\deg(q) = 1$, theo phép chia có dư trong $\mathbb{Z}_3[x]$, mọi đa thức $f(x) \in \mathbb{Z}_3[x]$ đều biểu diễn duy nhất dưới dạng:
$$f(x) = s(x)(2x + 1) + r, \quad \text{với } r = 0 \text{ hoặc } \deg(r) < 1 \text{ (tức } r \in \mathbb{Z}_3 = \{0, 1, 2\}\text{)}.$$
Khi đó $f(x) - r \in (q)$, nên $f(x) + (q) = r + (q)$.
Hơn nữa, $3$ lớp $0 + (q)$, $1 + (q)$, $2 + (q)$ đôi một phân biệt: nếu $r_1 + (q) = r_2 + (q)$ với $r_1, r_2 \in \{0, 1, 2\}$ thì $r_1 - r_2 = h(x)(2x + 1)$; nếu $r_1 \neq r_2$ thì $h(x) \neq 0$, suy ra $0 = \deg(r_1 - r_2) = \deg(h) + 1 \ge 1$ (vô lý).

Vậy vành thương $\mathbb{Z}_3[x]/(q)$ có đúng **$3$ phần tử phân biệt**:
$$\mathbb{Z}_3[x]/(q) = \big\{\overline{0},\; \overline{1},\; \overline{2}\big\}, \quad \text{trong đó } \overline{r} = r + (2x + 1) \text{ với } r \in \{0, 1, 2\}.$$
*(Lưu ý cách rút gọn bất kỳ lớp $f(x) + (q)$ nào: trong vành thương, $2x + 1 \equiv 0 \pmod{(q)} \implies 2x \equiv -1 \equiv 2 \pmod{(q)} \implies x \equiv 1 \pmod{(q)}$, nên $f(x) + (q) = f(1) + (q)$).*

**2. Các phép toán trên vành thương $\mathbb{Z}_3[x]/(q)$:**
Với $\overline{a} = a + (q)$ và $\overline{b} = b + (q)$ ($a, b \in \mathbb{Z}_3$):
- Phép cộng: $\overline{a} + \overline{b} = ((a + b) \bmod 3) + (q)$.
- Phép nhân: $\overline{a} \cdot \overline{b} = ((ab) \bmod 3) + (q)$.
- Phần tử không: $\overline{0} = 0 + (q)$; phần tử đơn vị: $\overline{1} = 1 + (q)$.

Bảng phép cộng và bảng phép nhân của vành thương $\mathbb{Z}_3[x]/(q)$:

| $+$ | $\overline{0}$ | $\overline{1}$ | $\overline{2}$ |
| :---: | :---: | :---: | :---: |
| **$\overline{0}$** | $\overline{0}$ | $\overline{1}$ | $\overline{2}$ |
| **$\overline{1}$** | $\overline{1}$ | $\overline{2}$ | $\overline{0}$ |
| **$\overline{2}$** | $\overline{2}$ | $\overline{0}$ | $\overline{1}$ |

| $\cdot$ | $\overline{0}$ | $\overline{1}$ | $\overline{2}$ |
| :---: | :---: | :---: | :---: |
| **$\overline{0}$** | $\overline{0}$ | $\overline{0}$ | $\overline{0}$ |
| **$\overline{1}$** | $\overline{0}$ | $\overline{1}$ | $\overline{2}$ |
| **$\overline{2}$** | $\overline{0}$ | $\overline{2}$ | $\overline{1}$ |

**3. Cấu trúc đẳng cấu:** Vành thương $\mathbb{Z}_3[x]/(2x + 1)$ là một **trường** gồm $3$ phần tử, đẳng cấu với trường $\mathbb{Z}_3$.

---

### Câu 4

#### 1. Đề bài
Tìm tất cả các đồng cấu vành từ $\mathbb{Z}_6$ vào $\mathbb{Z}_{10}$.

#### 2. Kiến thức sử dụng
- **Định nghĩa đồng cấu vành (Bài giảng `B12`):**
  - Theo định nghĩa chuẩn trong đại số đại cương tổng quát: ánh xạ $\varphi: R \to S$ là đồng cấu vành nếu bảo toàn phép cộng và phép nhân: $\varphi(x + y) = \varphi(x) + \varphi(y)$ và $\varphi(xy) = \varphi(x)\varphi(y)$ với mọi $x, y \in R$.
  - *Lưu ý đối chiếu Slide `B12` (Trang 10):* Khi xét đồng cấu giữa hai vành có đơn vị (đồng cấu vành có đơn vị), bài giảng `B12` bổ sung điều kiện $\varphi(1_R) = 1_S$. Vì vậy cần trình bày trọn vẹn kết quả theo định nghĩa đồng cấu vành tổng quát (có $2$ đồng cấu) và nêu rõ trường hợp nếu áp đặt điều kiện bảo toàn đơn vị (không có đồng cấu nào).
- **Tính chất ảnh của phần tử sinh trong $\mathbb{Z}_n$:** Mọi phần tử của $\mathbb{Z}_6$ đều là bội của $[1]_6$, nên đồng cấu $\varphi: \mathbb{Z}_6 \to \mathbb{Z}_{10}$ hoàn toàn xác định bởi $a = \varphi([1]_6)$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm toàn bộ đồng cấu vành $\varphi: \mathbb{Z}_m \to \mathbb{Z}_n$.
- **Hướng tư duy:**
  1. Đặt $\varphi([1]_6) = [a]_{10}$ với $a \in \{0, 1, \dots, 9\}$.
  2. Dùng tính chất đồng cấu cộng: $[0]_{10} = \varphi([0]_6) = \varphi(6 \cdot [1]_6) = 6 \cdot [a]_{10} = [6a]_{10} \implies 10 \mid 6a \implies 5 \mid a \implies a \in \{0, 5\}$.
  3. Dùng tính chất đồng cấu nhân: $\varphi([1]_6 \cdot [1]_6) = \varphi([1]_6)\varphi([1]_6) \implies [a]_{10} = [a^2]_{10} \implies 10 \mid a(a - 1)$. Thử cả $a = 0$ ($10 \mid 0$) và $a = 5$ ($10 \mid 20$) đều thỏa mãn!
  4. **Kiểm tra điều kiện đủ (bắt buộc!):** Với từng ứng viên $\varphi_0([x]_6) = [0]_{10}$ và $\varphi_5([x]_6) = [5x]_{10}$, chứng minh tính xác định tốt (nếu $[x]_6 = [y]_6 \implies 6 \mid (x-y) \implies 10 \mid 5(x-y)$) và kiểm tra bảo toàn phép cộng, phép nhân.
  5. Bổ sung chú thích về quy ước đồng cấu vành có đơn vị $\varphi([1]_6) = [1]_{10}$ trong Slide `B12`: khi đó $a = 1$ không thỏa $5 \mid a$, nên không tồn tại đồng cấu vành bảo toàn đơn vị.
- **Lỗi dễ mất điểm:** Quên kiểm tra **tính xác định tốt** của $\varphi_5([x]_6) = [5x]_{10}$; quên kiểm tra điều kiện nhân $a^2 \equiv a \pmod{10}$ (mà chỉ tìm đồng cấu nhóm cộng); hoặc chỉ trả lời $0$ hay chỉ trả lời $2$ mà không làm rõ hai quy ước đồng cấu vành (có/không bảo toàn đơn vị $1$).

#### 4. Lời giải chuẩn tự luận

Ký hiệu $[x]_6$ là lớp đồng dư của $x$ trong $\mathbb{Z}_6$ và $[y]_{10}$ là lớp đồng dư của $y$ trong $\mathbb{Z}_{10}$.

**Phần 1: Xét đồng cấu vành theo điều kiện bảo toàn phép cộng và phép nhân ($\varphi(x+y)=\varphi(x)+\varphi(y)$ và $\varphi(xy)=\varphi(x)\varphi(y)$):**

- **Điều kiện cần:**
  Giả sử $\varphi: \mathbb{Z}_6 \to \mathbb{Z}_{10}$ là một đồng cấu vành. Đặt $\varphi([1]_6) = [a]_{10}$ với $a \in \{0, 1, \dots, 9\}$.
  1. Với mọi $[x]_6 \in \mathbb{Z}_6$ (chọn $x \in \{0, 1, \dots, 5\}$), do $[x]_6 = x \cdot [1]_6$ và $\varphi$ bảo toàn phép cộng nên:
     $$\varphi([x]_6) = \varphi(x \cdot [1]_6) = x \cdot \varphi([1]_6) = x \cdot [a]_{10} = [ax]_{10}.$$
  2. Vì $\varphi$ là đồng cấu nhóm cộng nên $\varphi([0]_6) = [0]_{10}$. Mà $[0]_6 = 6 \cdot [1]_6$, suy ra:
     $$[0]_{10} = \varphi(6 \cdot [1]_6) = 6 \cdot [a]_{10} = [6a]_{10} \implies 10 \mid 6a \iff 5 \mid 3a \iff 5 \mid a$$
     (vì $\gcd(5, 3) = 1$). Với $a \in \{0, 1, \dots, 9\}$, điều kiện $5 \mid a$ cho $a \in \{0, 5\}$.
  3. Vì $\varphi$ bảo toàn phép nhân nên $[a]_{10} = \varphi([1]_6) = \varphi([1]_6 \cdot [1]_6) = \varphi([1]_6)\varphi([1]_6) = [a^2]_{10}$, tức là:
     $$a^2 \equiv a \pmod{10}.$$
     Kiểm tra hai giá trị $a \in \{0, 5\}$:
     - Với $a = 0$: $0^2 = 0 \equiv 0 \pmod{10}$ (thỏa mãn).
     - Với $a = 5$: $5^2 = 25 \equiv 5 \pmod{10}$ (thỏa mãn).

- **Điều kiện đủ (kiểm tra cả hai ánh xạ $\varphi_0$ và $\varphi_5$):**
  1. **Xét $\varphi_0: \mathbb{Z}_6 \to \mathbb{Z}_{10}$ với $\varphi_0([x]_6) = [0]_{10}$ (đồng cấu không):**
     - Rõ ràng xác định tốt (không phụ thuộc đại diện $x$).
     - Với mọi $[x]_6, [y]_6 \in \mathbb{Z}_6$:
       $\varphi_0([x]_6 + [y]_6) = [0]_{10} = [0]_{10} + [0]_{10} = \varphi_0([x]_6) + \varphi_0([y]_6)$;
       $\varphi_0([x]_6 [y]_6) = [0]_{10} = [0]_{10} \cdot [0]_{10} = \varphi_0([x]_6)\varphi_0([y]_6)$.
     Vậy $\varphi_0$ là một đồng cấu vành.

  2. **Xét $\varphi_5: \mathbb{Z}_6 \to \mathbb{Z}_{10}$ với $\varphi_5([x]_6) = [5x]_{10}$:**
     - *Kiểm tra tính xác định tốt:* Giả sử $[x]_6 = [y]_6$ trong $\mathbb{Z}_6$. Khi đó $x - y = 6k$ với $k \in \mathbb{Z}$. Suy ra:
       $$5x - 5y = 5(6k) = 30k = 10(3k) \implies 5x \equiv 5y \pmod{10} \implies [5x]_{10} = [5y]_{10}.$$
       Vậy $\varphi_5$ xác định tốt.
     - *Kiểm tra bảo toàn phép cộng:* Với mọi $[x]_6, [y]_6 \in \mathbb{Z}_6$:
       $$\varphi_5([x]_6 + [y]_6) = \varphi_5([x + y]_6) = [5(x + y)]_{10} = [5x + 5y]_{10} = [5x]_{10} + [5y]_{10} = \varphi_5([x]_6) + \varphi_5([y]_6).$$
     - *Kiểm tra bảo toàn phép nhân:* Với mọi $[x]_6, [y]_6 \in \mathbb{Z}_6$:
       $$\varphi_5([x]_6 \cdot [y]_6) = \varphi_5([xy]_6) = [5xy]_{10}.$$
       Mặt khác, $\varphi_5([x]_6)\varphi_5([y]_6) = [5x]_{10}[5y]_{10} = [25xy]_{10}$. Vì $25 \equiv 5 \pmod{10}$ nên $[25xy]_{10} = [5xy]_{10}$. Do đó:
       $$\varphi_5([x]_6 \cdot [y]_6) = \varphi_5([x]_6)\varphi_5([y]_6).$$
     Vậy $\varphi_5$ là một đồng cấu vành (cụ thể: $\varphi_5([0]_6) = \varphi_5([2]_6) = \varphi_5([4]_6) = [0]_{10}$ và $\varphi_5([1]_6) = \varphi_5([3]_6) = \varphi_5([5]_6) = [5]_{10}$).

**Phần 2: Lưu ý đối chiếu quy ước đồng cấu vành bảo toàn đơn vị (Bài giảng `B12`, Trang $10$):**
Nếu áp dụng định nghĩa chặt cho đồng cấu vành có đơn vị (yêu cầu thêm $\varphi([1]_6) = [1]_{10}$), thì giá trị $a$ bắt buộc phải bằng $1$. Nhưng khi đó $6 \cdot [1]_{10} = [6]_{10} \neq [0]_{10}$, mâu thuẫn với $\varphi([0]_6) = [0]_{10}$. Do đó **không tồn tại đồng cấu vành bảo toàn đơn vị** nào từ $\mathbb{Z}_6$ vào $\mathbb{Z}_{10}$.

**Kết luận:**
- Theo nghĩa đồng cấu vành tổng quát (bảo toàn phép cộng và phép nhân), có đúng **$2$ đồng cấu vành** từ $\mathbb{Z}_6$ vào $\mathbb{Z}_{10}$ là:
  $$\varphi_0([x]_6) = [0]_{10} \qquad \text{và} \qquad \varphi_5([x]_6) = [5x]_{10}.$$
- Nếu yêu cầu thêm bảo toàn phần tử đơn vị $\varphi([1]_6) = [1]_{10}$ thì **không có** đồng cấu vành nào.

---

## Đề Kỳ 20182 (`DSDC_CK_20182_K62.pdf`)

### Câu 1 (1đ)

#### 1. Đề bài
$(\mathbb{Z}, *)$ trong đó $x * y = x - y + xy$ với mọi $x, y \in \mathbb{Z}$ có phải nửa nhóm không?

#### 2. Kiến thức sử dụng
- **Định nghĩa nửa nhóm (Bài giảng `B6`):** Tập hợp khác rỗng $S$ cùng phép toán hai ngôi $*$ trên $S$ được gọi là một *nửa nhóm* nếu phép toán $*$ đóng trên $S$ và thỏa mãn tính chất kết hợp:
  $$\forall x, y, z \in S, \quad (x * y) * z = x * (y * z).$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra một cấu trúc cho bởi công thức phép toán tường minh trên $\mathbb{Z}$ có phải nửa nhóm hay không.
- **Hướng tư duy:** Khai triển cả hai biểu thức $(x * y) * z$ và $x * (y * z)$ dưới dạng đa thức của $x, y, z$ để so sánh; nhận thấy chúng không đồng nhất (cụ thể ở dấu của hạng tử $z$ hoặc $xz$), từ đó đưa ra một phản ví dụ số cụ thể rõ ràng (ví dụ $x = 0, y = 0, z = 1$).
- **Lỗi dễ mất điểm:** Thử nhầm bộ $(x, y, z)$ làm hai vế vô tình bằng nhau (chẳng hạn $z = 0$) rồi kết luận vội là có kết hợp; hoặc chỉ nêu phản ví dụ mà không tính rõ từng bước $(x * y) * z$ và $x * (y * z)$.

#### 4. Lời giải chuẩn tự luận

**Trả lời:** $(\mathbb{Z}, *)$ **không phải là một nửa nhóm**.

*Chứng minh:*
Trước hết, phép toán $*$ là phép toán hai ngôi đóng trên $\mathbb{Z}$ vì với mọi $x, y \in \mathbb{Z}$, ta luôn có $x - y + xy \in \mathbb{Z}$. Ta kiểm tra tính chất kết hợp bằng cách tính tường minh hai vế với $x, y, z \in \mathbb{Z}$:

- **Vế trái:**
  $$\begin{aligned}
  (x * y) * z &= (x - y + xy) * z \\
              &= (x - y + xy) - z + (x - y + xy)z \\
              &= x - y - z + xy + xz - yz + xyz.
  \end{aligned}$$
- **Vế phải:**
  $$\begin{aligned}
  x * (y * z) &= x * (y - z + yz) \\
              &= x - (y - z + yz) + x(y - z + yz) \\
              &= x - y + z + xy - xz - yz + xyz.
  \end{aligned}$$

So sánh hai vế, thấy khác nhau ở dấu của $z$ và $xz$. Ta chọn phản ví dụ cụ thể $x = 0$, $y = 0$, $z = 1 \in \mathbb{Z}$:
- $(0 * 0) * 1 = (0 - 0 + 0 \cdot 0) * 1 = 0 * 1 = 0 - 1 + 0 \cdot 1 = -1$.
- $0 * (0 * 1) = 0 * (0 - 1 + 0 \cdot 1) = 0 * (-1) = 0 - (-1) + 0 \cdot (-1) = 1$.

Vì $(0 * 0) * 1 = -1 \neq 1 = 0 * (0 * 1)$, phép toán $*$ không thỏa mãn tính chất kết hợp trên $\mathbb{Z}$.

Vậy $(\mathbb{Z}, *)$ không phải là nửa nhóm.

---

### Câu 2 (2đ)

#### 1. Đề bài
Cấu trúc nào dưới đây là một miền nguyên? Tại sao?
a) $(\mathbb{N}, +, *)$
b) $(M_3[\mathbb{Z}], +, *)$ trong đó $M_3[\mathbb{Z}]$ là tập các ma trận nguyên cấp $3$
c) $(\mathbb{Z}, +, *)$
d) $(\mathbb{Z}_2 \times \mathbb{Z}_2, +, *)$

*(Lưu ý ký hiệu đề thi: trong bài này $+, *$ lần lượt ký hiệu phép cộng và phép nhân thông thường trên từng cấu trúc tương ứng).*

#### 2. Kiến thức sử dụng
- **Định nghĩa vành (Bài giảng `B12`):** $(R, +, *)$ là một vành nếu $(R, +)$ là nhóm Abel, $(R, *)$ là nửa nhóm và phép nhân $*$ phân phối hai phía đối với phép cộng $+$.
- **Định nghĩa miền nguyên (Bài giảng `B12`):** Vành $R$ là một *miền nguyên* nếu thỏa mãn đồng thời $3$ điều kiện sau:
  1. Phép nhân giao hoán ($\forall a, b \in R,\ a * b = b * a$);
  2. Có phần tử đơn vị $1_R \neq 0_R$;
  3. Không có ước của $0$ ($\forall a, b \in R,\ a * b = 0_R \implies a = 0_R \text{ hoặc } b = 0_R$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân loại từng cấu trúc đại số quen thuộc dựa theo định nghĩa đầy đủ của miền nguyên.
- **Hướng tư duy:** Kiểm tra từng ý thật rành mạch, chỉ rõ cấu trúc nào vi phạm tiên đề nào bằng phản ví dụ tường minh:
  - Ý (a) $(\mathbb{N}, +, *)$: không phải là vành vì $(\mathbb{N}, +)$ không là nhóm (phần tử $1 \in \mathbb{N}$ không có phần tử đối trong $\mathbb{N}$), nên không thể là miền nguyên.
  - Ý (b) $(M_3[\mathbb{Z}], +, *)$: là vành có đơn vị $I_3 \neq 0$, nhưng vi phạm **cả hai** điều kiện giao hoán và không có ước của $0$ — nêu hẳn $2$ cặp ma trận cụ thể để chứng minh không giao hoán và có ước của $0$.
  - Ý (c) $(\mathbb{Z}, +, *)$: **là một miền nguyên** — kiểm tra đầy đủ mọi tiên đề vành và $3$ điều kiện của miền nguyên (không bỏ sót).
  - Ý (d) $(\mathbb{Z}_2 \times \mathbb{Z}_2, +, *)$: là vành giao hoán có đơn vị $(1, 1) \neq (0, 0)$, nhưng có ước của $0$, cụ thể $(1, 0) * (0, 1) = (0, 0)$ với cả hai nhân tử khác $(0, 0)$.
- **Lỗi dễ mất điểm:** Ở ý (b) hoặc (d), chỉ nói chung chung *"không giao hoán"* hoặc *"có ước của $0$"* mà không đưa ra **ví dụ cụ thể bằng số/ma trận**; ở ý (c) chỉ ghi *"hiển nhiên là miền nguyên"* mà không nêu đủ điều kiện.

#### 4. Lời giải chuẩn tự luận

**a) $(\mathbb{N}, +, *)$ không phải là một miền nguyên.**
*Giải thích:* Để là miền nguyên, trước hết cấu trúc đó phải là một vành, tức là $(\mathbb{N}, +)$ phải là một nhóm Abel. Tuy nhiên, phần tử trung hòa cộng trong $\mathbb{N}$ là $0$, và xét phần tử $1 \in \mathbb{N}$, không tồn tại phần tử $x \in \mathbb{N}$ nào để $1 + x = 0$ (tức $1$ không có phần tử đối trong $\mathbb{N}$). Do đó $(\mathbb{N}, +)$ không phải là nhóm, suy ra $(\mathbb{N}, +, *)$ không phải vành và không phải miền nguyên.

**b) $(M_3[\mathbb{Z}], +, *)$ không phải là một miền nguyên.**
*Giải thích:* Tuy $(M_3[\mathbb{Z}], +, *)$ là một vành có đơn vị $I_3 \neq O$, nhưng nó vi phạm điều kiện phép nhân giao hoán và điều kiện không có ước của $0$:
- *Phép nhân không giao hoán:* Xét hai ma trận $A = \begin{bmatrix} 1 & 1 & 0 \\ 0 & 0 & 0 \\ 0 & 0 & 0 \end{bmatrix}$ và $B = \begin{bmatrix} 0 & 0 & 0 \\ 1 & 0 & 0 \\ 0 & 0 & 0 \end{bmatrix} \in M_3[\mathbb{Z}]$. Khi đó:
  $$A * B = \begin{bmatrix} 1 & 0 & 0 \\ 0 & 0 & 0 \\ 0 & 0 & 0 \end{bmatrix} \neq \begin{bmatrix} 0 & 0 & 0 \\ 1 & 1 & 0 \\ 0 & 0 & 0 \end{bmatrix} = B * A.$$
- *Có ước của $0$:* Xét $C = \begin{bmatrix} 1 & 0 & 0 \\ 0 & 0 & 0 \\ 0 & 0 & 0 \end{bmatrix} \neq O$ và $D = \begin{bmatrix} 0 & 0 & 0 \\ 0 & 1 & 0 \\ 0 & 0 & 0 \end{bmatrix} \neq O$, nhưng $C * D = \begin{bmatrix} 0 & 0 & 0 \\ 0 & 0 & 0 \\ 0 & 0 & 0 \end{bmatrix} = O$.
Do đó $(M_3[\mathbb{Z}], +, *)$ không phải là miền nguyên.

**c) $(\mathbb{Z}, +, *)$ là một miền nguyên.**
*Giải thích:*
- $(\mathbb{Z}, +)$ là nhóm Abel (phép cộng đóng, kết hợp, giao hoán, có phần tử không là $0$ và mọi $a \in \mathbb{Z}$ có phần tử đối $-a \in \mathbb{Z}$).
- Phép nhân $*$ trên $\mathbb{Z}$ đóng, có tính kết hợp, có tính giao hoán, phân phối hai phía đối với phép cộng, và có đơn vị là $1 \neq 0$.
- Không có ước của $0$: với mọi $a, b \in \mathbb{Z}$, nếu $a \cdot b = 0$ thì bắt buộc $a = 0$ hoặc $b = 0$.
Vậy $(\mathbb{Z}, +, *)$ thỏa mãn tất cả các tiên đề của một miền nguyên.

**d) $(\mathbb{Z}_2 \times \mathbb{Z}_2, +, *)$ không phải là một miền nguyên.**
*Giải thích:* Dù $(\mathbb{Z}_2 \times \mathbb{Z}_2, +, *)$ là vành giao hoán có đơn vị $(1, 1) \neq (0, 0)$, nhưng vành này **có ước của $0$**.
Cụ thể, xét hai phần tử $(1, 0) \neq (0, 0)$ và $(0, 1) \neq (0, 0)$ thuộc $\mathbb{Z}_2 \times \mathbb{Z}_2$. Ta có:
$$(1, 0) * (0, 1) = (1 \cdot 0 \bmod 2,\; 0 \cdot 1 \bmod 2) = (0, 0).$$
Do tồn tại tích của hai phần tử khác không bằng phần tử không, nên $(\mathbb{Z}_2 \times \mathbb{Z}_2, +, *)$ không phải là miền nguyên.

**Kết luận:** Chỉ có cấu trúc ở câu **c) $(\mathbb{Z}, +, *)$** là một miền nguyên.

---

### Câu 3 (3đ)

#### 1. Đề bài
Cho tập hợp $H = \{(0, 0), (1, 1), (2, 2), (3, 0), (4, 1), (5, 2)\}$.
a) Chứng minh $H$ là nhóm con chuẩn tắc của nhóm $\mathbb{Z}_6 \times \mathbb{Z}_3$ với phép cộng:
$$(a, b) + (c, d) = (a + c, b + d) \quad \forall (a, b), (c, d) \in \mathbb{Z}_6 \times \mathbb{Z}_3.$$
b) Tìm lớp kề trái $aH$ của $H$ trong $\mathbb{Z}_6 \times \mathbb{Z}_3$ với $a = (1, 2)$.

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn kiểm tra nhóm con (Bài giảng `B7`):** Tập con khác rỗng $H \subseteq G$ là nhóm con của nhóm $(G, +)$ khi và chỉ khi $\forall u, v \in H,\ u - v \in H$ (với tập hữu hạn, tương đương với $H \neq \emptyset$ và $\forall u, v \in H,\ u + v \in H$).
- **Nhóm con chuẩn tắc (Bài giảng `B8`):** $H \trianglelefteq G$ nếu $g + H = H + g$ với mọi $g \in G$. Mọi nhóm con của một nhóm Abel đều là nhóm con chuẩn tắc.
- **Lớp kề trái (Bài giảng `B8`):** Với phép toán nhóm viết theo lối cộng, lớp kề trái ứng với phần tử $a$ (đề bài ký hiệu $aH$) là tập hợp:
  $$aH = a + H = \{a + h \mid h \in H\}.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra nhóm con chuẩn tắc của tích trực tiếp $\mathbb{Z}_6 \times \mathbb{Z}_3$ và tính lớp kề trái.
- **Hướng tư duy:**
  - Ý (a): Quan sát $H = \{(0,0), (1,1), (2,2), (3,0), (4,1), (5,2)\}$ thấy ngay $H$ chính là nhóm con cyclic sinh bởi $(1, 1)$ (tức $H = \{k(1, 1) \mid k = 0, 1, 2, 3, 4, 5\}$), hoặc đặc trưng tương đương $H = \{(x, y) \in \mathbb{Z}_6 \times \mathbb{Z}_3 \mid x \equiv y \pmod 3\}$. Việc dùng đặc trưng $x \equiv y \pmod 3$ giúp chứng minh tiêu chuẩn một bước $u - v \in H$ chỉ trong vài dòng hoàn toàn đại số, không cần lập bảng $6 \times 6$! Sau đó chỉ rõ $\mathbb{Z}_6 \times \mathbb{Z}_3$ là nhóm Abel nên mọi nhóm con đều chuẩn tắc.
  - Ý (b): Cộng lần lượt $a = (1, 2)$ với từng phần tử của $H$ (tọa độ thứ nhất lấy modulo $6$, tọa độ thứ hai lấy modulo $3$).
- **Lỗi dễ mất điểm:** Nhầm ký hiệu $aH$ trong câu (b) thành phép nhân thay vì phép cộng của nhóm $(\mathbb{Z}_6 \times \mathbb{Z}_3, +)$; cộng tọa độ thứ nhất theo modulo $3$ hoặc tọa độ thứ hai theo modulo $6$; hoặc quên chứng minh $H$ là *nhóm con* trước khi suy ra *chuẩn tắc* từ tính Abel.

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $H$ là nhóm con chuẩn tắc của $\mathbb{Z}_6 \times \mathbb{Z}_3$:**

*(Ký hiệu các phần tử của $\mathbb{Z}_6$ là $\{0, 1, 2, 3, 4, 5\}$ với phép cộng modulo $6$, và của $\mathbb{Z}_3$ là $\{0, 1, 2\}$ với phép cộng modulo $3$).*

**Bước 1: Chứng minh $H$ là một nhóm con của $G = \mathbb{Z}_6 \times \mathbb{Z}_3$:**
Nhận xét rằng trên $H = \{(0, 0), (1, 1), (2, 2), (3, 0), (4, 1), (5, 2)\}$, các phần tử đều là bội nguyên dương của $(1, 1)$:
$$0(1,1) = (0,0),\quad 1(1,1) = (1,1),\quad 2(1,1) = (2,2),\quad 3(1,1) = (3,0),\quad 4(1,1) = (4,1),\quad 5(1,1) = (5,2),$$
và $6(1, 1) = (6 \bmod 6,\; 6 \bmod 3) = (0, 0)$.
Nói cách khác, $H$ chính xác là tập hợp:
$$H = \{(x \bmod 6,\; x \bmod 3) \mid x \in \mathbb{Z}\}.$$

Ta kiểm tra tiêu chuẩn nhóm con:
1. $H \neq \emptyset$ vì $(0, 0) \in H$.
2. Lấy hai phần tử bất kỳ $u, v \in H$. Khi đó tồn tại $x, y \in \mathbb{Z}$ sao cho $u = (x \bmod 6,\; x \bmod 3)$ và $v = (y \bmod 6,\; y \bmod 3)$.
   Phần tử đối của $v$ trong $G$ là $-v = ((-y) \bmod 6,\; (-y) \bmod 3)$. Do đó:
   $$u - v = \big((x - y) \bmod 6,\; (x - y) \bmod 3\big).$$
   Đặt $z = x - y \in \mathbb{Z}$ và viết $z = 6q + r$ với $q \in \mathbb{Z}$, $r \in \{0, 1, 2, 3, 4, 5\}$. Khi đó $z \bmod 6 = r$ và $z \bmod 3 = r \bmod 3$, nên $u - v = (r,\; r \bmod 3) \in H$.
   *(Kiểm chứng trực tiếp: $H$ gồm $6$ cặp ứng với $r = 0 \to (0,0)$, $r = 1 \to (1,1)$, $r = 2 \to (2,2)$, $r = 3 \to (3,0)$, $r = 4 \to (4,1)$, $r = 5 \to (5,2)$).*

Vậy $H$ là một nhóm con của $\mathbb{Z}_6 \times \mathbb{Z}_3$.

**Bước 2: Chứng minh $H$ là nhóm con chuẩn tắc:**
Với mọi $(a, b), (c, d) \in \mathbb{Z}_6 \times \mathbb{Z}_3$, ta có:
$$(a, b) + (c, d) = \big((a + c) \bmod 6,\; (b + d) \bmod 3\big) = \big((c + a) \bmod 6,\; (d + b) \bmod 3\big) = (c, d) + (a, b).$$
Do đó $(\mathbb{Z}_6 \times \mathbb{Z}_3, +)$ là một **nhóm Abel** (nhóm giao hoán). Vì mọi nhóm con của một nhóm Abel đều thỏa mãn $g + H = H + g$ với mọi $g \in G$, nên $H$ là nhóm con chuẩn tắc của $\mathbb{Z}_6 \times \mathbb{Z}_3$.

**b) Tìm lớp kề trái $aH$ của $H$ trong $\mathbb{Z}_6 \times \mathbb{Z}_3$ với $a = (1, 2)$:**

Vì phép toán của nhóm $\mathbb{Z}_6 \times \mathbb{Z}_3$ là phép cộng, lớp kề trái $aH$ (tức $a + H$) được tính bằng cách lấy $a = (1, 2)$ cộng với từng phần tử thuộc $H$ (tọa độ thứ nhất modulo $6$, tọa độ thứ hai modulo $3$):
- $(1, 2) + (0, 0) = ((1+0) \bmod 6,\; (2+0) \bmod 3) = (1, 2)$;
- $(1, 2) + (1, 1) = ((1+1) \bmod 6,\; (2+1) \bmod 3) = (2, 0)$;
- $(1, 2) + (2, 2) = ((1+2) \bmod 6,\; (2+2) \bmod 3) = (3, 1)$;
- $(1, 2) + (3, 0) = ((1+3) \bmod 6,\; (2+0) \bmod 3) = (4, 2)$;
- $(1, 2) + (4, 1) = ((1+4) \bmod 6,\; (2+1) \bmod 3) = (5, 0)$;
- $(1, 2) + (5, 2) = ((1+5) \bmod 6,\; (2+2) \bmod 3) = (0, 1)$.

**Kết luận:** Lớp kề trái cần tìm là:
$$aH = \big\{(1, 2),\; (2, 0),\; (3, 1),\; (4, 2),\; (5, 0),\; (0, 1)\big\}.$$

---

### Câu 4 (3đ)

#### 1. Đề bài
Cho hai đa thức $p = x^5 + 9x^4 + 12x^2 + 6$, $q = x^2 + x + 1$.
a) Đa thức $p$ có bất khả quy trên $\mathbb{Q}$ không?
b) Tìm UCLN của $p, q$ trên vành $\mathbb{Z}_{17}$.
c) Xác định vành thương $\mathbb{Z}_{17}[x]/(q)$.

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn bất khả quy Eisenstein và Bổ đề Gauss (Bài giảng `B13`):**
  Cho đa thức $f(x) = a_n x^n + \dots + a_1 x + a_0 \in \mathbb{Z}[x]$. Nếu tồn tại số nguyên tố $r$ sao cho:
  1. $r \nmid a_n$;
  2. $r \mid a_i$ với mọi $i = 0, 1, \dots, n - 1$;
  3. $r^2 \nmid a_0$;
  thì $f(x)$ bất khả quy trên $\mathbb{Z}[x]$ (và theo Bổ đề Gauss, bất khả quy trên $\mathbb{Q}[x]$).
- **Thuật toán Euclid tìm UCLN trên trường $F[x]$ (Bài giảng `B13`):** Thực hiện phép chia liên tiếp trong $\mathbb{Z}_{17}[x]$ (với $\mathbb{Z}_{17}$ là trường vì $17$ nguyên tố); UCLN là đa thức chuẩn hóa (monic — có hệ số bậc cao nhất bằng $1$) của số dư khác $0$ cuối cùng.
- **Vành thương $\mathbb{Z}_{17}[x]/(q)$ (Bài giảng `B12`, `B13`, `B14`):** Mô tả số phần tử ($17^2 = 289$), dạng chuẩn tắc $ax + b + (q)$, hai phép toán, và kiểm tra tính bất khả quy của $q$ trên $\mathbb{Z}_{17}$ để kết luận vành thương là trường hữu hạn $\mathbb{F}_{289}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán tổng hợp về đa thức trên $\mathbb{Q}$ và trên trường nguyên tố $\mathbb{Z}_{17}$.
- **Hướng tư duy:**
  - Ý (a): nhìn các hệ số của $p(x) = x^5 + 9x^4 + 0x^3 + 12x^2 + 0x + 6$ thấy tất cả hệ số trừ hệ số đầu đều chia hết cho $3$, và $3^2 = 9 \nmid 6$. Áp dụng ngay Tiêu chuẩn Eisenstein với $r = 3$ (kèm Bổ đề Gauss để chuyển từ $\mathbb{Z}[x]$ sang $\mathbb{Q}[x]$).
  - Ý (b): thực hiện chia đa thức $p$ cho $q$ trên $\mathbb{Z}_{17}[x]$, lưu ý rút gọn hệ số theo modulo $17$:
    - Chia $p$ cho $q$: thương $x^3 + 8x^2 + 8x + 13$, dư $13x + 10$.
    - Chia $q = x^2 + x + 1$ cho $13x + 10$: tìm $13^{-1} \bmod 17 = 4$ (vì $4 \cdot 13 = 52 = 3 \cdot 17 + 1 \equiv 1 \pmod{17}$), thương là $4x + 14$, dư là $14 \neq 0$. Vì dư khác $0$ cuối cùng là hằng số $14 \neq 0$, chuẩn hóa chia cho $14$ được UCLN chuẩn hóa bằng $1$.
  - Ý (c): mô tả đủ $289$ phần tử $(ax + b) + (q)$ ($a, b \in \mathbb{Z}_{17}$), phép cộng và phép nhân (rút gọn $x^2 \equiv -x - 1 \equiv 16x + 16 \pmod{17}$), đồng thời kiểm tra $q = x^2 + x + 1$ vô nghiệm trên $\mathbb{Z}_{17}$ nên bất khả quy $\implies \mathbb{Z}_{17}[x]/(q)$ là một **trường** có $289$ phần tử ($\mathbb{F}_{17^2}$).
- **Lỗi dễ mất điểm:** Quên nêu Bổ đề Gauss khi dùng Tiêu chuẩn Eisenstein cho $\mathbb{Q}[x]$; tính nhầm hệ số dư khi chia trong $\mathbb{Z}_{17}[x]$; kết luận UCLN là $14$ mà không chuẩn hóa về $1$ (hoặc ghi là hai đa thức nguyên tố cùng nhau nên UCLN $= 1$); ở ý (c) chỉ ghi "$289$ phần tử" mà quên mô tả phép toán và chứng minh $q$ bất khả quy.

#### 4. Lời giải chuẩn tự luận

**a) Đa thức $p$ có bất khả quy trên $\mathbb{Q}$ không?**

**Trả lời:** **Có**, $p(x) = x^5 + 9x^4 + 12x^2 + 6$ bất khả quy trên $\mathbb{Q}$.

*Chứng minh:*
Viết đầy đủ các hệ số của đa thức $p(x) \in \mathbb{Z}[x]$:
$$p(x) = 1\cdot x^5 + 9\cdot x^4 + 0\cdot x^3 + 12\cdot x^2 + 0\cdot x + 6.$$
Chọn số nguyên tố $r = 3$, ta kiểm tra đủ $3$ điều kiện của **Tiêu chuẩn Eisenstein**:
1. $3 \nmid a_5 = 1$;
2. $3 \mid a_4 = 9$, $3 \mid a_3 = 0$, $3 \mid a_2 = 12$, $3 \mid a_1 = 0$, $3 \mid a_0 = 6$;
3. $3^2 = 9 \nmid a_0 = 6$.

Theo Tiêu chuẩn Eisenstein, $p(x)$ bất khả quy trên $\mathbb{Z}[x]$. Vì $p(x)$ là đa thức nguyên bản ($\gcd(1, 9, 12, 6) = 1$), theo Bổ đề Gauss, $p(x)$ cũng **bất khả quy trên $\mathbb{Q}$** (tức trong $\mathbb{Q}[x]$).

**b) Tìm ƯCLN của $p, q$ trên vành đa thức $\mathbb{Z}_{17}[x]$:**

Vì $17$ là số nguyên tố nên $\mathbb{Z}_{17}$ là một trường, và $\mathbb{Z}_{17}[x]$ là vành Euclid. Ta thực hiện thuật toán Euclid trên $\mathbb{Z}_{17}[x]$ (mọi hệ số tính theo modulo $17$):

**Bước 1: Chia $p(x) = x^5 + 9x^4 + 12x^2 + 6$ cho $q(x) = x^2 + x + 1$ trên $\mathbb{Z}_{17}[x]$:**
- Khử $x^5$: nhân $q$ với $x^3$ được $x^5 + x^4 + x^3$. Lấy hiệu:
  $$(x^5 + 9x^4 + 12x^2 + 6) - (x^5 + x^4 + x^3) = 8x^4 - x^3 + 12x^2 + 6 = 8x^4 + 16x^3 + 12x^2 + 6.$$
- Khử $8x^4$: nhân $q$ với $8x^2$ được $8x^4 + 8x^3 + 8x^2$. Lấy hiệu:
  $$(8x^4 + 16x^3 + 12x^2 + 6) - (8x^4 + 8x^3 + 8x^2) = 8x^3 + 4x^2 + 6.$$
- Khử $8x^3$: nhân $q$ với $8x$ được $8x^3 + 8x^2 + 8x$. Lấy hiệu:
  $$(8x^3 + 4x^2 + 6) - (8x^3 + 8x^2 + 8x) = -4x^2 - 8x + 6 = 13x^2 + 9x + 6.$$
- Khử $13x^2$: nhân $q$ với $13$ được $13x^2 + 13x + 13$. Lấy hiệu:
  $$(13x^2 + 9x + 6) - (13x^2 + 13x + 13) = -4x - 7 = 13x + 10.$$
Vậy:
$$p(x) = (x^3 + 8x^2 + 8x + 13) q(x) + (13x + 10).$$

**Bước 2: Chia $q(x) = x^2 + x + 1$ cho $r_1(x) = 13x + 10$ trên $\mathbb{Z}_{17}[x]$:**
Tìm nghịch đảo của $13$ trong $\mathbb{Z}_{17}$: vì $13 \cdot 4 = 52 = 3 \cdot 17 + 1 \equiv 1 \pmod{17}$, nên $13^{-1} = 4 \in \mathbb{Z}_{17}$.
- Khử $x^2$: hệ số của $x$ là $1 \cdot 4 = 4$. Nhân $r_1$ với $4x$ được $52x^2 + 40x \equiv x^2 + 6x \pmod{17}$. Lấy hiệu:
  $$(x^2 + x + 1) - (x^2 + 6x) = -5x + 1 = 12x + 1.$$
- Khử $12x$: hệ số tự do là $12 \cdot 4 = 48 = 2 \cdot 17 + 14 \equiv 14 \pmod{17}$. Nhân $r_1$ với $14$ được $182x + 140 \equiv 12x + 4 \pmod{17}$ (vì $182 = 10 \cdot 17 + 12$ và $140 = 8 \cdot 17 + 4$). Lấy hiệu:
  $$(12x + 1) - (12x + 4) = -3 \equiv 14 \pmod{17}.$$
Vậy:
$$q(x) = (4x + 14)(13x + 10) + 14.$$

**Bước 3:** Vì số dư thứ hai là đa thức hằng $r_2(x) = 14 \neq 0$, ta tiếp tục chia $13x + 10$ cho $14$ được dư $0$. Chuẩn hóa đa thức $14$ về đa thức monic (nhân với $14^{-1} \in \mathbb{Z}_{17}$): ta thu được $\gcd(p, q) = 1$.

**Kết luận:** ƯCLN của $p$ và $q$ trên $\mathbb{Z}_{17}[x]$ là **$1$** (hai đa thức nguyên tố cùng nhau trên $\mathbb{Z}_{17}[x]$).

**c) Xác định vành thương $\mathbb{Z}_{17}[x]/(q)$:**

**1. Tập các phần tử phân biệt:**
Vì $\mathbb{Z}_{17}$ là một trường và $\deg(q) = \deg(x^2 + x + 1) = 2$, theo phép chia có dư trong $\mathbb{Z}_{17}[x]$, mọi lớp ghép $f(x) + (q) \in \mathbb{Z}_{17}[x]/(q)$ đều có duy nhất một đại diện là đa thức dư $r(x) = ax + b$ với $a, b \in \mathbb{Z}_{17}$ (nếu có hai đại diện $(a_1 x + b_1) + (q) = (a_2 x + b_2) + (q)$ thì $(a_1 - a_2)x + (b_1 - b_2) \in (q)$, mà bậc $\le 1 < 2 = \deg(q)$ nên buộc $a_1 = a_2, b_1 = b_2$).
Do đó vành thương $\mathbb{Z}_{17}[x]/(q)$ có đúng $17^2 = 289$ phần tử phân biệt:
$$\mathbb{Z}_{17}[x]/(q) = \big\{(ax + b) + (q) \;\big|\; a, b \in \mathbb{Z}_{17}\big\}.$$

**2. Các phép toán trên vành thương:**
Lấy hai phần tử bất kỳ $u = (ax + b) + (q)$ và $v = (cx + d) + (q)$ với $a, b, c, d \in \mathbb{Z}_{17}$.
Do $x^2 + x + 1 \in (q)$ nên trong vành thương, $x^2 + (q) = (-x - 1) + (q) = (16x + 16) + (q)$.
- **Phép cộng:**
  $$u + v = \big(((a + c) \bmod 17)x + ((b + d) \bmod 17)\big) + (q).$$
- **Phép nhân:**
  $$\begin{aligned}
  u \cdot v &= \big(ac x^2 + (ad + bc)x + bd\big) + (q) \\
            &= \big(ac(-x - 1) + (ad + bc)x + bd + ac(x^2 + x + 1)\big) + (q) \\
            &= \big(((ad + bc - ac) \bmod 17)x + ((bd - ac) \bmod 17)\big) + (q).
  \end{aligned}$$
- Phần tử không: $0 + (q)$; phần tử đơn vị: $1 + (q)$.

**3. Tính chất cấu trúc của vành thương:**
Ta xét xem $q(x) = x^2 + x + 1$ có bất khả quy trên $\mathbb{Z}_{17}$ không. Vì $\deg(q) = 2$, $q$ khả quy trên $\mathbb{Z}_{17}$ khi và chỉ khi $q$ có nghiệm trong $\mathbb{Z}_{17}$.
Thử phương trình $x^2 + x + 1 = 0$ trên $\mathbb{Z}_{17}$ (nhân $4$, vì $\gcd(4, 17) = 1$):
$$4x^2 + 4x + 4 \equiv 0 \pmod{17} \iff (2x + 1)^2 \equiv -3 \equiv 14 \pmod{17}.$$
Liệt kê các bình phương trong $\mathbb{Z}_{17}$ ($\{(\pm k)^2 \bmod 17 \mid k = 0, \dots, 8\}$):
$$0^2 = 0,\; 1^2 = 1,\; 2^2 = 4,\; 3^2 = 9,\; 4^2 = 16,\; 5^2 = 8,\; 6^2 = 2,\; 7^2 = 15,\; 8^2 = 13.$$
Số $14$ không là số chính phương modulo $17$, nên $q(x)$ vô nghiệm trong $\mathbb{Z}_{17}$, suy ra $q(x)$ **bất khả quy** trên $\mathbb{Z}_{17}[x]$.
Vì $\mathbb{Z}_{17}[x]$ là miền chính và $q$ bất khả quy, ideal $(q)$ là **ideal tối đại**, do đó vành thương $\mathbb{Z}_{17}[x]/(q)$ là một **trường hữu hạn** có $17^2 = 289$ phần tử (ký hiệu $\mathbb{F}_{289}$).

---

### Câu 5 (1đ)

#### 1. Đề bài
Chứng minh $\mathbb{R}[x]/(x^2 + 1) \cong \mathbb{C}$.

#### 2. Kiến thức sử dụng
- **Định lý đồng cấu vành (Bài giảng `B12`):** Nếu $\varphi: R \to S$ là đồng cấu vành, thì $\ker(\varphi) = \{r \in R \mid \varphi(r) = 0_S\}$ là một ideal của $R$, và vành thương $R/\ker(\varphi)$ đẳng cấu với $\operatorname{Im}(\varphi)$:
  $$R/\ker(\varphi) \cong \operatorname{Im}(\varphi).$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đẳng cấu kinh điển giữa vành thương của $\mathbb{R}[x]$ và trường số phức $\mathbb{C}$.
- **Hướng tư duy:** Định nghĩa ánh xạ đánh giá tại $i$: $\varphi: \mathbb{R}[x] \to \mathbb{C}$, $\varphi(f(x)) = f(i)$. Chứng minh lần lượt $3$ ý: (1) $\varphi$ là đồng cấu vành (bảo toàn cộng, nhân, đơn vị); (2) $\varphi$ là toàn ánh ($\operatorname{Im}(\varphi) = \mathbb{C}$); (3) $\ker(\varphi) = (x^2 + 1)$ (chứng minh **cả hai chiều bao hàm** $\subseteq$ và $\supseteq$ dùng phép chia có dư cho $x^2 + 1$). Sau đó áp dụng Định lý đồng cấu vành để kết luận.
- **Lỗi dễ mất điểm:** Chỉ chứng minh $(x^2 + 1) \subseteq \ker(\varphi)$ mà quên chứng minh chiều đảo $\ker(\varphi) \subseteq (x^2 + 1)$; hoặc quên chứng minh $\varphi$ là toàn ánh ($\operatorname{Im}(\varphi) = \mathbb{C}$).

#### 4. Lời giải chuẩn tự luận

Xét ánh xạ đánh giá $\varphi: \mathbb{R}[x] \to \mathbb{C}$ xác định bởi:
$$\varphi\big(f(x)\big) = f(i), \quad \forall f(x) \in \mathbb{R}[x],$$
trong đó $i \in \mathbb{C}$ là đơn vị ảo thỏa mãn $i^2 = -1$.

**Bước 1: Chứng minh $\varphi$ là một đồng cấu vành:**
Với mọi $f(x), g(x) \in \mathbb{R}[x]$:
- $\varphi(f + g) = (f + g)(i) = f(i) + g(i) = \varphi(f) + \varphi(g)$;
- $\varphi(fg) = (fg)(i) = f(i) g(i) = \varphi(f) \varphi(g)$;
- $\varphi(1) = 1$ (bảo toàn phần tử đơn vị).
Vậy $\varphi$ là một đồng cấu vành.

**Bước 2: Chứng minh $\varphi$ là toàn ánh (tức $\operatorname{Im}(\varphi) = \mathbb{C}$):**
Rõ ràng $\operatorname{Im}(\varphi) \subseteq \mathbb{C}$. Ngược lại, với mọi số phức $z = a + bi \in \mathbb{C}$ ($a, b \in \mathbb{R}$), chọn đa thức bậc không quá $1$ là $f(x) = a + bx \in \mathbb{R}[x]$. Khi đó:
$$\varphi(a + bx) = a + bi = z.$$
Suy ra $\mathbb{C} \subseteq \operatorname{Im}(\varphi)$, do đó $\operatorname{Im}(\varphi) = \mathbb{C}$.

**Bước 3: Chứng minh $\ker(\varphi) = (x^2 + 1)$:**
- *Chiều $(x^2 + 1) \subseteq \ker(\varphi)$:* Lấy bất kỳ $f(x) \in (x^2 + 1)$, khi đó tồn tại $q(x) \in \mathbb{R}[x]$ sao cho $f(x) = (x^2 + 1) q(x)$. Thay $x = i$:
  $$\varphi(f) = f(i) = (i^2 + 1) q(i) = (-1 + 1) q(i) = 0 \implies f \in \ker(\varphi).$$
- *Chiều $\ker(\varphi) \subseteq (x^2 + 1)$:* Lấy bất kỳ $f(x) \in \ker(\varphi)$, tức là $f(i) = 0$. Thực hiện phép chia có dư $f(x)$ cho $x^2 + 1$ trong $\mathbb{R}[x]$, tồn tại $q(x), r(x) \in \mathbb{R}[x]$ với $r(x) = a + bx$ ($a, b \in \mathbb{R}$) sao cho:
  $$f(x) = (x^2 + 1) q(x) + (a + bx).$$
  Thay $x = i$ vào hai vế:
  $$0 = f(i) = (i^2 + 1) q(i) + (a + bi) = a + bi.$$
  Vì $a, b \in \mathbb{R}$ và $1, i$ độc lập tuyến tính trên $\mathbb{R}$, từ $a + bi = 0$ suy ra $a = 0$ và $b = 0$. Vậy $f(x) = (x^2 + 1) q(x) \in (x^2 + 1)$.

Kết hợp hai chiều ta được $\ker(\varphi) = (x^2 + 1)$.

**Bước 4: Kết luận:**
Áp dụng **Định lý đồng cấu vành** cho toàn cấu vành $\varphi: \mathbb{R}[x] \to \mathbb{C}$, ta thu được:
$$\mathbb{R}[x]/\ker(\varphi) \cong \operatorname{Im}(\varphi) \implies \mathbb{R}[x]/(x^2 + 1) \cong \mathbb{C}.$$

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
