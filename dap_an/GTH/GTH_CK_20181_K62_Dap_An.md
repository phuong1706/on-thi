# Đáp Án Chi Tiết — Kỳ 20181 (K62 — Đề 1 & Đề 2) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20181_K62.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20181 (K62) (`GTH_CK_20181_K62.pdf`)

### Câu 1 (2,5 điểm)

#### 1. Đề bài
CMR mọi toán tử tuyến tính, có đồ thị đóng từ một không gian Banach vào một không gian Banach là toán tử liên tục.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn tích trực tiếp (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.1; Bản đồ kiến thức mục 106):** Cho hai không gian định chuẩn $X, Y$ trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình HUST). Trên tích Descartes $X \times Y$, ta trang bị cấu trúc không gian vector từng thành phần và chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$. Nếu $X, Y$ là các không gian Banach thì $X \times Y$ cũng là không gian Banach.
- **Toán tử tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 2.2; Bản đồ kiến thức mục 117):** Toán tử tuyến tính $T : X \to Y$ là liên tục khi và chỉ khi nó bị chặn, tức là tồn tại hằng số $K \ge 0$ sao cho $\|Tx\|_Y \le K\|x\|_X$ với mọi $x \in X$.
- **Đồ thị của toán tử và tập đóng (`Tuan_1-5_Khong_gian_metric.pdf`; Bản đồ kiến thức mục 14):** Đồ thị của ánh xạ $T : X \to Y$ là tập $\Gamma(T) = \{(x, Tx) \mid x \in X\} \subset X \times Y$. Tập $\Gamma(T)$ đóng trong $X \times Y$ khi và chỉ khi với mọi dãy $\{x_n\} \subset X$ sao cho $x_n \to x$ trong $X$ và $Tx_n \to y$ trong $Y$, ta có $y = Tx$.
- **Định lý phạm trù Baire:** Một không gian metric đầy đủ khác rỗng không thể biểu diễn thành hợp đếm được của các tập đóng có phần trong rỗng (nếu $X = \bigcup_{n=1}^\infty F_n$ với $F_n$ đóng thì tồn tại $n_0$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$).
- **Chuỗi hội tụ tuyệt đối trong không gian Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 3.1; Bản đồ kiến thức mục 141):** Trong không gian Banach $Y$, nếu $\sum_{j=1}^\infty \|y_j\|_Y < \infty$ thì chuỗi $\sum_{j=1}^\infty y_j$ hội tụ về một phần tử $y \in Y$ và $\|y\|_Y \le \sum_{j=1}^\infty \|y_j\|_Y$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Đây là nội dung phát biểu và chứng minh **Định lý đồ thị đóng (Closed Graph Theorem)** cho toán tử tuyến tính $T : X \to Y$ xác định trên toàn không gian Banach $X$ vào không gian Banach $Y$.
- **Hướng chứng minh tự khép kín (không dùng Định lý ánh xạ mở chưa chứng minh):**
  1. Phát biểu rõ giả thiết $X, Y$ là các không gian Banach trên $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ và định nghĩa đồ thị $\Gamma(T)$ đóng trong $X \times Y$.
  2. Dùng tính chất tuyến tính của $T$ để phân rã $X = \bigcup_{n=1}^\infty n\overline{V}$ với $V = T^{-1}(B_Y(0, 1/2))$, rồi áp dụng **Định lý Baire** trên không gian đầy đủ $X$ để thu được một hình cầu mở $B_X(x_0, r) \subset \overline{V}$.
  3. Tịnh tiến và co giãn để đưa hình cầu về tâm $0$: $B_X(0, \varepsilon r) \subset \overline{T^{-1}(B_Y(0, \varepsilon))}$ với mọi $\varepsilon > 0$.
  4. Dùng xấp xỉ quy nạp tạo dãy $\{x_k\}$ có tổng riêng $s_k = \sum_{j=1}^k x_j \to x$, kết hợp tính đầy đủ của $Y$ (chuỗi $\sum Tx_j$ hội tụ tuyệt đối nên hội tụ về $y \in Y$) và giả thiết $\Gamma(T)$ đóng (kéo theo $y = Tx$) để "bỏ dấu bao đóng", suy ra $\|Tx\|_Y < 2$ trên $B_X(0, r)$ và $T$ bị chặn.
- **Lỗi dễ mất điểm:** Chỉ viết vắn tắt "suy ra từ định lý ánh xạ mở" mà không chứng minh; hoặc quên chứng minh bước chuyển từ hình cầu tâm $x_0$ về hình cầu tâm $0$; hoặc quên kiểm tra điều kiện chuỗi $\sum \|Tx_j\|_Y$ hội tụ để áp dụng tính đầy đủ của $Y$.

#### 4. Lời giải chuẩn tự luận

Cho $X, Y$ là hai không gian Banach trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn) và $T : X \to Y$ là một toán tử tuyến tính có đồ thị

$$\Gamma(T) = \{(x, Tx) \mid x \in X\} \subset X \times Y$$

là một tập đóng trong không gian định chuẩn tích $X \times Y$ (trang bị chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$).

Ký hiệu $B_X(x_0, r) = \{x \in X \mid \|x - x_0\|_X < r\}$ là hình cầu mở tâm $x_0$, bán kính $r > 0$ trong $X$, và $B_Y(0, \varepsilon) = \{y \in Y \mid \|y\|_Y < \varepsilon\}$ là hình cầu mở tâm $0$, bán kính $\varepsilon > 0$ trong $Y$. Ta chứng minh $T$ là toán tử liên tục qua $4$ bước sau:

**Bước 1: Áp dụng Định lý Baire trên không gian Banach $X$.**

Xét tập hợp

$$V = T^{-1}\!\left(B_Y\!\left(0, \frac{1}{2}\right)\right) = \left\{x \in X \,\middle|\, \|Tx\|_Y < \frac{1}{2}\right\}.$$

Với mỗi $x \in X$ bất kỳ, vì $\|Tx\|_Y \in [0, +\infty)$ nên luôn tồn tại số nguyên dương $n \in \mathbb{N}^*$ sao cho $\|Tx\|_Y < \frac{n}{2}$. Theo tính tuyến tính của $T$, ta có

$$\left\|T\!\left(\frac{x}{n}\right)\right\|_Y = \frac{1}{n}\|Tx\|_Y < \frac{1}{2},$$

suy ra $\frac{x}{n} \in V$, tức là $x \in nV = \{nv \mid v \in V\} \subset n\overline{V}$, trong đó $\overline{V}$ là bao đóng của $V$ trong $X$. Do đó:

$$X = \bigcup_{n=1}^\infty n\overline{V}.$$

Với mỗi $n \in \mathbb{N}^*$, phép vị tự $\Phi_n : X \to X$, $\Phi_n(x) = nx$, là một phép đồng phôi từ $X$ lên chính nó, nên ảnh $n\overline{V} = \Phi_n(\overline{V})$ của tập đóng $\overline{V}$ cũng là một tập đóng trong $X$.

Vì $X$ là không gian Banach (đặc biệt là không gian metric đầy đủ và khác rỗng vì $0 \in X$), theo Định lý phạm trù Baire, $X$ không thể biểu diễn thành hợp đếm được của các tập đóng có phần trong rỗng. Suy ra tồn tại ít nhất một chỉ số $n_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(n_0 \overline{V}) \neq \emptyset$. Một lần nữa, do phép đồng phôi $x \mapsto \frac{1}{n_0}x$ bảo toàn tập mở, ta thu được $\operatorname{int}(\overline{V}) \neq \emptyset$. Vậy tồn tại $x_0 \in X$ và $r > 0$ sao cho:

$$B_X(x_0, r) \subset \overline{V}.$$

**Bước 2: Đưa hình cầu về tâm $0$ và chuẩn hóa bán kính theo $\varepsilon > 0$.**

Trước hết, ta chứng minh $B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$. Lấy $z \in B_X(0, r)$ bất kỳ. Khi đó:
- $\|(x_0 + z) - x_0\|_X = \|z\|_X < r$, nên $x_0 + z \in B_X(x_0, r) \subset \overline{V}$.
- $\|x_0 - x_0\|_X = 0 < r$, nên $x_0 \in B_X(x_0, r) \subset \overline{V}$.

Theo đặc trưng của bao đóng theo dãy hội tụ trong không gian metric, tồn tại hai dãy $\{a_k\}_{k=1}^\infty \subset V$ và $\{b_k\}_{k=1}^\infty \subset V$ sao cho $\lim_{k \to \infty} a_k = x_0 + z$ và $\lim_{k \to \infty} b_k = x_0$ trong $X$. Đặt $z_k = a_k - b_k$ với mọi $k \ge 1$. Do phép trừ vector liên tục trong không gian định chuẩn $X$, ta có:

$$\lim_{k \to \infty} z_k = (x_0 + z) - x_0 = z.$$

Đồng thời, theo tính tuyến tính của $T$ và vì $a_k, b_k \in V$:

$$\|Tz_k\|_Y = \|Ta_k - Tb_k\|_Y \le \|Ta_k\|_Y + \|Tb_k\|_Y < \frac{1}{2} + \frac{1}{2} = 1, \quad \forall k \ge 1.$$

Suy ra $z_k \in T^{-1}(B_Y(0, 1))$ với mọi $k \ge 1$, kéo theo $z \in \overline{T^{-1}(B_Y(0, 1))}$. Vì $z \in B_X(0, r)$ bất kỳ nên:

$$B_X(0, r) \subset \overline{T^{-1}\!\left(B_Y(0, 1)\right)}.$$

Tiếp theo, lấy $\varepsilon > 0$ bất kỳ và $u \in B_X(0, \varepsilon r)$. Khi đó $\left\|\frac{u}{\varepsilon}\right\|_X = \frac{\|u\|_X}{\varepsilon} < r$, tức là $\frac{u}{\varepsilon} \in B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$. Do đó tồn tại dãy $\{w_k\}_{k=1}^\infty \subset T^{-1}(B_Y(0, 1))$ hội tụ tới $\frac{u}{\varepsilon}$ trong $X$. Đặt $u_k = \varepsilon w_k$, ta có $\lim_{k \to \infty} u_k = u$ và

$$\|Tu_k\|_Y = \|\varepsilon Tw_k\|_Y = \varepsilon \|Tw_k\|_Y < \varepsilon, \quad \forall k \ge 1,$$

tức là $u_k \in T^{-1}(B_Y(0, \varepsilon))$. Vậy với mọi $\varepsilon > 0$:

$$B_X(0, \varepsilon r) \subset \overline{T^{-1}\!\left(B_Y(0, \varepsilon)\right)}.$$

**Bước 3: Sử dụng tính đầy đủ của $Y$ và tính đóng của $\Gamma(T)$ để chứng minh $T$ bị chặn trên $B_X(0, r)$.**

Lấy $x \in B_X(0, r)$ bất kỳ. Ta xây dựng bằng quy nạp một dãy $\{x_k\}_{k=1}^\infty \subset X$ thỏa mãn hai điều kiện sau với mọi $k \ge 1$:

$$\left\|x - \sum_{j=1}^k x_j\right\|_X < \frac{r}{2^k} \quad \text{và} \quad \|Tx_k\|_Y < \frac{1}{2^{k-1}}.$$

- *Với $k = 1$:* Vì $x \in B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$, theo định nghĩa điểm dính, tồn tại $x_1 \in T^{-1}(B_Y(0, 1))$ (nghĩa là $\|Tx_1\|_Y < 1 = \frac{1}{2^{1-1}}$) sao cho $\|x - x_1\|_X < \frac{r}{2}$.
- *Bước quy nạp:* Giả sử đã chọn được $x_1, x_2, \dots, x_k \in X$ thỏa mãn hai điều kiện trên. Đặt $u_k = x - \sum_{j=1}^k x_j$. Ta có $\|u_k\|_X < \frac{r}{2^k}$, tức là $u_k \in B_X\!\left(0, \frac{r}{2^k}\right)$. Áp dụng bao hàm thức ở Bước 2 với $\varepsilon = \frac{1}{2^k}$, ta có $u_k \in \overline{T^{-1}\!\left(B_Y\!\left(0, \frac{1}{2^k}\right)\right)}$. Do đó tồn tại $x_{k+1} \in T^{-1}\!\left(B_Y\!\left(0, \frac{1}{2^k}\right)\right)$ (nghĩa là $\|Tx_{k+1}\|_Y < \frac{1}{2^k}$) sao cho

