package io.yukkuric.hex_ae.api.casting.iotas

import appeng.api.stacks.*
import io.yukkuric.hex_ae.casting.iotas.KeyIota
import net.minecraft.network.chat.Component
import net.minecraft.world.item.BlockItem

interface IHasKey {
    val key: AEKey
    val keyHash get() = key.hashCode()
    val keyDisplay get() = Component.empty().append("[").append(key.displayName).append("]")
    fun keyEquals(other: IHasKey) = key == other.key
    val asKeyIota get() = KeyIota(key)

    val isItem get() = key is AEItemKey
    val isBlock get() = key.let { it is AEItemKey && it.item is BlockItem }
    val isFluid get() = key is AEFluidKey
}