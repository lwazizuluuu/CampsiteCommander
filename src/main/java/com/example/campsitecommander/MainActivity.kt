package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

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
        val edtComments = findViewById<EditText>(R.id.edtComments)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnView = findViewById<Button>(R.id.btnView)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        btnAdd.setOnClickListener {
            val itemName = edtItem.text.toString()
            val category = edtCategory.text.toString()
            val quantityStr = edtQuantity.text.toString()
            val comment = edtComments.text.toString()

            if (itemName.isEmpty() || category.isEmpty() || quantityStr.isEmpty() || comment.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
                Log.e("INPUT_ERROR", "Empty fields detected")
            } else {
                try {
                    val quantity = quantityStr.toInt()
                    itemNames.add(itemName)
                    categories.add(category)
                    quantities.add(quantity)
                    comments.add(comment)

                    Toast.makeText(
                        this,
                        "Item added successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    Log.d("PACKING_APP", "Item added: $itemName")

                    val totalItemsPacked = itemNames.size
                    txtTotal.text = "Total Items Packed: $totalItemsPacked"

                    edtItem.text.clear()
                    edtCategory.text.clear()
                    edtQuantity.text.clear()
                    edtComments.text.clear()

                } catch (e: NumberFormatException) {
                    Toast.makeText(
                        this,
                        "Quantity must be a number",
                        Toast.LENGTH_SHORT
                    ).show()
                    Log.e("INPUT_ERROR", "Invalid quantity")
                }
            }
        }

        btnView.setOnClickListener {
            val intent = Intent(this, DetailedViewActivity::class.java)
            startActivity(intent)
        }
    }
}
