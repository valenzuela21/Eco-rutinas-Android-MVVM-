package com.cursosant.list

import androidx.room.Entity
import androidx.room.PrimaryKey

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
@Entity(tableName = "ItemEntity")
data class ItemEntity(@PrimaryKey(autoGenerate = true) var id: Long = 0,
                      var text: String,
                      var isFavorite: Boolean = false)
