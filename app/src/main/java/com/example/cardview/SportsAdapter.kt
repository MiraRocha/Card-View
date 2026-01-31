package com.example.cardview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

// 1º- criar o adaptador stport
// 2º- passar a lista no construtor principal
// 3º- Estender a classe RecyclerView.Adapter<>
// 4º- criar uma classe interna do tipo view holder que se estende apartir da view holder e em seguida
// 5º- criar uma inner class

class SportsAdapter( val sportsList: ArrayList<SportModel>) : RecyclerView.Adapter<SportsAdapter.MyViewHolder>() {

    //inner é uma palvara-chave usada para declarar uma classe interna.
    //as classes internas podem acessar os membros, inclusive as propriedades e os métodos da classe externa,
    //neste caso o sport adapter


    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        var sportsImg: ImageView
        var sportsName: TextView


        init {
            sportsImg = itemView.findViewById(R.id.imageview)
            sportsName = itemView.findViewById(R.id.textView)

            // Handling the click events on cardviews
            itemView.setOnClickListener() {
                Toast.makeText(itemView.context, "You Clicked: ${sportsList[adapterPosition].sportName}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        // Create and return a new ViewHolder Instance for each item
        val v = LayoutInflater.from(parent.context).inflate(
            // ID do recurso do arquivo de layout a ser inflado, e esse é o nosso layout personalizado que criamos anteriormente
            R.layout.card_item_layout,
            // É a visualização principal à qual a visualização inflada será anexada (é a propria RV)
            parent,
            // False indica que a exibição inflada não deve ser anexada imediatamente à exibição do pai
            false)
        return MyViewHolder(v)

    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        // Bind data to views based on the item at the specified position
        holder.sportsImg.setImageResource(sportsList[position].sportImg)
        holder.sportsName.text = sportsList[position].sportName

    }

    override fun getItemCount(): Int {
        // Returns the total number of items in the dataset
        return sportsList.size
    }


}