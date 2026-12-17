# Đáp Án Chi Tiết — Kỳ 20171 (K61 — Đề 2) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20171_K61.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề 2 — Kỳ 20171 (K61) (`GTH_CK_20171_K61.pdf`)

### Câu 1 (3 điểm)

#### 1. Đề bài
Chứng minh rằng mọi toán tử tuyến tính, có đồ thị đóng từ một không gian Banach vào một không gian Banach là toán tử liên tục.

#### 2. Kiến thức sử dụng
- **Không gian Banach và không gian tích trực tiếp (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, Định nghĩa 3 & Ví dụ 2; Bản đồ kiến thức mục 106, 108):** Không gian định chuẩn $(X, \|\cdot\|_X)$ đầy đủ (mọi dãy Cauchy trong $X$ đều hội tụ trong $X$) được gọi là không gian Banach. Với hai không gian Banach $X, Y$ trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định là $\mathbb{R}$ theo giáo trình chuẩn HUST), tích trực tiếp $X \times Y$ trang bị chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$ là một không gian Banach.
- **Đồ thị của toán tử và đặc trưng tập đóng theo dãy (`Tuan_1-5_Khong_gian_metric.pdf`, mục 14; `Tuan_9-11.Kgian_dinh_chuan.pdf`):** Cho ánh xạ $T : X \to Y$. Đồ thị của $T$ là tập $G(T) = \{(x, Tx) \mid x \in X\} \subseteq X \times Y$. Tập $G(T)$ đóng trong $X \times Y$ khi và chỉ khi với mọi dãy $\{x_n\}_{n=1}^\infty \subseteq X$, nếu $x_n \to x$ trong $X$ và $Tx_n \to y$ trong $Y$ thì $(x, y) \in G(T)$, tức là $y = Tx$.
- **Đặc trưng không gian đầy theo dãy hình cầu đóng thắt dần (`Tuan_1-5_Khong_gian_metric.pdf`, mục 31–32 — Định lý Cantor):** Trong không gian metric đầy $X$, mọi dãy hình cầu đóng lồng nhau $B_1 \supseteq B_2 \supseteq \cdots$ với bán kính $r_n \to 0$ đều có giao khác rỗng (gồm đúng một điểm).
- **Chuỗi hội tụ tuyệt đối trong không gian Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Mệnh đề 3, trang 51; Bản đồ kiến thức mục 141):** Trong không gian Banach $Y$, nếu chuỗi số $\sum_{j=1}^\infty \|y_j\|_Y < \infty$ thì chuỗi $\sum_{j=1}^\infty y_j$ hội tụ trong $Y$ và $\left\|\sum_{j=1}^\infty y_j\right\|_Y \le \sum_{j=1}^\infty \|y_j\|_Y$.
- **Điều kiện liên tục của toán tử tuyến tính (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định lý 2, trang 24; Bản đồ kiến thức mục 117):** Toán tử tuyến tính $T : X \to Y$ liên tục khi và chỉ khi $T$ bị chặn, tức là tồn tại hằng số $K > 0$ sao cho $\|Tx\|_Y \le K\|x\|_X$ với mọi $x \in X$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đây chính là chiều đảo của **Định lý Đồ thị đóng** cho toán tử tuyến tính $T : X \to Y$ giữa hai không gian Banach.
- **Hướng tư duy khép kín (chứng minh trực tiếp từ Định lý Cantor về dãy hình cầu đóng thắt dần):**
  1. Chia $X$ thành hợp đếm được các tập $U_n = \{x \in X \mid \|Tx\|_Y < n\}$, suy ra $X = \bigcup_{n=1}^\infty \overline{U_n}$.
  2. Dùng tính đầy đủ của $X$ (qua kỹ thuật xây dựng dãy hình cầu đóng thắt dần Cantor) để chứng minh tồn tại ít nhất một $\overline{U_{n_0}}$ có phần trong khác rỗng, tức chứa một hình cầu mở $B_X(x_0, r)$.
  3. Dùng tính tuyến tính của $T$ để tịnh tiến tâm hình cầu về $0$, thu được $B_X(0, r) \subseteq \overline{U_{2n_0}}$, rồi co giãn để suy ra $B_X(0, \delta \cdot 2^{-m}) \subseteq \overline{U_{2^{-m}}}$ với mọi $m \ge 0$.
  4. Dùng tính chất xấp xỉ điểm dính trong $\overline{U_{2^{-m}}}$ để phân tích mọi $x \in B_X(0, \delta)$ thành giới hạn của tổng riêng $s_k = \sum_{j=1}^k x_j$ sao cho $\sum_{j=1}^\infty \|Tx_j\|_Y < 2$. Nhờ tính đầy đủ của $Y$, $Ts_k$ hội tụ về $y \in Y$ với $\|y\|_Y < 2$.
  5. Sử dụng giả thiết $G(T)$ đóng trong $X \times Y$ để khẳng định $y = Tx$, từ đó $\|Tx\|_Y < 2$ trên $B_X(0, \delta)$ và suy ra $T$ bị chặn trên toàn $X$.
- **Lỗi dễ mất điểm:** Quên kiểm tra điều kiện $T$ là ánh xạ tuyến tính khi dùng $T(u_k - v_k) = Tu_k - Tv_k$ và $Ts_k = \sum_{j=1}^k Tx_j$; dùng trực tiếp Định lý phạm trù Baire mà không chứng minh lại bước tìm hình cầu nằm trong $\overline{U_{n_0}}$; quên xử lý riêng trường hợp $x = 0$ khi chuẩn hóa vectơ về hình cầu $B_X(0, \delta)$.

#### 4. Lời giải chuẩn tự luận

Xét hai không gian Banach $X, Y$ trên cùng trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$). Giả sử $T : X \to Y$ là một toán tử tuyến tính có đồ thị

$$G(T) = \{(x, Tx) \mid x \in X\} \subseteq X \times Y$$

là tập đóng trong không gian tích $X \times Y$ với chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$.

Ký hiệu các hình cầu mở và đóng trong $X$ lần lượt là $B_X(x_0, r) = \{x \in X \mid \|x - x_0\|_X < r\}$ và $\overline{B}_X(x_0, r) = \{x \in X \mid \|x - x_0\|_X \le r\}$. Ta chứng minh $T$ bị chặn (và do đó liên tục) qua các bước sau:

**Bước 1: Biểu diễn $X$ dưới dạng hợp đếm được và tìm hình cầu trong bao đóng $\overline{U_{n_0}}$.**

Với mỗi số nguyên dương $n \ge 1$, đặt:

$$U_n = \{x \in X \mid \|Tx\|_Y < n\}.$$

Vì $T$ xác định tại mọi $x \in X$, với mỗi $x \in X$ luôn tồn tại $n \in \mathbb{N}^*$ sao cho $\|Tx\|_Y < n$, tức $x \in U_n \subseteq \overline{U_n}$. Do đó:

$$X = \bigcup_{n=1}^{\infty} U_n = \bigcup_{n=1}^{\infty} \overline{U_n}.$$

Ta chứng minh tồn tại $n_0 \in \mathbb{N}^*$ sao cho phần trong $\operatorname{int}(\overline{U_{n_0}}) \neq \emptyset$.

