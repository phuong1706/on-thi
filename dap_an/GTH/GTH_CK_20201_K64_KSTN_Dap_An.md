# Đáp Án Chi Tiết — Kỳ 20201 (K64 KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20201_K64_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20201 (K64 KSTN)

### Câu 1 (3 điểm)

#### 1. Đề bài
Xét trong không gian metric cho trước.
1. Chứng minh rằng giao của một họ hữu hạn các tập mở là một tập mở.
2. Phát biểu và chứng minh định lý Banach về điểm bất động của ánh xạ co.

#### 2. Kiến thức sử dụng
- **Hình cầu mở, điểm trong và tập mở (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 13–14, 16 — Mục 7, 9, 11):** Trong không gian metric $(X, d)$, hình cầu mở tâm $x_0 \in X$, bán kính $r > 0$ là $B(x_0, r) = \{x \in X \mid d(x_0, x) < r\}$. Điểm $x_0 \in A \subset X$ là *điểm trong* của $A$ nếu tồn tại $\varepsilon > 0$ sao cho $B(x_0, \varepsilon) \subset A$. Tập $A$ là *tập mở* nếu mọi điểm của $A$ đều là điểm trong (quy ước tập $\emptyset$ là tập mở).
- **Không gian metric đầy (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 34–35 — Mục 25, 27):** Không gian metric $(X, d)$ là *đầy* (đầy đủ) nếu mọi dãy Cauchy trong $X$ đều hội tụ đến một điểm thuộc $X$.
- **Ánh xạ co và Định lý Banach về điểm bất động (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 69–70 — Mục 51, 52):** Cho không gian metric $(X, d)$ ($X \neq \emptyset$). Ánh xạ $T : X \to X$ là *ánh xạ co* nếu tồn tại hằng số $\theta \in [0, 1)$ sao cho $d(Tx_1, Tx_2) \le \theta\, d(x_1, x_2)$ với mọi $x_1, x_2 \in X$. Điểm $x^* \in X$ là *điểm bất động* của $T$ nếu $Tx^* = x^*$. Định lý Banach khẳng định mọi ánh xạ co trên không gian metric đầy đều có điểm bất động duy nhất.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:**
  - Xét họ hữu hạn các tập mở $G_1, G_2, \dots, G_n$ ($n \in \mathbb{N}^*$) trong $(X, d)$ và đặt $G = \bigcap_{i=1}^n G_i$.
  - Xử lý riêng trường hợp $G = \emptyset$ (luôn là tập mở) trước khi lấy $x_0 \in G$.
  - Với $G \neq \emptyset$, lấy $x_0 \in G$, tìm từng bán kính $r_i > 0$ ứng với $G_i$, rồi chọn $r = \min_{1 \le i \le n} r_i > 0$ (tồn tại và dương ngặt nhờ họ có **hữu hạn** phần tử).
- **Với ý 2:**
  - Phát biểu chính xác giả thiết của Định lý Banach: $(X, d)$ là không gian metric **đầy** ($X \neq \emptyset$) và $T : X \to X$ là ánh xạ co với hệ số co $\theta \in [0, 1)$ (theo bài giảng xét $0 < \theta < 1$, ta xét cả $\theta = 0$ để bao quát trọn vẹn).
  - Chứng minh đủ $4$ mắt xích cho trường hợp $0 < \theta < 1$: (i) dựng dãy lặp $x_{n+1} = Tx_n$ và chứng minh quy nạp $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$; (ii) chứng minh $\{x_n\}$ là dãy Cauchy qua tổng cấp số nhân; (iii) dùng tính đầy của $X$ và tính liên tục của $T$ để chỉ ra giới hạn $x^*$ là điểm bất động; (iv) chứng minh điểm bất động là duy nhất.
- **Lỗi dễ mất điểm:** Quên kiểm tra trường hợp $G = \emptyset$ ở ý 1; thiếu giả thiết $X$ **đầy** hoặc $X \neq \emptyset$ khi phát biểu Định lý Banach; quên chứng minh tính liên tục của $T$ trước khi chuyển qua giới hạn ở $x_{n+1} = Tx_n$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh giao của một họ hữu hạn các tập mở là một tập mở:**

Cho không gian metric $(X, d)$ và họ hữu hạn các tập con mở $G_1, G_2, \dots, G_n$ ($n \in \mathbb{N}^*$) của $X$. Đặt:

$$G = \bigcap_{i=1}^n G_i.$$

Ta chứng minh $G$ là tập mở trong $X$ theo đúng định nghĩa (mọi điểm của $G$ đều là điểm trong của $G$):

- **Trường hợp $G = \emptyset$:** Mệnh đề "với mọi $x \in \emptyset$, tồn tại $r > 0$ sao cho $B(x, r) \subset \emptyset$" đúng một cách rỗng, do đó tập rỗng $\emptyset$ là tập mở trong $X$.
- **Trường hợp $G \neq \emptyset$:** Lấy một điểm $x_0 \in G$ tùy ý.
  - Vì $x_0 \in G = \bigcap_{i=1}^n G_i$, ta có $x_0 \in G_i$ với mọi $i \in \{1, 2, \dots, n\}$.
  - Với mỗi $i \in \{1, 2, \dots, n\}$, do $G_i$ là tập mở trong $X$ và $x_0 \in G_i$, nên $x_0$ là điểm trong của $G_i$. Tức là tồn tại số thực $r_i > 0$ sao cho:

    $$B(x_0, r_i) \subset G_i.$$

  - Vì chỉ có hữu hạn chỉ số $i \in \{1, 2, \dots, n\}$, ta xác định được:

    $$r = \min_{1 \le i \le n} r_i.$$

    Do mỗi $r_i > 0$ ($i = 1, \dots, n$) nên $r > 0$.
  - Lấy bất kỳ $y \in B(x_0, r)$. Khi đó $d(x_0, y) < r \le r_i$ với mọi $i \in \{1, 2, \dots, n\}$, suy ra $y \in B(x_0, r_i) \subset G_i$ với mọi $i \in \{1, 2, \dots, n\}$.
  - Do đó $y \in \bigcap_{i=1}^n G_i = G$, nghĩa là:

    $$B(x_0, r) \subset G.$$

  - Vậy $x_0$ là điểm trong của $G$. Vì $x_0 \in G$ tùy ý nên $G$ là tập mở trong $X$.

---

**2. Phát biểu và chứng minh Định lý Banach về điểm bất động của ánh xạ co:**

- **Định nghĩa:** Cho không gian metric $(X, d)$ ($X \neq \emptyset$). Ánh xạ $T : X \to X$ được gọi là **ánh xạ co** trên $X$ nếu tồn tại hằng số $\theta \in [0, 1)$ sao cho:

  $$d(Tx_1, Tx_2) \le \theta\, d(x_1, x_2), \quad \forall x_1, x_2 \in X.$$

  Điểm $x \in X$ được gọi là **điểm bất động** của $T$ nếu $Tx = x$.

- **Phát biểu Định lý (Nguyên lý điểm bất động Banach):**
  *Mọi ánh xạ co $T : X \to X$ trên không gian metric đầy $(X, d)$ ($X \neq \emptyset$) đều có một điểm bất động duy nhất.*

