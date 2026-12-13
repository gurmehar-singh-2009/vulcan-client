package dev.vulcan.ui.hud

import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.DefaultVertexFormat
import com.mojang.blaze3d.vertex.Tesselator
import com.mojang.blaze3d.vertex.VertexFormat
import dev.vulcan.ui.util.Color
import dev.vulcan.ui.util.ColorFormat
import dev.vulcan.ui.util.Vec2
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext
import net.minecraft.client.renderer.GameRenderer
import kotlin.math.PI

import kotlin.math.cos
import kotlin.math.sin

class HudUiUtil {
    lateinit var ctx: WorldRenderContext

    /**
     * Renders a rectangle on the screen. (2D).
     *
     * @param pos - the position of the rectangle (top-left).
     * @param dimensions - the dimensions of the rectangle (length, width).
     * @param color - the color of the rectangle.
     */
    fun drawRect(pos: Vec2, dimensions: Vec2, color: Color<ColorFormat>) {
        val m = ctx.matrixStack() ?: return
        val cam = ctx.camera()?.position ?: return

        m.pushPose()

        // Offset the matrix position.
        m.translate(pos.x - cam.x, pos.y - cam.y, cam.z + 1.01)
        val ma = m.last().pose()

        val t = Tesselator.getInstance()
        val buf = t.builder
        buf.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR)

        buf.vertex(ma, 0f, 0f, 0f).color(color.asInt()).endVertex()
        buf.vertex(ma, 0f, 1f, 0f).color(color.asInt()).endVertex()
        buf.vertex(ma, 1f, 0f, 0f).color(color.asInt()).endVertex()
        buf.vertex(ma, 1f, 1f, 0f).color(color.asInt()).endVertex()

        t.end()
        m.popPose()
    }

    fun drawPolygon(origin: Vec2, positions: List<Vec2>, color: Color<ColorFormat>) {
        val m = ctx.matrixStack() ?: return
        val cam = ctx.camera()?.position ?: return
        origin ?: return

        m.pushPose()

        // Offset the matrix position.
        m.translate(origin.x - cam.x, origin.y - cam.y, cam.z + 1.01)
        val ma = m.last().pose()

        val t = Tesselator.getInstance()
        val buf = t.builder
        buf.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR)
        
        for (pos in positions) {
            val len = positions.size

            for (step in 0..2 * len) {
                val angle = step * PI / len
                val x = ((pos.x - origin.x) + cos(angle)).toFloat()
                val y = ((pos.y - origin.y) + sin(angle)).toFloat()

                buf.vertex(ma, x, y, 0f).endVertex()
            }
        }

        t.end()
        m.popPose()
    }
}