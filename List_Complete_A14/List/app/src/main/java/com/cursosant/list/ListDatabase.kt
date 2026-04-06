package com.cursosant.list

import androidx.room.Database
import androidx.room.RoomDatabase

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
@Database(entities = [ItemEntity::class], version = 1)
abstract class ListDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
}