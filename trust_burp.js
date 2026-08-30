Java.perform(function () {
    console.log("[*] TRUST BURP: Forcing trust for all certificates...");

    var X509TrustManager = Java.use('javax.net.ssl.X509TrustManager');
    var SSLContext = Java.use('javax.net.ssl.SSLContext');

    // 1. Create a TrustManager that trusts everything
    var TrustManager = Java.registerClass({
        name: 'com.example.TrustEverything',
        implements: [X509TrustManager],
        methods: {
            checkClientTrusted: function (chain, authType) {},
            checkServerTrusted: function (chain, authType) {
                console.log("[+] Bypassed certificate validation!");
            },
            getAcceptedIssuers: function () {
                return [];
            }
        }
    });

    var TrustManagers = [TrustManager.$new()];

    // 2. Override SSLContext.init to use our custom TrustManager
    var SSLContext_init = SSLContext.init.overload(
        '[Ljavax.net.ssl.KeyManager;', '[Ljavax.net.ssl.TrustManager;', 'java.security.SecureRandom'
    );

    SSLContext_init.implementation = function (keyManager, trustManager, secureRandom) {
        console.log("[!] Injecting custom TrustManager...");
        SSLContext_init.call(this, keyManager, TrustManagers, secureRandom);
    };

    console.log("[*] Trust Injection Active!");
});
