# Đáp Án Chi Tiết — Kỳ 20241 — Cơ Sở Giải Tích Hàm (MI2060)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Cơ sở giải tích hàm_Giải tích hàm (MI2060_MI2063)\Cuối kỳ\GTH_CK_20241.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\GTH\` và `Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html`

---

## Đề thi cuối kỳ môn Cơ Sở Giải Tích Hàm 2024.1 (`GTH_CK_20241.pdf`, 90 phút)

### Câu 1 (2 điểm)

#### 1. Đề bài
CMR một tập hợp compắc thì hoàn toàn bị chặn.

#### 2. Kiến thức sử dụng
- **Tập compact trong không gian metric (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 3.1; Bản đồ kiến thức mục 38):** Cho không gian metric $(X, d)$ và tập con $A \subset X$. Tập $A$ được gọi là *compact* nếu từ mọi dãy $\{x_n\}_{n=1}^\infty$ trong $A$ đều trích ra được một dãy con $\{x_{n_k}\}_{k=1}^\infty$ hội tụ đến một điểm $x \in A$.
- **Tập hoàn toàn bị chặn (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 3.1; Bản đồ kiến thức mục 40):** Tập con $A \subset X$ được gọi là *hoàn toàn bị chặn* nếu với mọi $\varepsilon > 0$, tồn tại hữu hạn hình cầu mở $B(x_1, \varepsilon), B(x_2, \varepsilon), \dots, B(x_k, \varepsilon)$ bán kính $\varepsilon$ sao cho
  
  $$A \subset \bigcup_{i=1}^k B(x_i, \varepsilon).$$

- **Dãy Cauchy và dãy hội tụ (`Tuan_1-5_Khong_gian_metric.pdf`, Chương 1, mục 2.1; Bản đồ kiến thức mục 25–26):** Dãy $\{y_k\}_{k=1}^\infty$ trong $(X, d)$ là *dãy Cauchy* nếu với mọi $\varepsilon > 0$, tồn tại $K_0 \in \mathbb{N}^*$ sao cho $d(y_k, y_l) < \varepsilon$ với mọi $k, l \ge K_0$. Mọi dãy hội tụ trong không gian metric đều là dãy Cauchy.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Đây là một chiều của **Định lý đặc trưng Hausdorff của tập compact** (`Tuan_1-5_Khong_gian_metric.pdf`, mục 3.1, trang 52–54).
- **Hướng tư duy:**
  - Xét riêng trường hợp biên $A = \emptyset$ trước để phép lấy phần tử $x_1 \in A$ sau đó luôn hợp lệ.
  - Với $A \neq \emptyset$, chứng minh bằng **phản chứng**: giả sử $A$ compact nhưng không hoàn toàn bị chặn. Khi đó tồn tại $\varepsilon_0 > 0$ để không có họ hữu hạn hình cầu mở bán kính $\varepsilon_0$ nào phủ được $A$.
  - Dùng quy nạp xây dựng một dãy $\{x_n\}_{n=1}^\infty \subset A$ mà khoảng cách giữa hai phần tử bất kỳ khác chỉ số luôn thỏa mãn $d(x_m, x_n) \ge \varepsilon_0$.
  - Chỉ ra mọi dãy con $\{x_{n_k}\}$ của $\{x_n\}$ cũng có $d(x_{n_k}, x_{n_l}) \ge \varepsilon_0$ với $k \neq l$ nên không phải dãy Cauchy, do đó không thể hội tụ, mâu thuẫn với tính compact của $A$.
- **Lỗi dễ mất điểm:** Bỏ qua trường hợp $A = \emptyset$; không chứng minh chặt chẽ phép dựng quy nạp phần tử $x_{n+1} \in A \setminus \bigcup_{i=1}^n B(x_i, \varepsilon_0)$; hoặc viết thiếu bước giải thích vì sao khoảng cách $\ge \varepsilon_0$ kéo theo không tồn tại dãy con hội tụ (qua tính chất dãy hội tụ phải là dãy Cauchy). Lưu ý không dùng phủ mở Heine–Borel để suy ngược lại vì trong giáo trình HUST, tính chất compact $\implies$ hoàn toàn bị chặn được dùng để chứng minh định lý Heine–Borel.

#### 4. Lời giải chuẩn tự luận

Cho $(X, d)$ là một không gian metric và $A \subset X$ là một tập hợp compact. Ta cần chứng minh $A$ hoàn toàn bị chặn.

**Trường hợp 1:** Nếu $A = \emptyset$, khi đó với mọi $\varepsilon > 0$, hợp của họ rỗng gồm $0$ hình cầu mở bán kính $\varepsilon$ bằng $\emptyset$ và bao hàm $A$ (hoặc nếu $X \neq \emptyset$ thì với $x_0 \in X$ bất kỳ ta có $\emptyset \subset B(x_0, \varepsilon)$). Vậy $A = \emptyset$ là tập hoàn toàn bị chặn.

**Trường hợp 2:** Xét $A \neq \emptyset$. Ta chứng minh bằng phản chứng.

Giả sử $A$ **không** hoàn toàn bị chặn. Khi đó, theo phủ định của định nghĩa tập hoàn toàn bị chặn, tồn tại một số thực $\varepsilon_0 > 0$ sao cho $A$ không thể được phủ bởi bất kỳ họ hữu hạn hình cầu mở nào có bán kính $\varepsilon_0$.

