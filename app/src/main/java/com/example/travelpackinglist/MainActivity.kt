package com.example.travelpackinglist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    companion object {
        val itemNames = ArrayList<String>()
        val categories = ArrayList<String>()
        val quantities = ArrayList<Int>()
        val comments = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComment = findViewById<EditText>(R.id.edtComment)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnView = findViewById<Button>(R.id.btnView)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnAdd.setOnClickListener {

            val item = edtItem.text.toString().trim()
            val category = edtCategory.text.toString().trim()
            val quantityText = edtQuantity.text.toString().trim()
            val comment = edtComment.text.toString().trim()

            //Error Handling
            if (item.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter an item name",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (category.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter a category",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (quantityText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter a quantity",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            val quantity = quantityText.toIntOrNull()
            if (quantity == null || quantity <= 0) {
                Toast.makeText(
                    this,
                    "Quantity must be greater than 0",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Add data to arrays
            btnAdd.setOnClickListener {

                itemNames.add("Passport")
                categories.add("Documents")
                quantities.add(1)
                comments.add("Don't forget this!")


                Toast.makeText(
                    this,
                    "Item Added",
                    Toast.LENGTH_SHORT
                ).show()
            }

            btnView.setOnClickListener {
                startActivity(
                    Intent(this, SecondActivity::class.java)
                )
            }

            btnExit.setOnClickListener {
                finishAffinity()
            }

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}