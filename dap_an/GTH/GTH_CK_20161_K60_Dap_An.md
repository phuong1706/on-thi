# Đáp Án Chi Tiết — Kỳ 20161 (K60 — Đề I & Đề II) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20161_K60.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề I — Kỳ 20161 (K60) (`GTH_CK_20161_K60.pdf`)

### Câu 1

#### 1. Đề bài
Chứng minh rằng: toán tử liên hợp $A^*$ của toán tử tuyến tính liên tục $A$ trong không gian Hilbert $H$ cũng là toán tử tuyến tính liên tục, hơn nữa $\|A^*\| = \|A\|$.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert và tích vô hướng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 152–154):** Theo quy ước của giáo trình HUST, $H$ là không gian Hilbert thực (trên trường $\mathbb{R}$) với tích vô hướng $(\cdot, \cdot)$ song tuyến tính, đối xứng, xác định dương và chuẩn cảm sinh $\|x\| = \sqrt{(x, x)}$. (Nếu xét trên trường phức $\mathbb{C}$, tích vô hướng tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai: $(\alpha x, y) = \alpha(x, y)$, $(x, \alpha y) = \overline{\alpha}(x, y)$).
- **Bất đẳng thức Cauchy–Schwarz (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 153):** $|(x, y)| \le \|x\| \cdot \|y\|$, $\forall x, y \in H$.
- **Định lý biểu diễn Riesz (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 167):** Mọi phiếm hàm tuyến tính liên tục $f \in H^*$ đều được biểu diễn duy nhất dưới dạng $f(x) = (x, a)$ (hoặc $(a, x)$ trong trường thực) với $a \in H$ và $\|f\| = \|a\|$.
- **Định nghĩa toán tử liên hợp (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 169–170):** Với $A \in \mathcal{L}(H)$, toán tử liên hợp $A^*: H \to H$ xác định duy nhất qua hệ thức $(Ax, y) = (x, A^*y)$ với mọi $x, y \in H$.
- **Chuẩn của toán tử tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 117–119):** Toán tử tuyến tính $T: H \to H$ liên tục khi và chỉ khi bị chặn ($\exists K \ge 0: \|Tx\| \le K\|x\|, \forall x \in H$), và $\|T\| = \inf\{K \ge 0 : \|Tx\| \le K\|x\|, \forall x \in H\} = \sup_{\|x\| = 1}\|Tx\|$ (khi $H \neq \{0\}$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định trường vô hướng và sự xác định của $A^*$:** Trước khi chứng minh tính chất của $A^*$, cần nhắc ngắn gọn cách $A^*y$ được xác định duy nhất nhờ Định lý biểu diễn Riesz để lời giải khép kín hoàn toàn, đồng thời chỉ rõ cả trường hợp thực $\mathbb{R}$ (mặc định của bài giảng) và mở rộng tương ứng cho trường hợp phức $\mathbb{C}$.
- **Ba ý phải chứng minh rõ ràng:**
  1. $A^*$ là toán tử tuyến tính (dùng đẳng thức $(x, A^*(\alpha y_1 + \beta y_2) - \alpha A^* y_1 - \beta A^* y_2) = 0, \forall x \in H$, rồi chọn chính $x$ là vector đó để suy ra bằng $0$).
  2. $A^*$ bị chặn (nên liên tục) và $\|A^*\| \le \|A\|$ bằng đánh giá $\|A^*y\|^2 = (A(A^*y), y)$ (tách rõ trường hợp $A^*y = 0$ và $A^*y \neq 0$ để không chia cho $0$).
  3. Chiều ngược lại $\|A\| \le \|A^*\|$ bằng đánh giá $\|Ax\|^2 = (x, A^*(Ax))$ (cũng tách trường hợp $Ax = 0$ và $Ax \neq 0$), từ đó suy ra $\|A^*\| = \|A\|$.
- **Lỗi dễ mất điểm:** Quên chứng minh $A^*$ tuyến tính; hoặc chỉ chứng minh $\|A^*\| \le \|A\|$ mà quên chứng minh $\|A\| \le \|A^*\|$; hoặc chia hai vế cho $\|A^*y\|$ khi chưa xét khả năng $A^*y = 0$.

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$ với quy ước tích vô hướng tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai). Trước hết, với mỗi $y \in H$ cố định, xét phiếm hàm $g_y: H \to \mathbb{K}$ xác định bởi $g_y(x) = (Ax, y)$ với mọi $x \in H$.
- Vì $A$ tuyến tính và tích vô hướng tuyến tính theo biến thứ nhất nên $g_y$ là phiếm hàm tuyến tính trên $H$.
- Theo bất đẳng thức Cauchy–Schwarz và tính bị chặn của $A$, với mọi $x \in H$:

$$|g_y(x)| = |(Ax, y)| \le \|Ax\| \cdot \|y\| \le \|A\| \cdot \|y\| \cdot \|x\|.$$

Do đó $g_y \in H^*$. Theo Định lý biểu diễn Riesz, tồn tại duy nhất một phần tử $a \in H$ sao cho $g_y(x) = (x, a)$ với mọi $x \in H$. Đặt $A^*y = a$, ta có ánh xạ $A^*: H \to H$ xác định duy nhất bởi đẳng thức:

$$(Ax, y) = (x, A^*y), \quad \forall x, y \in H.$$

Ta chứng minh $A^*$ là toán tử tuyến tính liên tục và $\|A^*\| = \|A\|$ qua ba bước sau:

**Bước 1: Chứng minh $A^*$ là toán tử tuyến tính.**

Lấy $\alpha, \beta \in \mathbb{K}$ và $y_1, y_2 \in H$ bất kỳ. Với mọi $x \in H$:
- Trong trường hợp $\mathbb{K} = \mathbb{R}$:

$$(x, A^*(\alpha y_1 + \beta y_2)) = (Ax, \alpha y_1 + \beta y_2) = \alpha(Ax, y_1) + \beta(Ax, y_2) = \alpha(x, A^*y_1) + \beta(x, A^*y_2) = (x, \alpha A^*y_1 + \beta A^*y_2).$$

- (Trong trường hợp $\mathbb{K} = \mathbb{C}$, vì tích vô hướng phản tuyến tính theo biến thứ hai, ta có $(Ax, \alpha y_1 + \beta y_2) = \overline{\alpha}(Ax, y_1) + \overline{\beta}(Ax, y_2) = \overline{\alpha}(x, A^*y_1) + \overline{\beta}(x, A^*y_2) = (x, \alpha A^*y_1 + \beta A^*y_2)$).

Từ đó suy ra với mọi $x \in H$:

$$\bigl(x, A^*(\alpha y_1 + \beta y_2) - (\alpha A^*y_1 + \beta A^*y_2)\bigr) = 0.$$

Chọn $x = A^*(\alpha y_1 + \beta y_2) - (\alpha A^*y_1 + \beta A^*y_2) \in H$, ta thu được $\|x\|^2 = (x, x) = 0$, suy ra $x = 0$, tức là:

$$A^*(\alpha y_1 + \beta y_2) = \alpha A^*y_1 + \beta A^*y_2.$$

Vậy $A^*$ là toán tử tuyến tính trên $H$.

**Bước 2: Chứng minh $A^*$ bị chặn (do đó liên tục) và $\|A^*\| \le \|A\|$.**

Với mọi $y \in H$, sử dụng đẳng thức định nghĩa toán tử liên hợp và bất đẳng thức Cauchy–Schwarz, ta có:

$$\|A^*y\|^2 = (A^*y, A^*y) = (A(A^*y), y) \le \|A(A^*y)\| \cdot \|y\| \le \|A\| \cdot \|A^*y\| \cdot \|y\|.$$

Ta xét hai trường hợp cho mỗi $y \in H$:
- Nếu $A^*y = 0$ thì $\|A^*y\| = 0 \le \|A\| \cdot \|y\|$.
- Nếu $A^*y \neq 0$ thì $\|A^*y\| > 0$; chia cả hai vế của bất đẳng thức trên cho $\|A^*y\|$, ta được $\|A^*y\| \le \|A\| \cdot \|y\|$.

Như vậy, trong mọi trường hợp ta đều có $\|A^*y\| \le \|A\| \cdot \|y\|$ với mọi $y \in H$. Vì $A^*$ tuyến tính và bị chặn nên $A^*$ liên tục trên $H$ (tức $A^* \in \mathcal{L}(H)$), đồng thời theo định nghĩa chuẩn toán tử:

$$\|A^*\| \le \|A\|.$$

**Bước 3: Chứng minh $\|A\| \le \|A^*\|$ và kết luận $\|A^*\| = \|A\|$.**

Với mọi $x \in H$, áp dụng lại đẳng thức định nghĩa $A^*$, bất đẳng thức Cauchy–Schwarz và tính bị chặn của $A^*$ vừa chứng minh ở Bước 2, ta có:

$$\|Ax\|^2 = (Ax, Ax) = (x, A^*(Ax)) \le \|x\| \cdot \|A^*(Ax)\| \le \|x\| \cdot \|A^*\| \cdot \|Ax\|.$$

Xét hai trường hợp cho mỗi $x \in H$:
- Nếu $Ax = 0$ thì $\|Ax\| = 0 \le \|A^*\| \cdot \|x\|$.
- Nếu $Ax \neq 0$ thì $\|Ax\| > 0$; chia hai vế cho $\|Ax\|$, ta được $\|Ax\| \le \|A^*\| \cdot \|x\|$.

Do đó $\|Ax\| \le \|A^*\| \cdot \|x\|$ với mọi $x \in H$, suy ra $\|A\| \le \|A^*\|$.

Kết hợp $\|A^*\| \le \|A\|$ và $\|A\| \le \|A^*\|$, ta kết luận $A^* \in \mathcal{L}(H)$ và $\|A^*\| = \|A\|$. $\blacksquare$

---

### Câu 2

#### 1. Đề bài
Cho $\{e_i\}_1^\infty$ là một hệ trực chuẩn trong không gian tiền Hilbert khả ly. Chứng minh rằng hệ $\{e_i\}_1^\infty$ đóng kín khi và chỉ khi nó đầy đủ.

