package com.example.data

data class LocalizedSignProfile(
    val archetype: String,
    val oneLineRoast: String,
    val strengths: List<String>,
    val flaws: List<String>,
    val secretFear: String,
    val careerDestiny: String,
)

object LocalizedRoastContent {

    fun signProfile(sign: ZodiacSign, language: AppLanguage): LocalizedSignProfile {
        if (language == AppLanguage.ENGLISH) {
            return LocalizedSignProfile(
                archetype = sign.archetype,
                oneLineRoast = sign.oneLineRoast,
                strengths = sign.backhandedStrengths,
                flaws = sign.fatalFlaws,
                secretFear = sign.secretFear,
                careerDestiny = sign.careerDestiny,
            )
        }
        return when (language) {
            AppLanguage.SPANISH -> spanishProfile(sign)
            AppLanguage.GERMAN -> germanProfile(sign)
            AppLanguage.TURKISH -> turkishProfile(sign)
            else -> spanishProfile(sign)
        }
    }

    private fun spanishProfile(sign: ZodiacSign): LocalizedSignProfile = when (sign) {
        ZodiacSign.RAT -> LocalizedSignProfile(
            "Oportunista con agenda",
            "Trata cada chat grupal como networking con comida gratis.",
            listOf("Astuto (sabe dónde hay bocadillos)", "Buena memoria (para rencores de 2014)", "Encantador (cuando necesita favor)"),
            listOf("Acumula pestañas y cupones vencidos", "Nunca quiere dividir la cuenta igual", "Presume hacer lo mínimo rápido"),
            "Pagar precio completo por algo.",
            "Jefe medio que manda correos con 'Según mi último mensaje'.",
        )
        ZodiacSign.OX -> LocalizedSignProfile(
            "Mártir de carga pesada",
            "Carga al equipo en silencio y luego lo recuerda por siempre.",
            listOf("Confiable (demasiado terco para rendirse)", "Paciente (como un volcán sin Wi-Fi)", "Firme (inamovible desde 2009)"),
            listOf("Cree que ceder es un defecto", "Responde 'bien' con aura amenazante", "Tarda 14 días hábiles en cambiar de idea"),
            "Planes espontáneos después de las 6 PM.",
            "La única persona que entiende el Excel.",
        )
        ZodiacSign.TIGER -> LocalizedSignProfile(
            "Riesgo de protagonista",
            "Confunde hablar fuerte e improvisar con tener un plan.",
            listOf("Valiente (no leyó el contrato)", "Magnético (para el drama)", "Decidido (ofrece voluntarios a otros)"),
            listOf("Alérgico a las instrucciones", "Empieza 7 hobbies antes del martes", "Se disculpa como deporte extremo"),
            "Ser ligeramente normal un miércoles.",
            "Fundador de startup cuyo logo tomó más que el producto.",
        )
        ZodiacSign.RABBIT -> LocalizedSignProfile(
            "Ansiedad de terciopelo",
            "Se ve sereno mientras calcula la salida por el patio.",
            listOf("Diplomático (dice sí para no sudar)", "Elegante (juzga tu iluminación)", "Dulce (hasta que falta su snack)"),
            listOf("Cancela planes 20 minutos antes", "Romantiza quedarse en cama", "Convierte críticas leves en tragedia"),
            "Una llamada sin mensaje previo.",
            "Curador de excusas impecablemente redactadas.",
        )
        ZodiacSign.DRAGON -> LocalizedSignProfile(
            "Realeza delirante",
            "La única criatura mítica en la sala y no deja olvidarlo.",
            listOf("Carismático (en auditorios gigantes)", "Ambicioso (quiere aplausos antes del borrador)", "Generoso (con consejos no pedidos)"),
            listOf("Trata la crítica como traición", "Empieza historias con pausa dramática", "Olvida que otros tienen horario"),
            "Que alguien reciba más aplausos.",
            "Orador estrella que solo pidió una diapositiva y tres elogios.",
        )
        ZodiacSign.SNAKE -> LocalizedSignProfile(
            "Oráculo pasivo-agresivo",
            "Ya sabe tu secreto, juzga tu postura y calla hasta el viernes.",
            listOf("Intuitivo (desconfía de todos igual)", "Sereno (mientras planea pequeñas venganzas)", "Elocuente (termina peleas con una ceja)"),
            listOf("Lee mensajes y espera 9 horas", "No olvida y rara vez aclara", "Odia la charla trivial"),
            "Mostrar entusiasmo por algo común.",
            "Consultor que cobra doble solo para decir 'te lo dije'.",
        )
        ZodiacSign.HORSE -> LocalizedSignProfile(
            "Fugitivo del compromiso",
            "Promete el horizonte y huye de una cita con el dentista.",
            listOf("Enérgico (sobre todo de madrugada)", "Honesto (mientras sale por la puerta)", "Independiente (se pierde solo)"),
            listOf("Deja proyectos al 78% para siempre", "Odia la rutina como castigo", "Dice 'nos vemos pronto' y desaparece"),
            "Un calendario compartido todos los martes.",
            "Nómada digital buscando enchufes medio viaje.",
        )
        ZodiacSign.GOAT -> LocalizedSignProfile(
            "Calamidad artística",
            "Se conmueve con las nubes y colapsa si falta pan.",
            listOf("Creativo (vuelve cada trámite una ópera)", "Empático (adopta el caos ajeno)", "Estético (seis velas, cero pilas)"),
            listOf("Compra cosas como terapia", "Necesita ánimos para un correo", "Cambia de humor en cada brunch"),
            "Luz fluorescente y fechas límite.",
            "Director creativo de un moodboard eterno.",
        )
        ZodiacSign.MONKEY -> LocalizedSignProfile(
            "Consultor del caos",
            "Brillante para resolver problemas y aburrido para crear peores.",
            listOf("Ingenioso (evade multas hablando)", "Adaptable (vive de excusas rápidas)", "Inventivo (atajos que nadie pidió)"),
            listOf("Alérgico a la seriedad por 12 segundos", "Mete cizaña y jura odiar el drama", "Confunde astucia con sabiduría"),
            "Silencio en una sala sin Wi-Fi.",
            "Estratega de vacíos legales e instigador del grupo.",
        )
        ZodiacSign.ROOSTER -> LocalizedSignProfile(
            "Hoja de cálculo ruidosa",
            "Despierta listo para corregir tu gramática y tu vida.",
            listOf("Puntual (juzga 2 minutos de retraso)", "Observador (ve el cuadro chueco)", "Impecable (40 min para ropa 'casual')"),
            listOf("Critica como lenguaje del amor", "No deja morir un error menor", "Se sorprende si no quieren auditoría"),
            "Llegar arrugado e improvisando.",
            "Presidente de vecinos espiritual.",
        )
        ZodiacSign.DOG -> LocalizedSignProfile(
            "Santo sospechoso",
            "Leal hasta el final si pasas 17 pruebas morales secretas.",
            listOf("Leal (incluso a series malas)", "Justiciero (la cena es un juicio)", "Protector (pelea con contestadoras)"),
            listOf("Espera lo peor y celebra acertar", "Murmura ante cada injusticia", "Desconfía del optimismo gratis"),
            "Descubrir que el vecino sí es amable.",
            "Comité de ética de una sola persona.",
        )
        ZodiacSign.PIG -> LocalizedSignProfile(
            "Facilitador de lujos",
            "Convierte un mandado rápido en almuerzo caro y siesta.",
            listOf("Cálido (perdona muy rápido)", "Agradable (lleva los mejores snacks)", "Sincero (odia el pan malo)"),
            listOf("'Me lo merezco' es su constitución", "Confía en reseñas exageradas", "Confunde confort con productividad"),
            "Una mala recomendación de restaurante.",
            "Director de moral que pide entradas extra.",
        )
    }

