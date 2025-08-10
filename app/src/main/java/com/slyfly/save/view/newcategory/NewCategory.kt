package com.slyfly.save.view.newcategory

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.slyfly.save.CategoryRepository.CategoryRepository
import com.slyfly.save.data.DatabaseProvider
import com.slyfly.save.viewmodel.CategoryViewModel
import com.slyfly.save.viewmodel.CategoryViewModelFactory
import androidx.compose.ui.Modifier

@Composable

fun NewCategory(){
    val context=LocalContext.current

    val db = DatabaseProvider.getDatabase(context)
    val dao=db.categoryDao()
    val repository=CategoryRepository(dao)
    val viewModel:CategoryViewModel= viewModel(factory = CategoryViewModelFactory(repository))

    LaunchedEffect(viewModel.categories) {
        viewModel.insertDefaultCategories()
    }
    Scaffold (
        content = {paddingValues ->
            NewCategoryView(viewModel=viewModel,modifier=Modifier.padding(paddingValues))
        }
    )


}