# Đáp Án Chi Tiết — Kỳ 20231 — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20231.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề thi cuối kỳ — Kỳ 20231 (`GTH_CK_20231.pdf`)

### Câu 1 (2 điểm)

#### 1. Đề bài
Cho $A$ và $B$ là hai tập con của không gian metric $X$.

(a) Chứng minh rằng $\overline{A \cap B} \subseteq \overline{A} \cap \overline{B}$;

(b) Lấy một ví dụ cụ thể của $X, A, B$ sao cho $\overline{A \cap B} \neq \overline{A} \cap \overline{B}$.

#### 2. Kiến thức sử dụng
- **Hình cầu mở và điểm dính (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 7, 13–14):** Trong không gian metric $(X, d)$, hình cầu mở tâm $x$, bán kính $r > 0$ là $B(x, r) = \{y \in X \mid d(x, y) < r\}$. Điểm $x \in X$ là *điểm dính* của tập $E \subseteq X$ nếu với mọi $r > 0$ ta có $B(x, r) \cap E \neq \emptyset$ (tương đương: tồn tại dãy $\{x_n\} \subseteq E$ hội tụ đến $x$).
- **Bao đóng của tập hợp (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 16–17):** Bao đóng $\overline{E}$ của tập $E \subseteq X$ là tập hợp tất cả các điểm dính của $E$. Về mặt tôpô, $\overline{E}$ là tập đóng bé nhất chứa $E$.
- **Giao các tập đóng (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 11):** Giao của một họ bất kỳ các tập đóng trong không gian metric $X$ là một tập đóng.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Có hai cách chứng minh chuẩn theo bài giảng:
  - *Cách 1 (theo định nghĩa điểm dính):* Xét riêng trường hợp $\overline{A \cap B} = \emptyset$ (bao hàm thức đúng ngay) và trường hợp có phần tử $x \in \overline{A \cap B}$. Dùng điều kiện $B(x, r) \cap (A \cap B) \neq \emptyset$ với mọi $r > 0$ kết hợp với quan hệ tập hợp $A \cap B \subseteq A$ và $A \cap B \subseteq B$ để suy ra $x \in \overline{A}$ và $x \in \overline{B}$.
  - *Cách 2 (theo tính chất cực trị của bao đóng):* Chứng minh $\overline{A} \cap \overline{B}$ là một tập đóng chứa $A \cap B$, rồi dùng tính chất $\overline{A \cap B}$ là tập đóng bé nhất chứa $A \cap B$.
- **Ý (b):** Chọn hai tập mở rời nhau trong $X = \mathbb{R}$ (với metric thông thường $d(x, y) = |x - y|$) nhưng có chung một điểm biên, chẳng hạn $A = (0, 1)$ và $B = (1, 2)$. Khi đó giao bằng $\emptyset$ nên bao đóng của giao bằng $\emptyset$, còn hai bao đóng cắt nhau tại điểm biên chung $\{1\}$.
- **Lỗi hay bị trừ điểm:** Quên xét hoặc giải thích sơ sài trường hợp $A \cap B = \emptyset$; ở ý (b) chỉ kết luận $\overline{(0, 1)} = [0, 1]$ mà không chứng minh tại sao các điểm đầu mút thuộc bao đóng và không có điểm nào ngoài đoạn đó thuộc bao đóng.

#### 4. Lời giải chuẩn tự luận

**(a) Chứng minh $\overline{A \cap B} \subseteq \overline{A} \cap \overline{B}$:**

Nếu $\overline{A \cap B} = \emptyset$ thì $\overline{A \cap B} = \emptyset \subseteq \overline{A} \cap \overline{B}$ luôn đúng.

Xét trường hợp $\overline{A \cap B} \neq \emptyset$ và lấy $x \in \overline{A \cap B}$ bất kỳ. Theo định nghĩa bao đóng, $x$ là một điểm dính của $A \cap B$, tức là với mọi $r > 0$, ta có:

$$B(x, r) \cap (A \cap B) \neq \emptyset.$$

Vì $A \cap B \subseteq A$ và $A \cap B \subseteq B$, với mọi $r > 0$ ta đều có:

$$B(x, r) \cap (A \cap B) \subseteq B(x, r) \cap A \quad \text{và} \quad B(x, r) \cap (A \cap B) \subseteq B(x, r) \cap B.$$

Suy ra với mọi $r > 0$:

$$B(x, r) \cap A \neq \emptyset \quad \text{và} \quad B(x, r) \cap B \neq \emptyset.$$

Theo định nghĩa điểm dính, ta thu được $x \in \overline{A}$ và $x \in \overline{B}$, tức là $x \in \overline{A} \cap \overline{B}$. Vì $x \in \overline{A \cap B}$ được lấy tùy ý, ta kết luận:

$$\overline{A \cap B} \subseteq \overline{A} \cap \overline{B}.$$

*(Ghi chú — Cách chứng minh thứ hai bằng tính chất cực trị của bao đóng: Ta có $A \cap B \subseteq A \subseteq \overline{A}$ và $A \cap B \subseteq B \subseteq \overline{B}$, nên $A \cap B \subseteq \overline{A} \cap \overline{B}$. Mặt khác, $\overline{A}$ và $\overline{B}$ là các tập đóng trong $X$ nên giao $\overline{A} \cap \overline{B}$ cũng là tập đóng trong $X$. Vì $\overline{A \cap B}$ là tập đóng bé nhất chứa $A \cap B$, suy ra $\overline{A \cap B} \subseteq \overline{A} \cap \overline{B}$.)*

**(b) Ví dụ cụ thể sao cho $\overline{A \cap B} \neq \overline{A} \cap \overline{B}$:**

Xét không gian metric $X = \mathbb{R}$ với metric thông thường $d(x, y) = |x - y|$. Chọn hai tập con:

$$A = (0, 1), \quad B = (1, 2).$$

Ta tính cụ thể hai vế:

1. **Tính $\overline{A \cap B}$:** Vì không tồn tại số thực $x$ nào đồng thời thỏa mãn $0 < x < 1$ và $1 < x < 2$, nên $A \cap B = \emptyset$. Mọi điểm $x \in \mathbb{R}$ đều thỏa mãn $B(x, 1) \cap \emptyset = \emptyset$, do đó $\emptyset$ không có điểm dính nào, tức là:

   $$\overline{A \cap B} = \overline{\emptyset} = \emptyset.$$

