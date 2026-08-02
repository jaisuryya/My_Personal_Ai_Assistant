package com.vangapati.suryaassistant.manager

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import com.vangapati.suryaassistant.model.InstalledApp

class AppManager(
    private val context: Context
) {

    private val packageManager = context.packageManager

    private val installedApps = mutableListOf<InstalledApp>()

    fun loadInstalledApps() {

        installedApps.clear()

        val applications = packageManager.getInstalledApplications(
            PackageManager.GET_META_DATA
        )

        for (app in applications) {

            val launchIntent =
                packageManager.getLaunchIntentForPackage(app.packageName)

            if (launchIntent != null) {

                val appName = packageManager
                    .getApplicationLabel(app)
                    .toString()

                installedApps.add(
                    InstalledApp(
                        appName = appName,
                        packageName = app.packageName
                    )
                )

            }

        }

    }

    fun findApp(appName: String): InstalledApp? {

        val query = appName.trim().lowercase()

        return installedApps.firstOrNull {

            it.appName.lowercase() == query

        } ?: installedApps.firstOrNull {

            it.appName.lowercase().contains(query)

        }

    }

    fun launchApp(app: InstalledApp): Boolean {

        return try {

            val intent =
                packageManager.getLaunchIntentForPackage(app.packageName)

            intent?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            if (intent != null) {
                context.startActivity(intent)
                true
            } else {
                false
            }

        } catch (e: Exception) {

            false

        }

    }

    fun getInstalledApps(): List<InstalledApp> {

        return installedApps

    }

}