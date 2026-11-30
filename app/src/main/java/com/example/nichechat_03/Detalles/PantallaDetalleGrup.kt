package com.example.nichechat_03.Detalles
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nichechat_03.Buscador.Buscador
import com.example.nichechat_03.Informacion.InfoGrup


@Composable
fun PantallaDetalleGrup(
    tarjetas: List<InfoGrup>,
    onVolver:()-> Unit
){
    val estadoTexto = remember { TextFieldState() }
    val textoBuscado = estadoTexto.text.toString()
    val tarjetasFiltradas= tarjetas.filter {
        it.nombre.contains(
            textoBuscado,
            ignoreCase = true
        )
    }
    Column(
        modifier = Modifier
            .fillMaxSize().padding(20.dp)
    ) {

        Buscador(
            estadoTexto=estadoTexto,
            onBusqueda = {texto->
                println("Buscando usuario $texto")
            },
            buscarResultados = tarjetas
            )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "--GRUPOS DISPONIBLES--",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(20.dp))
        LazyColumn(
            modifier = Modifier
                .weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ){
            items(tarjetasFiltradas){tarjeta->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = tarjeta.identificador,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = "Nombre: ${tarjeta.nombre}")
                        Text(text = "Participantes:${tarjeta.numParticipantes}")
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al inicio")
        }
    }
}