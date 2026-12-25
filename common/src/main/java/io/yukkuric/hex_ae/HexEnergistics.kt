package io.yukkuric.hex_ae

import com.mojang.logging.LogUtils
import io.yukkuric.hex_ae.ae.behaviors.MediaIOStrategy
import io.yukkuric.hex_ae.api.HexAEXPlat
import io.yukkuric.hex_ae.config.HexAEConfigDef
import io.yukkuric.hex_ae.interop.hexparse.HexParseInterop
import io.yukkuric.yclib.YCLib
import net.minecraft.resources.ResourceLocation
import org.slf4j.Logger

object HexEnergistics {
    const val MOD_ID: String = "hex_ae"
    val LOGGER: Logger = LogUtils.getLogger()

    fun modLoc(path: String): ResourceLocation {
        return ResourceLocation.tryBuild(MOD_ID, path)!!
    }

    @JvmStatic
    fun commonInit() {
        MediaIOStrategy.registerSelf()
        YCLib.tryLoadInterop("hexparse") { HexParseInterop.init() }
    }

    // config
    lateinit var CFG: HexAEConfigDef
    fun bindConfig(cfg: HexAEConfigDef) {
        CFG = cfg
    }

    // xplat methods
    lateinit var XPlat: HexAEXPlat
    fun bindXPlatImpl(impl: HexAEXPlat) {
        XPlat = impl
    }
}
