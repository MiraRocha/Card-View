package com.example.cardview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1- RecycleView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        // é uma configuração comum para uma lista vertical de itens em uma recycle view (LinearLayoutManager.VERTICAL)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // 2- Data Source : List of SportsModels Objects
        var sportsList : ArrayList<SportModel> = ArrayList()

        val sport1 = SportModel(R.drawable.football, "Football")
        val sport2 = SportModel(R.drawable.basketball, "Basketball")
        val sport3 = SportModel(R.drawable.ping, "Ping Pong")
        val sport4 = SportModel(R.drawable.tennis, "Tennis")
        val sport5 = SportModel(R.drawable.volley, "Volley")

        sportsList.add(sport1)
        sportsList.add(sport2)
        sportsList.add(sport3)
        sportsList.add(sport4)
        sportsList.add(sport5)

        // 3- Adapter
        val adapter = SportsAdapter(sportsList)
        recyclerView.adapter = adapter








    }
}