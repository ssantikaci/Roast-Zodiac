package com.example.data

import kotlin.math.abs

internal object DailyAlmanacLocalized {

    private fun mix(vararg parts: Int): Int {
        var h = 23
        for (p in parts) {
            h = h * 37 + p
        }
        return abs(h)
    }

    fun buildSpanish(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        sessionSeed: Int,
    ): AlmanacEntry {
        val sName = sign.localizedName(AppLanguage.SPANISH)
        val eName = element.localizedName(AppLanguage.SPANISH)
        val idx = sign.ordinal

        val vibes = listOf(
            "Día de Opiniones No Pedidas",
            "Víspera de Arrepentimiento Leve",
            "Hora de Cargadores Rotos",
            "Ciclo de Borradores Sin Enviar",
            "Noche de Compras Impulsivas",
            "Era de Fingir Atención",
            "Mañana de Café Frío",
            "Día de Huir de Audios Largos",
            "Omen de Responder a Todos",
            "Alba de Tres Alarmas Ignoradas",
        )

        val headlines = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Hoy conviene usar tus ambiciones en volumen bajo.",
                "El universo sugiere releer ese correo.",
                "Pequeñas victorias: sobre todo evitar gente.",
                "Tu aura huele a cita dental pospuesta.",
                "Una pausa breve hoy salva al $sName.",
                "La confianza te queda bien; un plan B, mejor.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Las estrellas no conspiran, se ríen.",
                "Energía de protagonista, ejecución de extra.",
                "Deja de llamarlo intuición: adivinaste dos veces.",
                "Tu zona de confort pidió el divorcio.",
                "Grandes planes, cero espacio en la agenda.",
                "El orgullo de $sName madrugó demasiado hoy.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Milenios de astronomía para que ignores tres alarmas.",
                "Hasta el dragón celestial está cansado de tus borradores.",
                "Eres polvo de estrellas, mayormente polvo de silla.",
                "El cosmos se expande; tu paciencia no.",
                "La historia se repite en tu carrito online.",
                "Una galaxia entera observa improvisar a un $sName.",
            )
        }

        val openers = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Hoy predomina energía clásica de $sName de $eName.",
                "Un día tranquilo pero irónico para $sName de $eName.",
                "Las estrellas sugieren bajar un poco el ritmo, $sName.",
                "Tu clima astral huele a clásico $sName de $eName.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Nivel máximo de locura de $sName de $eName hasta medianoche.",
                "Tus reflejos de $sName de $eName hoy están al descubierto.",
                "El universo puso tus manías de $sName bajo reflector.",
                "Pronóstico breve: exceso de energía $sName de $eName.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Bajo la indiferencia cósmica, un $sName de $eName sigue improvisando.",
                "Cuatro mil años de ciclos lunares llevaron a tu decisión de hoy, $sName.",
                "El archivo celeste reabrió hoy tu expediente de $sName de $eName.",
                "Billones de estrellas brillaron para presenciar este plan de $sName.",
            )
        }

        val signLines = when (sign) {
            ZodiacSign.RAT -> listOf(
                "Deja de acumular pestañas y llamarlo investigación.",
                "Se nota tu simpatía estratégica cerca de la mesa de snacks.",
                "Guardar cupones vencidos aún no cuenta como inversión.",
                "Tu matemática para no dividir la cuenta igual sorprende.",
                "Deja descansar por hoy aquel rencor de 2014.",
            )
            ZodiacSign.OX -> listOf(
                "Nadie lo pidió, pero cargaste todo en silencio otra vez.",
                "Deja que otro elija el restaurante antes del hambre general.",
                "Tu mensaje 'bien.' provoca pequeños sismos cerca.",
                "Intenta tardar menos de 14 días hábiles en cambiar de idea.",
                "Tu terquedad admira al cemento, pero abrir la puerta ayuda.",
            )
            ZodiacSign.TIGER -> listOf(
                "Un discurso más y terminas organizando todo el evento.",
                "Lee la letra pequeña al menos una vez antes de saltar.",
                "No hace falta iniciar siete hobbies antes del martes.",
                "Cuenta seis segundos antes de decir 'eso es fácil'.",
                "Tu entrada triunfal impresiona aunque nadie pidió discurso.",
            )
            ZodiacSign.RABBIT -> listOf(
                "Cancela solo un plan hoy, no tres.",
                "Prepárate para el terror de una llamada sin aviso previo.",
                "Deja de sonreír mientras calculas la salida por el patio.",
                "Romantizar la cama es lindo, pero la luz del sol es gratis.",
                "No conviertas una crítica leve en ópera dramática.",
            )
            ZodiacSign.DRAGON -> listOf(
                "No esperes fanfarria solo por responder un mensaje difícil.",
                "Comparte el foco diez minutos; no se oxida.",
                "Toma agua antes de tratar una crítica como traición.",
                "Tus pausas dramáticas ponen nerviosa a la sala.",
                "Recuerda que otros también tienen calendario propio.",
            )
            ZodiacSign.SNAKE -> listOf(
                "Tu silencio misterioso parece más 'olvidé enviar' que sabiduría.",
                "En vez de esperar nueve horas, manda una frase clara.",
                "Cambia los planes sutiles por una caminata tranquila.",
                "Se nota cuando juzgas la postura de la gente.",
                "Sobrevivirás dos minutos de charla trivial hoy.",
            )
            ZodiacSign.HORSE -> listOf(
                "Ese nuevo plan de fuga suena genial hasta ver el recargo.",
                "Termina un proyecto a medias antes de galopar al siguiente.",
                "Una cita el martes no es cadena perpetua.",
                "Intenta no desaparecer tres años tras decir 'nos vemos pronto'.",
                "No gastes tu energía nocturna ordenando el refri.",
            )
            ZodiacSign.GOAT -> listOf(
                "La luz estética no paga la renta, aunque lo intentes.",
                "Cierra la tienda online antes de pulsar pagar.",
                "No necesitas cinco discursos de ánimo para un correo.",
                "Conmoverse con las nubes es tierno, pero hay plazos.",
                "Compra pilas reales hoy en vez de otra vela aromática.",
            )
            ZodiacSign.MONKEY -> listOf(
                "Tu broma es buenísima y su momento pésimo.",
                "Meter cizaña y jurar odiar el drama caduca hoy.",
                "Guardar seriedad doce segundos sorprenderá a todos.",
                "Tu atajo genial podría duplicar el viaje.",
                "Inventar excusas creativas tarda más que hacerlo.",
            )
            ZodiacSign.ROOSTER -> listOf(
                "Nadie pidió auditoría en vivo de la cocina.",
                "Elogia algo imperfecto sin añadir un 'pero'.",
                "Llegar dos minutos tarde no es delito federal.",
                "Tardar 40 minutos en ropa casual es puro arte.",
                "Deja pasar una errata menor sin juicio eterno.",
            )
            ZodiacSign.DOG -> listOf(
                "No todo tono raro oculta una gran conspiración.",
                "Dale una tregua a la realidad al menos hasta la cena.",
                "No celebres tanto cuando aciertas lo peor.",
                "Evita convertir el almuerzo en tribunal ético.",
                "Discutir con el menú telefónico aún no suma puntos.",
            )
            ZodiacSign.PIG -> listOf(
                "Tu impulso lujoso hoy viene disfrazado de 'me lo merezco'.",
                "Haz el mandado rápido sin volverlo banquete de tres horas.",
                "Consulta tu cartera antes de creer en reseñas exageradas.",
                "Confundir confort con productividad lidera hoy.",
                "Termina una tarea pendiente antes del postre extra.",
            )
        }

        val closers = listOf(
            "Toma agua por despecho y no discutas con robots telefónicos.",
            "Apunta a 'sospechosamente funcional' y llámalo triunfo.",
            "Si todo falla, asiente serio y culpa a Mercurio.",
            "Pospón decisiones grandes hasta después de comer.",
            "Toma una pausa real; el universo puede esperar cinco minutos.",
            "Elige una pequeña victoria y celébrala sin exagerar.",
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

    fun buildGerman(
        sign: ZodiacSign,
        element: ZodiacElement,
        intensity: RoastIntensity,
        sessionSeed: Int,
    ): AlmanacEntry {
        val sName = sign.localizedName(AppLanguage.GERMAN)
        val eName = element.localizedName(AppLanguage.GERMAN)
        val idx = sign.ordinal

        val vibes = listOf(
            "Tag der ungebetenen Meinungen",
            "Abend der leisen Reue",
            "Stunde defekter Ladekabel",
            "Zyklus ungesendeter Entwürfe",
            "Nacht der Impulskäufe",
            "Ära des höflichen Nickens",
            "Morgen des kalten Kaffees",
            "Tag der Sprachnachrichten-Flucht",
            "Omen des Allen-Antwortens",
            "Dämmerung verschlafener Wecker",
        )

        val headlines = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Heute besser mit Zimmerlautstärke ehrgeizig sein.",
                "Das Universum empfiehlt, diese Mail noch mal zu lesen.",
                "Kleine Siege liegen heute im Ausweichen.",
                "Deine Aura riecht leicht nach verschobenem Arzttermin.",
                "Eine ruhige Pause rettet heute den $sName.",
                "Selbstbewusstsein steht dir; ein Plan B noch besser.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Die Sterne planen nichts, sie kichern nur.",
                "Hauptrollen-Ego, Statisten-Umsetzung.",
                "Nenn es nicht Intuition. Du hast zweimal geraten.",
                "Deine Komfortzone will die Scheidung.",
                "Große Pläne, null Platz im Kalender.",
                "$sName-Stolz hat heute zu früh eingestempelt.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Jahrtausende Astronomie für drei ignorierte Wecker.",
                "Selbst der Himmelsdrache seufzt bei deinen Entwürfen.",
                "Du bist Sternenstaub – leider vom Wäschestuhl.",
                "Das All wächst weiter; deine Geduld nicht.",
                "Geschichte wiederholt sich – besonders im Warenkorb.",
                "Eine ganze Galaxie schaut einem $sName beim Improvisieren zu.",
            )
        }

        val openers = when (intensity) {
            RoastIntensity.MILD -> listOf(
                "Heute zeigt sich klassische $eName-$sName-Energie.",
                "Ein ruhiger, leicht ironischer Tag für $eName-$sName.",
                "Die Sterne empfehlen dir heute etwas weniger Tempo, $sName.",
                "Der heutige Ton passt perfekt zu $eName-$sName.",
            )
            RoastIntensity.BRUTAL -> listOf(
                "Maximales $eName-$sName-Chaos bis Mitternacht vorhergesagt.",
                "Deine $eName-$sName-Reflexe sind heute völlig ungetarnt.",
                "Das Universum richtet heute den Scheinwerfer auf $sName.",
                "Kurzbericht: zu viel $eName-$sName-Energie unterwegs.",
            )
            RoastIntensity.EXISTENTIAL -> listOf(
                "Im endlosen Kosmos improvisiert ein $eName-$sName tapfer weiter.",
                "Viertausend Jahre Mondzyklen enden bei deiner heutigen $sName-Idee.",
                "Das Himmelsarchiv hat deine $eName-$sName-Akte neu geöffnet.",
                "Milliarden Sterne leuchten nur für diesen $sName-Plan.",
            )
        }

        val signLines = when (sign) {
            ZodiacSign.RAT -> listOf(
                "Horte keine Tabs und nenne es dann Recherche.",
                "Deine strategische Nettigkeit am Buffet fällt auf.",
                "Abgelaufene Gutscheine sind weiterhin keine Geldanlage.",
                "Dein Kopfrechnen beim Rechnungsteilen ist beeindruckend.",
                "Lass den kleinen Groll von 2014 heute ruhen.",
            )
            ZodiacSign.OX -> listOf(
                "Niemand bat darum, trotzdem trägst du wieder alles still.",
                "Lass jemand anderen das Restaurant aussuchen.",
                "Ein knappes 'passt.' löst in der Nähe leichtes Beben aus.",
                "Reduziere die Meinungswechsel-Zeit von 14 Werktagen.",
                "Deine Sturheit schlägt Beton, aber die Tür öffnen geht schneller.",
            )
            ZodiacSign.TIGER -> listOf(
                "Noch eine Rede und du organisierst das ganze Fest.",
                "Lies vor dem Sprung einmal das Kleingedruckte.",
                "Sieben neue Hobbys vor Dienstag sind nicht nötig.",
                "Zähle sechs Sekunden vor 'das ist doch leicht'.",
                "Dein Auftritt sitzt, auch ohne bestelltes Mikrofon.",
            )
            ZodiacSign.RABBIT -> listOf(
                "Sag heute nur einen Plan ab – nicht drei.",
                "Wappne dich gegen den Horror eines unangekündigten Anrufs.",
                "Nicke nicht brav, während du den Fluchtweg misst.",
                "Das Bett romantisieren ist nett, Tageslicht ist gratis.",
                "Mach aus kleiner Kritik kein Drei-Akter-Drama.",
            )
            ZodiacSign.DRAGON -> listOf(
                "Warte nicht auf Trompeten für eine beantwortete Mail.",
                "Teile das Rampenlicht zehn Minuten; es rostet nicht.",
                "Trink Wasser, bevor du Kritik als Verrat deutest.",
                "Deine Kunstpausen machen den Raum nervös.",
                "Denk daran, dass andere auch Kalender haben.",
            )
            ZodiacSign.SNAKE -> listOf(
                "Dein Schweigen wirkt eher wie 'vergessen zu senden'.",
                "Schreib nach dem Lesen nicht erst neun Stunden später.",
                "Tausche kleine Rachepläne gegen einen Spaziergang.",
                "Man merkt, wie du die Haltung anderer bewertest.",
                "Zwei Minuten Smalltalk überlebst du heute problemlos.",
            )
            ZodiacSign.HORSE -> listOf(
                "Dein neuer Fluchtplan klingt toll bis zur Stornogebühr.",
                "Beende erst ein halbes Projekt vor dem nächsten Ritt.",
                "Ein Dienstagstermin ist keine lebenslange Haft.",
                "Verschwinde nach 'bis bald' mal nicht drei Jahre.",
                "Nutze Nacht-Energie nicht zum Kühlschrank-Umbau.",
            )
            ZodiacSign.GOAT -> listOf(
                "Schönes Licht zahlt leider noch keine Miete.",
                "Schließ den Online-Shop vor dem Bezahlen.",
                "Für eine kurze Mail brauchst du keine fünf Mutreden.",
                "Wolken rühren dich, aber Fristen bleiben real.",
                "Kauf heute Batterien statt der sechsten Duftkerze.",
            )
            ZodiacSign.MONKEY -> listOf(
                "Dein Witz ist stark, das Timing leider katastrophal.",
                "Zündeln und 'ich hasse Drama' rufen endet heute.",
                "Zwölf Sekunden Ernst könnten alle verblüffen.",
                "Deine Abkürzung verdoppelt womöglich den Weg.",
                "Ausreden erfinden dauert manchmal länger als Machen.",
            )
            ZodiacSign.ROOSTER -> listOf(
                "Niemand wollte ein Live-Audit der Küche.",
                "Lobe heute etwas Unperfektes ohne 'aber'.",
                "Zwei Minuten Verspätung sind kein Staatsverbrechen.",
                "Vierzig Minuten für 'casual' sind wahre Kunst.",
                "Lass einen winzigen Tippfehler friedlich ziehen.",
            )
            ZodiacSign.DOG -> listOf(
                "Nicht jeder seltsame Tonfall ist eine Verschwörung.",
                "Gib der Realität bis zum Abendessen einen Vorschuss.",
                "Feier nicht zu laut, wenn dein Pessimismus trifft.",
                "Mach aus dem Mittagessen keinen Ethikrat.",
                "Streiten mit Sprachcomputern bringt weiterhin keine Punkte.",
            )
            ZodiacSign.PIG -> listOf(
                "Dein Luxus-Impuls trägt heute ein 'verdient'-Schild.",
                "Mach den Kurzeinkauf nicht zum Dreistunden-Fest.",
                "Frag erst deinen Geldbeutel vor dem Hype-Restaurant.",
                "Bequemlichkeit mit Produktivität verwechseln liegt hoch.",
                "Erledige erst eine Aufgabe vor dem Extra-Dessert.",
            )
        }

        val closers = listOf(
            "Trink Wasser aus Trotz und streite nicht mit Sprachcomputern.",
            "Ziel für heute: verdächtig funktionsfähig.",
            "Wenn nichts hilft: klug nicken und Merkur die Schuld geben.",
            "Große Entscheidungen erst nach einer echten Mahlzeit treffen.",
            "Mach kurz Pause; das Universum wartet fünf Minuten.",
            "Such dir einen kleinen Sieg und feier ihn leise.",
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
