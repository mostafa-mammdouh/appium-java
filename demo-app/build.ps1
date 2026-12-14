$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $true

if (-not $env:ANDROID_HOME) {
    throw 'Set ANDROID_HOME to your Android SDK directory.'
}

$isWindowsHost = $IsWindows
$exe = if ($isWindowsHost) { '.exe' } else { '' }
$scriptExtension = if ($isWindowsHost) { '.bat' } else { '' }
$tools = Join-Path $env:ANDROID_HOME 'build-tools/35.0.0'
$androidJar = Join-Path $env:ANDROID_HOME 'platforms/android-35/android.jar'
$out = Join-Path $PSScriptRoot '../target'
$classes = Join-Path $out 'demo-classes'
$dex = Join-Path $out 'demo-dex'
$keystore = Join-Path $out 'demo-debug.p12'
$unsigned = Join-Path $out 'demo-unsigned.apk'
$aligned = Join-Path $out 'demo-aligned.apk'
$apk = Join-Path $out 'demo-catalog.apk'

New-Item -ItemType Directory -Force -Path $classes, $dex | Out-Null
& javac --release 8 -classpath $androidJar -d $classes (Join-Path $PSScriptRoot 'src/CatalogActivity.java')
& jar --create --file (Join-Path $out 'demo-classes.jar') -C $classes .
& (Join-Path $tools "d8$scriptExtension") --lib $androidJar --output $dex --min-api 23 (Join-Path $out 'demo-classes.jar')
& (Join-Path $tools "aapt2$exe") link -I $androidJar --manifest (Join-Path $PSScriptRoot 'AndroidManifest.xml') -o $unsigned
& jar --update --file $unsigned -C $dex classes.dex
& (Join-Path $tools "zipalign$exe") -f 4 $unsigned $aligned
if (-not (Test-Path -LiteralPath $keystore)) {
    # This key signs only the fictional test app.
    & keytool -genkeypair -keystore $keystore -storetype PKCS12 -storepass android -keypass android -alias demo -dname 'CN=Demo Catalog' -keyalg RSA -validity 3650
}
& (Join-Path $tools "apksigner$scriptExtension") sign --ks $keystore --ks-pass pass:android --out $apk $aligned
& (Join-Path $tools "apksigner$scriptExtension") verify $apk
