package com.umc.lpk7.data
import retrofit2.http.*
interface ApiService{
 @GET("api/items") suspend fun getItems():ApiResponse<List<Item>>
 @POST("api/items") suspend fun createItem(@Body item:Item):ApiResponse<Item>
 @PUT("api/items/{id}") suspend fun updateItem(@Path("id")id:String,@Body item:Item):ApiResponse<Item>
 @DELETE("api/items/{id}") suspend fun deleteItem(@Path("id")id:String):ApiResponse<Item>
}