- **Chứng minh:**
  - **Trường hợp $\theta = 0$:** Chọn một phần tử $x_0 \in X$ bất kỳ và đặt $x^* = Tx_0 \in X$. Khi đó:

    $$0 \le d(Tx^*, x^*) = d(Tx^*, Tx_0) \le 0 \cdot d(x^*, x_0) = 0 \implies d(Tx^*, x^*) = 0 \implies Tx^* = x^*.$$

    Nếu $\tilde{x} \in X$ cũng là điểm bất động của $T$ ($T\tilde{x} = \tilde{x}$) thì:

    $$0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le 0 \cdot d(x^*, \tilde{x}) = 0 \implies x^* = \tilde{x}.$$

    Vậy $x^*$ là điểm bất động duy nhất của $T$.

  - **Trường hợp $0 < \theta < 1$:**
    1. **Xây dựng dãy lặp và chứng minh là dãy Cauchy:**
       Chọn tùy ý một phần tử ban đầu $x_0 \in X$. Ta xây dựng dãy điểm $\{x_n\}_{n=0}^\infty \subset X$ theo công thức truy hồi:

       $$x_1 = Tx_0, \qquad x_{n+1} = Tx_n \quad (\forall n \ge 0).$$

       Ta chứng minh bằng quy nạp rằng với mọi $n \ge 1$:

       $$d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0).$$

       - Với $n = 1$: $d(x_2, x_1) = d(Tx_1, Tx_0) \le \theta\, d(x_1, x_0)$ (đúng theo định nghĩa ánh xạ co).
       - Giả sử bất đẳng thức đúng với $n \ge 1$, tức là $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$. Khi đó với $n + 1$:

         $$d(x_{n+2}, x_{n+1}) = d(Tx_{n+1}, Tx_n) \le \theta\, d(x_{n+1}, x_n) \le \theta \cdot \theta^n d(x_1, x_0) = \theta^{n+1} d(x_1, x_0).$$

       Theo nguyên lý quy nạp, bất đẳng thức đúng với mọi $n \ge 1$.

       Bây giờ, lấy hai chỉ số nguyên bất kỳ $m > n \ge 1$. Áp dụng bất đẳng thức tam giác liên tiếp, ta có:

       $$\begin{aligned}
       d(x_m, x_n) &\le d(x_m, x_{m-1}) + d(x_{m-1}, x_{m-2}) + \cdots + d(x_{n+1}, x_n) \\
       &\le \left(\theta^{m-1} + \theta^{m-2} + \cdots + \theta^n\right) d(x_1, x_0) \\
       &= \theta^n \frac{1 - \theta^{m-n}}{1 - \theta} d(x_1, x_0) \\
       &\le \frac{\theta^n}{1 - \theta} d(x_1, x_0).
       \end{aligned}$$

       Vì $0 < \theta < 1$, ta có $\lim_{n \to \infty} \frac{\theta^n}{1 - \theta} d(x_1, x_0) = 0$. Do đó với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho $\frac{\theta^{N_0}}{1 - \theta} d(x_1, x_0) < \varepsilon$. Khi đó, với mọi $m, n \ge N_0$:
       - Nếu $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$;
       - Nếu $m > n$ thì $d(x_m, x_n) \le \frac{\theta^n}{1-\theta}d(x_1, x_0) \le \frac{\theta^{N_0}}{1-\theta}d(x_1, x_0) < \varepsilon$ (và trường hợp $n > m$ hoàn toàn đối xứng do $d(x_m, x_n) = d(x_n, x_m)$).

       Suy ra $\{x_n\}_{n=0}^\infty$ là một dãy Cauchy trong $(X, d)$.

    2. **Chứng minh sự tồn tại điểm bất động:**
       Do $(X, d)$ là không gian metric đầy đủ nên dãy Cauchy $\{x_n\}$ hội tụ đến một phần tử $x^* \in X$:

       $$\lim_{n \to \infty} x_n = x^*.$$

       Hơn nữa, ánh xạ co $T$ liên tục trên $X$: với bất kỳ dãy $\{u_n\}$ hội tụ đến $u \in X$, ta có $0 \le d(Tu_n, Tu) \le \theta\, d(u_n, u) \xrightarrow{n \to \infty} 0$, nên $\lim_{n \to \infty} Tu_n = Tu$.
       Áp dụng cho dãy $\{x_n\}$ hội tụ đến $x^*$, khi $n \to \infty$ trong đẳng thức $x_{n+1} = Tx_n$, vế trái hội tụ về $x^*$ và vế phải hội tụ về $Tx^*$. Theo tính duy nhất của giới hạn trong không gian metric, ta suy ra:

       $$Tx^* = x^*.$$

       Vậy $x^*$ là một điểm bất động của $T$.

    3. **Chứng minh tính duy nhất của điểm bất động:**
       Giả sử $\tilde{x} \in X$ cũng là một điểm bất động của $T$, tức là $T\tilde{x} = \tilde{x}$. Khi đó:

       $$0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le \theta\, d(x^*, \tilde{x}) \implies (1 - \theta) d(x^*, \tilde{x}) \le 0.$$

       Vì $1 - \theta > 0$ và $d(x^*, \tilde{x}) \ge 0$, suy ra $d(x^*, \tilde{x}) = 0$, hay $x^* = \tilde{x}$.

  Vậy $T$ có điểm bất động duy nhất trong $X$. $\blacksquare$

---

### Câu 2 (3 điểm)

#### 1. Đề bài
1. Phát biểu và chứng minh định lý đồ thị đóng.
2. Cho $E$ là không gian tuyến tính định chuẩn trên $\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{C}$. $E' = \mathcal{L}(E, \mathbb{K})$. Cho trước $x \in E$, ta định nghĩa ánh xạ $i_x : E' \to \mathbb{K}$ bằng công thức $i_x(f) = f(x)$ với mọi $f \in E'$. Chứng minh rằng $i_x$ là ánh xạ tuyến tính liên tục và tính $\|i_x\|$.

