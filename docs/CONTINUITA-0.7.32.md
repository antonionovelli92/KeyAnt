# KeyAnt 0.7.32

**[Scarica KeyAnt 0.7.32 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.32/KeyAnt-0.7.32.apk)**

Installa sopra la versione precedente. Le preferenze esistenti restano attive.

- In **Sfondo e trasparenza → Livello del fondo** scegli **Liquid Glass**. Il nuovo profilo mantiene più colore sotto i tasti, senza riflesso superiore sulle lettere. Prisma e Aurora restano disponibili con le rispettive regolazioni.
- In **Suggerimenti → Effetto delle parole** prova **Completamento fluido** e **Onda veloce**. Tocca l’anteprima per vedere i cambi di parola. Le opzioni sono disponibili anche nel Maker.
- Tieni premuto un suggerimento e scegli **Altri suggerimenti**. Il menu lascia attivo il campo e distingue il tocco diretto dal trascinamento verso l’alto.

La sfocatura dipende dal dispositivo e dal contenuto disegnato dietro la tastiera. Con il risparmio energetico Android può ridurla o disabilitarla.

## Scelte di progetto

Liquid Glass adotta fondo al 45%, tasti iOS al 51%, sfocatura richiesta di 17 dp e luce perimetrale al 60% in entrambe le modalità. La luce viene calcolata in una mappa riutilizzabile. Nessuna acquisizione delle schermate di altre app. Il colore visibile attraverso fondo e tasto aumenta perché si riduce l’opacità di entrambi gli strati. Sulle superfici uniformi la diffusione non può ricreare dettagli assenti. Il profilo rimane facoltativo fino a una prova sul dispositivo reale.

Completamento fluido conserva la parte comune e rende visibile il suffisso con un gradiente in 215 ms. Onda veloce percorre la nuova parola in 140 ms. I bersagli restano fermi. La nuova battuta annulla l’animazione precedente. Gli effetti rispettano la disattivazione delle animazioni di sistema.

## Verifiche

Una copia diagnostica della 0.7.31 su emulatore Android 16 ha riprodotto la chiusura in 5 di 6 riavvii del processo con testo mantenuto nella ricerca di sistema. Alla chiusura del menu, il campo veniva riagganciato e il ripristino dei suggerimenti sostituiva il pannello con la barra degli strumenti. Ora il menu non prende il focus. La scelta avviene dopo il rilascio del menu, con verifica del suggerimento corrente. Il pannello aperto dal menu azzera la compensazione verticale riservata allo scorrimento. Una prima build di prova aveva evidenziato la scelta della riga precedente anche con il tema standard.

Nella ricerca di sistema su Android 16 la build firmata ha mantenuto visibile il pannello fino al tocco per 30 aperture su 30. La serie comprende 12 avvii a freddo del processo (5 con riapertura delle impostazioni e 7 nella stessa schermata con testo preesistente) e 18 cicli a caldo. L’attesa dopo la scelta del menu variava da 0,95 a 1,9 secondi. Controllo della riga scelta anche a campione con candidati in posizioni diverse. Le serie interrotte dal collegamento ADB sono escluse dal conteggio.

La selezione Gradle ha superato 232 metodi su 27 classi. Comprende 1.728 disegni del fondo con 16 editor simulati, 600 cambi di profilo e 500 aggiornamenti del testo durante la prova di animazione. Altri 18.048 controlli separati riguardano il calendario e il testo per le traduzioni. Il confronto visivo locale usa render Android e sfocatura simulata. Nessuna verifica su Fold fisico, misura a 120 Hz o prova su account di terzi.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.32-da-0.7.31.patch) alla 0.7.31 pulita o eseguire `python tools/restore_0732.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `196e070ad8e65f3ec983584dbd04f04052e9d0e8`. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses del rapporto. La chiave di firma resta esterna.

## Distribuzione verificata

Pubblicata su GitHub Releases con tag v0.7.32. Download integrale dal link diretto in apertura con curl senza credenziali né cookie e solo redirect HTTPS. HTTP 200, 229.335.734 byte e SHA-256 identici all’APK firmato locale. Verificati pacchetto it.keyant.keyboard, versione 0.7.32 (159), allineamento a 16 KB, firma v2/v3 e stesso certificato della 0.7.31. Prova fisica sul Fold ancora da eseguire. Verificare su fotografie e applicazioni uniformi il profilo Liquid Glass prima di decidere se adottarlo come predefinito.
