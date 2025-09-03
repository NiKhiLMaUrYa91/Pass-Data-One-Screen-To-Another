package com.example.passdataonescreentoanother

import android.annotation.SuppressLint
import android.content.Intent
import android.media.AudioMetadata
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {


    @SuppressLint("UnsafeIntentLaunch")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val btnOrder=findViewById<Button>(R.id.button2)

        val text1=findViewById<TextView>(R.id.eT1)
        val text2=findViewById<TextView>(R.id.eT2)
        val text3=findViewById<TextView>(R.id.eT3)
        val text4=findViewById<TextView>(R.id.eT4)

        btnOrder.setOnClickListener {
            val text1=text1.text.toString()
            val text2=text2.text.toString()
            val text3=text3.text.toString()
            val text4=text4.text.toString()

            val intent = Intent(this, Order::class.java)
            intent.putExtra("name",text1)
            intent.putExtra("order1",text2)
            intent.putExtra("order2",text3)
            intent.putExtra("order3",text4)
            startActivity(intent)


        }

    }
}

