# KeyAnt 0.7.17

**[Scarica KeyAnt 0.7.17 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.17/KeyAnt-0.7.17.apk)**

Aggiornamento Android con la firma della 0.7.16. Installa sopra la versione precedente per mantenere le impostazioni.

- **Correzioni con il cursore** mostra proposte anche toccando dentro una parola. Il testo cambia soltanto scegliendo una proposta.
- **Previsioni dalla bozza** riordina le tue sequenze abituali in base alle parole che hai già scritto nel campo attivo.
- **Selettori in stile AntLook** con card flottante, gruppi arrotondati e scelta attiva in blu.
- **ANT e Maker** combinano la forma di una tastiera con una palette diversa. Puoi regolare il colore delle lettere e la sfumatura dei tasti.
- **Shift iPhone · freccia e blocco** è automatico nei temi Stile Apple e selezionabile anche nel Maker.
- **Ricuci le pause nel parlato** migliora l’anteprima del dettato e mantiene l’originale a disposizione.

## Correggere una parola

Su Android 12 o successivo, posiziona il cursore fra due lettere della parola. Per esempio in «Ciao co|ke stai» scegli «come». KeyAnt aspetta che il cursore si fermi e verifica posizione, campo e testo circostante prima della sostituzione. Evita una seconda correzione se nel frattempo cambi campo, sposti il cursore o modifichi il testo. Con una parola già corretta può non proporre alternative.

