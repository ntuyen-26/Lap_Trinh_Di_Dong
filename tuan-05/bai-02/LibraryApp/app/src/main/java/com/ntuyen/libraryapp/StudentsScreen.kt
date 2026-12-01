package com.ntuyen.libraryapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Màn Sinh viên: danh sách sinh viên, sách đang mượn, thêm sinh viên mới
@Composable
fun StudentsScreen(vm: LibraryViewModel) {
    var newName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("Danh sách sinh viên", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Bấm vào một sinh viên để chọn ở màn Quản lý", color = Color.Gray, fontSize = 14.sp)
        Spacer(Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                placeholder = { Text("Tên sinh viên mới") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(10.dp))
            Button(
                onClick = {
                    vm.addStudent(newName)
                    newName = ""
                },
                enabled = newName.isNotBlank(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                modifier = Modifier.height(56.dp)
            ) { Text("Thêm") }
        }

        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.students, key = { it.id }) { student ->
                val books = vm.booksOf(student.id)
                val isCurrent = student.id == vm.currentStudentId
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isCurrent) Color(0xFFDCE6FA) else Color(0xFFF1F4FA),
                            RoundedCornerShape(12.dp)
                        )
                        .clickable { vm.selectStudent(student.id) }
                        .padding(14.dp)
                ) {
                    Text(
                        student.name + if (isCurrent) "  (đang chọn)" else "",
                        fontSize = 16.sp, fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = if (books.isEmpty()) "Chưa mượn sách"
                               else "Đang mượn: " + books.joinToString(", ") { it.title },
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}
