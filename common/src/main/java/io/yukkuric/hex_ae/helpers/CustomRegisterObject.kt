package io.yukkuric.hex_ae.helpers

import io.yukkuric.hex_ae.HexEnergistics
import net.minecraft.resources.ResourceLocation

open class CustomRegisterObject<T> : SinglePutMap<ResourceLocation, T>() {
    operator fun get(key: String) = this[HexEnergistics.modLoc(key)]

    fun register(regFunc: (ResourceLocation, T) -> Any?) {
        for (pair in MAP.entries) regFunc(pair.key, pair.value)
    }
}