#### 2. Kiến thức sử dụng
- **Không gian tích trực tiếp của hai không gian Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 10 — Mục 106):** Với hai không gian định chuẩn $E, F$ trên cùng trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, không gian tích $E \times F$ với chuẩn $\|(x, y)\|_{E \times F} = \|x\|_E + \|y\|_F$ là không gian định chuẩn; hơn nữa, nếu $E, F$ là các không gian Banach thì $E \times F$ là không gian Banach.
- **Đồ thị của toán tử và Định lý đồ thị đóng (`Baitap.pdf`, Chương 3, Bài 9):** Cho $T : E \to F$ là ánh xạ tuyến tính giữa hai không gian định chuẩn. *Đồ thị* của $T$ là tập $G(T) = \{(x, Tx) \mid x \in E\} \subset E \times F$. $T$ có đồ thị đóng nếu $G(T)$ là tập đóng trong $E \times F$. Định lý đồ thị đóng khẳng định mọi toán tử tuyến tính có đồ thị đóng giữa hai không gian Banach đều liên tục.
- **Nguyên lý Cantor và Định lý phạm trù Baire (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 40 — Mục 31, 32):** Trong không gian metric đầy, mọi dãy hình cầu đóng thắt dần đều có một điểm chung duy nhất. Hệ quả: nếu một không gian metric đầy là hợp đếm được của các tập đóng $E = \bigcup_{k=1}^\infty F_k$ thì tồn tại $k_0$ sao cho $\operatorname{int}(F_{k_0}) \neq \emptyset$.
- **Chuỗi hội tụ tuyệt đối trong không gian Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 51 — Mục 141):** Trong không gian Banach $F$, mọi chuỗi hội tụ tuyệt đối $\sum_{k=0}^\infty y_k$ (tức $\sum_{k=0}^\infty \|y_k\|_F < \infty$) đều hội tụ trong $F$ và $\left\|\sum_{k=0}^\infty y_k\right\|_F \le \sum_{k=0}^\infty \|y_k\|_F$.
- **Không gian đối ngẫu, phép nhúng chính tắc và Định lý Hahn–Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 34–35 — Mục 127, 128):** Không gian đối ngẫu $E' = \mathcal{L}(E, \mathbb{K})$ trang bị chuẩn $\|f\|_{E'} = \sup_{y \in E \setminus \{0\}} \frac{|f(y)|}{\|y\|_E}$. Định lý Hahn–Banach cho phép mở rộng một phiếm hàm tuyến tính liên tục $g_0$ trên không gian con $M \subset E$ thành $f_0 \in E'$ bảo toàn chuẩn $\|f_0\|_{E'} = \|g_0\|_{M'}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1 (Định lý đồ thị đóng):**
  - Trước tiên phát biểu rõ ràng khái niệm không gian tích $E \times F$, đồ thị $G(T)$ và đặc trưng đồ thị đóng theo dãy ($x_n \to x$ trong $E$, $Tx_n \to y$ trong $F \implies y = Tx$).
  - Để lời giải hoàn toàn khép kín (không dùng Định lý ánh xạ mở như hộp đen chưa chứng minh), ta chứng minh **trực tiếp** Định lý đồ thị đóng qua $4$ bước:
    1. Đặt $A_k = \{x \in E \mid \|Tx\|_F \le k\}$ ($k \in \mathbb{N}^*$), suy ra $E = \bigcup_{k=1}^\infty \overline{A_k}$. Chứng minh bổ đề Baire bằng dãy hình cầu đóng thắt dần (Nguyên lý Cantor) để tìm được $k_0$ sao cho $\operatorname{int}(\overline{A_{k_0}}) \neq \emptyset$.
    2. Từ $B_E(x_0, r) \subset \overline{A_{k_0}}$, sử dụng tính đối xứng lồi của $A_{k_0}$ và phép co giãn để suy ra tồn tại $\delta > 0$ sao cho $B_E(0, \delta) \subset \overline{V}$, trong đó $V = \{v \in E \mid \|Tv\|_F \le 1\}$.
    3. Với mỗi $x \in B_E(0, \delta)$, xây dựng quy nạp chuỗi $\sum_{k=0}^\infty u_k$ trong $E$ hội tụ về $x$ sao cho $\|Tu_k\|_F \le 2^{-k}$. Nhờ **$F$ là không gian Banach**, chuỗi $\sum_{k=0}^\infty Tu_k$ hội tụ tuyệt đối trong $F$ về phần tử $y$ thỏa $\|y\|_F \le 2$.
    4. Dùng tính đóng của đồ thị $G(T)$ cho cặp dãy tổng riêng $(s_n, Ts_n) \to (x, y)$ để suy ra $Tx = y$, do đó $\|Tx\|_F \le 2$ với mọi $x \in B_E(0, \delta)$. Chuẩn hóa bất kỳ $x \in E \setminus \{0\}$ vào $B_E(0, \delta)$ suy ra $T$ bị chặn, tức $T \in \mathcal{L}(E, F)$.
- **Với ý 2:**
  - Chứng minh $i_x$ xác định tốt và tuyến tính trên $E'$ theo phép toán cộng và nhân vô hướng (chú ý trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$).
  - Đánh giá chặn trên $|i_x(f)| = |f(x)| \le \|f\|_{E'} \|x\|_E \implies i_x$ liên tục và $\|i_x\| \le \|x\|_E$.
  - Để tìm chính xác $\|i_x\| = \|x\|_E$: xét riêng $x = 0$, và với $x \neq 0$ xây dựng $g_0$ trên không gian con $1$-chiều $M = \operatorname{span}\{x\}$ rồi áp dụng Định lý Hahn–Banach mở rộng thành $f_0 \in E'$ có $\|f_0\|_{E'} = 1$, $i_x(f_0) = \|x\|_E$.
- **Lỗi dễ mất điểm:** Ở ý 1 nhảy cóc qua bước chứng minh Baire hoặc quên chuyển từ hình cầu tâm $x_0$ về hình cầu tâm $0$; ở ý 2 chỉ kết luận $\|i_x\| \le \|x\|_E$ mà không chỉ ra $f_0 \neq 0$ đạt chuẩn bằng Định lý Hahn–Banach (hoặc quên xét trường hợp $x = 0$).

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu và chứng minh Định lý đồ thị đóng:**

- **Khái niệm đồ thị đóng:** Cho $E, F$ là các không gian tuyến tính định chuẩn trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$. Trên không gian tích trực tiếp $E \times F$, ta trang bị chuẩn $\|(x, y)\|_{E \times F} = \|x\|_E + \|y\|_F$. Với toán tử tuyến tính $T : E \to F$, tập hợp

  $$G(T) = \{(x, Tx) \mid x \in E\} \subset E \times F$$

  được gọi là **đồ thị** của $T$. Ta nói $T$ có **đồ thị đóng** (hay $T$ là ánh xạ đóng) nếu $G(T)$ là tập đóng trong không gian định chuẩn $E \times F$; theo đặc trưng tập đóng qua dãy, điều này tương đương với: với mọi dãy $\{x_n\}_{n=1}^\infty \subset E$, nếu $\lim_{n \to \infty} x_n = x$ trong $E$ và $\lim_{n \to \infty} Tx_n = y$ trong $F$ thì $y = Tx$.

- **Phát biểu Định lý đồ thị đóng:**
  *Cho $E, F$ là các không gian Banach trên cùng trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ và $T : E \to F$ là ánh xạ tuyến tính. Nếu đồ thị $G(T)$ đóng trong $E \times F$ thì $T$ là ánh xạ tuyến tính liên tục (tức là $T \in \mathcal{L}(E, F)$).*

- **Chứng minh:**

  **Bước 1: Áp dụng Định lý phạm trù Baire trong không gian Banach $E$.**
  Với mỗi số nguyên dương $k \in \mathbb{N}^*$, xét tập hợp:

  $$A_k = \{x \in E \mid \|Tx\|_F \le k\}.$$

  Với mọi $x \in E$, vì $\|Tx\|_F \ge 0$ là một số thực nên tồn tại $k \in \mathbb{N}^*$ sao cho $\|Tx\|_F \le k$, tức là $x \in A_k \subset \overline{A_k}$ (trong đó $\overline{A_k}$ là bao đóng của $A_k$ trong $E$). Do đó:

  $$E = \bigcup_{k=1}^\infty \overline{A_k}.$$

  Ta chứng minh tồn tại ít nhất một chỉ số $k_0 \in \mathbb{N}^*$ sao cho phần trong $\operatorname{int}(\overline{A_{k_0}}) \neq \emptyset$.
  Thật vậy, giả sử phản chứng $\operatorname{int}(\overline{A_k}) = \emptyset$ với mọi $k \in \mathbb{N}^*$. Khi đó, với mỗi $k \ge 1$, đặt $U_k = E \setminus \overline{A_k}$. Vì $\overline{A_k}$ đóng trong $E$ nên $U_k$ mở trong $E$. Hơn nữa, vì $\operatorname{int}(\overline{A_k}) = \emptyset$ nên mọi hình cầu mở trong $E$ đều không thể nằm trọn trong $\overline{A_k}$, tức là luôn cắt $U_k$; nghĩa là $U_k$ trù mật trong $E$ với mọi $k \ge 1$.
  Ta xây dựng quy nạp dãy hình cầu đóng $\{\overline{B}_E(c_k, \rho_k)\}_{k=1}^\infty$ trong $E$ như sau:
  - Chọn $c_0 = 0 \in E$ và $\rho_0 = 1$. Vì $U_1$ trù mật trong $E$, chọn được $c_1 \in B_E(c_0, \rho_0) \cap U_1$. Vì $B_E(c_0, \rho_0) \cap U_1$ mở nên tồn tại $\delta_1 > 0$ sao cho $B_E(c_1, \delta_1) \subset B_E(c_0, \rho_0) \cap U_1$. Chọn $\rho_1 = \min\left\{\frac{\delta_1}{2}, \frac{1}{2}\right\} > 0$, khi đó $\overline{B}_E(c_1, \rho_1) \subset B_E(c_1, \delta_1) \subset U_1$.
  - Giả sử đã có $c_k \in E$ và $\rho_k \in (0, 2^{-k}]$ sao cho $\overline{B}_E(c_k, \rho_k) \subset U_k$. Vì $U_{k+1}$ trù mật trong $E$, chọn được $c_{k+1} \in B_E(c_k, \rho_k) \cap U_{k+1}$. Do $B_E(c_k, \rho_k) \cap U_{k+1}$ mở nên tồn tại $\delta_{k+1} > 0$ sao cho $B_E(c_{k+1}, \delta_{k+1}) \subset B_E(c_k, \rho_k) \cap U_{k+1}$. Chọn $\rho_{k+1} = \min\left\{\frac{\delta_{k+1}}{2}, \frac{1}{2^{k+1}}\right\} > 0$, suy ra:

    $$\overline{B}_E(c_{k+1}, \rho_{k+1}) \subset B_E(c_k, \rho_k) \cap U_{k+1} \subset \overline{B}_E(c_k, \rho_k) \cap U_{k+1}.$$

  Như vậy $\{\overline{B}_E(c_k, \rho_k)\}_{k=1}^\infty$ là dãy hình cầu đóng thắt dần trong không gian đầy đủ $E$ ($\rho_k \le 2^{-k} \to 0$). Theo Nguyên lý Cantor (vì với $m > n$, $\|c_m - c_n\|_E \le \rho_n \le 2^{-n} \to 0$ nên $\{c_k\}$ Cauchy, hội tụ đến $c^* \in \bigcap_{k=1}^\infty \overline{B}_E(c_k, \rho_k)$), ta thu được $c^* \in \bigcap_{k=1}^\infty U_k = E \setminus \bigcup_{k=1}^\infty \overline{A_k} = \emptyset$, mâu thuẫn.

  Vậy tồn tại $k_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(\overline{A_{k_0}}) \neq \emptyset$.

  **Bước 2: Đưa hình cầu về tâm $0$ và chuẩn hóa bán kính.**
  Vì $\operatorname{int}(\overline{A_{k_0}}) \neq \emptyset$, tồn tại $x_0 \in E$ và $r > 0$ sao cho $B_E(x_0, r) \subset \overline{A_{k_0}}$.
  Xét bất kỳ $u \in B_E(0, r)$. Ta có:

  $$\|(x_0 + u) - x_0\|_E = \|u\|_E < r \quad \text{và} \quad \|(x_0 - u) - x_0\|_E = \|-u\|_E = \|u\|_E < r,$$

  nên $x_0 + u \in B_E(x_0, r) \subset \overline{A_{k_0}}$ và $x_0 - u \in B_E(x_0, r) \subset \overline{A_{k_0}}$.
  Do đó tồn tại hai dãy $\{a_m\}_{m=1}^\infty \subset A_{k_0}$ và $\{b_m\}_{m=1}^\infty \subset A_{k_0}$ sao cho $a_m \to x_0 + u$ và $b_m \to x_0 - u$ trong $E$.
  Đặt $w_m = \frac{1}{2}(a_m - b_m) \in E$. Nhờ tính tuyến tính của $T$, ta có:

  $$\|Tw_m\|_F = \left\|\frac{1}{2}(Ta_m - Tb_m)\right\|_F \le \frac{1}{2}\left(\|Ta_m\|_F + \|Tb_m\|_F\right) \le \frac{1}{2}(k_0 + k_0) = k_0,$$

  suy ra $w_m \in A_{k_0}$ với mọi $m \ge 1$. Mặt khác, khi $m \to \infty$,

  $$w_m = \frac{1}{2}(a_m - b_m) \xrightarrow{E} \frac{1}{2}\bigl((x_0 + u) - (x_0 - u)\bigr) = u,$$

  nên $u \in \overline{A_{k_0}}$. Vậy $B_E(0, r) \subset \overline{A_{k_0}}$.

  Đặt $\delta = \frac{r}{k_0} > 0$ và $V = \{v \in E \mid \|Tv\|_F \le 1\}$. Lấy bất kỳ $z \in B_E(0, \delta)$. Khi đó $\|k_0 z\|_E = k_0\|z\|_E < r$, tức $k_0 z \in B_E(0, r) \subset \overline{A_{k_0}}$. Suy ra tồn tại dãy $\{z_m\}_{m=1}^\infty \subset A_{k_0}$ sao cho $z_m \to k_0 z$ trong $E$. Đặt $v_m = \frac{1}{k_0} z_m$. Ta có $\|Tv_m\|_F = \frac{1}{k_0}\|Tz_m\|_F \le 1$, nên $v_m \in V$ với mọi $m \ge 1$ và $v_m \to z$ trong $E$, dẫn tới $z \in \overline{V}$. Vậy:

  $$B_E(0, \delta) \subset \overline{V}. \quad (*)$$

  **Bước 3: Xấp xỉ liên tiếp và chứng minh $T$ bị chặn trên $B_E(0, \delta)$.**
  Lấy bất kỳ $x \in B_E(0, \delta)$. Ta xây dựng quy nạp dãy $\{u_k\}_{k=0}^\infty \subset E$ thỏa mãn với mọi $n \ge 0$:

  $$\|Tu_n\|_F \le \frac{1}{2^n} \quad \text{và} \quad \left\|x - \sum_{k=0}^n u_k\right\|_E < \frac{\delta}{2^{n+1}}.$$

  - Với $n = 0$: Do $x \in B_E(0, \delta) \subset \overline{V}$, tồn tại $u_0 \in V$ sao cho $\|Tu_0\|_F \le 1 = 2^0$ và $\|x - u_0\|_E < \frac{\delta}{2}$.
  - Giả sử đã chọn được $u_0, u_1, \dots, u_{n-1} \in E$ ($n \ge 1$) thỏa điều kiện trên đến $n - 1$, tức là $\left\|x - \sum_{k=0}^{n-1} u_k\right\|_E < \frac{\delta}{2^n}$. Đặt:

    $$z_n = 2^n \left(x - \sum_{k=0}^{n-1} u_k\right) \in E.$$

    Khi đó $\|z_n\|_E < \delta$, nên $z_n \in B_E(0, \delta) \subset \overline{V}$ theo $(*)$. Do đó tồn tại $v_n \in V$ (nghĩa là $\|Tv_n\|_F \le 1$) sao cho $\|z_n - v_n\|_E < \frac{\delta}{2}$. Đặt $u_n = 2^{-n} v_n \in E$. Nhờ tính tuyến tính của $T$, ta có:

    $$\|Tu_n\|_F = 2^{-n}\|Tv_n\|_F \le \frac{1}{2^n},$$

    và:

    $$\left\|x - \sum_{k=0}^n u_k\right\|_E = 2^{-n}\left\|z_n - v_n\right\|_E < 2^{-n}\cdot\frac{\delta}{2} = \frac{\delta}{2^{n+1}}.$$

  Đặt tổng riêng $s_n = \sum_{k=0}^n u_k \in E$ ($n \ge 0$). Vì $\|x - s_n\|_E < \frac{\delta}{2^{n+1}} \xrightarrow{n \to \infty} 0$, ta có:

  $$\lim_{n \to \infty} s_n = x \quad \text{trong } E.$$

  Mặt khác, xét chuỗi $\sum_{k=0}^\infty Tu_k$ trong không gian Banach $F$. Vì

  $$\sum_{k=0}^\infty \|Tu_k\|_F \le \sum_{k=0}^\infty \frac{1}{2^k} = 2 < \infty,$$

  chuỗi $\sum_{k=0}^\infty Tu_k$ hội tụ tuyệt đối trong $F$. Do $F$ là không gian Banach, chuỗi này hội tụ đến một phần tử $y \in F$, tức là dãy tổng riêng $Ts_n = \sum_{k=0}^n Tu_k$ thỏa mãn $\lim_{n \to \infty} Ts_n = y$ trong $F$, đồng thời:

  $$\|y\|_F = \left\|\sum_{k=0}^\infty Tu_k\right\|_F \le \sum_{k=0}^\infty \|Tu_k\|_F \le 2.$$

  **Bước 4: Dùng tính đóng của đồ thị $G(T)$ để kết luận $T \in \mathcal{L}(E, F)$.**
  Ta có $(s_n, Ts_n) \in G(T)$ với mọi $n \ge 0$, và trong không gian tích $E \times F$:

  $$\|(s_n, Ts_n) - (x, y)\|_{E \times F} = \|s_n - x\|_E + \|Ts_n - y\|_F \xrightarrow{n \to \infty} 0.$$

  Vì đồ thị $G(T)$ đóng trong $E \times F$, suy ra $(x, y) \in G(T)$, tức là $y = Tx$. Do đó:

  $$\|Tx\|_F = \|y\|_F \le 2, \quad \forall x \in B_E(0, \delta).$$

  Cuối cùng, lấy bất kỳ $x \in E$:
  - Nếu $x = 0$ thì $Tx = 0$, nên $\|Tx\|_F = 0 \le \frac{4}{\delta}\|x\|_E$.
  - Nếu $x \neq 0$ thì $\|x\|_E > 0$. Đặt $\tilde{x} = \frac{\delta}{2\|x\|_E} x \in E$. Vì $\|\tilde{x}\|_E = \frac{\delta}{2} < \delta$, nên $\tilde{x} \in B_E(0, \delta)$, suy ra $\|T\tilde{x}\|_F \le 2$. Từ đó:

    $$\frac{\delta}{2\|x\|_E}\|Tx\|_F = \|T\tilde{x}\|_F \le 2 \implies \|Tx\|_F \le \frac{4}{\delta}\|x\|_E.$$

  Vậy $T$ là toán tử tuyến tính bị chặn từ $E$ vào $F$, suy ra $T$ liên tục và $T \in \mathcal{L}(E, F)$. $\blacksquare$

---

**2. Chứng minh $i_x$ là ánh xạ tuyến tính liên tục và tính $\|i_x\|$:**

Cho $E$ là không gian tuyến tính định chuẩn trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ và $E' = \mathcal{L}(E, \mathbb{K})$ với chuẩn $\|f\|_{E'} = \sup_{y \in E \setminus \{0\}} \frac{|f(y)|}{\|y\|_E}$. Cố định $x \in E$.

