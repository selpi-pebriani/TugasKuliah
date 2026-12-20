package com.example.tugaskuliah

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar

// ======================= Warna & komponen umum =======================
val Purple = Color(0xFF6C58C8)
val Bg = Color(0xFFF6F4FB)
val ChipGreen = Color(0xFFD5F0E3)
val ChipYellow = Color(0xFFFFF0C2)
val ChipRed = Color(0xFFFFDDD3)
val ChipPurple = Color(0xFFE6E0FA)

fun priorityColor(p: Priority) = when (p) {
    Priority.Rendah -> ChipGreen
    Priority.Sedang -> ChipYellow
    Priority.Tinggi -> ChipRed
}

fun statusColor(s: Status) = when (s) {
    Status.Belum -> ChipRed
    Status.Dikerjakan -> ChipYellow
    Status.Selesai -> ChipGreen
}

@Composable
fun Chip(text: String, bg: Color, modifier: Modifier = Modifier) {
    Text(
        text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF333333),
        modifier = modifier.clip(RoundedCornerShape(50)).background(bg).padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun TitleBar(title: String, onBack: (() -> Unit)? = null) {
    Row(
        Modifier.fillMaxWidth().background(Purple).statusBarsPadding().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            (if (onBack != null) "<  " else "") + title,
            color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp,
            modifier = if (onBack != null) Modifier.clickable { onBack() } else Modifier
        )
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick, modifier = modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(10.dp), colors = ButtonDefaults.buttonColors(containerColor = Purple)
    ) { Text(text, fontWeight = FontWeight.Bold) }
}

@Composable
fun OutlineBtn(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick, modifier = modifier.height(48.dp), shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, Purple), colors = ButtonDefaults.outlinedButtonColors(contentColor = Purple)
    ) { Text(text, fontWeight = FontWeight.Bold) }
}

@Composable
fun LabeledField(
    label: String, value: String, onChange: (String) -> Unit, placeholder: String = "",
    password: Boolean = false, error: String? = null, minLines: Int = 1
) {
    Column(Modifier.padding(bottom = 12.dp)) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 4.dp))
        OutlinedTextField(
            value = value, onValueChange = onChange,
            placeholder = { Text(placeholder, fontSize = 13.sp) },
            singleLine = minLines == 1, minLines = minLines, isError = error != null,
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
        )
        if (error != null) Text(error, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
    }
}

