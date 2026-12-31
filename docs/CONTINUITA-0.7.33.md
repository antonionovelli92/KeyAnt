# KeyAnt 0.7.33

**[Scarica KeyAnt 0.7.33 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.33/KeyAnt-0.7.33.apk)**

Installa sopra la versione precedente. Le preferenze esistenti restano attive.

- **Suggerimenti → Effetto delle parole → Ritmo adattivo** è una scelta facoltativa, anche nel Maker. Scrivendo in rapida successione la parola compare subito. A un ritmo più lento si anima il completamento.
- **Completamento fluido** rispetta lo spazio disponibile. La barra applica lo stile solo alle proposte e ai divisori visibili.
- **Sfondo e trasparenza → Livello del fondo → Liquid Glass** offre due selettori, Chiaro e Scuro, con una mappa dimostrativa. Regola separatamente fondo, tasti, sfocatura e luce sul bordo. I pulsanti − e + cambiano un punto o un dp alla volta. Il selettore modifica il profilo in anteprima. La tastiera continua a seguire il tema attivo.

Ogni profilo riparte dai valori comuni della 0.7.32. Il ripristino recupera quei valori solo per la modalità selezionata. Il comando di fabbrica imposta fondo al 45%, tasti al 51%, sfocatura a 17 dp e luce al 60%. Prisma e Aurora mantengono le proprie regolazioni. La sfocatura nelle altre app dipende dal dispositivo e dal risparmio energetico.

## Prove di scrittura

Il testo del nuovo suggerimento era corretto ma lo spostamento del suffisso poteva portarne la fine fuori dal riquadro. Ora lo spazio libero viene misurato dopo il layout. Con Ritmo adattivo il controllo del tempo usa solo l'ultimo istante di aggiornamento di ciascuna posizione. Nessuna copia della parola rimane in attesa di una successiva animazione.

La selezione Gradle include 236 metodi su 27 classi, con 640 cambi di testo per completamento e onda, 300 aggiornamenti di ritmo, 1.200 scritture di prova sui profili e controlli degli altri materiali. Verificata anche la posizione di scorrimento gestita direttamente da Android nel testo da destra a sinistra.

Nel laboratorio grafico separato con Android simulato, la stessa sequenza di 2.304 aggiornamenti di Completamento fluido su quattro larghezze ha prodotto 101 sconfinamenti nella 0.7.32 e zero dopo la correzione. Onda veloce ha mantenuto zero sconfinamenti. In una seconda simulazione con tre posizioni, ogni effetto ha affrontato 6.480 aggiornamenti, inclusi rimpiazzi prima del disegno, cancellazioni e riscritture. Le cadenze di 60, 90 e 120 Hz sono intervalli simulati tra fotogrammi. Queste prove non misurano il tempo di rendering del telefono.

Una prima esecuzione della suite ha restituito una lista vuota alla prima richiesta su 50.000 contesti in KeyAnt725Test. Lo stesso test è riuscito 12 volte su 12 in isolamento e poi anche nella suite completa. Il limite di 40 ms è una possibile causa, non confermata da una traccia temporale. Il motore di memoria rimane invariato. Il tentativo di prova dal vivo su emulatore è stato interrotto per un blocco di Android System UI. I risultati grafici provengono dal laboratorio Robolectric.

I confronti privati restano locali. Per confrontare i profili sul dispositivo mantenere la stessa immagine e cambiare una sola regolazione alla volta.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.33-da-0.7.32.patch) alla 0.7.32 pulita o eseguire `python tools/restore_0733.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `4bae4660510451ed4dce433f1c505696c5922eff`. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e il parametro -PkeyantTestClasses del rapporto. La chiave di firma resta esterna.

## Movimento e gesti

### Cosa ho applicato

In una barra che cambia mentre si scrive, tenere fisso il bersaglio del tocco è più importante dell’ampiezza dello spostamento. KeyAnt 0.7.33 calcola lo spazio libero dopo il layout. Con Ritmo adattivo reagisce solo a un completamento che prosegue il testo già visibile. Se i cambi di una proposta si susseguono a meno di 125 ms di distanza la proposta appare subito. Il tempo considera anche i cambiamenti prodotti dal dizionario. Nessun timer ritarda i tocchi.

### Riferimenti e prove successive

| Progetto e fonte primaria | Spunto | Prova proposta |
|---|---|---|
| [Kinetica · Ripples](https://github.com/EZ-eta/kinetica/blob/78fb2e79677d2501e029c9a64553ad678207b364/app/src/main/java/com/kinetica/keyboard/ui/Ripples.kt) e [FrameBurst](https://github.com/EZ-eta/kinetica/blob/78fb2e79677d2501e029c9a64553ad678207b364/app/src/main/java/com/kinetica/keyboard/ui/FrameBurst.kt) | Onde con quantità e ampiezza limitate. Misurazione degli intervalli tra fotogrammi durante il movimento. | Provare una leggera onda sui tasti vicini senza muovere i bersagli. Confrontare scrittura a due pollici e consumo a riposo sul Fold. |
| [FlorisBoard · CandidatesRow](https://github.com/florisboard/florisboard/blob/9093de6d931686152ad0570b82fe5cbde10bd8cb/app/src/main/kotlin/dev/patrickgold/florisboard/ime/smartbar/CandidatesRow.kt) | Trattare insieme pressione, rilascio, annullamento e pressione prolungata. | Verificare che un aggiornamento arrivato sotto il dito non possa far scegliere un’altra parola. |
| [SwiftFloris · CandidatesRow](https://github.com/SysAdminDoc/SwiftFloris/blob/06c51f41da09cea6e16d4bd4d30433ebe68aace7/app/src/main/kotlin/dev/patrickgold/florisboard/ime/smartbar/CandidatesRow.kt) | La conferma della rimozione è animata a parte e scade se la proposta sparisce. | Valutare un annullamento locale della rimozione senza ripristinare dati di altre sessioni. |
| [iOS Keyboard Android · preferenze](https://github.com/qxmcu/ios-keyboard-android/blob/dc187221e8ed59f573818d3d3f580c185db8ebdd/app/src/main/java/org/iosclone/keyboard/settings/KeyboardPreferences.kt) | Velocità regolabile separatamente dai colori. | Valutare un selettore di durata per le anteprime dei tasti. Evitare di cambiare tempi di pressione lunga e ripetizione. |
| [Unexpected Keyboard](https://github.com/Julow/Unexpected-Keyboard) | Scorrimenti brevi verso gli angoli dei tasti. | Provare accenti e apostrofo nel Maker. Separare i gesti dal trascinamento e dalla scrittura continua. |
| [Expressive Keyboard](https://github.com/kotlalipopus/Expressive-Keyboard) | Famiglie grafiche e gruppi di comandi visivi. | Confrontare una risposta elastica delle sole sagome nei profili chiaro e scuro. |

Sono ipotesi da collaudare. Nessun modulo di terze parti è stato incluso. Prima di introdurre un gesto controllare i conflitti con la selezione del testo, la navigazione e le funzioni di accessibilità.

## Distribuzione verificata

Pubblicata su GitHub Releases con tag v0.7.33. Download integrale dal link diretto in apertura con curl senza credenziali né cookie e solo redirect HTTPS. HTTP 200, 229.343.926 byte e SHA-256 identici all’APK firmato locale. Verificati pacchetto it.keyant.keyboard, versione 0.7.33 (160), allineamento a 16 KB, firma v2/v3 e stesso certificato della 0.7.32. Prova fisica sul Fold ancora da eseguire. Verificare sul Fold la digitazione rapida e i due profili indipendenti in Liquid Glass.
