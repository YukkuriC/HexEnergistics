package io.yukkuric.hex_ae.ae.storage

import appeng.api.config.Actionable
import appeng.api.networking.security.IActionSource
import appeng.api.stacks.AEKey
import appeng.api.stacks.KeyCounter
import appeng.api.storage.MEStorage
import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus
import io.yukkuric.hex_ae.ae.key.MediaKey
import kotlin.math.min

abstract class MediaStorage(val getter: () -> Long, val setter: (Long) -> Unit) : MEStorage {
    override fun isPreferredStorageFor(what: AEKey?, source: IActionSource?) = what is MediaKey && getter() > 0
    override fun insert(what: AEKey?, amount: Long, mode: Actionable, source: IActionSource?): Long {
        if (what !is MediaKey || amount <= 0) return 0L
        getter().let { cur ->
            var afterValue = cur + amount
            if (afterValue < cur) { // Long overflow, really?
                afterValue = Long.MAX_VALUE
            }
            val inserted = afterValue - cur
            if (!mode.isSimulate) setter(afterValue)
            return inserted
        }
    }

    override fun extract(what: AEKey?, amount: Long, mode: Actionable, source: IActionSource?): Long {
        if (what !is MediaKey || amount <= 0) return 0L
        getter().let { cur ->
            val extracted = min(cur, amount)
            if (!mode.isSimulate) setter(cur - extracted)
            return extracted
        }
    }

    override fun getAvailableStacks(out: KeyCounter) {
        getter().let { cur ->
            if (cur > 0) {
                out[MediaKey] += cur
            }
        }
    }

    class Impetus(val be: BlockEntityAbstractImpetus) : MediaStorage(be::getMedia, be::setMedia) {
        override fun getDescription() = be.blockState.block.name
    }
}