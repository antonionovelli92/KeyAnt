# KeyAnt 0.7.44

**[Scarica KeyAnt 0.7.44 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.44/KeyAnt-0.7.44.apk)**

**Scrittura veloce.** Quando l’app risponde in ritardo, KeyAnt ricontrolla la posizione del cursore prima di riprendere la modifica della parola. Se stai scrivendo in mezzo a una parola, la ripresa automatica può attendere fino a 180 ms dall’ultimo tasto. Le lettere continuano a essere inserite durante l’attesa.

**Animazioni.** La tastiera evita di ricalcolare le pressioni concluse e di richiedere più volte le stesse impostazioni della finestra. Koi continua a muoversi al tocco e si ferma a riposo. La frequenza e le curve di animazione rimangono invariate.

**Barra di sistema.** Con Koi a tutta larghezza e barra coordinata, il fondale prosegue sotto i pulsanti di Android. Se l’acqua copre tutta la finestra, KeyAnt evita la sfocatura nascosta. Le scelte di trasparenza indipendente e le aperture rimangono disponibili. Non serve cambiare le impostazioni del telefono.

## Verifiche

La suite `:app:testReleaseUnitTest` ha superato **1.116 prove in 137 classi**, senza errori né esclusioni fra i metodi eseguiti. La selezione include i 433 metodi del rapporto precedente. [Elenco dei metodi](TEST-0.7.44.json) e [configurazione di prova](../tools/tests_0744.gradle). Per ripeterla usare `-I` con il percorso dello script Gradle e la variante release. Usare una directory temporanea breve con `-PkeyantTestTmp` su Windows.

- 36 configurazioni di layout su schermo compatto, ampio e diviso, con temi chiaro e scuro, riga numerica attiva o spenta e tre configurazioni della barra superiore. Tre altezze simulate della barra inferiore per 108 combinazioni. Controllati i limiti dei tasti e la separazione fra sfondo della tastiera, app e comandi di sistema.
- 18 confronti su bitmap a contrasto opposto, tre larghezze e tre altezze della barra in entrambe le modalità di colore. A parità di scena il fondale copre interamente sia il bianco sia il nero.
- I confronti delle curve di pressione, della transizione del layout e delle onde sono stati eseguiti con le animazioni abilitate nei casi in movimento. I test verificano anche le uscite a riposo e la ripresa della composizione con conferme fuori tempo.

## Prove sull’APK firmato

Android 16 emulato a 60 Hz su due core virtuali, schermo 620 × 1120, GPU del computer, editor sintetico e tema Koi scuro con vetro integrato. La finestra alta 420 px includeva già 72 px di comandi Android. Il fondo animato sopra i comandi occupava 348 px. Su questa configurazione il compositore Android ha confermato la scomparsa della regione sfocata invisibile. La stessa schermata a riposo, nella medesima posizione iniziale dei pesci, ha dato **0 pixel diversi su 260.400** fra il prototipo di partenza e la versione firmata. Dopo la digitazione i pesci possono fermarsi in posizioni diverse.

Le prove di scrittura controllano ogni stato intermedio, fino al campo vuoto, ripetendo una sequenza di 12 pressioni con correzioni, cancellazioni e riscritture. Le percentuali sono la somma dei fotogrammi in ritardo divisa per i fotogrammi rilevati da `gfxinfo` per l’IME in finestre di circa 13 secondi. Il p95 riportato è la mediana dei p95 delle serie da 192 modifiche. I tempi indicano il tragitto dal tocco simulato alla modifica del testo. Non rappresentano la sola durata del disegno.

