package io.yukkuric.hex_ae.registry

import at.petrak.hexcasting.api.casting.castables.SpecialHandler
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.xplat.IXplatAbstractions
import io.yukkuric.hex_ae.casting.actions.storage.OpForEachMEKey
import io.yukkuric.hex_ae.casting.actions.storage.OpForEachMEKey.Companion.ID_CRAFTABLE
import io.yukkuric.hex_ae.casting.actions.storage.OpForEachMEKey.Companion.ID_STORED

object HexAESpecialHandlers :
    MyReg<SpecialHandler.Factory<*>>(
        { IXplatAbstractions.INSTANCE.specialHandlerRegistry },
        { HexRegistries.SPECIAL_HANDLER }) {
    init {
        this[ID_STORED] = OpForEachMEKey.Factory(false)
        this[ID_CRAFTABLE] = OpForEachMEKey.Factory(true)
    }
}