$$\left\|x - \sum_{j=1}^{k+1} x_j\right\|_X = \|u_k - x_{k+1}\|_X < \frac{r}{2^{k+1}}.$$

Quá trình quy nạp hoàn tất.

Đặt dãy tổng riêng $s_k = \sum_{j=1}^k x_j \in X$ ($k \ge 1$). Theo cách chọn, $\|x - s_k\|_X < \frac{r}{2^k} \xrightarrow{k \to \infty} 0$, suy ra $s_k \to x$ trong $X$.

Mặt khác, xét chuỗi $\sum_{j=1}^\infty Tx_j$ trong không gian Banach $Y$. Ta có:

$$\sum_{j=1}^\infty \|Tx_j\|_Y < \sum_{j=1}^\infty \frac{1}{2^{j-1}} = 2 < \infty.$$

Như vậy chuỗi $\sum_{j=1}^\infty Tx_j$ hội tụ tuyệt đối trong không gian Banach $Y$, suy ra nó hội tụ về một phần tử $y \in Y$ và

$$\|y\|_Y = \left\|\sum_{j=1}^\infty Tx_j\right\|_Y \le \sum_{j=1}^\infty \|Tx_j\|_Y < 2.$$

Nhờ tính tuyến tính của $T$, ta có $Ts_k = T\!\left(\sum_{j=1}^k x_j\right) = \sum_{j=1}^k Tx_j \xrightarrow{k \to \infty} y$ trong $Y$. Do đó dãy điểm $\{(s_k, Ts_k)\}_{k=1}^\infty \subset \Gamma(T)$ hội tụ tới $(x, y)$ trong $X \times Y$ vì

$$\|(s_k, Ts_k) - (x, y)\|_{X \times Y} = \|s_k - x\|_X + \|Ts_k - y\|_Y \xrightarrow{k \to \infty} 0.$$

Vì đồ thị $\Gamma(T)$ đóng trong $X \times Y$, ta suy ra $(x, y) \in \Gamma(T)$, tức là $y = Tx$. Từ đó:

$$\|Tx\|_Y = \|y\|_Y < 2, \quad \forall x \in B_X(0, r).$$

**Bước 4: Kết luận $T$ bị chặn và liên tục trên $X$.**

Lấy $x \in X$ bất kỳ:
- Nếu $x = 0$, do $T$ tuyến tính nên $T(0) = 0$, suy ra $\|T(0)\|_Y = 0 \le \frac{4}{r}\|0\|_X$.
- Nếu $x \neq 0$, đặt $v = \frac{r}{2\|x\|_X} x$. Ta có $\|v\|_X = \frac{r}{2} < r$, nên $v \in B_X(0, r)$. Áp dụng kết quả Bước 3 cho $v$ và sử dụng tính tuyến tính của $T$:

$$\|Tv\|_Y < 2 \iff \frac{r}{2\|x\|_X}\|Tx\|_Y < 2 \implies \|Tx\|_Y < \frac{4}{r}\|x\|_X.$$

Vậy với $K = \frac{4}{r} > 0$, ta có $\|Tx\|_Y \le K\|x\|_X$ với mọi $x \in X$. Suy ra $T$ là toán tử tuyến tính bị chặn, do đó $T$ là toán tử liên tục từ $X$ vào $Y$. $\blacksquare$

---

### Câu 2 (2,5 điểm)

#### 1. Đề bài
Cho $\{e_i\}_{i=1}^\infty$ là một hệ trực chuẩn trong không gian tiền Hinbe khả ly. CMR hệ $\{e_i\}_{i=1}^\infty$ đóng kín khi và chỉ khi nó đầy đủ.

#### 2. Kiến thức sử dụng
- **Không gian tiền Hilbert và tích vô hướng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.1; Bản đồ kiến thức mục 152–154):** Không gian tiền Hilbert $H$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình HUST) được trang bị tích vô hướng $\langle \cdot, \cdot \rangle$ (hoặc $(\cdot, \cdot)$) và chuẩn cảm sinh $\|x\| = \sqrt{\langle x, x \rangle}$, thỏa mãn bất đẳng thức Cauchy–Schwarz $|\langle x, y \rangle| \le \|x\|\cdot\|y\|$. Nếu $H$ đầy đủ đối với chuẩn này thì $H$ là không gian Hilbert.
- **Hệ trực chuẩn, hệ số Fourier và bất đẳng thức Bessel (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3; Bản đồ kiến thức mục 158–159):** Hệ $\{e_i\}_{i=1}^\infty \subset H$ là hệ trực chuẩn nếu $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$. Với mỗi $x \in H$, $c_i = \langle x, e_i \rangle$ là hệ số Fourier của $x$ và ta có bất đẳng thức Bessel $\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2$.
- **Hệ trực chuẩn đóng kín và hệ trực chuẩn đầy đủ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 17–18; `Baitap.pdf`, Chương 4, bài 13; Bản đồ kiến thức mục 160–161):**
  - Hệ $\{e_i\}_{i=1}^\infty$ gọi là **đóng kín** trong $H$ nếu mọi phần tử $x \in H$ đều xấp xỉ được với độ chính xác tùy ý bởi các tổ hợp tuyến tính hữu hạn của hệ, tức là $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$.
  - Hệ $\{e_i\}_{i=1}^\infty$ gọi là **đầy đủ** trong $H$ nếu duy nhất vector $0$ trực giao với tất cả các vector của hệ, tức là nếu $x \in H$ thỏa mãn $\langle x, e_i \rangle = 0$ với mọi $i \ge 1$ thì $x = 0$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Làm rõ định nghĩa và điều kiện đầy đủ của không gian:**
  - Chiều thuận (**Đóng kín $\implies$ Đầy đủ**) đúng trên mọi không gian tiền Hilbert $H$ (không cần tính đầy đủ của $H$): từ $\langle x, e_i \rangle = 0 \ \forall i$ suy ra $x$ trực giao với mọi $u \in \operatorname{span}\{e_i\}_{i=1}^\infty$; chọn dãy $u_n \in \operatorname{span}\{e_i\}_{i=1}^\infty$ hội tụ tới $x$ rồi dùng tính liên tục của tích vô hướng (qua bất đẳng thức Cauchy–Schwarz) để suy ra $\langle x, x \rangle = 0$.
  - Chiều đảo (**Đầy đủ $\implies$ Đóng kín**) trong giáo trình HUST (`Tuan_12-15`, trang 17–18; `Baitap.pdf`, Chương 4, bài 13) được thiết lập bằng cách xét dãy tổng riêng Fourier $s_n = \sum_{i=1}^n \langle x, e_i \rangle e_i$. Nhờ bất đẳng thức Bessel, $\{s_n\}$ là dãy Cauchy; để khẳng định $\{s_n\}$ hội tụ về một phần tử $y \in H$, lập luận bắt buộc cần $H$ đầy đủ (tức $H$ là **không gian Hilbert khả ly**).
  - Nếu $H$ thực sự là không gian tiền Hilbert **không đầy đủ**, chiều đảo tổng quát **không đúng** (tồn tại phản ví dụ ngay cả khi $H$ khả ly).
- **Chiến lược trình bày:** Chứng minh đầy đủ chiều thuận trên không gian tiền Hilbert tổng quát; ở chiều đảo, chứng minh đầy đủ theo đúng chuẩn bài giảng HUST khi $H$ đầy đủ (không gian Hilbert khả ly), đồng thời chỉ rõ phản ví dụ cho trường hợp $H$ tiền Hilbert không đầy đủ để lời giải chặt chẽ tuyệt đối về mặt toán học.

#### 4. Lời giải chuẩn tự luận

Gọi $H$ là không gian tiền Hilbert khả ly trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, tích vô hướng ký hiệu $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai nếu $\mathbb{K} = \mathbb{C}$). Đặt

$$E = \operatorname{span}\{e_i\}_{i=1}^\infty = \left\{\sum_{i=1}^k \alpha_i e_i \,\middle|\, k \in \mathbb{N}^*,\; \alpha_1, \dots, \alpha_k \in \mathbb{K}\right\}$$

là bao tuyến tính của hệ trực chuẩn $\{e_i\}_{i=1}^\infty$. Theo định nghĩa:
- Hệ $\{e_i\}_{i=1}^\infty$ được gọi là **đóng kín** trong $H$ nếu $\overline{E} = H$, tức là với mọi $x \in H$, tồn tại một dãy $\{u_n\}_{n=1}^\infty \subset E$ sao cho $\lim_{n \to \infty} \|u_n - x\| = 0$.
- Hệ $\{e_i\}_{i=1}^\infty$ được gọi là **đầy đủ** trong $H$ nếu với $x \in H$, điều kiện $\langle x, e_i \rangle = 0$ với mọi $i \ge 1$ kéo theo $x = 0$.

Ta xét hai chiều của phép tương đương:

**Chiều thuận ($\Rightarrow$): Giả sử hệ $\{e_i\}_{i=1}^\infty$ đóng kín trong không gian tiền Hilbert $H$. Chứng minh hệ $\{e_i\}_{i=1}^\infty$ đầy đủ.**

Lấy $x \in H$ thỏa mãn $\langle x, e_i \rangle = 0$ với mọi $i \ge 1$.
1. Với mọi tổ hợp tuyến tính hữu hạn $u = \sum_{i=1}^k \alpha_i e_i \in E$ ($\alpha_i \in \mathbb{K}$), ta có:

$$\langle x, u \rangle = \left\langle x, \sum_{i=1}^k \alpha_i e_i \right\rangle = \sum_{i=1}^k \overline{\alpha_i} \langle x, e_i \rangle = 0$$

(trong đó $\overline{\alpha_i} = \alpha_i$ nếu $\mathbb{K} = \mathbb{R}$). Vậy $x$ trực giao với mọi $u \in E$.
2. Vì hệ $\{e_i\}_{i=1}^\infty$ đóng kín trong $H$ nên $\overline{E} = H$. Do đó tồn tại dãy $\{u_n\}_{n=1}^\infty \subset E$ sao cho $\lim_{n \to \infty} \|x - u_n\| = 0$.
3. Áp dụng tính chất $\langle x, u_n \rangle = 0$ và bất đẳng thức Cauchy–Schwarz:

$$\|x\|^2 = |\langle x, x \rangle| = |\langle x, x - u_n \rangle + \langle x, u_n \rangle| = |\langle x, x - u_n \rangle| \le \|x\| \cdot \|x - u_n\| \xrightarrow{n \to \infty} \|x\| \cdot 0 = 0.$$

Suy ra $\|x\|^2 = 0$, tức là $x = 0$. Vậy hệ $\{e_i\}_{i=1}^\infty$ đầy đủ trong $H$. *(Chiều này đúng trên mọi không gian tiền Hilbert $H$, không cần tính đầy đủ của $H$).*

**Chiều đảo ($\Leftarrow$): Giả sử hệ $\{e_i\}_{i=1}^\infty$ đầy đủ. Chứng minh hệ $\{e_i\}_{i=1}^\infty$ đóng kín (trong trường hợp không gian $H$ đầy đủ, tức $H$ là không gian Hilbert khả ly theo bài giảng HUST).**

Giả sử $H$ là không gian Hilbert khả ly và $\{e_i\}_{i=1}^\infty$ là hệ trực chuẩn đầy đủ trong $H$. Lấy $x \in H$ bất kỳ, đặt $c_i = \langle x, e_i \rangle$ ($i \ge 1$) và xét dãy tổng riêng:

$$s_n = \sum_{i=1}^n c_i e_i \in E, \quad n \ge 1.$$

1. **Chứng minh bất đẳng thức Bessel và tính hội tụ của $\{s_n\}$:** Với mỗi $n \ge 1$, đặt $y_n = x - s_n$. Với mọi chỉ số $m$ thỏa mãn $1 \le m \le n$, ta có:

