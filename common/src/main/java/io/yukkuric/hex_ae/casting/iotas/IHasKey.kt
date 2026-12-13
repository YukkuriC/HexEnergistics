package io.yukkuric.hex_ae.casting.iotas

import appeng.api.stacks.*
import net.minecraft.network.chat.Component

sealed interface IHasKey {
    val key: AEKey
    val keyHash get() = key.hashCode()
    val keyDisplay get() = Component.empty().append("[").append(key.displayName).append("]")
    fun keyEquals(other: IHasKey) = key == other.key

    val isItem get() = key is AEItemKey
    val isFluid get() = key is AEFluidKey
}