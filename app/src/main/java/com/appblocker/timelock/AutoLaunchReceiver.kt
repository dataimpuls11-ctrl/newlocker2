package com.appblocker.timelock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Automatically launches MainActivity after the app is installed or updated.
 * MY_PACKAGE_REPLACED fires when this app itself is replaced (updated).
 */
class AutoLaunchReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return

        // MY_PACKAGE_REPLACED fires for our own app update
        if (action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            val launch = Intent(context, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(launch)
        }
    }
}
