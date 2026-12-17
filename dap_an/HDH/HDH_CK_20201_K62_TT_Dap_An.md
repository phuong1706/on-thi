# Đáp Án Chi Tiết — Kỳ 20201 (Đề 2 — Toán tin K62) — Hệ Điều Hành (MI3370)

> **Đề thi gốc:** `d:\HUST\Tài liệu raw\Chuyên ngành\Đề thi\Hệ điều hành (MI3370)\Cuối kỳ\HDH_CK_20201_K62_TT.pdf`  
> **Nguồn đối chiếu bài giảng:** `d:\HUST\Tài liệu raw\Chuyên ngành\Giáo trình\HĐH\Giao_Trinh_He_Dieu_Hanh_Toan_Tap_C1_C5.docx` và `He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html`

---

## Đề 2 — Kỳ 20201 (Nhóm ngành/Lớp/Khóa: Toán tin K62)

### Câu 1

#### 1. Đề bài
- Trình bày cơ chế chuyển đổi ngữ cảnh.

#### 2. Kiến thức sử dụng
- **Khối điều khiển tiến trình (`PCB`) và Chuyển ngữ cảnh (*Context Switch*):** Chương 2 — Mục 1.1 (*Khái niệm, không gian địa chỉ, trạng thái và PCB*) và Mục 1.2 (*Điều phối tiến trình và Chuyển ngữ cảnh (Context Switch)*, Hình 2.5); Bản đồ kiến thức Mục 20 (*Khối điều khiển tiến trình (PCB)*) và Mục 21 (*Hàng đợi điều phối, 3 Cấp điều phối & Chuyển ngữ cảnh*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Dấu hiệu nhận dạng:** Câu hỏi lý thuyết trọng tâm Chương 2 yêu cầu mô tả cơ chế nhân Hệ điều hành chuyển quyền kiểm soát CPU từ tiến trình này sang tiến trình khác.
- **Hướng tư duy:**
  - Nêu rõ **ngữ cảnh (*Context*)** của tiến trình là gì và được lưu trữ ở đâu (khối điều khiển tiến trình `PCB`).
  - Nêu các sự kiện kích hoạt chuyển đổi ngữ cảnh (ngắt đồng hồ hết lượng tử thời gian, lời gọi hệ thống/I/O, hoặc có tiến trình ưu tiên cao hơn xuất hiện).
  - Vẽ sơ đồ quá trình chuyển đổi ngữ cảnh giữa hai tiến trình $P_0$ và $P_1$ (theo Hình 2.5 giáo trình) kèm trình bày tuần tự từng bước lưu và khôi phục trạng thái.
  - Phân tích bản chất chi phí phụ (*overhead*) và các yếu tố ảnh hưởng tới thời gian chuyển ngữ cảnh (tốc độ phần cứng, tập thanh ghi, so sánh giữa chuyển ngữ cảnh tiến trình và luồng).
- **Lỗi dễ mất điểm:** Chỉ định nghĩa sơ sài mà quên vai trò lưu/nạp `PCB`, thiếu sơ đồ hoặc thiếu các bước chuyển chế độ User/Kernel và cập nhật hàng đợi điều phối (`Ready-queue` / `Device-queue`).

#### 4. Lời giải chuẩn tự luận

1. **Khái niệm Ngữ cảnh (*Context*) và Chuyển đổi ngữ cảnh (*Context Switch*):**
   - **Ngữ cảnh của một tiến trình** là toàn bộ thông tin trạng thái cần thiết để tiến trình có thể tạm dừng và tiếp tục chạy lại chính xác tại điểm bị ngắt. Ngữ cảnh được hệ điều hành lưu trữ trong **Khối điều khiển tiến trình (`PCB` — *Process Control Block*)**, bao gồm: giá trị các thanh ghi CPU (thanh ghi đa năng, bộ đếm chương trình `PC`, con trỏ ngăn xếp `SP`, thanh ghi trạng thái `PSW`), trạng thái tiến trình (`Running`, `Ready`, `Waiting`), thông tin quản lý bộ nhớ (thanh ghi cơ sở/giới hạn hoặc con trỏ bảng trang `PTBR`, bảng đoạn `STBR`), thông tin điều phối (mức ưu tiên) và danh sách tài nguyên/tệp đang mở.
   - **Chuyển đổi ngữ cảnh (*Context Switch*)** là cơ chế hệ điều hành tạm dừng tiến trình đang chạy (ví dụ $P_0$), lưu ngữ cảnh hiện thời của nó vào `PCB0`, chọn một tiến trình khác (ví dụ $P_1$) và nạp ngữ cảnh đã lưu từ `PCB1` vào các thanh ghi của CPU để chuyển quyền thực thi cho $P_1$.

2. **Các sự kiện làm phát sinh chuyển đổi ngữ cảnh:**
   - **Hết lượng tử thời gian (*Time slice expired*):** Bộ định thời (*timer*) phát sinh ngắt đồng hồ trong thuật toán quay vòng (`RR`) hoặc `MLFQ`.
   - **Yêu cầu vào/ra hoặc chờ sự kiện:** Tiến trình đang chạy gọi lời gọi hệ thống (*System Call*) để đọc/ghi I/O hoặc chờ tín hiệu đồng bộ (`wait()`), phải chuyển từ trạng thái `Running` sang `Waiting`.
   - **Bị trưng dụng theo độ ưu tiên:** Một tiến trình mới có độ ưu tiên cao hơn chuyển sang trạng thái `Ready` (trong điều phối có trưng dụng) hoặc xảy ra ngắt phần cứng cần phục vụ ngay.
   - **Tiến trình kết thúc:** Tiến trình đang chạy gọi `exit()` hoặc bị hủy, CPU chuyển sang phục vụ tiến trình khác trong `Ready-queue`.

3. **Sơ đồ và quy trình chuyển đổi ngữ cảnh giữa $P_0$ và $P_1$:**

```text
Tiến trình P0              Hệ điều hành (Kernel)            Tiến trình P1
      |                              |                            |
 [Đang thực thi]                     |                            |
      |                              |                            |
      +--- Ngắt / System Call ------>|                            |
      |                       Lưu trạng thái P0                   |
      |                         vào PCB0                          |
      |                              |                            |
 [Nhàn rỗi / Chờ]             Bộ điều phối chọn P1                |
      |                       Nạp trạng thái từ                   |
      |                       PCB1 vào CPU                        |
      |                              |                            |
      |                              +--- Chuyển User Mode ------>|
      |                              |                     [Đang thực thi]
      |                              |                            |
      |                              |<-- Ngắt / System Call -----+
      |                       Lưu trạng thái P1                   |
      |                         vào PCB1                          |
      |                              |                     [Nhàn rỗi / Chờ]
      |                       Nạp trạng thái từ                   |
      |                       PCB0 vào CPU                        |
      |<-- Chuyển User Mode ---------+                            |
 [Đang thực thi]                     |                            |
```

   Các bước thực hiện chi tiết khi chuyển CPU từ tiến trình $P_0$ sang tiến trình $P_1$:
   - **Bước 1 (Tiếp nhận ngắt / bẫy hệ thống):** Khi đang thực thi $P_0$ ở chế độ người dùng (*User Mode*), nếu xảy ra ngắt phần cứng (ngắt đồng hồ, ngắt I/O) hoặc lời gọi hệ thống (*trap*), phần cứng tự động lưu một phần ngữ cảnh tối thiểu (như `PC`, `PSW`) vào ngăn xếp nhân và chuyển CPU sang **chế độ nhân (*Kernel Mode*)**, trao quyền điều khiển cho trình xử lý của Hệ điều hành.
   - **Bước 2 (Lưu ngữ cảnh của $P_0$ vào `PCB0`):** Hệ điều hành lưu toàn bộ giá trị các thanh ghi CPU hiện hành của $P_0$, con trỏ ngăn xếp `SP`, bộ đếm chương trình `PC` (trỏ tới lệnh kế tiếp cần chạy của $P_0$), các thông tin thống kê thời gian sử dụng CPU vào khối `PCB0`. Đồng thời cập nhật trạng thái của $P_0$ thành `Ready` (nếu bị ngắt hết giờ/trưng dụng) hoặc `Waiting` (nếu chờ I/O) và chèn `PCB0` vào hàng đợi tương ứng (`Ready-queue` hoặc `Device-queue`).
   - **Bước 3 (Chọn tiến trình tiếp theo $P_1$):** Bộ điều phối ngắn hạn (*Short-term scheduler*) lựa chọn tiến trình $P_1$ từ `Ready-queue` theo chiến lược điều phối hiện hành của hệ thống (`FCFS`, `SJF`, `RR`, `Priority`, `MLFQ`...).
   - **Bước 4 (Khôi phục ngữ cảnh của $P_1$ từ `PCB1`):** Hệ điều hành chuyển trạng thái $P_1$ thành `Running`, cập nhật không gian bộ nhớ hoạt động (nạp lại thanh ghi cơ sở bảng trang `PTBR` hoặc bảng đoạn `STBR` của $P_1$, đồng thời làm mới/vô hiệu hóa các mục `TLB` cũ nếu không dùng ASID), rồi nạp toàn bộ giá trị các thanh ghi CPU đã lưu trong `PCB1` vào lại các thanh ghi phần cứng.
   - **Bước 5 (Chuyển về User Mode và tiếp tục $P_1$):** Hệ điều hành thực hiện lệnh trả về từ ngắt (*return from interrupt*), chuyển CPU về **chế độ người dùng** và nhảy tới đúng địa chỉ trong `PC` vừa nạp của $P_1$ để $P_1$ tiếp tục thực thi bình thường.
   - **Bước 6 (Chuyển lại từ $P_1$ sang $P_0$ khi đến lượt):** Khi $P_1$ gặp ngắt hoặc lời gọi hệ thống và bộ điều phối chọn lại $P_0$, hệ điều hành lặp lại đúng chu trình trên theo chiều ngược lại: lưu trạng thái hiện tại của $P_1$ vào `PCB1`, cập nhật hàng đợi cho $P_1$, rồi nạp lại ngữ cảnh đã lưu từ `PCB0` vào CPU để $P_0$ tiếp tục chạy tại vị trí đã tạm dừng.

4. **Chi phí và nhận xét hiệu năng:**
   - Khoảng thời gian chuyển đổi ngữ cảnh (thường cỡ vài micro giây) là **chi phí phụ thuần túy (*pure overhead*)**, vì trong lúc lưu và nạp `PCB`, CPU không thực hiện được bất kỳ công việc tính toán hữu ích nào cho các tiến trình người dùng.
   - Tốc độ chuyển ngữ cảnh phụ thuộc mạnh vào kiến trúc phần cứng (tốc độ truy nhập bộ nhớ, số lượng thanh ghi phải lưu/khôi phục — chẳng hạn các bộ vi xử lý hỗ trợ nhiều tập thanh ghi vật lý như Sun UltraSPARC chỉ cần đổi con trỏ trỏ tới tập thanh ghi hiện hành để giảm chi phí chuyển đổi) và độ phức tạp của Hệ điều hành.
   - Chuyển đổi ngữ cảnh giữa hai **tiến trình** khác nhau tốn kém hơn nhiều so với chuyển đổi giữa hai **luồng (*thread*)** thuộc cùng một tiến trình, bởi chuyển tiến trình còn phải thay đổi ánh xạ không gian bộ nhớ (đổi `PTBR` và gây miss trên bộ đệm `TLB` cũng như cache CPU).

---

### Câu 2

#### 1. Đề bài
- Trình bày thuật toán Dekker (bản cuối) cài đặt loại trừ.
- Các điều kiện có thể dẫn tới xuất hiện tắc nghẽn (*deadlock*).
- Nguyên tắc của thuật toán Banker. Tìm ví dụ trạng thái không ổn định cho hệ thống có $4$ tiến trình và $24$ tài nguyên cùng loại.

#### 2. Kiến thức sử dụng
- **Phương pháp khóa trong và Thuật toán Dekker:** Chương 2 — Mục 4.1 (*Lỗi bất nhất dữ liệu, Đoạn găng và 3 yêu cầu của chương trình điều độ*) và Mục 4.2 (*Phương pháp khóa trong và Thuật toán Dekker*); Bản đồ kiến thức Mục 35 (*Điều kiện cạnh tranh, Đoạn găng & 3 Yêu cầu bắt buộc*) và Mục 36 (*Phương pháp khóa trong & Thuật toán Dekker (2 tiến trình)*).
- **Bế tắc (*Deadlock*) và 4 điều kiện cần:** Chương 2 — Mục 5.1 (*Khái niệm, 4 Điều kiện cần của bế tắc và Đồ thị RAG*); Bản đồ kiến thức Mục 42 (*Bế tắc & 4 Điều kiện cần (Coffman)*) và Mục 43 (*Đồ thị cung cấp tài nguyên (RAG)*).
- **Phòng tránh bế tắc và Thuật toán Nhà băng (*Banker's Algorithm*):** Chương 2 — Mục 5.3 (*Phòng tránh bế tắc & Thuật toán Nhà băng*); Bản đồ kiến thức Mục 45 (*Trạng thái an toàn & Chuỗi an toàn*) và Mục 46 (*Thuật toán Nhà băng — Dijkstra*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Thuật toán Dekker bản cuối):**
  - Giải thích vì sao cần tới bản cuối (bản thứ 5): các cách tiếp cận đơn lẻ dùng biến lượt `turn` bị ép luân phiên cứng; chỉ dùng cặp biến cờ hiệu `C1, C2` thì hoặc vi phạm *Loại trừ lẫn nhau* (kiểm tra trước rồi mới bật cờ), hoặc vi phạm *Tiến triển* (bật cờ trước rồi chờ nhau vô hạn, hoặc nhả cờ không có người phân xử gây livelock).
  - Viết chính xác mã giả theo giáo trình HUST (`C1, C2, turn`, quy ước `C_i = 0` là $P_i$ muốn vào đoạn găng) kèm chú thích đối chiếu với ký hiệu chuẩn (`flag[0], flag[1], turn`), sau đó chứng minh tường minh thuật toán thỏa mãn đủ $3$ tiêu chuẩn: *Loại trừ lẫn nhau*, *Tiến triển* và *Chờ đợi hữu hạn*.
- **Ý 2 (Điều kiện dẫn tới tắc nghẽn):**
  - Phát biểu chính xác định nghĩa bế tắc và liệt kê đủ $4$ điều kiện cần Coffman (*Tài nguyên găng / Loại trừ lẫn nhau*, *Giữ và chờ đợi*, *Không trưng dụng*, *Chờ đợi vòng tròn*), nêu rõ tính chất phải xảy ra đồng thời và liên hệ với điều kiện chu trình trên đồ thị `RAG`.
- **Ý 3 (Nguyên tắc Banker & Ví dụ trạng thái không ổn định):**
  - Trình bày nguyên tắc cốt lõi của thuật toán Banker (khai báo trước `Max`, cấp phát thận trọng dựa trên kiểm tra tính an toàn `Safe()` để luôn giữ hệ thống ở trạng thái ổn định/an toàn, giả định cấp phát và hoàn trả nếu rơi vào trạng thái không ổn định).
  - Xây dựng một ví dụ tường minh cho $4$ tiến trình ($P_0, P_1, P_2, P_3$) và $24$ đơn vị của $1$ loại tài nguyên (`Total = 24`), tính rõ $\sum \text{Allocation}$, $\text{Available} = \text{Total} - \sum \text{Allocation}$, bảng `Need = Max - Allocation`, rồi chạy từng bước thuật toán `Safe()` chứng minh không tồn tại chuỗi an toàn (bị kẹt hoàn toàn trước khi tất cả tiến trình hoàn tất).
- **Lỗi dễ mất điểm:** Viết nhầm dấu logic `C1 == 0` / `C1 = 1` trong mã Dekker; nêu thiếu $1$ trong $4$ điều kiện tắc nghẽn; hoặc ở ví dụ Banker chọn số liệu khiến `Need <= Available` cho tất cả (vô tình tạo trạng thái an toàn) hay quên chứng minh bằng bảng vết `Work`/`Finish`.

#### 4. Lời giải chuẩn tự luận

**a) Thuật toán Dekker (bản cuối) cài đặt loại trừ lẫn nhau cho $2$ tiến trình**

1. **Bối cảnh và cấu trúc biến dùng chung:**
   - Các giải pháp khóa trong đơn giản chỉ dùng biến lượt `turn` (vi phạm tính *Tiến triển* khi một tiến trình không cần vào đoạn găng vẫn giữ lượt của tiến trình kia) hoặc chỉ dùng hai biến cờ báo hiệu (vi phạm *Loại trừ lẫn nhau* hoặc gây *bế tắc / livelock* khi cả hai cùng xin vào).
   - **Thuật toán Dekker (bản cuối / phiên bản hoàn chỉnh thứ 5)** khắc phục triệt để bằng cách kết hợp hai biến cờ hiệu `C1, C2` (cho biết ý định vào đoạn găng của $P_1, P_2$) với một biến chỉ lượt `turn` (để phân xử nhường quyền khi cả hai cùng muốn vào đoạn găng đồng thời).
   - **Khai báo biến chung theo giáo trình HUST:**
     - `C1 = 1; C2 = 1;` (quy ước `C_i = 0` nghĩa là tiến trình $P_i$ đang muốn vào đoạn găng; `C_i = 1` nghĩa là $P_i$ không muốn/tạm nhường vào đoạn găng).
     - `turn = 1;` (giá trị `1` hoặc `2`, chỉ định tiến trình được ưu tiên vào đoạn găng khi xảy ra tranh chấp).

2. **Mã giả thuật toán Dekker (bản cuối) cho $P_1$ và $P_2$:**

```c
// Khởi tạo biến dùng chung:
int C1 = 1, C2 = 1;   // C_i = 0: P_i muốn vào đoạn găng; C_i = 1: không muốn vào
int turn = 1;         // Biến phân xử lượt ưu tiên (1 hoặc 2)

/* Tiến trình thứ nhất (P1) */                /* Tiến trình thứ hai (P2) */
while (TRUE) {                                while (TRUE) {
    C1 = 0;                                       C2 = 0;
    while (C2 == 0) {                             while (C1 == 0) {
        if (turn == 2) {                              if (turn == 1) {
            C1 = 1;                                       C2 = 1;
            while (turn == 2) ;                           while (turn == 1) ;
            C1 = 0;                                       C2 = 0;
        }                                             }
    }                                             }

    /* --- ĐOẠN GĂNG CỦA P1 --- */                /* --- ĐOẠN GĂNG CỦA P2 --- */

    C1 = 1;                                       C2 = 1;
    turn = 2;                                     turn = 1;

    /* --- Phần còn lại của P1 --- */             /* --- Phần còn lại của P2 --- */
}                                             }
```

   *(Ghi chú đối chiếu ký hiệu: nếu dùng biến boolean chuẩn quốc tế `flag[0], flag[1]` với `TRUE` là muốn vào và `turn ∈ {0, 1}`, vai trò từng dòng hoàn toàn tương đương: `C_i = 0` ứng với `flag[i-1] = TRUE`, `C_i = 1` ứng với `flag[i-1] = FALSE`).*

3. **Giải thích cơ chế và chứng minh thỏa mãn $3$ yêu cầu điều độ đoạn găng:**
   - **Loại trừ lẫn nhau (*Mutual Exclusion*):** Tiến trình $P_1$ chỉ bước vào đoạn găng khi quan sát thấy `C2 == 1` trong khi bản thân nó đang giữ `C1 == 0`. Ngược lại, $P_2$ chỉ bước vào đoạn găng khi quan sát thấy `C1 == 1` trong khi nó đang giữ `C2 == 0`. Giả sử cả hai cùng ở trong đoạn găng, cả `C1` và `C2` đều phải bằng `0` đồng thời trước khi kiểm tra điều kiện vòng `while` cuối cùng — tiến trình gán cờ sau cùng chắc chắn sẽ thấy cờ của tiến trình kia bằng `0` và bị giữ lại trong vòng `while`, không thể cùng vào đoạn găng.
   - **Tiến triển (*Progress*):**
     - Nếu chỉ $P_1$ muốn vào đoạn găng (`C2 == 1`), $P_1$ bỏ qua vòng `while (C2 == 0)` và vào thẳng đoạn găng bất kể `turn` bằng `1` hay `2`.
     - Nếu cả $P_1$ và $P_2$ cùng đồng thời xin vào (`C1 == 0` và `C2 == 0`), biến `turn` đóng vai trò trọng tài: nếu `turn == 1`, $P_2$ thấy `turn == 1` nên tạm đặt `C2 = 1` (rút cờ nhường đường) và chờ `while (turn == 1) ;`; lúc này $P_1$ thấy `C2 == 1` nên thoát vòng lặp và vào đoạn găng. Nếu `turn == 2`, $P_1$ rút cờ `C1 = 1` và nhường cho $P_2$ vào đoạn găng. Không bao giờ xảy ra kẹt cứng hay nhường nhau vô hạn.
   - **Chờ đợi hữu hạn (*Bounded Waiting*):** Giả sử $P_1$ đang chờ $P_2$ (tức `turn == 2`, `C1 = 1` chờ ở `while (turn == 2)`). Sau khi $P_2$ thực thi xong đoạn găng, $P_2$ đặt `C2 = 1` và đổi `turn = 1`. Dù $P_2$ có quay vòng lặp lại thật nhanh và đặt `C2 = 0` lần nữa, khi vào vòng `while (C1 == 0)` nếu gặp tranh chấp với $P_1$ (vì $P_1$ đặt lại `C1 = 0`), do `turn == 1` nên lần này $P_2$ bắt buộc phải nhường cho $P_1$ vào đoạn găng. Như vậy mỗi tiến trình chỉ phải chờ tối đa $1$ lượt thực thi đoạn găng của đối phương.

---

**b) Các điều kiện có thể dẫn tới xuất hiện tắc nghẽn (*Deadlock*)**

