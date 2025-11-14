package com.example.luxevistaresort.ui.services

import android.app.Application
import androidx.lifecycle.*
import com.example.luxevistaresort.data.service.ServiceEntity
import com.example.luxevistaresort.repository.ServiceRepository
import kotlinx.coroutines.launch

class ServiceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ServiceRepository(application)

    private val _services = MutableLiveData<List<ServiceEntity>>()
    val services: LiveData<List<ServiceEntity>> get() = _services

    fun fetchServices() {
        viewModelScope.launch {
            _services.value = repository.getAllServices()
        }
    }
}
