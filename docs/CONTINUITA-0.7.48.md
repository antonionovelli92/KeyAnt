# KeyAnt 0.7.48

**[Scarica KeyAnt 0.7.48 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.48/KeyAnt-0.7.48.apk)**

**Emoji e GIF.** In Gesti e strumenti → Emoji e GIF puoi scegliere la vista Classica o Stile iOS. La seconda mette in alto la ricerca e il pulsante GIF. In basso trovi ABC, le categorie scorrevoli e Cancella. La vista Classica resta predefinita.

**Griglia e dimensione.** Automatica mantiene la disposizione classica oppure propone 8 colonne per 4 righe in Stile iOS. Puoi scegliere 7, 8, 10 o 12 colonne e regolare la dimensione dal 60% al 100%. L’anteprima segue le scelte. Quando lo spazio è ridotto, le colonne si adattano. Ricerca e risultati condividono il fondo del pannello. Le faccine di testo hanno celle più larghe. L’inserimento avviene al rilascio del dito, così una cancellazione immediata segue l’ordine dei tocchi.

**Aspetto.** Nuove icone per la famiglia Stile Apple, con contrasto calcolato sul colore del pulsante e sulla sua trasparenza. Il catalogo della tastiera e quello della barra condividono il selettore animato delle categorie. Le personalizzazioni esplicite delle icone restano attive.

## Verifiche

- Suite di regressione del progetto, 1.126 test superati. [Metodi e classi](TEST-0.7.48.json) e [metadati](../releases/KeyAnt-0.7.48.json). Inclusi il controllo del contrasto del testo su 2.048 combinazioni di colori e le prove delle preferenze della griglia e della barra.
- Android 16 emulato, densità 240 dpi. Prove a 420, 620 e 1.100 pixel durante lo sviluppo. Controllati i due layout, gli estremi 60% e 100%, la ricerca locale, il passaggio alle GIF e il ritorno alle lettere. La scritta della ricerca GIF si accorcia quando non entra nel campo. La categoria delle faccine di testo usa colonne più larghe.
- Sul pacchetto finale, cinque cicli di tocco rapido sulla griglia iOS da 8 colonne, dimensione 90%. Ogni ciclo inserisce tre emoji e cancella l’ultima per otto volte, confronta l’intero testo, esegue sedici cancellazioni consecutive, passa a GIF e ricerca, controlla il campo vuoto. 120 inserimenti e 120 cancellazioni, nessuna difformità. Verificate anche ripetizione e uscita dal tasto durante la pressione.
- La registrazione di un’emoji al rilascio del dito precede ora l’eventuale cancellazione. Solo il feedback visivo mantiene il ritardo. Il comando Cancella della barra inferiore gestisce esplicitamente il rilascio, l’uscita e l’annullamento del gesto.

## Fluidità

Emulatore a 120 Hz, Koi attivo, editor di prova animato. Tre prove con 576 input ciascuna, intervallo nominale 50 ms. Tutti i 1.728 input corrispondevano al testo atteso. Nessun input rifiutato. Nessun arresto anomalo o ANR di KeyAnt rilevato nel registro dell’emulatore durante il controllo finale.

| Condizione | CPU media del PC | Fotogrammi in ritardo secondo Android | Quota |
|---|---:|---:|---:|
| Suite in esecuzione | 88,2% | 570 su 2.721 | 20,95% |
| Suite conclusa, primo giro | 54,4% | 226 su 3.571 | 6,33% |
| Suite conclusa, secondo giro | 61,2% | 385 su 3.299 | 11,67% |

A parità di APK e di sequenza la misura varia con il carico dell’ambiente. Questi risultati non isolano la quota dovuta alla tastiera e non misurano il Fold.

## Riproducibilità

Eseguire `python tools/restore_0748.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero atteso `9a296b70144f87a3150eea68ec9ad8b584084664`. Controllati i 2.268 file di produzione e configurazione del modulo rispetto alla copia usata per generare il pacchetto. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Per le prove Android serve anche la dipendenza esterna `app/libs/sherpa-onnx-2.0.3.aar` con SHA-256 `4c766e2e74c9d33d595338c21fe3b305c73ba45d47e96a235675c33142a2ec50`. Firma esterna al progetto.

## Limiti

Le prove visive sono state svolte su Android 16 emulato. Sul dispositivo fisico restano da confrontare lo schermo interno ed esterno, il font emoji del produttore e la frequenza effettiva. La pillola apre il pannello GIF esistente. Nessuna generazione di emoji. Liquid Glass, Prisma e Aurora mantengono le impostazioni del fondo. Nessun nuovo tema Duo in questa versione.

## Download verificato

Pubblicata su GitHub Releases con tag v0.7.48. Scaricato integralmente l'APK dal link diretto HTTPS in apertura senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.474.998 byte e SHA-256 `b780378e7086786955ec803aa3f27621ad6aeb08cca743b3890ae1b21c649774` identici al file firmato locale. Confermati pacchetto `it.keyant.keyboard`, versione 0.7.48 (175), firme v2 e v3 con lo stesso certificato della 0.7.47 e allineamento a 16 KB. Installazione sul Fold non verificata.
