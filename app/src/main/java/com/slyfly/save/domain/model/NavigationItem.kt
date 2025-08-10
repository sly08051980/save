package com.slyfly.save.domain.model

import com.slyfly.save.R


enum class NavigationItem(
    val title: String,
    val icon: Int
) {
    Home(
        icon = R.drawable.baseline_home_filled_24,
        title = "Accueil"
    ),
    NewCategory(
        icon = R.drawable.baseline_person_24,
        title = "Nouvelle Catégorie"
    ),
    NewSubCategory(
        icon= R.drawable.baseline_person_24,
        title = "Nouvelle sous Catégorie"
    ),
    NewLink(
        icon = R.drawable.baseline_diamond_24,
        title = "Nouveau Lien"
    ),
    Settings(
        icon = R.drawable.baseline_settings_24,
        title = "Paramètre"
    )
}