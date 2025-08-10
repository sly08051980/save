package com.slyfly.save.CategoryRepository

import com.slyfly.save.data.CategoryDao
import com.slyfly.save.data.SousCategory

class SubCategoryRepository(private val dao : CategoryDao){

    suspend fun insertSubCategory(title:String){
        val subCategory=SousCategory(title=title)
        dao.insertSousCategory(subCategory)
    }

}