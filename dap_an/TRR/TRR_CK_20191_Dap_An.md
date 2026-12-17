# Đáp Án Chi Tiết — Kỳ 20191 (Đề 1) — Toán Rời Rạc (MI3010)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Toán rời rạc (MI3010)\Cuối kỳ\TRR_CK_20191.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\TRR\` và `Toan_roi_rac_Tong_hop_knowledge_map.html`

---

## Đề 1 — Kỳ 20191 (`TRR_CK_20191.pdf`)

### Câu 1

#### 1. Đề bài
Gọi $E$ là tập các số nguyên dương chia cho $3$ dư $1$. Chứng minh rằng $E$ là tập đếm được.

#### 2. Kiến thức sử dụng
- **Lực lượng tập hợp, đơn ánh, toàn ánh, song ánh (`01_Set_rel_map.pdf`, Mục 1 & Mục 11):**
  - Ánh xạ $f: X \to Y$ là **đơn ánh** nếu với mọi $x_1, x_2 \in X$, $f(x_1) = f(x_2) \implies x_1 = x_2$.
  - Ánh xạ $f: X \to Y$ là **toàn ánh** nếu $f(X) = Y$, tức với mọi $y \in Y$ đều tồn tại $x \in X$ sao cho $f(x) = y$.
  - Ánh xạ $f: X \to Y$ là **song ánh** nếu $f$ vừa là đơn ánh vừa là toàn ánh.
