# Đáp Án Chi Tiết — Kỳ 20182 (K62) — Đại Số Đại Cương (MI2150)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Đại số đại cương (MI2150)\Cuối kỳ\DSDC_CK_20182_K62.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\DSDC\` (`B1`–`B19`) và `Dai_so_dai_cuong_Tong_hop_knowledge_map.html`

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
