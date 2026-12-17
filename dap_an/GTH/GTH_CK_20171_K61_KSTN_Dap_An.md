# Đáp Án Chi Tiết — Kỳ 20171 (K61 KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20171_K61_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

### Câu 1

#### 1. Đề bài
1. Chứng minh rằng tập compact trong không gian metric là tập đủ và bị chặn. Điều ngược lại có đúng không? Tại sao?
2. Cho $X$ là không gian tuyến tính định chuẩn và $Y$ là không gian con của $X$. Chứng minh rằng nếu $Y$ là tập mở thì $Y = X$.

#### 2. Kiến thức sử dụng
- **Định nghĩa tập compact (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 50 — Mục 38):** Tập con $A$ của không gian metric $(X, d)$ được gọi là *compact* nếu từ mọi dãy $\{x_n\}$ trong $A$ đều trích ra được một dãy con $\{x_{n_k}\}$ hội tụ đến một phần tử $x \in A$.
- **Không gian metric đầy / tập đủ (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 35, 41 — Mục 27, 33):** Tập con $A \subset X$ được gọi là *tập đủ* (không gian metric con $(A, d)$ là không gian đầy đủ) nếu mọi dãy Cauchy trong $A$ đều hội tụ đến một phần tử thuộc $A$. Một dãy Cauchy có dãy con hội tụ thì toàn bộ dãy hội tụ đến cùng giới hạn đó.
- **Tập bị chặn (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 52 — Mục 40):** Tập con $A \subset X$ được gọi là *bị chặn* nếu tồn tại $x_0 \in X$ và $R > 0$ sao cho $A \subset B(x_0, R) = \{x \in X \mid d(x_0, x) < R\}$.
- **Tính liên tục của khoảng cách (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 10 — Mục 6):** Nếu $x_n \to x$ trong $(X, d)$ thì với mọi điểm $a \in X$ cố định, $d(a, x_n) \to d(a, x)$.
- **Không gian tuyến tính định chuẩn và tập mở (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 14; `Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 7–8 — Mục 9, 103, 104):** Không gian tuyến tính định chuẩn $(X, \|\cdot\|)$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ là không gian metric với metric sinh bởi chuẩn $d(x, y) = \|x - y\|$. Tập $Y \subset X$ là tập mở nếu với mọi $y \in Y$, tồn tại $r > 0$ sao cho hình cầu mở $B(y, r) = \{z \in X \mid \|z - y\| < r\} \subset Y$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1 (chiều thuận):**
  - Để chứng minh tập compact $A$ là *tập đủ*: lấy một dãy Cauchy $\{x_n\} \subset A$ bất kỳ, trích ra dãy con hội tụ $\{x_{n_k}\} \to x \in A$ nhờ tính compact, rồi dùng bất đẳng thức tam giác để chứng tỏ toàn dãy $x_n \to x \in A$. (Lưu ý xét riêng trường hợp $A = \emptyset$.)
  - Để chứng minh $A$ *bị chặn*: dùng lập luận phản chứng trực tiếp khi $A \neq \emptyset$. Chọn cố định $a \in A$; nếu $A$ không bị chặn thì với mỗi $n \in \mathbb{N}^*$, tồn tại $x_n \in A$ sao cho $d(a, x_n) \ge n$. Dùng tính compact trích ra dãy con hội tụ sẽ dẫn tới mâu thuẫn vì dãy khoảng cách bị chặn trong $\mathbb{R}$.
- **Với ý 1 (chiều đảo):** Chiều ngược lại **sai** trong không gian metric tổng quát (chỉ đúng trong $\mathbb{R}^n$ với metric thông thường). Cần nêu một phản ví dụ cụ thể và kiểm tra đầy đủ cả $3$ tính chất: (i) tập đủ, (ii) bị chặn, (iii) không compact. Ví dụ gọn và chặt chẽ nhất là không gian metric rời rạc vô hạn $(\mathbb{N}, d_{\text{rời rạc}})$, đồng thời có thể đối chiếu thêm hình cầu đóng đơn vị trong $\ell^2$.
- **Với ý 2:** Vì $Y$ là không gian con của $X$ nên $0 \in Y$. Từ giả thiết $Y$ mở suy ra tồn tại $r > 0$ sao cho $B(0, r) \subset Y$. Với mọi $x \in X \setminus \{0\}$, co $x$ bởi nhân tử thực dương $\frac{r}{2\|x\|}$ để đưa vào $B(0, r) \subset Y$, sau đó nhân ngược lại với $\frac{2\|x\|}{r}$ nhờ tính đóng đối với phép nhân vô hướng của không gian con $Y$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh tập compact là tập đủ và bị chặn; xét điều ngược lại:**

Cho $(X, d)$ là không gian metric và $A \subset X$ là tập compact.

- **Chứng minh $A$ là tập đủ (đầy đủ):**
  - Nếu $A = \emptyset$: Không tồn tại dãy điểm nào trong $\emptyset$, nên mệnh đề "mọi dãy Cauchy trong $A$ đều hội tụ đến một điểm thuộc $A$" đúng một cách rỗng.
  - Nếu $A \neq \emptyset$: Lấy một dãy Cauchy bất kỳ $\{x_n\}_{n=1}^{\infty} \subset A$. Theo định nghĩa dãy Cauchy, với mọi $\varepsilon > 0$, tồn tại $N_1 \in \mathbb{N}^*$ sao cho:

    $$d(x_m, x_n) < \frac{\varepsilon}{2}, \quad \forall m, n \ge N_1.$$

    Vì $A$ là tập compact, từ dãy $\{x_n\}$ trích ra được một dãy con $\{x_{n_k}\}_{k=1}^{\infty}$ (với $1 \le n_1 < n_2 < \cdots$) hội tụ đến một phần tử $x \in A$, tức là $\lim_{k \to \infty} d(x_{n_k}, x) = 0$. Do đó tồn tại $K \in \mathbb{N}^*$ sao cho:

    $$d(x_{n_k}, x) < \frac{\varepsilon}{2}, \quad \forall k \ge K.$$

    Vì $n_k \to +\infty$ khi $k \to \infty$, ta có thể chọn một chỉ số $k_0 \ge K$ đủ lớn sao cho $n_{k_0} \ge N_1$. Khi đó, với mọi $n \ge N_1$, áp dụng bất đẳng thức tam giác, ta thu được:

    $$d(x_n, x) \le d(x_n, x_{n_{k_0}}) + d(x_{n_{k_0}}, x) < \frac{\varepsilon}{2} + \frac{\varepsilon}{2} = \varepsilon.$$

    Điều này chứng tỏ $\lim_{n \to \infty} x_n = x \in A$. Như vậy mọi dãy Cauchy trong $A$ đều hội tụ đến một điểm thuộc $A$, nên $A$ là tập đủ. *(Hơn nữa, $A$ cũng là tập đóng trong $X$.)*

- **Chứng minh $A$ là tập bị chặn:**
  - Nếu $A = \emptyset$: Chọn bất kỳ $x_0 \in X$ và $R = 1 > 0$, ta có $A = \emptyset \subset B(x_0, 1)$, nên $A$ bị chặn.
  - Nếu $A \neq \emptyset$: Giả sử phản chứng rằng $A$ không bị chặn. Chọn cố định một điểm $a \in A$. Vì $A$ không bị chặn, với mỗi $n \in \mathbb{N}^*$, hình cầu mở $B(a, n)$ không chứa trọn $A$, nên tồn tại $x_n \in A \setminus B(a, n)$, nghĩa là:

    $$d(a, x_n) \ge n, \quad \forall n \in \mathbb{N}^*.$$

    Vì $A$ là tập compact, từ dãy $\{x_n\}_{n=1}^{\infty} \subset A$ trích ra được một dãy con $\{x_{n_k}\}_{k=1}^{\infty}$ hội tụ đến một điểm $x \in A$. Theo bất đẳng thức tam giác ngược, với mọi $k \in \mathbb{N}^*$:

    $$|d(a, x_{n_k}) - d(a, x)| \le d(x_{n_k}, x) \xrightarrow{k \to \infty} 0.$$

    Suy ra $\lim_{k \to \infty} d(a, x_{n_k}) = d(a, x) < +\infty$. Do đó dãy số thực $\{d(a, x_{n_k})\}_{k=1}^{\infty}$ bị chặn trên. Mặt khác, $d(a, x_{n_k}) \ge n_k \to +\infty$ khi $k \to \infty$, mâu thuẫn. Vậy $A$ là tập bị chặn.

- **Xét điều ngược lại:**
  - Điều ngược lại **không đúng** trong không gian metric tổng quát (tức là một tập đủ và bị chặn chưa chắc là tập compact).
  - **Phản ví dụ:** Xét tập số tự nhiên $X = \mathbb{N} = \{1, 2, 3, \dots\}$ trang bị metric rời rạc:

    $$d(x, y) = \begin{cases} 0 & \text{nếu } x = y, \\ 1 & \text{nếu } x \neq y. \end{cases}$$

    Xét chính tập $A = X = \mathbb{N}$:
    1. *$A$ là tập đủ:* Lấy $\{x_n\}_{n=1}^{\infty} \subset A$ là một dãy Cauchy bất kỳ. Ứng với $\varepsilon = \frac{1}{2}$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho $d(x_m, x_n) < \frac{1}{2}$ với mọi $m, n \ge N_0$. Vì metric $d$ chỉ nhận các giá trị $0$ và $1$, suy ra $d(x_m, x_n) = 0$, tức là $x_m = x_n = x_{N_0}$ với mọi $m, n \ge N_0$. Do đó $\lim_{n \to \infty} x_n = x_{N_0} \in A$. Vậy $A$ là tập đủ.
    2. *$A$ là tập bị chặn:* Với mọi $x \in A$, ta có $d(1, x) \le 1 < 2$, suy ra $A \subset B(1, 2)$. Vậy $A$ bị chặn.
    3. *$A$ không phải tập compact:* Xét dãy $x_n = n \in A$ ($n \ge 1$). Với mọi dãy con $\{x_{n_k}\}_{k=1}^{\infty}$ của $\{x_n\}$, khi $k \neq l$ thì $n_k \neq n_l$, nên $d(x_{n_k}, x_{n_l}) = 1$. Vì vậy không có dãy con nào của $\{x_n\}$ là dãy Cauchy, do đó không có dãy con nào hội tụ. Suy ra $A$ không compact.

  *(Ghi chú bổ sung trong không gian định chuẩn vô hạn chiều: Trong không gian Hilbert $\ell^2$, hình cầu đóng đơn vị $\overline{B}(0, 1) = \{x \in \ell^2 \mid \|x\|_2 \le 1\}$ là tập đóng trong không gian đầy đủ $\ell^2$ nên là tập đủ, đồng thời bị chặn, nhưng dãy cơ sở trực chuẩn $\{e_n\}_{n=1}^\infty \subset \overline{B}(0, 1)$ có $\|e_m - e_n\|_2 = \sqrt{2}$ với mọi $m \neq n$ nên không có dãy con hội tụ; do đó $\overline{B}(0, 1)$ không compact.)*

**2. Chứng minh không gian con mở $Y$ của không gian định chuẩn $X$ thỏa mãn $Y = X$:**

- Giả sử $X$ là không gian tuyến tính định chuẩn trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$.
- Vì $Y$ là không gian tuyến tính con của $X$, phần tử không $0$ của $X$ thuộc $Y$ ($0 \in Y$).
- Vì $Y$ là tập mở trong $X$ và $0 \in Y$, tồn tại bán kính $r > 0$ sao cho hình cầu mở tâm $0$ bán kính $r$ nằm trọn trong $Y$:

  $$B(0, r) = \{z \in X \mid \|z\| < r\} \subset Y.$$

- Hiển nhiên $Y \subset X$. Ta chứng minh $X \subset Y$: lấy $x \in X$ tùy ý.
  - Nếu $x = 0$ thì $x \in Y$.
  - Nếu $x \neq 0$ thì $\|x\| > 0$. Đặt $\lambda = \frac{r}{2\|x\|} > 0$ (với $\lambda \in \mathbb{R} \subset \mathbb{K}$) và xét phần tử $z = \lambda x \in X$. Khi đó:

    $$\|z\| = \|\lambda x\| = |\lambda| \cdot \|x\| = \frac{r}{2\|x\|} \cdot \|x\| = \frac{r}{2} < r,$$

    suy ra $z \in B(0, r) \subset Y$.
  - Vì $Y$ là không gian tuyến tính con của $X$, $Y$ đóng đối với phép nhân vô hướng. Nhân $z \in Y$ với vô hướng $\lambda^{-1} = \frac{2\|x\|}{r} \in \mathbb{K}$, ta có:

    $$x = \frac{2\|x\|}{r} z \in Y.$$

- Vì $x \in X$ tùy ý nên $X \subset Y$. Kết hợp với $Y \subset X$, ta kết luận $Y = X$.

---

### Câu 2

#### 1. Đề bài
1. Cho $E$ là không gian tuyến tính định chuẩn trên $\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{C}$. $E'$ là không gian đối ngẫu của $E$. Cho trước $x \in E$, ta định nghĩa ánh xạ $i_x : E' \to \mathbb{K}$ bằng công thức $i_x(f) = f(x)$ với mọi $f \in E'$. Chứng minh rằng $i_x$ là ánh xạ tuyến tính liên tục và tính $\|i_x\|$.
2. Phát biểu và chứng minh định lý Baire về giao của họ đếm được các tập mở và trù mật trong không gian metric đầy đủ.
3. Cho $E, F$ là hai không gian Banach.
   - (a) Xét $T \in \mathcal{L}(E, F)$ thỏa mãn: tồn tại hằng số $\alpha > 0$ sao cho $\|Tx\| \ge \alpha\|x\|$ với mọi $x \in E$. Chứng minh rằng $\operatorname{Im} T$ là tập đóng.
   - (b) Cho dãy $\{T_n\}_{n=1}^{\infty} \subset \mathcal{L}(E, F)$ sao cho với mỗi $x \in E$ thì tồn tại $\lim_{n \to \infty} T_n x$ trong $F$. Ta định nghĩa ánh xạ $H : E \to F$ bằng công thức $Hx := \lim_{n \to \infty} T_n x$ với mọi $x \in E$. Chứng minh rằng $H \in \mathcal{L}(E, F)$.

#### 2. Kiến thức sử dụng
- **Không gian đối ngẫu và phép nhúng chính tắc (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 34–35 — Mục 127, 128):** Không gian đối ngẫu (liên hợp) của $E$ là $E' = \mathcal{L}(E, \mathbb{K})$ gồm các phiếm hàm tuyến tính liên tục từ $E$ vào $\mathbb{K}$ với chuẩn $\|f\|_{E'} = \sup_{y \in E \setminus \{0\}} \frac{|f(y)|}{\|y\|_E}$. Hệ quả Định lý Hahn–Banach khẳng định với mọi $x \in E \setminus \{0\}$, tồn tại $f_0 \in E'$ sao cho $\|f_0\|_{E'} = 1$ và $f_0(x) = \|x\|_E$.
- **Định lý Baire và Nguyên lý Cantor (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 40 — Mục 31, 32):** Trong không gian metric đầy đủ $(X, d)$, mọi dãy hình cầu đóng thắt dần $B_n = \overline{B}(x_n, r_n)$ ($B_{n+1} \subset B_n$, $r_n \to 0$) đều có một điểm chung duy nhất.
- **Đặc trưng tập đóng qua dãy hội tụ (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 20 — Mục 14):** Tập $M$ đóng trong không gian metric khi và chỉ khi mọi dãy $\{y_n\} \subset M$ hội tụ về $y$ thì $y \in M$.
- **Toán tử tuyến tính liên tục và tính bị chặn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 24–25 — Mục 117, 118, 119):** Toán tử tuyến tính $A : E \to F$ liên tục khi và chỉ khi nó bị chặn ($\exists C \ge 0 : \|Ax\|_F \le C\|x\|_E, \; \forall x \in E$).
- **Nguyên lý bị chặn đều (Định lý Banach–Steinhaus):** Suy ra trực tiếp từ Định lý Baire cho họ tập đóng $E_k = \{x \in E \mid \|T_n x\|_F \le k, \; \forall n \ge 1\}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:**
  - Kiểm tra tính tuyến tính của $i_x$ theo phép toán cộng và nhân vô hướng trên $E'$.
  - Đánh giá chặn trên: $|i_x(f)| = |f(x)| \le \|f\|_{E'}\|x\|_E$ suy ra $i_x$ bị chặn (nên liên tục) và $\|i_x\| \le \|x\|_E$.
  - Đánh giá chặn dưới: xét riêng $x = 0$, và với $x \neq 0$ xây dựng phiếm hàm $g_0$ trên $M = \operatorname{span}\{x\}$ với $g_0(\lambda x) = \lambda \|x\|_E$, kiểm tra $\|g_0\|_{M'} = 1$, rồi dùng Định lý Hahn–Banach mở rộng thành $f_0 \in E'$ có $\|f_0\|_{E'} = 1$ và $f_0(x) = \|x\|_E$ để suy ra $\|i_x\| \ge \|x\|_E$.
- **Với ý 2:**
  - Phát biểu chính xác Định lý Baire.
  - Chứng minh bằng cách lấy hình cầu mở bất kỳ $B(x_0, r_0)$ trong $X$ và xây dựng quy nạp một dãy hình cầu đóng thắt dần $\{\overline{B}(x_n, r_n)\}_{n=1}^{\infty}$ thỏa $\overline{B}(x_n, r_n) \subset B(x_{n-1}, r_{n-1}) \cap G_n$ và $0 < r_n \le 2^{-n}$. Dùng tính mở của giao $B(x_{n-1}, r_{n-1}) \cap G_n$ để chọn $r_n$ chặt chẽ, rồi áp dụng Nguyên lý Cantor (kèm lập luận ngắn chỉ ra $\{x_n\}$ là dãy Cauchy hội tụ về điểm chung duy nhất).
- **Với ý 3(a):** Lấy dãy $\{y_n\} \subset \operatorname{Im} T$ với $y_n \to y \in F$. Viết $y_n = Tx_n$. Dùng giả thiết $\|T(x_m - x_n)\|_F \ge \alpha \|x_m - x_n\|_E$ suy ra $\{x_n\}$ là dãy Cauchy trong không gian Banach $E$, nên $x_n \to x \in E$. Dùng tính liên tục của $T$ suy ra $y_n = Tx_n \to Tx$, kết luận $y = Tx \in \operatorname{Im} T$.
- **Với ý 3(b):** Chứng minh $H$ tuyến tính bằng tính liên tục của phép toán cộng và nhân vô hướng trong $F$. Sau đó, áp dụng trực tiếp Định lý Baire ở ý 2 cho họ tập đóng $E_k = \{x \in E \mid \|T_n x\|_F \le k, \; \forall n \ge 1\}$ để chứng minh $\sup_{n \ge 1} \|T_n\| < \infty$ (Nguyên lý bị chặn đều), rồi cho $n \to \infty$ để thu được $H$ bị chặn, suy ra $H \in \mathcal{L}(E, F)$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh $i_x$ là ánh xạ tuyến tính liên tục và tính $\|i_x\|$:**

- Với mỗi $f \in E' = \mathcal{L}(E, \mathbb{K})$ và $x \in E$ cố định, $i_x(f) = f(x) \in \mathbb{K}$, nên ánh xạ $i_x : E' \to \mathbb{K}$ xác định tốt.
- **Tính tuyến tính của $i_x$:** Lấy bất kỳ $f, g \in E'$ và mọi $\alpha, \beta \in \mathbb{K}$. Theo định nghĩa phép toán tuyến tính trên không gian đối ngẫu $E'$:

  $$i_x(\alpha f + \beta g) = (\alpha f + \beta g)(x) = \alpha f(x) + \beta g(x) = \alpha\, i_x(f) + \beta\, i_x(g).$$

  Vậy $i_x : E' \to \mathbb{K}$ là ánh xạ tuyến tính.

- **Tính liên tục và đánh giá chặn trên $\|i_x\| \le \|x\|_E$:**
  Với mọi $f \in E'$, do $f \in \mathcal{L}(E, \mathbb{K})$, ta có:

  $$|i_x(f)| = |f(x)| \le \|f\|_{E'} \|x\|_E = \|x\|_E \|f\|_{E'}.$$

  Vì $\|x\|_E \ge 0$ là hằng số không phụ thuộc vào $f \in E'$, nên $i_x$ là toán tử tuyến tính bị chặn trên $E'$. Do đó $i_x$ liên tục (tức $i_x \in E'' = \mathcal{L}(E', \mathbb{K})$) và:

  $$\|i_x\| = \sup_{f \in E' \setminus \{0\}} \frac{|i_x(f)|}{\|f\|_{E'}} \le \|x\|_E.$$

- **Tính chính xác $\|i_x\|$:**
  - *Trường hợp $x = 0$:* Với mọi $f \in E'$, $i_0(f) = f(0) = 0$, nên $\|i_0\| = 0 = \|0\|_E$.
  - *Trường hợp $x \neq 0$:* Xét không gian con $1$-chiều $M = \operatorname{span}\{x\} = \{\lambda x \mid \lambda \in \mathbb{K}\} \subset E$. Định nghĩa phiếm hàm $g_0 : M \to \mathbb{K}$ bởi:

    $$g_0(\lambda x) = \lambda \|x\|_E, \quad \forall \lambda \in \mathbb{K}.$$

    Vì $x \neq 0$ nên biểu diễn mọi phần tử thuộc $M$ dưới dạng $\lambda x$ là duy nhất, do đó $g_0$ xác định tốt. Hơn nữa, với mọi $\alpha, \beta, \lambda_1, \lambda_2 \in \mathbb{K}$:

    $$g_0\big(\alpha(\lambda_1 x) + \beta(\lambda_2 x)\big) = g_0\big((\alpha\lambda_1 + \beta\lambda_2)x\big) = (\alpha\lambda_1 + \beta\lambda_2)\|x\|_E = \alpha g_0(\lambda_1 x) + \beta g_0(\lambda_2 x),$$

    nên $g_0$ tuyến tính trên $M$. Với mọi $z = \lambda x \in M$, ta có:

    $$|g_0(\lambda x)| = |\lambda|\|x\|_E = \|\lambda x\|_E = \|z\|_E.$$

    Suy ra $g_0 \in M'$ và $\|g_0\|_{M'} = \sup_{z \in M \setminus \{0\}} \frac{|g_0(z)|}{\|z\|_E} = 1$.

    Áp dụng **Định lý Hahn–Banach** (dạng mở rộng phiếm hàm tuyến tính liên tục bảo toàn chuẩn trên không gian định chuẩn thực hoặc phức), tồn tại $f_0 \in E'$ sao cho $f_0|_M = g_0$ và $\|f_0\|_{E'} = \|g_0\|_{M'} = 1$. Đặc biệt, $f_0 \neq 0$ và $f_0(x) = g_0(1 \cdot x) = \|x\|_E$. Khi đó:

    $$\|i_x\| = \sup_{f \in E' \setminus \{0\}} \frac{|i_x(f)|}{\|f\|_{E'}} \ge \frac{|i_x(f_0)|}{\|f_0\|_{E'}} = \frac{|f_0(x)|}{1} = \|x\|_E.$$

- Kết hợp $\|i_x\| \le \|x\|_E$ và $\|i_x\| \ge \|x\|_E$, ta kết luận $\|i_x\| = \|x\|_E$ với mọi $x \in E$.

**2. Phát biểu và chứng minh Định lý Baire:**

- **Phát biểu Định lý Baire:** Cho $(X, d)$ là một không gian metric đầy đủ ($X \neq \emptyset$) và $\{G_n\}_{n=1}^{\infty}$ là một họ đếm được các tập con mở và trù mật trong $X$ (tức là mỗi $G_n$ mở trong $X$ và $\overline{G_n} = X$). Khi đó, giao $\bigcap_{n=1}^{\infty} G_n$ cũng là một tập trù mật trong $X$, tức là:

  $$\overline{\bigcap_{n=1}^{\infty} G_n} = X.$$

- **Chứng minh:**
  Đặt $G = \bigcap_{n=1}^{\infty} G_n$. Để chứng minh $\overline{G} = X$, ta cần chứng minh với mọi $x_0 \in X$ và mọi $r_0 > 0$, hình cầu mở $B(x_0, r_0)$ luôn chứa ít nhất một điểm thuộc $G$, tức là $B(x_0, r_0) \cap G \neq \emptyset$.

  Ta xây dựng quy nạp một dãy hình cầu đóng $\{\overline{B}(x_n, r_n)\}_{n=1}^{\infty}$ như sau:
  - **Bước $n = 1$:** Vì $G_1$ trù mật trong $X$ ($\overline{G_1} = X$), hình cầu mở $B(x_0, r_0)$ phải cắt $G_1$. Chọn $x_1 \in B(x_0, r_0) \cap G_1$. Vì $B(x_0, r_0)$ và $G_1$ đều mở trong $X$, nên giao $B(x_0, r_0) \cap G_1$ là tập mở chứa $x_1$. Do đó tồn tại $\delta_1 > 0$ sao cho $B(x_1, \delta_1) \subset B(x_0, r_0) \cap G_1$. Chọn $r_1 = \min\left\{\frac{\delta_1}{2}, \frac{1}{2}\right\} > 0$. Khi đó $0 < r_1 \le \frac{1}{2}$ và mọi $y \in \overline{B}(x_1, r_1)$ đều thỏa $d(y, x_1) \le r_1 < \delta_1$, nên:

    $$\overline{B}(x_1, r_1) \subset B(x_1, \delta_1) \subset B(x_0, r_0) \cap G_1.$$

  - **Bước quy nạp từ $n$ sang $n + 1$ ($n \ge 1$):** Giả sử đã xác định được $x_n \in X$ và $r_n \in (0, 2^{-n}]$ sao cho $\overline{B}(x_n, r_n) \subset B(x_{n-1}, r_{n-1}) \cap G_n$. Vì $G_{n+1}$ trù mật trong $X$, hình cầu mở $B(x_n, r_n)$ cắt $G_{n+1}$, nên ta chọn được $x_{n+1} \in B(x_n, r_n) \cap G_{n+1}$. Vì $B(x_n, r_n) \cap G_{n+1}$ là giao của hai tập mở nên là tập mở chứa $x_{n+1}$, do đó tồn tại $\delta_{n+1} > 0$ sao cho $B(x_{n+1}, \delta_{n+1}) \subset B(x_n, r_n) \cap G_{n+1}$. Chọn $r_{n+1} = \min\left\{\frac{\delta_{n+1}}{2}, \frac{1}{2^{n+1}}\right\} > 0$. Khi đó $0 < r_{n+1} \le \frac{1}{2^{n+1}}$ và:

    $$\overline{B}(x_{n+1}, r_{n+1}) \subset B(x_{n+1}, \delta_{n+1}) \subset B(x_n, r_n) \cap G_{n+1} \subset \overline{B}(x_n, r_n) \cap G_{n+1}.$$

  Theo nguyên lý quy nạp, ta thu được dãy hình cầu đóng $B_n = \overline{B}(x_n, r_n)$ ($n \ge 1$) thỏa mãn $B_{n+1} \subset B_n$ với mọi $n \ge 1$ và $0 < r_n \le \frac{1}{2^n} \to 0$ khi $n \to \infty$.

  Khi đó, với mọi $m > n \ge 1$, ta có $x_m \in B_m \subset B_n = \overline{B}(x_n, r_n)$, nên:

  $$d(x_m, x_n) \le r_n \le \frac{1}{2^n} \xrightarrow{m, n \to \infty} 0.$$

  Suy ra $\{x_n\}_{n=1}^{\infty}$ là dãy Cauchy trong không gian metric đầy đủ $(X, d)$, nên tồn tại giới hạn $x^* = \lim_{n \to \infty} x_n \in X$. Với mỗi $n \ge 1$ cố định, toàn bộ phần đuôi $\{x_m\}_{m \ge n}$ nằm trong hình cầu đóng $B_n$, nên $x^* \in B_n$ (phù hợp với Nguyên lý Cantor về dãy hình cầu đóng thắt dần). Do đó:

  $$x^* \in \bigcap_{n=1}^{\infty} B_n.$$

  Vì $B_1 \subset B(x_0, r_0)$ và $B_n \subset G_n$ với mọi $n \ge 1$, ta thu được $x^* \in B(x_0, r_0)$ và $x^* \in \bigcap_{n=1}^{\infty} G_n = G$. Vậy $B(x_0, r_0) \cap G \neq \emptyset$. Do $x_0 \in X$ và $r_0 > 0$ tùy ý, mỗi điểm thuộc $X$ đều là điểm dính của $G$, suy ra $\overline{G} = X$.

**3(a). Chứng minh $\operatorname{Im} T$ là tập đóng trong $F$:**

- Lấy một dãy bất kỳ $\{y_n\}_{n=1}^{\infty} \subset \operatorname{Im} T$ hội tụ về $y \in F$ (theo chuẩn của $F$, tức $\lim_{n \to \infty} \|y_n - y\|_F = 0$). Ta cần chứng minh $y \in \operatorname{Im} T$.
- Với mỗi $n \in \mathbb{N}^*$, vì $y_n \in \operatorname{Im} T$, tồn tại $x_n \in E$ sao cho $Tx_n = y_n$.
- Vì dãy $\{y_n\}$ hội tụ trong $F$ nên $\{y_n\}$ là dãy Cauchy trong $F$, tức là $\lim_{m, n \to \infty} \|y_m - y_n\|_F = 0$.
- Do $T$ là toán tử tuyến tính và thỏa mãn $\|Tx\|_F \ge \alpha \|x\|_E$ với mọi $x \in E$ ($\alpha > 0$), áp dụng cho $x_m - x_n \in E$, với mọi $m, n \in \mathbb{N}^*$ ta có:

  $$\|y_m - y_n\|_F = \|Tx_m - Tx_n\|_F = \|T(x_m - x_n)\|_F \ge \alpha \|x_m - x_n\|_E.$$

- Chia hai vế cho $\alpha > 0$, suy ra:

  $$0 \le \|x_m - x_n\|_E \le \frac{1}{\alpha} \|y_m - y_n\|_F \xrightarrow{m, n \to \infty} 0.$$

- Do đó $\{x_n\}_{n=1}^{\infty}$ là dãy Cauchy trong không gian Banach $E$. Vì $E$ đầy đủ, tồn tại $x \in E$ sao cho $\lim_{n \to \infty} x_n = x$ trong $E$.
- Vì $T \in \mathcal{L}(E, F)$ là toán tử liên tục trên $E$, từ $x_n \to x$ suy ra $Tx_n \to Tx$ trong $F$, tức là $\lim_{n \to \infty} y_n = Tx$.
- Do giới hạn của dãy hội tụ trong không gian định chuẩn $F$ là duy nhất, ta có $y = Tx \in \operatorname{Im} T$.
- Vậy mọi dãy hội tụ trong $\operatorname{Im} T$ đều có giới hạn thuộc $\operatorname{Im} T$, suy ra $\operatorname{Im} T$ là tập đóng trong $F$.

**3(b). Chứng minh $H \in \mathcal{L}(E, F)$:**

- **Bước 1: Chứng minh $H : E \to F$ là ánh xạ tuyến tính.**
  - Với mọi $x \in E$, giới hạn $Hx = \lim_{n \to \infty} T_n x$ tồn tại duy nhất trong $F$, nên $H : E \to F$ xác định tốt.
  - Lấy bất kỳ $x, y \in E$ và mọi $\alpha, \beta \in \mathbb{K}$. Vì mỗi $T_n$ tuyến tính và phép cộng, phép nhân vô hướng trong không gian định chuẩn $F$ là các phép toán liên tục, ta có:

    $$H(\alpha x + \beta y) = \lim_{n \to \infty} T_n(\alpha x + \beta y) = \lim_{n \to \infty} (\alpha T_n x + \beta T_n y) = \alpha \lim_{n \to \infty} T_n x + \beta \lim_{n \to \infty} T_n y = \alpha Hx + \beta Hy.$$

    Vậy $H$ là toán tử tuyến tính từ $E$ vào $F$.

- **Bước 2: Chứng minh $H$ bị chặn (tức là liên tục) bằng Định lý Baire (Nguyên lý bị chặn đều):**
  - Với mỗi số nguyên dương $k \in \mathbb{N}^*$, xét tập hợp:

    $$E_k = \left\{x \in E \;\middle|\; \|T_n x\|_F \le k, \; \forall n \in \mathbb{N}^*\right\} = \bigcap_{n=1}^{\infty} \left\{x \in E \;\middle|\; \|T_n x\|_F \le k\right\}.$$

  - Với mỗi $n \in \mathbb{N}^*$, do $T_n : E \to F$ liên tục và hàm chuẩn $\|\cdot\|_F : F \to \mathbb{R}$ liên tục, ánh xạ hợp $\varphi_n : E \to \mathbb{R}$, $\varphi_n(x) = \|T_n x\|_F$, liên tục trên $E$. Vì đoạn $[0, k]$ đóng trong $\mathbb{R}$ nên nghịch ảnh $\varphi_n^{-1}([0, k]) = \{x \in E \mid \|T_n x\|_F \le k\}$ là tập đóng trong $E$. Vì giao bất kỳ của các tập đóng là tập đóng, $E_k$ là tập đóng trong $E$ với mọi $k \in \mathbb{N}^*$.
  - Với mỗi $x \in E$, dãy $\{T_n x\}_{n=1}^{\infty}$ hội tụ trong $F$ nên bị chặn trong $F$: tồn tại $M_x > 0$ sao cho $\|T_n x\|_F \le M_x$ với mọi $n \in \mathbb{N}^*$. Chọn $k \in \mathbb{N}^*$ sao cho $k \ge M_x$ thì $x \in E_k$. Vậy:

    $$E = \bigcup_{k=1}^{\infty} E_k.$$

  - Ta khẳng định tồn tại chỉ số $k_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(E_{k_0}) \neq \emptyset$. Thật vậy, giả sử phản chứng $\operatorname{int}(E_k) = \emptyset$ với mọi $k \in \mathbb{N}^*$. Khi đó với mọi $k \in \mathbb{N}^*$, đặt $G_k = E \setminus E_k$. Vì $E_k$ đóng nên $G_k$ mở trong $E$; hơn nữa, vì $\operatorname{int}(E_k) = \emptyset$ nên với mọi $x \in E$ và mọi $r > 0$, hình cầu mở $B(x, r)$ không thể nằm trọn trong $E_k$, tức là $B(x, r) \cap G_k \neq \emptyset$, hay $G_k$ trù mật trong $E$. Vì $E$ là không gian Banach (đầy đủ, $E \neq \emptyset$), áp dụng **Định lý Baire** (ý 2), tập $\bigcap_{k=1}^{\infty} G_k$ trù mật trong $E$, nên $\bigcap_{k=1}^{\infty} G_k \neq \emptyset$. Mặt khác:

    $$\bigcap_{k=1}^{\infty} G_k = \bigcap_{k=1}^{\infty} (E \setminus E_k) = E \setminus \bigcup_{k=1}^{\infty} E_k = E \setminus E = \emptyset,$$

    mâu thuẫn. Do đó phải tồn tại $k_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(E_{k_0}) \neq \emptyset$.

  - Từ $\operatorname{int}(E_{k_0}) \neq \emptyset$, tồn tại $x_0 \in E_{k_0}$ và bán kính $r > 0$ sao cho hình cầu mở $B(x_0, r) \subset E_{k_0}$.
  - Lấy bất kỳ $u \in E$ thỏa mãn $\|u\|_E < r$. Khi đó $x_0 + u \in B(x_0, r) \subset E_{k_0}$ và $x_0 \in E_{k_0}$. Với mọi $n \in \mathbb{N}^*$, sử dụng tính tuyến tính của $T_n$, ta có:

    $$\|T_n u\|_F = \|T_n(x_0 + u) - T_n x_0\|_F \le \|T_n(x_0 + u)\|_F + \|T_n x_0\|_F \le k_0 + k_0 = 2k_0.$$

  - Bây giờ lấy $x \in E$ bất kỳ:
    - Nếu $x = 0$, hiển nhiên $\|Hx\|_F = 0 \le \frac{4k_0}{r} \|x\|_E$.
    - Nếu $x \neq 0$, đặt $u = \frac{r}{2\|x\|_E} x \in E$. Ta có $\|u\|_E = \frac{r}{2} < r$, nên với mọi $n \in \mathbb{N}^*$:

      $$\left\|T_n\left(\frac{r}{2\|x\|_E} x\right)\right\|_F \le 2k_0 \implies \frac{r}{2\|x\|_E} \|T_n x\|_F \le 2k_0 \implies \|T_n x\|_F \le \frac{4k_0}{r} \|x\|_E.$$

  - Cho $n \to \infty$, vì $T_n x \to Hx$ trong $F$ và hàm chuẩn liên tục ($\|T_n x\|_F \to \|Hx\|_F$), ta thu được:

    $$\|Hx\|_F = \lim_{n \to \infty} \|T_n x\|_F \le \frac{4k_0}{r} \|x\|_E, \quad \forall x \in E.$$

  - Đặt $C = \frac{4k_0}{r} > 0$, ta có $\|Hx\|_F \le C\|x\|_E$ với mọi $x \in E$. Vậy $H$ là toán tử tuyến tính bị chặn, suy ra $H$ liên tục và $H \in \mathcal{L}(E, F)$.

---

### Câu 3

#### 1. Đề bài
Cho không gian Hilbert $H$.
1. Cho $\{u_n\}_{n=1}^{\infty}$ là dãy trực chuẩn trong $H$. Xét xem chuỗi nào sau đây hội tụ:
   - a) $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n\sqrt[4]{n}}\right) u_n$
   - b) $\sum_{n=1}^{\infty} n\left(e^{\frac{1}{n^2}} - 1\right) u_n$
2. Cho $Y$ là không gian con đóng của $H$. Chứng minh rằng $Y^{\perp\perp} = Y$.

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn hội tụ của chuỗi trực chuẩn trong không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 14, 16, 19 — Mục 158, 159, 162):** Trong không gian Hilbert $H$ (trên $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$), với $\{u_n\}_{n=1}^{\infty}$ là hệ trực chuẩn (tức $(u_i, u_j) = \delta_{ij}$) và dãy vô hướng $\{c_n\}_{n=1}^{\infty} \subset \mathbb{K}$, chuỗi $\sum_{n=1}^{\infty} c_n u_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^{\infty} |c_n|^2$ hội tụ.
- **Phần bù trực giao (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 9 — Mục 155):** Với tập con $M \subset H$, phần bù trực giao của $M$ là $M^{\perp} = \{z \in H \mid (z, y) = 0, \; \forall y \in M\}$, là một không gian con đóng của $H$. Ký hiệu $Y^{\perp\perp} = (Y^{\perp})^{\perp}$.
- **Định lý hình chiếu lên không gian con đóng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 10 — Mục 156):** Nếu $Y$ là không gian con đóng của không gian Hilbert $H$ thì mọi phần tử $x \in H$ đều biểu diễn được duy nhất dưới dạng $x = y + z$ với $y \in Y$ và $z \in Y^{\perp}$ (tức là $H = Y \oplus Y^{\perp}$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:**
  - Trước tiên chứng minh ngắn gọn điều kiện cần và đủ: $\sum_{n=1}^{\infty} c_n u_n$ hội tụ trong $H \iff \sum_{n=1}^{\infty} |c_n|^2 < \infty$ dựa vào định lý Pythagoras cho tổng riêng và tính đầy đủ của không gian Hilbert $H$.
  - **Lỗi cực kỳ hay mắc ở ý 1(b):** Nhầm sang xét hội tụ của chuỗi số $\sum |c_n|$ (lúc này $n(e^{1/n^2} - 1) \sim \frac{1}{n}$ phân kỳ!) mà quên mất trong không gian Hilbert đối với hệ trực chuẩn ta phải xét $\sum |c_n|^2$ (lúc này $|c_n|^2 \sim \frac{1}{n^2}$ hội tụ!).
  - Kiểm tra dương tính của các số hạng $a_n^2, b_n^2$ với mọi $n \ge 1$ rồi áp dụng tiêu chuẩn so sánh dạng giới hạn với chuỗi Riemann $\sum \frac{1}{n^p}$ ($p > 1$).
- **Với ý 2:**
  - Chứng minh bao hàm hai chiều: $Y \subset Y^{\perp\perp}$ từ định nghĩa trực giao; $Y^{\perp\perp} \subset Y$ bằng cách phân tích $x \in Y^{\perp\perp}$ theo Định lý hình chiếu $x = y + z$ ($y \in Y, z \in Y^{\perp}$), suy ra $z = x - y \in Y^{\perp\perp} \cap Y^{\perp} = \{0\}$.

#### 4. Lời giải chuẩn tự luận

**1. Xét sự hội tụ của các chuỗi trực chuẩn trong không gian Hilbert $H$:**

Trước hết, ta thiết lập tiêu chuẩn hội tụ cho chuỗi dạng $\sum_{n=1}^{\infty} c_n u_n$ với $\{u_n\}_{n=1}^{\infty}$ là hệ trực chuẩn trong không gian Hilbert $H$ (trên $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$).
Đặt dãy tổng riêng $S_n = \sum_{k=1}^n c_k u_k$. Với mọi $m > n \ge 1$, do $(u_i, u_j) = \delta_{ij}$, ta có:

$$\|S_m - S_n\|^2 = \left\|\sum_{k=n+1}^m c_k u_k\right\|^2 = \left(\sum_{k=n+1}^m c_k u_k, \sum_{l=n+1}^m c_l u_l\right) = \sum_{k=n+1}^m \sum_{l=n+1}^m c_k \overline{c_l} (u_k, u_l) = \sum_{k=n+1}^m |c_k|^2.$$

Vì $H$ là không gian Hilbert (đầy đủ), ta có chuỗi các phép tương đương:
- Chuỗi $\sum_{n=1}^{\infty} c_n u_n$ hội tụ trong $H \iff$ dãy tổng riêng $\{S_n\}$ hội tụ trong $H \iff$ $\{S_n\}$ là dãy Cauchy trong $H$
- $\iff \lim_{m, n \to \infty} \|S_m - S_n\|^2 = 0 \iff \lim_{m, n \to \infty} \sum_{k=n+1}^m |c_k|^2 = 0 \iff$ chuỗi số $\sum_{n=1}^{\infty} |c_n|^2$ hội tụ.

Áp dụng tiêu chuẩn này cho từng chuỗi:

- **a) Xét chuỗi $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n\sqrt[4]{n}}\right) u_n$:**
  Đặt $a_n = \tan\left(\frac{1}{n\sqrt[4]{n}}\right) = \tan\left(\frac{1}{n^{5/4}}\right)$ với $n \ge 1$.
  - Với mọi $n \ge 1$, ta có $0 < \frac{1}{n^{5/4}} \le 1 < \frac{\pi}{2}$, nên $a_n > 0$ và $a_n^2 > 0$.
  - Khi $n \to \infty$, $\frac{1}{n^{5/4}} \to 0$. Áp dụng giới hạn cơ bản $\lim_{t \to 0} \frac{\tan t}{t} = 1$, ta có:

    $$\lim_{n \to \infty} \frac{a_n}{\frac{1}{n^{5/4}}} = \lim_{n \to \infty} \frac{\tan\left(n^{-5/4}\right)}{n^{-5/4}} = 1 \implies \lim_{n \to \infty} \frac{a_n^2}{\frac{1}{n^{5/2}}} = \left(\lim_{n \to \infty} \frac{a_n}{n^{-5/4}}\right)^2 = 1.$$

  - Vì chuỗi Riemann $\sum_{n=1}^{\infty} \frac{1}{n^{5/2}}$ hội tụ (do số mũ $\frac{5}{2} > 1$), theo tiêu chuẩn so sánh dạng giới hạn đối với các chuỗi số dương, chuỗi số $\sum_{n=1}^{\infty} a_n^2 = \sum_{n=1}^{\infty} \tan^2\left(\frac{1}{n\sqrt[4]{n}}\right)$ **hội tụ**.
  - Theo tiêu chuẩn hội tụ đã chứng minh ở trên, chuỗi $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n\sqrt[4]{n}}\right) u_n$ **hội tụ** trong $H$.

- **b) Xét chuỗi $\sum_{n=1}^{\infty} n\left(e^{\frac{1}{n^2}} - 1\right) u_n$:**
  Đặt $b_n = n\left(e^{\frac{1}{n^2}} - 1\right)$ với $n \ge 1$.
  - Với mọi $n \ge 1$, vì $\frac{1}{n^2} > 0$ nên $e^{\frac{1}{n^2}} > 1$, suy ra $b_n > 0$ và $b_n^2 > 0$.
  - Khi $n \to \infty$, $\frac{1}{n^2} \to 0$. Áp dụng giới hạn cơ bản $\lim_{t \to 0} \frac{e^t - 1}{t} = 1$, ta có:

    $$\lim_{n \to \infty} \frac{b_n}{\frac{1}{n}} = \lim_{n \to \infty} \frac{n\left(e^{\frac{1}{n^2}} - 1\right)}{\frac{1}{n}} = \lim_{n \to \infty} \frac{e^{\frac{1}{n^2}} - 1}{\frac{1}{n^2}} = 1 \implies \lim_{n \to \infty} \frac{b_n^2}{\frac{1}{n^2}} = \left(\lim_{n \to \infty} \frac{b_n}{1/n}\right)^2 = 1.$$

  - Vì chuỗi Riemann $\sum_{n=1}^{\infty} \frac{1}{n^2}$ hội tụ (do số mũ $2 > 1$), theo tiêu chuẩn so sánh dạng giới hạn đối với các chuỗi số dương, chuỗi số $\sum_{n=1}^{\infty} b_n^2 = \sum_{n=1}^{\infty} n^2\left(e^{\frac{1}{n^2}} - 1\right)^2$ **hội tụ**.
  - Theo tiêu chuẩn hội tụ đã chứng minh ở trên, chuỗi $\sum_{n=1}^{\infty} n\left(e^{\frac{1}{n^2}} - 1\right) u_n$ **hội tụ** trong $H$.

**2. Chứng minh $Y^{\perp\perp} = Y$ với $Y$ là không gian con đóng của $H$:**

*(Ký hiệu tích vô hướng trên $H$ là $(\cdot, \cdot)$; dù $H$ là không gian Hilbert trên $\mathbb{R}$ hay $\mathbb{C}$ thì tính chất $(u, v) = \overline{(v, u)}$ luôn được thỏa mãn.)*

- **Chiều $Y \subset Y^{\perp\perp}$:**
  Lấy bất kỳ $y \in Y$. Với mọi $z \in Y^{\perp}$, theo định nghĩa phần bù trực giao ta có $(z, y) = 0$, suy ra:

  $$(y, z) = \overline{(z, y)} = 0.$$

  Vì $y$ trực giao với mọi $z \in Y^{\perp}$, theo định nghĩa phần bù trực giao của tập $Y^{\perp}$, ta có $y \in (Y^{\perp})^{\perp} = Y^{\perp\perp}$. Do đó $Y \subset Y^{\perp\perp}$.

- **Chiều $Y^{\perp\perp} \subset Y$:**
  Lấy bất kỳ $x \in Y^{\perp\perp}$. Vì $Y$ là không gian con đóng của không gian Hilbert $H$, áp dụng **Định lý hình chiếu lên không gian con đóng**, phần tử $x$ biểu diễn được dưới dạng:

  $$x = y + z, \quad \text{trong đó } y \in Y \text{ và } z \in Y^{\perp}.$$

  - Theo chiều thứ nhất đã chứng minh, từ $y \in Y$ suy ra $y \in Y^{\perp\perp}$.
  - Mặt khác, $Y^{\perp\perp}$ là một không gian tuyến tính con của $H$ (vì $Y^{\perp\perp}$ là giao của các hạt nhân phiếm hàm tuyến tính $u \mapsto (u, w)$ khi $w$ chạy khắp $Y^{\perp}$, hoặc kiểm tra trực tiếp: với $u_1, u_2 \in Y^{\perp\perp}$ và $\alpha, \beta \in \mathbb{K}$, ta có $(\alpha u_1 + \beta u_2, w) = \alpha(u_1, w) + \beta(u_2, w) = 0$ với mọi $w \in Y^{\perp}$).
  - Do $x \in Y^{\perp\perp}$ và $y \in Y^{\perp\perp}$, suy ra $z = x - y \in Y^{\perp\perp}$.
  - Hơn nữa $z \in Y^{\perp}$, nên $z \in Y^{\perp\perp} \cap Y^{\perp}$. Vì $z \in Y^{\perp\perp}$ trực giao với mọi phần tử thuộc $Y^{\perp}$ (trong đó có chính $z$), ta thu được:

    $$\|z\|^2 = (z, z) = 0 \implies z = 0.$$

  - Thay $z = 0$ vào $x = y + z$, ta được $x = y \in Y$. Do $x \in Y^{\perp\perp}$ tùy ý, suy ra $Y^{\perp\perp} \subset Y$.

- Kết hợp cả hai bao hàm thức $Y \subset Y^{\perp\perp}$ và $Y^{\perp\perp} \subset Y$, ta kết luận $Y^{\perp\perp} = Y$.

---

### Câu 4

#### 1. Đề bài
Cho $E, F$ là các không gian Banach và tập $A := \{T \in \mathcal{L}(E, F) \mid T \text{ khả nghịch}\}$. Chứng minh rằng $A$ là tập mở trong $\mathcal{L}(E, F)$.

#### 2. Kiến thức sử dụng
- **Toán tử khả nghịch và đẳng cấu (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 44–47 — Mục 136, 137, 138, 139):** Toán tử $T \in \mathcal{L}(E, F)$ là *khả nghịch* (song ánh từ $E$ lên $F$, có toán tử ngược $T^{-1} : F \to E$). Khi $E, F$ là các không gian Banach, theo Định lý Banach về toán tử ngược (hệ quả Định lý ánh xạ mở), mọi song ánh $T \in \mathcal{L}(E, F)$ đều có toán tử ngược liên tục $T^{-1} \in \mathcal{L}(F, E)$, tức $T$ là một đẳng cấu ($T \in \operatorname{Isom}(E, F)$).
- **Tính ổn định (tính mở) của tập các đẳng cấu (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 47–48 — Định lý 6, Mục 139):** Nếu $T_0 \in \operatorname{Isom}(E, F)$ (với $E \neq \{0\}$) thì mọi toán tử $T \in \mathcal{L}(E, F)$ thỏa mãn $\|T - T_0\| < \frac{1}{\|T_0^{-1}\|}$ đều là đẳng cấu từ $E$ lên $F$.
- **Nguyên lý điểm bất động Banach (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 69–70 — Mục 51, 52):** Mọi ánh xạ co $\Phi : E \to E$ (tồn tại $0 < \theta < 1$ sao cho $d(\Phi(x_1), \Phi(x_2)) \le \theta\, d(x_1, x_2)$ với mọi $x_1, x_2 \in E$) trên không gian metric đầy đủ $E$ đều có điểm bất động duy nhất.

#### 3. Cách tiếp cận & xử lý bài toán
- **Trường hợp biên cần xử lý riêng:**
  - Nếu $A = \emptyset$ thì $\emptyset$ mặc nhiên là tập mở trong $\mathcal{L}(E, F)$.
  - Nếu $E = \{0\}$ và $A \neq \emptyset$: khi đó tồn tại song ánh $T_0 : \{0\} \to F$, nên $F = \{0\}$, dẫn tới $\mathcal{L}(E, F) = \{0\}$ và $A = \{0\} = \mathcal{L}(E, F)$ mở (và tránh chia cho $\|T_0^{-1}\| = 0$).
- **Trường hợp chính ($A \neq \emptyset$ và $E \neq \{0\}$):**
  - Lấy bất kỳ $T_0 \in A$. Chứng minh $T_0^{-1} \in \mathcal{L}(F, E)$ khác $0$, do đó $r := \frac{1}{\|T_0^{-1}\|} > 0$.
  - Lấy bất kỳ $T \in B(T_0, r) \subset \mathcal{L}(E, F)$, tức $\|T - T_0\| < \frac{1}{\|T_0^{-1}\|}$. Ta chứng minh $T \in A$ bằng đúng kỹ thuật dùng Nguyên lý điểm bất động Banach trên bài giảng (`Tuan_9-11`, tr. 48):
    1. Với mỗi $y \in F$, xét ánh xạ $\Phi_y(x) = T_0^{-1}y + T_0^{-1}(T_0 - T)x$ trên không gian Banach $E$. Chứng minh $\Phi_y$ là ánh xạ co trên $E$ để suy ra phương trình $Tx = y$ có duy nhất nghiệm $x^* \in E$ (tức $T$ là song ánh, tồn tại $T^{-1} : F \to E$).
    2. Chứng minh thêm $T^{-1}$ liên tục bằng bất đẳng thức $\|Tx\|_F \ge \left(\frac{1}{\|T_0^{-1}\|} - \|T_0 - T\|\right)\|x\|_E$, từ đó $T \in A$ theo cả hai nghĩa khả nghịch đại số và đẳng cấu liên tục.

#### 4. Lời giải chuẩn tự luận

- **Trường hợp $A = \emptyset$:** Tập rỗng $\emptyset$ luôn là tập mở trong không gian định chuẩn $\mathcal{L}(E, F)$.
- **Trường hợp $A \neq \emptyset$ và $E = \{0\}$:** Lấy $T_0 \in A$. Vì $T_0 : \{0\} \to F$ là song ánh nên $F = \{0\}$. Khi đó $\mathcal{L}(E, F)$ chỉ gồm duy nhất toán tử không $0$, còn $A = \{0\} = \mathcal{L}(E, F)$ là tập mở trong $\mathcal{L}(E, F)$.
- **Trường hợp $A \neq \emptyset$ và $E \neq \{0\}$:**
  Lấy bất kỳ $T_0 \in A$. Vì $T_0 \in \mathcal{L}(E, F)$ khả nghịch (song ánh tuyến tính liên tục từ $E$ lên $F$, giữa hai không gian Banach), theo Định lý Banach về toán tử ngược (hoặc theo định nghĩa khả nghịch trong không gian toán tử bị chặn), toán tử ngược $T_0^{-1} : F \to E$ là toán tử tuyến tính liên tục, tức là $T_0^{-1} \in \mathcal{L}(F, E)$.
  Hơn nữa, vì $E \neq \{0\}$ và $T_0^{-1}(F) = E$, nên $T_0^{-1} \neq 0$, suy ra $\|T_0^{-1}\| > 0$.

  Đặt bán kính:

  $$r = \frac{1}{\|T_0^{-1}\|} > 0.$$

  Ta chứng minh hình cầu mở $B(T_0, r) = \{T \in \mathcal{L}(E, F) \mid \|T - T_0\| < r\}$ nằm trọn trong $A$.

  Lấy bất kỳ $T \in B(T_0, r)$. Khi đó $T \in \mathcal{L}(E, F)$ và $\|T - T_0\| < \frac{1}{\|T_0^{-1}\|}$, hay:

  $$\|T_0^{-1}\| \cdot \|T_0 - T\| < 1.$$

  **Bước 1: Chứng minh $T : E \to F$ là song ánh.**
  Lấy bất kỳ $y \in F$ cố định. Xét ánh xạ $\Phi_y : E \to E$ xác định bởi:

  $$\Phi_y(x) = T_0^{-1} y + T_0^{-1}(T_0 - T)x, \quad \forall x \in E.$$

  Với mọi $x_1, x_2 \in E$, sử dụng tính tuyến tính của $T_0^{-1}$ và $T_0 - T$ cùng tính chất chuẩn của toán tử hợp thành, ta có:

  $$\|\Phi_y(x_1) - \Phi_y(x_2)\|_E = \|T_0^{-1}(T_0 - T)(x_1 - x_2)\|_E \le \|T_0^{-1}\| \cdot \|T_0 - T\| \cdot \|x_1 - x_2\|_E.$$

  Đặt $\theta = \max\left\{\|T_0^{-1}\| \cdot \|T_0 - T\|, \; \frac{1}{2}\right\}$. Vì $0 \le \|T_0^{-1}\| \cdot \|T_0 - T\| < 1$, ta có $0 < \theta < 1$ và:

  $$\|\Phi_y(x_1) - \Phi_y(x_2)\|_E \le \theta \|x_1 - x_2\|_E, \quad \forall x_1, x_2 \in E.$$

  Như vậy $\Phi_y : E \to E$ là một ánh xạ co trên không gian Banach (do đó là không gian metric đầy đủ) $E$. Theo **Nguyên lý điểm bất động Banach**, tồn tại duy nhất một điểm $x^* \in E$ sao cho $\Phi_y(x^*) = x^*$, tức là:

  $$x^* = T_0^{-1} y + T_0^{-1}(T_0 - T)x^* \iff T_0^{-1}(y - T_0 x^* + T_0 x^* - Tx^*) = 0 \iff T_0^{-1}(y - Tx^*) = 0.$$

  Vì $T_0^{-1} : F \to E$ là đơn ánh (do $T_0$ là song ánh), đẳng thức $T_0^{-1}(y - Tx^*) = 0$ tương đương với $y - Tx^* = 0$, tức $Tx^* = y$.

  Hơn nữa, với mọi $x \in E$ thỏa mãn $Tx = y$, theo chính biến đổi trên ta có $\Phi_y(x) = T_0^{-1}(Tx) + T_0^{-1}(T_0 - T)x = T_0^{-1}T_0 x = x$, nên $x$ là điểm bất động của $\Phi_y$; do tính duy nhất của điểm bất động, $x = x^*$.

  Vậy với mọi $y \in F$, phương trình $Tx = y$ có duy nhất nghiệm $x^* \in E$. Suy ra $T : E \to F$ là song ánh, tồn tại ánh xạ ngược $T^{-1} : F \to E$.

  **Bước 2: Chứng minh $T^{-1} \in \mathcal{L}(F, E)$.**
  Vì $T$ tuyến tính và song ánh nên $T^{-1} : F \to E$ là ánh xạ tuyến tính. Với mọi $x \in E$, từ $x = T_0^{-1}(T_0 x)$ ta có:

  $$\|x\|_E \le \|T_0^{-1}\| \cdot \|T_0 x\|_F \implies \|T_0 x\|_F \ge \frac{1}{\|T_0^{-1}\|} \|x\|_E.$$

  Áp dụng bất đẳng thức tam giác ngược cho $Tx = T_0 x - (T_0 - T)x$, với mọi $x \in E$ ta thu được:

  $$\|Tx\|_F \ge \|T_0 x\|_F - \|(T_0 - T)x\|_F \ge \frac{1}{\|T_0^{-1}\|} \|x\|_E - \|T_0 - T\| \cdot \|x\|_E = \left(\frac{1}{\|T_0^{-1}\|} - \|T_0 - T\|\right) \|x\|_E.$$

  Đặt $m = \frac{1}{\|T_0^{-1}\|} - \|T_0 - T\| > 0$. Với mọi $y \in F$, đặt $x = T^{-1}y \in E$ (tức $Tx = y$), thay vào bất đẳng thức trên ta được:

  $$\|y\|_F \ge m \|T^{-1}y\|_E \implies \|T^{-1}y\|_E \le \frac{1}{m} \|y\|_F, \quad \forall y \in F.$$

  Do đó $T^{-1}$ là toán tử tuyến tính bị chặn từ $F$ vào $E$, suy ra $T^{-1} \in \mathcal{L}(F, E)$.

  Từ Bước 1 và Bước 2 suy ra $T$ khả nghịch trong $\mathcal{L}(E, F)$ (tức $T \in A$). Vì $T \in B(T_0, r)$ tùy ý nên $B(T_0, r) \subset A$. Do $T_0 \in A$ tùy ý, mọi điểm của $A$ đều là điểm trong, nên $A$ là tập mở trong $\mathcal{L}(E, F)$.