Một tập hợp các tiến trình rơi vào trạng thái **tắc nghẽn (bế tắc — *Deadlock*)** nếu mọi tiến trình trong tập hợp đều đang chờ đợi một sự kiện (thường là việc giải phóng tài nguyên) mà chỉ một tiến trình khác cũng nằm trong chính tập hợp đang chờ đợi đó mới có thể tạo ra.

Theo định lý của Coffman và cộng sự, tắc nghẽn có thể xuất hiện khi và chỉ khi **đồng thời xảy ra cả $4$ điều kiện cần** sau đây trong hệ thống:

1. **Có tài nguyên găng / Loại trừ lẫn nhau (*Mutual Exclusion*):** Ít nhất một tài nguyên phải được sử dụng ở chế độ không chia sẻ (tại một thời điểm chỉ có đúng một tiến trình được phép chiếm giữ và sử dụng tài nguyên đó; các tiến trình khác muốn dùng phải chờ).
2. **Giữ và chờ đợi (*Hold and Wait*):** Có ít nhất một tiến trình đang nắm giữ một số tài nguyên đã được cấp phát, và đồng thời đưa ra yêu cầu xin cấp thêm tài nguyên khác hiện đang bị các tiến trình khác chiếm giữ.
3. **Không trưng dụng tài nguyên (*No Preemption*):** Tài nguyên đã cấp không thể bị hệ điều hành cưỡng bức thu hồi giữa chừng từ tiến trình đang giữ nó; tài nguyên chỉ được giải phóng một cách tự nguyện sau khi tiến trình đã hoàn thành tác vụ của mình.
4. **Chờ đợi vòng tròn (*Circular Wait*):** Tồn tại một tập hợp các tiến trình $\{P_0, P_1, \dots, P_k\}$ ($k \ge 1$) tạo thành chu trình chờ khép kín: $P_0$ đang chờ một tài nguyên do $P_1$ nắm giữ, $P_1$ đang chờ một tài nguyên do $P_2$ nắm giữ, $\dots$, và $P_k$ đang chờ một tài nguyên do $P_0$ nắm giữ.

