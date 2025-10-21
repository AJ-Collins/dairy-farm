package com.example.dairyfarm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dairyfarm.ui.screens.AnimalsScreen
import com.example.dairyfarm.ui.screens.BottomNavBar
import com.example.dairyfarm.ui.screens.DashboardScreen
import com.example.dairyfarm.ui.screens.HeaderSection
import com.example.dairyfarm.ui.screens.InventoryScreen
import com.example.dairyfarm.ui.screens.LightGreenBackground
import com.example.dairyfarm.ui.screens.ProfileScreen
import com.example.dairyfarm.ui.screens.QuickActionsSheet
import com.example.dairyfarm.ui.screens.SettingsScreen
import com.example.dairyfarm.ui.theme.DairyFarmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DairyFarmApp()
        }
    }
}

@Composable
private fun getTitleForRoute(route: String?): String {
    return when (route) {
        "animals" -> "Animals"
        "inventory" -> "Inventory"
        "profile" -> "Profile"
        "settings" -> "Settings"
        else -> ""
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DairyFarmApp(
    navController: NavHostController = rememberNavController()
) {
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    DairyFarmTheme {
        // ✅ The Scaffold should be the root composable.
        Scaffold(
            containerColor = LightGreenBackground,
            topBar = {
                if (currentRoute == "dashboard") {
                    HeaderSection()
                } else {
                    TopAppBar(
                        title = {
                            Text(text = getTitleForRoute(currentRoute))
                        },
                        navigationIcon = {
                            IconButton(onClick = { navController.navigateUp() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            titleContentColor = MaterialTheme.colorScheme.onSurface,
                            navigationIconContentColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
            },
            bottomBar = {
                BottomNavBar(navController = navController)
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showBottomSheet = true },
                    modifier = Modifier.offset(y = 62.dp),
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary,
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Quick Actions",
                        tint = Color.White
                    )
                }
            },
            floatingActionButtonPosition = FabPosition.Center,
        ) { innerPadding ->
            // ✅ Step 2: The NavHost is the main content.
            // Apply the innerPadding provided by the Scaffold. This is crucial.
            NavHost(
                navController = navController,
                startDestination = "dashboard",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding) // This now correctly avoids the bottom bar area.
            ) {
                composable("dashboard") {
                    // No extra padding is needed here anymore.
                    DashboardScreen()
                }
                composable("animals") {
                    AnimalsScreen()
                }
                composable("inventory") {
                    InventoryScreen()
                }
                composable("profile") {
                    ProfileScreen()
                }
                composable("settings") {
                    SettingsScreen()
                }
            }
        }

        // ✅ Step 3: The ModalBottomSheet should be at the top level of the theme.
        // This ensures it draws over everything else when visible.
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                QuickActionsSheet(
                    onDismiss = { showBottomSheet = false }
                )
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DairyFarmAppPreview() {
    DairyFarmTheme {
        DairyFarmApp(navController = rememberNavController())
    }
}
