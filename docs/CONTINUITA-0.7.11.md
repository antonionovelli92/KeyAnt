# KeyAnt 0.7.11 · 23 dicembre 2026

[APK firmato per Android](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.11/KeyAnt-0.7.11.apk) · [File di verifica](../releases/KeyAnt-0.7.11.json) · [Versione precedente](CONTINUITA-0.7.10.md)

La prova sul Fold riguarda la 0.7.10. La 0.7.11 ha codice 138 e pacchetto `it.keyant.keyboard`. Si installa come aggiornamento. Conserva la versione precedente sul telefono fino all’apertura dell’APK e scegli **Aggiorna**.

**SHA-256 dell’APK** `2af783ecbeeeea727c9f516bd75ab8e17efd77b0c52bbf620d97218a6b666cd9`

**SHA-256 del certificato** `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`

## Fondo e pillole

Nelle registrazioni della 0.7.10 il fondo cambia mentre la barra passa dalla pillola multimediale ai suggerimenti di scrittura. La sequenza è visibile, la causa interna a One UI resta da confermare.

La 0.7.11 separa la vista sulla quale Samsung può applicare la sfocatura dal fondo che KeyAnt ridisegna durante il cambio di barra. La vista segue le dimensioni della tastiera e non riceve tocchi. Android ha la precedenza. Su Samsung puoi togliere **Sfocatura One UI** in **Sfondo e trasparenza → Livello del fondo → Liquid Glass**. Questo comando esclude il percorso Samsung aggiuntivo. Per escludere entrambe le sfocature scegli un livello fisso su un tema normale.