Ta xây dựng bằng quy nạp một dãy điểm $\{x_n\}_{n=1}^\infty \subset A$ thỏa mãn điều kiện $d(x_m, x_n) \ge \varepsilon_0$ với mọi $m, n \in \mathbb{N}^*, m \neq n$:
- *Với $n = 1$:* Do $A \neq \emptyset$, ta chọn được một phần tử $x_1 \in A$.
- *Bước quy nạp:* Giả sử đã chọn được $n$ phần tử $x_1, x_2, \dots, x_n \in A$ ($n \ge 1$) sao cho $d(x_i, x_j) \ge \varepsilon_0$ với mọi $1 \le i < j \le n$. Theo giả thiết phản chứng, họ hữu hạn gồm $n$ hình cầu mở $\{B(x_1, \varepsilon_0), B(x_2, \varepsilon_0), \dots, B(x_n, \varepsilon_0)\}$ không thể phủ hết tập $A$, tức là:
  
  $$A \not\subset \bigcup_{i=1}^n B(x_i, \varepsilon_0).$$
  
  Suy ra tồn tại phần tử $x_{n+1} \in A$ sao cho $x_{n+1} \notin \bigcup_{i=1}^n B(x_i, \varepsilon_0)$. Điều này có nghĩa là với mọi $i \in \{1, 2, \dots, n\}$, ta có $x_{n+1} \notin B(x_i, \varepsilon_0)$, tức là:
  
  $$d(x_{n+1}, x_i) \ge \varepsilon_0, \quad \forall i \in \{1, 2, \dots, n\}.$$

Theo nguyên lý quy nạp toán học, ta thu được dãy $\{x_n\}_{n=1}^\infty \subset A$ thỏa mãn:

$$d(x_m, x_n) \ge \varepsilon_0, \quad \forall m, n \in \mathbb{N}^*, \; m \neq n.$$

Bây giờ, xét một dãy con bất kỳ $\{x_{n_k}\}_{k=1}^\infty$ của dãy $\{x_n\}_{n=1}^\infty$ (với $1 \le n_1 < n_2 < \dots < n_k < \dots$). Với mọi $k, l \in \mathbb{N}^*$ mà $k \neq l$, ta có $n_k \neq n_l$, nên:

$$d(x_{n_k}, x_{n_l}) \ge \varepsilon_0 > 0.$$

Ta khẳng định dãy con $\{x_{n_k}\}_{k=1}^\infty$ không thể hội tụ đến bất kỳ điểm $x \in A$ nào. Thật vậy, nếu tồn tại $x \in A$ sao cho $\lim_{k \to \infty} x_{n_k} = x$, thì tồn tại $K_0 \in \mathbb{N}^*$ sao cho với mọi $k \ge K_0$, ta có $d(x_{n_k}, x) < \frac{\varepsilon_0}{2}$. Khi đó, với hai chỉ số $k = K_0$ và $l = K_0 + 1$ ($k \neq l$), theo bất đẳng thức tam giác ta được:

$$d(x_{n_k}, x_{n_l}) \le d(x_{n_k}, x) + d(x, x_{n_l}) < \frac{\varepsilon_0}{2} + \frac{\varepsilon_0}{2} = \varepsilon_0,$$

mâu thuẫn với $d(x_{n_k}, x_{n_l}) \ge \varepsilon_0$.

Như vậy, dãy $\{x_n\}_{n=1}^\infty \subset A$ không chứa bất kỳ dãy con nào hội tụ trong $A$, trái với giả thiết $A$ là tập compact.

Điều mâu thuẫn chứng tỏ giả sử phản chứng là sai. Vậy mọi tập hợp compact $A$ trong không gian metric $(X, d)$ đều hoàn toàn bị chặn.

---

### Câu 2 (2 điểm)

#### 1. Đề bài
Toán tử tuyến tính $A$ được gọi là giới nội nếu

$$\exists M > 0 \text{ để } \forall x \in X : \|Ax\| \le M\|x\|.$$

CMR toán tử tuyến tính $A$ liên tục khi và chỉ khi nó giới nội.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn và toán tử tuyến tính (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.1 & mục 2.1; Bản đồ kiến thức mục 103, 114):** Cho hai không gian định chuẩn $(X, \|\cdot\|_X)$ và $(Y, \|\cdot\|_Y)$ trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình HUST). Ánh xạ $A : X \to Y$ là *toán tử tuyến tính* nếu $A(x_1 + x_2) = Ax_1 + Ax_2$ và $A(\alpha x) = \alpha Ax$ với mọi $x_1, x_2, x \in X$ và $\alpha \in \mathbb{K}$. Từ đây suy ra $A(0) = A(0 \cdot 0) = 0 \cdot A(0) = 0$.
- **Toán tử tuyến tính liên tục và bị chặn (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 2.1–2.2; Bản đồ kiến thức mục 115, 117):**
  - Toán tử tuyến tính $A : X \to Y$ gọi là *liên tục tại $x_0 \in X$* nếu với mọi dãy $\{x_n\}_{n=1}^\infty \subset X$ mà $x_n \to x_0$ (tức $\lim_{n \to \infty} \|x_n - x_0\|_X = 0$), ta có $Ax_n \to Ax_0$ trong $Y$ (tức $\lim_{n \to \infty} \|Ax_n - Ax_0\|_Y = 0$). Toán tử $A$ gọi là *liên tục* trên $X$ nếu nó liên tục tại mọi điểm $x_0 \in X$.
  - Toán tử tuyến tính $A : X \to Y$ gọi là *giới nội* (hay *bị chặn*) nếu tồn tại hằng số $M > 0$ sao cho $\|Ax\|_Y \le M\|x\|_X$ với mọi $x \in X$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Đây là **Định lý 2** trong `Tuan_9-11.Kgian_dinh_chuan.pdf` (mục 2.2, trang 24) về tính tương đương giữa liên tục và bị chặn đối với toán tử tuyến tính.
