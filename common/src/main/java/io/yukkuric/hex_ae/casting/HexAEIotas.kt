package io.yukkuric.hex_ae.casting

import at.petrak.hexcasting.api.casting.iota.IotaType
import io.yukkuric.hex_ae.casting.iotas.*
import io.yukkuric.hex_ae.helpers.CustomRegisterObject

object HexAEIotas : CustomRegisterObject<IotaType<*>>() {
    init {
        this["key"] = KeyIota.TYPE
        this["bpos"] = BoundPosIota.TYPE
        this["bkey"] = BoundKeyIota.TYPE
    }
}
