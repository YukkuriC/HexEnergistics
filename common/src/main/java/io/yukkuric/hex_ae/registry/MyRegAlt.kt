package io.yukkuric.hex_ae.registry

import io.yukkuric.hex_ae.helpers.CustomRegisterObject
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey

sealed class MyRegAlt<T : Any>(
    regKey: () -> ResourceKey<Registry<T>>
) : CustomRegisterObject<T>() {
    val regKey by lazy(regKey)
    abstract fun registerSelf()

    fun registerSelf(type: ResourceKey<*>) {
        if (type != regKey) return
        registerSelf()
    }
}
