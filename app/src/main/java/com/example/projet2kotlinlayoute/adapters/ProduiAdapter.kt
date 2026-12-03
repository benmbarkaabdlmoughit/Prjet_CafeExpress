package com.example.projet2kotlinlayoute

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.projet2kotlinlayoute.models.Produit
import com.example.projet2kotlinlayoute.R


class ProduitAdapter(
    private val context : Context,
    private val produit : List<Produit>
) : BaseAdapter(){

    override fun getCount() : Int {
        return produit.size
    }
    override fun getItem(position : Int) : Any {
        return produit[position]
    }

    override fun getItemId(position : Int) : Long{
        return position.toLong()
    }

    private class ViewHolder(vue : View){
        val nom : TextView = vue.findViewById(R.id.Nomprodui)
        val image : ImageView = vue.findViewById(R.id.Imageprodui)
    }

    override fun getView(
        position : Int,
        convertView : View?,
        parent : ViewGroup
    ): View {

        val vue : View
        val Holder : ViewHolder

        if(convertView == null){

            vue = LayoutInflater.from(context)
                .inflate(R.layout.item_personaliser_xml,parent,false)

            Holder = ViewHolder(vue)
            vue.tag = Holder
        }else{

            vue = convertView
            Holder = vue.tag as ViewHolder
        }

        val produi = produit[position]

        Holder.nom.text = produi.Nom
        Holder.image.setImageResource(produi.image)

        return vue
    }
}