package io.yukkuric.hex_ae.casting

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexActions
import io.yukkuric.hex_ae.casting.actions.item.OpExtractToDrop
import io.yukkuric.hex_ae.casting.actions.item.OpInsertFromDrop

object HexAEActions : MyReg<ActionRegistryEntry>({ HexActions.REGISTRY }, { HexRegistries.ACTION }) {
    init {
        // item IO
        wrap("me/in/item", "wwqaqwe", HexDir.SOUTH_WEST, OpInsertFromDrop)
        wrap("me/out/item", "wwedewq", HexDir.NORTH_WEST, OpExtractToDrop)
    }

    private fun wrap(name: String, signature: String, dir: HexDir, action: Action?): ActionRegistryEntry {
        val pattern = HexPattern.fromAngleString(signature, dir, false)
        val entry = ActionRegistryEntry(pattern, action)
        this[name] = entry
        return entry
    }
}
