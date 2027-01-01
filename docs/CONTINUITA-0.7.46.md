> Versione successiva [KeyAnt 0.7.47](CONTINUITA-0.7.47.md).

# KeyAnt 0.7.46

**[Scarica KeyAnt 0.7.46 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.46/KeyAnt-0.7.46.apk)**

**Koi.** Con i tasti traslucidi la tastiera riutilizza il disegno dei tasti non premuti di uguale dimensione. Pesci, onde, illuminazione e pressione mantengono le stesse animazioni.

**Emoji.** Recenti, Faccine e comandi inferiori condividono un solo fondo neutro. Questa modifica riguarda la fascia scura che poteva comparire dietro le righe occupate. Il comportamento sul Fold resta da confermare.

Si installa sopra la 0.7.45. [Test](TEST-0.7.46.json) · [Firma e integrità](../releases/KeyAnt-0.7.46.json) · [Patch](../patches/KeyAnt-0.7.46-da-0.7.45.patch)


## Verifiche

La modifica a Koi si applica al disegno accelerato da Android 10, con opacità inferiore al 100%. Si riutilizzano fino a quattro superfici della tastiera visibile. Testo, caratteri e dati immessi restano fuori da queste superfici. I tasti premuti, ridimensionati o con tinta personalizzata mantengono il disegno diretto. La modalità opaca e le transizioni fra layout continuano a usare il percorso originale. La modifica alle emoji affida il colore al contenitore e rende trasparenti le pagine e la riga dei comandi dei temi animati.

### Confronto di laboratorio

Emulatore Android 16 a 60 Hz. Prototipo locale con due modalità alternate sullo stesso eseguibile, effetti attivi in entrambe, scrittura e cancellazioni verificate dopo ogni tocco. Confronto della posa iniziale su 620 × 420 pixel, barra inferiore inclusa, nessuna differenza. Le misure del prototipo non sono una previsione delle prestazioni del dispositivo fisico.

| Condizione | Tasti ridisegnati | Superfici riutilizzate |
|---|---:|---:|
| Modifiche verificate a intervallo minimo 50 ms | 2.688 | 2.688 |
| Carico medio PC | 82,2% | 82,5% |
| Fotogrammi in ritardo | 1.108 / 8.519 (13,01%) | 947 / 8.676 (10,92%) |
| Tempo mediano fra avvio comandi e swap | 7,24 ms | 5,38 ms |
| Mediana dei tempi mediani di inserimento | 41 ms | 38 ms |
| Mediana dei p95 di inserimento | 63 ms | 64 ms |
| Massimo di inserimento osservato | 180 ms | 201 ms |

Somma dei lotti da 192 e 384 tocchi, zero errori o rifiuti. Nelle sole serie lunghe i ritardi passano dal 13,57% al 12,99%. Rimangono picchi a CPU satura. Nel confronto separato con 768 modifiche per modalità, intervallo minimo 62 ms e carichi variabili, i ritardi sono passati dallo 0,81% all’1,45%, p95 di inserimento 42 ms in entrambi i casi. I tempi includono l’iniezione del tocco e la risposta dell’editor. Il prototipo che conservava anche il fondale è stato escluso.


### Effetto del carico del PC

Il 9,48% originario era stato misurato sulla 0.7.44 con il PC al 79,5% di CPU. In una seconda prova sulla 0.7.45, tenendo attive le animazioni e ripetendo lo stesso schema di 768 tocchi a intervalli di almeno 62 ms, i ritardi sono passati dallo 0,93% al 7,30% mentre la CPU media passava dal 55,2% al 77,3%. Durante la compilazione, 155 dei 380 fotogrammi campionati sopra i 50 ms partivano già con oltre 16,67 ms di ritardo. Il carico dell’emulatore è compreso in quello del PC. Questi dati non isolano la quota esatta imputabile a KeyAnt.

### APK finale

Superati [1.119 test in 137 classi](TEST-0.7.46.json) senza errori o test saltati, con la [selezione Gradle](../tools/tests_0744.gradle). Installato sull’emulatore l’APK pubblico 0.7.45 e poi aggiornato con la 0.7.46 firmata. Verificati Recenti, Faccine, ritorno a Recenti e ripristino di Koi con ABC. I campioni di fondo fra i comandi e nella griglia hanno lo stesso colore. La fascia nera segnalata su Samsung non si riproduceva sull’emulatore neppure con la 0.7.45. Una prova automatica separata verifica il riuso delle pagine partendo anche dal nero.

Dopo 36 tocchi iniziali esclusi, sei serie da 192 con intervallo minimo 50 ms hanno prodotto 1.152 modifiche corrette, zero rifiuti. Registrati 43 fotogrammi in ritardo su 3.798 (1,13%), CPU media 44,5%, mediana dei p95 di inserimento 45 ms e massimo 80 ms.

Nel protocollo originario di dodici serie da 192 con intervallo minimo 62 ms, 2.304 modifiche corrette, zero rifiuti. Registrati 68 fotogrammi in ritardo su 9.189 (0,74%), CPU media 43,7%, mediana dei p95 di inserimento 45,5 ms e massimo 90 ms. Sulla 0.7.44 con il PC al 47% la misura era 0,76%. I carichi e le sessioni differenti impediscono di attribuire l’intero miglioramento alla modifica. Restano da verificare il Fold fisico, i 120 Hz e la fascia nera con One UI.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.46-da-0.7.45.patch) alla 0.7.45 pulita o eseguire `python tools/restore_0746.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Verificato l’albero `72c275bdbe9788877ee309905c34843c6f1c1c3e`. I 2.265 file di produzione e configurazione del modulo coincidono con la copia usata per la build. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Firma esterna al progetto.

## Download verificato

Pubblicata su GitHub Releases con tag v0.7.46. Download integrale dal link diretto HTTPS in apertura, senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.454.518 byte e SHA-256 `4f370f120cdb4ea7fa362f37298c78e176c76d4ddc8da5f46796dbeada16c4e0`, identici al file firmato locale. Verificati pacchetto `it.keyant.keyboard`, versione 0.7.46 (173), firma v2/v3 con lo stesso certificato della 0.7.45 e allineamento a 16 KB. Installazione sul Fold non verificata.
