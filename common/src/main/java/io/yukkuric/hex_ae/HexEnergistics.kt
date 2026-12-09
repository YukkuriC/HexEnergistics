package io.yukkuric.hex_ae

import com.mojang.logging.LogUtils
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
    }
}
