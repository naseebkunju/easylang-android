package com.linguafloat.ai

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Registered Android IME starter.
 * This is intentionally a minimal keyboard shell; the full multilingual layout
 * and Manglish/Arabic Harakat engines will be added in later phases.
 */
class LinguaFloatKeyboardService : InputMethodService() {
    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 12, 12, 12)
            setBackgroundColor(0xFF171927.toInt())
        }

        val title = TextView(this).apply {
            text = "LinguaFloat AI Keyboard · Starter"
            textSize = 16f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(4, 8, 4, 12)
        }
        root.addView(title)

        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Hello", "മലയാളം", "العَرَبِيَّةُ").forEach { label ->
            row.addView(Button(this).apply {
                text = label
                setOnClickListener {
                    currentInputConnection?.commitText(label, 1)
                }
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        root.addView(row)

        root.addView(Button(this).apply {
            text = "Insert sample text"
            setOnClickListener {
                val connection: InputConnection? = currentInputConnection
                connection?.commitText("Hello from LinguaFloat AI", 1)
            }
        })
        return root
    }
}
