# Đáp Án Chi Tiết — Kỳ 20141 (K58 KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20141_K58_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

### Câu 1

#### 1. Đề bài
1. Phát biểu và chứng minh Định lý Cantor về dãy các quả cầu đóng lồng nhau thắt dần.
2. Cho $(E, d)$ là không gian Metric, $A$ và $B$ là các tập mở trong $E$. Biết rằng cả $A$ và $B$ đều trù mật trong $E$, chứng minh rằng $A \cap B$ trù mật trong $E$.

#### 2. Kiến thức sử dụng
- **Hình cầu mở và hình cầu đóng (`Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3; Bản đồ kiến thức mục 7, 10):** Trong không gian metric $(X, d)$, với $x_0 \in X$ và $r > 0$, hình cầu mở là $B(x_0, r) = \{x \in X \mid d(x_0, x) < r\}$ (là tập mở) và hình cầu đóng là $\overline{B}(x_0, r) = \{x \in X \mid d(x_0, x) \le r\}$ (là tập đóng).
- **Dãy Cauchy và không gian metric đầy (`Tuan_1-5_Khong_gian_metric.pdf`, mục 2.1; Bản đồ kiến thức mục 25, 27):** Dãy $\{x_n\}$ trong $(X, d)$ là dãy Cauchy nếu $\forall \varepsilon > 0, \exists N_0 \in \mathbb{N} : d(x_m, x_n) < \varepsilon, \forall m, n \ge N_0$. Không gian $(X, d)$ gọi là đầy nếu mọi dãy Cauchy trong $X$ đều hội tụ tới một phần tử thuộc $X$.
- **Dãy hình cầu đóng lồng nhau thắt dần & Nguyên lý Cantor (`Tuan_1-5_Khong_gian_metric.pdf`, mục 2.2; Bản đồ kiến thức mục 31, 32):** Dãy hình cầu đóng $B_n = \overline{B}(x_n, r_n)$ ($n \ge 1$) gọi là lồng nhau thắt dần nếu $B_{n+1} \subseteq B_n$ với mọi $n \ge 1$ và $\lim_{n \to \infty} r_n = 0$.
- **Tập mở, điểm dính, bao đóng và tập trù mật (`Tuan_1-5_Khong_gian_metric.pdf`, mục 1.3–1.4; Bản đồ kiến thức mục 9, 11, 13, 16, 18):**
  - Điểm $x \in A$ là điểm trong của $A$ nếu tồn tại $\varepsilon > 0$ sao cho $B(x, \varepsilon) \subseteq A$. Tập $A$ mở nếu mọi điểm của $A$ đều là điểm trong. Giao hữu hạn các tập mở là tập mở.
  - Điểm $x \in E$ là điểm dính của $S \subseteq E$ nếu $\forall r > 0$, $B(x, r) \cap S \neq \emptyset$. Tập tất cả các điểm dính của $S$ là bao đóng $\overline{S}$.
  - Tập $S \subseteq E$ được gọi là trù mật trong $E$ nếu $\overline{S} = E$, nghĩa là mọi quả cầu mở $B(x, r)$ ($x \in E$, $r > 0$) đều giao khác rỗng với $S$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Đối với ý 1:** Trong giáo trình HUST (`Tuan_1-5_Khong_gian_metric.pdf`), Định lý Cantor (Nguyên lý Cantor) được phát biểu dưới dạng điều kiện cần và đủ: không gian metric $(X, d)$ đầy khi và chỉ khi mọi dãy quả cầu đóng lồng nhau thắt dần trong $X$ đều có một điểm chung duy nhất. Khi chứng minh phải thực hiện đầy đủ cả hai chiều:
  - *Chiều thuận ($\Rightarrow$):* Chứng minh dãy tâm $\{x_n\}$ là dãy Cauchy nhờ giả thiết lồng nhau $B_m \subseteq B_n$ ($m > n$) và $r_n \to 0$; sử dụng tính đầy của $X$ để lấy giới hạn $x$, kiểm tra $x \in B_n$ nhờ tính đóng của quả cầu đóng $\overline{B}(x_n, r_n)$, rồi chứng minh tính duy nhất bằng $d(x, y) \le 2r_n \to 0$.
  - *Chiều đảo ($\Leftarrow$):* Lấy dãy Cauchy $\{x_n\}$ bất kỳ, trích ra dãy chỉ số tăng ngặt $\{N_k\}$ sao cho $d(x_m, x_n) < \frac{1}{2^k}$ với mọi $m, n \ge N_k$, rồi xét dãy cầu đóng $B_k = \overline{B}\left(x_{N_k}, \frac{1}{2^{k-1}}\right)$ (nhân đôi bán kính $\frac{1}{2^k}$ lên $\frac{1}{2^{k-1}}$ là bước then chốt để đảm bảo $B_{k+1} \subseteq B_k$).
- **Đối với ý 2:** Sử dụng trực tiếp định nghĩa tập trù mật theo điểm dính ($\overline{A \cap B} = E \iff \forall x \in E, \forall r > 0, B(x, r) \cap (A \cap B) \neq \emptyset$). Tận dụng giả thiết $A$ mở và trù mật để chọn một điểm $a \in B(x, r) \cap A$ nằm trong một quả cầu mở $B(a, \varepsilon) \subseteq B(x, r) \cap A$, sau đó dùng tính trù mật của $B$ trên chính quả cầu mở $B(a, \varepsilon)$ này.
- **Lỗi dễ mất điểm:** Ở ý 1 chỉ chứng minh một chiều (bỏ chiều đảo), hoặc ở chiều đảo chọn bán kính $r_k = \frac{1}{2^k}$ mà quên mở rộng thành $\frac{1}{2^{k-1}}$ dẫn đến không chứng minh được $B_{k+1} \subseteq B_k$. Ở ý 2 quên kiểm tra $B(x, r) \cap A$ là tập mở trước khi lấy hình cầu $B(a, \varepsilon)$ chứa trong nó.

#### 4. Lời giải chuẩn tự luận

**1. Phát biểu và chứng minh Định lý Cantor về dãy các quả cầu đóng lồng nhau thắt dần:**

* **Định nghĩa:** Trong không gian metric $(X, d)$, một dãy các quả cầu đóng $B_n = \overline{B}(x_n, r_n)$ ($n \ge 1$, $r_n > 0$) được gọi là **lồng nhau thắt dần** nếu:
  1. $B_{n+1} \subseteq B_n$ với mọi $n \ge 1$ (lồng nhau);
  2. $\lim_{n \to \infty} r_n = 0$ (thắt dần).
* **Phát biểu Định lý (Nguyên lý Cantor):** Một không gian metric $(X, d)$ là không gian metric đầy khi và chỉ khi mọi dãy các quả cầu đóng lồng nhau thắt dần trong $X$ đều có một điểm chung duy nhất, tức là $\bigcap_{n=1}^{\infty} B_n$ gồm đúng một phần tử.

* **Chứng minh:**

  **Chiều thuận ($\Rightarrow$):** Giả sử $(X, d)$ là không gian metric đầy và $\{B_n\}_{n \ge 1}$, với $B_n = \overline{B}(x_n, r_n)$, là một dãy các quả cầu đóng lồng nhau thắt dần trong $X$. Ta cần chứng minh tồn tại duy nhất $x \in X$ sao cho $x \in \bigcap_{n=1}^{\infty} B_n$.

  - *Sự tồn tại:* Xét dãy các tâm quả cầu $\{x_n\}_{n \ge 1}$. Với mọi $m > n \ge 1$, vì $B_m \subseteq B_{m-1} \subseteq \dots \subseteq B_n$ và $x_m \in B_m$, ta có $x_m \in B_n = \overline{B}(x_n, r_n)$, suy ra:

    $$d(x_m, x_n) \le r_n.$$

    Do $\lim_{n \to \infty} r_n = 0$, với mọi $\varepsilon > 0$ cho trước, tồn tại $N_0 \in \mathbb{N}$ sao cho $r_n < \varepsilon$ với mọi $n \ge N_0$. Khi đó, với mọi $m, n \ge N_0$: nếu $m = n$ thì $d(x_m, x_n) = 0 < \varepsilon$; nếu $m > n$ thì $d(x_m, x_n) \le r_n < \varepsilon$; nếu $n > m$ thì $d(x_m, x_n) = d(x_n, x_m) \le r_m < \varepsilon$. Vậy $\{x_n\}_{n \ge 1}$ là một dãy Cauchy trong $X$.

    Vì $(X, d)$ là không gian metric đầy, tồn tại $x \in X$ sao cho $\lim_{m \to \infty} x_m = x$.

    Cố định một chỉ số $n \ge 1$ bất kỳ. Với mọi $m \ge n$, ta có $x_m \in B_m \subseteq B_n$, suy ra $d(x_m, x_n) \le r_n$. Theo bất đẳng thức tam giác:

    $$d(x, x_n) \le d(x, x_m) + d(x_m, x_n) \le d(x, x_m) + r_n \quad (\forall m \ge n).$$

    Cho $m \to \infty$, vì $d(x, x_m) \to 0$, ta thu được $d(x, x_n) \le r_n$, tức là $x \in \overline{B}(x_n, r_n) = B_n$. Do điều này đúng với mọi $n \ge 1$, ta có $x \in \bigcap_{n=1}^{\infty} B_n$.

  - *Tính duy nhất:* Giả sử có $x, y \in \bigcap_{n=1}^{\infty} B_n$. Khi đó với mọi $n \ge 1$, ta đều có $x, y \in B_n = \overline{B}(x_n, r_n)$, tức là $d(x, x_n) \le r_n$ và $d(y, x_n) \le r_n$. Áp dụng bất đẳng thức tam giác:

    $$0 \le d(x, y) \le d(x, x_n) + d(x_n, y) \le r_n + r_n = 2r_n \quad (\forall n \ge 1).$$

    Cho $n \to \infty$, vì $\lim_{n \to \infty} 2r_n = 0$, theo nguyên lý kẹp ta suy ra $d(x, y) = 0$, hay $x = y$. Vậy $\bigcap_{n=1}^{\infty} B_n = \{x\}$.

  **Chiều đảo ($\Leftarrow$):** Giả sử mọi dãy các quả cầu đóng lồng nhau thắt dần trong $(X, d)$ đều có một điểm chung duy nhất. Lấy một dãy Cauchy bất kỳ $\{x_n\}_{n \ge 1}$ trong $X$, ta chứng minh $\{x_n\}$ hội tụ trong $X$.

  - Với mỗi $k = 1, 2, \dots$, chọn $\varepsilon_k = \frac{1}{2^k} > 0$. Vì $\{x_n\}$ là dãy Cauchy nên tồn tại chỉ số $M_k \in \mathbb{N}$ sao cho $d(x_m, x_n) < \frac{1}{2^k}$ với mọi $m, n \ge M_k$. Ta chọn quy nạp dãy chỉ số tăng ngặt $N_1 < N_2 < \dots < N_k < \dots$ bằng cách đặt $N_1 = M_1$ và $N_{k+1} = \max\{N_k + 1, M_{k+1}\}$ với mọi $k \ge 1$. Khi đó:

    $$\forall k \ge 1,\; \forall m, n \ge N_k : \quad d(x_m, x_n) < \frac{1}{2^k}.$$

  - Xét dãy quả cầu đóng $B_k = \overline{B}\left(x_{N_k}, r_k\right)$ với bán kính $r_k = \frac{1}{2^{k-1}}$ ($k \ge 1$).
  - Với mọi $k \ge 1$ và mọi $y \in B_{k+1}$, ta có $d(y, x_{N_{k+1}}) \le r_{k+1} = \frac{1}{2^k}$. Mặt khác, vì $N_{k+1} > N_k$ nên $d(x_{N_{k+1}}, x_{N_k}) < \frac{1}{2^k}$. Theo bất đẳng thức tam giác:

    $$d(y, x_{N_k}) \le d(y, x_{N_{k+1}}) + d(x_{N_{k+1}}, x_{N_k}) < \frac{1}{2^k} + \frac{1}{2^k} = \frac{1}{2^{k-1}} = r_k.$$

    Suy ra $y \in B_k$, do đó $B_{k+1} \subseteq B_k$ với mọi $k \ge 1$. Hơn nữa $\lim_{k \to \infty} r_k = \lim_{k \to \infty} \frac{1}{2^{k-1}} = 0$. Vậy $\{B_k\}_{k \ge 1}$ là dãy các quả cầu đóng lồng nhau thắt dần trong $X$.
  - Theo giả thiết, tồn tại duy nhất $x \in \bigcap_{k=1}^{\infty} B_k$. Với mỗi $k \ge 1$, do $x \in B_k$ nên $d(x, x_{N_k}) \le \frac{1}{2^{k-1}}$.
  - Với mọi $\varepsilon > 0$ bất kỳ, chọn $K \in \mathbb{N}$ đủ lớn sao cho $\frac{3}{2^K} < \varepsilon$. Khi đó với mọi $n \ge N_K$:

    $$d(x_n, x) \le d(x_n, x_{N_K}) + d(x_{N_K}, x) < \frac{1}{2^K} + \frac{1}{2^{K-1}} = \frac{3}{2^K} < \varepsilon.$$

    Do đó $\lim_{n \to \infty} x_n = x \in X$. Vậy $(X, d)$ là không gian metric đầy.

---

**2. Chứng minh $A \cap B$ trù mật trong $E$:**

Ta cần chứng minh $\overline{A \cap B} = E$. Vì $A \cap B \subseteq E$ nên hiển nhiên $\overline{A \cap B} \subseteq E$; do đó ta chỉ cần chứng minh mọi điểm $x \in E$ đều là điểm dính của $A \cap B$, tức là:

$$\forall x \in E,\; \forall r > 0 : \quad B(x, r) \cap (A \cap B) \neq \emptyset.$$

Lấy tùy ý $x \in E$ và $r > 0$.

1. Vì $A$ trù mật trong $E$ ($\overline{A} = E$), nên quả cầu mở $B(x, r)$ phải chứa ít nhất một điểm của $A$: tồn tại $a \in B(x, r) \cap A$.
2. Vì $B(x, r)$ là tập mở trong $E$ và $A$ là tập mở trong $E$ theo giả thiết, giao của hai tập mở $G = B(x, r) \cap A$ cũng là một tập mở trong $E$. Vì $a \in G$, theo định nghĩa tập mở, tồn tại bán kính $\varepsilon > 0$ sao cho:

   $$B(a, \varepsilon) \subseteq G = B(x, r) \cap A.$$

3. Vì $B$ trù mật trong $E$ ($\overline{B} = E$), nên quả cầu mở $B(a, \varepsilon)$ giao khác rỗng với $B$: tồn tại $z \in B(a, \varepsilon) \cap B$.
4. Khi đó $z \in B(a, \varepsilon) \subseteq B(x, r) \cap A$ và đồng thời $z \in B$, suy ra $z \in B(x, r) \cap (A \cap B)$.

Vậy $B(x, r) \cap (A \cap B) \neq \emptyset$ với mọi $x \in E$ và mọi $r > 0$, chứng tỏ $\overline{A \cap B} = E$, hay $A \cap B$ trù mật trong $E$.

---

### Câu 2

#### 1. Đề bài
1. Cho $X$ là không gian tuyến tính định chuẩn với chuẩn $\|\cdot\|$, và $X'$ là không gian đối ngẫu của $X$. Chứng minh rằng

   $$\|x\| = \sup_{x' \in B'(0,1)} |x'(x)| \quad \forall x' \in X',$$

   trong đó $B'(0,1)$ là quả cầu đóng tâm $0$ bán kính $1$ trong $X'$. *(Lưu ý: Đề gốc in nhầm ký hiệu ở cuối công thức là $\forall x' \in X'$; biến tự do của đẳng thức là $x$, nên phát biểu chính xác là với mọi $x \in X$.)*
2. Cho $X$ là không gian Banach trên trường $\mathbb{K}$, $X'$ là không gian đối ngẫu của $X$, và cho $M \subset X'$. Chứng minh rằng, $M$ là tập bị chặn khi và chỉ khi

   $$\forall x \in X, \text{ tập hợp } \{x'(x) \mid x' \in M\} \text{ là tập bị chặn trong } \mathbb{K}.$$

3. Phát biểu và chứng minh Định lý Đồ thị đóng.

#### 2. Kiến thức sử dụng
- **Không gian đối ngẫu $X'$ và chuẩn của phiếm hàm tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 2.2, 2.4; Bản đồ kiến thức mục 118, 119, 127, 128):** $X' = \mathcal{L}(X, \mathbb{K})$ với chuẩn $\|x'\|_{X'} = \sup_{\|x\| \le 1} |x'(x)| = \sup_{x \neq 0} \frac{|x'(x)|}{\|x\|}$ (với $\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{K} = \mathbb{C}$).
- **Định lý Hahn–Banach (dạng thác triển bảo toàn chuẩn, `Tuan_9-11.Kgian_dinh_chuan.pdf`, trang 35):** Cho $X$ là không gian định chuẩn trên trường $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$, $M$ là không gian con của $X$ và $g \in M'$ là phiếm hàm tuyến tính liên tục trên $M$. Khi đó tồn tại phiếm hàm tuyến tính liên tục $f \in X'$ sao cho $f|_M = g$ và $\|f\|_{X'} = \|g\|_{M'}$.
- **Nguyên lý bị chặn đều Banach–Steinhaus (chứng minh trực tiếp từ Nguyên lý Cantor / Định lý phạm trù Baire):** Trong không gian metric đầy $X$, nếu $X = \bigcup_{n=1}^{\infty} F_n$ với mọi $F_n$ là tập đóng, thì tồn tại $n_0 \ge 1$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$.
- **Không gian tích trực tiếp và đồ thị của toán tử (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 1.1 Ví dụ 2; `Baitap.pdf` Chương 3, bài 9):** Cho hai không gian Banach $X, Y$. Không gian tích $X \times Y$ trang bị chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$ là một không gian Banach. Đồ thị của toán tử tuyến tính $T : X \to Y$ là $G(T) = \{(x, Tx) \mid x \in X\} \subseteq X \times Y$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Đối với ý 1:**
  - Chiều $\sup_{x' \in B'(0,1)} |x'(x)| \le \|x\|$ suy ra trực tiếp từ bất đẳng thức $|x'(x)| \le \|x'\|\|x\| \le \|x\|$.
  - Chiều ngược lại cần xét riêng $x = 0$ (tầm thường) và $x \neq 0$: trên không gian con $1$-chiều $M = \operatorname{span}\{x\}$, xây dựng phiếm hàm tuyến tính $g(\alpha x) = \alpha\|x\|$ có chuẩn $\|g\|_{M'} = 1$, rồi dùng Định lý Hahn–Banach mở rộng thành $x'_0 \in B'(0, 1)$ đạt $x'_0(x) = \|x\|$.
- **Đối với ý 2:**
  - Chiều thuận ($\Rightarrow$) là suy luận trực tiếp từ $|x'(x)| \le \|x'\|\|x\|$.
  - Chiều đảo ($\Leftarrow$) chính là nội dung của **Định lý Banach–Steinhaus** xét cho họ phiếm hàm $M \subset X'$. Không được viện dẫn ngay Định lý Banach–Steinhaus như một "hộp đen" vì đề yêu cầu chứng minh trực tiếp phát biểu đó; ta đặt $F_n = \{x \in X \mid \forall x' \in M, |x'(x)| \le n\}$, chứng minh $F_n$ đóng, $\bigcup_{n=1}^{\infty} F_n = X$, rồi dùng dãy quả cầu đóng thắt dần (Định lý Cantor ở Câu 1.1) để chứng minh tồn tại $n_0$ có $\operatorname{int}(F_{n_0}) \neq \emptyset$, từ đó suy ra $\|x'\|_{X'}$ bị chặn đều.
- **Đối với ý 3:**
  - Phát biểu chính xác Định lý Đồ thị đóng trên cặp không gian Banach $X, Y$.
  - Chứng minh cả chiều thuận ($\Rightarrow$) và chiều đảo ($\Leftarrow$). Ở chiều đảo, chứng minh trực tiếp không phụ thuộc vào Định lý ánh xạ mở: đặt $U_n = \{x \in X \mid \|Tx\|_Y < n\}$, dùng Định lý phạm trù Baire (qua quả cầu đóng thắt dần trên $X$) để suy ra $B_X(0, \delta) \subseteq \overline{U_1}$ với một $\delta > 0$, sau đó xây dựng dãy xấp xỉ $s_k = \sum_{j=1}^k x_j \to x$ trong $X$ và chuỗi hội tụ tuyệt đối $\sum_{j=1}^\infty Tx_j \to y$ trong $Y$ (nhờ $Y$ đầy), cuối cùng dùng tính đóng của $G(T)$ để kết luận $y = Tx$ và $\|Tx\|_Y \le \frac{4}{\delta}\|x\|_X$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh $\|x\| = \sup_{x' \in B'(0,1)} |x'(x)|$ với mọi $x \in X$:**

Gọi trường vô hướng của $X$ là $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{K} = \mathbb{C}$). Theo đề bài, $B'(0, 1) = \{x' \in X' \mid \|x'\|_{X'} \le 1\}$.

- **Bước 1 (Chặn trên):** Lấy tùy ý $x \in X$. Với mọi $x' \in B'(0, 1)$, ta có $\|x'\|_{X'} \le 1$, suy ra:

  $$|x'(x)| \le \|x'\|_{X'} \cdot \|x\| \le 1 \cdot \|x\| = \|x\|.$$

  Lấy $\sup$ theo mọi $x' \in B'(0, 1)$, ta được:

  $$\sup_{x' \in B'(0,1)} |x'(x)| \le \|x\|. \quad (1)$$

- **Bước 2 (Chặn dưới):**
  - *Trường hợp $x = 0$:* Với mọi $x' \in B'(0, 1)$, do $x'$ tuyến tính nên $x'(0) = 0$. Do đó $\sup_{x' \in B'(0,1)} |x'(0)| = 0 = \|0\|$.
  - *Trường hợp $x \neq 0$:* Cố định $x \in X \setminus \{0\}$. Xét không gian con $1$-chiều $M = \operatorname{span}\{x\} = \{\alpha x \mid \alpha \in \mathbb{K}\} \subseteq X$.

    Trên $M$, định nghĩa phiếm hàm $g : M \to \mathbb{K}$ bởi:

    $$g(\alpha x) = \alpha \|x\| \quad (\forall \alpha \in \mathbb{K}).$$

    Vì $x \neq 0$, biểu diễn mỗi phần tử của $M$ dưới dạng $\alpha x$ là duy nhất nên $g$ xác định tốt. Với mọi $u = \alpha_1 x, v = \alpha_2 x \in M$ và $\lambda, \mu \in \mathbb{K}$:

    $$g(\lambda u + \mu v) = g((\lambda\alpha_1 + \mu\alpha_2)x) = (\lambda\alpha_1 + \mu\alpha_2)\|x\| = \lambda g(u) + \mu g(v),$$

    nên $g$ là phiếm hàm tuyến tính trên $M$. Ngoài ra, với mọi $u = \alpha x \in M$, ta có:

    $$|g(\alpha x)| = |\alpha|\|x\| = \|\alpha x\| = \|u\|,$$

    suy ra $\|g\|_{M'} \le 1$; mặt khác tại $u = x \neq 0$ thì $\frac{|g(x)|}{\|x\|} = \frac{\|x\|}{\|x\|} = 1$, nên $\|g\|_{M'} = 1$.

    Theo Định lý Hahn–Banach (dạng thác triển bảo toàn chuẩn), tồn tại phiếm hàm tuyến tính liên tục $x'_0 \in X'$ sao cho $x'_0|_M = g$ và $\|x'_0\|_{X'} = \|g\|_{M'} = 1$.

    Vì $\|x'_0\|_{X'} = 1 \le 1$, ta có $x'_0 \in B'(0, 1)$, đồng thời $|x'_0(x)| = |g(x)| = \|x\|$. Suy ra:

    $$\sup_{x' \in B'(0,1)} |x'(x)| \ge |x'_0(x)| = \|x\|. \quad (2)$$

Từ $(1)$ và $(2)$ suy ra $\|x\| = \sup_{x' \in B'(0,1)} |x'(x)|$ với mọi $x \in X$.

---

**2. Chứng minh điều kiện cần và đủ để $M \subset X'$ bị chặn:**

- **Chiều thuận ($\Rightarrow$):** Giả sử $M \subset X'$ là tập bị chặn trong $X'$, tức là tồn tại hằng số $C > 0$ sao cho $\|x'\|_{X'} \le C$ với mọi $x' \in M$.

  Lấy tùy ý $x \in X$. Với mọi $x' \in M$, ta có:

  $$|x'(x)| \le \|x'\|_{X'} \|x\|_X \le C\|x\|_X.$$

  Vì $C\|x\|_X$ không phụ thuộc vào $x' \in M$, tập hợp $\{x'(x) \mid x' \in M\}$ là tập bị chặn trong $\mathbb{K}$.

- **Chiều đảo ($\Leftarrow$):** Giả sử với mọi $x \in X$, tập hợp $\{x'(x) \mid x' \in M\}$ bị chặn trong $\mathbb{K}$, tức là với mỗi $x \in X$ tồn tại $C_x > 0$ sao cho $|x'(x)| \le C_x$ với mọi $x' \in M$.

  Với mỗi số nguyên dương $n \ge 1$, xét tập hợp:

  $$F_n = \{x \in X \mid \forall x' \in M,\; |x'(x)| \le n\} = \bigcap_{x' \in M} \{x \in X \mid |x'(x)| \le n\}.$$

  - *Bước 1 (Tính đóng của $F_n$):* Với mỗi $x' \in M$, ánh xạ $x \mapsto |x'(x)|$ từ $X$ vào $\mathbb{R}$ là hợp thành của hai ánh xạ liên tục $x' : X \to \mathbb{K}$ và $|\cdot| : \mathbb{K} \to \mathbb{R}$, nên liên tục trên $X$. Vì $[0, n]$ đóng trong $\mathbb{R}$, tập $\{x \in X \mid |x'(x)| \le n\}$ đóng trong $X$. Giao của họ bất kỳ các tập đóng là tập đóng, suy ra $F_n$ là tập đóng trong $X$ với mọi $n \ge 1$.
  - *Bước 2 ($X = \bigcup_{n=1}^{\infty} F_n$):* Với mỗi $x \in X$, theo giả thiết tồn tại $C_x > 0$ sao cho $|x'(x)| \le C_x$ với mọi $x' \in M$. Chọn số nguyên dương $n \ge C_x$, ta được $x \in F_n$. Vậy $X = \bigcup_{n=1}^{\infty} F_n$.
  - *Bước 3 (Tồn tại $n_0 \ge 1$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$):* Giả sử phản chứng rằng $\operatorname{int}(F_n) = \emptyset$ với mọi $n \ge 1$. Khi đó với mọi $n \ge 1$, tập $G_n = X \setminus F_n$ là tập mở và trù mật trong $X$ (thật vậy, nếu tồn tại $z \in X$ và $r > 0$ sao cho $B(z, r) \cap G_n = \emptyset$ thì $B(z, r) \subseteq F_n$, kéo theo $z \in \operatorname{int}(F_n)$, mâu thuẫn).

    Vì $G_1$ mở và trù mật nên $G_1 \neq \emptyset$; lấy $x_1 \in G_1$, tồn tại $\delta_1 > 0$ sao cho $B(x_1, \delta_1) \subseteq G_1$. Chọn $r_1 = \min\left\{\frac{\delta_1}{2}, 1\right\} > 0$, ta có $\overline{B}(x_1, r_1) \subseteq B(x_1, \delta_1) \subseteq G_1$.

    Quy nạp, giả sử đã có $x_n \in X$ và $0 < r_n \le \frac{1}{2^{n-1}}$ sao cho $\overline{B}(x_n, r_n) \subseteq G_n$. Vì $G_{n+1}$ trù mật trong $X$, tồn tại $x_{n+1} \in B(x_n, r_n) \cap G_{n+1}$. Vì $B(x_n, r_n) \cap G_{n+1}$ là giao của hai tập mở nên mở và chứa $x_{n+1}$, do đó tồn tại $\delta_{n+1} > 0$ sao cho $B(x_{n+1}, \delta_{n+1}) \subseteq B(x_n, r_n) \cap G_{n+1}$. Chọn $r_{n+1} = \min\left\{\frac{\delta_{n+1}}{2}, \frac{1}{2^n}\right\} > 0$, ta có:

    $$\overline{B}(x_{n+1}, r_{n+1}) \subseteq B(x_{n+1}, \delta_{n+1}) \subseteq B(x_n, r_n) \subseteq \overline{B}(x_n, r_n) \quad \text{và} \quad \overline{B}(x_{n+1}, r_{n+1}) \subseteq G_{n+1}.$$

    Như vậy $B_n = \overline{B}(x_n, r_n)$ lập thành dãy quả cầu đóng lồng nhau thắt dần ($B_{n+1} \subseteq B_n$ và $r_n \le \frac{1}{2^{n-1}} \to 0$) trong không gian Banach đầy $X$. Theo Định lý Cantor (Câu 1.1), tồn tại $x_0 \in \bigcap_{n=1}^{\infty} B_n$. Suy ra $x_0 \in G_n = X \setminus F_n$ với mọi $n \ge 1$, tức là $x_0 \notin \bigcup_{n=1}^{\infty} F_n = X$, vô lý.

    Vậy tồn tại $n_0 \ge 1$ sao cho $\operatorname{int}(F_{n_0}) \neq \emptyset$.
  - *Bước 4 (Kết luận $M$ bị chặn):* Vì $\operatorname{int}(F_{n_0}) \neq \emptyset$, tồn tại $x_0 \in F_{n_0}$ và $r > 0$ sao cho $B(x_0, r) \subseteq F_{n_0}$. Đặt $r' = \frac{r}{2} > 0$. Với mọi $x \in X$ thỏa mãn $\|x\|_X \le 1$, xét $z = x_0 + r' x$. Ta có $\|z - x_0\|_X = r'\|x\|_X \le \frac{r}{2} < r$, nên $z \in B(x_0, r) \subseteq F_{n_0}$; đồng thời $x_0 \in F_{n_0}$.

    Do đó với mọi $x' \in M$, ta có $|x'(z)| \le n_0$ và $|x'(x_0)| \le n_0$. Nhờ tính tuyến tính của $x'$:

    $$r'|x'(x)| = |x'(r'x)| = |x'(z - x_0)| = |x'(z) - x'(x_0)| \le |x'(z)| + |x'(x_0)| \le 2n_0.$$

    Suy ra $|x'(x)| \le \frac{2n_0}{r'}$ với mọi $x \in X$ có $\|x\|_X \le 1$ và mọi $x' \in M$. Lấy $\sup_{\|x\|_X \le 1} |x'(x)|$, ta thu được:

    $$\|x'\|_{X'} = \sup_{\|x\|_X \le 1} |x'(x)| \le \frac{2n_0}{r'} \quad (\forall x' \in M).$$

    Vậy $M$ là tập bị chặn trong $X'$.

---

**3. Phát biểu và chứng minh Định lý Đồ thị đóng:**

* **Phát biểu Định lý (Đồ thị đóng):** Cho $X$ và $Y$ là hai không gian Banach trên cùng trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{K} = \mathbb{C}$), và $T : X \to Y$ là một toán tử tuyến tính. Khi đó $T$ là toán tử liên tục khi và chỉ khi đồ thị của $T$, tức tập

  $$G(T) = \{(x, Tx) \mid x \in X\} \subseteq X \times Y,$$

  là một tập đóng trong không gian Banach tích $X \times Y$ (với chuẩn $\|(x, y)\|_{X \times Y} = \|x\|_X + \|y\|_Y$).

* **Chứng minh:**

  **Chiều thuận ($\Rightarrow$):** Giả sử $T$ liên tục trên $X$. Lấy một dãy bất kỳ $\{(x_n, Tx_n)\}_{n \ge 1} \subseteq G(T)$ hội tụ trong $X \times Y$ đến $(x, y) \in X \times Y$. Khi đó $\lim_{n \to \infty} (\|x_n - x\|_X + \|Tx_n - y\|_Y) = 0$, suy ra $x_n \to x$ trong $X$ và $Tx_n \to y$ trong $Y$. Vì $T$ liên tục tại $x$, ta cũng có $Tx_n \to Tx$ trong $Y$. Do tính duy nhất của giới hạn trong $Y$, $y = Tx$, suy ra $(x, y) = (x, Tx) \in G(T)$. Vậy $G(T)$ đóng trong $X \times Y$.

  **Chiều đảo ($\Leftarrow$):** Giả sử $G(T)$ là tập đóng trong $X \times Y$.

  - *Bước 1:* Với mỗi số nguyên dương $n \ge 1$, đặt:

    $$U_n = \{x \in X \mid \|Tx\|_Y < n\}.$$

    Vì $T$ xác định tại mọi $x \in X$, với mỗi $x \in X$ luôn tồn tại $n \in \mathbb{N}$ sao cho $\|Tx\|_Y < n$, nên $X = \bigcup_{n=1}^{\infty} U_n = \bigcup_{n=1}^{\infty} \overline{U_n}$.

  - *Bước 2:* Vì $X$ là không gian Banach (đầy đủ) và $\overline{U_n}$ là tập đóng với mọi $n \ge 1$, ta chứng minh tồn tại $n_0 \ge 1$ sao cho $\operatorname{int}(\overline{U_{n_0}}) \neq \emptyset$. Thật vậy, nếu trái lại $\operatorname{int}(\overline{U_n}) = \emptyset$ với mọi $n \ge 1$, thì mỗi tập $V_n = X \setminus \overline{U_n}$ đều mở và trù mật trong $X$. Xây dựng quy nạp dãy quả cầu đóng $B_n = \overline{B}_X(x_n, r_n)$ lồng nhau thắt dần với $r_n \le \frac{1}{2^{n-1}}$ và $B_n \subseteq V_n$ (lấy $x_1 \in V_1$, $\overline{B}_X(x_1, r_1) \subseteq V_1$; tiếp theo chọn $x_{n+1} \in B_X(x_n, r_n) \cap V_{n+1} \neq \emptyset$ và $r_{n+1} \le \frac{1}{2^n}$ sao cho $\overline{B}_X(x_{n+1}, r_{n+1}) \subseteq B_X(x_n, r_n) \cap V_{n+1}$). Theo Định lý Cantor, tồn tại $x^* \in \bigcap_{n=1}^{\infty} B_n \subseteq \bigcap_{n=1}^{\infty} V_n$, suy ra $x^* \notin \bigcup_{n=1}^{\infty} \overline{U_n} = X$, vô lý. Vậy tồn tại $n_0 \ge 1$, $x_0 \in X$ và $r > 0$ sao cho:

    $$B_X(x_0, r) \subseteq \overline{U_{n_0}}.$$

  - *Bước 3:* Lấy tùy ý $z \in B_X(0, r)$. Khi đó $x_0 + z \in B_X(x_0, r) \subseteq \overline{U_{n_0}}$ và $x_0 \in B_X(x_0, r) \subseteq \overline{U_{n_0}}$. Do đó tồn tại hai dãy $\{u_k\}, \{v_k\} \subseteq U_{n_0}$ sao cho $u_k \to x_0 + z$ và $v_k \to x_0$ trong $X$. Suy ra $u_k - v_k \to z$ trong $X$. Nhờ tính tuyến tính của $T$:

    $$\|T(u_k - v_k)\|_Y = \|Tu_k - Tv_k\|_Y \le \|Tu_k\|_Y + \|Tv_k\|_Y < n_0 + n_0 = 2n_0,$$

    tức là $u_k - v_k \in U_{2n_0}$ với mọi $k \ge 1$, kéo theo $z \in \overline{U_{2n_0}}$. Vậy $B_X(0, r) \subseteq \overline{U_{2n_0}}$.

    Đặt $\delta = \frac{r}{2n_0} > 0$. Với mọi $m \ge 0$ nguyên và mọi $w \in B_X\left(0, \frac{\delta}{2^m}\right)$, ta có $2n_0 \cdot 2^m w \in B_X(0, r) \subseteq \overline{U_{2n_0}}$, nên tồn tại dãy $\{w_k\} \subseteq U_{2n_0}$ sao cho $w_k \to 2n_0 \cdot 2^m w$. Đặt $\tilde{w}_k = \frac{w_k}{2n_0 \cdot 2^m}$, ta có $\tilde{w}_k \to w$ và $\|T\tilde{w}_k\|_Y = \frac{\|Tw_k\|_Y}{2n_0 \cdot 2^m} < \frac{1}{2^m}$, tức là $\tilde{w}_k \in U_{2^{-m}} := \left\{u \in X \;\middle|\; \|Tu\|_Y < \frac{1}{2^m}\right\}$. Do đó:

    $$B_X\left(0, \frac{\delta}{2^m}\right) \subseteq \overline{U_{2^{-m}}} \quad (\forall m = 0, 1, 2, \dots).$$

  - *Bước 4:* Lấy bất kỳ $x \in B_X(0, \delta)$. Ta xây dựng quy nạp dãy $\{x_k\}_{k \ge 1} \subseteq X$:
    - Vì $x \in B_X(0, \delta) \subseteq \overline{U_1}$, tồn tại $x_1 \in U_1$ sao cho $\|x - x_1\|_X < \frac{\delta}{2}$, đồng thời $\|Tx_1\|_Y < 1$.
    - Giả sử đã chọn được $x_1, \dots, x_k$ thỏa mãn $\|Tx_j\|_Y < \frac{1}{2^{j-1}}$ ($1 \le j \le k$) và $\left\|x - \sum_{j=1}^k x_j\right\|_X < \frac{\delta}{2^k}$. Vì $x - \sum_{j=1}^k x_j \in B_X\left(0, \frac{\delta}{2^k}\right) \subseteq \overline{U_{2^{-k}}}$, tồn tại $x_{k+1} \in U_{2^{-k}}$ sao cho:

      $$\left\|\left(x - \sum_{j=1}^k x_j\right) - x_{k+1}\right\|_X < \frac{\delta}{2^{k+1}} \quad \text{và} \quad \|Tx_{k+1}\|_Y < \frac{1}{2^k}.$$

    Đặt $s_k = \sum_{j=1}^k x_j$. Khi đó $\|x - s_k\|_X < \frac{\delta}{2^k} \to 0$ khi $k \to \infty$, suy ra $s_k \to x$ trong $X$.

    Xét chuỗi $\sum_{j=1}^{\infty} Tx_j$ trong $Y$. Ta có:

    $$\sum_{j=1}^{\infty} \|Tx_j\|_Y < \sum_{j=1}^{\infty} \frac{1}{2^{j-1}} = 2 < \infty.$$

    Vì $Y$ là không gian Banach, chuỗi hội tụ tuyệt đối đều hội tụ trong $Y$, nên tồn tại $y = \sum_{j=1}^{\infty} Tx_j = \lim_{k \to \infty} Ts_k \in Y$, với $\|y\|_Y \le \sum_{j=1}^{\infty} \|Tx_j\|_Y < 2$.

    Khi đó dãy $\{(s_k, Ts_k)\}_{k \ge 1} \subseteq G(T)$ hội tụ trong $X \times Y$ về $(x, y)$. Vì $G(T)$ đóng trong $X \times Y$, ta có $(x, y) \in G(T)$, nghĩa là $y = Tx$. Suy ra $\|Tx\|_Y = \|y\|_Y < 2$ với mọi $x \in B_X(0, \delta)$.

  - *Bước 5:* Với mọi $x \in X \setminus \{0\}$, xét $u = \frac{\delta}{2\|x\|_X} x$. Vì $\|u\|_X = \frac{\delta}{2} < \delta$, nên $u \in B_X(0, \delta)$, suy ra $\|Tu\|_Y < 2$. Do tính tuyến tính của $T$:

    $$\frac{\delta}{2\|x\|_X} \|Tx\|_Y = \|Tu\|_Y < 2 \implies \|Tx\|_Y \le \frac{4}{\delta}\|x\|_X.$$

    Bất đẳng thức này cũng đúng khi $x = 0$ (cả hai vế bằng $0$). Vậy $T$ bị chặn với $\|T\| \le \frac{4}{\delta}$, nên $T$ liên tục trên $X$.

---

### Câu 3

#### 1. Đề bài
Cho không gian Hilbert phức $H$ với tích vô hướng $\langle \cdot, \cdot \rangle$.

1. Cho $\{x_n\}_{n=1}^{\infty}$ là dãy trực chuẩn trong $H$. Xét xem chuỗi nào sau đây hội tụ:

   a) $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n^{3/2}}\right) x_n$ &nbsp;&nbsp;&nbsp;&nbsp; b) $\sum_{n=1}^{\infty} \left(e^{\frac{1}{n}} - 1\right) x_n$

2. Xét ánh xạ tuyến tính rưỡi liên tục $B : H \times H \to \mathbb{C}$.
   (a) Chứng minh rằng tồn tại $M > 0$ sao cho $|B(x, y)| \le M\|x\|\|y\|$ với mọi $x, y \in H$.
   (b) Chứng minh rằng tồn tại $T \in \mathcal{L}(H)$ sao cho $B(x, y) = \langle Tx, y \rangle$ với mọi $x, y \in H$.
3. Chứng minh rằng với mỗi $y \in C[0, 1]$ thì phương trình

   $$x(t) - \int_0^1 k(t, s)x(s)\,ds = y(t)$$

   có nghiệm duy nhất $x \in C[0, 1]$, trong đó $k : [0, 1] \times [0, 1] \to \mathbb{R}$ là ánh xạ liên tục (chuẩn trong $C[0, 1]$ là chuẩn sup).

#### 2. Kiến thức sử dụng
- **Tiêu chuẩn hội tụ chuỗi trực chuẩn trong không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3; Danh mục mục 4 phần Hilbert):** Nếu $\{x_n\}_{n=1}^{\infty}$ là hệ trực chuẩn trong không gian Hilbert $H$ ($\langle x_i, x_j \rangle = \delta_{ij}$) và $c_n \in \mathbb{C}$, thì chuỗi $\sum_{n=1}^{\infty} c_n x_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^{\infty} |c_n|^2 < \infty$.
- **Ánh xạ tuyến tính rưỡi (dạng nửa song tuyến tính) trong không gian Hilbert phức (`Tuan_9-11.Kgian_dinh_chuan.pdf`, mục 2.5; `Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 2.2):** Tích vô hướng $\langle \cdot, \cdot \rangle$ trên $H$ phức tuyến tính theo biến thứ nhất và phản tuyến tính (tuyến tính liên hợp) theo biến thứ hai ($\langle x, \alpha y_1 + \beta y_2 \rangle = \overline{\alpha}\langle x, y_1 \rangle + \overline{\beta}\langle x, y_2 \rangle$, $\langle x, y \rangle = \overline{\langle y, x \rangle}$). Ánh xạ $B : H \times H \to \mathbb{C}$ gọi là tuyến tính rưỡi nếu tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai.
- **Định lý biểu diễn Riesz trên không gian Hilbert phức (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 2.1):** Mọi phiếm hàm tuyến tính liên tục $f : H \to \mathbb{C}$ đều biểu diễn duy nhất dưới dạng $f(y) = \langle y, a \rangle$ với $a \in H$ và $\|f\| = \|a\|$.
- **Không gian Banach $C[0, 1]$ và Nguyên lý điểm bất động Banach (`Tuan_1-5_Khong_gian_metric.pdf`, mục 2.1, 4.2; Bản đồ kiến thức mục 29, 51, 52):** Không gian $(C[0, 1], \|\cdot\|_\infty)$ với $\|x\|_\infty = \max_{t \in [0, 1]} |x(t)|$ là không gian metric đầy (không gian Banach). Mọi ánh xạ co $T : X \to X$ trên không gian metric đầy $X$ đều có điểm bất động duy nhất.

