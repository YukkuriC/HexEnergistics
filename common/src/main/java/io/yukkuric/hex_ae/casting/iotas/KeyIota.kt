package io.yukkuric.hex_ae.casting.iotas

import appeng.api.stacks.AEKey
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import com.google.common.base.Supplier
import com.mojang.serialization.codecs.RecordCodecBuilder
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import net.minecraft.network.chat.Style
import net.minecraft.network.codec.StreamCodec

class KeyIota(override val key: AEKey) : Iota(TYPE), IHasKey {
    override fun isTruthy(env: CastingEnvironment?) = true
    override fun hashCode() = keyHash
    override fun equals(other: Any?) = other is KeyIota && keyEquals(other)
    override fun toleratesOther(other: Iota?) = this == other
    override fun display() = keyDisplay
        .withStyle(Style.EMPTY.withColor(TYPE.color()))

    object TYPE : IotaType<KeyIota>(), Supplier<IotaType<out Iota?>?> {
        override fun get() = this
        override fun color() = CFG.ColorKeyIota.toInt()
        override fun codec() = _mapCodec
        override fun streamCodec() = _streamCodec

        private val _streamCodec = StreamCodec.composite(
            AEKey.STREAM_CODEC, KeyIota::key,
            ::KeyIota
        )
        private val _mapCodec = RecordCodecBuilder.mapCodec {
            it.group(
                AEKey.CODEC.fieldOf("key").forGetter(KeyIota::key),
            ).apply(it, ::KeyIota)
        }
    }
}