- **Tập đếm được (vô hạn đếm được):** Tập hợp $A$ được gọi là *đếm được* nếu $A$ hữu hạn hoặc tồn tại một song ánh từ tập số nguyên dương $\mathbb{N}^* = \{1, 2, 3, \dots\}$ (hoặc tập số tự nhiên $\mathbb{N} = \{0, 1, 2, \dots\}$) vào $A$ (tức $A$ có cùng lực lượng với $\mathbb{N}^*$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Yêu cầu chứng minh một tập số vô hạn cho bởi tính chất số học là tập đếm được.
- **Hướng tư duy:**
  1. Biểu diễn tường minh tập $E$ dưới dạng tập hợp: $E = \{1, 4, 7, 10, \dots\} = \{3n - 2 \mid n \in \mathbb{N}^*\}$.
  2. Xây dựng ánh xạ tường minh $f: \mathbb{N}^* \to E$ bởi công thức $f(n) = 3n - 2$.
  3. Kiểm tra chặt chẽ $3$ ý: ánh xạ xác định tốt ($f(n) \in E$ với mọi $n \in \mathbb{N}^*$), $f$ là đơn ánh và $f$ là toàn ánh, từ đó kết luận $f$ là song ánh.
- **Lỗi dễ mất điểm:** Chỉ liệt kê vài phần tử đầu $1, 4, 7, \dots$ rồi kết luận "đếm được" mà không chỉ ra công thức ánh xạ tường minh; hoặc quên kiểm tra điều kiện $f(n) \in E$ và tính toàn ánh.

#### 4. Lời giải chuẩn tự luận

Theo giả thiết, $E$ là tập các số nguyên dương chia cho $3$ dư $1$. Mỗi số nguyên dương $y \in E$ có dạng $y = 3k + 1$ với $k$ là số nguyên không âm ($k \in \{0, 1, 2, \dots\}$). Do đó:

$$E = \{3k + 1 \mid k \in \mathbb{N},\; k \ge 0\} = \{1, 4, 7, 10, \dots\}.$$

Xét tập số nguyên dương $\mathbb{N}^* = \{1, 2, 3, \dots\}$ và ánh xạ $f: \mathbb{N}^* \to E$ xác định bởi:

$$f(n) = 3n - 2, \quad \forall n \in \mathbb{N}^*.$$

Ta kiểm tra các điều kiện để $f$ là một song ánh:

1. **Tính xác định tốt ($f(n) \in E$ với mọi $n \in \mathbb{N}^*$):**  
   Với mọi $n \in \mathbb{N}^*$, ta có $n \ge 1$, suy ra $n - 1 \ge 0$ và $n - 1 \in \mathbb{Z}$. Khi đó:

   $$f(n) = 3n - 2 = 3(n - 1) + 1 \ge 1.$$

   Vì $f(n)$ là số nguyên dương và viết được dưới dạng $3(n - 1) + 1$, nên $f(n)$ chia cho $3$ dư $1$, tức $f(n) \in E$.

2. **Tính đơn ánh:**  
   Giả sử $n_1, n_2 \in \mathbb{N}^*$ thỏa mãn $f(n_1) = f(n_2)$. Ta có:

   $$3n_1 - 2 = 3n_2 - 2 \implies 3n_1 = 3n_2 \implies n_1 = n_2.$$

   Vậy $f$ là đơn ánh.

3. **Tính toàn ánh:**  
   Lấy bất kỳ phần tử $y \in E$. Vì $y$ là số nguyên dương chia cho $3$ dư $1$, tồn tại số nguyên không âm $k \ge 0$ sao cho $y = 3k + 1$.  
   Đặt $n = k + 1$. Vì $k \ge 0$ và $k \in \mathbb{Z}$, ta có $n \ge 1$ và $n \in \mathbb{N}^*$. Khi đó:

   $$f(n) = 3(k + 1) - 2 = 3k + 1 = y.$$

   Vậy mọi phần tử $y \in E$ đều có tạo ảnh $n \in \mathbb{N}^*$, suy ra $f$ là toàn ánh.

Vì $f: \mathbb{N}^* \to E$ vừa là đơn ánh vừa là toàn ánh, nên $f$ là một **song ánh** từ tập số nguyên dương $\mathbb{N}^*$ lên $E$. Do đó $E$ có cùng lực lượng với $\mathbb{N}^*$, hay $E$ là **tập đếm được** (vô hạn đếm được).

---

### Câu 2

#### 1. Đề bài
Có $15$ hộp bánh chia cho $3$ bạn Mơ, Mận, Đào với yêu cầu: Mơ nhận được ít nhất $4$ hộp bánh, Mận nhận được ít nhất $2$ hộp bánh và không quá $5$ hộp bánh, Đào nhận được ít nhất $5$ hộp bánh. Hỏi có bao nhiêu cách chia như vậy?

#### 2. Kiến thức sử dụng
- **Bài toán chia kẹo Euler / Tổ hợp lặp (`02_Counting.pdf`, Mục 20):** Số nghiệm nguyên không âm của phương trình $y_1 + y_2 + \dots + y_k = m$ là số tổ hợp lặp chập $m$ của $k$ phần tử:

  $$C_{m + k - 1}^{k - 1} = C_{m + k - 1}^m.$$

- **Nguyên lý bù trừ (`02_Counting.pdf`, Mục 17):** Nếu $U$ là tập hữu hạn và $A \subseteq U$, thì số phần tử của $U$ không thuộc $A$ là $|U \setminus A| = |U| - |A|$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm số cách chia $15$ vật giống nhau (hộp bánh) cho $3$ người phân biệt với ràng buộc cận dưới cho cả $3$ người và cận trên cho $1$ người (Mận $\le 5$).
- **Hướng tư duy:**
  1. Gọi $x_1, x_2, x_3$ lần lượt là số hộp bánh của Mơ, Mận, Đào; thiết lập phương trình $x_1 + x_2 + x_3 = 15$ cùng điều kiện $x_1 \ge 4$, $2 \le x_2 \le 5$, $x_3 \ge 5$.
  2. Đổi biến $y_1 = x_1 - 4$, $y_2 = x_2 - 2$, $y_3 = x_3 - 5$ để đưa về nghiệm nguyên không âm của $y_1 + y_2 + y_3 = 4$ với ràng buộc trên $y_2 \le 3$.
  3. Dùng công thức tổ hợp lặp đếm tổng số nghiệm không âm, rồi trừ đi số nghiệm vi phạm điều kiện $y_2 \ge 4$.
- **Lỗi dễ mất điểm:** Quên trừ cận dưới trước khi dùng tổ hợp lặp; hoặc đổi biến sai cận trên của $y_2$ (nhầm $y_2 \le 5$ thay vì $y_2 = x_2 - 2 \le 3$).

#### 4. Lời giải chuẩn tự luận

Gọi $x_1, x_2, x_3 \in \mathbb{N}$ lần lượt là số hộp bánh chia cho ba bạn Mơ, Mận và Đào.  
Theo yêu cầu bài toán, bộ $(x_1, x_2, x_3)$ phải thỏa mãn:

$$\begin{cases} x_1 + x_2 + x_3 = 15 \\ x_1 \ge 4,\quad 2 \le x_2 \le 5,\quad x_3 \ge 5. \end{cases}$$

Đặt các biến phụ không âm:

$$y_1 = x_1 - 4, \quad y_2 = x_2 - 2, \quad y_3 = x_3 - 5.$$

Khi đó $y_1, y_2, y_3 \in \mathbb{N}$ (tức $y_i \ge 0$), điều kiện $x_2 \le 5$ trở thành $y_2 \le 3$, và phương trình tổng trở thành:

$$(y_1 + 4) + (y_2 + 2) + (y_3 + 5) = 15 \iff y_1 + y_2 + y_3 = 4.$$

Gọi $U$ là tập tất cả các nghiệm nguyên không âm $(y_1, y_2, y_3)$ của phương trình $y_1 + y_2 + y_3 = 4$, và gọi $A \subseteq U$ là tập các nghiệm vi phạm điều kiện $y_2 \le 3$, tức là thỏa mãn $y_2 \ge 4$.

- **Tính $|U|$:** Số nghiệm nguyên không âm của $y_1 + y_2 + y_3 = 4$ là số tổ hợp lặp chập $4$ của $3$ phần tử:

  $$|U| = C_{4 + 3 - 1}^{3 - 1} = C_6^2 = \frac{6 \times 5}{2} = 15.$$

- **Tính $|A|$:** Với nghiệm thuộc $A$, ta có $y_2 \ge 4$. Đặt $z_2 = y_2 - 4 \ge 0$, phương trình trở thành:

  $$y_1 + z_2 + y_3 = 4 - 4 = 0, \quad y_1, z_2, y_3 \ge 0.$$

  Số nghiệm nguyên không âm của phương trình này là:

  $$|A| = C_{0 + 3 - 1}^{3 - 1} = C_2^2 = 1$$

  (ứng với nghiệm duy nhất $y_1 = 0, y_2 = 4, y_3 = 0$).

- **Số cách chia thỏa mãn yêu cầu:** Áp dụng nguyên lý bù trừ, số nghiệm thỏa mãn đồng thời $y_1, y_2, y_3 \ge 0$ và $y_2 \le 3$ là:

  $$|U \setminus A| = |U| - |A| = 15 - 1 = 14.$$

*(Kiểm tra lại bằng cách liệt kê theo $x_2 \in \{2, 3, 4, 5\}$: tương ứng $y_2 \in \{0, 1, 2, 3\}$, phương trình $y_1 + y_3 = 4 - y_2$ lần lượt có $5, 4, 3, 2$ nghiệm, tổng là $5 + 4 + 3 + 2 = 14$ cách.)*

**Kết luận:** Có tất cả **$14$ cách** chia bánh thỏa mãn yêu cầu đề bài.

---

### Câu 3

#### 1. Đề bài
Có bao nhiêu xâu nhị phân có độ dài bằng $15$ hoặc bắt đầu bởi năm số $1$ hoặc kết thúc bởi bốn số $0$?

#### 2. Kiến thức sử dụng
- **Nguyên lý nhân (`02_Counting.pdf`, Mục 16):** Nếu một công việc gồm $k$ bước liên tiếp, bước thứ $i$ có $n_i$ cách thực hiện, thì có $n_1 \cdot n_2 \cdots n_k$ cách hoàn thành công việc. Số xâu nhị phân độ dài $m$ là $2^m$.
- **Nguyên lý bù trừ cho $2$ tập hợp (`02_Counting.pdf`, Mục 17):** Với hai tập hợp hữu hạn $A$ và $B$:

  $$|A \cup B| = |A| + |B| - |A \cap B|.$$

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đếm các xâu nhị phân có độ dài cố định ($n = 15$) thỏa mãn ít nhất một trong hai điều kiện đầu hoặc cuối (*"hoặc ... hoặc ..."*).
- **Hướng tư duy:**
  1. Gọi $A$ là tập các xâu nhị phân độ dài $15$ bắt đầu bởi `11111`, và $B$ là tập các xâu nhị phân độ dài $15$ kết thúc bởi `0000`.
  2. Tính $|A|$, $|B|$, và $|A \cap B|$ (kiểm tra tổng độ dài tiền tố và hậu tố $5 + 4 = 9 \le 15$ để chắc chắn hai phần không chồng lấn).
  3. Áp dụng nguyên lý bù trừ để tính $|A \cup B|$.
- **Lỗi dễ mất điểm:** Quên trừ phần giao $|A \cap B|$ (đếm lặp hai lần các xâu vừa bắt đầu bằng $5$ số $1$ vừa kết thúc bằng $4$ số $0$); hoặc nhầm độ dài tự do ở $A \cap B$.

#### 4. Lời giải chuẩn tự luận

Gọi $U$ là tập hợp tất cả các xâu nhị phân độ dài $15$. Xét hai tập con của $U$:
- $A$: tập các xâu nhị phân độ dài $15$ bắt đầu bởi năm số $1$ (tức có dạng `11111xxxxxxxxxx`).
- $B$: tập các xâu nhị phân độ dài $15$ kết thúc bởi bốn số $0$ (tức có dạng `xxxxxxxxxxx0000`).

Tập các xâu cần đếm chính là $A \cup B$. Ta tính lực lượng từng tập:

1. **Tính $|A|$:**  
   Năm bit đầu tiên đã cố định là `11111`. Còn lại $15 - 5 = 10$ vị trí tự do, mỗi vị trí có $2$ cách chọn bit ($0$ hoặc $1$). Theo nguyên lý nhân:

   $$|A| = 2^{10} = 1024.$$

2. **Tính $|B|$:**  
   Bốn bit cuối cùng đã cố định là `0000`. Còn lại $15 - 4 = 11$ vị trí tự do, mỗi vị trí có $2$ cách chọn bit. Theo nguyên lý nhân:

   $$|B| = 2^{11} = 2048.$$

3. **Tính $|A \cap B|$:**  
   Một xâu thuộc $A \cap B$ vừa bắt đầu bởi `11111` ($5$ bit đầu), vừa kết thúc bởi `0000` ($4$ bit cuối). Vì $5 + 4 = 9 \le 15$ nên $5$ bit đầu và $4$ bit cuối hoàn toàn tách rời, chỉ còn $15 - 5 - 4 = 6$ vị trí ở giữa tự do (dạng `11111xxxxxx0000`). Theo nguyên lý nhân:

   $$|A \cap B| = 2^6 = 64.$$

Áp dụng nguyên lý bù trừ cho hai tập hợp $A$ và $B$:

$$|A \cup B| = |A| + |B| - |A \cap B| = 2^{10} + 2^{11} - 2^6 = 1024 + 2048 - 64 = 3008.$$

**Kết luận:** Có tất cả **$3008$** xâu nhị phân thỏa mãn yêu cầu đề bài.

---

### Câu 4

#### 1. Đề bài
Giải bài toán cái túi bằng phương pháp nhánh cận:

$$f(x) = 40x_1 + 42x_2 + 15x_3 + 6x_4 \to \max$$

với điều kiện $5x_1 + 6x_2 + 3x_3 + 2x_4 \le 10$ và $x_i \in \mathbb{Z}^+$.

#### 2. Kiến thức sử dụng
- **Mô hình bài toán xếp ba lô không giới hạn số lượng chọn mỗi vật (`06_Optimizing.pdf`, Mục 68 & Mục 70, trang 22–26):**

  $$f^* = \max \left\{ f(x) = \sum_{i=1}^n c_i x_i \;\middle|\; \sum_{i=1}^n a_i x_i \le b,\; x_i \in \mathbb{Z}^+ = \{0, 1, 2, \dots\} \right\}.$$

  *(Lưu ý quy ước ký hiệu: Trong bài toán này, $x_i \in \mathbb{Z}^+ = \{0, 1, 2, \dots\}$ là tập các số nguyên không âm — khớp với ký hiệu $X^+ / \mathbb{N}$ trong bài giảng; nếu đòi hỏi $x_i \ge 1$ với mọi $i$ thì tổng trọng lượng tối thiểu là $5 + 6 + 3 + 2 = 16 > 10$, bài toán sẽ vô nghiệm).*
- **Sắp xếp theo giá trị riêng và hàm cận trên (`06_Optimizing.pdf`, trang 25–26):**
  Các đồ vật được sắp theo thứ tự không tăng của giá trị sử dụng trên một đơn vị trọng lượng:

  $$\frac{c_1}{a_1} \ge \frac{c_2}{a_2} \ge \dots \ge \frac{c_n}{a_n}.$$

  Với phương án bộ phận cấp $k$ là $(x_1, \dots, x_k)$ ($1 \le k < n$):
  - Giá trị đã xếp được: $\sigma_k = \sum_{i=1}^k c_i x_i$.
  - Sức chứa còn lại: $b_k = b - \sum_{i=1}^k a_i x_i$.
  - Cận trên của nhánh $(x_1, \dots, x_k)$:

    $$g(x_1, \dots, x_k) = \sigma_k + b_k \cdot \frac{c_{k+1}}{a_{k+1}}.$$

  Tại bước duyệt sâu, nếu $g(x_1, \dots, x_k) \le \bar{f}$ (với $\bar{f}$ là kỷ lục hiện tại của bài toán $\max$), ta **cắt nhánh** vì mọi phương án mở rộng trên nhánh đó đều không thể vượt qua kỷ lục $\bar{f}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Bài toán cái túi tìm $\max$ có $4$ biến nguyên không âm, yêu cầu giải bằng thuật toán nhánh cận.
- **Hướng tư duy:**
  1. Kiểm tra tỷ số $\dfrac{c_i}{a_i}$ cho cả $4$ đồ vật để xác nhận thứ tự biến đã được sắp giảm dần chưa.
  2. Duyệt cây tìm kiếm theo chiều sâu từ $x_1$ đến $x_4$; ở mỗi mức $k$, thử các giá trị nguyên $x_k$ từ $\lfloor b_{k-1} / a_k \rfloor$ giảm dần về $0$ để nhanh chóng tìm được phương án tốt làm kỷ lục $\bar{f}$.
  3. Lập bảng mô phỏng chạy tay từng nút của cây nhánh cận gồm $\sigma_k$, $b_k$, cận trên $g$, kỷ lục $\bar{f}$ và quyết định mở rộng hay cắt nhánh.
- **Lỗi dễ mất điểm:** Quên kiểm tra thứ tự $\dfrac{c_i}{a_i}$; nhầm điều kiện cắt nhánh của bài toán $\max$ ($g \le \bar{f}$ thay vì $g \ge \bar{f}$); hoặc không lập bảng mô phỏng từng bước của thuật toán.

#### 4. Lời giải chuẩn tự luận

Ta có sức chứa tối đa của túi là $b = 10$, các hệ số giá trị $c = (40, 42, 15, 6)$ và trọng lượng $a = (5, 6, 3, 2)$.

Tính giá trị trên một đơn vị trọng lượng của từng đồ vật:

$$\frac{c_1}{a_1} = \frac{40}{5} = 8, \quad \frac{c_2}{a_2} = \frac{42}{6} = 7, \quad \frac{c_3}{a_3} = \frac{15}{3} = 5, \quad \frac{c_4}{a_4} = \frac{6}{2} = 3.$$

Vì $\dfrac{c_1}{a_1} > \dfrac{c_2}{a_2} > \dfrac{c_3}{a_3} > \dfrac{c_4}{a_4}$ ($8 > 7 > 5 > 3$), thứ tự các đồ vật $x_1, x_2, x_3, x_4$ đã được sắp giảm dần theo giá trị riêng nên không cần đổi thứ tự biến.

Công thức tính cận trên tại nút nội $(x_1, \dots, x_k)$ ($k \in \{1, 2, 3\}$) là:

$$g(x_1, \dots, x_k) = \sigma_k + b_k \cdot \frac{c_{k+1}}{a_{k+1}}, \quad \text{với } \sigma_k = \sum_{i=1}^k c_i x_i,\; b_k = 10 - \sum_{i=1}^k a_i x_i.$$

Khởi tạo kỷ lục ban đầu $\bar{f} = -\infty$ (chưa có phương án $\bar{x}$). Tại mỗi bước, ta thử $x_k$ theo thứ tự từ giá trị lớn nhất có thể $\left\lfloor \dfrac{b_{k-1}}{a_k} \right\rfloor$ về $0$.

**Bảng mô phỏng chạy tay thuật toán Nhánh cận:**

| Bước | Nút / Phương án bộ phận | $\sigma_k$ | $b_k$ | Giá trị cận $g$ (hoặc $f$) | Kỷ lục $\bar{f}$ (sau bước) | Trạng thái & Giải thích |
| :--- | :--- | :---: | :---: | :--- | :---: | :--- |
| 0 | Nút gốc $\emptyset$ | $0$ | $10$ | $g(\emptyset) = 0 + 10 \cdot 8 = 80$ | $-\infty$ | Mở rộng phân nhánh $x_1 \in \{2, 1, 0\}$ (do $\lfloor 10/5 \rfloor = 2$) |
| 1 | $(x_1) = (2)$ | $80$ | $0$ | $g(2) = 80 + 0 \cdot 7 = 80$ | $-\infty$ | $g = 80 > -\infty \implies$ Mở rộng $x_2 \in \{0\}$ (do $\lfloor 0/6 \rfloor = 0$) |
| 2 | $(x_1, x_2) = (2, 0)$ | $80$ | $0$ | $g(2, 0) = 80 + 0 \cdot 5 = 80$ | $-\infty$ | $g = 80 > -\infty \implies$ Mở rộng $x_3 \in \{0\}$ (do $\lfloor 0/3 \rfloor = 0$) |
| 3 | $(x_1, x_2, x_3) = (2, 0, 0)$ | $80$ | $0$ | $g(2, 0, 0) = 80 + 0 \cdot 3 = 80$ | $-\infty$ | $g = 80 > -\infty \implies$ Mở rộng $x_4 \in \{0\}$ (do $\lfloor 0/2 \rfloor = 0$) |
| 4 | Lá $(2, 0, 0, 0)$ | $80$ | $0$ | $f(2, 0, 0, 0) = 80$ | $80$ | Nghiệm chấp nhận được, cập nhật kỷ lục $\bar{f} = 80,\; \bar{x} = (2, 0, 0, 0)$ |
| 5 | $(x_1) = (1)$ | $40$ | $5$ | $g(1) = 40 + 5 \cdot 7 = 75$ | $80$ | $g(1) = 75 \le \bar{f} = 80 \implies$ **Cắt nhánh** (không mở rộng) |
| 6 | $(x_1) = (0)$ | $0$ | $10$ | $g(0) = 0 + 10 \cdot 7 = 70$ | $80$ | $g(0) = 70 \le \bar{f} = 80 \implies$ **Cắt nhánh** (không mở rộng) |

Vì mọi nhánh xuất phát từ nút gốc đều đã được xét hoặc bị cắt tỉa, thuật toán dừng.

**Kết luận:** Phương án tối ưu của bài toán là $x^* = (2, 0, 0, 0)$ với giá trị lớn nhất của hàm mục tiêu là $f_{\max} = 80$.

---

### Câu 5

#### 1. Đề bài
a) Hai đồ thị sau có đẳng cấu hay không? Chứng minh. *(Đồ thị thứ nhất bên trái gồm $6$ đỉnh; đồ thị thứ hai bên phải gồm $6$ đỉnh như hình vẽ trang 1 đề thi).*

