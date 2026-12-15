package io.yukkuric.hex_ae.casting.actions.info

import appeng.api.stacks.AEFluidKey
import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getBlockPos
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import io.yukkuric.hex_ae.casting.iotas.KeyIota

object OpProbeAsFluid : ConstMediaAction {
    override val argc = 1
    override fun execute(args: List<Iota>, env: CastingEnvironment): List<Iota> {
        val pos = args.getBlockPos(0)
        env.assertPosInRange(pos)

        // get fluid
        val bs = env.world.getBlockState(pos)
        val fluid = bs.fluidState.type
        val key = AEFluidKey.of(fluid) ?: return listOf(NullIota())
        return listOf(KeyIota(key))
    }
}