*(Nhận xét bổ sung theo đồ thị cung cấp tài nguyên `RAG`: Nếu đồ thị `RAG` không có chu trình thì chắc chắn không có tắc nghẽn; sự xuất hiện chu trình trên đồ thị `RAG` là điều kiện cần để xảy ra tắc nghẽn, và là điều kiện đủ nếu mỗi kiểu tài nguyên chỉ có $1$ đơn vị thực thể).*

---

**c) Nguyên tắc của thuật toán Banker và ví dụ trạng thái không ổn định ($4$ tiến trình, $24$ tài nguyên cùng loại)**

1. **Nguyên tắc hoạt động của thuật toán Banker (Dijkstra):**
   - Thuật toán Banker thuộc hướng tiếp cận **phòng tránh bế tắc (*Deadlock Avoidance*)**.
   - **Yêu cầu tiên quyết:** Khi một tiến trình mới gia nhập hệ thống, nó phải **khai báo trước số lượng tài nguyên tối đa (`Max`)** đối với mỗi kiểu tài nguyên mà nó có thể đòi hỏi trong suốt thời gian tồn tại (không vượt quá tổng tài nguyên hệ thống).
   - **Tư tưởng quản trị vốn (như người quản lý ngân hàng):** Hệ thống luôn duy trì thông tin về số tài nguyên rỗi hiện có (`Available`), số tài nguyên đã cấp phát (`Allocation`), mức tối đa (`Max`) và nhu cầu còn có thể yêu cầu thêm (`Need = Max - Allocation`). Hệ thống chỉ chấp nhận cấp phát cho một yêu cầu nếu sau khi cấp phát, hệ thống vẫn ở **trạng thái ổn định / an toàn (*Safe state*)** — tức là tồn tại ít nhất một thứ tự phục vụ $\langle P_{i_1}, P_{i_2}, \dots, P_{i_n} \rangle$ (*chuỗi an toàn*) sao cho mọi tiến trình đều có thể lần lượt nhận đủ phần `Need` còn thiếu từ lượng tài nguyên rỗi tích lũy dần, chạy xong và hoàn trả toàn bộ `Allocation` của mình.
   - **Cơ chế xử lý khi có yêu cầu `Request[i]` từ tiến trình $P_i$:**
     1. Kiểm tra `Request[i] <= Need[i]` (nếu sai $\to$ báo lỗi vượt mức khai báo tối đa).
     2. Kiểm tra `Request[i] <= Available` (nếu sai $\to$ $P_i$ phải chờ vì hiện chưa đủ tài nguyên rỗi).
     3. **Giả định cấp phát thử** (`Available' = Available - Request[i]`, `Allocation'[i] = Allocation[i] + Request[i]`, `Need'[i] = Need[i] - Request[i]`) rồi chạy hàm kiểm tra an toàn `Safe()`.
        - Nếu trạng thái mới **ổn định (an toàn)**: xác nhận cấp phát thật.
        - Nếu trạng thái mới **không ổn định (không an toàn)**: **hoàn trả lại trạng thái trước khi cấp phát thử** và buộc $P_i$ phải chờ (kể cả khi lúc đó `Available` vẫn đủ đáp ứng trước mắt).

2. **Ví dụ trạng thái không ổn định cho hệ thống gồm $4$ tiến trình và $24$ tài nguyên cùng loại:**
   - Xét hệ thống gồm $4$ tiến trình $P_0, P_1, P_2, P_3$ và $1$ loại tài nguyên $R$ có tổng số lượng ban đầu là $\text{Total} = 24$ đơn vị.
   - Tại thời điểm $t$, giả sử bảng phân phối `Allocation` và khai báo tối đa `Max` của $4$ tiến trình như sau (từ đó tính được $\text{Need}[i] = \text{Max}[i] - \text{Allocation}[i]$):

| Tiến trình | `Allocation` (Đang giữ) | `Max` (Khai báo tối đa) | `Need = Max - Allocation` (Còn có thể xin) |
| :---: | :---: | :---: | :---: |
| $P_0$ | $5$ | $7$ | $7 - 5 = 2$ |
| $P_1$ | $6$ | $15$ | $15 - 6 = 9$ |
| $P_2$ | $4$ | $14$ | $14 - 4 = 10$ |
| $P_3$ | $6$ | $17$ | $17 - 6 = 11$ |

   - **Xác định số tài nguyên rỗi hiện có (`Available`):**
     - Tổng tài nguyên đã cấp phát cho cả $4$ tiến trình:

       $$\sum_{i=0}^{3} \text{Allocation}[i] = 5 + 6 + 4 + 6 = 21.$$

     - Số tài nguyên hiện đang rỗi:

       $$\text{Available} = \text{Total} - \sum_{i=0}^{3} \text{Allocation}[i] = 24 - 21 = 3.$$

   - **Chạy thuật toán kiểm tra an toàn `Safe()` để chứng minh trạng thái không ổn định:**
     - Khởi tạo: $\text{Work} = \text{Available} = 3$, $\text{Finish} = [\text{False}, \text{False}, \text{False}, \text{False}]$.

| Bước | `Work` đầu bước | Tiến trình xét | Kiểm tra `Finish[i] == False` và `Need[i] <= Work` | Cập nhật `Work = Work + Allocation[i]` | Cập nhật `Finish` |
| :---: | :---: | :---: | :--- | :---: | :---: |
| $1$ | $3$ | $P_0$ | `Finish[0] = False`, `Need[0] = 2 <= 3` (**Thỏa mãn**) | $3 + 5 = 8$ | `[T, F, F, F]` |
| $2$ | $8$ | $P_1, P_2, P_3$ | $P_1$: `Need[1] = 9 > 8` (Không đủ)<br>$P_2$: `Need[2] = 10 > 8` (Không đủ)<br>$P_3$: `Need[3] = 11 > 8` (Không đủ) | Dừng thuật toán | `[T, F, F, F]` |

   - **Lập luận chặt chẽ trên mọi thứ tự thực thi:**
     - Ở trạng thái ban đầu $\text{Work} = 3$, chỉ duy nhất $P_0$ có $\text{Need}[0] = 2 \le 3$ có thể hoàn thành (các tiến trình $P_1, P_2, P_3$ đều có $\text{Need} \ge 9 > 3$ nên không thể chọn chạy trước).
     - Sau khi $P_0$ hoàn thành và trả lại $5$ đơn vị tài nguyên, lượng tài nguyên rỗi tối đa thu hồi được là $\text{Work} = 8$. Tuy nhiên cả $3$ tiến trình còn lại $P_1, P_2, P_3$ đều cần thêm tối thiểu $9$ đơn vị tài nguyên mới có thể hoàn tất ($\min\{9, 10, 11\} = 9 > 8$).
     - Vì vậy **không tồn tại bất kỳ chuỗi an toàn nào** để cả $4$ tiến trình cùng hoàn thành. Nếu $P_1, P_2, P_3$ đồng thời yêu cầu tiếp tới mức `Max` của mình thì hệ thống chắc chắn rơi vào tắc nghẽn. Do đó, trạng thái trên là một **trạng thái không ổn định (không an toàn)**.