b) Cho $G$ là đơn đồ thị với số đỉnh $n \ge 2$. Biết rằng $G$ tự đồng cấu. Chứng minh rằng $n$ hoặc $n - 1$ chia hết cho $4$.

#### 2. Kiến thức sử dụng
- **Đồ thị đẳng cấu và điều kiện cần (`07_GraphIntro.pdf`, Mục 2e, trang 23–24):** Hai đồ thị $G = (V(G), E(G))$ và $H = (V(H), E(H))$ là *đẳng cấu* nếu tồn tại một song ánh $f: V(G) \to V(H)$ sao cho cạnh $uv \in E(G) \iff f(u)f(v) \in E(H)$.
  - **Điều kiện cần (bất biến đẳng cấu):** Nếu $G \cong H$ thì $|V(G)| = |V(H)|$, $|E(G)| = |E(H)|$, và với mọi $k \ge 0$, số đỉnh bậc $k$ của $G$ bằng số đỉnh bậc $k$ của $H$ (hay dãy bậc của hai đồ thị sau khi sắp xếp là như nhau). Ngoài ra, phép đẳng cấu cũng bảo toàn sự tồn tại chu trình độ dài $L$.
- **Đồ thị đầy đủ và đồ thị bù (`08-Graph.pdf`, Mục 4a–4b, trang 4–5):**
  - Đồ thị đầy đủ $K_n$ có $n$ đỉnh và $\dfrac{n(n-1)}{2}$ cạnh.
  - Cho đơn đồ thị $G = (V, E)$ có $n$ đỉnh, đồ thị bù của $G$ là $\overline{G} = (V, E(K_n) \setminus E)$.
  - **Đồ thị tự đồng cấu (tự bù / self-complementary):** Theo thuật ngữ trong đề thi, đơn đồ thị $G$ được gọi là *tự đồng cấu* (tự đẳng cấu với đồ thị bù của nó) nếu $G \cong \overline{G}$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:**
  - Ý (a): Cho hai đồ thị vô hướng không gắn nhãn hiển thị trên hình vẽ (bản PDF ẩn nhãn), yêu cầu xét tính đẳng cấu.
  - Ý (b): Bài toán chứng minh chia hết dựa trên quan hệ số cạnh của đồ thị và đồ thị bù.
- **Hướng tư duy:**
  - Ở ý (a): Quan sát trực tiếp hình vẽ hai đồ thị, đặt tên lần lượt $6$ đỉnh của đồ thị bên trái ($G_1$) và $6$ đỉnh của đồ thị bên phải ($G_2$) theo vị trí hình học, xác định rõ tập cạnh và bậc của từng đỉnh ở mỗi đồ thị. So sánh dãy bậc (bậc lớn nhất, số đỉnh bậc $3$ và bậc $4$) để chỉ ra chúng vi phạm điều kiện cần của hai đồ thị đẳng cấu.
  - Ở ý (b): Thiết lập phương trình tổng số cạnh $|E(G)| + |E(\overline{G})| = \dfrac{n(n-1)}{2}$, dùng giả thiết $G \cong \overline{G}$ để suy ra $n(n-1) = 4|E(G)|$, rồi dùng tính chất $\gcd(n, n-1) = 1$ để suy ra $4 \mid n$ hoặc $4 \mid (n-1)$.
- **Lỗi dễ mất điểm:** Ở ý (a), chỉ trả lời "không đẳng cấu" mà không thống kê rõ bậc từng đỉnh của cả hai đồ thị; ở ý (b), từ $4 \mid n(n-1)$ suy thẳng ra $4 \mid n$ hoặc $4 \mid (n-1)$ mà quên giải thích $\gcd(n, n-1) = 1$ (vì tổng quát nếu $4 \mid ab$ thì có thể $2 \mid a$ và $2 \mid b$, nhưng hai số nguyên liên tiếp không thể cùng chẵn).

