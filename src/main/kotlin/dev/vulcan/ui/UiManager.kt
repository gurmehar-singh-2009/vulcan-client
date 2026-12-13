package dev.vulcan.ui

import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.PoseStack
import dev.vulcan.ui.hud.components.Element
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.GameRenderer

object UiManager {

    val hudElements: ArrayList<Element> = ArrayList<Element>()

    fun renderHud(stack: PoseStack, delta: Double) {
        // Get the Minecraft instance.
        val client = Minecraft.getInstance()

        // Don't render over the F3 debug screen!
        if (client.options.renderDebug) return

        // Clear the hud elements list.
        hudElements.clear()

        // Get the player and renderer object.
        // Return silently (for now...) if either are null.
        val player = client.player ?: return
        val renderer = client.gameRenderer ?: return

        RenderSystem.setShader { GameRenderer.getPositionColorShader() }
        RenderSystem.enableBlend()
        RenderSystem.defaultBlendFunc()
        RenderSystem.enableDepthTest()
        RenderSystem.disableCull()

        for (uiElm in hudElements) {
            uiElm.render(stack)
        }
    }
}