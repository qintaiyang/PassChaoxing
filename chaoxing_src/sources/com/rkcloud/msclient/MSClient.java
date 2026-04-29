package com.rkcloud.msclient;

import android.content.Context;
import org.webrtc.Loggable;
import org.webrtc.Logging;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MSClient {
    public static void initialize(Context context) {
        initialize(context, null);
    }

    private static native String nativeParseScalabilityMode(String str);

    private static native String nativeVersion();

    static {
        System.loadLibrary("rkrtcmsclient_android");
    }

    public static void initialize(Context context, String str, Loggable loggable, Logging.Severity severity) {
        PeerConnectionFactory.initialize(PeerConnectionFactory.InitializationOptions.builder(context).setFieldTrials(str).setEnableInternalTracer(true).setNativeLibraryName("rkrtcmsclient_android").setInjectableLogger(loggable, severity).createInitializationOptions());
    }

    public static String version() {
        return nativeVersion() + "_" + BuildConfig.VERSION_NAME;
    }

    public static String parseScalabilityMode(String str) {
        return nativeParseScalabilityMode(str);
    }

    public static void initialize(Context context, String str) {
        initialize(context, str, null, Logging.Severity.LS_NONE);
    }
}