#### 4. Lời giải chuẩn tự luận

**a) Xét tính đẳng cấu của hai đồ thị:**

Quan sát hình vẽ trong đề thi, ta đặt tên $6$ đỉnh của đồ thị bên trái là $G_1$ và $6$ đỉnh của đồ thị bên phải là $G_2$ theo vị trí hình học như sau:

1. **Đồ thị bên trái $G_1$:**
   Gồm $6$ đỉnh: đỉnh trên cùng $v_1$, đỉnh chính giữa $v_2$, đỉnh giữa-trái $v_3$, đỉnh dưới-trái $v_4$, đỉnh giữa-phải $v_5$, đỉnh dưới-phải $v_6$.
   Các cạnh có trên hình vẽ của $G_1$ là:

   $$E(G_1) = \{v_1 v_4,\; v_1 v_2,\; v_1 v_6,\; v_2 v_3,\; v_2 v_5,\; v_3 v_4,\; v_5 v_6\} \quad (|E(G_1)| = 7).$$

   Bậc của từng đỉnh trong $G_1$:
   - $\deg_{G_1}(v_1) = 3$ (kề với $v_2, v_4, v_6$);
   - $\deg_{G_1}(v_2) = 3$ (kề với $v_1, v_3, v_5$);
   - $\deg_{G_1}(v_3) = 2$ (kề với $v_2, v_4$);
   - $\deg_{G_1}(v_4) = 2$ (kề với $v_1, v_3$);
   - $\deg_{G_1}(v_5) = 2$ (kề với $v_2, v_6$);
   - $\deg_{G_1}(v_6) = 2$ (kề với $v_1, v_5$).

   Như vậy, dãy bậc của $G_1$ là $(3, 3, 2, 2, 2, 2)$ (có $2$ đỉnh bậc $3$, $4$ đỉnh bậc $2$ và không có đỉnh bậc $4$).

2. **Đồ thị bên phải $G_2$:**
   Gồm $6$ đỉnh: đỉnh nút trên-giữa $u_1$, đỉnh trên-trái $u_2$, đỉnh dưới-trái $u_3$, đỉnh dưới-giữa/phải $u_4$, đỉnh trên-phải $u_5$, đỉnh giữa-phải $u_6$.
   Các cạnh có trên hình vẽ của $G_2$ là:

   $$E(G_2) = \{u_1 u_2,\; u_1 u_3,\; u_1 u_5,\; u_1 u_6,\; u_2 u_4,\; u_3 u_4,\; u_5 u_6\} \quad (|E(G_2)| = 7).$$

   Bậc của từng đỉnh trong $G_2$:
   - $\deg_{G_2}(u_1) = 4$ (kề với $u_2, u_3, u_5, u_6$);
   - $\deg_{G_2}(u_2) = 2$ (kề với $u_1, u_4$);
   - $\deg_{G_2}(u_3) = 2$ (kề với $u_1, u_4$);
   - $\deg_{G_2}(u_4) = 2$ (kề với $u_2, u_3$);
   - $\deg_{G_2}(u_5) = 2$ (kề với $u_1, u_6$);
   - $\deg_{G_2}(u_6) = 2$ (kề với $u_1, u_5$).

   Như vậy, dãy bậc của $G_2$ là $(4, 2, 2, 2, 2, 2)$ (có $1$ đỉnh bậc $4$ và $5$ đỉnh bậc $2$).

3. **So sánh và kết luận:**  
   Theo điều kiện cần của hai đồ thị đẳng cấu, hai đồ thị đẳng cấu phải có cùng số đỉnh bậc $k$ với mọi $k$. Tuy nhiên:
   - $G_1$ không có đỉnh nào bậc $4$ (bậc lớn nhất $\Delta(G_1) = 3$), còn $G_2$ có $1$ đỉnh bậc $4$ ($\Delta(G_2) = 4$).
   - *(Ngoài ra, $G_2$ chứa chu trình độ dài $3$ là $u_1 - u_5 - u_6 - u_1$, trong khi $G_1$ không chứa bất kỳ chu trình độ dài $3$ nào).*

   Do đó, hai đồ thị đã cho **không đẳng cấu**.

---

**b) Chứng minh $n$ hoặc $n - 1$ chia hết cho $4$ khi $G$ tự đồng cấu:**

Gọi $G = (V, E)$ là đơn đồ thị có $n \ge 2$ đỉnh và $m = |E|$ cạnh, đồ thị bù của $G$ là $\overline{G} = (V, \overline{E})$.

Vì $G$ và $\overline{G}$ phân hoạch tập cạnh của đồ thị đầy đủ $K_n$ (mỗi cặp $2$ đỉnh phân biệt thuộc $V$ hoặc là cạnh của $G$, hoặc là cạnh của $\overline{G}$), ta có:

$$|E| + |\overline{E}| = |E(K_n)| = C_n^2 = \frac{n(n - 1)}{2}.$$

Vì $G$ tự đồng cấu (tức $G$ đẳng cấu với đồ thị bù $\overline{G}$ của chính nó: $G \cong \overline{G}$), hai đồ thị này phải có số cạnh bằng nhau:

$$|E| = |\overline{E}| = m.$$

Thay vào đẳng thức trên, ta được:

$$2m = \frac{n(n - 1)}{2} \iff n(n - 1) = 4m.$$

Vì $m$ là số nguyên không âm nên $n(n - 1)$ chia hết cho $4$.  
Mặt khác, $n$ và $n - 1$ là hai số nguyên liên tiếp nên $\gcd(n, n - 1) = 1$ (trong hai số có đúng một số chẵn và một số lẻ, chúng không thể cùng chia hết cho $2$). Do đó toàn bộ thừa số $4 = 2^2$ phải chia hết một trong hai số $n$ hoặc $n - 1$:
- Hoặc $4 \mid n$ (tức $n \equiv 0 \pmod{4}$),
- Hoặc $4 \mid (n - 1)$ (tức $n \equiv 1 \pmod{4}$).

Vậy $n$ hoặc $n - 1$ chia hết cho $4$ (điều phải chứng minh).

---

### Câu 6

#### 1. Đề bài
Tìm đơn đồ thị, vô hướng $G$ không đẳng cấu có $11$ đỉnh trong đó bao gồm $3$ thành phần liên thông $G_1, G_2, G_3$ thỏa mãn:
a) $G_1$ là đồ thị $2$-liên thông, ở đó có duy nhất $1$ chu trình là lẻ;
b) $G_2$ là một cây có $3$ đỉnh treo;
c) $G_3$ là đồ thị đầy đủ.

#### 2. Kiến thức sử dụng
- **Thành phần liên thông (`07_GraphIntro.pdf`, Mục 3b, trang 35):** Đồ thị $G$ gồm $3$ thành phần liên thông $G_1, G_2, G_3$ nghĩa là $G_1, G_2, G_3$ là $3$ đồ thị con liên thông đôi một rời đỉnh nhau và $n_1 + n_2 + n_3 = n(G) = 11$, trong đó $n_i = |V(G_i)| \ge 1$.
- **Đồ thị $2$-liên thông (`07_GraphIntro.pdf`, Mục 3d, trang 41):** Đơn đồ thị vô hướng liên thông có $n_1 \ge 3$ đỉnh được gọi là $2$-liên thông nếu nó vẫn liên thông sau khi loại bỏ một đỉnh bất kỳ (tức không có đỉnh rẽ nhánh).
- **Cây và lá (`10_ Trees.pdf`, Mục 1a–1b, trang 4–6):**
  - Cây là đồ thị vô hướng, liên thông, không có chu trình; đỉnh bậc $1$ gọi là *lá* (*đỉnh treo*).
  - Cây có $n_2$ đỉnh thì có $n_2 - 1$ cạnh, tổng bậc các đỉnh là $2(n_2 - 1)$.
- **Đồ thị đầy đủ (`08-Graph.pdf`, Mục 4a, trang 4):** Đồ thị đầy đủ $K_{n_3}$ là đơn đồ thị $n_3$ đỉnh mà giữa hai đỉnh bất kỳ đều có cạnh nối ($n_3 \ge 1$).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Phân tích cấu trúc tổ hợp của đơn đồ thị gồm $3$ thành phần liên thông rời nhau khi biết tổng số đỉnh $n = 11$ và tính chất đặc trưng từng thành phần; cụm từ *"không đẳng cấu"* yêu cầu liệt kê đầy đủ tất cả các đồ thị $G$ đôi một không đẳng cấu thỏa mãn.
- **Hướng tư duy:**
  1. **Phân tích $G_1$:** Chứng minh chặt chẽ rằng một đồ thị $2$-liên thông mà có *duy nhất $1$ chu trình lẻ* bắt buộc phải là một chu trình đơn lẻ $C_{n_1}$ ($n_1 \ge 3$ lẻ). Nếu có thêm dây cung hoặc nhánh nối phụ trên một chu trình lẻ thì sẽ sinh ra thêm ít nhất một chu trình lẻ thứ hai.
  2. **Phân tích $G_2$:** Dùng Định lý bắt tay trên cây $n_2$ đỉnh có đúng $3$ đỉnh bậc $1$ (lá) để suy ra tất cả các đỉnh còn lại đều bậc $\ge 2$ và có tổng bậc $2n_2 - 5$, từ đó chỉ có đúng $1$ đỉnh bậc $3$ và $n_2 - 4$ đỉnh bậc $2$. Vậy $n_2 \ge 4$ và $G_2$ là cây hình sao ba nhánh (gồm $3$ đường đi xuất phát từ đỉnh bậc $3$ với độ dài nhánh $a \le b \le c$, $a + b + c = n_2 - 1$, $a \ge 1$).
  3. **Phân tích $G_3$:** $G_3 \cong K_{n_3}$ với $n_3 \ge 1$.
  4. **Chặn miền giá trị $(n_1, n_2, n_3)$:** Từ $n_2 \ge 4$ và $n_3 \ge 1$ suy ra $n_1 \le 11 - 4 - 1 = 6$. Do $n_1 \ge 3$ lẻ nên chỉ có hai khả năng $n_1 = 3$ ($G_1 \cong C_3$) hoặc $n_1 = 5$ ($G_1 \cong C_5$). Xét hết mọi bộ $(n_1, n_2, n_3)$ và phân loại các cây $G_2$ không đẳng cấu theo $(a, b, c)$.
