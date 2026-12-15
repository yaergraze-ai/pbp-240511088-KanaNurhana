package com.umc.lpk6c.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities=[Catatan::class],version=1,exportSchema=false)
abstract class AppDatabase:RoomDatabase(){abstract fun catatanDao():CatatanDao
 companion object{ @Volatile private var INSTANCE:AppDatabase?=null
  fun getDatabase(context:Context):AppDatabase=INSTANCE?:synchronized(this){INSTANCE?:Room.databaseBuilder(context.applicationContext,AppDatabase::class.java,"catatan_db").build().also{INSTANCE=it}}
 }
}
