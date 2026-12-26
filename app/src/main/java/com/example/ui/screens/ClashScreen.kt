package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.LocalAppStrings
import com.example.data.ZodiacElement
import com.example.data.ZodiacElementsCatalog
import com.example.data.ZodiacSign
import com.example.data.localizedName
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.SnarkProgressBar
import com.example.ui.components.SnarkScoreColor
import com.example.ui.components.ZodiacSeal
import com.example.ui.components.shareRoastText
import com.example.viewmodel.SourZodiacUiState

@Composable
fun ClashScreen(
    uiState: SourZodiacUiState,
    contentPadding: PaddingValues,
    onSelectSignA: (ZodiacSign) -> Unit,
    onSelectSignB: (ZodiacSign) -> Unit,
    onRandomize: () -> Unit,
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val language = uiState.prefs.language
    val compat = uiState.compatibility
    val animatedScore by animateIntAsState(
        targetValue = compat.score,
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 200f),
        label = "compat_score_anim",
    )

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_compat_duel_1798265473031)
    } else {
        null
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
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(MaterialTheme.shapes.large),
                    ) {
                        AsyncImage(
                            model = R.drawable.img_compat_duel_1798265473031,
                            contentDescription = stringResource(R.string.cd_compat_duel),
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
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0x2814100E), Color(0xD814100E)),
                                    ),
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = strings.clashTitle,
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color(0xFFF6EFE2),
                            )
                            Text(
                                text = strings.clashSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE5D8C5),
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionEyebrow(text = strings.firstSuspect)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ZodiacSign.entries) { sign ->
                            val selected = sign == uiState.clashSignA
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectSignA(sign) },
                                label = { Text("${sign.animalEmoji} ${sign.localizedName(language)}") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                ),
                                modifier = Modifier.testTag("clash_a_${sign.name.lowercase()}"),
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionEyebrow(text = strings.secondSuspect)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ZodiacSign.entries) { sign ->
                            val selected = sign == uiState.clashSignB
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectSignB(sign) },
                                label = { Text("${sign.animalEmoji} ${sign.localizedName(language)}") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                ),
                                modifier = Modifier.testTag("clash_b_${sign.name.lowercase()}"),
                            )
                        }
                    }
                }
            }

            item {
                AnimatedContent(
                    targetState = compat,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "compat_verdict",
                ) { current ->
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, SnarkScoreColor(current.score).copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    val elemA = if (current.signA == uiState.prefs.sign) uiState.prefs.element else ZodiacElementsCatalog.fixedElement(current.signA)
                                    val elemB = if (current.signB == uiState.prefs.sign) uiState.prefs.element else ZodiacElementsCatalog.fixedElement(current.signB)
                                    ZodiacSeal(symbol = current.signA.animalEmoji, size = 44.dp, element = elemA)
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                    )
                                    ZodiacSeal(
                                        symbol = current.signB.animalEmoji,
                                        size = 44.dp,
                                        element = elemB,
                                    )
                                }
                                Text(
                                    text = "$animatedScore%",
                                    style = MaterialTheme.typography.displayMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SnarkScoreColor(current.score),
                                )
                            }

                            SnarkProgressBar(score = current.score)

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = SnarkScoreColor(current.score).copy(alpha = 0.16f),
                            ) {
                                Text(
                                    text = current.label.uppercase(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SnarkScoreColor(current.score),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                )
                            }

                            Text(
                                text = current.summary,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                            )

                            ClashDetailRow(Icons.Outlined.Forum, strings.firstArgument, current.firstArgument)
                            ClashDetailRow(Icons.Outlined.ThumbUp, strings.bestCase, current.bestCase)
                            ClashDetailRow(Icons.Outlined.WarningAmber, strings.worstCase, current.worstCase)
                            ClashDetailRow(Icons.Outlined.BrokenImage, strings.howItEnds, current.howItEnds)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Button(
                                    onClick = onRandomize,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("clash_randomize_button"),
                                ) {
                                    Icon(
                                        Icons.Default.Casino,
                                        contentDescription = stringResource(R.string.cd_randomize_clash),
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(strings.randomize)
                                }
                                OutlinedButton(
                                    onClick = {
                                        shareRoastText(
                                            context,
                                            "${current.signA.localizedName(language)} vs ${current.signB.localizedName(language)}: ${current.score}% — ${current.label}\n${current.summary}",
                                            strings.shareChooserTitle,
                                        )
                                    },
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("clash_share_button"),
                                ) {
                                    Icon(
                                        Icons.Default.Share,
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

            item {
                val userSign = uiState.prefs.sign
                val worst = ZodiacSign.fromNameOrDefault(userSign.worstMatchName)
                val best = ZodiacSign.fromNameOrDefault(userSign.leastAwfulMatchName)

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionEyebrow(text = "${strings.quickMatchupsPrefix} ${userSign.localizedName(language).uppercase()}")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        QuickMatchCard(
                            label = strings.worstNemesis,
                            sign = worst,
                            element = ZodiacElementsCatalog.fixedElement(worst),
                            signName = worst.localizedName(language),
                            accent = MaterialTheme.colorScheme.primary,
                            onClick = {
                                onSelectSignA(userSign)
                                onSelectSignB(worst)
                            },
                            modifier = Modifier.weight(1f),
                        )
                        QuickMatchCard(
                            label = strings.leastAwful,
                            sign = best,
                            element = ZodiacElementsCatalog.fixedElement(best),
                            signName = best.localizedName(language),
                            accent = MaterialTheme.colorScheme.secondary,
                            onClick = {
                                onSelectSignA(userSign)
                                onSelectSignB(best)
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun ClashDetailRow(
    icon: ImageVector,
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(18.dp),
        )
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun QuickMatchCard(
    label: String,
    sign: ZodiacSign,
    element: ZodiacElement,
    signName: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = modifier.clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ZodiacSeal(
                symbol = sign.animalEmoji,
                size = 40.dp,
                element = element,
            )
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent,
                )
                Text(
                    text = signName,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}