#### 3. Cách tiếp cận & xử lý bài toán
- **Đối với ý 1:** Không nhầm lẫn sang tiêu chuẩn hội tụ chuỗi số thực! Ta chứng minh trực tiếp tiêu chuẩn $\sum_{n=1}^{\infty} c_n x_n$ hội tụ $\iff \sum_{n=1}^{\infty} |c_n|^2 < \infty$ qua dãy tổng riêng $S_n$ là dãy Cauchy và định lý Pytago $\left\|\sum_{k=n+1}^m c_k x_k\right\|^2 = \sum_{k=n+1}^m |c_k|^2$, rồi dùng tiêu chuẩn so sánh dạng giới hạn cho $\sum |c_n|^2$ ở cả hai phần (a) và (b). Lưu ý kết quả ở cả hai câu đều **hội tụ**.
- **Đối với ý 2:**
  - Ở phần (a), chứng minh bằng phản chứng giống trường hợp song tuyến tính: nếu không bị chặn thì tồn tại $(x_n, y_n)$ sao cho $|B(x_n, y_n)| > n\|x_n\|\|y_n\|$; chuẩn hóa $u_n = \frac{x_n}{\sqrt{n}\|x_n\|}, v_n = \frac{y_n}{\sqrt{n}\|y_n\|}$ rồi dùng tính tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai để suy ra mâu thuẫn với tính liên tục tại $(0, 0)$.
  - Ở phần (b), **chốt chặn quan trọng đối với trường phức $\mathbb{C}$:** Với mỗi $x \in H$ cố định, $y \mapsto B(x, y)$ là *phản tuyến tính* theo $y$, nên không áp dụng trực tiếp Định lý Riesz cho $y \mapsto B(x, y)$ được mà phải xét $f_x(y) = \overline{B(x, y)}$ (là phiếm hàm *tuyến tính* liên tục theo $y$). Khi đó $f_x(y) = \langle y, Tx \rangle \implies B(x, y) = \overline{\langle y, Tx \rangle} = \langle Tx, y \rangle$, rồi kiểm tra tính tuyến tính và bị chặn $\|Tx\| \le M\|x\|$ của $T$.
