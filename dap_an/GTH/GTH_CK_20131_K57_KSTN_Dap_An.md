# Đáp Án Chi Tiết — Kỳ 20131 (K57 KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20131_K57_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề thi môn Giải Tích Hàm — KSTN 2013 (90 phút)

### Câu 1

#### 1. Đề bài
1. Chứng minh định lý Banach về điểm bất động của ánh xạ co.
2. Chứng minh rằng trong không gian metric, một tập hợp compact là tập đủ và bị chặn. Điều ngược lại có đúng không? Vì sao? Tìm ví dụ về không gian metric trong đó mọi tập đóng và bị chặn là tập compact.

#### 2. Kiến thức sử dụng
- **Không gian metric đầy đủ & dãy Cauchy** (`Tuan_1-5_Khong_gian_metric.pdf`, mục 2.1; Bản đồ kiến thức mục 25–28): Dãy $\{x_n\}$ trong $(X, d)$ là dãy Cauchy nếu với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}$ sao cho $d(x_m, x_n) < \varepsilon$ với mọi $m, n \ge N_0$. Không gian metric $(X, d)$ là đầy đủ nếu mọi dãy Cauchy trong $X$ đều hội tụ về một điểm thuộc $X$. Tập con $A \subset X$ gọi là *tập đủ* (không gian con đầy đủ) nếu không gian metric cảm sinh $(A, d)$ là đầy đủ.
- **Ánh xạ co và Định lý Banach** (`Tuan_1-5_Khong_gian_metric.pdf`, mục 4.2; Bản đồ kiến thức mục 51–52): Cho không gian metric $(X, d)$ khác rỗng. Ánh xạ $T : X \to X$ gọi là ánh xạ co nếu tồn tại hằng số $0 \le \theta < 1$ (trong giáo trình ghi $0 < \theta < 1$, nếu $\theta = 0$ thì $T$ là ánh xạ hằng) sao cho $d(Tx_1, Tx_2) \le \theta d(x_1, x_2)$ với mọi $x_1, x_2 \in X$. Điểm $x^* \in X$ gọi là điểm bất động của $T$ nếu $Tx^* = x^*$.
- **Tập compact, tính đóng, tính bị chặn và hoàn toàn bị chặn** (`Tuan_1-5_Khong_gian_metric.pdf`, mục 3.1–3.2; Bản đồ kiến thức mục 38–46):
  - Tập $A \subset X$ gọi là *compact* nếu từ mọi dãy $\{x_n\} \subset A$ đều trích ra được một dãy con $\{x_{n_k}\}$ hội tụ đến một điểm $x \in A$.
  - Tập $A$ gọi là *bị chặn* nếu $A = \emptyset$ hoặc tồn tại $x_0 \in X$ và $R > 0$ sao cho $A \subset B(x_0, R)$.
  - Tập $A$ gọi là *hoàn toàn bị chặn* nếu với mọi $\varepsilon > 0$, tồn tại hữu hạn hình cầu $B_1, B_2, \dots, B_k$ bán kính $\varepsilon$ sao cho $A \subset \bigcup_{i=1}^k B_i$.
  - **Đặc trưng Hausdorff:** Trong không gian metric đầy đủ, tập $A$ là compact khi và chỉ khi $A$ đóng và hoàn toàn bị chặn.
  - **Tập compact trong $\mathbb{R}^n$:** Một tập con của $\mathbb{R}^n$ (với metric Euclid thông thường) là compact khi và chỉ khi nó đóng và bị chặn.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1:** Phát biểu rõ giả thiết của Định lý Banach ($X \neq \emptyset$, $(X, d)$ đầy đủ, $T : X \to X$ là ánh xạ co với hệ số $\theta \in [0, 1)$), sau đó chứng minh lần lượt hai phần:
  - *Sự tồn tại:* Chọn $x_0 \in X$, lập dãy lặp Picard $x_{n+1} = T(x_n)$, đánh giá $d(x_{n+1}, x_n) \le \theta^n d(x_1, x_0)$ bằng quy nạp, dùng bất đẳng thức tam giác và tổng cấp số nhân lùi để chứng minh $\{x_n\}$ là dãy Cauchy. Sử dụng tính đầy đủ của $X$ suy ra $x_n \to x^* \in X$, và dùng tính liên tục của $T$ (suy ra từ tính co) để kết luận $T(x^*) = x^*$.
  - *Tính duy nhất:* Giả sử có hai điểm bất động $x^*, \tilde{x}$, dùng bất đẳng thức co $d(x^*, \tilde{x}) \le \theta d(x^*, \tilde{x})$ với $0 \le \theta < 1$ để suy ra $d(x^*, \tilde{x}) = 0$.
- **Ý 2:**
  - *Chiều thuận:* Để chứng minh $A$ compact thì $A$ là *tập đủ*, lấy một dãy Cauchy bất kỳ $\{x_n\} \subset A$, dùng tính compact trích dãy con hội tụ về $x_0 \in A$, rồi chứng minh toàn dãy $\{x_n\}$ cũng hội tụ về $x_0 \in A$ nhờ bất đẳng thức tam giác (và nhận xét thêm rằng do $A$ đầy đủ nên $A$ cũng đóng trong $X$). Để chứng minh $A$ *bị chặn*, xét $A \neq \emptyset$ và dùng phản chứng trực tiếp (nếu không bị chặn thì tồn tại $x_n \in A$ với $d(x_n, a) \ge n$, mâu thuẫn với việc trích được dãy con hội tụ) hoặc đi qua tính chất hoàn toàn bị chặn.
  - *Chiều đảo:* Khẳng định **không đúng** vì trong không gian vô hạn chiều (hoặc không gian metric rời rạc vô hạn), *bị chặn* yếu hơn thực sự so với *hoàn toàn bị chặn*. Đưa ra phản ví dụ cụ thể và kiểm tra đầy đủ cả 3 tính chất: đủ, bị chặn, và không compact.
  - *Ví dụ không gian metric trong đó mọi tập đóng và bị chặn là compact:* Chọn không gian Euclid $\mathbb{R}^n$ ($n \ge 1$) với metric thông thường và chứng minh trực tiếp (chia khối hộp thành lưới hữu hạn hình cầu bán kính $\varepsilon$ để chỉ ra tập bị chặn là hoàn toàn bị chặn, kết hợp tính đầy đủ của $\mathbb{R}^n$).
- **Lỗi dễ mất điểm:** Quên chứng minh $T$ liên tục trước khi chuyển qua giới hạn $x_{n+1} = T(x_n)$; nhầm lẫn giữa "tập đủ" (mọi dãy Cauchy trong $A$ hội tụ tới điểm thuộc $A$) và "tập đóng"; hoặc nêu phản ví dụ chiều đảo nhưng không chứng minh chặt chẽ lý do không compact.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu và chứng minh định lý Banach về điểm bất động của ánh xạ co:**

**Phát biểu định lý:** Cho $(X, d)$ là một không gian metric đầy đủ khác rỗng và $T : X \to X$ là một ánh xạ co, tức là tồn tại hằng số $\theta \in [0, 1)$ sao cho

$$d(Tx, Ty) \le \theta\, d(x, y), \quad \forall x, y \in X.$$

Khi đó, $T$ có một điểm bất động duy nhất $x^* \in X$ (tức là $Tx^* = x^*$). Hơn nữa, với mọi $x_0 \in X$, dãy lặp $x_{n+1} = T(x_n)$ ($n \ge 0$) hội tụ về $x^*$.

**Chứng minh:**

*Bước 1: Chứng minh sự tồn tại điểm bất động.*  
Vì $X \neq \emptyset$, ta chọn một điểm $x_0 \in X$ bất kỳ và xây dựng dãy $\{x_n\}_{n=0}^\infty \subset X$ theo công thức truy hồi:

$$x_1 = T(x_0), \quad x_{n+1} = T(x_n) \quad \text{với mọi } n \ge 0.$$

Ta chứng minh bằng quy nạp theo $n$ rằng

$$d(x_{n+1}, x_n) \le \theta^n\, d(x_1, x_0), \quad \forall n \ge 0.$$

- Với $n = 0$: $d(x_1, x_0) \le \theta^0\, d(x_1, x_0) = d(x_1, x_0)$ (hiển nhiên đúng).
- Giả sử bất đẳng thức đúng với $n = k \ge 0$, tức là $d(x_{k+1}, x_k) \le \theta^k\, d(x_1, x_0)$. Khi đó với $n = k + 1$:

$$d(x_{k+2}, x_{k+1}) = d\bigl(T(x_{k+1}), T(x_k)\bigr) \le \theta\, d(x_{k+1}, x_k) \le \theta \cdot \theta^k\, d(x_1, x_0) = \theta^{k+1}\, d(x_1, x_0).$$

Theo nguyên lý quy nạp, bất đẳng thức trên đúng với mọi $n \ge 0$.

Tiếp theo, ta chứng minh $\{x_n\}$ là dãy Cauchy trong $(X, d)$. Với mọi cặp số nguyên $m > n \ge 0$, áp dụng bất đẳng thức tam giác liên tiếp, ta có:

