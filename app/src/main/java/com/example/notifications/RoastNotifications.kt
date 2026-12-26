package com.example.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.MainActivity
import com.example.R
import com.example.data.RoastEngine
import com.example.data.RoastFrequency
import com.example.data.RoastIntensity
import com.example.data.UserPreferencesRepository
import com.example.data.ZodiacSign
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.first

object RoastNotifier {

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = context.getString(R.string.notification_channel_id)
            val channel = NotificationChannel(
                channelId,
                context.getString(R.string.notification_channel_name),
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply {
                description = context.getString(R.string.notification_channel_desc)
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun showRoastNotification(
        context: Context,
        sign: ZodiacSign,
        intensity: RoastIntensity,
        language: com.example.data.AppLanguage = com.example.data.AppLanguage.ENGLISH,
        salt: Int = System.currentTimeMillis().toInt(),
    ): Boolean {
        if (!hasNotificationPermission(context)) return false
        ensureChannel(context)

        val roast = RoastEngine.generateRoast(sign, intensity, salt, language)
        val channelId = context.getString(R.string.notification_channel_id)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            1001,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_notification_roast)
            .setContentTitle("${sign.animalEmoji} ${roast.title}")
            .setContentText(roast.body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(roast.body))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        return try {
            NotificationManagerCompat.from(context)
                .notify((System.currentTimeMillis() % 100000).toInt(), notification)
            true
        } catch (_: SecurityException) {
            false
        }
    }
}

class RoastNotificationWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val repo = UserPreferencesRepository(applicationContext)
        val prefs = repo.preferencesFlow.first()
        if (!prefs.notificationsEnabled) return Result.success()

        RoastNotifier.showRoastNotification(
            context = applicationContext,
            sign = prefs.sign,
            intensity = prefs.intensity,
            language = prefs.language,
            salt = Calendar.getInstance().get(Calendar.DAY_OF_YEAR) * 31 +
                Calendar.getInstance().get(Calendar.HOUR_OF_DAY),
        )
        return Result.success()
    }
}

object RoastScheduler {
    private const val WORK_NAME = "sour_zodiac_periodic_roast"

    fun schedule(
        context: Context,
        enabled: Boolean,
        hour: Int,
        minute: Int,
        frequency: RoastFrequency,
    ) {
        val workManager = WorkManager.getInstance(context)
        if (!enabled) {
            workManager.cancelUniqueWork(WORK_NAME)
            return
        }

        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= now.timeInMillis) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }
        val initialDelayMinutes = ((target.timeInMillis - now.timeInMillis) / 60_000L).coerceAtLeast(15L)

        val request = PeriodicWorkRequestBuilder<RoastNotificationWorker>(
            frequency.intervalHours,
            TimeUnit.HOURS,
        )
            .setInitialDelay(initialDelayMinutes, TimeUnit.MINUTES)
            .build()

        workManager.enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request,
        )
    }
}
