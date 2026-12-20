package com.example.tugaskuliah

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class Priority(val label: String) { Rendah("Rendah"), Sedang("Sedang"), Tinggi("Tinggi") }
enum class Status(val label: String) { Belum("Belum"), Dikerjakan("Dikerjakan"), Selesai("Selesai") }

data class User(val name: String, val email: String, val password: String)

data class Task(
    val id: Int,
    val title: String,
    val note: String,
    val due: String,
    val priority: Priority,
    val done: Boolean = false
)

data class GroupTask(
    val id: Int,
    val title: String,
    val assignee: String,
    val due: String,
    val priority: Priority,
    val status: Status = Status.Belum
)

data class Group(
    val id: Int,
    val name: String,
    val course: String,
    val due: String,
    val members: List<String>,          // anggota pertama = ketua
    val tasks: List<GroupTask> = emptyList()
) {
    val progress: Float
        get() = if (tasks.isEmpty()) 0f else tasks.count { it.status == Status.Selesai }.toFloat() / tasks.size
}

class AppViewModel : ViewModel() {

    private val users = mutableListOf(User("Selvi", "selvi@email.com", "123456")) // akun demo
    var currentUser by mutableStateOf<User?>(null)
        private set

    val tasks = mutableStateListOf<Task>()
    val groups = mutableStateListOf<Group>()
    private var nextId = 100

    init {
        tasks.addAll(
            listOf(
                Task(1, "Laporan Praktikum", "Lengkapi bab metode dan lampirkan grafik hasil pengukuran sebelum dikumpulkan.", "16 Nov 2026, 23.59", Priority.Tinggi),
                Task(2, "Baca Jurnal Bab 3", "", "16 Nov 2026, 20.00", Priority.Sedang),
                Task(3, "Kirim Revisi Proposal", "", "16 Nov 2026, 10.00", Priority.Rendah, true),
                Task(4, "Rangkum Materi Statistika", "", "16 Nov 2026, 09.00", Priority.Sedang, true),
                Task(5, "Kuis Basis Data", "", "16 Nov 2026, 08.00", Priority.Rendah, true)
            )
        )
        groups.addAll(
            listOf(
                Group(
                    1, "Kelompok 3 - Basis Data", "Basis Data", "5 Des 2026",
                    listOf("Selvi", "Dewi", "Rani"),
                    listOf(
                        GroupTask(1, "Normalisasi tabel", "Dewi", "1 Des 2026", Priority.Sedang, Status.Selesai),
                        GroupTask(2, "Gambar ERD", "Selvi", "2 Des 2026", Priority.Sedang, Status.Selesai),
                        GroupTask(3, "Tulis query SQL", "Rani", "3 Des 2026", Priority.Tinggi, Status.Selesai),
                        GroupTask(4, "Uji query", "Selvi", "4 Des 2026", Priority.Sedang, Status.Dikerjakan),
                        GroupTask(5, "Susun laporan", "Dewi", "5 Des 2026", Priority.Rendah, Status.Belum)
                    )
                ),
                Group(
                    2, "Tim Proyek Mobile", "Pemrograman Mobile", "30 Nov 2026",
                    listOf("Selvi", "Andi", "Bunga"),
                    listOf(
                        GroupTask(1, "Rancang ERD", "Andi", "20 Nov 2026", Priority.Sedang, Status.Selesai),
                        GroupTask(2, "Buat REST API", "Bunga", "25 Nov 2026", Priority.Tinggi, Status.Dikerjakan),
                        GroupTask(3, "Desain mockup", "Selvi", "22 Nov 2026", Priority.Sedang, Status.Selesai),
                        GroupTask(4, "Uji API Postman", "Andi", "28 Nov 2026", Priority.Rendah, Status.Belum),
                        GroupTask(5, "Susun laporan akhir", "Selvi", "30 Nov 2026", Priority.Sedang, Status.Selesai)
                    )
                ),
                Group(
                    3, "Tugas Statistika", "Statistika", "1 Des 2026",
                    listOf("Selvi", "Rani"),
                    listOf(
                        GroupTask(1, "Olah data", "Rani", "30 Nov 2026", Priority.Rendah, Status.Selesai),
                        GroupTask(2, "Buat grafik", "Selvi", "1 Des 2026", Priority.Rendah, Status.Selesai)
                    )
                )
            )
        )
    }

    // ---------- Auth ----------
    /** Mengembalikan map pesan error per kolom. Kosong = sukses. */
    fun register(name: String, email: String, pass: String, confirm: String): Map<String, String> {
        val e = mutableMapOf<String, String>()
        if (name.isBlank()) e["name"] = "Nama lengkap wajib diisi"
        if (email.isBlank()) e["email"] = "Email wajib diisi"
        else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) e["email"] = "Format email tidak valid"
        else if (users.any { it.email.equals(email, true) }) e["email"] = "Email sudah dipakai"
        if (pass.length < 6) e["pass"] = "Minimal 6 karakter"
        if (confirm != pass) e["confirm"] = "Kata sandi tidak sama"
        if (e.isEmpty()) {
            val u = User(name.trim(), email.trim(), pass)
            users.add(u)
            currentUser = u
        }
        return e
    }

    /** Mengembalikan pesan error, atau null jika sukses. */
    fun login(email: String, pass: String): String? {
        if (email.isBlank() || pass.isBlank()) return "Email dan kata sandi wajib diisi"
        val u = users.find { it.email.equals(email.trim(), true) && it.password == pass }
            ?: return "Email atau kata sandi salah"
        currentUser = u
        return null
    }

    fun logout() { currentUser = null }

    // ---------- Tugas pribadi ----------
    fun task(id: Int) = tasks.find { it.id == id }

    fun saveTask(id: Int, title: String, note: String, due: String, priority: Priority) {
        val idx = tasks.indexOfFirst { it.id == id }
        if (idx >= 0) tasks[idx] = tasks[idx].copy(title = title, note = note, due = due, priority = priority)
        else tasks.add(Task(nextId++, title, note, due, priority))
    }

    fun toggleDone(id: Int) {
        val idx = tasks.indexOfFirst { it.id == id }
        if (idx >= 0) tasks[idx] = tasks[idx].copy(done = !tasks[idx].done)
    }

    fun deleteTask(id: Int) { tasks.removeAll { it.id == id } }

    // ---------- Kelompok ----------
    fun group(id: Int) = groups.find { it.id == id }

    fun addGroup(name: String, course: String, due: String, members: List<String>): Int {
        val id = nextId++
        groups.add(Group(id, name, course, due, members))
        return id
    }

    fun addGroupTask(groupId: Int, title: String, assignee: String, due: String, priority: Priority) {
        val idx = groups.indexOfFirst { it.id == groupId }
        if (idx < 0) return
        val g = groups[idx]
        groups[idx] = g.copy(tasks = g.tasks + GroupTask(nextId++, title, assignee, due, priority))
    }

    /** Belum -> Dikerjakan -> Selesai -> Belum */
    fun cycleGroupTask(groupId: Int, taskId: Int) {
        val idx = groups.indexOfFirst { it.id == groupId }
        if (idx < 0) return
        val g = groups[idx]
        groups[idx] = g.copy(tasks = g.tasks.map {
            if (it.id == taskId) it.copy(status = Status.values()[(it.status.ordinal + 1) % 3]) else it
        })
    }
}