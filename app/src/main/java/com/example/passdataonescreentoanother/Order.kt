package com.example.passdataonescreentoanother

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.TextView


import androidx.appcompat.app.AppCompatActivity


class Order : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_order)
        val name=findViewById<TextView>(R.id.name)
        val order1=findViewById<TextView>(R.id.order1)
        val order2=findViewById<TextView>(R.id.order2)
        val order3=findViewById<TextView>(R.id.order3)

        val intent= intent
        val names=intent.getStringExtra("name")
        val orders1=intent.getStringExtra("order1")
        val orders2=intent.getStringExtra("order2")
        val orders3=intent.getStringExtra("order3")

        name.text="Name : $names"
        order1.text="order1 : $orders1"
        order2.text="order2 : $orders2"
        order3.text="order3 : $orders3"


    }
}