    private fun germanProfile(sign: ZodiacSign): LocalizedSignProfile = when (sign) {
        ZodiacSign.RAT -> LocalizedSignProfile(
            "Opportunist mit Kalender",
            "Nutzt jeden Gruppenchat als Networking mit Gratis-Snacks.",
            listOf("Findig (kennt jedes Gratis-Buffet)", "Scharfes Gedächtnis (für Kränkungen von 2014)", "Charmant (wenn ein Gefallen ansteht)"),
            listOf("Hortet Tabs und abgelaufene Gutscheine", "Teilt Rechnungen nie gern gleich", "Stolz aufs schnelle Minimum"),
            "Den vollen Preis bezahlen müssen.",
            "Teamleiter, der 'Wie bereits erwähnt' schreibt.",
        )
        ZodiacSign.OX -> LocalizedSignProfile(
            "Tragender Märtyrer",
            "Schleppt das ganze Team still mit und trägt es ewig nach.",
            listOf("Zuverlässig (zu stur zum Aufgeben)", "Geduldig (wie ein Vulkan ohne WLAN)", "Bodenständig (unverrückbar seit 2009)"),
            listOf("Hält Kompromisse für Schwäche", "Schreibt 'passt' wie eine Drohung", "Braucht 14 Werktage für Meinungswechsel"),
            "Spontane Pläne nach 18 Uhr.",
            "Die einzige Person, die die Tabelle versteht.",
        )
        ZodiacSign.TIGER -> LocalizedSignProfile(
            "Hauptfigur-Risiko",
            "Verwechselt Lautstärke und Impulsivität mit einem Plan.",
            listOf("Mutig (Vertrag übersprungen)", "Magnetisch (für Drama)", "Entschlossen (meldet andere gleich mit an)"),
            listOf("Allergisch gegen Anleitungen", "Startet 7 Hobbys vor Dienstagmittag", "Entschuldigt sich als Extremsport"),
            "Mittwochs einfach mal normal sein.",
            "Startup-Gründer, dessen Logo länger dauerte als die App.",
        )
        ZodiacSign.RABBIT -> LocalizedSignProfile(
            "Samt-Panik",
            "Wirkt ruhig, während er den Fluchtweg über den Balkon prüft.",
            listOf("Diplomatisch (stimmt aus Angst zu)", "Geschmackvoll (bewertet dein Licht)", "Sanft (bis Snacks verschwinden)"),
            listOf("Sagt 20 Minuten vorher ab", "Romantisiert das Bett", "Macht aus Kritik ein Drama"),
            "Ein Anruf ohne Vorwarnungs-SMS.",
            "Kurator erstklassiger Ausreden.",
        )
        ZodiacSign.DRAGON -> LocalizedSignProfile(
            "Adeliger im Eigenfilm",
            "Das einzige Fabelwesen im Raum und erwähnt es ständig.",
            listOf("Charismatisch (in riesigen Hallen)", "Ehrgeizig (Applaus vor dem Entwurf)", "Großzügig (mit ungefragten Tipps)"),
            listOf("Nimmt Kritik als Hochverrat", "Startet Sätze mit Kunstpause", "Vergisst, dass andere auch Termine haben"),
            "Dass jemand anders mehr Lob bekommt.",
            "Keynote-Speaker mit einer Folie und drei Egos.",
        )
        ZodiacSign.SNAKE -> LocalizedSignProfile(
            "Passiv-aggressives Orakel",
            "Kennt dein Geheimnis, richtet deine Haltung und schweigt.",
            listOf("Intuitiv (misstraut allen gleich)", "Gefasst (bei kleinen Racheplänen)", "Eloquent (beendet Streit mit einer Braue)"),
            listOf("Liest Nachrichten, antwortet nach 9 Stunden", "Vergisst nie, klärt selten", "Hasst Smalltalk"),
            "Sichtbare Begeisterung für Mainstream.",
            "Berater, der doppelt für 'Ich hab's dir gesagt' kassiert.",
        )
        ZodiacSign.HORSE -> LocalizedSignProfile(
            "Bindungsflüchtling",
            "Verspricht den Horizont und flieht vor dem Zahnarzttermin.",
            listOf("Energiegeladen (nach Mitternacht)", "Ehrlich (beim Rausgehen)", "Unabhängig (verfährt sich lieber allein)"),
            listOf("Lässt Projekte bei 78% liegen", "Hält Routine für eine Strafe", "Sagt 'bis bald' und verschwindet 3 Jahre"),
            "Ein gemeinsamer Dienstagskalender.",
            "Digitaler Nomade auf ewigem Steckdosen-Jagdzug.",
        )
        ZodiacSign.GOAT -> LocalizedSignProfile(
            "Ästhetisches Chaos",
            "Gerührt von Wolken, ruiniert von fehlendem Hafermilch-Nachschub.",
            listOf("Kreativ (macht Erledigungen zur Oper)", "Empathisch (adoptiert fremde Probleme)", "Ästhetisch (6 Kerzen, 0 Batterien)"),
            listOf("Shoppen als Therapie", "Braucht Zuspruch für eine Mail", "Andere Stimmung bei jedem Brunch"),
            "Neonlicht und feste Fristen.",
            "Art Director eines ewigen Moodboards.",
        )
        ZodiacSign.MONKEY -> LocalizedSignProfile(
            "Chaos-Berater",
            "Klug genug zur Lösung, gelangweilt genug für neue Probleme.",
            listOf("Schlagfertig (redet sich aus Strafzetteln)", "Flexibel (improvisierte Ausreden)", "Einfallsreich (unnötige Abkürzungen)"),
            listOf("Allergisch gegen Ernsthaftigkeit", "Zündelt und spielt unschuldig", "Verwechselt Schlauheit mit Weisheit"),
            "Stille in einem Raum ohne WLAN.",
            "Schlupfloch-Experte und Gruppenchat-Anstifter.",
        )
        ZodiacSign.ROOSTER -> LocalizedSignProfile(
            "Laute Excel-Tabelle",
            "Wacht auf, um Grammatik, Haltung und Zeitplan zu korrigieren.",
            listOf("Pünktlich (straft 2 Min. Verspätung)", "Aufmerksam (sieht schiefe Bilder)", "Makellos (40 Min. für 'lässig')"),
            listOf("Kritik als Liebessprache", "Lässt Fehler nie ruhen", "Überrascht, wenn niemand Prüfung will"),
            "Zerknittert und unvorbereitet erscheinen.",
            "Geistiger Hausverwaltungs-Präsident.",
        )
        ZodiacSign.DOG -> LocalizedSignProfile(
            "Misstrauischer Heiliger",
            "Loyal bis zuletzt – nach 17 geheimen Moraltests.",
            listOf("Loyal (selbst zu schlechten Serien)", "Prinzipientreu (Abendessen wird Gericht)", "Beschützend (streitet mit Hotlines)"),
            listOf("Erwartet das Schlimmste und jubelt", "Murmelt über jede Ungerechtigkeit", "Misstraut Optimismus"),
            "Merken, dass der Nachbar wirklich nett ist.",
            "Ein-Personen-Ethikkommission.",
        )
        ZodiacSign.PIG -> LocalizedSignProfile(
            "Luxus-Ermöglicher",
            "Macht aus einem Kurzeinkauf ein teures Menü und Nickerchen.",
            listOf("Herzlich (verzeiht zu schnell)", "Angenehm (bringt beste Snacks)", "Ehrlich (leidet bei schlechtem Brot)"),
            listOf("'Gönn dir' ist Grundgesetz", "Glaubt zu guten Bewertungen", "Verwechselt Komfort mit Leistung"),
            "Ein enttäuschendes Restaurant.",
            "Stimmungs-Chef mit Extra-Vorspeisen.",
        )
    }

