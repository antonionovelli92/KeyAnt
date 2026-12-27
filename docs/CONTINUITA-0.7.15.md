# KeyAnt 0.7.15

**[Scarica KeyAnt 0.7.15 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.15/KeyAnt-0.7.15.apk)**

Scegli **Aggiorna** sul telefono. La firma coincide con quella della 0.7.14.

- **Barra**. La stessa copia conserva la pillola visibile quando il campo si ricollega. Lo swipe si conclude in base alla distanza rimasta. Le parole identiche mantengono la posizione.
- **Appunti**. La pillola e Ctrl+V danno precedenza al testo se una copia e uno screenshot importato hanno lo stesso orario. Nel campo di riscatto PlayStation riconosciuto entrambi eliminano i separatori del codice.
- **Stile Apple**. Cinque temi sono nascosti nella raccolta. Per ripristinarli attiva **Mostra i 5 temi Apple precedenti**. iOS 26, iPhone · Liquid fumé, il tema attivo e i preferiti restano disponibili.

## Barra e scrittura

Il precedente ingresso ripartiva da trasparenza completa a ogni nuovo aggancio della pillola. Un campo può riaprire la connessione durante una registrazione esterna. Ora l'animazione iniziale viene eseguita una volta e la nuova connessione conserva un gestore del tocco aggiornato. L'identità visiva aggiunge solo categoria e orario in memoria. I controlli sul campo e sui dati restano attivi e una pillola in uscita ignora il tocco.

Gli swipe si assestano senza rimbalzo in base a distanza, velocità e profilo. Le transizioni di appunti e azioni rapide sono più brevi. Il risparmio di lavoro sui suggerimenti riguarda le righe identiche. Il tocco usa comunque l'ultimo risultato. Se un risultato di digitazione arriva per un prefisso già superato, la barra conserva le proposte valide per il testo attuale oppure mostra la forma digitata. Sono esclusi completamenti dell'app, gesti e selezioni. Nessuna modifica alle soglie di correzione, alle aree di tocco o alla vibrazione.

## Copia e screenshot

Android può copiare un'immagine negli appunti oppure salvare lo screenshot solo in galleria. Nel secondo caso serve che KeyAnt possa importarlo. Uno screenshot importato più recente può essere offerto anche se l'ultima copia di sistema è testo. La durata della pillola multimediale è regolabile, con 60 minuti come valore iniziale. Il testo ha una finestra di tre minuti per la proposta automatica. Ctrl+V resta un comando esplicito, quindi può funzionare anche quando la pillola non è più visibile.

Una pillola multimediale ricontrolla la disponibilità e l'orario prima di consegnare l'immagine. Se cambia la copia, una vecchia anteprima non deve inserire il contenuto precedente. Il destinatario deve supportare l'immagine. Nei campi di testo semplice usare un'app compatibile o Condividi. I codici di riscatto da 12 caratteri vengono adattati solo in un campo riconosciuto. La copia originale resta invariata.

## Temi

Il filtro riguarda Perla calda, Liquid · Cristallo, Liquid · Ghiaccio, Liquid · Fumé e Aqua · Vetro piatto. Non elimina definizioni, personalizzazioni o preferiti. Si può cercare direttamente un tema nascosto.

## Verifiche

- [Rapporto](TEST-0.7.15.json) con 648 metodi in 75 classi, compresi tutti i 632 metodi della selezione precedente. Zero errori, fallimenti o esclusioni nella selezione eseguita.
- Verificati 32 cambi di connessione, 100 risposte identiche consecutive, variazioni del prefisso, cambi di direzione, gesti in entrambe le direzioni, richieste di incolla, protezioni e ripristino dei temi.
- [Stress711](../tools/Stress711.java) ha superato 5.760 controlli di calendario e 12.288 controlli di preparazione del testo per la traduzione. Nessuna richiesta a un traduttore remoto.
- [Manifesto](../releases/KeyAnt-0.7.15.json) per `it.keyant.keyboard` versione 142, 229237206 byte. SHA-256 `f255260e889c2f0dc92ecd42dab8c63964fcfaa47b8672d259c0813aca52d04a`. Firme v2 e v3, certificato della 0.7.14, allineamento 16 KB, verifica dello ZIP e ricostruzione dalla base controllati.

La prova dei PNG in Windows usa un adattamento solo nel codice dei test. Robolectric restituisce percorsi con barre inverse e AndroidX 1.16 confronta la directory con una barra normale. Il test adatta il separatore finale dei file di esempio. AndroidX verifica l'autorità e le directory configurate e genera gli URI. Il destinatario è simulato. Il confronto con la 0.7.14 ha trovato 40 file PNG identici nei campioni di pillole, barra e tema iOS 26, con verifica visiva di un sottoinsieme. I fotogrammi statici non misurano il tempo di risposta.

## Prove sul Fold ancora da eseguire

Ambiente Android simulato con Robolectric. La registrazione reale in ChatGPT, la latenza su One UI e il riscatto nell'app PlayStation restano da verificare. Durante un vocale tenere visibile una copia di prova, poi sostituirla e controllare che solo la nuova pillola entri. Provare gli swipe rapidi e interrotti su entrambi i display. Confrontare Ctrl+V e tocco in una chat che accetta immagini. Provare anche un campo solo testo, un codice fittizio a gruppi senza confermarlo e una nuova copia dopo lo screenshot.

## Consegna verificata

Il 27 dicembre 2026 la release stabile v0.7.15 è stata pubblicata sul commit `ec8d75a6badb7f5660717fb138900a99ff22b881`. Il link HTTPS in apertura è quello diretto e specifico di GitHub Releases. Verifica completa con curl senza configurazione personale, cookie o login, seguendo solo redirect HTTPS. Un reindirizzamento, HTTP 200 finale e 229.237.206 byte ricevuti. SHA-256 identico alla build firmata e all'impronta di GitHub. Sulla copia scaricata sono stati verificati pacchetto, versione, firme v2 e v3, certificato della 0.7.14 e allineamento a 16 KB. Per le prossime consegne ripetere questi controlli sul link pubblico della nuova versione. L'installazione sul dispositivo resta da confermare.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.14, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.15-da-0.7.14.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0715.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.15 è `df8ceecb4a6327a46b6ff0d9b5dd7dd12c8dd3c4`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0715.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 142.
