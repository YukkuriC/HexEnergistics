package io.yukkuric.hex_ae.api

import io.yukkuric.hex_ae.ae.storage.MediaStorage
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel

interface HexAEXPlat {
    fun pickMediaMEStorage(level: ServerLevel, pos: BlockPos, side: Direction?): MediaStorage?
}