$$\langle y_n, e_m \rangle = \left\langle x - \sum_{i=1}^n c_i e_i, e_m \right\rangle = \langle x, e_m \rangle - \sum_{i=1}^n c_i \langle e_i, e_m \rangle = c_m - \sum_{i=1}^n c_i \delta_{im} = 0.$$

Từ đó $\langle y_n, s_n \rangle = \sum_{m=1}^n \overline{c_m}\langle y_n, e_m \rangle = 0$, tức $y_n \perp s_n$. Theo định lý Pythagore cho hệ trực chuẩn $\{e_1, \dots, e_n\}$:

$$\|x\|^2 = \|y_n + s_n\|^2 = \|y_n\|^2 + \|s_n\|^2 = \|y_n\|^2 + \sum_{i=1}^n |c_i|^2 \ge \sum_{i=1}^n |c_i|^2, \quad \forall n \ge 1.$$

Cho $n \to \infty$, chuỗi số không âm $\sum_{i=1}^\infty |c_i|^2$ bị chặn trên bởi $\|x\|^2$, nên hội tụ và thỏa mãn bất đẳng thức Bessel:

$$\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2 < \infty.$$

Do chuỗi số $\sum_{i=1}^\infty |c_i|^2$ hội tụ nên với mọi $m > n \ge 1$:

$$\|s_m - s_n\|^2 = \left\|\sum_{i=n+1}^m c_i e_i\right\|^2 = \sum_{i=n+1}^m |c_i|^2 \xrightarrow{m, n \to \infty} 0.$$

Vậy $\{s_n\}_{n=1}^\infty$ là dãy Cauchy trong không gian Hilbert $H$. Nhờ tính đầy đủ của $H$, tồn tại phần tử $y = \lim_{n \to \infty} s_n \in H$.
2. **Chứng minh $\langle x - y, e_m \rangle = 0$ với mọi $m \ge 1$:** Cố định $m \ge 1$. Với mọi $n \ge m$, ta đã chứng minh ở trên rằng $\langle x - s_n, e_m \rangle = 0$. Áp dụng bất đẳng thức Cauchy–Schwarz:

$$|\langle x - y, e_m \rangle| = |\langle x - y, e_m \rangle - \langle x - s_n, e_m \rangle| = |\langle s_n - y, e_m \rangle| \le \|s_n - y\| \cdot \|e_m\| = \|s_n - y\| \xrightarrow{n \to \infty} 0.$$

Suy ra $\langle x - y, e_m \rangle = 0$ với mọi $m \ge 1$.
3. **Kết luận $x \in \overline{E}$:** Vì hệ $\{e_i\}_{i=1}^\infty$ đầy đủ nên từ $\langle x - y, e_m \rangle = 0, \forall m \ge 1$ suy ra $x - y = 0$, tức là $x = y = \lim_{n \to \infty} s_n$. Do $s_n \in E$ với mọi $n \ge 1$ nên $x \in \overline{E}$. Vì $x \in H$ bất kỳ, ta kết luận $\overline{E} = H$, tức hệ $\{e_i\}_{i=1}^\infty$ đóng kín.

**Lưu ý chặt chẽ về giả thiết "không gian tiền Hilbert khả ly" trong đề bài:**
Nếu $H$ thực sự chỉ là không gian **tiền Hilbert không đầy đủ**, chiều đảo (*Đầy đủ $\implies$ Đóng kín*) **không đúng tổng quát**. Chẳng hạn, trong không gian Hilbert $\ell^2$ với cơ sở trực chuẩn chính tắc $\{\delta_i\}_{i=1}^\infty$, lấy vector $u = \left(1, \frac{1}{2}, \frac{1}{3}, \dots\right) \in \ell^2$ và xét không gian con

$$H_0 = \operatorname{span}\bigl(\{u\} \cup \{\delta_i : i \ge 2\}\bigr) \subset \ell^2$$

với tích vô hướng cảm sinh từ $\ell^2$. Khi đó $H_0$ là không gian tiền Hilbert khả ly (vì tập các tổ hợp tuyến tính hữu hạn với hệ số hữu tỉ của $\{u\} \cup \{\delta_i : i \ge 2\}$ là tập đếm được trù mật trong $H_0$).
- Hệ trực chuẩn $\{\delta_i\}_{i=2}^\infty$ là **đầy đủ** trong $H_0$: mọi $x \in H_0$ đều có dạng $x = c u + \sum_{k=2}^m a_k \delta_k$; nếu $\langle x, \delta_i \rangle = 0$ với mọi $i \ge 2$ thì với $i > m$ ta có $0 = \langle x, \delta_i \rangle = \frac{c}{i} \implies c = 0$, sau đó với $2 \le i \le m$ ta có $0 = \langle x, \delta_i \rangle = a_i \implies x = 0$.
- Tuy nhiên hệ $\{\delta_i\}_{i=2}^\infty$ **không đóng kín** trong $H_0$: với mọi tổ hợp hữu hạn $v = \sum_{k=2}^m a_k \delta_k$, ta luôn có $\|u - v\|_{\ell^2}^2 = 1^2 + \sum_{k=2}^m \left(\frac{1}{k} - a_k\right)^2 + \sum_{k=m+1}^\infty \frac{1}{k^2} \ge 1$, nên $u \notin \overline{\operatorname{span}\{\delta_i : i \ge 2\}}^{H_0}$.

Do đó, chiều đảo chỉ đúng khi giả thiết được hiểu là không gian **Hilbert** (đầy đủ) khả ly theo đúng chương trình học (như ở Đề 2 Câu 2 của cùng kỳ thi này). $\blacksquare$

---

### Câu 3 (2,5 điểm)

#### 1. Đề bài
Cho $f$ và $g$ là hai hàm đo được và hữu hạn. CMR khi đó
1. $f \pm g, f \cdot g, \max\{f, g\}, \min\{f, g\}$ đều đo được.
2. $g \neq 0$ thì $\dfrac{f}{g}$ đo được.

#### 2. Kiến thức sử dụng
- **$\sigma$-đại số $\mathcal{F}$ (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 1.2; Bản đồ kiến thức mục 64–65):** Lớp tập $\mathcal{F} \subset \mathcal{P}(X)$ chứa $X, \emptyset$ và đóng kín đối với các phép toán lấy phần bù ($X \setminus A$), hợp đếm được ($\bigcup_{n=1}^\infty A_n$) và giao đếm được ($\bigcap_{n=1}^\infty A_n$).
- **Định nghĩa và các điều kiện tương đương của hàm số đo được (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 2.1, trang 26–27; Bản đồ kiến thức mục 77–78):** Cho không gian đo được $(X, \mathcal{F})$. Hàm số hữu hạn $h : X \to \mathbb{R}$ được gọi là đo được (theo $\mathcal{F}$) nếu với mọi $a \in \mathbb{R}$, tập $\{x \in X : h(x) > a\} \in \mathcal{F}$. Điều này tương đương với mỗi điều kiện sau:
  - $\{x \in X : h(x) < a\} \in \mathcal{F}$ với mọi $a \in \mathbb{R}$;
  - $\{x \in X : h(x) \ge a\} \in \mathcal{F}$ với mọi $a \in \mathbb{R}$;
  - $\{x \in X : h(x) \le a\} \in \mathcal{F}$ với mọi $a \in \mathbb{R}$.
- **Tính chất đại số của hàm số đo được (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 2.1, trang 28–30; `Baitap.pdf`, Chương 2, bài 7a; Bản đồ kiến thức mục 79):** Sử dụng tính trù mật của $\mathbb{Q}$ trong $\mathbb{R}$ để biểu diễn tập mức của tổng $f + g$ dưới dạng hợp đếm được, đồng nhất thức $fg = \frac{1}{4}[(f+g)^2 - (f-g)^2]$ (khi $f, g$ hữu hạn), và tách dấu của $a$ khi xét nghịch đảo $\frac{1}{g}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Bổ trợ trước khi chứng minh:** Nêu rõ điều kiện tương đương để chuyển linh hoạt giữa các tập mức $\{h > a\}, \{h < a\}, \{h \le a\}, \{h \ge a\}$ thuộc $\mathcal{F}$, và chứng minh nhanh $c \cdot h$ đo được với mọi hằng số $c \in \mathbb{R}$ để dùng cho $-g$, $f - g$ và $\frac{1}{4}[(f+g)^2 - (f-g)^2]$.
- **Xử lý từng phép toán độc lập, không rút gọn:**
  - $f + g$: dùng tính trù mật của $\mathbb{Q}$ trong $\mathbb{R}$ ($f(x) + g(x) > a \iff \exists r \in \mathbb{Q}: f(x) > r \text{ và } g(x) > a - r$). Chú ý cần giả thiết $f, g$ hữu hạn để $a - g(x)$ luôn xác định và không gặp dạng vô định $\infty - \infty$.
  - $f - g$: viết $f - g = f + (-1)g$.
  - $f \cdot g$: chứng minh $h^2$ đo được với mọi hàm đo được $h$ (xét riêng $a < 0$ và $a \ge 0$), sau đó dùng $fg = \frac{1}{4}[(f+g)^2 - (f-g)^2]$.
  - $\max\{f, g\}$ và $\min\{f, g\}$: biểu diễn trực tiếp tập $\{x : \max\{f, g\}(x) > a\}$ thành hợp và $\{x : \min\{f, g\}(x) > a\}$ thành giao.
  - $\frac{f}{g}$: chứng minh $\frac{1}{g}$ đo được bằng cách phân tích đầy đủ $3$ trường hợp $a > 0$, $a = 0$, $a < 0$, rồi suy ra $\frac{f}{g} = f \cdot \frac{1}{g}$ đo được.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $a \le 0$ khi chứng minh $h^2$ đo được hoặc quên tách $3$ trường hợp $a > 0, a = 0, a < 0$ khi xét $\frac{1}{g} > a$ (bất đẳng thức $\frac{1}{g(x)} > a$ đổi chiều khi $g(x) < 0$!).

#### 4. Lời giải chuẩn tự luận

Giả sử $f, g : X \to \mathbb{R}$ (hoặc xác định trên một tập đo được $A \in \mathcal{F}$, ký hiệu chung là $X$) là hai hàm số đo được hữu hạn trên không gian đo được $(X, \mathcal{F})$.

Trước hết, ta nhắc lại tính chất tương đương của hàm đo được $h : X \to \mathbb{R}$:
- Nếu $\{h > a\} \in \mathcal{F}$ với mọi $a \in \mathbb{R}$ thì:
  - $\{h \le a\} = X \setminus \{h > a\} \in \mathcal{F}$, với mọi $a \in \mathbb{R}$;
  - $\{h \ge a\} = \bigcap_{n=1}^\infty \left\{h > a - \frac{1}{n}\right\} \in \mathcal{F}$, với mọi $a \in \mathbb{R}$;
  - $\{h < a\} = X \setminus \{h \ge a\} \in \mathcal{F}$, với mọi $a \in \mathbb{R}$.
- Nếu $h$ đo được và $c \in \mathbb{R}$ là hằng số thì $c h$ cũng đo được, vì với mọi $a \in \mathbb{R}$:
  - Nếu $c > 0$: $\{x \in X : c h(x) > a\} = \left\{x \in X : h(x) > \frac{a}{c}\right\} \in \mathcal{F}$.
  - Nếu $c = 0$: $\{x \in X : 0 > a\} = X \in \mathcal{F}$ khi $a < 0$, và bằng $\emptyset \in \mathcal{F}$ khi $a \ge 0$.
  - Nếu $c < 0$: $\{x \in X : c h(x) > a\} = \left\{x \in X : h(x) < \frac{a}{c}\right\} \in \mathcal{F}$.

Bây giờ ta chứng minh các khẳng định của đề bài:

**1. Chứng minh $f \pm g$, $f \cdot g$, $\max\{f, g\}$, $\min\{f, g\}$ đều đo được:**

