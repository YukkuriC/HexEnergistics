package io.yukkuric.hex_ae.ae.behaviors

import appeng.api.behaviors.*
import appeng.api.config.Actionable
import appeng.api.networking.security.IActionSource
import appeng.api.stacks.AEKey
import appeng.api.storage.StorageHelper
import appeng.parts.automation.StackWorldBehaviors
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.ae.key.MediaKey
import io.yukkuric.hex_ae.ae.key.MediaKey.TYPE
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel
import kotlin.math.max

@Suppress("UnstableApiUsage")
class MediaIOStrategy(val level: ServerLevel, val pos: BlockPos, val dir: Direction) : StackImportStrategy,
    StackExportStrategy {
    private val target
        get() = HexEnergistics.XPlat.pickMediaMEStorage(level, pos, dir)

    // ======== import from external ========

    override fun transfer(ctx: StackTransferContext): Boolean {
        if (!ctx.isKeyTypeEnabled(MediaKey.TYPE)) return false
        if (ctx.isInFilter(MediaKey) == ctx.isInverted) return false
        val src = target ?: return false

        val budget = ctx.operationsRemaining.toLong() * MediaKey.TYPE.amountPerOperation
        val inv = ctx.internalStorage.inventory
        val accepted = inv.insert(MediaKey, budget, Actionable.SIMULATE, ctx.actionSource)
        if (accepted <= 0) return false

        val extracted = src.extract(MediaKey, accepted, Actionable.MODULATE, ctx.actionSource)
        inv.insert(MediaKey, extracted, Actionable.MODULATE, ctx.actionSource)
        ctx.reduceOperationsRemaining(max(1L, extracted / MediaKey.TYPE.amountPerOperation))
        return extracted > 0
    }

    // ======== export to external ========

    override fun transfer(
        ctx: StackTransferContext,
        key: AEKey,
        amount: Long
    ): Long {
        if (key !is MediaKey) return 0L
        val dst = target ?: return 0L

        val accepted = dst.insert(MediaKey, amount, Actionable.SIMULATE, ctx.actionSource)
        if (accepted <= 0) return 0L

        val extracted = StorageHelper.poweredExtraction(
            ctx.energySource, ctx.internalStorage.inventory, MediaKey, accepted, ctx.actionSource, Actionable.MODULATE
        )
        dst.insert(MediaKey, extracted, Actionable.MODULATE, ctx.actionSource)
        return extracted
    }

    override fun push(key: AEKey, amount: Long, mode: Actionable): Long {
        if (key !is MediaKey) return 0L
        return target?.insert(MediaKey, amount, mode, IActionSource.empty()) ?: 0L
    }

    companion object {
        fun registerSelf() {
            StackWorldBehaviors.registerImportStrategy(TYPE, ::MediaIOStrategy)
            StackWorldBehaviors.registerExportStrategy(TYPE, ::MediaIOStrategy)
        }
    }
}
