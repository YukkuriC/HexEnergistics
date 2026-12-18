package io.yukkuric.hex_ae.helpers

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughMedia
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import io.yukkuric.hex_ae.api.casting.mishaps.MishapInvalidGrid


fun IHasDimPos.errorGridInvalid(reverseIdx: Int): Nothing = throw MishapInvalidGrid(this, reverseIdx)

fun IHasDimPos.errorGridFailed(type: String, reverseIdx: Int, pos: Any): Nothing =
    throw MishapInvalidGrid(this, reverseIdx, "grid_fail.$type", pos)

fun IHasKey.errorInvalidType(type: String, reverseIdx: Int): Nothing =
    throw MishapInvalidIota.ofType(asKeyIota, reverseIdx, "ae.key.$type")

fun CastingEnvironment.tryCost(cost: Long) {
    val extracted = extractMedia(cost, false)
    if (extracted < cost) throw MishapNotEnoughMedia(cost)
}
