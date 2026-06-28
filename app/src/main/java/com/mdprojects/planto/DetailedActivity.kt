package com.mdprojects.planto

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat


class DetailedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed)

        supportActionBar?.hide()
        window.statusBarColor = ContextCompat.getColor(this, R.color.teal_700)

        val back = findViewById<ImageView>(R.id.backNTN)
        back.setOnClickListener{
            val intent = Intent(this, second::class.java)
            startActivity(intent)
        }

        val plant = intent.getParcelableExtra<plant>("plant")
        if (plant != null){
            val DetailImage = findViewById<ImageView>(R.id.detailImage)
            val DetailText = findViewById<TextView>(R.id.detailText)
            val plantDiscreption = findViewById<TextView>(R.id.plantDiscreption)

            DetailText.text = plant.name
            plantDiscreption.text = plant.customText
            DetailImage.setImageResource(plant.image)

        }
    }
}