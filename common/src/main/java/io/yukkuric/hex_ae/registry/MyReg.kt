package io.yukkuric.hex_ae.registry

import io.yukkuric.hex_ae.helpers.CustomRegisterObject
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey

sealed class MyReg<T : Any>(
    reg: () -> Registry<T>,
    regKey: () -> ResourceKey<Registry<T>>
) : CustomRegisterObject<T>() {
    val reg by lazy(reg)
    val regKey by lazy(regKey)
}
