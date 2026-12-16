# KeyAnt 0.7.7 • 16 dicembre 2026

Il pacchetto Android `it.keyant.keyboard` passa da 133 a 134. La firma coincide con quella della 0.7.6. Per conservare le regolazioni, installare l'APK come aggiornamento dell'app esistente. Se Android segnala una firma incompatibile, fermarsi e controllare la provenienza dell'app installata.

## Cosa provare

1. **Sfondo e trasparenza → Livello del fondo**. «Predefinito · le mie regolazioni» usa i valori già memorizzati. «Più solido» porta ogni zona a metà strada fra il valore salvato e il 100% di opacità. «Solido» rende opaco il fondo. «Glass · vetro sfocato» parte da 46% e 26 dp e offre due cursori. I livelli lasciano invariato il materiale dei tasti. «Disattiva trasparenze» ha precedenza su tutti i livelli. Il comando «Torna alle mie regolazioni» recupera le proprie scelte.
2. **Temi → Stile Apple → iPhone · Vetro**. Provare le varianti con tasti bianchi e antracite, la barra coordinata e le sole icone. Il tema precedente «iOS · Coordinata» resta disponibile. Il nuovo stile è un'interpretazione del riferimento visibile nel video.
3. **Appunti**. Con barra e gesto attivi, scorrere in orizzontale sulla pillola di una copia, di Authenticator o dei codici ricevuti. Si aprono gli strumenti con Appunti. Il tocco breve mantiene la sua funzione. Con la compilazione automatica di Android partire dalla fascia laterale di 44 dp, perché al centro scorrono le proposte del gestore. Se è impostato il gesto con pressione, tenere il dito fermo per un istante prima dello scorrimento.
4. **Riscatto di codici**. Usare un codice fittizio, come ABCD-TEST-1234, in un campo di riscatto. I campi identificabili come buono, voucher o codice promozionale vengono esclusi dai suggerimenti di login e OTP. La classificazione usa le etichette fornite dall'app, che possono mancare. Nella stessa app i campi di verifica e password restano distinti.
5. **Ant**. Provare «Aprimi le impostazioni della vibrazione», quindi «Attivala». Il primo comando apre la pagina e il secondo cambia lo stato. «Imposta trasparenza Glass» e «Ripristina fondo predefinito» permettono di provare il vetro e recuperare le proprie regolazioni. Il riconoscimento locale tollera alcuni refusi e usa il contesto recente.
6. **Maker**. Dopo la richiesta di una tastiera a tema, provare «Carina, però i tasti tondi», «Aggiungi RGB viola» e «Con trasparenza al 35%». Verificare che restino i colori della bozza e che il fondo passi al 65% di opacità.
7. **Azioni contestuali**. «Chiama Luca» suggerisce una chiamata. «Chiama Luca domani alle 18» suggerisce un promemoria. La proposta richiede l'intervento dell'utente.

## Verifiche

La selezione di [test](TEST-0.7.7.json) comprende 455 metodi in 51 classi. Tutti superati in una sola esecuzione, zero errori e zero esclusioni nella selezione. Il test degli interruttori di Ant comprende 1.360 varianti di comando. Una prova sulle tastiere simula 1.248 tocchi distribuiti fra quattro temi a due larghezze con layout unito e diviso. Queste varianti interne non si sommano al conteggio dei metodi. La selezione include gesti sulla barra Android, annullamento, cambio campo, protezioni OTP, trasparenze, temi, comandi contestuali, correzioni e regressioni delle versioni precedenti.

Nell'archivio privato la cartella `anteprime` contiene quattordici immagini prodotte con le viste Android in Robolectric. Le sei immagini 692 mostrano il tema scuro in modalità standard e divisa con riga numerica, lettere e simboli. I due file 691 mostrano il tema a dimensioni maggiori. Nei file 693, false indica il chiaro e true lo scuro. I file ref91_duo mostrano il tema di confronto. Queste prove non misurano gli FPS sul Fold, la sfocatura di sistema o le etichette fornite da una sessione PlayStation reale. In assenza della sfocatura fra finestre può rimanere la sola trasparenza. Il comportamento nei campi senza descrizione va controllato sul telefono.

[Verifica APK](../releases/KeyAnt-0.7.7.json) con apksigner, allineamento ZIP a 16 KB, integrità e controllo dei metadati. I 552 asset di contenuto e le 16 librerie native corrispondono alla 0.7.6. Il confronto esclude i profili DEX generati.

- SHA-256 APK `eeed450d563ea090db718bcf36339648c3bfd565d75a4567c10e9fb7f3c27569`
- SHA-256 certificato `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`
- SHA-256 patch `1b6e3609164f8778bdb3cc284ad293a1988b993e63d9522e4ff6dadbedb7f017`
- Albero Git 0.7.6 `b67b3f8d6b93e35bfc66ca67f68b2ef4b2993f85`
- Albero Git 0.7.7 `611acfcb69e52da20f80a80f50c094c2d86fb4ce`

## Riprendere lo sviluppo

La cartella `KeyAnt/` dell'archivio privato contiene i sorgenti già aggiornati. Partendo invece dall'albero pulito 0.7.6, applicare una volta la [patch](../patches/KeyAnt-0.7.7-da-0.7.6.patch) con `git apply`. L'applicazione e la rimozione sono state verificate in un indice separato confrontando entrambi gli alberi Git.

Ambiente usato per la build Android ARM64 e x86_64 con SDK minimo 26 e target 35. Servono JDK 21, Gradle 8.14, Android SDK 36 e Build Tools 36. Impostare ANDROID_HOME e il percorso esterno KEYANT_KEYSTORE con le credenziali della firma originale. La chiave privata resta fuori dall'archivio. I binari JNI invariati della 0.7.6 sono in `native/` a fianco della cartella dei sorgenti. Il primo comando Python scarica la dipendenza vocale con controllo SHA-256. Le dipendenze Gradle richiedono rete o cache locale.

```bash
cd KeyAnt
python3 tools/fetch-parakeet-runtime.py
opts=(--no-daemon --max-workers=3 -Dorg.gradle.jvmargs=-Xmx3400m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
gradle "${opts[@]}" -I gradle/keyant-0707.gradle :app:testReleaseUnitTest
gradle "${opts[@]}" :app:assembleDebugNoMinify
```

## Ripristinare il comportamento 0.7.6

Lavorare su una copia pulita dei sorgenti 0.7.7. Dalla cartella KeyAnt eseguire i due comandi in ordine. Il primo controlla l'applicabilità della patch inversa.

```bash
git apply --check -R ../patches/KeyAnt-0.7.7-da-0.7.6.patch
git apply -R ../patches/KeyAnt-0.7.7-da-0.7.6.patch
```

Per aggiornare un telefono che ha già la 134, assegnare alla versione recuperata un versionCode superiore a quello installato, ad esempio 135. Ripetere i test usando `gradle/keyant-0706.gradle`, compilare con la stessa chiave, verificare il certificato e installare come aggiornamento. La vecchia APK 133 può essere rifiutata da Android. Disinstallare l'app rischia di cancellare i dati locali.