- **Hướng tư duy:**
  - Chiều **giới nội $\implies$ liên tục**: Lấy $x_0 \in X$ bất kỳ và dãy $x_n \to x_0$, dùng tính tuyến tính $Ax_n - Ax_0 = A(x_n - x_0)$ và bất đẳng thức giới nội để chặn $\|Ax_n - Ax_0\|_Y \le M\|x_n - x_0\|_X \to 0$.
  - Chiều **liên tục $\implies$ giới nội**: Dùng phản chứng. Nếu $A$ không giới nội thì với mỗi $M = n \in \mathbb{N}^*$, tìm được $x_n \in X$ sao cho $\|Ax_n\|_Y > n\|x_n\|_X$. Giải thích rõ vì sao $x_n \neq 0$, sau đó chuẩn hóa $x'_n = \frac{x_n}{n\|x_n\|_X}$ để thu được $x'_n \to 0$ nhưng $\|Ax'_n\|_Y > 1$, mâu thuẫn với tính liên tục tại $0$.
- **Lỗi dễ mất điểm:** Quên chứng minh $x_n \neq 0$ trước khi chia cho $\|x_n\|_X$; không sử dụng tính tuyến tính để viết $A(0) = 0$ và $A\left(\frac{x_n}{n\|x_n\|_X}\right) = \frac{1}{n\|x_n\|_X}Ax_n$; hoặc chỉ chứng minh liên tục tại $0$ mà không kết luận liên tục tại mọi $x_0 \in X$.

#### 4. Lời giải chuẩn tự luận

Xét toán tử tuyến tính $A : X \to Y$ giữa hai không gian định chuẩn $(X, \|\cdot\|_X)$ và $(Y, \|\cdot\|_Y)$ trên cùng trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo mặc định của giáo trình HUST). Để gọn ký hiệu, ta viết chuẩn trong $X$ và trong $Y$ cùng là $\|\cdot\|$ khi không gây nhầm lẫn (hoặc phân biệt $\|\cdot\|_X, \|\cdot\|_Y$ khi cần nhấn mạnh).

**Chiều đảo ($\Leftarrow$): Giả sử $A$ giới nội, chứng minh $A$ liên tục.**

Theo giả thiết $A$ giới nội, tồn tại hằng số $M > 0$ sao cho:

$$\|Ax\|_Y \le M\|x\|_X, \quad \forall x \in X.$$

Lấy một điểm $x_0 \in X$ bất kỳ và xét một dãy $\{x_n\}_{n=1}^\infty \subset X$ bất kỳ hội tụ về $x_0$ trong $X$, tức là $\lim_{n \to \infty} \|x_n - x_0\|_X = 0$.

Vì $A$ là toán tử tuyến tính nên $Ax_n - Ax_0 = A(x_n - x_0)$ với mọi $n \ge 1$. Áp dụng bất đẳng thức giới nội cho phần tử $x_n - x_0 \in X$, ta có:

$$0 \le \|Ax_n - Ax_0\|_Y = \|A(x_n - x_0)\|_Y \le M\|x_n - x_0\|_X, \quad \forall n \ge 1.$$

Khi $n \to \infty$, vì $\|x_n - x_0\|_X \to 0$ và $M > 0$ cố định nên $M\|x_n - x_0\|_X \to 0$. Theo nguyên lý kẹp, ta suy ra:

$$\lim_{n \to \infty} \|Ax_n - Ax_0\|_Y = 0,$$

tức là $Ax_n \to Ax_0$ trong $Y$. Do $x_0 \in X$ và dãy $x_n \to x_0$ được chọn bất kỳ, toán tử $A$ liên tục tại mọi điểm của $X$, nghĩa là $A$ liên tục.

**Chiều thuận ($\Rightarrow$): Giả sử $A$ liên tục, chứng minh $A$ giới nội.**

Ta chứng minh bằng phản chứng. Giả sử $A$ liên tục trên $X$ (nói riêng là liên tục tại $0 \in X$) nhưng $A$ **không** giới nội.

Theo phủ định của định nghĩa toán tử giới nội, không tồn tại số thực $M > 0$ nào thỏa mãn $\forall x \in X : \|Ax\|_Y \le M\|x\|_X$. Nghĩa là, với mọi $M > 0$, đều tồn tại phần tử $x \in X$ sao cho $\|Ax\|_Y > M\|x\|_X$.

Ứng với mỗi $M = n \in \mathbb{N}^*$ ($n = 1, 2, 3, \dots$), tồn tại phần tử $x_n \in X$ sao cho:

$$\|Ax_n\|_Y > n\|x_n\|_X.$$

Nhận xét rằng $x_n \neq 0$ với mọi $n \ge 1$. Thật vậy, nếu $x_n = 0$ thì do tính tuyến tính của $A$ ta có $Ax_n = A(0) = A(0 \cdot 0) = 0 \cdot A(0) = 0$, dẫn đến $\|Ax_n\|_Y = 0$ và $n\|x_n\|_X = 0$, mâu thuẫn với bất đẳng thức ngặt $0 > 0$. Vì vậy $\|x_n\|_X > 0$ với mọi $n \ge 1$.

