package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel

@Composable
fun MaterialDetailScreen(
    materialId: String,
    materialViewModel: MaterialViewModel = viewModel()
) {
    val materialIdInt: Int = materialId.toInt()
    val material by materialViewModel.getMaterialById(materialIdInt).observeAsState(initial = null)

    MaterialDetail(material)
}

@Composable
private fun MaterialDetail(material: Material?) {
    if (material == null) {
        Text("Hersteller nicht gefunden")
        return
    }

    val materialViewModel: MaterialViewModel = viewModel()
    val focusManager = LocalFocusManager.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(45.dp)
            .clickable{ focusManager.clearFocus() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            Text(buildAnnotatedString {
                withLink(
                    LinkAnnotation.Url(
                        material.type,
                        TextLinkStyles(style = SpanStyle(color = MaterialTheme.colorScheme.primary))
                    )
                ) {
                    append(material.type)
                }
            })
            Spacer(modifier = Modifier.height(15.dp))
            UpdateType(material, materialViewModel)
        }
    }
}

@Composable
private fun UpdateType(material: Material, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material.type) }

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty()) {
                material.id.let { materialViewModel.updateType(it, text) }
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
private fun UpdateDensity(material: Material, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material.density.toString()) }

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty()) {
                material.id.let { materialViewModel.updateType(it, text) }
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
private fun UpdateExtrusionTemp(material: Material?, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty() && material != null) {
                material.id.let { materialViewModel.updateType(it, text) }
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
private fun UpdateBedTemp(material: Material?, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty() && material != null) {
                material.id.let { materialViewModel.updateType(it, text) }
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Add",
            )
        }
    }
}