# Đáp Án Chi Tiết — Kỳ 20251 (Đề 1 & Đề 2) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20251.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20251 (`GTH_CK_20251.pdf`)

### Câu 1 (3 điểm)

#### 1. Đề bài
Cho không gian tuyến tính định chuẩn $(X, \|\cdot\|)$ với khoảng cách liên kết $d(x, y) = \|x - y\|$.

a) Cho $I$ là tập chỉ số tùy ý và họ các tập hợp $\{A_k\}_{k \in I} \subset X$ sao cho $A_k$ là tập mở với mọi $k \in I$. Chứng minh rằng $\bigcup_{k \in I} A_k$ là tập mở.

b) Cho $x \in X$. Xét các tập hợp $A = \{y \in X \mid \|y - x\| < 2\}$ và $B = \{y \in X \mid \|y - x\| \le 2\}$. Chứng minh rằng $\overline{A} = B$.

#### 2. Kiến thức sử dụng
- **Metric liên kết với chuẩn (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1):** Mỗi không gian tuyến tính định chuẩn $(X, \|\cdot\|)$ là một không gian metric $(X, d)$ với khoảng cách cảm sinh $d(x, y) = \|x - y\|$.
- **Hình cầu mở, điểm trong và tập mở (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3; Knowledge Map mục 7, 9, 10, 11):**
  - Hình cầu mở tâm $y$ bán kính $r > 0$ là $B(y, r) = \{z \in X \mid d(y, z) < r\} = \{z \in X \mid \|z - y\| < r\}$.
  - Tập $U \subset X$ được gọi là *tập mở* nếu mọi điểm của $U$ đều là điểm trong, tức là với mọi $y \in U$, tồn tại $\varepsilon > 0$ sao cho $B(y, \varepsilon) \subset U$.
- **Tập đóng, điểm dính và bao đóng (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3–1.4; Knowledge Map mục 13, 14, 16, 17):**
  - Tập $F \subset X$ là *tập đóng* khi và chỉ khi với mọi dãy $\{y_n\} \subset F$ thỏa mãn $y_n \to y$ trong $(X, d)$, ta đều có $y \in F$.
  - Điểm $y \in X$ là *điểm dính* của $A$ (tức $y \in \overline{A}$) khi và chỉ khi tồn tại dãy $\{y_n\} \subset A$ hội tụ đến $y$ trong $(X, d)$.
  - Bao đóng $\overline{A}$ là tập đóng nhỏ nhất chứa $A$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Dùng trực tiếp định nghĩa điểm trong và tập mở. Lưu ý kiểm tra riêng trường hợp hợp rỗng ($\bigcup_{k \in I} A_k = \emptyset$, chẳng hạn khi $I = \emptyset$ hoặc mọi $A_k = \emptyset$) để bài làm chặt chẽ tuyệt đối.
- **Ý (b):** Chứng minh hai bao hàm thức $\overline{A} \subset B$ và $B \subset \overline{A}$:
  - Chiều $\overline{A} \subset B$: chỉ ra $A \subset B$ và chứng minh $B$ là tập đóng (sử dụng tính chất dãy hội tụ và bất đẳng thức tam giác của chuẩn), rồi dùng tính cực tiểu của bao đóng $\overline{A}$.
  - Chiều $B \subset \overline{A}$: với điểm nằm trên biên cầu $\|y - x\| = 2$, phải tận dụng cấu trúc **tuyến tính định chuẩn** của $X$ để dựng dãy $y_n = x + \left(1 - \frac{1}{n}\right)(y - x) \in A$ tiến về $y$ (chú ý trong không gian metric tổng quát không có cấu trúc tuyến tính thì khẳng định $\overline{B(x, r)} = \overline{B}(x, r)$ nói chung không đúng).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $\bigcup_{k \in I} A_k$ là tập mở:**

Đặt $G = \bigcup_{k \in I} A_k$.

- **Trường hợp 1:** Nếu $G = \emptyset$ (tức là $I = \emptyset$ hoặc $A_k = \emptyset$ với mọi $k \in I$), thì theo định nghĩa tập mở, mệnh đề "với mọi $y \in G$, tồn tại $\varepsilon > 0$ sao cho $B(y, \varepsilon) \subset G$" đúng một cách tầm thường vì $G$ không có phần tử nào. Do đó $G = \emptyset$ là tập mở.
- **Trường hợp 2:** Nếu $G \neq \emptyset$. Lấy một điểm $y \in G$ tùy ý.
  Khi đó, theo định nghĩa hợp của họ tập hợp, tồn tại ít nhất một chỉ số $k_0 \in I$ sao cho $y \in A_{k_0}$.
  Vì $A_{k_0}$ là tập mở trong không gian metric $(X, d)$, nên $y$ là điểm trong của $A_{k_0}$, tức là tồn tại số thực $\varepsilon > 0$ sao cho:

  $$B(y, \varepsilon) = \{z \in X \mid \|z - y\| < \varepsilon\} \subset A_{k_0}.$$

  Mà $A_{k_0} \subset \bigcup_{k \in I} A_k = G$, nên từ hai bao hàm thức trên suy ra:

  $$B(y, \varepsilon) \subset G.$$

  Như vậy, mọi điểm $y \in G$ đều là điểm trong của $G$.

Vậy $G = \bigcup_{k \in I} A_k$ là tập mở trong $(X, d)$.

**b) Chứng minh $\overline{A} = B$:**

Ta chứng minh $\overline{A} = B$ bằng cách chứng minh hai bao hàm thức $\overline{A} \subset B$ và $B \subset \overline{A}$.

- **Bước 1: Chứng minh $\overline{A} \subset B$.**
  Với mọi $y \in A$, ta có $\|y - x\| < 2 \implies \|y - x\| \le 2$, do đó $A \subset B$.
  Tiếp theo, ta chứng minh $B$ là tập đóng trong $(X, d)$ bằng đặc trưng dãy hội tụ. Lấy một dãy $\{y_n\}_{n=1}^\infty \subset B$ bất kỳ sao cho $y_n \to y$ trong $(X, d)$ khi $n \to \infty$, nghĩa là $\lim_{n \to \infty} \|y_n - y\| = 0$.
  Vì $y_n \in B$ nên $\|y_n - x\| \le 2$ với mọi $n \ge 1$. Áp dụng bất đẳng thức tam giác của chuẩn, với mọi $n \ge 1$ ta có:

  $$0 \le \|y - x\| = \|(y - y_n) + (y_n - x)\| \le \|y - y_n\| + \|y_n - x\| \le \|y_n - y\| + 2.$$

  Cho $n \to \infty$ và sử dụng $\lim_{n \to \infty} \|y_n - y\| = 0$, ta thu được:

  $$\|y - x\| \le 2 \implies y \in B.$$

  Do đó $B$ là tập đóng chứa $A$. Vì $\overline{A}$ là tập đóng nhỏ nhất chứa $A$, suy ra:

  $$\overline{A} \subset B.$$

- **Bước 2: Chứng minh $B \subset \overline{A}$.**
  Lấy một phần tử $y \in B$ tùy ý. Khi đó $\|y - x\| \le 2$. Ta xét hai trường hợp:
  - *Trường hợp 1:* Nếu $\|y - x\| < 2$ thì $y \in A$. Vì $A \subset \overline{A}$ nên $y \in \overline{A}$.
  - *Trường hợp 2:* Nếu $\|y - x\| = 2$. Với mỗi số nguyên dương $n \ge 1$, xét điểm $y_n \in X$ xác định bởi:

    $$y_n = x + \left(1 - \frac{1}{n}\right)(y - x).$$

    Ta kiểm tra $y_n \in A$ với mọi $n \ge 1$:

    $$\|y_n - x\| = \left\|\left(1 - \frac{1}{n}\right)(y - x)\right\| = \left|1 - \frac{1}{n}\right| \|y - x\| = 2\left(1 - \frac{1}{n}\right) < 2,$$

    nên $y_n \in A$ với mọi $n \ge 1$.
    Hơn nữa, khoảng cách từ $y_n$ đến $y$ là:

    $$d(y_n, y) = \|y_n - y\| = \left\|x + \left(1 - \frac{1}{n}\right)(y - x) - y\right\| = \left\|-\frac{1}{n}(y - x)\right\| = \frac{1}{n}\|y - x\| = \frac{2}{n}.$$

    Do $\lim_{n \to \infty} \frac{2}{n} = 0$, ta có $\lim_{n \to \infty} d(y_n, y) = 0$, tức là dãy $\{y_n\}_{n=1}^\infty \subset A$ hội tụ đến $y$ trong $(X, d)$. Theo đặc trưng điểm dính theo dãy hội tụ, $y$ là điểm dính của $A$, suy ra $y \in \overline{A}$.

  Từ cả hai trường hợp, mọi $y \in B$ đều thuộc $\overline{A}$, nghĩa là $B \subset \overline{A}$.

Kết hợp hai bước trên, ta kết luận $\overline{A} = B$.

---

### Câu 2 (2 điểm)

#### 1. Đề bài
Phát biểu và chứng minh định lý Banach về điểm bất động của ánh xạ co.

#### 2. Kiến thức sử dụng
- **Ánh xạ co và điểm bất động (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 4.2, trang 69–70; Knowledge Map mục 51, 52):**
  - Định nghĩa ánh xạ co trên không gian metric $(X, d)$: $T : X \to X$ có hằng số co $\theta \in (0, 1)$ (tổng quát $\theta \in [0, 1)$) sao cho $d(Tx_1, Tx_2) \le \theta d(x_1, x_2)$ với mọi $x_1, x_2 \in X$.
  - Dãy Cauchy, không gian metric đầy đủ, tính liên tục của ánh xạ co và tính duy nhất của giới hạn trong không gian metric.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phát biểu đầy đủ:** Phải nêu rõ định nghĩa ánh xạ co (hoặc ghi rõ giả thiết $d(Tx, Ty) \le \theta d(x, y)$ với $0 < \theta < 1$), giả thiết $(X, d)$ là không gian metric **đầy đủ** (khác rỗng) và kết luận tồn tại **duy nhất** điểm bất động $x^* \in X$ ($Tx^* = x^*$).
- **Chứng minh chuẩn $4$ bước theo bài giảng HUST:**
  1. Lấy $x_0 \in X$ tùy ý, xây dựng dãy lặp $x_1 = Tx_0$, $x_{n+1} = Tx_n$ ($n \ge 1$) và chứng minh $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$.
  2. Dùng bất đẳng thức tam giác và tổng cấp số nhân để chứng minh $\{x_n\}$ là dãy Cauchy.
  3. Dùng tính đầy đủ của $X$ để suy ra $x_n \to x^* \in X$, dùng tính liên tục của $T$ để qua giới hạn $x_{n+1} = Tx_n$ thu được $x^* = Tx^*$.
  4. Chứng minh tính duy nhất bằng phản chứng / đánh giá $d(x^*, \tilde{x}) \le \theta d(x^*, \tilde{x})$.
