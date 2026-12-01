package com.ntuyen.libraryapp

import androidx.compose.foundation.background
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

// Màn DS Sách: xem tất cả sách, trạng thái mượn, thêm sách mới
@Composable
fun BooksScreen(vm: LibraryViewModel) {
    var newTitle by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("Danh sách sách", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Tổng: ${vm.books.size} cuốn · Còn trong thư viện: ${vm.availableBooks().size}",
            color = Color.Gray, fontSize = 14.sp)
        Spacer(Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = newTitle,
                onValueChange = { newTitle = it },
                placeholder = { Text("Tên sách mới") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(10.dp))
            Button(
                onClick = {
                    vm.addBook(newTitle)
                    newTitle = ""
                },
                enabled = newTitle.isNotBlank(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                modifier = Modifier.height(56.dp)
            ) { Text("Thêm") }
        }

        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.books, key = { it.id }) { book ->
                val borrower = vm.borrowerName(book.id)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF1F4FA), RoundedCornerShape(12.dp))
                        .padding(14.dp)
                ) {
                    Text(book.title, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = if (borrower == null) "Còn trong thư viện" else "Đang được mượn bởi: $borrower",
                        fontSize = 13.sp,
                        color = if (borrower == null) Color(0xFF2E7D32) else CheckRed
                    )
                }
            }
        }
    }
}
