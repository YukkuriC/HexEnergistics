package io.yukkuric.hex_ae.api.casting.iotas

import appeng.api.stacks.*
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.casting.iotas.KeyIota
import io.yukkuric.hex_ae.helpers.hoverShowItem
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Items

interface IHasKey {
    val key: AEKey
    val keyHash get() = key.hashCode()
    val keyDisplay: MutableComponent
        get() {
            val base = Component.empty().append("[").append(key.displayName).append("]")
            if (CFG.KeyIotaDisplayHoverItem) when (val k = key) {
                is AEItemKey -> base.hoverShowItem(k.toStack())
                is AEFluidKey -> {
                    val bucket = k.fluid.bucket
                    if (bucket != Items.AIR) base.hoverShowItem(bucket.defaultInstance)
                }
            }
            return base
        }

    fun keyEquals(other: IHasKey) = key == other.key
    val asKeyIota get() = KeyIota(key)

    val isItem get() = key is AEItemKey
    val isBlock get() = key.let { it is AEItemKey && it.item is BlockItem }
    val isFluid get() = key is AEFluidKey
}