2. **Tính $\overline{A}$:**
   - Phần bù $\mathbb{R} \setminus [0, 1] = (-\infty, 0) \cup (1, +\infty)$ là tập mở trong $\mathbb{R}$ (với mỗi $x < 0$ có $B(x, |x|) \subseteq (-\infty, 0)$, với mỗi $x > 1$ có $B(x, x - 1) \subseteq (1, +\infty)$), nên $[0, 1]$ là tập đóng trong $\mathbb{R}$ và $A = (0, 1) \subseteq [0, 1]$. Vì $\overline{A}$ là tập đóng bé nhất chứa $A$, ta có $\overline{A} \subseteq [0, 1]$.
   - Ngược lại, mọi điểm thuộc $A = (0, 1)$ đều thuộc $\overline{A}$. Với $x = 0$, xét dãy $x_n = \frac{1}{n + 1} \in (0, 1)$ ($n \ge 1$): ta có $\lim_{n \to \infty} |x_n - 0| = \lim_{n \to \infty} \frac{1}{n + 1} = 0$, nên $0 \in \overline{A}$. Với $x = 1$, xét dãy $y_n = 1 - \frac{1}{n + 1} \in (0, 1)$ ($n \ge 1$): ta có $\lim_{n \to \infty} |y_n - 1| = \lim_{n \to \infty} \frac{1}{n + 1} = 0$, nên $1 \in \overline{A}$. Do đó $[0, 1] \subseteq \overline{A}$.
   - Kết hợp hai chiều, ta được $\overline{A} = [0, 1]$.

3. **Tính $\overline{B}$:**
   - Phần bù $\mathbb{R} \setminus [1, 2] = (-\infty, 1) \cup (2, +\infty)$ là tập mở trong $\mathbb{R}$ (với $x < 1$ chọn bán kính $1 - x > 0$, với $x > 2$ chọn bán kính $x - 2 > 0$), nên $[1, 2]$ là tập đóng chứa $B = (1, 2)$, suy ra $\overline{B} \subseteq [1, 2]$.
   - Ngược lại, $B = (1, 2) \subseteq \overline{B}$. Dãy $u_n = 1 + \frac{1}{n + 1} \in (1, 2)$ ($n \ge 1$) hội tụ đến $1$, nên $1 \in \overline{B}$; dãy $v_n = 2 - \frac{1}{n + 1} \in (1, 2)$ ($n \ge 1$) hội tụ đến $2$, nên $2 \in \overline{B}$. Do đó $[1, 2] \subseteq \overline{B}$.
   - Kết hợp hai chiều, ta được $\overline{B} = [1, 2]$.

4. **So sánh hai vế:** Ta có:

   $$\overline{A} \cap \overline{B} = [0, 1] \cap [1, 2] = \{1\} \neq \emptyset = \overline{A \cap B}.$$

Vậy bộ $(X, A, B) = (\mathbb{R}, (0, 1), (1, 2))$ thỏa mãn yêu cầu bài toán. $\blacksquare$

---

### Câu 2 (2 điểm)

#### 1. Đề bài
(a) Cho $A$ là tập compact trong không gian metric $X$. Chứng minh rằng $A$ là tập hoàn toàn bị chặn;

(b) Xét không gian độ đo Lebesgue $(\mathbb{R}, \Sigma_L, \mu_L)$. Chứng minh rằng tập hợp $A = [-1, 4] \setminus \mathbb{Q}$ là đo được theo $\mu_L$ và tính $\mu_L(A)$.

#### 2. Kiến thức sử dụng
- **Tập compact và tập hoàn toàn bị chặn (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 38, 40, 42):**
  - Tập $A \subseteq X$ được gọi là *compact* nếu từ mọi dãy $\{x_n\}$ trong $A$ đều trích ra được một dãy con $\{x_{n_k}\}$ hội tụ đến một điểm $x \in A$.
  - Tập $A \subseteq X$ được gọi là *hoàn toàn bị chặn* nếu với mọi $\varepsilon > 0$, tồn tại hữu hạn hình cầu mở $B_1, B_2, \dots, B_k$ bán kính $\varepsilon$ sao cho $A \subseteq \bigcup_{i=1}^k B_i$.
- **Dãy Cauchy và dãy hội tụ (`Tuan_1-5_Khong_gian_metric.pdf`, mục 25–26):** Mọi dãy hội tụ trong không gian metric đều là dãy Cauchy.
- **Không gian độ đo Lebesgue $(\mathbb{R}, \Sigma_L, \mu_L)$ (`Tuan_6-8_Do_do_tich_phan.pdf`, Chương 2, mục 65–67, 71–75):**
  - $\Sigma_L$ là $\sigma$-đại số các tập đo được Lebesgue trên $\mathbb{R}$, chứa $\sigma$-đại số Borel $\mathcal{B}$ (nên chứa mọi đoạn, khoảng, tập đóng, tập mở, tập đơn tử trên $\mathbb{R}$).
  - $\Sigma_L$ đóng kín đối với phép hợp đếm được, phép giao và phép hiệu tập hợp.
  - Độ đo Lebesgue thỏa mãn $\mu_L([a, b]) = b - a$, $\mu_L(\{x\}) = 0$ với mọi $x \in \mathbb{R}$, tính $\sigma$-cộng tính, tính cộng tính hữu hạn và tính đơn điệu.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):** Dùng phương pháp chứng minh phản chứng đúng theo bài giảng (`Tuan_1-5_Khong_gian_metric.pdf`, trang 54). Nếu $A = \emptyset$ thì xét trực tiếp để tránh lỗi lấy phần tử $x_1 \in A$. Với $A \neq \emptyset$, giả sử tồn tại $\varepsilon > 0$ để $A$ không phủ được bởi hữu hạn hình cầu bán kính $\varepsilon$, rồi xây dựng quy nạp dãy $\{x_n\} \subseteq A$ thỏa mãn $d(x_m, x_n) \ge \varepsilon$ với mọi $m \neq n$. Từ đó chỉ ra mọi dãy con của $\{x_n\}$ đều không là dãy Cauchy nên không thể hội tụ, mâu thuẫn với giả thiết compact.
