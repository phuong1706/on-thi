# Đáp Án Chi Tiết — Kỳ 20191 (K63, Đề 2) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20191_K63.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
