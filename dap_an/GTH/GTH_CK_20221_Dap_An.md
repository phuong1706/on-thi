# Đáp Án Chi Tiết — Kỳ 20221 (Đề 1) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20221.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20221 (`GTH_CK_20221.pdf`)

### Câu 1 (1,5 điểm)

#### 1. Đề bài
Cho không gian metric $(X, d)$ và $A \subset X$ là tập compact, $V \subset X$ là tập mở chứa $A$. Ký hiệu

$$B(A, \varepsilon) = \left\{x \in X : \inf_{y \in A} d(x, y) < \varepsilon\right\}.$$

Chứng minh rằng tồn tại $\varepsilon > 0$ sao cho $B(A, \varepsilon) \subset V$.

#### 2. Kiến thức sử dụng
- **Hình cầu mở và tập mở, tập đóng (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 1.3; Bản đồ kiến thức mục 7, 9, 14):**
  - Hình cầu mở tâm $x_0 \in X$, bán kính $r > 0$ là $B(x_0, r) = \{x \in X \mid d(x_0, x) < r\}$.
  - Tập $V \subset X$ là tập mở nếu với mọi $x \in V$ tồn tại $r > 0$ sao cho $B(x, r) \subset V$.
  - Tập $F = X \setminus V$ là tập đóng khi và chỉ khi với mọi dãy $\{x_n\} \subset F$, nếu $x_n \to x_0$ trong $(X, d)$ thì $x_0 \in F$.
- **Tập compact (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 3.1; Bản đồ kiến thức mục 38):** Tập con $A \subset X$ gọi là tập compact nếu từ mọi dãy $\{y_n\} \subset A$ đều trích ra được một dãy con $\{y_{n_k}\}$ hội tụ về một điểm $y_0 \in A$.
- **Tính chất cận dưới đúng (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 1.5; Bản đồ kiến thức mục 19):** Nếu $A \neq \emptyset$ và $\inf_{y \in A} d(x, y) < \varepsilon$ thì tồn tại phần tử $y \in A$ sao cho $d(x, y) < \varepsilon$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Kiểm tra trường hợp biên trước khi chứng minh:** Xét riêng trường hợp $A = \emptyset$ (theo quy ước $\inf_{y \in \emptyset} d(x, y) = +\infty$ nên $B(\emptyset, \varepsilon) = \emptyset \subset V$ với mọi $\varepsilon > 0$) để tránh việc chọn phần tử trong tập rỗng.
- **Hướng chứng minh (Phản chứng theo đặc trưng dãy của tập compact):**
  1. Giả sử $A \neq \emptyset$ và phản chứng không tồn tại $\varepsilon > 0$ nào để $B(A, \varepsilon) \subset V$.
  2. Với mỗi $\varepsilon_n = \frac{1}{n}$ ($n \in \mathbb{N}^*$), chọn $x_n \in B\left(A, \frac{1}{n}\right) \setminus V$, rồi từ $\inf_{y \in A} d(x_n, y) < \frac{1}{n}$ suy ra tồn tại $y_n \in A$ sao cho $d(x_n, y_n) < \frac{1}{n}$.
  3. Dùng tính compact của $A$ để trích dãy con $y_{n_k} \to y_0 \in A$, kết hợp bất đẳng thức tam giác suy ra $x_{n_k} \to y_0$.
  4. Dùng tính đóng của phần bù $X \setminus V$ suy ra $y_0 \in X \setminus V$, mâu thuẫn với $y_0 \in A \subset V$.
- **Lỗi dễ mất điểm:** Quên xét trường hợp $A = \emptyset$; dùng trực tiếp $d(x_n, y_n) = \inf_{y \in A} d(x_n, y)$ mà không chỉ ra $y_n$ tồn tại theo định nghĩa $\inf$; hoặc không giải thích vì sao $y_0 \notin V$ từ $x_{n_k} \notin V$ và $x_{n_k} \to y_0$.

#### 4. Lời giải chuẩn tự luận

Xét hai trường hợp của tập compact $A \subset X$:

**Trường hợp 1: $A = \emptyset$.**

Theo quy ước $\inf_{y \in \emptyset} d(x, y) = +\infty$ với mọi $x \in X$, với $\varepsilon = 1 > 0$ ta có

$$B(\emptyset, 1) = \{x \in X : +\infty < 1\} = \emptyset \subset V.$$

Do đó khẳng định của bài toán đúng.

**Trường hợp 2: $A \neq \emptyset$.**

Ta chứng minh bằng phương pháp phản chứng. Giả sử không tồn tại $\varepsilon > 0$ nào sao cho $B(A, \varepsilon) \subset V$. Khi đó, với mọi $n \in \mathbb{N}^*$, lấy $\varepsilon_n = \frac{1}{n} > 0$, tập $B\left(A, \frac{1}{n}\right)$ không được chứa trong $V$, tức là tồn tại phần tử $x_n \in X$ sao cho

$$x_n \in B\left(A, \frac{1}{n}\right) \quad \text{và} \quad x_n \notin V.$$

Vì $x_n \in B\left(A, \frac{1}{n}\right)$ và $A \neq \emptyset$, ta có $\inf_{y \in A} d(x_n, y) < \frac{1}{n}$. Theo định nghĩa cận dưới đúng ($\inf$), với mỗi $n \in \mathbb{N}^*$ tồn tại một phần tử $y_n \in A$ sao cho

$$d(x_n, y_n) < \frac{1}{n}.$$

Dãy $\{y_n\}_{n=1}^\infty$ nằm trong tập compact $A$, nên theo định nghĩa tập compact, tồn tại một dãy con $\{y_{n_k}\}_{k=1}^\infty$ hội tụ về một điểm $y_0 \in A$, nghĩa là

$$\lim_{k \to \infty} d(y_{n_k}, y_0) = 0.$$

Áp dụng bất đẳng thức tam giác cho ba điểm $x_{n_k}, y_{n_k}, y_0 \in X$, với mọi $k \ge 1$ ta có

$$0 \le d(x_{n_k}, y_0) \le d(x_{n_k}, y_{n_k}) + d(y_{n_k}, y_0) < \frac{1}{n_k} + d(y_{n_k}, y_0).$$

Khi $k \to \infty$, vì $n_k \ge k \to \infty$ nên $\frac{1}{n_k} \to 0$, đồng thời $d(y_{n_k}, y_0) \to 0$. Theo nguyên lý kẹp, ta thu được $\lim_{k \to \infty} d(x_{n_k}, y_0) = 0$, tức là

$$x_{n_k} \to y_0 \quad \text{trong } (X, d).$$

Mặt khác, vì $V \subset X$ là tập mở nên phần bù $X \setminus V$ là một tập đóng trong $(X, d)$. Do $x_{n_k} \in X \setminus V$ với mọi $k \ge 1$ và $x_{n_k} \to y_0$, theo đặc trưng dãy của tập đóng ta suy ra

$$y_0 \in X \setminus V, \quad \text{tức là } y_0 \notin V.$$

Điều này mâu thuẫn với giả thiết $y_0 \in A \subset V$.

Vậy điều giả sử phản chứng là sai. Suy ra tồn tại $\varepsilon > 0$ sao cho $B(A, \varepsilon) \subset V$.

---

### Câu 2 (1,5 điểm)

#### 1. Đề bài
Cho $X$ là một không gian định chuẩn. Tìm tất cả các không gian con của $X$ chứa một hình cầu.

