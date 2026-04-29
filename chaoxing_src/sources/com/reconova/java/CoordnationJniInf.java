package com.reconova.java;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CoordnationJniInf {
    private static long mhandle;
    private static CoordnationJniInf sProcessor;

    public synchronized String getVersion() {
        return CoordnationJni.getVersion(mhandle);
    }

    public synchronized int rwChipsetConfigInit(String str, int i11) {
        return CoordnationJni.InitChipset(str, i11);
    }

    public synchronized int rwNDynamicInit(String str, String str2, Context context, String str3) {
        rwfinalize();
        long jInit = CoordnationJni.init((str + "/assets/") + "rw_models/", str2, context.getPackageName(), null, context, str3);
        mhandle = jInit;
        return jInit == 0 ? -1 : 0;
    }

    public synchronized int rwNDynamicLiveDetectorDynamic(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return CoordnationJni.detectLive(mhandle, bArr, i11, i12, i13, i14, i15, i16, i17);
    }

    public synchronized int rwfinalize() {
        long j11 = mhandle;
        if (j11 != 0) {
            CoordnationJni.finalize(j11);
            mhandle = 0L;
        }
        return 0;
    }

    public synchronized int startLiveDetect(int i11, int i12) {
        return CoordnationJni.startLiveDetect(mhandle, i11, i12);
    }

    public synchronized void stopLiveDetect() {
        CoordnationJni.stopLiveDetect();
    }

    public static synchronized CoordnationJniInf getInstance() {
        try {
            if (sProcessor == null) {
                sProcessor = new CoordnationJniInf();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sProcessor;
    }

    public boolean isInitSuccess() {
        return mhandle != 0;
    }
}
