package io.yukkuric.hex_ae.helpers

import appeng.api.config.Actionable
import appeng.api.networking.IGrid
import appeng.api.networking.security.IActionSource
import appeng.api.stacks.AEKey
import appeng.api.storage.StorageHelper
import appeng.blockentity.networking.ControllerBlockEntity
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import io.yukkuric.hex_ae.legacy.caster
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel

fun ServerLevel.getGridAt(pos: BlockPos): IGrid? {
    val controller = getBlockEntity(pos) as? ControllerBlockEntity ?: return null
    return controller.mainNode.grid
}

val CastingEnvironment.asAEActionSource get() = caster?.let { IActionSource.ofPlayer(it) } ?: IActionSource.empty()

fun IGrid.extract(env: CastingEnvironment, key: AEKey, amount: Number, mode: Actionable = false.asAEAction) =
    StorageHelper.poweredExtraction(
        energyService,
        storageService.inventory,
        key,
        amount.toLong(),
        env.asAEActionSource,
        mode,
    )

fun IGrid.insert(env: CastingEnvironment, key: AEKey, amount: Number, mode: Actionable = false.asAEAction) =
    StorageHelper.poweredInsert(
        energyService,
        storageService.inventory,
        key,
        amount.toLong(),
        env.asAEActionSource,
        mode,
    )

val Boolean.asAEAction get() = Actionable.ofSimulate(this)