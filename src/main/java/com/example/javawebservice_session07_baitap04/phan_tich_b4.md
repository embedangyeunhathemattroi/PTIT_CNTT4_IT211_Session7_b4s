# PHÂN TÍCH & SO SÁNH @RestControllerAdvice VÀ @AfterThrowing

## 1. Bảng so sánh

| Tiêu chí                  | @RestControllerAdvice        | @AfterThrowing                    |
| ------------------------- | ---------------------------- | --------------------------------- |
| Mục đích chính            | Xử lý Exception cho REST API | Theo dõi/log khi Exception xảy ra |
| Phạm vi hoạt động         | Toàn bộ Controller           | Các method khớp Pointcut          |
| Can thiệp HTTP Response   | Có                           | Không                             |
| Tùy chỉnh JSON trả về     | Rất tốt                      | Không phù hợp                     |
| Thay đổi HTTP Status      | Có thể                       | Không trực tiếp                   |
| Ẩn StackTrace khỏi Client | Có                           | Không                             |
| Ghi log ngầm              | Có thể nhưng không chuyên    | Rất phù hợp                       |
| Phù hợp Audit Log         | Không tối ưu                 | Tối ưu                            |
| Phù hợp xử lý API Error   | Tốt nhất                     | Không phù hợp                     |
| Ảnh hưởng business logic  | Không                        | Không                             |
| Độ chuyên nghiệp          | Chuẩn REST API               | Chuẩn AOP Logging                 |

---

## 2. Phân tích

### @RestControllerAdvice

`@RestControllerAdvice` là cơ chế Global Exception Handler của Spring Boot.

Nó dùng để:

* bắt Exception toàn cục
* chuẩn hóa JSON response
* trả đúng HTTP Status
* ẩn thông tin nhạy cảm

Ví dụ:

```json id="8ylxv4"
{
  "status": 404,
  "message": "Không tìm thấy"
}
```

Ưu điểm:

* Client nhận JSON thống nhất
* Không lộ StackTrace
* Không cần try-catch trong Service

Đây là công cụ phù hợp nhất để xử lý lỗi cho Frontend/API.

---

### @AfterThrowing

`@AfterThrowing` là Advice của Spring AOP.

Nó chạy khi method ném Exception.

Mục đích chính:

* ghi log lỗi
* audit
* monitoring
* tracking hệ thống

Ví dụ:

```java id="ccyd2z"
@AfterThrowing(
    pointcut = "execution(* com.elearning..*(..))",
    throwing = "ex"
)
```

Ưu điểm:

* ghi log ngầm
* không làm rác Service
* dễ monitor hệ thống

Nhược điểm:

* không đổi được JSON response
* không phù hợp xử lý HTTP API

---

## 3. Lựa chọn đúng trong bài toán

### Dùng @RestControllerAdvice để:

* xử lý HTTP Response
* trả JSON chuẩn
* đổi HTTP Status
* ẩn StackTrace

---

### Dùng @AfterThrowing để:

* ghi Audit Log
* ghi log lỗi nội bộ
* debug hệ thống
* monitoring

---

## 4. Kết luận

Hai công cụ không thay thế nhau mà bổ trợ cho nhau.

### @RestControllerAdvice

Phục vụ phía Client/API.

### @AfterThrowing

Phục vụ phía nội bộ hệ thống (Audit/Logging).

Kiến trúc đúng thường sẽ:

* dùng `@RestControllerAdvice` để trả JSON lỗi chuẩn
* dùng `@AfterThrowing` để ghi log chi tiết ra file hoặc monitoring system
