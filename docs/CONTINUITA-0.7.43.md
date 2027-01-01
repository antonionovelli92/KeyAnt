# KeyAnt 0.7.43

**[Scarica KeyAnt 0.7.43 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.43/KeyAnt-0.7.43.apk)**

**Aspetto e temi**. Una lente segue la categoria selezionata. I nomi e le modalità dei temi hanno righe separate. **Mostra temi originali** cambia solo la galleria e la prova a schermo intero. Sotto le schede, **Usa aspetto originale** applica lo stile del tema alla tastiera. Spegnilo per riavere le regolazioni personali sul tema selezionato, anche se nel frattempo lo hai cambiato. Suono, vibrazione, dimensioni e modalità chiara o scura rimangono indipendenti. Apri **Aspetto del tema** per gli interruttori in vetro e i collegamenti a colori, luci e suoni.

Con **Koi · Giardino d’acqua** vai in **Aspetto › Barra delle icone › Tema delle icone** e scegli **Tema corrente**. Lo stagno ora prosegue dietro i suggerimenti anche con **Solo icone**. Una barra scelta a mano resta separata. La barra Koi su un’altra tastiera applica soltanto la tinta.

**Immagini**. Se il campo rifiuta l’immagine, puoi scegliere **Copia e incolla con Android**. Questa azione sostituisce gli appunti. Controlla se è comparso l’allegato. Da Android 10 puoi anche scegliere **Salva una copia in Galleria** e allegarla con **+** da Immagini/KeyAnt. L’app ricevente decide quali allegati accettare.

Durante scrittura e cancellazioni rapide la tastiera segue le conferme dell’editor anche se arrivano in ritardo. La tastiera rinvia l’apertura degli archivi personali al primo sblocco. Durante la dettatura gestisce le ripartenze consecutive del riconoscitore senza prolungare l’attesa dell’indicatore.

## Aspetto

Il selettore delle categorie mantiene visibili anche le voci accanto a quella scelta. Le due estremità della lente scorrono con tempi diversi e le schede entrano insieme senza sovrapporre due gallerie. È possibile scorrere manualmente, toccare una categoria o aprire l’elenco. Cambiare categoria non applica il tema.

In **Aspetto del tema** le righe con interruttore usano il cursore in vetro, i collegamenti hanno un’intera riga toccabile e le frecce indicano l’apertura. La selezione delle categorie è condivisa anche con i controlli di dimensioni, effetti e Maker.

**Mostra temi originali** isola galleria e prova a schermo intero. Si può confrontare la stessa pagina con e senza le proprie finiture. **Usa aspetto originale** è un’impostazione persistente, valida anche per il tema successivo. Sospende le personalizzazioni di fondo, colori, barra, luci e risposta visiva dei tasti. Spegnendola, la tastiera legge di nuovo le regolazioni salvate e la palette del tema scelto. Non cambia la modalità chiara o scura, il suono, la vibrazione, il layout o le funzioni. I controlli si trovano anche con la ricerca. L’assistente riconosce «attiva aspetto originale» e «disattiva aspetto originale».

## Che cosa cambia

- In un giro preliminare di scrittura casuale a 60 ms, due lettere sono rimaste nel campo dopo 96 tocchi. Una seconda prova con ritardo di 80 ms e una pausa aggiuntiva di 470 ms ha mostrato una perdita di sincronizzazione. Riproducendo gli stessi tempi, la vecchia coda scartava una conferma valida al 25° passaggio. La nuova verifica tiene conto dei progressi dell’editor, senza conservare il testo. Una seconda prova a regime ha evidenziato la perdita di una conferma dopo 70 invii e 37 risposte, seguita in emulazione da una rilettura bloccante di due secondi. Ora la coda conserva fino a 32 modifiche prima della prima conferma, fino a 128 se l’editor continua a rispondere. Dopo 750 ms senza progressi o 8 secondi di arretrato per un singolo elemento la cronologia scade. Spostamenti inattesi, selezioni o cambio di campo la invalidano. La coda memorizza solo posizioni e tempi. Il riconoscimento facoltativo delle azioni contestuali aspetta che l’editor abbia smaltito la coda prima di leggere la selezione.