- **Lỗi dễ mất điểm:** Chỉ tìm $1$ ví dụ mà bỏ sót các đồ thị không đẳng cấu khác; hoặc không chứng minh tại sao $G_1$ không thể có thêm cạnh ngoài chu trình lẻ; hoặc quên kiểm tra xem các đồ thị liệt kê có đôi một không đẳng cấu với nhau hay không.

#### 4. Lời giải chuẩn tự luận

Gọi $n_1 = |V(G_1)|$, $n_2 = |V(G_2)|$, $n_3 = |V(G_3)|$ lần lượt là số đỉnh của $3$ thành phần liên thông $G_1, G_2, G_3$. Ta có $n_1 + n_2 + n_3 = 11$.

**Bước 1: Xác định cấu trúc từng thành phần liên thông**

1. **Xét $G_1$ (đồ thị $2$-liên thông có duy nhất $1$ chu trình lẻ):**
   - Theo định nghĩa đồ thị $2$-liên thông, $n_1 \ge 3$.
   - Theo giả thiết, $G_1$ có đúng $1$ chu trình độ dài lẻ, gọi chu trình đơn lẻ đó là $C$ (độ dài $|C|$ lẻ).
   - Ta chứng minh $G_1 \equiv C$ (không có thêm đỉnh hay cạnh nào khác ngoài $C$). Thật vậy, giả sử trái lại $E(G_1) \neq E(C)$. Vì $G_1$ là đơn đồ thị $2$-liên thông nên không thể có đỉnh nằm ngoài $C$ chỉ nối vào $C$ qua một đỉnh duy nhất (đỉnh đó sẽ là đỉnh rẽ nhánh). Do đó, tồn tại hoặc một dây cung $uv \in E(G_1) \setminus E(C)$ nối hai đỉnh phân biệt $u, v \in V(C)$, hoặc một đường đi sơ cấp $P$ độ dài $|P| \ge 2$ có hai đầu mút phân biệt $u, v \in V(C)$ và các đỉnh trong nằm ngoài $C$.
   - Hai đỉnh $u, v$ chia chu trình lẻ $C$ thành hai đường đi phân biệt $P_1$ và $P_2$ sao cho $|P_1| + |P_2| = |C|$ là số lẻ. Đặt $P$ là cạnh $uv$ (nếu là dây cung, $|P| = 1$) hoặc đường đi ngoài $C$ nói trên ($|P| \ge 2$). Khi ghép $P$ với $P_1$ và $P_2$, ta thu được hai chu trình đơn mới $C' = P_1 \cup P$ và $C'' = P_2 \cup P$ đều khác $C$, với tổng độ dài:

     $$|C'| + |C''| = (|P_1| + |P|) + (|P_2| + |P|) = |C| + 2|P|.$$

     Vì $|C|$ lẻ và $2|P|$ chẵn nên $|C'| + |C''|$ là số lẻ. Suy ra trong hai chu trình $C'$ và $C''$ có đúng một chu trình có độ dài lẻ (và chu trình này khác $C$), mâu thuẫn giả thiết $G_1$ có duy nhất $1$ chu trình lẻ.
   - Vậy $G_1 \cong C_{n_1}$ với $n_1 \ge 3$ là số **lẻ**.

2. **Xét $G_2$ (cây có $3$ đỉnh treo):**
   - Vì $G_2$ là cây có $n_2$ đỉnh nên $G_2$ liên thông, không có chu trình, có $n_2 - 1$ cạnh và không có đỉnh cô lập (nếu $n_2 = 1$ thì cây có $0$ đỉnh treo). Mọi đỉnh không phải đỉnh treo đều có bậc $\ge 2$.
   - Gọi $3$ đỉnh treo (bậc $1$) là $l_1, l_2, l_3$, và $n_2 - 3$ đỉnh còn lại là $w_1, \dots, w_{n_2 - 3}$ (mỗi đỉnh $w_j$ có $\deg(w_j) \ge 2$).
   - Áp dụng Định lý bắt tay cho cây $G_2$:

     $$3 \cdot 1 + \sum_{j=1}^{n_2 - 3} \deg(w_j) = 2(n_2 - 1) \implies \sum_{j=1}^{n_2 - 3} \big(\deg(w_j) - 2\big) = (2n_2 - 5) - 2(n_2 - 3) = 1.$$

   - Vì $\deg(w_j) - 2 \ge 0$ với mọi $j$, suy ra $n_2 - 3 \ge 1$ (tức $n_2 \ge 4$), có đúng **một** đỉnh bậc $3$ (gọi là tâm nhánh $r$) và $n_2 - 4$ đỉnh còn lại đều có bậc $2$.
   - Nói cách khác, $G_2$ là cây gồm $1$ đỉnh bậc $3$ nối với $3$ nhánh đường đi kết thúc ở $3$ lá, có độ dài (số cạnh) các nhánh là các số nguyên dương $a, b, c$ ($1 \le a \le b \le c$) thỏa mãn:

     $$a + b + c = n_2 - 1.$$

     Hai cây dạng này đẳng cấu với nhau khi và chỉ khi bộ ba không giảm $(a, b, c)$ của chúng trùng nhau.

3. **Xét $G_3$ (đồ thị đầy đủ):**
   - $G_3 \cong K_{n_3}$ với $n_3 \ge 1$.

**Bước 2: Xác định các bộ $(n_1, n_2, n_3)$ và liệt kê tất cả đồ thị không đẳng cấu**

Vì $n_2 \ge 4$, $n_3 \ge 1$ và $n_1 + n_2 + n_3 = 11$, ta có:

$$3 \le n_1 \le 11 - 4 - 1 = 6.$$

Do $n_1$ là số lẻ nên chỉ có $2$ trường hợp: $n_1 = 3$ hoặc $n_1 = 5$.

**Trường hợp 1: $n_1 = 3$ ($G_1 \cong C_3$)**  
Khi đó $n_2 + n_3 = 8$ với $n_2 \ge 4,\; n_3 \ge 1$, nên $(n_2, n_3) \in \{(4, 4),\; (5, 3),\; (6, 2),\; (7, 1)\}$:

1. **$n_2 = 4,\; n_3 = 4$:** $G_1 \cong C_3$, $G_3 \cong K_4$, cây $G_2$ có $a + b + c = 3 \implies (a, b, c) = (1, 1, 1)$ (cây sao $K_{1,3}$). Ta được **đồ thị 1:** $C_3 \sqcup T_{(1,1,1)} \sqcup K_4$.
2. **$n_2 = 5,\; n_3 = 3$:** $G_1 \cong C_3$, $G_3 \cong K_3$, cây $G_2$ có $a + b + c = 4 \implies (a, b, c) = (1, 1, 2)$. Ta được **đồ thị 2:** $C_3 \sqcup T_{(1,1,2)} \sqcup K_3$.
3. **$n_2 = 6,\; n_3 = 2$:** $G_1 \cong C_3$, $G_3 \cong K_2$, cây $G_2$ có $a + b + c = 5$, có $2$ phân hoạch không giảm là $(1, 1, 3)$ và $(1, 2, 2)$. Ta được:
   - **Đồ thị 3:** $C_3 \sqcup T_{(1,1,3)} \sqcup K_2$.
   - **Đồ thị 4:** $C_3 \sqcup T_{(1,2,2)} \sqcup K_2$.
4. **$n_2 = 7,\; n_3 = 1$:** $G_1 \cong C_3$, $G_3 \cong K_1$, cây $G_2$ có $a + b + c = 6$, có $3$ phân hoạch không giảm là $(1, 1, 4)$, $(1, 2, 3)$ và $(2, 2, 2)$. Ta được:
   - **Đồ thị 5:** $C_3 \sqcup T_{(1,1,4)} \sqcup K_1$.
   - **Đồ thị 6:** $C_3 \sqcup T_{(1,2,3)} \sqcup K_1$.
   - **Đồ thị 7:** $C_3 \sqcup T_{(2,2,2)} \sqcup K_1$.

**Trường hợp 2: $n_1 = 5$ ($G_1 \cong C_5$)**  
Khi đó $n_2 + n_3 = 6$ với $n_2 \ge 4,\; n_3 \ge 1$, nên $(n_2, n_3) \in \{(4, 2),\; (5, 1)\}$:

