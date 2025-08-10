package com.slyfly.save.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Category::class,Note::class,SousCategory::class],version=4)
abstract class AppDatabase:RoomDatabase(){
    abstract fun categoryDao():CategoryDao
}