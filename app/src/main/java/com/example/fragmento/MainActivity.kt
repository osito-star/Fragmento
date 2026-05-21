package com.example.fragmento

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

//Alumno: Galicia López Alejandro
//Grupo: 2809
class MainActivity : AppCompatActivity() {
    private lateinit var lista: ListView

    private val animales = arrayOf(
        "Gato",
        "Perro",
        "Vaca"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lista = findViewById(R.id.listaAnimales)

        val adaptador = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            animales
        )

        lista.adapter = adaptador

        lista.setOnItemClickListener { _, _, position, _ ->

            val fragment: Fragment = when(position){

                0 -> GatoFragmento()

                1 -> PerroFragmento()

                2 -> VacaFragmento()

                else -> GatoFragmento()
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.contenedorFragment, fragment)
                .commit()
        }
    }
}