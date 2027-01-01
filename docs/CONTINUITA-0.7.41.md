# KeyAnt 0.7.41

**[Scarica KeyAnt 0.7.41 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.41/KeyAnt-0.7.41.apk)**

In **Aspetto** trovi subito Temi, Trasparenze, Barra delle icone e Pillole. La lente scorre dalla luna al sole passando per un’eclissi. Nei temi e in MakerAnt il centro segue Android. In Liquid Glass mostra insieme le due anteprime e modifica solo il cursore che tocchi.

**Pillole** separa Appunti e codici da Azioni. Classica, Vetro e Goccia sono disponibili in entrambe le schede. L’opzione delle azioni chiamata Liquid Glass nella 0.7.40 si chiama ora Goccia e mantiene la resa precedente. Per provare promemoria, evento e telefonata usa il pulsante sotto l’anteprima. La prova non salva eventi e non avvia chiamate.

In **Barra delle icone** scegli Tema corrente per seguire la tastiera. La scelta manuale resta disponibile. Ricerca e ANT riconoscono i nuovi controlli.

## Percorsi e comportamento

- **Aspetto › Trasparenze › Livello del fondo › Liquid Glass**. Tocca o trascina la lente. La posizione centrale mostra scuro a sinistra e chiaro a destra. Quando i due valori differiscono li vedi nello stesso ordine. Il ripristino agisce sul profilo selezionato o su entrambi se sei al centro. Le miniature nel selettore del fondo sono indicative. Il sistema può limitare la sfocatura delle altre app.
- **Aspetto › Trasparenze › Personalizzato**. Il controllo unificato usa una sola opacità per base, fondo barra e fascia inferiore. Le icone hanno un cursore separato. I pulsanti di sistema sono gestiti da Android. La barra inferiore aggiuntiva di KeyAnt resta facoltativa.
- **Aspetto › Pillole › Azioni**. Apri anche da Gesti e strumenti › Azioni dalla frase. La destinazione dei promemoria e il calendario rimangono nella pagina funzionale. Colori delle singole azioni e dell’esito, lente, luci e Pulse si regolano nella pagina grafica. Come gli appunti eredita luce e Pulse. Scegli una luce autonoma per avere i cursori delle azioni. La dimostrazione ripete la transizione della pillola reale quando le animazioni sono abilitate.
- **ANT**. Prova «Metti tema corrente sulla barra delle icone», «Metti Goccia sulle pillole delle azioni», «Metti blu sulla pillola degli eventi», «Porta velocità Pulse azioni al 74%» e «Imposta sfocatura Liquid Glass entrambe a 8 dp». La ricerca trova anche «sole luna», «pillola funzionale» e «incolla GIF OTP».

## Verifiche

- [406 test in 45 classi](TEST-0.7.41.json) superati, nessun errore o test saltato. Le 12 prove nuove includono 14.000 aggiornamenti simulati delle luci, comandi ANT, ricerca, corrispondenza tra tema e barra, indipendenza dei profili e anteprime senza scritture.
- Aggiornamento dalla 0.7.40 su emulatore Android 16. Verifiche dell’interfaccia durante lo sviluppo in formato compatto e largo, ricerca e collegamento dalla pagina delle azioni. Sull’APK finale verificati anteprima con Koi, 32 tocchi alternati tra le schede, 12 trascinamenti e confronto dei due profili. Nessun nuovo arresto registrato durante queste prove.
- Da verificare sul Fold fisico la resa a 120 Hz nelle due configurazioni. Sulla 0.7.40 in emulazione è stato osservato un arresto prima del primo sblocco nell’accesso alla memoria email. La 0.7.41 non interviene su questo percorso e il test di aggiornamento a dispositivo sbloccato non lo copre.

## Ricostruzione

Applicare la [patch](../patches/KeyAnt-0.7.41-da-0.7.40.patch) alla 0.7.40 pulita oppure eseguire `python tools/restore_0741.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `c967ec75d35251e1a1c4b13a1ee9bbdd2a60b381`. Confrontati 2.262 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave resta esterna.

Pacchetto it.keyant.keyboard, versione 0.7.41 (168). [Firma e integrità](../releases/KeyAnt-0.7.41.json).

Pubblicata su GitHub Releases con tag v0.7.41. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229429942 byte, SHA-256 `3dc3a6060c6fa9ba973ca574f70f0b2fc646ec27804dbab6f059d1c8ad3fa20b`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.40 e allineamento a 16 KB. Installazione sul telefono non verificata.
