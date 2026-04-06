package com.cursosant.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/****
 * Project: List
 * From: com.cursosant.list
 * Created by Alain Nicolás Tello on 02/07/23 at 13:59
 * All rights reserved 2023.
 *
 * All my Udemy Courses:
 * https://www.udemy.com/user/alain-nicolas-tello/
 * And Frogames formación:
 * https://cursos.frogamesformacion.com/pages/instructor-alain-nicolas
 *
 * Coupons on my Website:
 * www.alainnicolastello.com
 ***/
class MainInteractor {
    //val items: LiveData<MutableList<ItemEntity>> = ListApplication.database.itemDao().getAllItems()
    val items: LiveData<MutableList<ItemEntity>> = liveData {
        val itemsLiveData = ListApplication.database.itemDao().getAllItems()
        emitSource(itemsLiveData)
    }

    suspend fun addItem(itemEntity: ItemEntity) = withContext(Dispatchers.IO){
        try {
            ListApplication.database.itemDao().addItem(itemEntity)
        } catch (e: Exception) {
            throw Exception("Error al insertar.")
        }
    }

    suspend fun updateItem(itemEntity: ItemEntity) = withContext(Dispatchers.IO){
        try {
            val result = ListApplication.database.itemDao().updateItem(itemEntity)
            if (result == 0) throw Exception("Error al actualizar.")
        } catch (e: Exception) {
            throw Exception("Error grave al actualizar.")
        }
    }
}