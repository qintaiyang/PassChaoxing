package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMASilentModeTime extends EMABase {
    public native void nativeFinalize();

    public native int nativeGetHour();

    public native int nativeGetMinute();

    public native void nativeInit(int i11, int i12);

    public native void nativeSetHour(int i11);

    public native void nativeSetMinute(int i11);

    public EMASilentModeTime(int i11, int i12) {
        nativeInit(i11, i12);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public int getHour() {
        return nativeGetHour();
    }

    public int getMinute() {
        return nativeGetMinute();
    }

    public void setHour(int i11) {
        nativeSetHour(i11);
    }

    public void setMinute(int i11) {
        nativeSetMinute(i11);
    }
}
