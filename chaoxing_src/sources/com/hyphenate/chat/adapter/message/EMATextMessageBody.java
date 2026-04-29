package com.hyphenate.chat.adapter.message;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMATextMessageBody extends EMAMessageBody {
    public EMATextMessageBody(String str) {
        nativeInit(str);
    }

    public native void nativeFinalize();

    public native List<String> nativeGetTargetLanguages();

    public native Map<String, String> nativeGetTranslations();

    public native void nativeInit(EMATextMessageBody eMATextMessageBody);

    public native void nativeInit(String str);

    public native void nativeSetTargetLanguages(List<String> list);

    public native void nativeSetText(String str);

    public native String nativeText();

    public EMATextMessageBody(EMATextMessageBody eMATextMessageBody) {
        nativeInit(eMATextMessageBody);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public List<String> getTargetLanguages() {
        return nativeGetTargetLanguages();
    }

    public Map<String, String> getTranslations() {
        return nativeGetTranslations();
    }

    public void setTargetLanguages(List<String> list) {
        nativeSetTargetLanguages(list);
    }

    public void setText(String str) {
        nativeSetText(str);
    }

    public String text() {
        return nativeText();
    }

    private EMATextMessageBody() {
        nativeInit("");
    }
}
