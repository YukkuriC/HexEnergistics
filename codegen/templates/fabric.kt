package io.yukkuric.hex_ae.fabric

import io.yukkuric.hex_ae.config.*
import me.shedaniel.autoconfig.ConfigData
import me.shedaniel.autoconfig.annotation.Config
import me.shedaniel.autoconfig.annotation.ConfigEntry
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment


@Config(name = "HexEnergistics")
class HexAEConfigFabric : ConfigData {
    @ConfigEntry.Gui.CollapsibleObject
    private val common = Common()

    class Common : HexAEConfigDef {
        {%- for grp in data %}
        // {{grp.group}}
        {%- for line in grp.entries %}
        @Comment({{line.name}}_desc)
        private var {{line.name}}_value = {{line.name}}_def
        override val {{line.name}} get() = {{line.name}}_value
        {%- endfor %}{%- endfor %}
    }
}
