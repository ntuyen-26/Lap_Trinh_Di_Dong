# Tuần 2 - Bài 2: Vòng lặp for và kiểu nullable

Hiển thị danh sách sinh viên, xử lý dữ liệu bị thiếu.

1. Class `Student` gồm `name: String`, `email: String?`, `phone: String?`
2. Danh sách 5 sinh viên, có người thiếu email hoặc số điện thoại (`null`)
3. Dùng `for` để tạo các thẻ sinh viên
4. Trường bị `null` hiện "Chưa cập nhật" bằng toán tử `?:` (Elvis, tương đương `??`)
5. Dùng `for` đếm số sinh viên thiếu email, hiển thị ở cuối danh sách

Code chính: [MainActivity.kt](StudentList/app/src/main/java/com/ntuyen/studentlist/MainActivity.kt)
