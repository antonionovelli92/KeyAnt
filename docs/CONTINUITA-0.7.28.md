# KeyAnt 0.7.28

**[Scarica KeyAnt 0.7.28 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.28/KeyAnt-0.7.28.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

In **Sfondo e trasparenza → Livello del fondo** trovi due varianti di iOS Liquid Glass.

- **Aurora** conserva il vetro della 0.7.27 e le regolazioni già salvate. Se ti piace quello che vedi, puoi lasciare tutto com’è.
- **Prisma** aggiunge riflessi curvi e lascia passare più colore vicino al bordo. Sulle immagini di fondo del Maker la lente deforma il disegno sotto i tasti. Nelle altre app interviene la sfocatura di sistema, senza acquisire lo schermo.
- Puoi provare Prisma e tornare ad Aurora anche con i comandi «attiva Prisma» e «ripristina Aurora». I due profili ricordano separatamente le tue regolazioni.

## Come confrontarli

Prisma parte con fondo al 38%, tasti al 40%, sfocatura a 8 dp e riflessi al 75%. Le percentuali sono comuni a chiaro e scuro. Per vedere come lavora la lente scegli un’immagine con linee o forme riconoscibili nello sfondo del Maker e varia i riflessi fra 0 e 100%. La geometria dei tasti e le lettere restano ferme.

![Aurora a sinistra e Prisma a destra, sopra in chiaro e sotto in scuro](VETRO-0.7.28.png)

Confronto sintetico su sfondo esterno simulato. Osserva gli angoli superiori. La deformazione del Maker si verifica separatamente con una griglia di prova.

## Resa e limiti

Aurora conserva l’identificatore originale. Il profilo automatico di iOS Liquid Glass rimane invariato. Prisma agisce sul fondo, senza modificare dimensioni, tasti, suoni o animazioni di pressione. Per le immagini del Maker e i temi illustrati supportati KeyAnt ridisegna il fondo su una griglia 64 × 40, con una texture riutilizzabile fino a 264 × 168 pixel. Sulla finestra di un’altra app il sistema compone le superfici. Il bordo di Prisma modula luce e trasparenza, ma il contenuto dell’altra app non viene letto né deformato.

[Android può sospendere la sfocatura tra finestre](https://source.android.com/docs/core/display/window-blurs), anche per risparmiare batteria. Se la sfocatura manca, KeyAnt porta il fondo almeno a 216 su 255 e conserva i riflessi. Per una resa simile con sfocatura attiva si può provare l’opacità all’85%. Il comando per disattivare le trasparenze resta prioritario.

## Ripresa e build

Pacchetto it.keyant.keyboard, versione 0.7.28, codice 155. Albero sorgenti `26627c5eff9c1f44dc355c36e86b5b245e8ac62e`. La patch è stata ricostruita e verificata a partire dall’archivio originale.

Applicare la [patch](../patches/KeyAnt-0.7.28-da-0.7.27.patch) alla 0.7.27 pulita oppure eseguire `python tools/restore_0728.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) usando `gradle/keyant-0728.gradle`. Firma esterna. Ripetere la verifica anonima del download completo per ogni nuova versione autorizzata.

## Prove

[Rapporto dei test](TEST-0.7.28.json) con 890 metodi distinti in 108 classi, compresi tutti gli 883 della 0.7.27. Prima esecuzione con 889 metodi. Dopo l’aggiunta della lente locale sono stati eseguiti 97 metodi in 12 classi, incluso il nuovo controllo sulla deformazione. L’elenco usa il risultato più recente per classe. Nessun errore o test saltato in queste due esecuzioni. Stress711 ha superato altre 18.048 verifiche sintetiche su calendario e scrittura.

- Su Android simulato con Robolectric, controllo del fondo e dell’anteprima a 320, 400 e 760 px, con 25.920 campioni di opacità. Disponibilità della sfocatura simulata.
- Dopo 24 ritorni da Prisma ad Aurora, stessa immagine di partenza. Confrontando i due riquadri di Vetro leggero della 0.7.27 con quelli di Aurora della 0.7.28 nelle immagini di prova, nessun pixel differente.
- Cinque larghezze per verificare la continuità dell’ordine dei punti e la simmetria della lente. Sulla mira a righe del Maker la riga a 12 px arriva vicino a 5 px al massimo effetto, con il centro stabile. Verificati anche i limiti dei cursori, il ritorno al fondo solido, le preferenze e i comandi di Ant.

APK da 229331638 byte, SHA-256 `610060e1e13392a7fa13dfb613f7cf3a21a5fac5bd539daca82649e577b7d612`. [Metadati della firma e della patch](../releases/KeyAnt-0.7.28.json). Permessi invariati dalla 0.7.27.

Aggiornamento dalla 0.7.27 riuscito su emulatore Android 16 x86_64. Con la tastiera virtuale attiva anche in presenza di quella fisica simulata, quattro tocchi sul tema iniziale hanno scritto «wifi» nella ricerca delle impostazioni. Sono comparsi risultati e suggerimenti. Restano da verificare la resa ottica su One UI e la gestione del risparmio energetico su un dispositivo fisico.

## Consegna verificata

Il 31 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.28/KeyAnt-0.7.28.apk) da GitHub Releases ha restituito HTTP 200 senza login né cookie, seguendo solo reindirizzamenti HTTPS. Scaricato il file completo, verificati dimensione e SHA-256 identici all’originale, allineamento a 16 KB, pacchetto, versione e codice. Le firme v2 e v3 sono valide e il certificato coincide con quello della 0.7.27. L’installazione sul dispositivo fisico resta da confermare.
