package de.hsos.prog3.filamentmanagement.ui.screen.detail

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@Composable
fun RollDetailScreen(
    rollId: String,
    rollViewModel: RollViewModel = viewModel()
) {
    val rollIdInt: Int = rollId.toInt()
    val roll by rollViewModel.getRollById(rollIdInt)
        .observeAsState(initial = null)
    RollDetail(roll)
}

@Composable
private fun RollDetail(roll: Roll?) {
    if (roll == null) {
        Text("Hersteller nicht gefunden")
        return
    }

    val rollViewModel: RollViewModel = viewModel()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
            .clickable { focusManager.clearFocus() }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = roll.name,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Column(
            modifier = Modifier
                .padding(10.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                UpdateName(roll, rollViewModel)
                UpdateFullWeight(roll, rollViewModel)
                UpdateEmptyWeight(roll, rollViewModel)
            }
        }
    }
}

@Composable
private fun UpdateName(roll: Roll, rollViewModel: RollViewModel) {
    var text by remember { mutableStateOf(roll.name) }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Name", style = MaterialTheme.typography.labelLarge
            )
        },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = {
                focusManager.clearFocus()
            }),
            modifier = Modifier.weight(1f)
        )
        Spacer(Modifier.padding(10.dp))
        Button(onClick = {
            if (text.isNotEmpty()) {
                roll.id.let { rollViewModel.updateName(it, text) }
                focusManager.clearFocus()
                Toast.makeText(context, "Name gespeichert!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Add",
            )
        }
    }
}

@Composable
private fun UpdateEmptyWeight(roll: Roll, rollViewModel: RollViewModel) {
    var text by remember { mutableStateOf(roll.emptyWeight.toString()) }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = { input ->
                if (input.all { it.isDigit() }) {
                    text = input
                }
            },
            label = {
                Text(
                    text = "Leergewicht (g)",
                    style = MaterialTheme.typography.labelLarge
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f)
        )

        Spacer(Modifier.padding(10.dp))

        Button(onClick = {
            val newWeight = text.toIntOrNull()
            if (newWeight != null) {
                roll.id.let { rollViewModel.updateEmptyWeight(it, newWeight) }
                focusManager.clearFocus()
                Toast.makeText(context, "Leergewicht gespeichert!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Bestätigen"
            )
        }
    }
}

@Composable
private fun UpdateFullWeight(roll: Roll, rollViewModel: RollViewModel) {
    var text by remember { mutableStateOf(roll.fullWeight.toString()) }
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = { input ->
                if (input.all { it.isDigit() }) {
                    text = input
                }
            },
            label = {
                Text(
                    text = "Originalgewicht (g)",
                    style = MaterialTheme.typography.labelLarge
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f)
        )

        Spacer(Modifier.padding(10.dp))

        Button(onClick = {
            val newWeight = text.toIntOrNull()
            if (newWeight != null) {
                roll.id.let { rollViewModel.updateFullWeight(it, newWeight) }
                focusManager.clearFocus()
                Toast.makeText(context, "Originalgewicht gespeichert!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Bestätigen"
            )
        }
    }
}