# KeyAnt 0.7.8 · 17 dicembre 2026

**[Scarica l’APK firmata](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.8/KeyAnt-0.7.8.apk)** · [Release v0.7.8](https://github.com/antonionovelli92/KeyAnt/releases/tag/v0.7.8)

Su Android aprire il file e scegliere **Aggiorna**. Se il browser della chat rimane su una pagina vuota, aprire il link in Chrome oppure scegliere `KeyAnt-0.7.8.apk` tra gli allegati della release.

Il pacchetto Android `it.keyant.keyboard` passa dalla versione 134 alla 135. L’APK usa la firma della 0.7.7. Installarla come aggiornamento conserva l’installazione esistente. Se Android segnala una firma incompatibile, fermarsi e verificare il certificato senza disinstallare KeyAnt.

## Vetro

In **Sfondo e trasparenza → Livello del fondo** scegliere **Glass · vetro sfocato**. Il livello si può provare su qualsiasi tema. Per l’aspetto chiaro o scuro del riferimento aprire **Temi → Stile Apple → iPhone · Vetro**. Il tema adotta il vetro anche con il materiale automatico. Una scelta esplicita di materiale o livello conserva la precedenza.

| Regolazione | Comportamento |
| --- | --- |
| Predefinito | Recupera le regolazioni salvate per le singole zone o il valore unificato. |
| Più solido | Mantiene il punto intermedio fra la regolazione salvata e il fondo opaco. |
| Solido | Opacità al 100%. |
| Glass | I nuovi valori iniziali sono 60% di opacità e 32 dp di sfocatura. La 0.7.7 partiva da 46% e 26 dp. I cursori già salvati restano al loro valore. |

Il fondo sotto i tasti ha un bordo illuminato, una lieve ombra interna e riflessi graduati. La tastiera ascolta i cambi di disponibilità della sfocatura tra finestre su Android 12 e successivi. In modalità divisa può richiederla anche con le due metà separate, purché il centro non sia impostato come apertura trasparente. Se la sfocatura non è disponibile il corpo della tastiera attenua il testo sottostante con una tinta più coprente. Al valore iniziale l’opacità effettiva sale a circa 83%. Il cursore memorizzato rimane al 60%.

La composizione finale dipende dal dispositivo e da quanto l’app disegna dietro la tastiera. Il rilievo simula il bordo di una lente. Non c’è ingrandimento o rifrazione reale dei pixel dell’altra app. Il renderer non acquisisce lo schermo. Lettere, icone e tasti restano a fuoco. **Disattiva trasparenze** prevale su tutti i livelli.

### Confronto a parità di scala

Viste Android renderizzate con Robolectric, su uno sfondo dimostrativo. La colonna sinistra usa il materiale trasparente al 46%, la destra il nuovo vetro. Il confronto non costituisce una misura della sfocatura sul Fold.

| Trasparente | Glass |
| --- | --- |
| ![Chiaro trasparente](visual-0.7.8/trasparente-chiaro.png) | ![Chiaro vetro](visual-0.7.8/vetro-chiaro.png) |
| ![Scuro trasparente](visual-0.7.8/trasparente-scuro.png) | ![Scuro vetro](visual-0.7.8/vetro-scuro.png) |

## Scrittura e gesti

- Una continuazione osservata almeno tre volte dopo le stesse due parole nell’app corrente ha precedenza su una più frequente a livello generale. Si usano i dati locali già disponibili. KeyAnt non identifica il destinatario delle chat. Restano attive le esclusioni per modalità riservata, password e campi senza apprendimento.
- Una correzione appresa autorizza solo la sostituzione scelta. Il controllo dello stile protegge anche le grafie personali già consolidate nella memoria locale.
- Con **Precisione del tocco** attiva, indirizzi, numeri, scorciatoie e frasi composte non spostano la scelta verso una lettera vicina. La geometria visibile non cambia. La zona centrale del tasto resta stabile. Le verifiche coprono anche i prefissi scaduti e i tasti funzione.
- Sulla barra di compilazione automatica il gesto verso gli strumenti parte dai lati. La fascia per lato è limitata a 44 dp e al 25% della larghezza. Almeno metà della barra rimane al gestore password anche nelle viste strette.
- Per Authenticator, OTP, Appunti, chiamate, eventi e promemoria sono state ripetute le prove di regressione. La logica di invio delle azioni resta invariata. Le prove usano dati di esempio e servizi simulati.

## Verifiche e limiti

[Rapporto per classe e metodo](TEST-0.7.8.json) · [Controlli del pacchetto e impronte](../releases/KeyAnt-0.7.8.json)

La release punta al commit `3c409d5`. Il download diretto senza autenticazione da PC con identificativo browser Android ha restituito HTTP 200 dopo il reindirizzamento, come allegato APK da 229.179.862 byte. L’impronta SHA-256 coincide con quella del file locale. Sul file scaricato sono stati verificati il pacchetto, il certificato della 0.7.7, le firme v2 e v3 e l’allineamento a 16 KB. L’installazione sul telefono resta da confermare.

La suite selezionata ha superato **478 test in 52 classi** senza errori o esclusioni. Include i 455 metodi della selezione precedente. I test su Windows usano percorsi Android per gli asset, una cartella temporanea breve per SQLite e nuove connessioni per i test sugli Appunti che condividevano riferimenti scaduti. Un test storico verifica ora sia la precedenza della trasparenza unificata sia il ritorno alle regolazioni del tema.

Sullo smartphone restano da verificare la resa del vetro in un browser con contenuto retrostante, la transizione al risparmio energetico, l’uso in modalità divisa con e senza centro libero e la fluidità durante la digitazione. Provare una copia recente, un OTP fittizio, il ritorno al gestore password e uno swipe vicino al bordo. Per calendario e chiamate controllare l’anteprima e annullare prima della conferma. Nessuna prova diretta con credenziali reali o con un gestore password specifico.

## Riprendere lo sviluppo

### Proposta da provare per la lente

La 0.7.8 usa `KeyboardBackdrop` e `Lens708`. Per una prova successiva mantenere la [sfocatura tra finestre](https://source.android.com/docs/core/display/window-blurs) per i contenuti dietro la tastiera. Android compone [superfici distinte](https://source.android.com/docs/core/graphics/surfaceflinger-windowmanager). La richiesta di sfocatura non fornisce a KeyAnt i pixel di un’altra finestra.

Su Android 13 e successivi provare un [effetto grafico AGSL](https://developer.android.com/reference/android/graphics/RenderEffect#createRuntimeShaderEffect(android.graphics.RuntimeShader,%20java.lang.String)) solo sul fondo disegnato da KeyAnt, per esempio l’immagine di `ThemeBackdrop`. Confrontare su una griglia uno zoom centrale di 1,04× con il fondo originale, curvando le linee negli ultimi 12 dp. Tenere fermi lettere, aree di tocco e barra di compilazione. Per i temi senza immagine provare un riflesso mobile sul bordo. Evitare la cattura dello schermo. Questi parametri sono ipotesi per un prototipo e non cambiano la 0.7.8.

### Sorgenti e firma

La base è [main alla 0.7.7](https://github.com/antonionovelli92/KeyAnt/commit/77c7cf3235aa664723384c95d417a3264b846670). Il repository contiene i cambiamenti incrementali. GitHub Releases ospita l’APK. La chiave privata resta esclusa da entrambi.

1. Partendo dai sorgenti completi 0.7.7 puliti, applicare una volta la [patch 0.7.8](../patches/KeyAnt-0.7.8-da-0.7.7.patch) con `git apply`. Per le patch usare terminatori LF.
2. In alternativa, dalla radice di questo repository, scaricare [i sorgenti completi della 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Eseguire `python tools/restore_0708.py KeyAnt-0.6.97-sorgenti.zip ricostruzione`. La directory di arrivo deve essere nuova. Lo script controlla l’archivio e le impronte degli alberi 0.7.7 e 0.7.8. La sottocartella si chiama ancora `KeyAnt-0.6.97` perché conserva il nome dell’archivio di partenza.
3. Per la build con binari precompilati, estrarre dalla [APK 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97.apk) i due file `lib/<abi>/libjni_latinime.so` in `native/<abi>/` accanto alla cartella sorgenti. Verificare prima i [checksum della release](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/SHA256SUMS.txt). Le ABI sono arm64-v8a e x86_64. Le librerie AI sono già nei sorgenti. Il runtime vocale viene scaricato con controllo SHA-256.

Usare JDK 21, Gradle 8.14, SDK e Build Tools 36. Impostare ANDROID_HOME e, solo per la build firmata, KEYANT_KEYSTORE e le relative variabili di firma nell’ambiente privato. Verificare sempre il certificato finale prima della consegna. Per questa consegna la firma è stata applicata con apksigner dopo la compilazione.

```bash
python tools/fetch-parakeet-runtime.py
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0708.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e, in caso di percorsi lunghi, indicare una directory temporanea breve con `-PkeyantTestTmp`. Per tornare ai sorgenti 0.7.7 verificare prima `git apply -R --check` e poi applicare la patch inversa su una copia pulita. Dopo l’installazione della 135, un ripristino distribuito come aggiornamento richiede un versionCode superiore e la stessa firma.
