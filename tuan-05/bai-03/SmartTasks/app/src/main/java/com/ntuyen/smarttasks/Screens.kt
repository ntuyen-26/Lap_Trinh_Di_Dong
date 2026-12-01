package com.ntuyen.smarttasks

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Khung chung: nút back (nếu có), logo, nội dung căn giữa
@Composable
fun ScreenFrame(onBack: (() -> Unit)?, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(Modifier.fillMaxWidth().height(56.dp)) {
            if (onBack != null) BlueBackButton(onBack)
        }
        Spacer(Modifier.height(16.dp))
        UthLogo()
        Spacer(Modifier.height(28.dp))
        content()
    }
}

// ---------- Màn 1: Forget Password ----------
@Composable
fun ForgotPasswordScreen(
    resultEmail: String,
    resultOtp: String,
    resultPassword: String,
    onNext: (String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    ScreenFrame(onBack = null) {
        ScreenHeader("Forget Password?", "Enter your Email, we will send you a verification code.")
        Spacer(Modifier.height(24.dp))
        InputField(email, { email = it; error = "" }, "Your Email", Icons.Filled.Email)
        ErrorText(error)
        Spacer(Modifier.height(24.dp))
        PrimaryButton("Next") {
            if (!email.contains("@")) error = "Email không hợp lệ"
            else onNext(email.trim())
        }

        // Dữ liệu nhận về từ màn 4 sau khi bấm Submit
        if (resultEmail.isNotEmpty()) {
            Spacer(Modifier.height(28.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFDCE9F8), RoundedCornerShape(20.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Dữ liệu từ màn hình 4", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Email: $resultEmail", color = Color(0xFFD32F2F), fontSize = 16.sp)
                Text("OTP: $resultOtp", color = Color(0xFFD32F2F), fontSize = 16.sp)
                Text("Password: $resultPassword", color = Color(0xFFD32F2F), fontSize = 16.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

// ---------- Màn 2: Verify Code ----------
const val OTP_LENGTH = 5

@Composable
fun VerifyCodeScreen(email: String, onBack: () -> Unit, onNext: (String) -> Unit) {
    var otp by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    ScreenFrame(onBack = onBack) {
        ScreenHeader("Verify Code",
            "Enter the code\nwe just sent you on your registered Email\n($email)")
        Spacer(Modifier.height(24.dp))

        // Một ô nhập ẩn, hiển thị thành 5 ô vuông
        BasicTextField(
            value = otp,
            onValueChange = { input ->
                if (input.length <= OTP_LENGTH && input.all { it.isDigit() }) {
                    otp = input
                    error = ""
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            decorationBox = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (i in 0 until OTP_LENGTH) {
                        val char = if (i < otp.length) otp[i].toString() else ""
                        val isCurrent = i == otp.length
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(FieldBackground, RoundedCornerShape(10.dp))
                                .border(
                                    width = if (isCurrent) 2.dp else 1.dp,
                                    color = if (isCurrent) PrimaryBlue else Color(0xFFE3E5E8),
                                    shape = RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(char, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        )
        ErrorText(error)
        Spacer(Modifier.height(24.dp))
        PrimaryButton("Next") {
            if (otp.length < OTP_LENGTH) error = "Vui lòng nhập đủ $OTP_LENGTH số"
            else onNext(otp)
        }
    }
}

// ---------- Màn 3: Create new password ----------
@Composable
fun ResetPasswordScreen(onBack: () -> Unit, onNext: (String) -> Unit) {
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    ScreenFrame(onBack = onBack) {
        ScreenHeader("Create new password",
            "Your new password must be different form previously used password")
        Spacer(Modifier.height(24.dp))
        InputField(password, { password = it; error = "" }, "Password", Icons.Filled.Lock,
            visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(14.dp))
        InputField(confirm, { confirm = it; error = "" }, "Confirm Password", Icons.Filled.Lock,
            visualTransformation = PasswordVisualTransformation())
        ErrorText(error)
        Spacer(Modifier.height(24.dp))
        PrimaryButton("Next") {
            error = when {
                password.length < 6 -> "Mật khẩu phải có ít nhất 6 ký tự"
                password != confirm -> "Mật khẩu xác nhận không khớp"
                else -> ""
            }
            if (error.isEmpty()) onNext(password)
        }
    }
}

// ---------- Màn 4: Confirm ----------
@Composable
fun ConfirmScreen(
    email: String,
    otp: String,
    password: String,
    onBack: () -> Unit,
    onSubmit: () -> Unit
) {
    ScreenFrame(onBack = onBack) {
        ScreenHeader("Confirm", "We are here to help you!")
        Spacer(Modifier.height(24.dp))
        // Hiển thị lại dữ liệu nhận từ các màn trước (chỉ xem, không sửa)
        InputField(email, {}, "", Icons.Filled.Person, readOnly = true)
        Spacer(Modifier.height(14.dp))
        InputField(otp, {}, "", Icons.Filled.Email, readOnly = true)
        Spacer(Modifier.height(14.dp))
        InputField(password, {}, "", Icons.Filled.Lock, readOnly = true,
            visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(24.dp))
        PrimaryButton("Submit", onSubmit)
    }
}
