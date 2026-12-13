package io.yukkuric.hex_ae.helpers


val Class<*>.semiSimpleName get() = name.substring(name.lastIndexOf('.') + 1)
val Class<*>.asResLoc get() = semiSimpleName.lowercase().replace('$', '.')