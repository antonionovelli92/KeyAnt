# KeyAnt 0.7.42

**[Scarica KeyAnt 0.7.42 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.42/KeyAnt-0.7.42.apk)**

Con **Koi · Giardino d’acqua** scegli **Aspetto › Barra delle icone › Tema corrente** per estendere lo stagno dietro le icone e i suggerimenti. Le onde e i pesci possono attraversare la prima fila di tasti.

Con una barra diversa, per esempio Liquid Glass, lo stagno resta sotto. Sulle altre tastiere la barra Koi aggiunge solo un velo azzurro semitrasparente.

**Dettatura**. L’onda rimane visibile durante le brevi ripartenze del riconoscitore. Le trascrizioni parziali inserite nel campo aggiornano il testo senza ricostruire i controlli dell’onda.

## Comportamento

- Con la barra Koi completa lo stagno viene disegnato una sola volta nella cornice comune. Le coordinate dei tasti rimangono invariate. La fascia superiore sfuma il contrasto sotto le etichette. Le scelte manuali e la modalità solo icone rimangono disponibili. Non occorre cambiare le preferenze di chi ha già Tema corrente.
- La barra Koi abbinata ad altri temi applica una tinta al 50% sulla base esistente. La visibilità dell’app sottostante dipende ancora dalla trasparenza della base. La fascia di navigazione Android non viene modificata.
- Nei passaggi da ascolto a riavvio del riconoscitore, l’indicatore visivo attende al massimo 480 ms prima di mostrare un tentativo prolungato. Stop, errore e consegna del risultato non aspettano. Nessuna nuova autorizzazione. Il lampeggio segnalato sul dispositivo non è stato registrato, per cui resta da confermare se questo intervento lo risolve in tutti i casi.

## Verifiche

- [413 test in 46 classi](TEST-0.7.42.json), tutti superati. Inclusi 1.500 cicli simulati ascolto e riavvio nella pillola, attesa prolungata, stop, chiusura, 640 fotogrammi di prova su quattro larghezze e due palette, 90 variazioni di altezza e 32 combinazioni di tema e barra.
- Emulatore Android 16, aggiornamento dalla 0.7.41. Confronti visivi della ricerca con icone e suggerimenti, chiaro e scuro, dimensioni compatte e larghe durante lo sviluppo. Provati sulla build finale Koi con Liquid Glass e Giroscopio con barra Koi, poi ripristinato Tema corrente.
- Sulla versione finale, 6 serie di 48 tocchi di scrittura e cancellazione nella ricerca delle impostazioni Android, con tre secondi di assestamento per serie. Verificati finestra e campo vuoto dopo ogni serie. Android gfxinfo ha segnalato 3 fotogrammi in ritardo su 1.523 (0,20%). Una prova precedente che aveva cambiato schermata è stata esclusa. La misura riguarda la digitazione in emulazione, non la dettatura né il Fold fisico.
- Sul Fold fisico restano da verificare la fluidità a 120 Hz e la dettatura prolungata col riconoscitore in uso. Il problema separato di avvio prima dello sblocco osservato sulla 0.7.40 non è oggetto della versione.

## Ricostruzione

Applicare la [patch](../patches/KeyAnt-0.7.42-da-0.7.41.patch) alla 0.7.41 pulita oppure eseguire `python tools/restore_0742.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `6c9de4450cbd6bf734abaa4dc8a84d1b926d78da`. Confrontati 2.263 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave resta esterna.

Pacchetto it.keyant.keyboard, versione 0.7.42 (169). [Firma e integrità](../releases/KeyAnt-0.7.42.json).

Pubblicata su GitHub Releases con tag v0.7.42. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229429942 byte, SHA-256 `5b7485700461b24dd3a9544f5f0ee61a084038edb44ff9555b68975595b40ece`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.41 e allineamento a 16 KB. Installazione sul telefono non verificata.
