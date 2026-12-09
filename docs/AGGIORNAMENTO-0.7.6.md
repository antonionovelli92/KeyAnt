# KeyAnt 0.7.6 — codici ricevuti e italiano contestuale

La notifica OTP e Authenticator usano ora evidenza coerente nei campi numerici protetti non descritti: una proposta del provider vale soltanto per lo stesso editor. Un campo numerico generico, senza indizi né scelta esplicita, non viene classificato automaticamente come OTP. I codici nuovi leggibili hanno precedenza su Authenticator e gestore password; sono conservati i controlli su editor, connessione, metadati, preferenze, incognito e blocco.

## Codici e accesso

Nel menu strumenti ⋯ c'è **Codici e accesso**, assegnabile alla barra e ai pannelli. È raggiungibile anche da ⋯ sulla pillola del codice, dal pulsante destro di Authenticator da solo, oppure tenendo premuta l'icona destra quando è presente anche il provider password. La pressione breve mantiene l'alternanza precedente tra Authenticator e gestore password.

Il menu permette Automatico, SMS/email/WhatsApp, Authenticator e gestore password. La scelta vale per l'editor corrente e torna automatica al cambio di editor. Un campo esplicitamente descritto come SMS/email/WhatsApp mostra **Codici ricevuti** quando non c'è un codice disponibile. Nei campi indistinguibili si può scegliere il canale manualmente; non viene dedotto dal nome dell'app o dal numero di caselle.

Gli ultimi tre codici letti nelle notifiche sono recuperabili in memoria fino a cinque minuti dalla ricezione. È un limite di conservazione locale, non una garanzia sulla validità del codice presso il servizio. Il recupero ripropone una pillola da confermare, senza incollare automaticamente, ricopiare negli appunti o rinnovare la scadenza. La data di offerta è distinta dalla scadenza: una copia o notifica successiva continua a prevalere. La chiusura non impedisce l'arrivo di nuovi codici. Scadenza, cancellazione, disconnessione del listener e disattivazione cancellano la coda; la cronologia già esistente segue le proprie preferenze. I codici copiati manualmente da Authenticator seguono il normale percorso degli appunti.

Nei campi privati non sono mostrate le cifre, né nella pillola né nel menu. Incognito manuale e opzioni di incolla privato rimangono rispettati. Nessun recupero in normali password, nessun accesso all'archivio Authenticator, nessuna lettura della pagina tramite accessibilità o identificazione automatica dell'account.

L'estrazione gestisce il titolo con indicazione di verifica e l'ultimo messaggio contenente solo cifre. Non recupera un OTP da un messaggio precedente quando l'ultimo è estraneo. La capsula è compatta, con comandi laterali simmetrici. Ricerca e ANT spiegano le nuove opzioni.

## Limite Android

Android può oscurare gli OTP ai NotificationListener non considerati attendibili. Il permesso notifiche non garantisce quindi l'accesso al codice. Il menu permette di aprire gli SMS o copiare nell'app del messaggio e usare la pillola degli appunti. Nessun aggiramento, nuovo permesso SMS o codice inventato. Non è una diagnosi del singolo telefono.

Fonte primaria: https://developer.android.com/about/versions/15/behavior-changes-all#otp-redaction . Consultata il 9 dicembre 2026.

## Ce, c'è e predizioni

- `ce`, `cè`, `c'e`, `c’e` possono offrire `c’è` come scelta esplicita.
- `ce qualcuno`, `ce posto`, `ce un…` possono proporre la sostituzione del suffisso verificato.
- Nessuna trasformazione automatica di `ce`: `ce la fai`, `ce ne sono`, `ce lo dici` restano validi, con continuazioni pronominali dedicate.
- `c'è` e `c’è` condividono il contesto delle predizioni. Abitudini personali, scorciatoie, lingua, maiuscole, cursore e scelta ripetuta restano protetti.
- Sono regole locali mirate, non un modello che comprende ogni conversazione o destinatario.

## Fluidità e verifiche

La coda OTP usa un solo timer riprogrammabile. Geometria, soglie di tocco, temi e motori vocali non sono modificati. I test coprono passaggi tra codici, risposte tardive, campi privati, recupero, scadenze, contesti linguistici e rendering Android sintetico. Conteggi e limiti esatti nel checkpoint finale. Non sono prove fisiche PayPal/Samsung e non misurano gli FPS del Fold.

Le statistiche aggregate non contengono frasi né notifiche: non permettono di equiparare cancellazioni a errori, diagnosticare ogni evento o misurare l'accuratezza reale. Non vengono pubblicate.

Prossima verifica sul dispositivo: disponibilità del testo OTP nel listener, passaggi tra canali, caselle segmentate e recupero. Ampliare regole linguistiche con esempi e controesempi riproducibili; modificare le soglie di tocco soltanto con evidenza di tocchi reali.
