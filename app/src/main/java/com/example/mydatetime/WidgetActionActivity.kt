package com.example.mydatetime

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.util.Log

/**
 * A transparent activity used as a proxy to launch system apps from the widget.
 * This bypasses background activity start restrictions on certain devices (e.g., Poco/Xiaomi).
 */
class WidgetActionActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val action = intent.getStringExtra("action")
        Log.d("WidgetActionActivity", "Launching action: $action")

        try {
            when (action) {
                "clock" -> {
                    val clockIntent = Intent(AlarmClock.ACTION_SHOW_ALARMS).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    startActivity(clockIntent)
                }
                "calendar" -> {
                    val calendarIntent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("content://com.android.calendar/time/")
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    startActivity(calendarIntent)
                }
            }
        } catch (e: Exception) {
            Log.e("WidgetActionActivity", "Failed to launch $action", e)
        }

        // Finish immediately so the user doesn't see anything
        finish()
    }
}
