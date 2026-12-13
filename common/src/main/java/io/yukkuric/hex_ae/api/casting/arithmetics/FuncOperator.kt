package io.yukkuric.hex_ae.api.casting.arithmetics

import at.petrak.hexcasting.api.casting.arithmetic.operator.OperatorBasic
import at.petrak.hexcasting.api.casting.arithmetic.predicates.IotaMultiPredicate
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota

typealias OperatorFunc1<T> = (T, CastingEnvironment) -> Iterable<Iota>
typealias OperatorFunc2<T1, T2> = (T1, T2, CastingEnvironment) -> Iterable<Iota>

abstract class FuncOperator(arity: Int, accepts: IotaMultiPredicate) :
    OperatorBasic(arity, accepts) {
    class One<T : Iota>(accepts: IotaMultiPredicate, val func: OperatorFunc1<T>) :
        FuncOperator(1, accepts) {
        override fun apply(iotas: Iterable<Iota>, env: CastingEnvironment) = func(iotas.iterator().next() as T, env)
    }

    class Two<T1 : Iota, T2 : Iota>(accepts: IotaMultiPredicate, val func: OperatorFunc2<T1, T2>) :
        FuncOperator(2, accepts) {
        override fun apply(iotas: Iterable<Iota>, env: CastingEnvironment): Iterable<Iota> {
            val it = iotas.iterator()
            return func(it.next() as T1, it.next() as T2, env)
        }
    }
}