- **Đối với ý 3 (Cảnh báo lỗi đánh máy / thiếu giả thiết của đề PDF gốc):**
  - Đọc nguyên văn đề do câu lạc bộ sinh viên đánh máy lại (`FaMI Rebel Clb`), phương trình $x(t) - \int_0^1 k(t, s)x(s)\,ds = y(t)$ với $k : [0, 1]^2 \to \mathbb{R}$ **chỉ giả thiết liên tục** là **chưa đủ để khẳng định có nghiệm duy nhất**: lấy phản ví dụ $k(t, s) \equiv 1$ (liên tục trên $[0, 1]^2$), khi $y(t) \equiv 1$ phương trình vô nghiệm ($0 = 1$), còn khi $y(t) \equiv 0$ phương trình có vô số nghiệm $x(t) \equiv c$ ($c \in \mathbb{R}$).
  - Trong đề thi KSTN gốc, có hai khả năng sai sót khi chép đề:
    - *Trường hợp A:* Cận trên tích phân là $t$ (phương trình tích phân **Volterra**: $x(t) - \int_0^t k(t, s)x(s)\,ds = y(t)$), khi đó chỉ cần $k$ liên tục là luôn có nghiệm duy nhất (chứng minh $T^{n_0}$ co với $n_0$ đủ lớn nhờ ước lượng $\frac{M^n}{n!}$).
    - *Trường hợp B:* Cận tích phân vẫn là $0$ đến $1$ (phương trình **Fredholm**), nhưng bị chép sót giả thiết chặn hạt nhân, chẳng hạn $\max_{(t,s)\in[0,1]^2}|k(t,s)| < 1$ hoặc $\max_{t\in[0,1]}\int_0^1 |k(t,s)|\,ds < 1$, khi đó $T$ là ánh xạ co trực tiếp trên $C[0, 1]$.
  - Lời giải bên dưới nêu rõ phản ví dụ cho phát biểu nguyên văn và giải trọn vẹn cả Trường hợp A lẫn Trường hợp B.

