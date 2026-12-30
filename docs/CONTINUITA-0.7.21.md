# KeyAnt 0.7.21

**[Scarica KeyAnt 0.7.21 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.21/KeyAnt-0.7.21.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente. Include i temi, le regolazioni per il Fold e il vetro satinato della 0.7.20.

- In Klarna la tastiera protegge la propria finestra, esclude l’apprendimento e nasconde le lettere a comparsa. Il comando Screenshot di KeyAnt viene sospeso in quel contesto.
- Incolla e OTP restano disponibili con le pillole private nei campi compatibili. Il servizio Screenshot rimane attivo se già abilitato. KeyAnt non cambia le impostazioni di Android.
- L’avviso segnalato potrebbe ancora comparire. La sua origine non è stata confermata.

[Test](TEST-0.7.21.json) · [Firma](../releases/KeyAnt-0.7.21.json) · [Patch](../patches/KeyAnt-0.7.21-da-0.7.20.patch)

## Privacy durante la digitazione

La protezione si applica ai campi il cui pacchetto coincide esattamente con quello dell’[app Klarna su Google Play](https://play.google.com/store/apps/details?id=com.myklarnamobile). I siti aperti nel browser e le schermate di pagamento incorporate in altre app mantengono le protezioni ordinarie del campo. PayPal, le altre banche e le chat mantengono i rispettivi comportamenti.

- KeyAnt applica [FLAG_SECURE](https://developer.android.com/reference/android/view/WindowManager.LayoutParams#FLAG_SECURE) alla propria finestra. Su un successivo editor identificato di un’altra app rimuove soltanto la protezione aggiunta da KeyAnt. Il contenuto della finestra di Klarna rimane sotto il controllo di Klarna.
- Vengono esclusi l’apprendimento personalizzato, la mappa dei tocchi, le statistiche di digitazione della sessione, la predizione, l’autocorrezione, la scrittura gestuale e l’anteprima della singola lettera. KeyAnt nasconde il tasto di dettatura associato al campo. Il layout originale del campo rimane invariato. Un campo di testo non viene riclassificato come password.
- Se il servizio Screenshot è già abilitato, rimane abilitato. Il comando della tastiera verifica nuovamente il contesto prima dello scatto. Quando KeyAnt riconosce un campo di Klarna annulla anche eventuali scatti in attesa nei 400 ms di ritardo. Se nessun campo riceve il focus, la tastiera non può riconoscere il cambio di app. I tasti fisici del telefono e le decisioni di Android restano indipendenti.
- Con una sessione di digitazione riconosciuta in Klarna le nuove copie sono escluse dalla registrazione della cronologia di KeyAnt. La pillola privata consente l’incolla esplicito, senza anteprima del testo. Restano valide le preferenze dell’utente. Il contenuto degli appunti di sistema e le copie eseguite senza un campo attivo sono gestiti separatamente.
- Nei campi di verifica riconosciuti, la pillola privata per i codici ricevuti mostra “Codice ricevuto”. Restano necessari l’accesso alle notifiche già previsto e le relative opzioni. Il gestore scelto da Android mantiene il controllo dell’autofill.

## Avviso di sicurezza

L’origine esatta dell’avviso resta sconosciuta. Google documenta [finestre di sicurezza che possono essere richieste dalle app](https://developer.android.com/google/play/integrity/remediation) per segnalare possibili rischi di accesso allo schermo. La somiglianza grafica non basta ad attribuire il messaggio a Google Play, Android, Samsung o Klarna. La [guida di Klarna](https://www.klarna.com/it/assistenza/frodi-e-sicurezza/perche-l-app-non-si-apre-sul-mio-dispositivo/) tratta anche problemi di sicurezza che impediscono l’avvio, un caso diverso dalla finestra chiudibile segnalata.

Nessun tentativo di aggirare i controlli esterni. Se l’avviso ricompare, verificare chi lo emette e il testo esatto senza condividere dati finanziari. Lasciare attive le protezioni di sistema. Se necessario, usare temporaneamente la tastiera di sistema e rivolgersi all’assistenza di Klarna.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.21/KeyAnt-0.7.21.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.21, codice 148, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.20. Permessi invariati. Installazione sul dispositivo da confermare.

## Verifiche e ripresa

La selezione Gradle include i 777 metodi della 0.7.20 e sei prove dedicate. Verifiche di identificazione esatta, sette tipi di campo, ripristino delle preferenze, proprietà del flag di finestra, cambio di contesto durante lo scatto, incolla e OTP a ingresso simulato. Il test della pillola verifica la consegna alla funzione di inserimento della tastiera. Eseguiti anche 18.048 controlli di calendario e testo. Gli scenari Android usano Robolectric, senza transazioni, dispositivi reali o accesso ad account. Restano da verificare l’avviso reale sul Fold e la risposta delle app di destinazione.

Pacchetto it.keyant.keyboard, versione 0.7.21, codice 148. APK di 229315254 byte. SHA-256 `e7b2c7d2a9f9d5f7558e145fdb0c3e8ff9259538a12bb2e81c38fe4bad743a5b`. Albero sorgenti `f5dcd5da3ba95a063834d20f85097c78b8a05010`. Autorizzazione specifica per ogni pubblicazione. Usare il link diretto HTTPS di GitHub Releases e ripetere la verifica anonima del file completo prima della consegna. L'APK su un repository pubblico è accessibile a chiunque.

Per riprodurre i sorgenti usare la patch sulla 0.7.20 pulita o `python tools/restore_0721.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0721.gradle`. Firma esterna. Consultare anche le [anteprime e le prove dei temi della 0.7.20](CONTINUITA-0.7.20.md).
