package com.example.s72460_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.CompoundButton
import android.widget.SeekBar // Import needed for SeekBar listener
import com.example.s72460_lab3_task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShoutMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        // Initialize the text size based on the default SeekBar progress
        binding.txtGreeting.textSize = binding.seekTextSize.progress.coerceAtLeast(12).toFloat()
    }

    private fun setupListeners() {
        // ... (Existing edtName listener)
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }
        })

        // ... (Existing switchEnable listener)
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        // ... (Existing checkShout listener)
        binding.checkShout.setOnCheckedChangeListener { _: CompoundButton, isChecked: Boolean ->
            isShoutMode = isChecked
            if (isShoutMode) {
                binding.txtGreeting.text = binding.txtGreeting.text.toString().uppercase()
            } else {
                updateGreeting()
            }
        }

        // --- Seekbar Listener Implementation ---
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // Read the current SeekBar value (progress)
                val size: Float = if (progress < 12) {
                    // If the progress value is less than 12, set the text size to 12sp (minimum size).
                    12f
                } else {
                    // Otherwise, convert the progress value into a float and use it as the text size.
                    progress.toFloat()
                }

                // Apply the computed size to the greeting TextView.
                binding.txtGreeting.textSize = size
            }

            // onStartTrackingTouch is required by the interface, but left empty.
            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // No action needed
            }

            // onStopTrackingTouch is required by the interface, but left empty.
            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // No action needed
            }
        })
        // --- End Seekbar Listener Implementation ---
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        var greetingText = ""

        if (isGreetingEnabled && currentName.isNotEmpty()) {
            greetingText = "Hello, $currentName!"
        } else if (isGreetingEnabled && currentName.isEmpty()) {
            greetingText = "Please type your name."
        } else {
            greetingText = ""
        }

        // Apply Shout Mode logic when setting the text
        if (isShoutMode) {
            binding.txtGreeting.text = greetingText.uppercase()
        } else {
            binding.txtGreeting.text = greetingText
        }
    }
}