package io.yukkuric.hex_ae.helpers

import appeng.api.networking.IGrid
import appeng.blockentity.networking.ControllerBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel

fun ServerLevel.getGridAt(pos: BlockPos): IGrid? {
    val controller = getBlockEntity(pos) as? ControllerBlockEntity ?: return null
    return controller.mainNode.grid
}
