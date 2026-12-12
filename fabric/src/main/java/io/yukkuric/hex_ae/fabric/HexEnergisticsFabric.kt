package io.yukkuric.hex_ae.fabric

import at.petrak.hexcasting.common.lib.hex.HexActions
import at.petrak.hexcasting.common.lib.hex.HexIotaTypes
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.casting.HexAEActions
import io.yukkuric.hex_ae.casting.HexAEIotas
import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

class HexEnergisticsFabric : ModInitializer {
    private fun <T : Any> bindReg(reg: Registry<T>, loader: ((ResourceLocation, T) -> Any?) -> Any?) {
        loader { k, v -> Registry.register(reg, k, v) }
    }

    override fun onInitialize() {
        bindReg(HexActions.REGISTRY, HexAEActions::register)
        bindReg(HexIotaTypes.REGISTRY, HexAEIotas::register)
        HexEnergistics.commonInit()
    }
}
