package com.example.projet2kotlinlayoute.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.projet2kotlinlayoute.R
import com.example.projet2kotlinlayoute.models.Croissant

class RecyclerProduitAdapter(
    private val Croissant: List<Croissant>
) : RecyclerView.Adapter<RecyclerProduitAdapter.ProduitViewHolder>() {

    class ProduitViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.nomPatisserie)
        val description: TextView = view.findViewById(R.id.descriptionPatisserie)
        val prix: TextView = view.findViewById(R.id.prixPatisserie)
        val image: ImageView = view.findViewById(R.id.imagePatisserie)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduitViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vroissant, parent, false)
        return ProduitViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProduitViewHolder, position: Int) {
        val produit = Croissant[position]

        holder.nom.text = produit.nom
        holder.description.text = produit.description
        holder.prix.text = "${produit.prix} DH"
        holder.image.setImageResource(produit.image)
    }

    override fun getItemCount(): Int = Croissant.size
}
