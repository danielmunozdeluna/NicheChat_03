package com.example.nichechat_03.Inicio

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nichechat_03.Informacion.InfoTarjetaGrup
import com.example.nichechat_03.Informacion.InfoTarjetaUsu
import com.example.nichechat_03.Tarjetas.TarjetaGrupos
import com.example.nichechat_03.Tarjetas.TarjetaUsuarioPersonal
import com.example.nichechat_03.Tarjetas.TarjetaUsuarios

@Composable
fun PantallaInicio(
    tarjetaUsuarios : InfoTarjetaUsu,
    tarjetaGrupos: InfoTarjetaGrup,
    onSeleccionarUSU: (InfoTarjetaUsu)->Unit,
    onSeleccionarGRUP: (InfoTarjetaGrup) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize().padding(15.dp)
    ) {
//        Text(
//            text = "--Aquí irá el usuario personal y el perfil--",
//            style = MaterialTheme.typography.headlineMedium
//        )
        TarjetaUsuarioPersonal()
        Spacer(modifier = Modifier.height(10.dp))
        TarjetaUsuarios(
            infoTarjeta = tarjetaUsuarios,
            onVerDetalles = {
                onSeleccionarUSU(tarjetaUsuarios)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TarjetaGrupos(
            infoTarjeta = tarjetaGrupos,
            onVerDetalles = {
                onSeleccionarGRUP(tarjetaGrupos)
            }
        )
    }
}