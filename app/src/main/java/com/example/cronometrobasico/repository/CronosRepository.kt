package com.example.cronometrobasico.repository

import com.example.cronometrobasico.model.CronoModel
import com.example.cronometrobasico.room.CronoDataBaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class CronosRepository @Inject constructor(private val cronosDataBaseDao: CronoDataBaseDao) {
    suspend fun addCrono(crono: CronoModel) {cronosDataBaseDao.insert(crono)}// es lo mismo que las demas solo que en las demas se usa =
    suspend fun updateCrono(crono: CronoModel) = cronosDataBaseDao.update(crono)
    suspend fun deleteCrono(crono: CronoModel) = cronosDataBaseDao.delete(crono)
    fun getAllCronos(): Flow<List<CronoModel>> =
        cronosDataBaseDao.getCronos().flowOn(Dispatchers.IO).conflate()

    fun getCronoById(id: Long): Flow<CronoModel> =
        cronosDataBaseDao.getCronosById(id).flowOn(Dispatchers.IO).conflate()
}