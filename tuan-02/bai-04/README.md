# Tuần 2 - Bài 4: Tổng hợp for + if + nullable

Bảng điểm lớp, có sinh viên chưa có điểm.

1. Class `Student` gồm `name: String` và `score: Double?`
2. Dùng `for` hiển thị tên, điểm, xếp loại (dùng lại hàm `classify` của Bài 3). Nếu `score == null` thì hiện "Chưa có điểm"
3. Dùng `for` + `if` để tính: điểm trung bình lớp (bỏ qua người chưa có điểm), số sinh viên Giỏi, số sinh viên chưa có điểm, điểm cao nhất

Dữ liệu: An 9.0 · Bình 7.2 · Chi (chưa có) · Dũng 4.5 · Em 5.8
Kết quả: TB 6.63 · 1 Giỏi · 1 chưa có điểm · cao nhất 9.0

Code chính: [MainActivity.kt](ClassScore/app/src/main/java/com/ntuyen/classscore/MainActivity.kt)
