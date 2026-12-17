# Đáp Án Chi Tiết — Kỳ 20151 (K59 KSTN) — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20151_K59_KSTN.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

### Câu 1

#### 1. Đề bài
1. Cho không gian metric $(E, d)$, cho $A$ là tập compact và $A \subset E$.
   - (a) Chứng minh rằng tập $A$ là tập hoàn toàn bị chặn.
   - (b) Chứng minh rằng $(A, d)$ là không gian tách được (khả ly).
2. Cho $X$ là không gian tuyến tính định chuẩn và $Y$ là không gian con của $X$. Chứng minh rằng nếu $Y$ là tập mở thì $Y = X$.

#### 2. Kiến thức sử dụng
- **Định nghĩa tập compact (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 50 — Mục 38):** Tập con $A$ của không gian metric $(E, d)$ được gọi là *compact* nếu từ mọi dãy $\{x_n\}$ trong $A$ đều trích ra được một dãy con $\{x_{n_k}\}$ hội tụ đến một phần tử $x \in A$.
- **Định nghĩa tập hoàn toàn bị chặn (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 52 — Mục 40):** Tập $A$ được gọi là *hoàn toàn bị chặn* nếu với mọi $\varepsilon > 0$, tồn tại hữu hạn hình cầu mở $B_1, B_2, \dots, B_k$ có bán kính $\varepsilon$ sao cho $A \subset \bigcup_{i=1}^k B_i$.
- **Không gian metric khả ly / tách được (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 57 — Mục 44, 45):** Không gian metric $(A, d)$ được gọi là *tách được* (hay *khả ly*) nếu tồn tại một tập con không quá đếm được $D \subset A$ trù mật trong $(A, d)$ (tức là $\overline{D}^A = A$, hay mọi điểm $x \in A$ đều là điểm dính của $D$ trong $(A, d)$).
- **Không gian tuyến tính định chuẩn & tập mở (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 14; `Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 7–8 — Mục 9, 103, 104):** Không gian định chuẩn $(X, \|\cdot\|)$ trên trường vô hướng $\mathbb{K}$ ($\mathbb{R}$ hoặc $\mathbb{C}$) là không gian metric với metric sinh bởi chuẩn $d(x, y) = \|x - y\|$. Tập $Y \subset X$ là tập mở nếu với mọi $y \in Y$, tồn tại $r > 0$ sao cho hình cầu mở $B(y, r) = \{z \in X \mid \|z - y\| < r\} \subset Y$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1(a):** Sử dụng phương pháp phản chứng theo đúng chứng minh Đặc trưng Hausdorff trên bài giảng (`Tuan_1-5`, tr. 54). Nếu $A$ không hoàn toàn bị chặn thì tồn tại $\varepsilon > 0$ để không có họ hữu hạn hình cầu bán kính $\varepsilon$ nào phủ được $A$. Bằng quy nạp, chọn được một dãy điểm $\{x_n\} \subset A$ mà khoảng cách giữa hai phần tử bất kỳ khác chỉ số đều $\ge \varepsilon$, dẫn tới mọi dãy con của nó đều không là dãy Cauchy và không thể hội tụ, trái với tính compact của $A$. Chú ý trình bày sao cho **các tâm hình cầu được chọn nằm trong chính $A$** để dùng trực tiếp cho ý 1(b), và xét riêng trường hợp tầm thường $A = \emptyset$.
- **Với ý 1(b):** Từ ý 1(a), ứng với mỗi $\varepsilon = \frac{1}{n}$ ($n \in \mathbb{N}^*$), phủ $A$ bởi hữu hạn hình cầu mở tâm $x_i^{(n)} \in A$ bán kính $\frac{1}{n}$. Hợp đếm được của các tập tâm hữu hạn đó lập thành tập $D \subset A$ không quá đếm được và trù mật trong $(A, d)$.
- **Với ý 2:** Vì $Y$ là không gian con nên $0 \in Y$. Tính mở của $Y$ tại $0$ cho một hình cầu mở $B(0, r) \subset Y$. Với mọi $x \in X \setminus \{0\}$, co $x$ bằng nhân tử thực dương $\frac{r}{2\|x\|}$ để đưa vào $B(0, r) \subset Y$, rồi nhân ngược lại bằng $\frac{2\|x\|}{r}$ dựa vào tính đóng của không gian con $Y$ đối với phép nhân vô hướng.

#### 4. Lời giải chuẩn tự luận

**1(a) Chứng minh $A$ là tập hoàn toàn bị chặn:**

- Nếu $A = \emptyset$ thì với mọi $\varepsilon > 0$, tập $A$ được phủ bởi họ rỗng (gồm $0$ hình cầu) bán kính $\varepsilon$, nên $A$ hoàn toàn bị chặn.
- Xét $A \neq \emptyset$. Giả sử phản chứng rằng $A$ không hoàn toàn bị chặn. Khi đó tồn tại $\varepsilon > 0$ sao cho $A$ không thể bị phủ bởi bất kỳ họ hữu hạn hình cầu mở bán kính $\varepsilon$ nào (nói riêng, không thể phủ bởi hữu hạn hình cầu mở bán kính $\varepsilon$ có tâm thuộc $A$).
  - Chọn điểm $x_1 \in A$. Vì $B(x_1, \varepsilon)$ không phủ hết $A$, nên tồn tại $x_2 \in A \setminus B(x_1, \varepsilon)$, tức là $d(x_1, x_2) \ge \varepsilon$.
  - Giả sử đã chọn được $n$ điểm $x_1, x_2, \dots, x_n \in A$. Vì hợp hữu hạn $\bigcup_{i=1}^{n} B(x_i, \varepsilon)$ không phủ hết $A$, nên tồn tại $x_{n+1} \in A \setminus \bigcup_{i=1}^{n} B(x_i, \varepsilon)$, suy ra:

    $$d(x_{n+1}, x_i) \ge \varepsilon, \quad \forall i \in \{1, 2, \dots, n\}.$$

  - Theo nguyên lý quy nạp, ta xây dựng được một dãy vô hạn $\{x_n\}_{n=1}^{\infty} \subset A$ thỏa mãn:

    $$d(x_m, x_n) \ge \varepsilon, \quad \forall m \neq n.$$

- Xét bất kỳ dãy con $\{x_{n_k}\}_{k=1}^{\infty}$ của $\{x_n\}$. Với mọi $k \neq l$, ta có $n_k \neq n_l$, nên $d(x_{n_k}, x_{n_l}) \ge \varepsilon$. Do đó $\{x_{n_k}\}$ không phải là dãy Cauchy trong $(E, d)$, suy ra $\{x_{n_k}\}$ không thể hội tụ.
- Điều này mâu thuẫn với giả thiết $A$ là tập compact (từ mọi dãy trong $A$ đều trích được dãy con hội tụ đến một điểm thuộc $A$).
- Vậy $A$ là tập hoàn toàn bị chặn; hơn nữa, với mọi $\varepsilon > 0$, tồn tại hữu hạn điểm $a_1, a_2, \dots, a_k \in A$ sao cho $A \subset \bigcup_{i=1}^{k} B(a_i, \varepsilon)$.

**1(b) Chứng minh $(A, d)$ là không gian tách được (khả ly):**

- Nếu $A = \emptyset$, tập con $\emptyset \subset A$ là hữu hạn (không quá đếm được) và trù mật trong $A$ một cách rỗng, nên $(A, d)$ tách được.
- Xét $A \neq \emptyset$. Trên không gian metric con $(A, d)$, hình cầu mở tâm $a \in A$ bán kính $r > 0$ là $B_A(a, r) = B(a, r) \cap A = \{x \in A \mid d(a, x) < r\}$.
- Theo kết quả vừa chứng minh ở ý (a), với mỗi $n \in \mathbb{N}^* = \{1, 2, 3, \dots\}$, ứng với $\varepsilon = \frac{1}{n}$, tồn tại một tập hữu hạn khác rỗng:

  $$F_n = \left\{x_1^{(n)}, x_2^{(n)}, \dots, x_{k_n}^{(n)}\right\} \subset A$$

  sao cho:

  $$A = \bigcup_{i=1}^{k_n} B_A\left(x_i^{(n)}, \frac{1}{n}\right).$$

- Đặt $D = \bigcup_{n=1}^{\infty} F_n \subset A$. Vì mỗi $F_n$ là tập hữu hạn nên $D$ là hợp đếm được của các tập hữu hạn, do đó $D$ là tập hợp không quá đếm được (hữu hạn hoặc đếm được).
- Ta chứng minh $D$ trù mật trong không gian metric $(A, d)$:
  - Lấy bất kỳ $x \in A$ và bán kính $r > 0$ tùy ý. Chọn $n \in \mathbb{N}^*$ sao cho $\frac{1}{n} < r$.
  - Vì $x \in A = \bigcup_{i=1}^{k_n} B_A\left(x_i^{(n)}, \frac{1}{n}\right)$, tồn tại chỉ số $i \in \{1, \dots, k_n\}$ sao cho $x \in B_A\left(x_i^{(n)}, \frac{1}{n}\right)$.
  - Khi đó $x_i^{(n)} \in F_n \subset D$ và:

    $$d\left(x, x_i^{(n)}\right) < \frac{1}{n} < r \implies x_i^{(n)} \in B_A(x, r) \cap D.$$

  - Như vậy $B_A(x, r) \cap D \neq \emptyset$ với mọi $r > 0$, suy ra $x$ là điểm dính của $D$ trong $(A, d)$. Do $x \in A$ tùy ý, ta có $\overline{D}^A = A$.
- Vậy $(A, d)$ có một tập con không quá đếm được trù mật trong $A$, nên $(A, d)$ là không gian tách được (khả ly).

**2. Chứng minh không gian con mở $Y$ của không gian định chuẩn $X$ thỏa mãn $Y = X$:**

- Giả sử $X$ là không gian tuyến tính định chuẩn trên trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{K} = \mathbb{C}$).
- Vì $Y$ là không gian tuyến tính con của $X$ nên phần tử không $0 \in Y$.
- Vì $Y$ là tập mở trong $X$ và $0 \in Y$, tồn tại bán kính $r > 0$ sao cho hình cầu mở tâm $0$ bán kính $r$ nằm trọn trong $Y$:

  $$B(0, r) = \{z \in X \mid \|z\| < r\} \subset Y.$$

- Ta chứng minh $X \subset Y$: lấy bất kỳ $x \in X$.
  - Nếu $x = 0$ thì $x \in Y$.
  - Nếu $x \neq 0$ thì $\|x\| > 0$. Đặt $\lambda = \frac{r}{2\|x\|} > 0$ (thuộc $\mathbb{R} \subset \mathbb{K}$) và xét vector $z = \lambda x \in X$. Ta có:

    $$\|z\| = \|\lambda x\| = |\lambda| \|x\| = \frac{r}{2\|x\|} \cdot \|x\| = \frac{r}{2} < r.$$

    Do đó $z \in B(0, r) \subset Y$.
  - Vì $Y$ là không gian tuyến tính con của $X$, $z \in Y$ và $\lambda^{-1} = \frac{2\|x\|}{r} \in \mathbb{K}$, nên:

    $$x = \frac{2\|x\|}{r} z \in Y.$$

- Suy ra $X \subset Y$. Kết hợp với giả thiết $Y \subset X$, ta kết luận $Y = X$.

---

### Câu 2

#### 1. Đề bài
1. Cho $X$ là không gian tuyến tính định chuẩn và $W$ là không gian con của $X$ và $\overline{W} \neq X$. Chứng minh rằng tồn tại phiếm hàm $f \in X'$ sao cho $f \neq 0$ và $W \subset \ker f$.
2. Cho $\mathcal{P}$ là không gian véc tơ tất cả các đa thức trên trường số thực và $\|\cdot\|$ là một chuẩn bất kỳ trên $\mathcal{P}$. Chứng minh rằng $(\mathcal{P}, \|\cdot\|)$ không phải là không gian Banach.
3. Cho $\{\alpha_n\}$ là dãy số phức. Chứng minh rằng nếu $\sum_{n=1}^{\infty} \alpha_n x_n$ là hội tụ với mọi $\{x_n\} \in l^1$ thì $\{\alpha_n\} \in l^{\infty}$.

#### 2. Kiến thức sử dụng
- **Không gian liên hợp & Định lý Hahn–Banach (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 34–35 — Mục 127, 128):** Không gian liên hợp $X'$ (hoặc $X^*$) gồm các phiếm hàm tuyến tính liên tục $f : X \to \mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{C}$). Theo Định lý Hahn–Banach, mọi phiếm hàm tuyến tính liên tục $g$ xác định trên một không gian con $M \subset X$ đều mở rộng được thành một phiếm hàm tuyến tính liên tục $f \in X'$ sao cho $f|_M = g$ và $\|f\|_{X'} = \|g\|_{M'}$.
- **Chuẩn tương đương trên không gian hữu hạn chiều (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 14 — Mục 110) và Nguyên lý Cantor (`Tuan_1-5_Khong_gian_metric.pdf`, tr. 40 — Mục 32):** Trên $\mathbb{R}^{n+1}$, mọi chuẩn đều tương đương nhau, kéo theo mọi không gian định chuẩn hữu hạn chiều đều đầy đủ và do đó là tập đóng trong không gian định chuẩn chứa nó. Nguyên lý Cantor khẳng định trong không gian metric đầy đủ, mọi dãy hình cầu đóng thắt dần đều có một điểm chung duy nhất (hệ quả là Định lý phạm trù Baire).
- **Không gian $l^1$, $l^\infty$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, tr. 15, 17–18 — Mục 111, 113) và Định lý Banach–Steinhaus (Nguyên lý bị chặn đều):** $l^1 = \{\{x_n\} \mid \sum_{n=1}^\infty |x_n| < \infty\}$ với chuẩn $\|x\|_1 = \sum_{n=1}^\infty |x_n|$ là không gian Banach; $l^\infty = \{\{a_n\} \mid \sup_{n \ge 1} |a_n| < \infty\}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:** Vì $\overline{W} \neq X$, chọn một điểm $x_0 \in X \setminus \overline{W}$. Trước hết kiểm tra $\overline{W}$ là không gian con đóng của $X$ và khoảng cách $d = d(x_0, \overline{W}) > 0$. Trên không gian con $M = \overline{W} \oplus \mathbb{K} x_0$, định nghĩa phiếm hàm $g(w + \alpha x_0) = \alpha$, chứng minh $g$ xác định tốt, tuyến tính và bị chặn bởi $\frac{1}{d}$, sau đó dùng Định lý Hahn–Banach mở rộng $g$ lên $f \in X'$. Lưu ý đọc kỹ đề bài: giả thiết là $\overline{W} \neq X$ (nếu chỉ có $W \neq X$ mà $W$ trù mật thì kết luận sẽ sai!).
- **Với ý 2:** Viết $\mathcal{P} = \bigcup_{n=0}^{\infty} \mathcal{P}_n$, trong đó $\mathcal{P}_n = \operatorname{span}\{1, t, \dots, t^n\}$ là không gian con $n + 1$ chiều các đa thức bậc không quá $n$ (và đa thức $0$). Chứng minh chặt chẽ hai tính chất của $\mathcal{P}_n$ dưới chuẩn bất kỳ $\|\cdot\|$: (i) $\mathcal{P}_n$ đóng trong $\mathcal{P}$ (nhờ tương đương chuẩn trên $\mathbb{R}^{n+1}$), và (ii) $\operatorname{int}(\mathcal{P}_n) = \emptyset$ (dựa vào ý Câu 1.2 vì $\mathcal{P}_n \subsetneq \mathcal{P}$). Sau đó chứng minh phản chứng bằng cách xây dựng dãy hình cầu đóng thắt dần tránh lần lượt các $\mathcal{P}_n$ rồi áp dụng Nguyên lý Cantor (tức chứng minh trực tiếp Định lý phạm trù Baire cho tình huống này).
- **Với ý 3:** Có hai hướng xử lý đều chuẩn mực và đầy đủ:
  - *Cách 1 (trực tiếp bằng phản chứng):* Nếu $\{\alpha_n\} \notin l^\infty$ thì $\sup_{n \ge 1} |\alpha_n| = +\infty$, trích dãy chỉ số tăng ngặt $n_k$ sao cho $|\alpha_{n_k}| \ge k^2$ và chọn $x_{n_k} = \frac{1}{k^2}$ (với các chỉ số khác bằng $0$) để thu được $x \in l^1$ mà $\alpha_n x_n \not\to 0$, mâu thuẫn. Cách này hoàn toàn tự chứa, đúng cho cả $l^1$ thực lẫn phức.
  - *Cách 2 (Định lý Banach–Steinhaus):* Xét dãy phiếm hàm tổng riêng $f_N(x) = \sum_{n=1}^N \alpha_n x_n \in (l^1)'$, tính chính xác $\|f_N\| = \max_{1 \le n \le N} |\alpha_n|$ và áp dụng Nguyên lý bị chặn đều trên không gian Banach $l^1$.

#### 4. Lời giải chuẩn tự luận

**1. Chứng minh tồn tại $f \in X'$ sao cho $f \neq 0$ và $W \subset \ker f$:**

Giả sử $X$ là không gian tuyến tính định chuẩn trên trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ hoặc $\mathbb{K} = \mathbb{C}$).

- **Bước 1: Chứng minh $\overline{W}$ là không gian tuyến tính con đóng của $X$ và chọn $x_0 \notin \overline{W}$.**
  - Theo tính chất bao đóng trong không gian metric, $\overline{W}$ là tập đóng và $W \subset \overline{W}$.
  - Với mọi $u, v \in \overline{W}$ và $\lambda, \mu \in \mathbb{K}$, tồn tại hai dãy $\{u_n\}, \{v_n\} \subset W$ sao cho $u_n \to u$ và $v_n \to v$. Vì $W$ là không gian con nên $\lambda u_n + \mu v_n \in W$ với mọi $n$. Do phép toán tuyến tính liên tục trong không gian định chuẩn, $\lambda u_n + \mu v_n \to \lambda u + \mu v$, suy ra $\lambda u + \mu v \in \overline{W}$. Vậy $\overline{W}$ là không gian con đóng của $X$.
  - Vì $\overline{W} \neq X$ và $\overline{W} \subset X$, tồn tại phần tử $x_0 \in X \setminus \overline{W}$.
  - Vì $\overline{W}$ đóng nên phần bù $X \setminus \overline{W}$ là tập mở chứa $x_0$, do đó tồn tại $r > 0$ sao cho $B(x_0, r) \subset X \setminus \overline{W}$. Suy ra $\|x_0 - w\| \ge r$ với mọi $w \in \overline{W}$, dẫn tới:

    $$d := d(x_0, \overline{W}) = \inf_{w \in \overline{W}} \|x_0 - w\| \ge r > 0.$$

- **Bước 2: Xây dựng phiếm hàm tuyến tính liên tục $g$ trên không gian con $M = \overline{W} + \mathbb{K} x_0$.**
  - Xét không gian tuyến tính con $M = \{w + \alpha x_0 \mid w \in \overline{W}, \alpha \in \mathbb{K}\} \subset X$.
  - Biểu diễn mỗi $u \in M$ dưới dạng $u = w + \alpha x_0$ ($w \in \overline{W}, \alpha \in \mathbb{K}$) là duy nhất: nếu $w_1 + \alpha_1 x_0 = w_2 + \alpha_2 x_0$ với $w_1, w_2 \in \overline{W}$ và $\alpha_1 \neq \alpha_2$, thì $x_0 = \frac{w_2 - w_1}{\alpha_1 - \alpha_2} \in \overline{W}$, mâu thuẫn với $x_0 \notin \overline{W}$. Vậy $\alpha_1 = \alpha_2$ và $w_1 = w_2$.
  - Do đó, ánh xạ $g : M \to \mathbb{K}$ xác định bởi:

    $$g(w + \alpha x_0) = \alpha, \quad \forall w \in \overline{W}, \alpha \in \mathbb{K}$$

    là xác định tốt.
  - **Tính tuyến tính của $g$:** Với mọi $u_1 = w_1 + \alpha_1 x_0, u_2 = w_2 + \alpha_2 x_0 \in M$ và $\lambda, \mu \in \mathbb{K}$, ta có $\lambda w_1 + \mu w_2 \in \overline{W}$ và:

    $$g(\lambda u_1 + \mu u_2) = g\big((\lambda w_1 + \mu w_2) + (\lambda \alpha_1 + \mu \alpha_2) x_0\big) = \lambda \alpha_1 + \mu \alpha_2 = \lambda g(u_1) + \mu g(u_2).$$

  - **Tính bị chặn (liên tục) của $g$ trên $M$:** Lấy $u = w + \alpha x_0 \in M$:
    - Nếu $\alpha = 0$ thì $|g(u)| = 0 \le \frac{1}{d} \|u\|$.
    - Nếu $\alpha \neq 0$ thì $-\frac{w}{\alpha} \in \overline{W}$, nên:

      $$\|w + \alpha x_0\| = |\alpha| \left\|x_0 - \left(-\frac{w}{\alpha}\right)\right\| \ge |\alpha| \inf_{v \in \overline{W}} \|x_0 - v\| = |\alpha| d = d |g(w + \alpha x_0)|.$$

      Suy ra $|g(u)| \le \frac{1}{d} \|u\|$ với mọi $u \in M$.
  - Vậy $g \in M'$ (phiếm hàm tuyến tính liên tục trên $M$) với $\|g\|_{M'} \le \frac{1}{d}$.

- **Bước 3: Mở rộng lên $X$ bằng Định lý Hahn–Banach.**
  - Áp dụng **Định lý Hahn–Banach**, tồn tại phiếm hàm tuyến tính liên tục $f \in X'$ mở rộng $g$ (tức $f(u) = g(u)$ với mọi $u \in M$ và $\|f\|_{X'} = \|g\|_{M'}$).
  - Kiểm tra điều kiện:
    - Tại $x_0 = 0 + 1 \cdot x_0 \in M$: $f(x_0) = g(x_0) = 1 \neq 0$, suy ra $f \neq 0$.
    - Với mọi $w \in W$, ta có $w \in \overline{W} \subset M$ nên $f(w) = g(w + 0 \cdot x_0) = 0$. Do đó $W \subset \ker f$.

**2. Chứng minh $(\mathcal{P}, \|\cdot\|)$ không phải là không gian Banach với mọi chuẩn $\|\cdot\|$:**

Với mỗi $n \in \mathbb{N} = \{0, 1, 2, \dots\}$, ký hiệu $\mathcal{P}_n = \operatorname{span}\{1, t, \dots, t^n\}$ là không gian con của $\mathcal{P}$ gồm đa thức $0$ và các đa thức có bậc không vượt quá $n$. Khi đó mỗi đa thức đều có bậc hữu hạn nên:

$$\mathcal{P} = \bigcup_{n=0}^{\infty} \mathcal{P}_n.$$

- **Bước 1: Chứng minh mỗi $\mathcal{P}_n$ là tập đóng trong $(\mathcal{P}, \|\cdot\|)$.**
  - Xét song ánh tuyến tính $\Phi_n : \mathbb{R}^{n+1} \to \mathcal{P}_n$ cho bởi $\Phi_n(c_0, c_1, \dots, c_n) = \sum_{k=0}^{n} c_k t^k$.
  - Trên $\mathbb{R}^{n+1}$, ánh xạ $\|c\|_n := \|\Phi_n(c)\|$ ($c \in \mathbb{R}^{n+1}$) là một chuẩn trên $\mathbb{R}^{n+1}$ (vì $\|\cdot\|$ là chuẩn trên $\mathcal{P}$ và $\Phi_n$ là đơn ánh tuyến tính).
  - Theo định lý về chuẩn tương đương trên không gian hữu hạn chiều (`Tuan_9-11`, tr. 14), chuẩn $\|\cdot\|_n$ tương đương với chuẩn Euclid $\|\cdot\|_2$ trên $\mathbb{R}^{n+1}$, tức là tồn tại các hằng số $A_n, B_n > 0$ sao cho:

    $$A_n \|c\|_2 \le \|\Phi_n(c)\| \le B_n \|c\|_2, \quad \forall c \in \mathbb{R}^{n+1}.$$

  - Vì $(\mathbb{R}^{n+1}, \|\cdot\|_2)$ là không gian Banach (đầy đủ) nên $(\mathbb{R}^{n+1}, \|\cdot\|_n)$ cũng đầy đủ, kéo theo không gian con $(\mathcal{P}_n, \|\cdot\|)$ đẳng cự với nó cũng đầy đủ.
  - Bây giờ, nếu $\{p_k\}_{k=1}^{\infty} \subset \mathcal{P}_n$ hội tụ đến $p \in \mathcal{P}$ theo chuẩn $\|\cdot\|$, thì $\{p_k\}$ là dãy Cauchy trong $\mathcal{P}$, do đó là dãy Cauchy trong $(\mathcal{P}_n, \|\cdot\|)$. Vì $\mathcal{P}_n$ đầy đủ, tồn tại $q \in \mathcal{P}_n$ sao cho $p_k \to q$ trong $\mathcal{P}_n$, tức là $p_k \to q$ trong $\mathcal{P}$. Theo tính duy nhất của giới hạn trong không gian định chuẩn $\mathcal{P}$, ta có $p = q \in \mathcal{P}_n$. Vậy $\mathcal{P}_n$ là tập đóng trong $(\mathcal{P}, \|\cdot\|)$.

- **Bước 2: Chứng minh mỗi $\mathcal{P}_n$ có phần trong rỗng ($\operatorname{int}(\mathcal{P}_n) = \emptyset$).**
  - Giả sử phản chứng $\operatorname{int}(\mathcal{P}_n) \neq \emptyset$, tức là tồn tại $p_0 \in \mathcal{P}_n$ và $r > 0$ sao cho hình cầu mở $B(p_0, r) \subset \mathcal{P}_n$.
  - Khi đó với mọi $z \in B(0, r)$, ta có $\|(p_0 + z) - p_0\| = \|z\| < r$, nên $p_0 + z \in B(p_0, r) \subset \mathcal{P}_n$. Vì $\mathcal{P}_n$ là không gian con và $p_0 \in \mathcal{P}_n$, suy ra $z = (p_0 + z) - p_0 \in \mathcal{P}_n$, tức $B(0, r) \subset \mathcal{P}_n$.
  - Với mọi $p \in \mathcal{P} \setminus \{0\}$, ta có $\frac{r}{2\|p\|} p \in B(0, r) \subset \mathcal{P}_n$, suy ra $p = \frac{2\|p\|}{r} \left(\frac{r}{2\|p\|} p\right) \in \mathcal{P}_n$. Vậy $\mathcal{P}_n = \mathcal{P}$, mâu thuẫn vì đa thức $t^{n+1} \in \mathcal{P} \setminus \mathcal{P}_n$.
  - Do đó $\operatorname{int}(\mathcal{P}_n) = \emptyset$ với mọi $n \ge 0$.

- **Bước 3: Chứng minh phản chứng $(\mathcal{P}, \|\cdot\|)$ không đầy đủ (qua Nguyên lý Cantor / Định lý Baire).**
  - Giả sử phản chứng $(\mathcal{P}, \|\cdot\|)$ là không gian Banach, tức là một không gian metric đầy đủ với metric $d(p, q) = \|p - q\|$.
  - Với $n = 0$: vì $\mathcal{P}_0$ đóng và $\operatorname{int}(\mathcal{P}_0) = \emptyset$, tập $\mathcal{P} \setminus \mathcal{P}_0$ là tập mở khác rỗng. Chọn $p_0 \in \mathcal{P} \setminus \mathcal{P}_0$, tồn tại $r_0 \in (0, 1)$ sao cho hình cầu đóng $\overline{B}(p_0, r_0) \subset \mathcal{P} \setminus \mathcal{P}_0$, tức là $\overline{B}(p_0, r_0) \cap \mathcal{P}_0 = \emptyset$.
  - Giả sử ở bước $n \ge 0$ đã xây dựng được $p_n \in \mathcal{P}$ và $r_n \in \left(0, \frac{1}{n+1}\right)$ sao cho $\overline{B}(p_n, r_n) \cap \mathcal{P}_n = \emptyset$.
  - Do $\operatorname{int}(\mathcal{P}_{n+1}) = \emptyset$, hình cầu mở $B(p_n, r_n)$ không thể nằm trọn trong $\mathcal{P}_{n+1}$, nên tồn tại $p_{n+1} \in B(p_n, r_n) \setminus \mathcal{P}_{n+1}$.
  - Vì tập $B(p_n, r_n) \cap (\mathcal{P} \setminus \mathcal{P}_{n+1})$ là giao của hai tập mở nên là tập mở chứa $p_{n+1}$. Do đó tồn tại $r_{n+1} > 0$ đủ nhỏ thỏa mãn $r_{n+1} < \frac{1}{n+2}$ và:

    $$\overline{B}(p_{n+1}, r_{n+1}) \subset B(p_n, r_n) \setminus \mathcal{P}_{n+1} \subset \overline{B}(p_n, r_n).$$

    Khi đó $\overline{B}(p_{n+1}, r_{n+1}) \cap \mathcal{P}_{n+1} = \emptyset$.
  - Bằng quy nạp, ta thu được dãy hình cầu đóng thắt dần $\{\overline{B}(p_n, r_n)\}_{n=0}^{\infty}$ trong không gian đầy đủ $\mathcal{P}$ (vì $\overline{B}(p_{n+1}, r_{n+1}) \subset \overline{B}(p_n, r_n)$ và $0 < r_n < \frac{1}{n+1} \to 0$).
  - Theo **Nguyên lý Cantor** (`Tuan_1-5`, tr. 40), tồn tại phần tử chung $p^* \in \bigcap_{n=0}^{\infty} \overline{B}(p_n, r_n) \subset \mathcal{P}$.
  - Tuy nhiên, vì $\mathcal{P} = \bigcup_{n=0}^{\infty} \mathcal{P}_n$, phải tồn tại chỉ số $m \ge 0$ sao cho $p^* \in \mathcal{P}_m$. Điều này mâu thuẫn với $p^* \in \overline{B}(p_m, r_m)$ và $\overline{B}(p_m, r_m) \cap \mathcal{P}_m = \emptyset$.
- Vậy $(\mathcal{P}, \|\cdot\|)$ không phải là không gian Banach với bất kỳ chuẩn $\|\cdot\|$ nào.

**3. Chứng minh nếu $\sum_{n=1}^{\infty} \alpha_n x_n$ hội tụ với mọi $\{x_n\} \in l^1$ thì $\{\alpha_n\} \in l^{\infty}$:**

Ta trình bày hai cách chứng minh hoàn chỉnh.

**Cách 1 (Chứng minh trực tiếp bằng phản chứng):**

- Giả sử phản chứng rằng $\{\alpha_n\} \notin l^{\infty}$, tức là:

  $$\sup_{n \ge 1} |\alpha_n| = +\infty.$$

- Khi đó, với mọi số nguyên dương $N$, tập $\{|\alpha_n| \mid n > N\}$ vẫn không bị chặn trên (nếu bị chặn trên bởi $C$ thì toàn dãy bị chặn bởi $\max\{|\alpha_1|, \dots, |\alpha_N|, C\}$, vô lý).
- Do đó, ta có thể chọn bằng quy nạp một dãy chỉ số nguyên dương tăng ngặt $1 \le n_1 < n_2 < \dots < n_k < \dots$ sao cho:

  $$|\alpha_{n_k}| \ge k^2, \quad \forall k \ge 1.$$

- Xác định dãy $x = \{x_n\}_{n=1}^{\infty}$ như sau:

  $$x_n = \begin{cases} \dfrac{1}{k^2} & \text{nếu } n = n_k \text{ với một } k \ge 1, \\ 0 & \text{nếu } n \notin \{n_1, n_2, \dots\}. \end{cases}$$

- Kiểm tra $x \in l^1$: ta có

  $$\|x\|_1 = \sum_{n=1}^{\infty} |x_n| = \sum_{k=1}^{\infty} \frac{1}{k^2} < \infty$$

  (vì đây là chuỗi Riemann với số mũ $2 > 1$). Do đó $x = \{x_n\} \in l^1$.
- Tuy nhiên, xét số hạng tổng quát của chuỗi $\sum_{n=1}^{\infty} \alpha_n x_n$ tại các chỉ số $n = n_k$:

  $$|\alpha_{n_k} x_{n_k}| = \frac{|\alpha_{n_k}|}{k^2} \ge 1, \quad \forall k \ge 1.$$

  Suy ra $\lim_{n \to \infty} (\alpha_n x_n) \neq 0$, do đó chuỗi $\sum_{n=1}^{\infty} \alpha_n x_n$ phân kỳ. Điều này mâu thuẫn với giả thiết chuỗi hội tụ với mọi $\{x_n\} \in l^1$.
- Vậy $\{\alpha_n\} \in l^{\infty}$.

**Cách 2 (Áp dụng Định lý Banach–Steinhaus / Nguyên lý bị chặn đều):**

- Xét $l^1$ trên trường $\mathbb{C}$ với chuẩn $\|x\|_1 = \sum_{n=1}^{\infty} |x_n|$; đây là một không gian Banach phức.
- Với mỗi $N \in \mathbb{N}^*$, xét phiếm hàm $f_N : l^1 \to \mathbb{C}$ xác định bởi:

  $$f_N(x) = \sum_{n=1}^{N} \alpha_n x_n, \quad \forall x = \{x_n\}_{n=1}^{\infty} \in l^1.$$

- Kiểm tra $f_N \in (l^1)'$ và tính chuẩn $\|f_N\|$:
  - Với mọi $x, y \in l^1$ và $\lambda, \mu \in \mathbb{C}$, ta có:

    $$f_N(\lambda x + \mu y) = \sum_{n=1}^{N} \alpha_n (\lambda x_n + \mu y_n) = \lambda \sum_{n=1}^{N} \alpha_n x_n + \mu \sum_{n=1}^{N} \alpha_n y_n = \lambda f_N(x) + \mu f_N(y),$$

    nên $f_N$ tuyến tính.
  - Đặt $M_N = \max_{1 \le n \le N} |\alpha_n|$. Với mọi $x \in l^1$:

    $$|f_N(x)| = \left|\sum_{n=1}^{N} \alpha_n x_n\right| \le \sum_{n=1}^{N} |\alpha_n| |x_n| \le M_N \sum_{n=1}^{N} |x_n| \le M_N \|x\|_1.$$

    Suy ra $f_N$ bị chặn (do đó liên tục), và $\|f_N\| \le M_N$.
  - Chọn chỉ số $k \in \{1, \dots, N\}$ sao cho $|\alpha_k| = M_N$ và xét vector đơn vị chuẩn $e_k = (0, \dots, 0, 1, 0, \dots) \in l^1$ (có số $1$ ở tọa độ thứ $k$ và $0$ ở các tọa độ khác). Khi đó $\|e_k\|_1 = 1$ và $|f_N(e_k)| = |\alpha_k| = M_N$, nên $\|f_N\| \ge \frac{|f_N(e_k)|}{\|e_k\|_1} = M_N$.
  - Do đó $\|f_N\| = \max_{1 \le n \le N} |\alpha_n|$.
- Theo giả thiết, với mỗi $x \in l^1$ cố định, chuỗi $\sum_{n=1}^{\infty} \alpha_n x_n$ hội tụ, nghĩa là dãy số $\{f_N(x)\}_{N=1}^{\infty}$ hội tụ trong $\mathbb{C}$ nên bị chặn:

  $$\sup_{N \ge 1} |f_N(x)| < \infty, \quad \forall x \in l^1.$$

- Vì $l^1$ là không gian Banach và $\{f_N\}_{N=1}^{\infty} \subset (l^1)'$, áp dụng **Định lý Banach–Steinhaus (Nguyên lý bị chặn đều)**, tồn tại hằng số $M > 0$ sao cho:

  $$\sup_{N \ge 1} \|f_N\| \le M.$$

- Suy ra với mọi $n \ge 1$, ta có $|\alpha_n| \le \max_{1 \le k \le n} |\alpha_k| = \|f_n\| \le M$, nên $\sup_{n \ge 1} |\alpha_n| \le M < \infty$. Vậy $\{\alpha_n\} \in l^{\infty}$.

---

### Câu 3

#### 1. Đề bài
Cho không gian Hilbert $H$ với tích vô hướng $\langle \cdot, \cdot \rangle$.
1. Cho $\{u_n\}_{n=1}^{\infty}$ là dãy trực chuẩn trong $H$. Xét xem các chuỗi sau đây hội tụ hay phân kỳ:
   - a) $\sum_{n=1}^{\infty} \left(e^{\frac{1}{\sqrt{n}}} - 1\right) u_n$
   - b) $\sum_{n=1}^{\infty} \left(\frac{1}{\sqrt{n}} - \ln\left(1 + \frac{1}{\sqrt{n}}\right)\right) u_n$
2. Cho $\{e_n\}_{n=1}^{\infty}$ là cơ sở trực chuẩn của $H$. Cho $T \in \mathcal{L}(H)$. Chứng minh rằng nếu $T$ là toán tử compact thì $\lim_{n \to \infty} \|T e_n\| = 0$.
3. Cho $H = l^2$ với tích vô hướng thông thường $\langle \{x_j\}, \{y_j\} \rangle = \sum_{j=1}^{\infty} x_j \overline{y_j}$ và cho $T : l^2 \to l^2$ xác định bởi $T(\{x_1, x_2, x_3, x_4, \dots\}) = (\{x_1, -x_2, x_3, -x_4, \dots\})$. Hãy tính các giá trị riêng của $T$ và tính phổ $\sigma(T)$.

#### 2. Kiến thức sử dụng
- **Hệ trực chuẩn và điều kiện hội tụ chuỗi trực chuẩn (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 14, 16, 19):** Trong không gian Hilbert $H$ (trên $\mathbb{R}$ hoặc $\mathbb{C}$), với dãy trực chuẩn $\{u_n\}_{n=1}^{\infty}$ ($\langle u_i, u_j \rangle = \delta_{ij}$), chuỗi $\sum_{n=1}^{\infty} c_n u_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^{\infty} |c_n|^2 < \infty$.
- **Bất đẳng thức Bessel (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 16 — Mục 159):** Với mọi hệ trực chuẩn $\{e_n\}_{n=1}^{\infty}$ trong $H$ và mọi $x \in H$, ta có $\sum_{n=1}^{\infty} |\langle x, e_n \rangle|^2 \le \|x\|^2 < \infty$.
- **Toán tử liên hợp và toán tử compact (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 33, 41, 44 — Mục 169, 174, 176):** Với $T \in \mathcal{L}(H)$, tồn tại duy nhất toán tử liên hợp $T^* \in \mathcal{L}(H)$ thỏa mãn $\langle Tx, y \rangle = \langle x, T^* y \rangle$ với mọi $x, y \in H$. Toán tử tuyến tính $T : H \to H$ là *compact* nếu với mọi dãy bị chặn $\{x_n\} \subset H$, dãy $\{T x_n\}$ trích được một dãy con hội tụ (theo chuẩn) trong $H$.
- **Giá trị riêng và phổ của toán tử (`Tuan_12-15_Khong_gian_Hilbert.pdf`, tr. 38 — Mục 173):** Trên không gian Hilbert phức $H$ (do tích vô hướng trong ý 3 có liên hợp phức $\overline{y_j}$), số $\lambda \in \mathbb{C}$ là *giá trị riêng* của $T \in \mathcal{L}(H)$ nếu tồn tại $x \in H \setminus \{0\}$ sao cho $Tx = \lambda x$. *Phổ* $\sigma(T)$ là tập các $\lambda \in \mathbb{C}$ sao cho toán tử $T - \lambda I$ không có toán tử nghịch đảo liên tục trên toàn $H$ (tức không tồn tại $(T - \lambda I)^{-1} \in \mathcal{L}(H)$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Với ý 1:** Chứng minh ngắn gọn tiêu chuẩn $\sum c_n u_n$ hội tụ trong $H \iff \sum |c_n|^2 < \infty$ bằng dãy tổng riêng $S_N$ và tính đầy đủ của $H$. Sau đó xét từng chuỗi số $\sum |c_n|^2$ bằng khai triển tương đương khi $n \to \infty$ và tiêu chuẩn so sánh với chuỗi Riemann $\sum n^{-\alpha}$. Chú ý **tuyệt đối không** xét $\sum c_n$ mà phải xét $\sum |c_n|^2$ (vì $u_n$ trực chuẩn chứ không phải dãy đan dấu $(-1)^n$).
- **Với ý 2:** Trình bày phép chứng minh trực tiếp, hoàn toàn tự chứa bằng phản chứng: giả sử $\lim_{n \to \infty} \|T e_n\| \neq 0$, trích dãy con $\{e_{n_k}\}$ sao cho $\|T e_{n_k}\| \ge \varepsilon_0 > 0$. Vì $\{e_{n_k}\}$ bị chặn và $T$ compact nên trích tiếp dãy con $T e_{n_{k_j}} \to y \neq 0$. Dùng toán tử liên hợp $T^*$ và bất đẳng thức Bessel cho $T^* y$ để suy ra $\langle y, y \rangle = 0 \implies y = 0$, mâu thuẫn. (Có thể nêu thêm cách diễn giải bằng hội tụ yếu $e_n \rightharpoonup 0$ kết hợp định lý biến hội tụ yếu thành hội tụ mạnh).
- **Với ý 3:** Trước hết kiểm tra $T \in \mathcal{L}(l^2)$ với $l^2$ là không gian Hilbert phức. Giải phương trình $Tx = \lambda x$ theo từng tọa độ chẵn, lẻ để xác định toàn bộ giá trị riêng là $\{-1, 1\}$ (suy ra $\{-1, 1\} \subset \sigma(T)$). Với $\lambda \in \mathbb{C} \setminus \{-1, 1\}$, giải tường minh phương trình $(T - \lambda I)x = y$ cho mọi $y \in l^2$, chỉ ra nghiệm $x$ duy nhất thuộc $l^2$ và chứng minh toán tử ngược $(T - \lambda I)^{-1}$ bị chặn (liên tục) trên $l^2$, từ đó kết luận $\sigma(T) = \{-1, 1\}$.

#### 4. Lời giải chuẩn tự luận

**1. Xét sự hội tụ của hai chuỗi theo dãy trực chuẩn $\{u_n\}_{n=1}^{\infty}$:**

Trước hết, ta thiết lập tiêu chuẩn hội tụ cho chuỗi dạng $\sum_{n=1}^{\infty} c_n u_n$ với $c_n \in \mathbb{K}$ và $\{u_n\}_{n=1}^{\infty}$ trực chuẩn ($\langle u_i, u_j \rangle = \delta_{ij}$) trong không gian Hilbert $H$:

- Đặt dãy tổng riêng $S_N = \sum_{n=1}^{N} c_n u_n$. Với mọi $m > n \ge 1$, sử dụng tính trực chuẩn của $\{u_k\}$, ta có:

  $$\|S_m - S_n\|^2 = \left\langle \sum_{k=n+1}^{m} c_k u_k, \sum_{l=n+1}^{m} c_l u_l \right\rangle = \sum_{k=n+1}^{m} \sum_{l=n+1}^{m} c_k \overline{c_l} \langle u_k, u_l \rangle = \sum_{k=n+1}^{m} |c_k|^2.$$

- Do $H$ là không gian Hilbert (đầy đủ), chuỗi $\sum_{n=1}^{\infty} c_n u_n$ hội tụ trong $H$ khi và chỉ khi $\{S_N\}$ là dãy Cauchy trong $H$. Từ đẳng thức trên, điều này tương đương với dãy tổng riêng $\left\{\sum_{k=1}^{N} |c_k|^2\right\}_{N=1}^{\infty}$ là dãy Cauchy trong $\mathbb{R}$, tức là chuỗi số thực không âm $\sum_{n=1}^{\infty} |c_n|^2$ hội tụ.

Áp dụng tiêu chuẩn vừa chứng minh cho hai câu:

- **a) Xét chuỗi $\sum_{n=1}^{\infty} \left(e^{\frac{1}{\sqrt{n}}} - 1\right) u_n$:**
  - Đặt $a_n = e^{\frac{1}{\sqrt{n}}} - 1$. Vì $\frac{1}{\sqrt{n}} > 0$ với mọi $n \ge 1$, ta có $a_n > 0$.
  - Khi $n \to \infty$, ta có $t_n = \frac{1}{\sqrt{n}} \to 0^+$. Áp dụng giới hạn cơ bản $\lim_{t \to 0} \frac{e^t - 1}{t} = 1$, ta được:

    $$\lim_{n \to \infty} \frac{|a_n|^2}{\frac{1}{n}} = \lim_{n \to \infty} \left(\frac{e^{\frac{1}{\sqrt{n}}} - 1}{\frac{1}{\sqrt{n}}}\right)^2 = 1^2 = 1 \in (0, +\infty).$$

  - Vì chuỗi điều hòa $\sum_{n=1}^{\infty} \frac{1}{n}$ phân kỳ, theo tiêu chuẩn so sánh dạng giới hạn cho hai chuỗi số dương, chuỗi $\sum_{n=1}^{\infty} |a_n|^2$ **phân kỳ**.
  - Do đó, chuỗi $\sum_{n=1}^{\infty} \left(e^{\frac{1}{\sqrt{n}}} - 1\right) u_n$ **phân kỳ** trong $H$.

- **b) Xét chuỗi $\sum_{n=1}^{\infty} \left(\frac{1}{\sqrt{n}} - \ln\left(1 + \frac{1}{\sqrt{n}}\right)\right) u_n$:**
  - Đặt $b_n = \frac{1}{\sqrt{n}} - \ln\left(1 + \frac{1}{\sqrt{n}}\right)$. Với $t > 0$, ta có $\ln(1 + t) < t$, nên $b_n > 0$ với mọi $n \ge 1$.
  - Khi $n \to \infty$, $t_n = \frac{1}{\sqrt{n}} \to 0^+$. Áp dụng quy tắc L'Hôpital cho hàm $t \mapsto \frac{t - \ln(1 + t)}{t^2}$ khi $t \to 0^+$:

    $$\lim_{t \to 0^+} \frac{t - \ln(1 + t)}{t^2} = \lim_{t \to 0^+} \frac{1 - \frac{1}{1+t}}{2t} = \lim_{t \to 0^+} \frac{1}{2(1 + t)} = \frac{1}{2}.$$

  - Suy ra:

    $$\lim_{n \to \infty} \frac{|b_n|^2}{\frac{1}{n^2}} = \lim_{n \to \infty} \left(\frac{\frac{1}{\sqrt{n}} - \ln\left(1 + \frac{1}{\sqrt{n}}\right)}{\left(\frac{1}{\sqrt{n}}\right)^2}\right)^2 = \left(\frac{1}{2}\right)^2 = \frac{1}{4} \in (0, +\infty).$$

  - Vì chuỗi $\sum_{n=1}^{\infty} \frac{1}{n^2}$ hội tụ (chuỗi Riemann với $\alpha = 2 > 1$), theo tiêu chuẩn so sánh dạng giới hạn cho hai chuỗi số dương, chuỗi $\sum_{n=1}^{\infty} |b_n|^2$ **hội tụ**.
  - Do đó, chuỗi $\sum_{n=1}^{\infty} \left(\frac{1}{\sqrt{n}} - \ln\left(1 + \frac{1}{\sqrt{n}}\right)\right) u_n$ **hội tụ** trong $H$.

**2. Chứng minh $\lim_{n \to \infty} \|T e_n\| = 0$ khi $T \in \mathcal{L}(H)$ là toán tử compact:**

- Giả sử phản chứng rằng không có $\lim_{n \to \infty} \|T e_n\| = 0$. Khi đó, tồn tại hằng số $\varepsilon_0 > 0$ và một dãy chỉ số nguyên dương tăng ngặt $n_1 < n_2 < \dots < n_k < \dots$ sao cho:

  $$\|T e_{n_k}\| \ge \varepsilon_0, \quad \forall k \ge 1.$$

- Vì $\{e_n\}_{n=1}^{\infty}$ là hệ trực chuẩn nên $\|e_{n_k}\| = 1$ với mọi $k \ge 1$, tức là dãy $\{e_{n_k}\}_{k=1}^{\infty}$ bị chặn trong $H$.
- Do $T$ là toán tử compact, từ dãy ảnh $\{T e_{n_k}\}_{k=1}^{\infty}$ có thể trích ra một dãy con $\{T e_{n_{k_j}}\}_{j=1}^{\infty}$ hội tụ theo chuẩn đến một phần tử $y \in H$:

  $$\lim_{j \to \infty} \|T e_{n_{k_j}} - y\| = 0.$$

- Từ tính liên tục của chuẩn và bất đẳng thức $\|T e_{n_{k_j}}\| \ge \varepsilon_0$ với mọi $j \ge 1$, ta suy ra:

  $$\|y\| = \lim_{j \to \infty} \|T e_{n_{k_j}}\| \ge \varepsilon_0 > 0 \implies y \neq 0.$$

- Mặt khác, vì $T \in \mathcal{L}(H)$, tồn tại toán tử liên hợp $T^* \in \mathcal{L}(H)$ sao cho $\langle Tx, z \rangle = \langle x, T^* z \rangle$ với mọi $x, z \in H$. Khi đó với mọi $j \ge 1$:

  $$\langle T e_{n_{k_j}}, y \rangle = \langle e_{n_{k_j}}, T^* y \rangle.$$

- Áp dụng **Bất đẳng thức Bessel** cho phần tử $T^* y \in H$ đối với hệ trực chuẩn $\{e_n\}_{n=1}^{\infty}$:

  $$\sum_{n=1}^{\infty} |\langle T^* y, e_n \rangle|^2 \le \|T^* y\|^2 < \infty.$$

  Suy ra $\lim_{n \to \infty} |\langle e_n, T^* y \rangle| = \lim_{n \to \infty} |\langle T^* y, e_n \rangle| = 0$, và nói riêng $\lim_{j \to \infty} \langle e_{n_{k_j}}, T^* y \rangle = 0$.
- Vì $T e_{n_{k_j}} \to y$ trong $H$ và tích vô hướng liên tục theo từng biến, cho $j \to \infty$ trong đẳng thức $\langle T e_{n_{k_j}}, y \rangle = \langle e_{n_{k_j}}, T^* y \rangle$, ta thu được:

  $$\langle y, y \rangle = \lim_{j \to \infty} \langle T e_{n_{k_j}}, y \rangle = \lim_{j \to \infty} \langle e_{n_{k_j}}, T^* y \rangle = 0.$$

- Điều này dẫn đến $\|y\|^2 = 0 \implies y = 0$, mâu thuẫn với $\|y\| \ge \varepsilon_0 > 0$.
- Vậy $\lim_{n \to \infty} \|T e_n\| = 0$.

*(Ghi chú: Một cách diễn giải khác trực tiếp theo định lý trên bài giảng `Tuan_12-15`, tr. 44: Với mọi $f \in H'$, theo Định lý biểu diễn Riesz tồn tại $a \in H$ để $f(x) = \langle x, a \rangle$ — hoặc $\langle a, x \rangle$; theo bất đẳng thức Bessel thì $f(e_n) \to 0$, tức $e_n \rightharpoonup 0$ hội tụ yếu về $0$. Toán tử compact biến dãy hội tụ yếu thành dãy hội tụ mạnh, nên $T e_n \to 0$ theo chuẩn.)*

**3. Tính các giá trị riêng của $T$ và tính phổ $\sigma(T)$ trên $H = l^2$:**

- Không gian $H = l^2$ ở đây là không gian Hilbert phức (do biểu thức tích vô hướng chứa liên hợp phức $\overline{y_j}$):

  $$l^2 = \left\{x = \{x_j\}_{j=1}^{\infty} \subset \mathbb{C} \;\middle|\; \|x\|_2^2 = \sum_{j=1}^{\infty} |x_j|^2 < \infty\right\}.$$

- Trước hết kiểm tra $T \in \mathcal{L}(l^2)$:
  - $T$ tác động lên $x = \{x_j\}_{j=1}^{\infty}$ theo công thức $(Tx)_j = (-1)^{j-1} x_j$ với mọi $j \ge 1$.
  - $T$ rõ ràng tuyến tính: với mọi $x, y \in l^2$ và $\alpha, \beta \in \mathbb{C}$, tại tọa độ thứ $j$ ta có $(T(\alpha x + \beta y))_j = (-1)^{j-1}(\alpha x_j + \beta y_j) = \alpha (Tx)_j + \beta (Ty)_j$.
  - Với mọi $x \in l^2$: $\|Tx\|_2^2 = \sum_{j=1}^{\infty} |(-1)^{j-1} x_j|^2 = \sum_{j=1}^{\infty} |x_j|^2 = \|x\|_2^2 < \infty$, suy ra $Tx \in l^2$ và $\|Tx\|_2 = \|x\|_2$. Vậy $T \in \mathcal{L}(l^2)$ (với $\|T\| = 1$).

- **Tìm các giá trị riêng của $T$:**
  - Số $\lambda \in \mathbb{C}$ là giá trị riêng của $T$ khi và chỉ khi tồn tại $x = \{x_j\}_{j=1}^{\infty} \in l^2$, $x \neq 0$ sao cho $Tx = \lambda x$.
  - Phương trình $Tx = \lambda x$ tương đương theo từng tọa độ với:

    $$(-1)^{j-1} x_j = \lambda x_j, \quad \forall j \ge 1 \iff \begin{cases} (1 - \lambda) x_{2k-1} = 0, & \forall k \ge 1, \\ (-1 - \lambda) x_{2k} = 0, & \forall k \ge 1. \end{cases}$$

  - Xét các trường hợp của $\lambda \in \mathbb{C}$:
    - Nếu $\lambda \notin \{-1, 1\}$, thì $1 - \lambda \neq 0$ và $-1 - \lambda \neq 0$, suy ra $x_{2k-1} = 0$ và $x_{2k} = 0$ với mọi $k \ge 1$, tức là $x = 0$. Do đó không tồn tại vector riêng $x \neq 0$.
    - Nếu $\lambda = 1$, hệ trở thành $x_{2k} = 0$ với mọi $k \ge 1$. Lấy $e_1 = (1, 0, 0, 0, \dots) \in l^2 \setminus \{0\}$, ta có $T e_1 = (1, 0, 0, 0, \dots) = 1 \cdot e_1$. Vậy $\lambda = 1$ là giá trị riêng của $T$ (với không gian riêng $E_1 = \{x \in l^2 \mid x_{2k} = 0, \forall k \ge 1\}$).
    - Nếu $\lambda = -1$, hệ trở thành $x_{2k-1} = 0$ với mọi $k \ge 1$. Lấy $e_2 = (0, 1, 0, 0, \dots) \in l^2 \setminus \{0\}$, ta có $T e_2 = (0, -1, 0, 0, \dots) = (-1) \cdot e_2$. Vậy $\lambda = -1$ là giá trị riêng của $T$ (với không gian riêng $E_{-1} = \{x \in l^2 \mid x_{2k-1} = 0, \forall k \ge 1\}$).
  - Kết luận: Tập các giá trị riêng của $T$ là $\{-1, 1\}$.

- **Tính phổ $\sigma(T)$:**
  - Theo định nghĩa, $\sigma(T) = \{\lambda \in \mathbb{C} \mid T - \lambda I \text{ không khả nghịch liên tục trên } l^2\}$ (trong đó $I$ là toán tử đồng nhất trên $l^2$).
  - **Bước 1:** Vì $\lambda \in \{-1, 1\}$ là giá trị riêng của $T$ nên $\ker(T - \lambda I) \neq \{0\}$, suy ra $T - \lambda I$ không đơn ánh và do đó không khả nghịch. Vậy $\{-1, 1\} \subset \sigma(T)$.
  - **Bước 2:** Xét $\lambda \in \mathbb{C} \setminus \{-1, 1\}$. Khi đó $1 - \lambda \neq 0$ và $-1 - \lambda \neq 0$.
    - Lấy $y = \{y_j\}_{j=1}^{\infty} \in l^2$ bất kỳ. Phương trình $(T - \lambda I)x = y$ viết theo tọa độ là:

      $$\begin{cases}
      (1 - \lambda) x_{2k-1} = y_{2k-1}, & \forall k \ge 1, \\
      (-1 - \lambda) x_{2k} = y_{2k}, & \forall k \ge 1.
      \end{cases}$$

    - Phương trình này có nghiệm dãy **duy nhất**:

      $$x_{2k-1} = \frac{y_{2k-1}}{1 - \lambda}, \qquad x_{2k} = \frac{y_{2k}}{-1 - \lambda}, \quad \forall k \ge 1.$$

    - Đặt $M_\lambda = \max\left\{\dfrac{1}{|1 - \lambda|}, \dfrac{1}{|1 + \lambda|}\right\} \in (0, +\infty)$. Ta kiểm tra nghiệm $x = \{x_j\}$ thuộc $l^2$:

      $$\|x\|_2^2 = \sum_{k=1}^{\infty} \frac{|y_{2k-1}|^2}{|1 - \lambda|^2} + \sum_{k=1}^{\infty} \frac{|y_{2k}|^2}{|1 + \lambda|^2} \le M_\lambda^2 \left(\sum_{k=1}^{\infty} |y_{2k-1}|^2 + \sum_{k=1}^{\infty} |y_{2k}|^2\right) = M_\lambda^2 \|y\|_2^2 < \infty.$$

      Vậy $x \in l^2$, chứng tỏ $T - \lambda I : l^2 \to l^2$ là song ánh.
    - Toán tử nghịch đảo $R_\lambda = (T - \lambda I)^{-1} : l^2 \to l^2$ cho bởi $(R_\lambda y)_{2k-1} = \frac{y_{2k-1}}{1 - \lambda}$ và $(R_\lambda y)_{2k} = \frac{y_{2k}}{-1 - \lambda}$ là toán tử tuyến tính và thỏa mãn $\|R_\lambda y\|_2 \le M_\lambda \|y\|_2$ với mọi $y \in l^2$. Do đó $R_\lambda$ bị chặn, suy ra $R_\lambda = (T - \lambda I)^{-1} \in \mathcal{L}(l^2)$.
    - Điều này chứng tỏ $\lambda \notin \sigma(T)$ với mọi $\lambda \in \mathbb{C} \setminus \{-1, 1\}$.
  - Kết luận: Phổ của $T$ là $\sigma(T) = \{-1, 1\}$.
