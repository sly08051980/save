package com.slyfly.save.data



import androidx.room.Embedded
import androidx.room.Relation

data class CategoryWithSousCategories(
    @Embedded val category: Category,
    @Relation(
        parentColumn = "categoryId",
        entityColumn = "categoryOwnerId"
    )
    val sousCategories: List<SousCategory>
)