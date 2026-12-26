package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.LocalAppStrings
import com.example.data.RoastIntensity
import com.example.data.localizedDescription
import com.example.data.localizedShort
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.shareRoastText
import com.example.viewmodel.SourZodiacUiState
import com.example.viewmodel.SourZodiacViewModel

@Composable
fun RoastsScreen(
    uiState: SourZodiacUiState,
    contentPadding: PaddingValues,
    onCrackCookie: () -> Unit,
    onSelectIntensity: (RoastIntensity) -> Unit,
    onSendRoastNow: () -> Unit,
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val language = uiState.prefs.language

    val cookieScale = remember { Animatable(1f) }
    LaunchedEffect(uiState.cookieCrackCount) {
        if (uiState.cookieCrackCount > 0) {
            cookieScale.snapTo(0.92f)
            cookieScale.animateTo(1f, spring(dampingRatio = 0.45f, stiffness = 360f))
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                val previewPainter = if (LocalInspectionMode.current) {
                    painterResource(R.drawable.img_fortune_cookie_1798265471590)
                } else {
                    null
                }

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            scaleX = cookieScale.value
                            scaleY = cookieScale.value
                        },
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                                .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
                        ) {
                            AsyncImage(
                                model = R.drawable.img_fortune_cookie_1798265471590,
                                contentDescription = stringResource(R.string.cd_fortune_cookie),
                                placeholder = previewPainter,
                                error = previewPainter,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize(),
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color(0x2014100E), Color(0xCC14100E)),
                                        ),
                                    ),
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (uiState.cookieLimitReached) {
                                    MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.92f)
                                } else {
                                    Color(0xCC14100E)
                                },
                                border = BorderStroke(
                                    0.75.dp,
                                    if (uiState.cookieLimitReached) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        Color(0xFFE5B94C)
                                    },
                                ),
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(14.dp)
                                    .testTag("cookie_quota_badge"),
                            ) {
                                val remaining = (SourZodiacViewModel.MAX_DAILY_COOKIES - uiState.cookieCracksToday).coerceAtLeast(0)
                                Text(
                                    text = "${uiState.cookieCracksToday}/${SourZodiacViewModel.MAX_DAILY_COOKIES} • ${strings.cookieQuotaLabel}: $remaining",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (uiState.cookieLimitReached) {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    } else {
                                        Color(0xFFFFE08D)
                                    },
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }

                            AnimatedContent(
                                targetState = uiState.currentCookieText,
                                transitionSpec = { fadeIn() togetherWith fadeOut() },
                                label = "fortune_cookie_slip",
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .fillMaxWidth()
                                    .padding(18.dp),
                            ) { text ->
                                Text(
                                    text = "“$text”",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color(0xFFF6EFE2),
                                    fontStyle = FontStyle.Italic,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }

                        if (uiState.cookieLimitReached) {
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp)
                                    .padding(top = 14.dp)
                                    .testTag("cookie_limit_warning_banner"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.WarningAmber,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = strings.cookieLimitTitle,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                        )
                                        Text(
                                            text = strings.cookieLimitWarning,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Button(
                                onClick = onCrackCookie,
                                colors = if (uiState.cookieLimitReached) {
                                    ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                } else {
                                    ButtonDefaults.buttonColors()
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("crack_another_cookie_button"),
                            ) {
                                Icon(
                                    imageVector = if (uiState.cookieLimitReached) Icons.Default.WarningAmber else Icons.Default.Cookie,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    if (uiState.cookieLimitReached) strings.cookieButtonLocked else strings.crackAnother,
                                )
                            }
                            OutlinedButton(
                                onClick = { shareRoastText(context, "\"${uiState.currentCookieText}\"", strings.shareChooserTitle) },
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("share_cookie_button"),
                            ) {
                                Icon(
                                    Icons.Default.Share,
                                    contentDescription = stringResource(R.string.cd_share_roast),
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionEyebrow(text = strings.brutalityLevel)
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        RoastIntensity.entries.forEachIndexed { index, intensity ->
                            SegmentedButton(
                                selected = uiState.prefs.intensity == intensity,
                                onClick = { onSelectIntensity(intensity) },
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index,
                                    count = RoastIntensity.entries.size,
                                ),
                                modifier = Modifier.testTag("intensity_chip_${intensity.name.lowercase()}"),
                            ) {
                                Text(intensity.localizedShort(language))
                            }
                        }
                    }
                    Text(
                        text = uiState.prefs.intensity.localizedDescription(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item {
                Button(
                    onClick = onSendRoastNow,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("roasts_fire_notification_button"),
                ) {
                    Icon(Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(strings.roastMeNow)
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}
