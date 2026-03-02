package com.example.currencyconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    lateinit var etAmount: EditText
    lateinit var spFrom: Spinner
    lateinit var spTo: Spinner
    lateinit var btnConvert: Button
    lateinit var btnSwap: Button
    lateinit var tvResult: TextView

    val currencyRates = mapOf(
        "USD" to 1.0,
        "INR" to 83.0,
        "EUR" to 0.92,
        "GBP" to 0.78,
        "AUD" to 1.52,
        "CAD" to 1.35,
        "RUB" to 91.0,
        "JPY" to 150.0
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAmount = findViewById(R.id.etAmount)
        spFrom = findViewById(R.id.spFrom)
        spTo = findViewById(R.id.spTo)
        btnConvert = findViewById(R.id.btnConvert)
        btnSwap = findViewById(R.id.btnSwap)
        tvResult = findViewById(R.id.tvResult)

        val currencies = currencyRates.keys.toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, currencies)

        spFrom.adapter = adapter
        spTo.adapter = adapter

        btnSwap.setOnClickListener {
            val fromPosition = spFrom.selectedItemPosition
            val toPosition = spTo.selectedItemPosition
            spFrom.setSelection(toPosition)
            spTo.setSelection(fromPosition)
        }

        btnConvert.setOnClickListener {

            val amountText = etAmount.text.toString()

            if (amountText.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountText.toDouble()
            val fromCurrency = spFrom.selectedItem.toString()
            val toCurrency = spTo.selectedItem.toString()

            val usdAmount = amount / currencyRates[fromCurrency]!!
            val convertedAmount = usdAmount * currencyRates[toCurrency]!!

            tvResult.text = "Result: %.2f $toCurrency".format(convertedAmount)
        }
    }
}