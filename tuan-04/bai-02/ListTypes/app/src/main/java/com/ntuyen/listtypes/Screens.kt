package com.ntuyen.listtypes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PrimaryBlue = Color(0xFF2196F3)
val ItemBackground = Color(0xFFE3F2FD)

// Thanh tiêu đề xanh, chữ trắng. Có onBack thì hiện nút quay lại.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlueTopBar(title: String, onBack: (() -> Unit)? = null) {
    TopAppBar(
        title = { Text(title, color = Color.White, fontWeight = FontWeight.SemiBold) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue)
    )
}

// ---------- Màn chọn kiểu danh sách ----------
@Composable
fun ChooseScreen(onColumnClick: () -> Unit, onLazyClick: () -> Unit) {
    Scaffold(topBar = { BlueTopBar("Choose List Type") }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onColumnClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) { Text("Column (1,000,000 items)") }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onLazyClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
            ) { Text("LazyColumn (1,000,000 items)") }
        }
    }
}

// ---------- Column: tạo TẤT CẢ các dòng cùng lúc -> rất chậm / treo ----------
@Composable
fun ColumnListScreen(onItemClick: (Int) -> Unit, onBack: () -> Unit) {
    Scaffold(topBar = { BlueTopBar("Column", onBack) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (id in 1..COLUMN_ITEM_COUNT) {
                ItemCard(getItem(id), onItemClick)
            }
        }
    }
}

// ---------- LazyColumn: chỉ tạo các dòng đang hiện trên màn hình -> mượt ----------
@Composable
fun LazyListScreen(onItemClick: (Int) -> Unit, onBack: () -> Unit) {
    Scaffold(topBar = { BlueTopBar("LazyColumn", onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Chỉ báo số lượng dòng; dòng nào hiện lên màn hình mới được tạo
            items(count = ITEM_COUNT) { index ->
                ItemCard(getItem(index + 1), onItemClick)
            }
        }
    }
}

// Một dòng: số thứ tự, nội dung, mũi tên
@Composable
fun ItemCard(item: ListItem, onItemClick: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(ItemBackground)
            .clickable { onItemClick(item.id) }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("${item.id}", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Text(item.content, fontSize = 13.sp, color = Color.Gray)
        }
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Xem chi tiết")
    }
}

// ---------- Màn chi tiết ----------
@Composable
fun DetailScreen(item: ListItem, onBack: () -> Unit) {
    Scaffold(topBar = { BlueTopBar("Item ${item.id}", onBack) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("#${item.id}", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
            Spacer(modifier = Modifier.height(16.dp))
            Text("\"${item.content}\"", fontSize = 20.sp)
        }
    }
}
