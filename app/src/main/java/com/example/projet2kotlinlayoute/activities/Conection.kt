
package com.example.projet2kotlinlayoute.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.projet2kotlinlayoute.R
import com.example.projet2kotlinlayoute.activities.PersonnalisationtousmenuActivity

class Conection : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.connexion)

        val editnom: EditText = findViewById(R.id.ednom)
        val edipass: EditText = findViewById(R.id.edpassword)
        val btnconect: Button = findViewById(R.id.conecte)

        btnconect.setOnClickListener {

            val nom = editnom.text.toString().trim()
            val modpass = edipass.text.toString()

            if (nom.isEmpty()) {
                editnom.error = "Nom obligatoire"
                editnom.requestFocus()
                return@setOnClickListener
            }

            if (modpass.isEmpty()) {
                edipass.error = "Mot de passe obligatoire"
                edipass.requestFocus()
                return@setOnClickListener
            }

            if (nom == "Admi" && modpass == "1234") {

                Toast.makeText(
                    this,
                    "Bienvenue $nom",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(
                    this,
                    PersonnalisationtousmenuActivity::class.java
                )
                startActivity(intent)

            } else {
                Toast.makeText(
                    this,
                    "Nom ou mot de passe incorrect",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
