
package com.shg.secondhandgo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Listing(
    val name: String,
    val price: String,
    val city: String,
    val category: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SHGApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SHGApp() {
    val listings = listOf(
        Listing("PlayStation 5", "Rs 98,000", "Multan", "Gaming"),
        Listing("iPhone 15", "Rs 145,000", "Multan", "Phones"),
        Listing("Gaming Laptop", "Rs 125,000", "Bahawalpur", "Computers"),
        Listing("Samsung S23 Ultra", "Rs 155,000", "Multan", "Phones")
    )

    var city by remember { mutableStateOf("Multan") }
    var expanded by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(setOf<String>()) }
    var tab by remember { mutableStateOf("Home") }

    val visible = listings.filter {
        (city == "All cities" || it.city == city) &&
        (search.isBlank() ||
         it.name.contains(search, true) ||
         it.category.contains(search, true))
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text("SHG  SecondHand GO",
                            color = Color(0xFF176B3A))
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    listOf(
                        "Home", "Buy", "Sell",
                        "Requirements", "Profile"
                    ).forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = {},
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                Modifier.padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "Buy Smart. Sell Easy.",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = city,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Your city") },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            listOf(
                                "Multan", "Lahore", "Bahawalpur",
                                "Islamabad", "Karachi", "All cities"
                            ).forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = {
                                        city = it
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        label = { Text("Search products") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        "Here's what we found for you!",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                if (tab == "Sell" ||
                    tab == "Requirements" ||
                    tab == "Profile"
                ) {
                    item {
                        Text("$tab feature is coming soon.")
                    }
                } else {
                    items(visible) { listing ->
                        ElevatedCard(Modifier.fillMaxWidth()) {
                            Column(
                                Modifier.padding(16.dp),
                                verticalArrangement =
                                    Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    listing.name,
                                    style =
                                        MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    listing.price,
                                    color = Color(0xFF176B3A),
                                    style =
                                        MaterialTheme.typography.titleLarge
                                )

                                Text("${listing.city} • ${listing.category}")

                                Button(onClick = {
                                    selected =
                                        if (listing.name in selected)
                                            selected - listing.name
                                        else
                                            selected + listing.name
                                }) {
                                    Text(
                                        if (listing.name in selected)
                                            "✓ Selected"
                                        else "Buy"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