#### 2. Kiến thức sử dụng
- **Hệ trực chuẩn, hệ số Fourier và bất đẳng thức Bessel (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 158–159):** Trong không gian tiền Hilbert $H$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn), hệ $\{e_i\}_{i=1}^\infty$ là hệ trực chuẩn nếu $(e_i, e_j) = \delta_{ij}$. Với mọi $x \in H$, $c_i = (x, e_i)$ là hệ số Fourier của $x$ và ta có bất đẳng thức Bessel: $\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2$.
- **Hệ trực chuẩn đóng kín và hệ trực chuẩn đầy đủ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 160–161; `Baitap.pdf`, Chương 4, bài 13):**
  - Hệ $\{e_i\}_{i=1}^\infty$ gọi là **đóng kín** trong $H$ nếu mọi phần tử $x \in H$ đều là giới hạn của một dãy các tổ hợp tuyến tính hữu hạn của $\{e_i\}$, tức là $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$ (trong không gian Hilbert đầy đủ, điều này tương đương với khai triển Fourier $x = \sum_{i=1}^\infty (x, e_i)e_i$ và đẳng thức Parseval $\|x\|^2 = \sum_{i=1}^\infty |(x, e_i)|^2$ với mọi $x \in H$).
  - Hệ $\{e_i\}_{i=1}^\infty$ gọi là **đầy đủ** trong $H$ nếu chỉ có vector $0$ trực giao với tất cả các vector của hệ, tức là: nếu $x \in H$ thỏa mãn $(x, e_i) = 0$ với mọi $i \ge 1$ thì $x = 0$.
- **Sự hội tụ của chuỗi trực giao trong không gian Hilbert đầy đủ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 159 & `Baitap.pdf`, Chương 4, bài 8):** Khi $H$ đầy đủ (là không gian Hilbert), chuỗi $\sum_{i=1}^\infty c_i e_i$ hội tụ trong $H$ khi và chỉ khi $\sum_{i=1}^\infty |c_i|^2 < \infty$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phân tích điều kiện đề bài:**
  - Chiều thuận (**Đóng kín $\implies$ Đầy đủ**) đúng trên mọi không gian tiền Hilbert: nếu $x$ trực giao với mọi $e_i$ thì $x$ trực giao với mọi tổ hợp tuyến tính hữu hạn $u \in \operatorname{span}\{e_i\}$, rồi chuyển qua giới hạn bằng tính liên tục của tích vô hướng khi $u_n \to x$ để suy ra $(x, x) = 0$.
  - Chiều đảo (**Đầy đủ $\implies$ Đóng kín**) trong giáo trình HUST (`Tuan_12-15`, trang 17–18; `Baitap.pdf` bài 13) được chứng minh bằng cách xét tổng riêng $s_n = \sum_{i=1}^n (x, e_i)e_i$. Nhờ bất đẳng thức Bessel, $\sum_{i=1}^\infty |(x, e_i)|^2 < \infty$, nên $\{s_n\}$ là dãy Cauchy trong $H$. Tuy nhiên, để khẳng định dãy Cauchy $\{s_n\}$ **hội tụ về một phần tử $y \in H$**, lập luận bắt buộc cần $H$ là **không gian Hilbert (đầy đủ)**!
  - Nếu $H$ chỉ là không gian **tiền Hilbert** (không đầy đủ), chiều đảo nói chung **không đúng** (tồn tại phản ví dụ tường minh ngay cả khi $H$ khả ly).
- **Cách trình bày chuẩn mực:** Trình bày chính xác chứng minh chiều thuận trên không gian tiền Hilbert; ở chiều đảo, trình bày đầy đủ phép chứng minh theo đúng giáo trình HUST khi $H$ là không gian Hilbert khả ly (tức có tính đầy đủ), đồng thời nêu rõ phản ví dụ cho trường hợp không gian tiền Hilbert không đầy đủ để đảm bảo tuyệt đối tính chính xác toán học.

#### 4. Lời giải chuẩn tự luận

Gọi $H$ là không gian tiền Hilbert khả ly trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn) và $E = \operatorname{span}\{e_i\}_{i=1}^\infty$ là bao tuyến tính gồm tất cả các tổ hợp tuyến tính hữu hạn của hệ trực chuẩn $\{e_i\}_{i=1}^\infty$.

Theo giáo trình chuẩn:
- Hệ $\{e_i\}_{i=1}^\infty$ được gọi là **đóng kín** trong $H$ nếu $\overline{E} = H$, tức là với mọi $x \in H$ và mọi $\varepsilon > 0$, tồn tại tổ hợp tuyến tính hữu hạn $u \in E$ sao cho $\|x - u\| < \varepsilon$ (hay tồn tại dãy $\{u_n\} \subset E$ sao cho $\lim_{n\to\infty} u_n = x$).
- Hệ $\{e_i\}_{i=1}^\infty$ được gọi là **đầy đủ** trong $H$ nếu với $x \in H$, điều kiện $(x, e_i) = 0$ với mọi $i \ge 1$ kéo theo $x = 0$.

Ta chứng minh hai chiều tương đương:

**Chiều thuận ($\Rightarrow$): Giả sử hệ $\{e_i\}_{i=1}^\infty$ đóng kín trong không gian tiền Hilbert $H$. Chứng minh hệ $\{e_i\}_{i=1}^\infty$ đầy đủ.**

Lấy $x \in H$ thỏa mãn $(x, e_i) = 0$ với mọi $i \ge 1$.
1. Với mọi tổ hợp tuyến tính hữu hạn $u = \sum_{i=1}^k \alpha_i e_i \in E$ ($\alpha_i \in \mathbb{K}$), do tính tuyến tính của tích vô hướng theo biến thứ hai (hoặc phản tuyến tính trong $\mathbb{C}$), ta có:

$$(x, u) = \left(x, \sum_{i=1}^k \alpha_i e_i\right) = \sum_{i=1}^k \overline{\alpha_i}(x, e_i) = 0$$

(trong đó $\overline{\alpha_i} = \alpha_i$ nếu $\mathbb{K} = \mathbb{R}$).
2. Vì hệ $\{e_i\}_{i=1}^\infty$ đóng kín nên $\overline{E} = H$. Do đó tồn tại dãy $\{u_n\}_{n=1}^\infty \subset E$ sao cho $\lim_{n\to\infty} u_n = x$ theo chuẩn của $H$.
3. Áp dụng bất đẳng thức Cauchy–Schwarz:

$$|(x, x)| = |(x, x - u_n) + (x, u_n)| = |(x, x - u_n)| \le \|x\| \cdot \|x - u_n\| \xrightarrow{n \to \infty} \|x\| \cdot 0 = 0.$$

Suy ra $\|x\|^2 = (x, x) = 0$, kéo theo $x = 0$. Vậy hệ $\{e_i\}_{i=1}^\infty$ đầy đủ trong $H$.

**Chiều đảo ($\Leftarrow$): Giả sử hệ $\{e_i\}_{i=1}^\infty$ đầy đủ. Chứng minh hệ $\{e_i\}_{i=1}^\infty$ đóng kín (trong trường hợp không gian đầy đủ, tức $H$ là không gian Hilbert khả ly theo bài giảng HUST).**

*Lưu ý chặt chẽ về giả thiết đầy đủ của không gian:* Chiều thuận ở trên không cần $H$ đầy đủ, nhưng để dãy tổng riêng Fourier hội tụ trong $H$ ở chiều đảo dưới đây, cần giả thiết $H$ là không gian Hilbert (đầy đủ). (Xem phân tích trường hợp tiền Hilbert không đầy đủ ở phần Lưu ý cuối bài).

Giả sử $H$ là không gian Hilbert khả ly và $\{e_i\}_{i=1}^\infty$ là hệ trực chuẩn đầy đủ trong $H$. Lấy $x \in H$ bất kỳ, đặt $c_i = (x, e_i)$ với $i \ge 1$ và xét dãy tổng riêng:

$$s_n = \sum_{i=1}^n c_i e_i \in E, \quad n \ge 1.$$

1. **Chứng minh bất đẳng thức Bessel và sự hội tụ của $\{s_n\}$:** Với mỗi $n \ge 1$, xét $y_n = x - s_n$. Với mọi $1 \le m \le n$, ta có:

$$(y_n, e_m) = \left(x - \sum_{i=1}^n c_i e_i, e_m\right) = (x, e_m) - \sum_{i=1}^n c_i (e_i, e_m) = c_m - \sum_{i=1}^n c_i \delta_{im} = 0.$$

Do đó $y_n \perp s_n$. Theo định lý Pythagore trong không gian Hilbert:

$$\|x\|^2 = \|y_n + s_n\|^2 = \|y_n\|^2 + \|s_n\|^2 = \|y_n\|^2 + \sum_{i=1}^n |c_i|^2 \ge \sum_{i=1}^n |c_i|^2, \quad \forall n \ge 1.$$

Cho $n \to \infty$, ta thu được bất đẳng thức Bessel $\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2 < \infty$.
Từ điều kiện hội tụ của chuỗi số $\sum_{i=1}^\infty |c_i|^2$, với mọi $m > n \ge 1$:

$$\|s_m - s_n\|^2 = \left\|\sum_{i=n+1}^m c_i e_i\right\|^2 = \sum_{i=n+1}^m |c_i|^2 \xrightarrow{m, n \to \infty} 0.$$

Vậy $\{s_n\}$ là dãy Cauchy trong không gian Hilbert $H$. Vì $H$ đầy đủ nên tồn tại giới hạn $y = \lim_{n\to\infty} s_n = \sum_{i=1}^\infty c_i e_i \in H$.
2. **Chứng minh $x - y \perp e_m$ với mọi $m \ge 1$:** Cố định $m \ge 1$. Với mọi $n \ge m$, ta đã có $(x - s_n, e_m) = 0$. Cho $n \to \infty$ và sử dụng bất đẳng thức Cauchy–Schwarz:

$$|(x - y, e_m)| = |(x - y, e_m) - (x - s_n, e_m)| = |(s_n - y, e_m)| \le \|s_n - y\| \cdot \|e_m\| = \|s_n - y\| \xrightarrow{n \to \infty} 0.$$

Suy ra $(x - y, e_m) = 0$ với mọi $m \ge 1$.
3. **Suy ra $x \in \overline{E}$:** Vì hệ $\{e_i\}_{i=1}^\infty$ đầy đủ nên từ $(x - y, e_m) = 0, \forall m \ge 1$ suy ra $x - y = 0$, tức là $x = y = \lim_{n\to\infty} s_n$. Vì $s_n \in E = \operatorname{span}\{e_i\}_{i=1}^\infty$ với mọi $n \ge 1$, nên $x \in \overline{E}$. Do $x \in H$ bất kỳ, ta có $\overline{E} = H$, tức hệ $\{e_i\}_{i=1}^\infty$ đóng kín.