#### 4. Lời giải chuẩn tự luận

**1. Xét sự hội tụ của hai chuỗi trực chuẩn trong $H$:**

Trước hết, ta chứng minh tiêu chuẩn hội tụ của chuỗi $\sum_{n=1}^{\infty} c_n x_n$ ($c_n \in \mathbb{C}$) với $\{x_n\}_{n=1}^{\infty}$ trực chuẩn ($\langle x_i, x_j \rangle = \delta_{ij}$).

Đặt tổng riêng $S_n = \sum_{k=1}^n c_k x_k$. Với mọi $m > n \ge 1$, sử dụng tính trực chuẩn của $\{x_k\}$:

$$\|S_m - S_n\|^2 = \left\langle \sum_{k=n+1}^m c_k x_k, \sum_{j=n+1}^m c_j x_j \right\rangle = \sum_{k=n+1}^m \sum_{j=n+1}^m c_k \overline{c_j} \langle x_k, x_j \rangle = \sum_{k=n+1}^m |c_k|^2.$$

Vì $H$ là không gian Hilbert (đầy đủ), chuỗi $\sum_{n=1}^{\infty} c_n x_n$ hội tụ trong $H$ khi và chỉ khi $\{S_n\}$ là dãy Cauchy trong $H$, tức là $\lim_{m,n \to \infty} \|S_m - S_n\|^2 = 0$, hay tương đương với $\lim_{m,n \to \infty} \sum_{k=n+1}^m |c_k|^2 = 0$, nghĩa là chuỗi số không âm $\sum_{n=1}^{\infty} |c_n|^2$ hội tụ.

