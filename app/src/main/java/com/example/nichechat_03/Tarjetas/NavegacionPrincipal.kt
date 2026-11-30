package com.example.nichechat_03.Tarjetas

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.nichechat_03.Detalles.PantallaDetalleGrup
import com.example.nichechat_03.Detalles.PantallaDetalleUsu
import com.example.nichechat_03.Informacion.InfoGrup
import com.example.nichechat_03.Informacion.InfoTarjetaGrup
import com.example.nichechat_03.Informacion.InfoTarjetaUsu
import com.example.nichechat_03.Informacion.InfoUsu
import com.example.nichechat_03.Inicio.PantallaInicio


private const val INICIO = "inicio"
private const val DETALLE_USUARIO = "detalle_usuario"
private const val DETALLE_GRUPO = "detalle_grupo"
@Composable
fun NavegacionPrincipal() {
    val navController = rememberNavController()
    val listaUsuarios = remember {
        listOf(
            InfoUsu("IDU1","Manolo Garcia","manolo@nose.com"),
            InfoUsu("IDU2","Felipe PicoYpala","Felipe@nose.com"),
            InfoUsu("IDU3","Paco Garcia","paco@nose.com"),
            InfoUsu("IDU4","Marinero Lorca","Marinero@nose.com"),
            InfoUsu("IDU5","Marc Marquez","marc@nose.com"),
            InfoUsu("IDU6","Lazaro Martinez","lazaro@nose.com")
        )
    }
    val listaGrupos = remember {
        listOf(
            InfoGrup("IDG1", "Dragon Ball", 15),
            InfoGrup("IDG2", "No se que poner aqui", 42),
            InfoGrup("IDG3", "No se que poner aqui_2.0", 42),
            InfoGrup("IDG4", "Breakin bad", 15),
            InfoGrup("IDG5", "Escalada Free solo", 42),
            InfoGrup("IDG6", "Historia Egipto", 42)
        )
    }
    var tarjetaUsuario by remember {
        mutableStateOf(
            InfoTarjetaUsu(
                nombreTarjeta = "Usuarios Activos",
                usuariosDisponibles = listaUsuarios.size,
                descripcion = "Accede a tus contactos personales"
            )
        )
    }
    var tarjetaGrupo by remember {
        mutableStateOf(
            InfoTarjetaGrup(
                nombreTarjeta = "Grupos Online",
                gruposDisponibles = listaGrupos.size,
                descripcion = "Busca grupos, y conversa de tus temas favoritos"
            )
        )
    }
    var usuarioSeleccionado by remember { mutableStateOf<InfoTarjetaUsu?>(null) }
    var grupoSeleccionado by remember { mutableStateOf<InfoTarjetaGrup?>(null) }
    NavHost(
        navController=navController,
        startDestination = INICIO
    ){
        composable(INICIO){
            PantallaInicio(
                tarjetaUsuarios=tarjetaUsuario,
                tarjetaGrupos = tarjetaGrupo,
                onSeleccionarUSU = { usu->
                    usuarioSeleccionado= usu
                    navController.navigate(DETALLE_USUARIO)
                },
                onSeleccionarGRUP = {grup ->
                    grupoSeleccionado= grup
                    navController.navigate(DETALLE_GRUPO)
                }
            )
        }

        composable(DETALLE_USUARIO) {
            PantallaDetalleUsu(
                tarjetas = listaUsuarios,
                onVolver = { navController.popBackStack() }
            )
        }
        composable(DETALLE_GRUPO) {
            PantallaDetalleGrup(
                tarjetas = listaGrupos,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}