---

### Câu 3

#### 1. Đề bài
- Trình bày quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo đoạn bằng phương án kết hợp.
- Tìm ví dụ truy cập để $2$ chiến lược loại bỏ trang FIFO và LFU loại bỏ $2$ trang khác nhau (được cấp $4$ page frame).

#### 2. Kiến thức sử dụng
- **Chiến lược phân đoạn (*Segmentation*), Bộ nhớ kết hợp và Bộ nhớ ảo theo đoạn:** Chương 3 — Mục 2.3 (*Chiến lược phân đoạn*), Mục 2.4 (*Bộ đệm chuyển hóa địa chỉ TLB / Bộ nhớ kết hợp*) và Mục 3.1 (*Nguyên lý Bộ nhớ ảo, bit Valid–Invalid và quy trình xử lý lỗi*); Bản đồ kiến thức Mục 56, 57, 59, 61, 62. *(Phân biệt với Mục 60: Chiến lược kết hợp Phân đoạn – Phân trang `<s, p, d>`)*.
- **Các chiến lược thay thế trang:** Chương 3 — Mục 3.2 (*Bốn chiến lược thay thế trang: FIFO, OPT, LRU, LFU/MFU*); Bản đồ kiến thức Mục 64 (*FIFO*) và Mục 67 (*LFU, MFU*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Biến đổi địa chỉ ảo trong tổ chức bộ nhớ ảo theo đoạn bằng phương án kết hợp):**
  - Trong kiến trúc quản lý bộ nhớ ảo theo đoạn, **phương án kết hợp** sử dụng đồng thời **Bộ nhớ kết hợp tốc độ cao (*Associative Memory* — bộ nhớ đệm đoạn)** lưu một số mục ánh xạ đoạn thường dùng gần đây kết hợp với **Bảng đoạn đầy đủ (*Segment Table*) đặt trong bộ nhớ chính (RAM)**, mỗi mục có gắn bit hiện diện `Valid–Invalid` (`v/i`) để phục vụ cơ chế nạp đoạn theo yêu cầu của bộ nhớ ảo (*Demand Segmentation*).
  - Vẽ sơ đồ phần cứng minh họa đầy đủ các nhánh: (1) Kiểm tra giới hạn số hiệu đoạn với `STLR`; (2) Tra song song trên bộ nhớ kết hợp (nếu Hit $\to$ kiểm tra $0 \le d < \text{Limit}$, cộng $\text{Base} + d$); (3) Nếu Miss trên bộ nhớ kết hợp $\to$ tra Bảng đoạn trong RAM qua thanh ghi `STBR`, kiểm tra bit `v/i` (nếu `v` thì kiểm tra $0 \le d < \text{Limit}$, nạp vào bộ nhớ kết hợp rồi cộng $\text{Base} + d$; nếu `i` thì phát sinh ngắt **Lỗi đoạn / Thiếu đoạn (*Segment Fault*)** để HĐH nạp đoạn từ đĩa vào RAM, xử lý cấp phát động hoặc dồn/đổi đoạn nếu cần, cập nhật Bảng đoạn & bộ nhớ kết hợp, rồi chạy lại lệnh).
- **Ý 2 (Ví dụ FIFO và LFU loại bỏ $2$ trang khác nhau với $4$ page frame):**
  - Để $2$ chiến lược loại bỏ $2$ trang khác nhau tại bước thay thế và tránh hoàn toàn tranh cãi về quy tắc phá hòa của `LFU`:
    - Trước hết nạp đầy $4$ khung trang bằng $4$ trang phân biệt: `1, 2, 3, 4` (tất cả đều có tần suất $1$, hàng đợi FIFO từ cũ đến mới là `[1, 2, 3, 4]`).
    - Sau đó truy cập lại các trang `1, 3, 4` (mỗi trang thêm $1$ lần) để nâng tần suất của `1, 3, 4` lên $2$, trong khi trang `2` giữ nguyên tần suất bằng $1$ (trở thành trang có tần suất nhỏ nhất duy nhất!). Hàng đợi FIFO không thay đổi khi trúng trang (*hit*), vẫn giữ thứ tự vào lâu nhất là trang `1`.
    - Cuối cùng truy cập trang mới `5`: với chuỗi `1, 2, 3, 4, 1, 3, 4, 5` trên $4$ khung trang, tại bước $8$ khi nạp `5`: `FIFO` loại **`1`** (vào lâu nhất), còn `LFU` loại **`2`** (tần suất nhỏ nhất duy nhất $= 1$).
- **Lỗi dễ mất điểm:** Quên kiểm tra điều kiện biên độ lệch $0 \le d < \text{Limit}$ trong phân đoạn (đây là kiểm tra bảo vệ bắt buộc của phân đoạn, gây ngắt *Trap: Addressing error* nếu vi phạm); quên cơ chế xử lý khi đoạn chưa có trong RAM (`bit = i`) trong bộ nhớ ảo; hoặc chọn ví dụ LFU bị trùng tần suất nhỏ nhất khiến kết quả phụ thuộc vào quy tắc chọn phụ.

#### 4. Lời giải chuẩn tự luận

**a) Quá trình biến đổi địa chỉ ảo trong sơ đồ tổ chức bộ nhớ ảo theo đoạn bằng phương án kết hợp**

1. **Cấu trúc địa chỉ ảo và các thành phần phần cứng:**
   - Trong tổ chức bộ nhớ theo đoạn (*Segmentation*), không gian địa chỉ logic của tiến trình được chia thành các đoạn mang ý nghĩa logic tự nhiên (đoạn mã lệnh, đoạn dữ liệu, đoạn ngăn xếp...). Mỗi địa chỉ ảo do CPU phát sinh là cặp $2$ thành phần $\langle s, d \rangle$:
     - $s$: **số hiệu đoạn** (*Segment number*).
     - $d$: **độ lệch (địa chỉ tương đối)** bên trong đoạn (*Offset*).
   - **Phương án kết hợp** sử dụng hai cấu trúc lưu trữ bảng ánh xạ đoạn phối hợp với nhau:
     - **Bộ nhớ kết hợp (*Associative Memory* / *Segment Look-aside Buffer*):** Bộ nhớ phần cứng tốc độ cực cao lưu giữ một số ít bản ghi đoạn $(s, \text{Base}, \text{Limit})$ vừa được sử dụng gần đây, cho phép tìm kiếm **song song** tất cả các mục chỉ trong một chu kỳ.
     - **Bảng đoạn (*Segment Table* / `SCB`) đặt trong bộ nhớ chính (RAM):** Lưu thông tin đầy đủ của mọi đoạn thuộc tiến trình, được định vị thông qua hai thanh ghi phần cứng là `STBR` (*Segment-Table Base Register* — địa chỉ bắt đầu của Bảng đoạn trong RAM) và `STLR` (*Segment-Table Length Register* — tổng số đoạn của tiến trình). Mỗi mục thứ $s$ trong bảng chứa:
       - `Base` (*Address*): địa chỉ vật lý bắt đầu của đoạn trong RAM.
       - `Limit` (*Length*): độ dài (kích thước tối đa) của đoạn.
       - **Bit trạng thái `Valid – Invalid` (`v/i`, còn gọi là bit hiện diện *Present bit*):** cho biết đoạn $s$ hiện đã được nạp vào RAM (`v`) hay đang nằm trên đĩa từ (`i`).

2. **Sơ đồ khối quá trình biến đổi địa chỉ ảo $\langle s, d \rangle$:**

```text
               Địa chỉ ảo <s, d> (từ CPU)
                    |             |
      (Kiểm tra s < STLR)         |
        |           |             |
   s >= STLR     s < STLR         |
        |           |             |
        v           +------------------------+
  [Lỗi vượt         | (1) Tra song song     | (2) Nếu Miss:
   số đoạn]         v     Bộ nhớ kết hợp     |     Tra Bảng đoạn (RAM)
              +------------+                 |     tại địa chỉ STBR + s
              |  Bộ nhớ    |   Hit (có s)    v
              |  kết hợp   |----------> (Base, Limit) <-----+
              | (s -> B,L) |                 |              |
              +------------+                 |       bit = v (Valid)
                    |                        |       & cập nhật Bộ nhớ kết hợp
                  Miss                       |              |
                    |                        |      +-------+--------+
                    +------------------------+----->| Bảng đoạn (RAM)|
                                             |      | [v/i | B | L]  |
                                             |      +-------+--------+
                                             |              | bit = i (Invalid)
                                             |              v
                                             |      [Ngắt Lỗi đoạn / Thiếu đoạn]
                                             |      -> HĐH nạp đoạn s từ Đĩa vào RAM
                                             |      -> Cập nhật Bảng đoạn (v) & Bộ nhớ kết hợp
                                             |      -> Thực hiện lại lệnh
                                             v
                                  +--------------------+
                                  | Kiểm tra 0 <= d < L|
                                  +---------+----------+
                                     Không  |       | Có (Hợp lệ)
                             +--------------+       +---------------+
                             v                                      v
                   [Ngắt Lỗi vượt                            Địa chỉ vật lý
                    giới hạn đoạn]                           = Base + d
                    (Trap error)                                    |
                                                                    v
                                                            Bộ nhớ chính (RAM)
```

