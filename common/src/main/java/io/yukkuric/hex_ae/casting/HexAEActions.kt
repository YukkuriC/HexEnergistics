package io.yukkuric.hex_ae.casting

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexActions

object HexAEActions : MyReg<ActionRegistryEntry>({ HexActions.REGISTRY }, { HexRegistries.ACTION }) {
    init {
        // TODO patterns here
    }

    private fun wrap(name: String, signature: String, dir: HexDir, action: Action?): ActionRegistryEntry {
        val pattern = HexPattern.fromAngleString(signature, dir, false)
        val entry = ActionRegistryEntry(pattern, action)
        this[name] = entry
        return entry
    }
}
