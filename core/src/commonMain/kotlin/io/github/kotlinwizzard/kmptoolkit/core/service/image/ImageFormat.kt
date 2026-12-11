package io.github.kotlinwizzard.kmptoolkit.core.service.image

fun ByteArray.isJpeg(): Boolean =
    size > 3 &&
        this[0] == 0xFF.toByte() &&
        this[1] == 0xD8.toByte() &&
        this[2] == 0xFF.toByte()