#### 2. Kiến thức sử dụng
- **Không gian vector và không gian vector con (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.1; Bản đồ kiến thức mục 102):** Cho $X$ là không gian vector trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (theo giáo trình chuẩn HUST mặc định $\mathbb{K} = \mathbb{R}$). Tập con khác rỗng $Y \subset X$ là một không gian vector con của $X$ nếu $Y$ đóng kín đối với hai phép toán: $u + v \in Y$ và $\alpha u \in Y$ với mọi $u, v \in Y$ và $\alpha \in \mathbb{K}$.
- **Chuẩn và hình cầu trong không gian định chuẩn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1; `Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3; Bản đồ kiến thức mục 7, 103, 104):** Không gian định chuẩn $(X, \|\cdot\|)$ là không gian metric với metric sinh bởi chuẩn $d(x, y) = \|x - y\|$. Hình cầu mở và hình cầu đóng tâm $x_0 \in X$, bán kính $r > 0$ lần lượt là:

  $$B(x_0, r) = \{x \in X \mid \|x - x_0\| < r\}, \qquad \overline{B}(x_0, r) = \{x \in X \mid \|x - x_0\| \le r\}.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Làm rõ thuật ngữ "một hình cầu":** Trong không gian metric/định chuẩn, một hình cầu (mở $B(x_0, r)$ hoặc đóng $\overline{B}(x_0, r)$) đều có bán kính $r > 0$ và đều chứa hình cầu mở $B(x_0, r)$ với $r > 0$. Do đó, lập luận dựa trên việc $Y$ chứa $B(x_0, r)$ ($r > 0$) giải quyết trọn vẹn cả hai trường hợp hình cầu mở và hình cầu đóng.
- **Chiến lược tịnh tiến và co giãn:**
  1. Từ $B(x_0, r) \subset Y$, suy ra $x_0 \in Y$ và tịnh tiến về tâm $0$: với mọi $u \in B(0, r)$ thì $x_0 + u \in B(x_0, r) \subset Y$, do $Y$ là không gian con nên $u = (x_0 + u) - x_0 \in Y$, suy ra $B(0, r) \subset Y$.
  2. Lấy phần tử $x \in X \setminus \{0\}$ bất kỳ, nhân với vô hướng dương $\lambda = \frac{r}{2\|x\|}$ để đưa $\lambda x$ vào trong $B(0, r) \subset Y$, rồi nhân lại với $\frac{1}{\lambda}$ để kết luận $x \in Y$.
- **Lỗi dễ mất điểm:** Quên chỉ ra bước chuyển từ hình cầu tâm $x_0$ bất kỳ về hình cầu tâm $0$; hoặc quên xét riêng trường hợp $x = 0$ trước khi chia cho $\|x\|$.

#### 4. Lời giải chuẩn tự luận

Gọi $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ là trường vô hướng của không gian định chuẩn $(X, \|\cdot\|)$ (với giáo trình chuẩn $\mathbb{K} = \mathbb{R}$). Giả sử $Y$ là một không gian vector con của $X$ có chứa một hình cầu (mở hoặc đóng) tâm $x_0 \in X$, bán kính $r > 0$.

Vì $B(x_0, r) \subset \overline{B}(x_0, r)$, trong cả hai trường hợp hình cầu mở hay hình cầu đóng ta đều có:

$$B(x_0, r) = \{x \in X \mid \|x - x_0\| < r\} \subset Y.$$

**Bước 1: Chứng minh $B(0, r) \subset Y$.**

Trước hết, vì $\|x_0 - x_0\| = 0 < r$ nên $x_0 \in B(x_0, r) \subset Y$.

Xét bất kỳ phần tử $u \in B(0, r)$, tức là $\|u\| < r$. Khi đó,

$$\|(x_0 + u) - x_0\| = \|u\| < r,$$

suy ra $x_0 + u \in B(x_0, r) \subset Y$. Vì $Y$ là không gian vector con của $X$ và cả $x_0 + u$, $x_0$ đều thuộc $Y$, nên

$$u = (x_0 + u) + (-1)\cdot x_0 \in Y.$$

Vậy $B(0, r) \subset Y$.

**Bước 2: Chứng minh $Y = X$.**

Lấy bất kỳ phần tử $x \in X$. Ta xét hai khả năng:
- Nếu $x = 0$, thì $0 \in Y$ (do $Y$ là không gian con của $X$, hoặc vì $\|0\| = 0 < r \implies 0 \in B(0, r) \subset Y$).
- Nếu $x \neq 0$, thì theo tiên đề chuẩn ta có $\|x\| > 0$. Đặt vô hướng thực dương

$$\lambda = \frac{r}{2\|x\|} > 0.$$

(Hiển nhiên $\lambda \in \mathbb{R} \subset \mathbb{K}$ và $\lambda \neq 0$.) Khi đó, theo tính thuần nhất dương của chuẩn:

$$\|\lambda x\| = |\lambda| \cdot \|x\| = \frac{r}{2\|x\|} \cdot \|x\| = \frac{r}{2} < r,$$

suy ra $\lambda x \in B(0, r) \subset Y$. Vì $Y$ là không gian vector con của $X$ và $\frac{1}{\lambda} \in \mathbb{K}$, ta có

$$x = \frac{1}{\lambda}(\lambda x) \in Y.$$

Từ hai khả năng trên, ta suy ra $X \subset Y$. Kết hợp với $Y \subset X$, ta thu được $Y = X$.

**Bước 3: Kiểm tra chiều đảo và kết luận.**

Ngược lại, bản thân $X$ là một không gian con của $X$ và hiển nhiên chứa mọi hình cầu trong $X$ (chẳng hạn chứa $B(0, 1) \subset X$).

**Kết luận:** Không gian con duy nhất của $X$ chứa một hình cầu là **chính toàn bộ không gian $X$**.

---

### Câu 3 (1,5 điểm)

#### 1. Đề bài
Trên $C_{[-1, 1]}$ với chuẩn hội tụ đều xét phiếm hàm:

$$f(x) = \int_0^1 x(t) \, dt - \int_{-1}^0 x(t) \, dt \quad \forall x \in C_{[-1, 1]}.$$

Chứng minh rằng $f$ tuyến tính, liên tục và tính $\|f\|$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $C_{[a, b]}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.1, Ví dụ 1; Bản đồ kiến thức mục 105):** $C_{[-1, 1]}$ (cũng ký hiệu $C[-1, 1]$) là không gian vector các hàm số thực liên tục trên đoạn $[-1, 1]$ (trên trường $\mathbb{R}$ theo giáo trình chuẩn HUST), trang bị chuẩn hội tụ đều:

  $$\|x\| = \max_{t \in [-1, 1]} |x(t)|.$$

- **Phiếm hàm tuyến tính liên tục và chuẩn của phiếm hàm (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 2.1, 2.2, 2.4; Bản đồ kiến thức mục 114, 117, 118, 119, 127, 130):**
  - Ánh xạ $f : X \to \mathbb{R}$ là phiếm hàm tuyến tính nếu $f(\alpha x + \beta y) = \alpha f(x) + \beta f(y)$ với mọi $x, y \in X$ và $\alpha, \beta \in \mathbb{R}$.
  - Phiếm hàm tuyến tính $f$ liên tục trên $X$ khi và chỉ khi nó bị chặn, tức là tồn tại $K \ge 0$ sao cho $|f(x)| \le K\|x\|$ với mọi $x \in X$.
  - Chuẩn của $f \in X^*$ được cho bởi:

    $$\|f\| = \inf\{K \ge 0 : |f(x)| \le K\|x\|, \, \forall x \in X\} = \sup_{x \neq 0} \frac{|f(x)|}{\|x\|} = \sup_{\|x\| = 1} |f(x)|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Chứng minh tuyến tính và bị chặn (liên tục):** Dùng tính tuyến tính của tích phân Riemann xác định để chứng minh $f(\alpha x + \beta y) = \alpha f(x) + \beta f(y)$, sau đó dùng bất đẳng thức $|x(t)| \le \|x\|$ trên $[-1, 1]$ để thu được $|f(x)| \le 2\|x\| \implies f$ liên tục và $\|f\| \le 2$.
- **Tìm cận dưới $\|f\| \ge 2$:**
  - Chú ý hàm $\varphi(t) = \operatorname{sgn}(t)$ (bằng $1$ với $t > 0$ và $-1$ với $t < 0$) đạt giá trị tích phân bằng $2$, nhưng **gián đoạn tại $t = 0$ nên không thuộc $C_{[-1, 1]}$**.
  - Vì vậy phải xấp xỉ $\varphi(t)$ bằng một dãy hàm **liên tục** $x_n \in C_{[-1, 1]}$ có $\|x_n\| = 1$ (nối đoạn thẳng trên $\left[-\frac{1}{n}, \frac{1}{n}\right]$), kiểm tra đầy đủ tính liên tục tại hai điểm nối $\pm \frac{1}{n}$, tính $f(x_n) = 2 - \frac{1}{n}$ rồi cho $n \to \infty$ để suy ra $\|f\| \ge 2$.
- **Lỗi dễ mất điểm:** Lấy luôn hàm gián đoạn $x_0(t) = \begin{cases} 1, & t \ge 0 \\ -1, & t < 0 \end{cases}$ để tính $\|f\|$ (sai miền xác định $C_{[-1, 1]}$); hoặc quên kiểm tra tính liên tục tại $t = \pm \frac{1}{n}$ của dãy $x_n$.

#### 4. Lời giải chuẩn tự luận

Xét không gian định chuẩn thực $C_{[-1, 1]}$ với chuẩn hội tụ đều $\|x\| = \max_{t \in [-1, 1]} |x(t)|$. (Lập luận dưới đây vẫn giữ nguyên hiệu lực nếu xét các hàm liên tục giá trị phức trên trường $\mathbb{C}$.)

Với mỗi $x \in C_{[-1, 1]}$, vì $x$ liên tục trên $[-1, 1]$ nên $x$ khả tích trên $[-1, 0]$ và $[0, 1]$, do đó giá trị $f(x) \in \mathbb{R}$ xác định tốt.

**1. Chứng minh $f$ tuyến tính:**

Lấy bất kỳ $x, y \in C_{[-1, 1]}$ và $\alpha, \beta \in \mathbb{R}$. Theo tính chất tuyến tính của tích phân xác định, ta có:

$$\begin{aligned}
f(\alpha x + \beta y) &= \int_0^1 (\alpha x(t) + \beta y(t)) \, dt - \int_{-1}^0 (\alpha x(t) + \beta y(t)) \, dt \\
&= \alpha \int_0^1 x(t) \, dt + \beta \int_0^1 y(t) \, dt - \alpha \int_{-1}^0 x(t) \, dt - \beta \int_{-1}^0 y(t) \, dt \\
&= \alpha \left(\int_0^1 x(t) \, dt - \int_{-1}^0 x(t) \, dt\right) + \beta \left(\int_0^1 y(t) \, dt - \int_{-1}^0 y(t) \, dt\right) \\
&= \alpha f(x) + \beta f(y).
\end{aligned}$$

Vậy $f$ là một phiếm hàm tuyến tính trên $C_{[-1, 1]}$.

**2. Chứng minh $f$ liên tục và đánh giá $\|f\| \le 2$:**

Với mọi $x \in C_{[-1, 1]}$ và mọi $t \in [-1, 1]$, ta có $|x(t)| \le \max_{s \in [-1, 1]} |x(s)| = \|x\|$. Áp dụng bất đẳng thức tam giác và bất đẳng thức trị tuyệt đối của tích phân:

$$\begin{aligned}
|f(x)| &= \left|\int_0^1 x(t) \, dt - \int_{-1}^0 x(t) \, dt\right| \\
&\le \left|\int_0^1 x(t) \, dt\right| + \left|\int_{-1}^0 x(t) \, dt\right| \\
&\le \int_0^1 |x(t)| \, dt + \int_{-1}^0 |x(t)| \, dt \\
&\le \int_0^1 \|x\| \, dt + \int_{-1}^0 \|x\| \, dt = \|x\| \cdot (1 - 0) + \|x\| \cdot (0 - (-1)) = 2\|x\|.
\end{aligned}$$

Như vậy $f$ là phiếm hàm tuyến tính bị chặn trên $C_{[-1, 1]}$ với hằng số chặn $K = 2$. Theo Định lý $2$ (phiếm hàm tuyến tính liên tục khi và chỉ khi bị chặn), $f$ liên tục trên $C_{[-1, 1]}$ và chuẩn của $f$ thỏa mãn

$$\|f\| \le 2.$$

**3. Đánh giá $\|f\| \ge 2$ và kết luận $\|f\| = 2$:**

Với mỗi số nguyên dương $n \in \mathbb{N}^*$, xét hàm số $x_n : [-1, 1] \to \mathbb{R}$ xác định bởi:

$$x_n(t) = \begin{cases} -1 & \text{nếu } -1 \le t \le -\dfrac{1}{n}, \\ nt & \text{nếu } -\dfrac{1}{n} < t < \dfrac{1}{n}, \\ 1 & \text{nếu } \dfrac{1}{n} \le t \le 1. \end{cases}$$

Ta kiểm tra $x_n \in C_{[-1, 1]}$:
- Trên mỗi khoảng $\left(-1, -\frac{1}{n}\right)$, $\left(-\frac{1}{n}, \frac{1}{n}\right)$ và $\left(\frac{1}{n}, 1\right)$, $x_n$ là hàm hằng hoặc hàm bậc nhất nên liên tục; đồng thời tại hai đầu mút $\pm 1$, $x_n$ liên tục một phía (hàm hằng).
- Tại $t = -\frac{1}{n}$, ta có $\lim_{t \to (-1/n)^-} x_n(t) = -1 = x_n\left(-\frac{1}{n}\right)$ và $\lim_{t \to (-1/n)^+} x_n(t) = \lim_{t \to (-1/n)^+} (nt) = -1$.
- Tại $t = \frac{1}{n}$, ta có $\lim_{t \to (1/n)^-} x_n(t) = \lim_{t \to (1/n)^-} (nt) = 1$ và $\lim_{t \to (1/n)^+} x_n(t) = 1 = x_n\left(\frac{1}{n}\right)$.

Do đó $x_n \in C_{[-1, 1]}$ với mọi $n \in \mathbb{N}^*$. Hơn nữa, vì $-1 \le nt \le 1$ trên $\left(-\frac{1}{n}, \frac{1}{n}\right)$ nên $|x_n(t)| \le 1$ với mọi $t \in [-1, 1]$, và tại $t = 1$ ta có $|x_n(1)| = 1$. Suy ra

$$\|x_n\| = \max_{t \in [-1, 1]} |x_n(t)| = 1 \quad \forall n \in \mathbb{N}^*.$$

Tính giá trị $f(x_n)$:

$$\int_0^1 x_n(t) \, dt = \int_0^{1/n} nt \, dt + \int_{1/n}^1 1 \, dt = \left.\frac{nt^2}{2}\right|_0^{1/n} + \left(1 - \frac{1}{n}\right) = \frac{1}{2n} + 1 - \frac{1}{n} = 1 - \frac{1}{2n},$$

$$\int_{-1}^0 x_n(t) \, dt = \int_{-1}^{-1/n} (-1) \, dt + \int_{-1/n}^0 nt \, dt = -\left(-\frac{1}{n} + 1\right) + \left.\frac{nt^2}{2}\right|_{-1/n}^0 = -1 + \frac{1}{n} - \frac{1}{2n} = -1 + \frac{1}{2n}.$$

Suy ra

$$f(x_n) = \left(1 - \frac{1}{2n}\right) - \left(-1 + \frac{1}{2n}\right) = 2 - \frac{1}{n} > 0.$$

Theo công thức chuẩn của phiếm hàm tuyến tính liên tục:

$$\|f\| = \sup_{\|x\| = 1} |f(x)| \ge |f(x_n)| = 2 - \frac{1}{n} \quad \forall n \in \mathbb{N}^*.$$

Cho $n \to \infty$, từ bất đẳng thức trên ta thu được

$$\|f\| \ge \lim_{n \to \infty} \left(2 - \frac{1}{n}\right) = 2.$$

Kết hợp hai bất đẳng thức $\|f\| \le 2$ và $\|f\| \ge 2$, ta kết luận:

$$\|f\| = 2.$$

---

### Câu 4 (1 điểm)

#### 1. Đề bài
Phát biểu và chứng minh đẳng thức Parseval.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert, hệ trực chuẩn và chuỗi Fourier (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.1, 1.3, trang 5–7, 14–18):**
  - Không gian Hilbert $\mathcal{H}$ là không gian tiền Hilbert đầy đủ đối với chuẩn cảm sinh bởi tích vô hướng $\|x\| = \sqrt{\langle x, x \rangle}$ (giáo trình chuẩn HUST xét trên trường thực $\mathbb{R}$, ký hiệu $(x, y)$; dưới đây phát biểu tổng quát cho $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ và chỉ rõ trường hợp $\mathbb{K} = \mathbb{R}$).
  - Hệ $\{e_n\}_{n \ge 1}$ trong $\mathcal{H}$ là hệ trực chuẩn nếu $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$.
  - Hệ trực chuẩn $\{e_n\}_{n \ge 1}$ gọi là **đầy đủ** (cơ sở trực chuẩn) nếu chỉ có duy nhất vector $0$ trực giao với tất cả các vector của hệ, tức là $\langle z, e_n \rangle = 0$ với mọi $n \ge 1 \implies z = 0$.
- **Bất đẳng thức Bessel và sự hội tụ của chuỗi Fourier (`Tuan_12-15_Khong_gian_Hilbert.pdf`, trang 16–18):** Với mọi hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ và mọi $x \in \mathcal{H}$, ta có $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$, chuỗi $\sum_{n=1}^\infty \langle x, e_n \rangle e_n$ hội tụ trong $\mathcal{H}$ và hiệu $x - \sum_{n=1}^\infty \langle x, e_n \rangle e_n$ trực giao với mọi $e_m$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Phát biểu chuẩn xác:** Nêu rõ giả thiết $\mathcal{H}$ là không gian Hilbert, $\{e_n\}_{n=1}^\infty$ là hệ trực chuẩn **đầy đủ** (lưu ý: nếu chỉ trực chuẩn mà không đầy đủ thì chỉ có bất đẳng thức Bessel, chưa có đẳng thức Parseval), định nghĩa hệ số Fourier $x_n = \langle x, e_n \rangle$, rồi phát biểu cả dạng chuẩn $\|x\|^2 = \sum_{n=1}^\infty |x_n|^2$ và dạng tích vô hướng $\langle x, y \rangle = \sum_{n=1}^\infty x_n \overline{y_n}$ (trên $\mathbb{R}$ là $\|x\|^2 = \sum_{n=1}^\infty x_n^2$ và $\langle x, y \rangle = \sum_{n=1}^\infty x_n y_n$). *(Cũng lưu ý nếu hệ trực chuẩn đầy đủ hữu hạn $\{e_1, \dots, e_m\}$ thì tổng chạy từ $1$ đến $m$.)*
- **Chứng minh tự khép kín (không nhảy bước):**
  1. Đặt tổng riêng $s_n = \sum_{k=1}^n x_k e_k$ và phần dư $r_n = x - s_n$, kiểm tra trực giao $r_n \perp e_m$ ($1 \le m \le n$) suy ra $r_n \perp s_n$.
  2. Áp dụng định lý Pythagore $\|x\|^2 = \|r_n\|^2 + \sum_{k=1}^n |x_k|^2$ để suy ra bất đẳng thức Bessel và chứng minh $\{s_n\}$ là dãy Cauchy trong không gian đầy đủ $\mathcal{H}$, từ đó tồn tại $s = \sum_{k=1}^\infty x_k e_k \in \mathcal{H}$.
  3. Dùng tính liên tục của tích vô hướng chuyển qua giới hạn $\langle x - s, e_m \rangle = 0$ ($\forall m$), kết hợp tính đầy đủ của $\{e_n\}$ để suy ra $s = x$, tức là $\lim_{n \to \infty} \|x - s_n\| = 0$.
  4. Cho $n \to \infty$ trong đẳng thức Pythagore để thu được đẳng thức Parseval $\|x\|^2 = \sum_{k=1}^\infty |x_k|^2$, đồng thời suy ra dạng cho hai vector $\langle x, y \rangle$.
- **Lỗi dễ mất điểm:** Quên điều kiện "hệ trực chuẩn **đầy đủ**"; hoặc thừa nhận luôn chuỗi $\sum x_k e_k$ hội tụ về $x$ mà không chứng minh từ bất đẳng thức Bessel và tính đầy đủ của $\mathcal{H}$.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu Đẳng thức Parseval:**

Cho $\mathcal{H}$ là một không gian Hilbert trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với giáo trình chuẩn xét $\mathbb{K} = \mathbb{R}$) và $\{e_n\}_{n=1}^\infty$ là một **hệ trực chuẩn đầy đủ** trong $\mathcal{H}$ (nếu $\dim \mathcal{H} = m < \infty$ thì hệ gồm $m$ vector $e_1, \dots, e_m$ và các tổng vô hạn dưới đây trở thành tổng hữu hạn từ $1$ đến $m$). Với mỗi $x \in \mathcal{H}$, đặt $x_n = \langle x, e_n \rangle$ là hệ số Fourier của $x$ đối với $e_n$. Khi đó, với mọi $x, y \in \mathcal{H}$ (với $y_n = \langle y, e_n \rangle$), ta có **đẳng thức Parseval**:

$$\|x\|^2 = \sum_{n=1}^\infty |\langle x, e_n \rangle|^2 = \sum_{n=1}^\infty |x_n|^2,$$

và dạng tổng quát cho tích vô hướng của hai phần tử:

$$\langle x, y \rangle = \sum_{n=1}^\infty \langle x, e_n \rangle \overline{\langle y, e_n \rangle} = \sum_{n=1}^\infty x_n \overline{y_n}.$$

*(Trong không gian Hilbert thực $\mathbb{K} = \mathbb{R}$, các đẳng thức này viết gọn là $\|x\|^2 = \sum_{n=1}^\infty x_n^2$ và $(x, y) = \sum_{n=1}^\infty x_n y_n$.)*

**2. Chứng minh:**

Xét trường hợp hệ trực chuẩn đầy đủ là đếm được vô hạn $\{e_n\}_{n=1}^\infty$ (trường hợp hữu hạn $\{e_1, \dots, e_m\}$ suy ra trực tiếp bằng cách xét trực tiếp tổng riêng $s_m$ ở Bước 1 và Bước 2 với chỉ số dừng tại $m$).

Lấy bất kỳ $x \in \mathcal{H}$, đặt $x_k = \langle x, e_k \rangle$ ($k \ge 1$). Với mỗi $n \in \mathbb{N}^*$, đặt

$$s_n = \sum_{k=1}^n x_k e_k, \qquad r_n = x - s_n = x - \sum_{k=1}^n x_k e_k.$$

**Bước 1: Chứng minh bất đẳng thức Bessel và sự hội tụ của chuỗi Fourier $\sum_{k=1}^\infty x_k e_k$.**

Với mọi chỉ số $j \in \{1, 2, \dots, n\}$, sử dụng tính trực chuẩn $\langle e_k, e_j \rangle = \delta_{kj}$:

$$\langle r_n, e_j \rangle = \left\langle x - \sum_{k=1}^n x_k e_k, e_j \right\rangle = \langle x, e_j \rangle - \sum_{k=1}^n x_k \langle e_k, e_j \rangle = x_j - \sum_{k=1}^n x_k \delta_{kj} = x_j - x_j = 0.$$

Do đó, tích vô hướng của $r_n$ và $s_n$ bằng

$$\langle r_n, s_n \rangle = \left\langle r_n, \sum_{j=1}^n x_j e_j \right\rangle = \sum_{j=1}^n \overline{x_j} \langle r_n, e_j \rangle = 0,$$

tức là $r_n \perp s_n$. Mặt khác, với mọi $1 \le i \neq j \le n$, ta có $\langle x_i e_i, x_j e_j \rangle = x_i \overline{x_j} \langle e_i, e_j \rangle = 0$, nên các vector $x_k e_k$ ($1 \le k \le n$) trực giao từng đôi một và $\|x_k e_k\|^2 = |x_k|^2 \|e_k\|^2 = |x_k|^2$. Theo định lý Pythagore, với mọi $n \ge 1$:

$$\|x\|^2 = \|r_n + s_n\|^2 = \|r_n\|^2 + \|s_n\|^2 = \|x - s_n\|^2 + \sum_{k=1}^n |x_k|^2. \qquad (*)$$

Vì $\|x - s_n\|^2 \ge 0$, từ $(*)$ suy ra $\sum_{k=1}^n |x_k|^2 \le \|x\|^2$ với mọi $n \ge 1$. Cho $n \to \infty$, ta thu được bất đẳng thức Bessel:

$$\sum_{k=1}^\infty |x_k|^2 \le \|x\|^2 < +\infty.$$

Nhờ chuỗi số dương $\sum_{k=1}^\infty |x_k|^2$ hội tụ, với mọi $m > n \ge 1$, sử dụng tính trực chuẩn của $\{e_k\}$ ta có

$$\|s_m - s_n\|^2 = \left\|\sum_{k=n+1}^m x_k e_k\right\|^2 = \sum_{k=n+1}^m |x_k|^2 \xrightarrow{m, n \to \infty} 0.$$

Vậy $\{s_n\}_{n=1}^\infty$ là một dãy Cauchy trong không gian Hilbert $\mathcal{H}$. Vì $\mathcal{H}$ đầy đủ nên tồn tại phần tử $s = \lim_{n \to \infty} s_n = \sum_{k=1}^\infty x_k e_k \in \mathcal{H}$.

**Bước 2: Chứng minh $x = s$ nhờ tính đầy đủ của hệ $\{e_n\}$.**

Cố định một chỉ số $m \ge 1$ bất kỳ. Với mọi $n \ge m$, ta đã chứng minh ở Bước 1 rằng $\langle x - s_n, e_m \rangle = 0$.

Vì $s_n \to s$ trong $\mathcal{H}$ khi $n \to \infty$ và tích vô hướng là liên tục theo từng biến (do $|\langle u_n - u, v \rangle| \le \|u_n - u\|\|v\| \to 0$ theo bất đẳng thức Cauchy–Schwarz), cho $n \to \infty$ ta thu được:

$$\langle x - s, e_m \rangle = \lim_{n \to \infty} \langle x - s_n, e_m \rangle = 0 \quad \forall m \ge 1.$$

Do hệ $\{e_m\}_{m=1}^\infty$ là hệ trực chuẩn **đầy đủ** trong $\mathcal{H}$, chỉ có duy nhất vector $0$ trực giao với mọi $e_m$. Suy ra $x - s = 0$, tức là

$$x = s = \lim_{n \to \infty} s_n = \sum_{k=1}^\infty x_k e_k.$$

**Bước 3: Suy ra đẳng thức Parseval.**

Vì $s_n \to x$ trong $\mathcal{H}$ nên $\lim_{n \to \infty} \|x - s_n\|^2 = 0$. Cho $n \to \infty$ ở hai vế của đẳng thức $(*)$, ta nhận được:

$$\|x\|^2 = \lim_{n \to \infty} \|x - s_n\|^2 + \lim_{n \to \infty} \sum_{k=1}^n |x_k|^2 = 0 + \sum_{k=1}^\infty |x_k|^2 = \sum_{k=1}^\infty |\langle x, e_k \rangle|^2.$$

Với hai phần tử $x, y \in \mathcal{H}$ bất kỳ, gọi $x_k = \langle x, e_k \rangle$, $y_j = \langle y, e_j \rangle$, theo Bước 2 ta có $x = \lim_{n \to \infty} \sum_{k=1}^n x_k e_k$ và $y = \lim_{n \to \infty} \sum_{j=1}^n y_j e_j$. Nhờ tính liên tục của tích vô hướng theo hai biến và tính trực chuẩn $\langle e_k, e_j \rangle = \delta_{kj}$, ta có:

$$\langle x, y \rangle = \lim_{n \to \infty} \left\langle \sum_{k=1}^n x_k e_k, \sum_{j=1}^n y_j e_j \right\rangle = \lim_{n \to \infty} \sum_{k=1}^n \sum_{j=1}^n x_k \overline{y_j} \langle e_k, e_j \rangle = \lim_{n \to \infty} \sum_{k=1}^n x_k \overline{y_k} = \sum_{k=1}^\infty x_k \overline{y_k}.$$

Đẳng thức Parseval được chứng minh hoàn toàn.

---

### Câu 5 (3 điểm)

#### 1. Đề bài
Cho hệ trực chuẩn $\{e_n\}_{n \in \mathbb{N}}$ trong không gian Hilbert $X$. Xét dãy ánh xạ:

$$P_n : X \to X, \quad P_n(x) = \sum_{k=1}^n \langle x, e_k \rangle e_k, \quad \forall x \in X, \, n \in \mathbb{N}^*.$$

a) Chứng minh rằng $P_n(x)$ là hình chiếu trực giao của $x$ lên không gian vector sinh bởi hệ $\{e_1, e_2, \dots, e_n\}$: $X_n := \operatorname{span}\{e_1, \dots, e_n\}$.

b) Giả sử hệ $\{e_n\}_{n \in \mathbb{N}}$ đầy đủ, $I : X \to X$ là ánh xạ đồng nhất. Chứng minh rằng:

$$\lim_{n \to \infty} \|P_n(x) - I(x)\| = 0 \quad \forall x \in X,$$

nhưng $\|P_n - I\| \not\to 0$.

#### 2. Kiến thức sử dụng
- **Định lý hình chiếu trực giao lên không gian con đóng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.2, trang 10–12; Bản đồ kiến thức mục 156, 157):** Cho $M$ là không gian con đóng của không gian Hilbert $X$. Khi đó mọi $x \in X$ được biểu diễn một cách duy nhất dưới dạng $x = y + z$ với $y \in M$ và $z \in M^\perp$, trong đó $y$ là phần tử của $M$ gần $x$ nhất ($\|x - y\| \le \|x - u\|, \, \forall u \in M$) và được gọi là *hình chiếu trực giao* của $x$ lên $M$.
- **Hệ trực chuẩn đầy đủ và đẳng thức Parseval (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.3, trang 17–18; Bản đồ kiến thức mục 160, 161):** Nếu $\{e_n\}$ là hệ trực chuẩn đầy đủ trong không gian Hilbert $X$, thì mọi $x \in X$ có khai triển Fourier hội tụ theo chuẩn $x = \sum_{k=1}^\infty \langle x, e_k \rangle e_k$ và thỏa mãn $\|x\|^2 = \sum_{k=1}^\infty |\langle x, e_k \rangle|^2$.
- **Hội tụ điểm và hội tụ theo chuẩn trong $\mathcal{L}(X, X)$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 2.3, trang 30; Bản đồ kiến thức mục 118, 124):** Chuẩn của toán tử tuyến tính liên tục $T : X \to X$ là $\|T\| = \sup_{\|x\| = 1} \|Tx\|$. Dãy $\{T_n\} \subset \mathcal{L}(X, X)$ hội tụ điểm về $T$ nếu $\lim_{n \to \infty} \|T_n x - Tx\| = 0$ với mọi $x \in X$; hội tụ theo chuẩn về $T$ nếu $\lim_{n \to \infty} \|T_n - T\| = 0$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Làm rõ ký hiệu chỉ số của đề bài:** Đề bài viết $\{e_n\}_{n \in \mathbb{N}}$ nhưng định nghĩa $P_n(x) = \sum_{k=1}^n \langle x, e_k \rangle e_k$ với $n \in \mathbb{N}^*$, nên theo quy ước chỉ số trong bài toán này $\mathbb{N} = \{1, 2, 3, \dots\}$ (tức hệ trực chuẩn là $\{e_1, e_2, \dots\}$ đếm được vô hạn).
- **Ý (a):** Để khẳng định $P_n(x)$ là hình chiếu trực giao của $x$ lên $X_n = \operatorname{span}\{e_1, \dots, e_n\}$, cần kiểm tra đủ $3$ yếu tố:
  1. $P_n(x) \in X_n$;
  2. $x - P_n(x) \in X_n^\perp$ (bằng cách kiểm tra $\langle x - P_n(x), e_j \rangle = 0$ với mọi $1 \le j \le n$, suy ra trực giao với mọi tổ hợp tuyến tính trong $X_n$);
  3. Tính duy nhất của phân tích $x = y + z$ ($y \in X_n, z \in X_n^\perp$) và tính chất cực tiểu $\|x - P_n(x)\| \le \|x - u\|$ với mọi $u \in X_n$ (cũng giải thích $X_n$ hữu hạn chiều nên là không gian con đóng của $X$).
- **Ý (b):**
  - Vế thứ nhất ($\lim_{n \to \infty} \|P_n(x) - I(x)\| = 0$): Suy trực tiếp từ tính đầy đủ của $\{e_n\}_{n \ge 1}$ (hoặc áp dụng đẳng thức Parseval vừa chứng minh ở Câu 4 vào $\|x - P_n(x)\|^2 = \|x\|^2 - \sum_{k=1}^n |\langle x, e_k \rangle|^2 \to 0$).
  - Vế thứ hai ($\|P_n - I\| \not\to 0$): Chứng minh $P_n - I \in \mathcal{L}(X, X)$, rồi chọn phần tử thử $x = e_{n+1}$ có $\|e_{n+1}\| = 1$ để tính $(P_n - I)(e_{n+1}) = -e_{n+1}$, suy ra $\|P_n - I\| \ge 1$ với mọi $n \in \mathbb{N}^*$.
- **Lỗi dễ mất điểm:** Ở ý (a), chỉ chứng minh $x - P_n(x) \perp e_j$ mà quên suy ra trực giao với mọi $u \in X_n$ hoặc quên nêu tính duy nhất / tính đóng của $X_n$; ở ý (b), quên kiểm tra $P_n - I$ là toán tử tuyến tính bị chặn trước khi lấy chuẩn $\|P_n - I\|$, hoặc chọn $e_n$ thay vì $e_{n+1}$ (vì $P_n(e_n) = e_n$ nên $(P_n - I)(e_n) = 0$!).

#### 4. Lời giải chuẩn tự luận

*(Quy ước ký hiệu: Vì công thức $P_n(x) = \sum_{k=1}^n \langle x, e_k \rangle e_k$ lấy tổng từ $k = 1$, tập chỉ số $\mathbb{N}$ của hệ trực chuẩn $\{e_n\}_{n \in \mathbb{N}}$ được hiểu là $\mathbb{N}^* = \{1, 2, 3, \dots\}$, tức hệ trực chuẩn đếm được $\{e_1, e_2, \dots\}$ trong $X$.)*

**a) Chứng minh $P_n(x)$ là hình chiếu trực giao của $x$ lên $X_n = \operatorname{span}\{e_1, \dots, e_n\}$:**

Cố định $n \in \mathbb{N}^*$ và lấy bất kỳ $x \in X$. Gọi $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ là trường vô hướng của không gian Hilbert $X$.

1. **Kiểm tra $P_n(x) \in X_n$:**
   Vì $P_n(x) = \sum_{k=1}^n \langle x, e_k \rangle e_k$ là một tổ hợp tuyến tính của các vector $e_1, e_2, \dots, e_n$ với các hệ số vô hướng $\langle x, e_k \rangle \in \mathbb{K}$, nên hiển nhiên

   $$P_n(x) \in \operatorname{span}\{e_1, \dots, e_n\} = X_n.$$

2. **Kiểm tra $x - P_n(x) \in X_n^\perp$:**
   Với mỗi $j \in \{1, 2, \dots, n\}$, sử dụng tính tuyến tính ở biến thứ nhất của tích vô hướng và tính trực chuẩn $\langle e_k, e_j \rangle = \delta_{kj}$:

   $$\langle x - P_n(x), e_j \rangle = \left\langle x - \sum_{k=1}^n \langle x, e_k \rangle e_k, \, e_j \right\rangle = \langle x, e_j \rangle - \sum_{k=1}^n \langle x, e_k \rangle \langle e_k, e_j \rangle = \langle x, e_j \rangle - \sum_{k=1}^n \langle x, e_k \rangle \delta_{kj} = \langle x, e_j \rangle - \langle x, e_j \rangle = 0.$$

   Với mọi phần tử $u \in X_n$, tồn tại các vô hướng $\alpha_1, \dots, \alpha_n \in \mathbb{K}$ sao cho $u = \sum_{j=1}^n \alpha_j e_j$. Khi đó:

   $$\langle x - P_n(x), u \rangle = \left\langle x - P_n(x), \sum_{j=1}^n \alpha_j e_j \right\rangle = \sum_{j=1}^n \overline{\alpha_j} \langle x - P_n(x), e_j \rangle = 0.$$

   (Nếu $\mathbb{K} = \mathbb{R}$ thì $\overline{\alpha_j} = \alpha_j$.) Suy ra $x - P_n(x) \perp u$ với mọi $u \in X_n$, hay

   $$x - P_n(x) \in X_n^\perp.$$

3. **Tính chất cực tiểu khoảng cách và tính duy nhất (đồng thời $X_n$ đóng):**
   - Trước hết, $X_n = \operatorname{span}\{e_1, \dots, e_n\}$ là không gian vector con hữu hạn chiều ($\dim X_n = n$, vì hệ trực chuẩn $\{e_1, \dots, e_n\}$ độc lập tuyến tính) trong không gian Hilbert $X$, nên $X_n$ đầy đủ (đẳng cấu tuyến tính đồng phôi với $\mathbb{K}^n$) và do đó $X_n$ là một không gian con đóng của $X$.
   - Với mọi $u \in X_n$, ta có $P_n(x) - u \in X_n$. Vì $x - P_n(x) \in X_n^\perp$ nên $(x - P_n(x)) \perp (P_n(x) - u)$. Áp dụng định lý Pythagore:

   $$\|x - u\|^2 = \|(x - P_n(x)) + (P_n(x) - u)\|^2 = \|x - P_n(x)\|^2 + \|P_n(x) - u\|^2 \ge \|x - P_n(x)\|^2.$$

   Đẳng thức xảy ra khi và chỉ khi $\|P_n(x) - u\| = 0 \iff u = P_n(x)$.
   - Hơn nữa, nếu $x = y + z$ với $y \in X_n$ và $z \in X_n^\perp$, thì từ $P_n(x) + (x - P_n(x)) = y + z$ suy ra

   $$P_n(x) - y = z - (x - P_n(x)) \in X_n \cap X_n^\perp,$$

   nên $\|P_n(x) - y\|^2 = \langle P_n(x) - y, P_n(x) - y \rangle = 0 \implies y = P_n(x)$ và $z = x - P_n(x)$.

Vậy theo Định lý hình chiếu trực giao lên không gian con đóng, $P_n(x)$ là hình chiếu trực giao duy nhất của $x$ lên $X_n = \operatorname{span}\{e_1, \dots, e_n\}$.

**b) Chứng minh $\lim_{n \to \infty} \|P_n(x) - I(x)\| = 0$ với mọi $x \in X$, nhưng $\|P_n - I\| \not\to 0$:**

1. **Chứng minh $\lim_{n \to \infty} \|P_n(x) - I(x)\| = 0$ với mọi $x \in X$:**
   Lấy bất kỳ $x \in X$. Từ ý (a), $x - P_n(x) \in X_n^\perp$ và $P_n(x) \in X_n$, nên $(x - P_n(x)) \perp P_n(x)$. Theo định lý Pythagore:

   $$\|x\|^2 = \|x - P_n(x)\|^2 + \|P_n(x)\|^2.$$

   Mặt khác, vì $\{e_1, \dots, e_n\}$ trực chuẩn nên

   $$\|P_n(x)\|^2 = \left\|\sum_{k=1}^n \langle x, e_k \rangle e_k\right\|^2 = \sum_{k=1}^n |\langle x, e_k \rangle|^2.$$

   Do $I(x) = x$, ta thu được

   $$\|P_n(x) - I(x)\|^2 = \|x - P_n(x)\|^2 = \|x\|^2 - \sum_{k=1}^n |\langle x, e_k \rangle|^2.$$

   Vì hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ là hệ đầy đủ trong không gian Hilbert $X$, theo đẳng thức Parseval (đã chứng minh ở Câu $4$), ta có $\|x\|^2 = \sum_{k=1}^\infty |\langle x, e_k \rangle|^2$. Do đó, khi $n \to \infty$:

   $$\lim_{n \to \infty} \|P_n(x) - I(x)\|^2 = \|x\|^2 - \lim_{n \to \infty} \sum_{k=1}^n |\langle x, e_k \rangle|^2 = \|x\|^2 - \sum_{k=1}^\infty |\langle x, e_k \rangle|^2 = 0.$$

   Suy ra

   $$\lim_{n \to \infty} \|P_n(x) - I(x)\| = 0 \quad \forall x \in X.$$

2. **Chứng minh $\|P_n - I\| \not\to 0$:**
   Trước hết, kiểm tra $P_n - I$ là toán tử tuyến tính liên tục trên $X$ (để chuẩn toán tử $\|P_n - I\|$ xác định):
   - Với mọi $x, y \in X$ và $\alpha, \beta \in \mathbb{K}$, theo tính tuyến tính ở biến thứ nhất của tích vô hướng:

   $$P_n(\alpha x + \beta y) = \sum_{k=1}^n \langle \alpha x + \beta y, e_k \rangle e_k = \alpha \sum_{k=1}^n \langle x, e_k \rangle e_k + \beta \sum_{k=1}^n \langle y, e_k \rangle e_k = \alpha P_n(x) + \beta P_n(y).$$

   Do $P_n$ và $I$ đều tuyến tính, hiệu $P_n - I$ là toán tử tuyến tính trên $X$.
   - Với mọi $x \in X$, từ đẳng thức $\|x\|^2 = \|P_n(x) - I(x)\|^2 + \|P_n(x)\|^2$ ở trên suy ra

   $$\|(P_n - I)(x)\| \le \|x\| \quad \forall x \in X.$$

   Vậy $P_n - I$ là toán tử tuyến tính bị chặn (liên tục) trên $X$ và $\|P_n - I\| \le 1$.

   Bây giờ, với mỗi $n \in \mathbb{N}^*$ cố định, xét phần tử $e_{n+1}$ của hệ trực chuẩn $\{e_k\}_{k=1}^\infty$. Ta có $\|e_{n+1}\| = 1$ (nói riêng $e_{n+1} \neq 0$), và với mọi $k \in \{1, 2, \dots, n\}$ thì $k \neq n + 1$, nên $\langle e_{n+1}, e_k \rangle = 0$. Từ đó:

   $$P_n(e_{n+1}) = \sum_{k=1}^n \langle e_{n+1}, e_k \rangle e_k = 0.$$

   Suy ra

   $$(P_n - I)(e_{n+1}) = P_n(e_{n+1}) - I(e_{n+1}) = 0 - e_{n+1} = -e_{n+1},$$

   do đó

   $$\|(P_n - I)(e_{n+1})\| = \|-e_{n+1}\| = \|e_{n+1}\| = 1.$$

   Theo công thức chuẩn của toán tử tuyến tính liên tục, với mọi $n \in \mathbb{N}^*$:

   $$\|P_n - I\| = \sup_{\|x\| = 1} \|(P_n - I)(x)\| \ge \|(P_n - I)(e_{n+1})\| = 1.$$

   (Kết hợp với $\|P_n - I\| \le 1$, thực chất ta có $\|P_n - I\| = 1$ với mọi $n \in \mathbb{N}^*$.)

   Vì $\|P_n - I\| \ge 1$ với mọi $n \in \mathbb{N}^*$, dãy $\{\|P_n - I\|\}$ không thể hội tụ về $0$, tức là

   $$\|P_n - I\| \not\to 0.$$

---

### Câu 6 (1,5 điểm)

#### 1. Đề bài
Phát biểu và chứng minh cách làm đầy đủ một không gian độ đo.

#### 2. Kiến thức sử dụng
- **$\sigma$-đại số và không gian đo (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 1.2, trang 8–10; Bản đồ kiến thức mục 65, 66):**
  - $(X, \mathcal{F}, \mu)$ là một không gian đo nếu $\mathcal{F}$ là một $\sigma$-đại số trên $X$ (thỏa mãn $X \in \mathcal{F}$, đóng kín với phép lấy phần bù và đóng kín với phép hợp đếm được) và $\mu : \mathcal{F} \to [0, +\infty]$ là một độ đo ($\mu(\emptyset) = 0$ và $\mu$ có tính $\sigma$-cộng tính).
  - Các tính chất cơ bản của độ đo (`Tuan_6-8_Do_do_tich_phan.pdf`, trang 12; Bản đồ kiến thức mục 67): tính đơn điệu ($A \subset B \implies \mu(A) \le \mu(B)$) và tính dưới $\sigma$-cộng tính ($\mu(\bigcup_{n=1}^\infty A_n) \le \sum_{n=1}^\infty \mu(A_n)$).
- **Độ đo đủ (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 1.3, trang 22; Bản đồ kiến thức mục 73):** Độ đo $\mu$ trên $\sigma$-đại số $\mathcal{F}$ được gọi là *độ đo đủ* nếu mọi tập con của tập có độ đo $0$ đều đo được và có độ đo $0$:

  $$N \subset E, \; E \in \mathcal{F}, \; \mu(E) = 0 \implies N \in \mathcal{F} \text{ và } \mu(N) = 0.$$

  Khi đó $(X, \mathcal{F}, \mu)$ gọi là *không gian độ đo đủ*.

#### 3. Cách tiếp cận & xử lý bài toán
- **Cấu trúc xây dựng chuẩn theo giáo trình & bài tập HUST (`Baitap.pdf`, Chương 2, Bài 6):**
  1. Từ không gian đo $(X, \mathcal{F}, \mu)$, định nghĩa họ tập mở rộng

     $$\mathcal{F}^* = \{E \subset X : \exists A, B \in \mathcal{F} \text{ sao cho } A \subset E \subset B \text{ và } \mu(B \setminus A) = 0\},$$

     và gán $\mu^*(E) := \mu(A)$. (Cũng nêu cách viết tương đương $\mathcal{F}^* = \{A \cup N : A \in \mathcal{F}, \exists M \in \mathcal{F}, N \subset M, \mu(M) = 0\}$.)
  2. Chứng minh lần lượt $4$ bước đầy đủ:
     - **Bước 1:** $\mu^*$ xác định tốt (độc lập với cách chọn $A, B \in \mathcal{F}$). Dùng phân tích $A_1 = (A_1 \cap A_2) \cup (A_1 \setminus A_2)$ để tránh phép trừ $\infty - \infty$ khi $\mu(A_1) = +\infty$.
     - **Bước 2:** $\mathcal{F} \subset \mathcal{F}^*$, $\mu^*|_{\mathcal{F}} = \mu$, và $\mathcal{F}^*$ là một $\sigma$-đại số trên $X$.
     - **Bước 3:** $\mu^*$ là một độ đo trên $\mathcal{F}^*$ và $(X, \mathcal{F}^*, \mu^*)$ là không gian độ đo đủ.
     - **Bước 4:** Tính tối tiểu (duy nhất nhỏ nhất): mọi mở rộng đủ $(X, \mathcal{G}, \nu)$ của $(X, \mathcal{F}, \mu)$ đều thỏa mãn $\mathcal{F}^* \subset \mathcal{G}$ và $\nu|_{\mathcal{F}^*} = \mu^*$.
- **Lỗi dễ mất điểm:** Quên chứng minh $\mu^*$ *xác định tốt* (không phụ thuộc cách chọn $A, B$); hoặc dùng phép trừ $\mu(B_1) - \mu(A_1)$ khi $\mu(A_1)$ có thể bằng $+\infty$; hoặc quên chứng minh $\mu^*$ thực sự là độ đo đủ trên $\mathcal{F}^*$.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu (Cách làm đầy đủ một không gian độ đo):**

Cho một không gian đo $(X, \mathcal{F}, \mu)$ bất kỳ (trong đó $\mathcal{F}$ là một $\sigma$-đại số trên $X$ và $\mu : \mathcal{F} \to [0, +\infty]$ là một độ đo). Đặt

$$\mathcal{F}^* = \{E \subset X : \exists A, B \in \mathcal{F} \text{ sao cho } A \subset E \subset B \text{ và } \mu(B \setminus A) = 0\}.$$

*(Nhận xét tương đương: $\mathcal{F}^*$ cũng có thể viết dưới dạng $\mathcal{F}^* = \{A \cup N : A \in \mathcal{F}, \; \exists M \in \mathcal{F} \text{ sao cho } N \subset M \text{ và } \mu(M) = 0\}$, vì với $A \subset E \subset B$ ta viết $E = A \cup (E \setminus A)$ với $E \setminus A \subset B \setminus A$, và ngược lại với $E = A \cup N$, $N \subset M$ ta chọn $B = A \cup M$.)*

Với mỗi $E \in \mathcal{F}^*$, chọn $A, B \in \mathcal{F}$ sao cho $A \subset E \subset B$ và $\mu(B \setminus A) = 0$, rồi định nghĩa

$$\mu^*(E) := \mu(A).$$

Khi đó:
1. Hàm tập $\mu^*$ xác định tốt (giá trị $\mu^*(E)$ không phụ thuộc vào cách chọn cặp $A, B \in \mathcal{F}$).
2. $\mathcal{F}^*$ là một $\sigma$-đại số trên $X$ chứa $\mathcal{F}$, và hạn chế $\mu^*|_{\mathcal{F}} = \mu$.
3. $\mu^*$ là một độ đo trên $\mathcal{F}^*$ và $(X, \mathcal{F}^*, \mu^*)$ là một **không gian độ đo đủ**.
4. $(X, \mathcal{F}^*, \mu^*)$ là mở rộng đủ nhỏ nhất của $(X, \mathcal{F}, \mu)$: nếu $(X, \mathcal{G}, \nu)$ là một không gian độ đo đủ với $\mathcal{F} \subset \mathcal{G}$ và $\nu|_{\mathcal{F}} = \mu$, thì $\mathcal{F}^* \subset \mathcal{G}$ và $\nu|_{\mathcal{F}^*} = \mu^*$.

Không gian $(X, \mathcal{F}^*, \mu^*)$ được gọi là **sự làm đầy đủ** (hay *bao đầy đủ*) của không gian độ đo $(X, \mathcal{F}, \mu)$.

**2. Chứng minh:**

**Bước 1: Chứng minh $\mu^*$ xác định tốt.**

Giả sử $E \in \mathcal{F}^*$ và tồn tại hai cặp tập $(A_1, B_1)$ và $(A_2, B_2)$ trong $\mathcal{F}$ sao cho

$$A_1 \subset E \subset B_1, \quad \mu(B_1 \setminus A_1) = 0 \qquad \text{và} \qquad A_2 \subset E \subset B_2, \quad \mu(B_2 \setminus A_2) = 0.$$

Vì $A_1 \subset E \subset B_2$, ta có $A_1 \setminus A_2 \subset B_2 \setminus A_2$. Vì $A_1 \setminus A_2 \in \mathcal{F}$ và $B_2 \setminus A_2 \in \mathcal{F}$, theo tính đơn điệu của độ đo $\mu$:

$$0 \le \mu(A_1 \setminus A_2) \le \mu(B_2 \setminus A_2) = 0 \implies \mu(A_1 \setminus A_2) = 0.$$

Phân tích $A_1 = (A_1 \cap A_2) \cup (A_1 \setminus A_2)$ thành hợp rời nhau của hai tập thuộc $\mathcal{F}$, theo tính cộng tính của $\mu$ ta được:

$$\mu(A_1) = \mu(A_1 \cap A_2) + \mu(A_1 \setminus A_2) = \mu(A_1 \cap A_2) + 0 = \mu(A_1 \cap A_2).$$

Lập luận đối xứng từ $A_2 \subset E \subset B_1$, ta có $A_2 \setminus A_1 \subset B_1 \setminus A_1$, suy ra

$$0 \le \mu(A_2 \setminus A_1) \le \mu(B_1 \setminus A_1) = 0 \implies \mu(A_2 \setminus A_1) = 0.$$

Phân tích $A_2 = (A_1 \cap A_2) \cup (A_2 \setminus A_1)$ thành hợp rời nhau của hai tập thuộc $\mathcal{F}$, ta thu được:

$$\mu(A_2) = \mu(A_1 \cap A_2) + \mu(A_2 \setminus A_1) = \mu(A_1 \cap A_2) + 0 = \mu(A_1 \cap A_2).$$

Vậy $\mu(A_1) = \mu(A_2)$, chứng tỏ $\mu^*(E)$ không phụ thuộc vào cách chọn cặp $A, B \in \mathcal{F}$.

**Bước 2: Chứng minh $\mathcal{F} \subset \mathcal{F}^*$, $\mu^*|_{\mathcal{F}} = \mu$ và $\mathcal{F}^*$ là $\sigma$-đại số trên $X$.**

- Với mọi $E \in \mathcal{F}$, chọn $A = B = E \in \mathcal{F}$, ta có $E \subset E \subset E$ và $\mu(E \setminus E) = \mu(\emptyset) = 0$. Do đó $E \in \mathcal{F}^*$ và $\mu^*(E) = \mu(E)$. Suy ra $\mathcal{F} \subset \mathcal{F}^*$ và $\mu^*|_{\mathcal{F}} = \mu$.
- Kiểm tra $3$ tiên đề của $\sigma$-đại số cho $\mathcal{F}^*$:
  1. *Chứa $X$:* Vì $X \in \mathcal{F}$ và $\mathcal{F} \subset \mathcal{F}^*$, ta có $X \in \mathcal{F}^*$.
  2. *Đóng kín đối với phần bù:* Lấy $E \in \mathcal{F}^*$. Khi đó tồn tại $A, B \in \mathcal{F}$ sao cho $A \subset E \subset B$ và $\mu(B \setminus A) = 0$. Lấy phần bù trong $X$, ta được:

     $$X \setminus B \subset X \setminus E \subset X \setminus A.$$

     Vì $\mathcal{F}$ là $\sigma$-đại số nên $X \setminus B \in \mathcal{F}$ và $X \setminus A \in \mathcal{F}$. Hơn nữa,

     $$(X \setminus A) \setminus (X \setminus B) = (X \setminus A) \cap B = B \setminus A,$$

     nên $\mu((X \setminus A) \setminus (X \setminus B)) = \mu(B \setminus A) = 0$. Vậy $X \setminus E \in \mathcal{F}^*$.
  3. *Đóng kín đối với hợp đếm được:* Cho dãy tập hợp $\{E_n\}_{n=1}^\infty \subset \mathcal{F}^*$. Với mỗi $n \ge 1$, tồn tại $A_n, B_n \in \mathcal{F}$ sao cho $A_n \subset E_n \subset B_n$ và $\mu(B_n \setminus A_n) = 0$. Đặt

     $$A = \bigcup_{n=1}^\infty A_n, \qquad E = \bigcup_{n=1}^\infty E_n, \qquad B = \bigcup_{n=1}^\infty B_n.$$

     Vì $\mathcal{F}$ là $\sigma$-đại số nên $A \in \mathcal{F}$, $B \in \mathcal{F}$, và rõ ràng $A \subset E \subset B$. Mặt khác, với mọi $x \in B \setminus A$, tồn tại $n \ge 1$ sao cho $x \in B_n$ và $x \notin \bigcup_{k=1}^\infty A_k$, suy ra $x \notin A_n$, tức là $x \in B_n \setminus A_n$. Do đó:

     $$B \setminus A \subset \bigcup_{n=1}^\infty (B_n \setminus A_n).$$

     Theo tính đơn điệu và tính dưới $\sigma$-cộng tính của độ đo $\mu$ trên $\mathcal{F}$:

     $$0 \le \mu(B \setminus A) \le \mu\left(\bigcup_{n=1}^\infty (B_n \setminus A_n)\right) \le \sum_{n=1}^\infty \mu(B_n \setminus A_n) = \sum_{n=1}^\infty 0 = 0.$$

     Suy ra $\mu(B \setminus A) = 0$, chứng tỏ $E = \bigcup_{n=1}^\infty E_n \in \mathcal{F}^*$.

Vậy $\mathcal{F}^*$ là một $\sigma$-đại số trên $X$.

**Bước 3: Chứng minh $\mu^*$ là độ đo trên $\mathcal{F}^*$ và $(X, \mathcal{F}^*, \mu^*)$ là không gian độ đo đủ.**

- *Tính không âm và giá trị tại tập rỗng:* Với mọi $E \in \mathcal{F}^*$, $\mu^*(E) = \mu(A) \in [0, +\infty]$. Vì $\emptyset \in \mathcal{F}$, ta có $\mu^*(\emptyset) = \mu(\emptyset) = 0$.
- *Tính $\sigma$-cộng tính:* Cho dãy $\{E_n\}_{n=1}^\infty \subset \mathcal{F}^*$ đôi một rời nhau ($E_i \cap E_j = \emptyset$ với $i \neq j$). Với mỗi $n \ge 1$, tồn tại $A_n, B_n \in \mathcal{F}$ sao cho $A_n \subset E_n \subset B_n$ và $\mu(B_n \setminus A_n) = 0$.
  Vì $A_n \subset E_n$ và các $E_n$ đôi một rời nhau, các tập $A_n \in \mathcal{F}$ cũng đôi một rời nhau. Đặt $A = \bigcup_{n=1}^\infty A_n \in \mathcal{F}$ và $B = \bigcup_{n=1}^\infty B_n \in \mathcal{F}$. Như đã chứng minh ở Bước 2, ta có $A \subset \bigcup_{n=1}^\infty E_n \subset B$ và $\mu(B \setminus A) = 0$.
  Theo định nghĩa của $\mu^*$ và tính $\sigma$-cộng tính của $\mu$ trên $\mathcal{F}$:

  $$\mu^*\left(\bigcup_{n=1}^\infty E_n\right) = \mu(A) = \mu\left(\bigcup_{n=1}^\infty A_n\right) = \sum_{n=1}^\infty \mu(A_n) = \sum_{n=1}^\infty \mu^*(E_n).$$

  Vậy $\mu^*$ là một độ đo trên $\mathcal{F}^*$, nên $(X, \mathcal{F}^*, \mu^*)$ là một không gian đo.
- *Tính đủ của $\mu^*$:* Giả sử $N \subset E$ với $E \in \mathcal{F}^*$ và $\mu^*(E) = 0$.
  Vì $E \in \mathcal{F}^*$, tồn tại $A, B \in \mathcal{F}$ sao cho $A \subset E \subset B$ và $\mu(B \setminus A) = 0$. Theo định nghĩa $\mu^*(E) = \mu(A)$, nên $\mu(A) = 0$.
  Xét cặp tập $\emptyset, B \in \mathcal{F}$. Ta có $\emptyset \subset N \subset E \subset B$, và vì $B = A \cup (B \setminus A)$ là hợp rời nhau của hai tập thuộc $\mathcal{F}$, ta có

  $$\mu(B \setminus \emptyset) = \mu(B) = \mu(A) + \mu(B \setminus A) = 0 + 0 = 0.$$

  Theo định nghĩa của $\mathcal{F}^*$ và $\mu^*$, suy ra $N \in \mathcal{F}^*$ và $\mu^*(N) = \mu(\emptyset) = 0$.
  Vậy $\mu^*$ là độ đo đủ trên $\mathcal{F}^*$, tức là $(X, \mathcal{F}^*, \mu^*)$ là một không gian độ đo đủ.

**Bước 4: Chứng minh tính nhỏ nhất của bao đầy đủ $(X, \mathcal{F}^*, \mu^*)$.**

Giả sử $(X, \mathcal{G}, \nu)$ là một không gian độ đo đủ bất kỳ sao cho $\mathcal{F} \subset \mathcal{G}$ và $\nu|_{\mathcal{F}} = \mu$. Lấy bất kỳ $E \in \mathcal{F}^*$, tồn tại $A, B \in \mathcal{F} \subset \mathcal{G}$ sao cho $A \subset E \subset B$ và $\mu(B \setminus A) = 0$.

Khi đó $B \setminus A \in \mathcal{F} \subset \mathcal{G}$ và $\nu(B \setminus A) = \mu(B \setminus A) = 0$. Vì $E \setminus A \subset B \setminus A$ và $\nu$ là độ đo đủ trên $\mathcal{G}$, ta suy ra $E \setminus A \in \mathcal{G}$ và $\nu(E \setminus A) = 0$.

Do $E = A \cup (E \setminus A)$ là hợp rời nhau của hai tập thuộc $\mathcal{G}$, ta có $E \in \mathcal{G}$ và

$$\nu(E) = \nu(A) + \nu(E \setminus A) = \mu(A) + 0 = \mu^*(E).$$

Vậy $\mathcal{F}^* \subset \mathcal{G}$ và $\nu|_{\mathcal{F}^*} = \mu^*$. Quá trình chứng minh hoàn tất.
