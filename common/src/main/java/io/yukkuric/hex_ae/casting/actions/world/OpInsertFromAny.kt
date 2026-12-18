package io.yukkuric.hex_ae.casting.actions.world

import appeng.api.behaviors.PickupSink
import appeng.api.behaviors.PickupStrategy
import appeng.api.stacks.AEItemKey
import appeng.parts.automation.StackWorldBehaviors
import at.petrak.hexcasting.api.casting.*
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.*
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.utils.TreeList
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.api.casting.actions.DynamicArgAction
import io.yukkuric.hex_ae.api.fake.MovableBlockEntity
import io.yukkuric.hex_ae.casting.iotas.BoundKeyIota
import io.yukkuric.hex_ae.helpers.*
import io.yukkuric.hex_ae.legacy.caster
import net.minecraft.core.Direction
import net.minecraft.world.item.enchantment.ItemEnchantments

// insert(bound pos, item entity[, maxCount=FULL_STACK]) = shrink entity, insert to network, return bound key ref
// insert(bound pos, pos) = break block, insert to network, return list of inserted keys
object OpInsertFromAny : DynamicArgAction() {
    val placerAnchor by lazy { MovableBlockEntity() }
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val level = env.world
        val bp = args.getBoundPos(0, argc)
        val grid = bp.getGridNonNull(level, argc - 1)
        return when (val input = args[1]) {
            is EntityIota -> {
                val entity = args.getItemEntity(level, 1, argc)
                env.assertEntityInRange(entity)
                val item = entity.item
                val maxCount = if (argc > 2) args.getPositiveInt(2, argc) else item.count

                val itemKey = AEItemKey.of(item) ?: return listOf(NullIota())
                env.tryCost(CFG.MediaCost_Insert_Item)
                val insertCount = grid.insert(env, itemKey, maxCount)
                if (insertCount > 0) {
                    item.shrink(insertCount.toInt())
                    entity.item = item
                    env.produceParticles(ParticleSpray.cloud(entity.eyePosition, 1.0), env.pigment)
                    return listOf(BoundKeyIota(itemKey, bp.dimension, bp.pos))
                }
                listOf(NullIota())
            }
            is Vec3Iota -> {
                val pos = args.getBlockPos(1, argc)
                env.assertPosInRange(pos)
                env.tryCost(CFG.MediaCost_Insert_Block)
                val breakers = StackWorldBehaviors.createPickupStrategies(
                    level, pos, Direction.UP, placerAnchor.moveTo(pos),
                    ItemEnchantments.EMPTY, // TODO swap to stronger enchantments
                    env.caster?.uuid
                )

                // do insert & collect
                val types = LinkedHashSet<BoundKeyIota>()
                val sink = PickupSink { key, count, type ->
                    val inserted = grid.insert(env, key, count, type)
                    if (!type.isSimulate && inserted > 0) types.add(BoundKeyIota(key, bp.dimension, bp.pos))
                    inserted
                }
                var hasSuccess = false
                for (b in breakers) {
                    val stage = b.tryPickup(grid.energyService, sink)
                    if (stage == PickupStrategy.Result.PICKED_UP) hasSuccess = true
                }
                if (!hasSuccess) bp.errorGridFailed("break", argc - 1, pos)
                env.produceParticles(ParticleSpray.cloud(pos.center, 1.0), env.pigment)
                listOf(ListIota(TreeList.from(types)))
            }
            else -> throw MishapInvalidIota.ofType(input, argc - 2, "vec_or_entity")
        }
    }

    override fun getArgCount(
        env: CastingEnvironment,
        stack: TreeList<Iota>
    ): Int {
        if (stack.last() is DoubleIota) return 3
        return 2
    }
}