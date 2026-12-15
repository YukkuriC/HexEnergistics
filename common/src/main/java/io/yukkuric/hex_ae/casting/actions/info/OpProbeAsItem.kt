package io.yukkuric.hex_ae.casting.actions.info

import appeng.api.stacks.AEItemKey
import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.EntityIota
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import io.yukkuric.hex_ae.casting.iotas.KeyIota
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.decoration.ItemFrame
import net.minecraft.world.entity.item.ItemEntity

object OpProbeAsItem : ConstMediaAction {
    override val argc = 1
    override fun execute(args: List<Iota>, env: CastingEnvironment): List<Iota> {
        val theItem = when (val probe = args[0]) {
            // 1. block as item
            is Vec3Iota -> {
                val pos = BlockPos.containing(probe.vec3)
                env.assertPosInRange(pos)
                val bs = env.world.getBlockState(pos)
                bs.block.asItem().defaultInstance
            }
            // 2. entity extracted
            is EntityIota -> {
                val entity = probe.getEntity(env.world)
                env.assertEntityInRange(entity)
                when (entity) {
                    is ItemEntity -> entity.item
                    is ItemFrame -> entity.item
                    else -> entity.weaponItem
                }
            }
            else -> throw MishapInvalidIota.Companion.ofType(probe, 0, "vec_or_entity")
        }
        val key = AEItemKey.of(theItem) ?: return listOf(NullIota())
        return listOf(KeyIota(key))
    }
}