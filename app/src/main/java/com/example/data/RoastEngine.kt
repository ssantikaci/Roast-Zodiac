package com.example.data

import kotlin.math.abs

object RoastEngine {

    private val lunarVibes = listOf(
        "Day of Unsolicited Opinions",
        "Eve of Mild Regret",
        "Hour of Broken Chargers",
        "Cycle of Loud Chewing",
        "Season of Drafts Left Unsent",
        "Day of Questionable Haircuts",
        "Omen of Reply-All Chaos",
        "Night of Impulse Carts",
        "Morning of Cold Coffee",
        "Era of Pretending to Listen",
    )

    private val luckyObjects = listOf(
        "An unmuted microphone",
        "A slightly wobbly IKEA chair",
        "A receipt from last Tuesday",
        "Noise-canceling headphones",
        "One mismatched wool sock",
        "A suspiciously heavy mug",
        "A half-empty lip balm",
        "An unread terms PDF",
        "A lukewarm gas-station scone",
        "A pen that only works sideways",
        "A charger bent at 43 degrees",
        "A Tupperware container with no lid",
    )

    private val luckyColors = listOf(
        "Bruise Purple",
        "Passive-Aggressive Beige",
        "Bank-Overdraft Crimson",
        "Tax-Audit Grey",
        "Lukewarm Matcha",
        "Printer-Low-Cyan",
        "3AM-Regret Navy",
        "Expired-Milk Ivory",
        "Suspicious Ochre",
        "Caffeinated Terracotta",
        "Low-Battery Red",
        "Monday-Fog Charcoal",
    )

    private val avoidList = listOf(
        "Voice notes longer than 40 seconds",
        "Saying 'quick question' to coworkers",
        "Checking your screen-time report",
        "Group dinners with one spreadsheet",
        "Texting 'you up?' to anyone, even yourself",
        "Opening banking apps before lunch",
        "Cutting your own bangs for 'clarity'",
        "Reading comment sections for morale",
        "Starting a 12-step routine at 11 PM",
        "Explaining jokes to your relatives",
        "Grocery shopping while hungry",
        "Sending 'ok.' with a full period",
    )

    private val leastTerribleHours = listOf(
        "10:17 AM – 10:21 AM",
        "2:04 PM – 2:19 PM",
        "4:42 PM – 4:45 PM",
        "7:11 PM – 7:26 PM",
        "11:58 PM – 11:59 PM",
        "8:55 AM – 9:02 AM",
        "6:30 PM – 6:41 PM",
        "1:12 PM – 1:18 PM",
        "3:29 PM – 3:37 PM",
        "9:14 PM – 9:22 PM",
        "12:08 PM – 12:14 PM",
        "5:51 PM – 5:59 PM",
    )

    private val headlinesMild = listOf(
        "Today asks you to use your indoor ambitions.",
        "The universe gently suggests rereading that email.",
        "Small victories are available, mostly in avoiding people.",
        "Your aura smells faintly of rescheduled dentist visits.",
        "Confidence looks great on you. A backup plan looks better.",
    )

    private val headlinesBrutal = listOf(
        "The stars are laughing, not plotting.",
        "Main-character energy, supporting-cast execution.",
        "Stop calling it intuition. You just guessed twice.",
        "Your comfort zone called. It wants a divorce.",
        "Big plans ahead. Zero calendar space behind them.",
    )

    private val headlinesExistential = listOf(
        "Millennia of astronomy led to you ignoring three alarms.",
        "Even the celestial dragon is exhausted by your drafts.",
        "You are stardust. Unfortunately, mostly laundry-chair stardust.",
        "The cosmos expands infinitely. Your patience doesn't.",
        "History repeats itself, mostly in your impulse purchases.",
    )

    private val romanceVerdicts = listOf(
        "Someone likes your vibe. They haven't heard your snacking habits.",
        "Flirting via meme still counts as avoiding vulnerability.",
        "Green flags appear. You'll probably squint until they look beige.",
        "Chemistry is strong. Communication is buffered at 12%.",
        "A mysterious admirer exists. Mostly in your daydreams.",
    )

