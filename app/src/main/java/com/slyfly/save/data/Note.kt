package com.slyfly.save.data

import android.adservices.adid.AdId
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryOwnerId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = SousCategory::class,
            parentColumns = ["sousCategoryId"],
            childColumns = ["sousCategoryOwnerId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("categoryOwnerId"), Index("sousCategoryOwnerId")]
)
data class Note(
    @PrimaryKey(autoGenerate = true) val noteId: Long = 0,
    val note: String,
    val categoryOwnerId: Int,
    val sousCategoryOwnerId: Int? = null
)