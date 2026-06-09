package com.example.travelpackinglist

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        val txtResults = findViewById<TextView>(R.id.txtResults)
        val btnDisplayAll = findViewById<Button>(R.id.btnDisplayAll)
        val btnQuantityTwo = findViewById<Button>(R.id.btnQuantityTwo)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Dispaly packing list
        btnDisplayAll.setOnClickListener {

            if (MainActivity.itemNames.isEmpty()){
                txtResults.text =
                    "No packing items have been added yet"
                return@setOnClickListener
            }

            var output = ""
            for (i in MainActivity.itemNames.indices) {
                output +=
                    "Item: ${MainActivity.itemNames[i]}\n"
                "Category: ${MainActivity.categories[i]}\n"
                "Quantity: ${MainActivity.quantities[i]}\n"
                "Comments: ${MainActivity.comments[i]}\n\n"
            }
            txtResults.text = output
        }

        btnQuantityTwo.setOnClickListener {
            var output = ""
            for (i in MainActivity.itemNames.indices) {
                if (MainActivity.quantities[i] >= 2) {
                    output += "${MainActivity.itemNames[i]}\n"
                }
            }

            if (output.isEmpty()) {
                txtResults.text =
                    "No items have a quantity of 2 or more."
            } else {

                txtResults.text = output
            }

            btnBack.setOnClickListener {
                finish()
            }

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}