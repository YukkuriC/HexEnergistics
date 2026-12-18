package io.yukkuric.hex_ae.config

interface HexAEConfigDef {
    {%- for grp in data %}
    // {{grp.group}}
    {%- for line in grp.entries %}
    val {{line.name}} get() = {{line.name}}_def
    {%- endfor %}{%- endfor %}
}
{% for grp in data %}
// {{grp.group}}
{%- for line in grp.entries %}
const val {{line.name}}_desc = {{line.descrip.strip() | tojson_raw}}
const val {{line.name}}_def = {{line.default}}
{%- endfor %}{%- endfor %}