package io.yukkuric.hex_ae.forge

import io.yukkuric.hex_ae.config.*
import net.neoforged.neoforge.common.ModConfigSpec


data class HexAEConfigForge(val builder: ModConfigSpec.Builder) : HexAEConfigDef {
    // Costs
    private val cfg_MediaCost_StorageBind = builder.comment(MediaCost_StorageBind_desc)
        .defineInRange("Costs.MediaCost_StorageBind", MediaCost_StorageBind_def, 0L, 1e10.toLong())
    override val MediaCost_StorageBind get() = cfg_MediaCost_StorageBind.get()
    private val cfg_MediaCost_Insert_Item = builder.comment(MediaCost_Insert_Item_desc)
        .defineInRange("Costs.MediaCost_Insert_Item", MediaCost_Insert_Item_def, 0L, 1e10.toLong())
    override val MediaCost_Insert_Item get() = cfg_MediaCost_Insert_Item.get()
    private val cfg_MediaCost_Insert_Block = builder.comment(MediaCost_Insert_Block_desc)
        .defineInRange("Costs.MediaCost_Insert_Block", MediaCost_Insert_Block_def, 0L, 1e10.toLong())
    override val MediaCost_Insert_Block get() = cfg_MediaCost_Insert_Block.get()
    private val cfg_MediaCost_Placement = builder.comment(MediaCost_Placement_desc)
        .defineInRange("Costs.MediaCost_Placement", MediaCost_Placement_def, 0L, 1e10.toLong())
    override val MediaCost_Placement get() = cfg_MediaCost_Placement.get()
    private val cfg_MediaCost_ExtractItem = builder.comment(MediaCost_ExtractItem_desc)
        .defineInRange("Costs.MediaCost_ExtractItem", MediaCost_ExtractItem_def, 0L, 1e10.toLong())
    override val MediaCost_ExtractItem get() = cfg_MediaCost_ExtractItem.get()
    // Display
    private val cfg_KeyIotaDisplayHoverItem = builder.comment(KeyIotaDisplayHoverItem_desc)
        .define("Display.KeyIotaDisplayHoverItem", KeyIotaDisplayHoverItem_def)
    override val KeyIotaDisplayHoverItem get() = cfg_KeyIotaDisplayHoverItem.get()
    // Display.Colors
    private val cfg_ColorKeyIota = builder.comment(ColorKeyIota_desc)
        .define("Display.Colors.ColorKeyIota", ColorKeyIota_def)
    override val ColorKeyIota get() = cfg_ColorKeyIota.get()
    private val cfg_ColorBoundPosIota = builder.comment(ColorBoundPosIota_desc)
        .define("Display.Colors.ColorBoundPosIota", ColorBoundPosIota_def)
    override val ColorBoundPosIota get() = cfg_ColorBoundPosIota.get()
    private val cfg_ColorBoundKeyIota = builder.comment(ColorBoundKeyIota_desc)
        .define("Display.Colors.ColorBoundKeyIota", ColorBoundKeyIota_def)
    override val ColorBoundKeyIota get() = cfg_ColorBoundKeyIota.get()
}
