package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "sour_zodiac_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val SIGN = stringPreferencesKey("sign")
        val BIRTH_YEAR = intPreferencesKey("birth_year")
        val INTENSITY = stringPreferencesKey("intensity")
        val NOTIF_ENABLED = booleanPreferencesKey("notif_enabled")
        val NOTIF_HOUR = intPreferencesKey("notif_hour")
        val NOTIF_MINUTE = intPreferencesKey("notif_minute")
        val FREQUENCY = stringPreferencesKey("frequency")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LANGUAGE = stringPreferencesKey("language")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val SAVED_ROAST_IDS = stringSetPreferencesKey("saved_roast_ids")
        val SAVED_ROAST_TEXTS = stringSetPreferencesKey("saved_roast_texts")
        val COOKIE_CRACKS_TODAY = intPreferencesKey("cookie_cracks_today")
        val COOKIE_CRACK_DATE = stringPreferencesKey("cookie_crack_date")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val year = prefs[Keys.BIRTH_YEAR] ?: 1988
        val derived = ZodiacSign.fromBirthYear(year)
        val sign = prefs[Keys.SIGN]?.let { ZodiacSign.fromNameOrDefault(it) } ?: derived.first
        val element = if (sign == derived.first) derived.second else ZodiacElement.entries[year % 5]
        val intensity = RoastIntensity.fromNameOrDefault(prefs[Keys.INTENSITY])
        val freq = RoastFrequency.fromNameOrDefault(prefs[Keys.FREQUENCY])
        val themeMode = ThemeMode.entries.firstOrNull {
            it.name == prefs[Keys.THEME_MODE]
        } ?: ThemeMode.DARK
        val language = AppLanguage.fromCodeOrDefault(prefs[Keys.LANGUAGE])
        val onboardingDone = prefs[Keys.ONBOARDING_DONE] ?: false

        UserPreferences(
            sign = sign,
            birthYear = year,
            element = element,
            intensity = intensity,
            notificationsEnabled = prefs[Keys.NOTIF_ENABLED] ?: true,
            notificationHour = prefs[Keys.NOTIF_HOUR] ?: 9,
            notificationMinute = prefs[Keys.NOTIF_MINUTE] ?: 0,
            frequency = freq,
            themeMode = themeMode,
            language = language,
            hasCompletedOnboarding = onboardingDone,
            cookieCracksToday = prefs[Keys.COOKIE_CRACKS_TODAY] ?: 0,
            cookieCrackDate = prefs[Keys.COOKIE_CRACK_DATE] ?: "",
            savedRoastIds = prefs[Keys.SAVED_ROAST_IDS] ?: emptySet(),
            savedRoastTexts = (prefs[Keys.SAVED_ROAST_TEXTS] ?: emptySet()).toList().sorted(),
        )
    }

    suspend fun updateBirthYear(year: Int) {
        val (sign, _) = ZodiacSign.fromBirthYear(year)
        context.dataStore.edit { prefs ->
            prefs[Keys.BIRTH_YEAR] = year
            prefs[Keys.SIGN] = sign.name
        }
    }

    suspend fun updateSign(sign: ZodiacSign) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SIGN] = sign.name
            val matchingYear = (1972..2025).lastOrNull { ZodiacSign.fromBirthYear(it).first == sign } ?: 1988
            prefs[Keys.BIRTH_YEAR] = matchingYear
        }
    }

    suspend fun updateIntensity(intensity: RoastIntensity) {
        context.dataStore.edit { prefs ->
            prefs[Keys.INTENSITY] = intensity.name
        }
    }

    suspend fun updateNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.NOTIF_ENABLED] = enabled
        }
    }

    suspend fun updateNotificationTime(hour: Int, minute: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.NOTIF_HOUR] = hour.coerceIn(0, 23)
            prefs[Keys.NOTIF_MINUTE] = minute.coerceIn(0, 59)
        }
    }

    suspend fun updateFrequency(frequency: RoastFrequency) {
        context.dataStore.edit { prefs ->
            prefs[Keys.FREQUENCY] = frequency.name
        }
    }

    suspend fun updateThemeMode(mode: ThemeMode) {
        context.dataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun updateLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_DONE] = completed
        }
    }

    suspend fun toggleSavedRoast(id: String, formattedText: String) {
        context.dataStore.edit { prefs ->
            val ids = (prefs[Keys.SAVED_ROAST_IDS] ?: emptySet()).toMutableSet()
            val texts = (prefs[Keys.SAVED_ROAST_TEXTS] ?: emptySet()).toMutableSet()
            if (ids.contains(id)) {
                ids.remove(id)
                texts.removeAll { it.startsWith("$id||") }
            } else {
                ids.add(id)
                texts.add("$id||$formattedText")
            }
            prefs[Keys.SAVED_ROAST_IDS] = ids
            prefs[Keys.SAVED_ROAST_TEXTS] = texts
        }
    }

    suspend fun updateCookieCracks(dateKey: String, count: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.COOKIE_CRACK_DATE] = dateKey
            prefs[Keys.COOKIE_CRACKS_TODAY] = count.coerceAtLeast(0)
        }
    }
}
