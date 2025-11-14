package com.example.luxevistaresort.ui.profile

import android.app.Application
import androidx.lifecycle.*
import com.example.luxevistaresort.data.user.UserEntity
import com.example.luxevistaresort.repository.UserRepository
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = UserRepository(application)

    private val _profile = MutableLiveData<UserEntity?>()
    val profile: LiveData<UserEntity?> get() = _profile

    fun loadProfile() {
        viewModelScope.launch {
            _profile.value = repository.getProfile()
        }
    }

    fun updateProfile(name: String, email: String, preferences: String, travelDates: String) {
        viewModelScope.launch {
            val currentUser = repository.getProfile()
            if (currentUser != null) {
                val updatedUser = currentUser.copy(
                    name = name,
                    email = email,
                    preferences = preferences,
                    travelDates = travelDates
                )
                repository.updateProfile(updatedUser)
                _profile.value = updatedUser
            }
        }
    }

}

