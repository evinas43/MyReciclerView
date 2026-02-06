package com.example.myreciclerview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myreciclerview.adapter.DragonBallAdapter
import com.example.myreciclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }
    //Mètode encaregat de inflar el recyclerview amb els elements de la llista i el layout de item específic
    fun initRecyclerView()
    {
        binding.recyclerSuperHero.layoutManager=LinearLayoutManager(this)
        binding.recyclerSuperHero.adapter=DragonBallAdapter(FigtherProvider.superHeroList, { superHero -> onItemSelected(superHero)})

    }
    //Creem la funció lambda que ens servirà per assignar a cada item del recyclerView una funció específica.
    fun onItemSelected(DbCharacter: Character)
    {
        val intent = Intent(this, FigtherDetails::class.java)

        intent.putExtra("SUPERHERO", DbCharacter.superhero)
        intent.putExtra("REAL_NAME", DbCharacter.realName)
        intent.putExtra("PUBLISHER", DbCharacter.publisher)
        intent.putExtra("PHOTO", DbCharacter.photo)

        startActivity(intent)
    }
}