package com.ntuyen.uthtodov2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

// 3 bước Onboarding, vuốt ngang hoặc bấm "Tiếp tục"
@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == onboardingPages.size - 1

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        // Thanh trên: logo + Bỏ qua
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SmallBrand()
            TextButton(onClick = onDone) { Text("Bỏ qua", color = GrayText) }
        }

        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { index ->
            OnboardingPageContent(onboardingPages[index])
        }

        // Chấm chỉ trang: trang hiện tại là vạch dài màu xanh
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (i in onboardingPages.indices) {
                val active = i == pagerState.currentPage
                Box(
                    Modifier
                        .height(6.dp)
                        .width(if (active) 22.dp else 6.dp)
                        .background(if (active) BrandBlue else Color(0xFFD1D5DB), CircleShape)
                )
            }
        }
        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (isLastPage) onDone()
                else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(if (isLastPage) "Bắt đầu ngay" else "Tiếp tục", fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun OnboardingPageContent(page: OnboardingPage) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        // Khung minh hoạ
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(width = 200.dp, height = 240.dp)
                .background(SoftBlue, RoundedCornerShape(20.dp))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            // when trên sealed class: mỗi kiểu minh hoạ vẽ một kiểu
            when (val art = page.illustration) {
                is Illustration.Checklist -> ChecklistArt()
                is Illustration.Categories -> CategoriesArt()
                is Illustration.Reminder -> ReminderArt(art.message)
            }
        }
        Spacer(Modifier.height(48.dp))
        Text(page.title, fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp)
        Spacer(Modifier.height(10.dp))
        Text(page.description, fontSize = 15.sp, color = GrayText)
    }
}

// Thẻ trắng có bóng dùng trong các hình minh hoạ
@Composable
fun ArtCard(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) { content() }
}

@Composable
fun GrayLine(width: Int) {
    Box(Modifier.width(width.dp).height(6.dp).background(Color(0xFFE5E7EB), CircleShape))
}

@Composable
fun ChecklistArt() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (i in 0 until 3) {
            ArtCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (i == 0) {
                        Box(Modifier.size(20.dp).background(BrandBlue, CircleShape),
                            contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.Check, null, tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    } else {
                        Box(Modifier.size(20.dp).border(2.dp, Color(0xFFC4C9D4), CircleShape))
                    }
                    Spacer(Modifier.width(10.dp))
                    GrayLine(if (i == 1) 80 else 110)
                }
            }
        }
    }
}

@Composable
fun CategoriesArt() {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        CategoryCard("Học tập", Color(0xFF3B5BDB), Color(0xFFE5EBFF), 120)
        CategoryCard("Cuộc sống", Color(0xFFC2620A), Color(0xFFFFEEDC), 100)
    }
}

@Composable
fun CategoryCard(label: String, color: Color, background: Color, lineWidth: Int) {
    ArtCard {
        Column {
            Text(label, fontSize = 11.sp, color = color, fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .background(background, RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp))
            Spacer(Modifier.height(10.dp))
            GrayLine(lineWidth)
        }
    }
}

@Composable
fun ReminderArt(message: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(64.dp).background(Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Notifications, null, tint = BrandBlue, modifier = Modifier.size(30.dp))
        }
        Spacer(Modifier.height(16.dp))
        ArtCard { Text(message, fontSize = 12.sp, fontWeight = FontWeight.Medium) }
    }
}
