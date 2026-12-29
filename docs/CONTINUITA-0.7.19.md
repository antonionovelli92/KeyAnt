# KeyAnt 0.7.19

**[Scarica KeyAnt 0.7.19 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.19/KeyAnt-0.7.19.apk)**

Installa sopra la 0.7.18 con la firma originale. Puoi procedere senza disinstallare KeyAnt o cancellare gli appunti. Animazioni, permessi, criteri di conservazione e formato del database restano invariati.

- **Vetro più limpido** in Sfondo e trasparenza regola iOS Liquid Glass. Più colore sotto le lettere e una sfocatura leggermente ridotta. Puoi riattivare il profilo precedente dalla stessa schermata.
- La cronologia usa il contesto dell’app, evitando di trattenere il primo servizio della tastiera nel gestore del database.
- Più richieste simultanee all’avvio condividono la stessa connessione e la stessa copia in memoria.
- Durante il ripristino il database temporaneo viene chiuso anche se la lettura fallisce.
- Corretta la chiusura dell’archivio al termine di un processo simulato. Nelle stesse 23 prove gli avvisi di SQLite sono passati da nove a zero.

## Cosa significava l’avviso

CloseGuard segnalava un oggetto SQLite abbandonato ancora aperto. Robolectric poteva conservare un riferimento alla connessione della simulazione precedente anche dopo l’azzeramento dei collegamenti SQLite. Il test iniziale sulla versione 0.7.18 ha riprodotto sia il riferimento al primo contesto sia connessioni non più valide fra simulazioni. I dati non mostrano una perdita della cronologia su un telefono reale.

