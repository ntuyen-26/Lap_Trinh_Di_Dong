package com.ntuyen.uthtodov2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Biểu tượng app: ô bo góc, bên trong 2 dòng checklist. size quyết định độ lớn.
@Composable
fun AppIcon(size: Dp, background: Color, foreground: Color) {
    val unit = size / 10
    Box(
        modifier = Modifier
            .size(size)
            .background(background, RoundedCornerShape(size / 5)),
        contentAlignment = Alignment.Center
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(unit)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(unit * 1.8f).background(foreground, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Check, null, tint = background, modifier = Modifier.size(unit * 1.4f))
                }
                Spacer(Modifier.width(unit * 0.6f))
                Box(Modifier.width(unit * 3.4f).height(unit * 0.8f).background(foreground, CircleShape))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(unit * 1.8f).border(unit * 0.3f, foreground.copy(alpha = 0.6f), CircleShape))
                Spacer(Modifier.width(unit * 0.6f))
                Box(Modifier.width(unit * 2.4f).height(unit * 0.8f).background(foreground.copy(alpha = 0.6f), CircleShape))
            }
        }
    }
}

// Logo nhỏ ở góc trên: icon + "UTH Todo"
@Composable
fun SmallBrand() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        AppIcon(size = 28.dp, background = BrandBlue, foreground = Color.White)
        Spacer(Modifier.width(8.dp))
        Text("UTH ", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text("Todo", color = BrandBlue, fontSize = 16.sp)
    }
}
