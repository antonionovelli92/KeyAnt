# KeyAnt 0.7.24

**[Scarica KeyAnt 0.7.24 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.24/KeyAnt-0.7.24.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- **Previsioni contestuali** più stabili mentre KeyAnt aggiorna la memoria. Le associazioni già imparate sono disponibili anche quando la coda del database è occupata.
- **Nessuna nuova impostazione.** Restano le soglie di apprendimento e le preferenze per i suggerimenti personali. Le frasi di prova non vengono aggiunte al vocabolario.
- **Memoria locale.** Il nuovo indice si ricostruisce all’avvio e dopo le cancellazioni. Non richiede una migrazione né nuovi permessi.

## Diagnosi

Nelle versioni 0.7.22 e 0.7.23 la prova di previsione su 8.192 combinazioni aveva restituito occasionalmente una lista vuota. La cache si svuotava dopo ogni osservazione. Al primo tentativo successivo la lettura delle associazioni passava per lo stesso esecutore delle scritture. Dopo 40 ms, il chiamante restituiva la stessa lista vuota usata in assenza di parole adatte. Il difetto riguarda il contributo di PhraseMemory. La barra può comunque proporre suggerimenti da altri dizionari.

La riproduzione con la logica della 0.7.23 e un contatore temporaneo del tipo di eccezione ha rilevato 90 timeout su 90 mancate risposte nelle due prove di carico. Una seconda esecuzione senza strumentazione ha riprodotto il problema. I vecchi rapporti non permettono di ricostruire la causa esatta di ogni singolo episodio.

## Prove ripetibili

[PredictionStress724Test](../tools/PredictionStress724Test.java) usa parole sintetiche. Confronto su JVM e Robolectric, Android 15 simulato. Ogni numero indica quante richieste hanno restituito una lista vuota benché fosse attesa una parola.

| Scenario per esecuzione | 0.7.23 diagnostica | 0.7.24 | 0.7.23 senza strumentazione | 0.7.24 ripetuta |
| --- | ---: | ---: | ---: | ---: |
| 49.152 richieste, sei ripetizioni della matrice | 0 | 0 | 0 | 0 |
| 12 richieste con esecutore del database trattenuto | 12 | 0 | 12 | 0 |
| 8.192 richieste e otto raffiche di 64 osservazioni | 78 | 0 | 11 | 0 |

Nessuna prima scelta errata fra le risposte presenti. La frequenza dei timeout varia col carico della macchina. Nella seconda serie a raffiche il massimo osservato è stato 72,104 ms contro 6,161 ms. Il 95° percentile è stato 0,008 ms contro 0,012 ms. Questi tempi misurano la sola funzione di previsione nel test e non la latenza del Fold.

La [suite di regressione](TEST-0.7.24.json) comprende gli 811 metodi della versione precedente e 10 prove aggiuntive, fra cui 8.192 letture da quattro thread con 100 scritture in attesa, aggiornamenti simultanei, confronto con SQLite, memorie affollate, riavvio, cambio di app, incognito, password, disattivazione e cancellazione. Ripetuti anche i 18.048 controlli separati di testo e calendario con [Stress711](../tools/Stress711.java).

## Funzionamento e limiti

- PredictionIndex724 mantiene in RAM le associazioni e le parole idonee già registrate. La lettura non attende la coda SQLite quando i dati richiesti sono disponibili. Le modifiche vengono pubblicate dopo la transazione. Finché una nuova osservazione è in coda, può essere proposta l’ultima scelta consolidata.
- Il calcolo dei punteggi è condiviso tra indice e database. Le parole della bozza possono riordinare alternative locali già apprese. Non si aggiungono risposte prestabilite. Le parità al limite dei 32 candidati hanno un ordine deterministico.
- L’indice ha un tetto di 16.384 voci tra collegamenti e completamenti. Se il tetto è superato, se la selezione supera 256 corrispondenze o se il caricamento è in corso, resta il percorso SQLite con limite di attesa di 40 ms. In questi casi una risposta tardiva può ancora mancare. Nessuna eliminazione di dati per contenere la RAM.
- Durante la cancellazione le previsioni personali sono sospese. Restano possibili liste vuote intenzionali in assenza di prove sufficienti e quando il campo o le impostazioni escludono l’apprendimento.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.24/KeyAnt-0.7.24.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.24, codice 151, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.23. Permessi invariati. Installazione sul dispositivo da confermare.

## Ripresa e build

Pacchetto it.keyant.keyboard, versione 0.7.24, codice 151. APK di 229323446 byte. SHA-256 `a4a3dc555475a73a335a25b5c1b64e2d56b3b99677b2a3912b1fb2f3e54ddbff`. Albero sorgenti `ada3136d55ade1060e99017e6104874171d2edf9`. Prima della consegna verificare il download anonimo completo dalla release pubblica HTTPS. Ogni nuova pubblicazione richiede autorizzazione.

Applicare la patch sulla 0.7.23 pulita oppure eseguire `python tools/restore_0724.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0724.gradle`. Firma esterna. Per il confronto separato copiare PredictionStress724Test.java nel pacchetto dei test di KeyAnt in ogni versione e selezionarlo con `-PkeyantTestClasses=PredictionStress724Test`. Per rendere vincolanti le verifiche di carico aggiungere la proprietà di sistema `updated=true` alla JVM di test della 0.7.24.

Da verificare sul Fold la scrittura veloce con memoria reale, soprattutto al primo avvio. Rimane da confermare sul dispositivo anche il percorso PS App della 0.7.23.
