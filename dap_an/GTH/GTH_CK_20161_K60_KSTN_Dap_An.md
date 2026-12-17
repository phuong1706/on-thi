# Đáp Án Chi Tiết — Kỳ 20161 (K60 — KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20161_K60_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

### Câu 1

#### 1. Đề bài
1. Phát biểu và chứng minh Định lý Banach về điểm bất động của ánh xạ co.
2. Cho không gian $C[0, 1]$ với chuẩn sup, ta xét ánh xạ $T : C[0, 1] \to C[0, 1]$ xác định như sau

$$(Tf)(t) = \int_0^1 \frac{f(\tau)d\tau}{|t-\tau|^{\frac{1}{2}}} \quad \text{với mọi } t \in [0, 1] \text{ và mọi } f \in C[0, 1].$$

Chứng minh rằng:

(a) $T$ là toán tử tuyến tính liên tục.

(b) $T$ là toán tử compact.

#### 2. Kiến thức sử dụng
- **Ánh xạ co, điểm bất động và Định lý Banach (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 51–52):** Trong không gian metric $(X, d)$ (với $X \neq \emptyset$), ánh xạ $T: X \to X$ gọi là ánh xạ co nếu tồn tại hằng số $\theta \in [0, 1)$ (theo giáo trình xét $0 < \theta < 1$, còn trường hợp $\theta = 0$ suy ra ánh xạ hằng cũng thỏa mãn) sao cho $d(Tx_1, Tx_2) \le \theta d(x_1, x_2)$ với mọi $x_1, x_2 \in X$. Điểm $x^* \in X$ gọi là điểm bất động của $T$ nếu $Tx^* = x^*$. Định lý Banach khẳng định mọi ánh xạ co trên không gian metric đầy đều có điểm bất động duy nhất.
- **Không gian $C[0, 1]$ với chuẩn sup (`Tuan_1-5_Khong_gian_metric.pdf`, mục 29; `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 105):** Không gian các hàm liên tục $f: [0, 1] \to \mathbb{K}$ ($\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn) trang bị chuẩn $\|f\|_\infty = \sup_{t \in [0, 1]} |f(t)| = \max_{t \in [0, 1]} |f(t)|$ là một không gian Banach.
- **Toán tử tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 114–119):** Toán tử tuyến tính $T: X \to Y$ giữa hai không gian định chuẩn liên tục khi và chỉ khi nó bị chặn, tức là tồn tại hằng số $K \ge 0$ sao cho $\|Tf\|_Y \le K\|f\|_X$ với mọi $f \in X$.
- **Toán tử compact và Định lý Arzelà–Ascoli (`Tuan_1-5_Khong_gian_metric.pdf`, mục 56; `Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 174–175):** Toán tử tuyến tính $T: X \to Y$ giữa hai không gian Banach gọi là toán tử compact nếu $T$ biến mọi tập bị chặn $M \subset X$ thành tập compact tương đối $T(M) \subset Y$ (tức $\overline{T(M)}$ compact). Với không gian compact $[0, 1]$ và không gian đầy $\mathbb{K}$, tập con $\mathcal{F} \subset C[0, 1]$ là compact tương đối khi và chỉ khi với mỗi $t \in [0, 1]$ tập $\{g(t) \mid g \in \mathcal{F}\}$ hoàn toàn bị chặn (tương đương bị chặn trong $\mathbb{K}$) và họ $\mathcal{F}$ đồng liên tục đều trên $[0, 1]$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:** Phát biểu chính xác định nghĩa ánh xạ co, điểm bất động và giả thiết không gian metric đầy ($X \neq \emptyset$) của Định lý Banach. Khi chứng minh cần thực hiện đủ $4$ mắt xích: (i) xây dựng dãy lặp $x_{n+1} = Tx_n$ từ $x_0 \in X$ và đánh giá $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$ bằng quy nạp; (ii) chứng minh $\{x_n\}$ là dãy Cauchy nhờ tổng cấp số nhân $\sum \theta^k$; (iii) dùng tính đầy của $X$ suy ra $x_n \to x^*$ và dùng tính liên tục của $T$ (suy từ $d(Tx, Ty) \le \theta d(x, y)$) để lấy giới hạn được $Tx^* = x^*$; (iv) chứng minh tính duy nhất của $x^*$ bằng phản chứng/bất đẳng thức $(1-\theta)d(x^*, \tilde{x}) \le 0$.
- **Với ý 2(a):** Hạt nhân $K(t, \tau) = |t - \tau|^{-1/2}$ có kỳ dị tại $t = \tau$ (không liên tục trên $[0, 1]^2$), nên không thể áp dụng máy móc công thức dành cho hạt nhân liên tục. Cần phải:
  1. Kiểm tra tính xác định tốt của $(Tf)(t)$ với mọi $t \in [0, 1]$ (tích phân suy rộng hội tụ tuyệt đối do $\int_0^1 |t-\tau|^{-1/2}d\tau = 2(\sqrt{t} + \sqrt{1-t}) \le 2\sqrt{2}$).
  2. Chứng minh $Tf \in C[0, 1]$ bằng cách ước lượng trực tiếp $|(Tf)(t_1) - (Tf)(t_2)| \le 8\|f\|_\infty \sqrt{|t_1 - t_2|}$ thông qua tách đoạn $[0, 1]$ thành $[0, t_1]$, $[t_1, t_2]$ và $[t_2, 1]$.
  3. Chứng minh $T$ tuyến tính và bị chặn với $\|Tf\|_\infty \le 2\sqrt{2}\|f\|_\infty$ (thậm chí $\|T\| = 2\sqrt{2}$ đạt tại $f_0 \equiv 1$ và $t = 1/2$).
- **Với ý 2(b):** Tận dụng ngay đánh giá Hölder $|(Tf)(t_1) - (Tf)(t_2)| \le 8\|f\|_\infty \sqrt{|t_1 - t_2|}$ và đánh giá bị chặn $|(Tf)(t)| \le 2\sqrt{2}\|f\|_\infty$ để kiểm tra hai điều kiện của Định lý Arzelà–Ascoli cho ảnh $T(M)$ của một tập bị chặn bất kỳ $M \subset C[0, 1]$.
- **Lỗi dễ mất điểm:** Quên chứng minh $Tf$ liên tục (tức quên kiểm tra $T(C[0, 1]) \subset C[0, 1]$); áp dụng nhầm ước lượng $\sup_{[0, 1]^2} |K(t, \tau)|$ dù $|t-\tau|^{-1/2}$ không bị chặn; hoặc quên kiểm tra điều kiện điểm bị chặn từng điểm khi dùng Arzelà–Ascoli.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu và chứng minh Định lý Banach về điểm bất động của ánh xạ co:**

**Định nghĩa:** Cho không gian metric $(X, d)$ (với $X \neq \emptyset$). Ánh xạ $T: X \to X$ được gọi là một **ánh xạ co** trên $X$ nếu tồn tại hằng số $\theta \in [0, 1)$ sao cho

$$d(Tx_1, Tx_2) \le \theta d(x_1, x_2), \quad \forall x_1, x_2 \in X.$$

Điểm $x \in X$ được gọi là **điểm bất động** của $T$ nếu $Tx = x$.

**Định lý (Nguyên lý điểm bất động Banach):** *Mọi ánh xạ co $T$ trên không gian metric đầy $(X, d)$ đều có một điểm bất động duy nhất.*

**Chứng minh:**

- *Trường hợp $\theta = 0$:* Chọn một phần tử $x_0 \in X$ bất kỳ và đặt $x^* = Tx_0$. Khi đó

  $$0 \le d(Tx^*, x^*) = d(Tx^*, Tx_0) \le 0 \cdot d(x^*, x_0) = 0 \implies Tx^* = x^*.$$

  Nếu $\tilde{x} \in X$ cũng thỏa mãn $T\tilde{x} = \tilde{x}$ thì $0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le 0 \cdot d(x^*, \tilde{x}) = 0$, suy ra $x^* = \tilde{x}$. Vậy $x^*$ là điểm bất động duy nhất.

