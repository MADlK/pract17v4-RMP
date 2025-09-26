package com.example.shaipovm_pr33_v4

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import kotlin.toString


class Bank : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bank)
        var name = "madik"
        val pass = "17"
        val namein = findViewById<EditText>(R.id.namein)
        val passin = findViewById<EditText>(R.id.passin)
        val button=findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.Login)

        fun reg()
        {
            if(namein.text.toString() == name && passin.text.toString() == pass)
            {
                val intent=Intent(this, credit_calculate::class.java)
                startActivity(intent)
            }
            else
            {
                Toast.makeText(this, "Неправильный логин или пароль", Toast.LENGTH_SHORT).show()
            }
        }


        button.setOnClickListener{

           reg()

        }
    }

}