Ta xét dãy điểm $\{x'_n\}_{n=1}^\infty \subset X$ xác định bởi:

$$x'_n = \frac{x_n}{n\|x_n\|_X}, \quad n \ge 1.$$

Khi đó:
1. Về chuẩn trong $X$: với mọi $n \ge 1$, theo tính thuần nhất của chuẩn và vì $\frac{1}{n\|x_n\|_X} > 0$, ta có:
   
   $$\|x'_n\|_X = \left\|\frac{x_n}{n\|x_n\|_X}\right\|_X = \frac{1}{n\|x_n\|_X} \cdot \|x_n\|_X = \frac{1}{n}.$$
   
   Do $\lim_{n \to \infty} \frac{1}{n} = 0$, dãy $\{x'_n\}_{n=1}^\infty$ hội tụ về $0$ trong $X$.
2. Về chuẩn của ảnh trong $Y$: sử dụng tính tuyến tính của $A$, với mọi $n \ge 1$ ta có:
   
   $$\|Ax'_n\|_Y = \left\|A\!\left(\frac{x_n}{n\|x_n\|_X}\right)\right\|_Y = \frac{1}{n\|x_n\|_X} \|Ax_n\|_Y > \frac{n\|x_n\|_X}{n\|x_n\|_X} = 1.$$

Mặt khác, vì $A$ liên tục tại $0 \in X$ và $x'_n \to 0$ trong $X$, nên ta phải có $Ax'_n \to A(0) = 0$ trong $Y$, tức là:

$$\lim_{n \to \infty} \|Ax'_n\|_Y = 0.$$

Điều này mâu thuẫn với $\|Ax'_n\|_Y > 1$ với mọi $n \ge 1$. Vậy giả sử phản chứng là sai, tức là $A$ phải giới nội.

**Kết luận:** Toán tử tuyến tính $A$ liên tục khi và chỉ khi nó giới nội.

---

### Câu 3 (2 điểm)

#### 1. Đề bài
Cho $\{e_i\}_1^\infty$ là hệ trực chuẩn trong không gian Hinbe $H$ (tức là tiền Hinbe và đầy đủ) và chuỗi số dương $\sum_{n=1}^\infty c_n^2$ hội tụ. Khi đó $\exists x \in H$ để $c_n$ là hệ số Fourier của $x$, tức là

$$c_n = (x, e_n) \forall n.$$

Ngoài ra ta có đẳng thức Parseval: $\sum_{n=1}^\infty c_n^2 = \|x\|^2$.

#### 2. Kiến thức sử dụng
- **Không gian Hilbert và tích vô hướng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 1.1; Bản đồ kiến thức mục 152–154):** Theo giáo trình HUST, $H$ là không gian Hilbert thực (trên trường $\mathbb{R}$, phù hợp với giả thiết $\sum_{n=1}^\infty c_n^2$ là chuỗi số thực không âm và $c_n \in \mathbb{R}$) được trang bị tích vô hướng $(\cdot, \cdot)$ song tuyến tính, đối xứng, xác định dương, cùng chuẩn cảm sinh $\|x\| = \sqrt{(x, x)}$, và đầy đủ đối với chuẩn đó.
- **Bất đẳng thức Cauchy–Schwarz (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.1; Bản đồ kiến thức mục 153):** Với mọi $x, y \in H$, $|(x, y)| \le \|x\| \cdot \|y\|$. Từ đó tích vô hướng liên tục theo từng biến: nếu $S_N \to x$ trong $H$ thì $(S_N, y) \to (x, y)$ với mọi $y \in H$.
- **Hệ trực chuẩn và hệ số Fourier (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3; Bản đồ kiến thức mục 158–162):** Hệ $\{e_n\}_{n=1}^\infty \subset H$ là *hệ trực chuẩn* nếu $(e_i, e_j) = \delta_{ij}$ với mọi $i, j \ge 1$ (trong đó $\delta_{ij} = 1$ nếu $i = j$ và $\delta_{ij} = 0$ nếu $i \neq j$). Với $x \in H$, số $(x, e_n)$ gọi là *hệ số Fourier* của $x$ đối với $e_n$.
- **Tiêu chuẩn hội tụ chuỗi trực chuẩn trong không gian Hilbert (`Tuan_12-15_Khong_gian_Hilbert.pdf`, mục 1.3, trang 16–19):** Chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$ khi và chỉ khi $\sum_{n=1}^\infty c_n^2 < \infty$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Đây là nội dung của **Định lý Riesz–Fischer** trong trường hợp hệ trực chuẩn $\{e_n\}_{n=1}^\infty$ bất kỳ (chú ý đề bài **không** giả thiết $\{e_n\}$ là hệ trực chuẩn *đầy đủ*, nên không được mặc định tính duy nhất của $x$ hoặc viện dẫn trực tiếp đẳng thức Parseval cho phần tử $x$ bất kỳ).
- **Hướng tư duy:**
  1. Xác định rõ trường vô hướng là $\mathbb{R}$ ($c_n \in \mathbb{R}$, tương ứng giả thiết $\sum_{n=1}^\infty c_n^2$ hội tụ).
  2. Lập dãy tổng riêng $S_N = \sum_{n=1}^N c_n e_n$ của chuỗi $\sum_{n=1}^\infty c_n e_n$. Tính chính xác $\|S_M - S_N\|^2 = \sum_{n=N+1}^M c_n^2$ nhờ tính trực chuẩn $(e_i, e_j) = \delta_{ij}$, từ đó chứng minh $\{S_N\}$ là dãy Cauchy trong $H$.
  3. Dùng tính đầy đủ của không gian Hilbert $H$ để suy ra tồn tại giới hạn $x = \lim_{N \to \infty} S_N = \sum_{n=1}^\infty c_n e_n \in H$.
  4. Kiểm tra $c_n = (x, e_n)$ bằng cách tính $(S_N, e_k) = c_k$ với $N \ge k$ rồi cho $N \to \infty$ (nhờ tính liên tục của tích vô hướng theo BĐT Cauchy–Schwarz).
  5. Chứng minh đẳng thức Parseval $\|x\|^2 = \sum_{n=1}^\infty c_n^2$ cho phần tử $x$ vừa dựng bằng cách tính $\|S_N\|^2 = \sum_{n=1}^N c_n^2$ rồi chuyển qua giới hạn $N \to \infty$ nhờ tính liên tục của chuẩn.
- **Lỗi dễ mất điểm:** Chỉ viết "theo Định lý Riesz–Fischer suy ra ngay" mà không chứng minh; hoặc áp dụng tiêu chuẩn Leibniz/so sánh chuỗi số thực cho chuỗi vector $\sum c_n e_n$ thay vì kiểm tra dãy Cauchy trong $H$ qua $\|S_M - S_N\|^2 = \sum_{n=N+1}^M c_n^2$; hoặc quên chứng minh $c_n = (x, e_n)$ và $\|x\|^2 = \sum_{n=1}^\infty c_n^2$ qua giới hạn tổng riêng.

#### 4. Lời giải chuẩn tự luận

Theo giáo trình chuẩn của học phần, $H$ là không gian Hilbert thực (trên trường $\mathbb{R}$), nên $c_n \in \mathbb{R}$ với mọi $n \ge 1$ và tích vô hướng $(\cdot, \cdot)$ là song tuyến tính, đối xứng, xác định dương với chuẩn cảm sinh $\|u\| = \sqrt{(u, u)}$.

Ta chứng minh bài toán qua $3$ bước sau:

**Bước 1: Chứng minh chuỗi $\sum_{n=1}^\infty c_n e_n$ hội tụ trong $H$.**

Với mỗi $N \in \mathbb{N}^*$, xét tổng riêng thứ $N$:

$$S_N = \sum_{n=1}^N c_n e_n \in H.$$

Với hai chỉ số bất kỳ $M > N \ge 1$, ta có $S_M - S_N = \sum_{n=N+1}^M c_n e_n$. Áp dụng tính song tuyến tính của tích vô hướng và tính chất trực chuẩn $(e_n, e_k) = \delta_{nk}$ (bằng $1$ nếu $n = k$ và bằng $0$ nếu $n \neq k$), ta tính được:

$$\|S_M - S_N\|^2 = (S_M - S_N, S_M - S_N) = \left(\sum_{n=N+1}^M c_n e_n, \sum_{k=N+1}^M c_k e_k\right) = \sum_{n=N+1}^M \sum_{k=N+1}^M c_n c_k (e_n, e_k) = \sum_{n=N+1}^M c_n^2.$$

Đặt $\sigma_N = \sum_{n=1}^N c_n^2$. Vì chuỗi số dương (các số hạng không âm) $\sum_{n=1}^\infty c_n^2$ hội tụ trong $\mathbb{R}$, nên dãy tổng riêng $\{\sigma_N\}_{N=1}^\infty$ là dãy hội tụ và do đó là dãy Cauchy trong $\mathbb{R}$. Nghĩa là với mọi $\varepsilon > 0$, tồn tại $N_0 \in \mathbb{N}^*$ sao cho với mọi $M > N \ge N_0$, ta có:

$$\sum_{n=N+1}^M c_n^2 = |\sigma_M - \sigma_N| < \varepsilon^2.$$

Suy ra với mọi $M > N \ge N_0$:

$$\|S_M - S_N\| = \sqrt{\sum_{n=N+1}^M c_n^2} < \varepsilon.$$

Như vậy $\{S_N\}_{N=1}^\infty$ là một dãy Cauchy trong $H$. Vì $H$ là không gian Hilbert nên $H$ đầy đủ đối với chuẩn cảm sinh $\|\cdot\|$. Do đó tồn tại phần tử $x \in H$ sao cho:

$$x = \lim_{N \to \infty} S_N = \sum_{n=1}^\infty c_n e_n.$$

**Bước 2: Chứng minh $c_n = (x, e_n)$ với mọi $n \ge 1$.**

Cố định một chỉ số $k \in \mathbb{N}^*$ bất kỳ. Với mọi $N \ge k$, sử dụng tính tuyến tính theo biến thứ nhất của tích vô hướng và tính trực chuẩn của hệ $\{e_n\}_{n=1}^\infty$, ta có:

$$(S_N, e_k) = \left(\sum_{n=1}^N c_n e_n, e_k\right) = \sum_{n=1}^N c_n (e_n, e_k) = \sum_{n=1}^N c_n \delta_{nk} = c_k.$$

Mặt khác, theo bất đẳng thức Cauchy–Schwarz trong không gian tiền Hilbert $H$, với mọi $N \ge k$ ta có:

$$0 \le |(S_N, e_k) - (x, e_k)| = |(S_N - x, e_k)| \le \|S_N - x\| \cdot \|e_k\|.$$

Vì $\|e_k\| = \sqrt{(e_k, e_k)} = 1$ và $\lim_{N \to \infty} \|S_N - x\| = 0$, ta thu được $\lim_{N \to \infty} (S_N, e_k) = (x, e_k)$.

Kết hợp với $(S_N, e_k) = c_k$ với mọi $N \ge k$, qua giới hạn khi $N \to \infty$ ta suy ra:

$$(x, e_k) = \lim_{N \to \infty} (S_N, e_k) = c_k.$$

Vì $k \in \mathbb{N}^*$ bất kỳ nên $c_n = (x, e_n)$ với mọi $n \ge 1$, tức là $c_n$ là các hệ số Fourier của $x$ đối với hệ trực chuẩn $\{e_n\}_{n=1}^\infty$.

**Bước 3: Chứng minh đẳng thức Parseval $\sum_{n=1}^\infty c_n^2 = \|x\|^2$.**

Với mọi $N \in \mathbb{N}^*$, tính trực tiếp $\|S_N\|^2$ bằng tính song tuyến tính và tính trực chuẩn của $\{e_n\}_{n=1}^\infty$:

$$\|S_N\|^2 = (S_N, S_N) = \left(\sum_{n=1}^N c_n e_n, \sum_{k=1}^N c_k e_k\right) = \sum_{n=1}^N \sum_{k=1}^N c_n c_k (e_n, e_k) = \sum_{n=1}^N c_n^2.$$

Mặt khác, theo bất đẳng thức tam giác ngược trong không gian định chuẩn $H$, ta có:

$$0 \le \left|\|S_N\| - \|x\|\right| \le \|S_N - x\| \xrightarrow{N \to \infty} 0,$$

nên $\lim_{N \to \infty} \|S_N\| = \|x\|$, kéo theo $\lim_{N \to \infty} \|S_N\|^2 = \|x\|^2$. Do đó:

$$\|x\|^2 = \lim_{N \to \infty} \|S_N\|^2 = \lim_{N \to \infty} \sum_{n=1}^N c_n^2 = \sum_{n=1}^\infty c_n^2.$$

*(Ghi chú: Nếu trong trường hợp xét thêm giả thiết $\{e_n\}_{n=1}^\infty$ là hệ trực chuẩn đầy đủ thì phần tử $x \in H$ thỏa mãn điều kiện trên là duy nhất; ở đây đề bài không giả thiết tính đầy đủ của $\{e_n\}_{n=1}^\infty$, nhưng sự tồn tại của $x = \sum_{n=1}^\infty c_n e_n \in H$ thỏa mãn $c_n = (x, e_n)$ và đẳng thức $\|x\|^2 = \sum_{n=1}^\infty c_n^2$ vẫn đúng hoàn toàn như đã chứng minh ở trên.)*

---

### Câu 4 (2 điểm)

#### 1. Đề bài
Cho hàm số $\varphi : [0, 1] \to \mathbb{R}$ liên tục. CMR ánh xạ $A : C_{[0,1]} \to C_{[0,1]}$ xác định bởi $(Ax)(t) = \varphi(t)x(t), t \in [0, 1]$ là một toán tử tuyến tính bị chặn và tính $\|A\|$.

#### 2. Kiến thức sử dụng
- **Không gian định chuẩn $C_{[0,1]}$ (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.1, trang 9 & trang 13; Bản đồ kiến thức mục 105):** $C_{[0,1]}$ (hay $C[0, 1]$) là không gian các hàm số thực liên tục trên đoạn $[0, 1]$ (trên trường vô hướng $\mathbb{R}$), được trang bị chuẩn chuẩn mực (chuẩn $\sup$ / chuẩn đều):
  
  $$\|x\| = \max_{t \in [0, 1]} |x(t)| = \sup_{t \in [0, 1]} |x(t)|.$$

- **Toán tử tuyến tính bị chặn và chuẩn toán tử (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 2.1–2.2, trang 21, 25, 27; Bản đồ kiến thức mục 115, 118–119, 121):**
  - Toán tử tuyến tính $A : X \to X$ bị chặn nếu tồn tại $M > 0$ sao cho $\|Ax\| \le M\|x\|$ với mọi $x \in X$.
  - Chuẩn của toán tử $A$ là số $K \ge 0$ bé nhất thỏa mãn $\|Ax\| \le K\|x\|$ ($\forall x \in X$), đồng thời (khi $X \neq \{0\}$):
    
    $$\|A\| = \sup_{x \neq 0} \frac{\|Ax\|}{\|x\|} = \sup_{\|x\| = 1} \|Ax\|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Đây chính là **Ví dụ 9** trong `Tuan_9-11.Kgian_dinh_chuan.pdf` (mục 2.2, trang 27) — bài toán tính chuẩn của toán tử nhân trên $C_{[0,1]}$.
- **Hướng tư duy:**
  1. Nêu rõ chuẩn đang xét trên $C_{[0,1]}$ là chuẩn đều $\|x\| = \max_{t \in [0, 1]} |x(t)|$.
  2. Kiểm tra tính **xác định tốt** của $A$: $x, \varphi \in C_{[0,1]} \implies Ax = \varphi \cdot x \in C_{[0,1]}$.
  3. Kiểm tra **tính tuyến tính** của $A$: $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$.
  4. Chứng minh **tính bị chặn** và đánh giá **cận trên** $\|Ax\| \le \|\varphi\| \cdot \|x\| \implies \|A\| \le \|\varphi\|$ (lưu ý giải thích rõ trường hợp $\varphi \equiv 0$ vẫn tồn tại $M = \|\varphi\| + 1 > 0$ để thỏa mãn $\exists M > 0$ như định nghĩa ở Câu 2).
  5. Chỉ ra cụ thể **phần tử đạt dấu bằng**: $x_0(t) \equiv 1$ trên $[0, 1]$ ($x_0 \in C_{[0,1]}$, $\|x_0\| = 1 \neq 0$, $\|Ax_0\| = \|\varphi\|$) để suy ra $\|A\| \ge \|\varphi\|$, kết luận $\|A\| = \|\varphi\|$.
- **Lỗi dễ mất điểm:** Quên nêu rõ chuẩn sử dụng trên $C_{[0,1]}$; quên chứng minh $Ax \in C_{[0,1]}$ và tính tuyến tính của $A$; hoặc chỉ suy ra $\|A\| \le \|\varphi\|$ mà quên chỉ ra hàm thử $x_0(t) = 1$ để chứng minh $\|A\| \ge \|\varphi\|$.

#### 4. Lời giải chuẩn tự luận

Xét không gian định chuẩn thực $C_{[0,1]}$ gồm các hàm số thực liên tục trên $[0, 1]$, trang bị chuẩn chuẩn mực (chuẩn đều):

$$\|x\| = \max_{t \in [0, 1]} |x(t)|, \quad \forall x \in C_{[0,1]}.$$

Vì $\varphi : [0, 1] \to \mathbb{R}$ liên tục trên đoạn compact $[0, 1]$ nên $\varphi \in C_{[0,1]}$ và $|\varphi(t)|$ đạt giá trị lớn nhất trên $[0, 1]$, tức là $\|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)| < +\infty$.