3. **Các bước biến đổi địa chỉ ảo chi tiết:**
   - **Bước 1 (Kiểm tra hợp lệ số hiệu đoạn $s$):** Phần cứng MMU so sánh $s$ với giá trị trong thanh ghi giới hạn bảng đoạn `STLR`. Nếu $s \ge \text{STLR}$, CPU phát sinh ngắt lỗi truy cập bộ nhớ bất hợp pháp (số hiệu đoạn vượt quá phạm vi chương trình).
   - **Bước 2 (Tìm kiếm song song trong Bộ nhớ kết hợp):** Nếu $s < \text{STLR}$, MMU đưa số hiệu đoạn $s$ vào tìm kiếm đồng thời trên tất cả các thanh ghi của Bộ nhớ kết hợp:
     - **Trường hợp 1 (Hit — tìm thấy $s$ trong Bộ nhớ kết hợp):** Phần cứng lấy ngay cặp $(\text{Base}, \text{Limit})$ tương ứng mà không cần đọc Bảng đoạn ở RAM, chuyển thẳng sang Bước 4.
     - **Trường hợp 2 (Miss — không tìm thấy $s$ trong Bộ nhớ kết hợp):** MMU chuyển sang tra Bảng đoạn đặt trong bộ nhớ chính ở Bước 3.
   - **Bước 3 (Tra Bảng đoạn trong RAM và xử lý bộ nhớ ảo):** MMU tính địa chỉ của mục thứ $s$ trong Bảng đoạn là $\text{STBR} + s \times \text{kích\_thước\_mục}$ để đọc thông tin đoạn $s$ từ RAM và kiểm tra bit `Valid – Invalid`:
     - **Nếu bit = `v` (*Valid* — đoạn đã có mặt trong RAM):** Đọc $(\text{Base}, \text{Limit})$ từ Bảng đoạn, nạp bản ghi $(s, \text{Base}, \text{Limit})$ vào Bộ nhớ kết hợp (thay thế một mục cũ nếu Bộ nhớ kết hợp đầy) để tăng tốc cho những lần truy cập sau, rồi chuyển sang Bước 4.
     - **Nếu bit = `i` (*Invalid* — đoạn chưa nằm trong RAM):** Phần cứng phát sinh ngắt **Lỗi đoạn / Thiếu đoạn (*Segment Fault*)** chuyển quyền điều khiển cho Hệ điều hành:
       1. HĐH kiểm tra tính hợp lệ của đoạn trong cấu trúc quản lý tiến trình (nếu đoạn không thuộc không gian địa chỉ hợp lệ thì hủy tiến trình).
       2. HĐH tìm một vùng nhớ vật lý trống liên tục đủ lớn (kích thước tối thiểu bằng `Limit`) trong RAM (theo các chiến lược như First Fit / Best Fit; nếu chưa đủ vùng trống liên tục thì thực hiện thay thế một đoạn ít dùng ra đĩa hoặc dồn bộ nhớ *Compaction*).
       3. HĐH đọc toàn bộ nội dung đoạn $s$ từ đĩa/vùng hoán đổi nạp vào vùng nhớ vật lý vừa cấp tại địa chỉ bắt đầu `Base`.
       4. HĐH cập nhật lại Bảng đoạn (ghi `Base`, `Limit`, đặt bit thành `v`) và cập nhật Bộ nhớ kết hợp.
       5. HĐH khôi phục trạng thái và khởi động lại (*restart*) chỉ thị vừa gây ngắt; khi thực hiện lại, tra cứu sẽ tìm thấy đoạn $s$ hợp lệ trong RAM.
   - **Bước 4 (Kiểm tra giới hạn độ lệch $d$):** MMU kiểm tra điều kiện $0 \le d < \text{Limit}$.
     - Nếu $d \ge \text{Limit}$ (hoặc $d < 0$), phần cứng phát sinh ngắt **lỗi vi phạm giới hạn đoạn (*Trap: Addressing error*)** để ngăn tiến trình truy cập tràn sang vùng nhớ khác.
     - Nếu $0 \le d < \text{Limit}$, chuyển sang Bước 5.
   - **Bước 5 (Tính địa chỉ vật lý và truy nhập RAM):** Phần cứng thực hiện phép cộng:

     $$\text{Địa chỉ vật lý} = \text{Base} + d$$

     rồi gửi địa chỉ vật lý này ra bus địa chỉ để đọc/ghi dữ liệu trên bộ nhớ chính (RAM).

   *(Lưu ý phân biệt: Trong Chương 3 giáo trình còn có chiến lược **Kết hợp Phân đoạn – Phân trang (`Segmented Paging`)** với địa chỉ logic bộ 3 $\langle s, p, d \rangle$, trong đó mỗi đoạn được chia tiếp thành các trang để tránh phân mảnh ngoài; cần phân biệt rõ với **phương án kết hợp** trong cơ chế ánh xạ bảng đoạn ở trên là sự kết hợp giữa Bộ nhớ kết hợp tốc độ cao và Bảng đoạn đặt trong RAM).*

---

**b) Ví dụ chuỗi truy cập để `FIFO` và `LFU` loại bỏ $2$ trang khác nhau (được cấp $4$ page frame)**

1. **Quy ước thuật toán và chuỗi truy cập lựa chọn:**
   - Hệ thống cấp cho tiến trình $4$ khung trang vật lý (`F1`, `F2`, `F3`, `F4`), ban đầu đều trống.
   - **Chiến lược `FIFO` (*First-In, First-Out*):** Khi bộ nhớ đầy và xảy ra lỗi trang, chọn loại bỏ trang đã được nạp vào bộ nhớ **sớm nhất** (đứng đầu hàng đợi `FIFO`; các lần trúng trang *Hit* không làm thay đổi vị trí trong hàng đợi).
   - **Chiến lược `LFU` (*Least Frequently Used*):** Duy trì bộ đếm tần suất truy cập cho mỗi trang đang nằm trong bộ nhớ (khi nạp mới đặt bộ đếm bằng $1$, mỗi lần trúng trang tăng thêm $1$); khi bộ nhớ đầy và xảy ra lỗi trang, chọn loại bỏ trang có **tần suất truy cập nhỏ nhất**.
   - **Chọn chuỗi gồm $8$ lần truy cập trang sau:**

     $$1,\; 2,\; 3,\; 4,\; 1,\; 3,\; 4,\; 5$$

2. **Bảng mô phỏng chạy tay thuật toán `FIFO` trên $4$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | Hàng đợi `FIFO` (cũ $\to$ mới) | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | **$1$** | `1` | — | — | — | `[1]` | **Lỗi trang** (nạp `1`) |
| $2$ | **$2$** | `1` | `2` | — | — | `[1, 2]` | **Lỗi trang** (nạp `2`) |
| $3$ | **$3$** | `1` | `2` | `3` | — | `[1, 2, 3]` | **Lỗi trang** (nạp `3`) |
| $4$ | **$4$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | **Lỗi trang** (nạp `4`) |
| $5$ | **$1$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $6$ | **$3$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $7$ | **$4$** | `1` | `2` | `3` | `4` | `[1, 2, 3, 4]` | Trúng trang (*Hit*) |
| $8$ | **$5$** | **`5`** | `2` | `3` | `4` | `[2, 3, 4, 5]` | **Lỗi trang** — **Loại trang `1`** (vào sớm nhất), nạp `5` |

   - **Kết quả `FIFO`:** Tổng số lỗi trang là $5$; tại bước $8$ khi nạp trang `5`, `FIFO` loại bỏ **trang `1`**.

3. **Bảng mô phỏng chạy tay thuật toán `LFU` trên $4$ khung trang:**

| Bước | Trang truy cập | `F1` | `F2` | `F3` | `F4` | Tần suất các trang trong RAM | Trạng thái / Trang bị loại |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- | :--- |
| $1$ | **$1$** | `1`(1) | — | — | — | `1:1` | **Lỗi trang** (nạp `1`) |
| $2$ | **$2$** | `1`(1) | `2`(1) | — | — | `1:1, 2:1` | **Lỗi trang** (nạp `2`) |
| $3$ | **$3$** | `1`(1) | `2`(1) | `3`(1) | — | `1:1, 2:1, 3:1` | **Lỗi trang** (nạp `3`) |
| $4$ | **$4$** | `1`(1) | `2`(1) | `3`(1) | `4`(1) | `1:1, 2:1, 3:1, 4:1` | **Lỗi trang** (nạp `4`) |
| $5$ | **$1$** | `1`(2) | `2`(1) | `3`(1) | `4`(1) | `1:2, 2:1, 3:1, 4:1` | Trúng trang (*Hit*) |
| $6$ | **$3$** | `1`(2) | `2`(1) | `3`(2) | `4`(1) | `1:2, 2:1, 3:2, 4:1` | Trúng trang (*Hit*) |
| $7$ | **$4$** | `1`(2) | `2`(1) | `3`(2) | `4`(2) | `1:2, 2:1, 3:2, 4:2` | Trúng trang (*Hit*) |
| $8$ | **$5$** | `1`(2) | **`5`**(1) | `3`(2) | `4`(2) | `1:2, 3:2, 4:2, 5:1` | **Lỗi trang** — **Loại trang `2`** ($\min = 1$), nạp `5` |

   *(Số trong ngoặc đơn là bộ đếm tần suất sử dụng hiện tại của trang tương ứng trong khung trang).*

   - **Kết quả `LFU`:** Ngay trước bước $8$, tần suất của $4$ trang trong bộ nhớ là: $\text{freq}(1) = 2$, $\text{freq}(2) = 1$, $\text{freq}(3) = 2$, $\text{freq}(4) = 2$. Trang `2` có tần suất nhỏ nhất **duy nhất** bằng $1$ (không xảy ra đồng hạng nên kết quả không phụ thuộc vào quy tắc phá hòa), do đó `LFU` loại bỏ **trang `2`**. Tổng số lỗi trang là $5$.

4. **Kết luận:** Với chuỗi truy cập $1, 2, 3, 4, 1, 3, 4, 5$ trên $4$ page frame, tại bước $8$ (nạp trang `5`), chiến lược **`FIFO` loại bỏ trang `1`** còn chiến lược **`LFU` loại bỏ trang `2`** — hoàn toàn là $2$ trang khác nhau.

---

### Câu 4

#### 1. Đề bài
- Lập lịch theo cơ chế hàng đợi nhiều mức với mối liên hệ ngược.
- Ví dụ hệ thống file dùng ánh xạ block (kích thước block $8\text{ kbytes}$) khi:
  - Tạo file `doc1.txt` kích thước $9\text{ KByte}$
  - Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa
  - Xóa file `doc0.txt`

  Cho trạng thái $12$ block đĩa ban đầu:

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` | `(2)` `Doc0.txt (1)` | `(3)` |
| `(4)` `Doc0.txt (2)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

