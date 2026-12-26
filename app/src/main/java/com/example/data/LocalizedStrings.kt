package com.example.data

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.ui.theme.ThemeMode

data class AppStrings(
    val appTitle: String,
    val navToday: String,
    val navRoasts: String,
    val navClash: String,
    val navSigns: String,
    val dailyAlmanac: String,
    val damageReport: String,
    val questionableOmens: String,
    val upcomingRoastAlert: String,
    val luckyObject: String,
    val luckyColor: String,
    val avoidToday: String,
    val leastTerribleHour: String,
    val crackCookie: String,
    val crackAnother: String,
    val share: String,
    val roastMeNow: String,
    val scheduledLabel: String,
    val alertsPaused: String,
    val roastsTitle: String,
    val crackedPrefix: String,
    val recentHits: String,
    val saved: String,
    val savedEmpty: String,
    val cookieSavedToast: String,
    val clashTitle: String,
    val clashSubtitle: String,
    val firstSuspect: String,
    val secondSuspect: String,
    val firstArgument: String,
    val bestCase: String,
    val worstCase: String,
    val howItEnds: String,
    val randomize: String,
    val quickMatchupsPrefix: String,
    val worstNemesis: String,
    val leastAwful: String,
    val signsTitle: String,
    val signsSearchHint: String,
    val signsEmpty: String,
    val youBadge: String,
    val yearsPrefix: String,
    val backhandedStrengths: String,
    val fatalFlaws: String,
    val secretFear: String,
    val careerDestiny: String,
    val clashWithPrefix: String,
    val settingsTitle: String,
    val yourSign: String,
    val change: String,
    val unsolicitedAlerts: String,
    val dailyRoastNotifications: String,
    val dailyRoastNotificationsDesc: String,
    val preferredDeliveryTime: String,
    val ambushFrequency: String,
    val sendTestRoast: String,
    val brutalityLevel: String,
    val appearance: String,
    val languageSection: String,
    val pickerTitle: String,
    val pickerSubtitle: String,
    val byBirthYear: String,
    val orPickDirectly: String,
    val claimPrefix: String,
    val applyTime: String,
    val cancel: String,
    val shareChooserTitle: String,
    val notifPermissionRationale: String,
    val notifPermissionDenied: String,
    val notifSentConfirmation: String,
    val notifScheduledMsg: String,
    val notifDisabledMsg: String,
    val meterRomance: String,
    val meterCareer: String,
    val meterFinances: String,
    val meterSanity: String,
    val cdLanguage: String,
    val onboardingWelcomeTag: String,
    val onboardingLangTitle: String,
    val onboardingLangSubtitle: String,
    val onboardingContinue: String,
    val onboardingYearTitle: String,
    val onboardingYearSubtitle: String,
    val onboardingYearHint: String,
    val onboardingYearError: String,
    val onboardingRevealCta: String,
    val onboardingYourSignIs: String,
    val onboardingEnterApp: String,
    val replayIntro: String,
    val cookieLimitTitle: String,
    val cookieLimitWarning: String,
    val cookieQuotaLabel: String,
    val cookieButtonLocked: String,
    val elementsSectionTitle: String,
    val elementsIntroNote: String,
    val yearDigitsLabel: String,
    val elementTraitsLabel: String,
    val elementBalanceLabel: String,
    val subTraitsTitle: String,
    val polarityLabel: String,
    val fixedElementLabel: String,
    val luckyNumbersLabel: String,
    val luckyDirectionLabel: String,
    val elementVariantsTitle: String,
    val personalizedAnalysisTitle: String,
    val infamousSectionTitle: String,
    val infamousExactMatch: String,
    val infamousSignMatch: String,
    val infamousWhyLabel: String,
    val infamousVerdictLabel: String,
    val omensRefreshHint: String,
)

