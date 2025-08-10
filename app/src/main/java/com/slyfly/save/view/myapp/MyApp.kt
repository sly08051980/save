package com.slyfly.save.view.myapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.slyfly.save.viewmodel.CategoryViewModel
import com.slyfly.save.viewmodel.CategoryViewModelFactory


import com.slyfly.save.CategoryRepository.CategoryRepository
import com.slyfly.save.data.DatabaseProvider

@Composable
fun MyApp() {
    val context = LocalContext.current


    val db = DatabaseProvider.getDatabase(context)
    val dao = db.categoryDao()
    val repository = CategoryRepository(dao)
    val viewModel: CategoryViewModel = viewModel(factory = CategoryViewModelFactory(repository))



    LaunchedEffect(viewModel.categories) {
        viewModel.insertDefaultCategories()
        viewModel.loadCategories()
    }

    Scaffold(


        content = { paddingValues ->

            SaveView(viewModel = viewModel, modifier = Modifier.padding(paddingValues))
        }
    )
}
