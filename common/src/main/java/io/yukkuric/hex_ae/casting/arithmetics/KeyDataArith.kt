package io.yukkuric.hex_ae.casting.arithmetics

import at.petrak.hexcasting.api.casting.arithmetic.Arithmetic.*
import at.petrak.hexcasting.api.casting.asActionResult
import io.yukkuric.hex_ae.api.casting.arithmetics.*
import io.yukkuric.hex_ae.casting.iotas.*
import io.yukkuric.hex_ae.registry.HexAEArithmetics

object KeyDataArith : ArithContainer {
    override fun register(reg: HexAEArithmetics) {
        // key + pos = bound
        val addFuncKP: OperatorFunc2<KeyIota, BoundPosIota> = { key, pos, _ ->
            listOf(BoundKeyIota(key.key, pos.dimension, pos.pos))
        }
        val addFuncPK: OperatorFunc2<BoundPosIota, KeyIota> = { pos, key, _ ->
            listOf(BoundKeyIota(key.key, pos.dimension, pos.pos))
        }
        for (pat in listOf(ADD, APPEND, CONS)) {
            reg.addOp(KeyIota.TYPE, BoundPosIota.TYPE, pat, addFuncKP)
            reg.addOp(BoundPosIota.TYPE, KeyIota.TYPE, pat, addFuncPK)
        }

        // split(bound) = key + pos
        val splitFunc: OperatorFunc1<BoundKeyIota> = { bound, _ ->
            listOf(
                KeyIota(bound.key),
                BoundPosIota(bound.dimension, bound.pos),
            )
        }
        for (pat in listOf(UNAPPEND, UNCONS)) {
            reg.addOp(BoundKeyIota.TYPE, pat, splitFunc)
        }

        // |bound| = count
        reg.addOp(BoundKeyIota.TYPE, ABS) { bound, env -> bound.getCount(env.world).asActionResult }
    }
}