**1. Kiểm tra ánh xạ $A$ xác định tốt và tuyến tính:**

- *Tính xác định tốt:* Với mỗi $x \in C_{[0,1]}$, cả $\varphi$ và $x$ đều liên tục trên $[0, 1]$, nên tích $(Ax)(t) = \varphi(t)x(t)$ cũng là một hàm số thực liên tục trên $[0, 1]$. Suy ra $Ax \in C_{[0,1]}$, tức là $A : C_{[0,1]} \to C_{[0,1]}$ xác định tốt.
- *Tính tuyến tính:* Với mọi $x, y \in C_{[0,1]}$ và mọi $\alpha, \beta \in \mathbb{R}$, tại mỗi $t \in [0, 1]$ ta có:
  
  $$\bigl(A(\alpha x + \beta y)\bigr)(t) = \varphi(t)\bigl(\alpha x(t) + \beta y(t)\bigr) = \alpha \varphi(t)x(t) + \beta \varphi(t)y(t) = \alpha (Ax)(t) + \beta (Ay)(t) = (\alpha Ax + \beta Ay)(t).$$
  
  Do đó $A(\alpha x + \beta y) = \alpha Ax + \beta Ay$, nghĩa là $A$ là một toán tử tuyến tính trên $C_{[0,1]}$.

