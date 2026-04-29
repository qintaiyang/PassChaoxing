package com.iflytek.msc;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AIMIC {
    public static final String DEF_LIBNAME_C = "aimic";
    public static final long INVALID_HANDLER = 0;
    private static final String VAL_SEP = ";";
    private static long sHandler;
    private static boolean sIsLoaded;
    private static Object sSync = 0L;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Listener {
        void onRecogAudio(byte[] bArr, int i11, int i12, Object obj);

        void onWakeupAudio(byte[] bArr, int i11, int i12, Object obj);

        void onWakeupMsg(int i11, int i12, int i13, byte[] bArr, int i14, byte[] bArr2, int i15, byte[] bArr3, int i16);
    }

    public static native int AIMICAudioWrite(long j11, byte[] bArr, int i11, int i12) throws Throwable;

    public static native void AIMICDebugLog(boolean z11, int i11) throws Throwable;

    public static native int AIMICDestroy(long j11) throws Throwable;

    public static native int AIMICGetChannel() throws Throwable;

    public static native int AIMICGetParam(long j11, byte[] bArr, byte[] bArr2) throws Throwable;

    public static native byte[] AIMICGetVersion() throws Throwable;

    public static native int AIMICNew(byte[] bArr, Listener listener) throws Throwable;

    public static native int AIMICResetEng(long j11) throws Throwable;

    public static native int AIMICSetParam(long j11, byte[] bArr, byte[] bArr2) throws Throwable;

    public static long getHandler() {
        return sHandler;
    }

    public static boolean isLoaded() {
        boolean z11;
        synchronized (sSync) {
            z11 = sIsLoaded;
        }
        return z11;
    }

    public static boolean isValid() {
        boolean z11;
        synchronized (sSync) {
            z11 = 0 != sHandler;
        }
        return z11;
    }

    public static void loadLibrary(String str) throws Throwable {
        synchronized (sSync) {
            try {
                sIsLoaded = false;
                for (String str2 : TextUtils.isEmpty(str) ? new String[]{DEF_LIBNAME_C} : str.split(";")) {
                    System.loadLibrary(str2);
                }
                sIsLoaded = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