    private fun turkishProfile(sign: ZodiacSign): LocalizedSignProfile = when (sign) {
        ZodiacSign.RAT -> LocalizedSignProfile(
            "Fırsatçı Planlayıcı",
            "Her grup sohbetini ikramlı bir networking etkinliği sanır.",
            listOf("Becerikli (bedava yemeğin yerini bilir)", "Güçlü hafıza (2014'teki ayıpları unutmaz)", "Tatlı dilli (bir işi düştüğünde)"),
            listOf("Sekme ve süresi geçmiş kupon biriktirir", "Hesabı eşit bölmekten nefret eder", "En azını hızlı yapıp övünür"),
            "Bir şeye tam etiket fiyatı ödemek.",
            "Maillere 'Önceki notuma istinaden' diye başlayan orta kademe müdür.",
        )
        ZodiacSign.OX -> LocalizedSignProfile(
            "Sessiz Yük Katırı",
            "Tüm ekibi sessizce taşır, sonra ömür boyu başa kakar.",
            listOf("Güvenilir (vazgeçmeyecek kadar inatçı)", "Sabırlı (Wi-Fi bekleyen yanardağ gibi)", "Sağlam (2009'dan beri aynı fikirde)"),
            listOf("Uzlaşmayı zayıflık sanır", "'Tamam' kelimesini tehdit gibi yazar", "Fikrini değiştirmek 14 iş günü sürer"),
            "Saat 18:00'den sonra çıkan ani planlar.",
            "Tablonun gerçekten nasıl çalıştığını bilen tek kişi.",
        )
        ZodiacSign.TIGER -> LocalizedSignProfile(
            "Başrol Tehlikesi",
            "Yüksek ses ve ani kararları stratejik plan sanır.",
            listOf("Cesur (sözleşmeyi okumadan imzalar)", "Çekici (özellikle drama için)", "Atılgan (başkalarını da gönüllü yazar)"),
            listOf("Talimatlara alerjisi vardır", "Salı öğlene kadar 7 hobi başlatır", "Özür dilemeyi ekstrem spor sanır"),
            "Çarşamba günü sıradan görünmek.",
            "Üründen çok logosuyla uğraşan girişimci.",
        )
        ZodiacSign.RABBIT -> LocalizedSignProfile(
            "Kadife Kaygı",
            "Sakin görünürken arka kapıdan kaçış rotasını hesaplar.",
            listOf("Diplomatik (terlememek için herkese hak verir)", "Zevkli (ev ışığını sessizce yargılar)", "Nazik (atıştırmalığı kaybolana kadar)"),
            listOf("Buluşmayı 20 dakika kala iptal eder", "Yatakta kalmayı romantikleştirir", "Ufak eleştiriyi faciaya çevirir"),
            "Önceden mesaj atılmadan çalan telefon.",
            "Kusursuz mazeret metinleri küratörü.",
        )
        ZodiacSign.DRAGON -> LocalizedSignProfile(
            "Kendini Efsane Sanan",
            "Odadaki tek mitolojik varlık ve kimsenin unutmasına izin vermez.",
            listOf("Karizmatik (büyük salonlarda)", "Hırslı (taslak bitmeden alkış ister)", "Cömert (istenmeyen tavsiyelerde)"),
            listOf("Hafif eleştiriyi ihanet sayar", "Her hikâyeye dramatik esle başlar", "Diğerlerinin de işi olduğunu unutur"),
            "Alkışın başkasında daha yüksek çıkması.",
            "Tek slayt ve üç övgüyle çıkan konuşmacı.",
        )
        ZodiacSign.SNAKE -> LocalizedSignProfile(
            "Pasif-Agresif Kâhin",
            "Sırrını zaten bilir, duruşunu yargılar ve cumaya kadar susar.",
            listOf("Sezgisel (herkesten eşit şüphelenir)", "Soğukkanlı (küçük intikamlar planlarken)", "Keskin dilli (tek kaşla tartışma bitirir)"),
            listOf("Mesajı okur, gizem için 9 saat bekler", "Unutmaz, nadiren açıklama yapar", "Boş sohbetten nefret eder"),
            "Popüler bir şeye heyecanlanmış görünmek.",
            "Sırf 'ben demiştim' demek için iki kat ücret alan danışman.",
        )
        ZodiacSign.HORSE -> LocalizedSignProfile(
            "Bağlılık Kaçağı",
            "Ufukları vaat eder, 15 dakikalık dişçi randevusundan kaçar.",
            listOf("Enerjik (özellikle gece yarısı)", "Dürüst (kapıdan çıkıp giderken)", "Bağımsız (kaybolsa da sormaz)"),
            listOf("Projeleri %78'de bırakır", "Rutini hak ihlali sanır", "'Yakında görüşelim' deyip 3 yıl kaybolur"),
            "Salı akşamlarına sabitlenen ortak takvim.",
            "Yolun yarısında priz arayan dijital göçebe.",
        )
        ZodiacSign.GOAT -> LocalizedSignProfile(
            "Estetik Felaket",
            "Bulutlara duygulanır, markette süt bitince dağılır.",
            listOf("Yaratıcı (küçük işleri operaya çevirir)", "Empatik (başkasının kaosunu da alır)", "Estetik (6 mum, 0 pil)"),
            listOf("Harcamayı terapi sanır", "Tek maile cevap için 3 motivasyon ister", "Her kahvaltıda kişilik değiştirir"),
            "Sert floresan ışık ve kesin teslim tarihi.",
            "Asla bitmeyen bir moodboard direktörü.",
        )
        ZodiacSign.MONKEY -> LocalizedSignProfile(
            "Kaos Danışmanı",
            "Sorunu çözecek kadar zeki, daha komiğini çıkaracak kadar sıkılgan.",
            listOf("Hazırcevap (cezalardan konuşarak kurtulur)", "Esnek (anlık bahanelerle yaşar)", "Yaratıcı (istenmeyen kestirmeler bulur)"),
            listOf("12 saniyeden uzun ciddiyete alerjik", "Ortamı karıştırıp masum oynar", "Kurnazlığı bilgelik sanır"),
            "Wi-Fi'sız bir odada sessizlik.",
            "Sistem açığı avcısı ve grup sohbeti kundakçısı.",
        )
        ZodiacSign.ROOSTER -> LocalizedSignProfile(
            "Gürültülü Excel",
            "Dil bilgini, duruşunu ve zamanlamanı düzeltmek için uyanır.",
            listOf("Dakik (2 dakikalık gecikmeyi yargılar)", "Dikkatli (eğri tabloyu anında görür)", "Özenli ('rahat' kombin için 40 dakika)"),
            listOf("Eleştiriyi sevgi dili sanır", "Küçük hatayı asla gömmez", "Denetim istenmeyince şaşırır"),
            "Kırışık ve hazırlıksız yakalanmak.",
            "Ruhsal olarak apartman yöneticisi.",
        )
        ZodiacSign.DOG -> LocalizedSignProfile(
            "Şüpheci Aziz",
            "17 gizli ahlak sınavını geçersen sonuna kadar sadık.",
            listOf("Sadık (kötü dizilere bile)", "İlkeli (akşam yemeği mahkeme olur)", "Korumacı (sesli yanıtla kavga eder)"),
            listOf("En kötüsünü bekleyip haklı çıkınca sevinir", "Her haksızlığa mırıldanır", "İyimserlikten şüphe duyar"),
            "Komşunun gerçekten iyi biri çıkması.",
            "Tek kişilik etik kurulu.",
        )
        ZodiacSign.PIG -> LocalizedSignProfile(
            "Lüks Destekçisi",
            "Kısa bir market işini pahalı öğle yemeği ve 3 saatlik şekerlemeye çevirir.",
            listOf("Sıcakkanlı (fazla çabuk affeder)", "Keyifli (en iyi atıştırmalığı getirir)", "Dürüst (kötü ekmeği gizleyemez)"),
            listOf("'Kendimi şımartayım' anayasa maddesi", "Abartılı yorumlara güvenir", "Rahatlığı üretkenlik sanır"),
            "Hayal kırıklığı yaratan bir restoran önerisi.",
            "Yanlışlıkla ekstra ara sıcak söyleyen moral şefi.",
        )
    }

