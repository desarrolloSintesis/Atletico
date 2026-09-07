package com.example.atletico

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Entradas
        val txtMetros = findViewById<EditText>(R.id.txtMetros)
        val txthh = findViewById<EditText>(R.id.txtHH)
        val txtmm = findViewById<EditText>(R.id.txtmm)
        val txtss = findViewById<EditText>(R.id.txtss)
        val txtcc = findViewById<EditText>(R.id.txtcc)

        // Salida y Botón
        val txvVelKH = findViewById<TextView>(R.id.txvVelKH)
        val btnCalculoVel = findViewById<Button>(R.id.btnCalculaVel)

        // Clic cálculo
        btnCalculoVel.setOnClickListener {
            // Metros acepta decimales (ej. 1.2)
            val metros = txtMetros.text.toString().toDoubleOrNull() ?: 0.0

            // Tiempos leídos estricta y únicamente como enteros (Int)
            val hh = txthh.text.toString().toIntOrNull() ?: 0
            val mm = txtmm.text.toString().toIntOrNull() ?: 0
            val ss = txtss.text.toString().toIntOrNull() ?: 0
            val cc = txtcc.text.toString().toIntOrNull() ?: 0

            // Validación de rangos permitidos (0 a 59 para mm y ss)
                /*if (mm > 60) {
                    mensaje("Los minutos no pueden ser mayores a 59")
                    txtmm.requestFocus()
                    txtmm.selectAll()
                    return@setOnClickListener
                if (ss > 60) {
                    mensaje("Los segundos no pueden ser mayores a 59")
                    txtss.requestFocus()
                    txtss.selectAll()
                    return@setOnClickListener
                }
            }*/

            //calculo horas
            val totalHoras = horasRec(hh, mm, ss, cc)

            // Condición
            if (totalHoras > 0.0 && metros > 0.0) {
                val kilometros = kilometrosRec(metros)
                val velocidad = kilometros / totalHoras

                val resultadoTexto = "Velocidad: %.2f km/h".format(velocidad)
                txvVelKH.text = resultadoTexto
                mensaje(resultadoTexto)
            } else {
                val errorMsg = "Ingresa metros y tiempo válidos"
                txvVelKH.text = errorMsg
                mensaje(errorMsg)
            }
        }
    }
    fun mensaje(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
    }

    fun horasRec(hh: Int, mm: Int, ss: Int, cc: Int): Double {
        val horasBase = hh.toDouble()
        val minutosEnHoras = mm.toDouble() / 60.0
        val segundosEnHoras = ss.toDouble() / 3600.0
        // Con 3 dígitos (milésimas de segundo): 3,600 * 1000 = 3,600,000
        val centesimasEnHoras = cc.toDouble() / 3600000.0

        return horasBase + minutosEnHoras + segundosEnHoras + centesimasEnHoras
    }

    fun kilometrosRec(metros: Double): Double {
        return metros / 1000.0
    }
}