# KeyAnt 0.7.14

**[Scarica KeyAnt 0.7.14 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.14/KeyAnt-0.7.14.apk)**

Scegli **Aggiorna** sul telefono. La firma è la stessa della 0.7.13 e il tema attivo rimane selezionato.

- In **Stile Apple → iOS 26** trovi una nuova tastiera chiara e scura con tasti arrotondati, simboli ridisegnati e lettera sospesa al tocco. **iPhone · Vetro** resta disponibile.
- Il fondo predefinito usa Liquid Glass. Puoi scegliere anche 64%, 85%, Solido o Personalizzato.
- **Appunti** ricollega la pillola quando cambia il campo. Nel riscatto PlayStation riconosciuto, un tocco incolla le 12 lettere e cifre del codice senza separatori.

[Guida e verifiche](docs/CONTINUITA-0.7.14.md) · [632 test](docs/TEST-0.7.14.json) · [Firma e integrità](releases/KeyAnt-0.7.14.json) · [Patch dalla 0.7.13](patches/KeyAnt-0.7.14-da-0.7.13.patch)

## Aspetto e preferenze

Il profilo `ios26` usa tasti antracite sul fondo scuro e bianchi sul grigio chiaro. Shift, Cancella e spazio condividono la tinta delle lettere. La pressione cambia la tinta del tasto e mostra la lettera in una superficie arrotondata separata. Il disegno resta dentro lo schermo anche sui bordi. In chat il ritorno a capo è neutro. Cerca e Vai hanno simboli dedicati sul blu. Le indicazioni secondarie sono nascoste nel nuovo profilo. Pressione lunga, aree di tocco e vibrazione conservano il comportamento di KeyAnt.

**Popup animato della lettera** segue la scelta già salvata. Se la preferenza manca, iOS 26 lo attiva nei campi ordinari. Se lo avevi spento, puoi riattivarlo negli effetti. Nei campi password e in incognito iOS 26 lo disattiva. Il rendering usa il carattere Android o quello scelto dall’utente. Layout, barra strumenti e funzioni rimangono quelli della tastiera Android. La sfocatura dipende dal dispositivo e dalla disponibilità del sistema. Quando manca, KeyAnt usa la diffusione locale. Le immagini delle altre app non vengono acquisite per il tema.

## Passaggio da chat a riscatto

La pillola pubblica teneva il riferimento al campo precedente se testo e colori erano uguali. Ora si ricrea al cambio del campo o della connessione e ricontrolla la copia al tocco. All’avvio del campo e all’apertura della finestra i tentativi vengono raggruppati. Si ricontrollano gli appunti dopo 160 ms e, se necessario, dopo altri 320 ms. Questi tentativi non si ripetono per ogni battuta.

Il campo deve essere testuale e fornire a KeyAnt un’indicazione di riscatto, insieme al pacchetto PlayStation o a un riferimento a PSN o ai 12 caratteri. Si riconosce un codice intero, anche in tre gruppi di quattro. Restano invariati maiuscole, minuscole e copia originale. La pillola mostra una dicitura generica. Le copie contrassegnate come sensibili richiedono l’opzione della pillola privata. Restano le impostazioni di cronologia e il limite di tre minuti per la proposta del testo. Nessun riscatto automatico.

## Prove ed esito

- 632 test in 73 classi, compresi tutti i 622 test selezionati nella 0.7.13. Nessun errore o test saltato. Render nativi Robolectric API 35 in chiaro e scuro con anteprime sui bordi e al centro. La prova di digitazione include iOS 26 con 312 tocchi sintetici a distanza di 24 ms su tastiere intere e divise a 360 e 760 px.
- 18.048 casi nello stress test separato. Ricostruzione dalla base 0.6.97 con controllo dell’albero Git a ogni passaggio.
- APK `it.keyant.keyboard` 0.7.14 (141), 229233110 byte. Verificati ZIP, allineamento a 16 KB, firma e corrispondenza del certificato con la 0.7.13.

**SHA-256 APK** `6b376fb43e5d3309d875181f87257fe37083d8ad83a9236dd8c506629e14e03b`

**SHA-256 certificato** `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`

## Sul Fold

Manca la prova fisica. Verificare chiaro e scuro sui due display, battute veloci, pressione lunga, ritorno a iPhone · Vetro e fondo Solido. Copiare in chat un codice fittizio di 12 caratteri e aprire il campo di riscatto senza confermare. Provare anche un codice a gruppi, una nuova copia e uno screenshot successivo. I test simulano gli editor. L’app può omettere il testo del campo fornito ad Android e la causa precisa dell’episodio osservato resta da confermare.

## Consegna

Il 24 dicembre 2026 la release stabile v0.7.14 è stata pubblicata sul commit a416f3eb5db3efaaee7d75d56c694aed17dd1719. Il link diretto HTTPS indicato in apertura ha scaricato l’intero APK in una nuova sessione Chrome in incognito, senza login né cookie preesistenti. I 229.233.110 byte e lo SHA-256 coincidono con l’originale firmato e con i metadati di GitHub. La copia scaricata ha superato i controlli di pacchetto, versione, allineamento e firme v2 e v3 con il certificato della 0.7.13. Chrome non ha esposto il codice HTTP 200 né la catena completa dei redirect e il controllo via curl si è fermato alla risoluzione DNS. L’installazione sul Fold è da verificare.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.13, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.14-da-0.7.13.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0714.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.14 è `672775f8264969525227197b66a4d4d50ab1ed63`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0714.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 141.