Áp dụng tiêu chuẩn này cho từng câu:

- **a) Xét chuỗi $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n^{3/2}}\right) x_n$:**

  Ở đây $c_n = \tan\left(\frac{1}{n^{3/2}}\right)$. Với mọi $n \ge 1$, vì $0 < \frac{1}{n^{3/2}} \le 1 < \frac{\pi}{2}$ nên $c_n > 0$.

  Khi $n \to \infty$, $\frac{1}{n^{3/2}} \to 0$, áp dụng giới hạn cơ bản $\lim_{u \to 0} \frac{\tan u}{u} = 1$, ta có:

  $$\lim_{n \to \infty} \frac{|c_n|^2}{\frac{1}{n^3}} = \lim_{n \to \infty} \left(\frac{\tan\left(\frac{1}{n^{3/2}}\right)}{\frac{1}{n^{3/2}}}\right)^2 = 1^2 = 1.$$

  Vì chuỗi Riemann $\sum_{n=1}^{\infty} \frac{1}{n^3}$ hội tụ (số mũ $3 > 1$), theo tiêu chuẩn so sánh dạng giới hạn cho chuỗi số dương, chuỗi $\sum_{n=1}^{\infty} \tan^2\left(\frac{1}{n^{3/2}}\right)$ hội tụ.

  Do đó chuỗi $\sum_{n=1}^{\infty} \tan\left(\frac{1}{n^{3/2}}\right) x_n$ **hội tụ** trong $H$.