private val EnglishStrings = AppStrings(
    appTitle = "Roast Zodiac",
    navToday = "Info",
    navRoasts = "Cookie",
    navClash = "Clash",
    navSigns = "Signs",
    dailyAlmanac = "DAILY ALMANAC",
    damageReport = "DAMAGE REPORT",
    questionableOmens = "QUESTIONABLE OMENS",
    upcomingRoastAlert = "UPCOMING ROAST ALERT",
    luckyObject = "Lucky Object",
    luckyColor = "Lucky Color",
    avoidToday = "Avoid",
    leastTerribleHour = "Least Terrible Hour",
    crackCookie = "Crack a Cookie",
    crackAnother = "Crack Another",
    share = "Share",
    roastMeNow = "Roast Me Now",
    scheduledLabel = "Scheduled",
    alertsPaused = "Alerts Paused",
    roastsTitle = "Fortune Cookie",
    crackedPrefix = "CRACKED",
    recentHits = "Recent Hits",
    saved = "Saved",
    savedEmpty = "No saved burns yet. Bookmark a roast that hurt just right.",
    cookieSavedToast = "Cookie slip updated in Saved.",
    clashTitle = "Zodiac Clash",
    clashSubtitle = "See how fast two signs ruin a weekend trip together.",
    firstSuspect = "FIRST SUSPECT",
    secondSuspect = "SECOND SUSPECT",
    firstArgument = "First Argument",
    bestCase = "Best Case",
    worstCase = "Worst Case",
    howItEnds = "How It Ends",
    randomize = "Randomize",
    quickMatchupsPrefix = "QUICK MATCHUPS FOR",
    worstNemesis = "WORST NEMESIS",
    leastAwful = "LEAST AWFUL",
    signsTitle = "The 12 Suspects",
    signsSearchHint = "Search sign, trait, or flaw...",
    signsEmpty = "No zodiac criminal matches that search.",
    youBadge = "YOU",
    yearsPrefix = "Years",
    backhandedStrengths = "BACKHANDED STRENGTHS",
    fatalFlaws = "FATAL FLAWS",
    secretFear = "SECRET FEAR",
    careerDestiny = "CAREER DESTINY",
    clashWithPrefix = "Clash With",
    settingsTitle = "Roast Settings",
    yourSign = "Your Zodiac Sign",
    change = "Change",
    unsolicitedAlerts = "UNSOLICITED ALERTS",
    dailyRoastNotifications = "Daily Roast Notifications",
    dailyRoastNotificationsDesc = "Let ancient animals critique your decisions",
    preferredDeliveryTime = "Preferred Delivery Time",
    ambushFrequency = "Ambush Frequency",
    sendTestRoast = "Send Test Roast",
    brutalityLevel = "BRUTALITY LEVEL",
    appearance = "APPEARANCE",
    languageSection = "LANGUAGE",
    pickerTitle = "Confess Your Birth Year",
    pickerSubtitle = "Pick a year or skip straight to your animal. If born in Jan or early Feb, double-check Lunar New Year.",
    byBirthYear = "BY BIRTH YEAR",
    orPickDirectly = "OR PICK YOUR SIGN DIRECTLY",
    claimPrefix = "Claim",
    applyTime = "Apply Time",
    cancel = "Cancel",
    shareChooserTitle = "Share the suffering",
    notifPermissionRationale = "Allow notifications so the universe can insult you on schedule.",
    notifPermissionDenied = "Notifications blocked. You are temporarily safe from the stars.",
    notifSentConfirmation = "A fresh roast just landed in your notification shade.",
    notifScheduledMsg = "Daily roast schedule updated.",
    notifDisabledMsg = "Daily roasts silenced. Cowardly, yet respectable.",
    meterRomance = "Romance",
    meterCareer = "Career",
    meterFinances = "Finances",
    meterSanity = "Sanity",
    cdLanguage = "Select language",
    onboardingWelcomeTag = "IMPERIAL REALITY CHECK",
    onboardingLangTitle = "Choose Your Language",
    onboardingLangSubtitle = "Pick how the stars should insult you today.",
    onboardingContinue = "Continue",
    onboardingYearTitle = "What Year Were You Born?",
    onboardingYearSubtitle = "Enter a year between 1920 and 2026 to uncover your Chinese zodiac verdict.",
    onboardingYearHint = "e.g. 1990",
    onboardingYearError = "Enter a valid year between 1920 and 2026.",
    onboardingRevealCta = "Reveal My Horoscope",
    onboardingYourSignIs = "YOUR CHINESE ZODIAC",
    onboardingEnterApp = "Enter Roast Zodiac",
    replayIntro = "Replay Intro",
    cookieLimitTitle = "Cookie Diet Active (3/3)",
    cookieLimitWarning = "Easy on the calories! You've cracked all 3 cookies today. Come back tomorrow for fresh roast crumbs.",
    cookieQuotaLabel = "Left today",
    cookieButtonLocked = "Limit Reached (3/3)",
    elementsSectionTitle = "5 Elements & Traits",
    elementsIntroNote = "Unlike Western astrology (Air/Water/Fire/Earth), the Chinese zodiac runs on 5 elements: Wood, Fire, Earth, Metal, and Water. The last digit of your birth year picks yours.",
    yearDigitsLabel = "Year ends in",
    elementTraitsLabel = "KEY TRAITS",
    elementBalanceLabel = "BALANCE TIP",
    subTraitsTitle = "SUB-TRAITS & POLARITY",
    polarityLabel = "Polarity",
    fixedElementLabel = "Fixed Element",
    luckyNumbersLabel = "Lucky Numbers",
    luckyDirectionLabel = "Lucky Direction",
    elementVariantsTitle = "BY ELEMENT",
    personalizedAnalysisTitle = "SARCASTIC PROFILE",
    infamousSectionTitle = "INFAMOUS ZODIAC TWIN",
    infamousExactMatch = "Exact sign & element",
    infamousSignMatch = "Same sign",
    infamousWhyLabel = "Notorious For",
    infamousVerdictLabel = "Shared Flaw",
    omensRefreshHint = "Refreshes every visit",
)

