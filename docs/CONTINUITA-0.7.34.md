# KeyAnt 0.7.34

**[Scarica KeyAnt 0.7.34 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.34/KeyAnt-0.7.34.apk)**

Installa sopra la versione precedente. Restano invariati dizionario, personalizzazioni, profili Liquid Glass e regole di apprendimento.

- Se una previsione arriva in ritardo, KeyAnt aggiorna la barra solo se la richiesta è ancora valida. Non occorre premere un altro tasto.
- Negli archivi molto grandi la tastiera prepara in anticipo alcuni contesti recenti. L'attesa massima impostata per la ricerca rimane di 40 ms.
- Cambiare campo, passare a una nuova ricerca o cancellare la memoria impedisce il recupero del suggerimento precedente.

## Diagnosi

Nella 0.7.33 la prima risposta vuota osservata con 50.000 contesti arrivava dopo la riapertura, il completamento delle attività iniziali e il conteggio delle parole. Mancavano i tempi del singolo incidente. Il difetto riprodotto è coerente con quella sequenza. A database pronto, il lettore annullava la richiesta allo scadere dei 40 ms senza avvisare l'editor. Il tempo poteva scadere prima ancora di iniziare la query oppure durante una ricerca ampia. Con i dati sintetici la stessa associazione era ancora presente alla ricerca successiva.

Il nuovo codice coordina scadenza e completamento in entrambi gli ordini. Se c'è un risultato non vuoto, una sola notifica chiede alla tastiera di ricalcolare sul testo corrente. Vengono ricontrollati campo, app, lingua, richiesta più recente, cancellazioni, modalità privata e preferenze. La graduatoria rimane identica. Quando l’indice non entra in memoria e si superano 4.096 contesti, il processo di apertura considera fino a quattro parole recenti e prepara fino a otto gruppi di massimo 32 associazioni ciascuno. I gruppi più grandi rimangono affidati alla ricerca completa. Nessun cambiamento allo schema SQLite.

## Prove

Suite Gradle di 239 test su 27 classi, incluse tre nuove prove di regressione in KeyAnt725Test. Simulazioni supplementari con Robolectric SDK 35 e dati sintetici. Il confronto ripete mille riaperture del database per versione nello stesso processo di prova. L'archivio contiene 50.000 parole e 150.000 associazioni generate, oltre alla coppia confermata.

Ogni colonna di versione riporta risposte immediate / recuperate al ricalcolo / mancate. Le misure di tempo descrivono il computer di prova e risentono del carico. Sono state indotte attese anche molto più lunghe del normale. La quota di risposte mancate in prova non stima la frequenza sul telefono. Il tempo totale può superare i 40 ms di attesa impostata per effetto della pianificazione dei thread.

| Prova | Riaperture | 0.7.33 | 0.7.34 |
|---|---:|---:|---:|
| Durante l’apertura | 300 | 275 / 25 / 0 | 300 / 0 / 0 |
| Dopo il conteggio delle parole | 300 | 300 / 0 / 0 | 300 / 0 / 0 |
| Apertura ritardata di 75 ms | 50 | 0 / 50 / 0 | 0 / 50 / 0 |
| Lettore occupato fino alla scadenza | 100 | 0 / 0 / 100 | 0 / 100 / 0 |
| Lettore occupato da 20 a 65 ms | 150 | 39 / 0 / 111 | 53 / 97 / 0 |
| Prefisso con 50.000 corrispondenze | 100 | 1 / 0 / 99 | 37 / 63 / 0 |

La matrice di prove contestuali ha restituito 49.152 risposte corrette. Nel test aggiuntivo PredictionStress724Test, 8.192 ricerche durante 512 osservazioni in otto raffiche hanno restituito il primo risultato atteso. Verificati anche la rimozione di una parola preparata in anticipo, sei richieste consecutive e le risposte scadute dopo cambio di app o campo, password, apprendimento disabilitato e cancellazione. Una ricerca senza corrispondenze deve restare vuota.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.34-da-0.7.33.patch) alla 0.7.33 pulita o eseguire `python tools/restore_0734.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `ca64f3a7c047f5117d06d9c5105a42b97a7575e3`. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses del rapporto. La chiave di firma resta esterna.

Per le prove supplementari eseguire [Delay734Test](../tools/Delay734Test.java) come test JUnit Robolectric con le stesse dipendenze della suite. Per il confronto sulla versione precedente impostare la proprietà JVM baseline=true. Per [PredictionStress724Test](../tools/PredictionStress724Test.java) usare updated=true. I test simulano la richiesta di aggiornamento dell'editor e controllano il risultato al ricalcolo. La latenza visiva sul Fold richiede una prova fisica.

## Distribuzione verificata

Pubblicata su GitHub Releases con tag v0.7.34. Download integrale dal link diretto in apertura con curl senza credenziali né cookie e solo redirect HTTPS. HTTP 200, 229.343.926 byte e SHA-256 identici all’APK firmato locale. Verificati pacchetto it.keyant.keyboard, versione 0.7.34 (161), allineamento a 16 KB, firma v2/v3 e stesso certificato della 0.7.33. Prova fisica sul Fold ancora da eseguire. Verificare sul Fold il suggerimento alla prima apertura e durante cambi rapidi di editor.
