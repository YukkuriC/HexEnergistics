package io.yukkuric.hex_ae.api.fake

import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType

class MovableBlockEntity : BlockEntity(BlockEntityType.BEACON, MovablePos(), Blocks.BEACON.defaultBlockState()) {
    fun moveTo(pos: BlockPos) = also {
        (worldPosition as MovablePos).move(pos)
    }

    class MovablePos : BlockPos.MutableBlockPos() {
        override fun immutable() = this
    }
}