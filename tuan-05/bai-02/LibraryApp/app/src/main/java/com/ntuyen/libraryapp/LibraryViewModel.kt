package com.ntuyen.libraryapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class Book(val id: Int, val title: String)
data class Student(val id: Int, val name: String)

// ViewModel giữ toàn bộ dữ liệu của app, 3 màn hình dùng chung
class LibraryViewModel : ViewModel() {

    // Danh sách sách
    val books = mutableStateListOf(
        Book(1, "Sách 01"),
        Book(2, "Sách 02"),
        Book(3, "Sách 03"),
        Book(4, "Lập trình Kotlin"),
        Book(5, "Jetpack Compose cơ bản")
    )

    // Danh sách sinh viên
    val students = mutableStateListOf(
        Student(1, "Nguyen Van A"),
        Student(2, "Tran Thi B"),
        Student(3, "Le Van C")
    )

    // Ai đang mượn sách nào: key = id sách, value = id sinh viên
    val borrows = mutableStateMapOf(1 to 1, 2 to 1)

    // Sinh viên đang được chọn ở màn Quản lý
    var currentStudentId by mutableIntStateOf(1)
        private set

    val currentStudent: Student?
        get() = students.find { it.id == currentStudentId }

    fun selectStudent(id: Int) {
        currentStudentId = id
    }

    // Sách mà một sinh viên đang mượn
    fun booksOf(studentId: Int): List<Book> =
        books.filter { borrows[it.id] == studentId }

    // Sách còn trong thư viện (chưa ai mượn)
    fun availableBooks(): List<Book> =
        books.filter { it.id !in borrows }

    // Tên người đang mượn một cuốn sách, null nếu sách còn trong thư viện
    fun borrowerName(bookId: Int): String? {
        val studentId = borrows[bookId] ?: return null
        return students.find { it.id == studentId }?.name
    }

    fun borrow(bookIds: List<Int>) {
        for (id in bookIds) borrows[id] = currentStudentId
    }

    fun returnBook(bookId: Int) {
        borrows.remove(bookId)
    }

    fun addBook(title: String) {
        val newId = (books.maxOfOrNull { it.id } ?: 0) + 1
        books.add(Book(newId, title.trim()))
    }

    fun addStudent(name: String) {
        val newId = (students.maxOfOrNull { it.id } ?: 0) + 1
        students.add(Student(newId, name.trim()))
    }
}
