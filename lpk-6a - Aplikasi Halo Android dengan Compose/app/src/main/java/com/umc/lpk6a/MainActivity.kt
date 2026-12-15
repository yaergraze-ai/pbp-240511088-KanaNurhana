package com.umc.lpk6a
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.umc.lpk6a.ui.theme.PbpTheme
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{PbpTheme{Surface(Modifier.fillMaxSize()){HaloScreen()}}}}}
@Composable fun HaloScreen(){
 var nama by remember{mutableStateOf("")};var hasil by remember{mutableStateOf("")};var error by remember{mutableStateOf(false)}
 Column(Modifier.fillMaxSize().padding(28.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
  Text("LKP 6A / ANDROID",style=MaterialTheme.typography.labelLarge,color=MaterialTheme.colorScheme.primary)
  Spacer(Modifier.height(14.dp));Text("Aplikasi Sapaan",fontSize=27.sp,fontWeight=FontWeight.Bold)
  Spacer(Modifier.height(12.dp));Text("Halo dari Kotlin dan Jetpack Compose",style=MaterialTheme.typography.bodyMedium)
  Spacer(Modifier.height(26.dp));OutlinedTextField(value=nama,onValueChange={nama=it;error=false},label={Text("Nama Anda")},singleLine=true,modifier=Modifier.fillMaxWidth())
  Spacer(Modifier.height(14.dp));Button(onClick={if(nama.isBlank()){hasil="Nama tidak boleh kosong!";error=true}else{hasil="Halo, ${nama.trim()}! Selamat datang di Android.";error=false}},modifier=Modifier.fillMaxWidth()){Text("Sapa sekarang")}
  Spacer(Modifier.height(24.dp));if(hasil.isNotEmpty()) Text(hasil,color=if(error)MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary)
 }
}
