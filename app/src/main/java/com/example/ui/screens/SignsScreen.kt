package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.LocalAppStrings
import com.example.data.LocalizedRoastContent
import com.example.data.ZodiacElement
import com.example.data.ZodiacElementsCatalog
import com.example.data.ZodiacSign
import com.example.data.localizedName
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.ZodiacSeal
import com.example.ui.components.shareRoastText
import com.example.ui.theme.elementSealColors
import com.example.viewmodel.SourZodiacUiState

@Composable
fun SignsScreen(
    uiState: SourZodiacUiState,
    contentPadding: PaddingValues,
    onSearchChange: (String) -> Unit,
    onSignClick: (ZodiacSign) -> Unit,
    onDismissDossier: () -> Unit,
    onRoastInClash: (ZodiacSign) -> Unit,
) {
    val strings = LocalAppStrings.current
    val language = uiState.prefs.language
    val query = uiState.signSearchQuery.trim()
    val filteredSigns = remember(query, language) {
        if (query.isEmpty()) {
            ZodiacSign.entries
        } else {
            ZodiacSign.entries.filter { sign ->
                val profile = LocalizedRoastContent.signProfile(sign, language)
                sign.localizedName(language).contains(query, ignoreCase = true) ||
                    sign.displayName.contains(query, ignoreCase = true) ||
                    profile.archetype.contains(query, ignoreCase = true) ||
                    profile.oneLineRoast.contains(query, ignoreCase = true) ||
                    sign.yearsSample.contains(query, ignoreCase = true) ||
                    profile.flaws.any { it.contains(query, ignoreCase = true) }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 156.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionEyebrow(text = strings.signsTitle.uppercase())
                    OutlinedTextField(
                        value = uiState.signSearchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text(strings.signsSearchHint) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        trailingIcon = if (uiState.signSearchQuery.isNotEmpty()) {
                            {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Default.Clear, contentDescription = stringResource(R.string.cd_close_sheet))
                                }
                            }
                        } else null,
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("signs_search_input"),
                    )
                }
            }

            if (query.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    ElementsGuideSection(
                        language = language,
                        userElement = uiState.prefs.element,
                    )
                }
            }

            if (filteredSigns.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = strings.signsEmpty,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(24.dp),
                        )
                    }
                }
            } else {
                items(filteredSigns, key = { it.name }) { sign ->
                    val isUserSign = sign == uiState.prefs.sign
                    val sealElement = if (isUserSign) uiState.prefs.element else ZodiacElementsCatalog.fixedElement(sign)
                    SignGridCard(
                        sign = sign,
                        element = sealElement,
                        language = language,
                        isCurrentUserSign = isUserSign,
                        onClick = { onSignClick(sign) },
                    )
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }) { Spacer(Modifier.height(12.dp)) }
        }
    }

    uiState.selectedDossierSign?.let { sign ->
        val dossierElement = if (sign == uiState.prefs.sign) uiState.prefs.element else ZodiacElementsCatalog.fixedElement(sign)
        SignDossierSheet(
            sign = sign,
            element = dossierElement,
            language = language,
            onDismiss = onDismissDossier,
            onRoastInClash = {
                onDismissDossier()
                onRoastInClash(sign)
            },
        )
    }
}

