Java.perform(function () {
    console.log("[*] UNIVERSAL BYPASS: Loading RASP Evasion...");

    // 1. Cloak common RASP/Root classes
    var RASP_CLASSES = [
        "com.guardsquare.dexguard.rasp",
        "pk.com.telenor.phoenix.RASP",
        "ir.mtn.mtnapp.rasp.RaspManager"
    ];

    RASP_CLASSES.forEach(function(clazz) {
        try {
            var target = Java.use(clazz);
            console.log("[+] Hooking RASP class: " + clazz);
            // Example: Force isRooted() to return false
            if (target.isRooted) {
                target.isRooted.implementation = function() { return false; };
            }
            if (target.isDebuggerConnected) {
                target.isDebuggerConnected.implementation = function() { return false; };
            }
        } catch (e) {}
    });

    // 2. Hide Frida from the file system (more aggressively)
    var File = Java.use("java.io.File");
    var String = Java.use("java.lang.String");
    File.exists.implementation = function () {
        var path = this.getAbsolutePath();
        if (path.indexOf("frida") !== -1 || path.indexOf("magisk") !== -1 || path.indexOf("supersu") !== -1) {
            return false;
        }
        return this.exists();
    };

    // 3. SSL PINNING BYPASS (Standard OkHttp/TrustManager)
    var X509TrustManager = Java.use('javax.net.ssl.X509TrustManager');
    var SSLContext = Java.use('javax.net.ssl.SSLContext');

    var TrustManager = Java.registerClass({
        name: 'com.example.TrustManager',
        implements: [X509TrustManager],
        methods: {
            checkClientTrusted: function (chain, authType) {},
            checkServerTrusted: function (chain, authType) {},
            getAcceptedIssuers: function () { return []; }
        }
    });

    var TrustManagers = [TrustManager.$new()];
    var SSLContext_init = SSLContext.init.overload(
        '[Ljavax.net.ssl.KeyManager;', '[Ljavax.net.ssl.TrustManager;', 'java.security.SecureRandom'
    );

    SSLContext_init.implementation = function (keyManager, trustManager, secureRandom) {
        console.log("[+] Intercepted SSLContext.init(). Replacing TrustManager...");
        SSLContext_init.call(this, keyManager, TrustManagers, secureRandom);
    };

    console.log("[*] Universal Lab Bypass Active!");
});
