# Ripresa KeyAnt 0.7.5

VersionCode 132; app `it.keyant.keyboard`. Commit sorgente locale `975d59ac425657bf54fcba708c2e65b9935204b6`, albero `3a16e7994c71d2cdf7d05b3ab5b651e712608e77`. Base 0.7.4 verificata: `3c1ab366f049ef975dac5b1435c8d20f61a63518`. Il ramo GitHub è documentale: il commit sorgente si ricostruisce applicando le patch, non è un commit del ramo main.

## Ricostruzione

1. Seguire [CONTINUITA-0.7.4.md](CONTINUITA-0.7.4.md): archivio completo 0.6.97 e patch in ordine fino alla 0.7.4. SHA256 archivio base `b8c9ddcb844141a836dd0ba873380a198fa4bb914430ac384868139b0623c57c`. Normalizzare i file della base a mode 100644 per confrontare gli alberi.
2. Applicare [KeyAnt-0.7.5-da-0.7.4.patch](../patches/KeyAnt-0.7.5-da-0.7.4.patch). Applicazione in indice separato verificata: produce esattamente l'albero sopra indicato.
3. `python3 tools/fetch-parakeet-runtime.py` recupera il runtime già previsto dalla 0.7.3, verificato con SHA256. Nessuna modifica al modello vocale.
4. Temurin 21.0.13.1+2, Gradle 8.14, SDK/build tools 36, target 35/min 26, ABI arm64-v8a e x86_64. Questa build usa `-PkeyantNativePrebuiltDir=/percorso/native` con le due `libjni_latinime.so` estratte dalla 0.7.4 verificata (SHA256 APK `aba01033a52dca2baad49f25aa3d75b2e634b39254f835544b331b3d1b6fff62`). Sorgenti e librerie JNI invariati.
5. Chiave originale esterna tramite `KEYANT_KEYSTORE`; mai pubblicare chiave o backup privati. Un worker, Kotlin in-process, heap Gradle 3 GB. Test: `gradle -I gradle/keyant-0705.gradle :app:testReleaseUnitTest`; build: `gradle :app:assembleDebugNoMinify`. La variante non è debuggable e usa la firma originale.

## Verifiche e limiti

351 metodi distinti in 40 classi, zero fallimenti/errori/skip nei risultati finali consolidati. La suite generale è stata eseguita prima dell'ultimo affinamento del lessico aggiuntivo; le nove classi interessate sono state rieseguite dopo, più il fixture visuale dopo la correzione del suo host di rendering. Non vengono sommate le ripetizioni. I test rapidi coprono otto combinazioni di larghezza/split, tocchi ripetuti e rilascio; non misurano probabilità di errore o FPS reali. 134 pattern compilati con ICU nativo.

Il percorso reale Suggest è verificato con un DictionaryFacilitator controllato: prova la composizione e la priorità delle proposte, non l'accuratezza del dizionario nativo su tutte le frasi. La sostituzione del suffisso usa un EditText e un ponte esplicito verso l'InputConnection. La verifica visuale usa viste Android e rendering Robolectric nativo: barra suggerimenti a 320/760 dp e quattro stati di pressione/rilascio. Il tema Xbox trasparente conserva la sua variante effettiva scura anche richiedendo la modalità chiara; non sono sei temi differenti. Il fixture della barra è collegato a una finestra e ricalcola la larghezza dopo il layout dell'host; i render iniziali non validi non sono le prove pubblicate.

Lint vital e compilazione superati; lint globale non dichiarato superato. APK verificata con apksigner, integrità ZIP, allineamento 16 KB e metadati. I 552 asset di contenuto e tutte le librerie native coincidono con 0.7.4; profili DEX generati esclusi dal confronto. Nessuna prova fisica Fold/Pixel, nessun benchmark di latenza o sessione reale delle app esterne. Video, testi digitati e statistiche personali non sono pubblicati.

## Consegna e rollback

APK `229040527` byte; SHA256 `4224261cb528b4b3a0dd3300dbb31c8cac85cc2fcbe6e00d07202fffc08e0501`. Certificato SHA256 `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`, identico alla 0.7.4. APK consegnata direttamente in chat; nessuna release binaria GitHub 0.7.5.

Per tornare al comportamento precedente, applicare la patch inversa a un checkout pulito 0.7.5 (`git apply -R`), quindi impostare un versionCode superiore alla versione installata e compilare con la stessa chiave. Verificare nuovamente firma e test prima della consegna. L'APK originale 0.7.4 ha versionCode 131: Android normalmente non consente di installarla sopra la 132. Non proporre disinstallazione come rollback ordinario, perché può cancellare dati e abitudini. Conservare sempre il backup dell'app prima di una migrazione manuale.
