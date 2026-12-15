package com.umc.lpk7.ui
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
import com.umc.lpk7.data.Item
import java.text.NumberFormat
import java.util.Locale
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun ItemScreen(vm:ItemViewModel){
 val items by vm.items.collectAsStateWithLifecycle();val loading by vm.loading.collectAsStateWithLifecycle();val error by vm.error.collectAsStateWithLifecycle()
 var dialog by remember{mutableStateOf(false)};var editing by remember{mutableStateOf<Item?>(null)}
 var nama by remember{mutableStateOf("")};var harga by remember{mutableStateOf("")}
 fun close(){dialog=false;editing=null;nama="";harga=""}
 Scaffold(topBar={TopAppBar(title={Text("Inventaris Kampus")},actions={TextButton(onClick={vm.load()}){Text("Refresh")}})},floatingActionButton={FloatingActionButton(onClick={close();dialog=true}){Text("+")}}){padding->
  Column(Modifier.fillMaxSize().padding(padding)){
   if(loading) LinearProgressIndicator(Modifier.fillMaxWidth())
   if(error!=null) Column(Modifier.padding(16.dp)){Text(error?:"",color=MaterialTheme.colorScheme.error);Button(onClick={vm.load()}){Text("Coba Lagi")}}
   if(items.isEmpty()&&!loading&&error==null) Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){Text("Belum ada data dari backend.")}
   else LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
    items(items,key={it._id}){item->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(15.dp)){
     Text(item.nama,style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
     Text("Rp "+NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID")).format(item.harga)+" · "+item.kategori)
     Row{TextButton(onClick={editing=item;nama=item.nama;harga=item.harga.toLong().toString();dialog=true}){Text("Edit")};TextButton(onClick={vm.hapus(item._id)}){Text("Hapus")}}
    }}}
   }
  }
 }
 if(dialog) AlertDialog(onDismissRequest={close()},title={Text(if(editing==null)"Tambah Item" else "Edit Item")},text={Column{
  OutlinedTextField(value=nama,onValueChange={nama=it},label={Text("Nama barang")},modifier=Modifier.fillMaxWidth(),singleLine=true)
  Spacer(Modifier.height(10.dp));OutlinedTextField(value=harga,onValueChange={harga=it.filter{c->c.isDigit()}},label={Text("Harga dalam rupiah")},modifier=Modifier.fillMaxWidth(),singleLine=true)
 }},confirmButton={TextButton(enabled=nama.isNotBlank()&&harga.toDoubleOrNull()!=null&&!loading,onClick={
  val value=harga.toDoubleOrNull()?:return@TextButton
  val old=editing;if(old==null)vm.tambah(nama.trim(),value)else vm.ubah(old.copy(nama=nama.trim(),harga=value));close()
 }){Text("Simpan")}},dismissButton={TextButton(onClick={close()}){Text("Batal")}})
}