$$d(x_m, x_n) \le \sum_{k=n}^{m-1} d(x_{k+1}, x_k) \le \sum_{k=n}^{m-1} \theta^k\, d(x_1, x_0) = \theta^n \frac{1 - \theta^{m-n}}{1 - \theta}\, d(x_1, x_0) \le \frac{\theta^n}{1 - \theta}\, d(x_1, x_0).$$

Vì $0 \le \theta < 1$, ta có $\lim_{n \to \infty} \frac{\theta^n}{1 - \theta}\, d(x_1, x_0) = 0$. Do đó, với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}$ sao cho $\frac{\theta^{N_0}}{1 - \theta}\, d(x_1, x_0) < \varepsilon$. Khi đó, với mọi $m, n \ge N_0$:
- Nếu $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$.
- Nếu $m > n \ge N_0$ thì $d(x_m, x_n) \le \frac{\theta^n}{1 - \theta}\, d(x_1, x_0) \le \frac{\theta^{N_0}}{1 - \theta}\, d(x_1, x_0) < \varepsilon$.
- Nếu $n > m \ge N_0$ thì $d(x_m, x_n) = d(x_n, x_m) < \varepsilon$.

Vậy $\{x_n\}$ là một dãy Cauchy trong $(X, d)$. Vì $(X, d)$ là không gian metric đầy đủ, tồn tại $x^* \in X$ sao cho

$$\lim_{n \to \infty} x_n = x^*.$$

Ta kiểm tra $x^*$ là điểm bất động của $T$. Với mọi $n \ge 0$, ta có:

$$0 \le d\bigl(T(x^*), x_{n+1}\bigr) = d\bigl(T(x^*), T(x_n)\bigr) \le \theta\, d(x^*, x_n).$$

Vì $\lim_{n \to \infty} d(x^*, x_n) = 0$ nên $\lim_{n \to \infty} d(T(x^*), x_{n+1}) = 0$, tức là $\lim_{n \to \infty} x_{n+1} = T(x^*)$. Mặt khác $\lim_{n \to \infty} x_{n+1} = x^*$. Theo tính duy nhất của giới hạn trong không gian metric, suy ra $T(x^*) = x^*$.

*Bước 2: Chứng minh tính duy nhất của điểm bất động.*  
Giả sử $\tilde{x} \in X$ cũng là một điểm bất động của $T$, tức là $T(\tilde{x}) = \tilde{x}$. Khi đó:

$$0 \le d(x^*, \tilde{x}) = d\bigl(T(x^*), T(\tilde{x})\bigr) \le \theta\, d(x^*, \tilde{x}),$$

suy ra $(1 - \theta)\, d(x^*, \tilde{x}) \le 0$. Vì $1 - \theta > 0$ và $d(x^*, \tilde{x}) \ge 0$, ta phải có $d(x^*, \tilde{x}) = 0$, hay $x^* = \tilde{x}$.

Vậy $T$ có điểm bất động duy nhất trong $X$.

---

**2. Tập compact là tập đủ và bị chặn; chiều ngược lại và ví dụ:**

*a) Chứng minh trong không gian metric $(X, d)$, mọi tập hợp compact $A \subset X$ đều là tập đủ và bị chặn:*

Nếu $A = \emptyset$ thì $A$ hiển nhiên là tập đủ và bị chặn. Xét trường hợp $A \neq \emptyset$.

- **Chứng minh $A$ là tập đủ (không gian con đầy đủ):**  
  Lấy $\{x_n\}_{n=1}^\infty$ là một dãy Cauchy bất kỳ trong không gian metric con $(A, d)$. Vì $A$ là tập compact, từ dãy $\{x_n\} \subset A$ trích ra được một dãy con $\{x_{n_k}\}_{k=1}^\infty$ hội tụ đến một điểm $x_0 \in A$, tức là $\lim_{k \to \infty} d(x_{n_k}, x_0) = 0$.  
  Với mọi $\varepsilon > 0$:
  - Vì $\{x_n\}$ là dãy Cauchy nên tồn tại $N_1 \in \mathbb{N}^*$ sao cho $d(x_m, x_n) < \frac{\varepsilon}{2}$ với mọi $m, n \ge N_1$.
  - Vì $x_{n_k} \to x_0$ và $n_k \to \infty$ khi $k \to \infty$, tồn tại $K \in \mathbb{N}^*$ sao cho $n_K \ge N_1$ và $d(x_{n_K}, x_0) < \frac{\varepsilon}{2}$.  
  Khi đó, với mọi $n \ge N_1$, áp dụng bất đẳng thức tam giác ta được:

  $$d(x_n, x_0) \le d(x_n, x_{n_K}) + d(x_{n_K}, x_0) < \frac{\varepsilon}{2} + \frac{\varepsilon}{2} = \varepsilon.$$

  Suy ra $\lim_{n \to \infty} x_n = x_0 \in A$. Vậy mọi dãy Cauchy trong $A$ đều hội tụ đến một phần tử thuộc $A$, tức là $A$ là tập đủ. *(Hơn nữa, từ đây suy ra $A$ cũng là tập đóng trong $X$: nếu $\{y_n\} \subset A$ hội tụ tới $y \in X$ thì $\{y_n\}$ là dãy Cauchy trong $A$, nên hội tụ tới $x_0 \in A$, do tính duy nhất của giới hạn suy ra $y = x_0 \in A$.)*

- **Chứng minh $A$ bị chặn:**  
  Cố định một điểm $a \in A$. Giả sử phản chứng rằng $A$ không bị chặn. Khi đó, với mỗi số nguyên dương $n \ge 1$, hình cầu mở $B(a, n)$ không chứa trọn $A$, nên tồn tại phần tử $x_n \in A$ sao cho

  $$d(x_n, a) \ge n.$$

  Vì $A$ compact nên dãy $\{x_n\} \subset A$ có một dãy con $\{x_{n_k}\}_{k=1}^\infty$ hội tụ đến một điểm $x \in A$. Khi đó, theo bất đẳng thức tam giác:

  $$n_k \le d(x_{n_k}, a) \le d(x_{n_k}, x) + d(x, a).$$

  Khi $k \to \infty$, ta có $d(x_{n_k}, x) \to 0$ nên vế phải tiến tới $d(x, a) < \infty$, trong khi vế trái $n_k \to +\infty$, mâu thuẫn. Vậy $A$ phải bị chặn.

*b) Điều ngược lại có đúng không? Vì sao?*

Điều ngược lại **không đúng** trong không gian metric tổng quát: một tập hợp vừa đủ (đồng thời đóng) vừa bị chặn chưa chắc đã là tập compact.

**Giải thích:** Theo đặc trưng Hausdorff của tập compact, trong không gian metric đầy đủ, một tập con là compact khi và chỉ khi nó đóng và *hoàn toàn bị chặn*. Trong các không gian vô hạn chiều (hoặc trên các tập vô hạn với metric rời rạc), tính *bị chặn* yếu hơn thực sự so với tính *hoàn toàn bị chặn*, nên một tập đủ và bị chặn vẫn có thể không hoàn toàn bị chặn và không compact.

**Phản ví dụ minh họa:** Xét không gian dãy $\ell^2 = \bigl\{x = (x_1, x_2, \dots) \mid \sum_{k=1}^\infty |x_k|^2 < \infty\bigr\}$ với metric cảm sinh bởi chuẩn $d(x, y) = \|x - y\|_2 = \left(\sum_{k=1}^\infty |x_k - y_k|^2\right)^{1/2}$, và xét hình cầu đơn vị đóng

$$A = \overline{B}(0, 1) = \{x \in \ell^2 \mid \|x\|_2 \le 1\}.$$

- **$A$ là tập đủ:** Vì $\ell^2$ là không gian đầy đủ (không gian Hilbert) và $A$ là tập đóng trong $\ell^2$, mọi dãy Cauchy trong $A$ hội tụ tới một phần tử trong $\ell^2$, và phần tử giới hạn này phải thuộc $A$ do $A$ đóng. Vậy $A$ là tập đủ.
- **$A$ bị chặn:** Với mọi $x \in A$, $d(x, 0) = \|x\|_2 \le 1 < 2$, nên $A \subset B(0, 2)$.
- **$A$ không compact:** Xét dãy $\{e_n\}_{n=1}^\infty \subset A$, với $e_n = (0, \dots, 0, 1, 0, \dots)$ có số $1$ ở vị trí thứ $n$ và $0$ ở mọi vị trí khác ($\|e_n\|_2 = 1$). Với mọi $m \neq n$, ta có:

$$d(e_m, e_n) = \|e_m - e_n\|_2 = \sqrt{1^2 + (-1)^2} = \sqrt{2}.$$

Do đó mọi dãy con $\{e_{n_k}\}$ đều thỏa mãn $d(e_{n_k}, e_{n_l}) = \sqrt{2}$ khi $k \neq l$, tức là không thể là dãy Cauchy và không thể hội tụ. Vậy $A$ không phải là tập compact.

