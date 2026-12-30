# KeyAnt 0.7.22

**[Scarica KeyAnt 0.7.22 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.22/KeyAnt-0.7.22.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

- **iOS Liquid Glass** usa gli stessi valori per fondo, tasti e sfocatura sia in chiaro sia in scuro. Il passaggio automatico cambia solo i colori. In **Sfondo e trasparenza** trovi anche **Vetro profondo**.
- **Temi → Speciali → Synth · Voliera** ha un pannello integrato con nove uccellini, dischi in rilievo e quattro manopole. Tocca ●, digita, poi premi ▶ per ripetere il ritmo e ■ per fermarlo. Sono memorizzati soltanto intervalli approssimati tra tocchi, nella sessione corrente. Nessun testo o audio registrato dal pannello.
- Restano la scelta del suono di scrittura, i controlli sulle lettere a comparsa e le protezioni della 0.7.21.

[Test](TEST-0.7.22.json) · [Firma](../releases/KeyAnt-0.7.22.json) · [Patch](../patches/KeyAnt-0.7.22-da-0.7.21.patch)

## Vetro comune a giorno e notte

In precedenza la tinta perla nella variante chiara sostituiva l’opacità del fondo e i tasti chiari aggiungevano 16 punti al cursore. Ora i valori effettivi della variante chiara diventano il riferimento comune. In assenza di regolazioni personali, con satinatura attiva si parte dai seguenti valori.

| Profilo iOS Liquid Glass | Fondo | Tasti | Sfocatura profonda | Sfocatura precedente |
| --- | ---: | ---: | ---: | ---: |
| Più limpido | 62% | 54% | 19 dp | 9 dp |
| Meno limpido | 66% | 58% | 23 dp | 11 dp |

Le colonne valgono per entrambi i colori. Il tasto Invio mantiene la stessa soglia minima di contrasto in entrambe le versioni. Anche la curva di pressione è condivisa. Le precedenti impostazioni rimangono in memoria. Se c’erano valori diversi, si eredita il valore chiaro effettivo, comprensivo della vecchia compensazione. Le regolazioni successive dei due cursori comuni sono dirette, senza ulteriori incrementi. La tinta diurna è perla, quella notturna è grafite.

**Vetro profondo** aumenta il raggio richiesto al sistema. È attivo in assenza di un raggio personale sul profilo selezionato. Disattivandolo si ritrova il raggio precedente. Le due regolazioni restano distinte. Si rinnova la richiesta all’apertura di un campo e al cambio di larghezza della superficie One UI, evitando ripetizioni a ogni aggiornamento delle pillole. Restano le eccezioni per modalità opaca, risparmio energetico, accessibilità, modalità mobile e tastiera divisa con aperture trasparenti.

Il risultato visibile dipende da come Android compone le finestre. [Documentazione Android sulla sfocatura](https://source.android.com/docs/core/display/window-blurs). KeyAnt non acquisisce i pixel di altre applicazioni e non ingrandisce la schermata di WhatsApp. La richiesta accettata da One UI non certifica l’effetto visibile sul dispositivo.

![Confronto Android su una scena di prova identica](722/glass722.png)

Anteprima di test con scena sintetica. Chiaro a sinistra e scuro a destra, profilo più limpido. In alto il raggio normale, in basso il raggio profondo. Per simulare il fondo in laboratorio si usa il filtro locale sulla stessa immagine di prova. Tasti e tinte sono disegnati da KeyAnt. Il risultato del compositore One UI va controllato sul telefono.

## Synth · Voliera

| Chiaro | Scuro |
| --- | --- |
| ![Synth avorio](722/synth720-live-false.png) | ![Synth grafite](722/synth720-live-true.png) |

![Tempo sul pannello di controllo](722/tempo722-true.png)

I render di prova mostrano pannello e tasti, senza la barra delle pillole. Il pannello segue la larghezza della tastiera. Su finestre molto larghe il gruppo di comandi rimane centrato per contenere la deformazione. L’opzione **Lettere a comparsa in Synth** riattiva l’anteprima grande. La pressione è visibile direttamente sul disco.

- **●** inizia una sequenza nuova. Sono sufficienti pochi tocchi. Una seconda pressione termina la raccolta. Dopo 24 impulsi si arresta automaticamente.
- **▶** ripete il ritmo sotto forma di brevi suoni sintetici e impulsi luminosi. Senza una sequenza parte una prova di otto impulsi. **■** arresta il ciclo e gli echi in attesa. Il ritmo rimane disponibile fino al cambio di sessione.
- **1–4** cambiano il movimento e l’altezza del suono. Tocca il piccolo display per attivare o disattivare la risposta alla scrittura.
- Trascina verticalmente le manopole per **tono, eco, spazio stereo e tempo**. Il display mostra il valore e la scala. L’ultima manopola varia il tempo da 60 a 160 battiti al minuto.
- Per ascoltare il ritmo attiva i suoni dei tasti e **Suono del pannello**. Restano validi il volume, la modalità silenziosa e Non disturbare. Per usare il timbro anche in scrittura scegli **Suoni → Nerd → Synth · Voliera**. La scelta globale precedente resta invariata.

Il pannello riceve impulsi senza codici dei tasti. L’avvio di un nuovo campo, la chiusura o la rimozione del pannello azzerano la sequenza. Non scrive nel campo durante il replay. Nei campi password, nelle sessioni in incognito, in Klarna e nei campi di verifica riconosciuti il pannello rimane nascosto. Il display evidenzia l’avanzamento senza modificare o colorare il testo dell’app ospite.

Riferimenti di progetto per [controlli interattivi e display](https://x.com/RaotoleAditya/status/2137531050972926295) e [ingombro sul telefono](https://x.com/its_xlab/status/2137660226753180117). Grafica e suoni locali. Nessun filmato di riferimento incluso.

## Consegna verificata

Il 30 dicembre 2026 il [download diretto](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.22/KeyAnt-0.7.22.apk) ha restituito HTTP 200 senza account o cookie, seguendo solo reindirizzamenti HTTPS. Il file completo ha dimensione e SHA-256 identici alla copia firmata. Verificati allineamento a 16 KB, versione 0.7.22, codice 149, pacchetto, firme v2 e v3 e corrispondenza del certificato con la 0.7.21. Permessi invariati. Installazione sul dispositivo da confermare.

## Verifiche e ripresa

La suite selezionata comprende i 783 metodi della versione precedente e 11 prove aggiuntive, con verifiche aggiornate per l’opacità condivisa, l’interruttore del movimento e il rinnovo del vetro al cambio di larghezza. Sul codice definitivo una prova ha restituito una previsione vuota durante la matrice di 8.192 combinazioni. L’intera classe KeyAnt717Test è stata ripetuta isolatamente sullo stesso codice e ha superato la matrice. La soglia di risposta di 40 ms è rimasta invariata. Il motivo del primo risultato non è stato isolato. Il conteggio riporta i metodi unici e il rapporto conserva anche l’errore iniziale.

La [prova audio separata](../tools/SynthAudio722Test.java) ha verificato le chiamate a SoundPool, il primo impulso, il bilanciamento stereo dell’eco, lo stop, Silenzioso, Non disturbare e la preferenza di scrittura. Per ripeterla, copiare il file in app/src/test/java/helium314/keyboard/keyforma/ e passare `-PkeyantTestClasses=SynthAudio722Test` alla suite. Eseguiti anche 18.048 controlli di testo e calendario. Robolectric, grafica Android nativa e verifiche JVM. Restano da verificare la resa del vetro su One UI, la latenza audio, il volume percepito e la comodità su Fold. Nessuna installazione fisica confermata.

Pacchetto it.keyant.keyboard, versione 0.7.22, codice 149. APK di 229319350 byte. SHA-256 `8377569fee0a6256752798f2b28922e2e49d3fa2d4e5723b68675f7953e378a4`. Albero sorgenti `103fb366a3bdbe2531f15e7d62bbe0383e88bd20`. Autorizzazione specifica per ogni pubblicazione. Usare il link pubblico HTTPS di GitHub Releases e ripetere la verifica anonima del file completo prima della consegna.

Per riprodurre i sorgenti usare la patch sulla 0.7.21 pulita o `python tools/restore_0722.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ricostruzione verificata. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md) con `gradle/keyant-0722.gradle`. Firma esterna. Sono mantenute le [protezioni della 0.7.21](CONTINUITA-0.7.21.md).
