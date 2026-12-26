package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CompatibilityResult
import com.example.data.DailyForecast
import com.example.data.RoastEngine
import com.example.data.RoastFrequency
import com.example.data.RoastIntensity
import com.example.data.RoastMessage
import com.example.data.UserPreferences
import com.example.data.UserPreferencesRepository
import com.example.data.ZodiacSign
import com.example.notifications.RoastNotifier
import com.example.notifications.RoastScheduler
import com.example.ui.theme.ThemeMode
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class AppTab {
    TODAY,
    ROASTS,
    CLASH,
    SIGNS,
}

data class SourZodiacUiState(
    val prefs: UserPreferences = UserPreferences(),
    val forecast: DailyForecast? = null,
    val roastFeed: List<RoastMessage> = emptyList(),
    val currentCookieText: String = "",
    val cookieCrackCount: Int = 0,
    val cookieCracksToday: Int = 0,
    val cookieLimitReached: Boolean = false,
    val clashSignA: ZodiacSign = ZodiacSign.DRAGON,
    val clashSignB: ZodiacSign = ZodiacSign.DOG,
    val compatibility: CompatibilityResult = RoastEngine.getCompatibility(ZodiacSign.DRAGON, ZodiacSign.DOG),
    val signSearchQuery: String = "",
    val selectedDossierSign: ZodiacSign? = null,
    val showBirthYearPicker: Boolean = false,
    val showSettings: Boolean = false,
    val hasNotificationPermission: Boolean = true,
    val prefsLoaded: Boolean = false,
)

class SourZodiacViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserPreferencesRepository(application)

    private val _currentTab = MutableStateFlow(AppTab.TODAY)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    private val _cookieSalt = MutableStateFlow(Random.nextInt(1, 100_000))
    private val _cookieCrackCount = MutableStateFlow(0)
    private val _clashSignA = MutableStateFlow<ZodiacSign?>(null)
    private val _clashSignB = MutableStateFlow(ZodiacSign.DOG)
    private val _clashSalt = MutableStateFlow(0)
    private val _signSearchQuery = MutableStateFlow("")
    private val _selectedDossierSign = MutableStateFlow<ZodiacSign?>(null)
    private val _showBirthYearPicker = MutableStateFlow(false)
    private val _showSettings = MutableStateFlow(false)
    private val _hasNotifPermission = MutableStateFlow(RoastNotifier.hasNotificationPermission(application))
    private val _sessionOmenSeed = MutableStateFlow(Random.nextInt(1, 1_000_000))

    private val nowCalendar = Calendar.getInstance()
    private val dayOfYear = nowCalendar.get(Calendar.DAY_OF_YEAR)
    private val year = nowCalendar.get(Calendar.YEAR)
    private val dateLabel = SimpleDateFormat("EEE, MMM d", Locale.getDefault()).format(nowCalendar.time)

    private fun currentDateKey(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}-${cal.get(Calendar.DAY_OF_YEAR)}"
    }

    private fun effectiveCracksToday(prefs: UserPreferences): Int =
        if (prefs.cookieCrackDate == currentDateKey()) prefs.cookieCracksToday else 0

    companion object {
        const val MAX_DAILY_COOKIES = 3
    }

    val uiState: StateFlow<SourZodiacUiState> = combine(
        repository.preferencesFlow,
        combine(_cookieSalt, _cookieCrackCount, _sessionOmenSeed) { s, c, os -> Triple(s, c, os) },
        combine(_clashSignA, _clashSignB, _clashSalt) { a, b, cs -> Triple(a, b, cs) },
        combine(_signSearchQuery, _selectedDossierSign) { q, d -> q to d },
        combine(_showBirthYearPicker, _showSettings, _hasNotifPermission) { picker, settings, perm ->
            Triple(picker, settings, perm)
        },
    ) { prefs, (salt, cracks, omenSeed), (signAOpt, signB, clashSalt), (query, dossier), (picker, settings, perm) ->
        val signA = signAOpt ?: prefs.sign
        val localizedDate = SimpleDateFormat("EEE, MMM d", Locale.forLanguageTag(prefs.language.code))
            .format(nowCalendar.time)
        val forecast = RoastEngine.getDailyForecast(
            sign = prefs.sign,
            element = prefs.element,
            intensity = prefs.intensity,
            dayOfYear = dayOfYear,
            year = year,
            dateLabel = localizedDate,
            language = prefs.language,
            omenSeed = omenSeed,
        )
        val feed = RoastEngine.getRoastFeed(prefs.sign, prefs.intensity, dayOfYear, prefs.language)
        val todayCracks = effectiveCracksToday(prefs)
        val cookie = RoastEngine.crackFortuneCookie(
            sessionSeed = salt + prefs.sign.ordinal * 13,
            step = cracks + todayCracks,
            language = prefs.language,
        )
        val compat = RoastEngine.getCompatibility(signA, signB, prefs.language, clashSalt)

        SourZodiacUiState(
            prefs = prefs,
            forecast = forecast,
            roastFeed = feed,
            currentCookieText = cookie,
            cookieCrackCount = cracks,
            cookieCracksToday = todayCracks,
            cookieLimitReached = todayCracks >= MAX_DAILY_COOKIES,
            clashSignA = signA,
            clashSignB = signB,
            compatibility = compat,
            signSearchQuery = query,
            selectedDossierSign = dossier,
            showBirthYearPicker = picker,
            showSettings = settings,
            hasNotificationPermission = perm,
            prefsLoaded = true,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SourZodiacUiState(
            forecast = RoastEngine.getDailyForecast(
                ZodiacSign.DRAGON,
                UserPreferences().element,
                RoastIntensity.BRUTAL,
                dayOfYear,
                year,
                dateLabel,
            ),
            roastFeed = RoastEngine.getRoastFeed(ZodiacSign.DRAGON, RoastIntensity.BRUTAL, dayOfYear),
            currentCookieText = RoastEngine.crackFortuneCookie(dayOfYear),
        ),
    )

    init {
        RoastNotifier.ensureChannel(application)
    }

    fun refreshNotificationPermission() {
        _hasNotifPermission.value = RoastNotifier.hasNotificationPermission(getApplication())
    }

    fun selectTab(tab: AppTab) {
        _currentTab.value = tab
    }

    fun openSettings() {
        _showSettings.value = true
    }

    fun closeSettings() {
        _showSettings.value = false
    }

    fun openBirthYearPicker() {
        _showBirthYearPicker.value = true
    }

    fun closeBirthYearPicker() {
        _showBirthYearPicker.value = false
    }

    fun selectBirthYear(year: Int) {
        viewModelScope.launch {
            repository.updateBirthYear(year)
            _showBirthYearPicker.value = false
        }
    }

    fun selectSign(sign: ZodiacSign) {
        viewModelScope.launch {
            repository.updateSign(sign)
            _clashSignA.value = sign
            _showBirthYearPicker.value = false
        }
    }

    fun crackAnotherCookie(): Boolean {
        val currentState = uiState.value
        val todayKey = currentDateKey()
        val alreadyCracked = effectiveCracksToday(currentState.prefs)
        if (alreadyCracked >= MAX_DAILY_COOKIES) {
            return false
        }
        val nextCount = alreadyCracked + 1
        _cookieCrackCount.update { it + 1 }
        viewModelScope.launch {
            repository.updateCookieCracks(todayKey, nextCount)
        }
        return true
    }

    fun setIntensity(intensity: RoastIntensity) {
        viewModelScope.launch {
            repository.updateIntensity(intensity)
        }
    }

    fun setClashSigns(signA: ZodiacSign? = null, signB: ZodiacSign? = null) {
        if (signA != null) _clashSignA.value = signA
        if (signB != null) _clashSignB.value = signB
    }

    fun randomizeClash() {
        val all = ZodiacSign.entries
        val currentA = _clashSignA.value ?: uiState.value.prefs.sign
        val other = all.filter { it != currentA }.random()
        _clashSignA.value = all.random()
        _clashSignB.value = if (_clashSignA.value == other) all.first { it != other } else other
        _clashSalt.update { it + 1 }
    }

    fun updateSignSearch(query: String) {
        _signSearchQuery.value = query
    }

    fun openDossier(sign: ZodiacSign) {
        _selectedDossierSign.value = sign
    }

    fun closeDossier() {
        _selectedDossierSign.value = null
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateNotificationsEnabled(enabled)
            val current = uiState.value.prefs
            RoastScheduler.schedule(
                context = getApplication(),
                enabled = enabled,
                hour = current.notificationHour,
                minute = current.notificationMinute,
                frequency = current.frequency,
            )
        }
    }

    fun setNotificationTime(hour: Int, minute: Int) {
        viewModelScope.launch {
            repository.updateNotificationTime(hour, minute)
            val current = uiState.value.prefs
            if (current.notificationsEnabled) {
                RoastScheduler.schedule(
                    context = getApplication(),
                    enabled = true,
                    hour = hour,
                    minute = minute,
                    frequency = current.frequency,
                )
            }
        }
    }

    fun setFrequency(frequency: RoastFrequency) {
        viewModelScope.launch {
            repository.updateFrequency(frequency)
            val current = uiState.value.prefs
            if (current.notificationsEnabled) {
                RoastScheduler.schedule(
                    context = getApplication(),
                    enabled = true,
                    hour = current.notificationHour,
                    minute = current.notificationMinute,
                    frequency = frequency,
                )
            }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            repository.updateThemeMode(mode)
        }
    }

    fun setLanguage(language: com.example.data.AppLanguage) {
        viewModelScope.launch {
            repository.updateLanguage(language)
        }
    }

    fun completeOnboarding(birthYear: Int) {
        viewModelScope.launch {
            repository.updateBirthYear(birthYear)
            repository.setOnboardingCompleted(true)
        }
    }

    fun replayOnboarding() {
        viewModelScope.launch {
            _showSettings.value = false
            repository.setOnboardingCompleted(false)
        }
    }

    fun sendImmediateRoastNotification(): Boolean {
        val current = uiState.value.prefs
        val sent = RoastNotifier.showRoastNotification(
            context = getApplication(),
            sign = current.sign,
            intensity = current.intensity,
            language = current.language,
        )
        refreshNotificationPermission()
        return sent
    }
}
