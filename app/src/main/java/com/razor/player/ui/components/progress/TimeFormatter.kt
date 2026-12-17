package com.razor.player.ui.components.progress

import java.util.Locale

internal fun formatTime(timeMs: Long): String{
    if (timeMs <=0) return "00:00"

    val seconds = timeMs/1000
    val min = seconds / 60
    val sec = seconds % 60
    return String.format(Locale.ROOT, "%02d:%02d", min, sec)
}