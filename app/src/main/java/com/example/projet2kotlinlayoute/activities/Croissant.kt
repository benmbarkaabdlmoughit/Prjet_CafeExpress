
package com.example.projet2kotlinlayoute.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projet2kotlinlayoute.R
import com.example.projet2kotlinlayoute.adapters.RecyclerProduitAdapter
import com.example.projet2kotlinlayoute.models.Croissant

class Croissant : AppCompatActivity() {

    private lateinit var recyclerPatisseries: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menucroissant)

        recyclerPatisseries = findViewById(R.id.recyclerPatisseries)

        val Croissant = listOf(
            Croissant("Croissant", "Croissant au beurre", 6.0, R.drawable.images__2_),
            Croissant("Pain au chocolat", "Pâtisserie chocolatée", 8.0, R.drawable.images__2_),
            Croissant("Croissant nature", "Croissant au beurre", 6.0, R.drawable.images__2_),
            Croissant("Croissant chocolat", "Croissant fourré au chocolat", 8.0, R.drawable.images__2_),
            Croissant("Croissant amande", "Croissant aux amandes", 10.0, R.drawable.images__2_),
            Croissant("Croissant fromage", "Croissant au fromage", 9.0, R.drawable.images__2_),
            Croissant("Croissant jambon", "Croissant au jambon", 12.0, R.drawable.images__2_),
            Croissant("Croissant pistache", "Croissant à la pistache", 12.0, R.drawable.images__2_)
        )

        recyclerPatisseries.layoutManager = LinearLayoutManager(this)
        recyclerPatisseries.adapter = RecyclerProduitAdapter(Croissant)
    }
}
