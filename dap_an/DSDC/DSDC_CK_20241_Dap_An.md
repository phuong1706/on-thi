# Đáp Án Chi Tiết — Kỳ 20241 (Đề 1 & Đề 2) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20241.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
