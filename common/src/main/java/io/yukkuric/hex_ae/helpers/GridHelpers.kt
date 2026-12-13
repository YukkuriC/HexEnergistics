package io.yukkuric.hex_ae.helpers

import appeng.api.networking.IGrid
import appeng.api.networking.security.IActionSource
import appeng.blockentity.networking.ControllerBlockEntity
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import io.yukkuric.hex_ae.legacy.caster
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel

fun ServerLevel.getGridAt(pos: BlockPos): IGrid? {
    val controller = getBlockEntity(pos) as? ControllerBlockEntity ?: return null
    return controller.mainNode.grid
}

val CastingEnvironment.asAEActionSource get() = caster?.let { IActionSource.ofPlayer(it) } ?: IActionSource.empty()
