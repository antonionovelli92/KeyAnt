# KeyAnt 0.7.20

**[Scarica KeyAnt 0.7.20 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.20/KeyAnt-0.7.20.apk)**

Aggiornamento per la 0.7.19 con la stessa firma. Mantiene i dati locali e la scelta del suono.

- Sul Fold aperto in verticale la tastiera unita guadagna fino a cinque punti percentuali di larghezza. Restano invariati il profilo diviso e le larghezze manuali.
- In **Sfondo e trasparenza** trovi **Vetro chiaro satinato** per iOS Liquid Glass. Ha una tinta perla più leggibile su bianco e un controllo di opacità indipendente. Puoi tornare alla resa precedente.
- **Temi → Speciali** raccoglie Synth · Voliera e Orbita · Adattiva, entrambi chiari e scuri. Le due forme sono disponibili nel Maker.
- **Suoni → Nerd → Synth · Voliera** aggiunge quattro timbri brevi per lettere, spazio, invio e cancellazione.

[Test](TEST-0.7.20.json) · [Firma](../releases/KeyAnt-0.7.20.json) · [Patch](../patches/KeyAnt-0.7.20-da-0.7.19.patch)

## Due temi in Speciali

| Synth · Voliera chiaro | Synth · Voliera scuro |
| --- | --- |
| ![Synth avorio](720/synth720-live-false.png) | ![Synth grafite](720/synth720-live-true.png) |
| ![Orbita chiara](720/orbit720-live-false.png) | ![Orbita scura](720/orbit720-live-true.png) |

Render Android con tastiera e, per Synth, pannello affiancati nel test. La barra di suggerimenti dell’app resta separata. Il tema adatta lo strumento del filmato ai comandi e alle dimensioni di KeyAnt.

**Synth** ha tasti circolari, comandi allungati, fila centrale nera, ombre che si riducono alla pressione e un display con cinque uccellini. Trascina verticalmente le manopole. Le prime tre regolano tono, variazione tra lettere e livello del suono Synth. La quarta regola il salto. Il punto abilita il movimento alla pressione. Il triangolo prova il salto, il quadrato lo ferma e i numeri selezionano quattro sequenze. Il pannello usa impulsi temporali senza registrare la digitazione. Segue le animazioni di sistema e si può nascondere in Speciali. In modalità flottante rimane nascosto. Il suono è una sintesi originale riproducibile con `python tools/synth720.py`.

**Orbita** dispone le lettere su un arco. Con il tocco adattivo e la personalizzazione consentiti, i confini orizzontali tra lettere vicine si spostano gradualmente quando si ricostruisce la tastiera. Contribuiscono solo tocchi allineati a parole confermate, a partire da 20 campioni per lettera. Lo scostamento appreso è limitato al 3% per asse e il bordo si sposta al massimo di circa il 5% della larghezza del tasto più piccolo, salvo arrotondamento. Le righe mantengono aree verticali continue. Niente spostamenti verso la metà opposta nella modalità divisa. Una geometria già calcolata può restare nella cache. Con il tocco adattivo spento resta la curvatura di base.

## Vetro chiaro a confronto

| Fondo sintetico | Resa precedente | Satinato |
| --- | --- | --- |
| Bianco | ![Bianco precedente](720/glass720-false-white.png) | ![Bianco satinato](720/glass720-true-white.png) |
| Rosa | ![Rosa precedente](720/glass720-false-pink.png) | ![Rosa satinato](720/glass720-true-pink.png) |

Con il tema iOS Liquid Glass, se non hai già personalizzato il fondo, il chiaro parte dal 62% con Vetro più limpido o dal 66% con l'altro profilo. Alla prima personalizzazione il chiaro eredita le regolazioni esistenti. I tasti e lo scuro conservano le impostazioni precedenti. Il compositore di Android gestisce ancora la sfocatura. Nessuna cattura o lente sulle altre app. Il confronto isola tinta e copertura su due fondi uniformi e non misura la sfocatura sul Fold.

## Prove

