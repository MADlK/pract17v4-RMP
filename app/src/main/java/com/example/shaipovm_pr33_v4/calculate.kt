package com.example.shaipovm_pr33_v4

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import kotlin.math.round

class calculate : AppCompatActivity() {
    lateinit var textpl:TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculate)
        var plata=0.0
        val value = intent.getIntExtra("seek",0)
        var text:TextView =  findViewById(R.id.creditvalue)
        text.text = "Сумма кредита: $value"
        val srokval = intent.getIntExtra("srok",0)
        var srok:TextView =  findViewById(R.id.srokcredita)
        srok.text = "срок кредита: $srokval"
        val but = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.but)
        textpl = findViewById<TextView>(R.id.platez)
        val stavka = 0.05 / srokval
        plata = value * (0.05 * Math.pow(1 + stavka, srokval.toDouble())) /
                (Math.pow(1 + stavka, srokval.toDouble()) - 1)
        plata = round(plata)
        textpl.text = "ежемесячный платеж: $plata"
        but.setOnClickListener{
            val intent= Intent(this, Bank::class.java)
            startActivity(intent)
        }
    }
}