private val SpanishStrings = AppStrings(
    appTitle = "Roast Zodiac",
    navToday = "Info",
    navRoasts = "Galleta",
    navClash = "Choque",
    navSigns = "Signos",
    dailyAlmanac = "ALMANAQUE DIARIO",
    damageReport = "REPORTE DE DAÑOS",
    questionableOmens = "AUGURIOS DUDOSOS",
    upcomingRoastAlert = "PRÓXIMA ALERTA ÁCIDA",
    luckyObject = "Objeto de suerte",
    luckyColor = "Color de suerte",
    avoidToday = "Evita hoy",
    leastTerribleHour = "Hora menos terrible",
    crackCookie = "Abrir galleta",
    crackAnother = "Abrir otra",
    share = "Compartir",
    roastMeNow = "Destrúyeme ya",
    scheduledLabel = "Programado",
    alertsPaused = "Alertas en pausa",
    roastsTitle = "Galleta de la Fortuna",
    crackedPrefix = "ABIERTA",
    recentHits = "Recientes",
    saved = "Guardadas",
    savedEmpty = "Sin golpes guardados todavía. Guarda la puya que mejor dolió.",
    cookieSavedToast = "Galleta actualizada en Guardadas.",
    clashTitle = "Choque Zodiacal",
    clashSubtitle = "Mira qué rápido dos signos arruinan una escapada juntos.",
    firstSuspect = "PRIMER SOSPECHOSO",
    secondSuspect = "SEGUNDO SOSPECHOSO",
    firstArgument = "Primera pelea",
    bestCase = "Mejor escenario",
    worstCase = "Peor escenario",
    howItEnds = "Cómo termina",
    randomize = "Aleatorio",
    quickMatchupsPrefix = "DUELOS RÁPIDOS PARA",
    worstNemesis = "PEOR NÉMESIS",
    leastAwful = "MENOS TERRIBLE",
    signsTitle = "Los 12 Sospechosos",
    signsSearchHint = "Buscar signo, rasgo o defecto...",
    signsEmpty = "Ningún sospechoso zodiacal coincide.",
    youBadge = "TÚ",
    yearsPrefix = "Años",
    backhandedStrengths = "VIRTUDES DUDOSAS",
    fatalFlaws = "DEFECTOS FATALES",
    secretFear = "MIEDO SECRETO",
    careerDestiny = "DESTINO LABORAL",
    clashWithPrefix = "Chocar con",
    settingsTitle = "Ajustes",
    yourSign = "Tu signo zodiacal",
    change = "Cambiar",
    unsolicitedAlerts = "ALERTAS NO SOLICITADAS",
    dailyRoastNotifications = "Alertas diarias ácidas",
    dailyRoastNotificationsDesc = "Deja que animales milenarios juzguen tus decisiones",
    preferredDeliveryTime = "Hora de entrega",
    ambushFrequency = "Frecuencia de emboscada",
    sendTestRoast = "Enviar puya de prueba",
    brutalityLevel = "NIVEL DE BRUTALIDAD",
    appearance = "APARIENCIA",
    languageSection = "IDIOMA",
    pickerTitle = "Confiesa tu año de nacimiento",
    pickerSubtitle = "Elige tu año o ve directo a tu animal. Si naciste en enero o inicios de febrero, revisa el Año Nuevo Lunar.",
    byBirthYear = "POR AÑO",
    orPickDirectly = "O ELIGE TU SIGNO DIRECTAMENTE",
    claimPrefix = "Elegir",
    applyTime = "Aplicar hora",
    cancel = "Cancelar",
    shareChooserTitle = "Comparte el sufrimiento",
    notifPermissionRationale = "Permite notificaciones para que el universo te insulte a tiempo.",
    notifPermissionDenied = "Notificaciones bloqueadas. Estás a salvo por ahora.",
    notifSentConfirmation = "Una puya fresca acaba de llegar a tus notificaciones.",
    notifScheduledMsg = "Horario diario actualizado.",
    notifDisabledMsg = "Alertas silenciadas. Cobarde, pero respetable.",
    meterRomance = "Romance",
    meterCareer = "Carrera",
    meterFinances = "Finanzas",
    meterSanity = "Cordura",
    cdLanguage = "Elegir idioma",
    onboardingWelcomeTag = "GOLPE DE REALIDAD IMPERIAL",
    onboardingLangTitle = "Elige tu idioma",
    onboardingLangSubtitle = "Escoge en qué idioma quieres que te insulten los astros.",
    onboardingContinue = "Continuar",
    onboardingYearTitle = "¿En qué año naciste?",
    onboardingYearSubtitle = "Escribe un año entre 1920 y 2026 para ver tu horóscopo chino.",
    onboardingYearHint = "ej. 1990",
    onboardingYearError = "Escribe un año válido entre 1920 y 2026.",
    onboardingRevealCta = "Revelar mi horóscopo",
    onboardingYourSignIs = "TU SIGNO CHINO",
    onboardingEnterApp = "Entrar a Roast Zodiac",
    replayIntro = "Ver inicio otra vez",
    cookieLimitTitle = "Dieta de galletas (3/3)",
    cookieLimitWarning = "¡No te pases con las calorías! Ya abriste tus 3 galletas de hoy. Vuelve mañana por más verdades crujientes.",
    cookieQuotaLabel = "Te quedan",
    cookieButtonLocked = "Límite alcanzado (3/3)",
    elementsSectionTitle = "5 Elementos y Rasgos",
    elementsIntroNote = "A diferencia del zodiaco occidental (Aire/Agua/Fuego/Tierra), el horóscopo chino usa 5 elementos: Madera, Fuego, Tierra, Metal y Agua. El último dígito de tu año define el tuyo.",
    yearDigitsLabel = "Año termina en",
    elementTraitsLabel = "RASGOS CLAVE",
    elementBalanceLabel = "CONSEJO DE EQUILIBRIO",
    subTraitsTitle = "SUBRASGOS Y POLARIDAD",
    polarityLabel = "Polaridad",
    fixedElementLabel = "Elemento fijo",
    luckyNumbersLabel = "Números de suerte",
    luckyDirectionLabel = "Dirección de suerte",
    elementVariantsTitle = "SEGÚN EL ELEMENTO",
    personalizedAnalysisTitle = "PERFIL SARCÁSTICO",
    infamousSectionTitle = "GEMELO INFAME",
    infamousExactMatch = "Mismo signo y elemento",
    infamousSignMatch = "Mismo signo",
    infamousWhyLabel = "Infame por",
    infamousVerdictLabel = "Defecto en común",
    omensRefreshHint = "Se renueva al entrar",
)