#### 2. Kiến thức sử dụng
- **Lập lịch Hàng đợi đa mức có phản hồi (*Multilevel Feedback Queue — MLFQ*):** Chương 2 — Mục 3.3 (*Sáu thuật toán điều phối CPU kinh điển — (6) Hàng đợi đa mức có phản hồi*); Bản đồ kiến thức Mục 34 (*Hàng đợi đa mức (MLQ) & Hàng đợi đa mức có phản hồi (MLFQ)*).
- **Cài đặt hệ thống File và Ánh xạ khối (*Block Allocation*):** Chương 4 — Mục 2.1 (*Cài đặt thư mục và Ba phương pháp phân phối vùng lưu trữ*) và Mục 2.2 (*Quản lý vùng lưu trữ tự do*); Bản đồ kiến thức Mục 72 (*Ba phương pháp phân phối vùng lưu trữ*) và Mục 74 (*Quản lý vùng lưu trữ tự do*).

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Hàng đợi nhiều mức với mối liên hệ ngược — `MLFQ`):**
  - Giải thích đúng tên gọi: "hàng đợi nhiều mức với mối liên hệ ngược" chính là thuật toán **Hàng đợi đa mức có phản hồi (*Multilevel Feedback Queue — MLFQ*)**.
  - Trình bày đầy đủ động lực ra đời (khắc phục nhược điểm gắn cứng hàng đợi của `MLQ`), sơ đồ cấu trúc nhiều hàng đợi phân tầng $Q_0, Q_1, Q_2\dots$ kèm cơ chế hạ cấp khi dùng hết lượng tử $\tau$ và nâng cấp (*aging*) khi chờ lâu, $5$ tham số thiết kế của bộ lập lịch `MLFQ`, cùng ưu – nhược điểm.
- **Ý 2 (Ánh xạ block trên $12$ block đĩa kích thước $8\text{ KB}$):**
  - Đọc kỹ trạng thái ban đầu: `Doc0.txt` đang chiếm $3$ block không liên tiếp: `0 -> (0)`, `1 -> (2)`, `2 -> (4)`. Các block trống ban đầu là `(1), (3), (5), (6), (7), (8), (9), (10), (11)`.
  - Quy ước cấp phát: chọn các block trống có chỉ số nhỏ nhất hiện có (từ `(0)` đến `(11)`).
  - Tính toán từng bước:
    1. Tạo `doc1.txt` ($9\text{ KB}$): cần $\lceil 9/8 \rceil = 2$ block $\to$ cấp `(1)` và `(3)`; block `(3)` chứa $1\text{ KB}$, còn dư $7\text{ KB}$ trống ở cuối block.
    2. Ghi thêm $14\text{ KB}$ vào `doc1.txt`: tổng dung lượng thành $9 + 14 = 23\text{ KB}$, cần $\lceil 23/8 \rceil = 3$ block. Vì $7\text{ KB}$ đầu của dữ liệu mới được ghi lấp đầy phần dư còn lại của block `(3)`, hệ thống chỉ cần cấp thêm đúng $3 - 2 = 1$ block mới là `(5)` để chứa $7\text{ KB}$ còn lại (dư $1\text{ KB}$ phân mảnh nội).
    3. Xóa `doc0.txt` (`Doc0.txt`): giải phóng $3$ block `(0)`, `(2)`, `(4)` về trạng thái trống.
- **Lỗi dễ mất điểm:** Nhầm `MLFQ` sang `MLQ` (hàng đợi đa mức tĩnh không cho tiến trình chuyển hàng đợi); hoặc ở ý 2 khi ghi thêm $14\text{ KB}$ lại cấp thêm $\lceil 14/8 \rceil = 2$ block mà quên tận dụng $7\text{ KB}$ trống còn lại của block `doc1.txt (1)` ở `(3)`.

#### 4. Lời giải chuẩn tự luận

**a) Lập lịch theo cơ chế hàng đợi nhiều mức với mối liên hệ ngược (*Multilevel Feedback Queue — MLFQ*)**

1. **Khái niệm và động lực:**
   - Trong cơ chế hàng đợi đa mức cố định (*Multilevel Queue — MLQ*), mỗi tiến trình ngay khi tạo ra được xếp cứng vào một hàng đợi theo phân loại tĩnh và không thể di chuyển sang hàng đợi khác; điều này thiếu linh hoạt và dễ gây bỏ đói tiến trình ở hàng đợi thấp.
   - Cơ chế **hàng đợi nhiều mức với mối liên hệ ngược** (hay **Hàng đợi đa mức có phản hồi — *Multilevel Feedback Queue (MLFQ)***) là thuật toán điều phối tổng quát nhất, cho phép **tiến trình di chuyển linh hoạt giữa các hàng đợi** dựa trên hành vi sử dụng CPU thực tế của nó trong quá trình chạy.

2. **Cấu trúc và cơ chế vận hành (minh họa theo Hình 2.8 Giáo trình):**

```text
  Tiến trình mới vào
         |
         v
  +--------------+     dùng hết tau = 8 ms
  | Hàng đợi Q0  |-----------------------------+
  | (RR, tau=8ms)|                             |
  +--------------+                             v
                                      +---------------+     dùng hết tau = 16 ms
                                      | Hàng đợi Q1   |--------------------------+
                                      | (RR, tau=16ms)|                          |
                                      +---------------+                          v
                                                                        +-------------+
                                                                        | Hàng đợi Q2 |
                                                                        |   (FCFS)    |
                                                                        +-------------+
```

   - **Phân tầng hàng đợi:** Hàng đợi `Ready-queue` được chia thành nhiều hàng đợi $Q_0, Q_1, \dots, Q_{k-1}$ có độ ưu tiên giảm dần ($Q_0$ cao nhất). Một tiến trình ở hàng đợi $Q_i$ chỉ được cấp CPU khi tất cả các hàng đợi có độ ưu tiên cao hơn ($Q_0, \dots, Q_{i-1}$) đều đang rỗi. Cơ chế thường hoạt động theo chế độ **có trưng dụng**: khi một tiến trình mới xuất hiện ở hàng đợi cao hơn, tiến trình đang chạy ở hàng đợi thấp hơn sẽ bị tạm dừng để nhường CPU.
   - **Cơ chế phản hồi (mối liên hệ ngược):**
     - **Khởi đầu ở mức cao nhất:** Mọi tiến trình mới vào hệ thống được đưa vào hàng đợi ưu tiên cao nhất $Q_0$ (dùng thuật toán `RR` với lượng tử thời gian nhỏ, ví dụ $\tau_0 = 8\text{ ms}$).
     - **Hạ cấp tiến trình ngốn CPU (*Demotion*):** Nếu tiến trình chạy xong hoặc tự nguyện nhường CPU để làm I/O trước khi hết $\tau_0$, nó rời hàng đợi (và khi hoàn tất I/O quay lại, nó giữ được ưu tiên cao). Ngược lại, nếu tiến trình tiêu thụ hết toàn bộ $\tau_0$ mà vẫn chưa xong chu kỳ CPU, bộ điều phối đánh giá đây là tiến trình hướng tính toán (*CPU-bound*) và **hạ cấp** nó xuống hàng đợi ưu tiên thấp hơn $Q_1$ (với lượng tử lớn hơn, ví dụ $\tau_1 = 16\text{ ms}$). Nếu ở $Q_1$ tiến trình tiếp tục dùng hết $\tau_1$, nó bị hạ xuống $Q_2$ (thường dùng `FCFS`).
     - **Nâng cấp chống nạn đói (*Aging / Promotion*):** Để tránh các tiến trình ở hàng đợi ưu tiên thấp bị bỏ đói vô hạn (*Starvation*) khi liên tục có tiến trình mới vào $Q_0$, những tiến trình phải chờ quá một ngưỡng thời gian xác định ở hàng đợi thấp sẽ được **đưa ngược trở lên** hàng đợi ưu tiên cao hơn.

3. **Năm (05) tham số xác định một bộ lập lịch `MLFQ`:**
   1. Số lượng các hàng đợi trong hệ thống.
   2. Thuật toán lập lịch được áp dụng riêng cho từng hàng đợi (`RR`, `FCFS`...).
   3. Phương pháp xác định khi nào một tiến trình được **nâng cấp** lên hàng đợi ưu tiên cao hơn (cơ chế *Aging*).
   4. Phương pháp xác định khi nào một tiến trình bị **hạ cấp** xuống hàng đợi ưu tiên thấp hơn (ví dụ: dùng hết $1$ hoặc $k$ lượng tử $\tau$).
   5. Phương pháp xác định hàng đợi ban đầu mà một tiến trình mới hoặc tiến trình vừa hoàn tất I/O sẽ đi vào.

4. **Ưu điểm và nhược điểm:**
   - **Ưu điểm:** Tự động phân loại tiến trình mà không cần biết trước thời gian CPU burst; ưu tiên tối đa cho các tiến trình tương tác ngắn (độ đáp ứng rất nhanh), đồng thời xử lý ổn định các tiến trình nặng ở nền và ngăn chặn được nạn đói nhờ cơ chế nâng cấp.
   - **Nhược điểm:** Cấu trúc phức tạp nhất, chi phí quản lý các hàng đợi cao hơn và đòi hỏi tinh chỉnh khéo léo $5$ tham số thiết kế để phù hợp với đặc thù tải của hệ thống.

---

**b) Mô phỏng hệ thống file dùng ánh xạ block (kích thước $1\text{ block} = 8\text{ KB}$)**

1. **Phân tích trạng thái đĩa ban đầu:**
   - Đĩa gồm $12$ block vật lý đánh số từ `(0)` đến `(11)`, mỗi block có kích thước $8\text{ KB}$ ($8192\text{ bytes}$).
   - File `Doc0.txt` đang chiếm $3$ block vật lý không liên tiếp với bảng ánh xạ block logic $\to$ block vật lý là: `0 -> (0)`, `1 -> (2)`, `2 -> (4)`.
   - Các block trống ban đầu ($9$ block): `(1), (3), (5), (6), (7), (8), (9), (10), (11)`.
   - **Quy ước cấp phát:** Khi cần cấp phát thêm block cho một file, hệ thống lấy các block trống có chỉ số nhỏ nhất hiện có (tăng dần từ `(0)` đến `(11)`).

2. **Bước 1: Tạo file `doc1.txt` kích thước $9\text{ KByte}$**
   - Số block cần cấp cho `doc1.txt`:

     $$\left\lceil \frac{9\text{ KB}}{8\text{ KB}} \right\rceil = 2\text{ blocks}.$$

   - Cụ thể: `doc1.txt (0)` chứa trọn $8\text{ KB}$ đầu tiên; `doc1.txt (1)` chứa $9 - 8 = 1\text{ KB}$ còn lại và còn trống $8 - 1 = 7\text{ KB}$ ở cuối block.
   - Chọn $2$ block trống có chỉ số nhỏ nhất hiện tại là `(1)` và `(3)`:
     - Gán `(1)` $\leftarrow$ `doc1.txt (0)`.
     - Gán `(3)` $\leftarrow$ `doc1.txt (1)`.
   - Bảng ánh xạ block của `doc1.txt`: `0 -> (1)`, `1 -> (3)` (danh sách block: `[1, 3]`).
   - Các block trống còn lại ($7$ block): `(5), (6), (7), (8), (9), (10), (11)`.

   **Trạng thái $12$ block đĩa sau Bước 1:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (2)` | `(5)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

