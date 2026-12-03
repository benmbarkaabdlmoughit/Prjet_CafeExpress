package com.example.projet2kotlinlayoute.activities

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.projet2kotlinlayoute.R

class PersonnalisationCafeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personnalisationcafe)
        val textrecapNom : TextView = findViewById(R.id.Nomcafe)
        val imagerecap : ImageView = findViewById(R.id.Image)



        val rgtaille : RadioGroup = findViewById(R.id.radiotaill)
        val rgquentite : RadioGroup = findViewById(R.id.qtitedesucre)
        val btnAjouteraupanier : Button = findViewById(R.id.Ajouteraupanier)
        val prixtotale : TextView = findViewById(R.id.afichprix)

        btnAjouteraupanier.setOnClickListener {
            val idtaile = rgtaille.checkedRadioButtonId
            val taille = when(idtaile){
                R.id.Small -> "Small"
                R.id.Medium -> "Medium"
                R.id.Large -> "Large"
                else -> "Aucun"
            }

            val prix = when(idtaile){
                R.id.Small -> 10
                R.id.Medium ->15
                R.id.Large ->20
                else -> 0
            }

            val idqtitesucre = rgquentite.checkedRadioButtonId
            val sucre = when(idqtitesucre){
                R.id.Sans -> "Sans"
                R.id.Normal -> "Normal"
                R.id.Beaucoup -> "Beaucoup"
                else -> "Aucun"
            }

            val prixsucree = when(idqtitesucre){
                R.id.Sans -> 1
                R.id.Normal ->2
                R.id.Beaucoup ->3
                else -> 0
            }

            val prixtotal = prixsucree + prix
            prixtotale.text = "Prix : $prixtotal"

            Toast.makeText(this,"$taille,$sucre", Toast.LENGTH_LONG).show()
        }





        val nom = intent.getStringExtra("nom")
        val image = intent.getIntExtra("image" ,0)

        val layoutOptions  = findViewById<LinearLayout>(R.id.layoutOptionsSpecifiques)

        when(nom){
            "Espresso" -> {
                layoutInflater.inflate(
                    R.layout.options_espresso,
                    layoutOptions,
                    true
                )
            }

            "Cappuccino" -> {
                layoutInflater.inflate(
                    R.layout.options_cappuccino,
                    layoutOptions,
                    true
                )
            }

            "Mocha" -> {
                layoutInflater.inflate(
                    R.layout.options_mocha,
                    layoutOptions,
                    true
                )
            }
            "Americano" -> {
                layoutInflater.inflate(
                    R.layout.options_americano,
                    layoutOptions,
                    true
                )
            }
            "Cafe glace" -> {
                layoutInflater.inflate(
                    R.layout.options_glace,
                    layoutOptions,
                    true
                )
            }
            "Cofe latte" -> {
                layoutInflater.inflate(
                    R.layout.options_latte,
                    layoutOptions,
                    true
                )
            }
            "Cafe Creme" -> {
                layoutInflater.inflate(
                    R.layout.option_cafecreme,
                    layoutOptions,
                    true
                )
            }

        }


        textrecapNom.text = nom
        imagerecap.setImageResource(image)



    }
}