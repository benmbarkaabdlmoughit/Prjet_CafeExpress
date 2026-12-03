package com.example.projet2kotlinlayoute.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

import com.example.projet2kotlinlayoute.adapters.CafeAdapter
import com.example.projet2kotlinlayoute.models.Cofee
import com.example.projet2kotlinlayoute.R

class personaliserchoisiedeCafe : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.personaliserchoisitypedecafe)

        val listeView = findViewById<ListView>(R.id.listeViewcafe)

        val cafes = listOf(
            Cofee("Espresso", 15.0, R.drawable._1_espresso_single_double_18_aed___22_aed),
            Cofee("Cappuccino", 20.0, R.drawable.how_to_make_cappuccinos_766116_hero_01_a754d567739b4ee0b209305138ecb996),
            Cofee("Mocha", 25.0, R.drawable.qshilil4tkyqhrj4mghaw3pd_sfm2harhjwswqnjyrpwkzerf4iodwu0hydmrsa4yrhoptstgztrq775lnuddkhyhm6oqlhhngkjpepxzjgotghiyrgkl0igbhpowlcvr_3rb2g94aghmjmldznoizxylx8x0j1zodyflqlritc),
            Cofee("Cafe Creme", 20.0, R.drawable.cafe_creme),
            Cofee("Americano", 17.0, R.drawable.images__3_),
            Cofee("Cafe glace", 30.0, R.drawable.images__4_),
            Cofee("Cofe latte", 25.0, R.drawable._6891bea698d4d2c46687b37e07cd1b3d)
        )

        val adapter = CafeAdapter(this, cafes)
        listeView.adapter = adapter

        listeView.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(
                this,
                PersonnalisationCafeActivity::class.java
            )

            intent.putExtra("nom", cafes[position].Nom)
            intent.putExtra("image", cafes[position].Image)

            startActivity(intent)
        }
    }
}
