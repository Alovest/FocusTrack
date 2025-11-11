package com.example.todsproject.Repository

import androidx.lifecycle.LiveData
import com.example.todsproject.data.User
import com.example.todsproject.data.UserDao

class UserRepository(
    private val userDao: UserDao
) {
   val readAllData: LiveData<List<User>> = userDao.readAllData()

   suspend fun addUser(user: User){
      userDao.addUser(user)
   }
}