| Versione e condizioni | Intervallo minimo | Modifiche corrette | CPU PC media | Fotogrammi in ritardo | p95 | Picco |
|---|---:|---:|---:|---:|---:|---:|
| Prototipo precedente, riferimento storico | 62 ms | 2.304 | 76,7% | 478/8.670 · 5,51% | 59 ms | 730 ms |
| Stesso prototipo, ripetizione | 62 ms | 2.304 | 73,8% | 390/8.731 · 4,47% | 52 ms | 192 ms |
| Stesso prototipo, PC quasi saturo | 62 ms | 1.920 | 96,7% | 1.783/5.386 · 33,10% | 114,5 ms | 450 ms |
| Stesso prototipo, carico ridotto | 62 ms | 1.152 | 42,8% | 18/4.600 · 0,39% | 42 ms | 59 ms |
| 0.7.44, suite in parallelo | 62 ms | 2.304 | 79,5% | 794/8.378 · 9,48% | 68 ms | 272 ms |
| 0.7.44, sessione prolungata | 50 ms | 5.760 | 40,8% | 52/18.656 · 0,28% | 42 ms | 86 ms |
| 0.7.44, ripetizione a carico ridotto | 62 ms | 2.304 | 47,0% | 69/9.127 · 0,76% | 45 ms | 105 ms |

Con tastiera aperta a riposo, tre finestre di nove secondi hanno registrato zero fotogrammi. Nei due risvegli al tocco fra le pause sono stati disegnati 153 fotogrammi per volta, con 4 e 5 ritardi. Nei registri controllati non risultano arresti anomali o blocchi ANR di KeyAnt.

Aggiungendo una pausa di 540 ms nell’editor in ciascuna delle 12 posizioni della sequenza, le ulteriori 1.152 modifiche sono risultate corrette. Le pause intenzionali sono escluse dalle misure di fluidità. In totale 11.520 passaggi di testo verificati sull’APK finale, esclusi i riscaldamenti.

La prova da 5.760 tocchi è durata 311,6 secondi. Nella prima e nella seconda metà le mediane dei p50 e dei p95 sono rimaste a 33 e 42 ms. Memoria residente campionata fra 205.812 e 208.000 KiB. Non si può escludere un problema dopo ore di utilizzo.

### Come leggere i picchi

Il 5,51% non è una costante. Anche ripetendo le prove sullo stesso prototipo si va dallo 0,39% al 33,10% in condizioni diverse. Nei campioni disponibili della 0.7.44 con la suite in parallelo, 121 dei 258 fotogrammi sopra 50 ms presentavano già oltre 16,67 ms di attesa fra il segnale di sincronizzazione previsto e l’inizio della gestione degli input. Anche la sola iniezione dei gesti ha impiegato oltre 180 ms quattro volte. Queste durate possono sovrapporsi e non vanno sommate. Lo storico non contiene dati sufficienti per attribuire il singolo picco di 730 ms a un’operazione precisa.

La prova al 9,48% è peggiore del riferimento del 5,51%. Il carico concorrente dell’host non è stato identico. Il confronto non dimostra un guadagno percentuale sotto saturazione. I risultati ripetibili riguardano il lavoro evitato a riposo, l’eliminazione della sfocatura coperta e la correttezza del testo. Un giro esplorativo su una build intermedia è stato scartato perché la riapertura dell’editor da parte del banco di prova ne ha interrotto la strumentazione.

Sul Fold resta da controllare il comportamento reale a 120 Hz, anche con schermo aperto e chiuso, con la barra Samsung attiva e disattivata e durante il passaggio a un’app diversa. Nessun contenuto personale o schermata sono inclusi nella distribuzione.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.44-da-0.7.43.patch) alla 0.7.43 pulita o eseguire `python tools/restore_0744.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Verificato l’albero `5d947936075309ffa8e08557cd9370835fc84c76` e confrontati i 2.265 file di produzione e configurazione del modulo con la copia usata per la build. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Firma esterna al progetto.

Pacchetto `it.keyant.keyboard`, versione 0.7.44 (171), APK non debuggabile. [Firma e integrità](../releases/KeyAnt-0.7.44.json).

Pubblicata su GitHub Releases con tag v0.7.44. Download integrale dal link HTTPS diretto in apertura, senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.450.422 byte, SHA-256 `a727488099ce23ccb426a1ef5697b64945daf86d7e518a2228f321b1a733497f`, identici al file firmato locale. Verificati nome del pacchetto, versione, firma v2/v3 con il certificato della 0.7.43 e allineamento a 16 KB. Installazione sul telefono non verificata.
