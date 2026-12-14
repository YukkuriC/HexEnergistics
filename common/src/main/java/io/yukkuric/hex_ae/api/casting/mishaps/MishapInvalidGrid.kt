package io.yukkuric.hex_ae.api.casting.mishaps

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.GarbageIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.Mishap
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import net.minecraft.world.item.DyeColor

class MishapInvalidGrid(val iota: IHasDimPos, val reverseIdx: Int, val langKey: String = "invalid_grid") : Mishap() {
    override fun accentColor(env: CastingEnvironment, errorCtx: Context) = dyeColor(DyeColor.RED)
    override fun errorMessage(env: CastingEnvironment, errorCtx: Context) =
        error(langKey, iota.asBoundPosIota.display())

    override fun execute(env: CastingEnvironment, errorCtx: Context, stack: TreeList<Iota>) =
        stack.updated(stack.size - 1 - reverseIdx, GarbageIota())

    companion object {
        fun IHasDimPos.gridInvalid(reverseIdx: Int) = MishapInvalidGrid(this, reverseIdx)
        fun IHasDimPos.gridLackPower(reverseIdx: Int) = MishapInvalidGrid(this, reverseIdx, "grid_lack_power")
        fun IHasDimPos.gridFailed(type: String, reverseIdx: Int) =
            MishapInvalidGrid(this, reverseIdx, "grid_fail.$type")
    }
}
