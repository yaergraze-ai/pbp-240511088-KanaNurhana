package com.umc.lpk7.data
data class ApiResponse<T>(val sukses:Boolean,val data:T?=null,val pesan:String?=null,val jumlah:Int?=null)
