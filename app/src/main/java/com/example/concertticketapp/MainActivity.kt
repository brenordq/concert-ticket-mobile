package com.example.concertticketapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

//Breanna Gonzalez
//12.1.26
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Link UI components
        val spnEvents: Spinner = findViewById(R.id.spnEvents)
        val etTicketCount: EditText = findViewById(R.id.etTicketCount)
        val btnCalculate: Button = findViewById(R.id.btnCalculate)
        val tvTotalCost: TextView = findViewById(R.id.tvTotalCost)

        btnCalculate.setOnClickListener {
            val ticketInput = etTicketCount.text.toString().trim()

            // Validate that the user entered a number
            if (ticketInput.isEmpty()) {
                Toast.makeText(this, "Please enter the number of tickets.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val numTickets = ticketInput.toIntOrNull()
            if (numTickets == null || numTickets <= 0) {
                Toast.makeText(this, "Please enter at least 1 ticket.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Get selected event name and determine ticket price
            val selectedEvent = spnEvents.selectedItem.toString()
            val pricePerTicket = when (spnEvents.selectedItemPosition) {
                0 -> 49.99 // Pop Music Festival
                1 -> 45.99 // Jazz Music Festival
                2 -> 42.99 // Country Music Festival
                else -> 0.0
            }

            // Calculate total and format as US currency
            val totalCost = numTickets * pricePerTicket
            val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)
            val formattedTotal = currencyFormat.format(totalCost)

            // Display result in the TextView
            tvTotalCost.text = "Total Cost for ${selectedEvent}: $formattedTotal"
        }
    }
}