- **Lỗi dễ mất điểm:** Quên nêu điều kiện không gian đầy đủ trong phát biểu; hoặc quên giải thích vì sao từ $x_{n+1} = Tx_n$ lại suy ra $x^* = Tx^*$ khi cho $n \to \infty$ (phải chỉ rõ $T$ liên tục).

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu định lý (Nguyên lý điểm bất động Banach):**

Cho $(X, d)$ là một không gian metric đầy đủ (với $X \neq \emptyset$). Giả sử ánh xạ $T : X \to X$ là một **ánh xạ co**, tức là tồn tại hằng số $\theta \in (0, 1)$ (tổng quát $\theta \in [0, 1)$) sao cho:

$$d(Tx_1, Tx_2) \le \theta \, d(x_1, x_2), \quad \forall x_1, x_2 \in X.$$

Khi đó, $T$ có **một điểm bất động duy nhất** trong $X$, tức là tồn tại duy nhất một phần tử $x^* \in X$ sao cho $Tx^* = x^*$.

**2. Chứng minh:**

*(Trường hợp $\theta = 0$ thì $d(Tx_1, Tx_2) = 0$ với mọi $x_1, x_2 \in X$, nên $T$ là ánh xạ hằng $Tx \equiv c$, khi đó $c$ hiển nhiên là điểm bất động duy nhất của $T$. Dưới đây ta trình bày cho $0 < \theta < 1$, lập luận vẫn hoàn toàn đúng cho $\theta = 0$ với quy ước $0^0 = 1$).*

- **Bước 1: Xây dựng dãy lặp và ước lượng khoảng cách giữa hai số hạng liên tiếp.**
  Vì $X \neq \emptyset$, ta chọn một điểm $x_0 \in X$ tùy ý. Xây dựng dãy $\{x_n\}_{n=0}^\infty \subset X$ bằng quy nạp như sau:

  $$x_1 = Tx_0, \quad x_{n+1} = Tx_n \quad (\forall n \ge 1).$$

  Áp dụng tính chất ánh xạ co của $T$, với mọi $n \ge 1$ ta có:

  $$d(x_{n+1}, x_n) = d(Tx_n, Tx_{n-1}) \le \theta \, d(x_n, x_{n-1}).$$

  Bằng quy nạp theo $n$, ta thu được đánh giá:

  $$d(x_{n+1}, x_n) \le \theta \, d(x_n, x_{n-1}) \le \theta^2 d(x_{n-1}, x_{n-2}) \le \dots \le \theta^n d(x_1, x_0), \quad \forall n \ge 0.$$

- **Bước 2: Chứng minh $\{x_n\}$ là dãy Cauchy.**
  Lấy hai chỉ số nguyên $m > n \ge 0$ bất kỳ. Áp dụng bất đẳng thức tam giác liên tiếp và kết quả ở Bước 1, ta có:

  $$\begin{aligned}
  d(x_m, x_n) &\le d(x_m, x_{m-1}) + d(x_{m-1}, x_{m-2}) + \dots + d(x_{n+1}, x_n) \\
  &\le \left(\theta^{m-1} + \theta^{m-2} + \dots + \theta^n\right) d(x_1, x_0) \\
  &= \theta^n \left(1 + \theta + \dots + \theta^{m-n-1}\right) d(x_1, x_0) \\
  &< \frac{\theta^n}{1 - \theta} \, d(x_1, x_0) \quad (\text{vì } 0 < \theta < 1).
  \end{aligned}$$

  Vì $0 < \theta < 1$ nên $\lim_{n \to \infty} \theta^n = 0$, kéo theo $\lim_{n \to \infty} \frac{\theta^n}{1 - \theta} d(x_1, x_0) = 0$.
  Do đó, với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}$ sao cho với mọi $m > n \ge N_0$, ta có $d(x_m, x_n) < \varepsilon$ (và khi $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$).
  Vậy $\{x_n\}$ là một dãy Cauchy trong $(X, d)$.

- **Bước 3: Chứng minh sự tồn tại điểm bất động.**
  Vì không gian metric $(X, d)$ đầy đủ nên mọi dãy Cauchy trong $X$ đều hội tụ. Do đó tồn tại phần tử $x^* \in X$ sao cho:

  $$\lim_{n \to \infty} x_n = x^*.$$

  Mặt khác, $T$ là ánh xạ liên tục trên $X$ (thật vậy, với mọi $x, y \in X$, $0 \le d(Tx, Ty) \le \theta d(x, y) \le d(x, y)$; khi $x_n \to x^*$ thì $d(Tx_n, Tx^*) \le \theta d(x_n, x^*) \to 0$, nên $Tx_n \to Tx^*$).
  Xét đẳng thức $x_{n+1} = Tx_n$. Cho $n \to \infty$: vế trái $x_{n+1} \to x^*$, vế phải $Tx_n \to Tx^*$. Vì giới hạn của dãy hội tụ trong không gian metric là duy nhất, ta suy ra:

  $$Tx^* = x^*.$$

  Vậy $x^*$ là một điểm bất động của $T$.

- **Bước 4: Chứng minh tính duy nhất của điểm bất động.**
  Giả sử $\tilde{x} \in X$ cũng là một điểm bất động của $T$, tức là $T\tilde{x} = \tilde{x}$.
  Khi đó, sử dụng tính chất ánh xạ co của $T$, ta có:

  $$0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le \theta \, d(x^*, \tilde{x}).$$

  Chuyển vế, ta được:

  $$(1 - \theta) \, d(x^*, \tilde{x}) \le 0.$$

  Vì $0 < \theta < 1$ nên $1 - \theta > 0$, kết hợp với $d(x^*, \tilde{x}) \ge 0$, suy ra $d(x^*, \tilde{x}) = 0$, hay $x^* = \tilde{x}$.

Vậy $T$ có điểm bất động duy nhất trong $X$ (điều phải chứng minh).

---

### Câu 3 (2 điểm)

#### 1. Đề bài
Cho không gian tuyến tính định chuẩn

$$C[0, 2] = \{f : [0, 2] \to \mathbb{R} \mid f \text{ là hàm liên tục}\}$$

với chuẩn $\|f\|_\infty = \sup_{t \in [0, 2]} |f(t)|$, và xét ánh xạ $T : C[0, 2] \to \mathbb{R}$ xác định bởi công thức

$$T(f) = \int_0^2 f(t)\,dt \quad \text{với mọi } f \in C[0, 2].$$

a) Chứng minh rằng, $T$ là ánh xạ tuyến tính liên tục.

b) Tính chuẩn $\|T\|$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $C[a, b]$ và $\mathbb{R}$ (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1; Knowledge Map mục 105):** Không gian $C[0, 2]$ xét trên trường vô hướng $\mathbb{R}$ với chuẩn $\|f\|_\infty = \sup_{t \in [0, 2]} |f(t)|$; không gian đích $\mathbb{R}$ được trang bị chuẩn giá trị tuyệt đối $|\cdot|$.
- **Toán tử (phiếm hàm) tuyến tính liên tục (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, 6, Định lý 2, trang 20–24; Knowledge Map mục 114, 115, 117):**
  - $T : X \to \mathbb{R}$ là ánh xạ tuyến tính nếu $T(f + g) = T(f) + T(g)$ và $T(\alpha f) = \alpha T(f)$ với mọi $f, g \in X$ và $\alpha \in \mathbb{R}$.
  - Toán tử tuyến tính $T$ liên tục khi và chỉ khi nó bị chặn, tức tồn tại $K > 0$ sao cho $|T(f)| \le K\|f\|_\infty$ với mọi $f \in C[0, 2]$.
- **Chuẩn của toán tử tuyến tính liên tục (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 7, Định lý 3, trang 25; Knowledge Map mục 118, 119):**

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} = \sup_{\|f\|_\infty = 1} |T(f)|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Kiểm tra tính xác định tốt ($f$ liên tục trên $[0, 2]$ nên khả tích), chứng minh $2$ tiên đề của ánh xạ tuyến tính (trên trường $\mathbb{R}$), rồi đánh giá chặn trên $|T(f)| \le \int_0^2 |f(t)|\,dt \le 2\|f\|_\infty$ để kết luận $T$ bị chặn, suy ra liên tục.
- **Ý (b):** Thực hiện đủ $2$ bước đánh giá chuẩn:
  1. Từ bất đẳng thức $|T(f)| \le 2\|f\|_\infty$ ($\forall f \in C[0, 2]$), suy ra $\|T\| \le 2$.
  2. Chỉ ra một phần tử cụ thể $f_0 \in C[0, 2]$ khác $0$ đạt dấu bằng (ở đây chọn hàm hằng $f_0(t) = 1$ với mọi $t \in [0, 2]$) để suy ra $\|T\| \ge \frac{|T(f_0)|}{\|f_0\|_\infty} = 2$.
- **Lỗi dễ mất điểm:** Chỉ viết $|T(f)| \le 2\|f\|_\infty$ rồi kết luận ngay $\|T\| = 2$ mà không chỉ ra phần tử $f_0 \neq 0$ đạt chuẩn; hoặc quên chứng minh tính tuyến tính ở ý (a).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $T$ là ánh xạ tuyến tính liên tục:**

- **Tính xác định tốt:** Với mọi $f \in C[0, 2]$, vì $f$ liên tục trên đoạn đóng $[0, 2]$ nên $f$ khả tích trên $[0, 2]$, do đó $T(f) = \int_0^2 f(t)\,dt$ là một số thực xác định duy nhất.
- **Tính tuyến tính:** Lấy tùy ý $f, g \in C[0, 2]$ và $\alpha \in \mathbb{R}$. Theo tính chất tuyến tính của tích phân xác định, ta có:
  1. $T(f + g) = \int_0^2 (f(t) + g(t))\,dt = \int_0^2 f(t)\,dt + \int_0^2 g(t)\,dt = T(f) + T(g)$.
  2. $T(\alpha f) = \int_0^2 \alpha f(t)\,dt = \alpha \int_0^2 f(t)\,dt = \alpha T(f)$.

  Vậy $T : C[0, 2] \to \mathbb{R}$ là một ánh xạ tuyến tính (phiếm hàm tuyến tính trên $C[0, 2]$).
- **Tính bị chặn (liên tục):** Với mọi $f \in C[0, 2]$ và mọi $t \in [0, 2]$, ta luôn có $|f(t)| \le \sup_{s \in [0, 2]} |f(s)| = \|f\|_\infty$. Do đó:

  $$|T(f)| = \left|\int_0^2 f(t)\,dt\right| \le \int_0^2 |f(t)|\,dt \le \int_0^2 \|f\|_\infty \,dt = 2\|f\|_\infty.$$

  Như vậy tồn tại hằng số $K = 2 > 0$ sao cho $|T(f)| \le K\|f\|_\infty$ với mọi $f \in C[0, 2]$, tức là $T$ bị chặn.
  Vì toán tử tuyến tính là liên tục khi và chỉ khi nó bị chặn, nên $T$ là ánh xạ tuyến tính liên tục trên $C[0, 2]$.

