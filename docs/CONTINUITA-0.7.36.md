# KeyAnt 0.7.36

**[Scarica KeyAnt 0.7.36 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.36/KeyAnt-0.7.36.apk)**

Installa sopra la versione precedente. Il disegno dei tasti e le regolazioni dello sfondo restano invariati.

- In **Aspetto → Barra delle icone → Pillola degli appunti** puoi scegliere **Classica** (lo stile precedente), **Vetro** o **Goccia**. Con iOS Liquid Glass la scelta automatica è Goccia, negli altri temi è Classica. «Ripristina stile del tema» annulla la scelta manuale e conserva i cursori.
- Per una singola immagine copiata, KeyAnt può mostrare «Incolla immagine» mentre prepara la miniatura. Se il primo accesso agli appunti arriva troppo presto, riprova al ritorno del focus. La destinazione deve accettare il contenuto.
- Goccia mantiene fermi icona e testo. La rifrazione agisce sul disegno di anteprima e sulle immagini di sfondo compatibili di KeyAnt. Sopra altre app restano il bordo e la sfocatura disponibile sul dispositivo.

## Comportamento

La scelta automatica dipende dal profilo iOS Liquid Glass, anche se il profilo era già attivo al momento dell’aggiornamento. Il solo cambio del materiale del fondo non seleziona Goccia. L’opacità è indipendente dai tasti e condivisa fra Vetro e Goccia. I valori iniziali sono 74%, sfocatura di 2 dp e rifrazione al 78%. La modalità solida mantiene i valori salvati. Pulse regola la luce e il colore RGB può tingere il bordo. Le altre pillole conservano lo stile precedente.

Il caso riprodotto riguarda la finestra tra la notifica di copia e la disponibilità del file. La proposta provvisoria è limitata a una singola immagine esplicita, senza testo o intento allegato. Al tocco KeyAnt ricontrolla campo, connessione, età, identità della copia e protezioni. Se è pronta la copia locale usa il percorso abituale, altrimenti richiede Incolla al campo Android. Una richiesta rifiutata non consuma la proposta. La compatibilità dipende dall’editor. Le prove non attribuiscono a X una causa specifica.

## Verifiche

- 345 test in 38 classi con Gradle e Robolectric, zero fallimenti o esclusioni nella selezione. [Elenco e parametri](TEST-0.7.36.json). La matrice delle foto include 576 combinazioni simulate fra sei origini, otto destinazioni, quattro tipi e tre stili. Verificati anche passaggi fra temi, chiaro e scuro, ripristino, copia sensibile, codici, editor privati, suggerimenti, anteprime e GIF.
- [Controllo supplementare dei colori](../tools/PillColor736Test.java) con JUnit e le dipendenze della suite. 72 combinazioni di tema, stile, Pulse, RGB e colore. Il controllo confronta i pixel a riposo e verifica che la pianificazione si arresti al distacco.
- Su emulatore Android, aggiornamento sopra la 0.7.35 senza disinstallare, mantenendo la tastiera attiva. Controllati il selettore con le tre anteprime e i controlli di Goccia. Un’app di prova ha fornito un PNG sintetico con lettura ritardata di 900 ms. Osservata la proposta prima della miniatura e verificati dimensioni e colore della foto ricevuta dopo l’incolla. Verificato anche l’incolla di testo.
- Nessuna sessione su Fold fisico o sull’app X reale. Sul Fold controllare la copia tramite pressione prolungata, il passaggio a un’altra app e il comportamento con una seconda copia. Alcune app offrono un link al posto di un’immagine o non supportano l’inserimento.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.36-da-0.7.35.patch) alla 0.7.35 pulita oppure eseguire `python tools/restore_0736.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `932dc8436720a787d655974728e6f102e90dbcf1`. I 2.252 file controllati nella copia di compilazione coincidono. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave di firma resta esterna.

## Consegna

APK firmato del pacchetto it.keyant.keyboard, versione 0.7.36 (163). Verificati integrità ZIP, allineamento a 16 KB e certificato compatibile con la 0.7.35. [Impronte del pacchetto](../releases/KeyAnt-0.7.36.json).

Pubblicata su GitHub Releases con tag v0.7.36. Download integrale dal link diretto in apertura tramite curl, senza login o cookie, seguendo solo redirect HTTPS. HTTP 200, 229.352.118 byte, SHA-256 `395f54eede38a778b14c7642fed1de86b738a0cf3d1aac2fb5897a27a7221c32`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.35 e allineamento a 16 KB. Installazione sul telefono non verificata.
