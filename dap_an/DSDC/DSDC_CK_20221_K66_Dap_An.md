# Đáp Án Chi Tiết — Kỳ 20221 (K66, Đề 1) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20221_K66.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
