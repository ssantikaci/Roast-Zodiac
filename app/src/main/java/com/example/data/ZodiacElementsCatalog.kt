package com.example.data

data class LocalizedElementGuide(
    val element: ZodiacElement,
    val name: String,
    val tagline: String,
    val description: String,
    val traits: List<String>,
    val balanceTip: String,
)

data class SignSubTraitInfo(
    val isYang: Boolean,
    val polarityLabel: String,
    val fixedElement: ZodiacElement,
    val luckyNumbers: String,
    val luckyDirection: String,
)

object ZodiacElementsCatalog {

    fun fixedElement(sign: ZodiacSign): ZodiacElement = when (sign) {
        ZodiacSign.TIGER, ZodiacSign.RABBIT -> ZodiacElement.WOOD
        ZodiacSign.SNAKE, ZodiacSign.HORSE -> ZodiacElement.FIRE
        ZodiacSign.OX, ZodiacSign.DRAGON, ZodiacSign.GOAT, ZodiacSign.DOG -> ZodiacElement.EARTH
        ZodiacSign.MONKEY, ZodiacSign.ROOSTER -> ZodiacElement.METAL
        ZodiacSign.RAT, ZodiacSign.PIG -> ZodiacElement.WATER
    }

    fun polarityAndMeta(sign: ZodiacSign, language: AppLanguage): SignSubTraitInfo {
        val isYang = sign.ordinal % 2 == 0 // Rat=Yang, Ox=Yin, Tiger=Yang...
        val fixedElement = fixedElement(sign)
        val luckyNumbers = when (sign) {
            ZodiacSign.RAT -> "2, 3"
            ZodiacSign.OX -> "1, 4"
            ZodiacSign.TIGER -> "1, 3, 4"
            ZodiacSign.RABBIT -> "3, 4, 6"
            ZodiacSign.DRAGON -> "1, 6, 7"
            ZodiacSign.SNAKE -> "2, 8, 9"
            ZodiacSign.HORSE -> "2, 3, 7"
            ZodiacSign.GOAT -> "2, 7"
            ZodiacSign.MONKEY -> "4, 9"
            ZodiacSign.ROOSTER -> "5, 7, 8"
            ZodiacSign.DOG -> "3, 4, 9"
            ZodiacSign.PIG -> "2, 5, 8"
        }
        val dir = when (sign) {
            ZodiacSign.RAT, ZodiacSign.PIG -> when (language) {
                AppLanguage.TURKISH -> "Kuzey"
                AppLanguage.SPANISH -> "Norte"
                AppLanguage.GERMAN -> "Norden"
                else -> "North"
            }
            ZodiacSign.TIGER, ZodiacSign.RABBIT -> when (language) {
                AppLanguage.TURKISH -> "Doğu"
                AppLanguage.SPANISH -> "Este"
                AppLanguage.GERMAN -> "Osten"
                else -> "East"
            }
            ZodiacSign.SNAKE, ZodiacSign.HORSE -> when (language) {
                AppLanguage.TURKISH -> "Güney"
                AppLanguage.SPANISH -> "Sur"
                AppLanguage.GERMAN -> "Süden"
                else -> "South"
            }
            ZodiacSign.MONKEY, ZodiacSign.ROOSTER -> when (language) {
                AppLanguage.TURKISH -> "Batı"
                AppLanguage.SPANISH -> "Oeste"
                AppLanguage.GERMAN -> "Westen"
                else -> "West"
            }
            else -> when (language) {
                AppLanguage.TURKISH -> "Merkez / Çapraz"
                AppLanguage.SPANISH -> "Centro / Diagonal"
                AppLanguage.GERMAN -> "Zentrum"
                else -> "Center"
            }
        }
        val polarity = if (isYang) {
            when (language) {
                AppLanguage.TURKISH -> "Yang (Dışa Dönük / Aktif)"
                AppLanguage.SPANISH -> "Yang (Extrovertido / Activo)"
                AppLanguage.GERMAN -> "Yang (Aktiv / Offen)"
                else -> "Yang (Active / Bold)"
            }
        } else {
            when (language) {
                AppLanguage.TURKISH -> "Yin (İçe Dönük / Stratejik)"
                AppLanguage.SPANISH -> "Yin (Introvertido / Estratégico)"
                AppLanguage.GERMAN -> "Yin (Ruhig / Strategisch)"
                else -> "Yin (Calm / Strategic)"
            }
        }
        return SignSubTraitInfo(
            isYang = isYang,
            polarityLabel = polarity,
            fixedElement = fixedElement,
            luckyNumbers = luckyNumbers,
            luckyDirection = dir,
        )
    }

