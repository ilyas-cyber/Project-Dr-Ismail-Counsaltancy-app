Java.perform(function () {
    console.log("[*] AGGRESSIVE RASP BYPASS: Neutralizing pk.com.telenor.phoenix threats...");

    // 1. NEUTRALIZE SYSTEM EXIT (Keep the app alive)
    var System = Java.use("java.lang.System");
    System.exit.implementation = function (code) {
        console.log("[!] System.exit(" + code + ") blocked! Staying alive...");
    };

    var Activity = Java.use("android.app.Activity");
    Activity.finish.overload().implementation = function () {
        console.log("[!] Activity.finish() blocked!");
    };

    // 2. BLIND THE RASP ENGINE (Targeting the Log tag we saw)
    var RASP = null;
    try {
        RASP = Java.use("pk.com.telenor.phoenix.RASP");
        console.log("[+] RASP class found. Neutralizing methods...");
        var methods = RASP.class.getDeclaredMethods();
        for (var i = 0; i < methods.length; i++) {
            var m = methods[i].getName();
            RASP[m].implementation = function() {
                console.log("[!] Suppressed RASP call: " + m);
                return false; // Return 'safe' values
            };
        }
    } catch(e) { console.log("[-] RASP class not found via primary name."); }

    // 3. UNIVERSAL SSL PINNING BYPASS (low-level)
    var TrustManagerImpl = Java.use('com.android.org.conscrypt.TrustManagerImpl');
    TrustManagerImpl.checkServerTrusted.overload('[Ljava.security.cert.X509Certificate;', 'java.lang.String', 'java.lang.String').implementation = function (chain, authType, host) {
        console.log("[+] Bypassing Conscrypt Pinning for: " + host);
        return chain;
    };

    // 4. CLOAK SYSTEM PROPERTIES
    var SystemProperties = Java.use("android.os.SystemProperties");
    SystemProperties.get.overload('java.lang.String').implementation = function (key) {
        if (key.indexOf("debug") !== -1) return "0";
        if (key.indexOf("root") !== -1) return "0";
        if (key.indexOf("emu") !== -1) return "0";
        if (key.indexOf("secure") !== -1) return "1";
        return this.get(key);
    };

    console.log("[*] Aggressive hooks active. Launching...");
});
