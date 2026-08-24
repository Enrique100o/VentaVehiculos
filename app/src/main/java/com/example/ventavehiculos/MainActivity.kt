package com.example.ventavehiculos

import android.media.MediaPlayer
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ventavehiculos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        // SONIDO CARRO 1
        binding.btnCarro1.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.sonido_carro)
            sonido.start()
        }

        // SONIDO CARRO 2
        binding.btnCarro2.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.sonido_carro)
            sonido.start()
        }

        // SONIDO MOTO 1
        binding.btnMoto1.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.sonido_moto)
            sonido.start()
        }

        // SONIDO MOTO 2
        binding.btnMoto2.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.sonido_moto)
            sonido.start()
        }

        // SONIDO MOTO 3
        binding.btnMoto3.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.sonido_moto)
            sonido.start()
        }
    }
}