@Composable
private fun SignGridCard(
    sign: ZodiacSign,
    element: ZodiacElement,
    language: AppLanguage,
    isCurrentUserSign: Boolean,
    onClick: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val profile = LocalizedRoastContent.signProfile(sign, language)
    Surface(
        shape = MaterialTheme.shapes.large,
        color = if (isCurrentUserSign) {
            MaterialTheme.colorScheme.surfaceContainerHigh
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
        border = BorderStroke(
            width = if (isCurrentUserSign) 1.5.dp else 1.dp,
            color = if (isCurrentUserSign) {
                MaterialTheme.colorScheme.tertiary
            } else {
                MaterialTheme.colorScheme.outlineVariant
            },
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("sign_card_${sign.name.lowercase()}"),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                ZodiacSeal(
                    symbol = sign.animalEmoji,
                    size = 44.dp,
                    element = element,
                )
                if (isCurrentUserSign) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                    ) {
                        Text(
                            text = strings.youBadge,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                        )
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = sign.localizedName(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = profile.archetype,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = profile.oneLineRoast,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SignDossierSheet(
    sign: ZodiacSign,
    element: ZodiacElement,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onRoastInClash: () -> Unit,
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val profile = LocalizedRoastContent.signProfile(sign, language)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                ZodiacSeal(
                    symbol = sign.animalEmoji,
                    size = 56.dp,
                    element = element,
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${sign.localizedName(language)} (${sign.pinyin})",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = profile.archetype,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary,
                    )
                    Text(
                        text = "${strings.yearsPrefix}: ${sign.yearsSample}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = stringResource(R.string.cd_close_sheet))
                }
            }

            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "“${profile.oneLineRoast}”",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp),
                )
            }

            DossierBulletBlock(strings.backhandedStrengths, profile.strengths, MaterialTheme.colorScheme.secondary)
            DossierBulletBlock(strings.fatalFlaws, profile.flaws, MaterialTheme.colorScheme.primary)

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(strings.secretFear, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                Text(profile.secretFear, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(strings.careerDestiny, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                Text(profile.careerDestiny, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            val subTraits = remember(sign, language) { ZodiacElementsCatalog.polarityAndMeta(sign, language) }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.subTraitsTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                )
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SubTraitRow(label = strings.polarityLabel, value = subTraits.polarityLabel)
                        SubTraitRow(
                            label = strings.fixedElementLabel,
                            value = "${subTraits.fixedElement.symbol} ${subTraits.fixedElement.localizedName(language)}",
                        )
                        SubTraitRow(label = strings.luckyNumbersLabel, value = subTraits.luckyNumbers)
                        SubTraitRow(label = strings.luckyDirectionLabel, value = subTraits.luckyDirection)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.elementVariantsTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                )
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    ZodiacElement.entries.forEach { elem ->
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Text(
                                    text = "${elem.symbol} ${elem.localizedName(language)}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.widthIn(min = 78.dp),
                                )
                                Text(
                                    text = ZodiacElementsCatalog.elementEffectOnSign(elem, sign, language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onRoastInClash,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("dossier_clash_button"),
                ) {
                    Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("${strings.clashWithPrefix} ${sign.localizedName(language)}")
                }
                OutlinedButton(
                    onClick = {
                        shareRoastText(
                            context,
                            "${sign.animalEmoji} ${sign.localizedName(language)} — ${profile.archetype}\n${profile.oneLineRoast}\n${profile.flaws.first()}",
                            strings.shareChooserTitle,
                        )
                    },
                    modifier = Modifier.height(48.dp),
                ) {
                    Icon(Icons.Default.Share, contentDescription = stringResource(R.string.cd_share_roast), modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun DossierBulletBlock(
    title: String,
    items: List<String>,
    accent: androidx.compose.ui.graphics.Color,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text = title, style = MaterialTheme.typography.labelSmall, color = accent)
        items.forEach { item ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                Text("•", color = accent, style = MaterialTheme.typography.bodyMedium)
                Text(item, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Composable
private fun SubTraitRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun ElementsGuideSection(
    language: AppLanguage,
    userElement: ZodiacElement,
) {
    val strings = LocalAppStrings.current
    val guides = remember(language) { ZodiacElementsCatalog.elementGuides(language) }
    var selectedElement by remember(userElement) { mutableStateOf(userElement) }
    val selectedGuide = guides.firstOrNull { it.element == selectedElement } ?: guides.first()
    val selectedColors = elementSealColors(selectedElement)

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, selectedColors.border.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("elements_guide_section"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                SectionEyebrow(text = strings.elementsSectionTitle.uppercase())
                Text(
                    text = strings.elementsIntroNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(guides, key = { it.element.name }) { guide ->
                    val isSelected = guide.element == selectedElement
                    val isUserElem = guide.element == userElement
                    val chipColors = elementSealColors(guide.element)
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedElement = guide.element },
                        label = {
                            Text(
                                text = if (isUserElem) {
                                    "${guide.element.symbol} ${guide.name} •"
                                } else {
                                    "${guide.element.symbol} ${guide.name}"
                                },
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = chipColors.container,
                            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            selectedBorderColor = chipColors.border,
                        ),
                        modifier = Modifier.testTag("element_chip_${guide.element.name.lowercase()}"),
                    )
                }
            }

            Surface(
                shape = MaterialTheme.shapes.medium,
                color = selectedColors.container.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, selectedColors.border.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "${selectedGuide.element.symbol} ${selectedGuide.name}",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                        ) {
                            Text(
                                text = "${strings.yearDigitsLabel}: ${selectedGuide.element.lastDigits}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            )
                        }
                    }

                    Text(
                        text = "“${selectedGuide.tagline}”",
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.tertiary,
                    )

                    Text(
                        text = selectedGuide.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    DossierBulletBlock(
                        title = strings.elementTraitsLabel,
                        items = selectedGuide.traits,
                        accent = MaterialTheme.colorScheme.secondary,
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = strings.elementBalanceLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = selectedGuide.balanceTip,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }
}
