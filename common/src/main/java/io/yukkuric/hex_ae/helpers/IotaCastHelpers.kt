package io.yukkuric.hex_ae.helpers

import appeng.api.stacks.AEKey
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughArgs
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import io.yukkuric.hex_ae.casting.iotas.BoundKeyIota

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
