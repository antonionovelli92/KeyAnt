# KeyAnt 0.7.16

**[Scarica KeyAnt 0.7.16 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.16/KeyAnt-0.7.16.apk)**

Aggiornamento Android con la firma della 0.7.15. Installa sopra la versione precedente per mantenere le impostazioni.

- **Correggi una parola già scritta.** Selezionala con un doppio tocco e scegli una proposta nella barra. Viene sostituita solo quella parola.
- **Samsung → One UI** aggiunge tasti più squadrati in chiaro e scuro. I temi più vivaci di Stile Apple si trovano in **Vetri colorati**.
- **Incolla video** compare quando il campo accetta il formato. Negli altri casi rimane **Condividi video**.

## Scelte e impostazioni

**Suggerimenti sulla parola selezionata** è attivo inizialmente. È l’app in cui si scrive a gestire il doppio tocco. Quando comunica una selezione singola alla tastiera, KeyAnt usa il dizionario, le correzioni apprese e il contesto vicino per proporre fino a tre alternative. Il comando per chiudere la barra lascia il testo intatto. Dopo il tocco su un suggerimento vengono ricontrollati campo, connessione, testo e contesto. Spazi inclusi nella selezione, maiuscola iniziale e punteggiatura circostante vengono conservati.

La funzione si limita alle singole parole da 2 a 40 lettere, anche con apostrofi. Non compare in incognito, nei campi riconosciuti come password, OTP o riscatto, quando l’editor disabilita i suggerimenti o se non è disponibile il testo selezionato. Nessun servizio di rete aggiunto.

**Samsung → One UI** riprende la geometria e il contrasto tra lettere e comandi osservati nel [filmato della tastiera su Galaxy Z Fold8](https://www.youtube.com/watch?v=1KHyUOResIY). La variante scura è un adattamento coordinato. La forma è disponibile anche nel Maker. Layout, riga numerica, suono, vibrazione e RGB restano personalizzabili. La riclassificazione dei vetri conserva gli identificativi, inclusi quelli salvati nei preferiti. iOS 26 resta in Stile Apple.

**Incolla video nelle app compatibili** è attivo inizialmente e si può disattivare per usare sempre la condivisione. Al tocco KeyAnt verifica il formato dichiarato dal campo e concede l’accesso in lettura al contenuto con [commitContent di Android](https://developer.android.com/develop/ui/views/touch-and-input/image-keyboard). Se l’app rifiuta il video si apre il selettore di condivisione. Se l’esito è incerto, controllare la chat prima di riprovare dagli appunti. KeyAnt evita un secondo trasferimento automatico. Il comportamento può variare anche fra campi della stessa app.

## Verifiche e limiti

- [Suite di release](TEST-0.7.16.json) con 665 test in 76 classi, nessun errore, fallimento o test saltato. Le 17 nuove prove coprono anche il cambio di campo, lo spostamento della selezione e l’inserimento di MP4 e WebM con destinatari simulati.
- Scrittura veloce su One UI con effetti attivi, lettere ripetute e intervalli simulati da 13 a 69 ms. In quattro larghezze e due configurazioni, 2.688 tocchi al centro dei tasti hanno prodotto la sequenza attesa. La prova verifica la consegna dei caratteri. Non misura i fotogrammi al secondo, la latenza reale sul Fold o la precisione delle dita.
- Altri 18.048 controlli sintetici con Stress711, di cui 5.760 sulle date e 12.288 sulla preparazione del testo per la traduzione. Zero fallimenti. Controllo visivo delle anteprime chiare e scure, RGB e barra delle correzioni. Ricostruzione verificata dalla base con tutta la catena di patch.
- Le prove di regressione includono appunti, OTP, automatismi e suggerimenti con dati sintetici. Nessun invio a contatti o ricezione di SMS reali. Sul telefono restano da verificare la selezione in ChatGPT, la fluidità con effetti attivi e i formati video accettati nelle chat di WhatsApp e ChatGPT, sia a Fold aperto sia chiuso.

Pacchetto `it.keyant.keyboard`, versionCode 143. [Impronte e integrità](../releases/KeyAnt-0.7.16.json). La pubblicazione esclude allegati personali, statistiche dell’utente e chiavi.

## Pubblicazione e download verificato

Il 27 dicembre 2026 la release pubblica v0.7.16 è stata pubblicata dal commit `868a31c977fcf068969f66cf60f4d2de77455e13`. Il collegamento diretto in testa a questa pagina è quello da consegnare sul telefono. Scaricato integralmente con curl senza account o cookie, ha restituito HTTP 200 dopo un redirect HTTPS. Tutti i 229.241.302 byte e lo SHA-256 coincidono con l’APK originale. Sulla copia ricevuta sono stati verificati il pacchetto, la versione, l’allineamento e le firme v2 e v3. Il certificato è identico a quello della 0.7.15. Installazione sul dispositivo da confermare.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.15, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.16-da-0.7.15.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0716.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.16 è `8ef5fc348067a94b9a1340a3332c62a464a8fb19`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0716.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 143.