**Lưu ý về giả thiết "không gian tiền Hilbert khả ly" trong đề bài:**
Nếu $H$ thực sự chỉ là không gian **tiền Hilbert** (không đầy đủ), thì chiều đảo (*Đầy đủ $\implies$ Đóng kín*) **không đúng tổng quát**. Chẳng hạn, xét trong $\ell^2$ (với hệ cơ sở trực chuẩn chính tắc $\{\delta_i\}_{i=1}^\infty$) vector $u = \left(1, \frac{1}{2}, \frac{1}{3}, \dots\right) \in \ell^2$, và đặt $H_0 = \operatorname{span}\bigl(\{u\} \cup \{\delta_i : i \ge 2\}\bigr) \subset \ell^2$ với tích vô hướng cảm sinh từ $\ell^2$. Khi đó $H_0$ là không gian tiền Hilbert khả ly (trùng hợp cả tính khả ly vì chứa tổ hợp hữu tỉ đếm được trù mật trong $H_0$).
- Hệ trực chuẩn $\{\delta_i\}_{i=2}^\infty$ là **đầy đủ** trong $H_0$: nếu $x = c u + \sum_{k=2}^m a_k \delta_k \in H_0$ trực giao với mọi $\delta_i$ ($i \ge 2$), thì với $i > m$ ta có $0 = (x, \delta_i) = \frac{c}{i} \implies c = 0$, sau đó với $2 \le i \le m$ ta có $0 = (x, \delta_i) = a_i \implies x = 0$.
- Tuy nhiên hệ $\{\delta_i\}_{i=2}^\infty$ **không đóng kín** trong $H_0$: vì $u - \delta_1 = \sum_{k=2}^\infty \frac{1}{k}\delta_k \in \overline{\operatorname{span}\{\delta_i\}_{i \ge 2}}^{\,\ell^2}$ nên khoảng cách từ $u$ đến $\operatorname{span}\{\delta_i\}_{i \ge 2}$ trong $H_0$ bằng $\|\delta_1\|_{\ell^2} = 1 > 0$, suy ra $u \notin \overline{\operatorname{span}\{\delta_i\}_{i \ge 2}}^{\,H_0}$.
Do đó, đề bài K60 muốn phát biểu kết quả chuẩn trong giáo trình (`Baitap.pdf`, Chương 4, bài 13) là trên **không gian Hilbert khả ly**. $\blacksquare$

---

### Câu 3

#### 1. Đề bài
Một hàm $f(x)$ xác định trên tập $A \in \mathcal{F}$ ($\sigma$-đại số) gọi là *đo được* trên $A$ nếu $\forall a \in \mathbb{R}$ tập $\{x \in A : f(x) < a\}$ đo được, nghĩa là thuộc $\mathcal{F}$ (1).
CMR: tập $\{x \in A : f(x) < a\}$ có thể thay bằng một trong các tập sau trong định nghĩa (1):
(2) $\forall a \in \mathbb{R}$, tập $\{x \in A : f(x) > a\} \in \mathcal{F}$
(3) $\forall a \in \mathbb{R}$, tập $\{x \in A : f(x) \le a\} \in \mathcal{F}$
(4) $\forall a \in \mathbb{R}$, tập $\{x \in A : f(x) \ge a\} \in \mathcal{F}$

#### 2. Kiến thức sử dụng
- **Tính chất của $\sigma$-đại số $\mathcal{F}$ (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 64–65):** $\sigma$-đại số $\mathcal{F}$ trên tập nền $X$ chứa $\emptyset$ và $X$, đồng thời đóng kín đối với phép lấy phần bù ($E \in \mathcal{F} \implies X \setminus E \in \mathcal{F}$), phép hợp đếm được ($\bigcup_{n=1}^\infty E_n \in \mathcal{F}$), phép giao đếm được ($\bigcap_{n=1}^\infty E_n \in \mathcal{F}$), và phép hiệu hai tập ($E, F \in \mathcal{F} \implies E \setminus F = E \cap (X \setminus F) \in \mathcal{F}$).
- **Hàm số đo được và các điều kiện tương đương (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 77–78):** Hàm $f: A \to \overline{\mathbb{R}}$ (hoặc $f: A \to \mathbb{R}$) xác định trên $A \in \mathcal{F}$ thỏa mãn tính chất đo được thông qua nghịch ảnh của các nửa đường thẳng $(-\infty, a)$, $(a, +\infty)$, $(-\infty, a]$, $[a, +\infty)$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Chiến lược chứng minh:** Thiết lập chuỗi suy diễn khép kín theo vòng tròn $(1) \Rightarrow (4) \Rightarrow (2) \Rightarrow (3) \Rightarrow (1)$ để đảm bảo tất cả các điều kiện đều tương đương đôi một, không bỏ sót bất kỳ chiều nào.
- **Kỹ thuật tập hợp:**
  - Chuyển đổi giữa dấu ngặt/không ngặt đối ngược nhau ($<$ với $\ge$, và $>$ với $\le$) bằng phép lấy phần bù trong $A$: $A \setminus E \in \mathcal{F}$ vì $A \in \mathcal{F}$ và $E \in \mathcal{F}$.
  - Chuyển đổi giữa dấu ngặt và dấu không ngặt cùng chiều ($>$ từ $\ge$, và $<$ từ $\le$) bằng hợp đếm được với bước dịch $\frac{1}{n}$ ($n \in \mathbb{N}^*$). Cần chứng minh đủ hai chiều bao hàm $\subseteq$ và $\supseteq$ cho đẳng thức tập hợp đó (kể cả khi $f$ nhận giá trị trong $\overline{\mathbb{R}} = [-\infty, +\infty]$).
- **Lỗi dễ mất điểm:** Chỉ viết công thức hợp/giao đếm được mà không chứng minh hai chiều bao hàm, hoặc viết $X \setminus \{\dots\}$ thay vì $A \setminus \{\dots\}$ khi $f$ chỉ xác định trên tập $A \in \mathcal{F}$.

#### 4. Lời giải chuẩn tự luận

Gọi $(X, \mathcal{F})$ là không gian đo được và $A \in \mathcal{F}$. Ta xét hàm $f: A \to \overline{\mathbb{R}}$ (nếu $f: A \to \mathbb{R}$ thì lập luận giữ nguyên và không cần xét các điểm nhận $\pm\infty$). Để chứng minh bốn điều kiện $(1), (2), (3), (4)$ là tương đương với nhau, ta chứng minh vòng tròn: $(1) \Rightarrow (4) \Rightarrow (2) \Rightarrow (3) \Rightarrow (1)$.

**1. Chứng minh $(1) \Rightarrow (4)$:**

Giả sử điều kiện $(1)$ đúng, tức là với mọi $a \in \mathbb{R}$, $\{x \in A : f(x) < a\} \in \mathcal{F}$.
Lấy $a \in \mathbb{R}$ bất kỳ. Với mỗi $x \in A$, mệnh đề $f(x) \ge a$ là phủ định của mệnh đề $f(x) < a$, nên ta có:

$$\{x \in A : f(x) \ge a\} = A \setminus \{x \in A : f(x) < a\}.$$

Vì $A \in \mathcal{F}$, $\{x \in A : f(x) < a\} \in \mathcal{F}$ và $\sigma$-đại số $\mathcal{F}$ đóng kín đối với phép hiệu hai tập hợp, suy ra $\{x \in A : f(x) \ge a\} \in \mathcal{F}$. Vậy $(4)$ đúng.

**2. Chứng minh $(4) \Rightarrow (2)$:**

Giả sử điều kiện $(4)$ đúng, tức là với mọi $b \in \mathbb{R}$, $\{x \in A : f(x) \ge b\} \in \mathcal{F}$.
Lấy $a \in \mathbb{R}$ bất kỳ. Ta chứng minh đẳng thức tập hợp sau:

$$\{x \in A : f(x) > a\} = \bigcup_{n=1}^\infty \left\{x \in A : f(x) \ge a + \frac{1}{n}\right\}.$$

- *Bao hàm chiều thuận ($\subseteq$):* Lấy $x \in A$ sao cho $f(x) > a$. Nếu $f(x) = +\infty$ thì $f(x) \ge a + 1 = a + \frac{1}{1}$. Nếu $f(x) \in \mathbb{R}$ thì $f(x) - a > 0$; theo tính chất Archimede của $\mathbb{R}$, tồn tại số nguyên dương $n \ge 1$ sao cho $\frac{1}{n} \le f(x) - a$, tức là $f(x) \ge a + \frac{1}{n}$. Trong mọi trường hợp, $x$ thuộc hợp đếm được ở vế phải.
- *Bao hàm chiều đảo ($\supseteq$):* Lấy $x$ thuộc vế phải, khi đó tồn tại $n \ge 1$ sao cho $x \in A$ và $f(x) \ge a + \frac{1}{n}$. Vì $\frac{1}{n} > 0$ nên $f(x) > a$, suy ra $x$ thuộc vế trái.

Với mỗi $n \ge 1$, đặt $b_n = a + \frac{1}{n} \in \mathbb{R}$. Theo giả thiết $(4)$, tập $\left\{x \in A : f(x) \ge a + \frac{1}{n}\right\} \in \mathcal{F}$ với mọi $n \ge 1$. Vì $\mathcal{F}$ là $\sigma$-đại số (đóng kín đối với phép hợp đếm được), nên:

$$\{x \in A : f(x) > a\} = \bigcup_{n=1}^\infty \left\{x \in A : f(x) \ge a + \frac{1}{n}\right\} \in \mathcal{F}.$$

Vậy $(2)$ đúng.

**3. Chứng minh $(2) \Rightarrow (3)$:**

Giả sử điều kiện $(2)$ đúng, tức là với mọi $a \in \mathbb{R}$, $\{x \in A : f(x) > a\} \in \mathcal{F}$.
Lấy $a \in \mathbb{R}$ bất kỳ. Với mỗi $x \in A$, mệnh đề $f(x) \le a$ là phủ định của mệnh đề $f(x) > a$, nên:

$$\{x \in A : f(x) \le a\} = A \setminus \{x \in A : f(x) > a\}.$$

Vì $A \in \mathcal{F}$ và $\{x \in A : f(x) > a\} \in \mathcal{F}$, áp dụng tính đóng của $\mathcal{F}$ với phép hiệu, ta được $\{x \in A : f(x) \le a\} \in \mathcal{F}$. Vậy $(3)$ đúng.

**4. Chứng minh $(3) \Rightarrow (1)$:**

Giả sử điều kiện $(3)$ đúng, tức là với mọi $b \in \mathbb{R}$, $\{x \in A : f(x) \le b\} \in \mathcal{F}$.
Lấy $a \in \mathbb{R}$ bất kỳ. Ta chứng minh đẳng thức tập hợp sau:

$$\{x \in A : f(x) < a\} = \bigcup_{n=1}^\infty \left\{x \in A : f(x) \le a - \frac{1}{n}\right\}.$$

- *Bao hàm chiều thuận ($\subseteq$):* Lấy $x \in A$ sao cho $f(x) < a$. Nếu $f(x) = -\infty$ thì $f(x) \le a - 1 = a - \frac{1}{1}$. Nếu $f(x) \in \mathbb{R}$ thì $a - f(x) > 0$; theo tính chất Archimede, tồn tại $n \ge 1$ sao cho $\frac{1}{n} \le a - f(x)$, hay $f(x) \le a - \frac{1}{n}$. Vậy $x$ thuộc vế phải.
- *Bao hàm chiều đảo ($\supseteq$):* Lấy $x$ thuộc vế phải, khi đó tồn tại $n \ge 1$ sao cho $x \in A$ và $f(x) \le a - \frac{1}{n}$. Vì $\frac{1}{n} > 0$ nên $f(x) < a$, suy ra $x$ thuộc vế trái.

