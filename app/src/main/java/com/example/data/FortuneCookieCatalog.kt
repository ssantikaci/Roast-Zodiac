package com.example.data

import kotlin.math.abs

data class CookieCategory(
    val openers: List<String>,
    val punchlines: List<String>,
)

data class LanguageCookieDeck(
    val standalone: List<String>,
    val categories: List<CookieCategory>,
) {
    /** Total number of distinct fortune cookie messages available in this language. */
    val totalCount: Int
        get() = standalone.size + categories.sumOf { it.openers.size * it.punchlines.size }

    fun pick(sessionSeed: Int, step: Int): String {
        val catCount = categories.size
        if (catCount == 0) {
            return standalone[abs(sessionSeed + step) % standalone.size]
        }
        val safeSeed = abs(sessionSeed)
        val safeStep = abs(step)
        val index = safeSeed + safeStep

        // Every 7th slot draws a standalone classic; the other 6 rotate through distinct categories
        // so back-to-back cracks never share the same theme, opener, or punchline.
        val cycleSize = catCount + 1
        val slot = (safeStep + (safeSeed % cycleSize)) % cycleSize
        if (slot == catCount && standalone.isNotEmpty()) {
            val sIdx = ((safeSeed / cycleSize) + (safeStep / cycleSize) * 3) % standalone.size
            return standalone[sIdx]
        }

        val category = categories[slot % catCount]
        val oCount = category.openers.size
        val pCount = category.punchlines.size
        val round = index / cycleSize
        // Coprime-offset walk ensures openers and punchlines don't repeat consecutively.
        val openerIdx = (safeSeed + round * 3 + slot * 7) % oCount
        val punchIdx = (safeSeed * 5 + round * 7 + slot * 11 + (round / oCount)) % pCount
        return "${category.openers[openerIdx]} ${category.punchlines[punchIdx]}"
    }

    /** Materializes all unique messages (used by unit checks / verification). */
    fun allMessages(): List<String> = buildList(totalCount) {
        addAll(standalone)
        for (cat in categories) {
            for (o in cat.openers) {
                for (p in cat.punchlines) {
                    add("$o $p")
                }
            }
        }
    }
}

object FortuneCookieCatalog {
    fun deckFor(language: AppLanguage): LanguageCookieDeck = when (language) {
        AppLanguage.TURKISH -> FortuneCookiesTr.deck
        AppLanguage.ENGLISH -> FortuneCookiesEn.deck
        AppLanguage.SPANISH -> FortuneCookiesEs.deck
        AppLanguage.GERMAN -> FortuneCookiesDe.deck
    }

    fun pick(sessionSeed: Int, step: Int, language: AppLanguage): String =
        deckFor(language).pick(sessionSeed, step)

    fun totalCount(language: AppLanguage): Int = deckFor(language).totalCount
}
