package com.appdev_rallos_lab11

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var tilRedChannel: TextInputLayout
    private lateinit var editTextRedChannel: EditText
    private lateinit var tilGreenChannel: TextInputLayout
    private lateinit var editTextGreenChannel: EditText
    private lateinit var tilBlueChannel: TextInputLayout
    private lateinit var editTextBlueChannel: EditText
    private lateinit var buttonMixColors: Button
    private lateinit var viewColorDisplay: View
    private lateinit var textViewError: TextView
    private lateinit var hexNumberResultTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        tilRedChannel = findViewById(R.id.tilRedChannel)
        editTextRedChannel = findViewById(R.id.editTextRedChannel)
        tilGreenChannel = findViewById(R.id.tilGreenChannel)
        editTextGreenChannel = findViewById(R.id.editTextGreenChannel)
        tilBlueChannel = findViewById(R.id.tilBlueChannel)
        editTextBlueChannel = findViewById(R.id.editTextBlueChannel)
        buttonMixColors = findViewById(R.id.buttonMixColors)
        viewColorDisplay = findViewById(R.id.viewColorDisplay)
        textViewError = findViewById(R.id.textViewError)
        hexNumberResultTextView = findViewById(R.id.HexNumberResult)
    }

    private fun setupClickListeners() {
        buttonMixColors.setOnClickListener {
            processColorInputs()
        }
    }

    private fun processColorInputs() {
        clearErrors()

        val redInput = editTextRedChannel.text.toString().uppercase()
        val greenInput = editTextGreenChannel.text.toString().uppercase()
        val blueInput = editTextBlueChannel.text.toString().uppercase()

        var hasError = false
        if (!isValidHexChannel(redInput)) {
            tilRedChannel.error = getString(R.string.error_hex_channel)
            hasError = true
        }
        if (!isValidHexChannel(greenInput)) {
            tilGreenChannel.error = getString(R.string.error_hex_channel)
            hasError = true
        }
        if (!isValidHexChannel(blueInput)) {
            tilBlueChannel.error = getString(R.string.error_hex_channel)
            hasError = true
        }

        if (hasError) {
            resetColorDisplay()
            return
        }


        val hexColorString = "#$redInput$greenInput$blueInput"
        try {

            val colorInt = hexColorString.toColorInt()

            viewColorDisplay.setBackgroundColor(colorInt)
            textViewError.visibility = View.GONE

            hexNumberResultTextView.text = hexColorString
            hexNumberResultTextView.visibility = View.VISIBLE

        } catch (_: IllegalArgumentException) {

            textViewError.text = getString(R.string.error_invalid_color_format)
            textViewError.visibility = View.VISIBLE
            resetColorDisplay()
        }
    }

    private fun clearErrors() {
        tilRedChannel.error = null
        tilGreenChannel.error = null
        tilBlueChannel.error = null
        textViewError.visibility = View.GONE
        hexNumberResultTextView.visibility = View.GONE
        hexNumberResultTextView.text = ""
    }


    fun isValidHexChannel(input: String): Boolean {

        return input.length == 2 && input.all { it.isDigit() || it in 'A'..'F' }
    }

    private fun resetColorDisplay() {

        val defaultColor = ContextCompat.getColor(this, R.color.default_display_color)
        viewColorDisplay.setBackgroundColor(defaultColor)


        hexNumberResultTextView.visibility = View.GONE
        hexNumberResultTextView.text = ""
    }
}
