# KeyAnt 0.7.52

**[Scarica KeyAnt 0.7.52 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.52/KeyAnt-0.7.52.apk)**

Versione 179, pacchetto `it.keyant.keyboard`. Aggiornamento dalla 0.7.51 con lo stesso certificato. [Metadati e integrità](../releases/KeyAnt-0.7.52.json).

## Impostazioni e incolla

- Android può consegnare la notifica di avvio in ritardo. Su un dispositivo virtuale con un’altra tastiera attiva, il ricevitore chiudeva il processo di KeyAnt anche con le impostazioni in primo piano. Riprodotto 3 volte su 3 sulla 0.7.51. Rimosso l’arresto forzato. Sull’APK finale la schermata è rimasta aperta in 5 avvii su 5.
- Ricerca con indice localizzato e calcolo della distanza tra parole con tre righe di memoria riutilizzate. Eliminato il doppione degli orientamenti e l’indicatore transitorio per una sola lettera. Prima della rifinitura del pannello immagini, 40 ricerche su 40 completate tra «Effetto RGB» e «Mosaico», 8 cicli con prima lettera, cancellazione e riapertura.
- Nel selettore RGB le anteprime visibili condividono la cadenza dello schermo. La pagina coperta si ferma. In tre finestre di misura con Koi i campioni della pagina sottostante sono passati da 112, 101 e 59 sulla 0.7.51 a zero in tutte e tre le finestre sulla candidata. Al ritorno, 119 campioni. Sul pacchetto finale completati altri 8 cicli nello stesso processo. Il precedente blocco di circa cinque secondi alla prima lettera, con attesa in EGL, è distinto dalla chiusura del ricevitore. Non è stato riprodotto nelle ultime prove e la causa resta da confermare.
- Il pannello per le immagini rifiutate riprende il tema con un bordo sfumato statico. Provati invio diretto e recupero manuale con «Incolla» in due modalità di un editor locale. Nessun salvataggio automatico o cambiamento del protocollo di incolla. Il supporto dipende dal campo dell’app ricevente.
- [369 test di regressione selezionati](TEST-0.7.52.json) in 50 classi, nessun errore o test saltato. Sul pacchetto firmato anche 16 pressioni prolungate alternate tra righe, nessun simbolo perso o salto di altezza.

## Scrittura sotto carico

Android 16 emulato, 120 Hz richiesti. Stesso APK controllato per SHA-256 prima e dopo il riavvio del solo emulatore. Gli intervalli indicati sono quelli richiesti al generatore. La consegna del tocco può prolungarli. Verifica del testo dopo ogni modifica, comprese cancellazioni consecutive. Le prove con ritardi aggiungono 6 ms nell’editor e altri 40 ms ogni 48 modifiche. I tempi indicano il ritardo tra il rilascio del tocco e la modifica osservata nell’editor. Conteggio dei fotogrammi in ritardo con gfxinfo su finestre successive. La CPU del PC è una media dei campioni per finestra.

| Prova sull’APK finale | Modifiche | In ritardo | Quota | P95 | Massimo | CPU PC |
|---|---:|---:|---:|---:|---:|---:|
| Koi, 55 ms | 864 | 1062/4304 | 24,67% | 19 ms | 40 ms | 40,8% |
| Koi, 50 ms e ritardi | 1536 | 2002/6909 | 28,98% | 23 ms | 47 ms | 38,5% |
| Koi dopo riavvio, 55 ms | 864 | 38/6268 | 0,61% | 9 ms | 26 ms | 25,5% |
| Koi dopo riavvio, 50 ms e ritardi | 1536 | 737/8975 | 8,21% | 10 ms | 32 ms | 28,4% |
| Koi e scena animata, 45 ms e ritardi | 960 | 538/5013 | 10,73% | 18 ms | 32 ms | 43,7% |

Tutte le 5.760 modifiche sono state accettate e il testo coincide dopo ciascuna operazione. Nella prova con 42 curve animate dietro la tastiera anche l'editor ha registrato ritardi, 552 fotogrammi su 4.561 (12,10%) nelle cinque finestre disponibili. L'ultima finestra dell'editor manca. I due conteggi non vanno sottratti.

Nelle cinque prove l'intervallo mediano richiesto dal display risulta di 8,33 ms. Le scadenze dei singoli fotogrammi sono variabili. Nelle prime due prove 505 dei 599 campioni in ritardo con dati di fase validi hanno superato la scadenza fra lo scambio dei buffer e il completamento del fotogramma. Questa fase comprende anche attese per lavoro precedente. I campioni dei buffer circolari sono un sottoinsieme dei fotogrammi conteggiati. Sulla stessa 0.7.51 le due prove iniziali avevano dato il 35,61% e il 37,54%, poi l’1,43% e il 4,39% dopo un avvio pulito. Il carico dell’ambiente cambia molto i risultati. Non è possibile attribuire la differenza alla sola nuova versione. Le modifiche grafiche riguardano il pannello immagini e le anteprime nelle impostazioni. Velocità e qualità delle animazioni durante la digitazione sono invariate. Restano da misurare la presentazione effettiva dei fotogrammi sul Fold e il comportamento nei singoli editor reali.

## Ricostruzione

Usare [restore_0752.py](../tools/restore_0752.py) con l’[archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero ricostruito e verificato `d1ed1a8230c9752c20c7447d429c0a23cd92d4e2`. La [patch](../patches/KeyAnt-0.7.52-da-0.7.51.patch) si applica alla 0.7.51. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Firma esterna al progetto.

## Download verificato

[APK 0.7.52 su GitHub Releases](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.52/KeyAnt-0.7.52.apk) scaricato per intero senza login né cookie, seguendo soltanto redirect HTTPS. HTTP 200, 229.516.070 byte e SHA-256 `2c9bc0fa7942b6a23ee6e075486225e1d1d6d25af5ded94a76acde8668993356` identici all’originale. Verificate le firme v2 e v3 con il certificato della 0.7.51, il pacchetto `it.keyant.keyboard`, la versione 0.7.52 (179) e l’allineamento a 16 KB. Installazione verificata su emulatore. Nessuna installazione sul telefono da questa sessione.