- Suite Gradle finale, 777 metodi in 94 classi, zero errori e zero esclusi nella selezione. Comprende appunti, OTP, testo, traduzione, permessi, Maker, temi, RGB e azioni rapide. Alla prima esecuzione la prova di Orbita applicava il calcolo del confine a una riga già curvata. Corretto il dato di ingresso e ripetuta l'intera selezione dopo l'aggiunta del cursore chiaro.
- Oltre alla suite, [Stress711](../tools/Stress711.java) ha eseguito 18.048 verifiche di calendario e preparazione del testo, inclusi 5.760 casi di calendario. Nessun errore. Le prove supplementari in tools usano il classpath dei test dell'app.
- [Inner720Test](../tools/Inner720Test.java) ha confrontato 24 configurazioni a 720 dp, con e senza cerniera simulata, riga numerica e separazione. Nei due casi con iOS Liquid Glass unito la struttura è passata da 546 a 580 dp. La divisa è rimasta a 714 dp in tutti i temi. Verificati 624 centri delle lettere.
- [Panel720Test](../tools/Panel720Test.java) ha verificato animazione, ritorno a riposo, visibilità e 10.000 cicli di pressione e rilascio del modello temporale. Questi cicli non misurano il frame rate.
- [Border720Test](../tools/Border720Test.java) verifica la logica illustrata nel [filmato sulle zone invisibili](https://x.com/_veeraX/status/2137891382140268602). Il [brevetto Apple, figure 8A–8C](https://patents.google.com/patent/US8232973B2/en) descrive il principio. Le percentuali mostrate nel filmato sono illustrative. Con candidati forniti dal test, sul bordo fra W ed E la continuazione di *tim* con *time*, *perch* con *perché* e *anch* con *anche* favorisce E. Cambiando in *timbro*, spostando il tocco al centro, cambiando il prefisso o entrando in una password rimane W. Verificato sia sulla divisa sia sulla compatta. Soglie invariate. La previsione opera solo vicino al confine, con almeno due caratteri di prefisso e candidati recenti.
- Simulazioni Android e prove locali. Installazione, latenza reale, acustica e sfocatura su One UI restano da verificare sul dispositivo. Nessun accesso a conversazioni o account.

## Confronto di dettatura offline

[Trascrizioni su otto campioni sintetici](DETTA-0.7.20.json). Quattro frasi italiane, voci Elsa e Cosimo, due velocità, pausa esplicita di 680 ms dopo “aspetta” e di 520 ms dopo “cioè”. Stesso PCM mono a 16 kHz per [TinyASR italiano](https://huggingface.co/TelegramMessenger/TinyASR) in [WebAssembly](https://github.com/dkaraush/tinyasr) con beam 1 e Parakeet TDT v3 int8 tramite sherpa-onnx su CPU. Confronto prima della pulizia del testo. Conteggio della distanza di modifica per parole, senza punteggiatura esterna e maiuscole, mantenendo accenti e apostrofi e normalizzando 8 in “otto”.

Su 86 parole, 3 modifiche per TinyASR e 4 per Parakeet, concentrate su “Ehm”. Entrambi conservano il ripensamento da domani a venerdì. Parakeet ha reso la domanda con “perché” con il punto interrogativo in entrambe le voci. Campione troppo piccolo e artificiale per indicare un vincitore. Il motore predefinito resta quello configurato. Nessun nuovo modello è incluso nell'APK. Prossimo confronto utile con parlato naturale, rumore, nomi, date, cambi di lingua e pause più lunghe.

## Riferimenti di progetto

- [its_xlab](https://x.com/its_xlab/status/2137660226753180117) mostra come lo strumento si inserisce su un telefono. Riservare lo spazio delle scorciatoie e prevedere una versione ridotta.
- [RaotoleAditya](https://x.com/RaotoleAditya/status/2137531050972926295) mostra un sintetizzatore con voliera e tasti a disco. La direzione comune delle ombre lega manopole e tasti. Usare l’abbassamento del bordo e la riduzione dell’ombra per comunicare la pressione.
- [Keybed](https://x.com/atelierpatel/status/2137974963583721843) abbina un riscontro luminoso breve alla dettatura. Le revisioni che cambiano il significato vanno mostrate con anteprima, annullamento e applicazione esplicita.
- [One4Keys](https://x.com/vukandric/status/2137960991774171537) lascia luce alle fessure. Verificare che il cambio da fondo nero a bianco preservi il contrasto di scritte e icone.
- [ta1yo1022](https://x.com/ta1yo1022/status/2137885129359950218) mostra una tastiera che si adatta alla mano. Stabilizzare la geometria durante l’interazione. Per i cambiamenti più grandi offrire una conferma e una via di ritorno.
- [Vane AI Lab](https://x.com/VaneAILab/status/2137808741416509533) raccoglie piccole transizioni per chat e strumenti. Espandere nel punto di origine, conservare lo scorrimento e mostrare solo le azioni pertinenti allo stato corrente.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.20/KeyAnt-0.7.20.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.20, codice 147, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.19. Permessi invariati. Installazione sul dispositivo da confermare.

## Ripresa

Versione 0.7.20, codice 147, pacchetto it.keyant.keyboard. APK di 229315254 byte. SHA-256 `ff0c7dd8b0a452c71ce5d2d5a3ac64361e63d36fd323dbc87d79c3667827f17a`. Albero sorgenti `e381bd8a481e6d1c9d4923cd7d0c027d84c2a60a`. Autorizzazione specifica per ogni nuova pubblicazione. Usare il link diretto HTTPS di GitHub Releases e ripetere i controlli anonimi sull'intero file.

Per riprodurre i sorgenti usare la patch sulla 0.7.19 pulita o `python tools/restore_0720.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). La ricostruzione è stata verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) aggiornando il file della suite a `gradle/keyant-0720.gradle`. Firma esterna. Non inserire chiavi o registrazioni personali negli archivi.
