package io.yukkuric.hex_ae.helpers

import at.petrak.hexcasting.api.casting.iota.Iota
import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component

val Any?.asTextPart
    get() = when (this) {
        is Component, String -> this
        is BlockPos -> "($x, $y, $z)"
        is Iota -> display()
        else -> "$this"
    }