# Tuần 5 - Bài 3: Navigation - luồng dữ liệu giữa các màn hình (SmartTasks)

Mục tiêu:
- Hiểu luồng dữ liệu giữa các màn hình
- Biết cách truyền dữ liệu từ màn hình này sang màn hình khác

Luồng quên mật khẩu gồm 4 màn:

1. Forget Password: nhập email → truyền email sang màn 2
2. Verify Code: nhập mã OTP 5 số → truyền email + otp sang màn 3
3. Create new password: nhập mật khẩu mới → truyền email + otp + password sang màn 4
4. Confirm: hiển thị lại dữ liệu; bấm Submit → gửi email, otp, password ngược về màn 1 và hiển thị ở đó

Cách truyền dữ liệu:
- Đi tới: gắn dữ liệu vào route, ví dụ `verify/{email}`, đọc lại bằng `arguments`
- Quay về: ghi vào `savedStateHandle` của màn 1 rồi `popBackStack("forgot")`

Code: [SmartTasks](SmartTasks/app/src/main/java/com/ntuyen/smarttasks)