private val GermanStrings = AppStrings(
    appTitle = "Roast Zodiac",
    navToday = "Info",
    navRoasts = "Glückskeks",
    navClash = "Duell",
    navSigns = "Zeichen",
    dailyAlmanac = "TAGESALMANACH",
    damageReport = "SCHADENSBERICHT",
    questionableOmens = "FRAGWÜRDIGE OMEN",
    upcomingRoastAlert = "NÄCHSTER ROAST-ALARM",
    luckyObject = "Glücksgegenstand",
    luckyColor = "Glücksfarbe",
    avoidToday = "Meiden",
    leastTerribleHour = "Erträglichste Stunde",
    crackCookie = "Keks knacken",
    crackAnother = "Noch einen",
    share = "Teilen",
    roastMeNow = "Roaste mich jetzt",
    scheduledLabel = "Geplant",
    alertsPaused = "Alarme pausiert",
    roastsTitle = "Glückskeks",
    crackedPrefix = "GEKNACKT",
    recentHits = "Aktuell",
    saved = "Gespeichert",
    savedEmpty = "Noch keine gespeicherten Seitenhiebe. Merk dir den besten Treffer.",
    cookieSavedToast = "Glückskeks in Gespeichert aktualisiert.",
    clashTitle = "Tierkreis-Duell",
    clashSubtitle = "Sieh zu, wie schnell zwei Zeichen einen Kurztrip ruinieren.",
    firstSuspect = "ERSTER VERDÄCHTIGER",
    secondSuspect = "ZWEITER VERDÄCHTIGER",
    firstArgument = "Erster Streit",
    bestCase = "Bester Fall",
    worstCase = "Schlimmster Fall",
    howItEnds = "Wie es endet",
    randomize = "Zufällig",
    quickMatchupsPrefix = "SCHNELLDUELLE FÜR",
    worstNemesis = "ERZFEIND",
    leastAwful = "AM WENIGSTEN ÜBEL",
    signsTitle = "Die 12 Verdächtigen",
    signsSearchHint = "Zeichen, Trait oder Makel suchen...",
    signsEmpty = "Kein Tierkreis-Sünder passt dazu.",
    youBadge = "DU",
    yearsPrefix = "Jahre",
    backhandedStrengths = "FRAGLICHE STÄRKEN",
    fatalFlaws = "FATALE SCHWÄCHEN",
    secretFear = "GEHEIME ANGST",
    careerDestiny = "KARRIERE-SCHICKSAL",
    clashWithPrefix = "Duell mit",
    settingsTitle = "Einstellungen",
    yourSign = "Dein Tierkreiszeichen",
    change = "Ändern",
    unsolicitedAlerts = "UNGEBETENE ALARME",
    dailyRoastNotifications = "Tägliche Roast-Alarme",
    dailyRoastNotificationsDesc = "Lass uralte Tiere deine Entscheidungen bewerten",
    preferredDeliveryTime = "Bevorzugte Uhrzeit",
    ambushFrequency = "Häufigkeit",
    sendTestRoast = "Test-Roast senden",
    brutalityLevel = "BRUTALITÄTSSTUFE",
    appearance = "DESIGN",
    languageSection = "SPRACHE",
    pickerTitle = "Beichte dein Geburtsjahr",
    pickerSubtitle = "Wähle ein Jahr oder direkt dein Tier. Bei Jan/Anfang Feb bitte das Mond-Neujahr prüfen.",
    byBirthYear = "NACH GEBURTSJAHR",
    orPickDirectly = "ODER DIREKT AUSWÄHLEN",
    claimPrefix = "Wählen:",
    applyTime = "Zeit setzen",
    cancel = "Abbrechen",
    shareChooserTitle = "Teile das Leid",
    notifPermissionRationale = "Erlaube Benachrichtigungen für pünktliche kosmische Ohrfeigen.",
    notifPermissionDenied = "Benachrichtigungen blockiert. Vorerst sicher vor den Sternen.",
    notifSentConfirmation = "Ein frischer Roast ist gerade gelandet.",
    notifScheduledMsg = "Täglicher Roast-Zeitplan aktualisiert.",
    notifDisabledMsg = "Tägliche Roasts stummgeschaltet. Feige, aber verständlich.",
    meterRomance = "Liebe",
    meterCareer = "Karriere",
    meterFinances = "Finanzen",
    meterSanity = "Verstand",
    cdLanguage = "Sprache wählen",
    onboardingWelcomeTag = "IMPERIALER REALITÄTSCHECK",
    onboardingLangTitle = "Wähle deine Sprache",
    onboardingLangSubtitle = "Such dir aus, in welcher Sprache dich die Sterne beleidigen.",
    onboardingContinue = "Weiter",
    onboardingYearTitle = "In welchem Jahr bist du geboren?",
    onboardingYearSubtitle = "Gib ein Jahr zwischen 1920 und 2026 für dein chinesisches Horoskop ein.",
    onboardingYearHint = "z. B. 1990",
    onboardingYearError = "Bitte ein Jahr zwischen 1920 und 2026 eingeben.",
    onboardingRevealCta = "Horoskop enthüllen",
    onboardingYourSignIs = "DEIN TIERKREISZEICHEN",
    onboardingEnterApp = "Zu Roast Zodiac",
    replayIntro = "Intro wiederholen",
    cookieLimitTitle = "Keks-Diät aktiv (3/3)",
    cookieLimitWarning = "Nicht zu viele Kalorien! Dein Limit von 3 Glückskeksen heute ist voll. Komm morgen wieder.",
    cookieQuotaLabel = "Übrig heute",
    cookieButtonLocked = "Limit erreicht (3/3)",
    elementsSectionTitle = "5 Elemente & Eigenschaften",
    elementsIntroNote = "Anders als westliche Sternzeichen (Luft/Wasser/Feuer/Erde) kennt der chinesische Tierkreis 5 Elemente: Holz, Feuer, Erde, Metall und Wasser. Die letzte Ziffer deines Geburtsjahrs entscheidet.",
    yearDigitsLabel = "Jahr endet auf",
    elementTraitsLabel = "MERKMALE",
    elementBalanceLabel = "BALANCE-TIPP",
    subTraitsTitle = "UNTERMERKMALE & POLARITÄT",
    polarityLabel = "Polarität",
    fixedElementLabel = "Festes Element",
    luckyNumbersLabel = "Glückszahlen",
    luckyDirectionLabel = "Glücksrichtung",
    elementVariantsTitle = "NACH ELEMENT",
    personalizedAnalysisTitle = "SARKASTISCHES PROFIL",
    infamousSectionTitle = "BERÜCHTIGTER ZWILLING",
    infamousExactMatch = "Gleiches Zeichen & Element",
    infamousSignMatch = "Gleiches Zeichen",
    infamousWhyLabel = "Berüchtigt für",
    infamousVerdictLabel = "Gemeinsamer Makel",
    omensRefreshHint = "Bei jedem Start neu",
)