5. **$n_2 = 4,\; n_3 = 2$:** $G_1 \cong C_5$, $G_3 \cong K_2$, cây $G_2$ có $a + b + c = 3 \implies (a, b, c) = (1, 1, 1)$. Ta được **đồ thị 8:** $C_5 \sqcup T_{(1,1,1)} \sqcup K_2$.
6. **$n_2 = 5,\; n_3 = 1$:** $G_1 \cong C_5$, $G_3 \cong K_1$, cây $G_2$ có $a + b + c = 4 \implies (a, b, c) = (1, 1, 2)$. Ta được **đồ thị 9:** $C_5 \sqcup T_{(1,1,2)} \sqcup K_1$.

**Kiểm tra tính đôi một không đẳng cấu của $9$ đồ thị:**
- Hai đồ thị thuộc hai cặp $(n_1, n_2, n_3)$ khác nhau thì có bộ kích thước các thành phần liên thông (hoặc cấu trúc chu trình của thành phần $2$-liên thông và đồ thị đầy đủ) khác nhau nên không thể đẳng cấu: các bộ kích thước $\{3,4,4\}, \{3,5,3\}, \{3,6,2\}, \{3,7,1\}, \{5,4,2\}, \{5,5,1\}$ đều đôi một phân biệt.
- Trong cùng một bộ $(n_1, n_2, n_3)$ (như ở $n_2 = 6$ và $n_2 = 7$), các cây $T_{(a,b,c)}$ có bộ độ dài nhánh $(a,b,c)$ khác nhau (tức khoảng cách từ đỉnh bậc $3$ đến $3$ lá khác nhau) nên thành phần cây $G_2$ không đẳng cấu nhau.

**Kết luận:** Có đúng **$9$ đơn đồ thị vô hướng đôi một không đẳng cấu** thỏa mãn đề bài (ký hiệu $T_{(a,b,c)}$ là cây có đúng $1$ đỉnh bậc $3$ nối $3$ đường đi có số cạnh lần lượt là $a, b, c$):
1. $C_3 \sqcup T_{(1,1,1)} \sqcup K_4$
2. $C_3 \sqcup T_{(1,1,2)} \sqcup K_3$
3. $C_3 \sqcup T_{(1,1,3)} \sqcup K_2$
4. $C_3 \sqcup T_{(1,2,2)} \sqcup K_2$
5. $C_3 \sqcup T_{(1,1,4)} \sqcup K_1$
6. $C_3 \sqcup T_{(1,2,3)} \sqcup K_1$
7. $C_3 \sqcup T_{(2,2,2)} \sqcup K_1$
8. $C_5 \sqcup T_{(1,1,1)} \sqcup K_2$
9. $C_5 \sqcup T_{(1,1,2)} \sqcup K_1$

---

### Câu 7

#### 1. Đề bài
Xác định độ lệch tâm, bán kính, đường kính, chu vi lớn, chu vi nhỏ của đồ thị sau đây *(đồ thị vô hướng $G = (V, E)$ gồm $5$ đỉnh $a, b, c, d, e$ và $6$ cạnh $ab, ac, bc, bd, cd, ce$ như hình vẽ trang 2 đề thi)*.

#### 2. Kiến thức sử dụng
- **Khoảng cách, độ lệch, đường kính, bán kính (`07_GraphIntro.pdf`, Mục 2g, trang 28):**
  - Khoảng cách $d(u, v)$ giữa hai đỉnh $u, v$ là độ dài đường đi ngắn nhất nối $u$ và $v$.
  - Độ lệch (độ lệch tâm) của đỉnh $v$:

    $$E(v) = \max_{u \neq v} \{d(u, v)\}.$$

  - Đường kính của đồ thị:

    $$D(G) = \max_{u \neq v} \{d(u, v)\} = \max_{v \in V} \{E(v)\}.$$

  - Bán kính của đồ thị:

    $$r(G) = \min_{v \in V} \{E(v)\}.$$

- **Chu vi nhỏ và chu vi lớn của đồ thị:**
  - *Chu vi nhỏ* (girth, ký hiệu $g(G)$): độ dài của chu trình đơn ngắn nhất trong $G$.
  - *Chu vi lớn* (circumference, ký hiệu $c(G)$): độ dài của chu trình đơn dài nhất trong $G$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Đồ thị vô hướng không trọng số cỡ nhỏ ($5$ đỉnh, $6$ cạnh), yêu cầu tính các chỉ số khoảng cách và độ dài chu trình cực trị.
- **Hướng tư duy:**
  1. Đọc chính xác tập đỉnh $V = \{a, b, c, d, e\}$ và tập cạnh $E = \{ab, ac, bc, bd, cd, ce\}$ từ hình vẽ.
  2. Lập bảng ma trận khoảng cách $d(u, v)$ giữa mọi cặp đỉnh để suy ra độ lệch tâm $E(v)$ của từng đỉnh, rồi lấy $\min$ được bán kính $r(G)$ và lấy $\max$ được đường kính $D(G)$.
  3. Liệt kê tất cả các chu trình đơn của $G$ (chú ý đỉnh $e$ có bậc $1$ nên không thuộc chu trình nào) để xác định chu vi nhỏ và chu vi lớn.
- **Lỗi dễ mất điểm:** Nhầm cạnh $d - b$ không có hoặc có cạnh $d - a$; quên lập bảng khoảng cách đầy đủ cho mọi cặp đỉnh; nhầm lẫn giữa "chu vi nhỏ" (chu trình đơn ngắn nhất) và "chu vi lớn" (chu trình đơn dài nhất).

#### 4. Lời giải chuẩn tự luận

Từ hình vẽ trong đề thi, đồ thị vô hướng $G = (V, E)$ có tập đỉnh $V = \{a, b, c, d, e\}$ và tập cạnh $E = \{ab, ac, bc, bd, cd, ce\}$.

**1. Tính khoảng cách giữa mọi cặp đỉnh và độ lệch tâm:**

- Đỉnh $c$ kề trực tiếp với cả $4$ đỉnh còn lại ($a, b, d, e$), nên $d(c, x) = 1$ với mọi $x \in \{a, b, d, e\}$.
- Hai đỉnh không kề nhau bất kỳ (như $a$ và $d$, $a$ và $e$, $b$ và $e$, $d$ và $e$) đều có đường đi độ dài $2$ đi qua đỉnh $c$ (ví dụ $a - c - d$, $a - c - e$, $b - c - e$, $d - c - e$), do đó khoảng cách giữa chúng bằng $2$.

Bảng khoảng cách $d(u, v)$ giữa mọi cặp đỉnh trong $G$ và độ lệch tâm $E(v) = \max_{u \neq v} d(u, v)$:

| $d(u, v)$ | $a$ | $b$ | $c$ | $d$ | $e$ | Độ lệch tâm $E(v)$ |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **$a$** | $0$ | $1$ | $1$ | $2$ | $2$ | $E(a) = 2$ |
| **$b$** | $1$ | $0$ | $1$ | $1$ | $2$ | $E(b) = 2$ |
| **$c$** | $1$ | $1$ | $0$ | $1$ | $1$ | $E(c) = 1$ |
| **$d$** | $2$ | $1$ | $1$ | $0$ | $2$ | $E(d) = 2$ |
| **$e$** | $2$ | $2$ | $1$ | $2$ | $0$ | $E(e) = 2$ |

**2. Bán kính và đường kính của đồ thị:**
- **Bán kính:**

  $$r(G) = \min_{v \in V} \{E(v)\} = \min\{2, 2, 1, 2, 2\} = 1 \quad (\text{đạt tại đỉnh tâm } c).$$

- **Đường kính:**

  $$D(G) = \max_{v \in V} \{E(v)\} = \max\{2, 2, 1, 2, 2\} = 2.$$

**3. Chu vi nhỏ và chu vi lớn của đồ thị:**

Vì đỉnh $e$ có bậc $\deg(e) = 1$ (chỉ nối với $c$), đỉnh $e$ không thể nằm trên bất kỳ chu trình đơn nào. Mọi chu trình đơn của $G$ đều nằm trong tập $4$ đỉnh $\{a, b, c, d\}$, nên độ dài một chu trình đơn bất kỳ thỏa mãn $3 \le L \le 4$.

Liệt kê toàn bộ các chu trình đơn trong $G$:
- Chu trình độ dài $3$: $a - b - c - a$ và $b - c - d - b$.
- Chu trình độ dài $4$: $a - b - d - c - a$.

Do đó:
- **Chu vi nhỏ** (độ dài chu trình đơn ngắn nhất): $3$.
- **Chu vi lớn** (độ dài chu trình đơn dài nhất): $4$.

**Kết luận:**
- Độ lệch tâm các đỉnh: $E(a) = 2,\; E(b) = 2,\; E(c) = 1,\; E(d) = 2,\; E(e) = 2$.
- Bán kính: $r(G) = 1$.
- Đường kính: $D(G) = 2$.
- Chu vi nhỏ: $3$.
- Chu vi lớn: $4$.

---

### Câu 8

#### 1. Đề bài
Áp dụng thuật toán Dijkstra để tìm đường đi ngắn nhất từ $a$ đến $f$ *(đồ thị có hướng có trọng số gồm $6$ đỉnh $a, b, c, d, e, f$ và các cung có hướng với trọng số dương như hình vẽ trang 2 đề thi)*.

