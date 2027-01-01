# KeyAnt 0.7.45

Versione successiva [KeyAnt 0.7.46](CONTINUITA-0.7.46.md).

**[Scarica KeyAnt 0.7.45 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.45/KeyAnt-0.7.45.apk)**

**Emoji e GIF.** Con i temi animati il pannello usa un fondo uniforme dello stesso colore della sezione GIF. La riga dei Recenti, lo spazio vuoto e i comandi in basso rimangono coordinati anche quando c’è una sola emoji. Tornando ad ABC riappare il tema animato della tastiera.

La 0.7.45 include le correzioni di scrittura, animazione e navigazione della [0.7.44](CONTINUITA-0.7.44.md). Si può installare direttamente sopra la versione precedente.

## Modifica

Le pagine delle emoji e la riga dei comandi erano tastiere distinte. Ciascuna ricreava lo sfondo animato con le proprie dimensioni. La pagina dei Recenti con poche scelte lasciava visibile anche la tinta del vetro sottostante. Ora le pagine e il contenitore hanno lo stesso colore di base del pannello GIF. La barra spaziatrice di Koi perde il piccolo pesce decorativo solo in quella riga. I tasti conservano le azioni e i colori. La modifica riguarda i temi animati e non cambia le preferenze salvate.

## Verifiche

- Aggiornamento dalla 0.7.44 (171) alla 0.7.45 (172) sull’emulatore Android 16. Verificati il pannello Recenti con una e due emoji, la griglia completa, l’inserimento, la riapertura delle GIF e il ritorno alle lettere. La configurazione aveva il pulsante GIF in barra. Non sono state inviate immagini né verificati i risultati di un servizio online.
- Con Koi scuro e vetro attivo, cinque punti di controllo per schermata hanno restituito il colore `#042631` in tutti e quattro i casi, compresi lo spazio libero e il bordo sotto i tasti. L’area della tastiera delle lettere nella posa iniziale coincide con la 0.7.44 su 260.400 pixel. Al tocco dopo il ritorno ad ABC ricompaiono movimento e onde.
- [Test mirati](TEST-0.7.45.json) della variante release. Usare [lo script Gradle](../tools/tests_0744.gradle) con la proprietà `keyantTestClasses` riportata nel rapporto. Inclusi Recenti, cambio categoria e riuso delle pagine su profili chiaro e scuro, layout normale e diviso, riga numerica, barra inferiore, pannelli laterali e composizione.
- 133 test mirati superati su 15 classi. Le 1.116 prove estese e le 11.520 modifiche di testo si riferiscono alla [0.7.44](CONTINUITA-0.7.44.md). La prova sul Fold fisico a 120 Hz resta da eseguire.

Dopo l’uscita dai pannelli, l’APK 0.7.45 ha completato 1.152 modifiche su 1.152 senza errori né tocchi rifiutati. Sei serie da 192 con intervallo minimo di 62 ms. Sullo stesso emulatore a 60 Hz sono stati rilevati 52 fotogrammi in ritardo su 4.644 (1,12%), carico medio del PC 51,5%, mediana dei p95 di 46,5 ms e massimo di 197 ms. I carichi differenti impediscono di attribuire lo scarto fra versioni al singolo aggiornamento.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.45-da-0.7.44.patch) alla 0.7.44 pulita o eseguire `python tools/restore_0745.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Verificato l’albero `377f66a88515ce2b65a8bf8b307c3401f28372da`. I 2.265 file di produzione e configurazione del modulo coincidono con la copia usata per la build. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Firma esterna al progetto.

Pacchetto `it.keyant.keyboard`, versione 0.7.45 (172), APK non debuggabile. [Firma e integrità](../releases/KeyAnt-0.7.45.json).

Pubblicata su GitHub Releases con tag v0.7.45. Download integrale dal link HTTPS diretto in apertura, senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.454.518 byte, SHA-256 `a37a58f926451600bc593580c6839a2f3e9baa579b5475c06dffe5d86ffc86a2`, identici al file firmato locale. Verificati nome del pacchetto, versione, firma v2/v3 con il certificato della 0.7.44 e allineamento a 16 KB. Installazione sul telefono non verificata.
