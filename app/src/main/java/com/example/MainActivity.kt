package com.example

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.LocalAppStrings
import com.example.data.stringsFor
import com.example.notifications.RoastNotifier
import com.example.ui.components.BirthYearPickerSheet
import com.example.ui.components.LanguageMenuButton
import com.example.ui.screens.ClashScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.RoastsScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SignsScreen
import com.example.ui.screens.TodayScreen
import com.example.ui.theme.SourZodiacTheme
import com.example.viewmodel.AppTab
import com.example.viewmodel.SourZodiacViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: SourZodiacViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val strings = remember(uiState.prefs.language) { stringsFor(uiState.prefs.language) }

            CompositionLocalProvider(LocalAppStrings provides strings) {
                SourZodiacTheme(themeMode = uiState.prefs.themeMode) {
                    if (!uiState.prefsLoaded) {
                        androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize())
                    } else if (!uiState.prefs.hasCompletedOnboarding) {
                        OnboardingScreen(
                            currentLanguage = uiState.prefs.language,
                            initialYear = uiState.prefs.birthYear,
                            onSelectLanguage = viewModel::setLanguage,
                            onComplete = viewModel::completeOnboarding,
                        )
                    } else {
                        SourZodiacApp(viewModel = viewModel)
                    }
                }
            }
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val Destinations = listOf(
    NavDestination(AppTab.TODAY, Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_today"),
    NavDestination(AppTab.ROASTS, Icons.Filled.LocalFireDepartment, Icons.Outlined.LocalFireDepartment, "nav_roasts"),
    NavDestination(AppTab.CLASH, Icons.Filled.Bolt, Icons.Outlined.Bolt, "nav_clash"),
    NavDestination(AppTab.SIGNS, Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_signs"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SourZodiacApp(viewModel: SourZodiacViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val strings = LocalAppStrings.current

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()

    val labelForTab: (AppTab) -> String = { tab ->
        when (tab) {
            AppTab.TODAY -> strings.navToday
            AppTab.ROASTS -> strings.navRoasts
            AppTab.CLASH -> strings.navClash
            AppTab.SIGNS -> strings.navSigns
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        viewModel.refreshNotificationPermission()
        if (granted) {
            val sent = viewModel.sendImmediateRoastNotification()
            scope.launch {
                snackbarHostState.showSnackbar(
                    if (sent) strings.notifSentConfirmation else strings.notifPermissionDenied,
                )
            }
        } else {
            scope.launch {
                snackbarHostState.showSnackbar(strings.notifPermissionDenied)
            }
        }
    }

    val fireRoastNow: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !RoastNotifier.hasNotificationPermission(context)
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            val sent = viewModel.sendImmediateRoastNotification()
            scope.launch {
                snackbarHostState.showSnackbar(
                    if (sent) strings.notifSentConfirmation else strings.notifPermissionDenied,
                )
            }
        }
    }

    if (uiState.showSettings) {
        SettingsScreen(
            uiState = uiState,
            onBack = viewModel::closeSettings,
            onOpenSignPicker = viewModel::openBirthYearPicker,
            onToggleNotifications = { enabled ->
                if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    !RoastNotifier.hasNotificationPermission(context)
                ) {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
                viewModel.setNotificationsEnabled(enabled)
                scope.launch {
                    snackbarHostState.showSnackbar(
                        if (enabled) strings.notifScheduledMsg else strings.notifDisabledMsg,
                    )
                }
            },
            onTimeChange = { h, m ->
                viewModel.setNotificationTime(h, m)
                scope.launch {
                    snackbarHostState.showSnackbar(strings.notifScheduledMsg)
                }
            },
            onFrequencyChange = viewModel::setFrequency,
            onIntensityChange = viewModel::setIntensity,
            onThemeChange = viewModel::setThemeMode,
            onLanguageChange = viewModel::setLanguage,
            onReplayIntro = viewModel::replayOnboarding,
            onSendTestRoast = fireRoastNow,
        )
    } else {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = when (currentTab) {
                                    AppTab.TODAY -> strings.appTitle
                                    AppTab.ROASTS -> strings.roastsTitle
                                    AppTab.CLASH -> strings.clashTitle
                                    AppTab.SIGNS -> strings.signsTitle
                                },
                                style = MaterialTheme.typography.headlineMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                        actions = {
                            LanguageMenuButton(
                                currentLanguage = uiState.prefs.language,
                                onSelectLanguage = viewModel::setLanguage,
                            )
                            Spacer(Modifier.width(4.dp))
                            IconButton(
                                onClick = viewModel::openSettings,
                                modifier = Modifier.testTag("open_settings_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Settings,
                                    contentDescription = stringResource(R.string.cd_settings),
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background,
                            titleContentColor = MaterialTheme.colorScheme.onBackground,
                        ),
                    )
                },
                bottomBar = {
                    if (!useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        ) {
                            Destinations.forEach { dest ->
                                val selected = currentTab == dest.tab
                                val label = labelForTab(dest.tab)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis,
                                            textAlign = TextAlign.Center,
                                        )
                                    },
                                    alwaysShowLabel = true,
                                    modifier = Modifier.testTag(dest.testTag),
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                Row(modifier = Modifier.fillMaxSize()) {
                    if (useNavRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
                        ) {
                            Destinations.forEach { dest ->
                                val selected = currentTab == dest.tab
                                val label = labelForTab(dest.tab)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis,
                                            textAlign = TextAlign.Center,
                                        )
                                    },
                                    alwaysShowLabel = true,
                                    modifier = Modifier.testTag(dest.testTag),
                                )
                            }
                        }
                    }

                    AnimatedContent(
                        targetState = currentTab,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "tab_content",
                        modifier = Modifier.weight(1f),
                    ) { tab ->
                        when (tab) {
                            AppTab.TODAY -> TodayScreen(
                                uiState = uiState,
                                contentPadding = innerPadding,
                                onChangeSignClick = viewModel::openBirthYearPicker,
                                onCrackCookieClick = {
                                    viewModel.selectTab(AppTab.ROASTS)
                                },
                                onSendRoastNow = fireRoastNow,
                                onOpenSettings = viewModel::openSettings,
                            )

                            AppTab.ROASTS -> RoastsScreen(
                                uiState = uiState,
                                contentPadding = innerPadding,
                                onCrackCookie = {
                                    val cracked = viewModel.crackAnotherCookie()
                                    if (!cracked) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(strings.cookieLimitWarning)
                                        }
                                    }
                                },
                                onSelectIntensity = viewModel::setIntensity,
                                onSendRoastNow = fireRoastNow,
                            )

                            AppTab.CLASH -> ClashScreen(
                                uiState = uiState,
                                contentPadding = innerPadding,
                                onSelectSignA = { viewModel.setClashSigns(signA = it) },
                                onSelectSignB = { viewModel.setClashSigns(signB = it) },
                                onRandomize = viewModel::randomizeClash,
                            )

                            AppTab.SIGNS -> SignsScreen(
                                uiState = uiState,
                                contentPadding = innerPadding,
                                onSearchChange = viewModel::updateSignSearch,
                                onSignClick = viewModel::openDossier,
                                onDismissDossier = viewModel::closeDossier,
                                onRoastInClash = { sign ->
                                    viewModel.setClashSigns(signA = uiState.prefs.sign, signB = sign)
                                    viewModel.selectTab(AppTab.CLASH)
                                },
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.showBirthYearPicker) {
        BirthYearPickerSheet(
            currentYear = uiState.prefs.birthYear,
            currentSign = uiState.prefs.sign,
            language = uiState.prefs.language,
            onDismiss = viewModel::closeBirthYearPicker,
            onSelectYear = viewModel::selectBirthYear,
            onSelectSign = viewModel::selectSign,
        )
    }
}
