package io.yukkuric.hex_ae.helpers

import appeng.api.networking.IGrid
import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKey
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughArgs
import io.yukkuric.hex_ae.api.casting.mishaps.MishapInvalidGrid
import io.yukkuric.hex_ae.casting.iotas.*
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.item.Item
import net.minecraft.world.level.material.Fluid

fun List<Iota>.getKey(idx: Int, argc: Int = 0): AEKey {
    val x = this.getOrElse(idx) { throw MishapNotEnoughArgs(idx + 1, this.size) }
    if (x is IHasKey) {
        return x.key
    }
    throw MishapInvalidIota.ofType(x, if (argc == 0) idx else argc - (idx + 1), "ae.key")
}

fun List<Iota>.getBoundPos(idx: Int, argc: Int = 0): IHasDimPos {
    val x = this.getOrElse(idx) { throw MishapNotEnoughArgs(idx + 1, this.size) }
    if (x is IHasDimPos) {
        return x
    }
    throw MishapInvalidIota.ofType(x, if (argc == 0) idx else argc - (idx + 1), "ae.bound_pos")
}

fun List<Iota>.getBoundKey(idx: Int, argc: Int = 0): BoundKeyIota {
    val x = this.getOrElse(idx) { throw MishapNotEnoughArgs(idx + 1, this.size) }
    if (x is BoundKeyIota) {
        return x
    }
    throw MishapInvalidIota.ofType(x, if (argc == 0) idx else argc - (idx + 1), "ae.bound_key")
}

fun List<Iota>.getGrid(level: ServerLevel, idx: Int, argc: Int = 0): IGrid {
    val raw = getBoundPos(idx, argc)
    val grid = raw.getGrid(level) ?: throw MishapInvalidGrid(raw, if (argc == 0) idx else argc - (idx + 1))
    return grid
}
