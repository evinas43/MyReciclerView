package com.example.myreciclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.FigtherdetailsBinding

class FigtherDetails : AppCompatActivity() {

    private lateinit var binding: FigtherdetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = FigtherdetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val superhero = intent.getStringExtra("SUPERHERO")
        val realName = intent.getStringExtra("REAL_NAME")
        val publisher = intent.getStringExtra("PUBLISHER")
        val photo = intent.getStringExtra("PHOTO")

        // Usamos binding 👇
        binding.tvName.text = superhero
        binding.tvCompleteName.text = realName
        binding.tvLink.text = publisher

        Glide.with(this)
            .load(photo)
            .into(binding.ivHero)


        binding.goBack.setOnClickListener {
            finish()
        }
    }
}
