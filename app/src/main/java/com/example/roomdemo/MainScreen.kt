package com.example.roomdemo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    allProducts: List<Product>,
    searchResults: List<Product>?,
    onAdd: (Product) -> Unit,
    onSearch: (String) -> Unit,
    onDelete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var productName by rememberSaveable { mutableStateOf("") }
    var quantityText by rememberSaveable { mutableStateOf("") }
    var searching by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }

    val name = productName.trim()
    val visibleProducts = if (searching) searchResults.orEmpty() else allProducts

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CustomTextField(
            title = "Product Name",
            value = productName,
            onValueChange = {
                productName = it
                errorMessage = null
            },
            keyboardType = KeyboardType.Text
        )

        CustomTextField(
            title = "Quantity",
            value = quantityText,
            onValueChange = {
                quantityText = it
                errorMessage = null
            },
            keyboardType = KeyboardType.Number
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    val quantity = quantityText.trim().toIntOrNull()

                    errorMessage = when {
                        name.isEmpty() -> "Enter a product name."
                        quantity == null || quantity < 0 -> {
                            "Enter a non-negative whole number."
                        }
                        else -> null
                    }

                    if (errorMessage == null && quantity != null) {
                        searching = false
                        onAdd(
                            Product(
                                productName = name,
                                quantity = quantity
                            )
                        )
                    }
                }
            ) {
                Text("Add")
            }

            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    if (name.isEmpty()) {
                        errorMessage = "Enter a product name."
                    } else {
                        errorMessage = null
                        onSearch(name)
                        searching = true
                    }
                }
            ) {
                Text("Search")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    if (name.isEmpty()) {
                        errorMessage = "Enter a product name."
                    } else {
                        errorMessage = null
                        searching = false
                        onDelete(name)
                    }
                }
            ) {
                Text("Delete")
            }

            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    productName = ""
                    quantityText = ""
                    errorMessage = null
                    searching = false
                }
            ) {
                Text("Clear")
            }
        }

        errorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            item {
                TitleRow()
            }

            when {
                searching && searchResults == null -> {
                    item {
                        Text(
                            text = "Searching…",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }

                visibleProducts.isEmpty() -> {
                    item {
                        Text(
                            text = if (searching) {
                                "No matching products."
                            } else {
                                "No products yet."
                            },
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }

                else -> {
                    items(
                        items = visibleProducts,
                        key = { it.id }
                    ) { product ->
                        ProductRow(
                            id = product.id.toString(),
                            name = product.productName,
                            quantity = product.quantity.toString()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomTextField(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        label = { Text(title) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Composable
private fun TitleRow() {
    ProductRow(
        id = "ID",
        name = "Product",
        quantity = "Quantity",
        modifier = Modifier.background(MaterialTheme.colorScheme.primary),
        textColor = MaterialTheme.colorScheme.onPrimary
    )
}

@Composable
private fun ProductRow(
    id: String,
    name: String,
    quantity: String,
    modifier: Modifier = Modifier,
    textColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = id,
            modifier = Modifier.weight(1f),
            color = textColor
        )

        Text(
            text = name,
            modifier = Modifier.weight(3f),
            color = textColor
        )

        Text(
            text = quantity,
            modifier = Modifier.weight(2f),
            color = textColor
        )
    }
}