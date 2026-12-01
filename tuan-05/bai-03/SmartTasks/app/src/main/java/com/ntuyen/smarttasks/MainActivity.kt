package com.ntuyen.smarttasks

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ntuyen.smarttasks.ui.theme.SmartTasksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartTasksTheme {
                AppNavigation()
            }
        }
    }
}

/*
 * LUỒNG DỮ LIỆU GIỮA CÁC MÀN HÌNH
 *
 *  1. forgot   --(email)-------------------->  2. verify/{email}
 *  2. verify   --(email, otp)--------------->  3. reset/{email}/{otp}
 *  3. reset    --(email, otp, password)----->  4. confirm/{email}/{otp}/{password}
 *  4. confirm  --(Submit: trả email, otp, password ngược về)--> 1. forgot
 *
 *  - Đi tới (1 -> 2 -> 3 -> 4): dữ liệu gắn vào route (giống tham số trên URL).
 *  - Quay về (4 -> 1): ghi dữ liệu vào savedStateHandle của màn 1 rồi popBackStack.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "forgot") {

        // Màn 1: nhập email
        composable("forgot") { entry ->
            // Đọc kết quả mà màn 4 gửi về (rỗng nếu chưa có)
            val handle = entry.savedStateHandle
            val email by handle.getStateFlow("result_email", "").collectAsState()
            val otp by handle.getStateFlow("result_otp", "").collectAsState()
            val password by handle.getStateFlow("result_password", "").collectAsState()

            ForgotPasswordScreen(
                resultEmail = email,
                resultOtp = otp,
                resultPassword = password,
                onNext = { inputEmail ->
                    navController.navigate("verify/${Uri.encode(inputEmail)}")
                }
            )
        }

        // Màn 2: nhận email, nhập mã OTP
        composable("verify/{email}") { entry ->
            val email = entry.arguments?.getString("email") ?: ""
            VerifyCodeScreen(
                email = email,
                onBack = { navController.popBackStack() },
                onNext = { otp ->
                    navController.navigate("reset/${Uri.encode(email)}/$otp")
                }
            )
        }

        // Màn 3: nhận email + otp, nhập mật khẩu mới
        composable("reset/{email}/{otp}") { entry ->
            val email = entry.arguments?.getString("email") ?: ""
            val otp = entry.arguments?.getString("otp") ?: ""
            ResetPasswordScreen(
                onBack = { navController.popBackStack() },
                onNext = { password ->
                    navController.navigate(
                        "confirm/${Uri.encode(email)}/$otp/${Uri.encode(password)}"
                    )
                }
            )
        }

        // Màn 4: nhận đủ email + otp + password, bấm Submit để gửi ngược về màn 1
        composable("confirm/{email}/{otp}/{password}") { entry ->
            val email = entry.arguments?.getString("email") ?: ""
            val otp = entry.arguments?.getString("otp") ?: ""
            val password = entry.arguments?.getString("password") ?: ""
            ConfirmScreen(
                email = email,
                otp = otp,
                password = password,
                onBack = { navController.popBackStack() },
                onSubmit = {
                    // Ghi dữ liệu vào màn 1, rồi quay thẳng về màn 1
                    val forgotEntry = navController.getBackStackEntry("forgot")
                    forgotEntry.savedStateHandle["result_email"] = email
                    forgotEntry.savedStateHandle["result_otp"] = otp
                    forgotEntry.savedStateHandle["result_password"] = password
                    navController.popBackStack("forgot", inclusive = false)
                }
            )
        }
    }
}
