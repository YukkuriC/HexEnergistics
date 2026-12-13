package io.yukkuric.hex_ae.fabric

import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.casting.MyReg
import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

class HexEnergisticsFabric : ModInitializer {
    private fun <T : Any> bindReg(reg: Registry<T>, loader: ((ResourceLocation, T) -> Any?) -> Unit) {
        loader { k, v -> Registry.register(reg, k, v) }
    }

    override fun onInitialize() {
        for (sub in MyReg::class.sealedSubclasses) {
            val obj = sub.objectInstance!! as MyReg<Any>
            bindReg(obj.reg(), obj::register)
        }
        HexEnergistics.commonInit()
    }
}
