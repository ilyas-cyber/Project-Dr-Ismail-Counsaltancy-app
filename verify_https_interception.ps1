param(
    [string]$PackageName = "pk.com.telenor.phoenix"
)

Write-Host "--- HTTPS Interception Verification ---" -ForegroundColor Cyan

# Check if process is running
$pid = & "C:\Users\midre\AppData\Local\Android\Sdk\platform-tools\adb.exe" shell "pidof $PackageName"
if (-not $pid) {
    Write-Host "[FAIL] App is not running. Please launch it first." -ForegroundColor Red
    exit 1
}

Write-Host "[*] Attaching Frida stealth script to PID $pid..."
frida -U -p $pid -l C:\Users\midre\AndroidStudioProjects\MyApplication\stealth_capture.js
