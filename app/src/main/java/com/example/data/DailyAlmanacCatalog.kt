package com.example.data

import kotlin.math.abs

internal data class AlmanacEntry(
    val lunarVibe: String,
    val headline: String,
    val prophecy: String,
)

internal object DailyAlmanacCatalog {

    private fun mix(vararg parts: Int): Int {
        var h = 23
        for (p in parts) {
            h = h * 37 + p
        }
        return abs(h)
    }

    fun build(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        sessionSeed: Int,
        language: AppLanguage,
    ): AlmanacEntry = when (language) {
        AppLanguage.TURKISH -> buildTurkish(sign, element, intensity, sessionSeed)
        AppLanguage.ENGLISH -> buildEnglish(sign, element, intensity, sessionSeed)
        AppLanguage.SPANISH -> DailyAlmanacLocalized.buildSpanish(sign, element, intensity, sessionSeed)
        AppLanguage.GERMAN -> DailyAlmanacLocalized.buildGerman(sign, element, intensity, sessionSeed)
    }

    private fun buildTurkish(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        sessionSeed: Int,
    ): AlmanacEntry {
        val sName = sign.localizedName(AppLanguage.TURKISH)
        val eName = element.localizedName(AppLanguage.TURKISH)
        val idx = sign.ordinal

        val vibes = listOf(
            "İstenmeyen Fikirler Günü",
            "Hafif Pişmanlık Arifesi",
            "Bozuk Şarj Kablosu Saati",
            "Gönderilmeyen Taslaklar Döngüsü",
            "Anlık Sepet Gecesi",
            "Dinliyormuş Gibi Yapma Çağı",
            "Soğumuş Çay Sabahı",
            "Sesli Mesajdan Kaçış Günü",
            "Yüksek Sesli Çiğneme Mevsimi",
            "Şüpheli Saç Kesimi Kehaneti",
            "Üçüncü Alarm Erteleme Şafağı",
            "Tümünü Yanıtla Kaosu",
        )

        val headlines = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Bugün hırslarını kısık seste kullan.",
                "Evren o maili tekrar okumanı nazikçe öneriyor.",
                "Küçük zaferler genelde insanlardan kaçmakta gizli.",
                "$sName için kibar ama gerçekçi bir mola vakti.",
                "Özgüvenin güzel duruyor; yedek plan daha da güzel.",
                "Bugün sadece bir işi yarım bırakmamak büyük başarı.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Yıldızlar plan yapmıyor, kıs kıs gülüyor.",
                "Başrol havası, figüran icraatı.",
                "Buna sezgi deme. İki kere salladın, tutmadı.",
                "Konfor alanın aradı, boşanmak istiyormuş.",
                "Büyük planlar hazır, takvimde yer yok.",
                "$sName egosu bugün mesaiye erken başladı.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Binlerce yıllık astronomi, üç alarmı ertelemen içinmiş.",
                "Göksel ejderha bile taslaklarından yoruldu.",
                "Yıldız tozusun ama genelde sandalye üstü çamaşır tozusun.",
                "Evren sonsuz büyüyor, senin sabrın küçülüyor.",
                "Tarih tekerrür ediyor; özellikle gece sepetlerinde.",
                "Koca galaksi bir $sName doğaçlamasını izliyor.",
            )
        }

        val openers = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Bugün klasik $eName $sName enerjisi sahnede.",
                "$eName elementli $sName burcu için sakin ama iğneleyici bir gün.",
                "Yıldızlar bir $sName olarak temposunu biraz düşürmeni fısıldıyor.",
                "Bugünün atmosferi tam bir $eName $sName özeti gibi.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Gece yarısına kadar zirve $eName $sName saçmalığı bekleniyor.",
                "$eName $sName reflekslerin bugün hiç saklanmıyor.",
                "Evren bugün $sName alışkanlıklarını spot ışığına çıkardı.",
                "Kısa özet: bugün fazlaca $eName $sName davranıyorsun.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Koca evrenin umursamazlığında bir $eName $sName hâlâ doğaçlama gidiyor.",
                "Dört bin yıllık takvim döndü dolaştı, yine senin $sName kararına geldi.",
                "Kozmik arşivlerde bugün $eName $sName dosyası yeniden açıldı.",
                "Yıldızlar milyarlarca yıl parladı ve sonunda bugünkü $sName planını gördü.",
            )
        }

        val signLines = when (sign) {
            ZodiacSign.RAT -> listOf(
                "Tarayıcı sekmelerini biriktirip buna 'araştırma' deme.",
                "İkram masasının çevresindeki stratejik kibarlığın fark ediliyor.",
                "Süresi geçmiş kuponları saklamak hâlâ yatırım sayılmıyor.",
                "Hesabı eşit bölmemek için geliştirdiğin zihinsel matematik etkileyici.",
                "2014'teki küçük olayı bugün gündeme getirme dürtüne diren.",
            )
            ZodiacSign.OX -> listOf(
                "Kimse senden yardım istemedi ama yine sessizce tüm yükü omuzladın.",
                "Restoran seçimini başkasına bırak ki kimse kibarlıktan aç kalmasın.",
                "Tek kelimelik 'tamam.' mesajların etrafta hafif panik yaratıyor.",
                "Fikir değiştirmen 14 iş günü sürüyor, bugün bunu 7'ye indirmeyi dene.",
                "İnatçılığın duvarları kıskandırıyor ama bazen sadece kapı açmak yeter.",
            )
            ZodiacSign.TIGER -> listOf(
                "Gaza gelip bütün organizasyonu üstlenmene tek bir cümle kaldı.",
                "Sözleşmenin altındaki küçük yazıları bugün en azından bir kez tara.",
                "Salı olmadan yedi yeni hobi başlatma rekorunu korumana gerek yok.",
                "'Bunu hallederim, çok kolay' demeden önce altı saniye sessizce say.",
                "Başrol konuşman etkileyici ama kimse mikrofon istememişti.",
            )
            ZodiacSign.RABBIT -> listOf(
                "Bugün üç plan yerine sadece bir tanesini son dakikada iptal et.",
                "Önceden mesaj atmadan gelen aramalara karşı ruhunu şimdiden hazırla.",
                "Kibarca 'olur' deyip içten içe balkon çıkışını hesaplamayı bırak.",
                "Yatağını romantize etmek güzel ama gün ışığı da bedava.",
                "Küçük bir eleştiriyi üç perdelik tiyatroya çevirmemeye çalış.",
            )
            ZodiacSign.DRAGON -> listOf(
                "Zor bir mesaja cevap verdiğin için trompet sesi beklemeyi bırak.",
                "Spot ışığını on dakika paylaş; merak etme paslanmaz.",
                "Eleştiriyi kişisel ihanet saymadan önce iki yudum su iç.",
                "Konuşmaya dramatik bir es vererek başlaman herkesi geriyor.",
                "Başkalarının da takvimi olduğunu bugün şaşkınlıkla hatırlayabilirsin.",
            )
            ZodiacSign.SNAKE -> listOf(
                "Gizemli sessizliğin kadim bilgelik değil, 'göndermeyi unuttum' gibi duruyor.",
                "Mesajı okuyup dokuz saat beklemek yerine tek bir net cümle kur.",
                "Küçük intikam planları yerine bugün sade bir yürüyüş dene.",
                "İnsanların duruşunu bakışınla yargıladığın çok belli oluyor.",
                "Havadan sudan sohbetten nefret etsen de iki dakika dayanabilirsin.",
            )
            ZodiacSign.HORSE -> listOf(
                "Yeni kaçış planın harika görünüyor, tabii iptal ücretine bakana kadar.",
                "Yeni bir maceraya koşmadan önce yarım kalan bir işi bitir.",
                "Salı günkü rutin randevu aslında özgürlüğüne tehdit değil.",
                "'Yakında görüşürüz' dedikten sonra üç yıl kaybolmama denemesi yap.",
                "Gece yarısı gelen enerjini buzdolabı düzenlemeye harcama.",
            )
            ZodiacSign.GOAT -> listOf(
                "Estetik mum ışığı maalesef kirayı ödemiyor.",
                "Duygusal alışveriş sepetini ödeme ekranına gelmeden kapat.",
                "Tek bir e-posta atmak için beş kişiden moral desteği toplamana gerek yok.",
                "Bulutlardan duygulanman tatlı ama son teslim tarihi yaklaşıyor.",
                "Bugün altı kokulu mum yerine eve bir adet çalışan pil al.",
            )
            ZodiacSign.MONKEY -> listOf(
                "Esprin gerçekten komik ama zamanlaması stratejik olarak felaket.",
                "Ortamı karıştırıp 'ben dramadan nefret ederim' deme hakkın doldu.",
                "On iki saniye boyunca ciddi kalma denemesi bugün çok ses getirebilir.",
                "Kısa yol ararken normal yoldan iki kat uzun bir macera çıkarabilirsin.",
                "Her soruna zeki bir mazeret bulmak bazen çözmekten zor.",
            )
            ZodiacSign.ROOSTER -> listOf(
                "Mutfak tezgâhı için kimse senden canlı denetim raporu istemedi.",
                "Bugün kusurlu bir şeyi 'ama' eklemeden övmeyi dene.",
                "İki dakikalık gecikme bir insanlık suçu değil, derin nefes al.",
                "Rahat giyinmek için kırk dakika hazırlanman tam bir sanat eseri.",
                "Küçük bir yazım hatasını iki gün boyunca yaşatmana gerek yok.",
            )
            ZodiacSign.DOG -> listOf(
                "Her tuhaf mesaj tonu arkasında gizli bir komplo barındırmıyor.",
                "İnsanlara en azından akşam yemeğine kadar ufak bir şans tanı.",
                "En kötüsünü bekleyip haklı çıkınca sevinme dürtünü dizginle.",
                "Sohbet ortamını bir anda etik kuruluna çevirmemeye çalış.",
                "Telesekreterle tartışmaya girmen hâlâ zafer sayılmıyor.",
            )
            ZodiacSign.PIG -> listOf(
                "'Bunu hak ettim' cümlesi bugün biraz fazla mesai yapabilir.",
                "Kısa bir market alışverişini üç saatlik ziyafete çevirmeden eve dön.",
                "Abartılı restoran yorumlarına inanmadan önce cüzdanına sor.",
                "Rahatlamayı üretkenlik sanma huyun bugün zirvede olabilir.",
                "Kendini şımartmadan önce en azından ertelediğin bir işi tamamla.",
            )
        }

        val closers = listOf(
            "İnadına su iç ve telesekreterle tartışmaya girme.",
            "Bugünkü hedef: 'şüpheli derecede işlevsel' görünmek.",
            "İşler karışırsa düşünceli başını salla ve Merkür'ü suçla.",
            "Mümkünse büyük kararları yemekten sonraya bırak.",
            "Kısa bir mola al; evren birkaç dakika bekleyebilir.",
            "Kendine küçük bir zafer seç ve abartmadan kutla.",
        )

        val vibe = vibes[mix(sessionSeed, idx * 7, 13) % vibes.size]
        val headline = headlines[mix(sessionSeed, idx * 11, intensity.ordinal * 5, 19) % headlines.size]
        val opener = openers[mix(sessionSeed, idx * 13, element.ordinal * 3, 29) % openers.size]
        val middle = signLines[mix(sessionSeed, idx * 17, 37) % signLines.size]
        val closer = closers[mix(sessionSeed, idx * 23, 43) % closers.size]

        return AlmanacEntry(
            lunarVibe = vibe,
            headline = headline,
            prophecy = "$opener $middle $closer",
        )
    }

    private fun buildEnglish(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        sessionSeed: Int,
    ): AlmanacEntry {
        val sName = sign.displayName
        val eName = element.displayName
        val idx = sign.ordinal

        val vibes = listOf(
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
            "Dawn of Snoozed Alarms",
            "Afternoon of Silent Judgments",
        )

        val headlines = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Today asks you to use your indoor ambitions.",
                "The universe gently suggests rereading that email.",
                "Small victories are available, mostly in avoiding people.",
                "Your aura smells faintly of rescheduled dentist visits.",
                "Confidence looks great on you. A backup plan looks better.",
                "A calm pause might save the $sName hour.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "The stars are laughing, not plotting.",
                "Main-character energy, supporting-cast execution.",
                "Stop calling it intuition. You just guessed twice.",
                "Your comfort zone called. It wants a divorce.",
                "Big plans ahead. Zero calendar space behind them.",
                "$sName pride clocked in way too early.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Millennia of astronomy led to you ignoring three alarms.",
                "Even the celestial dragon is exhausted by your drafts.",
                "You are stardust. Unfortunately, mostly laundry-chair stardust.",
                "The cosmos expands infinitely. Your patience doesn't.",
                "History repeats itself, mostly in your impulse purchases.",
                "An entire galaxy is watching one $sName improvise.",
            )
        }

        val openers = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Classic $eName $sName behavior is trending today.",
                "A mildly pointed day for every $eName $sName.",
                "The stars politely suggest pacing your $sName energy.",
                "Today carries peak $eName $sName energy with light turbulence.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Peak $eName $sName nonsense is forecast from dawn to midnight.",
                "Your $eName $sName reflexes are completely unhidden today.",
                "The cosmos placed your $sName habits directly under a spotlight.",
                "Short forecast: maximum $eName $sName energy detected.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Across the vast indifference of the cosmos, one $eName $sName insists on winging it.",
                "Four thousand years of lunar math ended at today's $sName choice.",
                "The celestial archive reopened your $eName $sName file this morning.",
                "Billions of stars burned brightly just to observe this $sName plan.",
            )
        }

        val signLines = when (sign) {
            ZodiacSign.RAT -> listOf(
                "Resist the urge to hoard browser tabs and call it research.",
                "Somebody notices your strategic friendliness near the snack table.",
                "Expired coupons still do not qualify as an investment strategy.",
                "Your mental gymnastics to avoid splitting the bill evenly are impressive.",
                "Let that minor grudge from 2014 rest for one afternoon.",
            )
            ZodiacSign.OX -> listOf(
                "Nobody asked, yet you quietly loaded the whole project onto your back.",
                "Let someone else pick the restaurant before everyone starves politely.",
                "One-word 'fine.' texts are causing minor earthquakes nearby.",
                "Try cutting your opinion-change lead time down from 14 business days.",
                "Your stubbornness impresses concrete, but opening the door works faster.",
            )
            ZodiacSign.TIGER -> listOf(
                "You are one bold speech away from accidentally running the whole event.",
                "Consider reading the fine print at least once before leaping.",
                "You do not need to launch seven new hobbies before Tuesday.",
                "Pause for six full seconds before saying 'that sounds easy.'",
                "Your keynote energy is thrilling, even when nobody asked for a speech.",
            )
            ZodiacSign.RABBIT -> listOf(
                "Cancel only one plan today—not three.",
                "Prepare your nervous system for the horror of an unannounced phone call.",
                "Stop nodding politely while secretly scanning for the garden exit.",
                "Romancing your bed is cozy, but daylight is technically free.",
                "Try not to turn mild feedback into a three-act tragedy.",
            )
            ZodiacSign.DRAGON -> listOf(
                "Stop waiting for a trumpet fanfare just because you answered a tough text.",
                "Share the spotlight for ten minutes; it will not rust.",
                "Take two sips of water before treating feedback like treason.",
                "Your dramatic pauses are making the room check the clock.",
                "Remember that other people also own functioning calendars.",
            )
            ZodiacSign.SNAKE -> listOf(
                "Your cryptic silence reads less like wisdom and more like forgetting to hit send.",
                "Instead of waiting nine hours to reply, try one complete sentence.",
                "Trade elaborate petty schemes for a calm walk outside.",
                "People can feel you judging their posture from across the street.",
                "You can survive two minutes of harmless small talk today.",
            )
            ZodiacSign.HORSE -> listOf(
                "That shiny new escape plan looks thrilling until you check cancellation fees.",
                "Finish one half-built project before galloping off to the next.",
                "A recurring Tuesday appointment is not actually a prison sentence.",
                "Try not to vanish for three years after saying 'see you soon.'",
                "Do not spend your midnight burst of energy reorganizing the fridge.",
            )
            ZodiacSign.GOAT -> listOf(
                "Aesthetic lighting cannot pay rent, though you will certainly try.",
                "Close the therapy-shopping tab before reaching checkout.",
                "You do not need five pep talks to send a single email.",
                "Being moved by clouds is lovely, but deadlines still count.",
                "Buy actual batteries today instead of a sixth scented candle.",
            )
            ZodiacSign.MONKEY -> listOf(
                "Your joke is objectively hilarious and strategically terrible timing.",
                "Stirring drama while swearing you hate drama expires today.",
                "Staying serious for twelve straight seconds might stun the room.",
                "Your clever shortcut threatens to double the trip length.",
                "Inventing creative excuses sometimes takes longer than doing the chore.",
            )
            ZodiacSign.ROOSTER -> listOf(
                "Nobody requested a live performance review of the kitchen counter.",
                "Compliment one imperfect thing without sneaking in a 'but.'",
                "Arriving two minutes late is not a federal offense.",
                "Spending forty minutes perfecting a 'casual' outfit is true art.",
                "Let one tiny typo pass quietly into history.",
            )
            ZodiacSign.DOG -> listOf(
                "Not every weird tone in a text hides a grand conspiracy.",
                "Give reality a modest benefit of the doubt—at least until dinner.",
                "Resist celebrating too loudly when your worst guess turns out right.",
                "Try not to turn brunch into an impromptu ethics hearing.",
                "Arguing with automated phone menus still does not earn points.",
            )
            ZodiacSign.PIG -> listOf(
                "Today's luxury impulse wears a convincing 'you earned it' badge.",
                "Return from a quick errand without turning it into a three-hour feast.",
                "Check your wallet before trusting glowing restaurant hype.",
                "Confusing comfort with productivity is trending strongly today.",
                "Finish one postponed task before ordering the bonus appetizer.",
            )
        }

        val closers = listOf(
            "Drink water out of spite and don't argue with automated voice menus.",
            "Aim for 'suspiciously functional' and call it an imperial triumph.",
            "If all else fails, nod thoughtfully and blame Mercury—wrong system, nobody checks.",
            "Postpone major decisions until after an actual meal.",
            "Take one real break; the universe can wait five minutes.",
            "Pick one tiny victory today and celebrate it quietly.",
        )

        val vibe = vibes[mix(sessionSeed, idx * 7, 13) % vibes.size]
        val headline = headlines[mix(sessionSeed, idx * 11, intensity.ordinal * 5, 19) % headlines.size]
        val opener = openers[mix(sessionSeed, idx * 13, element.ordinal * 3, 29) % openers.size]
        val middle = signLines[mix(sessionSeed, idx * 17, 37) % signLines.size]
        val closer = closers[mix(sessionSeed, idx * 23, 43) % closers.size]

        return AlmanacEntry(
            lunarVibe = vibe,
            headline = headline,
            prophecy = "$opener $middle $closer",
        )
    }
}