Với mỗi $n \ge 1$, đặt $c_n = a - \frac{1}{n} \in \mathbb{R}$. Theo giả thiết $(3)$, mỗi tập $\left\{x \in A : f(x) \le a - \frac{1}{n}\right\}$ đều thuộc $\mathcal{F}$. Do $\mathcal{F}$ đóng kín với phép hợp đếm được, ta có:

$$\{x \in A : f(x) < a\} = \bigcup_{n=1}^\infty \left\{x \in A : f(x) \le a - \frac{1}{n}\right\} \in \mathcal{F}.$$

Vậy $(1)$ đúng.

Từ chuỗi $(1) \Rightarrow (4) \Rightarrow (2) \Rightarrow (3) \Rightarrow (1)$, ta kết luận bốn điều kiện $(1), (2), (3), (4)$ là tương đương nhau, tức là có thể thay tập $\{x \in A : f(x) < a\}$ trong định nghĩa $(1)$ bằng bất kỳ tập nào trong ba điều kiện $(2), (3), (4)$. $\blacksquare$

---

### Câu 4

#### 1. Đề bài
Giả sử $A \in \mathcal{L}(H)$ là một toán tử tự liên hợp trong không gian Hilbert $H$. CMR: $\|A^2\| = \|A\|^2$.

#### 2. Kiến thức sử dụng
- **Toán tử hợp thành và chuẩn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 126):** Với $A, B \in \mathcal{L}(H)$, toán tử hợp thành $A \circ B \in \mathcal{L}(H)$ và $\|A \circ B\| \le \|A\| \cdot \|B\|$. Nói riêng với $A^2 = A \circ A$, ta có $\|A^2\| \le \|A\|^2$.
- **Toán tử tự liên hợp (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 172):** Toán tử $A \in \mathcal{L}(H)$ được gọi là tự liên hợp nếu $A^* = A$, tức là $(Ax, y) = (x, Ay)$ với mọi $x, y \in H$.
- **Bất đẳng thức Cauchy–Schwarz (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 153):** $|(x, y)| \le \|x\| \cdot \|y\|$, $\forall x, y \in H$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Chiến lược chứng minh hai bất đẳng thức:**
  - Chiều $\|A^2\| \le \|A\|^2$ luôn đúng với mọi toán tử $A \in \mathcal{L}(H)$ (chưa cần tính tự liên hợp), suy ra ngay từ $\|A(Ax)\| \le \|A\|\|Ax\| \le \|A\|^2\|x\|$.
  - Chiều $\|A\|^2 \le \|A^2\|$ sử dụng tính chất tự liên hợp $A^* = A$ để chuyển tích vô hướng $\|Ax\|^2 = (Ax, Ax)$ thành $(x, A^2 x)$, sau đó dùng bất đẳng thức Cauchy–Schwarz và định nghĩa chuẩn toán tử của $A^2$.
- **Chú ý biên:** Cần xử lý trọn vẹn cả trường hợp $H = \{0\}$ (khi đó $A = 0$ nên $\|A^2\| = \|A\|^2 = 0$) và trường hợp $H \neq \{0\}$ khi lấy $\sup_{\|x\| = 1}$.

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn). Vì $A \in \mathcal{L}(H)$ nên $A^2 = A \circ A \in \mathcal{L}(H)$. Ta chứng minh $\|A^2\| = \|A\|^2$ bằng cách chứng minh hai bất đẳng thức đối chiều.

**Bước 1: Chứng minh $\|A^2\| \le \|A\|^2$.**

Với mọi $x \in H$, vì $A \in \mathcal{L}(H)$ nên ta có tính chất $\|Ay\| \le \|A\| \cdot \|y\|$ với mọi $y \in H$. Áp dụng liên tiếp cho $y = Ax$ và cho $x$:

$$\|A^2x\| = \|A(Ax)\| \le \|A\| \cdot \|Ax\| \le \|A\| \cdot \bigl(\|A\| \cdot \|x\|\bigr) = \|A\|^2 \|x\|, \quad \forall x \in H.$$

Theo định nghĩa chuẩn toán tử (số không âm nhỏ nhất $K$ thỏa mãn $\|A^2 x\| \le K\|x\|, \forall x \in H$), suy ra:

$$\|A^2\| \le \|A\|^2.$$

**Bước 2: Chứng minh $\|A\|^2 \le \|A^2\|$.**

Vì $A$ là toán tử tự liên hợp trên $H$ nên $A^* = A$, tức là $(Ax, y) = (x, Ay)$ với mọi $x, y \in H$.
Với mọi $x \in H$, áp dụng tính tự liên hợp (với $y = Ax$), bất đẳng thức Cauchy–Schwarz và định nghĩa chuẩn của $A^2$, ta có:

$$\|Ax\|^2 = (Ax, Ax) = (x, A(Ax)) = (x, A^2x) \le \|x\| \cdot \|A^2x\| \le \|x\| \cdot \bigl(\|A^2\| \cdot \|x\|\bigr) = \|A^2\| \|x\|^2.$$

Lấy căn bậc hai hai vế (đều không âm), ta thu được:

$$\|Ax\| \le \sqrt{\|A^2\|} \cdot \|x\|, \quad \forall x \in H.$$

Theo định nghĩa chuẩn toán tử của $A$, bất đẳng thức này kéo theo $\|A\| \le \sqrt{\|A^2\|}$, hay bình phương hai vế không âm ta được:

$$\|A\|^2 \le \|A^2\|.$$

**Kết luận:** Từ $\|A^2\| \le \|A\|^2$ và $\|A\|^2 \le \|A^2\|$, suy ra $\|A^2\| = \|A\|^2$. (Đẳng thức cũng hiển nhiên đúng nếu $H = \{0\}$, vì khi đó $\|A\| = \|A^2\| = 0$). $\blacksquare$

---

### Câu 5

#### 1. Đề bài
Giả sử $X, Y, Z$ là những không gian Banach, $\{A_n\}$ là dãy toán tử tuyến tính bị chặn từ $X$ vào $Y$, $\{B_n\}$ là dãy toán tử tuyến tính bị chặn từ $Y$ vào $Z$. Chứng minh rằng nếu dãy $\{A_n\}$ hội tụ điểm đến $A \in \mathcal{L}(X, Y)$ và $\{B_n\}$ hội tụ điểm đến $B \in \mathcal{L}(Y, Z)$ thì dãy $\{B_n \circ A_n\}$ hội tụ điểm đến $B \circ A$.

#### 2. Kiến thức sử dụng
- **Toán tử tuyến tính liên tục hợp thành (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 126):** Nếu $T_1 \in \mathcal{L}(X, Y)$ và $T_2 \in \mathcal{L}(Y, Z)$ thì $T_2 \circ T_1 \in \mathcal{L}(X, Z)$.
- **Sự hội tụ điểm trong $\mathcal{L}(X, Y)$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 124):** Dãy $\{T_n\} \subset \mathcal{L}(X, Y)$ gọi là *hội tụ điểm* đến $T \in \mathcal{L}(X, Y)$ nếu $\lim_{n\to\infty} \|T_n x - Tx\|_Y = 0$ với mọi $x \in X$.
- **Nguyên lý bị chặn đều (Định lý Banach–Steinhaus):** Cho $Y$ là không gian Banach, $Z$ là không gian định chuẩn và họ toán tử $\{B_n\}_{n=1}^\infty \subset \mathcal{L}(Y, Z)$. Nếu với mỗi $y \in Y$, tập $\{\|B_n y\|_Z : n \ge 1\}$ bị chặn (tức $\sup_{n \ge 1} \|B_n y\|_Z < \infty$), thì họ chuẩn toán tử $\{\|B_n\|\}_{n=1}^\infty$ bị chặn đều, tức tồn tại hằng số $M > 0$ sao cho $\|B_n\| \le M$ với mọi $n \ge 1$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Chốt chặn trọng tâm:** Khi tách hiệu $(B_n \circ A_n)(x) - (B \circ A)(x) = B_n(A_n x - Ax) + (B_n - B)(Ax)$, ta có đánh giá:

  $$\|(B_n \circ A_n)(x) - (B \circ A)(x)\|_Z \le \|B_n\| \cdot \|A_n x - Ax\|_Y + \|B_n(Ax) - B(Ax)\|_Z.$$

  Vì $\|B_n\|$ phụ thuộc vào $n$, nếu chỉ biết $\|A_n x - Ax\|_Y \to 0$ thì tích $\|B_n\| \cdot \|A_n x - Ax\|_Y$ chưa chắc tiến về $0$ nếu $\{\|B_n\|\}$ không bị chặn!
- **Vai trò của giả thiết Banach:** Chính nhờ $Y$ là không gian Banach (đầy đủ) và $\{B_n\}$ hội tụ điểm đến $B$ (nên $\{B_n y\}$ bị chặn với mọi $y \in Y$), ta áp dụng được **Định lý Banach–Steinhaus** để khẳng định $\sup_{n \ge 1} \|B_n\| \le M < \infty$. Từ đó kẹp tích $\|B_n\| \cdot \|A_n x - Ax\|_Y \le M \|A_n x - Ax\|_Y \to 0$.
- **Lỗi dễ mất điểm:** Bỏ qua bước chứng minh $\{\|B_n\|\}$ bị chặn mà viết thẳng $\|B_n\|\|A_n x - Ax\| \to 0$; hoặc quên kiểm tra $B_n \circ A_n \in \mathcal{L}(X, Z)$ và $B \circ A \in \mathcal{L}(X, Z)$.

#### 4. Lời giải chuẩn tự luận

**Bước 1: Xác nhận tính tuyến tính liên tục của các toán tử hợp thành.**

Theo giả thiết, với mọi $n \ge 1$, $A_n \in \mathcal{L}(X, Y)$, $B_n \in \mathcal{L}(Y, Z)$, và $A \in \mathcal{L}(X, Y)$, $B \in \mathcal{L}(Y, Z)$. Do hợp thành của hai toán tử tuyến tính liên tục là một toán tử tuyến tính liên tục (vì với mọi $x \in X$, $\|(B_n \circ A_n)(x)\|_Z \le \|B_n\|\|A_n\|\|x\|_X$ và $\|(B \circ A)(x)\|_Z \le \|B\|\|A\|\|x\|_X$), ta có $B_n \circ A_n \in \mathcal{L}(X, Z)$ với mọi $n \ge 1$ và $B \circ A \in \mathcal{L}(X, Z)$.

**Bước 2: Chứng minh dãy chuẩn $\{\|B_n\|\}_{n=1}^\infty$ bị chặn bằng Nguyên lý bị chặn đều.**

