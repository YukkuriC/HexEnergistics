package io.yukkuric.hex_ae.fabric

import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.helpers.subObjects
import io.yukkuric.hex_ae.registry.MyReg
import io.yukkuric.hex_ae.registry.MyRegAlt
import me.shedaniel.autoconfig.AutoConfig
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer
import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation


class HexEnergisticsFabric : ModInitializer {
    private fun <T : Any> bindReg(reg: Registry<T>, loader: ((ResourceLocation, T) -> Any?) -> Unit) {
        loader { k, v -> Registry.register(reg, k, v) }
    }

    override fun onInitialize() {
        for (sub in MyReg::class.subObjects()) {
            val obj = sub as MyReg<Any>
            bindReg(obj.reg, obj::register)
        }
        for (obj in MyRegAlt::class.subObjects()) obj.registerSelf()

        // config init
        HexAEConfigFabric::class.java.let { cls ->
            AutoConfig.register(cls, ::JanksonConfigSerializer)
            HexEnergistics.bindConfig(AutoConfig.getConfigHolder(cls).config.common)
        }

        HexEnergistics.commonInit()
    }
}
