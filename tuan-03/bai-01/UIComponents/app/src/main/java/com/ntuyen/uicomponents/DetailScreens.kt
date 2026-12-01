package com.ntuyen.uicomponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.mutableIntStateOf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

const val LOGO_URL = "https://giaothongvantaitphcm.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"

// Chọn màn hình chi tiết theo id được truyền qua navigation
@Composable
fun DetailScreen(id: String, onBack: () -> Unit) {
    // Tiêu đề màn chi tiết lấy theo tên component
    val item = componentList.find { it.id == id }
    val title = when (id) {
        "text" -> "Text Detail"
        "image" -> "Images"
        "column" -> "Column Layout"
        "row" -> "Row Layout"
        else -> if (item != null) item.name else "Detail"
    }

    DetailScaffold(title, onBack) {
        when (id) {
            "text" -> TextDetail()
            "image" -> ImageDetail()
            "textfield" -> TextFieldDetail()
            "password" -> PasswordDetail()
            "toggle" -> ToggleDetail()
            "slider" -> SliderDetail()
            "datepicker" -> DateTimeDetail()
            "button" -> ButtonDetail()
            "checkbox" -> CheckboxDetail()
            "radio" -> RadioDetail()
            "picker" -> PickerDetail()
            "navview" -> NavigationViewDetail()
            "tabbar" -> TabBarDetail()
            "menu" -> MenuDetail()
            "list" -> ListDetail()
            "card" -> CardDetail()
            "divider" -> DividerDetail()
            "column" -> ColumnDetail()
            "row" -> RowDetail()
        }
    }
}

// Khung chung của các màn chi tiết: nút back + tiêu đề xanh ở giữa
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScaffold(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title, color = PrimaryBlue, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Back", tint = PrimaryBlue)
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            content()
        }
    }
}

// ---------- Text ----------
@Composable
fun TextDetail() {
    val sentence = buildAnnotatedString {
        append("The ")
        withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) { append("quick") }
        append(" ")
        withStyle(SpanStyle(color = Color(0xFFB8741A), fontSize = 34.sp)) { append("Brown") }
        append("\nfox ")
        withStyle(SpanStyle(letterSpacing = 8.sp)) { append("jumps") }
        append(" ")
        withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) {
            append("over")
        }
        append("\n")
        withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("the") }
        append(" ")
        withStyle(SpanStyle(fontFamily = FontFamily.Cursive, fontStyle = FontStyle.Italic)) {
            append("lazy")
        }
        append(" dog.")
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = sentence,
            fontSize = 26.sp,
            lineHeight = 44.sp,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(modifier = Modifier.padding(start = 24.dp))
    }
}

// ---------- Image ----------
@Composable
fun ImageDetail() {
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Ảnh tải từ internet (dùng thư viện Coil)
        AsyncImage(
            model = LOGO_URL,
            contentDescription = "Ảnh từ internet",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = LOGO_URL,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.clickable { uriHandler.openUri(LOGO_URL) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Ảnh có sẵn trong app (res/drawable)
        Image(
            painter = painterResource(id = R.drawable.uth_campus),
            contentDescription = "Ảnh trong app",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("In app", fontSize = 13.sp, color = Color.Gray)
    }
}

// ---------- TextField ----------
@Composable
fun TextFieldDetail() {
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            placeholder = { Text("Thông tin nhập") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Dòng chữ đỏ tự cập nhật theo nội dung đang gõ
        Text(
            text = if (input.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else input,
            color = Color(0xFFD32F2F),
            fontSize = 14.sp
        )
    }
}

// ---------- PasswordField ----------
@Composable
fun PasswordDetail() {
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Nhập mật khẩu") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            // Ẩn ký tự bằng dấu chấm, trừ khi bấm "Hiện"
            visualTransformation = if (showPassword) VisualTransformation.None
                                   else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = { showPassword = !showPassword }) {
                    Text(if (showPassword) "Ẩn" else "Hiện")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Độ dài mật khẩu: ${password.length} ký tự", color = Color(0xFFD32F2F),
            fontSize = 14.sp)
    }
}

// ---------- Column ----------
@Composable
fun ColumnDetail() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        for (i in 1..5) {
            val color = if (i % 2 == 0) Color(0xFF4A86E8) else Color(0xFFA4C2F4)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(color, RoundedCornerShape(12.dp))
            )
        }
    }
}

// ---------- Row ----------
@Composable
fun RowDetail() {
    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        for (r in 1..4) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF1F3F6), RoundedCornerShape(8.dp))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (c in 1..3) {
                    val color = if (c == 2) Color(0xFF4A86E8) else Color(0xFFA4C2F4)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .background(color, RoundedCornerShape(12.dp))
                    )
                }
            }
        }
    }
}

