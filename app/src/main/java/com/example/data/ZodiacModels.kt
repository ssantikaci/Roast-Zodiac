package com.example.data

import com.example.ui.theme.ThemeMode

enum class AppLanguage(val code: String, val nativeName: String, val shortCode: String) {
    ENGLISH("en", "English", "EN"),
    SPANISH("es", "Español", "ES"),
    GERMAN("de", "Deutsch", "DE"),
    TURKISH("tr", "Türkçe", "TR"),
    ;

    companion object {
        fun fromCodeOrDefault(code: String?): AppLanguage =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) || it.name.equals(code, ignoreCase = true) }
                ?: ENGLISH
    }
}

enum class ZodiacElement(val displayName: String, val symbol: String, val lastDigits: String, val snarkTag: String) {
    WOOD("Wood", "🌳", "4, 5", "Chronically growing laterally"),
    FIRE("Fire", "🔥", "6, 7", "Impulse disguised as passion"),
    EARTH("Earth", "⛰️", "8, 9", "Stubborn with better branding"),
    METAL("Metal", "⚙️", "0, 1", "Allergic to asking for directions"),
    WATER("Water", "💧", "2, 3", "Overthinking at Olympic depth"),
}

enum class ZodiacSign(
    val displayName: String,
    val animalEmoji: String,
    val pinyin: String,
    val archetype: String,
    val oneLineRoast: String,
    val yearsSample: String,
    val backhandedStrengths: List<String>,
    val fatalFlaws: List<String>,
    val secretFear: String,
    val careerDestiny: String,
    val worstMatchName: String,
    val leastAwfulMatchName: String,
    val accentHexIndex: Int,
) {
    RAT(
        displayName = "Rat",
        animalEmoji = "🐀",
        pinyin = "Shǔ",
        archetype = "Opportunistic Overachiever",
        oneLineRoast = "Treats every group chat like a networking event with snacks.",
        yearsSample = "1972, 1984, 1996, 2008, 2020",
        backhandedStrengths = listOf(
            "Resourceful (knows where the free food is)",
            "Sharp memory (for minor slights from 2014)",
            "Charming (when they need a ride)",
        ),
        fatalFlaws = listOf(
            "Hoards tabs, grudges, and expired coupons",
            "Refuses to split the bill evenly",
            "Suspiciously proud of doing the bare minimum quickly",
        ),
        secretFear = "Paying full retail price for anything.",
        careerDestiny = "Middle manager who forwards emails with 'Per my last note.'",
        worstMatchName = "Horse",
        leastAwfulMatchName = "Dragon",
        accentHexIndex = 0,
    ),
    OX(
        displayName = "Ox",
        animalEmoji = "🐂",
        pinyin = "Niú",
        archetype = "Load-Bearing Martyr",
        oneLineRoast = "Will silently carry the whole team, then hold it against them forever.",
        yearsSample = "1973, 1985, 1997, 2009, 2021",
        backhandedStrengths = listOf(
            "Dependable (too stubborn to quit)",
            "Patient (like a volcano waiting for Wi-Fi)",
            "Grounded (emotionally immovable since 2009)",
        ),
        fatalFlaws = listOf(
            "Thinks compromise is a personality defect",
            "Replies 'fine' in a font that feels illegal",
            "Takes 14 business days to change an opinion",
        ),
        secretFear = "Spontaneous plans announced after 6 PM.",
        careerDestiny = "The only person who knows how the spreadsheet actually works.",
        worstMatchName = "Goat",
        leastAwfulMatchName = "Rooster",
        accentHexIndex = 1,
    ),
    TIGER(
        displayName = "Tiger",
        animalEmoji = "🐅",
        pinyin = "Hǔ",
        archetype = "Main Character Hazard",
        oneLineRoast = "Mistakes sheer volume and sudden life pivots for a coherent plan.",
        yearsSample = "1974, 1986, 1998, 2010, 2022",
        backhandedStrengths = listOf(
            "Fearless (skipped reading the contract)",
            "Magnetic (mostly to drama)",
            "Bold (volunteers everyone else too)",
        ),
        fatalFlaws = listOf(
            "Allergic to instructions and speed limits",
            "Starts seven hobbies before Tuesday lunch",
            "Apologizes like it's an extreme sport",
        ),
        secretFear = "Being mildly ordinary on a Wednesday.",
        careerDestiny = "Founder of a startup whose logo took longer than the product.",
        worstMatchName = "Monkey",
        leastAwfulMatchName = "Dog",
        accentHexIndex = 0,
    ),
    RABBIT(
        displayName = "Rabbit",
        animalEmoji = "🐇",
        pinyin = "Tù",
        archetype = "Velvet Anxiety",
        oneLineRoast = "Looks serene while quietly rehearsing an escape route through the patio.",
        yearsSample = "1975, 1987, 1999, 2011, 2023",
        backhandedStrengths = listOf(
            "Diplomatic (agrees with everyone to avoid sweating)",
            "Tasteful (judges your apartment lighting silently)",
            "Gentle (until their snack goes missing)",
        ),
        fatalFlaws = listOf(
            "Ghosts plans 20 minutes before arrival",
            "Over-romanticizes staying in bed",
            "Translates mild feedback into a personal tragedy",
        ),
        secretFear = "A phone call that wasn't preceded by a text.",
        careerDestiny = "Curator of vibes and impeccably formatted excuse notes.",
        worstMatchName = "Rooster",
        leastAwfulMatchName = "Pig",
        accentHexIndex = 1,
    ),
    DRAGON(
        displayName = "Dragon",
        animalEmoji = "🐉",
        pinyin = "Lóng",
        archetype = "Delusional Royalty",
        oneLineRoast = "The only mythical creature in the room and refuses to let anyone forget it.",
        yearsSample = "1976, 1988, 2000, 2012, 2024",
        backhandedStrengths = listOf(
            "Charismatic (in large, echoing auditoriums)",
            "Ambitious (wants applause before the draft is done)",
            "Generous (mostly with unsolicited advice)",
        ),
        fatalFlaws = listOf(
            "Treats gentle criticism like high treason",
            "Starts every story with a dramatic pause",
            "Forgets peasants have schedules too",
        ),
        secretFear = "Someone else getting the bigger slice of praise.",
        careerDestiny = "Keynote speaker who only needed one slide and three ego boosts.",
        worstMatchName = "Dog",
        leastAwfulMatchName = "Monkey",
        accentHexIndex = 2,
    ),
    SNAKE(
        displayName = "Snake",
        animalEmoji = "🐍",
        pinyin = "Shé",
        archetype = "Passive-Aggressive Oracle",
        oneLineRoast = "Already knows your secret, judges your posture, and says nothing till Friday.",
        yearsSample = "1977, 1989, 2001, 2013, 2025",
        backhandedStrengths = listOf(
            "Intuitive (suspects everyone equally)",
            "Composed (even while plotting minor inconveniences)",
            "Eloquent (can end an argument with one raised brow)",
        ),
        fatalFlaws = listOf(
            "Reads messages, waits 9 hours for mystery",
            "Never forgets, rarely clarifies",
            "Treats small talk like manual labor",
        ),
        secretFear = "Being visibly excited about something mainstream.",
        careerDestiny = "Consultant who charges double just to say 'I told you so.'",
        worstMatchName = "Pig",
        leastAwfulMatchName = "Ox",
        accentHexIndex = 1,
    ),
    HORSE(
        displayName = "Horse",
        animalEmoji = "🐎",
        pinyin = "Mǎ",
        archetype = "Runaway Commitment-Phobe",
        oneLineRoast = "Will promise you the horizon, then sprint away from a 15-minute dentist call.",
        yearsSample = "1978, 1990, 2002, 2014, 2026",
        backhandedStrengths = listOf(
            "Energetic (especially after midnight)",
            "Honest (brutally, while walking out the door)",
            "Independent (refuses help even when clearly lost)",
        ),
        fatalFlaws = listOf(
            "Leaves projects at 78% permanently",
            "Treats routine as a human rights violation",
            "Says 'let's catch up soon' and vanishes for 3 years",
        ),
        secretFear = "A joint calendar with recurring Tuesday dinners.",
        careerDestiny = "Digital nomad who spends half the trip hunting outlets.",
        worstMatchName = "Rat",
        leastAwfulMatchName = "Tiger",
        accentHexIndex = 0,
    ),
    GOAT(
        displayName = "Goat",
        animalEmoji = "🐐",
        pinyin = "Yáng",
        archetype = "Artistic Calamity",
        oneLineRoast = "Deeply moved by clouds, completely undone by a minor grocery shortage.",
        yearsSample = "1979, 1991, 2003, 2015, 2027",
        backhandedStrengths = listOf(
            "Creative (turns minor errands into opera)",
            "Empathetic (adopts everyone else's chaos too)",
            "Aesthetic (owns six candles, zero batteries)",
        ),
        fatalFlaws = listOf(
            "Spends money as an emotional coping strategy",
            "Needs three pep talks to reply to one email",
            "Changes personality slightly for every brunch",
        ),
        secretFear = "Harsh fluorescent lighting and firm deadlines.",
        careerDestiny = "Creative director of a mood board that never ships.",
        worstMatchName = "Ox",
        leastAwfulMatchName = "Rabbit",
        accentHexIndex = 2,
    ),
    MONKEY(
        displayName = "Monkey",
        animalEmoji = "🐒",
        pinyin = "Hóu",
        archetype = "Chaos Consultant",
        oneLineRoast = "Brilliant enough to solve the problem, bored enough to create a funnier one.",
        yearsSample = "1980, 1992, 2004, 2016, 2028",
        backhandedStrengths = listOf(
            "Quick-witted (talks their way out of parking tickets)",
            "Adaptable (thrives solely on improvised excuses)",
            "Inventive (finds shortcuts nobody asked for)",
        ),
        fatalFlaws = listOf(
            "Allergic to sincerity longer than 12 seconds",
            "Stirs the pot, then claims to hate soup",
            "Confuses cleverness with actual wisdom",
        ),
        secretFear = "Silence in a room with no Wi-Fi.",
        careerDestiny = "Loop-hole strategist and unrepentant group-chat instigator.",
        worstMatchName = "Tiger",
        leastAwfulMatchName = "Rat",
        accentHexIndex = 2,
    ),
    ROOSTER(
        displayName = "Rooster",
        animalEmoji = "🐓",
        pinyin = "Jī",
        archetype = "Loud Spreadsheet",
        oneLineRoast = "Wakes up ready to correct your grammar, your posture, and your timeline.",
        yearsSample = "1981, 1993, 2005, 2017, 2029",
        backhandedStrengths = listOf(
            "Punctual (judges your 2-minute delay loudly)",
            "Observant (spots the one crooked frame immediately)",
            "Immaculate (spent 40 minutes picking a 'casual' outfit)",
        ),
        fatalFlaws = listOf(
            "Offers critique as a love language",
            "Never lets a minor inaccuracy die in peace",
            "Shocked when people don't want a 5-point audit",
        ),
        secretFear = "Showing up wrinkled and unprepared.",
        careerDestiny = "Unpaid HOA president in spirit, regardless of actual job.",
        worstMatchName = "Rabbit",
        leastAwfulMatchName = "Snake",
        accentHexIndex = 0,
    ),
    DOG(
        displayName = "Dog",
        animalEmoji = "🐕",
        pinyin = "Gǒu",
        archetype = "Suspicious Saint",
        oneLineRoast = "Loyal to the end, provided you pass 17 unspoken moral vibe checks first.",
        yearsSample = "1982, 1994, 2006, 2018, 2030",
        backhandedStrengths = listOf(
            "Loyal (even to terrible TV shows and bad cafes)",
            "Principled (turns dinner into a courtroom drama)",
            "Protective (ready to fight an automated phone menu)",
        ),
        fatalFlaws = listOf(
            "Expects the worst and takes victory laps when right",
            "Cannot rest until every injustice is muttered about",
            "Terrified of optimism without paperwork",
        ),
        secretFear = "Finding out the neighbor actually is just friendly.",
        careerDestiny = "Ethics committee of one in an otherwise relaxed office.",
        worstMatchName = "Dragon",
        leastAwfulMatchName = "Horse",
        accentHexIndex = 1,
    ),
    PIG(
        displayName = "Pig",
        animalEmoji = "🐖",
        pinyin = "Zhū",
        archetype = "Luxury Enabler",
        oneLineRoast = "Turns 'one quick errand' into an expensive lunch and a three-hour nap.",
        yearsSample = "1983, 1995, 2007, 2019, 2031",
        backhandedStrengths = listOf(
            "Warm-hearted (forgives too quickly for dramatic reasons)",
            "Enjoyable (brings the best snacks to every crisis)",
            "Honest (cannot hide disappointment in bad bread)",
        ),
        fatalFlaws = listOf(
            "Believes 'treat yourself' is a daily constitutional right",
            "Trusts suspiciously glossy product reviews",
            "Mistakes comfort for productivity",
        ),
        secretFear = "An underwhelming restaurant recommendation.",
        careerDestiny = "Chief Morale Officer who accidentally orders extra appetizers.",
        worstMatchName = "Snake",
        leastAwfulMatchName = "Goat",
        accentHexIndex = 2,
    ),
    ;

    companion object {
        fun fromNameOrDefault(name: String?): ZodiacSign =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: DRAGON

        fun fromBirthYear(year: Int): Pair<ZodiacSign, ZodiacElement> {
            // 1900 was Metal Rat.
            val offset = ((year - 1900) % 12 + 12) % 12
            val sign = entries[offset]
            // Last digit heavenly stem mapping: 0-1 Metal, 2-3 Water, 4-5 Wood, 6-7 Fire, 8-9 Earth
            val lastDigit = ((year % 10) + 10) % 10
            val element = when (lastDigit) {
                0, 1 -> ZodiacElement.METAL
                2, 3 -> ZodiacElement.WATER
                4, 5 -> ZodiacElement.WOOD
                6, 7 -> ZodiacElement.FIRE
                else -> ZodiacElement.EARTH
            }
            return sign to element
        }
    }
}

