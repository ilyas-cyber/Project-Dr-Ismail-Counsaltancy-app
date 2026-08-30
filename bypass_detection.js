Java.perform(function () {
    console.log("[*] Frida script loaded. Bypassing Root/Debug/Emulator Detection for pk.com.telenor.phoenix...");

    var SystemProperties = Java.use("android.os.SystemProperties");
    var Build = Java.use("android.os.Build");

    // 1. Spoffing System Properties
    SystemProperties.get.overload('java.lang.String').implementation = function (key) {
        if (key === "ro.debuggable") return "0";
        if (key === "ro.secure") return "1";
        if (key === "ro.build.type") return "user";
        return this.get(key);
    };

    // 2. Overriding Build properties to look like a real device
    Build.TAGS.value = "release-keys";
    Build.FINGERPRINT.value = "google/pixel6/pixel6:12/SQ3A.220705.004/8833512:user/release-keys";
    Build.MODEL.value = "Pixel 6";
    Build.MANUFACTURER.value = "Google";
    Build.BOARD.value = "oriole";
    Build.HARDWARE.value = "oriole";

    // 3. Hooking common file checks (checking for su, busybox, etc.)
    var File = Java.use("java.io.File");
    File.exists.implementation = function () {
        var name = this.getName();
        if (name === "su" || name === "busybox" || name === "frida-server" || name === "magisk") {
            console.log("[+] Hiding file: " + name);
            return false;
        }
        return this.exists();
    };

    // 4. Bypassing Settings.Global (ADB status)
    var SettingsGlobal = Java.use("android.provider.Settings$Global");
    SettingsGlobal.getInt.overload('android.content.ContentResolver', 'java.lang.String', 'int').implementation = function (cr, name, def) {
        if (name === "adb_enabled") return 0;
        return this.getInt(cr, name, def);
    };

    console.log("[*] Environment detection hooks applied!");
});
