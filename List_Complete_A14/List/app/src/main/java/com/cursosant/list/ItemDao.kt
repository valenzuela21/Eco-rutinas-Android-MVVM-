package com.cursosant.list

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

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
@Dao
interface ItemDao {
    @Query("SELECT * FROM ItemEntity")
    fun getAllItems(): LiveData<MutableList<ItemEntity>>

    @Insert
    suspend fun addItem(itemEntity: ItemEntity): Long

    @Update
    suspend fun updateItem(itemEntity: ItemEntity): Int
}