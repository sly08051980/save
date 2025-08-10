package com.slyfly.save.data

import android.content.Context
import androidx.room.Room
//base pour pouvoir recrée un rable et la crée aussi
object DatabaseProvider{
    fun getDatabase(context: Context):AppDatabase{
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "category_note_database"
        ).fallbackToDestructiveMigration()
            .build()
    }
}