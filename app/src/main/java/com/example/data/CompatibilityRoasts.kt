package com.example.data

import kotlin.math.abs

/**
 * Large, non-repetitive compatibility roast pools for EN, ES, DE, and TR.
 * Uses independent hash mixing per field so every pairing gets a distinct combination.
 */
object CompatibilityRoasts {

    private fun mix(seed: Int, salt: Int, modulus: Int): Int {
        var h = seed * 1_103_515_245 + salt * 12_345 + 0x5bd1e995
        h = h xor (h ushr 15)
        h *= 0x27d4eb2d
        h = h xor (h ushr 13)
        return abs(h) % modulus
    }

    fun build(
        signA: ZodiacSign,
        signB: ZodiacSign,
        language: AppLanguage,
        salt: Int = 0,
    ): CompatibilityResult {
        val isSame = signA == signB
        val distance = abs(signA.ordinal - signB.ordinal)
        val isClash = !isSame && distance == 6
        val isTrine = !isSame && (distance == 4 || distance == 8)

        val pairSeed = (minOf(signA.ordinal, signB.ordinal) + 3) * 197 +
            (maxOf(signA.ordinal, signB.ordinal) + 7) * 53 +
            signA.ordinal * 13 +
            signB.ordinal * 29

        val score = when {
            isSame -> 46 + mix(pairSeed, 5, 19)
            isClash -> 7 + mix(pairSeed, 11, 24)
            isTrine -> 74 + mix(pairSeed, 17, 22)
            else -> 28 + mix(pairSeed, 23, 47)
        }

        val nameA = signA.localizedName(language)
        val nameB = signB.localizedName(language)
        val pool = when (language) {
            AppLanguage.ENGLISH -> englishPool(nameA, nameB)
            AppLanguage.SPANISH -> spanishPool(nameA, nameB)
            AppLanguage.GERMAN -> germanPool(nameA, nameB)
            AppLanguage.TURKISH -> turkishPool(nameA, nameB)
        }

        val sSeed = pairSeed + salt * 97
        val summaryPool = when {
            isSame -> pool.sameSummaries
            isClash -> pool.clashSummaries
            isTrine -> pool.trineSummaries
            else -> pool.normalSummaries
        }

        val label = LocalizedRoastContent.compatibilityLabel(score, isSame, language)
            .ifEmpty { englishLabel(score, isSame) }

        return CompatibilityResult(
            signA = signA,
            signB = signB,
            score = score,
            label = label,
            summary = summaryPool[mix(sSeed, 101, summaryPool.size)],
            firstArgument = pool.firstArguments[mix(sSeed, 211, pool.firstArguments.size)],
            bestCase = pool.bestCases[mix(sSeed, 307, pool.bestCases.size)],
            worstCase = pool.worstCases[mix(sSeed, 401, pool.worstCases.size)],
            howItEnds = pool.endings[mix(sSeed, 509, pool.endings.size)],
        )
    }

    private fun englishLabel(score: Int, isSame: Boolean): String = if (isSame) {
        "Echo Chamber Deluxe"
    } else when {
        score < 20 -> "Restraining Order Pending"
        score < 35 -> "Comedy of Errors"
        score < 50 -> "Tax Benefit Only"
        score < 68 -> "Chaotically Tolerable"
        score < 84 -> "Suspiciously Functional"
        else -> "Smug Power Couple"
    }

    private data class Pool(
        val sameSummaries: List<String>,
        val clashSummaries: List<String>,
        val trineSummaries: List<String>,
        val normalSummaries: List<String>,
        val firstArguments: List<String>,
        val bestCases: List<String>,
        val worstCases: List<String>,
        val endings: List<String>,
    )