*(Ghi chú: Một phản ví dụ đơn giản hơn là tập $X = \mathbb{N}$ với metric rời rạc $d(m, n) = 1$ nếu $m \neq n$ và $d(n, n) = 0$; toàn bộ $A = \mathbb{N}$ là tập đủ và bị chặn trong $B(1, 2)$, nhưng dãy $\{n\}_{n \ge 1}$ không có dãy con hội tụ nên $A$ không compact.)*

*c) Ví dụ về không gian metric trong đó mọi tập đóng và bị chặn là tập compact:*

Xét không gian Euclid $\mathbb{R}^n$ ($n \ge 1$ cố định) với metric Euclid thông thường:

$$d(x, y) = \left(\sum_{i=1}^n (x_i - y_i)^2\right)^{1/2}, \quad x = (x_1, \dots, x_n),\; y = (y_1, \dots, y_n) \in \mathbb{R}^n.$$

Ta chứng minh mọi tập con $A \subset \mathbb{R}^n$ đóng và bị chặn đều là tập compact:
- Nếu $A = \emptyset$ thì $A$ hiển nhiên compact. Xét $A \neq \emptyset$.
- Vì $A$ bị chặn nên tồn tại $R > 0$ sao cho $|x_i| \le R$ với mọi $x \in A$ và mọi $1 \le i \le n$, tức là $A \subset [-R, R]^n$.
- Với mọi $\varepsilon > 0$, chọn số nguyên dương $k$ sao cho $\frac{2R}{k} < \frac{\varepsilon}{\sqrt{n}}$. Chia mỗi đoạn $[-R, R]$ thành $k$ đoạn con bằng nhau có độ dài $\frac{2R}{k}$, ta phủ khối lập phương $[-R, R]^n$ bởi $k^n$ khối lập phương nhỏ cạnh $\frac{2R}{k}$. Gọi tâm của các khối lập phương nhỏ này là $c^{(1)}, \dots, c^{(k^n)}$. Nếu $x$ thuộc khối nhỏ tâm $c^{(j)}$ thì $|x_i - c_i^{(j)}| \le \frac{R}{k}$ với mọi $i$, suy ra

$$d(x, c^{(j)}) \le \sqrt{n \left(\frac{R}{k}\right)^2} = \frac{R\sqrt{n}}{k} < \frac{\varepsilon}{2} < \varepsilon.$$

Do đó $A \subset \bigcup_{j=1}^{k^n} B(c^{(j)}, \varepsilon)$, chứng tỏ $A$ hoàn toàn bị chặn.
- Mặt khác, $(\mathbb{R}^n, d)$ là không gian metric đầy đủ (do sự hội tụ trong $\mathbb{R}^n$ là hội tụ theo từng tọa độ trong không gian đầy đủ $\mathbb{R}$), và $A$ đóng trong $\mathbb{R}^n$. Theo đặc trưng Hausdorff của tập compact (một tập đóng và hoàn toàn bị chặn trong không gian metric đầy đủ thì compact), suy ra $A$ là tập compact.

---

### Câu 2

#### 1. Đề bài
1. Phát biểu và chứng minh định lý đồ thị đóng.
2. Gọi $C[0, 1] = \{ f : [0, 1] \to \mathbb{C} \mid f \text{ liên tục}\}$. Cho trước hàm $g \in C[0, 1]$. Xét ánh xạ $T : C[0, 1] \to \mathbb{C}$ xác định bởi

$$Tf = \int_0^1 f(t)g(t)\,dt \quad \text{với mọi } f \in C[0, 1].$$

Chứng minh rằng $T$ là ánh xạ tuyến tính liên tục và tìm $\|T\|$.
3. Áp dụng định lý Hahn-Banach hãy chứng minh rằng ánh xạ $T : l^1 \to (l^\infty)'$ xác định bởi $(Tx)(y) = \sum_{n=1}^\infty x_n y_n$ với mọi $x = \{x_n\} \in l^1$ và $y = \{y_n\} \in l^\infty$ là đẳng cự nhưng không là đẳng cấu.

#### 2. Kiến thức sử dụng
- **Không gian tích trực tiếp, toán tử tuyến tính liên tục và chuẩn toán tử** (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1, 2.2, 2.3; Bản đồ kiến thức mục 106, 117–120):
  - Không gian tích $X \times Y$ của hai không gian định chuẩn $X, Y$ được trang bị chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$. Nếu $X, Y$ là không gian Banach thì $X \times Y$ là không gian Banach.
  - Toán tử tuyến tính $T : X \to Y$ liên tục khi và chỉ khi bị chặn ($\|Tx\|_Y \le K\|x\|_X$, $\forall x \in X$), và $\|T\| = \sup_{x \neq 0} \frac{\|Tx\|_Y}{\|x\|_X} = \sup_{\|x\| \le 1} \|Tx\|_Y$.
- **Định lý đồ thị đóng & Định lý phạm trù Baire:** Nếu $X, Y$ là các không gian Banach (trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$) và $T : X \to Y$ là toán tử tuyến tính xác định trên toàn $X$, thì $T$ liên tục khi và chỉ khi đồ thị $\Gamma(T) = \{(x, Tx) \mid x \in X\}$ đóng trong $X \times Y$. Định lý Baire phát biểu rằng một không gian metric đầy đủ khác rỗng không thể là hợp đếm được của các tập đóng có phần trong rỗng.
- **Chuỗi trong không gian Banach** (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 3.1; Bản đồ kiến thức mục 141): Trong không gian Banach $Y$, mọi chuỗi hội tụ tuyệt đối ($\sum \|y_k\|_Y < \infty$) đều hội tụ và $\left\|\sum_{k=1}^\infty y_k\right\|_Y \le \sum_{k=1}^\infty \|y_k\|_Y$.
- **Không gian $C[0, 1]$ trên $\mathbb{C}$:** Chuẩn đều $\|f\| = \max_{t \in [0, 1]} |f(t)|$; với hàm liên tục $h : [0, 1] \to \mathbb{C}$, ta có $\left|\int_0^1 h(t)\,dt\right| \le \int_0^1 |h(t)|\,dt$.
- **Không gian $l^1, l^\infty$, đẳng cự, đẳng cấu & Định lý Hahn–Banach** (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.2, 2.4, 2.6; Bản đồ kiến thức mục 111, 127, 138):
  - $l^1 = \{x = \{x_n\}_{n=1}^\infty \subset \mathbb{K} \mid \|x\|_1 = \sum_{n=1}^\infty |x_n| < \infty\}$, $l^\infty = \{y = \{y_n\}_{n=1}^\infty \subset \mathbb{K} \mid \|y\|_\infty = \sup_{n \ge 1} |y_n| < \infty\}$.
  - $(l^\infty)' = \mathcal{L}(l^\infty, \mathbb{K})$ là không gian đối ngẫu gồm các phiếm hàm tuyến tính liên tục trên $l^\infty$.
  - $T : X \to Y$ là *đẳng cự tuyến tính* nếu $T$ tuyến tính và $\|Tx\|_Y = \|x\|_X$ với mọi $x \in X$; là *đẳng cấu* nếu $T$ là song ánh tuyến tính liên tục và $T^{-1} : Y \to X$ cũng liên tục.
  - **Định lý Hahn–Banach (dạng mở rộng phiếm hàm tuyến tính liên tục):** Cho không gian định chuẩn $Z$ (thực hoặc phức), $M \subset Z$ là không gian con tuyến tính và $f_0 \in M'$. Khi đó tồn tại $f \in Z'$ sao cho $f|_M = f_0$ và $\|f\|_{Z'} = \|f_0\|_{M'}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1:** Để lời giải chặt chẽ, tự khép kín và không mắc lỗi sử dụng kết quả chưa chứng minh (như Định lý ánh xạ mở), ta trình bày chứng minh trực tiếp cho chiều đảo của Định lý đồ thị đóng bằng **Định lý Baire** kết hợp với giả thiết $\Gamma(T)$ đóng và tính đầy đủ của $X, Y$. Chú ý kiểm tra đủ giả thiết ở cả hai không gian $X$ (dùng Định lý Baire) và $Y$ (dùng tính hội tụ tuyệt đối kéo theo hội tụ để chứng minh điểm giới hạn nằm trên đồ thị $\Gamma(T)$).
- **Ý 2:**
  - Chặn trên $|Tf| \le \|f\| \int_0^1 |g(t)|\,dt$ suy ra $T$ bị chặn và $\|T\| \le \int_0^1 |g(t)|\,dt$.
  - Chú ý lỗi hay gặp khi tìm cận dưới $\|T\|$: vì $g$ lấy giá trị trong $\mathbb{C}$ và có thể triệt tiêu tại một số điểm trên $[0, 1]$, ta **không** được chọn thẳng $f(t) = \frac{\overline{g(t)}}{|g(t)|}$ (hàm này không xác định tại các không điểm của $g$ và không liên tục). Thay vào đó, xét trường hợp $g \equiv 0$ riêng, còn khi $g \not\equiv 0$ ta xấp xỉ bởi dãy hàm liên tục $f_n(t) = \frac{\overline{g(t)}}{|g(t)| + \frac{1}{n}} \in C[0, 1]$, thỏa $\|f_n\| \le 1$ và đánh giá trực tiếp $\int_0^1 |g(t)|\,dt - Tf_n \le \frac{1}{n}$.