- **Ý (b):**
  - Tách $A = [-1, 4] \setminus \mathbb{Q}$. Chỉ rõ $[-1, 4] \in \Sigma_L$ và $\mathbb{Q} = \bigcup_{n=1}^\infty \{q_n\} \in \Sigma_L$, từ đó theo tiên đề $\sigma$-đại số suy ra $A \in \Sigma_L$.
  - Tính $\mu_L(\mathbb{Q}) = 0$ bằng tính $\sigma$-cộng tính trên tập đếm được, suy ra $\mu_L([-1, 4] \cap \mathbb{Q}) = 0$ theo tính đơn điệu, rồi dùng phân hoạch rời nhau $[-1, 4] = A \cup ([-1, 4] \cap \mathbb{Q})$ để tính $\mu_L(A) = \mu_L([-1, 4]) - 0 = 5$.
- **Lỗi hay bị trừ điểm:** Ở ý (a) quên xét $A = \emptyset$ hoặc kết luận vội vàng "$d(x_m, x_n) \ge \varepsilon$ nên dãy không hội tụ" mà không giải thích qua dãy con (bài toán compact đòi hỏi *mọi dãy con* đều không hội tụ); ở ý (b) quên chứng minh $\mathbb{Q}$ đo được hoặc viết trực tiếp $\mu_L(A) = \mu_L([-1, 4]) - \mu_L(\mathbb{Q})$ (sai vì $\mathbb{Q} \not\subseteq [-1, 4]$, phải lấy phần giao $[-1, 4] \cap \mathbb{Q}$!).

#### 4. Lời giải chuẩn tự luận

**(a) Chứng minh tập compact $A$ là tập hoàn toàn bị chặn:**

Xét không gian metric $(X, d)$ (theo định nghĩa $X \neq \emptyset$) và tập con compact $A \subseteq X$. Ta xét hai trường hợp:

- **Trường hợp 1: $A = \emptyset$.** Lấy một điểm $x_0 \in X$ bất kỳ. Với mọi $\varepsilon > 0$, ta có $\emptyset \subseteq B(x_0, \varepsilon)$, tức là $A$ được phủ bởi $1$ hình cầu mở bán kính $\varepsilon$. Vậy $A = \emptyset$ là tập hoàn toàn bị chặn.
- **Trường hợp 2: $A \neq \emptyset$.** Giả sử phản chứng rằng $A$ không phải là tập hoàn toàn bị chặn. Khi đó, theo phủ định của định nghĩa tập hoàn toàn bị chặn, tồn tại số thực $\varepsilon > 0$ sao cho $A$ không thể được phủ bởi bất kỳ họ hữu hạn hình cầu mở bán kính $\varepsilon$ nào trong $X$.

  Ta xây dựng một dãy điểm $\{x_n\}_{n=1}^\infty \subseteq A$ bằng quy nạp như sau:
  - Vì $A \neq \emptyset$, chọn một điểm $x_1 \in A$.
  - Vì $B(x_1, \varepsilon)$ là một hình cầu bán kính $\varepsilon$, nó không thể phủ hết $A$, tức là $A \setminus B(x_1, \varepsilon) \neq \emptyset$. Chọn $x_2 \in A \setminus B(x_1, \varepsilon)$.
  - Giả sử đã chọn được $n$ điểm $x_1, x_2, \dots, x_n \in A$ ($n \ge 1$). Vì hợp hữu hạn $\bigcup_{i=1}^n B(x_i, \varepsilon)$ không phủ được $A$, suy ra $A \setminus \bigcup_{i=1}^n B(x_i, \varepsilon) \neq \emptyset$. Chọn $x_{n+1} \in A \setminus \bigcup_{i=1}^n B(x_i, \varepsilon)$.

  Tiếp tục quá trình trên, ta thu được dãy vô hạn $\{x_n\}_{n=1}^\infty \subseteq A$. Với mọi $m > n \ge 1$, theo cách chọn $x_m \notin \bigcup_{i=1}^{m-1} B(x_i, \varepsilon)$, nên đặc biệt $x_m \notin B(x_n, \varepsilon)$, tức là $d(x_m, x_n) \ge \varepsilon$. Do tính đối xứng của metric $d$, ta có:

  $$d(x_m, x_n) \ge \varepsilon, \quad \forall m, n \in \mathbb{N}^*, \; m \neq n.$$

  Xét một dãy con $\{x_{n_k}\}_{k=1}^\infty$ bất kỳ của $\{x_n\}$ (với $n_1 < n_2 < \cdots$). Với mọi $k \neq l$, ta có $n_k \neq n_l$, suy ra:

  $$d(x_{n_k}, x_{n_l}) \ge \varepsilon.$$

  Điều này chứng tỏ $\{x_{n_k}\}_{k=1}^\infty$ không phải là dãy Cauchy trong $(X, d)$. Vì mọi dãy hội tụ trong không gian metric đều là dãy Cauchy, nên dãy con $\{x_{n_k}\}$ không thể hội tụ đến bất kỳ điểm nào trong $X$ (nói riêng không hội tụ đến điểm nào trong $A$).

  Như vậy, dãy $\{x_n\} \subseteq A$ không chứa bất kỳ dãy con hội tụ nào trong $A$, mâu thuẫn với giả thiết $A$ là tập compact. Do đó giả thiết phản chứng là sai, và ta kết luận $A$ là tập hoàn toàn bị chặn.

**(b) Chứng minh $A = [-1, 4] \setminus \mathbb{Q}$ đo được theo $\mu_L$ và tính $\mu_L(A)$:**

1. **Chứng minh $A \in \Sigma_L$ (đo được theo $\mu_L$):**
   - Đoạn $[-1, 4]$ là một tập đóng (và là một gian hữu hạn) trên $\mathbb{R}$, nên $[-1, 4]$ thuộc $\sigma$-đại số Borel $\mathcal{B} \subseteq \Sigma_L$. Do đó $[-1, 4] \in \Sigma_L$ và theo tính chất độ đo của gian trên $\mathbb{R}$:

     $$\mu_L([-1, 4]) = 4 - (-1) = 5.$$

   - Tập số hữu tỉ $\mathbb{Q}$ là tập hợp đếm được, nên có thể biểu diễn dưới dạng liệt kê $\mathbb{Q} = \{q_1, q_2, \dots, q_n, \dots\}$ với $q_i \neq q_j$ khi $i \neq j$. Với mỗi $n \ge 1$, tập đơn tử $\{q_n\} = [q_n, q_n]$ là tập đóng trong $\mathbb{R}$ nên $\{q_n\} \in \mathcal{B} \subseteq \Sigma_L$, đồng thời $\mu_L(\{q_n\}) = q_n - q_n = 0$.
   - Vì $\Sigma_L$ là một $\sigma$-đại số nên đóng kín đối với phép hợp đếm được, suy ra:

     $$\mathbb{Q} = \bigcup_{n=1}^\infty \{q_n\} \in \Sigma_L.$$

   - Vì $\Sigma_L$ đóng kín đối với phép hiệu hai tập hợp (do $E \setminus F = E \cap (\mathbb{R} \setminus F)$ và $\Sigma_L$ đóng với phần bù và phép giao), từ $[-1, 4] \in \Sigma_L$ và $\mathbb{Q} \in \Sigma_L$ ta suy ra:

     $$A = [-1, 4] \setminus \mathbb{Q} \in \Sigma_L.$$

   Vậy tập $A$ đo được theo độ đo Lebesgue $\mu_L$.

