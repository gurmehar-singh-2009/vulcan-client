package dev.vulcan.ui.util

enum class ColorFormat {
    Hex, Rgb, Rgba
}

class Color<T: ColorFormat> {
    fun asInt(): Int {
        return 0
    }
}