- **b) Xét chuỗi $\sum_{n=1}^{\infty} \left(e^{\frac{1}{n}} - 1\right) x_n$:**

  Ở đây $c_n = e^{\frac{1}{n}} - 1 > 0$ với mọi $n \ge 1$.

  Khi $n \to \infty$, $\frac{1}{n} \to 0$, áp dụng giới hạn cơ bản $\lim_{u \to 0} \frac{e^u - 1}{u} = 1$, ta có:

  $$\lim_{n \to \infty} \frac{|c_n|^2}{\frac{1}{n^2}} = \lim_{n \to \infty} \left(\frac{e^{\frac{1}{n}} - 1}{\frac{1}{n}}\right)^2 = 1^2 = 1.$$

  Vì chuỗi Riemann $\sum_{n=1}^{\infty} \frac{1}{n^2}$ hội tụ (số mũ $2 > 1$), theo tiêu chuẩn so sánh dạng giới hạn cho chuỗi số dương, chuỗi $\sum_{n=1}^{\infty} \left(e^{\frac{1}{n}} - 1\right)^2$ hội tụ.

  Do đó chuỗi $\sum_{n=1}^{\infty} \left(e^{\frac{1}{n}} - 1\right) x_n$ **hội tụ** trong $H$.

---

**2. Ánh xạ tuyến tính rưỡi liên tục $B : H \times H \to \mathbb{C}$:**

Theo quy ước chuẩn trong không gian Hilbert phức $H$, tích vô hướng $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai; phù hợp với đẳng thức $B(x, y) = \langle Tx, y \rangle$, ánh xạ tuyến tính rưỡi $B$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai:

$$B(\alpha_1 x_1 + \alpha_2 x_2, y) = \alpha_1 B(x_1, y) + \alpha_2 B(x_2, y), \qquad B(x, \beta_1 y_1 + \beta_2 y_2) = \overline{\beta_1} B(x, y_1) + \overline{\beta_2} B(x, y_2)$$

