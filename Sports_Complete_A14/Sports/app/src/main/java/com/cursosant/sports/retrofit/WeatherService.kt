package com.cursosant.sports.retrofit

import retrofit2.http.GET
import retrofit2.http.Query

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
interface WeatherService {
    @GET("data/2.5/weather")
    suspend fun getWeatherById(
        @Query("id") lon: Long,
        @Query("units") units: String?,
        @Query("appid") appid: String?): WeatherEntity
}