**2. Chứng minh $A$ bị chặn và đánh giá cận trên của $\|A\|$:**

Với mọi $x \in C_{[0,1]}$ và mọi $t \in [0, 1]$, ta có $|x(t)| \le \max_{s \in [0, 1]} |x(s)| = \|x\|$ và $|\varphi(t)| \le \max_{s \in [0, 1]} |\varphi(s)| = \|\varphi\|$, nên:

$$|(Ax)(t)| = |\varphi(t) x(t)| = |\varphi(t)| \cdot |x(t)| \le \|\varphi\| \cdot \|x\|, \quad \forall t \in [0, 1].$$

Lấy giá trị lớn nhất theo $t \in [0, 1]$ ở hai vế, ta thu được:

$$\|Ax\| = \max_{t \in [0, 1]} |(Ax)(t)| \le \|\varphi\| \cdot \|x\|, \quad \forall x \in C_{[0,1]}. \quad (*)$$

Từ $(*)$, đặt $M = \|\varphi\| + 1 > 0$, ta có $\|Ax\| \le \|\varphi\|\|x\| \le M\|x\|$ với mọi $x \in C_{[0,1]}$ (cách chọn $M = \|\varphi\| + 1 > 0$ bảo đảm tồn tại hằng số dương $M > 0$ ngay cả khi $\varphi \equiv 0$). Vậy $A$ là toán tử tuyến tính bị chặn trên $C_{[0,1]}$.