3. **Bước 2: Ghi thêm vào file `doc1.txt` $14\text{ KByte}$ nữa**
   - Trước khi ghi thêm, `doc1.txt` có kích thước $9\text{ KB}$ (chiếm $2$ block `(1)` và `(3)`, trong đó block cuối `(3)` mới dùng $1\text{ KB}$ và còn dư $7\text{ KB}$).
   - Tổng kích thước mới của `doc1.txt` sau khi ghi nối tiếp $14\text{ KB}$ là:

     $$9\text{ KB} + 14\text{ KB} = 23\text{ KB}.$$

   - Tổng số block `doc1.txt` cần dùng là:

     $$\left\lceil \frac{23\text{ KB}}{8\text{ KB}} \right\rceil = 3\text{ blocks}.$$

   - Cụ thể: $7\text{ KB}$ đầu tiên của phần dữ liệu ghi thêm được ghi vào phần $7\text{ KB}$ còn trống trong block `(3)` (lấp đầy hoàn toàn `doc1.txt (1)` thành $8\text{ KB}$); phần dữ liệu còn lại $14 - 7 = 7\text{ KB}$ cần cấp thêm đúng $3 - 2 = 1$ block mới là `doc1.txt (2)` (còn dư $8 - 7 = 1\text{ KB}$ phân mảnh nội ở cuối block).
   - Chọn block trống có chỉ số nhỏ nhất hiện tại là `(5)` để gán cho `doc1.txt (2)`.
   - Bảng ánh xạ block của `doc1.txt`: `0 -> (1)`, `1 -> (3)`, `2 -> (5)` (danh sách block: `[1, 3, 5]`).
   - Các block trống còn lại ($6$ block): `(6), (7), (8), (9), (10), (11)`.

   **Trạng thái $12$ block đĩa sau Bước 2:**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` `Doc0.txt (0)` | `(1)` `doc1.txt (0)` | `(2)` `Doc0.txt (1)` | `(3)` `doc1.txt (1)` |
| `(4)` `Doc0.txt (2)` | `(5)` `doc1.txt (2)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

4. **Bước 3: Xóa file `doc0.txt` (`Doc0.txt`)**
   - Hệ điều hành tra bảng ánh xạ của `Doc0.txt`, thu hồi và giải phóng $3$ block vật lý `(0)`, `(2)`, `(4)` về trạng thái tự do, đồng thời xóa mục quản lý của `Doc0.txt` khỏi thư mục.
   - Trên đĩa lúc này chỉ còn tệp `doc1.txt` chiếm các block `(1)`, `(3)`, `(5)`.
   - Các block trống cuối cùng ($9$ block): `(0), (2), (4), (6), (7), (8), (9), (10), (11)`.

   **Trạng thái $12$ block đĩa sau Bước 3 (trạng thái cuối cùng):**

| | | | |
| :--- | :--- | :--- | :--- |
| `(0)` | `(1)` `doc1.txt (0)` | `(2)` | `(3)` `doc1.txt (1)` |
| `(4)` | `(5)` `doc1.txt (2)` | `(6)` | `(7)` |
| `(8)` | `(9)` | `(10)` | `(11)` |

   - **Bảng ánh xạ block cuối cùng của `doc1.txt`:** `0 -> (1)`, `1 -> (3)`, `2 -> (5)` (kích thước $23\text{ KB}$, chiếm $3$ block vật lý, phân mảnh nội ở block cuối là $24 - 23 = 1\text{ KB}$).

---

### Câu 5

#### 1. Đề bài
- Mô hình kinh tế của phần mềm tự do. Bản quyền phần mềm mã mở.
- Mô tả kiến trúc Xwindows.

#### 2. Kiến thức sử dụng
- **Kiến thức mở rộng về Phần mềm tự do, Bản quyền mã mở (GNU GPL / FSF / OSI) và Hệ thống cửa sổ X Windows (X11) trên UNIX/Linux** (theo quy chuẩn bổ trợ ngoài giáo trình C1–C5 của môn Hệ điều hành `MI3370`):
  - **Phần mềm tự do (*Free Software*) & Mô hình kinh tế:** $4$ quyền tự do cốt lõi của FSF (*Freedom 0–3*), bản chất "tự do" (*free speech*) không đồng nghĩa với "miễn phí" (*free beer*), và các mô hình kinh doanh bền vững quanh phần mềm tự do.
  - **Bản quyền phần mềm mã mở (*Open Source Licenses*):** Hai nhóm giấy phép chính (*Copyleft* như GNU GPL/LGPL/AGPL và *Permissive* như MIT/BSD/Apache 2.0), quyền thương mại và nghĩa vụ công bố mã nguồn.
  - **Kiến trúc X Windows (*X Window System / X11*):** Mô hình Client – Server ngược chiều thông thường, tách biệt cơ chế (*mechanism*) và chính sách (*policy*), các thành phần `X Server`, `X Client`, `X Protocol`, `Xlib`/`XCB`, `Window Manager` và tính trong suốt mạng.

#### 3. Cách tiếp cận & xử lý bài toán
- **Ý 1 (Mô hình kinh tế của phần mềm tự do & Bản quyền phần mềm mã mở):**
  - Nhấn mạnh ngay luận điểm trung tâm: phần mềm tự do **cho phép bán thương mại**, nhưng nguồn thu chủ yếu chuyển từ *bán giấy phép độc quyền bản sao* sang *bán dịch vụ, hỗ trợ kỹ thuật, tùy biến, lõi mở, cấp phép kép và hạ tầng đám mây*. Liệt kê $5$–$6$ mô hình kinh tế tiêu biểu kèm ví dụ thực tế (Red Hat, MySQL, GitLab...).
  - Phân tích bản quyền phần mềm mã mở qua $4$ quyền tự do nền tảng (FSF) / chuẩn nguồn mở (OSI) và phân biệt rạch ròi $2$ dòng giấy phép: **Copyleft (`GPL`, `LGPL`, `AGPL`)** vs **Phi Copyleft / Dễ dãi (`MIT`, `BSD`, `Apache 2.0`)**, nêu rõ nghĩa vụ công bố mã nguồn và điều kiện tái phân phối thương mại.
- **Ý 2 (Kiến trúc X Windows):**
  - Vẽ sơ đồ kiến trúc các lớp và luồng giao tiếp của hệ thống X11.
  - Làm rõ vai trò trái ngược trực giác thông thường của **`X Server`** (chạy trên máy có màn hình/bàn phím/chuột của người dùng, trực tiếp điều khiển phần cứng hiển thị và nhận nhập liệu) và **`X Client`** (các ứng dụng đồ họa có thể chạy cục bộ hoặc trên máy chủ từ xa qua mạng).
  - Giải thích đầy đủ **`X Protocol`** (giao thức 4 loại thông điệp: *Request, Reply, Event, Error*), **`Xlib`/`XCB` & Toolkits**, và vai trò đặc biệt của **`Window Manager`** (quản lý chính sách hiển thị cửa sổ tách biệt khỏi cơ chế vẽ của `X Server`).
- **Lỗi dễ mất điểm:** Đồng nhất "phần mềm tự do" với "miễn phí không được bán"; không phân biệt được nhóm giấy phép `GPL` (Copyleft) với `MIT`/`BSD` (Permissive); hoặc nhầm ngược vai trò của `X Server` và `X Client` trong kiến trúc X Windows.

#### 4. Lời giải chuẩn tự luận

**a) Mô hình kinh tế của phần mềm tự do và Bản quyền phần mềm mã mở**

1. **Mô hình kinh tế của phần mềm tự do:**
   - Theo triết lý của Tổ chức Phần mềm Tự do (*Free Software Foundation — FSF*), "tự do" (*free as in free speech*) là quyền tự do kiểm soát phần mềm, hoàn toàn **không có nghĩa là phi thương mại** (*free as in free beer*). Thực tế, phần mềm tự do vẫn tạo ra giá trị kinh tế khổng lồ thông qua việc chuyển trọng tâm doanh thu từ **bán bản quyền đóng gói độc quyền** sang **bán giá trị gia tăng, dịch vụ và hệ sinh thái** xung quanh mã nguồn:
     1. **Bán dịch vụ hỗ trợ kỹ thuật, bảo trì và thuê bao doanh nghiệp (*Support & Subscription Model*):** Phân phối phần mềm miễn phí hoặc mở mã nguồn công khai, thu phí từ hợp đồng hỗ trợ kỹ thuật dài hạn, cung cấp bản vá bảo mật được kiểm chứng, cam kết chất lượng dịch vụ (*SLA*), đào tạo và tư vấn vận hành hệ thống lớn (ví dụ: **Red Hat** với Red Hat Enterprise Linux, SUSE, Canonical với Ubuntu Pro).
     2. **Phát triển theo đơn đặt hàng và tích hợp hệ thống (*Custom Development & Integration*):** Các công ty nhận hợp đồng từ khách hàng/tổ chức để xây dựng tính năng mới, tối ưu hóa cho phần cứng chuyên biệt, hoặc tích hợp phần mềm mã mở vào quy trình nghiệp vụ riêng.
     3. **Mô hình Lõi mở (*Open Core*):** Phát hành phần lõi cơ bản dưới dạng mã nguồn mở miễn phí để thu hút cộng đồng rộng lớn (*Community Edition*), đồng thời thương mại hóa các mô-đun nâng cao phục vụ doanh nghiệp như quản trị tập trung, kiểm toán bảo mật, sao lưu phân tán (*Enterprise Edition* — ví dụ: GitLab, MongoDB, Elastic).
     4. **Cấp phép kép (*Dual Licensing*):** Tác giả nắm giữ toàn quyền sở hữu mã nguồn phát hành phần mềm dưới một giấy phép Copyleft chặt (như `GNU GPL`) cho cộng đồng miễn phí, đồng thời bán giấy phép thương mại riêng cho những công ty muốn nhúng phần mềm đó vào sản phẩm mã đóng mà không phải công bố mã nguồn sản phẩm của họ (ví dụ: MySQL, thư viện Qt).
     5. **Phần mềm như một dịch vụ (*SaaS / Managed Cloud Hosting*):** Cung cấp phần mềm mã mở được cài đặt, tối ưu và vận hành sẵn trên hạ tầng đám mây để thu phí thuê bao theo mức độ sử dụng (ví dụ: WordPress.com, các dịch vụ cơ sở dữ liệu đám mây).
     6. **Kinh doanh phần cứng đi kèm và tài trợ cộng đồng (*Hardware Bundling & Sponsorship*):** Các hãng sản xuất máy chủ, thiết bị mạng, điện thoại tài trợ phát triển nhân Linux và trình điều khiển tự do nhằm bán thiết bị phần cứng (như router, máy chủ, thiết bị IoT, hệ sinh thái Android).