**b) Tính chuẩn $\|T\|$:**

- **Đánh giá cận trên:** Từ ý (a), ta có $|T(f)| \le 2\|f\|_\infty$ với mọi $f \in C[0, 2]$. Do đó:

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} \le 2.$$

- **Đánh giá cận dưới:** Xét hàm hằng $f_0 : [0, 2] \to \mathbb{R}$ xác định bởi $f_0(t) = 1$ với mọi $t \in [0, 2]$.
  Rõ ràng $f_0$ liên tục trên $[0, 2]$ nên $f_0 \in C[0, 2]$, đồng thời:

  $$\|f_0\|_\infty = \sup_{t \in [0, 2]} |1| = 1 \neq 0,$$

  $$T(f_0) = \int_0^2 1\,dt = 2 \implies |T(f_0)| = 2.$$

  Theo định nghĩa chuẩn toán tử, ta có:

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} \ge \frac{|T(f_0)|}{\|f_0\|_\infty} = \frac{2}{1} = 2.$$

Từ hai bất đẳng thức $\|T\| \le 2$ và $\|T\| \ge 2$, ta kết luận:

$$\|T\| = 2.$$

---

### Câu 4 (1 điểm)

#### 1. Đề bài
Cho $H$ là không gian Hilbert. Cho dãy $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$. Xét tính hội tụ hay phân kỳ của chuỗi:

$$\sum_{n=1}^\infty \frac{(-1)^n}{\sqrt[6]{n}} e_n$$

#### 2. Kiến thức sử dụng
- **Hệ trực chuẩn và điều kiện hội tụ chuỗi theo hệ trực chuẩn trong không gian Hilbert (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 14–19; Knowledge Map mục 158, 159, 162):**
  - Dãy $\{e_n\}_{n=1}^\infty \subset H$ là hệ trực chuẩn nếu $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$ (tức $\langle e_i, e_j \rangle = 0$ khi $i \neq j$ và $\|e_i\| = 1$).
  - Không gian Hilbert $H$ đầy đủ đối với chuẩn cảm sinh $\|x\| = \sqrt{\langle x, x \rangle}$, nên một chuỗi $\sum_{n=1}^\infty x_n$ trong $H$ hội tụ khi và chỉ khi dãy tổng riêng $S_N = \sum_{n=1}^N x_n$ là dãy Cauchy trong $H$.
  - **Tiêu chuẩn hội tụ chuỗi trực chuẩn:** Với $\{e_n\}_{n=1}^\infty$ trực chuẩn trong $H$, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2 < \infty$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Chuỗi dạng $\sum_{n=1}^\infty c_n e_n$ với $\{e_n\}$ là dãy trực chuẩn trong không gian Hilbert $H$ (trường vô hướng có thể là $\mathbb{R}$ hoặc $\mathbb{C}$).
- **Hướng tư duy:** Thiết lập dãy tổng riêng $S_N = \sum_{n=1}^N c_n e_n$ với $c_n = \frac{(-1)^n}{\sqrt[6]{n}}$, tính bình phương chuẩn $\|S_m - S_k\|^2$ nhờ tính trực chuẩn (định lý Pythagore) để quy sự hội tụ trong $H$ về sự hội tụ của chuỗi số thực $\sum_{n=1}^\infty |c_n|^2 = \sum_{n=1}^\infty \frac{1}{n^{1/3}}$.
- **Cảnh báo bẫy sai lầm phổ biến:** Tuyệt đối **không** áp dụng tiêu chuẩn Leibniz cho chuỗi đan dấu của giải tích thực lên chuỗi vector $\sum \frac{(-1)^n}{\sqrt[6]{n}} e_n$, vì ở đây các vector $e_n$ trực chuẩn (nằm theo các phương vuông góc đôi một, khoảng cách $\left\|\frac{(-1)^n}{\sqrt[6]{n}} e_n\right\| = \frac{1}{\sqrt[6]{n}}$ không bị triệt tiêu lẫn nhau như số thực), nên hội tụ trong $H$ phụ thuộc vào bình phương hệ số $\sum |c_n|^2$, không phụ thuộc dấu $(-1)^n$.

#### 4. Lời giải chuẩn tự luận

Đặt $c_n = \frac{(-1)^n}{\sqrt[6]{n}} \in \mathbb{R}$ với mọi $n \ge 1$. Xét dãy tổng riêng $\{S_N\}_{N=1}^\infty \subset H$ của chuỗi đã cho:

$$S_N = \sum_{n=1}^N c_n e_n = \sum_{n=1}^N \frac{(-1)^n}{\sqrt[6]{n}} e_n.$$

Theo định nghĩa sự hội tụ của chuỗi trong không gian định chuẩn, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi dãy $\{S_N\}_{N=1}^\infty$ hội tụ trong $H$. Vì $H$ là không gian Hilbert nên $H$ đầy đủ đối với chuẩn cảm sinh từ tích vô hướng; do đó, $\{S_N\}_{N=1}^\infty$ hội tụ trong $H$ khi và chỉ khi $\{S_N\}_{N=1}^\infty$ là dãy Cauchy trong $H$.

Lấy hai chỉ số nguyên $m > k \ge 1$ tùy ý. Vì $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$, ta có $\langle e_n, e_j \rangle = 0$ với $n \neq j$ và $\langle e_n, e_n \rangle = \|e_n\|^2 = 1$ với mọi $n \ge 1$. Do đó (áp dụng cho cả trường hợp $H$ là không gian Hilbert thực hoặc phức):

$$\begin{aligned}
\|S_m - S_k\|^2 &= \left\|\sum_{n=k+1}^m c_n e_n\right\|^2 = \left\langle \sum_{n=k+1}^m c_n e_n, \sum_{j=k+1}^m c_j e_j \right\rangle \\
&= \sum_{n=k+1}^m \sum_{j=k+1}^m c_n \overline{c_j} \langle e_n, e_j \rangle \\
&= \sum_{n=k+1}^m |c_n|^2 = \sum_{n=k+1}^m \left|\frac{(-1)^n}{\sqrt[6]{n}}\right|^2 = \sum_{n=k+1}^m \frac{1}{n^{1/3}}.
\end{aligned}$$

Từ đẳng thức trên, $\{S_N\}_{N=1}^\infty$ là dãy Cauchy trong $H$ khi và chỉ khi chuỗi số dương $\sum_{n=1}^\infty \frac{1}{n^{1/3}}$ hội tụ.

Tuy nhiên, chuỗi số $\sum_{n=1}^\infty \frac{1}{n^{1/3}}$ là chuỗi $p$-Riemann $\sum_{n=1}^\infty \frac{1}{n^p}$ với $p = \frac{1}{3} \le 1$, nên chuỗi này **phân kỳ** (đến $+\infty$). Suy ra tồn tại $\varepsilon_0 > 0$ sao cho với mọi $N_0 \in \mathbb{N}$ đều tồn tại $m > k \ge N_0$ thỏa mãn $\|S_m - S_k\|^2 = \sum_{n=k+1}^m \frac{1}{n^{1/3}} \ge \varepsilon_0^2$, tức $\{S_N\}_{N=1}^\infty$ không phải là dãy Cauchy trong $H$.

Vậy chuỗi $\sum_{n=1}^\infty \frac{(-1)^n}{\sqrt[6]{n}} e_n$ **phân kỳ** trong không gian Hilbert $H$.

---

### Câu 5 (2 điểm)

#### 1. Đề bài
a) Cho không gian $\ell^2(\mathbb{R}) := \left\{\{x_n\}_{n=1}^\infty \subset \mathbb{R} \;\middle|\; \sum_{n=1}^\infty x_n^2 < \infty\right\}$ với tích vô hướng $\langle \{x_n\}, \{y_n\} \rangle = \sum_{n=1}^\infty x_n y_n$. Tìm toán tử liên hợp của toán tử $T : \ell^2(\mathbb{R}) \to \ell^2(\mathbb{R})$ với

$$T\{(x_1, x_2, x_3, x_4, \dots)\} = \{0, 6x_1, x_2, 6x_3, x_4, \dots\} \quad \forall \{x_1, x_2, x_3, x_4, \dots\} \in \ell^2(\mathbb{R}).$$

b) Cho $H$ là không gian Hilbert. Xét hai dãy $\{e_n\}_{n=1}^\infty$ và $\{u_n\}_{n=1}^\infty$ là hai dãy trực chuẩn trong $H$. Chứng minh rằng toán tử tuyến tính $S : H \to H$ với

$$Sx = \sum_{n=1}^\infty \frac{1}{n^2} \langle x, e_n \rangle u_n, \quad \forall x \in H$$

là toán tử compact.

#### 2. Kiến thức sử dụng
- **Toán tử liên hợp trên không gian Hilbert thực (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.1, trang 33–34; Knowledge Map mục 169, 170):**
  - Cho $T : H_1 \to H_2$ là toán tử tuyến tính liên tục giữa hai không gian Hilbert. Toán tử liên hợp $T^* : H_2 \to H_1$ tồn tại duy nhất và được xác định bởi đẳng thức:

    $$\langle Tx, y \rangle_{H_2} = \langle x, T^* y \rangle_{H_1}, \quad \forall x \in H_1, y \in H_2.$$

- **Toán tử compact, toán tử hữu hạn chiều và giới hạn theo chuẩn (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.2–3.3, trang 41–47, 55; Knowledge Map mục 174, 178, 179, 185):**
  - Toán tử tuyến tính bị chặn có ảnh hữu hạn chiều ($\dim(\operatorname{Im} A) < \infty$) là toán tử compact.
  - Nếu $\{S_m\}_{m=1}^\infty \subset \mathcal{L}(H, H)$ là dãy toán tử compact và $\lim_{m \to \infty} \|S - S_m\| = 0$ trong $\mathcal{L}(H, H)$, thì $S$ là toán tử compact.
  - Bất đẳng thức Bessel cho dãy trực chuẩn $\{e_n\}_{n=1}^\infty \subset H$: $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$ với mọi $x \in H$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):**
  - Xác định rõ không gian $\ell^2(\mathbb{R})$ là không gian Hilbert **thực** (trường vô hướng $\mathbb{R}$, không có liên hợp phức).
  - Kiểm tra $T$ là toán tử tuyến tính liên tục từ $\ell^2(\mathbb{R})$ vào chính nó ($T(\ell^2(\mathbb{R})) \subset \ell^2(\mathbb{R})$, $T$ tuyến tính và $\|Tx\| \le 6\|x\|$) để khẳng định $T^*$ tồn tại duy nhất.
  - Khai triển $\langle Tx, y \rangle$ (chú ý tính hội tụ tuyệt đối của chuỗi tích nhờ bất đẳng thức Cauchy–Schwarz để nhóm lại theo $x_n$), suy ra biểu thức của $T^* y$ và kiểm tra lại $T^* y \in \ell^2(\mathbb{R})$.
