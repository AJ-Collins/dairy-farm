package com.example.dairyfarm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dairyfarm.ui.theme.DairyFarmTheme
import androidx.compose.material.icons.outlined.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.outlined.DonutLarge
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.WaterDrop

// A more modern and clean color palette
val GreenPrimary = Color(0xFF388E3C)
val GreenVariant = Color(0xFF1B5E20)
val LightGreenBackground = Color(0xFFF1F8E9)
val TextPrimary = Color(0xFF212121)
val TextSecondary = Color(0xFF757575)
val White = Color(0xFFFFFFFF)
val AccentYellow = Color(0xFFFFC107)
val AccentRed = Color(0xFFD32F2F)

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 16.dp) // Extra padding for bottom bar and FAB
        ) {
            // Main content sections for the dashboard
            StatsSection()
            AlertsSection()
            QuickLinksSection()

            // Additional spacing at the bottom to ensure content doesn't hide under FAB
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        ),
        modifier = modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 8.dp)
    )
}

// Data class to hold stat information
private data class StatInfo(
    val label: String,
    val value: String,
    val icon: ImageVector,
    val color: Color
)
data class Stat(val label: String, val value: String, val icon: ImageVector, val color: Color)
@Composable
fun StatsSection() {
    val stats = listOf(
        Stat("Cows", "34", Icons.Outlined.DonutLarge, Color(0xFF4CAF50)),
        Stat("Calves", "12", Icons.Outlined.Pets, Color(0xFF2196F3)),
        Stat("Milk/Day", "250L", Icons.Outlined.WaterDrop, Color(0xFFFF9800))
    )

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        SectionTitle(title = "At a Glance", modifier = Modifier.padding(horizontal = 0.dp))
        // ✅ A Column to display the new StatCards vertically
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            stats.forEach { stat ->
                StatCard(stat = stat, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun StatCard(stat: Stat, modifier: Modifier = Modifier) {
    // Use a Card with 0 elevation for a flat design
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            // Use a light, semi-transparent background color, just like the other components
            containerColor = stat.color.copy(alpha = 0.1f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // No shadow
    ) {
        // Use a Row for the new horizontal layout
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Icon in a circular container on the left
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(stat.color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = stat.icon,
                    contentDescription = stat.label,
                    tint = stat.color, // Use the stat's full color for the icon
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // 2. Column for the text on the right
            Column {
                Text(
                    text = stat.value,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = stat.label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
fun AlertsSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionTitle(title = "Alerts & Reminders", modifier = Modifier.padding(horizontal = 0.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),

            // ✅ THE FIX: Set both elevations to 0.dp to remove the shadow.
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)

        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "Info",
                    tint = Color(0xFFFFA000),
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Important Updates",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "Check new health alerts for calf #C045.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun AlertCard(title: String, subtitle: String, icon: ImageVector, iconColor: Color) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Details",
                tint = TextSecondary.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun QuickLinksSection() {
    // ✅ Step 1: Update the list to use ImageVectors instead of emoji strings
    val links = listOf(
        QuickLink("Health", Icons.Outlined.FavoriteBorder),
        QuickLink("Breeding", Icons.Outlined.Sync),
        QuickLink("Feeding", Icons.Outlined.Grass),
        QuickLink("Milking", Icons.Outlined.LocalDrink),
        QuickLink("Calves", Icons.Outlined.Pets),
        QuickLink("Reports", Icons.Outlined.Analytics),
        QuickLink("Sales", Icons.Outlined.AccountBalanceWallet)
    )

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        SectionTitle(title = "Quick Links", modifier = Modifier.padding(horizontal = 0.dp))

        // ✅ THE FIX: Use chunked() to safely create rows of 4.
        links.chunked(4).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowItems.forEach { link ->
                    QuickLinkButton(
                        link = link,
                        onClick = { /* TODO */ },
                        modifier = Modifier.weight(1f)
                    )
                }
                // Add invisible spacers to maintain alignment if the row isn't full
                if (rowItems.size < 4) {
                    repeat(4 - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

data class QuickLink(val label: String, val icon: ImageVector)

@Composable
fun QuickLinkButton(link: QuickLink, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Use an Icon composable instead of a Text composable for the icon
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = link.icon,
                contentDescription = link.label,
                modifier = Modifier.size(28.dp),
                tint = MaterialTheme.colorScheme.primary // Use your theme's primary color for the icon tint
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = link.label,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun DashboardScreenPreview() {
    DairyFarmTheme {
        DashboardScreen()
    }
}