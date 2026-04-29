package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMATranslateResult extends EMABase {
    public native String nativeConversationId();

    public native void nativeFinalize();

    public native void nativeInit(String str);

    public native String nativeMsgId();

    public native void nativeSetConversationId(String str);

    public native void nativeSetShowTranslation(boolean z11);

    public native void nativeSetTranslateTime(int i11);

    public native void nativeSetTranslations(String str);

    public native boolean nativeShowTranslation();

    public native int nativeTranslateTime();

    public native String nativeTranslations();

    public EMATranslateResult(String str) {
        nativeInit(str);
    }

    public String conversationId() {
        return nativeConversationId();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String msgId() {
        return nativeMsgId();
    }

    public void setConversationId(String str) {
        nativeSetConversationId(str);
    }

    public void setShowTranslation(boolean z11) {
        nativeSetShowTranslation(z11);
    }

    public void setTranslateTime(int i11) {
        nativeSetTranslateTime(i11);
    }

    public void setTranslations(String str) {
        nativeSetTranslations(str);
    }

    public boolean showTranslation() {
        return nativeShowTranslation();
    }

    public int translateTime() {
        return nativeTranslateTime();
    }

    public String translations() {
        return nativeTranslations();
    }
}