với mọi $x, x_1, x_2, y, y_1, y_2 \in H$ và $\alpha_1, \alpha_2, \beta_1, \beta_2 \in \mathbb{C}$.

- **(a) Chứng minh tồn tại $M > 0$ sao cho $|B(x, y)| \le M\|x\|\|y\|$ với mọi $x, y \in H$:**

  Giả sử phản chứng rằng không tồn tại hằng số $M > 0$ như vậy. Khi đó với mỗi $n \in \mathbb{N}$ ($n \ge 1$), tồn tại các phần tử $x_n, y_n \in H$ sao cho:

  $$|B(x_n, y_n)| > n \|x_n\| \|y_n\|.$$

  Vì $|B(x_n, y_n)| > n\|x_n\|\|y_n\| \ge 0$ nên $B(x_n, y_n) \neq 0$. Nếu $x_n = 0$ thì $B(0, y_n) = 0$ (vì $B(\cdot, y_n)$ tuyến tính), và nếu $y_n = 0$ thì $B(x_n, 0) = 0$ (vì $B(x_n, \cdot)$ phản tuyến tính), đều vô lý. Suy ra $x_n \neq 0$ và $y_n \neq 0$ với mọi $n \ge 1$.

  Đặt:

  $$u_n = \frac{x_n}{\sqrt{n}\|x_n\|}, \qquad v_n = \frac{y_n}{\sqrt{n}\|y_n\|}.$$

  Khi đó $\|u_n\| = \frac{1}{\sqrt{n}} \to 0$ và $\|v_n\| = \frac{1}{\sqrt{n}} \to 0$ khi $n \to \infty$, tức là $(u_n, v_n) \to (0, 0)$ trong $H \times H$.

  Mặt khác, sử dụng tính tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai của $B$:

  $$|B(u_n, v_n)| = \left|\frac{1}{\sqrt{n}\|x_n\|} \cdot \overline{\left(\frac{1}{\sqrt{n}\|y_n\|}\right)} B(x_n, y_n)\right| = \frac{|B(x_n, y_n)|}{n \|x_n\| \|y_n\|} > 1 \quad (\forall n \ge 1).$$

  Điều này mâu thuẫn với tính liên tục của $B$ tại $(0, 0)$, vì $(u_n, v_n) \to (0, 0)$ phải suy ra $B(u_n, v_n) \to B(0, 0) = 0$.

  Vậy tồn tại hằng số $M > 0$ sao cho $|B(x, y)| \le M\|x\|\|y\|$ với mọi $x, y \in H$.

