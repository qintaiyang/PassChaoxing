package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMultiDeviceListener extends EMABase implements EMAMultiDeviceListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAMultiDeviceListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onContactEvent(int i11, String str, String str2) {
    }

    public void onConversationEvent(int i11, String str, int i12) {
    }

    public void onGroupEvent(int i11, String str, List<String> list) {
    }

    public void onThreadEvent(int i11, String str, List<String> list) {
    }

    public void onRoamDeleteEvent(String str, List<String> list, String str2, long j11) {
    }
}