Với mỗi phần tử $y \in Y$ cố định, vì dãy $\{B_n\}$ hội tụ điểm đến $B$ nên $\lim_{n\to\infty} B_n y = By$ trong không gian định chuẩn $Z$.
Mọi dãy hội tụ trong không gian định chuẩn đều bị chặn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, trang 12), nên tồn tại hằng số $C_y \ge 0$ (phụ thuộc vào $y$) sao cho:

$$\|B_n y\|_Z \le C_y, \quad \forall n \ge 1.$$

Do $Y$ là **không gian Banach** (đầy đủ), $Z$ là không gian định chuẩn và $\{B_n\}_{n=1}^\infty \subset \mathcal{L}(Y, Z)$ bị chặn điểm tại mọi $y \in Y$, áp dụng **Nguyên lý bị chặn đều (Định lý Banach–Steinhaus)**, ta suy ra dãy chuẩn toán tử $\{\|B_n\|\}_{n=1}^\infty$ bị chặn đều; tức là tồn tại hằng số $M > 0$ sao cho:

$$\|B_n\| \le M, \quad \forall n \ge 1.$$

**Bước 3: Chứng minh $\lim_{n\to\infty} (B_n \circ A_n)(x) = (B \circ A)(x)$ với mọi $x \in X$.**

Lấy $x \in X$ bất kỳ. Sử dụng tính tuyến tính của $B_n$, bất đẳng thức tam giác trong $Z$, tính bị chặn của $B_n$ và kết quả ở Bước 2, ta đánh giá:

$$\begin{aligned}
0 \le \|(B_n \circ A_n)(x) - (B \circ A)(x)\|_Z &= \|B_n(A_n x) - B(Ax)\|_Z \\
&= \|B_n(A_n x) - B_n(Ax) + B_n(Ax) - B(Ax)\|_Z \\
&\le \|B_n(A_n x - Ax)\|_Z + \|B_n(Ax) - B(Ax)\|_Z \\
&\le \|B_n\| \cdot \|A_n x - Ax\|_Y + \|B_n(Ax) - B(Ax)\|_Z \\
&\le M \|A_n x - Ax\|_Y + \|B_n(Ax) - B(Ax)\|_Z.
\end{aligned}$$

Ta xét giới hạn của hai số hạng ở vế phải khi $n \to \infty$:
- Vì $\{A_n\}$ hội tụ điểm đến $A$ nên $\lim_{n\to\infty} \|A_n x - Ax\|_Y = 0$, kéo theo $\lim_{n\to\infty} M \|A_n x - Ax\|_Y = 0$.
- Vì $\{B_n\}$ hội tụ điểm đến $B$, áp dụng tại điểm $y = Ax \in Y$ ta có $\lim_{n\to\infty} \|B_n(Ax) - B(Ax)\|_Z = 0$.

Theo nguyên lý kẹp, ta thu được:

$$\lim_{n\to\infty} \|(B_n \circ A_n)(x) - (B \circ A)(x)\|_Z = 0, \quad \forall x \in X.$$

Vậy dãy $\{B_n \circ A_n\}$ hội tụ điểm đến $B \circ A$. $\blacksquare$

---

## Đề II — Kỳ 20161 (K60) (`GTH_CK_20161_K60.pdf`)

### Câu 1

#### 1. Đề bài
Cho $X$ là không gian định chuẩn. Chứng minh $X$ nhúng tuyến tính đẳng cự vào $X^{**}$, nghĩa là tồn tại ánh xạ tuyến tính $F: X \to X^{**}$ sao cho $\|F(x)\| = \|x\|$.

#### 2. Kiến thức sử dụng
- **Không gian đối ngẫu $X^*$ và đối ngẫu thứ hai $X^{**}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 127):** Với không gian định chuẩn $X$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo bài giảng HUST), không gian liên hợp (đối ngẫu) là $X^* = \mathcal{L}(X, \mathbb{K})$ với chuẩn $\|f\|_{X^*} = \sup_{\|x\|_X = 1}|f(x)|$ (khi $X \neq \{0\}$); không gian đối ngẫu thứ hai là $X^{**} = (X^*)^* = \mathcal{L}(X^*, \mathbb{K})$ với chuẩn $\|\Phi\|_{X^{**}} = \sup_{\|f\|_{X^*} = 1}|\Phi(f)|$ (khi $X^* \neq \{0\}$).
- **Phép nhúng chính tắc $X \hookrightarrow X^{**}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 128, trang 35):** Xác định $F: X \to X^{**}$ bởi $(F(x))(f) = f(x)$ với mọi $x \in X, f \in X^*$.
- **Định lý Hahn–Banach (dạng thác triển phiếm hàm tuyến tính liên tục):** Nếu $M$ là không gian vector con của không gian định chuẩn $X$ và $g_0 \in M^*$ là phiếm hàm tuyến tính liên tục trên $M$, thì tồn tại phiếm hàm tuyến tính liên tục $g \in X^*$ sao cho $g(u) = g_0(u)$ với mọi $u \in M$ và $\|g\|_{X^*} = \|g_0\|_{M^*}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Cấu trúc chứng minh 4 phần bắt buộc (theo slide `Tuan_9-11`, trang 35):**
  1. Xác định công thức của $F$: $(F(x))(f) = f(x)$.
  2. Chứng minh với mỗi $x \in X$, $F(x)$ thực sự là một phần tử thuộc $X^{**}$ (tức là $F(x): X^* \to \mathbb{K}$ tuyến tính và bị chặn), đồng thời thu được đánh giá $\|F(x)\|_{X^{**}} \le \|x\|_X$.
  3. Chứng minh ánh xạ $F: X \to X^{**}$ là ánh xạ tuyến tính.
  4. Chứng minh đánh giá ngược $\|F(x)\|_{X^{**}} \ge \|x\|_X$ với mọi $x \in X$. Tách riêng $x = 0$; với $x \neq 0$, xây dựng phiếm hàm $g_0$ trên không gian con $1$-chiều $M = \operatorname{span}\{x\}$, chứng minh rõ $g_0 \in M^*$ và $\|g_0\|_{M^*} = 1$, rồi dùng Định lý Hahn–Banach mở rộng thành $g \in X^*$ có $\|g\|_{X^*} = 1$ và $g(x) = \|x\|_X$.
- **Lỗi dễ mất điểm:** Quên kiểm tra $F(x) \in X^{**}$ trước khi xét tính tuyến tính của $F$; hoặc dùng Định lý Hahn–Banach mà không kiểm tra $g_0$ tuyến tính và không tính tường minh $\|g_0\|_{M^*} = 1$.

#### 4. Lời giải chuẩn tự luận

Xét không gian định chuẩn $X$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo quy ước chuẩn của bài giảng).

Với mỗi $x \in X$, ta xác định hàm $F(x): X^* \to \mathbb{K}$ theo công thức:

$$(F(x))(f) = f(x), \quad \forall f \in X^*.$$

Ta tiến hành chứng minh theo ba bước:

**Bước 1: Chứng minh với mọi $x \in X$, ta có $F(x) \in X^{**}$ và $\|F(x)\|_{X^{**}} \le \|x\|_X$.**

Cố định $x \in X$:
- *Tính tuyến tính của $F(x)$:* Với mọi $\alpha, \beta \in \mathbb{K}$ và $f, g \in X^*$, theo định nghĩa các phép toán tuyến tính trên $X^*$:

$$(F(x))(\alpha f + \beta g) = (\alpha f + \beta g)(x) = \alpha f(x) + \beta g(x) = \alpha (F(x))(f) + \beta (F(x))(g).$$

Vậy $F(x): X^* \to \mathbb{K}$ là phiếm hàm tuyến tính.
- *Tính bị chặn (liên tục) của $F(x)$:* Với mọi $f \in X^*$, vì $f \in \mathcal{L}(X, \mathbb{K})$, ta có:

$$|(F(x))(f)| = |f(x)| \le \|f\|_{X^*} \cdot \|x\|_X.$$

Do đó $F(x)$ bị chặn (nên liên tục) trên $X^*$, tức là $F(x) \in (X^*)^* = X^{**}$, đồng thời theo định nghĩa chuẩn trong $X^{**}$:

$$\|F(x)\|_{X^{**}} \le \|x\|_X.$$

**Bước 2: Chứng minh $F: X \to X^{**}$ là ánh xạ tuyến tính.**

Lấy $\alpha, \beta \in \mathbb{K}$ và $x, y \in X$ bất kỳ. Với mọi $f \in X^*$, vì $f$ là phiếm hàm tuyến tính trên $X$, ta có:

$$(F(\alpha x + \beta y))(f) = f(\alpha x + \beta y) = \alpha f(x) + \beta f(y) = \alpha (F(x))(f) + \beta (F(y))(f) = \bigl(\alpha F(x) + \beta F(y)\bigr)(f).$$

Do đẳng thức trên đúng với mọi $f \in X^*$, ta suy ra:

$$F(\alpha x + \beta y) = \alpha F(x) + \beta F(y).$$

Vậy $F: X \to X^{**}$ là ánh xạ tuyến tính.

**Bước 3: Chứng minh $\|F(x)\|_{X^{**}} \ge \|x\|_X$ với mọi $x \in X$ (suy ra $\|F(x)\|_{X^{**}} = \|x\|_X$).**

- *Trường hợp $x = 0$:* Theo Bước 1, $0 \le \|F(0)\|_{X^{**}} \le \|0\|_X = 0$, nên $\|F(0)\|_{X^{**}} = 0 = \|0\|_X$.
- *Trường hợp $x \neq 0$:* Xét không gian vector con một chiều $M = \operatorname{span}\{x\} = \{\alpha x : \alpha \in \mathbb{K}\} \subset X$. Vì $x \neq 0$, mọi phần tử $u \in M$ đều viết được một cách duy nhất dưới dạng $u = \alpha x$ ($\alpha \in \mathbb{K}$).
  Định nghĩa phiếm hàm $g_0: M \to \mathbb{K}$ bởi:

$$g_0(\alpha x) = \alpha \|x\|_X, \quad \forall \alpha \in \mathbb{K}.$$

Ta kiểm tra trực tiếp các tính chất của $g_0$:
  1. *Tính tuyến tính:* Với mọi $\lambda_1, \lambda_2 \in \mathbb{K}$ và $u_1 = \alpha_1 x, u_2 = \alpha_2 x \in M$:

