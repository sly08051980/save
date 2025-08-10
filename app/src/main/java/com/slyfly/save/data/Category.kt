package com.slyfly.save.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity

data class Category(
    @PrimaryKey(autoGenerate = true) val categoryId : Int=0,
    val title: String,
    val image:String?=null
)