private val TurkishStrings = AppStrings(
    appTitle = "Roast Zodiac",
    navToday = "Bilgi",
    navRoasts = "Kurabiye",
    navClash = "Kapışma",
    navSigns = "Burçlar",
    dailyAlmanac = "GÜNLÜK ALMANAK",
    damageReport = "HASAR RAPORU",
    questionableOmens = "ŞÜPHELİ ALAMETLER",
    upcomingRoastAlert = "SIRADAKİ LAF SOKMA",
    luckyObject = "Şanslı Eşya",
    luckyColor = "Şanslı Renk",
    avoidToday = "Uzak Dur",
    leastTerribleHour = "En Az Kötü Saat",
    crackCookie = "Kurabiye Kır",
    crackAnother = "Bir Tane Daha",
    share = "Paylaş",
    roastMeNow = "Şimdi Gömsün",
    scheduledLabel = "Planlı",
    alertsPaused = "Bildirimler Durdu",
    roastsTitle = "Şans Kurabiyesi",
    crackedPrefix = "KIRILDI",
    recentHits = "Son Atışlar",
    saved = "Kaydedilenler",
    savedEmpty = "Henüz kaydedilen laf yok. Tam isabet eden birini kaydet.",
    cookieSavedToast = "Kurabiye notu Kaydedilenler'de güncellendi.",
    clashTitle = "Burç Kapışması",
    clashSubtitle = "İki burcun bir hafta sonu tatilini ne kadar hızlı mahvedeceğini gör.",
    firstSuspect = "BİRİNCİ ŞÜPHELİ",
    secondSuspect = "İKİNCİ ŞÜPHELİ",
    firstArgument = "İlk Kavga",
    bestCase = "En İyi İhtimal",
    worstCase = "En Kötü İhtimal",
    howItEnds = "Nasıl Biter",
    randomize = "Rastgele",
    quickMatchupsPrefix = "HIZLI KAPIŞMALAR:",
    worstNemesis = "BAŞ DÜŞMAN",
    leastAwful = "EH İŞTE",
    signsTitle = "12 Şüpheli",
    signsSearchHint = "Burç, huy veya kusur ara...",
    signsEmpty = "Bu aramaya uyan burç suçlusu yok.",
    youBadge = "SEN",
    yearsPrefix = "Yıllar",
    backhandedStrengths = "SÖZDE GÜÇLÜ YÖNLER",
    fatalFlaws = "ÖLÜMCÜL KUSURLAR",
    secretFear = "GİZLİ KORKU",
    careerDestiny = "KARİYER KADERİ",
    clashWithPrefix = "Kapış:",
    settingsTitle = "Ayarlar",
    yourSign = "Burcun",
    change = "Değiştir",
    unsolicitedAlerts = "İSTENMEYEN UYARILAR",
    dailyRoastNotifications = "Günlük Laf Sokma Bildirimleri",
    dailyRoastNotificationsDesc = "Kadim hayvanlar kararlarını yargılasın",
    preferredDeliveryTime = "Tercih Edilen Saat",
    ambushFrequency = "Pusu Sıklığı",
    sendTestRoast = "Deneme Bildirimi At",
    brutalityLevel = "ACIMASIZLIK SEVİYESİ",
    appearance = "GÖRÜNÜM",
    languageSection = "DİL",
    pickerTitle = "Doğum Yılını İtiraf Et",
    pickerSubtitle = "Yılını seç ya da doğrudan hayvanına geç. Ocak veya Şubat başında doğduysan Ay Yeni Yılı'nı kontrol et.",
    byBirthYear = "DOĞUM YILINA GÖRE",
    orPickDirectly = "VEYA BURCUNU SEÇ",
    claimPrefix = "Seç:",
    applyTime = "Saati Uygula",
    cancel = "İptal",
    shareChooserTitle = "Acıyı paylaş",
    notifPermissionRationale = "Bildirimlere izin ver ki evren sana zamanında laf sokabilsin.",
    notifPermissionDenied = "Bildirimler kapalı. Yıldızlardan şimdilik kurtuldun.",
    notifSentConfirmation = "Taze bir laf sokma bildirim çubuğuna düştü.",
    notifScheduledMsg = "Günlük bildirim saati güncellendi.",
    notifDisabledMsg = "Bildirimler susturuldu. Korkakça ama saygıyı hak ediyor.",
    meterRomance = "Aşk",
    meterCareer = "Kariyer",
    meterFinances = "Para",
    meterSanity = "Akıl Sağlığı",
    cdLanguage = "Dil seç",
    onboardingWelcomeTag = "KOZMİK GERÇEKLİK KONTROLÜ",
    onboardingLangTitle = "Dilini Seç",
    onboardingLangSubtitle = "Yıldızların sana hangi dilde laf sokacağını belirle.",
    onboardingContinue = "Devam Et",
    onboardingYearTitle = "Kaç Yılında Doğdun?",
    onboardingYearSubtitle = "Çin burcunu ve acı gerçeği görmek için 1920 ile 2026 arası bir yıl gir.",
    onboardingYearHint = "örn. 1990",
    onboardingYearError = "1920 ile 2026 arasında geçerli bir yıl gir.",
    onboardingRevealCta = "Burcumu Göster",
    onboardingYourSignIs = "ÇİN BURCUN",
    onboardingEnterApp = "Roast Zodiac'a Gir",
    replayIntro = "Açılışı Tekrarla",
    cookieLimitTitle = "Kurabiye Kotası Doldu (3/3)",
    cookieLimitWarning = "Fazla kalori alma! Bugünlük 3 kurabiye hakkın doldu. Yarın taze kırıntılar için yine gelirsin.",
    cookieQuotaLabel = "Kalan hak",
    cookieButtonLocked = "Kota Doldu (3/3)",
    elementsSectionTitle = "5 Element & Özellikleri",
    elementsIntroNote = "Batı astrolojisindeki Hava/Su/Ateş/Toprak yerine Çin burçlarında 5 element vardır: Ağaç, Ateş, Toprak, Metal ve Su. Doğum yılının son rakamı elementini belirler.",
    yearDigitsLabel = "Yıl sonu",
    elementTraitsLabel = "TEMEL ÖZELLİKLER",
    elementBalanceLabel = "DENGE TAVSİYESİ",
    subTraitsTitle = "ALT ÖZELLİKLER & POLARİTE",
    polarityLabel = "Polarite",
    fixedElementLabel = "Sabit Element",
    luckyNumbersLabel = "Şanslı Sayılar",
    luckyDirectionLabel = "Şanslı Yön",
    elementVariantsTitle = "ELEMENTE GÖRE DEĞİŞİMİ",
    personalizedAnalysisTitle = "KİŞİSEL SARKASTİK ANALİZ",
    infamousSectionTitle = "TARİHTEKİ KARANLIK İKİZİN",
    infamousExactMatch = "Aynı burç & element",
    infamousSignMatch = "Aynı burç",
    infamousWhyLabel = "Vukuat Özeti",
    infamousVerdictLabel = "Ortak Noktanız",
    omensRefreshHint = "Her girişte yenilenir",
)

