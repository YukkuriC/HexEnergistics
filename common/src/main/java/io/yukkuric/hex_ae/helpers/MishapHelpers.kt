package io.yukkuric.hex_ae.helpers

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughMedia
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import io.yukkuric.hex_ae.api.casting.mishaps.MishapInvalidGrid


fun IHasDimPos.errorGridInvalid(): Nothing = throw MishapInvalidGrid(this)

fun IHasDimPos.errorGridFailed(type: String, pos: Any): Nothing =
    throw MishapInvalidGrid(this, "grid_fail.$type", pos)

fun IHasKey.errorInvalidType(type: String, reverseIdx: Int): Nothing =
    throw MishapInvalidIota.ofType(asKeyIota, reverseIdx, "ae.key.$type")

fun CastingEnvironment.tryCost(cost: Long) {
    val extracted = extractMedia(cost, false)
    if (extracted > 0) throw MishapNotEnoughMedia(cost)
}