Hơn nữa, theo định nghĩa chuẩn toán tử $\|A\| = \inf\{K \ge 0 \mid \|Ax\| \le K\|x\|, \; \forall x \in C_{[0,1]}\}$, từ $(*)$ và $\|\varphi\| \ge 0$ ta suy ra:

$$\|A\| \le \|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)|.$$

**3. Đánh giá cận dưới và kết luận $\|A\|$:**

Xét hàm hằng $x_0 : [0, 1] \to \mathbb{R}$ xác định bởi:

$$x_0(t) = 1, \quad \forall t \in [0, 1].$$

Rõ ràng $x_0$ là hàm liên tục trên $[0, 1]$ nên $x_0 \in C_{[0,1]}$, với chuẩn:

$$\|x_0\| = \max_{t \in [0, 1]} |1| = 1 \neq 0.$$

Ảnh của $x_0$ qua toán tử $A$ là $(Ax_0)(t) = \varphi(t) \cdot 1 = \varphi(t)$ với mọi $t \in [0, 1]$, hay $Ax_0 = \varphi$, suy ra $\|Ax_0\| = \|\varphi\|$. Theo công thức chuẩn của toán tử:

$$\|A\| = \sup_{x \in C_{[0,1]} \setminus \{0\}} \frac{\|Ax\|}{\|x\|} \ge \frac{\|Ax_0\|}{\|x_0\|} = \frac{\|\varphi\|}{1} = \|\varphi\|.$$

Kết hợp hai bất đẳng thức $\|A\| \le \|\varphi\|$ và $\|A\| \ge \|\varphi\|$, ta kết luận:

$$\|A\| = \|\varphi\| = \max_{t \in [0, 1]} |\varphi(t)|.$$

---

### Câu 5 (2 điểm)

#### 1. Đề bài
Giả sử $X$ là một không gian Banach, $A : X \to X$ tuyến tính liên tục và $A^2 = 0$. Toán tử $A$ có giá trị riêng khác không hay không?

