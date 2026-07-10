package com.example.mydatetime

import android.content.Context
import android.widget.RemoteViews
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.fillMaxSize

class RetroClockWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            // Fill the entire 4x1 widget area to allow XML weights to work
            AndroidRemoteViews(
                remoteViews = RemoteViews(context.packageName, R.layout.retro_clock_layout),
                modifier = GlanceModifier.fillMaxSize()
            )
        }
    }
}
