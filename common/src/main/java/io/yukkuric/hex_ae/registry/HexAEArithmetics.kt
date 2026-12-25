package io.yukkuric.hex_ae.registry

import at.petrak.hexcasting.api.casting.arithmetic.Arithmetic
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexArithmetics
import io.yukkuric.hex_ae.api.casting.arithmetics.*
import io.yukkuric.hex_ae.casting.arithmetics.KeyDataArith
import net.minecraft.resources.ResourceLocation

object HexAEArithmetics : MyReg<Arithmetic>({ HexArithmetics.REGISTRY }, { HexRegistries.ARITHMETIC }) {
    fun loadAll() {
        KeyDataArith.register(this)
    }

    override fun register(regFunc: (ResourceLocation, Arithmetic) -> Any?) {
        loadAll()
        super.register(regFunc)
    }

    private val arithMap = HashMap<Any?, ArithMap>()
    private
    fun <K, V : ArithMap> arithFor(key: K, factory: (K) -> V) = arithMap.getOrPut(key) {
        val a = factory(key)
        this[a.arithName()] = a
        a
    } as V

    fun addOpAction(type: IotaType<*>, pattern: HexPattern, action: Action) =
        arithFor(type, ArithMap::One).add(pattern, 1, action)

    fun addOpAction(type1: IotaType<*>, type2: IotaType<*>, pattern: HexPattern, action: Action) =
        arithFor(Pair(type1, type2), ArithMap::Two).add(pattern, 2, action)

    fun <T : Iota> addOp(type: IotaType<T>, pattern: HexPattern, action: OperatorFunc1<T>) =
        arithFor(type, ArithMap::One).add(pattern, action)

    fun <T1 : Iota, T2 : Iota> addOp(
        type1: IotaType<T1>, type2: IotaType<T2>, pattern: HexPattern, action: OperatorFunc2<T1, T2>
    ) = arithFor(Pair(type1, type2), ArithMap::Two).add(pattern, action)
}
