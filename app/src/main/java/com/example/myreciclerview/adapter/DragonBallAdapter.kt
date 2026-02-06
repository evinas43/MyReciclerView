package com.example.myreciclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.Character
import  com.example.myreciclerview.R

//Adjuntem una lambda expressió per poder adjuntar la funció per cada item
class DragonBallAdapter(private val DragonballList:List<Character>, private val onClickListener:(Character)->Unit):RecyclerView.Adapter<DBCharacterViewHolder>() {
    //Retornarà un ViewHolder per cada item de la llista superHeroList
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DBCharacterViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        //Li assignem el layout definit específicament per cada element
        return DBCharacterViewHolder(layoutInflater.inflate(R.layout.item_superhero,parent,false))
    }

    //Per cada item el que farà és cridar el mètode render
    override fun onBindViewHolder(holder: DBCharacterViewHolder, position: Int) {
        val item = DragonballList[position]

        //Cridem el mètode definit al ViewHolder
        holder.render(item,onClickListener)
    }

    override fun getItemCount(): Int = DragonballList.size

}