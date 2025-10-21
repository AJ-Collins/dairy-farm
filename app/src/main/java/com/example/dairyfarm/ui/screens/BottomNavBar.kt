package com.example.dairyfarm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.dairyfarm.R

data class BottomNavItem(
    val label: String,
    val route: String,
    val selectedIcon: @Composable () -> Unit,
    val unselectedIcon: @Composable () -> Unit
)

@Composable
fun BottomNavBar(
    navController: NavHostController,
) {
    val items = listOf(
        BottomNavItem(
            label = "Home",
            route = "dashboard",
            selectedIcon = { Icon(Icons.Filled.Home, "Home") },
            unselectedIcon = { Icon(Icons.Outlined.Home, "Home") }
        ),
        BottomNavItem(
            label = "Animals",
            route = "animals",
            selectedIcon = { Icon(painterResource(R.drawable.ic_cow), "Animals") },
            unselectedIcon = { Icon(painterResource(R.drawable.ic_cow), "Animals") }
        ),
        BottomNavItem(
            label = "Inventory",
            route = "inventory",
            selectedIcon = { Icon(Icons.Filled.Inventory2, "Inventory") },
            unselectedIcon = { Icon(Icons.Outlined.Inventory2, "Inventory") }
        ),
        BottomNavItem(
            label = "Profile",
            route = "profile",
            selectedIcon = { Icon(Icons.Filled.Person, "Profile") },
            unselectedIcon = { Icon(Icons.Outlined.Person, "Profile") }
        )
    )

    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    // Use the standard BottomAppBar. The Scaffold will handle its placement
    // and the cutout for the FAB automatically.
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 3.dp
    ) {
        // The Row containing the navigation items.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // A more robust way to split items around the center spacer
            val midpoint = (items.size + 1) / 2

            // Left side items
            items.take(midpoint).forEach { navItem ->
                NavBarItemContent(
                    item = navItem,
                    isSelected = currentRoute == navItem.route,
                    onClick = {
                        navController.navigate(navItem.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            // Spacer for the FAB, which will be placed by the Scaffold
            Spacer(modifier = Modifier.weight(1f))

            // Right side items
            items.drop(midpoint).forEach { navItem ->
                NavBarItemContent(
                    item = navItem,
                    isSelected = currentRoute == navItem.route,
                    onClick = {
                        navController.navigate(navItem.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun NavBarItemContent(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val contentColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
    val fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(vertical = 8.dp, horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon container with indicator
        Box(
            modifier = Modifier
                .height(32.dp)
                .widthIn(min = 64.dp)
                .background(
                    color = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                if (isSelected) item.selectedIcon() else item.unselectedIcon()
            }
        }

        // Label
        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = item.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = fontWeight, // Use dynamic font weight
            color = contentColor      // Use dynamic color
        )
    }
}
