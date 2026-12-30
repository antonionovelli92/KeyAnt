# KeyAnt 0.7.27

**[Scarica KeyAnt 0.7.27 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.27/KeyAnt-0.7.27.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- In **Sfondo e trasparenza → iOS Liquid Glass** prova **Vetro leggero**. Si attiva automaticamente se non avevi personalizzato i precedenti profili ottici. Se hai regolazioni salvate, attivalo dal selettore.
- Il profilo parte da fondo al 38%, tasti al 40% e sfocatura a 8 dp, uguali nelle due modalità. Puoi regolarli separatamente. Disattiva Vetro leggero per tornare alle regolazioni precedenti.
- L’anteprima del fondo nelle impostazioni usa il materiale di iOS Liquid Glass anche con il tema chiaro.

## Confronto a parità di sfondo

![A sinistra il profilo precedente e a destra Vetro leggero. Prima riga chiara, seconda scura.](VETRO-0.7.27.png)

Render di prova con lo stesso disegno sintetico sotto i tasti. L’immagine usa il disegno dei tasti e del materiale di KeyAnt. La sfocatura dello sfondo è simulata nel test, perché la composizione reale dipende da Android e One UI. Nessuna foto o schermata personale è inclusa.

| Parametro predefinito | Profilo precedente | Vetro leggero |
| --- | ---: | ---: |
| Opacità del fondo | 62% | 38% |
| Opacità dei tasti lettera a riposo | 54% | 40% |
| Sfocatura richiesta | 19 dp | 8 dp |
| Quota dello sfondo già sfocato che passa sotto una lettera | 17,5% | 37,2% |

Il fondo e i tasti sono due livelli sovrapposti. La quota visibile si ottiene moltiplicando le due trasparenze residue. Le impostazioni scelte, l’eventuale fondo di sicurezza e il tasto di azione possono dare valori diversi. In modalità scura i tasti del tema originale hanno una tinta più scura per contenere la luminosità dietro le lettere bianche.

Il nuovo gruppo di cursori conserva i valori in modo indipendente. Le opzioni di satinatura e illuminazione restano comuni. Se la sfocatura non è disponibile rimane il fondo di sicurezza. Lo schermo di prova nelle impostazioni permette di controllare l’effetto reale su fasce colorate e linee fini. Il vetro non accede alle immagini dell’altra app, non sposta il contenuto e non applica zoom. Se dietro la tastiera c’è una zona uniforme o già oscurata, non si possono ricostruire dettagli che si trovano più in alto nella schermata.

## Prove

883 test su 107 classi. Sono inclusi i 877 metodi della versione precedente. Due confronti storici del Maker nella prima esecuzione aspettavano il 62% o il 66% con il profilo nuovo al 38%. Impostato esplicitamente il profilo originale per quei confronti, senza modificare le asserzioni. Ripetute per intero sette classi del vetro e dell’interfaccia. Il rapporto combina i risultati delle due esecuzioni per classe, contando ciascun test una volta. Sei prove aggiuntive controllano migrazione, commutazione e ripristino, valori limite, corrispondenza tra le due modalità, combinazione delle opacità, modalità solida, anteprima e rendering. Il test aggiuntivo `tools/GlassSurface727Test.java` controlla il fondo effettivo e la miniatura in chiaro e scuro a 320, 400 e 760 px. Su 25.920 campioni di opacità, con disponibilità della sfocatura simulata, i valori corrispondono al profilo o al fondo di sicurezza. Altre 18.048 verifiche sintetiche con Stress711. Restano da verificare sul Fold la sfocatura One UI e la leggibilità con sfondi reali.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.27/KeyAnt-0.7.27.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.27, codice 154, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.26. Permessi invariati. Installazione sul dispositivo da confermare.

## Ripresa e build

Pacchetto it.keyant.keyboard, versione 0.7.27, codice 154. APK di 229331638 byte. SHA-256 `154893a941585af1183cf5634f4a6f36ab982a18afa83d26573905cba72134b3`. Albero sorgenti `7d2584a988d1b04175689a64a20364340f845618`. Ripetere la verifica del download anonimo completo per ogni nuova consegna autorizzata.

Applicare la patch sulla 0.7.26 pulita oppure eseguire `python tools/restore_0727.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0727.gradle`. Firma esterna.
