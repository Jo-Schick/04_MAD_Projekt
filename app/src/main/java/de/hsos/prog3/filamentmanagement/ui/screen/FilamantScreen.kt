package de.hsos.prog3.filamentmanagement.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.data.local.entity.UserEntity
import de.hsos.prog3.filamentmanagement.data.repository.FilamentRepository
import de.hsos.prog3.filamentmanagement.data.repository.UserRepository
import de.hsos.prog3.filamentmanagement.ui.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilamentScreen(repository: UserRepository) {

    val users = repository.readAllData

    Scaffold(
        topBar = { TopAppBar(title = { Text("Filament Management") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "User-Liste", style = MaterialTheme.typography.headlineMedium)

        }
    }
}


@Composable
fun UserItem(user: UserEntity) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.username, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
