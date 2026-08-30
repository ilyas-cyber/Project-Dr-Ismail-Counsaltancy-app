param(
    [string]$PackageName = "pk.com.telenor.phoenix"
)

$adb = "C:\Users\midre\AppData\Local\Android\Sdk\platform-tools\adb.exe"
$report = @()

# 1. ADB Connection
$devices = & $adb devices | Select-String "device$"
if ($devices) {
    $report += "[PASS] ADB connected ($($devices.Count) devices)"
} else {
    $report += "[FAIL] ADB not connected"
    $report | Out-String | Write-Host
    exit 1
}

# 2. Emulator Detection
$emulator = & $adb devices | Select-String "emulator-"
if ($emulator) {
    $report += "[PASS] Emulator detected"
} else {
    $report += "[FAIL] No emulator found"
}

# 3. Proxy Configuration
$proxy = & $adb shell settings get global http_proxy
if ($proxy -match "192\.168\.") {
    $report += "[PASS] Proxy configured: $proxy"
} else {
    $report += "[FAIL] Proxy not configured or incorrect: $proxy"
}

# 4. Burp Listener Reachability (Ping host)
$hostIP = $proxy.Split(":")[0]
$ping = & $adb shell ping -c 1 $hostIP
if ($LASTEXITCODE -eq 0) {
    $report += "[PASS] Host ($hostIP) reachable from emulator"
} else {
    $report += "[FAIL] Host ($hostIP) not reachable"
}

# 5. App Installation
$installed = & $adb shell pm list packages $PackageName
if ($installed) {
    $report += "[PASS] Package $PackageName installed"
} else {
    $report += "[FAIL] Package $PackageName NOT installed"
}

# 6. System CA Check
$systemCerts = & $adb shell ls /system/etc/security/cacerts/9a5ba575.0 2>$null
if ($LASTEXITCODE -eq 0) {
    $report += "[PASS] Burp CA (likely) in System Store"
} else {
    $report += "[WARN] Burp CA not found in System Store (9a5ba575.0)"
}

# Output Report
Write-Host "`n--- ANDROID BURP DIAGNOSTIC REPORT ---" -ForegroundColor Cyan
foreach ($line in $report) {
    if ($line -match "PASS") { Write-Host $line -ForegroundColor Green }
    elseif ($line -match "FAIL") { Write-Host $line -ForegroundColor Red }
    else { Write-Host $line -ForegroundColor Yellow }
}