- **Ý 3:**
  - Chứng minh $Tx \in (l^\infty)'$, $T$ tuyến tính và $\|Tx\|_{(l^\infty)'} \le \|x\|_1$.
  - Chọn dãy $y^{(0)} \in l^\infty$ với $y_n^{(0)} = \frac{\overline{x_n}}{|x_n|}$ nếu $x_n \neq 0$ và $0$ nếu $x_n = 0$ (cách viết này đúng cho cả trường $\mathbb{R}$ lẫn $\mathbb{C}$) để chứng minh $\|Tx\|_{(l^\infty)'} \ge \|x\|_1$, từ đó $T$ đẳng cự.
  - Xét không gian con $c \subset l^\infty$ gồm các dãy hội tụ và phiếm hàm $f_0(y) = \lim_{n \to \infty} y_n$. Dùng Định lý Hahn–Banach mở rộng $f_0$ thành $f \in (l^\infty)'$. Chứng minh bằng phản chứng $f \notin \operatorname{Im} T$ bằng cách thử $f$ trên các vector cơ sở $e^{(k)}$ (ép $x_k = 0$ với mọi $k$) và trên dãy hằng $\mathbf{1} = (1, 1, \dots)$ (cho giá trị $1 \neq 0$).

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu và chứng minh định lý đồ thị đóng:**

**Phát biểu định lý:** Cho $X, Y$ là hai không gian Banach trên cùng trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ và $T : X \to Y$ là một ánh xạ tuyến tính xác định trên toàn $X$. Gọi

$$\Gamma(T) = \{(x, Tx) \mid x \in X\} \subset X \times Y$$

là đồ thị của $T$, trong đó không gian tích $X \times Y$ được trang bị chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$. Khi đó, $T$ là toán tử liên tục khi và chỉ khi $\Gamma(T)$ là một tập đóng trong $X \times Y$.

*(Nhắc lại: $\Gamma(T)$ đóng trong $X \times Y$ tương đương với điều kiện: với mọi dãy $\{x_n\} \subset X$ mà $x_n \to x$ trong $X$ và $Tx_n \to y$ trong $Y$, ta đều có $y = Tx$.)*

**Chứng minh:**

- **Chiều thuận $(\Rightarrow)$:** Giả sử $T$ liên tục trên $X$. Lấy một dãy bất kỳ $\{(x_n, Tx_n)\}_{n=1}^\infty \subset \Gamma(T)$ hội tụ tới $(x, y) \in X \times Y$. Khi đó

$$\|x_n - x\|_X + \|Tx_n - y\|_Y = \|(x_n, Tx_n) - (x, y)\|_{X \times Y} \xrightarrow{n \to \infty} 0,$$

suy ra $x_n \to x$ trong $X$ và $Tx_n \to y$ trong $Y$. Do $T$ liên tục tại $x$, ta cũng có $Tx_n \to Tx$ trong $Y$. Theo tính duy nhất của giới hạn trong không gian định chuẩn $Y$, ta được $y = Tx$, tức là $(x, y) = (x, Tx) \in \Gamma(T)$. Vậy $\Gamma(T)$ đóng trong $X \times Y$.

- **Chiều đảo $(\Leftarrow)$:** Giả sử $\Gamma(T)$ là tập đóng trong $X \times Y$. Ký hiệu $B_X(x_0, r) = \{x \in X \mid \|x - x_0\|_X < r\}$ và $B_Y(0, r) = \{y \in Y \mid \|y\|_Y < r\}$.

  *Bước 1: Áp dụng Định lý Baire trên không gian Banach $X$.*  
  Đặt $V = T^{-1}\bigl(B_Y(0, \frac{1}{2})\bigr) = \bigl\{x \in X \mid \|Tx\|_Y < \frac{1}{2}\bigr\}$. Với mỗi $x \in X$, tồn tại $n \in \mathbb{N}^*$ sao cho $\|Tx\|_Y < \frac{n}{2}$, hay $\left\|T\left(\frac{x}{n}\right)\right\|_Y < \frac{1}{2}$, tức là $x \in nV$. Do đó:

  $$X = \bigcup_{n=1}^\infty nV = \bigcup_{n=1}^\infty n\overline{V},$$

  vì $n\overline{V} = \overline{nV}$ là tập đóng trong $X$ (do phép vị tự $x \mapsto nx$ là phép đồng phôi trên $X$). Vì $X$ là không gian Banach (đầy đủ và khác rỗng), theo Định lý Baire, không tồn tại biểu diễn $X$ thành hợp đếm được các tập đóng có phần trong rỗng. Vậy tồn tại $n_0 \in \mathbb{N}^*$ sao cho $\operatorname{int}(n_0\overline{V}) \neq \emptyset$. Một lần nữa, do phép vị tự $x \mapsto \frac{1}{n_0}x$ là đồng phôi nên $\operatorname{int}(\overline{V}) \neq \emptyset$, nghĩa là tồn tại $x_0 \in X$ và $r > 0$ sao cho

  $$B_X(x_0, r) \subset \overline{V}.$$

  *Bước 2: Đưa hình cầu về tâm $0$.*  
  Ta chứng minh $B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$. Lấy bất kỳ $z \in B_X(0, r)$. Khi đó $x_0 + z \in B_X(x_0, r) \subset \overline{V}$ và $x_0 \in B_X(x_0, r) \subset \overline{V}$. Theo đặc trưng điểm dính, tồn tại hai dãy $\{a_k\}, \{b_k\} \subset V$ sao cho $a_k \to x_0 + z$ và $b_k \to x_0$ trong $X$. Đặt $z_k = a_k - b_k$; ta có $z_k \to (x_0 + z) - x_0 = z$ trong $X$, đồng thời theo tính tuyến tính của $T$:

  $$\|Tz_k\|_Y = \|Ta_k - Tb_k\|_Y \le \|Ta_k\|_Y + \|Tb_k\|_Y < \frac{1}{2} + \frac{1}{2} = 1.$$

  Do đó $z_k \in T^{-1}(B_Y(0, 1))$ với mọi $k \ge 1$, suy ra $z \in \overline{T^{-1}(B_Y(0, 1))}$.  
  Hơn nữa, với mọi $\varepsilon > 0$ và mọi $u \in B_X(0, \varepsilon r)$, ta có $\frac{u}{\varepsilon} \in B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$, nên tồn tại dãy $w_k \in T^{-1}(B_Y(0, 1))$ hội tụ tới $\frac{u}{\varepsilon}$. Khi đó $\varepsilon w_k \to u$ và $\|T(\varepsilon w_k)\|_Y = \varepsilon \|Tw_k\|_Y < \varepsilon$. Suy ra với mọi $\varepsilon > 0$:

  $$B_X(0, \varepsilon r) \subset \overline{T^{-1}\bigl(B_Y(0, \varepsilon)\bigr)}.$$

  *Bước 3: Sử dụng tính đầy đủ của $Y$ và tính đóng của $\Gamma(T)$ để bỏ dấu bao đóng.*  
  Lấy $x \in B_X(0, r)$ bất kỳ. Ta xây dựng quy nạp dãy $\{x_k\}_{k=1}^\infty \subset X$ sao cho với mọi $k \ge 1$:

  $$\left\|x - \sum_{j=1}^k x_j\right\|_X < \frac{r}{2^k} \quad \text{và} \quad \|Tx_k\|_Y < \frac{1}{2^{k-1}}.$$

  - Với $k = 1$: Vì $x \in B_X(0, r) \subset \overline{T^{-1}(B_Y(0, 1))}$, tồn tại $x_1 \in T^{-1}(B_Y(0, 1))$ (tức $\|Tx_1\|_Y < 1$) sao cho $\|x - x_1\|_X < \frac{r}{2}$.
  - Giả sử đã chọn được $x_1, \dots, x_k$ thỏa điều kiện trên. Khi đó $x - \sum_{j=1}^k x_j \in B_X\bigl(0, \frac{r}{2^k}\bigr) \subset \overline{T^{-1}\bigl(B_Y(0, \frac{1}{2^k})\bigr)}$, nên tồn tại $x_{k+1} \in T^{-1}\bigl(B_Y(0, \frac{1}{2^k})\bigr)$ (tức $\|Tx_{k+1}\|_Y < \frac{1}{2^k}$) sao cho

  $$\left\|x - \sum_{j=1}^{k+1} x_j\right\|_X = \left\|\left(x - \sum_{j=1}^k x_j\right) - x_{k+1}\right\|_X < \frac{r}{2^{k+1}}.$$

  Đặt $s_k = \sum_{j=1}^k x_j$. Vì $\|x - s_k\|_X < \frac{r}{2^k} \to 0$ nên $s_k \to x$ trong $X$.  
  Mặt khác, xét chuỗi $\sum_{j=1}^\infty Tx_j$ trong không gian Banach $Y$. Vì

  $$\sum_{j=1}^\infty \|Tx_j\|_Y < \sum_{j=1}^\infty \frac{1}{2^{j-1}} = 2 < \infty,$$

  nên chuỗi $\sum_{j=1}^\infty Tx_j$ hội tụ tuyệt đối trong không gian Banach $Y$, suy ra nó hội tụ đến một phần tử $y \in Y$ thỏa mãn $\|y\|_Y \le \sum_{j=1}^\infty \|Tx_j\|_Y < 2$.  
  Do $T$ tuyến tính nên $Ts_k = \sum_{j=1}^k Tx_j \to y$ trong $Y$. Như vậy dãy $\{(s_k, Ts_k)\} \subset \Gamma(T)$ hội tụ tới $(x, y)$ trong $X \times Y$. Vì $\Gamma(T)$ đóng nên $(x, y) \in \Gamma(T)$, tức là $y = Tx$. Suy ra

  $$\|Tx\|_Y = \|y\|_Y < 2, \quad \forall x \in B_X(0, r).$$

  *Bước 4: Kết luận $T$ bị chặn và liên tục.*  
  Với mọi $x \in X \setminus \{0\}$, đặt $u = \frac{r}{2\|x\|_X} x$. Ta có $\|u\|_X = \frac{r}{2} < r$, nên $u \in B_X(0, r)$, dẫn đến $\|Tu\|_Y < 2$. Do $T$ tuyến tính:

  $$\frac{r}{2\|x\|_X}\|Tx\|_Y < 2 \implies \|Tx\|_Y \le \frac{4}{r}\|x\|_X.$$

  Với $x = 0$, ta có $\|T(0)\|_Y = 0 \le \frac{4}{r}\|0\|_X$. Vậy $T$ là toán tử tuyến tính bị chặn trên $X$, do đó $T$ liên tục trên $X$.

---

**2. Chứng minh $T : C[0, 1] \to \mathbb{C}$ là ánh xạ tuyến tính liên tục và tìm $\|T\|$:**

Không gian $C[0, 1]$ trên trường $\mathbb{C}$ được trang bị chuẩn đều $\|f\| = \max_{t \in [0, 1]} |f(t)|$.

- **Tính xác định tốt và tính tuyến tính:**  
  Với mọi $f \in C[0, 1]$, tích $f(t)g(t)$ là hàm liên tục trên $[0, 1]$ nên khả tích và $Tf = \int_0^1 f(t)g(t)\,dt \in \mathbb{C}$ xác định tốt.  
  Với mọi $f_1, f_2 \in C[0, 1]$ và $\alpha, \beta \in \mathbb{C}$, ta có:

  $$T(\alpha f_1 + \beta f_2) = \int_0^1 \bigl(\alpha f_1(t) + \beta f_2(t)\bigr) g(t)\,dt = \alpha \int_0^1 f_1(t)g(t)\,dt + \beta \int_0^1 f_2(t)g(t)\,dt = \alpha Tf_1 + \beta Tf_2.$$

  Vậy $T$ là ánh xạ tuyến tính trên $C[0, 1]$.

- **Tính liên tục và ước lượng cận trên của $\|T\|$:**  
  Với mọi $f \in C[0, 1]$, áp dụng tính chất tích phân hàm giá trị phức ta có:

  $$|Tf| = \left|\int_0^1 f(t)g(t)\,dt\right| \le \int_0^1 |f(t)|\,|g(t)|\,dt \le \left(\max_{t \in [0, 1]} |f(t)|\right) \int_0^1 |g(t)|\,dt = \|f\| \int_0^1 |g(t)|\,dt.$$

  Vì $|g|$ liên tục trên $[0, 1]$ nên $C = \int_0^1 |g(t)|\,dt < \infty$. Do đó $T$ là ánh xạ tuyến tính bị chặn (nên liên tục) và

  $$\|T\| \le \int_0^1 |g(t)|\,dt.$$

- **Tìm chính xác $\|T\|$:**
  - *Trường hợp 1:* Nếu $g(t) = 0$ với mọi $t \in [0, 1]$, khi đó $Tf = 0$ với mọi $f \in C[0, 1]$, suy ra $\|T\| = 0 = \int_0^1 |g(t)|\,dt$.
  - *Trường hợp 2:* Nếu $g \not\equiv 0$ trên $[0, 1]$, xét dãy hàm $\{f_n\}_{n=1}^\infty$ xác định bởi:

  $$f_n(t) = \frac{\overline{g(t)}}{|g(t)| + \frac{1}{n}}, \quad t \in [0, 1],\; n \ge 1.$$

  Vì $g \in C[0, 1]$ nên $\overline{g}$ và $|g|$ liên tục trên $[0, 1]$, và mẫu số $|g(t)| + \frac{1}{n} \ge \frac{1}{n} > 0$ với mọi $t \in [0, 1]$, do đó $f_n \in C[0, 1]$. Hơn nữa, vì $g \not\equiv 0$ nên $f_n \not\equiv 0$ và với mọi $t \in [0, 1]$:

  $$|f_n(t)| = \frac{|g(t)|}{|g(t)| + \frac{1}{n}} \le 1 \implies 0 < \|f_n\| \le 1.$$

  Ta tính $Tf_n$:

  $$Tf_n = \int_0^1 \frac{\overline{g(t)} g(t)}{|g(t)| + \frac{1}{n}}\,dt = \int_0^1 \frac{|g(t)|^2}{|g(t)| + \frac{1}{n}}\,dt \ge 0.$$

  Xét hiệu:

  $$0 \le \int_0^1 |g(t)|\,dt - Tf_n = \int_0^1 \left(|g(t)| - \frac{|g(t)|^2}{|g(t)| + \frac{1}{n}}\right) dt = \int_0^1 \frac{\frac{1}{n}|g(t)|}{|g(t)| + \frac{1}{n}}\,dt \le \int_0^1 \frac{1}{n}\,dt = \frac{1}{n}.$$

  Suy ra với mọi $n \ge 1$:

  $$\|T\| = \sup_{f \neq 0} \frac{|Tf|}{\|f\|} \ge \frac{|Tf_n|}{\|f_n\|} \ge |Tf_n| = Tf_n \ge \int_0^1 |g(t)|\,dt - \frac{1}{n}.$$

  Cho $n \to \infty$, ta thu được $\|T\| \ge \int_0^1 |g(t)|\,dt$.

  Kết hợp hai bất đẳng thức, ta kết luận $T$ là ánh xạ tuyến tính liên tục với

  $$\|T\| = \int_0^1 |g(t)|\,dt.$$

---

**3. Chứng minh $T : l^1 \to (l^\infty)'$ là đẳng cự nhưng không là đẳng cấu:**

Xét không gian $l^1, l^\infty$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (lập luận dưới đây đúng cho cả trường $\mathbb{R}$ và trường $\mathbb{C}$).

- **Bước 1: Chứng minh $T$ xác định tốt và là ánh xạ tuyến tính.**  
  Với mọi $x = \{x_n\}_{n=1}^\infty \in l^1$ và $y = \{y_n\}_{n=1}^\infty \in l^\infty$, ta có $|y_n| \le \|y\|_\infty$ với mọi $n \ge 1$, nên:

  $$\sum_{n=1}^\infty |x_n y_n| \le \|y\|_\infty \sum_{n=1}^\infty |x_n| = \|x\|_1 \|y\|_\infty < \infty.$$

  Do đó chuỗi $\sum_{n=1}^\infty x_n y_n$ hội tụ tuyệt đối trong $\mathbb{K}$, tức là $(Tx)(y)$ xác định với mọi $y \in l^\infty$.  
  Cố định $x \in l^1$, với mọi $y, z \in l^\infty$ và $\alpha, \beta \in \mathbb{K}$:

  $$(Tx)(\alpha y + \beta z) = \sum_{n=1}^\infty x_n (\alpha y_n + \beta z_n) = \alpha \sum_{n=1}^\infty x_n y_n + \beta \sum_{n=1}^\infty x_n z_n = \alpha (Tx)(y) + \beta (Tx)(z),$$

  và

  $$|(Tx)(y)| = \left|\sum_{n=1}^\infty x_n y_n\right| \le \sum_{n=1}^\infty |x_n y_n| \le \|x\|_1 \|y\|_\infty.$$

  Suy ra $Tx \in (l^\infty)'$ và $\|Tx\|_{(l^\infty)'} \le \|x\|_1$.  
  Hơn nữa, với mọi $x, x' \in l^1$, $\alpha, \beta \in \mathbb{K}$ và mọi $y \in l^\infty$:

  $$\bigl(T(\alpha x + \beta x')\bigr)(y) = \sum_{n=1}^\infty (\alpha x_n + \beta x'_n) y_n = \alpha (Tx)(y) + \beta (Tx')(y) = \bigl(\alpha Tx + \beta Tx'\bigr)(y),$$

  nên $T(\alpha x + \beta x') = \alpha Tx + \beta Tx'$, tức $T$ là ánh xạ tuyến tính từ $l^1$ vào $(l^\infty)'$.

- **Bước 2: Chứng minh $T$ là đẳng cự.**  
  Ta đã có $\|Tx\|_{(l^\infty)'} \le \|x\|_1$ với mọi $x \in l^1$. Ta chứng minh chiều ngược lại $\|Tx\|_{(l^\infty)'} \ge \|x\|_1$:
  - Nếu $x = 0$ thì $Tx = 0$, nên $\|Tx\|_{(l^\infty)'} = 0 = \|x\|_1$.
  - Nếu $x = \{x_n\} \neq 0$, xét dãy $y^{(0)} = \{y_n^{(0)}\}_{n=1}^\infty$ định nghĩa bởi:

  $$y_n^{(0)} = \begin{cases} \dfrac{\overline{x_n}}{|x_n|} & \text{nếu } x_n \neq 0, \\[4pt] 0 & \text{nếu } x_n = 0. \end{cases}$$

  Khi đó $|y_n^{(0)}| \in \{0, 1\}$ với mọi $n \ge 1$, và do $x \neq 0$ nên có ít nhất một chỉ số $n$ thỏa $x_n \neq 0$, suy ra $\|y^{(0)}\|_\infty = \sup_{n \ge 1} |y_n^{(0)}| = 1$. Do đó $y^{(0)} \in l^\infty$, $y^{(0)} \neq 0$. Hơn nữa $x_n y_n^{(0)} = |x_n|$ với mọi $n \ge 1$, nên:

  $$\|Tx\|_{(l^\infty)'} = \sup_{y \in l^\infty,\, y \neq 0} \frac{|(Tx)(y)|}{\|y\|_\infty} \ge \frac{|(Tx)(y^{(0)})|}{\|y^{(0)}\|_\infty} = \left|\sum_{n=1}^\infty x_n y_n^{(0)}\right| = \sum_{n=1}^\infty |x_n| = \|x\|_1.$$

  Vậy $\|Tx\|_{(l^\infty)'} = \|x\|_1$ với mọi $x \in l^1$, chứng tỏ $T$ là ánh xạ tuyến tính đẳng cự.

- **Bước 3: Áp dụng định lý Hahn–Banach chứng minh $T$ không là đẳng cấu.**  
  Xét tập hợp các dãy hội tụ

  $$c = \left\{y = \{y_n\}_{n=1}^\infty \subset \mathbb{K} \;\middle|\; \exists \lim_{n \to \infty} y_n \in \mathbb{K}\right\}.$$

  Vì mọi dãy hội tụ đều bị chặn nên $c \subset l^\infty$; hơn nữa tổ hợp tuyến tính của hai dãy hội tụ cũng hội tụ, nên $c$ là một không gian con tuyến tính của $l^\infty$ (trang bị chuẩn cảm sinh $\|\cdot\|_\infty$).  
  Trên $c$, xét phiếm hàm $f_0 : c \to \mathbb{K}$ xác định bởi

  $$f_0(y) = \lim_{n \to \infty} y_n, \quad \forall y = \{y_n\} \in c.$$

  - $f_0$ tuyến tính trên $c$: với mọi $y, z \in c$ và $\alpha, \beta \in \mathbb{K}$, $f_0(\alpha y + \beta z) = \lim_{n \to \infty} (\alpha y_n + \beta z_n) = \alpha f_0(y) + \beta f_0(z)$.
  - $f_0$ bị chặn trên $c$: với mọi $y \in c$, do $|y_n| \le \|y\|_\infty$ với mọi $n \ge 1$, qua giới hạn khi $n \to \infty$ ta được $|f_0(y)| = \left|\lim_{n \to \infty} y_n\right| \le \|y\|_\infty$. Với dãy hằng $\mathbf{1} = (1, 1, 1, \dots) \in c$ có $\|\mathbf{1}\|_\infty = 1$ và $f_0(\mathbf{1}) = 1$, suy ra $\|f_0\|_{c'} = 1$.

  Theo **Định lý Hahn–Banach** (dạng mở rộng bảo toàn chuẩn cho phiếm hàm tuyến tính liên tục), tồn tại một phiếm hàm tuyến tính liên tục $f \in (l^\infty)'$ sao cho $f|_c = f_0$ và $\|f\|_{(l^\infty)'} = \|f_0\|_{c'} = 1$.

  Ta chứng minh $f \notin \operatorname{Im} T$. Giả sử phản chứng rằng tồn tại $x = \{x_n\}_{n=1}^\infty \in l^1$ sao cho $Tx = f$, nghĩa là

  $$f(y) = \sum_{n=1}^\infty x_n y_n, \quad \forall y = \{y_n\} \in l^\infty.$$

  - Với mỗi $k \ge 1$, xét dãy $e^{(k)} = (0, \dots, 0, 1, 0, \dots)$ (số $1$ ở vị trí thứ $k$, số $0$ ở mọi vị trí khác). Rõ ràng $e^{(k)} \in c$ với $\lim_{n \to \infty} e_n^{(k)} = 0$, nên

  $$x_k = \sum_{n=1}^\infty x_n e_n^{(k)} = (Tx)(e^{(k)}) = f(e^{(k)}) = f_0(e^{(k)}) = 0.$$

  Vì điều này đúng với mọi $k \ge 1$, ta suy ra $x = 0 \in l^1$, dẫn tới $f = Tx = 0$.
  - Tuy nhiên, với dãy hằng $\mathbf{1} = (1, 1, 1, \dots) \in c$, ta lại có $f(\mathbf{1}) = f_0(\mathbf{1}) = \lim_{n \to \infty} 1 = 1 \neq 0$, mâu thuẫn với $f = 0$.

  Do đó $f \notin \operatorname{Im} T$, tức là $T$ không phải toàn ánh từ $l^1$ lên $(l^\infty)'$. Vì $T$ không là song ánh nên $T$ không là đẳng cấu.

---

### Câu 3

#### 1. Đề bài
Cho không gian Hilbert $H$ với tích vô hướng $\langle \cdot, \cdot \rangle$. Cho $\{u_n\}_{n=1}^\infty$ và $\{f_n\}_{n=1}^\infty$ là các hệ trực chuẩn trong $H$.

1. Xét xem chuỗi nào sau đây hội tụ:  
   a) $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt{n}}\right) u_n$  
   b) $\displaystyle \sum_{n=1}^\infty \left(e^{\frac{1}{n}} - 1\right) u_n$
2. Cho dãy các số phức $\{\alpha_n\}_{n=1}^\infty \subset \mathbb{C}$. Xét toán tử tuyến tính $T : H \to H$ xác định như sau

$$Tx = \sum_{n=1}^\infty \alpha_n \langle x, u_n \rangle f_n \quad \text{với mọi } x \in H.$$

Chứng minh rằng:  
(a) $T$ là toán tử bị chặn khi và chỉ khi dãy $\{\alpha_n\}_{n=1}^\infty$ là bị chặn trong $\mathbb{C}$.  
(b) $T$ là toán tử compact khi và chỉ khi $\lim_{n\to\infty} \alpha_n = 0$.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert phức & tích vô hướng:** Do phần 2 xét $\{\alpha_n\} \subset \mathbb{C}$ và $T$ tuyến tính theo $x$, không gian Hilbert $H$ xét trên trường $\mathbb{C}$ với tích vô hướng $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai ($\langle \lambda x + \mu y, z \rangle = \lambda\langle x, z \rangle + \mu\langle y, z \rangle$, $\langle x, \lambda z \rangle = \overline{\lambda}\langle x, z \rangle$), chuẩn cảm sinh $\|x\| = \sqrt{\langle x, x \rangle}$. *(Mọi kết quả ở phần 1 với hệ số thực đều đúng nguyên vẹn cho cả không gian Hilbert thực lẫn phức.)*
- **Điều kiện hội tụ của chuỗi trực chuẩn** (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3; `Baitap.pdf` Chương 4 bài 8): Nếu $\{e_n\}_{n=1}^\infty$ là hệ trực chuẩn trong không gian Hilbert $H$, thì chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2$ hội tụ, và khi đó $\left\|\sum_{n=1}^\infty c_n e_n\right\|^2 = \sum_{n=1}^\infty |c_n|^2$.
- **Bất đẳng thức Bessel** (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3; Bản đồ kiến thức mục 159): Với hệ trực chuẩn $\{u_n\}_{n=1}^\infty$ và mọi $x \in H$, ta có $\sum_{n=1}^\infty |\langle x, u_n \rangle|^2 \le \|x\|^2$.
- **Toán tử compact trên không gian Hilbert** (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 3.2–3.3; Bản đồ kiến thức mục 174, 178, 185):
  - $T \in \mathcal{L}(H, H)$ là toán tử compact khi và chỉ khi với mọi dãy bị chặn $\{x_k\} \subset H$, dãy $\{Tx_k\}$ có một dãy con hội tụ trong $H$.
  - Mọi toán tử tuyến tính bị chặn có ảnh hữu hạn chiều đều là toán tử compact.
  - Giới hạn trong $\mathcal{L}(H, H)$ (theo chuẩn toán tử) của một dãy các toán tử compact là một toán tử compact.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1:** Tuyệt đối **không** nhầm sang các tiêu chuẩn chuỗi số như Leibniz hay điều kiện cần $c_n \to 0$. Trước tiên chứng minh nhanh bổ đề $\sum c_n u_n$ hội tụ trong $H \iff \sum |c_n|^2 < \infty$ bằng tiêu chuẩn Cauchy của tổng riêng, sau đó áp dụng tiêu chuẩn so sánh dạng giới hạn cho $\sum \sin^2(1/\sqrt{n})$ (so với $\sum 1/n$, phân kỳ) và $\sum (e^{1/n} - 1)^2$ (so với $\sum 1/n^2$, hội tụ).
- **Ý 2(a):**
  - Chiều $(\Leftarrow)$: Khi $|\alpha_n| \le M$, dùng bất đẳng thức Bessel chứng minh $\sum |\alpha_n \langle x, u_n \rangle|^2 \le M^2 \|x\|^2 < \infty$, nên chuỗi định nghĩa $Tx$ hội tụ với mọi $x \in H$ và $\|Tx\| \le M\|x\|$.
  - Chiều $(\Rightarrow)$: Thay $x = u_k$ ($\|u_k\| = 1$) vào $T$ thu được $Tu_k = \alpha_k f_k$, từ $\|Tu_k\| \le \|T\|\,\|u_k\|$ suy ra $|\alpha_k| \le \|T\|$ với mọi $k \ge 1$.
- **Ý 2(b):**
  - Chiều $(\Rightarrow)$: Nếu $\alpha_n \not\to 0$, trích dãy con $|\alpha_{n_k}| \ge \varepsilon_0 > 0$. Vì $\{u_{n_k}\}$ bị chặn ($\|u_{n_k}\| = 1$) mà với mọi $i \neq j$, $\|Tu_{n_i} - Tu_{n_j}\|^2 = |\alpha_{n_i}|^2 + |\alpha_{n_j}|^2 \ge 2\varepsilon_0^2$, nên $\{Tu_{n_k}\}$ không có dãy con Cauchy, mâu thuẫn với tính compact của $T$.
  - Chiều $(\Leftarrow)$: Định nghĩa các toán tử hữu hạn chiều $T_N x = \sum_{n=1}^N \alpha_n \langle x, u_n \rangle f_n$ (kiểm tra rõ $T_N$ tuyến tính, bị chặn và $\dim \operatorname{Im} T_N \le N < \infty$ nên $T_N$ compact). Đánh giá chuẩn toán tử $\|T - T_N\| \le \sup_{n \ge N+1} |\alpha_n|$ qua bất đẳng thức Bessel, suy ra $T_N \to T$ trong $\mathcal{L}(H, H)$ khi $\alpha_n \to 0$, từ đó $T$ compact.

#### 4. Lời giải chuẩn tự luận

Trước hết ta nhắc lại và chứng minh ngắn gọn tiêu chuẩn hội tụ chuỗi trực chuẩn trong không gian Hilbert $H$:

> **Bổ đề:** Cho $\{e_n\}_{n=1}^\infty$ là một hệ trực chuẩn trong không gian Hilbert $H$ và dãy vô hướng $\{c_n\}_{n=1}^\infty \subset \mathbb{C}$. Khi đó, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2$ hội tụ; hơn nữa khi hội tụ thì $\left\|\sum_{n=1}^\infty c_n e_n\right\|^2 = \sum_{n=1}^\infty |c_n|^2$.
>
> *Chứng minh:* Đặt $S_N = \sum_{n=1}^N c_n e_n$. Với mọi $M > N \ge 1$, do $\{e_n\}$ là hệ trực chuẩn ($\langle e_j, e_k \rangle = \delta_{jk}$), ta có:
>
> $$\|S_M - S_N\|^2 = \left\langle \sum_{j=N+1}^M c_j e_j, \sum_{k=N+1}^M c_k e_k \right\rangle = \sum_{n=N+1}^M |c_n|^2.$$
>
> Vì $H$ đầy đủ nên chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H \iff \{S_N\}$ là dãy Cauchy trong $H \iff \lim_{M, N \to \infty} \|S_M - S_N\|^2 = 0 \iff \lim_{M, N \to \infty} \sum_{n=N+1}^M |c_n|^2 = 0 \iff$ chuỗi số thực không âm $\sum_{n=1}^\infty |c_n|^2$ hội tụ. Khi hội tụ, do chuẩn liên tục nên $\left\|\sum_{n=1}^\infty c_n e_n\right\|^2 = \lim_{N \to \infty} \|S_N\|^2 = \lim_{N \to \infty} \sum_{n=1}^N |c_n|^2 = \sum_{n=1}^\infty |c_n|^2$.

---

**1. Xét sự hội tụ của các chuỗi trong $H$:**

**a) Chuỗi $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt{n}}\right) u_n$:**

