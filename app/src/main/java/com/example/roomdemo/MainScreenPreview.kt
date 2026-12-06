package com.example.roomdemo

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.roomdemo.ui.theme.RoomDemoTheme

@Preview(
    name = "Inventory with products",
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
private fun RoomDemoPreview() {
    RoomDemoTheme {
        Surface {
            MainScreen(
                allProducts = listOf(
                    Product(
                        productName = "Apple",
                        quantity = 5,
                        id = 1
                    ),
                    Product(
                        productName = "Milk",
                        quantity = 2,
                        id = 2
                    )
                ),
                searchResults = null,
                onAdd = {},
                onSearch = {},
                onDelete = {}
            )
        }
    }
}