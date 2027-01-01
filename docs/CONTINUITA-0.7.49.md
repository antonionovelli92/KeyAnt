# KeyAnt 0.7.49

**[Scarica KeyAnt 0.7.49 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.49/KeyAnt-0.7.49.apk)**

**EmojiF.** Un solo pulsante continua a dare accesso a emoji e GIF. Nella vista Stile iOS i pannelli lasciano filtrare il vetro attivo lungo i bordi. Il centro resta più coprente per facilitare la lettura. Il passaggio fra le due sezioni avviene senza mostrare prima le lettere. La vista Classica rimane disponibile.

**GIF.** I Recenti locali lasciano più spazio alla ricerca. L'attribuzione di GIPHY compare nella ricerca online e nei risultati, con un marchio statico monocromatico adatto al fondo chiaro o scuro.

**Koi.** La tastiera riutilizza le forme fisse dei pesci e salta i riflessi invisibili. Animazioni, tema scelto e preferenze restano invariati. Sotto carico elevato l'emulatore può ancora perdere fotogrammi. La fluidità sul Fold resta da verificare.

## Verifiche

- Suite di regressione selezionata del progetto, 1.127 prove in 137 classi, incluse 2.048 combinazioni di colori su due fondi estremi. [Dettaglio](TEST-0.7.49.json) e [metadati](../releases/KeyAnt-0.7.49.json).
- Quattro verifiche locali ulteriori, esterne al conteggio del progetto. Coprono l'opacità, 100 ingressi alternati, 320 confronti pixel per pixel della scena Koi con la 0.7.48 e 40 cicli della ricerca GIF dai due punti di ingresso con risposta simulata. Due larghezze e due luminosità nel confronto grafico, con e senza barra, a riposo e al tocco. Superati anche i tre test separati su ritorno alle GIF, conservazione della query e interazione con il pannello laterale (KeyAntGif671Test e il caso mediaAndDrawerHaveSeparateHitAreasOnBothSides di KeyAnt682Test).
- Android 16 emulato, 620 × 1.120, 240 dpi. Prova con un editor distinto dalla tastiera e fasce colorate estese sotto il pannello, sia in chiaro sia in scuro. Nella registrazione esaminata a campione il passaggio da emoji a GIF non mostra le lettere. Il pannello viene collegato nello stesso passaggio in cui cambia la modalità di scrittura. In Stile iOS il contenuto entra in 178 ms su 9 dp quando le animazioni sono abilitate.
- Griglia automatica da 8 colonne, dimensione 90%. Cinque cicli, ciascuno con otto terne di emoji intervallate da una cancellazione, poi sedici cancellazioni consecutive e passaggio a GIF e ricerca. Testo verificato per intero, 120 inserimenti e 120 cancellazioni corrispondenti. Una prima esecuzione partita con il pannello precedente ancora aperto ha digitato nel campo di ricerca. Ripetuta la sequenza dalla tastiera alfabetica come previsto dal protocollo.
- [Attribuzione richiesta da GIPHY](https://developers.giphy.com/docs/api/#attribution). I due file grafici sono i marchi statici monocromatici verticali di [GIPHY](https://media.giphy.com/giphy-attribution-marks.zip), invariati. L'area riservata passa da 78 a 62 dp e viene rimossa dalla cronologia locale. Nessuna ricerca inviata al servizio per queste prove.

## Fluidità a 120 Hz

Emulatore con intervallo di 8,33 ms, 576 operazioni per prova, sequenze di scrittura, cancellazione e riscrittura a intervallo nominale di 50 ms. Editor con 42 curve animate. Quota di fotogrammi in ritardo da Android gfxinfo. Il 95° percentile misura i millisecondi dal rilascio del tocco all'aggiornamento dell'editor sintetico. La CPU è la media dell'intero PC.

| Versione e condizione | CPU del PC | In ritardo / totali | Quota | 95° percentile |
|---|---:|---:|---:|---:|
| 0.7.48 · iniziale | 88,2% | 570 / 2721 | 20,95% | 44 ms |
| 0.7.48 · ripetizione | 66,9% | 88 / 3737 | 2,35% | 14 ms |
| 0.7.48 · ripetizione | 65,9% | 55 / 3782 | 1,45% | 13 ms |
| 0.7.48 · ripetizione | 68,9% | 87 / 3737 | 2,33% | 13 ms |
| 0.7.48 · in compilazione | 87,8% | 439 / 3099 | 14,17% | 32 ms |
| 0.7.48 · in compilazione | 89,8% | 575 / 2749 | 20,92% | 42 ms |
| 0.7.48 · in compilazione | 97,9% | 877 / 1945 | 45,09% | 71 ms |
| 0.7.49 · Liquid Glass durante i test | 87,8% | 635 / 2428 | 26,15% | 56 ms |
| 0.7.49 · Liquid Glass durante i test | 90,8% | 609 / 2488 | 24,48% | 50 ms |
| 0.7.49 · durante i test | 91,7% | 1113 / 2107 | 52,82% | 88 ms |
| 0.7.49 · durante i test | 97,3% | 1196 / 1820 | 65,71% | 112 ms |
| 0.7.49 · durante i test | 98,9% | 1320 / 1695 | 77,88% | 160 ms |
| 0.7.49 · dopo i test | 87,0% | 1139 / 2135 | 53,35% | 58 ms |
| 0.7.49 · dopo i test | 65,0% | 996 / 2201 | 45,25% | 44 ms |
| 0.7.49 · dopo i test | 59,7% | 978 / 2207 | 44,31% | 46 ms |
| 0.7.49 · rilancio IME | 63,5% | 1002 / 2255 | 44,43% | 45 ms |
| 0.7.49 · rilancio IME | 56,3% | 949 / 2179 | 43,55% | 41 ms |
| 0.7.48 · reinstallazione | 60,3% | 951 / 2211 | 43,01% | 44 ms |
| 0.7.49 · reinstallazione | 59,5% | 968 / 2190 | 44,2% | 42 ms |
| 0.7.49 · nuovo avvio emulatore | 59,8% | 212 / 3374 | 6,28% | 30 ms |
| 0.7.49 · nuovo avvio emulatore | 55,7% | 30 / 3833 | 0,78% | 11 ms |
| 0.7.49 · nuovo avvio emulatore | 57,9% | 24 / 3834 | 0,63% | 10 ms |
| 0.7.49 · dopo registrazione | 58,8% | 26 / 3828 | 0,68% | 11 ms |
| 0.7.49 · dopo registrazione | 52,1% | 21 / 3841 | 0,55% | 11 ms |

Salvo la coppia Liquid Glass, le righe riguardano Koi. Per la 0.7.49 finale sono stati verificati 16 giri da 576 azioni. Altri quattro giri brevi da 192 azioni durante la suite alternavano il movimento ridotto di sistema e le animazioni normali. Tutte le 9.984 azioni sulla 0.7.49 finale hanno prodotto il testo previsto, senza rifiuti. Non sono emersi arresti o ANR di KeyAnt nei registri controllati. Il ritardo maggiore osservato tra inizio del tocco e aggiornamento dell'editor nei tre giri durante la suite è stato di 679 ms, incluse iniezione e durata della pressione. Quando la CPU era al 97,3%, la mediana dell'intervallo effettivo fra tocchi è salita a 82 ms.

Nei giri brevi i ritardi sono stati dell'85,04% e dell'86,69% con movimento ridotto e CPU al 96,4–97,7%. Con animazioni attive i due valori sono stati 55,92% e 59,59% con CPU al 90,4–92,2%. Il carico e il numero di fotogrammi prodotti erano diversi. Disattivare le animazioni non ha eliminato i picchi.

Nella sessione lunga con CPU intorno al 60% la mediana degli intervalli fra i tempi di sincronizzazione previsti dei fotogrammi è passata da 8,3 a 16,7 ms. La frequenza dichiarata dal sistema è rimasta a 120 Hz. La sola riapertura del processo della tastiera non ha risolto il problema. Nello stesso emulatore, reinstallando prima la 0.7.48 e poi la 0.7.49 con gli stessi dati, i ritardi sono rimasti rispettivamente al 43,01% e al 44,20%. Dopo il riavvio completo dell'emulatore con gli stessi parametri, sulla 0.7.49 le ultime due misure si sono assestate sotto l'1%. Una successiva registrazione di nove secondi del solo editor sintetico non ha riprodotto il salto. Resta da isolare la causa iniziale del degrado della sessione grafica.

La prima misura della 0.7.48 contava 570 fotogrammi in ritardo su 2.721. Ricostruendo invece le scadenze dai singoli campioni, 571 completamenti oltre il termine. Di questi, 24 avevano superato il termine prima dell'elaborazione degli input e 195 prima di SwapBuffers. Gli altri 376 hanno superato la scadenza dopo l'inizio di quella fase. Sono due conteggi distinti. I tempi comprendono attese e lavoro del sistema e non consentono di attribuire una percentuale esatta a PC, emulatore, GPU e tastiera.

Sulla 0.7.48, sei prove aggiuntive a 35 ms alternando editor fermo e animato hanno dato rispettivamente 2,58–7,75% e 6,17–9,52%. Anche a parità di contenuto il risultato cambia al variare del carico. Non è dimostrato un guadagno costante sul telefono.

## Riproducibilità

Eseguire `python tools/restore_0749.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero atteso `302f7ba36a9ab9b7768497b2c961361860760397`. Controllati i 2.271 file di produzione e configurazione del modulo rispetto alla copia usata per generare il pacchetto. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Per le prove Android serve anche la dipendenza esterna `app/libs/sherpa-onnx-2.0.3.aar` con SHA-256 `4c766e2e74c9d33d595338c21fe3b305c73ba45d47e96a235675c33142a2ec50`. Firma esterna al progetto.

## Limiti

I controlli su dispositivo fisico restano aperti, in particolare la resa su entrambi gli schermi del Fold e durante il risparmio energetico. Liquid Glass Duo rimane uno studio. La sfocatura fra finestre non ha riprodotto la rifrazione locale del riferimento. Nessuna acquisizione dello schermo da parte della tastiera, nessun nuovo permesso e nessuna modifica alle impostazioni dei temi.

## Download verificato

Pubblicata su GitHub Releases con tag v0.7.49. Scaricato integralmente l'APK dal link diretto HTTPS in apertura senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.479.206 byte e SHA-256 `1f320b612a9bcdbe8c7516e9484d0e5ee556e1fafc8fce56e9fbe33b9e1e8f3e` identici al file firmato locale. Confermati pacchetto `it.keyant.keyboard`, versione 0.7.49 (176), firme v2 e v3 con lo stesso certificato della 0.7.48 e allineamento a 16 KB. Installazione sul Fold non verificata.
