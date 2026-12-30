# KeyAnt 0.7.25

**[Scarica KeyAnt 0.7.25 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.25/KeyAnt-0.7.25.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- **Previsioni** più stabili con archivi voluminosi e scritture in attesa.
- **Synth · Voliera** ha pulsanti in rilievo con spie e risposta al tocco. Scegli la barra anche su un altro tema in Tema delle icone → Speciali o nel Maker, in Stile icone della tastiera.
- **Luce sul vetro** aggiunge profondità a iOS Liquid Glass anche su fondi uniformi. Puoi disattivarla in Sfondo e trasparenza.
- **Dettatura, codici e traduzione** gestiscono meglio punteggiatura, separatori e nomi preceduti da @ o #.

## Memorie di lunga durata

La 0.7.24 accelerava le previsioni con un indice in memoria. Quando la proiezione superava 16.384 voci o una ricerca superava 256 corrispondenze, tornava a SQLite sulla coda delle scritture. Una richiesta ancora in attesa dopo 40 ms perdeva il contributo personale. La stessa cosa poteva succedere durante l’avvio.

La 0.7.25 separa le letture dalle scritture con una connessione SQLite gestita dal pool WAL. Le letture possono iniziare dopo migrazione e caricamento degli inizi di frase, prima di completare l’indice. Un controllo preliminare evita di costruire proiezioni sicuramente troppo grandi. La query per contesto seleziona le prime 32 righe prima di caricare la grafia. Per archivi fuori indice all’avvio, una cache conserva fino a 128 risultati esatti per contesto e prefisso. Il filtro dei contesti assenti opera solo se l’elenco è completo, entro 4.096 contesti. Oltre quella soglia decide SQLite. Scritture e cancellazioni invalidano le risposte memorizzate. Nessun taglio allo storico e nessuna nuova soglia per imparare.

### Prova ripetibile

In KeyAnt725Test, 40.000 parole sintetiche con 240 usi ciascuna e 120.000 collegamenti simulano contatori distribuiti su otto anni. Dopo la riapertura, il test blocca intenzionalmente la coda delle scritture e accoda 128 osservazioni. Confronta 256 contesti e prefissi che hanno una previsione nota. La 0.7.24 ha restituito 256 liste vuote. Separare le letture ha ridotto il numero a cinque nella prima prova. Dopo la cache, tutte le 256 risposte hanno riportato la parola attesa. Si tratta di una prova avversa su JVM, non della percentuale di errore nell’uso quotidiano. Non sono stati simulati otto anni di digitazione reale.

Una seconda prova riapre 50.000 parole con più di 4.096 contesti, poi verifica apprendimento e cancellazione. Il limite di 40 ms resta attivo. Nel test parallelo alla compilazione anche la nuova versione ha mancato una prima richiesta a freddo, prima della disponibilità del database. Una ricerca molto ampia può superare il limite e diventare disponibile al tentativo successivo. Restano intenzionali le risposte vuote in assenza di prove, in incognito, in campi protetti o durante una cancellazione.

### Riapertura ripetuta

Il [test di riapertura](../tools/ColdStart725Test.java) usa un archivio distinto con 50.000 parole generate, 150.000 associazioni differenti e una continuazione di controllo. Dodici riaperture per versione nello stesso ambiente Robolectric. I risultati si riferiscono alla riapertura della memoria, non al riavvio del telefono.

| Momento della richiesta | 0.7.24 | 0.7.25 |
| --- | ---: | ---: |
| Immediatamente all’apertura | 0/12 | 11/12 |
| Dopo lo svuotamento della coda | 12/12 | 12/12 |
| Altri 100 ms dopo | 12/12 | 12/12 |

Tempi indicativi su PC. Il tempo dall’inizio fino al completamento della prima chiamata e della coda di inizializzazione, sesto valore su dodici ordinati, è passato da 73,62 a 35,28 ms. Il carico concorrente varia. In una prima esecuzione separata con 50.000 parole una risposta è mancata anche subito dopo l’inizializzazione. La ripetizione e la suite hanno superato la stessa prova.

Ripetuto anche [PredictionStress724Test](../tools/PredictionStress724Test.java) con 49.152 combinazioni contestuali e 8.192 letture durante 512 scritture, senza vuoti né errori nelle due serie. Per riprodurre le prove separate, copiare il file Java nella cartella dei test del pacchetto keyforma e selezionarne il nome senza estensione con `-PkeyantTestClasses`. Le metriche numeriche di queste prove sono diagnostiche. Per il confronto con la versione precedente usare lo stesso file sulla rispettiva base.

## Aspetto

La barra usa lo stesso disegno dei pulsanti dello strumento. Con le preferenze iniziali si abbina a Synth. La scelta manuale, la barra classica esplicita, Solo icone e le impostazioni del Maker restano disponibili. Il nome della voce è Synth · Voliera. Il tema non cambia i suoni o la vibrazione.

Luce sul vetro varia il pigmento del pannello senza aggiungere uno strato opaco. La trasparenza è costante fra i punti della sfumatura e tra le modalità chiara e scura. Disattivare il controllo ripristina il colore uniforme. Restano i limiti di contrasto quando la sfocatura di sistema manca. Un campo di ricerca interno può sfocare superfici della propria pagina. Se la pagina [si ridimensiona con la tastiera](https://developer.android.com/develop/ui/views/touch-and-input/keyboard-input/visibility), la zona retrostante può rimanere uniforme. La [sfocatura Android tra finestre](https://source.android.com/docs/core/display/window-blurs) usa ciò che si trova in quella zona. KeyAnt non cattura la pagina e non ne ingrandisce il contenuto.

## Controlli

- [Suite](TEST-0.7.25.json) con 864 metodi in 104 classi, compresi gli 821 precedenti. Nessun errore o test saltato nella suite finale. A parte, 18.048 verifiche di testo e calendario con Stress711.
- Dettatura con finali cumulativi, pause, ripetizioni, cancellazione e selezione cambiata. La prova storica di inserimento immediato ora seleziona esplicitamente la pulizia disattivata. Il comportamento predefinito con anteprima resta invariato.
- Codici numerici raggruppati con otto separatori e riferimenti commerciali. Appunti, testo web, immagini, video, screenshot, accessi, compilazione Android e identità del campo con dati di prova.
- Traduzione con preparazione di copie, indirizzi, lingue, errori di download e risposte tardive. Verificate le destinazioni di ricerca con accenti, emoji e caratteri riservati. Corretta la destinazione Wikipedia nella funzione URL condivisa. La ricerca enciclopedica interna usa anche un percorso dedicato.
- Prove HTTPS anonime con termini generici su Google, Bing, DuckDuckGo, Wikizionario e API Wikipedia, tutte con risposta 200. La seconda richiesta Wikipedia ha restituito anche il riepilogo della pagina attesa. La visualizzazione dei risultati nella WebView sul Fold rimane da controllare.
- Verificati rendering, ritorno a riposo del pulsante, aspetto chiaro e scuro, anteprime e configurazione del Maker. Da provare su dispositivo la resa One UI, la digitazione con uno storico reale, i fornitori di dettatura e traduzione con audio e modelli effettivi, i flussi delle app esterne e la ricezione di notifiche autentiche. Nessun account o contenuto personale usato nei test.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.25/KeyAnt-0.7.25.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.25, codice 152, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.24. Permessi invariati. Installazione sul dispositivo da confermare.

## Ripresa e build

Pacchetto it.keyant.keyboard, versione 0.7.25, codice 152. APK di 229323446 byte. SHA-256 `2aa9a8782133654dd800e031414fe58c1e7fad1725cedfb654b31c5419f0db65`. Albero sorgenti `c37ad9547790ba4921fe12c8a9aa8aa727e67757`. Ripetere la verifica del download anonimo completo per ogni nuova consegna autorizzata.

Applicare la patch sulla 0.7.24 pulita oppure eseguire `python tools/restore_0725.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0725.gradle`. Firma esterna.
