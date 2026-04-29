package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.adapter.EMAConversation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAFetchMessageOption extends EMABase {
    public native void nativeFinalize();

    public native void nativeInit();

    public native void nativeSetDirection(int i11);

    public native void nativeSetEndTime(long j11);

    public native void nativeSetFrom(String str);

    public native void nativeSetMsgTypes(List<EMMessage.Type> list);

    public native void nativeSetSave(boolean z11);

    public native void nativeSetStartTime(long j11);

    public EMAFetchMessageOption() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void setDirection(EMAConversation.EMASearchDirection eMASearchDirection) {
        nativeSetDirection(eMASearchDirection.ordinal());
    }

    public void setEndTime(long j11) {
        nativeSetEndTime(j11);
    }

    public void setFrom(String str) {
        nativeSetFrom(str);
    }

    public void setMsgTypes(List<EMMessage.Type> list) {
        nativeSetMsgTypes(list);
    }

    public void setSave(boolean z11) {
        nativeSetSave(z11);
    }

    public void setStartTime(long j11) {
        nativeSetStartTime(j11);
    }
}
