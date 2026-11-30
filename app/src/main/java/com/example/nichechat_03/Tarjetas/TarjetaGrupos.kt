package com.example.nichechat_03.Tarjetas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nichechat_03.Informacion.InfoTarjetaGrup

@Composable

fun  TarjetaGrupos (
    infoTarjeta: InfoTarjetaGrup,
    onVerDetalles:()-> Unit,
    modifier: Modifier =Modifier
){
    Card(
        modifier=modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
    ) {
        Column(modifier=Modifier.padding(16.dp)) {
            Text(
                text= infoTarjeta.nombreTarjeta,
                style=MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Nombre: ${infoTarjeta.nombreTarjeta} ")
            Text(text = "Disponibles: ${infoTarjeta.gruposDisponibles} ")
            Text(text = "Descripcion: ${infoTarjeta.descripcion}")
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onVerDetalles,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver grupos")
            }
        }
    }
}