@Composable
fun PriorityChips(selected: Priority, onSelect: (Priority) -> Unit) {
    Column(Modifier.padding(bottom = 16.dp)) {
        Text("Prioritas", fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Priority.values().forEach { p ->
                val sel = p == selected
                Text(
                    p.label, fontSize = 13.sp, fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(priorityColor(p))
                        .then(if (sel) Modifier.border(1.5.dp, Purple, RoundedCornerShape(50)) else Modifier)
                        .clickable { onSelect(p) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun ProgressBar(progress: Float, modifier: Modifier = Modifier) {
    LinearProgressIndicator(
        progress = { progress }, modifier = modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
        color = Purple, trackColor = ChipPurple
    )
}

@Composable
fun BottomTabs(selected: Int, onTasks: () -> Unit, onGroups: () -> Unit) {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            selected = selected == 0, onClick = onTasks, icon = {}, alwaysShowLabel = true,
            label = { Text("Tugas", fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(selectedTextColor = Purple, indicatorColor = ChipPurple)
        )
        NavigationBarItem(
            selected = selected == 1, onClick = onGroups, icon = {}, alwaysShowLabel = true,
            label = { Text("Kelompok", fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(selectedTextColor = Purple, indicatorColor = ChipPurple)
        )
    }
}

@Composable
fun Fab(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick, containerColor = Purple, contentColor = Color.White, shape = CircleShape) {
        Icon(Icons.Default.Add, contentDescription = "Tambah")
    }
}

/** Scaffold dasar: top bar kustom + inset navigasi ditangani manual. */
@Composable
fun Screen(
    topBar: @Composable () -> Unit,
    bottomBar: @Composable () -> Unit = {},
    fab: @Composable () -> Unit = {},
    hasBottomBar: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = topBar, bottomBar = bottomBar, floatingActionButton = fab,
        containerColor = Bg, contentWindowInsets = WindowInsets(0)
    ) { pad ->
        Column(
            Modifier.padding(pad).fillMaxSize()
                .then(if (!hasBottomBar) Modifier.navigationBarsPadding().imePadding() else Modifier),
            content = content
        )
    }
}

// ======================= 1. Login =======================
@Composable
fun LoginScreen(vm: AppViewModel, onSuccess: () -> Unit, onRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().background(Bg).systemBarsPadding().imePadding().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(40.dp))
        Box(Modifier.size(64.dp).clip(CircleShape).background(Purple), contentAlignment = Alignment.Center) {
            Text("T", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
        Text("Tugas Kuliah", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Catat tugas pribadi dan kelompok", fontSize = 13.sp, color = Color.Gray)
        Spacer(Modifier.height(32.dp))
        LabeledField("Email", email, { email = it; error = null }, "nama@email.com")
        LabeledField("Kata sandi", pass, { pass = it; error = null }, "********", password = true, error = error)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("Masuk") {
            error = vm.login(email, pass)
            if (error == null) onSuccess()
        }
        Spacer(Modifier.height(16.dp))
        Text("Belum punya akun? Daftar", color = Purple, fontWeight = FontWeight.Bold, fontSize = 13.sp,
            modifier = Modifier.clickable { onRegister() })
    }
}

// ======================= 2. Registrasi =======================
@Composable
fun RegisterScreen(vm: AppViewModel, onBack: () -> Unit, onSuccess: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var errors by remember { mutableStateOf<Map<String, String>>(emptyMap()) }

    Screen(topBar = { TitleBar("Daftar Akun", onBack) }) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
            LabeledField("Nama lengkap", name, { name = it }, "Selvi", error = errors["name"])
            LabeledField("Email", email, { email = it }, "nama@email.com", error = errors["email"])
            LabeledField("Kata sandi", pass, { pass = it }, "Minimal 6 karakter", password = true, error = errors["pass"])
            LabeledField("Konfirmasi kata sandi", confirm, { confirm = it }, "Ulangi kata sandi", password = true, error = errors["confirm"])
            Spacer(Modifier.height(8.dp))
            PrimaryButton("Daftar") {
                errors = vm.register(name, email, pass, confirm)
                if (errors.isEmpty()) onSuccess()
            }
            Spacer(Modifier.height(16.dp))
            Text("Sudah punya akun? Masuk", color = Purple, fontWeight = FontWeight.Bold, fontSize = 13.sp,
                textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().clickable { onBack() })
        }
    }
}

// ======================= 3. Daftar Tugas =======================
@Composable
fun TaskListScreen(
    vm: AppViewModel, onAdd: () -> Unit, onOpen: (Int) -> Unit, onGroups: () -> Unit, onLogout: () -> Unit
) {
    val total = vm.tasks.size
    val done = vm.tasks.count { it.done }
    val pct = if (total == 0) 0 else done * 100 / total
    val days = listOf("Sen" to 16, "Sel" to 17, "Rab" to 18, "Kam" to 19, "Jum" to 20, "Sab" to 21)
    var selectedDay by remember { mutableIntStateOf(0) }

    Screen(
        topBar = {
            Column(Modifier.fillMaxWidth().background(Purple).statusBarsPadding().padding(16.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Halo, ${vm.currentUser?.name ?: ""}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Keluar", color = Color.White, fontSize = 12.sp, modifier = Modifier.clickable { onLogout() })
                }
                Text("Progres hari ini: $done dari $total selesai ($pct%)", color = Color.White, fontSize = 11.sp)
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { if (total == 0) 0f else done.toFloat() / total },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                    color = Color.White, trackColor = Color(0x55FFFFFF)
                )
            }
        },
        bottomBar = { BottomTabs(0, {}, onGroups) },
        fab = { Fab(onAdd) },
        hasBottomBar = true
    ) {
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            days.forEachIndexed { i, (n, d) ->
                val sel = i == selectedDay
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(8.dp))
                        .background(if (sel) Purple else Color.White)
                        .clickable { selectedDay = i }.padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(n, fontSize = 10.sp, color = if (sel) Color.White else Color.Gray)
                    Text("$d", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (sel) Color.White else Color.Black)
                }
            }
        }
        if (vm.tasks.isEmpty()) {
            Text("Belum ada tugas. Tekan + untuk menambah.", color = Color.Gray, modifier = Modifier.padding(24.dp))
        }
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.tasks, key = { it.id }) { t ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE6E2F3)),
                    shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth().clickable { onOpen(t.id) }
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = t.done, onCheckedChange = { vm.toggleDone(t.id) },
                            colors = CheckboxDefaults.colors(checkedColor = Purple)
                        )
                        Column(Modifier.weight(1f)) {
                            Text(t.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Tenggat ${t.due.replace(" 2026", "")}", fontSize = 11.sp, color = Color.Gray)
                        }
                        Chip(t.priority.label, priorityColor(t.priority))
                    }
                }
            }
        }
    }
}

