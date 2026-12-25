package io.yukkuric.hex_ae.forge

import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.helpers.subObjects
import io.yukkuric.hex_ae.registry.MyReg
import io.yukkuric.hex_ae.registry.MyRegAlt
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.config.ModConfig
import net.neoforged.neoforge.common.ModConfigSpec
import net.neoforged.neoforge.registries.RegisterEvent

@Mod(HexEnergistics.MOD_ID)
class HexEnergisticsForge(modContainer: ModContainer) {
    init {
        val modBus = modContainer.eventBus!!
        modBus.register(ModBus)

        // config init
        HexEnergistics.bindConfig(ModConfigSpec.Builder().let {
            CFG = HexAEConfigForge(it)
            modContainer.registerConfig(ModConfig.Type.COMMON, it.build())
            CFG
        })

        HexEnergistics.commonInit()
    }

    object ModBus {
        @SubscribeEvent
        fun OnRegisterAll(e: RegisterEvent) {
            val stageKey = e.registryKey

            fun <T : Any> bindReg(
                key: ResourceKey<Registry<T>>, regFunc: ((ResourceLocation, T) -> Any?) -> Any?
            ) {
                if (stageKey != key) return
                regFunc { id, obj -> e.register(key, id) { obj } }
            }
            for (sub in MyReg::class.subObjects()) {
                val obj = sub as MyReg<Any>
                bindReg(obj.regKey, obj::register)
            }
            for (obj in MyRegAlt::class.subObjects()) obj.registerSelf(stageKey)
        }
    }
}
