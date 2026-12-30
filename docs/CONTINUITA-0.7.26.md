# KeyAnt 0.7.26

**[Scarica KeyAnt 0.7.26 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.26/KeyAnt-0.7.26.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- **Previsioni al primo avvio**. La prima ricerca ha precedenza sull’indicizzazione. Con archivi lenti, KeyAnt riprova nel campo ancora attivo.
- **Moduli web**. Se mancano suggerimenti utilizzabili, resta disponibile la barra con **⋯ → Info**. I suggerimenti validi possono tornare appena arrivano.
- **iOS Liquid Glass**. In **Sfondo e trasparenza → Luce sul vetro** regola **Rilievo del vetro**. Il valore iniziale è 75%. A 0% ritrovi l’illuminazione della 0.7.25.

## Avvio e memoria contestuale

Nella prova della 0.7.25 una delle dodici riaperture aveva superato il limite di attesa. Il vecchio lettore aspettava l’apertura del database e poteva competere con la preparazione degli indici. Il difetto era intermittente. Con un ritardo artificiale di 23 ms è riapparso una volta in 72 prove della 0.7.25. Nel confronto diagnostico con la prima build della 0.7.26 le risposte immediate sono state 72 su 72. Senza il ritardo aggiunto entrambe le versioni hanno risposto in tutte le 72 prove di confronto.

Dopo migrazione e inizializzazione delle parole di apertura, il processo che apre SQLite può eseguire la prima richiesta in attesa, prima delle operazioni secondarie. Il limite di 40 ms rimane invariato. Una prova con tre richieste ravvicinate ha evidenziato due scadenze concorrenti nella prima build. La build finale mantiene una sola scadenza per ogni richiesta. Le richieste ancora valide vengono smistate solo a database aperto. Se la ricerca scade durante l’apertura, viene richiesto un nuovo calcolo sul testo attuale. I controlli comprendono campo, app, lingua, disponibilità della tastiera, generazione della richiesta, cancellazione e impostazioni di riservatezza. Il recupero non trasporta parole dal campo precedente.

### Riscontri su dati sintetici

- Sulla build finale, con 50.000 parole e 150.000 associazioni, `tools/ColdStart725Test.java` invariato ha dato 12/12 risposte immediate, 12/12 a coda libera e 12/12 dopo altri 100 ms. Mediana fino a coda libera 21,79 ms e massimo 50,44 ms. Questi tempi includono attività successive alla prima risposta.
- Ripetendo l’apertura 120 volte senza ritardi artificiali durante la suite di test, 119 risposte sono state immediate e una è stata recuperata. Risultato a coda libera e dopo altri 100 ms pari a 120/120. Mediana a coda libera 18,45 ms e massimo 110,45 ms. La latenza può ancora superare la scadenza con la macchina sotto carico.
- `tools/ColdStart726Test.java` con `-Drounds=48 -Dlag=65` forza un ritardo di 65 ms. Nessuna risposta entro la scadenza, 48 recuperi su 48 con nuova lettura corretta. Prova del richiamo alla memoria in ambiente Robolectric. I tempi di comparsa sullo schermo fisico sono da misurare.
- `tools/BurstOpen726Test.java` ha forzato 180 scadenze in 60 serie da tre richieste. Nelle 30 serie ancora valide è stato richiesto un unico aggiornamento per serie. Nelle altre 30, dopo una nuova richiesta o un cambio di campo, nessun aggiornamento obsoleto.
- `tools/PredictionStress724Test.java` con `-Dupdated=true` ha restituito 49.152 risposte contestuali corrette e 8.192 su 8.192 durante scritture a raffica. Nessun vuoto nei 12 tentativi a coda di scrittura bloccata. Sono confronti su parole precedentemente apprese, non stime di accuratezza generale.
- 877 test in 106 classi, incluse tutte le prove della versione precedente. In aggiunta, `tools/Stress711.java` ha superato 18.048 verifiche. I programmi di prova in tools si eseguono sul classpath dei test release, con risorse Robolectric per i test JUnit.

## Barra nei moduli web

Due percorsi riproducibili lasciavano vuota la riga. L’app poteva riservare i suggerimenti e restituire un elenco vuoto. Dopo una ricostruzione delle icone, inoltre, la barra poteva risultare visibile anche se il contenitore non aveva più la vista dei comandi. Ora si controllano il contenuto delle proposte e il collegamento effettivo della barra. I dati della card richiedono un’azione dell’utente. Nessun riconoscimento del sito o inserimento automatico.

Il test aggiuntivo `tools/Form726Test.java` apre il menu e il popup su un campo web simulato. Una riga di prova viene creata con dati fittizi senza accedere a un archivio reale. Il valore viene copiato come sensibile e offerto mascherato, poi inserito solo dopo un tocco esplicito.

Prove su campi web, filtri e testo semplice, con e senza completamento, risposte nulle, vuote, di soli spazi e poi valide. Verificare su dispositivo l’apertura di **⋯ → Info** dal modulo nel browser interno prima e dopo la digitazione. La singola schermata non permette di stabilire quale sequenza di eventi sia avvenuta sul telefono.

## Resa del vetro

Il pannello di iOS Liquid Glass diffonde luce e ombre ricavate dalla geometria dei tasti. Un riflesso morbido segue la curvatura superiore. La mappa è riutilizzata finché geometria e impostazioni restano uguali. La sfocatura Samsung viene riapplicata anche quando cambia l’altezza effettiva del piano. Le regolazioni di fondo, tasti e sfocatura restano condivise tra chiaro e scuro. Nessuna cattura dello schermo per produrre il vetro.

La sfocatura del contenuto di un’altra finestra dipende dal dispositivo e dallo sfondo effettivamente disegnato sotto la tastiera. Dove resta solo un colore uniforme è visibile il rilievo locale. Non si può promettere lo stesso effetto di una barra sovrapposta ai contenuti della propria app. Nessuna modifica all’app usata come riferimento. Verificare sul Fold a 0 e 75%, su uno sfondo con dettagli e su un fondo uniforme.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.26/KeyAnt-0.7.26.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.26, codice 153, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.25. Permessi invariati. Installazione sul dispositivo da confermare.

## Ripresa e build

Pacchetto it.keyant.keyboard, versione 0.7.26, codice 153. APK di 229327542 byte. SHA-256 `edf04dc9e7185b722a01d227df8763265fc9f45692f7629c2ee4fc628673452c`. Albero sorgenti `9b787377c80d571fc05df87cde71bbfc12fc200c`. Ripetere la verifica del download anonimo completo per ogni nuova consegna autorizzata.

Applicare la patch sulla 0.7.25 pulita oppure eseguire `python tools/restore_0726.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0726.gradle`. Firma esterna.
