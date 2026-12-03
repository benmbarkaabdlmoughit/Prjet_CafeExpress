package com.example.projet2kotlinlayoute.adapters
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.projet2kotlinlayoute.models.Cofee
import com.example.projet2kotlinlayoute.R

class CafeAdapter(
    private val context: Context,
    private val cafes: List<Cofee>
) : BaseAdapter() {

    private class ViewHolder(vue: View) {
        val imagCafe: ImageView = vue.findViewById(R.id.imgCafe)
        val txtNom: TextView = vue.findViewById(R.id.txtNom)
        val txtPrix: TextView = vue.findViewById(R.id.txtPrix)
    }


    override fun getCount(): Int = cafes.size

    override fun getItem(position: Int): Any = cafes[position]

    override fun getItemId(position: Int): Long =
        position.toLong()

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View {

        val vue: View
        val holder: ViewHolder

        if (convertView == null) {
            vue = LayoutInflater.from(context)
                .inflate(R.layout.item_cafe, parent, false)


            holder = ViewHolder(vue)
            vue.tag = holder

        } else {
            vue = convertView
            holder = vue.tag as ViewHolder
        }


        val cafe = cafes[position]

        holder.imagCafe.setImageResource(cafe.Image)
        holder.txtNom.text = cafe.Nom
        holder.txtPrix.text = "${cafe.Prix} DH"

        return vue

    }
}