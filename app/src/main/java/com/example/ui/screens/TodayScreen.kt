package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Paid
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.DailyForecast
import com.example.data.InfamousFigure
import com.example.data.LocalAppStrings
import com.example.data.LocalizedRoastContent
import com.example.data.PersonalizedAnalysis
import com.example.data.SnarkMeter
import com.example.data.localizedName
import com.example.data.localizedShort
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.SnarkProgressBar
import com.example.ui.components.SnarkScoreColor
import com.example.ui.components.ZodiacSeal
import com.example.ui.components.shareRoastText
import com.example.ui.theme.elementSealColors
import com.example.viewmodel.SourZodiacUiState

@Composable
fun TodayScreen(
    uiState: SourZodiacUiState,
    contentPadding: PaddingValues,
    onChangeSignClick: () -> Unit,
    onCrackCookieClick: () -> Unit,
    onSendRoastNow: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val language = uiState.prefs.language
    val forecast = uiState.forecast ?: return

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
                SignIdentityHeader(
                    forecast = forecast,
                    birthYear = uiState.prefs.birthYear,
                    language = language,
                    intensityLabel = uiState.prefs.intensity.localizedShort(language),
                    onChangeSignClick = onChangeSignClick,
                )
            }

            forecast.analysis?.let { analysis ->
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionEyebrow(text = strings.personalizedAnalysisTitle)
                        PersonalizedAnalysisCard(
                            analysis = analysis,
                            element = forecast.element,
                        )
                    }
                }
            }

            item {
                HeroAlmanacCard(
                    forecast = forecast,
                    onShareClick = {
                        shareRoastText(
                            context,
                            "${forecast.sign.animalEmoji} ${forecast.sign.localizedName(language)} (${forecast.dateLabel})\n\n\"${forecast.headline}\"\n\n${forecast.prophecy}",
                            strings.shareChooserTitle,
                        )
                    },
                    onCrackCookieClick = onCrackCookieClick,
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionEyebrow(text = strings.damageReport)
                    DamageReportCard(meters = forecast.meters)
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionEyebrow(
                        text = strings.questionableOmens,
                        trailing = {
                            Text(
                                text = strings.omensRefreshHint,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                    )
                    OmensGrid(forecast = forecast)
                }
            }

            forecast.infamousFigure?.let { figure ->
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionEyebrow(text = strings.infamousSectionTitle)
                        InfamousFigureCard(
                            figure = figure,
                            userElement = forecast.element,
                            language = language,
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun SignIdentityHeader(
    forecast: DailyForecast,
    birthYear: Int,
    language: AppLanguage,
    intensityLabel: String,
    onChangeSignClick: () -> Unit,
) {
    val profile = LocalizedRoastContent.signProfile(forecast.sign, language)
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onChangeSignClick)
            .testTag("change_sign_header"),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ZodiacSeal(
                symbol = forecast.sign.animalEmoji,
                size = 48.dp,
                element = forecast.element,
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = "${forecast.sign.localizedName(language)} • ${forecast.element.localizedName(language)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = stringResource(R.string.cd_change_sign),
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = "$birthYear • ${profile.archetype}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Text(
                    text = intensityLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                )
            }
        }
    }
}

@Composable
private fun HeroAlmanacCard(
    forecast: DailyForecast,
    onShareClick: () -> Unit,
    onCrackCookieClick: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_almanac_1798265471612)
    } else {
        null
    }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
            ) {
                AsyncImage(
                    model = R.drawable.img_hero_almanac_1798265471612,
                    contentDescription = stringResource(R.string.cd_hero_almanac),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = 1.09f
                            scaleY = 1.09f
                        },
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xE814100E), Color(0xB314100E), Color(0x3014100E)),
                            ),
                        ),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0xC014100E)),
                            ),
                        ),
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xCC2B1C00),
                        border = BorderStroke(0.75.dp, Color(0xFFE5B94C)),
                    ) {
                        Text(
                            text = "${strings.dailyAlmanac} • ${forecast.dateLabel.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE08D),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(0.84f),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = forecast.lunarVibeTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFE5B94C),
                            fontStyle = FontStyle.Italic,
                        )
                        Text(
                            text = forecast.headline,
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color(0xFFF6EFE2),
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = forecast.prophecy,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Button(
                        onClick = onCrackCookieClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("hero_crack_cookie_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Cookie,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(strings.crackCookie)
                    }
                    OutlinedButton(
                        onClick = onShareClick,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("hero_share_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = stringResource(R.string.cd_share_roast),
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.share)
                    }
                }
            }
        }
    }
}