- **Hàm $f + g$ đo được:**
  Vì $f$ và $g$ đều hữu hạn trên $X$, phép cộng $f(x) + g(x)$ luôn xác định tại mọi $x \in X$ và với mọi $a \in \mathbb{R}$ ta có $f(x) + g(x) > a \iff f(x) > a - g(x)$.
  Theo tính trù mật của tập số hữu tỉ $\mathbb{Q}$ trong $\mathbb{R}$, bất đẳng thức $f(x) > a - g(x)$ xảy ra khi và chỉ khi tồn tại một số hữu tỉ $r \in \mathbb{Q}$ nằm giữa hai số thực $a - g(x)$ và $f(x)$, tức là:

  $$f(x) > r > a - g(x) \iff f(x) > r \text{ và } g(x) > a - r.$$

  Do đó, với mọi $a \in \mathbb{R}$:

  $$\{x \in X : f(x) + g(x) > a\} = \bigcup_{r \in \mathbb{Q}} \Bigl(\{x \in X : f(x) > r\} \cap \{x \in X : g(x) > a - r\}\Bigr).$$

  Vì $f$ và $g$ đo được nên $\{f > r\} \in \mathcal{F}$ và $\{g > a - r\} \in \mathcal{F}$ với mỗi $r \in \mathbb{Q}$, kéo theo giao của chúng thuộc $\mathcal{F}$. Vì $\mathbb{Q}$ đếm được nên hợp đếm được ở vế phải cũng thuộc $\mathcal{F}$. Vậy $f + g$ đo được.

- **Hàm $f - g$ đo được:**
  Áp dụng kết quả nhân hằng số với $c = -1$ cho hàm đo được $g$, ta có $-g = (-1)g$ là hàm đo được và hữu hạn. Do đó $f - g = f + (-g)$ là tổng của hai hàm đo được hữu hạn, nên $f - g$ đo được.

- **Hàm $f \cdot g$ đo được:**
  Trước hết, ta chứng minh rằng nếu $h : X \to \mathbb{R}$ là hàm đo được hữu hạn thì $h^2$ cũng đo được. Lấy $a \in \mathbb{R}$ bất kỳ:
  - Nếu $a < 0$: vì $h^2(x) \ge 0 > a$ với mọi $x \in X$, nên $\{x \in X : h^2(x) > a\} = X \in \mathcal{F}$.
  - Nếu $a \ge 0$: ta có $h^2(x) > a \iff |h(x)| > \sqrt{a} \iff h(x) > \sqrt{a}$ hoặc $h(x) < -\sqrt{a}$. Do đó:

  $$\{x \in X : h^2(x) > a\} = \{x \in X : h(x) > \sqrt{a}\} \cup \{x \in X : h(x) < -\sqrt{a}\} \in \mathcal{F}.$$

  Suy ra $h^2$ đo được.
  Áp dụng kết quả này cho hai hàm đo được hữu hạn $f + g$ và $f - g$, ta được $(f + g)^2$ và $(f - g)^2$ đều đo được và hữu hạn. Mặt khác, vì $f(x), g(x) \in \mathbb{R}$ hữu hạn tại mọi $x \in X$, ta có đồng nhất thức:

  $$f(x) g(x) = \frac{1}{4}\Bigl((f(x) + g(x))^2 - (f(x) - g(x))^2\Bigr).$$

  Vì $(f + g)^2 - (f - g)^2$ là hiệu của hai hàm đo được hữu hạn nên đo được, nhân thêm hằng số $c = \frac{1}{4}$ vẫn thu được hàm đo được. Vậy $f \cdot g$ đo được.

- **Hàm $\max\{f, g\}$ đo được:**
  Với mọi $a \in \mathbb{R}$ và $x \in X$, ta có $\max\{f(x), g(x)\} > a \iff f(x) > a$ hoặc $g(x) > a$. Suy ra:

  $$\{x \in X : \max\{f, g\}(x) > a\} = \{x \in X : f(x) > a\} \cup \{x \in X : g(x) > a\} \in \mathcal{F},$$

  vì $\mathcal{F}$ đóng với phép hợp hai tập thuộc $\mathcal{F}$. Vậy $\max\{f, g\}$ đo được.

- **Hàm $\min\{f, g\}$ đo được:**
  Với mọi $a \in \mathbb{R}$ và $x \in X$, ta có $\min\{f(x), g(x)\} > a \iff f(x) > a$ và $g(x) > a$. Suy ra:

  $$\{x \in X : \min\{f, g\}(x) > a\} = \{x \in X : f(x) > a\} \cap \{x \in X : g(x) > a\} \in \mathcal{F},$$

  vì $\mathcal{F}$ đóng với phép giao hai tập thuộc $\mathcal{F}$. Vậy $\min\{f, g\}$ đo được.

**2. Chứng minh khi $g \neq 0$ thì $\dfrac{f}{g}$ đo được:**

Vì $g(x) \neq 0$ với mọi $x \in X$ và $g$ hữu hạn, hàm $\dfrac{1}{g} : X \to \mathbb{R}$ xác định và hữu hạn tại mọi $x \in X$. Ta chứng minh $\dfrac{1}{g}$ đo được bằng cách xét tập $\left\{x \in X : \dfrac{1}{g(x)} > a\right\}$ với mọi $a \in \mathbb{R}$ qua $3$ trường hợp:

- *Trường hợp $a > 0$:* Khi đó $\dfrac{1}{g(x)} > a > 0 \iff g(x) > 0$ và $g(x) < \dfrac{1}{a}$. Do đó:

  $$\left\{x \in X : \frac{1}{g(x)} > a\right\} = \{x \in X : g(x) > 0\} \cap \left\{x \in X : g(x) < \frac{1}{a}\right\} \in \mathcal{F}.$$

- *Trường hợp $a = 0$:* Ta có $\dfrac{1}{g(x)} > 0 \iff g(x) > 0$, nên:

  $$\left\{x \in X : \frac{1}{g(x)} > 0\right\} = \{x \in X : g(x) > 0\} \in \mathcal{F}.$$

- *Trường hợp $a < 0$:* Vì $g(x) \neq 0$, ta chia theo dấu của $g(x)$:
  - Nếu $g(x) > 0$ thì $\dfrac{1}{g(x)} > 0 > a$ (luôn thỏa mãn).
  - Nếu $g(x) < 0$ thì $\dfrac{1}{g(x)} > a \iff 1 < a \cdot g(x) \iff g(x) < \dfrac{1}{a}$ (đổi chiều bất đẳng thức lần thứ nhất vì $g(x) < 0$, và đổi chiều lần thứ hai vì $a < 0$).

  Do đó:

  $$\left\{x \in X : \frac{1}{g(x)} > a\right\} = \{x \in X : g(x) > 0\} \cup \left\{x \in X : g(x) < \frac{1}{a}\right\} \in \mathcal{F}.$$

Trong cả ba trường hợp, $\left\{x \in X : \dfrac{1}{g(x)} > a\right\} \in \mathcal{F}$ với mọi $a \in \mathbb{R}$, chứng tỏ $\dfrac{1}{g}$ là hàm đo được hữu hạn.

Cuối cùng, viết $\dfrac{f}{g} = f \cdot \dfrac{1}{g}$. Vì $f$ và $\dfrac{1}{g}$ đều là các hàm đo được và hữu hạn, theo kết quả về tích hai hàm đo được hữu hạn ở ý $1$, ta suy ra $\dfrac{f}{g}$ là hàm đo được. $\blacksquare$

---

### Câu 4 (2,5 điểm)

#### 1. Đề bài
Xét tính compắc của toán tử $A : C[0, 1] \to C[0, 1]$ xác định bởi:

$$(Ax)(t) = x(t^2).$$

#### 2. Kiến thức sử dụng
- **Không gian Banach $C[0, 1]$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1–1.2; Bản đồ kiến thức mục 29, 105):** $C[0, 1]$ là không gian các hàm liên tục trên đoạn $[0, 1]$ (trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, mặc định $\mathbb{R}$) trang bị chuẩn đều (chuẩn sup) $\|x\| = \max_{t \in [0, 1]} |x(t)|$.
- **Định nghĩa và đặc trưng của toán tử compact (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.2, trang 41; `Baitap.pdf`, Chương 4, bài 30; Bản đồ kiến thức mục 174):** Toán tử tuyến tính $T : X \to Y$ giữa hai không gian Banach được gọi là **toán tử compact** (toán tử hoàn toàn liên tục) nếu nó biến mọi tập bị chặn $M \subset X$ thành một tập compact tương đối trong $Y$ (tức $\overline{T(M)}$ compact trong $Y$). Điều này tương đương với điều kiện: **với mọi dãy bị chặn $\{x_n\}_{n=1}^\infty \subset X$, dãy ảnh $\{Tx_n\}_{n=1}^\infty$ có một dãy con hội tụ trong $Y$** (hoặc dùng Định lý Arzelà–Ascoli trên $C[0, 1]$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Bước chuẩn bị:** Trước khi xét tính compact, cần kiểm tra ngắn gọn nhưng đầy đủ rằng $A$ xác định tốt từ $C[0, 1]$ vào $C[0, 1]$, là toán tử tuyến tính và là toán tử bị chặn (thậm chí $\|Ax\| = \|x\|$, tức $A$ là phép đẳng cự).
- **Dự đoán kết quả:** Vì $t \mapsto t^2$ là song ánh liên tục tăng ngặt từ $[0, 1]$ lên $[0, 1]$, toán tử $A$ biến hình cầu đơn vị đóng của $C[0, 1]$ thành chính hình cầu đơn vị đóng của $C[0, 1]$. Vì $C[0, 1]$ vô hạn chiều nên hình cầu đơn vị đóng không compact, do đó $A$ **không compact**.
- **Cách chứng minh sơ cấp và chắc chắn nhất:** Không cần viện dẫn định lý Riesz về không gian vô hạn chiều; chỉ cần chọn trực tiếp dãy bị chặn cụ thể $x_n(t) = t^n \in C[0, 1]$ ($\|x_n\| = 1$), tính $(Ax_n)(t) = t^{2n}$, và chứng minh bằng phản chứng rằng dãy $\{Ax_n\}$ không chứa bất kỳ dãy con nào hội tụ trong $(C[0, 1], \|\cdot\|)$ vì giới hạn điểm của mọi dãy con đều gián đoạn tại $t = 1$.
- **Lỗi dễ mất điểm:** Quên kiểm tra $A$ xác định tốt, tuyến tính và liên tục; hoặc khẳng định "vì $x_n(t) = t^n$ hội tụ về hàm gián đoạn nên $A$ không compact" mà quên lập luận cho **một dãy con bất kỳ** $\{Ax_{n_k}\}$ và nêu rõ mối liên hệ giữa hội tụ theo chuẩn sup (hội tụ đều) với hội tụ điểm.

#### 4. Lời giải chuẩn tự luận

Xét không gian Banach $C[0, 1]$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn) được trang bị chuẩn sup $\|x\| = \max_{t \in [0, 1]} |x(t)|$.

**Bước 1: Kiểm tra $A$ là toán tử tuyến tính liên tục trên $C[0, 1]$.**
- *Tính xác định tốt:* Với mỗi $x \in C[0, 1]$, ánh xạ $\varphi : [0, 1] \to [0, 1]$, $\varphi(t) = t^2$, là hàm liên tục trên $[0, 1]$, nên hợp thành $(Ax)(t) = x(\varphi(t)) = x(t^2)$ cũng là hàm liên tục trên $[0, 1]$. Vậy $Ax \in C[0, 1]$.
- *Tính tuyến tính:* Với mọi $\alpha, \beta \in \mathbb{K}$, mọi $x, y \in C[0, 1]$ và mọi $t \in [0, 1]$:

$$(A(\alpha x + \beta y))(t) = (\alpha x + \beta y)(t^2) = \alpha x(t^2) + \beta y(t^2) = \alpha (Ax)(t) + \beta (Ay)(t).$$

Vậy $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$, tức $A$ tuyến tính.
- *Tính bị chặn (đẳng cự):* Vì hàm $t \mapsto t^2$ là song ánh từ $[0, 1]$ lên $[0, 1]$, nên với mọi $x \in C[0, 1]$:

$$\|Ax\| = \max_{t \in [0, 1]} |x(t^2)| = \max_{u \in [0, 1]} |x(u)| = \|x\|.$$

Do đó $A$ bị chặn (nên liên tục) và $\|A\| = 1$.

**Bước 2: Chứng minh $A$ KHÔNG là toán tử compact.**

Xét dãy hàm $\{x_n\}_{n=1}^\infty \subset C[0, 1]$ xác định bởi:

$$x_n(t) = t^n, \quad t \in [0, 1],\; n \in \mathbb{N}^*.$$

Với mỗi $n \ge 1$, $x_n$ liên tục trên $[0, 1]$ và $\|x_n\| = \max_{t \in [0, 1]} |t^n| = 1$, nên $\{x_n\}_{n=1}^\infty$ là một dãy bị chặn trong $C[0, 1]$.

Áp dụng toán tử $A$ lên dãy $\{x_n\}$, ta thu được dãy ảnh $\{Ax_n\}_{n=1}^\infty$ với:

$$(Ax_n)(t) = x_n(t^2) = (t^2)^n = t^{2n}, \quad t \in [0, 1],\; n \in \mathbb{N}^*.$$

Giả sử phản chứng rằng $A$ là toán tử compact. Theo đặc trưng của toán tử compact, vì $\{x_n\}$ bị chặn nên dãy ảnh $\{Ax_n\}_{n=1}^\infty$ phải chứa một dãy con $\{Ax_{n_k}\}_{k=1}^\infty$ (với $n_1 < n_2 < \dots$) hội tụ theo chuẩn của $C[0, 1]$ tới một hàm $y \in C[0, 1]$, tức là:

$$\lim_{k \to \infty} \|Ax_{n_k} - y\| = \lim_{k \to \infty} \max_{t \in [0, 1]} |t^{2n_k} - y(t)| = 0.$$

Vì $|t^{2n_k} - y(t)| \le \|Ax_{n_k} - y\|$ với mọi $t \in [0, 1]$, từ sự hội tụ theo chuẩn trên kéo theo sự hội tụ điểm:

$$y(t) = \lim_{k \to \infty} (Ax_{n_k})(t) = \lim_{k \to \infty} t^{2n_k}, \quad \forall t \in [0, 1].$$

Tuy nhiên, tính trực tiếp giới hạn điểm khi $k \to \infty$ (do $n_k \to \infty$):
- Với $t \in [0, 1)$: vì $0 \le t < 1$ nên $\lim_{k \to \infty} t^{2n_k} = 0$, suy ra $y(t) = 0$.
- Với $t = 1$: $1^{2n_k} = 1$ với mọi $k \ge 1$, nên $y(1) = 1$.

Vậy

$$y(t) = \begin{cases} 0, & 0 \le t < 1, \\ 1, & t = 1. \end{cases}$$

Hàm $y(t)$ gián đoạn tại $t = 1$ (vì $\lim_{t \to 1^-} y(t) = 0 \neq 1 = y(1)$), nên $y \notin C[0, 1]$, mâu thuẫn với giả thiết $y \in C[0, 1]$.

**Kết luận:** Toán tử $A : C[0, 1] \to C[0, 1]$ xác định bởi $(Ax)(t) = x(t^2)$ là toán tử tuyến tính liên tục (thậm chí đẳng cự) nhưng **không phải là toán tử compact**. $\blacksquare$

---

## Đề 2 — Kỳ 20181 (K62) (`GTH_CK_20181_K62.pdf`)

### Câu 1 (2,5 điểm)

#### 1. Đề bài
Cho $X$ là không gian định chuẩn. CMR $X$ nhúng tuyến tính đẳng cự vào $X^{**}$, nghĩa là tồn tại ánh xạ tuyến tính $F : X \to X^{**}$ sao cho $\|F(x)\| = \|x\|$.

#### 2. Kiến thức sử dụng
- **Không gian liên hợp $X^*$ và không gian đối ngẫu thứ hai $X^{**}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 2.4, trang 34; Bản đồ kiến thức mục 127):** Cho không gian định chuẩn $X$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo bài giảng HUST). Không gian liên hợp là $X^* = \mathcal{L}(X, \mathbb{K})$ với chuẩn $\|f\|_{X^*} = \sup_{\|x\|_X = 1}|f(x)|$ (khi $X \neq \{0\}$), và không gian đối ngẫu thứ hai là $X^{**} = (X^*)^* = \mathcal{L}(X^*, \mathbb{K})$ với chuẩn $\|\Phi\|_{X^{**}} = \sup_{\|f\|_{X^*} = 1}|\Phi(f)|$ (khi $X^* \neq \{0\}$).
- **Phép nhúng chính tắc (`Tuan_9-11.Kgian_dinh_chuan.pdf`, trang 35; `Baitap.pdf`, Chương 3, bài 14; Bản đồ kiến thức mục 128):** Ánh xạ $F : X \to X^{**}$ cho bởi $(F(x))(f) = f(x)$ với mọi $x \in X, f \in X^*$.
- **Định lý Hahn–Banach (dạng thác triển phiếm hàm tuyến tính liên tục):** Cho không gian định chuẩn $X$, không gian vector con $M \subset X$ và phiếm hàm tuyến tính liên tục $g_0 \in M^*$. Khi đó tồn tại phiếm hàm tuyến tính liên tục $g \in X^*$ sao cho $g|_M = g_0$ và $\|g\|_{X^*} = \|g_0\|_{M^*}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Cấu trúc chứng minh $3$ bước chặt chẽ (theo slide `Tuan_9-11`, trang 35):**
  1. Định nghĩa $F(x)(f) = f(x)$ và kiểm tra $F(x) \in X^{**}$ với mọi $x \in X$ (tuyến tính và bị chặn trên $X^*$), đồng thời suy ra $\|F(x)\|_{X^{**}} \le \|x\|_X$.
  2. Chứng minh $F : X \to X^{**}$ là ánh xạ tuyến tính.
  3. Chứng minh $\|F(x)\|_{X^{**}} \ge \|x\|_X$ với mọi $x \in X$: tách riêng trường hợp $x = 0$, còn với $x \neq 0$, định nghĩa phiếm hàm $g_0(\alpha x) = \alpha \|x\|_X$ trên không gian con $1$-chiều $M = \operatorname{span}\{x\}$, kiểm tra $g_0 \in M^*$ và $\|g_0\|_{M^*} = 1$, rồi dùng Định lý Hahn–Banach mở rộng thành $g \in X^*$ có $\|g\|_{X^*} = 1$ và $g(x) = \|x\|_X$.
- **Lỗi dễ mất điểm:** Quên kiểm tra $F(x) \in X^{**}$ trước khi chứng minh $F$ tuyến tính; không xét riêng trường hợp $x = 0$ (khi đó không có phần tử $f \neq 0$ hoặc không cần Hahn–Banach); hoặc quên tính và chứng minh $\|g_0\|_{M^*} = 1$.

#### 4. Lời giải chuẩn tự luận

Xét không gian định chuẩn $X$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn).

Với mỗi $x \in X$, ta định nghĩa hàm $F(x) : X^* \to \mathbb{K}$ theo công thức:

$$(F(x))(f) = f(x), \quad \forall f \in X^*.$$

Ta tiến hành chứng minh qua ba bước:

**Bước 1: Chứng minh với mọi $x \in X$, ta có $F(x) \in X^{**}$ và $\|F(x)\|_{X^{**}} \le \|x\|_X$.**

Cố định $x \in X$:
- *Tính tuyến tính của $F(x)$:* Với mọi $\alpha, \beta \in \mathbb{K}$ và mọi $f, g \in X^*$, theo định nghĩa phép toán trong $X^*$:

$$(F(x))(\alpha f + \beta g) = (\alpha f + \beta g)(x) = \alpha f(x) + \beta g(x) = \alpha (F(x))(f) + \beta (F(x))(g).$$

Vậy $F(x) : X^* \to \mathbb{K}$ là phiếm hàm tuyến tính.
- *Tính bị chặn (liên tục) của $F(x)$:* Với mọi $f \in X^*$, vì $f \in \mathcal{L}(X, \mathbb{K})$ nên ta có:

$$|(F(x))(f)| = |f(x)| \le \|f\|_{X^*} \cdot \|x\|_X.$$

Bất đẳng thức này chứng tỏ $F(x)$ là phiếm hàm tuyến tính bị chặn (do đó liên tục) trên $X^*$, tức là $F(x) \in (X^*)^* = X^{**}$, đồng thời theo định nghĩa chuẩn toán tử:

$$\|F(x)\|_{X^{**}} \le \|x\|_X.$$

**Bước 2: Chứng minh ánh xạ $F : X \to X^{**}$ là ánh xạ tuyến tính.**

Lấy $\alpha, \beta \in \mathbb{K}$ và $x, y \in X$ bất kỳ. Với mọi $f \in X^*$, do $f$ là phiếm hàm tuyến tính trên $X$:

$$(F(\alpha x + \beta y))(f) = f(\alpha x + \beta y) = \alpha f(x) + \beta f(y) = \alpha (F(x))(f) + \beta (F(y))(f) = \bigl(\alpha F(x) + \beta F(y)\bigr)(f).$$

Vì đẳng thức trên đúng với mọi $f \in X^*$, ta suy ra:

$$F(\alpha x + \beta y) = \alpha F(x) + \beta F(y).$$

Vậy $F : X \to X^{**}$ là ánh xạ tuyến tính.

**Bước 3: Chứng minh $\|F(x)\|_{X^{**}} \ge \|x\|_X$ với mọi $x \in X$, suy ra $\|F(x)\|_{X^{**}} = \|x\|_X$.**

- *Trường hợp $x = 0$:* Từ Bước 1 ta có $0 \le \|F(0)\|_{X^{**}} \le \|0\|_X = 0$, nên $\|F(0)\|_{X^{**}} = 0 = \|0\|_X$.
- *Trường hợp $x \neq 0$:* Xét không gian con $1$-chiều $M = \operatorname{span}\{x\} = \{\alpha x \mid \alpha \in \mathbb{K}\} \subset X$. Vì $x \neq 0$, biểu diễn $u = \alpha x$ của mỗi $u \in M$ là duy nhất. Định nghĩa phiếm hàm $g_0 : M \to \mathbb{K}$ bởi:

$$g_0(\alpha x) = \alpha \|x\|_X, \quad \forall \alpha \in \mathbb{K}.$$

Ta kiểm tra trực tiếp $g_0 \in M^*$ và $\|g_0\|_{M^*} = 1$:
  1. *Tính tuyến tính:* Với mọi $\lambda_1, \lambda_2 \in \mathbb{K}$ và mọi $u_1 = \alpha_1 x, u_2 = \alpha_2 x \in M$:

  $$g_0(\lambda_1 u_1 + \lambda_2 u_2) = g_0\bigl((\lambda_1 \alpha_1 + \lambda_2 \alpha_2)x\bigr) = (\lambda_1 \alpha_1 + \lambda_2 \alpha_2)\|x\|_X = \lambda_1 g_0(u_1) + \lambda_2 g_0(u_2).$$

  2. *Chuẩn của $g_0$ trên $M$:* Với mọi $u = \alpha x \in M$, ta có $|g_0(u)| = |\alpha|\|x\|_X = \|\alpha x\|_X = \|u\|_X$, suy ra $g_0$ bị chặn trên $M$ và $\|g_0\|_{M^*} \le 1$. Mặt khác, lấy $u_0 = x \in M$ (với $\|u_0\|_X = \|x\|_X > 0$), ta có $|g_0(x)| = \|x\|_X$, nên $\|g_0\|_{M^*} \ge \frac{|g_0(x)|}{\|x\|_X} = 1$. Do đó $\|g_0\|_{M^*} = 1$.

  Áp dụng **Định lý Hahn–Banach** cho không gian con $M \subset X$ và phiếm hàm $g_0 \in M^*$, tồn tại phiếm hàm tuyến tính liên tục $g \in X^*$ sao cho $g|_M = g_0$ và $\|g\|_{X^*} = \|g_0\|_{M^*} = 1$.
  Khi đó $g \neq 0$ (vì $\|g\|_{X^*} = 1$) và $g(x) = g_0(x) = \|x\|_X$. Theo công thức tính chuẩn trong $X^{**}$:

  $$\|F(x)\|_{X^{**}} = \sup_{f \in X^*,\, f \neq 0} \frac{|(F(x))(f)|}{\|f\|_{X^*}} \ge \frac{|(F(x))(g)|}{\|g\|_{X^*}} = \frac{|g(x)|}{1} = \|x\|_X.$$