Ở đây $c_n = \sin\left(\frac{1}{\sqrt{n}}\right) \in \mathbb{R}$. Theo bổ đề trên, chuỗi đã cho hội tụ trong $H$ khi và chỉ khi chuỗi số

$$\sum_{n=1}^\infty |c_n|^2 = \sum_{n=1}^\infty \sin^2\left(\frac{1}{\sqrt{n}}\right)$$

hội tụ. Với mọi $n \ge 1$, ta có $0 < \frac{1}{\sqrt{n}} \le 1 < \pi$, suy ra $\sin^2\left(\frac{1}{\sqrt{n}}\right) > 0$. Vì $\lim_{n \to \infty} \frac{1}{\sqrt{n}} = 0$, ta tính giới hạn so sánh với chuỗi dương $\sum_{n=1}^\infty \frac{1}{n}$:

$$\lim_{n \to \infty} \frac{\sin^2\left(\frac{1}{\sqrt{n}}\right)}{\frac{1}{n}} = \lim_{n \to \infty} \left(\frac{\sin\left(\frac{1}{\sqrt{n}}\right)}{\frac{1}{\sqrt{n}}}\right)^2 = 1^2 = 1 \in (0, +\infty).$$

Vì chuỗi điều hòa $\sum_{n=1}^\infty \frac{1}{n}$ phân kỳ, theo tiêu chuẩn so sánh dạng giới hạn, chuỗi $\sum_{n=1}^\infty \sin^2\left(\frac{1}{\sqrt{n}}\right)$ phân kỳ.  
Do đó, chuỗi $\displaystyle \sum_{n=1}^\infty \sin\left(\frac{1}{\sqrt{n}}\right) u_n$ **phân kỳ** trong $H$.

