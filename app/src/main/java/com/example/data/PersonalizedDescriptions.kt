package com.example.data

data class PersonalizedAnalysis(
    val title: String,
    val paragraphs: List<String>,
)

object PersonalizedDescriptions {

    fun build(
        sign: ZodiacSign,
        element: ZodiacElement,
        language: AppLanguage,
    ): PersonalizedAnalysis {
        val signName = sign.localizedName(language)
        val elemName = element.localizedName(language)
        val profile = LocalizedRoastContent.signProfile(sign, language)
        val guide = ZodiacElementsCatalog.elementGuides(language).first { it.element == element }

        return when (language) {
            AppLanguage.TURKISH -> buildTurkish(sign, element, signName, elemName, profile, guide)
            AppLanguage.SPANISH -> buildSpanish(sign, element, signName, elemName, profile, guide)
            AppLanguage.GERMAN -> buildGerman(sign, element, signName, elemName, profile, guide)
            AppLanguage.ENGLISH -> buildEnglish(sign, element, signName, elemName, profile, guide)
        }
    }

    private fun buildTurkish(
        sign: ZodiacSign,
        element: ZodiacElement,
        signName: String,
        elemName: String,
        profile: LocalizedSignProfile,
        guide: LocalizedElementGuide,
    ): PersonalizedAnalysis {
        val elementFlavor = when (element) {
            ZodiacElement.WOOD -> "Ağaç elementinin de katkısıyla sürekli yeni dallar açıp her şeye 'bu sefer kesin bitiriyorum' diye başlıyorsun; ama masandaki yarım kalan planlar küçük bir orman kurmaya yetiyor. İdealizmin takdire şayan, gerçekçilikle arandaki mesafe ise bazen kıtalar arası uçuş gerektiriyor."
            ZodiacElement.FIRE -> "Üzerine Ateş elementi de eklenince sabır süren kibrit çöpünden kısa oluyor. Odaya girdiğin an enerji yükseliyor, tartışma çıkınca ise itfaiyeyi aramak kimsenin aklına gelmeden ortalık ısınıyor. 'Ben sadece dürüstüm' cümlesini kalkan gibi kullanıp sonra insanların neden sustuğuna şaşırıyorsun."
            ZodiacElement.EARTH -> "Toprak elementi sana güvenilirlik vermiş ama yanında beton gibi bir inat da hediye etmiş. Planın beş milim şaşsa yüzünde küçük bir devlet krizi beliriyor. Mantıklısın, sağlamsın; yine de fikrini değiştirmek için bazen noter onaylı dilekçe ve üç mevsim beklemek gerekiyor."
            ZodiacElement.METAL -> "Metal elementiyle birleşince standartların gökdelen katına çıkmış. Her eğri tabloyu, her geç kalan mesajı ve her küçük mantık hatasını anında tespit eden bir iç denetçin var. Disiplinin etkileyici ama insanlar seninle sohbet ederken arada sırada sınava girmiş gibi terliyor."
            ZodiacElement.WATER -> "Su elementi sezgilerini keskinleştirmiş, ama beyninin arka planında da hiç kapanmayan 47 sekme açmış. Herkesin söylemediğini bile duyduğunu sanıp gece saat 02:30'da üç ay önceki bir cümleyi yeniden analiz ediyorsun. Empatin güçlü, fakat başkasının dramını ücretsiz üstlenmekte üstüne yok."
        }
        val signDeep = when (sign) {
            ZodiacSign.RAT -> "Sıçan olarak hayatta hiçbir fırsatı—özellikle ikram varsa—ıskalamamak için doğmuşsun. Çevrendekiler seni pratik ve hazırcevap sanıyor; oysa sen arka planda hangi kuponun ne zaman biteceğini ve kimin sana 2019'dan beri bir iyilik borçlu olduğunu sessizce arşivliyorsun."
            ZodiacSign.OX -> "Öküz doğanların en meşhur yeteneği, tüm yükü tek başına sırtlanıp yardım teklif edilince 'yok ben hallederim' demek ve sonra bu sessiz fedakârlığı üç yıl boyunca tatlı bir sitem olarak saklamaktır. Sağlamlığın efsanevi, ama bazen biraz esnemek gökyüzünü yıkmaz."
            ZodiacSign.TIGER -> "Kaplan enerjin yüzünden hayatı sürekli bir fragman gibi yaşıyorsun. Normal bir hafta sonu planı bile senin elinde ya dev bir maceraya ya da 'acaba neden böyle yaptık' toplantısına dönüşüyor. Cesaretin büyük; tek sorun, kullanım kılavuzunu genelde felaketten sonra okuman."
            ZodiacSign.RABBIT -> "Tavşan zarafetiyle ortamın en sakin insanı gibi görünüyorsun ama zihninin içinde acil çıkış planları, 'ya şöyle derse' senaryoları ve iptal mesajı taslakları dönüp duruyor. Çatışmadan kaçmak için o kadar kibar davranıyorsun ki sonunda istemediğin üç plana aynı akşam evet demiş oluyorsun."
            ZodiacSign.DRAGON -> "Ejderha olarak sıradan olmayı kişisel hakaret gibi algılıyorsun. Yeni bir fikir bulduğunda daha yarısı bitmeden alkışın gelmesini bekliyorsun; hafif bir eleştiri ise sende imparatorluğa ihanet etkisi yaratıyor. Parlıyorsun, evet—ama arada bir spot ışığını başkalarına da tutsan küflenmez."
            ZodiacSign.SNAKE -> "Yılan sezginle insanları ilk beş saniyede çözüyorsun, sonra bunu belli etmeyip stratejik sessizlik moduna geçiyorsun. Karşındakiler seni gizemli sanıyor; aslında çoğu zaman 'şu an uğraşamayacağım' modundasın. Unutmamak güçlü yanın ama her şeyi cumaya kadar içinde tutmak da yorucu."
            ZodiacSign.HORSE -> "At ruhun rutini görünce kaşlarını çatıyor. Bir fikir parladığında hızın efsanevi; ancak heyecan yüzde 78'e ulaştığında gözün ufuktaki yeni parlak şeye kayıyor. Özgürlüğüne düşkün olman güzel, fakat takvimdeki sıradan bir salı akşamı aslında zindan değildir."
            ZodiacSign.GOAT -> "Keçi duyarlılığıyla estetik, duygular ve ambiyans senin anayasan gibi. Bir mum ışığı seni mutlu edebilirken, kötü bir ışık veya geciken kargo bütün moral dengeni altüst edebiliyor. Yaratıcılığın yüksek; ama 'moralim yerine gelsin' diyerek sepete attığın şeyleri cüzdanın affetmekte zorlanıyor."
            ZodiacSign.MONKEY -> "Maymun zekânla en sıkıcı ortamda bile beş saniyede kaos çıkarıp sonra en masum yüzü takınabiliyorsun. Sorun çözmekte üstüne yok ama sorun kalmayınca sıkılıp yenisini icat etmen de an meselesi. Esprilerin harika, sadece bazen zamanlamayı bir saniye daha kontrol etmek hayat kurtarır."
            ZodiacSign.ROOSTER -> "Horoz dikkatiyle dünyayı sürekli kalite kontrolünden geçiriyorsun. İnsanların görmediği dağınıklığı, yazım hatasını ve iki dakikalık gecikmeyi anında yakalıyorsun. Sen buna 'yardımcı olmak' diyorsun, çevrendekiler ise arada bir küçük bir denetimden geçmiş gibi hissediyor."
            ZodiacSign.DOG -> "Köpek sadakatin eşsiz, ama senin güven çemberine girmek için adayların 17 gizli karakter sınavını geçmesi gerekiyor. Birine gönül verdin mi sonuna kadar korursun; fakat küçük bir tutarsızlık sezdiğinde içindeki savcı anında cübbesini giyip dosyayı açar."
            ZodiacSign.PIG -> "Domuz sıcakkanlılığınla gittiğin her ortamı güzelleştiriyorsun, özellikle de masada iyi yemek varsa. 'Hayat kısa, tadını çıkar' felsefen oldukça ikna edici; ama bazen kısa bir market işi nasıl üç saatlik lüks bir öğle yemeğine dönüştü diye kendine bile sormadan edemiyorsun."
        }
        val closing = "Özetle bir $elemName $signName olarak en tehlikeli süper gücün: ${profile.strengths.first().lowercase()} ile ${profile.flaws.first().lowercase()} arasında tek saniyede geçiş yapabilmen. Denge tavsiyesi: ${guide.balanceTip}"

        return PersonalizedAnalysis(
            title = "${element.symbol} $elemName $signName Raporu",
            paragraphs = listOf(
                signDeep,
                elementFlavor,
                closing,
            ),
        )
    }

