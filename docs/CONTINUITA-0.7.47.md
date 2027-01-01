# KeyAnt 0.7.47

**[Scarica KeyAnt 0.7.47 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.47/KeyAnt-0.7.47.apk)**

**Koi a 120 Hz.** I pesci scorrono anche tra due passi della simulazione. Dopo una pausa ripartono dal primo tocco. Onde e sfondo seguono lo stesso fotogramma. Tasti, colori e disegno restano invariati.

**Temi animati.** La rotazione si arresta nello stesso punto anche quando cambia la cadenza. Da Android 15 la tastiera può chiedere una frequenza alta durante la risposta al tocco. Android decide la frequenza effettiva.

Si installa sopra la 0.7.46. [Test](TEST-0.7.47.json) · [Firma e integrità](../releases/KeyAnt-0.7.47.json) · [Patch](../patches/KeyAnt-0.7.47-da-0.7.46.patch)

## Cosa cambia

La simulazione di Koi conserva il passo fisso di 1/120 di secondo. A 120 Hz i tempi in millisecondi avanzano tipicamente di 8, 9 e 8 ms. Con la 0.7.46 in un test deterministico di un secondo, 40 dei 120 intervalli mostravano due immagini identiche. Il disegno ora usa tre pose temporanee riutilizzabili. Stima il passo seguente senza modificare lo stato fisico e interpola posizione, direzione, movimento della coda e curvatura. Non aggiunge un passo di ritardo e non riduce il dettaglio.

Dopo una pausa l'intervallo precedente al tocco viene escluso. Il tempo della scena Koi segue l'orologio di animazione di Android e non può tornare indietro rispetto all'ultimo input elaborato. Lo stesso istante guida la fascia superiore e le onde. La velocità dei temi rotanti decade fino alla soglia esatta di arresto.

Su API 35 e successive la superficie attiva dei temi animati, con accelerazione hardware, può esprimere la preferenza HIGH durante la scia del tocco. La preferenza viene tolta dopo la scia, al cambio di superficie o allo stop, rispettando le scelte esplicite preesistenti. Nessuna impostazione di sistema viene cambiata dall'app. La frequenza dipende dal dispositivo e dal sistema operativo. [Documentazione Android sulle frequenze adattive](https://developer.android.com/develop/ui/views/animations/adaptive-refresh-rate).

## Verifiche

- Suite di regressione del progetto con la selezione `tools/tests_0744.gradle`. Risultati per metodo nel rapporto JSON.
- Confronto delle immagini consecutive di Koi su canvas nativo dopo un tocco, senza sovrapporre le onde. Nessuna ripetizione su 60, 90, 120 e 144 intervalli nel primo secondo alle rispettive cadenze simulate. Controllate anche le pose a istanti comuni con diverse sequenze di fotogrammi, il tempo retrogrado e due riprese dopo inattività.
- Installazione come aggiornamento sulla 0.7.46 in emulatore Android 16, 620 × 1120, quattro CPU virtuali, GPU host. Nessuna differenza RGB nei 260.400 pixel della tastiera Koi e della fascia inferiore a riposo nella scena di controllo.

- Tasti sintetici alternati a cancellazioni in un editor di test, con controllo del testo a ogni modifica. Intervallo richiesto da 35 a 50 ms, con tempi effettivi dipendenti dall'iniezione degli eventi. Rilevamento dei frame tramite gfxinfo e framestats. La frequenza è quella dell'emulatore, verificata anche tramite FrameInterval. Il supporto ARR hardware risulta assente. I test sul cambio di frequenza usano il sistema dell'emulatore, non verificano la decisione automatica del Fold.

### Prove della 0.7.47

