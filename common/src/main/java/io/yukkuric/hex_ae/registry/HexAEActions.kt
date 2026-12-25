package io.yukkuric.hex_ae.registry

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexActions
import io.yukkuric.hex_ae.casting.actions.info.OpProbeAsFluid
import io.yukkuric.hex_ae.casting.actions.info.OpProbeAsItem
import io.yukkuric.hex_ae.casting.actions.storage.OpBindStorage
import io.yukkuric.hex_ae.casting.actions.world.*

object HexAEActions : MyReg<ActionRegistryEntry>({ HexActions.REGISTRY }, { HexRegistries.ACTION }) {
    init {
        // basics
        wrap("me/storage/bind", "ewedewwqaqwwwedewwqwaqwwwaqwewqaqwwwedewwqaqwq", HexDir.EAST, OpBindStorage)
        // info
        wrap("me/probe/item", "wqaqd", HexDir.SOUTH_WEST, OpProbeAsItem)
        wrap("me/probe/fluid", "wqaqdq", HexDir.SOUTH_WEST, OpProbeAsFluid)
        // world interaction
        wrap("me/in/item", "wwqaqwe", HexDir.SOUTH_WEST, OpInsertFromAny)
        wrap("me/out/item", "wwedewq", HexDir.NORTH_WEST, OpExtractToDrop)
        wrap("me/out/block", "wwqaqqqqqwq", HexDir.NORTH_WEST, OpPlaceKey)
    }

    private fun wrap(name: String, signature: String, dir: HexDir, action: Action?): ActionRegistryEntry {
        val pattern = HexPattern.fromAngleString(signature, dir, false)
        val entry = ActionRegistryEntry(pattern, action)
        this[name] = entry
        return entry
    }
}
