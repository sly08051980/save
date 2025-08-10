package com.slyfly.save.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryOwnerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("categoryOwnerId")]
)
data class SousCategory(
    @PrimaryKey(autoGenerate = true) val sousCategoryId: Int = 0,
    val title: String,
    val categoryOwnerId: Int
)