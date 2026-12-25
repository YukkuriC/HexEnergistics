package io.yukkuric.hex_ae.forge

import appeng.api.AECapabilities
import io.yukkuric.hex_ae.ae.storage.MediaStorage
import io.yukkuric.hex_ae.api.HexAEXPlat
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel

object HexAEForgeXPlat : HexAEXPlat {
    override fun pickMediaMEStorage(level: ServerLevel, pos: BlockPos, side: Direction?): MediaStorage? {
        val cap = level.getCapability(AECapabilities.ME_STORAGE, pos, side)
        return cap as? MediaStorage
    }
}