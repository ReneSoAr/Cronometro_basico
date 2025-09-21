package com.example.cronometrobasico.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cronometrobasico.model.CronoModel

@Database(entities = [CronoModel::class], version = 1, exportSchema = false)
abstract class CronosDataBase : RoomDatabase() {
    abstract fun cronosDao(): CronoDataBaseDao
}



