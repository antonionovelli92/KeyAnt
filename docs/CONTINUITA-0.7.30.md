# KeyAnt 0.7.30

**[Scarica KeyAnt 0.7.30 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.30/KeyAnt-0.7.30.apk)**

Installa l’aggiornamento sopra la versione precedente. Nel tema **iOS Liquid Glass**, scegli **Sfondo e trasparenza → Livello del fondo → Liquid Glass · Prisma**.

Quando i tasti e la foto dietro la tastiera hanno lo stesso grigio, un filo di luce in alto e un’ombra in basso aiutano a distinguere ogni tasto. Il riflesso si attenua durante la pressione. Il centro resta trasparente come nella versione precedente. Sulla Home si conserva il fondo originale. Aurora è invariata.

Regola **Riflessi di Prisma** per variare l’intensità sul fondo e sui tasti. Il valore predefinito è 75%. A zero si disattivano entrambi i riflessi. I valori personali di opacità e sfocatura restano salvati.

## Comportamento e limiti

Il trattamento riguarda il disegno dei tasti iOS Liquid Glass con Prisma. Si applica in ogni campo con questo stile, senza riconoscere i pacchetti delle app. Due gradienti riutilizzati seguono il tasto durante la pressione. Restano invariati disegno del fondo, dimensioni, aree di tocco, suggerimenti e appunti. Chiaro e scuro condividono i cursori. I valori iniziali sono 62% fondo, 76% tasti, 22 dp di sfocatura e 75% di riflessi. Nessuna cattura dello schermo. Su altre finestre la sfocatura dipende dal sistema. Il rilievo non introduce un ingrandimento dell’app sottostante.

## Prove

- [228 metodi in 27 classi](TEST-0.7.30.json) superati. Selezione di regressione con impostazioni, Maker, barra, digitazione, correzioni, appunti, OTP, pillole e campi protetti. La suite storica completa non è stata rieseguita.
- Il test KeyAnt730Test confronta 2.400 coppie di tasti in modalità chiara e scura, con cinque tipologie, sedici dimensioni, cinque fondi e tre stati di pressione. Il centro resta identico e le differenze interessano il rilievo. Verificati anche passaggio ad Aurora e contrasto sui grigi.
- GlassEditors729Test verifica 1.440 disegni di sfondo con 16 profili di campo simulati, tre larghezze, due modalità, cinque scelte e tre stati della sfocatura. I profili simulano le informazioni dell’editor. Sono distinti dalle prove con app aperte.
- Altri 18.048 controlli di calendario e preparazione alla traduzione con Stress711. Aggiornamento dalla 0.7.29 e digitazione nella ricerca Impostazioni con il tema iniziale sull’emulatore Android 16. ADB si è disconnesso durante alcune prove. Nessuna misura di prestazioni sul telefono fisico.

## Immagini sintetiche

Render Android con Robolectric, Aurora a sinistra e Prisma a destra, chiaro sopra e scuro sotto. Tutte le otto viste di Aurora risultano identiche pixel per pixel alla 0.7.29. Il contenuto sottostante è simulato. Le immagini personali sono escluse.

![Colori](VETRO-0.7.30-0.png)

![Fondo grigio con margini](VETRO-0.7.30-1.png)

![Superficie uniforme](VETRO-0.7.30-2.png)

![Gradiente](VETRO-0.7.30-3.png)

## Ripresa

Applicare la [patch](../patches/KeyAnt-0.7.30-da-0.7.29.patch) alla 0.7.29 pulita o eseguire `python tools/restore_0730.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `9d6aac11d37a0cc4853c2a3f95fcaa23b666d8cf`. Usare le [istruzioni di build](CONTINUITA-0.7.19.md), lo script gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses riportato nel rapporto. Firma esterna. Ripetere la verifica integrale del link diretto a ogni versione autorizzata.

Pacchetto it.keyant.keyboard 0.7.30 (157), 229331638 byte. SHA-256 `1cbf1ff7e4cffd67a7f6ad8d0484e1bde76384d5f862911557bb4a23b20e4472`. [Metadati e firma](../releases/KeyAnt-0.7.30.json). Permessi invariati.

## Consegna del 31 dicembre 2026

Il link HTTPS in apertura è stato scaricato per intero senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229331638 byte, SHA-256 identico alla build originale, firme v2 e v3 valide e certificato corrispondente alla 0.7.29, pacchetto e versione confermati, allineamento a 16 KB verificato.

Sull’emulatore Android 16 con il tema iniziale ho digitato «wifi» nella ricerca delle Impostazioni con quattro tocchi, aperto la tastiera sulla Home e verificato il passaggio da lettere a numeri tra nome e telefono in Contatti. Il test nel selettore dei temi si è interrotto per disconnessioni ADB. Il registro disponibile segnala un blocco di Google Play Services. Le prove visive di Prisma sono render Android locali. Restano da verificare installazione e resa sul Fold con le app reali, in particolare su immagini e con risparmio energetico.
