# PHÂN TÍCH BÀI TOÁN

## 1. Input / Output

### Input
- Người dùng gọi các hàm giao dịch:
    - withdraw(amount, otp)
    - transfer(toUser, amount, otp)
    - getBalance()

- OTP được truyền vào dưới dạng String.

### Output
- Nếu OTP hợp lệ:
  -> Cho phép phương thức thực thi bình thường.

- Nếu OTP null hoặc rỗng:
  -> Ném RuntimeException hoặc trả lỗi xác thực OTP.

- Nếu phương thức không yêu cầu OTP:
  -> Chạy bình thường không kiểm tra.

---

## 2. Vấn đề của cách làm cũ

Code kiểm tra OTP:

if (!verifyOtp(otp))

được lặp lại ở nhiều phương thức.

Hậu quả:
- Vi phạm nguyên tắc DRY (Don't Repeat Yourself)
- Logic bảo mật bị trộn với business logic
- Khó bảo trì
- Dễ quên kiểm tra OTP khi thêm chức năng mới

---

## 3. Tại sao Custom Annotation tốt hơn Pointcut theo tên hàm?

### Cách cũ: quét theo tên hàm

Ví dụ:

execution(* *withdraw*(..))

Nhược điểm:
- Phụ thuộc tên hàm
- Dev đổi tên method dễ làm hỏng security
- Không rõ ràng method nào cần OTP
- Khó mở rộng

---

### Cách mới: dùng @RequiresOTP

Ví dụ:

@RequiresOTP
public String withdraw(...)

Ưu điểm:
- Rõ ràng
- Dễ đọc
- Dễ bảo trì
- Không phụ thuộc tên hàm
- Chỉ cần gắn annotation là tự động bảo mật
- Dễ mở rộng cho các rule khác

---

## 4. Kiến trúc đạt được

Business Logic:
- Chỉ xử lý nghiệp vụ

Aspect:
- Xử lý bảo mật OTP

Annotation:
- Đánh dấu method cần bảo vệ

=> Đúng tư tưởng AOP:
Tách cross-cutting concern ra khỏi business logic.


    