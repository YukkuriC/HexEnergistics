package io.yukkuric.hex_ae.casting.actions.world

import appeng.api.stacks.AEItemKey
import at.petrak.hexcasting.api.casting.*
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.*
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.actions.DynamicArgAction
import io.yukkuric.hex_ae.helpers.*
import net.minecraft.world.entity.item.ItemEntity
import kotlin.math.min

// extract(bound key, pos[, maxCount=FULL_STACK]) = extract from network, drop to world, return spawned item entity
object OpExtractToDrop : DynamicArgAction() {
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val level = env.world
        val bkey = args.getBoundKey(0, argc)
        val itemKey = bkey.key
        if (itemKey !is AEItemKey) bkey.errorInvalidType("item", argc - 1)
        val item = itemKey.item
        val grid = bkey.getGridNonNull(level, argc - 1)
        val pos = args.getVec3(1, argc)
        env.assertVecInRange(pos)
        val maxCount = min(if (argc > 2) args.getPositiveInt(2, argc) else Int.MAX_VALUE, item.defaultMaxStackSize)

        env.tryCost(CFG.MediaCost_ExtractItem)
        val extractCount = grid.extract(env, itemKey, maxCount)
        if (extractCount > 0) {
            val newStack = itemKey.toStack(extractCount.toInt())
            val entity = ItemEntity(env.world, pos.x, pos.y, pos.z, newStack)
            env.world.addFreshEntity(entity)
            env.produceParticles(ParticleSpray.cloud(pos, 1.0), env.pigment)
            return listOf(EntityIota(entity))
        }
        return listOf(NullIota())
    }

    override fun getArgCount(
        env: CastingEnvironment,
        stack: TreeList<Iota>
    ): Int {
        if (stack.last() is DoubleIota) return 3
        return 2
    }
}