# KeyAnt 0.7.18

**[Scarica KeyAnt 0.7.18 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.18/KeyAnt-0.7.18.apk)**

Aggiornamento Android con la firma della 0.7.17. Installa sopra la versione precedente per mantenere le impostazioni.

- **iOS Liquid Glass** in Stile Apple, con modalità chiara e scura. La visibilità del vetro dipende dalla sfocatura che il dispositivo offre e da ciò che l’app aperta disegna sotto la tastiera.
- **Prova il vetro sulla tastiera reale** apre un campo con fasce colorate, cerchi e righe nitide. Il confronto si fa direttamente sul telefono.
- **Cinque profili RGB** aggiungono alone, contorno, luce dietro le lettere, luce attraverso i tasti e fondo luminoso. Si combinano con gli effetti di movimento.
- **Filo** aggiunge alla barra delle icone un tratto sottile e arrotondato. Il Maker e i selettori includono le anteprime.

## Prova del vetro

1. In Aspetto e temi apri **Stile Apple** e scegli **iOS Liquid Glass**. Il tema iOS 26 resta separato. Con il nuovo tema puoi usare Predefinito del tema o Liquid Glass. Se usavi un livello fisso come Solido o Standard, quella scelta resta prioritaria.
2. In **Trasparenze → Livello del fondo** puoi selezionare **iOS Liquid Glass** anche con altri temi. Questo livello estende il materiale alla base e attenua la superficie dei tasti. Conserva forma, scritte e comandi di ciascun tema. Per tornare indietro seleziona il livello precedente. I cursori del Liquid Glass classico restano indipendenti.
3. Il nuovo profilo parte dal 36% di opacità del fondo e da 11 dp di sfocatura richiesta. Il valore iniziale sui tasti è 42%. La variante chiara aggiunge 16 punti per il contrasto, con limite al 100%. Invio e risposta al tocco sono più coprenti. Sui temi con materiale proprio l’opacità regola la copertura del materiale esistente.
4. Tocca **Prova il vetro sulla tastiera reale** con KeyAnt attiva in modalità standard. Il campo apre il metodo di inserimento selezionato sul telefono. Le righe di riferimento sono disegnate nitide dietro la tastiera. Confronta la parte sopra e quella sotto i tasti. Una vera sfocatura diffonde i bordi fini, mantenendo distinguibili le fasce di colore. Righe ben definite ma sbiadite indicano solo trasparenza. Il campo di prova lascia il testo sul dispositivo, disabilita il salvataggio dello stato del campo e richiede di evitare l’apprendimento personalizzato. Usare testo di prova.
5. Confronta anche telefono aperto e chiuso, modalità chiara e scura, barra normale, pillola e prima lettera. Verifica che il contenuto sopra la tastiera resti nitido. Per disattivare temporaneamente le trasparenze usa il controllo generale.

