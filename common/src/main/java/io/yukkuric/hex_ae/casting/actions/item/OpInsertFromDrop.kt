package io.yukkuric.hex_ae.casting.actions.item

import appeng.api.stacks.AEItemKey
import appeng.api.storage.StorageHelper
import at.petrak.hexcasting.api.casting.*
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.*
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.api.casting.actions.DynamicArgAction
import io.yukkuric.hex_ae.casting.iotas.BoundKeyIota
import io.yukkuric.hex_ae.helpers.asAEActionSource
import io.yukkuric.hex_ae.helpers.getBoundPos

// insert(bound pos, item entity[, maxCount=FULL_STACK]) = shrink entity, insert to network, return bound key ref
object OpInsertFromDrop : DynamicArgAction() {
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val level = env.world
        val bp = args.getBoundPos(0, argc)
        val grid = bp.getGridNonNull(level, argc - 1)
        val entity = args.getItemEntity(level, 1, argc)
        val item = entity.item
        val maxCount = if (argc > 2) args.getPositiveInt(2, argc) else item.count

        val itemKey = AEItemKey.of(item) ?: return listOf(NullIota())
        val insertCount = StorageHelper.poweredInsert(
            grid.energyService,
            grid.storageService.inventory,
            itemKey,
            maxCount.toLong(),
            env.asAEActionSource
        )
        if (insertCount > 0) {
            item.shrink(insertCount.toInt())
            entity.item = item
            env.produceParticles(ParticleSpray.cloud(entity.eyePosition, 1.0), env.pigment)
            return listOf(BoundKeyIota(itemKey, bp.dimension, bp.pos))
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