fun stringsFor(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.ENGLISH -> EnglishStrings
    AppLanguage.SPANISH -> SpanishStrings
    AppLanguage.GERMAN -> GermanStrings
    AppLanguage.TURKISH -> TurkishStrings
}

val LocalAppStrings = staticCompositionLocalOf { EnglishStrings }

fun ZodiacSign.localizedName(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> displayName
    AppLanguage.SPANISH -> when (this) {
        ZodiacSign.RAT -> "Rata"
        ZodiacSign.OX -> "Buey"
        ZodiacSign.TIGER -> "Tigre"
        ZodiacSign.RABBIT -> "Conejo"
        ZodiacSign.DRAGON -> "Dragón"
        ZodiacSign.SNAKE -> "Serpiente"
        ZodiacSign.HORSE -> "Caballo"
        ZodiacSign.GOAT -> "Cabra"
        ZodiacSign.MONKEY -> "Mono"
        ZodiacSign.ROOSTER -> "Gallo"
        ZodiacSign.DOG -> "Perro"
        ZodiacSign.PIG -> "Cerdo"
    }
    AppLanguage.GERMAN -> when (this) {
        ZodiacSign.RAT -> "Ratte"
        ZodiacSign.OX -> "Büffel"
        ZodiacSign.TIGER -> "Tiger"
        ZodiacSign.RABBIT -> "Hase"
        ZodiacSign.DRAGON -> "Drache"
        ZodiacSign.SNAKE -> "Schlange"
        ZodiacSign.HORSE -> "Pferd"
        ZodiacSign.GOAT -> "Ziege"
        ZodiacSign.MONKEY -> "Affe"
        ZodiacSign.ROOSTER -> "Hahn"
        ZodiacSign.DOG -> "Hund"
        ZodiacSign.PIG -> "Schwein"
    }
    AppLanguage.TURKISH -> when (this) {
        ZodiacSign.RAT -> "Sıçan"
        ZodiacSign.OX -> "Öküz"
        ZodiacSign.TIGER -> "Kaplan"
        ZodiacSign.RABBIT -> "Tavşan"
        ZodiacSign.DRAGON -> "Ejderha"
        ZodiacSign.SNAKE -> "Yılan"
        ZodiacSign.HORSE -> "At"
        ZodiacSign.GOAT -> "Keçi"
        ZodiacSign.MONKEY -> "Maymun"
        ZodiacSign.ROOSTER -> "Horoz"
        ZodiacSign.DOG -> "Köpek"
        ZodiacSign.PIG -> "Domuz"
    }
}

