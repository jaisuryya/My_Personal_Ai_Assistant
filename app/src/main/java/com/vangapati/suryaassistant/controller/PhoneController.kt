package com.vangapati.suryaassistant.controller

import com.vangapati.suryaassistant.manager.AppManager

class PhoneController(

    private val appManager: AppManager

) {

    fun openApp(appName: String): Boolean {

        val app = appManager.findApp(appName)

        return if (app != null) {

            appManager.launchApp(app)

        } else {

            false

        }

    }

}