    private fun englishPool(a: String, b: String) = Pool(
        sameSummaries = listOf(
            "Two ${a}s in one apartment sounds efficient until nobody wants to do the dishes and both know every excuse.",
            "Mirror match! You both think the other one is the stubborn one, and somehow both of you are correct.",
            "Dating a fellow $a is like subscribing to the exact same podcast twice—comforting, slightly loud, zero plot twists.",
            "Double $a energy means elite inside jokes and a fridge containing three sauces and zero meals.",
            "You finish each other's sentences, then argue about whose tone sounded more passive-aggressive.",
        ),
        clashSummaries = listOf(
            "Classic zodiac nemeses! $a and $b collide like dropped cymbals inside a whisper-quiet library.",
            "If $a says left, $b demands a 14-slide presentation proving right is morally superior.",
            "Putting $a and $b on a weekend trip together qualifies as an unregulated social experiment.",
            "Mutual fascination lasts 45 minutes; after that, $a starts sighing and $b starts keeping receipts.",
            "Historically cursed pairing! Even the fortune cookie hesitated before letting $a near $b.",
        ),
        trineSummaries = listOf(
            "Rare celestial truce! $a and $b enable each other's finest delusions with zero friction.",
            "Warning: $a and $b together become dangerously smug about their restaurant picks.",
            "Actually alarming chemistry—$a launches the chaotic plan and $b brings snacks and an alibi.",
            "Two peas in a slightly unhinged pod. Everyone else quietly leaves the group chat when you agree.",
            "Effortless alliance: $a handles the audacity, $b handles the applause.",
        ),
        normalSummaries = listOf(
            "$a brings main-character energy; $b responds with raised eyebrows and a backup snack.",
            "Put $a and $b in the same car and the GPS quietly resigns after twelve miles.",
            "Half rom-com, half group project where both secretly swear they wrote 80% of the slides.",
            "$a wants the story to be iconic; $b just wants parking near the entrance.",
            "Surprisingly entertaining—mostly because neither of you can stop watching the other improvise.",
            "$a checks the vibe; $b checks the receipt. Somehow this holds together.",
            "Strong weekend-trip energy, questionable IKEA-assembly survival rate.",
            "One of you says 'we have plenty of time'; the other is already sweating by the front door.",
        ),
        firstArguments = listOf(
            "What time you 'actually' have to leave for the airport.",
            "Whether four-day-old leftovers still legally qualify as dinner.",
            "Who forgot to mute the group chat during movie night.",
            "Splitting a shared appetizer down to the final dumpling.",
            "Setting the thermostat within three degrees of mutual peace.",
            "One partner's 'five more minutes' versus literal clock physics.",
            "Who loaded the dishwasher like a confused raccoon.",
            "Reading the menu for 22 minutes only to order the usual.",
            "Whether scrolling on the phone counts as 'watching together.'",
            "How loud 'background music' is allowed to be at breakfast.",
            "Using the last ice cube and politely returning the empty tray.",
            "Whether a 12-minute walk counts as 'right around the corner.'",
        ),
        bestCases = listOf(
            "Roasting the entire dinner party together on the drive home.",
            "Pulling off an elite spontaneous trip on zero spreadsheet prep.",
            "Balancing each other's ego with top-tier snacks and sarcasm.",
            "Becoming the weirdly loyal duo everyone calls in a minor crisis.",
            "Canceling plans at the exact same minute and ordering noodles instead.",
            "Winning trivia night purely through stubborn confidence.",
            "Sharing one pair of headphones and silently judging strangers.",
            "Turning a missed train into a ridiculous side-quest story.",
            "Building a suspiciously cozy Sunday routine nobody can interrupt.",
            "Protecting each other's terrible taste in late-night reality TV.",
        ),
        worstCases = listOf(
            "Passive-aggressive dish stacking escalating into a podcast debate.",
            "Both doubling down on wrong directions out of pure pride.",
            "Ghosting the same event and accidentally meeting at the same takeout counter.",
            "Running out of patience before the appetizers hit the table.",
            "A 90-minute IKEA argument over a bookshelf named 'KLAPP.'",
            "Sending each other 4-minute voice notes instead of just calling.",
            "Over-budget brunch turning into a quiet walk home in separate lanes.",
            "Starting three home-improvement projects and finishing zero walls.",
            "Competing over who is 'actually' more tired today.",
            "Getting locked out while both insisted the other had the keys.",
        ),
        endings = listOf(
            "Mutual agreement to only communicate via pet photos.",
            "Somehow still texting at midnight five years later.",
            "A dramatic farewell speech interrupted by a delivery driver.",
            "Reconciling over noodles nobody admits craving.",
            "Splitting custody of one overpriced scented candle.",
            "Soft launch into a surprisingly long-term comedy partnership.",
            "Quietly borrowing each other's hoodies forever.",
            "Becoming best friends who claim they never even argued.",
            "Agreeing to disagree while re-ordering dessert.",
            "One sending 'u awake?' right after swearing off drama.",
        ),
    )

