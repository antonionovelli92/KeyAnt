# KeyAnt 0.7.5 — accenti e suggerimenti contestuali

## Interventi

- Riparato il filtro delle iniziali: `e/è/é`, `a/à`, `i/ì`, `o/ò`, `u/ù` restano alternative della stessa lettera. Le iniziali estranee come `B → H` continuano a essere escluse. Una sola lettera non autorizza una sostituzione automatica.
- Dopo `come`, `dove`, `chi`, `quanto` e `non`, la composizione `e` può offrire `è` senza pressione lunga. Le frasi complete riconosciute, per esempio `come e stato `, rientrano nella correzione contestuale già attivabile/disattivabile. Le congiunzioni ambigue rimangono inalterate.
- Il suggerimento grammaticale conserva l'oggetto che identifica il suffisso originale e la grafia di ciascuna parola. Prima una trasformazione di maiuscole/minuscole creava un nuovo oggetto e perdeva questa associazione. La scelta sostituisce il suffisso verificato; un doppio tap sullo stesso oggetto consumato non inserisce di nuovo la frase. Un suffisso non più presente non viene cancellato.
- I termini specialistici e i prestiti generici integrano le proposte del dizionario senza scavalcarle né disabilitare una correzione già attendibile. `famr → fame` può quindi restare correggibile anche quando il lessico aggiuntivo trova `Faraday`. Le alternative rimangono nel menu dei suggerimenti.
- Continuazioni grammaticali locali dopo ausiliari frequenti: per esempio `come è stat… → stato/stata`, `ho fat… → fatto`. Sono proposte esplicite, non espansioni su spazio. Le scorciatoie personali e le abitudini già apprese conservano la precedenza.
- Un predicato corretto già completo, come `è stanco`, non viene trasformato in un altro tempo solo per un punteggio lessicale superiore. I nomi propri estranei non sostituiscono automaticamente una parola minuscola; resta disponibile la normale correzione della sola maiuscola, come `antonio → Antonio`.
- Con contesto italiano riconoscibile, le previsioni della parola successiva scartano un piccolo insieme di parole funzionali inglesi estranee (`has`, `is`, ecc.). Restano prestiti, nomi, parole personali esplicite e frasi inglesi. La preferenza di coerenza linguistica resta rispettata.

## Ambito e prove

La correzione opera sul dispositivo; nessuna chiamata a un modello di rete durante la digitazione. Sono regole grammaticali limitate integrate con i dizionari e la memoria esistenti, non comprensione universale del messaggio o del destinatario.

La ricostruzione della versione precedente ha consentito di riprodurre i problemi prima della modifica. Le verifiche includono il percorso reale `Suggest`, la scelta con un `InputConnection` di un `EditText`, testi ambigui e inglesi, preferenze, parole personali, sequenze native di tocchi rapidi e render Android della barra e della pressione/rilascio. Nel test di sostituzione il metodo di integrazione dell'IME è sostituito da un ponte esplicito verso l'EditText: non è una sessione WhatsApp reale.

Non sono stati cambiati temi, geometrie, soglie della calibrazione o animazioni di pressione. Il controllo dei tocchi sintetici verifica consegna/ordine e rilascio, non la precisione delle dita né gli FPS su telefono. I video sono stati analizzati localmente; non vengono pubblicati insieme a testi, notifiche o statistiche personali.

## Confronto tecnico e prossimi passi

La documentazione pubblica del riferimento distingue adattamento locale dei bersagli invisibili, suggerimenti appresi e una modalità rapida che riduce gli effetti grafici. Non rende disponibile il suo algoritmo e non prova un vantaggio misurabile sul nostro dispositivo. KeyAnt mantiene le soglie conservative e i bersagli visibili coerenti, senza imitare un algoritmo non pubblicato o disattivare automaticamente gli effetti preferiti.

Fonti consultate il 6 dicembre 2026:
- https://nukeyapp.com/docs/nukey-adapt
- https://nukeyapp.com/docs/autocorrect-and-suggestions
- https://nukeyapp.com/docs/nuke-mode

Roadmap: validare sul dispositivo la qualità delle proposte e il numero di correzioni annullate; ampliare i casi linguistici solo con frasi riproducibili e controesempi; misurare frame time/latenza su dispositivo prima di modificare rendering o soglie di tocco. Non trattare cancellazioni/tocchi come percentuale di errori.

Due vecchi test del catalogo imponevano totali fissi di 271 temi e 84 sfere, superati dagli aggiornamenti precedenti (cataloghi invariati in questa versione). I controlli ora consentono aggiunte e verificano unicità, corrispondenza delle etichette e presenza delle identità storiche; rimangono le verifiche su risorse, contrasto e rendering.

I risultati numerici, le verifiche APK e il rollback sono nel checkpoint GitHub di questa versione.
