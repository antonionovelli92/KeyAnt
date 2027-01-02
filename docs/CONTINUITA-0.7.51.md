# KeyAnt 0.7.51

**[Scarica KeyAnt 0.7.51 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.51/KeyAnt-0.7.51.apk)**

Corretta la **pressione prolungata delle lettere**. Dopo aver aperto i simboli della riga superiore, la tastiera poteva saltare verso l’alto e perdere il simbolo successivo. Ora il pannello mantiene le dimensioni necessarie anche quando passa da una riga all’altra.

In **Scrittura e voce → Suggerimenti → Effetto delle parole** puoi confrontare le otto opzioni senza selezionarle. Le parole cambiano da sole. Per confrontare completamento, onda e ritmo adattivo vedrai anche le lettere aggiungersi. Tocca una miniatura per scegliere l’effetto, oppure la barra grande nella pagina per rivederlo dall’inizio.

In **Gesti e strumenti → Pannelli laterali** le anteprime ripetono apertura e chiusura. «Nessuna» rimane ferma. Se Android disattiva le animazioni, i campioni rimangono statici.

Con poco spazio o caratteri grandi, il nome dell’opzione può passare sopra l’anteprima. Le impostazioni già scelte restano valide.

## Pressione prolungata

Con un fondo in vetro, il pannello dei simboli può superare il bordo superiore della tastiera. In quel caso si apre in una finestra separata. Il pannello riutilizzato su una riga più bassa poteva ereditare l’altezza dell’intera finestra. Per la visualizzazione interna ora si misurano entrambe le dimensioni sul contenuto. Nessuna modifica alla soglia della pressione, alla mappa dei simboli o all’effetto vetro.

## Anteprime

Il selettore impostava una frase fissa. Alcuni effetti hanno bisogno di una parola precedente diversa per avviarsi. La dimostrazione ora passa sequenze di prova al renderer della barra dei suggerimenti. Ritmo adattivo alterna intervalli brevi e lunghi. Nessun testo proviene dal campo di scrittura.

I pannelli mostravano una singola apertura che si poteva perdere prima di guardarli. Le anteprime animate ora ripetono il movimento. Il ciclo controlla la visibilità e il focus della finestra, interrompe i passaggi fuori vista e cancella le richieste pendenti quando la vista viene rimossa. Le miniature lasciano il tocco alla riga. Non sono stati modificati il motore di scrittura, i tempi delle animazioni della tastiera o le preferenze salvate.

## Verifiche

- Build release, 359 prove JVM selezionate in 46 classi, nessun errore o test saltato. [Elenco dei test](TEST-0.7.51.json). Una nuova prova di regressione con 64 reinserimenti del pannello dei simboli. Cinque nuove prove per le anteprime. Aggiornate le simulazioni dei gesti e le aspettative sui gruppi dei temi e sulle dimensioni delle miniature.
- In un campo locale con iOS Liquid Glass, pressioni alternate su E e M per ottenere 3 e ?. Con la 0.7.49 il salto si è verificato con sfocatura di sistema disponibile. Senza sfocatura non si è verificato il salto, ma due modifiche su dodici non sono arrivate. Con la 0.7.50 in entrambe le configurazioni l’altezza occupata è passata da 486 a 984 px e sono mancati tutti e sei i punti interrogativi di ciascuna prova. La 0.7.50 mantiene la finestra del vetro aderente ai tasti anche senza sfocatura di sistema, condizione in cui prima cambiava geometria. Questo confronto non identifica la prima versione interessata.
- Con la 0.7.51, 122 pressioni corrette su 122 a 620 × 1120, senza variazioni di altezza in 9.541 campioni. Inclusi campo singolo e multilinea, ridimensionamento e scorrimento della finestra, sfocatura abilitata e disabilitata. A 1100 × 1450 altre 12 pressioni corrette, 1.436 campioni a 492 px. Verificato anche il trascinamento su é ed è alternato al punto interrogativo.
- Su emulatore, le ricerche di Impostazioni Android, Google Messaggi e Contatti hanno ricevuto ciascuna 3?3?. In File la sequenza è stata 3?7*8!. Finestra stabile nei 18 controlli durante le pressioni. Nessun invio. WhatsApp e One UI restano da verificare su dispositivo fisico.
- Con Koi animato e campo multilinea, altre 14 pressioni su 14 corrette. Altezza ferma a 420 px su 1.609 campioni.
- Installazione su emulatore Android 16. Verificate sulla versione preliminare le otto opzioni degli effetti, lo scorrimento, la selezione con un tocco sul campione e dodici cicli di apertura e chiusura. Nei 16 campioni dei pannelli, Seta, Cascata e Scorrimento cambiano mentre Nessuna resta ferma.
- Verificata la disposizione a 620 × 1120, a 510 × 1100 con testo al 140% e a 1280 × 1350. Le dimensioni sono in pixel. I risultati dell’emulatore non certificano la resa sui due schermi di un dispositivo pieghevole.
- Effetto della pillola vocale e Effetto RGB verificati per campionamento. Nove stili vocali visibili hanno variato la forma. I campioni RGB hanno mostrato il passaggio della luce e la simulazione del tocco.