fun ZodiacElement.localizedName(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> displayName
    AppLanguage.SPANISH -> when (this) {
        ZodiacElement.WOOD -> "Madera"
        ZodiacElement.FIRE -> "Fuego"
        ZodiacElement.EARTH -> "Tierra"
        ZodiacElement.METAL -> "Metal"
        ZodiacElement.WATER -> "Agua"
    }
    AppLanguage.GERMAN -> when (this) {
        ZodiacElement.WOOD -> "Holz"
        ZodiacElement.FIRE -> "Feuer"
        ZodiacElement.EARTH -> "Erde"
        ZodiacElement.METAL -> "Metall"
        ZodiacElement.WATER -> "Wasser"
    }
    AppLanguage.TURKISH -> when (this) {
        ZodiacElement.WOOD -> "Ağaç"
        ZodiacElement.FIRE -> "Ateş"
        ZodiacElement.EARTH -> "Toprak"
        ZodiacElement.METAL -> "Metal"
        ZodiacElement.WATER -> "Su"
    }
}

fun RoastIntensity.localizedShort(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> shortLabel
    AppLanguage.SPANISH -> when (this) {
        RoastIntensity.MILD -> "Suave"
        RoastIntensity.BRUTAL -> "Brutal"
        RoastIntensity.EXISTENTIAL -> "Nuclear"
    }
    AppLanguage.GERMAN -> when (this) {
        RoastIntensity.MILD -> "Mild"
        RoastIntensity.BRUTAL -> "Brutal"
        RoastIntensity.EXISTENTIAL -> "Nuklear"
    }
    AppLanguage.TURKISH -> when (this) {
        RoastIntensity.MILD -> "Hafif"
        RoastIntensity.BRUTAL -> "Sert"
        RoastIntensity.EXISTENTIAL -> "Nükleer"
    }
}

