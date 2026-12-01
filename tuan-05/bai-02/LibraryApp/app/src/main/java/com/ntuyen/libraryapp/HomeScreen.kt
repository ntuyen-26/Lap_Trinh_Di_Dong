package com.ntuyen.libraryapp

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Màn Quản lý: chọn sinh viên, xem và mượn / trả sách
@Composable
fun HomeScreen(vm: LibraryViewModel) {
    var showStudentDialog by remember { mutableStateOf(false) }
    var showBorrowDialog by remember { mutableStateOf(false) }

    val student = vm.currentStudent
    val borrowed = if (student != null) vm.booksOf(student.id) else emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(24.dp))
        Text(
            "Hệ thống\nQuản lý Thư viện",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(32.dp))

        // Sinh viên
        Text("Sinh viên", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = student?.name ?: "Chưa có sinh viên",
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(10.dp))
            Button(
                onClick = { showStudentDialog = true },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                modifier = Modifier.height(56.dp)
            ) { Text("Thay đổi", fontWeight = FontWeight.Bold) }
        }

        Spacer(Modifier.height(24.dp))

        // Danh sách sách sinh viên đang mượn
        Text("Danh sách sách", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFFDDDDDD), RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            if (borrowed.isEmpty()) {
                Text(
                    "Bạn chưa mượn quyển sách nào\nNhấn 'Thêm' để bắt đầu hành trình đọc sách!",
                    textAlign = TextAlign.Center,
                    color = Color.DarkGray,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(borrowed, key = { it.id }) { book ->
                        BorrowedBookItem(book, onReturn = { vm.returnBook(book.id) })
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { showBorrowDialog = true },
            enabled = student != null,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(200.dp)
                .height(50.dp)
        ) { Text("Thêm", fontSize = 17.sp, fontWeight = FontWeight.Bold) }
        Spacer(Modifier.height(16.dp))
    }

    if (showStudentDialog) {
        ChooseStudentDialog(vm, onDismiss = { showStudentDialog = false })
    }
    if (showBorrowDialog) {
        BorrowBooksDialog(vm, onDismiss = { showBorrowDialog = false })
    }
}

// Một cuốn sách đang mượn. Bỏ tick = trả sách.
@Composable
fun BorrowedBookItem(book: Book, onReturn: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(14.dp))
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = true,
            onCheckedChange = { checked -> if (!checked) onReturn() },
            colors = CheckboxDefaults.colors(checkedColor = CheckRed)
        )
        Text(book.title, fontSize = 16.sp)
    }
}

// Hộp thoại chọn sinh viên
@Composable
fun ChooseStudentDialog(vm: LibraryViewModel, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Chọn sinh viên") },
        text = {
            Column {
                for (s in vm.students) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = s.id == vm.currentStudentId,
                            onClick = {
                                vm.selectStudent(s.id)
                                onDismiss()
                            }
                        )
                        Text("${s.name} (${vm.booksOf(s.id).size} sách)")
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Đóng") } }
    )
}

// Hộp thoại chọn sách để mượn (chỉ hiện sách còn trong thư viện)
@Composable
fun BorrowBooksDialog(vm: LibraryViewModel, onDismiss: () -> Unit) {
    val available = vm.availableBooks()
    var selected by remember { mutableStateOf(setOf<Int>()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Mượn sách") },
        text = {
            if (available.isEmpty()) {
                Text("Thư viện đã hết sách để mượn.")
            } else {
                LazyColumn {
                    items(available, key = { it.id }) { book ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = book.id in selected,
                                onCheckedChange = { checked ->
                                    selected = if (checked) selected + book.id else selected - book.id
                                },
                                colors = CheckboxDefaults.colors(checkedColor = CheckRed)
                            )
                            Text(book.title)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    vm.borrow(selected.toList())
                    onDismiss()
                },
                enabled = selected.isNotEmpty()
            ) { Text("Mượn") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Huỷ") } }
    )
}
