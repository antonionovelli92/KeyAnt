# KeyAnt 0.7.50

**[Scarica KeyAnt 0.7.50 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.50/KeyAnt-0.7.50.apk)**

**Impostazioni.** La pagina iniziale riunisce logo e ricerca, due pulsanti rapidi e una scheda dedicata ad ANT. I colori delle icone distinguono le sezioni. La lente cerca anche le impostazioni di KeyAnt, per esempio «mosaico». Anche ANT usa schede in vetro per i suggerimenti e pulsanti disegnati per invio e collegamenti. Quando premi una scheda, questa si comprime leggermente. Al rilascio, la vibrazione segue le impostazioni del dispositivo. Il riflesso segue il punto di contatto. Il numero di colonne si adatta allo spazio e alla dimensione del testo.

**GIF.** In Gesti e strumenti → Emoji e GIF trovi due selettori con anteprime. Per le categorie puoi scegliere Icona e nome, Scritte allineate, Solo icone o Attuale. Il primo stile mostra il nome della categoria attiva. Griglia resta la disposizione predefinita. Mosaico avvicina le miniature adattando la larghezza ai formati, senza deformarle. La sezione Recenti vuota lascia libero lo spazio per le immagini.

**Immagini.** Se il campo rifiuta l'immagine, la tastiera propone una scheda compatta. Incolla riprova tramite Android e può sostituire gli appunti. L'icona di download salva una copia in Galleria solo su richiesta, se disponibile. La ricezione dipende dal campo di destinazione.

**Vetro.** Su Android 12 e successivi è stata stabilizzata l'altezza della tastiera agganciata quando la sfocatura di sistema cambia stato.

Si installa sopra la 0.7.49. [Verifiche e continuità](CONTINUITA-0.7.50.md) · [Test](TEST-0.7.50.json) · [Firma e integrità](../releases/KeyAnt-0.7.50.json) · [Patch](../patches/KeyAnt-0.7.50-da-0.7.49.patch)

## Prove e limiti

L'APK usa il pacchetto `it.keyant.keyboard`, versione 0.7.50 (177). La firma resta compatibile con la 0.7.49.

- Il [rapporto dei test](TEST-0.7.50.json) elenca 149 prove automatiche eseguite sui sorgenti ricostruibili. La matrice GIF comprende Koi, iOS Liquid Glass, Xbox Clear e Classic, in chiaro e scuro, con due larghezze e le due viste emoji. Provati i cambi di categoria, il ritorno a Recenti, le scelte rapide e la ridisposizione di 41 elementi locali.
- Per la grafica delle impostazioni sono state usate schermate sintetiche dell’emulatore Android 16. Il riflesso si interrompe quando il movimento supera la soglia del trascinamento. Il feedback aptico richiede un dispositivo che lo supporti.
- La prova di incolla usa un campo locale che rifiuta i contenuti multimediali. Anche se Android accetta la richiesta di incolla, il campo potrebbe ignorare l’immagine. Nessun caricamento automatico e nessun salvataggio senza conferma tramite l’icona.
- Nello stress delle categorie GIF su iOS Liquid Glass, a 120 Hz emulati, due serie di 84 tocchi dopo una sessione prolungata hanno dato 303 fotogrammi in ritardo su 318. Riavviato l’intero emulatore, quattro serie con lo stesso APK hanno dato 15 su 971 (1,54%). Fonte gfxinfo, valore aggregato del processo. Questa misura non equivale alla frequenza di aggiornamento effettiva. Rimane aperta la verifica delle sessioni prolungate su hardware fisico.
- Restano da verificare la ricezione nei singoli editor, la ricerca GIF con servizio reale e la fluidità sui due schermi del Fold. La prova in emulazione a 120 Hz non garantisce la stessa resa sul telefono.

## Ricostruzione

Eseguire `python tools/restore_0750.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio iniziale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Albero verificato `795e8dc637cdc66df12b4103b7d724a354918f8f`. La [patch](../patches/KeyAnt-0.7.50-da-0.7.49.patch) si applica alla 0.7.49. [Istruzioni di compilazione](CONTINUITA-0.7.19.md). Dipendenza esterna per le prove Android `app/libs/sherpa-onnx-2.0.3.aar` con SHA-256 `4c766e2e74c9d33d595338c21fe3b305c73ba45d47e96a235675c33142a2ec50`. Firma esterna al progetto.

## Download verificato

Download integrale senza login o cookie dal link HTTPS di GitHub Releases in apertura, seguendo solo redirect HTTPS. HTTP 200, 229507878 byte e SHA-256 46c62505de6cc1ea8852f69f83944a225aa79e55b49779b39ec36e2416fb1379 identici all’APK firmato locale. Confermati pacchetto it.keyant.keyboard, versione 0.7.50 (177), firma v2 e v3 con lo stesso certificato della 0.7.49 e allineamento a 16 KB. Installata in emulazione. Installazione sul Fold da confermare.
