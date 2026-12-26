package io.yukkuric.hex_ae.casting.actions.storage

import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.OperationResult
import at.petrak.hexcasting.api.casting.eval.vm.*
import at.petrak.hexcasting.api.casting.getEvaluatable
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.math.*
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughArgs
import at.petrak.hexcasting.api.utils.TreeList
import at.petrak.hexcasting.api.utils.lightPurple
import at.petrak.hexcasting.common.lib.hex.HexEvalSounds
import io.yukkuric.hex_ae.casting.iotas.BoundKeyIota
import io.yukkuric.hex_ae.helpers.getBoundPos
import net.minecraft.network.chat.Component

class OpForEachMEKey(val n: Int, val forCraftable: Boolean) : Action, SpecialHandler {
    override fun act() = this
    override fun getName() = Component.translatable(
        "hexcasting.special.hex_ae:me/for/${
            if (forCraftable) "craftable"
            else "stored"
        }.n", "$n"
    ).lightPurple

    override fun operate(
        env: CastingEnvironment, image: CastingImage, continuation: SpellContinuation
    ): OperationResult {
        var stack = image.stack
        if (stack.size < 2 + n) throw MishapNotEnoughArgs(2 + n, stack.size)

        // pick data
        val bp = stack.getBoundPos(stack.lastIndex - 1, stack.size)
        val code = stack.getEvaluatable(stack.lastIndex, stack.size).map({ TreeList.from(listOf(it)) }, { it })
        stack = stack.dropRight(2)

        // pick inner stack
        val contextStack = stack.takeRight(n)
        val stashedStack = stack.dropRight(n)

        // load whole storage
        val grid = bp.getGridNonNull(env.world)
        val keys = if (forCraftable) grid.craftingService.getCraftables { true }.sortedBy { it.id.toString() }
        else grid.storageService.cachedInventory.let { inv -> inv.keySet().sortedBy { -inv[it] } }
        val data = TreeList.from<Iota>(keys.map { BoundKeyIota(it, bp.dimension, bp.pos) })

        // add thoth
        val frame = FrameForEach(data, code, contextStack, stashedStack, TreeList.empty())
        val image2 = image.withUsedOp().copy(stack = TreeList.empty())
        return OperationResult(image2, listOf(), continuation.pushFrame(frame), HexEvalSounds.THOTH.get())
    }

    class Factory(val forCraftable: Boolean) : SpecialHandler.Factory<OpForEachMEKey> {
        val prefixSig = (if (forCraftable) BASE_PATTERN_CRAFTABLE else BASE_PATTERN_STORED).signature
        override fun tryMatch(pattern: HexPattern, env: CastingEnvironment): OpForEachMEKey? {
            val suffix = (pattern.signature.stripPrefix(prefixSig) ?: return null).asSequence()
            var cnt = 0
            for ((idx, seg) in suffix.chunked(2).withIndex()) {
                when (idx % 2) {
                    0 -> if (seg != SEG_EVEN) return null
                    1 -> if (seg != SEG_ODD) return null
                }
                cnt++
            }
            return OpForEachMEKey(cnt, forCraftable)
        }
    }

    companion object {
        const val ID_STORED = "me/for/stored"
        const val ID_CRAFTABLE = "me/for/craftable"
        val BASE_PATTERN_STORED = HexPattern.fromAngleString("qqqqqwwedea", HexDir.WEST)
        val BASE_PATTERN_CRAFTABLE = HexPattern.fromAngleString("aqqqqqwwedea", HexDir.NORTH_EAST)
        val SEG_EVEN = HexSignature.fromAnglesStringUnchecked("ad").toList()
        val SEG_ODD = HexSignature.fromAnglesStringUnchecked("da").toList()
    }
}