    fun lunarVibes(language: AppLanguage): List<String> = when (language) {
        AppLanguage.ENGLISH -> emptyList()
        AppLanguage.SPANISH -> listOf("Día de Opiniones No Pedidas", "Víspera de Arrepentimiento Leve", "Hora de Cargadores Rotos", "Ciclo de Borradores Sin Enviar", "Noche de Compras Impulsivas", "Era de Fingir Atención")
        AppLanguage.GERMAN -> listOf("Tag der ungebetenen Meinungen", "Abend der leisen Reue", "Stunde defekter Ladekabel", "Zyklus ungesendeter Entwürfe", "Nacht der Impulskäufe", "Ära des höflichen Nickens")
        AppLanguage.TURKISH -> listOf("İstenmeyen Fikirler Günü", "Hafif Pişmanlık Arifesi", "Bozuk Şarj Kablosu Saati", "Gönderilmeyen Taslaklar Döngüsü", "Anlık Sepet Gecesi", "Dinliyormuş Gibi Yapma Çağı")
    }

    fun headlines(intensity: RoastIntensity, language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> when (intensity) {
            RoastIntensity.MILD -> listOf("Hoy conviene usar tus ambiciones en volumen bajo.", "El universo sugiere releer ese correo.", "Pequeñas victorias: sobre todo evitar gente.")
            RoastIntensity.BRUTAL -> listOf("Las estrellas no conspiran, se ríen.", "Energía de protagonista, ejecución de extra.", "Deja de llamarlo intuición: adivinaste dos veces.")
            RoastIntensity.EXISTENTIAL -> listOf("Milenios de astronomía para que ignores tres alarmas.", "Hasta el dragón celestial está cansado de tus borradores.", "Eres polvo de estrellas, mayormente polvo de silla.")
        }
        AppLanguage.GERMAN -> when (intensity) {
            RoastIntensity.MILD -> listOf("Heute besser mit Zimmerlautstärke ehrgeizig sein.", "Das Universum empfiehlt, diese Mail noch mal zu lesen.", "Kleine Siege liegen heute im Ausweichen.")
            RoastIntensity.BRUTAL -> listOf("Die Sterne planen nichts, sie kichern nur.", "Hauptrollen-Ego, Statisten-Umsetzung.", "Nenn es nicht Intuition. Du hast zweimal geraten.")
            RoastIntensity.EXISTENTIAL -> listOf("Jahrtausende Astronomie für drei ignorierte Wecker.", "Selbst der Himmelsdrache seufzt bei deinen Entwürfen.", "Du bist Sternenstaub – leider vom Wäschestuhl.")
        }
        AppLanguage.TURKISH -> when (intensity) {
            RoastIntensity.MILD -> listOf("Bugün hırslarını kısık seste kullan.", "Evren o maili tekrar okumanı nazikçe öneriyor.", "Küçük zaferler genelde insanlardan kaçmakta gizli.")
            RoastIntensity.BRUTAL -> listOf("Yıldızlar plan yapmıyor, kıs kıs gülüyor.", "Başrol havası, figüran icraatı.", "Buna sezgi deme. İki kere salladın, tutmadı.")
            RoastIntensity.EXISTENTIAL -> listOf("Binlerce yıllık astronomi, üç alarmı ertelemen içinmiş.", "Göksel ejderha bile taslaklarından yoruldu.", "Yıldız tozusun ama genelde sandalye üstü çamaşır tozusun.")
        }
        AppLanguage.ENGLISH -> emptyList()
    }