**b) Chuỗi $\displaystyle \sum_{n=1}^\infty \left(e^{\frac{1}{n}} - 1\right) u_n$:**

Ở đây $c_n = e^{\frac{1}{n}} - 1 > 0$ với mọi $n \ge 1$. Ta xét chuỗi số $\sum_{n=1}^\infty |c_n|^2 = \sum_{n=1}^\infty \left(e^{\frac{1}{n}} - 1\right)^2$. Vì $\lim_{n \to \infty} \frac{1}{n} = 0$, ta tính giới hạn so sánh với chuỗi dương $\sum_{n=1}^\infty \frac{1}{n^2}$:

$$\lim_{n \to \infty} \frac{\left(e^{\frac{1}{n}} - 1\right)^2}{\frac{1}{n^2}} = \lim_{n \to \infty} \left(\frac{e^{\frac{1}{n}} - 1}{\frac{1}{n}}\right)^2 = 1^2 = 1 \in (0, +\infty).$$

Vì chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^2}$ hội tụ (số mũ $p = 2 > 1$), theo tiêu chuẩn so sánh dạng giới hạn, chuỗi $\sum_{n=1}^\infty \left(e^{\frac{1}{n}} - 1\right)^2$ hội tụ.  
Do đó, theo bổ đề, chuỗi $\displaystyle \sum_{n=1}^\infty \left(e^{\frac{1}{n}} - 1\right) u_n$ **hội tụ** trong $H$.