// Khung căn giữa dùng chung cho các màn demo đơn giản
@Composable
fun CenterBox(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        content()
    }
}

val ResultRed = Color(0xFFD32F2F)

// ---------- Toggle ----------
@Composable
fun ToggleDetail() {
    var wifiOn by remember { mutableStateOf(true) }
    var darkMode by remember { mutableStateOf(false) }
    CenterBox {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Text("Wi-Fi", fontSize = 16.sp)
            Switch(checked = wifiOn, onCheckedChange = { wifiOn = it })
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Text("Chế độ tối", fontSize = 16.sp)
            Switch(checked = darkMode, onCheckedChange = { darkMode = it })
        }
        Spacer(Modifier.height(16.dp))
        Text("Wi-Fi: ${if (wifiOn) "Bật" else "Tắt"} · Chế độ tối: ${if (darkMode) "Bật" else "Tắt"}",
            color = ResultRed, fontSize = 14.sp)
    }
}

// ---------- Slider ----------
@Composable
fun SliderDetail() {
    var volume by remember { mutableFloatStateOf(50f) }
    CenterBox {
        Text("Âm lượng: ${volume.toInt()}", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Slider(
            value = volume,
            onValueChange = { volume = it },
            valueRange = 0f..100f,
            modifier = Modifier.fillMaxWidth()
        )
        LinearProgressIndicator(progress = { volume / 100f }, modifier = Modifier.fillMaxWidth())
    }
}

// ---------- DatePicker (ngày và giờ) ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateTimeDetail() {
    var showDate by remember { mutableStateOf(false) }
    var showTime by remember { mutableStateOf(false) }
    var dateText by remember { mutableStateOf("Chưa chọn ngày") }
    var timeText by remember { mutableStateOf("Chưa chọn giờ") }
    val dateState = rememberDatePickerState()
    val timeState = rememberTimePickerState(initialHour = 9, initialMinute = 0, is24Hour = true)

    CenterBox {
        Button(onClick = { showDate = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Chọn ngày")
        }
        Text(dateText, color = ResultRed, modifier = Modifier.padding(vertical = 8.dp))
        Button(onClick = { showTime = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Chọn giờ")
        }
        Text(timeText, color = ResultRed, modifier = Modifier.padding(vertical = 8.dp))
    }

    if (showDate) {
        DatePickerDialog(
            onDismissRequest = { showDate = false },
            confirmButton = {
                TextButton(onClick = {
                    val millis = dateState.selectedDateMillis
                    if (millis != null) {
                        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        format.timeZone = TimeZone.getTimeZone("UTC")
                        dateText = "Ngày: " + format.format(Date(millis))
                    }
                    showDate = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDate = false }) { Text("Huỷ") } }
        ) {
            DatePicker(state = dateState)
        }
    }

    if (showTime) {
        AlertDialog(
            onDismissRequest = { showTime = false },
            confirmButton = {
                TextButton(onClick = {
                    timeText = String.format(Locale.US, "Giờ: %02d:%02d",
                        timeState.hour, timeState.minute)
                    showTime = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showTime = false }) { Text("Huỷ") } },
            text = { TimePicker(state = timeState) }
        )
    }
}

// ---------- Button ----------
@Composable
fun ButtonDetail() {
    var count by remember { mutableIntStateOf(0) }
    CenterBox {
        Button(onClick = { count++ }, modifier = Modifier.fillMaxWidth()) { Text("Button") }
        OutlinedButton(onClick = { count++ }, modifier = Modifier.fillMaxWidth()) { Text("OutlinedButton") }
        TextButton(onClick = { count = 0 }) { Text("TextButton (đặt lại)") }
        Spacer(Modifier.height(12.dp))
        Text("Số lần bấm: $count", color = ResultRed)
    }
}

// ---------- Checkbox ----------
@Composable
fun CheckboxDetail() {
    val options = listOf("Kotlin", "Java", "Dart", "Swift")
    var selected by remember { mutableStateOf(setOf("Kotlin")) }
    CenterBox {
        for (option in options) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = option in selected,
                    onCheckedChange = { isChecked ->
                        selected = if (isChecked) selected + option else selected - option
                    }
                )
                Text(option)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Đã chọn: ${if (selected.isEmpty()) "không có" else selected.joinToString(", ")}",
            color = ResultRed)
    }
}

// ---------- RadioButton ----------
@Composable
fun RadioDetail() {
    val options = listOf("Nam", "Nữ", "Khác")
    var selected by remember { mutableStateOf(options[0]) }
    CenterBox {
        for (option in options) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = selected == option, onClick = { selected = option })
                Text(option)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Giới tính: $selected", color = ResultRed)
    }
}