- **Ý (b):**
  - Không gian Hilbert $H$ xét tổng quát (đúng trên cả $\mathbb{R}$ và $\mathbb{C}$ với tích vô hướng tuyến tính theo biến thứ nhất $\langle \cdot, e_n \rangle$).
  - Kiểm tra chuỗi xác định $Sx$ hội tụ trong $H$ với mọi $x \in H$.
  - Xây dựng dãy tổng riêng $S_m x = \sum_{n=1}^m \frac{1}{n^2} \langle x, e_n \rangle u_n$, chứng minh $S_m$ tuyến tính, bị chặn và có ảnh hữu hạn chiều ($\operatorname{Im} S_m \subset \operatorname{span}\{u_1, \dots, u_m\}$) nên $S_m$ compact.
  - Đánh giá $\|S - S_m\| \le \frac{1}{(m+1)^2} \to 0$ thông qua bất đẳng thức Bessel và tính trực chuẩn của $\{u_n\}$, suy ra $S$ compact.

#### 4. Lời giải chuẩn tự luận

**a) Tìm toán tử liên hợp $T^*$ của $T$ trên không gian Hilbert thực $\ell^2(\mathbb{R})$:**

- **Bước 1: Kiểm tra $T$ là toán tử tuyến tính liên tục từ $\ell^2(\mathbb{R})$ vào $\ell^2(\mathbb{R})$.**
  Với mỗi $x = \{x_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$, đặt $Tx = \{z_n\}_{n=1}^\infty$, trong đó theo công thức đề bài:

  $$z_1 = 0, \quad z_{2k} = 6x_{2k-1}, \quad z_{2k+1} = x_{2k} \quad (\forall k \ge 1).$$

  Ta có:

  $$\sum_{n=1}^\infty z_n^2 = 0^2 + \sum_{k=1}^\infty (6x_{2k-1})^2 + \sum_{k=1}^\infty x_{2k}^2 = 36\sum_{k=1}^\infty x_{2k-1}^2 + \sum_{k=1}^\infty x_{2k}^2 \le 36\sum_{n=1}^\infty x_n^2 = 36\|x\|^2 < \infty.$$

  Suy ra $Tx \in \ell^2(\mathbb{R})$ với mọi $x \in \ell^2(\mathbb{R})$ và $\|Tx\| \le 6\|x\|$.
  Ngoài ra, với mọi $x = \{x_n\}_{n=1}^\infty, \, y = \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$ và $\alpha, \beta \in \mathbb{R}$, ta có:

  $$\begin{aligned}
  T(\alpha x + \beta y) &= \{0, 6(\alpha x_1 + \beta y_1), \alpha x_2 + \beta y_2, 6(\alpha x_3 + \beta y_3), \alpha x_4 + \beta y_4, \dots\} \\
  &= \alpha\{0, 6x_1, x_2, 6x_3, x_4, \dots\} + \beta\{0, 6y_1, y_2, 6y_3, y_4, \dots\} = \alpha Tx + \beta Ty.
  \end{aligned}$$

  Vậy $T$ là toán tử tuyến tính bị chặn (do đó liên tục) trên không gian Hilbert thực $\ell^2(\mathbb{R})$. Vì thế tồn tại duy nhất toán tử liên hợp $T^* : \ell^2(\mathbb{R}) \to \ell^2(\mathbb{R})$ thỏa mãn $\langle Tx, y \rangle = \langle x, T^* y \rangle$ với mọi $x, y \in \ell^2(\mathbb{R})$.

- **Bước 2: Xác định công thức của $T^*$.**
  Lấy tùy ý $x = \{x_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$ và $y = \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$.
  Vì $Tx \in \ell^2(\mathbb{R})$ và $y \in \ell^2(\mathbb{R})$, theo bất đẳng thức Cauchy–Schwarz, chuỗi tích vô hướng $\langle Tx, y \rangle = \sum_{n=1}^\infty z_n y_n$ hội tụ tuyệt đối:

  $$\sum_{n=1}^\infty |z_n y_n| \le \|Tx\|\,\|y\| < \infty.$$

  Do chuỗi hội tụ tuyệt đối, ta có thể tách và sắp xếp lại các số hạng như sau:

  $$\begin{aligned}
  \langle Tx, y \rangle &= 0 \cdot y_1 + 6x_1 y_2 + x_2 y_3 + 6x_3 y_4 + x_4 y_5 + \dots \\
  &= \sum_{k=1}^\infty 6x_{2k-1} y_{2k} + \sum_{k=1}^\infty x_{2k} y_{2k+1} \\
  &= x_1 (6y_2) + x_2 y_3 + x_3 (6y_4) + x_4 y_5 + \dots \\
  &= \sum_{n=1}^\infty x_n w_n,
  \end{aligned}$$

  trong đó dãy $w = \{w_n\}_{n=1}^\infty$ được xác định bởi:

  $$w_{2k-1} = 6y_{2k}, \quad w_{2k} = y_{2k+1} \quad (\forall k \ge 1),$$

  tức là $w = \{6y_2, y_3, 6y_4, y_5, \dots\}$.
  Ta kiểm tra $w \in \ell^2(\mathbb{R})$:

  $$\sum_{n=1}^\infty w_n^2 = \sum_{k=1}^\infty (6y_{2k})^2 + \sum_{k=1}^\infty y_{2k+1}^2 = 36\sum_{k=1}^\infty y_{2k}^2 + \sum_{k=1}^\infty y_{2k+1}^2 \le 36\sum_{n=1}^\infty y_n^2 < \infty.$$

  Như vậy $w \in \ell^2(\mathbb{R})$ và $\langle Tx, y \rangle = \langle x, w \rangle$ với mọi $x, y \in \ell^2(\mathbb{R})$.

  Theo định nghĩa và tính duy nhất của toán tử liên hợp $T^*$, ta thu được $T^* y = w$ với mọi $y \in \ell^2(\mathbb{R})$, nghĩa là:

  $$T^*\{(y_1, y_2, y_3, y_4, y_5, \dots)\} = \{6y_2, y_3, 6y_4, y_5, \dots\}, \quad \forall \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$$

  (hay viết theo tọa độ: $(T^*y)_{2k-1} = 6y_{2k}$ và $(T^*y)_{2k} = y_{2k+1}$ với mọi $k \ge 1$).

**b) Chứng minh $S$ là toán tử compact:**

- **Bước 1: Kiểm tra $S$ xác định tốt trên $H$.**
  Với mỗi $x \in H$, theo bất đẳng thức Cauchy–Schwarz và giả thiết $\|e_n\| = 1$, ta có $|\langle x, e_n \rangle| \le \|x\|\,\|e_n\| = \|x\|$ với mọi $n \ge 1$.
  Do đó:

  $$\sum_{n=1}^\infty \left|\frac{1}{n^2} \langle x, e_n \rangle\right|^2 = \sum_{n=1}^\infty \frac{|\langle x, e_n \rangle|^2}{n^4} \le \|x\|^2 \sum_{n=1}^\infty \frac{1}{n^4} < \infty$$

  (vì chuỗi $\sum_{n=1}^\infty \frac{1}{n^4}$ hội tụ với $p = 4 > 1$).
  Vì $\{u_n\}_{n=1}^\infty$ là hệ trực chuẩn trong không gian Hilbert $H$, điều kiện trên bảo đảm chuỗi $\sum_{n=1}^\infty \frac{1}{n^2}\langle x, e_n \rangle u_n$ hội tụ trong $H$. Vậy $Sx \in H$ xác định tốt với mọi $x \in H$.

- **Bước 2: Xây dựng dãy toán tử hữu hạn chiều $S_m$.**
  Với mỗi số nguyên dương $m \ge 1$, xét toán tử $S_m : H \to H$ xác định bởi:

  $$S_m x = \sum_{n=1}^m \frac{1}{n^2} \langle x, e_n \rangle u_n, \quad \forall x \in H.$$

  1. *Tính tuyến tính:* Vì đề bài cho $S$ là toán tử tuyến tính theo $x$, tích vô hướng $\langle \cdot, e_n \rangle$ tuyến tính theo biến thứ nhất, nên với mọi $x, y \in H$ và mọi vô hướng $\alpha, \beta$:

     $$S_m(\alpha x + \beta y) = \sum_{n=1}^m \frac{1}{n^2}\langle \alpha x + \beta y, e_n \rangle u_n = \alpha \sum_{n=1}^m \frac{1}{n^2}\langle x, e_n \rangle u_n + \beta \sum_{n=1}^m \frac{1}{n^2}\langle y, e_n \rangle u_n = \alpha S_m x + \beta S_m y.$$

  2. *Tính bị chặn (liên tục):* Vì $\{u_n\}_{n=1}^\infty$ trực chuẩn và $|\langle x, e_n \rangle| \le \|x\|$, với mọi $x \in H$:

     $$\|S_m x\|^2 = \sum_{n=1}^m \frac{|\langle x, e_n \rangle|^2}{n^4} \le \left(\sum_{n=1}^m \frac{1}{n^4}\right)\|x\|^2 \implies \|S_m x\| \le \left(\sum_{n=1}^m \frac{1}{n^4}\right)^{1/2}\|x\|.$$

     Do đó $S_m \in \mathcal{L}(H, H)$.
  3. *Ảnh hữu hạn chiều:* Với mọi $x \in H$, $S_m x$ là tổ hợp tuyến tính của $u_1, u_2, \dots, u_m$, nên $\operatorname{Im} S_m \subset \operatorname{span}\{u_1, u_2, \dots, u_m\}$, suy ra $\dim(\operatorname{Im} S_m) \le m < \infty$.

  Vì $S_m$ là toán tử tuyến tính bị chặn có ảnh hữu hạn chiều trên không gian Hilbert (cũng là không gian Banach) $H$, nên $S_m$ là **toán tử compact** với mọi $m \ge 1$.

- **Bước 3: Chứng minh $S_m \to S$ theo chuẩn toán tử trong $\mathcal{L}(H, H)$.**
  Với mọi $x \in H$, hiệu $(S - S_m)x$ được biểu diễn bởi chuỗi hội tụ trong $H$:

  $$(S - S_m)x = Sx - S_m x = \sum_{n=m+1}^\infty \frac{1}{n^2}\langle x, e_n \rangle u_n = \lim_{K \to \infty} \sum_{n=m+1}^K \frac{1}{n^2}\langle x, e_n \rangle u_n.$$

  Nhờ tính liên tục của chuẩn và tính trực chuẩn của $\{u_n\}_{n=1}^\infty$, với mọi $K > m$ ta có $\left\|\sum_{n=m+1}^K \frac{1}{n^2}\langle x, e_n \rangle u_n\right\|^2 = \sum_{n=m+1}^K \frac{|\langle x, e_n \rangle|^2}{n^4}$. Cho $K \to \infty$, ta được:

  $$\|(S - S_m)x\|^2 = \sum_{n=m+1}^\infty \frac{|\langle x, e_n \rangle|^2}{n^4}.$$

  Vì với mọi $n \ge m + 1$ ta có $\frac{1}{n^4} \le \frac{1}{(m+1)^4}$, kết hợp với bất đẳng thức Bessel $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$ cho dãy trực chuẩn $\{e_n\}_{n=1}^\infty$, ta thu được:

  $$\|(S - S_m)x\|^2 \le \frac{1}{(m+1)^4} \sum_{n=m+1}^\infty |\langle x, e_n \rangle|^2 \le \frac{1}{(m+1)^4} \sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \frac{1}{(m+1)^4}\|x\|^2.$$

  Lấy căn bậc hai hai vế, ta có với mọi $x \in H$:

  $$\|(S - S_m)x\| \le \frac{1}{(m+1)^2}\|x\|.$$

  Điều này chứng tỏ $S - S_m \in \mathcal{L}(H, H)$ (kéo theo $S = S_m + (S - S_m) \in \mathcal{L}(H, H)$) và:

  $$\|S - S_m\| = \sup_{x \neq 0} \frac{\|(S - S_m)x\|}{\|x\|} \le \frac{1}{(m+1)^2} \xrightarrow{m \to \infty} 0.$$

  Vậy $S_m \to S$ theo chuẩn toán tử trong $\mathcal{L}(H, H)$.

Vì mỗi $S_m$ là toán tử compact và giới hạn theo chuẩn toán tử của một dãy toán tử compact là toán tử compact, suy ra $S$ là toán tử compact.

---

## Đề 2 — Kỳ 20251 (`GTH_CK_20251.pdf`)

### Câu 1 (3 điểm)

#### 1. Đề bài
Cho không gian tuyến tính định chuẩn $(X, \|\cdot\|)$ với khoảng cách liên kết $d(x, y) = \|x - y\|$.

a) Cho $I$ là tập chỉ số tùy ý và họ các tập hợp $\{A_k\}_{k \in I} \subset X$ sao cho $A_k$ là tập đóng với mọi $k \in I$. Chứng minh rằng $\bigcap_{k \in I} A_k$ là tập đóng.