---

**2. Tính bị chặn và tính compact của toán tử $T$:**

**(a) Chứng minh $T$ bị chặn khi và chỉ khi $\{\alpha_n\}_{n=1}^\infty$ bị chặn trong $\mathbb{C}$:**

- **Chiều đảo $(\Leftarrow)$:** Giả sử dãy $\{\alpha_n\}_{n=1}^\infty$ bị chặn trong $\mathbb{C}$, tức là tồn tại hằng số $M > 0$ sao cho $|\alpha_n| \le M$ với mọi $n \ge 1$.  
  Lấy bất kỳ $x \in H$. Vì $\{u_n\}_{n=1}^\infty$ là hệ trực chuẩn trong $H$, áp dụng bất đẳng thức Bessel ta có:

  $$\sum_{n=1}^\infty |\langle x, u_n \rangle|^2 \le \|x\|^2 < \infty.$$

  Từ đó suy ra:

  $$\sum_{n=1}^\infty |\alpha_n \langle x, u_n \rangle|^2 \le M^2 \sum_{n=1}^\infty |\langle x, u_n \rangle|^2 \le M^2 \|x\|^2 < \infty.$$

  Vì $\{f_n\}_{n=1}^\infty$ là hệ trực chuẩn trong $H$, theo bổ đề trên, chuỗi $\sum_{n=1}^\infty \alpha_n \langle x, u_n \rangle f_n$ hội tụ trong $H$ với mọi $x \in H$ (tức $Tx$ xác định tốt trên toàn $H$), đồng thời:

  $$\|Tx\|^2 = \sum_{n=1}^\infty |\alpha_n \langle x, u_n \rangle|^2 \le M^2 \|x\|^2 \implies \|Tx\| \le M\|x\|, \quad \forall x \in H.$$

  Vậy $T$ là toán tử tuyến tính bị chặn trên $H$ (với $\|T\| \le \sup_{n \ge 1} |\alpha_n|$).

