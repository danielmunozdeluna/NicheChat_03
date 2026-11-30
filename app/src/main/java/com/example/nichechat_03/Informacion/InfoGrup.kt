package com.example.nichechat_03.Informacion

import com.example.nichechat_03.Interfaces.I_ElementoBuscable


data class InfoGrup(
    val identificador : String,
    override val nombre: String,
    val numParticipantes: Int
) : I_ElementoBuscable