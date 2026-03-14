package com.chetanthapa.noshappcompose.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Dish(
    @SerialName("dishName")
    val dishName: String,

    @SerialName("dishId")
    val dishId: String,

    @SerialName("imageUrl")
    val imageUrl: String,

    @SerialName("isVeg")
    val isVeg: Boolean,

    @SerialName("isPublished")
    val isPublished: Boolean,

    @SerialName("Time")
    val time: String,

    @SerialName("dishCategory")
    var dishCategory: String,

    @SerialName("IngredientCategory")
    val ingredientCategory: String
)
