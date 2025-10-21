package com.example.dairyfarm.ui.screens

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.Pets // A good generic animal icon
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector // Import ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Define a simple data class for an Animal
data class Animal(
    val id: String,
    val name: String,
    val breed: String,
    val gender: Gender,
    val icon: ImageVector // Change from Int to ImageVector
)

enum class Gender {
    MALE, FEMALE
}

@Composable
fun AnimalsScreen() {
    // Sample data using Icons
    val animals = remember {
        listOf(
            Animal("715", "Bella", "Friesian", Gender.FEMALE, Icons.Default.Pets),
            Animal("716", "Max", "Jersey", Gender.MALE, Icons.Default.Pets),
            Animal("717", "Luna", "Ayrshire", Gender.FEMALE, Icons.Default.Pets),
            Animal("718", "Charlie", "Friesian", Gender.MALE, Icons.Default.Pets),
            Animal("719", "Daisy", "Guernsey", Gender.FEMALE, Icons.Default.Pets),
            Animal("720", "Rocky", "Jersey", Gender.MALE, Icons.Default.Pets),
        )
    }

    // State for the search query
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* TODO: Navigate to Add Animal Screen */ },
                icon = { Icon(Icons.Filled.Add, "Add Animal") },
                text = { Text(text = "Add Animal") },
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

            // List of Animals
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp) // Pushes last item above FAB
            ) {
                items(animals.filter {
                    it.name.contains(searchQuery, ignoreCase = true) ||
                            it.id.contains(searchQuery, ignoreCase = true)
                }) { animal ->
                    AnimalCard(animal = animal)
                }
            }
        }
    }
}

@Composable
fun AnimalCard(
    animal: Animal,
    onClick: (Animal) -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(animal)},
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Use an Icon instead of an Image
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = animal.icon,
                    contentDescription = animal.name,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(36.dp)
                )
            }


            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = animal.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "ID: ${animal.id}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = animal.breed,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Gender Icon
            Icon(
                imageVector = if (animal.gender == Gender.FEMALE) Icons.Default.Female else Icons.Default.Male,
                contentDescription = animal.gender.name,
                tint = if (animal.gender == Gender.FEMALE) Color(0xFFE91E63) else Color(0xFF2196F3),
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        color = (if (animal.gender == Gender.FEMALE) Color(0xFFE91E63) else Color(
                            0xFF2196F3
                        )).copy(alpha = 0.1f),
                        shape = CircleShape
                    )
                    .padding(6.dp)
            )
        }
    }
}
