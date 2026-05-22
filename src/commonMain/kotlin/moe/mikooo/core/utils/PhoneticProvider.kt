package moe.mikooo.core.utils

import moe.mikooo.core.model.karaoke.PhoneticLevel

interface PhoneticProvider {
    val phoneticLevel: PhoneticLevel
    fun getPhonetic(string: String): String
}