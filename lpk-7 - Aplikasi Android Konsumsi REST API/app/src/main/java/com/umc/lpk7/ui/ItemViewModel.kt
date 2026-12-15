package com.umc.lpk7.ui
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.umc.lpk7.data.Item
import com.umc.lpk7.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class ItemViewModel:ViewModel(){
 private val api=RetrofitClient.api
 private val _items=MutableStateFlow<List<Item>>(emptyList());val items=_items.asStateFlow()
 private val _loading=MutableStateFlow(false);val loading=_loading.asStateFlow()
 private val _error=MutableStateFlow<String?>(null);val error=_error.asStateFlow()
 init{load()}
 fun load()=viewModelScope.launch{
  _loading.value=true;_error.value=null
  try{val r=api.getItems();if(r.sukses)_items.value=r.data?:emptyList() else _error.value=r.pesan?:"Server menolak permintaan"}
  catch(e:Exception){_error.value="Gagal memuat: ${e.message}"}finally{_loading.value=false}
 }
 fun tambah(nama:String,harga:Double,kategori:String="umum")=viewModelScope.launch{
  _loading.value=true;try{val r=api.createItem(Item(nama=nama,harga=harga,kategori=kategori));if(!r.sukses)throw Exception(r.pesan?:"Gagal menyimpan");load()}catch(e:Exception){_error.value="Gagal tambah: ${e.message}"}finally{_loading.value=false}
 }
 fun hapus(id:String)=viewModelScope.launch{
  _loading.value=true;try{val r=api.deleteItem(id);if(!r.sukses)throw Exception(r.pesan?:"Gagal menghapus");load()}catch(e:Exception){_error.value="Gagal hapus: ${e.message}"}finally{_loading.value=false}
 }
 fun ubah(item:Item)=viewModelScope.launch{
  _loading.value=true;try{val r=api.updateItem(item._id,item);if(!r.sukses)throw Exception(r.pesan?:"Gagal mengubah");load()}catch(e:Exception){_error.value="Gagal ubah: ${e.message}"}finally{_loading.value=false}
 }
}
