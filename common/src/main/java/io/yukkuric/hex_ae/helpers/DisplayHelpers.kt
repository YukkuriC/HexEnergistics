package io.yukkuric.hex_ae.helpers

import at.petrak.hexcasting.api.casting.iota.Iota
import net.minecraft.core.BlockPos
import net.minecraft.network.chat.*
import net.minecraft.world.item.ItemStack

val Any?.asTextPart
    get() = when (this) {
        is Component, String -> this
        is BlockPos -> "($x, $y, $z)"
        is Iota -> display()
        else -> "$this"
    }

fun MutableComponent.hoverShowItem(item: ItemStack) =
    withStyle(Style.EMPTY.withHoverEvent(HoverEvent(HoverEvent.Action.SHOW_ITEM, HoverEvent.ItemStackInfo(item))))