b) Cho $x \in X$. Xét các tập hợp $A = \{y \in X \mid \|y - x\| < 4\}$ và $B = \{y \in X \mid \|y - x\| \le 4\}$. Chứng minh rằng $\overline{A} = B$.

#### 2. Kiến thức sử dụng
- **Metric liên kết với chuẩn (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1):** Không gian tuyến tính định chuẩn $(X, \|\cdot\|)$ là không gian metric $(X, d)$ với $d(x, y) = \|x - y\|$.
- **Tập mở, tập đóng và luật De Morgan (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3, trang 14–16; Knowledge Map mục 9, 11):**
  - Tập $F \subset X$ là *tập đóng* nếu phần bù $X \setminus F$ là tập mở.
  - Hợp bất kỳ các tập mở là tập mở.
  - Công thức De Morgan: $X \setminus \bigcap_{k \in I} A_k = \bigcup_{k \in I} (X \setminus A_k)$.
- **Đặc trưng tập đóng, điểm dính và bao đóng qua dãy hội tụ (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 1.4, trang 20–24; Knowledge Map mục 13, 14, 16, 17):**
  - Tập $F \subset X$ là tập đóng khi và chỉ khi với mọi dãy $\{y_n\} \subset F$ thỏa mãn $y_n \to y$ trong $(X, d)$, ta đều có $y \in F$.
  - $y \in \overline{A}$ khi và chỉ khi tồn tại dãy $\{y_n\} \subset A$ hội tụ đến $y$ trong $(X, d)$.
  - Bao đóng $\overline{A}$ là tập đóng nhỏ nhất chứa $A$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Có thể dùng hai cách đều rất chuẩn:
  - *Cách 1 (theo định nghĩa phần bù mở và luật De Morgan):* Chuyển giao các tập đóng thành phần bù là hợp các tập mở; tuy nhiên phải chứng minh đầy đủ bước "hợp bất kỳ các tập mở là tập mở" chứ không viện dẫn vòng tròn.
  - *Cách 2 (theo đặc trưng tập đóng bằng dãy hội tụ):* Nếu $\{y_n\} \subset \bigcap_{k \in I} A_k$ và $y_n \to y$, thì với mỗi $k \in I$, $\{y_n\} \subset A_k$ đóng nên $y \in A_k$, suy ra $y \in \bigcap_{k \in I} A_k$. Cả hai cách đều ngắn gọn; trình bày Cách 1 đầy đủ (kèm chứng minh hợp tùy ý tập mở là mở, và xét cả trường hợp giao rỗng hoặc $I = \emptyset$ thì $\bigcap_{k \in \emptyset} A_k = X$ đóng) sẽ bám sát định nghĩa gốc trên slide trang 14–16.
- **Ý (b):** Chứng minh hai chiều $\overline{A} \subset B$ và $B \subset \overline{A}$, trong đó chiều $B \subset \overline{A}$ sử dụng cấu trúc tuyến tính định chuẩn của $X$ để dựng dãy $y_n = x + \left(1 - \frac{1}{n}\right)(y - x) \in A$ hội tụ tới $y$ khi $\|y - x\| = 4$.

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $\bigcap_{k \in I} A_k$ là tập đóng:**

Đặt $F = \bigcap_{k \in I} A_k$. Nếu $I = \emptyset$ thì theo quy ước giao rỗng trong $X$, $F = X$ có phần bù $X \setminus X = \emptyset$ là tập mở, nên $F$ đóng. Xét trường hợp $I \neq \emptyset$:

Với mọi $k \in I$, vì $A_k$ là tập đóng trong $(X, d)$ nên theo định nghĩa tập đóng, phần bù $G_k := X \setminus A_k$ là một tập mở trong $(X, d)$.

Theo công thức De Morgan, phần bù của $F$ trong $X$ là:

$$X \setminus F = X \setminus \left(\bigcap_{k \in I} A_k\right) = \bigcup_{k \in I} (X \setminus A_k) = \bigcup_{k \in I} G_k.$$

Ta chứng minh $G := \bigcup_{k \in I} G_k$ là tập mở trong $(X, d)$:
- Nếu $G = \emptyset$ (tức $G_k = \emptyset$ với mọi $k \in I$), thì $G$ hiển nhiên là tập mở (vì điều kiện mọi điểm thuộc $G$ đều là điểm trong đúng một cách tầm thường).
- Nếu $G \neq \emptyset$, lấy tùy ý một điểm $y \in G$. Khi đó tồn tại $k_0 \in I$ sao cho $y \in G_{k_0}$. Vì $G_{k_0}$ là tập mở nên tồn tại $\varepsilon > 0$ sao cho hình cầu mở $B(y, \varepsilon) = \{z \in X \mid \|z - y\| < \varepsilon\} \subset G_{k_0}$. Vì $G_{k_0} \subset \bigcup_{k \in I} G_k = G$, ta suy ra $B(y, \varepsilon) \subset G$. Như vậy mọi điểm $y \in G$ đều là điểm trong của $G$, nên $G = X \setminus F$ là tập mở.

Vì phần bù $X \setminus F$ là tập mở trong $(X, d)$, theo định nghĩa, $F = \bigcap_{k \in I} A_k$ là tập đóng.

**b) Chứng minh $\overline{A} = B$:**

Ta chứng minh $\overline{A} = B$ thông qua hai bao hàm thức $\overline{A} \subset B$ và $B \subset \overline{A}$.

- **Bước 1: Chứng minh $\overline{A} \subset B$.**
  Với mọi $y \in A$, ta có $\|y - x\| < 4 \implies \|y - x\| \le 4$, suy ra $A \subset B$.
  Ta chứng minh $B$ là tập đóng trong $(X, d)$. Lấy một dãy $\{y_n\}_{n=1}^\infty \subset B$ bất kỳ sao cho $y_n \to y \in X$ trong $(X, d)$, nghĩa là $\lim_{n \to \infty} \|y_n - y\| = 0$.
  Vì $y_n \in B$ nên $\|y_n - x\| \le 4$ với mọi $n \ge 1$. Theo bất đẳng thức tam giác của chuẩn, với mọi $n \ge 1$ ta có:

  $$0 \le \|y - x\| = \|(y - y_n) + (y_n - x)\| \le \|y - y_n\| + \|y_n - x\| \le \|y_n - y\| + 4.$$

  Cho $n \to \infty$ và sử dụng $\lim_{n \to \infty} \|y_n - y\| = 0$, ta thu được:

  $$\|y - x\| \le 4 \implies y \in B.$$

  Do đó $B$ là tập đóng trong $(X, d)$ và chứa $A$. Vì $\overline{A}$ là tập đóng nhỏ nhất chứa $A$, ta có:

  $$\overline{A} \subset B.$$

- **Bước 2: Chứng minh $B \subset \overline{A}$.**
  Lấy một phần tử $y \in B$ tùy ý, khi đó $\|y - x\| \le 4$. Xét hai trường hợp:
  - *Trường hợp 1:* Nếu $\|y - x\| < 4$ thì $y \in A \subset \overline{A}$.
  - *Trường hợp 2:* Nếu $\|y - x\| = 4$. Với mỗi $n \ge 1$, xét dãy phần tử $\{y_n\}_{n=1}^\infty \subset X$ xác định bởi:

    $$y_n = x + \left(1 - \frac{1}{n}\right)(y - x).$$

    Với mọi $n \ge 1$, ta có:

    $$\|y_n - x\| = \left\|\left(1 - \frac{1}{n}\right)(y - x)\right\| = \left(1 - \frac{1}{n}\right)\|y - x\| = 4\left(1 - \frac{1}{n}\right) < 4,$$

    nên $y_n \in A$ với mọi $n \ge 1$.
    Đồng thời, khoảng cách từ $y_n$ đến $y$ là:

    $$d(y_n, y) = \|y_n - y\| = \left\|x + \left(1 - \frac{1}{n}\right)(y - x) - y\right\| = \left\|-\frac{1}{n}(y - x)\right\| = \frac{1}{n}\|y - x\| = \frac{4}{n} \xrightarrow{n \to \infty} 0.$$

    Như vậy dãy $\{y_n\}_{n=1}^\infty \subset A$ hội tụ đến $y$ trong $(X, d)$, suy ra $y$ là điểm dính của $A$, tức $y \in \overline{A}$.

  Từ cả hai trường hợp, mọi $y \in B$ đều thuộc $\overline{A}$, nghĩa là $B \subset \overline{A}$.

