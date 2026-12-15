package com.umc.lpk6c.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.umc.lpk6c.data.Catatan
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun CatatanScreen(vm:CatatanViewModel){
 val catatan by vm.semuaCatatan.collectAsStateWithLifecycle()
 var editing by remember{mutableStateOf<Catatan?>(null)}
 var dialog by remember{mutableStateOf(false)}
 var judul by remember{mutableStateOf("")};var isi by remember{mutableStateOf("")}
 fun reset(){judul="";isi="";editing=null;dialog=false}
 Scaffold(topBar={TopAppBar(title={Text("Catatan Saya")})},floatingActionButton={FloatingActionButton(onClick={reset();dialog=true}){Text("+")}}){padding->
  if(catatan.isEmpty()) Box(Modifier.fillMaxSize().padding(padding),contentAlignment=Alignment.Center){Text("Belum ada catatan. Tekan + untuk mulai.")}
  else LazyColumn(Modifier.fillMaxSize().padding(padding),contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
   items(catatan,key={it.id}){item->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp)){
    Text(item.judul,fontWeight=FontWeight.Bold,style=MaterialTheme.typography.titleMedium);Spacer(Modifier.height(5.dp));Text(item.isi)
    Row{TextButton(onClick={editing=item;judul=item.judul;isi=item.isi;dialog=true}){Text("Edit")};TextButton(onClick={vm.hapus(item)}){Text("Hapus")}}
   }}}
  }
 }
 if(dialog) AlertDialog(onDismissRequest={reset()},title={Text(if(editing==null)"Catatan Baru" else "Edit Catatan")},text={Column{
  OutlinedTextField(judul,{judul=it},label={Text("Judul")},modifier=Modifier.fillMaxWidth(),singleLine=true)
  Spacer(Modifier.height(10.dp));OutlinedTextField(isi,{isi=it},label={Text("Isi")},modifier=Modifier.fillMaxWidth(),minLines=3)
 }},confirmButton={TextButton(onClick={if(judul.isNotBlank()&&isi.isNotBlank()){
  val old=editing;if(old==null)vm.tambah(judul.trim(),isi.trim())else vm.perbarui(old.copy(judul=judul.trim(),isi=isi.trim()));reset()
 }},enabled=judul.isNotBlank()&&isi.isNotBlank()){Text("Simpan")}},dismissButton={TextButton(onClick={reset()}){Text("Batal")}})
}