2. **Tính $\mu_L(A)$:**
   - Vì các tập đơn tử $\{q_n\}$ ($n \ge 1$) đôi một rời nhau và đều thuộc $\Sigma_L$, áp dụng tính $\sigma$-cộng tính của độ đo $\mu_L$ ta có:

     $$\mu_L(\mathbb{Q}) = \mu_L\left(\bigcup_{n=1}^\infty \{q_n\}\right) = \sum_{n=1}^\infty \mu_L(\{q_n\}) = \sum_{n=1}^\infty 0 = 0.$$

   - Đặt $B = [-1, 4] \cap \mathbb{Q}$. Vì $[-1, 4], \mathbb{Q} \in \Sigma_L$ nên $B \in \Sigma_L$. Hơn nữa $B \subseteq \mathbb{Q}$, nên theo tính không âm và tính đơn điệu của độ đo $\mu_L$:

     $$0 \le \mu_L(B) \le \mu_L(\mathbb{Q}) = 0 \implies \mu_L(B) = 0.$$

   - Ta có phân tích $[-1, 4] = ([-1, 4] \setminus \mathbb{Q}) \cup ([-1, 4] \cap \mathbb{Q}) = A \cup B$, trong đó $A, B \in \Sigma_L$ và $A \cap B = \emptyset$. Áp dụng tính cộng tính hữu hạn của độ đo $\mu_L$:

     $$\mu_L([-1, 4]) = \mu_L(A) + \mu_L(B) \implies 5 = \mu_L(A) + 0 \implies \mu_L(A) = 5.$$

Vậy $A = [-1, 4] \setminus \mathbb{Q}$ đo được theo $\mu_L$ và $\mu_L(A) = 5$. $\blacksquare$

---

### Câu 3 (2 điểm)

#### 1. Đề bài
Cho không gian định chuẩn $C[0, 1]$ gồm các hàm số liên tục trên đoạn $[0, 1]$ với chuẩn $\|f\|_\infty = \sup_{t \in [0, 1]} |f(t)|$. Xét ánh xạ $T : C[0, 1] \to \mathbb{R}$ xác định bởi $T(f) = f\left(\frac{1}{4}\right)$ với mọi $f \in C[0, 1]$.

(a) Chứng minh rằng $T$ là ánh xạ tuyến tính liên tục;

(b) Tính $\|T\|$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $C[0, 1]$ trên trường $\mathbb{R}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 105):** Không gian vector thực các hàm số thực liên tục trên $[0, 1]$ với chuẩn $\|f\|_\infty = \sup_{t \in [0, 1]} |f(t)|$ (ở đây do hàm liên tục trên đoạn đóng bị chặn $[0, 1]$ nên $\sup$ cũng là $\max$).
- **Ánh xạ tuyến tính và điều kiện liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, 6, Định lý 2, mục 114–117):**
  - Ánh xạ $T : X \to Y$ giữa hai không gian vector thực là tuyến tính nếu $T(f + g) = T(f) + T(g)$ và $T(\alpha f) = \alpha T(f)$ với mọi $f, g \in X$ và $\alpha \in \mathbb{R}$.
  - Toán tử tuyến tính $T : X \to Y$ liên tục khi và chỉ khi nó bị chặn, tức là tồn tại hằng số $K > 0$ sao cho $\|T(f)\|_Y \le K\|f\|_X$ với mọi $f \in X$.
- **Chuẩn của toán tử / phiếm hàm tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 7, Định lý 3, mục 118–119):**

  $$\|T\| = \inf\{K \ge 0 : |T(f)| \le K\|f\|_\infty, \; \forall f \in C[0, 1]\} = \sup_{f \neq 0} \frac{|T(f)|}{\|f\|_\infty}.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Xác định trường vô hướng:** Không gian đích của $T$ là $\mathbb{R}$, nên $C[0, 1]$ là không gian định chuẩn trên trường thực $\mathbb{R}$, và $T$ là một phiếm hàm tuyến tính trên $C[0, 1]$.
- **Ý (a):** Kiểm tra lần lượt hai điều kiện tuyến tính (cộng tính và thuần nhất), sau đó đánh giá $|T(f)| = |f(1/4)| \le \sup_{t \in [0, 1]} |f(t)| = \|f\|_\infty$ để suy ra $T$ bị chặn (hằng số $K = 1 > 0$), và kết luận $T$ liên tục theo định lý tương đương.
- **Ý (b):** Thực hiện đủ 2 chiều đánh giá chuẩn:
  1. Từ bất đẳng thức $|T(f)| \le 1 \cdot \|f\|_\infty$ ($\forall f \in C[0, 1]$) suy ra $\|T\| \le 1$.
  2. Chỉ ra cụ thể một hàm $f_0 \in C[0, 1] \setminus \{0\}$ đạt dấu bằng (chọn hàm hằng $f_0(t) = 1$) để suy ra $\|T\| \ge \frac{|T(f_0)|}{\|f_0\|_\infty} = 1$, rồi kết luận $\|T\| = 1$.
- **Lỗi hay bị trừ điểm:** Quên kiểm tra tính tuyến tính trước khi kết luận liên tục; hoặc từ $|T(f)| \le \|f\|_\infty$ kết luận ngay $\|T\| = 1$ mà không chỉ ra phần tử $f_0 \neq 0$ đạt dấu bằng.

#### 4. Lời giải chuẩn tự luận

Ở đây $C[0, 1]$ là không gian vector định chuẩn trên trường số thực $\mathbb{R}$ (vì ánh xạ nhận giá trị trong $\mathbb{R}$), với chuẩn trên không gian đích $\mathbb{R}$ là giá trị tuyệt đối $|\cdot|$.

**(a) Chứng minh $T$ là ánh xạ tuyến tính liên tục:**