    private fun spanishPool(a: String, b: String) = Pool(
        sameSummaries = listOf(
            "Dos $a juntos suena eficiente hasta que nadie lava los platos y ambos se saben todas las excusas.",
            "¡Duelo espejo! Los dos creen que el terco es el otro y, tristemente, ambos tienen razón.",
            "Salir con otro $a es escuchar el mismo pódcast dos veces: cómodo, ruidoso y sin giros nuevos.",
            "Doble energía $a: chistes internos buenísimos y un refri con tres salsas y cero comida.",
            "Se terminan las frases y luego pelean por quién usó peor tono.",
        ),
        clashSummaries = listOf(
            "¡Rivales clásicos! $a y $b chocan como platillos en una biblioteca en silencio.",
            "Si $a dice izquierda, $b prepara una presentación de 14 diapositivas defendiendo la derecha.",
            "Mandar a $a y $b de viaje un fin de semana debería requerir supervisión científica.",
            "La intriga dura 45 minutos; después $a suspira y $b saca capturas de pantalla.",
            "Pareja históricamente maldita: hasta la galleta de la fortuna dudó antes de juntarlos.",
        ),
        trineSummaries = listOf(
            "¡Tregua cósmica rara! $a y $b potencian sus mejores delirios sin el mínimo esfuerzo.",
            "Aviso: $a y $b juntos se vuelven insoportablemente seguros de sus gustos gastronómicos.",
            "Química sospechosa: $a inventa la locura y $b trae botana y coartada.",
            "Dos almas un poco desquiciadas; los demás abandonan el chat grupal cuando se ponen de acuerdo.",
            "Alianza impecable: $a aporta la audacia y $b aporta el aplauso.",
        ),
        normalSummaries = listOf(
            "$a trae energía de protagonista; $b responde levantando una ceja y con un snack de respaldo.",
            "Pon a $a y $b en el mismo coche y el GPS renuncia después de 12 kilómetros.",
            "Mitad comedia romántica, mitad trabajo en equipo donde ambos juran que hicieron el 80%.",
            "$a quiere que la anécdota sea épica; $b solo quiere estacionar cerca de la entrada.",
            "Sorprendentemente entretenido, sobre todo viendo cómo ninguno admite estar perdido.",
            "$a revisa la vibra; $b revisa la cuenta. De algún modo funciona.",
            "Buena química de escapada, pero pésimo pronóstico armando muebles.",
            "Uno dice 'vamos con tiempo' y el otro ya está sudando en la puerta.",
        ),
        firstArguments = listOf(
            "A qué hora había que salir 'de verdad' al aeropuerto.",
            "Si las sobras de cuatro días todavía cuentan como comida legal.",
            "Quién olvidó silenciar el grupo durante la película.",
            "Dividir la entrada compartida hasta el último bocado.",
            "Poner el aire acondicionado sin iniciar una guerra fría.",
            "La diferencia entre 'cinco minutos más' y la física del reloj.",
            "Quién acomodó los platos como un mapache confundido.",
            "Leer el menú 22 minutos para pedir exactamente lo de siempre.",
            "Si mirar el celular cuenta como 'ver la serie juntos'.",
            "Qué tan fuerte puede sonar la música en el desayuno.",
            "Usar el último hielo y dejar el molde vacío en el congelador.",
            "Si caminar 15 minutos cuenta como 'aquí a la vuelta'.",
        ),
        bestCases = listOf(
            "Criticar juntos a toda la cena en el camino de vuelta.",
            "Improvisar un viaje increíble sin una sola hoja de cálculo.",
            "Equilibrar sus egos con humor ácido y excelente comida.",
            "Convertirse en el dúo leal al que todos llaman en emergencias.",
            "Cancelar el mismo plan al unísono y pedir fideos.",
            "Ganar la noche de trivia a base de pura confianza terca.",
            "Compartir audífonos mientras juzgan en silencio al mundo.",
            "Transformar un tren perdido en una historia legendaria.",
            "Crear una rutina de domingo sagrada que nadie se atreve a romper.",
            "Defender mutuamente su pésimo gusto en realities nocturnos.",
        ),
        worstCases = listOf(
            "Apilar platos pasivo-agresivamente hasta armar un debate.",
            "Insistir en la dirección equivocada por puro orgullo.",
            "Ignorar el mismo evento y chocar en la fila de comida para llevar.",
            "Perder la paciencia antes de que lleguen las entradas.",
            "Una pelea de 90 minutos armando un librero sueco.",
            "Mandarse notas de voz de 4 minutos en vez de llamar.",
            "Un brunch carísimo que termina caminando en aceras opuestas.",
            "Empezar tres arreglos en casa y dejar cero terminados.",
            "Competir por quién está 'realmente' más cansado hoy.",
            "Quedarse fuera porque ambos juraban que el otro traía llaves.",
        ),
        endings = listOf(
            "Acuerdo mutuo de comunicarse solo con fotos de mascotas.",
            "Seguir escribiéndose a medianoche cinco años después.",
            "Un discurso dramático interrumpido por el repartidor.",
            "Reconciliarse por unos tacos que nadie admite desear.",
            "Custodia compartida de una vela aromática carísima.",
            "Terminar como una extraña sociedad cómica de largo plazo.",
            "Prestarse sudaderas sin fecha de devolución.",
            "Ser mejores amigos jurando que nunca discutieron.",
            "Acordar estar en desacuerdo mientras piden otro postre.",
            "Uno mandando '¿sigues despierto?' tras jurar cero drama.",
        ),
    )