// ======================= 4. Tambah / Ubah Tugas =======================
@Composable
fun TaskFormScreen(vm: AppViewModel, id: Int, onBack: () -> Unit) {
    val existing = remember { vm.task(id) }
    var title by remember { mutableStateOf(existing?.title ?: "") }
    var note by remember { mutableStateOf(existing?.note ?: "") }
    var due by remember { mutableStateOf(existing?.due ?: "") }
    var prio by remember { mutableStateOf(existing?.priority ?: Priority.Sedang) }
    var err by remember { mutableStateOf<String?>(null) }

    Screen(topBar = { TitleBar(if (existing == null) "Tambah Tugas" else "Ubah Tugas", onBack) }) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
            LabeledField("Judul tugas", title, { title = it; err = null }, "Contoh: Laporan Praktikum", error = err)
            LabeledField("Catatan (opsional)", note, { note = it }, "Tulis catatan singkat")
            LabeledField("Tenggat", due, { due = it }, "16 Nov 2026, 23.59")
            PriorityChips(prio) { prio = it }
            PrimaryButton("Simpan Tugas") {
                if (title.isBlank()) err = "Judul tugas wajib diisi"
                else { vm.saveTask(id, title.trim(), note.trim(), due.trim(), prio); onBack() }
            }
        }
    }
}

// ======================= 5. Detail Tugas =======================
@Composable
fun TaskDetailScreen(vm: AppViewModel, id: Int, onBack: () -> Unit, onEdit: (Int) -> Unit) {
    val t = vm.task(id)
    var confirmDelete by remember { mutableStateOf(false) }

    Screen(topBar = { TitleBar("Detail Tugas", onBack) }) {
        if (t == null) {
            Text("Tugas tidak ditemukan", Modifier.padding(20.dp)); return@Screen
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
            Text(t.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip(t.priority.label, priorityColor(t.priority))
                Chip(if (t.done) "Selesai" else "Belum selesai", if (t.done) ChipGreen else ChipYellow)
            }
            Spacer(Modifier.height(16.dp))
            Text("Tenggat", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(t.due.ifBlank { "-" })
            Spacer(Modifier.height(12.dp))
            Text("Catatan", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(
                t.note.ifBlank { "-" },
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).padding(12.dp)
            )
            Spacer(Modifier.height(24.dp))
            PrimaryButton(if (t.done) "Tandai Belum Selesai" else "Tandai Selesai") { vm.toggleDone(t.id) }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlineBtn("Ubah", Modifier.weight(1f)) { onEdit(t.id) }
                OutlineBtn("Hapus", Modifier.weight(1f)) { confirmDelete = true }
            }
        }
    }
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Hapus tugas?") },
            text = { Text("Tugas ini akan dihapus permanen.") },
            confirmButton = {
                TextButton(onClick = { vm.deleteTask(id); confirmDelete = false; onBack() }) { Text("Hapus") }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Batal") } }
        )
    }
}

