$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    $sdk = $env:ANDROID_SDK_ROOT
    if (!$sdk) { $sdk = $env:ANDROID_HOME }
    if (!$sdk) { throw 'Imposta ANDROID_SDK_ROOT o ANDROID_HOME.' }
    $bt = Join-Path $sdk 'build-tools/35.0.0'
    $androidJar = Join-Path $sdk 'platforms/android-35/android.jar'
    New-Item -ItemType Directory -Force build/classes,build/dex | Out-Null
    & "$bt/aapt2.exe" link -I $androidJar --manifest AndroidManifest.xml -o build/base.apk
    if ($LASTEXITCODE) { throw 'aapt2 non riuscito' }
    javac -source 8 -target 8 -classpath $androidJar -d build/classes Scelta.java Avvio.java
    if ($LASTEXITCODE) { throw 'javac non riuscito' }
    $classes = Get-ChildItem build/classes -Recurse -Filter *.class | ForEach-Object FullName
    java -cp "$bt/lib/d8.jar" com.android.tools.r8.D8 --min-api 29 --lib $androidJar --output build/dex @classes
    if ($LASTEXITCODE) { throw 'D8 non riuscito' }
    jar uf build/base.apk -C build/dex classes.dex
    if ($LASTEXITCODE) { throw 'jar non riuscito' }
    & "$bt/zipalign.exe" -f 4 build/base.apk build/ioVM-SwitchAI-unsigned.apk
    if ($LASTEXITCODE) { throw 'zipalign non riuscito' }
} finally { Pop-Location }
