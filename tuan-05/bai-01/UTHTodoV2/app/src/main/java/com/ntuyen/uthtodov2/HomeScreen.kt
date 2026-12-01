package com.ntuyen.uthtodov2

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
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Màn chính sau Onboarding: danh sách công việc, lọc theo nhóm
@Composable
fun HomeScreen() {
    val tasks = remember { sampleTasks() }
    var filter by remember { mutableStateOf("Tất cả") }
    val filters = listOf("Tất cả", "Học tập", "Cuộc sống")

    // Lọc theo kiểu lớp con (is StudyTask / is LifeTask)
    val shown = when (filter) {
        "Học tập" -> tasks.filter { it is StudyTask }
        "Cuộc sống" -> tasks.filter { it is LifeTask }
        else -> tasks
    }
    val doneCount = tasks.count { it.isDone }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FC))
            .systemBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        SmallBrand()
        Spacer(Modifier.height(20.dp))
        Text("Hôm nay", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("Đã xong $doneCount / ${tasks.size} việc", color = GrayText)
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (f in filters) {
                val selected = f == filter
                Text(
                    f,
                    color = if (selected) Color.White else BrandBlue,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .background(if (selected) BrandBlue else SoftBlue, RoundedCornerShape(20.dp))
                        .clickable { filter = f }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(shown, key = { it.id }) { task -> TaskItem(task) }
        }
    }
}

// Một dòng công việc. Nhận kiểu Task (lớp cha) nên dùng được cho mọi lớp con.
@Composable
fun TaskItem(task: Task) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { task.isDone = it },
            colors = CheckboxDefaults.colors(checkedColor = BrandBlue)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                task.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                textDecoration = if (task.isDone) TextDecoration.LineThrough else null,
                color = if (task.isDone) GrayText else Color.Black
            )
            // summary() gọi đúng phiên bản của lớp con (đa hình)
            Text(task.summary(), fontSize = 13.sp, color = GrayText)
        }
        Text(
            task.category,
            fontSize = 11.sp,
            color = task.tagColor,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .background(task.tagBackground, RoundedCornerShape(6.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        )
        Spacer(Modifier.padding(end = 6.dp))
    }
}
