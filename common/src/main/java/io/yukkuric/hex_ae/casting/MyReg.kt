package io.yukkuric.hex_ae.casting

import io.yukkuric.hex_ae.helpers.CustomRegisterObject
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey

sealed class MyReg<T : Any>(
    val reg: () -> Registry<T>,
    val regKey: () -> ResourceKey<Registry<T>>
) : CustomRegisterObject<T>()