Kết hợp với bất đẳng thức $\|F(x)\|_{X^{**}} \le \|x\|_X$ ở Bước 1, ta thu được $\|F(x)\|_{X^{**}} = \|x\|_X$ với mọi $x \in X$.

Do $F$ tuyến tính và bảo toàn chuẩn nên với mọi $x, y \in X$, $\|F(x) - F(y)\|_{X^{**}} = \|F(x - y)\|_{X^{**}} = \|x - y\|_X$ (đặc biệt $F(x) = F(y) \implies x = y$, nên $F$ là đơn ánh). Vậy $F$ là phép nhúng tuyến tính đẳng cự từ $X$ vào $X^{**}$. $\blacksquare$

---

### Câu 2 (2,5 điểm)

#### 1. Đề bài
Cho $\{e_i\}_{i=1}^\infty$ là một hệ trực chuẩn trong không gian Hinbe (đầy đủ) khả ly. CMR hệ $\{e_i\}_{i=1}^\infty$ đầy đủ (và do đó đóng kín) khi và chỉ khi:

$$\text{nếu } \langle x, e_i \rangle = 0 \ \forall i \implies x = 0,$$

nghĩa là không tồn tại véctơ $x \neq 0$ trực giao với mọi $e_i$ của hệ.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert khả ly (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.1, 1.3; Bản đồ kiến thức mục 154, 165):** $H$ là không gian tiền Hilbert đầy đủ (theo chuẩn $\|x\| = \sqrt{\langle x, x \rangle}$) và chứa một tập con đếm được trù mật.
- **Hệ trực chuẩn, chuỗi Fourier và bất đẳng thức Bessel (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 14–16; Bản đồ kiến thức mục 158–159):** Với hệ trực chuẩn $\{e_i\}_{i=1}^\infty$ ($\langle e_i, e_j \rangle = \delta_{ij}$), mọi $x \in H$ có các hệ số Fourier $c_i = \langle x, e_i \rangle$ thỏa mãn bất đẳng thức Bessel $\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2$.
- **Hệ trực chuẩn đầy đủ và đóng kín (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 17–18; `Baitap.pdf`, Chương 4, bài 13; Bản đồ kiến thức mục 160–161):** Trong không gian Hilbert $H$, hệ trực chuẩn $\{e_i\}_{i=1}^\infty$ được gọi là **đóng kín** nếu $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$ (tức họ các tổ hợp tuyến tính hữu hạn của $\{e_i\}$ trù mật trong $H$, tương đương mọi $x \in H$ khai triển được thành chuỗi Fourier $x = \sum_{i=1}^\infty \langle x, e_i \rangle e_i$ và thỏa mãn đẳng thức Parseval $\|x\|^2 = \sum_{i=1}^\infty |\langle x, e_i \rangle|^2$). Đề bài yêu cầu chứng minh điều kiện trù mật / khai triển đầy đủ đó tương đương với điều kiện không tồn tại $x \neq 0$ trực giao với mọi $e_i$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Làm rõ hai mệnh đề cần chứng minh tương đương:**
  - Mệnh đề $(1)$: Hệ $\{e_i\}_{i=1}^\infty$ đóng kín (tức $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$, và từ đó mọi $x \in H$ có khai triển $x = \sum_{i=1}^\infty \langle x, e_i \rangle e_i$).
  - Mệnh đề $(2)$: Với mọi $x \in H$, nếu $\langle x, e_i \rangle = 0 \ \forall i \ge 1$ thì $x = 0$.
- **Hướng chứng minh:**
  - $(1) \implies (2)$: Từ $x \in H$ trực giao với từng $e_i$, suy ra $x$ trực giao với mọi tổ hợp tuyến tính hữu hạn $u \in \operatorname{span}\{e_i\}_{i=1}^\infty$. Nhờ tính trù mật $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$, chọn dãy $u_n \to x$ và dùng bất đẳng thức Cauchy–Schwarz để chứng minh $\langle x, x \rangle = 0 \implies x = 0$.
  - $(2) \implies (1)$: Lấy $x \in H$ bất kỳ, lập dãy tổng riêng Fourier $s_n = \sum_{i=1}^n \langle x, e_i \rangle e_i \in \operatorname{span}\{e_i\}_{i=1}^\infty$. Chứng minh bất đẳng thức Bessel và tính chất Cauchy của $\{s_n\}$; nhờ $H$ là **không gian Hilbert (đầy đủ)**, tồn tại $y = \lim_{n \to \infty} s_n \in H$. Chứng minh $\langle x - y, e_m \rangle = 0$ với mọi $m \ge 1$, từ giả thiết $(2)$ suy ra $x = y = \sum_{i=1}^\infty \langle x, e_i \rangle e_i \in \overline{\operatorname{span}\{e_i\}_{i=1}^\infty}$, dẫn tới $\overline{\operatorname{span}\{e_i\}_{i=1}^\infty} = H$ (hệ đóng kín) và đẳng thức Parseval $\|x\|^2 = \sum_{i=1}^\infty |\langle x, e_i \rangle|^2$.
- **Lỗi dễ mất điểm:** Chỉ viết định nghĩa suông mà không chứng minh cả hai chiều; hoặc quên chỉ rõ chỗ dùng tính đầy đủ của không gian Hilbert $H$ để kết luận chuỗi Fourier $\sum_{i=1}^\infty \langle x, e_i \rangle e_i$ hội tụ tới một phần tử $y \in H$.

#### 4. Lời giải chuẩn tự luận

Gọi $H$ là không gian Hilbert (đầy đủ) khả ly trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, tích vô hướng ký hiệu $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai nếu $\mathbb{K} = \mathbb{C}$).

Đặt $E = \operatorname{span}\{e_i\}_{i=1}^\infty$ là tập hợp tất cả các tổ hợp tuyến tính hữu hạn của hệ trực chuẩn $\{e_i\}_{i=1}^\infty$. Trong giáo trình chuẩn (và bài tập Chương 4, bài 13), phát biểu của đề bài yêu cầu chứng minh sự tương đương giữa hai tính chất:
- **(I) Hệ $\{e_i\}_{i=1}^\infty$ đầy đủ và đóng kín trong $H$:** Mọi $x \in H$ đều xấp xỉ được với độ chính xác tùy ý bởi các tổ hợp tuyến tính hữu hạn của hệ, tức là $\overline{E} = H$ (và đồng thời mọi $x \in H$ biểu diễn được thành chuỗi Fourier $x = \sum_{i=1}^\infty \langle x, e_i \rangle e_i$, thỏa mãn đẳng thức Parseval $\|x\|^2 = \sum_{i=1}^\infty |\langle x, e_i \rangle|^2$).
- **(II) Điều kiện trực giao tầm thường:** Với mọi $x \in H$, nếu $\langle x, e_i \rangle = 0$ với mọi $i \ge 1$ thì $x = 0$ (không tồn tại vector $x \neq 0$ trực giao với mọi $e_i$ của hệ).

Ta chứng minh đầy đủ cả hai chiều tương đương $(\mathrm{I}) \iff (\mathrm{II})$:

**Chiều thuận $(\mathrm{I}) \implies (\mathrm{II})$:**

Giả sử $\overline{E} = H$. Lấy $x \in H$ thỏa mãn $\langle x, e_i \rangle = 0$ với mọi $i \ge 1$.
1. Xét phần tử bất kỳ $u = \sum_{i=1}^k \alpha_i e_i \in E$ ($k \in \mathbb{N}^*$, $\alpha_i \in \mathbb{K}$). Do tính chất của tích vô hướng, ta có:

$$\langle x, u \rangle = \left\langle x, \sum_{i=1}^k \alpha_i e_i \right\rangle = \sum_{i=1}^k \overline{\alpha_i} \langle x, e_i \rangle = 0$$

(trong đó $\overline{\alpha_i} = \alpha_i$ nếu $\mathbb{K} = \mathbb{R}$).
2. Vì $\overline{E} = H$, tồn tại dãy $\{u_n\}_{n=1}^\infty \subset E$ sao cho $\lim_{n \to \infty} \|x - u_n\| = 0$.
3. Vì $\langle x, u_n \rangle = 0$ với mọi $n \ge 1$, áp dụng bất đẳng thức Cauchy–Schwarz ta được:

$$\|x\|^2 = |\langle x, x \rangle| = |\langle x, x - u_n \rangle + \langle x, u_n \rangle| = |\langle x, x - u_n \rangle| \le \|x\| \cdot \|x - u_n\| \xrightarrow{n \to \infty} \|x\| \cdot 0 = 0.$$

Suy ra $\|x\|^2 = 0$, kéo theo $x = 0$. Vậy điều kiện $(\mathrm{II})$ được thỏa mãn.

**Chiều đảo $(\mathrm{II}) \implies (\mathrm{I})$:**

Giả sử mọi vector $x \in H$ thỏa mãn $\langle x, e_i \rangle = 0$ ($\forall i \ge 1$) đều bằng $0$. Lấy $x \in H$ bất kỳ, đặt $c_i = \langle x, e_i \rangle$ với $i \ge 1$, và xét dãy tổng riêng Fourier:

$$s_n = \sum_{i=1}^n c_i e_i \in E, \quad n \ge 1.$$

1. **Thiết lập bất đẳng thức Bessel và sự hội tụ của $\{s_n\}$:** Với mỗi $n \ge 1$, xét $y_n = x - s_n$. Với mọi $m \in \{1, 2, \dots, n\}$, ta tính được:

$$\langle y_n, e_m \rangle = \left\langle x - \sum_{i=1}^n c_i e_i, e_m \right\rangle = \langle x, e_m \rangle - \sum_{i=1}^n c_i \langle e_i, e_m \rangle = c_m - \sum_{i=1}^n c_i \delta_{im} = 0.$$

Từ đó $\langle y_n, s_n \rangle = \sum_{m=1}^n \overline{c_m}\langle y_n, e_m \rangle = 0$, nên $y_n \perp s_n$. Theo định lý Pythagore cho các vector trực giao:

$$\|x\|^2 = \|y_n + s_n\|^2 = \|y_n\|^2 + \|s_n\|^2 = \|y_n\|^2 + \sum_{i=1}^n |c_i|^2 \ge \sum_{i=1}^n |c_i|^2, \quad \forall n \ge 1.$$

Cho $n \to \infty$, chuỗi số không âm $\sum_{i=1}^\infty |c_i|^2$ bị chặn trên bởi $\|x\|^2$, nên hội tụ và thỏa mãn bất đẳng thức Bessel:

$$\sum_{i=1}^\infty |c_i|^2 \le \|x\|^2 < \infty.$$

Nhờ chuỗi số $\sum_{i=1}^\infty |c_i|^2$ hội tụ, với mọi $m > n \ge 1$, áp dụng tính trực chuẩn của $\{e_i\}$:

$$\|s_m - s_n\|^2 = \left\|\sum_{i=n+1}^m c_i e_i\right\|^2 = \sum_{i=n+1}^m |c_i|^2 \xrightarrow{m, n \to \infty} 0.$$

Vậy $\{s_n\}_{n=1}^\infty$ là dãy Cauchy trong không gian Hilbert $H$. Vì $H$ đầy đủ nên tồn tại phần tử $y \in H$ sao cho $\lim_{n \to \infty} \|s_n - y\| = 0$, tức là $y = \sum_{i=1}^\infty c_i e_i$.
2. **Chứng minh $x - y$ trực giao với mọi $e_m$:** Cố định một chỉ số $m \ge 1$ bất kỳ. Với mọi $n \ge m$, ta đã có $\langle x - s_n, e_m \rangle = 0$. Do đó, áp dụng bất đẳng thức Cauchy–Schwarz:

