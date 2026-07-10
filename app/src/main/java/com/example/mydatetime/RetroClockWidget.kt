package com.example.mydatetime

import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth

class RetroClockWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        // Intent for our Proxy Activity - This will always work from a widget
        val clockIntent = Intent(context, WidgetActionActivity::class.java).apply {
            putExtra("action", "clock")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val calendarIntent = Intent(context, WidgetActionActivity::class.java).apply {
            putExtra("action", "calendar")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        provideContent {
            Column(
                modifier = GlanceModifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Time Row - Opens Proxy -> Clock
                AndroidRemoteViews(
                    remoteViews = RemoteViews(context.packageName, R.layout.retro_time_row),
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .clickable(actionStartActivity(clockIntent))
                )

                // Date Row - Opens Proxy -> Calendar
                AndroidRemoteViews(
                    remoteViews = RemoteViews(context.packageName, R.layout.retro_date_row),
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .clickable(actionStartActivity(calendarIntent))
                )
            }
        }
    }
}
