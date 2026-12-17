# KeyAnt 0.7.10 · 17 dicembre 2026

[APK firmato per Android](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.10/KeyAnt-0.7.10.apk) · [File di verifica](../releases/KeyAnt-0.7.10.json) · [Versione precedente](CONTINUITA-0.7.9.md)

La versione 0.7.10 ha codice 137 e pacchetto `it.keyant.keyboard`. È predisposto per aggiornare la 0.7.9 con la stessa firma. Il pacchetto è stato verificato prima della pubblicazione. L’installazione della 0.7.10 e la resa sul telefono restano da confermare.

**SHA-256 dell’APK** `99080b759acc309ef46c16f17f77236f873c5add475c5605faad8872a433ac37`

**SHA-256 del certificato** `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`

## Scegliere il fondo

| Livello | Cosa si vede |
| --- | --- |
| Standard | 64% di opacità e 36% di trasparenza. È la scelta iniziale nelle nuove installazioni e sostituisce il vecchio livello più trasparente. |
| Quasi solido | 85% di opacità e 15% di trasparenza. |
| Solido | 100% di opacità. |
| Personalizzato | Ripristina i valori personali anche dopo un cambio di livello. |
| Liquid Glass | Consente di regolare separatamente opacità e sfocatura. |
| Predefinito del tema | Ripristina il materiale previsto dal tema, compresa la scocca Xbox. |

![Quattro righe di confronto su uno sfondo sintetico](KeyAnt-0710-materials.png)

Le colonne mostrano il tema iPhone chiaro, iPhone scuro, Xbox classica e Xbox anniversario. Le righe mostrano 64%, 85%, 100% e vetro. Le anteprime delle impostazioni usano uno sfondo sintetico che KeyAnt può sfocare direttamente. La quarta riga mostra quindi la resa con sfocatura disponibile. Non misura la resa di One UI.

## Dove si vede la sfocatura

Il riferimento visivo è la tastiera chiara dell’iPhone con tasti nitidi e colori diffusi sotto la base. Nella verifica della 0.7.9 il telefono indicava che il sistema non offriva la sfocatura tra finestre. La causa esatta è sconosciuta.

1. KeyAnt chiede prima la [sfocatura tra finestre di Android](https://source.android.com/docs/core/display/window-blurs). Occorre anche che l’app aperta disegni sotto la tastiera.
2. Quando Android non la offre, su Samsung con Android 12 o successivo KeyAnt prova la modalità finestra di One UI se accessibile. È un’interfaccia [non standard](https://developer.android.com/guide/app-compatibility/restrictions-non-sdk-interfaces). Una richiesta accettata non garantisce che l’effetto sia visibile. Nessun aggiramento delle restrizioni del sistema.
3. Se la richiesta non è disponibile o fallisce, KeyAnt diffonde i colori dei tasti su una piccola immagine locale riutilizzabile e attenua i dettagli in funzione del cursore. Questo trattamento non sfoca il contenuto dell’altra app. La lente può ingrandire soltanto gli sfondi disegnati da KeyAnt. Nessuna cattura dello schermo, nuova autorizzazione o cornice disegnata.

La tastiera mobile, la divisione con centro aperto e le limitazioni energetiche possono sospendere la sfocatura. Per provare il vetro, partire con tastiera intera, 60% di opacità e 32 dp. Confrontare lo stesso contenuto con Standard e Quasi solido. Verificare anche la resa scura e il ritorno alla tastiera dopo averla chiusa. Annotare la dicitura mostrata nelle impostazioni di Liquid Glass.

## Scrittura

- Dopo due scelte manuali, un completamento come “sta” → “stasera” poteva essere trattato come correzione. Ora resta disponibile nella barra. Lo stesso vale per le espansioni di più parole. Le correzioni di ortografia apprese restano possibili.
- La barra e la pillola controllano che il suggerimento appartenga ancora alla composizione attuale. Al momento di inserire la parola si ricontrollano i dati della proposta. Le selezioni esplicite valide e i gesti restano disponibili.
- Protezioni aggiuntive per parole brevi da chat, ripetizioni espressive e apostrofi già scritti. Regole italiane per “mezzora”, “mezz ora” a parola conclusa, “daccordo”, “comè”, “cosè”, “dovè”, “gia”, giorni della settimana e “un po’”. I risultati dipendono dalle impostazioni e dalla lingua riconosciuta.
- L’episodio specifico segnalato non compare nella registrazione. Le correzioni coprono casi riproducibili, senza attribuire una causa certa a quell’episodio.

## Android, SafeInCloud e codici di accesso

Nei login la tastiera ospita la vista di compilazione automatica consegnata da Android. Il gestore effettivo dipende dalla configurazione del telefono. Quando la vista è pronta ha la precedenza sul collegamento locale SafeInCloud. Se Android non risponde, risponde senza risultati o non riesce a creare la vista, il collegamento resta disponibile nei campi password compatibili. Il centro della pillola resta al gestore. Gli swipe sulle fasce laterali restano disponibili.

La tastiera usa il tipo e le etichette del campo. Le ricerche riconoscibili, le note, i commenti e i messaggi non devono ricevere suggerimenti di login. Nei campi email e nome utente resta possibile la compilazione di Android. Il solo indirizzo email non attiva la scorciatoia SafeInCloud. Le etichette assenti o ambigue possono ancora impedire una classificazione certa.

Per gli OTP, la selezione dipende dal tipo di campo, dall’accesso alle notifiche e dal contenuto effettivamente visibile. I riferimenti espliciti a ordini, sconti e spedizioni vengono filtrati. Le prove simulano SMS, WhatsApp e posta elettronica con codici fittizi, compresi zeri iniziali e messaggi in sequenza. Verificano il tocco esplicito, la separazione fra password e OTP e il ritorno alle alternative. Non vengono usati messaggi privati, credenziali reali o l’archivio SafeInCloud.

Sul telefono verificare l’accesso a un sito, passare da un campo password a una ricerca e poi a un campo di verifica. Provare gli swipe ai lati e il tocco centrale. In caso di errore basta annotare il tipo di campo e quale pillola appare. Non condividere codici o password.

## Verifiche

[Esiti per classe e metodo](TEST-0.7.10.json). Superati **551 test in 59 classi** senza errori o test saltati, inclusi i 532 metodi della selezione precedente con aspettative aggiornate per i nuovi livelli. Nella prima esecuzione il test della pillola mostrava una correzione senza impostare una parola in composizione. La prova aggiornata controlla sia il rifiuto della proposta dopo un’altra lettera sia la scelta manuale valida. Sono compresi suggerimenti, gesti, OTP, Authenticator, calendario, promemoria, chiamate e dati sensibili. Nessuna chiamata reale o operazione su account personali.

La nuova prova di tocco invia **2772 caratteri** a velocità variabile sulla vista della tastiera, intera e divisa, con profili Classico e Preciso. Confronta il testo e il numero di richieste al vibratore simulato. Si aggiunge ai 672 caratteri della prova precedente. Il codice della vibrazione è invariato. Altre prove percorrono frasi sintetiche prefisso per prefisso nel motore dei suggerimenti con dizionario simulato. Le due prove misurano aspetti distinti. Non misurano la latenza del Fold, la vibrazione fisica, il dizionario personale o la percentuale di errore in WhatsApp. Il percorso One UI è provato con un sostituto controllato.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.9, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.10-da-0.7.9.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0710.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.10 è `21a3b9e2ff8a1c182acdcae44c1e58f8b9f16858`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0710.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 137.
