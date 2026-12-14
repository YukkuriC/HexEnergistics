package io.yukkuric.hex_ae.casting.actions.storage

import at.petrak.hexcasting.api.casting.ParticleSpray
import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getBlockPos
import at.petrak.hexcasting.api.casting.iota.Iota
import io.yukkuric.hex_ae.api.casting.mishaps.MishapInvalidGrid
import io.yukkuric.hex_ae.casting.iotas.BoundPosIota
import io.yukkuric.hex_ae.helpers.getGridAt

// input pos of ME controller -> return its bound pos
object OpBindStorage : ConstMediaAction {
    override val argc = 1

    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val pos = args.getBlockPos(0)
        env.assertPosInRange(pos)
        val test = BoundPosIota(env.world.dimension(), pos)
        env.world.getGridAt(pos) ?: throw MishapInvalidGrid(test, 0)
        env.produceParticles(ParticleSpray.cloud(pos.center, 2.0), env.pigment)
        return listOf(test)
    }
}