    fun elementGuides(language: AppLanguage): List<LocalizedElementGuide> = when (language) {
        AppLanguage.TURKISH -> listOf(
            LocalizedElementGuide(
                element = ZodiacElement.WOOD,
                name = ZodiacElement.WOOD.localizedName(language),
                tagline = "Sürekli yana doğru büyüyen hayalperest",
                description = "Ağaç burçları büyüme, yaratıcılık ve idealizmle ilişkilendirilir. Yeni fikir üretmeye bayılırlar ama bazen kök salmayı unuturlar.",
                traits = listOf("Merhametli ve yaratıcı", "Takım ruhu güçlü", "Çabuk dağılıp fazla söz verebilir"),
                balanceTip = "Toprak gibi biraz sabitleş, tüm projeleri aynı gün başlatma.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.FIRE,
                name = ZodiacElement.FIRE.localizedName(language),
                tagline = "Tutku kılığına girmiş anlık dürtü",
                description = "Ateş burçları cesur, enerjik ve dikkat çekicidir. Odaya girdikleri an fark edilirler ama sabırları kibrit çöpü kadar kısadır.",
                traits = listOf("Karizmatik ve öncü", "Yüksek enerji ve tutku", "Sabırsız ve çabuk parlayan"),
                balanceTip = "Su gibi derin nefes al; her kıvılcımı yangına çevirme.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.EARTH,
                name = ZodiacElement.EARTH.localizedName(language),
                tagline = "Daha iyi markalanmış inat",
                description = "Toprak burçları pratik, güvenilir ve düzenlidir. Krizde ilk aranan kişilerdir ama fikirlerini değiştirmek kazma kürek ister.",
                traits = listOf("Sağlam ve güvenilir", "Mantıklı planlayıcı", "Değişime dirençli ve fazla tedbirli"),
                balanceTip = "Ağaç gibi esne; bazen akışına bırakmak felaket değil.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.METAL,
                name = ZodiacElement.METAL.localizedName(language),
                tagline = "Yol sormaya alerjik kararlılık",
                description = "Metal burçları disiplinli, hırslı ve keskin zekâlıdır. Kendi kurallarına bağlıdırlar; esnek olmaları gerektiğinde biraz gıcırdarlar.",
                traits = listOf("Azimli ve odaklı", "Yüksek standartlar", "Katı ve fazla eleştirel"),
                balanceTip = "Ateş gibi biraz yumuşa; her hata mahkeme konusu değil.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.WATER,
                name = ZodiacElement.WATER.localizedName(language),
                tagline = "Olimpik derinlikte fazla düşünme",
                description = "Su burçları sezgisel, empatik ve uyumludur. İnsanları hızla okurlar ama kendi kafalarının içinde gereksiz senaryo yazmaya bayılırlar.",
                traits = listOf("Güçlü sezgi ve empati", "İkna edici ve esnek", "Aşırı düşünen ve kararsız"),
                balanceTip = "Metal gibi sınır çiz; herkesin derdini sırtlanmak zorunda değilsin.",
            ),
        )
        AppLanguage.SPANISH -> listOf(
            LocalizedElementGuide(
                element = ZodiacElement.WOOD,
                name = ZodiacElement.WOOD.localizedName(language),
                tagline = "Soñador en expansión constante",
                description = "La Madera representa crecimiento, creatividad e idealismo. Generan mil ideas y a veces olvidan terminar tres.",
                traits = listOf("Empático y creativo", "Bueno trabajando en equipo", "Se dispersa con facilidad"),
                balanceTip = "Pisa un poco de Tierra y no empieces cinco proyectos el lunes.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.FIRE,
                name = ZodiacElement.FIRE.localizedName(language),
                tagline = "Impulso disfrazado de pasión",
                description = "El Fuego aporta carisma, valor y drama instantáneo. Iluminan la sala pero tienen paciencia de fósforo.",
                traits = listOf("Carismático y valiente", "Energía contagiosa", "Impaciente y explosivo"),
                balanceTip = "Respira como el Agua antes de responder en caliente.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.EARTH,
                name = ZodiacElement.EARTH.localizedName(language),
                tagline = "Terquedad con buen marketing",
                description = "La Tierra simboliza estabilidad, lógica y constancia. Son el pilar del grupo, aunque cambiarlos de idea cuesta.",
                traits = listOf("Confiable y práctico", "Gran sentido del orden", "Resistente a los cambios"),
                balanceTip = "Deja que algo de Madera te mueva fuera de la rutina.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.METAL,
                name = ZodiacElement.METAL.localizedName(language),
                tagline = "Alérgico a pedir direcciones",
                description = "El Metal es disciplina, ambición y foco cortante. Admirable hasta que critican cómo doblaste una toalla.",
                traits = listOf("Determinado y enfocado", "Estándares altos", "Rígido y perfeccionista"),
                balanceTip = "Calienta un poco tu lado humano; no todo es una auditoría.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.WATER,
                name = ZodiacElement.WATER.localizedName(language),
                tagline = "Sobrepiensa a nivel olímpico",
                description = "El Agua da intuición, empatía y gran labia. Leen el ambiente rápido, pero se ahogan en mensajes sin responder.",
                traits = listOf("Muy intuitivo", "Flexible y persuasivo", "Indeciso y sobreanalítico"),
                balanceTip = "Pon límites claros como el Metal y suelta lo ajeno.",
            ),
        )
        AppLanguage.GERMAN -> listOf(
            LocalizedElementGuide(
                element = ZodiacElement.WOOD,
                name = ZodiacElement.WOOD.localizedName(language),
                tagline = "Träumer mit Dauer-Wachstum",
                description = "Holz steht für Wachstum, Ideen und Idealismus. Kreativ ohne Ende – nur die Fertigstellung hängt manchmal hinterher.",
                traits = listOf("Kreativ und mitfühlend", "Stark im Team", "Verzettelt sich gern"),
                balanceTip = "Hol dir etwas Erde: erst ein Projekt beenden, dann das nächste.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.FIRE,
                name = ZodiacElement.FIRE.localizedName(language),
                tagline = "Impulsivität im Leidenschafts-Kostüm",
                description = "Feuer bringt Charisma, Mut und sofortige Aufmerksamkeit. Hell, laut – und die Geduld reicht bis zum nächsten Ampelstopp.",
                traits = listOf("Charismatisch und mutig", "Antreibende Energie", "Ungeduldig und hitzig"),
                balanceTip = "Etwas Wasser-Ruhe hilft, bevor du sofort zurückschießt.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.EARTH,
                name = ZodiacElement.EARTH.localizedName(language),
                tagline = "Sturheit mit gutem Branding",
                description = "Erde bedeutet Stabilität, Vernunft und Ausdauer. In Krisen Gold wert, bei Meinungsänderungen eher Granit.",
                traits = listOf("Zuverlässig und pragmatisch", "Stark strukturiert", "Misstraut schnellen Wechseln"),
                balanceTip = "Lass etwas Holz-Flexibilität zu, nicht jeder Plan ist in Stein gemeißelt.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.METAL,
                name = ZodiacElement.METAL.localizedName(language),
                tagline = "Allergisch gegen Nachfragen",
                description = "Metall steht für Disziplin, Ehrgeiz und scharfen Blick. Beeindruckend klar – nur manchmal zu hart im Ton.",
                traits = listOf("Zielstrebig und diszipliniert", "Hohe Maßstäbe", "Streng und überkritisch"),
                balanceTip = "Etwas Wärme schadet nicht; nicht jeder Fehler ist ein Prozessfehler.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.WATER,
                name = ZodiacElement.WATER.localizedName(language),
                tagline = "Olympia-Niveau im Grübeln",
                description = "Wasser bringt Intuition, Einfühlungsvermögen und Anpassungskraft. Durchschaut andere sofort, grübelt nachts aber zu viel.",
                traits = listOf("Intuitiv und empathisch", "Überzeugend und flexibel", "Unentschlossen und verkopft"),
                balanceTip = "Zieh Metall-klare Grenzen, du musst nicht alle retten.",
            ),
        )
        AppLanguage.ENGLISH -> listOf(
            LocalizedElementGuide(
                element = ZodiacElement.WOOD,
                name = ZodiacElement.WOOD.localizedName(language),
                tagline = "Chronically growing laterally",
                description = "Wood governs growth, creativity, and optimism. Full of fresh ideas—just occasionally forgets to finish the last three.",
                traits = listOf("Creative and compassionate", "Strong team player", "Overcommits easily"),
                balanceTip = "Borrow some Earth focus: finish one project before planting five more.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.FIRE,
                name = ZodiacElement.FIRE.localizedName(language),
                tagline = "Impulse disguised as passion",
                description = "Fire brings charisma, courage, and instant volume. Lights up any room, though patience burns like a matchstick.",
                traits = listOf("Magnetic and decisive", "High drive and passion", "Impatient and reactive"),
                balanceTip = "Channel a bit of Water calm before hitting send.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.EARTH,
                name = ZodiacElement.EARTH.localizedName(language),
                tagline = "Stubborn with better branding",
                description = "Earth symbolizes stability, practicality, and grit. First call in a crisis—last to change their mind.",
                traits = listOf("Dependable and grounded", "Strong planner", "Resistant to sudden change"),
                balanceTip = "Let a little Wood flexibility in; improvisation won't bite.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.METAL,
                name = ZodiacElement.METAL.localizedName(language),
                tagline = "Allergic to asking for directions",
                description = "Metal means discipline, ambition, and razor focus. Impressive standards, though occasionally treats feedback like an audit.",
                traits = listOf("Driven and principled", "Sharp high standards", "Rigid and overly critical"),
                balanceTip = "Warm it up slightly—not every crooked frame needs a court hearing.",
            ),
            LocalizedElementGuide(
                element = ZodiacElement.WATER,
                name = ZodiacElement.WATER.localizedName(language),
                tagline = "Overthinking at Olympic depth",
                description = "Water fuels intuition, empathy, and persuasion. Reads rooms effortlessly, yet replays awkward texts at 2 AM.",
                traits = listOf("Deeply intuitive", "Adaptable and eloquent", "Indecisive and over-analytical"),
                balanceTip = "Borrow Metal boundaries; you don't have to absorb everyone's mood.",
            ),
        )
    }