- *Trường hợp $0 < \theta < 1$:*
  1. **Xây dựng dãy lặp và chứng minh là dãy Cauchy:**
     Lấy một điểm $x_0 \in X$ bất kỳ. Xác định dãy $\{x_n\}_{n=0}^\infty \subset X$ theo công thức truy hồi $x_1 = Tx_0$, $x_{n+1} = Tx_n$ với mọi $n \ge 0$.
     Ta chứng minh bằng quy nạp rằng với mọi $n \ge 1$:

     $$d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0).$$

     - Với $n = 1$: $d(x_2, x_1) = d(Tx_1, Tx_0) \le \theta d(x_1, x_0)$ (đúng).
     - Giả sử bất đẳng thức đúng đến $n$, tức là $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$. Khi đó

       $$d(x_{n+2}, x_{n+1}) = d(Tx_{n+1}, Tx_n) \le \theta d(x_{n+1}, x_n) \le \theta^{n+1} d(x_1, x_0).$$

     Vậy bất đẳng thức đúng với mọi $n \ge 1$.

     Với mọi số nguyên $m > n \ge 1$, áp dụng bất đẳng thức tam giác liên tiếp, ta có

     $$d(x_m, x_n) \le \sum_{k=n}^{m-1} d(x_{k+1}, x_k) \le \left(\theta^n + \theta^{n+1} + \dots + \theta^{m-1}\right) d(x_1, x_0) = \theta^n \frac{1 - \theta^{m-n}}{1 - \theta} d(x_1, x_0) \le \frac{\theta^n}{1 - \theta} d(x_1, x_0).$$

     Vì $0 < \theta < 1$ nên $\lim_{n \to \infty} \frac{\theta^n}{1 - \theta} d(x_1, x_0) = 0$. Do đó, với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho $\frac{\theta^{N_0}}{1 - \theta} d(x_1, x_0) < \varepsilon$. Khi đó với mọi $m > n \ge N_0$ ta đều có $d(x_m, x_n) < \varepsilon$ (và khi $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$). Suy ra $\{x_n\}$ là dãy Cauchy trong $X$.

  2. **Sự tồn tại điểm bất động:**
     Vì $(X, d)$ là không gian metric đầy nên dãy Cauchy $\{x_n\}$ hội tụ đến một phần tử $x^* \in X$, tức là $\lim_{n \to \infty} x_n = x^*$.
     Từ điều kiện ánh xạ co $d(Tx, Ty) \le \theta d(x, y)$ với mọi $x, y \in X$, suy ra $T$ liên tục trên $X$ (nếu $u_n \to u$ thì $d(Tu_n, Tu) \le \theta d(u_n, u) \to 0$). Do đó, cho $n \to \infty$ trong hệ thức $x_{n+1} = Tx_n$, ta có $\lim_{n \to \infty} x_{n+1} = x^*$ và $\lim_{n \to \infty} Tx_n = Tx^*$. Theo tính duy nhất của giới hạn trong không gian metric, ta thu được

     $$Tx^* = x^*.$$

     Vậy $x^*$ là một điểm bất động của $T$.

  3. **Tính duy nhất của điểm bất động:**
     Giả sử $\tilde{x} \in X$ cũng là một điểm bất động của $T$, nghĩa là $T\tilde{x} = \tilde{x}$. Khi đó

     $$0 \le d(x^*, \tilde{x}) = d(Tx^*, T\tilde{x}) \le \theta d(x^*, \tilde{x}) \implies (1 - \theta)d(x^*, \tilde{x}) \le 0.$$

     Vì $1 - \theta > 0$ và $d(x^*, \tilde{x}) \ge 0$, bắt buộc $d(x^*, \tilde{x}) = 0$, hay $x^* = \tilde{x}$.

Vậy $T$ có điểm bất động duy nhất trong $X$. $\blacksquare$

---

**2. Chứng minh các tính chất của toán tử tích phân $T$ trên $C[0, 1]$:**

Xét không gian $C[0, 1]$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn) với chuẩn sup $\|f\|_\infty = \sup_{t \in [0, 1]} |f(t)|$.

**Bước chuẩn bị (Kiểm tra tính xác định tốt của ánh xạ $T: C[0, 1] \to C[0, 1]$):**

- Với mỗi $t \in [0, 1]$ cố định, xét tích phân suy rộng của hàm không âm $\tau \mapsto |t - \tau|^{-1/2}$ trên $[0, 1]$:

  $$\int_0^1 \frac{d\tau}{|t - \tau|^{\frac{1}{2}}} = \int_0^t (t - \tau)^{-\frac{1}{2}} d\tau + \int_t^1 (\tau - t)^{-\frac{1}{2}} d\tau = \left[-2(t - \tau)^{\frac{1}{2}}\right]_0^t + \left[2(\tau - t)^{\frac{1}{2}}\right]_t^1 = 2\sqrt{t} + 2\sqrt{1 - t}.$$

  Áp dụng bất đẳng thức Cauchy–Schwarz cho hai số $\sqrt{t}, \sqrt{1-t}$, ta có

  $$\left(\sqrt{t} + \sqrt{1 - t}\right)^2 \le (1^2 + 1^2)\bigl(t + (1 - t)\bigr) = 2 \implies 2\left(\sqrt{t} + \sqrt{1 - t}\right) \le 2\sqrt{2}.$$

  Với mọi $f \in C[0, 1]$, ta có $|f(\tau)| \le \|f\|_\infty < \infty$ trên $[0, 1]$, nên

  $$\int_0^1 \left|\frac{f(\tau)}{|t - \tau|^{\frac{1}{2}}}\right| d\tau \le \|f\|_\infty \int_0^1 \frac{d\tau}{|t - \tau|^{\frac{1}{2}}} \le 2\sqrt{2}\|f\|_\infty < \infty.$$

  Do đó tích phân xác định $(Tf)(t)$ hội tụ tuyệt đối (và tồn tại hữu hạn) tại mọi $t \in [0, 1]$.

- Tiếp theo, ta thiết lập một ước lượng mô-đun liên tục cho $Tf$. Lấy bất kỳ $t_1, t_2 \in [0, 1]$. Nếu $t_1 = t_2$ thì $|(Tf)(t_1) - (Tf)(t_2)| = 0$. Giả sử $0 \le t_1 < t_2 \le 1$, đặt $h = t_2 - t_1 > 0$. Ta có

  $$\left|(Tf)(t_1) - (Tf)(t_2)\right| \le \int_0^1 |f(\tau)| \left|\frac{1}{|t_1 - \tau|^{\frac{1}{2}}} - \frac{1}{|t_2 - \tau|^{\frac{1}{2}}}\right| d\tau \le \|f\|_\infty \int_0^1 \left||t_1 - \tau|^{-\frac{1}{2}} - |t_2 - \tau|^{-\frac{1}{2}}\right| d\tau.$$

  Tách tích phân thành ba đoạn $[0, t_1]$, $[t_1, t_2]$ và $[t_2, 1]$:

  1. Trên $[0, t_1]$: do $\tau \le t_1 < t_2$, ta có $0 \le t_1 - \tau < t_2 - \tau$, suy ra $(t_1 - \tau)^{-1/2} > (t_2 - \tau)^{-1/2}$ (tại $\tau < t_1$). Vì vậy

     $$\int_0^{t_1} \left|(t_1 - \tau)^{-\frac{1}{2}} - (t_2 - \tau)^{-\frac{1}{2}}\right| d\tau = \int_0^{t_1} \left[(t_1 - \tau)^{-\frac{1}{2}} - (t_2 - \tau)^{-\frac{1}{2}}\right] d\tau = \left[-2\sqrt{t_1 - \tau} + 2\sqrt{t_2 - \tau}\right]_0^{t_1} = 2\sqrt{t_2 - t_1} + 2\sqrt{t_1} - 2\sqrt{t_2} \le 2\sqrt{t_2 - t_1}$$

     (vì $\sqrt{t_1} - \sqrt{t_2} < 0$).

  2. Trên $[t_2, 1]$: do $\tau \ge t_2 > t_1$, ta có $0 \le \tau - t_2 < \tau - t_1$, suy ra $(\tau - t_2)^{-1/2} > (\tau - t_1)^{-1/2}$ (tại $\tau > t_2$). Vì vậy

     $$\int_{t_2}^1 \left|(\tau - t_1)^{-\frac{1}{2}} - (\tau - t_2)^{-\frac{1}{2}}\right| d\tau = \int_{t_2}^1 \left[(\tau - t_2)^{-\frac{1}{2}} - (\tau - t_1)^{-\frac{1}{2}}\right] d\tau = \left[2\sqrt{\tau - t_2} - 2\sqrt{\tau - t_1}\right]_{t_2}^1 = 2\sqrt{1 - t_2} - 2\sqrt{1 - t_1} + 2\sqrt{t_2 - t_1} \le 2\sqrt{t_2 - t_1}$$

     (vì $1 - t_2 < 1 - t_1 \implies \sqrt{1 - t_2} - \sqrt{1 - t_1} < 0$).

  3. Trên $[t_1, t_2]$: dùng bất đẳng thức $|a - b| \le |a| + |b|$, ta có

     $$\int_{t_1}^{t_2} \left||t_1 - \tau|^{-\frac{1}{2}} - |t_2 - \tau|^{-\frac{1}{2}}\right| d\tau \le \int_{t_1}^{t_2} (\tau - t_1)^{-\frac{1}{2}} d\tau + \int_{t_1}^{t_2} (t_2 - \tau)^{-\frac{1}{2}} d\tau = 2\sqrt{t_2 - t_1} + 2\sqrt{t_2 - t_1} = 4\sqrt{t_2 - t_1}.$$

  Cộng cả ba đoạn lại và lưu ý tính đối xứng giữa $t_1, t_2$, ta thu được bất đẳng thức đúng với mọi $t_1, t_2 \in [0, 1]$ và mọi $f \in C[0, 1]$:

  $$\left|(Tf)(t_1) - (Tf)(t_2)\right| \le 8\|f\|_\infty \sqrt{|t_1 - t_2|}. \quad (*)$$

  Từ $(*)$, với mỗi $f \in C[0, 1]$ cố định, khi $t_1 \to t_2$ trong $[0, 1]$ ta có $|(Tf)(t_1) - (Tf)(t_2)| \to 0$, nên $Tf$ liên tục trên $[0, 1]$, tức là $Tf \in C[0, 1]$. Vậy $T: C[0, 1] \to C[0, 1]$ được xác định tốt.

**(a) Chứng minh $T$ là toán tử tuyến tính liên tục:**

