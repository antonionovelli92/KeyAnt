# KeyAnt 0.7.38

**[Scarica KeyAnt 0.7.38 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.38/KeyAnt-0.7.38.apk)**

In **Temi → Animati** scegli **Koi · Giardino d’acqua** e tocca l’anteprima in punti diversi. Tre carpe si orientano verso le dita. Le onde si allargano dal punto toccato e i tasti in vetro si illuminano di ambra. Sono disponibili le varianti chiara e scura. L’aggiornamento mantiene il tema selezionato.

Le altre 16 scene hanno superfici e movimenti rivisti. Risonanza muove un banco di lamelle, Elica intreccia due file di perle e Iride apre il diaframma. La barra adotta le finiture del tema quando segue la tastiera o quando manca una scelta manuale. Le pillole riprendono i colori della scena. Con la luce Originale compare un doppio riflesso laterale. Restano disponibili le preferenze per superficie, Pulse e RGB.

## Animazione

La scena è disegnata su Canvas, senza fotogrammi o file del video. Ogni vista conserva solo lo stato locale del movimento. Fino a sei tocchi generano onde fino a 1,04 s. Le carpe rallentano e si fermano entro 2,6 secondi dall’ultimo tocco. Il disegno resta visibile con Illustrazioni animate disattivato. Il fondo è continuo tra i tasti e lascia libere le aperture trasparenti nella tastiera divisa. Nessun nuovo permesso.

## Verifiche

379 prove superate in 41 classi, nessuna saltata. Il [rapporto](TEST-0.7.38.json) elenca i metodi. La nuova suite copre 34 anteprime native, direzioni opposte dopo la scomparsa delle onde, 12.000 tocchi sintetici con 600 disegni e cambi di larghezza, arresto del movimento, preferenze della barra e della pillola. I 180 fotogrammi del provino sintetico sono distinti. A parità di tocco, dopo un secondo il disegno delle carpe coincide a 60, 90 e 120 Hz simulati. Il calcolo del movimento usa passi da 1/120 s con recupero limitato dopo le pause. Le ruote riutilizzano la geometria dei denti e non azzerano la fase a ogni giro.

Emulatore Android 16, 620 × 1120. Aggiornamento dalla 0.7.37 con prima installazione invariata e KeyAnt ancora selezionata. Prova visiva nella ricerca delle impostazioni Android con GPU host in chiaro e scuro. Corretto il ritaglio sui singoli tasti che spezzava le onde e le carpe. Con SwiftShader l’emulatore si era chiuso durante la navigazione. Con la build finale, dopo la compilazione, 12 tocchi e tre secondi di attesa hanno dato 13 fotogrammi in ritardo su 205 (6,34% secondo gfxinfo Android, 204 secondo la metrica legacy), mediana 25 ms e 95° percentile 53 ms. Altri 122 frame in due secondi senza digitare. Sono contatori dell’intero processo e non isolano la scena. Il Fold non è collegato. Fluidità, latenza e consumi a 120 Hz sul dispositivo fisico restano da misurare.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.38-da-0.7.37.patch) alla 0.7.37 pulita oppure eseguire `python tools/restore_0738.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `544b4e23c15786db367432f4674bc036da989b1f`. Confrontati 2.257 file della copia di compilazione. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con gradle/keyant-0730.gradle e keyantTestClasses del rapporto. La chiave di firma resta esterna.

## Consegna

APK firmato del pacchetto it.keyant.keyboard, versione 0.7.38 (165). Verificati integrità ZIP, allineamento a 16 KB e certificato compatibile con la 0.7.37. [Impronte del pacchetto](../releases/KeyAnt-0.7.38.json).

Pubblicata su GitHub Releases con tag v0.7.38. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229393078 byte, SHA-256 `74c06d96fd0f916f94dfa020fe2ba0dc879e9e821d54caf5d7e28326ca4d159c`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.37 e allineamento a 16 KB. Installazione sul telefono non verificata.