La [sfocatura tra finestre di Android](https://source.android.com/docs/core/display/window-blurs) può essere indisponibile o sospesa. Se manca, resta il percorso One UI quando accessibile e abilitato. Una richiesta accettata da Samsung non dimostra che l’effetto sia visibile. Su un fondo uniforme non ci sono dettagli da diffondere. La tastiera mobile, la divisione con centro aperto e i risparmi energetici possono escludere la sfocatura. Il nuovo profilo alza l’opacità per conservare la leggibilità se nessun percorso è disponibile. Nessuna cattura dello schermo, lente disegnata o rifrazione dei pixel di altre app. L’anteprima del catalogo usa contenuto dimostrativo. La prova con il campo reale è separata.

Il codice gestisce anche il caso in cui [DecorView di Android](https://github.com/aosp-mirror/platform_frameworks_base/blob/master/core/java/com/android/internal/policy/DecorView.java) restituisce lo sfondo originale. Riconosce il contenitore di due livelli tramite il callback pubblico e limita il ritaglio al livello di sfocatura della tastiera. Lascia invariate le dimensioni della finestra e dei bersagli tattili.

## Luci e icone

In **Luci ed effetti → RGB** attiva la retroilluminazione e apri **Profilo della luce sotto il tasto**. Confronta le miniature. Il banco luci permette il tocco sul tema attivo. Il profilo determina la zona illuminata, l’effetto determina quando si accende. Per esempio, combina **Tasti vicini** con **Alone dietro i tasti**. Per isolare la forma, scegli una luce fissa. Il Maker può ereditare il profilo oppure memorizzarne uno nella bozza.

In **Barra delle icone → Tema delle icone → Essenziali** scegli **Filo**. Il disegno è disponibile anche come variante **Filo** nei dettagli delle icone e nel Maker. Per vedere lo stile di base con un disegno personale già impostato, rimetti **Quello dello stile**. I comandi conservano azioni e dimensioni di tocco. I simboli sono disegni vettoriali di KeyAnt ispirati al [riferimento pubblico di One4Keys](https://x.com/vukandric/status/2137681417480057186). I caratteri del testo digitato restano invariati.

## Confronti grafici

![Confronto fra iOS 26 a sinistra e iOS Liquid Glass a destra, scuro e chiaro](glass718-chart.png)

A sinistra iOS 26, a destra iOS Liquid Glass. La prima riga usa la modalità scura, la seconda quella chiara. La disposizione è quella del motore Android di KeyAnt a 400 × 220. Il confronto isola i tasti e la tinta mantenendo uguale la sfocatura di un fondale sintetico. La resa delle app sul telefono dipende dal sistema.

![Sei posizioni della luce e simboli Filo](lights718.png)

Dall’alto in basso, per righe, linea e alone, contorno e luce dietro le lettere, luce interna e fondo luminoso. In basso alcuni comandi di Filo. I render usano la grafica generata dai test.

## Spunti per le altre interfacce

I [gradienti di vetro](https://x.com/areeshhaa/status/2137552043342701037) suggeriscono di riservare le trame più fitte alle aree senza testo. Nella [raccolta di interazioni](https://x.com/halfxai/status/2137719526162858209) si distinguono una lente che segue il gesto, pulsanti che mantengono larghezza durante la conferma e numeri che cambiano senza spostare il simbolo. Il [confronto dei sistemi grafici](https://x.com/JamesDa55049936/status/2137617078802915498) mostra perché conviene documentare la spaziatura per ogni prodotto. Per il movimento di raccolte e anteprime sono utili il [montaggio dei componenti](https://x.com/Ethanm876/status/2137610945191125030) e la [galleria di microinterazioni](https://x.com/alexpursue/status/2137579607578878154). Possibili riferimenti Android sono [Backdrop](https://github.com/Kyant0/AndroidLiquidGlass) e [Haze](https://github.com/chrisbanes/haze) su contenuti propri, insieme a [Macrobenchmark](https://developer.android.com/topic/performance/benchmarking/macrobenchmark-metrics) per misurare la fluidità. Nessuna nuova libreria grafica è stata aggiunta in questa versione.

## Prove e limiti

- Suite per la versione Android simulata con Robolectric, 729 metodi in 84 classi. [Dettaglio](TEST-0.7.18.json). La prima esecuzione ha segnalato due conteggi fissi del catalogo. Con un tema in più il totale sale a 384 e il gruppo verificato passa a 16. Aggiornati i conteggi e aggiunto il controllo di unicità. Ripetute le due classi interessate e KeyAnt718Test sullo stesso codice applicativo. Inclusi automatismi, suggerimenti, inserimento, appunti, OTP, Maker, barra, geometria e controlli di trasparenza.
- Stress711 ha completato 18.048 verifiche su date e preparazione del testo. Le prove misurano il comportamento logico, senza invii o accessi ad account.
- Verificati rendering chiaro e scuro su fondale di prova, distinzione dei profili di luce, stato dei tasti e ritaglio del vetro. Il compositore di One UI, la fluidità sul dispositivo e la corrispondenza visiva esatta con la fotografia restano da verificare su hardware reale.
- Cinque prove supplementari con [GlassMakerDeviceTest](../tools/GlassMakerDeviceTest.java), esterne al conteggio della suite. Verificano il disegno delle righe, le opacità su quattro temi e quattro larghezze di tasto, le luci del Maker su tre basi, il confronto visivo e l’apertura del campo. Per ripeterle copiare il file in `app/src/test/java/helium314/keyboard/keyforma` dopo la ricostruzione e passare `-PkeyantTestClasses=GlassMakerDeviceTest` alla procedura di test. Anche queste sono prove in simulazione.
- Ricostruzione dalla base pubblica con verifica dell’albero. APK con 552 risorse dati e 16 librerie native, controlli di integrità, allineamento e firma.

## Consegna

Pacchetto it.keyant.keyboard, versione 0.7.18, codice 145. SHA-256 dell’APK 1848f98f92e82016588d67b34be5048336ad9e319781db24f2f93a9355c087f7. Certificato SHA-256 bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4. [Scheda di integrità](../releases/KeyAnt-0.7.18.json).

Per ogni futura pubblicazione chiedere l’autorizzazione specifica. Usare il link HTTPS diretto al file APK firmato sulla release pubblica della versione e ripetere i controlli anonimi sul file completo.


## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.17, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.18-da-0.7.17.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0718.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.18 è `c67da2a75889b728f79e0d0a55f52f1e50531b44`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0718.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 145.
