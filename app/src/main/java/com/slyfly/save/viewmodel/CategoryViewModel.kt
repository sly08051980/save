package com.slyfly.save.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slyfly.save.CategoryRepository.CategoryRepository
import com.slyfly.save.data.CategoryWithNotes

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val repository: CategoryRepository):ViewModel() {
    private val _categories= MutableStateFlow<List<CategoryWithNotes>>(emptyList())
    val categories: StateFlow<List<CategoryWithNotes>> = _categories

    fun insertDefaultCategories(){
        viewModelScope.launch {
            val existing = repository.getAllCategories()
            if(existing.isEmpty()){
                repository.insertCategory("cuisine")
                repository.insertCategory("autre")
            }
            _categories.value = repository.getAllCategories()
        }
    }

    fun loadCategories(){
        viewModelScope.launch {
            _categories.value=repository.getAllCategories()
        }
    }
    fun addCategory(title:String){
        viewModelScope.launch {
            repository.insertCategory(title)
        }
    }
}

