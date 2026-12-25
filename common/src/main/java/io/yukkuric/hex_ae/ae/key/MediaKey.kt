package io.yukkuric.hex_ae.ae.key

import appeng.api.stacks.AEKey
import appeng.api.stacks.AEKeyType
import appeng.parts.automation.StackWorldBehaviors
import com.mojang.serialization.MapCodec
import io.yukkuric.hex_ae.HexEnergistics
import io.yukkuric.hex_ae.ae.behaviors.MediaIOStrategy
import net.minecraft.core.BlockPos
import net.minecraft.core.HolderLookup
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

@Suppress("UnstableApiUsage")
object MediaKey : AEKey() {
    val ID = HexEnergistics.modLoc("media")
    val CODEC = MapCodec.unit(this)
    val DESCRIP = Component.translatable("gui.ae2.$ID")
    val UNIT_COMP = Component.translatableWithFallback("gui.ae2.$ID.unit", "U")

    object TYPE : AEKeyType(ID, MediaKey.javaClass, DESCRIP) {
        override fun codec(): MapCodec<out AEKey?>? = MediaKey.CODEC
        override fun readFromPacket(buf: RegistryFriendlyByteBuf?) = MediaKey
        override fun getAmountPerOperation() = 10000
        override fun getAmountPerByte() = 10000
        override fun getAmountPerUnit() = 10000
        override fun getUnitSymbol() = UNIT_COMP.string
    }

    override fun getType() = TYPE
    override fun dropSecondary() = this
    override fun toTag(pv: HolderLookup.Provider?) = CompoundTag()
    override fun getPrimaryKey() = this
    override fun getId() = ID
    override fun writeToPacket(buf: RegistryFriendlyByteBuf?) {}
    override fun computeDisplayName() = DESCRIP
    override fun addDrops(p0: Long, p1: List<ItemStack?>?, p2: Level?, p3: BlockPos?) {}
    override fun hasComponents() = false
}