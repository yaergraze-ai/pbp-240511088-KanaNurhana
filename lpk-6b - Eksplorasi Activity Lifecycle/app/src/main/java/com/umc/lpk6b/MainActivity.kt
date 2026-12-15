package com.umc.lpk6b
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.umc.lpk6b.ui.theme.PbpTheme
private const val TAG="LIFECYCLE"
class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);Log.d(TAG,"onCreate");setContent{PbpTheme{Surface(Modifier.fillMaxSize()){LifecycleScreen()}}}}
 override fun onStart(){super.onStart();Log.d(TAG,"onStart")}
 override fun onResume(){super.onResume();Log.d(TAG,"onResume")}
 override fun onPause(){super.onPause();Log.d(TAG,"onPause")}
 override fun onStop(){super.onStop();Log.d(TAG,"onStop")}
 override fun onDestroy(){super.onDestroy();Log.d(TAG,"onDestroy")}
}
@Composable fun LifecycleScreen(){
 var counterSaveable by rememberSaveable{mutableIntStateOf(0)}
 var counterRemember by remember{mutableIntStateOf(0)}
 Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.Center){
  Text("State saat rotasi",style=MaterialTheme.typography.headlineMedium)
  Spacer(Modifier.height(22.dp));Text("rememberSaveable: $counterSaveable")
  Button(onClick={counterSaveable++}){Text("Tambah Saveable")}
  Spacer(Modifier.height(18.dp));Text("remember: $counterRemember")
  Button(onClick={counterRemember++}){Text("Tambah Remember")}
  Spacer(Modifier.height(30.dp));Text("Klik masing-masing 3×, lalu putar emulator. Saveable bertahan, remember kembali ke 0.")
 }
}
