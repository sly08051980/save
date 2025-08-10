package com.slyfly.save.view.newcategory
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.slyfly.save.viewmodel.CategoryViewModel

@Composable
fun NewCategoryView(viewModel: CategoryViewModel, modifier: Modifier = Modifier) {
    val categories by viewModel.categories.collectAsState()


    var text by remember { mutableStateOf("") }
    var image by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Text(text="Catégorie",modifier=Modifier.align(Alignment.Center))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(text = "Ajouter une Catégorie", fontSize = 30.sp)
            Spacer(Modifier.height(16.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .border(
                        width = 1.dp,
                        brush = Brush.horizontalGradient(listOf(Color.Green, Color.Blue)),
                        shape = CircleShape
                    )
                    .padding(2.dp) // petit padding pour ne pas coller la bordure
            ) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                        errorBorderColor = Color.Transparent
                    ),
                    placeholder = { Text("Nom de la catégorie") }
                )
            }
            Spacer(modifier=Modifier.height(50.dp))
            Text(text="Ajouter une photo", fontSize = 30.sp)
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .border(
                        width = 1.dp,
                        brush = Brush.horizontalGradient(listOf(Color.Green, Color.Blue)),
                        shape = CircleShape
                    )
                    .padding(2.dp)
            ) {
                OutlinedTextField(
                    value = image,
                    onValueChange = { image = it },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                        errorBorderColor = Color.Transparent
                    ),
                    placeholder = { Text("Chemin de l image") }
                )
            }
            Spacer(modifier=Modifier.height(100.dp))
            ButtonSave {
                if(text.isNotEmpty()){
                    viewModel.addCategory(text)
                        text=""
                        image=""
                    }
            }

        }
    }
}
@Composable
fun ButtonSave(onClick: () -> Unit) {
   Button(onClick=onClick) {
       Text("Enregistrer")
   }
}