- **Tính xác định tốt và tính tuyến tính của $i_x : E' \to \mathbb{K}$:**
  - Với mỗi $f \in E'$, $i_x(f) = f(x) \in \mathbb{K}$, nên ánh xạ $i_x : E' \to \mathbb{K}$ xác định tốt.
  - Lấy bất kỳ $f, g \in E'$ và mọi $\alpha, \beta \in \mathbb{K}$. Theo định nghĩa phép toán tuyến tính trên không gian đối ngẫu $E'$, ta có:

    $$i_x(\alpha f + \beta g) = (\alpha f + \beta g)(x) = \alpha f(x) + \beta g(x) = \alpha\, i_x(f) + \beta\, i_x(g).$$

    Vậy $i_x : E' \to \mathbb{K}$ là ánh xạ tuyến tính.

- **Tính liên tục và đánh giá chặn trên $\|i_x\| \le \|x\|_E$:**
  Với mọi $f \in E'$, vì $f \in \mathcal{L}(E, \mathbb{K})$ bị chặn, ta có:

  $$|i_x(f)| = |f(x)| \le \|f\|_{E'} \|x\|_E = \|x\|_E \|f\|_{E'}.$$

  Vì $\|x\|_E \ge 0$ là hằng số không phụ thuộc vào $f \in E'$, nên $i_x$ là phiếm hàm tuyến tính bị chặn trên $E'$. Do đó $i_x$ liên tục trên $E'$ (tức $i_x \in E'' = \mathcal{L}(E', \mathbb{K})$) và:

  $$\|i_x\| = \sup_{f \in E' \setminus \{0\}} \frac{|i_x(f)|}{\|f\|_{E'}} \le \|x\|_E.$$

