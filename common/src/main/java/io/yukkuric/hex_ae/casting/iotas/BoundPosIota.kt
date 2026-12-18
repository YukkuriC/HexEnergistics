package io.yukkuric.hex_ae.casting.iotas

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import com.google.common.base.Supplier
import com.mojang.serialization.codecs.RecordCodecBuilder
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.Registries
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.chat.Style
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level

class BoundPosIota(override val dimension: ResourceKey<Level>, override val pos: BlockPos) :
    Iota(TYPE), IHasDimPos {
    override fun isTruthy(env: CastingEnvironment?) = true
    override fun hashCode() = dimPosHash
    override fun equals(other: Any?) = other is BoundPosIota && dimPosEquals(other)
    override fun toleratesOther(other: Iota?) = this == other
    override fun display() = dimPosDisplay
        .withStyle(Style.EMPTY.withColor(TYPE.color()))

    object TYPE : IotaType<BoundPosIota>(), Supplier<IotaType<out Iota?>?> {
        override fun get() = this
        override fun color() = CFG.ColorBoundPosIota.toInt()
        override fun codec() = _mapCodec
        override fun streamCodec() = _streamCodec

        private val _streamCodec =
            StreamCodec.composite<RegistryFriendlyByteBuf, BoundPosIota, ResourceKey<Level>, BlockPos>(
                ResourceKey.streamCodec(Registries.DIMENSION), BoundPosIota::dimension,
                BlockPos.STREAM_CODEC, BoundPosIota::pos,
                ::BoundPosIota
            )
        private val _mapCodec = RecordCodecBuilder.mapCodec {
            it.group(
                ResourceKey.codec(Registries.DIMENSION).fieldOf("dim").forGetter(BoundPosIota::dimension),
                BlockPos.CODEC.fieldOf("pos").forGetter(BoundPosIota::pos),
            ).apply(it, ::BoundPosIota)
        }

        override fun validate(iota: BoundPosIota, level: ServerLevel): Boolean {
            return iota.getGrid(level) != null
        }
    }
}