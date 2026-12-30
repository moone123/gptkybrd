package com.kurdappdev.kurdkey

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class SoraniKeyboardService : InputMethodService() {
    private val rows = listOf(
        listOf("١", "٢", "٣", "٤", "٥", "٦", "٧", "٨", "٩", "٠"),
        listOf("ق", "و", "ە", "ر", "ت", "ی", "ئ", "ح", "ۆ", "پ"),
        listOf("ا", "س", "د", "ف", "گ", "ه", "ژ", "ک", "ل"),
        listOf("ز", "خ", "ج", "ڤ", "ب", "ن", "م", "،", "؟")
    )

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 8, 4, 8)
        }
        rows.forEach { letters ->
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            letters.forEach { letter ->
                row.addView(Button(this).apply {
                    text = letter
                    textSize = 19f
                    isAllCaps = false
                    setPadding(0, 4, 0, 4)
                    setOnClickListener { currentInputConnection?.commitText(letter, 1) }
                    layoutParams = LinearLayout.LayoutParams(0, 52, 1f).apply { setMargins(2, 2, 2, 2) }
                })
            }
            root.addView(row)
        }
        val bottom = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        bottom.addView(Button(this).apply {
            text = "⌫"
            setOnClickListener { currentInputConnection?.deleteSurroundingText(1, 0) }
            layoutParams = LinearLayout.LayoutParams(0, 52, 1f)
        })
        bottom.addView(Button(this).apply {
            text = "فەسڵە"
            setOnClickListener { currentInputConnection?.commitText(" ", 1) }
            layoutParams = LinearLayout.LayoutParams(0, 52, 2f)
        })
        bottom.addView(Button(this).apply {
            text = "↵"
            setOnClickListener { currentInputConnection?.commitText("\n", 1) }
            layoutParams = LinearLayout.LayoutParams(0, 52, 1f)
        })
        root.addView(bottom)
        return root
    }
}