- **Tính chính xác $\|i_x\|$:**
  - *Trường hợp $x = 0$:* Với mọi $f \in E'$, vì $f$ tuyến tính nên $i_0(f) = f(0) = 0$. Do đó $\|i_0\| = 0 = \|0\|_E$.
  - *Trường hợp $x \neq 0$:* Xét không gian tuyến tính con $1$-chiều $M = \operatorname{span}\{x\} = \{\lambda x \mid \lambda \in \mathbb{K}\} \subset E$. Định nghĩa ánh xạ $g_0 : M \to \mathbb{K}$ bởi:

    $$g_0(\lambda x) = \lambda \|x\|_E, \quad \forall \lambda \in \mathbb{K}.$$

    Vì $x \neq 0$, biểu diễn mỗi phần tử thuộc $M$ dưới dạng $\lambda x$ là duy nhất, nên $g_0$ xác định tốt. Với mọi $\alpha, \beta, \lambda_1, \lambda_2 \in \mathbb{K}$:

    $$g_0\bigl(\alpha(\lambda_1 x) + \beta(\lambda_2 x)\bigr) = g_0\bigl((\alpha\lambda_1 + \beta\lambda_2)x\bigr) = (\alpha\lambda_1 + \beta\lambda_2)\|x\|_E = \alpha\, g_0(\lambda_1 x) + \beta\, g_0(\lambda_2 x),$$

    nên $g_0$ tuyến tính trên $M$. Ngoài ra, với mọi $z = \lambda x \in M$:

    $$|g_0(\lambda x)| = |\lambda| \cdot \|x\|_E = \|\lambda x\|_E = \|z\|_E.$$

    Suy ra $g_0 \in M' = \mathcal{L}(M, \mathbb{K})$ và $\|g_0\|_{M'} = \sup_{z \in M \setminus \{0\}} \frac{|g_0(z)|}{\|z\|_E} = 1$.

    Áp dụng **Định lý Hahn–Banach** (mở rộng phiếm hàm tuyến tính liên tục trên không gian định chuẩn thực hoặc phức bảo toàn chuẩn), tồn tại $f_0 \in E' = \mathcal{L}(E, \mathbb{K})$ sao cho $f_0|_M = g_0$ và $\|f_0\|_{E'} = \|g_0\|_{M'} = 1$.
    Đặc biệt, $f_0 \neq 0$ (do $\|f_0\|_{E'} = 1$) và $i_x(f_0) = f_0(x) = g_0(1 \cdot x) = \|x\|_E$. Khi đó:

    $$\|i_x\| = \sup_{f \in E' \setminus \{0\}} \frac{|i_x(f)|}{\|f\|_{E'}} \ge \frac{|i_x(f_0)|}{\|f_0\|_{E'}} = \frac{\|x\|_E}{1} = \|x\|_E.$$

- Kết hợp hai bất đẳng thức $\|i_x\| \le \|x\|_E$ và $\|i_x\| \ge \|x\|_E$, ta kết luận:

  $$\|i_x\| = \|x\|_E \quad (\forall x \in E).$$

---

### Câu 3 (3 điểm)

#### 1. Đề bài
Cho $H$ là không gian Hilbert.
1. Cho $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$. Xét xem các chuỗi sau hội tụ hay không:

   a) $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt[5]{n^3}}\right) e_n$
   \qquad\qquad
   b) $\displaystyle \sum_{n=1}^\infty \sqrt{\frac{n!}{n^n}} e_n$

2. Cho $T \in \mathcal{L}(H)$ là toán tử compact và tự liên hợp. Chứng minh phổ của $T$ là tập con của tập số thực $\mathbb{R}$.

