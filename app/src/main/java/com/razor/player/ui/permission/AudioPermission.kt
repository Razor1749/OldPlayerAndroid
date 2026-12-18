package com.razor.player.ui.permission

import android.Manifest
import android.os.Build
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

internal fun getAudioPermission(): String{

    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
        Manifest.permission.READ_MEDIA_AUDIO
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }
}

internal fun hasAudioPermission(context: Context): Boolean {

    val permissionStatus = ContextCompat.checkSelfPermission(
        context,
        getAudioPermission()
    )

    return permissionStatus == PackageManager.PERMISSION_GRANTED
}