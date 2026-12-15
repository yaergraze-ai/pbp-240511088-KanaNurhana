package com.umc.lpk6c
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.umc.lpk6c.data.AppDatabase
import com.umc.lpk6c.ui.CatatanViewModel
import com.umc.lpk6c.ui.CatatanScreen
import com.umc.lpk6c.ui.theme.PbpTheme
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val dao=AppDatabase.getDatabase(applicationContext).catatanDao();setContent{PbpTheme{val vm:CatatanViewModel=viewModel(factory=CatatanViewModel.Factory(dao));CatatanScreen(vm)}}}}