// ======================= 6. Daftar Kelompok =======================
@Composable
fun GroupListScreen(vm: AppViewModel, onAdd: () -> Unit, onOpen: (Int) -> Unit, onTasks: () -> Unit) {
    Screen(
        topBar = { TitleBar("Kelompok") },
        bottomBar = { BottomTabs(1, onTasks, {}) },
        fab = { Fab(onAdd) },
        hasBottomBar = true
    ) {
        if (vm.groups.isEmpty()) Text("Belum ada kelompok.", color = Color.Gray, modifier = Modifier.padding(24.dp))
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.groups, key = { it.id }) { g ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE6E2F3)),
                    shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth().clickable { onOpen(g.id) }
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(g.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text(g.course, fontSize = 12.sp, color = Color.Gray)
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            ProgressBar(g.progress, Modifier.weight(1f))
                            Spacer(Modifier.width(8.dp))
                            Text("${(g.progress * 100).toInt()}%", fontSize = 11.sp, color = Purple, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// ======================= 7. Buat Kelompok =======================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GroupFormScreen(vm: AppViewModel, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    val members = remember { mutableStateListOf(vm.currentUser?.name ?: "Saya") }
    var showAdd by remember { mutableStateOf(false) }
    var newMember by remember { mutableStateOf("") }
    var err by remember { mutableStateOf<String?>(null) }

    Screen(topBar = { TitleBar("Buat Kelompok", onBack) }) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
            LabeledField("Nama kelompok", name, { name = it; err = null }, "Contoh: Tim Proyek Mobile", error = err)
            LabeledField("Mata kuliah", course, { course = it }, "Pemrograman Mobile")
            LabeledField("Tenggat", due, { due = it }, "30 Nov 2026")
            Text("Anggota", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                members.forEachIndexed { i, m -> Chip(if (i == 0) "$m (Ketua)" else m, ChipPurple) }
            }
            Spacer(Modifier.height(10.dp))
            OutlineBtn("+ Tambah Anggota", Modifier.fillMaxWidth()) { showAdd = true }
            Spacer(Modifier.height(10.dp))
            PrimaryButton("Simpan Kelompok") {
                if (name.isBlank()) err = "Nama kelompok wajib diisi"
                else { vm.addGroup(name.trim(), course.trim(), due.trim(), members.toList()); onBack() }
            }
        }
    }
    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Tambah anggota") },
            text = { OutlinedTextField(newMember, { newMember = it }, placeholder = { Text("Nama anggota") }, singleLine = true) },
            confirmButton = {
                TextButton(onClick = {
                    if (newMember.isNotBlank()) members.add(newMember.trim())
                    newMember = ""; showAdd = false
                }) { Text("Tambah") }
            },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Batal") } }
        )
    }
}


// ======================= 8. To-Do Kelompok =======================
@Composable
fun GroupDetailScreen(vm: AppViewModel, id: Int, onBack: () -> Unit, onAddTask: (Int) -> Unit) {
    val g = vm.group(id)
    Screen(
        topBar = { TitleBar(g?.name ?: "Kelompok", onBack) },
        fab = { Fab { onAddTask(id) } }
    ) {
        if (g == null) { Text("Kelompok tidak ditemukan", Modifier.padding(20.dp)); return@Screen }
        val doneCount = g.tasks.count { it.status == Status.Selesai }
        Column(
            Modifier.fillMaxWidth().padding(12.dp).clip(RoundedCornerShape(10.dp)).background(ChipPurple).padding(14.dp)
        ) {
            Text("Progres kelompok: $doneCount dari ${g.tasks.size} tugas (${(g.progress * 100).toInt()}%)",
                fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            ProgressBar(g.progress)
        }
        Text("Ketuk kartu untuk mengganti status", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(horizontal = 16.dp))
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(g.tasks, key = { it.id }) { t ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE6E2F3)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().clickable { vm.cycleGroupTask(g.id, t.id) }
                ) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(t.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Penanggung jawab: ${t.assignee}", fontSize = 11.sp, color = Color.Gray)
                        }
                        Chip(t.status.label, statusColor(t.status))
                    }
                }
            }
        }
    }
}

// ======================= 9. Tambah Tugas Kelompok =======================
@Composable
fun GroupTaskFormScreen(vm: AppViewModel, groupId: Int, onBack: () -> Unit) {
    val g = vm.group(groupId)
    var title by remember { mutableStateOf("") }
    var assignee by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    var prio by remember { mutableStateOf(Priority.Sedang) }
    var expanded by remember { mutableStateOf(false) }
    var err by remember { mutableStateOf<String?>(null) }

    Screen(topBar = { TitleBar("Tambah Tugas", onBack) }) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
            LabeledField("Judul tugas", title, { title = it; err = null }, "Contoh: Rancang ERD", error = err)
            Text("Penanggung jawab", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Box(Modifier.padding(top = 4.dp, bottom = 12.dp)) {
                OutlinedButton(
                    onClick = { expanded = true }, modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = Color.DarkGray)
                ) {
                    Text(if (assignee.isEmpty()) "Pilih anggota  v" else assignee, modifier = Modifier.fillMaxWidth())
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    g?.members?.forEach { m ->
                        DropdownMenuItem(text = { Text(m) }, onClick = { assignee = m; expanded = false })
                    }
                }
            }
            LabeledField("Tenggat", due, { due = it }, "25 Nov 2026")
            PriorityChips(prio) { prio = it }
            PrimaryButton("Simpan Tugas") {
                if (title.isBlank()) err = "Judul tugas wajib diisi"
                else {
                    vm.addGroupTask(groupId, title.trim(), assignee.ifEmpty { g?.members?.firstOrNull() ?: "-" }, due.trim(), prio)
                    onBack()
                }
            }
        }
    }
}