# KeyAnt 0.7.37

**[Scarica KeyAnt 0.7.37 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.37/KeyAnt-0.7.37.apk)**

In **Aspetto → Barra e pillole** trovi due schede distinte. L’aggiornamento mantiene il tema, il fondo, le luci dei tasti e lo stile già scelto per Incolla.

- **Pillole** raccoglie Classica, Vetro e Goccia, più luce e Pulse. Originale conserva il bordo precedente. Segui la tastiera riprende le regolazioni RGB dei tasti. Per una luce indipendente scegli Luce fissa, Luce densa, RGB, Flash o Flash RGB. Puoi regolare Pulse anche a parte.
- **Barra delle icone** conserva i suoi comandi e le regolazioni dei pulsanti. Tocca l’anteprima della barra o della pillola per provare le due viste a larghezza piena. Cambia sfondo con ↻ tra Mappa, Tramonto e Notte. Il laboratorio usa dati di esempio.
- **Scrittura e voce → Dettatura → Ascolto → Microfono · aspetto** contiene Goccia vocale. Diciannove punti azzurri si allungano in base al volume. È disponibile anche in MakerAnt. Vetro arcobaleno e le altre scelte esistenti restano selezionate finché non le cambi.
- **ANT** riconosce richieste come «Metti flash RGB sulle pillole», «Porta la velocità del Pulse al 65%», «Metti luce fissa blu sulla bolla», «Abbina le luci delle pillole alla tastiera» e «Metti Goccia vocale sul microfono».

## Regolazioni

Il bordo segue la forma della pillola. La luce fissa usa un colore a scelta, Luce densa allarga l’alone e lo fa respirare. Flash varia la luminosità del solo bordo. RGB scorre lungo la superficie. Segui la tastiera traduce gli effetti dei tasti in modalità adatte alla pillola, con lampi periodici per quelli al tocco. Non riproduce le singole pressioni. Originale e Nessuna luce aggiuntiva mantengono il contorno del tema. Per fermare anche il battito spegni Pulse.

La velocità va da lenta a rapida, con un periodo di 2,8 secondi al 50%. Il battito originale equivale al 50% di intensità. Per le luci indipendenti i valori iniziali sono 50% e 70%. Il ripristino di luce e Pulse lascia intatti stile e lente. La scelta automatica resta Goccia sul tema iOS Liquid Glass e Classica sugli altri. La rifrazione usa solo le illustrazioni di KeyAnt e quelle di prova. Il vetro sulle altre app dipende da Android.

Gli interruttori in vetro si allungano durante il passaggio, le frecce delle scelte ruotano, i selettori in vetro e le anteprime delle pillole e della barra entrano e rientrano con una transizione. Le animazioni di Compose rispettano la scala del sistema.

Goccia vocale segue il livello che KeyAnt riceve già per gli altri indicatori. Conserva solo dieci valori di ampiezza in memoria per modulare le barrette. Il movimento di prova simula la voce, senza chiedere il microfono. In modalità card la trascrizione può sostituire l’indicatore. Per rimettere lo stile precedente puoi dire «Metti Vetro arcobaleno sul microfono».

Le regole locali di ANT agiscono sul testo ricevuto. Chiedere una regolazione per volta. Per esempio, dopo «Imposta la velocità del Pulse al 70%» si può scrivere «al 40%». Le opzioni di privacy e durata degli appunti conservano la collocazione precedente.

## Verifiche

370 test superati in 40 classi, nessun errore o test saltato nella selezione. Inclusi 16.000 controlli della richiesta di animazione, 36 render nativi del bordo in chiaro e scuro, comandi ANT e risposte brevi, ricerca e valori non validi. Provati il passaggio tra silenzio e voce su quattro larghezze e l’indipendenza tra stile vocale e Incolla. La selezione comprende anche prove di regressione su appunti, suggerimenti, privacy e vetro.

Emulatore Android 16, 620 × 1120. Aggiornamento dalla 0.7.36 senza disinstallare, stesso orario di prima installazione e KeyAnt ancora selezionata. Controllati la sezione Pillole, il menu con otto voci, Flash RGB, i cursori, il ritorno dall’anteprima, il cambio di scena e l’incolla simulato. La selezione manuale sulla 0.7.36 e la prova di aggiornamento sono avvenute in sessioni distinte dopo arresti dell’emulatore. La compatibilità delle preferenze e i livelli di voce sono verificati nei test automatici. In Notte una linea decorativa può proseguire sotto il bordo della barra di prova. Da verificare sul Fold reale la risposta al microfono, la fluidità e la resa in luce ambiente. Nessuna misurazione a 120 Hz.

## Riproduzione

Applicare la [patch](../patches/KeyAnt-0.7.37-da-0.7.36.patch) alla 0.7.36 pulita oppure eseguire `python tools/restore_0737.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato fino all’albero `aa70c155ccbafa7170aca65c07bce63805129cf7`. Nella copia di compilazione coincidono 2.256 file. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), con gradle/keyant-0730.gradle e keyantTestClasses del [rapporto](TEST-0.7.37.json). La chiave di firma resta esterna.

## Consegna

APK firmato del pacchetto it.keyant.keyboard, versione 0.7.37 (164). Verificati integrità ZIP, allineamento a 16 KB e certificato compatibile con la 0.7.36. [Impronte del pacchetto](../releases/KeyAnt-0.7.37.json).

Pubblicata su GitHub Releases con tag v0.7.37. Download integrale dal link diretto in apertura tramite curl, senza login né cookie, seguendo solo redirect HTTPS. HTTP 200, 229.384.886 byte, SHA-256 `72483baf64c98253a8c360f1b6c438877ff12953d0060212bfe402bc0123b158`, dimensione e impronta identiche all’APK firmato locale. Verificati pacchetto, versione, firma v2/v3 con lo stesso certificato della 0.7.36 e allineamento a 16 KB. Installazione sul telefono non verificata.
