package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAPushConfigs extends EMABase {
    public EMAPushConfigs() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native String nativeGetDisplayNickname();

    public native int nativeGetDisplayStyle();

    public native int nativeGetNoDisturbEndHour();

    public native int nativeGetNoDisturbStartHour();

    public native void nativeInit();

    public native void nativeInit(EMAPushConfigs eMAPushConfigs);

    public native boolean nativeIsNoDisturbOn();

    public EMAPushConfigs(EMAPushConfigs eMAPushConfigs) {
        nativeInit(eMAPushConfigs);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getDisplayNickname() {
        return nativeGetDisplayNickname();
    }

    public int getDisplayStyle() {
        return nativeGetDisplayStyle();
    }

    public int getNoDisturbEndHour() {
        return nativeGetNoDisturbEndHour();
    }

    public int getNoDisturbStartHour() {
        return nativeGetNoDisturbStartHour();
    }

    public boolean isNoDisturbOn() {
        return nativeIsNoDisturbOn();
    }
}
