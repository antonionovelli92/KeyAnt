# KeyAnt 0.7.13

**[Scarica KeyAnt 0.7.13 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.13/KeyAnt-0.7.13.apk)**

Scegli **Aggiorna**. L’APK usa la firma della 0.7.12. Mantieni l’app installata per conservare i dati di Info.

- In **Gesti e strumenti → Info** il nuovo occhio animato mostra o nasconde il contenuto accanto al cursore.
- **⋯ → Info** apre le sole voci pronte da copiare, in una scheda più piccola sopra la barra. Per modificarle puoi dire ad ANT «Aprimi le impostazioni della pillola Info».
- **Appunti** adatta le righe allo spazio delle celle. La griglia mostra gli indirizzi email semplici salvo le eccezioni di privacy descritte nella guida.

[Guida e verifiche](docs/CONTINUITA-0.7.13.md) · [622 test](docs/TEST-0.7.13.json) · [Firma e integrità](releases/KeyAnt-0.7.13.json) · [Patch dalla 0.7.12](patches/KeyAnt-0.7.13-da-0.7.12.patch)

## Uso e riservatezza

La versione 0.7.12 è stata provata sul Fold. Il riscontro riguardava la difficoltà a rivelare il valore mentre si scrive, la sovrapposizione della scheda alla barra e il taglio dell’ultima riga nella griglia piccola. La 0.7.13 (codice 140, pacchetto `it.keyant.keyboard`) mantiene l’archivio cifrato di Info e il fondo della tastiera. La trasparenza resta regolabile in **Sfondo e trasparenza**.

Nel campo Contenuto, le voci vuote partono visibili. Un valore già salvato si apre nascosto. Il pulsante accanto al campo resta raggiungibile durante l’inserimento, conserva la selezione e rispetta la durata delle animazioni di sistema. Restano attive le protezioni della finestra di modifica e le indicazioni contro apprendimento e riempimento automatico.

La scheda di copia non ha più l’intestazione con la matita. Le righe compilate conservano l’ordine impostato, mostrano icona e nome e si riducono progressivamente ai bordi durante lo scorrimento. Se manca qualunque valore, il comando di configurazione porta alle impostazioni. Tocca una voce compilata per copiare e chiudere oppure tocca fuori per chiudere senza copiare. ANT può aprire la gestione anche con «pillola Info» o «apri la scheda Info». Non occorre comunicare valori all’assistente.

Le copie da Info conservano la marcatura sensibile di Android. Il salvataggio in cronologia segue le preferenze per copie sensibili e le regole della modalità privata. La pillola di incolla resta discreta. Solo nella griglia locale un indirizzo email semplice, anche con numeri, può comparire in chiaro come anteprima. Le maschere già memorizzate, il contesto password e le copie marcate sensibili da altre app restano protetti. L’occhio sulla singola cella consente di cambiare la propria scelta. Il testo da incollare rimane intero anche se l’anteprima è abbreviata.

## Verifiche e ripresa

La suite selezionata ha superato 622 test in 72 classi, compresi i metodi della suite precedente con aspettative aggiornate per l’interfaccia senza intestazione. Stress711 ha superato altri 18.048 confronti. Prove con dati sintetici e Android simulato. Sul Fold verificare a telefono chiuso e aperto la distanza dalla barra, lo scorrimento con più di quattro voci, il campo con la tastiera alzata, la copia e l’ultima riga delle email in griglia piccola.

Usare il link diretto HTTPS qui sopra. Scaricare il file intero senza login né cookie, seguire i reindirizzamenti HTTPS, controllare HTTP 200, dimensione e SHA-256, verificare pacchetto, versione e firma rispetto alla 0.7.12. Verificare a parte l’installazione sul dispositivo.

Il 23 dicembre 2026 la release v0.7.13 è stata pubblicata sul commit 29919f1adef502a2883e6e557da8a83f33500a24 e contrassegnata come ultima versione stabile. Il download integrale dal link HTTPS indicato sopra in una nuova sessione Chrome in incognito, senza login né cookie preesistenti, ha restituito 229.229.014 byte. Dimensione e SHA-256 coincidono con l’originale firmato e con i metadati di GitHub. Sulla copia scaricata sono stati verificati pacchetto, versione, allineamento e firme v2 e v3 con lo stesso certificato della 0.7.12. Chrome non ha mostrato il codice HTTP finale e i singoli reindirizzamenti. La verifica separata con curl si è fermata alla risoluzione DNS di github.com. La prova della 0.7.13 sul Fold resta da fare.

**SHA-256 APK** `e018530d3164005384c5a86f78e48db798b43f5aee2692be3e3f7332f1939ede`

**SHA-256 certificato** `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.12, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.13-da-0.7.12.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0713.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.13 è `6bf8d3c80165d566c3e161f01d57efa5c79cc2ce`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0713.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 140.
