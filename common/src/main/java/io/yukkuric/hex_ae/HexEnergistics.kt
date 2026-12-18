package io.yukkuric.hex_ae

import com.mojang.logging.LogUtils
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
        YCLib.tryLoadInterop("hexparse") { HexParseInterop.init() }
    }

    // config
    lateinit var CFG: HexAEConfigDef
    fun bindConfig(cfg: HexAEConfigDef) {
        CFG = cfg
    }
}
