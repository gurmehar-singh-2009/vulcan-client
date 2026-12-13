package dev.vulcan

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback
import net.minecraft.resources.ResourceLocation
import org.slf4j.LoggerFactory

object Vulcan : ClientModInitializer {
	const val MOD_ID: String = "vulcan"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitializeClient() {
		LOGGER.info("Vulcan client loaded!")

		HudRenderCallback.EVENT.register { stack, delta ->

		}
	}

	fun id(path: String): ResourceLocation
		= ResourceLocation(MOD_ID, path)
}
