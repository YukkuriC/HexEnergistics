package io.yukkuric.hex_ae.legacy

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import net.minecraft.server.level.ServerPlayer

val CastingEnvironment.caster: ServerPlayer?
    get() = castingEntity as? ServerPlayer