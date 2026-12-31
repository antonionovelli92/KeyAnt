# KeyAnt 0.7.39

**[Scarica KeyAnt 0.7.39 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.39/KeyAnt-0.7.39.apk)**

Versione di prova. La stabile resta la 0.7.38. Le raffiche con una pausa di 45 ms hanno dato meno fotogrammi in ritardo, quelle senza attese ne hanno dati di più.

Con Koi il fondale continua fra le due metà della tastiera anche durante il gesto di apertura e chiusura. Se hai richiesto il centro trasparente, l’apertura torna a fine movimento. Su Android 10 e successivi con accelerazione grafica il fondale statico viene riutilizzato. Carpe e onde mantengono il proprio movimento. La lettura dei colori dei tasti evita di copiare tutte le preferenze durante il disegno. Le misure si calcolano una sola volta per gruppo di tasti in ogni fotogramma.

In **Aspetto → Pillole → Pillole delle azioni** scegli **Classica** (iniziale) o **Liquid Glass**. Tocca il comando sotto l’anteprima per alternare promemoria, evento e telefonata. Puoi scegliere anche la luce e il Pulse delle azioni. Di base la luce segue le altre pillole. Velocità e intensità restano comuni. Trovi i colori delle singole funzioni in **Azioni dalla frase → Colori indipendenti dal tema**. Le impostazioni della superficie di Incolla restano separate. La lente può campionare solo i fondi illustrati della tastiera. Nessun nuovo permesso.

## Verifiche

385 test superati in 42 classi, nessuno saltato. Il [rapporto](TEST-0.7.39.json) include metodi e misure dei singoli giri. La nuova suite copre 124 fotogrammi durante l’apertura e la chiusura in chiaro e scuro, 30.000 tocchi sintetici in 3.000 disegni a due larghezze e tre frequenze simulate, tavolozze precedenti, stili e colori delle azioni, assistente e indipendenza da Incolla. Con Koi chiaro fermo e tastiera unita sono identici tutti i 171.120 pixel dell’area dei tasti confrontata sull’emulatore.

## Prova di digitazione

Aggiornamento dalla 0.7.38 effettuato sull’emulatore Android 16 a 60 Hz con GPU host, 620 × 1120. Prima installazione invariata. Tema e selezione della tastiera conservati. L’emulatore è passato dalla 0.7.38 alla candidata intermedia, poi a quella finale con la stessa firma. Provato il selettore delle azioni. Misure gfxinfo del processo nella ricerca delle impostazioni Android con Koi chiaro, senza compilazione concorrente. Per ogni giro azzeramento dei contatori prima dei tocchi e lettura dopo tre secondi di assestamento.

| Serie | 0.7.38 in ritardo | 0.7.39 in ritardo |
| --- | --- | --- |
| Due giri di 12 tocchi | 7/404 (1,73%) | 15/402 (3,73%) |
| Sei raffiche di 48 tocchi | 91/1653 (5,51%) | 160/1658 (9,65%) |

Ogni raffica ripete quattro volte la sequenza di quattro lettere, due cancellazioni, due lettere e quattro cancellazioni. Secondo confronto con le stesse coordinate. Per la ripetizione si è ripartiti da una nuova installazione di prova della 0.7.38. Sulla 0.7.39 si è ripetuto a processo già attivo. Nella serie con pausa il comando di automazione ha atteso 45 ms dopo ciascun tocco, oltre al tempo di invio. La frequenza effettiva non è fissa.

| Serie supplementare | 0.7.38 in ritardo | 0.7.39 in ritardo |
| --- | --- | --- |
| Altri due giri di 12 tocchi | 3/411 (0,73%) | 3/410 (0,73%) |
| Altre sei raffiche di 48 tocchi | 97/1537 (6,31%) | 83/1565 (5,30%) |
| Totale delle dodici raffiche senza pause | 188/3190 (5,89%) | 243/3223 (7,54%) |
| Sei raffiche di 48 con pausa minima | 44/2432 (1,81%) | 38/2430 (1,56%) |