    private fun buildEnglish(
        sign: ZodiacSign,
        element: ZodiacElement,
        signName: String,
        elemName: String,
        profile: LocalizedSignProfile,
        guide: LocalizedElementGuide,
    ): PersonalizedAnalysis {
        val elementFlavor = when (element) {
            ZodiacElement.WOOD -> "With Wood layered on top, you keep sprouting brand-new plans while the last five politely gather dust. Your optimism is refreshing; your relationship with finishing dates is purely long-distance."
            ZodiacElement.FIRE -> "Add Fire to the mix and your patience shrinks to matchstick length. You light up every room immediately—and occasionally torch the group chat before anyone checks the smoke alarm. Calling it 'brutal honesty' only saves you half the time."
            ZodiacElement.EARTH -> "Earth hands you rock-solid reliability along with a streak of stubbornness that could outlast a glacier. You thrive on order, practicality, and quietly judging spontaneous plans made after 6 PM."
            ZodiacElement.METAL -> "Metal sharpens your standards to surgical precision. You notice crooked frames, sloppy texts, and weak logic instantly—impressive, though friends occasionally feel like they're passing a surprise inspection."
            ZodiacElement.WATER -> "Water boosts your intuition while secretly opening 47 background tabs in your brain. You read rooms effortlessly, then replay a slightly awkward sentence from three months ago at 2:30 AM."
        }
        val signDeep = "As a $elemName $signName (${profile.archetype}), you walk through life with unmistakable flair: ${profile.oneLineRoast} People admire your strengths—${profile.strengths.joinToString(", ").lowercase()}—right up until your fatal habits steal the spotlight."
        val closing = "In short, you're a rare cocktail of charm and chaos who still insists ${profile.secretFear.lowercase().removeSuffix(".")} is totally unrelated to you. Balance tip: ${guide.balanceTip}"
        return PersonalizedAnalysis(
            title = "${element.symbol} $elemName $signName Dossier",
            paragraphs = listOf(signDeep, elementFlavor, closing),
        )
    }

