param(
    [string]$ProxyIP = "192.168.10.3",
    [string]$ProxyPort = "8080"
)

$adb = "C:\Users\midre\AppData\Local\Android\Sdk\platform-tools\adb.exe"

Write-Host "--- Android Burp Lab Setup ---" -ForegroundColor Cyan

# 1. Root & Remount
Write-Host "[*] Restarting ADB as root..."
& $adb root
Write-Host "[*] Remounting system as RW..."
& $adb shell "mount -o rw,remount /"

# 2. Inject Certificate
if (Test-Path "C:\Users\midre\AndroidStudioProjects\MyApplication\cacert.der") {
    Write-Host "[*] Pushing Burp CA..."
    & $adb push "C:\Users\midre\AndroidStudioProjects\MyApplication\cacert.der" /data/local/tmp/cacert.der
    & $adb shell "cp /data/local/tmp/cacert.der /system/etc/security/cacerts/9a5ba575.0"
    & $adb shell "chmod 644 /system/etc/security/cacerts/9a5ba575.0"
    Write-Host "[PASS] Certificate injected." -ForegroundColor Green
} else {
    Write-Host "[FAIL] cacert.der not found in project root." -ForegroundColor Red
    exit 1
}

# 3. Configure Proxy
Write-Host "[*] Configuring global proxy to $($ProxyIP):$($ProxyPort)..."
& $adb shell "settings put global http_proxy $($ProxyIP):$($ProxyPort)"
& $adb shell "settings put global global_http_proxy_host $ProxyIP"
& $adb shell "settings put global global_http_proxy_port $ProxyPort"

# 4. Restart Frida Server
Write-Host "[*] Starting Frida server..."
& $adb shell "pkill frida-server; /data/local/tmp/frida-server &"

Write-Host "[SUCCESS] Lab setup complete. Please launch the app manually or via launch_test_app.ps1" -ForegroundColor Cyan
