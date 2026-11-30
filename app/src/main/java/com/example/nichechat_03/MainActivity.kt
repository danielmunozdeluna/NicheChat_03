package com.example.nichechat_03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nichechat_03.Tarjetas.NavegacionPrincipal
import com.example.nichechat_03.ui.theme.NicheChat_03Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NicheChat_03Theme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()

                        .padding(
                            start = 16.dp,
                            top = 60.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        ),
                ){
                    NavegacionPrincipal()
                }
            }
        }
    }
}
