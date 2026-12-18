package io.yukkuric.hex_ae.casting.actions.world

import appeng.api.stacks.AEFluidKey
import appeng.api.stacks.AEItemKey
import appeng.parts.automation.StackWorldBehaviors
import at.petrak.hexcasting.api.casting.ParticleSpray
import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getBlockPos
import at.petrak.hexcasting.api.casting.iota.Iota
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.mishaps.MishapNeedMore
import io.yukkuric.hex_ae.api.fake.MovableBlockEntity
import io.yukkuric.hex_ae.helpers.*
import io.yukkuric.hex_ae.legacy.caster
import net.minecraft.core.Direction
import net.minecraft.world.item.BlockItem
import net.minecraft.world.level.material.FlowingFluid

// place(key, pos)
object OpPlaceKey : ConstMediaAction {
    val placerAnchor by lazy { MovableBlockEntity() }
    override val argc = 2

    override fun execute(args: List<Iota>, env: CastingEnvironment): List<Iota> {
        val world = env.world
        val caster = env.caster

        // args
        val bKeyIota = args.getBoundKey(0, argc)
        val pos = args.getBlockPos(1, argc)
        env.assertPosInRangeForEditing(pos)
        val key = bKeyIota.key
        val grid = bKeyIota.getGridNonNull(world, 1)

        // build placer
        val placer = StackWorldBehaviors.createPlacementStrategies(
            world,
            pos,
            Direction.UP,
            placerAnchor.moveTo(pos),
            caster?.uuid
        )

        // check placeable & amount
        val consumeTarget = placer.placeInWorld(key, Long.MAX_VALUE, true.asAEAction, false)
        if (consumeTarget <= 0) {
            if (
                (key is AEItemKey && key.item is BlockItem)
                || (key is AEFluidKey && key.fluid is FlowingFluid)
            )
                bKeyIota.errorGridFailed("place", 1, pos)
            else bKeyIota.errorInvalidType("placeable", 1)
        }
        val realAmount = grid.extract(env, key, consumeTarget, true.asAEAction)
        if (realAmount < consumeTarget) throw MishapNeedMore(bKeyIota, realAmount, consumeTarget)

        // place for real
        env.tryCost(CFG.MediaCost_Placement)
        val realPlaceAmount = placer.placeInWorld(key, Long.MAX_VALUE, false.asAEAction, false)
        if (realPlaceAmount <= 0) bKeyIota.errorGridFailed("place", 1, pos)
        grid.extract(env, key, consumeTarget, false.asAEAction)

        env.produceParticles(ParticleSpray.cloud(pos.center, 1.0), env.pigment)
        return listOf()
    }
}