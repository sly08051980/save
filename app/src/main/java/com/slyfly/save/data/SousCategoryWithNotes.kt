package com.slyfly.save.data



import androidx.room.Embedded
import androidx.room.Relation

data class SousCategoryWithNotes(
    @Embedded val sousCategory: SousCategory, // la sous-catégorie "parent"
    @Relation(
        parentColumn = "sousCategoryId",       // PK de SousCategory
        entityColumn = "sousCategoryOwnerId"   // FK dans Note
    )
    val notes: List<Note>                      // les notes associées
)