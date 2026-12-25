package io.yukkuric.hex_ae.registry

import appeng.api.stacks.AEKeyType
import appeng.api.stacks.AEKeyTypes
import io.yukkuric.hex_ae.ae.key.MediaKey

object HexAEKeys : MyRegAlt<AEKeyType>({ AEKeyType.REGISTRY_KEY }) {
    fun add(type: AEKeyType) {
        this[type.id] = type
    }

    override fun registerSelf() = register { _, type -> AEKeyTypes.register(type) }

    init {
        add(MediaKey.TYPE)
    }
}