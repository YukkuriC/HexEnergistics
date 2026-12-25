package io.yukkuric.hex_ae.helpers

import io.yukkuric.hex_ae.HexEnergistics
import net.minecraft.resources.ResourceLocation
import kotlin.reflect.KClass

open class CustomRegisterObject<T> : SinglePutMap<ResourceLocation, T>() {
    operator fun get(key: String) = this[HexEnergistics.modLoc(key)]
    operator fun set(key: String, obj: T) {
        this[HexEnergistics.modLoc(key)] = obj
    }

    open fun register(regFunc: (ResourceLocation, T) -> Any?) {
        for (pair in MAP.entries) regFunc(pair.key, pair.value)
    }
}

fun <T : CustomRegisterObject<*>> KClass<out T>.subObjects() = sealedSubclasses.mapNotNull { it.objectInstance }
