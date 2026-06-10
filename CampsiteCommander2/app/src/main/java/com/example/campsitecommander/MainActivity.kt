package com.example.campsitecommander

import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
// Parallel Arrays
private val itemNames = arrayOf(
    "Tent",
    "Marshmallow",
    "Flashlight"
)

private val categories = arrayOf(
    "Shelter",
    "Food",
    "Safety"
)

private val quantities = arrayOf(
    1,
    3,
    2
)

private val notes = arrayOf(
    "2 person tent",
    "Campfire snack",
    "Extra batteries included"
)

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    val txtTotalItems =
        findViewById<TextView>(R.id.txtTotalItems)

    val btnAddGear =
        findViewById<Button>(R.id.btnAddGear)

    val btnViewChecklist =
        findViewById<Button>(R.id.btnViewChecklist)

    val totalItems =
        calculateTotalItems()

    txtTotalItems.text =
        "Total Items Packed: $totalItems"

    btnAddGear.setOnClickListener {

        Toast.makeText(
            this,
            "Add Gear Selected",
            Toast.LENGTH_SHORT
        ).show()
    }

    btnViewChecklist.setOnClickListener {

        val intent =
            Intent(
                this,
                DetailActivity::class.java
            )

        startActivity(intent)
    }
}

private fun calculateTotalItems(): Int {

    var total = 0

    for(quantity in quantities)
    {
        total += quantity
    }

    return total
}


}package com.example.campsitecommander

import android.os.Bundle

import android.widget.Button

import android.widget.TextView

import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private val itemNames = arrayOf(
        "Tent",
        "Marshmallow",
        "Flashlight"
    )

    private val categories = arrayOf(
        "Shelter",
        "Food",
        "Safety"
    )

    private val quantities = arrayOf(
        1,
        3,
        2
    )

    private val notes = arrayOf(
        "2 person tent",
        "Campfire snack",
        "Extra batteries included"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val txtChecklist =
            findViewById<TextView>(R.id.txtChecklist)

        val btnBackToBase =
            findViewById<Button>(R.id.btnBackToBase)

        var displayText = ""

        for(i in itemNames.indices)
        {
            displayText +=
                "Item: " + itemNames[i] +
                        "\nCategory: " + categories[i] +
                        "\nQuantity: " + quantities[i] +
                        "\nNotes: " + notes[i] +
                        "\n\n"
        }

        txtChecklist.text = displayText

        btnBackToBase.setOnClickListener {
            finish()
        }
    }


}
