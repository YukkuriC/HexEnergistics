package io.yukkuric.hex_ae.fabric

import io.yukkuric.hex_ae.config.*
import me.shedaniel.autoconfig.ConfigData
import me.shedaniel.autoconfig.annotation.Config
import me.shedaniel.autoconfig.annotation.ConfigEntry
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment


@Config(name = "HexEnergistics")
class HexAEConfigFabric : ConfigData {
    @ConfigEntry.Gui.CollapsibleObject
    val common = Common()

    class Common : HexAEConfigDef {
        // Costs
        @Comment(MediaCost_StorageBind_desc)
        private var MediaCost_StorageBind_value = MediaCost_StorageBind_def
        override val MediaCost_StorageBind get() = MediaCost_StorageBind_value
        @Comment(MediaCost_Insert_Item_desc)
        private var MediaCost_Insert_Item_value = MediaCost_Insert_Item_def
        override val MediaCost_Insert_Item get() = MediaCost_Insert_Item_value
        @Comment(MediaCost_Insert_Block_desc)
        private var MediaCost_Insert_Block_value = MediaCost_Insert_Block_def
        override val MediaCost_Insert_Block get() = MediaCost_Insert_Block_value
        @Comment(MediaCost_Placement_desc)
        private var MediaCost_Placement_value = MediaCost_Placement_def
        override val MediaCost_Placement get() = MediaCost_Placement_value
        @Comment(MediaCost_ExtractItem_desc)
        private var MediaCost_ExtractItem_value = MediaCost_ExtractItem_def
        override val MediaCost_ExtractItem get() = MediaCost_ExtractItem_value
        // Display
        @Comment(KeyIotaDisplayHoverItem_desc)
        private var KeyIotaDisplayHoverItem_value = KeyIotaDisplayHoverItem_def
        override val KeyIotaDisplayHoverItem get() = KeyIotaDisplayHoverItem_value
        // Display.Colors
        @Comment(ColorKeyIota_desc)
        private var ColorKeyIota_value = ColorKeyIota_def
        override val ColorKeyIota get() = ColorKeyIota_value
        @Comment(ColorBoundPosIota_desc)
        private var ColorBoundPosIota_value = ColorBoundPosIota_def
        override val ColorBoundPosIota get() = ColorBoundPosIota_value
        @Comment(ColorBoundKeyIota_desc)
        private var ColorBoundKeyIota_value = ColorBoundKeyIota_def
        override val ColorBoundKeyIota get() = ColorBoundKeyIota_value
    }
}
