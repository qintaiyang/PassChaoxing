package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAConversationFilter extends EMABase {
    public native void nativeFinalize();

    public native int nativeGetMarkType();

    public native int nativeGetPageSize();

    public native void nativeInit();

    public native boolean nativeIsNeedMark();

    public native void nativeSetIsNeedMark(boolean z11);

    public native void nativeSetMarkType(int i11);

    public native void nativeSetPageSize(int i11);

    public EMAConversationFilter() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public int getMarkType() {
        return nativeGetMarkType();
    }

    public int getPageSize() {
        return nativeGetPageSize();
    }

    public boolean isNeedMark() {
        return nativeIsNeedMark();
    }

    public void setMarkType(int i11) {
        nativeSetMarkType(i11);
    }

    public void setNeedMark(boolean z11) {
        nativeSetIsNeedMark(z11);
    }

    public void setPageSize(int i11) {
        nativeSetPageSize(i11);
    }
}