### Prestazioni della versione preliminare prima della correzione dei simboli

- Prove di scrittura su campo locale con testo sintetico, tema animato e intervallo di presentazione emulato di 8,33 ms. A CPU host fra 90 e 100%, 864 modifiche corrette, 0 eventi rifiutati, 1.552 fotogrammi in ritardo su 3.083 (50,34%). Il 95° percentile dal rilascio del tasto alla modifica del testo è stato di 67 ms.
- Altri 18 cicli da 192 modifiche con ritardo aggiunto al campo di 6 ms e una pausa di 40 ms ogni 48 modifiche. 3.456 modifiche corrette, 0 eventi rifiutati, 95° percentile di 45 ms. Memoria PSS campionata fra 116 e 121 MiB. In ritardo 4.929 fotogrammi su 14.374 (34,29%). Nelle finestre con CPU del PC campionata fino all’80% il valore è stato 23,18%, in quelle dal 95% al 100% è stato 42,63%. I conteggi gfxinfo riguardano il processo. La CPU è stata campionata alla fine di ogni intervallo. La correlazione non permette di isolare il costo di KeyAnt.

### Prove sulla versione firmata con Koi animato a 120 Hz emulati

- Sei serie di scrittura, cancellazione e riscrittura. Tutte le 864 modifiche corrette, nessun evento rifiutato. Dal rilascio simulato alla modifica del testo, 95° percentile di 25 ms e massimo di 154 ms. Android ha segnalato 1.377 fotogrammi in ritardo su 3.867 (35,61%). CPU del PC campionata fra 46% e 93%.
- Otto serie con 6 ms di ritardo nel campo e altre pause da 40 ms ogni 48 modifiche. Tutte le 1.536 modifiche corrette, nessun evento rifiutato. Dal rilascio simulato, 95° percentile di 28 ms e massimo di 100 ms. Il picco dall’inizio del tocco è stato di 538 ms, di cui 454 ms prima del rilascio simulato. In ritardo 2.526 fotogrammi su 6.729 (37,54%). CPU campionata fra 66% e 98%. Queste misure includono i tempi dell’emulatore e non consentono di attribuire i picchi alla sola tastiera.

Nella versione preliminare, una mancata risposta di oltre 5 secondi durante il passaggio alla ricerca RGB è coincisa con il blocco della barra di sistema. Nel rapporto Android, il thread principale aspettava il disegno e il thread grafico era in attesa di una risposta dal canale EGL di QEMU durante lo scambio dei buffer. Dieci nuove aperture della ricerca RGB, intervallate da tre ritorni agli effetti vocali, hanno raggiunto il selettore nello stesso processo senza riprodurre il blocco. La causa precisa rimane da confermare. Non è stato applicato alcun rallentamento alle animazioni. Da controllare su hardware fisico la ricerca durante il passaggio fra schermate e la fluidità delle sessioni prolungate.

## Ricostruzione

Usare [restore_0751.py](../tools/restore_0751.py) con l’[archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero ricostruito e verificato `07deb42fc1875105fd6ba23932fdc546660e3952`. La [patch](../patches/KeyAnt-0.7.51-da-0.7.50.patch) si applica alla 0.7.50. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Dipendenza esterna per le prove Android `app/libs/sherpa-onnx-2.0.3.aar` con SHA-256 `4c766e2e74c9d33d595338c21fe3b305c73ba45d47e96a235675c33142a2ec50`. Firma esterna al progetto.

## Download verificato

Scaricato per intero senza login né cookie dal link diretto di GitHub Releases in apertura, seguendo solo redirect HTTPS. HTTP 200, 229.511.974 byte e SHA-256 `889eddc1e5a9c42bcdb2e532e62f8626c72446643d1c0339e2dadcdc4c08ed91` identici all’APK firmato locale. Confermati firma v2 e v3 con lo stesso certificato della 0.7.50, pacchetto `it.keyant.keyboard`, versione 0.7.51 (178) e allineamento a 16 KB. Installazione verificata su emulatore, da confermare su dispositivo fisico.
