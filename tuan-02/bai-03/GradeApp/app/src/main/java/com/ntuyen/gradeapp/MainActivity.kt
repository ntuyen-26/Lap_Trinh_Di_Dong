package com.ntuyen.gradeapp

import android.os.Bundle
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
import com.ntuyen.gradeapp.ui.theme.GradeAppTheme

// 1. Biến điểm có giá trị 8.5
val score = 8.5

// 4. Các điểm dùng cho phần "Kiểm tra thêm"
val testScores = listOf(9.0, 7.0, 5.5, 3.0, 11.0)

val NavyBlue = Color(0xFF2C4372)
val PageBackground = Color(0xFFF1F3F7)
val GrayText = Color(0xFF6B7280)

// 2. Hàm nhận điểm, trả về xếp loại (dùng if / else)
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

// 3. Màu chữ của xếp loại cũng chọn bằng if
fun textColor(rank: String): Color {
    if (rank == "Giỏi") return Color(0xFF2E7D32)
    else if (rank == "Khá") return Color(0xFF1E5BB8)
    else if (rank == "Trung bình") return Color(0xFFB26A00)
    else if (rank == "Yếu") return Color(0xFFC0392B)
    else return GrayText
}

// Màu nền nhạt phía sau chữ xếp loại
fun backgroundColor(rank: String): Color {
    if (rank == "Giỏi") return Color(0xFFE8F5E9)
    else if (rank == "Khá") return Color(0xFFE3EDFB)
    else if (rank == "Trung bình") return Color(0xFFFDF0DC)
    else if (rank == "Yếu") return Color(0xFFFDE8E8)
    else return Color(0xFFEEF0F3)
}

// Hiển thị 9.0 thành "9", 5.5 giữ nguyên "5.5"
fun formatScore(value: Double): String {
    if (value % 1.0 == 0.0) return value.toInt().toString()
    else return value.toString()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GradeAppTheme {
                GradeScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeScreen() {
    val rank = classify(score)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Xếp loại học lực", color = Color.White, fontSize = 20.sp) },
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
            // Thẻ điểm trung bình
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Điểm trung bình", fontSize = 14.sp, color = GrayText)
                    Text(formatScore(score), fontSize = 56.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(backgroundColor(rank), RoundedCornerShape(8.dp))
                            .padding(vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(rank, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                            color = textColor(rank))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("KIỂM TRA THÊM", fontSize = 13.sp, color = GrayText,
                fontWeight = FontWeight.Medium, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // Danh sách kiểm tra thêm
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp)
            ) {
                Column {
                    for (i in testScores.indices) {
                        CheckRow(testScores[i])
                        if (i < testScores.size - 1) {
                            HorizontalDivider(color = Color(0xFFE5E7EB))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CheckRow(value: Double) {
    val rank = classify(value)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Điểm ${formatScore(value)}", fontSize = 16.sp)
        Box(
            modifier = Modifier
                .background(backgroundColor(rank), RoundedCornerShape(6.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(rank, fontSize = 13.sp, fontWeight = FontWeight.Medium,
                color = textColor(rank))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GradePreview() {
    GradeAppTheme {
        GradeScreen()
    }
}