| Condizione | Modifiche | Ritardi Android | 95° percentile dal tocco al testo |
| --- | ---: | ---: | ---: |
| 60 Hz, sfondo animato | 768 | 7 su 2.564 (0,27%) | 40 ms |
| 120 Hz, sfondo fermo | 576 | 13 su 3.849 (0,34%) | 33 ms |
| 120 Hz, sfondo animato | 768 | 40 su 5.054 (0,79%) | 36 ms |
| 120 Hz, serie lunga a 45 ms | 1.536 | 117 su 8.986 (1,30%) | 38 ms |
| 120 Hz, ripetizioni successive | 768 + 768 | 2,81% e 1,99% | 45 e 42 ms |
| 120 Hz, dopo riavvio, sfondo fermo | 576 | 11 su 3.847 (0,29%) | 32 ms |
| 120 Hz, dopo riavvio, sfondo animato | 768 | 27 su 5.073 (0,53%) | 32 ms |
| 8 cambi tra 60 e 120 Hz, PC sotto carico | 960 | 584 su 3.874 (15,07%) | 77 ms |
| 120 Hz, intervallo richiesto di 35 ms, PC sotto carico | 576 | 275 su 2.674 (10,28%) | 56 ms |

11.136 modifiche verificate sulla candidata, includendo ripetizioni e prove a movimento ridotto. Nessun testo errato o evento rifiutato nelle serie conteggiate. Nessun crash o ANR di KeyAnt rilevato nei registri dell'emulatore. Dopo l'assestamento, zero fotogrammi della tastiera in nove secondi a riposo nella schermata di controllo.

La 0.7.46 a 120 Hz aveva registrato lo 0,34% su sfondo fermo e lo 0,55% su sfondo animato. Nella stessa seconda scena, con carichi del PC molto elevati, la 0.7.46 ha registrato il 35,09% e il 46,70% (CPU media 94–98%), la 0.7.47 il 24,11% e il 10,41% (CPU 79–89%). Il carico e la durata della sessione variano. Questi dati non dimostrano un'accelerazione generale. La correzione riproducibile riguarda la continuità del movimento tra i fotogrammi consegnati.

Con le animazioni di sistema disattivate, su sfondo animato, il contatore dei ritardi è alto anche a carico contenuto. A 120 Hz, 567 su 848 (66,86%), a 60 Hz, 317 su 845 (37,51%). Nei due campioni i comandi grafici sono stati inviati entro la scadenza in 883 degli 884 fotogrammi in ritardo. Il completamento GPU registrato da Android supera la scadenza in tutti gli 884 casi, con sforamento mediano di circa 1 ms. Ripetendo il caso a 120 Hz dopo il riavvio, 532 ritardi su 855 (62,22%) con il 95% delle modifiche entro 31 ms dal tocco. La causa esatta e la resa sul dispositivo fisico restano aperte. Non sono stati aggiunti ridisegni artificiali per modificare la metrica.

Sul Fold resta da verificare la fluidità a 120 Hz dopo una pausa, digitando con entrambe le configurazioni dello schermo e durante le sessioni lunghe. Nessun dato del dispositivo fisico è stato acquisito.

## Riproducibilità

Eseguire `python tools/restore_0747.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Verificato l’albero `1617ca3ab23443b93d37f2f4566fb2c48cb2f55f`. I 2.265 file di produzione e configurazione del modulo coincidono con la copia usata per la build. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Firma esterna al progetto.

## Download verificato

Pubblicata su GitHub Releases con tag v0.7.47. Scaricato integralmente l'APK dal link diretto HTTPS in apertura senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.454.518 byte e SHA-256 `88c99a78532196e3992ab5f9c8e4aea272473100f4f7843cddcf1728d543a8d4` identici al file firmato locale. Confermati pacchetto `it.keyant.keyboard`, versione 0.7.47 (174), firme v2 e v3 con lo stesso certificato della 0.7.46 e allineamento a 16 KB. Installazione sul Fold non verificata.

## Aggiornamento successivo

[KeyAnt 0.7.48 · Emoji, GIF e stile Apple](CONTINUITA-0.7.48.md)