La [documentazione Android di Application.onTerminate](https://developer.android.com/reference/android/app/Application#onTerminate()) distingue la terminazione simulata dalla fine del processo sul telefono. KeyAnt usa questo metodo per scollegare il listener, eliminare il riferimento alla cache e chiudere il gestore esistente, senza aprire un database inutilizzato. Sul telefono la connessione rimane disponibile durante i passaggi tra app, il riavvio del servizio e l’arrivo di un OTP. La sua durata è legata al processo. Il gestore e la cache ora inizializzano una sola istanza anche in caso di accessi simultanei.

Il ripristino usa un gestore separato con chiusura garantita anche in caso di eccezione. La prima lettura avviene prima di svuotare la cronologia corrente. Provati file assente, tabella mancante e ripristino valido. Questa verifica riguarda l’apertura e la lettura iniziale. Il ripristino completo del backup rimane soggetto a eventuali errori successivi durante l’importazione.

## Verifiche

- [Rapporto completo](TEST-0.7.19.json) con 773 metodi superati in 93 classi, inclusi i 729 metodi principali della 0.7.18, le 32 prove aggiuntive integrate, 10 casi di ciclo di vita e 2 prove aggiuntive per il vetro. Le ripetizioni sono escluse dal totale. Al primo passaggio una prova attendeva ancora l’opacità precedente per i tasti a riposo. Aggiornata la prova per misurare entrambi i profili e rieseguita l’intera classe KeyAnt718Test sullo stesso codice applicativo. Tutti e sei i metodi sono passati.
- KeyAntDatabase719Test comprende avvio con 32 richieste su 8 thread, 5 riavvii del servizio, 40 cicli di riapertura, cronologia fissata, rimozione delle voci non fissate, terminazione ripetuta o senza accesso e ripristino. Tre esecuzioni consecutive nello stesso processo di prova hanno dato 30 esiti positivi.
- Confronto separato con JUnitCore delle sei classi KeyAntMotion652Test, KeyAntFlow667Test, KeyAntMaterials668Test, KeyAntStrip668Test, KeyAntPanels662Test e KeyAntPanels664Test. Stessa correzione del test del calendario su entrambe le versioni. 23 test superati prima e dopo. Avvisi CloseGuard con origine ClipboardDao alla prima apertura passati da 9 a 0.
- Stress711 ha completato 18.048 verifiche su date e preparazione del testo. Le prove usano contenuti sintetici. Nessun dispositivo personale coinvolto. Verifiche consigliate sul Fold alla prima occasione sono la persistenza di un appunto fissato dopo un riavvio e l’uso della pillola dopo il cambio di app.

Un controllo distinto dei log completi ha rilevato avvisi dovuti al database delle frasi apprese. Alla terminazione simulata, il lavoro in coda finisce prima della chiusura del database sullo stesso esecutore. Il test aggiuntivo verifica che una rimozione in coda resti valida alla riapertura. Il metodo non è invocato durante la normale digitazione.

## Compatibilità con la cronologia precedente

Una [prova supplementare](../tools/ExistingHistory719Test.java), esterna ai 773 metodi, ha creato un archivio con lo schema della 0.7.18 e 100 appunti sintetici, inclusi 25 fissati, accenti, righe multiple ed emoji. Tre passaggi di lettura, nuova copia e chiusura hanno mantenuto testi e stati dei 100 originali. La stessa copia ripetuta ha generato una sola voce aggiuntiva. Il controllo SQLite di integrità ha restituito `ok`. Per ripetere la prova copiare il file in `app/src/test/java/helium314/keyboard/keyforma` e aggiungere `-PkeyantTestClasses=ExistingHistory719Test` al comando di test.

## Vetro della tastiera

In **Stile Apple → iOS Liquid Glass** oppure scegliendo il relativo livello del fondo, aprire **Sfondo e trasparenza → Vetro più limpido**. L’interruttore è attivo come impostazione iniziale se i cursori del profilo precedente erano rimasti senza personalizzazioni salvate. Se esiste già un valore personalizzato, il profilo precedente resta attivo finché si sceglie il nuovo. Le regolazioni sono separate.

| Valore iniziale | Profilo 0.7.18 | Vetro più limpido |
|---|---:|---:|
| Opacità del fondo | 36% | 33% |
| Opacità dei tasti scuri | 42% | 38% |
| Opacità dei tasti chiari | 58% | 54% |
| Raggio di sfocatura richiesto | 11 dp | 9 dp |

![Confronto fra i due profili su fondo di prova](glass719-chart.png)

A sinistra il profilo precedente, a destra il nuovo. Scuro in alto e chiaro in basso, con gli stessi tasti e lo stesso disegno di prova. Il confronto usa il renderer della tastiera e simula la sfocatura sul fondale, senza acquisizioni da altre app. Sui tasti scuri a riposo la quota teorica di fondo visibile attraverso i due strati passa dal 37% al 42% circa. Il valore dipende anche dalla superficie dell’app sottostante e dal supporto di sistema. Il tasto Invio, il tocco e la protezione di contrasto in assenza di sfocatura mantengono le proprie regole.

 La [sfocatura tra finestre](https://source.android.com/docs/core/display/window-blurs) è affidata ad Android. Gli [effetti shader](https://developer.android.com/reference/android/graphics/RenderEffect#createRuntimeShaderEffect(android.graphics.RuntimeShader,%20java.lang.String)) lavorano sul contenuto del nodo disegnato da KeyAnt. Anche la [lente di Android](https://developer.android.com/reference/android/widget/Magnifier#getSourcePosition()) usa la superficie associata alla vista. Per questa versione non è stata individuata un’API pubblica che permetta di ingrandire localmente i pixel di un’altra app dietro la tastiera senza acquisirne il contenuto. La lente resta disponibile sugli sfondi grafici interni compatibili.

## Consegna

Il 29 dicembre 2026 ho scaricato per intero il [file della release](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.19/KeyAnt-0.7.19.apk) senza account né cookie, seguendo solo reindirizzamenti HTTPS. Risposta HTTP 200, dimensione e SHA-256 identici all’originale. Firme v2 e v3 valide, certificato uguale alla 0.7.18, identificativo e versione corretti, allineamento verificato e permessi invariati. Installazione sul telefono non verificata.

Pacchetto it.keyant.keyboard, versione 0.7.19, codice 146. APK di 229274070 byte. SHA-256 `922808b52f27524278dbcaaa91ba954f95d73b5d2b30f6b66691e7cf2cb1a0d6`. [Certificato e integrità](../releases/KeyAnt-0.7.19.json). Attendere l’autorizzazione specifica per ogni versione successiva e ripetere la verifica del download HTTPS anonimo, con controllo del file intero e del certificato rispetto alla versione precedente.

## Riprendere lo sviluppo

Applicare la [patch](../patches/KeyAnt-0.7.19-da-0.7.18.patch) sull’albero 0.7.18 pulito. La correzione del test del calendario e le due classi di prova esterne della 0.7.18 sono ora incluse. In alternativa usare `python tools/restore_0719.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero verificato `1af2f06c85490399758577826f77e8b99c9014d1`.

Con JDK 21, SDK e Build Tools 36 e Gradle 8.14, recuperare il runtime tramite `python tools/fetch-parakeet-runtime.py`. Impostare la directory esterna delle librerie native come nella [guida della versione precedente](CONTINUITA-0.7.18.md). Per le prove eseguire `bash gradlew --max-workers=3 -PkeyantNativePrebuiltDir=../native -I gradle/keyant-0719.gradle :app:testReleaseUnitTest`. Su Windows usare gradlew.bat e una directory temporanea breve con -PkeyantTestTmp. Per la distribuzione usare assembleDebugNoMinify senza la firma automatica, poi zipalign e apksigner con la chiave privata originale esterna.
