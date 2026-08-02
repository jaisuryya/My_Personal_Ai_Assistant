package com.vangapati.suryaassistant.controller

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager

class PhoneController(
    private val context: Context
) {

    fun openApp(appName: String): Boolean {

        val packageManager: PackageManager = context.packageManager

        val installedApps = packageManager.getInstalledApplications(
            PackageManager.GET_META_DATA
        )

        for (app in installedApps) {

            val label = packageManager
                .getApplicationLabel(app)
                .toString()
                .lowercase()

            if (
                label.contains(appName.lowercase()) ||
                appName.lowercase().contains(label)
            ) {

                val launchIntent =
                    packageManager.getLaunchIntentForPackage(app.packageName)

                if (launchIntent != null) {

                    launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

                    context.startActivity(launchIntent)

                    return true
                }
            }
        }

        return false
    }

}