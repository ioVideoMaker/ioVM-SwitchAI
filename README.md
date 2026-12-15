# ioVM - SwitchAI

**Use the assistant button you already have to talk to the AI you choose.**

ioVM - SwitchAI is a free, independent Android app from [ioVideoMaker](https://www.youtube.com/@IoVideoMaker). Its goal is to turn the assistant control on Bluetooth headphones, earbuds, and smart glasses into a shortcut to Alexa, Gemini, or ChatGPT Voice. Pick an assistant in the app, then use the same button or gesture on your accessory.

## Does it work with my device?

The app listens for Android's `VOICE_COMMAND` action. A compatible accessory must send a gesture that Android delivers as that action and Android must let ioVM - SwitchAI handle it. Some buttons use media controls or a manufacturer-specific app instead. The Bluetooth audio route and screen-off behavior can also vary by phone and assistant.

**Test setup:** OhO Sunshine glasses, TCL NXTPAPER 70 Pro, Android 16. The front-right double click launched all three assistants. The screen-off setup used Extend Unlock with the glasses as a trusted Bluetooth device. The phone was already unlocked and the display woke when the assistant started. Starting a new session from a genuinely locked phone failed on this setup. Other headphones, earbuds, phones, and gestures are welcome as community tests.

## Install and try it

1. Download the signed APK from [Releases](../../releases) and install it. Install and set up the assistant apps you want to use.
2. Open ioVM - SwitchAI and pick an assistant. Use your accessory's assistant gesture. If Android asks which app should handle it, choose ioVM - SwitchAI and select **Always**. If your previous app still opens, check its Android default settings. Keep Google as the digital assistant for the tested Gemini setup.
3. For Gemini, add the official Gemini widget using the setup button in ioVM - SwitchAI, then try **Gemini Live**. For Alexa, keep the Bluetooth microphone option enabled if you want to try the tested routing behavior.
4. Start with the phone unlocked and the screen on. Test from across the room to check both the accessory microphone and the audio you hear. Test screen-off and locked behavior separately.

## Adapt it with an AI coding assistant

You can start by reporting what your accessory does. If you have an AI coding assistant that can work with local files and Android tools, copy the prompt below and fill in the brackets. Use the repository source as the starting point. The APK in Releases is the reference build you can try on your phone.

> I want to use ioVM - SwitchAI with **[headphone, earbud, or glasses make and model]** on **[phone model and Android version]**. The assistant gesture is **[button or gesture]**. It currently **[describe what happens]**. My preferred assistant is **[Alexa, Gemini, or ChatGPT Voice]**.
>
> Start with the source at https://github.com/ioVideoMaker/ioVM-SwitchAI. Read AndroidManifest.xml, Avvio.java, Scelta.java, and build.ps1. The manifest registers the Android voice command handler. Scelta stores the selected assistant and widget settings. Avvio receives the command and launches the chosen assistant.
>
> First check whether my accessory already works with the released APK. If it does not, help me identify what Android receives when I press the button, using read-only diagnostics where possible. Explain what you can verify and ask me only for steps that require me to handle the phone or accessory. If the gesture uses a different mechanism, confirm there is a supported Android or manufacturer integration before proposing code changes.
>
> Keep Android's lock-screen protections in place and preserve the existing OhO behavior. If a change is needed, make the smallest compatible change in a fork or local branch. Build an APK with a development signing key and explain how I can test it without losing my existing installation. Check the real button gesture, microphone input, audio output, and screen-on, screen-off, and genuinely locked states separately. Test without a computer and after reboot if you can. Mark untested cases explicitly.
>
> Summarize the phone, Android version, accessory, gesture, and results so I can report them in a GitHub issue. If there is a working change, prepare a pull request with the same test notes. Leave personal data, unfiltered logs, and signing keys out of anything public.

If you tested a device, report the exact model and gesture in [Issues](../../issues). A confirmed result without code changes helps too.

## Build from source

On Windows, install JDK 17, Android SDK Platform 35, and Android SDK Build Tools 35.0.0. Set `ANDROID_SDK_ROOT` or `ANDROID_HOME` to your SDK directory and run `./build.ps1`. The output is an unsigned APK under `build/`.

Use your own development key to sign it. Android requires the original signing key to update an installed release with the same package ID. To keep the official app installed while testing a fork, give the fork its own Android application ID and update its internal package references accordingly.

## If you cover the app

If you feature ioVM - SwitchAI in a video, article, or social post, please credit **ioVideoMaker** and link to [the YouTube channel](https://www.youtube.com/@IoVideoMaker) in the description or post.

**Suggested credit:** ioVM - SwitchAI, a project by [ioVideoMaker](https://www.youtube.com/@IoVideoMaker).

Source code is released under the [MIT License](LICENSE).