Kết hợp hai bước trên, ta kết luận $\overline{A} = B$.

---

### Câu 2 (2 điểm)

#### 1. Đề bài
Phát biểu và chứng minh định lý Banach về điểm bất động của ánh xạ co.

#### 2. Kiến thức sử dụng
- **Ánh xạ co và điểm bất động (Chương 1 — `Tuan_1-5_Khong_gian_metric.pdf`, mục 4.2, trang 69–70; Knowledge Map mục 51, 52):**
  - Định nghĩa ánh xạ co trên không gian metric $(X, d)$: ánh xạ $T : X \to X$ gọi là co nếu tồn tại $\theta \in (0, 1)$ (tổng quát $\theta \in [0, 1)$) sao cho $d(Tx_1, Tx_2) \le \theta d(x_1, x_2)$ với mọi $x_1, x_2 \in X$.
  - Dãy Cauchy, không gian metric đầy đủ, tính liên tục của ánh xạ co và tính duy nhất của giới hạn.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phát biểu đầy đủ:** Nêu rõ điều kiện không gian metric $(X, d)$ đầy đủ ($X \neq \emptyset$), điều kiện ánh xạ co $d(Tx_1, Tx_2) \le \theta d(x_1, x_2)$ với $0 < \theta < 1$, và kết luận tồn tại duy nhất điểm bất động $x^* \in X$ ($Tx^* = x^*$).
- **Chứng minh đầy đủ $4$ bước:** Dựng dãy lặp $x_{n+1} = Tx_n$; ước lượng $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$ và chứng minh $\{x_n\}$ là dãy Cauchy; dùng tính đầy đủ của $X$ và tính liên tục của $T$ để suy ra $Tx^* = x^*$; chứng minh tính duy nhất của điểm bất động.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu định lý (Nguyên lý điểm bất động Banach):**

Cho $(X, d)$ là một không gian metric đầy đủ ($X \neq \emptyset$) và $T : X \to X$ là một **ánh xạ co**, tức là tồn tại hằng số $\theta \in (0, 1)$ (tổng quát $\theta \in [0, 1)$) sao cho:

$$d(Tx_1, Tx_2) \le \theta \, d(x_1, x_2), \quad \forall x_1, x_2 \in X.$$

Khi đó, $T$ có **một điểm bất động duy nhất** trong $X$, nghĩa là tồn tại duy nhất $x^* \in X$ thỏa mãn $Tx^* = x^*$.

**2. Chứng minh:**

*(Nếu $\theta = 0$ thì $d(Tx_1, Tx_2) = 0$ với mọi $x_1, x_2 \in X$, tức $T$ là ánh xạ hằng $Tx \equiv c$, khi đó $c$ hiển nhiên là điểm bất động duy nhất của $T$. Dưới đây xét $0 < \theta < 1$).*

- **Bước 1: Xây dựng dãy lặp và đánh giá sai số liên tiếp.**
  Vì $X \neq \emptyset$, lấy một điểm $x_0 \in X$ bất kỳ. Xây dựng dãy $\{x_n\}_{n=0}^\infty \subset X$ theo công thức:

  $$x_1 = Tx_0, \quad x_{n+1} = Tx_n \quad (\forall n \ge 1).$$

  Sử dụng tính chất co của $T$, với mọi $n \ge 1$ ta có:

  $$d(x_{n+1}, x_n) = d(Tx_n, Tx_{n-1}) \le \theta \, d(x_n, x_{n-1}).$$

  Lặp lại bất đẳng thức trên $n$ lần bằng quy nạp, ta thu được:

  $$d(x_{n+1}, x_n) \le \theta \, d(x_n, x_{n-1}) \le \theta^2 d(x_{n-1}, x_{n-2}) \le \dots \le \theta^n d(x_1, x_0), \quad \forall n \ge 0.$$

- **Bước 2: Chứng minh $\{x_n\}$ là dãy Cauchy.**
  Với mọi hai số nguyên $m > n \ge 0$, áp dụng bất đẳng thức tam giác và ước lượng ở Bước 1, ta có:

  $$\begin{aligned}
  d(x_m, x_n) &\le d(x_m, x_{m-1}) + d(x_{m-1}, x_{m-2}) + \dots + d(x_{n+1}, x_n) \\
  &\le \left(\theta^{m-1} + \theta^{m-2} + \dots + \theta^n\right) d(x_1, x_0) \\
  &= \theta^n \left(1 + \theta + \dots + \theta^{m-n-1}\right) d(x_1, x_0) \\
  &< \frac{\theta^n}{1 - \theta} \, d(x_1, x_0) \quad (\text{do } 0 < \theta < 1).
  \end{aligned}$$

  Vì $0 < \theta < 1$, ta có $\lim_{n \to \infty} \theta^n = 0$, nên $\lim_{n \to \infty} \frac{\theta^n}{1 - \theta} d(x_1, x_0) = 0$.
  Do đó, với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}$ sao cho với mọi $m > n \ge N_0$ thì $d(x_m, x_n) < \varepsilon$ (còn khi $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$). Vậy $\{x_n\}$ là một dãy Cauchy trong $(X, d)$.

- **Bước 3: Chứng minh sự tồn tại điểm bất động.**
  Do không gian metric $(X, d)$ đầy đủ, dãy Cauchy $\{x_n\}$ hội tụ đến một giới hạn $x^* \in X$:

  $$\lim_{n \to \infty} x_n = x^*.$$

  Hơn nữa, $T$ là ánh xạ co nên $T$ liên tục trên $X$, vì với mọi $n \ge 0$:

  $$0 \le d(Tx_n, Tx^*) \le \theta \, d(x_n, x^*) \xrightarrow{n \to \infty} 0,$$

  suy ra $\lim_{n \to \infty} Tx_n = Tx^*$.
  Lấy giới hạn hai vế của hệ thức $x_{n+1} = Tx_n$ khi $n \to \infty$, vì giới hạn trong không gian metric là duy nhất, ta được:

  $$x^* = Tx^*.$$

  Vậy $x^*$ là một điểm bất động của $T$.

- **Bước 4: Chứng minh tính duy nhất.**
  Giả sử $\tilde{x} \in X$ cũng là một điểm bất động của $T$, tức là $T\tilde{x} = \tilde{x}$. Khi đó:

  $$0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le \theta \, d(x^*, \tilde{x}),$$

  suy ra $(1 - \theta) \, d(x^*, \tilde{x}) \le 0$.
  Vì $1 - \theta > 0$ và $d(x^*, \tilde{x}) \ge 0$, bắt buộc $d(x^*, \tilde{x}) = 0$, tức là $x^* = \tilde{x}$.

Vậy $T$ có điểm bất động duy nhất trong $X$ (điều phải chứng minh).

---

### Câu 3 (2 điểm)

#### 1. Đề bài
Cho không gian tuyến tính định chuẩn

$$C[0, 4] = \{f : [0, 4] \to \mathbb{R} \mid f \text{ là hàm liên tục}\}$$

với chuẩn $\|f\|_\infty = \sup_{t \in [0, 4]} |f(t)|$, và xét ánh xạ $T : C[0, 4] \to \mathbb{R}$ xác định bởi công thức

$$T(f) = \int_0^4 f(t)\,dt \quad \text{với mọi } f \in C[0, 4].$$

a) Chứng minh rằng, $T$ là ánh xạ tuyến tính liên tục.

