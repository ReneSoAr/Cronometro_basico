package com.example.cronometrobasico.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cronometrobasico.model.CronoModel
import com.example.cronometrobasico.repository.CronosRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CronosViewModel @Inject constructor(private val cronosRepository: CronosRepository) : ViewModel() {
    private val _cronosList = MutableStateFlow<List<CronoModel>>(emptyList())
    val cronosList = _cronosList.asStateFlow()

    init {
       viewModelScope.launch(Dispatchers.IO) {
           cronosRepository.getAllCronos().collect { item ->
               if (item.isNullOrEmpty()) {
                   _cronosList.value = emptyList()
               } else {
                   _cronosList.value = item
               }
           }
       }
    }

    fun addCrono(crono: CronoModel) = viewModelScope.launch { cronosRepository.addCrono(crono) }
    fun updateCrono(crono: CronoModel) =
        viewModelScope.launch { cronosRepository.updateCrono(crono) }
    fun deleteCrono(crono: CronoModel) =
        viewModelScope.launch { cronosRepository.deleteCrono(crono) }
}