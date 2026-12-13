package io.yukkuric.hex_ae.api.casting.arithmetics

import at.petrak.hexcasting.api.casting.arithmetic.Arithmetic
import at.petrak.hexcasting.api.casting.arithmetic.operator.Operator
import at.petrak.hexcasting.api.casting.arithmetic.predicates.IotaMultiPredicate
import at.petrak.hexcasting.api.casting.arithmetic.predicates.IotaPredicate
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.api.casting.math.HexPattern
import io.yukkuric.hex_ae.helpers.asResLoc


sealed class ArithMap : Arithmetic {
    protected val opMap = HashMap<HexPattern, Operator>()
    override fun opTypes() = opMap.keys
    override fun getOperator(pattern: HexPattern) = opMap[pattern]
    override fun arithName() = arithNameVal
    abstract val arithNameVal: String
    abstract val predicate: IotaMultiPredicate

    fun add(pattern: HexPattern, op: () -> Operator) {
        if (pattern in opMap) throw IllegalArgumentException("duped pattern $pattern in arith ${arithName()}")
        opMap[pattern] = op()
    }

    fun add(pattern: HexPattern, arity: Int, action: Action) = add(pattern) { WrapOperator(action, arity, predicate) }

    class One(val type: IotaType<*>) : ArithMap() {
        override val predicate = IotaMultiPredicate.all(IotaPredicate.ofType(type))
        override val arithNameVal by lazy {
            "arith_${type.javaClass.asResLoc}"
        }

        fun <T : Iota> add(pattern: HexPattern, func: OperatorFunc1<T>) =
            add(pattern) { FuncOperator.One(predicate, func) }
    }

    class Two(val type1: IotaType<*>, val type2: IotaType<*>) : ArithMap() {
        constructor(pair: Pair<IotaType<*>, IotaType<*>>) : this(pair.first, pair.second)

        override val predicate = IotaMultiPredicate.pair(IotaPredicate.ofType(type1), IotaPredicate.ofType(type2))
        override val arithNameVal by lazy {
            "arith_${type1.javaClass.asResLoc}_${type2.javaClass.asResLoc}"
        }

        fun <T1 : Iota, T2 : Iota> add(pattern: HexPattern, func: OperatorFunc2<T1, T2>) =
            add(pattern) { FuncOperator.Two(predicate, func) }
    }
}
