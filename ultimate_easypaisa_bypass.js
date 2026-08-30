Java.perform(function () {
    console.log("[*] ULTIMATE BYPASS: Initializing Stealth Mode for Easypaisa...");

    // 1. BLIND THE RASP ENGINE
    // We target the specific Log tags and classes seen in the crash logs
    var RASP = null;
    try { RASP = Java.use("pk.com.telenor.phoenix.RASP"); } catch (e) {}

    if (RASP) {
        console.log("[+] RASP class found! Neutralizing...");
        var methods = RASP.class.getDeclaredMethods();
        for (var i = 0; i < methods.length; i++) {
            var methodName = methods[i].getName();
            RASP[methodName].implementation = function () {
                console.log("[!] RASP call suppressed: " + methodName);
                return false; // Force all checks to fail/return safe values
            };
        }
    }

    // 2. CLOAK THE SYSTEM PROPERTIES (Anti-Emulator/Debug)
    var SystemProperties = Java.use("android.os.SystemProperties");
    SystemProperties.get.overload('java.lang.String').implementation = function (key) {
        if (key.indexOf("debug") !== -1) return "0";
        if (key.indexOf("secure") !== -1) return "1";
        if (key.indexOf("emu") !== -1) return "0";
        return this.get(key);
    };

    // 3. SSL PINNING BYPASS (The "Universal" logic)
    var TrustManagerImpl = Java.use('com.android.org.conscrypt.TrustManagerImpl');
    try {
        TrustManagerImpl.checkServerTrusted.overload('[Ljava.security.cert.X509Certificate;', 'java.lang.String', 'java.lang.String').implementation = function (chain, authType, host) {
            console.log("[+] Bypassing Conscrypt Pinning for: " + host);
            return chain; // Just return the chain, ignore the check
        };
    } catch (e) {
        console.log("[-] Conscrypt hook failed, trying standard OkHttp...");
    }

    // 4. PREVENT APP EXIT
    var System = Java.use("java.lang.System");
    System.exit.implementation = function(code) {
        console.log("[!] App tried to exit with code " + code + ". Blocking exit to keep traffic flowing.");
    };

    console.log("[*] STEALTH ACTIVE. Trigger the app now.");
});
