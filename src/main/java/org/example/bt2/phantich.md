# Phần 1 – Lý thuyết

| Tiêu chí | POST | PUT |
| :--- | :--- | :--- |
| **Mục đích** | Tạo mới tài nguyên | Cập nhật hoặc thay thế toàn bộ tài nguyên |
| **Idempotent** | Không | Có |
| **Khi gọi nhiều lần** | Tạo nhiều dữ liệu mới | Kết quả vẫn giống nhau |
| **Ai sinh ID** | Server thường tự sinh | Client thường biết trước ID |
| **Ví dụ** | Tạo đơn hàng mới | Cập nhật đơn hàng có id |

### Giải thích Idempotent:

* **POST:** Gửi 2 lần → có thể tạo ra 2 đơn hàng khác nhau.
* **PUT:** Gửi nhiều lần cùng dữ liệu → tài nguyên vẫn giữ nguyên một trạng thái.

### Kết luận:
Đồng nghiệp B đúng.

**Vì:**
* Đang tạo mới đơn hàng.
* `orderId` do server tự sinh.
* Client chưa biết ID trước.
* Theo chuẩn REST, tạo mới tài nguyên nên dùng POST.

**Endpoint đúng:**
```http
POST /api/v1/orders