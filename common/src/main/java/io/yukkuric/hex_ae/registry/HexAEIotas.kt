package io.yukkuric.hex_ae.registry

import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.common.lib.HexRegistries
import at.petrak.hexcasting.common.lib.hex.HexIotaTypes
import io.yukkuric.hex_ae.casting.iotas.*

object HexAEIotas : MyReg<IotaType<*>>({ HexIotaTypes.REGISTRY }, { HexRegistries.IOTA_TYPE }) {
    init {
        this["key"] = KeyIota.TYPE
        this["bpos"] = BoundPosIota.TYPE
        this["bkey"] = BoundKeyIota.TYPE
    }
}