    private val careerVerdicts = listOf(
        "You look busy. That accounts for 68% of modern success.",
        "One meeting could have been an email. You'll be in three.",
        "Impressive pivot today—straight into another snack break.",
        "Someone praises your 'flexibility.' Expect extra work.",
        "Mute stays on. Sanity stays mostly intact.",
    )

    private val financeVerdicts = listOf(
        "Free shipping is still not free. The stars beg you.",
        "Your wallet sighs every time a coffee app sends a push.",
        "Small windfall incoming—likely a forgotten $5 coat bill.",
        "Budget looks heroic until 9 PM takeout diplomacy.",
        "Savings account remains a minimalist art piece.",
    )

    private val sanityVerdicts = listOf(
        "Hanging by a tasteful silk thread.",
        "Two minor inconveniences away from moving to a lighthouse.",
        "Calm outside, feral raccoon inside.",
        "Shockingly stable—did you drink actual water?",
        "Running on caffeine, irony, and pure spite.",
    )

    private fun seed(vararg parts: Int): Int {
        var h = 17
        for (p in parts) {
            h = h * 31 + p
        }
        return abs(h)
    }

    fun getDailyForecast(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        dayOfYear: Int,
        year: Int,
        dateLabel: String,
        language: AppLanguage = AppLanguage.ENGLISH,
        omenSeed: Int = 0,
    ): DailyForecast {
        val base = seed(sign.ordinal + 1, element.ordinal + 3, dayOfYear, year)
        val strings = stringsFor(language)

        val almanac = DailyAlmanacCatalog.build(
            sign = sign,
            element = element,
            intensity = intensity,
            sessionSeed = omenSeed + dayOfYear,
            language = language,
        )

        val romanceScore = 18 + (seed(base, 11) % 72)
        val careerScore = 22 + (seed(base, 23) % 71)
        val financeScore = 12 + (seed(base, 37) % 75)
        val sanityScore = 15 + (seed(base, 53) % 76)

        val meters = if (language == AppLanguage.ENGLISH) {
            listOf(
                SnarkMeter(strings.meterRomance, romanceScore, romanceVerdicts[seed(base, 13) % romanceVerdicts.size]),
                SnarkMeter(strings.meterCareer, careerScore, careerVerdicts[seed(base, 29) % careerVerdicts.size]),
                SnarkMeter(strings.meterFinances, financeScore, financeVerdicts[seed(base, 41) % financeVerdicts.size]),
                SnarkMeter(strings.meterSanity, sanityScore, sanityVerdicts[seed(base, 59) % sanityVerdicts.size]),
            )
        } else {
            val rPool = LocalizedRoastContent.meterVerdicts(0, language)
            val cPool = LocalizedRoastContent.meterVerdicts(1, language)
            val fPool = LocalizedRoastContent.meterVerdicts(2, language)
            val sPool = LocalizedRoastContent.meterVerdicts(3, language)
            listOf(
                SnarkMeter(strings.meterRomance, romanceScore, rPool[seed(base, 13) % rPool.size]),
                SnarkMeter(strings.meterCareer, careerScore, cPool[seed(base, 29) % cPool.size]),
                SnarkMeter(strings.meterFinances, financeScore, fPool[seed(base, 41) % fPool.size]),
                SnarkMeter(strings.meterSanity, sanityScore, sPool[seed(base, 59) % sPool.size]),
            )
        }

        val objPool = if (language == AppLanguage.ENGLISH) luckyObjects else LocalizedRoastContent.luckyObjects(language)
        val colPool = if (language == AppLanguage.ENGLISH) luckyColors else LocalizedRoastContent.luckyColors(language)
        val avdPool = if (language == AppLanguage.ENGLISH) avoidList else LocalizedRoastContent.avoidList(language)

        val objIdx = (seed(omenSeed, sign.ordinal * 13 + 5, 71) + sign.ordinal) % objPool.size
        val colIdx = (seed(omenSeed, sign.ordinal * 19 + 11, 79) + sign.ordinal * 3) % colPool.size
        val avdIdx = (seed(omenSeed, sign.ordinal * 29 + 17, 83) + sign.ordinal * 5) % avdPool.size
        val hrIdx = (seed(omenSeed, sign.ordinal * 37 + 23, 97) + sign.ordinal * 7) % leastTerribleHours.size

        val omens = DailyOmens(
            luckyObject = objPool[objIdx],
            luckyColor = colPool[colIdx],
            avoidToday = avdPool[avdIdx],
            leastTerribleHour = leastTerribleHours[hrIdx],
        )

        val roast = generateRoast(sign, intensity, seed(base, omenSeed), language)
        val analysis = PersonalizedDescriptions.build(sign, element, language)
        val infamous = InfamousFiguresCatalog.pickFor(sign, element, language)

        return DailyForecast(
            sign = sign,
            element = element,
            dateLabel = dateLabel,
            lunarVibeTitle = almanac.lunarVibe,
            headline = almanac.headline,
            prophecy = almanac.prophecy,
            meters = meters,
            omens = omens,
            previewRoastTitle = roast.title,
            previewRoastBody = roast.body,
            analysis = analysis,
            infamousFigure = infamous,
        )
    }