    private fun buildSpanish(
        sign: ZodiacSign,
        element: ZodiacElement,
        signName: String,
        elemName: String,
        profile: LocalizedSignProfile,
        guide: LocalizedElementGuide,
    ): PersonalizedAnalysis {
        val elementFlavor = when (element) {
            ZodiacElement.WOOD -> "Con Madera encima, abres mil proyectos nuevos mientras los anteriores siguen esperando milagros. Tu idealismo encanta, pero tu relación con las fechas límite es estrictamente a distancia."
            ZodiacElement.FIRE -> "El Fuego reduce tu paciencia al tamaño de un fósforo. Iluminas el lugar al entrar y a veces incendias el chat grupal antes de leer completo. Llamarlo 'sinceridad' solo te salva la mitad de las veces."
            ZodiacElement.EARTH -> "La Tierra te da estabilidad real junto con una terquedad digna de monumento. Adoras la lógica y el orden, y miras con sospecha cualquier plan improvisado después de las 6 PM."
            ZodiacElement.METAL -> "El Metal afila tus estándares al nivel de auditoría internacional. Detectas cuadros chuecos y excusas flojas en segundos, aunque tus amigos a veces sientan que rinden examen."
            ZodiacElement.WATER -> "El Agua dispara tu intuición pero deja 47 pestañas abiertas en tu mente. Lees el ambiente rápido y luego repasas a las 2:30 AM una frase incómoda de hace tres meses."
        }
        val signDeep = "Como $signName de $elemName (${profile.archetype}), te defines así: ${profile.oneLineRoast} La gente aprecia tus virtudes (${profile.strengths.first().lowercase()}) hasta que tus defectos toman el micrófono."
        val closing = "En resumen, una mezcla memorable de encanto y caos. Consejo de equilibrio: ${guide.balanceTip}"
        return PersonalizedAnalysis(
            title = "${element.symbol} Análisis $signName de $elemName",
            paragraphs = listOf(signDeep, elementFlavor, closing),
        )
    }

    private fun buildGerman(
        sign: ZodiacSign,
        element: ZodiacElement,
        signName: String,
        elemName: String,
        profile: LocalizedSignProfile,
        guide: LocalizedElementGuide,
    ): PersonalizedAnalysis {
        val elementFlavor = when (element) {
            ZodiacElement.WOOD -> "Mit Holz obendrauf startest du ständig neue Äste, während alte Pläne leise verstauben. Dein Idealismus glänzt – dein Verhältnis zu Abgabeterminen ist eher locker."
            ZodiacElement.FIRE -> "Feuer schrumpft deine Geduld auf Streichholzlänge. Du erhellst jeden Raum sofort und zündest den Gruppenchat manchmal schon an, bevor alle fertig gelesen haben."
            ZodiacElement.EARTH -> "Erde schenkt dir Verlässlichkeit plus eine Sturheit, die Gletscher überdauert. Struktur tut dir gut; Spontanpläne nach 18 Uhr wirken auf dich verdächtig."
            ZodiacElement.METAL -> "Metall schärft deine Maßstäbe auf Prüfungsniveau. Schiefe Bilder und schwache Ausreden fallen dir sofort auf – manchmal wirkt ein Kaffee mit dir wie ein Audit."
            ZodiacElement.WATER -> "Wasser stärkt deine Intuition, öffnet aber im Kopf 47 Hintergrund-Tabs. Du durchschaust andere schnell und grübelst um 2:30 Uhr über einen alten Nebensatz."
        }
        val signDeep = "Als $elemName-$signName (${profile.archetype}) gilt für dich: ${profile.oneLineRoast} Deine Stärken (${profile.strengths.first().lowercase()}) glänzen, bis deine Makel die Bühne stürmen."
        val closing = "Kurz gesagt: eine unvergessliche Mischung aus Charme und Chaos. Balance-Tipp: ${guide.balanceTip}"
        return PersonalizedAnalysis(
            title = "${element.symbol} $elemName-$signName-Analyse",
            paragraphs = listOf(signDeep, elementFlavor, closing),
        )
    }
}
