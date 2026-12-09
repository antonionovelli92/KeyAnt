# Ripresa KeyAnt 0.7.6

VersionCode 133; app `it.keyant.keyboard`. Commit sorgente locale `acf3b720149ad193030e63d711d99e5e84b86083`, albero `b67b3f8d6b93e35bfc66ca67f68b2ef4b2993f85`. Base 0.7.5 verificata: `3a16e7994c71d2cdf7d05b3ab5b651e712608e77`. Il repository GitHub è documentale: il sorgente si ricostruisce con le patch.

## Ricostruzione

1. Seguire [CONTINUITA-0.7.5.md](CONTINUITA-0.7.5.md): archivio completo della release 0.6.97 e patch in ordine 0.6.98, 0.6.99, 0.7.0 fino a 0.7.5. SHA256 archivio base `b8c9ddcb844141a836dd0ba873380a198fa4bb914430ac384868139b0623c57c`. Normalizzare i file base a mode 100644 per confrontare gli alberi.
2. Applicare [KeyAnt-0.7.6-da-0.7.5.patch](../patches/KeyAnt-0.7.6-da-0.7.5.patch). Applicazione in indice separato verificata: produce esattamente l'albero sopra indicato.
3. `python3 tools/fetch-parakeet-runtime.py` recupera il runtime già previsto dalla 0.7.3, verificato con SHA256. Modello vocale invariato.
4. Temurin 21.0.13.1+2, Gradle 8.14, SDK/build tools 36, target 35/min 26, ABI arm64-v8a e x86_64. Questa build usa `-PkeyantNativePrebuiltDir=/percorso/native` con le due `libjni_latinime.so` estratte dalla 0.7.5 verificata (SHA256 APK `4224261cb528b4b3a0dd3300dbb31c8cac85cc2fcbe6e00d07202fffc08e0501`). Sorgenti e librerie JNI invariati.
5. Chiave originale esterna tramite `KEYANT_KEYSTORE`; mai pubblicare chiave o backup privati. Un worker, Kotlin in-process, heap Gradle 3 GB. Test: `gradle -I gradle/keyant-0706.gradle :app:testReleaseUnitTest`; build: `gradle :app:assembleDebugNoMinify`. La variante non è debuggable e usa la firma originale.

## Verifiche e limiti

375 metodi distinti in 42 classi, zero fallimenti/errori/skip nella nuova esecuzione completa dopo il ripristino del workspace. I risultati precedenti rimossi dalla manutenzione non sono sommati. Il test iniziale prima del ripristino aveva individuato uno spostamento di 22 px nella nuova capsula: corretto registrando la superficie come barra completa. Il fixture aggiorna anche lo sfondo del proprio host al cambio tema.

I test rapidi coprono otto combinazioni di larghezza/split, tocchi ripetuti e rilascio, senza misurare errori reali o FPS. 134 pattern compilati con ICU nativo. Il percorso reale Suggest usa un DictionaryFacilitator controllato: prova composizione e priorità, non accuratezza del dizionario su tutte le frasi. La sostituzione del suffisso usa EditText e un ponte esplicito verso InputConnection. I render usano viste Android e Robolectric nativo SDK 35: nuova capsula a 320/760 dp in chiaro/scuro NuPhy, codice ricevuto e contenuto del menu. Il menu reale è scorrevole e alto 310 dp; il render esteso ne mostra il contenuto. Solo i render finali ispezionati sono pubblicati.

Compilazione e test selezionati superati; lint globale non dichiarato superato. APK verificata con apksigner, integrità ZIP, allineamento 16 KB e metadati. I 552 asset di contenuto e tutte le librerie native coincidono con 0.7.5; profili DEX generati esclusi dal confronto. Nessuna prova fisica Fold/Pixel o sessione reale PayPal/NordVPN. Android può oscurare i codici al listener: limite descritto nelle [novità](AGGIORNAMENTO-0.7.6.md). Video, testi digitati e statistiche personali non sono pubblicati.

## Consegna e rollback

APK `229046587` byte; SHA256 `053565763d8c938d0599e9bb4ccab2f1039c08d70d0f05ca9dab9835ffff7ea1`. Certificato SHA256 `bf7bc5998c63e50de960d4506499dce857cea819468673d0ca52d31bed527aa4`, identico alla 0.7.5. APK consegnata direttamente in chat; nessuna release binaria GitHub 0.7.6.

Per tornare al comportamento precedente, applicare la patch inversa a un checkout pulito 0.7.6 (`git apply -R`), poi impostare un versionCode superiore alla versione installata e compilare con la stessa chiave. Verificare nuovamente firma e test. L'APK originale 0.7.5 ha versionCode 132: Android normalmente non consente di installarla sopra la 133. Non proporre disinstallazione come rollback ordinario, perché può cancellare dati e abitudini.
