package io.yukkuric.hex_ae.fabric.client

import io.yukkuric.hex_ae.ae.client.MediaKeyDisplay
import net.fabricmc.api.ClientModInitializer

class HexEnergisticsFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        MediaKeyDisplay.registerSelf()
    }
}