    private fun buildProphecy(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        base: Int,
    ): String {
        val toneOpen = when (intensity) {
            RoastIntensity.MILD -> "Classic ${element.displayName} ${sign.displayName} behavior is trending today."
            RoastIntensity.BRUTAL -> "Peak ${element.displayName} ${sign.displayName} nonsense is forecast from dawn to midnight."
            RoastIntensity.EXISTENTIAL -> "Across the vast indifference of the cosmos, one ${element.displayName} ${sign.displayName} still insists on winging it."
        }
        val signSpecific = when (sign) {
            ZodiacSign.RAT -> "Resist the urge to hoard browser tabs and call it 'research.' Somebody notices your strategic friendliness near the snack table."
            ZodiacSign.OX -> "Your refusal to budge is impressive until you're blocking the metaphor. Let someone else pick the restaurant before everyone starves politely."
            ZodiacSign.TIGER -> "You're one bold speech away from accidentally volunteering to organize the whole thing. Pause for six full seconds before saying 'easy.'"
            ZodiacSign.RABBIT -> "Cancel only one plan today—not three. Your nervous system enjoys mystery, but your friends have calendars too."
            ZodiacSign.DRAGON -> "Stop waiting for a trumpet fanfare just because you answered a difficult text. Share the spotlight briefly; it won't rust."
            ZodiacSign.SNAKE -> "Your cryptic silence is reading less like 'ancient wisdom' and more like 'forgot to press send.' Use complete sentences."
            ZodiacSign.HORSE -> "That shiny new escape plan looks thrilling until you check the transfer fees. Finish one half-built thing before galloping off."
            ZodiacSign.GOAT -> "Aesthetic lighting cannot pay rent, though you'll certainly try. Set one gentle alarm and actually obey it."
            ZodiacSign.MONKEY -> "Your joke is objectively hilarious and strategically terrible timing. Read the room before hitting send."
            ZodiacSign.ROOSTER -> "Nobody requested a live performance review of the kitchen counter. Compliment one imperfect thing without adding a 'but.'"
            ZodiacSign.DOG -> "Not every weird tone in a text is a grand conspiracy. Give reality a modest benefit of the doubt—just until dinner."
            ZodiacSign.PIG -> "Today's luxury impulse wears a convincing 'you earned it' badge. Check whether you actually finished the task first."
        }
        val closer = when (base % 3) {
            0 -> "Drink water out of spite and don't argue with automated voice menus."
            1 -> "If all else fails, nod thoughtfully and blame Mercury—wrong system, nobody checks."
            else -> "Aim for 'suspiciously functional' and call it an imperial triumph."
        }
        return "$toneOpen $signSpecific $closer"
    }

