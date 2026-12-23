# KeyAnt 0.7.12 · 23 dicembre 2026

**[Scarica KeyAnt 0.7.12 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.12/KeyAnt-0.7.12.apk)**

Il pacchetto `it.keyant.keyboard` ha codice 139 e usa la stessa firma della 0.7.11. Apri l’APK come aggiornamento. La prova sul Fold della versione precedente conferma che il fondo non cambiava più al primo carattere. La sfocatura percepita era ancora più lieve del vetro satinato desiderato. La 0.7.12 conserva il motore della 0.7.11.

## Il menu dei tre puntini

Apri **Sfondo e trasparenza** e scegli il livello del fondo. **Trasparenza del menu ⋯ e di Info** è attiva inizialmente. Trovi lo stesso interruttore in **Barra delle icone → Aspetto del pannello ⋯**. Disattivalo per ripristinare il pannello opaco. Il comando generale **Disattiva trasparenze** ha la precedenza.

Il menu lascia visibile il fondo della tastiera, compresi Standard al 64%, Quasi solido all’85%, Solido, Personalizzato e Liquid Glass. Quando i tasti spariscono dal menu, la loro geometria rimane disponibile per disegnare il fondo e chiedere la sfocatura. I tasti nascosti non ricevono tocchi. Il materiale scelto per i riquadri rimane indipendente. La scheda sopra la tastiera ha una propria finestra. Riprende la tinta e l’opacità del fondo, mantenendo le righe leggibili. La sfocatura effettiva dipende da Android e dall’app sottostante.

## Configurare e usare Info

1. Apri **Gesti e strumenti → Info**, oppure cerca «IBAN». Trovi Gmail, Hotmail, Codice fiscale e IBAN, tutti da compilare.
2. Tocca una voce, scegli nome e icona, scrivi il contenuto e salva. Il valore è nascosto durante la modifica e puoi mostrarlo. Il nome appare sulla tastiera, quindi usa un’etichetta breve senza dati riservati.
3. **Aggiungi voce** crea una riga. Le frecce cambiano l’ordine. **Elimina voce** chiede conferma. Puoi eliminare anche tutte le righe.
4. Sulla tastiera apri **⋯ → Info**. Il titolo e i comandi restano fermi mentre l’elenco scorre. Un tocco su una voce compilata copia il valore. Una voce vuota porta alle impostazioni. La matita riapre la gestione.
5. Con l’editor dei tre puntini puoi spostare o nascondere Info. Con le impostazioni della barra puoi fissarla fra i comandi principali.

## Dove finiscono i dati

Nomi, icone e valori vengono serializzati in un’unica voce cifrata dell’archivio locale già usato da KeyAnt, con [Android Keystore](https://developer.android.com/privacy-and-security/keystore). La lettura avviene quando apri la scheda o la gestione, fuori dal percorso di digitazione. A telefono bloccato l’accesso è escluso. I dati non sono precompilati né inviati a un server. La disinstallazione o la cancellazione dei dati dell’app può far perdere l’elenco.

Quando tocchi una voce il valore passa agli appunti di sistema con [l’indicazione di contenuto sensibile](https://developer.android.com/develop/ui/views/touch-and-input/copy-paste). Questa indicazione riguarda la presentazione della copia. La cronologia è separata dall’archivio cifrato di Info. KeyAnt rispetta le preferenze per copie sensibili, incognito e pillole private. Nei campi compatibili, quando abilitata, la pillola mostra «Incolla dagli appunti». L’inserimento richiede un altro tocco. Eliminare una voce da Info non cancella le copie già effettuate. Evita di memorizzare password e PIN.

## Verifiche e ripresa

La suite selezionata ha superato 609 metodi in 71 classi, compresi tutti i 601 test della 0.7.11. [Elenco dei metodi](TEST-0.7.12.json). La prova supplementare Stress711 ha completato nuovamente 18.048 confronti su orari e preparazione del testo. Le prove impiegano dati sintetici e Android simulato. Verificare su dispositivo fisico la persistenza con il Keystore reale dopo riavvio, la resa del menu e della scheda a Fold chiuso e aperto, la copia e l’incolla da una chat e il passaggio a un campo privato.

Per la consegna usare il link HTTPS diretto e specifico della release pubblica sopra indicato. Scaricare l’APK intero in una sessione pulita senza login né cookie, seguire i reindirizzamenti HTTPS, controllare stato HTTP, dimensione e SHA-256 e verificare pacchetto, versione e firma rispetto alla build precedente. Verificare a parte l’installazione sul telefono. [Impronte del pacchetto e della patch](../releases/KeyAnt-0.7.12.json) · [Versione precedente](CONTINUITA-0.7.11.md).

Il 23 dicembre 2026 la release v0.7.12 è stata pubblicata sul commit 9d10fbd148fb910e196dc802908844891f682d00 e contrassegnata come ultima versione stabile. Il download integrale dal link HTTPS sopra, in una nuova sessione Chrome in incognito senza login né cookie preesistenti, ha restituito 229.224.918 byte. Dimensione e SHA-256 coincidono con l’originale firmato e con i metadati GitHub. Sulla copia scaricata sono stati verificati pacchetto, versione, allineamento e firme v2 e v3 con lo stesso certificato della 0.7.11. Chrome non ha mostrato il codice HTTP finale e i singoli reindirizzamenti. La verifica separata con curl si è fermata alla risoluzione DNS di github.com. La prova sul Fold resta da fare.

**SHA-256 APK** `2d099b922ebefeee3d6c708285e50e882844104683d05d86072f010cdc4b76ba`

**SHA-256 certificato** `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.11, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.12-da-0.7.11.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0712.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.12 è `20f86174a0893218826166db4341d7a46545d724`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0712.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 139.
