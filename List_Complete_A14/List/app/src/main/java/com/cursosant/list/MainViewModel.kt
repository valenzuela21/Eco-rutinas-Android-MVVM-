package com.cursosant.list

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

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
class MainViewModel : ViewModel() {
    private var interactor = MainInteractor()

    val items = interactor.items

    val errorMsg: MutableLiveData<String> = MutableLiveData()

    fun addItem(itemEntity: ItemEntity){
        viewModelScope.launch {
            try {
                interactor.addItem(itemEntity)
            } catch (e: Exception) {
                errorMsg.value = e.message
            }
        }
    }

    fun updateItem(itemEntity: ItemEntity){
        viewModelScope.launch {
            itemEntity.isFavorite = !itemEntity.isFavorite

            try {
                interactor.updateItem(itemEntity)
            } catch (e: Exception) {
                errorMsg.value = e.message
            }
        }
    }
}