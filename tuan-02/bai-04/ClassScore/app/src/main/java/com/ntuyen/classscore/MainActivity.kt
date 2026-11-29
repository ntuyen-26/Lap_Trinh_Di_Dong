package com.ntuyen.classscore

import android.os.Bundle
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ntuyen.classscore.ui.theme.ClassScoreTheme

// 1. Class Student: name bắt buộc, score có thể null (chưa có điểm)
class Student(
    val name: String,
    val score: Double?
)

// Dữ liệu khai báo sẵn
val students = listOf(
    Student("Nguyễn Văn An", 9.0),
    Student("Trần Thị Bình", 7.2),
    Student("Lê Minh Chi", null),
    Student("Phạm Quốc Dũng", 4.5),
    Student("Võ Thanh Em", 5.8)
)

val NavyBlue = Color(0xFF2C4372)
val PageBackground = Color(0xFFF1F3F7)
val GrayText = Color(0xFF6B7280)

// Hàm xếp loại dùng lại từ Bài 2
fun classify(score: Double): String {
    if (score < 0 || score > 10) {
        return "Không hợp lệ"
    } else if (score >= 8.0) {
        return "Giỏi"
    } else if (score >= 6.5) {
        return "Khá"
    } else if (score >= 5.0) {
        return "Trung bình"
    } else {
        return "Yếu"
    }
}

// Màu chữ xếp loại (dùng lại từ Bài 2)
fun textColor(rank: String): Color {
    if (rank == "Giỏi") return Color(0xFF2E7D32)
    else if (rank == "Khá") return Color(0xFF1E5BB8)
    else if (rank == "Trung bình") return Color(0xFFB26A00)
    else if (rank == "Yếu") return Color(0xFFC0392B)
    else return GrayText
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClassScoreTheme {
                ClassScoreScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassScoreScreen() {
    // 3. Dùng for + if để tính thống kê
    var total = 0.0          // tổng điểm của người đã có điểm
    var countWithScore = 0   // số người đã có điểm
    var countGood = 0        // số sinh viên Giỏi
    var countNoScore = 0     // số sinh viên chưa có điểm
    var highest = 0.0        // điểm cao nhất

    for (student in students) {
        val s = student.score
        if (s == null) {
            countNoScore++
        } else {
            total += s
            countWithScore++
            if (classify(s) == "Giỏi") countGood++
            if (s > highest) highest = s
        }
    }

    // Điểm trung bình lớp (bỏ qua người chưa có điểm)
    var average = 0.0
    if (countWithScore > 0) average = total / countWithScore

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bảng điểm lớp", color = Color.White, fontSize = 20.sp) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NavyBlue)
            )
        },
        containerColor = PageBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Thẻ thống kê
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyBlue, RoundedCornerShape(12.dp))
                    .padding(18.dp)
            ) {
                Column {
                    Text("Điểm trung bình lớp", fontSize = 13.sp, color = Color(0xFFC9D3E6))
                    Text(String.format(Locale.US, "%.2f", average), fontSize = 44.sp,
                        fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = Color(0xFF4A6191))
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        StatItem("Giỏi", "$countGood", Modifier.weight(1f))
                        StatItem("Chưa có điểm", "$countNoScore", Modifier.weight(1f))
                        StatItem("Cao nhất", "$highest", Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("DANH SÁCH · ${students.size} SINH VIÊN", fontSize = 13.sp,
                color = GrayText, fontWeight = FontWeight.Medium, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // 2. Dùng for hiển thị tên, điểm, xếp loại
            for (student in students) {
                StudentRow(student)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String, modifier: Modifier) {
    Column(modifier = modifier) {
        Text(label, fontSize = 12.sp, color = Color(0xFFC9D3E6))
        Text(value, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
    }
}

@Composable
fun StudentRow(student: Student) {
    val s = student.score

    // Nếu score == null thì hiện "Chưa có điểm"
    var rankText = "Chưa có điểm"
    var rankColor = GrayText
    var scoreText = "—"
    var scoreColor = Color(0xFF9CA3AF)
    if (s != null) {
        rankText = classify(s)
        rankColor = textColor(rankText)
        scoreText = s.toString()
        scoreColor = Color(0xFF111827)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(10.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(student.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(rankText, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = rankColor)
            }
            Text(scoreText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = scoreColor)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClassScorePreview() {
    ClassScoreTheme {
        ClassScoreScreen()
    }
}
