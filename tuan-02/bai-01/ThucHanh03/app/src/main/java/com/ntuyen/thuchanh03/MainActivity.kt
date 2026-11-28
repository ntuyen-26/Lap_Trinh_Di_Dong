package com.ntuyen.thuchanh03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ntuyen.thuchanh03.ui.theme.ThucHanh03Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThucHanh03Theme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    CalculatorScreen()
                }
            }
        }
    }
}

// Tính kết quả từ 2 chuỗi nhập và phép toán đang chọn
fun calculate(a: String, b: String, op: String?): String {
    if (op == null) return ""
    val x = a.toDoubleOrNull() ?: return "Số thứ nhất không hợp lệ"
    val y = b.toDoubleOrNull() ?: return "Số thứ hai không hợp lệ"
    val r = when (op) {
        "+" -> x + y
        "-" -> x - y
        "*" -> x * y
        "/" -> if (y == 0.0) return "Không thể chia cho 0" else x / y
        else -> return ""
    }
    // 8.0 -> "8", 2.5 -> "2.5"
    return if (r % 1.0 == 0.0) r.toLong().toString() else r.toString()
}

@Composable
fun CalculatorScreen() {
    // State
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var selectedOp by remember { mutableStateOf<String?>(null) }

    // Kết quả tự tính lại mỗi khi state thay đổi -> hiển thị ngay lập tức
    val result = calculate(number1, number2, selectedOp)

    val operators = listOf(
        "+" to Color(0xFFE04B4B),
        "-" to Color(0xFFE5A841),
        "*" to Color(0xFF5B3FE0),
        "/" to Color(0xFF1E1E1E)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(180.dp))

        Text(text = "Thực hành 03", fontSize = 18.sp, fontWeight = FontWeight.Medium)

        Spacer(modifier = Modifier.height(80.dp))

        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            placeholder = { Text("Nhập số thứ nhất") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            operators.forEach { (op, color) ->
                val isSelected = selectedOp == op
                Button(
                    onClick = { selectedOp = op },
                    modifier = Modifier.size(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = color),
                    border = if (isSelected) BorderStroke(3.dp, Color.Black) else null
                ) {
                    Text(text = op, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            placeholder = { Text("Nhập số thứ hai") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Kết quả: $result",
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    ThucHanh03Theme {
        CalculatorScreen()
    }
}
