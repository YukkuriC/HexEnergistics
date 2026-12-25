package io.yukkuric.hex_ae.config

interface HexAEConfigDef {
    // Costs
    val MediaCost_StorageBind get() = MediaCost_StorageBind_def
    val MediaCost_Insert_Item get() = MediaCost_Insert_Item_def
    val MediaCost_Insert_Block get() = MediaCost_Insert_Block_def
    val MediaCost_Placement get() = MediaCost_Placement_def
    val MediaCost_ExtractItem get() = MediaCost_ExtractItem_def
    // Display
    val KeyIotaDisplayHoverItem get() = KeyIotaDisplayHoverItem_def
    // Display.Colors
    val ColorKeyIota get() = ColorKeyIota_def
    val ColorBoundPosIota get() = ColorBoundPosIota_def
    val ColorBoundKeyIota get() = ColorBoundKeyIota_def
}

// Costs
const val MediaCost_StorageBind_desc = "Cost (in 0.0001 dust) for \"ME Storage Binding\""
const val MediaCost_StorageBind_def = 100000L
const val MediaCost_Insert_Item_desc = "Cost (in 0.0001 dust) for \"ME Insert\" on item entities"
const val MediaCost_Insert_Item_def = 500L
const val MediaCost_Insert_Block_desc = "Cost (in 0.0001 dust) for \"ME Insert\" on positions (block & fluid)"
const val MediaCost_Insert_Block_def = 500L
const val MediaCost_Placement_desc = "Cost (in 0.0001 dust) for \"ME Placement\""
const val MediaCost_Placement_def = 500L
const val MediaCost_ExtractItem_desc = "Cost (in 0.0001 dust) for \"ME Extract Item\""
const val MediaCost_ExtractItem_def = 500L
// Display
const val KeyIotaDisplayHoverItem_desc = "Showing item hover tooltips on (bound) AE Type Iotas (including fluid buckets)"
const val KeyIotaDisplayHoverItem_def = true
// Display.Colors
const val ColorKeyIota_desc = "ARGB Hex representation (0xAARRGGBB) for the color of AE Type Iota (KeyIota)"
const val ColorKeyIota_def = 0xffff88ee
const val ColorBoundPosIota_desc = "ARGB Hex representation (0xAARRGGBB) for the color of Bound Network Position Iota (BoundPosIota)"
const val ColorBoundPosIota_def = 0xff22ffee
const val ColorBoundKeyIota_desc = "ARGB Hex representation (0xAARRGGBB) for the color of Bound AE Type Iota (BoundKeyIota)"
const val ColorBoundKeyIota_def = 0xff33aaff