L’editor deve fornire un intervallo affidabile con [getSurroundingText](https://developer.android.com/reference/android/view/inputmethod/InputConnection#getSurroundingText(int,%20int,%20int)). Se mancano dati sufficienti rimangono i suggerimenti ordinari e il doppio tocco della 0.7.16. Il nuovo interruttore è indipendente da quello della selezione. Restano esclusi incognito, credenziali, codici riconosciuti e campi incompatibili.

La revisione italiana distingue «ce la faccio», «c’è la festa» e «ce qualcuno» e tiene conto di «un po’», del fiume Po, di «perché» e «più». Le alternative ambigue richiedono un tocco.

## Previsioni personali

L’opzione funziona con Sequenze personali e l’apprendimento abilitati. Usa fino a 192 caratteri della bozza attiva e al massimo due parole precedenti di almeno cinque lettere. Per apprendere un’associazione locale, il termine deve essere già presente almeno tre volte nella memoria. Il sistema conserva conteggi di associazioni tra parole, senza salvare l’intera bozza o identificare il destinatario.

Il nuovo criterio cambia solo l’ordine fra alternative già usate almeno tre volte nella stessa app dopo le stesse due parole. Anche il collegamento con il termine precedente deve essere ricorrente. Le frequenze, l’uso recente e il prefisso digitato contribuiscono alla scelta. Il dizionario generale e i suggerimenti grammaticali rimangono disponibili. Non esiste una coppia fissa tra un tono affettuoso e una risposta. A parità di testo non è possibile distinguere due destinatari senza ulteriori indizi. Il comando per dimenticare una parola rimuove anche i collegamenti relativi.

## Shift nei temi Apple e nel Maker

In Effetti → Tasti attivi → Evidenziazione dei tasti attivi, «Coordinata al tema» usa la freccia iPhone sui temi di Stile Apple. La freccia passa dal contorno al pieno. Dopo il doppio tocco appare una barretta integrata nel simbolo. Il LED aggiuntivo viene escluso su Shift. Il gesto segue il [comportamento descritto da Apple](https://support.apple.com/en-md/guide/iphone/iph3c50f96e/27/ios/27). Il disegno è un adattamento KeyAnt.

«Shift iPhone · freccia e blocco» è disponibile anche per le altre tastiere. Per recuperare il vecchio effetto scegliere «LED centrale». Le selezioni esplicite esistenti vengono rispettate. In Maker → Comandi e trackball si può scegliere un effetto di Shift per la singola tastiera con anteprima oppure ereditare la scelta generale. La personalizzazione del Maker non riscrive il valore globale. Nessun cambiamento a suono, vibrazione, RGB generale, Ctrl o tempi del doppio tocco.

## Creare e modificare con il Maker

In Maker → Crea scegli una tastiera semplice oppure un tema del catalogo. Nel passaggio Scritte puoi scegliere Personale e aprire il colore delle lettere. Passando a Bianche o Nere e tornando a Personale recuperi il colore scelto. La tavolozza delle lettere resta indipendente da quella dei tasti e delle luci. Le opzioni brevi hanno gli stessi gruppi arrotondati delle card. Su schermi stretti si dispongono su più righe.

Per saltare l’editor, chiedi ad ANT «Prendi la tastiera dell’iPhone e mettimi i colori di Batman, sfumature gialle e testo nero». La scelta generica iPhone usa iOS 26. L’assistente crea una bozza personale. Puoi rifinirla nella conversazione, per esempio «Con RGB giallo al tocco», e confermare con «Applicala» oppure «Salvala». Gli originali rimangono nel catalogo. Con fondo Predefinito del tema la creazione eredita il vetro della base. Le scelte esplicite di opacità, compreso Solido, e la disattivazione delle lettere a comparsa mantengono la precedenza. La sfumatura si può disattivare nel passaggio Palette.

Puoi anche chiedere ad ANT «Crea una tastiera ispirata a Superman con luce rossa al tocco» e poi «Con tasti quadrati e Shift iPhone». Una richiesta come «Shift con LED centrale» cambia la bozza. Apri il Maker, prova i tasti, scegli il nome e salva o applica. La bozza resta separata dalle altre creazioni. Le ispirazioni usano colori, senza loghi né disegni di personaggi.

## Selettori delle impostazioni

La card riprende il pannello per le dimensioni e la trasparenza dei widget di AntLook. Su finestre strette sale dal basso, da 600 dp si apre al centro. La superficie ha angoli da 30 dp e una larghezza massima abituale di 416 dp. Gli elenchi scorrono e il segno di spunta distingue la scelta anche senza affidarsi al colore. Le scelte brevi compatibili si affiancano quando lo spazio lo consente. Premi la X o torna indietro per chiudere. Dove è presente il pulsante Applica, la modifica richiede conferma.

Il nuovo pannello è condiviso da Studio, Maker, suoni, colori, categorie, barra degli strumenti, scorciatoie, app, lingue e selettori tradizionali. I pulsanti già visibili sulla pagina mantengono l’accesso diretto. Restano separati gli avvisi di conferma, i moduli privati e gli editor a schermo intero.

La sfocatura riguarda solo la pagina di impostazioni aperta da KeyAnt, su Android 12 o successivo con accelerazione grafica. Android 13 aggiunge una rifrazione lungo i bordi. In assenza dei requisiti e per le connessioni AI con campi protetti, la card usa una base opaca. Nessuna acquisizione delle altre applicazioni e nessuna variazione al materiale della tastiera durante la scrittura.

## Dettatura

La nuova opzione nella pulizia con anteprima unisce alcune pause all’interno di espressioni italiane, come «ti faccio… sapere», e ripartenze con esitazione esplicita. Le prove comprendono negazioni, citazioni, vocaboli esteri, URL, indirizzi e orari. La dettatura diretta e il riconoscitore vocale esistente restano invariati. [PixelBoard 1.4.3](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.4.3) e [Rambler](https://support.google.com/gboard/answer/17468539?hl=en) sono riferimenti funzionali. Nessuna dipendenza da Gboard o Gemini.

## Verifiche e limiti

- [Suite di release](TEST-0.7.17.json) con 724 metodi in 83 classi. Nessun errore, fallimento o test saltato. Le 8.192 combinazioni di bozze sintetiche e prefissi e i 768 formati di notifica con codici fittizi sono conteggi interni ai test.
- Confronto della barra su due immagini Android alla stessa scala. Stessa immagine per parola selezionata e cursore sul medesimo refuso. Ispezione delle tre posizioni di Shift su iOS 26 chiaro e scuro e dell’anteprima nel Maker. Verifiche di cambio campo, rifiuto delle proposte, memoria vuota, abitudini cambiate e cancellazione.
- Test Compose su selettori e controlli RGB, passaggio da LED a Shift iPhone e ritorno, Maker, annullamento, scorrimento e selezione con conferma. Viste chiare e scure con larghezze simulate. Le immagini software consentono di verificare disposizione e contrasto. La resa ottica accelerata va confrontata sul dispositivo.
- Creazione, applicazione e riapertura di una tastiera con il percorso guidato e passaggio da ANT al Maker. Tre palette di prova e 27 combinazioni di formule, nomi delle basi e colori, incluse richieste successive. L’esempio con iOS 26 e lettere nere prova anche il comando di applicazione, il materiale automatico e l’opzione Solido.
- Digitazione simulata con 1.344 tocchi centrati in otto configurazioni di larghezza e divisione. Altri 840 tocchi in quattro configurazioni del Maker, con confronto della stringa e conteggio delle chiamate a un vibratore simulato. Controlli su pressione prolungata, rilascio, lettere a comparsa e cambi di tema. Questi numeri non misurano il tasso di errore di una persona.
- Campi Android simulati per WhatsApp, Instagram, X e ChatGPT. Le prove verificano testo e trasferimento di URI con formato e permessi di lettura per screenshot, GIF e video. Il video di prova è un contenuto sintetico minimo. Non è stato verificato il caricamento o la riproduzione nelle app reali. Altri controlli coprono immagini, codici, rifiuti del destinatario e condivisione.
- Ulteriori 18.048 verifiche con Stress711 sulla preparazione di testi e sulle date. Ricostruzione dalla base e verifica dell’albero di sorgenti.
- Nessun telefono collegato. L’emulatore locale non ha completato l’avvio. Nessun accesso ad account o chat reali, nessun invio, nessuna misura fisica di fluidità o riconoscimento audio. Sul Fold controllare le card nelle due posizioni dello schermo, il cursore, le previsioni dopo alcuni giorni di utilizzo, gli allegati e la dettatura a voce.

Pacchetto `it.keyant.keyboard`, versionCode 144. Nessun nuovo permesso rispetto alla 0.7.16. [Impronte e integrità](../releases/KeyAnt-0.7.17.json).

## Consegna verificata

Pubblicata su GitHub Releases, tag v0.7.17 sul commit 3c4f528cbc5ebf026ae8a9a078901e991a85728e. Il link diretto in apertura è stato scaricato per intero senza login né cookie, seguendo solo HTTPS. HTTP 200 dopo 1 reindirizzamento, 229261782 byte e SHA-256 697ab28d975954c6a9b5cc75156f9baf0ce1fc7bb3febbd03d581b7ef1594c55 identici alla build locale. Verificati allineamento, pacchetto it.keyant.keyboard, versione 0.7.17 (144) e firme APK v2 e v3. Lo stesso certificato SHA-256 bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4 è presente nella 0.7.16. Nessun nuovo permesso. Installazione sul telefono personale da confermare.

Per una nuova versione chiedere un’autorizzazione specifica prima della pubblicazione. Usare il link HTTPS diretto al file APK firmato sulla release pubblica della versione e ripetere i controlli anonimi sul file completo.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.16, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.17-da-0.7.16.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0717.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.17 è `450e82744e106f000e9a2fc66d01e7e08aad8d37`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0717.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 144.
