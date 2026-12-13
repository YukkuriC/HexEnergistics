package io.yukkuric.hex_ae.api.casting.actions

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.eval.vm.SpellContinuation
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.utils.TreeList

abstract class DynamicArgAction : ConstMediaAction {
    var argcThisTurn: Int = 0
    override val argc: Int
        get() = argcThisTurn

    override fun operate(
        env: CastingEnvironment,
        image: CastingImage,
        continuation: SpellContinuation
    ): OperationResult {
        argcThisTurn = getArgCount(env, image.stack)
        return super.operate(env, image, continuation)
    }

    abstract fun getArgCount(env: CastingEnvironment, stack: TreeList<Iota>): Int
}