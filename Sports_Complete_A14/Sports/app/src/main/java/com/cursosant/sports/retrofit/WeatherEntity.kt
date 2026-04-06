package com.cursosant.sports.retrofit

/****
 * Project: Sports
 * From: com.cursosant.sports
 * Created by Alain Nicolás Tello on 02/07/23 at 14:35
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
data class WeatherEntity(val base: String,
                         val main: Main,
                         val sys: Sys,
                         val id: Int,
                         val name: String)
