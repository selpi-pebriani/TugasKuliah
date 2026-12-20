package com.example.tugaskuliah

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLogin() = LoginScreen(AppViewModel(), {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegistrasi() = RegisterScreen(AppViewModel(), {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewDaftarTugas() = TaskListScreen(AppViewModel(), {}, {}, {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewTambahTugas() = TaskFormScreen(AppViewModel(), -1, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewDetailTugas() = TaskDetailScreen(AppViewModel(), 1, {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewDaftarKelompok() = GroupListScreen(AppViewModel(), {}, {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewBuatKelompok() = GroupFormScreen(AppViewModel(), {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewTodoKelompok() = GroupDetailScreen(AppViewModel(), 1, {}, {})

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewTambahTugasKelompok() = GroupTaskFormScreen(AppViewModel(), 1, {})