Giả sử phản chứng rằng $\operatorname{int}(\overline{U_n}) = \emptyset$ với mọi $n \ge 1$. Đặt $V_n = X \setminus \overline{U_n}$. Khi đó:
- Vì $\overline{U_n}$ là tập đóng trong $X$, nên $V_n$ là tập mở trong $X$.
- Với mọi $x \in X$ và mọi $\rho > 0$, hình cầu mở $B_X(x, \rho)$ không thể nằm trọn trong $\overline{U_n}$ (vì nếu $B_X(x, \rho) \subseteq \overline{U_n}$ thì $x \in \operatorname{int}(\overline{U_n})$, mâu thuẫn với giả sử phản chứng). Suy ra $B_X(x, \rho) \cap V_n \neq \emptyset$ với mọi $x \in X$, $\rho > 0$ và mọi $n \ge 1$.

Ta xây dựng quy nạp dãy hình cầu đóng $B_n = \overline{B}_X(x_n, r_n)$ ($n \ge 1$) thỏa mãn $B_n \subseteq V_n$, $B_{n+1} \subseteq B_n$ và $0 < r_n \le \frac{1}{2^n}$:
- Với $n = 1$: Vì $B_X(0, 1) \cap V_1 \neq \emptyset$, chọn $x_1 \in V_1$. Do $V_1$ mở, tồn tại $r_1 \in \left(0, \frac{1}{2}\right]$ sao cho $B_1 = \overline{B}_X(x_1, r_1) \subseteq V_1$.
- Giả sử đã chọn được $B_k = \overline{B}_X(x_k, r_k) \subseteq V_k$ với $0 < r_k \le \frac{1}{2^k}$. Theo nhận xét trên, $B_X(x_k, r_k) \cap V_{k+1} \neq \emptyset$ và tập này mở trong $X$ (giao của hai tập mở). Chọn $x_{k+1} \in B_X(x_k, r_k) \cap V_{k+1}$. Khi đó tồn tại $r_{k+1} > 0$ đủ nhỏ thỏa mãn $r_{k+1} \le \frac{1}{2^{k+1}}$ và $\overline{B}_X(x_{k+1}, r_{k+1}) \subseteq B_X(x_k, r_k) \cap V_{k+1} \subseteq B_k \cap V_{k+1}$.

Dãy $\{B_n\}_{n=1}^\infty$ là dãy hình cầu đóng lồng nhau trong không gian Banach (đầy đủ) $X$ có bán kính $r_n \le \frac{1}{2^n} \to 0$. Theo Định lý Cantor, tồn tại phần tử $x^* \in \bigcap_{n=1}^\infty B_n$. Khi đó $x^* \in V_n = X \setminus \overline{U_n}$ với mọi $n \ge 1$, suy ra $x^* \notin \bigcup_{n=1}^\infty \overline{U_n} = X$, vô lý.

Vậy tồn tại $n_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(\overline{U_{n_0}}) \neq \emptyset$, tức là tồn tại $x_0 \in X$ và $r > 0$ sao cho:

$$B_X(x_0, r) \subseteq \overline{U_{n_0}}.$$

**Bước 2: Đưa hình cầu về tâm $0$ và thiết lập tính chất co giãn.**

Lấy $z \in B_X(0, r)$ bất kỳ. Khi đó $\|z\|_X < r$, suy ra cả $x_0 + z$ và $x_0$ đều thuộc $B_X(x_0, r) \subseteq \overline{U_{n_0}}$. Theo đặc trưng điểm dính bằng dãy trong không gian định chuẩn, tồn tại hai dãy $\{u_k\}_{k=1}^\infty \subseteq U_{n_0}$ và $\{v_k\}_{k=1}^\infty \subseteq U_{n_0}$ sao cho:

$$\lim_{k \to \infty} u_k = x_0 + z \quad \text{và} \quad \lim_{k \to \infty} v_k = x_0 \quad \text{trong } X.$$

Đặt $z_k = u_k - v_k$. Khi đó $\lim_{k \to \infty} z_k = (x_0 + z) - x_0 = z$ trong $X$. Hơn nữa, vì $T$ là toán tử tuyến tính và $u_k, v_k \in U_{n_0}$, ta có:

$$\|Tz_k\|_Y = \|T(u_k - v_k)\|_Y = \|Tu_k - Tv_k\|_Y \le \|Tu_k\|_Y + \|Tv_k\|_Y < n_0 + n_0 = 2n_0.$$

Điều này chứng tỏ $z_k \in U_{2n_0}$ với mọi $k \ge 1$, suy ra $z \in \overline{U_{2n_0}}$. Vậy:

$$B_X(0, r) \subseteq \overline{U_{2n_0}}.$$

Đặt $\delta = \frac{r}{2n_0} > 0$. Với mỗi số nguyên $m \ge 0$, ký hiệu:

$$W_m = \left\{u \in X \;\middle|\; \|Tu\|_Y < \frac{1}{2^m}\right\}.$$

Với mọi $w \in B_X\left(0, \frac{\delta}{2^m}\right)$, ta có $\|2n_0 \cdot 2^m w\|_X = 2n_0 \cdot 2^m \|w\|_X < 2n_0 \cdot 2^m \cdot \frac{\delta}{2^m} = r$, nên $2n_0 \cdot 2^m w \in B_X(0, r) \subseteq \overline{U_{2n_0}}$. Do đó tồn tại dãy $\{w_k\}_{k=1}^\infty \subseteq U_{2n_0}$ sao cho $w_k \to 2n_0 \cdot 2^m w$ trong $X$. Đặt $\tilde{w}_k = \frac{w_k}{2n_0 \cdot 2^m}$. Khi đó $\tilde{w}_k \to w$ trong $X$, và nhờ tính tuyến tính của $T$:

$$\|T\tilde{w}_k\|_Y = \frac{\|Tw_k\|_Y}{2n_0 \cdot 2^m} < \frac{2n_0}{2n_0 \cdot 2^m} = \frac{1}{2^m},$$

nên $\tilde{w}_k \in W_m$ với mọi $k \ge 1$, suy ra $w \in \overline{W_m}$. Vậy với mọi số nguyên $m \ge 0$:

$$B_X\left(0, \frac{\delta}{2^m}\right) \subseteq \overline{W_m}.$$

**Bước 3: Sử dụng tính đầy đủ của $Y$ và tính đóng của $G(T)$ để chặn $\|Tx\|_Y$ trên $B_X(0, \delta)$.**

Lấy tùy ý $x \in B_X(0, \delta)$. Ta xây dựng quy nạp dãy $\{x_k\}_{k=1}^\infty \subseteq X$ thỏa mãn với mọi $k \ge 1$:

$$\left\|x - \sum_{j=1}^k x_j\right\|_X < \frac{\delta}{2^k} \quad \text{và} \quad \|Tx_k\|_Y < \frac{1}{2^{k-1}}.$$

- Với $k = 1$: Do $x \in B_X(0, \delta) \subseteq \overline{W_0}$, tồn tại $x_1 \in W_0$ sao cho $\|x - x_1\|_X < \frac{\delta}{2}$ và $\|Tx_1\|_Y < 1 = \frac{1}{2^0}$.
- Giả sử đã chọn được $x_1, \dots, x_k \in X$ thỏa mãn hai điều kiện trên. Khi đó $x - \sum_{j=1}^k x_j \in B_X\left(0, \frac{\delta}{2^k}\right) \subseteq \overline{W_k}$, nên tồn tại $x_{k+1} \in W_k$ sao cho:

$$\left\|\left(x - \sum_{j=1}^k x_j\right) - x_{k+1}\right\|_X = \left\|x - \sum_{j=1}^{k+1} x_j\right\|_X < \frac{\delta}{2^{k+1}} \quad \text{và} \quad \|Tx_{k+1}\|_Y < \frac{1}{2^k}.$$

Đặt $s_k = \sum_{j=1}^k x_j$. Từ $\|x - s_k\|_X < \frac{\delta}{2^k} \xrightarrow{k \to \infty} 0$, ta có $s_k \to x$ trong $X$.

Mặt khác, xét chuỗi $\sum_{j=1}^\infty Tx_j$ trong không gian Banach $Y$. Vì

$$\sum_{j=1}^\infty \|Tx_j\|_Y < \sum_{j=1}^\infty \frac{1}{2^{j-1}} = 2 < \infty,$$

nên chuỗi $\sum_{j=1}^\infty Tx_j$ hội tụ tuyệt đối trong không gian Banach $Y$. Suy ra chuỗi này hội tụ đến một phần tử $y \in Y$ thỏa mãn:

$$\|y\|_Y \le \sum_{j=1}^\infty \|Tx_j\|_Y < 2.$$

Nhờ tính tuyến tính của $T$, ta có $Ts_k = T\left(\sum_{j=1}^k x_j\right) = \sum_{j=1}^k Tx_j \xrightarrow{k \to \infty} y$ trong $Y$.

Khi đó, xét dãy $\{(s_k, Ts_k)\}_{k=1}^\infty \subseteq G(T)$, ta có:

$$\|(s_k, Ts_k) - (x, y)\|_{X \times Y} = \|s_k - x\|_X + \|Ts_k - y\|_Y \xrightarrow{k \to \infty} 0,$$

nghĩa là $(s_k, Ts_k) \to (x, y)$ trong $X \times Y$. Vì $G(T)$ là tập đóng trong $X \times Y$, ta suy ra $(x, y) \in G(T)$, tức là $y = Tx$. Do đó:

$$\|Tx\|_Y = \|y\|_Y < 2, \quad \forall x \in B_X(0, \delta).$$

**Bước 4: Kết luận $T$ là toán tử tuyến tính liên tục.**

Với mọi $x \in X$:
- Nếu $x = 0$, do $T$ tuyến tính nên $T(0) = 0$, suy ra $\|T(0)\|_Y = 0 \le \frac{4}{\delta}\|0\|_X$.
- Nếu $x \neq 0$, đặt $u = \frac{\delta}{2\|x\|_X} x$. Ta có $\|u\|_X = \frac{\delta}{2} < \delta$, nên $u \in B_X(0, \delta)$. Áp dụng kết quả Bước 3 và tính tuyến tính của $T$:

$$\frac{\delta}{2\|x\|_X} \|Tx\|_Y = \|Tu\|_Y < 2 \implies \|Tx\|_Y < \frac{4}{\delta}\|x\|_X.$$

Vậy với mọi $x \in X$, ta đều có $\|Tx\|_Y \le \frac{4}{\delta}\|x\|_X$. Tức là $T$ là toán tử tuyến tính bị chặn, nên $T$ liên tục từ $X$ vào $Y$. $\blacksquare$

---

### Câu 2 (3 điểm)

