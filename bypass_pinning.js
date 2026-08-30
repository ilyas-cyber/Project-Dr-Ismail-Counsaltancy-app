Java.perform(function () {
    console.log("[*] Frida script loaded. Targeting OkHttp CertificatePinner...");

    try {
        var CertificatePinner = Java.use("okhttp3.CertificatePinner");

        // Hooking the check method to always succeed
        CertificatePinner.check.overload('java.lang.String', 'java.util.List').implementation = function (hostname, peerCertificates) {
            console.log("[+] Intercepted check for: " + hostname + ". Bypassing...");
            return; // Success
        };

        console.log("[*] OkHttp CertificatePinner.check() successfully hooked!");
    } catch (err) {
        console.log("[-] OkHttp CertificatePinner not found in this process. Error: " + err);
    }
});
