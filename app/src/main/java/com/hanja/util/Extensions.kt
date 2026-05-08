// app/src/main/java/com/hanja/util/Extensions.kt

package com.hanja.util

import android.content.Context
import android.widget.Toast

fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

fun String.capitalizeFirstLetter(): String {
    return this.replaceFirstChar { it.uppercase() }
}

fun List<String>.toCommaSeparatedString(): String {
    return this.joinToString(", ")
}