$$g_0(\lambda_1 u_1 + \lambda_2 u_2) = g_0\bigl((\lambda_1 \alpha_1 + \lambda_2 \alpha_2)x\bigr) = (\lambda_1 \alpha_1 + \lambda_2 \alpha_2)\|x\|_X = \lambda_1 g_0(u_1) + \lambda_2 g_0(u_2).$$

  2. *Tính bị chặn và chuẩn $\|g_0\|_{M^*} = 1$:* Với mọi $u = \alpha x \in M$, ta có $|g_0(u)| = |\alpha|\|x\|_X = \|\alpha x\|_X = \|u\|_X$. Từ đó $g_0 \in M^*$ và $\|g_0\|_{M^*} \le 1$. Mặt khác, tại $u_0 = x \in M$ (có $\|u_0\|_X = \|x\|_X > 0$), ta có $|g_0(x)| = \|x\|_X$, nên $\|g_0\|_{M^*} \ge \frac{|g_0(x)|}{\|x\|_X} = 1$. Do đó $\|g_0\|_{M^*} = 1$.

  Áp dụng **Định lý Hahn–Banach** cho không gian con $M \subset X$ và phiếm hàm $g_0 \in M^*$, tồn tại một phiếm hàm tuyến tính liên tục $g \in X^*$ sao cho $g|_M = g_0$ và $\|g\|_{X^*} = \|g_0\|_{M^*} = 1$.
  Khi đó, $g \neq 0$ (do $\|g\|_{X^*} = 1$) và $g(x) = g_0(x) = \|x\|_X$, nên:

$$\|F(x)\|_{X^{**}} = \sup_{f \in X^*,\, f \neq 0} \frac{|(F(x))(f)|}{\|f\|_{X^*}} \ge \frac{|(F(x))(g)|}{\|g\|_{X^*}} = \frac{|g(x)|}{1} = \|x\|_X.$$

Kết hợp với bất đẳng thức $\|F(x)\|_{X^{**}} \le \|x\|_X$ ở Bước 1, ta thu được $\|F(x)\|_{X^{**}} = \|x\|_X$ với mọi $x \in X$.

Vì $F: X \to X^{**}$ là ánh xạ tuyến tính và bảo toàn chuẩn $\|F(x) - F(y)\|_{X^{**}} = \|F(x - y)\|_{X^{**}} = \|x - y\|_X$ với mọi $x, y \in X$ (suy ra $F$ cũng là đơn ánh), $F$ là phép nhúng tuyến tính đẳng cự từ $X$ vào $X^{**}$. $\blacksquare$

---

### Câu 2

#### 1. Đề bài
Gọi $A^*$ là toán tử liên hợp của toán tử tuyến tính liên tục $A$ trong không gian Hilbert $H$. Chứng minh rằng $A^{**} = A$ và $\|A^{**}\| = \|A\|$.

#### 2. Kiến thức sử dụng
- **Toán tử liên hợp và tính chất (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 169–171):** Với $A \in \mathcal{L}(H)$, toán tử liên hợp $A^*: H \to H$ xác định duy nhất bởi $(Ax, y) = (x, A^*y), \forall x, y \in H$. Toán tử $A^*$ cũng thuộc $\mathcal{L}(H)$, do đó có thể xác định tiếp toán tử liên hợp bậc hai $A^{**} = (A^*)^*: H \to H$ qua hệ thức $(A^*y, x) = (y, A^{**}x), \forall x, y \in H$.
- **Chuẩn toán tử trên không gian Hilbert (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 118–119):** Với $T \in \mathcal{L}(H)$, $\|T\| = \inf\{K \ge 0 : \|Tx\| \le K\|x\|, \forall x \in H\}$ (và bằng $\sup_{\|x\|=1}\|Tx\|$ khi $H \neq \{0\}$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Yêu cầu tiên quyết:** Để $A^{**} = (A^*)^*$ tồn tại theo định nghĩa, trước hết phải chứng minh $A^* \in \mathcal{L}(H)$ (tuyến tính và liên tục). Do đây là Đề II (độc lập với Đề I), ta chứng minh đầy đủ tính chất $A^* \in \mathcal{L}(H)$ trước khi định nghĩa $A^{**}$.
- **Chứng minh $A^{**} = A$:** Xuất phát từ $(y, A^{**}x)$ với $x, y \in H$ bất kỳ, sử dụng liên tiếp định nghĩa của $A^{**}$, tính đối xứng (hoặc đối xứng liên hợp trong $\mathbb{C}$) của tích vô hướng, và định nghĩa của $A^*$ để biến đổi $(y, A^{**}x) = (y, Ax)$. Sau đó chọn $y = A^{**}x - Ax$ để kết luận $A^{**}x = Ax$.
- **Chứng minh $\|A^{**}\| = \|A\|$:** Từ đồng nhất toán tử $A^{**} = A$ trên $H$, chuẩn của chúng bằng nhau trực tiếp theo định nghĩa chuẩn toán tử.

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn; nếu $\mathbb{K} = \mathbb{C}$ thì tích vô hướng thỏa mãn $(u, v) = \overline{(v, u)}$, tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai).

**Bước 1: Chứng minh $A^* \in \mathcal{L}(H)$ để đảm bảo $A^{**} = (A^*)^*$ xác định tốt.**

Theo định nghĩa toán tử liên hợp của $A \in \mathcal{L}(H)$, ta có $(Ax, y) = (x, A^*y)$ với mọi $x, y \in H$.
- *Tính tuyến tính của $A^*$:* Lấy $\alpha, \beta \in \mathbb{K}$, $y_1, y_2 \in H$ và $x \in H$ bất kỳ.
  - Với $\mathbb{K} = \mathbb{R}$:

$$(x, A^*(\alpha y_1 + \beta y_2)) = (Ax, \alpha y_1 + \beta y_2) = \alpha(Ax, y_1) + \beta(Ax, y_2) = \alpha(x, A^*y_1) + \beta(x, A^*y_2) = (x, \alpha A^*y_1 + \beta A^*y_2).$$

  - (Với $\mathbb{K} = \mathbb{C}$: $(Ax, \alpha y_1 + \beta y_2) = \overline{\alpha}(Ax, y_1) + \overline{\beta}(Ax, y_2) = \overline{\alpha}(x, A^*y_1) + \overline{\beta}(x, A^*y_2) = (x, \alpha A^*y_1 + \beta A^*y_2)$).

  Suy ra $\bigl(x, A^*(\alpha y_1 + \beta y_2) - \alpha A^*y_1 - \beta A^*y_2\bigr) = 0$ với mọi $x \in H$. Chọn $x = A^*(\alpha y_1 + \beta y_2) - \alpha A^*y_1 - \beta A^*y_2$ cho ta $\|x\|^2 = 0$, nên $A^*(\alpha y_1 + \beta y_2) = \alpha A^*y_1 + \beta A^*y_2$.
- *Tính liên tục (bị chặn) của $A^*$:* Với mọi $y \in H$, theo bất đẳng thức Cauchy–Schwarz:

$$\|A^*y\|^2 = (A^*y, A^*y) = (A(A^*y), y) \le \|A(A^*y)\| \cdot \|y\| \le \|A\| \cdot \|A^*y\| \cdot \|y\|.$$

Nếu $A^*y = 0$ thì $\|A^*y\| = 0 \le \|A\| \cdot \|y\|$; nếu $A^*y \neq 0$, chia hai vế cho $\|A^*y\| > 0$ ta cũng có $\|A^*y\| \le \|A\| \cdot \|y\|$. Vậy $A^*$ tuyến tính và bị chặn, tức $A^* \in \mathcal{L}(H)$.

**Bước 2: Chứng minh $A^{**} = A$.**

Vì $A^* \in \mathcal{L}(H)$, tồn tại duy nhất toán tử liên hợp $A^{**} = (A^*)^*: H \to H$ (cũng là toán tử tuyến tính liên tục trên $H$ khi áp dụng Bước 1 cho $A^*$) thỏa mãn hệ thức:

$$(A^*y, x) = (y, A^{**}x), \quad \forall x, y \in H.$$

Lấy $x, y \in H$ bất kỳ:
- Trong trường hợp $\mathbb{K} = \mathbb{R}$, nhờ tính đối xứng $(u, v) = (v, u)$ của tích vô hướng thực:

$$(y, A^{**}x) = (A^*y, x) = (x, A^*y) = (Ax, y) = (y, Ax).$$

- (Trong trường hợp $\mathbb{K} = \mathbb{C}$, nhờ tính chất $(u, v) = \overline{(v, u)}$ của tích vô hướng phức, ta có $(y, A^{**}x) = (A^*y, x) = \overline{(x, A^*y)} = \overline{(Ax, y)} = (y, Ax)$).

Từ đẳng thức $(y, A^{**}x) = (y, Ax)$ suy ra:

$$(y, A^{**}x - Ax) = 0, \quad \forall y \in H.$$

Với $x \in H$ cố định, chọn $y = A^{**}x - Ax \in H$, ta thu được:

$$\|A^{**}x - Ax\|^2 = (A^{**}x - Ax, A^{**}x - Ax) = 0 \implies A^{**}x = Ax.$$

Vì điều này đúng với mọi $x \in H$ và cả hai toán tử đều có cùng miền xác định là $H$, ta kết luận:

$$A^{**} = A.$$

**Bước 3: Chứng minh $\|A^{**}\| = \|A\|$.**

Vì $A^{**} = A$, với mọi $x \in H$ ta có $\|A^{**}x\| = \|Ax\|$. Do đó, theo định nghĩa chuẩn toán tử:
- Nếu $H = \{0\}$ thì $\|A^{**}\| = \|A\| = 0$.
- Nếu $H \neq \{0\}$ thì:

$$\|A^{**}\| = \sup_{\|x\| = 1} \|A^{**}x\| = \sup_{\|x\| = 1} \|Ax\| = \|A\|.$$

Vậy $A^{**} = A$ và $\|A^{**}\| = \|A\|$. $\blacksquare$

---

### Câu 3

#### 1. Đề bài
Giả sử $f_n \xrightarrow{\mu} f$ và $f_n \xrightarrow{\mu} g$. Chứng minh rằng $f \sim g$.

#### 2. Kiến thức sử dụng
- **Hội tụ theo độ đo (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 84):** Trên không gian đo $(X, \mathcal{F}, \mu)$, dãy hàm đo được, hữu hạn (hoặc hữu hạn h.k.n.) $\{f_n\}$ được gọi là *hội tụ theo độ đo* đến hàm đo được, hữu hạn (h.k.n.) $f$, ký hiệu $f_n \xrightarrow{\mu} f$, nếu:

$$\forall \varepsilon > 0, \quad \lim_{n \to \infty} \mu\bigl(\{x \in X : |f_n(x) - f(x)| \ge \varepsilon\}\bigr) = 0.$$

