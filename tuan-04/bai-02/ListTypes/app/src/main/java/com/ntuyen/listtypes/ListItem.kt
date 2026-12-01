package com.ntuyen.listtypes

import kotlin.random.Random

const val ITEM_COUNT = 1_000_000

// Số dòng dùng cho màn Column. Để 1.000.000 thì app sẽ treo (đó là mục đích so sánh).
// Muốn thấy màn Column chạy được, đổi thành 1_000 rồi chạy lại.
const val COLUMN_ITEM_COUNT = 1_000_000

data class ListItem(
    val id: Int,
    val content: String
)

val sampleQuotes = listOf(
    "The only way to do great work is to love what you do.",
    "Stay hungry, stay foolish.",
    "Simplicity is the ultimate sophistication.",
    "Talk is cheap. Show me the code.",
    "First, solve the problem. Then, write the code."
)

// Tạo phần tử thứ id một cách ngẫu nhiên, chỉ khi cần đến nó.
// Không tạo sẵn cả list 1.000.000 phần tử, vì việc đó làm app đứng vài giây (lỗi "isn't responding").
// Random(id) dùng id làm hạt giống, nên cùng một id luôn ra cùng một câu.
fun getItem(id: Int): ListItem {
    val random = Random(id)
    return ListItem(id = id, content = sampleQuotes[random.nextInt(sampleQuotes.size)])
}