1. **Chứng minh $T$ tuyến tính:** Lấy $f, g \in C[0, 1]$ và $\alpha \in \mathbb{R}$ bất kỳ. Vì $\frac{1}{4} \in [0, 1]$, ta có:
   - Tính cộng tính:

     $$T(f + g) = (f + g)\left(\frac{1}{4}\right) = f\left(\frac{1}{4}\right) + g\left(\frac{1}{4}\right) = T(f) + T(g).$$

   - Tính thuần nhất:

     $$T(\alpha f) = (\alpha f)\left(\frac{1}{4}\right) = \alpha \cdot f\left(\frac{1}{4}\right) = \alpha T(f).$$

   Vậy $T : C[0, 1] \to \mathbb{R}$ là ánh xạ tuyến tính (phiếm hàm tuyến tính).

2. **Chứng minh $T$ bị chặn và do đó liên tục:** Với mọi $f \in C[0, 1]$, vì $t_0 = \frac{1}{4} \in [0, 1]$ nên theo định nghĩa cận trên đúng:

   $$|T(f)| = \left|f\left(\frac{1}{4}\right)\right| \le \sup_{t \in [0, 1]} |f(t)| = 1 \cdot \|f\|_\infty.$$

   Như vậy tồn tại hằng số $K = 1 > 0$ sao cho $|T(f)| \le K \|f\|_\infty$ với mọi $f \in C[0, 1]$, tức là $T$ là ánh xạ tuyến tính bị chặn. Theo định lý về điều kiện liên tục của toán tử tuyến tính (toán tử tuyến tính liên tục khi và chỉ khi nó bị chặn), suy ra $T$ là ánh xạ tuyến tính liên tục trên $C[0, 1]$.

   *(Có thể kiểm tra trực tiếp theo dãy: nếu $f_n \to f$ trong $(C[0, 1], \|\cdot\|_\infty)$ thì $|T(f_n) - T(f)| = \left|f_n\left(\frac{1}{4}\right) - f\left(\frac{1}{4}\right)\right| \le \|f_n - f\|_\infty \to 0$ khi $n \to \infty$, nên $T(f_n) \to T(f)$).*

**(b) Tính $\|T\|$:**

- **Chiều đánh giá trên ($\|T\| \le 1$):** Theo câu (a), với mọi $f \in C[0, 1]$ ta có $|T(f)| \le 1 \cdot \|f\|_\infty$. Theo định nghĩa chuẩn của toán tử tuyến tính liên tục, ta suy ra:

  $$\|T\| \le 1.$$

- **Chiều đánh giá dưới ($\|T\| \ge 1$):** Xét hàm hằng $f_0 : [0, 1] \to \mathbb{R}$ xác định bởi:

  $$f_0(t) = 1, \quad \forall t \in [0, 1].$$

  Hàm $f_0$ liên tục trên $[0, 1]$ nên $f_0 \in C[0, 1]$, đồng thời $f_0 \neq 0$ (vì $f_0(0) = 1 \neq 0$). Ta có:

  $$\|f_0\|_\infty = \sup_{t \in [0, 1]} |f_0(t)| = 1, \quad |T(f_0)| = \left|f_0\left(\frac{1}{4}\right)\right| = |1| = 1.$$

  Áp dụng công thức supremum tính chuẩn toán tử:

  $$\|T\| = \sup_{f \in C[0, 1], \, f \neq 0} \frac{|T(f)|}{\|f\|_\infty} \ge \frac{|T(f_0)|}{\|f_0\|_\infty} = \frac{1}{1} = 1.$$

Từ hai bất đẳng thức $\|T\| \le 1$ và $\|T\| \ge 1$, ta kết luận:

$$\|T\| = 1.$$

Vậy $T$ là ánh xạ tuyến tính liên tục với chuẩn $\|T\| = 1$. $\blacksquare$

---

### Câu 4 (2 điểm)

#### 1. Đề bài
Cho không gian Hilbert $H$ và dãy trực chuẩn $\{e_n\}_{n=1}^\infty$. Xét sự hội tụ và phân kỳ của các chuỗi sau

(a) $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n}} e_n$;

(b) $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n^3}} e_n$.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert và hệ trực chuẩn (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 152–154, 158):** Không gian Hilbert $H$ (xét trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$; mặc định giáo trình HUST là $\mathbb{R}$) là không gian tiền Hilbert đầy đủ đối với chuẩn cảm sinh $\|x\| = \sqrt{\langle x, x \rangle}$. Dãy $\{e_n\}_{n=1}^\infty \subseteq H$ là dãy trực chuẩn nếu $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$ ($\|e_i\| = 1$ và $\langle e_i, e_j \rangle = 0$ khi $i \neq j$).
- **Sự hội tụ của chuỗi theo hệ trực chuẩn (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 159–162):** Trong không gian Hilbert $H$, với hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ và dãy vô hướng $\{c_n\}_{n=1}^\infty$, chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi chuỗi số $\sum_{n=1}^\infty |c_n|^2$ hội tụ.
- **Chuỗi số Riemann:** Chuỗi $\sum_{n=1}^\infty \frac{1}{n^p}$ hội tụ khi và chỉ khi $p > 1$, và phân kỳ khi $p \le 1$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Tránh bẫy kinh điển:** Không được nhầm sang điều kiện hội tụ của chuỗi số thực $\sum c_n$ (nếu nhầm $\sum c_n$ phân kỳ thì cả hai chuỗi đều phân kỳ là **sai hoàn toàn**, vì trong $H$ các vector $e_n$ trực chuẩn chứ không cùng phương $1$!). Phải xét tổng bình phương hệ số $\sum_{n=1}^\infty |c_n|^2$.
- **Lập luận chặt chẽ:** Thiết lập đẳng thức Pythagoras cho hiệu hai tổng riêng $\|S_M - S_N\|^2 = \sum_{n=N+1}^M |c_n|^2$ dựa vào tính trực chuẩn của $\{e_n\}$ và tính đầy đủ của không gian Hilbert $H$, từ đó chứng minh sự tương đương $\sum_{n=1}^\infty c_n e_n$ hội tụ $\iff \sum_{n=1}^\infty |c_n|^2 < \infty$, rồi áp dụng tách biệt cho từng ý (a) và (b).
- **Lỗi hay bị trừ điểm:** Nhìn nhầm bậc căn $\sqrt[4]{n}$ và $\sqrt[4]{n^3}$, hoặc quên nhắc đến tính đầy đủ của $H$ khi suy từ dãy Cauchy sang dãy hội tụ ở ý (b).

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$). Vì $\{e_n\}_{n=1}^\infty$ là dãy trực chuẩn trong $H$, ta có $\langle e_i, e_j \rangle = \delta_{ij}$ với mọi $i, j \ge 1$.