// ---------- Picker (chọn từ danh sách thả xuống) ----------
@Composable
fun PickerDetail() {
    val cities = listOf("TP. Hồ Chí Minh", "Hà Nội", "Đà Nẵng", "Cần Thơ", "Huế")
    var expanded by remember { mutableStateOf(false) }
    var city by remember { mutableStateOf(cities[0]) }
    CenterBox {
        Box {
            OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(city, modifier = Modifier.weight(1f))
                Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                for (c in cities) {
                    DropdownMenuItem(
                        text = { Text(c) },
                        onClick = {
                            city = c
                            expanded = false
                        }
                    )
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Thành phố: $city", color = ResultRed)
    }
}

// ---------- NavigationView (thanh tiêu đề + nút back) ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationViewDetail() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text(
            "Thanh trên cùng của màn hình này chính là một NavigationView: có tiêu đề " +
                    "và nút back. Trong Compose, nó được làm bằng TopAppBar, còn việc " +
                    "chuyển màn hình do NavHost và NavController đảm nhận.",
            fontSize = 15.sp
        )
        Spacer(Modifier.height(20.dp))
        Text("Ví dụ một TopAppBar khác:", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        TopAppBar(
            title = { Text("Hồ sơ", color = Color.White) },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, null, tint = Color.White)
                }
            },
            colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                containerColor = PrimaryBlue
            ),
            windowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
            modifier = Modifier.clip(RoundedCornerShape(8.dp))
        )
    }
}

// ---------- TabBar ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabBarDetail() {
    val tabs = listOf("Trang chủ", "Khám phá", "Cá nhân")
    var selectedTab by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        PrimaryTabRow(selectedTabIndex = selectedTab) {
            for (i in tabs.indices) {
                Tab(
                    selected = selectedTab == i,
                    onClick = { selectedTab = i },
                    text = { Text(tabs[i]) }
                )
            }
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Nội dung tab: ${tabs[selectedTab]}", fontSize = 18.sp, color = ResultRed)
        }
    }
}

// ---------- Menu ----------
@Composable
fun MenuDetail() {
    var expanded by remember { mutableStateOf(false) }
    var action by remember { mutableStateOf("Chưa chọn thao tác") }
    val actions = listOf("Chia sẻ", "Sửa", "Xoá", "Cài đặt")
    CenterBox {
        Box {
            Button(onClick = { expanded = true }) {
                Icon(Icons.Filled.MoreVert, contentDescription = null)
                Spacer(Modifier.size(6.dp))
                Text("Mở menu")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                for (a in actions) {
                    DropdownMenuItem(text = { Text(a) }, onClick = {
                        action = "Đã chọn: $a"
                        expanded = false
                    })
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(action, color = ResultRed)
    }
}

// ---------- List ----------
@Composable
fun ListDetail() {
    val studentNames = (1..30).map { "Sinh viên số $it" }
    // LazyColumn chỉ vẽ những dòng đang hiện trên màn hình nên chạy mượt với danh sách dài
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        items(studentNames) { name ->
            Text(name, fontSize = 16.sp, modifier = Modifier.padding(vertical = 14.dp))
            HorizontalDivider()
        }
    }
}

// ---------- Card ----------
@Composable
fun CardDetail() {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Card", fontWeight = FontWeight.SemiBold)
                Text("Khối nội dung có nền và bo góc")
            }
        }
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("ElevatedCard", fontWeight = FontWeight.SemiBold)
                Text("Có bóng đổ, trông nổi lên khỏi nền")
            }
        }
        OutlinedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("OutlinedCard", fontWeight = FontWeight.SemiBold)
                Text("Chỉ có viền, không có nền màu")
            }
        }
    }
}

// ---------- Divider ----------
@Composable
fun DividerDetail() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Phần 1: Thông tin cá nhân", fontWeight = FontWeight.SemiBold)
        Text("Họ tên, ngày sinh, MSSV...", color = Color.Gray)
        HorizontalDivider(Modifier.padding(vertical = 16.dp))
        Text("Phần 2: Kết quả học tập", fontWeight = FontWeight.SemiBold)
        Text("Điểm trung bình, xếp loại...", color = Color.Gray)
        HorizontalDivider(Modifier.padding(vertical = 16.dp), thickness = 3.dp, color = PrimaryBlue)
        Text("Phần 3: Hoạt động", fontWeight = FontWeight.SemiBold)
        Text("Câu lạc bộ, tình nguyện...", color = Color.Gray)
    }
}