b) Tính chuẩn $\|T\|$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $C[a, b]$ và $\mathbb{R}$ (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1; Knowledge Map mục 105):** Không gian $C[0, 4]$ là không gian vector trên trường $\mathbb{R}$ với chuẩn $\|f\|_\infty = \sup_{t \in [0, 4]} |f(t)|$; không gian đích $\mathbb{R}$ có chuẩn là giá trị tuyệt đối $|\cdot|$.
- **Toán tử (phiếm hàm) tuyến tính liên tục (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, 6, Định lý 2, trang 20–24; Knowledge Map mục 114, 115, 117):** Ánh xạ tuyến tính $T$ liên tục khi và chỉ khi nó bị chặn, tức tồn tại $K > 0$ sao cho $|T(f)| \le K\|f\|_\infty$ với mọi $f \in C[0, 4]$.
- **Chuẩn của toán tử tuyến tính liên tục (Chương 3 — `Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 7, Định lý 3, trang 25; Knowledge Map mục 118, 119):**

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} = \sup_{\|f\|_\infty = 1} |T(f)|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Kiểm tra tính xác định tốt của tích phân trên $[0, 4]$ đối với hàm liên tục $f$, chứng minh $T$ bảo toàn phép cộng và phép nhân vô hướng trên $\mathbb{R}$, rồi đánh giá $|T(f)| \le 4\|f\|_\infty$ để suy ra tính bị chặn (tương đương liên tục).
- **Ý (b):** Đánh giá hai chiều:
  1. Từ bất đẳng thức $|T(f)| \le 4\|f\|_\infty$ với mọi $f \in C[0, 4]$, suy ra $\|T\| \le 4$.
  2. Chọn phần tử thử cụ thể $f_0(t) = 1$ ($\forall t \in [0, 4]$), kiểm tra $f_0 \in C[0, 4]$, $\|f_0\|_\infty = 1 \neq 0$ và $|T(f_0)| = 4$, suy ra $\|T\| \ge 4$.

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $T$ là ánh xạ tuyến tính liên tục:**

- **Tính xác định tốt:** Với mọi $f \in C[0, 4]$, do $f$ liên tục trên đoạn đóng $[0, 4]$ nên $f$ khả tích trên $[0, 4]$, do đó $T(f) = \int_0^4 f(t)\,dt \in \mathbb{R}$ hoàn toàn xác định.
- **Tính tuyến tính:** Với mọi $f, g \in C[0, 4]$ và $\alpha \in \mathbb{R}$, theo tính chất tuyến tính của tích phân xác định, ta có:
  1. $T(f + g) = \int_0^4 (f(t) + g(t))\,dt = \int_0^4 f(t)\,dt + \int_0^4 g(t)\,dt = T(f) + T(g)$.
  2. $T(\alpha f) = \int_0^4 \alpha f(t)\,dt = \alpha \int_0^4 f(t)\,dt = \alpha T(f)$.

  Vậy $T : C[0, 4] \to \mathbb{R}$ là một ánh xạ tuyến tính.
- **Tính bị chặn (liên tục):** Với mọi $f \in C[0, 4]$ và mọi $t \in [0, 4]$, ta có $|f(t)| \le \sup_{s \in [0, 4]} |f(s)| = \|f\|_\infty$. Do đó:

  $$|T(f)| = \left|\int_0^4 f(t)\,dt\right| \le \int_0^4 |f(t)|\,dt \le \int_0^4 \|f\|_\infty \,dt = 4\|f\|_\infty.$$

  Như vậy tồn tại hằng số $K = 4 > 0$ sao cho $|T(f)| \le K\|f\|_\infty$ với mọi $f \in C[0, 4]$, tức là $T$ bị chặn.
  Vì toán tử tuyến tính liên tục khi và chỉ khi nó bị chặn, nên $T$ là ánh xạ tuyến tính liên tục trên $C[0, 4]$.

**b) Tính chuẩn $\|T\|$:**

- **Đánh giá cận trên:** Theo kết quả ý (a), với mọi $f \in C[0, 4]$ ta có $|T(f)| \le 4\|f\|_\infty$, suy ra:

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} \le 4.$$

- **Đánh giá cận dưới:** Xét hàm hằng $f_0 : [0, 4] \to \mathbb{R}$ xác định bởi $f_0(t) = 1$ với mọi $t \in [0, 4]$.
  Hàm $f_0$ liên tục trên $[0, 4]$ nên $f_0 \in C[0, 4]$, đồng thời:

  $$\|f_0\|_\infty = \sup_{t \in [0, 4]} |1| = 1 \neq 0,$$

  $$T(f_0) = \int_0^4 1\,dt = 4 \implies |T(f_0)| = 4.$$

  Theo định nghĩa chuẩn của toán tử tuyến tính liên tục, ta có:

  $$\|T\| = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty} \ge \frac{|T(f_0)|}{\|f_0\|_\infty} = \frac{4}{1} = 4.$$

Kết hợp hai bất đẳng thức $\|T\| \le 4$ và $\|T\| \ge 4$, ta kết luận:

$$\|T\| = 4.$$

---

### Câu 4 (1 điểm)

#### 1. Đề bài
Cho $H$ là không gian Hilbert. Cho dãy $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$. Xét tính hội tụ hay phân kỳ của chuỗi:

$$\sum_{n=1}^\infty \frac{(-1)^n}{\sqrt[4]{n}} e_n$$

#### 2. Kiến thức sử dụng
- **Hệ trực chuẩn và tiêu chuẩn hội tụ chuỗi trực chuẩn trong không gian Hilbert (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 14–19; Knowledge Map mục 158, 159, 162):**
  - Dãy $\{e_n\}_{n=1}^\infty \subset H$ trực chuẩn nghĩa là $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$.
  - Vì $H$ đầy đủ, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi dãy tổng riêng $S_N = \sum_{n=1}^N c_n e_n$ là dãy Cauchy trong $H$, điều này tương đương với điều kiện $\sum_{n=1}^\infty |c_n|^2 < \infty$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Hướng tư duy:** Lập dãy tổng riêng $S_N = \sum_{n=1}^N \frac{(-1)^n}{\sqrt[4]{n}} e_n$, dùng tính trực chuẩn của $\{e_n\}$ (trên trường vô hướng $\mathbb{R}$ hay $\mathbb{C}$ đều cho kết quả như nhau) để biểu diễn $\|S_m - S_k\|^2 = \sum_{n=k+1}^m \frac{1}{\sqrt{n}}$.
- **Lỗi cần tránh:** Không nhầm lẫn sang tiêu chuẩn Leibniz cho chuỗi số thực đan dấu, vì các vector $e_n$ trực chuẩn đôi một nên độ dài hiệu hai tổng riêng cộng dồn theo tổng bình phương hệ số $\sum |c_n|^2$.

#### 4. Lời giải chuẩn tự luận

Đặt $c_n = \frac{(-1)^n}{\sqrt[4]{n}} \in \mathbb{R}$ với mọi $n \ge 1$, và xét dãy tổng riêng $\{S_N\}_{N=1}^\infty \subset H$ của chuỗi đã cho:

$$S_N = \sum_{n=1}^N c_n e_n = \sum_{n=1}^N \frac{(-1)^n}{\sqrt[4]{n}} e_n.$$

Chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong không gian Hilbert $H$ khi và chỉ khi dãy tổng riêng $\{S_N\}_{N=1}^\infty$ hội tụ trong $H$. Vì $H$ là không gian Hilbert nên $H$ đầy đủ; do đó $\{S_N\}_{N=1}^\infty$ hội tụ trong $H$ khi và chỉ khi $\{S_N\}_{N=1}^\infty$ là dãy Cauchy trong $H$.

Với mọi cặp chỉ số nguyên $m > k \ge 1$, do $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn ($\langle e_n, e_j \rangle = 0$ khi $n \neq j$ và $\langle e_n, e_n \rangle = \|e_n\|^2 = 1$), ta có (đúng với cả không gian Hilbert thực lẫn phức):

$$\begin{aligned}
\|S_m - S_k\|^2 &= \left\|\sum_{n=k+1}^m c_n e_n\right\|^2 = \left\langle \sum_{n=k+1}^m c_n e_n, \sum_{j=k+1}^m c_j e_j \right\rangle \\
&= \sum_{n=k+1}^m \sum_{j=k+1}^m c_n \overline{c_j} \langle e_n, e_j \rangle \\
&= \sum_{n=k+1}^m |c_n|^2 = \sum_{n=k+1}^m \left|\frac{(-1)^n}{\sqrt[4]{n}}\right|^2 = \sum_{n=k+1}^m \frac{1}{n^{1/2}}.
\end{aligned}$$

Từ đẳng thức trên, $\{S_N\}_{N=1}^\infty$ là dãy Cauchy trong $H$ khi và chỉ khi chuỗi số dương $\sum_{n=1}^\infty \frac{1}{n^{1/2}}$ hội tụ.

Tuy nhiên, chuỗi $\sum_{n=1}^\infty \frac{1}{n^{1/2}}$ là chuỗi $p$-Riemann $\sum_{n=1}^\infty \frac{1}{n^p}$ với $p = \frac{1}{2} \le 1$, nên chuỗi này **phân kỳ** (đến $+\infty$). Do đó tồn tại $\varepsilon_0 > 0$ sao cho với mọi $N_0 \in \mathbb{N}$ đều có $m > k \ge N_0$ thỏa mãn $\|S_m - S_k\|^2 = \sum_{n=k+1}^m \frac{1}{n^{1/2}} \ge \varepsilon_0^2$, nghĩa là $\{S_N\}_{N=1}^\infty$ không phải là dãy Cauchy trong $H$.

Vậy chuỗi $\sum_{n=1}^\infty \frac{(-1)^n}{\sqrt[4]{n}} e_n$ **phân kỳ** trong không gian Hilbert $H$.

---

### Câu 5 (2 điểm)

#### 1. Đề bài
a) Cho không gian $\ell^2(\mathbb{R}) := \left\{\{x_n\}_{n=1}^\infty \subset \mathbb{R} \;\middle|\; \sum_{n=1}^\infty x_n^2 < \infty\right\}$ với tích vô hướng $\langle \{x_n\}, \{y_n\} \rangle = \sum_{n=1}^\infty x_n y_n$. Tìm toán tử liên hợp của toán tử $T : \ell^2(\mathbb{R}) \to \ell^2(\mathbb{R})$ với

$$T\{(x_1, x_2, x_3, x_4, \dots)\} = \{0, 8x_1, x_2, 8x_3, x_4, \dots\} \quad \forall \{x_1, x_2, x_3, x_4, \dots\} \in \ell^2(\mathbb{R}).$$

b) Cho $H$ là không gian Hilbert. Xét hai dãy $\{e_n\}_{n=1}^\infty$ và $\{u_n\}_{n=1}^\infty$ là hai dãy trực chuẩn trong $H$. Chứng minh rằng toán tử tuyến tính $S : H \to H$ với

$$Sx = \sum_{n=1}^\infty \frac{1}{n^3} \langle x, e_n \rangle u_n, \quad \forall x \in H$$

là toán tử compact.

#### 2. Kiến thức sử dụng
- **Toán tử liên hợp trên không gian Hilbert thực (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.1, trang 33–34; Knowledge Map mục 169, 170):** Nếu $T \in \mathcal{L}(H_1, H_2)$, tồn tại duy nhất toán tử liên hợp $T^* \in \mathcal{L}(H_2, H_1)$ thỏa mãn $\langle Tx, y \rangle_{H_2} = \langle x, T^* y \rangle_{H_1}$ với mọi $x \in H_1, y \in H_2$.
- **Toán tử compact, toán tử hữu hạn chiều và xấp xỉ theo chuẩn (Chương 4 — `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.2–3.3, trang 41–47, 55; Knowledge Map mục 174, 178, 179, 185):**
  - Toán tử tuyến tính bị chặn có ảnh hữu hạn chiều là toán tử compact.
  - Giới hạn theo chuẩn toán tử trong $\mathcal{L}(H, H)$ của một dãy toán tử compact là toán tử compact.
  - Bất đẳng thức Bessel: với mọi hệ trực chuẩn $\{e_n\}_{n=1}^\infty \subset H$ và mọi $x \in H$, $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Làm rõ không gian $\ell^2(\mathbb{R})$ có trường vô hướng là $\mathbb{R}$. Kiểm tra $T(\ell^2(\mathbb{R})) \subset \ell^2(\mathbb{R})$, tính tuyến tính và bị chặn $\|Tx\| \le 8\|x\|$ của $T$ để bảo đảm $T^*$ tồn tại duy nhất. Sau đó tính $\langle Tx, y \rangle$, biện luận sự hội tụ tuyệt đối để nhóm các số hạng theo $x_n$, rút ra công thức $T^* y$ và kiểm tra $T^* y \in \ell^2(\mathbb{R})$.
- **Ý (b):** Kiểm tra $Sx$ xác định tốt với mọi $x \in H$, xét dãy toán tử hữu hạn chiều $S_m x = \sum_{n=1}^m \frac{1}{n^3}\langle x, e_n \rangle u_n$, chứng minh $S_m$ tuyến tính bị chặn và $\dim(\operatorname{Im} S_m) \le m < \infty$ (nên $S_m$ compact), rồi dùng tính trực chuẩn của $\{u_n\}$ và bất đẳng thức Bessel cho $\{e_n\}$ để chứng minh $\|S - S_m\| \le \frac{1}{(m+1)^3} \to 0$.

#### 4. Lời giải chuẩn tự luận

**a) Tìm toán tử liên hợp $T^*$ của $T$ trên không gian Hilbert thực $\ell^2(\mathbb{R})$:**