    fun luckyObjects(language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> listOf(
            "Un micrófono sin silenciar", "Una silla floja", "Un recibo del martes",
            "Auriculares con cancelación", "Un calcetín huérfano", "Una taza sospechosamente pesada",
            "Un cargador al 3%", "Una cuchara de postre perdida", "Un bolígrafo sin tinta",
            "Una nota de post-it sin contexto", "Un paraguas al revés", "El control remoto sin pilas",
        )
        AppLanguage.GERMAN -> listOf(
            "Ein nicht stummes Mikro", "Ein wackeliger Stuhl", "Ein Kassenbon von Dienstag",
            "Noise-Cancelling-Kopfhörer", "Eine einzelne Wollsocke", "Eine verdächtig schwere Tasse",
            "Ein Ladekabel mit Wackelkontakt", "Ein leerer Kugelschreiber", "Ein Zettel ohne Erklärung",
            "Ein verbogener Regenschirm", "Die Fernbedienung ohne Batterien", "Eine halbvolle Wasserflasche",
        )
        AppLanguage.TURKISH -> listOf(
            "Sessize alınmamış mikrofon", "Sallanan bir sandalye", "Salı gününden kalan fiş",
            "Gürültü engelleyen kulaklık", "Tek kalmış bir çorap", "Aşırı ağır bir kupa",
            "Temassızlık yapan şarj kablosu", "Mürekkebi bitmiş tükenmez kalem", "Anlamsız bir post-it notu",
            "Ters dönmüş şemsiye", "Pilsiz kumanda", "Kapağı kaybolmuş saklama kabı",
        )
        AppLanguage.ENGLISH -> emptyList()
    }

