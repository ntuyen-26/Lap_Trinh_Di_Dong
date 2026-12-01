package com.ntuyen.smarttasks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PrimaryBlue = Color(0xFF4A90E2)
val FieldBackground = Color(0xFFF7F8FA)
val SubText = Color(0xFF6B7280)

// Logo UTH dạng chữ. Có ảnh logo thật thì có thể thay bằng Image(painterResource(...)).
@Composable
fun UthLogo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("UTH", fontSize = 40.sp, fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif, color = Color(0xFF2E8B8B))
        Text("UNIVERSITY\nOF TRANSPORT\nHOCHIMINH CITY", fontSize = 8.sp,
            lineHeight = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFFC0392B),
            textAlign = TextAlign.Center)
        Spacer(Modifier.height(10.dp))
        Text("SmartTasks", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = PrimaryBlue)
    }
}

// Tiêu đề + mô tả của mỗi màn
@Composable
fun ScreenHeader(title: String, subtitle: String) {
    Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Text(subtitle, fontSize = 14.sp, color = SubText, textAlign = TextAlign.Center)
}

// Nút back vuông bo góc màu xanh
@Composable
fun BlueBackButton(onBack: () -> Unit) {
    IconButton(onClick = onBack) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(PrimaryBlue, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Back", tint = Color.White)
        }
    }
}

// Ô nhập có icon ở đầu
@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    readOnly: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = SubText) },
        singleLine = true,
        readOnly = readOnly,
        visualTransformation = visualTransformation,
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = FieldBackground,
            focusedContainerColor = FieldBackground,
            unfocusedBorderColor = Color(0xFFDADDE2)
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// Nút xanh bo tròn
@Composable
fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
    ) { Text(text, fontSize = 16.sp) }
}

@Composable
fun ErrorText(message: String) {
    if (message.isNotEmpty()) {
        Spacer(Modifier.height(8.dp))
        Text(message, color = Color(0xFFD32F2F), fontSize = 13.sp)
    }
}
