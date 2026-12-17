# Đáp Án Chi Tiết — Kỳ 20231 (K67, Đề 1) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20231_K67.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
