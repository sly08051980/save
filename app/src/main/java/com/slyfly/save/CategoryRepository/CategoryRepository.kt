package com.slyfly.save.CategoryRepository


import com.slyfly.save.data.Category
import com.slyfly.save.data.CategoryDao
import com.slyfly.save.data.CategoryWithNotes

class CategoryRepository(private val dao: CategoryDao) {

    suspend fun  insertCategory(title: String){
        val category=Category(title=title)
        dao.insertCategory(category)
    }
    suspend fun getAllCategories():List<CategoryWithNotes>{
        return dao.getCategoriesWithNotes()
    }
}