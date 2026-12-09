package io.yukkuric.hex_ae.actions

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import io.yukkuric.hex_ae.HexEnergistics.modLoc
import io.yukkuric.hex_ae.helpers.CustomRegisterObject

object HexAEPatterns : CustomRegisterObject<ActionRegistryEntry>() {
    init {
        // TODO patterns here
    }

    private fun wrap(name: String, signature: String, dir: HexDir, action: Action?): ActionRegistryEntry {
        val pattern = HexPattern.fromAngleString(signature, dir, false)
        val key = modLoc(name)
        val entry = ActionRegistryEntry(pattern, action)
        this[key] = entry
        return entry
    }
}
