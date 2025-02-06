package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.UserDao
import de.hsos.prog3.filamentmanagement.data.local.entity.UserEntity

class UserRepository(private val userDao: UserDao) {

    val readAllData: LiveData<List<UserEntity>> = userDao.readAllData()

    suspend fun addUser(user: UserEntity) {
        userDao.addUser(user)
    }

}