    fun luckyColors(language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> listOf(
            "Morado Moretón", "Beige Pasivo-Agresivo", "Rojo Sobregiro", "Gris Auditoría",
            "Matcha Tibio", "Azul Arrepentimiento", "Amarillo Bostezo", "Verde Notificación",
            "Marrón Café Frío", "Naranja Alerta", "Blanco Leche Dudosa", "Negro Sin Wi-Fi",
        )
        AppLanguage.GERMAN -> listOf(
            "Blauer-Fleck-Violett", "Passiv-Aggressiv-Beige", "Konto-Minus-Rot", "Steuerprüf-Grau",
            "Lauwarmes Matcha", "3-Uhr-Reue-Blau", "Gähn-Gelb", "Montagmorgen-Grau",
            "Kalter-Kaffee-Braun", "Akku-Rot", "Unschuldiges Weiß", "Kein-WLAN-Schwarz",
        )
        AppLanguage.TURKISH -> listOf(
            "Morluk Moru", "Pasif-Agresif Bej", "Kredi Borcu Kırmızısı", "Vergi İncelemesi Grisi",
            "Ilık Matcha", "Gece 3 Pişmanlık Laciverti", "Pazartesi Grisi", "Soğumuş Çay Kahvesi",
            "Şarj %2 Kırmızısı", "Şüpheli Hardal", "Yanlış Anlaşılmış Lila", "Wi-Fi Kesik Siyahı",
        )
        AppLanguage.ENGLISH -> emptyList()
    }

    fun avoidList(language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> listOf(
            "Audios de más de 40 segundos", "Decir 'pregunta rápida'", "Mirar tu tiempo en pantalla",
            "Abrir el banco antes de comer", "Leer comentarios por moral", "Cortarte el flequillo solo",
            "Responder 'ok.' con punto", "Hacer compras a las 2 AM", "Entrar a un grupo familiar silenciado",
            "Prometer 'llego en 5 minutos'", "Discutir con el GPS", "Empezar dieta el domingo",
        )
        AppLanguage.GERMAN -> listOf(
            "Sprachnachrichten über 40 Sekunden", "'Kurze Frage' im Büro schreiben", "Bildschirmzeit prüfen",
            "Banking-App vor dem Mittag", "Kommentarspalten lesen", "Selbst Pony schneiden",
            "Ein 'Ok.' mit Punkt senden", "Online-Shopping nach 2 Uhr", "Mit dem Navi diskutieren",
            "'Bin in 5 Minuten da' schreiben", "Ungelesene Mails zählen", "Spontane Ikea-Ausflüge",
        )
        AppLanguage.TURKISH -> listOf(
            "40 saniyeden uzun ses kaydı", "'Kısa bir soru' yazmak", "Ekran süresi raporuna bakmak",
            "Öğleden önce banka uygulaması", "Yorum bölümlerinde gezinmek", "Kendi kâkülünü kesmek",
            "Noktalı 'Tamam.' mesajı atmak", "Gece 2'de sepete bir şey eklemek", "Navigasyonla tartışmak",
            "'5 dakikaya oradayım' demek", "Okunmamış mailleri saymak", "Aç karnına markete girmek",
        )
        AppLanguage.ENGLISH -> emptyList()
    }

    fun meterVerdicts(categoryIndex: Int, language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> when (categoryIndex) {
            0 -> listOf("A alguien le gusta tu vibra; aún no oye tus hábitos de snack.", "Coquetear con memes sigue siendo evitar vulnerabilidad.", "Banderas verdes cerca: las mirarás hasta verlas beige.")
            1 -> listOf("Pareces ocupado. Eso ya es el 68% del éxito moderno.", "Una junta que pudo ser correo: tendrás tres.", "El silencio del micrófono salva tu cordura.")
            2 -> listOf("El envío gratis no es gratis. Las estrellas ruegan.", "Tu cartera suspira cada vez que abres la app de café.", "El presupuesto muere a las 9 PM con comida a domicilio.")
            else -> listOf("Sostenida por un hilo de seda muy elegante.", "A dos molestias menores de irte a un faro.", "Calma por fuera, mapache salvaje por dentro.")
        }
        AppLanguage.GERMAN -> when (categoryIndex) {
            0 -> listOf("Jemand mag deinen Vibe – kennt aber deine Snack-Geräusche noch nicht.", "Flirten per Meme gilt weiterhin als Ausweichen.", "Grüne Flaggen sind da, du hältst sie für beige.")
            1 -> listOf("Beschäftigt aussehen ist 68 % modernen Erfolgs.", "Ein Meeting, das eine Mail wäre: du hast drei.", "Stumm geschaltet bleibt der Verstand halbwegs ganz.")
            2 -> listOf("Gratisversand ist nicht gratis. Die Sterne flehen.", "Dein Geldbeutel seufzt bei jeder Kaffee-App.", "Das Budget hält bis zur Lieferdienst-Diplomatie um 21 Uhr.")
            else -> listOf("Hängt an einem stilvollen Seidenfaden.", "Zwei Kleinigkeiten vom Umzug in einen Leuchtturm entfernt.", "Außen ruhig, innen wilder Waschbär.")
        }
        AppLanguage.TURKISH -> when (categoryIndex) {
            0 -> listOf("Biri enerjini seviyor; henüz abur cubur alışkanlıklarını duymadı.", "Meme atarak flört etmek hâlâ kaçış sayılır.", "Yeşil bayraklar var ama sen şüpheyle kısık gözle bakıyorsun.")
            1 -> listOf("Meşgul görünmek modern başarının %68'idir.", "Mail olabilecek bir toplantı: bugün üç tane var.", "Mikrofon kapalı kaldıkça akıl sağlığı idare ediyor.")
            2 -> listOf("Ücretsiz kargo hâlâ ücretsiz değil. Yıldızlar yalvarıyor.", "Kahve uygulaması bildirim attıkça cüzdanın iç çekiyor.", "Bütçe gece 9'da yemek siparişine yeniliyor.")
            else -> listOf("Zarif bir ipek ipliğe tutunuyor.", "İki küçük aksiliğe bakar, deniz fenerine taşınırsın.", "Dışarıda sakin, içeride vahşi rakun.")
        }
        AppLanguage.ENGLISH -> emptyList()
    }

