package com.umc.lpk6c.ui
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.umc.lpk6c.data.Catatan
import com.umc.lpk6c.data.CatatanDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
class CatatanViewModel(private val dao:CatatanDao):ViewModel(){
 val semuaCatatan=dao.getAll().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 fun tambah(judul:String,isi:String)=viewModelScope.launch{dao.insert(Catatan(judul=judul,isi=isi))}
 fun perbarui(catatan:Catatan)=viewModelScope.launch{dao.update(catatan)}
 fun hapus(catatan:Catatan)=viewModelScope.launch{dao.delete(catatan)}
 class Factory(private val dao:CatatanDao):ViewModelProvider.Factory{
 @Suppress("UNCHECKED_CAST") override fun <T:ViewModel> create(modelClass:Class<T>):T=CatatanViewModel(dao) as T
 }
}