2. **Bản quyền phần mềm mã mở (*Open Source Licensing*):**
   - Bản quyền phần mềm tự do / mã mở vẫn dựa trên luật bản quyền sở hữu trí tuệ hiện hành, nhưng thay vì dùng bản quyền để cấm sao chép, tác giả dùng **giấy phép mã mở** để trao quyền cho người dùng được tiếp cận mã nguồn, nghiên cứu, sửa đổi và tái phân phối (đảm bảo $4$ quyền tự do cốt lõi của FSF: *chạy mọi mục đích*, *nghiên cứu/sửa mã nguồn*, *phân phối bản sao*, *cải tiến và phát hành bản sửa đổi* — và đáp ứng $10$ tiêu chí định nghĩa nguồn mở của OSI).
   - Các giấy phép phần mềm mã mở phổ biến được chia làm **$2$ nhóm chính**:
     - **Nhóm giấy phép Copyleft (lây lan — tiêu biểu là `GNU GPL`, `LGPL`, `AGPL`):**
       - *Quyền:* Cho phép bất kỳ ai sử dụng, sửa đổi, sao chép và **bán thương mại** phần mềm tự do (thu phí bản sao hoặc dịch vụ).
       - *Nghĩa vụ bắt buộc:* Khi phân phối bản nhị phân hoặc bản đã sửa đổi, người phân phối **bắt buộc phải cung cấp đầy đủ mã nguồn tương ứng**, giữ nguyên ghi nhận bản quyền tác giả gốc và **bắt buộc sản phẩm phái sinh (*derivative work*) phải tiếp tục áp dụng đúng giấy phép GPL** (ngăn chặn việc đóng kín mã nguồn thành phần mềm độc quyền).
       - *Biến thể:* `LGPL` (*Lesser GPL*) cho phép phần mềm mã đóng liên kết động với thư viện mã mở mà không bị ép mở mã nguồn ứng dụng; `AGPL` mở rộng nghĩa vụ công bố mã nguồn cả khi phần mềm chạy dưới dạng dịch vụ mạng (*SaaS*).
     - **Nhóm giấy phép Dễ dãi / Phi Copyleft (*Permissive Licenses* — tiêu biểu là `MIT`, `BSD`, `Apache License 2.0`):**
       - *Quyền:* Cho phép sử dụng, sửa đổi, phân phối lại và **được phép tích hợp vào phần mềm thương mại mã đóng** mà **không bắt buộc** phải công bố mã nguồn của phần mềm phái sinh.
       - *Nghĩa vụ bắt buộc:* Phải giữ nguyên thông báo bản quyền gốc (*Copyright notice*), văn bản giấy phép và điều khoản miễn trừ trách nhiệm bảo hành của tác giả; riêng `Apache 2.0` bổ sung điều khoản cấp quyền sử dụng bằng sáng chế liên quan và yêu cầu ghi chú rõ các tệp đã chỉnh sửa.

---

**b) Mô tả kiến trúc X Windows (*X Window System / X11*)**

1. **Nguyên lý thiết kế tổng quát:**
   - **X Windows** (thường gọi tắt là **X** hoặc **X11**) là hệ thống cửa sổ đồ họa chuẩn trên UNIX/Linux, được thiết kế tại MIT dựa trên hai nguyên tắc cốt lõi:
     1. **Kiến trúc Client – Server trong suốt mạng (*Network-transparent Client–Server*):** Phân tách hoàn toàn nơi thực thi tính toán của ứng dụng với nơi hiển thị đồ họa vật lý.
     2. **Tách biệt Cơ chế (*Mechanism*) và Chính sách (*Policy*):** Hệ thống X chỉ cung cấp cơ chế vẽ điểm ảnh, cửa sổ, font chữ và truyền sự kiện nhập liệu, còn mọi quyết định giao diện trông như thế nào (khung viền, thanh tiêu đề, cách sắp xếp cửa sổ...) được giao cho phần mềm riêng bên ngoài.

2. **Sơ đồ kiến trúc X Windows:**

```text
+----------------------------------+        +----------------------------------+
|    Ứng dụng X (X Client 1)       |        |   Trình quản lý cửa sổ (WM)      |
|  (xterm, trình duyệt, soạn thảo) |        |   (Một X Client đặc biệt: policy)|
+----------------+-----------------+        +----------------+-----------------+
                 |                                           |
     [Toolkits: GTK / Qt / Motif]                [Thư viện: Xlib / XCB]
     [Thư viện nền: Xlib / XCB  ]                            |
                 |                                           |
                 +---------------------+---------------------+
                                       |
                   Giao thức X (X Protocol over Socket / TCP-IP)
                   - Client -> Server: Requests (yêu cầu vẽ, tạo cửa sổ)
                   - Server -> Client: Replies, Events, Errors
                                       |
                                       v
                 +-------------------------------------------+
                 |                 X SERVER                  |
                 |  - Quản lý Display (Màn hình / GPU)       |
                 |  - Quản lý Input (Bàn phím / Chuột)       |
                 |  - Cơ chế hiển thị (Mechanism)            |
                 +---------------------+---------------------+
                                       |
                          [Nhân HĐH & Driver phần cứng]
                                       |
                    +------------------+------------------+
                    v                                     v
           [Màn hình vật lý]                   [Bàn phím & Chuột]
```

3. **Các thành phần chính trong kiến trúc X Windows:**
   - **`X Server` (Máy chủ hiển thị):**
     - **Vị trí và vai trò:** Chạy trực tiếp trên máy tính cục bộ nơi có **màn hình, bàn phím và chuột** mà người dùng đang ngồi thao tác (lưu ý: vai trò *Server/Client* trong X Windows ngược với mô hình Web thông thường — máy trước mặt người dùng đóng vai trò là `Server` cung cấp dịch vụ hiển thị và nhập liệu cho các chương trình ứng dụng sử dụng).
     - **Chức năng:** Điều khiển trực tiếp phần cứng đồ họa (qua driver trong nhân HĐH) để vẽ cửa sổ, văn bản, hình khối theo yêu cầu từ các ứng dụng; đồng thời thu thập các ngắt nhập liệu từ bàn phím, chuột rồi định tuyến sự kiện (*Event*) tới đúng cửa sổ ứng dụng đang hoạt động.
   - **`X Client` (Các ứng dụng đồ họa):**
     - **Vị trí và vai trò:** Là các chương trình ứng dụng (trình soạn thảo, `xterm`, trình duyệt web...). `X Client` có thể chạy ngay trên **cùng máy cục bộ** với `X Server` (giao tiếp nhanh qua UNIX domain socket / bộ nhớ dùng chung) hoặc chạy trên **một máy chủ ở xa qua mạng** (giao tiếp qua TCP/IP) nhưng hiển thị giao diện ngay trên màn hình máy người dùng.
     - **Chức năng:** Không bao giờ truy cập trực tiếp phần cứng màn hình; mọi thao tác vẽ cửa sổ đều được gửi dưới dạng yêu cầu tới `X Server` thông qua thư viện lập trình **`Xlib`** / **`XCB`** và các bộ công cụ giao diện bậc cao (*Toolkits* như GTK, Qt, Motif).
   - **Giao thức X (*X Protocol*):**
     - Là giao thức truyền thông điệp hai chiều chuẩn hóa trên nền luồng byte tin cậy (độc lập với hệ điều hành, ngôn ngữ lập trình và kiến trúc CPU), gồm $4$ loại gói tin:
       1. *Requests* (Client $\to$ Server): yêu cầu tạo/xóa cửa sổ, vẽ đường nét, hiển thị chữ.
       2. *Replies* (Server $\to$ Client): phản hồi thông tin khi Client truy vấn trạng thái màn hình/cửa sổ.
       3. *Events* (Server $\to$ Client): thông báo sự kiện phần cứng hoặc thay đổi cửa sổ (nhấn phím, nhấp/di chuột, cửa sổ cần vẽ lại `Expose`).
       4. *Errors* (Server $\to$ Client): báo lỗi khi yêu cầu từ Client không hợp lệ.
   - **Trình quản lý cửa sổ (*Window Manager — WM*):**
     - Là một **`X Client` đặc biệt** chịu trách nhiệm về **chính sách giao diện (*policy*)** mà `X Server` cố tình bỏ trống: vẽ thanh tiêu đề, đường viền, nút đóng/phóng to/thu nhỏ, cho phép kéo thả di chuyển/thay đổi kích thước cửa sổ, chuyển đổi tiêu điểm (*focus*) và quản lý bàn làm việc ảo (*workspaces*). Vì WM tách rời khỏi `X Server`, người dùng có thể thay đổi hoàn toàn phong cách giao diện (từ `twm`, `i3` dạng lát gạch đến `KWin`, `Mutter`) mà không cần sửa đổi `X Server`.
   - *(Mở rộng liên kết hệ thống)* Trên nền tảng đó, các **Môi trường máy tính để bàn (*Desktop Environment*)** như GNOME, KDE hay XFCE kết hợp thêm Trình quản lý hiển thị (`Display Manager` như GDM/LightDM quản lý đăng nhập đồ họa), Window Manager và bộ ứng dụng đồng nhất.

4. **Chu trình xử lý một tương tác người dùng trong X Windows:**
   - Khi người dùng nhấp chuột vào một nút trên cửa sổ: (1) Thiết bị chuột gửi ngắt tới nhân HĐH $\to$ (2) `X Server` đọc dữ liệu tọa độ từ driver, xác định cửa sổ của `X Client` nào đang nằm tại tọa độ đó và gửi gói tin **Event** qua `X Protocol` $\to$ (3) `X Client` nhận sự kiện qua `Xlib`/Toolkit, xử lý logic nghiệp vụ và gửi gói tin **Request** yêu cầu vẽ lại trạng thái nút $\to$ (4) `X Server` thực thi lệnh vẽ lên màn hình vật lý.