@Composable
private fun DamageReportCard(meters: List<SnarkMeter>) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            meters.forEachIndexed { idx, meter ->
                val icon = when (idx) {
                    0 -> Icons.Outlined.FavoriteBorder
                    1 -> Icons.Outlined.WorkOutline
                    2 -> Icons.Outlined.Paid
                    else -> Icons.Outlined.Psychology
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = meter.category,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Text(
                            text = "${meter.score}%",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = SnarkScoreColor(meter.score),
                        )
                    }
                    SnarkProgressBar(score = meter.score)
                    Text(
                        text = meter.verdict,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun OmensGrid(forecast: DailyForecast) {
    val strings = LocalAppStrings.current
    val omens = forecast.omens
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OmenTile(
                icon = Icons.Outlined.AutoAwesome,
                label = strings.luckyObject,
                value = omens.luckyObject,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f),
            )
            OmenTile(
                icon = Icons.Default.Palette,
                label = strings.luckyColor,
                value = omens.luckyColor,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OmenTile(
                icon = Icons.Default.WarningAmber,
                label = strings.avoidToday,
                value = omens.avoidToday,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f),
            )
            OmenTile(
                icon = Icons.Default.Schedule,
                label = strings.leastTerribleHour,
                value = omens.leastTerribleHour,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun OmenTile(
    icon: ImageVector,
    label: String,
    value: String,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun PersonalizedAnalysisCard(
    analysis: PersonalizedAnalysis,
    element: com.example.data.ZodiacElement,
) {
    val elemColors = elementSealColors(element)
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, elemColors.border.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("personalized_analysis_card"),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = analysis.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            analysis.paragraphs.forEach { paragraph ->
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun InfamousFigureCard(
    figure: InfamousFigure,
    userElement: com.example.data.ZodiacElement,
    language: AppLanguage,
) {
    val strings = LocalAppStrings.current
    val exactMatch = figure.element == userElement
    val elemColors = elementSealColors(figure.element)

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, elemColors.border.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("infamous_figure_card"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ZodiacSeal(
                    symbol = figure.sign.animalEmoji,
                    size = 52.dp,
                    element = figure.element,
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.HistoryEdu,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "${figure.name} (${figure.birthYear})",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    Text(
                        text = figure.era,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = elemColors.container.copy(alpha = 0.72f),
                border = BorderStroke(0.75.dp, elemColors.border.copy(alpha = 0.6f)),
            ) {
                val badgeText = if (exactMatch) {
                    "${figure.element.symbol} ${strings.infamousExactMatch} • ${figure.element.localizedName(language)}"
                } else {
                    "${figure.element.symbol} ${strings.infamousSignMatch} • ${figure.element.localizedName(language)} ${figure.sign.localizedName(language)}"
                }
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = strings.infamousWhyLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = figure.notoriousFor,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = strings.infamousVerdictLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                )
                Text(
                    text = figure.roastConnection,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

fun formatTime(hour: Int, minute: Int): String {
    val amPm = if (hour >= 12) "PM" else "AM"
    val h12 = when {
        hour == 0 -> 12
        hour > 12 -> hour - 12
        else -> hour
    }
    return "%d:%02d %s".format(h12, minute, amPm)
}