enum class RoastIntensity(val label: String, val shortLabel: String, val description: String) {
    MILD("Passive-Aggressive", "Mild", "Polite HR-approved side-eye"),
    BRUTAL("Brutally Honest", "Brutal", "Sharp truth with zero cushioning"),
    EXISTENTIAL("Existential Crisis", "Nuclear", "Ancient cosmic disappointment"),
    ;

    companion object {
        fun fromNameOrDefault(name: String?): RoastIntensity =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: BRUTAL
    }
}

enum class RoastFrequency(val label: String, val intervalHours: Long) {
    DAILY("Once Daily", 24L),
    TWICE_DAILY("Twice Daily", 12L),
    RELENTLESS("Every 6 Hours", 6L),
    ;

    companion object {
        fun fromNameOrDefault(name: String?): RoastFrequency =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: DAILY
    }
}

data class SnarkMeter(
    val category: String,
    val score: Int,
    val verdict: String,
)

data class DailyOmens(
    val luckyObject: String,
    val luckyColor: String,
    val avoidToday: String,
    val leastTerribleHour: String,
)

data class DailyForecast(
    val sign: ZodiacSign,
    val element: ZodiacElement,
    val dateLabel: String,
    val lunarVibeTitle: String,
    val headline: String,
    val prophecy: String,
    val meters: List<SnarkMeter>,
    val omens: DailyOmens,
    val previewRoastTitle: String,
    val previewRoastBody: String,
    val analysis: PersonalizedAnalysis? = null,
    val infamousFigure: InfamousFigure? = null,
)

data class RoastMessage(
    val id: String,
    val title: String,
    val body: String,
    val sign: ZodiacSign,
    val intensity: RoastIntensity,
    val timestampLabel: String,
)

data class CompatibilityResult(
    val signA: ZodiacSign,
    val signB: ZodiacSign,
    val score: Int,
    val label: String,
    val summary: String,
    val firstArgument: String,
    val bestCase: String,
    val worstCase: String,
    val howItEnds: String,
)

data class UserPreferences(
    val sign: ZodiacSign = ZodiacSign.DRAGON,
    val birthYear: Int = 1988,
    val element: ZodiacElement = ZodiacElement.EARTH,
    val intensity: RoastIntensity = RoastIntensity.BRUTAL,
    val notificationsEnabled: Boolean = true,
    val notificationHour: Int = 9,
    val notificationMinute: Int = 0,
    val frequency: RoastFrequency = RoastFrequency.DAILY,
    val themeMode: ThemeMode = ThemeMode.DARK,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val hasCompletedOnboarding: Boolean = false,
    val cookieCracksToday: Int = 0,
    val cookieCrackDate: String = "",
    val savedRoastIds: Set<String> = emptySet(),
    val savedRoastTexts: List<String> = emptyList(),
)