    fun prophecy(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        language: AppLanguage,
        base: Int,
    ): String {
        val localizedSign = sign.localizedName(language)
        val localizedElem = element.localizedName(language)
        val profile = signProfile(sign, language)
        return when (language) {
            AppLanguage.SPANISH -> {
                val open = when (intensity) {
                    RoastIntensity.MILD -> "Hoy predomina energía clásica de $localizedSign de $localizedElem."
                    RoastIntensity.BRUTAL -> "Nivel máximo de locura de $localizedSign de $localizedElem hasta medianoche."
                    RoastIntensity.EXISTENTIAL -> "Bajo la indiferencia cósmica, un $localizedSign de $localizedElem sigue improvisando."
                }
                val close = if (base % 2 == 0) "Toma agua por despecho y no discutas con robots telefónicos." else "Apunta a 'sospechosamente funcional' y llámalo triunfo."
                "$open ${profile.oneLineRoast} Vigila tu defecto favorito (${profile.flaws.first().lowercase()}). $close"
            }
            AppLanguage.GERMAN -> {
                val open = when (intensity) {
                    RoastIntensity.MILD -> "Heute zeigt sich klassische $localizedElem-$localizedSign-Energie."
                    RoastIntensity.BRUTAL -> "Maximales $localizedElem-$localizedSign-Chaos bis Mitternacht vorhergesagt."
                    RoastIntensity.EXISTENTIAL -> "Im endlosen Kosmos improvisiert ein $localizedElem-$localizedSign tapfer weiter."
                }
                val close = if (base % 2 == 0) "Trink Wasser aus Trotz und streite nicht mit Sprachcomputern." else "Ziel für heute: verdächtig funktionsfähig."
                "$open ${profile.oneLineRoast} Achte auf deine Paradeschwäche (${profile.flaws.first().lowercase()}). $close"
            }
            AppLanguage.TURKISH -> {
                val open = when (intensity) {
                    RoastIntensity.MILD -> "Bugün klasik $localizedElem $localizedSign enerjisi hâkim."
                    RoastIntensity.BRUTAL -> "Gece yarısına kadar zirve $localizedElem $localizedSign saçmalığı bekleniyor."
                    RoastIntensity.EXISTENTIAL -> "Koca evrenin umursamazlığında bir $localizedElem $localizedSign hâlâ doğaçlama gidiyor."
                }
                val close = if (base % 2 == 0) "İnadına su iç ve telesekreterle tartışmaya girme." else "Bugünkü hedef: 'şüpheli derecede işlevsel' görünmek."
                "$open ${profile.oneLineRoast} En meşhur kusuruna dikkat (${profile.flaws.first().lowercase()}). $close"
            }
            AppLanguage.ENGLISH -> ""
        }
    }

    fun roastTitle(sign: ZodiacSign, intensity: RoastIntensity, language: AppLanguage, salt: Int): String {
        val name = sign.localizedName(language)
        return when (language) {
            AppLanguage.SPANISH -> when (intensity) {
                RoastIntensity.MILD -> "Aviso amable para $name"
                RoastIntensity.BRUTAL -> "Golpe de realidad, $name"
                RoastIntensity.EXISTENTIAL -> "Decepción cósmica #${100 + (salt % 880)}"
            }
            AppLanguage.GERMAN -> when (intensity) {
                RoastIntensity.MILD -> "Sanfte Erinnerung für $name"
                RoastIntensity.BRUTAL -> "Realitätscheck, $name"
                RoastIntensity.EXISTENTIAL -> "Kosmischer Seufzer #${100 + (salt % 880)}"
            }
            AppLanguage.TURKISH -> when (intensity) {
                RoastIntensity.MILD -> "$name için kibar uyarı"
                RoastIntensity.BRUTAL -> "$name gerçeklik kontrolü"
                RoastIntensity.EXISTENTIAL -> "Kozmik iç çekiş #${100 + (salt % 880)}"
            }
            AppLanguage.ENGLISH -> ""
        }
    }

    fun roastBody(sign: ZodiacSign, intensity: RoastIntensity, language: AppLanguage, salt: Int): String {
        val name = sign.localizedName(language)
        val profile = signProfile(sign, language)
        val list = when (language) {
            AppLanguage.SPANISH -> when (intensity) {
                RoastIntensity.MILD -> listOf(
                    "Consejo amistoso: '${profile.oneLineRoast}' no sirve para el currículum.",
                    "Respira antes de darle responder a todos. Tu paz lo agradece.",
                )
                RoastIntensity.BRUTAL -> listOf(
                    "${profile.oneLineRoast} De verdad, respira hondo.",
                    "Tu defecto (${profile.flaws.first().lowercase()}) es tendencia local hoy.",
                    "Comprar otro cuaderno no arregla los tres sin terminar de marzo.",
                )
                RoastIntensity.EXISTENTIAL -> listOf(
                    "Cuatro mil años de ciclos lunares y aún negocias con la alarma como todo $name.",
                    "Tu miedo secreto (${profile.secretFear.lowercase().removeSuffix(".")}) espera en tu correo.",
                )
            }
            AppLanguage.GERMAN -> when (intensity) {
                RoastIntensity.MILD -> listOf(
                    "Freundlicher Tipp: '${profile.oneLineRoast}' gehört nicht in den Lebenslauf.",
                    "Erst atmen, dann 'Allen antworten' drücken – oder lieber gar nicht.",
                )
                RoastIntensity.BRUTAL -> listOf(
                    "${profile.oneLineRoast} Ehrlich, atme kurz durch.",
                    "Dein Makel (${profile.flaws.first().lowercase()}) trendet heute lokal.",
                    "Ein neues Notizbuch rettet nicht die drei halbvollen aus dem März.",
                )
                RoastIntensity.EXISTENTIAL -> listOf(
                    "Viertausend Jahre Mondzyklen – und du feilschst weiter mit dem Wecker wie ein $name.",
                    "Deine geheime Angst (${profile.secretFear.lowercase().removeSuffix(".")}) wartet im Postfach.",
                )
            }
            AppLanguage.TURKISH -> when (intensity) {
                RoastIntensity.MILD -> listOf(
                    "Dostane not: '${profile.oneLineRoast}' özgeçmişte pek şık durmuyor.",
                    "'Tümünü yanıtla' tuşuna basmadan önce derin nefes al.",
                )
                RoastIntensity.BRUTAL -> listOf(
                    "${profile.oneLineRoast} Cidden bir soluklan.",
                    "Klasik kusurun (${profile.flaws.first().lowercase()}) bugün yine gündemde.",
                    "Yeni defter almak marttan kalan yarım defterleri kurtarmıyor.",
                )
                RoastIntensity.EXISTENTIAL -> listOf(
                    "Dört bin yıllık ay döngüsü ve sen hâlâ alarmla pazarlık ediyorsun $name.",
                    "Gizli korkun (${profile.secretFear.lowercase().removeSuffix(".")}) gelen kutusunda bekliyor.",
                )
            }
            AppLanguage.ENGLISH -> emptyList()
        }
        return list[kotlin.math.abs(salt) % list.size]
    }

