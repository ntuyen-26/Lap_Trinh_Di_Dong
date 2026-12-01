# Tuần 5 - Bài 1: Navigation + OOP (UTH Todo V2)

Luồng màn hình:

1. Start (Splash): logo, thanh tiến trình chạy 2 giây, phiên bản 2.1.0, rồi tự chuyển sang Onboarding
2. Onboarding 3 bước (vuốt ngang hoặc bấm "Tiếp tục", có nút "Bỏ qua"):
   - Mọi việc, gọn trong một chỗ
   - Chia theo Học tập và Cuộc sống
   - Nhắc đúng lúc
3. Home: danh sách công việc hôm nay, lọc theo Học tập / Cuộc sống, tick để đánh dấu đã xong

OOP trong bài (file `Models.kt`):

- `sealed class Screen`: các route của Navigation
- `sealed class Illustration` + `data class OnboardingPage`: dữ liệu từng trang onboarding
- `abstract class Task` với 2 lớp con `StudyTask`, `LifeTask`: kế thừa, override `category`, `summary()`, đa hình khi hiển thị chung trong `List<Task>`

Code: [UTHTodoV2](UTHTodoV2/app/src/main/java/com/ntuyen/uthtodov2)