    private fun germanPool(a: String, b: String) = Pool(
        sameSummaries = listOf(
            "Zwei ${a}n in einer Wohnung klingt effizient, bis niemand abwäscht und beide jede Ausrede kennen.",
            "Spiegelmatch! Beide halten den anderen für stur – und beide haben irgendwie recht.",
            "Den eigenen Typ zu daten ist wie denselben Podcast zweimal hören: vertraut, laut, null Überraschungen.",
            "Doppelte $a-Energie: geniale Insider-Witze und ein Kühlschrank mit drei Saucen und null Essen.",
            "Ihr beendet gegenseitig eure Sätze und streitet dann über den Tonfall.",
        ),
        clashSummaries = listOf(
            "Klassische Erzfeinde! $a und $b prallen wie Becken in einer stillen Bibliothek aufeinander.",
            "Sagt $a links, liefert $b eine 14-Folien-Präsentation für rechts.",
            "$a und $b gemeinsam auf Wochenendtrip zählt als unreguliertes Sozialexperiment.",
            "Die Faszination hält 45 Minuten; danach seufzt $a und $b macht Screenshots.",
            "Verfluchte Paarung: Selbst der Glückskeks hat gezögert, euch zusammenzulassen.",
        ),
        trineSummaries = listOf(
            "Seltener Himmelsfrieden! $a und $b befeuern sich perfekt in ihren schönsten Illusionen.",
            "Warnung: $a und $b werden zusammen gefährlich selbstgefällig bei Restauranttipps.",
            "Fast unheimliche Chemie: $a zündet das Chaos, $b bringt Snacks und Alibi.",
            "Zwei Herzen im selben leicht verrückten Takt – der Gruppenchat flieht freiwillig.",
            "Traumteam: $a liefert die Dreistigkeit, $b den Applaus.",
        ),
        normalSummaries = listOf(
            "$a bringt Hauptrollen-Energie; $b kontert mit einer gehobenen Braue und Proviant.",
            "Setz $a und $b ins selbe Auto und das Navi kündigt nach 12 Kilometern.",
            "Halb Rom-Com, halb Gruppenprojekt, bei dem beide schwören, 80 % gemacht zu haben.",
            "$a will eine legendäre Story; $b will nur nah am Eingang parken.",
            "Überraschend unterhaltsam – vor allem, weil keiner zugibt, falsch zu liegen.",
            "$a prüft den Vibe; $b prüft den Kassenbon. Irgendwie hält es.",
            "Starkes Kurztrip-Potenzial, fragwürdige Überlebensrate beim Möbelaufbau.",
            "Einer sagt 'wir haben ewig Zeit', der andere schwitzt schon an der Haustür.",
        ),
        firstArguments = listOf(
            "Wann man 'wirklich' zum Flughafen aufbrechen muss.",
            "Ob Reste von vor vier Tagen noch legal als Essen gelten.",
            "Wer beim Filmabend den Gruppenchat nicht stummgeschaltet hat.",
            "Die letzte Teigtasche gerecht aufzuteilen.",
            "Die Heizung ohne Kalten Krieg einzustellen.",
            "'Nur noch fünf Minuten' gegen echte Physik.",
            "Wer die Spülmaschine wie ein verwirrter Waschbär eingeräumt hat.",
            "22 Minuten Karte lesen und dann doch das Übliche bestellen.",
            "Ob Scrollen am Handy als 'gemeinsam schauen' zählt.",
            "Wie laut Hintergrundmusik beim Frühstück sein darf.",
            "Den letzten Eiswürfel nehmen und die leere Form zurückstellen.",
            "Ob 15 Minuten Fußweg wirklich 'gleich um die Ecke' sind.",
        ),
        bestCases = listOf(
            "Auf der Heimfahrt gemeinsam die ganze Dinner-Party roasten.",
            "Einen genialen Spontantrip komplett ohne Excel-Plan durchziehen.",
            "Egos mit scharfem Humor und erstklassigen Snacks ausgleichen.",
            "Das loyale Duo werden, das alle in kleinen Krisen anrufen.",
            "Gleichzeitig absagen und stattdessen Nudeln bestellen.",
            "Das Kneipenquiz allein durch stures Selbstbewusstsein gewinnen.",
            "Kopfhörer teilen und schweigend Passanten bewerten.",
            "Aus einem verpassten Zug die beste Story des Jahres machen.",
            "Ein heiliges Sonntagsritual erschaffen.",
            "Den schlechten Trash-TV-Geschmack des anderen eisern verteidigen.",
        ),
        worstCases = listOf(
            "Passiv-aggressives Geschirrstapeln eskaliert zur Grundsatzdebatte.",
            "Aus reinem Stolz zweimal gemeinsam falsch abbiegen.",
            "Dieselbe Party schwänzen und sich beim Imbiss erwischen.",
            "Die Geduld verlieren, bevor die Vorspeise kommt.",
            "Ein 90-Minuten-Streit über ein Regal mit dem Namen 'KLAPP'.",
            "Vierminütige Sprachnachrichten statt eines kurzen Anrufs.",
            "Teurer Brunch endet mit schweigsamem Heimweg.",
            "Drei Wohnungsprojekte starten, null Wände fertigstellen.",
            "Wettstreit, wer heute 'wirklich' müder ist.",
            "Ausgesperrt stehen, weil jeder dachte, der andere hat den Schlüssel.",
        ),
        endings = listOf(
            "Einigung auf reine Kommunikation per Tierfoto.",
            "Fünf Jahre später immer noch um Mitternacht schreiben.",
            "Dramatischer Abschied wird vom Lieferdienst unterbrochen.",
            "Versöhnung über Nudeln, die keiner wollte.",
            "Geteiltes Sorgerecht für eine überteuerte Duftkerze.",
            "Leiser Start in eine langjährige Comedy-Partnerschaft.",
            "Unendliches Ausleihen desselben Hoodies.",
            "Beste Freunde werden und jeden Streit abstreiten.",
            "Auf Uneinigkeit einigen und noch einen Nachtisch bestellen.",
            "'Noch wach?' schreiben – zwei Stunden nach 'nie wieder Drama'.",
        ),
    )

