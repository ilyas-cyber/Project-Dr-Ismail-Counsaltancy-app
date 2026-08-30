Java.perform(function () {
    console.log("[*] MASTER CAPTURE: Initializing pk.com.telenor.phoenix lab...");

    // 1. NEUTRALIZE SYSTEM EXIT
    var System = Java.use("java.lang.System");
    System.exit.implementation = function (code) { console.log("[!] System.exit blocked: " + code); };

    // 2. BYPASS CONSCRYPT (Low-level Pinning)
    try {
        var TrustManagerImpl = Java.use('com.android.org.conscrypt.TrustManagerImpl');
        TrustManagerImpl.checkServerTrusted.overload('[Ljava.security.cert.X509Certificate;', 'java.lang.String', 'java.lang.String').implementation = function (chain, authType, host) {
            console.log("[+] Intercepted Conscrypt check for: " + host);
            return chain;
        };
    } catch(e) {}

    // 3. BYPASS OKHTTP (High-level Pinning)
    try {
        var CertificatePinner = Java.use("okhttp3.CertificatePinner");
        CertificatePinner.check.overload('java.lang.String', 'java.util.List').implementation = function (hostname, peerCertificates) {
            console.log("[+] Intercepted OkHttp3 check for: " + hostname);
            return;
        };
    } catch(e) {}

    // 4. CLOAK SYSTEM PROPERTIES
    var SystemProperties = Java.use("android.os.SystemProperties");
    SystemProperties.get.overload('java.lang.String').implementation = function (key) {
        if (key.indexOf("debug") !== -1) return "0";
        if (key.indexOf("root") !== -1) return "0";
        if (key.indexOf("emu") !== -1) return "0";
        return this.get(key);
    };

    console.log("[*] READY. Trigger the app now.");
});
