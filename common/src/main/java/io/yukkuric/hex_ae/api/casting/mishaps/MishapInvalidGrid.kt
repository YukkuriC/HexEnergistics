package io.yukkuric.hex_ae.api.casting.mishaps

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.GarbageIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.Mishap
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.helpers.asTextPart
import net.minecraft.world.item.DyeColor

class MishapInvalidGrid(
    val iota: IHasDimPos,
    val reverseIdx: Int,
    val langKey: String = "invalid_grid",
    vararg val args: Any?
) : Mishap() {
    override fun accentColor(env: CastingEnvironment, errorCtx: Context) = dyeColor(DyeColor.RED)
    override fun errorMessage(env: CastingEnvironment, errorCtx: Context) =
        error(langKey, iota.asBoundPosIota.display(), *(args.map { it.asTextPart }.toTypedArray()))

    override fun execute(env: CastingEnvironment, errorCtx: Context, stack: TreeList<Iota>) =
        stack.updated(stack.size - 1 - reverseIdx, GarbageIota())
}