- **Tính bằng nhau hầu khắp nơi (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 84–85; `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 146):** Ký hiệu $f \sim g$ nghĩa là $f = g$ hầu khắp nơi (h.k.n.) trên $X$, tức là $\mu\bigl(\{x \in X : f(x) \neq g(x)\}\bigr) = 0$.
- **Tính chất của độ đo (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 67):** Tính đơn điệu ($A \subseteq B \implies \mu(A) \le \mu(B)$) và tính dưới $\sigma$-cộng tính ($\mu\bigl(\bigcup_{k=1}^\infty E_k\bigr) \le \sum_{k=1}^\infty \mu(E_k)$ với $E_k \in \mathcal{F}$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Phân tích cấu trúc tập $\{x \in X : f(x) \neq g(x)\}$:**
  Ta cần chứng minh $\mu(\{x \in X : f(x) \neq g(x)\}) = 0$. Không thể cho $\varepsilon \to 0$ trực tiếp trong $\mu(\{|f - g| \ge \varepsilon\})$ nếu chưa biểu diễn tập này thành hợp đếm được.
- **Cách xử lý chuẩn:**
  1. Xét tập $E = \{x \in X : f(x) \neq g(x)\} = \{x \in X : |f(x) - g(x)| > 0\}$. (Nếu $f, g$ chỉ hữu hạn h.k.n. trên $X$, bỏ đi tập $N_0 \in \mathcal{F}$ có $\mu(N_0) = 0$ nơi $f$ hoặc $g$ nhận $\pm\infty$).
  2. Biểu diễn $E = \bigcup_{k=1}^\infty E_k$ với $E_k = \left\{x \in X : |f(x) - g(x)| \ge \frac{1}{k}\right\} \in \mathcal{F}$.
  3. Dùng bất đẳng thức tam giác $|f(x) - g(x)| \le |f(x) - f_n(x)| + |f_n(x) - g(x)|$ để kẹp $E_k$ nằm trong hợp của hai tập $\left\{|f_n - f| \ge \frac{1}{2k}\right\}$ và $\left\{|f_n - g| \ge \frac{1}{2k}\right\}$, rồi cho $n \to \infty$ để suy ra $\mu(E_k) = 0$ với mọi $k \ge 1$.
  4. Dùng tính dưới $\sigma$-cộng tính của $\mu$ suy ra $\mu(E) = 0$.
- **Ưu điểm của hướng này:** Không cần giả thiết độ đo $\mu$ phải đủ (khác với cách trích dãy con hội tụ h.k.n. vốn phải đảm bảo tập con của tập độ đo $0$ vẫn đo được).

#### 4. Lời giải chuẩn tự luận

Xét không gian đo $(X, \mathcal{F}, \mu)$ và các hàm $f_n, f, g$ đo được, hữu hạn trên $X$ (nếu $f_n, f, g$ hữu hạn h.k.n., gọi $N_0 \in \mathcal{F}$ là hợp của các tập nơi chúng nhận giá trị $\pm\infty$; khi đó $\mu(N_0) = 0$ và ta xét trên $X \setminus N_0 \in \mathcal{F}$).

Ta cần chứng minh $f \sim g$, tức là chứng minh tập $E = \{x \in X : f(x) \neq g(x)\}$ thuộc $\mathcal{F}$ và có độ đo $\mu(E) = 0$.

**Bước 1: Biểu diễn tập $E$ thành hợp đếm được các tập đo được.**

Vì $f, g$ đo được và hữu hạn nên hiệu $f - g$ và $|f - g|$ đều là các hàm đo được trên $X$. Do đó với mọi $k \in \mathbb{N}^*$, tập:

$$E_k = \left\{x \in X : |f(x) - g(x)| \ge \frac{1}{k}\right\} \in \mathcal{F}.$$

Ta kiểm tra đẳng thức tập hợp:

$$E = \{x \in X : f(x) \neq g(x)\} = \{x \in X : |f(x) - g(x)| > 0\} = \bigcup_{k=1}^\infty E_k.$$

- Nếu $x \in E$, thì $|f(x) - g(x)| > 0$; theo tính chất Archimede của $\mathbb{R}$, tồn tại $k \in \mathbb{N}^*$ sao cho $|f(x) - g(x)| \ge \frac{1}{k}$, suy ra $x \in E_k \subseteq \bigcup_{k=1}^\infty E_k$.
- Ngược lại, nếu $x \in \bigcup_{k=1}^\infty E_k$ thì tồn tại $k \ge 1$ sao cho $|f(x) - g(x)| \ge \frac{1}{k} > 0$, nên $f(x) \neq g(x)$, tức $x \in E$.

Vì $E_k \in \mathcal{F}$ với mọi $k \ge 1$, suy ra $E = \bigcup_{k=1}^\infty E_k \in \mathcal{F}$.

**Bước 2: Chứng minh $\mu(E_k) = 0$ với mọi $k \in \mathbb{N}^*$.**

Cố định $k \in \mathbb{N}^*$. Với mọi $n \ge 1$ và mọi $x \in E_k$, áp dụng bất đẳng thức tam giác ta có:

$$\frac{1}{k} \le |f(x) - g(x)| \le |f(x) - f_n(x)| + |f_n(x) - g(x)|.$$

Nếu đồng thời $|f_n(x) - f(x)| < \frac{1}{2k}$ và $|f_n(x) - g(x)| < \frac{1}{2k}$ thì tổng của chúng nhỏ hơn $\frac{1}{k}$, vô lý. Do đó, với mọi $n \ge 1$:

$$E_k \subseteq \left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\} \cup \left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}.$$

Hai tập ở vế phải đều thuộc $\mathcal{F}$ vì $f_n, f, g$ đo được và hữu hạn. Áp dụng tính đơn điệu và tính dưới cộng tính hữu hạn của độ đo $\mu$, ta thu được với mọi $n \ge 1$:

$$0 \le \mu(E_k) \le \mu\left(\left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\}\right) + \mu\left(\left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}\right).$$

Theo giả thiết $f_n \xrightarrow{\mu} f$ và $f_n \xrightarrow{\mu} g$, chọn $\varepsilon = \frac{1}{2k} > 0$, ta có:

$$\lim_{n \to \infty} \mu\left(\left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\}\right) = 0 \quad \text{và} \quad \lim_{n \to \infty} \mu\left(\left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}\right) = 0.$$

Cho $n \to \infty$ trong bất đẳng thức trên (vế trái $\mu(E_k)$ không phụ thuộc vào $n$), theo nguyên lý kẹp ta suy ra $\mu(E_k) = 0$.

**Bước 3: Kết luận $\mu(E) = 0$.**

Áp dụng tính dưới $\sigma$-cộng tính của độ đo $\mu$ cho hợp $E = \bigcup_{k=1}^\infty E_k$:

$$0 \le \mu(E) \le \sum_{k=1}^\infty \mu(E_k) = \sum_{k=1}^\infty 0 = 0.$$

Suy ra $\mu(E) = 0$ (nếu chỉ xét trên $X \setminus N_0$ thì $\{x \in X : f(x) \neq g(x)\} \subseteq E \cup N_0$ cũng có độ đo $0$). Vậy $f = g$ hầu khắp nơi trên $X$, hay $f \sim g$. $\blacksquare$

---

### Câu 4

#### 1. Đề bài
Xét tính compact của toán tử $A: C[0, 1] \to C[0, 1]$ xác định bởi: $(Ax)(t) = tx(t)$.

#### 2. Kiến thức sử dụng
- **Không gian Banach $C[0, 1]$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 105, 108):** Tập các hàm số thực liên tục trên $[0, 1]$ là không gian Banach với chuẩn $\sup$: $\|x\| = \max_{t \in [0, 1]} |x(t)|$.
- **Toán tử compact (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 174; `Baitap.pdf`, Chương 4, bài 31):** Cho $X, Y$ là các không gian Banach. Toán tử tuyến tính $A: X \to Y$ là *toán tử compact* nếu biến mọi tập bị chặn thành tập compact tương đối, tức là tương đương: với mọi dãy bị chặn $\{x_n\} \subset X$, dãy ảnh $\{Ax_n\} \subset Y$ chứa một dãy con hội tụ trong $Y$.
- **Liên hệ hội tụ đều và hội tụ điểm (`Tuan_1-5_Khong_gian_metric.pdf`, mục 53):** Nếu $y_k \to y$ trong $C[0, 1]$ (theo chuẩn $\sup$, tức hội tụ đều trên $[0, 1]$), thì $\lim_{k\to\infty} y_k(t) = y(t)$ với mọi $t \in [0, 1]$ và hàm giới hạn $y$ bắt buộc phải liên tục trên $[0, 1]$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận định kết quả:** Toán tử nhân $A$ bởi hàm $\varphi(t) = t$ trên $C[0, 1]$ **không** phải là toán tử compact.
- **Hai bước trình bày:**
  1. Kiểm tra $A$ xác định tốt từ $C[0, 1]$ vào $C[0, 1]$, là toán tử tuyến tính và bị chặn (liên tục), với $\|A\| = 1$.
  2. Chỉ ra một dãy bị chặn cụ thể $\{x_n\} \subset C[0, 1]$ — tự nhiên nhất là $x_n(t) = t^n$ ($n \ge 1$) — sao cho $\{Ax_n\}$ không có dãy con hội tụ trong $C[0, 1]$ (chứng minh bằng phản chứng: giới hạn điểm của bất kỳ dãy con nào là hàm gián đoạn tại $t = 1$, không thuộc $C[0, 1]$).
- **Ghi chú thêm (kiểm tra chéo bằng Arzelà–Ascoli):** Có thể thấy rõ $A(\overline{B}(0, 1))$ chứa dãy $\{t^{n+1}\}_{n=1}^\infty$ không đồng liên tục đều tại $t = 1$, nên theo Định lý Arzelà–Ascoli thì $A(\overline{B}(0, 1))$ không compact tương đối. Cách dùng phản chứng giới hạn điểm vừa sơ cấp, trực tiếp vừa không cần kiểm tra ngược lại định lý.

#### 4. Lời giải chuẩn tự luận

Trong không gian $C[0, 1]$, ta sử dụng chuẩn $\sup$ chuẩn mực: $\|x\| = \max_{t \in [0, 1]} |x(t)|$, làm $C[0, 1]$ trở thành không gian Banach.

**Bước 1: Kiểm tra $A$ là toán tử tuyến tính liên tục trên $C[0, 1]$.**

- Với mỗi $x \in C[0, 1]$, hàm $(Ax)(t) = tx(t)$ là tích của hai hàm liên tục trên $[0, 1]$ nên $Ax \in C[0, 1]$.
- *Tính tuyến tính:* Với mọi $\alpha, \beta \in \mathbb{R}$, $x, y \in C[0, 1]$ và $t \in [0, 1]$:

$$\bigl(A(\alpha x + \beta y)\bigr)(t) = t\bigl(\alpha x(t) + \beta y(t)\bigr) = \alpha tx(t) + \beta ty(t) = \alpha(Ax)(t) + \beta(Ay)(t),$$

nên $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$.
- *Tính bị chặn (liên tục):* Với mọi $x \in C[0, 1]$ và $t \in [0, 1]$, vì $0 \le t \le 1$ nên $|(Ax)(t)| = t|x(t)| \le \|x\|$. Lấy $\max_{t \in [0, 1]}$ hai vế, ta được $\|Ax\| \le \|x\|$. Do đó $A \in \mathcal{L}(C[0, 1])$ (hơn nữa với $x_0(t) \equiv 1$, $\|x_0\| = 1$ và $\|Ax_0\| = \max_{t \in [0, 1]} t = 1$, nên $\|A\| = 1$).

**Bước 2: Chứng minh $A$ không phải là toán tử compact.**

Xét dãy hàm $\{x_n\}_{n=1}^\infty \subset C[0, 1]$ xác định bởi:

$$x_n(t) = t^n, \quad t \in [0, 1], \; n \ge 1.$$

Với mỗi $n \ge 1$, $x_n$ là hàm đa thức nên $x_n \in C[0, 1]$, đồng thời:

$$\|x_n\| = \max_{t \in [0, 1]} |t^n| = 1.$$

Suy ra $\{x_n\}_{n=1}^\infty$ là một dãy bị chặn trong $C[0, 1]$.

Ảnh của dãy này qua toán tử $A$ là:

$$(Ax_n)(t) = t \cdot t^n = t^{n+1}, \quad t \in [0, 1], \; n \ge 1.$$

Giả sử phản chứng rằng $A$ là toán tử compact. Khi đó từ dãy bị chặn $\{x_n\}_{n=1}^\infty$, dãy ảnh $\{Ax_n\}_{n=1}^\infty$ phải trích ra được một dãy con $\{Ax_{n_k}\}_{k=1}^\infty$ (với $n_1 < n_2 < \dots$) hội tụ trong $C[0, 1]$ đến một hàm $y \in C[0, 1]$, nghĩa là:

$$\lim_{k \to \infty} \|Ax_{n_k} - y\| = \lim_{k \to \infty} \max_{t \in [0, 1]} |t^{n_k + 1} - y(t)| = 0.$$

Vì $|t^{n_k + 1} - y(t)| \le \|Ax_{n_k} - y\|$ với mọi $t \in [0, 1]$, nên với mọi $t \in [0, 1]$ cố định ta phải có $\lim_{k\to\infty} t^{n_k + 1} = y(t)$. Tính trực tiếp giới hạn điểm này (lưu ý $n_k + 1 \to +\infty$ khi $k \to \infty$):
- Nếu $0 \le t < 1$: $\lim_{k\to\infty} t^{n_k + 1} = 0$, nên $y(t) = 0$.
- Nếu $t = 1$: $1^{n_k + 1} = 1$ với mọi $k \ge 1$, nên $y(1) = 1$.

Vậy hàm giới hạn $y$ xác định bởi:

$$y(t) = \begin{cases} 0 & \text{nếu } 0 \le t < 1, \\ 1 & \text{nếu } t = 1. \end{cases}$$

Tuy nhiên $\lim_{t \to 1^-} y(t) = 0 \neq 1 = y(1)$, chứng tỏ $y$ gián đoạn tại $t = 1$, tức là $y \notin C[0, 1]$, mâu thuẫn với giả thiết $y \in C[0, 1]$.

Do đó $\{Ax_n\}_{n=1}^\infty$ không có dãy con hội tụ trong $C[0, 1]$.

**Kết luận:** Toán tử $A: C[0, 1] \to C[0, 1]$ xác định bởi $(Ax)(t) = tx(t)$ **không** là toán tử compact. $\blacksquare$

---

### Câu 5

#### 1. Đề bài
Giả sử $\{x_n\}$ và $\{y_n\}$ là $2$ dãy phần tử của hình cầu đóng đơn vị trong không gian Hilbert $H$ thỏa mãn điều kiện $\lim_{n\to\infty} \langle x_n, y_n \rangle = 1$. CMR:

a) $\lim_{n\to\infty} \|x_n\| = 1$, $\lim_{n\to\infty} \|y_n\| = 1$

b) $\lim_{n\to\infty} \|x_n - y_n\| = 0$.

#### 2. Kiến thức sử dụng
- **Hình cầu đóng đơn vị (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 7):** Trong không gian định chuẩn / Hilbert $H$, hình cầu đóng đơn vị tâm $0$ bán kính $1$ là $\overline{B}(0, 1) = \{x \in H : \|x\| \le 1\}$.
- **Bất đẳng thức Cauchy–Schwarz (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 153):** $|\langle x, y \rangle| \le \|x\| \cdot \|y\|$, $\forall x, y \in H$.
- **Khai triển bình phương chuẩn theo tích vô hướng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 152–153):** Trong không gian Hilbert thực ($\mathbb{K} = \mathbb{R}$), $\|x - y\|^2 = \|x\|^2 - 2\langle x, y \rangle + \|y\|^2$; trong không gian Hilbert phức ($\mathbb{K} = \mathbb{C}$), $\|x - y\|^2 = \|x\|^2 - 2\operatorname{Re}\langle x, y \rangle + \|y\|^2$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý a):** Từ điều kiện $x_n, y_n \in \overline{B}(0, 1)$ ta có $\|x_n\| \le 1$ và $\|y_n\| \le 1$. Kết hợp với bất đẳng thức Cauchy–Schwarz $|\langle x_n, y_n \rangle| \le \|x_n\|\|y_n\|$, ta kẹp được riêng từng chuẩn: $|\langle x_n, y_n \rangle| \le \|x_n\| \le 1$ và $|\langle x_n, y_n \rangle| \le \|y_n\| \le 1$. Chú ý trình bày đầy đủ cả hai đánh giá cho $\|x_n\|$ và $\|y_n\|$ theo nguyên lý kẹp.
- **Ý b):** Khai triển trực tiếp $\|x_n - y_n\|^2$ theo $\|x_n\|^2$, $\|y_n\|^2$ và $\langle x_n, y_n \rangle$ (hoặc $\operatorname{Re}\langle x_n, y_n \rangle$ để đúng cho cả trường $\mathbb{R}$ và $\mathbb{C}$), rồi chuyển qua giới hạn bằng kết quả của ý (a) và giả thiết $\lim_{n\to\infty}\langle x_n, y_n \rangle = 1$.

#### 4. Lời giải chuẩn tự luận

Theo giả thiết, $\{x_n\}$ và $\{y_n\}$ nằm trong hình cầu đóng đơn vị $\overline{B}(0, 1) = \{z \in H : \|z\| \le 1\}$, nên với mọi $n \ge 1$ ta có:

$$0 \le \|x_n\| \le 1 \quad \text{và} \quad 0 \le \|y_n\| \le 1.$$

**a) Chứng minh $\lim_{n\to\infty} \|x_n\| = 1$ và $\lim_{n\to\infty} \|y_n\| = 1$.**

Vì $\lim_{n\to\infty} \langle x_n, y_n \rangle = 1$ và hàm trị tuyệt đối (hoặc module trên $\mathbb{C}$) liên tục, ta có:

$$\lim_{n\to\infty} |\langle x_n, y_n \rangle| = |1| = 1.$$

Áp dụng bất đẳng thức Cauchy–Schwarz trong không gian Hilbert $H$:

$$|\langle x_n, y_n \rangle| \le \|x_n\| \cdot \|y_n\|, \quad \forall n \ge 1.$$

1. Do $\|y_n\| \le 1$ và $\|x_n\| \ge 0$, ta suy ra:

$$|\langle x_n, y_n \rangle| \le \|x_n\| \cdot \|y_n\| \le \|x_n\| \cdot 1 = \|x_n\| \le 1, \quad \forall n \ge 1.$$

Cho $n \to \infty$, vì $\lim_{n\to\infty} |\langle x_n, y_n \rangle| = 1$, theo nguyên lý kẹp ta thu được:

$$\lim_{n\to\infty} \|x_n\| = 1.$$

2. Do $\|x_n\| \le 1$ và $\|y_n\| \ge 0$, ta cũng suy ra:

$$|\langle x_n, y_n \rangle| \le \|x_n\| \cdot \|y_n\| \le 1 \cdot \|y_n\| = \|y_n\| \le 1, \quad \forall n \ge 1.$$

Cho $n \to \infty$, vì $\lim_{n\to\infty} |\langle x_n, y_n \rangle| = 1$, theo nguyên lý kẹp ta thu được:

$$\lim_{n\to\infty} \|y_n\| = 1.$$

**b) Chứng minh $\lim_{n\to\infty} \|x_n - y_n\| = 0$.**

Với mọi $n \ge 1$, khai triển bình phương chuẩn của hiệu $x_n - y_n$:
- Trong trường hợp $H$ là không gian Hilbert thực ($\mathbb{K} = \mathbb{R}$):

$$\|x_n - y_n\|^2 = \langle x_n - y_n, x_n - y_n \rangle = \langle x_n, x_n \rangle - \langle x_n, y_n \rangle - \langle y_n, x_n \rangle + \langle y_n, y_n \rangle = \|x_n\|^2 - 2\langle x_n, y_n \rangle + \|y_n\|^2.$$

- (Trong trường hợp $H$ là không gian Hilbert phức ($\mathbb{K} = \mathbb{C}$), vì $\langle y_n, x_n \rangle = \overline{\langle x_n, y_n \rangle}$ nên $\langle x_n, y_n \rangle + \langle y_n, x_n \rangle = 2\operatorname{Re}\langle x_n, y_n \rangle$, do đó $\|x_n - y_n\|^2 = \|x_n\|^2 - 2\operatorname{Re}\langle x_n, y_n \rangle + \|y_n\|^2$; hơn nữa từ $\lim_{n\to\infty} \langle x_n, y_n \rangle = 1$ suy ra $\lim_{n\to\infty} \operatorname{Re}\langle x_n, y_n \rangle = 1$).

Từ kết quả câu (a), ta có $\lim_{n\to\infty} \|x_n\|^2 = 1^2 = 1$ và $\lim_{n\to\infty} \|y_n\|^2 = 1^2 = 1$. Kết hợp với giả thiết $\lim_{n\to\infty} \langle x_n, y_n \rangle = 1$, chuyển qua giới hạn khi $n \to \infty$ ta thu được:

$$\lim_{n\to\infty} \|x_n - y_n\|^2 = \lim_{n\to\infty} \|x_n\|^2 - 2 \lim_{n\to\infty} \operatorname{Re}\langle x_n, y_n \rangle + \lim_{n\to\infty} \|y_n\|^2 = 1 - 2 \cdot 1 + 1 = 0$$

(trong $\mathbb{R}$, $\operatorname{Re}\langle x_n, y_n \rangle = \langle x_n, y_n \rangle$).

Vì $\|x_n - y_n\| = \sqrt{\|x_n - y_n\|^2}$ và hàm căn bậc hai liên tục tại $0$, suy ra:

$$\lim_{n\to\infty} \|x_n - y_n\| = 0. \quad \blacksquare$$