$$|\langle x - y, e_m \rangle| = |\langle x - y, e_m \rangle - \langle x - s_n, e_m \rangle| = |\langle s_n - y, e_m \rangle| \le \|s_n - y\| \cdot \|e_m\| = \|s_n - y\| \xrightarrow{n \to \infty} 0.$$

Suy ra $\langle x - y, e_m \rangle = 0$ với mọi $m \ge 1$.
3. **Suy ra khai triển Fourier và tính đóng kín $\overline{E} = H$:** Áp dụng giả thiết $(\mathrm{II})$ cho vector $x - y \in H$, ta thu được $x - y = 0$, nghĩa là:

$$x = y = \lim_{n \to \infty} s_n = \sum_{i=1}^\infty \langle x, e_i \rangle e_i.$$

Vì $s_n \in E$ với mọi $n \ge 1$ nên $x \in \overline{E}$. Do $x \in H$ là tùy ý, ta kết luận $\overline{E} = H$, tức hệ $\{e_i\}_{i=1}^\infty$ đóng kín (và đầy đủ) trong $H$. Hơn nữa, vì $\|x - s_n\|^2 = \|y_n\|^2 = \|x\|^2 - \sum_{i=1}^n |c_i|^2$ và $\|x - s_n\| \to 0$, cho $n \to \infty$ ta thu được ngay đẳng thức Parseval $\|x\|^2 = \sum_{i=1}^\infty |\langle x, e_i \rangle|^2$. $\blacksquare$

---

### Câu 3 (2,5 điểm)

#### 1. Đề bài
Giả sử $f_n$ hội tụ theo độ đo đến $f$ đồng thời $f_n$ hội tụ theo độ đo đến $g$. CMR $f \sim g$.

#### 2. Kiến thức sử dụng
- **Không gian đo $(X, \mathcal{F}, \mu)$ và tính chất của độ đo (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 1.2, trang 10–12; Bản đồ kiến thức mục 66–67):** Độ đo $\mu : \mathcal{F} \to [0, +\infty]$ có tính đơn điệu ($A \subset B \implies \mu(A) \le \mu(B)$) và tính dưới $\sigma$-cộng tính ($\mu(\bigcup_{k=1}^\infty E_k) \le \sum_{k=1}^\infty \mu(E_k)$).
- **Hội tụ theo độ đo và quan hệ tương đương $f \sim g$ (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 2.2, trang 39; `Baitap.pdf`, Chương 2, bài 9; Bản đồ kiến thức mục 84–85):**
  - Cho dãy hàm đo được hữu hạn $\{f_n\}_{n=1}^\infty$ và các hàm đo được hữu hạn $f, g$ trên không gian đo $(X, \mathcal{F}, \mu)$ (hoặc trên tập đo được $A \in \mathcal{F}$). Ta nói $f_n$ **hội tụ theo độ đo** đến $f$ (ký hiệu $f_n \xrightarrow{\mu} f$) nếu:

  $$\forall \varepsilon > 0, \quad \lim_{n \to \infty} \mu\bigl(\{x \in X : |f_n(x) - f(x)| \ge \varepsilon\}\bigr) = 0.$$

  - Hai hàm $f, g$ gọi là tương đương ($f \sim g$) nếu $f = g$ hầu khắp nơi (h.k.n.) trên $X$, tức là $\mu\bigl(\{x \in X : f(x) \neq g(x)\}\bigr) = 0$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Kiểm tra tính đo được của các tập hợp sử dụng:** Trước khi lấy độ đo $\mu(E)$ và $\mu(E_k)$, cần chỉ rõ vì $f, g, f_n$ là các hàm đo được hữu hạn nên hiệu $f - g$, $f_n - f$, $f_n - g$ và giá trị tuyệt đối $|f - g|$, $|f_n - f|$, $|f_n - g|$ đều đo được. Nhờ vậy các tập $E_k = \{x \in X : |f(x) - g(x)| \ge \frac{1}{k}\}$ và $E = \{x \in X : f(x) \neq g(x)\} = \bigcup_{k=1}^\infty E_k$ đều thuộc $\sigma$-đại số $\mathcal{F}$ (không cần giả thiết thêm $\mu$ là độ đo đủ).
- **Bất đẳng thức tam giác phân tách sự kiện:** Với mỗi $k \in \mathbb{N}^*$, từ $\frac{1}{k} \le |f(x) - g(x)| \le |f(x) - f_n(x)| + |f_n(x) - g(x)|$ suy ra nếu $|f(x) - g(x)| \ge \frac{1}{k}$ thì ít nhất một trong hai đại lượng $|f_n(x) - f(x)|$, $|f_n(x) - g(x)|$ phải $\ge \frac{1}{2k}$.
- **Chuyển qua giới hạn rồi lấy hợp đếm được:** Cho $n \to \infty$ để thu được $\mu(E_k) = 0$ với mọi $k \ge 1$, rồi dùng tính dưới $\sigma$-cộng tính của $\mu$ suy ra $\mu(E) = \mu\left(\bigcup_{k=1}^\infty E_k\right) \le \sum_{k=1}^\infty \mu(E_k) = 0$.
- **Lỗi dễ mất điểm:** Quên kiểm tra $E, E_k \in \mathcal{F}$; hoặc viết trực tiếp $\mu(\{f \neq g\}) \le \mu(\{|f_n - f| \ge \varepsilon\}) + \mu(\{|f_n - g| \ge \varepsilon\})$ (sai, vì $\{f \neq g\}$ không bị chứa trong hợp hai tập kia với $\varepsilon > 0$ cố định; bắt buộc phải phân tầng qua $E_k = \{|f - g| \ge \frac{1}{k}\}$!).

#### 4. Lời giải chuẩn tự luận

Giả sử $\{f_n\}_{n=1}^\infty$, $f$, $g$ là các hàm đo được hữu hạn trên không gian đo $(X, \mathcal{F}, \mu)$ (hoặc trên một tập đo được $A \in \mathcal{F}$, ký hiệu chung là $X$), thỏa mãn $f_n \xrightarrow{\mu} f$ và $f_n \xrightarrow{\mu} g$.

Vì $f, g, f_n$ đều là các hàm đo được và hữu hạn nên các hàm hiệu $f - g$, $f_n - f$, $f_n - g$ và các hàm trị tuyệt đối $|f - g|$, $|f_n - f|$, $|f_n - g|$ đều đo được trên $X$. Do đó với mọi số thực $\eta > 0$, các tập mức $\{x \in X : |f(x) - g(x)| \ge \eta\}$, $\{x \in X : |f_n(x) - f(x)| \ge \eta\}$ và $\{x \in X : |f_n(x) - g(x)| \ge \eta\}$ đều thuộc $\sigma$-đại số $\mathcal{F}$.

Ta cần chứng minh $f \sim g$, tức là $f = g$ hầu khắp nơi trên $X$, hay $\mu(E) = 0$ với

$$E = \{x \in X : f(x) \neq g(x)\} = \{x \in X : |f(x) - g(x)| > 0\}.$$

Với mỗi số nguyên dương $k \in \mathbb{N}^*$, xét tập đo được:

$$E_k = \left\{x \in X : |f(x) - g(x)| \ge \frac{1}{k}\right\} \in \mathcal{F}.$$

Lấy bất kỳ $n \in \mathbb{N}^*$ và $x \in E_k$. Theo bất đẳng thức tam giác, ta có:

$$\frac{1}{k} \le |f(x) - g(x)| = \bigl|(f(x) - f_n(x)) + (f_n(x) - g(x))\bigr| \le |f_n(x) - f(x)| + |f_n(x) - g(x)|.$$

Từ đây suy ra không thể đồng thời xảy ra cả $|f_n(x) - f(x)| < \frac{1}{2k}$ lẫn $|f_n(x) - g(x)| < \frac{1}{2k}$ (vì nếu cả hai cùng xảy ra thì tổng của chúng sẽ nhỏ hơn $\frac{1}{2k} + \frac{1}{2k} = \frac{1}{k}$, mâu thuẫn). Do đó, hoặc $|f_n(x) - f(x)| \ge \frac{1}{2k}$ hoặc $|f_n(x) - g(x)| \ge \frac{1}{2k}$.

Như vậy, với mọi $n \ge 1$ và mọi $k \ge 1$, ta có bao hàm thức giữa các tập thuộc $\mathcal{F}$:

$$E_k \subset \left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\} \cup \left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}.$$

Áp dụng tính đơn điệu và tính dưới cộng tính hữu hạn của độ đo $\mu$, ta thu được:

$$0 \le \mu(E_k) \le \mu\!\left(\left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\}\right) + \mu\!\left(\left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}\right), \quad \forall n \ge 1.$$

Cố định $k \ge 1$ và đặt $\varepsilon = \frac{1}{2k} > 0$. Vì $f_n \xrightarrow{\mu} f$ và $f_n \xrightarrow{\mu} g$ nên theo định nghĩa hội tụ theo độ đo:

$$\lim_{n \to \infty} \mu\!\left(\left\{x \in X : |f_n(x) - f(x)| \ge \frac{1}{2k}\right\}\right) = 0 \quad \text{và} \quad \lim_{n \to \infty} \mu\!\left(\left\{x \in X : |f_n(x) - g(x)| \ge \frac{1}{2k}\right\}\right) = 0.$$

Cho $n \to \infty$ trong bất đẳng thức trên, theo nguyên lý kẹp ta suy ra $\mu(E_k) = 0$ với mọi $k \in \mathbb{N}^*$.

Mặt khác, một số thực dương $|f(x) - g(x)| > 0$ khi và chỉ khi tồn tại $k \in \mathbb{N}^*$ sao cho $|f(x) - g(x)| \ge \frac{1}{k}$, nên:

$$E = \{x \in X : |f(x) - g(x)| > 0\} = \bigcup_{k=1}^\infty E_k \in \mathcal{F}.$$

Áp dụng tính dưới $\sigma$-cộng tính của độ đo $\mu$:

$$0 \le \mu(E) = \mu\!\left(\bigcup_{k=1}^\infty E_k\right) \le \sum_{k=1}^\infty \mu(E_k) = \sum_{k=1}^\infty 0 = 0.$$

Suy ra $\mu(E) = 0$, tức là $f(x) = g(x)$ hầu khắp nơi trên $X$, hay $f \sim g$. $\blacksquare$

---

### Câu 4 (2,5 điểm)

#### 1. Đề bài
CMR toán tử $A : L^2[0, 1] \to L^2[0, 1]$ xác định bởi

$$(Ax)(t) = \int_0^t t x(s)\,ds, \quad 0 \le t \le 1$$