    private fun turkishPool(a: String, b: String) = Pool(
        sameSummaries = listOf(
            "İki $a aynı evde harika fikir gibi durur; ta ki kimse bulaşıkları yıkayana kadar. İkiniz de tüm bahaneleri ezbere biliyorsunuz.",
            "Ayna maçı! İkiniz de inatçının karşı taraf olduğunu sanıyorsunuz ve maalesef ikiniz de haklısınız.",
            "Kendi burcunla çıkmak aynı podcast'i iki kere dinlemek gibi: tanıdık, biraz gürültülü, sıfır sürpriz.",
            "Çifte $a enerjisi: müthiş iç şakalar, ama dolapta üç sos ve sıfır yemek.",
            "Birbirinizin cümlesini tamamlayıp hemen ardından ses tonunu tartışıyorsunuz.",
        ),
        clashSummaries = listOf(
            "Klasik baş düşmanlar! $a ile $b sessiz bir kütüphanede zil çalar gibi çarpışır.",
            "$a sola gidelim dese $b sağın ahlaki üstünlüğünü 14 slaytla savunmaya kalkar.",
            "$a ve $b ile hafta sonu tatili planlamak izinsiz sosyal deney sayılır.",
            "Birbirinizi çekici bulma süresi 45 dakika; sonrası $a iç çeker, $b ekran görüntüsü biriktirir.",
            "Kadim lanetli ikili: fal kurabiyesi bile $a ile $b adını yan yana görünce tereddüt etti.",
        ),
        trineSummaries = listOf(
            "Nadir göksel ateşkes! $a ve $b birbirinin en uçuk hayallerini zahmetsizce körükler.",
            "Uyarı: $a ve $b yan yana gelince restoran seçimlerinde çekilmez derecede ukala oluyor.",
            "Korkutucu derecede iyi uyum: $a kaotik planı patlatır, $b atıştırmalık ve şahitlik getirir.",
            "Aynı tatlı delilikte iki ruh; ikiniz anlaşınca gruptakiler sessizce çıkış yapar.",
            "Kusursuz ittifak: cesaret $a'dan, alkış ve destek $b'den.",
        ),
        normalSummaries = listOf(
            "$a başrol enerjisiyle girer; $b tek kaşını kaldırıp yedek abur cuburla karşılık verir.",
            "$a ile $b aynı arabaya binsin, navigasyon 12 kilometre sonra sessizce istifa eder.",
            "Yarısı romantik komedi, yarısı ikinizin de '%80'ini ben yaptım' dediği grup ödevi.",
            "$a hikâyenin efsane olmasını ister; $b sadece girişe yakın park yeri arar.",
            "Şaşırtıcı derecede eğlenceli—ikiniz de kaybolduğunu kabul etmediği için.",
            "$a enerjiyi tartar, $b adisyonu kontrol eder. Bir şekilde yürür.",
            "Harika hafta sonu enerjisi ama demonte mobilya kurulumunda risk yüksek.",
            "Biri 'daha çok vaktimiz var' der, diğeri kapının önünde çoktan terlemiştir.",
        ),
        firstArguments = listOf(
            "Havalimanına 'aslında' saat kaçta çıkılması gerektiği.",
            "Dört günlük yemeğin hâlâ yenilebilir sayılıp sayılmadığı.",
            "Film gecesinde grup sohbetini kimin sessize almayı unuttuğu.",
            "Ortak söylenen mezelerin son lokmasını kimin alacağı.",
            "Klima derecesini soğuk savaş çıkarmadan ayarlamak.",
            "'Beş dakika daha' sözü ile gerçek saat fiziği arasındaki uçurum.",
            "Bulaşık makinesini şaşkın bir rakun gibi kimin doldurduğu.",
            "Menüyü 22 dakika inceleyip yine aynı şeyi söylemek.",
            "Telefona bakarken 'birlikte dizi izliyoruz' sayılır mı?",
            "Kahvaltıda arka plan müziğinin kaç desibel olabileceği.",
            "Son buz küpünü alıp boş kalıbı geri koyma cüreti.",
            "15 dakikalık yokuşun 'hemen köşede' sayılıp sayılmadığı.",
        ),
        bestCases = listOf(
            "Dönüş yolunda tüm masadakileri birlikte zekice gömmek.",
            "Hiç Excel tablosu yapmadan efsane bir hafta sonu kaçamağı çıkarmak.",
            "Birbirinizin egosunu bol kahkaha ve güzel yemekle dengelemek.",
            "Her ufak krizde herkesin ilk aradığı o sadık ikili olmak.",
            "Aynı anda planı iptal edip birlikte noodle söylemek.",
            "Sırf inatçı özgüvenle bilgi yarışmasını kazanmak.",
            "Tek kulaklığı paylaşıp dışarıdaki insanları sessizce puanlamak.",
            "Kaçan treni yılın en komik macerasına çevirmek.",
            "Kimsenin bozmaya cesaret edemediği kutsal pazar rutini kurmak.",
            "Gece yarısı saçma yarışma programlarını gururla savunmak.",
        ),
        worstCases = listOf(
            "Lavaboda pasif-agresif tabak biriktirmenin dev tartışmaya dönmesi.",
            "Sırf gururdan yanlış yolda iki kere ısrar etmek.",
            "Aynı daveti ekip aynı paket servis sırasında yakalanmak.",
            "Daha ara sıcaklar gelmeden sabrın tükenmesi.",
            "İsveç malı bir kitaplık yüzünden 90 dakikalık kriz.",
            "Kısaca aramak yerine 4 dakikalık ses kaydı göndermek.",
            "Pahalı bir kahvaltının ayrı kaldırımlarda sessiz yürüyüşle bitmesi.",
            "Evde üç tadilat başlatıp sıfır duvar bitirmek.",
            "Bugün hanginizin 'gerçekten' daha yorgun olduğu yarışı.",
            "İkiniz de anahtar diğerinde sanırken kapıda kalmak.",
        ),
        endings = listOf(
            "Sadece kedi ve köpek videosu atarak iletişim kurma anlaşması.",
            "Beş yıl sonra bile gece yarısı birbirine yazmaya devam etmek.",
            "Dramatik veda konuşmasının kurye ziliyle bölünmesi.",
            "Kimsenin istemediğini iddia ettiği tatlıyla barışmak.",
            "Pahalı bir kokulu mum üzerinde ortak velayet anlaşması.",
            "Farkında olmadan uzun ömürlü bir komedi ortaklığına dönüşmek.",
            "Birbirinin kapüşonlusunu sonsuza dek ödünç almak.",
            "Hiç kavga etmemiş gibi davranan en iyi arkadaşlar olmak.",
            "Anlaşamamakta anlaşıp bir kahve daha söylemek.",
            "'Bir daha drama yok' dedikten sonra 'uyudun mu?' mesajı atmak.",
        ),
    )
}
