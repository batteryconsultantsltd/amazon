package com.Sushefa7.Nugpiz.core.ui

fun formatNumber(value: Int): String {
    val digits = value.toString()
    if (digits.length <= 3) return digits
    val builder = StringBuilder()
    val offset = digits.length % 3
    digits.forEachIndexed { index, char ->
        if (index > 0 && (index - offset) % 3 == 0) builder.append(' ')
        builder.append(char)
    }
    return builder.toString()
}

fun formatMultiplier(value: Float): String {
    val whole = value.toInt()
    return if (value == whole.toFloat()) {
        whole.toString()
    } else {
        val scaled = Math.round(value * 100f)
        val fraction = scaled % 100
        if (fraction % 10 == 0) {
            whole.toString() + "." + (fraction / 10).toString()
        } else {
            whole.toString() + "." + fraction.toString().padStart(2, '0')
        }
    }
}