- **Tính tuyến tính:** Với mọi $f, g \in C[0, 1]$, mọi $\alpha, \beta \in \mathbb{K}$ và mọi $t \in [0, 1]$, nhờ tính tuyến tính của tích phân hội tụ tuyệt đối:

  $$\bigl(T(\alpha f + \beta g)\bigr)(t) = \int_0^1 \frac{\alpha f(\tau) + \beta g(\tau)}{|t - \tau|^{\frac{1}{2}}} d\tau = \alpha \int_0^1 \frac{f(\tau)}{|t - \tau|^{\frac{1}{2}}} d\tau + \beta \int_0^1 \frac{g(\tau)}{|t - \tau|^{\frac{1}{2}}} d\tau = \alpha (Tf)(t) + \beta (Tg)(t).$$

  Do đó $T(\alpha f + \beta g) = \alpha Tf + \beta Tg$, vậy $T$ là toán tử tuyến tính.

- **Tính liên tục (bị chặn):** Với mọi $f \in C[0, 1]$ và mọi $t \in [0, 1]$, từ đánh giá ở bước chuẩn bị ta có

  $$\left|(Tf)(t)\right| \le \int_0^1 \frac{|f(\tau)|}{|t - \tau|^{\frac{1}{2}}} d\tau \le 2\sqrt{2}\|f\|_\infty.$$

  Lấy cận trên đúng theo $t \in [0, 1]$, ta được

  $$\|Tf\|_\infty = \sup_{t \in [0, 1]} |(Tf)(t)| \le 2\sqrt{2}\|f\|_\infty, \quad \forall f \in C[0, 1].$$

  Vậy $T$ là toán tử tuyến tính bị chặn, do đó $T$ liên tục trên $C[0, 1]$ (hơn nữa, chọn $f_0(t) \equiv 1$ thì $\|f_0\|_\infty = 1$ và $(Tf_0)(1/2) = 2\sqrt{2}$, nên thực tế $\|T\| = 2\sqrt{2}$).

**(b) Chứng minh $T$ là toán tử compact:**

Vì $C[0, 1]$ là không gian Banach, để chứng minh $T$ là toán tử compact, ta lấy một tập bị chặn bất kỳ $M \subset C[0, 1]$ (tức tồn tại $R > 0$ sao cho $\|f\|_\infty \le R$ với mọi $f \in M$) và chứng minh tập ảnh $\mathcal{F} = T(M) \subset C[0, 1]$ là tập compact tương đối theo Định lý Arzelà–Ascoli.

Không gian nền $[0, 1]$ là tập compact trong $\mathbb{R}$ và không gian giá trị $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ là không gian đầy. Ta kiểm tra hai điều kiện của Định lý Arzelà–Ascoli cho họ $\mathcal{F} = T(M)$:

1. **Tính hoàn toàn bị chặn tại từng điểm:** Với mọi $t \in [0, 1]$ cố định và mọi $g = Tf \in \mathcal{F}$ (với $f \in M$), ta có

   $$|g(t)| = |(Tf)(t)| \le 2\sqrt{2}\|f\|_\infty \le 2\sqrt{2}R.$$

   Do đó tập $\{g(t) \mid g \in \mathcal{F}\}$ bị chặn trong không gian hữu hạn chiều $\mathbb{K}$, nên nó hoàn toàn bị chặn trong $\mathbb{K}$.

2. **Tính đồng liên tục đều trên $[0, 1]$:** Cho $\varepsilon > 0$ tùy ý. Chọn

   $$\delta = \left(\frac{\varepsilon}{8R + 1}\right)^2 > 0.$$

   Khi đó, với mọi $t_1, t_2 \in [0, 1]$ thỏa mãn $|t_1 - t_2| < \delta$ và với mọi $g = Tf \in \mathcal{F}$ ($f \in M$), áp dụng bất đẳng thức $(*)$ ta có

   $$|g(t_1) - g(t_2)| = |(Tf)(t_1) - (Tf)(t_2)| \le 8\|f\|_\infty \sqrt{|t_1 - t_2|} < 8R \cdot \frac{\varepsilon}{8R + 1} < \varepsilon.$$

   Suy ra họ $\mathcal{F} = T(M)$ đồng liên tục đều trên $[0, 1]$.

Theo Định lý Arzelà–Ascoli, $\mathcal{F} = T(M)$ là tập compact tương đối trong $C[0, 1]$. Vì điều này đúng với mọi tập bị chặn $M \subset C[0, 1]$, ta kết luận $T$ là toán tử compact. $\blacksquare$

---

### Câu 2

#### 1. Đề bài
Cho $X$ là không gian Banach trên trường $\mathbb{K}$, $X'$ là không gian đối ngẫu của $X$.
1. Cho $S \in \mathcal{L}(X)$ sao cho $\operatorname{Im} S$ là tập đóng. Chứng minh rằng

