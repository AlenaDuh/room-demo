package com.example.roomdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdemo.ui.theme.RoomDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val factory = MainViewModelFactory(application)
        setContent {
            RoomDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val model: MainViewModel = viewModel(factory = factory)
                    ScreenSetup(
                        viewModel = model,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun ScreenSetup(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val allProducts by viewModel.allProducts.observeAsState(emptyList())
    val searchResults by viewModel.searchResults.observeAsState()

    MainScreen(
        allProducts = allProducts,
        searchResults = searchResults,
        onAdd = viewModel::insertProduct,
        onSearch = viewModel::findProduct,
        onDelete = viewModel::deleteProduct,
        modifier = modifier
    )
}