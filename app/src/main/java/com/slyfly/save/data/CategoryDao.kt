package com.slyfly.save.data

import android.media.RouteListingPreference
import android.media.RouteListingPreference.Item
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import java.util.Date

@Dao
interface CategoryDao {

    // Inserts
    @Insert suspend fun insertCategory(category: Category): Long
    @Insert suspend fun insertSousCategory(sousCategory: SousCategory): Long
    @Insert suspend fun insertNote(note: Note): Long
@Insert(onConflict = OnConflictStrategy.IGNORE)
suspend fun insertCategorySuspend(category: Category)

    // Relations
    @Transaction
    @Query("SELECT * FROM Category")
    suspend fun getCategoriesWithNotes(): List<CategoryWithNotes>

    @Transaction
    @Query("SELECT * FROM Category")
    suspend fun getCategoriesWithSousCategories(): List<CategoryWithSousCategories>

    @Transaction
    @Query("SELECT * FROM SousCategory WHERE categoryOwnerId = :categoryId")
    suspend fun getSousCategoriesWithNotesByCategory(categoryId: Int): List<SousCategoryWithNotes>

    // Exemples ciblés
    @Query("SELECT * FROM Note WHERE categoryOwnerId = :categoryId")
    suspend fun getNotesByCategory(categoryId: Int): List<Note>

    @Query("SELECT * FROM Note WHERE sousCategoryOwnerId = :sousCategoryId")
    suspend fun getNotesBySousCategory(sousCategoryId: Int): List<Note>
}