#### 2. Kiến thức sử dụng
- **Thuật toán Dijkstra (`05_Complexity.pdf`, trang 32):** Cho đồ thị có hướng có trọng số không âm $G = (V, E)$, đỉnh nguồn $a$ và đỉnh đích $z$:
  - Khởi tạo $L(a) = 0$, $L(v) = \infty$ với mọi $v \neq a$, tập đỉnh đã cố định nhãn $S = \emptyset$, mảng truy vết đỉnh trước $\pi[v] = \text{NIL}$.
  - Khi $z \notin S$:
    1. Chọn đỉnh $u \notin S$ có nhãn $L(u)$ nhỏ nhất; đưa $u$ vào $S \leftarrow S \cup \{u\}$.
    2. Với mọi đỉnh $v \notin S$ kề ra từ $u$: nếu $L(u) + w(u, v) < L(v)$ thì cập nhật $L(v) \leftarrow L(u) + w(u, v)$ và $\pi[v] \leftarrow u$.
  - Khi $z \in S$, kết thúc và truy vết ngược đường đi từ $z$ về $a$ qua mảng $\pi$.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Tìm đường đi ngắn nhất từ một đỉnh nguồn $a$ đến một đỉnh đích $f$ trên đồ thị có hướng trọng số dương bằng thuật toán Dijkstra.
- **Hướng tư duy:**
  1. Đọc chính xác toàn bộ các cung có hướng và trọng số từ hình vẽ:
     - $a \to b$ ($10$), $a \to c$ ($20$);
     - $b \to d$ ($50$), $b \to e$ ($10$);
     - $c \to d$ ($20$), $c \to e$ ($33$);
     - $e \to d$ ($20$), $e \to f$ ($1$);
     - $d \to f$ ($2$).
  2. Kẻ bảng chạy tay thuật toán Dijkstra ghi rõ từng bước lặp: tập $S$, đỉnh $u$ được chọn, cặp $(L(v), \pi[v])$ tại mỗi đỉnh chưa thuộc $S$, và quy ước ưu tiên thứ tự chữ cái khi có hai đỉnh cùng nhãn nhỏ nhất ($L(c) = L(e) = 20$).
  3. Truy vết ngược từ $f$ về $a$ và kết luận cả độ dài lẫn lộ trình ngắn nhất.
- **Lỗi dễ mất điểm:** Nhìn nhầm hướng mũi tên của cung $e \to d$; quên ghi đỉnh trước $\pi[v]$ trong bảng nên không truy vết được đường đi; hoặc bỏ qua bước chọn $f$ để kết thúc vòng lặp `while f ∉ S`.

#### 4. Lời giải chuẩn tự luận

Từ hình vẽ trong đề thi, đồ thị có hướng $G = (V, E)$ gồm $6$ đỉnh $V = \{a, b, c, d, e, f\}$ và danh sách các cung có trọng số:
- Từ $a$: $(a, b) = 10$, $(a, c) = 20$.
- Từ $b$: $(b, d) = 50$, $(b, e) = 10$.
- Từ $c$: $(c, d) = 20$, $(c, e) = 33$.
- Từ $e$: $(e, d) = 20$, $(e, f) = 1$.
- Từ $d$: $(d, f) = 2$.

Áp dụng thuật toán Dijkstra từ đỉnh nguồn $a$ đến đỉnh đích $f$. Khi có nhiều đỉnh $u \notin S$ cùng đạt nhãn $L(u)$ nhỏ nhất, ta ưu tiên chọn theo thứ tự bảng chữ cái.

**Bảng mô phỏng chạy tay thuật toán Dijkstra:**

*(Mỗi ô ghi cặp `(L(v), π[v])`; dấu `*` đánh dấu đỉnh $u$ được chọn cố định vào tập $S$ ở bước đó; dấu `-` biểu thị đỉnh đã thuộc $S$ ở các bước trước).*

| Bước | Tập $S$ | Đỉnh chọn $u$ | $a$ | $b$ | $c$ | $d$ | $e$ | $f$ |
| :---: | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Khởi tạo | $\emptyset$ | — | $(0, -)^*$ | $(\infty, -)$ | $(\infty, -)$ | $(\infty, -)$ | $(\infty, -)$ | $(\infty, -)$ |
| 1 | $\{a\}$ | $a$ | `-` | $(10, a)^*$ | $(20, a)$ | $(\infty, -)$ | $(\infty, -)$ | $(\infty, -)$ |
| 2 | $\{a, b\}$ | $b$ | `-` | `-` | $(20, a)^*$ | $(60, b)$ | $(20, b)$ | $(\infty, -)$ |
| 3 | $\{a, b, c\}$ | $c$ | `-` | `-` | `-` | $(40, c)$ | $(20, b)^*$ | $(\infty, -)$ |
| 4 | $\{a, b, c, e\}$ | $e$ | `-` | `-` | `-` | $(40, c)$ | `-` | $(21, e)^*$ |
| 5 | $\{a, b, c, e, f\}$ | $f$ | `-` | `-` | `-` | $(40, c)$ | `-` | `-` |

**Diễn giải từng bước cập nhật:**
- **Khởi tạo:** $L(a) = 0$, các đỉnh còn lại có nhãn $\infty$, $S = \emptyset$.
- **Bước 1:** Chọn $u = a$ ($L(a) = 0$ nhỏ nhất), $S = \{a\}$. Cập nhật $b$: $L(b) = 0 + 10 = 10,\; \pi[b] = a$; cập nhật $c$: $L(c) = 0 + 20 = 20,\; \pi[c] = a$.
- **Bước 2:** Chọn $u = b$ ($L(b) = 10$ nhỏ nhất), $S = \{a, b\}$. Cập nhật $d$: $L(d) = 10 + 50 = 60,\; \pi[d] = b$; cập nhật $e$: $L(e) = 10 + 10 = 20,\; \pi[e] = b$.
- **Bước 3:** Giữa $c$ và $e$ đều có nhãn $20$ nhỏ nhất, chọn $u = c$, $S = \{a, b, c\}$. Xét $d$: vì $20 + 20 = 40 < 60$, cập nhật $L(d) = 40,\; \pi[d] = c$. Xét $e$: vì $20 + 33 = 53 > 20$, giữ nguyên $(20, b)$.
- **Bước 4:** Chọn $u = e$ ($L(e) = 20$ nhỏ nhất), $S = \{a, b, c, e\}$. Xét $d$: vì $20 + 20 = 40$ không nhỏ hơn $L(d) = 40$, giữ nguyên $(40, c)$. Xét $f$: vì $20 + 1 = 21 < \infty$, cập nhật $L(f) = 21,\; \pi[f] = e$.
- **Bước 5:** Chọn $u = f$ ($L(f) = 21 < L(d) = 40$), $S = \{a, b, c, e, f\}$. Vì $f \in S$ nên thuật toán dừng.

**Truy vết đường đi ngắn nhất:**

$$f \xleftarrow{\pi[f] = e} e \xleftarrow{\pi[e] = b} b \xleftarrow{\pi[b] = a} a.$$

**Kết luận:** Đường đi ngắn nhất từ $a$ đến $f$ là $a \to b \to e \to f$ với tổng độ dài bằng **$21$** ($10 + 10 + 1 = 21$).

---

### Câu 9

#### 1. Đề bài
Hỏi có tồn tại hay không một đơn đồ thị có bậc của đỉnh thỏa mãn dãy $4; 4; 4; 2; 2$? Giải thích?

#### 2. Kiến thức sử dụng
- **Đơn đồ thị vô hướng và bậc của đỉnh (`07_GraphIntro.pdf`, Mục 1a & Mục 2b, trang 7 & 14–16):** Trong đơn đồ thị $n$ đỉnh, không có khuyên và không có cạnh lặp. Do đó hai đỉnh bất kỳ nối với nhau tối đa bởi $1$ cạnh, và mỗi đỉnh có bậc tối đa bằng $n - 1$. Nếu một đỉnh có bậc đúng bằng $n - 1$, nó phải kề với tất cả $n - 1$ đỉnh còn lại của đồ thị.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Kiểm tra tính đồ thị (*graphicality*) của một dãy bậc độ dài $n = 5$.
- **Hướng tư duy:**
  - Kiểm tra nhanh các điều kiện cần cơ bản: tổng bậc $4 + 4 + 4 + 2 + 2 = 16$ (chẵn) và bậc lớn nhất $4 \le 5 - 1 = 4$ đều chưa vi phạm.
  - Suy luận trực tiếp bằng phản chứng dựa trên $3$ đỉnh bậc $4 = n - 1$: mỗi đỉnh trong $3$ đỉnh này đều phải nối với cả $4$ đỉnh còn lại, kéo theo hai đỉnh cuối phải có bậc ít nhất bằng $3$, mâu thuẫn với bậc $2$.
- **Lỗi dễ mất điểm:** Chỉ kiểm tra tổng bậc chẵn và $d_{\max} \le n - 1$ rồi kết luận sai là "tồn tại"; hoặc khẳng định không tồn tại nhưng không giải thích chặt chẽ bằng lập luận kề đỉnh (hay thuật toán Havel–Hakimi).

#### 4. Lời giải chuẩn tự luận