- **Chiều thuận $(\Rightarrow)$:** Giả sử $T : H \to H$ xác định và là toán tử bị chặn, tức là tồn tại hằng số $C > 0$ sao cho $\|Tx\| \le C\|x\|$ với mọi $x \in H$.  
  Với mỗi số nguyên $k \ge 1$ cố định, xét phần tử $x = u_k \in H$. Vì $\{u_n\}_{n=1}^\infty$ là hệ trực chuẩn nên $\|u_k\| = 1$ và $\langle u_k, u_n \rangle = \delta_{kn}$. Thay vào biểu thức của $T$ ta được:

  $$Tu_k = \sum_{n=1}^\infty \alpha_n \langle u_k, u_n \rangle f_n = \alpha_k f_k.$$

  Vì $\{f_n\}_{n=1}^\infty$ cũng là hệ trực chuẩn nên $\|f_k\| = 1$, suy ra $\|Tu_k\| = \|\alpha_k f_k\| = |\alpha_k| \cdot \|f_k\| = |\alpha_k|$.  
  Do $T$ bị chặn, với mọi $k \ge 1$ ta có:

  $$|\alpha_k| = \|Tu_k\| \le C \|u_k\| = C.$$

  Vậy dãy $\{\alpha_n\}_{n=1}^\infty$ bị chặn trong $\mathbb{C}$ (hơn nữa, kết hợp với chiều đảo ta còn có $\|T\| = \sup_{n \ge 1} |\alpha_n|$).

---

**(b) Chứng minh $T$ compact khi và chỉ khi $\lim_{n \to \infty} \alpha_n = 0$:**

- **Chiều thuận $(\Rightarrow)$:** Giả sử $T : H \to H$ là toán tử compact.  
  Giả sử phản chứng rằng $\lim_{n \to \infty} \alpha_n \neq 0$. Khi đó tồn tại số thực $\varepsilon_0 > 0$ và một dãy chỉ số tăng ngặt $n_1 < n_2 < \dots < n_k < \dots$ sao cho

  $$|\alpha_{n_k}| \ge \varepsilon_0, \quad \forall k \ge 1.$$

  Xét dãy $\{u_{n_k}\}_{k=1}^\infty \subset H$. Do $\|u_{n_k}\| = 1$ với mọi $k \ge 1$, dãy $\{u_{n_k}\}$ bị chặn trong $H$. Vì $T$ là toán tử compact, từ dãy ảnh $\{Tu_{n_k}\}_{k=1}^\infty$ phải trích ra được một dãy con $\{Tu_{n_{k_j}}\}_{j=1}^\infty$ hội tụ trong $H$; nói riêng $\{Tu_{n_{k_j}}\}$ phải là dãy Cauchy trong $H$.  
  Tuy nhiên, với mọi $i \neq j$, ta có $Tu_{n_{k_i}} = \alpha_{n_{k_i}} f_{n_{k_i}}$ và $Tu_{n_{k_j}} = \alpha_{n_{k_j}} f_{n_{k_j}}$. Do $f_{n_{k_i}} \perp f_{n_{k_j}}$ và $\|f_{n_{k_i}}\| = \|f_{n_{k_j}}\| = 1$, theo định lý Pythagore:

  $$\|Tu_{n_{k_i}} - Tu_{n_{k_j}}\|^2 = \|\alpha_{n_{k_i}} f_{n_{k_i}} - \alpha_{n_{k_j}} f_{n_{k_j}}\|^2 = |\alpha_{n_{k_i}}|^2 + |\alpha_{n_{k_j}}|^2 \ge \varepsilon_0^2 + \varepsilon_0^2 = 2\varepsilon_0^2.$$

  Suy ra $\|Tu_{n_{k_i}} - Tu_{n_{k_j}}\| \ge \sqrt{2}\,\varepsilon_0 > 0$ với mọi $i \neq j$, chứng tỏ $\{Tu_{n_{k_j}}\}$ không phải dãy Cauchy — mâu thuẫn.  
  Vậy bắt buộc phải có $\lim_{n \to \infty} \alpha_n = 0$.

- **Chiều đảo $(\Leftarrow)$:** Giả sử $\lim_{n \to \infty} \alpha_n = 0$.  
  Khi đó dãy $\{\alpha_n\}$ hội tụ nên bị chặn trong $\mathbb{C}$; theo kết quả ý (a), $T$ xác định trên toàn $H$ và $T \in \mathcal{L}(H, H)$.  
  Với mỗi số nguyên $N \ge 1$, xét toán tử $T_N : H \to H$ xác định bởi:

  $$T_N x = \sum_{n=1}^N \alpha_n \langle x, u_n \rangle f_n, \quad \forall x \in H.$$

  1. *Kiểm tra $T_N$ là toán tử compact:*  
     $T_N$ là toán tử tuyến tính (vì $x \mapsto \langle x, u_n \rangle$ tuyến tính với mỗi $n$). Đặt $M_N = \max_{1 \le n \le N} |\alpha_n|$; với mọi $x \in H$, do $\{f_n\}$ trực chuẩn và theo bất đẳng thức Bessel:

     $$\|T_N x\|^2 = \sum_{n=1}^N |\alpha_n|^2 |\langle x, u_n \rangle|^2 \le M_N^2 \sum_{n=1}^N |\langle x, u_n \rangle|^2 \le M_N^2 \|x\|^2,$$

     nên $T_N$ bị chặn. Mặt khác $\operatorname{Im} T_N \subset \operatorname{span}\{f_1, f_2, \dots, f_N\}$ là không gian con có số chiều không vượt quá $N < \infty$. Vì $T_N$ là toán tử tuyến tính bị chặn có ảnh hữu hạn chiều, $T_N$ là toán tử compact với mọi $N \ge 1$.

  2. *Chứng minh $T_N \to T$ trong $\mathcal{L}(H, H)$:*  
     Với mọi $x \in H$, ta có:

     $$(T - T_N)x = \sum_{n=N+1}^\infty \alpha_n \langle x, u_n \rangle f_n.$$

     Vì $\{f_n\}_{n=N+1}^\infty$ là hệ trực chuẩn, áp dụng bổ đề đầu bài và bất đẳng thức Bessel đối với hệ trực chuẩn $\{u_n\}_{n=1}^\infty$, ta thu được:

     $$\|(T - T_N)x\|^2 = \sum_{n=N+1}^\infty |\alpha_n|^2 |\langle x, u_n \rangle|^2 \le \left(\sup_{n \ge N+1} |\alpha_n|^2\right) \sum_{n=N+1}^\infty |\langle x, u_n \rangle|^2 \le \left(\sup_{n \ge N+1} |\alpha_n|\right)^2 \|x\|^2.$$

     Suy ra với mọi $x \in H$:

     $$\|(T - T_N)x\| \le \left(\sup_{n \ge N+1} |\alpha_n|\right) \|x\|,$$

     do đó chuẩn toán tử thỏa mãn:

     $$\|T - T_N\| \le \sup_{n \ge N+1} |\alpha_n|.$$

     Vì $\lim_{n \to \infty} \alpha_n = 0$, với mọi $\varepsilon > 0$ tồn tại $N_0 \in \mathbb{N}^*$ sao cho $|\alpha_n| < \varepsilon$ với mọi $n > N_0$. Khi đó với mọi $N \ge N_0$:

     $$\|T - T_N\| \le \sup_{n \ge N+1} |\alpha_n| \le \varepsilon.$$

     Như vậy $\lim_{N \to \infty} \|T - T_N\| = 0$, tức là $T_N \to T$ theo chuẩn toán tử trong $\mathcal{L}(H, H)$.

  3. *Kết luận:* Vì mỗi $T_N$ là toán tử compact và giới hạn theo chuẩn toán tử trong $\mathcal{L}(H, H)$ của một dãy toán tử compact là toán tử compact, ta suy ra $T$ là toán tử compact.
