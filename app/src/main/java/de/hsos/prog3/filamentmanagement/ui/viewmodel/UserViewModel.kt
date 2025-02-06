package de.hsos.prog3.filamentmanagement.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.User
import de.hsos.prog3.filamentmanagement.data.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    val readAllData: LiveData<List<User>>
    private val repository: UserRepository

    init {
        val userDao = AppDatabase.getDatabase(application).userDao()
        repository = UserRepository(userDao)
        readAllData = repository.readAllData
    }

    fun addUser(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addUser(user)
        }
    }

    fun readAllData() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.readAllData
        }
    }
}