    fun compatibilityLabel(score: Int, isSame: Boolean, language: AppLanguage): String = when (language) {
        AppLanguage.SPANISH -> if (isSame) "Cámara de eco VIP" else when {
            score < 20 -> "Orden de alejamiento"
            score < 35 -> "Comedia de errores"
            score < 50 -> "Solo beneficio fiscal"
            score < 68 -> "Caóticamente tolerables"
            score < 84 -> "Sospechosamente funcionales"
            else -> "Pareja insoportable"
        }
        AppLanguage.GERMAN -> if (isSame) "Echokammer Deluxe" else when {
            score < 20 -> "Abstandsgebot läuft"
            score < 35 -> "Komödie der Fehler"
            score < 50 -> "Nur aus Steuergründen"
            score < 68 -> "Chaotisch erträglich"
            score < 84 -> "Verdächtig funktional"
            else -> "Selbstgefälliges Traumpaar"
        }
        AppLanguage.TURKISH -> if (isSame) "Yankı Odası Deluxe" else when {
            score < 20 -> "Uzaklaştırma Kararı Yolda"
            score < 35 -> "Hatalar Komedisi"
            score < 50 -> "Sadece Vergi Avantajı"
            score < 68 -> "Kaos İçinde İdare Eder"
            score < 84 -> "Şüpheli Derecede İyi"
            else -> "Çekilmez Güçlü Çift"
        }
        AppLanguage.ENGLISH -> ""
    }

    fun compatibilitySummary(
        signA: ZodiacSign,
        signB: ZodiacSign,
        isSame: Boolean,
        isClash: Boolean,
        isTrine: Boolean,
        language: AppLanguage,
    ): String {
        val a = signA.localizedName(language)
        val b = signB.localizedName(language)
        return when (language) {
            AppLanguage.SPANISH -> when {
                isSame -> "Salir contigo mismo suena eficiente hasta que nadie lava los platos."
                isClash -> "¡Rivales clásicos! $a y $b chocan como platillos en una biblioteca."
                isTrine -> "¡Tregua cósmica rara! $a y $b potencian sus mejores delirios sin esfuerzo."
                else -> "Pon a $a y $b en un coche y el GPS renuncia en 12 kilómetros."
            }
            AppLanguage.GERMAN -> when {
                isSame -> "Sich selbst zu daten klingt effizient, bis niemand abwäscht."
                isClash -> "Klassische Erzfeinde! $a und $b prallen wie Becken in der Bibliothek zusammen."
                isTrine -> "Seltener Himmelsfrieden! $a und $b befeuern sich perfekt in ihren Illusionen."
                else -> "Setz $a und $b ins selbe Auto und das Navi kündigt nach 12 km."
            }
            AppLanguage.TURKISH -> when {
                isSame -> "Kendinle çıkmak verimli görünür ta ki kimse bulaşıkları yıkayana kadar."
                isClash -> "Klasik baş düşmanlar! $a ile $b kütüphanede zil çalar gibi çarpışır."
                isTrine -> "Nadir göksel ateşkes! $a ve $b birbirinin hayallerini zahmetsizce büyütür."
                else -> "$a ile $b aynı arabaya binsin, navigasyon 12 km sonra pes eder."
            }
            AppLanguage.ENGLISH -> ""
        }
    }

    fun compatibilityDetails(hash: Int, language: AppLanguage): List<String> = when (language) {
        AppLanguage.SPANISH -> listOf(
            listOf("A qué hora había que salir al aeropuerto.", "Si las sobras de cuatro días siguen siendo comida.")[hash % 2],
            "Criticar juntos a toda la cena en el camino a casa.",
            "Doblar la apuesta en una mala dirección por puro orgullo.",
            "Volver a hablar solo para enviarse un meme de gatos.",
        )
        AppLanguage.GERMAN -> listOf(
            listOf("Wann man 'wirklich' zum Flughafen losmuss.", "Ob Reste von vor vier Tagen noch essbar sind.")[hash % 2],
            "Auf der Heimfahrt gemeinsam die ganze Party roasten.",
            "Aus reinem Stolz zweimal falsch abbiegen.",
            "Sich am Ende nur noch Katzen-Memes schicken.",
        )
        AppLanguage.TURKISH -> listOf(
            listOf("Havalimanına 'aslında' saat kaçta çıkılması gerektiği.", "Dört günlük yemeğin hâlâ yenip yenmeyeceği.")[hash % 2],
            "Dönüş yolunda tüm masadakileri birlikte gömmek.",
            "Sırf gururdan yanlış yolda ısrar etmek.",
            "Sonunda sadece kedi videosu atarak iletişim kurmak.",
        )
        AppLanguage.ENGLISH -> emptyList()
    }
}
