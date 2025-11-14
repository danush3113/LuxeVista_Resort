package com.example.luxevistaresort.ui.rooms

import android.app.Application
import androidx.lifecycle.*
import com.example.luxevistaresort.data.rooms.RoomEntity
import com.example.luxevistaresort.repository.RoomRepository
import kotlinx.coroutines.launch

class RoomViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RoomRepository(application)

    private val _rooms = MutableLiveData<List<RoomEntity>>()
    val rooms: LiveData<List<RoomEntity>> get() = _rooms

    fun fetchRooms() {
        viewModelScope.launch {
            _rooms.value = repository.getRooms()
        }
    }
}
