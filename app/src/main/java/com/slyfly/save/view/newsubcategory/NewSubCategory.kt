package com.slyfly.save.view.newsubcategory

import androidx.compose.runtime.Composable
import com.slyfly.save.data.DatabaseProvider
import com.slyfly.save.data.SousCategory
import kotlin.coroutines.jvm.internal.CompletedContinuation.context

@Composable

fun NewSubCategory(){
    val db = DatabaseProvider.getDatabase(context)
    val dao = db.categoryDao()
    val repository=SousCategory
}