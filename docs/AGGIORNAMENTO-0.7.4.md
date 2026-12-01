# KeyAnt 0.7.4 — affidabilità della scrittura

VersionCode 131. Aggiornamento funzionale della 0.7.3.

## Accesso e password

La richiesta di capacità autofill non viene più scambiata per un suggerimento disponibile. Finché Android non ha restituito una vista effettivamente caricata, resta disponibile la scorciatoia SafeInCloud nei campi compatibili. Risposta vuota, caricamento fallito e consumo degli appunti non disattivano questa scorciatoia. I risultati tardivi appartengono alla risposta e al campo che li hanno richiesti. La distruzione della superficie visibile del provider ripristina il fallback; un normale distacco per mostrare un codice o una rapida ricreazione non viene considerato scadenza.

OTP e copia più recente conservano la precedenza. Le credenziali del provider Android restano opache. La tastiera non può scegliere la password corretta per un account né forzare un provider esterno a generarne una: offre il collegamento al gestore quando il contenuto nativo manca.

## Previsione e apprendimento

Una singola iniziale non viene sostituita automaticamente con una lettera diversa. I candidati alfabetici di una sola lettera, estranei all'iniziale digitata, sono rimossi dal ranking. Restano il testo letterale e gli emoji. Le aperture di frase consolidate su più giorni diventano completamenti anche dalla prima lettera.

Memoria locale con peso maggiore alle abitudini nell'app attuale e al contesto delle ultime parole; i dati precedenti rimangono utilizzabili. Non identifica il destinatario di WhatsApp o legge altre conversazioni. Le aperture sono separate per lingua, le cache per lingua/app. Campi password, modalità privata, divieto di apprendimento dell'editor e preferenze personali sono rispettati. Nessun servizio AI o database esterno viene interrogato a ogni tasto. Un completamento rimane una scelta esplicita, non una parola imposta premendo spazio.

## Calibrazione del tocco

Una correzione esplicita può calibrare anche una lettera mancante o un tocco in più, soltanto con allineamento univoco. I tocchi mancanti non vengono inventati; le doppie ambigue e le modifiche multiple non addestrano il modello. Selezione del vicino deterministica rispetto all'ordine dei candidati. Conservati centro protetto, limiti degli spostamenti, separazione delle geometrie e archivio di soli aggregati. Non cambia la dimensione visibile dei tasti.

## Eventi e promemoria

Supporto migliorato per comandi con due punti, mezza ora/mezzora/mezz'ora e refusi limitati, tre quarti d'ora, orari in lettere e “meno un quarto/meno dieci”, intervalli in lettere oltre mezzanotte e su giorni diversi. “Ricordami di mangiare” usa “mangiare”; i titoli “compleanno di Ada”, “Di Cesare” e quelli tra virgolette conservano le proprie preposizioni. Rimane il valore predefinito di un'ora senza fine esplicita; una fine incompleta o incompatibile non viene sostituita silenziosamente dall'ora predefinita. Il titolo, la durata e l'orario visualizzati alimentano le stesse funzioni di salvataggio.

Chiusura e recupero della pillola, nessuna scrittura senza conferma, cambio di campo e permessi mancanti sono inclusi nelle regressioni. Il parser è locale e composizionale: non è una comprensione semantica universale dello slang.

## Verifica

Vedere TEST-0.7.4.json e CONTINUITA-0.7.4.md nel checkpoint GitHub. Test JVM e Robolectric con render Android nativi, gate delle espressioni regolari su ICU, build firmata e controlli APK. Nessuna prova su telefono fisico, sessione reale NordVPN o misurazione di FPS/accuratezza sul dispositivo. I dati aggregati di cancellazione non sono trattati come tasso di errori.
