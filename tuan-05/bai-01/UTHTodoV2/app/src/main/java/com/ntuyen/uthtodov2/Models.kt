package com.ntuyen.uthtodov2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

// =============== OOP trong bài ===============
// 1. sealed class Screen      : mỗi màn hình là một object, gom route vào một chỗ
// 2. sealed class Illustration: mỗi trang onboarding có một kiểu hình minh hoạ
// 3. data class OnboardingPage: dữ liệu một trang onboarding
// 4. abstract class Task + StudyTask / LifeTask: kế thừa, override, đa hình

// ---------- 1. Các màn hình (dùng cho Navigation) ----------
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
}

// ---------- 2 + 3. Onboarding ----------
sealed class Illustration {
    object Checklist : Illustration()
    object Categories : Illustration()
    class Reminder(val message: String) : Illustration()
}

data class OnboardingPage(
    val title: String,
    val description: String,
    val illustration: Illustration
)

val onboardingPages = listOf(
    OnboardingPage(
        "Mọi việc, gọn trong một chỗ",
        "Ghi lại bài tập, việc nhà, lịch hẹn. Không còn quên việc nào.",
        Illustration.Checklist
    ),
    OnboardingPage(
        "Chia theo Học tập và Cuộc sống",
        "Mỗi việc có nhóm riêng, nhìn là biết hôm nay cần lo gì.",
        Illustration.Categories
    ),
    OnboardingPage(
        "Nhắc đúng lúc",
        "Bật thông báo để UTH Todo nhắc bạn trước hạn chót.",
        Illustration.Reminder("Ôn bài Toán lúc 19:00")
    )
)

// ---------- 4. Công việc: lớp cha trừu tượng và các lớp con ----------
abstract class Task(
    val id: Int,
    val title: String,
    val time: String
) {
    // Dùng state để giao diện tự cập nhật khi tick hoàn thành
    var isDone by mutableStateOf(false)

    // Mỗi lớp con tự định nghĩa nhóm và màu của mình
    abstract val category: String
    abstract val tagColor: Color
    abstract val tagBackground: Color

    // Lớp con có thể override để mô tả khác
    open fun summary(): String = "$time · $category"
}

class StudyTask(id: Int, title: String, time: String, val subject: String) :
    Task(id, title, time) {
    override val category = "Học tập"
    override val tagColor = Color(0xFF3B5BDB)
    override val tagBackground = Color(0xFFE5EBFF)
    override fun summary() = "$time · Môn $subject"
}

class LifeTask(id: Int, title: String, time: String, val place: String) :
    Task(id, title, time) {
    override val category = "Cuộc sống"
    override val tagColor = Color(0xFFC2620A)
    override val tagBackground = Color(0xFFFFEEDC)
    override fun summary() = "$time · Tại $place"
}

// Danh sách công việc mẫu: kiểu List<Task> chứa cả StudyTask lẫn LifeTask (đa hình)
fun sampleTasks(): List<Task> = listOf(
    StudyTask(1, "Ôn bài Toán", "19:00", "Toán cao cấp"),
    StudyTask(2, "Nộp bài Lập trình di động", "23:59", "LTDĐ"),
    LifeTask(3, "Đi chợ mua đồ ăn", "17:30", "chợ Bà Chiểu"),
    LifeTask(4, "Dọn phòng", "09:00", "nhà"),
    StudyTask(5, "Đọc chương 3 Kotlin", "21:00", "Kotlin")
)
