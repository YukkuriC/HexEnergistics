from YukkuriC.minecraft.codegen.jinja import *

load_data_yaml('config.yaml')
batch_gen(
    load_env(__file__),
    {
        'common_def': 'common/src/generated/java/io/yukkuric/hex_ae/config/HexAEConfigDef.kt',
        'forge': 'forge/src/generated/java/io/yukkuric/hex_ae/forge/HexAEConfigForge.kt',
        'fabric': 'fabric/src/generated/java/io/yukkuric/hex_ae/fabric/HexAEConfigFabric.kt',
    },
    '.kt',
)