Trước hết, với một dãy hệ số thực $\{c_n\}_{n=1}^\infty \subseteq \mathbb{R}$ bất kỳ, xét chuỗi $\sum_{n=1}^\infty c_n e_n$ và dãy tổng riêng:

$$S_N = \sum_{n=1}^N c_n e_n, \quad N \ge 1.$$

Với mọi cặp chỉ số $M > N \ge 1$, sử dụng tính song tuyến tính (hoặc tuyến tính ở biến thứ nhất, phản tuyến tính ở biến thứ hai trong trường phức; ở đây $c_n \in \mathbb{R}$ nên $\overline{c_k} = c_k$) và tính trực chuẩn $\langle e_n, e_k \rangle = \delta_{nk}$, ta có:

$$\|S_M - S_N\|^2 = \left\| \sum_{n=N+1}^M c_n e_n \right\|^2 = \left\langle \sum_{n=N+1}^M c_n e_n, \sum_{k=N+1}^M c_k e_k \right\rangle = \sum_{n=N+1}^M \sum_{k=N+1}^M c_n c_k \langle e_n, e_k \rangle = \sum_{n=N+1}^M c_n^2.$$

Vì $H$ là không gian Hilbert nên $H$ đầy đủ; do đó $\{S_N\}$ hội tụ trong $H$ khi và chỉ khi $\{S_N\}$ là dãy Cauchy trong $H$, tức là khi và chỉ khi với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho $\sum_{n=N+1}^M c_n^2 < \varepsilon^2$ với mọi $M > N \ge N_0$. Theo tiêu chuẩn Cauchy cho chuỗi số thực, điều này tương đương với chuỗi số $\sum_{n=1}^\infty c_n^2$ hội tụ.

Áp dụng tiêu chuẩn trên cho từng chuỗi:

**(a) Xét chuỗi $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n}} e_n$:**

Ở đây $c_n = \dfrac{1}{\sqrt[4]{n}}$ với mọi $n \ge 1$. Gọi $S_N^{(a)} = \sum_{n=1}^N \frac{1}{\sqrt[4]{n}} e_n$ là tổng riêng thứ $N$. Với mọi $M > N \ge 1$, ta có:

$$\left\| S_M^{(a)} - S_N^{(a)} \right\|^2 = \sum_{n=N+1}^M \left(\frac{1}{\sqrt[4]{n}}\right)^2 = \sum_{n=N+1}^M \frac{1}{\sqrt{n}} = \sum_{n=N+1}^M \frac{1}{n^{1/2}}.$$

Xét chuỗi số thực $\sum_{n=1}^\infty \frac{1}{n^{1/2}}$. Đây là chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^p}$ với $p = \frac{1}{2} \le 1$, nên chuỗi số này phân kỳ. Do đó dãy tổng riêng $\left\{\sum_{n=1}^N \frac{1}{n^{1/2}}\right\}$ không phải là dãy Cauchy trong $\mathbb{R}$, suy ra tồn tại $\varepsilon_0 > 0$ sao cho với mọi $N_0 \in \mathbb{N}^*$, tồn tại $M > N \ge N_0$ thỏa mãn:

$$\left\| S_M^{(a)} - S_N^{(a)} \right\|^2 = \sum_{n=N+1}^M \frac{1}{n^{1/2}} \ge \varepsilon_0 \implies \left\| S_M^{(a)} - S_N^{(a)} \right\| \ge \sqrt{\varepsilon_0}.$$

Như vậy $\{S_N^{(a)}\}_{N=1}^\infty$ không phải là dãy Cauchy trong $H$, nên không thể hội tụ trong $H$. Vậy chuỗi $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n}} e_n$ **phân kỳ** trong $H$.

**(b) Xét chuỗi $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n^3}} e_n$:**

Ở đây $c_n = \dfrac{1}{\sqrt[4]{n^3}}$ với mọi $n \ge 1$. Gọi $S_N^{(b)} = \sum_{n=1}^N \frac{1}{\sqrt[4]{n^3}} e_n$ là tổng riêng thứ $N$. Với mọi $M > N \ge 1$, ta có:

$$\left\| S_M^{(b)} - S_N^{(b)} \right\|^2 = \sum_{n=N+1}^M \left(\frac{1}{\sqrt[4]{n^3}}\right)^2 = \sum_{n=N+1}^M \frac{1}{\sqrt{n^3}} = \sum_{n=N+1}^M \frac{1}{n^{3/2}}.$$

Xét chuỗi số thực $\sum_{n=1}^\infty \frac{1}{n^{3/2}}$. Đây là chuỗi Riemann $\sum_{n=1}^\infty \frac{1}{n^p}$ với $p = \frac{3}{2} > 1$, nên chuỗi số này hội tụ. Theo tiêu chuẩn Cauchy cho chuỗi số hội tụ, với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho với mọi $M > N \ge N_0$ ta có:

$$\sum_{n=N+1}^M \frac{1}{n^{3/2}} < \varepsilon^2 \implies \left\| S_M^{(b)} - S_N^{(b)} \right\| = \sqrt{\sum_{n=N+1}^M \frac{1}{n^{3/2}}} < \varepsilon.$$

Suy ra $\{S_N^{(b)}\}_{N=1}^\infty$ là dãy Cauchy trong $H$. Vì $H$ là không gian Hilbert (đầy đủ), dãy $\{S_N^{(b)}\}$ hội tụ trong $H$. Vậy chuỗi $\sum_{n=1}^\infty \dfrac{1}{\sqrt[4]{n^3}} e_n$ **hội tụ** trong $H$. $\blacksquare$

---

### Câu 5 (2 điểm)

#### 1. Đề bài
Cho không gian Hilbert $H$ và hai dãy trực chuẩn $\{e_n\}_{n=1}^\infty$, $\{u_n\}_{n=1}^\infty$. Xét dãy số thực bị chặn $\{\alpha_n\}_{n=1}^\infty \subseteq \mathbb{R}$.

(a) Chứng minh rằng với mọi $x \in H$ thì chuỗi $\sum_{n=1}^\infty \alpha_n \langle x, e_n \rangle u_n$ hội tụ;

