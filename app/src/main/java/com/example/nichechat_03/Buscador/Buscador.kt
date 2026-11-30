package com.example.nichechat_03.Buscador
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.traversalIndex
import androidx.compose.ui.unit.dp
import com.example.nichechat_03.Interfaces.I_ElementoBuscable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
    fun <T : I_ElementoBuscable> Buscador(
        estadoTexto: TextFieldState,
        onBusqueda:(String)->Unit,
        buscarResultados: List<T>,
        modifier: Modifier= Modifier
    ){
        var expanded by rememberSaveable { mutableStateOf(false) }
        val textoBuscado = estadoTexto.text.toString()

        val resultadosFiltrados = buscarResultados.filter {
            it.nombre.contains(textoBuscado, ignoreCase = true)
        }
        Box(
            modifier.fillMaxWidth()
                .semantics{isTraversalGroup= true}
        ){
            SearchBar(
                modifier= Modifier
                    .align(Alignment.TopCenter)
                    .semantics{traversalIndex=0f},
                inputField = {
                    SearchBarDefaults.InputField(
                        query = textoBuscado,
                        onQueryChange = { estadoTexto.edit {
                            replace(0, length, it)
                                }
                            },
                        onSearch = {
                            onBusqueda(textoBuscado)
                            expanded = false
                        },
                        expanded = expanded,
                        onExpandedChange = { expanded = it },
                        placeholder = { Text("Buscar . . .") }
                    )
                },
                expanded = expanded,
                onExpandedChange = { expanded = it },
            ){
                // Display search results in a scrollable column
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    resultadosFiltrados.forEach { result ->
                        ListItem(
                            headlineContent = { Text(result.nombre) },
                            modifier = Modifier
                                .clickable {
                                    estadoTexto.edit { replace(0, length, result.nombre) }
                                    expanded = false
                                }
                                .fillMaxWidth()
                        )
                    }
                }
            }
        }
}