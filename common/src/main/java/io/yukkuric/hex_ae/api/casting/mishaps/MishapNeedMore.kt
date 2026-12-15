package io.yukkuric.hex_ae.api.casting.mishaps

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.Mishap
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import net.minecraft.world.item.DyeColor

class MishapNeedMore(val key: IHasKey, val have: Number, val required: Number) : Mishap() {
    override fun accentColor(env: CastingEnvironment, errorCtx: Context) = dyeColor(DyeColor.ORANGE)
    override fun execute(env: CastingEnvironment, errorCtx: Context, stack: TreeList<Iota>) = stack
    override fun errorMessage(env: CastingEnvironment, errorCtx: Context) =
        error("grid_need_more", have.toString(), key.asKeyIota.display(), required.toString())
}
