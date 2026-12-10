
package com.example.gestionstock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Accueil()
            }
        }
    }
}

@Composable
fun Accueil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Gestion Stock & Péremptions Pro",
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(onClick = {}) {
            Text("Gérer le stock")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {}) {
            Text("Produits")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {}) {
            Text("Dates de péremption")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {}) {
            Text("Alertes")
        }
    }
}
