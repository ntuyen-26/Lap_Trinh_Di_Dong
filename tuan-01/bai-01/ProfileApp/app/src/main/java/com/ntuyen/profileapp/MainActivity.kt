package com.ntuyen.profileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ntuyen.profileapp.ui.theme.ProfileAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileAppTheme {
                ProfileScreen()
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9FC))
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        // Hàng trên cùng: nút back bên trái, nút edit bên phải
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            SquareIconButton(Icons.AutoMirrored.Filled.ArrowBack, "Quay lại", Color.Black)
            SquareIconButton(Icons.Outlined.Edit, "Chỉnh sửa", Color(0xFF2BB673))
        }

        // Khoảng trống co giãn để đẩy phần thông tin xuống giữa màn hình
        Spacer(modifier = Modifier.weight(1f))

        // Avatar tròn
        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = "Ảnh đại diện",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(180.dp)
                .clip(CircleShape)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Tên
        Text(
            text = "Nguyễn Thị Ngọc Tuyến",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        // MSSV
        Text(
            text = "MSSV 089306015808",
            fontSize = 20.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.weight(1.2f))
    }
}

// Nút vuông bo góc có viền mỏng
@Composable
fun SquareIconButton(icon: ImageVector, description: String, tint: Color) {
    IconButton(
        onClick = { },
        modifier = Modifier
            .size(52.dp)
            .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(12.dp))
    ) {
        Icon(icon, contentDescription = description, tint = tint, modifier = Modifier.size(26.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfileAppTheme {
        ProfileScreen()
    }
}