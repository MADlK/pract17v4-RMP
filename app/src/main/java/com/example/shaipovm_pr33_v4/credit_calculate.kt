package com.example.shaipovm_pr33_v4

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.SeekBar
import android.widget.Toast

class credit_calculate : AppCompatActivity() {
    lateinit var buttonback: ImageButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_credit_calculate)
        buttonback=findViewById<ImageButton>(R.id.backtoBank)
        val button=findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.calcbut)
        val seekBar=findViewById<SeekBar>(R.id.credit)


        button.setOnClickListener{
            val srokznach = findViewById<EditText>(R.id.srokin)
            val intent=Intent(this, calculate::class.java)
            if(srokznach.text.toString()!= "")
            {
                val value =seekBar.progress
                intent.putExtra("seek" , value)

                var srokstr = srokznach.text.toString()
                var srok = srokstr.toInt()
                intent.putExtra("srok" , srok)
                startActivity(intent)
            }
            else
            {
                Toast.makeText(this, "Срок не введен", Toast.LENGTH_SHORT).show()
            }


        }


        buttonback.setOnClickListener {
            val intent = Intent(this, Bank::class.java)
            startActivity(intent)
        }
    }
}