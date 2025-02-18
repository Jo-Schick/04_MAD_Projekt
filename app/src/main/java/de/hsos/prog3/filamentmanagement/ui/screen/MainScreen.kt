package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.data.local.entity.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun MainScreen() {
        val context = LocalContext.current
        val db = remember { AppDatabase.getDatabase(context) }

        LaunchedEffect(Unit) {
            insertDummyData(db)
        }

    val navController = rememberNavController()

    Scaffold(
        //topBar = { TopBar() },
        //bottomBar = { BottomTabBar(navController) }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavigationGraph(navController)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = { Text("Filament Management") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BottomTabBar(navController: NavController) {
    val tabs = listOf(
        TabItem("Filament", Icons.Default.Build),
        TabItem("Manufacturer", Icons.Default.Home),
        TabItem("Material", Icons.Default.Search),
        TabItem("Roll", Icons.Default.CheckCircle),
        TabItem("User", Icons.Default.Person)
    )

    var selectedTab by remember { mutableIntStateOf(0) }

    NavigationBar {
        tabs.forEachIndexed { index, tab ->
            NavigationBarItem(
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
                selected = selectedTab == index,
                onClick = {
                    selectedTab = index
                    navController.navigate(tab.label)
                }
            )
        }
    }
}

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "Filament") {
        composable("Filament") { FilamentGridScreen(navController) }
        composable("Manufacturer") { ManufacturerScreen() }
        composable("Material") { MaterialScreen() }
        composable("Roll") { RollGridScreen(navController) }
        composable("User") { UserScreen() }
        composable("addFilament") { AddFilamentScreen() }
        composable("FilamentDetail/{filamentId}") { backStackEntry ->
            val filamentId = backStackEntry.arguments?.getString("filamentId") ?: "Unknown"
            FilamentDetailScreen(navController, filamentId)
        }
        composable("addFilament") { AddFilamentScreen(navController) }
    }
}

data class TabItem(val label: String, val icon: ImageVector)

suspend fun insertDummyData(db: AppDatabase) {
    withContext(Dispatchers.IO) {
        val userDao = db.userDao()
        val manufacturerDao = db.manufacturerDao()
        val materialDao = db.materialDao()
        val filamentDao = db.filamentDao()
        val rollDao = db.rollDao()

        db.clearAllTables()

        userDao.insertUser(
            User(id = 1, username = "TestUser", email = "testuser@example.com", firstName = "Jonas", lastName = "Schick")
        )

        manufacturerDao.insertManufacturer(Manufacturer(1, "Prusament"))
        manufacturerDao.insertManufacturer(Manufacturer(2, "eSun"))
        manufacturerDao.insertManufacturer(Manufacturer(3, "ColorFabb"))

        materialDao.insertMaterial(Material(1, "PLA", density = 1.24, extrusionTemp = 200, bedTemp = 60, notes = "Keine Infos"))
        materialDao.insertMaterial(Material(2, "PETG", density = 1.27, extrusionTemp = 230, bedTemp = 80, notes = "Keine Infos"))
        materialDao.insertMaterial(Material(3, "ABS", density = 1.04, extrusionTemp = 250, bedTemp = 100, notes = "Keine Infos"))

        filamentDao.insertFilament(Filament(1, 1, 1, "Galaxy Black", "#000000", 1.75, 39.99, "https://www.3djake.de/polymaker/polyterra-pla-charcoal-black"))
        filamentDao.insertFilament(Filament(2, 2, 2, "Transparent Blue", "#49A3E5", 1.75, 29.99, "https://www.3djake.de/polymaker/polyterra-pla-charcoal-black"))
        filamentDao.insertFilament(Filament(3, 3, 3, "Neon Orange", "#C98D2E", 2.85, 34.99, "https://www.3djake.de/polymaker/polyterra-pla-charcoal-black"))

        rollDao.insertRoll(Roll(1, 1, 2000.0,1000.0, 100.0))
        rollDao.insertRoll(Roll(2, 2, 2500.0,1500.0, 150.0))
        rollDao.insertRoll(Roll(3, 3, 1000.0,200.00, 200.0))
    }
}