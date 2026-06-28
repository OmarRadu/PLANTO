package com.mdprojects.planto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PlantAdaptor(private var plantList: ArrayList<plant>)
    : RecyclerView.Adapter<PlantAdaptor.PlantViewHolder>() {
        var onItemClick : ((plant) -> Unit)? = null

    class PlantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val PlantImage: ImageView = itemView.findViewById(R.id.PlantImage)
        val PlnatName: TextView = itemView.findViewById(R.id.PlantText) }

    fun setFilteredList(plantList: ArrayList<plant>) {
        this.plantList = plantList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.plant_item, parent, false)
        return PlantViewHolder(view)
    }

    override fun getItemCount(): Int {
        return plantList.size
    }

    override fun onBindViewHolder(holder: PlantViewHolder, position: Int) {
        val plant = plantList[position]
        holder.PlantImage.setImageResource(plant.image)
        holder.PlnatName.text = plant.name

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(plant)
        }
    }
}