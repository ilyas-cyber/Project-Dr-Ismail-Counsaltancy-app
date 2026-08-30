Java.perform(function () {
    console.log("[*] STEALTH CAPTURE: Attaching to pk.com.telenor.phoenix...");

    // 1. SSL Pinning Bypass (Conscrypt) - Most effective for high-security apps
    try {
        var TrustManagerImpl = Java.use('com.android.org.conscrypt.TrustManagerImpl');
        TrustManagerImpl.checkServerTrusted.overload('[Ljava.security.cert.X509Certificate;', 'java.lang.String', 'java.lang.String').implementation = function (chain, authType, host) {
            console.log("[+] Intercepted Conscrypt check for: " + host + ". Allowing...");
            return chain;
        };
    } catch (e) {
        console.log("[-] Conscrypt hook failed. App might use custom OkHttp.");
    }

    // 2. OkHttp3 CertificatePinner (Standard fallback)
    try {
        var CertificatePinner = Java.use("okhttp3.CertificatePinner");
        CertificatePinner.check.overload('java.lang.String', 'java.util.List').implementation = function (hostname, peerCertificates) {
            console.log("[+] Intercepted OkHttp3 check for: " + hostname + ". Allowing...");
            return;
        };
    } catch (e) {}

    // 3. Prevent App Exit (Neutralize RASP crash triggers)
    var System = Java.use("java.lang.System");
    System.exit.implementation = function(code) {
        console.log("[!] BLOCKING RASP EXIT: " + code);
        // Do nothing to keep the app alive
    };

    console.log("[*] ALL HOOKS ACTIVE. Check Burp Suite now!");
});
