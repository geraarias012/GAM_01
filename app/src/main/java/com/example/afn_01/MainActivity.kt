package com.example.afn_01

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

        //Para cargar o mostrar el diseño - LinearLayout
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Referencia al diseño: EditText de la edad
        //Referencia de button para verificar edad
        //Referencia del resultado
        val etAge = findViewById<EditText>(R.id.etAge)
        val btVer = findViewById<Button>(R.id.btVer)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btVer.setOnClickListener {
            val age = etAge.text.toString().toIntOrNull()
            if(age==null){
                tvResult.text="Ingrese una edad valida"
                Toast.makeText(this, "Ingrese una edad valida", Toast.LENGTH_LONG).show()
            } else if (age >= 18){
                tvResult.text="Usted SI puede votar"
                Toast.makeText(this, "Usted SI puede votar", Toast.LENGTH_LONG).show()

            } else {
                tvResult.text="usted NO puede votar"
                Toast.makeText(this, "Usted NO puede votar", Toast.LENGTH_LONG).show()

            }

        }

    }
}