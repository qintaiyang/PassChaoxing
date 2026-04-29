package com.reconova.java;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CoordnationJni {
    public static native int InitChipset(String str, int i11);

    public static native int detectLive(long j11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    public static native int finalize(long j11);

    public static native String getVersion(long j11);

    public static native long init(String str, String str2, String str3, String str4, Context context, String str5);

    public static native int startLiveDetect(long j11, int i11, int i12);

    public static native void stopLiveDetect();

    static {
        System.loadLibrary("CrwDLiveDetect");
        System.loadLibrary("Coordination");
    }
}
