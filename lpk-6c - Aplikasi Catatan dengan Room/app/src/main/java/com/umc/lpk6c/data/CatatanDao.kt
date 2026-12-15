package com.umc.lpk6c.data
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface CatatanDao{
 @Query("SELECT * FROM catatan ORDER BY timestamp DESC") fun getAll():Flow<List<Catatan>>
 @Insert suspend fun insert(catatan:Catatan)
 @Update suspend fun update(catatan:Catatan)
 @Delete suspend fun delete(catatan:Catatan)
}