$$\operatorname{Im} S = (\ker S')_\perp.$$

2. Cho $M \subset X'$. Chứng minh rằng, $M$ là tập bị chặn khi và chỉ khi

$$\forall x \in X, \text{ tập hợp } \{x'(x) \mid x' \in M\} \text{ là tập bị chặn trong } \mathbb{K}.$$

3. Cho $D$ là không gian con của $X$, cho $Y$ là không gian Banach và $T : D \to Y$ là ánh xạ tuyến tính đóng. Chứng minh rằng, nếu $T$ là toàn ánh thì $T$ là ánh xạ mở.

#### 2. Kiến thức sử dụng
- **Không gian đối ngẫu, toán tử liên hợp trong không gian định chuẩn và không gian triệt tiêu (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 127):** Với không gian định chuẩn $X$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, $X' = \mathcal{L}(X, \mathbb{K})$ là không gian đối ngẫu (liên hợp) của $X$. Với $S \in \mathcal{L}(X)$, toán tử liên hợp (đối ngẫu) $S': X' \to X'$ được xác định bởi $(S'x')(x) = x'(Sx)$ với mọi $x \in X, x' \in X'$. Với tập $N \subset X'$, ký hiệu $N_\perp = \{x \in X \mid x'(x) = 0, \ \forall x' \in N\}$.
- **Định lý Hahn–Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 128):** Nếu $M_1$ là không gian con tuyến tính của không gian định chuẩn $X$ trên $\mathbb{K}$ và $f_0 \in M_1'$, thì tồn tại $x' \in X'$ mở rộng $f_0$ (tức $x'|_{M_1} = f_0$) sao cho $\|x'\|_{X'} = \|f_0\|_{M_1'}$.
- **Nguyên lý Cantor và Định lý phạm trù Baire (`Tuan_1-5_Khong_gian_metric.pdf`, mục 31–32):** Trong không gian metric đầy, mọi dãy hình cầu đóng thắt dần đều có một điểm chung duy nhất. Hệ quả là nếu một không gian metric đầy bằng hợp đếm được các tập đóng $X = \bigcup_{n=1}^\infty F_n$ thì tồn tại ít nhất một $n_0$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$.
- **Nguyên lý bị chặn đều (Định lý Banach–Steinhaus) & Định lý ánh xạ mở cho toán tử tuyến tính đóng:** Áp dụng trực tiếp Định lý phạm trù Baire cho không gian Banach $X$ (ý 2) và cho không gian Banach $Y$ kết hợp với tính đầy của $X$ và tính đóng của đồ thị $G(T) = \{(x, Tx) \mid x \in D\} \subset X \times Y$ (ý 3).

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:** Chứng minh bằng hai bao hàm thức:
  - Chiều $\operatorname{Im} S \subset (\ker S')_\perp$: lấy $y = Sx \in \operatorname{Im} S$ và $x' \in \ker S'$, tính trực tiếp $x'(y) = x'(Sx) = (S'x')(x) = 0$.
  - Chiều $(\ker S')_\perp \subset \operatorname{Im} S$: chứng minh phản chứng; giả sử $x_0 \in (\ker S')_\perp \setminus \operatorname{Im} S$. Vì $\operatorname{Im} S$ là không gian con đóng, $d = \operatorname{dist}(x_0, \operatorname{Im} S) > 0$. Xây dựng tường minh phiếm hàm tuyến tính bị chặn $f_0$ trên $\operatorname{Im} S \oplus \mathbb{K}x_0$ sao cho $f_0|_{\operatorname{Im} S} = 0$ và $f_0(x_0) = d > 0$, rồi dùng Định lý Hahn–Banach mở rộng thành $x' \in X'$. Khi đó $x' \in \ker S'$ nhưng $x'(x_0) = d \neq 0$, mâu thuẫn.
- **Với ý 2:** Đây chính là dạng đặc trưng của Định lý Banach–Steinhaus (Nguyên lý bị chặn đều) cho họ phiếm hàm $M \subset X'$. Chiều thuận suy trực tiếp từ $|x'(x)| \le \|x'\|\|x\|$. Chiều đảo cần chứng minh đầy đủ từ Định lý phạm trù Baire (với các tập đóng $F_n = \{x \in X \mid |x'(x)| \le n, \ \forall x' \in M\}$) kết hợp chứng minh ngắn gọn bước Baire qua dãy hình cầu đóng thắt dần để bài làm tự khép kín, không bỏ qua bước nền tảng. Cần lưu ý xét riêng trường hợp $X = \{0\}$ khi đánh giá chuẩn toán tử.
- **Với ý 3:** Đề bài chỉ cho $D$ là không gian con của $X$ (không giả thiết $D$ đóng trong $X$), nhưng $T: D \to Y$ là ánh xạ tuyến tính đóng (đồ thị $G(T)$ đóng trong $X \times Y$) và $X, Y$ là các không gian Banach. Ta chứng minh $T$ là ánh xạ mở bằng $3$ bước:
  1. Dùng tính toàn ánh $T(D) = Y$ và tính đầy của $Y$ (phạm trù Baire) để tìm $\eta_0 > 0$ sao cho $B_Y(0, \eta_0) \subset \overline{T(B_D(0, r/4))}$ (từ đó suy ra $B_Y(0, \eta_0/2^k) \subset \overline{T(B_D(0, r/2^{k+2}))}$).
  2. Với $y \in B_Y(0, \eta_0)$, dựng dãy $\{x_k\} \subset D$ sao cho $\|x_k\|_X < r/2^{k+1}$ và $\|y - \sum_{j=1}^k Tx_j\|_Y < \eta_0/2^k$. Nhờ **$X$ Banach**, tổng riêng $s_k = \sum_{j=1}^k x_j \in D$ hội tụ trong $X$ về $x$ với $\|x\|_X \le r/2 < r$; đồng thời $Ts_k \to y$ trong $Y$. Nhờ **$T$ đóng**, suy ra $x \in D$ và $Tx = y$, do đó $B_Y(0, \eta_0) \subset T(B_D(0, r))$.
  3. Từ tính bao hàm cho hình cầu tâm $0$ và tính tuyến tính, suy ra ảnh $T(U)$ của mọi tập mở $U \subset D$ là mở trong $Y$.
- **Lỗi dễ mất điểm:** Ở ý 1 không chứng minh $d > 0$ hoặc không chứng minh $f_0$ bị chặn trên $\operatorname{Im} S \oplus \mathbb{K}x_0$; ở ý 2 chỉ ghi "theo định lý Banach–Steinhaus suy ra đpcm" mà không chứng minh; ở ý 3 nhầm $D$ là không gian Banach (tức tưởng $D$ đóng trong $X$) hoặc quên sử dụng tính đóng của $T$ khi chuyển qua giới hạn $s_k \to x, Ts_k \to y$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh $\operatorname{Im} S = (\ker S')_\perp$ khi $\operatorname{Im} S$ đóng:**

Theo định nghĩa, toán tử liên hợp $S' \in \mathcal{L}(X')$ xác định bởi $(S'x')(x) = x'(Sx)$ với mọi $x \in X$ và $x' \in X'$. Do đó

$$\ker S' = \{x' \in X' \mid S'x' = 0\} = \{x' \in X' \mid x'(Sx) = 0, \ \forall x \in X\},$$

$$(\ker S')_\perp = \{x \in X \mid x'(x) = 0, \ \forall x' \in \ker S'\}.$$

- **Chứng minh $\operatorname{Im} S \subset (\ker S')_\perp$:**
  Lấy $y \in \operatorname{Im} S$ bất kỳ. Khi đó tồn tại $x \in X$ sao cho $y = Sx$. Với mọi $x' \in \ker S'$, ta có $S'x' = 0$, nên

  $$x'(y) = x'(Sx) = (S'x')(x) = 0.$$

  Vì đẳng thức này đúng với mọi $x' \in \ker S'$, suy ra $y \in (\ker S')_\perp$. Vậy $\operatorname{Im} S \subset (\ker S')_\perp$.

- **Chứng minh $(\ker S')_\perp \subset \operatorname{Im} S$:**
  Đặt $E = \operatorname{Im} S$. Vì $S$ là ánh xạ tuyến tính và theo giả thiết $E$ là tập đóng, $E$ là một không gian con tuyến tính đóng của $X$.
  Giả sử phản chứng rằng tồn tại $x_0 \in (\ker S')_\perp$ nhưng $x_0 \notin E$.

  Xét khoảng cách từ $x_0$ tới $E$:

  $$d = \operatorname{dist}(x_0, E) = \inf_{y \in E} \|x_0 - y\|.$$

  Ta khẳng định $d > 0$. Thật vậy, hiển nhiên $d \ge 0$; nếu $d = 0$ thì tồn tại dãy $\{y_n\}_{n=1}^\infty \subset E$ sao cho $\lim_{n \to \infty} \|x_0 - y_n\| = 0$, tức là $y_n \to x_0$. Vì $E$ đóng nên $x_0 \in E$, trái với giả thiết $x_0 \notin E$. Do đó $d > 0$.

  Xét không gian con tuyến tính $E_1 = E + \mathbb{K}x_0 = \{y + \lambda x_0 \mid y \in E, \ \lambda \in \mathbb{K}\} \subset X$. Vì $x_0 \notin E$, mọi phần tử $z \in E_1$ biểu diễn **duy nhất** dưới dạng $z = y + \lambda x_0$ với $y \in E, \lambda \in \mathbb{K}$ (nếu $y_1 + \lambda_1 x_0 = y_2 + \lambda_2 x_0$ với $\lambda_1 \neq \lambda_2$ thì $x_0 = (\lambda_1 - \lambda_2)^{-1}(y_2 - y_1) \in E$, vô lý).

  Xác định phiếm hàm $f_0 : E_1 \to \mathbb{K}$ bởi

  $$f_0(y + \lambda x_0) = \lambda d, \quad \forall y \in E, \ \forall \lambda \in \mathbb{K}.$$

  - Tính tuyến tính của $f_0$ suy từ tính duy nhất của biểu diễn $y + \lambda x_0$: với $z_1 = y_1 + \lambda_1 x_0$, $z_2 = y_2 + \lambda_2 x_0$ và $\alpha, \beta \in \mathbb{K}$, ta có $\alpha z_1 + \beta z_2 = (\alpha y_1 + \beta y_2) + (\alpha\lambda_1 + \beta\lambda_2)x_0$ với $\alpha y_1 + \beta y_2 \in E$, nên

    $$f_0(\alpha z_1 + \beta z_2) = (\alpha\lambda_1 + \beta\lambda_2)d = \alpha f_0(z_1) + \beta f_0(z_2).$$

  - Tính bị chặn của $f_0$ trên $E_1$:
    - Nếu $\lambda = 0$ thì $|f_0(y)| = 0 \le \|y\|$.
    - Nếu $\lambda \neq 0$ thì $-\frac{y}{\lambda} \in E$, do đó theo định nghĩa của $d$:

      $$\|y + \lambda x_0\| = |\lambda| \left\|x_0 - \left(-\frac{y}{\lambda}\right)\right\| \ge |\lambda| d = |f_0(y + \lambda x_0)|.$$

    Vậy $|f_0(z)| \le \|z\|$ với mọi $z \in E_1$, tức là $f_0 \in E_1'$ với $\|f_0\| \le 1$.

  Áp dụng **Định lý Hahn–Banach** cho không gian con $E_1 \subset X$ và phiếm hàm $f_0 \in E_1'$, tồn tại phiếm hàm tuyến tính liên tục $x' \in X'$ sao cho $x'|_{E_1} = f_0$ và $\|x'\|_{X'} = \|f_0\|_{E_1'} \le 1$.
  Khi đó:
  - Với mọi $x \in X$, vì $Sx \in E \subset E_1$, ta có $(S'x')(x) = x'(Sx) = f_0(Sx + 0 \cdot x_0) = 0$. Suy ra $S'x' = 0$, tức là $x' \in \ker S'$.
  - Tuy nhiên, $x'(x_0) = f_0(0 + 1 \cdot x_0) = d > 0$, nghĩa là $x'(x_0) \neq 0$, mâu thuẫn với giả thiết $x_0 \in (\ker S')_\perp$.

  Điều mâu thuẫn chứng tỏ $x_0 \in E = \operatorname{Im} S$. Vậy $(\ker S')_\perp \subset \operatorname{Im} S$.

Kết hợp hai chiều bao hàm, ta có $\operatorname{Im} S = (\ker S')_\perp$.

---

**2. Chứng minh điều kiện cần và đủ để $M \subset X'$ bị chặn:**

- **Chiều thuận ($\Rightarrow$):**
  Giả sử $M \subset X'$ là tập bị chặn trong $X'$. Khi đó tồn tại hằng số $C \ge 0$ sao cho $\|x'\|_{X'} \le C$ với mọi $x' \in M$.
  Với mỗi $x \in X$ cố định và mọi $x' \in M$, theo định nghĩa chuẩn của phiếm hàm $x'$, ta có

  $$|x'(x)| \le \|x'\|_{X'} \cdot \|x\|_X \le C\|x\|_X.$$

  Vì $C\|x\|_X$ là hằng số hữu hạn không phụ thuộc vào $x' \in M$, tập hợp $\{x'(x) \mid x' \in M\}$ là tập bị chặn trong $\mathbb{K}$.

- **Chiều đảo ($\Leftarrow$):**
  Giả sử với mọi $x \in X$, tập hợp $\{x'(x) \mid x' \in M\}$ bị chặn trong $\mathbb{K}$, tức là $\sup_{x' \in M} |x'(x)| < \infty$ với mọi $x \in X$. Nếu $M = \emptyset$ thì $M$ hiển nhiên bị chặn; nếu $X = \{0\}$ thì $X' = \{0\}$ và $M \subset \{0\}$ cũng bị chặn. Xét trường hợp $M \neq \emptyset$ và $X \neq \{0\}$.

  Với mỗi số nguyên dương $n \ge 1$, đặt

  $$F_n = \{x \in X \mid |x'(x)| \le n, \ \forall x' \in M\} = \bigcap_{x' \in M} \{x \in X \mid |x'(x)| \le n\}.$$

  1. Với mỗi $x' \in M$, ánh xạ $x \mapsto |x'(x)|$ là hàm thực liên tục trên $X$, nên tạo ảnh của tập đóng $[0, n] \subset \mathbb{R}$ là $\{x \in X \mid |x'(x)| \le n\}$ đóng trong $X$. Giao của một họ bất kỳ các tập đóng là tập đóng, suy ra $F_n$ là **tập đóng** trong $X$ với mọi $n \ge 1$.
  2. Với mỗi $x \in X$, do $\sup_{x' \in M} |x'(x)| < \infty$, tồn tại $n \in \mathbb{N}^*$ sao cho $\sup_{x' \in M} |x'(x)| \le n$, tức là $x \in F_n$. Do đó

     $$X = \bigcup_{n=1}^\infty F_n.$$

  3. Ta chứng minh tồn tại $n_0 \in \mathbb{N}^*$ sao cho $F_{n_0}$ có điểm trong ($\operatorname{int}(F_{n_0}) \neq \emptyset$) bằng cách áp dụng Định lý phạm trù Baire trên không gian Banach (đầy) $X$. Thật vậy, giả sử phản chứng rằng $\operatorname{int}(F_n) = \emptyset$ với mọi $n \ge 1$.
     - Vì $F_1$ đóng và $\operatorname{int}(F_1) = \emptyset$, tập mở $B(0, 1) \not\subset F_1$, nên tồn tại $a_1 \in B(0, 1) \setminus F_1$. Do $X \setminus F_1$ mở và $B(0, 1)$ mở, tồn tại $r_1 \in (0, 1/2)$ sao cho $\overline{B}(a_1, r_1) \subset B(0, 1) \setminus F_1$.
     - Quy nạp, nếu đã chọn $\overline{B}(a_k, r_k)$ với $0 < r_k < 2^{-k}$, do $\operatorname{int}(F_{k+1}) = \emptyset$ nên $B(a_k, r_k) \not\subset F_{k+1}$, chọn được $a_{k+1} \in B(a_k, r_k) \setminus F_{k+1}$ và $r_{k+1} \in (0, 2^{-(k+1)})$ sao cho $\overline{B}(a_{k+1}, r_{k+1}) \subset B(a_k, r_k) \setminus F_{k+1} \subset \overline{B}(a_k, r_k)$.
     - Dãy hình cầu đóng $\{\overline{B}(a_k, r_k)\}_{k=1}^\infty$ thắt dần ($\overline{B}(a_{k+1}, r_{k+1}) \subset \overline{B}(a_k, r_k)$ và $r_k \to 0$) trong không gian đầy $X$, nên theo Nguyên lý Cantor tồn tại điểm $a \in \bigcap_{k=1}^\infty \overline{B}(a_k, r_k)$. Khi đó $a \notin F_k$ với mọi $k \ge 1$, mâu thuẫn với $X = \bigcup_{k=1}^\infty F_k$.

  Vậy tồn tại $n_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$. Khi đó tồn tại $x_0 \in F_{n_0}$ và $r > 0$ sao cho hình cầu đóng $\overline{B}(x_0, r) = \{x \in X \mid \|x - x_0\|_X \le r\} \subset F_{n_0}$.

  Lấy bất kỳ $x \in X$ với $\|x\|_X \le 1$. Khi đó $\|(x_0 + rx) - x_0\|_X = r\|x\|_X \le r$, nên $x_0 + rx \in \overline{B}(x_0, r) \subset F_{n_0}$. Vì $x_0 \in F_{n_0}$ và $x_0 + rx \in F_{n_0}$, với mọi $x' \in M$ ta có

  $$r|x'(x)| = |x'(rx)| = |x'(x_0 + rx) - x'(x_0)| \le |x'(x_0 + rx)| + |x'(x_0)| \le n_0 + n_0 = 2n_0.$$

  Chia hai vế cho $r > 0$, ta thu được $|x'(x)| \le \frac{2n_0}{r}$ với mọi $x \in X$ thỏa mãn $\|x\|_X \le 1$ và mọi $x' \in M$. Suy ra

  $$\|x'\|_{X'} = \sup_{\|x\|_X \le 1} |x'(x)| \le \frac{2n_0}{r}, \quad \forall x' \in M.$$

  Vậy $M$ là tập bị chặn trong $X'$.

---

**3. Chứng minh $T: D \to Y$ tuyến tính đóng, toàn ánh là ánh xạ mở:**

Ở đây $D$ được trang bị metric cảm sinh từ chuẩn $\|\cdot\|_X$ của $X$. Cần chứng minh với mọi tập mở $U$ trong $D$, ảnh $T(U)$ là tập mở trong $Y$.

**Bước 1: Chứng minh với mọi $r > 0$, tồn tại $\eta_0 > 0$ sao cho $B_Y(0, \eta_0) \subset \overline{T\bigl(B_D(0, r/4)\bigr)}$, trong đó $B_D(0, \rho) = \{x \in D \mid \|x\|_X < \rho\}$.**

Cố định $r > 0$. Với mọi $x \in D$, tồn tại $n \in \mathbb{N}^*$ sao cho $\|x\|_X < \frac{nr}{8}$, nên $D = \bigcup_{n=1}^\infty B_D\left(0, \frac{nr}{8}\right)$. Vì $T: D \to Y$ là toàn ánh, ta có

$$Y = T(D) = \bigcup_{n=1}^\infty T\left(B_D\left(0, \frac{nr}{8}\right)\right) = \bigcup_{n=1}^\infty \overline{T\left(B_D\left(0, \frac{nr}{8}\right)\right)}.$$

Vì $Y$ là không gian Banach (không gian metric đầy), áp dụng Định lý phạm trù Baire (lập luận hoàn toàn tương tự qua dãy hình cầu đóng thắt dần như ở ý 2), tồn tại $n_0 \in \mathbb{N}^*$ sao cho tập đóng $\overline{T\left(B_D\left(0, \frac{n_0 r}{8}\right)\right)}$ có phần trong khác rỗng.

Xét phép vị tự $h: Y \to Y$, $h(y) = \frac{1}{n_0} y$. Đây là một phép đồng phôi từ $Y$ lên $Y$ và nhờ tính tuyến tính của $T$:

$$h\left(T\left(B_D\left(0, \frac{n_0 r}{8}\right)\right)\right) = T\left(\frac{1}{n_0} B_D\left(0, \frac{n_0 r}{8}\right)\right) = T\left(B_D\left(0, \frac{r}{8}\right)\right).$$

Vì đồng phôi bảo toàn bao đóng và tập mở, tập $\overline{T\left(B_D\left(0, \frac{r}{8}\right)\right)}$ cũng có phần trong khác rỗng. Do đó tồn tại $y_0 \in Y$ và $\eta_0 > 0$ sao cho

$$B_Y(y_0, \eta_0) \subset \overline{T\left(B_D\left(0, \frac{r}{8}\right)\right)}.$$

Lấy bất kỳ $y \in B_Y(0, \eta_0)$. Khi đó $y_0 + y \in B_Y(y_0, \eta_0) \subset \overline{T(B_D(0, r/8))}$ và $y_0 \in \overline{T(B_D(0, r/8))}$. Suy ra tồn tại các dãy $\{u_k\}_{k=1}^\infty, \{v_k\}_{k=1}^\infty \subset B_D(0, r/8)$ sao cho

$$\lim_{k \to \infty} Tu_k = y_0 + y \quad \text{và} \quad \lim_{k \to \infty} Tv_k = y_0 \quad \text{trong } Y.$$

Đặt $w_k = u_k - v_k \in D$. Ta có $\|w_k\|_X \le \|u_k\|_X + \|v_k\|_X < \frac{r}{8} + \frac{r}{8} = \frac{r}{4}$, nên $w_k \in B_D(0, r/4)$, và $Tw_k = Tu_k - Tv_k \to (y_0 + y) - y_0 = y$ trong $Y$. Vì vậy $y \in \overline{T(B_D(0, r/4))}$. Vậy

$$B_Y(0, \eta_0) \subset \overline{T\left(B_D\left(0, \frac{r}{4}\right)\right)}.$$

Hơn nữa, với mọi $k \ge 0$, bằng phép co giãn $y \mapsto 2^k y$ và tính tuyến tính của $T$, từ bao hàm thức trên suy ra

$$B_Y\left(0, \frac{\eta_0}{2^k}\right) \subset \overline{T\left(B_D\left(0, \frac{r}{2^{k+2}}\right)\right)}, \quad \forall k \ge 0. \quad (**)$$

**Bước 2: Chứng minh $B_Y(0, \eta_0) \subset T\bigl(B_D(0, r)\bigr)$.**

Lấy bất kỳ $y \in B_Y(0, \eta_0)$. Ta xây dựng bằng quy nạp dãy $\{x_k\}_{k=1}^\infty \subset D$ sao cho với mọi $k \ge 1$:

$$x_k \in B_D\left(0, \frac{r}{2^{k+1}}\right) \quad \text{và} \quad \left\|y - \sum_{j=1}^k Tx_j\right\|_Y < \frac{\eta_0}{2^k}.$$

- Với $k = 1$: do $y \in B_Y(0, \eta_0) \subset \overline{T(B_D(0, r/4))}$, theo định nghĩa bao đóng tồn tại $x_1 \in B_D(0, r/4)$ sao cho $\|y - Tx_1\|_Y < \frac{\eta_0}{2}$.
- Giả sử đã chọn được $x_1, \dots, x_k$ thỏa mãn điều kiện trên. Đặt $y_k = y - \sum_{j=1}^k Tx_j$. Theo giả thiết quy nạp, $\|y_k\|_Y < \frac{\eta_0}{2^k}$, tức là $y_k \in B_Y(0, \eta_0 / 2^k)$. Áp dụng $(**)$, tồn tại $x_{k+1} \in B_D(0, r/2^{k+2})$ sao cho

  $$\|y_k - Tx_{k+1}\|_Y = \left\|y - \sum_{j=1}^{k+1} Tx_j\right\|_Y < \frac{\eta_0}{2^{k+1}}.$$

Xét dãy tổng riêng $s_k = \sum_{j=1}^k x_j \in D$ (vì $D$ là không gian con của $X$).
- Với mọi $m > n \ge 1$:

  $$\|s_m - s_n\|_X = \left\|\sum_{j=n+1}^m x_j\right\|_X \le \sum_{j=n+1}^m \|x_j\|_X < \sum_{j=n+1}^m \frac{r}{2^{j+1}} < \frac{r}{2^{n+1}} \xrightarrow{n \to \infty} 0.$$

  Do đó $\{s_k\}$ là dãy Cauchy trong không gian Banach $X$, nên tồn tại $x \in X$ sao cho $\lim_{k \to \infty} s_k = x$ trong $X$. Hơn nữa, theo tính liên tục của chuẩn:

  $$\|x\|_X = \lim_{k \to \infty} \|s_k\|_X \le \lim_{k \to \infty} \sum_{j=1}^k \frac{r}{2^{j+1}} = \frac{r}{2} < r.$$

- Mặt khác, do $T$ tuyến tính nên $Ts_k = \sum_{j=1}^k Tx_j$, và theo cách chọn dãy ta có

  $$\|y - Ts_k\|_Y < \frac{\eta_0}{2^k} \xrightarrow{k \to \infty} 0 \implies \lim_{k \to \infty} Ts_k = y \quad \text{trong } Y.$$

- Vì $T: D \to Y$ là ánh xạ tuyến tính đóng (đồ thị $G(T) = \{(u, Tu) \mid u \in D\}$ là tập đóng trong $X \times Y$), từ $s_k \in D$, $s_k \to x$ trong $X$ và $Ts_k \to y$ trong $Y$, ta suy ra $(x, y) \in G(T)$, tức là

  $$x \in D \quad \text{và} \quad Tx = y.$$

Vì $x \in D$ và $\|x\|_X < r$, ta có $x \in B_D(0, r)$, kéo theo $y = Tx \in T(B_D(0, r))$. Vậy $B_Y(0, \eta_0) \subset T(B_D(0, r))$.

**Bước 3: Kết luận $T$ là ánh xạ mở.**

Lấy $U$ là một tập mở bất kỳ trong không gian định chuẩn $D$ và lấy $y_1 \in T(U)$ tùy ý. Khi đó tồn tại $x_1 \in U$ sao cho $y_1 = Tx_1$. Vì $U$ mở trong $D$, tồn tại $r > 0$ sao cho $B_D(x_1, r) = x_1 + B_D(0, r) \subset U$. Theo Bước 1 và Bước 2, tồn tại $\eta_0 > 0$ sao cho $B_Y(0, \eta_0) \subset T(B_D(0, r))$. Do $T$ tuyến tính, ta có

$$B_Y(y_1, \eta_0) = Tx_1 + B_Y(0, \eta_0) \subset Tx_1 + T\bigl(B_D(0, r)\bigr) = T\bigl(x_1 + B_D(0, r)\bigr) \subset T(U).$$

Mọi điểm $y_1 \in T(U)$ đều là điểm trong của $T(U)$, nên $T(U)$ là tập mở trong $Y$. Vậy $T$ là ánh xạ mở. $\blacksquare$

---

### Câu 3

#### 1. Đề bài
Cho không gian Hilbert $H$ với tích vô hướng $\langle \cdot, \cdot \rangle$.
1. Cho $\{u_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$. Xét xem các chuỗi sau đây hội tụ hay phân kỳ:

   a) $\displaystyle \sum_{n=1}^\infty \frac{(\sqrt{n^2+n+1}-n)}{n^{\frac{3}{4}}} u_n$

   b) $\displaystyle \sum_{n=1}^\infty \left(\cos\frac{2}{n}\right)^{n^{\frac{3}{2}}} u_n$

2. Cho $T \in \mathcal{L}(H)$. Chứng minh rằng nếu $T$ là tự liên hợp và compact, thì ta có $\sigma(T) \subset \mathbb{R}$.
3. Cho $\{e_n\}_{n=1}^\infty$ là cơ sở trực chuẩn của $H$. Cho $T \in \mathcal{L}(H)$. Chứng minh rằng nếu $T$ là toán tử compact thì $\lim_{n\to\infty} \|Te_n\| = 0$.

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn hội tụ chuỗi trực chuẩn trong không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 158–162):** Với hệ trực chuẩn $\{u_n\}_{n=1}^\infty$ trong không gian Hilbert $H$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, chuỗi $\sum_{n=1}^\infty c_n u_n$ ($c_n \in \mathbb{K}$) hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2 < \infty$.
- **Toán tử tự liên hợp và phổ của toán tử (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 169–173; `Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 137):** Trong không gian Hilbert $H$ trên trường $\mathbb{K}$ ($\mathbb{K} = \mathbb{C}$ là trường hợp tổng quát khi xét phổ phức; với $\mathbb{K} = \mathbb{R}$ thì $\sigma(T) \subset \mathbb{R}$ theo định nghĩa), phổ $\sigma(T)$ của $T \in \mathcal{L}(H)$ là tập các $\lambda \in \mathbb{K}$ sao cho $T - \lambda I$ không khả nghịch trong $\mathcal{L}(H)$ (không tồn tại nghịch đảo liên tục trên toàn $H$). Theo Định lý 5 (`Tuan_9-11`), nếu $A \in \mathcal{L}(H)$ là song ánh và thỏa mãn $\|Ax\| \ge m\|x\|$ ($\forall x \in H$) với $m > 0$ thì $A^{-1} \in \mathcal{L}(H)$. Ngoài ra, với không gian con đóng $M \subset H$, ta có phân tích trực giao $H = M \oplus M^\perp$ (`Tuan_12-15`, mục 156).
- **Bất đẳng thức Bessel, Định lý biểu diễn Riesz và tính chất toán tử compact (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 159, 167, 174, 176):** Với hệ trực chuẩn $\{e_n\}_{n=1}^\infty$, mọi $a \in H$ thỏa mãn $\sum_{n=1}^\infty |\langle e_n, a \rangle|^2 \le \|a\|^2$. Toán tử compact $T \in \mathcal{L}(H)$ biến mọi dãy bị chặn thành dãy có dãy con hội tụ (và biến dãy hội tụ yếu thành dãy hội tụ mạnh).

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:** Trước hết chứng minh ngắn gọn điều kiện cần và đủ $\sum_{n=1}^\infty c_n u_n$ hội tụ trong $H \iff \sum_{n=1}^\infty |c_n|^2 < \infty$ bằng đẳng thức Pythagore cho tổng riêng $\|S_M - S_N\|^2 = \sum_{n=N+1}^M |c_n|^2$ và tính đầy đủ của $H$ (tuyệt đối không dùng nhầm tiêu chuẩn Leibniz).
  - Ở câu 1a: nhân liên hợp biểu thức $\sqrt{n^2+n+1} - n = \frac{n+1}{\sqrt{n^2+n+1}+n} \to \frac{1}{2}$, suy ra $c_n^2 \sim \frac{1}{4 n^{3/2}}$ hội tụ do $\frac{3}{2} > 1$.
  - Ở câu 1b: dùng khai triển $\ln(\cos \frac{2}{n}) \sim -2\sin^2\frac{1}{n} \sim -\frac{2}{n^2}$, suy ra $2n^{3/2}\ln(\cos\frac{2}{n}) \sim -\frac{4}{\sqrt{n}} \to 0$, dẫn tới $|d_n|^2 \to 1 \neq 0$, nên chuỗi $\sum |d_n|^2$ phân kỳ (và $\|d_n u_n\| = |d_n| \to 1 \neq 0$).
- **Với ý 2:** Phân biệt rõ trường vô hướng: nếu $\mathbb{K} = \mathbb{R}$ thì $\sigma(T) \subset \mathbb{R}$ ngay theo định nghĩa. Xét $\mathbb{K} = \mathbb{C}$ (quy ước $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai; trường hợp quy ước ngược lại chỉ đổi dấu liên hợp tương ứng). Với $\lambda = \alpha + i\beta \in \mathbb{C} \setminus \mathbb{R}$ ($\beta \neq 0$), khai triển $\|(T - \lambda I)x\|^2 = \|(T - \alpha I)x\|^2 + \beta^2 \|x\|^2 \ge \beta^2 \|x\|^2$. Từ chặn dưới này chứng minh đủ $3$ ý: (i) $T - \lambda I$ đơn ánh; (ii) $\operatorname{Im}(T - \lambda I)$ là không gian con đóng; (iii) $(\operatorname{Im}(T - \lambda I))^\perp = \{0\}$, suy ra $\operatorname{Im}(T - \lambda I) = H$; cuối cùng suy ra $(T - \lambda I)^{-1} \in \mathcal{L}(H)$, tức $\lambda \notin \sigma(T)$.
- **Với ý 3:** Để chứng minh $\lim_{n\to\infty} \|Te_n\| = 0$ một cách chặt chẽ tuyệt đối, không dùng định lý hội tụ yếu $\to$ mạnh như hộp đen, ta trực tiếp chứng minh bằng phản chứng: giả sử tồn tại $\varepsilon_0 > 0$ và dãy con $\|Te_{n_k}\| \ge \varepsilon_0$. Do $\{e_{n_k}\}$ bị chặn và $T$ compact, trích được dãy con $Te_{n_{k_j}} \to y$ với $\|y\| \ge \varepsilon_0 > 0$. Mặt khác, với mọi $z \in H$, dùng toán tử liên hợp $T^*$ và bất đẳng thức Bessel cho $T^*z$, ta chứng minh được $\langle y, z \rangle = \lim_{j\to\infty} \langle e_{n_{k_j}}, T^*z \rangle = 0$, chọn $z = y$ dẫn tới mâu thuẫn $y = 0$.
- **Lỗi dễ mất điểm:** Ở ý 1b tưởng nhầm $\left(\cos\frac{2}{n}\right)^{n^{3/2}} \to 0$ (giống trường hợp số mũ $n^2$ hay $n^{5/2}$); ở ý 2 chỉ chứng minh giá trị riêng của $T$ là số thực ($\sigma_p(T) \subset \mathbb{R}$) mà quên chứng minh $\operatorname{Im}(T - \lambda I) = H$ và nghịch đảo liên tục để kết luận $\sigma(T) \subset \mathbb{R}$; ở ý 3 chỉ nói "$e_n \rightharpoonup 0$ suy ra $Te_n \to 0$" mà không giải thích vì sao $e_n \rightharpoonup 0$.

#### 4. Lời giải chuẩn tự luận

**1. Xét sự hội tụ của hai chuỗi trực chuẩn trong $H$:**

Trước hết, xét một chuỗi bất kỳ dạng $\sum_{n=1}^\infty c_n u_n$ với $c_n \in \mathbb{K}$ ($\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$) và $\{u_n\}_{n=1}^\infty$ là dãy trực chuẩn trong không gian Hilbert $H$ (tức $\langle u_m, u_n \rangle = \delta_{mn}$). Đặt dãy tổng riêng $S_N = \sum_{n=1}^N c_n u_n$. Với mọi $M > N \ge 1$, do các vector $u_{N+1}, \dots, u_M$ đôi một trực giao và có chuẩn bằng $1$, áp dụng định lý Pythagore ta có

$$\|S_M - S_N\|^2 = \left\|\sum_{n=N+1}^M c_n u_n\right\|^2 = \left\langle \sum_{n=N+1}^M c_n u_n, \sum_{k=N+1}^M c_k u_k \right\rangle = \sum_{n=N+1}^M |c_n|^2 \|u_n\|^2 = \sum_{n=N+1}^M |c_n|^2.$$

Vì $H$ là không gian Hilbert (đầy đủ), chuỗi $\sum_{n=1}^\infty c_n u_n$ hội tụ trong $H$ khi và chỉ khi $\{S_N\}$ là dãy Cauchy trong $H$, điều này tương đương với dãy tổng riêng của $\sum_{n=1}^\infty |c_n|^2$ là dãy Cauchy trong $\mathbb{R}$, tức là

$$\sum_{n=1}^\infty c_n u_n \text{ hội tụ trong } H \iff \sum_{n=1}^\infty |c_n|^2 < \infty.$$

**a) Xét chuỗi $\displaystyle \sum_{n=1}^\infty \frac{(\sqrt{n^2+n+1}-n)}{n^{\frac{3}{4}}} u_n$:**

Đặt $c_n = \frac{\sqrt{n^2+n+1}-n}{n^{3/4}} \in \mathbb{R}$ ($n \ge 1$). Nhân và chia với biểu thức liên hợp của tử số, ta có

$$\sqrt{n^2 + n + 1} - n = \frac{(n^2 + n + 1) - n^2}{\sqrt{n^2 + n + 1} + n} = \frac{n + 1}{\sqrt{n^2 + n + 1} + n} = \frac{1 + \frac{1}{n}}{\sqrt{1 + \frac{1}{n} + \frac{1}{n^2}} + 1}.$$

Suy ra

$$\lim_{n \to \infty} \left(\sqrt{n^2 + n + 1} - n\right) = \frac{1 + 0}{\sqrt{1 + 0 + 0} + 1} = \frac{1}{2}.$$

Do đó, xét tỷ số giữa $|c_n|^2 = c_n^2 = \frac{(\sqrt{n^2+n+1}-n)^2}{n^{3/2}} > 0$ và số hạng $\frac{1}{n^{3/2}} > 0$:

$$\lim_{n \to \infty} \frac{|c_n|^2}{1/n^{3/2}} = \lim_{n \to \infty} \left(\sqrt{n^2 + n + 1} - n\right)^2 = \frac{1}{4} \in (0, +\infty).$$

Vì chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^{3/2}}$ hội tụ (do số mũ $\frac{3}{2} > 1$), theo tiêu chuẩn so sánh giới hạn đối với chuỗi số dương, chuỗi $\sum_{n=1}^\infty |c_n|^2$ hội tụ.

Theo tiêu chuẩn hội tụ chuỗi trực chuẩn ở trên, chuỗi $\displaystyle \sum_{n=1}^\infty \frac{(\sqrt{n^2+n+1}-n)}{n^{\frac{3}{4}}} u_n$ **hội tụ** trong $H$.

**b) Xét chuỗi $\displaystyle \sum_{n=1}^\infty \left(\cos\frac{2}{n}\right)^{n^{\frac{3}{2}}} u_n$:**

Đặt $d_n = \left(\cos\frac{2}{n}\right)^{n^{3/2}} \in \mathbb{R}$ ($n \ge 1$). Với mọi $n \ge 2$, ta có $0 < \frac{2}{n} \le 1 < \frac{\pi}{2}$, nên $\cos\frac{2}{n} \in (0, 1)$ và $d_n > 0$. Lấy logarit tự nhiên của $|d_n|^2 = d_n^2 = \left(\cos\frac{2}{n}\right)^{2n^{3/2}}$ với $n \ge 2$:

$$\ln\left(|d_n|^2\right) = 2n^{\frac{3}{2}} \ln\left(\cos\frac{2}{n}\right) = 2n^{\frac{3}{2}} \ln\left(1 - 2\sin^2\frac{1}{n}\right).$$

Đặt $t_n = 2\sin^2\frac{1}{n}$. Khi $n \to \infty$, ta có $t_n \to 0^+$ và theo các giới hạn cơ bản $\lim_{t \to 0} \frac{\ln(1-t)}{-t} = 1$, $\lim_{x \to 0} \frac{\sin x}{x} = 1$:

$$\ln\left(|d_n|^2\right) = 2n^{\frac{3}{2}} \cdot \frac{\ln(1 - t_n)}{-t_n} \cdot \left(-2\sin^2\frac{1}{n}\right) = -\frac{4}{\sqrt{n}} \cdot \frac{\ln(1 - t_n)}{-t_n} \cdot \left(\frac{\sin(1/n)}{1/n}\right)^2 \xrightarrow{n \to \infty} 0 \cdot 1 \cdot 1 = 0.$$

Suy ra

$$\lim_{n \to \infty} |d_n|^2 = \lim_{n \to \infty} e^{\ln(|d_n|^2)} = e^0 = 1 \neq 0.$$

Vì $\lim_{n \to \infty} |d_n|^2 \neq 0$, chuỗi số $\sum_{n=1}^\infty |d_n|^2$ phân kỳ (vi phạm điều kiện cần để chuỗi hội tụ). (Cũng có thể thấy trực tiếp $\lim_{n \to \infty} \|d_n u_n\| = \lim_{n \to \infty} |d_n| = 1 \neq 0$).

Theo tiêu chuẩn hội tụ chuỗi trực chuẩn ở trên, chuỗi $\displaystyle \sum_{n=1}^\infty \left(\cos\frac{2}{n}\right)^{n^{\frac{3}{2}}} u_n$ **phân kỳ** trong $H$.

---

**2. Chứng minh $\sigma(T) \subset \mathbb{R}$ khi $T \in \mathcal{L}(H)$ tự liên hợp và compact:**

Xác định trường vô hướng $\mathbb{K}$ của không gian Hilbert $H$:
- Nếu $\mathbb{K} = \mathbb{R}$ thì theo định nghĩa, phổ $\sigma(T) \subset \mathbb{R}$ luôn đúng.
- Xét trường hợp $H$ là không gian Hilbert **phức** ($\mathbb{K} = \mathbb{C}$), với quy ước tích vô hướng $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai (nếu dùng quy ước ngược lại thì chứng minh giữ nguyên chỉ đảo vị trí dấu liên hợp ở các số hạng trung gian).

Theo định nghĩa, một số phức $\lambda \in \mathbb{C}$ không thuộc $\sigma(T)$ (tức thuộc tập giải $\rho(T) = \mathbb{C} \setminus \sigma(T)$) khi và chỉ khi toán tử $T - \lambda I : H \to H$ có toán tử nghịch đảo $(T - \lambda I)^{-1} \in \mathcal{L}(H)$ xác định trên toàn $H$.

Lấy $\lambda \in \mathbb{C} \setminus \mathbb{R}$ bất kỳ. Viết $\lambda = \alpha + i\beta$ với $\alpha, \beta \in \mathbb{R}$ và $\beta \neq 0$. Ta sẽ chứng minh $\lambda \notin \sigma(T)$.

**Bước 1: Đánh giá chặn dưới cho $\|(T - \lambda I)x\|$.**

Với mọi $x \in H$, vì $T$ tự liên hợp ($T^* = T$) và $\alpha \in \mathbb{R}$, ta có $T - \alpha I$ cũng tự liên hợp, do đó

$$\langle (T - \alpha I)x, x \rangle = \langle x, (T - \alpha I)x \rangle.$$

Ta khai triển bình phương chuẩn:

$$\begin{aligned}
\|(T - \lambda I)x\|^2 &= \langle (T - \alpha I)x - i\beta x, \, (T - \alpha I)x - i\beta x \rangle \\
&= \langle (T - \alpha I)x, (T - \alpha I)x \rangle + i\beta \langle (T - \alpha I)x, x \rangle - i\beta \langle x, (T - \alpha I)x \rangle + (-i\beta)(\overline{-i\beta})\langle x, x \rangle \\
&= \|(T - \alpha I)x\|^2 + i\beta \bigl(\langle (T - \alpha I)x, x \rangle - \langle x, (T - \alpha I)x \rangle\bigr) + \beta^2 \|x\|^2 \\
&= \|(T - \alpha I)x\|^2 + \beta^2 \|x\|^2.
\end{aligned}$$

Suy ra với mọi $x \in H$:

$$\|(T - \lambda I)x\| \ge |\beta| \, \|x\|, \quad \text{với } |\beta| > 0. \quad (\dagger)$$

**Bước 2: Chứng minh $T - \lambda I$ là song ánh từ $H$ lên $H$.**

- *Tính đơn ánh:* Nếu $(T - \lambda I)x = 0$, từ $(\dagger)$ suy ra $|\beta|\|x\| \le 0$. Vì $|\beta| > 0$ nên $\|x\| = 0$, tức là $x = 0$. Vậy $\ker(T - \lambda I) = \{0\}$, $T - \lambda I$ đơn ánh.
- *Ảnh $M = \operatorname{Im}(T - \lambda I)$ là không gian con đóng của $H$:*
  Vì $T - \lambda I$ tuyến tính nên $M$ là không gian con tuyến tính của $H$. Giả sử dãy $\{y_n\}_{n=1}^\infty \subset M$ hội tụ về $y \in H$. Khi đó $y_n = (T - \lambda I)x_n$ với $x_n \in H$. Áp dụng $(\dagger)$ cho $x_m - x_n$:

  $$\|x_m - x_n\| \le \frac{1}{|\beta|} \|(T - \lambda I)(x_m - x_n)\| = \frac{1}{|\beta|} \|y_m - y_n\| \xrightarrow{m, n \to \infty} 0.$$

  Vậy $\{x_n\}$ là dãy Cauchy trong không gian Hilbert $H$, nên tồn tại $x \in H$ sao cho $x_n \to x$. Do $T - \lambda I \in \mathcal{L}(H)$ liên tục, suy ra $(T - \lambda I)x_n \to (T - \lambda I)x$. Theo tính duy nhất của giới hạn, $y = (T - \lambda I)x \in M$. Vậy $M = \operatorname{Im}(T - \lambda I)$ đóng trong $H$.
- *Tính toàn ánh ($M = H$):*
  Xét phần bù trực giao $M^\perp$. Lấy $z \in M^\perp$ bất kỳ. Khi đó với mọi $x \in H$, ta có $\langle (T - \lambda I)x, z \rangle = 0$. Lưu ý rằng $(T - \lambda I)^* = T^* - \overline{\lambda} I = T - \overline{\lambda} I$, nên

  $$\langle x, (T - \overline{\lambda} I)z \rangle = \langle (T - \lambda I)x, z \rangle = 0, \quad \forall x \in H.$$

  Chọn $x = (T - \overline{\lambda} I)z \in H$, ta được $\|(T - \overline{\lambda} I)z\|^2 = 0$, hay $(T - \overline{\lambda} I)z = 0$.
  Vì $\overline{\lambda} = \alpha - i\beta$ cũng có phần ảo $-\beta$ với $|-\beta| = |\beta| > 0$, áp dụng chính bất đẳng thức $(\dagger)$ cho $\overline{\lambda}$ thay cho $\lambda$, ta có

  $$0 = \|(T - \overline{\lambda} I)z\| \ge |\beta| \, \|z\| \implies \|z\| = 0 \implies z = 0.$$

  Do đó $M^\perp = \{0\}$. Vì $M$ là không gian con đóng của không gian Hilbert $H$, theo Định lý hình chiếu vuông góc ta có phân tích $H = M \oplus M^\perp = M \oplus \{0\} = M$. Vậy $\operatorname{Im}(T - \lambda I) = H$, tức $T - \lambda I$ là toàn ánh.

**Bước 3: Kết luận.**

Từ Bước 2, $T - \lambda I: H \to H$ là song ánh tuyến tính, nên tồn tại ánh xạ ngược tuyến tính $(T - \lambda I)^{-1}: H \to H$. Thay $x = (T - \lambda I)^{-1}y$ vào $(\dagger)$, ta có với mọi $y \in H$:

$$\|y\| \ge |\beta| \, \|(T - \lambda I)^{-1} y\| \iff \|(T - \lambda I)^{-1} y\| \le \frac{1}{|\beta|} \|y\|.$$

Suy ra $(T - \lambda I)^{-1}$ bị chặn, tức $(T - \lambda I)^{-1} \in \mathcal{L}(H)$. Do đó $\lambda \notin \sigma(T)$ với mọi $\lambda \in \mathbb{C} \setminus \mathbb{R}$, nghĩa là $\sigma(T) \subset \mathbb{R}$.

*(Ghi chú thêm: Nhờ giả thiết $T$ compact, mọi giá trị phổ khác $0$ của $T$ còn là giá trị riêng của $T$, tạo thành một tập không quá đếm được gồm các số thực, và nếu vô hạn thì lập thành dãy hội tụ về $0$).* $\blacksquare$

---

**3. Chứng minh $\lim_{n \to \infty} \|Te_n\| = 0$ khi $\{e_n\}_{n=1}^\infty$ là cơ sở trực chuẩn của $H$ và $T \in \mathcal{L}(H)$ compact:**

Xét không gian Hilbert $H$ trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với quy ước tích vô hướng tuyến tính theo biến thứ nhất; nếu $\mathbb{K} = \mathbb{R}$ thì song tuyến tính đối xứng, còn nếu $\mathbb{K} = \mathbb{C}$ thì phản tuyến tính theo biến thứ hai).

Giả sử phản chứng rằng $\lim_{n \to \infty} \|Te_n\| = 0$ không đúng. Khi đó tồn tại hằng số $\varepsilon_0 > 0$ và một dãy con $\{e_{n_k}\}_{k=1}^\infty$ (với $n_1 < n_2 < \dots$) sao cho

$$\|Te_{n_k}\| \ge \varepsilon_0, \quad \forall k \ge 1.$$

1. Vì $\{e_{n_k}\}_{k=1}^\infty$ là dãy bị chặn trong $H$ ($\|e_{n_k}\| = 1$ với mọi $k \ge 1$) và $T$ là toán tử compact trên không gian Hilbert $H$, tập $\{Te_{n_k} \mid k \ge 1\}$ là tập compact tương đối trong $H$. Do đó tồn tại một dãy con $\{Te_{n_{k_j}}\}_{j=1}^\infty$ hội tụ mạnh trong $H$ đến một phần tử $y \in H$:

   $$\lim_{j \to \infty} \|Te_{n_{k_j}} - y\| = 0.$$

2. Do tính liên tục của chuẩn (và giả thiết $\|Te_{n_{k_j}}\| \ge \varepsilon_0$), ta suy ra

   $$\|y\| = \lim_{j \to \infty} \|Te_{n_{k_j}}\| \ge \varepsilon_0 > 0.$$

3. Mặt khác, với mỗi $z \in H$ bất kỳ, xét toán tử liên hợp $T^* \in \mathcal{L}(H)$ của $T$ (tồn tại duy nhất theo Định lý biểu diễn Riesz sao cho $\langle Tx, z \rangle = \langle x, T^*z \rangle$ với mọi $x, z \in H$). Áp dụng **bất đẳng thức Bessel** cho phần tử $T^*z \in H$ đối với hệ trực chuẩn $\{e_n\}_{n=1}^\infty$, ta có

   $$\sum_{n=1}^\infty |\langle e_n, T^*z \rangle|^2 \le \|T^*z\|^2 < \infty.$$

   (Thật vậy, $\langle e_n, T^*z \rangle = \overline{\langle T^*z, e_n \rangle}$, nên $|\langle e_n, T^*z \rangle|^2 = |\langle T^*z, e_n \rangle|^2$). Vì chuỗi $\sum_{n=1}^\infty |\langle e_n, T^*z \rangle|^2$ hội tụ nên số hạng tổng quát tiến về $0$:

   $$\lim_{n \to \infty} \langle Te_n, z \rangle = \lim_{n \to \infty} \langle e_n, T^*z \rangle = 0.$$

   Áp dụng tính liên tục của tích vô hướng khi $Te_{n_{k_j}} \to y$, ta thu được

   $$\langle y, z \rangle = \lim_{j \to \infty} \langle Te_{n_{k_j}}, z \rangle = 0, \quad \forall z \in H.$$

4. Chọn $z = y \in H$, ta có $\|y\|^2 = \langle y, y \rangle = 0$, suy ra $\|y\| = 0$. Điều này mâu thuẫn với bất đẳng thức $\|y\| \ge \varepsilon_0 > 0$ ở bước $2$.

Điều mâu thuẫn chứng tỏ $\lim_{n \to \infty} \|Te_n\| = 0$. $\blacksquare$
