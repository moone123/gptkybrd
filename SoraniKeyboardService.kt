package com.kurdkey.keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputConnection
import android.view.inputmethod.InputMethodManager
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView

class SoraniKeyboardService : InputMethodService() {
    private var english = false
    private var symbols = false
    private val bg = Color.rgb(224, 229, 237)
    private val key = Color.WHITE
    private val accent = Color.rgb(64, 91, 145)

    override fun onCreateInputView(): View = buildKeyboard()

    private fun buildKeyboard(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(4), dp(5), dp(4), dp(5))
            setBackgroundColor(bg)
        }
        row(root, listOf("▦", "←", "→", "☺", "⚙"), 40) { value ->
            when (value) {
                "←" -> sendKey(KeyEvent.KEYCODE_DPAD_LEFT)
                "→" -> sendKey(KeyEvent.KEYCODE_DPAD_RIGHT)
                "☺" -> type("😀")
                "▦" -> pasteFromClipboard()
                "⚙" -> (getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager).showInputMethodPicker()
            }
        }
        row(root, listOf("1","2","3","4","5","6","7","8","9","0"), 44) { type(it) }
        val letters = if (symbols) listOf(
            listOf("!","@","#","$","%","&","*","(",")"),
            listOf("-","+","=","/",":",";","'", "\""),
            listOf("؟","،",".","…","_","\\")
        ) else if (english) listOf(
            listOf("q","w","e","r","t","y","u","i","o","p"),
            listOf("a","s","d","f","g","h","j","k","l"),
            listOf("z","x","c","v","b","n","m")
        ) else listOf(
            listOf("ق","و","ە","ر","ت","ی","ئ","ح","ۆ","پ"),
            listOf("ا","س","د","ف","گ","ه","ژ","ک","ل"),
            listOf("ز","خ","ج","ڤ","ب","ن","م","چ")
        )
        letters.forEachIndexed { index, values ->
            val items = if (index == 2) listOf("⇧") + values + listOf("⌫") else values
            row(root, items, 49) { v ->
                when (v) {
                    "⌫" -> currentInputConnection?.deleteSurroundingText(1, 0)
                    "⇧" -> Unit
                    else -> type(v)
                }
            }
        }
        val bottom = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
        root.addView(bottom, LinearLayout.LayoutParams(-1, dp(52)))
        addKey(bottom, if (english) "کوردی" else "EN", 1.2f, accent) {
            english = !english; symbols = false; setInputView(buildKeyboard())
        }
        addKey(bottom, "؟123", 1f, accent) { symbols = !symbols; setInputView(buildKeyboard()) }
        addKey(bottom, ",", .65f, key) { type(",") }
        addKey(bottom, "فەزای بۆش", 3.2f, key) { type(" ") }
        addKey(bottom, ".", .65f, key) { type(".") }
        addKey(bottom, "↵", 1.15f, accent) { sendKey(KeyEvent.KEYCODE_ENTER) }
        return root
    }

    private fun row(parent: LinearLayout, values: List<String>, height: Int, action: (String) -> Unit) {
        val line = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
        parent.addView(line, LinearLayout.LayoutParams(-1, dp(height)).apply { bottomMargin = dp(5) })
        values.forEach { value ->
            val color = if (value == "⌫" || value == "⇧") accent else key
            addKey(line, value, 1f, color) { action(value) }
        }
    }

    private fun addKey(parent: LinearLayout, label: String, weight: Float, color: Int, click: () -> Unit) {
        val tv = TextView(this).apply {
            text = label
            textSize = if (label.length > 4) 13f else 20f
            typeface = Typeface.DEFAULT
            gravity = Gravity.CENTER
            setTextColor(if (color == accent) Color.WHITE else Color.rgb(35, 40, 50))
            setBackgroundColor(color)
            isClickable = true
            isFocusable = true
            setOnClickListener { click() }
        }
        parent.addView(tv, LinearLayout.LayoutParams(0, -1, weight).apply {
            setMargins(dp(2), dp(1), dp(2), dp(1))
        })
    }

    private fun type(value: String) { currentInputConnection?.commitText(value, 1) }
    private fun sendKey(code: Int) { currentInputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, code)); currentInputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, code)) }
    private fun pasteFromClipboard() {
        val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip: ClipData? = cm.primaryClip
        if (clip != null && clip.itemCount > 0) currentInputConnection?.commitText(clip.getItemAt(0).coerceToText(this), 1)
    }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
}