(b) Chứng minh rằng toán tử $S : H \to H$ xác định bởi

$$Sx = \sum_{n=1}^\infty \alpha_n \langle x, e_n \rangle u_n, \quad \forall x \in H$$

là toán tử tuyến tính bị chặn.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert và hệ trực chuẩn (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 152–154, 158):** Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định giáo trình HUST là $\mathbb{R}$; với $\mathbb{C}$ thì tích vô hướng $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai, khớp với dạng biểu diễn $Sx = \sum_{n=1}^\infty \alpha_n \langle x, e_n \rangle u_n$).
- **Bất đẳng thức Bessel (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 159):** Với mọi hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ trong không gian Hilbert $H$ và mọi $x \in H$, ta có $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2$.
- **Sự hội tụ của chuỗi theo hệ trực chuẩn (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 159–162):** Chuỗi $\sum_{n=1}^\infty c_n u_n$ (với $\{u_n\}$ trực chuẩn) hội tụ trong $H$ khi và chỉ khi $\sum_{n=1}^\infty |c_n|^2 < \infty$.
- **Toán tử tuyến tính bị chặn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Định nghĩa 5, 6, mục 114–115):** Ánh xạ $S : H \to H$ là toán tử tuyến tính bị chặn nếu $S(x + y) = Sx + Sy$, $S(\lambda x) = \lambda Sx$ ($\forall x, y \in H, \forall \lambda \in \mathbb{K}$) và tồn tại hằng số $K > 0$ sao cho $\|Sx\| \le K\|x\|$ với mọi $x \in H$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý (a):**
  1. Từ giả thiết $\{\alpha_n\}_{n=1}^\infty \subseteq \mathbb{R}$ bị chặn, đặt $M = \sup_{n \ge 1} |\alpha_n| < +\infty$.
  2. Dùng Bất đẳng thức Bessel cho hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ (chứng minh ngắn gọn lại ngay trong lời giải để đảm bảo chặt chẽ tuyệt đối) để có $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2 < +\infty$.
  3. Xét dãy tổng riêng $S_N(x) = \sum_{n=1}^N \alpha_n \langle x, e_n \rangle u_n$, đánh giá $\|S_m(x) - S_k(x)\|^2 \le M^2 \sum_{n=k+1}^m |\langle x, e_n \rangle|^2$ nhờ tính trực chuẩn của $\{u_n\}$, từ đó suy ra $\{S_N(x)\}$ là dãy Cauchy trong không gian Hilbert đầy đủ $H$ nên hội tụ.
- **Ý (b):**
  1. Khẳng định $S$ xác định tốt từ câu (a) và tính duy nhất của giới hạn trong $H$.
  2. Chứng minh $S$ tuyến tính bằng cách kiểm tra trực tiếp cộng tính và thuần nhất trên tổng riêng $S_N$ rồi chuyển qua giới hạn khi $N \to \infty$ (dùng tính liên tục của phép cộng và phép nhân vô hướng trong $H$).
  3. Chứng minh $S$ bị chặn bằng cách đánh giá $\|S_N(x)\|^2 \le M^2 \|x\|^2$, rồi chuyển qua giới hạn $N \to \infty$ (nhờ tính liên tục của chuẩn) để thu được $\|Sx\| \le M\|x\| \le (M + 1)\|x\|$ với hằng số $K = M + 1 > 0$.
- **Lỗi hay bị trừ điểm:** Quên chứng minh $S$ tuyến tính mà chỉ chứng minh $\|Sx\| \le M\|x\|$; hoặc lấy $K = M$ khi chưa xét khả năng $\alpha_n = 0$ với mọi $n$ (nếu theo định nghĩa chuẩn trong giáo trình yêu cầu $K > 0$); hoặc nhảy bước chuyển qua giới hạn của chuẩn và phép toán tuyến tính mà không giải thích tính liên tục.

#### 4. Lời giải chuẩn tự luận

Xét không gian Hilbert $H$ trên trường vô hướng $\mathbb{K}$ ($\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn, hoặc $\mathbb{K} = \mathbb{C}$ với tích vô hướng $\langle \cdot, \cdot \rangle$ tuyến tính theo biến thứ nhất và phản tuyến tính theo biến thứ hai).

**(a) Chứng minh chuỗi $\sum_{n=1}^\infty \alpha_n \langle x, e_n \rangle u_n$ hội tụ với mọi $x \in H$:**

1. Vì dãy số thực $\{\alpha_n\}_{n=1}^\infty \subseteq \mathbb{R}$ bị chặn nên tập hợp $\{|\alpha_n| : n \ge 1\}$ bị chặn trên trong $\mathbb{R}$. Đặt:

   $$M = \sup_{n \ge 1} |\alpha_n|.$$

   Khi đó $0 \le M < +\infty$ và $|\alpha_n| \le M$ với mọi $n \ge 1$.

2. Lấy $x \in H$ bất kỳ. Trước hết ta kiểm tra Bất đẳng thức Bessel cho hệ trực chuẩn $\{e_n\}_{n=1}^\infty$: với mỗi $N \ge 1$, đặt $y_N = x - \sum_{n=1}^N \langle x, e_n \rangle e_n$. Với mọi $k \in \{1, \dots, N\}$, vì $\langle e_n, e_k \rangle = \delta_{nk}$ nên:

   $$\langle y_N, e_k \rangle = \langle x, e_k \rangle - \sum_{n=1}^N \langle x, e_n \rangle \langle e_n, e_k \rangle = \langle x, e_k \rangle - \langle x, e_k \rangle = 0.$$

   Do đó $y_N \perp \sum_{n=1}^N \langle x, e_n \rangle e_n$, và theo tính trực chuẩn của $\{e_n\}_{n=1}^N$:

   $$\|x\|^2 = \left\| y_N + \sum_{n=1}^N \langle x, e_n \rangle e_n \right\|^2 = \|y_N\|^2 + \left\| \sum_{n=1}^N \langle x, e_n \rangle e_n \right\|^2 = \|y_N\|^2 + \sum_{n=1}^N |\langle x, e_n \rangle|^2 \ge \sum_{n=1}^N |\langle x, e_n \rangle|^2.$$

   Vì bất đẳng thức đúng với mọi $N \ge 1$, dãy tổng riêng $\left\{\sum_{n=1}^N |\langle x, e_n \rangle|^2\right\}_{N=1}^\infty$ tăng và bị chặn trên bởi $\|x\|^2$, nên chuỗi số $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2$ hội tụ và thỏa mãn Bất đẳng thức Bessel:

   $$\sum_{n=1}^\infty |\langle x, e_n \rangle|^2 \le \|x\|^2 < +\infty.$$

