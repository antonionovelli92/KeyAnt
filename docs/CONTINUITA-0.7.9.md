# KeyAnt 0.7.9 · 17 dicembre 2026

**[Scarica l’APK per Android](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.9/KeyAnt-0.7.9.apk)** · [Release v0.7.9](https://github.com/antonionovelli92/KeyAnt/releases/tag/v0.7.9)

La 0.7.8 è stata provata sul telefono. La 0.7.9 mantiene il pacchetto `it.keyant.keyboard` e passa da versionCode 135 a 136 con lo stesso certificato. Scegliere **Aggiorna**. Se Android segnala una firma incompatibile, fermarsi senza disinstallare l’app.

## Scegliere il fondo

Aprire **Sfondo e trasparenza → Livello del fondo**. Le percentuali indicano quanto il fondo copre ciò che sta sotto. L’interruttore generale **Disattiva trasparenze** ha la precedenza e conserva i valori salvati.

| Livello | Cosa si vede |
| --- | --- |
| Predefinito del tema | Segue il tema. iPhone · Vetro usa il vetro, Xbox Anniversary torna al 28%. La Xbox classica conserva la sua scocca originale. |
| Trasparente | Opacità al 28%, senza sfocatura. Per la Xbox verde scegliere questo livello per vedere bene attraverso la scocca. |
| Più solido | Opacità al 64%, senza sfocatura. Il livello è fisso anche quando le regolazioni personali delle barre sono diverse. |
| Solido | Opacità al 100%, senza sfocatura. I tasti mantengono il proprio materiale. |
| Personalizzato | Recupera le regolazioni della 0.7.8 e permette di regolare materiale, opacità, barre e sfocatura semplice. |
| Liquid Glass | Su qualsiasi tema. Parte dal 60% di opacità e 32 dp di sfocatura, salvo i valori già impostati. |

Le scelte salvate restano disponibili. Il vecchio livello con identificatore `saved` si chiama **Personalizzato**. In assenza di una scelta esplicita, KeyAnt riconosce le regolazioni già presenti. Il comando «Ripristina fondo predefinito» segue il tema. Per tornare ai cursori salvati dire «Usa fondo personalizzato». Il comando «Imposta fondo Liquid Glass» attiva il vetro.

## Confronto delle anteprime

Da sinistra a destra si vedono iPhone · Vetro chiaro e scuro, Xbox classica e Xbox Anniversary verde. Dall’alto verso il basso si vedono Trasparente, Più solido, Solido e Liquid Glass.

![Quattro modalità su quattro temi](KeyAnt-0709-materials.png)

Anteprime renderizzate dalle viste Android con Robolectric, sfondo dimostrativo e canvas software. Per il confronto sono state mantenute le stesse dimensioni. La resa del compositore e della GPU del Fold va verificata sul dispositivo.

## Come funziona il vetro

- Lo sfondo dell’app aperta viene sfocato dal sistema con [la sfocatura tra finestre di Android](https://source.android.com/docs/core/display/window-blurs). Servono un dispositivo compatibile e contenuto visibile sotto la tastiera. Con il risparmio energetico, il centro aperto in modalità divisa o altre limitazioni del sistema, KeyAnt aumenta la copertura della tinta. Su fondo uniforme ci sarà poco da sfocare.
- La tastiera non cattura lo schermo. L’ingrandimento riguarda solo immagini, scocche e altri motivi di fondo disegnati da KeyAnt. Su Android 13 e successivi con accelerazione grafica, `OpticalLayer709` registra il disegno su un RenderNode. Una sfocatura locale da 2,4 dp e uno shader AGSL campionano l’immagine con ingrandimento centrale 1,04× e curvatura negli ultimi 12 dp. La modalità compatibile usa una copia ridotta e filtrata del solo disegno locale con una griglia 64 × 40. Lettere, icone e aree di tocco restano fuori da queste trasformazioni.
- A riposo `Lens708` non disegna linee, ombre o gradienti sul perimetro. Il vetro omette anche la cornice decorativa della scocca Xbox. Al tocco compare una luce diffusa per circa 145 ms, attenuata in modalità scura e disattivata quando le animazioni di sistema sono spente.
- La scelta fra tocco rapido e inizio dello scorrimento usa il tempo degli eventi Android. Il codice della vibrazione e le sue impostazioni sono identici alla 0.7.8. Nessun accorpamento degli impulsi.

## Verifiche

[Esiti per classe e metodo](TEST-0.7.9.json) · [Impronte del pacchetto e dei componenti nativi](../releases/KeyAnt-0.7.9.json)

La selezione ha superato **532 test in 56 classi**, senza errori o esclusioni. Include i 478 metodi precedenti. Sono state aggiornate le aspettative sui nomi e sui livelli del fondo, la verifica del catalogo a 381 temi e l’inizializzazione del database simulato degli appunti nei test storici. Le verifiche coprono anche Authenticator, OTP, suggerimenti, gesti, appuntamenti, promemoria e chiamate.

Nella nuova prova di digitazione, la sequenza di 168 caratteri viene ripetuta su tastiera intera e divisa con entrambi i profili Classico e Preciso. La prova confronta il testo completo, le pressioni e le richieste al vibratore simulato. Il test originale delle 40 pressioni è invariato. Si verificano anche l’assenza di bordi a riposo su fondo chiaro e scuro, il ritorno a riposo, la geometria della lente, la creazione dello shader e l’apertura delle impostazioni su schermo stretto e largo.

Sul Fold verificare l’angolo superiore destro su una pagina con disegni e testo che scorrono dietro la tastiera e su una pagina nera. Alternare iPhone chiaro, scuro e Xbox classica. Controllare la risposta reale della vibrazione con doppie e spazi, le due metà aperte, il risparmio energetico e il gestore password. La prova automatica non misura il motore fisico, il tempo dei fotogrammi o la resa della GPU del dispositivo.

## Riprendere lo sviluppo

1. Partendo dall’albero della 0.7.8, usare `git apply --check` e poi applicare la [patch](../patches/KeyAnt-0.7.9-da-0.7.8.patch).
2. In alternativa scaricare [la base sorgente 0.6.97](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip) e avviare `python tools/restore_0709.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` dalla radice di questo repository. Il nome della sottocartella segue l’archivio di partenza. L’albero verificato per la 0.7.9 è `1e546028b092de654c9d2b31d97d638c6eb2239b`.
3. Usare JDK 21, SDK e Build Tools 36 e Gradle 8.14. Recuperare il runtime con `python tools/fetch-parakeet-runtime.py`. Con le librerie native compatibili in una directory esterna, eseguire i comandi seguenti.

```bash
opts=(--max-workers=3 -Dorg.gradle.jvmargs=-Xmx4050m -Pkotlin.compiler.execution.strategy=in-process "-PkeyantNativePrebuiltDir=$PWD/../native")
bash gradlew "${opts[@]}" -I gradle/keyant-0709.gradle :app:testReleaseUnitTest
bash gradlew "${opts[@]}" :app:assembleDebugNoMinify
```

Su Windows usare gradlew.bat e una directory temporanea breve con `-PkeyantTestTmp`. La release è stata compilata senza firma automatica e poi firmata privatamente con apksigner. Controllare sempre il certificato. La chiave resta fuori da Git e da GitHub Releases. Per ripristinare il comportamento precedente come aggiornamento occorre una build con la stessa firma e versionCode superiore a 136.
