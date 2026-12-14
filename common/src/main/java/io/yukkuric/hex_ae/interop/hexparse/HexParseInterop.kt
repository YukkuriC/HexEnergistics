package io.yukkuric.hex_ae.interop.hexparse

import appeng.api.stacks.AEItemKey
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.api.casting.iotas.IHasDimPos
import io.yukkuric.hex_ae.api.casting.iotas.IHasKey
import io.yukkuric.hex_ae.casting.iotas.*
import io.yukkuric.hexparse.api.HexParseAPI
import io.yukkuric.hexparse.legacy.*
import io.yukkuric.hexparse.parsers.nbt2str.INbt2Str
import io.yukkuric.hexparse.parsers.str2nbt.BaseConstParser
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.nbt.CompoundTag
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.Level

private const val KEY_ITEM_PREFIX = "aekey/item::"
private const val BKEY_PREFIX = "bkey/item::"
private const val BPOS_PREFIX = "bpos::"
private const val BIND_SEP = "::"

private val KEY_IOTA_TYPE = "${HexEnergistics.modLoc("key")}"
private val BKEY_IOTA_TYPE = "${HexEnergistics.modLoc("bkey")}"
private val BPOS_IOTA_TYPE = "${HexEnergistics.modLoc("bpos")}"

private const val ITEM_ID_PATTERN = "([a-z0-9_.\\-]+:)?[a-z0-9_./\\-]+"

private val DIM_POS_REGEX = Regex("(.+?)-(-?\\d+)_(-?\\d+)_(-?\\d+)\$")

private fun omitMc(str: String) = str.removePrefix("minecraft:")

private fun parseDimPos(str: String): Pair<ResourceKey<Level>, BlockPos> {
    val (dim, x, y, z) = DIM_POS_REGEX.matchEntire(str)!!.destructured
    return ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(dim)) to BlockPos(
        x.toInt(),
        y.toInt(),
        z.toInt()
    )
}

private fun dimPosCode(iota: IHasDimPos) =
    "${omitMc("${iota.dimension.location()}")}-${iota.pos.x}_${iota.pos.y}_${iota.pos.z}"

private fun itemKeyOf(node: CompoundTag): AEItemKey? {
    val iotaType = node.getString(KEY_TYPE)
    if (iotaType != KEY_IOTA_TYPE && iotaType != BKEY_IOTA_TYPE) return null
    return (node.toIota() as IHasKey).key as? AEItemKey
}

object HexParseInterop {
    fun init() {
        HexParseAPI.AddForthParser(Str2ItemKey)
        HexParseAPI.AddForthParser(Str2BPos)
        HexParseAPI.AddForthParser(Str2BKey)
        HexParseAPI.AddBackParser(AEKey2Str)
        HexParseAPI.AddBackParser(BPos2Str)
    }

    object Str2ItemKey : BaseConstParser.Regex("^$KEY_ITEM_PREFIX$ITEM_ID_PATTERN\$") {
        override fun parse(node: String): CompoundTag {
            val id = ResourceLocation.parse(node.substring(KEY_ITEM_PREFIX.length))
            return KeyIota(AEItemKey.of(BuiltInRegistries.ITEM.get(id)!!)).toNbt()
        }
    }

    object Str2BPos : BaseConstParser.Regex("^$BPOS_PREFIX(.+?)-(-?\\d+)_(-?\\d+)_(-?\\d+)\$") {
        override fun parse(node: String): CompoundTag {
            val (dim, pos) = parseDimPos(node.substring(BPOS_PREFIX.length))
            return BoundPosIota(dim, pos).toNbt()
        }
    }

    object Str2BKey : BaseConstParser.Regex(
        "^$BKEY_PREFIX$ITEM_ID_PATTERN$BIND_SEP(.+?)-(-?\\d+)_(-?\\d+)_(-?\\d+)\$"
    ) {
        override fun parse(node: String): CompoundTag {
            val (id, bound) = node.substring(BKEY_PREFIX.length).split(BIND_SEP)
            val (dim, pos) = parseDimPos(bound)
            return BoundKeyIota(
                AEItemKey.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse(id))!!),
                dim,
                pos
            ).toNbt()
        }
    }

    object AEKey2Str : INbt2Str {
        override fun match(node: CompoundTag) = itemKeyOf(node) != null

        override fun parse(node: CompoundTag): String {
            val iota = node.toIota() as IHasKey
            val code = "item::${omitMc("${iota.key.id}")}"
            return if (iota is BoundKeyIota) "bkey/$code$BIND_SEP${dimPosCode(iota)}" else "aekey/$code"
        }
    }

    object BPos2Str : INbt2Str {
        override fun match(node: CompoundTag) = node.getString(KEY_TYPE) == BPOS_IOTA_TYPE

        override fun parse(node: CompoundTag): String = "$BPOS_PREFIX${dimPosCode(node.toIota() as BoundPosIota)}"
    }
}
