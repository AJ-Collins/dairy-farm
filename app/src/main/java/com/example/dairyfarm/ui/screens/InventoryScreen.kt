package com.example.dairyfarm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Define data classes for inventory items
data class InventoryItem(
    val id: String,
    val name: String,
    val type: InventoryType,
    val quantity: Int,
    val unit: String,
    val lowStock: Boolean = false
)

enum class InventoryType {
    FEED, MEDICINE
}

@Composable
fun InventoryScreen() {
    // Sample inventory data
    val inventoryItems = remember {
        listOf(
            InventoryItem("F001", "Hay", InventoryType.FEED, 150, "kg", false),
            InventoryItem("F002", "Concentrate", InventoryType.FEED, 45, "kg", true),
            InventoryItem("F003", "Silage", InventoryType.FEED, 200, "kg", false),
            InventoryItem("M001", "Antibiotics", InventoryType.MEDICINE, 12, "units", true),
            InventoryItem("M002", "Vitamins", InventoryType.MEDICINE, 25, "bottles", false),
            InventoryItem("F004", "Minerals", InventoryType.FEED, 30, "kg", false),
            InventoryItem("M003", "Dewormer", InventoryType.MEDICINE, 8, "doses", true),
            InventoryItem("F005", "Grain Mix", InventoryType.FEED, 80, "kg", false),
        )
    }

    // Calculate stats
    val totalFeeds = inventoryItems.count { it.type == InventoryType.FEED }
    val totalMedicines = inventoryItems.count { it.type == InventoryType.MEDICINE }

    // State for search query
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* TODO: Navigate to Add Inventory Screen */ },
                icon = { Icon(Icons.Filled.Add, "Add Item") },
                text = { Text(text = "Add Item") },
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Search Bar
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search by name or ID...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = OnPrimary,
                    focusedContainerColor = OnPrimary,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedLeadingIconColor = Color.Gray,
                    focusedLeadingIconColor = GreenPrimary,
                    unfocusedPlaceholderColor = Color.Gray,
                    focusedPlaceholderColor = Color.Gray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Stats Cards Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Feeds Card
                StatCard(
                    title = "Feeds",
                    count = totalFeeds,
                    icon = Icons.Default.Grass,
                    color = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )

                // Medicine Card
                StatCard(
                    title = "Medicine",
                    count = totalMedicines,
                    icon = Icons.Default.LocalHospital,
                    color = Color(0xFFFF5722),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // List of Inventory Items
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(inventoryItems.filter {
                    it.name.contains(searchQuery, ignoreCase = true) ||
                            it.id.contains(searchQuery, ignoreCase = true)
                }) { item ->
                    InventoryItemCard(item = item)
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    count: Int,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color.copy(alpha = 0.1f), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = count.toString(),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun InventoryItemCard(
    item: InventoryItem,
    onClick: (InventoryItem) -> Unit = {}
    ) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(item)},
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Type Icon
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = if (item.type == InventoryType.FEED)
                            Color(0xFF4CAF50).copy(alpha = 0.1f)
                        else
                            Color(0xFFFF5722).copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (item.type == InventoryType.FEED)
                        Icons.Default.Grass
                    else
                        Icons.Default.LocalHospital,
                    contentDescription = item.type.name,
                    tint = if (item.type == InventoryType.FEED)
                        Color(0xFF4CAF50)
                    else
                        Color(0xFFFF5722),
                    modifier = Modifier.size(36.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "ID: ${item.id}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${item.quantity} ${item.unit}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (item.lowStock) {
                        Surface(
                            color = Color(0xFFFF9800).copy(alpha = 0.2f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "Low Stock",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFF9800),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Type Badge
            Surface(
                color = if (item.type == InventoryType.FEED)
                    Color(0xFF4CAF50).copy(alpha = 0.1f)
                else
                    Color(0xFFFF5722).copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = item.type.name,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (item.type == InventoryType.FEED)
                        Color(0xFF4CAF50)
                    else
                        Color(0xFFFF5722),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}