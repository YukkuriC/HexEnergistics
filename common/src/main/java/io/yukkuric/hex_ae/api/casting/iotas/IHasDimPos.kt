package io.yukkuric.hex_ae.api.casting.iotas

import appeng.api.networking.IGrid
import io.yukkuric.hex_ae.api.casting.mishaps.MishapInvalidGrid
import io.yukkuric.hex_ae.casting.iotas.BoundPosIota
import io.yukkuric.hex_ae.helpers.getGridAt
import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level

interface IHasDimPos {
    val dimension: ResourceKey<Level>
    val pos: BlockPos
    val dimPosHash get() = dimension.hashCode() xor pos.hashCode()
    val dimPosDisplay get() = Component.literal("(${dimension.location().path} - ${pos.x},${pos.y},${pos.z})")
    fun dimPosEquals(other: IHasDimPos) = dimension == other.dimension && pos == other.pos
    val asBoundPosIota get() = BoundPosIota(dimension, pos)

    fun getGrid(level: ServerLevel): IGrid? {
        val targetLevel = level.server.getLevel(dimension) ?: return null
        return targetLevel.getGridAt(pos)
    }

    fun getGridNonNull(level: ServerLevel, reverseIdx: Int) =
        getGrid(level) ?: throw MishapInvalidGrid(this, reverseIdx)
}