package com.chetanthapa.noshappcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chetanthapa.noshappcompose.data.Dish
import com.chetanthapa.noshappcompose.data.DishRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {

    private val repository = DishRepository()
    private val _dishes = MutableStateFlow<List<Dish>>(emptyList())
    val dishes = _dishes.asStateFlow()

    init {
        getDishes()
    }

    private fun getDishes(){
        viewModelScope.launch {
            _dishes.value = repository.getDishes()
        }
    }


}