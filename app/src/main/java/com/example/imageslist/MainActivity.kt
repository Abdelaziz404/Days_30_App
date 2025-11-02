package com.example.imageslist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.imageslist.ui.theme.ImagesListTheme
import com.example.imageslist.ui.theme.model.FoodsRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImagesListTheme {
                FoodAppScreen()
            }
        }
    }
}

@Composable
fun FoodAppScreen() {
    val foods = FoodsRepository().getAllFoods()
    FoodApp(foodList = foods)
}

// Preview for Android Studio
@Preview(showBackground = true)
@Composable
fun FoodAppPreview() {
    val sampleFoods = FoodsRepository().getAllFoods()
    ImagesListTheme {
        FoodApp(foodList = sampleFoods)
    }
}
