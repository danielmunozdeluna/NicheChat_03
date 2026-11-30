package com.example.nichechat_03.Informacion

import com.example.nichechat_03.Interfaces.I_ElementoBuscable

data class InfoUsu(
    val identificador : String,
    override val nombre: String,
    val correo: String
) : I_ElementoBuscable