#### 1. Đề bài
Chứng minh rằng mọi không gian Hinbe khả ly đều đẳng cấu với nhau.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert và không gian $\ell^2$ (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.1, trang 7; Bản đồ kiến thức mục 154):** Không gian tiền Hilbert đầy đủ (đối với chuẩn cảm sinh $\|x\| = \sqrt{\langle x, x \rangle}$) trên trường $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn HUST, hoặc $\mathbb{K} = \mathbb{C}$) được gọi là không gian Hilbert. Không gian $\ell^2 = \left\{c = \{c_n\}_{n=1}^\infty \;\middle|\; c_n \in \mathbb{K}, \sum_{n=1}^\infty |c_n|^2 < \infty\right\}$ với tích vô hướng $\langle c, d \rangle_{\ell^2} = \sum_{n=1}^\infty c_n \overline{d_n}$ (bằng $\sum_{n=1}^\infty c_n d_n$ khi $\mathbb{K} = \mathbb{R}$) là một không gian Hilbert.
- **Không gian khả ly (`Tuan_1-5_Khong_gian_metric.pdf`, mục 44; `Tuan_12-15_Khong_gian_Hilbert.pdf`, trang 23):** Không gian $H$ được gọi là khả ly (tách được) nếu tồn tại một tập con đếm được $D \subseteq H$ trù mật trong $H$ ($\overline{D} = H$).
- **Phương pháp trực giao hóa Gram–Schmidt (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 21–23; Bản đồ kiến thức mục 164–165):** Từ một hệ $\{w_k\}$ có mọi tập con hữu hạn đầu $\{w_1, \dots, w_k\}$ độc lập tuyến tính, ta xây dựng được hệ trực chuẩn $\{e_k\}$ cùng lực lượng sao cho $\operatorname{span}\{e_1, \dots, e_k\} = \operatorname{span}\{w_1, \dots, w_k\}$ với mọi $k$.
- **Hệ trực chuẩn đầy đủ, đẳng thức Parseval và Định lý Riesz–Fischer (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 16–19; Bản đồ kiến thức mục 159–162):** Hệ trực chuẩn $\{e_n\}$ ($\langle e_i, e_j \rangle = \delta_{ij}$) là đầy đủ nếu $x \perp e_n$ với mọi $n$ kéo theo $x = 0$ (tương đương với $\overline{\operatorname{span}\{e_n\}} = H$). Khi đó mọi $x \in H$ biểu diễn duy nhất dưới dạng $x = \sum_{n} \langle x, e_n \rangle e_n$, $\|x\|^2 = \sum_n |\langle x, e_n \rangle|^2$, và mọi dãy $\{c_n\} \in \ell^2$ đều tương ứng với duy nhất phần tử $x = \sum_n c_n e_n \in H$ có $\langle x, e_n \rangle = c_n$.
- **Đẳng cấu hai không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Hệ quả & Chú ý trang 24; `Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 11):** Hai không gian Hilbert $H_1, H_2$ (trên cùng trường $\mathbb{K}$) được gọi là đẳng cấu (theo nghĩa không gian Hilbert) nếu tồn tại song ánh tuyến tính $U : H_1 \to H_2$ bảo toàn tích vô hướng: $\langle Ux, Uy \rangle_{H_2} = \langle x, y \rangle_{H_1}$ với mọi $x, y \in H_1$ (do đó $U$ và $U^{-1}$ là các đẳng cự tuyến tính liên tục).

#### 3. Cách tiếp cận & xử lý bài toán
- **Lưu ý chặt chẽ về phát biểu đề bài:**
  - Theo ngữ cảnh chuẩn của giáo trình Giải tích hàm (`Tuan_12-15_Khong_gian_Hilbert.pdf`, trang 24), phát biểu *"mọi không gian Hilbert khả ly đều đẳng cấu với nhau"* được hiểu cho các **không gian Hilbert khả ly vô hạn chiều trên cùng trường vô hướng $\mathbb{K}$** ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$).
  - Nếu hai không gian Hilbert khả ly đều hữu hạn chiều thì chúng đẳng cấu khi và chỉ khi có cùng số chiều ($\dim H_1 = \dim H_2 = N \implies H_1 \cong \mathbb{K}^N \cong H_2$); còn hai không gian khác số chiều (ví dụ $\mathbb{R}^2$ và $\mathbb{R}^3$, hoặc $\mathbb{R}^N$ và $\ell^2$) thì không đẳng cấu. Ta cần nêu rõ cả trường hợp vô hạn chiều (trọng tâm của định lý phân loại) và ghi chú đầy đủ trường hợp hữu hạn chiều để lập luận không hổng giả thiết.
- **Chiến lược chứng minh 2 bước trọn vẹn:**
  1. **Bước 1:** Chứng minh mọi không gian Hilbert khả ly $H$ đều tồn tại một hệ trực chuẩn đầy đủ không quá đếm được (vô hạn đếm được $\{e_n\}_{n=1}^\infty$ nếu $\dim H = \infty$; hữu hạn $N$ phần tử $\{e_1, \dots, e_N\}$ nếu $\dim H = N < \infty$) bằng cách lọc dãy trù mật rồi áp dụng trực giao hóa Gram–Schmidt.
  2. **Bước 2:** Chứng minh mọi không gian Hilbert khả ly vô hạn chiều $H$ trên trường $\mathbb{K}$ đều đẳng cấu với không gian $\ell^2$ thông qua ánh xạ $\Phi(x) = \{\langle x, e_n \rangle\}_{n=1}^\infty$, kiểm tra đầy đủ $4$ tính chất: xác định tốt vào $\ell^2$, tuyến tính, bảo toàn tích vô hướng (suy ra đơn ánh và đẳng cự), và toàn ánh (chứng minh lại trực tiếp Riesz–Fischer bằng dãy Cauchy tổng riêng). Từ đó suy ra mọi cặp không gian Hilbert khả ly vô hạn chiều $H_1, H_2$ trên cùng trường $\mathbb{K}$ đều đẳng cấu với nhau qua $\Pi = \Phi_2^{-1} \circ \Phi_1 : H_1 \to H_2$.
- **Lỗi dễ mất điểm:** Quên kiểm tra tính đầy đủ của hệ trực chuẩn thu được sau Gram–Schmidt; quên chứng minh $\Phi$ là **toàn ánh** (bỏ qua bước xây dựng $x = \sum_{n=1}^\infty c_n e_n$ từ $\{c_n\} \in \ell^2$ bằng tính đầy đủ của $H$); không nêu điều kiện vô hạn chiều và cùng trường vô hướng $\mathbb{K}$.

#### 4. Lời giải chuẩn tự luận

Xét các không gian Hilbert trên cùng một trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn). Theo hệ quả phân loại trong giáo trình (`Tuan_12-15_Khong_gian_Hilbert.pdf`, trang 23–24), phát biểu của bài toán áp dụng cho các **không gian Hilbert khả ly vô hạn chiều** (vì nếu hữu hạn chiều $N$, hai không gian Hilbert khả ly chỉ đẳng cấu khi có cùng số chiều $N$). Dưới đây ta chứng minh mọi không gian Hilbert khả ly vô hạn chiều trên $\mathbb{K}$ đều đẳng cấu với $\ell^2$, và do đó đẳng cấu với nhau (đồng thời chỉ rõ tương ứng cho trường hợp cùng chiều hữu hạn).

**Bước 1: Chứng minh mọi không gian Hilbert khả ly $H$ đều có một hệ trực chuẩn đầy đủ không quá đếm được.**

Giả sử $H \neq \{0\}$ là không gian Hilbert khả ly. Khi đó tồn tại tập con đếm được $D = \{v_1, v_2, \dots\} \subseteq H$ trù mật trong $H$, tức là $\overline{D} = H$.

Ta rút trích từ $D$ một hệ con $\{w_k\}$ có tính chất mọi đoạn đầu $\{w_1, \dots, w_k\}$ đều độc lập tuyến tính và $\operatorname{span}\{w_k\} = \operatorname{span}(D)$ bằng thuật toán lọc tuần tự sau:
- Chọn $w_1$ là phần tử khác $0$ đầu tiên trong dãy $v_1, v_2, \dots$ (tồn tại vì $H \neq \{0\}$ và $D$ trù mật nên $D \neq \{0\}$).
- Duyệt tiếp các phần tử $v_m$ còn lại theo thứ tự chỉ số tăng dần: nếu $v_m$ là tổ hợp tuyến tính của các phần tử đã chọn trước đó thì loại bỏ $v_m$; nếu $v_m$ không là tổ hợp tuyến tính của các phần tử đã chọn trước đó thì bổ sung $v_m$ vào dãy $\{w_k\}$.

Theo cách chọn này:
1. Mỗi phần tử $v_m \in D$ hoặc được giữ lại, hoặc nằm trong bao tuyến tính của các phần tử giữ lại trước nó, nên $D \subseteq \operatorname{span}\{w_k\}$, dẫn đến $\overline{\operatorname{span}\{w_k\}} \supseteq \overline{D} = H$, tức là $\operatorname{span}\{w_k\}$ trù mật trong $H$.
2. Với mọi $k$, vectơ $w_k$ không thuộc $\operatorname{span}\{w_1, \dots, w_{k-1}\}$, nên mọi hệ hữu hạn $\{w_1, \dots, w_k\}$ đều độc lập tuyến tính.

Áp dụng **phương pháp trực giao hóa Gram–Schmidt** cho hệ $\{w_k\}$, ta đặt:

$$u_1 = w_1, \quad e_1 = \frac{u_1}{\|u_1\|},$$

và quy nạp với $k \ge 1$ (khi hệ còn phần tử $w_{k+1}$):

$$u_{k+1} = w_{k+1} - \sum_{i=1}^k \langle w_{k+1}, e_i \rangle e_i, \quad e_{k+1} = \frac{u_{k+1}}{\|u_{k+1}\|}.$$

Ta chứng minh bằng quy nạp theo $k$ rằng: $u_k \neq 0$, hệ $\{e_1, \dots, e_k\}$ là hệ trực chuẩn và $\operatorname{span}\{e_1, \dots, e_k\} = \operatorname{span}\{w_1, \dots, w_k\}$:
- Với $k = 1$: Vì $w_1 \neq 0$ nên $u_1 = w_1 \neq 0$, $\|e_1\| = 1$ và $\operatorname{span}\{e_1\} = \operatorname{span}\{w_1\}$.
- Giả sử mệnh đề đúng đến $k$. Xét bước $k + 1$: vì $\{w_1, \dots, w_k, w_{k+1}\}$ độc lập tuyến tính nên $w_{k+1} \notin \operatorname{span}\{w_1, \dots, w_k\} = \operatorname{span}\{e_1, \dots, e_k\}$. Mà $\sum_{i=1}^k \langle w_{k+1}, e_i \rangle e_i \in \operatorname{span}\{e_1, \dots, e_k\}$, nên $u_{k+1} \neq 0$, do đó $e_{k+1}$ xác định tốt và $\|e_{k+1}\| = 1$. Với mọi $j \in \{1, \dots, k\}$, nhờ giả thiết quy nạp $\langle e_i, e_j \rangle = \delta_{ij}$, ta có:

$$\langle u_{k+1}, e_j \rangle = \langle w_{k+1}, e_j \rangle - \sum_{i=1}^k \langle w_{k+1}, e_i \rangle \langle e_i, e_j \rangle = \langle w_{k+1}, e_j \rangle - \langle w_{k+1}, e_j \rangle = 0,$$

suy ra $\langle e_{k+1}, e_j \rangle = 0$ (và $\langle e_j, e_{k+1} \rangle = \overline{\langle e_{k+1}, e_j \rangle} = 0$). Đồng thời, $e_{k+1}$ là tổ hợp tuyến tính của $w_{k+1}$ và $e_1, \dots, e_k$, còn $w_{k+1} = \|u_{k+1}\|e_{k+1} + \sum_{i=1}^k \langle w_{k+1}, e_i \rangle e_i$, nên $\operatorname{span}\{e_1, \dots, e_{k+1}\} = \operatorname{span}\{w_1, \dots, w_{k+1}\}$.

Như vậy hệ $\{e_k\}$ thu được là một hệ trực chuẩn có $\operatorname{span}\{e_k\} = \operatorname{span}\{w_k\}$ trù mật trong $H$. Hơn nữa, nếu $x \in H$ thỏa mãn $\langle x, e_k \rangle = 0$ với mọi $k$, thì $\langle x, y \rangle = 0$ với mọi $y \in \operatorname{span}\{e_k\}$. Do $\overline{\operatorname{span}\{e_k\}} = H$, tồn tại dãy $\{y_m\} \subseteq \operatorname{span}\{e_k\}$ sao cho $y_m \to x$ trong $H$. Nhờ tính liên tục của tích vô hướng:

$$\|x\|^2 = \langle x, x \rangle = \lim_{m \to \infty} \langle x, y_m \rangle = 0 \implies x = 0.$$

Vậy $\{e_k\}$ là một **hệ trực chuẩn đầy đủ** trong $H$.

Đặc biệt, nếu $H$ **vô hạn chiều** thì dãy $\{e_k\}$ phải vô hạn đếm được $\{e_n\}_{n=1}^\infty$ (vì nếu $\{e_k\}$ chỉ có hữu hạn $N$ phần tử thì $\operatorname{span}\{e_1, \dots, e_N\}$ là không gian con hữu hạn chiều nên đóng trong $H$, kéo theo $H = \overline{\operatorname{span}\{e_1, \dots, e_N\}} = \operatorname{span}\{e_1, \dots, e_N\}$ có số chiều $N$, mâu thuẫn với giả thiết $\dim H = \infty$).

**Bước 2: Chứng minh mọi không gian Hilbert khả ly vô hạn chiều $H$ trên trường $\mathbb{K}$ đều đẳng cấu với $\ell^2$.**

Gọi $\{e_n\}_{n=1}^\infty$ là hệ trực chuẩn đầy đủ đếm được của $H$ vừa xây dựng ở Bước 1. Với mỗi $x \in H$, đặt $x_n = \langle x, e_n \rangle$ ($n \ge 1$).

Trước hết, với mọi $N \ge 1$, đặt $s_N = \sum_{n=1}^N x_n e_n$ và $r_N = x - s_N$. Với mọi $1 \le m \le N$:

$$\langle r_N, e_m \rangle = \langle x, e_m \rangle - \sum_{n=1}^N x_n \langle e_n, e_m \rangle = x_m - x_m = 0,$$

suy ra $r_N \perp s_N$. Theo định lý Pytago trong không gian Hilbert:

$$\|x\|^2 = \|r_N + s_N\|^2 = \|r_N\|^2 + \|s_N\|^2 = \|r_N\|^2 + \sum_{n=1}^N |x_n|^2 \ge \sum_{n=1}^N |x_n|^2.$$

Cho $N \to \infty$, ta thu được bất đẳng thức Bessel $\sum_{n=1}^\infty |x_n|^2 \le \|x\|^2 < \infty$, tức là dãy $\{x_n\}_{n=1}^\infty \in \ell^2$.

Hơn nữa, xét dãy tổng riêng $s_N = \sum_{n=1}^N x_n e_n$: với $M > N$, ta có

$$\|s_M - s_N\|^2 = \left\|\sum_{n=N+1}^M x_n e_n\right\|^2 = \sum_{n=N+1}^M |x_n|^2 \xrightarrow{M, N \to \infty} 0,$$

nên $\{s_N\}$ là dãy Cauchy trong không gian Hilbert đầy đủ $H$, do đó hội tụ đến phần tử $s = \sum_{n=1}^\infty x_n e_n \in H$. Với mọi $m \ge 1$ cố định, nhờ tính liên tục của tích vô hướng:

$$\langle x - s, e_m \rangle = \langle x, e_m \rangle - \lim_{N \to \infty} \left\langle \sum_{n=1}^N x_n e_n, e_m \right\rangle = x_m - x_m = 0.$$

Vì $\{e_n\}_{n=1}^\infty$ là hệ trực chuẩn đầy đủ nên $x - s = 0$, tức là:

$$x = \sum_{n=1}^\infty x_n e_n \quad \text{trong } H.$$

Bây giờ, xét ánh xạ $\Phi : H \to \ell^2$ xác định bởi:

$$\Phi(x) = \{\langle x, e_n \rangle\}_{n=1}^\infty = (x_1, x_2, \dots).$$

Ta kiểm tra $\Phi$ là một đẳng cấu không gian Hilbert từ $H$ lên $\ell^2$:

1. **Tính tuyến tính:** Với mọi $\alpha, \beta \in \mathbb{K}$ và $x, y \in H$, vì tích vô hướng tuyến tính theo biến thứ nhất:

   $$\langle \alpha x + \beta y, e_n \rangle = \alpha \langle x, e_n \rangle + \beta \langle y, e_n \rangle, \quad \forall n \ge 1,$$

   suy ra $\Phi(\alpha x + \beta y) = \alpha \Phi(x) + \beta \Phi(y)$.

2. **Bảo toàn tích vô hướng và chuẩn (nên đơn ánh và liên tục):** Với mọi $x, y \in H$, đặt $x_n = \langle x, e_n \rangle$ và $y_n = \langle y, e_n \rangle$. Ta có $x = \lim_{N \to \infty} \sum_{n=1}^N x_n e_n$ và $y = \lim_{M \to \infty} \sum_{m=1}^M y_m e_m$. Nhờ tính liên tục của tích vô hướng trên $H$:

   $$\langle x, y \rangle_H = \lim_{N \to \infty} \left\langle \sum_{n=1}^N x_n e_n, \sum_{m=1}^N y_m e_m \right\rangle_H = \lim_{N \to \infty} \sum_{n=1}^N x_n \overline{y_n} = \sum_{n=1}^\infty x_n \overline{y_n} = \langle \Phi(x), \Phi(y) \rangle_{\ell^2}$$

   (khi $\mathbb{K} = \mathbb{R}$, $\overline{y_n} = y_n$). Đặc biệt, cho $y = x$, ta thu được đẳng thức Parseval $\|\Phi(x)\|_{\ell^2} = \|x\|_H$ với mọi $x \in H$. Do đó $\Phi$ là ánh xạ tuyến tính liên tục ($\|\Phi\| = 1$) và đơn ánh (vì $\Phi(x) = 0 \implies \|x\|_H = \|\Phi(x)\|_{\ell^2} = 0 \implies x = 0$).

3. **Tính toàn ánh (Định lý Riesz–Fischer):** Lấy một phần tử bất kỳ $c = \{c_n\}_{n=1}^\infty \in \ell^2$, tức là $\sum_{n=1}^\infty |c_n|^2 < \infty$. Xét dãy tổng riêng $S_N = \sum_{n=1}^N c_n e_n \in H$. Với mọi $M > N$:

   $$\|S_M - S_N\|^2 = \sum_{n=N+1}^M |c_n|^2 \xrightarrow{M, N \to \infty} 0.$$

   Vậy $\{S_N\}$ là dãy Cauchy trong không gian Hilbert (đầy đủ) $H$, nên tồn tại $x = \lim_{N \to \infty} S_N \in H$. Với mọi $k \ge 1$ cố định, nhờ tính liên tục của tích vô hướng:

   $$\langle x, e_k \rangle = \lim_{N \to \infty} \langle S_N, e_k \rangle = \lim_{N \to \infty} \sum_{n=1}^N c_n \langle e_n, e_k \rangle = c_k.$$

   Do đó $\Phi(x) = c$, chứng tỏ $\Phi$ là toàn ánh.

4. **Ánh xạ ngược liên tục:** Vì $\Phi$ là song ánh tuyến tính thỏa mãn $\|\Phi(x)\|_{\ell^2} = \|x\|_H$ với mọi $x \in H$, nên ánh xạ ngược $\Phi^{-1} : \ell^2 \to H$ cũng là ánh xạ tuyến tính bảo toàn chuẩn: $\|\Phi^{-1}(c)\|_H = \|c\|_{\ell^2}$ với mọi $c \in \ell^2$, do đó $\Phi^{-1}$ liên tục (và bảo toàn tích vô hướng). Vậy $\Phi$ là một đẳng cấu giữa $H$ và $\ell^2$.

**Bước 3: Kết luận cho hai không gian Hilbert khả ly bất kỳ.**

Cho $H_1$ và $H_2$ là hai không gian Hilbert khả ly vô hạn chiều bất kỳ trên cùng trường vô hướng $\mathbb{K}$. Theo Bước 2, tồn tại các đẳng cấu $\Phi_1 : H_1 \to \ell^2$ và $\Phi_2 : H_2 \to \ell^2$. Khi đó ánh xạ hợp thành:

$$\Pi = \Phi_2^{-1} \circ \Phi_1 : H_1 \to H_2$$

là một song ánh tuyến tính, liên tục hai chiều và bảo toàn tích vô hướng ($\langle \Pi x, \Pi y \rangle_{H_2} = \langle \Phi_1 x, \Phi_1 y \rangle_{\ell^2} = \langle x, y \rangle_{H_1}$ với mọi $x, y \in H_1$). Vậy $H_1$ và $H_2$ đẳng cấu với nhau.

*(Ghi chú cho trường hợp hữu hạn chiều: Nếu $H_1, H_2$ là hai không gian Hilbert hữu hạn chiều trên $\mathbb{K}$ có cùng số chiều $N \ge 1$, thì bằng đúng phép xây dựng $\Phi(x) = (\langle x, e_1 \rangle, \dots, \langle x, e_N \rangle)$ như trên với hệ trực chuẩn đầy đủ $N$ phần tử, cả $H_1$ và $H_2$ đều đẳng cấu với $\mathbb{K}^N$ nên đẳng cấu với nhau.)* $\blacksquare$

---

### Câu 3 (2 điểm)

#### 1. Đề bài
Cho hàm số $\varphi : [0, 1] \to \mathbb{R}$ liên tục và ánh xạ $A : C[0, 1] \to C[0, 1]$ xác định bởi

$$(Ax)(t) = \varphi(t)x(t), \quad t \in [0, 1].$$

Tính $\|A\|$.

#### 2. Kiến thức sử dụng
- **Không gian Banach $C[0, 1]$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, Ví dụ 1, Ví dụ 3 & Ví dụ 9, trang 9, 13, 27; Bản đồ kiến thức mục 105, 121):** Theo quy ước chuẩn của giáo trình HUST, không gian $C[0, 1]$ các hàm số liên tục trên $[0, 1]$ được trang bị chuẩn sup: $\|x\| = \max_{t \in [0, 1]} |x(t)|$ (tồn tại cực đại vì $|x|$ liên tục trên đoạn đóng bị chặn $[0, 1]$).
- **Toán tử tuyến tính liên tục và chuẩn toán tử (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, Định nghĩa 7 & Định lý 3, trang 20, 25; Bản đồ kiến thức mục 114, 117–119):**
  - Ánh xạ $A : X \to X$ là tuyến tính nếu $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$ với mọi $x, y \in X$ và $\alpha, \beta \in \mathbb{R}$.
  - Nếu $\|Ax\| \le K\|x\|$ với mọi $x \in X$ thì $A$ bị chặn (do đó liên tục) và $\|A\| \le K$.
  - Chuẩn của toán tử $A$ được tính bởi:

    $$\|A\| = \sup_{x \neq 0} \frac{\|Ax\|}{\|x\|} = \sup_{\|x\| = 1} \|Ax\|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Toán tử nhân $Ax(t) = \varphi(t)x(t)$ trên $C[0, 1]$ (trùng với Ví dụ 9, trang 27 trong giáo trình `Tuan_9-11.Kgian_dinh_chuan.pdf`).
- **Quy trình 3 bước chặt chẽ khi tính chuẩn toán tử:**
  1. Kiểm tra ánh xạ xác định tốt ($Ax \in C[0, 1]$) và chứng minh $A$ là toán tử tuyến tính.
  2. Đánh giá chặn trên: $\|Ax\| \le \|\varphi\| \cdot \|x\|$ với mọi $x \in C[0, 1]$, suy ra $A$ liên tục và $\|A\| \le \|\varphi\|$.
  3. Chỉ ra một phần tử cụ thể $x_0 \in C[0, 1] \setminus \{0\}$ đạt dấu bằng (hàm hằng $x_0(t) \equiv 1$ trên $[0, 1]$) để chứng minh $\|A\| \ge \frac{\|Ax_0\|}{\|x_0\|} = \|\varphi\|$, từ đó kết luận $\|A\| = \|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)|$.
- **Lỗi dễ mất điểm:** Chỉ đánh giá $\|A\| \le \|\varphi\|$ rồi kết luận vội $\|A\| = \|\varphi\|$ mà không chỉ ra hàm thử $x_0 \neq 0$ để chứng minh bất đẳng thức ngược chiều $\|A\| \ge \|\varphi\|$; hoặc quên chứng minh $A$ tuyến tính và $Ax \in C[0, 1]$.

#### 4. Lời giải chuẩn tự luận

Xét không gian $C[0, 1]$ với chuẩn sup $\|x\| = \max_{t \in [0, 1]} |x(t)|$. (Vì $\varphi \in C[0, 1]$, đại lượng $\|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)|$ là một số thực không âm hữu hạn theo định lý Weierstrass.)

**Bước 1: Kiểm tra tính xác định tốt và tính tuyến tính của $A$.**

- Với mỗi $x \in C[0, 1]$, hàm số $Ax$ xác định bởi $(Ax)(t) = \varphi(t)x(t)$ là tích của hai hàm số liên tục trên $[0, 1]$, nên $Ax \in C[0, 1]$.
- Với mọi $x, y \in C[0, 1]$, mọi $\alpha, \beta \in \mathbb{R}$ và mọi $t \in [0, 1]$, ta có:

$$\bigl(A(\alpha x + \beta y)\bigr)(t) = \varphi(t)\bigl(\alpha x(t) + \beta y(t)\bigr) = \alpha \varphi(t)x(t) + \beta \varphi(t)y(t) = \alpha (Ax)(t) + \beta (Ay)(t) = (\alpha Ax + \beta Ay)(t).$$

Do đó $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$. Vậy $A$ là một toán tử tuyến tính trên $C[0, 1]$.

**Bước 2: Đánh giá chặn trên $\|A\| \le \|\varphi\|$.**

Với mọi $x \in C[0, 1]$ và mọi $t \in [0, 1]$, ta có:

$$|(Ax)(t)| = |\varphi(t)x(t)| = |\varphi(t)| \cdot |x(t)| \le \left(\max_{s \in [0, 1]} |\varphi(s)|\right) \cdot \left(\max_{s \in [0, 1]} |x(s)|\right) = \|\varphi\| \cdot \|x\|.$$

Lấy giá trị lớn nhất theo $t \in [0, 1]$ ở vế trái, ta được:

$$\|Ax\| = \max_{t \in [0, 1]} |(Ax)(t)| \le \|\varphi\| \cdot \|x\|, \quad \forall x \in C[0, 1].$$

Suy ra $A$ là toán tử tuyến tính bị chặn (nên liên tục) trên $C[0, 1]$ và:

$$\|A\| \le \|\varphi\|.$$

**Bước 3: Đánh giá chặn dưới $\|A\| \ge \|\varphi\|$ và kết luận.**

Xét hàm hằng $x_0 : [0, 1] \to \mathbb{R}$ xác định bởi $x_0(t) = 1$ với mọi $t \in [0, 1]$. Hiển nhiên $x_0 \in C[0, 1]$, $x_0 \neq 0$ và $\|x_0\| = \max_{t \in [0, 1]} |1| = 1$.

Khi đó $(Ax_0)(t) = \varphi(t) \cdot 1 = \varphi(t)$ với mọi $t \in [0, 1]$, tức là $Ax_0 = \varphi$, suy ra $\|Ax_0\| = \|\varphi\|$.

Theo công thức tính chuẩn toán tử:

$$\|A\| = \sup_{x \neq 0} \frac{\|Ax\|}{\|x\|} \ge \frac{\|Ax_0\|}{\|x_0\|} = \frac{\|\varphi\|}{1} = \|\varphi\|.$$

Kết hợp hai bất đẳng thức $\|A\| \le \|\varphi\|$ và $\|A\| \ge \|\varphi\|$, ta kết luận:

$$\|A\| = \|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)|. \quad \blacksquare$$

---

### Câu 4 (2 điểm)

#### 1. Đề bài
Giả sử $H$ và $H_1$ là hai không gian tiền Hinbe và $U : H \to H_1$ là một toàn ánh từ $H$ lên $H_1$ bảo toàn tích vô hướng, tức là:

$$\langle Ux, Uy \rangle = \langle x, y \rangle, \quad \text{với mọi } x, y \in H.$$

Chứng minh rằng $U$ là một toán tử tuyến tính.

#### 2. Kiến thức sử dụng
- **Không gian tiền Hilbert và các tiên đề tích vô hướng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.1, trang 5; Bản đồ kiến thức mục 152):**
  - Theo giáo trình chuẩn HUST, không gian tiền Hilbert là không gian vectơ thực (trường $\mathbb{K} = \mathbb{R}$) trang bị tích vô hướng $\langle \cdot, \cdot \rangle$ thỏa mãn: tính đối xứng $\langle u, v \rangle = \langle v, u \rangle$, tính song tuyến tính $\langle \alpha u_1 + \beta u_2, v \rangle = \alpha \langle u_1, v \rangle + \beta \langle u_2, v \rangle$, và tính xác định dương $\langle u, u \rangle \ge 0$ với $\langle u, u \rangle = 0 \iff u = 0$.
  - Nếu xét trên trường số phức ($\mathbb{K} = \mathbb{C}$), tích vô hướng thỏa mãn tính đối xứng liên hợp $\langle u, v \rangle = \overline{\langle v, u \rangle}$, tuyến tính theo biến thứ nhất ($\langle \alpha u_1 + \beta u_2, v \rangle = \alpha \langle u_1, v \rangle + \beta \langle u_2, v \rangle$), phản tuyến tính theo biến thứ hai ($\langle u, \alpha v_1 + \beta v_2 \rangle = \overline{\alpha}\langle u, v_1 \rangle + \overline{\beta}\langle u, v_2 \rangle$), và xác định dương.
- **Định nghĩa toán tử tuyến tính (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, trang 20):** Ánh xạ $U : H \to H_1$ giữa hai không gian vectơ trên cùng trường $\mathbb{K}$ là toán tử tuyến tính nếu $U(\alpha x + \beta y) = \alpha Ux + \beta Uy$ với mọi $x, y \in H$ và mọi $\alpha, \beta \in \mathbb{K}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định trường vô hướng:** Cần giả thiết ngầm định rằng $H$ và $H_1$ là hai không gian tiền Hilbert trên **cùng trường vô hướng $\mathbb{K}$** ($\mathbb{K} = \mathbb{R}$ theo giáo trình HUST, hoặc $\mathbb{K} = \mathbb{C}$).
- **Ý tưởng cốt lõi:** Để chứng minh $U(\alpha x + \beta y) = \alpha Ux + \beta Uy$, đặt $w = U(\alpha x + \beta y) - \alpha Ux - \beta Uy \in H_1$ và chứng minh $w = 0$ bằng tính xác định dương của tích vô hướng trên $H_1$ ($\langle w, w \rangle = 0 \implies w = 0$).
- **Hai cách trình bày (cùng cho kết quả chặt chẽ):**
  - *Cách 1 (dùng giả thiết toàn ánh):* Lấy phần tử tùy ý $v_1 \in H_1$. Vì $U$ là toàn ánh nên tồn tại $v \in H$ sao cho $Uv = v_1$. Tính $\langle w, v_1 \rangle = \langle w, Uv \rangle$ bằng cách khai triển theo biến thứ nhất rồi dùng $\langle Uu, Uv \rangle = \langle u, v \rangle$, suy ra $\langle w, v_1 \rangle = 0$ với mọi $v_1 \in H_1$. Chọn $v_1 = w$ để được $\langle w, w \rangle = 0 \implies w = 0$.
  - *Cách 2 (khai triển trực tiếp $\langle w, w \rangle$):* Khai triển trực tiếp $\|w\|^2 = \langle w, w \rangle$ và áp dụng $\langle Ua, Ub \rangle = \langle a, b \rangle$ cho từng số hạng, rút gọn về $\langle (\alpha x + \beta y) - \alpha x - \beta y, (\alpha x + \beta y) - \alpha x - \beta y \rangle = 0$. (Cách này thậm chí cho thấy kết luận vẫn đúng ngay cả khi không dùng tính toàn ánh của $U$.)
- Trong lời giải bên dưới, ta trình bày theo **Cách 1** (khai thác tự nhiên giả thiết toàn ánh của đề bài, rất ngắn gọn vì chỉ cần tính tuyến tính theo biến thứ nhất — đúng y hệt nhau cho cả $\mathbb{R}$ và $\mathbb{C}$!) và đồng thời bổ sung phép kiểm chứng trực tiếp bằng **Cách 2** cho cả $\mathbb{K} = \mathbb{R}$ và $\mathbb{K} = \mathbb{C}$ để đảm bảo toàn diện.

#### 4. Lời giải chuẩn tự luận

Xét $H$ và $H_1$ là hai không gian tiền Hilbert trên cùng trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo quy ước giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$ với quy ước tích vô hướng tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai).

Lấy tùy ý $x, y \in H$ và $\alpha, \beta \in \mathbb{K}$. Đặt:

$$w = U(\alpha x + \beta y) - \alpha Ux - \beta Uy \in H_1.$$

Ta cần chứng minh $w = 0$.

**Cách 1 (Sử dụng giả thiết $U$ là toàn ánh):**

Lấy một phần tử bất kỳ $z \in H_1$. Vì $U : H \to H_1$ là toàn ánh nên tồn tại phần tử $v \in H$ sao cho $Uv = z$. Sử dụng tính tuyến tính theo biến thứ nhất của tích vô hướng trên $H_1$, giả thiết bảo toàn tích vô hướng $\langle Uu, Uv \rangle = \langle u, v \rangle$ và tính tuyến tính theo biến thứ nhất của tích vô hướng trên $H$, ta có:

$$\begin{aligned}
\langle w, z \rangle &= \langle U(\alpha x + \beta y) - \alpha Ux - \beta Uy, \; Uv \rangle \\
&= \langle U(\alpha x + \beta y), Uv \rangle - \alpha \langle Ux, Uv \rangle - \beta \langle Uy, Uv \rangle \\
&= \langle \alpha x + \beta y, v \rangle - \alpha \langle x, v \rangle - \beta \langle y, v \rangle \\
&= \bigl(\alpha \langle x, v \rangle + \beta \langle y, v \rangle\bigr) - \alpha \langle x, v \rangle - \beta \langle y, v \rangle \\
&= 0.
\end{aligned}$$

(Biến đổi này đúng đồng nhất cho cả trường $\mathbb{K} = \mathbb{R}$ lẫn trường $\mathbb{K} = \mathbb{C}$ vì chỉ sử dụng tính tuyến tính ở biến thứ nhất của tích vô hướng.)

Vì $\langle w, z \rangle = 0$ đúng với mọi $z \in H_1$, chọn riêng $z = w \in H_1$, ta thu được:

$$\langle w, w \rangle = 0.$$

Theo tính xác định dương của tích vô hướng trên không gian tiền Hilbert $H_1$, suy ra $w = 0$, tức là:

$$U(\alpha x + \beta y) = \alpha Ux + \beta Uy, \quad \forall x, y \in H, \; \forall \alpha, \beta \in \mathbb{K}.$$

**Cách 2 (Khai triển trực tiếp $\|w\|^2 = \langle w, w \rangle$, không phụ thuộc giả thiết toàn ánh):**

Ta có thể tính trực tiếp bình phương chuẩn của $w$ trong $H_1$:
- Trong trường hợp $\mathbb{K} = \mathbb{R}$ (tích vô hướng song tuyến tính, đối xứng):

$$\begin{aligned}
\|w\|^2 &= \langle U(\alpha x + \beta y) - (\alpha Ux + \beta Uy), \; U(\alpha x + \beta y) - (\alpha Ux + \beta Uy) \rangle \\
&= \langle U(\alpha x + \beta y), U(\alpha x + \beta y) \rangle - 2\alpha \langle U(\alpha x + \beta y), Ux \rangle - 2\beta \langle U(\alpha x + \beta y), Uy \rangle \\
&\quad + \alpha^2 \langle Ux, Ux \rangle + 2\alpha\beta \langle Ux, Uy \rangle + \beta^2 \langle Uy, Uy \rangle \\
&= \langle \alpha x + \beta y, \alpha x + \beta y \rangle - 2\alpha \langle \alpha x + \beta y, x \rangle - 2\beta \langle \alpha x + \beta y, y \rangle \\
&\quad + \alpha^2 \langle x, x \rangle + 2\alpha\beta \langle x, y \rangle + \beta^2 \langle y, y \rangle \\
&= \langle (\alpha x + \beta y) - (\alpha x + \beta y), \; (\alpha x + \beta y) - (\alpha x + \beta y) \rangle = \langle 0, 0 \rangle = 0.
\end{aligned}$$

- Trong trường hợp $\mathbb{K} = \mathbb{C}$ (tích vô hướng tuyến tính theo biến thứ nhất, phản tuyến tính theo biến thứ hai):

$$\begin{aligned}
\|w\|^2 &= \langle U(\alpha x + \beta y), U(\alpha x + \beta y) \rangle - \overline{\alpha}\langle U(\alpha x + \beta y), Ux \rangle - \overline{\beta}\langle U(\alpha x + \beta y), Uy \rangle \\
&\quad - \alpha\langle Ux, U(\alpha x + \beta y) \rangle + |\alpha|^2 \langle Ux, Ux \rangle + \alpha\overline{\beta}\langle Ux, Uy \rangle \\
&\quad - \beta\langle Uy, U(\alpha x + \beta y) \rangle + \overline{\alpha}\beta\langle Uy, Ux \rangle + |\beta|^2 \langle Uy, Uy \rangle \\
&= \langle \alpha x + \beta y, \alpha x + \beta y \rangle - \overline{\alpha}\langle \alpha x + \beta y, x \rangle - \overline{\beta}\langle \alpha x + \beta y, y \rangle \\
&\quad - \alpha\langle x, \alpha x + \beta y \rangle + |\alpha|^2 \langle x, x \rangle + \alpha\overline{\beta}\langle x, y \rangle \\
&\quad - \beta\langle y, \alpha x + \beta y \rangle + \overline{\alpha}\beta\langle y, x \rangle + |\beta|^2 \langle y, y \rangle \\
&= \langle (\alpha x + \beta y) - (\alpha x + \beta y), \; (\alpha x + \beta y) - (\alpha x + \beta y) \rangle = \langle 0, 0 \rangle = 0.
\end{aligned}$$

Do $\|w\|^2 = 0$, ta lại suy ra $w = 0$, hay $U(\alpha x + \beta y) = \alpha Ux + \beta Uy$.

**Kết luận:** $U : H \to H_1$ là một toán tử tuyến tính. $\blacksquare$
