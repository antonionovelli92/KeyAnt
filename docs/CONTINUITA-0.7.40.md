# KeyAnt 0.7.40

**[Scarica KeyAnt 0.7.40 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.40/KeyAnt-0.7.40.apk)**

Correzione per la scrittura veloce quando si cancella parte di una parola e si ricomincia subito a digitare. KeyAnt riconosce le conferme in ritardo dell’app e riduce le attese sul tasto Cancella. Restano invariati Koi, le altre animazioni, le pillole e i temi.

In 18 raffiche senza pause aggiunte, nella ricerca delle impostazioni su emulatore Android 16 a 60 Hz i fotogrammi in ritardo sono passati da 371/4773 (7,77%) a 106/4797 (2,21%). Il campo è tornato vuoto dopo ognuna delle tre serie. Il risultato sul Fold fisico a 120 Hz resta da verificare.

## Diagnosi e correzione

Il problema si riproduceva anche con un campo nativo quando si ritardava la sua risposta. Una traccia su emulatore con input sintetici ha mostrato tutti i 48 tocchi e le 24 cancellazioni. Una singola richiesta getSelectedText ha impiegato 220 ms. Dopo una cancellazione da quattro a tre caratteri, la notifica precedente da tre a quattro arrivava quando la tastiera si aspettava già tre. Il controllo precedente trattava il cambio di direzione come un movimento esterno. Il conseguente ripristino poteva far perdere la sincronizzazione fra la parola in composizione e il cursore. Non è stato modificato il filtro dei tocchi.

La coda conserva in memoria fino a 32 posizioni e intervalli di composizione per al massimo 750 ms di validità, senza caratteri. Si azzera al cambio di campo, ai movimenti non riconosciuti e alle selezioni. Durante una composizione recente e coerente si evita la lettura sincrona della selezione per ogni cancellazione. Per selezioni note, modifiche al centro di parola e stati incerti rimangono i controlli dell’editor. Nessuna attesa aggiunta, nessuna riduzione della frequenza di disegno. La compilazione diagnostica usata sull’emulatore era separata.

## Prove

394 test in 44 classi, nessun errore o test saltato. Incluse 120.000 conferme di composizione simulate su 10.000 sequenze con inversioni di direzione, callback accorpati, selezioni avanti e indietro, riavvio del campo e limiti della coda. Restano nella suite le prove grafiche su Koi e tastiera divisa. Confronto con [misure precedenti](TEST-0.7.39.json) e [dati dei singoli giri](TEST-0.7.40.json).

### Ricerca Android con Koi chiaro

| Prova | 0.7.39 | 0.7.40 |
| --- | --- | --- |
| 6 giri brevi da 12 tocchi | 21/1214 (1,73%) | 24/1202 (2,00%) |
| 18 raffiche, nessuna pausa aggiunta | 371/4773 (7,77%) | 106/4797 (2,21%) |
| 6 raffiche ripartendo da vuoto | 150/1529 (9,81%) | 33/1595 (2,07%) |
| 45 ms aggiunti dopo ogni tocco, 12 giri prima e 6 ora | 78/4840 (1,61%) | 20/2482 (0,81%) |

I tempi sono di tutto il processo KeyAnt secondo dumpsys gfxinfo. Ogni giro comprende tre secondi di assestamento. Le tre serie iniziano con due brevi giri di 12 tocchi, esclusi dalle 18 raffiche. Ogni raffica da 48 tocchi ripete quattro volte la sequenza di quattro lettere, due cancellazioni, altre due lettere e quattro cancellazioni. I comandi input tap sono consecutivi, con il tempo di esecuzione proprio dell’emulatore. Non si tratta di una misura della latenza del singolo tasto. Il valore massimo fra le 18 raffiche della 0.7.40 è 12.09%. Le prove precedenti provengono dal rapporto della 0.7.39. Nelle sei prove senza pause con controllo indipendente del campo si passa da 0/6 a 6/6 campi vuoti. Scartate le prove senza fotogrammi col campo aperto e tastiera nascosta dopo la reinstallazione.

### Campo di prova nativo

EditText a riga singola, azione di ricerca. Il campo simula lavoro sul thread grafico in onTextChanged. Per 48 tocchi si verificano quattro ripetizioni delle lunghezze 1, 2, 3, 4, 3, 2, 3, 4, 3, 2, 1, 0. Per 96 tocchi si ripete otto volte. Il controllo del contenuto verifica inoltre ogni prefisso atteso dopo s, i, c, o, due cancellazioni, o, r e quattro cancellazioni. Queste prove includono carico variabile del PC e contano la correttezza separatamente dalle misure grafiche. Durante le prove da 96 tocchi si compilava anche la suite sul PC. I fotogrammi in ritardo sono stati 274/2303 (11,90%) a 40 ms e 238/2352 (10,12%) a 60 ms. Non sono misure isolate del costo di Koi.

| Ritardo dell’app | Giri corretti 0.7.39 | Giri corretti 0.7.40 |
| --- | --- | --- |
| 0 ms | 6/6 | 6/6 |
| 25 ms | 2/6 | 6/6 |

La prova aggiuntiva del contenuto sulla 0.7.40 ha superato 12 giri da 48 tocchi. Con carico concorrente e 96 tocchi per giro, a 40 ms le lunghezze hanno coinciso in 4/4 giri e a 60 ms in 4/4. I campi sono tornati vuoti rispettivamente in 4/4 e 4/4 giri.

## Riproduzione e consegna

Applicare la [patch](../patches/KeyAnt-0.7.40-da-0.7.39.patch) alla 0.7.39 pulita oppure eseguire `python tools/restore_0740.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `d5c157f395874585d171b0619c6a80de38eadcfc`. Confrontati 2.259 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave resta esterna.

Pacchetto it.keyant.keyboard, versione 0.7.40 (167). Passaggio diretto da 0.7.39 su emulatore con selezione della tastiera conservata. [Firma e integrità](../releases/KeyAnt-0.7.40.json).

Pubblicata su GitHub Releases con tag v0.7.40. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229397174 byte, SHA-256 `67715fef3d4efcfa41633221caaaa2951b3470f333cc9a1d7d234601a12633e3`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.39 e allineamento a 16 KB. Installazione sul telefono non verificata.
