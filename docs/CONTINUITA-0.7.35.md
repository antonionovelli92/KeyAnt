# KeyAnt 0.7.35

**[Scarica KeyAnt 0.7.35 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.35/KeyAnt-0.7.35.apk)**

Installa sopra la 0.7.34. L’ottimizzazione è automatica e conserva dizionario, temi e impostazioni.

- Con archivi grandi, KeyAnt prepara in anticipo fino a otto contesti recenti e riutilizza le risposte complete mentre scrivi o cancelli.
- Un indice locale velocizza i completamenti di due caratteri. Si prepara in background e occupa spazio aggiuntivo nei grandi archivi.
- Il limite di attesa resta di 40 ms. Se il database è ancora in apertura, la barra può aggiornarsi in seguito solo per la richiesta ancora valida.

Nelle simulazioni con 50.000 parole, su 1.000 richieste le risposte al primo tentativo sono salite da 668 a 886 sul banco originale e da 765 a 950 con SQLite nativo. Nessuna risposta attesa persa. Tempi e percentuali dipendono dal carico e dal dispositivo.

## Diagnosi e confronto

Nella prova storica della 0.7.34 i 310 recuperi comprendevano 50 aperture bloccate per 75 ms, 197 attese del lettore e 63 ricerche sul prefisso «st». Il numero varia con la macchina. Abbiamo rieseguito anche il controllo sulla 0.7.34, confrontando le versioni separatamente per motore. Ogni colonna conta le risposte al primo tentativo. Il recupero richiede un ricalcolo successivo nella stessa sessione.

| Scenario | Prove | 0.7.34 originale | 0.7.35 originale | 0.7.34 nativo | 0.7.35 nativo |
|---|---:|---:|---:|---:|---:|
| Durante l’apertura | 300 | 299 | 299 | 299 | 300 |
| Archivio pronto | 300 | 300 | 300 | 300 | 300 |
| Apertura bloccata 75 ms | 50 | 0 | 0 | 0 | 0 |
| Lettore occupato fino al ritorno | 100 | 0 | 100 | 0 | 100 |
| Lettore ritardato da 20 a 65 ms | 150 | 57 | 150 | 66 | 150 |
| 50.000 parole con «st» | 100 | 12 | 37 | 100 | 100 |
| Totale immediato | 1.000 | 668 | 886 | 765 | 950 |
| Recuperate in seguito | | 332 | 114 | 235 | 50 |

Il precaricamento considerava solo i collegamenti di alcune parole usate di recente. Un collegamento appena aggiunto poteva rimanere escluso. Ora si considerano entrambe le fonti entro lo stesso limite. Una lista di 32 risultati può essere troncata, quindi in quel caso il prefisso richiede ancora la ricerca esatta. Verificati anche risultati oltre la prima pagina, accenti, parità, aggiornamenti e cancellazioni.

Con SQLite nativo il tempo mediano per «st» scende da 12,88 a 0,41 ms e il 95º percentile da 18,75 a 0,90 ms. Il vecchio motore di prova non supporta l’indice su espressioni e ricorre alla ricerca ordinaria. La soglia di 40 ms è il limite configurato per l’attesa del risultato. Il tempo complessivo della chiamata può superarlo.

## Verifiche

251 test in 28 classi, nessun errore o test saltato nella selezione. Nei test aggiuntivi, 49.152 risposte corrette in prima posizione e 8.192 ricerche durante 512 osservazioni senza errori o vuoti. Su cinque contesti italiani, tre passaggi di 2.048 richieste alternano digitazione, cancellazione e riscrittura con 768 osservazioni concorrenti per esecuzione. Ripetendo il confronto in ordine inverso, entrambe le versioni hanno restituito il primo risultato atteso subito in tutte le 12.288 richieste per versione. Il 99º percentile della 0.7.35 è risultato inferiore in tutti e sei i passaggi abbinati (1,026–4,260 ms contro 4,207–9,489 ms). Il 95º percentile e il massimo variano con il carico e non migliorano in ogni passaggio. La prima preparazione completa in background con l’indice ha richiesto circa 101 e 118 ms rispetto ai 40 e 24 ms precedenti. L’archivio viene reso disponibile prima di completare questa operazione.

Prove sintetiche con Robolectric SDK 35, 50.000 parole e 150.000 associazioni di base. Si riapre il database nello stesso processo. Le misure riguardano il motore dei suggerimenti. Restano da misurare sul Fold la latenza visiva della barra e la regolarità dei fotogrammi durante la digitazione.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.35-da-0.7.34.patch) alla 0.7.34 pulita o eseguire `python tools/restore_0735.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `432b6f61df67dce79105e66a24f74796060d5b3c`. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses del rapporto. La chiave di firma resta esterna.

Usare JUnit con le dipendenze della suite per [Delay734Test](../tools/Delay734Test.java) e [Flow735Test](../tools/Flow735Test.java), aggiungendo -Dbaseline=true per la 0.7.34. Per la seconda serie di Delay734Test aggiungere l’annotazione @SQLiteMode(SQLiteMode.Mode.NATIVE) alla classe. Eseguire anche [PredictionStress724Test](../tools/PredictionStress724Test.java) con -Dupdated=true. Parametri, tempi e dettaglio delle prove nel [rapporto](TEST-0.7.35.json).

## Distribuzione verificata

Pubblicata su GitHub Releases con tag v0.7.35. Download integrale dal link diretto in apertura con curl senza credenziali né cookie e solo redirect HTTPS. HTTP 200, 229.343.926 byte e SHA-256 identici all’APK firmato locale. Verificati pacchetto it.keyant.keyboard, versione 0.7.35 (162), allineamento a 16 KB, firma v2/v3 e stesso certificato della 0.7.34. Prova fisica sul Fold ancora da eseguire. Verificare sul Fold il suggerimento alla prima apertura e durante cambi rapidi di editor.
