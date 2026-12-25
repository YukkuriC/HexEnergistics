package io.yukkuric.hex_ae.forge

import appeng.api.AECapabilities
import at.petrak.hexcasting.api.block.circle.BlockAbstractImpetus
import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.HexEnergistics.CFG
import io.yukkuric.hex_ae.ae.client.MediaKeyDisplay
import io.yukkuric.hex_ae.ae.storage.MediaStorage
import io.yukkuric.hex_ae.helpers.subObjects
import io.yukkuric.hex_ae.registry.MyReg
import io.yukkuric.hex_ae.registry.MyRegAlt
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.config.ModConfig
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent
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

        // xplat
        HexEnergistics.bindXPlatImpl(HexAEForgeXPlat)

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

        @SubscribeEvent
        fun OnRegisterCaps(e: RegisterCapabilitiesEvent) {
            e.registerBlock(AECapabilities.ME_STORAGE, prov@{ _, _, _, be, _ ->
                if (be !is BlockEntityAbstractImpetus) return@prov null
                return@prov MediaStorage.Impetus(be)
            }, *BuiltInRegistries.BLOCK.asIterable().filter { it is BlockAbstractImpetus }.toTypedArray())
        }

        @SubscribeEvent
        fun OnInitClient(e: FMLClientSetupEvent) {
            e.enqueueWork {
                MediaKeyDisplay.registerSelf()
            }
        }
    }
}