La [sfocatura tra finestre di Android](https://source.android.com/docs/core/display/window-blurs) dipende dal dispositivo e può essere sospesa, per esempio durante il risparmio energetico. Anche l’app deve disegnare qualcosa sotto la tastiera. In assenza di supporto rimane la diffusione locale dei colori dei tasti. Nessuna cattura dello schermo per simulare il vetro e nessuno zoom sui pixel delle altre app.

Standard copre il 64% del fondo, Quasi solido l’85% e Solido il 100%. Personalizzato conserva i valori salvati. Per una pillola chiara su sfondo chiaro l’ombra è attiva inizialmente. Apri **Barra delle icone → Ombra sulle pillole chiare** e disattivala per riavere l’aspetto precedente. Il disegno comune riguarda testo, contenuti multimediali, codici e azioni di KeyAnt. Le proposte native di compilazione automatica restano gestite dal servizio Android.

## Scrittura e traduzione

La verifica degli appunti durante serie ravvicinate di suggerimenti viene accorpata per 90 ms quando la pillola è assente. Una nuova copia può aggiornare subito la barra. Sono stati ridotti calcoli ripetuti nella valutazione dei tocchi sul bordo dei tasti e nelle statistiche. Le impostazioni della vibrazione e il codice che genera il feedback restano invariati.

Correzione e traduzione condividono regole italiane per accenti, apostrofi, inversioni di lettere ed espressioni come «ci sentimao». Le scelte personali già imparate hanno precedenza nel motore di scrittura. Il traduttore lavora su una copia locale di frasi italiane fino a 1.500 caratteri. **Testo interpretato** mostra la frase modificata. Con **Traduci senza correzioni** ripeti con l’originale. **Correggi prima di tradurre** disabilita o riattiva l’opzione. Il motore offline e i pacchetti lingua restano gli stessi.

Quando il traduttore intercetta una lettera, ora aggiorna anche lo stato del tasto Maiusc. Un tocco vale per una lettera, il doppio tocco mantiene il blocco maiuscole. Il campo dell’app rimane separato dalla bozza.

Sono stati confrontati il flusso di [traduzione in Gboard](https://support.google.com/gboard/answer/7421372?hl=it-TR), i [pacchetti offline di Google Traduttore](https://support.google.com/translate/answer/6142473?hl=it), le [preferenze di HeliBoard](https://github.com/HeliBorg/HeliBoard/wiki/FAQ) e la [correzione su iPhone](https://support.apple.com/en-gb/104995). Il confronto riguarda il comportamento documentato. Non è una misura comparativa di accuratezza.

## Appunti, accessi e codici

KeyAnt ricontrolla la disponibilità degli appunti dopo 160 ms alla comparsa della tastiera. Con incognito manuale e pillola privata attiva, appare **Incolla dagli appunti** senza anteprima del testo. La tastiera memorizza in RAM il riferimento temporale della copia osservata per escluderla dal successivo aggiornamento della cronologia. Una vecchia pillola non può incollare in un altro campo né ritirare la nuova. Gli appunti di sistema seguono le regole del telefono, anche quando il processo della tastiera si chiude.

Il lettore OTP riconosce altri separatori, inclusi alcuni spazi sottili e trattini, e diciture quali passcode e MFA. Valuta il messaggio più recente e, per le email, anche l’oggetto visibile. Il solo nome di un servizio come PayPal non identifica un codice. Restano necessari l’accesso alle notifiche e un contenuto leggibile. [Android 15 può oscurare i codici](https://developer.android.com/about/versions/15/behavior-changes-all). In quel caso rimane la copia manuale. I test su password, posta e Authenticator hanno usato campi e notifiche sintetiche, senza accedere a messaggi, account o credenziali.

## Azioni, ANT e Maker

- Prova «Ricordami di chiamare Luca fra mezz’ora» e «Chiama Luca». La prima frase crea una proposta di promemoria, la seconda usa il percorso telefono. Sono riconosciuti anche «tra un quarto d’ora» e alcuni refusi in giorno, preposizione e comando.
- «Attiva Liquid Glass» e «Disattiva Liquid Glass» cambiano il fondo e permettono di riprendere il livello esplicito salvato dal comando. «Attiva trasparenza» seleziona Standard e «Disattiva trasparenza» seleziona Solido. Prova anche «Disattiva ombra pillole» e «Attiva vibrazione».
- «Mostra app Esempio nella barra» agisce su un collegamento già configurato con nome univoco. ANT può mostrare e nascondere la scorciatoia. L’app installata conserva il suo stato.
- Per creare una bozza prova «Crea una tastiera con background nero, tasti leggermente grigi, colore delle lettere gialle, RGB alla scrittura blu, chiamala Notte». Colore del testo ed effetto al tocco sono indipendenti.
- «Sconta 120 del 20%» restituisce 96. La suite controlla anche le richieste di ricerca web e di apertura dello scanner QR.

## Verifiche e limiti

[Elenco dei test eseguiti](TEST-0.7.11.json) con 601 metodi in 70 classi, zero errori e zero esclusioni nella selezione. Sono inclusi tutti i 551 test della 0.7.10. La suite usa JUnit e Robolectric. I controlli comprendono 384 combinazioni orarie, 40 formulazioni di promemoria, 11 cambi di destinazione simulati, 32 cambi di disposizione della barra a due larghezze e un confronto dei pixel con ombra disattivata, attivata e disattivata di nuovo.

I test storici della barra ora distinguono gli strumenti che compaiono con suggerimenti vuoti dallo stato di scrittura. Il test di opacità copre tutti i valori interi da 0 a 100. Su Windows due test multimediali simulano la creazione dell’URI AndroidX per la differenza tra i separatori dei percorsi. Sono verificati la richiesta di condivisione e il mantenimento della copia più recente. Nessun allegato personale è incluso.

Verificati ricostruzione delle sorgenti, compilazione, certificato, allineamento e integrità del pacchetto. Nessun test automatico misura la resa di One UI, la latenza fisica, la qualità di ogni traduzione, la fotocamera o una sessione web dal vivo. Nessun evento scritto nel calendario personale e nessuna chiamata effettuata.

### Prova supplementare ripetibile

[Stress711.java](../tools/Stress711.java) esegue altri 18.048 confronti sulle classi compilate. Verificati tutti i 1.440 minuti del giorno con quattro formulazioni nel passaggio dal 31 dicembre al primo gennaio, poi 4.096 frasi di prova. Per ciascuna frase si controllano la preparazione in italiano, la stabilità ripetendo la correzione e la conservazione del testo impostando la lingua di partenza su inglese. Zero difformità. Questi confronti verificano orari e testo in ingresso al traduttore. Non misurano il modello linguistico e non si sommano ai metodi JUnit.

Dalla cartella dei sorgenti dopo i test Gradle, con JDK 21, ANDROID_HOME impostata e il file Stress711.java nella cartella corrente, su Windows eseguire in PowerShell

```powershell
$cp = "app/build/intermediates/javac/release/compileReleaseJavaWithJavac/classes;$env:ANDROID_HOME/platforms/android-36/android.jar;app/build/tmp/kotlin-classes/release"
javac -encoding UTF-8 -cp $cp -d build/stress711 Stress711.java
java -Xmx360m -cp "build/stress711;$cp" helium314.keyboard.keyforma.Stress711
```

## Prova consigliata sul Fold

1. A telefono chiuso e aperto, con lo stesso sfondo e Liquid Glass, copia una foto e poi un video. In una chat passa dalla pillola alla prima lettera e poi ai suggerimenti. Il fondo deve restare stabile. Ripeti disattivando soltanto Sfocatura One UI se noti uno scatto.
2. Con tema chiaro e poi scuro, verifica l’ombra con testo, immagine, OTP e azioni. Passa tra due campi privati e poi a un campo normale con una copia di prova. Controlla che la cronologia non la mostri.
3. Scrivi rapidamente con la vibrazione abituale e prova uno swipe sulla barra. Nel traduttore digita «Ciao, ci sentimao domnai» con un solo Maiusc. Confronta la frase interpretata con l’originale. Verifica anche il doppio tocco.
4. Verifica con dati di prova la proposta nativa nel login e la sua assenza nell’oggetto di una mail. Per un evento controlla calendario, fuso orario e orario prima di confermare. Per una chiamata controlla il contatto prima di proseguire.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.10, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.11-da-0.7.10.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0711.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.11 è `9c3b04253d0d9d46cd6872214860dc6348c84d9f`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0711.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 138.