- In 0.7.42 lo sfondo condiviso dipendeva dal disegno delle placche sotto le icone e dalla posizione esatta della barra. Ora viene deciso dall’abbinamento dei temi. Le onde si disegnano nella cornice comune senza ridisegnare i tasti per ogni increspatura. Verifica visiva in chiaro e scuro nella ricerca di un’app di prova.
- La pausa tra due ascolti mostra lo stato di riavvio dopo 480 ms dalla prima richiesta, anche con più notifiche consecutive. Stop ed errore restano immediati. Rimossa una seconda richiesta di disegno per l’onda di vetro.
- Prima dello sblocco l’avvio di KeyAnt poteva fallire aprendo la memoria personale. L’inizializzazione e l’ascolto degli appunti attendono lo sblocco. Nessun dato personale spostato nello spazio accessibile prima dello sblocco.
- In caso di rifiuto delle immagini, il pannello opzionale lascia il campo attivo per l’incolla di Android. Il pannello si chiude al cambio di sessione. In caso di eccezione durante l’invio si evita il secondo tentativo automatico perché l’allegato potrebbe essere già arrivato. Nessun nuovo permesso.

## Verifiche

- [Rapporto della suite](TEST-0.7.43.json) con 433 test in 48 classi. Inclusi 280.288 aggiornamenti simulati di composizione, 1.500 cicli di riavvio del riconoscitore e 24.000 livelli audio con 1.200 disegni dell’onda.
- In emulazione Android 16 il blocco all’avvio è stato riprodotto con la 0.7.42. Tre riavvii con password su una build di sviluppo 0.7.43 hanno mostrato la tastiera prima dello sblocco e consentito l’accesso senza crash.
- Sei prove di incolla sull’APK firmato con immagini sintetiche. Verificata la decodifica 320 × 210 via PNG, conversione JPEG, incolla di Android dopo rifiuto e incolla senza formati dichiarati. Verificati anche creazione di un file nella cartella della galleria e annullamento. I risultati riguardano un editor di prova. Il progetto remoto in Codex e il dispositivo fisico restano da verificare.
- La prova di confronto SQL senza indice e senza aggiornamento asincrono ha restituito una lista vuota sotto carico. Il limite di 40 ms è invariato. La prova originale è poi passata senza cambiare la soglia, insieme a un controllo separato del percorso di aggiornamento dell’editor. [528 confronti](../tools/Delay743Test.java) su 44 ricerche ripetute 12 volte con cache svuotata, 400 risposte immediate, 80 ritardi forzati recuperati una sola volta e 48 casi senza corrispondenze. [Simulazione con 50.000 parole e 150.000 collegamenti](../tools/Flow735Test.java) con 6.144 risposte immediate corrette su 6.144 e 768 scritture. Per ripetere queste due prove aggiungere i due file ai sorgenti di test nel pacchetto keyforma e selezionarne le classi con keyantTestClasses.

## Scrittura, cancellazione e riscrittura

Un editor di prova confronta ogni modifica con il testo atteso. Ogni ciclo contiene quattro lettere, due cancellazioni, due lettere e quattro cancellazioni. Le misure indicano i fotogrammi in ritardo rilevati da Android gfxinfo sul totale. Il ritardo della prima colonna viene introdotto nell’editor a ogni modifica.

| Ritardo | 0.7.42 completa | 0.7.43 completa | 0.7.43 solo icone scuro | 0.7.43 solo icone chiaro | 0.7.43 con PC sotto carico |
|---|---|---|---|---|---|
| 0 ms | 15/295 (5,08 %) | 33/286 (11,54 %) | 34/294 (11,56 %) | 66/285 (23,16 %) | 149/360 (41,39 %) |
| 20 ms | 0/263 (0,00 %) | 22/295 (7,46 %) | 26/312 (8,33 %) | 52/296 (17,57 %) | 188/377 (49,87 %) |
| 40 ms | 3/277 (1,08 %) | 4/275 (1,45 %) | 48/305 (15,74 %) | 58/302 (19,21 %) | 112/366 (30,60 %) |
| 60 ms | 3/168 (1,79 %) | 13/270 (4,81 %) | 14/236 (5,93 %) | 50/305 (16,39 %) | 137/336 (40,77 %) |
| Totale | 21/1003 (2,09 %) | 72/1126 (6,39 %) | 122/1147 (10,64 %) | 226/1188 (19,02 %) | 586/1439 (40,72 %) |

