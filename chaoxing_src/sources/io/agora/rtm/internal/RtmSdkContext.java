package io.agora.rtm.internal;

import io.agora.common.Logging;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class RtmSdkContext {
    private static String libraryName = "agora_rtm_sdk";

    public static <T> T swigValueToEnumSafe(int i11, Class<T> cls) {
        try {
            return (T) cls.getMethod("swigToEnum", Integer.TYPE).invoke(null, Integer.valueOf(i11));
        } catch (Exception e11) {
            Logging.m137341e("RTM_EXCEPTION", e11.getMessage());
            return null;
        }
    }

    public abstract String getConfigDir();

    public abstract String getDataDir();

    public abstract String getDeviceId();

    public abstract String getDeviceInfo();

    public abstract String getPluginDir();

    public abstract String getSystemInfo();

    public static String getLibraryName() {
        return libraryName;
    }

    public static void setLibraryName(String str) {
        libraryName = str;
    }

    public static String swigValueToStringSafe(int i11, Class<?> cls) {
        try {
            Object objSwigValueToEnumSafe = swigValueToEnumSafe(i11, cls);
            if (objSwigValueToEnumSafe != null) {
                return objSwigValueToEnumSafe.toString();
            }
            return "";
        } catch (Exception e11) {
            Logging.m137341e("RTM_EXCEPTION", e11.getMessage());
            return "";
        }
    }
}
