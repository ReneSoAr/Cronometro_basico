package com.example.cronometrobasico.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.cronometrobasico.model.CronoModel
import kotlinx.coroutines.flow.Flow

// interface ->repository -> ViewModel ->View
@Dao// data access object
interface CronoDataBaseDao {
    //crud = Create reed Update delete
    @Query("SELECT * FROM cronos")
    fun getCronos(): Flow<List<CronoModel>>

    @Query("SELECT * FROM cronos WHERE id = :id")
    fun getCronosById(id: Long): Flow<CronoModel>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(crono: CronoModel)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(crono: CronoModel)

    @Delete()
    suspend fun delete(crono: CronoModel)
}
