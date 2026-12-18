package io.yukkuric.hex_ae.forge

import io.yukkuric.hex_ae.config.*
import net.neoforged.neoforge.common.ModConfigSpec


data class HexAEConfigForge(val builder: ModConfigSpec.Builder) : HexAEConfigDef {
    {%- for grp in data %}
    // {{grp.group}}
    {%- for line in grp.entries %}
    private val cfg_{{line.name}} = builder.comment({{line.name}}_desc)
        .define{% if line.range %}InRange{% endif %}("{{grp.group}}.{{line.name}}", {{line.name}}_def{% if line.range %}, {{line.range}}{% endif %})
    override val {{line.name}} get() = cfg_{{line.name}}.get()
    {%- endfor %}{%- endfor %}
}