**Trả lời:** **Không tồn tại** đơn đồ thị nào có dãy bậc các đỉnh là $4; 4; 4; 2; 2$.

**Giải thích (chứng minh bằng phản chứng):**

Giả sử tồn tại một đơn đồ thị $G = (V, E)$ gồm $n = 5$ đỉnh $v_1, v_2, v_3, v_4, v_5$ có bậc lần lượt là:

$$\deg(v_1) = 4, \quad \deg(v_2) = 4, \quad \deg(v_3) = 4, \quad \deg(v_4) = 2, \quad \deg(v_5) = 2.$$

Vì $G$ là đơn đồ thị có $5$ đỉnh (không có khuyên, không có cạnh lặp), một đỉnh có bậc bằng $4 = 5 - 1$ bắt buộc phải kề với **tất cả** $4$ đỉnh còn lại của $G$.

- Do $\deg(v_1) = 4$ nên $v_1$ kề với cả $v_4$ và $v_5$ (tức $v_1 v_4 \in E,\; v_1 v_5 \in E$).
- Do $\deg(v_2) = 4$ nên $v_2$ kề với cả $v_4$ và $v_5$ (tức $v_2 v_4 \in E,\; v_2 v_5 \in E$).
- Do $\deg(v_3) = 4$ nên $v_3$ kề với cả $v_4$ và $v_5$ (tức $v_3 v_4 \in E,\; v_3 v_5 \in E$).

Khi đó, đỉnh $v_4$ kề với ít nhất $3$ đỉnh phân biệt là $v_1, v_2, v_3$, suy ra $\deg(v_4) \ge 3$ (và $\deg(v_5) \ge 3$). Điều này **mâu thuẫn** với giả thiết $\deg(v_4) = 2$ (và $\deg(v_5) = 2$).

Vậy giả sử ban đầu là sai; không tồn tại đơn đồ thị nào thỏa mãn dãy bậc $4; 4; 4; 2; 2$.

---

### Câu 10

#### 1. Đề bài
a) Gọi $\delta(G)$ và $\Delta(G)$ lần lượt là bậc nhỏ nhất và bậc lớn nhất của đỉnh của một đơn đồ thị $G$ gồm $n$ đỉnh và $m$ cạnh. Chứng minh rằng:

$$\delta(G) \le \frac{2m}{n} \le \Delta(G).$$

b) Cho $G$ là đơn đồ thị với $n$ đỉnh và $k$ thành phần liên thông. Chứng minh rằng số lượng nhỏ nhất các cạnh của đồ thị $G$ là $n - k$.

#### 2. Kiến thức sử dụng
- **Định lý bắt tay và ký hiệu bậc cực trị (`07_GraphIntro.pdf`, Mục 2b, trang 15–16):**
  - $\delta(G) = \min\{\deg(v) \mid v \in V\}$, $\Delta(G) = \max\{\deg(v) \mid v \in V\}$.
  - Với đồ thị vô hướng $G = (V, E)$ có $m$ cạnh:

    $$\sum_{v \in V} \deg(v) = 2m.$$

- **Thành phần liên thông, cây và cây khung (`07_GraphIntro.pdf`, trang 35; `10_ Trees.pdf`, trang 6 & 15):**
  - Mọi đồ thị liên thông $n_i$ đỉnh đều chứa ít nhất một cây khung, và một cây $n_i$ đỉnh có đúng $n_i - 1$ cạnh.
  - Một rừng gồm $n$ đỉnh và $k$ thành phần liên thông có đúng $n - k$ cạnh.

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Hai bài chứng minh bất đẳng thức cơ bản trong lý thuyết đồ thị (tổng bậc và số cạnh tối thiểu theo số thành phần liên thông).
- **Hướng tư duy:**
  - Ở ý (a): Kẹp bậc mọi đỉnh $\delta(G) \le \deg(v) \le \Delta(G)$, lấy tổng trên toàn bộ $n$ đỉnh, thay Định lý bắt tay $\sum \deg(v) = 2m$ và chia hai vế cho $n > 0$.
  - Ở ý (b): Phải chứng minh **đủ cả hai chiều** của cụm từ *"số lượng nhỏ nhất các cạnh là $n - k$"*:
    1. *Chặn dưới:* Mọi đơn đồ thị $n$ đỉnh, $k$ thành phần liên thông đều có số cạnh $m \ge n - k$ (bằng cách chia $G$ thành $k$ thành phần liên thông $G_1, \dots, G_k$ và dùng cây khung trong mỗi thành phần).
    2. *Tính đạt được dấu bằng:* Chỉ ra tồn tại ít nhất một đơn đồ thị có $n$ đỉnh, $k$ thành phần liên thông và đúng $n - k$ cạnh (chính là một rừng gồm $k$ cây).
- **Lỗi dễ mất điểm:** Ở ý (b), chỉ chứng minh $m \ge n - k$ mà quên chỉ ra dấu bằng đạt được (tồn tại đồ thị đạt $n - k$ cạnh); hoặc bỏ qua trường hợp thành phần liên thông có $n_i = 1$ (đỉnh cô lập, cây $K_1$ có $0$ cạnh).

#### 4. Lời giải chuẩn tự luận

**a) Chứng minh $\delta(G) \le \dfrac{2m}{n} \le \Delta(G)$:**

Theo định nghĩa của bậc nhỏ nhất $\delta(G)$ và bậc lớn nhất $\Delta(G)$, với mọi đỉnh $v \in V(G)$ ta luôn có:

$$\delta(G) \le \deg(v) \le \Delta(G).$$

Cộng bất đẳng thức này theo tất cả $n = |V(G)| \ge 1$ đỉnh của đồ thị $G$, ta thu được:

$$\sum_{v \in V(G)} \delta(G) \le \sum_{v \in V(G)} \deg(v) \le \sum_{v \in V(G)} \Delta(G)$$

$$\iff n \cdot \delta(G) \le \sum_{v \in V(G)} \deg(v) \le n \cdot \Delta(G).$$

Áp dụng Định lý bắt tay cho đồ thị vô hướng $G$ gồm $m$ cạnh, ta có $\sum_{v \in V(G)} \deg(v) = 2m$. Thay vào bất đẳng thức trên:

$$n \cdot \delta(G) \le 2m \le n \cdot \Delta(G).$$

Vì $n > 0$, chia cả ba vế cho $n$, ta được điều phải chứng minh:

$$\delta(G) \le \frac{2m}{n} \le \Delta(G).$$

---

**b) Chứng minh số lượng nhỏ nhất các cạnh của đơn đồ thị $G$ có $n$ đỉnh và $k$ thành phần liên thông là $n - k$:**

Để khẳng định giá trị nhỏ nhất của số cạnh $m = |E(G)|$ là $n - k$, ta chứng minh hai ý sau:

1. **Chứng minh $m \ge n - k$ với mọi đơn đồ thị $G$ có $n$ đỉnh và $k$ thành phần liên thông:**  
   Gọi $G_1, G_2, \dots, G_k$ là $k$ thành phần liên thông đôi một rời nhau của $G$. Với mỗi $i \in \{1, 2, \dots, k\}$, đặt $n_i = |V(G_i)| \ge 1$ và $m_i = |E(G_i)|$. Khi đó:

   $$\sum_{i=1}^k n_i = n \quad \text{và} \quad \sum_{i=1}^k m_i = m.$$

   Vì mỗi $G_i$ là một đồ thị liên thông có $n_i$ đỉnh:
   - Nếu $n_i = 1$, hiển nhiên $m_i = 0 = n_i - 1$.
   - Nếu $n_i \ge 2$, vì $G_i$ liên thông nên luôn chứa ít nhất một cây khung $T_i$ trên $n_i$ đỉnh (có thể chứng minh bằng cách xóa dần từng cạnh nằm trên chu trình của $G_i$ cho đến khi không còn chu trình nào; quá trình này giữ nguyên tính liên thông nên thu được cây khung $T_i$). Một cây có $n_i$ đỉnh luôn có đúng $n_i - 1$ cạnh, suy ra:

     $$m_i = |E(G_i)| \ge |E(T_i)| = n_i - 1.$$

   Cộng các bất đẳng thức trên với $i = 1, 2, \dots, k$, ta thu được:

   $$m = \sum_{i=1}^k m_i \ge \sum_{i=1}^k (n_i - 1) = \left(\sum_{i=1}^k n_i\right) - k = n - k.$$

2. **Chứng minh dấu bằng $m = n - k$ đạt được:**  
   Xét đơn đồ thị $G^*$ có $n$ đỉnh là một **rừng** gồm đúng $k$ cây rời nhau $T_1, T_2, \dots, T_k$ (chẳng hạn gồm $k - 1$ đỉnh cô lập $K_1$ và một cây đường đi $P_{n - k + 1}$ trên $n - k + 1$ đỉnh còn lại).  
   Khi đó $G^*$ là đơn đồ thị có $n$ đỉnh, đúng $k$ thành phần liên thông và tổng số cạnh bằng:

   $$|E(G^*)| = (k - 1) \cdot 0 + \big((n - k + 1) - 1\big) = n - k.$$

Từ (1) và (2), số lượng nhỏ nhất các cạnh của đơn đồ thị $G$ có $n$ đỉnh và $k$ thành phần liên thông chính là $n - k$ (điều phải chứng minh).
