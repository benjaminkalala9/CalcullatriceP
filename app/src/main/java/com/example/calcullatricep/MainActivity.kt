package com.example.calcullatricep // <--- VÉRIFIEZ CECI

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.toInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.text.toDoubleOrNull

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            androidx.compose.material3.MaterialTheme {
                androidx.compose.material3.Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SimpleCalculatorForm(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
fun SimpleCalculatorForm(modifier: Modifier = Modifier) {
    // --- VARIABLES ---
    var textNumber1 by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf("") }
    var textNumber2 by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf("") }
    var resultText by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf("") } // Vide par défaut

    // --- LOGIQUE ---
    fun calculate(operator: String) {
        val n1 = textNumber1.toDoubleOrNull()
        val n2 = textNumber2.toDoubleOrNull()

        if (n1 != null && n2 != null) {
            val res = when (operator) {
                "+" -> n1 + n2
                "-" -> n1 - n2
                "×" -> n1 * n2
                "÷" -> if (n2 != 0.0) n1 / n2 else java.lang.Double.NaN
                else -> 0.0
            }
            resultText = if (res.isNaN()) "Erreur" else if (res % 1.0 == 0.0) res.toInt().toString() else res.toString()
        } else {
            resultText = "Erreur"
        }
    }

    // --- INTERFACE ---
    androidx.compose.foundation.layout.Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Top
    ) {
        // Titre
        androidx.compose.material3.Text(
            text = "Calculatrice OP",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.material3.MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        // CHAMPS 1
        androidx.compose.material3.OutlinedTextField(
            value = textNumber1,
            onValueChange = { textNumber1 = it },
            label = { androidx.compose.material3.Text("Nombre 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))

        // CHAMPS 2
        androidx.compose.material3.OutlinedTextField(
            value = textNumber2,
            onValueChange = { textNumber2 = it },
            label = { androidx.compose.material3.Text("Nombre 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(25.dp))

        androidx.compose.material3.Text("Opérations", fontSize = 14.sp, color = Color.Gray)

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(10.dp))

        // Boutons
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.foundation.layout.Column(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)) {
                OperationButton(symbol = "+", color = Color(0xFF4CAF50)) { calculate("+") }
                OperationButton(symbol = "×", color = Color(0xFFFFC107)) { calculate("×") }
            }
            androidx.compose.foundation.layout.Column(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)) {
                OperationButton(symbol = "-", color = Color(0xFF2196F3)) { calculate("-") }
                OperationButton(symbol = "÷", color = Color(0xFFFF5722)) { calculate("÷") }
            }
        }

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(30.dp))

        // --- CHAMP RÉSULTAT (IDENTIQUE AUX AUTRES) ---
        androidx.compose.material3.OutlinedTextField(
            value = resultText,
            onValueChange = { }, // On ne fait rien quand on tape, c'est lecture seule
            label = { androidx.compose.material3.Text("Résultat") }, // L'étiquette "Résultat"
            readOnly = true, // Empêche le clavier de s'ouvrir
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            textStyle = TextStyle(
                 // Un peu plus grand que les inputs normaux
                fontWeight = FontWeight.Bold,
                color = Color.Black // Texte bien noir
            ),
            colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                // Optionnel : change la couleur du cadre pour le distinguer un peu
                focusedBorderColor = androidx.compose.material3.MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
            )
        )
    }
}

// Composant Bouton
@androidx.compose.runtime.Composable
fun OperationButton(symbol: String, color: Color, onClick: () -> Unit) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = Modifier.size(75.dp),
        shape = androidx.compose.material3.MaterialTheme.shapes.medium,
        colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = color),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
    ) {
        Text(
            text = symbol,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@androidx.compose.runtime.Composable
fun CalculatorPreview() {
    androidx.compose.material3.MaterialTheme {
        SimpleCalculatorForm()
    }
}