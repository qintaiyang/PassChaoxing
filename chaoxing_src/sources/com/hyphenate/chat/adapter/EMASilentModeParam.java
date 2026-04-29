package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMASilentModeParam extends EMABase {
    public native void nativeFinalize();

    public native void nativeInit();

    public native void nativeSetEndTime(EMASilentModeTime eMASilentModeTime);

    public native void nativeSetParamType(int i11);

    public native void nativeSetRemindType(int i11);

    public native void nativeSetSilentDuration(int i11);

    public native void nativeSetStartTime(EMASilentModeTime eMASilentModeTime);

    public EMASilentModeParam() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void setEndTime(EMASilentModeTime eMASilentModeTime) {
        nativeSetEndTime(eMASilentModeTime);
    }

    public void setParamType(int i11) {
        nativeSetParamType(i11);
    }

    public void setRemindType(int i11) {
        nativeSetRemindType(i11);
    }

    public void setSilentDuration(int i11) {
        nativeSetSilentDuration(i11);
    }

    public void setStartTime(EMASilentModeTime eMASilentModeTime) {
        nativeSetStartTime(eMASilentModeTime);
    }
}
