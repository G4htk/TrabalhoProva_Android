package com.example.trabalho_prova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.trabalho_prova.ui.theme.Trabalho_provaTheme
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : ComponentActivity() {




        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.main_activity)


            val etLarguraA = findViewById<EditText>(R.id.etLarguraA)
            val etLarguraB = findViewById<EditText>(R.id.etLarguraB)
            val etAlturaA  = findViewById<EditText>(R.id.edAlturaA)
            val etAlturaB  = findViewById<EditText>(R.id.edAlturaB)
            val edPerimetro = findViewById<EditText>(R.id.edPerimetro)
            val edArea      = findViewById<EditText>(R.id.edArea)
            val btCalcular  = findViewById<Button>(R.id.btCalcular)


            val etTempo       = findViewById<EditText>(R.id.etTempo)
            val etMedia       = findViewById<EditText>(R.id.etMedia)
            val edCombustivel = findViewById<EditText>(R.id.edCombustivel)
            val edUtilizado   = findViewById<EditText>(R.id.edUtilizado)
            val btCombustivel = findViewById<Button>(R.id.btCombustivel)


            btCalcular.setOnClickListener {

                val larguraA = etLarguraA.text.toString().toDoubleOrNull()
                val larguraB = etLarguraB.text.toString().toDoubleOrNull()
                val alturaA  = etAlturaA.text.toString().toDoubleOrNull()
                val alturaB  = etAlturaB.text.toString().toDoubleOrNull()

                if (larguraA == null || alturaA == null) {
                    Toast.makeText(this, "Preencha ao menos Largura A e Altura A!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }


                val isQuadrado = (larguraB == null && alturaB == null)
                        || (larguraB == larguraA && alturaB == alturaA)

                val area: Double
                val perimetro: Double

                if (isQuadrado) {

                    val lado = larguraA
                    area      = lado * lado
                    perimetro = 4 * lado
                } else {

                    val base  = larguraA
                    val altura = alturaA
                    area      = base * altura
                    perimetro = 2 * (base + altura)
                }

                edArea.setText(String.format("%.2f", area))
                edPerimetro.setText(String.format("%.2f", perimetro))
            }


            btCombustivel.setOnClickListener {

                val tempo    = etTempo.text.toString().toDoubleOrNull()
                val velocidade = etMedia.text.toString().toDoubleOrNull()
                val mediaCombustivel = edCombustivel.text.toString().toDoubleOrNull()

                if (tempo == null || velocidade == null || mediaCombustivel == null) {
                    Toast.makeText(this, "Preencha todos os campos de combustível!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (mediaCombustivel == 0.0) {
                    Toast.makeText(this, "Média de combustível não pode ser zero!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }


                val distancia = tempo * velocidade


                val litrosUsados = distancia / mediaCombustivel

                edUtilizado.setText(String.format("%.2f", litrosUsados))
            }
        }
    }