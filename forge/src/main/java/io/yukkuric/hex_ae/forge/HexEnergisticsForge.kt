package io.yukkuric.hex_ae.forge

import at.petrak.hexcasting.common.lib.HexRegistries
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.casting.HexAEActions
import io.yukkuric.hex_ae.casting.HexAEIotas
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.registries.RegisterEvent

@Mod(HexEnergistics.MOD_ID)
class HexEnergisticsForge(modContainer: ModContainer) {
    init {
        val modBus = modContainer.eventBus!!
        modBus.register(ModBus)

        HexEnergistics.commonInit()
    }

    object ModBus {
        @SubscribeEvent
        fun OnRegisterAll(e: RegisterEvent) {
            fun <T : Any> bindReg(
                key: ResourceKey<Registry<T>>, regFunc: ((ResourceLocation, T) -> Any?) -> Any?
            ) {
                if (e.registryKey != key) return
                regFunc { id, obj -> e.register(key, id) { obj } }
            }
            bindReg(HexRegistries.ACTION, HexAEActions::register)
            bindReg(HexRegistries.IOTA_TYPE, HexAEIotas::register)
        }
    }
}