Queste misure della build di sviluppo precedono la revisione della galleria e la correzione della coda di conferme. Con la barra completa sono stati verificati 192 passaggi su 192 e poi altri 384 su 384 usando lettere casuali, cancellazioni e riscritture. Con Solo icone sono risultati corretti 384 passaggi su 384 senza compilazioni KeyAnt in parallelo e 384 su 384 nel giro sotto carico con attesa esplicita di apertura. Un giro preliminare ha avviato i tocchi dopo due secondi su una finestra aperta in 3,57 secondi. I log mostrano che i primi tocchi hanno raggiunto l’app anziché la tastiera. Serie esclusa, poi ripetuta tre volte con 288 passaggi corretti su 288. Durante le prove della 0.7.43 sul PC era attivo anche un altro emulatore, a differenza della misura iniziale sulla 0.7.42. La misura con PC sotto carico include anche la suite di test. Non è stato isolato il costo della nuova barra. I dati dell’emulatore non stimano le prestazioni del Fold a 120 Hz. Restano da verificare dettatura prolungata, continuità dello stagno sui due schermi e allegati in Codex.

## Controllo dell’APK finale

In una prova della galleria sulla build di sviluppo, prima delle correzioni alla coda e alle letture contestuali, nell’emulatore Android 16 abbiamo alternato rapidamente le categorie, provato la paginazione e controllato la galleria scura a 620 × 1120 e quella chiara a 1130 × 1240. Due e tre colonne rispettivamente. Abbiamo attivato l’aspetto originale sul Giroscopio, selezionato Koi e riavviato il dispositivo virtuale. L’interruttore era ancora attivo. Disattivandolo sono ricomparsi i colori personali su Koi. Durante l’avvio sotto carico un tocco ha causato un timeout di com.android.systemui. Abbiamo atteso la ripresa del sistema e ripetuto la navigazione. Ripristinate le dimensioni iniziali, verificata la barra dei suggerimenti durante la scrittura.

Su quella build preliminare la prova sotto carico con l’emulatore appena riavviato ha registrato 563/681 fotogrammi in ritardo nella sequenza di riferimento e 862/1056 nella sequenza casuale. Dopo il riavvio del processo di emulazione le percentuali sono cambiate sensibilmente a parità di APK. Nella serie rapida a 60 ms si è riprodotto il limite delle 32 conferme. Nella serie a 95 ms quella build preliminare ha avuto un ANR di KeyAnt e la lettura del registro dopo tre secondi riportava solo 94 modifiche. La prima correzione ha superato tutti i 1.056 passaggi ma con una lettura oltre due secondi a 95 ms. Sull’APK finale il controllo con lettere casuali lascia nove secondi all’editor rallentato dopo l’ultimo tocco per completare la coda, senza rallentare né distanziare i tocchi.

Ripetute le sei prove sugli allegati. Con la barra completa, senza compilazioni KeyAnt in parallelo, l’editor ha ricevuto il contenuto previsto dopo ciascuno dei 192 tocchi della sequenza di riferimento e dei 384 tocchi con lettere casuali, cancellazioni e riscritture. Fotogrammi in ritardo rispettivamente 60/1139 (5,27 %) e 235/2945 (7,98 %). La prima misura include tre secondi di animazione dopo la scrittura, la seconda nove. Le percentuali non sono direttamente confrontabili. Nessun arresto anomalo o blocco ANR di KeyAnt rilevato durante queste prove.

Nell’editor con ritardi di 60, 80 e 95 ms per modifica e altri 470 ms di pausa dopo il 66° tocco, 288 passaggi su 288 corretti. Ripetendo due volte la prova a 60 ms senza pausa aggiuntiva, altri 192 passaggi corretti su 192. Su JVM un controllo aggiuntivo ha simulato 50.000 serie di 8–96 modifiche, con pause e conferme asincrone. Tutte le 2.596.383 conferme ordinate sono state riconosciute.

## Ricostruzione

Applicare la [patch](../patches/KeyAnt-0.7.43-da-0.7.42.patch) alla 0.7.42 pulita o eseguire `python tools/restore_0743.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `f1a3100f8ecbb83a899e254ee56300987663ffb7`. Confrontati 2.265 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave resta esterna.

Pacchetto it.keyant.keyboard, versione 0.7.43 (170). [Firma e integrità](../releases/KeyAnt-0.7.43.json).

Pubblicata su GitHub Releases con tag v0.7.43. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229450422 byte, SHA-256 `9f16826960e7a03386653f46ea50cb9976ea02a3cd4fb020c264a2b6d8729135`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.42 e allineamento a 16 KB. Installazione sul telefono non verificata.
