# KeyAnt 0.7.31

**[Scarica KeyAnt 0.7.31 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.31/KeyAnt-0.7.31.apk)**

Installa l’aggiornamento sopra la versione precedente. Con il tema **iOS Liquid Glass** scegli **Sfondo e trasparenza → Livello del fondo → Liquid Glass · Prisma**. Se Prisma è già selezionato, la nuova resa è attiva. **Aurora resta invariata**.

Prisma usa il vetro leggero della prova B. Il colore dello sfondo filtra attraverso il vetro più diffuso. Una piccola ombra sotto i tasti si attenua alla pressione. Il bordo luminoso sopra le lettere è stato eliminato.

Le regolazioni personali vengono conservate. Per riprodurre la prova B, i valori iniziali sono **55%** per il fondo, **76%** per i tasti, **29 dp** di sfocatura e **75%** per riflessi e ombre, sia in chiaro sia in scuro. La sfocatura delle altre finestre dipende da Android e dall’app aperta.

## Resa e limiti

Il renderer dei tasti iOS Liquid Glass con Prisma disegna l’ombra prima della faccia traslucida. Cinque passaggi a opacità graduata approssimano la sfumatura dell’anteprima senza allocare bitmap a ogni tocco. Il controllo dei riflessi regola anche l’ombra. A zero la disattiva. Il filtro del fondo cambia solo per Prisma. Misure dei tasti, risposta al tocco e permessi rimangono invariati. Nessuna cattura delle altre app. Se il sistema non offre la sfocatura, resta la protezione di contrasto esistente.

## Verifiche

La prima prova sull’emulatore Android 16 ha mostrato una sfocatura estesa alla parte dell’app sopra la tastiera. La finestra del metodo di inserimento può occupare tutto lo schermo per ospitare i popup. Con Prisma, il limite superiore della sfocatura segue ora la barra reale della tastiera. Una prova con finestra collegata copre tre larghezze e quattro posizioni. Quando Android offre la sfocatura tra finestre, Prisma ancorato adatta l’altezza della finestra alla tastiera. Un pannello collegato alla tastiera ospita le alternative che superano il bordo. Se la finestra è ancora a tutta altezza, Prisma sospende la richiesta di sfocatura di sistema e mantiene la possibilità di usare l’effetto Samsung dedicato. Le altre modalità mantengono il comportamento precedente.

Il pannello dei suggerimenti distingue un tocco diretto da un trascinamento iniziato sulla barra. Nelle prime prove il tocco diretto applicava la compensazione verticale del trascinamento e selezionava la riga precedente. Ora usa le coordinate locali della voce toccata.

Sull’emulatore Android 16, con l’APK firmato, verificati ricerca di sistema e launcher, campi leggibili sopra la tastiera, passaggio scuro/chiaro, tasti accentati, scelta per trascinamento e tocchi diretti su tre colonne. Dopo l’aggiornamento e al riavvio a freddo del servizio, il primo accesso tramite menu ad «Altri suggerimenti» si è chiuso prima del tocco in due prove. Riapertura e selezione diretta riuscite, così come lo scorrimento verso l’alto dalla barra. Resta da controllare il primo accesso sul Fold. Nessuna prova fisica o installazione sul telefono.

- [229 metodi in 27 classi](TEST-0.7.31.json) superati. Selezione di regressione su temi, Maker, barra, layout Fold, digitazione, correzioni, appunti, OTP, pillole e campi protetti.
- 2.400 coppie di render dei tasti con e senza ombra, due modalità, cinque tipi di tasto, sedici dimensioni, cinque fondi e tre stati di pressione. Controllo del bordo superiore, della pressione e del ritorno ad Aurora.
- 1.440 render su 16 profili di campo simulati, tre larghezze e passaggi fra materiali e stati della sfocatura. I profili simulano le informazioni dell’editor.
- 18.048 controlli locali su calendario e preparazione del testo per la traduzione. Nessuna chiamata a servizi esterni durante queste prove.
- Su 12 render di laboratorio con sfondi fotografici o grafici, la differenza assoluta media per canale RGB rispetto al prototipo B è inferiore a 1 su 255 per ciascuna scena. La misura riguarda il renderer e il filtro simulato. La resa e la fluidità sul dispositivo fisico restano da verificare.

## Confronti sintetici

Aurora a sinistra e Prisma a destra, chiaro sopra e scuro sotto. Tutte le otto viste di Aurora risultano identiche pixel per pixel alla 0.7.30. Gli sfondi di questi render Android sono sintetici.

![Colori](VETRO-0.7.31-0.png)

![Grigio con margini](VETRO-0.7.31-1.png)

![Fondo uniforme](VETRO-0.7.31-2.png)

![Gradiente](VETRO-0.7.31-3.png)

## Ripresa

Applicare la [patch](../patches/KeyAnt-0.7.31-da-0.7.30.patch) alla 0.7.30 pulita o eseguire `python tools/restore_0731.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `d51cda86212b20827d1659e58062d2b8d58e5060`. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses del rapporto. La chiave di firma resta esterna.

Pacchetto it.keyant.keyboard 0.7.31 (158), 229331638 byte. SHA-256 `dbb2aee2a4deab19791c0d6c3e6f3897483c80e0a0dc3778a78eba9d00d8a597`. [Metadati e firma](../releases/KeyAnt-0.7.31.json).

## Distribuzione verificata

Pubblicata su GitHub Releases con tag v0.7.31 e APK firmato. Download integrale dal link diretto in apertura con curl senza credenziali né cookie, seguendo solo redirect HTTPS. HTTP 200, 229.331.638 byte e SHA-256 identici al file locale. Verificati allineamento a 16 KB, pacchetto, versione, firma v2/v3 e stesso certificato della 0.7.30. Prova fisica sul Fold ancora da eseguire. Controllare in particolare la resa di Prisma nelle applicazioni e la prima apertura di Altri suggerimenti.
