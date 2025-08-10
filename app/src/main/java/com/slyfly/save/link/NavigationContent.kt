package com.slyfly.save.link

import androidx.compose.runtime.Composable
import com.slyfly.save.domain.model.NavigationItem
import com.slyfly.save.view.myapp.MyApp
import com.slyfly.save.view.newcategory.NewCategory

@Composable
fun NavigationContent(selectedItem: NavigationItem) {
    when (selectedItem) {
        NavigationItem.Home -> MyApp()
        NavigationItem.NewCategory -> NewCategory()
        NavigationItem.NewSubCategory->
        NavigationItem.NewLink -> PageNouveauLien()
        NavigationItem.Settings -> PageParametre()
    }
}