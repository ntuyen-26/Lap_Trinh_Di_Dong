# Tuần 4 - Bài 1: Navigation + LazyColumn

Ứng dụng 3 màn hình với khả năng điều hướng giữa các màn hình:

- Root → List (Lazy) → Detail
- Detail → List (Lazy) → Root
- Detail → Root (nút BACK TO ROOT)

Màn List dùng `LazyColumn` hiển thị 1.000.000 dòng mà vẫn mượt, vì chỉ tạo những dòng đang hiện trên màn hình.

Code: [UTHNavigation](UTHNavigation/app/src/main/java/com/ntuyen/uthnavigation)
