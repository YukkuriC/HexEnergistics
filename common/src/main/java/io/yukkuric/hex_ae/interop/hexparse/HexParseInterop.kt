package io.yukkuric.hex_ae.interop.hexparse

import appeng.api.stacks.*
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import io.yukkuric.hex_ae.casting.actions.storage.OpForEachMEKey
import io.yukkuric.hex_ae.casting.iotas.*
import io.yukkuric.hexparse.api.HexParseAPI
import io.yukkuric.hexparse.legacy.*
import io.yukkuric.hexparse.parsers.IotaFactory
import io.yukkuric.hexparse.parsers.nbt2str.INbt2Str
import io.yukkuric.hexparse.parsers.str2nbt.BaseConstParser
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.nbt.CompoundTag
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.Level

private const val AEKEY_PREFIX = "aekey/"
private const val BKEY_PREFIX = "bkey/"
private const val BPOS_PREFIX = "bpos::"
private const val BIND_SEP = "::"

private val KEY_FACTORIES = mapOf<String, (ResourceLocation) -> AEKey>(
    "item" to { AEItemKey.of(BuiltInRegistries.ITEM.get(it)!!) },
    "fluid" to { AEFluidKey.of(BuiltInRegistries.FLUID.get(it)!!) },
)

private val KEY_IOTA_TYPE = "${HexEnergistics.modLoc("key")}"
private val BKEY_IOTA_TYPE = "${HexEnergistics.modLoc("bkey")}"
private val BPOS_IOTA_TYPE = "${HexEnergistics.modLoc("bpos")}"

private val DIM_POS_REGEX = Regex("(.+?)-(-?\\d+)_(-?\\d+)_(-?\\d+)\$")

private fun keyFactory(type: String) = KEY_FACTORIES[type]!!

private fun toTypeStr(key: AEKey): Pair<String, ResourceLocation>? = when (key) {
    is AEItemKey -> "item" to key.id
    is AEFluidKey -> "fluid" to key.id
    else -> null
}

private fun omitMc(str: String) = str.removePrefix("minecraft:")

private fun parseDimPos(str: String): Pair<ResourceKey<Level>, BlockPos> {
    val (dim, x, y, z) = DIM_POS_REGEX.matchEntire(str)!!.destructured
    return ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(dim)) to BlockPos(
        x.toInt(),
        y.toInt(),
        z.toInt()
    )
}

private fun dimPosStr(iota: IHasDimPos) =
    "${omitMc("${iota.dimension.location()}")}-${iota.pos.x}_${iota.pos.y}_${iota.pos.z}"

private fun keyStr(node: CompoundTag): String? {
    val iotaType = node.getString(KEY_TYPE)
    if (iotaType != KEY_IOTA_TYPE && iotaType != BKEY_IOTA_TYPE) return null
    val iota = node.toIota() as IHasKey
    val (type, id) = toTypeStr(iota.key) ?: return null
    val str = "$type$BIND_SEP${omitMc("$id")}"
    return if (iota is BoundKeyIota) "bkey/$str$BIND_SEP${dimPosStr(iota)}" else "aekey/$str"
}

object HexParseInterop {
    fun init() {
        HexParseAPI.AddForthParser(Str2AEKey)
        HexParseAPI.AddForthParser(Str2BPos)
        HexParseAPI.AddForthParser(Str2BKey)
        HexParseAPI.AddForthParser(Str2ForEachME)
        HexParseAPI.AddBackParser(AEKey2Str)
        HexParseAPI.AddBackParser(BPos2Str)
        HexParseAPI.AddSpecialHandlerBackParser(OpForEachMEKey::class.java) { handler, _ ->
            "${if (handler.forCraftable) OpForEachMEKey.ID_CRAFTABLE else OpForEachMEKey.ID_STORED}_${handler.n}"
        }
    }

    object Str2AEKey : BaseConstParser.Prefix(AEKEY_PREFIX) {
        override fun parse(node: String): CompoundTag {
            val (type, id) = node.substring(AEKEY_PREFIX.length).split(BIND_SEP)
            return KeyIota(keyFactory(type)(ResourceLocation.parse(id))).toNbt()
        }
    }

    object Str2BPos : BaseConstParser.Regex("^$BPOS_PREFIX(.+?)-(-?\\d+)_(-?\\d+)_(-?\\d+)\$") {
        override fun parse(node: String): CompoundTag {
            val (dim, pos) = parseDimPos(node.substring(BPOS_PREFIX.length))
            return BoundPosIota(dim, pos).toNbt()
        }
    }

    object Str2BKey : BaseConstParser.Prefix(BKEY_PREFIX) {
        override fun parse(node: String): CompoundTag {
            val (type, id, bound) = node.substring(BKEY_PREFIX.length).split(BIND_SEP)
            val (dim, pos) = parseDimPos(bound)
            return BoundKeyIota(keyFactory(type)(ResourceLocation.parse(id)), dim, pos).toNbt()
        }
    }

    object Str2ForEachME :
        BaseConstParser.Regex("^(${OpForEachMEKey.ID_STORED}|${OpForEachMEKey.ID_CRAFTABLE})(?:_(\\d+))?\$") {
        override fun parse(node: String): CompoundTag {
            val base = if (node.startsWith(OpForEachMEKey.ID_CRAFTABLE)) OpForEachMEKey.BASE_PATTERN_CRAFTABLE
            else OpForEachMEKey.BASE_PATTERN_STORED
            val n = node.substringAfterLast('_', "0").toInt()
            if (n >= 1024) throw RuntimeException("$n")
            return IotaFactory.makePattern(
                base.signature.toAnglesString() + (0 until n).joinToString("") { if (it % 2 == 0) "ad" else "da" },
                base.orientation
            )
        }
    }

    object AEKey2Str : INbt2Str {
        private lateinit var cached: String

        override fun match(node: CompoundTag): Boolean {
            cached = keyStr(node) ?: return false
            return true
        }

        override fun parse(node: CompoundTag) = cached
    }

    object BPos2Str : INbt2Str {
        private lateinit var cached: String

        override fun match(node: CompoundTag): Boolean {
            if (node.getString(KEY_TYPE) != BPOS_IOTA_TYPE) return false
            cached = "$BPOS_PREFIX${dimPosStr(node.toIota() as BoundPosIota)}"
            return true
        }

        override fun parse(node: CompoundTag) = cached
    }
}