- **Bước 1: Kiểm tra $T$ là toán tử tuyến tính liên tục từ $\ell^2(\mathbb{R})$ vào $\ell^2(\mathbb{R})$.**
  Với mỗi $x = \{x_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$, ký hiệu $Tx = \{z_n\}_{n=1}^\infty$, trong đó:

  $$z_1 = 0, \quad z_{2k} = 8x_{2k-1}, \quad z_{2k+1} = x_{2k} \quad (\forall k \ge 1).$$

  Ta kiểm tra tổng bình phương các tọa độ của $Tx$:

  $$\sum_{n=1}^\infty z_n^2 = 0^2 + \sum_{k=1}^\infty (8x_{2k-1})^2 + \sum_{k=1}^\infty x_{2k}^2 = 64\sum_{k=1}^\infty x_{2k-1}^2 + \sum_{k=1}^\infty x_{2k}^2 \le 64\sum_{n=1}^\infty x_n^2 = 64\|x\|^2 < \infty.$$

  Suy ra $Tx \in \ell^2(\mathbb{R})$ với mọi $x \in \ell^2(\mathbb{R})$ và $\|Tx\| \le 8\|x\|$.
  Hơn nữa, với mọi $x = \{x_n\}_{n=1}^\infty, \, y = \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$ và $\alpha, \beta \in \mathbb{R}$, ta có:

  $$\begin{aligned}
  T(\alpha x + \beta y) &= \{0, 8(\alpha x_1 + \beta y_1), \alpha x_2 + \beta y_2, 8(\alpha x_3 + \beta y_3), \alpha x_4 + \beta y_4, \dots\} \\
  &= \alpha\{0, 8x_1, x_2, 8x_3, x_4, \dots\} + \beta\{0, 8y_1, y_2, 8y_3, y_4, \dots\} = \alpha Tx + \beta Ty.
  \end{aligned}$$

  Do đó $T$ là toán tử tuyến tính bị chặn (liên tục) trên không gian Hilbert thực $\ell^2(\mathbb{R})$, nên toán tử liên hợp $T^* : \ell^2(\mathbb{R}) \to \ell^2(\mathbb{R})$ tồn tại duy nhất và thỏa mãn $\langle Tx, y \rangle = \langle x, T^* y \rangle$ với mọi $x, y \in \ell^2(\mathbb{R})$.

- **Bước 2: Xác định công thức của $T^*$.**
  Lấy tùy ý $x = \{x_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$ và $y = \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$.
  Do $Tx \in \ell^2(\mathbb{R})$ và $y \in \ell^2(\mathbb{R})$, theo bất đẳng thức Cauchy–Schwarz, chuỗi $\langle Tx, y \rangle = \sum_{n=1}^\infty z_n y_n$ hội tụ tuyệt đối:

  $$\sum_{n=1}^\infty |z_n y_n| \le \|Tx\|\,\|y\| < \infty.$$

  Vì vậy ta có thể tách và nhóm các số hạng của chuỗi theo các thành phần $x_n$:

  $$\begin{aligned}
  \langle Tx, y \rangle &= 0 \cdot y_1 + 8x_1 y_2 + x_2 y_3 + 8x_3 y_4 + x_4 y_5 + \dots \\
  &= \sum_{k=1}^\infty 8x_{2k-1} y_{2k} + \sum_{k=1}^\infty x_{2k} y_{2k+1} \\
  &= x_1 (8y_2) + x_2 y_3 + x_3 (8y_4) + x_4 y_5 + \dots \\
  &= \sum_{n=1}^\infty x_n w_n,
  \end{aligned}$$

  trong đó dãy $w = \{w_n\}_{n=1}^\infty$ được cho bởi:

  $$w_{2k-1} = 8y_{2k}, \quad w_{2k} = y_{2k+1} \quad (\forall k \ge 1),$$

  tức là $w = \{8y_2, y_3, 8y_4, y_5, \dots\}$.
  Kiểm tra $w \in \ell^2(\mathbb{R})$:

  $$\sum_{n=1}^\infty w_n^2 = \sum_{k=1}^\infty (8y_{2k})^2 + \sum_{k=1}^\infty y_{2k+1}^2 = 64\sum_{k=1}^\infty y_{2k}^2 + \sum_{k=1}^\infty y_{2k+1}^2 \le 64\sum_{n=1}^\infty y_n^2 < \infty.$$

  Do đó $w \in \ell^2(\mathbb{R})$ và $\langle Tx, y \rangle = \langle x, w \rangle$ với mọi $x, y \in \ell^2(\mathbb{R})$.

  Theo định nghĩa và tính duy nhất của toán tử liên hợp $T^*$, ta suy ra $T^* y = w$ với mọi $y \in \ell^2(\mathbb{R})$, tức là:

  $$T^*\{(y_1, y_2, y_3, y_4, y_5, \dots)\} = \{8y_2, y_3, 8y_4, y_5, \dots\}, \quad \forall \{y_n\}_{n=1}^\infty \in \ell^2(\mathbb{R})$$

  (tức là $(T^*y)_{2k-1} = 8y_{2k}$ và $(T^*y)_{2k} = y_{2k+1}$ với mọi $k \ge 1$).

**b) Chứng minh $S$ là toán tử compact:**

- **Bước 1: Kiểm tra $S$ xác định tốt trên $H$.**
  Với mọi $x \in H$, theo bất đẳng thức Cauchy–Schwarz và $\|e_n\| = 1$, ta có $|\langle x, e_n \rangle| \le \|x\|\,\|e_n\| = \|x\|$ với mọi $n \ge 1$.
  Do đó:

  $$\sum_{n=1}^\infty \left|\frac{1}{n^3} \langle x, e_n \rangle\right|^2 = \sum_{n=1}^\infty \frac{|\langle x, e_n \rangle|^2}{n^6} \le \|x\|^2 \sum_{n=1}^\infty \frac{1}{n^6} < \infty$$

  (vì chuỗi $\sum_{n=1}^\infty \frac{1}{n^6}$ hội tụ do $p = 6 > 1$).
  Vì $\{u_n\}_{n=1}^\infty$ là dãy trực chuẩn trong không gian Hilbert $H$, điều kiện trên bảo đảm chuỗi $\sum_{n=1}^\infty \frac{1}{n^3}\langle x, e_n \rangle u_n$ hội tụ trong $H$. Vậy $Sx \in H$ xác định tốt với mọi $x \in H$.

- **Bước 2: Xây dựng dãy toán tử hữu hạn chiều $S_m$.**
  Với mỗi số nguyên dương $m \ge 1$, định nghĩa toán tử $S_m : H \to H$ bởi:

  $$S_m x = \sum_{n=1}^m \frac{1}{n^3} \langle x, e_n \rangle u_n, \quad \forall x \in H.$$

  1. *Tính tuyến tính:* Vì đề bài cho $S$ tuyến tính (và tích vô hướng $\langle \cdot, e_n \rangle$ tuyến tính theo biến thứ nhất), với mọi $x, y \in H$ và mọi vô hướng $\alpha, \beta$:

     $$S_m(\alpha x + \beta y) = \sum_{n=1}^m \frac{1}{n^3}\langle \alpha x + \beta y, e_n \rangle u_n = \alpha \sum_{n=1}^m \frac{1}{n^3}\langle x, e_n \rangle u_n + \beta \sum_{n=1}^m \frac{1}{n^3}\langle y, e_n \rangle u_n = \alpha S_m x + \beta S_m y.$$

  2. *Tính bị chặn (liên tục):* Vì $\{u_n\}_{n=1}^\infty$ trực chuẩn và $|\langle x, e_n \rangle| \le \|x\|$, với mọi $x \in H$ ta có:

     $$\|S_m x\|^2 = \sum_{n=1}^m \frac{|\langle x, e_n \rangle|^2}{n^6} \le \left(\sum_{n=1}^m \frac{1}{n^6}\right)\|x\|^2 \implies \|S_m x\| \le \left(\sum_{n=1}^m \frac{1}{n^6}\right)^{1/2}\|x\|.$$

     Vậy $S_m \in \mathcal{L}(H, H)$.
  3. *Ảnh hữu hạn chiều:* Với mọi $x \in H$, $S_m x \in \operatorname{span}\{u_1, u_2, \dots, u_m\}$, nên $\operatorname{Im} S_m \subset \operatorname{span}\{u_1, u_2, \dots, u_m\}$, kéo theo $\dim(\operatorname{Im} S_m) \le m < \infty$.

  Vì $S_m$ là toán tử tuyến tính bị chặn có ảnh hữu hạn chiều trên không gian Hilbert $H$, nên $S_m$ là **toán tử compact** với mọi $m \ge 1$.

- **Bước 3: Chứng minh $S_m \to S$ theo chuẩn toán tử trong $\mathcal{L}(H, H)$.**
  Với mọi $x \in H$, ta có:

  $$(S - S_m)x = Sx - S_m x = \sum_{n=m+1}^\infty \frac{1}{n^3}\langle x, e_n \rangle u_n = \lim_{K \to \infty} \sum_{n=m+1}^K \frac{1}{n^3}\langle x, e_n \rangle u_n.$$

  Do chuẩn liên tục và $\{u_n\}_{n=1}^\infty$ là dãy trực chuẩn nên với mọi $K > m$, $\left\|\sum_{n=m+1}^K \frac{1}{n^3}\langle x, e_n \rangle u_n\right\|^2 = \sum_{n=m+1}^K \frac{|\langle x, e_n \rangle|^2}{n^6}$. Cho $K \to \infty$, ta được:

  $$\|(S - S_m)x\|^2 = \sum_{n=m+1}^\infty \frac{|\langle x, e_n \rangle|^2}{n^6}.$$

  Vì $\frac{1}{n^6} \le \frac{1}{(m+1)^6}$ với mọi $n \ge m + 1$, kết hợp với bất đẳng thức Bessel $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$ đối với dãy trực chuẩn $\{e_n\}_{n=1}^\infty$, ta có:

  $$\|(S - S_m)x\|^2 \le \frac{1}{(m+1)^6} \sum_{n=m+1}^\infty |\langle x, e_n \rangle|^2 \le \frac{1}{(m+1)^6} \sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \frac{1}{(m+1)^6}\|x\|^2.$$

  Lấy căn bậc hai hai vế, ta thu được với mọi $x \in H$:

  $$\|(S - S_m)x\| \le \frac{1}{(m+1)^3}\|x\|.$$

  Suy ra $S - S_m \in \mathcal{L}(H, H)$ (và $S = S_m + (S - S_m) \in \mathcal{L}(H, H)$) với chuẩn:

  $$\|S - S_m\| = \sup_{x \neq 0} \frac{\|(S - S_m)x\|}{\|x\|} \le \frac{1}{(m+1)^3} \xrightarrow{m \to \infty} 0.$$

  Do đó $S_m \to S$ theo chuẩn toán tử trong $\mathcal{L}(H, H)$.

Vì mỗi $S_m$ là toán tử compact và giới hạn theo chuẩn toán tử của một dãy toán tử compact là toán tử compact, suy ra $S$ là toán tử compact.