Per simulare il passaggio effettivo alla versione pubblica abbiamo poi aggiornato direttamente la 0.7.38 appena misurata alla 0.7.39 finale. Anche in questo caso prima installazione e IME selezionata sono rimaste invariate. Stesso ordine delle prove, senza compilazioni intermedie.

| Prima e dopo l’aggiornamento diretto | 0.7.38 | 0.7.39 |
| --- | --- | --- |
| Due giri di 12 tocchi | 3/411 (0,73%) | 3/402 (0,75%) |
| Sei raffiche senza attese | 97/1537 (6,31%) | 128/1550 (8,26%) |
| Sei raffiche con pausa di 45 ms | 44/2432 (1,81%) | 40/2410 (1,66%) |

Su tutte le raffiche da 48 tocchi senza attese, la 0.7.38 ha dato 188/3190 (5,89%) e la versione finale 371/4773 (7,77%). Con 45 ms di pausa si passa da 44/2432 (1,81%) a 78/4840 (1,61%). Sono campioni di numerosità diversa. I risultati variano e non provano un miglioramento generale. Con la pausa il campo è risultato vuoto dopo 6/6 sequenze sulla 0.7.38 e 12/12 sulla 0.7.39. Senza attese sono rimaste lettere su entrambe le versioni. Il filtro dei tocchi ravvicinati entro 12 ms nello stesso punto può contribuire, ma la causa non è confermata. Il filtro resta invariato. Il test a punti alternati riportato sotto suggerisce che da solo non spiega il problema.

Ulteriore prova di controllo sulla sola 0.7.39, separata dai totali. Azzerando il campo prima di ogni raffica, senza pause fra i tocchi il campo è tornato vuoto 0/6 volte, con 150/1529 (9,81%) fotogrammi in ritardo (clean39). Aggiungendo una pausa di 20 ms prima delle sole cancellazioni il campo è tornato vuoto 6/6 volte, con 162/1744 (9,29%) fotogrammi in ritardo (del39). Infine, senza pause ma alternando due punti del tasto Cancella a 49 pixel di distanza, il campo è tornato vuoto 1/6 volte, con 152/1513 (10,05%) fotogrammi in ritardo (vary39). I tempi aggiunti riguardano il comando di test. Non è stato aggiunto alcun ritardo nella tastiera. Il controllo del campo finale non certifica ogni carattere intermedio. I risultati non isolano la causa fra gestione del tocco, carico e aggiornamento della ricerca da parte dell’app ospite.

Percentuali calcolate sui totali dei fotogrammi. Una candidata intermedia ha totalizzato 128/1.651 (7,75%) nelle sei raffiche ed è stata scartata. La misura originale di 13/205 (6,34%) era una singola osservazione su 12 tocchi. Le misure includono tutto il processo e risentono della variabilità dell’emulatore. Non misurano il tempo per singolo tasto. Il Fold fisico resta da verificare a 120 Hz, anche con le aperture trasparenti personalizzate.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.39-da-0.7.38.patch) alla 0.7.38 pulita oppure eseguire `python tools/restore_0739.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `54d1401e7775c9a1830dfc5f0055aeb97c4e2a80`. Confrontati 2.258 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave di firma resta esterna.

## Consegna

APK firmato del pacchetto it.keyant.keyboard, versione 0.7.39 (166). Verificati integrità ZIP, allineamento a 16 KB e certificato compatibile con la 0.7.38. [Impronte del pacchetto](../releases/KeyAnt-0.7.39.json).

Pubblicata in anteprima su GitHub Releases (stabile 0.7.38) con tag v0.7.39. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229397174 byte, SHA-256 `3c9aa248bcb030f8f4e4cfffce6f3231bc572876d4c9a0de21fbe1e260174d24`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.38 e allineamento a 16 KB. Installazione sul telefono non verificata.
