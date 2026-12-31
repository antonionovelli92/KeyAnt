# KeyAnt 0.7.29

**[Scarica KeyAnt 0.7.29 · APK](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.7.29/KeyAnt-0.7.29.apk)**

Aggiornamento con la firma originale. Installa sopra la versione precedente.

Nel tema **iOS Liquid Glass**, apri **Sfondo e trasparenza → Livello del fondo**.

- **Liquid Glass · Aurora** mantiene l’aspetto originale. Prima, sul tema iOS, anche «Liquid Glass» e «Predefinito del tema» producevano lo stesso fondo. Ora la voce **Al cambio di tema** permette di decidere come comportarsi sugli altri temi.
- **Liquid Glass · Prisma** ha un riflesso più sottile e sfumato verso gli angoli. I tasti bianchi in modalità chiara e grigio neutro in modalità scura lasciano passare meno colore. Il fondo attenua meglio lo stacco fra una foto e i margini scuri.
- I valori impostati manualmente restano salvati. Per provare la nuova taratura di Prisma scegli fondo al **62%**, tasti al **76%**, sfocatura a **22 dp** e riflessi al **75%**. Chiaro e scuro condividono le regolazioni.

## Come confrontarli

Le immagini mostrano il disegno Android dei tasti su scene sintetiche. Aurora con Vetro leggero è a sinistra, Prisma a destra, tema chiaro sopra e scuro sotto. Lo sfondo delle scene è filtrato localmente per simulare la sfocatura. L’intensità sul telefono dipende dal compositore del sistema.

![Fondo multicolore](VETRO-0.7.29-0.png)

![Foto verticale con margini neri](VETRO-0.7.29-1.png)

![Fondo uniforme](VETRO-0.7.29-2.png)

![Ricerca su fondo colorato](VETRO-0.7.29-3.png)

Il profilo Prisma rimuove il secondo riflesso interno che disegnava una cornice anche su una superficie piatta. Il bordo di una fotografia stretta resta parte del contenuto sottostante. Lo stacco può ancora essere visibile. Su un fondo locale del Maker la lente può deformare il disegno. Su finestre esterne KeyAnt si affida alla sfocatura di sistema e non cattura lo schermo. Se il sistema la sospende, resta la protezione con opacità minima di 216 su 255.

Le chiavi delle impostazioni esistenti sono conservate. Con Aurora si può seguire il nuovo tema, mantenere Aurora o usare il vetro standard sugli altri temi. Per le tastiere diverse da iOS Liquid Glass il selettore conserva tutte le opzioni. Prisma resta facoltativo. Le dimensioni e le aree di tocco restano invariate.

## Ripresa e build

Applicare la [patch](../patches/KeyAnt-0.7.29-da-0.7.28.patch) alla 0.7.28 pulita oppure usare `python tools/restore_0729.py KeyAnt-0.6.97-sorgenti.zip ricostruzione` con [l’archivio originale](https://github.com/antonionovelli92/KeyAnt/releases/download/v0.6.97/KeyAnt-0.6.97-sorgenti.zip). Ripristino verificato. Seguire le [istruzioni di build](CONTINUITA-0.7.19.md), inclusa la libreria vocale esterna in app/libs, usando gradle/keyant-0729.gradle. Per ripetere la selezione di test, impostare -PkeyantTestClasses con il valore di keyantTestClasses nel [rapporto](TEST-0.7.29.json). Firma esterna. Ripetere la verifica anonima del download completo per ogni nuova versione autorizzata.

## Verifiche

La selezione di regressione comprende 224 metodi distinti di 25 classi. Alla prima esecuzione la prova di chiusura del selettore cercava la vecchia voce «Liquid Glass» su un altro tema. Aggiornata l’etichetta attesa a «Liquid Glass · Standard» e aggiunta la prova di selezione e ritorno tra Prisma e Aurora senza perdita di opacità. Il rapporto usa l’ultima esecuzione completa di ogni classe. Tutti i metodi della selezione sono passati. La suite storica integrale non è stata rieseguita.

- Controlli di regressione su impostazioni, sfocatura, ripristino delle preferenze della 0.7.28, anteprime, scrittura, suggerimenti, pillole, messaggi, OTP e appunti. Altre 18.048 verifiche sintetiche di calendario e scrittura con Stress711.
- [Prova di cambio campo](../tools/GlassEditors729Test.java) con Android simulato in Robolectric. 16 profili EditorInfo con identificativi di launcher, impostazioni, chat, social, email, browser, foto e moduli. Tre larghezze, due modalità, cinque selezioni e tre stati di sfocatura per 1.440 disegni del fondo. La prova verifica l’opacità al centro durante le transizioni. I nomi dei pacchetti sono dati di test, senza avviare le applicazioni corrispondenti.
- Confronto delle scene sintetiche. In modalità scura, alla quota 54 px della foto con bande nere, fra x=10 e x=167 il divario nel canale verde scende da 145 a 84 livelli su 255. In chiaro scende da 148 a 96. La riduzione descrive quei punti specifici del test. I due riquadri di Aurora su fondo multicolore coincidono pixel per pixel con quelli della 0.7.28. Verificato che la curva di luce di Prisma non introduca una seconda cresta visibile sul fondo uniforme.

Pacchetto it.keyant.keyboard, versione 0.7.29, codice 156. APK da 229331638 byte. SHA-256 `72f88369d692dee2279feade536c2fe273b1b8c91d468c3b3cbbe1e46526c25e`. Albero sorgenti `d96147d36264265141215c79185d9e1fc4fc4190`. [Metadati della firma e della patch](../releases/KeyAnt-0.7.29.json). Permessi invariati dalla 0.7.28.

## Consegna verificata il 31 dicembre 2026

Download integrale dal link HTTPS in apertura, senza account né cookie, seguendo solo reindirizzamenti HTTPS. Risposta HTTP 200. I 229331638 byte e lo SHA-256 coincidono con l’APK originale. Confermati it.keyant.keyboard 0.7.29 (156), firme v2 e v3 valide, certificato identico alla 0.7.28 e allineamento a 16 KB.

Aggiornamento dalla 0.7.28 riuscito sull’emulatore Android 16 x86_64. Con il tema iniziale la tastiera si è aperta sulla Home, nel campo nome di Contatti e nella ricerca delle Impostazioni, dove ho digitato «wifi» con quattro tocchi. Ho selezionato Prisma e verificato i valori 62%, 76% e 22 dp nel pannello. Durante le prove ci sono stati blocchi di servizi Android e brevi disconnessioni ADB. Nei registri disponibili non ho trovato blocchi di KeyAnt. Le prove non danno una misura di fluidità. Restano da verificare l’installazione sul telefono e la resa reale in One UI e WhatsApp.
