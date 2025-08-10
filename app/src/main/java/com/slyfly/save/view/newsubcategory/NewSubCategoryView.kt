package com.slyfly.save.view.newsubcategory

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun NewSubCategoryView(){

    Box(){
        LazyColumn {
            item {
                Card {
                    Text(text="test")
                }
            }
        }
    }
}