là tuyến tính liên tục và tìm toán tử liên hợp của $A$.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert $L^2[0, 1]$ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.1, trang 7; `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 3.2; Bản đồ kiến thức mục 146, 154):** Theo giáo trình HUST, $L^2[0, 1]$ là không gian Hilbert thực (trên trường $\mathbb{R}$) gồm các lớp tương đương hàm đo được Lebesgue $x$ thỏa mãn $\int_0^1 |x(t)|^2\,dt < \infty$, với tích vô hướng $\langle x, y \rangle = \int_0^1 x(t) y(t)\,dt$ và chuẩn $\|x\|_2 = \left(\int_0^1 |x(t)|^2\,dt\right)^{1/2}$. *(Nếu xét trên trường phức $\mathbb{C}$ thì $\langle x, y \rangle = \int_0^1 x(t)\overline{y(t)}\,dt$).*
- **Bất đẳng thức Cauchy–Schwarz dạng tích phân (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 3.2, trang 55; Bản đồ kiến thức mục 144):** $\int_a^b |f(s) g(s)|\,ds \le \left(\int_a^b |f(s)|^2\,ds\right)^{1/2} \left(\int_a^b |g(s)|^2\,ds\right)^{1/2}$.
- **Toán tử tuyến tính liên tục và chuẩn toán tử (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 2.2; Bản đồ kiến thức mục 117):** Toán tử tuyến tính $A : L^2[0, 1] \to L^2[0, 1]$ liên tục khi và chỉ khi nó bị chặn: $\exists K \ge 0$ sao cho $\|Ax\|_2 \le K\|x\|_2$ với mọi $x \in L^2[0, 1]$.
- **Định lý Fubini (`Tuan_6-8_Do_do_tich_phan.pdf`, mục 3.3, trang 65; Bản đồ kiến thức mục 101):** Nếu hàm $F(t, s)$ khả tích trên $[0, 1] \times [0, 1]$ (tức $\int_{[0, 1]^2} |F(t, s)|\,dt\,ds < \infty$) thì được phép đổi thứ tự lấy tích phân: $\int_0^1 \left(\int_0^1 F(t, s)\,ds\right) dt = \int_0^1 \left(\int_0^1 F(t, s)\,dt\right) ds$.
- **Toán tử liên hợp $A^*$ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.1, trang 33; `Baitap.pdf`, Chương 4, bài 20; Bản đồ kiến thức mục 169):** Cho $A \in \mathcal{L}(H)$, toán tử liên hợp $A^* \in \mathcal{L}(H)$ là toán tử duy nhất thỏa mãn $\langle Ax, y \rangle = \langle x, A^*y \rangle$ với mọi $x, y \in H$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Kiểm tra xác định tốt và không gian ảnh:** Với $x \in L^2[0, 1]$, trước hết chứng minh $x \in L^1[0, 1]$ (nhờ bất đẳng thức Cauchy–Schwarz trên $[0, 1]$), suy ra tích phân $\int_0^t x(s)\,ds$ tồn tại hữu hạn với mọi $t \in [0, 1]$ và $(Ax)(t)$ phụ thuộc không đổi theo lớp tương đương của $x$ h.k.n., đồng thời $Ax \in L^2[0, 1]$.
- **Chứng minh $A$ tuyến tính liên tục:** Chứng minh tuyến tính từ tính tuyến tính của tích phân; đánh giá $|(Ax)(t)| \le t^{3/2}\|x\|_2$ bằng Cauchy–Schwarz trên $[0, t]$, rồi bình phương lấy tích phân trên $[0, 1]$ để thu được $\|Ax\|_2 \le \frac{1}{2}\|x\|_2$.
- **Tìm $A^*$ bằng Định lý Fubini:** Viết $\langle Ax, y \rangle$ dưới dạng tích phân hai lớp trên miền tam giác $T = \{(t, s) \in [0, 1]^2 : 0 \le s \le t \le 1\}$. **Bắt buộc kiểm tra điều kiện khả tích của hàm dưới dấu tích phân trên $[0, 1]^2$** trước khi áp dụng Định lý Fubini để đổi thứ tự tích phân từ $ds\,dt$ sang $dt\,ds$. Sau đó kiểm tra hàm nhận được $(By)(s) = \int_s^1 t y(t)\,dt$ thực sự thuộc $L^2[0, 1]$ trước khi kết luận $A^* = B$ theo tính duy nhất của toán tử liên hợp.
- **Lỗi dễ mất điểm:** Quên chứng minh $Ax \in L^2[0, 1]$ và $A^*y \in L^2[0, 1]$; đổi thứ tự lấy tích phân không kiểm tra điều kiện Định lý Fubini; hoặc nhầm cận tích phân khi đổi thứ tự trên miền $0 \le s \le t \le 1$ (đúng là $s \in [0, 1]$ và $t \in [s, 1]$).

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $L^2[0, 1]$ trên trường vô hướng $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn với tích vô hướng $\langle x, y \rangle = \int_0^1 x(t) y(t)\,dt$ và chuẩn $\|x\|_2 = \left(\int_0^1 |x(t)|^2\,dt\right)^{1/2}$. *(Lưu ý: Nếu xét trên trường $\mathbb{C}$ với $\langle x, y \rangle = \int_0^1 x(t)\overline{y(t)}\,dt$, công thức của $A^*$ tìm được bên dưới hoàn toàn không thay đổi vì nhân $t$ là hàm thực).*

**Bước 1: Chứng minh $A$ xác định tốt từ $L^2[0, 1]$ vào $L^2[0, 1]$, là toán tử tuyến tính và liên tục.**

1. *Tính xác định tốt và tính bị chặn:*
   Lấy $x \in L^2[0, 1]$ bất kỳ. Với mọi $t \in [0, 1]$, áp dụng bất đẳng thức Cauchy–Schwarz dạng tích phân trên đoạn $[0, t]$ cho hai hàm $1 \in L^2[0, t]$ và $|x| \in L^2[0, t]$:

   $$\int_0^t |x(s)|\,ds = \int_0^t 1 \cdot |x(s)|\,ds \le \left(\int_0^t 1^2\,ds\right)^{1/2} \left(\int_0^t |x(s)|^2\,ds\right)^{1/2} \le \sqrt{t} \left(\int_0^1 |x(s)|^2\,ds\right)^{1/2} = \sqrt{t}\,\|x\|_2 < \infty.$$

   Do đó $x$ khả tích trên $[0, t]$ với mọi $t \in [0, 1]$, tích phân $(Ax)(t) = t \int_0^t x(s)\,ds$ luôn xác định hữu hạn tại mọi $t \in [0, 1]$. Hơn nữa, nếu $x_1 = x_2$ h.k.n. trên $[0, 1]$ thì $\int_0^t x_1(s)\,ds = \int_0^t x_2(s)\,ds$ với mọi $t \in [0, 1]$, nên $Ax$ không phụ thuộc vào cách chọn đại diện trong lớp tương đương của $x$ thuộc $L^2[0, 1]$.
   Đồng thời, với mọi $t \in [0, 1]$:

   $$|(Ax)(t)| = t \left|\int_0^t x(s)\,ds\right| \le t \int_0^t |x(s)|\,ds \le t \cdot \sqrt{t}\,\|x\|_2 = t^{3/2}\|x\|_2.$$

   Vì $t \mapsto \int_0^t x(s)\,ds$ là hàm liên tục trên $[0, 1]$ (theo tính chất tích phân hàm khả tích Lebesgue) nên $Ax$ là hàm liên tục trên $[0, 1]$ (do đó đo được). Bình phương hai vế và lấy tích phân trên $[0, 1]$:

   $$\|Ax\|_2^2 = \int_0^1 |(Ax)(t)|^2\,dt \le \int_0^1 t^3 \|x\|_2^2\,dt = \|x\|_2^2 \int_0^1 t^3\,dt = \frac{1}{4}\|x\|_2^2 < \infty.$$

   Suy ra $Ax \in L^2[0, 1]$ và

   $$\|Ax\|_2 \le \frac{1}{2}\|x\|_2, \quad \forall x \in L^2[0, 1].$$

2. *Tính tuyến tính:*
   Với mọi $\alpha, \beta \in \mathbb{K}$, mọi $x, y \in L^2[0, 1]$ và mọi $t \in [0, 1]$, theo tính tuyến tính của tích phân Lebesgue:

   $$(A(\alpha x + \beta y))(t) = \int_0^t t\bigl(\alpha x(s) + \beta y(s)\bigr)\,ds = \alpha \int_0^t t x(s)\,ds + \beta \int_0^t t y(s)\,ds = \alpha(Ax)(t) + \beta(Ay)(t).$$

   Vậy $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$.

   Kết hợp tính tuyến tính và đánh giá bị chặn $\|Ax\|_2 \le \frac{1}{2}\|x\|_2$ ($\forall x \in L^2[0, 1]$), ta kết luận $A : L^2[0, 1] \to L^2[0, 1]$ là **toán tử tuyến tính liên tục** (với $\|A\| \le \frac{1}{2}$).

**Bước 2: Tìm toán tử liên hợp $A^* : L^2[0, 1] \to L^2[0, 1]$.**

Lấy $x, y \in L^2[0, 1]$ bất kỳ. Ta có:

$$\langle Ax, y \rangle = \int_0^1 (Ax)(t)\,y(t)\,dt = \int_0^1 \left(\int_0^t t\,x(s)\,ds\right) y(t)\,dt.$$

Xét hàm hai biến trên hình vuông $[0, 1] \times [0, 1]$ xác định bởi:

$$F(t, s) = t\,x(s)\,y(t)\,\mathbf{1}_{\Delta}(t, s), \quad \text{trong đó } \Delta = \{(t, s) \in [0, 1] \times [0, 1] : 0 \le s \le t \le 1\}.$$

*(Nếu xét trên trường $\mathbb{C}$ thì thay $y(t)$ bởi $\overline{y(t)}$ trong $F(t, s)$).*

- *Kiểm tra điều kiện áp dụng Định lý Fubini:* Tập $\Delta$ là tập đóng trong $\mathbb{R}^2$ nên đo được Lebesgue trên $[0, 1]^2$, kéo theo $F(t, s)$ đo được trên $[0, 1] \times [0, 1]$. Hơn nữa, theo đánh giá ở Bước 1 và bất đẳng thức Cauchy–Schwarz trên $[0, 1]$:

  $$\int_0^1 \left(\int_0^1 |F(t, s)|\,ds\right) dt = \int_0^1 |y(t)| \left(\int_0^t t|x(s)|\,ds\right) dt \le \int_0^1 t^{3/2} \|x\|_2 |y(t)|\,dt \le \|x\|_2 \left(\int_0^1 t^3\,dt\right)^{1/2} \|y\|_2 = \frac{1}{2}\|x\|_2 \|y\|_2 < \infty.$$

  Theo Định lý Fubini (và định lý Tonelli đối với hàm không âm $|F|$), hàm $F$ khả tích Lebesgue trên $[0, 1] \times [0, 1]$, nên ta được phép đổi thứ tự lấy tích phân.

- *Đổi thứ tự lấy tích phân:* Vì điều kiện $0 \le s \le t \le 1$ tương đương với $0 \le s \le 1$ và $s \le t \le 1$, ta tính được:

  $$\langle Ax, y \rangle = \int_{[0, 1]^2} F(t, s)\,dt\,ds = \int_0^1 \left(\int_s^1 t\,x(s)\,y(t)\,dt\right) ds = \int_0^1 x(s) \left(\int_s^1 t\,y(t)\,dt\right) ds.$$

  *(Trong trường hợp $\mathbb{C}$: $\langle Ax, y \rangle = \int_0^1 x(s)\left(\int_s^1 t\,\overline{y(t)}\,dt\right) ds = \int_0^1 x(s)\,\overline{\left(\int_s^1 t\,y(t)\,dt\right)}\,ds$).*

- *Kiểm tra toán tử thu được tác động vào $L^2[0, 1]$:* Đặt

  $$(By)(s) = \int_s^1 t\,y(t)\,dt, \quad 0 \le s \le 1.$$

  Với mọi $y \in L^2[0, 1]$ và mọi $s \in [0, 1]$, áp dụng bất đẳng thức Cauchy–Schwarz trên $[s, 1]$:

  $$|(By)(s)| \le \int_s^1 t|y(t)|\,dt \le \int_0^1 t|y(t)|\,dt \le \left(\int_0^1 t^2\,dt\right)^{1/2}\left(\int_0^1 |y(t)|^2\,dt\right)^{1/2} = \frac{1}{\sqrt{3}}\|y\|_2 < \infty.$$

  Hàm $By$ liên tục trên $[0, 1]$ và bình phương khả tích trên $[0, 1]$ (vì $\int_0^1 |(By)(s)|^2\,ds \le \frac{1}{3}\|y\|_2^2 < \infty$), nên $By \in L^2[0, 1]$.

Từ đẳng thức trên, với mọi $x, y \in L^2[0, 1]$, ta có:

$$\langle Ax, y \rangle = \langle x, By \rangle.$$

Do tính duy nhất của toán tử liên hợp $A^* : L^2[0, 1] \to L^2[0, 1]$ thỏa mãn hệ thức $\langle Ax, y \rangle = \langle x, A^*y \rangle$ với mọi $x, y \in L^2[0, 1]$, ta suy ra $A^* = B$, tức là:

$$(A^*y)(t) = \int_t^1 s\,y(s)\,ds, \quad 0 \le t \le 1$$

với mọi $y \in L^2[0, 1]$. $\blacksquare$
