package com.ntuyen.uthnavigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

const val QUOTE = "The only way to do great work is to love what you do."
const val ITEM_COUNT = 1_000_000

// Định dạng số thứ tự: 1 -> "01", 1000000 -> "1.000.000"
fun formatIndex(index: Int): String {
    if (index < 10) return "0$index"
    val symbols = DecimalFormatSymbols().apply { groupingSeparator = '.' }
    return DecimalFormat("#,###", symbols).format(index)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(onItemClick: (Int) -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("LazyColumn", color = PrimaryBlue, fontWeight = FontWeight.SemiBold) },
                navigationIcon = { BlueBackButton(onBack) }
            )
        }
    ) { innerPadding ->
        // LazyColumn chỉ tạo những dòng đang hiện trên màn hình,
        // nên dù có 1.000.000 dòng app vẫn chạy mượt
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(count = ITEM_COUNT) { i ->
                val index = i + 1
                QuoteItem(index = index, onClick = { onItemClick(index) })
            }
        }
    }
}

@Composable
fun QuoteItem(index: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(ItemBlue)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${formatIndex(index)} | $QUOTE",
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.size(8.dp))
        Box(
            modifier = Modifier
                .size(28.dp)
                .background(Color.Black, RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Xem chi tiết", tint = Color.White)
        }
    }
}

// Nút back hình vuông bo góc màu xanh (dùng chung cho List và Detail)
@Composable
fun BlueBackButton(onBack: () -> Unit) {
    IconButton(onClick = onBack) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .background(PrimaryBlue, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back", tint = Color.White)
        }
    }
}
