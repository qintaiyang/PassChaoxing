package com.networkbench.nbslens.nativecrashlib;

import com.networkbench.agent.impl.crash.NativeCrashInterface;
import com.networkbench.nbslens.nbsnativecrashlib.NBSNativeCrash;
import com.networkbench.nbslens.nbsnativecrashlib.Version;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NativeInterface {
    public static String getNativeVersion() {
        return Version.version;
    }

    public static String initNativeCrash() {
        if (NativeCrashInterface.getNativeContext() != null) {
            return NBSNativeCrash.init(NativeCrashInterface.getNativeContext()) + "";
        }
        throw new RuntimeException("error initNativeCrash context is null");
    }
}
