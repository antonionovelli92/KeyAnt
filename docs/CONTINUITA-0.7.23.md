# KeyAnt 0.7.23

**[Scarica KeyAnt 0.7.23 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.23/KeyAnt-0.7.23.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- **PS App** può proporre Authenticator anche quando il modulo di verifica presenta una casella alfabetica senza etichetta. Tocca la pillola per aprire l’app scelta. Al ritorno, il codice copiato si incolla con un tocco.
- **Appunti e codici → Authenticator in PS App** disattiva solo questa scorciatoia aggiuntiva. Se la pillola manca, prova **⋯ → Authenticator** nella disposizione predefinita.
- In tutte le app KeyAnt riconosce altri nomi di verifica in due passaggi e distingue meglio gli identificativi di campi numerici, importi e codici delle carte. Restano le preferenze per incognito, codici ricevuti e gestore Android.

## Come viene scelta la pillola

La 0.7.22 identificava già «Codice di verifica» nel nome o nel suggerimento del campo. Se il modulo mostrava la scritta separatamente e inviava alla tastiera solo un editor alfabetico senza nome, mancava un segnale. La scorciatoia per campi numerici non si applicava. Il confronto sullo stesso editor simulato riproduce questa differenza. Restano da verificare i metadati effettivi della pagina Sony sul telefono.

| Campo simulato | Comportamento |
| --- | --- |
| Password web, email, nome utente | Le proposte Android restano disponibili. Il collegamento locale al gestore richiede una password. |
| Verifica esplicita, anche con nome tecnico 2SV o token di verifica | Collegamento ad Authenticator se abilitato e disponibile. Con il gestore compatibile si può alternare la vista. |
| Canale esplicito SMS, WhatsApp o email | Percorso dei codici ricevuti secondo le preferenze. |
| Campo ambiguo in PS App | Solo collegamento su editor di testo compatibili. La proposta Android pronta e gli appunti idonei mantengono la precedenza. |
| Riscatto PSN identificato | Resta il percorso dei voucher. |
| Carta, codice fiscale, importo, ricerca o chat identificati | Nessuna deduzione automatica di Authenticator da questi segnali. |
| Incognito | La visibilità del collegamento rispetta la sua preferenza. La scorciatoia PS non autorizza il recupero dei codici privati. |

La regola specifica riguarda il [pacchetto di PS App](https://play.google.com/store/apps/details?id=com.scee.psxandroid). Valuta i metadati [EditorInfo di Android](https://developer.android.com/reference/android/view/inputmethod/EditorInfo), senza leggere la schermata. Cerca un campo di testo a riga singola, senza selezione avanzata, con nome mancante o generico e azione Avanti, Vai, Fine su editor web oppure Verifica. Può comparire su campi indistinguibili e può mancare se il login si apre in un browser esterno. Disattivare l’opzione dedicata lascia attivo il riconoscimento esplicito. La scorciatoia da sola non cambia il testo copiato. Nessuna apertura automatica, richiesta di nuovi permessi o integrazione con gli archivi degli account.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.23/KeyAnt-0.7.23.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.23, codice 150, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.22. Permessi invariati. Installazione sul dispositivo da confermare.

## Verifiche e ripresa

La selezione Gradle include i 794 metodi della 0.7.22 e 17 nuovi metodi. [Rapporto per classe](TEST-0.7.23.json). Test locali JVM e Robolectric con Android 15 simulato. Le combinazioni nella tabella sono incluse nei metodi della matrice. Si tratta di 20 profili di pacchetto simulati, non di 20 app installate.

| Gruppo | Casi |
| --- | ---: |
| Verifica, canale di consegna, protezione e gestore | 10.240 |
| Tipi incompatibili anche con identificatori ingannevoli | 5.760 |
| Campi estranei e identificativi tecnici | 21.120 |
| Cifre separate, con e senza gestore | 3.840 |
| Totale delle combinazioni di metadati | 40.960 |

Nella suite completa un test di previsione ha restituito una lista vuota nella matrice di 8.192 combinazioni. Il comportamento era già documentato nella 0.7.22. L’intera classe KeyAnt717Test ha poi superato la ripetizione isolata sullo stesso codice. Il limite di 40 ms è rimasto invariato. La causa esatta del primo risultato non è stata isolata. Il rapporto conserva l’insuccesso iniziale e conta i metodi unici.

Il [confronto separato](../tools/CompareAuth723Test.java) ha esercitato la barra con la logica di AuthenticatorBridge700 e AutofillActions648 della 0.7.22 e della 0.7.23 sullo stesso ambiente di test, con 40 combinazioni per versione, cambio Google/Microsoft, app assente e 10 larghezze da 280 a 960 dp nei due temi. Per ripetere su JVM, compilare la prova nel pacchetto dei test di KeyAnt, selezionando prima le due classi della versione da verificare nel classpath. Impostare la proprietà di sistema `updated` a `true` per la 0.7.23 e a `false` per la 0.7.22.

Inoltre 140 passaggi sulla barra della tastiera, prove di risposta tardiva del gestore, tasti su una vecchia pillola, blocco, preferenze, copia con zeri iniziali, rientro e riscatto. La prima matrice ha rilevato falsi positivi nei campi carta e nelle caselle numeriche descritte solo da un identificatore. Corretti prima della compilazione finale. Per le risposte tardive il controllo verifica che la vista sia fuori dalla finestra e dalla barra, dato che può avere un contenitore separato. Eseguiti a parte 18.048 controlli di scrittura e calendario con [Stress711](../tools/Stress711.java).

Prova residua sul telefono con PS App reale, prima dopo la password, poi riaprendo direttamente la verifica. Controllare sia l’avvio dell’app configurata sia l’incolla al ritorno. Nessun accesso a servizi reali o invio di messaggi durante le prove.

Pacchetto it.keyant.keyboard, versione 0.7.23, codice 150. APK di 229319350 byte. SHA-256 `d656d8e4370067d0a393882a196edff98327b304e291d51de7d07a1a2e04d5d4`. Albero sorgenti `62482c8dee316f028a59ccae79fc533481a11ecb`. Usare il link pubblico HTTPS di GitHub Releases e ripetere la verifica anonima del file completo prima della consegna. Per ogni nuova pubblicazione serve l’autorizzazione specifica.

Per riprodurre i sorgenti usare la patch sulla 0.7.22 pulita o `python tools/restore_0723.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0723.gradle`. Firma esterna.