fun RoastIntensity.localizedLabel(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> label
    AppLanguage.SPANISH -> when (this) {
        RoastIntensity.MILD -> "Pasivo-agresivo"
        RoastIntensity.BRUTAL -> "Brutalmente honesto"
        RoastIntensity.EXISTENTIAL -> "Crisis existencial"
    }
    AppLanguage.GERMAN -> when (this) {
        RoastIntensity.MILD -> "Passiv-aggressiv"
        RoastIntensity.BRUTAL -> "Brutal ehrlich"
        RoastIntensity.EXISTENTIAL -> "Existenzkrise"
    }
    AppLanguage.TURKISH -> when (this) {
        RoastIntensity.MILD -> "Pasif-agresif"
        RoastIntensity.BRUTAL -> "Acımasızca dürüst"
        RoastIntensity.EXISTENTIAL -> "Varoluşsal kriz"
    }
}

fun RoastIntensity.localizedDescription(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> description
    AppLanguage.SPANISH -> when (this) {
        RoastIntensity.MILD -> "Indirecta educada apta para oficina"
        RoastIntensity.BRUTAL -> "Verdad filosa sin almohadón"
        RoastIntensity.EXISTENTIAL -> "Decepción cósmica milenaria"
    }
    AppLanguage.GERMAN -> when (this) {
        RoastIntensity.MILD -> "Höflicher Seitenhieb mit HR-Siegel"
        RoastIntensity.BRUTAL -> "Scharfe Wahrheit ohne Polster"
        RoastIntensity.EXISTENTIAL -> "Uralte kosmische Enttäuschung"
    }
    AppLanguage.TURKISH -> when (this) {
        RoastIntensity.MILD -> "Kibar ama iğneleyici bakış"
        RoastIntensity.BRUTAL -> "Yumuşatmasız acı gerçek"
        RoastIntensity.EXISTENTIAL -> "Kadim kozmik hayal kırıklığı"
    }
}

fun RoastFrequency.localizedLabel(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> label
    AppLanguage.SPANISH -> when (this) {
        RoastFrequency.DAILY -> "Una vez al día"
        RoastFrequency.TWICE_DAILY -> "Dos veces al día"
        RoastFrequency.RELENTLESS -> "Cada 6 horas"
    }
    AppLanguage.GERMAN -> when (this) {
        RoastFrequency.DAILY -> "Täglich"
        RoastFrequency.TWICE_DAILY -> "Zweimal täglich"
        RoastFrequency.RELENTLESS -> "Alle 6 Stunden"
    }
    AppLanguage.TURKISH -> when (this) {
        RoastFrequency.DAILY -> "Günde bir"
        RoastFrequency.TWICE_DAILY -> "Günde iki"
        RoastFrequency.RELENTLESS -> "6 saatte bir"
    }
}

fun ThemeMode.localizedLabel(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> label
    AppLanguage.SPANISH -> when (this) {
        ThemeMode.SYSTEM -> "Sistema"
        ThemeMode.DARK -> "Laca"
        ThemeMode.LIGHT -> "Papel"
    }
    AppLanguage.GERMAN -> when (this) {
        ThemeMode.SYSTEM -> "System"
        ThemeMode.DARK -> "Lack"
        ThemeMode.LIGHT -> "Papier"
    }
    AppLanguage.TURKISH -> when (this) {
        ThemeMode.SYSTEM -> "Sistem"
        ThemeMode.DARK -> "Koyu"
        ThemeMode.LIGHT -> "Kağıt"
    }
}
