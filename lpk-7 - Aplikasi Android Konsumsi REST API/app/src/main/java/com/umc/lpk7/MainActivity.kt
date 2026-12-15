package com.umc.lpk7
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.umc.lpk7.ui.ItemScreen
import com.umc.lpk7.ui.ItemViewModel
import com.umc.lpk7.ui.theme.PbpTheme
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{PbpTheme{val vm:ItemViewModel=viewModel();ItemScreen(vm)}}}}
