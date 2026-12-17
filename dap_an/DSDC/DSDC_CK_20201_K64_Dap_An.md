# Đáp Án Chi Tiết — Kỳ 20201 (K64) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20201_K64.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
