package io.yukkuric.hex_ae.ae.client

import appeng.api.client.AEKeyRenderHandler
import appeng.api.client.AEKeyRendering
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKeyType
import at.petrak.hexcasting.common.lib.HexItems
import com.mojang.blaze3d.vertex.PoseStack
import io.yukkuric.hex_ae.ae.key.MediaKey
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.world.level.Level

object MediaKeyDisplay : AEKeyRenderHandler<MediaKey> {
    val lazyIconKey by lazy { AEItemKey.of(HexItems.AMETHYST_DUST.get()) }
    val lazyItemRenderer by lazy { AEKeyRendering.get(AEKeyType.items()) as AEKeyRenderHandler<AEItemKey> }

    override fun drawInGui(client: Minecraft, gui: GuiGraphics, x: Int, y: Int, key: MediaKey) =
        lazyItemRenderer.drawInGui(client, gui, x, y, lazyIconKey)

    override fun drawOnBlockFace(
        ps: PoseStack, buffers: MultiBufferSource, key: MediaKey, scale: Float, light: Int, level: Level
    ) = lazyItemRenderer.drawOnBlockFace(ps, buffers, lazyIconKey, scale, light, level)

    override fun getDisplayName(key: MediaKey) = key.displayName

    fun registerSelf() {
        AEKeyRendering.register(MediaKey.TYPE, MediaKey.javaClass, this)
    }
}