    fun elementEffectOnSign(element: ZodiacElement, sign: ZodiacSign, language: AppLanguage): String {
        val signName = sign.localizedName(language)
        return when (language) {
            AppLanguage.TURKISH -> when (element) {
                ZodiacElement.WOOD -> "Daha yaratıcı, iyimser ve paylaşımcı bir $signName."
                ZodiacElement.FIRE -> "Daha cesur, sabırsız ve göz önünde olmayı seven bir $signName."
                ZodiacElement.EARTH -> "Daha ayakları yere basan, planlı ve inatçı bir $signName."
                ZodiacElement.METAL -> "Daha disiplinli, keskin dilli ve hedef odaklı bir $signName."
                ZodiacElement.WATER -> "Daha sezgisel, duygusal ve stratejik düşünen bir $signName."
            }
            AppLanguage.SPANISH -> when (element) {
                ZodiacElement.WOOD -> "Un $signName más creativo, idealista y sociable."
                ZodiacElement.FIRE -> "Un $signName más audaz, impaciente y llamativo."
                ZodiacElement.EARTH -> "Un $signName más práctico, constante y terco."
                ZodiacElement.METAL -> "Un $signName más disciplinado, directo y exigente."
                ZodiacElement.WATER -> "Un $signName más intuitivo, empático y calculador."
            }
            AppLanguage.GERMAN -> when (element) {
                ZodiacElement.WOOD -> "Ein kreativerer, idealistischerer und offenerer $signName."
                ZodiacElement.FIRE -> "Ein mutigerer, ungeduldigerer und lauterer $signName."
                ZodiacElement.EARTH -> "Ein geerdeterer, strukturierterer und sturerer $signName."
                ZodiacElement.METAL -> "Ein disziplinierterer, direkterer und strengerer $signName."
                ZodiacElement.WATER -> "Ein intuitiverer, einfühlsamerer und strategischerer $signName."
            }
            AppLanguage.ENGLISH -> when (element) {
                ZodiacElement.WOOD -> "A more creative, idealistic, and collaborative $signName."
                ZodiacElement.FIRE -> "A bolder, faster-reacting, spotlight-loving $signName."
                ZodiacElement.EARTH -> "A steadier, more practical, and extra-stubborn $signName."
                ZodiacElement.METAL -> "A sharper, more disciplined, high-standards $signName."
                ZodiacElement.WATER -> "A more intuitive, reflective, and strategic $signName."
            }
        }
    }
}