    fun generateRoast(
        sign: ZodiacSign,
        intensity: RoastIntensity,
        salt: Int,
        language: AppLanguage = AppLanguage.ENGLISH,
    ): RoastMessage {
        val title = if (language == AppLanguage.ENGLISH) {
            val titles = when (intensity) {
                RoastIntensity.MILD -> listOf(
                    "Gentle ${sign.displayName} Reminder",
                    "${sign.displayName} Weather Alert",
                    "Polite Cosmic Check-In",
                    "Soft Warning for ${sign.displayName}",
                )
                RoastIntensity.BRUTAL -> listOf(
                    "${sign.displayName} Reality Check",
                    "Stop Doing That, ${sign.displayName}",
                    "Brutal ${sign.displayName} Alert",
                    "Your ${sign.displayName} Is Showing",
                )
                RoastIntensity.EXISTENTIAL -> listOf(
                    "The Void Eyes You, ${sign.displayName}",
                    "Ancient ${sign.displayName} Regret",
                    "Cosmic Sigh #${104 + (salt % 880)}",
                    "Imperial Disappointment",
                )
            }
            titles[seed(salt, 7) % titles.size]
        } else {
            LocalizedRoastContent.roastTitle(sign, intensity, language, salt)
        }
        val body = if (language == AppLanguage.ENGLISH) {
            val bodies = when (intensity) {
                RoastIntensity.MILD -> listOf(
                    "Friendly tip: '${sign.oneLineRoast.lowercase().removeSuffix(".")}' isn't a compliment on your resume.",
                    "Maybe pause before hitting reply-all. You deserve peace, and so does IT.",
                    "Your vibe today is 'rearranging furniture instead of answering texts.' Hydrate.",
                    "Try listening for ten full seconds without planning your clever comeback.",
                )
                RoastIntensity.BRUTAL -> listOf(
                    "${sign.oneLineRoast} Honestly, take a breath.",
                    "You're not 'mysterious,' you're just bad at scheduling like every ${sign.displayName}.",
                    "Reminder: starting a new notebook won't fix the three unfinished ones from March.",
                    "Stop confusing 'being busy' with 'being effective.' The stars see your open tabs.",
                    "Your fatal flaw (${sign.fatalFlaws.first().lowercase()}) is trending locally. Lay low.",
                )
                RoastIntensity.EXISTENTIAL -> listOf(
                    "Four thousand years of lunar cycles, and you're still negotiating with the snooze button like a ${sign.displayName}.",
                    "Your deepest fear—${sign.secretFear.lowercase().removeSuffix(".")}—is quietly waiting behind Tuesday's inbox.",
                    "Out of billions of galaxies, you chose this exact hill to be mildly petty on.",
                    "Even ancient astrologers paused when sketching the ${sign.displayName} archetype and muttered, 'good luck with that one.'",
                )
            }
            bodies[seed(salt, 19) % bodies.size]
        } else {
            LocalizedRoastContent.roastBody(sign, intensity, language, salt)
        }
        val times = listOf("09:00", "19:40", "12:30", "13:15", "08:45", "21:05")
        return RoastMessage(
            id = "roast_${sign.name}_${intensity.name}_${seed(salt, 31) % 99999}",
            title = title,
            body = body,
            sign = sign,
            intensity = intensity,
            timestampLabel = times[seed(salt, 43) % times.size],
        )
    }

    fun getRoastFeed(
        sign: ZodiacSign,
        intensity: RoastIntensity,
        dayOfYear: Int,
        language: AppLanguage = AppLanguage.ENGLISH,
    ): List<RoastMessage> =
        (0 until 6).map { index ->
            val msg = generateRoast(sign, intensity, seed(sign.ordinal + 1, dayOfYear, index * 17), language)
            val labels = listOf("09:00", "19:40", "09:00", "13:15", "09:00", "21:05")
            msg.copy(timestampLabel = labels[index])
        }

    fun crackFortuneCookie(salt: Int, language: AppLanguage = AppLanguage.ENGLISH): String =
        FortuneCookieCatalog.pick(sessionSeed = salt, step = 0, language = language)

    fun crackFortuneCookie(sessionSeed: Int, step: Int, language: AppLanguage): String =
        FortuneCookieCatalog.pick(sessionSeed = sessionSeed, step = step, language = language)

    fun getCompatibility(
        signA: ZodiacSign,
        signB: ZodiacSign,
        language: AppLanguage = AppLanguage.ENGLISH,
        salt: Int = 0,
    ): CompatibilityResult = CompatibilityRoasts.build(
        signA = signA,
        signB = signB,
        language = language,
        salt = salt,
    )
}