- **(b) Chứng minh tồn tại $T \in \mathcal{L}(H)$ sao cho $B(x, y) = \langle Tx, y \rangle$ với mọi $x, y \in H$:**

  Cố định $x \in H$. Xét phiếm hàm $f_x : H \to \mathbb{C}$ định nghĩa bởi:

  $$f_x(y) = \overline{B(x, y)} \quad (\forall y \in H).$$

  - *Kiểm tra $f_x$ tuyến tính:* Với mọi $y_1, y_2 \in H$ và $\beta_1, \beta_2 \in \mathbb{C}$:

    $$f_x(\beta_1 y_1 + \beta_2 y_2) = \overline{B(x, \beta_1 y_1 + \beta_2 y_2)} = \overline{\overline{\beta_1}B(x, y_1) + \overline{\beta_2}B(x, y_2)} = \beta_1 \overline{B(x, y_1)} + \beta_2 \overline{B(x, y_2)} = \beta_1 f_x(y_1) + \beta_2 f_x(y_2).$$

  - *Kiểm tra $f_x$ liên tục (bị chặn):* Theo kết quả phần (a), với mọi $y \in H$:

    $$|f_x(y)| = |B(x, y)| \le (M\|x\|)\|y\|.$$

    Do $M\|x\|$ là hằng số cố định (ứng với $x$ đang xét), $f_x$ là phiếm hàm tuyến tính liên tục trên $H$ ($f_x \in H'$).

  Theo Định lý biểu diễn Riesz trên không gian Hilbert phức $H$, tồn tại duy nhất một vector $z_x \in H$ sao cho:

  $$f_x(y) = \langle y, z_x \rangle \quad (\forall y \in H).$$

  Đặt ánh xạ $T : H \to H$ xác định bởi $Tx = z_x$ với mỗi $x \in H$. Khi đó, với mọi $x, y \in H$:

  $$B(x, y) = \overline{f_x(y)} = \overline{\langle y, Tx \rangle} = \langle Tx, y \rangle.$$

  Ta chứng minh $T \in \mathcal{L}(H)$:

  - *Tính tuyến tính của $T$:* Với mọi $x_1, x_2 \in H$, $\alpha_1, \alpha_2 \in \mathbb{C}$ và mọi $y \in H$, ta có:

    $$\langle T(\alpha_1 x_1 + \alpha_2 x_2), y \rangle = B(\alpha_1 x_1 + \alpha_2 x_2, y) = \alpha_1 B(x_1, y) + \alpha_2 B(x_2, y) = \alpha_1 \langle Tx_1, y \rangle + \alpha_2 \langle Tx_2, y \rangle = \langle \alpha_1 Tx_1 + \alpha_2 Tx_2, y \rangle.$$

    Suy ra $\langle T(\alpha_1 x_1 + \alpha_2 x_2) - (\alpha_1 Tx_1 + \alpha_2 Tx_2), y \rangle = 0$ với mọi $y \in H$. Chọn $y = T(\alpha_1 x_1 + \alpha_2 x_2) - (\alpha_1 Tx_1 + \alpha_2 Tx_2)$, ta được $\|y\|^2 = 0 \implies y = 0$, tức là $T(\alpha_1 x_1 + \alpha_2 x_2) = \alpha_1 Tx_1 + \alpha_2 Tx_2$.

  - *Tính bị chặn (liên tục) của $T$:* Với mọi $x \in H$, chọn $y = Tx$ trong hệ thức $\langle Tx, y \rangle = B(x, y)$ và áp dụng phần (a):

    $$\|Tx\|^2 = \langle Tx, Tx \rangle = B(x, Tx) \le |B(x, Tx)| \le M\|x\|\|Tx\|.$$

    Nếu $Tx = 0$ thì $\|Tx\| = 0 \le M\|x\|$. Nếu $Tx \neq 0$, chia cả hai vế cho $\|Tx\| > 0$ ta thu được $\|Tx\| \le M\|x\|$. Vậy $\|Tx\| \le M\|x\|$ với mọi $x \in H$, chứng tỏ $T$ là toán tử tuyến tính bị chặn (nên liên tục) với $\|T\| \le M$, hay $T \in \mathcal{L}(H)$.

---

**3. Phương trình tích phân trên $C[0, 1]$:**

- **Kiểm chứng tính đúng đắn của phát biểu nguyên văn:**
  Xét phát biểu nguyên văn trong tệp PDF do câu lạc bộ sinh viên đánh máy lại:

  $$x(t) - \int_0^1 k(t, s)x(s)\,ds = y(t),$$

  chỉ với giả thiết $k : [0, 1] \times [0, 1] \to \mathbb{R}$ liên tục (không có thêm giả thiết chặn chuẩn của $k$ và cận trên tích phân là $1$). **Phát biểu nguyên văn này không đúng trong trường hợp tổng quát.** Thật vậy, chọn $k(t, s) \equiv 1$ trên $[0, 1] \times [0, 1]$ (hiển nhiên là hàm liên tục):
  - Nếu chọn $y(t) \equiv 1 \in C[0, 1]$ và giả sử có nghiệm $x \in C[0, 1]$ thỏa mãn $x(t) - \int_0^1 x(s)\,ds = 1$ với mọi $t \in [0, 1]$, lấy tích phân hai vế theo $t$ trên $[0, 1]$ ta được $\int_0^1 x(t)\,dt - \int_0^1 x(s)\,ds = 1 \implies 0 = 1$ (vô lý, phương trình vô nghiệm).
  - Nếu chọn $y(t) \equiv 0 \in C[0, 1]$, mọi hàm hằng $x(t) \equiv c$ ($c \in \mathbb{R}$) đều thỏa mãn $c - \int_0^1 c\,ds = 0$ (phương trình có vô số nghiệm, không duy nhất).

  Dưới đây là lời giải đầy đủ cho cả hai phiên bản đề chuẩn xác thường gặp trong đề thi Giải tích hàm KSTN tương ứng với lỗi chép đề nói trên:

- **Trường hợp A — Đề thi gốc là phương trình tích phân Volterra (cận trên tích phân là $t$ thay cho $1$):**

  $$x(t) - \int_0^t k(t, s)x(s)\,ds = y(t), \quad t \in [0, 1],$$

  với $k : [0, 1] \times [0, 1] \to \mathbb{R}$ liên tục bất kỳ và $y \in C[0, 1]$.

  1. *Tính đầy của $C[0, 1]$:* Không gian $C[0, 1]$ trang bị chuẩn sup $\|x\|_\infty = \max_{t \in [0, 1]} |x(t)|$ (metric sinh bởi chuẩn $d(x_1, x_2) = \|x_1 - x_2\|_\infty$) là không gian metric đầy (không gian Banach).
  2. *Xác định ánh xạ $T : C[0, 1] \to C[0, 1]$:* Với mỗi $x \in C[0, 1]$, đặt:

     $$(Tx)(t) = y(t) + \int_0^t k(t, s)x(s)\,ds, \quad t \in [0, 1].$$

     Ta kiểm tra $Tx \in C[0, 1]$. Vì $k$ liên tục trên tập compact $[0, 1] \times [0, 1]$ nên $k$ bị chặn (tồn tại $M = \max_{(t, s) \in [0, 1]^2} |k(t, s)| < \infty$) và liên tục đều trên $[0, 1]^2$: với mọi $\varepsilon > 0$, tồn tại $\delta > 0$ sao cho nếu $|t_1 - t_2| < \delta$ thì $|k(t_1, s) - k(t_2, s)| < \frac{\varepsilon}{3(\|x\|_\infty + 1)}$ với mọi $s \in [0, 1]$. Đồng thời vì $y$ liên tục trên $[0, 1]$, có thể thu nhỏ $\delta > 0$ để $|y(t_1) - y(t_2)| < \frac{\varepsilon}{3}$ và $(M\|x\|_\infty + 1)\delta < \frac{\varepsilon}{3}$ khi $|t_1 - t_2| < \delta$. Khi đó, với $t_1, t_2 \in [0, 1]$ bất kỳ thỏa mãn $|t_1 - t_2| < \delta$ (không mất tính tổng quát giả sử $t_1 \le t_2$):

     $$\begin{aligned}
     |(Tx)(t_2) - (Tx)(t_1)| &\le |y(t_2) - y(t_1)| + \int_0^{t_1} |k(t_2, s) - k(t_1, s)|\,|x(s)|\,ds + \int_{t_1}^{t_2} |k(t_2, s)|\,|x(s)|\,ds \\
     &< \frac{\varepsilon}{3} + \frac{\varepsilon \|x\|_\infty}{3(\|x\|_\infty + 1)} + M\|x\|_\infty (t_2 - t_1) < \frac{\varepsilon}{3} + \frac{\varepsilon}{3} + \frac{\varepsilon}{3} = \varepsilon.
     \end{aligned}$$

     Do đó $Tx \in C[0, 1]$, tức là $T : C[0, 1] \to C[0, 1]$ xác định tốt.

  3. *Đánh giá phép lặp $T^n$:* Lấy tùy ý $x_1, x_2 \in C[0, 1]$. Ta chứng minh bằng quy nạp theo $n \ge 1$ rằng với mọi $t \in [0, 1]$:

     $$|(T^n x_1)(t) - (T^n x_2)(t)| \le \frac{M^n t^n}{n!} \|x_1 - x_2\|_\infty. \quad (*)$$

     - Với $n = 1$: với mọi $t \in [0, 1]$,

       $$|(Tx_1)(t) - (Tx_2)(t)| = \left|\int_0^t k(t, s)(x_1(s) - x_2(s))\,ds\right| \le \int_0^t |k(t, s)|\,|x_1(s) - x_2(s)|\,ds \le M \|x_1 - x_2\|_\infty t = \frac{M^1 t^1}{1!}\|x_1 - x_2\|_\infty.$$

     - Giả sử $(*)$ đúng đến $n = m \ge 1$. Khi đó với $n = m + 1$ và mọi $t \in [0, 1]$:

       $$\begin{aligned}
       |(T^{m+1} x_1)(t) - (T^{m+1} x_2)(t)| &= \left|\int_0^t k(t, s)\big((T^m x_1)(s) - (T^m x_2)(s)\big)\,ds\right| \\
       &\le \int_0^t M \cdot \frac{M^m s^m}{m!} \|x_1 - x_2\|_\infty\,ds \\
       &= \frac{M^{m+1}}{m!} \|x_1 - x_2\|_\infty \int_0^t s^m\,ds = \frac{M^{m+1} t^{m+1}}{(m+1)!} \|x_1 - x_2\|_\infty.
       \end{aligned}$$

     Vậy $(*)$ đúng với mọi $n \ge 1$. Lấy $\max_{t \in [0, 1]}$ hai vế của $(*)$, ta thu được:

     $$\|T^n x_1 - T^n x_2\|_\infty \le \frac{M^n}{n!} \|x_1 - x_2\|_\infty \quad (\forall n \ge 1).$$

  4. *Kết luận theo Định lý điểm bất động Banach cho $T^{n_0}$:* Vì $\lim_{n \to \infty} \frac{M^n}{n!} = 0$, tồn tại $n_0 \in \mathbb{N}$ ($n_0 \ge 1$) sao cho $\theta = \frac{M^{n_0}}{n_0!} < 1$. Khi đó $T^{n_0} : C[0, 1] \to C[0, 1]$ là một ánh xạ co với hệ số co $\theta \in [0, 1)$ trên không gian metric đầy $(C[0, 1], \|\cdot\|_\infty)$.

     Theo Định lý điểm bất động Banach, $T^{n_0}$ có duy nhất một điểm bất động $x^* \in C[0, 1]$, tức là $T^{n_0}(x^*) = x^*$. Khi đó:

     $$T^{n_0}(Tx^*) = T^{n_0+1}(x^*) = T(T^{n_0}(x^*)) = Tx^*,$$

     nên $Tx^*$ cũng là một điểm bất động của $T^{n_0}$. Từ tính duy nhất của điểm bất động của $T^{n_0}$, suy ra $Tx^* = x^*$, tức là $x^*$ là điểm bất động của $T$. Hơn nữa, nếu $x^{**} \in C[0, 1]$ là một điểm bất động bất kỳ của $T$ ($Tx^{**} = x^{**}$) thì $T^{n_0}(x^{**}) = x^{**}$, nên $x^{**} = x^*$. Vậy $T$ có điểm bất động duy nhất $x^* \in C[0, 1]$, nghĩa là phương trình tích phân Volterra có nghiệm duy nhất trong $C[0, 1]$.

- **Trường hợp B — Đề thi gốc là phương trình tích phân Fredholm với điều kiện co bổ sung ($\max_{t \in [0, 1]} \int_0^1 |k(t, s)|\,ds = q < 1$, nói riêng đúng khi $\max_{(t, s) \in [0, 1]^2} |k(t, s)| < 1$):**

  1. Không gian $(C[0, 1], \|\cdot\|_\infty)$ là không gian metric đầy.
  2. Xét ánh xạ $S : C[0, 1] \to C[0, 1]$ xác định bởi:

     $$(Sx)(t) = y(t) + \int_0^1 k(t, s)x(s)\,ds, \quad t \in [0, 1].$$

     Với $x \in C[0, 1]$, do $k$ liên tục đều trên tập compact $[0, 1] \times [0, 1]$ và $y$ liên tục trên $[0, 1]$, với mọi $\varepsilon > 0$ tồn tại $\delta > 0$ sao cho khi $|t_1 - t_2| < \delta$ thì $|y(t_1) - y(t_2)| < \frac{\varepsilon}{2}$ và $|k(t_1, s) - k(t_2, s)| < \frac{\varepsilon}{2(\|x\|_\infty + 1)}$ với mọi $s \in [0, 1]$. Khi đó:

     $$|(Sx)(t_1) - (Sx)(t_2)| \le |y(t_1) - y(t_2)| + \int_0^1 |k(t_1, s) - k(t_2, s)|\,|x(s)|\,ds < \frac{\varepsilon}{2} + \frac{\varepsilon \|x\|_\infty}{2(\|x\|_\infty + 1)} < \varepsilon.$$

     Suy ra $Sx \in C[0, 1]$, nên $S : C[0, 1] \to C[0, 1]$ xác định tốt.
  3. Kiểm tra tính co của $S$: với mọi $x_1, x_2 \in C[0, 1]$ và mọi $t \in [0, 1]$:

     $$|(Sx_1)(t) - (Sx_2)(t)| = \left|\int_0^1 k(t, s)\big(x_1(s) - x_2(s)\big)\,ds\right| \le \left(\int_0^1 |k(t, s)|\,ds\right) \|x_1 - x_2\|_\infty \le q \|x_1 - x_2\|_\infty.$$

     Lấy $\max_{t \in [0, 1]}$ hai vế, ta được:

     $$\|Sx_1 - Sx_2\|_\infty \le q \|x_1 - x_2\|_\infty \quad (\forall x_1, x_2 \in C[0, 1]).$$

     Vì $0 \le q < 1$, $S$ là ánh xạ co trên không gian metric đầy $(C[0, 1], \|\cdot\|_\infty)$. Theo Định lý điểm bất động Banach, tồn tại duy nhất $x \in C[0, 1]$ sao cho $Sx = x$, tức là phương trình đã cho có nghiệm duy nhất $x \in C[0, 1]$.
