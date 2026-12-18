package io.yukkuric.hex_ae.casting.iotas

import appeng.api.stacks.AEKey
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import com.google.common.base.Supplier
import com.mojang.serialization.codecs.RecordCodecBuilder
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level

class BoundKeyIota(override val key: AEKey, override val dimension: ResourceKey<Level>, override val pos: BlockPos) :
    Iota(TYPE), IHasKey, IHasDimPos {
    override fun isTruthy(env: CastingEnvironment?) = true
    override fun hashCode() = keyHash xor dimPosHash
    override fun equals(other: Any?) = other is BoundKeyIota && keyEquals(other) && dimPosEquals(other)
    override fun toleratesOther(other: Iota?) = this == other
    override fun display() = Component.empty()
        .append(keyDisplay).append(dimPosDisplay)
        .withStyle(Style.EMPTY.withColor(TYPE.color()))

    object TYPE : IotaType<BoundKeyIota>(), Supplier<IotaType<out Iota?>?> {
        override fun get() = this
        override fun color() = CFG.ColorBoundKeyIota.toInt()
        override fun codec() = _mapCodec
        override fun streamCodec() = _streamCodec

        private val _streamCodec = StreamCodec.composite(
            AEKey.STREAM_CODEC, BoundKeyIota::key,
            ResourceKey.streamCodec(Registries.DIMENSION), BoundKeyIota::dimension,
            BlockPos.STREAM_CODEC, BoundKeyIota::pos,
            ::BoundKeyIota
        )
        private val _mapCodec = RecordCodecBuilder.mapCodec {
            it.group(
                AEKey.CODEC.fieldOf("key").forGetter(BoundKeyIota::key),
                ResourceKey.codec(Registries.DIMENSION).fieldOf("dim").forGetter(BoundKeyIota::dimension),
                BlockPos.CODEC.fieldOf("pos").forGetter(BoundKeyIota::pos),
            ).apply(it, ::BoundKeyIota)
        }

        override fun validate(iota: BoundKeyIota, level: ServerLevel): Boolean {
            return iota.getGrid(level) != null
        }
    }

    fun getCount(level: ServerLevel): Long {
        val grid = getGrid(level) ?: return 0L
        return grid.storageService.cachedInventory.get(key)
    }
}