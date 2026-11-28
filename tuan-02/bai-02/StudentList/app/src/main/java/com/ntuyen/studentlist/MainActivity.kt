package com.ntuyen.studentlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ntuyen.studentlist.ui.theme.StudentListTheme

// 1. Class Student: name bắt buộc, email và phone có thể null
class Student(
    val name: String,
    val email: String?,
    val phone: String?
)

// 2. Danh sách 5 sinh viên, có người thiếu email hoặc số điện thoại
val students = listOf(
    Student("Nguyễn Văn An", "an@sv.edu.vn", "0901 234 567"),
    Student("Trần Thị Bình", null, "0912 888 999"),
    Student("Lê Minh Chi", "chi@sv.edu.vn", null),
    Student("Phạm Quốc Dũng", null, null),
    Student("Võ Thanh Em", "em@sv.edu.vn", "0933 111 222")
)

const val MISSING = "Chưa cập nhật"

val NavyBlue = Color(0xFF2C4372)
val PageBackground = Color(0xFFF1F3F7)
val GrayText = Color(0xFF6B7280)
val RedText = Color(0xFFC0392B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentListTheme {
                StudentListScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen() {
    // 5. Dùng for để đếm số sinh viên thiếu email
    var missingEmail = 0
    for (student in students) {
        if (student.email == null) missingEmail++
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Danh sách sinh viên", color = Color.White, fontSize = 20.sp) },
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
            // 3. Dùng for để tạo thẻ cho từng sinh viên
            for (student in students) {
                StudentCard(student)
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Dòng tổng kết ở cuối danh sách
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE3EAF4), RoundedCornerShape(10.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row {
                        Text("Tổng: ", fontSize = 15.sp)
                        Text("${students.size} sinh viên", fontSize = 15.sp,
                            fontWeight = FontWeight.Bold, color = NavyBlue)
                    }
                    Row {
                        Text("Thiếu email: ", fontSize = 15.sp)
                        Text("$missingEmail", fontSize = 15.sp,
                            fontWeight = FontWeight.Bold, color = RedText)
                    }
                }
            }
        }
    }
}

@Composable
fun StudentCard(student: Student) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(10.dp))
            .padding(16.dp)
    ) {
        Column {
            Text(student.name, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            InfoLine("Email: ", student.email)
            Spacer(modifier = Modifier.height(4.dp))
            InfoLine("SĐT: ", student.phone)
        }
    }
}

// 4. Nếu value null thì hiện "Chưa cập nhật" bằng toán tử ?: (Elvis)
@Composable
fun InfoLine(label: String, value: String?) {
    Row {
        Text(label, fontSize = 14.sp, color = GrayText)
        Text(
            text = value ?: MISSING,
            fontSize = 14.sp,
            color = if (value == null) RedText else GrayText,
            fontStyle = if (value == null) FontStyle.Italic else FontStyle.Normal
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentListPreview() {
    StudentListTheme {
        StudentListScreen()
    }
}
