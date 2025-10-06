package com.example.szamkitalalojatek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.szamkitalalojatek.ui.theme.SzamkitalaloJatekTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamkitalaloJatekTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Szamkitalalo(modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun Szamkitalalo(modifier: Modifier = Modifier) {
    var szam by remember { mutableStateOf((0..100).random()) }
    var tipp by remember { mutableIntStateOf(value = 0) }
    var eletek by remember { mutableIntStateOf(5) }
    var jatekVege by remember { mutableStateOf(false) }
    var tippvegleges by remember { mutableIntStateOf(value = tipp) }
    var sziv by remember { mutableStateOf("") }




    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(text = "Számkitaláló játék🔢")
        
        Text(text = "Életek: " + eletek)
        Text(text = "Tipped: " + tipp)

        if (tippvegleges != 0) {
            if (tippvegleges > szam) {
                Text(text = "Kisebb számra gondoltam!")
            } else if (tippvegleges < szam) {
                Text(text = "Nagyobb számra gondoltam!")
            } else if (tippvegleges == szam) {
                Text(text = "Gratulálok, eltaláltad a számot!")
                jatekVege = true
            }
        }

        Button(onClick = {
            tippvegleges = tipp
            if (tippvegleges != szam) {
                eletek--
            }
        }, enabled = eletek != 0 && tippvegleges != szam) {
            Text(text = "Tipp")
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    tipp++
                }, enabled = tipp < 100
            ) {
                Text(text = "+")
            }

            Button(
                onClick = {
                    tipp--
                }, enabled = tipp > 0
            ) {
                Text(text = "-")
            }
        }

        if (eletek == 0) {
            Text(text = "Elfogytak az életeid,vesztettél!")
            jatekVege = true
        }

        Button(
            onClick = {
                szam = (0..100).random()
                eletek = 5
            }
        ) {
            Text(text = "Újrakezdés")
        }
    }

}