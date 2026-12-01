# Ripresa KeyAnt 0.7.4

VersionCode 131; app `it.keyant.keyboard`. Commit sorgente locale `0c66906cc5d0378b0e42814229e24a11c5577657`, albero `3c1ab366f049ef975dac5b1435c8d20f61a63518`. Base 0.7.3 verificata: `b5385b4534c17222d650d6ff9c0493723d638597`. Il ramo GitHub è documentale: il commit sorgente si ricostruisce applicando le patch, non è un commit del ramo main.

## Ricostruzione

1. Seguire [CONTINUITA-0.7.3.md](CONTINUITA-0.7.3.md): sorgenti completi 0.6.97 e patch in ordine fino alla 0.7.3. Normalizzare i file della base a mode 100644 per confrontare gli alberi.
2. Applicare [KeyAnt-0.7.4-da-0.7.3.patch](../patches/KeyAnt-0.7.4-da-0.7.3.patch). Applicazione in indice separato verificata: produce esattamente l'albero sopra indicato.
3. `python3 tools/fetch-parakeet-runtime.py` per il runtime già previsto dalla 0.7.3. Nessun aggiornamento del modello o download vocale automatico introdotto.
4. Toolchain: Temurin 21.0.13.1+2, Gradle 8.14, SDK/build tools 36, target 35/min 26, ABI arm64-v8a e x86_64. Per questa build `-PkeyantNativePrebuiltDir=/percorso/native` usa le due libjni_latinime.so estratte dalla 0.7.3 verificata (APK SHA256 `f1927a94301730bd76e6b0c8f9adf46d31c0c79928766161c4da9dc97472f476`). I sorgenti JNI sono invariati.
5. Chiave originale esterna tramite `KEYANT_KEYSTORE`; mai pubblicare la chiave o i backup privati. Compilazione con un worker, Kotlin in-process, heap Gradle 3 GB. Test: `gradle -I gradle/keyant-0704.gradle :app:testReleaseUnitTest`; build: `gradle :app:assembleDebugNoMinify`. Questa variante non è debuggable e usa la firma originale.

## Verifiche e limiti

269 metodi distinti in 29 classi, zero fallimenti/errori/skip nei risultati finali consolidati. 276 combinazioni di orari sono all'interno di un metodo parametrizzato manualmente e non sono conteggiate come 276 metodi. Le suite generali sono state eseguite prima dell'ultimo affinamento del ciclo di vita autofill; le suite interessate 700/701/702, Access704 e V52 sono state rieseguite dopo. Gli stub 701/702 ora producono vere viste inline: una semplice lista di oggetti mai caricati non costituisce più una superficie valida. Il fixture 701 è stato ricorretto e rieseguito per evitare uno stubbing Mockito annidato. Nessuna asserzione funzionale rimossa per far passare il rilascio.

131 pattern compilati con ICU nativo; controllo della compatibilità del motore, non prova su dispositivo. Render nativi Android/Robolectric: sei pillole password chiare/scure a 320/400/700 dp ispezionate alla stessa scala, più tastierino landscape e anteprima evento. Le immagini sono sintetiche. Nessuno screenshot, video, testo digitato o dettaglio giornaliero personale pubblicato.

Lint vital della variante e compilazione superati; lint globale non dichiarato superato. APK verificata con apksigner, integrità ZIP, allineamento 16 KB e metadati. I 552 asset di contenuto e tutte le librerie native coincidono con 0.7.3; i profili DEX generati sono esclusi dal confronto perché dipendono dal nuovo codice.

Nessuna prova su telefono fisico, sessione reale NordVPN/SafeInCloud o misura di FPS/accuratezza reale. Non dichiarare errori zero: la prova sul Fold rimane necessaria per il ciclo di vita del browser e del provider esterno. Le abitudini vengono ponderate per app/lingua e contesto corrente, non per identità del destinatario.

## Consegna

APK `229039103` byte; SHA256 `aba01033a52dca2baad49f25aa3d75b2e634b39254f835544b331b3d1b6fff62`. Certificato SHA256 `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`, identico alla 0.7.3. Distribuzione tramite allegato diretto in chat; nessuna release binaria GitHub 0.7.4. Il file APK è stato salvato e il link consegnato usa il percorso sandbox, come richiesto.
