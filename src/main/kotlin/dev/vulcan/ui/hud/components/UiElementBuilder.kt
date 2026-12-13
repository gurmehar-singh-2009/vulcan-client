package dev.vulcan.ui.hud.components

import com.mojang.blaze3d.vertex.PoseStack

object UiElementBuilder {
    /**
     * Initializes a new UI element.
     *
     * @param element - the UI element type to initialize.
     * @param label - the label associated with the UI element.
     */
    fun newUiElm(element: Element, label: String) {
    }
}

data class HPadding(val left: Int = 0, val right: Int = 0)
data class VPadding(val top: Int = 0, val bottom: Int = 0)

abstract class Element {
    abstract val width: Int
    abstract val height: Int

    abstract val hPadding: HPadding
    abstract val vPadding: VPadding

    abstract fun render(stack: PoseStack)
}