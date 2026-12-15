# ioVM - SwitchAI

App Android gratuita del canale [ioVideoMaker](https://www.youtube.com/@IoVideoMaker). Il doppio clic anteriore destro degli occhiali OhO Sunshine avvia l'assistente selezionato. Sono disponibili Alexa, Gemini e ChatGPT Voice. Progetto indipendente.

## Installazione

1. Scarica l'APK firmato da [Releases](../../releases).
2. Installa le app degli assistenti che vuoi usare e completa la loro configurazione.
3. Installa ioVM - SwitchAI e aprila. Al doppio clic, se Android mostra il selettore, scegli ioVM - SwitchAI e poi Sempre. Se si apre ancora la vecchia app, verifica il gestore del comando vocale negli avvii predefiniti. Tieni Google come assistente digitale per Gemini.
4. Per Gemini, associa il widget ufficiale dal selettore e prova l'opzione Gemini Live. Per Alexa, tieni attiva l'opzione Microfono Bluetooth per Alexa.

Il collaudo di riferimento è stato eseguito con OhO Sunshine e TCL NXTPAPER 70 Pro, Android 16. Per partire da schermo spento sul TCL è stato usato Extend Unlock con gli occhiali come dispositivo attendibile. Il telefono resta già sbloccato e il display si riaccende al comando. L'avvio da blocco effettivo non è supportato dalla configurazione collaudata. La compatibilità con altri dispositivi è da verificare.

## Se parli dell'app

Se presenti ioVM - SwitchAI in un video, in un articolo o sui social, ti chiedo di citare ioVideoMaker, autore del progetto, e di aggiungere il link al canale nella descrizione o nel post.

**Credito suggerito:** ioVM - SwitchAI, un progetto di [ioVideoMaker](https://www.youtube.com/@IoVideoMaker).

## Sviluppo

Servono JDK 17, Android SDK Platform 35 e Build Tools 35.0.0. Lo script build.ps1 compila e allinea un APK non firmato. Imposta ANDROID_SDK_ROOT oppure ANDROID_HOME sul percorso dell'SDK. Firma l'APK di sviluppo con una tua chiave. Una build firmata con una chiave diversa richiede un'installazione separata o la rimozione della versione firmata esistente.

Per una segnalazione su GitHub indica modello del telefono, versione Android, assistente e comportamento a schermo acceso o spento. Ometti dati personali e log integrali.

Codice distribuito con licenza MIT.