3. Xét dãy tổng riêng $S_N(x) = \sum_{n=1}^N \alpha_n \langle x, e_n \rangle u_n$ ($N \ge 1$). Vì $\{u_n\}_{n=1}^\infty$ là dãy trực chuẩn (tức $\langle u_n, u_k \rangle = \delta_{nk}$) và $\alpha_n \in \mathbb{R}$, với mọi $m > k \ge 1$ ta có:

   $$\|S_m(x) - S_k(x)\|^2 = \left\| \sum_{n=k+1}^m \alpha_n \langle x, e_n \rangle u_n \right\|^2 = \sum_{n=k+1}^m |\alpha_n \langle x, e_n \rangle|^2 = \sum_{n=k+1}^m \alpha_n^2 |\langle x, e_n \rangle|^2 \le M^2 \sum_{n=k+1}^m |\langle x, e_n \rangle|^2.$$

   Lấy $\varepsilon > 0$ bất kỳ:
   - Nếu $M = 0$ thì $\|S_m(x) - S_k(x)\| = 0 < \varepsilon$ với mọi $m > k \ge 1$.
   - Nếu $M > 0$ thì do chuỗi số $\sum_{n=1}^\infty |\langle x, e_n \rangle|^2$ hội tụ nên theo tiêu chuẩn Cauchy tồn tại $N_0 \in \mathbb{N}^*$ sao cho với mọi $m > k \ge N_0$:

     $$\sum_{n=k+1}^m |\langle x, e_n \rangle|^2 < \frac{\varepsilon^2}{M^2} \implies \|S_m(x) - S_k(x)\| < M \cdot \frac{\varepsilon}{M} = \varepsilon.$$

   Vậy $\{S_N(x)\}_{N=1}^\infty$ là dãy Cauchy trong $H$. Vì $H$ là không gian Hilbert (đầy đủ), dãy $\{S_N(x)\}$ hội tụ trong $H$. Điều này chứng tỏ chuỗi $\sum_{n=1}^\infty \alpha_n \langle x, e_n \rangle u_n$ hội tụ với mọi $x \in H$.

**(b) Chứng minh $S : H \to H$ là toán tử tuyến tính bị chặn:**

1. **Tính xác định tốt:** Theo kết quả câu (a) và tính duy nhất của giới hạn trong không gian metric/Hilbert $H$, với mỗi $x \in H$ tồn tại duy nhất phần tử $Sx = \lim_{N \to \infty} S_N(x) \in H$. Do đó $S : H \to H$ được xác định tốt.

2. **Chứng minh $S$ tuyến tính:** Lấy $x, y \in H$ và $\lambda \in \mathbb{K}$ bất kỳ. Với mỗi $N \ge 1$, ký hiệu $S_N(z) = \sum_{n=1}^N \alpha_n \langle z, e_n \rangle u_n$ ($z \in H$).
   - *Tính cộng tính:* Nhờ tính tuyến tính ở đối số thứ nhất của tích vô hướng, với mọi $N \ge 1$:

     $$S_N(x + y) = \sum_{n=1}^N \alpha_n \langle x + y, e_n \rangle u_n = \sum_{n=1}^N \alpha_n \bigl(\langle x, e_n \rangle + \langle y, e_n \rangle\bigr) u_n = \sum_{n=1}^N \alpha_n \langle x, e_n \rangle u_n + \sum_{n=1}^N \alpha_n \langle y, e_n \rangle u_n = S_N(x) + S_N(y).$$

     Cho $N \to \infty$, vì phép cộng hai vector là ánh xạ liên tục trong không gian định chuẩn $H$, và $S_N(x + y) \to S(x + y)$, $S_N(x) \to Sx$, $S_N(y) \to Sy$, ta thu được:

     $$S(x + y) = Sx + Sy.$$

   - *Tính thuần nhất:* Nhờ tính tuyến tính ở đối số thứ nhất của tích vô hướng ($\langle \lambda x, e_n \rangle = \lambda \langle x, e_n \rangle$), với mọi $N \ge 1$:

     $$S_N(\lambda x) = \sum_{n=1}^N \alpha_n \langle \lambda x, e_n \rangle u_n = \sum_{n=1}^N \alpha_n \lambda \langle x, e_n \rangle u_n = \lambda \sum_{n=1}^N \alpha_n \langle x, e_n \rangle u_n = \lambda S_N(x).$$

     Cho $N \to \infty$, vì phép nhân vô hướng liên tục trong $H$, ta thu được:

     $$S(\lambda x) = \lambda Sx.$$

   Vậy $S : H \to H$ là toán tử tuyến tính.

3. **Chứng minh $S$ bị chặn:** Với mọi $x \in H$ và mọi $N \ge 1$, sử dụng tính trực chuẩn của $\{u_n\}_{n=1}^\infty$, bất đẳng thức $|\alpha_n| \le M$ và bất đẳng thức Bessel đã chứng minh ở câu (a), ta có:

   $$\|S_N(x)\|^2 = \left\| \sum_{n=1}^N \alpha_n \langle x, e_n \rangle u_n \right\|^2 = \sum_{n=1}^N \alpha_n^2 |\langle x, e_n \rangle|^2 \le M^2 \sum_{n=1}^N |\langle x, e_n \rangle|^2 \le M^2 \|x\|^2.$$

   Lấy căn bậc hai hai vế (do các vế đều không âm), ta được:

   $$\|S_N(x)\| \le M \|x\|, \quad \forall N \ge 1.$$

   Vì $S_N(x) \to Sx$ khi $N \to \infty$ và chuẩn $\|\cdot\|$ là hàm liên tục trên $H$, chuyển qua giới hạn khi $N \to \infty$ ta thu được:

   $$\|Sx\| = \lim_{N \to \infty} \|S_N(x)\| \le M \|x\| \le (M + 1)\|x\|, \quad \forall x \in H.$$

   Như vậy tồn tại hằng số $K = M + 1 > 0$ (và chặt hơn là $\|Sx\| \le M\|x\|$ với $M = \sup_{n \ge 1} |\alpha_n| \ge 0$) sao cho $\|Sx\| \le K\|x\|$ với mọi $x \in H$. Vậy $S$ là toán tử tuyến tính bị chặn trên $H$. $\blacksquare$