#### 2. Kiến thức sử dụng
- **Hệ trực chuẩn và điều kiện hội tụ của chuỗi trực chuẩn trong không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 14, 16, 19 — Mục 158, 159, 162):** Trong không gian Hilbert $H$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, với $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn ($(e_i, e_j) = \delta_{ij}$) và dãy hệ số $\{c_n\}_{n=1}^\infty \subset \mathbb{K}$, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2$ hội tụ.
- **Tiêu chuẩn hội tụ chuỗi số dương:** Tiêu chuẩn so sánh dạng giới hạn với chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^p}$ (hội tụ khi $p > 1$, phân kỳ khi $p \le 1$) và tiêu chuẩn tỷ số D'Alembert ($\lim_{n \to \infty} \frac{u_{n+1}}{u_n} = L < 1 \implies \sum u_n$ hội tụ).
- **Toán tử tự liên hợp, định lý hình chiếu và phổ của toán tử (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 10, 33, 36 — Mục 156, 169, 172; `Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 45 — Mục 137):**
  - Toán tử $T \in \mathcal{L}(H)$ là *tự liên hợp* nếu $T^* = T$, tức $(Tx, y) = (x, Ty)$ với mọi $x, y \in H$.
  - Phổ $\sigma(T)$ của $T \in \mathcal{L}(H)$ (trên trường $\mathbb{C}$ trong trường hợp tổng quát) là tập các $\lambda \in \mathbb{C}$ sao cho $T - \lambda I$ không khả nghịch trong $\mathcal{L}(H)$ (tức không có nghịch đảo thuộc $\mathcal{L}(H)$).
  - Nếu $M$ là không gian con đóng của $H$ thì $H = M \oplus M^\perp$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:**
  - Thiết lập nhanh tiêu chuẩn $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H \iff \sum_{n=1}^\infty |c_n|^2 < \infty$ thông qua đẳng thức Pythagore cho tổng riêng $\|S_m - S_n\|^2 = \sum_{k=n+1}^m |c_k|^2$ và tính đầy đủ của không gian Hilbert $H$.
  - **Cảnh báo sai lầm hay gặp ở ý 1(a):** Không được nhầm lẫn sang xét sự hội tụ của chuỗi hệ số $\sum |a_n|$ (vì $a_n \sim n^{-3/5}$ có $\sum n^{-3/5}$ phân kỳ!), mà phải xét chuỗi bình phương $\sum |a_n|^2$ (với $a_n^2 \sim n^{-6/5}$ có $\frac{6}{5} > 1$ nên **hội tụ**!).
  - Ở ý 1(b), đặt $b_n = \sqrt{\frac{n!}{n^n}}$, xét chuỗi $\sum_{n=1}^\infty b_n^2 = \sum_{n=1}^\infty \frac{n!}{n^n}$ bằng tiêu chuẩn tỷ số D'Alembert cho kết quả giới hạn tỷ số bằng $\frac{1}{e} < 1$, nên chuỗi **hội tụ**.
- **Với ý 2:**
  - Phân biệt rõ trường vô hướng $\mathbb{K}$ của $H$: nếu $\mathbb{K} = \mathbb{R}$ thì phổ $\sigma(T) \subset \mathbb{R}$ ngay theo định nghĩa; nếu $\mathbb{K} = \mathbb{C}$ (khung chuẩn của lý thuyết phổ), ta cần chứng minh mọi $\lambda = \alpha + i\beta \in \mathbb{C} \setminus \mathbb{R}$ ($\alpha, \beta \in \mathbb{R}, \beta \neq 0$) không thuộc $\sigma(T)$.
  - Khai triển trực tiếp $\|(T - \lambda I)x\|^2 = \|(T - \alpha I)x\|^2 + \beta^2\|x\|^2 \ge \beta^2\|x\|^2$ nhờ tính tự liên hợp của $T - \alpha I$.
  - Từ đánh giá chặn dưới $\|(T - \lambda I)x\| \ge |\beta|\,\|x\|$, chứng minh đủ $3$ bước: (i) $T - \lambda I$ đơn ánh; (ii) $M = \operatorname{Im}(T - \lambda I)$ đóng trong $H$; (iii) $M^\perp = \{0\}$ nhờ $(T - \lambda I)^* = T - \overline{\lambda}I$ và bất đẳng thức chặn dưới viết cho $\overline{\lambda}$, suy ra $M = H$ theo Định lý hình chiếu vuông góc; cuối cùng kiểm tra $(T - \lambda I)^{-1}$ bị chặn (liên tục) với $\|(T - \lambda I)^{-1}\| \le \frac{1}{|\beta|}$.
- **Lỗi dễ mất điểm:** Chỉ chứng minh mọi *giá trị riêng* của $T$ là số thực mà quên chứng minh $\operatorname{Im}(T - \lambda I) = H$ và $(T - \lambda I)^{-1} \in \mathcal{L}(H)$ để kết luận cho toàn bộ *phổ* $\sigma(T)$.

#### 4. Lời giải chuẩn tự luận

**1. Xét sự hội tụ của các chuỗi trực chuẩn trong không gian Hilbert $H$:**

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (nếu $\mathbb{K} = \mathbb{R}$ thì $(u, v) = (v, u)$, còn nếu $\mathbb{K} = \mathbb{C}$ thì $(u, v) = \overline{(v, u)}$). Trước hết, ta thiết lập tiêu chuẩn hội tụ cho chuỗi $\sum_{n=1}^\infty c_n e_n$ với $c_n \in \mathbb{K}$ và $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$ (tức $(e_k, e_l) = \delta_{kl}$).

Đặt dãy tổng riêng $S_n = \sum_{k=1}^n c_k e_k$. Với mọi $m > n \ge 1$, do các vector $e_{n+1}, \dots, e_m$ đôi một trực giao và có chuẩn bằng $1$, ta có:

$$\|S_m - S_n\|^2 = \left\|\sum_{k=n+1}^m c_k e_k\right\|^2 = \left(\sum_{k=n+1}^m c_k e_k, \, \sum_{l=n+1}^m c_l e_l\right) = \sum_{k=n+1}^m \sum_{l=n+1}^m c_k \overline{c_l} (e_k, e_l) = \sum_{k=n+1}^m |c_k|^2.$$

Vì $H$ là không gian Hilbert (đầy đủ), ta có:

$$\sum_{n=1}^\infty c_n e_n \text{ hội tụ trong } H \iff \{S_n\} \text{ là dãy Cauchy trong } H \iff \lim_{m, n \to \infty} \sum_{k=n+1}^m |c_k|^2 = 0 \iff \sum_{n=1}^\infty |c_n|^2 < \infty.$$

Áp dụng tiêu chuẩn này cho hai chuỗi của đề bài:

- **a) Xét chuỗi $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt[5]{n^3}}\right) e_n$:**
  Đặt $a_n = \sin\left(\frac{1}{\sqrt[5]{n^3}}\right) = \sin\left(n^{-3/5}\right) \in \mathbb{R}$ với $n \ge 1$.
  - Với mọi $n \ge 1$, ta có $0 < \frac{1}{n^{3/5}} \le 1 < \pi$, suy ra $a_n > 0$ và $|a_n|^2 = a_n^2 > 0$.
  - Khi $n \to \infty$, $\frac{1}{n^{3/5}} \to 0$. Sử dụng giới hạn cơ bản $\lim_{t \to 0} \frac{\sin t}{t} = 1$, xét tỷ số giữa $a_n^2$ và $\frac{1}{n^{6/5}} > 0$:

    $$\lim_{n \to \infty} \frac{a_n^2}{\frac{1}{n^{6/5}}} = \lim_{n \to \infty} \left(\frac{\sin\left(n^{-3/5}\right)}{n^{-3/5}}\right)^2 = 1^2 = 1 \in (0, +\infty).$$

  - Vì chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^{6/5}}$ **hội tụ** (do số mũ $p = \frac{6}{5} > 1$), theo tiêu chuẩn so sánh dạng giới hạn đối với hai chuỗi số dương, chuỗi số $\sum_{n=1}^\infty |a_n|^2 = \sum_{n=1}^\infty \sin^2\left(\frac{1}{\sqrt[5]{n^3}}\right)$ **hội tụ**.
  - Theo tiêu chuẩn hội tụ chuỗi trực chuẩn ở trên, chuỗi $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt[5]{n^3}}\right) e_n$ **hội tụ** trong $H$.

- **b) Xét chuỗi $\displaystyle \sum_{n=1}^\infty \sqrt{\frac{n!}{n^n}} e_n$:**
  Đặt $b_n = \sqrt{\frac{n!}{n^n}} \in \mathbb{R}$ với $n \ge 1$.
  - Với mọi $n \ge 1$, ta có $b_n > 0$ và $|b_n|^2 = b_n^2 = \frac{n!}{n^n} > 0$.
  - Xét chuỗi số dương $\sum_{n=1}^\infty b_n^2 = \sum_{n=1}^\infty \frac{n!}{n^n}$ bằng tiêu chuẩn tỷ số D'Alembert:

    $$\frac{b_{n+1}^2}{b_n^2} = \frac{(n+1)!}{(n+1)^{n+1}} \cdot \frac{n^n}{n!} = \frac{n+1}{(n+1)^{n+1}} \cdot n^n = \frac{n^n}{(n+1)^n} = \frac{1}{\left(1 + \frac{1}{n}\right)^n}.$$

  - Cho $n \to \infty$, vì $\lim_{n \to \infty} \left(1 + \frac{1}{n}\right)^n = e$, ta thu được:

    $$\lim_{n \to \infty} \frac{b_{n+1}^2}{b_n^2} = \frac{1}{e} < 1.$$

  - Theo tiêu chuẩn D'Alembert, chuỗi số $\sum_{n=1}^\infty |b_n|^2 = \sum_{n=1}^\infty \frac{n!}{n^n}$ **hội tụ**.
  - Theo tiêu chuẩn hội tụ chuỗi trực chuẩn ở trên, chuỗi $\displaystyle \sum_{n=1}^\infty \sqrt{\frac{n!}{n^n}} e_n$ **hội tụ** trong $H$.

---

**2. Chứng minh phổ của $T$ là tập con của tập số thực $\mathbb{R}$:**

Xác định trường vô hướng $\mathbb{K}$ của không gian Hilbert $H$:
- Nếu $\mathbb{K} = \mathbb{R}$ thì theo định nghĩa, phổ $\sigma(T) \subset \mathbb{R}$ luôn được thỏa mãn.
- Xét trường hợp $H$ là không gian Hilbert **phức** ($\mathbb{K} = \mathbb{C}$) với quy ước tích vô hướng $(\cdot, \cdot)$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai, tức $(\alpha x, y) = \alpha(x, y)$, $(x, \beta y) = \overline{\beta}(x, y)$ và $(x, y) = \overline{(y, x)}$ (nếu dùng quy ước ngược lại thì chứng minh giữ nguyên chỉ đổi vị trí dấu liên hợp ở phép khai triển trung gian).
- Nếu $H = \{0\}$ thì với mọi $\lambda \in \mathbb{C}$, $T - \lambda I : \{0\} \to \{0\}$ là song ánh có nghịch đảo $0 \in \mathcal{L}(H)$, nên $\sigma(T) = \emptyset \subset \mathbb{R}$. Do đó ta xét $H \neq \{0\}$.

Theo định nghĩa, một số phức $\lambda \in \mathbb{C}$ không thuộc $\sigma(T)$ khi và chỉ khi toán tử $T - \lambda I : H \to H$ khả nghịch trong $\mathcal{L}(H)$, tức là $T - \lambda I$ là song ánh và $(T - \lambda I)^{-1} \in \mathcal{L}(H)$.

Lấy bất kỳ $\lambda \in \mathbb{C} \setminus \mathbb{R}$. Viết $\lambda = \alpha + i\beta$ với $\alpha, \beta \in \mathbb{R}$ và $\beta \neq 0$. Ta chứng minh $\lambda \notin \sigma(T)$ qua các bước sau:

- **Bước 1: Thiết lập đánh giá chặn dưới cho $\|(T - \lambda I)x\|$.**
  Vì $T$ tự liên hợp ($T^* = T$) và $\alpha \in \mathbb{R}$, với mọi $x \in H$ ta có:

  $$((T - \alpha I)x, x) = (Tx, x) - \alpha(x, x) = (x, Tx) - \alpha(x, x) = (x, (T - \alpha I)x).$$

  Khai triển bình phương chuẩn của $(T - \lambda I)x = (T - \alpha I)x - i\beta x$:

  $$\begin{aligned}
  \|(T - \lambda I)x\|^2 &= \bigl((T - \alpha I)x - i\beta x, \, (T - \alpha I)x - i\beta x\bigr) \\
  &= \|(T - \alpha I)x\|^2 + \overline{(-i\beta)}\bigl((T - \alpha I)x, x\bigr) - i\beta\bigl(x, (T - \alpha I)x\bigr) + (-i\beta)\overline{(-i\beta)}(x, x) \\
  &= \|(T - \alpha I)x\|^2 + i\beta\Bigl(\bigl((T - \alpha I)x, x\bigr) - \bigl(x, (T - \alpha I)x\bigr)\Bigr) + \beta^2 \|x\|^2 \\
  &= \|(T - \alpha I)x\|^2 + \beta^2 \|x\|^2.
  \end{aligned}$$

  Do $\|(T - \alpha I)x\|^2 \ge 0$, suy ra với mọi $x \in H$:

  $$\|(T - \lambda I)x\| \ge |\beta| \, \|x\| \quad (\text{với } |\beta| > 0). \quad (\dagger)$$

- **Bước 2: Chứng minh $T - \lambda I : H \to H$ là song ánh.**
  1. *Tính đơn ánh:* Nếu $(T - \lambda I)x = 0$, từ $(\dagger)$ suy ra $|\beta|\|x\| \le 0$. Vì $|\beta| > 0$ nên $\|x\| = 0$, hay $x = 0$. Vậy $\ker(T - \lambda I) = \{0\}$, tức $T - \lambda I$ đơn ánh.
  2. *Ảnh $M = \operatorname{Im}(T - \lambda I)$ là không gian con đóng của $H$:*
     Vì $T - \lambda I$ tuyến tính nên $M$ là không gian con tuyến tính của $H$. Lấy một dãy bất kỳ $\{y_n\}_{n=1}^\infty \subset M$ hội tụ về $y \in H$. Với mỗi $n \ge 1$, tồn tại $x_n \in H$ sao cho $y_n = (T - \lambda I)x_n$. Áp dụng $(\dagger)$ cho $x_m - x_n$, ta có:

     $$\|x_m - x_n\| \le \frac{1}{|\beta|} \|(T - \lambda I)(x_m - x_n)\| = \frac{1}{|\beta|} \|y_m - y_n\| \xrightarrow{m, n \to \infty} 0$$

     (vì $\{y_n\}$ hội tụ trong $H$ nên là dãy Cauchy). Do đó $\{x_n\}$ là dãy Cauchy trong không gian Hilbert $H$, suy ra tồn tại $x \in H$ sao cho $\lim_{n \to \infty} x_n = x$. Vì $T - \lambda I \in \mathcal{L}(H)$ liên tục nên $\lim_{n \to \infty} y_n = \lim_{n \to \infty} (T - \lambda I)x_n = (T - \lambda I)x$. Theo tính duy nhất của giới hạn, $y = (T - \lambda I)x \in M$. Vậy $M$ đóng trong $H$.
  3. *Tính toàn ánh ($M = H$):*
     Lấy bất kỳ $z \in M^\perp$. Khi đó $((T - \lambda I)x, z) = 0$ với mọi $x \in H$. Lưu ý rằng $(T - \lambda I)^* = T^* - \overline{\lambda}I = T - \overline{\lambda}I$ (vì $(Tx - \lambda x, z) = (x, Tz) - \lambda(x, z) = (x, Tz - \overline{\lambda}z)$), nên:

     $$\bigl(x, (T - \overline{\lambda}I)z\bigr) = \bigl((T - \lambda I)x, z\bigr) = 0, \quad \forall x \in H.$$

     Chọn $x = (T - \overline{\lambda}I)z \in H$, ta được $\|(T - \overline{\lambda}I)z\|^2 = 0$, tức $(T - \overline{\lambda}I)z = 0$.
     Vì $\overline{\lambda} = \alpha - i\beta$ cũng có phần ảo $-\beta$ thỏa $|-\beta| = |\beta| > 0$, áp dụng bất đẳng thức $(\dagger)$ cho $\overline{\lambda}$ thay cho $\lambda$, ta thu được:

     $$0 = \|(T - \overline{\lambda}I)z\| \ge |\beta| \, \|z\| \implies \|z\| = 0 \implies z = 0.$$

     Suy ra $M^\perp = \{0\}$. Vì $M$ là không gian con đóng của không gian Hilbert $H$, theo Định lý hình chiếu vuông góc ta có phân tích trực giao $H = M \oplus M^\perp = M \oplus \{0\} = M$. Vậy $\operatorname{Im}(T - \lambda I) = H$, tức $T - \lambda I$ toàn ánh.

- **Bước 3: Chứng minh nghịch đảo $(T - \lambda I)^{-1} \in \mathcal{L}(H)$ và kết luận.**
  Từ Bước 2, $T - \lambda I : H \to H$ là song ánh tuyến tính, nên tồn tại ánh xạ ngược tuyến tính $(T - \lambda I)^{-1} : H \to H$. Với mọi $y \in H$, đặt $x = (T - \lambda I)^{-1}y \in H$ vào bất đẳng thức $(\dagger)$, ta có:

  $$\|y\| = \|(T - \lambda I)x\| \ge |\beta| \, \|(T - \lambda I)^{-1}y\| \implies \|(T - \lambda I)^{-1}y\| \le \frac{1}{|\beta|} \|y\|.$$

  Vậy $(T - \lambda I)^{-1}$ bị chặn, suy ra $(T - \lambda I)^{-1} \in \mathcal{L}(H)$. Do đó $\lambda \notin \sigma(T)$ với mọi $\lambda \in \mathbb{C} \setminus \mathbb{R}$, nghĩa là:

  $$\sigma(T) \subset \mathbb{R}.$$

  *(Ghi chú thêm: Nhờ giả thiết $T$ compact, mọi điểm phổ khác $0$ của $T$ còn là giá trị riêng của $T$, lập thành một tập không quá đếm được gồm các số thực, và nếu đếm được thì hội tụ về $0$.)* $\blacksquare$

---

### Câu 4 (1 điểm)

#### 1. Đề bài
Cho $E, F$ là các không gian Banach và xét tập hợp $A := \{T \in \mathcal{L}(E, F) \mid T \text{ là song ánh}\}$. Chứng minh rằng $A$ là tập mở trong $\mathcal{L}(E, F)$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $\mathcal{L}(E, F)$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 30, 32 — Mục 123, 126):** Tập các toán tử tuyến tính liên tục từ $E$ vào $F$ với chuẩn $\|T\| = \sup_{\|x\|_E = 1} \|Tx\|_F$ (khi $E \neq \{0\}$) và $\|A \circ B\| \le \|A\| \cdot \|B\|$.
- **Tính liên tục của toán tử ngược (suy trực tiếp từ Định lý đồ thị đóng ở Câu 2.1):** Nếu $E, F$ là các không gian Banach và $T_0 \in \mathcal{L}(E, F)$ là song ánh thì $T_0^{-1} : F \to E$ là toán tử tuyến tính có đồ thị đóng trong $F \times E$, do đó theo Định lý đồ thị đóng, $T_0^{-1} \in \mathcal{L}(F, E)$ (tức $T_0$ là một đẳng cấu tuyến tính liên tục).
- **Tính ổn định (tính mở) của tập các đẳng cấu (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 47–48 — Định lý 6, Mục 139) và Nguyên lý điểm bất động Banach (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 69–70):** Với $T_0 \in \operatorname{Isom}(E, F)$ ($E \neq \{0\}$), mọi $T \in \mathcal{L}(E, F)$ thỏa mãn $\|T - T_0\| < \frac{1}{\|T_0^{-1}\|}$ đều là song ánh (và là đẳng cấu từ $E$ lên $F$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Xử lý trường hợp biên:**
  - Nếu $A = \emptyset$ thì hiển nhiên $A$ mở trong $\mathcal{L}(E, F)$.
  - Nếu $A \neq \emptyset$ và $E = \{0\}$: từ tồn tại song ánh $T_0 : \{0\} \to F$ suy ra $F = \{0\}$, dẫn tới $\mathcal{L}(E, F) = \{0\}$ và $A = \{0\} = \mathcal{L}(E, F)$ mở (tránh lỗi chia cho $\|T_0^{-1}\| = 0$).
- **Trường hợp chính ($A \neq \emptyset$ và $E \neq \{0\}$):**
  - Lấy $T_0 \in A$ bất kỳ. Khác với đề bài dùng từ "khả nghịch trong $\mathcal{L}(E, F)$", ở đây đề bài chỉ giả thiết "$T$ là **song ánh**". Vì vậy, bước đầu tiên bắt buộc là chứng minh $T_0^{-1}$ liên tục ($T_0^{-1} \in \mathcal{L}(F, E)$) bằng cách kiểm tra $T_0^{-1}$ có đồ thị đóng rồi áp dụng Định lý đồ thị đóng (đã chứng minh ở Câu 2.1).
  - Sau khi có $T_0^{-1} \in \mathcal{L}(F, E)$ và $\|T_0^{-1}\| > 0$, chọn bán kính $r = \frac{1}{\|T_0^{-1}\|} > 0$. Lấy $T \in B(T_0, r) \subset \mathcal{L}(E, F)$ và chứng minh $T$ là song ánh từ $E$ lên $F$ bằng Nguyên lý điểm bất động Banach (đã chứng minh ở Câu 1.2) cho ánh xạ $\Phi_y(x) = T_0^{-1}y + T_0^{-1}(T_0 - T)x$ trên không gian Banach $E$.
- **Lỗi dễ mất điểm:** Quên chứng minh $T_0^{-1}$ liên tục trước khi lấy $\frac{1}{\|T_0^{-1}\|}$; quên kiểm tra chiều ngược lại khi $Tx = y$ thì $x$ chính là điểm bất động duy nhất của $\Phi_y$ (để chứng minh $T$ là **đơn ánh**, tức là song ánh chứ không chỉ toàn ánh); quên xét trường hợp $E = \{0\}$ hoặc $A = \emptyset$.

#### 4. Lời giải chuẩn tự luận

Ta xét không gian định chuẩn $\mathcal{L}(E, F)$ trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ của hai không gian Banach $E$ và $F$.

- **Trường hợp $A = \emptyset$:** Tập rỗng $\emptyset$ luôn là tập mở trong $\mathcal{L}(E, F)$.
- **Trường hợp $A \neq \emptyset$ và $E = \{0\}$:** Lấy $T_0 \in A$. Vì $T_0 : \{0\} \to F$ là song ánh nên $F = T_0(\{0\}) = \{0\}$. Khi đó $\mathcal{L}(E, F)$ chỉ có duy nhất toán tử không $0$, nên $A = \{0\} = \mathcal{L}(E, F)$ là tập mở trong $\mathcal{L}(E, F)$.
- **Trường hợp $A \neq \emptyset$ và $E \neq \{0\}$:**
  Lấy một phần tử $T_0 \in A$ bất kỳ. Ta chứng minh tồn tại bán kính $r > 0$ sao cho hình cầu mở $B(T_0, r) = \{T \in \mathcal{L}(E, F) \mid \|T - T_0\| < r\} \subset A$.

  **Bước 1: Chứng minh $T_0^{-1} \in \mathcal{L}(F, E)$ và $\|T_0^{-1}\| > 0$.**
  Vì $T_0 : E \to F$ là ánh xạ tuyến tính và là song ánh, tồn tại ánh xạ ngược tuyến tính $T_0^{-1} : F \to E$.
  Ta kiểm tra đồ thị $G(T_0^{-1}) = \{(y, T_0^{-1}y) \mid y \in F\} \subset F \times E$ là tập đóng. Lấy dãy $\{y_n\}_{n=1}^\infty \subset F$ sao cho $y_n \to y$ trong $F$ và $T_0^{-1}y_n \to x$ trong $E$. Đặt $x_n = T_0^{-1}y_n \in E$, khi đó $y_n = T_0 x_n$ và $x_n \to x$ trong $E$. Vì $T_0 \in \mathcal{L}(E, F)$ liên tục nên:

  $$y_n = T_0 x_n \xrightarrow{n \to \infty} T_0 x \quad \text{trong } F.$$

  Theo tính duy nhất của giới hạn trong $F$, ta có $y = T_0 x$, suy ra $x = T_0^{-1}y$, tức là $(y, x) \in G(T_0^{-1})$. Vậy $G(T_0^{-1})$ đóng trong $F \times E$.
  Do $F$ và $E$ đều là các không gian Banach, áp dụng **Định lý đồ thị đóng** (đã chứng minh ở Câu 2.1) cho $T_0^{-1} : F \to E$, ta thu được $T_0^{-1} \in \mathcal{L}(F, E)$.
  Hơn nữa, vì $E \neq \{0\}$ và $T_0^{-1}(F) = E$, nên $T_0^{-1} \neq 0$, do đó $\|T_0^{-1}\| > 0$.

  **Bước 2: Chọn bán kính $r$ và chứng minh mọi $T \in B(T_0, r)$ là song ánh.**
  Đặt:

  $$r = \frac{1}{\|T_0^{-1}\|} > 0.$$

  Lấy bất kỳ $T \in B(T_0, r) \subset \mathcal{L}(E, F)$. Khi đó $\|T - T_0\| < \frac{1}{\|T_0^{-1}\|}$, nghĩa là:

  $$\|T_0^{-1}\| \cdot \|T_0 - T\| < 1.$$

  Lấy một phần tử $y \in F$ tùy ý. Xét ánh xạ $\Phi_y : E \to E$ xác định bởi:

  $$\Phi_y(x) = T_0^{-1}y + T_0^{-1}(T_0 - T)x, \quad \forall x \in E.$$

  Với mọi $x_1, x_2 \in E$, sử dụng tính tuyến tính của $T_0^{-1}$ và $T_0 - T$ cùng tính chất chuẩn của toán tử hợp thành, ta có:

  $$\begin{aligned}
  \|\Phi_y(x_1) - \Phi_y(x_2)\|_E &= \|T_0^{-1}(T_0 - T)(x_1 - x_2)\|_E \\
  &\le \|T_0^{-1}\| \cdot \|T_0 - T\| \cdot \|x_1 - x_2\|_E.
  \end{aligned}$$

  Đặt $\theta = \max\left\{\|T_0^{-1}\| \cdot \|T_0 - T\|, \, \frac{1}{2}\right\}$. Vì $0 \le \|T_0^{-1}\| \cdot \|T_0 - T\| < 1$, ta có $0 < \theta < 1$ và:

  $$\|\Phi_y(x_1) - \Phi_y(x_2)\|_E \le \theta \|x_1 - x_2\|_E, \quad \forall x_1, x_2 \in E.$$

  Do $E$ là không gian Banach (nên là không gian metric đầy đủ), $\Phi_y : E \to E$ là ánh xạ co trên không gian metric đầy $E$. Áp dụng **Định lý Banach về điểm bất động** (đã chứng minh ở Câu 1.2), tồn tại duy nhất một điểm $x^* \in E$ sao cho $\Phi_y(x^*) = x^*$.

  Ta kiểm tra quan hệ giữa phương trình $\Phi_y(x) = x$ và phương trình $Tx = y$ với mọi $x \in E$:

  $$\begin{aligned}
  \Phi_y(x) = x &\iff T_0^{-1}y + T_0^{-1}(T_0 - T)x = x \\
  &\iff T_0^{-1}y + T_0^{-1}T_0 x - T_0^{-1}Tx = x \\
  &\iff T_0^{-1}y + x - T_0^{-1}Tx = x \\
  &\iff T_0^{-1}(y - Tx) = 0 \\
  &\iff y - Tx = 0 \quad (\text{do } T_0^{-1} : F \to E \text{ là song ánh nên đơn ánh}) \\
  &\iff Tx = y.
  \end{aligned}$$

  Như vậy, với mỗi $y \in F$ bất kỳ, phương trình $Tx = y$ có **duy nhất** nghiệm $x^* \in E$. Suy ra $T : E \to F$ là một song ánh (tức $T \in A$). *(Hơn nữa, theo Bước 1, ta cũng có $T^{-1} \in \mathcal{L}(F, E)$.)*

  Vì $T \in B(T_0, r)$ tùy ý nên $B(T_0, r) \subset A$. Điều này chứng tỏ mọi $T_0 \in A$ đều là điểm trong của $A$, do đó $A$ là tập mở trong $\mathcal{L}(E, F)$. $\blacksquare$
