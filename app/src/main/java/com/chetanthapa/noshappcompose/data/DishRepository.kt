package com.chetanthapa.noshappcompose.data

class DishRepository {
    suspend fun getDishes(): List<Dish> {
        return RetrofitInstance.dishApiService.getDishes()
    }
}