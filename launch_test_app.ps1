param(
    [string]$PackageName = "pk.com.telenor.phoenix"
)

$adb = "C:\Users\midre\AppData\Local\Android\Sdk\platform-tools\adb.exe"

Write-Host "[*] Launching $PackageName..."
& $adb shell "am start -n $PackageName/.views.home.SplashActivity"

Write-Host "[*] Watching logs for TLS errors..."
& $adb shell "logcat --buffer=main,system | grep -i 'ssl\|trust\|pinning\|handshake'"