#### 2. Kiến thức sử dụng
- **Không gian Banach và toán tử tuyến tính liên tục (`Tuan_9-11.Kgian_dinh_chuan.pdf`, Chương 3, mục 1.2 & 2.1; Bản đồ kiến thức mục 108, 114–115):** $(X, \|\cdot\|)$ là không gian Banach trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (mặc định $\mathbb{K} = \mathbb{R}$ theo giáo trình HUST); $A^2 = A \circ A : X \to X$ là toán tử hợp thành xác định bởi $A^2 x = A(Ax)$ với mọi $x \in X$. Ký hiệu $A^2 = 0$ nghĩa là $A^2 x = 0$ với mọi $x \in X$.
- **Giá trị riêng và vector riêng (`Tuan_12-15_Khong_gian_Hilbert.pdf`, Chương 4, mục 3.1, trang 38; Bản đồ kiến thức mục 173):** Cho toán tử tuyến tính $A : X \to X$. Số vô hướng $\lambda \in \mathbb{K}$ được gọi là một *giá trị riêng* của $A$ nếu tồn tại vector $x \in X$, $x \neq 0$ (gọi là *vector riêng* ứng với $\lambda$) sao cho:
  
  $$Ax = \lambda x.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Nhận dạng bài toán:** Bài toán kiểm tra định nghĩa giá trị riêng và tính chất toán tử lũy linh bậc $2$ ($A^2 = 0$).
- **Hướng tư duy:**
  - Trả lời thẳng câu hỏi: **Không**, toán tử $A$ **không có giá trị riêng nào khác $0$**.
  - Chứng minh bằng phản chứng: giả sử tồn tại giá trị riêng $\lambda \neq 0$ với vector riêng $x \neq 0$ thỏa mãn $Ax = \lambda x$.
  - Tác động $A$ lên cả hai vế của $Ax = \lambda x$ để tính $A^2 x = \lambda^2 x$, đối chiếu với giả thiết $A^2 = 0$ thu được $\lambda^2 x = 0$.
  - Từ tính chất không gian vector với $x \neq 0$, suy ra $\lambda^2 = 0 \implies \lambda = 0$, mâu thuẫn.
  - Bổ sung một nhận xét ngắn về khả năng có giá trị riêng $\lambda = 0$ (khi $X \neq \{0\}$) để làm rõ cấu trúc phổ điểm của $A$.
- **Lỗi dễ mất điểm:** Quên nêu điều kiện $x \neq 0$ trong định nghĩa vector riêng (mà nếu $x = 0$ thì mọi $\lambda$ đều thỏa mãn $A(0) = \lambda \cdot 0$, nên bước rút $\lambda^2 = 0$ từ $\lambda^2 x = 0$ bắt buộc phải viện dẫn $x \neq 0$); hoặc nhầm lẫn giá trị riêng với phần tử thuộc phổ liên tục/phần dư (ở đây đề chỉ hỏi *giá trị riêng*).

#### 4. Lời giải chuẩn tự luận

**Trả lời:** **Không.** Toán tử $A$ **không có giá trị riêng nào khác $0$**.

**Chứng minh:**

Giả sử $X$ là không gian Banach trên trường vô hướng $\mathbb{K} \in \{\mathbb{R}, \mathbb{C}\}$ (với $\mathbb{K} = \mathbb{R}$ theo giáo trình chuẩn).

Giả sử phản chứng rằng toán tử $A$ có một giá trị riêng $\lambda \in \mathbb{K}$ với $\lambda \neq 0$.

Theo định nghĩa giá trị riêng, tồn tại một vector riêng $x \in X$, $x \neq 0$ sao cho:

$$Ax = \lambda x.$$

Tác động toán tử $A$ vào hai vế của đẳng thức trên và sử dụng tính tuyến tính của $A$, ta có:

$$A^2 x = A(Ax) = A(\lambda x) = \lambda (Ax) = \lambda (\lambda x) = \lambda^2 x.$$

Mặt khác, theo giả thiết $A^2 = 0$ (tức $A^2$ là toán tử không biến mọi phần tử của $X$ thành vector $0$), ta có:

$$A^2 x = 0.$$

Từ hai đẳng thức trên, suy ra:

$$\lambda^2 x = 0.$$

Vì $x \neq 0$ trong không gian vector $X$ trên trường $\mathbb{K}$, nên bắt buộc phải có $\lambda^2 = 0$ (thật vậy, nếu $\lambda^2 \neq 0$ thì nhân hai vế với nghịch đảo $(\lambda^2)^{-1} \in \mathbb{K}$ ta sẽ được $x = (\lambda^2)^{-1}(\lambda^2 x) = (\lambda^2)^{-1} \cdot 0 = 0$, vô lý).

Từ $\lambda^2 = 0$ suy ra $\lambda = 0$, điều này mâu thuẫn với giả thiết $\lambda \neq 0$.

**Kết luận:** Toán tử $A$ **không có giá trị riêng khác $0$**.

*(Nhận xét bổ sung: Giá trị riêng duy nhất có thể có của $A$ là $\lambda = 0$. Cụ thể, nếu $X = \{0\}$ thì không tồn tại vector $x \neq 0$ nên $A$ không có giá trị riêng nào; còn nếu $X \neq \{0\}$ thì $\lambda = 0$ luôn là giá trị riêng của $A$, vì: nếu $A = 0$ thì mọi $x \in X \setminus \{0\}$ đều thỏa $Ax = 0 \cdot x$; còn nếu $A \neq 0$ thì tồn tại $y \in X$ sao cho $x_0 = Ay \neq 0$, khi đó $Ax_0 = A(Ay) = A^2 y = 0 = 0 \cdot x_0$, nên $x_0$ là vector riêng ứng với $\lambda = 0$.)*
