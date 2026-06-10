package com.example.campsitecommander

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnDisplay: Button = findViewById(R.id.btnDisplay)
        val btnQuantity: Button = findViewById(R.id.btnQuantity)
        val btnBack: Button = findViewById(R.id.btnBack)
        val txtOutput: TextView = findViewById(R.id.txtOutput)

        btnDisplay.setOnClickListener {
            var output = ""
            if (MainActivity.itemNames.isEmpty()) {
                output = "No items found"
            } else {
                for (i in MainActivity.itemNames.indices) {
                    output += "Item: ${MainActivity.itemNames[i]}\n" +
                            "Category: ${MainActivity.categories[i]}\n" +
                            "Quantity: ${MainActivity.quantities[i]}\n" +
                            "Comment: ${MainActivity.comments[i]}\n\n"
                }
            }
            txtOutput.text = output
        }

        btnQuantity.setOnClickListener {
            var output = ""
            var found = false
            for (i in MainActivity.quantities.indices) {
                if (MainActivity.quantities[i] >= 2) {
                    output += "Item: ${MainActivity.itemNames[i]}\n" +
                            "Category: ${MainActivity.categories[i]}\n" +
                            "Quantity: ${MainActivity.quantities[i]}\n" +
                            "Comment: ${MainActivity.comments[i]}\n\n"
                    found = true
                }
            }
            txtOutput.text = if (found) output else "No items found with quantity 2 or more"
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
