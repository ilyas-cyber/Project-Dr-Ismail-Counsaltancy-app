Java.perform(function () {
    console.log("[*] NUCLEAR BYPASS: Blinding RASP Engine...");

    // 1. Kill the RASP Reporter
    var RASP = null;
    try {
        RASP = Java.use("pk.com.telenor.phoenix.RASP");
        RASP.class.getDeclaredMethods().forEach(function(m) {
            var name = m.getName();
            RASP[name].implementation = function() {
                console.log("[!] Neutered RASP method: " + name);
                return false;
            };
        });
    } catch(e) { console.log("[-] RASP Class not found, searching for obfuscated variants..."); }

    // 2. Suppress Activity Transitions (Bypass the "Threat Detected" screen)
    var Activity = Java.use("android.app.Activity");
    Activity.startActivity.overload('android.content.Intent').implementation = function(intent) {
        var action = intent.getComponent() ? intent.getComponent().getClassName() : "";
        if (action.indexOf("ThreatActivity") !== -1) {
            console.log("[!] Blocked redirection to ThreatActivity!");
            return;
        }
        return this.startActivity(intent);
    };

    // 3. Fake System Integrity
    var SystemProperties = Java.use("android.os.SystemProperties");
    SystemProperties.get.overload('java.lang.String').implementation = function(key) {
        if (key === "ro.debuggable") return "0";
        if (key === "ro.secure") return "1";
        return this.get(key);
    };

    // 4. Force SSL Pinning to TRUE
    var TrustManagerImpl = Java.use('com.android.org.conscrypt.TrustManagerImpl');
    TrustManagerImpl.checkServerTrusted.overload('[Ljava.security.cert.X509Certificate;', 'java.lang.String', 'java.lang.String').implementation = function(chain, authType, host) {
        console.log("[+] SSL Pinning Bypassed for: " + host);
        return chain;
    };

    console.log("[*] NUCLEAR MODE ENGAGED. Launching app...");
});
