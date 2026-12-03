package com.example.projet2kotlinlayoute.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.projet2kotlinlayoute.models.Produit
import com.example.projet2kotlinlayoute.ProduitAdapter
import com.example.projet2kotlinlayoute.R
import com.example.projet2kotlinlayoute.activities.personaliserchoisiedeCafe
import com.example.projet2kotlinlayoute.activities.Croissant


class PersonnalisationtousmenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.personnaliser)

        val listView : ListView = findViewById(R.id.listViewpersonaliser)

        val produit = listOf<Produit>(
            Produit("Cafe", R.drawable.cafe_creme),
            Produit("The", R.drawable.images__1_),
            Produit("Croissant", R.drawable.images__2_)
        )

        val adapter = ProduitAdapter(this, produit)

        listView.adapter = adapter

        listView.setOnItemClickListener{ parent , vue , position, id ->
            when(position){
                0 -> {
                    val intent = Intent(this, personaliserchoisiedeCafe::class.java)


                    startActivity(intent)
                }
                1 -> {
                    val intent = Intent(this, personaliserchoisiedeCafe::class.java)


                    startActivity(intent)
                }
                2 -> {
                    val intent = Intent(this,Croissant::class.java)


                    startActivity(intent)
                }

            }
        }
    }

}